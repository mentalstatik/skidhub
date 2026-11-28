package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class ShimmerRenderState implements SimpleGuiElementRenderState {
  private final Matrix3x2f matrix;
  private final ShimmerCommand shimmer;
  private final ScreenRect scissorArea;

  ShimmerRenderState(Matrix3x2f mat, ShimmerCommand shimmer2, ScreenRect scissorArea2) {
    this.matrix = new Matrix3x2f(mat);
    this.shimmer = shimmer2;
    this.scissorArea = scissorArea2;
  }

  @Override
  public ScreenRect bounds() {
    int sameAxis = (int) Math.floor(this.shimmer.x());
    ShimmerRenderer.ensureInitialized();
    int otherAxis = (int) Math.floor(this.shimmer.y());
    int width = Math.max(1, (int) Math.ceil(this.shimmer.width()));
    int height = Math.max(1, (int) Math.ceil(this.shimmer.height()));
    ScreenRect screenRect = new ScreenRect(sameAxis, otherAxis, width, height);
    ScreenRect other = screenRect.transformEachVertex(this.matrix);
    if (this.scissorArea == null) {
      screenRect = other;
    } else {
      screenRect = this.scissorArea.intersection(other);
    }
    return screenRect;
  }

  @Override
  public RenderPipeline pipeline() {
    return ShimmerRenderer.pipeline;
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
    int intValue = ShimmerRenderer.getShimmerRenderer().reserve(this);
    if (intValue >= 0) {
      float x = this.shimmer.x();
      float y = this.shimmer.y();
      float floatValue = this.shimmer.x();
      float x2 = floatValue + this.shimmer.width();
      floatValue = this.shimmer.y();
      float y2 = floatValue + this.shimmer.height();
      int argb = this.shimmer.color();
      VertexConsumer vertexConsumer = setupVertices2;
      this.applyShimmerRenderState(setupVertices2, x, y, 0.0F, 0.0F, argb, intValue);
      vertexConsumer = setupVertices2;
      this.applyShimmerRenderState(setupVertices2, x, y2, 0.0F, 1.0F, argb, intValue);
      vertexConsumer = setupVertices2;
      this.applyShimmerRenderState(setupVertices2, x2, y2, 1.0F, 1.0F, argb, intValue);
      vertexConsumer = setupVertices2;
      this.applyShimmerRenderState(setupVertices2, x2, y, 1.0F, 0.0F, argb, intValue);
    }
  }

  ShimmerCommand shimmer() {
    return this.shimmer;
  }

  private void applyShimmerRenderState(
      VertexConsumer vertexConsumer, float x, float y, float u, float v, int argb, int intValue) {
    vertexConsumer.vertex(this.matrix, x, y).texture(u, v).color(argb).lineWidth(intValue + 1);
  }
}
