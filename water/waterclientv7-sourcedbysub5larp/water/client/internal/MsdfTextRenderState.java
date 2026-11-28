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

final class MsdfTextRenderState implements SimpleGuiElementRenderState {
  private final Matrix3x2f matrix;
  private final TextureSetup textureSetup;
  private final ScreenRect scissorArea;
  private final boolean enabled;
  private final boolean primaryEnabled;
  private final List<MsdfTextRenderState.GlyphQuad> glyphQuads;
  private float amount;
  private float primaryAmount;
  private float rainGradient;
  private float rainGradientAmount;

  MsdfTextRenderState(
      Matrix3x2f mat,
      TextureSetup textureSetup2,
      ScreenRect scissorArea2,
      boolean enabled2,
      boolean primaryEnabled2) {
    this.glyphQuads = new ArrayList<>(128);
    this.amount = Float.MAX_VALUE;
    this.primaryAmount = Float.MAX_VALUE;
    this.rainGradient = -3.4028235E38F;
    this.rainGradientAmount = -3.4028235E38F;
    this.matrix = new Matrix3x2f(mat);
    this.textureSetup = textureSetup2;
    this.scissorArea = scissorArea2;
    this.enabled = enabled2;
    this.primaryEnabled = primaryEnabled2;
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
    MsdfTextRenderer.ensureInitialized();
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
    MsdfTextRenderer.ensureInitialized();
    if (this.primaryEnabled) {
      return MsdfTextRenderer.pipeline;
    }
    return this.enabled
        ? MsdfTextRenderer.pipelineMsdfShimmerRenderPipeline
        : MsdfTextRenderer.pipelineMsdfTextRenderPipeline;
  }

  @Override
  public ScreenRect scissorArea() {
    return this.scissorArea;
  }

  @Override
  public TextureSetup textureSetup() {
    return this.textureSetup;
  }

  @Override
  public void setupVertices(VertexConsumer setupVertices2) {
    MsdfTextRenderer.ensureInitialized();
    if (!this.enabled) {
      if (!this.primaryEnabled) {
        for (MsdfTextRenderState.GlyphQuad glyphQuad : this.glyphQuads) {
          float floatValue = glyphQuad.x0();
          float floatValue2 = glyphQuad.y0();
          float floatValue3 = glyphQuad.u0();
          int argb = glyphQuad.colorTopLeft();
          float v = glyphQuad.v0();
          MsdfTextRenderState msdfTextRenderState = this;
          VertexConsumer vertexConsumer = setupVertices2;
          this.applyMsdfTextRenderState(
              setupVertices2, floatValue, floatValue2, floatValue3, v, argb);
          floatValue = glyphQuad.x1();
          floatValue2 = glyphQuad.y1();
          floatValue3 = glyphQuad.u0();
          int argb2 = glyphQuad.colorBottomLeft();
          float v2 = glyphQuad.v1();
          msdfTextRenderState = this;
          vertexConsumer = setupVertices2;
          this.applyMsdfTextRenderState(
              setupVertices2, floatValue, floatValue2, floatValue3, v2, argb2);
          floatValue = glyphQuad.x2();
          floatValue2 = glyphQuad.y2();
          floatValue3 = glyphQuad.u1();
          int argb3 = glyphQuad.colorBottomRight();
          float v3 = glyphQuad.v1();
          msdfTextRenderState = this;
          vertexConsumer = setupVertices2;
          this.applyMsdfTextRenderState(
              setupVertices2, floatValue, floatValue2, floatValue3, v3, argb3);
          floatValue = glyphQuad.x3();
          floatValue2 = glyphQuad.y3();
          floatValue3 = glyphQuad.u1();
          int argb4 = glyphQuad.colorTopRight();
          float v4 = glyphQuad.v0();
          msdfTextRenderState = this;
          vertexConsumer = setupVertices2;
          this.applyMsdfTextRenderState(
              setupVertices2, floatValue, floatValue2, floatValue3, v4, argb4);
        }
        return;
      }
    }
    for (MsdfTextRenderState.GlyphQuad glyphQuad2 : this.glyphQuads) {
      float floatValue4 = glyphQuad2.x0();
      float floatValue5 = glyphQuad2.y0();
      float floatValue6 = glyphQuad2.u0();
      float floatValue7 = glyphQuad2.v0();
      float width = glyphQuad2.l0();
      int argb5 = glyphQuad2.colorTopLeft();
      MsdfTextRenderState msdfTextRenderState2 = this;
      VertexConsumer vertexConsumer6 = setupVertices2;
      this.applyMsdfTextRenderState(
          setupVertices2, floatValue4, floatValue5, floatValue6, floatValue7, argb5, width);
      floatValue4 = glyphQuad2.x1();
      floatValue5 = glyphQuad2.y1();
      floatValue6 = glyphQuad2.u0();
      floatValue7 = glyphQuad2.v1();
      float width2 = glyphQuad2.l0();
      int argb6 = glyphQuad2.colorBottomLeft();
      msdfTextRenderState2 = this;
      vertexConsumer6 = setupVertices2;
      this.applyMsdfTextRenderState(
          setupVertices2, floatValue4, floatValue5, floatValue6, floatValue7, argb6, width2);
      floatValue4 = glyphQuad2.x2();
      floatValue5 = glyphQuad2.y2();
      floatValue6 = glyphQuad2.u1();
      floatValue7 = glyphQuad2.v1();
      float width3 = glyphQuad2.l1();
      int argb7 = glyphQuad2.colorBottomRight();
      msdfTextRenderState2 = this;
      vertexConsumer6 = setupVertices2;
      this.applyMsdfTextRenderState(
          setupVertices2, floatValue4, floatValue5, floatValue6, floatValue7, argb7, width3);
      floatValue4 = glyphQuad2.x3();
      floatValue5 = glyphQuad2.y3();
      floatValue6 = glyphQuad2.u1();
      floatValue7 = glyphQuad2.v0();
      float width4 = glyphQuad2.l1();
      int argb8 = glyphQuad2.colorTopRight();
      msdfTextRenderState2 = this;
      vertexConsumer6 = setupVertices2;
      this.applyMsdfTextRenderState(
          setupVertices2, floatValue4, floatValue5, floatValue6, floatValue7, argb8, width4);
    }
  }

  private void applyMsdfTextRenderState(
      VertexConsumer vertexConsumer, float x, float y, float u, float v, int argb) {
    vertexConsumer.vertex(this.matrix, x, y).texture(u, v).color(argb);
  }

  void addGlyph(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float u02,
      float v02,
      float u12,
      float v12,
      int colorTopLeft2,
      int colorTopRight2,
      int colorBottomRight2,
      int colorBottomLeft2,
      float l02,
      float l12,
      float floatValue5,
      float floatValue6,
      float floatValue7) {
    float x02 = floatValue;
    MsdfTextRenderer.ensureInitialized();
    float y02 = floatValue2;
    float x12 = floatValue;
    float y12 = floatValue4;
    float x22 = floatValue3;
    float y22 = floatValue4;
    float x32 = floatValue3;
    float y32 = floatValue2;
    if (Math.abs(floatValue5) >= 0.001F) {
      float floatValue8 = (float) Math.toRadians(floatValue5);
      float floatValue9 = (float) Math.sin(floatValue8);
      float floatValue10 = (float) Math.cos(floatValue8);
      float[] amountArray =
          this.computeAmountArray(x02, y02, floatValue6, floatValue7, floatValue9, floatValue10);
      float[] amountArray2 =
          this.computeAmountArray(x12, y12, floatValue6, floatValue7, floatValue9, floatValue10);
      float[] amountArray3 =
          this.computeAmountArray(x22, y22, floatValue6, floatValue7, floatValue9, floatValue10);
      float[] amountArray4 =
          this.computeAmountArray(x32, y32, floatValue6, floatValue7, floatValue9, floatValue10);
      x02 = amountArray[0];
      y02 = amountArray[1];
      x12 = amountArray2[0];
      y12 = amountArray2[1];
      x22 = amountArray3[0];
      y22 = amountArray3[1];
      x32 = amountArray4[0];
      y32 = amountArray4[1];
    }
    this.glyphQuads.add(
        new MsdfTextRenderState.GlyphQuad(
            x02,
            y02,
            x12,
            y12,
            x22,
            y22,
            x32,
            y32,
            u02,
            v02,
            u12,
            v12,
            colorTopLeft2,
            colorTopRight2,
            colorBottomRight2,
            colorBottomLeft2,
            l02,
            l12));
    MsdfTextRenderState msdfTextRenderState = this;
    this.updateAmount(x02, y02);
    msdfTextRenderState = this;
    this.updateAmount(x12, y12);
    msdfTextRenderState = this;
    this.updateAmount(x22, y22);
    msdfTextRenderState = this;
    this.updateAmount(x32, y32);
  }

  private void applyMsdfTextRenderState(
      VertexConsumer vertexConsumer, float x, float y, float u, float v, int argb, float width) {
    vertexConsumer.vertex(this.matrix, x, y).texture(u, v).color(argb).lineWidth(width);
  }

  public record GlyphQuad(
      float x0,
      float y0,
      float x1,
      float y1,
      float x2,
      float y2,
      float x3,
      float y3,
      float u0,
      float v0,
      float u1,
      float v1,
      int colorTopLeft,
      int colorTopRight,
      int colorBottomRight,
      int colorBottomLeft,
      float l0,
      float l1) {
    public GlyphQuad(
        float x0,
        float y0,
        float x1,
        float y1,
        float x2,
        float y2,
        float x3,
        float y3,
        float u0,
        float v0,
        float u1,
        float v1,
        int colorTopLeft,
        int colorTopRight,
        int colorBottomRight,
        int colorBottomLeft,
        float l0,
        float l1) {
      this.x0 = x0;
      this.y0 = y0;
      this.x1 = x1;
      this.y1 = y1;
      this.x2 = x2;
      this.y2 = y2;
      this.x3 = x3;
      this.y3 = y3;
      this.u0 = u0;
      this.v0 = v0;
      MsdfTextRenderer.ensureInitialized();
      this.u1 = u1;
      this.v1 = v1;
      this.colorTopLeft = colorTopLeft;
      this.colorTopRight = colorTopRight;
      this.colorBottomRight = colorBottomRight;
      this.colorBottomLeft = colorBottomLeft;
      this.l0 = l0;
      this.l1 = l1;
      FeatureModule.ensureInitialized();
    }

    public float x0() {
      return this.x0;
    }

    public float y0() {
      return this.y0;
    }

    public float x1() {
      return this.x1;
    }

    public float y1() {
      return this.y1;
    }

    public float x2() {
      return this.x2;
    }

    public float y2() {
      return this.y2;
    }

    public float x3() {
      return this.x3;
    }

    public float y3() {
      return this.y3;
    }

    public float u0() {
      return this.u0;
    }

    public float v0() {
      return this.v0;
    }

    public float u1() {
      return this.u1;
    }

    public float v1() {
      return this.v1;
    }

    public int colorTopLeft() {
      return this.colorTopLeft;
    }

    public int colorTopRight() {
      return this.colorTopRight;
    }

    public int colorBottomRight() {
      return this.colorBottomRight;
    }

    public int colorBottomLeft() {
      return this.colorBottomLeft;
    }

    public float l0() {
      return this.l0;
    }

    public float l1() {
      return this.l1;
    }
  }
}
