package com.sharkfin.hirechars;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.DyedColorComponent;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.decoration.DisplayEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtFloat;
import net.minecraft.nbt.NbtList;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.function.IntConsumer;

/**
 * 連携奥義の舞台。座標は2人の中間を原点にした (横, 高さ, 前) で書く。
 * 出てくる2人・巻きこむ敵・小道具・カメラをまとめて面倒を見る。
 */
final class Stage {
    static final Set<UUID> BUSY = new HashSet<>();
    static final String PROP_TAG = "hirechars_prop";
    private static final Set<Entity> PROPS = new HashSet<>();

    final ServerWorld w;
    final ServerPlayerEntity owner;
    private final Vec3d origin;
    private final Vec3d fwd;
    private final Vec3d side;
    private final float baseYaw;
    private final List<Actor> actors = new ArrayList<>();
    private final List<Prop> props = new ArrayList<>();
    final List<Foe> foes = new ArrayList<>();
    int t;

    Stage(ServerPlayerEntity owner, ServerPlayerEntity partner) {
        this.owner = owner;
        this.w = owner.getServerWorld();
        this.baseYaw = owner.getYaw();
        double r = Math.toRadians(baseYaw);
        this.fwd = new Vec3d(-Math.sin(r), 0, Math.cos(r));
        this.side = new Vec3d(fwd.z, 0, -fwd.x);
        this.origin = new Vec3d((owner.getX() + partner.getX()) / 2, owner.getY(), (owner.getZ() + partner.getZ()) / 2);
        actors.add(new Actor(owner));
        actors.add(new Actor(partner));
    }

    Vec3d at(double x, double y, double z) {
        return origin.add(side.multiply(x)).add(0, y, 0).add(fwd.multiply(z));
    }

    Vec3d at(Vec3d local) {
        return at(local.x, local.y, local.z);
    }

    Vec3d local(Vec3d world) {
        Vec3d d = world.subtract(origin);
        return new Vec3d(d.dotProduct(side), d.y, d.dotProduct(fwd));
    }

    Vec3d sideVec() {
        return side;
    }

    static float yawTo(Vec3d from, Vec3d to) {
        return (float) Math.toDegrees(Math.atan2(-(to.x - from.x), to.z - from.z));
    }

    // ───────── 演者 ─────────

    final class Actor {
        final ServerPlayerEntity p;
        final Chara c;
        final Vec3d home;
        Vec3d pos;
        float yaw;
        private Vec3d from;
        private Vec3d to;
        private int n;
        private int i;
        private double arc;

        Actor(ServerPlayerEntity p) {
            this.p = p;
            this.c = HireChars.charaOf(p);
            this.home = p.getPos();
            this.pos = local(home);
        }

        void pose(int id) {
            Show.anim(p, c, id);
        }

        /** n tick かけて移動する。arc は山なりの高さ */
        void go(Vec3d target, int ticks, double height) {
            from = pos;
            to = target;
            n = ticks;
            i = 0;
            arc = height;
        }

        void go(double x, double y, double z, int ticks) {
            go(new Vec3d(x, y, z), ticks, 0);
        }

        void put(double x, double y, double z) {
            pos = new Vec3d(x, y, z);
            to = null;
        }

        void face(Vec3d target) {
            yaw = yawTo(pos, target);
        }

        private void tick() {
            if (to != null) {
                i++;
                double k = Math.min(1, (double) i / n);
                pos = from.lerp(to, k).add(0, Math.sin(k * Math.PI) * arc, 0);
                if (k >= 1) to = null;
            }
            Vec3d target = at(pos);
            float look = baseYaw + yaw;
            // 壁の中には入れない
            if (!w.isSpaceEmpty(p, p.getBoundingBox().offset(target.subtract(p.getPos())))) target = p.getPos();
            p.fallDistance = 0;
            if (p.getPos().squaredDistanceTo(target) > 0.001 || Math.abs(MathHelper.wrapDegrees(p.getYaw() - look)) > 1) {
                p.teleport(w, target.x, target.y, target.z, look, 0);
                p.setVelocity(Vec3d.ZERO);
            }
        }
    }

    Actor actor(Chara c) {
        return actors.get(0).c == c ? actors.get(0) : actors.get(1);
    }

    // ───────── 敵 ─────────

    final class Foe {
        final LivingEntity e;
        Vec3d base;
        /** null の間は自由に動く */
        Vec3d pos;

        Foe(LivingEntity e, Vec3d slot) {
            this.e = e;
            Vec3d found = null;
            if (e.getWidth() <= 2) {
                for (int up = 0; up <= 2 && found == null; up++) {
                    Vec3d target = at(slot.add(0, up, 0));
                    if (w.isSpaceEmpty(e, e.getBoundingBox().offset(target.subtract(e.getPos())))) found = slot.add(0, up, 0);
                }
            }
            this.base = found != null ? found : local(e.getPos());
            this.pos = base;
        }

        boolean alive() {
            return e.isAlive() && !e.isRemoved() && e.getWorld() == w;
        }

        Vec3d mid() {
            return at(pos != null ? pos : local(e.getPos())).add(0, e.getHeight() * 0.55, 0);
        }

        void lift(double height) {
            if (pos != null) pos = new Vec3d(pos.x, base.y + height, pos.z);
        }

        void hit(float damage) {
            if (alive()) Skills.hit(owner, e, damage);
        }

        /** つかむのをやめて吹き飛ばす */
        void blow(Vec3d fromLocal, double power, double up, float damage) {
            if (!alive()) return;
            pos = null;
            hit(damage);
            Vec3d away = e.getPos().subtract(at(fromLocal)).multiply(1, 0, 1);
            away = away.lengthSquared() < 0.01 ? fwd : away.normalize();
            e.setVelocity(away.x * power, up, away.z * power);
            e.velocityModified = true;
        }

        private void tick() {
            if (pos == null || !alive()) return;
            Vec3d target = at(pos);
            e.requestTeleport(target.x, target.y, target.z);
            e.setVelocity(Vec3d.ZERO);
            e.velocityModified = true;
            e.fallDistance = 0;
        }
    }

    /** まわりの敵を集めて、決まった位置に並べる。いなければ false */
    boolean gather(double[][] slots) {
        ServerPlayerEntity partner = actors.get(1).p;
        Vec3d center = at(0, 1, 6);
        List<LivingEntity> near = new ArrayList<>(Skills.enemies(owner, center, 12));
        near.removeIf(e -> e == partner);
        near.sort(Comparator.comparingDouble(e -> e.squaredDistanceTo(center)));
        int count = Math.min(near.size(), 8);
        for (int i = 0; i < count; i++) {
            double[] s = slots[i % slots.length];
            double spread = 0.35 * (i / slots.length);
            foes.add(new Foe(near.get(i), new Vec3d(s[0] + spread, 0, s[1] + spread)));
        }
        return !foes.isEmpty();
    }

    /** 掴んでいる敵も放した敵も含めて、全部に当てる */
    void smash(Vec3d from, double power, double up, float damage) {
        for (Foe f : foes) f.blow(from, power, up, damage);
    }

    void hitAll(float damage) {
        for (Foe f : foes) f.hit(damage);
    }

    void liftAll(double height, double wave) {
        for (int i = 0; i < foes.size(); i++) foes.get(i).lift(height + Math.sin(t * 0.3 + i) * wave);
    }

    // ───────── 小道具 ─────────

    /** ブロックの見た目をした飾り。pos は中心 (舞台の座標)、大きさはブロック単位 */
    final class Prop {
        private final DisplayEntity.BlockDisplayEntity d;
        private Vec3d pos;

        Prop(String block, Vec3d pos, double sx, double sy, double sz) {
            this.pos = pos;
            d = new DisplayEntity.BlockDisplayEntity(EntityType.BLOCK_DISPLAY, w);
            d.setPosition(at(pos));
            d.setYaw(baseYaw);
            d.addCommandTag(PROP_TAG);
            NbtCompound state = new NbtCompound();
            state.putString("Name", "minecraft:" + block);
            NbtCompound nbt = d.writeNbt(new NbtCompound());
            nbt.put("block_state", state);
            nbt.put("transformation", transform(sx, sy, sz));
            nbt.putInt("teleport_duration", 1);
            d.readNbt(nbt);
            PROPS.add(d);
            w.spawnEntity(d);
            props.add(this);
        }

        void move(Vec3d target) {
            pos = target;
            Vec3d a = at(target);
            d.requestTeleport(a.x, a.y, a.z);
        }

        void move(double x, double y, double z) {
            move(new Vec3d(x, y, z));
        }

        Vec3d pos() {
            return pos;
        }

        void size(double sx, double sy, double sz) {
            NbtCompound nbt = d.writeNbt(new NbtCompound());
            nbt.put("transformation", transform(sx, sy, sz));
            nbt.putInt("start_interpolation", 0);
            nbt.putInt("interpolation_duration", 1);
            d.readNbt(nbt);
        }

        void remove() {
            PROPS.remove(d);
            d.discard();
        }

        private NbtCompound transform(double sx, double sy, double sz) {
            NbtCompound out = new NbtCompound();
            out.put("translation", floats(-sx / 2, -sy / 2, -sz / 2));
            out.put("scale", floats(sx, sy, sz));
            out.put("left_rotation", floats(0, 0, 0, 1));
            out.put("right_rotation", floats(0, 0, 0, 1));
            return out;
        }

        private NbtList floats(double... values) {
            NbtList list = new NbtList();
            for (double v : values) list.add(NbtFloat.of((float) v));
            return list;
        }
    }

    Prop prop(String block, double x, double y, double z, double sx, double sy, double sz) {
        return new Prop(block, new Vec3d(x, y, z), sx, sy, sz);
    }

    /** 分身 (本人の頭と服を着た人形) */
    final class Clone {
        private final ArmorStandEntity stand;
        Vec3d pos;

        Clone(Actor who, Vec3d pos) {
            this.pos = pos;
            Vec3d a = at(pos);
            stand = new ArmorStandEntity(w, a.x, a.y, a.z);
            stand.setNoGravity(true);
            stand.setInvulnerable(true);
            stand.addCommandTag(Skills.DECOY_TAG);
            ItemStack head = new ItemStack(Items.PLAYER_HEAD);
            head.set(DataComponentTypes.PROFILE, new ProfileComponent(who.p.getGameProfile()));
            stand.equipStack(EquipmentSlot.HEAD, head);
            ItemStack coat = new ItemStack(Items.LEATHER_CHESTPLATE);
            coat.set(DataComponentTypes.DYED_COLOR, new DyedColorComponent(who.c.color, true));
            stand.equipStack(EquipmentSlot.CHEST, coat);
            Skills.keepDecoy(stand);
            w.spawnEntity(stand);
            clones.add(this);
        }

        void move(Vec3d target, float yaw) {
            pos = target;
            Vec3d a = at(target);
            stand.refreshPositionAndAngles(a.x, a.y, a.z, baseYaw + yaw, 0);
            stand.setHeadYaw(baseYaw + yaw);
        }

        void remove() {
            Fx.spawn(w, ParticleTypes.POOF, stand.getPos().add(0, 1, 0), 8, 0.2, 0.03);
            Skills.dropDecoy(stand);
            clones.remove(this);
        }
    }

    final List<Clone> clones = new ArrayList<>();

    // ───────── 演出 ─────────

    void fx(SimpleParticleType type, Vec3d local, int color, double size, double turn) {
        Fx.sprite(w, type, at(local), color, size, turn);
    }

    void fx(SimpleParticleType type, double x, double y, double z, int color, double size) {
        fx(type, new Vec3d(x, y, z), color, size, 0);
    }

    void streak(Vec3d from, Vec3d to, int color) {
        for (int k = 0; k <= 14; k++) {
            Vec3d p = from.lerp(to, k / 14.0).add(0, 1, 0);
            if (k % 3 == 0) fx(Particles.GLOW, p, color, 0.6, 0);
            else fx(Particles.SPARK, p, k % 2 == 0 ? 0xFFFFFF : color, 0.4, 0);
        }
    }

    void flash(Vec3d local) {
        Fx.spawn(w, ParticleTypes.FLASH, at(local), 1, 0, 0);
    }

    void boom(Vec3d local, double size, int color) {
        Vec3d p = at(local);
        Fx.sprite(w, Particles.IMPACT, p, 0xFFFFFF, size * 0.45, 0);
        Fx.sprite(w, Particles.IMPACT, p, color, size * 0.75, 0.4);
        Fx.sprite(w, Particles.GLOW, p, 0xFFB030, size * 0.55, 0);
        Fx.sprite(w, Particles.RING, p.add(0, -0.8, 0), 0xFFC040, size, 0);
        Fx.spawn(w, ParticleTypes.EXPLOSION_EMITTER, p, 1, 0, 0);
        Fx.spawn(w, ParticleTypes.FLAME, p, 20, 0.5, 0.2);
        Fx.soundAt(w, p, "entity.generic.explode", 1.2f, (float) (1.4 - Math.min(0.7, size * 0.07)));
    }

    void sound(String id, float volume, float pitch) {
        Fx.soundAt(w, at(0, 1, 3), id, volume, pitch);
    }

    void say(String line, int color) {
        for (Actor a : actors) a.p.sendMessage(Text.literal(line).withColor(color), true);
    }

    /** 2人のカメラを置く。壁があれば手前に寄せる */
    void camera(double x, double y, double z, double lx, double ly, double lz) {
        Vec3d look = at(lx, ly, lz);
        Vec3d cam = at(x, y, z);
        var hit = w.raycast(new RaycastContext(look, cam, RaycastContext.ShapeType.VISUAL, RaycastContext.FluidHandling.NONE, owner));
        cam = hit.getType() == net.minecraft.util.hit.HitResult.Type.MISS ? cam : hit.getPos().lerp(look, 0.08);
        Vec3d d = look.subtract(cam);
        float yaw = yawTo(Vec3d.ZERO, d);
        float pitch = (float) -Math.toDegrees(Math.atan2(d.y, Math.sqrt(d.x * d.x + d.z * d.z)));
        for (Actor a : actors) ServerPlayNetworking.send(a.p, new Net.DuoCam(true, cam.x, cam.y, cam.z, yaw, pitch));
    }

    // ───────── 進行 ─────────

    /** script は毎tick呼ばれる。length tick で幕 */
    void run(int length, IntConsumer script) {
        for (Actor a : actors) {
            BUSY.add(a.p.getUuid());
            a.p.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, length + 40, 4, false, false, false));
            a.face(new Vec3d(a.pos.x, a.pos.y, a.pos.z + 1));
        }
        Tasks.run(age -> {
            t = age + 1;
            boolean ok = actors.stream().allMatch(a -> a.p.isAlive() && !a.p.isDisconnected() && a.p.getServerWorld() == w);
            if (ok && t < length) {
                script.accept(t);
                for (Actor a : actors) a.tick();
                for (Foe f : foes) f.tick();
                return true;
            }
            end();
            return false;
        });
    }

    private void end() {
        for (Actor a : actors) {
            BUSY.remove(a.p.getUuid());
            if (!a.p.isDisconnected()) {
                ServerPlayNetworking.send(a.p, new Net.DuoCam(false, 0, 0, 0, 0, 0));
                // 安全な高さに戻す
                if (a.p.isAlive() && a.p.getServerWorld() == w) {
                    a.p.teleport(w, a.home.x, a.home.y, a.home.z, baseYaw, 0);
                    a.p.fallDistance = 0;
                    a.p.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOW_FALLING, 40, 0, false, false, false));
                }
            }
        }
        for (Prop p : props) p.remove();
        for (Clone c : new ArrayList<>(clones)) c.remove();
    }

    static boolean isActiveProp(Entity e) {
        return PROPS.contains(e);
    }

    static void clear() {
        PROPS.forEach(Entity::discard);
        PROPS.clear();
        BUSY.clear();
    }
}
