package water.client.internal;

public final class AnimationFactory {
  private final SmoothStepAnimation smoothStepAnimation;
  private float amount;
  private float primaryAmount;
  private float secondaryAmount;
  private boolean enabled;

  public AnimationFactory(int intValue) {
    this.smoothStepAnimation =
        (SmoothStepAnimation) new SmoothStepAnimation().setCount(intValue).getAnimation();
    this.smoothStepAnimation.animationTimer.setUpdatedAtMillis(System.currentTimeMillis() - 10000L);
  }

  public float getUpdateEnabled(float primaryAmount2) {
    if (!this.enabled) {
      this.setUpdatedAtMillis(primaryAmount2);
      return this.secondaryAmount;
    }
    if (primaryAmount2 != this.primaryAmount) {
      this.amount = this.secondaryAmount;
      this.primaryAmount = primaryAmount2;
      this.smoothStepAnimation.resetUpdatedAtMillis();
    }
    float floatValue = this.primaryAmount - this.amount;
    this.secondaryAmount =
        (this.amount
            + floatValue * this.smoothStepAnimation.matchesStateAndTimestamp().floatValue());
    return this.secondaryAmount;
  }

  public float getSecondaryAmount() {
    return this.secondaryAmount;
  }

  public void setUpdatedAtMillis(float amount2) {
    this.enabled = true;
    this.amount = amount2;
    this.primaryAmount = amount2;
    this.secondaryAmount = amount2;
    this.smoothStepAnimation.animationTimer.setUpdatedAtMillis(System.currentTimeMillis() - 10000L);
  }
}
