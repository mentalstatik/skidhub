package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.scoreboard.Team;
import net.minecraft.world.GameMode;

public final class StaffListScanner {

    private static final int scanIntervalTicks;

    private final StaffList staffList;

    private volatile List<PlayerEntry> currentStaff = List.of();

    private Set<String> previousStaffNames = new HashSet<>();

    private boolean scanInitialized;

    private int tickCounter;

    private static volatile List<PlayerEntry> injectedStaff;

    public StaffListScanner(StaffList staffList) {
        this.staffList = staffList;
    }

    public List<PlayerEntry> current() {
        List injected = injectedStaff;
        return injected != null ? injected : this.currentStaff;
    }

    public void reset() {
        this.previousStaffNames = new HashSet<>();
        this.scanInitialized = false;
        this.currentStaff = List.of();
        this.tickCounter = 0;
    }

    public void clear() {
        this.reset();
    }

    public void tick() {
        if (injectedStaff == null && ++this.tickCounter % 10 == 0) {
            this.scan();
        }
    }

    private void scan() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayNetworkHandler clientPlayNetworkHandler = client.getNetworkHandler();
        if (clientPlayNetworkHandler != null && client.player != null) {
            StaffDetectionConfig staffDetectionConfig = this.staffList.detectConfig();
            UUID selfId = client.player.getUuid();
            HashSet listedIds = new HashSet();
            for (PlayerListEntry entry : clientPlayNetworkHandler.getListedPlayerListEntries()) {
                listedIds.add(entry.getProfile().id());
            }
            ArrayList<PlayerEntry> detected = new ArrayList<>();
            for (PlayerListEntry entry : clientPlayNetworkHandler.getPlayerList()) {
                UUID entryId = entry.getProfile().id();
                if (!entryId.equals(selfId)) {
                    String playerName = entry.getProfile().name();
                    if (playerName != null && !playerName.isEmpty()) {
                        boolean vanished = entry.getGameMode() == GameMode.field_9219 || !listedIds.contains(entryId);
                        if (!vanished || staffDetectionConfig.showVanished()) {
                            Team team = entry.getScoreboardTeam();
                            PlayerEntry staffEntry = StaffEntryClassifier.classify(playerName, entry.getDisplayName(), team == null ? null : team.getPrefix(), team == null ? null : team.getSuffix(), team == null ? null : team.getName(), vanished, entry.getLatency(), staffDetectionConfig);
                            if (staffEntry != null) {
                                detected.add(staffEntry);
                            }
                        }
                    }
                }
            }
            detected.sort(Comparator.comparing(PlayerEntry::vanished).thenComparing(Comparator.comparingInt(PlayerEntry::priority).reversed()).thenComparing(entry -> entry.name().toLowerCase(Locale.ROOT)));
            HashSet currentNames = new HashSet();
            for (PlayerEntry entry : detected) {
                currentNames.add(entry.name());
            }
            if (this.scanInitialized) {
                for (PlayerEntry entry : detected) {
                    if (!this.previousStaffNames.contains(entry.name())) {
                        this.staffList.onStaffAppear(entry);
                    }
                }
            }
            this.previousStaffNames = currentNames;
            this.scanInitialized = true;
            this.currentStaff = List.copyOf(detected);
        } else {
            this.currentStaff = List.of();
            this.previousStaffNames = new HashSet<>();
            this.scanInitialized = false;
        }
    }

    public static void injectForTest(List<PlayerEntry> entries) {
        injectedStaff = entries == null ? null : List.copyOf(entries);
    }

    public static void clearInject() {
        injectedStaff = null;
    }

    static {
        scanIntervalTicks = 10;
    }
}
