package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3fc;
import org.joml.Vector4f;

public final class HandBoundsCapture {
  private static final Matrix4f mat = new Matrix4f();
  private static final HandBoundsCapture.HandBounds HAND_BOUNDS =
      new HandBoundsCapture.HandBounds();
  private static final HandBoundsCapture.HandBounds HAND_BOUNDSHandBounds =
      new HandBoundsCapture.HandBounds();
  private static boolean enabled;

  private HandBoundsCapture() {}

  public static boolean matchesDistance(boolean flag, double doubleValue, double doubleValue2) {
    HandBoundsCapture.HandBounds handBounds = flag ? HAND_BOUNDS : HAND_BOUNDSHandBounds;
    return handBounds.matchesState(doubleValue, doubleValue2);
  }

  private static void isFinite(
      Vector3fc vector3fc,
      Matrix4fc mat2,
      Matrix4fc mat3,
      float floatValue,
      float floatValue2,
      HandBoundsCapture.BoundsSamples boundsSamples) {
    Vector4f vector4f = new Vector4f(vector3fc.x(), vector3fc.y(), vector3fc.z(), 1.0F);
    IrisCompatibility.ensureInitialized();
    vector4f.mul(mat2);
    vector4f.mul(mat3);
    if (!(Math.abs(vector4f.w()) <= 1.0E-5F)) {
      float floatValue3 = vector4f.x() / vector4f.w();
      float floatValue4 = vector4f.y() / vector4f.w();
      if (Float.isFinite(floatValue3) && Float.isFinite(floatValue4)) {
        boundsSamples.updateCount(
            (floatValue3 * 0.5F + 0.5F) * floatValue, (0.5F - floatValue4 * 0.5F) * floatValue2);
      }
    }
  }

  private static boolean matchesItemDisplayContext(ItemDisplayContext itemDisplayContext) {
    IrisCompatibility.ensureInitialized();
    return itemDisplayContext == ItemDisplayContext.FIRST_PERSON_LEFT_HAND
        || itemDisplayContext == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND;
  }

  public static float matchesState(boolean flag, float floatValue) {
    IrisCompatibility.ensureInitialized();
    HandBoundsCapture.HandBounds handBounds = flag ? HAND_BOUNDS : HAND_BOUNDSHandBounds;
    float floatValue2;
    if (handBounds.matchesState()) {
      floatValue2 = handBounds.amount;
    } else {
      floatValue2 = floatValue;
    }
    return floatValue2;
  }

  public static float matchesStateForPrimaryAmount(boolean flag, float floatValue) {
    IrisCompatibility.ensureInitialized();
    HandBoundsCapture.HandBounds handBounds = flag ? HAND_BOUNDS : HAND_BOUNDSHandBounds;
    float floatValue2;
    if (handBounds.matchesState()) {
      floatValue2 = handBounds.primaryAmount;
    } else {
      floatValue2 = floatValue;
    }
    return floatValue2;
  }

  public static void set(Matrix4fc matrix4fc) {
    if (matrix4fc == null) {
      enabled = false;
    } else {
      mat.set(matrix4fc);
      enabled = true;
    }
  }

  public static void capture(
      ItemDisplayContext itemDisplayContext,
      MatrixStack matrixStack,
      net.minecraft.client.render.item.ItemRenderState itemRenderState) {
    IrisCompatibility.ensureInitialized();
    if (enabled && matrixStack != null && itemRenderState != null) {
      if (matchesItemDisplayContext(itemDisplayContext)) {
        MinecraftClient instance = MinecraftClient.getInstance();
        if (instance != null && instance.getWindow() != null) {
          HandBoundsCapture.BoundsSamples boundsSamples = new HandBoundsCapture.BoundsSamples();
          Matrix4f matrix4f = new Matrix4f(matrixStack.peek().getPositionMatrix());
          Matrix4f matrix4f2 = new Matrix4f(mat);
          float scaledWidth = instance.getWindow().getScaledWidth();
          float scaledHeight = instance.getWindow().getScaledHeight();
          itemRenderState.load(
              vector3fc -> {
                Matrix4fc mat2 = matrix4f;
                Matrix4fc mat3 = matrix4f2;
                isFinite(vector3fc, mat2, mat3, scaledWidth, scaledHeight, boundsSamples);
              });
          if (boundsSamples.count < 2) {
            return;
          }
          HandBoundsCapture.HandBounds handBounds =
              itemDisplayContext == ItemDisplayContext.FIRST_PERSON_LEFT_HAND
                  ? HAND_BOUNDS
                  : HAND_BOUNDSHandBounds;
          handBounds.updateSecondaryAmount(boundsSamples);
          return;
        }
        return;
      }
    }
  }

  public static boolean matchesState(boolean flag) {
    HandBoundsCapture.HandBounds handBounds = flag ? HAND_BOUNDS : HAND_BOUNDSHandBounds;
    return handBounds.matchesState();
  }

  public static class BoundsSamples {
    public final float[] amountArray = new float[256];
    public final float[] primaryAmountArray = new float[256];
    public int count = 0;

    public void updateCount(float floatValue, float floatValue2) {
      IrisCompatibility.ensureInitialized();
      if (this.count < 256) {
        this.amountArray[this.count] = floatValue;
        this.primaryAmountArray[this.count] = floatValue2;
        this.count++;
      }
    }

    public void resetCount() {
      this.count = 0;
    }
  }

  public static final class HandBounds {
    private float amount;
    private float primaryAmount;
    private float secondaryAmount;
    private float tertiaryAmount;
    private float quaternaryAmount;
    private float quinaryAmount;
    private long updatedAtNanos;
    private static final long elementCodec = 250000000L;

    private HandBounds() {
      this.secondaryAmount = 1.0F;
    }

    private void updateSecondaryAmount(HandBoundsCapture.BoundsSamples boundsSamples) {
      float floatValue = 0.0F;
      IrisCompatibility.ensureInitialized();
      float floatValue2 = 0.0F;
      for (int index = 0; index < boundsSamples.count; index++) {
        floatValue += boundsSamples.amountArray[index];
        floatValue2 += boundsSamples.primaryAmountArray[index];
      }
      floatValue /= boundsSamples.count;
      floatValue2 /= boundsSamples.count;
      float floatValue3 = 0.0F;
      float floatValue4 = 0.0F;
      float floatValue5 = 0.0F;
      for (int index2 = 0; index2 < boundsSamples.count; index2++) {
        float floatValue6 = boundsSamples.amountArray[index2] - floatValue;
        float floatValue7 = boundsSamples.primaryAmountArray[index2] - floatValue2;
        floatValue3 += floatValue6 * floatValue6;
        floatValue4 += floatValue6 * floatValue7;
        floatValue5 += floatValue7 * floatValue7;
      }
      float floatValue8 = (float) (0.5 * Math.atan2(2.0 * floatValue4, floatValue3 - floatValue5));
      this.secondaryAmount = ((float) Math.cos(floatValue8));
      this.tertiaryAmount = ((float) Math.sin(floatValue8));
      float MAX_VALUE = Float.MAX_VALUE;
      float floatValue9 = -3.4028235E38F;
      float MAX_VALUE2 = Float.MAX_VALUE;
      float floatValue10 = -3.4028235E38F;
      for (int index3 = 0; index3 < boundsSamples.count; index3++) {
        float floatValue11 = boundsSamples.amountArray[index3] - floatValue;
        float floatValue12 = boundsSamples.primaryAmountArray[index3] - floatValue2;
        float floatValue13 = floatValue11 * this.secondaryAmount;
        float floatValue14 = floatValue13 + floatValue12 * this.tertiaryAmount;
        floatValue13 = floatValue11 * -this.tertiaryAmount;
        float floatValue15 = floatValue13 + floatValue12 * this.secondaryAmount;
        MAX_VALUE = Math.min(MAX_VALUE, floatValue14);
        floatValue9 = Math.max(floatValue9, floatValue14);
        MAX_VALUE2 = Math.min(MAX_VALUE2, floatValue15);
        floatValue10 = Math.max(floatValue10, floatValue15);
      }
      float floatValue16 = floatValue + this.secondaryAmount * ((MAX_VALUE + floatValue9) * 0.5F);
      this.amount = (floatValue16 - this.tertiaryAmount * ((MAX_VALUE2 + floatValue10) * 0.5F));
      floatValue16 = floatValue2 + this.tertiaryAmount * ((MAX_VALUE + floatValue9) * 0.5F);
      this.primaryAmount =
          (floatValue16 + this.secondaryAmount * ((MAX_VALUE2 + floatValue10) * 0.5F));
      this.quaternaryAmount = Math.max(5.0F, (floatValue9 - MAX_VALUE) * 0.5F + 2.0F);
      this.quinaryAmount = Math.max(5.0F, (floatValue10 - MAX_VALUE2) * 0.5F + 2.0F);
      this.updatedAtNanos = System.nanoTime();
    }

    private boolean matchesState(double doubleValue, double doubleValue2) {
      IrisCompatibility.ensureInitialized();
      if (!this.matchesState()) {
        return false;
      }
      float floatValue = (float) doubleValue;
      float floatValue2 = floatValue - this.amount;
      floatValue = (float) doubleValue2;
      float floatValue3 = floatValue - this.primaryAmount;
      floatValue = floatValue2 * this.secondaryAmount;
      float floatValue4 = floatValue + floatValue3 * this.tertiaryAmount;
      floatValue = floatValue2 * -this.tertiaryAmount;
      float floatValue5 = floatValue + floatValue3 * this.secondaryAmount;
      floatValue = Math.abs(floatValue4);
      if (floatValue <= this.quaternaryAmount + 1.5F) {
        floatValue = Math.abs(floatValue5);
        if (floatValue <= this.quinaryAmount + 1.5F) {
          return true;
        }
      }
      return false;
    }

    private boolean matchesState() {
      IrisCompatibility.ensureInitialized();
      if (this.updatedAtNanos != 0L) {
        long longValue = System.nanoTime();
        if (longValue - this.updatedAtNanos <= elementCodec) {
          return true;
        }
      }
      return false;
    }
  }
}
