package com.sharkfin.hirechars;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayList;
import java.util.List;

/** 連携奥義の中身。時間割と座標はプレビューと同じ (20tick = 1秒、最初の28tickはカットイン) */
final class DuoShow {
    // 連携用の動き (tools/duo_poses.py の並び順)
    private static final int H_READY = 28, G_READY = 29, H_MAKE = 30, G_STICK = 31, H_SWITCH = 33,
            S_WARM = 35, S_TYPE = 36, S_ENTER = 37, S_POINT = 38, S_KICK = 39, S_SWIPE = 40, S_SPIN = 41,
            S_UPPER = 42, S_LAND = 43, S_FINAL = 44, P_HAND = 46, F_SET = 47;
    private static final int[] INKS = {0xFF8AD8, 0x60D0FF, 0xFFE020, 0x60E060, 0xFF4040};

    /** 発動できたら true。相手の敵がいなければ何もしない */
    static boolean start(Duo duo, ServerPlayerEntity p, ServerPlayerEntity partner) {
        Stage s = new Stage(p, partner);
        double[][] slots = switch (duo) {
            case BOMB -> new double[][]{{-3.4, 4.2}, {-1.6, 6.8}, {.6, 4.8}, {2.6, 7}, {4, 4.4}};
            case CANNON -> new double[][]{{-1.8, 8}, {0, 9}, {1.8, 8}, {-.9, 10.2}, {1, 10.4}, {0, 7.4}};
            case STAGE -> new double[][]{{-2.6, 6}, {-1.2, 7.2}, {.4, 6.2}, {1.8, 7.4}, {3, 6}};
            case RUSH -> new double[][]{{-1.3, 4.4}, {0, 3.6}, {1.3, 4.6}, {-.6, 5.6}, {.8, 5.8}};
            case PARCEL -> new double[][]{{-1.6, 6}, {0, 7}, {1.6, 6.2}, {-.8, 7.8}, {.9, 8}};
            case SKETCH -> new double[][]{{-2.2, 6}, {-.8, 7.4}, {.6, 5.8}, {2, 7}, {0, 6.6}};
            case COPY -> new double[][]{{-1.6, 6}, {0, 6.8}, {1.6, 6.2}, {-.6, 5}, {.8, 7.8}};
            case ROBO -> new double[][]{{-1.6, 9}, {0, 10}, {1.6, 9.2}, {-.7, 11}, {.8, 11.2}};
            case PAUSE -> new double[][]{{-2.4, 6}, {-1, 7.4}, {.6, 5.6}, {2, 7}, {.2, 8.6}};
            case FIGHT -> new double[][]{{0, 5}, {.5, 5.4}, {-.5, 5.4}, {0, 5.8}};
        };
        if (!s.gather(slots)) return false;
        for (ServerPlayerEntity other : s.w.getPlayers()) {
            if (other.squaredDistanceTo(p) < 48 * 48) ServerPlayNetworking.send(other, new Net.DuoCutin(duo.ordinal()));
        }
        s.sound("block.end_portal.spawn", 0.7f, 1.5f);
        s.sound("entity.lightning_bolt.impact", 0.8f, 0.8f);
        switch (duo) {
            case BOMB -> bomb(s);
            case CANNON -> cannon(s);
            case STAGE -> stage(s);
            case RUSH -> rush(s);
            case PARCEL -> parcel(s);
            case SKETCH -> sketch(s);
            case COPY -> copy(s);
            case ROBO -> robo(s);
            case PAUSE -> pause(s);
            case FIGHT -> fight(s);
        }
        return true;
    }

    private static Vec3d v(double x, double y, double z) {
        return new Vec3d(x, y, z);
    }

    private static void gear(Stage s, Vec3d at, double size, int turn) {
        s.fx(Particles.GEAR, at, 0xFFA030, size, turn % 2 == 0 ? 1 : -1);
    }

    private static void ring(Stage s, double x, double z, int color, double size) {
        s.fx(Particles.RING, x, 0.12, z, color, size);
    }

    private static void slash(Stage s, Vec3d at, int color, double size, double turn) {
        s.fx(Particles.SLASH, at, color, size, turn);
    }

    private static void bits(Stage s, Vec3d c, int count, double r) {
        for (int i = 0; i < count; i++) {
            s.fx(Particles.BIT, c.add(Math.sin(i * 2.4) * r, ((i % 7) - 3) * r * .25, Math.cos(i * 1.7) * r * .6),
                    i % 2 == 0 ? 0x60F0FF : 0xC070FF, .2, i % 3);
        }
    }

    private static void inkBurst(Stage s, Vec3d c, int count, double r) {
        for (int i = 0; i < count; i++) {
            double g = i * 2.4;
            double q = r * (.3 + (i % 5) * .18);
            s.fx(i % 3 == 0 ? Particles.DROP : Particles.INK, c.add(Math.cos(g) * q, ((i % 7) - 2) * .35, Math.sin(g) * q * .5),
                    INKS[i % 5], .6 + (i % 4) * .25, i);
        }
    }

    // ───────── ギン×ヒレ ─────────

    private static void bomb(Stage s) {
        Stage.Actor me = s.actor(Chara.HAIME);
        Stage.Actor gin = s.actor(Chara.GIN);
        me.put(.9, 0, 0);
        gin.put(-.9, 0, 0);
        me.pose(H_READY);
        gin.pose(G_READY);
        s.camera(0, 4.2, -5.5, 0, 1.2, 4.5);
        int n = Math.min(5, s.foes.size());
        List<Stage.Prop> bombs = new ArrayList<>();
        Stage.Foe[] stuck = new Stage.Foe[5];
        Vec3d hands = v(.9, .9, .6);
        s.run(156, t -> {
            if (t == 28) me.pose(H_MAKE);
            if (t > 28 && t < 40) {
                gear(s, hands.add(Math.cos(t) * .5, Math.sin(t * 1.7) * .3, 0), .55, t);
                Fx.spawn(s.w, ParticleTypes.FIREWORK, s.at(hands), 3, .1, .1);
            }
            if (t == 38) {
                for (int i = 0; i < n; i++) bombs.add(s.prop("black_concrete", hands.x, hands.y, hands.z, .42, .42, .42));
                ring(s, .9, 0, 0xFFA030, 3);
                s.sound("block.smithing_table.use", 1.4f, 1.2f);
            }
            for (int i = 0; i < bombs.size(); i++) {
                Stage.Prop b = bombs.get(i);
                if (b == null) continue;
                if (t >= 38 && t < 43) {
                    double g = i * 1.256 + t * .5;
                    b.move(me.pos.add(Math.cos(g) * .8, 2.3, Math.sin(g) * .8));
                } else if (t >= 43 && t <= 49) {
                    double k = Math.min(1, Math.max(0, (t - 43 - i * .4) / 4.4));
                    b.move(me.pos.add(0, 2.3, 0).lerp(gin.pos.add(0, 1, 0), k).add(0, Math.sin(k * Math.PI) * 1.2, 0));
                } else if (stuck[i] != null) {
                    b.move(s.local(stuck[i].mid()).add(0, 0, -.45));
                } else if (t >= 50 && t < 83) {
                    double g = i * 1.256 + t * .6;
                    b.move(gin.pos.add(Math.cos(g) * .55, 1.2, Math.sin(g) * .55));
                }
            }
            if (t >= 52 && t < 82 && (t - 52) % 6 == 0 && (t - 52) / 6 < n) {
                int i = (t - 52) / 6;
                Stage.Foe f = s.foes.get(i);
                Vec3d target = f.base.add(i % 2 == 0 ? -.9 : .9, 0, -.5);
                s.streak(gin.pos, target, 0x60D8FF);
                gin.put(target.x, target.y, target.z);
                gin.face(f.base);
                gin.pose(G_STICK);
                slash(s, f.base.add(0, 1.1, -.3), 0x80E8FF, 1.9, i * 2);
                ring(s, target.x, target.z, 0x60D8FF, 2.2);
                stuck[i] = f;
                s.sound("entity.player.attack.sweep", 1.2f, 1.6f);
            }
            if (t == 83) {
                s.streak(gin.pos, v(-.9, 0, 0), 0x60D8FF);
                gin.put(-.9, 0, 0);
                gin.yaw = 0;
                gin.pose(G_READY);
                me.pose(H_SWITCH);
            }
            if (t >= 86 && t < 101 && t % 3 == 0) {
                for (int i = 0; i < n; i++) if (stuck[i] != null) s.fx(Particles.GLOW, s.local(stuck[i].mid()), 0xFF2010, .9, 0);
                s.sound("block.note_block.pling", 1.2f, 1.4f + (t - 86) * .04f);
            }
            if (t == 101) {
                s.flash(me.pos.add(0, 2, .5));
                s.sound("block.lever.click", 2f, 0.7f);
            }
            if (t >= 103 && t <= 111 && (t - 103) % 2 == 0 && (t - 103) / 2 < n) {
                int i = (t - 103) / 2;
                Stage.Foe f = s.foes.get(i);
                bombs.get(i).remove();
                bombs.set(i, null);
                stuck[i] = null;
                Vec3d c = s.local(f.mid());
                s.boom(c, 3.2, 0xFF7010);
                for (int k = 0; k < 4; k++) gear(s, c.add(Math.cos(k * 1.6), .3 * k - .3, Math.sin(k * 1.6)), .8, k);
                f.hit(8);
                f.lift(1.6);
            }
            if (t == 118) {
                Vec3d c = v(.4, 1.2, 5.4);
                s.boom(c, 8, 0xFF7010);
                s.boom(c.add(-2, 1, .5), 4, 0xFF7010);
                s.boom(c.add(2, 1.6, -.5), 4, 0x60D8FF);
                ring(s, .4, 5.4, 0xFFFFFF, 11);
                Show.pillar(s.w, s.at(.4, 0, 5.4), 7);
                s.smash(c, 1.3, 1.1, 24);
            }
        });
    }

    // ───────── ハム×ヒレ ─────────

    private static void cannon(Stage s) {
        Stage.Actor me = s.actor(Chara.HAIME);
        Stage.Actor ham = s.actor(Chara.HAM);
        me.put(1.7, 0, .2);
        ham.put(-1.7, 0, .2);
        me.pose(H_READY);
        ham.pose(G_READY);
        s.camera(1.5, 4.5, -5.5, 0, 1.3, 4.2);
        List<Stage.Prop> gun = new ArrayList<>();
        Vec3d muzzle = v(0, 1.55, 2.1);
        s.run(140, t -> {
            if (t == 28) me.pose(H_MAKE);
            if (t > 30 && t < 44) {
                gear(s, v(Math.cos(t) * 1.1, 1 + Math.sin(t * 2) * .6, 1 + Math.sin(t) * .8), .8, t);
                Fx.spawn(s.w, ParticleTypes.FIREWORK, s.at(0, 1, 1), 5, .5, .12);
                int i = (t - 31) / 2;
                if ((t - 31) % 2 == 0 && i < 6) {
                    gun.add(s.prop(i == 5 ? "orange_concrete" : "polished_blackstone", 0, .65 + i * .17, .1 + i * .36, .85, .85, .42));
                    s.sound("block.anvil.place", 0.5f, 1.4f + i * .1f);
                }
                if (t == 43) {
                    for (double x : new double[]{-.62, .62}) gun.add(s.prop("stripped_dark_oak_wood", x, .45, .6, .25, .85, .85));
                }
            }
            if (t == 46) {
                ham.pose(6);
                ring(s, -1.7, .2, 0xFF3010, 3);
            }
            if (t == 49) ham.go(muzzle.add(0, -.9, 0), 9, 2);
            if (t == 50) ham.face(muzzle);
            if (t == 58) {
                ham.p.addStatusEffect(new StatusEffectInstance(StatusEffects.INVISIBILITY, 19, 0, false, false, false));
                ham.yaw = 0;
                gun.add(s.prop("brown_mushroom_block", 0, muzzle.y + .1, muzzle.z, .6, .55, .55));
                Fx.spawn(s.w, ParticleTypes.LARGE_SMOKE, s.at(muzzle), 8, .3, .05);
                s.sound("entity.item_frame.add_item", 2f, 0.6f);
            }
            if (t == 60) me.pose(H_SWITCH);
            if (t >= 62 && t < 76) {
                s.fx(Particles.SPARK, v(0, 1.6, -.1), 0xFFC040, .9, 0);
                Fx.spawn(s.w, ParticleTypes.FLAME, s.at(0, 1.5, -.1), 3, .1, .05);
                if (t % 4 == 0) {
                    s.fx(Particles.RING, muzzle, 0xFF3010, 1.5, 0);
                    s.sound("entity.creeper.primed", 1f, 0.8f + (t - 62) * .05f);
                }
            }
            if (t == 76) {
                gun.get(gun.size() - 1).remove();
                gun.remove(gun.size() - 1);
                s.flash(muzzle);
                s.boom(muzzle, 5, 0xFF7010);
                ham.p.removeStatusEffect(StatusEffects.INVISIBILITY);
                ham.put(muzzle.x, muzzle.y - .9, muzzle.z);
                ham.pose(4);
                ham.go(v(0, 0, 8.8), 12, 1.2);
            }
            if (t > 76 && t <= 88) {
                Vec3d p = ham.pos.add(0, 1, 0);
                s.fx(Particles.GLOW, p, 0xFF3010, 2.2, 0);
                s.fx(Particles.IMPACT, p.add(0, 0, .6), 0xFF8020, 1.4, .4);
                Fx.spawn(s.w, ParticleTypes.FLAME, s.at(p), 12, .4, .05);
                if (t % 3 == 0) s.fx(Particles.RING, p, 0xFFFFFF, 2, 0);
            }
            if (t == 89) {
                Vec3d c = v(0, 1, 9);
                s.boom(c, 8, 0xFF3010);
                Show.rageBurst(s.w, s.at(c));
                Show.throwLand(s.w, s.at(0, 0, 9));
                s.smash(c, 1.5, 1.2, 30);
                ham.pose(26);
            }
        });
    }

    // ───────── チョコ×ハイセ ─────────

    private static void stage(Stage s) {
        Stage.Actor choco = s.actor(Chara.CHAISU);
        Stage.Actor haise = s.actor(Chara.HAISE);
        choco.put(-1.3, 0, 0);
        haise.put(1.3, 0, 0);
        choco.pose(G_READY);
        haise.pose(G_READY);
        s.camera(0, 5, -5.5, 0, 2, 4.5);
        Vec3d center = v(.2, 1, 6.6);
        Vec3d desk = v(.9, 0, 2.6);
        List<Stage.Prop> keys = new ArrayList<>();
        int[] order = {0, 4, 1, 3, 2};
        int[] moves = {S_POINT, S_KICK, S_SWIPE, S_UPPER, S_SPIN};
        int n = Math.min(5, s.foes.size());
        s.run(160, t -> {
            if (t == 28) choco.pose(1);
            if (t == 30) haise.pose(S_WARM);
            if (t >= 32 && t < 48) {
                double k = (t - 32) / 16.0;
                Show.selection(s.w, s.at(center), s.sideVec(), 3.6 * k + .2, 1.6 * k + .2, t);
                Show.cursor(s.w, s.at(center.add(3.6 * k, -1.6 * k, 0)), s.sideVec());
            }
            if (t == 48) {
                s.flash(center);
                ring(s, .2, 6.6, 0xFF8AD8, 9);
            }
            if (t >= 48 && t < 118) {
                s.liftAll(Math.min(1.8, (t - 47) * .14), 0);
                if (t % 4 == 0) Show.pcWindow(s.w, s.at(center.add(0, 1.8, 0)), s.sideVec(), 3.8, 1.8);
            }
            if (t == 47) {
                haise.pose(18);
                haise.go(desk, 6, .9);
            }
            if (t == 54) {
                haise.yaw = 0;
                haise.pose(S_TYPE);
                s.say("> select all", 0xC070FF);
                ring(s, desk.x, desk.z, 0xC070FF, 3);
                for (int i = 0; i < 12; i++) {
                    keys.add(s.prop(i % 2 == 0 ? "magenta_stained_glass" : "light_blue_stained_glass",
                            desk.x - .6 + (i % 6) * .24, i < 6 ? .95 : 1.05, desk.z + (i < 6 ? .6 : .85), .18, .06, .18));
                }
            }
            if (t > 54 && t < 72 && t % 2 == 0) {
                s.fx(Particles.BIT, desk.add(-.6 + (t * 7 % 13) * .1, 1.2 + (t % 3) * .25, .8), t % 4 == 0 ? 0x60F0FF : 0xC070FF, .18, t % 3);
                s.sound("block.note_block.hat", 1f, 1.2f + (t % 6) * .12f);
            }
            if (t == 72) haise.pose(S_ENTER);
            if (t == 77) {
                keys.forEach(Stage.Prop::remove);
                keys.clear();
                s.flash(desk);
                s.say("> /delete", 0xC070FF);
                ring(s, desk.x, desk.z, 0xFFFFFF, 6);
                bits(s, desk.add(0, 1, .6), 12, 1.6);
            }
            if (t >= 80 && t <= 112 && (t - 80) % 8 == 0 && (t - 80) / 8 < 5) {
                int i = (t - 80) / 8;
                Stage.Foe f = s.foes.get(order[i] % n);
                Vec3d target = v(f.base.x + (i % 2 == 0 ? -.95 : .95), f.base.y + (i == 4 ? 2.1 : 1.7), f.base.z - .75);
                s.streak(haise.pos, target, 0xC070FF);
                haise.go(target, 3, .5);
                haise.yaw = Stage.yawTo(target, f.base);
                haise.pose(moves[i]);
                s.sound("block.note_block.bit", 1.4f, 0.9f + i * .2f);
            }
            if (t >= 84 && t <= 116 && (t - 84) % 8 == 0 && (t - 84) / 8 < 5) {
                int i = (t - 84) / 8;
                Stage.Foe f = s.foes.get(order[i] % n);
                Vec3d p = s.local(f.mid());
                s.fx(Particles.IMPACT, p, 0xFFFFFF, 1.4, 0);
                s.fx(Particles.IMPACT, p, 0xC070FF, 1.8, .4);
                s.fx(Particles.RING, p.add(0, -.8, 0), 0x60F0FF, 2.6, 0);
                bits(s, p, 12, 1.2);
                if (i == 2) slash(s, p, 0x60F0FF, 2.8, 1);
                f.hit(9);
                s.say("deleted " + (i + 1) + "/5", 0x60F0FF);
            }
            if (t == 118) {
                haise.yaw = 0;
                haise.go(v(1.1, 0, 1.4), 5, .8);
                haise.pose(18);
            }
            if (t == 123) {
                haise.pose(S_LAND);
                ring(s, 1.1, 1.4, 0xC070FF, 4);
            }
            if (t == 129) {
                s.flash(center);
                s.say("CLEAR!", 0xFFE060);
                s.fx(Particles.CLEAR, center.add(0, 2.6, 0), 0xFFFFFF, 3, 0);
                double[][] spots = {{-2.6, 6.4}, {0, 6.8}, {2.6, 6.2}, {-1.2, 4.6}, {1.5, 4.4}};
                for (int i = 0; i < spots.length; i++) Show.splat(s.w, s.at(spots[i][0], .1, spots[i][1]), INKS[i], 2.4);
                inkBurst(s, v(0, 2.2, 6.4), 34, 4);
                s.smash(center, 1.1, .8, 14);
                s.sound("ui.toast.challenge_complete", 1f, 1.2f);
            }
        });
    }

    // ───────── ハム×ギン ─────────

    private static void rush(Stage s) {
        Stage.Actor ham = s.actor(Chara.HAM);
        Stage.Actor gin = s.actor(Chara.GIN);
        ham.put(.9, 0, 0);
        gin.put(-1.2, 0, 0);
        ham.pose(G_READY);
        gin.pose(G_READY);
        s.camera(0, 5.2, -5.5, 0, 2.4, 4);
        Vec3d mid = v(0, 0, 4.6);
        List<Stage.Clone> clones = new ArrayList<>();
        s.run(140, t -> {
            if (t == 28) ham.pose(4);
            if (t == 30) ham.go(v(0, 0, 2.8), 8, 0);
            if (t >= 31 && t <= 38) Show.trail(s.w, s.at(ham.pos.add(0, .6, 0)));
            if (t == 39) ham.pose(24);
            if (t == 41) {
                Show.rageBurst(s.w, s.at(mid.add(0, 1, 0)));
                ring(s, mid.x, mid.z, 0xFF3010, 7);
                Show.pillar(s.w, s.at(mid), 5);
                s.hitAll(3);
            }
            if (t >= 41 && t < 102) s.liftAll(Math.min(3.6, (t - 40) * .9), .25);
            if (t == 46) {
                ham.pose(26);
                for (int i = 0; i < 4; i++) clones.add(s.new Clone(gin, v(-2.4 + i * 1.6, 0, 3)));
                ring(s, -1.2, 0, 0x60D8FF, 3);
            }
            if (t >= 48 && t < 86 && t % 3 == 0) {
                int k = (t - 48) / 3;
                Stage.Foe f = s.foes.get((k * 2) % s.foes.size());
                double ang = k * 2.4;
                Vec3d lifted = s.local(f.mid()).add(0, -1, 0);
                Vec3d target = lifted.add(Math.cos(ang) * 1.3, -.3, Math.sin(ang) * 1.3);
                float yaw = Stage.yawTo(target, lifted);
                if (k % 5 == 0) {
                    s.streak(gin.pos, target, 0x60D8FF);
                    gin.put(target.x, target.y, target.z);
                    gin.yaw = yaw;
                    gin.pose(G_STICK);
                } else {
                    Stage.Clone c = clones.get(k % 5 - 1);
                    s.streak(c.pos, target, 0x60D8FF);
                    c.move(target, yaw);
                }
                slash(s, lifted.add(0, 1, 0), k % 2 == 0 ? 0xFFFFFF : 0x80E8FF, 2.4, k % 3 * 2);
                f.hit(2);
                s.sound("entity.player.attack.sweep", 1f, 1.4f + (k % 4) * .15f);
            }
            if (t == 86) {
                new ArrayList<>(clones).forEach(Stage.Clone::remove);
                clones.clear();
                gin.put(-1.6, 0, 1);
                gin.yaw = 0;
                gin.pose(G_READY);
                ham.pose(6);
            }
            if (t == 88) ham.go(v(0, 5.4, 4.2), 10, 0);
            if (t >= 88 && t <= 98) {
                Show.trail(s.w, s.at(ham.pos));
                s.fx(Particles.GLOW, ham.pos.add(0, 1, 0), 0xFF3010, 1.8, 0);
            }
            if (t == 99) ham.pose(24);
            if (t == 102) {
                Show.punch(s.w, s.at(0, 5, 4.6));
                ham.go(v(0, 0, 3), 5, 0);
            }
            if (t >= 102 && t <= 106) {
                s.liftAll(3.6 * (1 - (t - 102) / 4.0), 0);
                Show.trail(s.w, s.at(ham.pos));
            }
            if (t == 107) {
                ham.pose(26);
                Vec3d c = v(0, 1, 4.6);
                s.boom(c, 8, 0xFF3010);
                Show.rageBurst(s.w, s.at(c));
                Show.throwLand(s.w, s.at(mid));
                s.smash(c, 1.4, 1.3, 24);
            }
        });
    }

    // ───────── チョコ×ハム ─────────

    private static void parcel(Stage s) {
        Stage.Actor choco = s.actor(Chara.CHAISU);
        Stage.Actor ham = s.actor(Chara.HAM);
        choco.put(-1.8, 0, 0);
        ham.put(1.8, 0, 0);
        choco.pose(G_READY);
        ham.pose(G_READY);
        s.camera(0, 5.2, -6, 0, 2, 4.5);
        Vec3d c = v(0, 0, 7);
        Stage.Prop[] box = new Stage.Prop[2];
        double[] size = {0};
        s.run(150, t -> {
            if (t == 28) choco.pose(1);
            if (t >= 30 && t < 44) {
                double k = (t - 30) / 14.0;
                Show.selection(s.w, s.at(c.add(0, 1, 0)), s.sideVec(), 3 * k + .2, 1.5 * k + .2, t);
                Show.cursor(s.w, s.at(c.add(3 * k, 1 - 1.5 * k, 0)), s.sideVec());
            }
            if (t == 44) {
                box[0] = s.prop("brown_mushroom_block", c.x, .1, c.z, .2, .2, .2);
                box[1] = s.prop("stripped_birch_wood", c.x, .12, c.z, .05, .22, .22);
                s.sound("item.armor.equip_leather", 2f, 0.6f);
            }
            if (t >= 44 && t < 52) size[0] = 3.6 * Math.min(1, (t - 43) / 7.0);
            if (t == 50) {
                for (Stage.Foe f : s.foes) {
                    f.e.addStatusEffect(new StatusEffectInstance(StatusEffects.INVISIBILITY, 60, 0, false, false, false));
                    f.pos = v(c.x, 0, c.z);
                }
                s.flash(c.add(0, 1, 0));
                s.boom(c.add(0, 1, 0), 3, 0xC09050);
            }
            if (t >= 54 && t <= 62) size[0] = 3.6 - 2.2 * (t - 54) / 8;
            if (t == 54) {
                ham.pose(6);
                ham.go(v(0, 0, 5.2), 9, 1.4);
            }
            if (t == 64) {
                ham.yaw = 0;
                ham.pose(25);
                choco.pose(G_READY);
            }
            Vec3d at = null;
            if (t >= 44 && t < 64) at = c;
            // 段ボールはハムの体と同じ向きに回る
            if (t >= 64 && t <= 82) {
                double turn = Math.toRadians(Math.min(1080, 60 * (t - 64)));
                at = ham.pos.add(-Math.sin(turn) * 1.5, .6, Math.cos(turn) * 1.5);
                if (t >= 68) {
                    Vec3d tail = ham.pos.add(-Math.sin(turn - .7) * 1.5, 1.2, Math.cos(turn - .7) * 1.5);
                    Show.swing(s.w, s.at(tail), t);
                }
            }
            if (t == 83) {
                Vec3d p = ham.pos.add(0, 1.3, 1.5);
                s.flash(p);
                Show.punch(s.w, s.at(p));
                Show.throwLand(s.w, s.at(ham.pos));
                size[0] = 1.4;
            }
            if (t >= 83 && t <= 106) {
                double k = Math.max(0, (t - 84) / 22.0);
                at = v(k * 2, .6 + k * 13, ham.pos.z + 1.5 + k * 22);
                for (Stage.Foe f : s.foes) f.pos = at;
                Show.flyingStar(s.w, s.at(at.add(0, .7, 0)));
            }
            if (t == 107) {
                Vec3d p = v(2, 13.6, ham.pos.z + 23.5);
                box[0].remove();
                box[1].remove();
                Show.starBurst(s.w, s.at(p));
                s.boom(p, 9, 0xFF5040);
                for (Stage.Foe f : s.foes) {
                    f.e.removeStatusEffect(StatusEffects.INVISIBILITY);
                    f.hit(36);
                }
            }
            // はじけたあと、生き残りは元の場所に落ちてくる
            if (t == 112) {
                for (Stage.Foe f : s.foes) f.pos = f.base.add(0, 2, 0);
            }
            if (t == 113) {
                for (Stage.Foe f : s.foes) f.pos = null;
            }
            if (at != null && box[0] != null) {
                double e = size[0];
                box[0].move(at.add(0, e / 2, 0));
                box[0].size(e, e, e);
                box[1].move(at.add(0, e / 2, 0));
                box[1].size(e * .2, e * 1.02, e * 1.02);
            }
        });
    }

    // ───────── チョコ×ヒレ ─────────

    private static void sketch(Stage s) {
        Stage.Actor me = s.actor(Chara.HAIME);
        Stage.Actor choco = s.actor(Chara.CHAISU);
        me.put(1.4, 0, 0);
        choco.put(-1.4, 0, 0);
        me.pose(H_READY);
        choco.pose(G_READY);
        s.camera(0, 4.5, -7, 0, 3.4, 5);
        double r = 1.5;
        List<Stage.Prop> body = new ArrayList<>();
        s.run(150, t -> {
            if (t == 28 || t == 41) choco.pose(0);
            double drawn = Math.max(0, Math.min(1, (t - 30) / 22.0));
            if (t >= 30 && t <= 52) {
                double g = drawn * Math.PI * 2;
                s.fx(Particles.CURSOR, v(Math.cos(g) * r, 5 + Math.sin(g) * r, 6.6), 0xFFFFFF, .9, 0);
            }
            if (t >= 30 && t < 60 && t % 3 == 0) {
                int count = (int) Math.round(drawn * 22);
                for (int i = 0; i <= count; i++) {
                    double g = i / 22.0 * Math.PI * 2;
                    s.fx(Particles.DAB, v(Math.cos(g) * r, 5 + Math.sin(g) * r, 6.6), 0xFF8AD8, .55, i);
                }
                if (drawn > .9) for (int i = 0; i < 5; i++) s.fx(Particles.DAB, v(i * .14, 5 + r + i * .22, 6.6), 0xFFE020, .45, i);
            }
            if (t == 56) me.pose(H_MAKE);
            if (t >= 58 && t < 72) {
                double g = (t % 8) / 8.0 * Math.PI * 2;
                gear(s, v(Math.cos(g) * r, 5 + Math.sin(g) * r, 6.4), 1.4, t);
                Fx.spawn(s.w, ParticleTypes.FIREWORK, s.at(0, 5, 6.2), 6, .8, .15);
            }
            if (t == 72) {
                body.add(s.prop("black_concrete", 0, 5, 6.6, 2.85, 1.65, 1.65));
                body.add(s.prop("black_wool", 0, 5, 6.6, 1.65, 2.85, 1.65));
                body.add(s.prop("obsidian", 0, 5, 6.6, 1.65, 1.65, 2.85));
                body.add(s.prop("iron_block", 0, 5 + r * 1.15, 6.6, .75, .6, .75));
                body.add(s.prop("redstone_block", 0, 5, 6.6 - r, .75, .75, .15));
                s.flash(v(0, 5, 6.2));
                s.fx(Particles.RING, v(0, 5, 6.2), 0xFFFFFF, 6, 0);
                s.sound("block.anvil.use", 1.5f, 0.6f);
            }
            if (t == 80) me.pose(H_SWITCH);
            if (t == 82) choco.pose(G_READY);
            if (t >= 84 && t <= 98 && !body.isEmpty()) {
                double k = (t - 84) / 14.0;
                double y = 5 - 3.8 * k * k * k;
                double[] dy = {0, 0, 0, r * 1.15, 0};
                double[] dz = {0, 0, 0, 0, -r};
                for (int i = 0; i < body.size(); i++) body.get(i).move(0, y + dy[i], 6.6 + dz[i]);
                s.fx(Particles.GLOW, v(0, y + r + .5, 6.6), 0xFFA030, 1.6, 0);
                if (t % 3 == 0) s.sound("block.note_block.pling", 1.4f, 2f - (t - 84) * .08f);
            }
            if (t == 99) {
                body.forEach(Stage.Prop::remove);
                body.clear();
                Vec3d m = v(0, 1.2, 6.6);
                s.flash(m);
                s.boom(m, 10, 0xFF7010);
                s.boom(m.add(-2.4, .5, 0), 5, 0xFF8AD8);
                s.boom(m.add(2.4, 1, 0), 5, 0x60D0FF);
                inkBurst(s, m.add(0, 1, 0), 44, 5);
                double[][] spots = {{-2.6, 6}, {0, 7.4}, {2.6, 6.2}, {-1, 4.8}, {1.4, 4.6}};
                for (int i = 0; i < spots.length; i++) Show.splat(s.w, s.at(spots[i][0], .1, spots[i][1]), INKS[i], 2.6);
                s.smash(m, 1.4, 1.2, 38);
            }
        });
    }

    // ───────── チョコ×ギン ─────────

    private static void copy(Stage s) {
        Stage.Actor choco = s.actor(Chara.CHAISU);
        Stage.Actor gin = s.actor(Chara.GIN);
        choco.put(1.6, 0, 0);
        gin.put(-1.4, 0, 0);
        choco.pose(G_READY);
        gin.pose(G_READY);
        s.camera(0, 6.5, -5, 0, .8, 5.5);
        Vec3d mid = v(0, 0, 6.4);
        List<Stage.Clone> clones = new ArrayList<>();
        s.run(145, t -> {
            if (t == 28) choco.pose(2);
            if (t >= 30 && t < 40) {
                Show.selection(s.w, s.at(gin.pos.add(0, 1, 0)), s.sideVec(), .8, 1.1, t);
                if (t % 4 == 0) Show.pcWindow(s.w, s.at(gin.pos.add(0, 2.8, 0)), s.sideVec(), 1, .5);
            }
            if (t == 40) s.say("Ctrl+C", 0xFF8AD8);
            if (t >= 46 && t < 64 && t % 2 == 0) {
                int i = (t - 46) / 2 + 1;
                Vec3d p = ringPos(mid, i);
                Stage.Clone c = s.new Clone(gin, p);
                c.move(p, Stage.yawTo(p, mid));
                clones.add(c);
                Show.pcWindow(s.w, s.at(p.add(0, 1.2, 0)), s.sideVec(), .7, .9);
                s.fx(Particles.IMPACT, p.add(0, 1, 0), 0x60D8FF, 1.2, 0);
                s.say("Ctrl+V  x" + (clones.size() + 1), 0xFF8AD8);
                s.sound("block.note_block.bit", 1.2f, 0.8f + i * .1f);
            }
            if (t == 66) {
                Vec3d p = ringPos(mid, 0);
                gin.put(p.x, p.y, p.z);
                gin.face(mid);
                gin.pose(G_STICK);
                ring(s, mid.x, mid.z, 0x60D8FF, 9);
            }
            if (t == 76) {
                for (Stage.Clone c : clones) {
                    Vec3d to = mid.add((mid.x - c.pos.x) * .9, 0, (mid.z - c.pos.z) * .9);
                    s.streak(c.pos, to, 0x60D8FF);
                    c.move(to, Stage.yawTo(c.pos, to));
                }
                Vec3d to = mid.add((mid.x - gin.pos.x) * .9, 0, (mid.z - gin.pos.z) * .9);
                s.streak(gin.pos, to, 0x60D8FF);
                gin.put(to.x, to.y, to.z);
                s.sound("entity.player.attack.sweep", 2f, 0.7f);
            }
            if (t >= 78 && t <= 90 && t % 2 == 0) {
                int i = (t - 78) / 2;
                slash(s, mid.add(Math.sin(i * 2) * 1.2, 1 + (i % 3) * .5, Math.cos(i * 3)), i % 2 == 0 ? 0xFFFFFF : 0x80E8FF, 4.5, i);
                s.liftAll(.5, 0);
                s.hitAll(2);
            }
            if (t == 100) {
                Vec3d m = mid.add(0, 1, 0);
                s.flash(m);
                s.boom(m, 8, 0x40C0FF);
                Show.rays(s.w, s.at(m), 22, .5, 6);
                s.smash(m, 1.3, 1.2, 22);
            }
            if (t >= 106 && t <= 122 && t % 2 == 0 && !clones.isEmpty()) {
                Stage.Clone c = clones.remove(clones.size() - 1);
                s.fx(Particles.SPARK, c.pos.add(0, 1, 0), 0x80E8FF, 1.2, 0);
                c.remove();
            }
        });
    }

    private static Vec3d ringPos(Vec3d mid, int i) {
        return mid.add(Math.cos(i / 10.0 * 6.283) * 3.6, 0, Math.sin(i / 10.0 * 6.283) * 3.2);
    }

    // ───────── ヒレ×ハイセ ─────────

    private static void robo(Stage s) {
        Stage.Actor me = s.actor(Chara.HAIME);
        Stage.Actor haise = s.actor(Chara.HAISE);
        me.put(2.6, 0, .6);
        haise.put(-2.6, 0, .6);
        me.pose(H_READY);
        haise.pose(G_READY);
        s.camera(3, 5, -6, 0, 2.2, 5.5);
        double pz = 3.4;
        // 部品: 出てくる順番, x, y, z, 幅, 高さ, 奥行き (ブロックの16分の1)
        double[][] parts = {
                {0, -.5, .55, 0, 11, 18, 11}, {0, .5, .55, 0, 11, 18, 11}, {1, 0, 1.75, 0, 28, 20, 16}, {2, 0, 1.75, -.55, 9, 9, 2},
                {3, 0, 2.75, 0, 15, 12, 13}, {3, 0, 2.8, -.45, 11, 3, 1}, {4, -1.2, 1.8, 0, 9, 9, 12}, {4, 1.2, 1.8, 0, 9, 9, 12},
                {5, -1.2, 1.8, .5, 13, 13, 11}, {5, 1.2, 1.8, .5, 13, 13, 11}, {5, 0, 3.3, 0, 2, 7, 2}};
        String[] blocks = {"polished_deepslate", "polished_deepslate", "copper_block", "sea_lantern", "iron_block", "redstone_block",
                "polished_andesite", "polished_andesite", "orange_concrete", "orange_concrete", "gold_block"};
        Stage.Prop[] robot = new Stage.Prop[parts.length];
        s.run(155, t -> {
            if (t == 28) me.pose(H_MAKE);
            if (t >= 30 && t < 58) {
                gear(s, v(Math.sin(t * 1.3) * 1.6, .8 + (t % 9) * .3, pz - .5), .9, t);
                if (t % 4 == 0) {
                    ring(s, 0, pz, 0xFFA030, 3);
                    s.sound("block.anvil.place", 0.5f, 1.2f);
                }
            }
            double punchL = 0;
            double punchR = 0;
            if (t >= 70 && t <= 73) punchR = (t - 69) * 1.6;
            if (t >= 74 && t <= 78) punchR = Math.max(0, 6.4 - (t - 73) * 1.6);
            if (t >= 82 && t <= 85) punchL = (t - 81) * 1.6;
            if (t >= 86 && t <= 90) punchL = Math.max(0, 6.4 - (t - 85) * 1.6);
            int built = t >= 58 ? 7 : (int) Math.floor((t - 30) / 4.4);
            for (int i = 0; i < parts.length; i++) {
                double[] q = parts[i];
                if (t < 30 || built < q[0]) continue;
                double z = pz + q[3];
                if (i == 6 || i == 8) z += punchL;
                if (i == 7 || i == 9) z += punchR;
                if (robot[i] == null) robot[i] = s.prop(blocks[i], q[1], q[2], z, q[4] / 16, q[5] / 16, q[6] / 16);
                else robot[i].move(q[1], q[2], z);
            }
            if (t == 58) {
                s.flash(v(0, 2.8, pz - .6));
                me.pose(H_SWITCH);
                haise.pose(S_TYPE);
                s.say("PLAYER 2 READY", 0xC070FF);
                s.sound("block.beacon.activate", 1.6f, 1.4f);
            }
            if (t == 68) {
                s.say("→ → A", 0x60F0FF);
                haise.pose(S_TYPE);
            }
            if (t == 73) {
                s.boom(v(.9, 1.4, 9.6), 5, 0xFF7010);
                s.hitAll(8);
            }
            if (t == 80) {
                s.say("← ← B", 0x60F0FF);
                haise.pose(S_TYPE);
            }
            if (t == 85) {
                s.boom(v(-.9, 1.4, 9.6), 5, 0xFF7010);
                s.hitAll(8);
            }
            if (t == 92) {
                s.say("↓ ↘ → + START", 0x60F0FF);
                haise.pose(S_ENTER);
                s.sound("block.beacon.power_select", 2f, 0.6f);
            }
            if (t >= 92 && t < 106) {
                s.fx(Particles.GLOW, v(0, 1.75, pz - .9), 0x80E8FF, .5 + (t - 92) * .16, 0);
                Fx.spawn(s.w, ParticleTypes.FIREWORK, s.at(0, 1.75, pz - 1), 4, .2, .12);
            }
            if (t == 106) {
                s.flash(v(0, 1.6, pz + 1));
                me.pose(H_READY);
                s.sound("entity.wither.shoot", 2f, 0.5f);
            }
            if (t >= 106 && t <= 122) {
                for (double z = pz + .6; z < 15; z += .9) {
                    s.fx(Particles.GLOW, v(0, 1.6, z), t % 2 == 0 ? 0x80E8FF : 0xFFFFFF, 2.0, 0);
                }
                if (t % 3 == 0) {
                    s.boom(v((t % 5) - 2, 1, 10), 3, 0x40C0FF);
                    s.hitAll(4);
                }
            }
            if (t == 122) s.smash(v(0, 0, 6), 1.2, .6, 6);
            if (t == 123) s.say("CLEAR!", 0xFFE060);
        });
    }

    // ───────── ギン×ハイセ ─────────

    private static void pause(Stage s) {
        Stage.Actor haise = s.actor(Chara.HAISE);
        Stage.Actor gin = s.actor(Chara.GIN);
        haise.put(1.6, 0, 0);
        gin.put(-1.6, 0, 0);
        haise.pose(G_READY);
        gin.pose(G_READY);
        s.camera(0, 4.8, -5.5, 0, 1.2, 5);
        List<Vec3d> marks = new ArrayList<>();
        List<Stage.Prop> cuts = new ArrayList<>();
        s.run(140, t -> {
            if (t == 28) haise.pose(P_HAND);
            if (t == 34) {
                s.flash(haise.pos.add(0, 1.5, .5));
                ring(s, haise.pos.x, haise.pos.z, 0xC070FF, 8);
                s.say("|| PAUSE", 0xC070FF);
                s.sound("block.beacon.deactivate", 2f, 1.6f);
            }
            if (t == 48) haise.pose(G_READY);
            if (t >= 42 && t <= 82 && (t - 42) % 5 == 0) {
                int k = (t - 42) / 5;
                Stage.Foe f = s.foes.get(k % s.foes.size());
                double g = k * 2.3;
                Vec3d target = f.base.add(Math.cos(g) * 1.2, 0, Math.sin(g) * 1.2 - .3);
                s.streak(gin.pos, target, 0x60D8FF);
                gin.put(target.x, target.y, target.z);
                gin.face(f.base);
                gin.pose(G_STICK);
                Vec3d mark = s.local(f.mid()).add(0, 0, -.5);
                marks.add(mark);
                for (int i = -2; i <= 2; i++) {
                    cuts.add(s.prop("sea_lantern", mark.x + i * .24 * Math.cos(g), mark.y + i * .24 * Math.sin(g), mark.z, .16, .16, .06));
                }
                s.sound("entity.player.attack.sweep", 0.8f, 1.8f);
            }
            if (t == 88) {
                s.streak(gin.pos, v(-1.6, 0, 0), 0x60D8FF);
                gin.put(-1.6, 0, 0);
                gin.yaw = 0;
                gin.pose(G_READY);
            }
            if (t == 94) {
                haise.pose(S_ENTER);
                s.say("▶ RESUME", 0x60F0FF);
            }
            if (t == 99) {
                cuts.forEach(Stage.Prop::remove);
                cuts.clear();
                s.flash(v(0, 1.5, 6));
                for (int i = 0; i < marks.size(); i++) {
                    Vec3d p = marks.get(i);
                    slash(s, p, i % 2 == 0 ? 0xC070FF : 0x80E8FF, 3.4, i);
                    if (i < 5) {
                        s.boom(p, 3.2, 0x40C0FF);
                        bits(s, p, 10, 1.2);
                    }
                }
                s.smash(v(0, 0, 6.6), 1.4, 1.2, 36);
            }
        });
    }

    // ───────── ハム×ハイセ ─────────

    private static void fight(Stage s) {
        Stage.Actor ham = s.actor(Chara.HAM);
        Stage.Actor haise = s.actor(Chara.HAISE);
        ham.put(-4.6, 0, 5);
        haise.put(4.6, 0, 5);
        ham.pose(G_READY);
        haise.pose(G_READY);
        ham.yaw = -90;
        haise.yaw = 90;
        s.camera(0, 3, -4.5, 0, 1.8, 5);
        // 打ち合いの中心。敵はまとめてここに置く
        Vec3d[] fp = {v(0, 0, 5)};
        Vec3d[] fly = {v(0, 0, 5), v(0, 0, 5)};
        int[] flight = {0, 0};
        s.run(145, t -> {
            if (flight[1] > 0 && flight[0] < flight[1]) {
                flight[0]++;
                double k = (double) flight[0] / flight[1];
                fp[0] = fly[0].lerp(fly[1], k).add(0, Math.sin(k * Math.PI) * .3, 0);
            }
            if (t < 104) {
                for (int i = 0; i < s.foes.size(); i++) {
                    Stage.Foe f = s.foes.get(i);
                    Vec3d off = f.base.subtract(0, 0, 5).multiply(1, 0, 1);
                    f.pos = fp[0].add(off).add(0, f.base.y, 0);
                }
            }
            if (t == 28) {
                ham.pose(F_SET);
                haise.pose(F_SET);
            }
            if (t >= 32 && t < 39 && t % 2 == 0) {
                s.fx(Particles.SPARK, ham.pos.add(0, .2, 0), 0xFF3018, .8, 0);
                s.fx(Particles.SPARK, haise.pos.add(0, .2, 0), 0xB060FF, .8, 0);
            }
            if (t == 39) {
                s.streak(ham.pos, v(3, 0, 5), 0xFF3018);
                s.streak(haise.pos, v(-3, 0, 5), 0xB060FF);
                ham.put(3, 0, 5);
                haise.put(-3, 0, 5);
                ham.pose(G_STICK);
                haise.pose(G_STICK);
                s.sound("entity.player.attack.sweep", 2f, 0.8f);
            }
            if (t == 45) {
                Vec3d p = fp[0].add(0, 1.3, -.5);
                slash(s, p, 0xFF3018, 3.2, 0);
                slash(s, p, 0xB060FF, 3.2, 3);
                s.fx(Particles.IMPACT, p, 0xFF60C0, 2.4, 0);
                s.hitAll(4);
            }
            // 打ち返し合い: 時刻, ハムの番か, 動き, 飛ばす先x, y
            double[][] combo = {{50, 1, S_UPPER, .2, 3.4}, {58, 0, S_KICK, -3, .6}, {65, 1, S_POINT, 3, 2.4}, {71, 0, S_KICK, -2.6, 3},
                    {76, 1, S_SWIPE, 2.4, .6}, {80, 0, S_POINT, -1.8, 2.6}, {84, 1, S_UPPER, 0, 5.4}};
            for (double[] c : combo) {
                if (t != (int) c[0]) continue;
                Stage.Actor a = c[1] > 0 ? ham : haise;
                int color = c[1] > 0 ? 0xFF3018 : 0xB060FF;
                Vec3d to = v(c[3], c[4], 5);
                int dir = to.x > fp[0].x ? 1 : -1;
                Vec3d stand = v(fp[0].x - dir * 1.15, Math.max(0, fp[0].y - .2), 5);
                s.streak(a.pos, stand, color);
                a.go(stand, 2, 0);
                a.yaw = -90 * dir;
                a.pose((int) c[2]);
                Vec3d p = fp[0].add(0, 1.3, -.5);
                s.fx(Particles.IMPACT, p, 0xFFFFFF, 1.1, 0);
                s.fx(Particles.IMPACT, p, color, 1.8, .4);
                s.streak(fp[0], to, 0xFFFFFF);
                s.hitAll(3);
                s.sound("entity.player.attack.crit", 1.6f, 0.7f + (t - 50) * .02f);
                fly[0] = fp[0];
                fly[1] = to;
                flight[0] = 0;
                flight[1] = t >= 71 ? 3 : 4;
            }
            if (t == 71) s.camera(1.5, 3.5, -4.5, 0, 2.6, 5);
            // ハムだけが跳んで構える。ハイセは着地して離れる
            if (t == 89) {
                s.streak(ham.pos, v(1.3, 5.2, 5), 0xFF3018);
                ham.go(v(1.3, 5.2, 5), 5, 0);
                haise.go(v(-3, 0, 5), 6, 0);
                ham.yaw = 90;
                haise.yaw = -90;
                ham.pose(S_FINAL);
                haise.pose(G_READY);
                s.camera(0, 3, -6, 0, 5, 5);
            }
            if (t > 92 && t < 101) s.fx(Particles.GLOW, ham.pos.add(-.4, 2.2, 0), 0xFF3018, .6 + (t - 92) * .16, 0);
            if (t == 100) {
                Vec3d p = fp[0].add(0, 1.3, -.5);
                s.flash(p);
                s.fx(Particles.IMPACT, p, 0xFF3018, 3.6, 0);
            }
            if (t == 101) {
                s.streak(fp[0], v(0, 0, 5), 0xFFFFFF);
                fly[0] = fp[0];
                fly[1] = v(0, 0, 5);
                flight[0] = 0;
                flight[1] = 3;
                ham.go(v(1.5, 0, 5), 3, 0);
                s.camera(0, 4, -6, 0, 1.8, 5);
            }
            if (t == 104) {
                Vec3d m = v(0, 1, 5);
                s.flash(m);
                s.boom(m, 8, 0xFF3010);
                Show.throwLand(s.w, s.at(0, 0, 5));
                ring(s, 0, 5, 0xFF9020, 5.5);
                Show.pillar(s.w, s.at(0, 0, 5), 7);
                s.smash(v(0, 0, 4), 1.3, 1.1, 24);
                ham.pose(S_LAND);
            }
        });
    }
}
