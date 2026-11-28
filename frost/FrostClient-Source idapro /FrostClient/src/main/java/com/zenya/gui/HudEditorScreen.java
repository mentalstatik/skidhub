package com.zenya.gui;

import com.zenya.module.ModuleManager;
import com.zenya.module.modules.client.Hud;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import java.util.ArrayList;
import java.util.List;

/** Editing never enables hidden elements just to show their positions. */
public final class HudEditorScreen extends Screen {
    private int scroll;
    private final List<Hud.HudElement> rows = new ArrayList<>();
    public HudEditorScreen() { super(Text.literal("HUD Editor")); }
    private int panelX() { return Math.max(0, width - 172); }
    public boolean blocksHudDrag(double x, double y) { return x >= panelX() && y >= 8 && y < height - 8; }
    @Override public void renderBackground(DrawContext c, int x, int y, float delta) {}
    @Override public boolean shouldPause() { return false; }
    @Override public void render(DrawContext c, int mx, int my, float delta) {
        for (var e : Hud.HudElement.values()) if (!Hud.elementEnabled(e)) Hud.drawDisabledPreview(c, e);
        int x = panelX();
        RenderUtil.drawRoundedRect(c, x, 8, 164, height - 16, 9, 0xF0181A28, false);
        c.drawText(textRenderer, "HUD Editor", x + 10, 19, 0xFFF1EDFF, false);
        c.drawText(textRenderer, "Drag elements to move", x + 10, 34, 0xFFB5B5C9, false);
        c.drawText(textRenderer, "Click a row to toggle", x + 10, 47, 0xFFB5B5C9, false);
        rows.clear(); rows.add(null);
        for (var e : Hud.HudElement.values()) if (Hud.elementEnabled(e)) rows.add(e);
        rows.add(null);
        for (var e : Hud.HudElement.values()) if (!Hud.elementEnabled(e)) rows.add(e);
        int visible = Math.max(1, (height - 92) / 21);
        scroll = Math.max(0, Math.min(scroll, rows.size() - visible));
        c.enableScissor(x + 5, 66, width - 10, height - 28);
        boolean disabled = false;
        for (int i = 0; i < rows.size(); i++) {
            var e = rows.get(i); if (e == null && i != 0) disabled = true;
            int y = 67 + (i - scroll) * 21;
            if (y < 46 || y >= height - 28) continue;
            if (e == null) c.drawText(textRenderer, disabled ? "DISABLED" : "ENABLED", x + 10, y + 5, 0xFFA69CE0, false);
            else {
                RenderUtil.drawRoundedRect(c, x + 6, y, 152, 19, 4, disabled ? 0x503D3D4C : 0x704F467E, false);
                c.drawText(textRenderer, e.label, x + 11, y + 6, disabled ? 0xFF9696A8 : 0xFFEDEAFF, false);
                c.drawText(textRenderer, disabled ? "+" : "-", x + 146, y + 5, 0xFFBCB1FF, false);
            }
        }
        c.drawDeferredElements(); c.disableScissor();
        c.drawText(textRenderer, "Scroll list / Esc saves", x + 10, height - 21, 0xFFB5B5C9, false);
    }
    @Override public boolean mouseClicked(Click click, boolean doubled) {
        if (blocksHudDrag(click.x(), click.y())) {
            int i = (int) ((click.y() - 67) / 21) + scroll;
            if (click.y() >= 67 && click.y() < height - 28 && i >= 0 && i < rows.size() && rows.get(i) != null) Hud.toggleElement(rows.get(i));
            return true;
        }
        if (click.button() == 0) Hud.beginEditorDrag(click.x(), click.y());
        return super.mouseClicked(click, doubled);
    }
    @Override public boolean mouseScrolled(double x, double y, double horizontal, double vertical) {
        if (blocksHudDrag(x, y)) { scroll -= (int) Math.signum(vertical); return true; }
        return super.mouseScrolled(x, y, horizontal, vertical);
    }
    @Override public void removed() { Hud.endEditorDrag(); ModuleManager.INSTANCE.saveConfig(); }
}
