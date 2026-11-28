package com.drdonut.modules;

import java.nio.charset.StandardCharsets;

public class BooleanSettingWidget extends SettingWidget {

    public static final float WIDGET_HEIGHT;

    private static final float CHECKBOX_SIZE;

    private final BoolSetting setting;

    private final EasedFloat toggleAnimation = new EasedFloat(150.0F, 0.0F);

    public BooleanSettingWidget(ThemeManager themeManager, BoolSetting setting) {
        super(themeManager, setting);
        this.setting = setting;
        this.toggleAnimation.snapTo(setting.get() ? 1.0F : 0.0F);
    }

    @Override
    public float height(NanoVGRenderer renderer) {
        return 22.0F;
    }

    @Override
    public void render(NanoVGRenderer renderer, float mouseX, float mouseY) {
        ClientTheme clientTheme = this.theme();
        float labelY = this.y + 11.0F;
        renderer.text(this.setting.getName(), this.x, labelY, 12.5F, clientTheme.textMuted());
        this.toggleAnimation.setTarget(this.setting.get() ? 1.0F : 0.0F);
        float progress = this.toggleAnimation.value();
        float boxX = this.x + this.width - 14.0F;
        float boxY = labelY - 7.0F;
        int color = ArgbColorMath.lerp(ArgbColorMath.withAlpha(-16777216, 0.45F), clientTheme.accent(), progress);
        renderer.rect(boxX, boxY, 14.0F, 14.0F, 4.0F, color);
        if (progress > 0.02F) {
            renderer.save();
            renderer.alpha(progress);
            renderer.checkmark(boxX, boxY, 14.0F, 2.0F, -1);
            renderer.restore();
        }
        if (progress < 0.98F) {
            renderer.save();
            renderer.alpha(1.0F - progress);
            renderer.cross(boxX, boxY, 14.0F, 1.8F, clientTheme.textDisabled());
            renderer.restore();
        }
    }

    @Override
    public boolean mouseClicked(float mouseX, float mouseY, int button) {
        if (button == 0 && this.contains(mouseX, mouseY)) {
            this.setting.toggle();
            GuiSoundPlayer.checkbox(this.setting.get());
            return true;
        } else {
            return false;
        }
    }

    static {
        CHECKBOX_SIZE = 14.0F;
        WIDGET_HEIGHT = 22.0F;
    }
}
