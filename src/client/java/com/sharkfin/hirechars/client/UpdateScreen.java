package com.sharkfin.hirechars.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/** 「新しいバージョンがあります」の画面 */
final class UpdateScreen extends Screen {
    private enum Step {ASK, LOADING, DONE, FAILED}

    private final Screen parent;
    private final String current;
    private final Updater.Release release;
    private volatile Step step = Step.ASK;
    private Step drawn;

    UpdateScreen(Screen parent, String current, Updater.Release release) {
        super(Text.literal("HIREキャラMODの更新"));
        this.parent = parent;
        this.current = current;
        this.release = release;
    }

    @Override
    protected void init() {
        drawn = step;
        int x = width / 2 - 100;
        int y = height / 2 + 10;
        if (step == Step.ASK) {
            addDrawableChild(ButtonWidget.builder(Text.literal("更新する"), b -> download()).dimensions(x, y, 200, 20).build());
            addDrawableChild(ButtonWidget.builder(Text.literal("あとで"), b -> close()).dimensions(x, y + 24, 200, 20).build());
        } else if (step == Step.DONE) {
            addDrawableChild(ButtonWidget.builder(Text.literal("ゲームを閉じる"), b -> client.scheduleStop()).dimensions(x, y, 200, 20).build());
        } else if (step == Step.FAILED) {
            addDrawableChild(ButtonWidget.builder(Text.literal("戻る"), b -> close()).dimensions(x, y, 200, 20).build());
        }
    }

    private void download() {
        step = Step.LOADING;
        Updater.start(() -> {
            try {
                Updater.install(release);
                step = Step.DONE;
            } catch (Exception e) {
                step = Step.FAILED;
            }
        });
    }

    @Override
    public void tick() {
        if (drawn != step) clearAndInit();
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        String message = switch (step) {
            case ASK -> "新しいバージョンがあります  " + current + " → " + release.version();
            case LOADING -> "ダウンロード中...";
            case DONE -> "できました。ゲームを閉じて、もう一度開いてください";
            case FAILED -> "更新できませんでした。今のバージョンのまま遊べます";
        };
        ctx.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2 - 40, 0xFFFFE080);
        ctx.drawCenteredTextWithShadow(textRenderer, message, width / 2, height / 2 - 16, 0xFFFFFF80);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return step == Step.ASK || step == Step.FAILED;
    }

    @Override
    public void close() {
        client.setScreen(parent);
    }
}
