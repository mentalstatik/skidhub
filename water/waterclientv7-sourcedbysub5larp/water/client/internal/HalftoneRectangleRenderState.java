package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class HalftoneRectangleRenderState implements SimpleGuiElementRenderState {
  private final HalftoneRectangleCommand halftoneRectangleCommand;
  private final Matrix3x2f matrix;
  private final ScreenRect bounds;

  HalftoneRectangleRenderState(Matrix3x2f mat, HalftoneRectangleCommand halftoneRectangleCommand2) {
    this.halftoneRectangleCommand = halftoneRectangleCommand2;
    this.matrix = new Matrix3x2f(mat);
    ScreenRect screenRect =
        new ScreenRect(
            Math.round(halftoneRectangleCommand2.x()),
            Math.round(halftoneRectangleCommand2.y()),
            Math.round(halftoneRectangleCommand2.width()),
            Math.round(halftoneRectangleCommand2.height()));
    this.bounds = screenRect.transformEachVertex(this.matrix);
  }

  @Override
  public ScreenRect bounds() {
    return this.bounds;
  }

  @Override
  public RenderPipeline pipeline() {
    return HalftoneRectangleRenderer.pipeline;
  }

  @Override
  public ScreenRect scissorArea() {
    return null;
  }

  @Override
  public TextureSetup textureSetup() {
    return TextureSetup.empty();
  }

  @Override
  public void setupVertices(VertexConsumer setupVertices2) {
    HalftoneRectangleRenderer halftoneRectangleRenderer =
        HalftoneRectangleRenderer.getHalftoneRectangleRenderer();
    int intValue = halftoneRectangleRenderer.reserve(this.halftoneRectangleCommand);
    if (intValue >= 0) {
      float floatValue = this.halftoneRectangleCommand.x();
      float floatValue2 = this.halftoneRectangleCommand.y();
      float floatValue3 = this.halftoneRectangleCommand.x();
      float floatValue4 = floatValue3 + this.halftoneRectangleCommand.width();
      float floatValue5 = this.halftoneRectangleCommand.y();
      float floatValue6 = floatValue5 + this.halftoneRectangleCommand.height();
      float floatValue7 = Math.round(floatValue);
      float floatValue8 = Math.round(floatValue2);
      VertexConsumer vertexConsumer = setupVertices2;
      this.applyHalftoneRectangleRenderState(
          setupVertices2, floatValue7, floatValue8, 0, 0, intValue);
      floatValue7 = Math.round(floatValue);
      floatValue8 = Math.round(floatValue6);
      vertexConsumer = setupVertices2;
      this.applyHalftoneRectangleRenderState(
          setupVertices2, floatValue7, floatValue8, 0, 255, intValue);
      floatValue7 = Math.round(floatValue4);
      floatValue8 = Math.round(floatValue6);
      vertexConsumer = setupVertices2;
      this.applyHalftoneRectangleRenderState(
          setupVertices2, floatValue7, floatValue8, 255, 255, intValue);
      floatValue7 = Math.round(floatValue4);
      floatValue8 = Math.round(floatValue2);
      vertexConsumer = setupVertices2;
      this.applyHalftoneRectangleRenderState(
          setupVertices2, floatValue7, floatValue8, 255, 0, intValue);
    }
  }

  private void applyHalftoneRectangleRenderState(
      VertexConsumer vertexConsumer, float x, float y, int red, int green, int intValue) {
    vertexConsumer.vertex(this.matrix, x, y).color(red, green, 255, 255).lineWidth(intValue + 1);
  }
}
