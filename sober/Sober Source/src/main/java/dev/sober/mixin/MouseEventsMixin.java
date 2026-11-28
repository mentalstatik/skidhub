package dev.sober.mixin;

import dev.sober.SoberClient;
import dev.sober.event.impl.MouseInputEvent;
import dev.sober.modules.CreamyKeys;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.input.MouseInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public abstract class MouseEventsMixin {
   @Inject(method = "onMouseButton", at = @At("HEAD"), require = 0)
   private void sober$mouseClickSound(long window, MouseInput input, int action, CallbackInfo ci) {
      if (window == MinecraftClient.getInstance().getWindow().getHandle()) {
         try {
            CreamyKeys keys = SoberClient.MODULES.get(CreamyKeys.class);
            if (keys != null && keys.isActive()) {
               keys.onMouse(input.button(), action);
            }
         } catch (RuntimeException e) {
            SoberClient.LOG.error("Creamy Keys failed", e);
         }
      }
   }

   @Inject(method = "onMouseButton", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$mouseButtonEvent(long window, MouseInput input, int action, CallbackInfo ci) {
      if (MouseInputEvent.dispatch(window, input.button(), action, input.modifiers())) {
         ci.cancel();
      }
   }
}
