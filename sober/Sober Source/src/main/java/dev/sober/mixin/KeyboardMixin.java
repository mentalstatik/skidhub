package dev.sober.mixin;

import dev.sober.SoberClient;
import dev.sober.modules.CreamyKeys;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.KeyInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
public abstract class KeyboardMixin {
   @Inject(method = "onKey", at = @At("HEAD"), require = 0)
   private void sober$creamyKeys(long window, int action, KeyInput input, CallbackInfo ci) {
      if (window == MinecraftClient.getInstance().getWindow().getHandle()) {
         try {
            CreamyKeys keys = SoberClient.MODULES.get(CreamyKeys.class);
            if (keys != null && keys.isActive()) {
               keys.onKey(input.key(), action);
            }
         } catch (RuntimeException e) {
            SoberClient.LOG.error("Creamy Keys failed", e);
         }
      }
   }
}
