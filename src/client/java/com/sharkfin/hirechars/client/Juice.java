package com.sharkfin.hirechars.client;

import com.sharkfin.hirechars.Chara;
import com.sharkfin.hirechars.Net;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.RotationAxis;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/** 当てた手応え: ヒット数、ダメージ、擬音、画面の寄り、当てた音 */
public final class Juice {
    private static final String[] WORDS = {"ベチャッ!", "ドゴォ!", "ガキン!", "ズバッ!", "PIKO!"};

    private record Pop(String text, long born, int dx, int dy) {
    }

    private static final List<Pop> POPS = new ArrayList<>();
    private static int chara;
    private static int combo;
    private static float total;
    private static long lastHit;
    private static long lastSound;
    private static long wordAt;
    private static long koAt;
    private static long flashAt;
    private static float flashPower;
    private static float kick;
    private static long kickAt;

    static void hit(Net.Hit h) {
        MinecraftClient client = MinecraftClient.getInstance();
        long now = System.currentTimeMillis();
        if (now - lastHit > 2500) {
            combo = 0;
            total = 0;
        }
        chara = h.chara();
        combo++;
        total += h.damage() / 10f;
        lastHit = now;
        wordAt = now;
        ThreadLocalRandom r = ThreadLocalRandom.current();
        if (h.damage() > 0) POPS.add(new Pop(String.valueOf(Math.max(1, h.damage() / 10)), now, r.nextInt(-40, 41), r.nextInt(-26, 5)));
        if (POPS.size() > 12) POPS.remove(0);
        boolean heavy = h.damage() >= 100;
        kick(heavy ? -0.09f : -0.04f);
        flash(heavy ? 0.45f : 0.2f);
        // 続けて当てるほど音が高くなる
        if (client.player != null && now - lastSound > 50) {
            lastSound = now;
            client.player.playSound(SoundEvents.ENTITY_ARROW_HIT_PLAYER, 0.45f, Math.min(2f, 0.7f + combo * 0.07f));
        }
        if (h.kill() == 1) {
            koAt = now;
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
        POPS.clear();
        combo = 0;
        lastHit = 0;
        wordAt = 0;
        koAt = 0;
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

    private static void text(DrawContext ctx, String s, float x, float y, float scale, float tilt, int color) {
        ctx.getMatrices().push();
        ctx.getMatrices().translate(x, y, 0);
        ctx.getMatrices().multiply(RotationAxis.POSITIVE_Z.rotationDegrees(tilt));
        ctx.getMatrices().scale(scale, scale, 1f);
        ctx.drawTextWithShadow(MinecraftClient.getInstance().textRenderer, s, 0, 0, color);
        ctx.getMatrices().pop();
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

        // ダメージの数字
        POPS.removeIf(p -> now - p.born() > 700);
        for (Pop p : POPS) {
            float t = (now - p.born()) / 700f;
            float scale = t < 0.15f ? 2.4f - t * 6 : 1.5f;
            text(ctx, p.text(), w / 2f + 14 + p.dx(), h / 2f + p.dy() - t * 26, scale, 0, 0xFFFFE040);
        }

        // 擬音
        if (now - wordAt < 320 && chara >= 0 && chara < WORDS.length) {
            float t = (now - wordAt) / 320f;
            text(ctx, WORDS[chara], w * 0.58f, h * 0.34f, 2.8f - Math.min(t * 3, 0.8f), -12, color);
        }

        // ヒット数
        if (combo >= 2 && now - lastHit < 2500) {
            float pop = Math.max(0, 1 - (now - lastHit) / 150f);
            int x = w - 96;
            int y = h / 3;
            text(ctx, String.valueOf(combo), x, y - pop * 4, 4f + pop * 1.5f, -6, color);
            text(ctx, "HIT!", x + 34, y + 14, 2f, -6, 0xFFFFE040);
            text(ctx, "合計 " + (int) total, x, y + 36, 1f, 0, 0xFFFFE040);
            int bar = (int) (70 * (1 - (now - lastHit) / 2500f));
            ctx.fill(x, y + 48, x + bar, y + 50, color);
        }

        // とどめ
        if (now - koAt < 800) {
            float t = (now - koAt) / 800f;
            float scale = 4.5f - Math.min(t * 8, 1.5f);
            int width = MinecraftClient.getInstance().textRenderer.getWidth("K.O.!");
            text(ctx, "K.O.!", w / 2f - width * scale / 2, h * 0.2f, scale, 0, t < 0.5f ? 0xFFFF4030 : color);
        }
    }
}
