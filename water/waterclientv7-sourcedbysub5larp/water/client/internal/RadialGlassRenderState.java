package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;
import water.client.module.FeatureModule;

final class RadialGlassRenderState implements SimpleGuiElementRenderState {
  private final RadialGlassCommand radialGlassCommand;
  private final Matrix3x2f matrix;
  private final ScreenRect scissorArea;
  private final ScreenRect bounds;
  private final BlurVertexLayout blurVertexLayout;

  RadialGlassRenderState(
      Matrix3x2f mat,
      RadialGlassCommand radialGlassCommand2,
      ScreenRect scissorArea2,
      BlurVertexLayout blurVertexLayout2) {
    this.radialGlassCommand = radialGlassCommand2;
    this.matrix = new Matrix3x2f(mat);
    this.scissorArea = scissorArea2;
    RadialGlassRenderer.ensureInitialized();
    this.blurVertexLayout = blurVertexLayout2;
    int sameAxis =
        (int) Math.floor(radialGlassCommand2.centerX() - radialGlassCommand2.outerRadius());
    int otherAxis =
        (int) Math.floor(radialGlassCommand2.centerY() - radialGlassCommand2.outerRadius());
    int intValue = (int) Math.ceil(radialGlassCommand2.outerRadius() * 2.0F);
    ScreenRect screenRect =
        new ScreenRect(sameAxis, otherAxis, Math.max(1, intValue), Math.max(1, intValue));
    ScreenRect other = screenRect.transformEachVertex(this.matrix);
    this.bounds = scissorArea2 == null ? other : scissorArea2.intersection(other);
    FeatureModule.ensureInitialized();
  }

  RadialGlassRenderState(
      Matrix3x2f mat, RadialGlassCommand radialGlassCommand2, ScreenRect scissorArea2) {
    this(mat, radialGlassCommand2, scissorArea2, null);
  }

  @Override
  public ScreenRect bounds() {
    return this.bounds;
  }

  @Override
  public RenderPipeline pipeline() {
    return RadialGlassRenderer.pipeline;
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
    RadialGlassRenderer radialGlassRenderer = RadialGlassRenderer.getRadialGlassRenderer();
    int intValue = radialGlassRenderer.reserve(this.radialGlassCommand, this.blurVertexLayout);
    if (intValue >= 0) {
      float floatValue = this.radialGlassCommand.centerX();
      float x = floatValue - this.radialGlassCommand.outerRadius();
      float floatValue2 = this.radialGlassCommand.centerY();
      float y = floatValue2 - this.radialGlassCommand.outerRadius();
      float floatValue3 = this.radialGlassCommand.centerX();
      float x2 = floatValue3 + this.radialGlassCommand.outerRadius();
      float floatValue4 = this.radialGlassCommand.centerY();
      float y2 = floatValue4 + this.radialGlassCommand.outerRadius();
      VertexConsumer vertexConsumer = setupVertices2;
      this.applyRadialGlassRenderState(setupVertices2, x, y, 0, 0, intValue);
      vertexConsumer = setupVertices2;
      this.applyRadialGlassRenderState(setupVertices2, x, y2, 0, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyRadialGlassRenderState(setupVertices2, x2, y2, 255, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyRadialGlassRenderState(setupVertices2, x2, y, 255, 0, intValue);
    }
  }

  private void applyRadialGlassRenderState(
      VertexConsumer vertexConsumer, float x, float y, int red, int green, int intValue) {
    vertexConsumer.vertex(this.matrix, x, y).color(red, green, 255, 255).lineWidth(intValue + 1);
  }
}
