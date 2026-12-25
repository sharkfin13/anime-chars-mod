package com.sharkfin.hirechars.client;

import com.sharkfin.hirechars.Chara;
import com.sharkfin.hirechars.Net;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.sound.SoundEvents;


/** 当てた手応え: ヒットマーク、画面の光と寄り、当てた音 */
public final class Juice {
    private static int chara;
    private static int combo;
    private static long lastHit;
    private static long lastSound;
    private static long flashAt;
    private static float flashPower;
    private static float kick;
    private static long kickAt;

    static void hit(Net.Hit h) {
        MinecraftClient client = MinecraftClient.getInstance();
        long now = System.currentTimeMillis();
        if (now - lastHit > 2500) {
            combo = 0;
        }
        chara = h.chara();
        combo++;
        lastHit = now;
        boolean heavy = h.damage() >= 100;
        kick(heavy ? -0.09f : -0.04f);
        flash(heavy ? 0.45f : 0.2f);
        // 続けて当てるほど音が高くなる
        if (client.player != null && now - lastSound > 50) {
            lastSound = now;
            client.player.playSound(SoundEvents.ENTITY_ARROW_HIT_PLAYER, 0.45f, Math.min(2f, 0.7f + combo * 0.07f));
        }
        if (h.kill() == 1) {
            kick(-0.14f);
            flash(0.7f);
            if (client.player != null) {
                client.player.playSound(SoundEvents.ENTITY_PLAYER_ATTACK_CRIT, 1f, 0.6f);
                client.player.playSound(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 0.8f, 0.6f);
            }
        }
    }

    /** 視野を一瞬だけ広げる(+)か寄せる(-) */
    static void kick(float power) {
        kick = power;
        kickAt = System.currentTimeMillis();
    }

    static void flash(float power) {
        flashPower = power;
        flashAt = System.currentTimeMillis();
    }

    static void ready() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null) client.player.playSound(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 0.35f, 1.7f);
    }

    static void clear() {
        combo = 0;
        lastHit = 0;
        flashAt = 0;
        kickAt = 0;
    }

    /** 視野にかける倍率。アクセシビリティの「視野の効果」で弱められる */
    public static double fov() {
        float t = (System.currentTimeMillis() - kickAt) / 220f;
        if (t >= 1f) return 1.0;
        double scale = MinecraftClient.getInstance().options.getFovEffectScale().getValue();
        return 1.0 + kick * (1 - t) * (1 - t) * scale;
    }

    static void render(DrawContext ctx, int w, int h) {
        long now = System.currentTimeMillis();
        Chara[] all = Chara.values();
        int rgb = chara >= 0 && chara < all.length ? all[chara].color : 0xFFD030;
        int color = 0xFF000000 | rgb;

        // 当てた瞬間に画面のふちが光る
        float f = (now - flashAt) / 200f;
        if (f < 1f && !MinecraftClient.getInstance().options.getHideLightningFlashes().getValue()) {
            int edge = ((int) (flashPower * (1 - f) * 200) << 24) | rgb;
            int depth = h / 7;
            ctx.fillGradient(0, 0, w, depth, edge, rgb);
            ctx.fillGradient(0, h - depth, w, h, rgb, edge);
        }

        // 照準のまわりのヒットマーク
        if (now - lastHit < 160) {
            int gap = 5 + (int) ((now - lastHit) / 30);
            for (int i = 0; i < 4; i++) {
                for (int k = 0; k < 4; k++) {
                    int x = w / 2 + (i % 2 == 0 ? -1 : 1) * (gap + k);
                    int y = h / 2 + (i < 2 ? -1 : 1) * (gap + k);
                    ctx.fill(x, y, x + 2, y + 2, color);
                }
            }
        }

    }
}
