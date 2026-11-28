package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.drdonut.module.Category;
import com.drdonut.module.ModuleManager;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;

public class ClickGuiScreen extends Screen implements NanoVgRenderable {

    private static final ClickGuiLayout layout;

    private final List<ClickGuiPanel> panels = new ArrayList<>();

    private final EasedFloat openAnimation = new EasedFloat(180.0F, 0.0F);

    private boolean closing;

    private final ConfigManagerOverlay configPanel = new ConfigManagerOverlay();

    private static final float FIDGET_WIDTH;

    private static final float FIDGET_HEIGHT;

    private boolean fidgetHovered;

    private static final float SEARCH_WIDTH;

    private static final float SEARCH_HEIGHT;

    private final StringBuilder searchText = new StringBuilder();

    private boolean searchFocused;

    private ClickGuiPanel draggedPanel;

    private float dragOffsetX;

    private float dragOffsetY;

    private float dragStartX;

    private float dragStartY;

    private boolean dragging;

    private ClickGuiPanel activePanel;

    private final Screen parent;

    public ClickGuiScreen() {
        this(null);
    }

    public ClickGuiScreen(Screen parent) {
        super(Text.literal("67Client ClickGUI"));
        this.parent = parent;
        layout.ensureDefaultLayout(NanoVGOverlayRenderer.uiWidth(), NanoVGOverlayRenderer.uiHeight());
        ModuleManager moduleManager = SixSevenClient.modules();
        ThemeManager themeManager = SixSevenClient.themes();
        for (Category category : Category.values()) {
            this.panels.add(new ModuleCategoryPanel(category, moduleManager, themeManager, layout));
        }
        this.panels.add(new ThemeSettingsPanel(themeManager, layout));
        this.openAnimation.setTarget(1.0F);
    }

    public void onDisplayed() {
        super.onDisplayed();
        GuiSoundPlayer.guiOpen();
    }

    public static ClickGuiLayout state() {
        return layout;
    }

    private ClickGui guiModule() {
        return SixSevenClient.modules().clickGui;
    }

    public boolean shouldPause() {
        return false;
    }

    public void close() {
        if (!this.closing) {
            this.closing = true;
            this.openAnimation.setTarget(0.0F);
            GuiSoundPlayer.guiClose();
        }
    }

    public void removed() {
        GuiBlurController.clear();
        SixSevenClient.config().save();
    }

    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        int dimAlpha = (int) (48.0F * this.openAnimation.value());
        context.fill(0, 0, this.width, this.height, dimAlpha << 24 | 394506);
        this.finishCloseIfDone();
    }

    public void tick() {
        this.finishCloseIfDone();
    }

    private void finishCloseIfDone() {
        if (this.closing && this.openAnimation.isDone()) {
            this.client.setScreen(this.parent);
        }
    }

    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
        if (this.client.world == null) {
            this.renderPanoramaBackground(context, delta);
        }
        if (this.guiModule().blur.get()) {
            GuiBlurController.set(this.guiModule().blurStrength.getFloat() * this.openAnimation.value());
            context.applyBlur();
        } else {
            GuiBlurController.clear();
        }
    }

    @Override
    public void renderNvg(NanoVGRenderer renderer, float mouseX, float mouseY, float uiWidth, float uiHeight) {
        renderer.setFontMode(this.guiModule().font.get());
        if (renderer.hasFont()) {
            float openProgress = this.openAnimation.value();
            if (!(openProgress <= 0.002F) || !this.closing) {
                renderer.save();
                renderer.alpha(openProgress);
                float openScale = 0.96F + 0.04F * openProgress;
                renderer.translate(uiWidth / 2.0F, uiHeight / 2.0F);
                renderer.scale(openScale);
                renderer.translate(-uiWidth / 2.0F, -uiHeight / 2.0F);
                String filterText = this.searchText.toString();
                for (ClickGuiPanel clickGuiPanel : this.panels) {
                    if (clickGuiPanel instanceof ModuleCategoryPanel moduleCategoryPanel) {
                        moduleCategoryPanel.setFilter(filterText);
                    }
                }
                for (int panelIndex = this.panels.size() - 1; panelIndex >= 0; panelIndex--) {
                    this.panels.get(panelIndex).render(renderer, mouseX, mouseY, uiWidth, uiHeight);
                }
                this.renderSearchBar(renderer, uiWidth);
                this.renderFidget(renderer, mouseX, mouseY, uiWidth, uiHeight);
                this.configPanel.render(renderer, mouseX, mouseY, uiWidth, uiHeight);
                renderer.restore();
            }
        }
    }

    private void renderFidget(NanoVGRenderer renderer, float mouseX, float mouseY, float uiWidth, float uiHeight) {
        ClientTheme clientTheme = SixSevenClient.themes().current();
        float fidgetLeft = fidgetX(uiWidth);
        float fidgetTop = fidgetY(uiHeight);
        boolean hovered = mouseX >= fidgetLeft && mouseX <= fidgetLeft + 118.0F && mouseY >= fidgetTop && mouseY <= fidgetTop + 28.0F;
        boolean highlighted = hovered || this.configPanel.isOpen();
        if (highlighted != this.fidgetHovered) {
            this.fidgetHovered = highlighted;
            if (highlighted) {
                GuiSoundPlayer.hover();
            }
        }
        renderer.glow(fidgetLeft, fidgetTop, 118.0F, 28.0F, 14.0F, highlighted ? 7.0F : 4.0F, ArgbColorMath.withAlpha(clientTheme.accent(), highlighted ? 0.28F : 0.14F));
        renderer.rectGradient(fidgetLeft, fidgetTop, 118.0F, 28.0F, 14.0F, clientTheme.headerTop(), clientTheme.headerBottom(), true);
        renderer.rectOutline(fidgetLeft, fidgetTop, 118.0F, 28.0F, 14.0F, 1.2F, ArgbColorMath.withAlpha(highlighted ? clientTheme.accentBright() : clientTheme.accent(), highlighted ? 0.9F : 0.4F));
        float iconX = fidgetLeft + 16.0F;
        float iconY = fidgetTop + 14.0F - 6.0F;
        renderer.rect(iconX + 3.0F, iconY + 3.0F, 11.0F, 9.0F, 2.5F, ArgbColorMath.withAlpha(clientTheme.accent(), 0.5F));
        renderer.rect(iconX, iconY, 11.0F, 9.0F, 2.5F, highlighted ? clientTheme.accentBright() : clientTheme.accent());
        renderer.text("Configs", fidgetLeft + 36.0F, fidgetTop + 14.0F, 13.5F, highlighted ? clientTheme.textPrimary() : clientTheme.textMuted());
    }

    private static float fidgetX(float uiWidth) {
        return (uiWidth - 118.0F) / 2.0F;
    }

    private static float fidgetY(float uiHeight) {
        return uiHeight - 28.0F - 14.0F;
    }

    private boolean fidgetHit(float mouseX, float mouseY) {
        float fidgetLeft = fidgetX(NanoVGOverlayRenderer.uiWidth());
        float fidgetTop = fidgetY(NanoVGOverlayRenderer.uiHeight());
        return mouseX >= fidgetLeft && mouseX <= fidgetLeft + 118.0F && mouseY >= fidgetTop && mouseY <= fidgetTop + 28.0F;
    }

    private void renderSearchBar(NanoVGRenderer renderer, float uiWidth) {
        ClientTheme clientTheme = SixSevenClient.themes().current();
        float barX = (uiWidth - 280.0F) / 2.0F;
        float barY = 19.0F;
        renderer.glow(barX, barY, 280.0F, 32.0F, 16.0F, 6.0F, ArgbColorMath.withAlpha(clientTheme.accent(), this.searchFocused ? 0.25F : 0.12F));
        renderer.rectGradient(barX, barY, 280.0F, 32.0F, 16.0F, clientTheme.headerTop(), clientTheme.headerBottom(), true);
        renderer.rectOutline(barX, barY, 280.0F, 32.0F, 16.0F, 1.2F, ArgbColorMath.withAlpha(this.searchFocused ? clientTheme.accentBright() : clientTheme.accent(), this.searchFocused ? 0.9F : 0.4F));
        float iconX = barX + 16.0F;
        float iconCenterY = barY + 16.0F;
        renderer.circleOutline(iconX, iconCenterY - 1.5F, 4.5F, 1.6F, clientTheme.textMuted());
        renderer.line(iconX + 3.4F, iconCenterY + 2.2F, iconX + 6.5F, iconCenterY + 5.4F, 1.6F, clientTheme.textMuted());
        float textX = barX + 30.0F;
        if (this.searchText.isEmpty() && !this.searchFocused) {
            renderer.text("Search modules…", textX, iconCenterY, 13.0F, clientTheme.textDisabled());
        } else {
            float textAdvance = renderer.text(this.searchText.toString(), textX, iconCenterY, 13.0F, clientTheme.textPrimary());
            if (this.searchFocused && System.nanoTime() / 400000000L % 2L == 0L) {
                renderer.rect(textX + textAdvance + 2.0F, iconCenterY - 7.0F, 1.5F, 14.0F, 0.75F, clientTheme.accentBright());
            }
        }
        if (!this.searchText.isEmpty()) {
            renderer.cross(barX + 280.0F - 26.0F, iconCenterY - 6.0F, 12.0F, 1.6F, clientTheme.textMuted());
        }
    }

    public void openSearch(String query) {
        this.searchText.setLength(0);
        this.searchText.append(query);
        this.searchFocused = true;
    }

    public ConfigManagerOverlay configPanel() {
        return this.configPanel;
    }

    private boolean searchBarHit(float mouseX, float mouseY) {
        float barX = (NanoVGOverlayRenderer.uiWidth() - 280.0F) / 2.0F;
        return mouseX >= barX && mouseX <= barX + 280.0F && mouseY >= 19.0F && mouseY <= 51.0F;
    }

    private float uiX(double guiX) {
        return NanoVGOverlayRenderer.guiToUi(guiX);
    }

    private float uiY(double guiY) {
        return NanoVGOverlayRenderer.guiToUi(guiY);
    }

    public boolean mouseClicked(Click click, boolean doubleClick) {
        float uiMouseX = this.uiX(click.comp_4798());
        float uiMouseY = this.uiY(click.comp_4799());
        NanoVGRenderer renderer = NanoVGRenderer.get();
        float uiHeight = NanoVGOverlayRenderer.uiHeight();
        if (this.configPanel.isOpen()) {
            this.configPanel.mouseClicked(uiMouseX, uiMouseY, click.button());
            return true;
        }
        if (this.fidgetHit(uiMouseX, uiMouseY)) {
            this.configPanel.open();
            GuiSoundPlayer.guiOpen();
            return true;
        }
        if (!this.searchBarHit(uiMouseX, uiMouseY)) {
            this.searchFocused = false;
            for (ClickGuiPanel panel : this.panels) {
                if (panel.isHeaderHovered(uiMouseX, uiMouseY)) {
                    this.bringToFront(panel);
                    if (click.button() == 0) {
                        this.draggedPanel = panel;
                        this.dragOffsetX = uiMouseX - panel.getX();
                        this.dragOffsetY = uiMouseY - panel.getY();
                        this.dragStartX = uiMouseX;
                        this.dragStartY = uiMouseY;
                        this.dragging = false;
                    } else {
                        panel.toggleCollapsed();
                        GuiSoundPlayer.panelCollapse();
                    }
                    return true;
                }
                if (panel.isContentHovered(renderer, uiMouseX, uiMouseY, uiHeight)) {
                    this.bringToFront(panel);
                    this.activePanel = panel;
                    panel.mouseClicked(uiMouseX, uiMouseY, click.button());
                    return true;
                }
            }
            return true;
        } else {
            float clearButtonX = (NanoVGOverlayRenderer.uiWidth() + 280.0F) / 2.0F - 26.0F;
            if (!this.searchText.isEmpty() && uiMouseX >= clearButtonX - 4.0F && uiMouseX <= clearButtonX + 16.0F) {
                this.searchText.setLength(0);
            } else {
                this.searchFocused = true;
            }
            GuiSoundPlayer.select();
            return true;
        }
    }

    public boolean mouseDragged(Click click, double offsetX, double offsetY) {
        if (this.configPanel.isOpen()) {
            return true;
        }
        float uiMouseX = this.uiX(click.comp_4798());
        float uiMouseY = this.uiY(click.comp_4799());
        if (this.draggedPanel != null) {
            if (Math.abs(uiMouseX - this.dragStartX) + Math.abs(uiMouseY - this.dragStartY) > 3.0F) {
                this.dragging = true;
            }
            if (this.dragging) {
                this.draggedPanel.setPosition(uiMouseX - this.dragOffsetX, uiMouseY - this.dragOffsetY);
            }
            return true;
        } else if (this.activePanel != null) {
            this.activePanel.mouseDragged(uiMouseX, uiMouseY);
            return true;
        } else {
            return true;
        }
    }

    public boolean mouseReleased(Click click) {
        if (this.configPanel.isOpen()) {
            return true;
        }
        if (this.draggedPanel == null) {
            if (this.activePanel != null) {
                this.activePanel.mouseReleased();
                this.activePanel = null;
            }
            return true;
        } else {
            if (!this.dragging && click.button() == 0) {
                this.draggedPanel.toggleCollapsed();
                GuiSoundPlayer.panelCollapse();
            } else if (this.dragging) {
                layout.markCustomized();
            }
            this.draggedPanel = null;
            return true;
        }
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (this.configPanel.isOpen()) {
            return true;
        }
        float uiMouseX = this.uiX(mouseX);
        float uiMouseY = this.uiY(mouseY);
        NanoVGRenderer renderer = NanoVGRenderer.get();
        float uiHeight = NanoVGOverlayRenderer.uiHeight();
        for (ClickGuiPanel panel : this.panels) {
            if (panel.isContentHovered(renderer, uiMouseX, uiMouseY, uiHeight) || panel.isHeaderHovered(uiMouseX, uiMouseY)) {
                panel.scroll(verticalAmount);
                return true;
            }
        }
        return true;
    }

    public boolean keyPressed(KeyInput input) {
        if (this.configPanel.isOpen()) {
            this.configPanel.keyPressed(input.comp_4795());
            return true;
        }
        for (ClickGuiPanel panel : this.panels) {
            if (panel.isListening()) {
                panel.keyPressed(input.comp_4795());
                return true;
            }
        }
        if (this.searchFocused) {
            switch(input.comp_4795()) {
                case 256:
                    this.searchText.setLength(0);
                    this.searchFocused = false;
                    break;
                case 257:
                case 335:
                    this.searchFocused = false;
                    break;
                case 259:
                    if (!this.searchText.isEmpty()) {
                        this.searchText.deleteCharAt(this.searchText.length() - 1);
                    }
            }
            return true;
        } else {
            if (!input.isEscape() && !this.guiModule().getKeybind().matches(input.comp_4795())) {
                return super.keyPressed(input);
            }
            this.close();
            return true;
        }
    }

    public boolean charTyped(CharInput input) {
        if (this.configPanel.isOpen()) {
            this.configPanel.charTyped(input.comp_4793());
            return true;
        }
        for (ClickGuiPanel panel : this.panels) {
            if (panel.isListening()) {
                panel.charTyped(input.comp_4793());
                return true;
            }
        }
        if (this.searchFocused && input.isValidChar()) {
            if (this.searchText.length() < 32) {
                this.searchText.append(input.asString());
            }
            return true;
        } else {
            return super.charTyped(input);
        }
    }

    private void bringToFront(ClickGuiPanel panel) {
        if (this.panels.remove(panel)) {
            this.panels.addFirst(panel);
        }
    }

    public void openBlockPicker(BlockListSetting blockListSetting) {
        BlockPickerCategory blockPickerCategory = new BlockPickerCategory(blockListSetting, () -> -16711736, "Pick Block");
        this.client.setScreen(new IconPickerScreen(this, blockPickerCategory, SixSevenClient.themes()));
    }

    public void openIconPicker(ItemListSetting itemListSetting) {
        ItemListPickerCategory itemListPickerCategory = new ItemListPickerCategory(itemListSetting);
        this.client.setScreen(new IconPickerScreen(this, itemListPickerCategory, SixSevenClient.themes()));
    }

    static {
        SEARCH_HEIGHT = 32.0F;
        SEARCH_WIDTH = 280.0F;
        FIDGET_HEIGHT = 28.0F;
        FIDGET_WIDTH = 118.0F;
        layout = new ClickGuiLayout();
    }
}
