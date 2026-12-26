package com.sharkfin.hirechars;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/** 書き出した演出を流す。見た目はクライアント、動き・モーション・当たりはサーバー */
public final class Shows {
    public interface Hit {
        /** level は 1=軽い 2=大きい、index は何回目か */
        void on(int level, int index);
    }

    /** 流し始めた演出の情報 */
    public static final class Run {
        public final ShowData data;
        public final Vec3d origin, offset;
        public final float yaw;
        public final double anchorZ;

        private Run(ShowData data, Vec3d origin, Vec3d offset, float yaw, double anchorZ) {
            this.data = data;
            this.origin = origin;
            this.offset = offset;
            this.yaw = yaw;
            this.anchorZ = anchorZ;
        }

        public Vec3d at(double x, double y, double z) {
            return origin.add(ShowData.turn(x, y, z, yaw)).add(offset.multiply(ShowData.weight(z, anchorZ)));
        }

        /** 的が並んでいる場所の中心 */
        public Vec3d center() {
            return at(data.cx, 0, anchorZ);
        }
    }

    public static final class Opt {
        private Vec3d target;
        private double anchorZ = -1;
        private boolean follow, move, rage;
        private int from = 0, to = 10000;
        private Hit hit;

        /** 的の場所へ演出を寄せる (null ならそのまま正面) */
        public Opt target(Vec3d target) {
            this.target = target;
            return this;
        }

        public Opt anchorZ(double z) {
            this.anchorZ = z;
            return this;
        }

        /** 使った人について動く */
        public Opt follow() {
            this.follow = true;
            return this;
        }

        /** 演出の動きに合わせて使った人を動かす */
        public Opt move(Hit hit) {
            this.move = true;
            this.hit = hit;
            return this;
        }

        /** 最初のモーションだけ使う (技の側で差し替えるとき) */
        public Opt firstPoseOnly(boolean yes) {
            this.rage = yes;
            return this;
        }

        public Opt slice(int from, int to) {
            this.from = from;
            this.to = to;
            return this;
        }
    }

    private static final Map<UUID, Integer> LATEST = new HashMap<>();

    public static Run play(ServerPlayerEntity p, Chara c, String name, Opt o) {
        ShowData data = ShowData.get(name);
        ServerWorld w = p.getServerWorld();
        float yaw = p.getYaw();
        Vec3d origin = p.getPos();
        double anchorZ = o.anchorZ > 0 ? o.anchorZ : data.cz;
        Vec3d offset = Vec3d.ZERO;
        if (o.target != null) {
            offset = o.target.subtract(origin.add(ShowData.turn(data.cx, 0, anchorZ, yaw)));
            double flat = offset.horizontalLength();
            double k = flat > 14 ? 14 / flat : 1;
            offset = new Vec3d(offset.x * k, Math.max(-8, Math.min(8, offset.y)), offset.z * k);
        }
        Run run = new Run(data, origin, offset, yaw, anchorZ);
        int from = o.from, to = Math.min(o.to, data.frames.length);
        Net.Play packet = new Net.Play(p.getId(), name, origin.x, origin.y, origin.z, yaw,
                (float) offset.x, (float) offset.y, (float) offset.z, (float) anchorZ, from, to, o.follow);
        for (ServerPlayerEntity other : w.getPlayers()) {
            if (other.squaredDistanceTo(p) < 96 * 96) ServerPlayNetworking.send(other, packet);
        }

        boolean moves = false;
        for (int i = from; i < to; i++) {
            ShowData.Frame f = data.frames[i];
            if (Math.abs(f.mx) + Math.abs(f.my) + Math.abs(f.mz) > 0.2f) moves = true;
        }
        boolean drive = o.move && moves;
        UUID id = p.getUuid();
        int generation = LATEST.merge(id, 1, Integer::sum);
        int[] hits = {0};
        Tasks.run(age -> {
            int i = from + age;
            if (i >= to || !p.isAlive() || p.isDisconnected() || p.getServerWorld() != w) return false;
            ShowData.Frame f = data.frames[i];
            boolean latest = LATEST.getOrDefault(id, 0) == generation;
            if (latest) {
                if (f.pose >= 0 && (age == 0 || !o.rage)) Show.anim(p, c, f.pose);
                if (drive) {
                    ShowData.Frame next = data.frames[Math.min(i + 1, to - 1)];
                    Vec3d v = i + 1 < to ? run.at(next.mx, next.my, next.mz).subtract(p.getPos()) : Vec3d.ZERO;
                    if (v.length() > 3) v = v.normalize().multiply(3);
                    p.setVelocity(v);
                    p.velocityModified = true;
                    p.fallDistance = 0;
                }
                if (o.move && f.alpha < 0.5f) {
                    p.addStatusEffect(new StatusEffectInstance(StatusEffects.INVISIBILITY, 4, 0, false, false));
                }
            }
            if (f.hit > 0) {
                Fx.soundAt(w, run.center(), f.hit == 2 ? "entity.generic.explode" : "entity.player.attack.sweep",
                        f.hit == 2 ? 0.8f : 1f, f.hit == 2 ? 1.2f : 1.5f);
                if (o.hit != null) o.hit.on(f.hit, hits[0]);
                hits[0]++;
            }
            return true;
        });
        return run;
    }

    public static Opt opt() {
        return new Opt();
    }

    static void clear() {
        LATEST.clear();
    }
}
