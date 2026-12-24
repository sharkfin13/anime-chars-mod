package com.sharkfin.hirechars.client;

import com.sharkfin.hirechars.Net;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

/** はいせのコマンド入力。しゃがみと右クリックを2回入力する */
final class CommandInput {
    private static final int LIMIT = 40;

    private static int left;
    private static int first = -1;
    private static boolean sneakBefore;
    private static boolean useBefore;

    static void start() {
        MinecraftClient client = MinecraftClient.getInstance();
        left = LIMIT;
        first = -1;
        sneakBefore = client.options.sneakKey.isPressed();
        useBefore = client.options.useKey.isPressed();
    }

    static void clear() {
        left = 0;
    }

    static void tick(MinecraftClient client) {
        if (left <= 0 || client.player == null) return;
        left--;
        boolean sneak = client.options.sneakKey.isPressed();
        boolean use = client.options.useKey.isPressed();
        int input = sneak && !sneakBefore ? 0 : use && !useBefore ? 1 : -1;
        sneakBefore = sneak;
        useBefore = use;
        if (input < 0) return;
        if (first < 0) {
            first = input;
            return;
        }
        left = 0;
        ClientPlayNetworking.send(new Net.Cast(100 + first * 2 + input));
    }

    static void render(DrawContext ctx, int width, int height) {
        if (left <= 0) return;
        var text = MinecraftClient.getInstance().textRenderer;
        int x = width / 2 - 75;
        int y = height / 2 + 20;
        ctx.fill(x, y, x + 150, y + 58, 0xB0000000);
        ctx.fill(x, y, x + 150 * left / LIMIT, y + 3, 0xFFC070FF);
        String typed = first < 0 ? "_ _" : (first == 0 ? "↓ _" : "● _");
        ctx.drawCenteredTextWithShadow(text, "コマンド入力  " + typed, width / 2, y + 8, 0xFFFFE080);
        ctx.drawCenteredTextWithShadow(text, "↓=しゃがみ ●=右クリック", width / 2, y + 21, 0xFFC0C0C0);
        ctx.drawCenteredTextWithShadow(text, "↓↓打ち上げ ↓●火の弾", width / 2, y + 33, 0xFFE0C0FF);
        ctx.drawCenteredTextWithShadow(text, "●●突進  順につなぐと必殺", width / 2, y + 45, 0xFFE0C0FF);
    }
}
