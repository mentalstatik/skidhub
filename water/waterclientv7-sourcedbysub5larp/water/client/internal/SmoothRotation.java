package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class SmoothRotation extends RotationMode {
  public static SmoothRotation.Phase phase = SmoothRotation.Phase.IDLE;
  public static float amount;
  public static float primaryAmount;
  public static float secondaryAmount;
  public static float tertiaryAmount;
  public static int count;
  public static int primaryCount;
  public static int secondaryCount;
  public static Rotation rotation;

  public static boolean matchesState() {
    return !phase.equals(SmoothRotation.Phase.IDLE);
  }

  private void canComputeAmount() {
    Rotation rotation2 = new Rotation(InstantRotation.yaw, InstantRotation.pitch);
    if (canComputeAmount(rotation2, secondaryAmount, tertiaryAmount)) {
      this.resetPhase();
    }
  }

  @AlternateSubscribe
  public void onEvent(AlternateWorldRenderEvent alternateWorldRenderEvent) {
    if (instance.player != null && matchesState()) {
      instance.player.bodyYaw = PlayerUtils.getX(instance.player.getYaw());
    }
  }

  @AlternateSubscribe
  public void onEvent(AlternateClientTickEvent alternateClientTickEvent) {
    if (phase.equals(SmoothRotation.Phase.AIM) && secondaryCount > primaryCount) {
      phase = SmoothRotation.Phase.RESET;
    }
    if (phase.equals(SmoothRotation.Phase.RESET)) {
      this.canComputeAmount();
    }
    secondaryCount++;
  }

  public static void canComputeAmount(
      Rotation rotation2,
      float amount2,
      float primaryAmount2,
      float secondaryAmount2,
      float tertiaryAmount2,
      int primaryCount2,
      int count2) {
    if (count <= count2) {
      if (phase.equals(SmoothRotation.Phase.IDLE)) {
        InstantRotation.enabled = true;
      }
      amount = amount2;
      primaryAmount = primaryAmount2;
      secondaryAmount = secondaryAmount2;
      tertiaryAmount = tertiaryAmount2;
      primaryCount = primaryCount2;
      count = count2;
      phase = SmoothRotation.Phase.AIM;
      rotation = rotation2;
      canComputeAmount(rotation2, amount2, primaryAmount2);
    }
  }

  public static void updateEnabled(
      Rotation rotation2, float floatValue, float floatValue2, int intValue, int intValue2) {
    canComputeAmount(
        rotation2, floatValue, floatValue, floatValue2, floatValue2, intValue, intValue2);
  }

  static boolean canComputeAmount(Rotation rotation2, float floatValue, float floatValue2) {
    if (instance.player == null) {
      return false;
    }
    Rotation rotation3 = new Rotation(instance.player);
    float floatValue3 = MathUtils.primaryComputeAmount(rotation2.yaw - rotation3.yaw);
    float floatValue4 = rotation2.pitch - rotation3.pitch;
    float floatValue5 = Math.min(Math.abs(floatValue3), floatValue);
    float floatValue6 = Math.min(Math.abs(floatValue4), floatValue2);
    instance.player.setYaw(
        instance.player.headYaw =
            instance.player.headYaw
                + CombatCooldown.getAmount(
                    MathUtils.octonaryComputeAmount(floatValue3, -floatValue5, floatValue5)));
    instance.player.setPitch(
        MathUtils.octonaryComputeAmount(
            instance.player.getPitch()
                + CombatCooldown.getAmount(
                    MathUtils.octonaryComputeAmount(floatValue4, -floatValue6, floatValue6)),
            -90.0F,
            90.0F));
    secondaryCount = 0;
    return new Rotation(instance.player).computeAmount(rotation2) < 1.0F;
  }

  public void resetPhase() {
    phase = SmoothRotation.Phase.IDLE;
    count = 0;
    InstantRotation.enabled = false;
  }

  public static void resetPhaseForSmoothRotation() {
    if (phase == SmoothRotation.Phase.AIM) {
      phase = SmoothRotation.Phase.RESET;
      secondaryCount = 0;
      if (secondaryAmount <= 0.0F) {
        secondaryAmount = 30.0F;
      }
      if (tertiaryAmount <= 0.0F) {
        tertiaryAmount = 30.0F;
      }
    }
  }

  public static void primaryResetPhase() {
    phase = SmoothRotation.Phase.IDLE;
    count = 0;
    secondaryCount = 0;
    rotation = null;
    InstantRotation.enabled = false;
  }

  public static void ensureInitialized() {}

  @Environment(EnvType.CLIENT)
  public enum Phase {
    AIM,
    RESET,
    IDLE;
  }
}
