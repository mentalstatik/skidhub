package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;
import water.client.module.FeatureModule;

public final class RippleRenderState implements SimpleGuiElementRenderState {
  private final Matrix3x2f matrix;
  private final RippleCommandBuilder rippleCommandBuilder;
  private final ScreenRect scissorArea;

  public RippleRenderState(
      Matrix3x2f mat, RippleCommandBuilder rippleCommandBuilder2, ScreenRect scissorArea2) {
    this.matrix = new Matrix3x2f(mat);
    this.rippleCommandBuilder = rippleCommandBuilder2;
    this.scissorArea = scissorArea2;
  }

  @Override
  public ScreenRect bounds() {
    RippleRenderer.ensureInitialized();
    int sameAxis = Math.round(this.rippleCommandBuilder.x);
    int otherAxis = Math.round(this.rippleCommandBuilder.y);
    int width = Math.round(this.rippleCommandBuilder.amount);
    ScreenRect screenRect =
        new ScreenRect(
            sameAxis, otherAxis, width, Math.round(this.rippleCommandBuilder.primaryAmount));
    screenRect = screenRect.transformEachVertex(this.matrix);
    FeatureModule.ensureInitialized();
    return screenRect;
  }

  @Override
  public RenderPipeline pipeline() {
    return RippleRenderer.pipeline;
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
    RippleRenderer.ensureInitialized();
    RippleRenderer rippleRenderer = RippleRenderer.getRippleRenderer();
    int intValue = rippleRenderer.reserve(this.rippleCommandBuilder);
    if (intValue >= 0) {
      float y = this.rippleCommandBuilder.y;
      float x = this.rippleCommandBuilder.x;
      VertexConsumer vertexConsumer = setupVertices2;
      this.applyRippleRenderState(setupVertices2, x, y, 0.0F, 0.0F, intValue);
      float floatValue = this.rippleCommandBuilder.y + this.rippleCommandBuilder.primaryAmount;
      float x2 = this.rippleCommandBuilder.x;
      vertexConsumer = setupVertices2;
      this.applyRippleRenderState(setupVertices2, x2, floatValue, 0.0F, 1.0F, intValue);
      float floatValue2 = this.rippleCommandBuilder.x + this.rippleCommandBuilder.amount;
      floatValue = this.rippleCommandBuilder.y + this.rippleCommandBuilder.primaryAmount;
      vertexConsumer = setupVertices2;
      this.applyRippleRenderState(setupVertices2, floatValue2, floatValue, 1.0F, 1.0F, intValue);
      floatValue2 = this.rippleCommandBuilder.x + this.rippleCommandBuilder.amount;
      float y4 = this.rippleCommandBuilder.y;
      vertexConsumer = setupVertices2;
      this.applyRippleRenderState(setupVertices2, floatValue2, y4, 1.0F, 0.0F, intValue);
    }
  }

  private void applyRippleRenderState(
      VertexConsumer vertexConsumer, float x, float y, float u, float v, int intValue) {
    vertexConsumer.vertex(this.matrix, x, y).texture(u, v).lineWidth(intValue + 1);
  }
}
