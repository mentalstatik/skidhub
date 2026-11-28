package water.client.module.features;

import java.util.List;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FireworksComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import water.client.internal.FlightAltitudeRules;
import water.client.internal.FlightRotationSmoother;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;

public final class AutoFlyModule extends FeatureModule {
  private final SettingValue<Boolean> autoTakeoffSetting = new SettingValue<>("Auto Takeoff", true);
  private final SettingValue<Boolean> autoRocketsSetting = new SettingValue<>("Auto Rockets", true);
  private final SettingValue<Float> boostBelowSpeedSetting =
      new SettingValue<>("Boost Below Speed", 1.1F, 0.4F, 2.5F);
  private final SettingValue<Float> lookAheadSetting =
      new SettingValue<>("Look Ahead", 36.0F, 16.0F, 64.0F);
  private final SettingValue<Float> elytraReserveSetting =
      new SettingValue<>("Elytra Reserve", 30.0F, 5.0F, 100.0F);
  private final FlightRotationSmoother flightRotationSmoother = new FlightRotationSmoother();
  private static AutoFlyModule INSTANCE;
  private float amount;
  private float yaw;
  private float primaryAmount;
  private int count;
  private int primaryCount;
  private int secondaryCount;
  private int slot;
  private int selectedSlot;
  private int tertiaryCount;
  private Hand hand;
  private boolean enabled;
  private Object object;
  private boolean primaryEnabled;
  private boolean secondaryEnabled;
  private boolean tertiaryEnabled;
  private Object primaryObject;

  public AutoFlyModule() {
    super("Auto Fly", FeatureCategory.MISC);
    this.slot = -1;
    this.selectedSlot = -1;
    INSTANCE = this;
    for (SettingValue settingValue :
        List.of(
            this.autoTakeoffSetting,
            this.autoRocketsSetting,
            this.boostBelowSpeedSetting,
            this.lookAheadSetting,
            this.elytraReserveSetting)) {
      this.addSetting(settingValue);
    }
  }

  public static boolean isEnabledForINSTANCE() {
    return INSTANCE != null
        && INSTANCE.isEnabled()
        && instance.player != null
        && instance.world != null
        && instance.currentScreen == null;
  }

  public static void isEnabledForAutoFlyModule() {
    if (INSTANCE != null && INSTANCE.isEnabled()) {
      INSTANCE.updateEnabled(false);
    }
  }

  @Override
  public void onEnable() {
    this.flightRotationSmoother.resetPrimaryAmount();
    this.secondaryCount = 0;
    this.primaryCount = 0;
    this.count = 0;
    this.tertiaryEnabled = false;
    this.secondaryEnabled = false;
    this.primaryEnabled = false;
    this.primaryObject = instance.world;
    float yaw2;
    float amount2 = yaw2 = instance.player == null ? 0.0F : instance.player.getYaw();
    this.yaw = yaw2;
    this.amount = amount2;
    this.primaryAmount = -8.0F;
    for (String text : new String[] {"Auto Mine"}) {
      FeatureModule string = ModuleManager.INSTANCE.computeString(text);
      if (string != null && string.isEnabled()) {
        string.updateEnabled(false);
      }
    }
  }

  @Override
  public void onDisable() {
    this.getInventoryForPlayer();
    this.flightRotationSmoother.resetPrimaryAmount();
    if (instance.options != null) {
      instance.options.jumpKey.setPressed(false);
    }
  }

  @Override
  public void onTick() {
    if (instance.player == null || instance.world == null || instance.interactionManager == null) {
      this.getInventoryForPlayer();
    } else if (this.primaryObject != instance.world) {
      this.updateEnabled(false);
    } else if (instance.currentScreen != null) {
      this.getInventoryForPlayer();
    } else {
      this.count++;
      if (this.primaryCount > 0) {
        this.primaryCount--;
      }
      if (this.secondaryCount > 0) {
        this.secondaryCount--;
      }
      instance.options.jumpKey.setPressed(false);
      ItemStack equippedStack = instance.player.getEquippedStack(EquipmentSlot.CHEST);
      if (equippedStack.isOf(Items.ELYTRA)
          && instance.player.isAlive()
          && !instance.player.isTouchingWater()) {
        int intValue = equippedStack.getMaxDamage() - equippedStack.getDamage();
        if (intValue <= this.elytraReserveSetting.getValue()) {
          this.primaryEnabled = true;
        }
        if (!instance.player.isGliding()) {
          this.getInventoryForPlayer();
          if (instance.player.isOnGround()) {
            if (this.secondaryEnabled || this.primaryEnabled) {
              this.updateEnabled(false);
              return;
            }
            if (this.autoTakeoffSetting.getValue()) {
              float yaw2 = instance.player.getYaw();
              if (this.getY(yaw2, -25.0F, 8.0) >= 6.0) {
                instance.options.jumpKey.setPressed(true);
              }
            }
          } else if (this.autoTakeoffSetting.getValue()
              && this.secondaryCount == 0
              && instance.player.getVelocity().y < 0.0
              && intValue > 1) {
            instance.player.networkHandler.sendPacket(
                new ClientCommandC2SPacket(instance.player, Mode.START_FALL_FLYING));
            this.secondaryCount = 10;
          }
        } else {
          this.secondaryEnabled = true;
          double doubleValue = this.distanceTo();
          boolean tertiaryEnabled2 = this.tertiaryEnabled;
          this.tertiaryEnabled =
              FlightAltitudeRules.matchesEnabled(
                  this.tertiaryEnabled, doubleValue, instance.player.getVelocity().y);
          double length = instance.player.getVelocity().length();
          double doubleValue2 =
              Math.min(
                  this.lookAheadSetting.getValue().floatValue(),
                  Math.max(16.0, length * 22.0 + 8.0));
          float yaw3 = instance.player.getYaw();
          float pitch = instance.player.getPitch();
          double y = this.getY(yaw3, pitch, doubleValue2);
          Vec3d velocity = instance.player.getVelocity();
          if (length > 0.1) {
            float yaw5 = (float) Math.toDegrees(Math.atan2(velocity.z, velocity.x)) - 90.0F;
            float pitch3 =
                (float)
                    (-Math.toDegrees(Math.atan2(velocity.y, Math.hypot(velocity.x, velocity.z))));
            y = Math.min(y, this.getY(yaw5, pitch3, doubleValue2));
          }
          if (this.count % 4 == 0
              || tertiaryEnabled2 != this.tertiaryEnabled
              || y < Math.max(8.0, length * 10.0)) {
            this.getYaw(doubleValue2, doubleValue);
          }
          float[] floatValues =
              this.flightRotationSmoother.copySignWithAmountAmountAmount(
                  instance.player.getYaw(),
                  instance.player.getPitch(),
                  this.yaw,
                  this.primaryAmount);
          instance.player.setYaw(floatValues[0]);
          instance.player.setPitch(floatValues[1]);
          yaw3 = floatValues[0];
          pitch = floatValues[1];
          double y2 = this.getY(yaw3, pitch, doubleValue2);
          boolean flag =
              Math.abs(MathHelper.wrapDegrees(this.yaw - floatValues[0])) < 12.0F
                  && Math.abs(this.primaryAmount - floatValues[1]) < 10.0F;
          boolean flag2 = instance.player.getVelocity().y < -0.3 && doubleValue < 12.0;
          boolean flag3 =
              FlightAltitudeRules.matchesEnabled(
                  this.autoRocketsSetting.getValue() && !this.tertiaryEnabled,
                  this.primaryEnabled,
                  this.primaryCount,
                  flag,
                  Math.min(y2, y),
                  length,
                  this.boostBelowSpeedSetting.getValue().floatValue(),
                  flag2,
                  this.primaryAmount);
          if (this.hand != null) {
            this.getInventory(flag3);
          } else if (flag3
              && !instance.player.isUsingItem()
              && !instance.options.useKey.isPressed()
              && !instance.interactionManager.isBreakingBlock()) {
            this.getInventory();
          }
        }
      } else {
        this.updateEnabled(false);
      }
    }
  }

  private void getYaw(double doubleValue, double doubleValue2) {
    float yaw2 = instance.player.getYaw();
    float floatValue = -55.0F;
    double doubleValue3 = -1.7976931348623157E308;
    float floatValue2;
    if (this.primaryEnabled) {
      floatValue2 = 12.0F;
    } else {
      floatValue2 =
          FlightAltitudeRules.computeAmount(
              this.tertiaryEnabled, doubleValue2, instance.player.getVelocity().y);
    }
    float floatValue3 = floatValue2;
    float[] floatValues =
        this.primaryEnabled
            ? new float[] {14.0F, 6.0F, -15.0F, -35.0F}
            : new float[] {floatValue2, 0.0F, 6.0F, 12.0F, -8.0F, -22.0F, -40.0F, -60.0F};
    boolean flag = false;
    double doubleValue4 =
        Math.min(doubleValue, Math.max(12.0, instance.player.getVelocity().length() * 12.0));
    if (this.tertiaryEnabled) {
      for (float floatValue4 :
          new float[] {
            0.0F, -25.0F, 25.0F, -50.0F, 50.0F, -85.0F, 85.0F, -130.0F, 130.0F, 180.0F
          }) {
        float yaw3 = instance.player.getYaw() + floatValue4;
        if (this.getY(yaw3, 12.0F, doubleValue) >= doubleValue4) {
          flag = true;
          break;
        }
      }
    }
    for (float floatValue5 :
        new float[] {0.0F, -25.0F, 25.0F, -50.0F, 50.0F, -85.0F, 85.0F, -130.0F, 130.0F, 180.0F}) {
      for (float pitch : floatValues) {
        float yaw4 = instance.player.getYaw() + floatValue5;
        double y = this.getY(yaw4, pitch, doubleValue);
        if (!flag || !(pitch < 6.0F) && !(y < doubleValue4)) {
          double doubleValue5 = y * 4.0 - Math.abs(floatValue5) * 0.08;
          double doubleValue6 =
              doubleValue5
                  - Math.abs(MathHelper.wrapDegrees(yaw4 - this.amount)) * 0.035
                  - Math.abs(pitch - floatValue3) * 0.6;
          double doubleValue7 =
              doubleValue6 - Math.abs(MathHelper.wrapDegrees(yaw4 - this.yaw)) * 0.04;
          if (y < 8.0) {
            doubleValue7 -= 80.0;
          }
          if (doubleValue7 > doubleValue3) {
            doubleValue3 = doubleValue7;
            yaw2 = yaw4;
            floatValue = pitch;
          }
        }
      }
    }
    this.yaw = yaw2;
    this.primaryAmount = floatValue;
  }

  private double getY(float yaw2, float pitch, double doubleValue) {
    Vec3d vec3d = Vec3d.fromPolar(pitch, yaw2);
    Vec3d vec3d2 =
        new Vec3d(instance.player.getX(), instance.player.getY(), instance.player.getZ());
    Box box = instance.player.getBoundingBox().expand(0.4, 0.25, 0.4);
    double value = 0.75;
    while (value <= doubleValue) {
      Vec3d vec = vec3d.multiply(value);
      BlockPos pos = BlockPos.ofFloored(vec3d2.add(vec));
      if (pos.getY() >= instance.world.getBottomY() + 3 && instance.world.isChunkLoaded(pos)) {
        if (instance.world.getFluidState(pos).isEmpty()
            && instance.world.isSpaceEmpty(instance.player, box.offset(vec))) {
          value += 0.75;
          continue;
        }
        return value - 0.75;
      }
      return value - 0.75;
    }
    return doubleValue;
  }

  private double distanceTo() {
    Vec3d start = new Vec3d(instance.player.getX(), instance.player.getY(), instance.player.getZ());
    BlockHitResult blockHitResult =
        instance.world.raycast(
            new RaycastContext(
                start,
                start.add(0.0, -96.0, 0.0),
                ShapeType.COLLIDER,
                FluidHandling.ANY,
                instance.player));
    return start.distanceTo(blockHitResult.getPos());
  }

  private boolean isOf(ItemStack itemStack) {
    if (!itemStack.isOf(Items.FIREWORK_ROCKET)) {
      return false;
    }
    FireworksComponent fireworksComponent = itemStack.get(DataComponentTypes.FIREWORKS);
    return fireworksComponent == null || fireworksComponent.explosions().isEmpty();
  }

  private void getInventory() {
    this.selectedSlot = instance.player.getInventory().getSelectedSlot();
    this.slot = this.selectedSlot;
    this.hand = Hand.OFF_HAND;
    ItemStack offHandStack = instance.player.getOffHandStack();
    AutoFlyModule autoFlyModule = this;
    if (!autoFlyModule.isOf(offHandStack)) {
      ItemStack mainHandStack = instance.player.getMainHandStack();
      autoFlyModule = this;
      if (!autoFlyModule.isOf(mainHandStack)) {
        this.slot = -1;
        for (int index = 0; index < 9; index++) {
          ItemStack stack = instance.player.getInventory().getStack(index);
          autoFlyModule = this;
          if (autoFlyModule.isOf(stack)) {
            this.slot = index;
            break;
          }
        }
      }
      if (this.slot < 0) {
        this.getInventoryForPlayer();
        this.primaryCount = 20;
        return;
      }
      this.hand = Hand.MAIN_HAND;
      PlayerInventory inventory = instance.player.getInventory();
      inventory.setSelectedSlot(this.slot);
    }
    this.object = instance.player;
    this.enabled = false;
    this.tertiaryCount = 2;
  }

  private void getInventory(boolean flag) {
    if (instance.player == this.object) {
      int selectedSlot2 = instance.player.getInventory().getSelectedSlot();
      if (selectedSlot2 == this.slot) {
        if (this.enabled) {
          int tertiaryCount2;
          selectedSlot2 = tertiaryCount2 = this.tertiaryCount - 1;
          this.tertiaryCount = tertiaryCount2;
          if (selectedSlot2 <= 0) {
            this.getInventoryForPlayer();
          }
          return;
        }
        if (flag
            && !instance.player.isUsingItem()
            && !instance.options.useKey.isPressed()
            && !instance.interactionManager.isBreakingBlock()) {
          int tertiaryCount3;
          selectedSlot2 = tertiaryCount3 = this.tertiaryCount - 1;
          this.tertiaryCount = tertiaryCount3;
          if (selectedSlot2 > 0) {
            return;
          }
          ItemStack stackInHand = instance.player.getStackInHand(this.hand);
          if (!this.isOf(stackInHand)) {
            this.getInventoryForPlayer();
            this.primaryCount = 20;
            return;
          }
          FireworksComponent fireworksComponent = stackInHand.get(DataComponentTypes.FIREWORKS);
          int intValue = fireworksComponent == null ? 0 : fireworksComponent.flightDuration();
          ActionResult actionResult =
              instance.interactionManager.interactItem(instance.player, this.hand);
          this.primaryCount =
              (actionResult.isAccepted()
                  ? Math.max(40, 10 * (1 + Math.max(0, intValue)) + 22)
                  : 40);
          this.enabled = true;
          this.tertiaryCount = 2;
          return;
        }
        this.getInventoryForPlayer();
        this.primaryCount = Math.max(this.primaryCount, 10);
        return;
      }
    }
    this.getInventoryForPlayer();
    this.primaryCount = Math.max(this.primaryCount, 20);
  }

  private void getInventoryForPlayer() {
    if (this.hand == Hand.MAIN_HAND && instance.player != null) {
      if (instance.player == this.object) {
        if (instance.world == this.primaryObject) {
          if (this.selectedSlot >= 0) {
            int selectedSlot2 = instance.player.getInventory().getSelectedSlot();
            if (selectedSlot2 == this.slot) {
              PlayerInventory inventory = instance.player.getInventory();
              inventory.setSelectedSlot(this.selectedSlot);
            }
          }
        }
      }
    }
    Object value = null;
    this.hand = (Hand) value;
    Object object2 = null;
    this.object = object2;
    this.selectedSlot = -1;
    this.slot = -1;
    this.tertiaryCount = 0;
    this.enabled = false;
  }
}
