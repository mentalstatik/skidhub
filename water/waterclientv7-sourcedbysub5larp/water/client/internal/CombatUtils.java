package water.client.internal;

import java.security.SecureRandom;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import net.minecraft.world.World;
import water.client.internal.alternate.AuraModule;

@Environment(EnvType.CLIENT)
public final class CombatUtils implements AlternateMinecraftAccess {
  private static final SecureRandom SECURE_RANDOM = new SecureRandom();
  private static final MinecraftClient instance = MinecraftClient.getInstance();
  public static long timestamp;
  public static int count = -1;
  private static final AttackTiming cooldownTimer = new AttackTiming();
  private static boolean enabled;
  private static int primaryCount;

  public static void resetTimestamp() {
    timestamp++;
  }

  public static void resetTimestampForCombatUtils() {
    timestamp = 0L;
  }

  public static boolean matchesStateForCombatUtils() {
    return timestamp % 7L == 3L;
  }

  public static PlayerEntity getPlayer() {
    return instance.player;
  }

  public static World getWorld() {
    return instance.world;
  }

  public static float computeAmount(float floatValue) {
    return (float) (floatValue + (SECURE_RANDOM.nextGaussian() * 0.2F * 2.0 - 0.2F));
  }

  public static boolean matchesCount(int intValue) {
    return SECURE_RANDOM.nextInt(intValue + 1) >= 1.0F * (1.0F / Math.max(intValue, 1.0F));
  }

  public static boolean matchesStateForSECURE_RANDOM() {
    return SECURE_RANDOM.nextInt(2) == 1;
  }

  public static float nextFloat() {
    return SECURE_RANDOM.nextFloat(0.0F, 1.0F);
  }

  public static float nextFloatForCombatUtils() {
    return nextFloat();
  }

  public static int matchesState() {
    return matchesStateForSECURE_RANDOM() ? 1 : -1;
  }

  public static int getInventory() {
    if (instance.player == null) {
      return -1;
    }
    for (int index = 0; index < 9; index++) {
      if (instance.player.getInventory().getStack(index).getItem() instanceof AxeItem) {
        return index;
      }
    }
    return -1;
  }

  public static Runnable[] hitShieldBreakTaskForUse(LivingEntity get, boolean flag) {
    Runnable[] runnableArray = new Runnable[] {() -> {}, () -> {}};
    if (flag && instance.player != null) {
      if (get instanceof PlayerEntity playerEntity) {
        if (!playerEntity.isBlocking()) {
          return runnableArray;
        }
        ItemStack mainHandStack = playerEntity.getMainHandStack();
        ItemStack offHandStack = playerEntity.getOffHandStack();
        Item item = mainHandStack.isEmpty() ? null : mainHandStack.getItem();
        Item item2 = offHandStack.isEmpty() ? null : offHandStack.getItem();
        if (item == Items.SHIELD || item2 == Items.SHIELD) {
          int selectedSlot = instance.player.getInventory().getSelectedSlot();
          int intValue;
          if ((intValue = getInventory()) != -1 && intValue != selectedSlot) {
            int selectedSlot2 = intValue;
            runnableArray[0] =
                () -> {
                  if (instance.getNetworkHandler() != null) {
                    instance
                        .getNetworkHandler()
                        .sendPacket(new UpdateSelectedSlotC2SPacket(selectedSlot2));
                  }
                };
            runnableArray[1] =
                () -> {
                  if (instance.getNetworkHandler() != null) {
                    instance
                        .getNetworkHandler()
                        .sendPacket(new UpdateSelectedSlotC2SPacket(selectedSlot));
                  }
                };
          }
        }
      }
      return runnableArray;
    } else {
      return runnableArray;
    }
  }

  public static Runnable[] resetShieldSilentTaskForUse() {
    Runnable[] runnableArray = new Runnable[] {() -> {}, () -> {}};
    if (instance.player != null) {
      if (instance.player.isBlocking()) {
        Hand activeHand = instance.player.getActiveHand();
        if (activeHand == null) {
          return runnableArray;
        }
        runnableArray[0] =
            () ->
                instance
                    .getNetworkHandler()
                    .sendPacket(
                        new PlayerActionC2SPacket(
                            Action.RELEASE_USE_ITEM, BlockPos.ORIGIN, Direction.DOWN));
        runnableArray[1] =
            () ->
                instance
                    .getNetworkHandler()
                    .sendPacket(
                        new PlayerInteractItemC2SPacket(
                            activeHand, 0, instance.player.getYaw(), instance.player.getPitch()));
      }
      return runnableArray;
    } else {
      return runnableArray;
    }
  }

  public static Runnable[] skipSilentSprintingTaskForUse(boolean flag) {
    Runnable[] runnableArray = new Runnable[] {() -> {}, () -> {}};
    if (flag && instance.player != null) {
      if (instance.player.isSprinting()
          && !instance.player.isOnGround()
          && !instance.player.isSubmergedIn(FluidTags.WATER)) {
        runnableArray[0] =
            () -> {
              instance.player.setSprinting(false);
              instance
                  .getNetworkHandler()
                  .sendPacket(new ClientCommandC2SPacket(instance.player, Mode.STOP_SPRINTING));
            };
        runnableArray[1] =
            () -> {
              instance.player.setSprinting(true);
              instance
                  .getNetworkHandler()
                  .sendPacket(new ClientCommandC2SPacket(instance.player, Mode.START_SPRINTING));
            };
      }
      return runnableArray;
    } else {
      return runnableArray;
    }
  }

  public static double getPos() {
    if (instance.world != null && instance.player != null) {
      Vec3d eyePos = instance.player.getEyePos();
      double doubleValue = 4.0;
      double doubleValue2 = 320.0;
      double doubleValue3 = -64.0;
      float x = instance.player.getWidth() / 2.0F - 0.01F;
      for (Vec3d start :
          Arrays.asList(
              eyePos.add(-x, 0.0, -x),
              eyePos.add(x, 0.0, x),
              eyePos.add(x, 0.0, -x),
              eyePos.add(-x, 0.0, x))) {
        BlockHitResult blockHitResult =
            instance.world.raycast(
                new RaycastContext(
                    start,
                    start.add(0.0, -2.0, 0.0),
                    ShapeType.VISUAL,
                    FluidHandling.ANY,
                    instance.player));
        BlockHitResult blockHitResult2 =
            instance.world.raycast(
                new RaycastContext(
                    start,
                    start.add(0.0, 2.0, 0.0),
                    ShapeType.VISUAL,
                    FluidHandling.ANY,
                    instance.player));
        if (doubleValue2 > blockHitResult2.getPos().y) {
          doubleValue2 = blockHitResult2.getPos().y;
        }
        if (doubleValue3 < blockHitResult.getPos().y) {
          doubleValue3 = blockHitResult.getPos().y;
        }
        double doubleValue4 = doubleValue2 - doubleValue3;
        if (doubleValue > doubleValue4) {
          doubleValue = doubleValue4;
        }
      }
      return doubleValue - instance.player.getHeight();
    } else {
      return 1.0;
    }
  }

  public static double getVelocity() {
    if (instance.player == null) {
      return 0.0;
    }
    double fallDistance = instance.player.fallDistance;
    if (instance.world != null
        && !instance.player.isOnGround()
        && instance.player.getVelocity().y < -0.0784000015258789) {
      boolean flag = !instance.world.getFluidState(instance.player.getBlockPos()).isEmpty();
      boolean flag2 = !instance.world.getFluidState(instance.player.getBlockPos().up()).isEmpty();
      if (!flag
          && !flag2
          && instance.player.fallDistance < -instance.player.getVelocity().y
          && instance.player.age > 6) {
        fallDistance = -instance.player.getVelocity().y;
      }
    }
    return fallDistance;
  }

  public static boolean hasStatusEffect(boolean flag) {
    if (flag && instance.player != null) {
      float floatValue = 0.0F;
      if (matchesStateForCombatUtils() && getPos() > 0.20000005F) {
        floatValue = 0.2F;
      }
      boolean flag2 = getVelocity() > floatValue || getPos() < 0.1F;
      if (flag2) {
        return true;
      }
      boolean of = instance.world.getBlockState(instance.player.getBlockPos()).isOf(Blocks.COBWEB);
      boolean flag3 =
          !instance.player.isJumping()
                  && (instance.player.isTouchingWater() || instance.player.isInLava())
              || instance.player.isSubmergedIn(FluidTags.WATER)
              || instance.player.isSubmergedIn(FluidTags.LAVA)
              || of;
      return flag3
          || !instance.player.isJumping()
              && instance.player.age > 6
              && AuraModule.extraSettingsSetting.isEnabled("Smart Crits")
          || instance.player.isClimbing()
          || instance.player.hasVehicle()
          || instance.player.hasStatusEffect(StatusEffects.BLINDNESS)
          || instance.player.hasStatusEffect(StatusEffects.LEVITATION)
          || instance.player.hasStatusEffect(StatusEffects.SLOW_FALLING)
          || instance.player.getAbilities().flying;
    } else {
      return true;
    }
  }

  public static boolean canAttackEntity(
      LivingEntity target, Runnable runnable, Runnable runnable2, Hand hand) {
    if (runnable != null) {
      runnable.run();
    }
    if (target != null && instance.interactionManager != null && instance.player != null) {
      instance.interactionManager.attackEntity(instance.player, target);
      if (hand != null) {
        instance.player.swingHand(hand);
      }
      resetTimestamp();
      cooldownTimer.resetStartTime();
    }
    if (runnable2 != null) {
      runnable2.run();
    }
    return target != null;
  }

  public static long getAttributeValue() {
    if (instance.player == null) {
      return 500L;
    }
    double attributeValue = instance.player.getAttributeValue(EntityAttributes.ATTACK_SPEED);
    long longValue = (long) (1.0 / attributeValue * 1000.0 * (1.0F - Math.min(0.2F, 1.0F)));
    long longValue2;
    if (AuraModule.attackTimingSetting.equalsIgnoreCase("Dynamic")) {
      longValue2 = longValue + ThreadLocalRandom.current().nextLong(10L, 50L);
    } else {
      longValue2 = longValue + 40L;
    }
    return longValue2;
  }

  public static boolean matchesDistance(long longValue) {
    return cooldownTimer.matchesDistanceWithDistance(getAttributeValue() + longValue);
  }

  public static boolean matchesDistance() {
    return matchesDistance(0L);
  }

  public static boolean matchesDistanceForCooldownTimer(long longValue) {
    return cooldownTimer.matchesDistanceWithDistance(longValue);
  }

  public static float min() {
    return Math.min((float) cooldownTimer.getTimestamp() / (float) getAttributeValue(), 1.0F);
  }

  public static float getTimestamp() {
    return (float) cooldownTimer.getTimestamp();
  }

  public static boolean canYaw(LivingEntity livingEntity, double doubleValue) {
    return livingEntity != null
        && CombatRaytrace.canRenderTickCounter(
            MathHelper.wrapDegrees(instance.player.getYaw()),
            instance.player.getPitch(),
            (float) doubleValue,
            livingEntity);
  }

  public static boolean matchesDistance(
      LivingEntity get, boolean flag, boolean flag2, long longValue, float[] floatValues) {
    if (get != null) {
      float floatValue = floatValues[0];
      if (!AimRotationUtils.matchesEntity(get, floatValue)) {
        return false;
      }
    }
    if (!matchesDistance(longValue)) {
      return false;
    }
    boolean flag3 = hasStatusEffect(flag2);
    if (flag3 && flag && !canYaw(get, floatValues[0])) {
      flag3 = false;
    }
    return flag3;
  }

  public static boolean matchesDistance(LivingEntity get, long longValue, float[] floatValues) {
    return matchesDistance(get, false, false, longValue, floatValues);
  }

  public static boolean matchesDistance(LivingEntity get, float[] floatValues) {
    if (get != null) {
      if (matchesDistance(get, -80L, floatValues)
          && !instance.player.isOnGround()
          && !instance.player.isSubmergedIn(FluidTags.WATER)
          && instance.player.getVelocity().y <= 0.0030162615090425808) {
        return true;
      }
    }
    return false;
  }

  public static boolean matchesDistanceForPlayer(LivingEntity get, float[] floatValues) {
    if (get != null) {
      if (matchesDistance(get, -60L, floatValues)
          && !instance.player.isOnGround()
          && !instance.player.isSubmergedIn(FluidTags.WATER)
          && instance.player.getVelocity().y <= 0.16477328182606651) {
        return true;
      }
    }
    return false;
  }

  public static void resetEnabled() {
    enabled = false;
    primaryCount = 0;
  }

  public static void resetEnabled(LivingEntity livingEntity) {
    if (livingEntity != null && primaryCount != 0) {}
    resetEnabled();
  }

  private CombatUtils() {
    throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
  }

  public static AttackTiming getCooldownTimer() {
    return cooldownTimer;
  }

  public static void ensureInitialized() {}
}
