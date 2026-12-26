package com.sharkfin.hirechars.client;

import com.sharkfin.hirechars.Net;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

/** 連携奥義の間だけ、2人が映る場所にカメラを置く */
public final class DuoCamera {
    private static boolean on;
    private static Perspective before;
    private static Vec3d pos;
    private static Vec3d want;
    private static float yaw;
    private static float wantYaw;
    private static float pitch;
    private static float wantPitch;
    private static long last;
    private static long until;

    static void set(Net.DuoCam c) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!c.on()) {
            stop();
            return;
        }
        want = new Vec3d(c.x(), c.y(), c.z());
        wantYaw = c.yaw();
        wantPitch = c.pitch();
        if (!on) {
            on = true;
            ShowPlayer.releaseCamera();
            before = client.options.getPerspective();
            client.options.setPerspective(Perspective.THIRD_PERSON_BACK);
            pos = want;
            yaw = wantYaw;
            pitch = wantPitch;
            last = System.nanoTime();
        }
        // 合図が届かなくなっても戻れるようにする
        until = System.currentTimeMillis() + 12000;
    }

    static void stop() {
        if (!on) return;
        on = false;
        if (before != null) MinecraftClient.getInstance().options.setPerspective(before);
    }

    public static boolean active() {
        if (on && System.currentTimeMillis() > until) stop();
        return on;
    }

    /** 描くたびに少しずつ目標へ寄せる */
    public static void step() {
        long now = System.nanoTime();
        float k = (float) Math.min(1.0, (now - last) / 1.0e9 * 8);
        last = now;
        pos = pos.lerp(want, k);
        yaw += MathHelper.wrapDegrees(wantYaw - yaw) * k;
        pitch += (wantPitch - pitch) * k;
    }

    public static Vec3d pos() {
        return pos;
    }

    public static float yaw() {
        return yaw;
    }

    public static float pitch() {
        return pitch;
    }
}
