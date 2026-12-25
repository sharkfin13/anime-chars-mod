package com.sharkfin.hirechars.client;

import com.sharkfin.hirechars.Chara;
import com.sharkfin.hirechars.Net;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class HireCharsClient implements ClientModInitializer {
    private static final String[] KEY_NAMES = {"skill1", "skill2", "skill3", "ult"};
    private static final int[] DEFAULT_KEYS = {GLFW.GLFW_KEY_R, GLFW.GLFW_KEY_G, GLFW.GLFW_KEY_V, GLFW.GLFW_KEY_B};
    private final KeyBinding[] keys = new KeyBinding[4];
    // もう一つの使い方: 切り替えキーでスキルを選んで、発動キーで使う
    private static KeyBinding switchKey;
    private static KeyBinding useKey;
    private static int selected;

    private static int chara = -1;
    private static final int[] cooldown = new int[4];
    private static int cutinChara = -1;
    private static long cutinStart;
    private static final long[] readyAt = new long[4];

    @Override
    public void onInitializeClient() {
        for (int i = 0; i < 4; i++) {
            keys[i] = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.hirechars." + KEY_NAMES[i], InputUtil.Type.KEYSYM, DEFAULT_KEYS[i], "category.hirechars"));
        }
        switchKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.hirechars.switch", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_Z, "category.hirechars"));
        useKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.hirechars.use", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_H, "category.hirechars"));
        SelectScreen.register();
        BowModels.register();
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            CommandInput.tick(client);
            while (switchKey.wasPressed()) {
                if (client.player == null || chara < 0) continue;
                // しゃがみながらだと逆回り
                selected = (selected + (client.player.isSneaking() ? 3 : 1)) % 4;
                client.player.sendMessage(Text.literal("▶ " + Chara.values()[chara].skills[selected]).withColor(Chara.values()[chara].color), true);
            }
            while (useKey.wasPressed()) {
                if (client.player != null && chara >= 0) ClientPlayNetworking.send(new Net.Cast(selected));
            }
            for (int i = 0; i < 4; i++) {
                if (cooldown[i] > 0 && !client.isPaused() && --cooldown[i] == 0) {
                    // また使えるようになった合図
                    readyAt[i] = System.currentTimeMillis();
                    Juice.ready();
                }
                while (keys[i].wasPressed()) {
                    if (client.player == null || chara < 0) continue;
                    ClientPlayNetworking.send(new Net.Cast(i));
                }
            }
        });
        ClientPlayNetworking.registerGlobalReceiver(Net.State.ID, (s, context) -> {
            chara = s.chara();
            cooldown[0] = s.cd1();
            cooldown[1] = s.cd2();
            cooldown[2] = s.cd3();
            cooldown[3] = s.cd4();
        });
        ClientPlayNetworking.registerGlobalReceiver(Net.OpenCopy.ID, (o, context) -> {
            if (o.unused() == 2) CommandInput.start();
            else context.client().setScreen(new SelectScreen(o.unused() == 0));
        });
        ClientPlayNetworking.registerGlobalReceiver(Net.Anim.ID, (a, context) -> {
            Poses.play(a.entity(), a.pose());
            if (a.pose() < 20 && context.player() != null && a.entity() == context.player().getId()) {
                ScreenFx.play(a.pose());
                // 技を出した勢いで視野が広がる
                Juice.kick(a.pose() % 4 == 3 ? 0.22f : 0.1f);
                if (a.pose() % 4 == 3) Juice.flash(0.8f);
            }
        });
        ClientPlayNetworking.registerGlobalReceiver(Net.Hit.ID, (h, context) -> Juice.hit(h));
        ClientPlayNetworking.registerGlobalReceiver(Net.Cutin.ID, (c, context) -> {
            cutinChara = c.chara();
            cutinStart = System.currentTimeMillis();
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
            chara = -1;
            cutinChara = -1;
            ScreenFx.clear();
            Juice.clear();
            CommandInput.clear();
        });
        Poses.register();
        HireParticle.register();
        Updater.register();
        HudRenderCallback.EVENT.register((context, tickCounter) -> render(context));
    }

    private void render(DrawContext ctx) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.options.hudHidden) return;
        Chara[] all = Chara.values();
        int height = ctx.getScaledWindowHeight();
        int width = ctx.getScaledWindowWidth();

        if (chara >= 0 && chara < all.length) {
            Chara c = all[chara];
            int x = 6;
            int y = height - 74;
            ctx.fill(x - 3, y - 14, x + 130, y + 62, 0x90000000);
            String hint = c.label + "  " + switchKey.getBoundKeyLocalizedText().getString() + "=切替 "
                    + useKey.getBoundKeyLocalizedText().getString() + "=発動";
            ctx.drawTextWithShadow(client.textRenderer, hint, x, y - 10, 0xFF000000 | c.color);
            // キー設定を変えても表示が合うようにする
            String[] keyLabels = new String[4];
            for (int i = 0; i < 4; i++) keyLabels[i] = keys[i].getBoundKeyLocalizedText().getString();
            for (int i = 0; i < 4; i++) {
                int row = y + i * 15;
                int total = c.cooldownSeconds[i] * 20;
                int filled = 124 * (total - Math.min(cooldown[i], total)) / total;
                ctx.fill(x, row + 11, x + filled, row + 13, 0xFF000000 | c.color);
                String text = keyLabels[i] + " " + c.skills[i] + (cooldown[i] > 0 ? " " + ((cooldown[i] + 19) / 20) : "");
                if (i == selected) {
                    ctx.fill(x - 3, row - 1, x - 1, row + 13, 0xFF000000 | c.color);
                    text = "▶" + text;
                }
                // 使えるようになった行は一瞬光る
                long since = System.currentTimeMillis() - readyAt[i];
                if (since < 600) ctx.fill(x - 3, row - 1, x + 127, row + 13, ((int) (170 * (1 - since / 600f)) << 24) | c.color);
                ctx.drawTextWithShadow(client.textRenderer, text, x, row + 1, cooldown[i] > 0 ? 0xFF808080 : 0xFFFFE080);
            }
        }

        ScreenFx.render(ctx, width, height);
        Juice.render(ctx, width, height);
        CommandInput.render(ctx, width, height);

        // 奥義のカットイン
        if (cutinChara >= 0 && cutinChara < all.length) {
            long t = System.currentTimeMillis() - cutinStart;
            if (t > 1600) {
                cutinChara = -1;
                return;
            }
            Chara c = all[cutinChara];
            float in = Math.min(1f, t / 200f);
            float out = t > 1300 ? (t - 1300) / 300f : 0f;
            int size = Math.min(128, height / 2);
            int bandY = height / 6;
            int slide = (int) ((1 - in) * -width + out * width);
            ctx.fill(slide, bandY - 6, slide + width, bandY + size + 6, 0xC0000000);
            ctx.fill(slide, bandY - 9, slide + width, bandY - 6, 0xFF000000 | c.color);
            ctx.fill(slide, bandY + size + 6, slide + width, bandY + size + 9, 0xFF000000 | c.color);
            ctx.drawTexture(Identifier.of("hirechars", "textures/gui/cutin_" + c.id + ".png"), slide + 20, bandY, 0f, 0f, size, size, size, size);
            ctx.getMatrices().push();
            ctx.getMatrices().translate(slide + size + 32, bandY + size / 2f - 14, 0);
            ctx.getMatrices().scale(2f, 2f, 1f);
            ctx.drawTextWithShadow(client.textRenderer, c.skills[3], 0, 0, 0xFF000000 | c.color);
            ctx.drawTextWithShadow(client.textRenderer, c.label + " / " + c.title, 0, 14, 0xFFFFE080);
            ctx.getMatrices().pop();
        }
    }
}
