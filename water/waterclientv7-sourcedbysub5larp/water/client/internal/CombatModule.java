package water.client.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.MinecraftClient;

public abstract class CombatModule {
  protected final MinecraftClient instance = MinecraftClient.getInstance();
  private final String string;
  private final CombatModuleCategory COMBAT;
  private boolean enabled;
  private final List<CombatSettingValue> combatSettingValues = new ArrayList<>();

  public CombatModule(CharSequence text, CombatModuleCategory COMBAT2) {
    this.string = text.toString();
    this.COMBAT = COMBAT2;
  }

  public String getString() {
    return this.string;
  }

  public CombatModuleCategory getCOMBAT() {
    return this.COMBAT;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public List<CombatSettingValue> getCombatSettingValues() {
    return this.combatSettingValues;
  }

  public void addAll(CombatSettingValue... combatSettingValueArray) {
    this.combatSettingValues.addAll(Arrays.asList(combatSettingValueArray));
  }

  public void applyCombatModule(CombatSettingValue combatSettingValue) {
    this.combatSettingValues.add(combatSettingValue);
  }

  public void onEnable() {}

  public void onDisable() {}

  public void onEnable(boolean enabled2) {
    if (this.enabled != enabled2) {
      this.enabled = enabled2;
      if (enabled2) {
        this.onEnable();
      } else {
        this.onDisable();
      }
    }
  }
}
