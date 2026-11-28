package com.zenya.utils;

import com.zenya.module.modules.client.ZenyaPlus;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.ToastManager;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

public final class SusToast implements Toast {
    private static final int WIDTH = 218;
    private static final int HEIGHT = 42;
    private static final long DURATION_MS = 5000L;

    private final Text title;
    private final Text description;
    private final ItemStack icon;

    private long startTime = -1L;
    private Visibility visibility = Visibility.SHOW;

    public SusToast(Text title, Text description, ItemStack icon) {
        this.title = title;
        this.description = description;
        this.icon = icon == null ? ItemStack.EMPTY : icon;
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
    public void draw(DrawContext context, TextRenderer textRenderer, long startTime) {
        if (this.startTime < 0L) {
            this.startTime = startTime;
        }

        int accent = ZenyaPlus.getAccentARGB();
        ToastStyle.surface(context, WIDTH, HEIGHT, accent, 1f - (startTime - this.startTime) / (float) DURATION_MS);

        if (!icon.isEmpty()) {
            RenderUtil.drawRoundedRect(context, 7, 7, 26, 26, 7, 0x252B4865, false);
            context.drawItem(icon, 12, (HEIGHT - 16) / 2);
        }

        int textX = icon.isEmpty() ? 10 : 41;
        ToastStyle.line(context, textRenderer, title.getString(), textX, 9, WIDTH - textX - 10, 0xFFF1F6FC, true);
        ToastStyle.line(context, textRenderer, description.getString(), textX, 24, WIDTH - textX - 10, 0xFF9BADBF, false);
        context.drawDeferredElements();
    }

    @Override
    public Visibility getVisibility() {
        return visibility;
    }

    @Override
    public void update(ToastManager manager, long time) {
        if (startTime < 0L) {
            startTime = time;
        }
        if (time - startTime >= DURATION_MS) {
            visibility = Visibility.HIDE;
        }
    }
}
