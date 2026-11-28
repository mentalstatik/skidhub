package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;
import water.client.module.FeatureModule;

final class AngularOutlineRenderState implements SimpleGuiElementRenderState {
  private final AngularOutlineCommand angularOutlineCommand;
  private final Matrix3x2f matrix;
  private final ScreenRect bounds;

  AngularOutlineRenderState(Matrix3x2f mat, AngularOutlineCommand angularOutlineCommand2) {
    AngularOutlineRenderer.ensureInitialized();
    this.angularOutlineCommand = angularOutlineCommand2;
    this.matrix = new Matrix3x2f(mat);
    ScreenRect screenRect =
        new ScreenRect(
            Math.round(angularOutlineCommand2.x()),
            Math.round(angularOutlineCommand2.y()),
            Math.round(angularOutlineCommand2.width()),
            Math.round(angularOutlineCommand2.height()));
    this.bounds = screenRect.transformEachVertex(this.matrix);
    FeatureModule.ensureInitialized();
  }

  @Override
  public ScreenRect bounds() {
    return this.bounds;
  }

  @Override
  public RenderPipeline pipeline() {
    return AngularOutlineRenderer.pipeline;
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
    AngularOutlineRenderer angularOutlineRenderer =
        AngularOutlineRenderer.getAngularOutlineRenderer();
    int intValue = angularOutlineRenderer.reserve(this.angularOutlineCommand);
    if (intValue >= 0) {
      float x = this.angularOutlineCommand.x();
      float y = this.angularOutlineCommand.y();
      float floatValue = this.angularOutlineCommand.x();
      float x2 = floatValue + this.angularOutlineCommand.width();
      float floatValue2 = this.angularOutlineCommand.y();
      float y2 = floatValue2 + this.angularOutlineCommand.height();
      VertexConsumer vertexConsumer = setupVertices2;
      this.applyAngularOutlineRenderState(setupVertices2, x, y, 0, 0, intValue);
      vertexConsumer = setupVertices2;
      this.applyAngularOutlineRenderState(setupVertices2, x, y2, 0, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyAngularOutlineRenderState(setupVertices2, x2, y2, 255, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyAngularOutlineRenderState(setupVertices2, x2, y, 255, 0, intValue);
    }
  }

  private void applyAngularOutlineRenderState(
      VertexConsumer vertexConsumer, float x, float y, int red, int green, int intValue) {
    vertexConsumer.vertex(this.matrix, x, y).color(red, green, 255, 255).lineWidth(intValue + 1);
  }
}
