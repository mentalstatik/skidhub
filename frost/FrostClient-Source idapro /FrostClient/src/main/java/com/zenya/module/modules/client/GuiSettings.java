package com.zenya.module.modules.client;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import net.fabricmc.loader.api.FabricLoader;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Click GUI controls kept separate from the general Frost+ module. */
public final class GuiSettings extends Module {
    private static GuiSettings INSTANCE;
    private static final Path LAYOUT_PROFILES = resolveLayoutProfiles();
    private String activeLayout;
    private String profileFingerprint = "";
    private final Properties layoutProfiles = new Properties();

    private static Path resolveLayoutProfiles() {
        try {
            return FabricLoader.getInstance().getConfigDir().resolve("frost-gui-layouts.properties");
        } catch (Throwable ignored) {
            return Path.of(System.getProperty("user.dir", "."), "config", "frost-gui-layouts.properties");
        }
    }

    private final ModeSetting guiStyle = new ModeSetting("GUI Layout", "Dashboard GUI",
            new String[]{"GUI Style"}, "Dashboard GUI", "Tower GUI", "Compact Tower");
    private final ModeSetting moduleStyle = new ModeSetting("Module Settings Style", "Classic", "Classic", "Compact");
    private final ModeSetting cornerStyle = new ModeSetting("Corner Style", "Frosted",
            "Frosted", "Soft", "Clean", "Sharp");
    private final Setting<Integer> guiScale = new Setting<>("GUI Scale", 100, 70, 160);
    private final ModeSetting panelFrost = new ModeSetting("Panel Frost", "White", "White", "Black");
    private final Setting<Boolean> panelBlur = new Setting<>("Background Blur", true);
    private final Setting<Float> blurStrength = new Setting<>("Blur Strength", 1f, 0f, 3f);
    private final ModeSetting blurProcessing = new ModeSetting("Blur Processing", "CPU Assist", "CPU Assist", "GPU");
    private final ModeSetting blurQuality = new ModeSetting("Blur Quality", "Performance",
            "Ultra", "Sharp", "Balanced", "Performance", "Milky Blur", "Cinematic");
    private final Setting<Integer> panelTransparency = new Setting<>("Panel Transparency", 100, 20, 100);
    private final Setting<Boolean> blurDebug = new Setting<>("Blur Debug Logging", false);

    public GuiSettings() {
        super("GUI Settings", Category.CLIENT);
        setDescription("Customize Frost's Click GUI layout, scale, and glass frost tone.");
        addSetting(guiStyle);
        addSetting(moduleStyle);
        addSetting(cornerStyle);
        addSetting(guiScale);
        addSetting(panelFrost);
        addSetting(panelBlur);
        addSetting(blurStrength);
        blurStrength.visibleWhen(panelBlur::getValue);
        blurProcessing.visibleWhen(panelBlur::getValue);
        blurQuality.visibleWhen(panelBlur::getValue);
        addSetting(blurProcessing);
        addSetting(blurQuality);
        addSetting(panelTransparency);
        addSetting(blurDebug);
        INSTANCE = this;
    }

    public static boolean compactModuleSettings() {
        syncLayoutProfile();
        return INSTANCE != null && INSTANCE.moduleStyle.is("Compact");
    }

    public static boolean towerGuiEnabled() {
        syncLayoutProfile();
        return INSTANCE != null && INSTANCE.guiStyle.is("Tower GUI");
    }

    public static boolean compactTowerGuiEnabled() {
        syncLayoutProfile();
        return INSTANCE != null && INSTANCE.guiStyle.is("Compact Tower");
    }

    public static boolean windowedGuiEnabled() {
        return false;
    }

    public static float scale() {
        syncLayoutProfile();
        return INSTANCE == null ? 1.0f : Math.max(0.70f, Math.min(1.60f, INSTANCE.guiScale.getValue() / 100.0f));
    }

    public static String style() {
        syncLayoutProfile();
        return INSTANCE == null ? "Dashboard GUI" : INSTANCE.guiStyle.getValue();
    }

    /** Corner treatment shared by every Frost Click GUI surface and control. */
    public static String cornerStyle() {
        syncLayoutProfile();
        return INSTANCE == null ? "Frosted" : INSTANCE.cornerStyle.getValue();
    }

    /** Restores the requested default scale after older configs are loaded. */
    public static void forceScale100() {
        if (INSTANCE != null) INSTANCE.guiScale.setValue(100);
    }

    public static boolean whitePanelFrostEnabled() {
        syncLayoutProfile();
        return INSTANCE == null || INSTANCE.panelFrost.is("White");
    }

    public static boolean blackPanelFrostEnabled() {
        syncLayoutProfile();
        return INSTANCE != null && INSTANCE.panelFrost.is("Black");
    }

    /** Enables the original framebuffer blur behind glass/frost panels. */
    public static boolean panelBlurEnabled() {
        syncLayoutProfile();
        return INSTANCE == null || (INSTANCE.panelBlur.getValue() && INSTANCE.blurStrength.getValue() > 0f);
    }

    /** Physical downsample factor used by the cached GPU blur. */
    /** Physical downsample factor: lower is sharper and costs more fill rate. */
    public static int blurDownsampleScale() {
        if (INSTANCE == null) return 4;
        if (INSTANCE.blurQuality.is("Ultra")) return 1;
        if (INSTANCE.blurQuality.is("Performance")) return 4;
        if (INSTANCE.blurQuality.is("Milky Blur") || INSTANCE.blurQuality.is("Cinematic")) return 3;
        return 2;
    }

    public static boolean cpuBlurEnabled() {
        return INSTANCE == null || INSTANCE.blurProcessing.is("CPU Assist");
    }

    /** Refresh the backdrop independently from text and animation frame rate. */
    public static long blurRefreshIntervalNanos() {
        if (cpuBlurEnabled()) return 50_000_000L;
        if (INSTANCE == null || INSTANCE.blurQuality.is("Performance")) return 33_333_333L;
        if (INSTANCE.blurQuality.is("Milky Blur")) return 25_000_000L;
        if (INSTANCE.blurQuality.is("Cinematic")) return 16_666_666L;
        return 0L;
    }

    /** Radius of each separable pass in downsampled pixels. */
    public static float blurRadiusMultiplier() {
        return presetBlurRadius() * blurStrength();
    }

    public static float blurStrength() { return INSTANCE == null ? 1f : Math.clamp(INSTANCE.blurStrength.getValue(), 0f, 3f); }

    private static float presetBlurRadius() {
        if (INSTANCE == null) return 1.65f;
        if (INSTANCE.blurQuality.is("Ultra")) return 0.85f;
        if (INSTANCE.blurQuality.is("Sharp")) return 1.15f;
        if (INSTANCE.blurQuality.is("Performance")) return 1.05f;
        if (INSTANCE.blurQuality.is("Milky Blur")) return 2.15f;
        if (INSTANCE.blurQuality.is("Cinematic")) return 3.0f;
        return 1.65f;
    }

    public static boolean milkyBlurEnabled() {
        return INSTANCE != null && INSTANCE.blurQuality.is("Milky Blur");
    }

    /** How opaque glass/blur/milky panels render, from 0.20 (very see-through) to 1.0 (current default). */
    public static float panelAlphaScale() {
        syncLayoutProfile();
        if (INSTANCE == null) return 1f;
        return Math.max(0.20f, Math.min(1f, INSTANCE.panelTransparency.getValue() / 100f));
    }

    public static int cpuBlurPasses() {
        return Math.clamp(Math.round(presetCpuRadius() * blurStrength()), 0, 16);
    }

    private static int presetCpuRadius() {
        if (INSTANCE == null || INSTANCE.blurQuality.is("Balanced")) return 2;
        if (INSTANCE.blurQuality.is("Milky Blur")) return 3;
        if (INSTANCE.blurQuality.is("Cinematic")) return 4;
        if (INSTANCE.blurQuality.is("Ultra")) return 3;
        return 1;
    }

    public static boolean blurDebugEnabled() {
        return INSTANCE != null && Boolean.TRUE.equals(INSTANCE.blurDebug.getValue());
    }

    public static void setStyle(String style) {
        if (INSTANCE != null) INSTANCE.guiStyle.setValue(style);
    }

    /** Keeps the appearance choices of Dashboard, Tower and Compact Tower independent. */
    private static synchronized void syncLayoutProfile() {
        if (INSTANCE == null) return;
        INSTANCE.syncProfile();
    }

    private void syncProfile() {
        String selected = guiStyle.getValue();
        if (activeLayout == null) {
            activeLayout = selected;
            try (InputStream in = Files.newInputStream(LAYOUT_PROFILES)) {
                layoutProfiles.load(in);
            } catch (Exception ignored) {
            }
            if (hasProfile(selected)) applyProfile(selected);
            else captureProfile(selected);
            profileFingerprint = currentFingerprint();
            return;
        }
        if (activeLayout.equals(selected)) {
            String current = currentFingerprint();
            if (!current.equals(profileFingerprint)) {
                captureProfile(activeLayout);
                profileFingerprint = current;
                saveProfiles();
            }
            return;
        }
        captureProfile(activeLayout);
        if (hasProfile(selected)) applyProfile(selected);
        else captureProfile(selected);
        activeLayout = selected;
        profileFingerprint = currentFingerprint();
        saveProfiles();
    }

    private void saveProfiles() {
        try {
            Files.createDirectories(LAYOUT_PROFILES.getParent());
            try (OutputStream out = Files.newOutputStream(LAYOUT_PROFILES)) {
                layoutProfiles.store(out, "Frost per-layout GUI appearance");
            }
        } catch (Exception ignored) {
        }
    }

    private String currentFingerprint() {
        return String.join("\u0001", moduleStyle.getValue(), cornerStyle.getValue(),
                Integer.toString(guiScale.getValue()), panelFrost.getValue(),
                Boolean.toString(panelBlur.getValue()), Float.toString(blurStrength.getValue()),
                blurProcessing.getValue(), blurQuality.getValue(),
                Integer.toString(panelTransparency.getValue()), Boolean.toString(blurDebug.getValue()));
    }

    private boolean hasProfile(String layout) {
        return layoutProfiles.containsKey(layout + ".moduleStyle");
    }

    private void captureProfile(String layout) {
        layoutProfiles.setProperty(layout + ".moduleStyle", moduleStyle.getValue());
        layoutProfiles.setProperty(layout + ".cornerStyle", cornerStyle.getValue());
        layoutProfiles.setProperty(layout + ".scale", Integer.toString(guiScale.getValue()));
        layoutProfiles.setProperty(layout + ".panelFrost", panelFrost.getValue());
        layoutProfiles.setProperty(layout + ".panelBlur", Boolean.toString(panelBlur.getValue()));
        layoutProfiles.setProperty(layout + ".blurStrength", Float.toString(blurStrength.getValue()));
        layoutProfiles.setProperty(layout + ".blurProcessing", blurProcessing.getValue());
        layoutProfiles.setProperty(layout + ".blurQuality", blurQuality.getValue());
        layoutProfiles.setProperty(layout + ".panelTransparency", Integer.toString(panelTransparency.getValue()));
        layoutProfiles.setProperty(layout + ".blurDebug", Boolean.toString(blurDebug.getValue()));
    }

    private void applyProfile(String layout) {
        moduleStyle.setValue(layoutProfiles.getProperty(layout + ".moduleStyle", moduleStyle.getValue()));
        cornerStyle.setValue(layoutProfiles.getProperty(layout + ".cornerStyle", cornerStyle.getValue()));
        guiScale.setValue(parseInt(layout + ".scale", guiScale.getValue()));
        panelFrost.setValue(layoutProfiles.getProperty(layout + ".panelFrost", panelFrost.getValue()));
        panelBlur.setValue(Boolean.parseBoolean(layoutProfiles.getProperty(layout + ".panelBlur", panelBlur.getValue().toString())));
        blurStrength.setValue(parseFloat(layout + ".blurStrength", blurStrength.getValue()));
        blurProcessing.setValue(layoutProfiles.getProperty(layout + ".blurProcessing", blurProcessing.getValue()));
        blurQuality.setValue(layoutProfiles.getProperty(layout + ".blurQuality", blurQuality.getValue()));
        panelTransparency.setValue(parseInt(layout + ".panelTransparency", panelTransparency.getValue()));
        blurDebug.setValue(Boolean.parseBoolean(layoutProfiles.getProperty(layout + ".blurDebug", blurDebug.getValue().toString())));
    }

    private int parseInt(String key, int fallback) {
        try { return Integer.parseInt(layoutProfiles.getProperty(key)); }
        catch (Exception ignored) { return fallback; }
    }

    private float parseFloat(String key, float fallback) {
        try { return Float.parseFloat(layoutProfiles.getProperty(key)); }
        catch (Exception ignored) { return fallback; }
    }
}
