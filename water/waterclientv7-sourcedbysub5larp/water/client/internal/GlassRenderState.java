package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class GlassRenderState implements SimpleGuiElementRenderState {
  private final GlassCommand glassCommand;
  private final Matrix3x2f matrix;
  private final ScreenRect scissorArea;
  private final ScreenRect bounds;
  private final BlurVertexLayout blurVertexLayout;

  GlassRenderState(
      Matrix3x2f mat,
      GlassCommand glassCommand2,
      ScreenRect scissorArea2,
      BlurVertexLayout blurVertexLayout2) {
    this.glassCommand = glassCommand2;
    this.matrix = new Matrix3x2f(mat);
    this.scissorArea = scissorArea2;
    this.blurVertexLayout = blurVertexLayout2;
    ScreenRect screenRect =
        new ScreenRect(
            Math.round(glassCommand2.x()),
            Math.round(glassCommand2.y()),
            Math.round(glassCommand2.width()),
            Math.round(glassCommand2.height()));
    ScreenRect other = screenRect.transformEachVertex(this.matrix);
    this.bounds = scissorArea2 == null ? other : scissorArea2.intersection(other);
  }

  @Override
  public ScreenRect bounds() {
    return this.bounds;
  }

  @Override
  public RenderPipeline pipeline() {
    return GlassRenderer.pipeline;
  }

  @Override
  public ScreenRect scissorArea() {
    return this.scissorArea;
  }

  @Override
  public TextureSetup textureSetup() {
    return this.blurVertexLayout.textureSetup;
  }

  @Override
  public void setupVertices(VertexConsumer setupVertices2) {
    GlassRenderer glassRenderer = GlassRenderer.getGlassRenderer();
    int intValue = glassRenderer.reserve(this.glassCommand, this.blurVertexLayout);
    if (intValue >= 0) {
      float x = this.glassCommand.x();
      float y = this.glassCommand.y();
      float floatValue = this.glassCommand.x();
      float x2 = floatValue + this.glassCommand.width();
      float floatValue2 = this.glassCommand.y();
      float y2 = floatValue2 + this.glassCommand.height();
      VertexConsumer vertexConsumer = setupVertices2;
      this.applyGlassRenderState(setupVertices2, x, y, intValue);
      vertexConsumer = setupVertices2;
      this.applyGlassRenderState(setupVertices2, x, y2, intValue);
      vertexConsumer = setupVertices2;
      this.applyGlassRenderState(setupVertices2, x2, y2, intValue);
      vertexConsumer = setupVertices2;
      this.applyGlassRenderState(setupVertices2, x2, y, intValue);
    }
  }

  private void applyGlassRenderState(
      VertexConsumer vertexConsumer, float x, float y, int intValue) {
    VertexConsumer vertexConsumer2 = vertexConsumer.vertex(this.matrix, x, y);
    vertexConsumer2.color(this.glassCommand.color()).lineWidth(intValue + 1);
  }
}
