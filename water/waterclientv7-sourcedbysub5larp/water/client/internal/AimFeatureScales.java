package water.client.internal;

public record AimFeatureScales(
    float yawDiffScale,
    float pitchDiffScale,
    float distScale,
    float speedScale,
    float dyawScale,
    float dpitchScale) {
  public static final AimFeatureScales INSTANCE =
      new AimFeatureScales(90.0F, 45.0F, 8.0F, 0.5F, 30.0F, 15.0F);

  public static AimFeatureScales computeAimFeatureScales(float[] floatValues) {
    NeuralAimModel.ensureInitialized();
    return floatValues != null && floatValues.length >= 6
        ? new AimFeatureScales(
            floatValues[0],
            floatValues[1],
            floatValues[2],
            floatValues[3],
            floatValues[4],
            floatValues[5])
        : INSTANCE;
  }

  public float yawDiffScale() {
    return this.yawDiffScale;
  }

  public float pitchDiffScale() {
    return this.pitchDiffScale;
  }

  public float distScale() {
    return this.distScale;
  }

  public float speedScale() {
    return this.speedScale;
  }

  public float dyawScale() {
    return this.dyawScale;
  }

  public float dpitchScale() {
    return this.dpitchScale;
  }
}
