package water.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.SlotAnimation;
import water.client.legacy.module.BetterMinecraftModule;

@org.spongepowered.asm.mixin.Mixin(HandledScreen.class)
public abstract class HandledScreenBeginSlotAnimMixin {
  @Shadow protected int x;
  @Shadow protected int y;
  @Shadow @Final protected ScreenHandler handler;

  @Inject(method = "render", at = @At("HEAD"), require = 0)
  private void waterclient_beginSlotAnim(
      DrawContext drawContext,
      int intValue,
      int intValue2,
      float floatValue,
      CallbackInfo callbackInfo) {
    if (BetterMinecraftModule.canINSTANCEAndINSTANCE()) {
      SlotAnimation.initialize();
    }
  }

  @WrapOperation(
      method = "drawSlot",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/screen/ingame/HandledScreen;drawSlot(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/screen/slot/Slot;II)V"),
      require = 0)
  private void waterclient_animateSlot(
      HandledScreen<?> handledScreen,
      DrawContext drawContext,
      Slot slot,
      int intValue,
      int intValue2,
      Operation<Void> operation) {
    if (BetterMinecraftModule.canINSTANCEAndINSTANCE()) {
      SlotAnimation.getAmountArray();
    } else {
    }
    operation.call(handledScreen, drawContext, slot, intValue, intValue2);
  }
}
