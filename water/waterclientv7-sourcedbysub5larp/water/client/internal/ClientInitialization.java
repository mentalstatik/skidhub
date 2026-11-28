package water.client.internal;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.resource.ResourceType;
import net.minecraft.resource.SynchronousResourceReloader;
import net.minecraft.util.Identifier;
import water.client.legacy.LegacyModuleManager;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;

public final class ClientInitialization {
  private ClientInitialization() {}

  public static void createDirectories() {
    ConfigManager.createDirectoriesForConfigManager();
    ModuleManager.INSTANCE.writeForFeatureModules();
    HolyWorldEventPoller.INSTANCE.resetScheduledExecutorService();
    IrcManager.INSTANCE.resetScheduledExecutorService();
    PartyManager.INSTANCE.initialize();
    LiteApiController.INSTANCE.clear();
    Render2D.resetGpuBuffer();
    FeatureModule.ensureInitialized();
  }

  public static void init() {
    Render2D.registerReloadListenerForLogger();
    GuiResourceWarmup.getINSTANCE();
    PopupAnimation.initialize();
    GuiMovementInput.getINSTANCE();
    LegacyModuleManager.getINSTANCE().getString();
    ConfigManager.addProperty();
    CommandManager.getINSTANCE().applyCommandManager();
    ChatMacroHandler.getINSTANCE();
    DragManager.getINSTANCE().has();
    HolyWorldEventPoller.INSTANCE.start();
    ClientSounds.register();
    LiteApiController.INSTANCE.start();
    ClientLifecycleEvents.CLIENT_STOPPING.register(minecraftClient -> createDirectories());
    WaveyCapesInitializer.INSTANCE.init();
    ShulkerPreviewInitializer.init();
    ChatHeads.initialize();
    ChatAnimationPaths.getConfigDir();
    Thread thread = new Thread(DiscordRpcManager::initialize, "Water-Client-Discord-RPC-Init");
    thread.setDaemon(true);
    thread.start();
    MinecraftClient instance = MinecraftClient.getInstance();
    Runnable runnable =
        () -> {
          GifLoader.preload("waterclient:gif/kity.gif");
          FontWarmup.isBlankForFontWarmup();
        };
    if (instance != null) {
      instance.execute(runnable);
    } else {
      runnable.run();
    }
    Identifier identifier = Identifier.of("waterclient", "ui_font_rewarmup");
    ResourceLoader.get(ResourceType.CLIENT_RESOURCES)
        .registerReloader(
            identifier,
            (SynchronousResourceReloader)
                (resourceManager -> {
                  MinecraftClient instance2 = MinecraftClient.getInstance();
                  if (instance2 != null) {
                    instance2.execute(
                        () -> {
                          boolean flag = !FontWarmup.primaryEnabled;
                          FontWarmup.primaryEnabled = true;
                          if (flag) {
                            FontWarmup.isBlankForFontWarmup();
                          } else {
                            FontWarmup.isBlank();
                            try {
                              GuiResourceWarmup.resetCount();
                            } catch (Throwable failure) {
                            }
                          }
                        });
                  }
                }));
  }
}
