package com.drdonut.modules;

import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class ModuleSettingsPanel {

    public static final float HEADER_HEIGHT;

    private static final float HEADER_RADIUS;

    private static final float SETTING_HORIZONTAL_INSET;

    private final Module module;

    private final ThemeManager themes;

    private final ClickGuiLayout layoutState;

    private final String expansionKey;

    private final List<SettingWidget> settingWidgets = new ArrayList<>();

    private final EasedFloat hoverAnimation = new EasedFloat(140.0F, 0.0F);

    private final EasedFloat enabledAnimation = new EasedFloat(160.0F, 0.0F);

    private final EasedFloat expansionAnimation;

    private float x;

    private float y;

    private float width;

    public ModuleSettingsPanel(Module module, ThemeManager themeManager, ClickGuiLayout clickGuiLayout) {
        this.module = module;
        this.themes = themeManager;
        this.layoutState = clickGuiLayout;
        this.expansionKey = module.getName() + "@" + module.getCategory().name();
        this.expansionAnimation = new EasedFloat(190.0F, clickGuiLayout.isExpanded(this.expansionKey) ? 1.0F : 0.0F);
        this.enabledAnimation.snapTo(module.isEnabled() ? 1.0F : 0.0F);
        for (Setting set : module.getSettings()) {
            if (set instanceof BoolSetting setting) {
                this.settingWidgets.add(new BooleanSettingWidget(themeManager, setting));
            } else if (set instanceof NumberSetting numberSetting) {
                this.settingWidgets.add(new NumberSettingSlider(themeManager, numberSetting));
            } else if (set instanceof ModeSetting modeSetting) {
                this.settingWidgets.add(new EnumSettingWidget(themeManager, modeSetting));
            } else if (set instanceof ColorSetting colorSetting) {
                this.settingWidgets.add(new HsvColorPickerWidget(themeManager, colorSetting));
            } else if (set instanceof BlockListSetting blockListSetting) {
                this.settingWidgets.add(new BlockListSettingWidget(themeManager, blockListSetting));
            } else if (set instanceof ItemListSetting itemListSetting) {
                this.settingWidgets.add(new ItemListPickerWidget(themeManager, itemListSetting));
            } else if (set instanceof TextSetting textSetting) {
                this.settingWidgets.add(new WidgetBase(themeManager, textSetting));
            } else if (set instanceof KeybindSetting keybindSetting) {
                this.settingWidgets.add(new KeybindSettingWidget(themeManager, keybindSetting));
            }
        }
        this.settingWidgets.add(new KeybindSettingWidget(themeManager, module.getKeybind()));
    }

    public Module module() {
        return this.module;
    }

    public void setBounds(float x, float y, float width) {
        this.x = x;
        this.y = y;
        this.width = width;
    }

    private float settingsHeight(NanoVGRenderer nanoVGRenderer) {
        float totalHeight = 6.0F;
        for (SettingWidget widget : this.settingWidgets) {
            if (widget.isVisible()) {
                totalHeight += widget.height(nanoVGRenderer) + 3.0F;
            }
        }
        return totalHeight + 3.0F;
    }

    public float height(NanoVGRenderer nanoVGRenderer) {
        float expansion = this.expansionAnimation.value();
        return 30.0F + (expansion <= 0.005F ? 0.0F : expansion * this.settingsHeight(nanoVGRenderer));
    }

    public void render(NanoVGRenderer nanoVGRenderer, float mouseX, float mouseY, float alpha) {
        ClientTheme theme = this.theme();
        boolean hovered = mouseX >= this.x && mouseX <= this.x + this.width && mouseY >= this.y && mouseY <= this.y + 30.0F;
        if (hovered && this.hoverAnimation.getTarget() < 0.5F) {
            GuiSoundPlayer.hover();
        }
        this.hoverAnimation.setTarget(hovered ? 1.0F : 0.0F);
        this.enabledAnimation.setTarget(this.module.isEnabled() ? 1.0F : 0.0F);
        float hover = this.hoverAnimation.value();
        float active = this.enabledAnimation.value();
        float expansion = this.expansionAnimation.value();
        nanoVGRenderer.save();
        nanoVGRenderer.alpha(alpha);
        if (active > 0.01F) {
            nanoVGRenderer.save();
            nanoVGRenderer.alpha(active);
            nanoVGRenderer.rect(this.x, this.y, this.width, 30.0F, 8.0F, theme.moduleActiveFill());
            nanoVGRenderer.glow(this.x, this.y, this.width, 30.0F, 8.0F, 4.0F, ArgbColorMath.withAlpha(theme.accent(), 0.16F * active));
            nanoVGRenderer.restore();
        }
        if (hover > 0.01F) {
            nanoVGRenderer.rect(this.x, this.y, this.width, 30.0F, 8.0F, ArgbColorMath.withAlpha(theme.accent(), 0.1F * hover));
        }
        float headerCenterY = this.y + 15.0F;
        if (active > 0.01F) {
            nanoVGRenderer.save();
            nanoVGRenderer.alpha(active);
            nanoVGRenderer.textGlow(this.module.getName(), this.x + 10.0F, headerCenterY, 14.5F, ArgbColorMath.withAlpha(theme.accent(), 0.75F));
            nanoVGRenderer.textGradient(this.module.getName(), this.x + 10.0F, headerCenterY, 14.5F, theme.accentBright(), theme.accent());
            nanoVGRenderer.restore();
        }
        if (active < 0.99F) {
            nanoVGRenderer.save();
            nanoVGRenderer.alpha(1.0F - active);
            int titleColor = ArgbColorMath.lerp(theme.textMuted(), theme.textPrimary(), hover);
            nanoVGRenderer.text(this.module.getName(), this.x + 10.0F, headerCenterY, 14.5F, titleColor);
            nanoVGRenderer.restore();
        }
        float statusDotX = this.x + this.width - 12.0F;
        int statusColor = ArgbColorMath.lerp(theme.statusDisabled(), theme.statusEnabled(), active);
        if (active > 0.3F) {
            nanoVGRenderer.circleGlow(statusDotX, headerCenterY, 3.0F, 4.0F, ArgbColorMath.withAlpha(statusColor, 0.5F * active));
        }
        nanoVGRenderer.circle(statusDotX, headerCenterY, 3.0F, statusColor);
        if (expansion > 0.005F) {
            float panelHeight = this.settingsHeight(nanoVGRenderer) * expansion;
            nanoVGRenderer.save();
            nanoVGRenderer.scissor(this.x, this.y + 30.0F, this.width, panelHeight);
            nanoVGRenderer.alpha(expansion);
            nanoVGRenderer.rect(this.x + 4.0F, this.y + 30.0F - 4.0F, this.width - 8.0F, panelHeight + 0.0F, 6.0F, ArgbColorMath.withAlpha(-15988208, 0.55F));
            float widgetY = this.y + 30.0F + 6.0F;
            for (SettingWidget widget : this.settingWidgets) {
                if (widget.isVisible()) {
                    widget.setBounds(this.x + 12.0F, widgetY, this.width - 24.0F);
                    widget.render(nanoVGRenderer, mouseX, mouseY);
                    widgetY += widget.height(nanoVGRenderer) + 3.0F;
                }
            }
            nanoVGRenderer.restore();
        }
        nanoVGRenderer.restore();
    }

    private ClientTheme theme() {
        return this.themes.current();
    }

    public boolean mouseClicked(float mouseX, float mouseY, int button) {
        if (mouseX >= this.x && mouseX <= this.x + this.width && mouseY >= this.y && mouseY <= this.y + 30.0F) {
            if (button == 0) {
                this.module.toggle();
                GuiSoundPlayer.toggle(this.module.isEnabled());
            } else if (button == 1) {
                boolean willExpand = !(this.expansionAnimation.getTarget() > 0.5F);
                this.expansionAnimation.setTarget(willExpand ? 1.0F : 0.0F);
                this.layoutState.setExpanded(this.expansionKey, willExpand);
                GuiSoundPlayer.select();
            }
            return true;
        } else if (this.expansionAnimation.getTarget() > 0.5F && mouseY >= this.y + 30.0F && mouseY <= this.y + this.height(null)) {
            for (SettingWidget widget : this.settingWidgets) {
                if (widget.isVisible() && widget.mouseClicked(mouseX, mouseY, button)) {
                    return true;
                }
            }
            return mouseX >= this.x && mouseX <= this.x + this.width;
        } else {
            return false;
        }
    }

    public void mouseDragged(float mouseX, float mouseY) {
        for (SettingWidget widget : this.settingWidgets) {
            widget.mouseDragged(mouseX, mouseY);
        }
    }

    public void mouseReleased() {
        for (SettingWidget widget : this.settingWidgets) {
            widget.mouseReleased();
        }
    }

    public boolean keyPressed(int keyCode) {
        for (SettingWidget widget : this.settingWidgets) {
            if (widget.keyPressed(keyCode)) {
                return true;
            }
        }
        return false;
    }

    public boolean charTyped(int codePoint) {
        for (SettingWidget widget : this.settingWidgets) {
            if (widget.charTyped(codePoint)) {
                return true;
            }
        }
        return false;
    }

    public boolean isListening() {
        for (SettingWidget widget : this.settingWidgets) {
            if (widget.isListening()) {
                return true;
            }
        }
        return false;
    }

    static {
        SETTING_HORIZONTAL_INSET = 12.0F;
        HEADER_RADIUS = 8.0F;
        HEADER_HEIGHT = 30.0F;
    }
}
