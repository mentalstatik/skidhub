package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;

public class CustomCrosshair extends Module {

    private static final int HOT_PINK;

    public final ModeSetting style;

    public final NumberSetting size;

    public final NumberSetting thickness;

    public final NumberSetting gap;

    public final ColorSetting color;

    public final BoolSetting rainbow;

    public final BoolSetting centerDot;

    public final BoolSetting outline;

    public final BoolSetting glow;

    public final BoolSetting hideVanilla;

    public CustomCrosshair() {
        super("CustomCrosshair", "Draws a custom crosshair", Category.MISC);
        String name = "Style";
        String description = "Crosshair shape";
        String defaultValue = "Cross";
        String[] options = new String[] { "Dot", "Cross", "Circle", "T-Shape", "Brackets", "Chevron", "67" };
        this.style = this.addSetting(new ModeSetting(name, description, defaultValue, options));
        this.size = this.addSetting(new NumberSetting("Size", "Overall crosshair size", 7.0, 2.0, 24.0, 1.0, "px"));
        this.thickness = this.addSetting(new NumberSetting("Thickness", "Line / dot thickness", 2.0, 1.0, 6.0, 0.5, "px"));
        this.gap = this.addSetting(new NumberSetting("Gap", "Center gap for line styles", 3.0, 0.0, 12.0, 1.0, "px"));
        this.color = this.addSetting(new ColorSetting("Color", "Crosshair color", -49508));
        this.rainbow = this.addSetting(new BoolSetting("Rainbow", "Cycle through the rainbow", false));
        this.centerDot = this.addSetting(new BoolSetting("Center Dot", "Add a filled dot at the very center", false));
        this.outline = this.addSetting(new BoolSetting("Outline", "Dark border for contrast on any background", true));
        this.glow = this.addSetting(new BoolSetting("Glow", "Soft glow behind the crosshair", true));
        this.hideVanilla = this.addSetting(new BoolSetting("Hide Vanilla", "Hide Minecraft's default crosshair", true));
    }

    public boolean shouldHideVanilla() {
        return this.isEnabled() && this.hideVanilla.get();
    }

    private int resolveColor() {
        if (this.rainbow.get()) {
            float hue = (float) (System.nanoTime() % 3000000000L) / 3.0E9F;
            return 0xFF000000 | ArgbColorMath.hsvToRgb(hue, 0.85F, 1.0F) & 16777215;
        } else {
            return this.color.get();
        }
    }

    public void render(NanoVGRenderer renderer, float mouseX, float mouseY) {
        int crosshairColor = this.resolveColor();
        int outlineColor = this.outline.get() ? -1342177280 : 0;
        float thicknessValue = this.thickness.getFloat();
        float sizeValue = this.size.getFloat();
        float gapValue = this.gap.getFloat();
        if (this.glow.get()) {
            renderer.circleGlow(mouseX, mouseY, sizeValue + 2.0F, 6.0F, ArgbColorMath.withAlpha(crosshairColor, 0.45F));
        }
        switch((String) this.style.get()) {
            case "Dot":
                this.dot(renderer, mouseX, mouseY, Math.max(1.5F, sizeValue * 0.35F), crosshairColor, outlineColor);
                break;
            case "Cross":
                this.cross(renderer, mouseX, mouseY, sizeValue, thicknessValue, gapValue, crosshairColor, outlineColor, true, true);
                break;
            case "T-Shape":
                this.cross(renderer, mouseX, mouseY, sizeValue, thicknessValue, gapValue, crosshairColor, outlineColor, false, true);
                break;
            case "Circle":
                this.ring(renderer, mouseX, mouseY, sizeValue, thicknessValue, crosshairColor, outlineColor);
                break;
            case "Brackets":
                this.brackets(renderer, mouseX, mouseY, sizeValue, thicknessValue, gapValue, crosshairColor, outlineColor);
                break;
            case "Chevron":
                if (outlineColor != 0) {
                    renderer.chevron(mouseX, mouseY + sizeValue * 0.15F, sizeValue + 2.0F, thicknessValue + 2.0F, outlineColor, true);
                }
                renderer.chevron(mouseX, mouseY + sizeValue * 0.15F, sizeValue, thicknessValue, crosshairColor, true);
                break;
            case "67":
                this.logo(renderer, mouseX, mouseY, sizeValue, crosshairColor);
                break;
            default:
                this.cross(renderer, mouseX, mouseY, sizeValue, thicknessValue, gapValue, crosshairColor, outlineColor, true, true);
        }
        if (this.centerDot.get() && !this.style.is("Dot") && !this.style.is("67")) {
            this.dot(renderer, mouseX, mouseY, Math.max(1.2F, thicknessValue * 0.8F), crosshairColor, outlineColor);
        }
    }

    private void dot(NanoVGRenderer renderer, float centerX, float centerY, float radius, int fillColor, int outlineColor) {
        if (outlineColor != 0) {
            renderer.circle(centerX, centerY, radius + 1.0F, outlineColor);
        }
        renderer.circle(centerX, centerY, radius, fillColor);
    }

    private void ring(NanoVGRenderer renderer, float centerX, float centerY, float radius, float lineWidth, int lineColor, int outlineColor) {
        if (outlineColor != 0) {
            renderer.circleOutline(centerX, centerY, radius, lineWidth + 2.0F, outlineColor);
        }
        renderer.circleOutline(centerX, centerY, radius, lineWidth, lineColor);
    }

    private void cross(NanoVGRenderer renderer, float centerX, float centerY, float length, float thickness, float gap, int lineColor, int outlineColor, boolean drawTop, boolean drawBottom) {
        if (outlineColor != 0) {
            this.segments(renderer, centerX, centerY, length, thickness + 2.0F, gap, outlineColor, drawTop, drawBottom);
        }
        this.segments(renderer, centerX, centerY, length, thickness, gap, lineColor, drawTop, drawBottom);
    }

    private void segments(NanoVGRenderer renderer, float centerX, float centerY, float length, float thickness, float gap, int lineColor, boolean drawTop, boolean drawBottom) {
        renderer.line(centerX + gap, centerY, centerX + gap + length, centerY, thickness, lineColor);
        renderer.line(centerX - gap, centerY, centerX - gap - length, centerY, thickness, lineColor);
        if (drawTop) {
            renderer.line(centerX, centerY - gap, centerX, centerY - gap - length, thickness, lineColor);
        }
        if (drawBottom) {
            renderer.line(centerX, centerY + gap, centerX, centerY + gap + length, thickness, lineColor);
        }
    }

    private void brackets(NanoVGRenderer renderer, float centerX, float centerY, float size, float thickness, float gap, int lineColor, int outlineColor) {
        float offset = Math.max(2.0F, size * 0.5F);
        float armLength = size + gap * 0.4F;
        if (outlineColor != 0) {
            this.drawBrackets(renderer, centerX, centerY, armLength, offset, thickness + 2.0F, outlineColor);
        }
        this.drawBrackets(renderer, centerX, centerY, armLength, offset, thickness, lineColor);
    }

    private void drawBrackets(NanoVGRenderer renderer, float centerX, float centerY, float offset, float armLength, float thickness, int lineColor) {
        renderer.line(centerX - offset, centerY - offset, centerX - offset + armLength, centerY - offset, thickness, lineColor);
        renderer.line(centerX - offset, centerY - offset, centerX - offset, centerY - offset + armLength, thickness, lineColor);
        renderer.line(centerX + offset, centerY - offset, centerX + offset - armLength, centerY - offset, thickness, lineColor);
        renderer.line(centerX + offset, centerY - offset, centerX + offset, centerY - offset + armLength, thickness, lineColor);
        renderer.line(centerX - offset, centerY + offset, centerX - offset + armLength, centerY + offset, thickness, lineColor);
        renderer.line(centerX - offset, centerY + offset, centerX - offset, centerY + offset - armLength, thickness, lineColor);
        renderer.line(centerX + offset, centerY + offset, centerX + offset - armLength, centerY + offset, thickness, lineColor);
        renderer.line(centerX + offset, centerY + offset, centerX + offset, centerY + offset - armLength, thickness, lineColor);
    }

    private void logo(NanoVGRenderer renderer, float centerX, float centerY, float size, int textColor) {
        float fontSize = size * 2.4F;
        float labelWidth = renderer.textWidth("67", fontSize);
        float textX = centerX - labelWidth / 2.0F;
        renderer.textGlow("67", textX, centerY, fontSize, ArgbColorMath.withAlpha(-49508, 0.6F));
        renderer.text("67", textX, centerY, fontSize, textColor);
    }

    static {
        HOT_PINK = -49508;
    }
}
