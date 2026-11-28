package dev.sober.mixin;

import dev.sober.SoberClient;
import dev.sober.modules.Boatfly;
import dev.sober.modules.Freecam;
import net.minecraft.client.input.Input;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin extends Input {
   @Inject(method = "tick", at = @At("TAIL"))
   private void sober$boatControls(CallbackInfo ci) {
      if (Boatfly.controlling()) {
         PlayerInput input = this.playerInput;
         this.playerInput = new PlayerInput(input.forward(), input.backward(), input.left(), input.right(), false, Boatfly.exitPressed(), false);
      }
   }

   @Inject(method = "tick", at = @At("TAIL"))
   private void sober$freezePlayer(CallbackInfo ci) {
      Freecam freecam = SoberClient.MODULES.get(Freecam.class);
      if (freecam.isActive()) {
         this.playerInput = freecam.frozenInput();
         this.movementVector = Vec2f.ZERO;
      }
   }
}
