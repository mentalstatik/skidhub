package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.module.features.GambleRigModule;

@org.spongepowered.asm.mixin.Mixin(HandledScreen.class)
public abstract class HandledScreenSlotHeadMixin {
  @Shadow protected Slot focusedSlot;

  @Inject(method = "drawSlot", at = @At("HEAD"))
  private void gambleRig$slotHead(
      DrawContext drawContext, Slot slot, int intValue, int intValue2, CallbackInfo callbackInfo) {
    GambleRigModule.setTertiaryCount(slot.id);
    GambleRigModule.hasStack();
  }

  @Inject(method = "drawSlot", at = @At("TAIL"))
  private void gambleRig$slotTail(
      DrawContext drawContext, Slot slot, int intValue, int intValue2, CallbackInfo callbackInfo) {
    GambleRigModule.setTertiaryCount(-1);
  }

  @Redirect(
      method = "drawSlot",
      at =
          @At(
              value = "INVOKE",
              target = "Lnet/minecraft/screen/slot/Slot;getStack()Lnet/minecraft/item/ItemStack;",
              ordinal = 0))
  private ItemStack gambleRig$swapSlotStack(Slot slot) {
    ItemStack stack = slot.getStack();
    if (!GambleRigModule.isPrimaryEnabled()) {
      return stack;
    }
    if (slot.id >= 0 && slot.id <= 8) {
      if (GambleRigModule.isTertiaryEnabled()) {
        if (stack.isEmpty()) {
          ItemStack itemStack = GambleRigModule.getItemStack();
          if (itemStack != null) {
            return itemStack.copy();
          }
        }
        return stack;
      }
      if (slot.id == GambleRigModule.getCount()) {
        return ItemStack.EMPTY;
      }
      if (stack.isEmpty()) {
        ItemStack itemStack2 = GambleRigModule.getItemStack();
        if (itemStack2 != null) {
          return itemStack2.copy();
        }
      }
    }
    return stack;
  }

  @Inject(
      method =
          "onMouseClick(Lnet/minecraft/screen/slot/Slot;IILnet/minecraft/screen/slot/SlotActionType;)V",
      at = @At("HEAD"),
      cancellable = true)
  private void gambleRig$redirectClick(
      Slot slot, int intValue, int button, SlotActionType actionType, CallbackInfo callbackInfo) {
    if (GambleRigModule.canComputeString() && slot != null) {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance.player != null && instance.interactionManager != null) {
        int syncId = instance.player.currentScreenHandler.syncId;
        if (slot.id == GambleRigModule.getCount() && actionType == SlotActionType.PICKUP) {
          int slotId = GambleRigModule.hasStack(instance.player.currentScreenHandler);
          if (slotId >= 0) {
            callbackInfo.cancel();
            instance.interactionManager.clickSlot(
                syncId, slotId, button, actionType, instance.player);
          }
        } else {
          if (slot.id >= 9 && actionType == SlotActionType.QUICK_MOVE && slot.hasStack()) {
            Item item = GambleRigModule.getItem();
            if (item != null && slot.getStack().getItem() == item) {
              GambleRigModule.resetTertiaryEnabled();
            }
          }
        }
      }
    }
  }

  @Inject(method = "drawMouseoverTooltip", at = @At("HEAD"), cancellable = true)
  private void gambleRig$tooltip(DrawContext drawContext, int x, int y, CallbackInfo callbackInfo) {
    if (GambleRigModule.isPrimaryEnabled() && this.focusedSlot != null) {
      if (this.focusedSlot.id >= 0 && this.focusedSlot.id <= 8) {
        if (this.focusedSlot.id == GambleRigModule.getCount()
            && !GambleRigModule.isTertiaryEnabled()) {
          callbackInfo.cancel();
          return;
        }
        if (!this.focusedSlot.hasStack() || this.focusedSlot.getStack().isEmpty()) {
          ItemStack itemStack = GambleRigModule.getItemStack();
          if (itemStack != null) {
            callbackInfo.cancel();
            drawContext.drawItemTooltip(
                MinecraftClient.getInstance().textRenderer, itemStack, x, y);
          }
        }
      }
    }
  }
}
