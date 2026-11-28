package water.client;

import net.fabricmc.api.ClientModInitializer;
import water.client.internal.ClientBootstrap;
import water.client.internal.ClientInitialization;
import water.client.internal.GuiStateStore;
import water.client.module.ModuleManager;
import water.client.module.features.FriendsModule;

public final class WaterClient implements ClientModInitializer {
  private static boolean initialized;

  @Override
  public synchronized void onInitializeClient() {
    if (!initialized) {
      initialized = true;
      new ClientBootstrap().getAlternateTheme();
      ModuleManager.INSTANCE.init();
      FriendsModule.isEnabledForFriendsModule();
      ClientInitialization.init();
      new WaterRuntime().initializeEvents();
      GuiStateStore.load();
    }
  }
}
