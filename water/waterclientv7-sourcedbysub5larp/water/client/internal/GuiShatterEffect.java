package water.client.internal;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import water.client.module.FeatureModule;

public final class GuiShatterEffect {
  private static final Random RANDOM = new Random();
  private static final GuiShatterEffect.ShatterState SHATTER_STATE =
      new GuiShatterEffect.ShatterState();

  private GuiShatterEffect() {}

  public static void clear(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      long longValue) {
    SHATTER_STATE.clear(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue6,
        floatValue7,
        longValue);
  }

  public static void clear(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7) {
    SHATTER_STATE.clear(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue6,
        floatValue7,
        RANDOM.nextLong());
  }

  public static void clear() {
    SHATTER_STATE.clear();
  }

  public static GuiShatterEffect.ShatterState getShatterState() {
    return new GuiShatterEffect.ShatterState();
  }

  public static boolean isPrimaryEnabled() {
    return SHATTER_STATE.isPrimaryEnabled();
  }

  public static long getPrimaryTimestamp() {
    return SHATTER_STATE.getPrimaryTimestamp();
  }

  public static GuiShatterEffect.ShatterState getSHATTER_STATE() {
    return SHATTER_STATE;
  }

  public static void updateEnabled(long waterclient_animationDuration) {
    SHATTER_STATE.updateEnabled(waterclient_animationDuration);
  }

  public static float max(float floatValue) {
    return Math.max(0.0F, Math.min(1.0F, floatValue));
  }

  private static float computeAmountWithAmount(float floatValue) {
    float floatValue2 = 1.0F - floatValue;
    return 1.0F - floatValue2 * floatValue2 * floatValue2;
  }

  public static float getAmount() {
    return SHATTER_STATE.getAmount();
  }

  public static float[] getAmountArray() {
    return SHATTER_STATE.getAmountArray();
  }

  public static boolean matchesState() {
    return SHATTER_STATE.matchesStateForShatterState();
  }

  public static float computeAmount(float floatValue) {
    return SHATTER_STATE.computeAmount(floatValue);
  }

  public static int getClear(
      ByteBuffer byteBuffer, float floatValue, float floatValue2, boolean flag) {
    return SHATTER_STATE.getClear(byteBuffer, 0.0F, floatValue, floatValue2, flag, null);
  }

  public static int getClear(
      ByteBuffer byteBuffer,
      float floatValue,
      float floatValue2,
      float floatValue3,
      boolean flag,
      GuiShatterEffect.FragmentTransform fragmentTransform) {
    return SHATTER_STATE.getClear(
        byteBuffer, floatValue, floatValue2, floatValue3, flag, fragmentTransform);
  }

  public static float maxWithAmount(float floatValue) {
    return Math.max(-1.0F, Math.min(1.0F, floatValue));
  }

  public static boolean matchesStateForSHATTER_STATE() {
    return SHATTER_STATE.matchesState();
  }

  public static void ensureInitialized() {}

  public record FragmentTransform(
      float posOffsetX,
      float posOffsetY,
      float posScaleX,
      float posScaleY,
      float uvOffsetX,
      float uvOffsetY,
      float uvScaleX,
      float uvScaleY) {
    public FragmentTransform(
        float posOffsetX,
        float posOffsetY,
        float posScaleX,
        float posScaleY,
        float uvOffsetX,
        float uvOffsetY,
        float uvScaleX,
        float uvScaleY) {
      GuiShatterEffect.ensureInitialized();
      this.posOffsetX = posOffsetX;
      this.posOffsetY = posOffsetY;
      this.posScaleX = posScaleX;
      this.posScaleY = posScaleY;
      this.uvOffsetX = uvOffsetX;
      this.uvOffsetY = uvOffsetY;
      this.uvScaleX = uvScaleX;
      this.uvScaleY = uvScaleY;
      FeatureModule.ensureInitialized();
    }

    public float posOffsetX() {
      return this.posOffsetX;
    }

    public float posOffsetY() {
      return this.posOffsetY;
    }

    public float posScaleX() {
      return this.posScaleX;
    }

    public float posScaleY() {
      return this.posScaleY;
    }

    public float uvOffsetX() {
      return this.uvOffsetX;
    }

    public float uvOffsetY() {
      return this.uvOffsetY;
    }

    public float uvScaleX() {
      return this.uvScaleX;
    }

    public float uvScaleY() {
      return this.uvScaleY;
    }
  }

  public static final class ShatterState {
    private final List<ShatterParticles.Fragment> fragments = new ArrayList<>();
    private float[] amountArray;
    private float[] primaryAmountArray;
    private float[] secondaryAmountArray;
    private float[] tertiaryAmountArray;
    private boolean enabled;
    private long updatedAtNanos;
    private long timestamp;
    private float amount;
    private float primaryAmount;
    private float secondaryAmount;
    private float tertiaryAmount;
    private float quaternaryAmount;
    private float quinaryAmount;
    private float senaryAmount;
    private float septenaryAmount;
    private boolean primaryEnabled;
    private long primaryTimestamp;
    private float octonaryAmount;
    private float nonaryAmount;
    private float denaryAmount;
    private float additionalAmountAmount;
    private float cornerRadius;
    private float viewportWidth;
    private float viewportHeight;

    public ShatterState() {
      this.amountArray = (new float[0]);
      this.primaryAmountArray = (new float[0]);
      this.secondaryAmountArray = (new float[0]);
      this.tertiaryAmountArray = (new float[0]);
      this.timestamp = 360000000L;
      this.quinaryAmount = 1.0F;
      this.senaryAmount = 1.0F;
      this.septenaryAmount = 1.0F;
    }

    public void clear(
        float octonaryAmount2,
        float nonaryAmount2,
        float denaryAmount2,
        float additionalAmountAmount2,
        float cornerRadius2,
        float viewportWidth2,
        float viewportHeight2,
        long primaryTimestamp2) {
      GuiShatterEffect.ensureInitialized();
      this.clear();
      if (!(denaryAmount2 <= 1.0F)
          && !(additionalAmountAmount2 <= 1.0F)
          && !(viewportWidth2 <= 1.0F)
          && !(viewportHeight2 <= 1.0F)) {
        Random random = new Random(primaryTimestamp2);
        this.primaryTimestamp = primaryTimestamp2;
        this.octonaryAmount = octonaryAmount2;
        this.nonaryAmount = nonaryAmount2;
        this.denaryAmount = denaryAmount2;
        this.additionalAmountAmount = additionalAmountAmount2;
        this.cornerRadius = cornerRadius2;
        this.viewportWidth = viewportWidth2;
        this.viewportHeight = viewportHeight2;
        float floatValue = GuiShatterEffect.max(octonaryAmount2 / viewportWidth2);
        float floatValue2 = GuiShatterEffect.max(nonaryAmount2 / viewportHeight2);
        float floatValue3 =
            GuiShatterEffect.max((octonaryAmount2 + denaryAmount2) / viewportWidth2);
        float floatValue4 =
            GuiShatterEffect.max((nonaryAmount2 + additionalAmountAmount2) / viewportHeight2);
        this.tertiaryAmount = ((floatValue + floatValue3) * 0.5F);
        this.quaternaryAmount = ((floatValue2 + floatValue4) * 0.5F);
        this.quinaryAmount = Math.max(0.001F, (floatValue3 - floatValue) * 0.5F);
        this.senaryAmount = Math.max(0.001F, (floatValue4 - floatValue2) * 0.5F);
        this.septenaryAmount = Math.max(0.001F, viewportWidth2 / viewportHeight2);
        int intValue = 72 + random.nextInt(25);
        ShatterParticles amount2 =
            ShatterParticles.computeAmount(
                floatValue,
                floatValue2,
                floatValue3,
                floatValue4,
                (floatValue - 0.004F),
                (floatValue2 - 0.004F),
                (floatValue3 + 0.004F),
                (floatValue4 + 0.004F),
                intValue,
                this.septenaryAmount,
                0.45F,
                0.32F,
                0.68F,
                random);
        this.fragments.clear();
        this.fragments.addAll(amount2.getFragments());
        int size = this.fragments.size();
        this.amountArray = (new float[size]);
        this.primaryAmountArray = (new float[size]);
        this.secondaryAmountArray = (new float[size]);
        this.tertiaryAmountArray = (new float[size]);
        for (int index = 0; index < size; index++) {
          ShatterParticles.Fragment fragment = this.fragments.get(index);
          float floatValue5 = fragment.velocity.amount - this.tertiaryAmount;
          float floatValue6 = floatValue5 * this.septenaryAmount;
          float floatValue7 = fragment.velocity.primaryAmount - this.quaternaryAmount;
          float floatValue8 =
              (float) Math.sqrt(floatValue6 * floatValue6 + floatValue7 * floatValue7);
          this.amountArray[index] =
              (float) Math.atan2(floatValue7, floatValue6) + (random.nextFloat() - 0.5F) * 0.35F;
          this.primaryAmountArray[index] = floatValue8;
          this.secondaryAmountArray[index] = 0.55F + 0.45F * random.nextFloat();
          this.tertiaryAmountArray[index] = 0.65F + 0.7F * random.nextFloat();
        }
        this.primaryEnabled = true;
      }
    }

    public void clear() {
      this.primaryEnabled = false;
      this.enabled = false;
      this.secondaryAmount = 0.0F;
      this.fragments.clear();
    }

    public boolean isPrimaryEnabled() {
      return this.primaryEnabled;
    }

    public long getPrimaryTimestamp() {
      return this.primaryTimestamp;
    }

    public void updateEnabled(long waterclient_animationDuration) {
      GuiShatterEffect.ensureInitialized();
      if (this.primaryEnabled) {
        this.enabled = true;
        this.updatedAtNanos = System.nanoTime();
        this.timestamp = Math.max(1000000L, waterclient_animationDuration);
        this.amount = this.secondaryAmount;
      }
    }

    public boolean matchesState() {
      GuiShatterEffect.ensureInitialized();
      if (this.primaryEnabled) {
        if (this.enabled) {
          return true;
        }
      }
      return false;
    }

    public float getAmount() {
      if (!this.primaryEnabled) {
        return 0.0F;
      }
      return 9.0F * (1.0F - this.secondaryAmount);
    }

    public float getSecondaryAmount() {
      return this.secondaryAmount;
    }

    public float[] getAmountArray() {
      GuiShatterEffect.ensureInitialized();
      float[] floatValues = new float[7];
      floatValues[0] = this.octonaryAmount;
      floatValues[1] = this.nonaryAmount;
      floatValues[2] = this.denaryAmount;
      floatValues[3] = this.additionalAmountAmount;
      floatValues[4] = this.cornerRadius;
      floatValues[5] = this.viewportWidth;
      floatValues[6] = this.viewportHeight;
      return floatValues;
    }

    public boolean matchesStateForShatterState() {
      GuiShatterEffect.ensureInitialized();
      if (!this.primaryEnabled) {
        return false;
      }
      this.enabled = false;
      this.primaryAmount = this.secondaryAmount;
      return true;
    }

    public float computeAmount(float secondaryAmount2) {
      GuiShatterEffect.ensureInitialized();
      if (!this.primaryEnabled) {
        return 0.0F;
      }
      if (this.enabled) {
        long longValue = System.nanoTime();
        long longValue2 = longValue - this.updatedAtNanos;
        float floatValue = (float) longValue2;
        float floatValue2 = GuiShatterEffect.max(floatValue / (float) this.timestamp);
        this.secondaryAmount =
            (this.amount * (1.0F - GuiShatterEffect.computeAmountWithAmount(floatValue2)));
        if (floatValue2 >= 1.0F) {
          this.clear();
          return 0.0F;
        } else {
          return this.secondaryAmount;
        }
      } else {
        this.secondaryAmount = secondaryAmount2;
        return secondaryAmount2;
      }
    }

    public int getClear(
        ByteBuffer byteBuffer,
        float floatValue,
        float floatValue2,
        float floatValue3,
        boolean flag,
        GuiShatterEffect.FragmentTransform fragmentTransform) {
      GuiShatterEffect.ensureInitialized();
      if (this.primaryEnabled) {
        if (!this.fragments.isEmpty()) {
          byteBuffer.clear();
          byte byteValue = 0;
          float amount2 = this.computeAmount(floatValue);
          float floatValue4 = GuiShatterEffect.max((amount2 - 0.08F) / 0.92F);
          int index = 0;
          while (true) {
            if (index >= this.fragments.size()) {
              byteBuffer.flip();
              return byteValue;
            }
            ShatterParticles.Fragment fragment = this.fragments.get(index);
            var velocitys = fragment.getVelocitys();
            if (velocitys.size() >= 3) {
              float floatValue5 = this.amountArray[index];
              float floatValue6 = floatValue4 * 0.34F;
              float floatValue7 = floatValue6 * this.tertiaryAmountArray[index];
              floatValue6 = (float) Math.cos(floatValue5) * floatValue7;
              float floatValue8 = floatValue6 / this.septenaryAmount;
              float floatValue9 =
                  (float) Math.sin(floatValue5) * floatValue7 + 0.34F * floatValue4 * floatValue4;
              float floatValue10 = 1.0F - GuiShatterEffect.max((amount2 - 0.5F) / 0.5F);
              float floatValue11 = index % 2 == 0 ? 1 : -1;
              float floatValue12 =
                  floatValue4 * (floatValue11 * (0.35F + this.tertiaryAmountArray[index]));
              if (!(floatValue10 <= 0.0F)) {
                ShatterParticles.Velocity velocity = velocitys.get(0);
                for (int index2 = 1; index2 < velocitys.size() - 1; index2++) {
                  ShatterParticles.Velocity velocity2 = velocitys.get(index2);
                  ShatterParticles.Velocity velocity3 = velocitys.get(index2 + 1);
                  float floatValue13 = floatValue10 * floatValue2;
                  ShatterParticles.Velocity velocity4 = fragment.velocity;
                  ShatterParticles.Velocity velocity5 = velocity;
                  ShatterParticles.Velocity velocity6 = velocity4;
                  this.applyShatterState(
                      byteBuffer,
                      velocity,
                      velocity4,
                      floatValue12,
                      floatValue8,
                      floatValue9,
                      floatValue13,
                      floatValue3,
                      flag,
                      fragmentTransform,
                      false);
                  floatValue13 = floatValue10 * floatValue2;
                  ShatterParticles.Velocity velocity9 = fragment.velocity;
                  velocity5 = velocity2;
                  velocity6 = velocity9;
                  this.applyShatterState(
                      byteBuffer,
                      velocity2,
                      velocity9,
                      floatValue12,
                      floatValue8,
                      floatValue9,
                      floatValue13,
                      floatValue3,
                      flag,
                      fragmentTransform,
                      false);
                  floatValue13 = floatValue10 * floatValue2;
                  ShatterParticles.Velocity velocity12 = fragment.velocity;
                  velocity5 = velocity3;
                  velocity6 = velocity12;
                  this.applyShatterState(
                      byteBuffer,
                      velocity3,
                      velocity12,
                      floatValue12,
                      floatValue8,
                      floatValue9,
                      floatValue13,
                      floatValue3,
                      flag,
                      fragmentTransform,
                      false);
                  byteValue += 3;
                }
                for (int index3 = 0; index3 < velocitys.size(); index3++) {
                  ShatterParticles.Velocity velocity15 = velocitys.get(index3);
                  ShatterParticles.Velocity velocity16 =
                      velocitys.get((index3 + 1) % velocitys.size());
                  ShatterParticles.Velocity velocity17 =
                      new ShatterParticles.Velocity(
                          velocity15.amount
                              + (fragment.velocity.amount - velocity15.amount) * 0.008F,
                          velocity15.primaryAmount
                              + (fragment.velocity.primaryAmount - velocity15.primaryAmount)
                                  * 0.008F);
                  ShatterParticles.Velocity velocity18 =
                      new ShatterParticles.Velocity(
                          velocity16.amount
                              + (fragment.velocity.amount - velocity16.amount) * 0.008F,
                          velocity16.primaryAmount
                              + (fragment.velocity.primaryAmount - velocity16.primaryAmount)
                                  * 0.008F);
                  for (ShatterParticles.Velocity velocity19 :
                      new ShatterParticles.Velocity[] {
                        velocity15, velocity16, velocity18, velocity15, velocity18, velocity17
                      }) {
                    ShatterParticles.Velocity velocity20 = fragment.velocity;
                    float floatValue17 =
                        floatValue10 * floatValue2 * Math.min(1.0F, amount2 * 20.0F);
                    this.applyShatterState(
                        byteBuffer,
                        velocity19,
                        velocity20,
                        floatValue12,
                        floatValue8,
                        floatValue9,
                        floatValue17,
                        floatValue3,
                        flag,
                        fragmentTransform,
                        true);
                  }
                  byteValue += 6;
                }
              }
            }
            index++;
          }
        }
      }
      return 0;
    }

    private void applyShatterState(
        ByteBuffer byteBuffer,
        ShatterParticles.Velocity velocity,
        ShatterParticles.Velocity velocity2,
        float floatValue,
        float floatValue2,
        float floatValue3,
        float floatValue4,
        float floatValue5,
        boolean flag,
        GuiShatterEffect.FragmentTransform fragmentTransform,
        boolean flag2) {
      float floatValue6 = velocity.amount - velocity2.amount;
      float floatValue7 = floatValue6 * this.septenaryAmount;
      GuiShatterEffect.ensureInitialized();
      float floatValue8 = velocity.primaryAmount - velocity2.primaryAmount;
      float floatValue9 = (float) Math.cos(floatValue);
      float floatValue10 = (float) Math.sin(floatValue);
      float floatValue11 =
          0.5F
              + (velocity2.amount
                      + (floatValue7 * floatValue9 - floatValue8 * floatValue10)
                          / this.septenaryAmount
                      + floatValue2
                      - 0.5F)
                  * floatValue5;
      float floatValue12 =
          0.5F
              + (velocity2.primaryAmount
                      + floatValue7 * floatValue10
                      + floatValue8 * floatValue9
                      + floatValue3
                      - 0.5F)
                  * floatValue5;
      float amount2 = velocity.amount;
      float floatValue13 = 1.0F - velocity.primaryAmount;
      if (fragmentTransform != null) {
        floatValue11 =
            fragmentTransform.posOffsetX() + floatValue11 * fragmentTransform.posScaleX();
        floatValue12 =
            fragmentTransform.posOffsetY() + floatValue12 * fragmentTransform.posScaleY();
        amount2 = fragmentTransform.uvOffsetX() + amount2 * fragmentTransform.uvScaleX();
        floatValue13 = fragmentTransform.uvOffsetY() + floatValue13 * fragmentTransform.uvScaleY();
      }
      byteBuffer.putFloat(flag ? floatValue11 - 0.5F : floatValue11);
      byteBuffer.putFloat(flag ? 0.5F - floatValue12 : floatValue12);
      byteBuffer.putFloat(0.0F);
      byteBuffer.putFloat(amount2);
      byteBuffer.putFloat(floatValue13);
      byteBuffer.put((byte) (flag2 ? 160 : 255)).put((byte) (flag2 ? 210 : 255)).put((byte) -1);
      byteBuffer.put((byte) Math.round(GuiShatterEffect.max(floatValue4) * 255.0F));
    }
  }
}
