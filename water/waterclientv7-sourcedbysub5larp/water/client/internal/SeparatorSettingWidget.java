package water.client.internal;

public class SeparatorSettingWidget implements SettingWidget {
  private final SeparatorSetting separatorSetting;

  public SeparatorSettingWidget(SeparatorSetting separatorSetting2) {
    this.separatorSetting = separatorSetting2;
  }

  @Override
  public String name() {
    return this.separatorSetting.getString();
  }

  @Override
  public float height() {
    return 18.0F;
  }

  @Override
  public void render(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    String string = this.separatorSetting.getString();
    TextSettingWidget.ensureInitialized();
    float floatValue5 = FontFamily.MONTSERRAT_MEDIUM.width(string, 6.0F);
    float floatValue6;
    if (floatValue5 > (floatValue6 = Math.max(8.0F, floatValue3 - 24.0F))) {
      floatValue5 = floatValue6;
    }
    float floatValue7 = floatValue + floatValue3 / 2.0F;
    float floatValue8 = floatValue7 - floatValue5 / 2.0F;
    int intValue = ThemeSettings.primaryComputeCount(210.0F * floatValue4);
    int intValue2 = ThemeSettings.primaryComputeCount(55.0F * floatValue4);
    float width = Math.max(0.0F, floatValue8 - 6.0F - (floatValue + 4.0F));
    float x = floatValue8 + floatValue5 + 6.0F;
    float width2 = Math.max(0.0F, floatValue + floatValue3 - 4.0F - x);
    if (width > 1.0F) {
      Render2D.applyRender2DWithAmountAmountAmount(
          (floatValue + 4.0F), (floatValue2 + 9.0F), width, 1.0F, 0.5F, intValue2);
    }
    if (width2 > 1.0F) {
      Render2D.applyRender2DWithAmountAmountAmount(
          x, (floatValue2 + 9.0F), width2, 1.0F, 0.5F, intValue2);
    }
    FontFamily.MONTSERRAT_MEDIUM.draw(
        string, floatValue8, (floatValue2 + 9.0F - 3.0F), 6.0F, intValue);
  }

  @Override
  public boolean isVisible() {
    return this.separatorSetting.isVisible();
  }

  @Override
  public boolean click(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    return false;
  }

  @Override
  public float preferredWidth() {
    return FontFamily.MONTSERRAT_MEDIUM.width(this.separatorSetting.getString(), 6.0F) + 48.0F;
  }
}
