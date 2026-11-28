package water.client.internal.alternate;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import water.client.internal.AlternateBooleanSetting;
import water.client.internal.AlternateHudRenderEvent;
import water.client.internal.AlternateModule;
import water.client.internal.AlternateModuleCategory;
import water.client.internal.AlternateNumberSetting;
import water.client.internal.AlternateSubscribe;
import water.client.internal.AlternateToggleGroupSetting;
import water.client.internal.ClientBootstrap;
import water.client.internal.CombatCooldown;
import water.client.internal.CombatUtils;
import water.client.internal.ModuleInfo;
import water.client.internal.PlayerTickHeadEvent;
import water.client.module.ModuleManager;

@ModuleInfo(
    name = "Legit Aura",
    description = "Legit aim assist aura with frame based rotation",
    category = AlternateModuleCategory.Combat,
    bind = -1)
@Environment(EnvType.CLIENT)
public class LegitAuraModule extends AlternateModule {
  private static final Random RANDOM = new Random();
  public static LivingEntity get;
  public static AlternateNumberSetting shakeSetting =
      new AlternateNumberSetting("Shake", 1.0F, 0.0F, 10.0F, 0.1F, false);
  public static AlternateNumberSetting yawAssistSetting =
      new AlternateNumberSetting("Yaw Assist", 60.0F, 5.0F, 360.0F, 5.0F, false);
  public static AlternateNumberSetting pitchAssistSetting =
      new AlternateNumberSetting("Pitch Assist", 40.0F, 5.0F, 360.0F, 5.0F, false);
  public static AlternateNumberSetting heightSetting =
      new AlternateNumberSetting("Height", 0.6F, 0.1F, 1.0F, 0.01F, false);
  public static AlternateNumberSetting attackDistanceSetting =
      new AlternateNumberSetting("Attack Distance", 3.0F, 3.0F, 6.0F, 0.1F, false);
  public static AlternateNumberSetting rotationDistanceSetting =
      new AlternateNumberSetting("Rotation Distance", 3.0F, 3.0F, 12.0F, 0.1F, false);
  public static AlternateNumberSetting aimStrengthSetting =
      new AlternateNumberSetting("Aim Strength", 0.4F, 0.0F, 1.0F, 0.05F, false);
  public static AlternateNumberSetting smoothnessSetting =
      new AlternateNumberSetting("Smoothness", 8.0F, 1.0F, 30.0F, 0.5F, false);
  public static AlternateToggleGroupSetting targetSetting =
      new AlternateToggleGroupSetting(
          "Target",
          new AlternateBooleanSetting("Players", true),
          new AlternateBooleanSetting("Nakeds", false),
          new AlternateBooleanSetting("Mobs", true),
          new AlternateBooleanSetting("Animals", false));
  public static AlternateToggleGroupSetting attackSetting =
      new AlternateToggleGroupSetting(
          "Attack",
          new AlternateBooleanSetting("Through Walls", false),
          new AlternateBooleanSetting("Through Players", false),
          new AlternateBooleanSetting("While Eating", false),
          new AlternateBooleanSetting("Only Weapon", false),
          new AlternateBooleanSetting("Only Crits", true),
          new AlternateBooleanSetting("Reset Sprint", true),
          new AlternateBooleanSetting("Auto Shield Breaker", false),
          new AlternateBooleanSetting("Drop Shield On Hit", false));
  public static AlternateBooleanSetting noAttackInGuiSetting =
      new AlternateBooleanSetting("No Attack In GUI", true);
  public static AlternateBooleanSetting focusOneSetting =
      new AlternateBooleanSetting("Focus One", true);
  public static AlternateBooleanSetting sortTargetsSetting =
      new AlternateBooleanSetting("Sort Targets", true);
  public static AlternateToggleGroupSetting sortBySetting =
      new AlternateToggleGroupSetting(
          "Sort By",
          new AlternateBooleanSetting("Health", true),
          new AlternateBooleanSetting("Armor", true),
          new AlternateBooleanSetting("Distance", true),
          new AlternateBooleanSetting("Potions", false));
  private Vec3d eyePos;
  private long updatedAtMillis;
  private float end;
  private float endAmount;
  private float start;
  private float startAmount;
  private float amount;
  private float primaryAmount;
  private long updatedAtNanos;

  public LegitAuraModule() {
    ModuleManager.ensureInitialized();
    super();
    this.addAll(
        shakeSetting,
        yawAssistSetting,
        pitchAssistSetting,
        heightSetting,
        aimStrengthSetting,
        smoothnessSetting,
        attackDistanceSetting,
        rotationDistanceSetting,
        targetSetting,
        attackSetting,
        noAttackInGuiSetting,
        focusOneSetting,
        sortTargetsSetting,
        sortBySetting);
  }

  @AlternateSubscribe
  public void onRender(AlternateHudRenderEvent alternateHudRenderEvent) {
    ModuleManager.ensureInitialized();
    if (instance.player == null || instance.world == null) {
      this.resetGet();
    } else if (!instance.player.isAlive()) {
      this.onEnable(false);
    } else {
      this.updateTarget();
      this.getSettingsForPlayer();
    }
  }

  @AlternateSubscribe
  public void onUpdate(PlayerTickHeadEvent playerTickHeadEvent) {
    ModuleManager.ensureInitialized();
    if (instance.player == null || instance.world == null) {
      this.resetGet();
    } else if (!instance.player.isAlive()) {
      this.onEnable(false);
    } else {
      this.updateTarget();
      if (attackSetting.isEnabled("Reset Sprint")
          && CombatUtils.matchesDistanceForPlayer(get, getSettingsForAttackDistanceSetting())) {
        instance.player.setSprinting(false);
        instance.options.sprintKey.setPressed(false);
      }
      if (this.isEnabled()) {
        this.attackEntity();
      }
    }
  }

  public static float[] getSettingsForAttackDistanceSetting() {
    return new float[] {
      attackDistanceSetting.getSettings(),
      rotationDistanceSetting.getSettings() - attackDistanceSetting.getSettings()
    };
  }

  public static LivingEntity getLivingEntity() {
    ModuleManager.ensureInitialized();
    return AuraModule.get != null ? AuraModule.get : get;
  }

  @Override
  public void onEnable() {
    this.resetGet();
    super.onEnable();
  }

  @Override
  public void onDisable() {
    this.resetGet();
    super.onDisable();
  }

  private void resetGet() {
    get = null;
    Object value2 = null;
    this.eyePos = (Vec3d) value2;
    this.updatedAtMillis = 0L;
    this.updatedAtNanos = 0L;
    this.end = 0.0F;
    this.endAmount = 0.0F;
    this.start = 0.0F;
    this.startAmount = 0.0F;
    this.amount = 0.0F;
    this.primaryAmount = 0.0F;
  }

  private void updateTarget() {
    ModuleManager.ensureInitialized();
    if (noAttackInGuiSetting.isEnabled()) {
      if (this.matchesState()) {
        get = null;
        return;
      }
    }
    if (focusOneSetting.isEnabled()) {
      LivingEntity get2 = get;
      if (this.isTarget(get2)) {
        return;
      }
    }
    List<LivingEntity> settingsForRotationDistanceSetting =
        this.getSettingsForRotationDistanceSetting();
    if (settingsForRotationDistanceSetting.isEmpty()) {
      get = null;
    } else {
      if (sortTargetsSetting.isEnabled()) {
        settingsForRotationDistanceSetting.sort(Comparator.comparingDouble(this::isEnabled));
      } else {
        settingsForRotationDistanceSetting.sort(
            Comparator.comparingDouble(livingEntity -> livingEntity.distanceTo(instance.player)));
      }
      get = settingsForRotationDistanceSetting.get(0);
    }
  }

  private List getSettingsForRotationDistanceSetting() {
    ArrayList arrayList = new ArrayList();
    double value2 = rotationDistanceSetting.getSettings() + 0.1F;
    ModuleManager.ensureInitialized();
    Box box = instance.player.getBoundingBox().expand(value2);
    for (LivingEntity livingEntity :
        instance.world.getEntitiesByClass(LivingEntity.class, box, this::isTarget)) {
      arrayList.add(livingEntity);
    }
    return arrayList;
  }

  private boolean isTarget(LivingEntity get2) {
    ModuleManager.ensureInitialized();
    if (get2 != null
        && get2 != instance.player
        && get2.isAlive()
        && get2.age >= 3
        && !get2.isInvulnerable()) {
      if (get2.distanceTo(instance.player) > rotationDistanceSetting.getSettings()) {
        return false;
      }
      if (!attackSetting.isEnabled("Through Walls")) {
        if (!this.canEyePos(get2)) {
          return false;
        }
      }
      if (get2 instanceof TameableEntity tameableEntity
          && tameableEntity.isTamed()
          && tameableEntity.getOwner() == instance.player) {
        return false;
      } else if (get2 instanceof PlayerEntity playerEntity) {
        if (targetSetting.isEnabled("Players")
            && !ClientBootstrap.INSTANCE.friendManager.isFriend(
                playerEntity.getName().getString())) {
          if (!targetSetting.isEnabled("Nakeds")) {
            if (this.isArmorSlot(playerEntity)) {
              return false;
            }
          }
          return !playerEntity.isCreative();
        } else {
          return false;
        }
      } else if (get2 instanceof AnimalEntity) {
        return targetSetting.isEnabled("Animals");
      } else {
        return get2 instanceof MobEntity ? targetSetting.isEnabled("Mobs") : false;
      }
    } else {
      return false;
    }
  }

  private double isEnabled(LivingEntity livingEntity) {
    ModuleManager.ensureInitialized();
    double doubleValue = 1.0;
    if (sortBySetting.isEnabled("Health")) {
      doubleValue = 1.0 + (livingEntity.getHealth() + livingEntity.getAbsorptionAmount());
    }
    if (sortBySetting.isEnabled("Armor") && livingEntity instanceof PlayerEntity playerEntity) {
      doubleValue += playerEntity.getArmor();
    }
    if (sortBySetting.isEnabled("Distance")) {
      doubleValue +=
          livingEntity.distanceTo(instance.player)
              / Math.max(rotationDistanceSetting.getSettings(), 1.0);
    }
    if (sortBySetting.isEnabled("Potions")) {
      doubleValue += livingEntity.getStatusEffects().size() * 0.1;
    }
    return doubleValue;
  }

  private boolean isArmorSlot(PlayerEntity playerEntity) {
    EquipmentSlot[] equipmentSlotArray = EquipmentSlot.values();
    ModuleManager.ensureInitialized();
    for (EquipmentSlot slot : equipmentSlotArray) {
      if (slot.isArmorSlot()) {
        ItemStack equippedStack = playerEntity.getEquippedStack(slot);
        if (!equippedStack.isEmpty() && equippedStack.getItem() != Items.ELYTRA) {
          return false;
        }
      }
    }
    return true;
  }

  private boolean canEyePos(LivingEntity livingEntity) {
    return instance
            .world
            .raycast(
                new RaycastContext(
                    instance.player.getEyePos(),
                    livingEntity.getEyePos(),
                    ShapeType.COLLIDER,
                    FluidHandling.NONE,
                    instance.player))
            .getType()
        == Type.MISS;
  }

  private void getSettingsForPlayer() {
    ModuleManager.ensureInitialized();
    long updatedAtNanos2 = System.nanoTime();
    float floatValue;
    if (this.updatedAtNanos == 0L) {
      floatValue = 0.016666668F;
    } else {
      floatValue = (float) ((updatedAtNanos2 - this.updatedAtNanos) / 1.0E9);
      floatValue = Math.min(floatValue, 0.05F);
    }
    this.updatedAtNanos = updatedAtNanos2;
    float yaw = instance.player.getYaw();
    float pitch = instance.player.getPitch();
    if (get == null) {
      float amount2 = this.amount;
      this.amount = computeAmount(amount2, 0.0F, 8.0F, floatValue);
      float primaryAmount2 = this.primaryAmount;
      this.primaryAmount = computeAmount(primaryAmount2, 0.0F, 8.0F, floatValue);
      float yaw2 = yaw + this.amount * floatValue;
      float value2 = pitch + this.primaryAmount * floatValue;
      float floatValue4 = MathHelper.clamp(value2, -90.0F, 90.0F);
      this.setYaw(yaw, pitch, yaw2, floatValue4);
    } else {
      this.lerp();
      this.eyePos = get.getEyePos();
      if (get.isGliding()) {
        Vec3d eyePos3 = this.eyePos;
        LivingEntity livingEntity = get;
        Vec3d velocity = get.getVelocity();
        this.eyePos = eyePos3.add(multiply(livingEntity, velocity));
      }
      Vec3d eyePos5 = instance.player.getEyePos();
      double doubleValue = Math.sqrt(instance.player.squaredDistanceTo(this.eyePos));
      Vec3d vec3d = this.eyePos.subtract(eyePos5);
      double start2 = this.start;
      double y =
          MathHelper.clamp(
                  eyePos5.y - this.eyePos.y,
                  0.0,
                  get.getHeight() * (doubleValue / attackDistanceSetting.getSettings()))
              - 1.5F * heightSetting.getSettings();
      Vec3d vec3d2 = vec3d.add(start2, y, this.startAmount);
      float floatValue5 =
          (float) MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(vec3d2.z, vec3d2.x)) - 90.0);
      float value3 =
          (float)
              (-Math.toDegrees(
                  Math.atan2(vec3d2.y, Math.sqrt(vec3d2.x * vec3d2.x + vec3d2.z * vec3d2.z))));
      Box boundingBox = get.getBoundingBox();
      double doubleValue2 = Math.sqrt(vec3d2.x * vec3d2.x + vec3d2.z * vec3d2.z);
      float min =
          (float)
              (-Math.toDegrees(
                  Math.atan2(boundingBox.getMax(Axis.Y) - eyePos5.y - 0.2, doubleValue2)));
      float max =
          (float)
              (-Math.toDegrees(
                  Math.atan2(boundingBox.getMin(Axis.Y) - eyePos5.y - 0.2, doubleValue2)));
      value3 = MathHelper.clamp(value3, min, max);
      float floatValue6 = MathHelper.wrapDegrees(floatValue5 - yaw);
      float floatValue7 = MathHelper.wrapDegrees(value3 - pitch);
      float settings = smoothnessSetting.getSettings();
      float floatValue8 =
          MathHelper.clamp(
              floatValue6 * settings,
              -yawAssistSetting.getSettings(),
              yawAssistSetting.getSettings());
      float floatValue9 =
          MathHelper.clamp(
              floatValue7 * settings,
              -pitchAssistSetting.getSettings(),
              pitchAssistSetting.getSettings());
      float amount4 = this.amount;
      this.amount = computeAmount(amount4, floatValue8, settings, floatValue);
      float primaryAmount4 = this.primaryAmount;
      this.primaryAmount = computeAmount(primaryAmount4, floatValue9, settings, floatValue);
      float settings2 = aimStrengthSetting.getSettings();
      float floatValue12 = yaw + this.amount * floatValue * settings2;
      float value4 = pitch + this.primaryAmount * floatValue * settings2;
      float floatValue13 =
          instance.player.age + instance.getRenderTickCounter().getTickProgress(true);
      floatValue12 +=
          (float) Math.sin(floatValue13 * 0.5F) * shakeSetting.getSettings() * 0.15F * settings2;
      value4 +=
          (float) Math.sin(floatValue13 * 0.4F) * shakeSetting.getSettings() * 0.08F * settings2;
      float floatValue14 = MathHelper.clamp(value4, -90.0F, 90.0F);
      this.setYaw(yaw, pitch, floatValue12, floatValue14);
    }
  }

  private void setYaw(float floatValue, float floatValue2, float yaw, float value2) {
    ModuleManager.ensureInitialized();
    float mouseSensitivity = CombatCooldown.getMouseSensitivity();
    if (mouseSensitivity > 0.0F) {
      yaw -= (yaw - floatValue) % mouseSensitivity;
      value2 -= (value2 - floatValue2) % mouseSensitivity;
    }
    instance.player.setYaw(yaw);
    instance.player.setPitch(MathHelper.clamp(value2, -90.0F, 90.0F));
  }

  private static float computeAmount(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    return floatValue2 + (floatValue - floatValue2) * (float) Math.exp(-floatValue3 * floatValue4);
  }

  private void lerp() {
    ModuleManager.ensureInitialized();
    long longValue = ThreadLocalRandom.current().nextLong(60L, 180L);
    long updatedAtMillis2 = System.currentTimeMillis();
    if ((float) (updatedAtMillis2 - this.updatedAtMillis)
        >= (float) longValue + RANDOM.nextFloat() * 2.0F - 1.0F) {
      this.end = getAmount();
      this.endAmount = getAmount();
      this.updatedAtMillis = updatedAtMillis2;
    }
    this.start = MathHelper.lerp(0.33F, this.start, this.end);
    this.startAmount = MathHelper.lerp(0.33F, this.startAmount, this.endAmount);
  }

  private boolean isEnabled() {
    ModuleManager.ensureInitialized();
    if (get != null) {
      LivingEntity get2 = get;
      if (this.isTarget(get2)) {
        if (noAttackInGuiSetting.isEnabled()) {
          if (this.matchesState()) {
            return false;
          }
        }
        if (instance.player.distanceTo(get) > attackDistanceSetting.getSettings()) {
          return false;
        }
        if (attackSetting.isEnabled("Only Weapon")) {
          if (!this.isIn()) {
            return false;
          }
        }
        if (attackSetting.isEnabled("Only Crits")) {
          if (!this.hasStatusEffect()) {
            return false;
          }
        }
        return attackSetting.isEnabled("While Eating")
            || !instance.player.isUsingItem()
            || instance.player.getActiveItem().getItem() == Items.SHIELD;
      }
    }
    return false;
  }

  private void attackEntity() {
    float[] floatValues = getSettingsForAttackDistanceSetting();
    ModuleManager.ensureInitialized();
    floatValues =
        new float[] {
          floatValues[0], Math.max(floatValues[1], 0.0F), rotationDistanceSetting.getSettings()
        };
    LivingEntity get2 = get;
    boolean flag = !attackSetting.isEnabled("Through Players");
    boolean flag2 = CombatUtils.matchesDistance(get2, flag, true, 0L, floatValues);
    if (flag2) {
      Runnable[] runnableArray =
          CombatUtils.hitShieldBreakTaskForUse(get, attackSetting.isEnabled("Auto Shield Breaker"));
      Runnable[] runnableArray2 = CombatUtils.resetShieldSilentTaskForUse();
      Runnable[] runnableArray3 = CombatUtils.skipSilentSprintingTaskForUse(true);
      Runnable runnable =
          () -> {
            runnableArray3[0].run();
            runnableArray2[0].run();
            runnableArray[0].run();
          };
      Runnable runnable2 =
          () -> {
            runnableArray[1].run();
            runnableArray2[1].run();
            runnableArray3[1].run();
          };
      if (attackSetting.isEnabled("Drop Shield On Hit")
          && instance.player.getActiveItem().getItem() == Items.SHIELD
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

  private boolean hasStatusEffect() {
    return CombatUtils.hasStatusEffect(true);
  }

  private boolean isIn() {
    ModuleManager.ensureInitialized();
    ItemStack mainHandStack = instance.player.getMainHandStack();
    return mainHandStack.isIn(ItemTags.SWORDS)
        || mainHandStack.isIn(ItemTags.AXES)
        || mainHandStack.getItem() == Items.MACE;
  }

  private boolean matchesState() {
    return instance.currentScreen != null;
  }

  private static Vec3d multiply(LivingEntity get2, Vec3d vec3d) {
    Vec3d rotationVector = get2.getRotationVector();
    float value2 = get2.getPitch() * 0.017453292F;
    double doubleValue =
        Math.sqrt(rotationVector.x * rotationVector.x + rotationVector.z * rotationVector.z);
    double doubleValue2 = vec3d.horizontalLength();
    double doubleValue3 = MathHelper.square(Math.cos(value2));
    ModuleManager.ensureInitialized();
    vec3d = vec3d.add(0.0, 0.08 * (-1.0 + doubleValue3 * 0.75), 0.0);
    if (vec3d.y < 0.0 && doubleValue > 0.0) {
      double y = vec3d.y * -0.1 * doubleValue3;
      vec3d = vec3d.add(rotationVector.x * y / doubleValue, y, rotationVector.z * y / doubleValue);
    }
    if (value2 < 0.0F && doubleValue > 0.0) {
      double doubleValue4 = doubleValue2 * -MathHelper.sin(value2) * 0.04;
      vec3d =
          vec3d.add(
              -rotationVector.x * doubleValue4 / doubleValue,
              doubleValue4 * 3.2,
              -rotationVector.z * doubleValue4 / doubleValue);
    }
    if (doubleValue > 0.0) {
      vec3d =
          vec3d.add(
              (rotationVector.x / doubleValue * doubleValue2 - vec3d.x) * 0.1,
              0.0,
              (rotationVector.z / doubleValue * doubleValue2 - vec3d.z) * 0.1);
    }
    return vec3d.multiply(0.99F, 0.98F, 0.99F);
  }

  private static float getAmount() {
    return (RANDOM.nextFloat() * 2.0F - 1.0F) * 0.0F;
  }
}
