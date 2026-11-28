package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;

public class AntiTrap extends Module {
   public AntiTrap() {
      super("Anti Trap", "Removes armor stands and chest minecarts client side to escape Polish traps.", Category.COMBAT);
   }

   @Override
   public void onEnable() {
      if (mc.world != null) {
         List<Entity> traps = new ArrayList<>();

         for (Entity entity : mc.world.getEntities()) {
            if (isTrap(entity.getType())) {
               traps.add(entity);
            }
         }

         for (Entity entity : traps) {
            mc.world.removeEntity(entity.getId(), RemovalReason.DISCARDED);
         }
      }
   }

   @Override
   public boolean onEntitySpawn(EntitySpawnS2CPacket packet) {
      return isTrap(packet.getEntityType());
   }

   private static boolean isTrap(EntityType<?> type) {
      return type == EntityType.ARMOR_STAND || type == EntityType.CHEST_MINECART;
   }
}
