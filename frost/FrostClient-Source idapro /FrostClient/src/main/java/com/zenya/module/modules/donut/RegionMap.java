package com.zenya.module.modules.donut;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.modules.client.ZenyaPlus;
import com.zenya.setting.Setting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import org.joml.Matrix3x2fStack;
import org.lwjgl.glfw.GLFW;

import java.awt.*;

public final class RegionMap extends Module {
    private static final int MAP_SIZE = 9;
    private static final int CELL_SIZE = 10;
    private static final int CELL_GAP = 1;
    private static final double REGION_SIZE = 50000.0D;
    private static final double MAP_OFFSET = 225000.0D;

    private static final String[] REGION_TYPE_NAMES = {"EU Central", "EU West", "NA East", "NA West", "Asia", "Oceania"};
    private static final Color[] REGION_TYPE_COLORS = {
            new Color(159, 206, 99),
            new Color(0, 166, 99),
            new Color(79, 173, 234),
            new Color(47, 110, 186),
            new Color(245, 194, 66),
            new Color(252, 136, 3)
    };
    private static final int[][] REGION_LAYOUT = {
            {82, 5}, {100, 3}, {101, 3}, {102, 3}, {103, 2}, {104, 2}, {105, 2}, {106, 2}, {91, 2},
            {83, 5}, {44, 3}, {75, 3}, {42, 3}, {41, 2}, {40, 2}, {39, 2}, {38, 2}, {92, 2},
            {84, 5}, {45, 3}, {14, 3}, {13, 3}, {12, 2}, {11, 2}, {10, 2}, {37, 2}, {93, 2},
            {85, 5}, {46, 5}, {74, 5}, {3, 3}, {2, 2}, {1, 2}, {25, 2}, {36, 2}, {94, 2},
            {86, 4}, {47, 4}, {72, 4}, {71, 4}, {5, 2}, {4, 2}, {24, 2}, {35, 2}, {95, 2},
            {87, 4}, {51, 1}, {17, 1}, {9, 0}, {8, 0}, {7, 0}, {23, 0}, {34, 0}, {96, 2},
            {88, 4}, {54, 1}, {18, 1}, {61, 0}, {62, 0}, {21, 0}, {22, 0}, {33, 0}, {97, 0},
            {89, 0}, {26, 1}, {27, 0}, {28, 0}, {29, 0}, {30, 0}, {59, 0}, {32, 0}, {98, 0},
            {90, 0}, {107, 1}, {108, 1}, {109, 1}, {110, 1}, {111, 1}, {112, 1}, {113, 1}, {99, 0}
    };
    private static final RegionInfo[] REGION_MAP = createRegionMap();

    private static RegionMap INSTANCE;

    private final Setting<Integer> backgroundOpacity = new Setting<>("Background Opacity", 90, 0, 255);
    private final Setting<Integer> mapScale = new Setting<>("Scale", 100, 70, 180);
    private final Setting<Boolean> glassPanel = new Setting<>("Glass Panel", true);
    private final Setting<Boolean> showNumbers = new Setting<>("Region Numbers", true);
    private final Setting<Boolean> showLegend = new Setting<>("Legend", true);
    private final Setting<Boolean> hoverReadout = new Setting<>("Hover Readout", true);

    private float renderScale = 1f;
    private int panelX = 12;
    private int panelY = 148;
    private boolean dragging;
    private int dragOffsetX;
    private int dragOffsetY;
    private boolean lastMouseDown;

    public RegionMap() {
        super("Region Map", Category.DONUT);
        INSTANCE = this;
        setDescription("Renders a draggable Donut world region map.");
        addSetting(mapScale);
        addSetting(glassPanel);
        addSetting(backgroundOpacity);
        addSetting(showNumbers);
        addSetting(showLegend);
        addSetting(hoverReadout);
    }

    public static void renderHud(DrawContext context) {
        RegionMap module = INSTANCE;
        if (module == null || !module.isEnabled()) return;
        // One scale around the panel origin keeps drag maths and hit testing in
        // unscaled coordinates while the map itself resizes.
        float scale = Math.max(0.7f, Math.min(1.8f, module.mapScale.getValue() / 100f));
        module.renderScale = scale;
        MinecraftClient client = MinecraftClient.getInstance();
        if (!module.dragging) { int[] pos = com.zenya.module.modules.client.Hud.getElementPos(com.zenya.module.modules.client.Hud.HudElement.REGION_MAP); module.panelX = pos[0]; module.panelY = pos[1]; }
        module.handleDrag(client, module.getPanelWidth(), module.getPanelHeight());
        module.panelX = MathHelper.clamp(module.panelX, 0, Math.max(0, client.getWindow().getScaledWidth() - Math.round(module.getPanelWidth() * scale)));
        module.panelY = MathHelper.clamp(module.panelY, 0, Math.max(0, client.getWindow().getScaledHeight() - Math.round(module.getPanelHeight() * scale)));
        if (scale == 1f) {
            module.render(context);
            return;
        }
        context.getMatrices().pushMatrix();
        context.getMatrices().translate(module.panelX, module.panelY);
        context.getMatrices().scale(scale, scale);
        context.getMatrices().translate(-module.panelX, -module.panelY);
        module.render(context);
        context.drawDeferredElements();
        context.getMatrices().popMatrix();
    }

    private static int[] worldToGrid(double x, double z) {
        return new int[]{(int) Math.floor((x + MAP_OFFSET) / REGION_SIZE), (int) Math.floor((z + MAP_OFFSET) / REGION_SIZE)};
    }

    private static int getRegionIdAt(double x, double z) {
        int[] grid = worldToGrid(x, z);
        if (grid[0] < 0 || grid[0] >= MAP_SIZE || grid[1] < 0 || grid[1] >= MAP_SIZE) return -1;
        RegionInfo info = REGION_MAP[grid[1] * MAP_SIZE + grid[0]];
        return info == null ? -1 : info.regionId;
    }

    private static String getRegionTypeName(double x, double z) {
        int[] grid = worldToGrid(x, z);
        if (grid[0] < 0 || grid[0] >= MAP_SIZE || grid[1] < 0 || grid[1] >= MAP_SIZE) return "Unknown";
        RegionInfo info = REGION_MAP[grid[1] * MAP_SIZE + grid[0]];
        return info == null ? "Unknown" : REGION_TYPE_NAMES[MathHelper.clamp(info.regionType, 0, REGION_TYPE_NAMES.length - 1)];
    }

    private static RegionInfo[] createRegionMap() {
        RegionInfo[] map = new RegionInfo[REGION_LAYOUT.length];
        for (int i = 0; i < REGION_LAYOUT.length; i++) {
            map[i] = new RegionInfo(REGION_LAYOUT[i][0], REGION_LAYOUT[i][1]);
        }
        return map;
    }

    @Override
    public void onDisable() {
        dragging = false;
        lastMouseDown = false;
    }

    private void render(DrawContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null) return;

        int width = getPanelWidth();
        int height = getPanelHeight();

        int mapX = panelX;
        int mapY = panelY;
        int cellStartX = mapX + 9;
        int cellStartY = mapY + 28;
        int accent = com.zenya.module.modules.client.Hud.animatedThemeColor(
                ZenyaPlus.getAccentARGB(), mapX + width * .5f, mapY + height * .5f);

        long now = System.currentTimeMillis();
        float pulse = 0.5f + 0.5f * (float) Math.sin(now / 900.0);
        int baseAlpha = MathHelper.clamp(backgroundOpacity.getValue(), 0, 255);
        int bgColor = (baseAlpha << 24) | 0x0A121C;
        if (glassPanel.getValue()) {
            // Share the client's live glass surface so the map sits in the same
            // material as every other Frost panel instead of being a flat card.
            com.zenya.module.modules.client.Hud.drawThemedPanel(context, mapX, mapY, width, height, 10f);
        } else {
            com.zenya.utils.renderer.RenderUtil.drawRoundedRect(context, mapX, mapY, width, height, 10f, false,
                    mixArgb((Math.round(baseAlpha * 1.04f) << 24) | 0x121B28, bgColor));
        }
        // A soft accent wash across the header, matching the rest of the client's panel chrome.
        com.zenya.utils.renderer.RenderUtil.drawRoundedRect(context, mapX + 1, mapY + 1, width - 2, 25, 9f, 9f, 0f, 0f, false,
                verticalFade(withAlpha(accent, 46), withAlpha(accent, 0)));
        com.zenya.utils.renderer.RenderUtil.drawOutline(context, mapX, mapY, width, height, 10f, 0.85f,
                withAlpha(accent, 90), false);
        int hoveredRegion = hoverReadout.getValue()
                ? hoveredRegionId(client, cellStartX, cellStartY) : Integer.MIN_VALUE;

        drawScaledText(context, "Region Map", mapX + 9, mapY + 8, .78f, 0xFFF2F7FC);
        int regionId = getRegionIdAt(client.player.getX(), client.player.getZ());
        String currentId = regionId < 0 ? "?" : Integer.toString(regionId);
        int idW = com.zenya.utils.ZenyaFont.width(client.textRenderer, currentId) + 10;
        com.zenya.utils.renderer.RenderUtil.drawRoundedRect(context, mapX + width - 9 - idW, mapY + 4, idW, 15, 7.5f,
                withAlpha(accent, 34), false);
        com.zenya.utils.ZenyaFont.draw(context, client.textRenderer, currentId,
                mapX + width - 9 - idW + 5, mapY + 8, accent, false);

        for (int row = 0; row < MAP_SIZE; row++) {
            for (int col = 0; col < MAP_SIZE; col++) {
                RegionInfo info = REGION_MAP[row * MAP_SIZE + col];
                if (info == null) continue;
                int x = cellStartX + col * (CELL_SIZE + CELL_GAP);
                int y = cellStartY + row * (CELL_SIZE + CELL_GAP);
                Color c = REGION_TYPE_COLORS[MathHelper.clamp(info.regionType, 0, REGION_TYPE_COLORS.length - 1)];
                boolean current = info.regionId == regionId;
                boolean hovered = info.regionId == hoveredRegion;
                if (hovered && !current) {
                    com.zenya.utils.renderer.RenderUtil.drawRoundedRect(context, x - 2, y - 2,
                            CELL_SIZE + 4, CELL_SIZE + 4, 4f, withAlpha(0xFFFFFFFF, 70), false);
                }
                if (current) {
                    // A soft glow halo behind the player's own region reads clearer
                    // than a hard outline against the busy grid.
                    com.zenya.utils.renderer.RenderUtil.drawRoundedRect(context, x - 2, y - 2,
                            CELL_SIZE + 4, CELL_SIZE + 4, 4f,
                            withAlpha(c.getRGB(), Math.round(60f + pulse * 40f)), false);
                }
                int alpha = current ? 235 : hovered ? 190 : 118;
                int cellColor = new Color(c.getRed(), c.getGreen(), c.getBlue(), Math.min(255, alpha)).getRGB();
                com.zenya.utils.renderer.RenderUtil.drawRoundedRect(context, x, y,
                        CELL_SIZE, CELL_SIZE, 2.5f, cellColor, false);
                if (current) {
                    com.zenya.utils.renderer.RenderUtil.drawOutline(context, x - 1, y - 1,
                            CELL_SIZE + 2, CELL_SIZE + 2, 3f, 1f, 0xFFFFFFFF, false);
                }
                // Each glyph is its own draw, and at 81 cells that is the most
                // expensive part of the map, so it is optional.
                if (showNumbers.getValue()) {
                    drawScaledText(context, String.valueOf(info.regionId), x + 1.5f, y + 2.5f, 0.5f, 0xEE091018);
                }
            }
        }

        drawPlayerDot(context, cellStartX, cellStartY, pulse);
        com.zenya.utils.renderer.RenderUtil.drawRoundedRect(context, mapX + 8, mapY + height - 16, width - 16, 0.65f, 0.3f,
                withAlpha(0xFFFFFFFF, 24), false);
        // Hovering a cell answers "what is that one" without leaving the map.
        String footer = hoveredRegion != Integer.MIN_VALUE && hoveredRegion >= 0
                ? "REGION " + hoveredRegion + "  \u00B7  " + regionTypeNameFor(hoveredRegion)
                : getRegionTypeName(client.player.getX(), client.player.getZ());
        drawScaledText(context, fit(footer.toUpperCase(java.util.Locale.ROOT), (width - 18) / .65f),
                mapX + 9, mapY + height - 11, 0.65f, 0xFFCBD6E2);
        if (showLegend.getValue()) drawLegend(context, mapX, mapY, width, height);
    }

    /** Region id under the cursor, or {@code Integer.MIN_VALUE} for none. */
    private int hoveredRegionId(MinecraftClient client, int cellStartX, int cellStartY) {
        if (client.currentScreen == null || client.mouse == null) return Integer.MIN_VALUE;
        double windowScale = client.getWindow().getScaleFactor();
        int mouseX = (int) (panelX + (client.mouse.getX() / windowScale - panelX) / renderScale);
        int mouseY = (int) (panelY + (client.mouse.getY() / windowScale - panelY) / renderScale);
        int step = CELL_SIZE + CELL_GAP;
        int col = Math.floorDiv(mouseX - cellStartX, step);
        int row = Math.floorDiv(mouseY - cellStartY, step);
        if (col < 0 || row < 0 || col >= MAP_SIZE || row >= MAP_SIZE) return Integer.MIN_VALUE;
        RegionInfo info = REGION_MAP[row * MAP_SIZE + col];
        return info == null ? Integer.MIN_VALUE : info.regionId;
    }

    private static String regionTypeNameFor(int regionId) {
        for (RegionInfo info : REGION_MAP) {
            if (info != null && info.regionId == regionId) return REGION_TYPE_NAMES[
                    MathHelper.clamp(info.regionType, 0, REGION_TYPE_NAMES.length - 1)];
        }
        return "Unknown";
    }

    /** Compact colour key so the cell tints are readable without guessing. */
    private void drawLegend(DrawContext context, int mapX, int mapY, int width, int height) {
        MinecraftClient client = MinecraftClient.getInstance();
        int swatch = 5;
        int gap = 4;
        int y = mapY + 133;
        int x = mapX + 9;
        for (int type = 0; type < REGION_TYPE_COLORS.length && type < REGION_TYPE_NAMES.length; type++) {
            String label = REGION_TYPE_NAMES[type];
            int labelWidth = Math.round(com.zenya.utils.ZenyaFont.width(client.textRenderer, label) * 0.55f);
            if (x + swatch + 2 + labelWidth > mapX + width - 9) { x = mapX + 9; y += 9; }
            com.zenya.utils.renderer.RenderUtil.drawRoundedRect(context, x, y, swatch, swatch, 1.5f,
                    withAlpha(REGION_TYPE_COLORS[type].getRGB(), 220), false);
            drawScaledText(context, label, x + swatch + 2f, y - 0.5f, 0.55f, 0xFFAEBECD);
            x += swatch + 2 + labelWidth + gap;
        }
    }

    private void drawPlayerDot(DrawContext context, int mapX, int mapY, float pulse) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (getRegionIdAt(client.player.getX(), client.player.getZ()) < 0) return;
        double gx = MathHelper.clamp((client.player.getX() + MAP_OFFSET) / REGION_SIZE, 0.0D, 8.99D);
        double gz = MathHelper.clamp((client.player.getZ() + MAP_OFFSET) / REGION_SIZE, 0.0D, 8.99D);
        int x = (int) Math.round(mapX + gx * (CELL_SIZE + CELL_GAP));
        int y = (int) Math.round(mapY + gz * (CELL_SIZE + CELL_GAP));
        int accent = com.zenya.module.modules.client.Hud.animatedThemeColor(ZenyaPlus.getAccentARGB(), x, y);
        com.zenya.utils.renderer.RenderUtil.drawOutline(context, x - 4 - pulse * 1.5f, y - 4 - pulse * 1.5f,
                8 + pulse * 3f, 8 + pulse * 3f, 4f + pulse * 1.5f, 1f,
                withAlpha(accent, Math.round(120f * (1f - pulse * 0.5f))), false);
        com.zenya.utils.renderer.RenderUtil.drawRoundedRect(context, x - 2, y - 2, 5, 5, 2.5f, 0xFFFFFFFF, false);
        com.zenya.utils.renderer.RenderUtil.drawRoundedRect(context, x - 1, y - 1, 3, 3, 1.5f, accent, false);
    }

    private static int withAlpha(int color, int alpha) {
        return (Math.max(0, Math.min(255, alpha)) << 24) | (color & 0xFFFFFF);
    }

    private static int mixArgb(int from, int to) {
        int a = (((from >>> 24) & 0xFF) + ((to >>> 24) & 0xFF)) / 2;
        int r = (((from >>> 16) & 0xFF) + ((to >>> 16) & 0xFF)) / 2;
        int g = (((from >>> 8) & 0xFF) + ((to >>> 8) & 0xFF)) / 2;
        int b = ((from & 0xFF) + (to & 0xFF)) / 2;
        return (a << 24) | (r << 16) | (g << 8) | b;
    }

    /** Vertical band laid out on the rect pipeline's 3x3 colour grid, fading to {@code edge} at the bottom. */
    private static int[] verticalFade(int top, int edge) {
        int middle = mixArgb(top, edge);
        return new int[]{top, top, top, middle, middle, middle, edge, edge, edge};
    }

    private void handleDrag(MinecraftClient client, int width, int height) {
        boolean editing = client.currentScreen instanceof net.minecraft.client.gui.screen.ChatScreen
                || client.currentScreen instanceof net.minecraft.client.gui.screen.ingame.InventoryScreen
                || client.currentScreen instanceof com.zenya.gui.HudEditorScreen;
        if (!editing) { dragging = false; lastMouseDown = false; return; }
        long window = client.getWindow().getHandle();
        double mx = client.mouse.getX() * client.getWindow().getScaledWidth() / client.getWindow().getWidth();
        double my = client.mouse.getY() * client.getWindow().getScaledHeight() / client.getWindow().getHeight();
        boolean down = GLFW.glfwGetMouseButton(window, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS;
        boolean hovered = mx >= panelX && mx <= panelX + width * renderScale && my >= panelY && my <= panelY + 25 * renderScale;

        if (client.currentScreen instanceof com.zenya.gui.HudEditorScreen editor && editor.blocksHudDrag(mx, my)) hovered = false;
        if (down && !lastMouseDown && hovered) {
            dragging = true;
            dragOffsetX = (int) mx - panelX;
            dragOffsetY = (int) my - panelY;
        }
        if (!down && dragging) { com.zenya.module.modules.client.Hud.setElementPos(com.zenya.module.modules.client.Hud.HudElement.REGION_MAP, panelX, panelY); com.zenya.module.ModuleManager.INSTANCE.saveConfig(); dragging = false; }
        if (dragging) {
            panelX = (int) mx - dragOffsetX;
            panelY = (int) my - dragOffsetY;
        }
        lastMouseDown = down;
    }

    private void drawScaledText(DrawContext context, String text, float x, float y, float scale, int color) {
        Matrix3x2fStack matrices = context.getMatrices();
        matrices.pushMatrix();
        matrices.translate(x, y);
        matrices.scale(scale, scale);
        com.zenya.utils.ZenyaFont.draw(context, MinecraftClient.getInstance().textRenderer,
                text, 0, 0, color, false);
        context.drawDeferredElements();
        matrices.popMatrix();
    }

    private String fit(String text, float width) {
        var font = MinecraftClient.getInstance().textRenderer;
        if (com.zenya.utils.ZenyaFont.width(font, text) <= width) return text;
        while (!text.isEmpty() && com.zenya.utils.ZenyaFont.width(font, text + "...") > width) text = text.substring(0, text.length() - 1);
        return text + "...";
    }

    private int getPanelWidth() {
        return 118;
    }

    private int getPanelHeight() {
        return showLegend.getValue() ? 182 : 147;
    }

    private record RegionInfo(int regionId, int regionType) {
    }
}
