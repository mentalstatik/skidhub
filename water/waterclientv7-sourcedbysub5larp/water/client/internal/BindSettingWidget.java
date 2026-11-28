package water.client.internal;

public class BindSettingWidget implements SettingWidget {
  private final BindSetting bindSetting;
  private boolean enabled;

  public BindSettingWidget(BindSetting bindSetting2) {
    this.bindSetting = bindSetting2;
  }

  @Override
  public String name() {
    return this.bindSetting.getString();
  }

  public void setBind(int key) {
    this.bindSetting.setKey(key);
  }

  @Override
  public float height() {
    return 16.0F;
  }

  @Override
  public void render(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    String text;
    if (this.enabled) {
      text = "Press key...";
    } else {
      text = new KeyBind(this.bindSetting.getKey()).computeString();
    }
    float width = FontFamily.MONTSERRAT_MEDIUM.width(text, 6.0F) + 10.0F;
    LegacyModulePanel.getRGB(
        this.bindSetting.getString(),
        floatValue,
        floatValue2,
        (floatValue + floatValue3 - width - 4.0F) - (floatValue + 6.0F) - 4.0F,
        floatValue4);
    LegacyModulePanel.getRGB(
        (floatValue + floatValue3 - width - 4.0F), (floatValue2 + 2.0F), width, text, floatValue4);
  }

  @Override
  public boolean isVisible() {
    return this.bindSetting.isVisible();
  }

  @Override
  public boolean click(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    TextSettingWidget.ensureInitialized();
    String text;
    if (this.enabled) {
      text = "Press key...";
    } else {
      text = new KeyBind(this.bindSetting.getKey()).computeString();
    }
    float floatValue6 = FontFamily.MONTSERRAT_MEDIUM.width(text, 6.0F) + 10.0F;
    if (floatValue4 >= (floatValue + floatValue3 - floatValue6 - 4.0F)
        && floatValue4 <= (floatValue + floatValue3 - floatValue6 - 4.0F) + floatValue6
        && floatValue5 >= (floatValue2 + 2.0F)
        && floatValue5 <= (floatValue2 + 2.0F) + 12.0F) {
      this.enabled = (!this.enabled);
      return true;
    } else {
      return false;
    }
  }

  public void setEnabled(boolean enabled2) {
    this.enabled = enabled2;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  @Override
  public float preferredWidth() {
    String string = new KeyBind(this.bindSetting.getKey()).computeString();
    return 6.0F
        + FontFamily.MONTSERRAT_MEDIUM.width(this.bindSetting.getString(), 6.5F)
        + 6.0F
        + FontFamily.MONTSERRAT_MEDIUM.width(string, 6.0F)
        + 10.0F
        + 8.0F;
  }
}
