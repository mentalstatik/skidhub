package com.nexonclient.modules.visuals;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.entity.decoration.EndCrystalEntity;

public class CrystalParticlesModule extends BurstParticlesModule {
   private static CrystalParticlesModule instance;

   public CrystalParticlesModule() {
      super("Crystal Particles", "Glowing particles when an end crystal explodes.", "Shockwave", -41744, -7574273, 24.0F);
      instance = this;
   }

   public static void init() {
      ClientEntityEvents.ENTITY_UNLOAD.register((entity, world) -> {
         if (entity instanceof EndCrystalEntity) {
            RemovalReason reason = entity.getRemovalReason();
            if (reason != null && reason.shouldDestroy()) {
               onCrystalGone(entity);
            }
         }
      });
   }

   private static void onCrystalGone(Entity entity) {
      CrystalParticlesModule m = instance;
      if (m != null && m.isEnabled()) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.player != null && !(mc.player.squaredDistanceTo(entity) > 4096.0)) {
            m.fire(entity.getX(), entity.getY() + 1.0, entity.getZ(), entity.getY(), 1.2);
         }
      }
   }
}
