package water.client.internal;

import java.awt.Color;
import net.minecraft.client.gui.DrawContext;

public class ColorSettingWidget implements SettingWidget {
  private final ColorSetting colorSetting;
  private float amount;
  private float primaryAmount;
  private float secondaryAmount;
  private float tertiaryAmount;
  private float quaternaryAmount;
  private float quinaryAmount;
  private float senaryAmount;
  private float septenaryAmount;
  private float octonaryAmount;
  private float nonaryAmount;
  private long updatedAtNanos;
  private boolean overlayOpen;
  private int count;
  private final SmoothStepAnimation smoothStepAnimation;
  private static final long h = 10000L;

  public ColorSettingWidget(ColorSetting colorSetting2) {
    this.tertiaryAmount = 1.0F;
    this.updatedAtNanos = System.nanoTime();
    this.colorSetting = colorSetting2;
    this.smoothStepAnimation = new SmoothStepAnimation();
    this.smoothStepAnimation.setCount(220);
    this.smoothStepAnimation.getAnimation();
    this.smoothStepAnimation.applyAnimation(AnimationDirection.BACKWARDS);
    this.smoothStepAnimation.animationTimer.setUpdatedAtMillis(System.currentTimeMillis() - h);
  }

  @Override
  public String name() {
    return this.colorSetting.getString();
  }

  private void setColor() {
    int intValue = Color.HSBtoRGB(this.amount, this.primaryAmount, this.secondaryAmount) & 16777215;
    int intValue2 = Math.round(this.tertiaryAmount * 255.0F) & 0xFF;
    this.colorSetting.setColor(intValue2 << 24 | intValue);
  }

  @Override
  public float height() {
    return 16.0F;
  }

  private static float computeAmount(float floatValue) {
    TextSettingWidget.ensureInitialized();
    return floatValue < 0.0F ? 0.0F : (floatValue > 1.0F ? 1.0F : floatValue);
  }

  @Override
  public void renderOverlay(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    TextSettingWidget.ensureInitialized();
    float floatValue5 = this.smoothStepAnimation.matchesStateAndTimestamp().floatValue();
    if (!(floatValue5 <= 0.01F)) {
      if (this.count != 0) {
        float window = DragCoordinates.getWindow();
        float windowForMouse = DragCoordinates.getWindowForMouse();
        this.computeAmount(window, windowForMouse, floatValue, floatValue2, floatValue3);
      }
      float alpha = floatValue5 * floatValue4;
      long updatedAtNanos2 = System.nanoTime();
      float floatValue6 = Math.min(0.05F, (float) (updatedAtNanos2 - this.updatedAtNanos) / 1.0E9F);
      this.updatedAtNanos = updatedAtNanos2;
      float floatValue7 = 1.0F - (float) Math.exp(-floatValue6 * 16.0F);
      this.quaternaryAmount =
          (this.quaternaryAmount + (this.amount - this.quaternaryAmount) * floatValue7);
      this.septenaryAmount =
          (this.septenaryAmount + (this.tertiaryAmount - this.septenaryAmount) * floatValue7);
      float floatValue8 = (this.primaryAmount - this.quinaryAmount) * 200.0F;
      this.octonaryAmount =
          (this.octonaryAmount + (floatValue8 - this.octonaryAmount * 22.0F) * floatValue6);
      floatValue8 = (this.secondaryAmount - this.senaryAmount) * 200.0F;
      this.nonaryAmount =
          (this.nonaryAmount + (floatValue8 - this.nonaryAmount * 22.0F) * floatValue6);
      this.quinaryAmount = (this.quinaryAmount + this.octonaryAmount * floatValue6);
      this.senaryAmount = (this.senaryAmount + this.nonaryAmount * floatValue6);
      LegacyModulePanel.applyHudDrawing(
          (floatValue + floatValue3 - 82.0F - 4.0F),
          (floatValue2 + 16.0F + 1.0F),
          82.0F,
          78.0F,
          alpha);
      float x = (floatValue + floatValue3 - 82.0F - 4.0F) + 6.0F;
      float y = (floatValue2 + 16.0F + 1.0F) + 6.0F;
      int intValue = Color.HSBtoRGB(this.amount, 1.0F, 1.0F);
      int colorTopRight = intValue & 16777215 | (int) (255.0F * alpha) << 24;
      int colorTopLeft = (int) (255.0F * alpha) << 24 | 16777215;
      int colorBottomRight = (int) (255.0F * alpha) << 24;
      Render2D.applyRender2D(
          x, y, 70.0F, 50.0F, 2.0F, colorTopLeft, colorTopRight, colorTopRight, colorTopLeft);
      Render2D.applyRender2D(x, y, 70.0F, 50.0F, 2.0F, 0, 0, colorBottomRight, colorBottomRight);
      float floatValue9 = x + 70.0F * this.quinaryAmount;
      float floatValue10 = y + 50.0F * (1.0F - this.senaryAmount);
      int intValue2 = (int) (220.0F * alpha) << 24 | 16777215;
      Render2D.applyRender2D(
          floatValue9 - 3.0F, floatValue10 - 3.0F, 5.0F, 5.0F, 3.0F, 1.0F, intValue2);
      float y2 = y + 50.0F + 4.0F;
      ColorSettingWidget colorSettingWidget = this;
      this.applyRender2D(x, y2, alpha);
      Render2D.applyRender2DWithAmountAmountAmount(
          x + 70.0F * this.quaternaryAmount - 1.0F, y2 - 1.0F, 2.0F, 6.0F, 1.0F, intValue2);
      colorSettingWidget = this;
      this.enqueue(x, (y2 + 4.0F + 4.0F), alpha);
      Render2D.applyRender2DWithAmountAmountAmount(
          x + 70.0F * this.septenaryAmount - 1.0F,
          (y2 + 4.0F + 4.0F) - 1.0F,
          2.0F,
          6.0F,
          1.0F,
          intValue2);
    }
  }

  @Override
  public void render(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    int color = this.colorSetting.getColor();
    String elementCodec = String.format("#%06X", color & 16777215);
    float floatValue5 = FontFamily.MONTSERRAT_MEDIUM.width(elementCodec, 5.5F);
    float x = floatValue + floatValue3 - (12.0F + floatValue5 + 10.0F) - 4.0F;
    float y = floatValue2 + 2.0F;
    LegacyModulePanel.getRGB(
        this.colorSetting.getString(),
        floatValue,
        floatValue2,
        x - (floatValue + 6.0F) - 4.0F,
        floatValue4);
    LegacyModulePanel.getRGB(x, y, (12.0F + floatValue5 + 10.0F), floatValue4);
    int intValue = color & 16777215 | (int) ((color >>> 24 & 0xFF) * floatValue4) << 24;
    Render2D.applyRender2DWithAmountAmountAmount(x + 3.0F, y + 2.0F, 8.0F, 8.0F, 2.0F, intValue);
    FontFamily.MONTSERRAT_MEDIUM.draw(
        elementCodec,
        x + 3.0F + 8.0F + 4.0F,
        y + 3.0F,
        5.5F,
        ThemeSettings.primaryComputeCount(200.0F * floatValue4));
  }

  @Override
  public boolean isVisible() {
    return this.colorSetting.isVisible();
  }

  @Override
  public boolean click(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    int color = this.colorSetting.getColor();
    String elementCodec = String.format("#%06X", color & 16777215);
    TextSettingWidget.ensureInitialized();
    FontFamily.MONTSERRAT_MEDIUM.width(elementCodec, 5.5F);
    if (floatValue4 >= floatValue
        && floatValue4 <= floatValue + floatValue3
        && floatValue5 >= floatValue2
        && floatValue5 <= floatValue2 + this.height()) {
      if (this.overlayOpen) {
        this.closeOverlay();
      } else {
        this.getColorForColorSetting();
      }
      return true;
    } else {
      return false;
    }
  }

  public int getColor() {
    return this.colorSetting.getColor();
  }

  private void applyRender2D(float x, float y, float alpha) {
    Render2D.applyRender2DWithAmountAmountAmount(x, y, 70.0F, 4.0F, alpha);
  }

  private void enqueue(float x, float y, float alpha) {
    int intValue = Color.HSBtoRGB(this.amount, this.primaryAmount, this.secondaryAmount) & 16777215;
    Render2D.enqueue(x, y, 70.0F, 4.0F, 0xFF000000 | intValue, alpha);
  }

  @Override
  public void releaseDrag() {
    this.count = 0;
  }

  @Override
  public void closeOverlay() {
    TextSettingWidget.ensureInitialized();
    if (this.overlayOpen) {
      this.overlayOpen = false;
      this.count = 0;
      this.smoothStepAnimation.applyAnimation(AnimationDirection.BACKWARDS);
      this.smoothStepAnimation.animationTimer.resetUpdatedAtMillis();
    }
  }

  @Override
  public boolean isOverlayOpen() {
    return this.overlayOpen;
  }

  @Override
  public boolean clickOverlay(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    TextSettingWidget.ensureInitialized();
    float floatValue6 = this.smoothStepAnimation.matchesStateAndTimestamp().floatValue();
    if (this.overlayOpen && !(floatValue6 <= 0.1F)) {
      float floatValue7 = floatValue + floatValue3 - 82.0F - 4.0F;
      float floatValue8 = floatValue2 + 16.0F + 1.0F;
      if (!(floatValue4 < floatValue7)
          && !(floatValue4 > floatValue7 + 82.0F)
          && !(floatValue5 < floatValue8)
          && !(floatValue5 > floatValue8 + 78.0F)) {
        float floatValue9 = floatValue7 + 6.0F;
        float floatValue10 = floatValue8 + 6.0F;
        float floatValue11 = floatValue10 + 50.0F + 4.0F;
        if (floatValue4 >= floatValue9
            && floatValue4 <= floatValue9 + 70.0F
            && floatValue5 >= floatValue10
            && floatValue5 <= floatValue10 + 50.0F) {
          float floatValue12 = (floatValue4 - floatValue9) / 70.0F;
          this.primaryAmount = computeAmount(floatValue12);
          floatValue12 = 1.0F - (floatValue5 - floatValue10) / 50.0F;
          this.secondaryAmount = computeAmount(floatValue12);
          this.count = 1;
          this.setColor();
          return true;
        } else if (floatValue4 >= floatValue9
            && floatValue4 <= floatValue9 + 70.0F
            && floatValue5 >= floatValue11 - 2.0F
            && floatValue5 <= floatValue11 + 4.0F + 2.0F) {
          float floatValue15 = (floatValue4 - floatValue9) / 70.0F;
          this.amount = computeAmount(floatValue15);
          this.count = 2;
          this.setColor();
          return true;
        } else if (floatValue4 >= floatValue9
            && floatValue4 <= floatValue9 + 70.0F
            && floatValue5 >= (floatValue11 + 4.0F + 4.0F) - 2.0F
            && floatValue5 <= (floatValue11 + 4.0F + 4.0F) + 4.0F + 2.0F) {
          float floatValue16 = (floatValue4 - floatValue9) / 70.0F;
          this.tertiaryAmount = computeAmount(floatValue16);
          this.count = 3;
          this.setColor();
          return true;
        } else {
          return true;
        }
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  @Override
  public boolean hasOverlay() {
    TextSettingWidget.ensureInitialized();
    return this.smoothStepAnimation.matchesStateAndTimestamp().floatValue() > 0.01F;
  }

  @Override
  public float preferredWidth() {
    FontFamily MONTSERRAT_MEDIUM = FontFamily.MONTSERRAT_MEDIUM;
    Object[] valueArray = new Object[1];
    valueArray[0] = this.colorSetting.getColor() & 16777215;
    float floatValue = MONTSERRAT_MEDIUM.width(String.format("#%06X", valueArray), 5.5F);
    return 6.0F
        + FontFamily.MONTSERRAT_MEDIUM.width(this.colorSetting.getString(), 6.5F)
        + 6.0F
        + 8.0F
        + 4.0F
        + floatValue
        + 10.0F
        + 8.0F;
  }

  private void computeAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    float floatValue6 = (floatValue3 + floatValue5 - 82.0F - 4.0F) + 6.0F;
    TextSettingWidget.ensureInitialized();
    if (this.count == 1) {
      float floatValue7 = (floatValue - floatValue6) / 70.0F;
      this.primaryAmount = computeAmount(floatValue7);
      floatValue7 = 1.0F - (floatValue2 - ((floatValue4 + 16.0F + 1.0F) + 6.0F)) / 50.0F;
      this.secondaryAmount = computeAmount(floatValue7);
    } else {
      if (this.count == 2) {
        float floatValue10 = (floatValue - floatValue6) / 70.0F;
        this.amount = computeAmount(floatValue10);
      } else {
        if (this.count == 3) {
          float floatValue11 = (floatValue - floatValue6) / 70.0F;
          this.tertiaryAmount = computeAmount(floatValue11);
        }
      }
    }
    this.setColor();
  }

  private void getColorForColorSetting() {
    this.overlayOpen = true;
    int color = this.colorSetting.getColor();
    float[] floatValues = new float[3];
    Color.RGBtoHSB(color >>> 16 & 0xFF, color >>> 8 & 0xFF, color & 0xFF, floatValues);
    this.amount = floatValues[0];
    this.primaryAmount = floatValues[1];
    this.secondaryAmount = floatValues[2];
    this.tertiaryAmount = ((color >>> 24 & 0xFF) / 255.0F);
    this.quaternaryAmount = this.amount;
    this.quinaryAmount = this.primaryAmount;
    this.senaryAmount = this.secondaryAmount;
    this.septenaryAmount = this.tertiaryAmount;
    this.octonaryAmount = 0.0F;
    this.nonaryAmount = 0.0F;
    this.updatedAtNanos = System.nanoTime();
    this.smoothStepAnimation.applyAnimation(AnimationDirection.FORWARDS);
    this.smoothStepAnimation.animationTimer.resetUpdatedAtMillis();
  }
}
