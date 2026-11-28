package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class TextAtlasRenderState implements SimpleGuiElementRenderState {
  private final Matrix3x2f matrix;
  private final FontAtlasPage fontAtlasPage;
  private final ScreenRect scissorArea;
  private final RenderPipeline pipeline;
  private final List<GlyphQuad> glyphQuads = new ArrayList<>(128);
  private float amount;
  private float primaryAmount;
  private float rainGradient;
  private float rainGradientAmount;

  TextAtlasRenderState(
      Matrix3x2f mat,
      FontAtlasPage fontAtlasPage2,
      ScreenRect scissorArea2,
      RenderPipeline pipeline2) {
    this.amount = Float.MAX_VALUE;
    this.primaryAmount = Float.MAX_VALUE;
    this.rainGradient = -3.4028235E38F;
    this.rainGradientAmount = -3.4028235E38F;
    this.matrix = new Matrix3x2f(mat);
    this.fontAtlasPage = fontAtlasPage2;
    this.scissorArea = scissorArea2;
    this.pipeline = pipeline2;
  }

  private float max(float floatValue) {
    return Math.max(0.0F, Math.min(1.0F, floatValue));
  }

  void add(
      List<PositionedGlyph> list,
      float floatValue,
      float floatValue2,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      boolean flag,
      boolean flag2,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      float floatValue10,
      boolean flag3) {
    FontRenderer.ensureInitialized();
    boolean flag4 = Math.abs(floatValue3) < 0.001F;
    if (flag4 && flag3) {
      floatValue = TextMetrics.quantizeFontSize(floatValue);
      floatValue2 = TextMetrics.quantizeFontSize(floatValue2);
    }
    float floatValue11 = (float) Math.toRadians(floatValue3);
    float floatValue12 = (float) Math.sin(floatValue11);
    float floatValue13 = (float) Math.cos(floatValue11);
    for (PositionedGlyph positionedGlyph : list) {
      float floatValue14 = positionedGlyph.x0() + floatValue;
      float floatValue15 = positionedGlyph.y0() + floatValue2;
      float floatValue16 = positionedGlyph.x1() + floatValue;
      float floatValue17 = positionedGlyph.y1() + floatValue2;
      float[] amountArray =
          this.computeAmountArray(
              floatValue14, floatValue15, floatValue4, floatValue5, floatValue12, floatValue13);
      float[] amountArray2 =
          this.computeAmountArray(
              floatValue14, floatValue17, floatValue4, floatValue5, floatValue12, floatValue13);
      float[] amountArray3 =
          this.computeAmountArray(
              floatValue16, floatValue17, floatValue4, floatValue5, floatValue12, floatValue13);
      float[] amountArray4 =
          this.computeAmountArray(
              floatValue16, floatValue15, floatValue4, floatValue5, floatValue12, floatValue13);
      var glyphQuads2 = this.glyphQuads;
      float x0 = amountArray[0];
      float y0 = amountArray[1];
      float x1 = amountArray2[0];
      float y1 = amountArray2[1];
      float x2 = amountArray3[0];
      float y2 = amountArray3[1];
      float x3 = amountArray4[0];
      float y3 = amountArray4[1];
      float u0 = positionedGlyph.u0();
      float v0 = positionedGlyph.v0();
      float u1 = positionedGlyph.u1();
      float v1 = positionedGlyph.v1();
      float floatValue18 = amountArray[0];
      int amount2 =
          this.computeAmount(
              intValue,
              floatValue18,
              flag,
              flag2,
              floatValue6,
              floatValue7,
              floatValue8,
              floatValue9,
              floatValue10);
      float floatValue19 = amountArray4[0];
      int amount3 =
          this.computeAmount(
              intValue2,
              floatValue19,
              flag,
              flag2,
              floatValue6,
              floatValue7,
              floatValue8,
              floatValue9,
              floatValue10);
      float floatValue20 = amountArray3[0];
      int amount4 =
          this.computeAmount(
              intValue3,
              floatValue20,
              flag,
              flag2,
              floatValue6,
              floatValue7,
              floatValue8,
              floatValue9,
              floatValue10);
      float floatValue21 = amountArray2[0];
      glyphQuads2.add(
          new GlyphQuad(
              x0,
              y0,
              x1,
              y1,
              x2,
              y2,
              x3,
              y3,
              u0,
              v0,
              u1,
              v1,
              amount2,
              amount3,
              amount4,
              this.computeAmount(
                  intValue4,
                  floatValue21,
                  flag,
                  flag2,
                  floatValue6,
                  floatValue7,
                  floatValue8,
                  floatValue9,
                  floatValue10)));
      float floatValue22 = amountArray[0];
      float floatValue23 = amountArray[1];
      this.updateAmount(floatValue22, floatValue23);
      floatValue22 = amountArray2[0];
      float floatValue25 = amountArray2[1];
      this.updateAmount(floatValue22, floatValue25);
      floatValue22 = amountArray3[0];
      float floatValue27 = amountArray3[1];
      this.updateAmount(floatValue22, floatValue27);
      floatValue22 = amountArray4[0];
      float floatValue29 = amountArray4[1];
      this.updateAmount(floatValue22, floatValue29);
    }
  }

  private float[] computeAmountArray(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    return new float[] {
      floatValue3
          + (floatValue - floatValue3) * floatValue6
          - (floatValue2 - floatValue4) * floatValue5,
      floatValue4
          + (floatValue - floatValue3) * floatValue5
          + (floatValue2 - floatValue4) * floatValue6
    };
  }

  private void updateAmount(float floatValue, float floatValue2) {
    this.amount = Math.min(this.amount, floatValue);
    this.primaryAmount = Math.min(this.primaryAmount, floatValue2);
    this.rainGradient = Math.max(this.rainGradient, floatValue);
    this.rainGradientAmount = Math.max(this.rainGradientAmount, floatValue2);
  }

  @Override
  public ScreenRect bounds() {
    FontRenderer.ensureInitialized();
    if (this.glyphQuads.isEmpty()) {
      return new ScreenRect(0, 0, 1, 1);
    }
    int sameAxis = (int) Math.floor(this.amount);
    int otherAxis = (int) Math.floor(this.primaryAmount);
    int width = Math.max(1, (int) Math.ceil(this.rainGradient - this.amount));
    int height = Math.max(1, (int) Math.ceil(this.rainGradientAmount - this.primaryAmount));
    ScreenRect screenRect = new ScreenRect(sameAxis, otherAxis, width, height);
    ScreenRect other = screenRect.transformEachVertex(this.matrix);
    if (this.scissorArea == null) {
      screenRect = other;
    } else {
      screenRect = this.scissorArea.intersection(other);
    }
    return screenRect;
  }

  @Override
  public RenderPipeline pipeline() {
    return this.pipeline;
  }

  @Override
  public ScreenRect scissorArea() {
    return this.scissorArea;
  }

  @Override
  public TextureSetup textureSetup() {
    return this.fontAtlasPage.textureSetup();
  }

  @Override
  public void setupVertices(VertexConsumer setupVertices2) {
    FontRenderer.ensureInitialized();
    for (GlyphQuad glyphQuad : this.glyphQuads) {
      float floatValue = glyphQuad.x0();
      float floatValue2 = glyphQuad.y0();
      float floatValue3 = glyphQuad.u0();
      int argb = glyphQuad.colorTopLeft();
      float v = glyphQuad.v0();
      TextAtlasRenderState textAtlasRenderState = this;
      VertexConsumer vertexConsumer = setupVertices2;
      this.applyTextAtlasRenderState(setupVertices2, floatValue, floatValue2, floatValue3, v, argb);
      floatValue = glyphQuad.x1();
      floatValue2 = glyphQuad.y1();
      floatValue3 = glyphQuad.u0();
      int argb2 = glyphQuad.colorBottomLeft();
      float v2 = glyphQuad.v1();
      textAtlasRenderState = this;
      vertexConsumer = setupVertices2;
      this.applyTextAtlasRenderState(
          setupVertices2, floatValue, floatValue2, floatValue3, v2, argb2);
      floatValue = glyphQuad.x2();
      floatValue2 = glyphQuad.y2();
      floatValue3 = glyphQuad.u1();
      int argb3 = glyphQuad.colorBottomRight();
      float v3 = glyphQuad.v1();
      textAtlasRenderState = this;
      vertexConsumer = setupVertices2;
      this.applyTextAtlasRenderState(
          setupVertices2, floatValue, floatValue2, floatValue3, v3, argb3);
      floatValue = glyphQuad.x3();
      floatValue2 = glyphQuad.y3();
      floatValue3 = glyphQuad.u1();
      int argb4 = glyphQuad.colorTopRight();
      float v4 = glyphQuad.v0();
      textAtlasRenderState = this;
      vertexConsumer = setupVertices2;
      this.applyTextAtlasRenderState(
          setupVertices2, floatValue, floatValue2, floatValue3, v4, argb4);
    }
  }

  private void applyTextAtlasRenderState(
      VertexConsumer vertexConsumer, float x, float y, float u, float v, int argb) {
    vertexConsumer.vertex(this.matrix, x, y).texture(u, v).color(argb);
  }

  private int computeAmount(
      int intValue,
      float floatValue,
      boolean flag,
      boolean flag2,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    FontRenderer.ensureInitialized();
    if ((flag || flag2)
        && !(floatValue4 <= 0.0F)
        && !(floatValue3 <= floatValue2)
        && (!(floatValue5 <= 0.001F) || !(floatValue6 <= 0.001F))) {
      float floatValue7 = 1.0F;
      if (flag) {
        float floatValue8 = (floatValue - floatValue2) / floatValue4;
        float floatValue9 = this.max(floatValue8);
        float amount2 = this.computeAmount(floatValue9);
        floatValue7 = Math.min(1.0F, 1.0F - this.max(floatValue5) * (1.0F - amount2));
      }
      if (flag2) {
        float floatValue10 = (floatValue3 - floatValue) / floatValue4;
        float floatValue11 = this.max(floatValue10);
        float amount3 = this.computeAmount(floatValue11);
        floatValue7 = Math.min(floatValue7, 1.0F - this.max(floatValue6) * (1.0F - amount3));
      }
      return Math.round((intValue >>> 24 & 0xFF) * floatValue7) << 24 | intValue & 16777215;
    } else {
      return intValue;
    }
  }

  private float computeAmount(float floatValue) {
    return floatValue * floatValue * (3.0F - 2.0F * floatValue);
  }
}
