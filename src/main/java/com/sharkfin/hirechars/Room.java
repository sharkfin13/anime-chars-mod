package com.sharkfin.hirechars;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.network.packet.s2c.play.PositionFlag;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

/** チョコのスキル専用部屋 */
public final class Room {
    public static final RegistryKey<World> KEY = RegistryKey.of(RegistryKeys.WORLD, Identifier.of("hirechars", "room"));
    private static final String FROM = "hirechars_from;";
    private static final String UNTIL = "hirechars_until;";
    private static final String BY = "hirechars_by;";
    private static final int HALF = 12;
    private static final int FLOOR = 64;
    private static final int CEILING = 73;
    private static final double RANGE = 40;
    /** 連れてこられたプレイヤーは3分で自動的に戻る */
    private static final long DRAGGED_TICKS = 20 * 180;

    /** 1体なら必ず成功、1体増えるごとに失敗率+10% (最大90%) */
    public static int failPercent(int count) {
        return Math.min(90, Math.max(0, count - 1) * 10);
    }

    private static boolean movable(Entity e) {
        if (!(e instanceof LivingEntity living) || !living.isAlive()) return false;
        if (e instanceof ArmorStandEntity || e instanceof EnderDragonEntity || e instanceof WitherEntity) return false;
        return !e.isSpectator();
    }

    /** 選択を実行する。対象がいなければ false */
    /** 囲んだ相手の真ん中 (演出を寄せる先)。いなければ null */
    static net.minecraft.util.math.Vec3d center(ServerPlayerEntity caster, List<Integer> ids) {
        net.minecraft.util.math.Vec3d sum = net.minecraft.util.math.Vec3d.ZERO;
        int n = 0;
        for (int id : ids.stream().distinct().limit(100).toList()) {
            Entity e = id == caster.getId() ? null : caster.getServerWorld().getEntityById(id);
            if (e != null && e.squaredDistanceTo(caster) <= RANGE * RANGE) {
                sum = sum.add(e.getPos());
                n++;
            }
        }
        return n == 0 ? null : sum.multiply(1.0 / n);
    }

    static boolean select(ServerPlayerEntity caster, List<Integer> ids) {
        ServerWorld here = caster.getServerWorld();
        List<LivingEntity> targets = new ArrayList<>();
        for (int id : ids.stream().distinct().limit(100).toList()) {
            Entity e = id == caster.getId() ? caster : here.getEntityById(id);
            if (e != null && movable(e) && e.squaredDistanceTo(caster) <= RANGE * RANGE) targets.add((LivingEntity) e);
        }
        if (targets.isEmpty()) {
            caster.sendMessage(Text.literal("範囲内に誰もいない").withColor(0xFFAA00), true);
            return false;
        }
        int percent = failPercent(targets.size());
        if (here.random.nextInt(100) < percent) {
            caster.sendMessage(Text.literal("切り取り失敗! (" + targets.size() + "体・失敗率" + percent + "%)").withColor(0xFF5050), false);
            Fx.sound(caster, "block.note_block.bass", 1.5f, 0.6f);
            for (LivingEntity e : targets) {
                Fx.spawn(here, ParticleTypes.SMOKE, e.getPos().add(0, 1, 0), 20, 0.4, 0.02);
            }
            return true;
        }
        caster.sendMessage(Text.literal(targets.size() + "体を移動 (失敗率" + percent + "%)").withColor(0xFF8AD8), false);
        boolean leaving = here.getRegistryKey() == KEY;
        // 自分は最後に移動する(先に移動すると他の対象の処理がずれるため)
        targets.sort((a, b) -> Boolean.compare(a == caster, b == caster));
        for (LivingEntity e : targets) {
            Fx.burst(here, e.getPos().add(0, 1, 0), 0x50C8FF, 40, 0.5);
            Show.selection(here, e.getPos().add(0, 1, 0), Vec3d.fromPolar(0, caster.getYaw() + 90), 0.7, 1.1, 0);
            Fx.soundAt(here, e.getPos(), "entity.enderman.teleport", 0.8f, 1.4f);
            e.stopRiding();
            if (leaving) sendBack(e);
            else bring(e, caster);
        }
        return true;
    }

    private static void bring(LivingEntity e, ServerPlayerEntity caster) {
        MinecraftServer server = caster.server;
        boolean self = e == caster;
        ServerWorld room = server.getWorld(KEY);
        if (room == null) return;
        build(room);
        for (int cx = -1; cx <= 0; cx++) {
            for (int cz = -1; cz <= 0; cz++) room.setChunkForced(cx, cz, true);
        }
        clearTags(e);
        e.addCommandTag(FROM + e.getWorld().getRegistryKey().getValue() + ";" + e.getX() + ";" + e.getY() + ";" + e.getZ());
        // 誰が切り取ったかを覚えておく (あとで貼り付ける)
        if (!self) e.addCommandTag(BY + caster.getUuid());
        if (e instanceof ServerPlayerEntity && !self) {
            e.addCommandTag(UNTIL + (server.getOverworld().getTime() + DRAGGED_TICKS));
            ((ServerPlayerEntity) e).sendMessage(Text.literal("チョコの部屋に連れてこられた! 3分で元の場所に戻る").withColor(0xFF8AD8), false);
        }
        if (e instanceof MobEntity mob) {
            mob.setPersistent();
            mob.setTarget(null);
        }
        double x = self ? 0.5 : room.random.nextInt(15) - 7 + 0.5;
        double z = self ? 0.5 : room.random.nextInt(15) - 7 + 0.5;
        move(e, room, new Vec3d(x, FLOOR + 1, z));
    }

    /** 切り取っておいた相手を自分の前に出す。いなければ false */
    static boolean release(ServerPlayerEntity caster) {
        ServerWorld here = caster.getServerWorld();
        ServerWorld room = caster.server.getWorld(KEY);
        if (room == null || here == room) return false;
        String mine = BY + caster.getUuid();
        List<LivingEntity> held = new ArrayList<>();
        for (Entity e : room.iterateEntities()) {
            if (e instanceof LivingEntity living && living.isAlive() && e.getCommandTags().contains(mine)) held.add(living);
        }
        if (held.isEmpty()) return false;
        Vec3d forward = Vec3d.fromPolar(0, caster.getYaw());
        Vec3d side = new Vec3d(-forward.z, 0, forward.x);
        int i = 0;
        for (LivingEntity e : held) {
            Vec3d at = caster.getPos().add(forward.multiply(3 + (i / 5) * 1.5)).add(side.multiply((i % 5 - Math.min(4, held.size() - 1) / 2.0) * 1.2));
            // 壁の中に出ないようにする
            if (!here.isSpaceEmpty(e, e.getBoundingBox().offset(at.subtract(e.getPos())))) at = caster.getPos();
            clearTags(e);
            move(e, here, at);
            Fx.burst(here, at.add(0, 1, 0), 0xFF8AD8, 40, 0.5);
            i++;
        }
        Fx.sound(caster, "entity.enderman.teleport", 1f, 1f);
        caster.sendMessage(Text.literal(held.size() + "体を貼り付けた").withColor(0xFF8AD8), false);
        return true;
    }

    private static void sendBack(LivingEntity e) {
        MinecraftServer server = e.getServer();
        if (server == null) return;
        ServerWorld world = server.getOverworld();
        Vec3d pos = Vec3d.ofBottomCenter(world.getSpawnPos());
        for (String tag : e.getCommandTags()) {
            if (!tag.startsWith(FROM)) continue;
            String[] s = tag.split(";");
            ServerWorld from = server.getWorld(RegistryKey.of(RegistryKeys.WORLD, Identifier.of(s[1])));
            if (from != null) {
                world = from;
                pos = new Vec3d(Double.parseDouble(s[2]), Double.parseDouble(s[3]), Double.parseDouble(s[4]));
            }
        }
        clearTags(e);
        move(e, world, pos);
    }

    private static void clearTags(Entity e) {
        for (String tag : List.copyOf(e.getCommandTags())) {
            if (tag.startsWith(FROM) || tag.startsWith(UNTIL) || tag.startsWith(BY)) e.removeCommandTag(tag);
        }
    }

    private static void move(Entity e, ServerWorld world, Vec3d pos) {
        e.fallDistance = 0;
        e.teleport(world, pos.x, pos.y, pos.z, EnumSet.noneOf(PositionFlag.class), e.getYaw(), e.getPitch());
    }

    static void tick(ServerPlayerEntity p) {
        if (p.getWorld().getRegistryKey() != KEY) return;
        if (p.getY() < FLOOR - 8) {
            move(p, p.getServerWorld(), new Vec3d(0.5, FLOOR + 1, 0.5));
        }
        for (String tag : p.getCommandTags()) {
            if (tag.startsWith(UNTIL) && p.server.getOverworld().getTime() >= Long.parseLong(tag.substring(UNTIL.length()))) {
                sendBack(p);
                return;
            }
        }
    }

    private static void set(ServerWorld w, int x, int y, int z, Block block) {
        BlockState state = block.getDefaultState();
        BlockPos pos = new BlockPos(x, y, z);
        if (!w.getBlockState(pos).isOf(block)) w.setBlockState(pos, state);
    }

    /** 方眼紙みたいなデザイン室。外側はバリアで囲む */
    private static void build(ServerWorld w) {
        Block[] palette = {Blocks.RED_CONCRETE, Blocks.YELLOW_CONCRETE, Blocks.LIME_CONCRETE, Blocks.LIGHT_BLUE_CONCRETE};
        int edge = HALF + 1;
        for (int x = -edge - 1; x <= edge + 1; x++) {
            for (int z = -edge - 1; z <= edge + 1; z++) {
                for (int y = FLOOR - 1; y <= CEILING + 1; y++) {
                    int far = Math.max(Math.abs(x), Math.abs(z));
                    if (far == edge + 1 || y == FLOOR - 1 || y == CEILING + 1) {
                        set(w, x, y, z, Blocks.BARRIER);
                    } else if (y == FLOOR || y == CEILING) {
                        boolean grid = Math.floorMod(x, 4) == 0 || Math.floorMod(z, 4) == 0;
                        boolean lamp = Math.floorMod(x, 4) == 2 && Math.floorMod(z, 4) == 2;
                        set(w, x, y, z, lamp ? Blocks.SEA_LANTERN : grid ? Blocks.SMOOTH_QUARTZ : Blocks.SMOOTH_SANDSTONE);
                    } else if (far == edge) {
                        boolean square = y >= FLOOR + 3 && y <= FLOOR + 4;
                        int along = Math.abs(x) == edge ? z : x;
                        int index = Math.floorDiv(along + 7, 4);
                        boolean colored = square && index >= 0 && index < 4 && Math.floorMod(along + 7, 4) < 2;
                        set(w, x, y, z, colored ? palette[index] : Blocks.SMOOTH_SANDSTONE);
                    }
                }
            }
        }
    }
}
