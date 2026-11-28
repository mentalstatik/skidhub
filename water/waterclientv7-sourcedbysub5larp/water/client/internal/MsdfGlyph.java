package water.client.internal;

record MsdfGlyph(
    boolean drawable,
    float advance,
    float planeLeft,
    float planeTop,
    float planeRight,
    float planeBottom,
    float u0,
    float v0,
    float u1,
    float v1) {
  static MsdfGlyph computeMsdfGlyph(float advance2) {
    return new MsdfGlyph(false, advance2, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
  }

  public boolean drawable() {
    return this.drawable;
  }

  public float advance() {
    return this.advance;
  }

  public float planeLeft() {
    return this.planeLeft;
  }

  public float planeTop() {
    return this.planeTop;
  }

  public float planeRight() {
    return this.planeRight;
  }

  public float planeBottom() {
    return this.planeBottom;
  }

  public float u0() {
    return this.u0;
  }

  public float v0() {
    return this.v0;
  }

  public float u1() {
    return this.u1;
  }

  public float v1() {
    return this.v1;
  }
}
