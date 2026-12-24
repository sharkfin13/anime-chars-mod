package com.sharkfin.hirechars.client;

import net.minecraft.client.item.ModelPredicateProviderRegistry;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

/** 専用の弓を引いたときの見た目を切り替える */
final class BowModels {
    static void register() {
        Item bow = Registries.ITEM.get(Identifier.of("hirechars", "bow"));
        ModelPredicateProviderRegistry.register(bow, Identifier.ofVanilla("pull"), (stack, world, entity, seed) ->
                entity == null || entity.getActiveItem() != stack
                        ? 0f : (stack.getMaxUseTime(entity) - entity.getItemUseTimeLeft()) / 20f);
        ModelPredicateProviderRegistry.register(bow, Identifier.ofVanilla("pulling"), (stack, world, entity, seed) ->
                entity != null && entity.isUsingItem() && entity.getActiveItem() == stack ? 1f : 0f);
    }
}
