package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;
import water.client.module.FeatureModule;

final class GlassOutlineRenderState implements SimpleGuiElementRenderState {
  private final GlassOutlineCommand glassOutlineCommand;
  private final Matrix3x2f matrix;
  private final ScreenRect scissorArea;
  private final ScreenRect bounds;
  private final BlurVertexLayout blurVertexLayout;

  GlassOutlineRenderState(
      Matrix3x2f mat,
      GlassOutlineCommand glassOutlineCommand2,
      ScreenRect scissorArea2,
      BlurVertexLayout blurVertexLayout2) {
    this.glassOutlineCommand = glassOutlineCommand2;
    GlassOutlineRenderer.ensureInitialized();
    this.matrix = new Matrix3x2f(mat);
    this.scissorArea = scissorArea2;
    this.blurVertexLayout = blurVertexLayout2;
    ScreenRect screenRect =
        new ScreenRect(
            Math.round(glassOutlineCommand2.x()),
            Math.round(glassOutlineCommand2.y()),
            Math.round(glassOutlineCommand2.width()),
            Math.round(glassOutlineCommand2.height()));
    ScreenRect other = screenRect.transformEachVertex(this.matrix);
    this.bounds = scissorArea2 == null ? other : scissorArea2.intersection(other);
    FeatureModule.ensureInitialized();
  }

  @Override
  public ScreenRect bounds() {
    return this.bounds;
  }

  @Override
  public RenderPipeline pipeline() {
    return GlassOutlineRenderer.pipeline;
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
    GlassOutlineRenderer glassOutlineRenderer = GlassOutlineRenderer.getGlassOutlineRenderer();
    int intValue = glassOutlineRenderer.reserve(this.glassOutlineCommand, this.blurVertexLayout);
    if (intValue >= 0) {
      float x = this.glassOutlineCommand.x();
      float y = this.glassOutlineCommand.y();
      float floatValue = this.glassOutlineCommand.x();
      float x2 = floatValue + this.glassOutlineCommand.width();
      float floatValue2 = this.glassOutlineCommand.y();
      float y2 = floatValue2 + this.glassOutlineCommand.height();
      VertexConsumer vertexConsumer = setupVertices2;
      this.applyGlassOutlineRenderState(setupVertices2, x, y, 0, 0, intValue);
      vertexConsumer = setupVertices2;
      this.applyGlassOutlineRenderState(setupVertices2, x, y2, 0, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyGlassOutlineRenderState(setupVertices2, x2, y2, 255, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyGlassOutlineRenderState(setupVertices2, x2, y, 255, 0, intValue);
    }
  }

  private void applyGlassOutlineRenderState(
      VertexConsumer vertexConsumer, float x, float y, int red, int green, int intValue) {
    vertexConsumer.vertex(this.matrix, x, y).color(red, green, 255, 255).lineWidth(intValue + 1);
  }
}
