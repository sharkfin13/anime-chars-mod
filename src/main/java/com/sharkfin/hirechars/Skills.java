package com.sharkfin.hirechars;

import net.minecraft.entity.damage.DamageTypes;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.EntityElytraEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.block.BlockState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import net.minecraft.registry.tag.EntityTypeTags;
import net.minecraft.particle.BlockStateParticleEffect;
import net.minecraft.network.packet.s2c.play.TitleS2CPacket;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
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
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public final class Skills {
    public static final String DECOY_TAG = "hirechars_decoy";
    private static final Set<ArmorStandEntity> DECOYS = new HashSet<>();
    /** 完全攻略の対象 (使った人ごと) */
    private static final Map<UUID, Set<LivingEntity>> MARKS = new HashMap<>();
    private static final int WALKTHROUGH_TICKS = 20 * 30;
    private static final int WALKTHROUGH_RANGE = 18;
    private static final int[] RAINBOW = {0xFF3030, 0xFF9020, 0xFFE020, 0x40E040, 0x30B0FF, 0x5050FF, 0xC050FF};

    /** 発動できたら true (クールタイムに入る) */
    public static boolean use(ServerPlayerEntity p, Chara c, int slot) {
        return switch (c) {
            case CHAISU -> chaisu(p, slot);
            case HAM -> ham(p, slot);
            // ヒレとギンは演出の当たる瞬間にダメージが入る (Cast.java)
            case HAIME, GIN -> true;
            case HAISE -> haise(p, slot);
        };
    }

    // ───────── 共通 ─────────

    static boolean isEnemy(ServerPlayerEntity p, LivingEntity e) {
        if (e == p || !e.isAlive() || e instanceof ArmorStandEntity || p.isTeammate(e)) return false;
        if (e instanceof TameableEntity pet && pet.getOwnerUuid() != null) return false;
        if (e instanceof PlayerEntity other) {
            return !other.isSpectator() && !other.isCreative() && p.server.isPvpEnabled() && p.shouldDamagePlayer(other);
        }
        return true;
    }

    static List<LivingEntity> enemies(ServerPlayerEntity p, Vec3d center, double radius) {
        Box box = new Box(center, center).expand(radius);
        return p.getServerWorld().getEntitiesByClass(LivingEntity.class, box,
                e -> isEnemy(p, e) && e.getPos().add(0, e.getHeight() / 2, 0).distanceTo(center) <= radius + e.getWidth());
    }

    /** 演出を寄せる先: 狙っている敵、いなければ正面にいる一番近い敵 */
    static Vec3d targetPos(ServerPlayerEntity p, double range) {
        LivingEntity e = aimed(p, range);
        if (e == null) {
            Vec3d look = Vec3d.fromPolar(0, p.getYaw());
            e = enemies(p, p.getPos().add(0, 1, 0), Math.min(range, 14)).stream()
                    .filter(x -> x.getPos().subtract(p.getPos()).multiply(1, 0, 1).normalize().dotProduct(look) > 0.5 && p.canSee(x))
                    .min(Comparator.comparingDouble(x -> x.squaredDistanceTo(p)))
                    .orElse(null);
        }
        return e == null ? null : e.getPos();
    }

    static void launch(Vec3d from, LivingEntity e, double strength, double up) {
        knock(from, e, strength, up);
    }

    static void hold(LivingEntity e) {
        push(e, new Vec3d(0, Math.min(0, e.getVelocity().y), 0));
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

    static void hit(ServerPlayerEntity p, LivingEntity e, float damage) {
        e.timeUntilRegen = 0;
        Chara c = HireChars.charaOf(p);
        if (c != null) Show.impact(p.getServerWorld(), c.ordinal(), e.getPos().add(0, e.getHeight() * 0.6, 0));
        float before = e.getHealth() + e.getAbsorptionAmount();
        if (!e.damage(p.getServerWorld().getDamageSources().playerAttack(p), damage) || c == null) return;
        float dealt = Math.max(0, before - e.getHealth() - e.getAbsorptionAmount());
        boolean kill = e.isDead();
        ServerPlayNetworking.send(p, new Net.Hit(c.ordinal(), Math.round(dealt * 10), kill ? 1 : 0));
        if (kill) Show.ko(p.getServerWorld(), c.ordinal(), e.getPos().add(0, e.getHeight() * 0.5, 0));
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

    // ───────── チョコ(課金デザイナー) ─────────

    private static boolean chaisu(ServerPlayerEntity p, int slot) {
        ServerWorld w = p.getServerWorld();
        switch (slot) {
            case 0 -> {
                Palette paint = Palette.of(p);
                // 筆を横に振った扇の形に当たる
                Vec3d look = Vec3d.fromPolar(0, p.getYaw());
                Tasks.later(13, () -> {
                    if (!online(p, w)) return;
                    for (LivingEntity e : enemies(p, p.getPos().add(0, 1, 0), 7)) {
                        Vec3d to = e.getPos().subtract(p.getPos()).multiply(1, 0, 1).normalize();
                        if (to.dotProduct(look) > 0.4 && p.canSee(e)) {
                            hit(p, e, paint.damage);
                            paint.onEnemy(e);
                            knock(p.getPos(), e, 0.6, 0.35);
                        }
                    }
                });
                paint.onSelf(p);
                Fx.sound(p, "entity.player.attack.sweep", 1f, 1.4f);
                Fx.sound(p, "block.amethyst_block.chime", 1.5f, 1.2f);
            }
            // 切り取りは画面で囲んで使う (Room.java)
            case 1 -> {
                return false;
            }
            case 2 -> {
                if (p.isSneaking() || Clipboard.isEmpty(p)) {
                    Clipboard.openScreen(p);
                    return false;
                }
                return Clipboard.paste(p);
            }
            // 虹色ガチャ (Gear.java)
            default -> Gear.gacha(p);
        }
        return true;
    }

    // ───────── ハム(段ボールの力持ち) ─────────

    /** ハムが赤オーラ全開になっている使用者と、終わる時刻 */
    private static final Map<UUID, Long> RAGE = new HashMap<>();

    /** オーラ全開の間だけ true。死んだり牛乳を飲んだりして力の効果が消えたら終わり */
    static boolean raging(ServerPlayerEntity p) {
        Long end = RAGE.get(p.getUuid());
        long now = p.getServerWorld().getTime();
        return end != null && now < end && end - now <= 300 && p.hasStatusEffect(StatusEffects.STRENGTH);
    }

    private static boolean ham(ServerPlayerEntity p, int slot) {
        ServerWorld w = p.getServerWorld();
        switch (slot) {
            case 0 -> {
                Vec3d dir = Vec3d.fromPolar(0, p.getYaw());
                Set<LivingEntity> done = new HashSet<>();
                List<LivingEntity> carried = new ArrayList<>();
                // オーラ全開中は、遠くまで炎をまいて飛び、最後に爆発する
                boolean rage = raging(p);
                double speed = rage ? 2.0 : 1.6;
                int land = rage ? 16 : 13;
                float power = rage ? 18 : 12;
                BlockState ground = w.getBlockState(p.getBlockPos().down());
                if (!ground.isAir()) {
                    Fx.spawn(w, new BlockStateParticleEffect(ParticleTypes.BLOCK, ground), p.getPos().add(0, 0.1, 0), 60, 0.7, 0.2);
                }
                Fx.sound(p, "entity.generic.explode", 0.7f, 1.5f);
                Fx.sound(p, "entity.ravager.roar", 0.7f, 1.3f);
                Tasks.run(age -> {
                    if (!online(p, w)) return false;
                    p.fallDistance = 0;
                    // 3tick ふんばってから、地面を蹴ってまっすぐ飛ぶ
                    if (age < 3) {
                        push(p, new Vec3d(0, -0.1, 0));
                        return true;
                    }
                    if (age < land) {
                        push(p, new Vec3d(dir.x * speed, age == 3 ? 0.3 : 0.02, dir.z * speed));
                        if (rage) {
                            Fx.spawn(w, ParticleTypes.FLAME, p.getPos().add(0, 0.6, 0), 14, 0.5, 0.04);
                            if (age % 3 == 0) Show.rageStep(w, p.getPos());
                        }
                        Fx.spawn(w, ParticleTypes.CLOUD, p.getPos().add(0, 0.8, 0), 4, 0.25, 0.02);
                        Fx.burst(w, p.getPos().add(0, 1, 0), 0xFF3020, 10, 0.4);
                        // 全開中は当たった敵を打ち上げて、地面に叩き落とす
                        if (rage) {
                            List<LivingEntity> caught = new ArrayList<>(enemies(p, p.getPos().add(dir).add(0, 1, 0), 3));
                            caught.removeIf(e -> e.getWidth() > 4);
                            if (!caught.isEmpty()) {
                                skyDrop(p, caught, dir);
                                return false;
                            }
                        }
                        for (LivingEntity e : enemies(p, p.getPos().add(dir).add(0, 1, 0), rage ? 3 : 2)) {
                            if (done.add(e)) {
                                hit(p, e, rage ? power : 6);
                                if (rage || e.getWidth() > 2) smash(p.getPos(), e, 3.2, 0.9);
                                else carried.add(e);
                                Fx.sound(p, "entity.player.attack.knockback", 1f, 0.7f);
                            }
                        }
                        for (LivingEntity e : carried) {
                            if (e.isAlive()) carry(w, p, e, p.getPos().add(dir.multiply(1.6)));
                        }
                        return true;
                    }
                    // 飛びきったところで拳を打ちこむ
                    push(p, new Vec3d(dir.x * 0.3, 0, dir.z * 0.3));
                    Vec3d fist = p.getPos().add(dir.multiply(1.6)).add(0, 1, 0);
                    Show.punch(w, fist);
                    Set<LivingEntity> targets = new HashSet<>(carried);
                    targets.addAll(enemies(p, fist, 2.5));
                    for (LivingEntity e : targets) {
                        if (!e.isAlive()) continue;
                        hit(p, e, power);
                        // 通常はかなたまでぶっ飛ばして星にする
                        if (!rage && e.getWidth() <= 2) fling(p, e, dir, 2.2, 18, 8, 3);
                        else smash(p.getPos(), e, 3.2, 0.9);
                    }
                    if (!rage) {
                        // 拳の煙を払う
                        Tasks.run(a -> {
                            if (!online(p, w)) return false;
                            if (a < 15) return true;
                            Vec3d hand = p.getPos().add(Vec3d.fromPolar(0, p.getYaw() + 50).multiply(0.9)).add(0, 1.1, 0);
                            Fx.spawn(w, ParticleTypes.CLOUD, hand, 10, 0.15, 0.06);
                            Fx.sound(p, "entity.player.attack.sweep", 0.8f, 1.6f);
                            return false;
                        });
                    }
                    if (rage) {
                        Show.rageBurst(w, fist);
                        blast(p, fist, 5, 10);
                        for (LivingEntity e : enemies(p, fist, 5)) smash(fist, e, 3.0, 1.0);
                    }
                    Fx.sound(p, "entity.generic.explode", 0.8f, 1.2f);
                    return false;
                });
            }
            case 1 -> {
                LivingEntity target = aimed(p, 8);
                if (target == null) {
                    target = enemies(p, p.getPos().add(Vec3d.fromPolar(0, p.getYaw()).multiply(2)), 3).stream().findFirst().orElse(null);
                }
                if (target == null) return noTarget(p);
                throwEnemy(p, target);
            }
            case 2 -> leap(p);
            default -> {
                RAGE.put(p.getUuid(), w.getTime() + 300);
                effect(p, StatusEffects.STRENGTH, 300, 2);
                effect(p, StatusEffects.SPEED, 300, 1);
                effect(p, StatusEffects.JUMP_BOOST, 300, 1);
                Fx.sound(p, "entity.ender_dragon.growl", 0.8f, 1.5f);
                Tasks.later(52, () -> {
                    if (!online(p, w)) return;
                    blast(p, p.getPos(), 5, 8);
                    for (LivingEntity e : enemies(p, p.getPos(), 5)) smash(p.getPos(), e, 3.0, 0.9);
                });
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
                                smash(last.getPos(), e, 2.4, 0.8);
                            }
                        }
                    }
                    return age < 300;
                });
            }
        }
        return true;
    }

    /** ぶん投げ: つかんで頭の上に持ち上げ、前へ投げ飛ばす */
    private static void throwEnemy(ServerPlayerEntity p, LivingEntity target) {
        ServerWorld w = p.getServerWorld();
        // オーラ全開中は、大きい相手も持ち上げて、もっと遠くへ投げて爆発させる
        boolean rage = raging(p);
        // 大きすぎる相手は持ち上がらないので、なぐる
        if (target.getWidth() > (rage ? 4 : 2)) {
            hit(p, target, 18);
            smash(p.getPos(), target, 1.6, 0.5);
            Show.punch(w, target.getBoundingBox().getCenter());
            return;
        }
        giantSwing(p, target);
    }

    /** 全開タックル: 敵をつかんだまま一緒に空へ飛び、地面に叩き落とす */
    private static void skyDrop(ServerPlayerEntity p, List<LivingEntity> caught, Vec3d dir) {
        ServerWorld w = p.getServerWorld();
        Show.anim(p, Chara.HAM, 24);
        Fx.sound(p, "entity.player.attack.knockback", 1.4f, 0.6f);
        for (LivingEntity e : caught) hit(p, e, 12);
        Show.rageBurst(w, p.getPos().add(dir).add(0, 1, 0));
        Tasks.run(age -> {
            if (!online(p, w)) return false;
            p.fallDistance = 0;
            caught.removeIf(e -> !e.isAlive());
            boolean falling = age >= 13;
            // 打ち上げ → 空で一瞬止まる → まっすぐ落ちる
            push(p, new Vec3d(dir.x * 0.08, age < 9 ? 1.15 : falling ? -2.2 : 0.02, dir.z * 0.08));
            for (int i = 0; i < caught.size(); i++) {
                LivingEntity e = caught.get(i);
                carry(w, p, e, p.getPos().add(dir.multiply(1.4 + i * 0.3)).add(0, falling ? 0 : 0.6, 0));
            }
            Show.trail(w, p.getPos().add(0, 0.8, 0));
            if (age == 9) Fx.sound(p, "entity.ender_dragon.flap", 1.4f, 0.7f);
            if (age == 13) Fx.sound(p, "entity.ravager.roar", 1.2f, 0.8f);
            if (age < 15 || (age < 34 && !p.isOnGround())) return true;
            Vec3d ground = p.getPos().add(dir.multiply(1.4));
            Show.throwLand(w, ground);
            Show.rageBurst(w, ground.add(0, 1, 0));
            Fx.soundAt(w, ground, "entity.generic.explode", 2f, 0.6f);
            for (LivingEntity e : caught) {
                e.fallDistance = 0;
                hit(p, e, 24);
                smash(p.getPos(), e, 3.4, 1.0);
            }
            for (LivingEntity e : enemies(p, ground.add(0, 1, 0), 5)) {
                if (!caught.contains(e)) {
                    hit(p, e, 14);
                    smash(ground, e, 2.8, 1.0);
                }
            }
            return false;
        });
    }

    /** つかんでいる相手を動かす。壁にめりこむ時は使った人の位置にする */
    private static void carry(ServerWorld w, ServerPlayerEntity p, LivingEntity e, Vec3d to) {
        if (!w.isSpaceEmpty(e, e.getBoundingBox().offset(to.subtract(e.getPos())))) to = p.getPos();
        e.requestTeleport(to.x, to.y, to.z);
        push(e, Vec3d.ZERO);
        e.fallDistance = 0;
    }

    /** 全開ぶん投げの前半: つかんで3回ぶん回す。振り回した相手に当たった敵も吹っ飛ぶ */
    private static void giantSwing(ServerPlayerEntity p, LivingEntity target) {
        ServerWorld w = p.getServerWorld();
        float yaw = p.getYaw();
        Set<LivingEntity> done = new HashSet<>();
        done.add(target);
        boolean rage = raging(p);
        // 全開中は3回転、通常は2回転
        int release = rage ? 46 : 37;
        Fx.sound(p, "entity.iron_golem.attack", 1.4f, 0.6f);
        Tasks.run(age -> {
            if (!online(p, w) || !target.isAlive()) return false;
            // 技の動きは、ふつうの投げの後に送られるので、ここで上書きする
            if (age == 0 && rage) Show.anim(p, Chara.HAM, 25);
            float turn = age < 4 ? 0 : Math.min(age - 4, release - 4) * (rage ? 1080f : 720f) / (release - 4);
            Vec3d around = Vec3d.fromPolar(0, yaw + turn);
            if (age < release) {
                carry(w, p, target, p.getPos().add(around.multiply(2.2)).add(0, age < 4 ? 0.4 : 1.0, 0));
                if (age >= 4) {
                    Show.swing(w, p.getPos().add(around.multiply(2.2)).add(0, 1.4, 0), age);
                    for (LivingEntity e : enemies(p, target.getPos().add(0, 1, 0), 2)) {
                        if (done.add(e)) {
                            hit(p, e, rage ? 12 : 8);
                            smash(p.getPos(), e, 3.0, 0.8);
                        }
                    }
                }
                return true;
            }
            // 放す瞬間に向いている方向へ投げる (地面には向けない)
            float aimYaw = p.getYaw();
            Vec3d aim = Vec3d.fromPolar(Math.max(-60, Math.min(p.getPitch(), 0)), aimYaw);
            carry(w, p, target, p.getPos().add(Vec3d.fromPolar(0, aimYaw).multiply(2.2)).add(0, 1.0, 0));
            if (rage) fling(p, target, aim, 3.0, 26, 30, 0);
            else fling(p, target, aim, 2.2, 18, 16, 0);
            return false;
        });
    }

    /** 空のかなたまで飛ばして、星になって爆発する。hold は当たった形で止まる時間 */
    private static void fling(ServerPlayerEntity p, LivingEntity target, Vec3d dir,
            double speed, int ticks, float damage, int hold) {
        ServerWorld w = p.getServerWorld();
        Vec3d from = target.getPos();
        Set<LivingEntity> done = new HashSet<>();
        done.add(target);
        Fx.sound(p, "entity.ravager.attack", 1.6f, 0.7f);
        Fx.sound(p, "entity.firework_rocket.launch", 2f, 0.6f);
        boolean big = speed >= 3;
        if (big) Show.rageBurst(w, from.add(0, 1, 0));
        else Show.punch(w, from.add(0, 1, 0));
        Tasks.run(age -> {
            if (!online(p, w) || !target.isAlive()) return false;
            if (age < hold) {
                target.requestTeleport(from.x, from.y, from.z);
                push(target, Vec3d.ZERO);
                return true;
            }
            int t = age - hold + 1;
            Vec3d next = from.add(dir.multiply(speed * t)).add(0, 0.1 * t, 0);
            // 速いので細かく区切って壁を調べる
            Vec3d now = target.getPos();
            boolean blocked = false;
            for (int i = 1; i <= 6 && !blocked; i++) {
                Vec3d step = now.lerp(next, i / 6.0);
                blocked = !w.isChunkLoaded(BlockPos.ofFloored(step))
                        || !w.isSpaceEmpty(target, target.getBoundingBox().offset(step.subtract(now)));
                if (!blocked) {
                    for (LivingEntity e : enemies(p, step.add(0, 1, 0), 2)) {
                        if (done.add(e)) {
                            hit(p, e, big ? 14 : 8);
                            smash(from, e, 3.0, 0.9);
                        }
                    }
                }
            }
            if (!blocked) {
                target.requestTeleport(next.x, next.y, next.z);
                push(target, Vec3d.ZERO);
                target.fallDistance = 0;
                Show.flyingStar(w, next.add(0, 1, 0));
                if (t <= ticks) return true;
            }
            Vec3d end = target.getPos().add(0, 1, 0);
            target.fallDistance = 0;
            hit(p, target, damage);
            if (!big) {
                for (LivingEntity e : enemies(p, end, 3.5)) {
                    if (e != target) {
                        hit(p, e, 10);
                        smash(end, e, 2.2, 0.9);
                    }
                }
            }
            Show.starBurst(w, end);
            Fx.sound(p, "entity.firework_rocket.twinkle_far", 2f, 1.2f);
            Fx.sound(p, "block.amethyst_block.chime", 2f, 1.6f);
            for (LivingEntity e : enemies(p, end, 6)) {
                if (e != target) {
                    hit(p, e, 18);
                    smash(end, e, 2.8, 1.0);
                }
            }
            return false;
        });
    }

    /** 全開ジャンプで滑空している人 */
    private static final Set<UUID> GLIDERS = new HashSet<>();

    static {
        // エリトラを着ていなくても、エリトラと同じ飛び方を続けられるようにする
        EntityElytraEvents.CUSTOM.register((entity, tick) -> GLIDERS.contains(entity.getUuid()));
        // 滑空中に壁へぶつかってもダメージを受けない
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) ->
                !(source.isOf(DamageTypes.FLY_INTO_WALL) && GLIDERS.contains(entity.getUuid())));
    }

    /** 爆裂ジャンプ: 地面を蹴り割って、高く遠くへ飛ぶ。オーラ全開中は空を滑空する */
    private static void leap(ServerPlayerEntity p) {
        ServerWorld w = p.getServerWorld();
        boolean rage = raging(p);
        Vec3d dir = Vec3d.fromPolar(0, p.getYaw());
        // 0 = まだ飛んでいる途中, 1 = 滑空をやめた
        boolean[] stopped = {false};
        Tasks.run(age -> {
            if (!online(p, w)) {
                GLIDERS.remove(p.getUuid());
                return false;
            }
            p.fallDistance = 0;
            // 3tick しゃがんでから蹴る
            if (age < 3) return true;
            if (age == 3) {
                double forward = rage ? 2.0 : 3.2;
                push(p, new Vec3d(dir.x * forward, rage ? 1.9 : 1.7, dir.z * forward));
                Show.leapKick(w, p.getPos(), rage);
                for (LivingEntity e : enemies(p, p.getPos(), rage ? 5 : 3.5)) {
                    hit(p, e, rage ? 14 : 6);
                    smash(p.getPos(), e, rage ? 3.0 : 2.0, 0.8);
                }
                return true;
            }
            if (age < 14) Show.trail(w, p.getPos().add(0, 0.5, 0));
            boolean grounded = p.isOnGround() || p.isTouchingWater();
            if (rage && !stopped[0]) {
                if (age == 9 && !grounded) {
                    GLIDERS.add(p.getUuid());
                    p.startFallFlying();
                    Show.anim(p, Chara.HAM, 27);
                    Fx.sound(p, "entity.ender_dragon.flap", 1.4f, 0.8f);
                }
                if (age > 9) {
                    // 最初の2秒は見ている方へ加速する。あとはエリトラと同じで向きで操る
                    if (age <= 50 && age % 10 == 0) {
                        Vec3d look = p.getRotationVector();
                        push(p, look.multiply(1.9));
                        Show.rageStep(w, p.getPos());
                        Fx.sound(p, "entity.firework_rocket.launch", 1f, 0.7f);
                    }
                    Show.trail(w, p.getPos());
                    // しゃがむと急降下。8秒たっても終わる
                    if (!grounded && (age > 170 || (age > 20 && p.isSneaking()))) {
                        stopped[0] = true;
                        GLIDERS.remove(p.getUuid());
                        p.stopFallFlying();
                        push(p, new Vec3d(0, -2.0, 0));
                    }
                }
            }
            if (age < 8 || (age < 600 && !grounded)) return true;
            GLIDERS.remove(p.getUuid());
            if (rage) p.stopFallFlying();
            Show.anim(p, Chara.HAM, 26);
            Show.leapLand(w, p.getPos(), rage);
            if (rage) {
                Show.throwLand(w, p.getPos());
                Show.rageBurst(w, p.getPos().add(0, 1, 0));
                Fx.sound(p, "entity.generic.explode", 2f, 0.6f);
                for (LivingEntity e : enemies(p, p.getPos(), 9)) {
                    hit(p, e, 24);
                    smash(p.getPos(), e, 3.6, 1.1);
                }
            }
            return false;
        });
    }

    /** ハムのぶっ飛ばし: 強く飛ばして、飛んでいく跡を残す */
    private static void smash(Vec3d from, LivingEntity e, double strength, double up) {
        if (!(e.getWorld() instanceof ServerWorld w)) return;
        Vec3d held = e.getPos();
        Tasks.run(age -> {
            if (e.isRemoved()) return false;
            // ヒットストップ: 当たった形で一瞬止めてから、一気にぶっ飛ばす
            if (age < 3) {
                e.requestTeleport(held.x, held.y, held.z);
                push(e, Vec3d.ZERO);
                return true;
            }
            if (age == 3) {
                knock(from, e, strength, up);
                Show.smashOff(w, e.getBoundingBox().getCenter());
            } else {
                Show.blown(w, e.getBoundingBox().getCenter(), age - 3);
            }
            return age < 13;
        });
    }

    // ───────── ヒレ(おふざけ発明家) ─────────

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

    /** 分身の姿を近くの人に知らせる */
    static void ghostLook(ServerWorld w, ArmorStandEntity stand, ServerPlayerEntity owner, int pose) {
        for (ServerPlayerEntity other : w.getPlayers()) {
            if (other.squaredDistanceTo(stand) < 64 * 64) {
                ServerPlayNetworking.send(other, new Net.Ghost(stand.getId(), owner.getUuid(), pose));
            }
        }
    }

    static void keepDecoy(ArmorStandEntity stand) {
        DECOYS.add(stand);
    }

    static void dropDecoy(ArmorStandEntity stand) {
        DECOYS.remove(stand);
        stand.discard();
    }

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
        // 人形は見えなくして、各自の画面で本人の姿を重ねる (敵の引きつけは人形が受け持つ)
        stand.setInvisible(true);
        DECOYS.add(stand);
        w.spawnEntity(stand);
        ghostLook(w, stand, p, 29);
        Tasks.run(age -> {
            // 近づいてきた人にも見えるように、ときどき送り直す
            if (age % 20 == 19 && !stand.isRemoved()) ghostLook(w, stand, p, 29);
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
                        Fx.spawn(w, ParticleTypes.END_ROD, e.getBoundingBox().getCenter(), 2, 0.35, 0.02);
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

    // ───────── ハイセ(読書ゲーマー) ─────────

    /** コマンド。入力の番号: 0=しゃがみ2回, 1=しゃがみ→右, 2=右→しゃがみ, 3=右2回 */
    static boolean command(ServerPlayerEntity p, int code, float power, boolean homing) {
        ServerWorld w = p.getServerWorld();
        switch (code) {
            case 0 -> {
                p.sendMessage(Text.literal("↓↓ 打ち上げ!").withColor(0xC070FF), true);
                for (LivingEntity e : enemies(p, p.getPos(), 5)) {
                    hit(p, e, 6 * power);
                    push(e, new Vec3d(0, 1.1, 0));
                    Show.arrowUp(w, e.getPos(), Vec3d.fromPolar(0, p.getYaw() + 90));
                }
                Fx.chip(p, 6, 10, 13, 18);
            }
            case 1 -> {
                p.sendMessage(Text.literal("↓● 火の弾!").withColor(0xC070FF), true);
                Vec3d dir = p.getRotationVector().multiply(1.2);
                // コンボ中の火の弾は、近い敵を自動で追いかける(打ち上げた敵に当てられる)
                LivingEntity target = homing ? enemies(p, p.getPos(), 14).stream()
                        .min(Comparator.comparingDouble(e -> e.squaredDistanceTo(p))).orElse(null) : null;
                Vec3d[] at = {p.getEyePos()};
                Tasks.run(age -> {
                    Vec3d next = at[0].add(target != null && target.isAlive()
                            ? target.getBoundingBox().getCenter().subtract(at[0]).normalize().multiply(1.2) : dir);
                    Fx.spawn(w, ParticleTypes.FLAME, next, 12, 0.25, 0.02);
                    Show.polygon(w, Fx.dust(0xB060FF, 0.8f), next, Vec3d.fromPolar(0, p.getYaw() + 90), 0.55, 6, age * 0.6);
                    List<LivingEntity> touched = enemies(p, next, 1.1);
                    if (!touched.isEmpty()) {
                        touched.get(0).setOnFireFor(4);
                        hit(p, touched.get(0), 9 * power);
                        return false;
                    }
                    at[0] = next;
                    BlockPos pos = BlockPos.ofFloored(next);
                    return age < 30 && w.getBlockState(pos).getCollisionShape(w, pos).isEmpty();
                });
                Fx.chip(p, 18, 15, 11, 8);
            }
            case 3 -> {
                p.sendMessage(Text.literal("●● 突進!").withColor(0xC070FF), true);
                Vec3d dir = p.getRotationVector().multiply(1, 0, 1).normalize();
                Set<LivingEntity> done = new HashSet<>();
                Tasks.run(age -> {
                    if (!online(p, w)) return false;
                    push(p, new Vec3d(dir.x * 1.1, p.isOnGround() ? 0.05 : -0.1, dir.z * 1.1));
                    Show.polygon(w, Fx.dust(0x30F0FF, 0.9f), p.getPos().add(0, 1, 0), Vec3d.fromPolar(0, p.getYaw() + 90), 1.1, 6, 0);
                    for (LivingEntity e : enemies(p, p.getPos().add(dir).add(0, 1, 0), 2)) {
                        if (done.add(e)) {
                            hit(p, e, 9 * power);
                            knock(p.getPos(), e, 1.0, 0.5);
                        }
                    }
                    return age < 6;
                });
                Fx.chip(p, 1, 8, 13);
            }
            default -> {
                p.sendMessage(Text.literal("コマンド失敗…").withColor(0x999999), true);
                Fx.chip(p, 6, 2, 0);
                return false;
            }
        }
        return true;
    }

    /** コンボの必殺: まわりの敵全員に光の剣 */
    static void finisher(ServerPlayerEntity p) {
        Tasks.later(10, () -> {
            for (LivingEntity e : enemies(p, p.getPos(), 8)) {
                Show.dataSword(p.getServerWorld(), e.getBoundingBox().getCenter(), Vec3d.fromPolar(0, p.getYaw() + 90));
                hit(p, e, 20);
                knock(p.getPos(), e, 1.4, 0.6);
            }
            Show.comboBurst(p);
            Show.anim(p, Chara.HAISE, 23);
            p.networkHandler.sendPacket(new TitleS2CPacket(Text.literal("FINISH!").withColor(0x30F0FF)));
            Fx.chip(p, 13, 13, 18, 22, 24);
        });
    }

    private static void scale(LivingEntity e, double amount, int ticks) {
        EntityAttributeInstance size = e.getAttributeInstance(EntityAttributes.GENERIC_SCALE);
        if (size == null) return;
        Identifier id = Identifier.of("hirechars", "bug");
        size.removeModifier(id);
        size.addTemporaryModifier(new EntityAttributeModifier(id, amount, EntityAttributeModifier.Operation.ADD_VALUE));
        Tasks.later(ticks, () -> size.removeModifier(id));
    }

    /** 敵をバグらせる。何が起きるかはランダム */
    private static void bug(ServerPlayerEntity p, LivingEntity e) {
        ServerWorld w = p.getServerWorld();
        // ボス級はめり込みと大きさ変更をしない
        int kind = e.getMaxHealth() > 100 ? 1 : w.random.nextInt(4);
        // 敵のまわりで立方体がちらつく
        Tasks.run(age -> {
            if (age % 3 == 0 && e.isAlive()) {
                Vec3d jitter = new Vec3d(w.random.nextDouble() - 0.5, w.random.nextDouble() - 0.5, w.random.nextDouble() - 0.5).multiply(0.35);
                Show.wireCube(w, Fx.dust(age % 2 == 0 ? 0xFF30D0 : 0x30F0FF, 0.7f), e.getBoundingBox().getCenter().add(jitter), 0.6);
            }
            return age < 18;
        });
        switch (kind) {
            case 0 -> {
                Vec3d back = e.getPos();
                e.requestTeleport(back.x, back.y - e.getHeight() * 0.5, back.z);
                effect(e, StatusEffects.SLOWNESS, 60, 9);
                Tasks.later(60, () -> {
                    if (e.isAlive()) e.requestTeleport(back.x, back.y, back.z);
                });
            }
            case 1 -> push(e, new Vec3d(0, 1.6, 0));
            case 2 -> {
                scale(e, 1.0, 160);
                effect(e, StatusEffects.SLOWNESS, 160, 3);
            }
            default -> {
                scale(e, -0.6, 160);
                effect(e, StatusEffects.WEAKNESS, 160, 2);
            }
        }
        hit(p, e, 4);
    }

    private static boolean haise(ServerPlayerEntity p, int slot) {
        ServerWorld w = p.getServerWorld();
        switch (slot) {
            // コマンドは command() で発動する
            case 0 -> {
                return false;
            }
            case 1 -> {
                LivingEntity first = aimed(p, 24);
                if (first == null) return noTarget(p);
                List<LivingEntity> targets = enemies(p, first.getPos(), 4);
                if (!targets.contains(first)) targets.add(0, first);
                for (LivingEntity e : targets.stream().limit(6).toList()) bug(p, e);
                Fx.sound(p, "block.beacon.deactivate", 1.5f, 1.8f);
                Fx.sound(p, "entity.item.break", 1.5f, 0.5f);
            }
            case 2 -> {
                if (!(aimed(p, 24) instanceof MobEntity mob)) return noTarget(p);
                effect(mob, StatusEffects.GLOWING, 300, 0);
                effect(mob, StatusEffects.STRENGTH, 300, 1);
                effect(mob, StatusEffects.RESISTANCE, 300, 1);
                Fx.line(w, Fx.dust(0x40FF80, 1f), p.getEyePos(), mob.getBoundingBox().getCenter());
                Fx.sound(p, "block.beacon.power_select", 1f, 1.8f);
                p.sendMessage(Text.literal("乗っ取り成功! しゃがみながら見た場所へ動かせる").withColor(0xC070FF), false);
                Tasks.run(age -> {
                    if (!mob.isAlive()) return false;
                    if (age >= 300 || !online(p, w)) {
                        mob.setTarget(null);
                        mob.removeStatusEffect(StatusEffects.STRENGTH);
                        mob.removeStatusEffect(StatusEffects.RESISTANCE);
                        return false;
                    }
                    if (age % 4 == 0) Show.reticle(w, mob.getPos().add(0, 0.2, 0), mob.getWidth() + 0.35, age * 0.12);
                    Vec3d around = mob.getPos();
                    if (p.isSneaking()) {
                        around = p.raycast(32, 1f, false).getPos();
                        if (age % 5 == 0) mob.getNavigation().startMovingTo(around.x, around.y, around.z, 1.3);
                        Fx.ring(w, Fx.dust(0x40FF80, 1f), around.add(0, 0.2, 0), 0.6);
                    }
                    LivingEntity now = mob.getTarget();
                    if (now == null || !now.isAlive() || now == p) {
                        Vec3d center = around;
                        mob.setTarget(enemies(p, center, p.isSneaking() ? 4 : 16).stream()
                                .filter(e -> e != mob && !(e instanceof PlayerEntity))
                                .min(Comparator.comparingDouble(e -> e.squaredDistanceTo(center)))
                                .orElse(null));
                    }
                    return true;
                });
            }
            default -> {
                List<LivingEntity> found = enemies(p, p.getPos(), WALKTHROUGH_RANGE);
                if (found.isEmpty()) return noTarget(p);
                Set<LivingEntity> targets = new HashSet<>(found);
                MARKS.put(p.getUuid(), targets);
                Fx.sound(p, "item.book.page_turn", 2f, 0.8f);
                p.sendMessage(Text.literal("―― 攻略本 ――").withColor(0xC070FF), false);
                for (LivingEntity e : found) effect(e, StatusEffects.GLOWING, WALKTHROUGH_TICKS, 0);
                // チャットがあふれないように、一覧は8体まで
                for (LivingEntity e : found.stream().limit(8).toList()) {
                    String weak = new String[]{"火", "氷", "雷", "衝撃"}[weakness(e)];
                    p.sendMessage(e.getName().copy().append("  HP " + (int) Math.ceil(e.getHealth()) + "/" + (int) e.getMaxHealth()
                            + "  弱点: " + weak).withColor(0xE0C0FF), false);
                }
                p.sendMessage(Text.literal(found.size() + "体を攻略中。30秒間、この敵たちへの攻撃が3倍!").withColor(0xFFD030), false);
                int[] killed = {0};
                Tasks.run(age -> {
                    // 使い直したら古いほうは終わる
                    if (MARKS.get(p.getUuid()) != targets) return false;
                    targets.removeIf(e -> {
                        if (e.isDead()) killed[0]++;
                        return !e.isAlive();
                    });
                    if (targets.isEmpty() && killed[0] > 0) {
                        MARKS.remove(p.getUuid());
                        if (online(p, w)) {
                            p.networkHandler.sendPacket(new TitleS2CPacket(Text.literal("CLEAR!").withColor(0xFFD030)));
                            Fx.sound(p, "ui.toast.challenge_complete", 1f, 1.2f);
                            Show.clearFinale(p);
                        }
                        return false;
                    }
                    if (age >= WALKTHROUGH_TICKS || targets.isEmpty() || !online(p, w)) {
                        MARKS.remove(p.getUuid());
                        for (LivingEntity e : targets) e.removeStatusEffect(StatusEffects.GLOWING);
                        p.sendMessage(Text.literal("攻略が終わった").withColor(0xAAAAAA), true);
                        return false;
                    }
                    // 対象をロックオンし続ける
                    if (age % 4 == 0) {
                        for (LivingEntity e : targets.stream().limit(12).toList()) {
                            Show.reticle(w, e.getPos().add(0, 0.2, 0), e.getWidth() + 0.5, age * 0.15);
                        }
                    }
                    return true;
                });
            }
        }
        return true;
    }

    /** 完全攻略の対象を攻撃したとき、ダメージを3倍にする */
    public static float boost(LivingEntity victim, DamageSource source, float amount) {
        if (victim.getWorld().isClient || amount <= 0 || !(source.getAttacker() instanceof ServerPlayerEntity p)
                || !MARKS.getOrDefault(p.getUuid(), Set.of()).contains(victim)) {
            return amount;
        }
        if (victim.timeUntilRegen <= 10) {
            ServerWorld w = p.getServerWorld();
            Show.dataSword(w, victim.getBoundingBox().getCenter(), Vec3d.fromPolar(0, p.getYaw() + 90));
            Fx.sound(p, "entity.player.attack.crit", 1.2f, 1.4f);
        }
        return amount * 3;
    }

    private static int weakness(LivingEntity e) {
        if (e.getType().isIn(EntityTypeTags.UNDEAD)) return 0;
        if (e.getType().isIn(EntityTypeTags.ARTHROPOD)) return 1;
        if (e.getType().isIn(EntityTypeTags.AQUATIC)) return 2;
        return 3;
    }
}
