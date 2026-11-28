package water.client.internal;

public final class RippleCommandBuilder {
  public final float x;
  public final float y;
  public final float amount;
  public final float primaryAmount;
  public final float intensity;
  public final float intensityAmount;
  public final float primaryIntensity;
  public final float secondaryIntensity;
  public final float tertiaryIntensity;
  public final float quaternaryIntensity;
  public final float quinaryIntensity;
  public final float senaryIntensity;
  public final float septenaryIntensity;
  public final int count;
  public final int primaryCount;
  public final boolean enabled;

  public RippleCommandBuilder(
      float x2,
      float y2,
      float amount2,
      float primaryAmount2,
      float intensity2,
      float intensity3,
      float intensity4,
      float intensity5,
      float intensity6,
      float intensity7,
      float intensity8,
      float intensity9,
      float intensity10,
      int count2,
      int primaryCount2,
      boolean enabled2) {
    this.x = x2;
    this.y = y2;
    this.amount = amount2;
    RippleRenderer.ensureInitialized();
    this.primaryAmount = primaryAmount2;
    this.intensity = intensity2;
    this.intensityAmount = intensity3;
    this.primaryIntensity = intensity4;
    this.secondaryIntensity = intensity5;
    this.tertiaryIntensity = intensity6;
    this.quaternaryIntensity = intensity7;
    this.quinaryIntensity = intensity8;
    this.senaryIntensity = intensity9;
    this.septenaryIntensity = intensity10;
    this.count = count2;
    this.primaryCount = primaryCount2;
    this.enabled = enabled2;
  }

  public RippleCommandBuilder(
      float x2,
      float y2,
      float floatValue,
      float floatValue2,
      float intensity2,
      float intensity3,
      float intensity4,
      float intensity5,
      float intensity6,
      float intensity7,
      int intValue,
      int intValue2) {
    this(
        x2,
        y2,
        floatValue,
        floatValue2,
        intensity2,
        intensity2,
        intensity2,
        intensity2,
        intensity3,
        intensity4,
        intensity5,
        intensity6,
        intensity7,
        intValue,
        intValue2,
        false);
  }
}
