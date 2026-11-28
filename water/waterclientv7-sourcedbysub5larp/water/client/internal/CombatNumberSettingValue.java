package water.client.internal;

public final class CombatNumberSettingValue extends CombatSettingValue {
  private final double distance;
  private final double primaryDistance;
  private double secondaryDistance;
  private final double tertiaryDistance;
  private final double quaternaryDistance;

  public CombatNumberSettingValue(
      CharSequence text,
      double distance2,
      double primaryDistance2,
      double secondaryDistance2,
      double tertiaryDistance2) {
    super(text);
    this.distance = distance2;
    this.primaryDistance = primaryDistance2;
    this.secondaryDistance = secondaryDistance2;
    this.tertiaryDistance = tertiaryDistance2;
    this.quaternaryDistance = secondaryDistance2;
  }

  public double getSecondaryDistance() {
    return this.secondaryDistance;
  }

  public double getQuaternaryDistance() {
    return this.quaternaryDistance;
  }

  public double getTertiaryDistance() {
    return this.tertiaryDistance;
  }

  public double getDistance() {
    return this.distance;
  }

  public double getPrimaryDistance() {
    return this.primaryDistance;
  }

  public int getCount() {
    return (int) this.secondaryDistance;
  }

  public float getAmount() {
    return (float) this.secondaryDistance;
  }

  public long getTimestamp() {
    return (long) this.secondaryDistance;
  }

  public void updateSecondaryDistance(double fly) {
    double doubleValue = 1.0 / this.tertiaryDistance;
    this.secondaryDistance =
        (Math.round(Math.max(this.distance, Math.min(this.primaryDistance, fly)) * doubleValue)
            / doubleValue);
  }

  public CombatNumberSettingValue getDescription(CharSequence description) {
    super.setDescription(description);
    return this;
  }
}
