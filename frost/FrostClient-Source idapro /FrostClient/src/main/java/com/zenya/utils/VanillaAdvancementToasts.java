package com.zenya.utils;

import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementDisplay;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.advancement.AdvancementFrame;
import net.minecraft.advancement.AdvancementRequirements;
import net.minecraft.advancement.AdvancementRewards;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.toast.AdvancementToast;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/** Builds genuine vanilla AdvancementToast instances with client-only content. */
public final class VanillaAdvancementToasts {
    public static final String CHUNK_FINDER_PREFIX = "chunk_finder_notice_";
    private static final AtomicLong IDS = new AtomicLong();
    private VanillaAdvancementToasts() {}

    public static void chunkFinder(ItemStack icon, Text description) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.getToastManager() == null) return;
        AdvancementDisplay display = new AdvancementDisplay(
                icon.copy(), description, Text.empty(), Optional.empty(),
                AdvancementFrame.TASK, true, false, false);
        Advancement advancement = new Advancement(Optional.empty(), Optional.of(display),
                AdvancementRewards.NONE, Map.of(), AdvancementRequirements.EMPTY, false);
        AdvancementEntry entry = new AdvancementEntry(
                Identifier.of("zenya", CHUNK_FINDER_PREFIX + IDS.incrementAndGet()), advancement);
        client.getToastManager().add(new AdvancementToast(entry));
    }
}
