package com.sharkfin.hirechars;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.DyedColorComponent;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class Skills {
    public static final String DECOY_TAG = "hirechars_decoy";
    private static final Set<ArmorStandEntity> DECOYS = new HashSet<>();
    private static final int[] RAINBOW = {0xFF3030, 0xFF9020, 0xFFE020, 0x40E040, 0x30B0FF, 0x5050FF, 0xC050FF};

    /** 発動できたら true (クールタイムに入る) */
    public static boolean use(ServerPlayerEntity p, Chara c, int slot) {
        return switch (c) {
            case CHAISU -> chaisu(p, slot);
            case HAM -> ham(p, slot);
            case HAIME -> haime(p, slot);
            case GIN -> gin(p, slot);
            case HAISE -> haise(p, slot);
        };
    }

    // ───────── 共通 ─────────

    private static boolean isEnemy(ServerPlayerEntity p, LivingEntity e) {
        if (e == p || !e.isAlive() || e instanceof ArmorStandEntity || p.isTeammate(e)) return false;
        if (e instanceof TameableEntity pet && pet.getOwnerUuid() != null) return false;
        if (e instanceof PlayerEntity other) {
            return !other.isSpectator() && !other.isCreative() && p.server.isPvpEnabled() && p.shouldDamagePlayer(other);
        }
        return true;
    }

    private static List<LivingEntity> enemies(ServerPlayerEntity p, Vec3d center, double radius) {
        Box box = new Box(center, center).expand(radius);
        return p.getServerWorld().getEntitiesByClass(LivingEntity.class, box,
                e -> isEnemy(p, e) && e.getPos().add(0, e.getHeight() / 2, 0).distanceTo(center) <= radius + e.getWidth());
    }

    private static LivingEntity aimed(ServerPlayerEntity p, double range) {
        Vec3d eye = p.getEyePos();
        Vec3d dir = p.getRotationVector();
        return enemies(p, eye, range).stream()
                .filter(e -> {
                    Vec3d to = e.getBoundingBox().getCenter().subtract(eye);
                    double along = to.dotProduct(dir);
                    return along > 0 && to.subtract(dir.multiply(along)).length() < 1.5 + e.getWidth() / 2 && p.canSee(e);
                })
                .min(Comparator.comparingDouble(e -> e.squaredDistanceTo(p)))
                .orElse(null);
    }

    private static boolean noTarget(ServerPlayerEntity p) {
        p.sendMessage(Text.literal("ねらう相手がいない").withColor(0xFFAA00), true);
        return false;
    }

    private static void hit(ServerPlayerEntity p, LivingEntity e, float damage) {
        e.timeUntilRegen = 0;
        e.damage(p.getServerWorld().getDamageSources().playerAttack(p), damage);
    }

    private static void push(Entity e, Vec3d velocity) {
        e.setVelocity(velocity);
        e.velocityModified = true;
    }

    private static void knock(Vec3d from, LivingEntity e, double strength, double up) {
        Vec3d away = e.getPos().subtract(from).multiply(1, 0, 1).normalize().multiply(strength);
        push(e, new Vec3d(away.x, up, away.z));
    }

    private static void effect(LivingEntity e, RegistryEntry<StatusEffect> type, int ticks, int level) {
        e.addStatusEffect(new StatusEffectInstance(type, ticks, level));
    }

    private static boolean online(ServerPlayerEntity p, ServerWorld w) {
        return p.isAlive() && !p.isDisconnected() && p.getServerWorld() == w;
    }

    private static boolean free(ServerPlayerEntity p, Vec3d at) {
        return p.getServerWorld().isSpaceEmpty(p, p.getBoundingBox().offset(at.subtract(p.getPos())));
    }

    private static void blast(ServerPlayerEntity p, Vec3d at, double radius, float damage) {
        ServerWorld w = p.getServerWorld();
        Fx.spawn(w, ParticleTypes.EXPLOSION_EMITTER, at, 1, 0, 0);
        Fx.spawn(w, ParticleTypes.FIREWORK, at, 40, 0.3, 0.25);
        Fx.soundAt(w, at, "entity.generic.explode", 1f, 1.2f);
        for (LivingEntity e : enemies(p, at, radius)) {
            hit(p, e, damage);
            knock(at, e, 0.9, 0.55);
        }
    }

    // ───────── 茶椅子(課金デザイナー) ─────────

    private static boolean chaisu(ServerPlayerEntity p, int slot) {
        ServerWorld w = p.getServerWorld();
        switch (slot) {
            case 0 -> {
                Vec3d from = p.getEyePos().add(0, -0.3, 0);
                Vec3d dir = p.getRotationVector();
                Set<LivingEntity> done = new HashSet<>();
                for (double d = 1; d <= 12; d += 0.5) {
                    Vec3d at = from.add(dir.multiply(d));
                    Fx.spawn(w, Fx.dust(RAINBOW[(int) (d * 2) % RAINBOW.length], 2f), at, 8, 0.25, 0);
                    for (LivingEntity e : enemies(p, at, 1.3)) {
                        if (done.add(e)) {
                            hit(p, e, 9);
                            knock(p.getPos(), e, 0.6, 0.35);
                        }
                    }
                }
                Fx.sound(p, "entity.player.attack.sweep", 1f, 1.4f);
                Fx.sound(p, "block.amethyst_block.chime", 1.5f, 1.2f);
            }
            case 1 -> {
                Vec3d center = p.getPos().add(p.getRotationVector().multiply(1, 0, 1).normalize().multiply(6)).add(0, 1, 0);
                List<LivingEntity> selected = enemies(p, center, 5);
                if (selected.isEmpty()) return noTarget(p);
                for (LivingEntity e : selected) {
                    effect(e, StatusEffects.LEVITATION, 30, 1);
                    effect(e, StatusEffects.SLOWNESS, 80, 4);
                    effect(e, StatusEffects.GLOWING, 80, 0);
                }
                Tasks.run(age -> {
                    if (age % 5 == 0) {
                        for (LivingEntity e : selected) {
                            if (!e.isAlive()) continue;
                            Box b = e.getBoundingBox().expand(0.25);
                            for (double y : new double[]{b.minY, b.maxY}) {
                                for (double t = 0; t <= 1; t += 0.25) {
                                    for (Vec3d v : new Vec3d[]{
                                            new Vec3d(b.minX + (b.maxX - b.minX) * t, y, b.minZ), new Vec3d(b.minX + (b.maxX - b.minX) * t, y, b.maxZ),
                                            new Vec3d(b.minX, y, b.minZ + (b.maxZ - b.minZ) * t), new Vec3d(b.maxX, y, b.minZ + (b.maxZ - b.minZ) * t)}) {
                                        Fx.spawn(w, Fx.dust(0x50C8FF, 0.6f), v, 1, 0, 0);
                                    }
                                }
                            }
                        }
                    }
                    // 選択解除のときに叩き落とす
                    if (age == 45) {
                        for (LivingEntity e : selected) {
                            if (!e.isAlive()) continue;
                            hit(p, e, 7);
                            push(e, new Vec3d(0, -1.2, 0));
                        }
                        Fx.sound(p, "block.anvil.land", 0.6f, 1.5f);
                    }
                    return age < 45;
                });
                Fx.sound(p, "ui.button.click", 1f, 1.5f);
            }
            case 2 -> {
                int pick = w.random.nextInt(4);
                switch (pick) {
                    case 0 -> effect(p, StatusEffects.STRENGTH, 300, 1);
                    case 1 -> effect(p, StatusEffects.SPEED, 300, 1);
                    case 2 -> effect(p, StatusEffects.REGENERATION, 200, 1);
                    default -> effect(p, StatusEffects.RESISTANCE, 300, 1);
                }
                int color = new int[]{0xFF3030, 0xFFE020, 0x40E040, 0x30B0FF}[pick];
                String name = new String[]{"赤:攻撃力アップ", "黄:スピードアップ", "緑:回復", "青:防御アップ"}[pick];
                p.sendMessage(Text.literal(name).withColor(color), false);
                Fx.burst(w, p.getPos().add(0, 1, 0), color, 70, 0.6);
                Fx.sound(p, "block.note_block.chime", 1.5f, 1f + pick * 0.2f);
            }
            default -> {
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
                String[] names = {"N", "R", "SR", "SSR"};
                int[] meteors = {6, 10, 16, 28};
                float[] damage = {5, 7, 10, 14};
                int[] colors = {0xBBBBBB, 0x40A0FF, 0xFFD030, 0xFF60D0};
                p.sendMessage(Text.literal((paid ? "課金した! " : "無料ガチャ… ") + "【" + names[rank] + "】").withColor(colors[rank]), false);
                Fx.sound(p, rank >= 2 ? "ui.toast.challenge_complete" : "block.note_block.bell", 1f, 1f);
                Vec3d center = p.getPos();
                Tasks.run(age -> {
                    if (age >= 20 && age % 3 == 0) {
                        int n = (age - 20) / 3;
                        if (n >= meteors[rank] || !online(p, w)) return false;
                        List<LivingEntity> near = enemies(p, center, 14);
                        Vec3d at = near.isEmpty()
                                ? center.add(w.random.nextInt(17) - 8, 0, w.random.nextInt(17) - 8)
                                : near.get(n % near.size()).getPos();
                        Fx.line(w, Fx.dust(RAINBOW[n % RAINBOW.length], 2.5f), at.add(3, 9, 3), at);
                        blast(p, at, 2.5, damage[rank]);
                    }
                    return true;
                });
            }
        }
        return true;
    }

    // ───────── ハム(段ボールの力持ち) ─────────

    private static boolean ham(ServerPlayerEntity p, int slot) {
        ServerWorld w = p.getServerWorld();
        switch (slot) {
            case 0 -> {
                Vec3d dir = p.getRotationVector().multiply(1, 0, 1).normalize();
                Set<LivingEntity> done = new HashSet<>();
                Fx.sound(p, "entity.ravager.roar", 0.7f, 1.3f);
                Tasks.run(age -> {
                    if (!online(p, w)) return false;
                    push(p, new Vec3d(dir.x * 1.3, p.isOnGround() ? 0.05 : -0.1, dir.z * 1.3));
                    Fx.spawn(w, ParticleTypes.CLOUD, p.getPos(), 6, 0.3, 0.02);
                    Fx.burst(w, p.getPos().add(0, 1, 0), 0xFF3020, 10, 0.4);
                    for (LivingEntity e : enemies(p, p.getPos().add(dir).add(0, 1, 0), 2)) {
                        if (done.add(e)) {
                            hit(p, e, 12);
                            knock(p.getPos(), e, 1.6, 0.7);
                            Fx.sound(p, "entity.player.attack.knockback", 1f, 0.7f);
                        }
                    }
                    return age < 9;
                });
            }
            case 1 -> {
                effect(p, StatusEffects.RESISTANCE, 100, 3);
                Fx.sound(p, "item.armor.equip_leather", 1.5f, 0.8f);
                Tasks.run(age -> {
                    if (!online(p, w)) return false;
                    if (age < 100) {
                        if (age % 4 == 0) {
                            for (double y = 0.2; y <= 2.2; y += 1) Fx.ring(w, Fx.dust(0xB08850, 1.3f), p.getPos().add(0, y, 0), 0.8);
                        }
                        return true;
                    }
                    Fx.spawn(w, Fx.dust(0xB08850, 2f), p.getPos().add(0, 1.5, 0), 80, 1.2, 0.3);
                    Fx.sound(p, "item.shield.break", 1.5f, 0.7f);
                    blast(p, p.getPos(), 4.5, 9);
                    return false;
                });
            }
            case 2 -> {
                List<RegistryEntry<StatusEffect>> bad = new ArrayList<>();
                for (StatusEffectInstance s : p.getStatusEffects()) {
                    if (s.getEffectType().value().getCategory() == StatusEffectCategory.HARMFUL) bad.add(s.getEffectType());
                }
                bad.forEach(p::removeStatusEffect);
                p.extinguish();
                Fx.sound(p, "entity.villager.no", 1.2f, 0.9f);
                Tasks.run(age -> {
                    if (!online(p, w)) return false;
                    List<RegistryEntry<StatusEffect>> again = new ArrayList<>();
                    for (StatusEffectInstance s : p.getStatusEffects()) {
                        if (s.getEffectType().value().getCategory() == StatusEffectCategory.HARMFUL) again.add(s.getEffectType());
                    }
                    again.forEach(p::removeStatusEffect);
                    if (age % 5 == 0) Fx.spawn(w, ParticleTypes.ANGRY_VILLAGER, p.getPos().add(0, 2, 0), 1, 0.3, 0);
                    return age < 160;
                });
            }
            default -> {
                effect(p, StatusEffects.STRENGTH, 300, 2);
                effect(p, StatusEffects.SPEED, 300, 1);
                effect(p, StatusEffects.JUMP_BOOST, 300, 1);
                Fx.sound(p, "entity.ender_dragon.growl", 0.8f, 1.5f);
                blast(p, p.getPos(), 5, 8);
                Tasks.run(age -> {
                    if (!online(p, w)) return false;
                    Fx.spawn(w, Fx.dust(0xFF2818, 1.8f), p.getPos().add(0, 1, 0), 8, 0.45, 0.1);
                    Fx.spawn(w, ParticleTypes.FLAME, p.getPos().add(0, 0.5, 0), 3, 0.4, 0.03);
                    // 殴った相手のまわりに衝撃波
                    LivingEntity last = p.getAttacking();
                    if (last != null && p.age - p.getLastAttackTime() <= 1) {
                        Fx.ring(w, ParticleTypes.CRIT, last.getPos().add(0, 0.5, 0), 3);
                        Fx.soundAt(w, last.getPos(), "entity.iron_golem.attack", 1f, 0.8f);
                        for (LivingEntity e : enemies(p, last.getPos(), 3)) {
                            if (e != last) {
                                hit(p, e, 8);
                                knock(last.getPos(), e, 0.8, 0.5);
                            }
                        }
                    }
                    return age < 300;
                });
            }
        }
        return true;
    }

    // ───────── ハイメ(おふざけ発明家) ─────────

    private static boolean haime(ServerPlayerEntity p, int slot) {
        ServerWorld w = p.getServerWorld();
        switch (slot) {
            case 0 -> {
                Vec3d[] state = {p.getEyePos(), p.getRotationVector().multiply(1.1).add(0, 0.2, 0)};
                Fx.sound(p, "entity.snowball.throw", 1f, 0.6f);
                Tasks.run(age -> {
                    Vec3d next = state[0].add(state[1]);
                    state[1] = state[1].add(0, -0.06, 0);
                    boolean wall = !w.getBlockState(BlockPos.ofFloored(next)).getCollisionShape(w, BlockPos.ofFloored(next)).isEmpty();
                    boolean touch = !enemies(p, next, 1).isEmpty();
                    if (wall || touch || age > 60) {
                        blast(p, wall ? state[0] : next, 4, 11);
                        return false;
                    }
                    state[0] = next;
                    Fx.spawn(w, ParticleTypes.SMOKE, next, 3, 0.05, 0.01);
                    Fx.spawn(w, ParticleTypes.FLAME, next, 1, 0.05, 0.01);
                    return true;
                });
            }
            case 1 -> {
                blast(p, p.getPos(), 3.5, 6);
                Vec3d dir = p.getRotationVector();
                push(p, new Vec3d(dir.x * 1.2, 1.3, dir.z * 1.2));
                Tasks.later(12, () -> effect(p, StatusEffects.SLOW_FALLING, 100, 0));
            }
            case 2 -> {
                List<LivingEntity> near = enemies(p, p.getPos(), 10);
                if (near.isEmpty()) return noTarget(p);
                int pick = w.random.nextInt(3);
                String name = new String[]{"発明品「ふわふわ風船マシン」!", "発明品「ビリビリ電撃ボルト」!", "発明品「ベタベタねばねば液」!"}[pick];
                p.sendMessage(Text.literal(name).withColor(0xFFA030), false);
                for (LivingEntity e : near) {
                    Vec3d at = e.getPos().add(0, e.getHeight() / 2, 0);
                    if (pick == 0) {
                        effect(e, StatusEffects.LEVITATION, 70, 2);
                        Fx.spawn(w, ParticleTypes.HAPPY_VILLAGER, at, 30, 0.6, 0);
                    } else if (pick == 1) {
                        Fx.line(w, ParticleTypes.ELECTRIC_SPARK, p.getPos().add(0, 1.2, 0), at);
                        hit(p, e, 10);
                        effect(e, StatusEffects.SLOWNESS, 60, 3);
                    } else {
                        effect(e, StatusEffects.SLOWNESS, 140, 5);
                        effect(e, StatusEffects.WEAKNESS, 140, 1);
                        Fx.spawn(w, ParticleTypes.ITEM_SLIME, at, 40, 0.5, 0.05);
                    }
                }
                Fx.sound(p, "block.piston.extend", 1f, 1.6f);
                Fx.sound(p, "entity.chicken.egg", 1.5f, 0.7f);
            }
            default -> {
                Fx.sound(p, "entity.tnt.primed", 1.5f, 0.8f);
                Tasks.run(age -> {
                    if (!online(p, w)) return false;
                    if (age < 40) {
                        Fx.ring(w, ParticleTypes.FLAME, p.getPos().add(0, 0.1, 0), 9 - age * 0.2);
                        if (age % 8 == 0) Fx.sound(p, "block.note_block.pling", 1f, 0.8f + age * 0.02f);
                        return true;
                    }
                    Vec3d center = p.getPos();
                    for (int i = 0; i < 8; i++) {
                        double a = Math.PI * 2 * i / 8;
                        Fx.spawn(w, ParticleTypes.EXPLOSION_EMITTER, center.add(Math.cos(a) * 5, 1, Math.sin(a) * 5), 1, 0, 0);
                    }
                    blast(p, center, 9, 22);
                    push(p, new Vec3d(0, 1.8, 0));
                    effect(p, StatusEffects.SLOW_FALLING, 160, 0);
                    p.sendMessage(Text.literal("…失敗は成功のもと!").withColor(0xFFA030), false);
                    return false;
                });
            }
        }
        return true;
    }

    // ───────── ギン(残像のトリックスター) ─────────

    static boolean isActiveDecoy(Entity e) {
        return DECOYS.contains(e);
    }

    static void removeAllDecoys() {
        DECOYS.forEach(Entity::discard);
        DECOYS.clear();
    }

    private static void decoy(ServerPlayerEntity p, Vec3d at, int ticks) {
        ServerWorld w = p.getServerWorld();
        ArmorStandEntity stand = new ArmorStandEntity(w, at.x, at.y, at.z);
        stand.setYaw(p.getYaw());
        stand.setNoGravity(true);
        stand.setInvulnerable(true);
        stand.addCommandTag(DECOY_TAG);
        ItemStack head = new ItemStack(Items.PLAYER_HEAD);
        head.set(DataComponentTypes.PROFILE, new ProfileComponent(p.getGameProfile()));
        stand.equipStack(EquipmentSlot.HEAD, head);
        ItemStack coat = new ItemStack(Items.LEATHER_CHESTPLATE);
        coat.set(DataComponentTypes.DYED_COLOR, new DyedColorComponent(0x60C0E0, true));
        stand.equipStack(EquipmentSlot.CHEST, coat);
        DECOYS.add(stand);
        w.spawnEntity(stand);
        Tasks.run(age -> {
            if (!stand.isRemoved() && age < ticks) {
                Fx.burst(w, stand.getPos().add(0, 1, 0), 0x60D8FF, 2, 0.3);
                if (age % 10 == 0 && online(p, w)) {
                    for (LivingEntity e : enemies(p, stand.getPos(), 12)) {
                        if (e instanceof MobEntity mob) mob.setTarget(stand);
                    }
                }
                return true;
            }
            for (MobEntity mob : w.getEntitiesByClass(MobEntity.class, stand.getBoundingBox().expand(24), m -> m.getTarget() == stand)) {
                mob.setTarget(null);
            }
            Fx.spawn(w, ParticleTypes.POOF, stand.getPos().add(0, 1, 0), 15, 0.3, 0.05);
            DECOYS.remove(stand);
            stand.discard();
            return false;
        });
    }

    private static boolean gin(ServerPlayerEntity p, int slot) {
        ServerWorld w = p.getServerWorld();
        switch (slot) {
            case 0 -> {
                Vec3d start = p.getPos();
                LivingEntity target = aimed(p, 16);
                Vec3d dest = null;
                float yaw = p.getYaw();
                if (target != null) {
                    Vec3d behind = target.getPos().subtract(Vec3d.fromPolar(0, target.getYaw()).multiply(1.5));
                    if (free(p, behind)) {
                        dest = behind;
                        yaw = target.getYaw();
                    }
                }
                if (dest == null) {
                    Vec3d dir = p.getRotationVector().multiply(1, 0, 1).normalize();
                    for (double d = 8; d >= 2; d -= 1) {
                        if (free(p, start.add(dir.multiply(d)))) {
                            dest = start.add(dir.multiply(d));
                            break;
                        }
                    }
                }
                if (dest == null) return false;
                decoy(p, start, 60);
                Fx.line(w, Fx.dust(0x60D8FF, 1.2f), start.add(0, 1, 0), dest.add(0, 1, 0));
                p.teleport(w, dest.x, dest.y, dest.z, yaw, p.getPitch());
                Fx.sound(p, "entity.enderman.teleport", 0.8f, 1.6f);
            }
            case 1 -> {
                for (int i = 0; i < 4; i++) {
                    double a = Math.toRadians(p.getYaw() + i * 90);
                    Vec3d at = p.getPos().add(Math.cos(a) * 2.5, 0, Math.sin(a) * 2.5);
                    decoy(p, at, 160);
                }
                effect(p, StatusEffects.INVISIBILITY, 100, 0);
                effect(p, StatusEffects.SPEED, 100, 1);
                Fx.sound(p, "entity.illusioner.mirror_move", 1f, 1.2f);
            }
            case 2 -> {
                LivingEntity first = aimed(p, 20);
                if (first == null) return noTarget(p);
                Set<LivingEntity> infected = new HashSet<>();
                infected.add(first);
                Fx.line(w, Fx.dust(0x60D8FF, 1f), p.getEyePos(), first.getBoundingBox().getCenter());
                Fx.sound(p, "block.glass.break", 1f, 1.5f);
                Tasks.run(age -> {
                    if (!online(p, w)) return false;
                    for (LivingEntity e : new ArrayList<>(infected)) {
                        if (!e.isAlive()) continue;
                        Fx.spawn(w, ParticleTypes.SNOWFLAKE, e.getBoundingBox().getCenter(), 2, 0.35, 0.02);
                        if (age % 20 == 0) {
                            hit(p, e, 3);
                            effect(e, StatusEffects.SLOWNESS, 25, 1);
                            for (LivingEntity other : enemies(p, e.getPos(), 3)) {
                                if (infected.size() < 8 && infected.add(other)) {
                                    Fx.line(w, Fx.dust(0x60D8FF, 1f), e.getBoundingBox().getCenter(), other.getBoundingBox().getCenter());
                                }
                            }
                        }
                    }
                    return age < 120;
                });
            }
            default -> {
                List<LivingEntity> targets = enemies(p, p.getPos(), 16);
                if (targets.isEmpty()) return noTarget(p);
                Vec3d home = p.getPos();
                float yaw = p.getYaw();
                float pitch = p.getPitch();
                effect(p, StatusEffects.RESISTANCE, 100, 4);
                Tasks.run(age -> {
                    if (!online(p, w)) return false;
                    if (age % 3 != 0) return true;
                    int n = age / 3;
                    if (n >= 16) {
                        p.teleport(w, home.x, home.y, home.z, yaw, pitch);
                        blast(p, home, 4, 6);
                        return false;
                    }
                    List<LivingEntity> alive = targets.stream().filter(LivingEntity::isAlive).toList();
                    if (alive.isEmpty()) {
                        p.teleport(w, home.x, home.y, home.z, yaw, pitch);
                        return false;
                    }
                    LivingEntity e = alive.get(n % alive.size());
                    Vec3d from = p.getPos();
                    Vec3d beside = e.getPos().add(Math.cos(n * 2.4) * 1.4, 0, Math.sin(n * 2.4) * 1.4);
                    if (!free(p, beside)) beside = e.getPos();
                    Fx.line(w, Fx.dust(0x60D8FF, 1.5f), from.add(0, 1, 0), beside.add(0, 1, 0));
                    p.teleport(w, beside.x, beside.y, beside.z, yaw, pitch);
                    Fx.spawn(w, ParticleTypes.SWEEP_ATTACK, e.getBoundingBox().getCenter(), 1, 0, 0);
                    hit(p, e, 7);
                    Fx.sound(p, "entity.player.attack.sweep", 1f, 1.6f);
                    return true;
                });
            }
        }
        return true;
    }

    // ───────── はいせ(読書ゲーマー) ─────────

    private static boolean haise(ServerPlayerEntity p, int slot) {
        ServerWorld w = p.getServerWorld();
        switch (slot) {
            case 0 -> {
                LivingEntity target = aimed(p, 30);
                Vec3d look = p.getRotationVector();
                Vec3d side = look.crossProduct(new Vec3d(0, 1, 0)).normalize();
                for (int i = -1; i <= 1; i++) {
                    Vec3d[] state = {p.getEyePos().add(side.multiply(i * 0.8)), look.multiply(0.9).add(side.multiply(i * 0.3))};
                    Tasks.run(age -> {
                        if (target != null && target.isAlive() && age > 3) {
                            Vec3d want = target.getBoundingBox().getCenter().subtract(state[0]).normalize().multiply(1.1);
                            state[1] = state[1].lerp(want, 0.35);
                        }
                        Vec3d next = state[0].add(state[1]);
                        BlockPos pos = BlockPos.ofFloored(next);
                        Fx.line(w, Fx.dust(0xC070FF, 1f), state[0], next);
                        Fx.spawn(w, ParticleTypes.ENCHANT, next, 4, 0.2, 0.5);
                        state[0] = next;
                        List<LivingEntity> touched = enemies(p, next, 0.9);
                        if (!touched.isEmpty()) {
                            hit(p, touched.get(0), 5);
                            Fx.spawn(w, ParticleTypes.WITCH, next, 15, 0.3, 0);
                            return false;
                        }
                        return age < 40 && w.getBlockState(pos).getCollisionShape(w, pos).isEmpty();
                    });
                }
                Fx.sound(p, "entity.evoker.cast_spell", 0.8f, 1.5f);
            }
            case 1 -> {
                p.heal(8);
                effect(p, StatusEffects.ABSORPTION, 300, 1);
                for (LivingEntity e : enemies(p, p.getPos(), 24)) effect(e, StatusEffects.GLOWING, 160, 0);
                Fx.spawn(w, ParticleTypes.ENCHANT, p.getPos().add(0, 2, 0), 150, 1, 1);
                Fx.sound(p, "item.book.page_turn", 2f, 1f);
                Fx.sound(p, "entity.player.levelup", 0.8f, 1.4f);
            }
            case 2 -> {
                if (!(aimed(p, 24) instanceof MobEntity mob)) return noTarget(p);
                effect(mob, StatusEffects.GLOWING, 240, 0);
                effect(mob, StatusEffects.STRENGTH, 240, 1);
                effect(mob, StatusEffects.RESISTANCE, 240, 1);
                Fx.line(w, Fx.dust(0xC070FF, 1f), p.getEyePos(), mob.getBoundingBox().getCenter());
                Fx.sound(p, "block.beacon.power_select", 1f, 1.8f);
                Tasks.run(age -> {
                    if (!mob.isAlive()) return false;
                    if (age >= 240 || !online(p, w)) {
                        mob.setTarget(null);
                        mob.removeStatusEffect(StatusEffects.STRENGTH);
                        mob.removeStatusEffect(StatusEffects.RESISTANCE);
                        return false;
                    }
                    Fx.spawn(w, ParticleTypes.WITCH, mob.getPos().add(0, mob.getHeight() + 0.3, 0), 1, 0.2, 0);
                    LivingEntity now = mob.getTarget();
                    if (now == null || !now.isAlive() || now == p) {
                        mob.setTarget(enemies(p, mob.getPos(), 16).stream()
                                .filter(e -> e != mob && !(e instanceof PlayerEntity))
                                .min(Comparator.comparingDouble(e -> e.squaredDistanceTo(mob)))
                                .orElse(null));
                    }
                    return true;
                });
            }
            default -> {
                List<LivingEntity> targets = enemies(p, p.getPos(), 18);
                if (targets.isEmpty()) return noTarget(p);
                effect(p, StatusEffects.SPEED, 120, 1);
                effect(p, StatusEffects.STRENGTH, 120, 1);
                Fx.sound(p, "block.bell.resonate", 1.5f, 0.7f);
                for (LivingEntity e : targets) {
                    effect(e, StatusEffects.GLOWING, 100, 0);
                    effect(e, StatusEffects.WEAKNESS, 100, 4);
                    effect(e, StatusEffects.SLOWNESS, 100, 6);
                }
                Tasks.run(age -> {
                    boolean on = age < 100 && online(p, w);
                    for (LivingEntity e : targets) {
                        if (!e.isAlive()) continue;
                        if (on) {
                            push(e, Vec3d.ZERO);
                            if (e instanceof MobEntity mob) {
                                mob.getNavigation().stop();
                                mob.setTarget(null);
                            }
                            if (age % 4 == 0) Fx.ring(w, Fx.dust(0xC070FF, 1f), e.getPos().add(0, e.getHeight() / 2, 0), e.getWidth());
                        }
                    }
                    if (!on) Fx.sound(p, "block.note_block.pling", 1.5f, 1.8f);
                    return on;
                });
            }
        }
        return true;
    }
}
