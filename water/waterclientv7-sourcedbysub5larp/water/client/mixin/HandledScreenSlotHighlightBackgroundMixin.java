package water.client.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.legacy.module.ItemHighlightModule;

@org.spongepowered.asm.mixin.Mixin(HandledScreen.class)
public abstract class HandledScreenSlotHighlightBackgroundMixin {
  @Inject(method = "drawSlot", at = @At("HEAD"), require = 0)
  private void waterclient_slotHighlightBackground(
      DrawContext drawContext, Slot slot, int intValue, int intValue2, CallbackInfo callbackInfo) {
    if (slot != null && drawContext != null) {
      ItemHighlightModule instanceForINSTANCE = ItemHighlightModule.getINSTANCEForINSTANCE();
      if (instanceForINSTANCE != null) {
        ItemStack stack = slot.getStack();
        int enabled = instanceForINSTANCE.isEnabled(stack);
        if (enabled != 0) {
          instanceForINSTANCE.applyItemHighlightModule(drawContext, slot.x, slot.y, enabled);
        }
      }
    }
  }
}
