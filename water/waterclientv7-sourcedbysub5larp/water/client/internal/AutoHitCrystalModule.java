package water.client.internal;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import water.client.module.FeatureCategory;

public final class AutoHitCrystalModule extends KeyActivatedModule {
  private final SettingValue<Integer> delayTicksSetting =
      new SettingValue<>("Delay (ticks)", 1, 0, 10);
  private int count;

  public AutoHitCrystalModule() {
    super("AutoHitCrystal", FeatureCategory.COMBAT);
    this.count = 0;
    this.addSetting(this.delayTicksSetting);
  }

  @Override
  public void onEnable() {
    this.count = 0;
  }

  @Override
  public void onActivationKeyPressed() {}

  private boolean canWindow() {
    int count2 = this.getCount();
    if (count2 == 0) {
      return true;
    }
    if (instance.getWindow() == null) {
      return false;
    }
    try {
      return this.canCount(instance.getWindow().getHandle());
    } catch (Exception failure) {
      return false;
    }
  }

  @Override
  public void onTick() {
    if (this.count > 0) {
      this.count--;
    } else if (instance.player != null
        && instance.world != null
        && instance.interactionManager != null) {
      if (instance.currentScreen == null) {
        if (this.canWindow()) {
          if (instance.crosshairTarget != null
              && instance.crosshairTarget.getType() == Type.BLOCK) {
            BlockHitResult blockHitResult = (BlockHitResult) instance.crosshairTarget;
            BlockPos blockPos = blockHitResult.getBlockPos();
            BlockPos blockPos2 = blockPos.up();
            BlockPos blockPos3 = blockPos2.up();
            EndCrystalEntity x = this.getX(blockPos3);
            if (x != null) {
              instance.interactionManager.attackEntity(instance.player, x);
              instance.player.swingHand(Hand.MAIN_HAND);
              this.count = this.delayTicksSetting.getValue();
            } else {
              if (!this.isOf(blockPos2)) {
                Item OBSIDIAN = Items.OBSIDIAN;
                int inventory = this.getInventory(OBSIDIAN);
                if (inventory >= 0) {
                  if (instance.player.getInventory().getSelectedSlot() != inventory) {
                    instance.player.getInventory().setSelectedSlot(inventory);
                  }
                  BlockHitResult hitResult =
                      new BlockHitResult(
                          Vec3d.ofCenter(blockPos).add(0.0, 0.5, 0.0),
                          Direction.UP,
                          blockPos,
                          false);
                  instance.interactionManager.interactBlock(
                      instance.player, Hand.MAIN_HAND, hitResult);
                  instance.player.swingHand(Hand.MAIN_HAND);
                  this.count = this.delayTicksSetting.getValue();
                }
              } else {
                if (this.canX(blockPos3)) {
                  Item END_CRYSTAL = Items.END_CRYSTAL;
                  int inventory2 = this.getInventory(END_CRYSTAL);
                  if (inventory2 >= 0) {
                    if (instance.player.getInventory().getSelectedSlot() != inventory2) {
                      instance.player.getInventory().setSelectedSlot(inventory2);
                    }
                    BlockHitResult hitResult2 =
                        new BlockHitResult(
                            Vec3d.ofCenter(blockPos2).add(0.0, 0.5, 0.0),
                            Direction.UP,
                            blockPos2,
                            false);
                    instance.interactionManager.interactBlock(
                        instance.player, Hand.MAIN_HAND, hitResult2);
                    instance.player.swingHand(Hand.MAIN_HAND);
                    this.count = this.delayTicksSetting.getValue();
                  }
                }
              }
            }
          }
        }
      }
    }
  }

  private boolean isOf(BlockPos blockPos) {
    BlockState blockState = instance.world.getBlockState(blockPos);
    return blockState.isOf(Blocks.OBSIDIAN) || blockState.isOf(Blocks.BEDROCK);
  }

  private boolean canX(BlockPos pos) {
    if (!instance.world.isAir(pos)) {
      return false;
    }
    Box box =
        new Box(
            pos.getX(),
            pos.getY(),
            pos.getZ(),
            pos.getX() + 1.0,
            pos.getY() + 2.0,
            pos.getZ() + 1.0);
    return instance.world.getOtherEntities(null, box).isEmpty();
  }

  private EndCrystalEntity getX(BlockPos blockPos) {
    Box box =
        new Box(
            blockPos.getX(),
            blockPos.getY(),
            blockPos.getZ(),
            blockPos.getX() + 1.0,
            blockPos.getY() + 2.0,
            blockPos.getZ() + 1.0);
    for (Entity entity : instance.world.getOtherEntities(null, box)) {
      if (entity instanceof EndCrystalEntity endCrystalEntity && endCrystalEntity.isAlive()) {
        return endCrystalEntity;
      }
    }
    return null;
  }

  private int getInventory(Item item) {
    for (int index = 0; index < 9; index++) {
      if (instance.player.getInventory().getStack(index).isOf(item)) {
        return index;
      }
    }
    return -1;
  }
}
