package com.sharkfin.hirechars.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.RotationAxis;

/** 自分が能力を使ったときの画面の演出。スキルごとに別 (番号 = キャラ×4 + スキル) */
final class ScreenFx {
    private static final int[] RAINBOW = {0xFF3030, 0xFF9020, 0xFFE020, 0x40E040, 0x30B0FF, 0x5050FF, 0xC050FF};
    private static final int[] LENGTH = {
            500, 700, 800, 2400,
            750, 1200, 1400, 1800,
            450, 700, 1100, 2800,
            450, 900, 1600, 2800,
            600, 1200, 1100, 4200};

    private static long start;
    private static int current = -1;

    static void play(int id) {
        if (id < 0 || id >= LENGTH.length) return;
        current = id;
        start = System.currentTimeMillis();
    }

    static void clear() {
        current = -1;
    }

    private static int argb(float alpha, int rgb) {
        return ((int) (Math.max(0f, Math.min(1f, alpha)) * 255) << 24) | rgb;
    }

    private static void box(DrawContext ctx, int x, int y, int w, int h, int color) {
        ctx.fill(x, y, x + w, y + h, color);
    }

    private static void outline(DrawContext ctx, int x, int y, int w, int h, int thick, int color) {
        box(ctx, x, y, w, thick, color);
        box(ctx, x, y + h - thick, w, thick, color);
        box(ctx, x, y + thick, thick, h - thick * 2, color);
        box(ctx, x + w - thick, y + thick, thick, h - thick * 2, color);
    }

    /** 画面のふちを色でぼかす */
    private static void edges(DrawContext ctx, int w, int h, int rgb, float alpha) {
        for (int i = 0; i < 10; i++) outline(ctx, i * 3, i * 3, w - i * 6, h - i * 6, 3, argb(alpha * (1f - i / 10f), rgb));
    }

    /** 中心を基準に回した線 (集中線や歯車の歯) */
    private static void ray(DrawContext ctx, float cx, float cy, float degrees, int from, int to, int thick, int color) {
        ctx.getMatrices().push();
        ctx.getMatrices().translate(cx, cy, 0);
        ctx.getMatrices().multiply(RotationAxis.POSITIVE_Z.rotationDegrees(degrees));
        ctx.fill(from, -thick / 2, to, thick - thick / 2, color);
        ctx.getMatrices().pop();
    }

    private static void circle(DrawContext ctx, int cx, int cy, int r, int color) {
        for (int y = -r; y <= r; y++) {
            int half = (int) Math.sqrt((double) r * r - y * y);
            box(ctx, cx - half, cy + y, half * 2 + 1, 1, color);
        }
    }

    private static void cogwheel(DrawContext ctx, int cx, int cy, int r, float turn, int color) {
        for (int i = 0; i < 48; i++) ray(ctx, cx, cy, turn + i * 7.5f, r - 6, (i / 3) % 2 == 0 ? r + 8 : r, 4, color);
    }

    static void render(DrawContext ctx, int w, int h) {
        if (current < 0) return;
        long ms = System.currentTimeMillis() - start;
        if (ms >= LENGTH[current]) {
            current = -1;
            return;
        }
        float t = ms / (float) LENGTH[current];
        float a = Math.min(1f, (1f - t) * 3f);
        int cx = w / 2;
        int cy = h / 2;
        float diagonal = (float) Math.hypot(w, h) / 2f;
        switch (current) {
            // ── 茶椅子 ──
            case 0 -> { // 画面を横切る太い筆あと
                int head = (int) (Math.min(1f, t * 2.2f) * w);
                for (int x = 0; x < head; x += 4) {
                    int y = h - h / 4 - x * h / (w * 2) + (int) (Math.sin(x * 0.05) * 3);
                    box(ctx, x, y, 4, 14 + (x * 13 % 9), argb(a * 0.45f, 0xFF8AD8));
                }
            }
            case 1 -> { // 切り取り線の枠が開く
                int bw = (int) (w * 0.75f * Math.min(1f, t * 2f));
                int bh = (int) (h * 0.7f * Math.min(1f, t * 2f));
                int move = (int) (ms / 30 % 16);
                for (int x = -16 + move; x < bw; x += 16) {
                    box(ctx, cx - bw / 2 + Math.max(0, x), cy - bh / 2, 8, 2, argb(a, 0xFFFFC0));
                    box(ctx, cx - bw / 2 + Math.max(0, x), cy + bh / 2, 8, 2, argb(a, 0xFFFFC0));
                }
                for (int y = -16 + move; y < bh; y += 16) {
                    box(ctx, cx - bw / 2, cy - bh / 2 + Math.max(0, y), 2, 8, argb(a, 0xFFFFC0));
                    box(ctx, cx + bw / 2, cy - bh / 2 + Math.max(0, y), 2, 8, argb(a, 0xFFFFC0));
                }
                for (int sx = -1; sx <= 1; sx += 2) {
                    for (int sy = -1; sy <= 1; sy += 2) box(ctx, cx + sx * bw / 2 - 4, cy + sy * bh / 2 - 4, 8, 8, argb(a, 0x50C8FF));
                }
            }
            case 2 -> { // コピーした紙が重なって貼られる
                for (int i = 0; i < 3; i++) {
                    if (t < i * 0.18f) continue;
                    outline(ctx, w / 8 + i * 18, h / 5 + i * 14, w / 5, h / 3, 2, argb(a * 0.8f, i == 2 ? 0xFF8AD8 : 0x50C8FF));
                }
            }
            case 3 -> { // 虹色の集中線と、ふちを流れる虹
                for (int i = 0; i < 56; i++) {
                    ray(ctx, cx, cy, i * (360f / 56) + ms * 0.04f, (int) (diagonal * (0.55f + (i % 5) * 0.05f)), (int) diagonal + 10,
                            3, argb(a * 0.6f, RAINBOW[i % 7]));
                }
                for (int x = 0; x < w; x += 12) {
                    int color = argb(a * 0.8f, RAINBOW[(int) ((x / 12 + ms / 60) % 7)]);
                    box(ctx, x, 0, 12, 5, color);
                    box(ctx, x, h - 5, 12, 5, color);
                }
            }
            // ── ハム ──
            case 4 -> { // 横に流れる突進の線
                for (int i = 0; i < 26; i++) {
                    int y = (i * 53 + 11) % h;
                    if (Math.abs(y - cy) < h / 6) continue;
                    int x = (int) ((w + 120) - ((ms * (2 + i % 3) + i * 97) % (w + 120))) - 60;
                    box(ctx, x, y, 60 + i % 4 * 20, 2, argb(a * 0.7f, i % 2 == 0 ? 0xFF5040 : 0xFFE0D0));
                }
            }
            case 5 -> { // 段ボール箱のふたが上下から閉じる
                int lid = (int) (h * 0.16f * Math.min(1f, t * 5f));
                box(ctx, 0, 0, w, lid, argb(a * 0.85f, 0xB08850));
                box(ctx, 0, h - lid, w, lid, argb(a * 0.85f, 0xB08850));
                box(ctx, cx - 12, 0, 24, lid, argb(a * 0.8f, 0xD8C090));
                box(ctx, cx - 12, h - lid, 24, lid, argb(a * 0.8f, 0xD8C090));
            }
            case 6 -> { // 左右に大きなバツ
                for (int s = -1; s <= 1; s += 2) {
                    float px = cx + s * w * 0.33f + (float) Math.sin(ms * 0.05) * 4;
                    ray(ctx, px, cy, 45, -30, 30, 9, argb(a * 0.85f, 0xFF3020));
                    ray(ctx, px, cy, -45, -30, 30, 9, argb(a * 0.85f, 0xFF3020));
                }
            }
            case 7 -> { // 脈打つ赤いふちと、下から昇る炎
                edges(ctx, w, h, 0xFF2010, a * (0.45f + 0.3f * (float) Math.abs(Math.sin(ms * 0.012))));
                for (int x = 0; x < w; x += 8) {
                    int flame = (int) (h * 0.08f + Math.abs(Math.sin(x * 0.7 + ms * 0.014)) * h * 0.14f);
                    box(ctx, x, h - flame, 6, flame, argb(a * 0.4f, 0xFF4010));
                    box(ctx, x + 1, h - flame / 2, 4, flame / 2, argb(a * 0.5f, 0xFFB020));
                }
            }
            // ── ハイメ ──
            case 8 -> { // 爆弾の照準
                int r = (int) (30 - 16 * t);
                for (int i = 0; i < 4; i++) ray(ctx, cx, cy, i * 90 + ms * 0.4f, r, r + 12, 3, argb(a, 0xFFA030));
            }
            case 9 -> { // 上へ噴き出す煙と下向きの勢い線
                for (int i = 0; i < 18; i++) {
                    int x = (i * 71 + 23) % w;
                    int y = (int) ((ms * (1 + i % 3) / 2 + i * 67) % h);
                    box(ctx, x, y, 2, 40, argb(a * 0.6f, 0xFFE0B0));
                }
                for (int i = 0; i < 7; i++) circle(ctx, i * w / 6, h + 6, (int) (14 + 22 * t + i % 2 * 8), argb(a * 0.45f, 0xB0B0B0));
            }
            case 10 -> { // すみで歯車が回る
                cogwheel(ctx, 30, 30, 34, ms * 0.15f, argb(a * 0.8f, 0xFFA030));
                cogwheel(ctx, w - 36, h - 36, 46, -ms * 0.1f, argb(a * 0.8f, 0xC8C8D0));
                cogwheel(ctx, w - 30, 26, 22, ms * 0.22f, argb(a * 0.8f, 0xFFD060));
            }
            case 11 -> { // 危険の縞模様が流れて、爆発の瞬間に画面が光る
                int move = (int) (ms / 20 % 24);
                for (int x = -24 + move; x < w; x += 24) {
                    for (int y = 0; y < 14; y++) {
                        box(ctx, x + y, y, 12, 1, argb(a * 0.85f, 0xFFD000));
                        box(ctx, x - y, h - 14 + y, 12, 1, argb(a * 0.85f, 0xFFD000));
                    }
                }
                if (ms > 1950 && ms < 2500) box(ctx, 0, 0, w, h, argb((2500 - ms) / 700f, 0xFFF0C0));
            }
            // ── ギン ──
            case 12 -> { // 横にずれる残像の帯
                for (int i = 0; i < 9; i++) {
                    int y = (i * 37 + 9) % h;
                    int x = (int) ((i % 2 == 0 ? t : 1 - t) * w) - w / 4;
                    box(ctx, x, y, w / 4, 3 + i % 3 * 2, argb(a * 0.45f, 0x60D8FF));
                }
            }
            case 13 -> { // 画面の中に分身の枠が4つずれて現れる
                int gap = (int) (8 + 40 * t);
                for (int i = -2; i <= 2; i++) {
                    if (i == 0) continue;
                    outline(ctx, cx + i * gap - w / 10, h / 6, w / 5, h * 2 / 3, 1, argb(a * (0.9f - Math.abs(i) * 0.25f), 0xA0E8FF));
                }
            }
            case 14 -> { // 左右のふちから氷のひびが伸びる
                for (int i = 0; i < 10; i++) {
                    float grow = Math.min(1f, t * 2.5f);
                    float px = i < 5 ? 0 : w;
                    float py = h * (i % 5) / 4f;
                    float angle = (i < 5 ? 0 : 180) + (i % 5 - 2) * 14;
                    int length = (int) ((w * 0.12f + i % 3 * 18) * grow);
                    ray(ctx, px, py, angle, 0, length, 3, argb(a * 0.85f, 0xC0F4FF));
                    ray(ctx, px, py, angle + 22, length / 3, length * 2 / 3 + 10, 2, argb(a * 0.7f, 0x60D8FF));
                }
            }
            case 15 -> { // 画面が黒と氷色に割れて、斬撃が次々に走る
                box(ctx, 0, 0, cx, h, argb(a * 0.22f, 0x000010));
                box(ctx, cx, 0, w - cx, h, argb(a * 0.18f, 0x60D8FF));
                int count = (int) Math.min(14, ms / 160);
                for (int i = 0; i <= count; i++) {
                    float fresh = Math.max(0.15f, 1f - (ms - i * 160) / 400f);
                    ray(ctx, cx + (i * 83 % 120) - 60, cy + (i * 47 % 80) - 40, i * 67 % 180, -(int) diagonal, (int) diagonal, 2,
                            argb(a * fresh, 0xE8FBFF));
                }
            }
            // ── はいせ ──
            case 16 -> { // コマンド成立: 矢じるし型の光が横に走る
                int x = (int) (t * w * 1.3f) - 40;
                for (int i = 0; i < 4; i++) {
                    ray(ctx, x - i * 22, cy + h / 4, 145, 0, 26, 7, argb(a * (1f - i * 0.2f), 0xC070FF));
                    ray(ctx, x - i * 22, cy + h / 4, 215, 0, 26, 7, argb(a * (1f - i * 0.2f), 0xC070FF));
                }
            }
            case 17 -> { // バグ: 画面に色のずれた四角が乱れる
                int seed = (int) (ms / 70);
                for (int i = 0; i < 22; i++) {
                    int n = seed * 31 + i * 97;
                    int x = (n * 53 % 997) * w / 997;
                    int y = (n * 29 % 991) * h / 991;
                    int color = i % 3 == 0 ? 0xFF20C0 : i % 3 == 1 ? 0x20FFE0 : 0x101010;
                    box(ctx, x, y, 8 + n % 60, 2 + n % 7, argb(a * 0.75f, color));
                }
            }
            case 18 -> { // ゲームのハック画面: 走査線とコマンドの帯
                for (int y = (int) (ms / 25 % 6); y < h; y += 6) box(ctx, 0, y, w, 1, argb(a * 0.22f, 0x40FF80));
                for (int i = 0; i < 12; i++) {
                    int length = (int) Math.min(30 + i * 29 % 70, Math.max(0, ms - i * 60) / 6);
                    box(ctx, 6, 30 + i * 8, length, 4, argb(a * 0.8f, 0x40FF80));
                }
                int[] buttons = {0x40E060, 0xFF4060, 0x4090FF, 0xFFD030};
                for (int i = 0; i < 4; i++) {
                    boolean on = (ms / 90) % 4 == i;
                    circle(ctx, w - 40 + new int[]{0, 14, -14, 0}[i], h / 2 + new int[]{14, 0, 0, -14}[i], on ? 8 : 6,
                            argb(a * (on ? 1f : 0.6f), buttons[i]));
                }
            }
            default -> { // 攻略本が開いてチェックが並び、最後に金の集中線
                float open = Math.min(1f, t * 8f);
                if (ms < 3500) {
                    int bw = (int) (w * 0.2f * open);
                    box(ctx, 8, h / 5, bw, h / 2, argb(0.75f, 0xF4E8C0));
                    outline(ctx, 8, h / 5, bw, h / 2, 2, argb(0.9f, 0x8040C0));
                    for (int i = 0; i < 6; i++) {
                        int y = h / 5 + 10 + i * h / 14;
                        box(ctx, 22, y, bw * 2 / 3, 3, argb(0.8f, 0x6030A0));
                        if (ms > 1500 + i * 250) {
                            ray(ctx, 14, y + 2, 45, -5, 0, 3, argb(1f, 0x20C040));
                            ray(ctx, 14, y + 2, -45, 0, 9, 3, argb(1f, 0x20C040));
                        }
                    }
                } else {
                    for (int i = 0; i < 40; i++) {
                        ray(ctx, cx, cy, i * 9 + ms * 0.03f, (int) (diagonal * 0.5f), (int) diagonal + 10, 4, argb(a * 0.7f, i % 2 == 0 ? 0xFFD030 : 0xC070FF));
                    }
                }
            }
        }
    }
}
