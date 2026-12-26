package com.sharkfin.hirechars;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.Vec3d;

/** どの技でどの演出を流すか */
final class Cast {
    private Cast() {
    }

    static void play(ServerPlayerEntity p, Chara c, int slot) {
        boolean rage = c == Chara.HAM && Skills.raging(p);
        switch (c) {
            case CHAISU -> {
                if (slot == 0) Shows.play(p, c, "0_0_v" + Palette.of(p).ordinal(), Shows.opt());
                if (slot == 2) Shows.play(p, c, "0_2", Shows.opt());
                // 虹色ガチャは Gear が、切り取りは Room の操作に合わせて流す
            }
            case HAM -> {
                if (slot == 3) Shows.play(p, c, "1_3", Shows.opt().follow());
                else {
                    Shows.Opt o = Shows.opt().firstPoseOnly(rage);
                    if (slot == 1) o.target(Skills.targetPos(p, 8));
                    if (slot == 2) o.follow();
                    Shows.play(p, c, "1_" + slot + (rage ? "_r" : ""), o);
                }
            }
            case HAIME -> haime(p, c, slot);
            case GIN -> gin(p, c, slot);
            case HAISE -> {
                Vec3d target = Skills.targetPos(p, 18);
                // 奥義は本人も斬りこむので、演出に合わせて動かす
                Shows.Opt o = Shows.opt().target(target);
                if (slot == 3) o.move(null);
                Shows.play(p, c, "4_" + slot, o);
            }
        }
        if (slot == 3) {
            Fx.sound(p, "entity.lightning_bolt.impact", 0.8f, 0.7f);
            Fx.sound(p, "block.end_portal.spawn", 0.5f, 1.6f);
        }
    }

    /** ハイセのコマンド: 打ちこんだ技のところだけ流す。finisher なら続けて必殺まで */
    static void command(ServerPlayerEntity p, int code, boolean finisher) {
        int from = code == 0 ? 0 : code == 1 ? 17 : 43;
        int to = code == 0 ? 17 : code == 1 ? 43 : finisher ? 124 : 64;
        Shows.play(p, Chara.HAISE, "4_0", Shows.opt().follow().slice(from, to));
    }

    private static void haime(ServerPlayerEntity p, Chara c, int slot) {
        float total = new float[]{14, 16, 18, 34}[slot];
        damage(p, c, "2_" + slot, total, slot == 3 ? 9 : 5, false);
    }

    private static void gin(ServerPlayerEntity p, Chara c, int slot) {
        float total = new float[]{14, 18, 12, 44}[slot];
        damage(p, c, "3_" + slot, total, slot == 3 ? 9 : 5.5, slot == 2);
    }

    /** ヒレとギン: 演出の当たる瞬間にダメージを分けて入れる */
    private static void damage(ServerPlayerEntity p, Chara c, String name, float total, double radius, boolean trap) {
        ShowData data = ShowData.get(name);
        int count = 0;
        float weights = 0;
        for (ShowData.Frame f : data.frames) {
            if (f.hit > 0) {
                count++;
                weights += f.hit == 2 ? 3 : 1;
            }
        }
        float unit = total / Math.max(1, weights);
        int last = count - 1;
        Shows.Run[] run = new Shows.Run[1];
        Vec3d target = Skills.targetPos(p, 24);
        run[0] = Shows.play(p, c, name, Shows.opt().target(target).move((level, index) -> {
            Vec3d center = run[0].center();
            double reach = Math.max(radius, data.radius + 2.5);
            for (LivingEntity e : Skills.enemies(p, center.add(0, 1, 0), reach)) {
                Skills.hit(p, e, unit * (level == 2 ? 3 : 1));
                if (trap) {
                    e.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 60, 5));
                    e.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 60, 1));
                }
                // 連続で当てる間は逃がさず、最後に打ち上げる
                if (index >= last) Skills.launch(center, e, 0.9, 0.7);
                else Skills.hold(e);
            }
        }));
    }
}
