package water.client.internal;

import java.awt.Color;

public class TextSettingWidget implements SettingWidget {
  private static TextSettingWidget INSTANCE;
  private final TextSetting textSetting;
  private static final String elementCodec = "...";

  public TextSettingWidget(TextSetting textSetting2) {
    this.textSetting = textSetting2;
  }

  @Override
  public String name() {
    return this.textSetting.getString();
  }

  public void setText(int intValue) {
    if (!Character.isISOControl(intValue)) {
      String value = this.textSetting.getValue();
      int length = value.length();
      if (length < this.textSetting.getPrimaryCount()) {
        this.textSetting.setText(value + new String(Character.toChars(intValue)));
      }
    }
  }

  public boolean canText(int intValue) {
    switch (intValue) {
      case 256:
      case 257:
      case 335:
        Object value = null;
        INSTANCE = (TextSettingWidget) value;
        return true;
      case 259:
        String value2 = this.textSetting.getValue();
        if (!value2.isEmpty()) {
          this.textSetting.setText(value2.substring(0, value2.length() - 1));
        }
        return true;
      default:
        return false;
    }
  }

  @Override
  public float height() {
    return 16.0F;
  }

  @Override
  public void render(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    float x = floatValue + floatValue3 - 92.0F - 4.0F;
    float y = floatValue2 + 2.0F;
    boolean flag = this.matchesState();
    LegacyModulePanel.getRGB(
        this.textSetting.getString(),
        floatValue,
        floatValue2,
        x - (floatValue + 6.0F) - 4.0F,
        floatValue4);
    Render2D.applyRender2DWithAmountAmountAmount(
        x, y, 92.0F, 12.0F, 3.0F, new Color(0, 0, 0, (int) (60.0F * floatValue4)).getRGB());
    if (flag) {
      Render2D.applyRender2D(
          x,
          y,
          92.0F,
          12.0F,
          3.0F,
          0.6F,
          ThemeSettings.secondaryComputeCount(190.0F * floatValue4));
    }
    String text;
    boolean flag2 = (text = this.textSetting.getValue()) == null || text.isEmpty();
    String text2;
    if (flag2) {
      if (this.textSetting.getStringForString().isEmpty()) {
        text2 = elementCodec;
      } else {
        text2 = this.textSetting.getStringForString();
      }
    } else {
      text2 = text;
    }
    String elementCodec2 = text2;
    while (elementCodec2.length() > 1
        && FontFamily.MONTSERRAT_MEDIUM.width(elementCodec2, 6.0F) > 82.0F) {
      elementCodec2 = elementCodec2.substring(1);
    }
    int intValue =
        flag2
            ? new Color(255, 255, 255, (int) (110.0F * floatValue4)).getRGB()
            : ThemeSettings.primaryComputeCount(220.0F * floatValue4);
    FontFamily.MONTSERRAT_MEDIUM.draw(elementCodec2, x + 5.0F, y + 2.5F, 6.0F, intValue);
    if (flag && System.currentTimeMillis() / 500L % 2L == 0L) {
      float x2 =
          x
              + 5.0F
              + (flag2 ? 0.0F : FontFamily.MONTSERRAT_MEDIUM.width(elementCodec2, 6.0F))
              + 0.5F;
      Render2D.applyRender2DWithAmountAmountAmount(
          x2,
          y + 2.0F,
          0.8F,
          8.0F,
          0.0F,
          ThemeSettings.secondaryComputeCount(220.0F * floatValue4));
    }
  }

  @Override
  public boolean isVisible() {
    return this.textSetting.isVisible();
  }

  @Override
  public boolean click(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    if (floatValue4 >= (floatValue + floatValue3 - 92.0F - 4.0F)
        && floatValue4 <= (floatValue + floatValue3 - 92.0F - 4.0F) + 92.0F
        && floatValue5 >= (floatValue2 + 2.0F)
        && floatValue5 <= (floatValue2 + 2.0F) + 12.0F) {
      INSTANCE = (this.matchesState() ? null : this);
      return true;
    }
    if (this.matchesState()) {
      Object value = null;
      INSTANCE = (TextSettingWidget) value;
    }
    return false;
  }

  public boolean matchesState() {
    return INSTANCE == this;
  }

  public static void resetINSTANCE() {
    Object value = null;
    INSTANCE = (TextSettingWidget) value;
  }

  @Override
  public float preferredWidth() {
    return 6.0F
        + FontFamily.MONTSERRAT_MEDIUM.width(this.textSetting.getString(), 6.5F)
        + 6.0F
        + 92.0F
        + 8.0F;
  }

  public static void ensureInitialized() {}
}
