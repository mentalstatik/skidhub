package com.zenya.gui;

import com.zenya.module.Category;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

/**
 * Small code-drawn Frost glyphs used by the dashboard navigation.
 */
public final class CategoryIconRenderer {

    private CategoryIconRenderer() {
    }

    public static void draw(DrawContext context, int x, int y, int size, Category category, int color) {
        String icon = switch (category) {
            case COMBAT -> "swords";
            case RENDER -> "layers-plus";
            case VISUAL -> "pencil-sparkles";
            case DONUT -> "unplug";
            case SMPS -> "user-search";
            case MISC -> "circle-fading-arrow-up";
            case CLIENT -> "file-braces";
        };
        // Keep the original Frost icon artwork for category navigation.
        drawSvg(context, x, y, size, icon, color);
    }

    public static void drawSvg(DrawContext context, int x, int y, int size, String icon) {
        drawSvg(context, x, y, size, icon, 0xFFFFFFFF);
    }

    public static void drawSvg(DrawContext context, int x, int y, int size, String icon, int color) {
        if (size <= 0) return;
        Identifier texture = Identifier.of("zenya", "textures/gui/category/" + icon + ".png");
        RenderUtil.drawTexture(context, Math.round(x), Math.round(y), Math.round(size), texture, color, 0f, false);
    }

    public static void draw(DrawContext context, int x, int y, int size, String shape, int color) {
        if (((color >>> 24) & 0xFF) == 0 || size <= 0) return;
        float scale = size / 16f;
        context.getMatrices().pushMatrix();
        context.getMatrices().translate(x, y);
        context.getMatrices().scale(scale, scale);
        switch (shape) {
            case "combat", "sword", "swords" -> drawCombat(context, color);
            case "render", "eye" -> drawRender(context, color);
            case "donut", "circle" -> drawDonut(context, color);
            case "smps", "smp", "list" -> drawNetwork(context, color);
            case "layers" -> drawLayers(context, color);
            case "client", "settings" -> drawControls(context, color);
            default -> drawSpark(context, color);
        }
        context.getMatrices().popMatrix();
    }

    private static void drawCombat(DrawContext ctx, int color) {
        line(ctx, 3.1f, 12.8f, 12.7f, 3.2f, 1.55f, color);
        line(ctx, 3.3f, 3.4f, 12.5f, 12.6f, 1.55f, color);
        line(ctx, 2.2f, 10.9f, 5.0f, 13.7f, 1.15f, color);
        line(ctx, 11.0f, 13.7f, 13.8f, 10.9f, 1.15f, color);
        RenderUtil.drawRoundedRect(ctx, 11.6f, 2.0f, 2.2f, 2.2f, 0.65f, color, false);
        RenderUtil.drawRoundedRect(ctx, 2.2f, 2.0f, 2.2f, 2.2f, 0.65f, color, false);
    }

    private static void drawRender(DrawContext ctx, int color) {
        line(ctx, 1.7f, 8.0f, 5.0f, 4.7f, 1.25f, color);
        line(ctx, 5.0f, 4.7f, 8.0f, 3.8f, 1.25f, color);
        line(ctx, 8.0f, 3.8f, 11.0f, 4.7f, 1.25f, color);
        line(ctx, 11.0f, 4.7f, 14.3f, 8.0f, 1.25f, color);
        line(ctx, 1.7f, 8.0f, 5.0f, 11.3f, 1.25f, color);
        line(ctx, 5.0f, 11.3f, 8.0f, 12.2f, 1.25f, color);
        line(ctx, 8.0f, 12.2f, 11.0f, 11.3f, 1.25f, color);
        line(ctx, 11.0f, 11.3f, 14.3f, 8.0f, 1.25f, color);
        RenderUtil.drawRoundedRect(ctx, 6.1f, 6.1f, 3.8f, 3.8f, 1.9f, color, false);
    }

    private static void drawDonut(DrawContext ctx, int color) {
        RenderUtil.drawArc(ctx, 2.3f, 2.3f, 11.4f, 2.25f, 314f, 23f, color, false);
        RenderUtil.drawRoundedRect(ctx, 10.9f, 2.4f, 2.2f, 2.2f, 1.1f, color, false);
        line(ctx, 5.0f, 5.5f, 6.3f, 4.8f, 0.75f, color);
        line(ctx, 9.0f, 10.7f, 10.7f, 10.1f, 0.75f, color);
        line(ctx, 4.8f, 9.8f, 5.5f, 11.1f, 0.75f, color);
    }

    private static void drawNetwork(DrawContext ctx, int color) {
        line(ctx, 4.1f, 5.1f, 8.0f, 8.0f, 1.1f, color);
        line(ctx, 11.9f, 5.1f, 8.0f, 8.0f, 1.1f, color);
        line(ctx, 8.0f, 8.0f, 8.0f, 12.4f, 1.1f, color);
        node(ctx, 2.1f, 2.2f, color);
        node(ctx, 10.0f, 2.2f, color);
        node(ctx, 6.0f, 6.0f, color);
        node(ctx, 6.0f, 11.0f, color);
    }

    private static void drawLayers(DrawContext ctx, int color) {
        diamond(ctx, 8.0f, 4.0f, 5.6f, 1.15f, color);
        diamond(ctx, 8.0f, 7.5f, 5.6f, 1.15f, color);
        diamond(ctx, 8.0f, 11.0f, 5.6f, 1.15f, color);
    }

    private static void drawControls(DrawContext ctx, int color) {
        line(ctx, 2.0f, 4.0f, 14.0f, 4.0f, 1.15f, color);
        line(ctx, 2.0f, 8.0f, 14.0f, 8.0f, 1.15f, color);
        line(ctx, 2.0f, 12.0f, 14.0f, 12.0f, 1.15f, color);
        RenderUtil.drawRoundedRect(ctx, 4.1f, 2.25f, 3.5f, 3.5f, 1.75f, color, false);
        RenderUtil.drawRoundedRect(ctx, 9.0f, 6.25f, 3.5f, 3.5f, 1.75f, color, false);
        RenderUtil.drawRoundedRect(ctx, 5.9f, 10.25f, 3.5f, 3.5f, 1.75f, color, false);
    }

    private static void drawSpark(DrawContext ctx, int color) {
        line(ctx, 8f, 1.8f, 8f, 14.2f, 1.35f, color);
        line(ctx, 1.8f, 8f, 14.2f, 8f, 1.35f, color);
        RenderUtil.drawRoundedRect(ctx, 11.9f, 2.1f, 2f, 2f, 1f, color, false);
    }

    private static void diamond(DrawContext ctx, float cx, float cy, float radius, float thickness, int color) {
        line(ctx, cx - radius, cy, cx, cy + 2.5f, thickness, color);
        line(ctx, cx, cy + 2.5f, cx + radius, cy, thickness, color);
        line(ctx, cx + radius, cy, cx, cy - 2.5f, thickness, color);
        line(ctx, cx, cy - 2.5f, cx - radius, cy, thickness, color);
    }

    private static void node(DrawContext ctx, float x, float y, int color) {
        RenderUtil.drawRoundedRect(ctx, x, y, 4f, 4f, 2f, color, false);
    }

    private static void line(DrawContext ctx, float x1, float y1, float x2, float y2, float thickness, int color) {
        float dx = x2 - x1;
        float dy = y2 - y1;
        float length = (float) Math.sqrt(dx * dx + dy * dy);
        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().translate(x1, y1);
        ctx.getMatrices().rotate((float) Math.atan2(dy, dx));
        RenderUtil.drawRoundedRect(ctx, 0f, -thickness / 2f, length, thickness, thickness / 2f, color, false);
        ctx.getMatrices().popMatrix();
    }
}
