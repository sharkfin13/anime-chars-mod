package com.sharkfin.hirechars.client;

import com.sharkfin.hirechars.Net;
import com.sharkfin.hirechars.ShowData;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.RaycastContext;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleType;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** 書き出した演出をその場に描く */
public final class ShowPlayer {
    private static final String[] SPRITES = {"ink", "drop", "dab", "cursor", "window", "gear", "gear_flat", "bit", "clear",
            "glow", "spark", "aura", "ring", "slash", "impact", "meteor", "box"};
    private static final String[] VANILLA = {"flame", "large_smoke", "smoke", "poof", "explosion", "crit",
            "electric_spark", "firework", "cloud", "end_rod", "happy_villager", "sweep_attack", "flash", "totem_of_undying",
            "enchant", "item_slime", "witch", "squid_ink", "snowflake", "angry_villager"};

    private static final class Playing {
        Net.Play msg;
        ShowData data;
        int age;
    }

    private static final class Streak {
        Vec3d a, b;
        int color;
        float width;
        int age;
    }

    private static final List<Playing> ACTIVE = new ArrayList<>();
    private static final List<Streak> STREAKS = new ArrayList<>();
    private static final Random RANDOM = new Random();

    static void play(Net.Play msg) {
        // 同じ人の同じ演出は入れ替える
        ACTIVE.removeIf(a -> a.msg.entity() == msg.entity() && a.msg.name().equals(msg.name()));
        Playing playing = new Playing();
        playing.msg = msg;
        playing.data = ShowData.get(msg.name());
        ACTIVE.add(playing);
        perspective(MinecraftClient.getInstance());
        emit(playing);
        drive(MinecraftClient.getInstance(), playing);
    }

    static void clear() {
        ACTIVE.clear();
        STREAKS.clear();
        releaseCamera();
    }

    static void register() {
        WorldRenderEvents.AFTER_ENTITIES.register(ShowPlayer::render);
    }

    static void tick(MinecraftClient client) {
        if (client.world == null) {
            clear();
            return;
        }
        if (client.isPaused()) return;
        perspective(client);
        STREAKS.removeIf(s -> ++s.age >= 7);
        for (int i = ACTIVE.size() - 1; i >= 0; i--) {
            Playing p = ACTIVE.get(i);
            p.age++;
            if (p.msg.from() + p.age >= p.msg.to()) ACTIVE.remove(i);
            else {
                emit(p);
                drive(client, p);
                face(client, p);
            }
        }
    }

    /** 自分の演出なら、次のコマの位置へ向かう速度を毎tick入れる。いちばん新しい演出だけが動かす */
    private static void drive(MinecraftClient client, Playing p) {
        if (!p.msg.drive() || client.player == null || p.msg.entity() != client.player.getId()) return;
        for (int i = ACTIVE.indexOf(p) + 1; i < ACTIVE.size(); i++) {
            Net.Play other = ACTIVE.get(i).msg;
            if (other.drive() && other.entity() == p.msg.entity()) return;
        }
        int next = p.msg.from() + p.age + 1;
        Vec3d v = Vec3d.ZERO;
        if (next < p.msg.to() && next < p.data.frames.length) {
            ShowData.Frame f = p.data.frames[next];
            v = at(p, new Vec3d(p.msg.x(), p.msg.y(), p.msg.z()), f.mx, f.my, f.mz).subtract(client.player.getPos());
            if (v.length() > 3) v = v.normalize().multiply(3);
        }
        client.player.setVelocity(v);
    }

    /** 移動する演出では、体の向きも演出に合わせる (カメラは回さない) */
    private static void face(MinecraftClient client, Playing p) {
        if (p.msg.name().startsWith("4_0") || !(client.world.getEntityById(p.msg.entity()) instanceof LivingEntity e)) return;
        if (p.msg.drive()) e.limbAnimator.setSpeed(0);
        float yaw = p.msg.yaw() + frame(p).yaw;
        e.bodyYaw = yaw;
        e.headYaw = yaw;
    }

    /** 残像だけを見せる演出の間は、本人を装備や持ち物ごと描かない */
    public static boolean hides(int entity) {
        for (Playing p : ACTIVE) {
            if (p.msg.entity() == entity && frame(p).alpha < 0.5f) return true;
        }
        return false;
    }

    // ───── 演出カメラ (プレビューと同じ視点) ─────
    static boolean cameraEnabled = true;
    private static Perspective before;
    private static float blend;
    private static Vec3d smoothPos, smoothLook;
    private static long lastNanos;

    /** 自分のいちばん新しい演出。コマンド入力の短い技はねらいがずれるので除く */
    private static Playing cameraShow(MinecraftClient client) {
        if (!cameraEnabled || client.player == null || DuoCamera.active()) return null;
        for (int i = ACTIVE.size() - 1; i >= 0; i--) {
            Playing p = ACTIVE.get(i);
            if (p.msg.entity() == client.player.getId() && !p.msg.name().startsWith("4_0")) return p;
        }
        return null;
    }

    private static void perspective(MinecraftClient client) {
        if (cameraShow(client) != null) {
            if (before == null) {
                before = client.options.getPerspective();
                client.options.setPerspective(Perspective.THIRD_PERSON_BACK);
                blend = 0;
                lastNanos = System.nanoTime();
            }
        } else if (before != null && blend <= 0) {
            releaseCamera();
        }
    }

    static void releaseCamera() {
        if (before == null) return;
        MinecraftClient.getInstance().options.setPerspective(before);
        before = null;
        blend = 0;
    }

    /** カメラの置き場所 */
    public record View(Vec3d pos, float yaw, float pitch) {
    }

    /** ふつうの視点から演出の視点へなめらかに寄せる。演出カメラを使わないときは null */
    public static View camera(Vec3d normal, float yaw, float pitch, float delta) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (before == null || client.world == null || client.player == null) return null;
        long now = System.nanoTime();
        float dt = (float) Math.min(0.1, (now - lastNanos) / 1.0e9);
        lastNanos = now;
        Playing p = cameraShow(client);
        if (p != null) {
            ShowData.Frame f = frame(p);
            ShowData.Frame g = p.data.frames[Math.min(p.msg.from() + p.age + 1, Math.min(p.msg.to(), p.data.frames.length) - 1)];
            Vec3d base;
            if (p.msg.drive()) {
                base = new Vec3d(p.msg.x(), p.msg.y(), p.msg.z());
            } else {
                // 本人がゲームの物理で飛ぶ技は、本人について行く
                base = client.player.getLerpedPos(delta);
                if (p.msg.follow()) base = base.subtract(ShowData.turn(f.mx, f.my, f.mz, p.msg.yaw()));
            }
            Vec3d shift = offset(p).multiply(ShowData.weight(f.lookZ, p.msg.anchorZ()));
            Vec3d pos = base.add(shift).add(ShowData.turn(MathHelper.lerp(delta, f.camX, g.camX),
                    MathHelper.lerp(delta, f.camY, g.camY), MathHelper.lerp(delta, f.camZ, g.camZ), p.msg.yaw()));
            Vec3d look = base.add(shift).add(ShowData.turn(MathHelper.lerp(delta, f.lookX, g.lookX),
                    MathHelper.lerp(delta, f.lookY, g.lookY), MathHelper.lerp(delta, f.lookZ, g.lookZ), p.msg.yaw()));
            float k = blend <= 0 ? 1 : Math.min(1, dt * 14);
            smoothPos = blend <= 0 ? pos : smoothPos.lerp(pos, k);
            smoothLook = blend <= 0 ? look : smoothLook.lerp(look, k);
            blend = Math.min(1, Math.max(blend, 0.01f) + dt * 4);
        } else {
            blend = Math.max(0, blend - dt * 4);
        }
        if (blend <= 0 || smoothPos == null) return null;
        Vec3d pos = smoothPos;
        // 壁の中にカメラが入らないようにする
        BlockHitResult wall = client.world.raycast(new RaycastContext(smoothLook, pos,
                RaycastContext.ShapeType.VISUAL, RaycastContext.FluidHandling.NONE, client.player));
        if (wall.getType() != HitResult.Type.MISS) pos = wall.getPos().lerp(smoothLook, 0.08);
        Vec3d dir = smoothLook.subtract(pos);
        float wantYaw = (float) Math.toDegrees(Math.atan2(-dir.x, dir.z));
        float wantPitch = (float) -Math.toDegrees(Math.atan2(dir.y, Math.hypot(dir.x, dir.z)));
        float e = blend * blend * (3 - 2 * blend);
        return new View(normal.lerp(pos, e), yaw + MathHelper.wrapDegrees(wantYaw - yaw) * e, pitch + (wantPitch - pitch) * e);
    }

    private static ShowData.Frame frame(Playing p) {
        return p.data.frames[p.msg.from() + p.age];
    }

    /** 演出の原点。ついて動く演出は、使った人の今の場所から逆算する */
    private static Vec3d origin(Playing p, float delta) {
        if (p.msg.follow()) {
            ClientWorld world = MinecraftClient.getInstance().world;
            Entity e = world == null ? null : world.getEntityById(p.msg.entity());
            if (e != null) {
                ShowData.Frame f = frame(p);
                return e.getLerpedPos(delta).subtract(ShowData.turn(f.mx, f.my, f.mz, p.msg.yaw()));
            }
        }
        return new Vec3d(p.msg.x(), p.msg.y(), p.msg.z());
    }

    private static Vec3d offset(Playing p) {
        return new Vec3d(p.msg.dx(), p.msg.dy(), p.msg.dz());
    }

    private static Vec3d at(Playing p, Vec3d origin, double x, double y, double z) {
        return origin.add(ShowData.turn(x, y, z, p.msg.yaw()))
                .add(offset(p).multiply(ShowData.weight(z, p.msg.anchorZ())));
    }

    private static void emit(Playing p) {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientWorld world = client.world;
        if (world == null) return;
        ShowData.Frame f = frame(p);
        Vec3d origin = origin(p, 1);
        float[] s = f.sprites;
        for (int o = 0; o < s.length; o += 7) {
            ParticleType<?> type = Registries.PARTICLE_TYPE.get(Identifier.of("hirechars", SPRITES[(int) s[o]]));
            if (!(type instanceof SimpleParticleType simple)) continue;
            Vec3d v = at(p, origin, s[o + 1], s[o + 2], s[o + 3]);
            world.addParticle(simple, true, v.x, v.y, v.z, (int) s[o + 4], s[o + 5], s[o + 6]);
        }
        float[] a = f.spawns;
        for (int o = 0; o < a.length; o += 8) {
            ParticleEffect effect;
            if ((int) a[o] == 255) {
                int c = (int) a[o + 1];
                effect = new DustParticleEffect(new Vector3f((c >> 16 & 255) / 255f, (c >> 8 & 255) / 255f, (c & 255) / 255f),
                        Math.max(0.3f, Math.min(4f, a[o + 2])));
            } else {
                ParticleType<?> type = Registries.PARTICLE_TYPE.get(Identifier.ofVanilla(VANILLA[(int) a[o]]));
                if (!(type instanceof SimpleParticleType simple)) continue;
                effect = simple;
            }
            Vec3d v = at(p, origin, a[o + 3], a[o + 4], a[o + 5]);
            float spread = a[o + 7], speed = f.speeds[o / 8];
            for (int i = 0; i < Math.min((int) a[o] == 1 ? 5 : 40, (int) a[o + 6]); i++) {
                world.addParticle(effect, true, v.x + rnd(spread), v.y + rnd(spread), v.z + rnd(spread),
                        rnd(speed), rnd(speed), rnd(speed));
            }
        }
        float[] l = f.streaks;
        for (int o = 0; o < l.length; o += 8) {
            Streak streak = new Streak();
            streak.a = at(p, origin, l[o], l[o + 1], l[o + 2]);
            streak.b = at(p, origin, l[o + 3], l[o + 4], l[o + 5]);
            streak.color = (int) l[o + 6];
            streak.width = l[o + 7] / 100f;
            STREAKS.add(streak);
        }
        boolean own = client.player != null && p.msg.entity() == client.player.getId();
        if (f.shake > 0.05f) {
            Vec3d v = own ? client.gameRenderer.getCamera().getPos() : at(p, origin, p.data.cx, 0, p.data.cz);
            Shake.add(f.shake * 0.45f, v.x, v.y, v.z);
        }
    }

    private static double rnd(float range) {
        return (RANDOM.nextFloat() * 2 - 1) * range;
    }

    private static void render(WorldRenderContext context) {
        if (ACTIVE.isEmpty() && STREAKS.isEmpty() || context.consumers() == null) return;
        MatrixStack matrices = context.matrixStack();
        Vec3d camera = context.camera().getPos();
        float delta = context.tickCounter().getTickDelta(false);
        matrices.push();
        matrices.translate(-camera.x, -camera.y, -camera.z);
        Matrix4f m = matrices.peek().getPositionMatrix();
        VertexConsumer out = context.consumers().getBuffer(RenderLayer.getDebugQuads());
        for (Playing p : ACTIVE) {
            ShowData.Frame f = frame(p);
            Vec3d origin = origin(p, delta);
            double r = Math.toRadians(p.msg.yaw()), cos = Math.cos(r), sin = Math.sin(r);
            for (int q = 0; q < f.colors.length; q++) {
                int o = q * 12;
                // 形がゆがまないように、1枚ごとに同じ量だけ的の方へずらす
                double mid = (f.quads[o + 2] + f.quads[o + 8]) / 2;
                double w = ShowData.weight(mid, p.msg.anchorZ());
                double bx = origin.x + p.msg.dx() * w, by = origin.y + p.msg.dy() * w, bz = origin.z + p.msg.dz() * w;
                for (int k = 0; k < 12; k += 3) {
                    double x = f.quads[o + k], y = f.quads[o + k + 1], z = f.quads[o + k + 2];
                    out.vertex(m, (float) (bx + x * cos - z * sin), (float) (by + y), (float) (bz + x * sin + z * cos))
                            .color(f.colors[q]);
                }
            }
        }
        for (Streak s : STREAKS) {
            float fade = 1 - (s.age + delta) / 7f;
            if (fade <= 0) continue;
            Vec3d dir = s.b.subtract(s.a);
            Vec3d side = dir.crossProduct(s.a.lerp(s.b, 0.5).subtract(camera)).normalize().multiply(s.width * fade);
            ribbon(out, m, s.a, s.b, side, (int) (170 * fade) << 24 | s.color);
            ribbon(out, m, s.a, s.b, side.multiply(0.35), (int) (255 * fade) << 24 | 0xFFFFFF);
        }
        matrices.pop();
    }

    private static void ribbon(VertexConsumer out, Matrix4f m, Vec3d a, Vec3d b, Vec3d side, int color) {
        // 根元は細く、先は太く
        vertex(out, m, a.add(side.multiply(0.1)), color);
        vertex(out, m, b.add(side), color);
        vertex(out, m, b.subtract(side), color);
        vertex(out, m, a.subtract(side.multiply(0.1)), color);
    }

    private static void vertex(VertexConsumer out, Matrix4f m, Vec3d v, int color) {
        out.vertex(m, (float) v.x, (float) v.y, (float) v.z).color(color);
    }

    /** 自分の演出の画面効果 (暗転・光・集中線・乱れ) */
    static void hud(DrawContext ctx, int width, int height) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;
        float dark = 0, flash = 0, lines = 0, glitch = 0;
        for (Playing p : ACTIVE) {
            if (p.msg.entity() != client.player.getId()) continue;
            ShowData.Frame f = frame(p);
            dark = Math.max(dark, f.dark);
            flash = Math.max(flash, f.flash);
            lines = Math.max(lines, f.lines);
            glitch = Math.max(glitch, f.glitch);
        }
        if (dark > 0) ctx.fill(0, 0, width, height, (int) (dark * 190) << 24 | 0x04040C);
        if (lines > 0) {
            MatrixStack matrices = ctx.getMatrices();
            Random random = new Random(client.world.getTime());
            for (int i = 0; i < 46; i++) {
                matrices.push();
                matrices.translate(width / 2f, height / 2f, 0);
                matrices.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_Z.rotationDegrees(i * 7.8f + random.nextFloat() * 7));
                int start = (int) (Math.min(width, height) * (0.38f + random.nextFloat() * 0.2f));
                ctx.fill(start, 0, width, 1 + random.nextInt(2), (int) (lines * 150) << 24 | 0xFFFFD0);
                matrices.pop();
            }
        }
        if (glitch > 0) {
            for (int i = 0; i < 14 * glitch; i++) {
                int y = RANDOM.nextInt(height), x = RANDOM.nextInt(width);
                ctx.fill(x, y, x + 20 + RANDOM.nextInt(160), y + 1 + RANDOM.nextInt(5), i % 2 == 0 ? 0x66FF40C0 : 0x6640F0FF);
            }
        }
        if (flash > 0) ctx.fill(0, 0, width, height, (int) (Math.min(1, flash) * 150) << 24 | 0xFFFFFF);
    }
}
