package com.sharkfin.hirechars;

import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;

/** 見た目と音 */
public final class Fx {
    public static DustParticleEffect dust(int color, float size) {
        return new DustParticleEffect(new Vector3f(((color >> 16) & 255) / 255f, ((color >> 8) & 255) / 255f, (color & 255) / 255f), size);
    }

    public static void spawn(ServerWorld w, ParticleEffect p, Vec3d at, int count, double spread, double speed) {
        w.spawnParticles(p, at.x, at.y, at.z, count, spread, spread, spread, speed);
    }

    public static void burst(ServerWorld w, Vec3d at, int color, int count, double spread) {
        spawn(w, dust(color, 1.5f), at, count, spread, 0.1);
    }

    public static void line(ServerWorld w, ParticleEffect p, Vec3d from, Vec3d to) {
        int steps = (int) Math.max(1, from.distanceTo(to) * 3);
        for (int i = 0; i <= steps; i++) spawn(w, p, from.lerp(to, (double) i / steps), 1, 0, 0);
    }

    public static void ring(ServerWorld w, ParticleEffect p, Vec3d center, double radius) {
        int points = (int) Math.max(12, radius * 14);
        for (int i = 0; i < points; i++) {
            double a = Math.PI * 2 * i / points;
            spawn(w, p, center.add(Math.cos(a) * radius, 0, Math.sin(a) * radius), 1, 0, 0);
        }
    }

    public static void sound(ServerPlayerEntity p, String id, float volume, float pitch) {
        soundAt(p.getServerWorld(), p.getPos(), id, volume, pitch);
    }

    public static void soundAt(ServerWorld w, Vec3d at, String id, float volume, float pitch) {
        w.playSound(null, at.x, at.y, at.z, SoundEvent.of(Identifier.ofVanilla(id)), SoundCategory.PLAYERS, volume, pitch);
    }

    /** 遠くからでも見えるように出す */
    static void far(ServerWorld w, SimpleParticleType type, Vec3d at, int color, double size, double turn) {
        for (ServerPlayerEntity viewer : w.getPlayers()) {
            w.spawnParticles(viewer, type, true, at.x, at.y, at.z, 0, color, size, turn, 1.0);
        }
    }

    /** 専用パーティクルを1枚出す。size は半分の幅(ブロック)、turn は向きやコマ番号 */
    static void sprite(ServerWorld w, SimpleParticleType type, Vec3d at, int color, double size, double turn) {
        w.spawnParticles(type, at.x, at.y, at.z, 0, color, size, turn, 1.0);
    }

    /** 8bit風の短いメロディ。数字は半音(0〜24) */
    static void chip(ServerPlayerEntity p, int... notes) {
        for (int i = 0; i < notes.length; i++) {
            float pitch = (float) Math.pow(2, (notes[i] - 12) / 12.0);
            Tasks.later(1 + i * 2, () -> sound(p, "block.note_block.bit", 1.2f, pitch));
        }
    }
}
