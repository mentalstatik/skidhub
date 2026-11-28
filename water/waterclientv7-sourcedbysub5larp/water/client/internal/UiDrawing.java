package water.client.internal;

import java.awt.Color;

public final class UiDrawing {
  private boolean enabled;
  private float amount;
  private float rainGradient;
  private float primaryAmount;
  private long updatedAtNanos;
  private boolean primaryEnabled;
  private float x;
  private float secondaryAmount;
  private float tertiaryAmount;
  private float quaternaryAmount;
  private float quinaryAmount;
  private float senaryAmount;

  public UiDrawing() {
    this.updatedAtNanos = System.nanoTime();
  }

  private static float max(float floatValue, float rainGradient2, float floatValue2) {
    return Math.max(rainGradient2, Math.min(floatValue2, floatValue));
  }

  public void resetEnabled() {
    this.enabled = false;
  }

  public float getRGB(
      float x2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    long updatedAtNanos2 = System.nanoTime();
    float floatValue6 = Math.min(0.1F, (float) (updatedAtNanos2 - this.updatedAtNanos) / 1.0E9F);
    LegacyClickGuiScreen.ensureInitialized();
    this.updatedAtNanos = updatedAtNanos2;
    float floatValue7 = Math.max(0.0F, floatValue3 - 338.0F);
    this.primaryEnabled = (floatValue7 > 0.5F);
    if (!this.primaryEnabled) {
      this.enabled = false;
      float floatValue8 = 0.0F - this.rainGradient;
      this.rainGradient = (this.rainGradient + floatValue8 * this.computeAmount(floatValue6));
      floatValue8 = 0.0F - this.primaryAmount;
      this.primaryAmount = (this.primaryAmount + floatValue8 * this.computeAmount(floatValue6));
      return floatValue4;
    }
    float height = floatValue2 / 1.0F;
    float rainGradient3 = floatValue + (floatValue2 - height) * 0.5F;
    float height2 = Math.max(12.0F, height * (338.0F / floatValue3));
    float floatValue9 = Math.max(1.0F, height - height2);
    if (this.enabled) {
      float windowForMouse = DragCoordinates.getWindowForMouse();
      windowForMouse -= this.amount;
      float floatValue11 = max(windowForMouse, rainGradient3, (rainGradient3 + floatValue9));
      floatValue4 = (floatValue11 - rainGradient3) / floatValue9 * floatValue7;
    }
    floatValue4 = max(floatValue4, 0.0F, floatValue7);
    float y = rainGradient3 + floatValue9 * (floatValue4 / floatValue7);
    float window = DragCoordinates.getWindow();
    float windowForMouse2 = DragCoordinates.getWindowForMouse();
    boolean flag =
        window >= x2 - 4.0F
            && window <= x2 + 1.5F + 4.0F
            && windowForMouse2 >= y - 2.0F
            && windowForMouse2 <= y + height2 + 2.0F;
    float floatValue13 = flag ? 1.0F : 0.0F;
    floatValue13 -= this.rainGradient;
    this.rainGradient = (this.rainGradient + floatValue13 * this.computeAmount(floatValue6));
    floatValue13 = this.enabled ? 1.0F : 0.0F;
    floatValue13 -= this.primaryAmount;
    this.primaryAmount = (this.primaryAmount + floatValue13 * this.computeAmount(floatValue6));
    float floatValue14 = Math.max(this.rainGradient, this.primaryAmount);
    int intValue = max(((20.0F + 18.0F * floatValue14) * floatValue5));
    Render2D.applyRender2DWithAmountAmountAmount(
        x2, rainGradient3, 1.5F, height, 0.75F, new Color(255, 255, 255, intValue).getRGB());
    ClickGuiPrimitives.applyClickGuiPrimitives(
        x2, y, 1.5F, height2, 0.75F, ((160.0F + 95.0F * floatValue14) * floatValue5));
    this.x = x2;
    this.secondaryAmount = rainGradient3;
    this.tertiaryAmount = height;
    this.quaternaryAmount = y;
    this.quinaryAmount = height2;
    this.senaryAmount = 1.5F;
    return floatValue4;
  }

  public boolean isPrimaryEnabled() {
    return this.primaryEnabled;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public boolean matchesAmount(float floatValue, float floatValue2) {
    LegacyClickGuiScreen.ensureInitialized();
    if (!this.primaryEnabled) {
      return false;
    }
    if (!(floatValue < this.x - 4.0F)) {
      if (!(floatValue > this.x + this.senaryAmount + 4.0F)) {
        if (floatValue2 >= this.quaternaryAmount - 2.0F) {
          if (floatValue2 <= this.quaternaryAmount + this.quinaryAmount + 2.0F) {
            this.enabled = true;
            this.amount = (floatValue2 - this.quaternaryAmount);
            return true;
          }
        }
        if (floatValue2 >= this.secondaryAmount) {
          if (floatValue2 <= this.secondaryAmount + this.tertiaryAmount) {
            this.enabled = true;
            this.amount = (this.quinaryAmount * 0.5F);
            return true;
          }
        }
        return false;
      }
    }
    return false;
  }

  private static int max(float floatValue) {
    return Math.max(0, Math.min(255, Math.round(floatValue)));
  }

  private float computeAmount(float floatValue) {
    return 1.0F - (float) Math.exp(-floatValue * 16.0F);
  }
}
