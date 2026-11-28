package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class ArcDividerRenderState implements SimpleGuiElementRenderState {
  private final ArcDividerCommand arcDividerCommand;
  private final Matrix3x2f matrix;
  private final ScreenRect scissorArea;
  private final ScreenRect bounds;

  ArcDividerRenderState(
      Matrix3x2f mat, ArcDividerCommand arcDividerCommand2, ScreenRect scissorArea2) {
    this.arcDividerCommand = arcDividerCommand2;
    this.matrix = new Matrix3x2f(mat);
    ArcDividerRenderer.ensureInitialized();
    this.scissorArea = scissorArea2;
    int sameAxis = (int) Math.floor(arcDividerCommand2.x() - arcDividerCommand2.halfWidth());
    int otherAxis = (int) Math.floor(arcDividerCommand2.y() - arcDividerCommand2.lift());
    int intValue = (int) Math.ceil(arcDividerCommand2.halfWidth() * 2.0F);
    int intValue2 =
        (int)
            Math.ceil(
                arcDividerCommand2.lift()
                    + arcDividerCommand2.thickness()
                    + arcDividerCommand2.feather() * 2.0F);
    ScreenRect screenRect =
        new ScreenRect(sameAxis, otherAxis, Math.max(1, intValue), Math.max(1, intValue2));
    ScreenRect other = screenRect.transformEachVertex(this.matrix);
    this.bounds = scissorArea2 == null ? other : scissorArea2.intersection(other);
  }

  @Override
  public ScreenRect bounds() {
    return this.bounds;
  }

  @Override
  public RenderPipeline pipeline() {
    return ArcDividerRenderer.pipeline;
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
    ArcDividerRenderer arcDividerRenderer = ArcDividerRenderer.getArcDividerRenderer();
    int intValue = arcDividerRenderer.reserve(this.arcDividerCommand);
    if (intValue >= 0) {
      float floatValue = this.arcDividerCommand.x();
      float x = floatValue - this.arcDividerCommand.halfWidth();
      float floatValue2 = this.arcDividerCommand.y();
      float y = floatValue2 - this.arcDividerCommand.lift();
      float floatValue3 = this.arcDividerCommand.x();
      float x2 = floatValue3 + this.arcDividerCommand.halfWidth();
      float floatValue4 = this.arcDividerCommand.y();
      float floatValue5 = floatValue4 + this.arcDividerCommand.thickness();
      float y2 = floatValue5 + this.arcDividerCommand.feather();
      VertexConsumer vertexConsumer = setupVertices2;
      this.applyArcDividerRenderState(setupVertices2, x, y, 0, 0, intValue);
      vertexConsumer = setupVertices2;
      this.applyArcDividerRenderState(setupVertices2, x, y2, 0, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyArcDividerRenderState(setupVertices2, x2, y2, 255, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyArcDividerRenderState(setupVertices2, x2, y, 255, 0, intValue);
    }
  }

  private void applyArcDividerRenderState(
      VertexConsumer vertexConsumer, float x, float y, int red, int green, int intValue) {
    vertexConsumer.vertex(this.matrix, x, y).color(red, green, 255, 255).lineWidth(intValue + 1);
  }
}
