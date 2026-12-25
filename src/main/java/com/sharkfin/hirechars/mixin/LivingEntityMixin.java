package com.sharkfin.hirechars.mixin;

import com.sharkfin.hirechars.Skills;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** 完全攻略の対象には、攻略した本人の攻撃が3倍で入る */
@Mixin(LivingEntity.class)
abstract class LivingEntityMixin {
    @ModifyVariable(method = "damage", at = @At("HEAD"), argsOnly = true)
    private float hirechars$walkthrough(float amount, DamageSource source) {
        return Skills.boost((LivingEntity) (Object) this, source, amount);
    }
}
