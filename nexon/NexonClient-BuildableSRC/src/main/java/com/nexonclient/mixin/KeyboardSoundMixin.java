package com.nexonclient.mixin;

import com.nexonclient.modules.misc.CreamyKeysModule;
import net.minecraft.client.Keyboard;
import net.minecraft.client.input.KeyInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Keyboard.class})
public class KeyboardSoundMixin {
   @Inject(
      method = {"onKey(JILnet/minecraft/client/input/KeyInput;)V"},
      at = {@At("HEAD")}
   )
   private void nexon$keySound(long window, int action, KeyInput input, CallbackInfo ci) {
      try {
         CreamyKeysModule.onKey(input.key(), action);
      } catch (Throwable var7) {
      }
   }
}
