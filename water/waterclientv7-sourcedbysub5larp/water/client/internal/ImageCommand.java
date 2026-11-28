package water.client.internal;

public record ImageCommand(
    String texture,
    float x,
    float y,
    float size,
    float radiusTL,
    float radiusTR,
    float radiusBR,
    float radiusBL,
    float smoothness,
    int colorTopLeft,
    int colorTopRight,
    int colorBottomRight,
    int colorBottomLeft,
    float u0,
    float v0,
    float u1,
    float v1,
    float rotationDegrees,
    float rotationOriginX,
    float rotationOriginY,
    float explicitWidth,
    float explicitHeight,
    boolean nearest) {
  public ImageCommand(
      String texture2,
      float x2,
      float y2,
      float floatValue,
      float floatValue2,
      float radiusTL2,
      int colorTopLeft2) {
    this(
        texture2,
        x2,
        y2,
        0.0F,
        radiusTL2,
        radiusTL2,
        radiusTL2,
        radiusTL2,
        0.0F,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        0.0F,
        0.0F,
        1.0F,
        1.0F,
        0.0F,
        0.0F,
        0.0F,
        Math.max(0.0F, floatValue),
        Math.max(0.0F, floatValue2),
        false);
  }

  public ImageCommand(
      String texture2,
      float x2,
      float y2,
      float size2,
      float radiusTL2,
      float radiusTR2,
      float radiusBR2,
      float radiusBL2,
      int colorTopLeft2,
      int colorTopRight2,
      int colorBottomRight2,
      int colorBottomLeft2) {
    this(
        texture2,
        x2,
        y2,
        size2,
        radiusTL2,
        radiusTR2,
        radiusBR2,
        radiusBL2,
        0.0F,
        colorTopLeft2,
        colorTopRight2,
        colorBottomRight2,
        colorBottomLeft2,
        0.0F,
        0.0F,
        1.0F,
        1.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        false);
  }

  public ImageCommand(String texture2, float x2, float y2, float size2, float radiusTL2) {
    this(
        texture2, x2, y2, size2, radiusTL2, radiusTL2, radiusTL2, radiusTL2, 0.0F, -1, -1, -1, -1,
        0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, false);
  }

  public ImageCommand(
      String texture2, float x2, float y2, float size2, float radiusTL2, int colorTopLeft2) {
    this(
        texture2,
        x2,
        y2,
        size2,
        radiusTL2,
        radiusTL2,
        radiusTL2,
        radiusTL2,
        0.0F,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        0.0F,
        0.0F,
        1.0F,
        1.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        false);
  }

  public ImageCommand(
      String texture2,
      float x2,
      float y2,
      float size2,
      float radiusTL2,
      int colorTopLeft2,
      int colorTopRight2,
      int colorBottomRight2,
      int colorBottomLeft2) {
    this(
        texture2,
        x2,
        y2,
        size2,
        radiusTL2,
        radiusTL2,
        radiusTL2,
        radiusTL2,
        0.0F,
        colorTopLeft2,
        colorTopRight2,
        colorBottomRight2,
        colorBottomLeft2,
        0.0F,
        0.0F,
        1.0F,
        1.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        false);
  }

  public ImageCommand(
      String texture,
      float x,
      float y,
      float size,
      float radiusTL,
      float radiusTR,
      float radiusBR,
      float radiusBL,
      float smoothness,
      int colorTopLeft,
      int colorTopRight,
      int colorBottomRight,
      int colorBottomLeft,
      float u0,
      float v0,
      float u1,
      float v1,
      float rotationDegrees,
      float rotationOriginX,
      float rotationOriginY,
      float explicitWidth,
      float explicitHeight,
      boolean nearest) {
    this.texture = texture;
    this.x = x;
    this.y = y;
    this.size = size;
    this.radiusTL = radiusTL;
    this.radiusTR = radiusTR;
    this.radiusBR = radiusBR;
    this.radiusBL = radiusBL;
    this.smoothness = smoothness;
    ImageRenderer.ensureInitialized();
    this.colorTopLeft = colorTopLeft;
    this.colorTopRight = colorTopRight;
    this.colorBottomRight = colorBottomRight;
    this.colorBottomLeft = colorBottomLeft;
    this.u0 = u0;
    this.v0 = v0;
    this.u1 = u1;
    this.v1 = v1;
    this.rotationDegrees = rotationDegrees;
    this.rotationOriginX = rotationOriginX;
    this.rotationOriginY = rotationOriginY;
    this.explicitWidth = explicitWidth;
    this.explicitHeight = explicitHeight;
    this.nearest = nearest;
  }

  public boolean visible() {
    ImageRenderer.ensureInitialized();
    if (this.texture != null) {
      if (!this.texture.isBlank()) {
        if (!(this.size > 0.0F)) {
          if (!(this.explicitWidth > 0.0F)) {
            return false;
          }
          if (!(this.explicitHeight > 0.0F)) {
            return false;
          }
        }
        int colorTopLeft2 = this.colorTopLeft;
        if (computeCount(colorTopLeft2) > 0) {
          return true;
        }
        int colorTopRight2 = this.colorTopRight;
        if (computeCount(colorTopRight2) > 0) {
          return true;
        }
        int colorBottomRight2 = this.colorBottomRight;
        if (computeCount(colorBottomRight2) > 0) {
          return true;
        }
        int colorBottomLeft2 = this.colorBottomLeft;
        if (computeCount(colorBottomLeft2) > 0) {
          return true;
        }
      }
    }
    return false;
  }

  private static int computeCount(int intValue) {
    return intValue >>> 24 & 0xFF;
  }

  public ImageCommand withSmoothness(float smoothness2) {
    return new ImageCommand(
        this.texture,
        this.x,
        this.y,
        this.size,
        this.radiusTL,
        this.radiusTR,
        this.radiusBR,
        this.radiusBL,
        smoothness2,
        this.colorTopLeft,
        this.colorTopRight,
        this.colorBottomRight,
        this.colorBottomLeft,
        this.u0,
        this.v0,
        this.u1,
        this.v1,
        this.rotationDegrees,
        this.rotationOriginX,
        this.rotationOriginY,
        this.explicitWidth,
        this.explicitHeight,
        this.nearest);
  }

  public ImageCommand withNearest() {
    ImageRenderer.ensureInitialized();
    if (this.nearest) {
      return this;
    }
    return new ImageCommand(
        this.texture,
        this.x,
        this.y,
        this.size,
        this.radiusTL,
        this.radiusTR,
        this.radiusBR,
        this.radiusBL,
        this.smoothness,
        this.colorTopLeft,
        this.colorTopRight,
        this.colorBottomRight,
        this.colorBottomLeft,
        this.u0,
        this.v0,
        this.u1,
        this.v1,
        this.rotationDegrees,
        this.rotationOriginX,
        this.rotationOriginY,
        this.explicitWidth,
        this.explicitHeight,
        true);
  }

  public ImageCommand withRotation(
      float rotationDegrees2, float rotationOriginX2, float rotationOriginY2) {
    return new ImageCommand(
        this.texture,
        this.x,
        this.y,
        this.size,
        this.radiusTL,
        this.radiusTR,
        this.radiusBR,
        this.radiusBL,
        this.smoothness,
        this.colorTopLeft,
        this.colorTopRight,
        this.colorBottomRight,
        this.colorBottomLeft,
        this.u0,
        this.v0,
        this.u1,
        this.v1,
        rotationDegrees2,
        rotationOriginX2,
        rotationOriginY2,
        this.explicitWidth,
        this.explicitHeight,
        this.nearest);
  }

  public ImageCommand withUv(float u02, float v02, float u12, float v12) {
    return new ImageCommand(
        this.texture,
        this.x,
        this.y,
        this.size,
        this.radiusTL,
        this.radiusTR,
        this.radiusBR,
        this.radiusBL,
        this.smoothness,
        this.colorTopLeft,
        this.colorTopRight,
        this.colorBottomRight,
        this.colorBottomLeft,
        u02,
        v02,
        u12,
        v12,
        this.rotationDegrees,
        this.rotationOriginX,
        this.rotationOriginY,
        this.explicitWidth,
        this.explicitHeight,
        this.nearest);
  }

  public ImageCommand withColors(int... intValues) {
    ImageRenderer.ensureInitialized();
    if (intValues != null && intValues.length != 0) {
      if (intValues.length == 1) {
        int colorTopLeft2 = intValues[0];
        int colorBottomLeft2;
        int colorBottomRight2 = colorBottomLeft2 = intValues[0];
        int colorTopRight2 = intValues[0];
        return this.withColors(colorTopLeft2, colorTopRight2, colorBottomRight2, colorBottomLeft2);
      } else if (intValues.length == 2) {
        int colorTopLeft3 = intValues[0];
        int colorTopRight3 = intValues[1];
        int colorBottomRight3 = intValues[1];
        int colorBottomLeft3 = intValues[0];
        return this.withColors(colorTopLeft3, colorTopRight3, colorBottomRight3, colorBottomLeft3);
      } else if (intValues.length == 3) {
        int colorTopLeft4 = intValues[0];
        int colorTopRight4 = intValues[1];
        int colorBottomRight4 = intValues[2];
        int colorBottomLeft4 = intValues[0];
        return this.withColors(colorTopLeft4, colorTopRight4, colorBottomRight4, colorBottomLeft4);
      } else {
        int colorTopLeft5 = intValues[0];
        int colorTopRight5 = intValues[1];
        int colorBottomRight5 = intValues[2];
        int colorBottomLeft5 = intValues[3];
        return this.withColors(colorTopLeft5, colorTopRight5, colorBottomRight5, colorBottomLeft5);
      }
    } else {
      return this;
    }
  }

  private ImageCommand withColors(
      int colorTopLeft2, int colorTopRight2, int colorBottomRight2, int colorBottomLeft2) {
    return new ImageCommand(
        this.texture,
        this.x,
        this.y,
        this.size,
        this.radiusTL,
        this.radiusTR,
        this.radiusBR,
        this.radiusBL,
        this.smoothness,
        colorTopLeft2,
        colorTopRight2,
        colorBottomRight2,
        colorBottomLeft2,
        this.u0,
        this.v0,
        this.u1,
        this.v1,
        this.rotationDegrees,
        this.rotationOriginX,
        this.rotationOriginY,
        this.explicitWidth,
        this.explicitHeight,
        this.nearest);
  }

  public float radius() {
    return this.radiusTL;
  }

  public String texture() {
    return this.texture;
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

  public float radiusTL() {
    return this.radiusTL;
  }

  public float radiusTR() {
    return this.radiusTR;
  }

  public float radiusBR() {
    return this.radiusBR;
  }

  public float radiusBL() {
    return this.radiusBL;
  }

  public float smoothness() {
    return this.smoothness;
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

  public float rotationDegrees() {
    return this.rotationDegrees;
  }

  public float rotationOriginX() {
    return this.rotationOriginX;
  }

  public float rotationOriginY() {
    return this.rotationOriginY;
  }

  public float explicitWidth() {
    return this.explicitWidth;
  }

  public float explicitHeight() {
    return this.explicitHeight;
  }

  public boolean nearest() {
    return this.nearest;
  }
}
