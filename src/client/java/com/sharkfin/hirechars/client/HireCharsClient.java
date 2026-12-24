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
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import org.lwjgl.glfw.GLFW;

public class HireCharsClient implements ClientModInitializer {
    private static final String[] KEY_NAMES = {"skill1", "skill2", "skill3", "ult"};
    private static final int[] DEFAULT_KEYS = {GLFW.GLFW_KEY_R, GLFW.GLFW_KEY_G, GLFW.GLFW_KEY_V, GLFW.GLFW_KEY_B};
    private final KeyBinding[] keys = new KeyBinding[4];

    private static int chara = -1;
    private static final int[] cooldown = new int[4];
    private static int cutinChara = -1;
    private static long cutinStart;
    private static long flashStart;
    private static int flashColor;
    private static boolean flashBig;

    @Override
    public void onInitializeClient() {
        for (int i = 0; i < 4; i++) {
            keys[i] = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.hirechars." + KEY_NAMES[i], InputUtil.Type.KEYSYM, DEFAULT_KEYS[i], "category.hirechars"));
        }
        SelectScreen.register();
        BowModels.register();
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            for (int i = 0; i < 4; i++) {
                if (cooldown[i] > 0 && !client.isPaused()) cooldown[i]--;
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
        ClientPlayNetworking.registerGlobalReceiver(Net.OpenCopy.ID, (o, context) -> context.client().setScreen(new SelectScreen(o.unused() == 0)));
        ClientPlayNetworking.registerGlobalReceiver(Net.Anim.ID, (a, context) -> {
            Poses.play(a.entity(), a.pose());
            if (context.player() != null && a.entity() == context.player().getId() && a.chara() >= 0 && a.chara() < Chara.values().length) {
                flashColor = Chara.values()[a.chara()].color;
                flashBig = a.pose() == 3;
                flashStart = System.currentTimeMillis();
            }
        });
        ClientPlayNetworking.registerGlobalReceiver(Net.Cutin.ID, (c, context) -> {
            cutinChara = c.chara();
            cutinStart = System.currentTimeMillis();
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
            chara = -1;
            cutinChara = -1;
            Poses.clear();
        });
        HudRenderCallback.EVENT.register((context, tickCounter) -> render(context));
    }

    /** 画面のふちの光。奥義は集中線も出る */
    private static void flash(DrawContext ctx, int width, int height) {
        long t = System.currentTimeMillis() - flashStart;
        long length = flashBig ? 1400 : 350;
        if (t >= length) return;
        float left = 1f - t / (float) length;
        for (int i = 0; i < 10; i++) {
            int color = ((int) (left * (110 - i * 11)) << 24) | flashColor;
            int d = i * 3;
            ctx.fill(d, d, width - d, d + 3, color);
            ctx.fill(d, height - d - 3, width - d, height - d, color);
            ctx.fill(d, d + 3, d + 3, height - d - 3, color);
            ctx.fill(width - d - 3, d + 3, width - d, height - d - 3, color);
        }
        if (!flashBig) return;
        float radius = (float) Math.hypot(width, height) / 2f;
        for (int i = 0; i < 48; i++) {
            float jitter = ((i * 37 + (int) (t / 60)) % 11) / 11f;
            ctx.getMatrices().push();
            ctx.getMatrices().translate(width / 2f, height / 2f, 0);
            ctx.getMatrices().multiply(RotationAxis.POSITIVE_Z.rotationDegrees(i * 7.5f + jitter * 5f));
            int from = (int) (radius * (0.55f + jitter * 0.25f));
            int color = ((int) (left * 150) << 24) | (i % 3 == 0 ? 0xFFF0C0 : flashColor);
            ctx.fill(from, 0, (int) radius + 10, 1 + i % 2, color);
            ctx.getMatrices().pop();
        }
    }

    private static void render(DrawContext ctx) {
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
            ctx.drawTextWithShadow(client.textRenderer, c.label, x, y - 10, 0xFF000000 | c.color);
            String[] keyLabels = {"R", "G", "V", "B"};
            for (int i = 0; i < 4; i++) {
                int row = y + i * 15;
                int total = c.cooldownSeconds[i] * 20;
                int filled = 124 * (total - Math.min(cooldown[i], total)) / total;
                ctx.fill(x, row + 11, x + filled, row + 13, 0xFF000000 | c.color);
                String text = keyLabels[i] + " " + c.skills[i] + (cooldown[i] > 0 ? " " + ((cooldown[i] + 19) / 20) : "");
                ctx.drawTextWithShadow(client.textRenderer, text, x, row + 1, cooldown[i] > 0 ? 0xFF808080 : 0xFFFFE080);
            }
        }

        flash(ctx, width, height);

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
