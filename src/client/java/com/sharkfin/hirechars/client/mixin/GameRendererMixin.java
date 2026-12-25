package com.sharkfin.hirechars.client.mixin;

import com.sharkfin.hirechars.client.Juice;
import com.sharkfin.hirechars.client.Shake;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
abstract class GameRendererMixin {
    @Inject(method = "tiltViewWhenHurt", at = @At("HEAD"))
    private void hirechars$shake(MatrixStack matrices, float tickDelta, CallbackInfo ci) {
        Shake.apply(matrices);
    }

    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void hirechars$kick(Camera camera, float tickDelta, boolean changingFov, CallbackInfoReturnable<Double> cir) {
        if (changingFov) cir.setReturnValue(cir.getReturnValue() * Juice.fov());
    }
}
