package water.client.internal;

import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import water.client.module.FeatureCategory;

public final class SingleAnchorModule extends KeyActivatedModule {
  private final SettingValue<Boolean> instantSetting = new SettingValue<>("Instant", true);
  private final SettingValue<Integer> switchDelaySetting =
      new SettingValue<>("Switch Delay", 0, 0, 20);
  private final SettingValue<Integer> glowstoneDelaySetting =
      new SettingValue<>("Glowstone Delay", 0, 0, 20);
  private final SettingValue<Integer> explodeDelaySetting =
      new SettingValue<>("Explode Delay", 0, 0, 20);
  private final SettingValue<Integer> totemSlotSetting = new SettingValue<>("Totem Slot", 1, 1, 9);
  private final SettingValue<Boolean> autoSwitchBackSetting =
      new SettingValue<>("Auto Switch Back", true);
  private final SettingValue<Integer> switchBackDelaySetting =
      new SettingValue<>("Switch Back Delay", 2, 0, 20);
  private boolean enabled;
  private int count;
  private int primaryCount;
  private int secondaryCount;
  private BlockPos blockPos;
  private int selectedSlot;

  public SingleAnchorModule() {
    super("Single Anchor", FeatureCategory.COMBAT);
    this.selectedSlot = -1;
    this.addSetting(this.instantSetting);
    this.addSetting(
        this.switchDelaySetting.visibleWhen(
            () -> {
              return !this.instantSetting.getValue();
            }));
    this.addSetting(
        this.glowstoneDelaySetting.visibleWhen(
            () -> {
              return !this.instantSetting.getValue();
            }));
    this.addSetting(
        this.explodeDelaySetting.visibleWhen(
            () -> {
              return !this.instantSetting.getValue();
            }));
    this.addSetting(this.totemSlotSetting);
    this.addSetting(this.autoSwitchBackSetting);
    this.addSetting(
        this.switchBackDelaySetting.visibleWhen(
            () -> {
              return !this.instantSetting.getValue();
            }));
  }

  public boolean isInstant() {
    return this.instantSetting.getValue();
  }

  @Override
  public void onEnable() {
    this.updatePendingAction();
  }

  @Override
  public void onDisable() {
    this.updatePendingAction();
  }

  @Override
  public void onActivationKeyPressed() {
    if (!this.isEnabled()) {
      this.updateEnabled(true);
    }
  }

  @Override
  public void onTick() {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.player != null
        && instance.interactionManager != null
        && instance.world != null
        && instance.currentScreen == null) {
      boolean flag = this.canWindow(instance);
      if (!flag) {
        this.updatePendingAction();
      } else if (!this.enabled) {
        if (this.primaryCount > 0) {
          this.resetEnabled(instance);
        } else if (instance.currentScreen == null
            && instance.crosshairTarget instanceof BlockHitResult blockHitResult
            && blockHitResult.getType() == Type.BLOCK) {
          label65:
          {
            BlockPos blockPos2 = blockHitResult.getBlockPos();
            this.selectedSlot = instance.player.getInventory().getSelectedSlot();
            if (instance.world.getBlockState(blockPos2).isOf(Blocks.RESPAWN_ANCHOR)) {
              this.blockPos = blockPos2;
              int intValue =
                  instance.world.getBlockState(blockPos2).get(RespawnAnchorBlock.CHARGES);
              this.primaryCount = intValue == 0 ? 1 : 3;
            } else {
              this.blockPos =
                  instance.world.getBlockState(blockPos2).isReplaceable()
                      ? blockPos2
                      : blockPos2.offset(blockHitResult.getSide());
              if (!instance.world.getBlockState(this.blockPos).isReplaceable()) {
                break label65;
              }
              Item RESPAWN_ANCHOR = Items.RESPAWN_ANCHOR;
              if (!canInventory(instance, RESPAWN_ANCHOR)) {
                break label65;
              }
              this.primaryCount = 6;
            }
            this.secondaryCount = 0;
            if (this.instantSetting.getValue()) {
              this.resetEnabled(instance);
            }
            return;
          }
          this.updatePendingAction();
        }
      }
    } else {
      this.updatePendingAction();
    }
  }

  private void resetEnabled(MinecraftClient minecraftClient) {
    this.secondaryCount = (this.secondaryCount + 1);
    if (this.secondaryCount > 80) {
      this.updatePendingAction();
    } else {
      int index = 0;
      while (true) {
        if (index >= (this.instantSetting.getValue() ? 8 : 1)) {
          return;
        }
        int primaryCount2 = this.primaryCount;
        this.getBlockState(minecraftClient);
        if (this.enabled) {
          break;
        }
        if (this.primaryCount == 0) {
          break;
        }
        if (this.primaryCount == primaryCount2
            || primaryCount2 == 2
            || primaryCount2 == 4
            || primaryCount2 == 6) {
          break;
        }
        index++;
      }
    }
  }

  private void getBlockState(MinecraftClient minecraftClient) {
    BlockHitResult blockHitResult =
        minecraftClient.crosshairTarget instanceof BlockHitResult blockHitResult2
            ? blockHitResult2
            : null;
    switch (this.primaryCount) {
      case 1:
        if (!this.instantSetting.getValue()) {
          if (this.secondaryCount < this.switchDelaySetting.getValue()) {
            break;
          }
        }
        if (this.blockPos == null) {
          return;
        }
        if (!minecraftClient.world.getBlockState(this.blockPos).isOf(Blocks.RESPAWN_ANCHOR)) {
          return;
        }
        Item GLOWSTONE = Items.GLOWSTONE;
        MinecraftClient minecraftClient2 = minecraftClient;
        if (!canInventory(minecraftClient2, GLOWSTONE)) {
          this.updatePendingAction();
          return;
        }
        this.primaryCount = 2;
        this.secondaryCount = 0;
        break;
      case 2:
        if (!this.instantSetting.getValue()) {
          if (this.secondaryCount < this.glowstoneDelaySetting.getValue()) {
            break;
          }
        }
        MinecraftClient minecraftClient3 = minecraftClient;
        this.getType(minecraftClient3, blockHitResult, 3);
        break;
      case 3:
        if (!this.instantSetting.getValue()) {
          if (this.secondaryCount < this.explodeDelaySetting.getValue()) {
            break;
          }
        }
        if (this.blockPos == null) {
          return;
        }
        if (!minecraftClient.world.getBlockState(this.blockPos).isOf(Blocks.RESPAWN_ANCHOR)) {
          return;
        }
        if (minecraftClient.world.getBlockState(this.blockPos).get(RespawnAnchorBlock.CHARGES)
            == 0) {
          return;
        }
        PlayerInventory inventory = minecraftClient.player.getInventory();
        inventory.setSelectedSlot(Math.max(0, Math.min(8, this.totemSlotSetting.getValue() - 1)));
        this.primaryCount = 4;
        this.secondaryCount = 0;
        break;
      case 4:
        if (!this.instantSetting.getValue()) {
          if (this.secondaryCount < 1) {
            break;
          }
        }
        MinecraftClient minecraftClient4 = minecraftClient;
        this.getType(minecraftClient4, blockHitResult, 7);
        break;
      case 5:
        if (!this.instantSetting.getValue()) {
          if (this.secondaryCount < this.switchBackDelaySetting.getValue()) {
            break;
          }
        }
        PlayerInventory inventory2 = minecraftClient.player.getInventory();
        inventory2.setSelectedSlot(this.selectedSlot);
        this.updatePendingAction();
        break;
      case 6:
        if (blockHitResult == null
            || blockHitResult.getType() != Type.BLOCK
            || !minecraftClient.player.getMainHandStack().isOf(Items.RESPAWN_ANCHOR)) {
          return;
        }
        BlockPos blockPos2 =
            minecraftClient.world.getBlockState(blockHitResult.getBlockPos()).isReplaceable()
                ? blockHitResult.getBlockPos()
                : blockHitResult.getBlockPos().offset(blockHitResult.getSide());
        if (!blockPos2.equals(this.blockPos)) {
          this.updatePendingAction();
          return;
        }
        MinecraftClient minecraftClient5 = minecraftClient;
        this.matchesState(minecraftClient5, 1);
        break;
      case 7:
        if (this.blockPos != null) {
          if (minecraftClient.world.getBlockState(this.blockPos).isOf(Blocks.RESPAWN_ANCHOR)) {
            return;
          }
        }
        if (this.autoSwitchBackSetting.getValue()) {
          if (this.selectedSlot >= 0) {
            this.primaryCount = 5;
            this.secondaryCount = 0;
            break;
          }
        }
        this.updatePendingAction();
        break;
      default:
        this.updatePendingAction();
    }
  }

  private void getType(
      MinecraftClient minecraftClient, BlockHitResult blockHitResult, int intValue) {
    if (blockHitResult != null && blockHitResult.getType() == Type.BLOCK) {
      if (this.blockPos != null) {
        if (this.blockPos.equals(blockHitResult.getBlockPos())) {
          this.matchesState(minecraftClient, intValue);
          return;
        }
      }
    }
  }

  private void matchesState(MinecraftClient minecraftClient, int count2) {
    if (DeferredCombatAction.matchesState(minecraftClient, this)) {
      this.enabled = true;
      this.count = count2;
    }
  }

  public void updateEnabledWithEnabled(boolean flag) {
    if (this.enabled) {
      this.enabled = false;
      if (flag) {
        this.primaryCount = this.count;
        this.secondaryCount = 0;
      }
      this.count = 0;
    }
  }

  private static boolean canInventory(MinecraftClient minecraftClient, Item item) {
    for (int index = 0; index < 9; index++) {
      if (minecraftClient.player.getInventory().getStack(index).isOf(item)) {
        minecraftClient.player.getInventory().setSelectedSlot(index);
        return true;
      }
    }
    return false;
  }

  private boolean canWindow(MinecraftClient minecraftClient) {
    this.getCount();
    return this.canCount(minecraftClient.getWindow().getHandle());
  }

  private void updatePendingAction() {
    DeferredCombatAction.updatePendingAction(this);
    this.enabled = false;
    this.count = 0;
    this.primaryCount = 0;
    this.secondaryCount = 0;
    Object value = null;
    this.blockPos = (BlockPos) value;
    this.selectedSlot = -1;
  }
}
