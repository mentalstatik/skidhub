package water.client.internal;

record GlyphQuad(
    float x0,
    float y0,
    float x1,
    float y1,
    float x2,
    float y2,
    float x3,
    float y3,
    float u0,
    float v0,
    float u1,
    float v1,
    int colorTopLeft,
    int colorTopRight,
    int colorBottomRight,
    int colorBottomLeft) {
  public float x0() {
    return this.x0;
  }

  public float y0() {
    return this.y0;
  }

  public float x1() {
    return this.x1;
  }

  public float y1() {
    return this.y1;
  }

  public float x2() {
    return this.x2;
  }

  public float y2() {
    return this.y2;
  }

  public float x3() {
    return this.x3;
  }

  public float y3() {
    return this.y3;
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

  public int colorTopLeft() {
    return this.colorTopLeft;
  }

  public int colorTopRight() {
    return this.colorTopRight;
  }

  public int colorBottomRight() {
    return this.colorBottomRight;
  }

  public int colorBottomLeft() {
    return this.colorBottomLeft;
  }
}
