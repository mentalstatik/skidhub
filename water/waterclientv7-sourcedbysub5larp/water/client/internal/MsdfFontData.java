package water.client.internal;

import java.util.Map;
import net.minecraft.util.Identifier;

public final class MsdfFontData {
  private static final MsdfGlyph MSDF_GLYPH = MsdfGlyph.computeMsdfGlyph(0.0F);
  private final Identifier identifier;
  private final int count;
  private final int primaryCount;
  private final float amount;
  private final float primaryAmount;
  private final float secondaryAmount;
  private final Map<Integer, MsdfGlyph> msdfGlyphsByInteger;
  private final Map<Long, Float> floatValuesByLong;
  private final MsdfGlyph msdfGlyph;
  private static final long e = 4294967295L;

  MsdfFontData(
      Identifier identifier2,
      int count2,
      int primaryCount2,
      float amount2,
      float primaryAmount2,
      float secondaryAmount2,
      Map<Integer, MsdfGlyph> msdfGlyphsByInteger2,
      Map<Long, Float> floatValuesByLong2) {
    MsdfTextRenderer.ensureInitialized();
    this.identifier = identifier2;
    this.count = count2;
    this.primaryCount = primaryCount2;
    this.amount = amount2;
    this.primaryAmount = primaryAmount2;
    this.secondaryAmount = secondaryAmount2;
    this.msdfGlyphsByInteger = msdfGlyphsByInteger2;
    this.floatValuesByLong = floatValuesByLong2;
    MsdfGlyph msdfGlyph2 = msdfGlyphsByInteger2.get(63);
    this.msdfGlyph = msdfGlyph2 != null ? msdfGlyph2 : MSDF_GLYPH;
  }

  public float isWhitespace(String text, float floatValue) {
    MsdfTextRenderer.ensureInitialized();
    if (text != null && !text.isEmpty()) {
      float floatValue2 = 0.0F;
      float floatValue3 = 0.0F;
      int intValue = -1;
      int intValue2 = 0;
      while (intValue2 < text.length()) {
        int intValue3 = text.codePointAt(intValue2);
        intValue2 += Character.charCount(intValue3);
        if (intValue3 == 10) {
          floatValue2 = Math.max(floatValue2, floatValue3);
          floatValue3 = 0.0F;
          intValue = -1;
        } else {
          MsdfGlyph whitespace = this.isWhitespace(intValue3);
          if (intValue != -1) {
            floatValue3 += this.computeAmount(intValue, intValue3) * floatValue;
          }
          floatValue3 += whitespace.advance() * floatValue;
          intValue = intValue3;
        }
      }
      return Math.max(floatValue2, floatValue3);
    } else {
      return 0.0F;
    }
  }

  public float[] getDrawable(String text, float floatValue) {
    MsdfTextRenderer.ensureInitialized();
    if (text != null && !text.isEmpty()) {
      float floatValue2 = this.primaryAmount * floatValue;
      float MAX_VALUE = Float.MAX_VALUE;
      float floatValue3 = -3.4028235E38F;
      float MAX_VALUE2 = Float.MAX_VALUE;
      float floatValue4 = -3.4028235E38F;
      boolean flag = false;
      float floatValue5 = 0.0F;
      int intValue = -1;
      int intValue2 = 0;
      while (intValue2 < text.length()) {
        int intValue3 = text.codePointAt(intValue2);
        intValue2 += Character.charCount(intValue3);
        if (intValue3 == 10) {
          intValue = -1;
        } else {
          MsdfGlyph whitespace = this.isWhitespace(intValue3);
          if (intValue != -1) {
            floatValue5 += this.computeAmount(intValue, intValue3) * floatValue;
          }
          if (whitespace.drawable()) {
            MAX_VALUE = Math.min(MAX_VALUE, floatValue5 + whitespace.planeLeft() * floatValue);
            floatValue3 = Math.max(floatValue3, floatValue5 + whitespace.planeRight() * floatValue);
            MAX_VALUE2 = Math.min(MAX_VALUE2, floatValue2 - whitespace.planeTop() * floatValue);
            floatValue4 =
                Math.max(floatValue4, floatValue2 - whitespace.planeBottom() * floatValue);
            flag = true;
          }
          floatValue5 += whitespace.advance() * floatValue;
          intValue = intValue3;
        }
      }
      float[] floatValues;
      if (flag) {
        float[] floatValues2 = new float[] {MAX_VALUE, MAX_VALUE2, floatValue3, 0.0F};
        floatValues = floatValues2;
        floatValues2[3] = floatValue4;
      } else {
        float[] floatValues3 = new float[] {0.0F, 0.0F, 0.0F, 0.0F};
        floatValues = floatValues3;
        floatValues3[3] = 0.0F;
      }
      return floatValues;
    } else {
      return new float[] {0.0F, 0.0F, 0.0F, 0.0F};
    }
  }

  public int getPrimaryCount() {
    return this.primaryCount;
  }

  public boolean containsKey(int intValue) {
    return this.msdfGlyphsByInteger.containsKey(intValue);
  }

  MsdfGlyph isWhitespace(int intValue) {
    MsdfTextRenderer.ensureInitialized();
    MsdfGlyph msdfGlyph2 = this.msdfGlyphsByInteger.get(intValue);
    if (msdfGlyph2 != null) {
      return msdfGlyph2;
    } else if (intValue > 32
        && !Character.isWhitespace(intValue)
        && Character.isDefined(intValue)) {
      return this.msdfGlyph;
    } else {
      return MSDF_GLYPH;
    }
  }

  public float computeAmount(float floatValue) {
    return this.primaryAmount * floatValue;
  }

  public int getCount() {
    return this.count;
  }

  public Identifier getIdentifier() {
    return this.identifier;
  }

  public float computeAmountWithAmount(float floatValue) {
    return this.amount * floatValue;
  }

  float computeAmount(int intValue, int intValue2) {
    MsdfTextRenderer.ensureInitialized();
    if (this.floatValuesByLong.isEmpty()) {
      return 0.0F;
    }
    Float floatValue = this.floatValuesByLong.get((long) intValue << 32 | intValue2 & e);
    return floatValue == null ? 0.0F : floatValue;
  }

  public float computeAmountForMsdfFontData(float floatValue) {
    return this.secondaryAmount * floatValue;
  }
}
