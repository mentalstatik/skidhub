package dev.sober.mixin.feature;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.sober.modules.Sneak;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientPlayerEntity.class)
public abstract class SneakPlayerMixin {
   @ModifyExpressionValue(
      method = "tick",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/input/Input;playerInput:Lnet/minecraft/util/PlayerInput;", opcode = 180),
      require = 3,
      allow = 3
   )
   private PlayerInput sober$packetSneak(PlayerInput original) {
      Sneak sneak = Sneak.active;
      return sneak != null && !original.sneak() && sneak.doPacket()
         ? new PlayerInput(original.forward(), original.backward(), original.left(), original.right(), original.jump(), true, original.sprint())
         : original;
   }
}
