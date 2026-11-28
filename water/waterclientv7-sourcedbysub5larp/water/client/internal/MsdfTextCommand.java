package water.client.internal;

public record MsdfTextCommand(
    String fontName,
    String text,
    float x,
    float y,
    float size,
    int colorTopLeft,
    int colorTopRight,
    int colorBottomRight,
    int colorBottomLeft,
    float rotationDegrees,
    float rotationOriginX,
    float rotationOriginY,
    float fadeLeftX,
    float fadeRightX,
    float fadeWidth,
    float fadeLeftStrength,
    float fadeRightStrength) {
  public MsdfTextCommand(
      String fontName2,
      String text2,
      float x2,
      float y2,
      float size2,
      int colorTopLeft2,
      int colorTopRight2,
      int colorBottomRight2,
      int colorBottomLeft2) {
    this(
        fontName2,
        text2,
        x2,
        y2,
        size2,
        colorTopLeft2,
        colorTopRight2,
        colorBottomRight2,
        colorBottomLeft2,
        0.0F,
        x2,
        y2,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F);
  }

  public MsdfTextCommand(
      String fontName2,
      String text2,
      float x2,
      float y2,
      float size2,
      int colorTopLeft2,
      int colorTopRight2,
      int colorBottomRight2,
      int colorBottomLeft2,
      float rotationDegrees2,
      float rotationOriginX2,
      float rotationOriginY2) {
    this(
        fontName2,
        text2,
        x2,
        y2,
        size2,
        colorTopLeft2,
        colorTopRight2,
        colorBottomRight2,
        colorBottomLeft2,
        rotationDegrees2,
        rotationOriginX2,
        rotationOriginY2,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F);
  }

  public MsdfTextCommand(
      String fontName2,
      String text2,
      float x2,
      float y2,
      float size2,
      int colorTopLeft2,
      float rotationDegrees2,
      float rotationOriginX2,
      float rotationOriginY2) {
    this(
        fontName2,
        text2,
        x2,
        y2,
        size2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        rotationDegrees2,
        rotationOriginX2,
        rotationOriginY2,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F);
  }

  public MsdfTextCommand(
      String fontName2,
      String text2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int colorTopLeft2) {
    this(
        fontName2,
        text2,
        floatValue,
        floatValue2,
        floatValue3,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2);
  }

  public boolean visible() {
    MsdfTextRenderer.ensureInitialized();
    if (this.text != null) {
      if (!this.text.isEmpty()) {
        if (!(this.size <= 0.0F)) {
          int colorTopLeft2 = this.colorTopLeft;
          if (computeCount(colorTopLeft2) <= 0) {
            int colorTopRight2 = this.colorTopRight;
            if (computeCount(colorTopRight2) <= 0) {
              int colorBottomRight2 = this.colorBottomRight;
              if (computeCount(colorBottomRight2) <= 0) {
                int colorBottomLeft2 = this.colorBottomLeft;
                if (computeCount(colorBottomLeft2) <= 0) {
                  return false;
                }
              }
            }
          }
          return true;
        }
      }
    }
    return false;
  }

  private static int computeCount(int intValue) {
    return intValue >>> 24 & 0xFF;
  }

  private static float max(float floatValue) {
    return Math.max(0.0F, Math.min(1.0F, floatValue));
  }

  public MsdfTextCommand withHorizontalFade(
      float fadeLeftX2, float fadeRightX2, float fadeWidth2, float floatValue, float floatValue2) {
    String fontName2 = this.fontName;
    String text2 = this.text;
    float x2 = this.x;
    float y2 = this.y;
    float size2 = this.size;
    int colorTopLeft2 = this.colorTopLeft;
    int colorTopRight2 = this.colorTopRight;
    int colorBottomRight2 = this.colorBottomRight;
    int colorBottomLeft2 = this.colorBottomLeft;
    float rotationDegrees2 = this.rotationDegrees;
    float rotationOriginX2 = this.rotationOriginX;
    float rotationOriginY2 = this.rotationOriginY;
    float fadeLeftStrength2 = max(floatValue);
    return new MsdfTextCommand(
        fontName2,
        text2,
        x2,
        y2,
        size2,
        colorTopLeft2,
        colorTopRight2,
        colorBottomRight2,
        colorBottomLeft2,
        rotationDegrees2,
        rotationOriginX2,
        rotationOriginY2,
        fadeLeftX2,
        fadeRightX2,
        fadeWidth2,
        fadeLeftStrength2,
        max(floatValue2));
  }

  public boolean hasHorizontalFade() {
    MsdfTextRenderer.ensureInitialized();
    if (!(this.fadeLeftStrength > 0.001F)) {
      if (!(this.fadeRightStrength > 0.001F)) {
        return false;
      }
    }
    if (this.fadeWidth > 0.0F) {
      if (this.fadeRightX > this.fadeLeftX) {
        return true;
      }
    }
    return false;
  }

  public String fontName() {
    return this.fontName;
  }

  public String text() {
    return this.text;
  }

  public float x() {
    return this.x;
  }

  public float y() {
    return this.y;
  }

  public float size() {
    return this.size;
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

  public float rotationDegrees() {
    return this.rotationDegrees;
  }

  public float rotationOriginX() {
    return this.rotationOriginX;
  }

  public float rotationOriginY() {
    return this.rotationOriginY;
  }

  public float fadeLeftX() {
    return this.fadeLeftX;
  }

  public float fadeRightX() {
    return this.fadeRightX;
  }

  public float fadeWidth() {
    return this.fadeWidth;
  }

  public float fadeLeftStrength() {
    return this.fadeLeftStrength;
  }

  public float fadeRightStrength() {
    return this.fadeRightStrength;
  }
}
