package water.client.internal;

import water.client.module.FeatureModule;

public record TextCommand(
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
    boolean fadeLeft,
    boolean fadeRight,
    float fadeLeftX,
    float fadeRightX,
    float fadeWidth,
    float fadeLeftStrength,
    float fadeRightStrength,
    boolean snapOrigin) {
  public TextCommand(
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
        false,
        false,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        true);
  }

  public TextCommand(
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

  public TextCommand(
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
      boolean fadeLeft,
      boolean fadeRight,
      float fadeLeftX,
      float fadeRightX,
      float fadeWidth,
      float fadeLeftStrength,
      float fadeRightStrength,
      boolean snapOrigin) {
    FontRenderer.ensureInitialized();
    this.fontName = fontName;
    this.text = text;
    this.x = x;
    this.y = y;
    this.size = size;
    this.colorTopLeft = colorTopLeft;
    this.colorTopRight = colorTopRight;
    this.colorBottomRight = colorBottomRight;
    this.colorBottomLeft = colorBottomLeft;
    this.rotationDegrees = rotationDegrees;
    this.rotationOriginX = rotationOriginX;
    this.rotationOriginY = rotationOriginY;
    this.fadeLeft = fadeLeft;
    this.fadeRight = fadeRight;
    this.fadeLeftX = fadeLeftX;
    this.fadeRightX = fadeRightX;
    this.fadeWidth = fadeWidth;
    this.fadeLeftStrength = fadeLeftStrength;
    this.fadeRightStrength = fadeRightStrength;
    this.snapOrigin = snapOrigin;
    FeatureModule.ensureInitialized();
  }

  public boolean visible() {
    FontRenderer.ensureInitialized();
    if (this.text != null) {
      if (!this.text.isEmpty()) {
        if (this.size > 0.0F) {
          int intValue = this.colorTopLeft | this.colorTopRight;
          intValue |= this.colorBottomRight;
          if (((intValue | this.colorBottomLeft) >>> 24 & 0xFF) > 0) {
            return true;
          }
        }
      }
    }
    return false;
  }

  private static float max(float floatValue) {
    return Math.max(0.0F, Math.min(1.0F, floatValue));
  }

  public TextCommand withHorizontalFade(
      float fadeLeftX2, float fadeRightX2, float fadeWidth2, boolean flag, boolean flag2) {
    return this.withHorizontalFade(
        fadeLeftX2, fadeRightX2, fadeWidth2, flag ? 1.0F : 0.0F, flag2 ? 1.0F : 0.0F);
  }

  public TextCommand withHorizontalFade(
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
    float fadeRightStrength2 = max(floatValue2);
    return new TextCommand(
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
        (floatValue > 0.001F),
        (floatValue2 > 0.001F),
        fadeLeftX2,
        fadeRightX2,
        fadeWidth2,
        fadeLeftStrength2,
        fadeRightStrength2,
        this.snapOrigin);
  }

  public boolean hasHorizontalFade() {
    FontRenderer.ensureInitialized();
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

  public TextCommand withoutPixelSnap() {
    return new TextCommand(
        this.fontName,
        this.text,
        this.x,
        this.y,
        this.size,
        this.colorTopLeft,
        this.colorTopRight,
        this.colorBottomRight,
        this.colorBottomLeft,
        this.rotationDegrees,
        this.rotationOriginX,
        this.rotationOriginY,
        this.fadeLeft,
        this.fadeRight,
        this.fadeLeftX,
        this.fadeRightX,
        this.fadeWidth,
        this.fadeLeftStrength,
        this.fadeRightStrength,
        false);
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

  public boolean fadeLeft() {
    return this.fadeLeft;
  }

  public boolean fadeRight() {
    return this.fadeRight;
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

  public boolean snapOrigin() {
    return this.snapOrigin;
  }
}
