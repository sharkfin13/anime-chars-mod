package com.sharkfin.hirechars.client;

import com.sharkfin.hirechars.Particles;
import net.fabricmc.fabric.api.client.particle.v1.FabricSpriteProvider;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.client.particle.BillboardParticle;
import net.minecraft.client.particle.ParticleTextureSheet;
import net.minecraft.client.particle.SpriteBillboardParticle;
import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;

/**
 * 能力の専用パーティクル。
 * サーバーは個数0で送り、速度の3つの値に 色・大きさ・向き(コマ番号)を入れて渡す。
 */
final class HireParticle extends SpriteBillboardParticle {
    enum Kind {
        INK(14), DROP(16), DAB(12), CURSOR(3), WINDOW(3), GEAR(4), GEAR_FLAT(4), BIT(14), CLEAR(32), GLOW(9), SPARK(10), AURA(11), RING(10), SLASH(6), IMPACT(6), METEOR(2), BOX(2);

        final int life;

        Kind(int life) {
            this.life = life;
        }
    }

    private final Kind kind;
    private final SpriteProvider sprites;
    private final float size;
    private final float spin;

    private HireParticle(ClientWorld world, double x, double y, double z, int color, float size, float turn, Kind kind, SpriteProvider sprites) {
        super(world, x, y, z);
        this.kind = kind;
        this.sprites = sprites;
        this.size = size;
        this.scale = size;
        this.maxAge = kind.life;
        this.velocityX = 0;
        this.velocityY = 0;
        this.velocityZ = 0;
        this.collidesWithWorld = false;
        setColor(((color >> 16) & 255) / 255f, ((color >> 8) & 255) / 255f, (color & 255) / 255f);
        boolean rotates = kind == Kind.GEAR || kind == Kind.GEAR_FLAT || kind == Kind.DAB || kind == Kind.INK || kind == Kind.SLASH || kind == Kind.IMPACT || kind == Kind.METEOR || kind == Kind.BOX;
        this.angle = rotates ? turn : 0;
        this.prevAngle = this.angle;
        this.spin = kind == Kind.GEAR || kind == Kind.GEAR_FLAT ? (turn < 0 ? -0.18f : 0.18f) : 0;
        if (kind == Kind.BIT) {
            setSprite(sprites.getSprite(Math.floorMod((int) turn, 4), 3));
        } else {
            setSpriteForAge(sprites);
        }
    }

    @Override
    public void tick() {
        prevPosX = x;
        prevPosY = y;
        prevPosZ = z;
        prevAngle = angle;
        if (++age >= maxAge) {
            markDead();
            return;
        }
        float t = age / (float) maxAge;
        angle += spin;
        switch (kind) {
            case RING -> scale = size * (0.15f + 0.85f * (1f - (1f - t) * (1f - t)));
            case SLASH -> {
                scale = size * (0.85f + t * 0.35f);
                setSpriteForAge(sprites);
            }
            case IMPACT -> {
                scale = size * (0.5f + t * 0.8f);
                setSpriteForAge(sprites);
            }
            case DROP -> y -= age * 0.018;
            case BIT -> y += 0.05;
            case AURA -> {
                y += 0.11;
                scale = size * (1f - t * 0.6f);
                setSpriteForAge(sprites);
            }
            case INK -> scale = size * Math.min(1f, 0.5f + age * 0.25f);
            case GLOW -> scale = size * (1f - t * 0.5f);
            case SPARK -> {
                scale = size * (float) Math.sin(Math.PI * Math.min(1f, t + 0.15f));
                y += 0.02;
            }
            default -> {
            }
        }
        // 長く残る絵は最後にだんだん消える
        if (kind.life > 6 && t > 0.6f) setAlpha(Math.max(0f, (1f - t) / 0.4f));
    }

    /** 床に寝かせる歯車は、カメラに向けずに水平にする */
    @Override
    public BillboardParticle.Rotator getRotator() {
        if (kind == Kind.GEAR_FLAT || kind == Kind.RING) {
            return (quaternion, camera, tickDelta) -> quaternion.rotationX((float) (-Math.PI / 2));
        }
        return super.getRotator();
    }

    @Override
    protected int getBrightness(float tickDelta) {
        return 0xF000F0;
    }

    @Override
    public ParticleTextureSheet getType() {
        return ParticleTextureSheet.PARTICLE_SHEET_TRANSLUCENT;
    }

    static void register() {
        add(Particles.INK, Kind.INK);
        add(Particles.DROP, Kind.DROP);
        add(Particles.DAB, Kind.DAB);
        add(Particles.CURSOR, Kind.CURSOR);
        add(Particles.WINDOW, Kind.WINDOW);
        add(Particles.GEAR, Kind.GEAR);
        add(Particles.GEAR_FLAT, Kind.GEAR_FLAT);
        add(Particles.BIT, Kind.BIT);
        add(Particles.CLEAR, Kind.CLEAR);
        add(Particles.GLOW, Kind.GLOW);
        add(Particles.SPARK, Kind.SPARK);
        add(Particles.AURA, Kind.AURA);
        add(Particles.RING, Kind.RING);
        add(Particles.SLASH, Kind.SLASH);
        add(Particles.IMPACT, Kind.IMPACT);
        add(Particles.METEOR, Kind.METEOR);
        add(Particles.BOX, Kind.BOX);
    }

    private static void add(SimpleParticleType type, Kind kind) {
        ParticleFactoryRegistry.getInstance().register(type, (FabricSpriteProvider sprites) ->
                (parameters, world, x, y, z, color, size, turn) -> {
                    // ヒットと大きな衝撃波は、近くにいると画面がゆれる
                    if (kind == Kind.IMPACT) Shake.add(0.35f, x, y, z);
                    if (kind == Kind.RING && size >= 3) Shake.add(1f, x, y, z);
                    return new HireParticle(world, x, y, z, (int) color, (float) size, (float) turn, kind, sprites);
                });
    }
}
