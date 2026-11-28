package com.zenya.module;

import com.zenya.module.modules.client.Hud;
import com.zenya.module.modules.client.Themes;
import com.zenya.module.modules.client.ZenyaPlus;
import com.zenya.module.modules.misc.Freelook;
import com.zenya.module.modules.misc.SwingSpeed;
import com.zenya.module.modules.misc.TunnelBaseFinder;
import com.zenya.module.modules.render.BlockESP;
import com.zenya.module.modules.render.Freecam;
import com.zenya.module.modules.render.LightESP;
import com.zenya.setting.BlocksSetting;
import com.zenya.setting.MobsSetting;
import com.zenya.setting.Setting;
import net.minecraft.block.Block;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EntityType;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.fabricmc.loader.api.FabricLoader;

import java.awt.Color;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.List;

public class ModuleManager {
    public static final ModuleManager INSTANCE = new ModuleManager();
    private static final String CONFIG_HEADER = "ZENYA_CONFIG_V2";
    private static final String MODULE_PREFIX = "MODULE";
    private static final String SETTING_PREFIX = "SETTING";
    private static final String HUDPOS_PREFIX = "HUDPOS3";
    private static final String HUDSCALE_PREFIX = "HUDSCALE1";
    private final List<Module> modules = new ArrayList<>();
    private final EnumMap<Category, List<Module>> modulesByCategory = new EnumMap<>(Category.class);
    private boolean initialized = false;
    private boolean loadingConfig = false;

    public void init() {
        if (initialized) {
            return;
        }
        modules.add(new ZenyaPlus());
        modules.add(new com.zenya.module.modules.client.GuiSettings());
        modules.add(new com.zenya.module.modules.client.ConfigManager());
        modules.add(new com.zenya.module.modules.client.CustomFont());
        modules.add(new Hud());
        modules.add(Themes.getInstance());

        modules.add(new com.zenya.module.modules.render.PlayerESP());
        // ESP fills are painter-ordered outside-to-inside. Block Entity Debug
        // is the full block, Block ESP is the middle shell, and Storage ESP is
        // the smallest marker, so every inner colour remains visible at 255 alpha.
        modules.add(new com.zenya.module.modules.smps.BlockEntityDebug());
        modules.add(new BlockESP());
        modules.add(new com.zenya.module.modules.render.StorageESP());
        modules.add(new com.zenya.module.modules.render.BlockNotifier());
        modules.add(new Freecam());
        modules.add(new com.zenya.module.modules.render.FullBright());
        modules.add(new LightESP());
        modules.add(new com.zenya.module.modules.render.PearlTracers());
        modules.add(new com.zenya.module.modules.render.TargetHud());
        modules.add(new com.zenya.module.modules.render.ChinaHat());
        modules.add(new com.zenya.module.modules.render.CircleESP());
        modules.add(new com.zenya.module.modules.render.BlockVisuals());
        modules.add(new com.zenya.module.modules.render.BlockOverlay());
        modules.add(new com.zenya.module.modules.render.WetWorld());
        modules.add(new com.zenya.module.modules.render.SkyShaders());
        modules.add(new com.zenya.module.modules.render.ItemGlow());
        modules.add(new com.zenya.module.modules.render.GtaDeath());
        modules.add(new com.zenya.module.modules.render.BetterGame());
        modules.add(new com.zenya.module.modules.render.NoRender());
        modules.add(new com.zenya.module.modules.render.WorldParticles());
        modules.add(new com.zenya.module.modules.render.PlayerStars());
        modules.add(new com.zenya.module.modules.render.Trails());
        modules.add(new com.zenya.module.modules.render.ViewModel());
        modules.add(new com.zenya.module.modules.render.PenisESP());
        modules.add(new com.zenya.module.modules.render.World());
        modules.add(new com.zenya.module.modules.render.WorldFog());
        modules.add(new com.zenya.module.modules.render.Beautifully());

        modules.add(new com.zenya.module.modules.combat.HoverTotem());
        modules.add(new com.zenya.module.modules.combat.AutoLegitMace());
        modules.add(new com.zenya.module.modules.combat.MaceBomber());
        modules.add(new com.zenya.module.modules.combat.QuickMaceAttack());
        modules.add(new com.zenya.module.modules.combat.AutoCobweb());
        modules.add(new com.zenya.module.modules.combat.AutoHitDelay());
        modules.add(new com.zenya.module.modules.combat.AutoTotem());
        modules.add(new com.zenya.module.modules.combat.AutoInvTotem());
        modules.add(new com.zenya.module.modules.combat.AutoDoubleHand());
        modules.add(new com.zenya.module.modules.combat.AnchorMacro());
        modules.add(new com.zenya.module.modules.combat.AutoCrystal());
        modules.add(new com.zenya.module.modules.combat.Aura());
        modules.add(new com.zenya.module.modules.combat.Triggerbot());
        modules.add(new com.zenya.module.modules.combat.AimAssistV2());
        modules.add(new com.zenya.module.modules.combat.BreachSwap());

        modules.add(new com.zenya.module.modules.combat.DoubleAnchor());
        modules.add(new com.zenya.module.modules.combat.ShieldBreaker());
        modules.add(new com.zenya.module.modules.combat.AutoSwordBot());
        modules.add(new com.zenya.module.modules.combat.ElytraSwap());
        modules.add(new com.zenya.module.modules.combat.CrystalOptimizer());
        modules.add(new com.zenya.module.modules.combat.AutoPotRefill());

        modules.add(new SwingSpeed());
        modules.add(new Freelook());
        modules.add(new TunnelBaseFinder());
        modules.add(new com.zenya.module.modules.misc.FastBridge());
        modules.add(new com.zenya.module.modules.misc.FastPlace());
        modules.add(new com.zenya.module.modules.misc.AutoTool());
        modules.add(new com.zenya.module.modules.misc.Sprint());
        modules.add(new com.zenya.module.modules.misc.WeatherNotifier());
        modules.add(new com.zenya.module.modules.misc.PlayerDetector());
        modules.add(new com.zenya.module.modules.misc.DiscordRPC());
        modules.add(new com.zenya.module.modules.misc.SpotifyHUD());
        modules.add(new com.zenya.module.modules.misc.AutoElytraFly());
        modules.add(new com.zenya.module.modules.render.AlbumCover());
        modules.add(new com.zenya.module.modules.render.SwingAnimations());
        modules.add(new com.zenya.module.modules.render.PlayerLocator());
        modules.add(new com.zenya.module.modules.misc.AutoMiner());
        modules.add(new com.zenya.module.modules.misc.AutoBuilder());
        modules.add(new com.zenya.module.modules.donut.ForgeTrader());
        modules.add(new com.zenya.module.modules.donut.MarketStructureLogger());
        modules.add(new com.zenya.module.modules.donut.AuctionTrader());
        modules.add(new com.zenya.module.modules.donut.ElytraBaseFinder());
        modules.add(new com.zenya.module.modules.smps.HighlySuspiciousChunks());
        modules.add(new com.zenya.module.modules.smps.ChunkFinderPrime());
        modules.add(new com.zenya.module.modules.smps.SeedForcer());
        modules.add(new com.zenya.module.modules.render.FireworkESP());
        modules.add(new com.zenya.module.modules.render.Nametags());
        modules.add(new com.zenya.module.modules.misc.SkinProtect());


        modules.add(new com.zenya.module.modules.smps.SpawnerTags());
        modules.add(new com.zenya.module.modules.smps.SusChunkFinder());

        modules.add(new com.zenya.module.modules.donut.FakeStats());

        modules.add(new com.zenya.module.modules.donut.RegionMap());
        modules.add(new com.zenya.module.modules.donut.RelogMethod());
        modules.add(new com.zenya.module.modules.donut.SpawnerProtect());
        modules.add(new com.zenya.module.modules.render.CustomCrosshair());
        modules.add(new com.zenya.module.modules.render.Indicator());

        modules.add(new com.zenya.module.modules.render.Prediction());
        modules.add(new com.zenya.module.modules.render.TargetESP());
        modules.add(new com.zenya.module.modules.render.AspectRatio());
        modules.add(new com.zenya.module.modules.render.CustomFov());
        modules.add(new com.zenya.module.modules.render.ItemPhysics());
        modules.add(new com.zenya.module.modules.render.TotemParticles());
        modules.add(new com.zenya.module.modules.render.HotbarHider());

        modules.add(new com.zenya.module.modules.render.PerformanceMode());
        modules.add(new com.zenya.module.modules.render.TotemSaver());
        modules.add(new com.zenya.module.modules.render.HandMyItems());
        modules.add(new com.zenya.module.modules.render.PlayerShaders());
        modules.add(new com.zenya.module.modules.render.SpotifyLyricsWorld());
        rebuildCategoryCache();
        initialized = true;
        loadConfig();
        // Presence features are core Frost services: start them on every launch,
        // even when an older config saved either module as disabled.
        enableStartupModules();
        // Config loading suppresses setting callbacks, so apply the persisted
        // theme once more after all settings have been restored.
        com.zenya.module.modules.client.Themes.applySelected();
    }

    private void enableStartupModules() {
        ZenyaPlus.enableFrostPresence();
        for (Module module : modules) {
            if (module instanceof ZenyaPlus
                    || module instanceof com.zenya.module.modules.misc.DiscordRPC) {
                module.applyEnabled(true);
            }
        }
    }

    public void onSettingChanged() {
        if (!initialized || loadingConfig) {
            return;
        }
        // Theme selection is live: changing the preset in the module drawer
        // must update the active accent immediately, even when Themes is off.
        com.zenya.module.modules.client.Themes.applySelected();
        saveConfig();
    }

    /** Full snapshots preserve defaults as well as explicitly changed values. */
    public byte[] buildDiffPayload() { return buildSnapshotPayload(); }

    public byte[] buildSnapshotPayload() {
        java.io.StringWriter text = new java.io.StringWriter();
        try (BufferedWriter writer = new BufferedWriter(text)) {
                writer.write(CONFIG_HEADER);
                writer.newLine();

                for (Module module : modules) {
                    writer.write(MODULE_PREFIX);
                    writer.write('\t');
                    writer.write(encode(module.getName()));
                    writer.write('\t');
                    writer.write(Integer.toString(module.getBind()));
                    writer.write('\t');
                    int activationKey = module instanceof ActivatableModule activatableModule
                            ? activatableModule.getActivationKey()
                            : 0;
                    writer.write(Integer.toString(activationKey));
                    writer.write('\t');
                    writer.write(Boolean.toString(module.isEnabled()));
                    writer.newLine();

                    for (Setting<?> setting : module.getSettings()) {
                        String serialized = serializeSettingValue(setting);
                        if (serialized == null) {
                            continue;
                        }

                        writer.write(SETTING_PREFIX);
                        writer.write('\t');
                        writer.write(encode(module.getName()));
                        writer.write('\t');
                        writer.write(encode(setting.getName()));
                        writer.write('\t');
                        writer.write(encode(serialized));
                        writer.newLine();
                    }
                }

                for (com.zenya.module.modules.client.Hud.HudElement el : com.zenya.module.modules.client.Hud.HudElement.values()) {
                    int[] pos = com.zenya.module.modules.client.Hud.getElementPos(el);
                    writer.write(HUDPOS_PREFIX);
                    writer.write('\t');
                    writer.write(el.name());
                    writer.write('\t');
                    writer.write(Integer.toString(pos[0]));
                    writer.write('\t');
                    writer.write(Integer.toString(pos[1]));
                    writer.newLine();
                    writer.write(HUDSCALE_PREFIX);
                    writer.write('\t');
                    writer.write(el.name());
                    writer.write('\t');
                    writer.write(Float.toString(com.zenya.module.modules.client.Hud.getElementScale(el)));
                    writer.newLine();
                }
        } catch (IOException impossible) { throw new IllegalStateException(impossible); }
        return text.toString().getBytes(StandardCharsets.UTF_8);
    }

    public void saveConfig() {
        if (!initialized || loadingConfig) return;
        Path configFile = getConfigPath();
        try {
            Files.createDirectories(configFile.getParent());
            Files.write(configFile, buildSnapshotPayload());
        } catch (IOException ignored) {}
    }

    public boolean saveNamedConfig(String requestedName, String type) {
        if (requestedName == null || requestedName.isBlank()) return false;
        saveConfig();
        String safeName = requestedName.trim().replaceAll("[^a-zA-Z0-9 _-]", "")
                .replace(' ', '-');
        if (safeName.isBlank()) return false;
        try {
            Path directory = FabricLoader.getInstance().getConfigDir().resolve("frost").resolve("own-configs");
            Files.createDirectories(directory);
            Files.copy(getConfigPath(), directory.resolve(safeName + ".txt"),
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            Files.writeString(directory.resolve(safeName + ".meta"),
                    "name=" + requestedName.trim() + "\ntype=" + (type == null ? "UHC" : type) + "\n",
                    StandardCharsets.UTF_8);
            return true;
        } catch (IOException ignored) {
            return false;
        }
    }

    public void loadConfig() {
        Path configFile = getConfigPath();
        // Import the old per-instance file once, so existing users keep their
        // current setup after Frost moves into the normal config directory.
        if (!Files.exists(configFile)) {
            Path legacy = getLegacyConfigPath();
            if (Files.exists(legacy)) configFile = legacy;
        }
        if (!Files.exists(configFile)) {
            return;
        }

        try { applySnapshot(Files.readAllBytes(configFile)); }
        catch (IOException ignored) { return; }
        saveConfig();
    }

    /** Apply a complete saved snapshot without writing intermediate settings to disk. */
    public void applySnapshot(byte[] data) {
        loadingConfig = true;
        try {
            List<String> lines = new String(data, StandardCharsets.UTF_8).lines().toList();
            for (String line : lines) {
                if (line == null || line.isBlank() || CONFIG_HEADER.equals(line)) {
                    continue;
                }

                if (line.startsWith(MODULE_PREFIX + "\t")) {
                    loadModuleLine(line);
                    continue;
                }

                if (line.startsWith(SETTING_PREFIX + "\t")) {
                    loadSettingLine(line);
                    continue;
                }

                if (line.startsWith(HUDPOS_PREFIX + "\t")) {
                    loadHudPosLine(line);
                    continue;
                }

                if (line.startsWith(HUDSCALE_PREFIX + "\t")) {
                    loadHudScaleLine(line);
                    continue;
                }

                loadLegacyModuleLine(line);
            }
        } finally {
            Themes.applySelected();
            loadingConfig = false;
        }
    }

    private void loadHudPosLine(String line) {
        try {
            String[] parts = line.split("\t");
            if (parts.length < 4) return;
            com.zenya.module.modules.client.Hud.HudElement el = com.zenya.module.modules.client.Hud.HudElement.valueOf(parts[1]);
            int x = Integer.parseInt(parts[2]);
            int y = Integer.parseInt(parts[3]);
            com.zenya.module.modules.client.Hud.setElementPos(el, x, y);
        } catch (Exception ignored) {
        }
    }

    private void loadHudScaleLine(String line) {
        try {
            String[] parts = line.split("\t");
            if (parts.length < 3) return;
            com.zenya.module.modules.client.Hud.HudElement el = com.zenya.module.modules.client.Hud.HudElement.valueOf(parts[1]);
            com.zenya.module.modules.client.Hud.setElementScale(el, Float.parseFloat(parts[2]));
        } catch (Exception ignored) {
        }
    }

    public boolean isLoadingConfig() {
        return loadingConfig;
    }

    public List<Module> getModules() {
        return modules;
    }

    public List<Module> getModulesInCategory(Category category) {
        List<Module> categoryModules = modulesByCategory.get(category);
        return categoryModules == null ? List.of() : categoryModules;
    }

    public Module getModuleByName(String name) {
        if (name == null || name.isBlank()) {
            return null;
        }
        String searchName = name;
        if (name.equalsIgnoreCase("Highly Suspicious Chunks")) searchName = "Highly Sus Chunks";
        if (name.equalsIgnoreCase("Zenya+") || name.equalsIgnoreCase("Xenon")) {
            searchName = "Frost+";
        } else if (name.equalsIgnoreCase("Nebula Sky")) {
            searchName = "Sky Shaders";
        } else if (name.equalsIgnoreCase("Chunk Finder Prime") || name.equalsIgnoreCase("Chunk Finder Reforged")) {
            searchName = "Legacy Chunk Finder";
        } else if (name.equalsIgnoreCase("Auto Sword Bot")) {
            searchName = "Auto PvP Bot";
        }
        for (Module module : modules) {
            if (module.getName().equalsIgnoreCase(searchName)) {
                return module;
            }
        }
        return null;
    }

    public void onTick() {
        final List<Module> mods = modules;
        final int n = mods.size();
        // Local integration-test bootstrap. The marker is created explicitly
        // by the test harness and consumed by AutoBuilder; it never affects a
        // normal or survival session and is removed from the release build.
        var client=net.minecraft.client.MinecraftClient.getInstance();
        if(client.player!=null&&client.player.isCreative()){
            var request=client.runDirectory.toPath().resolve("frost-builder-test.txt");
            if(java.nio.file.Files.isRegularFile(request)){
                Module builder=getModuleByName("Auto Schematic Builder");
                if(builder!=null&&!builder.isEnabled())builder.applyEnabled(true);
            }
        }
        var protector = com.zenya.module.modules.donut.SpawnerProtect.INSTANCE;
        if (protector != null && protector.isEnabled()) {
            try { protector.onTick(); }
            catch (Throwable t) {
                com.zenya.ZenyaClient.LOGGER.warn("Disabling Spawner Protect after tick failure", t);
                protector.setEnabled(false);
            }
        }
        for (int i = 0; i < n; i++) {
            Module module = mods.get(i);
            if (module == protector || com.zenya.module.modules.donut.SpawnerProtect.pauses(module)) continue;
            if (module.isEnabled()) {
                try {
                    module.onTick();
                } catch (Throwable t) {
                    com.zenya.ZenyaClient.LOGGER.warn("Disabling module {} after tick failure", module.getName(), t);
                    if (module.disableAfterFailure()) module.setEnabled(false);
                }
            }
        }
    }

    public void onRender(MatrixStack matrices, float tickDelta) {
        final List<Module> mods = modules;
        final int n = mods.size();
        // World plates are the final world overlay pass. Rendering them after
        // every ESP keeps their translucent fill and seams above terrain and
        // other world geometry instead of allowing a later module to cover
        // parts of a detected chunk.
        for (int i = 0; i < n; i++) {
            Module module = mods.get(i);
            if (isChunkPlateOverlay(module)) continue;
            if(com.zenya.module.modules.render.PerformanceMode.skipEffect(module)) continue;
            renderModule(module, matrices, tickDelta);
        }
        for (int i = 0; i < n; i++) {
            Module module = mods.get(i);
            if (!isChunkPlateOverlay(module)) continue;
            if(com.zenya.module.modules.render.PerformanceMode.skipEffect(module)) continue;
            renderModule(module, matrices, tickDelta);
        }
    }

    private static boolean isChunkPlateOverlay(Module module) {
        return module instanceof com.zenya.module.modules.smps.ChunkFinderPrime
                || module instanceof com.zenya.module.modules.smps.HighlySuspiciousChunks
                || module instanceof com.zenya.module.modules.smps.SusChunkFinder;
    }

    private static void renderModule(Module module, MatrixStack matrices, float tickDelta) {
        if (!module.isEnabled()) return;
        try {
            module.onRender(matrices, tickDelta);
        } catch (Throwable t) {
            com.zenya.ZenyaClient.LOGGER.warn("Disabling module {} after render failure", module.getName(), t);
            if (module.disableAfterFailure()) module.setEnabled(false);
        }
    }

    public void onWorldChange() {
        final List<Module> mods = modules;
        final int n = mods.size();
        for (int i = 0; i < n; i++) {
            Module module = mods.get(i);
            if (!module.isEnabled()) {
                continue;
            }
            try {
                module.onWorldChange();
            } catch (Throwable t) {
                com.zenya.ZenyaClient.LOGGER.warn("Disabling module {} after world-change failure", module.getName(), t);
                if (module.disableAfterFailure()) module.setEnabled(false);
            }
        }
    }

    public void onPacketReceive(net.minecraft.network.packet.Packet<?> packet) {
        final List<Module> mods = modules;
        final int n = mods.size();
        for (int i = 0; i < n; i++) {
            Module module = mods.get(i);
            if (module.isEnabled()) {
                try {
                    module.onPacketReceive(packet);
                } catch (Throwable t) {
                    com.zenya.ZenyaClient.LOGGER.warn("Disabling module {} after packet receive failure", module.getName(), t);
                    if (module.disableAfterFailure()) module.setEnabled(false);
                }
            }
        }
    }

    public boolean onPacketSend(net.minecraft.network.packet.Packet<?> packet) {
        boolean cancel = false;
        final List<Module> mods = modules;
        final int n = mods.size();
        for (int i = 0; i < n; i++) {
            Module module = mods.get(i);
            if (!module.isEnabled()) {
                continue;
            }
            try {
                cancel |= module.onPacketSend(packet);
            } catch (Exception ignored) {
            }
        }
        return cancel;
    }

    private Path getConfigPath() {
        return FabricLoader.getInstance().getConfigDir().resolve("frost").resolve("client-config.txt");
    }

    private Path getLegacyConfigPath() {
        return MinecraftClient.getInstance().runDirectory.toPath().resolve("zenya_config.txt");
    }

    private void loadModuleLine(String line) {
        String[] parts = line.split("\t", 5);
        if (parts.length < 5) {
            return;
        }

        Module module = getModuleByName(decode(parts[1]));
        if (module == null) {
            return;
        }

        try {
            module.applyBind(Integer.parseInt(parts[2]));
            if (module instanceof ActivatableModule activatableModule) {
                activatableModule.applyActivationKey(Integer.parseInt(parts[3]));
            }
            module.applyEnabled(Boolean.parseBoolean(parts[4]));
        } catch (Exception ignored) {
        }
    }

    private void loadSettingLine(String line) {
        String[] parts = line.split("\t", 4);
        if (parts.length < 4) {
            return;
        }

        Module module = getModuleByName(decode(parts[1]));
        if (module == null) {
            return;
        }

        Setting<?> setting = getSettingByName(module, decode(parts[2]));
        if (setting == null) {
            return;
        }

        applySettingValue(setting, decode(parts[3]));
    }

    private void loadLegacyModuleLine(String line) {
        String[] parts = line.split(":", 4);
        if (parts.length < 2) {
            return;
        }

        Module module = getModuleByName(parts[0]);
        if (module == null) {
            return;
        }

        try {
            if (parts.length >= 2) {
                module.applyBind(Integer.parseInt(parts[1]));
            }
            if (parts.length >= 3) {
                if (module instanceof ActivatableModule activatableModule) {
                    activatableModule.applyActivationKey(Integer.parseInt(parts[2]));
                }
            }
            if (parts.length >= 4) {
                module.applyEnabled(Boolean.parseBoolean(parts[3]));
            }
        } catch (Exception ignored) {
        }
    }

    private Setting<?> getSettingByName(Module module, String settingName) {
        if (module.getName().equals("Tunnel Base Finder") && settingName.equals("Mine Finder Areas"))
            settingName="Mine Through Sus Areas";
        for (Setting<?> setting : module.getSettings()) {
            if (setting.matchesName(settingName)) {
                return setting;
            }
        }
        return null;
    }

    private String serializeSettingValue(Setting<?> setting) {
        Object value = setting.getValue();
        if (setting instanceof com.zenya.setting.ThresholdSetting threshold) return threshold.serialize();
        if (setting instanceof com.zenya.setting.OptionMultiSelectSetting multi)
            return String.join(",", multi.getValue().stream().map(this::encode).toList());
        if (setting instanceof BlocksSetting blocksSetting) {
            return serializeBlocks(blocksSetting);
        }
        if (setting instanceof MobsSetting mobsSetting) {
            return serializeMobs(mobsSetting);
        }
        if (setting instanceof com.zenya.setting.StorageBlocksSetting sbs) {
            return serializeStorageBlocks(sbs);
        }
        if (value instanceof Boolean boolValue) {
            return Boolean.toString(boolValue);
        }
        if (value instanceof Float floatValue) {
            return Float.toString(floatValue);
        }
        if (value instanceof Integer intValue) {
            return Integer.toString(intValue);
        }
        if (value instanceof Double doubleValue) {
            return Double.toString(doubleValue);
        }
        if (value instanceof String stringValue) {
            return stringValue;
        }
        if (value instanceof Color colorValue) {
            return colorValue.getRed() + "," + colorValue.getGreen() + "," + colorValue.getBlue() + "," + colorValue.getAlpha();
        }
        return null;
    }

    private static double boundedConfigNumber(Setting<?> setting, String serialized) {
        double number = Double.parseDouble(serialized);
        if (!Double.isFinite(number)) throw new IllegalArgumentException("Non-finite config value");
        if (setting.getMin() instanceof Number min) number = Math.max(min.doubleValue(), number);
        if (setting.getMax() instanceof Number max) number = Math.min(max.doubleValue(), number);
        return number;
    }

    @SuppressWarnings("unchecked")
    private void applySettingValue(Setting<?> setting, String serialized) {
        if (serialized.equals("Highly Suspicious Chunks")) serialized = "Highly Sus Chunks";
        Object value = setting.getValue();

        try {
            if (setting instanceof com.zenya.setting.ThresholdSetting threshold) { threshold.deserialize(serialized); return; }
            if (setting instanceof com.zenya.setting.OptionMultiSelectSetting multi) {
                Set<String> selected = new LinkedHashSet<>();
                if (!serialized.isEmpty()) for (String item : serialized.split(",")) selected.add(decode(item));
                if (selected.remove("Highly Suspicious Chunks")) selected.add("Highly Sus Chunks");
                multi.setValue(selected);
                return;
            }
            if (setting instanceof BlocksSetting blocksSetting) {
                deserializeBlocks(blocksSetting, serialized);
                return;
            }
            if (setting instanceof MobsSetting mobsSetting) {
                mobsSetting.setValue(deserializeMobs(serialized));
                return;
            }
            if (setting instanceof com.zenya.setting.StorageBlocksSetting sbs) {
                deserializeStorageBlocks(sbs, serialized);
                return;
            }
            if (value instanceof Boolean) {
                ((Setting<Boolean>) setting).setValue(Boolean.parseBoolean(serialized));
                return;
            }
            if (value instanceof Float) {
                ((Setting<Float>) setting).setValue((float) boundedConfigNumber(setting, serialized));
                return;
            }
            if (value instanceof Integer) {
                int parsed = (int) Math.round(boundedConfigNumber(setting, serialized));
                ((Setting<Integer>) setting).setValue(parsed);
                return;
            }
            if (value instanceof Double) {
                ((Setting<Double>) setting).setValue(boundedConfigNumber(setting, serialized));
                return;
            }
            if (value instanceof String) {
                ((Setting<String>) setting).setValue(serialized);
                return;
            }
            if (value instanceof Color) {
                String[] colorParts = serialized.split(",", 4);
                if (colorParts.length == 4) {
                    Color color = new Color(
                            Integer.parseInt(colorParts[0]),
                            Integer.parseInt(colorParts[1]),
                            Integer.parseInt(colorParts[2]),
                            Integer.parseInt(colorParts[3])
                    );
                    ((Setting<Color>) setting).setValue(color);
                }
            }
        } catch (Exception ignored) {
        }
    }

    public void applyDeferredSetting(Module module, String settingName, String serializedValue) {
        Setting<?> setting = getSettingByName(module, settingName);
        if (setting != null) {
            applySettingValue(setting, serializedValue);
        }
    }

    private String serializeBlocks(BlocksSetting setting) {
        StringBuilder builder = new StringBuilder();
        for (Block block : setting.getSelectedBlocks()) {
            Identifier id = Registries.BLOCK.getId(block);
            if (id == null) continue;
            if (!builder.isEmpty()) builder.append(',');
            builder.append(id);
        }
        builder.append('|');
        boolean first = true;
        for (java.util.Map.Entry<Block, Color> entry : setting.getColors().entrySet()) {
            Identifier id = Registries.BLOCK.getId(entry.getKey());
            if (id == null) continue;
            if (!first) builder.append(';');
            Color c = entry.getValue();
            builder.append(id).append(':')
                    .append(c.getRed()).append(',')
                    .append(c.getGreen()).append(',')
                    .append(c.getBlue()).append(',')
                    .append(c.getAlpha());
            first = false;
        }
        return builder.toString();
    }

    private void deserializeBlocks(BlocksSetting setting, String serialized) {
        if (serialized == null || serialized.isBlank()) return;
        int pipe = serialized.indexOf('|');
        String selectionPart = pipe < 0 ? serialized : serialized.substring(0, pipe);
        String colorPart = pipe < 0 ? "" : serialized.substring(pipe + 1);

        // Palette v3 replaces the old material-family palette (which assigned
        // identical muted colours to whole groups such as every shulker box,
        // glass variant and copper block). Migrate Block ESP exactly once per
        // instance, while preserving colours the player chooses afterwards.
        java.nio.file.Path paletteMarker = net.fabricmc.loader.api.FabricLoader.getInstance()
                .getConfigDir().resolve("frost").resolve("blockesp-palette-v3");
        boolean migratePalette = "Blocks".equals(setting.getName())
                && java.nio.file.Files.notExists(paletteMarker);

        if (!migratePalette && !colorPart.isBlank()) {
            for (String entry : colorPart.split(";")) {
                // Namespaced keys (minecraft:oak_planks) end at the last colon.
                int colon = entry.lastIndexOf(':');
                if (colon <= 0) continue;
                String blockId = entry.substring(0, colon).trim();
                String[] rgba = entry.substring(colon + 1).split(",");
                if (rgba.length < 4) continue;
                try {
                    Block block = Registries.BLOCK.get(Identifier.tryParse(blockId));
                    if (block != null) {
                        setting.setColor(block, new Color(
                                Integer.parseInt(rgba[0].trim()),
                                Integer.parseInt(rgba[1].trim()),
                                Integer.parseInt(rgba[2].trim()),
                                Integer.parseInt(rgba[3].trim())));
                    }
                } catch (Exception ignored) {
                }
            }
        }

        if (migratePalette) {
            setting.recalculateAllColors();
            try {
                java.nio.file.Files.createDirectories(paletteMarker.getParent());
                java.nio.file.Files.writeString(paletteMarker, "unique-bright-v3");
            } catch (java.io.IOException ignored) {
                // Failure to persist the marker is harmless; the palette will
                // be regenerated on the next load rather than keeping stale
                // grouped colours.
            }
        }

        LinkedHashSet<Block> selection = new LinkedHashSet<>();
        if (!selectionPart.isBlank()) {
            for (String rawId : selectionPart.split(",")) {
                Block b = Registries.BLOCK.get(Identifier.tryParse(rawId.trim()));
                if (b != null) selection.add(b);
            }
        }
        setting.setValue(selection);
    }

    private String serializeMobs(MobsSetting setting) {
        StringBuilder builder = new StringBuilder();
        for (EntityType<?> type : setting.getSelectedMobs()) {
            Identifier id = Registries.ENTITY_TYPE.getId(type);
            if (id == null) {
                continue;
            }
            if (!builder.isEmpty()) {
                builder.append(',');
            }
            builder.append(id);
        }
        return builder.toString();
    }

    private Set<EntityType<?>> deserializeMobs(String serialized) {
        LinkedHashSet<EntityType<?>> mobs = new LinkedHashSet<>();
        if (serialized == null || serialized.isBlank()) {
            return mobs;
        }

        for (String rawId : serialized.split(",")) {
            String mobId = rawId.trim();
            if (mobId.isEmpty()) {
                continue;
            }

            Identifier identifier = Identifier.tryParse(mobId);
            if (identifier == null) {
                continue;
            }

            EntityType<?> type = Registries.ENTITY_TYPE.get(identifier);
            if (type != null) {
                mobs.add(type);
            }
        }

        return mobs;
    }

    private String serializeStorageBlocks(com.zenya.setting.StorageBlocksSetting setting) {
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (String key : setting.getSelected()) {
            if (!first) sb.append(',');
            sb.append(key);
            first = false;
        }
        sb.append('|');
        first = true;
        for (java.util.Map.Entry<String, Color> entry : setting.getColorsSnapshot().entrySet()) {
            if (!first) sb.append(';');
            Color c = entry.getValue();
            sb.append(entry.getKey()).append(':')
                    .append(c.getRed()).append(',')
                    .append(c.getGreen()).append(',')
                    .append(c.getBlue()).append(',')
                    .append(c.getAlpha());
            first = false;
        }
        return sb.toString();
    }

    private void deserializeStorageBlocks(com.zenya.setting.StorageBlocksSetting setting, String serialized) {
        if (serialized == null) return;
        int pipe = serialized.indexOf('|');
        String selectedPart = pipe < 0 ? serialized : serialized.substring(0, pipe);
        String colorsPart = pipe < 0 ? "" : serialized.substring(pipe + 1);

        if (!colorsPart.isBlank()) {
            java.util.LinkedHashMap<String, Color> loaded = new java.util.LinkedHashMap<>();
            for (String entry : colorsPart.split(";")) {
                // Block keys are namespaced (minecraft:chest), so the separator
                // is the LAST colon; splitting on the first one swallowed the
                // whole color payload and silently dropped saved colors.
                int colon = entry.lastIndexOf(':');
                if (colon <= 0) continue;
                String key = entry.substring(0, colon).trim();
                String[] parts = entry.substring(colon + 1).split(",", 4);
                if (parts.length < 4) continue;
                try {
                    loaded.put(key, new Color(
                            Integer.parseInt(parts[0].trim()),
                            Integer.parseInt(parts[1].trim()),
                            Integer.parseInt(parts[2].trim()),
                            Integer.parseInt(parts[3].trim())));
                } catch (NumberFormatException ignored) {
                }
            }
            setting.restoreColors(loaded);
        }

        java.util.LinkedHashSet<String> selected = new java.util.LinkedHashSet<>();
        if (!selectedPart.isBlank()) {
            for (String key : selectedPart.split(",")) {
                String trimmed = key.trim();
                if (!trimmed.isEmpty() && setting.findEntry(trimmed) != null) {
                    selected.add(trimmed);
                }
            }
        }
        setting.setValue(selected);
    }

    private void rebuildCategoryCache() {
        modulesByCategory.clear();
        for (Category category : Category.values()) {
            modulesByCategory.put(category, new ArrayList<>());
        }
        for (Module module : modules) {
            modulesByCategory.computeIfAbsent(module.getCategory(), ignored -> new ArrayList<>()).add(module);
        }
        for (Category category : Category.values()) {
            modulesByCategory.put(category, Collections.unmodifiableList(new ArrayList<>(modulesByCategory.get(category))));
        }
    }

    private String encode(String value) {
        return Base64.getEncoder().encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    private String decode(String value) {
        if (value == null || value.isEmpty()) {
            return "";
        }

        try {
            return new String(Base64.getDecoder().decode(value), StandardCharsets.UTF_8);
        } catch (IllegalArgumentException ignored) {
            return value;
        }
    }
}
