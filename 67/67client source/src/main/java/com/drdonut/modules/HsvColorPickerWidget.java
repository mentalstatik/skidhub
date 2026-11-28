package com.drdonut.modules;

import java.nio.charset.StandardCharsets;

public class HsvColorPickerWidget extends SettingWidget {

    private static final float collapsedHeight;

    private static final float saturationValueHeight;

    private static final float hueBarHeight;

    private static final float headerHeight;

    private static final float cornerRadius;

    private final ColorSetting colorSetting;

    private final EasedFloat expandAnimation = new EasedFloat(170.0F, 0.0F);

    private boolean expanded;

    private float hue;

    private float saturation;

    private float value;

    private boolean draggingSaturationValue;

    private boolean draggingHue;

    private boolean editingHex;

    private final StringBuilder hexInput = new StringBuilder();

    public HsvColorPickerWidget(ThemeManager themeManager, ColorSetting colorSetting) {
        super(themeManager, colorSetting);
        this.colorSetting = colorSetting;
        this.syncFromSetting();
    }

    private void syncFromSetting() {
        float[] hsv = ArgbColorMath.rgbToHsv(this.colorSetting.get());
        this.hue = hsv[0];
        this.saturation = hsv[1];
        this.value = hsv[2];
    }

    public void setExpanded(boolean enabled) {
        if (enabled && !this.expanded) {
            this.syncFromSetting();
        }
        this.expanded = enabled;
    }

    public boolean isExpanded() {
        return this.expanded;
    }

    private void apply() {
        this.colorSetting.set(ArgbColorMath.hsvToRgb(this.hue, this.saturation, this.value));
    }

    @Override
    public float height(NanoVGRenderer nanoVGRenderer) {
        return 22.0F + this.expandAnimation.value() * 124.0F;
    }

    @Override
    public void render(NanoVGRenderer renderer, float mouseX, float mouseY) {
        ClientTheme clientTheme = this.theme();
        float headerCenterY = this.y + 11.0F;
        renderer.text(this.colorSetting.getName(), this.x, headerCenterY, 12.5F, clientTheme.textMuted());
        float swatchWidth = 26.0F;
        float swatchHeight = 14.0F;
        renderer.rect(this.x + this.width - swatchWidth, headerCenterY - swatchHeight / 2.0F, swatchWidth, swatchHeight, 5.0F, this.colorSetting.get() | 0xFF000000);
        renderer.rectOutline(this.x + this.width - swatchWidth, headerCenterY - swatchHeight / 2.0F, swatchWidth, swatchHeight, 5.0F, 1.0F, ArgbColorMath.withAlpha(-1, 0.25F));
        this.expandAnimation.setTarget(this.expanded ? 1.0F : 0.0F);
        float expandProgress = this.expandAnimation.value();
        if (!(expandProgress < 0.01F)) {
            renderer.save();
            renderer.scissor(this.x - 4.0F, this.y + 22.0F, this.width + 8.0F, expandProgress * 124.0F);
            renderer.alpha(expandProgress);
            float svAreaTop = this.svTop();
            int hueColor = ArgbColorMath.hsvToRgb(this.hue, 1.0F, 1.0F);
            renderer.rect(this.x, svAreaTop, this.width, 74.0F, 6.0F, hueColor);
            renderer.rectGradient(this.x, svAreaTop, this.width, 74.0F, 6.0F, -1, ArgbColorMath.withAlpha(-1, 0), false);
            renderer.rectGradient(this.x, svAreaTop, this.width, 74.0F, 6.0F, ArgbColorMath.withAlpha(-16777216, 0), -16777216, true);
            float svMarkerX = this.x + this.saturation * this.width;
            float svMarkerY = svAreaTop + (1.0F - this.value) * 74.0F;
            renderer.circle(svMarkerX, svMarkerY, 6.0F, -1);
            renderer.circle(svMarkerX, svMarkerY, 4.2F, ArgbColorMath.hsvToRgb(this.hue, this.saturation, this.value));
            float hueBarTop = this.hueTop();
            float hueSegmentWidth = this.width / 6.0F;
            for (int segment = 0; segment < 6; segment++) {
                int segmentStart = ArgbColorMath.hsvToRgb(segment * 60, 1.0F, 1.0F);
                int segmentEnd = ArgbColorMath.hsvToRgb((segment + 1) * 60 % 360 == 0 ? 359.9F : (segment + 1) * 60, 1.0F, 1.0F);
                renderer.rectGradient(this.x + segment * hueSegmentWidth, hueBarTop, hueSegmentWidth + 0.5F, 10.0F, 0.0F, segmentStart, segmentEnd, false);
            }
            renderer.rectOutline(this.x, hueBarTop, this.width, 10.0F, 5.0F, 1.5F, ArgbColorMath.withAlpha(-15988208, 0.9F));
            float hueMarkerX = this.x + this.hue / 360.0F * this.width;
            renderer.circle(hueMarkerX, hueBarTop + 5.0F, 6.0F, -1);
            renderer.circle(hueMarkerX, hueBarTop + 5.0F, 4.2F, hueColor);
            float bottomRowTop = this.bottomTop();
            renderer.rect(this.x, bottomRowTop, 30.0F, 18.0F, 5.0F, this.colorSetting.get() | 0xFF000000);
            renderer.rectOutline(this.x, bottomRowTop, 30.0F, 18.0F, 5.0F, 1.0F, ArgbColorMath.withAlpha(-1, 0.25F));
            float hexFieldX = this.x + 38.0F;
            float hexFieldWidth = this.width - 38.0F;
            int hexFieldColor = this.editingHex ? ArgbColorMath.withAlpha(clientTheme.accent(), 0.18F) : ArgbColorMath.withAlpha(-16777216, 0.45F);
            renderer.rect(hexFieldX, bottomRowTop, hexFieldWidth, 18.0F, 5.0F, hexFieldColor);
            if (this.editingHex) {
                renderer.rectOutline(hexFieldX, bottomRowTop, hexFieldWidth, 18.0F, 5.0F, 1.2F, clientTheme.accentBright());
            }
            String text = this.editingHex ? "#" + this.hexInput + (System.nanoTime() / 400000000L % 2L == 0L ? "_" : "") : this.colorSetting.hex();
            renderer.text(text, hexFieldX + 8.0F, bottomRowTop + 9.0F, 12.0F, this.editingHex ? clientTheme.textPrimary() : clientTheme.textMuted());
            renderer.restore();
        }
    }

    private float svTop() {
        return this.y + 22.0F + 2.0F;
    }

    private float hueTop() {
        return this.svTop() + 74.0F + 6.0F;
    }

    private float bottomTop() {
        return this.hueTop() + 10.0F + 6.0F;
    }

    @Override
    public boolean mouseClicked(float mouseX, float mouseY, int button) {
        if (button != 0) {
            return false;
        }
        if (mouseY >= this.y && mouseY <= this.y + 22.0F && mouseX >= this.x && mouseX <= this.x + this.width) {
            this.expanded = !this.expanded;
            if (this.expanded) {
                this.syncFromSetting();
            }
            this.editingHex = false;
            GuiSoundPlayer.select();
            return true;
        } else {
            if (!this.expanded) {
                return false;
            }
            if (inRect(mouseX, mouseY, this.x, this.svTop(), this.width, 74.0F)) {
                this.draggingSaturationValue = true;
                this.applySv(mouseX, mouseY);
                return true;
            }
            if (inRect(mouseX, mouseY, this.x, this.hueTop() - 3.0F, this.width, 16.0F)) {
                this.draggingHue = true;
                this.applyHue(mouseX);
                return true;
            }
            if (inRect(mouseX, mouseY, this.x + 38.0F, this.bottomTop(), this.width - 38.0F, 18.0F)) {
                this.editingHex = true;
                this.hexInput.setLength(0);
                GuiSoundPlayer.select();
                return true;
            }
            if (this.editingHex) {
                this.commitHex();
            }
            return false;
        }
    }

    private static boolean inRect(float x, float y, float rectX, float rectY, float rectWidth, float rectHeight) {
        return x >= rectX && x <= rectX + rectWidth && y >= rectY && y <= rectY + rectHeight;
    }

    private void applySv(float mouseX, float mouseY) {
        this.saturation = Math.clamp((mouseX - this.x) / this.width, 0.0F, 1.0F);
        this.value = 1.0F - Math.clamp((mouseY - this.svTop()) / 74.0F, 0.0F, 1.0F);
        this.apply();
    }

    private void applyHue(float mouseX) {
        this.hue = Math.clamp((mouseX - this.x) / this.width, 0.0F, 1.0F) * 359.9F;
        this.apply();
    }

    @Override
    public void mouseDragged(float mouseX, float mouseY) {
        if (this.draggingSaturationValue) {
            this.applySv(mouseX, mouseY);
        }
        if (this.draggingHue) {
            this.applyHue(mouseX);
        }
    }

    @Override
    public void mouseReleased() {
        this.draggingSaturationValue = false;
        this.draggingHue = false;
    }

    @Override
    public boolean keyPressed(int keyCode) {
        if (!this.editingHex) {
            return false;
        }
        if (keyCode == 256) {
            this.editingHex = false;
            return true;
        }
        if (keyCode == 257 || keyCode == 335) {
            this.commitHex();
            return true;
        }
        if (keyCode == 259) {
            if (!this.hexInput.isEmpty()) {
                this.hexInput.deleteCharAt(this.hexInput.length() - 1);
            }
            return true;
        } else {
            char hexDigit = hexChar(keyCode);
            if (hexDigit != 0 && this.hexInput.length() < 6) {
                this.hexInput.append(hexDigit);
                if (this.hexInput.length() == 6) {
                    this.commitHex();
                }
            }
            return true;
        }
    }

    private static char hexChar(int keyCode) {
        if (keyCode >= 48 && keyCode <= 57) {
            return (char) (48 + keyCode - 48);
        } else if (keyCode >= 320 && keyCode <= 329) {
            return (char) (48 + keyCode - 320);
        } else {
            return keyCode >= 65 && keyCode <= 70 ? (char) (65 + keyCode - 65) : '\u0000';
        }
    }

    private void commitHex() {
        this.editingHex = false;
        if (this.hexInput.length() == 6) {
            try {
                this.colorSetting.set(0xFF000000 | Integer.parseInt(this.hexInput.toString(), 16));
                this.syncFromSetting();
                GuiSoundPlayer.keybindSet();
            } catch (NumberFormatException numberFormatException) {
            }
        }
        this.hexInput.setLength(0);
    }

    @Override
    public boolean isListening() {
        return this.editingHex;
    }

    static {
        cornerRadius = 6.0F;
        headerHeight = 22.0F;
        hueBarHeight = 10.0F;
        saturationValueHeight = 74.0F;
        collapsedHeight = 22.0F;
    }
}
