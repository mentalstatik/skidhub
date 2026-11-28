package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class CustomGlint extends Module {

    public final ModeSetting style;

    public final ModeSetting mode;

    public final ColorSetting color;

    public final NumberSetting strength;

    public final NumberSetting speed;

    public CustomGlint() {
        super("CustomGlint", "Recolors or restyles the enchantment glint", Category.MISC);
        String name = "Style";
        String description = "Glint texture. Default recolors the vanilla foil; the rest are custom patterns";
        String defaultMode = "Default";
        String[] modes = new String[] { "Default", "Ender", "Void", "Galaxy", "Toxic", "Amethyst", "Cyber", "Solar", "Prismatic", "Abyss" };
        this.style = this.addSetting(new ModeSetting(name, description, defaultMode, modes));
        this.mode = this.addSetting(new ModeSetting("Mode", "Where the glint color comes from", "Solid", "Solid", "Rainbow", "Theme"));
        this.color = this.addSetting(new ColorSetting("Color", "Glint color", -49508));
        this.strength = this.addSetting(new NumberSetting("Strength", "Glint intensity", 60.0, 0.0, 100.0, 5.0, "%"));
        this.speed = this.addSetting(new NumberSetting("Speed", "Rainbow cycle speed", 100.0, 10.0, 300.0, 10.0, "%"));
        this.mode.visibleWhen(() -> this.style.is("Default"));
        this.color.visibleWhen(() -> this.style.is("Default") && this.mode.is("Solid"));
        this.speed.visibleWhen(() -> this.style.is("Default") && this.mode.is("Rainbow"));
    }

    public boolean isActive() {
        return this.isEnabled();
    }

    public boolean usesTexture() {
        return !this.style.is("Default");
    }

    public String textureName() {
        return this.style.get().toLowerCase(Locale.ROOT);
    }

    public float strengthUnit() {
        return this.strength.getFloat() / 100.0F;
    }

    public int glintColor() {
        int baseColor = switch((String) this.mode.get()) {
            case "Rainbow" ->
                this.rainbow();
            case "Theme" ->
                SixSevenClient.themes().current().accent();
            default ->
                this.color.get();
        };
        float intensity = this.strength.getFloat() / 100.0F;
        int red = Math.round(ArgbColorMath.red(baseColor) * intensity);
        int green = Math.round(ArgbColorMath.green(baseColor) * intensity);
        int blue = Math.round(ArgbColorMath.blue(baseColor) * intensity);
        return ArgbColorMath.rgb(red, green, blue);
    }

    private int rainbow() {
        double seconds = System.nanoTime() % 1000000000000L / 1.0E9;
        double hue = seconds * 36.0 * (this.speed.getFloat() / 100.0F) % 360.0;
        return ArgbColorMath.hsvToRgb((float) hue, 0.85F, 1.0F);
    }
}
