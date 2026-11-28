package dev.nova.client.mixin.visual;

import dev.nova.client.config.NovaSettings;
import dev.nova.client.module.pay.FakePaymentController;
import dev.nova.client.module.spawner.FakeSpawnerInventory;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(HandledScreen.class)
public abstract class HandledScreenOnMouseClickMixin {
   @Inject(method = "onMouseClick(Lnet/minecraft/screen/slot/Slot;IILnet/minecraft/screen/slot/SlotActionType;)V", at = @At("HEAD"), cancellable = true)
   private void onOnMouseClick(Slot var1, int var2, int var3, SlotActionType var4, CallbackInfo var5) {
      if (var1 != null && FakeSpawnerInventory.A(this, var1, var2, var3, var4)) {
         var5.cancel();
      } else {
         FakePaymentController.A((Screen)(Object)this, var1, var3, var4);
         NovaSettings.A(var1);
      }
   }
}
