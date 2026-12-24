package com.sharkfin.hirechars;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.Vec3d;

import java.util.Arrays;
import java.util.List;

/** ガチャで出る武器と防具 */
public enum Gear {
    // N
    STONE_SWORD(0, Items.STONE_SWORD, "ラフ画の剣", null),
    STONE_AXE(0, Items.STONE_AXE, "ラフ画の斧", null),
    LEATHER_CHEST(0, Items.LEATHER_CHESTPLATE, "下書きエプロン", null),
    LEATHER_BOOTS(0, Items.LEATHER_BOOTS, "下書きの靴", null),
    // R
    IRON_SWORD(1, Items.IRON_SWORD, "清書の剣", null),
    BOW(1, Items.BOW, "清書の弓", null),
    IRON_HELMET(1, Items.IRON_HELMET, "清書のかぶと", null),
    IRON_CHEST(1, Items.IRON_CHESTPLATE, "清書の胸当て", null),
    // SR
    THUNDER(2, Items.DIAMOND_SWORD, "雷ペンソード", "攻撃すると相手に雷が落ちる"),
    VAMPIRE(2, Items.DIAMOND_AXE, "吸い取りカッター", "攻撃すると体力が回復する"),
    STAMP(2, Items.MACE, "特大スタンプ", "攻撃すると相手が空高く吹き飛ぶ"),
    LIGHT_BOOTS(2, Items.DIAMOND_BOOTS, "軽量化ブーツ", "履くと速く高く跳べて、落下ダメージなし"),
    FIRE_LAYER(2, Items.DIAMOND_CHESTPLATE, "防火レイヤー", "着ると炎と溶岩が効かない"),
    // SSR
    RAINBOW(3, Items.NETHERITE_SWORD, "虹色大剣", "攻撃すると虹の衝撃波が周りの敵を斬る"),
    ERASER(3, Items.NETHERITE_SWORD, "消しゴムブレード", "攻撃すると15%で敵を消し去る(ボスとプレイヤーは除く)"),
    GUARD_LAYER(3, Items.NETHERITE_CHESTPLATE, "保護レイヤー", "着ると硬くなり、体力が回復し続ける"),
    SIGHT(3, Items.NETHERITE_HELMET, "高解像度ゴーグル", "暗視と水中呼吸が付き、周りの敵が光って見える");

    private static final String KEY = "hirechars_gear";

    final int rank;
    final Item item;
    final String label;
    final String ability;

    Gear(int rank, Item item, String label, String ability) {
        this.rank = rank;
        this.item = item;
        this.label = label;
        this.ability = ability;
    }

    private static final String[] RANKS = {"N", "R", "SR", "SSR"};
    private static final int[] COLORS = {0xBBBBBB, 0x40A0FF, 0xFFD030, 0xFF60D0};

    static void register() {
        AttackEntityCallback.EVENT.register((player, world, hand, target, hit) -> {
            if (player instanceof ServerPlayerEntity p && target instanceof LivingEntity victim && !p.isSpectator()) {
                Gear gear = of(p.getStackInHand(hand));
                // 力をためた攻撃のときだけ発動する
                if (gear != null && gear.ability != null && p.getAttackCooldownProgress(0.5f) > 0.9f && Skills.isEnemy(p, victim)) {
                    Tasks.later(1, () -> gear.onHit(p, victim));
                }
            }
            return ActionResult.PASS;
        });
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) ->
                !(source.isIn(DamageTypeTags.IS_FALL) && of(entity.getEquippedStack(EquipmentSlot.FEET)) == LIGHT_BOOTS));
    }

    static Gear of(ItemStack stack) {
        String id = stack.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT).copyNbt().getString(KEY);
        for (Gear g : values()) {
            if (g.name().equals(id)) return g;
        }
        return null;
    }

    static void gacha(ServerPlayerEntity p) {
        ServerWorld w = p.getServerWorld();
        // エメラルドを1個「課金」するとSR以上確定
        boolean paid = false;
        for (int i = 0; i < p.getInventory().size(); i++) {
            ItemStack s = p.getInventory().getStack(i);
            if (s.isOf(Items.EMERALD)) {
                s.decrement(1);
                paid = true;
                break;
            }
        }
        int roll = w.random.nextInt(100);
        int rank = paid ? (roll < 70 ? 2 : 3) : (roll < 50 ? 0 : roll < 80 ? 1 : roll < 95 ? 2 : 3);
        List<Gear> pool = Arrays.stream(values()).filter(g -> g.rank == rank).toList();
        Gear gear = pool.get(w.random.nextInt(pool.size()));
        ItemStack stack = gear.create(w);
        p.sendMessage(Text.literal(paid ? "課金した! ガチャを回す…" : "無料ガチャを回す…").withColor(0xFF8AD8), false);
        Tasks.run(age -> {
            if (age < 30) {
                Fx.burst(w, p.getPos().add(0, 2.4, 0), COLORS[w.random.nextInt(COLORS.length)], 8, 0.3);
                if (age % 5 == 0) Fx.sound(p, "block.note_block.hat", 1f, 1f + age * 0.03f);
                return true;
            }
            p.sendMessage(Text.literal("【" + RANKS[rank] + "】" + gear.label + " が出た!").withColor(COLORS[rank]), false);
            Fx.burst(w, p.getPos().add(0, 1.5, 0), COLORS[rank], 40 + rank * 40, 0.8);
            Fx.sound(p, rank >= 2 ? "ui.toast.challenge_complete" : "block.note_block.bell", 1f, 1f);
            ItemStack give = stack.copy();
            if (p.isDisconnected() || !p.giveItemStack(give)) p.dropItem(give, false);
            return false;
        });
    }

    private static void enchant(ServerWorld w, ItemStack stack, RegistryKey<Enchantment> key, int level) {
        w.getRegistryManager().get(RegistryKeys.ENCHANTMENT).getEntry(key).ifPresent(entry -> stack.addEnchantment(entry, level));
    }

    private ItemStack create(ServerWorld w) {
        ItemStack stack = new ItemStack(item);
        stack.set(DataComponentTypes.CUSTOM_NAME, Text.literal("【" + RANKS[rank] + "】" + label)
                .styled(s -> s.withColor(COLORS[rank]).withItalic(false)));
        NbtCompound nbt = new NbtCompound();
        nbt.putString(KEY, name());
        stack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(nbt));
        if (ability != null) {
            stack.set(DataComponentTypes.LORE, new LoreComponent(List.of(
                    Text.literal(ability).styled(s -> s.withColor(0x80E0FF).withItalic(false)))));
        }
        if (rank >= 1) {
            enchant(w, stack, Enchantments.UNBREAKING, rank);
            boolean armor = name().contains("CHEST") || name().contains("BOOTS") || name().contains("HELMET")
                    || this == FIRE_LAYER || this == GUARD_LAYER || this == SIGHT;
            if (armor) enchant(w, stack, Enchantments.PROTECTION, rank);
            else if (this == BOW) enchant(w, stack, Enchantments.POWER, 2);
            else enchant(w, stack, Enchantments.SHARPNESS, rank + (rank == 3 ? 2 : 0));
        }
        if (rank == 3) enchant(w, stack, Enchantments.MENDING, 1);
        return stack;
    }

    private void onHit(ServerPlayerEntity p, LivingEntity victim) {
        ServerWorld w = p.getServerWorld();
        Vec3d at = victim.getPos();
        switch (this) {
            case THUNDER -> {
                LightningEntity bolt = EntityType.LIGHTNING_BOLT.create(w);
                if (bolt != null) {
                    bolt.setCosmetic(true);
                    bolt.refreshPositionAfterTeleport(at);
                    w.spawnEntity(bolt);
                }
                if (victim.isAlive()) Skills.hit(p, victim, 7);
            }
            case VAMPIRE -> {
                p.heal(3);
                Fx.line(w, Fx.dust(0xFF3050, 1f), at.add(0, 1, 0), p.getPos().add(0, 1, 0));
            }
            case STAMP -> {
                victim.setVelocity(0, 1.4, 0);
                victim.velocityModified = true;
                Fx.spawn(w, ParticleTypes.EXPLOSION, at, 3, 0.4, 0);
                Fx.soundAt(w, at, "item.mace.smash_ground", 1f, 1f);
            }
            case RAINBOW -> {
                int[] colors = {0xFF3030, 0xFFE020, 0x40E040, 0x30B0FF, 0xC050FF};
                for (int i = 0; i < colors.length; i++) Fx.ring(w, Fx.dust(colors[i], 1.5f), at.add(0, 0.3 + i * 0.25, 0), 1.5 + i * 0.7);
                for (LivingEntity e : Skills.enemies(p, at, 5)) Skills.hit(p, e, 10);
                Fx.soundAt(w, at, "entity.player.attack.sweep", 1.2f, 0.7f);
            }
            case ERASER -> {
                boolean erasable = victim instanceof MobEntity && victim.isAlive() && victim.getMaxHealth() <= 100
                        && !(victim instanceof EnderDragonEntity) && !(victim instanceof WitherEntity);
                if (erasable && w.random.nextInt(100) < 15) {
                    Fx.spawn(w, ParticleTypes.POOF, at.add(0, 1, 0), 60, 0.4, 0.05);
                    Fx.soundAt(w, at, "block.wool.break", 1.5f, 0.6f);
                    victim.discard();
                }
            }
            default -> {
            }
        }
    }

    private static void give(ServerPlayerEntity p, RegistryEntry<StatusEffect> effect, int ticks, int level) {
        p.addStatusEffect(new StatusEffectInstance(effect, ticks, level, false, false, true));
    }

    /** 着ている間の効果。毎tick呼ばれる */
    static void wear(ServerPlayerEntity p) {
        if (p.age % 10 != 0 || p.isSpectator()) return;
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.FEET}) {
            Gear gear = of(p.getEquippedStack(slot));
            if (gear == null) continue;
            switch (gear) {
                case LIGHT_BOOTS -> {
                    give(p, StatusEffects.SPEED, 30, 1);
                    give(p, StatusEffects.JUMP_BOOST, 30, 1);
                }
                case FIRE_LAYER -> give(p, StatusEffects.FIRE_RESISTANCE, 30, 0);
                case GUARD_LAYER -> {
                    give(p, StatusEffects.RESISTANCE, 30, 1);
                    if (p.age % 60 == 0) p.heal(2);
                }
                case SIGHT -> {
                    give(p, StatusEffects.NIGHT_VISION, 230, 0);
                    give(p, StatusEffects.WATER_BREATHING, 30, 0);
                    for (LivingEntity e : Skills.enemies(p, p.getPos(), 20)) {
                        if (e instanceof MobEntity) e.addStatusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 30, 0));
                    }
                }
                default -> {
                }
            }
        }
    }
}
