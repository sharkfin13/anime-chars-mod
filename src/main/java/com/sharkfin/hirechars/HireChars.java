package com.sharkfin.hirechars;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityCombatEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Identifier;
import net.minecraft.util.TypedActionResult;
import net.minecraft.item.FlintAndSteelItem;
import net.minecraft.item.FireChargeItem;
import net.minecraft.item.BucketItem;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;

import net.minecraft.util.math.Vec3d;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class HireChars implements ModInitializer {
    private static final Map<String, long[]> COOLDOWNS = new HashMap<>();

    @Override
    public void onInitialize() {
        Net.register();
        Gear.register();
        Particles.register();
        CommandBook.register();
        Registry.register(Registries.ITEM_GROUP, Identifier.of("hirechars", "main"), FabricItemGroup.builder()
                .displayName(Text.translatable("itemGroup.hirechars"))
                .icon(CommandBook::create)
                .entries((context, entries) -> {
                    entries.add(CommandBook.create());
                    for (Gear g : Gear.values()) entries.add(g.item());
                })
                .build());

        ServerPlayNetworking.registerGlobalReceiver(Net.Cast.ID, (payload, context) -> cast(context.player(), payload.slot()));
        ServerPlayNetworking.registerGlobalReceiver(Net.Select.ID, (payload, context) -> select(context.player(), payload.ids()));
        ServerPlayNetworking.registerGlobalReceiver(Net.CopySelect.ID, (payload, context) -> {
            ServerPlayerEntity p = context.player();
            if (charaOf(p) == Chara.CHAISU && p.isAlive() && !p.isSpectator()) Clipboard.copy(p, payload.ids());
        });
        // 専用部屋では水・溶岩・火も置けない (ブロックは BlockItemMixin)
        UseItemCallback.EVENT.register((player, world, hand) -> {
            ItemStack stack = player.getStackInHand(hand);
            return world.getRegistryKey() == Room.KEY && stack.getItem() instanceof BucketItem
                    ? TypedActionResult.fail(stack) : TypedActionResult.pass(stack);
        });
        UseBlockCallback.EVENT.register((player, world, hand, hit) -> {
            Item item = player.getStackInHand(hand).getItem();
            return world.getRegistryKey() == Room.KEY && (item instanceof FlintAndSteelItem || item instanceof FireChargeItem)
                    ? ActionResult.FAIL : ActionResult.PASS;
        });
        // 専用部屋の壁や床は壊せない
        PlayerBlockBreakEvents.BEFORE.register((world, player, pos, state, blockEntity) ->
                world.getRegistryKey() != Room.KEY || player.isCreative());
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            CommandBook.giveOnce(handler.getPlayer());
            sync(handler.getPlayer());
        });
        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> {
            Chara c = charaOf(oldPlayer);
            if (c != null) newPlayer.addCommandTag(c.tag());
            CommandBook.keepTag(oldPlayer, newPlayer);
            sync(newPlayer);
        });

        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> DUO_SHOWN.remove(handler.getPlayer().getUuid()));
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            Tasks.tick();
            if (server.getTicks() % 4 == 0) server.getPlayerManager().getPlayerList().forEach(HireChars::duoState);
            for (ServerPlayerEntity p : List.copyOf(server.getPlayerManager().getPlayerList())) {
                passive(p);
                Room.tick(p);
                Gear.wear(p);
            }
        });
        ServerLifecycleEvents.SERVER_STOPPING.register(server -> {
            Skills.removeAllDecoys();
            Stage.clear();
            DUO_SHOWN.clear();
            Tasks.clear();
            Shows.clear();
            Clipboard.clear();
            COOLDOWNS.clear();
            COMMAND_WINDOW.clear();
            COMBOS.clear();
        });
        // 取り残された分身は読み込み時に消す
        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (entity.getCommandTags().contains(Skills.DECOY_TAG) && !Skills.isActiveDecoy(entity)) {
                Tasks.later(1, entity::discard);
            }
        });
        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (entity.getCommandTags().contains(Clipboard.TAG) && !Clipboard.isActive(entity)) {
                Tasks.later(1, entity::discard);
            }
        });
        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (entity.getCommandTags().contains(Stage.PROP_TAG) && !Stage.isActiveProp(entity)) {
                Tasks.later(1, entity::discard);
            }
        });
        UseEntityCallback.EVENT.register((player, world, hand, entity, hit) ->
                entity.getCommandTags().contains(Skills.DECOY_TAG) ? ActionResult.FAIL : ActionResult.PASS);

        // ヒレは爆発に慣れている
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((entity, source, amount) ->
                !(entity instanceof ServerPlayerEntity p && charaOf(p) == Chara.HAIME && source.isIn(DamageTypeTags.IS_EXPLOSION)));

        ServerEntityCombatEvents.AFTER_KILLED_OTHER_ENTITY.register((world, entity, killed) -> {
            if (!(entity instanceof ServerPlayerEntity p)) return;
            Chara c = charaOf(p);
            if (c == Chara.CHAISU && world.random.nextFloat() < 0.15f) {
                world.spawnEntity(new ItemEntity(world, killed.getX(), killed.getY() + 0.5, killed.getZ(), new ItemStack(Items.EMERALD)));
            }
            if (c == Chara.HAISE) p.addExperience(3);
        });
    }

    private static void passive(ServerPlayerEntity p) {
        Chara c = charaOf(p);
        if (c == Chara.HAM && p.isSprinting()) {
            p.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 10, 0, false, false, false));
        }
        if (c == Chara.GIN && p.isSneaking()) {
            p.addStatusEffect(new StatusEffectInstance(StatusEffects.INVISIBILITY, 10, 0, false, false, false));
        }
    }

    public static Chara charaOf(ServerPlayerEntity p) {
        for (Chara c : Chara.values()) {
            if (p.getCommandTags().contains(c.tag())) return c;
        }
        return null;
    }

    public static void select(ServerPlayerEntity p, Chara chara) {
        for (Chara c : Chara.values()) p.removeCommandTag(c.tag());
        p.addCommandTag(chara.tag());
        p.sendMessage(Text.literal("【" + chara.label + "】" + chara.title + " になった! R・G・V・B、または Z で選んで H で能力").withColor(chara.color), false);
        Fx.sound(p, "block.beacon.activate", 1f, 1.6f);
        Fx.burst(p.getServerWorld(), p.getPos().add(0, 1, 0), chara.color, 60, 0.6);
        sync(p);
    }

    public static void quit(ServerPlayerEntity p) {
        for (Chara c : Chara.values()) p.removeCommandTag(c.tag());
        p.sendMessage(Text.literal("キャラをやめた").withColor(0xAAAAAA), false);
        sync(p);
    }

    private static long[] cooldowns(UUID uuid, Chara c) {
        return COOLDOWNS.computeIfAbsent(uuid + c.id, k -> new long[4]);
    }

    private static void sync(ServerPlayerEntity p) {
        Chara c = charaOf(p);
        int[] left = new int[4];
        if (c != null) {
            long now = p.server.getTicks();
            long[] ready = cooldowns(p.getUuid(), c);
            for (int i = 0; i < 4; i++) left[i] = (int) Math.max(0, ready[i] - now);
        }
        ServerPlayNetworking.send(p, new Net.State(c == null ? -1 : c.ordinal(), left[0], left[1], left[2], left[3]));
    }

    private static void select(ServerPlayerEntity p, List<Integer> ids) {
        Chara c = charaOf(p);
        if (c != Chara.CHAISU || !p.isAlive() || p.isSpectator()) return;
        long now = p.server.getTicks();
        long[] ready = cooldowns(p.getUuid(), c);
        // 専用部屋の中ではすぐ使える
        boolean inRoom = p.getWorld().getRegistryKey() == Room.KEY;
        if (!inRoom && ready[1] > now) return;
        Vec3d center = Room.center(p, ids);
        if (!Room.select(p, ids)) return;
        Shows.play(p, c, "0_1", Shows.opt().target(center).slice(0, 46));
        if (!inRoom) ready[1] = now + c.cooldownSeconds[1] * 20L;
        sync(p);
    }

    private static final java.util.Map<UUID, Long> COMMAND_WINDOW = new java.util.HashMap<>();

    private static void command(ServerPlayerEntity p, Chara c, int code) {
        if (Stage.BUSY.contains(p.getUuid())) return;
        Long until = COMMAND_WINDOW.remove(p.getUuid());
        long now = p.server.getTicks();
        if (c != Chara.HAISE || until == null || until < now || code < 0 || code > 3 || !p.isAlive() || p.isSpectator()) return;
        long[] ready = cooldowns(p.getUuid(), c);
        if (ready[0] > now) return;
        Combo combo = COMBOS.get(p.getUuid());
        boolean linked = combo != null && combo.until >= now && combo.last != code;
        int count = linked ? combo.count + 1 : 1;
        // 打ち上げ → 火の弾 → 突進 の順につなぐと必殺
        boolean finisher = linked && code == 3 && combo.last == 1 && combo.before == 0;
        // 同じ技の連打はコンボにならず、待ち時間も長い
        boolean repeated = combo != null && combo.until >= now && combo.last == code;
        if (!Skills.command(p, code, 1f + 0.25f * (Math.min(count, 5) - 1), count > 1)) {
            COMBOS.remove(p.getUuid());
            return;
        }
        Cast.command(p, code, finisher);
        if (finisher) {
            Skills.finisher(p);
            COMBOS.remove(p.getUuid());
            ready[0] = now + 100;
        } else if (count >= 5) {
            p.sendMessage(Text.literal("5 COMBO!! MAX").withColor(0xFFD030), true);
            COMBOS.remove(p.getUuid());
            ready[0] = now + 100;
        } else {
            COMBOS.put(p.getUuid(), new Combo(count, code, linked ? combo.last : -1, now + 100));
            if (count > 1) p.sendMessage(Text.literal(count + " COMBO!").withColor(0x30F0FF), true);
            ready[0] = now + (repeated ? c.cooldownSeconds[0] * 20L : 10);
        }
        sync(p);
    }

    /** コンボの状態。last は直前の技、before はその前の技 */
    private record Combo(int count, int last, int before, long until) {
    }

    private static final java.util.Map<UUID, Combo> COMBOS = new java.util.HashMap<>();

    /** 連携奥義が出せる距離 */
    private static final double DUO_RANGE = 2.5;
    private static final java.util.Map<UUID, Long> DUO_SHOWN = new java.util.HashMap<>();

    /** すぐそばにいる、別のキャラの仲間 */
    private static ServerPlayerEntity partner(ServerPlayerEntity p, Chara c) {
        if (c == null || !p.isAlive() || p.isSpectator() || Stage.BUSY.contains(p.getUuid())) return null;
        ServerPlayerEntity best = null;
        for (ServerPlayerEntity o : p.getServerWorld().getPlayers()) {
            if (o == p || !o.isAlive() || o.isSpectator() || Stage.BUSY.contains(o.getUuid())) continue;
            Chara other = charaOf(o);
            if (other == null || Duo.of(c, other) == null || o.squaredDistanceTo(p) > DUO_RANGE * DUO_RANGE) continue;
            if (best == null || o.squaredDistanceTo(p) < best.squaredDistanceTo(p)) best = o;
        }
        return best;
    }

    /** 2人の奥義が両方使えるまでの残りtick */
    private static int duoWait(ServerPlayerEntity p, Chara c, ServerPlayerEntity o) {
        long now = p.server.getTicks();
        long ready = Math.max(cooldowns(p.getUuid(), c)[3], cooldowns(o.getUuid(), charaOf(o))[3]);
        return (int) Math.max(0, ready - now);
    }

    /** 技の一覧に連携奥義を出すかどうかを画面に知らせる */
    private static void duoState(ServerPlayerEntity p) {
        Chara c = charaOf(p);
        ServerPlayerEntity o = partner(p, c);
        int id = o == null ? -1 : Duo.of(c, charaOf(o)).ordinal();
        int wait = o == null ? 0 : duoWait(p, c, o);
        // 変わったときだけ送る (待ち時間は画面側でも数える)
        long key = o == null ? -1 : id * 100000L + (p.server.getTicks() + wait) / 20;
        Long old = DUO_SHOWN.put(p.getUuid(), key);
        if (old == null || old != key) ServerPlayNetworking.send(p, new Net.DuoState(id, wait));
    }

    private static void duo(ServerPlayerEntity p, Chara c) {
        ServerPlayerEntity o = partner(p, c);
        if (o == null) {
            p.sendMessage(Text.literal("連携できる仲間が近くにいない").withColor(0xFFAA00), true);
            return;
        }
        int wait = duoWait(p, c, o);
        if (wait > 0) {
            p.sendMessage(Text.literal("2人の奥義がそろうまで あと" + (wait + 19) / 20 + "秒").withColor(0xFFAA00), true);
            return;
        }
        Chara other = charaOf(o);
        Duo duo = Duo.of(c, other);
        if (!DuoShow.start(duo, p, o)) {
            p.sendMessage(Text.literal("ねらう相手がいない").withColor(0xFFAA00), true);
            return;
        }
        long now = p.server.getTicks();
        cooldowns(p.getUuid(), c)[3] = now + c.cooldownSeconds[3] * 20L;
        cooldowns(o.getUuid(), other)[3] = now + other.cooldownSeconds[3] * 20L;
        for (ServerPlayerEntity each : List.of(p, o)) {
            each.sendMessage(Text.literal("≪ 連携奥義 " + duo.label + " ≫").withColor(c.color), true);
            sync(each);
        }
    }

    private static void cast(ServerPlayerEntity p, int slot) {
        Chara c = charaOf(p);
        // 連携奥義の演出中はほかの技を出せない
        if (Stage.BUSY.contains(p.getUuid())) return;
        if (slot == 4) {
            duo(p, c);
            return;
        }
        // コマンド入力の結果 (100 + 入力の番号)
        if (slot >= 100) {
            command(p, c, slot - 100);
            return;
        }
        if (c == null || slot < 0 || slot > 3 || !p.isAlive() || p.isSpectator()) return;
        // しゃがみ+Rは色の切り替え
        if (c == Chara.CHAISU && slot == 0 && p.isSneaking()) {
            Palette.next(p);
            return;
        }
        long now = p.server.getTicks();
        long[] ready = cooldowns(p.getUuid(), c);
        // 切り取り: 切り取った相手がいれば前に出す。しゃがみ+Gはいつでも選択画面
        if (c == Chara.CHAISU && slot == 1) {
            if (!p.isSneaking() && Room.release(p)) {
                Shows.play(p, c, "0_1", Shows.opt().slice(56, 100));
                return;
            }
            if (p.getWorld().getRegistryKey() == Room.KEY || ready[slot] <= now) {
                ServerPlayNetworking.send(p, new Net.OpenCopy(1));
            }
            return;
        }
        if (ready[slot] > now) return;
        // コマンド: 入力画面を出して、結果が届いてから発動する
        if (c == Chara.HAISE && slot == 0) {
            COMMAND_WINDOW.put(p.getUuid(), now + 60);
            ServerPlayNetworking.send(p, new Net.OpenCopy(2));
            return;
        }
        if (!Skills.use(p, c, slot)) return;
        Cast.play(p, c, slot);
        ready[slot] = now + c.cooldownSeconds[slot] * 20L;
        p.sendMessage(Text.literal("≪ " + c.skills[slot] + " ≫").withColor(c.color), true);
        if (slot == 3) {
            for (ServerPlayerEntity other : p.getServerWorld().getPlayers()) {
                if (other.squaredDistanceTo(p) < 48 * 48) ServerPlayNetworking.send(other, new Net.Cutin(c.ordinal()));
            }
        }
        sync(p);
    }
}
