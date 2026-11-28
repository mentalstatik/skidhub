package water.client.internal;

import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import water.client.module.FeatureCategory;

public final class DoubleAnchorModule extends KeyActivatedModule {
  private final SettingValue<Float> delaySetting = new SettingValue<>("Delay", 0.0F, 0.0F, 20.0F);
  private final SettingValue<Float> totemSlotSetting =
      new SettingValue<>("Totem Slot", 1.0F, 1.0F, 9.0F);
  private final SettingValue<Boolean> switchBackSetting = new SettingValue<>("Switch Back", false);
  private int count;
  private int primaryCount;
  private boolean enabled;
  private BlockPos blockPos;
  private boolean primaryEnabled;

  public DoubleAnchorModule() {
    super("Double Anchor", FeatureCategory.COMBAT);
    this.count = 0;
    this.primaryCount = 0;
    this.enabled = false;
    Object value = null;
    this.blockPos = (BlockPos) value;
    this.primaryEnabled = false;
    this.addSetting(this.delaySetting);
    this.addSetting(this.totemSlotSetting);
    this.addSetting(this.switchBackSetting);
  }

  @Override
  public void onEnable() {
    this.resetCount();
    this.enabled = false;
    this.primaryEnabled = false;
    Object value = null;
    this.blockPos = (BlockPos) value;
    super.onEnable();
  }

  @Override
  public void onDisable() {
    this.resetCount();
    this.enabled = false;
    this.primaryEnabled = false;
    Object value = null;
    this.blockPos = (BlockPos) value;
    super.onDisable();
  }

  @Override
  public void onBindPressed() {
    super.onBindPressed();
  }

  @Override
  public void onActivationKeyPressed() {
    if (this.isEnabled()) {
      this.resetCount();
      this.enabled = true;
      this.primaryEnabled = false;
      Object value = null;
      this.blockPos = (BlockPos) value;
    }
  }

  @Override
  public void onPacketReceive(Packet<?> packet) {
    if (this.switchBackSetting.getValue()) {
      if (this.primaryEnabled && packet instanceof HealthUpdateS2CPacket) {
        this.primaryEnabled = false;
        if (instance.player != null) {
          Item RESPAWN_ANCHOR = Items.RESPAWN_ANCHOR;
          int inventory = this.getInventory(RESPAWN_ANCHOR);
          if (inventory != -1) {
            instance.player.getInventory().setSelectedSlot(inventory);
          }
        }
      }
    }
  }

  @Override
  public void onTick() {
    if (this.enabled) {
      if (instance.currentScreen == null) {
        if (instance.player != null && instance.world != null) {
          if (!this.isOf()) {
            this.enabled = false;
            this.resetCount();
          } else if (instance.crosshairTarget instanceof BlockHitResult hitResult) {
            if (instance.world.getBlockState(hitResult.getBlockPos()).isOf(Blocks.AIR)) {
              this.enabled = false;
              this.resetCount();
            } else {
              int intValue = Math.max(0, this.delaySetting.getValue().intValue());
              if (this.count < intValue) {
                this.count++;
              } else {
                if (this.primaryCount == 0) {
                  Item RESPAWN_ANCHOR = Items.RESPAWN_ANCHOR;
                  this.getInventoryForPlayer(RESPAWN_ANCHOR);
                } else if (this.primaryCount == 1) {
                  this.applyDoubleAnchorModule(hitResult);
                } else if (this.primaryCount == 2) {
                  Item GLOWSTONE = Items.GLOWSTONE;
                  this.getInventoryForPlayer(GLOWSTONE);
                } else if (this.primaryCount == 3) {
                  this.applyDoubleAnchorModule(hitResult);
                } else if (this.primaryCount == 4) {
                  Item RESPAWN_ANCHOR2 = Items.RESPAWN_ANCHOR;
                  this.getInventoryForPlayer(RESPAWN_ANCHOR2);
                } else if (this.primaryCount == 5) {
                  this.applyDoubleAnchorModule(hitResult);
                  this.applyDoubleAnchorModule(hitResult);
                } else if (this.primaryCount == 6) {
                  Item GLOWSTONE2 = Items.GLOWSTONE;
                  this.getInventoryForPlayer(GLOWSTONE2);
                } else if (this.primaryCount == 7) {
                  this.applyDoubleAnchorModule(hitResult);
                } else if (this.primaryCount == 8) {
                  int slot = this.totemSlotSetting.getValue().intValue() - 1;
                  this.getInventory(slot);
                  this.blockPos = hitResult.getBlockPos();
                } else if (this.primaryCount == 9) {
                  this.applyDoubleAnchorModule(hitResult);
                  if (this.switchBackSetting.getValue()) {
                    this.primaryEnabled = true;
                  }
                } else if (this.primaryCount == 10) {
                  this.enabled = false;
                  this.resetCount();
                  return;
                }
                this.primaryCount++;
              }
            }
          } else {
            this.enabled = false;
            this.resetCount();
          }
        }
      }
    }
  }

  private void resetCount() {
    this.count = 0;
    this.primaryCount = 0;
  }

  private boolean isOf() {
    boolean flag = false;
    boolean flag2 = false;
    for (int index = 0; index < 9; index++) {
      ItemStack stack = instance.player.getInventory().getStack(index);
      if (stack.isOf(Items.RESPAWN_ANCHOR)) {
        flag = true;
      }
      if (stack.isOf(Items.GLOWSTONE)) {
        flag2 = true;
      }
    }
    return flag && flag2;
  }

  private int getInventory(Item item) {
    for (int index = 0; index < 9; index++) {
      if (instance.player.getInventory().getStack(index).isOf(item)) {
        return index;
      }
    }
    return -1;
  }

  private void getInventoryForPlayer(Item item) {
    int inventory = this.getInventory(item);
    if (inventory != -1) {
      instance.player.getInventory().setSelectedSlot(inventory);
    }
  }

  private void getInventory(int slot) {
    if (slot >= 0 && slot <= 8) {
      instance.player.getInventory().setSelectedSlot(slot);
    }
  }

  private void applyDoubleAnchorModule(BlockHitResult hitResult) {
    instance.interactionManager.interactBlock(instance.player, Hand.MAIN_HAND, hitResult);
    instance.player.swingHand(Hand.MAIN_HAND);
  }
}
