package com.zenya.presence;

import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import java.util.UUID;

/** Badge formatting is isolated so a texture can replace the text later. */
public final class FrostBadgeRenderer {
    private FrostBadgeRenderer() {}

    public static String decorate(String name, UUID uuid) {
        if (!com.zenya.module.modules.client.ZenyaPlus.showFrostPlayers()) return name;
        if (FrostUserManager.isFrostUser(uuid)) return name + " [Frost+]";
        return name;
    }

    public static Text decorate(Text name, UUID uuid) {
        if (!com.zenya.module.modules.client.ZenyaPlus.showFrostPlayers()) return name;
        boolean found = FrostUserManager.isFrostUser(uuid);
        if (!found) return name;
        MutableText result = Text.empty();
        result.append(name == null ? Text.literal("Player") : name);
        result.append(Text.literal(found ? " [Frost+]" : " [Not detected]")
                .formatted(found ? Formatting.AQUA : Formatting.GRAY));
        return result;
    }
}
