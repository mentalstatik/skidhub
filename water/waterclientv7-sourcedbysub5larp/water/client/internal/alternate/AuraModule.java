package water.client.internal.alternate;

import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.item.ShieldItem;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import water.client.internal.AimRotationUtils;
import water.client.internal.AimSmoothing;
import water.client.internal.AlternateBooleanSetting;
import water.client.internal.AlternateClientTickEvent;
import water.client.internal.AlternateModeSetting;
import water.client.internal.AlternateModule;
import water.client.internal.AlternateModuleCategory;
import water.client.internal.AlternateNumberSetting;
import water.client.internal.AlternateSubscribe;
import water.client.internal.AlternateToggleGroupSetting;
import water.client.internal.BotDetector;
import water.client.internal.ClientBootstrap;
import water.client.internal.CombatUtils;
import water.client.internal.ModuleInfo;
import water.client.internal.MovementUtils;
import water.client.internal.PlayerTickHeadEvent;
import water.client.internal.PlayerUtils;
import water.client.internal.SmoothRotation;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;

@ModuleInfo(
    name = "Aura",
    description = "Bypasses strict Polar / FunTime / PokiTime anticheats",
    category = AlternateModuleCategory.Combat,
    bind = 82)
@Environment(EnvType.CLIENT)
public class AuraModule extends AlternateModule {
  public static AlternateNumberSetting attackRangeSetting =
      new AlternateNumberSetting("Attack Range", 3.0F, 3.0F, 6.0F, 0.1F, false);
  public static AlternateNumberSetting preAimRangeSetting =
      new AlternateNumberSetting("Pre-Aim Range", 1.0F, 0.0F, 5.0F, 0.1F, false);
  public static AlternateModeSetting rotationModeSetting =
      new AlternateModeSetting("Rotation Mode", "HvH", "HvH", "Adaptive", "TriggerBot", "Neural");
  public static AlternateToggleGroupSetting targetsSetting =
      new AlternateToggleGroupSetting(
          "Targets",
          new AlternateBooleanSetting("Players", true),
          new AlternateBooleanSetting("Unarmored", true),
          new AlternateBooleanSetting("Mobs", true));
  public static AlternateModeSetting attackTimingSetting =
      new AlternateModeSetting("Attack Timing", "Fast", "Fast", "Dynamic");
  public static AlternateToggleGroupSetting preAttackChecksSetting =
      new AlternateToggleGroupSetting(
          "Pre-Attack Checks",
          new AlternateBooleanSetting("Through Blocks", false),
          new AlternateBooleanSetting("Weapon Only", false),
          new AlternateBooleanSetting("No Attack While Eating", true),
          new AlternateBooleanSetting("No Attack In Inventory", false),
          new AlternateBooleanSetting("Auto Shield Breaker", false),
          new AlternateBooleanSetting("Drop Shield On Hit", false));
  public static AlternateToggleGroupSetting extraSettingsSetting =
      new AlternateToggleGroupSetting(
          "Extra Settings",
          new AlternateBooleanSetting("Legit Sprint", false),
          new AlternateBooleanSetting("Smart Crits", false),
          new AlternateBooleanSetting("Mace Helper", false));
  public static AlternateModeSetting movementModeSetting =
      new AlternateModeSetting("Movement Mode", "Default", "Default", "Free", "Target");
  public static LivingEntity get;
  public static boolean enabled = false;
  public static long updatedAtMillis = 0L;
  public static long timestamp = ThreadLocalRandom.current().nextLong(90000L, 180000L);
  public static boolean primaryEnabled = false;
  public static long updatedAtMillisTimestamp = 0L;
  public static int selectedSlot = -1;
  public static int count = 0;
  public static int primaryCount = 0;

  public AuraModule() {
    ModuleManager.ensureInitialized();
    super();
    this.addAll(
        attackRangeSetting,
        preAimRangeSetting,
        rotationModeSetting,
        targetsSetting,
        attackTimingSetting,
        preAttackChecksSetting,
        extraSettingsSetting,
        movementModeSetting);
    FeatureModule.ensureInitialized();
  }

  @AlternateSubscribe
  public void onEvent(AlternateClientTickEvent alternateClientTickEvent) {
    ModuleManager.ensureInitialized();
    if (this.isEnabledForMovementModeSetting()) {
      this.canNetworkHandler();
    } else {
      this.resetPhase();
    }
  }

  @AlternateSubscribe
  public void onEvent(PlayerTickHeadEvent playerTickHeadEvent) {
    ModuleManager.ensureInitialized();
    if (!instance.player.isAlive()) {
      this.toggle();
    } else {
      label62:
      {
        if (get != null) {
          LivingEntity get2 = get;
          if (this.isEnabled(get2)) {
            break label62;
          }
        }
        this.getEyePos();
      }
      if (get != null && instance.player != null && instance.world != null) {
        if (movementModeSetting.equalsIgnoreCase("Free")
            && !enabled
            && instance.currentScreen == null
            && MovementUtils.isPressed()) {
          MovementUtils.setPressed(instance.gameRenderer.getCamera().getYaw());
        }
        if (movementModeSetting.equalsIgnoreCase("Target")
            && !enabled
            && instance.currentScreen == null
            && MovementUtils.isPressed()) {
          instance.player.getYaw();
          new Vec3d(get.getX(), get.getY(), get.getZ());
          MovementUtils.setPressed();
        }
        if (CombatUtils.matchesDistanceForPlayer(get, getSettingsForAttackRangeSetting())) {
          instance.player.setSprinting(false);
          instance.options.sprintKey.setPressed(false);
        }
        if (this.isEnabledAndEnabledForExtraSettingsSetting()) {
          this.attackEntity();
        } else if (movementModeSetting.equalsIgnoreCase("Free")) {
          this.resetPhase();
        }
      } else {
        this.getINSTANCE();
      }
      if (count > 0) {
        count--;
        if (count == 0 && selectedSlot != -1 && instance.player != null) {
          instance.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(selectedSlot));
          selectedSlot = -1;
        }
      }
    }
  }

  public static float[] getSettingsForAttackRangeSetting() {
    return new float[] {attackRangeSetting.getSettings(), preAimRangeSetting.getSettings()};
  }

  public boolean matchesState() {
    return true;
  }

  public void attackEntity() {
    ModuleManager.ensureInitialized();
    if (!(AimRotationUtils.length(get) >= attackRangeSetting.getSettings())) {
      float[] floatValues = getSettingsForAttackRangeSetting();
      floatValues = new float[] {floatValues[0], floatValues[1], floatValues[0] + floatValues[1]};
      boolean flag =
          !instance.player.hasStatusEffect(StatusEffects.BLINDNESS)
              && !instance.player.isFlyingVehicle()
              && !extraSettingsSetting.isEnabled("Legit Sprint");
      if (get != null) {
        LivingEntity livingEntity = get;
        this.matchesState();
        CombatUtils.resetEnabled(livingEntity);
        livingEntity = get;
        this.matchesState();
        boolean flag2 = CombatUtils.matchesDistance(livingEntity, true, true, 0L, floatValues);
        if (flag2) {
          Runnable[] runnableArray =
              CombatUtils.hitShieldBreakTaskForUse(
                  get, preAttackChecksSetting.isEnabled("Auto Shield Breaker"));
          Runnable[] runnableArray2 = CombatUtils.resetShieldSilentTaskForUse();
          Runnable[] runnableArray3 = CombatUtils.skipSilentSprintingTaskForUse(flag);
          int intValue = -1;
          int selectedSlot2 = instance.player.getInventory().getSelectedSlot();
          LivingEntity livingEntity3 = get;
          if (this.isEnabledForExtraSettingsSetting()) {
            intValue = this.getInventory();
          }
          int selectedSlot3 = intValue;
          Runnable runnable =
              () -> {
                ModuleManager.ensureInitialized();
                if (selectedSlot3 != -1 && selectedSlot3 != selectedSlot2) {
                  instance.player.networkHandler.sendPacket(
                      new UpdateSelectedSlotC2SPacket(selectedSlot3));
                } else {
                  runnableArray3[0].run();
                  runnableArray2[0].run();
                  runnableArray[0].run();
                }
              };
          Runnable runnable2 =
              () -> {
                ModuleManager.ensureInitialized();
                if (selectedSlot3 != -1 && selectedSlot3 != selectedSlot2) {
                  selectedSlot = selectedSlot2;
                  count = 1;
                } else {
                  runnableArray[1].run();
                  runnableArray2[1].run();
                  runnableArray3[1].run();
                }
              };
          if (preAttackChecksSetting.isEnabled("Drop Shield On Hit")
              && instance.player.getActiveItem().getItem().equals(Items.SHIELD)
              && instance.player.isUsingItem()) {
            instance.interactionManager.stopUsingItem(instance.player);
          }
          instance.player.setSprinting(false);
          instance.options.sprintKey.setPressed(false);
          Hand MAIN_HAND = Hand.MAIN_HAND;
          LivingEntity target = get;
          CombatUtils.canAttackEntity(target, runnable, runnable2, MAIN_HAND);
        }
      }
    }
  }

  private void canNetworkHandler() {
    float[] floatValues = getSettingsForAttackRangeSetting();
    ModuleManager.ensureInitialized();
    floatValues = new float[] {floatValues[0], floatValues[1], floatValues[0] + floatValues[1]};
    LivingEntity get2 = get;
    boolean flag = CombatUtils.matchesDistance(get2, false, true, 0L, floatValues);
    LivingEntity livingEntity = get;
    if (this.isEnabledForExtraSettingsSetting()) {
      LivingEntity livingEntity2 = get;
      AimSmoothing.computeAmount(livingEntity2);
    } else {
      String settings = rotationModeSetting.getSettings();
      switch (settings) {
        case "Neural":
          AimSmoothing.getAmount(get, flag);
          break;
        case "HvH":
          AimSmoothing.computeAmountWithLivingEntityEnabled(get, flag);
          break;
        case "Adaptive":
        case "Adapted":
          if (PlayerUtils.canNetworkHandler("spookytime")) {
            AimSmoothing.computeAmount(get, flag);
          } else if (PlayerUtils.canNetworkHandler("holy")) {
            AimSmoothing.computeAmountForPlayer(get, flag);
          } else if (PlayerUtils.canNetworkHandler("ares")) {
            LivingEntity livingEntity3 = get;
            AimSmoothing.getEyePos(livingEntity3);
          } else {
            LivingEntity livingEntity4 = get;
            AimSmoothing.computeCount(livingEntity4);
          }
      }
    }
  }

  private void getEyePos() {
    LivingEntity get2 = null;
    double MAX_VALUE = Double.MAX_VALUE;
    Vec3d eyePos = instance.player.getEyePos();
    ModuleManager.ensureInitialized();
    Vec3d vec3d = instance.player.getRotationVec(1.0F).normalize();
    for (Entity entity : instance.world.getEntities()) {
      if (entity instanceof LivingEntity get3) {
        if (this.isEnabled(get3)) {
          Vec3d vec3d2 =
              new Vec3d(get3.getX(), get3.getY(), get3.getZ())
                  .add(0.0, get3.getHeight() * 0.5, 0.0);
          Vec3d vec = vec3d2.subtract(eyePos).normalize();
          double doubleValue = Math.acos(MathHelper.clamp(vec3d.dotProduct(vec), -1.0, 1.0));
          if (doubleValue < MAX_VALUE) {
            MAX_VALUE = doubleValue;
            get2 = get3;
          }
        }
      }
    }
    get = get2;
  }

  private float getSettingsForPreAimRangeSetting() {
    return attackRangeSetting.getSettings() + preAimRangeSetting.getSettings();
  }

  private boolean isEnabled(LivingEntity get2) {
    ModuleManager.ensureInitialized();
    if (get2 instanceof ClientPlayerEntity) {
      return false;
    } else {
      float floatValue = instance.player.distanceTo(get2);
      if (floatValue > this.getSettingsForPreAimRangeSetting()) {
        return false;
      } else if (!preAttackChecksSetting.isEnabled("Through Blocks")
          && !instance.player.canSee(get2)) {
        return false;
      } else if (get2 instanceof PlayerEntity playerEntity
          && ClientBootstrap.INSTANCE.friendManager.isFriend(playerEntity.getName().getString())) {
        return false;
      } else if (get2 instanceof PlayerEntity && !targetsSetting.isEnabled("Players")) {
        return false;
      } else if (get2 instanceof PlayerEntity
          && get2.getArmor() == 0
          && !targetsSetting.isEnabled("Unarmored")) {
        return false;
      } else if (get2 instanceof PlayerEntity && ((PlayerEntity) get2).isCreative()) {
        return false;
      } else {
        return (get2 instanceof Monster
                    || get2 instanceof SlimeEntity
                    || get2 instanceof VillagerEntity
                    || get2 instanceof AnimalEntity)
                && !targetsSetting.isEnabled("Mobs")
            ? false
            : !get2.isInvulnerable() && get2.isAlive() && !(get2 instanceof ArmorStandEntity);
      }
    }
  }

  @Override
  public void toggle() {
    super.toggle();
    this.getINSTANCE();
  }

  private void getINSTANCE() {
    ModuleManager.ensureInitialized();
    get = null;
    BotDetector.getINSTANCE().isAliveForPlayer("Aura");
    if (instance.player != null) {
      primaryEnabled = false;
      updatedAtMillisTimestamp = 0L;
    }
  }

  private boolean isEnabled() {
    ModuleManager.ensureInitialized();
    return instance.player.isUsingItem()
            && preAttackChecksSetting.isEnabled("No Attack While Eating")
            && !(instance.player.getActiveItem().getItem() instanceof ShieldItem)
        || instance.currentScreen != null
            && preAttackChecksSetting.isEnabled("No Attack In Inventory")
        || !instance.player.getMainHandStack().isIn(ItemTags.SWORDS)
            && !instance.player.getMainHandStack().isIn(ItemTags.AXES)
            && instance.player.getMainHandStack().getItem() != Items.MACE
            && preAttackChecksSetting.isEnabled("Weapon Only");
  }

  private boolean isEnabledForMovementModeSetting() {
    ModuleManager.ensureInitialized();
    if (get != null && instance.player != null && instance.world != null) {
      LivingEntity get2 = get;
      if (this.isEnabled(get2) && instance.currentScreen == null) {
        if (this.isEnabled()) {
          LivingEntity livingEntity = get;
          if (!this.isEnabledForExtraSettingsSetting()) {
            return false;
          }
        }
        if (!movementModeSetting.equalsIgnoreCase("Free") || MovementUtils.isPressed()) {
          return true;
        }
      }
    }
    return false;
  }

  private boolean isEnabledForExtraSettingsSetting() {
    ModuleManager.ensureInitialized();
    return extraSettingsSetting.isEnabled("Mace Helper") && instance.player != null
        ? instance.player.fallDistance > 2.0 && instance.player.getVelocity().y < -0.1
        : false;
  }

  private int getInventory() {
    ModuleManager.ensureInitialized();
    if (instance.player == null) {
      return -1;
    }
    for (int index = 0; index < 9; index++) {
      if (instance.player.getInventory().getStack(index).getItem() == Items.MACE) {
        return index;
      }
    }
    return -1;
  }

  private boolean isEnabledAndEnabledForExtraSettingsSetting() {
    ModuleManager.ensureInitialized();
    if (get != null
        && instance.player != null
        && instance.world != null
        && instance.currentScreen == null) {
      if (!this.isEnabled()) {
        return true;
      }
      LivingEntity livingEntity = get;
      if (this.isEnabledForExtraSettingsSetting()) {
        return true;
      }
    }
    return false;
  }

  private void resetPhase() {
    SmoothRotation.resetPhaseForSmoothRotation();
  }

  @Override
  public void onDisable() {
    super.onDisable();
  }
}
