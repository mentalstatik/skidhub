package water.client.internal;

import java.util.ArrayList;
import java.util.Comparator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import water.client.internal.alternate.MenuModule;
import water.client.internal.alternate.RegionMapModule;

@Environment(EnvType.CLIENT)
public class AlternateModuleManager {
  public ArrayList<AlternateModule> alternateModules = new ArrayList<>();

  public AlternateModuleManager() {
    this.applyAlternateModuleManager();
    this.sortModules();
  }

  private void applyAlternateModuleManager() {
    this.alternateModules.add(new MenuModule());
    this.alternateModules.add(new water.client.internal.alternate.HudModule());
    this.alternateModules.add(new RegionMapModule());
  }

  private void sortModules() {
    this.alternateModules.sort(
        Comparator.<AlternateModule>comparingInt(
                alternateModule -> alternateModule.alternateModuleCategory.ordinal())
            .thenComparing(
                alternateModule2 -> alternateModule2.memberName, String.CASE_INSENSITIVE_ORDER));
  }

  public ArrayList<AlternateModule> getAlternateModules() {
    return this.alternateModules;
  }

  public <T extends AlternateModule> T get(Class<T> type) {
    return this.alternateModules.stream()
        .filter(alternateModule -> type.isAssignableFrom(alternateModule.getClass()))
        .map(type::cast)
        .findFirst()
        .orElse(null);
  }

  public AlternateModule computeGetClass(Class<?> type) {
    AlternateModule.ensureInitialized();
    for (AlternateModule alternateModule : this.alternateModules) {
      if (alternateModule.getClass() == type) {
        return alternateModule;
      }
    }
    return null;
  }

  public ArrayList<AlternateModule> isFavorite(AlternateModuleCategory alternateModuleCategory) {
    ArrayList arrayList = new ArrayList();
    AlternateModule.ensureInitialized();
    for (AlternateModule alternateModule : this.alternateModules) {
      if (alternateModuleCategory == AlternateModuleCategory.Favorite) {
        if (alternateModule.isFavorite()) {
          arrayList.add(alternateModule);
        }
      } else if (alternateModule.alternateModuleCategory == alternateModuleCategory) {
        arrayList.add(alternateModule);
      }
    }
    return arrayList;
  }

  public AlternateModule[] getBind(int intValue) {
    var stream = ClientBootstrap.INSTANCE.manager.alternateModules.stream();
    int intValue2 = intValue;
    return stream
        .filter(
            alternateModule -> {
              AlternateModule.ensureInitialized();
              return alternateModule.getSettings() == intValue2;
            })
        .toArray(AlternateModule[]::new);
  }
}
