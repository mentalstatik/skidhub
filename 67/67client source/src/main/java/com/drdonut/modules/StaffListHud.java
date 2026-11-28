package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StaffListHud extends HudComponent {

    private static final float panelPadding;

    private static final float rowContentOffset;

    private static final float headerContentGap;

    private static final float rowHeight;

    private static final float emptyStateHeight;

    private static final float moreCountHeight;

    private static final float nameOffset;

    private static final float pingBarsWidth;

    private static final float headerFontSize;

    private static final float nameFontSize;

    private static final float rankFontSize;

    private static final float emptyMessageFontSize;

    private static final float minimumContentWidth;

    private static final float maximumNameWidth;

    private static final int goodPingColor;

    private static final int mediumPingColor;

    private static final int badPingColor;

    private final StaffList staffList;

    private final ThemeManager themeManager;

    private final Map<String, StaffListRow> rowAnimations = new LinkedHashMap<>();

    public StaffListHud(StaffList staffList, ThemeManager themeManager) {
        super("staffList", 0.008F, 0.27F, staffList::isEnabled);
        this.staffList = staffList;
        this.themeManager = themeManager;
    }

    private int shownCount(List<PlayerEntry> players) {
        return Math.min(players.size(), Math.max(1, this.staffList.maxRows.getInt()));
    }

    private List<StaffListRow> layoutRows(List<PlayerEntry> players) {
        int limit = this.shownCount(players);
        HashSet seenNames = new HashSet();
        for (int rowIndex = 0; rowIndex < limit && rowIndex < players.size(); rowIndex++) {
            PlayerEntry player = players.get(rowIndex);
            seenNames.add(player.name());
            StaffListRow row = this.rowAnimations.get(player.name());
            if (row == null) {
                row = new StaffListRow(player);
                this.rowAnimations.put(player.name(), row);
            } else {
                row.player = player;
            }
            row.visibilityAnimation.setTarget(1.0F);
        }
        ArrayList<StaffListRow> rows = new ArrayList<>();
        for (int rowIndex = 0; rowIndex < limit && rowIndex < players.size(); rowIndex++) {
            rows.add(this.rowAnimations.get(players.get(rowIndex).name()));
        }
        Iterator rowIterator = this.rowAnimations.values().iterator();
        while (rowIterator.hasNext()) {
            StaffListRow staleRow = (StaffListRow) rowIterator.next();
            if (!seenNames.contains(staleRow.player.name())) {
                staleRow.visibilityAnimation.setTarget(0.0F);
                if (staleRow.visibilityAnimation.value() <= 0.01F) {
                    rowIterator.remove();
                } else {
                    rows.add(staleRow);
                }
            }
        }
        return rows;
    }

    private float rowWidth(NanoVGRenderer renderer, PlayerEntry player) {
        float width = 15.0F + Math.min(renderer.textWidth(player.name(), 12.5F), 128.0F);
        if (this.staffList.showRank.get() && !player.rankLabel().isEmpty()) {
            width += 6.0F + renderer.textWidth(player.rankLabel(), 9.0F);
        }
        if (this.staffList.showPing.get()) {
            width += 19.0F;
        }
        return width;
    }

    @Override
    public float measureWidth(NanoVGRenderer renderer) {
        List<PlayerEntry> players = this.staffList.staff();
        float maxWidth = 92.0F;
        String countText = Integer.toString(players.size());
        maxWidth = Math.max(maxWidth, renderer.textWidth("STAFF", 9.0F) + 10.0F + renderer.textWidth(countText, 8.5F) + 9.0F);
        for (StaffListRow row : this.layoutRows(players)) {
            maxWidth = Math.max(maxWidth, this.rowWidth(renderer, row.player));
        }
        if (players.isEmpty()) {
            maxWidth = Math.max(maxWidth, 14.0F + renderer.textWidth("No staff online", 11.0F));
        }
        return 16.0F + maxWidth;
    }

    @Override
    public float measureHeight(NanoVGRenderer renderer) {
        List<PlayerEntry> players = this.staffList.staff();
        float rowsHeight = 0.0F;
        for (StaffListRow row : this.layoutRows(players)) {
            rowsHeight += 18.0F * row.visibilityAnimation.value();
        }
        if (players.isEmpty() && rowsHeight < 0.5F) {
            rowsHeight = 16.0F;
        }
        float totalHeight = 28.0F + rowsHeight + 8.0F;
        if (players.size() > this.shownCount(players)) {
            totalHeight += 13.0F;
        }
        return totalHeight;
    }

    @Override
    public void render(NanoVGRenderer renderer, float mouseX, float mouseY, float width, float height) {
        ClientTheme theme = this.themeManager.current();
        List<PlayerEntry> players = this.staffList.staff();
        renderer.glow(mouseX, mouseY, width, height, 13.0F, 8.0F, ArgbColorMath.withAlpha(-16777216, 0.3F));
        renderer.rectGradient(mouseX, mouseY, width, height, 10.0F, theme.background(), theme.backgroundTo(), true);
        this.drawHeader(renderer, theme, mouseX, mouseY, width, players.size());
        float rowY = mouseY + 8.0F + 15.0F + 5.0F;
        if (players.isEmpty()) {
            float emptyY = rowY + 8.0F;
            renderer.checkmark(mouseX + 8.0F, emptyY - 4.0F, 8.0F, 1.7F, -11870592);
            renderer.text("No staff online", mouseX + 8.0F + 14.0F, emptyY, 11.0F, theme.textMuted());
        } else {
            for (StaffListRow row : this.layoutRows(players)) {
                float visibility = Math.clamp(row.visibilityAnimation.value(), 0.0F, 1.0F);
                if (!(visibility <= 0.01F)) {
                    this.drawRow(renderer, theme, row.player, mouseX, rowY, width, visibility);
                    rowY += 18.0F * visibility;
                }
            }
            int hiddenCount = players.size() - this.shownCount(players);
            if (hiddenCount > 0) {
                renderer.text("+" + hiddenCount + " more", mouseX + 8.0F + 15.0F, rowY + 6.5F, 9.0F, theme.textDisabled());
            }
        }
    }

    private void drawHeader(NanoVGRenderer renderer, ClientTheme theme, float x, float y, float width, int staffCount) {
        float headerY = y + 8.0F + 7.5F;
        renderer.text("STAFF", x + 8.0F, headerY, 9.0F, theme.textPrimary());
        String countText = Integer.toString(staffCount);
        float countWidth = renderer.textWidth(countText, 8.5F);
        float badgeWidth = countWidth + 9.0F;
        float badgeHeight = 12.5F;
        float badgeX = x + width - 8.0F - badgeWidth;
        float badgeY = headerY - badgeHeight / 2.0F;
        boolean hasStaff = staffCount > 0;
        renderer.rect(badgeX, badgeY, badgeWidth, badgeHeight, 6.0F, ArgbColorMath.withAlpha(theme.accent(), hasStaff ? 0.2F : 0.1F));
        renderer.rectOutline(badgeX, badgeY, badgeWidth, badgeHeight, 6.0F, 1.0F, ArgbColorMath.withAlpha(theme.accent(), hasStaff ? 0.5F : 0.22F));
        renderer.text(countText, badgeX + 4.5F, headerY, 8.5F, hasStaff ? theme.accentBright() : theme.textMuted());
    }

    private void drawRow(NanoVGRenderer renderer, ClientTheme theme, PlayerEntry player, float x, float y, float width, float visibility) {
        float rowY = y + 9.0F;
        int starColor = player.hasColor() ? player.color() : theme.accent();
        renderer.save();
        renderer.alpha(visibility);
        renderer.translate((1.0F - visibility) * -10.0F, 0.0F);
        this.drawStar(renderer, x + 8.0F + 7.5F - 2.0F, rowY, 4.2F, starColor, player.vanished());
        float nameX = x + 8.0F + 15.0F;
        int nameColor = player.vanished() ? theme.textMuted() : theme.textPrimary();
        float nameWidth = renderer.textTruncated(player.name(), nameX, rowY, 12.5F, nameColor, 128.0F);
        if (this.staffList.showRank.get() && !player.rankLabel().isEmpty()) {
            int rankColor = player.hasColor() ? ArgbColorMath.lighten(starColor, 0.25F) : theme.accent();
            renderer.text(player.rankLabel(), nameX + nameWidth + 6.0F, rowY + 0.5F, 9.0F, ArgbColorMath.withAlpha(rankColor, player.vanished() ? 0.6F : 0.95F));
        }
        if (this.staffList.showPing.get()) {
            this.drawPingBars(renderer, x + width - 8.0F - 11.0F, rowY, player.latency(), theme);
        }
        renderer.restore();
    }

    private void drawStar(NanoVGRenderer renderer, float x, float y, float size, int color, boolean vanished) {
        if (vanished) {
            renderer.save();
            renderer.translate(x, y);
            renderer.rotate((float) (Math.PI / 4));
            renderer.rectOutline(-size * 0.55F, -size * 0.55F, size * 1.1F, size * 1.1F, size * 0.25F, 1.2F, ArgbColorMath.withAlpha(color, 0.55F));
            renderer.restore();
        } else {
            int glowColor = ArgbColorMath.lighten(color, 0.4F);
            renderer.circleGlow(x, y, size * 0.5F, size * 1.3F, ArgbColorMath.withAlpha(color, 0.5F));
            int lineColor = ArgbColorMath.withAlpha(glowColor, 0.9F);
            renderer.line(x, y - size, x, y + size, 1.2F, lineColor);
            renderer.line(x - size, y, x + size, y, 1.2F, lineColor);
            renderer.save();
            renderer.translate(x, y);
            renderer.rotate((float) (Math.PI / 4));
            renderer.rect(-size * 0.5F, -size * 0.5F, size, size, size * 0.22F, color);
            renderer.restore();
        }
    }

    private void drawPingBars(NanoVGRenderer renderer, float x, float y, int latency, ClientTheme theme) {
        int barCount = latency < 0 ? 0 : (latency <= 80 ? 4 : (latency <= 150 ? 3 : (latency <= 300 ? 2 : (latency <= 600 ? 1 : 0))));
        int barColor = barCount >= 3 ? -11870592 : (barCount == 2 ? -340971 : -495247);
        for (int barIndex = 0; barIndex < 4; barIndex++) {
            float barHeight = 2.0F + barIndex * 2.0F;
            float barX = x + barIndex * 3.0F;
            float barY = y + 4.0F - barHeight;
            int barTint = barIndex < barCount ? barColor : ArgbColorMath.withAlpha(theme.textDisabled(), 0.45F);
            renderer.rect(barX, barY, 2.0F, barHeight, 0.5F, barTint);
        }
    }

    static {
        badPingColor = -495247;
        mediumPingColor = -340971;
        goodPingColor = -11870592;
        maximumNameWidth = 128.0F;
        minimumContentWidth = 92.0F;
        emptyMessageFontSize = 11.0F;
        rankFontSize = 9.0F;
        nameFontSize = 12.5F;
        headerFontSize = 9.0F;
        pingBarsWidth = 11.0F;
        nameOffset = 15.0F;
        moreCountHeight = 13.0F;
        emptyStateHeight = 16.0F;
        rowHeight = 18.0F;
        headerContentGap = 5.0F;
        rowContentOffset = 15.0F;
        panelPadding = 8.0F;
    }
}
