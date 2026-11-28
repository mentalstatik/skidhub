package water.client.internal;

import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class MsdfLayout {
  private static final float[] AMOUNT_ARRAY;
  private final GlRenderBackend glRenderBackend;
  private final MsdfFont msdfFont;

  public MsdfLayout(GlRenderBackend glRenderBackend2, MsdfFont msdfFont2) {
    this.glRenderBackend = Objects.requireNonNull(glRenderBackend2, "backend");
    this.msdfFont = Objects.requireNonNull(msdfFont2, "font");
  }

  public void getPrimaryAmount(
      float floatValue, float floatValue2, float floatValue3, String text, int intValue) {
    this.getPrimaryAmount(floatValue, floatValue2, floatValue3, text, intValue, "l", AMOUNT_ARRAY);
  }

  public void getPrimaryAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      String text,
      int intValue,
      float[] floatValues) {
    this.getPrimaryAmount(floatValue, floatValue2, floatValue3, text, intValue, "l", floatValues);
  }

  public void getPrimaryAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      String text,
      int intValue,
      String text2) {
    this.getPrimaryAmount(
        floatValue, floatValue2, floatValue3, text, intValue, text2, AMOUNT_ARRAY);
  }

  public void getPrimaryAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      String text,
      int intValue,
      String text2,
      float[] floatValues) {
    FontRegistry.ensureInitialized();
    if (!(floatValue3 <= 0.0F)) {
      if (!(text == null ? "" : text).isEmpty()) {
        float[] floatValues2 =
            floatValues != null && floatValues.length >= 6 ? floatValues : AMOUNT_ARRAY;
        float floatValue4 = floatValue3 / Math.max(1.0E-6F, this.msdfFont.getPrimaryAmount());
        float floatValue5 = this.msdfFont.getSecondaryAmount() * floatValue4;
        float floatValue6 = floatValue2;
        String text3 = text2 == null ? "l" : text2.toLowerCase();
        int count = this.msdfFont.getCount();
        float amount2 = this.msdfFont.getAmount();
        String[] textArray = (text == null ? "" : text).split("\\n", -1);
        for (String text4 : textArray) {
          float glyph = this.computeGlyph(text4, floatValue4);
          float floatValue7 = floatValue;
          if ("c".equals(text3)) {
            floatValue7 = floatValue - glyph * 0.5F;
          } else if ("r".equals(text3)) {
            floatValue7 = floatValue - glyph;
          }
          this.computeGlyph(
              floatValue7, floatValue6, floatValue4, text4, intValue, floatValues2, count, amount2);
          floatValue6 += floatValue5;
        }
      }
    }
  }

  private void computeGlyph(
      float floatValue,
      float floatValue2,
      float floatValue3,
      String text,
      int intValue,
      float[] floatValues,
      int intValue2,
      float floatValue4) {
    FontRegistry.ensureInitialized();
    if (!text.isEmpty()) {
      float floatValue5 = floatValue;
      int intValue3 = -1;
      int intValue4 = 0;
      while (intValue4 < text.length()) {
        char character = text.charAt(intValue4);
        if (character == '\\'
            && intValue4 + 9 < text.length()
            && text.charAt(intValue4 + 1) == 'c') {
          intValue4 += 10;
        } else {
          int intValue5 = text.codePointAt(intValue4);
          int intValue6 = Character.charCount(intValue5);
          intValue4 += intValue6;
          MsdfFont.Glyph glyph = this.msdfFont.computeGlyph(intValue5);
          int intValue7 = intValue5;
          if (glyph == null) {
            glyph = this.msdfFont.computeGlyph(63);
            intValue7 = 63;
            if (glyph == null) {
              continue;
            }
          }
          if (intValue3 != -1) {
            floatValue5 += this.msdfFont.getOrDefault(intValue3, intValue7) * floatValue3;
          }
          if (glyph.enabled) {
            float floatValue6 = floatValue5 + glyph.primaryAmount * floatValue3;
            float floatValue7 = floatValue2 - glyph.quaternaryAmount * floatValue3;
            float floatValue8 = floatValue5 + glyph.tertiaryAmount * floatValue3;
            float floatValue9 = floatValue2 - glyph.secondaryAmount * floatValue3;
            if ((floatValue8 - floatValue6) > 0.0F && (floatValue9 - floatValue7) > 0.0F) {
              this.glRenderBackend.applyGlRenderBackendAndComputeCount(
                  intValue2,
                  floatValue4,
                  floatValue6,
                  floatValue7,
                  (floatValue8 - floatValue6),
                  (floatValue9 - floatValue7),
                  glyph.quinaryAmount,
                  glyph.octonaryAmount,
                  glyph.septenaryAmount,
                  glyph.senaryAmount,
                  intValue,
                  floatValues);
            }
          }
          floatValue5 += glyph.amount * floatValue3;
          intValue3 = intValue7;
        }
      }
    }
  }

  public MsdfLayout.Bounds getPrimaryAmount(String text, float floatValue) {
    FontRegistry.ensureInitialized();
    if (floatValue <= 0.0F) {
      return new MsdfLayout.Bounds();
    }
    if ((text == null ? "" : text).isEmpty()) {
      return new MsdfLayout.Bounds();
    }
    float floatValue2 = floatValue / Math.max(1.0E-6F, this.msdfFont.getPrimaryAmount());
    float floatValue3 = this.msdfFont.getSecondaryAmount() * floatValue2;
    String[] textArray = (text == null ? "" : text).split("\\n", -1);
    float floatValue4 = 0.0F;
    for (String text2 : textArray) {
      floatValue4 = Math.max(floatValue4, this.computeGlyph(text2, floatValue2));
    }
    float floatValue5 = Math.max(floatValue3 * textArray.length, floatValue3);
    return new MsdfLayout.Bounds(
        floatValue4, floatValue5, this.msdfFont.getTertiaryAmount() * floatValue2);
  }

  private float computeGlyph(String text, float floatValue) {
    FontRegistry.ensureInitialized();
    if (text.isEmpty()) {
      return 0.0F;
    }
    float floatValue2 = 0.0F;
    int intValue = -1;
    int intValue2 = 0;
    while (intValue2 < text.length()) {
      char character = text.charAt(intValue2);
      if (character == '\\' && intValue2 + 9 < text.length() && text.charAt(intValue2 + 1) == 'c') {
        intValue2 += 10;
      } else {
        int intValue3 = text.codePointAt(intValue2);
        int intValue4 = Character.charCount(intValue3);
        intValue2 += intValue4;
        MsdfFont.Glyph glyph = this.msdfFont.computeGlyph(intValue3);
        int intValue5 = intValue3;
        if (glyph == null) {
          glyph = this.msdfFont.computeGlyph(63);
          intValue5 = 63;
          if (glyph == null) {
            continue;
          }
        }
        if (intValue != -1) {
          floatValue2 += this.msdfFont.getOrDefault(intValue, intValue5) * floatValue;
        }
        floatValue2 += glyph.amount * floatValue;
        intValue = intValue5;
      }
    }
    return floatValue2;
  }

  static {
    float[] floatValues;
    float[] AMOUNT_ARRAY2 = floatValues = new float[9];
    floatValues[0] = 1.0F;
    AMOUNT_ARRAY2[1] = 0.0F;
    AMOUNT_ARRAY2[2] = 0.0F;
    AMOUNT_ARRAY2[3] = 0.0F;
    AMOUNT_ARRAY2[4] = 1.0F;
    AMOUNT_ARRAY2[5] = 0.0F;
    AMOUNT_ARRAY2[6] = 0.0F;
    AMOUNT_ARRAY2[7] = 0.0F;
    AMOUNT_ARRAY2[8] = 1.0F;
    AMOUNT_ARRAY = AMOUNT_ARRAY2;
  }

  @Environment(EnvType.CLIENT)
  public static final class Bounds {
    public final float amount;
    public final float primaryAmount;
    public final float secondaryAmount;

    public Bounds() {
      this(0.0F, 0.0F, 0.0F);
    }

    public Bounds(float amount2, float primaryAmount2, float secondaryAmount2) {
      this.amount = amount2;
      this.primaryAmount = primaryAmount2;
      this.secondaryAmount = secondaryAmount2;
    }
  }
}
