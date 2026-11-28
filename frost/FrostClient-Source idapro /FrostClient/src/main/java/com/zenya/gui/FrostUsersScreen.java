package com.zenya.gui;

import com.zenya.module.modules.client.ZenyaPlus;
import com.zenya.presence.FrostPresenceService;
import com.zenya.presence.FrostUserManager;
import com.zenya.utils.ZenyaFont;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Live server roster with honest presence status, bounded layout and scrolling. */
public final class FrostUsersScreen extends Screen {
    private int scroll;
    private int visibleRows = 1, totalRows;
    public FrostUsersScreen() { super(Text.literal("Frost+ Tab")); }
    @Override public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {}
    @Override public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        List<PlayerListEntry> users = users();
        totalRows = users.size();
        int panelW = Math.max(120, Math.min(470, width - 16));
        int panelH = Math.max(100, Math.min(height - 16, 112 + Math.max(1, users.size()) * 32));
        int x = (width - panelW) / 2, y = (height - panelH) / 2;
        visibleRows = Math.max(1, (panelH - 102) / 32);
        scroll = Math.max(0, Math.min(scroll, Math.max(0, totalRows - visibleRows)));
        int accent = ZenyaPlus.getAccentARGB();
        RenderUtil.drawRoundedRect(ctx, x, y, panelW, panelH, 12, 0xF01A202A, false);
        ZenyaFont.drawHeading(ctx, textRenderer, "Frost+ Tab", x + 16, y + 14, 0xFFF7FAFC);
        String status = !ZenyaPlus.showFrostPlayers() ? "Enable Show Frost+ Players in Frost+ settings"
                : FrostPresenceService.INSTANCE.status();
        ZenyaFont.drawDetail(ctx, textRenderer, trim(status, panelW - 32), x + 16, y + 35, 0xFFB8C4D1);
        long detected = users.stream().filter(e -> FrostUserManager.isFrostUser(e.getProfile().id())).count();
        ZenyaFont.drawDetail(ctx, textRenderer, ZenyaPlus.showFrostPlayers()
                ? detected + " detected / " + totalRows + " players" : totalRows + " players", x + 16, y + 51, 0xFFB8C4D1);
        int rowY = y + 72;
        if (users.isEmpty()) {
            ZenyaFont.draw(ctx, textRenderer, "No players on this server", x + 16, rowY + 6, 0xFFB8C4D1, false);
        } else {
            ctx.enableScissor(x + 8, rowY, x + panelW - 8, y + panelH - 23);
            for (int index = scroll; index < Math.min(users.size(), scroll + visibleRows); index++) {
                var entry = users.get(index);
                boolean found = FrostUserManager.isFrostUser(entry.getProfile().id());
                String badge = !ZenyaPlus.showFrostPlayers() ? "Hidden" : found ? "Frost+"
                        : FrostPresenceService.INSTANCE.usersAvailable() ? "Not detected" : "Unknown";
                RenderUtil.drawRoundedRect(ctx, x + 10, rowY, panelW - 20, 28, 6, 0x7026303E, false);
                PlayerSkinDrawer.draw(ctx, entry.getSkinTextures(), x + 16, rowY + 4, 20, 0xFFFFFFFF);
                int badgeW = ZenyaFont.width(textRenderer, badge);
                ZenyaFont.drawEmphasis(ctx, textRenderer, trim(entry.getProfile().name(), panelW - badgeW - 76),
                        x + 44, rowY + 9, 0xFFF4F7FA, false);
                ZenyaFont.draw(ctx, textRenderer, badge, x + panelW - badgeW - 18, rowY + 9,
                        found ? accent : 0xFFB8C4D1, false);
                rowY += 32;
            }
            ctx.disableScissor();
        }
        ZenyaFont.drawDetail(ctx, textRenderer, "Scroll for more - Esc to close", x + 16, y + panelH - 17, 0xFFB8C4D1);
    }
    private String trim(String text, int width) {
        while (!text.isEmpty() && ZenyaFont.emphasisWidth(textRenderer, text) > Math.max(0, width)) {
            text = text.substring(0, text.offsetByCodePoints(text.length(), -1));
        }
        return text;
    }
    private List<PlayerListEntry> users() {
        List<PlayerListEntry> result = new ArrayList<>();
        if (client != null && client.getNetworkHandler() != null) result.addAll(client.getNetworkHandler().getPlayerList());
        result.sort(Comparator.<PlayerListEntry, Boolean>comparing(e -> !FrostUserManager.isFrostUser(e.getProfile().id()))
                .thenComparing(e -> e.getProfile().name(), String.CASE_INSENSITIVE_ORDER));
        return result;
    }
    @Override public boolean mouseScrolled(double x, double y, double horizontal, double vertical) {
        scroll = Math.max(0, Math.min(Math.max(0, totalRows - visibleRows), scroll - (int) Math.signum(vertical) * 3));
        return true;
    }
    @Override public boolean shouldPause() { return false; }
}
