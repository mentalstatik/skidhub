package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

public final class ItemRenderState implements SimpleGuiElementRenderState {
  private final Matrix3x2f matrix;
  private final ItemTexture itemTexture;
  private final ScreenRect bounds;
  private final List<ItemRenderState.ItemDraw> itemDraws = new ArrayList<>();

  public ItemRenderState(Matrix3x2f mat, ItemTexture itemTexture2) {
    this.matrix = new Matrix3x2f(mat);
    this.itemTexture = itemTexture2;
    this.bounds = new ScreenRect(0, 0, 10000, 10000);
  }

  public void add(ItemQuad quad2, float x2, float y2, float size2, int color2, float glintAlpha2) {
    this.itemDraws.add(new ItemRenderState.ItemDraw(quad2, x2, y2, size2, color2, glintAlpha2));
  }

  @Override
  public ScreenRect bounds() {
    return this.bounds;
  }

  @Override
  public RenderPipeline pipeline() {
    return ItemRenderer.pipeline;
  }

  @Override
  public ScreenRect scissorArea() {
    return null;
  }

  @Override
  public TextureSetup textureSetup() {
    ItemRenderer.ensureInitialized();
    TextureSetup textureSetup2;
    if (this.itemTexture != null) {
      textureSetup2 = this.itemTexture.textureSetup();
    } else {
      textureSetup2 = TextureSetup.empty();
    }
    return textureSetup2;
  }

  @Override
  public void setupVertices(VertexConsumer setupVertices2) {
    ItemRenderer.ensureInitialized();
    for (ItemRenderState.ItemDraw itemDraw : this.itemDraws) {
      ItemQuad itemQuad = itemDraw.quad();
      float floatValue = itemDraw.x();
      float floatValue2 = itemDraw.y();
      float size2 = itemDraw.size();
      int intValue = itemDraw.color();
      int alpha = intValue >>> 24 & 0xFF;
      int red = intValue >>> 16 & 0xFF;
      int green = intValue >>> 8 & 0xFF;
      int blue = intValue & 0xFF;
      float width = itemDraw.glintAlpha();
      setupVertices2
          .vertex(
              this.matrix, floatValue + itemQuad.x0() * size2, floatValue2 + itemQuad.y0() * size2)
          .texture(itemQuad.u0(), itemQuad.v0())
          .color(red, green, blue, alpha)
          .lineWidth(width);
      setupVertices2
          .vertex(
              this.matrix, floatValue + itemQuad.x1() * size2, floatValue2 + itemQuad.y1() * size2)
          .texture(itemQuad.u1(), itemQuad.v1())
          .color(red, green, blue, alpha)
          .lineWidth(width);
      setupVertices2
          .vertex(
              this.matrix, floatValue + itemQuad.x2() * size2, floatValue2 + itemQuad.y2() * size2)
          .texture(itemQuad.u2(), itemQuad.v2())
          .color(red, green, blue, alpha)
          .lineWidth(width);
      setupVertices2
          .vertex(
              this.matrix, floatValue + itemQuad.x3() * size2, floatValue2 + itemQuad.y3() * size2)
          .texture(itemQuad.u3(), itemQuad.v3())
          .color(red, green, blue, alpha)
          .lineWidth(width);
    }
  }

  public record ItemDraw(ItemQuad quad, float x, float y, float size, int color, float glintAlpha) {
    public ItemQuad quad() {
      return this.quad;
    }

    public float x() {
      return this.x;
    }

    public float y() {
      return this.y;
    }

    public float size() {
      return this.size;
    }

    public int color() {
      return this.color;
    }

    public float glintAlpha() {
      return this.glintAlpha;
    }
  }
}
