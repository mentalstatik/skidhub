package water.client.module.features;

import com.google.gson.JsonObject;
import dev.wateroffline.OfflineSupport;
import net.minecraft.client.MinecraftClient;
import water.client.internal.ConfigSharing;
import water.client.internal.GuiStateStore;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class ConfigShareModule extends FeatureModule {
  private static ConfigShareModule INSTANCE;
  public volatile String string = "";
  public volatile String message = "";
  public volatile boolean enabled = false;
  public volatile boolean primaryEnabled = false;

  public ConfigShareModule() {
    super("Config Share", FeatureCategory.CLIENT);
    INSTANCE = this;
  }

  public static ConfigShareModule getINSTANCE() {
    return INSTANCE;
  }

  @Override
  public void onEnable() {
    OfflineSupport.notifyUnavailable(this.getName());
  }

  public void uploadConfig(Runnable runnable) {
    MinecraftClient instance = MinecraftClient.getInstance();
    Runnable runnable2 = runnable;
    instance.execute(
        () -> {
          this.string = "";
          this.message = "Publishing is disabled. Only jivido is available online.";
          WaterModule.ensureInitialized();
          this.enabled = false;
          if (runnable2 != null) {
            runnable2.run();
          }
        });
  }

  public void downloadConfig(String text, Runnable runnable) {
    WaterModule.ensureInitialized();
    if (!this.primaryEnabled) {
      this.primaryEnabled = true;
      this.message = "";
      Runnable runnable2 = runnable;
      String string2 = text;
      Thread thread =
          new Thread(
              () -> {
                try {
                  JsonObject startsWith = ConfigSharing.getStartsWith(string2);
                  MinecraftClient instance = MinecraftClient.getInstance();
                  instance.execute(
                      () -> {
                        WaterModule.ensureInitialized();
                        try {
                          GuiStateStore.getCONFIG_SLOTS().getParent(startsWith, string2);
                          this.string = string2;
                        } catch (Exception failure) {
                          this.message = failure.getMessage();
                        } finally {
                          this.primaryEnabled = false;
                          if (runnable2 != null) {
                            runnable2.run();
                          }
                        }
                      });
                } catch (Exception failure2) {
                  MinecraftClient instance2 = MinecraftClient.getInstance();
                  instance2.execute(
                      () -> {
                        this.message = failure2.getMessage();
                        WaterModule.ensureInitialized();
                        this.primaryEnabled = false;
                        if (runnable2 != null) {
                          runnable2.run();
                        }
                      });
                }
              },
              "Water-Cloud-Import");
      thread.setDaemon(true);
      thread.start();
    }
  }
}
