package com.drdonut;

import com.drdonut.license.LicenseGuard;
import com.drdonut.license.ProtectedContent;
import com.drdonut.module.Category;
import com.drdonut.module.ModuleManager;
import com.drdonut.modules.BlockEspScanner;
import com.drdonut.modules.ClickGuiScreen;
import com.drdonut.modules.ClientConfig;
import com.drdonut.modules.ClientEntry;
import com.drdonut.modules.ClientHooks;
import com.drdonut.modules.ClientSoundRegistry;
import com.drdonut.modules.ConfigSlotManager;
import com.drdonut.modules.Freecam;
import com.drdonut.modules.GambleRiggerScreenHooks;
import com.drdonut.modules.GuiSoundPlayer;
import com.drdonut.modules.GuiSoundSettings;
import com.drdonut.modules.HoleEspScanner;
import com.drdonut.modules.MotionBlurRenderer;
import com.drdonut.modules.NanoVGOverlayRenderer;
import com.drdonut.modules.NotificationsHud;
import com.drdonut.modules.ServerLightCache;
import com.drdonut.modules.SpotifyBridge;
import com.drdonut.modules.StorageEspScanner;
import com.drdonut.modules.SusChunkRenderer;
import com.drdonut.modules.ThemeManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.StartTick;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Join;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SixSevenClient implements ClientModInitializer {

    public static final String MOD_ID = "sixsevenclient";

    public static final String NAME = "67Client";

    public static final String VERSION = "1.6.2";

    public static final Logger LOGGER = LoggerFactory.getLogger("67Client");

    private static ModuleManager modules;

    private static ThemeManager themes;

    private static ClientConfig config;

    private static ConfigSlotManager configStore;

    private static ClientEntry hud;

    private static NotificationsHud notifications;

    private static SpotifyBridge spotify;

    private static GuiSoundSettings soundSettings;

    private static boolean startupSoundPlayed;

    public static ModuleManager modules() {
        return modules;
    }

    public static ThemeManager themes() {
        return themes;
    }

    public static ClientConfig config() {
        return config;
    }

    public static ConfigSlotManager configStore() {
        return configStore;
    }

    public static ClientEntry hud() {
        return hud;
    }

    public static SpotifyBridge spotify() {
        return spotify;
    }

    public static GuiSoundSettings sounds() {
        return soundSettings;
    }

    public static NotificationsHud notifications() {
        return notifications;
    }

    public void onInitializeClient() {
        byte[] contentKey = LicenseGuard.enforce(LOGGER);
        LicenseGuard.requireSession(25);
        ProtectedContent.init(contentKey);
        ProtectedContent.activate(LOGGER, "com.drdonut.secured.SecuredFeature");
        LicenseGuard.requireSession(61);
        LOGGER.info("{} {} initializing", "67Client", "1.6.2");
        MinecraftClient clientInstance = MinecraftClient.getInstance();
        if (clientInstance != null && clientInstance.options != null) {
            clientInstance.options.pauseOnLostFocus = false;
        }
        ClientSoundRegistry.bootstrap();
        themes = new ThemeManager();
        soundSettings = new GuiSoundSettings();
        modules = new ModuleManager();
        LicenseGuard.requireSession(103);
        spotify = new SpotifyBridge();
        notifications = new NotificationsHud(themes, modules.hud);
        hud = new ClientEntry(modules, themes, spotify, notifications);
        config = new ClientConfig(modules, themes);
        config.addSection("hud", hud::toJson, hud::fromJson);
        config.addSection("panels", ClickGuiScreen.state()::toJson, ClickGuiScreen.state()::fromJson);
        config.addSection("sounds", soundSettings::toJson, soundSettings::fromJson);
        config.load();
        configStore = new ConfigSlotManager(config);
        configStore.loadAll();
        GuiSoundPlayer.init(soundSettings);
        modules.setOpenGuiAction(() -> MinecraftClient.getInstance().setScreen(new ClickGuiScreen()));
        modules.setToggleListener((module, enabled) -> {
            if (!ConfigSlotManager.applying && module.getCategory() != Category.CLIENT && MinecraftClient.getInstance().world != null && modules.hud.notifications.get()) {
                notifications.push(module.getName(), enabled);
                GuiSoundPlayer.notification(enabled);
            }
        });
        NanoVGOverlayRenderer.init(hud, notifications);
        ClientHooks.init();
        ScreenEvents.AFTER_INIT.register((AfterInit) (client, screen, scaledWidth, scaledHeight) -> {
            if (screen instanceof TitleScreen && !startupSoundPlayed) {
                startupSoundPlayed = true;
                GuiSoundPlayer.playStartup();
            }
            if (client.options != null && client.options.pauseOnLostFocus) {
                client.options.pauseOnLostFocus = false;
            }
        });
        GambleRiggerScreenHooks.register();
        spotify.start();
        ClientPlayConnectionEvents.JOIN.register((Join) (handler, sender, client) -> clearSusState());
        ClientPlayConnectionEvents.DISCONNECT.register((Disconnect) (handler, client) -> clearSusState());
        ClientTickEvents.END_CLIENT_TICK.register((EndTick) client -> modules.onTick());
        ClientTickEvents.START_CLIENT_TICK.register((StartTick) client -> {
            Freecam f = modules.freecam;
            if (f != null && f.isActive()) {
                Freecam.reapplyBodyInput(client);
            }
            modules.onCombatTick();
        });
        ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping) client -> {
            config.save();
            spotify.stop();
        });
    }

    private static void clearSusState() {
        ServerLightCache.get().clear();
        modules.susChunkFinder.scanner.clear();
        SusChunkRenderer.reset();
        if (modules.clusterEsp != null) {
            modules.clusterEsp.clear();
        }
        if (modules.chunkFinder != null) {
            modules.chunkFinder.clear();
        }
        if (modules.blockEntityEsp != null) {
            modules.blockEntityEsp.clear();
        }
        StorageEspScanner.clear();
        BlockEspScanner.clear();
        HoleEspScanner.clear();
        if (modules.jumpCircles != null) {
            modules.jumpCircles.clear();
        }
        if (modules.hitParticles != null) {
            modules.hitParticles.clear();
        }
        if (modules.customAccessories != null) {
            modules.customAccessories.clear();
        }
        MotionBlurRenderer.reset();
    }
}
