package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.OnGroundOnly;

public class NoFall extends Module {
   public NoFall() {
      super("No Fall", "You take no fall damage.", Category.MOVEMENT);
   }

   @Override
   public void onTick() {
      ClientPlayerEntity player = mc.player;
      if (player != null && !player.getAbilities().creativeMode && !player.isSpectator() && !player.isGliding() && !player.isOnGround()) {
         if (player.fallDistance > 2.0 && player.getVelocity().y < 0.0) {
            player.networkHandler.sendPacket(new OnGroundOnly(true, player.horizontalCollision));
         }
      }
   }
}
