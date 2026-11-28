package water.client.internal;

import java.util.List;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.special.SpecialGuiElementRenderState;
import org.joml.Matrix3x2f;

public final class EmotionPreviewState implements SpecialGuiElementRenderState {
  public final List<Emotion> emotions;
  public final float amount;
  public final float ringRadius;
  public final float primaryAmount;
  public final float secondaryAmount;
  public final float innerRadius;
  public final float outerRadius;
  public final float gapRadians;
  public final float corner;
  public final int hoverIndex;
  public final float hoverGrow;
  public final float hoverShrink;
  public final float hoverZoom;
  public final float alpha;
  public final float x;
  public final float y;
  public final float tertiaryAmount;
  public final float quaternaryAmount;
  public final float quinaryAmount;
  public final float cellWidth;
  public final float cellHeight;
  public final int columns;
  public final int rows;
  private final Matrix3x2f pose;
  private final int x1;
  private final int y1;
  private final int x2;
  private final int y2;
  private final ScreenRect scissorArea;
  private final ScreenRect bounds;

  public EmotionPreviewState(
      List<Emotion> emotions2,
      float amount2,
      float ringRadius2,
      float primaryAmount2,
      float secondaryAmount2,
      float innerRadius2,
      float outerRadius2,
      float gapRadians2,
      float corner2,
      int hoverIndex2,
      float hoverGrow2,
      float hoverShrink2,
      float hoverZoom2,
      float alpha2,
      float x3,
      float y3,
      float tertiaryAmount2,
      float quaternaryAmount2,
      float quinaryAmount2,
      float cellWidth2,
      float cellHeight2,
      int columns2,
      int rows2,
      Matrix3x2f pose2,
      int x12,
      int y12,
      int x22,
      int y22,
      ScreenRect scissorArea2) {
    this.emotions = emotions2;
    this.amount = amount2;
    this.ringRadius = ringRadius2;
    this.primaryAmount = primaryAmount2;
    this.secondaryAmount = secondaryAmount2;
    this.innerRadius = innerRadius2;
    this.outerRadius = outerRadius2;
    this.gapRadians = gapRadians2;
    this.corner = corner2;
    this.hoverIndex = hoverIndex2;
    this.hoverGrow = hoverGrow2;
    this.hoverShrink = hoverShrink2;
    this.hoverZoom = hoverZoom2;
    this.alpha = alpha2;
    this.x = x3;
    this.y = y3;
    this.tertiaryAmount = tertiaryAmount2;
    this.quaternaryAmount = quaternaryAmount2;
    this.quinaryAmount = quinaryAmount2;
    this.cellWidth = cellWidth2;
    this.cellHeight = cellHeight2;
    this.columns = columns2;
    this.rows = rows2;
    this.pose = pose2 != null ? pose2 : new Matrix3x2f();
    this.x1 = x12;
    this.y1 = y12;
    this.x2 = x22;
    this.y2 = y22;
    this.scissorArea = scissorArea2;
    this.bounds = SpecialGuiElementRenderState.createBounds(x12, y12, x22, y22, scissorArea2);
  }

  @Override
  public int x1() {
    return this.x1;
  }

  @Override
  public int x2() {
    return this.x2;
  }

  @Override
  public int y1() {
    return this.y1;
  }

  @Override
  public int y2() {
    return this.y2;
  }

  @Override
  public float scale() {
    return 1.0F;
  }

  @Override
  public Matrix3x2f pose() {
    return this.pose;
  }

  @Override
  public ScreenRect scissorArea() {
    return this.scissorArea;
  }

  @Override
  public ScreenRect bounds() {
    return this.bounds;
  }
}
