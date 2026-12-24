package com.sharkfin.hirechars;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.WrittenBookContentComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.MutableText;
import net.minecraft.text.RawFilteredPair;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

/** キャラを決めるコマンド /hire と、コマンドを書いた本 */
public final class CommandBook {
    private static final String GIVEN_TAG = "hirechars_book";
    // 本の紙の上で読める濃い色 (Chara の順)
    private static final int[] INK = {0xC0307A, 0xC03020, 0xA85800, 0x10709A, 0x7030B0};

    static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            LiteralArgumentBuilder<ServerCommandSource> root = CommandManager.literal("hire");
            for (Chara c : Chara.values()) {
                root.then(CommandManager.literal(c.label).executes(context -> {
                    HireChars.select(context.getSource().getPlayerOrThrow(), c);
                    return 1;
                }));
            }
            root.then(CommandManager.literal("本").executes(context -> {
                give(context.getSource().getPlayerOrThrow());
                return 1;
            }));
            root.then(CommandManager.literal("やめる").executes(context -> {
                HireChars.quit(context.getSource().getPlayerOrThrow());
                return 1;
            }));
            dispatcher.register(root);
        });
    }

    /** 初めて入ったときに1冊わたす */
    static void giveOnce(ServerPlayerEntity p) {
        if (p.getCommandTags().contains(GIVEN_TAG)) return;
        give(p);
    }

    static void keepTag(ServerPlayerEntity oldPlayer, ServerPlayerEntity newPlayer) {
        if (oldPlayer.getCommandTags().contains(GIVEN_TAG)) newPlayer.addCommandTag(GIVEN_TAG);
    }

    private static void give(ServerPlayerEntity p) {
        p.addCommandTag(GIVEN_TAG);
        p.giveItemStack(create());
    }

    private static MutableText ink(String text, int color) {
        return Text.literal(text).styled(s -> s.withColor(color));
    }

    /** 押すとコマンドが実行される文字 */
    private static MutableText command(String command, int color) {
        return Text.literal(command).styled(s -> s.withColor(color).withUnderline(true)
                .withClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, command)));
    }

    static ItemStack create() {
        List<RawFilteredPair<Text>> pages = new ArrayList<>();
        MutableText index = ink("キャラコマンド\n", 0x303030).append(ink("押すと変身できる\n\n", 0x606060));
        for (Chara c : Chara.values()) {
            index.append(command("/hire " + c.label, INK[c.ordinal()])).append("\n");
        }
        index.append("\n").append(command("/hire やめる", 0x505050)).append("\n")
                .append(ink("本をもう一冊:\n", 0x606060)).append(command("/hire 本", 0x505050));
        pages.add(RawFilteredPair.of(index));

        pages.add(RawFilteredPair.of(ink("使い方は2通り\n\n", 0x303030)
                .append(ink("①1スキル1キー\nR・G・V・B\n\n", 0x202020))
                .append(ink("②切り替えて発動\nZで選ぶ\nHで発動\nしゃがみ+Zで逆回り\n\n", 0x202020))
                .append(ink("キーは設定の「操作」で変えられる", 0x606060))));

        String[] keys = {"R", "G", "V", "B"};
        for (Chara c : Chara.values()) {
            MutableText page = ink(c.label + "\n", INK[c.ordinal()]).append(ink(c.title + "\n\n", 0x606060));
            for (int i = 0; i < 4; i++) {
                page.append(ink(keys[i] + " " + c.skills[i] + "\n", 0x202020));
            }
            if (c == Chara.CHAISU) page.append(ink("しゃがみ+Rで色変え\n", 0x606060));
            if (c == Chara.HAISE) page.append(ink("R: ↓=しゃがみ ●=右\n↓↓打上 ↓●火 ●●突進\nこの順で必殺コンボ\n", 0x606060));
            page.append("\n").append(command("/hire " + c.label, INK[c.ordinal()]));
            pages.add(RawFilteredPair.of(page));
        }

        ItemStack book = new ItemStack(Items.WRITTEN_BOOK);
        book.set(DataComponentTypes.WRITTEN_BOOK_CONTENT,
                new WrittenBookContentComponent(RawFilteredPair.of("キャラコマンド帳"), "HIRE", 0, pages, true));
        return book;
    }
}
