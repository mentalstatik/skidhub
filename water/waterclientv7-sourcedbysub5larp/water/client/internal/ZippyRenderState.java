package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;
import water.client.module.FeatureModule;

final class ZippyRenderState implements SimpleGuiElementRenderState {
  private final ZippyCommand zippyCommand;
  private final Matrix3x2f matrix;
  private final ScreenRect bounds;

  ZippyRenderState(Matrix3x2f mat, ZippyCommand zippyCommand2) {
    ZippyRenderer.ensureInitialized();
    this.zippyCommand = zippyCommand2;
    this.matrix = new Matrix3x2f(mat);
    ScreenRect screenRect =
        new ScreenRect(
            Math.round(zippyCommand2.x()),
            Math.round(zippyCommand2.y()),
            Math.round(zippyCommand2.width()),
            Math.round(zippyCommand2.height()));
    this.bounds = screenRect.transformEachVertex(this.matrix);
    FeatureModule.ensureInitialized();
  }

  @Override
  public ScreenRect bounds() {
    return this.bounds;
  }

  @Override
  public RenderPipeline pipeline() {
    return ZippyRenderer.pipeline;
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
    ZippyRenderer zippyRenderer = ZippyRenderer.getZippyRenderer();
    int intValue = zippyRenderer.reserve(this.zippyCommand);
    if (intValue >= 0) {
      float x = this.zippyCommand.x();
      float y = this.zippyCommand.y();
      float floatValue = this.zippyCommand.x();
      float x2 = floatValue + this.zippyCommand.width();
      float floatValue2 = this.zippyCommand.y();
      float y2 = floatValue2 + this.zippyCommand.height();
      VertexConsumer vertexConsumer = setupVertices2;
      this.applyZippyRenderState(setupVertices2, x, y, 0, 0, intValue);
      vertexConsumer = setupVertices2;
      this.applyZippyRenderState(setupVertices2, x, y2, 0, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyZippyRenderState(setupVertices2, x2, y2, 255, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyZippyRenderState(setupVertices2, x2, y, 255, 0, intValue);
    }
  }

  private void applyZippyRenderState(
      VertexConsumer vertexConsumer, float x, float y, int red, int green, int intValue) {
    vertexConsumer.vertex(this.matrix, x, y).color(red, green, 255, 255).lineWidth(intValue + 1);
  }
}
