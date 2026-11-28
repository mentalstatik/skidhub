package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

public class RegionMapHudComponent extends HudComponent {

    private static final float PADDING;

    private static final float CELL_SIZE;

    private static final float GRID_SIZE;

    private static final float HEADER_HEIGHT;

    private static final float HEADER_GAP;

    private static final float GRID_PADDING;

    private static final float LEGEND_ROW_HEIGHT;

    private static final int LEGEND_COLUMNS;

    private final RegionMap regionMap;

    private final ThemeManager themes;

    public RegionMapHudComponent(RegionMap regionMap, ThemeManager themeManager) {
        super("regionMap", 0.008F, 0.05F, regionMap::isEnabled);
        this.regionMap = regionMap;
        this.themes = themeManager;
    }

    private float legendRows() {
        return (float) Math.ceil(this.regionMap.regionTypeCount() / 2.0);
    }

    @Override
    public float measureWidth(NanoVGRenderer renderer) {
        return 124.0F;
    }

    @Override
    public float measureHeight(NanoVGRenderer renderer) {
        float height = 144.0F;
        if (this.regionMap.legend.get()) {
            height += 8.0F + this.legendRows() * 12.0F;
        }
        return height;
    }

    @Override
    public void render(NanoVGRenderer renderer, float mouseX, float mouseY, float width, float height) {
        ClientTheme theme = this.themes.current();
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player != null) {
            float cornerRadius = 10.0F;
            renderer.glow(mouseX, mouseY, width, height, 13.0F, 8.0F, ArgbColorMath.withAlpha(-16777216, 0.3F));
            renderer.rectGradient(mouseX, mouseY, width, height, cornerRadius, theme.background(), theme.backgroundTo(), true);
            int currentRegionId = this.regionMap.currentRegionId();
            int currentRegionType = this.regionMap.regionTypeAtWorld(player.getX(), player.getZ());
            this.drawHeader(renderer, theme, mouseX, mouseY, width, currentRegionId);
            float contentX = mouseX + 8.0F;
            float contentY = mouseY + 8.0F + 15.0F + 5.0F;
            this.drawGrid(renderer, theme, player, contentX, contentY);
            if (this.regionMap.legend.get()) {
                this.drawLegend(renderer, theme, contentX, contentY + 108.0F + 8.0F, currentRegionType);
            }
        }
    }

    private void drawHeader(NanoVGRenderer renderer, ClientTheme theme, float x, float y, float width, int regionId) {
        float headerY = y + 8.0F + 7.5F;
        renderer.text("REGION MAP", x + 8.0F, headerY, 9.0F, theme.textPrimary());
        String label = regionId >= 0 ? "#" + regionId : "N/A";
        float labelWidth = renderer.textWidth(label, 8.5F);
        float badgeWidth = labelWidth + 9.0F;
        float badgeHeight = 12.5F;
        float badgeX = x + width - 8.0F - badgeWidth;
        float badgeY = headerY - badgeHeight / 2.0F;
        boolean hasRegion = regionId >= 0;
        renderer.rect(badgeX, badgeY, badgeWidth, badgeHeight, 6.0F, ArgbColorMath.withAlpha(theme.accent(), hasRegion ? 0.18F : 0.1F));
        renderer.rectOutline(badgeX, badgeY, badgeWidth, badgeHeight, 6.0F, 1.0F, ArgbColorMath.withAlpha(theme.accent(), hasRegion ? 0.45F : 0.2F));
        renderer.text(label, badgeX + 4.5F, headerY, 8.5F, hasRegion ? theme.accentBright() : theme.textMuted());
    }

    private void drawGrid(NanoVGRenderer renderer, ClientTheme theme, ClientPlayerEntity player, float originX, float originY) {
        int mapSize = this.regionMap.mapSize();
        int opacityAlpha = (int) (Math.clamp(this.regionMap.opacity.getFloat() / 100.0F, 0.0F, 1.0F) * 255.0F);
        renderer.rect(originX, originY, 108.0F, 108.0F, 4.0F, ArgbColorMath.withAlpha(-16054000, 0.92F));
        renderer.save();
        renderer.scissor(originX, originY, 108.0F, 108.0F);
        for (int row = 0; row < mapSize; row++) {
            for (int col = 0; col < mapSize; col++) {
                int regionType = this.regionMap.regionTypeAt(row * mapSize + col);
                if (regionType >= 0) {
                    int cellColor = ArgbColorMath.withAlpha(0xFF000000 | this.regionMap.regionTypeRgb(regionType), opacityAlpha);
                    float cellX = originX + col * 12.0F;
                    float cellY = originY + row * 12.0F;
                    renderer.rect(cellX + 1.0F, cellY + 1.0F, 10.0F, 10.0F, 1.5F, cellColor);
                }
            }
        }
        if (this.regionMap.gridLines.get()) {
            int gridColor = ArgbColorMath.withAlpha(theme.accent(), 0.14F);
            for (int lineIndex = 0; lineIndex <= mapSize; lineIndex++) {
                float gridOffset = lineIndex * 12.0F;
                renderer.line(originX + gridOffset, originY, originX + gridOffset, originY + 108.0F, 1.0F, gridColor);
                renderer.line(originX, originY + gridOffset, originX + 108.0F, originY + gridOffset, 1.0F, gridColor);
            }
        }
        int[] playerCell = this.regionMap.worldToGrid(player.getX(), player.getZ());
        boolean hasPlayerCell = playerCell[0] >= 0 && playerCell[0] < mapSize && playerCell[1] >= 0 && playerCell[1] < mapSize;
        if (hasPlayerCell) {
            float highlightX = originX + playerCell[0] * 12.0F;
            float highlightY = originY + playerCell[1] * 12.0F;
            renderer.glow(highlightX, highlightY, 12.0F, 12.0F, 2.0F, 3.0F, ArgbColorMath.withAlpha(theme.accent(), 0.35F));
            renderer.rectOutline(highlightX + 0.5F, highlightY + 0.5F, 11.0F, 11.0F, 2.0F, 1.2F, theme.accentBright());
        }
        if (this.regionMap.cellNumbers.get()) {
            for (int row = 0; row < mapSize; row++) {
                for (int col = 0; col < mapSize; col++) {
                    int regionType = this.regionMap.regionTypeAt(row * mapSize + col);
                    if (regionType >= 0) {
                        String idLabel = String.valueOf(this.regionMap.regionIdAt(row * mapSize + col));
                        float fontSize = idLabel.length() >= 3 ? 5.5F : 6.5F;
                        float labelWidth = renderer.textWidth(idLabel, fontSize);
                        float textX = originX + col * 12.0F + (12.0F - labelWidth) / 2.0F;
                        float textY = originY + row * 12.0F + 6.0F;
                        renderer.text(idLabel, textX + 0.5F, textY + 0.5F, fontSize, ArgbColorMath.withAlpha(-16777216, 0.55F));
                        renderer.text(idLabel, textX, textY, fontSize, -790280);
                    }
                }
            }
        }
        if (hasPlayerCell) {
            double[] cellOffset = this.regionMap.worldToCellPosition(player.getX(), player.getZ());
            float markerX = originX + (float) ((playerCell[0] + cellOffset[0]) * 12.0);
            float markerY = originY + (float) ((playerCell[1] + cellOffset[1]) * 12.0);
            renderer.circleGlow(markerX, markerY, 2.2F, 3.5F, ArgbColorMath.withAlpha(theme.accent(), 0.75F));
            renderer.save();
            renderer.translate(markerX, markerY);
            renderer.rotate((float) Math.toRadians(player.getYaw() + 180.0F));
            renderer.triangle(0.0F, -4.9F, 3.3F, 2.9F, -3.3F, 2.9F, ArgbColorMath.withAlpha(-16777216, 0.55F));
            renderer.triangle(0.0F, -4.0F, 2.6F, 2.2F, -2.6F, 2.2F, theme.accentBright());
            renderer.restore();
        }
        renderer.restore();
        renderer.rectOutline(originX, originY, 108.0F, 108.0F, 4.0F, 1.0F, ArgbColorMath.withAlpha(theme.accent(), 0.5F));
    }

    private void drawLegend(NanoVGRenderer renderer, ClientTheme theme, float originX, float originY, int currentRegionType) {
        float columnWidth = 54.0F;
        for (int regionType = 0; regionType < this.regionMap.regionTypeCount(); regionType++) {
            int column = regionType % 2;
            int row = regionType / 2;
            float iconX = originX + column * columnWidth;
            float iconY = originY + row * 12.0F + 6.0F;
            renderer.rect(iconX, iconY - 2.5F, 5.0F, 5.0F, 1.2F, 0xFF000000 | this.regionMap.regionTypeRgb(regionType));
            boolean isCurrent = regionType == currentRegionType;
            renderer.text(this.regionMap.regionTypeName(regionType), iconX + 8.0F, iconY, 7.5F, isCurrent ? theme.accentBright() : theme.textMuted());
        }
    }

    static {
        LEGEND_COLUMNS = 2;
        LEGEND_ROW_HEIGHT = 12.0F;
        GRID_PADDING = 8.0F;
        HEADER_GAP = 5.0F;
        HEADER_HEIGHT = 15.0F;
        GRID_SIZE = 108.0F;
        CELL_SIZE = 12.0F;
        PADDING = 8.0F;
    }
}
