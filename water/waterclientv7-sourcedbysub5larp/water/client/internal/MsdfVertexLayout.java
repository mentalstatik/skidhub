package water.client.internal;

import net.minecraft.client.render.VertexConsumer;

public final class MsdfVertexLayout {
  private MsdfVertexLayout() {}

  public static void computeAmount(
      MsdfFontData msdfFontData,
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int argb,
      int argb2,
      int argb3,
      int argb4,
      VertexConsumer vertexConsumer) {
    MsdfTextRenderer.ensureInitialized();
    if (msdfFontData != null && text != null && !text.isEmpty() && vertexConsumer != null) {
      float floatValue4 = floatValue;
      float floatValue5 = floatValue2 + msdfFontData.computeAmount(floatValue3);
      float amountWithAmount = msdfFontData.computeAmountWithAmount(floatValue3);
      int intValue = -1;
      int length = text.length();
      int intValue2 = 0;
      while (intValue2 < length) {
        int intValue3 = text.codePointAt(intValue2);
        intValue2 += Character.charCount(intValue3);
        if (intValue3 == 10) {
          floatValue4 = floatValue;
          floatValue5 += amountWithAmount;
          intValue = -1;
        } else {
          MsdfGlyph whitespace = msdfFontData.isWhitespace(intValue3);
          if (intValue != -1) {
            floatValue4 += msdfFontData.computeAmount(intValue, intValue3) * floatValue3;
          }
          if (whitespace.drawable()) {
            float x = floatValue4 + whitespace.planeLeft() * floatValue3;
            float x2 = floatValue4 + whitespace.planeRight() * floatValue3;
            float y = floatValue5 - whitespace.planeTop() * floatValue3;
            float y2 = floatValue5 - whitespace.planeBottom() * floatValue3;
            float u = whitespace.u0();
            float v = whitespace.v0();
            float u2 = whitespace.u1();
            float v2 = whitespace.v1();
            vertexConsumer.vertex(x, y, 0.0F).texture(u, v).color(argb);
            vertexConsumer.vertex(x, y2, 0.0F).texture(u, v2).color(argb4);
            vertexConsumer.vertex(x2, y2, 0.0F).texture(u2, v2).color(argb3);
            vertexConsumer.vertex(x2, y, 0.0F).texture(u2, v).color(argb2);
          }
          floatValue4 += whitespace.advance() * floatValue3;
          intValue = intValue3;
        }
      }
    }
  }
}
