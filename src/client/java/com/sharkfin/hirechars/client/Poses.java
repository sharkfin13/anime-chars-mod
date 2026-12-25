package com.sharkfin.hirechars.client;

import dev.kosmx.playerAnim.api.firstPerson.FirstPersonConfiguration;
import dev.kosmx.playerAnim.api.firstPerson.FirstPersonMode;
import dev.kosmx.playerAnim.api.layered.IAnimation;
import dev.kosmx.playerAnim.api.layered.KeyframeAnimationPlayer;
import dev.kosmx.playerAnim.api.layered.ModifierLayer;
import dev.kosmx.playerAnim.api.layered.modifier.AbstractFadeModifier;
import dev.kosmx.playerAnim.core.data.KeyframeAnimation;
import dev.kosmx.playerAnim.core.util.Ease;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationFactory;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.util.Identifier;

/** 能力の動きを PlayerAnimator で再生する (番号 = キャラ×4 + スキル、20以降はコンボ技) */
final class Poses {
    private static final Identifier LAYER = Identifier.of("hirechars", "skill");

    static void register() {
        PlayerAnimationFactory.ANIMATION_DATA_FACTORY.registerFactory(LAYER, 1500, player -> new ModifierLayer<IAnimation>());
    }

    @SuppressWarnings("unchecked")
    private static ModifierLayer<IAnimation> layer(AbstractClientPlayerEntity player) {
        return (ModifierLayer<IAnimation>) PlayerAnimationAccess.getPlayerAssociatedData(player).get(LAYER);
    }

    static void play(int entityId, int pose) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null || !(client.world.getEntityById(entityId) instanceof AbstractClientPlayerEntity player)) return;
        KeyframeAnimation animation = Anims.build(pose);
        ModifierLayer<IAnimation> layer = layer(player);
        if (animation == null || layer == null) return;
        // 一人称でも腕の動きが見えるようにする
        layer.replaceAnimationWithFade(AbstractFadeModifier.standardFadeIn(2, Ease.INOUTSINE),
                new KeyframeAnimationPlayer(animation)
                        .setFirstPersonMode(FirstPersonMode.THIRD_PERSON_MODEL)
                        .setFirstPersonConfiguration(new FirstPersonConfiguration(true, true, true, true)));
    }
}
