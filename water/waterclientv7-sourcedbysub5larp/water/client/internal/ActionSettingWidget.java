package water.client.internal;

public class ActionSettingWidget implements SettingWidget {
  private final ActionSetting actionSetting;

  public ActionSettingWidget(ActionSetting actionSetting2) {
    this.actionSetting = actionSetting2;
  }

  @Override
  public String name() {
    return this.actionSetting.getString();
  }

  @Override
  public float height() {
    return 18.0F;
  }

  @Override
  public void render(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    Render2D.applyRender2DWithAmountAmountAmount(
        floatValue + 3.0F,
        floatValue2 + 1.0F,
        floatValue3 - 6.0F,
        this.height() - 2.0F,
        4.0F,
        ThemeSettings.primaryComputeCount(55.0F * floatValue4));
    TextSettingWidget.ensureInitialized();
    Render2D.applyRender2D(
        floatValue + 3.0F,
        floatValue2 + 1.0F,
        floatValue3 - 6.0F,
        this.height() - 2.0F,
        4.0F,
        0.5F,
        ThemeSettings.primaryComputeCount(140.0F * floatValue4));
    String text;
    if (this.actionSetting.getLabel().isBlank()) {
      text = this.actionSetting.getString();
    } else {
      text = this.actionSetting.getLabel();
    }
    String elementCodec = text;
    float floatValue5 = 6.5F;
    float floatValue6 = FontFamily.MONTSERRAT_MEDIUM.width(text, 6.5F);
    if (floatValue6 > floatValue3 - 16.0F) {
      floatValue5 = 6.5F * ((floatValue3 - 16.0F) / floatValue6);
    }
    FontFamily.MONTSERRAT_MEDIUM.draw(
        elementCodec,
        floatValue + 8.0F,
        floatValue2 + 5.0F,
        floatValue5,
        (int) (255.0F * floatValue4) << 24 | 16777215);
  }

  @Override
  public boolean isVisible() {
    return this.actionSetting.isVisible();
  }

  @Override
  public boolean click(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    TextSettingWidget.ensureInitialized();
    if (floatValue4 >= floatValue
        && floatValue4 <= floatValue + floatValue3
        && floatValue5 >= floatValue2
        && floatValue5 <= floatValue2 + this.height()) {
      this.actionSetting.applyActionSetting();
      return true;
    } else {
      return false;
    }
  }

  @Override
  public float preferredWidth() {
    return FontFamily.MONTSERRAT_MEDIUM.width(this.actionSetting.getString(), 6.0F) + 48.0F;
  }
}
