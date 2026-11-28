package com.zenya.module.modules.client;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public final class Themes extends Module {
    public static final List<Theme> ALL = new ArrayList<>();

    private static final Theme OCEAN_FROST = theme("Ocean Frost", "Deep arctic blue and ice cyan", 0xFF55BDEB,
            0xFF07121B, 0xFF16435D, 0xFF55BDEB, 0xFFBCEBFF);
    private static final Theme ISRAEL = theme("Israel", "Clean blue and white", 0xFF4B8DFF,
            0xFF07101D, 0xFF1C4FA3, 0xFF4B8DFF, 0xFFF4F8FF);
    private static final Theme OCEAN = theme("Ocean", "Muted glacial blue", 0xFF6FA8C9,
            0xFF0B1219, 0xFF355E78, 0xFF6FA8C9, 0xFFA9C9DA);
    private static final Theme FROST = theme("Frost", "Clean ice blue and glacier cyan", 0xFF74D8FF,
            0xFF06131F, 0xFF174C70, 0xFF74D8FF, 0xFFD9F5FF);
    private static final Theme BLOOD = theme("Blood", "Deep crimson glass and red glow", 0xFFD61F3C,
            0xFF19060A, 0xFF6F1020, 0xFFD61F3C, 0xFFFF9AA9);
    private static final Theme FIRE = theme("Fire", "Burning orange and ember gold", 0xFFFF6B1A,
            0xFF1B0B03, 0xFF8A2605, 0xFFFF6B1A, 0xFFFFD08A);
    private static final Theme LAVENDER = theme("Lavender", "Soft violet glow", 0xFFA78BFA,
            0xFF171322, 0xFF6D28D9, 0xFFA78BFA, 0xFFE9D5FF);
    private static final Theme EMERALD = theme("Emerald", "Bright green glass", 0xFF10B981,
            0xFF071711, 0xFF047857, 0xFF10B981, 0xFFA7F3D0);
    private static final Theme GOLD = theme("Gold", "Warm premium gold", 0xFFFBBF24,
            0xFF181308, 0xFFB45309, 0xFFFBBF24, 0xFFFDE68A);
    private static final Theme RUBY = theme("Ruby", "Deep red contrast", 0xFFE11D48,
            0xFF18080D, 0xFF9F1239, 0xFFE11D48, 0xFFFB7185);
    private static final Theme AMETHYST = theme("Amethyst", "Purple crystal", 0xFF8B5CF6,
            0xFF151022, 0xFF5B21B6, 0xFF8B5CF6, 0xFFC4B5FD);
    private static final Theme MINT = theme("Mint", "Fresh cyan mint", 0xFF34D399,
            0xFF071714, 0xFF0F766E, 0xFF34D399, 0xFF99F6E4);
    private static final Theme MIDNIGHT = theme("Midnight", "Quiet blue night", 0xFF64748B,
            0xFF020617, 0xFF1E293B, 0xFF64748B, 0xFFCBD5E1);
    private static final Theme SAKURA = theme("Sakura", "Light pink bloom", 0xFFFB7185,
            0xFF1A0B11, 0xFFBE123C, 0xFFFB7185, 0xFFFFCDD5);
    private static final Theme ROSE = theme("Rose", "Hot rose neon", 0xFFFF007F,
            0xFF180611, 0xFFBE185D, 0xFFFF007F, 0xFFF9A8D4);
    private static final Theme SKY = theme("Sky", "Clear cyan blue", 0xFF00CCFF,
            0xFF07131A, 0xFF0369A1, 0xFF00CCFF, 0xFFBAE6FD);
    private static final Theme FOREST = theme("Forest", "Dark green field", 0xFF228B22,
            0xFF07120A, 0xFF166534, 0xFF22C55E, 0xFFBBF7D0);
    private static final Theme SUNSET = theme("Sunset", "Orange red dusk", 0xFFFF4500,
            0xFF190B05, 0xFFC2410C, 0xFFFF4500, 0xFFFED7AA);
    private static final Theme RAINBOW = theme("Rainbow", "Animated spectrum", 0xFFFFFFFF,
            0xFFEF4444, 0xFFF59E0B, 0xFF10B981, 0xFF3B82F6, 0xFF8B5CF6);

    static {
        ALL.add(OCEAN_FROST);
        ALL.add(ISRAEL);
        ALL.add(OCEAN);
        ALL.add(FROST);
        ALL.add(BLOOD);
        ALL.add(FIRE);
        ALL.add(LAVENDER);
        ALL.add(EMERALD);
        ALL.add(GOLD);
        ALL.add(RUBY);
        ALL.add(AMETHYST);
        ALL.add(MINT);
        ALL.add(MIDNIGHT);
        ALL.add(SAKURA);
        ALL.add(ROSE);
        ALL.add(SKY);
        ALL.add(FOREST);
        ALL.add(SUNSET);
        ALL.add(RAINBOW);
    }

    private final ModeSetting themeSetting;
    private final ModeSetting glassStyle;
    private final Setting<Integer> whiteFrost;
    private final Setting<Integer> glassOpacity;
    private final Setting<Integer> borderGlow;
    private final Setting<Color> glassTint;

    private Themes() {
        super("Themes", Category.CLIENT);
        setDescription("Choose the Frost client colour theme.");
        themeSetting = new ModeSetting("Theme Preset", OCEAN_FROST.name(),
                "Custom", "Ocean Frost", "Israel", "Ocean", "Frost", "Blood", "Fire", "Lavender", "Emerald", "Gold",
                "Ruby", "Amethyst", "Mint", "Midnight", "Sakura", "Rose", "Sky", "Forest", "Sunset", "Rainbow");
        addSetting(themeSetting);
        glassStyle = new ModeSetting("Glass Style", "Liquid Glass", "Standard", "Liquid Glass", "Morph Glass");
        whiteFrost = new Setting<>("White Frost", 12, 1, 45);
        glassOpacity = new Setting<>("Glass Opacity", 20, 0, 90);
        borderGlow = new Setting<>("Border Glow", 65, 0, 100);
        glassTint = new Setting<>("Glass Tint", new Color(10, 25, 41, 255));
        addSetting(glassStyle);
        addSetting(whiteFrost);
        addSetting(glassOpacity);
        addSetting(borderGlow);
        addSetting(glassTint);
        ZenyaPlus.setAccentColor(new Color(OCEAN_FROST.accentArgb(), true));
    }

    public static Themes getInstance() {
        return Holder.INSTANCE;
    }

    public static Color getAccent() {
        return new Color(currentTheme().accentArgb(), true);
    }

    /** Continuous accent-to-white shading; bounded time avoids float precision stutter. */
    public static int animatedAccent(float index) {
        if (isRainbow()) return rainbowAt(Math.round(index), 0.05f);
        double phase = (System.nanoTime() % 5_200_000_000L) / 5_200_000_000.0 * Math.PI * 2 - index * 0.22;
        float amount = (float) (0.5 - 0.5 * Math.cos(phase));
        return mixArgb(currentTheme().accentArgb(), 0xFFFFFFFF, amount);
    }

    public static boolean isRainbow() {
        return "Rainbow".equalsIgnoreCase(Holder.INSTANCE.themeSetting.getValue());
    }

    public boolean mixedColorsEnabled() {
        int[] palette = currentTheme().palette();
        if (palette == null || palette.length < 2) return false;
        int first = palette[0] & 0xFFFFFF;
        for (int color : palette) if ((color & 0xFFFFFF) != first) return true;
        return false;
    }

    @Override
    public void onEnable() {
        applySelected();
    }

    @Override
    public void onTick() {
        // Keep the selected preset applied even when the setting is changed
        // from the module drawer instead of the dedicated theme screen.
        applySelected();
    }

    public static int whiteFrostOpacity() {
        return Math.max(1, Math.min(45, Holder.INSTANCE.whiteFrost.getValue()));
    }

    public static String glassStyle() {
        return Holder.INSTANCE.glassStyle.getValue();
    }

    public static float glassBlurStrength() {
        float frost = whiteFrostOpacity() / 45.0f;
        float styleBoost = "Morph Glass".equals(glassStyle()) ? 1.20f
                : "Liquid Glass".equals(glassStyle()) ? 0.65f : 0.0f;
        return 3.4f + frost * 5.2f + styleBoost;
    }

    public static int glassFilmArgb() {
        Color tint = Holder.INSTANCE.glassTint.getValue();
        int configured = Math.max(0, Math.min(90, Holder.INSTANCE.glassOpacity.getValue()));
        float multiplier = switch (glassStyle()) {
            case "Standard" -> 0.58f;
            case "Morph Glass" -> 0.82f;
            default -> 0.72f;
        };
        int alpha = Math.max(0, Math.min(255, Math.round(configured * multiplier)));
        return (alpha << 24) | (tint.getRed() << 16) | (tint.getGreen() << 8) | tint.getBlue();
    }

    /** Tint color selected by the user, exposed for all renderers. */
    public static Color glassTintColor() {
        Color tint = Holder.INSTANCE.glassTint.getValue();
        return tint == null ? new Color(10, 25, 41, 255) : tint;
    }

    /** Normalized tint strength derived from Glass Opacity and glass style. */
    public static float glassTintStrength() {
        float configured = Math.max(0, Math.min(90, Holder.INSTANCE.glassOpacity.getValue())) / 90.0f;
        float style = switch (glassStyle()) {
            case "Standard" -> 0.72f;
            case "Morph Glass" -> 1.0f;
            default -> 0.88f;
        };
        return Math.max(0.0f, Math.min(1.0f, configured * style));
    }

    /** Applies the selected tint/style to any client surface, including HUD cards. */
    public static int applyGlassColor(int baseArgb, float tintMultiplier) {
        Color base = new Color(baseArgb, true);
        Color tint = glassTintColor();
        float amount = Math.max(0f, Math.min(1f, glassTintStrength() * tintMultiplier));
        int r = Math.round(base.getRed() + (tint.getRed() - base.getRed()) * amount);
        int g = Math.round(base.getGreen() + (tint.getGreen() - base.getGreen()) * amount);
        int b = Math.round(base.getBlue() + (tint.getBlue() - base.getBlue()) * amount);
        int alpha = base.getAlpha();
        // Glass opacity controls the actual surface alpha for both the GUI and
        // HUD. Keep a floor so a translucent glass card never disappears.
        alpha = Math.max(96, alpha - Math.round(glassOpacityValue() * 1.35f));
        return (alpha << 24) | (r << 16) | (g << 8) | b;
    }

    /** One live surface calculation shared by ClickGUI and every HUD card. */
    public static int sharedGlassSurface(float phase, boolean hover) {
        int[] palette = currentTheme().palette();
        int index = hover && palette != null && palette.length > 1 ? 1 : 0;
        int base = palette != null && palette.length > index
                ? 0xFF000000 | (palette[index] & 0xFFFFFF)
                : (hover ? 0xFF13263A : 0xFF0D1622);
        float frost = whiteFrostOpacity() / 45.0f;
        if (GuiSettings.whitePanelFrostEnabled()) {
            base = mixArgb(base, 0xFFF4FAFF, (hover ? 0.20f : 0.18f) + frost * 0.24f);
        } else if (GuiSettings.blackPanelFrostEnabled()) {
            base = mixArgb(base, 0xFF020407, hover ? 0.28f : 0.34f);
        }
        Color tint = glassTintColor();
        int tintArgb = 0xFF000000 | tint.getRed() << 16 | tint.getGreen() << 8 | tint.getBlue();
        base = mixArgb(base, tintArgb, glassTintStrength());
        if (!"Standard".equalsIgnoreCase(glassStyle())) {
            base = mixArgb(base, liquidMorphColor(phase, tintArgb), hover ? 0.09f : 0.12f);
        }
        int alpha = Math.max(108, Math.min(198,
                Math.round((hover ? 194f : 184f) - glassTintStrength() * 54f
                        - (GuiSettings.whitePanelFrostEnabled() ? whiteFrostOpacity() * 0.55f : 0f))));
        return alpha << 24 | base & 0xFFFFFF;
    }

    private static int mixArgb(int from, int to, float amount) {
        float t = Math.max(0f, Math.min(1f, amount));
        int a = Math.round(((from >>> 24) & 255) + (((to >>> 24) & 255) - ((from >>> 24) & 255)) * t);
        int r = Math.round(((from >>> 16) & 255) + (((to >>> 16) & 255) - ((from >>> 16) & 255)) * t);
        int g = Math.round(((from >>> 8) & 255) + (((to >>> 8) & 255) - ((from >>> 8) & 255)) * t);
        int b = Math.round((from & 255) + ((to & 255) - (from & 255)) * t);
        return a << 24 | r << 16 | g << 8 | b;
    }

    private static int glassOpacityValue() {
        return Math.max(0, Math.min(90, Holder.INSTANCE.glassOpacity.getValue()));
    }

    public static float glassBorderGlow() {
        return Holder.INSTANCE.borderGlow.getValue() / 100.0f;
    }

    public static int liquidMorphColor(float phase, int fallbackArgb) {
        if ("Standard".equals(glassStyle())) return fallbackArgb;
        if ("Liquid Glass".equals(glassStyle())) {
            Color base = new Color(fallbackArgb, true);
            Color accent = new Color(currentTheme().accentArgb(), true);
            float flow = 0.5f + 0.5f * (float) Math.sin((System.nanoTime() % 4_000_000_000L) / 4_000_000_000.0 * Math.PI * 2 + phase * 8.0);
            float mix = 0.10f + flow * 0.12f;
            int r = Math.round(base.getRed() + (accent.getRed() - base.getRed()) * mix);
            int g = Math.round(base.getGreen() + (accent.getGreen() - base.getGreen()) * mix);
            int b = Math.round(base.getBlue() + (accent.getBlue() - base.getBlue()) * mix);
            return 0xFF000000 | (r << 16) | (g << 8) | b;
        }
        int[] palette = currentTheme().palette();
        if (palette == null || palette.length == 0) return fallbackArgb;
        float progress = ((System.currentTimeMillis() % 5200L) / 5200.0f + phase * 0.18f) * palette.length;
        int first = Math.floorMod((int) Math.floor(progress), palette.length);
        int second = (first + 1) % palette.length;
        float mix = progress - (float) Math.floor(progress);
        Color a = new Color(palette[first], true), b = new Color(palette[second], true);
        return 0xFF000000 | (Math.round(a.getRed() + (b.getRed() - a.getRed()) * mix) << 16)
                | (Math.round(a.getGreen() + (b.getGreen() - a.getGreen()) * mix) << 8)
                | Math.round(a.getBlue() + (b.getBlue() - a.getBlue()) * mix);
    }

    public static int rainbowAt(int index, float speed) {
        float hue = (System.currentTimeMillis() % 6000L) / 6000.0f + index * Math.max(0.01f, speed);
        return 0xFF000000 | (Color.HSBtoRGB(hue % 1.0f, 0.85f, 1.0f) & 0x00FFFFFF);
    }

    public static Theme currentTheme() {
        String selected = Holder.INSTANCE.themeSetting.getValue();
        if ("Custom".equalsIgnoreCase(selected)) {
            return theme("Custom", "Your custom Frost colour", ZenyaPlus.getAccentARGB(), ZenyaPlus.getAccentARGB());
        }
        for (Theme theme : ALL) {
            if (theme.name().equalsIgnoreCase(selected)) return theme;
        }
        return OCEAN_FROST;
    }

    public static void apply(Theme theme) {
        if (theme == null) theme = OCEAN_FROST;
        ZenyaPlus.setAccentColor(new Color(theme.accentArgb(), true));
        Holder.INSTANCE.themeSetting.setValue(theme.name());
    }

    public static void applySelected() {
        String selected = Holder.INSTANCE.themeSetting.getValue();
        if ("Custom".equalsIgnoreCase(selected)) return;
        for (Theme theme : ALL) {
            if (theme.name().equalsIgnoreCase(selected)) {
                apply(theme);
                return;
            }
        }
    }

    public static void markCustom() {
        try {
            Holder.INSTANCE.themeSetting.setValue("Custom");
        } catch (Throwable ignored) {
        }
    }

    private static Theme theme(String name, String description, int accentArgb, int... palette) {
        return new Theme(name, description, accentArgb, palette);
    }

    public ModeSetting selectedSetting() {
        return themeSetting;
    }

    public Theme getActive() {
        return currentTheme();
    }

    public void setActive(Theme theme) {
        apply(theme);
    }

    private static final class Holder {
        private static final Themes INSTANCE = new Themes();
    }

    public record Theme(String name, String description, int accentArgb, int[] palette) {
    }
}
