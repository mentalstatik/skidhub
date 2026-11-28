package water.client.internal;

import java.nio.ByteBuffer;
import water.client.module.FeatureModule;

public final class GruLayer {
  private final int count;
  private final int primaryCount;
  private final float[] amountArray;
  private final float[] primaryAmountArray;
  private final float[] secondaryAmountArray;
  private final float[] tertiaryAmountArray;
  private final float[] quaternaryAmountArray;
  private final float[] quinaryAmountArray;
  private final float[] senaryAmountArray;

  public GruLayer(
      int count2,
      int primaryCount2,
      float[] amountArray2,
      float[] primaryAmountArray2,
      float[] secondaryAmountArray2,
      float[] tertiaryAmountArray2) {
    this.count = count2;
    this.primaryCount = primaryCount2;
    this.amountArray = amountArray2;
    this.primaryAmountArray = primaryAmountArray2;
    this.secondaryAmountArray = secondaryAmountArray2;
    this.tertiaryAmountArray = tertiaryAmountArray2;
    this.quaternaryAmountArray = new float[3 * primaryCount2];
    this.quinaryAmountArray = new float[3 * primaryCount2];
    this.senaryAmountArray = new float[primaryCount2];
  }

  public float[] computeAmount(float[] floatValues, float[] floatValues2) {
    NeuralAimModel.ensureInitialized();
    int length = floatValues.length;
    if (length != this.count) {
      throw new IllegalArgumentException(
          "expected x.length=" + this.count + " got " + floatValues.length);
    }
    length = floatValues2.length;
    if (length != this.primaryCount) {
      throw new IllegalArgumentException(
          "expected h.length=" + this.primaryCount + " got " + floatValues2.length);
    }
    int primaryCount2 = this.primaryCount;
    NeuralAimModel.acceptAmountArray(
        this.amountArray,
        floatValues,
        this.secondaryAmountArray,
        this.quaternaryAmountArray,
        (3 * primaryCount2),
        this.count);
    NeuralAimModel.acceptAmountArray(
        this.primaryAmountArray,
        floatValues2,
        this.tertiaryAmountArray,
        this.quinaryAmountArray,
        3 * primaryCount2,
        primaryCount2);
    for (int index = 0; index < primaryCount2; index++) {
      float floatValue = this.quaternaryAmountArray[index];
      float amountWithAmount =
          NeuralAimModel.computeAmountWithAmount(floatValue + this.quinaryAmountArray[index]);
      float floatValue2 = this.quaternaryAmountArray[primaryCount2 + index];
      float amountWithAmount2 =
          NeuralAimModel.computeAmountWithAmount(
              floatValue2 + this.quinaryAmountArray[primaryCount2 + index]);
      float floatValue3 = this.quaternaryAmountArray[2 * primaryCount2 + index];
      float amountAndTanh =
          NeuralAimModel.computeAmountAndTanh(
              floatValue3 + amountWithAmount * this.quinaryAmountArray[2 * primaryCount2 + index]);
      this.senaryAmountArray[index] =
          (1.0F - amountWithAmount2) * amountAndTanh + amountWithAmount2 * floatValues2[index];
    }
    System.arraycopy(this.senaryAmountArray, 0, floatValues2, 0, primaryCount2);
    FeatureModule.ensureInitialized();
    return floatValues2;
  }

  public static GruLayer getFloat(ByteBuffer byteBuffer, int intValue, int intValue2) {
    ByteBuffer byteBuffer2 = byteBuffer;
    float[] floatValues = getFloat(byteBuffer, (3 * intValue2 * intValue));
    byteBuffer2 = byteBuffer;
    float[] floatValues2 = getFloat(byteBuffer, (3 * intValue2 * intValue2));
    byteBuffer2 = byteBuffer;
    float[] floatValues3 = getFloat(byteBuffer, (3 * intValue2));
    byteBuffer2 = byteBuffer;
    float[] floatValues4 = getFloat(byteBuffer, (3 * intValue2));
    return new GruLayer(intValue, intValue2, floatValues, floatValues2, floatValues3, floatValues4);
  }

  private static float[] getFloat(ByteBuffer byteBuffer, int intValue) {
    float[] floatValues = new float[intValue];
    NeuralAimModel.ensureInitialized();
    for (int index = 0; index < intValue; index++) {
      floatValues[index] = byteBuffer.getFloat();
    }
    return floatValues;
  }
}
