package com.sharkfin.hirechars.client.mixin;

import com.sharkfin.hirechars.client.ShowPlayer;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** ギンの技の間は本人を丸ごと描かない (透明化だけだと防具と持ち物が残る) */
@Mixin(EntityRenderDispatcher.class)
public class EntityRenderDispatcherMixin {
    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    private <E extends Entity> void hirechars$hide(E entity, Frustum frustum, double x, double y, double z,
                                                  CallbackInfoReturnable<Boolean> cir) {
        if (ShowPlayer.hides(entity.getId())) cir.setReturnValue(false);
    }
}
