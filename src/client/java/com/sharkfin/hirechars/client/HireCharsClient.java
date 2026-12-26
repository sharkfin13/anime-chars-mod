package com.sharkfin.hirechars.client;

import com.sharkfin.hirechars.Chara;
import com.sharkfin.hirechars.Duo;
import com.sharkfin.hirechars.Net;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class HireCharsClient implements ClientModInitializer {
    private static final String[] KEY_NAMES = {"skill1", "skill2", "skill3", "ult"};
    private static final int[] DEFAULT_KEYS = {GLFW.GLFW_KEY_R, GLFW.GLFW_KEY_G, GLFW.GLFW_KEY_V, GLFW.GLFW_KEY_B};
    private final KeyBinding[] keys = new KeyBinding[4];
    // もう一つの使い方: 切り替えキーでスキルを選んで、発動キーで使う
    private static KeyBinding switchKey;
    private static KeyBinding useKey;
    private static int selected;
    // 連携奥義: 近くに仲間がいる間だけ、一覧の5つめに出る
    private static KeyBinding duoKey;
    private static KeyBinding cameraKey;
    private static int duo = -1;
    private static int duoWait;
    private static int duoCutin = -1;
    private static long duoStart;

    private static int chara = -1;
    private static final int[] cooldown = new int[4];
    private static int cutinChara = -1;
    private static long cutinStart;
    private static final long[] readyAt = new long[4];

    @Override
    public void onInitializeClient() {
        for (int i = 0; i < 4; i++) {
            keys[i] = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.hirechars." + KEY_NAMES[i], InputUtil.Type.KEYSYM, DEFAULT_KEYS[i], "category.hirechars"));
        }
        switchKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.hirechars.switch", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_Z, "category.hirechars"));
        useKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.hirechars.use", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_H, "category.hirechars"));
        cameraKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.hirechars.camera", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN, "category.hirechars"));
        duoKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.hirechars.duo", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_N, "category.hirechars"));
        SelectScreen.register();
        BowModels.register();
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            CommandInput.tick(client);
            Ghosts.tick(client);
            while (switchKey.wasPressed()) {
                if (client.player == null || chara < 0) continue;
                // しゃがみながらだと逆回り
                int count = duo >= 0 ? 5 : 4;
                selected = (selected + (client.player.isSneaking() ? count - 1 : 1)) % count;
                String name = selected == 4 ? "連携奥義:" + Duo.values()[duo].label : Chara.values()[chara].skills[selected];
                client.player.sendMessage(Text.literal("▶ " + name).withColor(Chara.values()[chara].color), true);
            }
            while (useKey.wasPressed()) {
                if (client.player != null && chara >= 0) ClientPlayNetworking.send(new Net.Cast(selected));
            }
            while (cameraKey.wasPressed()) {
                ShowPlayer.cameraEnabled = !ShowPlayer.cameraEnabled;
                if (client.player != null) client.player.sendMessage(net.minecraft.text.Text.literal("演出カメラ: " + (ShowPlayer.cameraEnabled ? "ON" : "OFF")), true);
            }
            while (duoKey.wasPressed()) {
                if (client.player != null && chara >= 0) ClientPlayNetworking.send(new Net.Cast(4));
            }
            if (duoWait > 0 && !client.isPaused()) duoWait--;
            for (int i = 0; i < 4; i++) {
                if (cooldown[i] > 0 && !client.isPaused() && --cooldown[i] == 0) {
                    // また使えるようになった合図
                    readyAt[i] = System.currentTimeMillis();
                    Juice.ready();
                }
                while (keys[i].wasPressed()) {
                    if (client.player == null || chara < 0) continue;
                    ClientPlayNetworking.send(new Net.Cast(i));
                }
            }
        });
        ClientPlayNetworking.registerGlobalReceiver(Net.State.ID, (s, context) -> {
            chara = s.chara();
            cooldown[0] = s.cd1();
            cooldown[1] = s.cd2();
            cooldown[2] = s.cd3();
            cooldown[3] = s.cd4();
        });
        ClientPlayNetworking.registerGlobalReceiver(Net.DuoState.ID, (s, context) -> {
            if (s.duo() >= 0 && duo < 0) Juice.ready();
            duo = s.duo();
            duoWait = s.waitTicks();
            if (duo < 0 && selected == 4) selected = 3;
        });
        ClientPlayNetworking.registerGlobalReceiver(Net.DuoCutin.ID, (c, context) -> {
            duoCutin = c.duo();
            duoStart = System.currentTimeMillis();
        });
        ClientPlayNetworking.registerGlobalReceiver(Net.DuoCam.ID, (c, context) -> DuoCamera.set(c));
        ClientPlayNetworking.registerGlobalReceiver(Net.Play.ID, (m, context) -> ShowPlayer.play(m));
        ShowPlayer.register();
        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.END_CLIENT_TICK.register(ShowPlayer::tick);
        ClientPlayNetworking.registerGlobalReceiver(Net.Ghost.ID, (g, context) -> Ghosts.show(g));
        ClientPlayNetworking.registerGlobalReceiver(Net.OpenCopy.ID, (o, context) -> {
            if (o.unused() == 2) CommandInput.start();
            else context.client().setScreen(new SelectScreen(o.unused() == 0));
        });
        ClientPlayNetworking.registerGlobalReceiver(Net.Anim.ID, (a, context) -> {
            Poses.play(a.entity(), a.pose());
            if (a.pose() < 20 && context.player() != null && a.entity() == context.player().getId()) {
                // 技を出した勢いで視野が広がる
                Juice.kick(a.pose() % 4 == 3 ? 0.22f : 0.1f);
                if (a.pose() % 4 == 3) Juice.flash(0.8f);
            }
        });
        ClientPlayNetworking.registerGlobalReceiver(Net.Hit.ID, (h, context) -> Juice.hit(h));
        ClientPlayNetworking.registerGlobalReceiver(Net.Cutin.ID, (c, context) -> {
            cutinChara = c.chara();
            cutinStart = System.currentTimeMillis();
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
            chara = -1;
            cutinChara = -1;
            duo = -1;
            duoCutin = -1;
            selected = 0;
            DuoCamera.stop();
            ScreenFx.clear();
            ShowPlayer.clear();
            Juice.clear();
            CommandInput.clear();
        });
        Poses.register();
        HireParticle.register();
        Updater.register();
        HudRenderCallback.EVENT.register((context, tickCounter) -> render(context));
    }

    /** 連携奥義のカットイン: 左右から2人が割りこむ */
    private void duoCutin(DrawContext ctx, MinecraftClient client, int width, int height) {
        if (duoCutin < 0) return;
        long t = System.currentTimeMillis() - duoStart;
        if (t > 1400) {
            duoCutin = -1;
            return;
        }
        Duo d = Duo.values()[duoCutin];
        float in = 1 - (float) Math.pow(1 - Math.min(1f, t / 250f), 3);
        float out = t > 1150 ? (t - 1150) / 250f : 0f;
        int size = Math.min(128, height / 2);
        int bandY = height / 5;
        Chara[] pair = {d.a, d.b};
        for (int i = 0; i < 2; i++) {
            int dir = i == 0 ? -1 : 1;
            int left = i == 0 ? 0 : width / 2;
            int x = left + (int) (dir * ((1 - in) * width / 2 + out * width));
            ctx.fill(x, bandY - 6, x + width / 2, bandY + size + 6, 0xE0000000 | pair[i].color);
            ctx.drawTexture(Identifier.of("hirechars", "textures/gui/cutin_" + pair[i].id + ".png"),
                    x + width / 4 - size / 2, bandY, 0f, 0f, size, size, size, size);
        }
        if (t > 300 && t < 1250) {
            ctx.getMatrices().push();
            ctx.getMatrices().translate(width / 2f, bandY + size + 14, 0);
            ctx.getMatrices().scale(2.5f, 2.5f, 1f);
            ctx.drawCenteredTextWithShadow(client.textRenderer, "連携奥義 " + d.label, 0, 0, 0xFFFFFFFF);
            ctx.getMatrices().pop();
        }
    }

    private void render(DrawContext ctx) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.options.hudHidden) return;
        Chara[] all = Chara.values();
        int height = ctx.getScaledWindowHeight();
        int width = ctx.getScaledWindowWidth();

        if (chara >= 0 && chara < all.length) {
            Chara c = all[chara];
            int x = 6;
            int y = height - 74;
            // 連携奥義が出せるときは一覧を1行ぶん上にのばす
            if (duo >= 0) y -= 15;
            ctx.fill(x - 3, y - 14, x + 130, y + (duo >= 0 ? 77 : 62), 0x90000000);
            String hint = c.label + "  " + switchKey.getBoundKeyLocalizedText().getString() + "=切替 "
                    + useKey.getBoundKeyLocalizedText().getString() + "=発動";
            ctx.drawTextWithShadow(client.textRenderer, hint, x, y - 10, 0xFF000000 | c.color);
            // キー設定を変えても表示が合うようにする
            String[] keyLabels = new String[4];
            for (int i = 0; i < 4; i++) keyLabels[i] = keys[i].getBoundKeyLocalizedText().getString();
            for (int i = 0; i < 4; i++) {
                int row = y + i * 15;
                int total = c.cooldownSeconds[i] * 20;
                int filled = 124 * (total - Math.min(cooldown[i], total)) / total;
                ctx.fill(x, row + 11, x + filled, row + 13, 0xFF000000 | c.color);
                String text = keyLabels[i] + " " + c.skills[i] + (cooldown[i] > 0 ? " " + ((cooldown[i] + 19) / 20) : "");
                if (i == selected) {
                    ctx.fill(x - 3, row - 1, x - 1, row + 13, 0xFF000000 | c.color);
                    text = "▶" + text;
                }
                // 使えるようになった行は一瞬光る
                long since = System.currentTimeMillis() - readyAt[i];
                if (since < 600) ctx.fill(x - 3, row - 1, x + 127, row + 13, ((int) (170 * (1 - since / 600f)) << 24) | c.color);
                ctx.drawTextWithShadow(client.textRenderer, text, x, row + 1, cooldown[i] > 0 ? 0xFF808080 : 0xFFFFE080);
            }
            if (duo >= 0) {
                Duo d = Duo.values()[duo];
                int row = y + 60;
                // 2人の色が半分ずつ。使えるときはゆっくり光る
                int glow = duoWait > 0 ? 0x30 : 0x50 + (int) (40 * Math.sin(System.currentTimeMillis() / 180.0));
                ctx.fill(x - 3, row - 1, x + 62, row + 13, (glow << 24) | d.a.color);
                ctx.fill(x + 62, row - 1, x + 130, row + 13, (glow << 24) | d.b.color);
                String text = duoKey.getBoundKeyLocalizedText().getString() + " 連携:" + d.label + (duoWait > 0 ? " " + ((duoWait + 19) / 20) : "");
                if (selected == 4) text = "▶" + text;
                ctx.drawTextWithShadow(client.textRenderer, text, x, row + 2, duoWait > 0 ? 0xFF909090 : 0xFFFFFFA0);
            }
        }

        ScreenFx.render(ctx, width, height);
        ShowPlayer.hud(ctx, width, height);
        Juice.render(ctx, width, height);
        CommandInput.render(ctx, width, height);

        duoCutin(ctx, client, width, height);

        // 奥義のカットイン
        if (cutinChara >= 0 && cutinChara < all.length) {
            long t = System.currentTimeMillis() - cutinStart;
            if (t > 1600) {
                cutinChara = -1;
                return;
            }
            Chara c = all[cutinChara];
            float in = Math.min(1f, t / 200f);
            float out = t > 1300 ? (t - 1300) / 300f : 0f;
            int size = Math.min(128, height / 2);
            int bandY = height / 6;
            int slide = (int) ((1 - in) * -width + out * width);
            ctx.fill(slide, bandY - 6, slide + width, bandY + size + 6, 0xC0000000);
            ctx.fill(slide, bandY - 9, slide + width, bandY - 6, 0xFF000000 | c.color);
            ctx.fill(slide, bandY + size + 6, slide + width, bandY + size + 9, 0xFF000000 | c.color);
            ctx.drawTexture(Identifier.of("hirechars", "textures/gui/cutin_" + c.id + ".png"), slide + 20, bandY, 0f, 0f, size, size, size, size);
            ctx.getMatrices().push();
            ctx.getMatrices().translate(slide + size + 32, bandY + size / 2f - 14, 0);
            ctx.getMatrices().scale(2f, 2f, 1f);
            ctx.drawTextWithShadow(client.textRenderer, c.skills[3], 0, 0, 0xFF000000 | c.color);
            ctx.drawTextWithShadow(client.textRenderer, c.label + " / " + c.title, 0, 14, 0xFFFFE080);
            ctx.getMatrices().pop();
        }
    }
}
