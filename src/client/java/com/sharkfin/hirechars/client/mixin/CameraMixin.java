package com.sharkfin.hirechars.client.mixin;

import com.sharkfin.hirechars.client.DuoCamera;
import com.sharkfin.hirechars.client.ShowPlayer;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
abstract class CameraMixin {
    @Shadow
    protected abstract void setPos(Vec3d pos);

    @Shadow
    protected abstract void setRotation(float yaw, float pitch);

    @Inject(method = "update", at = @At("TAIL"))
    private void hirechars$duo(BlockView area, Entity focused, boolean thirdPerson, boolean inverse, float tickDelta, CallbackInfo ci) {
        if (!DuoCamera.active()) {
            Camera self = (Camera) (Object) this;
            ShowPlayer.View view = ShowPlayer.camera(self.getPos(), self.getYaw(), self.getPitch(), tickDelta);
            if (view != null) {
                setRotation(view.yaw(), view.pitch());
                setPos(view.pos());
            }
            return;
        }
        DuoCamera.step();
        setRotation(DuoCamera.yaw(), DuoCamera.pitch());
        setPos(DuoCamera.pos());
    }
}
