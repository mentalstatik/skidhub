package water.client.legacy.module;

import java.awt.Color;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.world.ClientWorld.Properties;
import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket.Reason;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import net.minecraft.world.biome.Biome.Precipitation;
import water.client.internal.ActionSetting;
import water.client.internal.BooleanSetting;
import water.client.internal.ColorSetting;
import water.client.internal.ConfigManager;
import water.client.internal.ModeValue;
import water.client.internal.NumberSetting;
import water.client.internal.NumberValue;
import water.client.internal.PacketEvent;
import water.client.internal.PlayerUpdateEvent;
import water.client.internal.SeparatorSetting;
import water.client.internal.Subscribe;
import water.client.internal.WorldFinishRenderer;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public final class AmbienceModule extends LegacyModule {
  private final BooleanSetting totemGlowSetting =
      this.getRunnable(
          new BooleanSetting("Totem Glow", "Enhance the original colors of held totems", false));
  private final NumberSetting totemGlowIntensitySetting;
  private final SeparatorSetting worldShadersSetting;
  private final ActionSetting applyWetCleanSetting;
  private final BooleanSetting wetWorldSetting;
  private final BooleanSetting glassSetting;
  private final NumberSetting glassIntensitySetting;
  private final NumberSetting wetStrengthSetting;
  private final NumberSetting puddleCoverageSetting;
  private final NumberSetting reflectionsSetting;
  private final BooleanSetting cleanLookSetting;
  private final NumberSetting claritySetting;
  private final NumberSetting softBloomSetting;
  private final BooleanSetting worldReflectionsSetting;
  private final BooleanSetting noBlockShadingSetting;
  private final NumberSetting vibranceSetting;
  private final NumberSetting warmthSetting;
  private final NumberSetting shadowLiftSetting;
  private final NumberSetting exposureSetting;
  private final ActionSetting applyCleanSetting;
  private boolean enabled;
  private final SeparatorSetting timeSetting;
  private final ModeValue modeSetting;
  private final NumberValue timeSettingNumberValue;
  private final SeparatorSetting weatherSetting;
  private final ModeValue weatherSettingModeValue;
  private final SeparatorSetting lightSetting;
  private final NumberValue saturationSetting;
  private final NumberValue brightnessSetting;
  private final SeparatorSetting skySetting;
  private final BooleanSetting customSkySetting;
  private final ModeValue skyTypeSetting;
  private final ModeValue skyColorSetting;
  private final BooleanSetting skySecondColorSetting;
  private final ColorSetting primarySkyColorSetting;
  private final ColorSetting skyColor2Setting;
  private final NumberSetting skyBrightnessLevelSetting;
  private final SeparatorSetting windSetting;
  private final BooleanSetting windSettingBooleanSetting;
  private final NumberSetting windGrassStrengthSetting;
  private final NumberSetting windLeavesStrengthSetting;
  private final NumberSetting windSpeedSetting;
  private final BooleanSetting windGustsSetting;
  private boolean primaryEnabled;
  private boolean raining;
  private float rainGradient;
  private float thunderGradient;
  private ClientWorld clientWorld;

  public int isEnabledForTotemGlowSetting() {
    if (this.isEnabled()) {
      if (this.totemGlowSetting.getValue()) {
        return Math.clamp(Math.round(this.totemGlowIntensitySetting.getFloat() / 10.0F), 0, 10);
      }
    }
    return 0;
  }

  public float getFloat() {
    if (this.wetWorldSetting.getValue()) {
      if (this.glassSetting.getValue()) {
        return this.glassIntensitySetting.getFloat() / 100.0F;
      }
    }
    return 0.0F;
  }

  public boolean isEnabledForNoBlockShadingSetting() {
    if (this.isEnabled()) {
      if (this.noBlockShadingSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public float getFloatForCleanLookSetting() {
    float floatValue;
    if (this.cleanLookSetting.getValue()) {
      floatValue = this.vibranceSetting.getFloat() / 100.0F;
    } else {
      floatValue = 0.0F;
    }
    return floatValue;
  }

  public float getFloatForWarmthSetting() {
    float floatValue;
    if (this.cleanLookSetting.getValue()) {
      floatValue = this.warmthSetting.getFloat() / 100.0F;
    } else {
      floatValue = 0.0F;
    }
    return floatValue;
  }

  public float getFloatForShadowLiftSetting() {
    float floatValue;
    if (this.cleanLookSetting.getValue()) {
      floatValue = this.shadowLiftSetting.getFloat() / 100.0F;
    } else {
      floatValue = 0.0F;
    }
    return floatValue;
  }

  public float getFloatForExposureSetting() {
    float floatValue;
    if (this.cleanLookSetting.getValue()) {
      floatValue = this.exposureSetting.getFloat() / 100.0F;
    } else {
      floatValue = 1.0F;
    }
    return floatValue;
  }

  @Subscribe
  private void updateBlockShading(PlayerUpdateEvent playerUpdateEvent) {
    boolean enabledForNoBlockShadingSetting = this.isEnabledForNoBlockShadingSetting();
    if (enabledForNoBlockShadingSetting != this.enabled) {
      this.enabled = enabledForNoBlockShadingSetting;
      if (this.instance.world != null) {
        this.instance.worldRenderer.reload();
      }
    }
  }

  private void setValue() {
    this.wetWorldSetting.setValue(true);
    this.cleanLookSetting.setValue(true);
    this.worldReflectionsSetting.setValue(false);
    this.wetStrengthSetting.setValue(40.0F);
    this.puddleCoverageSetting.setValue(30.0F);
    this.claritySetting.setValue(35.0F);
    this.softBloomSetting.setValue(12.0F);
    this.vibranceSetting.setValue(20.0F);
    this.warmthSetting.setValue(0.0F);
    this.shadowLiftSetting.setValue(8.0F);
    this.exposureSetting.setValue(100.0F);
    if (!this.isEnabled()) {
      this.getINSTANCE(true);
    }
    ConfigManager.createDirectories();
  }

  private void setValueForWetWorldSetting() {
    this.wetWorldSetting.setValue(true);
    this.cleanLookSetting.setValue(true);
    this.worldReflectionsSetting.setValue(true);
    this.wetStrengthSetting.setValue(85.0F);
    this.puddleCoverageSetting.setValue(65.0F);
    this.reflectionsSetting.setValue(80.0F);
    this.claritySetting.setValue(45.0F);
    this.softBloomSetting.setValue(25.0F);
    if (!this.isEnabled()) {
      this.getINSTANCE(true);
    }
    ConfigManager.createDirectories();
  }

  public boolean isEnabledForWetWorldSetting() {
    if (this.isEnabled()) {
      if (this.wetWorldSetting.getValue()) {
        return true;
      }
      if (this.cleanLookSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public float getFloatForWetWorldSetting() {
    float floatValue;
    if (this.wetWorldSetting.getValue()) {
      floatValue = this.wetStrengthSetting.getFloat() / 100.0F;
    } else {
      floatValue = 0.0F;
    }
    return floatValue;
  }

  public float getFloatForPuddleCoverageSetting() {
    return this.puddleCoverageSetting.getFloat() / 100.0F;
  }

  public float getFloatForWorldReflectionsSetting() {
    float floatValue;
    if (this.worldReflectionsSetting.getValue()) {
      floatValue = this.reflectionsSetting.getFloat() / 100.0F;
    } else {
      floatValue = 0.0F;
    }
    return floatValue;
  }

  public float getFloatForClaritySetting() {
    float floatValue;
    if (this.cleanLookSetting.getValue()) {
      floatValue = this.claritySetting.getFloat() / 100.0F;
    } else {
      floatValue = 0.0F;
    }
    return floatValue;
  }

  public float getFloatForSoftBloomSetting() {
    float floatValue;
    if (this.cleanLookSetting.getValue()) {
      floatValue = this.softBloomSetting.getFloat() / 100.0F;
    } else {
      floatValue = 0.0F;
    }
    return floatValue;
  }

  public AmbienceModule() {
    super("Ambience", "Изменяет время, погоду и атмосферу мира.", LegacyCategory.VISUALS);
    NumberSetting numberSetting =
        new NumberSetting("Totem Glow Intensity", "Strength of totem saturation and brightness")
            .computeAmount(0, 100)
            .computeAmount(10)
            .setValue(50.0F);
    this.totemGlowIntensitySetting =
        this.getRunnable(numberSetting.computeNumberSetting(this.totemGlowSetting::getValue));
    this.worldShadersSetting = this.getRunnable(new SeparatorSetting("World Shaders"));
    ActionSetting actionSetting =
        new ActionSetting("Wet + Clean Preset", "Enable wet surfaces and a balanced clean look")
            .computeActionSetting("Apply Wet + Clean");
    this.applyWetCleanSetting =
        this.getRunnable(actionSetting.onClick(this::setValueForWetWorldSetting));
    this.wetWorldSetting =
        this.getRunnable(
            new BooleanSetting(
                "Wet World", "Wet surfaces with puddles and screen-space reflections", false));
    BooleanSetting booleanSetting =
        new BooleanSetting("Glass", "Add a glass-like finish to wet world surfaces", false);
    this.glassSetting =
        this.getRunnable(booleanSetting.visibleWhen(this.wetWorldSetting::getValue));
    numberSetting =
        new NumberSetting("Glass Intensity", "Strength of surface sheen and subtle refraction")
            .computeAmount(0, 100)
            .computeAmount(1)
            .setValue(40.0F);
    this.glassIntensitySetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(
                () -> {
                  AmbienceModule ambienceModule = this;
                  if (ambienceModule.wetWorldSetting.getValue()) {
                    AmbienceModule ambienceModule2 = this;
                    if (ambienceModule2.glassSetting.getValue()) {
                      return true;
                    }
                  }
                  return false;
                }));
    numberSetting =
        new NumberSetting("Wet Strength", "Strength of the wet surface finish")
            .computeAmount(0, 100)
            .computeAmount(1)
            .setValue(65.0F);
    this.wetStrengthSetting =
        this.getRunnable(numberSetting.computeNumberSetting(this.wetWorldSetting::getValue));
    numberSetting =
        new NumberSetting("Puddle Coverage", "Amount of ground covered by puddles")
            .computeAmount(0, 100)
            .computeAmount(1)
            .setValue(45.0F);
    this.puddleCoverageSetting =
        this.getRunnable(numberSetting.computeNumberSetting(this.wetWorldSetting::getValue));
    numberSetting =
        new NumberSetting("Reflections", "Strength of reflected scene details")
            .computeAmount(0, 100)
            .computeAmount(1)
            .setValue(55.0F);
    this.reflectionsSetting =
        this.getRunnable(numberSetting.computeNumberSetting(this.wetWorldSetting::getValue));
    this.cleanLookSetting =
        this.getRunnable(
            new BooleanSetting(
                "Clean Look", "Balanced contrast, clarity and soft highlight bloom", false));
    numberSetting =
        new NumberSetting("Clarity", "Gentle sharpening and contrast")
            .computeAmount(0, 100)
            .computeAmount(1)
            .setValue(35.0F);
    this.claritySetting =
        this.getRunnable(numberSetting.computeNumberSetting(this.cleanLookSetting::getValue));
    numberSetting =
        new NumberSetting("Soft Bloom", "Soft glow around bright highlights")
            .computeAmount(0, 100)
            .computeAmount(1)
            .setValue(20.0F);
    this.softBloomSetting =
        this.getRunnable(numberSetting.computeNumberSetting(this.cleanLookSetting::getValue));
    this.worldReflectionsSetting =
        this.getRunnable(
            new BooleanSetting(
                "World Reflections",
                "Reflect only the world; exclude hands and held items",
                false));
    this.noBlockShadingSetting =
        this.getRunnable(
            new BooleanSetting(
                "No Block Shading", "Remove directional darkening from block faces", false));
    numberSetting =
        new NumberSetting("Vibrance", "Boost muted colors without oversaturating bright colors")
            .computeAmount(0, 100)
            .computeAmount(1)
            .setValue(20.0F);
    this.vibranceSetting =
        this.getRunnable(numberSetting.computeNumberSetting(this.cleanLookSetting::getValue));
    numberSetting =
        new NumberSetting("Warmth", "Cool or warm world color balance")
            .computeAmount(-50, 50)
            .computeAmount(1)
            .setValue(0.0F);
    this.warmthSetting =
        this.getRunnable(numberSetting.computeNumberSetting(this.cleanLookSetting::getValue));
    numberSetting =
        new NumberSetting("Shadow Lift", "Gently reveal detail in dark surfaces")
            .computeAmount(0, 30)
            .computeAmount(1)
            .setValue(8.0F);
    this.shadowLiftSetting =
        this.getRunnable(numberSetting.computeNumberSetting(this.cleanLookSetting::getValue));
    numberSetting =
        new NumberSetting("Exposure", "World brightness without changing held items")
            .computeAmount(80, 120)
            .computeAmount(1)
            .setValue(100.0F);
    this.exposureSetting =
        this.getRunnable(numberSetting.computeNumberSetting(this.cleanLookSetting::getValue));
    ActionSetting actionSetting2 =
        new ActionSetting("Clean Preset", "Balanced world-only colors with no reflections")
            .computeActionSetting("Apply Clean");
    this.applyCleanSetting = this.getRunnable(actionSetting2.onClick(this::setValue));
    this.timeSetting = this.getRunnable(new SeparatorSetting("Время"));
    this.modeSetting =
        this.getRunnable(
            new ModeValue(
                "Режим",
                "Режим времени в мире.",
                "День",
                "День",
                "Полдень",
                "Ночь",
                "Полночь",
                "Свой"));
    numberSetting = new NumberValue("Время", "Своё время суток.", 1000.0, 0.0, 24000.0, 100.0);
    this.timeSettingNumberValue =
        this.getRunnable(
            ((water.client.internal.NumberValue) numberSetting)
                .computeNumberValue(
                    () -> {
                      return this.modeSetting.is("Свой");
                    }));
    this.weatherSetting = this.getRunnable(new SeparatorSetting("Погода"));
    this.weatherSettingModeValue =
        this.getRunnable(
            new ModeValue(
                "Погода", "Подмена погоды на клиенте.", "Ясно", "Ясно", "Дождь", "Гроза", "Снег"));
    this.lightSetting = this.getRunnable(new SeparatorSetting("Освещение"));
    this.saturationSetting =
        this.getRunnable(
            new NumberValue(
                "Насыщенность", "Смещение множителя насыщенности мира.", 0.5, -1.0, 1.0, 0.05));
    this.brightnessSetting =
        this.getRunnable(
            new NumberValue("Яркость", "Смещение яркости мира.", -0.1, -1.0, 1.0, 0.05));
    this.skySetting = this.getRunnable(new SeparatorSetting("Небо"));
    this.customSkySetting =
        this.getRunnable(
            new BooleanSetting("Своё небо", "Полная замена неба кастомным шейдером.", false));
    ModeValue modeValue =
        new ModeValue(
            "Тип неба",
            "Какое небо рисовать.",
            "Северное сияние",
            "Северное сияние",
            "Чёрная дыра",
            "Звездопад");
    this.skyTypeSetting =
        this.getRunnable(modeValue.computeModeValue(this.customSkySetting::getValue));
    ModeValue modeValue2 =
        new ModeValue("Цвет неба", "Откуда брать цвет неба.", "Тема", "Тема", "Свой", "Радуга");
    this.skyColorSetting =
        this.getRunnable(modeValue2.computeModeValue(this.customSkySetting::getValue));
    BooleanSetting booleanSetting2 =
        new BooleanSetting("Второй цвет неба", "Градиент из двух цветов.", false);
    this.skySecondColorSetting =
        this.getRunnable(
            booleanSetting2.withVisibility(
                () -> {
                  AmbienceModule ambienceModule3 = this;
                  if (ambienceModule3.customSkySetting.getValue()) {
                    AmbienceModule ambienceModule4 = this;
                    if (!ambienceModule4.skyColorSetting.is("Радуга")) {
                      return true;
                    }
                  }
                  return false;
                }));
    ColorSetting colorSetting =
        new ColorSetting("Цвет неба 1", "Основной цвет неба.", new Color(90, 255, 150, 255));
    this.primarySkyColorSetting =
        this.getRunnable(
            colorSetting.computeColorSetting(
                () -> {
                  AmbienceModule ambienceModule5 = this;
                  if (ambienceModule5.customSkySetting.getValue()) {
                    AmbienceModule ambienceModule6 = this;
                    if (ambienceModule6.skyColorSetting.is("Свой")) {
                      return true;
                    }
                  }
                  return false;
                }));
    ColorSetting colorSetting2 =
        new ColorSetting("Цвет неба 2", "Второй цвет неба.", new Color(120, 90, 255, 255));
    this.skyColor2Setting =
        this.getRunnable(
            colorSetting2.computeColorSetting(
                () -> {
                  AmbienceModule ambienceModule7 = this;
                  if (ambienceModule7.customSkySetting.getValue()) {
                    AmbienceModule ambienceModule8 = this;
                    if (ambienceModule8.skyColorSetting.is("Свой")) {
                      if (this.skySecondColorSetting.getValue()) {
                        return true;
                      }
                    }
                  }
                  return false;
                }));
    numberSetting =
        new NumberSetting("Яркость неба", "Насколько ярко светится кастомное небо.")
            .computeAmount(10, 200)
            .computeAmount(1)
            .setValue(100.0F);
    this.skyBrightnessLevelSetting =
        this.getRunnable(numberSetting.computeNumberSetting(this.customSkySetting::getValue));
    this.windSetting = this.getRunnable(new SeparatorSetting("Ветер"));
    this.windSettingBooleanSetting =
        this.getRunnable(
            new BooleanSetting(
                "Покачивание растений",
                "Плавно качает траву и листву ветром, как в шейдерах.",
                false));
    numberSetting =
        new NumberSetting("Сила травы", "Амплитуда покачивания травы и растений.")
            .computeAmount(0, 100)
            .computeAmount(1)
            .setValue(60.0F);
    this.windGrassStrengthSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(this.windSettingBooleanSetting::getValue));
    numberSetting =
        new NumberSetting("Сила листвы", "Амплитуда покачивания листвы и лиан.")
            .computeAmount(0, 100)
            .computeAmount(1)
            .setValue(45.0F);
    this.windLeavesStrengthSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(this.windSettingBooleanSetting::getValue));
    numberSetting =
        new NumberSetting("Скорость ветра", "Скорость покачивания растительности.")
            .computeAmount(0, 100)
            .computeAmount(1)
            .setValue(50.0F);
    this.windSpeedSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(this.windSettingBooleanSetting::getValue));
    BooleanSetting booleanSetting3 =
        new BooleanSetting(
            "Порывы ветра", "Волны порывов периодически усиливают покачивание.", true);
    this.windGustsSetting =
        this.getRunnable(booleanSetting3.withVisibility(this.windSettingBooleanSetting::getValue));
  }

  public static AmbienceModule isInstance() {
    return LegacyModuleManager.getINSTANCE().isInstance(AmbienceModule.class);
  }

  @Override
  protected void onDisable() {
    if (this.enabled && this.instance.world != null) {
      this.instance.worldRenderer.reload();
    }
    this.enabled = false;
    WorldFinishRenderer.resetEnabledForSimpleFramebuffer();
    if (this.instance.world instanceof ClientWorld clientWorld2) {
      Properties levelProperties = clientWorld2.getLevelProperties();
      this.setRaining(clientWorld2, levelProperties);
    } else {
      this.resetPrimaryEnabled();
    }
  }

  @Subscribe
  public void onPacket(PacketEvent packetEvent) {
    if (packetEvent.matchesState()) {
      if (packetEvent.getPacket() instanceof WorldTimeUpdateS2CPacket && this.isEnabled()) {
        packetEvent.resetEnabled();
      } else if (packetEvent.getPacket()
          instanceof GameStateChangeS2CPacket gameStateChangeS2CPacket) {
        Reason reason = gameStateChangeS2CPacket.getReason();
        if (matchesReason(reason)) {
          this.clamp(gameStateChangeS2CPacket);
          if (this.isEnabled()) {
            packetEvent.resetEnabled();
          }
        }
      }
    }
  }

  public Precipitation is() {
    if (!this.isEnabled()) {
      return null;
    }
    if (this.weatherSettingModeValue.is("Снег")) {
      return Precipitation.SNOW;
    }
    if (!this.weatherSettingModeValue.is("Дождь")) {
      if (!this.weatherSettingModeValue.is("Гроза")) {
        return Precipitation.NONE;
      }
    }
    return Precipitation.RAIN;
  }

  public long isForModeSetting() {
    if (this.modeSetting.is("День")) {
      return 1000L;
    }
    if (this.modeSetting.is("Полдень")) {
      return 6000L;
    }
    if (this.modeSetting.is("Ночь")) {
      return 13000L;
    }
    if (this.modeSetting.is("Полночь")) {
      return 18000L;
    }
    return (long) this.timeSettingNumberValue.getValue();
  }

  public void isRaining(ClientWorld clientWorld2, Properties clientWorldProperties) {
    if (clientWorldProperties == null) {
      this.resetPrimaryEnabled();
    } else {
      if (this.clientWorld != clientWorld2) {
        this.resetPrimaryEnabled();
      }
      if (!this.primaryEnabled) {
        this.raining = clientWorldProperties.isRaining();
        this.rainGradient = clientWorld2.getRainGradient(1.0F);
        this.thunderGradient = clientWorld2.getThunderGradient(1.0F);
        this.primaryEnabled = true;
        this.clientWorld = clientWorld2;
      }
      boolean forWeatherSettingModeValue = this.isForWeatherSettingModeValue();
      clientWorldProperties.setRaining(forWeatherSettingModeValue);
      clientWorld2.setRainGradient(forWeatherSettingModeValue ? 1.0F : 0.0F);
      clientWorld2.setThunderGradient(this.weatherSettingModeValue.is("Гроза") ? 1.0F : 0.0F);
    }
  }

  public float clamp() {
    return Math.clamp(1.0F + this.saturationSetting.getFloat(), 0.0F, 2.0F);
  }

  private void clamp(GameStateChangeS2CPacket gameStateChangeS2CPacket) {
    Reason reason = gameStateChangeS2CPacket.getReason();
    if (reason == GameStateChangeS2CPacket.RAIN_STARTED) {
      this.raining = true;
      this.rainGradient = Math.max(this.rainGradient, 1.0F);
    } else if (reason == GameStateChangeS2CPacket.RAIN_STOPPED) {
      this.raining = false;
      this.rainGradient = 0.0F;
      this.thunderGradient = 0.0F;
    } else if (reason == GameStateChangeS2CPacket.RAIN_GRADIENT_CHANGED) {
      this.rainGradient = Math.clamp(gameStateChangeS2CPacket.getValue(), 0.0F, 1.0F);
      this.raining = (this.rainGradient > 1.0E-4F);
    } else {
      if (reason == GameStateChangeS2CPacket.THUNDER_GRADIENT_CHANGED) {
        this.thunderGradient = Math.clamp(gameStateChangeS2CPacket.getValue(), 0.0F, 1.0F);
      }
    }
  }

  public float getBrightness() {
    return this.brightnessSetting.getFloat();
  }

  public boolean isEnabledForCustomSkySetting() {
    if (this.isEnabled()) {
      if (this.customSkySetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public int isForSkyColorSetting() {
    if (this.skyColorSetting.is("Радуга")) {
      return 2;
    }
    if (!this.skySecondColorSetting.getValue()) {
      return 0;
    }
    if (this.skyColorSetting.is("Тема")) {
      try {
        InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
        if (instanceForINSTANCE != null
            && !instanceForINSTANCE.isClientColorForSecondColorSetting()) {
          return 0;
        }
      } catch (Throwable failure) {
      }
    }
    return 1;
  }

  public float getFloatForSkyBrightnessLevelSetting() {
    return this.skyBrightnessLevelSetting.getFloat() / 100.0F;
  }

  public float getFloatForWindSpeedSetting() {
    return this.windSpeedSetting.getFloat() / 100.0F;
  }

  public boolean canFloat() {
    if (this.isEnabled()) {
      if (this.windSettingBooleanSetting.getValue()) {
        if (this.windGrassStrengthSetting.getFloat() > 0.0F) {
          return true;
        }
        if (this.windLeavesStrengthSetting.getFloat() > 0.0F) {
          return true;
        }
      }
    }
    return false;
  }

  public int getSkyColor2() {
    if (this.skyColorSetting.is("Свой")) {
      return this.skyColor2Setting.getCount();
    }
    try {
      InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
      if (instanceForINSTANCE != null) {
        return instanceForINSTANCE.isClientColorForSecondColorSetting()
            ? instanceForINSTANCE.computeCountAndComputeCountAndComputeCountAndComputeAmount()
            : instanceForINSTANCE.computeCountForInterfaceModule();
      }
    } catch (Throwable failure) {
    }
    return -8889601;
  }

  public float getFloatForWindGrassStrengthSetting() {
    return this.windGrassStrengthSetting.getFloat() / 100.0F;
  }

  public boolean isWindGusts() {
    return this.windGustsSetting.getValue();
  }

  public int isForSkyTypeSetting() {
    if (this.skyTypeSetting.is("Чёрная дыра")) {
      return 1;
    }
    return this.skyTypeSetting.is("Звездопад") ? 2 : 0;
  }

  private void setRaining(ClientWorld clientWorld2, Properties properties) {
    if (this.primaryEnabled) {
      properties.setRaining(this.raining);
      clientWorld2.setRainGradient(this.rainGradient);
      clientWorld2.setThunderGradient(this.thunderGradient);
      this.resetPrimaryEnabled();
    }
  }

  private boolean isForWeatherSettingModeValue() {
    if (!this.weatherSettingModeValue.is("Дождь")) {
      if (!this.weatherSettingModeValue.is("Гроза")) {
        if (!this.weatherSettingModeValue.is("Снег")) {
          return false;
        }
      }
    }
    return true;
  }

  private static boolean matchesReason(Reason reason) {
    return reason == GameStateChangeS2CPacket.RAIN_STARTED
        || reason == GameStateChangeS2CPacket.RAIN_STOPPED
        || reason == GameStateChangeS2CPacket.RAIN_GRADIENT_CHANGED
        || reason == GameStateChangeS2CPacket.THUNDER_GRADIENT_CHANGED;
  }

  public float getFloatForWindLeavesStrengthSetting() {
    return this.windLeavesStrengthSetting.getFloat() / 100.0F;
  }

  public int getPrimarySkyColor() {
    if (this.skyColorSetting.is("Свой")) {
      return this.primarySkyColorSetting.getCount();
    }
    try {
      InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
      if (instanceForINSTANCE != null) {
        return instanceForINSTANCE.computeCountForInterfaceModule();
      }
    } catch (Throwable failure) {
    }
    return -10813546;
  }

  private void resetPrimaryEnabled() {
    this.primaryEnabled = false;
    Object value = null;
    this.clientWorld = (ClientWorld) value;
  }
}
