package water.client.legacy.module;

import water.client.internal.BooleanSetting;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public final class SeeInvisibleModule extends LegacyModule {
  private static SeeInvisibleModule INSTANCE;
  private final BooleanSetting solidSetting =
      this.getRunnable(
          new BooleanSetting("Solid", "Makes invisible entities fully visible.", false));

  public SeeInvisibleModule() {
    super("SeeInvisible", "Lets you see invisible players and entities.", LegacyCategory.VISUALS);
    INSTANCE = this;
  }

  public static SeeInvisibleModule getINSTANCEForINSTANCE() {
    SeeInvisibleModule instance =
        LegacyModuleManager.getINSTANCE().isInstance(SeeInvisibleModule.class);
    return instance != null ? instance : INSTANCE;
  }

  public boolean isEnabledForSeeInvisibleModule() {
    return this.isEnabled();
  }

  public boolean isSolid() {
    return this.solidSetting.getValue();
  }

  public int getCount() {
    return 654311423;
  }
}
