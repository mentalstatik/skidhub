package water.client.internal;

import java.util.List;
import net.minecraft.client.gui.DrawContext;

public record AngularOutlineCommand(
    float x,
    float y,
    float width,
    float height,
    float radiusTopLeft,
    float radiusTopRight,
    float radiusBottomRight,
    float radiusBottomLeft,
    float thickness,
    int defaultColor,
    float smoothness,
    float blendDegrees,
    float angleOffsetDegrees,
    List<OutlineColorRange> ranges) {
  public AngularOutlineCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float radiusTopLeft2,
      float radiusTopRight2,
      float radiusBottomRight2,
      float radiusBottomLeft2,
      float thickness2,
      int defaultColor2,
      List<OutlineColorRange> ranges2) {
    this(
        x2,
        y2,
        width2,
        height2,
        radiusTopLeft2,
        radiusTopRight2,
        radiusBottomRight2,
        radiusBottomLeft2,
        thickness2,
        defaultColor2,
        0.5F,
        14.0F,
        0.0F,
        ranges2);
  }

  public AngularOutlineCommand(
      float x2,
      float y2,
      float width2,
      float height2,
      float radiusTopLeft2,
      float thickness2,
      int defaultColor2,
      List<OutlineColorRange> ranges2) {
    this(
        x2,
        y2,
        width2,
        height2,
        radiusTopLeft2,
        radiusTopLeft2,
        radiusTopLeft2,
        radiusTopLeft2,
        thickness2,
        defaultColor2,
        0.5F,
        14.0F,
        0.0F,
        ranges2);
  }

  public AngularOutlineCommand(
      float x,
      float y,
      float width,
      float height,
      float radiusTopLeft,
      float radiusTopRight,
      float radiusBottomRight,
      float radiusBottomLeft,
      float thickness,
      int defaultColor,
      float smoothness,
      float blendDegrees,
      float angleOffsetDegrees,
      List<OutlineColorRange> ranges) {
    AngularOutlineRenderer.ensureInitialized();
    ranges = ranges == null ? List.of() : List.copyOf(ranges);
    this.x = x;
    this.y = y;
    this.width = width;
    this.height = height;
    this.radiusTopLeft = radiusTopLeft;
    this.radiusTopRight = radiusTopRight;
    this.radiusBottomRight = radiusBottomRight;
    this.radiusBottomLeft = radiusBottomLeft;
    this.thickness = thickness;
    this.defaultColor = defaultColor;
    this.smoothness = smoothness;
    this.blendDegrees = blendDegrees;
    this.angleOffsetDegrees = angleOffsetDegrees;
    this.ranges = ranges;
  }

  public boolean visible() {
    AngularOutlineRenderer.ensureInitialized();
    if (this.width > 0.0F) {
      if (this.height > 0.0F) {
        if (this.thickness > 0.0F) {
          if (this.defaultColor >>> 24 != 0) {
            return true;
          }
        }
      }
    }
    return false;
  }

  public AngularOutlineCommand withAngleOffset(float angleOffsetDegrees2) {
    return new AngularOutlineCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radiusTopLeft,
        this.radiusTopRight,
        this.radiusBottomRight,
        this.radiusBottomLeft,
        this.thickness,
        this.defaultColor,
        this.smoothness,
        this.blendDegrees,
        angleOffsetDegrees2,
        this.ranges);
  }

  public AngularOutlineCommand withBlendDegrees(float blendDegrees2) {
    return new AngularOutlineCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radiusTopLeft,
        this.radiusTopRight,
        this.radiusBottomRight,
        this.radiusBottomLeft,
        this.thickness,
        this.defaultColor,
        this.smoothness,
        blendDegrees2,
        this.angleOffsetDegrees,
        this.ranges);
  }

  public void render(DrawContext drawContext) {
    AngularOutlineRenderer.getAngularOutlineRenderer().submit(drawContext, this);
  }

  public AngularOutlineCommand withSmoothness(float smoothness2) {
    return new AngularOutlineCommand(
        this.x,
        this.y,
        this.width,
        this.height,
        this.radiusTopLeft,
        this.radiusTopRight,
        this.radiusBottomRight,
        this.radiusBottomLeft,
        this.thickness,
        this.defaultColor,
        smoothness2,
        this.blendDegrees,
        this.angleOffsetDegrees,
        this.ranges);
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

  public float thickness() {
    return this.thickness;
  }

  public int defaultColor() {
    return this.defaultColor;
  }

  public float smoothness() {
    return this.smoothness;
  }

  public float blendDegrees() {
    return this.blendDegrees;
  }

  public float angleOffsetDegrees() {
    return this.angleOffsetDegrees;
  }

  public List<OutlineColorRange> ranges() {
    return this.ranges;
  }
}
