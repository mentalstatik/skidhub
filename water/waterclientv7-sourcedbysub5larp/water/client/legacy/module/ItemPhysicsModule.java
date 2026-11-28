package water.client.legacy.module;

import water.client.internal.ModeValue;
import water.client.internal.NumberValue;
import water.client.internal.SeparatorSetting;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public class ItemPhysicsModule extends LegacyModule {
  private static ItemPhysicsModule INSTANCE;
  private final ModeValue physicsSetting =
      this.getRunnable(
          new ModeValue("Физика", "Режим физики выброшенных предметов.", "Обычная", "Обычная"));
  private final SeparatorSetting groundSetting = this.getRunnable(new SeparatorSetting("На земле"));
  private final NumberValue sizeSetting =
      this.getRunnable(
          new NumberValue(
              "Размер", "Масштаб предметов с физикой в полёте и на земле.", 1.0, 0.5, 2.5, 0.05));

  public ItemPhysicsModule() {
    super(
        "Item Physics", "Добавляет физику падения выброшенным предметам.", LegacyCategory.VISUALS);
    INSTANCE = this;
  }

  public static ItemPhysicsModule getINSTANCEForINSTANCE() {
    ItemPhysicsModule instance =
        LegacyModuleManager.getINSTANCE().isInstance(ItemPhysicsModule.class);
    return instance != null ? instance : INSTANCE;
  }

  public boolean isPhysics() {
    return this.physicsSetting.is("Обычная");
  }

  public float isEnabledForSizeSetting() {
    float floatValue;
    if (this.isEnabled()) {
      floatValue = this.sizeSetting.getFloat();
    } else {
      floatValue = 1.0F;
    }
    return floatValue;
  }
}
