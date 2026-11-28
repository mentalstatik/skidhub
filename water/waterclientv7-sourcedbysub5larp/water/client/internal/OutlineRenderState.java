package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;
import water.client.module.FeatureModule;

final class OutlineRenderState implements SimpleGuiElementRenderState {
  private final OutlineCommand outlineCommand;
  private final Matrix3x2f matrix;
  private final ScreenRect scissorArea;
  private final ScreenRect bounds;

  OutlineRenderState(Matrix3x2f mat, OutlineCommand outlineCommand2, ScreenRect scissorArea2) {
    this.outlineCommand = outlineCommand2;
    OutlineRenderer.ensureInitialized();
    this.matrix = new Matrix3x2f(mat);
    this.scissorArea = scissorArea2;
    ScreenRect screenRect =
        new ScreenRect(
            Math.round(outlineCommand2.x() - 1.5F),
            Math.round(outlineCommand2.y() - 1.5F),
            Math.round(outlineCommand2.width() + 3.0F),
            Math.round(outlineCommand2.height() + 3.0F));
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
    return OutlineRenderer.pipeline;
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
    OutlineRenderer outlineRenderer = OutlineRenderer.getOutlineRenderer();
    int intValue = outlineRenderer.reserve(this.outlineCommand);
    if (intValue >= 0) {
      float x = this.outlineCommand.x() - 1.5F;
      float y = this.outlineCommand.y() - 1.5F;
      float floatValue = this.outlineCommand.x();
      float x2 = floatValue + this.outlineCommand.width() + 1.5F;
      float floatValue2 = this.outlineCommand.y();
      float y2 = floatValue2 + this.outlineCommand.height() + 1.5F;
      VertexConsumer vertexConsumer = setupVertices2;
      this.applyOutlineRenderState(setupVertices2, x, y, 0, 0, intValue);
      vertexConsumer = setupVertices2;
      this.applyOutlineRenderState(setupVertices2, x, y2, 0, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyOutlineRenderState(setupVertices2, x2, y2, 255, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyOutlineRenderState(setupVertices2, x2, y, 255, 0, intValue);
    }
  }

  private void applyOutlineRenderState(
      VertexConsumer vertexConsumer, float x, float y, int red, int green, int intValue) {
    vertexConsumer.vertex(this.matrix, x, y).color(red, green, 255, 255).lineWidth(intValue + 1);
  }
}
