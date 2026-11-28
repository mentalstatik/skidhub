package water.client.internal;

record AtlasGlyph(
    FontAtlasPage page,
    float u0,
    float v0,
    float u1,
    float v1,
    float xOffset,
    float yOffset,
    float width,
    float height,
    float advance) {
  static AtlasGlyph computeAtlasGlyph(float advance2) {
    return new AtlasGlyph(null, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, advance2);
  }

  AtlasGlyph withAdvance(float advance2) {
    return new AtlasGlyph(
        this.page,
        this.u0,
        this.v0,
        this.u1,
        this.v1,
        this.xOffset,
        this.yOffset,
        this.width,
        this.height,
        advance2);
  }

  boolean drawable() {
    FontRenderer.ensureInitialized();
    if (this.page != null) {
      if (this.width > 0.0F) {
        if (this.height > 0.0F) {
          return true;
        }
      }
    }
    return false;
  }

  public FontAtlasPage page() {
    return this.page;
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

  public float xOffset() {
    return this.xOffset;
  }

  public float yOffset() {
    return this.yOffset;
  }

  public float width() {
    return this.width;
  }

  public float height() {
    return this.height;
  }

  public float advance() {
    return this.advance;
  }
}
