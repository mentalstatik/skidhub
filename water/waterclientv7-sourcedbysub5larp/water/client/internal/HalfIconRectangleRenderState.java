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

final class HalfIconRectangleRenderState implements SimpleGuiElementRenderState {
  private final Matrix3x2f matrix;
  private final TextureSetup textureSetup;
  private final ScreenRect bounds;
  private final List<HalfIconRectangleRenderState.IconQuad> iconQuads = new ArrayList<>();

  HalfIconRectangleRenderState(Matrix3x2f mat, TextureSetup textureSetup2) {
    HalfIconRectangleRenderer.ensureInitialized();
    this.matrix = new Matrix3x2f(mat);
    this.textureSetup = textureSetup2 != null ? textureSetup2 : TextureSetup.empty();
    this.bounds = new ScreenRect(0, 0, 10000, 10000);
  }

  public void add(
      HalfIconRectangleCommand halfIconRectangleCommand,
      List<HalfIconRectangleRenderState.IconQuad> list) {
    this.iconQuads.addAll(list);
  }

  @Override
  public ScreenRect bounds() {
    return this.bounds;
  }

  @Override
  public RenderPipeline pipeline() {
    return HalfIconRectangleRenderer.pipeline;
  }

  @Override
  public ScreenRect scissorArea() {
    return null;
  }

  @Override
  public TextureSetup textureSetup() {
    return this.textureSetup;
  }

  @Override
  public void setupVertices(VertexConsumer setupVertices2) {
    HalfIconRectangleRenderer.ensureInitialized();
    for (HalfIconRectangleRenderState.IconQuad iconQuad : this.iconQuads) {
      int intValue = iconQuad.color();
      int alpha = intValue >>> 24 & 0xFF;
      int red = intValue >>> 16 & 0xFF;
      int green = intValue >>> 8 & 0xFF;
      int blue = intValue & 0xFF;
      setupVertices2
          .vertex(this.matrix, iconQuad.x1(), iconQuad.y1())
          .texture(iconQuad.u1(), iconQuad.v1())
          .color(red, green, blue, alpha)
          .lineWidth(1.0F);
      setupVertices2
          .vertex(this.matrix, iconQuad.x2(), iconQuad.y2())
          .texture(iconQuad.u2(), iconQuad.v2())
          .color(red, green, blue, alpha)
          .lineWidth(1.0F);
      setupVertices2
          .vertex(this.matrix, iconQuad.x3(), iconQuad.y3())
          .texture(iconQuad.u3(), iconQuad.v3())
          .color(red, green, blue, alpha)
          .lineWidth(1.0F);
      setupVertices2
          .vertex(this.matrix, iconQuad.x4(), iconQuad.y4())
          .texture(iconQuad.u4(), iconQuad.v4())
          .color(red, green, blue, alpha)
          .lineWidth(1.0F);
    }
  }

  public record IconQuad(
      float x1,
      float y1,
      float u1,
      float v1,
      float x2,
      float y2,
      float u2,
      float v2,
      float x3,
      float y3,
      float u3,
      float v3,
      float x4,
      float y4,
      float u4,
      float v4,
      int color) {
    public IconQuad(
        float x1,
        float y1,
        float u1,
        float v1,
        float x2,
        float y2,
        float u2,
        float v2,
        float x3,
        float y3,
        float u3,
        float v3,
        float x4,
        float y4,
        float u4,
        float v4,
        int color) {
      this.x1 = x1;
      this.y1 = y1;
      this.u1 = u1;
      this.v1 = v1;
      this.x2 = x2;
      this.y2 = y2;
      HalfIconRectangleRenderer.ensureInitialized();
      this.u2 = u2;
      this.v2 = v2;
      this.x3 = x3;
      this.y3 = y3;
      this.u3 = u3;
      this.v3 = v3;
      this.x4 = x4;
      this.y4 = y4;
      this.u4 = u4;
      this.v4 = v4;
      this.color = color;
      FeatureModule.ensureInitialized();
    }

    public float x1() {
      return this.x1;
    }

    public float y1() {
      return this.y1;
    }

    public float u1() {
      return this.u1;
    }

    public float v1() {
      return this.v1;
    }

    public float x2() {
      return this.x2;
    }

    public float y2() {
      return this.y2;
    }

    public float u2() {
      return this.u2;
    }

    public float v2() {
      return this.v2;
    }

    public float x3() {
      return this.x3;
    }

    public float y3() {
      return this.y3;
    }

    public float u3() {
      return this.u3;
    }

    public float v3() {
      return this.v3;
    }

    public float x4() {
      return this.x4;
    }

    public float y4() {
      return this.y4;
    }

    public float u4() {
      return this.u4;
    }

    public float v4() {
      return this.v4;
    }

    public int color() {
      return this.color;
    }
  }
}
