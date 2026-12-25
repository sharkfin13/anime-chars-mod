package com.sharkfin.hirechars;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

/** 専用のパーティクル。絵は tools/particles.py で作る */
public final class Particles {
    public static final SimpleParticleType INK = make();
    public static final SimpleParticleType DROP = make();
    public static final SimpleParticleType DAB = make();
    public static final SimpleParticleType CURSOR = make();
    public static final SimpleParticleType WINDOW = make();
    public static final SimpleParticleType GEAR = make();
    public static final SimpleParticleType GEAR_FLAT = make();
    public static final SimpleParticleType BIT = make();
    public static final SimpleParticleType CLEAR = make();
    public static final SimpleParticleType GLOW = make();
    public static final SimpleParticleType SPARK = make();
    public static final SimpleParticleType AURA = make();

    public static final SimpleParticleType RING = make();
    public static final SimpleParticleType SLASH = make();
    public static final SimpleParticleType IMPACT = make();

    public static final SimpleParticleType METEOR = make();

    public static final SimpleParticleType BOX = make();

    private static SimpleParticleType make() {
        return FabricParticleTypes.simple(true);
    }

    static void register() {
        add("ink", INK);
        add("drop", DROP);
        add("dab", DAB);
        add("cursor", CURSOR);
        add("window", WINDOW);
        add("gear", GEAR);
        add("gear_flat", GEAR_FLAT);
        add("bit", BIT);
        add("clear", CLEAR);
        add("glow", GLOW);
        add("spark", SPARK);
        add("aura", AURA);
        add("ring", RING);
        add("slash", SLASH);
        add("impact", IMPACT);
        add("meteor", METEOR);
        add("box", BOX);
    }

    private static void add(String name, SimpleParticleType type) {
        Registry.register(Registries.PARTICLE_TYPE, Identifier.of("hirechars", name), type);
    }
}
