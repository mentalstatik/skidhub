package water.client.internal;

public class CapeRotation {
  public float amount;
  public float primaryAmount;

  public CapeRotation(float amount2, float primaryAmount2) {
    this.amount = amount2;
    this.primaryAmount = primaryAmount2;
  }

  public CapeRotation() {
    this(0.0F, 0.0F);
  }

  public CapeRotation computeAmount(float floatValue) {
    float amount2 = this.amount;
    float primaryAmount2 = this.primaryAmount;
    float floatValue2 = (float) Math.toRadians(floatValue);
    this.amount =
        CapeMathUtils.computeAmountWithAmount(floatValue2) * amount2
            - CapeMathUtils.computeAmount(floatValue2) * primaryAmount2;
    this.primaryAmount =
        CapeMathUtils.computeAmount(floatValue2) * amount2
            + CapeMathUtils.computeAmountWithAmount(floatValue2) * primaryAmount2;
    return this;
  }
}
