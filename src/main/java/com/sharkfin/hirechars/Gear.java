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
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import java.util.Map;
import java.util.Locale;
import java.util.EnumMap;
import net.minecraft.util.Identifier;
import net.minecraft.sound.SoundEvents;
import net.minecraft.registry.Registry;
import net.minecraft.registry.Registries;
import net.minecraft.recipe.Ingredient;
import net.minecraft.item.ToolMaterials;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.SwordItem;
import net.minecraft.item.MaceItem;
import net.minecraft.item.BowItem;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.ArmorItem;
import net.minecraft.util.math.Vec3d;

import net.minecraft.entity.ItemEntity;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.RaycastContext;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import java.util.Arrays;
import java.util.List;

/** ガチャで出る武器と防具 */
public enum Gear {
    // N
    STONE_SWORD(0, "ラフ画の剣", null),
    STONE_AXE(0, "ラフ画の斧", null),
    LEATHER_CHEST(0, "下書きエプロン", null),
    LEATHER_BOOTS(0, "下書きの靴", null),
    // R
    IRON_SWORD(1, "清書の剣", null),
    BOW(1, "清書の弓", null),
    IRON_HELMET(1, "清書のかぶと", null),
    IRON_CHEST(1, "清書の胸当て", null),
    // SR
    THUNDER(2, "雷ペンソード", "攻撃すると相手に雷が落ちる"),
    VAMPIRE(2, "吸い取りカッター", "攻撃すると体力が回復する"),
    STAMP(2, "特大スタンプ", "攻撃すると相手が空高く吹き飛ぶ"),
    LIGHT_BOOTS(2, "軽量化ブーツ", "履くと速く高く跳べて、落下ダメージなし"),
    FIRE_LAYER(2, "防火レイヤー", "着ると炎と溶岩が効かない"),
    // SSR
    RAINBOW(3, "虹色大剣", "攻撃すると虹の衝撃波が周りの敵を斬る"),
    ERASER(3, "消しゴムブレード", "攻撃すると15%で敵を消し去る(ボスとプレイヤーは除く)"),
    GUARD_LAYER(3, "保護レイヤー", "着ると硬くなり、体力が回復し続ける"),
    SIGHT(3, "高解像度ゴーグル", "暗視と水中呼吸が付き、周りの敵が光って見える");

    private static final String KEY = "hirechars_gear";
    private static final String UNTIL = "hirechars_until";
    private static final int LIFETIME = 20 * 60 * 3;
    private static final Map<Gear, Item> ITEMS = new EnumMap<>(Gear.class);

    final int rank;
    final String label;
    final String ability;

    Gear(int rank, String label, String ability) {
        this.rank = rank;
        this.label = label;
        this.ability = ability;
    }

    Item item() {
        return ITEMS.get(this);
    }

    /** 専用アイテムを登録する */
    private static void registerItems() {
        // 防具の素材: 見た目は textures/models/armor/<名前>_layer_1.png
        RegistryEntry<ArmorMaterial> draft = material("draft", 1, 3, 2, 1, 0f, 0f, Items.LEATHER);
        RegistryEntry<ArmorMaterial> clean = material("clean", 2, 6, 5, 2, 0f, 0f, Items.IRON_INGOT);
        RegistryEntry<ArmorMaterial> light = material("light", 3, 8, 6, 3, 2f, 0f, Items.DIAMOND);
        RegistryEntry<ArmorMaterial> fire = material("fire", 3, 8, 6, 3, 2f, 0f, Items.DIAMOND);
        RegistryEntry<ArmorMaterial> guard = material("guard", 3, 8, 6, 3, 3f, 0.1f, Items.NETHERITE_INGOT);
        RegistryEntry<ArmorMaterial> sight = material("sight", 3, 8, 6, 3, 3f, 0.1f, Items.NETHERITE_INGOT);

        add(STONE_SWORD, sword(ToolMaterials.STONE, STONE_SWORD.settings()));
        add(STONE_AXE, axe(ToolMaterials.STONE, 7f, -3.2f, STONE_AXE.settings()));
        add(LEATHER_CHEST, armor(draft, ArmorItem.Type.CHESTPLATE, 5, LEATHER_CHEST.settings()));
        add(LEATHER_BOOTS, armor(draft, ArmorItem.Type.BOOTS, 5, LEATHER_BOOTS.settings()));
        add(IRON_SWORD, sword(ToolMaterials.IRON, IRON_SWORD.settings()));
        add(BOW, new BowItem(BOW.settings().maxDamage(384)));
        add(IRON_HELMET, armor(clean, ArmorItem.Type.HELMET, 15, IRON_HELMET.settings()));
        add(IRON_CHEST, armor(clean, ArmorItem.Type.CHESTPLATE, 15, IRON_CHEST.settings()));
        add(THUNDER, sword(ToolMaterials.DIAMOND, THUNDER.settings()));
        add(VAMPIRE, axe(ToolMaterials.DIAMOND, 5f, -3.0f, VAMPIRE.settings()));
        add(STAMP, new MaceItem(STAMP.settings().maxDamage(500)
                .component(DataComponentTypes.TOOL, MaceItem.createToolComponent())
                .attributeModifiers(MaceItem.createAttributeModifiers())));
        add(LIGHT_BOOTS, armor(light, ArmorItem.Type.BOOTS, 33, LIGHT_BOOTS.settings()));
        add(FIRE_LAYER, armor(fire, ArmorItem.Type.CHESTPLATE, 33, FIRE_LAYER.settings().fireproof()));
        add(RAINBOW, sword(ToolMaterials.NETHERITE, RAINBOW.settings().fireproof()));
        add(ERASER, sword(ToolMaterials.NETHERITE, ERASER.settings().fireproof()));
        add(GUARD_LAYER, armor(guard, ArmorItem.Type.CHESTPLATE, 37, GUARD_LAYER.settings().fireproof()));
        add(SIGHT, armor(sight, ArmorItem.Type.HELMET, 37, SIGHT.settings().fireproof()));
    }

    private static void add(Gear gear, Item item) {
        ITEMS.put(gear, Registry.register(Registries.ITEM, Identifier.of("hirechars", gear.name().toLowerCase(Locale.ROOT)), item));
    }

    private Item.Settings settings() {
        Item.Settings settings = new Item.Settings()
                .component(DataComponentTypes.CUSTOM_NAME, Text.literal("【" + RANKS[rank] + "】" + label)
                        .styled(s -> s.withColor(COLORS[rank]).withItalic(false)))
                // エンチャントの紫の光で絵が隠れないようにする
                .component(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, false);
        if (ability != null) {
            settings.component(DataComponentTypes.LORE, new LoreComponent(List.of(
                    Text.literal(ability).styled(s -> s.withColor(0x80E0FF).withItalic(false)))));
        }
        return settings;
    }

    private static Item sword(ToolMaterial material, Item.Settings settings) {
        return new SwordItem(material, settings.attributeModifiers(SwordItem.createAttributeModifiers(material, 3, -2.4f)));
    }

    private static Item axe(ToolMaterial material, float damage, float speed, Item.Settings settings) {
        return new AxeItem(material, settings.attributeModifiers(AxeItem.createAttributeModifiers(material, damage, speed)));
    }

    private static Item armor(RegistryEntry<ArmorMaterial> material, ArmorItem.Type type, int durability, Item.Settings settings) {
        return new ArmorItem(material, type, settings.maxDamage(type.getMaxDamage(durability)));
    }

    private static RegistryEntry<ArmorMaterial> material(String name, int helmet, int chest, int legs, int boots,
                                                         float toughness, float knockback, Item repair) {
        Map<ArmorItem.Type, Integer> defense = new EnumMap<>(ArmorItem.Type.class);
        defense.put(ArmorItem.Type.HELMET, helmet);
        defense.put(ArmorItem.Type.CHESTPLATE, chest);
        defense.put(ArmorItem.Type.LEGGINGS, legs);
        defense.put(ArmorItem.Type.BOOTS, boots);
        defense.put(ArmorItem.Type.BODY, chest);
        Identifier id = Identifier.of("hirechars", name);
        return Registry.registerReference(Registries.ARMOR_MATERIAL, id, new ArmorMaterial(defense, 15,
                SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND, () -> Ingredient.ofItems(repair),
                List.of(new ArmorMaterial.Layer(id)), toughness, knockback));
    }

    private static final String[] RANKS = {"N", "R", "SR", "SSR"};
    private static final int[] COLORS = {0xBBBBBB, 0x40A0FF, 0xFFD030, 0xFF60D0};

    static void register() {
        registerItems();
        // 期限が切れたガチャのアイテムを持ち物から消す
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTicks() % 20 != 0) return;
            long now = server.getOverworld().getTime();
            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
                for (int i = 0; i < player.getInventory().size(); i++) {
                    ItemStack held = player.getInventory().getStack(i);
                    long until = held.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT).copyNbt().getLong(UNTIL);
                    if (until > 0 && now >= until) {
                        player.sendMessage(Text.literal("ガチャのアイテムが消えた").withColor(0xAAAAAA), true);
                        player.getInventory().setStack(i, ItemStack.EMPTY);
                    }
                }
            }
        });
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
        for (Map.Entry<Gear, Item> entry : ITEMS.entrySet()) {
            if (stack.isOf(entry.getValue())) return entry.getKey();
        }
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
        // たまに低いレア度の色で降ってきて、途中で色が変わる
        int shown = rank > 0 && w.random.nextInt(100) < 30 ? rank - 1 : rank;
        Vec3d land = landing(p);
        // 隕石は演出の中で正面 6.4 の場所に落ちるので、そこをアイテムの出る場所に合わせる
        Shows.play(p, Chara.CHAISU, "0_3_v" + rank + shown, Shows.opt().target(land).anchorZ(6.4));
        Tasks.later(78, () -> {
            p.sendMessage(Text.literal("【" + RANKS[rank] + "】" + gear.label + " が出た!").withColor(COLORS[rank]), false);
            ItemStack give = stack.copy();
            // ガチャのアイテムは3分で消える
            long until = w.getServer().getOverworld().getTime() + LIFETIME;
            NbtComponent.set(DataComponentTypes.CUSTOM_DATA, give, nbt -> nbt.putLong(UNTIL, until));
            p.sendMessage(Text.literal("このアイテムは3分で消える").withColor(0xAAAAAA), false);
            BlockPos pos = BlockPos.ofFloored(land);
            // 溶岩の上や奈落に落ちるときは、直接わたす
            if (w.getFluidState(pos).isIn(FluidTags.LAVA) || w.getFluidState(pos.down()).isIn(FluidTags.LAVA) || land.y < w.getBottomY() + 1) {
                if (p.isDisconnected() || !p.giveItemStack(give)) p.dropItem(give, false);
                return;
            }
            ItemEntity item = new ItemEntity(w, land.x, land.y + 0.4, land.z, give, 0, 0.32, 0);
            item.setPickupDelay(20);
            item.setOwner(p.getUuid());
            item.setGlowing(true);
            item.setCustomName(Text.literal("【" + RANKS[rank] + "】" + gear.label).withColor(COLORS[rank]));
            item.setCustomNameVisible(true);
            w.spawnEntity(item);
            Tasks.later(LIFETIME, () -> {
                if (item.isAlive()) item.discard();
            });
        });
    }

    /** 隕石が落ちる場所: 目の前4ブロックの地面 (壁があれば手前) */
    private static Vec3d landing(ServerPlayerEntity p) {
        ServerWorld w = p.getServerWorld();
        Vec3d forward = Vec3d.fromPolar(0, p.getYaw());
        Vec3d eye = p.getEyePos();
        Vec3d ahead = eye.add(forward.multiply(4));
        BlockHitResult wall = w.raycast(new RaycastContext(eye, ahead, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, p));
        if (wall.getType() != HitResult.Type.MISS) ahead = wall.getPos().subtract(forward.multiply(0.5));
        BlockHitResult ground = w.raycast(new RaycastContext(ahead, ahead.add(0, -14, 0), RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.ANY, p));
        return ground.getType() == HitResult.Type.MISS ? new Vec3d(ahead.x, p.getY(), ahead.z) : ground.getPos();
    }

    private static void enchant(ServerWorld w, ItemStack stack, RegistryKey<Enchantment> key, int level) {
        w.getRegistryManager().get(RegistryKeys.ENCHANTMENT).getEntry(key).ifPresent(entry -> stack.addEnchantment(entry, level));
    }

    private ItemStack create(ServerWorld w) {
        ItemStack stack = new ItemStack(item());
        if (rank >= 1) {
            enchant(w, stack, Enchantments.UNBREAKING, rank);
            if (item() instanceof ArmorItem) enchant(w, stack, Enchantments.PROTECTION, rank);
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
