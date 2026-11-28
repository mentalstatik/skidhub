package com.zenya.module.modules.misc;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.utils.PlayerDetectorToast;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public final class PlayerDetector extends Module {
    private final Set<UUID> visiblePlayers = new HashSet<>();
    private int scanClock;

    public PlayerDetector() {
        super("Player Detector", Category.MISC);
        setDescription("Alerts you when another player enters the loaded world.");
    }

    @Override
    public void onEnable() {
        visiblePlayers.clear();
        scanClock = 0;
    }

    @Override
    public void onDisable() {
        visiblePlayers.clear();
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null || ++scanClock < 5) return;
        scanClock = 0;
        Set<UUID> loadedNow = new HashSet<>();
        for (PlayerEntity player : mc.world.getPlayers()) {
            if (player == mc.player || player.isRemoved()) continue;
            UUID uuid = player.getUuid();
            loadedNow.add(uuid);
            if (visiblePlayers.add(uuid)) notifyPlayer(player);
        }
        visiblePlayers.retainAll(loadedNow);
    }

    private void notifyPlayer(PlayerEntity player) {
        String name = player.getName().getString();
        String coords = String.format(java.util.Locale.ROOT, "%.1f, %.1f, %.1f",
                player.getX(), player.getY(), player.getZ());
        // Keep the alert in one clean, readable toast instead of duplicating
        // it in chat and making busy servers noisy.
        var entry = mc.getNetworkHandler() == null ? null
                : mc.getNetworkHandler().getPlayerListEntry(player.getUuid());
        SkinTextures skin = entry == null ? null : entry.getSkinTextures();
        mc.getToastManager().add(new PlayerDetectorToast(name, "XYZ " + coords, skin));
        mc.player.playSound(SoundEvents.UI_TOAST_IN, 0.65f, 1.05f);
    }
}
