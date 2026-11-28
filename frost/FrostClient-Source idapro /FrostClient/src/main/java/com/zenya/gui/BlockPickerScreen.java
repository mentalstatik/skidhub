package com.zenya.gui;

import com.zenya.module.modules.client.ZenyaPlus;
import com.zenya.module.modules.render.BlockESP;
import com.zenya.setting.BlocksSetting;
import com.zenya.setting.StorageBlocksSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.ZenyaFont;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.block.Block;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

import java.awt.Color;
import java.util.*;
import java.util.List;

/**
 * Dense icon-first block library for Block ESP.
 */
public final class BlockPickerScreen extends Screen {
    private static final int PANEL_W = 620;
    private static final int PANEL_H = 410;
    private static final int PAD = 16;
    private static final int CELL = 49;
    private static final int GAP = 4;
    private static final int COLS = 11;
    private static final int PANEL = 0xFF080E17;
    private static final int SURFACE = 0xFF0D1622;
    private static final int HOVER = 0xFF13263A;
    private static final int BORDER = 0xFF214866;
    private static final int TEXT = 0xFFF2F6FA;
    private static final int MUTED = 0xFF7E8B9E;
    private static final float PHYSICAL_PIXEL_SCALE = 1.25f;

    private final Screen parent;
    private final BlocksSetting setting;
    private final StorageBlocksSetting storageSetting;
    private final BlockESP espModule;
    private final Set<Block> selected;
    private final Map<Block, Color> colors;
    private String search = "";
    private boolean searchFocused;
    private int scrollRow;
    private List<Block> filtered = List.of();
    private Block hovered;

    public BlockPickerScreen(Screen parent, BlocksSetting setting, BlockESP espModule) {
        super(Text.literal("Block Library"));
        this.parent = parent;
        this.setting = setting;
        this.storageSetting = null;
        this.espModule = espModule;
        this.selected = new LinkedHashSet<>(setting.getSelectedBlocks());
        this.colors = new HashMap<>(setting.getColors());
    }

    /** Storage ESP uses the exact same icon library as Block ESP. */
    public BlockPickerScreen(Screen parent, StorageBlocksSetting storageSetting) {
        super(Text.literal("Storage Library"));
        this.parent = parent;
        this.setting = null;
        this.storageSetting = storageSetting;
        this.espModule = null;
        this.selected = new LinkedHashSet<>();
        this.colors = new HashMap<>();
        for (StorageBlocksSetting.Entry entry : storageSetting.getOptions()) {
            Block block = Registries.BLOCK.get(Identifier.of(entry.value()));
            if (block == null) continue;
            if (storageSetting.isSelected(entry.value())) selected.add(block);
            colors.put(block, storageSetting.getColor(entry.value()));
        }
    }

    private static String sanitize(String value) {
        if (value == null) return "";
        StringBuilder result = new StringBuilder();
        value.codePoints().filter(c -> c >= 32 && c != 127).forEach(result::appendCodePoint);
        return result.toString();
    }

    private static String backspace(String value) {
        if (value == null || value.isEmpty()) return "";
        return value.substring(0, value.offsetByCodePoints(value.length(), -1));
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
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
    public void render(DrawContext ctx, int mx, int my, float delta) {
        float scale = interfaceScale();
        int designMx = Math.round(mx / scale);
        int designMy = Math.round(my / scale);
        int designW = Math.round(width / scale);
        int designH = Math.round(height / scale);
        int x = (designW - PANEL_W) / 2;
        int y = (designH - PANEL_H) / 2;
        int accent = ZenyaPlus.getAccentARGB();
        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().scale(scale, scale);
        RenderUtil.drawRoundedRect(ctx, x, y, PANEL_W, PANEL_H, 14f, PANEL, false);
        RenderUtil.drawOutline(ctx, x, y, PANEL_W, PANEL_H, 14f, 1f, BORDER, false);

        RenderUtil.drawRoundedRect(ctx, x + PAD, y + 15, 28, 28, 8f, accent, false);
        ZenyaFont.drawCentered(ctx, textRenderer, "B", x + PAD + 14, y + 25, 0xFFFFFFFF, false);
        ZenyaFont.drawHeading(ctx, textRenderer, storageSetting == null ? "Block Library" : "Storage Library", x + PAD + 40, y + 15, TEXT);
        ZenyaFont.drawDetail(ctx, textRenderer, selected.size() + " SELECTED", x + PAD + 40, y + 37, MUTED);

        int searchW = 210;
        int searchX = x + PANEL_W - PAD - searchW;
        int searchY = y + 15;
        RenderUtil.drawRoundedRect(ctx, searchX, searchY, searchW, 28, 8f, searchFocused ? HOVER : SURFACE, false);
        RenderUtil.drawOutline(ctx, searchX, searchY, searchW, 28, 8f, 1f, searchFocused ? accent : BORDER, false);
        String query = search.isEmpty() ? "Search blocks" : search + (searchFocused && (System.currentTimeMillis() / 500) % 2 == 0 ? "_" : "");
        ZenyaFont.drawDetail(ctx, textRenderer, trim(query, searchW - 22), searchX + 11, searchY + 10,
                search.isEmpty() ? MUTED : TEXT);

        int gridW = COLS * CELL + (COLS - 1) * GAP;
        int gridX = x + (PANEL_W - gridW) / 2;
        int gridY = y + 60;
        int gridBottom = y + PANEL_H - 48;
        int gridH = gridBottom - gridY;
        int visibleRows = Math.max(1, gridH / (CELL + GAP));
        filtered = filteredBlocks();
        int rows = (filtered.size() + COLS - 1) / COLS;
        scrollRow = clamp(scrollRow, 0, Math.max(0, rows - visibleRows));
        hovered = null;

        int firstIndex = scrollRow * COLS;
        int maxItems = (visibleRows + 1) * COLS;
        for (int local = 0; local < maxItems; local++) {
            int index = firstIndex + local;
            if (index >= filtered.size()) break;
            Block block = filtered.get(index);
            int col = local % COLS;
            int row = local / COLS;
            int cellX = gridX + col * (CELL + GAP);
            int cellY = gridY + row * (CELL + GAP);
            if (cellY < gridY || cellY + CELL > gridBottom) continue;
            boolean over = hit(designMx, designMy, cellX, cellY, CELL, CELL);
            boolean picked = selected.contains(block);
            if (over) hovered = block;

            int drawY = cellY - (over ? 1 : 0);
            RenderUtil.drawRoundedRect(ctx, cellX + 1, drawY + 3, CELL - 2, CELL - 1, 10f,
                    over ? 0x6E000000 : 0x52000000, false);
            RenderUtil.drawRoundedRect(ctx, cellX, drawY, CELL, CELL, 10f, over ? HOVER : SURFACE, false);
            RenderUtil.drawOutline(ctx, cellX, drawY, CELL, CELL, 10f, picked ? 1.25f : 0.75f,
                    picked ? accent : (over ? 0xFF344257 : BORDER), false);
            RenderUtil.drawRoundedRect(ctx, cellX + 5, drawY + 4, CELL - 10, 13, 7f,
                    over ? 0x0FFFFFFF : 0x09FFFFFF, false);

            float itemScale = over ? 1.90f : 1.78f;
            float itemCenterX = cellX + CELL / 2f;
            float itemCenterY = drawY + CELL / 2f - 1f;
            ctx.getMatrices().pushMatrix();
            ctx.getMatrices().translate(itemCenterX, itemCenterY);
            ctx.getMatrices().scale(itemScale, itemScale);
            ctx.drawItem(new ItemStack(block), -8, -8);
            ctx.getMatrices().popMatrix();

            Color color = colors.computeIfAbsent(block, this::colorFor);
            int mutedStrip = (color.getRGB() & 0x00FFFFFF) | (picked ? 0xD8000000 : 0x88000000);
            RenderUtil.drawRoundedRect(ctx, cellX + 11, drawY + CELL - 5, CELL - 22, 2, 1f, mutedStrip, false);
            if (picked) {
                RenderUtil.drawRoundedRect(ctx, cellX + CELL - 12, drawY + 5, 7, 7, 3.5f, accent, false);
                RenderUtil.drawRoundedRect(ctx, cellX + CELL - 10, drawY + 7, 3, 3, 1.5f, 0xFFFFFFFF, false);
            }
        }

        int footerY = y + PANEL_H - 39;
        ctx.fill(x + PAD, footerY - 7, x + PANEL_W - PAD, footerY - 6, BORDER);
        if (hovered != null) {
            Identifier id = Registries.BLOCK.getId(hovered);
            String info = displayName(hovered) + (id == null ? "" : "  ·  " + id.getPath());
            ZenyaFont.draw(ctx, textRenderer, trim(info, 330), x + PAD, footerY + 8, MUTED, false);
        } else {
            ZenyaFont.draw(ctx, textRenderer, "Left click selects  ·  Right click edits color", x + PAD, footerY + 8, MUTED, false);
        }
        button(ctx, x + PANEL_W - PAD - 150, footerY, 68, 26, "Cancel", false, designMx, designMy, accent);
        button(ctx, x + PANEL_W - PAD - 72, footerY, 72, 26, "Save", true, designMx, designMy, accent);

        if (rows > visibleRows) {
            float trackH = gridH;
            float thumbH = Math.max(28, trackH * visibleRows / (float) rows);
            float progress = scrollRow / (float) Math.max(1, rows - visibleRows);
            RenderUtil.drawRoundedRect(ctx, gridX + gridW + 7, gridY + (trackH - thumbH) * progress, 2, thumbH, 1f, accent, false);
        }
        ctx.getMatrices().popMatrix();
        ctx.drawDeferredElements();
    }

    private void button(DrawContext ctx, int x, int y, int w, int h, String label, boolean primary, int mx, int my, int accent) {
        boolean over = hit(mx, my, x, y, w, h);
        RenderUtil.drawRoundedRect(ctx, x, y, w, h, 7f, primary ? accent : (over ? HOVER : SURFACE), false);
        if (!primary) RenderUtil.drawOutline(ctx, x, y, w, h, 7f, 1f, BORDER, false);
        ZenyaFont.drawCentered(ctx, textRenderer, label, x + w / 2, y + 8, primary ? 0xFFFFFFFF : TEXT, false);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        float scale = interfaceScale();
        int mx = Math.round((float) click.x() / scale), my = Math.round((float) click.y() / scale);
        int x = (Math.round(width / scale) - PANEL_W) / 2;
        int y = (Math.round(height / scale) - PANEL_H) / 2;
        int searchX = x + PANEL_W - PAD - 210;
        if (hit(mx, my, searchX, y + 15, 210, 28)) {
            searchFocused = true;
            if (click.button() == GLFW.GLFW_MOUSE_BUTTON_RIGHT) search = "";
            return true;
        }
        searchFocused = false;
        if (hovered != null) {
            if (click.button() == GLFW.GLFW_MOUSE_BUTTON_RIGHT) openColorEditor(hovered);
            else if (click.button() == GLFW.GLFW_MOUSE_BUTTON_LEFT) {
                if (!selected.add(hovered)) selected.remove(hovered);
            }
            return true;
        }
        int footerY = y + PANEL_H - 39;
        if (click.button() == GLFW.GLFW_MOUSE_BUTTON_LEFT && hit(mx, my, x + PANEL_W - PAD - 150, footerY, 68, 26)) {
            close();
            return true;
        }
        if (click.button() == GLFW.GLFW_MOUSE_BUTTON_LEFT && hit(mx, my, x + PANEL_W - PAD - 72, footerY, 72, 26)) {
            save();
            return true;
        }
        return true;
    }

    private void openColorEditor(Block block) {
        Color current = colors.computeIfAbsent(block, this::colorFor);
        Setting<Color> temporary = new Setting<>(displayName(block), current) {
            @Override
            public Color getValue() {
                return colors.getOrDefault(block, current);
            }

            @Override
            public void setValue(Color color) {
                if (color == null) return;
                colors.put(block, color);
                // A colour-picker save must be a real module change, not a
                // temporary picker-screen change that is lost on close.
                if (storageSetting != null) {
                    storageSetting.setColor(blockId(block), color);
                } else {
                    setting.setColor(block, color);
                }
            }
        };
        client.setScreen(new ColorPickerScreen(this, temporary));
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontal, double vertical) {
        double amount = vertical != 0 ? vertical : horizontal;
        scrollRow = Math.max(0, scrollRow + (amount > 0 ? -1 : 1));
        return true;
    }

    @Override
    public boolean charTyped(CharInput input) {
        if (!searchFocused) return super.charTyped(input);
        search += sanitize(input.asString());
        scrollRow = 0;
        return true;
    }

    @Override
    public boolean keyPressed(KeyInput input) {
        if (searchFocused) {
            if (input.isEscape() || input.getKeycode() == GLFW.GLFW_KEY_ENTER) searchFocused = false;
            else if (input.getKeycode() == GLFW.GLFW_KEY_BACKSPACE) search = backspace(search);
            else if (input.isPaste()) search += sanitize(client.keyboard.getClipboard());
            scrollRow = 0;
            return true;
        }
        if (input.isEscape()) {
            close();
            return true;
        }
        if (input.getKeycode() == GLFW.GLFW_KEY_ENTER) {
            save();
            return true;
        }
        return super.keyPressed(input);
    }

    private void save() {
        if (storageSetting != null) {
            Map<String, Color> storageColors = new HashMap<>();
            Set<String> storageSelected = new LinkedHashSet<>();
            for (Block block : selected) storageSelected.add(blockId(block));
            for (Map.Entry<Block, Color> entry : colors.entrySet()) storageColors.put(blockId(entry.getKey()), entry.getValue());
            storageSetting.restoreColors(storageColors);
            storageSetting.setValue(storageSelected);
        } else {
            setting.setColors(colors);
            setting.setValue(new LinkedHashSet<>(selected));
            if (espModule != null) colors.forEach(espModule::setCustomBlockColor);
        }
        close();
    }

    private List<Block> filteredBlocks() {
        if (storageSetting == null) return setting.filter(search);
        String query = search.toLowerCase(java.util.Locale.ROOT);
        List<Block> result = new ArrayList<>();
        for (StorageBlocksSetting.Entry entry : storageSetting.getOptions()) {
            if (!query.isBlank() && !entry.label().toLowerCase(java.util.Locale.ROOT).contains(query)
                    && !entry.value().contains(query)) continue;
            Block block = Registries.BLOCK.get(Identifier.of(entry.value()));
            if (block != null) result.add(block);
        }
        return result;
    }

    private String blockId(Block block) {
        Identifier id = Registries.BLOCK.getId(block);
        return id == null ? "minecraft:air" : id.toString();
    }

    private Color colorFor(Block block) {
        return storageSetting == null ? setting.getColor(block) : storageSetting.getColor(blockId(block));
    }

    private String displayName(Block block) {
        if (storageSetting == null) return setting.getDisplayName(block);
        StorageBlocksSetting.Entry entry = storageSetting.findEntry(blockId(block));
        return entry == null ? block.getName().getString() : entry.label();
    }

    @Override
    public void close() {
        if (client != null) client.setScreen(parent);
    }

    private String trim(String value, int maxWidth) {
        if (value == null) return "";
        if (ZenyaFont.width(textRenderer, value) <= maxWidth) return value;
        String result = value;
        while (!result.isEmpty() && ZenyaFont.width(textRenderer, result + "…") > maxWidth) result = backspace(result);
        return result + "…";
    }

    private float interfaceScale() {
        double gameScale = client == null || client.getWindow() == null ? 1.0 : client.getWindow().getScaleFactor();
        return PHYSICAL_PIXEL_SCALE / (float) Math.max(1.0, gameScale);
    }

}
