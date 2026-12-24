package com.sharkfin.hirechars.client.mixin;

import com.sharkfin.hirechars.client.Poses;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityModel.class)
public class PlayerPoseMixin {
    @Inject(method = "setAngles(Lnet/minecraft/entity/LivingEntity;FFFFF)V", at = @At("TAIL"))
    private void hirechars$pose(LivingEntity entity, float a, float b, float c, float d, float e, CallbackInfo info) {
        Poses.apply(entity.getId(), (PlayerEntityModel<?>) (Object) this);
    }
}
