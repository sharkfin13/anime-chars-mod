package com.sharkfin.hirechars;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/** チョコのコピー&ペースト。コピーは60秒で消える */
public final class Clipboard {
    static final String TAG = "hirechars_copy";
    private static final int MAX = 5;
    private static final int LIFE = 20 * 60;
    private static final Map<UUID, List<NbtCompound>> COPIED = new HashMap<>();
    private static final Set<UUID> ALIVE = new HashSet<>();

    static boolean isEmpty(ServerPlayerEntity p) {
        return !COPIED.containsKey(p.getUuid());
    }

    static boolean isActive(Entity e) {
        return ALIVE.contains(e.getUuid());
    }

    static void clear() {
        COPIED.clear();
        ALIVE.clear();
    }

    static void openScreen(ServerPlayerEntity p) {
        ServerPlayNetworking.send(p, new Net.OpenCopy(0));
    }

    private static boolean copyable(Entity e) {
        return e instanceof MobEntity && e.isAlive() && !(e instanceof EnderDragonEntity) && !(e instanceof WitherEntity)
                && !(e instanceof MerchantEntity) && !e.getCommandTags().contains(TAG);
    }

    static void copy(ServerPlayerEntity p, List<Integer> ids) {
        List<NbtCompound> list = new ArrayList<>();
        ServerWorld w = p.getServerWorld();
        for (int id : ids.stream().distinct().limit(100).toList()) {
            Entity e = w.getEntityById(id);
            if (e == null || !copyable(e) || e.squaredDistanceTo(p) > 40 * 40 || list.size() >= MAX) continue;
            NbtCompound nbt = new NbtCompound();
            if (!e.saveSelfNbt(nbt)) continue;
            // 持ち物と戦利品は増やさない
            for (String key : new String[]{"UUID", "ArmorItems", "HandItems", "Items", "Inventory", "Passengers", "leash",
                    "SaddleItem", "Saddle", "ArmorItem", "body_armor_item", "DecorItem", "carriedBlockState"}) {
                nbt.remove(key);
            }
            nbt.putString("DeathLootTable", "minecraft:empty");
            list.add(nbt);
            Fx.burst(w, e.getPos().add(0, 1, 0), 0x50C8FF, 20, 0.4);
        }
        if (list.isEmpty()) {
            p.sendMessage(Text.literal("コピーできるモブがいない").withColor(0xFFAA00), true);
            return;
        }
        COPIED.put(p.getUuid(), list);
        p.sendMessage(Text.literal(list.size() + "体コピーした! Vで貼り付け(しゃがみ+Vでコピーし直し)").withColor(0xFF8AD8), false);
        Fx.sound(p, "ui.button.click", 1f, 1.8f);
    }

    /** 見ている場所に貼り付ける。失敗してもクールタイムに入る */
    static boolean paste(ServerPlayerEntity p) {
        ServerWorld w = p.getServerWorld();
        List<NbtCompound> list = COPIED.get(p.getUuid());
        HitResult hit = p.raycast(24, 1f, false);
        Vec3d base = hit.getPos().subtract(p.getRotationVector().multiply(0.8));
        double health = 0;
        List<Entity> made = new ArrayList<>();
        for (NbtCompound nbt : list) {
            Entity e = EntityType.loadEntityWithPassengers(nbt.copy(), w, loaded -> loaded);
            if (e == null) continue;
            if (e instanceof LivingEntity living) health += living.getMaxHealth();
            made.add(e);
        }
        // 強いモブほど失敗しやすい (体力合計の半分%、最大80%)
        int fail = (int) Math.min(80, health / 2);
        if (w.random.nextInt(100) < fail) {
            p.sendMessage(Text.literal("貼り付け失敗! データがこわれた (失敗率" + fail + "%)").withColor(0xFF5050), false);
            Fx.spawn(w, ParticleTypes.SMOKE, base.add(0, 1, 0), 60, 0.8, 0.03);
            Fx.sound(p, "block.note_block.bass", 1.5f, 0.6f);
            return true;
        }
        int i = 0;
        for (Entity e : made) {
            Vec3d at = base.add((i % 3) - (made.size() > 1 ? 1 : 0), 0, i / 3);
            e.refreshPositionAndAngles(at.x, at.y, at.z, p.getYaw(), 0);
            e.addCommandTag(TAG);
            ALIVE.add(e.getUuid());
            if (!w.spawnEntity(e)) continue;
            Fx.burst(w, at.add(0, 1, 0), 0xFF8AD8, 30, 0.4);
        Show.pcWindow(w, at.add(0, 1.2, 0), Vec3d.fromPolar(0, p.getYaw() + 90), 0.8, 1.1);
            guard(p, e.getUuid());
            i++;
        }
        p.sendMessage(Text.literal(i + "体を貼り付けた (失敗率" + fail + "%)").withColor(0xFF8AD8), false);
        Fx.sound(p, "block.amethyst_block.chime", 1.5f, 1.4f);
        return true;
    }

    private static Entity find(MinecraftServer server, UUID id) {
        for (ServerWorld w : server.getWorlds()) {
            Entity e = w.getEntity(id);
            if (e != null) return e;
        }
        return null;
    }

    /** コピーは使った人の味方。敵の魔物をねらう */
    private static void guard(ServerPlayerEntity p, UUID id) {
        MinecraftServer server = p.server;
        Tasks.run(age -> {
            if (age % 10 != 0) return true;
            Entity e = find(server, id);
            if (age >= LIFE) {
                if (e != null) {
                    Fx.spawn((ServerWorld) e.getWorld(), ParticleTypes.POOF, e.getPos().add(0, 1, 0), 20, 0.4, 0.05);
                    e.discard();
                }
                ALIVE.remove(id);
                return false;
            }
            if (e instanceof MobEntity mob) {
                LivingEntity now = mob.getTarget();
                if (now == null || now instanceof ServerPlayerEntity || now.getCommandTags().contains(TAG) || !now.isAlive()) {
                    Box box = mob.getBoundingBox().expand(16);
                    mob.setTarget(mob.getWorld().getEntitiesByClass(MobEntity.class, box,
                                    m -> m != mob && m.isAlive() && m instanceof net.minecraft.entity.mob.Monster && !m.getCommandTags().contains(TAG))
                            .stream()
                            .min(Comparator.comparingDouble(m -> m.squaredDistanceTo(mob)))
                            .orElse(null));
                }
            }
            return true;
        });
    }
}
