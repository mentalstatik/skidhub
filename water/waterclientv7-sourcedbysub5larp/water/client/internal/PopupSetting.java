package water.client.internal;

import java.util.function.Supplier;

public class PopupSetting extends LegacySetting {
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
  private float denaryAmount;
  private float additionalAmountAmount;
  private boolean enabled;
  private boolean primaryEnabled;
  private boolean secondaryEnabled;
  private float popupOffset;
  private final PopupAnimation popupAnimation = new PopupAnimation();

  public PopupSetting(String text, float amount2, float primaryAmount2) {
    super(text);
    this.amount = amount2;
    this.primaryAmount = primaryAmount2;
    this.nonaryAmount = amount2;
    this.denaryAmount = primaryAmount2;
  }

  public PopupSetting(String text, float amount2, float primaryAmount2, float secondaryAmount2) {
    super(text);
    this.amount = amount2;
    this.primaryAmount = primaryAmount2;
    this.secondaryAmount = secondaryAmount2;
    this.nonaryAmount = amount2;
    this.denaryAmount = primaryAmount2;
    this.additionalAmountAmount = secondaryAmount2;
  }

  public PopupSetting getUpdateAmount(float floatValue, float floatValue2) {
    this.updateAmount(floatValue);
    this.updatePrimaryAmount(floatValue2);
    return this;
  }

  public PopupSetting computePopupSetting(Supplier<Boolean> supplier) {
    this.setBooleanValues(supplier);
    return this;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public boolean isPrimaryEnabled() {
    return this.primaryEnabled;
  }

  public boolean isSecondaryEnabled() {
    return this.secondaryEnabled;
  }

  public float getAmount() {
    return this.amount;
  }

  public void updateAmount(float amount2) {
    this.amount = amount2;
    this.applyLegacySetting();
  }

  public float getPrimaryAmount() {
    return this.primaryAmount;
  }

  public void updatePrimaryAmount(float primaryAmount2) {
    this.primaryAmount = primaryAmount2;
    this.applyLegacySetting();
  }

  public float getSecondaryAmount() {
    return this.secondaryAmount;
  }

  public void updateSecondaryAmount(float secondaryAmount2) {
    this.secondaryAmount = secondaryAmount2;
    this.applyLegacySetting();
  }

  public float getTertiaryAmount() {
    return this.tertiaryAmount;
  }

  public void setTertiaryAmount(float tertiaryAmount2) {
    this.tertiaryAmount = tertiaryAmount2;
  }

  public float getQuaternaryAmount() {
    return this.quaternaryAmount;
  }

  public void setQuaternaryAmount(float quaternaryAmount2) {
    this.quaternaryAmount = quaternaryAmount2;
  }

  public float getQuinaryAmount() {
    return this.quinaryAmount;
  }

  public void setQuinaryAmount(float quinaryAmount2) {
    this.quinaryAmount = quinaryAmount2;
  }

  public float getSenaryAmount() {
    return this.senaryAmount;
  }

  public void setSenaryAmount(float senaryAmount2) {
    this.senaryAmount = senaryAmount2;
  }

  public float getSeptenaryAmount() {
    return this.septenaryAmount;
  }

  public void setSeptenaryAmount(float septenaryAmount2) {
    this.septenaryAmount = septenaryAmount2;
  }

  public float getOctonaryAmount() {
    return this.octonaryAmount;
  }

  public void setOctonaryAmount(float octonaryAmount2) {
    this.octonaryAmount = octonaryAmount2;
  }

  public float getNonaryAmount() {
    return this.nonaryAmount;
  }

  public float getDenaryAmount() {
    return this.denaryAmount;
  }

  public float getAdditionalAmountAmount() {
    return this.additionalAmountAmount;
  }

  public float getPopupOffset() {
    return this.popupOffset;
  }

  public void setPopupOffset(float popupOffset2) {
    this.popupOffset = popupOffset2;
  }

  public PopupAnimation getPopupAnimation() {
    return this.popupAnimation;
  }
}
