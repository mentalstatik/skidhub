package com.nexonclient.modules.visuals;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;

public class TotemParticlesModule extends BurstParticlesModule {
   private static TotemParticlesModule instance;

   public TotemParticlesModule() {
      super("Totem Particles", "Glowing particles when someone pops a totem.", "Vortex", -11193, -10688886, 30.0F);
      instance = this;
   }

   public static void onTotemPop(Entity entity) {
      TotemParticlesModule m = instance;
      if (m != null && m.isEnabled() && entity != null) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.player == null || !(mc.player.squaredDistanceTo(entity) > 9216.0)) {
            m.fire(entity.getX(), entity.getY() + entity.getHeight() * 0.55, entity.getZ(), entity.getY(), Math.max(0.4, entity.getWidth() * 0.8));
         }
      }
   }
}
