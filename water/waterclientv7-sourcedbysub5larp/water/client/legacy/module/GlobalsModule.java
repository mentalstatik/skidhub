package water.client.legacy.module;

import dev.wateroffline.OfflineSupport;
import water.client.internal.BooleanSetting;
import water.client.internal.KeyBindManager;
import water.client.internal.PlayerUpdateEvent;
import water.client.internal.SharedGuiManager;
import water.client.internal.Subscribe;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public final class GlobalsModule extends LegacyModule {
  private final BooleanSetting inTagsSetting =
      this.getRunnable(
          new BooleanSetting(
              "Показывать в тегах",
              "Логотип клиента рядом с именем игроков Water Client в табличках над головой.",
              true));
  private final BooleanSetting inTabSetting =
      this.getRunnable(
          new BooleanSetting(
              "Показывать в табе",
              "Логотип клиента рядом с именем игроков Water Client в списке игроков (Tab).",
              true));
  private final BooleanSetting shareGuiSetting =
      this.getRunnable(
          new BooleanSetting(
              "Транслировать гуй",
              "Пользователи Water Client рядом видят ваш открытый гуй в мире перед вами.",
              true));
  private final BooleanSetting remoteGuisSetting =
      this.getRunnable(
          new BooleanSetting(
              "Гуй игроков в мире",
              "Показывает открытые гуи других пользователей Water Client у их лица.",
              true));

  public GlobalsModule() {
    super(
        "Globals",
        "Показывает метку клиента у других пользователей WaterClientRuntime.",
        LegacyCategory.UTILS);
  }

  public static GlobalsModule isInstance() {
    return LegacyModuleManager.getINSTANCE().isInstance(GlobalsModule.class);
  }

  @Override
  protected void onDisable() {
    KeyBindManager.INSTANCE.initializeForKeyBindManager();
    SharedGuiManager.clear();
  }

  @Subscribe
  public void onTick(PlayerUpdateEvent playerUpdateEvent) {}

  @Override
  protected void onEnable() {
    OfflineSupport.notifyUnavailable(this.getString());
  }

  @Override
  public boolean defaultEnabled() {
    return false;
  }

  public static boolean isInstanceForInTagsSetting() {
    OptimizationModule.ensureInitialized();
    GlobalsModule globalsModule = isInstance();
    if (globalsModule != null && globalsModule.isEnabled()) {
      if (globalsModule.inTagsSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static boolean isInstanceForShareGuiSetting() {
    OptimizationModule.ensureInitialized();
    GlobalsModule globalsModule = isInstance();
    if (globalsModule != null && globalsModule.isEnabled()) {
      if (globalsModule.shareGuiSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static boolean isInstanceForRemoteGuisSetting() {
    OptimizationModule.ensureInitialized();
    GlobalsModule globalsModule = isInstance();
    if (globalsModule != null && globalsModule.isEnabled()) {
      if (globalsModule.remoteGuisSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static boolean isInstanceForInTabSetting() {
    OptimizationModule.ensureInitialized();
    GlobalsModule globalsModule = isInstance();
    if (globalsModule != null && globalsModule.isEnabled()) {
      if (globalsModule.inTabSetting.getValue()) {
        return true;
      }
    }
    return false;
  }
}
