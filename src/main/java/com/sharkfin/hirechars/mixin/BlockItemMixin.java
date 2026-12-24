package com.sharkfin.hirechars.mixin;

import com.sharkfin.hirechars.Room;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.util.ActionResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** 専用部屋にはブロックを置けない */
@Mixin(BlockItem.class)
public class BlockItemMixin {
    @Inject(method = "place(Lnet/minecraft/item/ItemPlacementContext;)Lnet/minecraft/util/ActionResult;", at = @At("HEAD"), cancellable = true)
    private void hirechars$noPlaceInRoom(ItemPlacementContext context, CallbackInfoReturnable<ActionResult> info) {
        if (context.getWorld().getRegistryKey() == Room.KEY) {
            info.setReturnValue(ActionResult.FAIL);
        }
    }
}
