package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;
import water.client.module.FeatureModule;

public final class EffectIconRenderState implements SimpleGuiElementRenderState {
  private final Matrix3x2f matrix;
  private final EffectIconTexture effectIconTexture;
  private final List<EffectIconCommand> effectIconCommands;
  private final ScreenRect bounds;

  public EffectIconRenderState(Matrix3x2f mat, EffectIconTexture effectIconTexture2) {
    EffectIconRenderer.ensureInitialized();
    this.effectIconCommands = new ArrayList<>();
    this.matrix = new Matrix3x2f(mat);
    this.effectIconTexture = effectIconTexture2;
    this.bounds = new ScreenRect(0, 0, 10000, 10000);
    FeatureModule.ensureInitialized();
  }

  public void add(EffectIconCommand effectIconCommand) {
    this.effectIconCommands.add(effectIconCommand);
  }

  @Override
  public ScreenRect bounds() {
    return this.bounds;
  }

  @Override
  public RenderPipeline pipeline() {
    return EffectIconRenderer.pipeline;
  }

  @Override
  public ScreenRect scissorArea() {
    return null;
  }

  @Override
  public TextureSetup textureSetup() {
    EffectIconRenderer.ensureInitialized();
    TextureSetup textureSetup2;
    if (this.effectIconTexture != null) {
      textureSetup2 = this.effectIconTexture.textureSetup();
    } else {
      textureSetup2 = TextureSetup.empty();
    }
    return textureSetup2;
  }

  @Override
  public void setupVertices(VertexConsumer setupVertices2) {
    EffectIconRenderer.ensureInitialized();
    for (EffectIconCommand effectIconCommand : this.effectIconCommands) {
      float x = effectIconCommand.x();
      float y = effectIconCommand.y();
      float x2 = effectIconCommand.x() + effectIconCommand.size();
      float y2 = effectIconCommand.y() + effectIconCommand.size();
      int intValue = effectIconCommand.color();
      int alpha = intValue >>> 24 & 0xFF;
      int red = intValue >>> 16 & 0xFF;
      int green = intValue >>> 8 & 0xFF;
      int blue = intValue & 0xFF;
      setupVertices2
          .vertex(this.matrix, x, y)
          .texture(effectIconCommand.u1(), effectIconCommand.v1())
          .color(red, green, blue, alpha);
      setupVertices2
          .vertex(this.matrix, x, y2)
          .texture(effectIconCommand.u1(), effectIconCommand.v2())
          .color(red, green, blue, alpha);
      setupVertices2
          .vertex(this.matrix, x2, y2)
          .texture(effectIconCommand.u2(), effectIconCommand.v2())
          .color(red, green, blue, alpha);
      setupVertices2
          .vertex(this.matrix, x2, y)
          .texture(effectIconCommand.u2(), effectIconCommand.v1())
          .color(red, green, blue, alpha);
    }
  }
}
