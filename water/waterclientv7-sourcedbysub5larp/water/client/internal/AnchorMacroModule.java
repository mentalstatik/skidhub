package water.client.internal;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.ShieldItem;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.glfw.GLFW;
import water.client.module.FeatureCategory;

public final class AnchorMacroModule extends KeyActivatedModule {
  private final SettingValue<Float> switchDelaySetting =
      new SettingValue<>("Switch Delay", 0.0F, 0.0F, 20.0F);
  private final SettingValue<Float> glowstoneDelaySetting =
      new SettingValue<>("Glowstone Delay", 0.0F, 0.0F, 20.0F);
  private final SettingValue<Float> explodeDelaySetting =
      new SettingValue<>("Explode Delay", 0.0F, 0.0F, 20.0F);
  private final SettingValue<Float> totemSlotSetting =
      new SettingValue<>("Totem Slot", 1.0F, 1.0F, 9.0F);
  private final SettingValue<Boolean> switchBackSetting = new SettingValue<>("Switch Back", false);
  private int count;
  private int primaryCount;
  private int secondaryCount;
  private boolean enabled;

  public AnchorMacroModule() {
    super("Anchor Macro", FeatureCategory.COMBAT);
    this.enabled = false;
    this.addSetting(this.switchDelaySetting);
    this.addSetting(this.glowstoneDelaySetting);
    this.addSetting(this.explodeDelaySetting);
    this.addSetting(this.totemSlotSetting);
    this.addSetting(this.switchBackSetting);
  }

  @Override
  public void onEnable() {
    this.resetCount();
    this.enabled = false;
    super.onEnable();
  }

  @Override
  public void onDisable() {
    this.resetCount();
    this.enabled = false;
    super.onDisable();
  }

  @Override
  public void onPacketReceive(Packet<?> packet) {
    if (this.switchBackSetting.getValue()) {
      if (this.enabled && packet instanceof HealthUpdateS2CPacket) {
        this.enabled = false;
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
    if (instance.player != null && instance.world != null && instance.interactionManager != null) {
      if (instance.currentScreen == null) {
        if (!this.canItem()) {
          if (!this.canWindow()) {
            this.resetCount();
          } else {
            this.getType();
          }
        }
      }
    }
  }

  private boolean canItem() {
    boolean flag =
        instance
                .player
                .getMainHandStack()
                .getItem()
                .getComponents()
                .contains(DataComponentTypes.FOOD)
            || instance
                .player
                .getOffHandStack()
                .getItem()
                .getComponents()
                .contains(DataComponentTypes.FOOD);
    boolean flag2 =
        instance.player.getMainHandStack().getItem() instanceof ShieldItem
            || instance.player.getOffHandStack().getItem() instanceof ShieldItem;
    boolean flag3 = this.canWindow();
    return (flag || flag2) && flag3;
  }

  private boolean canWindow() {
    return instance.getWindow() != null
        && GLFW.glfwGetMouseButton(instance.getWindow().getHandle(), 1) == 1;
  }

  private void getType() {
    if (instance.crosshairTarget instanceof BlockHitResult hitResult) {
      if (hitResult.getType() == Type.BLOCK) {
        BlockPos blockPos = hitResult.getBlockPos();
        BlockState blockState = instance.world.getBlockState(blockPos);
        if (blockState.isOf(Blocks.RESPAWN_ANCHOR)) {
          instance.options.useKey.setPressed(false);
          int intValue = blockState.get(RespawnAnchorBlock.CHARGES);
          if (intValue == 0) {
            this.getMainHandStack(hitResult);
          } else {
            this.getInventory(hitResult);
          }
        }
      }
    }
  }

  private void getMainHandStack(BlockHitResult hitResult) {
    if (!instance.player.getMainHandStack().isOf(Items.GLOWSTONE)) {
      if (this.count < this.switchDelaySetting.getValue().intValue()) {
        this.count = (this.count + 1);
        return;
      }
      this.count = 0;
      Item GLOWSTONE = Items.GLOWSTONE;
      if (!this.canInventory(GLOWSTONE)) {
        return;
      }
    }
    if (instance.player.getMainHandStack().isOf(Items.GLOWSTONE)) {
      if (this.primaryCount < this.glowstoneDelaySetting.getValue().intValue()) {
        this.primaryCount = (this.primaryCount + 1);
        return;
      }
      this.primaryCount = 0;
      this.applyAnchorMacroModule(hitResult);
    }
  }

  private void getInventory(BlockHitResult hitResult) {
    int slot = Math.max(0, Math.min(8, this.totemSlotSetting.getValue().intValue() - 1));
    if (instance.player.getInventory().getSelectedSlot() != slot) {
      if (this.count < this.switchDelaySetting.getValue().intValue()) {
        this.count = (this.count + 1);
        return;
      }
      this.count = 0;
      instance.player.getInventory().setSelectedSlot(slot);
    }
    if (instance.player.getInventory().getSelectedSlot() == slot) {
      if (this.secondaryCount < this.explodeDelaySetting.getValue().intValue()) {
        this.secondaryCount = (this.secondaryCount + 1);
        return;
      }
      this.secondaryCount = 0;
      this.applyAnchorMacroModule(hitResult);
      if (this.switchBackSetting.getValue()) {
        this.enabled = true;
      }
    }
  }

  private int getInventory(Item item) {
    for (int index = 0; index < 9; index++) {
      if (instance.player.getInventory().getStack(index).isOf(item)) {
        return index;
      }
    }
    return -1;
  }

  private boolean canInventory(Item item) {
    int inventory = this.getInventory(item);
    if (inventory != -1) {
      instance.player.getInventory().setSelectedSlot(inventory);
      return true;
    } else {
      return false;
    }
  }

  private void applyAnchorMacroModule(BlockHitResult hitResult) {
    instance.interactionManager.interactBlock(instance.player, Hand.MAIN_HAND, hitResult);
    instance.player.swingHand(Hand.MAIN_HAND);
  }

  private void resetCount() {
    this.count = 0;
    this.primaryCount = 0;
    this.secondaryCount = 0;
  }
}
