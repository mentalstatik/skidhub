package water.client.legacy.module;

import java.awt.Color;
import water.client.internal.BooleanSetting;
import water.client.internal.ColorSetting;
import water.client.internal.ModeValue;
import water.client.internal.NumberValue;
import water.client.internal.SeparatorSetting;
import water.client.internal.ThemeColors;
import water.client.internal.ThemeSettings;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;

public final class InterfaceModule extends LegacyModule {
  private static InterfaceModule INSTANCE;
  private final int[] countArray = new int[9];
  private final SeparatorSetting rectLayoutSetting =
      this.getRunnable(new SeparatorSetting("Клиент-рект"));
  public final NumberValue rectCornerRadiusSetting =
      this.getRunnable(
          new NumberValue(
              "Скругление углов",
              "Радиус скругления углов общих прямоугольников интерфейса.",
              7.0,
              2.0,
              10.0,
              1.0));
  private final SeparatorSetting backgroundSetting = this.getRunnable(new SeparatorSetting("Фон"));
  public final NumberValue rectBackdropBlurSetting =
      this.getRunnable(
          new NumberValue(
              "Размытие фона",
              "Радиус размытия фона за прямоугольниками интерфейса.",
              18.0,
              0.0,
              64.0,
              1.0));
  public final NumberValue rectRefractionStrengthSetting =
      this.getRunnable(
          new NumberValue(
              "Преломление",
              "Насколько сильно стекло искажает размытый фон.",
              0.3,
              0.0,
              0.8,
              0.01));
  private final SeparatorSetting colorsSetting = this.getRunnable(new SeparatorSetting("Цвета"));
  public final ModeValue gradientSetting =
      this.getRunnable(
          new ModeValue(
              "Градиент",
              "Способ отрисовки градиента в клиент-ректах. «Горизонтальный» — бегущий перелив по"
                  + " горизонтали; «Жидкие пятна» — дрейфующие цветовые капли; «По квадрату» —"
                  + " цвета по 4 углам.",
              "Жидкие пятна",
              "Горизонтальный",
              "Жидкие пятна",
              "По квадрату"));
  public final ModeValue clientColorSetting =
      this.getRunnable(
          new ModeValue(
              "Цвет клиента",
              "Источник акцентного цвета клиента. «Themes» следует активной теме GUI; «Custom»"
                  + " использует цвета ниже; «Rainbow» прокручивает яркий анимированный спектр.",
              "Темы",
              "Темы",
              "Свой",
              "Радуга"));
  public final NumberValue rainbowSpeedSetting =
      this.getRunnable(
          new NumberValue(
                  "Скорость радуги", "Как быстро радуга прокручивает оттенки.", 1.0, 0.1, 4.0, 0.1)
              .computeNumberValue(this::isClientColorForClientColorSetting));
  public final NumberValue rainbowSpreadSetting =
      this.getRunnable(
          new NumberValue(
                  "Разброс радуги",
                  "Расстояние между оттенками на концах градиента — больше значение охватывает"
                      + " больше спектра.",
                  0.18,
                  0.02,
                  0.5,
                  0.01)
              .computeNumberValue(this::isClientColorForClientColorSetting));
  public final NumberValue rainbowSaturationSetting =
      this.getRunnable(
          new NumberValue("Насыщенность радуги", "Насыщенность цвета радуги.", 0.85, 0.3, 1.0, 0.01)
              .computeNumberValue(this::isClientColorForClientColorSetting));
  public final ColorSetting colorSetting =
      this.getRunnable(
          new ColorSetting(
                  "Цвет", "Основной оттенок стекла и цвет края.", new Color(-857872385, true))
              .computeColorSetting(this::isClientColorAndIs));
  public final BooleanSetting secondColorSetting =
      this.getRunnable(
          new BooleanSetting("Второй цвет", "Включает второй цвет для углового градиента.", false)
              .withVisibility(this::isClientColorAndIs));
  public final ColorSetting color2Setting;
  public final BooleanSetting rectColorMovementSetting;
  private final SeparatorSetting rectRefractionSetting;
  public final NumberValue rectEdgeStrengthSetting;
  public final NumberValue rectEdgeSharpnessSetting;
  private final SeparatorSetting glowSetting;
  public final BooleanSetting glowSettingBooleanSetting;
  public final NumberValue glowBrightnessSetting;
  public final NumberValue glowRadiusSetting;
  private final SeparatorSetting miscSetting;
  public final BooleanSetting hudIconsSetting;
  public final ModeValue dragStyleSetting;
  public final BooleanSetting dragJitterSetting;
  public final BooleanSetting dragWavesSetting;
  public final BooleanSetting dragTiltSetting;

  public InterfaceModule() {
    super(
        "Interface",
        "Общий стиль (стекло, свечение, цвета) для всех элементов интерфейса.",
        LegacyCategory.DISPLAY);
    ColorSetting colorSetting2 =
        new ColorSetting("Цвет 2", "Второй цвет градиента стекла.", new Color(-855690602, true));
    this.color2Setting =
        this.getRunnable(
            colorSetting2.computeColorSetting(
                () -> this.isClientColorAndIs() && this.secondColorSetting.getValue()));
    this.rectColorMovementSetting =
        this.getRunnable(
            new BooleanSetting(
                    "Движение цвета",
                    "Анимирует двухцветный градиент вокруг углов прямоугольника.",
                    false)
                .withVisibility(this::isClientColorForSecondColorSetting));
    this.rectRefractionSetting = this.getRunnable(new SeparatorSetting("Край стекла"));
    this.rectEdgeStrengthSetting =
        this.getRunnable(
            new NumberValue(
                "Сила края",
                "Насколько сильно цвет края подмешивается в стекло.",
                0.18,
                0.0,
                1.0,
                0.01));
    NumberValue numberValue =
        new NumberValue(
            "Резкость края", "Чем выше значение, тем тоньше и резче блик.", 55.0, 2.0, 100.0, 1.0);
    this.rectEdgeSharpnessSetting =
        this.getRunnable(
            numberValue.computeNumberValue(() -> this.rectEdgeStrengthSetting.getFloat() > 0.0F));
    this.glowSetting = this.getRunnable(new SeparatorSetting("Свечение"));
    this.glowSettingBooleanSetting =
        this.getRunnable(
            new BooleanSetting(
                "Свечение", "Рисует мягкое свечение вокруг прямоугольников интерфейса.", false));
    this.glowBrightnessSetting =
        this.getRunnable(
            new NumberValue("Яркость свечения", "Яркость свечения.", 0.6, 0.0, 2.0, 0.05)
                .computeNumberValue(this.glowSettingBooleanSetting::getValue));
    this.glowRadiusSetting =
        this.getRunnable(
            new NumberValue(
                    "Радиус свечения",
                    "Насколько далеко расходится свечение.",
                    15.0,
                    15.0,
                    70.0,
                    1.0)
                .computeNumberValue(this.glowSettingBooleanSetting::getValue));
    this.miscSetting = this.getRunnable(new SeparatorSetting("Прочее"));
    this.hudIconsSetting =
        this.getRunnable(
            new BooleanSetting(
                "Иконки",
                "Показывает иконку справа в заголовке HUD-элементов, а название сдвигает влево.",
                false));
    this.dragStyleSetting =
        this.getRunnable(
            new ModeValue(
                "Перетаскивание",
                "Обычное сразу двигает элемент, проекция сначала показывает новое место.",
                "Проекция",
                "Обычный",
                "Проекция"));
    BooleanSetting booleanSetting =
        new BooleanSetting(
            "Тряска при перетаскивании",
            "Лёгкое дрожание элемента, пока его перетаскивают. Выключите для статичного"
                + " перетаскивания.",
            true);
    this.dragJitterSetting =
        this.getRunnable(booleanSetting.withVisibility(() -> this.dragStyleSetting.is("Проекция")));
    BooleanSetting booleanSetting2 =
        new BooleanSetting(
            "Волны при перетаскивании",
            "Показывает шейдерные волны позади зажатого элемента.",
            true);
    this.dragWavesSetting =
        this.getRunnable(
            booleanSetting2.withVisibility(() -> this.dragStyleSetting.is("Проекция")));
    BooleanSetting booleanSetting3 =
        new BooleanSetting(
            "Наклон при перетаскивании",
            "Плавно наклоняет элемент в сторону движения при перетаскивании.",
            true);
    this.dragTiltSetting =
        this.getRunnable(booleanSetting3.withVisibility(() -> this.dragStyleSetting.is("Обычный")));
    INSTANCE = this;
  }

  public static InterfaceModule getINSTANCEForINSTANCE() {
    return INSTANCE;
  }

  private static int computeCount(int intValue, float floatValue) {
    float floatValue2 = Math.max(0.0F, Math.min(1.0F, floatValue));
    int intValue2 = Math.round(255.0F + ((intValue >> 16 & 0xFF) - 255) * floatValue2);
    int intValue3 = Math.round(255.0F + ((intValue >> 8 & 0xFF) - 255) * floatValue2);
    int intValue4 = Math.round(255.0F + ((intValue & 0xFF) - 255) * floatValue2);
    return intValue2 << 16 | intValue3 << 8 | intValue4;
  }

  public int computeCountForInterfaceModule() {
    return 0xFF000000 | this.computeCount() & 16777215;
  }

  public boolean isClientColorForSecondColorSetting() {
    return this.isClientColor()
        || this.isClientColorForClientColorSetting()
        || this.secondColorSetting.getValue();
  }

  public int computeCountAndComputeCountAndComputeCountAndComputeAmount() {
    return 0xFF000000 | this.computeCountAndComputeCountAndComputeAmount() & 16777215;
  }

  private int[] getFloat() {
    float value = this.rainbowSaturationSetting.getFloat();
    float floatValue = Math.min(1.0F, this.rainbowSpreadSetting.getFloat() * 4.0F);
    float primaryAmount = ThemeSettings.getPrimaryAmount();
    int length = this.countArray.length;
    for (int index = 0; index < length; index++) {
      float floatValue2 = primaryAmount + (float) index / (length - 1) * floatValue;
      floatValue2 -= (float) Math.floor(floatValue2);
      int intValue = Color.HSBtoRGB(floatValue2, 1.0F, 1.0F) & 16777215;
      this.countArray[index] = computeCount(intValue, value);
    }
    return this.countArray;
  }

  public boolean matchesState() {
    return this.isClientColorForSecondColorSetting() && this.rectColorMovementSetting.getValue();
  }

  public int computeCount() {
    return ThemeSettings.computeCountWithAmount(204.0F);
  }

  public boolean isClientColor() {
    return this.clientColorSetting.is("Темы");
  }

  public int is() {
    if (this.gradientSetting.is("Жидкие пятна")) {
      return 1;
    } else {
      return this.gradientSetting.is("По квадрату") ? 2 : 0;
    }
  }

  public int[] getColor() {
    if (this.isClientColorForClientColorSetting()) {
      return this.getFloat();
    } else {
      int[] intValues;
      if (this.isClientColor()
          && (intValues = ThemeColors.palette()) != null
          && intValues.length > 0) {
        return intValues;
      } else {
        return this.secondColorSetting.getValue()
            ? new int[] {
              this.colorSetting.getColor() & 16777215, this.color2Setting.getColor() & 16777215
            }
            : new int[] {this.colorSetting.getColor() & 16777215};
      }
    }
  }

  public boolean isClientColorForClientColorSetting() {
    return this.clientColorSetting.is("Радуга");
  }

  public int computeCountAndComputeCountAndComputeAmount() {
    return ThemeSettings.computeCountAndComputeAmount(204.0F);
  }

  public boolean isClientColorAndIs() {
    return this.clientColorSetting.is("Свой");
  }

  @Override
  public boolean defaultEnabled() {
    return true;
  }
}
