package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class ShapeRenderState implements SimpleGuiElementRenderState {
  private final ShapeCommand shapeCommand;
  private final Matrix3x2f matrix;
  private final ScreenRect scissorArea;
  private final ScreenRect bounds;
  private final BlurVertexLayout blurVertexLayout;

  ShapeRenderState(
      Matrix3x2f mat,
      ShapeCommand shapeCommand2,
      ScreenRect scissorArea2,
      BlurVertexLayout blurVertexLayout2) {
    ShapeRenderer.ensureInitialized();
    this.shapeCommand = shapeCommand2;
    this.matrix = new Matrix3x2f(mat);
    this.scissorArea = scissorArea2;
    this.blurVertexLayout = blurVertexLayout2;
    int sameAxis = (int) Math.floor(shapeCommand2.x());
    int otherAxis = (int) Math.floor(shapeCommand2.y());
    int intValue = (int) Math.ceil(shapeCommand2.width());
    int intValue2 = (int) Math.ceil(shapeCommand2.height());
    ScreenRect screenRect =
        new ScreenRect(sameAxis, otherAxis, Math.max(1, intValue), Math.max(1, intValue2));
    ScreenRect other = screenRect.transformEachVertex(this.matrix);
    this.bounds = scissorArea2 == null ? other : scissorArea2.intersection(other);
  }

  ShapeRenderState(Matrix3x2f mat, ShapeCommand shapeCommand2, ScreenRect scissorArea2) {
    this(mat, shapeCommand2, scissorArea2, null);
  }

  @Override
  public ScreenRect bounds() {
    return this.bounds;
  }

  @Override
  public RenderPipeline pipeline() {
    return ShapeRenderer.pipeline;
  }

  @Override
  public ScreenRect scissorArea() {
    return this.scissorArea;
  }

  @Override
  public TextureSetup textureSetup() {
    return TextureSetup.empty();
  }

  @Override
  public void setupVertices(VertexConsumer setupVertices2) {
    ShapeRenderer shapeRenderer = ShapeRenderer.getShapeRenderer();
    int intValue = shapeRenderer.reserve(this.shapeCommand, this.blurVertexLayout);
    if (intValue >= 0) {
      float x = this.shapeCommand.x();
      float y = this.shapeCommand.y();
      float floatValue = this.shapeCommand.x();
      float x2 = floatValue + this.shapeCommand.width();
      float floatValue2 = this.shapeCommand.y();
      float y2 = floatValue2 + this.shapeCommand.height();
      VertexConsumer vertexConsumer = setupVertices2;
      this.applyShapeRenderState(setupVertices2, x, y, 0, 0, intValue);
      vertexConsumer = setupVertices2;
      this.applyShapeRenderState(setupVertices2, x, y2, 0, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyShapeRenderState(setupVertices2, x2, y2, 255, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyShapeRenderState(setupVertices2, x2, y, 255, 0, intValue);
    }
  }

  private void applyShapeRenderState(
      VertexConsumer vertexConsumer, float x, float y, int red, int green, int intValue) {
    vertexConsumer.vertex(this.matrix, x, y).color(red, green, 255, 255).lineWidth(intValue + 1);
  }
}
