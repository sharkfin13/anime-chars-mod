package com.sharkfin.hirechars.client.mixin;

import com.sharkfin.hirechars.client.Shake;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
abstract class GameRendererMixin {
    @Inject(method = "tiltViewWhenHurt", at = @At("HEAD"))
    private void hirechars$shake(MatrixStack matrices, float tickDelta, CallbackInfo ci) {
        Shake.apply(matrices);
    }
}
