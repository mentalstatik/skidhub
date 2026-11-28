package com.zenya;

import com.zenya.module.ModuleManager;
import com.zenya.module.modules.client.Hud;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.gui.screen.option.GameOptionsScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ZenyaClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("FrostV2");
    private static KeyBinding rightShiftKey;
    private static boolean menuKeyPressed = false;
    private static ClientWorld lastWorld = null;

    @Override
    public void onInitializeClient() {
        LOGGER.info("Initializing Frost Client V2 for Minecraft 1.21.11");

        com.zenya.sound.SoundManager.registerSounds();
        ModuleManager.INSTANCE.init();
        net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents.ALLOW_CHAT.register(
                com.zenya.module.modules.misc.AutoBuilder::allowChat);
        net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents.ALLOW_COMMAND.register(
                com.zenya.module.modules.misc.AutoBuilder::allowPriceCommand);
        net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents.GAME.register(
                com.zenya.module.modules.misc.AutoBuilder::onAuctionMessage);
        net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents.GAME.register(
                com.zenya.module.modules.misc.TunnelBaseFinder::onAuctionMessage);
        net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents.GAME.register(
                com.zenya.module.modules.donut.ElytraBaseFinder::onServerMessage);
        var susFinder = ModuleManager.INSTANCE.getModuleByName("Sus Chunk Finder");
        if (susFinder instanceof com.zenya.module.modules.smps.SusChunkFinder finder) {
            net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.CHUNK_LOAD.register((world, chunk) -> finder.onChunkLoaded(chunk));
            net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.CHUNK_UNLOAD.register((world, chunk) -> finder.onChunkUnloaded(chunk));
        }
        ClientTickEvents.START_CLIENT_TICK.register(com.zenya.utils.PvpInputManager::tick);
        var combinedFinder = ModuleManager.INSTANCE.getModuleByName("Highly Sus Chunks");
        if (combinedFinder instanceof com.zenya.module.modules.smps.HighlySuspiciousChunks finder) {
            net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.CHUNK_LOAD.register((world, chunk) -> finder.onChunkLoaded(chunk));
            net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.CHUNK_UNLOAD.register((world, chunk) -> finder.onChunkUnloaded(chunk));
        }
        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.CLIENT_STOPPING.register(
                client -> {
                    if (BuildConfig.AUTH_ENABLED) {
                        com.zenya.presence.FrostPresenceService.INSTANCE.shutdown();
                    }
                    com.zenya.utils.renderer.RenderUtil.shutdownBlur();
                    com.zenya.utils.renderer.arrow.ArrowPipeline.shutdown();
                    com.zenya.utils.renderer.itemglow.ItemGlowRenderer.shutdown();
                    com.zenya.utils.renderer.target.TargetHaloPipeline.shutdown();
                    com.zenya.utils.renderer.sky.NebulaSkyPipeline.shutdown();
                    com.zenya.utils.renderer.wetworld.WetWorldPipeline.shutdown();
                    com.zenya.utils.renderer.gtadeath.GtaDeathPipeline.shutdown();
                });

        net.minecraft.client.option.KeyBinding.Category zenyaCategory =
                new net.minecraft.client.option.KeyBinding.Category(net.minecraft.util.Identifier.of("zenya", "category"));

        rightShiftKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.zenya.toggle_menu",
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                zenyaCategory
        ));

        HudElementRegistry.addLast(net.minecraft.util.Identifier.of("frost", "client_hud"), (context, tickCounter) -> {
            net.minecraft.client.MinecraftClient mc = net.minecraft.client.MinecraftClient.getInstance();
            if (mc.player == null || mc.currentScreen instanceof com.zenya.gui.ClickGUI) {
                return;
            }
            // Every glass HUD element samples the same clean world frame. This
            // avoids one full-resolution framebuffer copy per individual card.
            context.drawDeferredElements();
            com.zenya.utils.renderer.RenderUtil.beginBlurFrame();
            try {
                Hud.beginColorFrame();
                com.zenya.module.modules.smps.SpawnerTags.renderHud(context, tickCounter.getTickProgress(false));
                com.zenya.module.modules.donut.RegionMap.renderHud(context);
                Hud.renderHud(context);
                com.zenya.module.modules.misc.AutoBuilder.renderHud(context);
                com.zenya.module.modules.render.TotemSaver.render(context);
                com.zenya.module.modules.misc.SpotifyHUD.render(context, tickCounter.getTickProgress(false));
                com.zenya.module.modules.render.AlbumCover.renderHud(context);
                com.zenya.module.modules.misc.AutoElytraFly.renderHud(context);
                com.zenya.module.modules.render.PearlTracers.renderHud(context);
                com.zenya.module.modules.render.PlayerESP.renderHud(context);
                com.zenya.module.modules.render.TargetHud.renderHud(context);
                com.zenya.module.modules.render.Nametags.renderHud(context);
            } finally {
                com.zenya.utils.renderer.RenderUtil.endBlurFrame();
            }
        });

        // Fabric's custom HUD layer is drawn after vanilla's toast pass. Draw
        // active toasts once more at the absolute end so finder notifications
        // remain above the module list, region map, and every Frost HUD card.
        HudElementRegistry.addLast(net.minecraft.util.Identifier.of("frost", "top_toasts"), (context, tickCounter) -> {
            net.minecraft.client.MinecraftClient mc = net.minecraft.client.MinecraftClient.getInstance();
            context.drawDeferredElements();
            if (mc.getToastManager() != null) mc.getToastManager().draw(context);
            context.drawDeferredElements();
        });

        // Add a Frost entry to the vanilla Options screen through Fabric's screen API.
        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (screen instanceof GameOptionsScreen) {
                Screens.getButtons(screen).add(
                        ButtonWidget.builder(
                                        com.zenya.utils.ZenyaFont.brand("Frost Client  ›"),
                                        btn -> client.setScreen(new com.zenya.gui.FrostOptionsScreen(screen))
                                )
                                .dimensions(4, screen.height - 26, 150, 20)
                                .build()
                );
            }
        });
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (BuildConfig.AUTH_ENABLED) {
                com.zenya.presence.FrostPresenceService.INSTANCE.tick(client);
            }
            if (client.world != lastWorld) {
                lastWorld = client.world;
                ModuleManager.INSTANCE.onWorldChange();
            }

            // Input leases advance once, at START_CLIENT_TICK, before vanilla consumes them.
            ModuleManager.INSTANCE.onTick();

            int menuBind = com.zenya.module.modules.client.ZenyaPlus.getMenuBind();
            if (menuBind != 0) {
                try {
                    boolean inGame = client.currentScreen == null
                            || client.currentScreen instanceof com.zenya.gui.ClickGUI;
                    if (inGame) {
                        boolean pressed = org.lwjgl.glfw.GLFW.glfwGetKey(
                                client.getWindow().getHandle(), menuBind) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
                        if (pressed && !menuKeyPressed) {
                            if (client.currentScreen instanceof com.zenya.gui.ClickGUI gui) {
                                gui.requestClose();
                            } else {
                                client.setScreen(new com.zenya.gui.ClickGUI());
                            }
                        }
                        menuKeyPressed = pressed;
                    } else {
                        // Any non-game screen is open — treat the key as "not held"
                        // so the very first press after returning to the game is detected.
                        menuKeyPressed = false;
                    }
                } catch (Exception ignored) {
                }
            }

            if (client.currentScreen == null && client.getWindow() != null) {
                for (com.zenya.module.Module m : ModuleManager.INSTANCE.getModules()) {
                    int bind = m.getBind();
                    com.zenya.module.ActivatableModule activatable =
                            m instanceof com.zenya.module.ActivatableModule a ? a : null;
                    int activationKey = activatable != null ? activatable.getActivationKey() : 0;
                    if (bind != 0) {
                        try {
                            boolean pressed = org.lwjgl.glfw.GLFW.glfwGetKey(client.getWindow().getHandle(), bind) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
                            if (pressed && !m.wasBindPressed && activationKey != bind) {
                                m.onBindPressed();
                            }
                            m.wasBindPressed = pressed;
                        } catch (Exception ignored) {
                        }
                    }

                    if (activatable != null && activationKey != 0) {
                        try {
                            boolean pressed = org.lwjgl.glfw.GLFW.glfwGetKey(client.getWindow().getHandle(), activationKey) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
                            if (pressed && !activatable.wasActivationKeyPressed) {
                                activatable.onActivationKeyPressed();
                            }
                            activatable.wasActivationKeyPressed = pressed;
                        } catch (Exception ignored) {
                        }
                    }
                }
            }
        });
    }
}
