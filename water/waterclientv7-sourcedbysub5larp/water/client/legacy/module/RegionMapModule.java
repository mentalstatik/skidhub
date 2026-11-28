package water.client.legacy.module;

import java.awt.Color;
import java.util.Objects;
import water.client.internal.AlternateBooleanSetting;
import water.client.internal.AlternateColorSetting;
import water.client.internal.AlternateModeSetting;
import water.client.internal.AlternateNumberSetting;
import water.client.internal.AlternateSetting;
import water.client.internal.BooleanSetting;
import water.client.internal.ColorSetting;
import water.client.internal.ConfigManager;
import water.client.internal.KeyBind;
import water.client.internal.LegacySetting;
import water.client.internal.ModeValue;
import water.client.internal.NumberSetting;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;

public final class RegionMapModule extends LegacyModule {
  private final water.client.internal.alternate.RegionMapModule regionMapModule;

  public RegionMapModule(water.client.internal.alternate.RegionMapModule regionMapModule2) {
    super("Region Map", "Shows the original Water region map.", LegacyCategory.VISUALS);
    this.regionMapModule = Objects.requireNonNull(regionMapModule2);
    this.updateEnabled(regionMapModule2.enabled);
    if (regionMapModule2.keyIndex > 0) {
      this.resetTertiaryEnabled(KeyBind.computeKeyBind(regionMapModule2.keyIndex));
    }
    regionMapModule2.keyIndex = -1;
    regionMapModule2.bindSetting.settings = -1;
    for (AlternateSetting alternateSetting : regionMapModule2.getAlternateSettings()) {
      if (alternateSetting != regionMapModule2.bindSetting
          && alternateSetting != regionMapModule2.favoriteSetting) {
        if (alternateSetting instanceof AlternateBooleanSetting alternateBooleanSetting) {
          BooleanSetting booleanSetting =
              new BooleanSetting(
                  alternateBooleanSetting.name, "", alternateBooleanSetting.isEnabled());
          Runnable runnable = () -> alternateBooleanSetting.setEnabled(booleanSetting.getValue());
          this.connect(booleanSetting, runnable);
        } else if (alternateSetting instanceof AlternateNumberSetting alternateNumberSetting) {
          NumberSetting numberSetting =
              new NumberSetting(alternateNumberSetting.name, "")
                  .computeAmount(alternateNumberSetting.rainGradient, alternateNumberSetting.amount)
                  .computeAmount(alternateNumberSetting.primaryAmount)
                  .setValue(alternateNumberSetting.getSettings());
          Runnable runnable2 = () -> alternateNumberSetting.settings = numberSetting.getFloat();
          this.connect(numberSetting, runnable2);
        } else if (alternateSetting instanceof AlternateModeSetting alternateModeSetting) {
          ModeValue modeValue =
              new ModeValue(
                  alternateModeSetting.name,
                  "",
                  alternateModeSetting.getSettings(),
                  alternateModeSetting.strings.toArray(new String[0]));
          Runnable runnable3 =
              () -> {
                alternateModeSetting.settings = modeValue.getSelected();
                alternateModeSetting.commandSuggestionScroll =
                    alternateModeSetting.strings.indexOf(alternateModeSetting.settings);
              };
          this.connect(modeValue, runnable3);
        } else if (alternateSetting instanceof AlternateColorSetting alternateColorSetting) {
          ColorSetting colorSetting =
              new ColorSetting(alternateColorSetting.name, "", alternateColorSetting.getHSBColor());
          Runnable runnable4 =
              () -> alternateColorSetting.getRed(new Color(colorSetting.getColor(), true));
          this.connect(colorSetting, runnable4);
        }
      }
    }
  }

  private void connect(LegacySetting legacySetting, Runnable runnable) {
    this.getRunnable(legacySetting);
    legacySetting.setRunnable(
        () -> {
          runnable.run();
          ConfigManager.createDirectories();
        });
  }

  @Override
  public boolean isEnabled() {
    return this.regionMapModule.enabled;
  }

  @Override
  protected void onEnable() {
    if (!this.regionMapModule.enabled) {
      this.regionMapModule.toggle();
    }
  }

  @Override
  protected void onDisable() {
    if (this.regionMapModule.enabled) {
      this.regionMapModule.toggle();
    }
  }
}
