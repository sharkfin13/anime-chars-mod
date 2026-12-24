package com.sharkfin.hirechars.client;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.PlayerEntityModel;

import java.util.HashMap;
import java.util.Map;

/** 能力を使ったときの体の動き */
public final class Poses {
    private record Playing(int pose, long start) {
    }

    private static final Map<Integer, Playing> PLAYING = new HashMap<>();
    // SLASH, THRUST, POINT_UP, ULT, DASH, CROSS, THROW の長さ(ミリ秒)
    private static final int[] LENGTH = {450, 600, 800, 1600, 700, 700, 500};

    static void play(int entityId, int pose) {
        if (pose >= 0 && pose < LENGTH.length) PLAYING.put(entityId, new Playing(pose, System.currentTimeMillis()));
    }

    static void clear() {
        PLAYING.clear();
    }

    private static float mix(float from, float to, float w) {
        return from + (to - from) * w;
    }

    private static void arm(ModelPart part, float w, float pitch, float yaw, float roll) {
        part.pitch = mix(part.pitch, pitch, w);
        part.yaw = mix(part.yaw, yaw, w);
        part.roll = mix(part.roll, roll, w);
    }

    public static void apply(int entityId, PlayerEntityModel<?> model) {
        Playing playing = PLAYING.get(entityId);
        if (playing == null) return;
        float t = (System.currentTimeMillis() - playing.start()) / (float) LENGTH[playing.pose()];
        if (t >= 1f) {
            PLAYING.remove(entityId);
            return;
        }
        float w = Math.max(0f, Math.min(1f, Math.min(t * 7f, (1f - t) * 5f)));
        float fast = 1f - (1f - t) * (1f - t) * (1f - t);
        ModelPart r = model.rightArm;
        ModelPart l = model.leftArm;
        switch (playing.pose()) {
            case 0 -> { // 大きく斬る
                arm(r, w, mix(-2.7f, -0.4f, fast), mix(-1.1f, 1.0f, fast), 0.1f);
                arm(l, w, 0.5f, 0f, -0.5f);
            }
            case 1 -> { // 両手を前に突き出す
                arm(r, w, -1.57f, -0.15f, 0f);
                arm(l, w, -1.57f, 0.15f, 0f);
            }
            case 2 -> { // 片手を高く上げる
                arm(r, w, -3.05f, 0f, -0.15f);
                arm(l, w, 0.2f, 0f, -0.6f);
                model.head.pitch = mix(model.head.pitch, -0.35f, w);
            }
            case 3 -> { // 奥義: 腕を交差させてから一気に広げる
                if (t < 0.4f) {
                    arm(r, w, -1.4f, -0.9f, 0f);
                    arm(l, w, -1.4f, 0.9f, 0f);
                    model.head.pitch = mix(model.head.pitch, 0.45f, w);
                } else {
                    float shake = (float) Math.sin(t * 90f) * 0.05f;
                    arm(r, w, -0.3f, 0f, 2.2f + shake);
                    arm(l, w, -0.3f, 0f, -2.2f - shake);
                    model.head.pitch = mix(model.head.pitch, -0.45f, w);
                }
            }
            case 4 -> { // 腕を後ろに流して走る
                arm(r, w, 1.35f, 0f, 0.25f);
                arm(l, w, 1.35f, 0f, -0.25f);
            }
            case 5 -> { // 腕を顔の前で交差
                arm(r, w, -1.9f, -0.75f, 0f);
                arm(l, w, -1.9f, 0.75f, 0f);
                model.head.pitch = mix(model.head.pitch, 0.3f, w);
            }
            default -> { // 投げる
                arm(r, w, mix(-3.3f, -0.6f, fast), 0f, 0.2f);
                arm(l, w, -1.2f, 0.3f, 0f);
            }
        }
        model.hat.copyTransform(model.head);
        model.rightSleeve.copyTransform(model.rightArm);
        model.leftSleeve.copyTransform(model.leftArm);
    }
}
