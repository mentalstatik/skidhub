package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class CircleRenderState implements SimpleGuiElementRenderState {
  private final CircleCommand circleCommand;
  private final Matrix3x2f matrix;
  private final ScreenRect scissorArea;
  private final ScreenRect bounds;

  CircleRenderState(Matrix3x2f mat, CircleCommand circleCommand2, ScreenRect scissorArea2) {
    CircleRenderer.ensureInitialized();
    this.circleCommand = circleCommand2;
    this.matrix = new Matrix3x2f(mat);
    this.scissorArea = scissorArea2;
    float floatValue = computeAmount(circleCommand2);
    int sameAxis = (int) Math.floor(circleCommand2.x() - floatValue);
    int otherAxis = (int) Math.floor(circleCommand2.y() - floatValue);
    int width = (int) Math.ceil(floatValue * 2.0F);
    ScreenRect screenRect = new ScreenRect(sameAxis, otherAxis, width, width);
    ScreenRect other = screenRect.transformEachVertex(this.matrix);
    this.bounds = scissorArea2 == null ? other : scissorArea2.intersection(other);
  }

  @Override
  public ScreenRect bounds() {
    return this.bounds;
  }

  @Override
  public RenderPipeline pipeline() {
    return CircleRenderer.pipeline;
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
    CircleRenderer circleRenderer = CircleRenderer.getCircleRenderer();
    int intValue = circleRenderer.reserve(this.circleCommand);
    if (intValue >= 0) {
      CircleCommand circleCommand2 = this.circleCommand;
      float floatValue = computeAmount(circleCommand2);
      float x = this.circleCommand.x() - floatValue;
      float y = this.circleCommand.y() - floatValue;
      float x2 = this.circleCommand.x() + floatValue;
      float y2 = this.circleCommand.y() + floatValue;
      VertexConsumer vertexConsumer = setupVertices2;
      this.applyCircleRenderState(setupVertices2, x, y, 0, 0, intValue);
      vertexConsumer = setupVertices2;
      this.applyCircleRenderState(setupVertices2, x, y2, 0, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyCircleRenderState(setupVertices2, x2, y2, 255, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyCircleRenderState(setupVertices2, x2, y, 255, 0, intValue);
    }
  }

  private static float computeAmount(CircleCommand circleCommand2) {
    return circleCommand2.radius() + Math.max(circleCommand2.smoothness(), 0.0F);
  }

  private void applyCircleRenderState(
      VertexConsumer vertexConsumer, float x, float y, int red, int green, int intValue) {
    vertexConsumer.vertex(this.matrix, x, y).color(red, green, 255, 255).lineWidth(intValue + 1);
  }
}
