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
    private static final int[] RAINBOW = {0xFF3030, 0xFF9020, 0xFFE020, 0x40E040, 0x30B0FF, 0x5050FF, 0xC050FF};

    static void cast(ServerPlayerEntity p, Chara c, int slot) {
        ServerWorld w = p.getServerWorld();
        // モーションと画面の演出は スキルごとに別の番号 (キャラ×4 + スキル)
        anim(p, c, c.ordinal() * 4 + slot);
        castFx(p, c.ordinal(), slot);
        switch (c) {
            case CHAISU -> chaisu(p, slot);
            case HAM -> ham(p, slot);
            case HAIME -> haime(p, slot);
            case GIN -> gin(p, slot);
            case HAISE -> haise(p, slot);
        }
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

    /** 広がる衝撃波 */
    private static void wave(ServerWorld w, ParticleEffect effect, Vec3d center, double max, int ticks, int delay) {
        Tasks.run(age -> {
            if (age < delay) return true;
            int t = age - delay;
            Fx.ring(w, effect, center, max * (t + 1) / ticks);
            return t + 1 < ticks;
        });
    }

    /** 技が当たった場所の演出 (kind はキャラの番号) */
    static void impact(ServerWorld w, int kind, Vec3d at) {
        int[] theme = {0xFF4060, 0xFF3010, 0xFFB030, 0xFFF0A0, 0x60F0FF};
        Fx.sprite(w, Particles.IMPACT, at, 0xFFFFFF, 0.55, w.random.nextDouble() * 6);
        Fx.sprite(w, Particles.IMPACT, at, theme[kind], 0.95, w.random.nextDouble() * 6);
        if (kind == 0) {
            Fx.sprite(w, Particles.INK, at, theme[kind], 0.55, w.random.nextDouble() * 6);
            for (int i = 0; i < 4; i++) drip(w, around(at, i * 1.6, 0.45, 0), theme[kind]);
            Fx.soundAt(w, at, "entity.slime.squish", 0.8f, 1.2f);
        }
        if (kind == 1) {
            for (int i = 0; i < 4; i++) Fx.sprite(w, Particles.AURA, around(at, i * 1.6, 0.4, -0.4), theme[kind], 0.35, 0);
            Fx.soundAt(w, at, "entity.player.attack.crit", 1f, 0.6f);
        }
        if (kind == 2) {
            for (int i = 0; i < 3; i++) Fx.sprite(w, Particles.GEAR, around(at, i * 2.1, 0.7, 0.2 * i), 0xC8C8D0, 0.22, i);
            Fx.spawn(w, ParticleTypes.ELECTRIC_SPARK, at, 14, 0.4, 0.3);
            Fx.soundAt(w, at, "block.anvil.land", 0.35f, 1.8f);
        }
        if (kind == 3) {
            Fx.sprite(w, Particles.SLASH, at, 0xFFF4C0, 0.9, w.random.nextDouble() * 6);
            for (int i = 0; i < 4; i++) Fx.sprite(w, Particles.SPARK, around(at, i * 1.6, 0.8, 0.3), 0xFFFFFF, 0.35, 0);
            Fx.soundAt(w, at, "block.amethyst_block.hit", 1.4f, 1.6f);
        }
        if (kind == 4) {
            for (int i = 0; i < 2; i++) Fx.sprite(w, Particles.BIT, around(at, i * 3.1, 0.5, 0.3), theme[kind], 0.25, w.random.nextDouble() * 4);
            Fx.soundAt(w, at, "block.note_block.bit", 1f, 1.9f);
        }
    }

    /** 飛びこんで打ちこむ拳の衝撃 */
    static void punch(ServerWorld w, Vec3d at) {
        Fx.sprite(w, Particles.IMPACT, at, 0xFFFFFF, 1.4, 0);
        Fx.sprite(w, Particles.IMPACT, at, 0xFF3010, 2.4, 0.4);
        Fx.sprite(w, Particles.RING, at.add(0, -0.85, 0), 0xFF8020, 3.2, 0);
        Fx.spawn(w, ParticleTypes.EXPLOSION, at, 2, 0.3, 0);
    }

    /** とどめ: 大きくはじける */
    static void ko(ServerWorld w, int kind, Vec3d at) {
        int[] theme = {0xFF4060, 0xFF3010, 0xFFB030, 0xFFF0A0, 0x60F0FF};
        Fx.sprite(w, Particles.IMPACT, at, theme[kind], 2.0, 0.2);
        Fx.sprite(w, Particles.GLOW, at, theme[kind], 1.6, 0);
        Fx.sprite(w, Particles.RING, at.add(0, -0.7, 0), theme[kind], 2.2, 0);
        for (int i = 0; i < 12; i++) Fx.sprite(w, Particles.SPARK, around(at, i * 0.524, 1.5, (i % 3) * 0.6 - 0.4), 0xFFF4B0, 0.55, 0);
        Fx.soundAt(w, at, "entity.firework_rocket.blast", 1.4f, 0.9f);
        Fx.soundAt(w, at, "block.glass.break", 0.9f, 0.7f);
    }

    /** 技を出した瞬間の演出。奥義は衝撃波が3回広がる */
    static void castFx(ServerPlayerEntity p, int kind, int slot) {
        ServerWorld w = p.getServerWorld();
        int[] theme = {0xFF4060, 0xFF3010, 0xFFB030, 0xFFF0A0, 0x60F0FF};
        Vec3d feet = p.getPos().add(0, 0.12, 0);
        Fx.sprite(w, Particles.RING, feet, theme[kind], 1.6, 0);
        if (slot == 0) {
            Fx.sprite(w, Particles.SLASH, front(p, 1.6), theme[kind], 1.3, -0.5);
            Fx.sprite(w, Particles.SLASH, front(p, 1.9), 0xFFFFFF, 0.9, 2.4);
        }
        if (slot == 3) {
            Fx.sprite(w, Particles.RING, feet, 0xFFFFFF, 4, 0);
            Tasks.later(4, () -> Fx.sprite(w, Particles.RING, feet, theme[kind], 6, 0));
            Tasks.later(8, () -> Fx.sprite(w, Particles.RING, feet, theme[kind], 8, 0));
            Fx.sprite(w, Particles.GLOW, feet.add(0, 1, 0), theme[kind], 2.6, 0);
            for (int i = 0; i < 10; i++) Fx.sprite(w, Particles.SPARK, around(feet, i * 0.628, 2.2, 0.4 + (i % 3) * 0.7), 0xFFFFFF, 0.55, 0);
            Fx.soundAt(w, feet, "entity.lightning_bolt.impact", 0.8f, 0.7f);
            Fx.soundAt(w, feet, "block.end_portal.spawn", 0.5f, 1.6f);
        }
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

    // ───────── チョコ: インクとパソコン ─────────

    /** インクが飛び散った跡 */
    static void splat(ServerWorld w, Vec3d at, int color, double radius) {
        Fx.sprite(w, Particles.INK, at, color, radius * 0.9, radius * 5);
        for (int i = 0; i < 5; i++) {
            Vec3d side = around(at, i * 2.4, radius * (0.6 + i * 0.12), 0.2 + (i % 3) * 0.3);
            Fx.sprite(w, Particles.INK, side, color, radius * 0.22, i);
        }
        Fx.spawn(w, ParticleTypes.SQUID_INK, at, 6, radius * 0.4, 0.08);
    }

    /** 垂れるインク */
    static void drip(ServerWorld w, Vec3d from, int color) {
        Fx.sprite(w, Particles.DROP, from, color, 0.13, 0);
    }

    /** 太い筆で一気に描く線。描いたあとからインクが垂れる */
    static void brush(ServerPlayerEntity p, int color, double reach, double tilt, int delay) {
        ServerWorld w = p.getServerWorld();
        Vec3d look = p.getRotationVector();
        Vec3d side = sideOf(p);
        Vec3d eye = p.getEyePos().add(0, -0.5, 0);
        Tasks.run(age -> {
            if (age < delay) return true;
            int t = age - delay;
            for (int k = 0; k < 3; k++) {
                double a = -1.4 + (t * 3 + k) * 0.17;
                Vec3d at = eye.add(look.multiply(Math.cos(a) * reach)).add(side.multiply(Math.sin(a) * reach)).add(0, a * tilt, 0);
                Fx.sprite(w, Particles.DAB, at, color, (0.55 - Math.abs(a) * 0.2) * (reach >= 4 ? 1.45 : 1), -0.35);
                if (k == 1 && t % 2 == 0) drip(w, at.add(0, -0.25, 0), color);
            }
            return t < 5;
        });
    }

    /** 選択範囲: 点線が流れる四角と、角の取っ手 */
    static void selection(ServerWorld w, Vec3d center, Vec3d side, double halfW, double halfH, int phase) {
        Vec3d up = new Vec3d(0, halfH, 0);
        Vec3d s = side.multiply(halfW);
        Vec3d[] c = {center.add(s).add(up), center.subtract(s).add(up), center.subtract(s).subtract(up), center.add(s).subtract(up)};
        for (int i = 0; i < 4; i++) {
            Vec3d a = c[i];
            Vec3d b = c[(i + 1) % 4];
            int steps = (int) Math.max(1, a.distanceTo(b) * 8);
            for (int k = 0; k <= steps; k++) {
                if ((k + phase) % 4 < 2) dot(w, Fx.dust(0xFFFFFF, 0.7f), a.lerp(b, (double) k / steps));
            }
            dot(w, Fx.dust(0x30A0FF, 2.0f), a);
            dot(w, Fx.dust(0x30A0FF, 1.6f), a.lerp(b, 0.5));
        }
    }

    /** マウスの矢印カーソル (tip が先端) */
    static void cursor(ServerWorld w, Vec3d tip, Vec3d side) {
        Fx.sprite(w, Particles.CURSOR, tip, 0xFFFFFF, 0.75, 0);
    }

    /** パソコンのウィンドウ */
    static void pcWindow(ServerWorld w, Vec3d center, Vec3d side, double halfW, double halfH) {
        Fx.sprite(w, Particles.WINDOW, center, 0xFFFFFF, halfW * 1.1, 0);
    }

    private static void chaisu(ServerPlayerEntity p, int slot) {
        ServerWorld w = p.getServerWorld();
        Vec3d side = sideOf(p);
        switch (slot) {
            case 0 -> {
                int color = Palette.of(p).color;
                brush(p, color, 4.0, 0.45, 0);
                Tasks.later(5, () -> splat(w, front(p, 4.2), color, 1.0));
                Fx.sound(p, "entity.slime.squish", 1f, 1.2f);
            }
            case 1 -> {
                // カーソルが斜めにドラッグして、選択範囲が広がる
                Tasks.run(age -> {
                    double k = Math.min(1, (age + 1) / 8.0);
                    Vec3d at = front(p, 2.4);
                    selection(w, at, side, 1.7 * k, 1.1 * k, age);
                    cursor(w, at.add(side.multiply(1.7 * k)).add(0, -1.1 * k, 0), side);
                    return age < 13;
                });
                Fx.sound(p, "ui.button.click", 1f, 1.6f);
            }
            case 2 -> {
                // ウィンドウが2枚重なって開き、下で読み込みバーが伸びる
                Tasks.run(age -> {
                    if (age % 2 == 0) {
                        pcWindow(w, front(p, 1.8).add(side.multiply(-0.7)).add(0, 0.5, 0), side, 0.6, 0.45);
                        if (age > 5) pcWindow(w, front(p, 1.6).add(side.multiply(0.7)).add(0, 0.2, 0), side, 0.6, 0.45);
                        Vec3d bar = front(p, 1.6).add(side.multiply(-0.9)).add(0, -0.6, 0);
                        holo(w, Fx.dust(0x40E060, 1.3f), bar, bar.add(side.multiply(1.8 * Math.min(1, age / 14.0))));
                    }
                    return age < 16;
                });
                Fx.sound(p, "ui.button.click", 1f, 1.9f);
            }
            default -> {
                // 隕石は Gear.gacha が降らせる
                for (int i = 0; i < RAINBOW.length; i++) brush(p, RAINBOW[i], 2.0 + i * 0.3, 0.25 + i * 0.05, i * 2);
            }
        }
    }

    /** ガチャの隕石。shown の色で降り始めて、途中で rank の色に変わることがある */
    static void meteor(ServerPlayerEntity p, int rank, int shown, Vec3d land) {
        ServerWorld w = p.getServerWorld();
        int[] theme = {0xC8C8D8, 0x30A0FF, 0xFFC020, 0xFF50D0};
        Vec3d start = land.add(Vec3d.fromPolar(0, p.getYaw()).multiply(14)).add(0, 24, 0);
        Vec3d tail = start.subtract(land).normalize();
        Fx.soundAt(w, land, "entity.firework_rocket.launch", 3f, 0.5f);
        Fx.soundAt(w, land, "block.end_portal.spawn", 1f, 1.4f);
        gachaStage(w, land, theme[shown]);
        Tasks.run(age -> {
            if (age < 46) {
                double k = age / 46.0;
                Vec3d at = start.lerp(land.add(0, 0.8, 0), k * 0.5 + k * k * 0.5);
                int now = age < 24 ? shown : rank;
                int color = now == 3 ? RAINBOW[age % 7] : theme[now];
                Fx.sprite(w, Particles.GLOW, at, color, 4.0 + now * 0.7, 0);
                Fx.sprite(w, Particles.METEOR, at, color, 2.4 + now * 0.2, age * 0.45);
                for (int i = 1; i <= 5; i++) {
                    Fx.sprite(w, Particles.GLOW, at.add(tail.multiply(i * 1.3)), now == 3 ? RAINBOW[(age + i) % 7] : color, 2.6 - i * 0.35, 0);
                }
                for (int i = 0; i < 3; i++) {
                    Fx.sprite(w, Particles.SPARK, at.add(tail.multiply(2.5 + i)).add((w.random.nextDouble() - 0.5) * 4, (w.random.nextDouble() - 0.5) * 4, (w.random.nextDouble() - 0.5) * 4), color, 0.9, 0);
                }
                // 落ちる場所がどんどん光る
                if (age % 8 == 0) Fx.sprite(w, Particles.RING, land.add(0, 0.14, 0), color, 2.0 + k * 6, 0);
                if (age % 3 == 0) Fx.soundAt(w, land, "block.note_block.hat", 3f, 0.6f + age * 0.03f);
                // 色が変わる瞬間
                if (age == 24 && rank != shown) {
                    Fx.sprite(w, Particles.IMPACT, at, 0xFFFFFF, 7.0, 0);
                    Fx.sprite(w, Particles.IMPACT, at, theme[rank], 9.0, 0.4);
                    Fx.sprite(w, Particles.RING, land.add(0, 0.18, 0), theme[rank], 10, 0);
                    Fx.soundAt(w, land, "block.amethyst_block.chime", 4f, 0.8f);
                    Fx.soundAt(w, land, "entity.player.levelup", 3f, 1.8f);
                    Fx.soundAt(w, land, "entity.lightning_bolt.thunder", 1f, 1.5f);
                }
                return true;
            }
            gachaBoom(p, rank, theme[rank], land);
            return false;
        });
    }

    /** ガチャを回した瞬間: 足元に大きな輪、まわりに光の柱、小さな流れ星 */
    private static void gachaStage(ServerWorld w, Vec3d land, int base) {
        Fx.sprite(w, Particles.RING, land.add(0, 0.12, 0), base, 8, 0);
        Tasks.run(age -> {
            // 12本の光の柱が順番に立つ
            if (age % 3 == 0 && age < 36) {
                double angle = age / 3 * 0.5236;
                for (double y = 0.4; y < 6; y += 0.8) {
                    Fx.sprite(w, Particles.GLOW, around(land, angle, 9, y), RAINBOW[(age / 3) % 7], 0.8, 0);
                }
                Fx.soundAt(w, around(land, angle, 9, 1), "block.note_block.bell", 2f, 0.6f + age * 0.035f);
            }
            // 空から小さな流れ星
            if (age % 2 == 0) {
                Vec3d from = around(land, age * 1.9, 4 + (age % 7) * 1.5, 9 - (age % 5));
                Fx.sprite(w, Particles.METEOR, from, RAINBOW[age % 7], 0.6, age * 0.7);
                Fx.sprite(w, Particles.SPARK, from.add(0, 0.9, 0), 0xFFFFFF, 0.5, 0);
            }
            return age < 44;
        });
    }

    /** 着弾: 何重もの衝撃波、空まで届く光、花火 */
    private static void gachaBoom(ServerPlayerEntity p, int rank, int color, Vec3d land) {
        ServerWorld w = p.getServerWorld();
        Fx.sprite(w, Particles.RING, land.add(0, 0.12, 0), color, 9 + rank * 2.5, 0);
        Fx.sprite(w, Particles.RING, land.add(0, 0.18, 0), 0xFFFFFF, 7, 0);
        Fx.sprite(w, Particles.IMPACT, land.add(0, 1.6, 0), color, 6.0 + rank * 1.4, 0.3);
        Fx.sprite(w, Particles.IMPACT, land.add(0, 1.6, 0), 0xFFFFFF, 4.0, 0);
        Fx.sprite(w, Particles.GLOW, land.add(0, 2, 0), color, 7.0 + rank, 0);
        Fx.spawn(w, ParticleTypes.EXPLOSION, land.add(0, 0.8, 0), 14, 2.5, 0);
        Fx.spawn(w, ParticleTypes.CLOUD, land.add(0, 0.2, 0), 120, 2.0, 0.25);
        Fx.spawn(w, ParticleTypes.FIREWORK, land.add(0, 1.5, 0), 100, 0.5, 0.6);
        Fx.soundAt(w, land, "entity.generic.explode", 3f, 0.7f);
        Fx.soundAt(w, land, "entity.lightning_bolt.thunder", 2f, 0.8f);
        if (rank >= 2) Fx.soundAt(w, land, "ui.toast.challenge_complete", 2f, 1f);
        if (rank == 3) rainbowFinale(p);
        Tasks.run(age -> {
            // 衝撃波が何度も広がる
            if (age % 6 == 0 && age < 30) {
                Fx.sprite(w, Particles.RING, land.add(0, 0.14 + age * 0.004, 0), rank == 3 ? RAINBOW[(age / 6) % 7] : color, 6 + age * 0.35, 0);
            }
            // 空まで届く光の柱
            if (age % 5 == 0) {
                for (int i = 0; i < 11 + rank * 3; i++) {
                    Fx.sprite(w, Particles.GLOW, land.add(0, 0.5 + i * 1.1, 0), rank == 3 ? RAINBOW[(i + age / 5) % 7] : color, 1.6 + rank * 0.25, 0);
                }
            }
            // まわりの空に花火
            if (age % 4 == 0 && age < 12 + rank * 12) {
                Vec3d sky = around(land, age * 1.3, 6 + (age % 12) * 0.6, 4 + (age % 8) * 0.8);
                int c = rank == 3 ? RAINBOW[(age / 4) % 7] : color;
                Fx.sprite(w, Particles.IMPACT, sky, c, 2.6, age * 0.3);
                Fx.sprite(w, Particles.GLOW, sky, c, 2.0, 0);
                for (int i = 0; i < 10; i++) {
                    Fx.sprite(w, Particles.SPARK, around(sky, i * 0.628, 2.2, (i % 3) - 1.0), c, 0.8, 0);
                }
                Fx.soundAt(w, sky, "entity.firework_rocket.blast", 2.5f, 0.8f + (age % 8) * 0.06f);
                Fx.soundAt(w, sky, "entity.firework_rocket.twinkle", 1.5f, 1f);
            }
            Fx.sprite(w, Particles.SPARK, around(land, age * 0.7, 2.0 + (age % 6) * 0.4, 0.6 + (age % 14) * 0.3), 0xFFFFFF, 0.6, 0);
            return age < 60;
        });
    }

    // ───────── ハム: オーラ ─────────

    /** 体を包んで立ちのぼるオーラ */
    static void aura(ServerPlayerEntity p, int ticks, double radius, double height) {
        ServerWorld w = p.getServerWorld();
        Tasks.run(age -> {
            for (int i = 0; i < 4; i++) {
                double a = i * Math.PI / 2 + age * 0.55;
                Vec3d at = around(p.getPos(), a, radius, 0.25 + ((age + i * 3) % 5) * height * 0.08);
                Fx.sprite(w, Particles.AURA, at, i % 2 == 0 ? 0xFF2810 : 0xFF8020, 0.22 + height * 0.09, 0);
            }
            if (age % 4 == 0) Fx.sprite(w, Particles.GLOW, p.getPos().add(0, 1, 0), 0xFF3010, radius * 1.1, 0);
            return age < ticks && p.isAlive() && !p.isDisconnected();
        });
    }

    /** 投げた相手が引く赤い尾 */
    static void trail(ServerWorld w, Vec3d at) {
        Fx.sprite(w, Particles.GLOW, at, 0xFF4010, 1.0, 0);
        Fx.spawn(w, ParticleTypes.CLOUD, at, 3, 0.2, 0.02);
    }

    /** 投げた相手が落ちた衝撃 */
    static void throwLand(ServerWorld w, Vec3d at) {
        Vec3d ground = at.add(0, 0.15, 0);
        Fx.sprite(w, Particles.RING, ground, 0xFF3010, 4.5, 0);
        Fx.sprite(w, Particles.RING, ground, 0xFFFFFF, 3, 0);
        Fx.sprite(w, Particles.IMPACT, ground.add(0, 0.8, 0), 0xFFB060, 3, 0.3);
        Fx.spawn(w, ParticleTypes.EXPLOSION, ground.add(0, 0.6, 0), 3, 0.8, 0);
        for (int i = 0; i < 8; i++) {
            crack(w, ground, new Vec3d(Math.cos(i * 0.785), 0, Math.sin(i * 0.785)), Fx.dust(0x806040, 1.6f));
        }
        scraps(w, ground.add(0, 0.6, 0));
    }

    /** オーラ全開中の爆炎 */
    static void rageBurst(ServerWorld w, Vec3d at) {
        Fx.sprite(w, Particles.RING, at.add(0, -0.7, 0), 0xFF2010, 5.0, 0);
        Fx.sprite(w, Particles.IMPACT, at, 0xFF2010, 3.2, 0.5);
        Fx.sprite(w, Particles.IMPACT, at, 0xFFC040, 1.8, 0);
        Fx.sprite(w, Particles.GLOW, at, 0xFF4010, 2.6, 0);
        for (int i = 0; i < 8; i++) Fx.sprite(w, Particles.AURA, around(at, i * 0.785, 1.6, -0.3), i % 2 == 0 ? 0xFF2810 : 0xFF8020, 0.8, 0);
        Fx.spawn(w, ParticleTypes.FLAME, at, 30, 0.6, 0.18);
        Fx.soundAt(w, at, "entity.blaze.shoot", 1.2f, 0.7f);
    }

    /** オーラ全開タックルの炎の足あと */
    static void rageStep(ServerWorld w, Vec3d at) {
        Fx.sprite(w, Particles.RING, at.add(0, 0.12, 0), 0xFF5010, 2.4, 0);
        Fx.sprite(w, Particles.AURA, at.add(0, 0.7, 0), 0xFF2810, 1.2, 0);
        Fx.sprite(w, Particles.GLOW, at.add(0, 0.9, 0), 0xFF6010, 1.6, 0);
    }

    /** 地面を蹴り割る */
    static void leapKick(ServerWorld w, Vec3d at, boolean rage) {
        Vec3d feet = at.add(0, 0.15, 0);
        Fx.sprite(w, Particles.RING, feet, 0xFF3010, rage ? 6.0 : 3.8, 0);
        Fx.sprite(w, Particles.RING, feet, 0xFFFFFF, 2.6, 0);
        Fx.sprite(w, Particles.IMPACT, feet.add(0, 0.4, 0), 0xFFB060, rage ? 3.4 : 2.2, 0.3);
        for (int i = 0; i < 8; i++) {
            crack(w, feet, new Vec3d(Math.cos(i * 0.785), 0, Math.sin(i * 0.785)), Fx.dust(0x806040, 1.6f));
        }
        Fx.spawn(w, ParticleTypes.CLOUD, feet, 50, 0.8, 0.2);
        Fx.spawn(w, ParticleTypes.EXPLOSION, feet, 3, 0.8, 0);
        Fx.soundAt(w, at, "entity.generic.explode", 1f, 1.4f);
        Fx.soundAt(w, at, "entity.ravager.step", 1.4f, 0.6f);
    }

    /** どすんと着地する */
    static void leapLand(ServerWorld w, Vec3d at, boolean rage) {
        Vec3d feet = at.add(0, 0.15, 0);
        Fx.sprite(w, Particles.RING, feet, 0xFF8020, rage ? 7.0 : 3.4, 0);
        Fx.sprite(w, Particles.RING, feet, 0xFFFFFF, 2.2, 0);
        Fx.spawn(w, ParticleTypes.CLOUD, feet, 30, 0.7, 0.15);
        Fx.soundAt(w, at, "entity.iron_golem.damage", 1.2f, 0.6f);
    }

    /** 止まった相手がはじけ飛ぶ瞬間 */
    static void smashOff(ServerWorld w, Vec3d at) {
        Fx.sprite(w, Particles.IMPACT, at, 0xFFFFFF, 1.6, 0.2);
        Fx.sprite(w, Particles.RING, at.add(0, -0.7, 0), 0xFF8020, 2.6, 0);
        Fx.soundAt(w, at, "entity.zombie.attack_iron_door", 0.7f, 0.7f);
        Fx.soundAt(w, at, "entity.player.attack.crit", 1.2f, 0.6f);
    }

    /** ぶっ飛んでいく相手の跡 */
    static void blown(ServerWorld w, Vec3d at, int age) {
        Fx.sprite(w, Particles.GLOW, at, 0xFF5010, 0.9, 0);
        Fx.sprite(w, Particles.SPARK, at, 0xFFFFFF, 0.5, 0);
        Fx.spawn(w, ParticleTypes.CLOUD, at, 3, 0.15, 0.02);
        if (age == 1) Fx.sprite(w, Particles.IMPACT, at, 0xFFB060, 1.8, 0.4);
    }

    /** ぶん回している間の風 */
    static void swing(ServerWorld w, Vec3d at, int age) {
        Fx.sprite(w, Particles.SLASH, at, 0xFF6020, 1.8, age * 1.05);
        Fx.sprite(w, Particles.GLOW, at, 0xFF3010, 1.2, 0);
        if (age % 6 == 0) {
            Fx.sprite(w, Particles.RING, at.add(0, -1.2, 0), 0xFF8020, 3.4, 0);
            Fx.soundAt(w, at, "entity.player.attack.sweep", 1.4f, 0.6f + age * 0.02f);
        }
    }

    /** はるか遠くへ飛んでいく相手の光の尾 */
    static void flyingStar(ServerWorld w, Vec3d at) {
        Fx.far(w, Particles.GLOW, at, 0xFF4010, 2.4, 0);
        Fx.far(w, Particles.SPARK, at, 0xFFFFFF, 1.2, 0);
    }

    /** かなたで星になる */
    static void starBurst(ServerWorld w, Vec3d at) {
        Fx.far(w, Particles.GLOW, at, 0xFFF4B0, 9.0, 0);
        Fx.far(w, Particles.SPARK, at, 0xFFFFFF, 8.0, 0);
        Fx.far(w, Particles.IMPACT, at, 0xFF3010, 7.0, 0.4);
        Fx.far(w, Particles.RING, at, 0xFFC040, 9.0, 0);
        for (int i = 0; i < 8; i++) Fx.far(w, Particles.SPARK, around(at, i * 0.785, 5.0, (i % 3) * 2.0 - 2.0), 0xFFE060, 2.4, 0);
    }

    /** はじけた箱が小さくなって飛び散る */
    private static void scraps(ServerWorld w, Vec3d from) {
        Tasks.run(age -> {
            for (int i = 0; i < 6; i++) {
                Vec3d at = around(from, i * 1.047, 0.5 + age * 0.4, age * 0.35 - age * age * 0.045);
                Fx.sprite(w, Particles.BOX, at, 0xFFFFFF, 0.35, age * 0.7 + i);
            }
            return age < 8;
        });
    }

    private static void ham(ServerPlayerEntity p, int slot) {
        ServerWorld w = p.getServerWorld();
        ParticleEffect red = fade(0xFF2010, 0x300000, 2f);
        ParticleEffect cardboard = Fx.dust(0xB08850, 1.6f);
        // オーラ全開中は、技を出すたびに炎が噴き上がる
        boolean rage = slot < 3 && Skills.raging(p);
        if (rage) {
            aura(p, 36, 1.0, 3.0);
            rageBurst(w, p.getPos().add(0, 0.9, 0));
        }
        switch (slot) {
            case 0 -> {
                // 地面を蹴り割る
                Vec3d feet = p.getPos().add(0, 0.15, 0);
                Fx.sprite(w, Particles.RING, feet, 0xFF3010, 3.2, 0);
                Fx.sprite(w, Particles.RING, feet, 0xFFFFFF, 2.0, 0);
                Fx.sprite(w, Particles.IMPACT, feet.add(0, 0.4, 0), 0xFFB060, 1.8, 0.3);
                for (int i = 0; i < 8; i++) {
                    double a = Math.PI * 2 * i / 8;
                    crack(w, feet, new Vec3d(Math.cos(a), 0, Math.sin(a)), Fx.dust(0x806040, 1.6f));
                }
                Tasks.run(age -> {
                    if (age < 3) return true;
                    if (age == 3) {
                        aura(p, 10, 0.9, 2.4);
                        wave(w, red, p.getPos().add(0, 0.1, 0), 3, 5, 0);
                    }
                    ghost(w, p.getPos(), p.getYaw(), red);
                    Fx.sprite(w, Particles.GLOW, p.getPos().add(0, 1, 0), 0xFF4010, 1.1, 0);
                    return age < 13;
                });
            }
            case 1 -> {
                aura(p, 14, 0.9, 2.8);
                Fx.sprite(w, Particles.RING, p.getPos().add(0, 0.15, 0), 0xFF3010, 2.4, 0);
            }
            case 2 -> aura(p, 24, 0.9, 2.4);
            default -> {
                aura(p, 60, 1.6, 4.5);
                aura(p, 60, 0.8, 3.0);
                for (int i = 0; i < 4; i++) wave(w, ParticleTypes.FLAME, p.getPos().add(0, 0.15, 0), 7, 10, i * 6);
                quakeFinale(p);
            }
        }
    }

    // ───────── ヒレ: 歯車 ─────────

    /** 歯車を1枚出す。横向き(up が水平)なら床に寝かせる */
    static void gear(ServerWorld w, Vec3d center, Vec3d side, Vec3d up, double radius, double turn, int color) {
        Fx.sprite(w, up.y > 0.5 ? Particles.GEAR : Particles.GEAR_FLAT, center, color, radius * 1.25, turn);
    }

    /** 小さな歯車がまわりに飛び散る */
    private static void gearBurst(ServerWorld w, Vec3d center, Vec3d side, int count, double speed) {
        Tasks.run(age -> {
            if (age % 2 == 0) {
                for (int i = 0; i < count; i++) {
                    Vec3d at = around(center, i * Math.PI * 2 / count, 0.4 + age * speed, Math.sin(age * 0.35) * 1.4);
                    gear(w, at, side, new Vec3d(0, 1, 0), 0.22, age * 0.6, i % 2 == 0 ? 0xFFA030 : 0xC8C8D0);
                }
            }
            return age < 10;
        });
    }

    private static void haime(ServerPlayerEntity p, int slot) {
        ServerWorld w = p.getServerWorld();
        Vec3d side = sideOf(p);
        Vec3d up = new Vec3d(0, 1, 0);
        Vec3d flatX = new Vec3d(1, 0, 0);
        Vec3d flatZ = new Vec3d(0, 0, 1);
        // 背中でかみ合って回る歯車
        Tasks.run(age -> {
            if (age % 3 == 0) {
                Vec3d back = p.getPos().add(Vec3d.fromPolar(0, p.getYaw()).multiply(-0.8)).add(0, 1.5, 0);
                gear(w, back, side, up, 0.7, age * 0.2, 0xFFA030);
                gear(w, back.add(side.multiply(1.15)).add(0, 0.55, 0), side, up, 0.4, -age * 0.35, 0xC8C8D0);
                gear(w, back.add(side.multiply(-1.05)).add(0, -0.45, 0), side, up, 0.32, -age * 0.4, 0xFFD060);
            }
            return age < (slot == 3 ? 40 : 14);
        });
        Fx.sound(p, "block.piston.contract", 0.8f, 1.6f);
        switch (slot) {
            case 0 -> Tasks.run(age -> {
                if (age % 2 == 0) gear(w, front(p, 1.0 + age * 0.45), side, up, 0.45 + age * 0.04, age * 0.8, 0xFFD060);
                return age < 10;
            });
            case 1 -> {
                Tasks.run(age -> {
                    if (age % 3 == 0) gear(w, p.getPos().add(0, 0.15, 0), flatX, flatZ, 1.4 + age * 0.12, age * 0.25, 0xFFA030);
                    return age < 12;
                });
                gearBurst(w, p.getPos().add(0, 0.6, 0), side, 8, 0.3);
            }
            case 2 -> {
                gearBurst(w, p.getPos().add(0, 1.6, 0), side, 6, 0.18);
                Tasks.run(age -> {
                    if (age % 3 == 0) {
                        gear(w, front(p, 1.8).add(side.multiply(-0.6)), side, up, 0.55, age * 0.2, 0xFFA030);
                        gear(w, front(p, 1.8).add(side.multiply(0.55)).add(0, 0.45, 0), side, up, 0.4, -age * 0.27, 0xC8C8D0);
                    }
                    return age < 16;
                });
            }
            default -> {
                Tasks.run(age -> {
                    if (age % 4 == 0) {
                        gear(w, p.getPos().add(0, 0.15, 0), flatX, flatZ, 2.8, age * 0.08, 0xFFA030);
                        gear(w, p.getPos().add(0, 2.6 + age * 0.04, 0), flatX, flatZ, 1.6, -age * 0.14, 0xC8C8D0);
                    }
                    if (age % 8 == 0) gearBurst(w, around(p.getPos(), age * 0.4, 2.4, 1.5 + age * 0.05), side, 6, 0.2);
                    return age < 40;
                });
                Tasks.later(40, () -> mushroomFinale(p));
            }
        }
    }

    // ───────── ギン: 光 ─────────
    private static void crack(ServerWorld w, Vec3d from, Vec3d direction, ParticleEffect effect) {
        Vec3d at = from;
        for (int i = 0; i < 6; i++) {
            Vec3d next = at.add(direction.multiply(0.55))
                    .add((w.random.nextDouble() - 0.5) * 0.7, (w.random.nextDouble() - 0.5) * 0.3, (w.random.nextDouble() - 0.5) * 0.7);
            Fx.line(w, effect, at, next);
            at = next;
        }
    }

    /** 四方にのびる光の筋 */
    static void rays(ServerWorld w, Vec3d center, int count, double from, double to) {
        for (int i = 0; i < count; i++) {
            double a = Math.PI * 2 * i / count;
            Vec3d dir = new Vec3d(Math.cos(a), ((i % 3) - 1) * 0.4, Math.sin(a));
            holo(w, fade(0xFFFFFF, 0xFFE070, 0.9f), center.add(dir.multiply(from)), center.add(dir.multiply(to)));
            Fx.sprite(w, Particles.SPARK, center.add(dir.multiply(to)), 0xFFF4B0, 0.45, 0);
        }
        Fx.sprite(w, Particles.GLOW, center, 0xFFF0A0, 0.9, 0);
    }

    /** 天から差す光の柱 */
    static void pillar(ServerWorld w, Vec3d base, double height) {
        for (double y = 0.2; y < height; y += 0.45) {
            Fx.sprite(w, Particles.GLOW, base.add(0, y, 0), 0xFFF0A0, 0.42, 0);
        }
        Fx.sprite(w, Particles.SPARK, base.add(0, height, 0), 0xFFFFFF, 0.7, 0);
        Fx.ring(w, Fx.dust(0xFFF0A0, 0.8f), base.add(0, 0.1, 0), 0.5);
    }

    private static void gin(ServerPlayerEntity p, int slot) {
        ServerWorld w = p.getServerWorld();
        ParticleEffect light = fade(0xFFFFFF, 0xFFD860, 0.9f);
        // 動いた跡に光の残像を残す
        Tasks.run(age -> {
            if (age % 3 == 0) {
                ghost(w, p.getPos(), p.getYaw(), light);
                Fx.sprite(w, Particles.GLOW, p.getPos().add(0, 1, 0), 0xFFF0A0, 0.8, 0);
                Fx.sprite(w, Particles.SPARK, p.getPos().add((w.random.nextDouble() - 0.5) * 1.4, w.random.nextDouble() * 2, (w.random.nextDouble() - 0.5) * 1.4), 0xFFFFFF, 0.3, 0);
                Fx.spawn(w, ParticleTypes.END_ROD, p.getPos().add(0, 1, 0), 2, 0.3, 0.02);
            }
            return age < (slot == 3 ? 48 : 15) && p.isAlive() && !p.isDisconnected();
        });
        Vec3d chest = p.getPos().add(0, 1.1, 0);
        switch (slot) {
            case 0 -> {
                Fx.spawn(w, ParticleTypes.FLASH, chest, 1, 0, 0);
                rays(w, chest, 10, 0.5, 2.2);
            }
            case 1 -> {
                for (int i = 0; i < 3; i++) wave(w, light, p.getPos().add(0, 0.4 + i * 0.7, 0), 2.8, 7, i * 2);
            }
            case 2 -> Tasks.run(age -> {
                // 前に集まる光
                if (age % 3 == 0) rays(w, front(p, 2.0), 12, 0.15, 1.8 - age * 0.09);
                return age < 16;
            });
            default -> {
                spiral(p, ParticleTypes.END_ROD, 3, 1.0, 40);
                Tasks.run(age -> {
                    if (age % 6 == 0) {
                        for (int i = 0; i < 6; i++) pillar(w, around(p.getPos(), i * Math.PI / 3 + age * 0.08, 2.8, 0), 4.5);
                    }
                    return age < 46;
                });
                Tasks.later(48, () -> shatterFinale(p));
            }
        }
    }

    // ───────── ハイセ: 紫と水色のホログラム ─────────

    /** 粒を細かく並べた、くっきりした光の線 */
    static void holo(ServerWorld w, ParticleEffect effect, Vec3d from, Vec3d to) {
        int steps = (int) Math.max(1, from.distanceTo(to) * 7);
        for (int i = 0; i <= steps; i++) dot(w, effect, from.lerp(to, (double) i / steps));
    }

    /** 空中の多角形 (side と up が作る面に描く) */
    static void polygon(ServerWorld w, ParticleEffect effect, Vec3d center, Vec3d side, double radius, int corners, double turn) {
        Vec3d up = new Vec3d(0, 1, 0);
        for (int i = 0; i < corners; i++) {
            double a = turn + Math.PI * 2 * i / corners;
            double b = turn + Math.PI * 2 * (i + 1) / corners;
            holo(w, effect, center.add(side.multiply(Math.cos(a) * radius)).add(up.multiply(Math.sin(a) * radius)),
                    center.add(side.multiply(Math.cos(b) * radius)).add(up.multiply(Math.sin(b) * radius)));
        }
    }

    /** 立方体の骨組み */
    static void wireCube(ServerWorld w, ParticleEffect effect, Vec3d center, double half) {
        for (int a = -1; a <= 1; a += 2) {
            for (int b = -1; b <= 1; b += 2) {
                holo(w, effect, center.add(-half, a * half, b * half), center.add(half, a * half, b * half));
                holo(w, effect, center.add(a * half, -half, b * half), center.add(a * half, half, b * half));
                holo(w, effect, center.add(a * half, b * half, -half), center.add(a * half, b * half, half));
            }
        }
    }

    /** ロックオンの照準: 回る4つのかぎ括弧 */
    static void reticle(ServerWorld w, Vec3d center, double radius, double turn) {
        ParticleEffect cyan = Fx.dust(0x30F0FF, 0.7f);
        for (int i = 0; i < 4; i++) {
            double a = turn + Math.PI / 2 * i;
            Vec3d corner = around(center, a, radius, 0);
            holo(w, cyan, corner, around(center, a - 0.5, radius, 0));
            holo(w, cyan, corner, around(center, a + 0.5, radius, 0));
            holo(w, cyan, corner, corner.add(0, 0.35, 0));
        }
    }

    /** 上向きの矢じるしが昇る (打ち上げ) */
    static void arrowUp(ServerWorld w, Vec3d at, Vec3d side) {
        ParticleEffect cyan = Fx.dust(0x30F0FF, 1.1f);
        for (int i = 0; i < 3; i++) {
            Vec3d tip = at.add(0, 1.0 + i * 0.8, 0);
            holo(w, cyan, tip, tip.add(side.multiply(0.7)).add(0, -0.55, 0));
            holo(w, cyan, tip, tip.add(side.multiply(-0.7)).add(0, -0.55, 0));
        }
    }

    /** 空から落ちる光の剣 */
    static void dataSword(ServerWorld w, Vec3d target, Vec3d side) {
        ParticleEffect cyan = Fx.dust(0x30F0FF, 1.2f);
        ParticleEffect purple = Fx.dust(0xB060FF, 1.2f);
        holo(w, cyan, target.add(0, 4.5, 0), target);
        holo(w, purple, target.add(side.multiply(0.18)).add(0, 3.6, 0), target);
        holo(w, purple, target.add(side.multiply(-0.18)).add(0, 3.6, 0), target);
        holo(w, purple, target.add(side.multiply(0.6)).add(0, 3.6, 0), target.add(side.multiply(-0.6)).add(0, 3.6, 0));
        polygon(w, cyan, target, side, 0.8, 4, 0);
    }

    /** まわりの人に体の動きを送る */
    static void anim(ServerPlayerEntity p, Chara c, int pose) {
        for (ServerPlayerEntity other : p.getServerWorld().getPlayers()) {
            if (other.squaredDistanceTo(p) < 64 * 64) ServerPlayNetworking.send(other, new Net.Anim(p.getId(), c.ordinal(), pose));
        }
    }

    /** コンボ必殺の輪 */
    static void comboBurst(ServerPlayerEntity p) {
        ServerWorld w = p.getServerWorld();
        for (int i = 0; i < 3; i++) wave(w, Fx.dust(i == 1 ? 0xB060FF : 0x30F0FF, 1.8f), p.getPos().add(0, 0.3 + i * 0.7, 0), 8, 8, i * 2);
        polygon(w, Fx.dust(0xFFD030, 1.4f), p.getPos().add(0, 2.6, 0), sideOf(p), 1.4, 6, 0);
    }

    private static void haise(ServerPlayerEntity p, int slot) {
        ServerWorld w = p.getServerWorld();
        ParticleEffect purple = fade(0xC890FF, 0x401080, 1.0f);
        ParticleEffect cyan = Fx.dust(0x30F0FF, 0.8f);
        Vec3d side = sideOf(p);
        if (slot == 1) Fx.chip(p, 18, 6, 13, 1, 8, 0);
        if (slot == 2) Fx.chip(p, 5, 9, 12, 17, 12, 17);
        if (slot == 3) Fx.chip(p, 6, 6, 6, 10, 13, 18);
        // 8bit風のアイコン(剣・ハート・星・コイン)が飛び出す
        for (int i = 0; i < 4; i++) {
            Fx.sprite(w, Particles.BIT, around(p.getPos(), i * Math.PI / 2 + 0.6, 1.1, 1.3 + i * 0.15), i % 2 == 0 ? 0x30F0FF : 0xC890FF, 0.34, slot + i);
        }
        switch (slot) {
            case 0 -> Tasks.run(age -> {
                // 前に開く六角形のゲートが2枚、逆向きに回る
                if (age % 2 == 0) {
                    polygon(w, purple, front(p, 1.4), side, 0.4 + age * 0.14, 6, age * 0.25);
                    polygon(w, cyan, front(p, 1.9), side, 0.25 + age * 0.09, 6, -age * 0.3);
                }
                return age < 8;
            });
            case 1 -> Tasks.run(age -> {
                // こわれた立方体が前へ広がる
                if (age % 3 == 0) {
                    for (int i = -1; i <= 1; i++) {
                        Vec3d at = front(p, 1.5 + age * 0.35).add(side.multiply(i * (0.4 + age * 0.08))).add(0, (Math.random() - 0.5) * 0.8, 0);
                        wireCube(w, Fx.dust(i == 0 ? 0xFF30D0 : 0x30F0FF, 0.7f), at, 0.15 + Math.random() * 0.25);
                    }
                }
                return age < 12;
            });
            case 2 -> {
                // データの雨と、手前に開く3枚の画面
                Tasks.run(age -> {
                    if (age % 2 == 0) {
                        for (int i = 0; i < 5; i++) {
                            Vec3d top = around(p.getPos(), i * Math.PI * 2 / 5 + age * 0.1, 1.2, 2.6 - (age % 8) * 0.3);
                            holo(w, cyan, top, top.add(0, -0.7, 0));
                        }
                    }
                    return age < 18;
                });
                for (int i = -1; i <= 1; i++) {
                    Vec3d at = front(p, 1.6).add(side.multiply(i * 1.1)).add(0, i == 0 ? 0.5 : 0, 0);
                    frame(w, purple, at, side, 0.42);
                    for (int k = 0; k < 3; k++) {
                        Vec3d row = at.add(0, 0.2 - k * 0.2, 0);
                        holo(w, cyan, row.add(side.multiply(-0.3)), row.add(side.multiply(0.3 - k * 0.15)));
                    }
                }
            }
            default -> {
                // 背後に大きな光の本が開く
                Tasks.run(age -> {
                    if (age % 5 == 0) {
                        double open = Math.min(1, age / 15.0);
                        Vec3d spine = p.getPos().add(Vec3d.fromPolar(0, p.getYaw()).multiply(-0.9)).add(0, 1.6, 0);
                        for (int s = -1; s <= 1; s += 2) {
                            Vec3d edge = spine.add(side.multiply(s * 2.4 * open)).add(0, 0.5, 0);
                            holo(w, purple, spine.add(0, 1.0, 0), edge.add(0, 1.0, 0));
                            holo(w, purple, spine.add(0, -1.0, 0), edge.add(0, -1.0, 0));
                            holo(w, purple, edge.add(0, 1.0, 0), edge.add(0, -1.0, 0));
                            for (int k = 0; k < 4; k++) {
                                holo(w, cyan, spine.lerp(edge, 0.2).add(0, 0.55 - k * 0.38, 0), spine.lerp(edge, 0.85).add(0, 0.55 - k * 0.38, 0));
                            }
                        }
                        holo(w, purple, spine.add(0, 1.0, 0), spine.add(0, -1.0, 0));
                    }
                    return age < 65;
                });
                // 足元の大きな照準
                Tasks.run(age -> {
                    if (age % 4 == 0) reticle(w, p.getPos().add(0, 0.15, 0), 2.6, age * 0.08);
                    return age < 60;
                });
            }
        }
    }

    // ───────── 奥義の仕上げ (キャラごとに別) ─────────

    /** チョコ: 頭上に大きな虹のアーチと虹色の輪 */
    private static void rainbowFinale(ServerPlayerEntity p) {
        ServerWorld w = p.getServerWorld();
        Fx.sprite(w, Particles.RING, p.getPos().add(0, 0.14, 0), 0xFF8AD8, 9, 0);
        Fx.sprite(w, Particles.IMPACT, p.getPos().add(0, 1.2, 0), 0xFF8AD8, 3, 0);
        Vec3d side = sideOf(p);
        Vec3d center = p.getPos();
        Tasks.run(age -> {
            if (age % 4 == 0) {
                for (int i = 0; i < RAINBOW.length; i++) {
                    double r = 4.5 - i * 0.28;
                    for (double a = 0; a <= Math.PI; a += 0.09) {
                        dot(w, Fx.dust(RAINBOW[i], 1.6f), center.add(side.multiply(Math.cos(a) * r)).add(0, Math.sin(a) * r, 0));
                    }
                }
            }
            return age < 24;
        });
        for (int i = 0; i < RAINBOW.length; i++) wave(w, Fx.dust(RAINBOW[i], 1.8f), center.add(0, 0.2, 0), 8, 12, i * 2);
        Fx.spawn(w, ParticleTypes.TOTEM_OF_UNDYING, center.add(0, 1.5, 0), 120, 0.5, 0.6);
        Fx.sound(p, "entity.player.levelup", 1f, 1.6f);
    }

    /** ハム: 地面が割れて赤い柱と岩が突き上がる */
    private static void quakeFinale(ServerPlayerEntity p) {
        ServerWorld w = p.getServerWorld();
        Fx.sprite(w, Particles.RING, p.getPos().add(0, 0.14, 0), 0xFF3010, 9, 0);
        Fx.sprite(w, Particles.IMPACT, p.getPos().add(0, 1.2, 0), 0xFF3010, 3, 0);
        Vec3d center = p.getPos().add(0, 0.15, 0);
        for (int i = 0; i < 10; i++) {
            double a = Math.PI * 2 * i / 10;
            crack(w, center, new Vec3d(Math.cos(a), 0, Math.sin(a)), Fx.dust(0xFF2010, 1.8f));
        }
        Tasks.run(age -> {
            double r = 1.5 + age * 0.6;
            for (int i = 0; i < 10; i++) {
                Vec3d base = around(center, Math.PI * 2 * i / 10, r, 0);
                for (double y = 0; y < 2.2 - age * 0.15; y += 0.4) {
                    Fx.spawn(w, y < 0.8 ? Fx.dust(0x806040, 2f) : fade(0xFF3010, 0x200000, 2f), base.add(0, y, 0), 2, 0.15, 0);
                }
            }
            return age < 9;
        });
        Fx.spawn(w, ParticleTypes.EXPLOSION_EMITTER, center, 1, 0, 0);
        Fx.sound(p, "entity.warden.sonic_boom", 0.6f, 0.8f);
    }

    /** ヒレ: きのこ雲と大きな歯車 */
    private static void mushroomFinale(ServerPlayerEntity p) {
        ServerWorld w = p.getServerWorld();
        Fx.sprite(w, Particles.RING, p.getPos().add(0, 0.14, 0), 0xFFA030, 9, 0);
        Fx.sprite(w, Particles.IMPACT, p.getPos().add(0, 1.2, 0), 0xFFA030, 3, 0);
        Vec3d center = p.getPos();
        Tasks.run(age -> {
            double top = Math.min(age, 14) * 0.5;
            Fx.spawn(w, ParticleTypes.LARGE_SMOKE, center.add(0, top * 0.5, 0), 25, 0.35, 0.02);
            for (int i = 0; i < 20; i++) {
                Vec3d cap = around(center, Math.PI * 2 * i / 20, 1 + age * 0.18, top);
                Fx.spawn(w, age % 2 == 0 ? ParticleTypes.FLAME : ParticleTypes.LARGE_SMOKE, cap, 2, 0.3, 0.01);
            }
            if (age % 5 == 0) {
                Vec3d sky = around(center, age * 1.7, 4, 4);
                gear(w, sky, sideOf(p), new Vec3d(0, 1, 0), 1.1, age * 0.3, age % 2 == 0 ? 0xFFA030 : 0xC8C8D0);
                Fx.soundAt(w, sky, "block.anvil.land", 0.6f, 1.6f);
            }
            return age < 25;
        });
    }

    /** ギン: 残像が集まって、光になってはじける */
    private static void shatterFinale(ServerPlayerEntity p) {
        ServerWorld w = p.getServerWorld();
        Fx.sprite(w, Particles.RING, p.getPos().add(0, 0.14, 0), 0xFFF0A0, 9, 0);
        Fx.sprite(w, Particles.IMPACT, p.getPos().add(0, 1.2, 0), 0xFFF0A0, 3, 0);
        Vec3d center = p.getPos();
        ParticleEffect light = fade(0xFFFFFF, 0xFFD860, 1f);
        Tasks.run(age -> {
            if (age < 12) {
                if (age % 2 == 0) {
                    for (int i = 0; i < 8; i++) {
                        double a = i * Math.PI / 4;
                        ghost(w, around(center, a, 5 - age * 0.42, 0), i * 45 + 90, light);
                    }
                }
                return true;
            }
            Fx.spawn(w, ParticleTypes.FLASH, center.add(0, 1.5, 0), 3, 1, 0);
            rays(w, center.add(0, 1, 0), 24, 1.2, 6);
            pillar(w, center, 9);
            Fx.spawn(w, ParticleTypes.END_ROD, center.add(0, 1, 0), 150, 0.5, 0.35);
            Fx.sound(p, "block.amethyst_block.break", 2f, 1.4f);
            return false;
        });
    }

    /** ハイセ: 頭上に光の文字で CLEAR */
    static void clearFinale(ServerPlayerEntity p) {
        ServerWorld w = p.getServerWorld();
        Fx.sprite(w, Particles.RING, p.getPos().add(0, 0.14, 0), 0x60F0FF, 9, 0);
        Fx.sprite(w, Particles.IMPACT, p.getPos().add(0, 1.2, 0), 0x60F0FF, 3, 0);
        Vec3d center = p.getPos().add(0, 3.2, 0);
        // クリアのファンファーレ
        Fx.chip(p, 6, 10, 13, 18, 13, 18, 22, 22);
        Fx.sprite(w, Particles.CLEAR, center, 0xFFD030, 2.4, 0);
        Tasks.run(age -> {
            if (age % 3 == 0) Fx.sprite(w, Particles.BIT, around(center, age * 0.9, 2.2, -0.6), 0xFFD030, 0.25, age / 3);
            return age < 24;
        });
        for (int i = 0; i < 3; i++) wave(w, Fx.dust(i == 1 ? 0x30F0FF : 0xB060FF, 1.6f), p.getPos().add(0, 0.2, 0), 7, 10, i * 4);
    }
}
