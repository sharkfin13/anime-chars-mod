package com.sharkfin.hirechars.client;

import com.mojang.authlib.GameProfile;
import com.sharkfin.hirechars.Net;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.SkinTextures;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerModelPart;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/** 分身: 見えない人形の場所に、本人と同じ姿のプレイヤーを自分の画面だけに出す */
final class Ghosts {
    private static final class Body extends OtherClientPlayerEntity {
        private final UUID owner;

        Body(ClientWorld world, UUID owner) {
            // 名前は空にする (本人と同じUUIDは使えないので、毎回新しく作る)
            super(world, new GameProfile(UUID.randomUUID(), ""));
            this.owner = owner;
        }

        @Override
        public SkinTextures getSkinTextures() {
            MinecraftClient client = MinecraftClient.getInstance();
            PlayerListEntry entry = client.getNetworkHandler() == null ? null : client.getNetworkHandler().getPlayerListEntry(owner);
            return entry == null ? super.getSkinTextures() : entry.getSkinTextures();
        }

        // 帽子や上着の重ね着も出す
        @Override
        public boolean isPartVisible(PlayerModelPart part) {
            return true;
        }

        // 分身には名札を出さない (乗り物に何か乗っている扱いにすると名札が消える)
        @Override
        public boolean hasPassengers() {
            return true;
        }

        // 触れない・狙えない (サーバーにいないので、殴ると切断されてしまう)
        @Override
        public boolean canHit() {
            return false;
        }

        @Override
        public boolean isAttackable() {
            return false;
        }

        @Override
        public boolean isPushable() {
            return false;
        }

        @Override
        public void pushAwayFrom(Entity entity) {
        }

        @Override
        protected void pushAway(Entity entity) {
        }
    }

    private static final class Ghost {
        final UUID owner;
        int pose;
        Body body;
        int age;
        int posed;
        int silent;

        Ghost(UUID owner) {
            this.owner = owner;
        }
    }

    private static final Map<Integer, Ghost> ALL = new HashMap<>();
    private static int nextId = -1000;
    private static ClientWorld world;

    static void show(Net.Ghost packet) {
        Ghost g = ALL.computeIfAbsent(packet.stand(), k -> new Ghost(packet.owner()));
        boolean changed = g.pose != packet.pose();
        g.pose = packet.pose();
        g.silent = 0;
        // 斬る構えは送られるたびに出し直す
        if (g.body != null && (changed || packet.pose() != 29)) play(g);
    }

    private static void play(Ghost g) {
        g.posed = g.age;
        Poses.play(g.body.getId(), g.pose);
    }

    static void tick(MinecraftClient client) {
        if (client.world != world) {
            ALL.clear();
            world = client.world;
        }
        if (world == null || client.isPaused()) return;
        Iterator<Map.Entry<Integer, Ghost>> it = ALL.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, Ghost> e = it.next();
            Ghost g = e.getValue();
            Entity stand = world.getEntityById(e.getKey());
            g.age++;
            g.silent++;
            if (stand == null || stand.isRemoved()) {
                // 人形がまだ届いていないだけかもしれないので、少し待つ
                if (g.body != null || g.silent > 20) {
                    if (g.body != null) world.removeEntity(g.body.getId(), Entity.RemovalReason.DISCARDED);
                    it.remove();
                }
                continue;
            }
            if (g.body == null) {
                g.body = new Body(world, g.owner);
                g.body.setId(nextId--);
                g.body.refreshPositionAndAngles(stand.getX(), stand.getY(), stand.getZ(), stand.getYaw(), 0);
                g.body.setBodyYaw(stand.getYaw());
                g.body.setHeadYaw(stand.getYaw());
                world.addEntity(g.body);
                play(g);
            }
            g.body.setPosition(stand.getPos());
            g.body.setYaw(stand.getYaw());
            g.body.setBodyYaw(stand.getYaw());
            g.body.setHeadYaw(stand.getYaw());
            // 立ち構えは切れる前にかけ直す
            if (g.pose == 29 && g.age - g.posed >= 30) play(g);
        }
    }
}
