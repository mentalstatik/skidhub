package water.client.module.features;

import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.biome.Biome.Precipitation;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class NoRenderModule extends FeatureModule {
  public static NoRenderModule INSTANCE;
  private final SettingValue<Boolean> rainSetting = new SettingValue<>("Rain", true);
  private final SettingValue<Boolean> snowSetting = new SettingValue<>("Snow", true);
  private final SettingValue<Boolean> thunderSetting = new SettingValue<>("Thunder", true);

  public NoRenderModule() {
    super("NoRender", FeatureCategory.RENDER);
    INSTANCE = this;
    this.addSetting(this.rainSetting);
    this.addSetting(this.snowSetting);
    this.addSetting(this.thunderSetting);
  }

  public static boolean isEnabledForINSTANCE() {
    return INSTANCE != null && INSTANCE.isEnabled() && instance != null && instance.world != null;
  }

  public static boolean isEnabledForRainSetting() {
    return isEnabledForINSTANCE() && INSTANCE.rainSetting.getValue();
  }

  public static boolean isEnabledForSnowSetting() {
    return isEnabledForINSTANCE() && INSTANCE.snowSetting.getValue();
  }

  public static boolean isEnabledForThunderSetting() {
    return isEnabledForINSTANCE() && INSTANCE.thunderSetting.getValue();
  }

  public static boolean isEnabledAndEnabledForRainSetting() {
    return isEnabledForRainSetting() && isEnabledForSnowSetting();
  }

  public static boolean isEnabledForNoRenderModule() {
    return isEnabledAndEnabledForRainSetting();
  }

  public static Precipitation isEnabled(Precipitation precipitation) {
    if (!isEnabledForINSTANCE() || precipitation == null) {
      return precipitation;
    } else if (precipitation == Precipitation.RAIN && isEnabledForRainSetting()) {
      return Precipitation.NONE;
    } else {
      return precipitation == Precipitation.SNOW && isEnabledForSnowSetting()
          ? Precipitation.NONE
          : precipitation;
    }
  }

  public static boolean isEnabled(SoundEvent soundEvent) {
    if (isEnabledForINSTANCE() && soundEvent != null) {
      return !isEnabledForRainSetting()
              || soundEvent != SoundEvents.WEATHER_RAIN
                  && soundEvent != SoundEvents.WEATHER_RAIN_ABOVE
          ? isEnabledForThunderSetting()
              && (soundEvent == SoundEvents.ENTITY_LIGHTNING_BOLT_THUNDER
                  || soundEvent == SoundEvents.ENTITY_LIGHTNING_BOLT_IMPACT)
          : true;
    } else {
      return false;
    }
  }
}
