package com.sharkfin.hirechars;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/** 一筆の色。しゃがみながらRで切り替える */
public enum Palette {
    RED("赤:燃える一筆(自分は攻撃アップ)", 0xFF3030, 11),
    YELLOW("黄:しびれる一筆(自分はスピードアップ)", 0xFFE020, 9),
    GREEN("緑:回復の一筆(自分の体力が戻る)", 0x40E040, 8),
    BLUE("青:凍る一筆(自分は防御アップ)", 0x30B0FF, 9);

    private static final Map<UUID, Palette> CURRENT = new HashMap<>();

    final String label;
    final int color;
    final float damage;

    Palette(String label, int color, float damage) {
        this.label = label;
        this.color = color;
        this.damage = damage;
    }

    static Palette of(ServerPlayerEntity p) {
        return CURRENT.getOrDefault(p.getUuid(), RED);
    }

    static void next(ServerPlayerEntity p) {
        Palette now = values()[(of(p).ordinal() + 1) % values().length];
        CURRENT.put(p.getUuid(), now);
        p.sendMessage(Text.literal(now.label).withColor(now.color), true);
        Fx.sound(p, "block.note_block.chime", 1f, 1f + now.ordinal() * 0.2f);
    }

    void onEnemy(LivingEntity e) {
        switch (this) {
            case RED -> e.setOnFireFor(5);
            case YELLOW -> {
                e.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 60, 4));
                e.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 60, 1));
            }
            case BLUE -> {
                e.setFrozenTicks(400);
                e.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 100, 2));
            }
            default -> {
            }
        }
    }

    void onSelf(ServerPlayerEntity p) {
        switch (this) {
            case RED -> p.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 160, 0));
            case YELLOW -> p.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 160, 1));
            case GREEN -> {
                p.heal(8);
                p.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 100, 1));
            }
            case BLUE -> p.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 160, 0));
        }
    }
}
