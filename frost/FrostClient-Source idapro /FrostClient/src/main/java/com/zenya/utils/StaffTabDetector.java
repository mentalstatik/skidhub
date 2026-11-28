package com.zenya.utils;

import net.minecraft.text.Text;
import net.minecraft.text.Style;
import java.util.Optional;
import java.util.regex.Pattern;

/** Tab badges are server-provided hints, not access to server permissions. */
public final class StaffTabDetector {
    private static final Pattern ROLE = Pattern.compile("(?i)(?<![a-z0-9_])(staff|owner|admin(?:istrator)?|mod(?:erator)?|helper)(?![a-z0-9_])");
    public static boolean matches(Text text, String playerName) {
        if (text == null) return false;
        String label = text.getString().replaceAll("§.", "");
        if (playerName != null) label = label.replace(playerName, "");
        if (ROLE.matcher(label).find()) return true;
        return text.visit((Style style, String part) -> {
            if (style.getColor() == null) return Optional.<Boolean>empty();
            int rgb = style.getColor().getRgb(), r = (rgb >> 16) & 255, g = (rgb >> 8) & 255, b = rgb & 255;
            boolean green = g >= 110 && g > r * 1.25 && g > b * 1.15;
            boolean icon = part.codePoints().anyMatch(c -> c >= 0xE000 && c <= 0xF8FF
                    || "●✔✓★✦◆■⬤🟢".codePoints().anyMatch(symbol -> symbol == c));
            return green && icon ? Optional.of(true) : Optional.<Boolean>empty();
        }, Style.EMPTY).orElse(false);
    }
}
