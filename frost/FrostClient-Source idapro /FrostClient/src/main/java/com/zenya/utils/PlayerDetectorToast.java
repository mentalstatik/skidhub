package com.zenya.utils;

import com.zenya.module.modules.client.ZenyaPlus;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.ToastManager;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.text.Text;

public final class PlayerDetectorToast implements Toast {
    private static final int WIDTH = 218;
    private static final int HEIGHT = 56;
    private final Text name;
    private final Text coordinates;
    private final SkinTextures skin;
    private long firstDraw = -1L;
    private Visibility visibility = Visibility.SHOW;

    public PlayerDetectorToast(String name, String coordinates, SkinTextures skin) {
        this.name = Text.literal(name);
        this.coordinates = Text.literal(coordinates);
        this.skin = skin;
    }

    @Override
    public int getWidth() {
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return HEIGHT;
    }

    @Override
    public void draw(DrawContext context, TextRenderer textRenderer, long time) {
        if (firstDraw < 0L) firstDraw = time;
        int accent = ZenyaPlus.getAccentARGB();
        ToastStyle.surface(context, WIDTH, HEIGHT, accent, 1f - (time - firstDraw) / 5000f);
        RenderUtil.drawRoundedRect(context, 8, 10, 32, 32, 8f, 0x303B5C78, false);
        if (skin != null) PlayerSkinDrawer.draw(context, skin, 12, 14, 24, 0xFFFFFFFF);
        ToastStyle.line(context, textRenderer, "PLAYER DETECTED", 49, 7, WIDTH - 60, accent, false);
        ToastStyle.line(context, textRenderer, name.getString(), 49, 21, WIDTH - 60, 0xFFF2F6FC, true);
        ToastStyle.line(context, textRenderer, coordinates.getString(), 49, 36, WIDTH - 60, 0xFF96A8BC, false);
        context.drawDeferredElements();
    }

    @Override
    public Visibility getVisibility() {
        return visibility;
    }

    @Override
    public void update(ToastManager manager, long time) {
        if (firstDraw < 0L) firstDraw = time;
        if (time - firstDraw >= 5000L) visibility = Visibility.HIDE;
    }
}
