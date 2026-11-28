package water.client.internal;

import java.util.List;
import water.client.legacy.LegacyModuleManager;
import water.client.legacy.module.ClickGuiModule;
import water.client.module.FeatureModule;

public class GuiLayoutState {
  private final List<SettingViewFactory> settingViewFactorys;

  public GuiLayoutState() {
    GuiCategory.ensureInitialized();
    super();
    this.settingViewFactorys =
        LegacyModuleManager.getINSTANCE().unmodifiableList().stream()
            .filter(
                legacyModule -> {
                  GuiCategory.ensureInitialized();
                  return !(legacyModule instanceof ClickGuiModule);
                })
            .map(SettingViewFactory::new)
            .toList();
    FeatureModule.ensureInitialized();
  }

  public List<SettingViewFactory> getSettingViewFactorys() {
    return this.settingViewFactorys;
  }

  public List<SettingViewFactory> inCategory(GuiCategory guiCategory) {
    var stream = this.settingViewFactorys.stream();
    GuiCategory guiCategory2 = guiCategory;
    return stream
        .filter(settingViewFactory -> settingViewFactory.getLegacyCategory() == guiCategory2)
        .toList();
  }
}
