package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.joml.Matrix3x2fStack;

public class IconPickerScreen extends Screen implements NanoVgRenderable {

    private static final float headerHeight;

    private static final float cellSize;

    private static final float panelPadding;

    private static final float cellPitch;

    private static final float selectedOnlyWidth;

    private static final float cornerRadius;

    private final Screen parentScreen;

    private final ItemPickerGroup category;

    private final ThemeManager themeManager;

    private final StringBuilder searchInput = new StringBuilder();

    private boolean searchFocused;

    private boolean selectedOnly;

    private List<ItemPickerEntry> filteredEntries = List.of();

    private String previousQuery = null;

    private boolean previousSelectedOnly;

    private boolean filterDirty = true;

    private float scrollOffset;

    private float maxScrollOffset;

    private ColorSetting popupColorSetting;

    private String popupTitle;

    private HsvColorPickerWidget colorPicker;

    private final float[] colorPopupBounds = new float[4];

    private final float[] closeButtonBounds = new float[4];

    private final float[] searchBounds = new float[4];

    private final float[] selectedOnlyBounds = new float[4];

    public IconPickerScreen(Screen parent, ItemPickerGroup category, ThemeManager themeManager) {
        super(Text.literal(category.title()));
        this.parentScreen = parent;
        this.category = category;
        this.themeManager = themeManager;
    }

    private void refreshFilter() {
        String query = this.searchInput.toString().trim().toLowerCase(Locale.ROOT);
        if (this.filterDirty || !query.equals(this.previousQuery) || this.selectedOnly != this.previousSelectedOnly) {
            this.previousQuery = query;
            this.previousSelectedOnly = this.selectedOnly;
            this.filterDirty = false;
            ArrayList<ItemPickerEntry> filtered = new ArrayList<>();
            for (ItemPickerEntry entry : this.category.entries()) {
                if ((!this.selectedOnly || entry.isSelected()) && (query.isEmpty() || entry.matches(query))) {
                    filtered.add(entry);
                }
            }
            this.filteredEntries = filtered;
            this.scrollOffset = 0.0F;
        }
    }

    private ItemGridLayout layout() {
        float uiWidth = NanoVGOverlayRenderer.uiWidth();
        float uiHeight = NanoVGOverlayRenderer.uiHeight();
        float panelWidth = Math.min(uiWidth * 0.82F, 940.0F);
        float panelHeight = Math.min(uiHeight * 0.84F, 660.0F);
        float panelX = (uiWidth - panelWidth) / 2.0F;
        float panelY = (uiHeight - panelHeight) / 2.0F;
        float gridX = panelX + 12.0F;
        float gridY = panelY + 42.0F + 34.0F;
        float gridWidth = panelWidth - 24.0F;
        float gridHeight = panelHeight - 42.0F - 34.0F - 12.0F;
        int columnCount = Math.max(1, (int) (gridWidth / 34.0F));
        float computedCellSize = gridWidth / columnCount;
        return new ItemGridLayout(panelX, panelY, panelWidth, panelHeight, gridX, gridY, gridWidth, gridHeight, columnCount, computedCellSize, computedCellSize - 11.0F);
    }

    private float contentHeight(ItemGridLayout layout) {
        int rows = (this.filteredEntries.size() + layout.columnCount() - 1) / layout.columnCount();
        return rows * layout.cellSize();
    }

    public void render(DrawContext context, int mouseX, int mouseY, float tickDelta) {
        this.refreshFilter();
        ItemGridLayout layout = this.layout();
        ClientTheme theme = this.themeManager.current();
        this.maxScrollOffset = Math.max(0.0F, this.contentHeight(layout) - layout.gridHeight());
        this.scrollOffset = Math.clamp(this.scrollOffset, 0.0F, this.maxScrollOffset);
        float uiScale = NanoVGOverlayRenderer.uiScale();
        double guiScale = this.client.getWindow().getScaleFactor();
        float scale = (float) (uiScale / guiScale);
        context.fill(0, 0, this.width, this.height, -670694391);
        fillRoundedRectV(context, layout.panelX() * scale, layout.panelY() * scale, layout.panelWidth() * scale, layout.panelHeight() * scale, 14.0F * scale, theme.background(), theme.backgroundTo());
        context.enableScissor(roundToInt(layout.gridX() * scale), roundToInt(layout.gridY() * scale), roundToInt((layout.gridX() + layout.gridWidth()) * scale), roundToInt((layout.gridY() + layout.gridHeight()) * scale));
        int firstVisible = Math.max(0, (int) (this.scrollOffset / layout.cellSize()) * layout.columnCount());
        int visibleCount = layout.columnCount() * ((int) (layout.gridHeight() / layout.cellSize()) + 3);
        int lastVisible = Math.min(this.filteredEntries.size(), firstVisible + visibleCount);
        Matrix3x2fStack matrix3x2fStack = context.getMatrices();
        for (int slot = firstVisible; slot < lastVisible; slot++) {
            ItemPickerEntry entry = this.filteredEntries.get(slot);
            int column = slot % layout.columnCount();
            int row = slot / layout.columnCount();
            float cellX = layout.gridX() + column * layout.cellSize() + (layout.cellSize() - layout.iconSize()) / 2.0F;
            float cellY = layout.gridY() - this.scrollOffset + row * layout.cellSize() + (layout.cellSize() - layout.iconSize()) / 2.0F;
            float iconScale = layout.iconSize() * scale / 16.0F;
            matrix3x2fStack.pushMatrix();
            matrix3x2fStack.translate(cellX * scale, cellY * scale);
            matrix3x2fStack.scale(iconScale, iconScale);
            context.drawItem(entry.icon(), 0, 0);
            matrix3x2fStack.popMatrix();
        }
        context.disableScissor();
    }

    private static int roundToInt(float x) {
        return Math.round(x);
    }

    private static void fillRoundedRectV(DrawContext context, float x, float y, float width, float height, float radius, int colorFrom, int colorTo) {
        int left = Math.round(x);
        int top = Math.round(y);
        int right = Math.round(x + width);
        int bottom = Math.round(y + height);
        int heightPx = bottom - top;
        int widthPx = right - left;
        if (heightPx > 0 && widthPx > 0) {
            int radiusPx = Math.min(Math.round(radius), Math.min(widthPx, heightPx) / 2);
            for (int row = 0; row < heightPx; row++) {
                int inset = 0;
                if (radiusPx > 0) {
                    int edgeGap = row < radiusPx ? row : (row >= heightPx - radiusPx ? heightPx - 1 - row : -1);
                    if (edgeGap >= 0) {
                        double offset = radiusPx - edgeGap - 0.5;
                        inset = (int) Math.round(radiusPx - Math.sqrt(Math.max(0.0, (double) radiusPx * radiusPx - offset * offset)));
                    }
                }
                int rowColor = ArgbColorMath.lerp(colorFrom, colorTo, heightPx <= 1 ? 0.0F : (float) row / (heightPx - 1));
                context.fill(left + inset, top + row, right - inset, top + row + 1, rowColor);
            }
        }
    }

    @Override
    public void renderNvg(NanoVGRenderer renderer, float mouseX, float mouseY, float uiWidth, float uiHeight) {
        if (renderer.hasFont()) {
            ClientTheme theme = this.themeManager.current();
            ItemGridLayout layout = this.layout();
            boolean caretVisible = System.nanoTime() / 400000000L % 2L == 0L;
            renderer.glow(layout.panelX(), layout.panelY(), layout.panelWidth(), layout.panelHeight(), 14.0F, 17.0F, ArgbColorMath.withAlpha(-16777216, 0.45F));
            renderer.rectOutline(layout.panelX(), layout.panelY(), layout.panelWidth(), layout.panelHeight(), 14.0F, 1.4F, ArgbColorMath.withAlpha(theme.accentBright(), 0.75F));
            renderer.rectOutline(layout.panelX() + 2.2F, layout.panelY() + 2.2F, layout.panelWidth() - 4.4F, layout.panelHeight() - 4.4F, 11.8F, 1.0F, ArgbColorMath.withAlpha(theme.accentBright(), 0.13F));
            renderer.rectVaryingGradient(layout.panelX(), layout.panelY(), layout.panelWidth(), 42.0F, 14.0F, 14.0F, 0.0F, 0.0F, theme.headerTop(), theme.headerBottom());
            renderer.rectGradient(layout.panelX() + 1.0F, layout.panelY() + 42.0F - 1.5F, layout.panelWidth() - 2.0F, 1.5F, 0.75F, ArgbColorMath.withAlpha(theme.accent(), 0.85F), ArgbColorMath.withAlpha(theme.accentBright(), 0.5F), false);
            renderer.text(this.category.title(), layout.panelX() + 12.0F, layout.panelY() + 15.5F, 16.5F, theme.textPrimary());
            String hint = "Left-click: toggle   ·   Right-click: color   ·   " + this.category.enabledCount() + " active";
            renderer.text(hint, layout.panelX() + 12.0F, layout.panelY() + 30.5F, 11.5F, theme.textMuted());
            float closeX = layout.panelX() + layout.panelWidth() - 12.0F - 3.0F;
            float closeY = layout.panelY() + 18.0F;
            boolean closeHovered = Math.abs(mouseX - closeX) < 10.0F && Math.abs(mouseY - closeY) < 10.0F;
            renderer.cross(closeX - 6.0F, closeY - 6.0F, 12.0F, 1.8F, closeHovered ? theme.accentBright() : theme.textMuted());
            this.closeButtonBounds[0] = closeX - 10.0F;
            this.closeButtonBounds[1] = closeY - 10.0F;
            this.closeButtonBounds[2] = closeX + 10.0F;
            this.closeButtonBounds[3] = closeY + 10.0F;
            float searchX = layout.panelX() + 12.0F;
            float searchY = layout.panelY() + 42.0F + 4.0F;
            float searchHeight = 22.0F;
            float searchWidth = layout.panelWidth() - 24.0F - 116.0F - 8.0F;
            this.searchBounds[0] = searchX;
            this.searchBounds[1] = searchY;
            this.searchBounds[2] = searchX + searchWidth;
            this.searchBounds[3] = searchY + searchHeight;
            renderer.rect(searchX, searchY, searchWidth, searchHeight, searchHeight / 2.0F, this.searchFocused ? ArgbColorMath.withAlpha(theme.accent(), 0.16F) : ArgbColorMath.withAlpha(-16777216, 0.4F));
            renderer.rectOutline(searchX, searchY, searchWidth, searchHeight, searchHeight / 2.0F, 1.1F, ArgbColorMath.withAlpha(this.searchFocused ? theme.accentBright() : theme.accent(), this.searchFocused ? 0.9F : 0.35F));
            float searchIconX = searchX + 12.0F;
            float searchCenterY = searchY + searchHeight / 2.0F;
            renderer.circleOutline(searchIconX, searchCenterY - 1.0F, 4.0F, 1.4F, theme.textMuted());
            renderer.line(searchIconX + 3.0F, searchCenterY + 2.0F, searchIconX + 6.0F, searchCenterY + 5.0F, 1.4F, theme.textMuted());
            if (this.searchInput.length() == 0 && !this.searchFocused) {
                renderer.text("Search…  (" + this.filteredEntries.size() + " shown)", searchX + 24.0F, searchCenterY, 12.5F, theme.textDisabled());
            } else {
                float searchTextWidth = renderer.text(this.searchInput.toString(), searchX + 24.0F, searchCenterY, 12.5F, theme.textPrimary());
                if (this.searchFocused && caretVisible) {
                    renderer.rect(searchX + 24.0F + searchTextWidth + 1.5F, searchCenterY - 6.0F, 1.4F, 12.0F, 0.7F, theme.accentBright());
                }
            }
            float toggleX = searchX + searchWidth + 8.0F;
            this.selectedOnlyBounds[0] = toggleX;
            this.selectedOnlyBounds[1] = searchY;
            this.selectedOnlyBounds[2] = toggleX + 116.0F;
            this.selectedOnlyBounds[3] = searchY + searchHeight;
            boolean toggleHovered = inRect(mouseX, mouseY, this.selectedOnlyBounds);
            renderer.rect(toggleX, searchY, 116.0F, searchHeight, searchHeight / 2.0F, this.selectedOnly ? ArgbColorMath.withAlpha(theme.accent(), 0.22F) : ArgbColorMath.withAlpha(-16777216, 0.4F));
            renderer.rectOutline(toggleX, searchY, 116.0F, searchHeight, searchHeight / 2.0F, 1.1F, ArgbColorMath.withAlpha(!this.selectedOnly && !toggleHovered ? theme.accent() : theme.accentBright(), this.selectedOnly ? 0.9F : 0.4F));
            float dotX = toggleX + 13.0F;
            float dotY = searchY + searchHeight / 2.0F;
            if (this.selectedOnly) {
                renderer.circle(dotX, dotY, 4.0F, theme.statusEnabled());
                renderer.circleGlow(dotX, dotY, 4.0F, 4.0F, ArgbColorMath.withAlpha(theme.statusEnabled(), 0.5F));
            } else {
                renderer.circleOutline(dotX, dotY, 4.0F, 1.4F, theme.textMuted());
            }
            renderer.text("Selected only", toggleX + 24.0F, dotY, 11.5F, this.selectedOnly ? theme.textPrimary() : theme.textMuted());
            renderer.save();
            renderer.scissor(layout.gridX(), layout.gridY(), layout.gridWidth(), layout.gridHeight());
            int firstVisible = Math.max(0, (int) (this.scrollOffset / layout.cellSize()) * layout.columnCount());
            int visibleCount = layout.columnCount() * ((int) (layout.gridHeight() / layout.cellSize()) + 3);
            int lastVisible = Math.min(this.filteredEntries.size(), firstVisible + visibleCount);
            int hoveredCell = this.cellAt(mouseX, mouseY, layout);
            for (int cellIndex = firstVisible; cellIndex < lastVisible; cellIndex++) {
                ItemPickerEntry entry = this.filteredEntries.get(cellIndex);
                int column = cellIndex % layout.columnCount();
                int row = cellIndex / layout.columnCount();
                float cellX = layout.gridX() + column * layout.cellSize();
                float cellY = layout.gridY() - this.scrollOffset + row * layout.cellSize();
                boolean configured = entry.isConfigured();
                boolean entryEnabled = entry.isEnabled();
                if (cellIndex == hoveredCell) {
                    renderer.rect(cellX + 1.0F, cellY + 1.0F, layout.cellSize() - 2.0F, layout.cellSize() - 2.0F, 6.0F, ArgbColorMath.withAlpha(theme.accent(), 0.12F));
                }
                if (configured) {
                    int entryColor = entry.color();
                    int outlineColor = entryEnabled ? entryColor : ArgbColorMath.withAlpha(entryColor, 0.35F);
                    renderer.rectOutline(cellX + 1.5F, cellY + 1.5F, layout.cellSize() - 3.0F, layout.cellSize() - 3.0F, 6.0F, entryEnabled ? 1.8F : 1.0F, outlineColor | (entryEnabled ? -16777216 : 0));
                    renderer.rect(cellX + 4.0F, cellY + layout.cellSize() - 5.0F, layout.cellSize() - 8.0F, 2.5F, 1.0F, entryColor | 0xFF000000);
                    if (entryEnabled) {
                        renderer.circle(cellX + layout.cellSize() - 6.0F, cellY + 6.0F, 2.6F, theme.statusEnabled());
                    }
                }
            }
            renderer.restore();
            if (this.filteredEntries.isEmpty() && this.selectedOnly) {
                renderer.text("Nothing selected yet — turn off \"Selected only\" to browse.", layout.gridX() + 4.0F, layout.gridY() + 16.0F, 12.5F, theme.textDisabled());
            }
            if (this.maxScrollOffset > 0.0F) {
                float scrollbarX = layout.panelX() + layout.panelWidth() - 6.0F;
                float thumbHeight = Math.max(24.0F, layout.gridHeight() * (layout.gridHeight() / this.contentHeight(layout)));
                float thumbY = layout.gridY() + (layout.gridHeight() - thumbHeight) * (this.scrollOffset / this.maxScrollOffset);
                renderer.rect(scrollbarX, thumbY, 3.0F, thumbHeight, 1.5F, ArgbColorMath.withAlpha(theme.accent(), 0.55F));
            }
            if (this.popupColorSetting != null && this.colorPicker != null) {
                this.renderColorPopup(renderer, theme);
            } else {
                this.colorPopupBounds[0] = this.colorPopupBounds[1] = this.colorPopupBounds[2] = this.colorPopupBounds[3] = 0.0F;
            }
        }
    }

    private void renderColorPopup(NanoVGRenderer renderer, ClientTheme theme) {
        this.colorPicker.setExpanded(true);
        float popupWidth = 220.0F;
        float titleHeight = 26.0F;
        float uiWidth = NanoVGOverlayRenderer.uiWidth();
        float uiHeight = NanoVGOverlayRenderer.uiHeight();
        float pickerX = (uiWidth - popupWidth) / 2.0F + 12.0F;
        float pickerHeight = this.colorPicker.height(renderer);
        float popupHeight = titleHeight + pickerHeight + 12.0F;
        float popupX = (uiWidth - popupWidth) / 2.0F;
        float popupY = (uiHeight - popupHeight) / 2.0F;
        this.colorPopupBounds[0] = popupX;
        this.colorPopupBounds[1] = popupY;
        this.colorPopupBounds[2] = popupX + popupWidth;
        this.colorPopupBounds[3] = popupY + popupHeight;
        renderer.glow(popupX, popupY, popupWidth, popupHeight, 12.0F, 14.0F, ArgbColorMath.withAlpha(theme.accent(), 0.3F));
        renderer.rectGradient(popupX, popupY, popupWidth, popupHeight, 12.0F, theme.background(), theme.backgroundTo(), true);
        renderer.rectOutline(popupX, popupY, popupWidth, popupHeight, 12.0F, 1.4F, ArgbColorMath.withAlpha(theme.accentBright(), 0.7F));
        renderer.textGradient(this.popupTitle, popupX + 12.0F, popupY + 14.0F, 12.5F, theme.accentBright(), theme.accent());
        this.colorPicker.setBounds(pickerX, popupY + titleHeight, popupWidth - 24.0F);
        this.colorPicker.render(renderer, NanoVGOverlayRenderer.uiMouseX(), NanoVGOverlayRenderer.uiMouseY());
    }

    private int cellAt(float pointX, float pointY, ItemGridLayout layout) {
        if (!(pointX < layout.gridX()) && !(pointX > layout.gridX() + layout.gridWidth()) && !(pointY < layout.gridY()) && !(pointY > layout.gridY() + layout.gridHeight())) {
            int column = (int) ((pointX - layout.gridX()) / layout.cellSize());
            int row = (int) ((pointY - (layout.gridY() - this.scrollOffset)) / layout.cellSize());
            if (column >= 0 && column < layout.columnCount() && row >= 0) {
                int cellIndex = row * layout.columnCount() + column;
                return cellIndex >= 0 && cellIndex < this.filteredEntries.size() ? cellIndex : -1;
            } else {
                return -1;
            }
        } else {
            return -1;
        }
    }

    private float guiToUi(double guiX) {
        return NanoVGOverlayRenderer.guiToUi(guiX);
    }

    public boolean mouseClicked(Click click, boolean doubleClick) {
        float mouseX = this.guiToUi(click.comp_4798());
        float mouseY = this.guiToUi(click.comp_4799());
        ItemGridLayout layout = this.layout();
        if (this.popupColorSetting != null) {
            if (inRect(mouseX, mouseY, this.colorPopupBounds)) {
                this.colorPicker.mouseClicked(mouseX, mouseY, click.button());
            } else {
                this.closeColor();
                GuiSoundPlayer.select();
            }
            return true;
        } else {
            if (inRect(mouseX, mouseY, this.closeButtonBounds)) {
                this.close();
                return true;
            }
            if (inRect(mouseX, mouseY, this.selectedOnlyBounds)) {
                this.selectedOnly = !this.selectedOnly;
                this.filterDirty = true;
                this.searchFocused = false;
                GuiSoundPlayer.toggle(this.selectedOnly);
                return true;
            }
            if (inRect(mouseX, mouseY, this.searchBounds)) {
                this.searchFocused = true;
                GuiSoundPlayer.select();
                return true;
            }
            this.searchFocused = false;
            if (!(mouseX < layout.panelX()) && !(mouseX > layout.panelX() + layout.panelWidth()) && !(mouseY < layout.panelY()) && !(mouseY > layout.panelY() + layout.panelHeight())) {
                int cellIndex = this.cellAt(mouseX, mouseY, layout);
                if (cellIndex >= 0) {
                    ItemPickerEntry entry = this.filteredEntries.get(cellIndex);
                    if (click.button() == 1) {
                        this.openColor(entry.colorSetting(), entry.label());
                    } else if (click.button() == 0) {
                        boolean wasSelected = entry.isSelected();
                        entry.toggle();
                        GuiSoundPlayer.toggle(entry.isEnabled());
                        if (this.selectedOnly && wasSelected && !entry.isSelected()) {
                            this.filterDirty = true;
                        }
                    }
                    return true;
                } else {
                    return true;
                }
            } else {
                this.close();
                return true;
            }
        }
    }

    private void openColor(ColorSetting colorSetting, String label) {
        if (colorSetting != null) {
            this.popupColorSetting = colorSetting;
            this.popupTitle = label;
            this.colorPicker = new HsvColorPickerWidget(this.themeManager, colorSetting);
            this.colorPicker.setExpanded(true);
            this.searchFocused = false;
            GuiSoundPlayer.select();
        }
    }

    private void closeColor() {
        this.popupColorSetting = null;
        this.popupTitle = null;
        this.colorPicker = null;
    }

    public boolean mouseDragged(Click click, double offsetX, double button) {
        if (this.popupColorSetting != null && this.colorPicker != null) {
            this.colorPicker.mouseDragged(this.guiToUi(click.comp_4798()), this.guiToUi(click.comp_4799()));
        }
        return true;
    }

    public boolean mouseReleased(Click click) {
        if (this.colorPicker != null) {
            this.colorPicker.mouseReleased();
        }
        return true;
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (this.popupColorSetting == null) {
            this.scrollOffset = Math.clamp(this.scrollOffset - (float) (verticalAmount * this.layout().cellSize()), 0.0F, this.maxScrollOffset);
        }
        return true;
    }

    public boolean keyPressed(KeyInput keyInput) {
        int keyCode = keyInput.comp_4795();
        if (this.popupColorSetting != null) {
            if (this.colorPicker != null && this.colorPicker.isListening()) {
                this.colorPicker.keyPressed(keyCode);
                return true;
            } else if (keyCode == 256) {
                this.closeColor();
                return true;
            } else {
                return true;
            }
        } else if (this.searchFocused) {
            switch(keyCode) {
                case 256:
                case 257:
                case 335:
                    this.searchFocused = false;
                    break;
                case 259:
                    if (this.searchInput.length() > 0) {
                        this.searchInput.deleteCharAt(this.searchInput.length() - 1);
                        this.filterDirty = true;
                    }
            }
            return true;
        } else if (keyCode == 256) {
            this.close();
            return true;
        } else {
            return super.keyPressed(keyInput);
        }
    }

    public boolean charTyped(CharInput charInput) {
        if (this.popupColorSetting != null) {
            return true;
        }
        if (!this.searchFocused) {
            return true;
        }
        if (this.searchInput.length() >= 48) {
            return true;
        }
        char typedChar = (char) charInput.comp_4793();
        if (typedChar == ' ' || typedChar == '_' || typedChar == ':' || typedChar == '/' || typedChar >= '0' && typedChar <= '9' || typedChar >= 'a' && typedChar <= 'z' || typedChar >= 'A' && typedChar <= 'Z') {
            this.searchInput.append(Character.toLowerCase(typedChar));
            this.filterDirty = true;
        }
        return true;
    }

    public void close() {
        SixSevenClient.config().save();
        this.client.setScreen(this.parentScreen);
    }

    public boolean shouldPause() {
        return false;
    }

    public void debugSetSearch(String query) {
        this.searchInput.setLength(0);
        this.searchInput.append(query);
        this.searchFocused = true;
        this.filterDirty = true;
        this.refreshFilter();
    }

    public void debugSetSelectedOnly(boolean enabled2) {
        this.selectedOnly = enabled2;
        this.filterDirty = true;
        this.refreshFilter();
    }

    public void debugOpenColor(int slot) {
        if (slot >= 0 && slot < this.filteredEntries.size()) {
            ItemPickerEntry entry = this.filteredEntries.get(slot);
            this.openColor(entry.colorSetting(), entry.label());
        }
    }

    public int debugFilteredCount() {
        return this.filteredEntries.size();
    }

    private static boolean inRect(float pointX, float pointY, float[] bounds) {
        return pointX >= bounds[0] && pointX <= bounds[2] && pointY >= bounds[1] && pointY <= bounds[3];
    }

    static {
        cornerRadius = 14.0F;
        selectedOnlyWidth = 116.0F;
        cellPitch = 34.0F;
        panelPadding = 12.0F;
        cellSize = 34.0F;
        headerHeight = 42.0F;
    }
}
