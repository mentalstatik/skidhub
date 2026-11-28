package water.client.internal;

import java.util.stream.Stream;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public final class CombatAutoCrystal extends CombatModule {
  private final CombatKeySettingValue keyThatDoesTheCrystallingSetting;
  private final CombatBooleanSettingValue combatBooleanSettingValue;
  private final CombatNumberSettingValue combatNumberSettingValue;
  private final CombatNumberSettingValue primaryCombatNumberSettingValue;
  private int count;
  private int primaryCount;
  public boolean enabled;

  public CombatAutoCrystal() {
    String string = CombatText.computeString("Auto Crystal");
    CombatText.computeString("Automatically crystals fast for you");
    CombatModuleCategory COMBAT = CombatModuleCategory.COMBAT;
    super(string, COMBAT);
    String string2 = CombatText.computeString("Activate Key");
    this.keyThatDoesTheCrystallingSetting =
        new CombatKeySettingValue(string2, 1)
            .setDescription(CombatText.computeString("Key that does the crystalling"));
    this.combatBooleanSettingValue =
        new CombatBooleanSettingValue(CombatText.computeString("Stop On Kill"), false);
    this.combatNumberSettingValue =
        new CombatNumberSettingValue(CombatText.computeString("Place Delay"), 0.0, 20.0, 0.0, 1.0);
    this.primaryCombatNumberSettingValue =
        new CombatNumberSettingValue(CombatText.computeString("Break Delay"), 0.0, 20.0, 0.0, 1.0);
    CombatSettingValue[] combatSettingValueArray = new CombatSettingValue[4];
    combatSettingValueArray[0] = this.combatBooleanSettingValue;
    combatSettingValueArray[1] = this.keyThatDoesTheCrystallingSetting;
    combatSettingValueArray[2] = this.combatNumberSettingValue;
    combatSettingValueArray[3] = this.primaryCombatNumberSettingValue;
    this.addAll(combatSettingValueArray);
  }

  @Override
  public void onEnable() {
    this.resetCount();
    this.enabled = false;
    super.onEnable();
  }

  private void resetCount() {
    this.count = 0;
    this.primaryCount = 0;
  }

  @CombatSubscribe
  public void onTick(CombatTickEvent combatTickEvent) {
    if (this.instance.player != null
        && this.instance.world != null
        && this.instance.interactionManager != null) {
      if (this.combatBooleanSettingValue.isEnabled()) {
        Stream stream = this.instance.world.getPlayers().parallelStream();
        stream = stream.filter(value -> value != this.instance.player);
        if (stream
            .filter(
                value2 ->
                    ((net.minecraft.client.network.AbstractClientPlayerEntity) value2)
                            .squaredDistanceTo(this.instance.player)
                        <= 36.0)
            .anyMatch(
                value3 ->
                    ((net.minecraft.client.network.AbstractClientPlayerEntity) value3).isDead())) {
          return;
        }
      }
      if (this.instance.currentScreen == null) {
        this.resetCountForCombatAutoCrystal();
        if (!this.instance.player.isUsingItem()
            && this.canResetCount()
            && this.instance.player.getMainHandStack().getItem() == Items.END_CRYSTAL) {
          this.getType();
        }
      }
    }
  }

  private void resetCountForCombatAutoCrystal() {
    if (this.count > 0) {
      this.count = (this.count - 1);
    }
    if (this.primaryCount > 0) {
      this.primaryCount = (this.primaryCount - 1);
    }
  }

  private boolean canResetCount() {
    int primaryCount2 = this.keyThatDoesTheCrystallingSetting.getPrimaryCount();
    if (primaryCount2 != -1 && !CombatKeyNames.canWindow(primaryCount2)) {
      this.resetCount();
      return this.enabled = false;
    } else {
      return this.enabled = true;
    }
  }

  private void getType() {
    HitResult crosshairTarget = this.instance.crosshairTarget;
    if (this.instance.crosshairTarget instanceof BlockHitResult) {
      BlockHitResult hitResult = (BlockHitResult) crosshairTarget;
      this.getType(hitResult);
    } else if (this.instance.crosshairTarget instanceof EntityHitResult entityHitResult) {
      this.getEntity(entityHitResult);
    }
  }

  private void getType(BlockHitResult hitResult) {
    if (hitResult.getType() == Type.BLOCK) {
      if (this.count <= 0) {
        BlockPos blockPos = hitResult.getBlockPos();
        if (CombatBlockUtils.canBlockState(blockPos, Blocks.OBSIDIAN)
            || CombatBlockUtils.canBlockState(blockPos, Blocks.BEDROCK)) {
          if (this.isAir(blockPos)) {
            CombatBlockUtils.isAccepted(hitResult);
            this.count = this.combatNumberSettingValue.getCount();
          }
        }
      }
    }
  }

  private void getEntity(EntityHitResult entityHitResult) {
    if (this.primaryCount <= 0) {
      Entity entity = entityHitResult.getEntity();
      if (entity instanceof EndCrystalEntity || entity instanceof SlimeEntity) {
        this.instance.interactionManager.attackEntity(this.instance.player, entity);
        this.instance.player.swingHand(Hand.MAIN_HAND);
        this.primaryCount = this.primaryCombatNumberSettingValue.getCount();
      }
    }
  }

  @CombatSubscribe
  public void onPreItemUse(CombatItemUseEvent combatItemUseEvent) {
    if (this.instance.player.getMainHandStack().getItem() == Items.END_CRYSTAL
        && this.instance.crosshairTarget instanceof BlockHitResult blockHitResult
        && this.instance.crosshairTarget.getType() == Type.BLOCK) {
      BlockPos blockPos = blockHitResult.getBlockPos();
      if (CombatBlockUtils.canBlockState(blockPos, Blocks.OBSIDIAN)
          || CombatBlockUtils.canBlockState(blockPos, Blocks.BEDROCK)) {
        combatItemUseEvent.resetCancelled();
      }
    }
  }

  private boolean isAir(BlockPos blockPos) {
    BlockPos pos = blockPos.up();
    if (!this.instance.world.isAir(pos)) {
      return false;
    }
    int x = pos.getX();
    int y = pos.getY();
    int z = pos.getZ();
    return this.instance
        .world
        .getOtherEntities(null, new Box(x, y, z, x + 1.0, y + 2.0, z + 1.0))
        .isEmpty();
  }
}
