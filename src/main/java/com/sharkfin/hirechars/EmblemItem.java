package com.sharkfin.hirechars;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

import java.util.List;

public class EmblemItem extends Item {
    private final Chara chara;

    public EmblemItem(Chara chara) {
        super(new Item.Settings().maxCount(1));
        this.chara = chara;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        if (user instanceof ServerPlayerEntity player) {
            HireChars.select(player, chara);
        }
        return TypedActionResult.success(user.getStackInHand(hand), world.isClient);
    }

    @Override
    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType type) {
        tooltip.add(Text.literal("右クリックで「" + chara.label + "」になる").withColor(chara.color));
        String[] keys = {"R", "G", "V", "B"};
        for (int i = 0; i < 4; i++) {
            tooltip.add(Text.literal(keys[i] + ": " + chara.skills[i]).withColor(0xAAAAAA));
        }
    }
}
