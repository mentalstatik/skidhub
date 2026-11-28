package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import water.client.legacy.LegacyModule;
import water.client.legacy.module.WaterClientModuleModule;
import water.client.module.features.CosmeticsModule;
import water.client.module.features.WaterModule;

public class SettingViewFactory {
  private final LegacyModule legacyModule;
  private final List<SettingView<?>> settingViews = new ArrayList<>();
  private final BindSettingView bindSettingView;

  public SettingViewFactory(LegacyModule legacyModule2) {
    this.legacyModule = legacyModule2;
    Supplier supplier = () -> legacyModule2.getINSTANCE().getKey();
    LegacyModule legacyModule3 = legacyModule2;
    this.bindSettingView =
        new BindSettingView(
            "Keybind",
            supplier,
            key ->
                legacyModule3.resetTertiaryEnabled(key < 0 ? KeyBind.INSTANCE : new KeyBind(key)));
    GuiCategory.ensureInitialized();
    for (LegacySetting legacySetting : legacyModule2.getSettingGroup().unmodifiableList()) {
      SettingView settingView = null;
      if (legacySetting.getString().equals("GUI Key")) {
        settingView =
            new BindSettingView(
                "GUI Key",
                WaterModule::getCode,
                intValue -> {
                  GuiCategory.ensureInitialized();
                  WaterModule.setValue(
                      intValue < 0 ? 344 : intValue, "KeyCode:" + (intValue < 0 ? 344 : intValue));
                });
      } else if (legacySetting instanceof BooleanSetting booleanSetting) {
        settingView =
            new BooleanSettingView(
                legacySetting.getString(), booleanSetting::getValue, booleanSetting::setValue);
      } else if (legacySetting instanceof NumberSetting numberSetting) {
        settingView =
            new NumberSettingView(
                legacySetting.getString(),
                () -> (double) numberSetting.getValue(),
                doubleValue -> numberSetting.setValue(doubleValue.floatValue()),
                numberSetting.getRainGradient(),
                numberSetting.getAmount(),
                numberSetting.isEnabled());
      } else if (legacySetting instanceof LegacyModeSetting legacyModeSetting) {
        settingView =
            new ModeSettingView(
                legacySetting.getString(),
                legacyModeSetting::getSelected,
                legacyModeSetting::setSelected,
                legacyModeSetting.unmodifiableList());
      } else if (legacySetting instanceof ColorSetting colorSetting) {
        settingView =
            new ColorSettingView(
                legacySetting.getString(), colorSetting::getColor, colorSetting::setColor);
      } else if (legacySetting instanceof TextSetting textSetting) {
        settingView =
            new TextSettingView(
                legacySetting.getString(),
                textSetting::getText,
                textSetting::setText,
                textSetting.getPrimaryCount(),
                textSetting.getStringForString());
      } else if (legacySetting instanceof BindSetting bindSetting) {
        settingView =
            new BindSettingView(
                legacySetting.getString(), bindSetting::getKey, bindSetting::setKey);
      } else if (legacySetting instanceof ActionSetting actionSetting) {
        settingView =
            new ActionSettingView(
                legacySetting.getString(),
                actionSetting::getLabel,
                actionSetting::applyActionSetting);
      } else if (legacySetting instanceof MultiSelectSetting multiSelectSetting) {
        for (String FUTURE : multiSelectSetting.primaryUnmodifiableList()) {
          String text2 = legacySetting.getString() + " / " + FUTURE;
          Supplier supplier2 = () -> multiSelectSetting.isSelected(FUTURE);
          BooleanSettingView booleanSettingView =
              new BooleanSettingView(
                  text2,
                  supplier2,
                  flag -> {
                    GuiCategory.ensureInitialized();
                    if (multiSelectSetting.isSelected(FUTURE) != flag) {
                      multiSelectSetting.toggle(FUTURE);
                    }
                  });
          booleanSettingView.booleanSupplier = legacySetting::isVisible;
          this.settingViews.add(booleanSettingView);
        }
      }
      if (settingView != null) {
        settingView.booleanSupplier = legacySetting::isVisible;
        this.settingViews.add(settingView);
      }
    }
  }

  public String text() {
    return EnglishGuiLabels.text(this.legacyModule.getString());
  }

  public boolean isEnabled() {
    return this.legacyModule.isEnabled();
  }

  public void isEnabledForLegacyModule() {
    this.legacyModule.isEnabledAndINSTANCE();
    ConfigManager.createDirectories();
  }

  public List<SettingView<?>> getSettingViews() {
    return this.settingViews;
  }

  public BindSettingView getBindSettingView() {
    return this.bindSettingView;
  }

  public boolean canVal$active() {
    GuiCategory.ensureInitialized();
    return this.legacyModule instanceof WaterClientModuleModule waterClientModuleModule
        && waterClientModuleModule.getVal$active() instanceof CosmeticsModule;
  }

  public GuiCategory getLegacyCategory() {
    GuiCategory guiCategory;
    switch (this.legacyModule.getLegacyCategory()) {
      case COMBAT:
        guiCategory = GuiCategory.COMBAT;
        break;
      case VISUALS:
        guiCategory = GuiCategory.RENDER;
        break;
      case DONUT:
        guiCategory = GuiCategory.BASEFINDING;
        break;
      case UTILS:
      case EVENTS:
        guiCategory = GuiCategory.MISC;
        break;
      default:
        guiCategory = GuiCategory.CLIENT;
    }
    return guiCategory;
  }
}
