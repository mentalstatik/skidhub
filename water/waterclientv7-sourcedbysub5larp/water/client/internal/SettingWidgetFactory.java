package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import water.client.legacy.LegacyModule;
import water.client.module.FeatureModule;

public final class SettingWidgetFactory {
  private SettingWidgetFactory() {}

  public static SettingWidget computeSettingWidget(LegacySetting legacySetting) {
    if (legacySetting instanceof BooleanSetting booleanSetting) {
      return new BooleanSettingWidget(booleanSetting);
    } else if (legacySetting instanceof NumberSetting numberSetting) {
      return new NumberSettingWidget(numberSetting);
    } else if (legacySetting instanceof ColorSetting colorSetting) {
      return new ColorSettingWidget(colorSetting);
    } else if (legacySetting instanceof LegacyModeSetting legacyModeSetting) {
      return new ModeSettingWidget(legacyModeSetting);
    } else if (legacySetting instanceof MultiSelectSetting multiSelectSetting) {
      return new MultiSelectSettingWidget(multiSelectSetting);
    } else if (legacySetting instanceof BindSetting bindSetting) {
      return new BindSettingWidget(bindSetting);
    } else if (legacySetting instanceof SeparatorSetting separatorSetting) {
      return new SeparatorSettingWidget(separatorSetting);
    } else if (legacySetting instanceof TextSetting textSetting) {
      return new TextSettingWidget(textSetting);
    } else {
      return legacySetting instanceof ActionSetting actionSetting
          ? new ActionSettingWidget(actionSetting)
          : null;
    }
  }

  public static List<SettingWidget> computeSettingWidget(final LegacyModule val$module) {
    TextSettingWidget.resetINSTANCE();
    ArrayList arrayList = new ArrayList();
    arrayList.add(
        new BindSettingWidget(
            new BindSetting("Bind", "Key used to toggle this module.", val$module.getINSTANCE()) {
              @Override
              public BindSetting setKey(int key) {
                super.setKey(key);
                val$module.resetTertiaryEnabled(new KeyBind(key));
                return this;
              }

              @Override
              public int getKey() {
                return val$module.getINSTANCE().getKey();
              }
            }));
    for (LegacySetting legacySetting : val$module.getSettingGroup().unmodifiableList()) {
      SettingWidget settingWidget = computeSettingWidget(legacySetting);
      if (settingWidget != null) {
        arrayList.add(settingWidget);
      }
    }
    FeatureModule.ensureInitialized();
    return arrayList;
  }
}
