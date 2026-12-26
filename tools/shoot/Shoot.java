package com.sharkfin.hirechars.shoot;

import com.sharkfin.hirechars.Chara;
import com.sharkfin.hirechars.HireChars;
import com.sharkfin.hirechars.Net;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.HuskEntity;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.resource.DataConfiguration;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.world.Difficulty;
import net.minecraft.world.GameMode;
import net.minecraft.world.GameRules;
import net.minecraft.world.gen.GeneratorOptions;
import net.minecraft.world.gen.WorldPresets;
import net.minecraft.world.level.LevelInfo;

import java.util.ArrayList;
import java.util.List;

/** 撮影用 (配布するjarには入らない)。世界を作り、全部の技を順に出してスクショを撮る */
public class Shoot implements ClientModInitializer {
    private static final int SHOTS = 8;
    // キャラ、スロット、撮る長さ(tick)
    private static final int[][] LIST = {
            {0, 0, 40}, {0, 1, 64}, {0, 2, 36}, {0, 3, 88},
            {1, 0, 56}, {1, 1, 72}, {1, 2, 64}, {1, 3, 120},
            {2, 0, 76}, {2, 1, 56}, {2, 2, 96}, {2, 3, 152},
            {3, 0, 72}, {3, 1, 88}, {3, 2, 96}, {3, 3, 152},
            {4, 0, 48}, {4, 1, 104}, {4, 2, 112}, {4, 3, 152}};
    private static final double[][] MOBS = {{-2, 6}, {0, 7.5}, {2, 6}, {0.3, 9}};

    private int wait, index = -1, age;
    private boolean created;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(this::tick);
    }

    private void tick(MinecraftClient client) {
        if (!created) {
            if (++wait < 100 || client.getOverlay() != null) return;
            created = true;
            wait = 0;
            System.out.println("[shoot] creating world");
            client.createIntegratedServerLoader().createAndStart("shoot",
                    new LevelInfo("shoot", GameMode.CREATIVE, false, Difficulty.NORMAL, true, new GameRules(), DataConfiguration.SAFE_MODE),
                    new GeneratorOptions(1L, false, false),
                    registries -> registries.get(RegistryKeys.WORLD_PRESET).entryOf(WorldPresets.FLAT).value().createDimensionsRegistryHolder(),
                    client.currentScreen);
            return;
        }
        MinecraftServer server = client.getServer();
        if (client.world == null || client.player == null || server == null) {
            if (++wait > 2400) client.scheduleStop();
            return;
        }
        client.options.setPerspective(Perspective.THIRD_PERSON_BACK);
        if (index < 0) {
            if (age == 0) {
                for (String c : new String[]{"gamerule doDaylightCycle false", "gamerule doMobSpawning false",
                        "gamerule doWeatherCycle false", "time set 6000", "weather clear", "kill @e[type=!player]"}) run(server, c);
            }
            if (++age < 200) return;
            index = 0;
            age = 0;
        }
        if (index >= LIST.length) {
            if (++age > 60) client.scheduleStop();
            return;
        }
        int chara = LIST[index][0], slot = LIST[index][1], length = LIST[index][2];
        if (age == 0) {
            System.out.println("[shoot] skill " + chara + "_" + slot);
            client.setScreen(null);
            server.execute(() -> {
                ServerPlayerEntity p = server.getPlayerManager().getPlayerList().get(0);
                p.teleport(server.getOverworld(), 0.5, -60, 0.5, 0, 14);
                p.setVelocity(0, 0, 0);
                p.velocityModified = true;
                run(server, "kill @e[type=!player]");
                for (double[] m : MOBS) {
                    run(server, "summon husk " + (0.5 + m[0]) + " -60 " + (0.5 + m[1])
                            + " {NoAI:1b,PersistenceRequired:1b,Rotation:[180f,0f],Health:400f,"
                            + "attributes:[{id:\"minecraft:generic.max_health\",base:400}]}");
                }
                HireChars.select(p, Chara.values()[chara]);
            });
        }
        // 世界を読み直す時間をあけてから発動
        if (age == 40) {
            if (chara == 0 && slot == 1) {
                List<Integer> ids = new ArrayList<>();
                for (Entity e : client.world.getEntitiesByClass(HuskEntity.class,
                        new Box(client.player.getBlockPos()).expand(20), x -> true)) ids.add(e.getId());
                ClientPlayNetworking.send(new Net.Select(ids));
            } else {
                ClientPlayNetworking.send(new Net.Cast(slot));
            }
        }
        // 切り取りは途中でもう一度押して出す。コマンドは入力結果を送る
        if (age == 76 && chara == 0 && slot == 1) ClientPlayNetworking.send(new Net.Cast(1));
        if (age == 43 && chara == 4 && slot == 0) {
            client.setScreen(null);
            ClientPlayNetworking.send(new Net.Cast(100));
        }
        if (age == 56 && chara == 0 && slot == 2) ClientPlayNetworking.send(new Net.Cast(2));
        int t = age - 40;
        // 動きの確認: 本人の位置を記録
        if (t > 0 && t <= length && t % 4 == 0 && (chara == 2 && slot == 1 || chara == 3 && slot < 2 || chara == 4 && slot == 3)) {
            System.out.printf("[shoot] pos %d_%d t=%d %.1f %.1f %.1f %s%n", chara, slot, t, client.player.getX() - 0.5,
                    client.player.getY() + 60, client.player.getZ() - 0.5, client.options.getPerspective());
        }
        if (t > 0 && t <= length && t % Math.max(1, length / SHOTS) == 0) {
            ScreenshotRecorder.saveScreenshot(client.runDirectory,
                    String.format("%d_%d_%03d.png", chara, slot, t), client.getFramebuffer(), text -> {
                    });
        }
        if (++age > 40 + length + 30) {
            age = 0;
            index++;
        }
    }

    private static void run(MinecraftServer server, String command) {
        server.execute(() -> server.getCommandManager().executeWithPrefix(server.getCommandSource().withSilent(), command));
    }
}
