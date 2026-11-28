package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import water.client.module.FeatureModule;

public abstract class CombatSetting {
  private final String string;
  private String primaryString;
  private final List<Runnable> runnables = new ArrayList<>();
  private BooleanSupplier booleanSupplier;
  private Object object;

  protected CombatSetting(String string2) {
    this.string = string2;
    this.primaryString = string2;
    FeatureModule.ensureInitialized();
  }

  public final String getPrimaryString() {
    return this.primaryString;
  }

  public final void setPrimaryString(String primaryString2) {
    this.primaryString = primaryString2;
  }

  public final String getString() {
    return this.string;
  }

  public final CombatSetting computeCombatSetting(Runnable runnable) {
    this.runnables.add(runnable);
    return this;
  }

  public final CombatSetting getApplyCombatSettingRegistry(BooleanSupplier booleanSupplier2) {
    this.booleanSupplier = booleanSupplier2;
    CombatSettingRegistry.applyCombatSettingRegistry(this.krispy(), booleanSupplier2);
    return this;
  }

  public final boolean matchesState() {
    try {
      if (this.booleanSupplier != null) {
        if (!this.booleanSupplier.getAsBoolean()) {
          return false;
        }
      }
      return true;
    } catch (Throwable failure) {
      return true;
    }
  }

  public abstract CombatSettingValue krispy();

  protected abstract Object snapshot();

  public final void applyCombatSetting() {
    this.object = this.snapshot();
    this.applyCombatSettingForRunnables();
  }

  public final void applyCombatSettingAndSnapshot() {
    Object object2 = this.snapshot();
    if (this.object == null) {
      this.object = object2;
    } else {
      if (!Objects.equals(object2, this.object)) {
        this.object = object2;
        this.applyCombatSettingForRunnables();
      }
    }
  }

  private void applyCombatSettingForRunnables() {
    int index = 0;
    while (true) {
      if (index >= this.runnables.size()) {
        return;
      }
      try {
        this.runnables.get(index).run();
      } catch (Throwable failure) {
        System.err.println("Water: setting listener failed for " + this.string + ": " + failure);
      }
      index++;
    }
  }
}
