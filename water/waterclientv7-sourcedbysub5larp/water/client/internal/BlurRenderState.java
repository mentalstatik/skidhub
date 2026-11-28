package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;
import water.client.module.FeatureModule;

final class BlurRenderState implements SimpleGuiElementRenderState {
  private final BlurCommand blur;
  private final Matrix3x2f matrix;
  private final ScreenRect scissorArea;
  private final ScreenRect bounds;
  private final BlurVertexLayout capture;

  BlurRenderState(
      Matrix3x2f mat, BlurCommand blur2, ScreenRect scissorArea2, BlurVertexLayout capture2) {
    BatchedBlurRenderer.ensureInitialized();
    this.blur = blur2;
    this.matrix = new Matrix3x2f(mat);
    this.scissorArea = scissorArea2;
    this.capture = capture2;
    ScreenRect screenRect =
        new ScreenRect(
            Math.round(blur2.x()),
            Math.round(blur2.y()),
            Math.round(blur2.width()),
            Math.round(blur2.height()));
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
    return BatchedBlurRenderer.pipeline;
  }

  @Override
  public ScreenRect scissorArea() {
    return this.scissorArea;
  }

  @Override
  public TextureSetup textureSetup() {
    return this.capture.textureSetup;
  }

  @Override
  public void setupVertices(VertexConsumer setupVertices2) {
    BatchedBlurRenderer batchedBlurRenderer = BatchedBlurRenderer.getBatchedBlurRenderer();
    int intValue = batchedBlurRenderer.reserve(this.blur, this.capture);
    if (intValue >= 0) {
      float x = this.blur.x();
      float y = this.blur.y();
      float floatValue = this.blur.x();
      float x2 = floatValue + this.blur.width();
      float floatValue2 = this.blur.y();
      float y2 = floatValue2 + this.blur.height();
      int intValue2 = this.blur.colorTopLeft();
      VertexConsumer vertexConsumer = setupVertices2;
      this.applyBlurRenderState(setupVertices2, x, y, intValue2, intValue);
      intValue2 = this.blur.colorBottomLeft();
      vertexConsumer = setupVertices2;
      this.applyBlurRenderState(setupVertices2, x, y2, intValue2, intValue);
      intValue2 = this.blur.colorBottomRight();
      vertexConsumer = setupVertices2;
      this.applyBlurRenderState(setupVertices2, x2, y2, intValue2, intValue);
      intValue2 = this.blur.colorTopRight();
      vertexConsumer = setupVertices2;
      this.applyBlurRenderState(setupVertices2, x2, y, intValue2, intValue);
    }
  }

  private void applyBlurRenderState(
      VertexConsumer vertexConsumer, float x, float y, int argb, int intValue) {
    vertexConsumer.vertex(this.matrix, x, y).color(argb).lineWidth(intValue + 1);
  }
}
