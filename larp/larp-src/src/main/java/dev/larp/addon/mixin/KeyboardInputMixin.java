package dev.larp.addon.mixin;

import dev.larp.addon.hook.MixinHooks;
import net.minecraft.client.input.KeyboardInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({KeyboardInput.class})
public class KeyboardInputMixin {
   public KeyboardInputMixin() {
   }

   @Inject(
      method = {"tick"},
      at = {@At("TAIL")}
   )
   private void b(CallbackInfo var1) {
      MixinHooks.b((KeyboardInput)(Object)this);
   }
}
