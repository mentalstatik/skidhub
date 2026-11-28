package water.client.internal;

import java.awt.Color;

public class NumberSettingWidget implements SettingWidget {
  private final NumberSetting numberSetting;
  private boolean enabled;
  private String msdfFont;
  private float amount;
  private long updatedAtNanos;

  public NumberSettingWidget(NumberSetting numberSetting2) {
    this.amount = -1.0F;
    this.updatedAtNanos = System.nanoTime();
    this.numberSetting = numberSetting2;
  }

  @Override
  public String name() {
    return this.numberSetting.getString();
  }

  @Override
  public float height() {
    return 22.0F;
  }

  private static float computeAmount(float floatValue) {
    TextSettingWidget.ensureInitialized();
    return floatValue < 0.0F ? 0.0F : (floatValue > 1.0F ? 1.0F : floatValue);
  }

  @Override
  public void render(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    long updatedAtNanos2 = System.nanoTime();
    float floatValue5 = Math.min(0.1F, (float) (updatedAtNanos2 - this.updatedAtNanos) / 1.0E9F);
    TextSettingWidget.ensureInitialized();
    this.updatedAtNanos = updatedAtNanos2;
    float x = floatValue + 6.0F;
    float width = floatValue3 - 12.0F;
    float y = floatValue2 + 16.0F;
    if (this.enabled) {
      float window = DragCoordinates.getWindow();
      float floatValue6 = (window - x) / width;
      float floatValue7 = computeAmount(floatValue6);
      NumberSetting numberSetting2 = this.numberSetting;
      float rainGradient = this.numberSetting.getRainGradient();
      float amount2 = this.numberSetting.getAmount();
      numberSetting2.setValue(
          rainGradient + floatValue7 * (amount2 - this.numberSetting.getRainGradient()));
      float value = this.numberSetting.getValue();
      String enabled2 = this.isEnabled(value);
      if (!enabled2.equals(this.msdfFont)) {
        this.msdfFont = enabled2;
        GuiSounds.getSoundManager("slider");
      }
    }
    float value2 = this.numberSetting.getValue();
    String enabled3 = this.isEnabled(value2);
    float floatValue8 = FontFamily.MONTSERRAT_MEDIUM.width(enabled3, 6.0F);
    FontFamily.MONTSERRAT_MEDIUM.draw(
        enabled3,
        (floatValue + floatValue3 - 6.0F - floatValue8),
        (floatValue2 + 5.0F + 0.25F),
        6.0F,
        getRGB(255, 255, 255, (238.0F * floatValue4)));
    LegacyModulePanel.getRGB(
        this.numberSetting.getString(),
        floatValue,
        floatValue2,
        (floatValue + floatValue3 - 6.0F - floatValue8) - (floatValue + 6.0F) - 6.0F,
        floatValue4);
    float amountForNumberSetting = this.numberSetting.getAmountForNumberSetting();
    if (this.amount < 0.0F) {
      this.amount = amountForNumberSetting;
    }
    this.amount =
        (this.amount
            + (amountForNumberSetting - this.amount)
                * (1.0F - (float) Math.exp(-floatValue5 * 18.0F)));
    if (Math.abs(amountForNumberSetting - this.amount) < 0.0015F) {
      this.amount = amountForNumberSetting;
    }
    float amount4 = this.amount;
    float floatValue9 = x + width * computeAmount(amount4);
    Render2D.applyRender2DWithAmountAmountAmount(
        x, y, width, 3.0F, 1.5F, getRGB(16, 16, 16, (64.0F * floatValue4)));
    if (floatValue9 - x > 0.6F) {
      int countWithAmount = ThemeSettings.computeCountWithAmount(215.0F * floatValue4);
      int countAndComputeAmount = ThemeSettings.computeCountAndComputeAmount(215.0F * floatValue4);
      Render2D.applyRender2D(
          x,
          y,
          floatValue9 - x,
          3.0F,
          1.5F,
          countWithAmount,
          countAndComputeAmount,
          countAndComputeAmount,
          countWithAmount);
      Render2D.applyRender2D(
          x,
          y,
          floatValue9 - x,
          3.0F,
          1.5F,
          0.5F,
          ThemeSettings.secondaryComputeCount(150.0F * floatValue4));
    }
    float x2 = Math.max(x, Math.min(x + width - 6.5F, floatValue9 - 3.25F));
    Render2D.applyRender2DWithAmountAmountAmount(
        x2, (y + 1.5F - 2.0F), 6.5F, 4.0F, 2.0F, getRGB(255, 255, 255, (245.0F * floatValue4)));
    Render2D.applyRender2D(
        (x2 - 0.5F),
        ((y + 1.5F - 2.0F) - 0.5F),
        7.5F,
        5.0F,
        2.0F,
        0.5F,
        getRGB(16, 16, 16, (128.0F * floatValue4)));
  }

  private static int getRGB(int intValue, int intValue2, int intValue3, float floatValue) {
    TextSettingWidget.ensureInitialized();
    int intValue4 = Math.max(0, Math.min(255, Math.round(floatValue)));
    return intValue4 <= 0 ? 0 : new Color(intValue, intValue2, intValue3, intValue4).getRGB();
  }

  @Override
  public boolean isVisible() {
    return this.numberSetting.isVisible();
  }

  @Override
  public boolean click(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    float floatValue6 = floatValue + 6.0F;
    TextSettingWidget.ensureInitialized();
    if (floatValue4 >= floatValue6 - 4.0F
        && floatValue4 <= floatValue6 + (floatValue3 - 12.0F) + 4.0F
        && floatValue5 >= (floatValue2 + 16.0F) - 5.0F
        && floatValue5 <= (floatValue2 + 16.0F) + 3.0F + 5.0F) {
      this.enabled = true;
      float floatValue7 = (floatValue4 - floatValue6) / (floatValue3 - 12.0F);
      float floatValue8 = computeAmount(floatValue7);
      NumberSetting numberSetting2 = this.numberSetting;
      float rainGradient = this.numberSetting.getRainGradient();
      float amount2 = this.numberSetting.getAmount();
      numberSetting2.setValue(
          rainGradient + floatValue8 * (amount2 - this.numberSetting.getRainGradient()));
      amount2 = this.numberSetting.getValue();
      this.msdfFont = this.isEnabled(amount2);
      return true;
    } else {
      return false;
    }
  }

  @Override
  public void releaseDrag() {
    this.enabled = false;
  }

  @Override
  public boolean middleClick(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    TextSettingWidget.ensureInitialized();
    if (floatValue4 >= (floatValue + 6.0F) - 4.0F
        && floatValue4 <= (floatValue + 6.0F) + (floatValue3 - 12.0F) + 4.0F
        && floatValue5 >= (floatValue2 + 16.0F) - 5.0F
        && floatValue5 <= (floatValue2 + 16.0F) + 3.0F + 5.0F) {
      this.enabled = false;
      this.numberSetting.setValue(this.numberSetting.getSecondaryAmount());
      GuiSounds.getSoundManager("slider");
      return true;
    } else {
      return false;
    }
  }

  @Override
  public float preferredWidth() {
    float floatValue = FontFamily.MONTSERRAT_MEDIUM.width(this.numberSetting.getString(), 6.5F);
    FontFamily MONTSERRAT_MEDIUM = FontFamily.MONTSERRAT_MEDIUM;
    float amount2 = this.numberSetting.getAmount();
    float floatValue2 = MONTSERRAT_MEDIUM.width(this.isEnabled(amount2), 6.0F);
    return Math.max(100.0F, 6.0F + floatValue + 6.0F + floatValue2 + 6.0F);
  }

  private String isEnabled(float floatValue) {
    TextSettingWidget.ensureInitialized();
    if (this.numberSetting.isEnabled()) {
      return String.format("%.0f", floatValue);
    }
    float primaryAmount = this.numberSetting.getPrimaryAmount();
    int index = 1;
    if (primaryAmount > 0.0F) {
      float floatValue2 = primaryAmount;
      for (index = 0;
          index < 3 && Math.abs(floatValue2 - Math.round(floatValue2)) > 1.0E-4F;
          index++) {
        floatValue2 *= 10.0F;
      }
      index = Math.max(index, 1);
    }
    return String.format("%." + index + "f", floatValue);
  }
}
