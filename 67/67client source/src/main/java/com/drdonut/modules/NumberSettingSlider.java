package com.drdonut.modules;

import java.nio.charset.StandardCharsets;

public class NumberSettingSlider extends SettingWidget {

    public static final float rowHeight;

    private static final float trackHeight;

    private static final float knobRadius;

    private final NumberSetting numberSetting;

    private final EasedFloat valueAnimation = new EasedFloat(90.0F, 0.0F);

    private boolean dragging;

    public NumberSettingSlider(ThemeManager themeManager, NumberSetting setting) {
        super(themeManager, setting);
        this.numberSetting = setting;
        this.valueAnimation.snapTo((float) setting.getNormalized());
    }

    @Override
    public float height(NanoVGRenderer renderer) {
        return 27.0F;
    }

    @Override
    public void render(NanoVGRenderer renderer, float mouseX, float mouseY) {
        ClientTheme clientTheme = this.theme();
        float labelY = this.y + 8.0F;
        renderer.text(this.numberSetting.getName(), this.x, labelY, 12.5F, clientTheme.textMuted());
        String formatted = this.numberSetting.formatValue();
        renderer.text(formatted, this.x + this.width - renderer.textWidth(formatted, 12.5F), labelY, 12.5F, clientTheme.textPrimary());
        float trackY = this.y + 27.0F - 5.0F - 5.0F;
        this.valueAnimation.setTarget((float) this.numberSetting.getNormalized());
        float normalized = Math.clamp(this.valueAnimation.value(), 0.0F, 1.0F);
        renderer.rect(this.x, trackY, this.width, 5.0F, 2.5F, ArgbColorMath.withAlpha(-16777216, 0.45F));
        float fillWidth = Math.max(5.0F, normalized * this.width);
        renderer.rectGradient(this.x, trackY, fillWidth, 5.0F, 2.5F, clientTheme.accent(), clientTheme.accentBright(), false);
        float knobX = this.x + normalized * (this.width - 5.0F) + 2.5F;
        if (this.dragging) {
            renderer.circleGlow(knobX, trackY + 2.5F, 5.0F, 5.0F, clientTheme.accentHover());
        }
        renderer.circle(knobX, trackY + 2.5F, 5.0F, -1);
    }

    @Override
    public boolean mouseClicked(float mouseX, float mouseY, int button) {
        if (button == 0 && this.contains(mouseX, mouseY) && !(mouseY < this.y + 10.0F)) {
            this.dragging = true;
            this.applyMouse(mouseX);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void mouseDragged(float mouseX, float mouseY) {
        if (this.dragging) {
            this.applyMouse(mouseX);
        }
    }

    @Override
    public void mouseReleased() {
        this.dragging = false;
    }

    private void applyMouse(float mouseX) {
        double previousNormalized = this.numberSetting.getNormalized();
        this.numberSetting.setNormalized((mouseX - this.x) / this.width);
        if (this.numberSetting.getNormalized() != previousNormalized) {
            GuiSoundPlayer.sliderTick((float) this.numberSetting.getNormalized());
        }
    }

    static {
        knobRadius = 5.0F;
        trackHeight = 5.0F;
        rowHeight = 27.0F;
    }
}
