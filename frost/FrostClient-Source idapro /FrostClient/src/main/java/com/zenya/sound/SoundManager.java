package com.zenya.sound;

import net.minecraft.client.MinecraftClient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class SoundManager {
    private static final Identifier GUI_OPEN = Identifier.of("zenya", "gui_open");
    private static final Identifier GUI_CLOSE = Identifier.of("zenya", "gui_close");
    private static final Identifier MODULE_ENABLE = Identifier.of("zenya", "module_enable");
    private static final Identifier MODULE_DISABLE = Identifier.of("zenya", "module_disable");
    private static final Identifier MODULE_HOVER = Identifier.of("zenya", "module_hover");
    private static final Identifier MINAR_GUI_OPEN = Identifier.of("zenya", "minar_gui_open");
    private static final Identifier MINAR_GUI_CLOSE = Identifier.of("zenya", "minar_gui_close");
    private static final Identifier BLOP_ON = Identifier.of("zenya", "blop_on");
    private static final Identifier BLOP_OFF = Identifier.of("zenya", "blop_off");
    private static final Identifier CELESTIAL_ON = Identifier.of("zenya", "celestial_on");
    private static final Identifier CELESTIAL_OFF = Identifier.of("zenya", "celestial_off");
    private static final Identifier SMOOTH_ON = Identifier.of("zenya", "smooth_on");
    private static final Identifier SMOOTH_OFF = Identifier.of("zenya", "smooth_off");
    private static final Identifier CLASSIC_5_ON = Identifier.of("zenya", "module_enable_5");
    private static final Identifier CLASSIC_5_OFF = Identifier.of("zenya", "module_disable_5");
    private static final Identifier CLASSIC_6_ON = Identifier.of("zenya", "module_enable_6");
    private static final Identifier CLASSIC_6_OFF = Identifier.of("zenya", "module_disable_6");
    private static final Identifier CLASSIC_7_ON = Identifier.of("zenya", "module_enable_7");
    private static final Identifier CLASSIC_7_OFF = Identifier.of("zenya", "module_disable_7");
    private static final Identifier SIMPLE_ON = Identifier.of("zenya", "simple_on");
    private static final Identifier SIMPLE_OFF = Identifier.of("zenya", "simple_off");
    private static final Identifier SCROLL = Identifier.of("zenya", "scroll");
    private static final Identifier SETTING = Identifier.of("zenya", "setting");
    private static final Identifier SETTING_CLOSE = Identifier.of("zenya", "setting_close");
    private static final Identifier GTA_DEATH = Identifier.of("zenya", "gta_death");

    public static void registerSounds() {
        register(GUI_OPEN);
        register(GUI_CLOSE);
        register(MODULE_ENABLE);
        register(MODULE_DISABLE);
        register(MODULE_HOVER);
        register(MINAR_GUI_OPEN); register(MINAR_GUI_CLOSE);
        register(BLOP_ON); register(BLOP_OFF); register(CELESTIAL_ON); register(CELESTIAL_OFF);
        register(SMOOTH_ON); register(SMOOTH_OFF);
        register(CLASSIC_5_ON); register(CLASSIC_5_OFF); register(CLASSIC_6_ON); register(CLASSIC_6_OFF);
        register(CLASSIC_7_ON); register(CLASSIC_7_OFF); register(SIMPLE_ON); register(SIMPLE_OFF);
        register(SCROLL); register(SETTING); register(SETTING_CLOSE);
        register(GTA_DEATH);
    }

    private static void register(Identifier id) {
        if (Registries.SOUND_EVENT.containsId(id)) {
            return; // Already registered, skip
        }
        Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    private static void play(Identifier id) {
        if (!com.zenya.module.modules.client.ZenyaPlus.soundAnimationsEnabled()) {
            return;
        }
        try {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client == null || client.player == null) return;
            Registries.SOUND_EVENT.getEntry(id).ifPresent(e -> {
                client.player.playSound(e.value(), 1.0f, 1.0f);
            });
        } catch (Exception ignored) {
        }
    }

    public static void playGuiOpen() {
        play(isFrostPack() ? GUI_OPEN : MINAR_GUI_OPEN);
    }

    public static void playGuiClose() {
        play(isFrostPack() ? GUI_CLOSE : MINAR_GUI_CLOSE);
    }

    public static void playModuleEnable() {
        play(moduleSound(true));
    }

    public static void playModuleDisable() {
        play(moduleSound(false));
    }

    public static void playModuleHover() {
        play(MODULE_HOVER);
    }

    public static void playScroll() { play(SCROLL); }
    public static void playSetting() { play(SETTING); }
    public static void playSettingClose() { play(SETTING_CLOSE); }

    private static boolean isFrostPack() {
        return "Frost".equals(com.zenya.module.modules.client.ZenyaPlus.soundPack());
    }

    private static Identifier moduleSound(boolean enabled) {
        return switch (com.zenya.module.modules.client.ZenyaPlus.soundPack()) {
            case "Blop" -> enabled ? BLOP_ON : BLOP_OFF;
            case "Celestial" -> enabled ? CELESTIAL_ON : CELESTIAL_OFF;
            case "Smooth" -> enabled ? SMOOTH_ON : SMOOTH_OFF;
            case "Classic 5" -> enabled ? CLASSIC_5_ON : CLASSIC_5_OFF;
            case "Classic 6" -> enabled ? CLASSIC_6_ON : CLASSIC_6_OFF;
            case "Classic 7" -> enabled ? CLASSIC_7_ON : CLASSIC_7_OFF;
            case "Simple" -> enabled ? SIMPLE_ON : SIMPLE_OFF;
            default -> enabled ? MODULE_ENABLE : MODULE_DISABLE;
        };
    }

    public static void play(Identifier id, float volume, float pitch) {
        if (!com.zenya.module.modules.client.ZenyaPlus.soundAnimationsEnabled()) {
            return;
        }
        try {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client == null || client.player == null) return;
            Registries.SOUND_EVENT.getEntry(id).ifPresent(e -> {
                client.player.playSound(e.value(), volume, pitch);
            });
        } catch (Exception ignored) {
        }
    }

    public static void playGtaDeath(float volume) { play(GTA_DEATH, Math.clamp(volume, 0f, 1f), 1f); }
}
