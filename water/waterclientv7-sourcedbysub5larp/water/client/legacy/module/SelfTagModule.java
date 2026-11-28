package water.client.legacy.module;

import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public final class SelfTagModule extends LegacyModule {
  public SelfTagModule() {
    super(
        "Self Tag",
        "Показывает ванильную табличку с ником над вами (от 3-го лица).",
        LegacyCategory.VISUALS);
  }

  public static boolean canINSTANCE() {
    SelfTagModule instance = LegacyModuleManager.getINSTANCE().isInstance(SelfTagModule.class);
    return instance != null && instance.isEnabled();
  }
}
