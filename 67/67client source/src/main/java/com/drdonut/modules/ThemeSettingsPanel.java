package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ThemeSettingsPanel extends ClickGuiPanel {

    private static final float themeRowHeight;

    private static final float addThemeRowHeight;

    private static final float sectionHeaderHeight;

    private final HsvColorPickerWidget accentColorPicker;

    private final ColorSetting accentColorSetting;

    private final List<SettingWidget> soundSettingWidgets = new ArrayList<>();

    private static final int startupSoundSectionIndex;

    private int hoveredRowIndex = -1;

    private float themeListTop = Float.MIN_VALUE;

    public ThemeSettingsPanel(ThemeManager themeManager, ClickGuiLayout clickGuiLayout) {
        super(themeManager, clickGuiLayout.panel("__themes__"));
        this.accentColorSetting = new ColorSetting("Accent", "Custom theme accent color", themeManager.current().accent()) {

            public void setAccentFromPicker(Integer color) {
                super.set(color);
                ClientTheme clientTheme = themeManager.current();
                if (clientTheme.isCustom()) {
                    clientTheme.setAccent(color | 0xFF000000);
                }
            }
        };
        this.accentColorPicker = new HsvColorPickerWidget(themeManager, this.accentColorSetting);
        GuiSoundSettings guiSoundSettings = SixSevenClient.sounds();
        if (guiSoundSettings != null) {
            for (Setting soundSetting : guiSoundSettings.all()) {
                if (soundSetting instanceof NumberSetting setting) {
                    this.soundSettingWidgets.add(new NumberSettingSlider(themeManager, setting));
                } else if (soundSetting instanceof BoolSetting boolSetting) {
                    this.soundSettingWidgets.add(new BooleanSettingWidget(themeManager, boolSetting));
                }
            }
        }
    }

    @Override
    protected String title() {
        return "Themes";
    }

    @Override
    protected float contentHeight(NanoVGRenderer nanoVGRenderer) {
        float height = 12.0F + this.themeManager.getThemes().size() * 26.0F + 28.0F;
        if (this.themeManager.current().isCustom()) {
            height += this.accentColorPicker.height(nanoVGRenderer) + 6.0F;
        }
        height += 48.0F;
        for (SettingWidget widget : this.soundSettingWidgets) {
            height += widget.height(nanoVGRenderer) + 3.0F;
        }
        return height;
    }

    @Override
    protected void renderContent(NanoVGRenderer renderer, float y, float mouseX, float mouseY, float viewportTop, float viewportBottom) {
        this.themeListTop = y;
        ClientTheme activeTheme = this.themeManager.current();
        float cursorY = y;
        int rowIndex = 0;
        int hoveredIndex = -1;
        for (ClientTheme theme : this.themeManager.getThemes()) {
            float rowFade = this.viewportFadeAlpha(cursorY, cursorY + 26.0F, viewportTop, viewportBottom);
            renderer.save();
            renderer.alpha(rowFade);
            boolean selected = theme == activeTheme;
            boolean hovered = mouseY >= cursorY && mouseY <= cursorY + 26.0F && mouseX >= this.panelState.x + 6.0F && mouseX <= this.panelState.x + 210.0F - 6.0F;
            if (hovered) {
                hoveredIndex = rowIndex;
            }
            rowIndex++;
            if (selected || hovered) {
                renderer.rect(this.panelState.x + 6.0F, cursorY, 198.0F, 26.0F, 7.0F, ArgbColorMath.withAlpha(this.currentTheme().accent(), selected ? 0.16F : 0.08F));
            }
            float rowCenterY = cursorY + 13.0F;
            renderer.circle(this.panelState.x + 20.0F, rowCenterY, 6.0F, theme.accent());
            if (selected) {
                renderer.rectOutline(this.panelState.x + 20.0F - 9.0F, rowCenterY - 9.0F, 18.0F, 18.0F, 9.0F, 1.5F, this.currentTheme().accentBright());
            }
            renderer.text(theme.getName(), this.panelState.x + 36.0F, rowCenterY, 13.5F, selected ? this.currentTheme().textPrimary() : this.currentTheme().textMuted());
            if (theme.isCustom()) {
                renderer.cross(this.panelState.x + 210.0F - 28.0F, rowCenterY - 6.0F, 12.0F, 1.6F, this.currentTheme().textDisabled());
            }
            renderer.restore();
            cursorY += 26.0F;
        }
        if (activeTheme.isCustom()) {
            this.accentColorPicker.setBounds(this.panelState.x + 14.0F, cursorY + 3.0F, 182.0F);
            this.accentColorPicker.render(renderer, mouseX, mouseY);
            cursorY += this.accentColorPicker.height(renderer) + 6.0F;
        }
        float addRowFade = this.viewportFadeAlpha(cursorY, cursorY + 28.0F, viewportTop, viewportBottom);
        renderer.save();
        renderer.alpha(addRowFade);
        boolean addRowHovered = mouseY >= cursorY && mouseY <= cursorY + 28.0F - 4.0F && mouseX >= this.panelState.x + 6.0F && mouseX <= this.panelState.x + 210.0F - 6.0F;
        renderer.rect(this.panelState.x + 6.0F, cursorY, 198.0F, 24.0F, 7.0F, ArgbColorMath.withAlpha(this.currentTheme().accent(), addRowHovered ? 0.22F : 0.12F));
        String text = "+  Add Custom";
        renderer.text(text, this.panelState.x + (210.0F - renderer.textWidth(text, 13.0F)) / 2.0F, cursorY + 12.0F, 13.0F, addRowHovered ? this.currentTheme().accentBright() : this.currentTheme().textPrimary());
        renderer.restore();
        if (addRowHovered) {
            hoveredIndex = 999;
        }
        cursorY += 28.0F;
        cursorY = this.renderSectionHeader(renderer, "Sounds", cursorY, viewportTop, viewportBottom);
        for (int widgetIndex = 0; widgetIndex < this.soundSettingWidgets.size(); widgetIndex++) {
            if (widgetIndex == 5) {
                cursorY = this.renderSectionHeader(renderer, "Startup Sound", cursorY, viewportTop, viewportBottom);
            }
            SettingWidget widget = this.soundSettingWidgets.get(widgetIndex);
            widget.setBounds(this.panelState.x + 14.0F, cursorY, 182.0F);
            float widgetFade = this.viewportFadeAlpha(cursorY, cursorY + widget.height(renderer), viewportTop, viewportBottom);
            renderer.save();
            renderer.alpha(widgetFade);
            widget.render(renderer, mouseX, mouseY);
            renderer.restore();
            cursorY += widget.height(renderer) + 3.0F;
        }
        if (hoveredIndex != this.hoveredRowIndex && hoveredIndex != -1) {
            GuiSoundPlayer.hover();
        }
        this.hoveredRowIndex = hoveredIndex;
    }

    private float renderSectionHeader(NanoVGRenderer renderer, String title, float cursorY, float viewportTop, float viewportBottom) {
        float sectionFade = this.viewportFadeAlpha(cursorY, cursorY + 24.0F, viewportTop, viewportBottom);
        renderer.save();
        renderer.alpha(sectionFade);
        float textY = cursorY + 12.0F + 3.0F;
        renderer.textGradient(title.toUpperCase(Locale.ROOT), this.panelState.x + 14.0F, textY, 12.0F, this.currentTheme().accentBright(), this.currentTheme().accent());
        float lineX = this.panelState.x + 14.0F + renderer.textWidth(title.toUpperCase(Locale.ROOT), 12.0F) + 8.0F;
        renderer.rect(lineX, textY - 0.5F, Math.max(0.0F, this.panelState.x + 210.0F - 14.0F - lineX), 1.0F, 0.5F, ArgbColorMath.withAlpha(this.currentTheme().accent(), 0.3F));
        renderer.restore();
        return cursorY + 24.0F;
    }

    @Override
    public boolean mouseClicked(float mouseX, float mouseY, int button) {
        if (this.accentColorPicker.mouseClicked(mouseX, mouseY, button)) {
            return true;
        }
        for (SettingWidget widget : this.soundSettingWidgets) {
            if (widget.mouseClicked(mouseX, mouseY, button)) {
                return true;
            }
        }
        if (button != 0) {
            return false;
        }
        float cursorY = this.themeListTop();
        if (cursorY == Float.MIN_VALUE) {
            return false;
        }
        for (ClientTheme theme : this.themeManager.getThemes()) {
            if (mouseY >= cursorY && mouseY <= cursorY + 26.0F && mouseX >= this.panelState.x + 6.0F && mouseX <= this.panelState.x + 210.0F - 6.0F) {
                if (theme.isCustom() && mouseX >= this.panelState.x + 210.0F - 34.0F) {
                    this.themeManager.removeCustom(theme);
                } else {
                    this.themeManager.select(theme);
                    if (theme.isCustom()) {
                        this.accentColorSetting.set(theme.accent());
                    }
                }
                return true;
            }
            cursorY += 26.0F;
        }
        if (this.themeManager.current().isCustom()) {
            cursorY += this.accentColorPicker.height(null) + 6.0F;
        }
        if (mouseY >= cursorY && mouseY <= cursorY + 28.0F - 4.0F && mouseX >= this.panelState.x + 6.0F && mouseX <= this.panelState.x + 210.0F - 6.0F) {
            ClientTheme theme = this.themeManager.addCustom(this.themeManager.current().accent());
            this.themeManager.select(theme);
            this.accentColorSetting.set(theme.accent());
            return true;
        } else {
            return false;
        }
    }

    private float themeListTop() {
        return this.themeListTop;
    }

    @Override
    public void mouseDragged(float mouseX, float mouseY) {
        this.accentColorPicker.mouseDragged(mouseX, mouseY);
        for (SettingWidget widget : this.soundSettingWidgets) {
            widget.mouseDragged(mouseX, mouseY);
        }
    }

    @Override
    public void mouseReleased() {
        this.accentColorPicker.mouseReleased();
        for (SettingWidget widget : this.soundSettingWidgets) {
            widget.mouseReleased();
        }
    }

    @Override
    public boolean keyPressed(int keyCode) {
        return this.accentColorPicker.keyPressed(keyCode);
    }

    @Override
    public boolean isListening() {
        return this.accentColorPicker.isListening();
    }

    static {
        startupSoundSectionIndex = 5;
        sectionHeaderHeight = 24.0F;
        addThemeRowHeight = 28.0F;
        themeRowHeight = 26.0F;
    }
}
