package water.client.internal;

import java.awt.Color;

public enum ThemePreset {
  WATERCLIENT("Клиентская", (new int[] {9081843, 11838975})),
  BLUEPINK("Голубо-розовая", (new int[] {4776676, 14045679})),
  BLUEGREEN("Сине-зелёная", (new int[] {911192, 157920})),
  DARKBLUE("Тёмно-синяя", (new int[] {4023774, 2166617})),
  POLARIZE("Чёрно-белая", (new int[] {13158600, 8092539})),
  WATER("Водяная", (new int[] {6134508, 737480})),
  VIOLET("Фиолетовая", (new int[] {9443736, 4395888})),
  LILAC("Лавандовая", (new int[] {12618202, 6892934})),
  SUNRISE("Рассветная", (new int[] {16087094, 14039456})),
  SUNSET("Закатная", (new int[] {16742912, 9317858})),
  SPRING("Весенняя", (new int[] {11067491, 5679919})),
  SUMMER("Летняя", (new int[] {16769625, 16754513})),
  WINTER("Зимняя", (new int[] {14740220, 13623027})),
  MIDNIGHT("Полуночная", (new int[] {991271, 2904932})),
  HALLOWEEN("Хэллоуинская", (new int[] {16741656, 1710618})),
  NEWYEAR("Новогодняя", (new int[] {1981554, 12597547})),
  VALENTINE("Влюблённая", (new int[] {16739229, 12862825})),
  FIRE("Огненная", (new int[] {16765440, 16711680})),
  EARTH("Земляная", (new int[] {9132587, 4073251})),
  ICE("Ледяная", (new int[] {10616782, 46299})),
  FOREST("Лесная", (new int[] {1265171, 3046706})),
  GALAXY("Космическая", (new int[] {986153, 9055202})),
  DESERT("Пустынная", (new int[] {15254430, 12092939})),
  GOLD("Золотая", (new int[] {16774839, 12092939})),
  EMERALD("Изумрудная", (new int[] {5294200, 222768})),
  CORAL("Коралловая", (new int[] {16744272, 15287402})),
  MINT("Мятная", (new int[] {11993051, 2074234})),
  PASTEL("Пастельная", (new int[] {16765404, 12710128})),
  TEAL("Бирюзовая", (new int[] {1022862, 23639})),
  BLOODY("Кровавая", (new int[] {12138082, 6757403})),
  NEON("Неоновая", (new int[] {16720128, 59903})),
  AUTUMN("Осенняя", (new int[] {59903, 12601856})),
  CHRISTMAS("Рождественская", (new int[] {14617355, 14470091})),
  REVOLUT("Неоновая революция", (new int[] {5034078, 7881892})),
  WATERMEL("Арбузная", (new int[] {13453107, 10796658}));

  private final String string;
  private final int accentRgb;
  private final int accentBrightRgb;
  private final int accentSoftRgb;
  private final int accentFillRgb;
  private final int toggleOnRgb;
  private final int gradientA;
  private final int gradientB;
  private final int[] palette;

  ThemePreset(String string2, int[] intValues) {
    this.string = string2;
    int intValue = Math.max(1, intValues.length);
    int[] palette2 = new int[intValue];
    for (int index = 0; index < intValue; index++) {
      palette2[index] = intValues[index] & 16777215;
    }
    this.palette = palette2;
    int accentRgb2 = palette2[0];
    this.accentRgb = accentRgb2;
    this.accentBrightRgb = computeAmount(accentRgb2, 0.65F, 1.15F, 0.1F);
    this.accentSoftRgb = computeAmount(accentRgb2, 0.45F, 1.25F, 0.15F);
    this.accentFillRgb = computeAmountArray(accentRgb2, 1.05F, 0.78F);
    this.toggleOnRgb = computeAmountArray(accentRgb2, 1.1F, 0.55F);
    this.gradientA = accentRgb2;
    this.gradientB = palette2[intValue - 1];
  }

  ThemePreset(
      String string2,
      int intValue,
      long longValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5) {
    this.string = string2;
    this.accentRgb = intValue & 16777215;
    this.accentBrightRgb = intValue2 & 16777215;
    this.accentSoftRgb = intValue3 & 16777215;
    this.accentFillRgb = intValue4 & 16777215;
    this.toggleOnRgb = intValue5 & 16777215;
    this.gradientA = this.accentRgb;
    this.gradientB = this.accentRgb;
    int[] palette2 = new int[1];
    palette2[0] = this.accentRgb;
    this.palette = palette2;
  }

  public String displayName() {
    return GuiLanguage.computeString(this.string);
  }

  public int[] shades() {
    int[] intValues = new int[7];
    intValues[0] = this.accentRgb;
    intValues[1] = this.accentBrightRgb;
    intValues[2] = this.accentSoftRgb;
    intValues[3] = this.accentFillRgb;
    intValues[4] = this.toggleOnRgb;
    intValues[5] = this.gradientA;
    intValues[6] = this.gradientB;
    return intValues;
  }

  public int accentRgb() {
    return this.accentRgb;
  }

  private static float[] computeAmountArray(int intValue) {
    float[] floatValues = new float[3];
    Color.RGBtoHSB(intValue >> 16 & 0xFF, intValue >> 8 & 0xFF, intValue & 0xFF, floatValues);
    return floatValues;
  }

  public int gradientA() {
    return this.gradientA;
  }

  public int gradientB() {
    return this.gradientB;
  }

  private static float computeAmount(float floatValue) {
    return floatValue < 0.0F ? 0.0F : (floatValue > 1.0F ? 1.0F : floatValue);
  }

  private static int computeAmountArray(int intValue, float floatValue, float floatValue2) {
    float[] floatValues = computeAmountArray(intValue);
    float floatValue3 = floatValues[0];
    float floatValue4 = floatValues[1] * floatValue;
    return Color.HSBtoRGB(floatValue3, computeAmount(floatValue4), floatValues[2] * floatValue2)
        & 16777215;
  }

  public int[] palette() {
    return this.palette;
  }

  private static int computeAmount(
      int intValue, float floatValue, float floatValue2, float floatValue3) {
    float[] floatValues = computeAmountArray(intValue);
    float floatValue4 = floatValues[0];
    float floatValue5 = floatValues[1] * floatValue;
    float floatValue6 = computeAmount(floatValue5);
    float floatValue7 = floatValues[2] * floatValue2 + floatValue3;
    return Color.HSBtoRGB(floatValue4, floatValue6, computeAmount(floatValue7)) & 16777215;
  }

  public int accentSoftRgb() {
    return this.accentSoftRgb;
  }

  public int accentFillRgb() {
    return this.accentFillRgb;
  }

  public int accentBrightRgb() {
    return this.accentBrightRgb;
  }

  public int toggleOnRgb() {
    return this.toggleOnRgb;
  }
  // Please report this to the Vineflower issue tracker, at
  // https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the
  // rights to distribute it!)
}
