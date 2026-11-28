package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class LineRenderState implements SimpleGuiElementRenderState {
  private final LineCommand lineCommand;
  private final Matrix3x2f matrix;
  private final ScreenRect scissorArea;
  private final ScreenRect bounds;
  private int count;

  private int getLineRenderer() {
    LineRenderer.ensureInitialized();
    if (this.count == -2) {
      LineRenderer lineRenderer = LineRenderer.getLineRenderer();
      this.count = lineRenderer.reserve(this.lineCommand);
    }
    return this.count;
  }

  LineRenderState(Matrix3x2f mat, LineCommand lineCommand2, ScreenRect scissorArea2) {
    LineRenderer.ensureInitialized();
    this.count = -2;
    this.lineCommand = lineCommand2;
    this.matrix = new Matrix3x2f(mat);
    this.scissorArea = scissorArea2;
    int sameAxis =
        (int) Math.floor(Math.min(lineCommand2.x1(), lineCommand2.x2()) - lineCommand2.thickness());
    int otherAxis =
        (int) Math.floor(Math.min(lineCommand2.y1(), lineCommand2.y2()) - lineCommand2.thickness());
    int intValue =
        (int)
            Math.ceil(
                Math.abs(lineCommand2.x2() - lineCommand2.x1()) + lineCommand2.thickness() * 2.0F);
    int intValue2 =
        (int)
            Math.ceil(
                Math.abs(lineCommand2.y2() - lineCommand2.y1()) + lineCommand2.thickness() * 2.0F);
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
    this.getLineRenderer();
    return LineRenderer.pipeline;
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
    int lineRenderer = this.getLineRenderer();
    if (lineRenderer >= 0) {
      float floatValue = this.lineCommand.x1();
      floatValue = Math.min(floatValue, this.lineCommand.x2());
      float x = floatValue - this.lineCommand.thickness();
      floatValue = this.lineCommand.y1();
      floatValue = Math.min(floatValue, this.lineCommand.y2());
      float y = floatValue - this.lineCommand.thickness();
      floatValue = this.lineCommand.x1();
      floatValue = Math.max(floatValue, this.lineCommand.x2());
      float x2 = floatValue + this.lineCommand.thickness();
      floatValue = this.lineCommand.y1();
      floatValue = Math.max(floatValue, this.lineCommand.y2());
      float y2 = floatValue + this.lineCommand.thickness();
      VertexConsumer vertexConsumer = setupVertices2;
      this.applyLineRenderState(setupVertices2, x, y, 0, 0, lineRenderer);
      vertexConsumer = setupVertices2;
      this.applyLineRenderState(setupVertices2, x, y2, 0, 255, lineRenderer);
      vertexConsumer = setupVertices2;
      this.applyLineRenderState(setupVertices2, x2, y2, 255, 255, lineRenderer);
      vertexConsumer = setupVertices2;
      this.applyLineRenderState(setupVertices2, x2, y, 255, 0, lineRenderer);
    }
  }

  private void applyLineRenderState(
      VertexConsumer vertexConsumer, float x, float y, int red, int green, int intValue) {
    vertexConsumer.vertex(this.matrix, x, y).color(red, green, 255, 255).lineWidth(intValue + 1);
  }
}
