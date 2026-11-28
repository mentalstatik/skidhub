package water.client.internal;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.file.Files;
import java.nio.file.Path;

public final class NeuralAimModel {
  private static final byte[] bytes = "NEURAIM\u0000".getBytes();
  private final int count;
  private final int primaryCount;
  private final int secondaryCount;
  private final int tertiaryCount;
  private final int quaternaryCount;
  private final int quinaryCount;
  private final int senaryCount;
  private final float amount;
  private final float primaryAmount;
  private final float secondaryAmount;
  private final float tertiaryAmount;
  private final float quaternaryAmount;
  private final float quinaryAmount;
  private final GruLayer[] gruLayerArray;
  private final GruLayer[] primaryGruLayerArray;
  private final float[] amountArray;
  private final float[] primaryAmountArray;
  private final float[] secondaryAmountArray;
  private final float[] tertiaryAmountArray;

  private NeuralAimModel(
      int count2,
      int primaryCount2,
      int secondaryCount2,
      int tertiaryCount2,
      int quaternaryCount2,
      int quinaryCount2,
      int senaryCount2,
      float[] floatValues,
      GruLayer[] gruLayerArray2,
      GruLayer[] primaryGruLayerArray2,
      float[] amountArray2,
      float[] primaryAmountArray2,
      float[] secondaryAmountArray2,
      float[] tertiaryAmountArray2) {
    this.count = count2;
    this.primaryCount = primaryCount2;
    this.secondaryCount = secondaryCount2;
    this.tertiaryCount = tertiaryCount2;
    this.quaternaryCount = quaternaryCount2;
    this.quinaryCount = quinaryCount2;
    this.senaryCount = senaryCount2;
    this.amount = floatValues[0];
    this.primaryAmount = floatValues[1];
    this.secondaryAmount = floatValues[2];
    this.tertiaryAmount = floatValues[3];
    this.quaternaryAmount = floatValues[4];
    this.quinaryAmount = floatValues[5];
    this.gruLayerArray = gruLayerArray2;
    this.primaryGruLayerArray = primaryGruLayerArray2;
    this.amountArray = amountArray2;
    this.primaryAmountArray = primaryAmountArray2;
    this.secondaryAmountArray = secondaryAmountArray2;
    this.tertiaryAmountArray = tertiaryAmountArray2;
  }

  public int getCount() {
    return this.count;
  }

  public int getPrimaryCount() {
    return this.primaryCount;
  }

  public int getSecondaryCount() {
    return this.secondaryCount;
  }

  public int getQuinaryCount() {
    return this.quinaryCount;
  }

  public int getSenaryCount() {
    return this.senaryCount;
  }

  public int getTertiaryCount() {
    return this.tertiaryCount;
  }

  public int getQuaternaryCount() {
    return this.quaternaryCount;
  }

  public float getAmount() {
    return this.amount;
  }

  public float getPrimaryAmount() {
    return this.primaryAmount;
  }

  public float getSecondaryAmount() {
    return this.secondaryAmount;
  }

  public float getTertiaryAmount() {
    return this.tertiaryAmount;
  }

  public float getQuaternaryAmount() {
    return this.quaternaryAmount;
  }

  public float getQuinaryAmount() {
    return this.quinaryAmount;
  }

  public float[][] computeAmountArray(float[][] floatValuesArray) {
    float[][] floatValuesArray2 = new float[this.tertiaryCount][this.secondaryCount];
    for (int index = 0; index < floatValuesArray.length; index++) {
      float[] floatValues = floatValuesArray[index];
      int index2 = 0;
      while (true) {
        if (index2 >= this.tertiaryCount) {
          break;
        }
        floatValues =
            this.gruLayerArray[index2].computeAmount(floatValues, floatValuesArray2[index2]);
        index2++;
      }
    }
    return floatValuesArray2;
  }

  public float[] computeAmountArray(float[] floatValues, float[][] floatValuesArray) {
    float[] floatValues2 = floatValues;
    int index = 0;
    while (true) {
      if (index >= this.quaternaryCount) {
        float[] floatValues3 = new float[this.secondaryCount];
        acceptAmountArray(
            this.amountArray,
            floatValues2,
            this.primaryAmountArray,
            floatValues3,
            this.secondaryCount,
            this.secondaryCount);
        int index2 = 0;
        while (true) {
          if (index2 >= this.secondaryCount) {
            float[] floatValues4 = new float[this.primaryCount];
            acceptAmountArray(
                this.secondaryAmountArray,
                floatValues3,
                this.tertiaryAmountArray,
                floatValues4,
                this.primaryCount,
                this.secondaryCount);
            return floatValues4;
          }
          floatValues3[index2] = computeAmount(floatValues3[index2]);
          index2++;
        }
      }
      floatValues2 =
          this.primaryGruLayerArray[index].computeAmount(floatValues2, floatValuesArray[index]);
      index++;
    }
  }

  public float[][] computeAmountArrayArray(float[][] floatValuesArray) {
    float[][] floatValuesArray2 = new float[this.quaternaryCount][this.secondaryCount];
    int length = floatValuesArray.length;
    int intValue = Math.max(0, length - this.quaternaryCount);
    int index = 0;
    while (true) {
      if (index >= this.quaternaryCount) {
        return floatValuesArray2;
      }
      int index2 = intValue + index;
      if (index2 < floatValuesArray.length) {
        float[] floatValues = floatValuesArray[index2];
        float[] floatValues2 = floatValuesArray2[index];
        System.arraycopy(floatValues, 0, floatValues2, 0, this.secondaryCount);
      }
      index++;
    }
  }

  public static NeuralAimModel getInt(Path path) throws IOException {
    byte[] allBytes = Files.readAllBytes(path);
    String text = path.toString();
    return getInt(allBytes, text);
  }

  private static NeuralAimModel getInt(byte[] bytes2, String text) throws IOException {
    ByteBuffer byteBuffer = ByteBuffer.wrap(bytes2).order(ByteOrder.LITTLE_ENDIAN);
    byte[] bytes3 = new byte[8];
    byteBuffer.get(bytes3);
    for (int index = 0; index < 8; index++) {
      if (bytes3[index] != bytes[index]) {
        throw new IOException("Bad magic in " + text);
      }
    }
    int value = byteBuffer.getInt();
    if (value != 1) {
      throw new IOException("Unsupported version: " + value);
    }
    int value2 = byteBuffer.getInt();
    int value3 = byteBuffer.getInt();
    int value4 = byteBuffer.getInt();
    int value5 = byteBuffer.getInt();
    int value6 = byteBuffer.getInt();
    int value7 = byteBuffer.getInt();
    int value8 = byteBuffer.getInt();
    float[] floatValues = new float[6];
    for (int index2 = 0; index2 < 6; index2++) {
      floatValues[index2] = byteBuffer.getFloat();
    }
    GruLayer[] gruLayerArray2 = new GruLayer[value5];
    for (int index3 = 0; index3 < value5; index3++) {
      int intValue = index3 == 0 ? value2 : value4;
      gruLayerArray2[index3] = GruLayer.getFloat(byteBuffer, intValue, value4);
    }
    GruLayer[] gruLayerArray3 = new GruLayer[value6];
    for (int index4 = 0; index4 < value6; index4++) {
      int intValue2 = index4 == 0 ? value3 : value4;
      gruLayerArray3[index4] = GruLayer.getFloat(byteBuffer, intValue2, value4);
    }
    int intValue3 = value4 * value4;
    ByteBuffer byteBuffer2 = byteBuffer;
    float[] floatValues2 = getFloat(byteBuffer, intValue3);
    byteBuffer2 = byteBuffer;
    float[] floatValues3 = getFloat(byteBuffer, value4);
    intValue3 = value3 * value4;
    byteBuffer2 = byteBuffer;
    float[] floatValues4 = getFloat(byteBuffer, intValue3);
    byteBuffer2 = byteBuffer;
    float[] floatValues5 = getFloat(byteBuffer, value3);
    return new NeuralAimModel(
        value2,
        value3,
        value4,
        value5,
        value6,
        value7,
        value8,
        floatValues,
        gruLayerArray2,
        gruLayerArray3,
        floatValues2,
        floatValues3,
        floatValues4,
        floatValues5);
  }

  public static NeuralAimModel getInt(String resourcePath) throws IOException {
    try (InputStream inputStream =
        ProtectedResources.decode(NeuralAimModel.class.getResourceAsStream(resourcePath))) {
      if (inputStream == null) {
        throw new IOException("resource not found: " + resourcePath);
      }
      byte[] allBytes = inputStream.readAllBytes();
      return getInt(allBytes, resourcePath);
    }
  }

  private static float[] getFloat(ByteBuffer byteBuffer, int intValue) {
    float[] floatValues = new float[intValue];
    for (int index = 0; index < intValue; index++) {
      floatValues[index] = byteBuffer.getFloat();
    }
    return floatValues;
  }

  static void acceptAmountArray(
      float[] floatValues,
      float[] floatValues2,
      float[] floatValues3,
      float[] floatValues4,
      int intValue,
      int intValue2) {
    for (int index = 0; index < intValue; index++) {
      float floatValue = floatValues3[index];
      int intValue3 = index * intValue2;
      for (int index2 = 0; index2 < intValue2; index2++) {
        floatValue += floatValues[intValue3 + index2] * floatValues2[index2];
      }
      floatValues4[index] = floatValue;
    }
  }

  static float computeAmountWithAmount(float floatValue) {
    return (float) (1.0 / (1.0 + Math.exp(-floatValue)));
  }

  static float computeAmountAndTanh(float floatValue) {
    return (float) Math.tanh(floatValue);
  }

  static float computeAmount(float floatValue) {
    return 0.5F * floatValue * (1.0F + computeAmountAndAbs(floatValue * 0.70710677F));
  }

  static float computeAmountAndAbs(float floatValue) {
    float floatValue2 = Math.abs(floatValue);
    float floatValue3 = 1.0F / (1.0F + 0.3275911F * floatValue2);
    float floatValue4 =
        1.0F
            - ((((1.0614054F * floatValue3 + -1.4531521F) * floatValue3 + 1.4214138F) * floatValue3
                            + -0.28449672F)
                        * floatValue3
                    + 0.2548296F)
                * floatValue3
                * (float) Math.exp(-floatValue2 * floatValue2);
    return (floatValue < 0.0F ? -1 : 1) * floatValue4;
  }

  public static void ensureInitialized() {}
}
