package com.zenya.gui;

import com.zenya.module.modules.client.ZenyaPlus;
import com.zenya.utils.ZenyaFont;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

/**
 * Compact Frost V2 entry screen shown from Minecraft's Options menu.
 */
public final class FrostOptionsScreen extends Screen {
    private static final int PANEL_W = 360;
    private static final int PANEL_H = 170;
    private static final int TEXT = 0xFFF2F6FA;
    private static final int MUTED = 0xFF8090A4;
    private static final int SURFACE = 0xFF0D1622;
    private static final int SURFACE_HOVER = 0xFF13263A;
    private static final int BORDER = 0xFF214866;

    private final Screen parent;
    private boolean awaitingBind;

    public FrostOptionsScreen(Screen parent) {
        super(Text.literal("Frost Client"));
        this.parent = parent;
    }

    private static boolean hit(double mx, double my, int x, int y, int w, int h) {
        return mx >= x && mx <= x + w && my >= y && my <= y + h;
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        int x = (width - PANEL_W) / 2;
        int y = (height - PANEL_H) / 2;
        int accent = ZenyaPlus.getAccentARGB();
        int rowX = x + 18;
        int rowY = y + 68;
        int rowW = PANEL_W - 36;
        int rowH = 38;
        boolean rowHover = hit(mouseX, mouseY, rowX, rowY, rowW, rowH);
        int doneX = x + PANEL_W - 88;
        int doneY = y + PANEL_H - 38;
        boolean doneHover = hit(mouseX, mouseY, doneX, doneY, 70, 24);

        RenderUtil.drawRoundedRect(context, x, y, PANEL_W, PANEL_H, 14f,
                0xFF080E17, false);
        RenderUtil.drawOutline(context, x, y, PANEL_W, PANEL_H, 14f, 1f, BORDER, false);
        RenderUtil.drawRoundedRect(context, x + 18, y + 14, 40, 34, 9f, 0x56111D2A, false);
        RenderUtil.drawOutline(context, x + 18, y + 14, 40, 34, 9f, 1f, accent, false);
        FrostBrandRenderer.draw(context, x + 22, y + 20, 32, 22,
                com.zenya.module.modules.client.ZenyaPlus.getAccentARGB());
        ZenyaFont.drawBrandShaded(context, textRenderer, "Frost Client", x + 70, y + 12,
                TEXT, (150 << 24) | (accent & 0x00FFFFFF));
        ZenyaFont.drawDetail(context, textRenderer, "Client settings - Quick access", x + 70, y + 35, MUTED);

        RenderUtil.drawRoundedRect(context, rowX, rowY, rowW, rowH, 8f,
                awaitingBind || rowHover ? SURFACE_HOVER : SURFACE, false);
        RenderUtil.drawOutline(context, rowX, rowY, rowW, rowH, 8f, 1f,
                awaitingBind ? accent : BORDER, false);
        ZenyaFont.draw(context, textRenderer, "Menu key", rowX + 12, rowY + 8, TEXT, false);
        ZenyaFont.drawDetail(context, textRenderer, awaitingBind ? "Press a key - Esc clears" : "Opens the Frost interface",
                rowX + 12, rowY + 21, MUTED);
        String key = awaitingBind ? "..." : ClickGUI.getKeyDisplayNameStatic(ZenyaPlus.getMenuBind());
        int keyW = ZenyaFont.width(textRenderer, key) + 18;
        RenderUtil.drawRoundedRect(context, rowX + rowW - keyW - 8, rowY + 8, keyW, 22, 6f, SURFACE, false);
        ZenyaFont.draw(context, textRenderer, key, rowX + rowW - keyW + 1, rowY + 15, accent, false);

        RenderUtil.drawRoundedRect(context, doneX, doneY, 70, 24, 7f, doneHover ? SURFACE_HOVER : SURFACE, false);
        RenderUtil.drawOutline(context, doneX, doneY, 70, 24, 7f, 1f, doneHover ? accent : BORDER, false);
        ZenyaFont.drawCentered(context, textRenderer, "Done", doneX + 35, doneY + 8, TEXT, false);
        context.drawDeferredElements();
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        int x = (width - PANEL_W) / 2;
        int y = (height - PANEL_H) / 2;
        if (click.button() == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
            if (hit(click.x(), click.y(), x + 18, y + 68, PANEL_W - 36, 38)) {
                awaitingBind = true;
                return true;
            }
            if (hit(click.x(), click.y(), x + PANEL_W - 88, y + PANEL_H - 38, 70, 24)) {
                close();
                return true;
            }
        }
        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (awaitingBind) {
            ZenyaPlus.setMenuBind(input.isEscape() ? 0 : input.key());
            awaitingBind = false;
            return true;
        }
        if (input.isEscape()) {
            close();
            return true;
        }
        return super.keyPressed(input);
    }

    @Override
    public void close() {
        if (client != null) client.setScreen(parent);
    }
}
