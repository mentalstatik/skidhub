package water.client.internal;

public record OutlineColorRange(
    float startDegrees,
    float endDegrees,
    int color,
    int colorEnd,
    float blendStartDegrees,
    float blendEndDegrees) {
  public static OutlineColorRange computeOutlineColorRange(
      float startDegrees2, float endDegrees2, int color2) {
    return new OutlineColorRange(startDegrees2, endDegrees2, color2, color2, 14.0F, 14.0F);
  }

  public static OutlineColorRange computeOutlineColorRange(
      float startDegrees2,
      float endDegrees2,
      int color2,
      int colorEnd2,
      float blendStartDegrees2,
      float blendEndDegrees2) {
    return new OutlineColorRange(
        startDegrees2, endDegrees2, color2, colorEnd2, blendStartDegrees2, blendEndDegrees2);
  }

  public float startDegrees() {
    return this.startDegrees;
  }

  public float endDegrees() {
    return this.endDegrees;
  }

  public int color() {
    return this.color;
  }

  public int colorEnd() {
    return this.colorEnd;
  }

  public float blendStartDegrees() {
    return this.blendStartDegrees;
  }

  public float blendEndDegrees() {
    return this.blendEndDegrees;
  }
}
