package water.client.legacy.module;

import java.awt.Color;
import water.client.internal.BooleanSetting;
import water.client.internal.ColorSetting;
import water.client.internal.FlameHandRenderer;
import water.client.internal.GlStateSnapshot;
import water.client.internal.GlassHandRenderer;
import water.client.internal.ModeValue;
import water.client.internal.NumberSetting;
import water.client.internal.PlayerUpdateEvent;
import water.client.internal.RenderThreadChecks;
import water.client.internal.SeparatorSetting;
import water.client.internal.Subscribe;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;
import water.client.module.FeatureModule;

public final class ShaderHandsModule extends LegacyModule {
  private static ShaderHandsModule INSTANCE;
  private final SeparatorSetting glassSetting = this.getRunnable(new SeparatorSetting("Стекло"));
  private final BooleanSetting glassSettingBooleanSetting =
      this.getRunnable(
          new BooleanSetting(
              "Стекло", "Стеклянные руки: отражение мира сквозь модель с искажением.", true));
  private final NumberSetting glassSaturationSetting;
  private final NumberSetting glassWhiteSetting;
  private final NumberSetting glassDistortSetting;
  private final NumberSetting glassTintSetting;
  private final SeparatorSetting glowSetting;
  private final ModeValue renderModeSetting;
  private final NumberSetting transparencySetting;
  private final BooleanSetting oldGlitchSetting;
  private final BooleanSetting glowSettingBooleanSetting;
  private final ModeValue modeSetting;
  private final NumberSetting glowRadiusSetting;
  private final NumberSetting glowStrengthSetting;
  private final BooleanSetting blendingSetting;
  private final NumberSetting outlineWidthSetting;
  private final ModeValue colorModeSetting;
  private final BooleanSetting secondColorSetting;
  private final ColorSetting colorSetting;
  private final ColorSetting color2Setting;
  private final SeparatorSetting flameSetting;
  private final BooleanSetting flameSettingBooleanSetting;
  private final BooleanSetting onlyItemsSetting;
  private final ModeValue colorModeSettingModeValue;
  private final ColorSetting primaryColorSetting;
  private final NumberSetting strengthSetting;
  private final NumberSetting flameRiseSpeedSetting;
  private final NumberSetting oscillationSetting;
  private final NumberSetting lengthSetting;
  private final NumberSetting brightnessSetting;

  public ShaderHandsModule() {
    super(
        "ShaderHands",
        "Шейдерные руки: стекло (чекбокс) + свечение — Старый (глоу/обводка) или Новый (пламя).",
        LegacyCategory.VISUALS);
    NumberSetting numberSetting =
        new NumberSetting("Сатурация стекла", "Насыщенность отражения мира в руках.")
            .computeAmount(0.0F, 3.0F)
            .computeAmount(0.05F)
            .setValue(1.45F);
    this.glassSaturationSetting =
        this.getRunnable(numberSetting.computeNumberSetting(this::isGlassSettingBoolean));
    numberSetting =
        new NumberSetting("Яркость стекла", "Подъём к белому: 0 = тёмное, 1 = белое.")
            .computeAmount(0.0F, 1.0F)
            .computeAmount(0.02F)
            .setValue(0.78F);
    this.glassWhiteSetting =
        this.getRunnable(numberSetting.computeNumberSetting(this::isGlassSettingBoolean));
    numberSetting =
        new NumberSetting("Искажение стекла", "Сила искажения отражения. 0 = ровное стекло.")
            .computeAmount(0.0F, 0.05F)
            .computeAmount(0.001F)
            .setValue(0.012F);
    this.glassDistortSetting =
        this.getRunnable(numberSetting.computeNumberSetting(this::isGlassSettingBoolean));
    numberSetting =
        new NumberSetting("Подкрас стекла", "Подкраска отражения цветом клиента.")
            .computeAmount(0.0F, 1.0F)
            .computeAmount(0.02F)
            .setValue(0.22F);
    this.glassTintSetting =
        this.getRunnable(numberSetting.computeNumberSetting(this::isGlassSettingBoolean));
    this.glowSetting = this.getRunnable(new SeparatorSetting("Свечение"));
    this.renderModeSetting =
        this.getRunnable(
            new ModeValue(
                "Режим свечения",
                "Старый — глоу/обводка вокруг рук, Новый — шейдерное пламя. Стекло совместимо с"
                    + " обоими.",
                "Старый",
                "Старый",
                "Новый"));
    numberSetting =
        new NumberSetting("Transparency", "Transparency of glass and Old Glitch hands.")
            .computeAmount(0.0F, 1.0F)
            .computeAmount(0.05F)
            .setValue(0.0F);
    this.transparencySetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(
                () -> {
                  ShaderHandsModule shaderHandsModule = this;
                  if (!shaderHandsModule.isGlassSettingBoolean()) {
                    if (!this.isRenderModeForOldGlitchSetting()) {
                      return false;
                    }
                  }
                  return true;
                }));
    BooleanSetting booleanSetting =
        new BooleanSetting(
            "Old Glitch",
            "Translucent grayscale hands with fine CRT scanlines and a thin white outline.",
            true);
    this.oldGlitchSetting =
        this.getRunnable(booleanSetting.visibleWhen(this::isRenderModeForRenderModeSetting));
    BooleanSetting booleanSetting2 =
        new BooleanSetting(
            "Свечение", "Рисовать свечение/обводку вокруг рук (стиль GlowEsp).", false);
    this.glowSettingBooleanSetting =
        this.getRunnable(booleanSetting2.visibleWhen(this::isRenderModeForRenderModeSetting));
    ModeValue modeValue =
        new ModeValue(
            "Режим",
            "Что рисовать: только глоу, только обводку или вместе.",
            "Свечение",
            "Свечение",
            "Обводка",
            "Свечение + обводка");
    this.modeSetting =
        this.getRunnable(
            (ModeValue)
                modeValue.computeLegacyModeSetting(
                    () -> {
                      ShaderHandsModule shaderHandsModule2 = this;
                      if (shaderHandsModule2.isRenderModeForRenderModeSetting()) {
                        ShaderHandsModule shaderHandsModule3 = this;
                        if (shaderHandsModule3.glowSettingBooleanSetting.getValue()) {
                          return true;
                        }
                      }
                      return false;
                    }));
    numberSetting =
        new NumberSetting("Радиус свечения", "Радиус свечения вокруг рук.")
            .computeAmount(1.0F, 12.0F)
            .computeAmount(1.0F)
            .setValue(6.0F);
    this.glowRadiusSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(
                () -> {
                  ShaderHandsModule shaderHandsModule4 = this;
                  if (shaderHandsModule4.isRenderModeForRenderModeSetting()) {
                    ShaderHandsModule shaderHandsModule5 = this;
                    if (shaderHandsModule5.glowSettingBooleanSetting.getValue()) {
                      return true;
                    }
                  }
                  return false;
                }));
    numberSetting =
        new NumberSetting("Сила свечения", "Яркость внешнего свечения.")
            .computeAmount(0.1F, 3.0F)
            .computeAmount(0.05F)
            .setValue(1.8F);
    this.glowStrengthSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(
                () -> {
                  ShaderHandsModule shaderHandsModule6 = this;
                  if (shaderHandsModule6.isRenderModeForRenderModeSetting()) {
                    ShaderHandsModule shaderHandsModule7 = this;
                    if (shaderHandsModule7.glowSettingBooleanSetting.getValue()) {
                      return true;
                    }
                  }
                  return false;
                }));
    BooleanSetting booleanSetting3 =
        new BooleanSetting(
            "Смешивание", "Аддитивно подмешивать свечение к сцене (как свет/bloom).", false);
    this.blendingSetting =
        this.getRunnable(
            booleanSetting3.visibleWhen(
                () -> {
                  ShaderHandsModule shaderHandsModule8 = this;
                  if (shaderHandsModule8.isRenderModeForRenderModeSetting()) {
                    ShaderHandsModule shaderHandsModule9 = this;
                    if (shaderHandsModule9.glowSettingBooleanSetting.getValue()) {
                      return true;
                    }
                  }
                  return false;
                }));
    numberSetting =
        new NumberSetting("Ширина контура", "Толщина обводки вокруг рук.")
            .computeAmount(0.1F, 0.5F)
            .computeAmount(0.05F)
            .setValue(0.3F);
    this.outlineWidthSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(
                () -> {
                  ShaderHandsModule shaderHandsModule10 = this;
                  if (shaderHandsModule10.isRenderModeForRenderModeSetting()) {
                    ShaderHandsModule shaderHandsModule11 = this;
                    if (shaderHandsModule11.glowSettingBooleanSetting.getValue()) {
                      ShaderHandsModule shaderHandsModule12 = this;
                      if (!shaderHandsModule12.modeSetting.is("Свечение")) {
                        return true;
                      }
                    }
                  }
                  return false;
                }));
    ModeValue modeValue2 =
        new ModeValue(
            "Режим цвета",
            "Цвет свечения/обводки рук: радуга, цвет клиента или свой.",
            "Клиент",
            "Радуга",
            "Клиент",
            "Свой");
    this.colorModeSetting =
        this.getRunnable(
            (ModeValue)
                modeValue2.computeLegacyModeSetting(
                    () -> {
                      ShaderHandsModule shaderHandsModule13 = this;
                      if (shaderHandsModule13.isRenderModeForRenderModeSetting()) {
                        ShaderHandsModule shaderHandsModule14 = this;
                        if (shaderHandsModule14.glowSettingBooleanSetting.getValue()) {
                          return true;
                        }
                      }
                      return false;
                    }));
    BooleanSetting booleanSetting4 =
        new BooleanSetting("Второй цвет", "Использовать второй свой цвет (градиент).", false);
    this.secondColorSetting =
        this.getRunnable(
            booleanSetting4.visibleWhen(
                () -> {
                  ShaderHandsModule shaderHandsModule15 = this;
                  if (shaderHandsModule15.isRenderModeForRenderModeSetting()) {
                    ShaderHandsModule shaderHandsModule16 = this;
                    if (shaderHandsModule16.glowSettingBooleanSetting.getValue()) {
                      ShaderHandsModule shaderHandsModule17 = this;
                      if (shaderHandsModule17.colorModeSetting.is("Свой")) {
                        return true;
                      }
                    }
                  }
                  return false;
                }));
    ColorSetting colorSetting2 =
        new ColorSetting("Цвет", "Основной цвет свечения рук.", new Color(91, 108, 249, 255));
    this.colorSetting =
        this.getRunnable(
            colorSetting2.computeColorSettingWithSupplier(
                () -> {
                  ShaderHandsModule shaderHandsModule18 = this;
                  if (shaderHandsModule18.isRenderModeForRenderModeSetting()) {
                    ShaderHandsModule shaderHandsModule19 = this;
                    if (shaderHandsModule19.glowSettingBooleanSetting.getValue()) {
                      ShaderHandsModule shaderHandsModule20 = this;
                      if (shaderHandsModule20.colorModeSetting.is("Свой")) {
                        return true;
                      }
                    }
                  }
                  return false;
                }));
    ColorSetting colorSetting3 =
        new ColorSetting("Цвет 2", "Второй цвет свечения рук.", new Color(255, 50, 150, 255));
    this.color2Setting =
        this.getRunnable(
            colorSetting3.computeColorSettingWithSupplier(
                () -> {
                  ShaderHandsModule shaderHandsModule21 = this;
                  if (shaderHandsModule21.isRenderModeForRenderModeSetting()) {
                    ShaderHandsModule shaderHandsModule22 = this;
                    if (shaderHandsModule22.glowSettingBooleanSetting.getValue()) {
                      ShaderHandsModule shaderHandsModule23 = this;
                      if (shaderHandsModule23.colorModeSetting.is("Свой")) {
                        if (this.secondColorSetting.getValue()) {
                          return true;
                        }
                      }
                    }
                  }
                  return false;
                }));
    SeparatorSetting separatorSetting = new SeparatorSetting("Пламя");
    this.flameSetting =
        this.getRunnable(separatorSetting.computeSeparatorSetting(this::isRenderMode));
    BooleanSetting booleanSetting5 =
        new BooleanSetting("Пламя", "Включает шейдерное пламя вокруг рук.", true);
    this.flameSettingBooleanSetting =
        this.getRunnable(booleanSetting5.visibleWhen(this::isRenderMode));
    BooleanSetting booleanSetting6 =
        new BooleanSetting(
            "Только с предметом", "Рисует пламя только когда предмет в руке.", false);
    this.onlyItemsSetting =
        this.getRunnable(
            booleanSetting6.visibleWhen(this::isRenderModeForFlameSettingBooleanSetting));
    ModeValue modeValue3 =
        new ModeValue(
            "Режим цвета",
            "Режим цвета пламени рук.",
            "Предмет",
            "Предмет",
            "Свой",
            "Клиент",
            "Радуга");
    this.colorModeSettingModeValue =
        this.getRunnable(
            (ModeValue)
                modeValue3.computeLegacyModeSetting(
                    this::isRenderModeForFlameSettingBooleanSetting));
    ColorSetting colorSetting4 =
        new ColorSetting("Цвет", "Свой цвет пламени рук.", new Color(255, 255, 255, 255));
    this.primaryColorSetting =
        this.getRunnable(
            colorSetting4.computeColorSettingWithSupplier(
                () -> {
                  if (this.isRenderModeForFlameSettingBooleanSetting()) {
                    ShaderHandsModule shaderHandsModule24 = this;
                    if (shaderHandsModule24.colorModeSettingModeValue.is("Свой")) {
                      return true;
                    }
                  }
                  return false;
                }));
    numberSetting =
        new NumberSetting("Сила", "Интенсивность пламени рук.")
            .computeAmount(0.0F, 2.0F)
            .computeAmount(0.05F)
            .setValue(0.85F);
    this.strengthSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(this::isRenderModeForFlameSettingBooleanSetting));
    numberSetting =
        new NumberSetting("Скорость подъема", "Скорость подъема пламени рук.")
            .computeAmount(0.0F, 2.0F)
            .computeAmount(0.05F)
            .setValue(0.0F);
    this.flameRiseSpeedSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(this::isRenderModeForFlameSettingBooleanSetting));
    numberSetting =
        new NumberSetting("Колебание", "Боковая турбулентность пламени рук.")
            .computeAmount(0.0F, 2.0F)
            .computeAmount(0.05F)
            .setValue(0.65F);
    this.oscillationSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(this::isRenderModeForFlameSettingBooleanSetting));
    numberSetting =
        new NumberSetting("Длина", "Длина следа пламени рук.")
            .computeAmount(0.1F, 2.5F)
            .computeAmount(0.05F)
            .setValue(0.95F);
    this.lengthSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(this::isRenderModeForFlameSettingBooleanSetting));
    numberSetting =
        new NumberSetting("Яркость", "Яркость пламени рук.")
            .computeAmount(0.0F, 2.0F)
            .computeAmount(0.05F)
            .setValue(0.9F);
    this.brightnessSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(this::isRenderModeForFlameSettingBooleanSetting));
    INSTANCE = this;
    FeatureModule.ensureInitialized();
  }

  public static ShaderHandsModule getINSTANCEForINSTANCE() {
    ShaderHandsModule instance =
        LegacyModuleManager.getINSTANCE().isInstance(ShaderHandsModule.class);
    return instance != null ? instance : INSTANCE;
  }

  public static boolean canINSTANCE() {
    ShaderHandsModule shaderHandsModule = getINSTANCEForINSTANCE();
    return shaderHandsModule != null && shaderHandsModule.isEnabled();
  }

  private boolean isRenderMode() {
    return this.renderModeSetting.is("Новый");
  }

  @Override
  protected void onDisable() {
    FlameHandRenderer.clearColorTexture(false);
    FlameHandRenderer.resetGpuTextureView();
    GlassHandRenderer.resetSecondaryEnabled();
  }

  @Subscribe
  private void onTick(PlayerUpdateEvent playerUpdateEvent) {
    if (playerUpdateEvent.matchesStateForPlayerUpdateEvent()) {
      this.getFloatForFlameSettingBooleanSetting();
    }
  }

  @Override
  protected void onEnable() {
    this.getFloatForFlameSettingBooleanSetting();
  }

  private static int computeCount(int intValue, int intValue2, int rGB) {
    int intValue3 = (int) ((System.currentTimeMillis() / 8L + intValue) % 360L);
    intValue3 = intValue3 >= 180 ? 360 - intValue3 : intValue3;
    return GlStateSnapshot.computeCount(intValue2, rGB, intValue3 / 180.0F);
  }

  private boolean isRenderModeForRenderModeSetting() {
    return this.renderModeSetting.is("Старый");
  }

  private boolean isGlassSettingBoolean() {
    return this.glassSettingBooleanSetting.getValue();
  }

  private boolean isRenderModeForOldGlitchSetting() {
    if (this.isRenderModeForRenderModeSetting()) {
      if (this.oldGlitchSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  private int[] getCount() {
    int[] intValues = new int[4];
    intValues[0] = this.computeCount(0);
    intValues[1] = this.computeCount(90);
    intValues[2] = this.computeCount(180);
    intValues[3] = this.computeCount(270);
    return intValues;
  }

  public static void getFloat() {
    ShaderHandsModule shaderHandsModule = getINSTANCEForINSTANCE();
    if (shaderHandsModule != null && shaderHandsModule.isEnabled()) {
      boolean flag;
      boolean flag2;
      boolean flag3;
      label40:
      {
        flag = shaderHandsModule.isRenderModeForOldGlitchSetting();
        flag2 = shaderHandsModule.isGlassSettingBoolean() || flag;
        if (shaderHandsModule.isRenderModeForRenderModeSetting()) {
          if (shaderHandsModule.glowSettingBooleanSetting.getValue() && !flag) {
            flag3 = true;
            break label40;
          }
        }
        flag3 = false;
      }
      boolean flag4 = flag3;
      if (flag2 || flag4) {
        int intValue =
            shaderHandsModule.modeSetting.is("Обводка")
                ? 1
                : (shaderHandsModule.modeSetting.is("Свечение + обводка") ? 2 : 0);
        flag3 = (getINSTANCEAndINSTANCEForINSTANCE() != 0);
        int[] intValues;
        if (flag) {
          intValues = new int[] {-1, -1, -1, -1};
        } else {
          intValues = shaderHandsModule.getCount();
        }
        float value = shaderHandsModule.glowRadiusSetting.getFloat();
        float value2 = shaderHandsModule.outlineWidthSetting.getFloat();
        float value3 = shaderHandsModule.glowStrengthSetting.getFloat();
        boolean value4 = shaderHandsModule.blendingSetting.getValue();
        float value5 = shaderHandsModule.glassSaturationSetting.getFloat();
        float value6 = shaderHandsModule.glassWhiteSetting.getFloat();
        float value7 = shaderHandsModule.glassDistortSetting.getFloat();
        float value8 = shaderHandsModule.glassTintSetting.getFloat();
        GlassHandRenderer.composite(
            (flag3 ? 1 : 0),
            intValues,
            flag2,
            flag4,
            intValue,
            value,
            value2,
            value3,
            value4,
            value5,
            value6,
            value7,
            value8,
            flag,
            shaderHandsModule.transparencySetting.getFloat());
      }
    }
  }

  private static int getINSTANCEAndINSTANCEForINSTANCE() {
    InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
    return instanceForINSTANCE != null
        ? instanceForINSTANCE.computeCountForInterfaceModule()
        : -10785543;
  }

  private void getFloatForFlameSettingBooleanSetting() {
    if (!this.isRenderMode()) {
      FlameHandRenderer.clearColorTexture(false);
    } else {
      FlameHandRenderer.clearColorTexture(this.flameSettingBooleanSetting.getValue());
      float value = this.strengthSetting.getFloat();
      float value2 = this.flameRiseSpeedSetting.getFloat();
      float value3 = this.oscillationSetting.getFloat();
      float value4 = this.lengthSetting.getFloat();
      float value5 = this.brightnessSetting.getFloat();
      int intValue = this.colorModeSettingModeValue.is("Предмет") ? 0 : 1;
      int intValue2 = this.is();
      boolean value6 = this.onlyItemsSetting.getValue();
      FlameHandRenderer.updateAmount(
          value,
          value2,
          value3,
          value4,
          value5,
          intValue,
          intValue2,
          value6,
          this.colorModeSettingModeValue.is("Клиент"));
    }
  }

  private int computeCount(int intValue) {
    if (this.colorModeSetting.is("Радуга")) {
      return computeCountWithCount(intValue);
    }
    int intValue2;
    int intValue3;
    if (this.colorModeSetting.is("Свой")) {
      intValue3 = GlStateSnapshot.computeCount(this.colorSetting.getCount(), 255);
      int intValue4;
      if (this.secondColorSetting.getValue()) {
        intValue4 = GlStateSnapshot.computeCount(this.color2Setting.getCount(), 255);
      } else {
        intValue4 = intValue3;
      }
      intValue2 = intValue4;
    } else {
      InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
      if (instanceForINSTANCE != null) {
        intValue3 = instanceForINSTANCE.computeCountForInterfaceModule();
        intValue2 =
            instanceForINSTANCE.isClientColorForSecondColorSetting()
                ? instanceForINSTANCE.computeCountAndComputeCountAndComputeCountAndComputeAmount()
                : intValue3;
      } else {
        intValue3 = -10785543;
        intValue2 = -10785543;
      }
    }
    if (intValue3 == intValue2) {
      return intValue3 | 0xFF000000;
    }
    return computeCount(intValue, intValue3, intValue2) | 0xFF000000;
  }

  private static int computeCountWithCount(int intValue) {
    int intValue2 = (int) ((System.currentTimeMillis() / 8L + intValue) % 360L);
    int intValue3 = RenderThreadChecks.HSBtoRGB(intValue2, 1.0F, 1.0F);
    return 0xFF000000 | intValue3 & 16777215;
  }

  private boolean isRenderModeForFlameSettingBooleanSetting() {
    if (this.isRenderMode()) {
      if (this.flameSettingBooleanSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static boolean isRenderModeForGlowSettingBooleanSetting() {
    ShaderHandsModule shaderHandsModule = getINSTANCEForINSTANCE();
    if (shaderHandsModule != null && shaderHandsModule.isEnabled()) {
      if (shaderHandsModule.isGlassSettingBoolean()) {
        return true;
      }
      if (shaderHandsModule.isRenderModeForOldGlitchSetting()) {
        return true;
      }
      if (shaderHandsModule.isRenderModeForRenderModeSetting()) {
        if (shaderHandsModule.glowSettingBooleanSetting.getValue()) {
          return true;
        }
      }
    }
    return false;
  }

  private int is() {
    if (this.colorModeSettingModeValue.is("Свой")) {
      return GlStateSnapshot.computeCount(this.primaryColorSetting.getCount(), 255);
    } else {
      if (this.colorModeSettingModeValue.is("Клиент")) {
        return getINSTANCEAndINSTANCEForINSTANCE();
      } else {
        if (this.colorModeSettingModeValue.is("Радуга")) {
          float floatValue = (float) (System.currentTimeMillis() % 4000L) / 4000.0F;
          return 0xFF000000 | Color.HSBtoRGB(floatValue, 0.72F, 1.0F) & 16777215;
        } else {
          return GlStateSnapshot.computeCount(this.primaryColorSetting.getCount(), 255);
        }
      }
    }
  }

  public static boolean canINSTANCEForFlameSettingBooleanSetting() {
    ShaderHandsModule shaderHandsModule = getINSTANCEForINSTANCE();
    if (shaderHandsModule != null && shaderHandsModule.isEnabled()) {
      if (shaderHandsModule.isRenderMode()) {
        if (shaderHandsModule.flameSettingBooleanSetting.getValue()) {
          return true;
        }
      }
    }
    return false;
  }
}
