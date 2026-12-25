package com.sharkfin.hirechars.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sharkfin.hirechars.Swap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.client.gui.screen.TitleScreen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipFile;

/** タイトル画面で新しいバージョンを知らせて、ダウンロードする */
final class Updater {
    private static final Logger LOG = LoggerFactory.getLogger("hirechars-update");
    private static final String REPO = "sharkfin13/anime-chars-mod";
    private static final String API = "https://api.github.com/repos/" + REPO + "/releases/tags/latest";
    private static final String FILES = "https://github.com/" + REPO + "/releases/download/";
    private static final Pattern JAR = Pattern.compile("hirechars-(\\d+\\.\\d+\\.\\d+)\\.jar");

    record Release(String version, String name, String url, String digest) {
    }

    private static volatile Release found;
    private static boolean shown;

    static void register() {
        ModContainer mod = FabricLoader.getInstance().getModContainer("hirechars").orElse(null);
        if (mod == null) return;
        String current = mod.getMetadata().getVersion().getFriendlyString();
        start(() -> check(current));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (shown || found == null || !(client.currentScreen instanceof TitleScreen)) return;
            shown = true;
            client.setScreen(new UpdateScreen(client.currentScreen, current, found));
        });
    }

    static void start(Runnable task) {
        Thread thread = new Thread(task, "hirechars-update");
        thread.setDaemon(true);
        thread.start();
    }

    private static HttpURLConnection open(String url) throws IOException {
        HttpURLConnection c = (HttpURLConnection) URI.create(url).toURL().openConnection();
        c.setConnectTimeout(8000);
        c.setReadTimeout(20000);
        c.setRequestProperty("User-Agent", "hirechars-updater");
        if (c.getResponseCode() != 200) throw new IOException("HTTP " + c.getResponseCode());
        return c;
    }

    private static void check(String current) {
        try (InputStream in = open(API).getInputStream()) {
            JsonObject release = JsonParser.parseString(new String(in.readAllBytes(), StandardCharsets.UTF_8)).getAsJsonObject();
            Release best = null;
            for (JsonElement element : release.getAsJsonArray("assets")) {
                JsonObject asset = element.getAsJsonObject();
                String name = asset.get("name").getAsString();
                Matcher m = JAR.matcher(name);
                String url = asset.get("browser_download_url").getAsString();
                if (!m.matches() || !url.startsWith(FILES)) continue;
                JsonElement digest = asset.get("digest");
                if (newer(m.group(1), best == null ? current : best.version())) {
                    best = new Release(m.group(1), name, url, digest == null || digest.isJsonNull() ? null : digest.getAsString());
                }
            }
            found = best;
        } catch (Exception e) {
            // つながらない時は何もしないで普通に遊べるようにする
            LOG.info("更新を確認できませんでした: {}", e.toString());
        }
    }

    static boolean newer(String a, String b) {
        String[] x = a.split("\\.");
        String[] y = b.split("\\.");
        for (int i = 0; i < Math.max(x.length, y.length); i++) {
            int l = i < x.length ? Integer.parseInt(x[i]) : 0;
            int r = i < y.length ? Integer.parseInt(y[i]) : 0;
            if (l != r) return l > r;
        }
        return false;
    }

    /** ダウンロードして、ゲームが閉じたら入れ替わるようにする */
    static void install(Release release) throws Exception {
        ModContainer mod = FabricLoader.getInstance().getModContainer("hirechars").orElseThrow();
        Path old = mod.getOrigin().getPaths().get(0).toAbsolutePath();
        if (!Files.isRegularFile(old) || !old.toString().endsWith(".jar")) throw new IOException("jarから起動していません");
        // .jarで終わらない名前なら、入れ替える前に読み込まれることはない
        Path download = old.resolveSibling(release.name() + ".download");
        try (InputStream in = open(release.url()).getInputStream()) {
            Files.copy(in, download, StandardCopyOption.REPLACE_EXISTING);
        }
        verify(download, release.digest());
        Path helper = Files.createTempFile("hirechars-updater", ".jar");
        Files.copy(download, helper, StandardCopyOption.REPLACE_EXISTING);
        String java = ProcessHandle.current().info().command()
                .orElse(Path.of(System.getProperty("java.home"), "bin", "java").toString());
        new ProcessBuilder(java, "-cp", helper.toString(), Swap.class.getName(),
                String.valueOf(ProcessHandle.current().pid()), old.toString(), download.toString(),
                old.resolveSibling(release.name()).toString())
                .redirectOutput(ProcessBuilder.Redirect.DISCARD)
                .redirectError(ProcessBuilder.Redirect.DISCARD)
                .start();
    }

    /** 途中で切れたファイルを入れないように確かめる */
    private static void verify(Path file, String digest) throws Exception {
        if (digest != null && digest.startsWith("sha256:")) {
            String actual = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(file)));
            if (!actual.equalsIgnoreCase(digest.substring(7))) {
                Files.delete(file);
                throw new IOException("ファイルが壊れています");
            }
        }
        try (ZipFile zip = new ZipFile(file.toFile())) {
            if (zip.getEntry("fabric.mod.json") == null) throw new IOException("MODのファイルではありません");
        }
    }
}
