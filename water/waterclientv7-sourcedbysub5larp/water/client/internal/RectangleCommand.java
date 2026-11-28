package water.client.internal;

import net.minecraft.client.gui.DrawContext;
import water.client.module.FeatureModule;

public record RectangleCommand(
    float x,
    float y,
    float width,
    float height,
    float radiusTopLeft,
    float radiusTopRight,
    float radiusBottomRight,
    float radiusBottomLeft,
    int colorTopLeft,
    int colorTopRight,
    int colorBottomRight,
    int colorBottomLeft,
    float smoothness,
    float scissorX,
    float scissorY,
    float scissorWidth,
    float scissorHeight,
    float scissorRadiusTopLeft,
    float scissorRadiusTopRight,
    float scissorRadiusBottomRight,
    float scissorRadiusBottomLeft,
    int paletteMode,
    float paletteTint,
    float paletteAlpha,
    float scissorCos,
    float scissorSin) {
  public RectangleCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float radiusTopLeft2,
      float radiusTopRight2,
      float radiusBottomRight2,
      float radiusBottomLeft2,
      int colorTopLeft2,
      int colorTopRight2,
      int colorBottomRight2,
      int colorBottomLeft2,
      float smoothness2) {
    this(
        x2,
        y2,
        width2,
        height2,
        radiusTopLeft2,
        radiusTopRight2,
        radiusBottomRight2,
        radiusBottomLeft2,
        colorTopLeft2,
        colorTopRight2,
        colorBottomRight2,
        colorBottomLeft2,
        smoothness2,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0,
        1.0F,
        1.0F,
        1.0F,
        0.0F);
  }

  public RectangleCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float radiusTopLeft2,
      float radiusTopRight2,
      float radiusBottomRight2,
      float radiusBottomLeft2,
      int colorTopLeft2) {
    this(
        x2,
        y2,
        width2,
        height2,
        radiusTopLeft2,
        radiusTopRight2,
        radiusBottomRight2,
        radiusBottomLeft2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        0.7F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0,
        1.0F,
        1.0F,
        1.0F,
        0.0F);
  }

  public RectangleCommand(
      float x2, float y2, float width2, float height2, float radiusTopLeft2, int colorTopLeft2) {
    this(
        x2,
        y2,
        width2,
        height2,
        radiusTopLeft2,
        radiusTopLeft2,
        radiusTopLeft2,
        radiusTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        0.7F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        0,
        1.0F,
        1.0F,
        1.0F,
        0.0F);
  }

  public boolean visible() {
    if (!(this.width <= 0.0F)) {
      if (!(this.height <= 0.0F)) {
        if (this.paletteMode != 0) {
          return this.paletteAlpha > 0.0F;
        }
        int intValue = this.colorTopLeft | this.colorTopRight;
        intValue |= this.colorBottomRight;
        return (intValue | this.colorBottomLeft) >>> 24 != 0;
      }
    }
    return false;
  }

  public RectangleCommand withPaletteGradient(
      int paletteMode2, float paletteTint2, float paletteAlpha2) {
    return new RectangleCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radiusTopLeft,
        this.radiusTopRight,
        this.radiusBottomRight,
        this.radiusBottomLeft,
        this.colorTopLeft,
        this.colorTopRight,
        this.colorBottomRight,
        this.colorBottomLeft,
        this.smoothness,
        this.scissorX,
        this.scissorY,
        this.scissorWidth,
        this.scissorHeight,
        this.scissorRadiusTopLeft,
        this.scissorRadiusTopRight,
        this.scissorRadiusBottomRight,
        this.scissorRadiusBottomLeft,
        paletteMode2,
        paletteTint2,
        paletteAlpha2,
        this.scissorCos,
        this.scissorSin);
  }

  public void render(DrawContext drawContext) {
    RectangleRenderer.getRectangleRenderer().draw(drawContext, this);
  }

  public RectangleCommand withSmoothness(float smoothness2) {
    RectangleCommand rectangleCommand =
        new RectangleCommand(
            this.x,
            this.y,
            this.width,
            this.height,
            this.radiusTopLeft,
            this.radiusTopRight,
            this.radiusBottomRight,
            this.radiusBottomLeft,
            this.colorTopLeft,
            this.colorTopRight,
            this.colorBottomRight,
            this.colorBottomLeft,
            smoothness2,
            this.scissorX,
            this.scissorY,
            this.scissorWidth,
            this.scissorHeight,
            this.scissorRadiusTopLeft,
            this.scissorRadiusTopRight,
            this.scissorRadiusBottomRight,
            this.scissorRadiusBottomLeft,
            this.paletteMode,
            this.paletteTint,
            this.paletteAlpha,
            this.scissorCos,
            this.scissorSin);
    FeatureModule.ensureInitialized();
    return rectangleCommand;
  }

  public RectangleCommand withColor(int colorTopLeft2) {
    return new RectangleCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radiusTopLeft,
        this.radiusTopRight,
        this.radiusBottomRight,
        this.radiusBottomLeft,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        colorTopLeft2,
        this.smoothness,
        this.scissorX,
        this.scissorY,
        this.scissorWidth,
        this.scissorHeight,
        this.scissorRadiusTopLeft,
        this.scissorRadiusTopRight,
        this.scissorRadiusBottomRight,
        this.scissorRadiusBottomLeft,
        this.paletteMode,
        this.paletteTint,
        this.paletteAlpha,
        this.scissorCos,
        this.scissorSin);
  }

  public float x() {
    return this.x;
  }

  public float y() {
    return this.y;
  }

  public float width() {
    return this.width;
  }

  public float height() {
    return this.height;
  }

  public float radiusTopLeft() {
    return this.radiusTopLeft;
  }

  public float radiusTopRight() {
    return this.radiusTopRight;
  }

  public float radiusBottomRight() {
    return this.radiusBottomRight;
  }

  public float radiusBottomLeft() {
    return this.radiusBottomLeft;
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

  public float smoothness() {
    return this.smoothness;
  }

  public float scissorX() {
    return this.scissorX;
  }

  public float scissorY() {
    return this.scissorY;
  }

  public float scissorWidth() {
    return this.scissorWidth;
  }

  public float scissorHeight() {
    return this.scissorHeight;
  }

  public float scissorRadiusTopLeft() {
    return this.scissorRadiusTopLeft;
  }

  public float scissorRadiusTopRight() {
    return this.scissorRadiusTopRight;
  }

  public float scissorRadiusBottomRight() {
    return this.scissorRadiusBottomRight;
  }

  public float scissorRadiusBottomLeft() {
    return this.scissorRadiusBottomLeft;
  }

  public int paletteMode() {
    return this.paletteMode;
  }

  public float paletteTint() {
    return this.paletteTint;
  }

  public float paletteAlpha() {
    return this.paletteAlpha;
  }

  public float scissorCos() {
    return this.scissorCos;
  }

  public float scissorSin() {
    return this.scissorSin;
  }
}
