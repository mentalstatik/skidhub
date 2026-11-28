package com.zenya.module.modules.client;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.setting.ModeSetting;

import java.awt.*;

public final class ZenyaPlus extends Module {

    private static ZenyaPlus INSTANCE;
    private static Color accentColor = new Color(111, 168, 201, 255);
    private final Setting<Boolean> animations = new Setting<>("Animations", true);
    private final Setting<Boolean> soundAnimations = new Setting<>("Sound Animations", true);
    private final ModeSetting soundPack = new ModeSetting("Sound Pack", "Frost",
            "Frost", "Blop", "Celestial", "Smooth", "Classic 5", "Classic 6", "Classic 7", "Simple");
    private final Setting<Boolean> mcFont = new Setting<>("Minecraft Font", false);
    private final Setting<Boolean> frostPresence = new Setting<>("Frost Presence", true);
    private final Setting<Boolean> showFrostPlayers = new Setting<>("Show Frost+ Players", true);
    private final Setting<Color> clientColor = new Setting<>("Client Color", accentColor) {
        @Override
        public void setValue(Color color) {
            if (color == null) return;
            super.setValue(color);
            accentColor = color;
            Themes.markCustom();
        }
    };
    private final Setting<Integer> guiBind = new Setting<>("ClickGUI Bind", org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_SHIFT);

    public ZenyaPlus() {
        super("Frost+", Category.CLIENT);
        setDescription("Global Frost client appearance settings.");
        addSetting(animations);
        addSetting(soundAnimations);
        soundPack.visibleWhen(soundAnimations::getValue);
        addSetting(soundPack);
        addSetting(mcFont);
        addSetting(frostPresence);
        addSetting(showFrostPlayers);
        addSetting(clientColor);
        addSetting(guiBind);
        INSTANCE = this;
    }

    public static int getAccentARGB() {
        Color c = getAccentColor();
        return (c.getAlpha() << 24) | (c.getRed() << 16) | (c.getGreen() << 8) | c.getBlue();
    }

    public static Color getAccentColor() {
        return accentColor;
    }

    public static void setAccentColor(Color color) {
        if (color != null) {
            accentColor = color;
            if (INSTANCE != null && !color.equals(INSTANCE.clientColor.getValue())) {
                INSTANCE.clientColor.setValue(color);
            }
        }
    }

    public static boolean blackBackground() {
        return false;
    }

    public static int getBackgroundARGB() {
        return 0x00000000;
    }

    public static Color getBackgroundColor() {
        return new Color(255, 255, 255, 0);
    }

    public static float backgroundDim() {
        return 0f;
    }

    public static boolean blurBackgroundEnabled() {
        return false;
    }

    /** User-facing Click GUI scale, expressed as a percentage. */
    public static float guiScale() {
        return GuiSettings.scale();
    }

    public static boolean animationsEnabled() {
        if (INSTANCE == null) return true;
        Boolean v = INSTANCE.animations.getValue();
        return v == null || v;
    }

    public static boolean soundAnimationsEnabled() {
        if (INSTANCE == null) return true;
        Boolean v = INSTANCE.soundAnimations.getValue();
        return v == null || v;
    }

    public static int menuSizePercent() {
        return 5;
    }

    public static float menuSizeRaw() {
        return 5f;
    }

    public static String getGuiStyle() {
        return GuiSettings.style();
    }

    public static void setGuiStyle(String style) {
        GuiSettings.setStyle(style);
    }

    public static boolean towerGuiEnabled() {
        return GuiSettings.towerGuiEnabled();
    }

    public static boolean compactTowerGuiEnabled() {
        return GuiSettings.compactTowerGuiEnabled();
    }

    public static void setMenuSize(float ignored) {
    }

    public static boolean useMinecraftFont() {
        if (INSTANCE == null) return false;
        Boolean v = INSTANCE.mcFont.getValue();
        return v != null && v;
    }

    public static int getMenuBind() {
        if (INSTANCE == null) return org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT_SHIFT;
        return INSTANCE.guiBind.getValue();
    }

    public static String soundPack() {
        return INSTANCE == null ? "Frost" : INSTANCE.soundPack.getValue();
    }

    public static boolean frostPresenceEnabled() {
        return INSTANCE == null || Boolean.TRUE.equals(INSTANCE.frostPresence.getValue());
    }

    /** Frost Presence is a core service and is restored on every client launch. */
    public static void enableFrostPresence() {
        if (INSTANCE != null) INSTANCE.frostPresence.setValue(true);
    }

    public static void setMenuBind(int keyCode) {
        if (INSTANCE != null) {
            INSTANCE.guiBind.setValue(keyCode);
        }
    }

    public static boolean showFrostPlayers() {
        return INSTANCE == null || Boolean.TRUE.equals(INSTANCE.showFrostPlayers.getValue());
    }

    public static float tracerLineWidth() {
        return 1.0f;
    }
}
