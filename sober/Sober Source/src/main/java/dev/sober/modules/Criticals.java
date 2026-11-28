package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;

public class Criticals extends Module {
   private static volatile Criticals instance;

   public Criticals() {
      super("Criticals", "Every hit on the ground lands as a critical hit.", Category.MOVEMENT);
      instance = this;
   }

   public static void beforeAttack(Entity target) {
      Criticals module = instance;
      ClientPlayerEntity player = mc.player;
      if (module != null && module.isActive() && player != null && target instanceof LivingEntity) {
         if (player.isOnGround() && !player.isTouchingWater() && !player.isInLava() && !player.isClimbing() && !player.hasVehicle()) {
            double x = player.getX();
            double y = player.getY();
            double z = player.getZ();
            player.networkHandler.sendPacket(new PositionAndOnGround(x, y + 0.0625, z, false, player.horizontalCollision));
            player.networkHandler.sendPacket(new PositionAndOnGround(x, y, z, false, player.horizontalCollision));
         }
      }
   }
}
