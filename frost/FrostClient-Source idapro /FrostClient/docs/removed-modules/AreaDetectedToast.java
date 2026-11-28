package com.zenya.utils;

import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.ToastManager;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;

/** Glassy anomaly alert shown whenever Terrain Anomaly Debug flags an area. */
public final class AreaDetectedToast implements Toast {
    private static final int WIDTH = 224;
    private static final int HEIGHT = 48;
    private static final long DURATION_MS = 5200L;
    private static final int CYAN = 0xFF72D9FF;
    private final Text coordinates;
    private final Text title;
    private final Text detail;
    private final ItemStack icon = new ItemStack(Items.RECOVERY_COMPASS);
    private long firstDraw = -1L;
    private Visibility visibility = Visibility.SHOW;

    public AreaDetectedToast(String coordinates, String detail) {
        this("TERRAIN ANOMALY", coordinates, detail);
    }

    public AreaDetectedToast(String title, String coordinates, String detail) {
        this.title = Text.literal(title);
        this.coordinates = Text.literal(coordinates);
        this.detail = Text.literal(detail == null || detail.isBlank() ? "Suspicious terrain signature" : detail);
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
        float remaining = Math.max(0f, 1f - (time - firstDraw) / (float) DURATION_MS);
        ToastStyle.surface(context, WIDTH, HEIGHT, CYAN, remaining);
        RenderUtil.drawRoundedRect(context, 7, 8, 30, 30, 8f, 0x38223D50, false);
        RenderUtil.drawOutline(context, 7, 8, 30, 30, 8f, 0.65f, 0x6072D9FF, false);
        context.drawItem(icon, 14, 15);
        ToastStyle.line(context, textRenderer, title.getString(), 44, 7, WIDTH - 52, CYAN, false);
        ToastStyle.line(context, textRenderer, coordinates.getString(), 44, 20, WIDTH - 52, 0xFFF4F8FC, true);
        ToastStyle.line(context, textRenderer, detail.getString(), 44, 32, WIDTH - 52, 0xFF91A6B8, false);
        context.drawDeferredElements();
    }

    @Override
    public Visibility getVisibility() {
        return visibility;
    }

    @Override
    public void update(ToastManager manager, long time) {
        if (firstDraw < 0L) firstDraw = time;
        if (time - firstDraw >= DURATION_MS) visibility = Visibility.HIDE;
    }
}
