package com.sharkfin.hirechars;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.particle.DustColorTransitionParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;

/** 能力を使ったときの演出 (モーションとエフェクト) */
public final class Show {
    // モーションの番号 (クライアントの Poses と合わせる)
    private static final int SLASH = 0, THRUST = 1, POINT_UP = 2, ULT = 3, DASH = 4, CROSS = 5, THROW = 6;
    private static final int[][] POSES = {
            {SLASH, THRUST, POINT_UP, ULT},   // 茶椅子
            {DASH, CROSS, CROSS, ULT},        // ハム
            {THROW, DASH, POINT_UP, ULT},     // ハイメ
            {DASH, CROSS, THRUST, ULT},       // ギン
            {THRUST, POINT_UP, THRUST, ULT},  // はいせ
    };
    private static final int[] RAINBOW = {0xFF3030, 0xFF9020, 0xFFE020, 0x40E040, 0x30B0FF, 0x5050FF, 0xC050FF};

    static void cast(ServerPlayerEntity p, Chara c, int slot) {
        ServerWorld w = p.getServerWorld();
        for (ServerPlayerEntity other : w.getPlayers()) {
            if (other.squaredDistanceTo(p) < 64 * 64) {
                ServerPlayNetworking.send(other, new Net.Anim(p.getId(), c.ordinal(), POSES[c.ordinal()][slot]));
            }
        }
        circle(p, c, slot == 3 ? 4.0 : 1.6, slot == 3 ? 36 : 12);
        switch (c) {
            case CHAISU -> chaisu(p, slot);
            case HAM -> ham(p, slot);
            case HAIME -> haime(p, slot);
            case GIN -> gin(p, slot);
            case HAISE -> haise(p, slot);
        }
        if (slot == 3) finale(p, c);
    }

    private static ParticleEffect fade(int from, int to, float size) {
        return new DustColorTransitionParticleEffect(vec(from), vec(to), size);
    }

    private static Vector3f vec(int color) {
        return new Vector3f(((color >> 16) & 255) / 255f, ((color >> 8) & 255) / 255f, (color & 255) / 255f);
    }

    private static void dot(ServerWorld w, ParticleEffect effect, Vec3d at) {
        w.spawnParticles(effect, at.x, at.y, at.z, 1, 0, 0, 0, 0);
    }

    private static Vec3d around(Vec3d center, double angle, double radius, double height) {
        return center.add(Math.cos(angle) * radius, height, Math.sin(angle) * radius);
    }

    /** 足元で回る魔法陣。キャラごとに中の図形の角の数が違う */
    private static void circle(ServerPlayerEntity p, Chara c, double radius, int life) {
        ServerWorld w = p.getServerWorld();
        Vec3d center = p.getPos().add(0, 0.12, 0);
        int corners = new int[]{4, 8, 10, 3, 6}[c.ordinal()];
        ParticleEffect main = Fx.dust(c.color, 0.8f);
        Tasks.run(age -> {
            if (age % 3 == 0) {
                double grow = Math.min(1, (age + 3) / 8.0);
                double r = radius * grow;
                double turn = age * 0.12;
                Fx.ring(w, main, center, r);
                Fx.ring(w, main, center, r * 0.75);
                for (int i = 0; i < corners; i++) {
                    Vec3d a = around(center, turn + Math.PI * 2 * i / corners, r * 0.75, 0);
                    Vec3d b = around(center, turn + Math.PI * 2 * (i + Math.max(1, corners / 3)) / corners, r * 0.75, 0);
                    Fx.line(w, main, a, b);
                }
            }
            return age < life;
        });
    }

    /** 広がる衝撃波 */
    private static void wave(ServerWorld w, ParticleEffect effect, Vec3d center, double max, int ticks, int delay) {
        Tasks.run(age -> {
            if (age < delay) return true;
            int t = age - delay;
            Fx.ring(w, effect, center, max * (t + 1) / ticks);
            return t + 1 < ticks;
        });
    }

    /** 体のまわりを昇るらせん */
    private static void spiral(ServerPlayerEntity p, ParticleEffect effect, int strands, double radius, int life) {
        ServerWorld w = p.getServerWorld();
        Tasks.run(age -> {
            for (int s = 0; s < strands; s++) {
                for (int k = 0; k < 3; k++) {
                    double t = age + k / 3.0;
                    double angle = t * 0.55 + Math.PI * 2 * s / strands;
                    dot(w, effect, around(p.getPos(), angle, radius, (t % 14) * 0.17));
                }
            }
            return age < life && p.isAlive() && !p.isDisconnected();
        });
    }

    /** 目の前の大きな斬撃の弧 */
    private static void arc(ServerPlayerEntity p, int[] colors, double reach) {
        ServerWorld w = p.getServerWorld();
        Vec3d look = p.getRotationVector();
        Vec3d side = look.crossProduct(new Vec3d(0, 1, 0)).normalize();
        Vec3d eye = p.getEyePos().add(0, -0.4, 0);
        for (int layer = 0; layer < colors.length; layer++) {
            ParticleEffect effect = Fx.dust(colors[layer], 1.4f);
            double r = reach - layer * 0.18;
            for (double a = -1.3; a <= 1.3; a += 0.07) {
                dot(w, effect, eye.add(look.multiply(Math.cos(a) * r)).add(side.multiply(Math.sin(a) * r)).add(0, a * 0.45, 0));
            }
        }
        Fx.spawn(w, ParticleTypes.SWEEP_ATTACK, eye.add(look.multiply(reach * 0.7)), 3, 0.6, 0);
    }

    /** 四角い枠 (選択範囲っぽい見た目) */
    private static void frame(ServerWorld w, ParticleEffect effect, Vec3d center, Vec3d side, double half) {
        Vec3d up = new Vec3d(0, half, 0);
        Vec3d s = side.multiply(half);
        Vec3d[] c = {center.add(s).add(up), center.subtract(s).add(up), center.subtract(s).subtract(up), center.add(s).subtract(up)};
        for (int i = 0; i < 4; i++) {
            Fx.line(w, effect, c[i], c[(i + 1) % 4]);
            Fx.spawn(w, ParticleTypes.END_ROD, c[i], 1, 0, 0);
        }
    }

    /** 残像: 粒で作った人の形 */
    private static void ghost(ServerWorld w, Vec3d at, float yaw, ParticleEffect effect) {
        Vec3d side = Vec3d.fromPolar(0, yaw + 90);
        Vec3d neck = at.add(0, 1.45, 0);
        Vec3d hip = at.add(0, 0.75, 0);
        Fx.line(w, effect, neck, hip);
        for (int s = -1; s <= 1; s += 2) {
            Fx.line(w, effect, neck, at.add(side.multiply(0.45 * s)).add(0, 0.85, 0));
            Fx.line(w, effect, hip, at.add(side.multiply(0.25 * s)));
        }
        for (double a = 0; a < Math.PI * 2; a += 0.6) {
            dot(w, effect, at.add(side.multiply(Math.cos(a) * 0.25)).add(0, 1.72 + Math.sin(a) * 0.25, 0));
        }
    }

    private static Vec3d sideOf(ServerPlayerEntity p) {
        return Vec3d.fromPolar(0, p.getYaw() + 90);
    }

    private static Vec3d front(ServerPlayerEntity p, double distance) {
        return p.getPos().add(Vec3d.fromPolar(0, p.getYaw()).multiply(distance)).add(0, 1.2, 0);
    }

    // ───────── 茶椅子: 虹・四角い枠・絵の具 ─────────
    private static void chaisu(ServerPlayerEntity p, int slot) {
        ServerWorld w = p.getServerWorld();
        switch (slot) {
            case 0 -> {
                int color = Palette.of(p).color;
                arc(p, new int[]{color, color, 0xFFF0B0}, 3.2);
                spiral(p, Fx.dust(color, 1f), 2, 0.7, 14);
            }
            case 1 -> Tasks.run(age -> {
                if (age % 2 == 0) frame(w, fade(0x50C8FF, 0xFF8AD8, 1f), front(p, 2.2), sideOf(p), 1.6 - age * 0.12);
                return age < 10;
            });
            case 2 -> {
                for (int i = 0; i < 3; i++) {
                    frame(w, Fx.dust(RAINBOW[i * 2], 0.9f), front(p, 1.6 + i * 0.6).add(sideOf(p).multiply((i - 1) * 0.5)), sideOf(p), 0.6);
                }
                spiral(p, fade(0x50C8FF, 0xFF8AD8, 1f), 2, 0.9, 16);
            }
            default -> {
                for (int i = 0; i < RAINBOW.length; i++) spiral(p, Fx.dust(RAINBOW[i], 1.3f), 1, 0.6 + i * 0.22, 30 + i);
                Tasks.run(age -> {
                    for (int i = 0; i < 4; i++) {
                        int color = new int[]{0xFF3030, 0xFFE020, 0x40E040, 0x30B0FF}[i];
                        frame(w, Fx.dust(color, 0.8f), around(p.getPos(), age * 0.2 + i * Math.PI / 2, 2.2, 1.4), sideOf(p), 0.25);
                    }
                    return age < 30;
                });
            }
        }
    }

    // ───────── ハム: 赤いオーラ・地面の衝撃波・段ボール ─────────
    private static void ham(ServerPlayerEntity p, int slot) {
        ServerWorld w = p.getServerWorld();
        ParticleEffect aura = fade(0xFF2010, 0x300000, 2f);
        ParticleEffect cardboard = Fx.dust(0xB08850, 1.6f);
        switch (slot) {
            case 0 -> {
                wave(w, cardboard, p.getPos().add(0, 0.1, 0), 3, 5, 0);
                Tasks.run(age -> {
                    ghost(w, p.getPos(), p.getYaw(), aura);
                    Fx.spawn(w, ParticleTypes.CRIT, p.getPos().add(0, 1, 0), 10, 0.5, 0.4);
                    return age < 9;
                });
            }
            case 1 -> {
                for (int i = 0; i < 6; i++) {
                    frame(w, cardboard, around(p.getPos(), i * Math.PI / 3, 1.3, 1.1), Vec3d.fromPolar(0, i * 60), 0.45);
                }
            }
            case 2 -> {
                wave(w, aura, p.getPos().add(0, 1, 0), 3, 6, 0);
                Fx.spawn(w, ParticleTypes.ANGRY_VILLAGER, p.getPos().add(0, 2.2, 0), 6, 0.4, 0);
            }
            default -> {
                spiral(p, aura, 4, 1.0, 50);
                spiral(p, ParticleTypes.FLAME, 2, 1.4, 50);
                for (int i = 0; i < 4; i++) wave(w, ParticleTypes.FLAME, p.getPos().add(0, 0.15, 0), 7, 10, i * 6);
                Tasks.run(age -> {
                    for (int k = 0; k < 8; k++) {
                        Vec3d rock = around(p.getPos(), k * Math.PI / 4, 1.8 + age * 0.05, age * 0.12);
                        Fx.spawn(w, cardboard, rock, 2, 0.1, 0);
                    }
                    return age < 20;
                });
            }
        }
    }

    // ───────── ハイメ: 歯車・電気・花火 ─────────
    private static void gear(ServerWorld w, Vec3d center, Vec3d side, double radius, double turn) {
        ParticleEffect metal = Fx.dust(0xFFA030, 0.8f);
        Vec3d up = new Vec3d(0, 1, 0);
        for (int i = 0; i < 48; i++) {
            double a = turn + Math.PI * 2 * i / 48;
            double r = radius * ((i / 3) % 2 == 0 ? 1.0 : 1.25);
            dot(w, metal, center.add(side.multiply(Math.cos(a) * r)).add(up.multiply(Math.sin(a) * r)));
        }
    }

    private static void haime(ServerPlayerEntity p, int slot) {
        ServerWorld w = p.getServerWorld();
        Tasks.run(age -> {
            if (age % 3 == 0) {
                Vec3d back = p.getPos().add(Vec3d.fromPolar(0, p.getYaw()).multiply(-0.8)).add(0, 1.6, 0);
                gear(w, back, sideOf(p), 0.7, age * 0.2);
                gear(w, back.add(sideOf(p).multiply(1.1)).add(0, 0.5, 0), sideOf(p), 0.4, -age * 0.3);
            }
            return age < (slot == 3 ? 40 : 12);
        });
        Fx.spawn(w, ParticleTypes.ELECTRIC_SPARK, p.getPos().add(0, 1, 0), 30, 0.5, 0.6);
        switch (slot) {
            case 1 -> wave(w, ParticleTypes.CLOUD, p.getPos().add(0, 0.2, 0), 3.5, 6, 0);
            case 2 -> Fx.spawn(w, ParticleTypes.FIREWORK, p.getPos().add(0, 2.2, 0), 50, 0.2, 0.2);
            case 3 -> {
                spiral(p, ParticleTypes.ELECTRIC_SPARK, 3, 1.2, 40);
                Tasks.run(age -> {
                    if (age % 8 == 0) {
                        Fx.spawn(w, ParticleTypes.FIREWORK, around(p.getPos(), age * 0.4, 3, 2 + age * 0.06), 30, 0.1, 0.2);
                        Fx.spawn(w, ParticleTypes.LARGE_SMOKE, p.getPos().add(0, 0.5, 0), 12, 0.6, 0.05);
                    }
                    return age < 40;
                });
            }
            default -> {
            }
        }
    }

    // ───────── ギン: 残像・青いひび ─────────
    private static void crack(ServerWorld w, Vec3d from, Vec3d direction, ParticleEffect effect) {
        Vec3d at = from;
        for (int i = 0; i < 6; i++) {
            Vec3d next = at.add(direction.multiply(0.55))
                    .add((w.random.nextDouble() - 0.5) * 0.7, (w.random.nextDouble() - 0.5) * 0.3, (w.random.nextDouble() - 0.5) * 0.7);
            Fx.line(w, effect, at, next);
            at = next;
        }
    }

    private static void gin(ServerPlayerEntity p, int slot) {
        ServerWorld w = p.getServerWorld();
        ParticleEffect blue = fade(0xC0F4FF, 0x2060A0, 0.9f);
        // 動いた跡に人の形の残像を残す
        Tasks.run(age -> {
            if (age % 3 == 0) ghost(w, p.getPos(), p.getYaw(), blue);
            return age < (slot == 3 ? 48 : 15) && p.isAlive() && !p.isDisconnected();
        });
        int cracks = slot == 3 ? 12 : slot == 2 ? 6 : 3;
        for (int i = 0; i < cracks; i++) {
            double a = Math.PI * 2 * i / cracks;
            crack(w, p.getPos().add(0, 0.15, 0), new Vec3d(Math.cos(a), 0, Math.sin(a)), blue);
        }
        Fx.spawn(w, ParticleTypes.SNOWFLAKE, p.getPos().add(0, 1, 0), 25, 0.5, 0.15);
        if (slot == 3) {
            for (int i = 0; i < 6; i++) ghost(w, around(p.getPos(), i * Math.PI / 3, 2.5, 0), i * 60 + 90, blue);
            spiral(p, ParticleTypes.END_ROD, 2, 1.0, 30);
        }
    }

    // ───────── はいせ: ルーン・本・コントローラーのボタン ─────────
    private static void haise(ServerPlayerEntity p, int slot) {
        ServerWorld w = p.getServerWorld();
        ParticleEffect purple = fade(0xE0A0FF, 0x401080, 1.1f);
        Fx.spawn(w, ParticleTypes.ENCHANT, p.getPos().add(0, 2.2, 0), 80, 0.6, 1.2);
        spiral(p, purple, 2, 0.9, slot == 3 ? 50 : 14);
        // 〇×□△の代わりに色の付いた4つのボタンが回る
        Tasks.run(age -> {
            int[] colors = {0x40E060, 0xFF4060, 0x4090FF, 0xFFD030};
            for (int i = 0; i < 4; i++) {
                Fx.spawn(w, Fx.dust(colors[i], 1.8f), around(p.getPos(), age * 0.25 + i * Math.PI / 2, 1.4, 1.2), 2, 0.04, 0);
            }
            return age < (slot == 3 ? 40 : 12);
        });
        if (slot == 1 || slot == 3) {
            // 舞い散るページ
            for (int i = 0; i < 10; i++) {
                double a = Math.PI * 2 * i / 10;
                frame(w, Fx.dust(0xF0E0B0, 0.6f), around(p.getPos(), a, 1.9, 0.8 + (i % 3) * 0.5),
                        new Vec3d(-Math.sin(a), 0, Math.cos(a)), 0.22);
            }
        }
        if (slot == 3) {
            // 大きな一時停止マーク
            Vec3d up = p.getPos().add(0, 3.6, 0);
            for (int s = -1; s <= 1; s += 2) {
                for (double x = 0.25; x <= 0.65; x += 0.2) {
                    Fx.line(w, Fx.dust(0xC070FF, 1.6f), up.add(sideOf(p).multiply(x * s)), up.add(sideOf(p).multiply(x * s)).add(0, 1.5, 0));
                }
            }
        }
    }

    /** 奥義の仕上げ: 光の柱と3重の衝撃波 */
    private static void finale(ServerPlayerEntity p, Chara c) {
        ServerWorld w = p.getServerWorld();
        Vec3d center = p.getPos();
        Fx.spawn(w, ParticleTypes.FLASH, center.add(0, 1.5, 0), 1, 0, 0);
        for (double y = 0; y < 9; y += 0.25) {
            Fx.spawn(w, fade(c.color, 0xFFF0C0, 2.5f), center.add(0, y, 0), 4, 0.3, 0);
            if (y % 1 == 0) Fx.spawn(w, ParticleTypes.END_ROD, center.add(0, y, 0), 3, 0.4, 0.04);
        }
        for (int i = 0; i < 3; i++) wave(w, Fx.dust(c.color, 1.8f), center.add(0, 0.3 + i * 0.6, 0), 9, 12, i * 5);
        Fx.sound(p, "entity.lightning_bolt.thunder", 0.5f, 1.6f);
    }
}
