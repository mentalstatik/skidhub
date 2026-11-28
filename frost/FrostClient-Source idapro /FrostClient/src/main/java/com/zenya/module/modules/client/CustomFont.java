package com.zenya.module.modules.client;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.ModeSetting;
import net.minecraft.util.Identifier;

public final class CustomFont extends Module {
    private static CustomFont instance;

    /** Families shipped in assets/zenya/font. Each has base/heading/emphasis/detail variants. */
    private static final String[] FAMILIES = {
            "Roboto", "Lexend", "Geist", "Clean Font", "Inter Black", "Inter Bold", "Inter SemiBold", "Xoung",
            "Barlow", "Manrope", "Jakarta", "Google Sans", "Instrument", "Playwrite",
            "Outfit", "DM Sans", "Sora", "Space Grotesk", "Urbanist", "Nunito Sans", "Onest", "Figtree",
            "Test", "Round"
    };

    private final ModeSetting guiFont = new ModeSetting("GUI Font", "Roboto", FAMILIES);
    private final ModeSetting hudFont = new ModeSetting("HUD Font", "Lexend", FAMILIES);

    public CustomFont() {
        super("Custom Font", Category.CLIENT);
        setDescription("Selects clean independent fonts for Frost's GUI and HUD.");
        addSetting(guiFont);
        addSetting(hudFont);
        instance = this;
    }

    public static boolean isActive() {
        // Frost UI/HUD text always uses the bundled TTF pipeline. The module
        // remains configurable for family selection, but disabling the module
        // must not silently reintroduce Minecraft's low-resolution bitmap font.
        return true;
    }

    public static Identifier selected(boolean hud) {
        return selected(hud, "regular");
    }

    /**
     * Keeps the ClickGUI's established type hierarchy when a custom family is
     * selected. A heading must not silently fall back to the small body size.
     */
    public static Identifier selected(boolean hud, String variant) {
        String value = instance == null ? "Roboto" : (hud ? instance.hudFont.getValue() : instance.guiFont.getValue());
        String family = switch (value) {
            case "Lexend" -> "lexend";
            case "Geist" -> "geist";
            case "Clean Font" -> "clean_font";
            case "Inter Black" -> "inter_black";
            case "Inter Bold" -> "inter_bold";
            case "Inter SemiBold" -> "inter_semibold";
            case "Xoung" -> "xoung";
            case "Barlow" -> "barlow";
            case "Manrope" -> "manrope";
            case "Jakarta" -> "jakarta";
            case "Google Sans" -> "google_sans";
            case "Instrument" -> "instrument";
            case "Playwrite" -> "playwrite";
            case "Outfit" -> "outfit";
            case "DM Sans" -> "dm_sans";
            case "Sora" -> "sora";
            case "Space Grotesk" -> "space_grotesk";
            case "Urbanist" -> "urbanist";
            case "Nunito Sans" -> "nunito_sans";
            case "Onest" -> "onest";
            case "Figtree" -> "figtree";
            case "Test" -> "test";
            case "Round" -> "round";
            default -> "roboto";
        };
        return Identifier.of("zenya", "regular".equals(variant) ? family : family + "_" + variant);
    }
}
