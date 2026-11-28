package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class ColorPickerRenderState implements SimpleGuiElementRenderState {
  private final ColorPickerCommand colorPickerCommand;
  private final Matrix3x2f matrix;
  private final ScreenRect scissorArea;
  private final ScreenRect bounds;

  ColorPickerRenderState(
      Matrix3x2f mat, ColorPickerCommand colorPickerCommand2, ScreenRect scissorArea2) {
    ColorPickerRenderer.ensureInitialized();
    this.colorPickerCommand = colorPickerCommand2;
    this.matrix = new Matrix3x2f(mat);
    this.scissorArea = scissorArea2;
    int sameAxis = (int) Math.floor(colorPickerCommand2.x());
    int otherAxis = (int) Math.floor(colorPickerCommand2.y());
    int width = (int) Math.ceil(colorPickerCommand2.w());
    int height = (int) Math.ceil(colorPickerCommand2.h());
    ScreenRect screenRect = new ScreenRect(sameAxis, otherAxis, width, height);
    ScreenRect other = screenRect.transformEachVertex(this.matrix);
    this.bounds = scissorArea2 == null ? other : scissorArea2.intersection(other);
  }

  @Override
  public ScreenRect bounds() {
    return this.bounds;
  }

  @Override
  public RenderPipeline pipeline() {
    return ColorPickerRenderer.pipeline;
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
    ColorPickerRenderer colorPickerRenderer = ColorPickerRenderer.getColorPickerRenderer();
    int intValue = colorPickerRenderer.reserve(this.colorPickerCommand);
    if (intValue >= 0) {
      float x = this.colorPickerCommand.x();
      float y = this.colorPickerCommand.y();
      float floatValue = this.colorPickerCommand.x();
      float x2 = floatValue + this.colorPickerCommand.w();
      float floatValue2 = this.colorPickerCommand.y();
      float y2 = floatValue2 + this.colorPickerCommand.h();
      VertexConsumer vertexConsumer = setupVertices2;
      this.applyColorPickerRenderState(setupVertices2, x, y, 0, 0, intValue);
      vertexConsumer = setupVertices2;
      this.applyColorPickerRenderState(setupVertices2, x, y2, 0, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyColorPickerRenderState(setupVertices2, x2, y2, 255, 255, intValue);
      vertexConsumer = setupVertices2;
      this.applyColorPickerRenderState(setupVertices2, x2, y, 255, 0, intValue);
    }
  }

  private void applyColorPickerRenderState(
      VertexConsumer vertexConsumer, float x, float y, int red, int green, int intValue) {
    vertexConsumer.vertex(this.matrix, x, y).color(red, green, 255, 255).lineWidth(intValue + 1);
  }
}
