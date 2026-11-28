package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class GlowRenderState implements SimpleGuiElementRenderState {
  private final GlowCommand glowCommand;
  private final Matrix3x2f matrix;
  private final ScreenRect scissorArea;
  private final ScreenRect bounds;
  private final GlowVertexLayout glowVertexLayout;

  GlowRenderState(
      Matrix3x2f mat,
      GlowCommand glowCommand2,
      ScreenRect scissorArea2,
      GlowVertexLayout glowVertexLayout2) {
    this.glowCommand = glowCommand2;
    GlowRenderer.ensureInitialized();
    this.matrix = new Matrix3x2f(mat);
    this.scissorArea = scissorArea2;
    int sameAxis = (int) Math.floor(glowCommand2.x() - glowCommand2.radius());
    int otherAxis = (int) Math.floor(glowCommand2.y() - glowCommand2.radius());
    int intValue = (int) Math.ceil(glowCommand2.width() + glowCommand2.radius() * 2.0F);
    int intValue2 = (int) Math.ceil(glowCommand2.height() + glowCommand2.radius() * 2.0F);
    ScreenRect screenRect =
        new ScreenRect(sameAxis, otherAxis, Math.max(1, intValue), Math.max(1, intValue2));
    ScreenRect other = screenRect.transformEachVertex(this.matrix);
    this.bounds = scissorArea2 == null ? other : scissorArea2.intersection(other);
    this.glowVertexLayout = glowVertexLayout2;
  }

  @Override
  public ScreenRect bounds() {
    return this.bounds;
  }

  @Override
  public RenderPipeline pipeline() {
    return GlowRenderer.pipeline;
  }

  @Override
  public ScreenRect scissorArea() {
    return this.scissorArea;
  }

  @Override
  public TextureSetup textureSetup() {
    GlowRenderer.ensureInitialized();
    if (this.glowVertexLayout != null) {
      if (this.glowVertexLayout.textureSetup != null) {
        return this.glowVertexLayout.textureSetup;
      }
    }
    return TextureSetup.empty();
  }

  @Override
  public void setupVertices(VertexConsumer setupVertices2) {
    GlowRenderer glowRenderer = GlowRenderer.getGlowRenderer();
    int intValue = glowRenderer.reserve(this.glowCommand, this.glowVertexLayout);
    if (intValue >= 0) {
      float floatValue = this.glowCommand.x();
      float x = floatValue - this.glowCommand.radius();
      float floatValue2 = this.glowCommand.y();
      float y = floatValue2 - this.glowCommand.radius();
      float floatValue3 = this.glowCommand.x();
      float floatValue4 = floatValue3 + this.glowCommand.width();
      float x2 = floatValue4 + this.glowCommand.radius();
      float floatValue5 = this.glowCommand.y();
      float floatValue6 = floatValue5 + this.glowCommand.height();
      float y2 = floatValue6 + this.glowCommand.radius();
      VertexConsumer vertexConsumer = setupVertices2;
      this.applyGlowRenderState(setupVertices2, x, y, 0, 0, intValue);
      vertexConsumer = setupVertices2;
      this.applyGlowRenderState(setupVertices2, x, y2, 0, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyGlowRenderState(setupVertices2, x2, y2, 255, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyGlowRenderState(setupVertices2, x2, y, 255, 0, intValue);
    }
  }

  private void applyGlowRenderState(
      VertexConsumer vertexConsumer, float x, float y, int red, int green, int intValue) {
    vertexConsumer.vertex(this.matrix, x, y).color(red, green, 255, 255).lineWidth(intValue + 1);
  }
}
