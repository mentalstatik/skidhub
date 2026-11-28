package water.client.internal;

record PositionedGlyph(
    FontAtlasPage page,
    float x0,
    float y0,
    float x1,
    float y1,
    float u0,
    float v0,
    float u1,
    float v1) {
  public FontAtlasPage page() {
    return this.page;
  }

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
