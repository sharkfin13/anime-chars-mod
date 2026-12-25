package com.sharkfin.hirechars.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.RotationAxis;

/** 画面のゆれ。設定の「ダメージの傾き」を0にすると止まる */
public final class Shake {
    private static float strength;
    private static long last;

    static void add(float power, double x, double y, double z) {
        double distance = Math.sqrt(MinecraftClient.getInstance().gameRenderer.getCamera().getPos().squaredDistanceTo(x, y, z));
        float near = (float) Math.max(0, 1 - distance / 18);
        strength = Math.min(1.2f, Math.max(strength, power * near));
    }

    public static void apply(MatrixStack matrices) {
        long now = System.nanoTime();
        float dt = Math.min(0.1f, (now - last) / 1e9f);
        last = now;
        if (strength < 0.01f) {
            strength = 0;
            return;
        }
        strength *= (float) Math.exp(-dt * 7);
        float s = strength * MinecraftClient.getInstance().options.getDamageTiltStrength().getValue().floatValue();
        double t = now / 1e9;
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees((float) Math.sin(t * 47) * s * 2.2f));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees((float) Math.sin(t * 61) * s * 1.4f));
    }
}
