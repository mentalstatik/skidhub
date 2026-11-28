package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import water.client.module.FeatureModule;

public class CombatNotificationModule extends CombatModule {
  private final List<CombatSetting> combatSettings;
  private static final String d = "Notifications";

  protected CombatNotificationModule(String text) {
    CombatModuleCategory DONUT = CombatModuleCategory.DONUT;
    super(text, DONUT);
    this.combatSettings = new ArrayList<>();
    FeatureModule.ensureInitialized();
  }

  protected final <S extends CombatSetting> S getApplyCombatModule(String text, S value) {
    value.setPrimaryString(text);
    this.combatSettings.add(value);
    super.applyCombatModule(value.krispy());
    return value;
  }

  protected final CombatBooleanSetting getCombatBooleanSetting() {
    return new CombatBooleanSetting(d, false);
  }

  public List<CombatSetting> getCombatSettings() {
    return this.combatSettings;
  }

  public boolean persistEnabled() {
    return true;
  }

  protected void applyCombatNotificationModule() {
    this.onEnable(false);
  }
}
