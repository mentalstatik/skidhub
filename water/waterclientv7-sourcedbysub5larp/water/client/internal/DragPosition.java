package water.client.internal;

import water.client.legacy.module.InterfaceModule;

public final class DragPosition {
  private float amount;
  private float primaryAmount;
  private float secondaryAmount;
  private float tertiaryAmount;
  private float quaternaryAmount;
  private float quinaryAmount;
  private float senaryAmount;
  private float septenaryAmount;
  private boolean enabled;
  private boolean primaryEnabled;
  private float octonaryAmount;
  private float nonaryAmount;
  private float denaryAmount;
  private float additionalAmountAmount;
  private float smoothedPointerVelocity;
  private float previousPointerX;
  private long updatedAtNanos;
  private boolean secondaryEnabled;
  private float cachedRenderX;
  private float cachedRenderY;
  private boolean tertiaryEnabled;
  private final DragSpring dragSpring;
  private DragSpring primaryDragSpring;
  private DragSpring secondaryDragSpring;
  private DragSpring tertiaryDragSpring;
  private DragSpring quaternaryDragSpring;
  private static final String elementCodec = "Обычный";

  public DragPosition(float amount2, float primaryAmount2) {
    this.octonaryAmount = Float.NaN;
    this.nonaryAmount = Float.NaN;
    this.dragSpring = new DragSpring(0.0F, 0.0F, 0.125F);
    this.amount = amount2;
    this.primaryAmount = primaryAmount2;
    this.secondaryAmount = amount2;
    this.tertiaryAmount = primaryAmount2;
  }

  public float getSenaryAmount() {
    return this.senaryAmount;
  }

  public float getSeptenaryAmount() {
    return this.septenaryAmount;
  }

  public void setPrimaryAmount() {
    DragCoordinates.ensureInitialized();
    if (this.enabled) {
      this.primaryEnabled = true;
      this.enabled = false;
      this.amount = this.senaryAmount;
      this.primaryAmount = this.septenaryAmount;
      this.secondaryAmount = this.senaryAmount;
      this.tertiaryAmount = this.septenaryAmount;
      this.resetPrimaryDragSpringForDragPosition();
      this.primaryDragSpring.setTarget(this.amount);
      this.secondaryDragSpring.setTarget(this.primaryAmount);
      this.tertiaryDragSpring.setTarget(this.amount);
      this.quaternaryDragSpring.setTarget(this.primaryAmount);
    }
  }

  public void setPrimaryAmountForPrimaryDragSpring() {
    DragCoordinates.ensureInitialized();
    if (this.enabled) {
      this.primaryEnabled = false;
      this.enabled = false;
      if (this.primaryDragSpring != null) {
        this.primaryDragSpring.setTarget(this.amount);
      }
      if (this.secondaryDragSpring != null) {
        this.secondaryDragSpring.setTarget(this.primaryAmount);
      }
    }
  }

  public float getDenaryAmount() {
    return this.denaryAmount;
  }

  void getResetPrimaryDragSpring() {
    DragCoordinates.ensureInitialized();
    if (!this.secondaryEnabled) {
      this.cachedRenderX = this.clampForPrimaryDragSpring();
      this.cachedRenderY = this.clampForSecondaryDragSpring();
      this.secondaryEnabled = true;
    }
  }

  public void updateAmount() {
    this.resetPrimaryDragSpringForDragPosition();
    this.primaryDragSpring.snapTo(this.amount);
    this.primaryDragSpring.setTarget(this.amount);
    this.secondaryDragSpring.snapTo(this.primaryAmount);
    this.secondaryDragSpring.setTarget(this.primaryAmount);
    this.tertiaryDragSpring.snapTo(this.amount);
    this.tertiaryDragSpring.setTarget(this.amount);
    this.quaternaryDragSpring.snapTo(this.primaryAmount);
    this.quaternaryDragSpring.setTarget(this.primaryAmount);
  }

  public void updateAmount(float floatValue, float floatValue2) {
    this.amount = DragCoordinates.max(this.secondaryAmount, floatValue);
    this.primaryAmount = DragCoordinates.maxWithAmountAmount(this.tertiaryAmount, floatValue2);
  }

  public void getAmount(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    DragCoordinates.ensureInitialized();
    float floatValue5 = this.clamp();
    if (!(floatValue5 <= 0.1F)) {
      DragHints.getAmount(this, floatValue, floatValue2, floatValue3, floatValue4, floatValue5);
    }
  }

  public void resetQuaternaryAmount() {
    DragCoordinates.ensureInitialized();
    if (this.enabled) {
      float quaternaryAmount2 = this.quaternaryAmount;
      this.quaternaryAmount = this.quinaryAmount;
      this.quinaryAmount = quaternaryAmount2;
    }
  }

  private void resetPrimaryDragSpringForDragPosition() {
    DragCoordinates.ensureInitialized();
    if (this.primaryDragSpring == null) {
      this.primaryDragSpring = new DragSpring(this.amount, this.amount, 0.08F);
    }
    if (this.secondaryDragSpring == null) {
      this.secondaryDragSpring = new DragSpring(this.primaryAmount, this.primaryAmount, 0.08F);
    }
    if (this.tertiaryDragSpring == null) {
      this.tertiaryDragSpring = new DragSpring(this.amount, this.amount, 0.1F);
    }
    if (this.quaternaryDragSpring == null) {
      this.quaternaryDragSpring = new DragSpring(this.primaryAmount, this.primaryAmount, 0.1F);
    }
  }

  private static float is() {
    DragCoordinates.ensureInitialized();
    InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
    if (instanceForINSTANCE == null
        || !instanceForINSTANCE.dragStyleSetting.is(elementCodec)
            && instanceForINSTANCE.dragJitterSetting.getValue()) {
      float floatValue = getAmountAndCurrentTimeMillis();
      float floatValue2 = floatValue > 0.5F ? 1.0F - floatValue : floatValue;
      float floatValue3 =
          floatValue2 < 0.5F
              ? 4.0F * floatValue2 * floatValue2 * floatValue2
              : (float) (1.0 - Math.pow(-2.0 * (floatValue2 * 2.0F) + 2.0, 3.0) / 2.0);
      return floatValue3 * floatValue3;
    } else {
      return 0.0F;
    }
  }

  float getOctonaryAmount() {
    return this.octonaryAmount;
  }

  public float clamp() {
    this.dragSpring.setBooleanTarget(this.enabled);
    return this.dragSpring.advance();
  }

  public void resetPrimaryDragSpring() {
    this.resetPrimaryDragSpringForDragPosition();
    this.tertiaryDragSpring.snapTo(this.amount);
    this.tertiaryDragSpring.setTarget(this.amount);
    this.quaternaryDragSpring.snapTo(this.primaryAmount);
    this.quaternaryDragSpring.setTarget(this.primaryAmount);
  }

  void setOctonaryAmount(float octonaryAmount2) {
    this.octonaryAmount = octonaryAmount2;
  }

  void setNonaryAmount(float nonaryAmount2) {
    this.nonaryAmount = nonaryAmount2;
  }

  private float clampForSecondaryDragSpring() {
    this.resetPrimaryDragSpringForDragPosition();
    DragCoordinates.ensureInitialized();
    float floatValue = this.secondaryDragSpring.advance();
    if (this.enabled) {
      float floatValue2 = is();
      floatValue += DragEasing.computeAmount(-2.0F * floatValue2, 2.0F * floatValue2);
    } else {
      this.secondaryDragSpring.setTarget(this.primaryAmount);
    }
    return floatValue;
  }

  float getNonaryAmount() {
    return this.nonaryAmount;
  }

  private float clampForPrimaryDragSpring() {
    this.resetPrimaryDragSpringForDragPosition();
    DragCoordinates.ensureInitialized();
    float floatValue = this.primaryDragSpring.advance();
    if (this.enabled) {
      float floatValue2 = is();
      floatValue += DragEasing.computeAmount(-2.0F * floatValue2, 2.0F * floatValue2);
    } else {
      this.primaryDragSpring.setTarget(this.amount);
    }
    return floatValue;
  }

  public static float getAmountAndCurrentTimeMillis() {
    return (float) (System.currentTimeMillis() % 500L) / 500.0F;
  }

  public void clamp(float previousPointerX2, boolean flag) {
    DragCoordinates.ensureInitialized();
    long updatedAtNanos2 = System.nanoTime();
    if (!flag) {
      this.denaryAmount = 0.0F;
      this.additionalAmountAmount = 0.0F;
      this.smoothedPointerVelocity = 0.0F;
      this.previousPointerX = previousPointerX2;
      this.updatedAtNanos = updatedAtNanos2;
    } else {
      if (this.updatedAtNanos == 0L) {
        this.previousPointerX = previousPointerX2;
        this.updatedAtNanos = updatedAtNanos2;
      } else {
        float floatValue =
            Math.clamp((float) (updatedAtNanos2 - this.updatedAtNanos) / 1.0E9F, 0.001F, 0.05F);
        float floatValue2;
        if (this.enabled) {
          floatValue2 = (previousPointerX2 - this.previousPointerX) / floatValue;
        } else {
          floatValue2 = 0.0F;
        }
        this.previousPointerX = previousPointerX2;
        this.updatedAtNanos = updatedAtNanos2;
        float floatValue4 = 1.0F - (float) Math.exp(-14.0F * floatValue);
        this.smoothedPointerVelocity =
            (this.smoothedPointerVelocity
                + (floatValue2 - this.smoothedPointerVelocity) * floatValue4);
        if (this.enabled) {
          floatValue2 = Math.clamp(this.smoothedPointerVelocity * 0.012F, -6.5F, 6.5F);
        } else {
          floatValue2 = 0.0F;
        }
        floatValue2 = (floatValue2 - this.denaryAmount) * 105.0F;
        float floatValue6 = floatValue2 - this.additionalAmountAmount * 16.0F;
        this.additionalAmountAmount = (this.additionalAmountAmount + floatValue6 * floatValue);
        this.denaryAmount =
            Math.clamp(this.denaryAmount + this.additionalAmountAmount * floatValue, -7.0F, 7.0F);
        if (!this.enabled) {
          if (Math.abs(this.denaryAmount) < 0.01F) {
            if (Math.abs(this.additionalAmountAmount) < 0.05F) {
              this.denaryAmount = 0.0F;
              this.additionalAmountAmount = 0.0F;
              this.smoothedPointerVelocity = 0.0F;
            }
          }
        }
      }
    }
  }

  public void updateAmount(float amount2) {
    this.amount = amount2;
    this.secondaryAmount = amount2;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public float getPrimaryAmount() {
    return this.primaryAmount;
  }

  void resetSecondaryEnabled() {
    this.secondaryEnabled = false;
  }

  public boolean matchesAmount(
      float previousPointerX2, float floatValue, float floatValue2, float floatValue3) {
    DragCoordinates.ensureInitialized();
    if (!this.matchesAmountWithAmountAmountAmount(
        previousPointerX2, floatValue, floatValue2, floatValue3)) {
      return false;
    }
    this.primaryEnabled = false;
    this.enabled = true;
    this.senaryAmount = this.amount;
    this.septenaryAmount = this.primaryAmount;
    this.quaternaryAmount = (previousPointerX2 - this.amount);
    this.quinaryAmount = (floatValue - this.primaryAmount);
    this.previousPointerX = previousPointerX2;
    this.updatedAtNanos = System.nanoTime();
    this.smoothedPointerVelocity = 0.0F;
    return true;
  }

  public float getRenderX() {
    DragCoordinates.ensureInitialized();
    if (this.secondaryEnabled) {
      return this.cachedRenderX;
    } else {
      return this.clampForPrimaryDragSpring();
    }
  }

  public float getRenderY() {
    DragCoordinates.ensureInitialized();
    if (this.secondaryEnabled) {
      return this.cachedRenderY;
    } else {
      return this.clampForSecondaryDragSpring();
    }
  }

  public float getAmount() {
    return this.amount;
  }

  public void updatePrimaryAmount(float primaryAmount2) {
    this.primaryAmount = primaryAmount2;
    this.tertiaryAmount = primaryAmount2;
  }

  public boolean matchesAmountWithAmountAmountAmount(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    DragCoordinates.ensureInitialized();
    if (floatValue > this.amount) {
      if (floatValue < this.amount + floatValue3) {
        if (floatValue2 > this.primaryAmount) {
          if (floatValue2 < this.primaryAmount + floatValue4) {
            return true;
          }
        }
      }
    }
    return false;
  }

  public void updatePrimaryAmountWithAmount(float floatValue) {
    this.primaryAmount = (this.primaryAmount + floatValue);
    this.tertiaryAmount = (this.tertiaryAmount + floatValue);
  }

  DragSpring getSecondaryDragSpring() {
    return this.secondaryDragSpring;
  }

  DragSpring getPrimaryDragSpring() {
    return this.primaryDragSpring;
  }

  DragSpring getTertiaryDragSpring() {
    return this.tertiaryDragSpring;
  }

  DragSpring getQuaternaryDragSpring() {
    return this.quaternaryDragSpring;
  }

  public boolean isPrimaryEnabled() {
    return this.primaryEnabled;
  }

  public void resetPrimaryDragSpring(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      boolean tertiaryEnabled2) {
    this.tertiaryEnabled = tertiaryEnabled2;
    DragCoordinates.ensureInitialized();
    this.dragSpring.setBooleanTarget(this.enabled);
    this.dragSpring.advance();
    this.dragSpring.resetResponse();
    this.resetPrimaryDragSpringForDragPosition();
    this.octonaryAmount = Float.NaN;
    this.nonaryAmount = Float.NaN;
    if (this.enabled) {
      this.amount = (floatValue - this.quaternaryAmount);
      this.primaryAmount = (floatValue2 - this.quinaryAmount);
      DragHints.getAmount(this, floatValue3, floatValue4);
      DragHints.initialize();
      this.secondaryAmount = this.amount;
      this.tertiaryAmount = this.primaryAmount;
      this.tertiaryDragSpring.setTarget(this.amount);
      this.quaternaryDragSpring.setTarget(this.primaryAmount);
      if (tertiaryEnabled2) {
        this.primaryDragSpring.setTarget(this.amount);
        this.secondaryDragSpring.setTarget(this.primaryAmount);
      }
    } else {
      this.primaryDragSpring.setTarget(this.amount);
      this.secondaryDragSpring.setTarget(this.primaryAmount);
    }
  }
}
