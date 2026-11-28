package water.client.internal;

import java.util.ArrayDeque;
import java.util.Arrays;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class MatrixStack2D {
  private final ArrayDeque<float[]> arrayDeque = new ArrayDeque<>();

  public MatrixStack2D() {
    this.applyMatrixStack2D();
  }

  public void clear() {
    this.arrayDeque.clear();
    this.applyMatrixStack2D();
  }

  public void applyMatrixStack2D() {
    this.arrayDeque.push(new float[] {1.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 1.0F});
  }

  public void computeAmountArray(float floatValue) {
    float floatValue2 = (float) Math.toRadians(floatValue);
    float floatValue3 = (float) Math.cos(floatValue2);
    float floatValue4 = (float) Math.sin(floatValue2);
    float[] floatValues =
        new float[] {
          floatValue3, -floatValue4, 0.0F, floatValue4, floatValue3, 0.0F, 0.0F, 0.0F, 1.0F
        };
    float[] floatValues2 = this.arrayDeque.peek();
    this.arrayDeque.push(computeAmountArray(floatValues2, floatValues));
  }

  public void computeAmountArray(float floatValue, float floatValue2) {
    float[] floatValues =
        new float[] {1.0F, 0.0F, floatValue, 0.0F, 1.0F, floatValue2, 0.0F, 0.0F, 1.0F};
    float[] floatValues2 = this.arrayDeque.peek();
    this.arrayDeque.push(computeAmountArray(floatValues2, floatValues));
  }

  public void applyMatrixStack2D(float floatValue, float floatValue2) {
    this.computeAmountArray(-floatValue, -floatValue2);
  }

  public void computeAmountArray(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    float[] floatValues =
        new float[] {
          floatValue,
          0.0F,
          (floatValue3 - floatValue3 * floatValue),
          0.0F,
          floatValue2,
          (floatValue4 - floatValue4 * floatValue2),
          0.0F,
          0.0F,
          1.0F
        };
    float[] floatValues2 = this.arrayDeque.peek();
    this.arrayDeque.push(computeAmountArray(floatValues2, floatValues));
  }

  public void applyMatrixStack2D(float floatValue, float floatValue2, float floatValue3) {
    this.computeAmountArray(floatValue, floatValue, floatValue2, floatValue3);
  }

  public void isFinite(float[] floatValues) {
    if (floatValues == null) {
      throw new IllegalArgumentException("matrix must not be null");
    }
    if (floatValues.length != 9) {
      throw new IllegalArgumentException("matrix must have length 9");
    }
    for (float floatValue : floatValues) {
      if (!Float.isFinite(floatValue)) {
        throw new IllegalArgumentException("matrix entries must be finite");
      }
    }
    if (this.arrayDeque.isEmpty()) {
      throw new IllegalStateException("cannot replace top matrix on an empty stack");
    }
    float[] floatValues2 = Arrays.copyOf(floatValues, floatValues.length);
    this.arrayDeque.pop();
    this.arrayDeque.push(floatValues2);
  }

  public void applyMatrixStack2DForArrayDeque() {
    if (this.arrayDeque.size() > 1) {
      this.arrayDeque.pop();
    }
  }

  public void applyMatrixStack2D(int intValue) {
    for (int index = 0; index < intValue; index++) {
      if (this.arrayDeque.size() > 1) {
        this.arrayDeque.pop();
      }
    }
  }

  public float[] peek() {
    return this.arrayDeque.peek();
  }

  private static float[] computeAmountArray(float[] floatValues, float[] floatValues2) {
    return new float[] {
      floatValues[0] * floatValues2[0]
          + floatValues[1] * floatValues2[3]
          + floatValues[2] * floatValues2[6],
      floatValues[0] * floatValues2[1]
          + floatValues[1] * floatValues2[4]
          + floatValues[2] * floatValues2[7],
      floatValues[0] * floatValues2[2]
          + floatValues[1] * floatValues2[5]
          + floatValues[2] * floatValues2[8],
      floatValues[3] * floatValues2[0]
          + floatValues[4] * floatValues2[3]
          + floatValues[5] * floatValues2[6],
      floatValues[3] * floatValues2[1]
          + floatValues[4] * floatValues2[4]
          + floatValues[5] * floatValues2[7],
      floatValues[3] * floatValues2[2]
          + floatValues[4] * floatValues2[5]
          + floatValues[5] * floatValues2[8],
      floatValues[6] * floatValues2[0]
          + floatValues[7] * floatValues2[3]
          + floatValues[8] * floatValues2[6],
      floatValues[6] * floatValues2[1]
          + floatValues[7] * floatValues2[4]
          + floatValues[8] * floatValues2[7],
      floatValues[6] * floatValues2[2]
          + floatValues[7] * floatValues2[5]
          + floatValues[8] * floatValues2[8]
    };
  }
}
