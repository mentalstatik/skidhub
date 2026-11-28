package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class SectorMaskRenderState implements SimpleGuiElementRenderState {
  private final SectorMaskCommand sectorMaskCommand;
  private final Matrix3x2f matrix;
  private final ScreenRect scissorArea;
  private final ScreenRect bounds;

  SectorMaskRenderState(
      Matrix3x2f mat, SectorMaskCommand sectorMaskCommand2, ScreenRect scissorArea2) {
    this.sectorMaskCommand = sectorMaskCommand2;
    this.matrix = new Matrix3x2f(mat);
    this.scissorArea = scissorArea2;
    int sameAxis = (int) Math.floor(sectorMaskCommand2.x() - sectorMaskCommand2.size() * 0.5F);
    SectorMaskRenderer.ensureInitialized();
    int otherAxis = (int) Math.floor(sectorMaskCommand2.y() - sectorMaskCommand2.size() * 0.5F);
    int intValue = (int) Math.ceil(sectorMaskCommand2.size());
    ScreenRect screenRect =
        new ScreenRect(sameAxis, otherAxis, Math.max(1, intValue), Math.max(1, intValue));
    ScreenRect other = screenRect.transformEachVertex(this.matrix);
    this.bounds = scissorArea2 == null ? other : scissorArea2.intersection(other);
  }

  @Override
  public ScreenRect bounds() {
    return this.bounds;
  }

  @Override
  public RenderPipeline pipeline() {
    return SectorMaskRenderer.pipeline;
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
    SectorMaskRenderer sectorMaskRenderer = SectorMaskRenderer.getSectorMaskRenderer();
    int intValue = sectorMaskRenderer.reserve(this.sectorMaskCommand);
    if (intValue >= 0) {
      float floatValue = this.sectorMaskCommand.x();
      float x = floatValue - this.sectorMaskCommand.size() * 0.5F;
      float floatValue2 = this.sectorMaskCommand.y();
      float y = floatValue2 - this.sectorMaskCommand.size() * 0.5F;
      float floatValue3 = this.sectorMaskCommand.x();
      float x2 = floatValue3 + this.sectorMaskCommand.size() * 0.5F;
      float floatValue4 = this.sectorMaskCommand.y();
      float y2 = floatValue4 + this.sectorMaskCommand.size() * 0.5F;
      VertexConsumer vertexConsumer = setupVertices2;
      this.applySectorMaskRenderState(setupVertices2, x, y, 0, 0, intValue);
      vertexConsumer = setupVertices2;
      this.applySectorMaskRenderState(setupVertices2, x, y2, 0, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applySectorMaskRenderState(setupVertices2, x2, y2, 255, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applySectorMaskRenderState(setupVertices2, x2, y, 255, 0, intValue);
    }
  }

  private void applySectorMaskRenderState(
      VertexConsumer vertexConsumer, float x, float y, int red, int green, int intValue) {
    vertexConsumer.vertex(this.matrix, x, y).color(red, green, 255, 255).lineWidth(intValue + 1);
  }
}
