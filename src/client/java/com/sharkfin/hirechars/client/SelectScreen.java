package com.sharkfin.hirechars.client;

import com.sharkfin.hirechars.Net;
import com.sharkfin.hirechars.Room;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.Perspective;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector4f;

import java.util.ArrayList;
import java.util.List;

/** マウスカーソルで範囲をドラッグして選ぶ画面 */
public class SelectScreen extends Screen {
    private static final Matrix4f VIEW = new Matrix4f();
    private static final Matrix4f PROJECTION = new Matrix4f();
    private static Vec3d camera = Vec3d.ZERO;

    private boolean dragging;
    private double startX;
    private double startY;

    private final boolean copy;

    public SelectScreen(boolean copy) {
        super(Text.literal(copy ? "コピー" : "切り取り"));
        this.copy = copy;
    }

    /** 画面上の位置を計算するために、描画に使った行列を覚えておく */
    static void register() {
        WorldRenderEvents.LAST.register(context -> {
            VIEW.set(context.positionMatrix());
            PROJECTION.set(context.projectionMatrix());
            camera = context.camera().getPos();
        });
    }

    private List<Entity> inside(double x1, double y1, double x2, double y2) {
        List<Entity> found = new ArrayList<>();
        if (client == null || client.world == null || client.player == null) return found;
        boolean thirdPerson = client.options.getPerspective() != Perspective.FIRST_PERSON;
        for (Entity e : client.world.getEntities()) {
            if (!(e instanceof LivingEntity) || e instanceof ArmorStandEntity || !e.isAlive() || e.isSpectator()) continue;
            boolean self = e == client.player;
            if (self && (copy || !thirdPerson)) continue;
            if (copy && e instanceof PlayerEntity) continue;
            if (!self && (e.squaredDistanceTo(client.player) > 40 * 40 || !client.player.canSee(e) || e.isInvisible())) continue;
            Vec3d rel = e.getBoundingBox().getCenter().subtract(camera);
            Vector4f v = new Vector4f((float) rel.x, (float) rel.y, (float) rel.z, 1f);
            VIEW.transform(v);
            PROJECTION.transform(v);
            if (v.w <= 0) continue;
            double sx = (v.x / v.w + 1) / 2 * width;
            double sy = (1 - v.y / v.w) / 2 * height;
            if (sx >= Math.min(x1, x2) && sx <= Math.max(x1, x2) && sy >= Math.min(y1, y2) && sy <= Math.max(y1, y2)) {
                found.add(e);
            }
        }
        return found;
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.drawCenteredTextWithShadow(textRenderer, (copy ? "コピー: " : "切り取り: ") + "ドラッグで囲む / 右クリックかEscでやめる / F5で視点切り替え", width / 2, 12, 0xFFFFE080);
        if (!dragging) return;
        int x1 = (int) Math.min(startX, mouseX);
        int y1 = (int) Math.min(startY, mouseY);
        int x2 = (int) Math.max(startX, mouseX);
        int y2 = (int) Math.max(startY, mouseY);
        ctx.fill(x1, y1, x2, y2, 0x3050C8FF);
        ctx.drawBorder(x1, y1, Math.max(1, x2 - x1), Math.max(1, y2 - y1), 0xFF50C8FF);
        for (int[] c : new int[][]{{x1, y1}, {x2, y1}, {x1, y2}, {x2, y2}}) {
            ctx.fill(c[0] - 2, c[1] - 2, c[0] + 3, c[1] + 3, 0xFF50C8FF);
        }
        int count = inside(startX, startY, mouseX, mouseY).size();
        if (count > 0) {
            ctx.drawTextWithShadow(textRenderer, copy ? count + "体 (コピーは5体まで)" : count + "体  失敗率" + Room.failPercent(count) + "%", mouseX + 8, mouseY + 8, 0xFFFFE080);
        }
    }

    @Override
    public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 1) {
            close();
        } else if (button == 0) {
            dragging = true;
            startX = mouseX;
            startY = mouseY;
        }
        return true;
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button != 0 || !dragging) return true;
        dragging = false;
        List<Integer> ids = inside(startX, startY, mouseX, mouseY).stream().map(Entity::getId).toList();
        if (!ids.isEmpty()) {
            ClientPlayNetworking.send(copy ? new Net.CopySelect(ids) : new Net.Select(ids));
            close();
        }
        return true;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (client != null && client.options.togglePerspectiveKey.matchesKey(keyCode, scanCode)) {
            client.options.setPerspective(client.options.getPerspective().next());
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
