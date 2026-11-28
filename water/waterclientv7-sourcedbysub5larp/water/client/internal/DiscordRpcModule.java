package water.client.internal;

import dev.wateroffline.OfflineSupport;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;
import water.client.module.features.WaterModule;

public final class DiscordRpcModule extends FeatureModule {
  private static DiscordRpcModule INSTANCE;
  private static final String elementCodec = "DiscordRPC";

  public DiscordRpcModule() {
    super(elementCodec, FeatureCategory.CLIENT);
    INSTANCE = this;
  }

  public static boolean isEnabledForINSTANCE() {
    WaterModule.ensureInitialized();
    return INSTANCE != null && INSTANCE.isEnabled();
  }

  @Override
  public void onEnable() {
    OfflineSupport.notifyUnavailable(this.getName());
  }

  @Override
  public void onDisable() {
    DiscordRpcManager.initializeForDiscordRpcManager();
  }
}
