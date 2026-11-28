package dev.larp.addon.mixin;

import dev.larp.addon.hook.MixinHooks;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({HandledScreen.class})
public class HandledScreenMixin {
   public HandledScreenMixin() {
   }

   @Inject(
      method = {"drawSlot"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void d(DrawContext var1, Slot var2, int var3, int var4, CallbackInfo var5) {
      MixinHooks.d(var1, var2, var5);
   }
}
