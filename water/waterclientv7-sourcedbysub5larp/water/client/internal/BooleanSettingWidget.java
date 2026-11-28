package water.client.internal;

import java.awt.Color;
import water.client.module.FeatureModule;

public class BooleanSettingWidget implements SettingWidget {
  private final BooleanSetting booleanSetting;
  private final SmoothStepAnimation smoothStepAnimation;
  private static final long e = 10000L;

  public BooleanSettingWidget(BooleanSetting booleanSetting2) {
    this.booleanSetting = booleanSetting2;
    this.smoothStepAnimation = new SmoothStepAnimation();
    this.smoothStepAnimation.setCount(120);
    this.smoothStepAnimation.getAnimation();
    this.smoothStepAnimation.applyAnimation(
        booleanSetting2.getValue() ? AnimationDirection.FORWARDS : AnimationDirection.BACKWARDS);
    this.smoothStepAnimation.animationTimer.setUpdatedAtMillis(System.currentTimeMillis() - e);
  }

  @Override
  public String name() {
    return this.booleanSetting.getString();
  }

  public boolean isBoolean() {
    return this.booleanSetting.getValue();
  }

  public void setBoolean(boolean value) {
    this.booleanSetting.setValue(value);
  }

  @Override
  public float height() {
    return 16.0F;
  }

  @Override
  public void render(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    LegacyModulePanel.getRGB(
        this.booleanSetting.getString(),
        floatValue,
        floatValue2,
        (floatValue + floatValue3 - 19.1F - 4.0F) - (floatValue + 6.0F) - 4.0F,
        floatValue4);
    this.smoothStepAnimation.applyAnimation(
        this.booleanSetting.getValue()
            ? AnimationDirection.FORWARDS
            : AnimationDirection.BACKWARDS);
    float floatValue5 = this.smoothStepAnimation.matchesStateAndTimestamp().floatValue();
    getRGBWithAmountAmountAmount(
        (floatValue + floatValue3 - 19.1F - 4.0F),
        (floatValue2 + 2.8000002F),
        floatValue5,
        floatValue4);
  }

  private static int getRGB(int intValue, int intValue2, int intValue3, float floatValue) {
    TextSettingWidget.ensureInitialized();
    int intValue4 = Math.max(0, Math.min(255, Math.round(floatValue)));
    return intValue4 <= 0 ? 0 : new Color(intValue, intValue2, intValue3, intValue4).getRGB();
  }

  @Override
  public boolean isVisible() {
    return this.booleanSetting.isVisible();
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
      this.booleanSetting.setValue();
      return true;
    } else {
      return false;
    }
  }

  public static void getRGB(float x, float y, float floatValue, float floatValue2) {
    TextSettingWidget.ensureInitialized();
    int colorTopLeft = getRGB(96, 99, 105, (165.0F * floatValue2 * (1.0F - floatValue)));
    int colorTopRight = getRGB(78, 81, 87, (165.0F * floatValue2 * (1.0F - floatValue)));
    int intValue = getRGB(120, 123, 129, (150.0F * floatValue2));
    int count =
        GlStateSnapshot.computeCount(
            intValue, ThemeSettings.secondaryComputeCount(150.0F * floatValue2), floatValue);
    if (floatValue < 0.999F) {
      Render2D.applyRender2D(
          x + 0.5F,
          y + 0.5F,
          18.1F,
          9.4F,
          4.8F,
          colorTopLeft,
          colorTopRight,
          colorTopRight,
          colorTopLeft);
    }
    if (floatValue > 0.001F) {
      ClickGuiPrimitives.applyClickGuiPrimitives(
          (x + 0.5F), (y + 0.5F), (175.0F * floatValue2 * floatValue));
    }
    Render2D.applyRender2D(x, y, 19.1F, 10.4F, 4.8F, 0.5F, count);
    int colorTopLeft2 = getRGB(239, 252, 255, (255.0F * floatValue2));
    int colorBottomRight = getRGB(242, 250, 255, (255.0F * floatValue2));
    Render2D.applyRender2D(
        ((x + 1.3F) + ((x + 19.1F - 8.4F - 1.3F) - (x + 1.3F)) * floatValue),
        (y + 1.0F),
        8.4F,
        8.4F,
        4.2F,
        colorTopLeft2,
        colorTopLeft2,
        colorBottomRight,
        colorTopLeft2);
    Render2D.applyRender2D(
        ((x + 1.3F) + ((x + 19.1F - 8.4F - 1.3F) - (x + 1.3F)) * floatValue),
        (y + 1.0F),
        8.4F,
        8.4F,
        4.2F,
        0.5F,
        getRGB(255, 255, 255, (210.0F * floatValue2)));
    FeatureModule.ensureInitialized();
  }

  public static void getRGBWithAmountAmountAmount(
      float x, float y, float floatValue, float floatValue2) {
    getRGB(x, y, floatValue, floatValue2);
  }

  @Override
  public float preferredWidth() {
    return 6.0F
        + FontFamily.MONTSERRAT_MEDIUM.width(this.booleanSetting.getString(), 6.5F)
        + 6.0F
        + 19.1F
        + 4.0F;
  }
}
