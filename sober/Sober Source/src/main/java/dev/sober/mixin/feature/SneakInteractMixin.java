package dev.sober.mixin.feature;

import dev.sober.modules.Sneak;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(PlayerInteractEntityC2SPacket.class)
public abstract class SneakInteractMixin {
   @ModifyVariable(method = "<init>(IZLnet/minecraft/network/packet/c2s/play/PlayerInteractEntityC2SPacket$InteractTypeHandler;)V", at = @At("HEAD"), ordinal = 0, argsOnly = true)
   private static boolean sober$packetSneak(boolean usingSecondaryAction) {
      if (usingSecondaryAction) {
         return true;
      }

      Sneak sneak = Sneak.active;
      return sneak != null && sneak.doPacket();
   }
}
