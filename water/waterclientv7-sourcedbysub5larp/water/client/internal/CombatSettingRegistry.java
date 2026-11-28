package water.client.internal;

import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.BooleanSupplier;

public final class CombatSettingRegistry {
  private static final Map<CombatSettingValue, BooleanSupplier>
      BOOLEAN_SUPPLIERS_BY_COMBAT_SETTING_VALUE = new WeakHashMap<>();

  private CombatSettingRegistry() {}

  public static void applyCombatSettingRegistry(
      CombatSettingValue val$block, BooleanSupplier booleanSupplier) {
    CombatSettingValue.ensureInitialized();
    if (val$block != null) {
      BOOLEAN_SUPPLIERS_BY_COMBAT_SETTING_VALUE.put(val$block, booleanSupplier);
    }
  }

  public static boolean matchesCombatSettingValue(CombatSettingValue combatSettingValue) {
    CombatSettingValue.ensureInitialized();
    BooleanSupplier booleanSupplier =
        BOOLEAN_SUPPLIERS_BY_COMBAT_SETTING_VALUE.get(combatSettingValue);
    try {
      return booleanSupplier == null || booleanSupplier.getAsBoolean();
    } catch (Throwable failure) {
      return true;
    }
  }
}
