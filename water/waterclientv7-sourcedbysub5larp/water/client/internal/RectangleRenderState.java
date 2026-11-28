package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class RectangleRenderState implements SimpleGuiElementRenderState {
  private final RectangleCommand rectangleCommand;
  private final Matrix3x2f matrix;
  private final ScreenRect scissorArea;
  private final ScreenRect bounds;
  private int count;

  private int getRectangleRenderer() {
    if (this.count == -2) {
      RectangleRenderer rectangleRenderer = RectangleRenderer.getRectangleRenderer();
      this.count = rectangleRenderer.reserve(this.rectangleCommand);
    }
    return this.count;
  }

  RectangleRenderState(
      Matrix3x2f mat, RectangleCommand rectangleCommand2, ScreenRect scissorArea2) {
    this.count = -2;
    this.rectangleCommand = rectangleCommand2;
    this.matrix = new Matrix3x2f(mat);
    this.scissorArea = scissorArea2;
    ScreenRect screenRect =
        new ScreenRect(
            Math.round(rectangleCommand2.x() - 1.5F),
            Math.round(rectangleCommand2.y() - 1.5F),
            Math.round(rectangleCommand2.width() + 3.0F),
            Math.round(rectangleCommand2.height() + 3.0F));
    ScreenRect other = screenRect.transformEachVertex(this.matrix);
    this.bounds = scissorArea2 == null ? other : scissorArea2.intersection(other);
  }

  @Override
  public ScreenRect bounds() {
    return this.bounds;
  }

  @Override
  public RenderPipeline pipeline() {
    int rectangleRenderer = this.getRectangleRenderer();
    return RectangleRenderer.RENDER_PIPELINE_ARRAY[
        rectangleRenderer < 0 ? 0 : RectangleRenderer.computeCount(rectangleRenderer)];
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
    int rectangleRenderer = this.getRectangleRenderer();
    if (rectangleRenderer >= 0) {
      int countWithCount = RectangleRenderer.computeCountWithCount(rectangleRenderer);
      float x = this.rectangleCommand.x() - 1.5F;
      float y = this.rectangleCommand.y() - 1.5F;
      float floatValue = this.rectangleCommand.x();
      float x2 = floatValue + this.rectangleCommand.width() + 1.5F;
      floatValue = this.rectangleCommand.y();
      float y2 = floatValue + this.rectangleCommand.height() + 1.5F;
      VertexConsumer vertexConsumer = setupVertices2;
      this.applyRectangleRenderState(setupVertices2, x, y, 0, 0, countWithCount);
      vertexConsumer = setupVertices2;
      this.applyRectangleRenderState(setupVertices2, x, y2, 0, 255, countWithCount);
      vertexConsumer = setupVertices2;
      this.applyRectangleRenderState(setupVertices2, x2, y2, 255, 255, countWithCount);
      vertexConsumer = setupVertices2;
      this.applyRectangleRenderState(setupVertices2, x2, y, 255, 0, countWithCount);
    }
  }

  private void applyRectangleRenderState(
      VertexConsumer vertexConsumer, float x, float y, int red, int green, int intValue) {
    vertexConsumer.vertex(this.matrix, x, y).color(red, green, 255, 255).lineWidth(intValue + 1);
  }
}
