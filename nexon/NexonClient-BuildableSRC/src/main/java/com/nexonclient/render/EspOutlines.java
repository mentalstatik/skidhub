package com.nexonclient.render;

import com.nexonclient.modules.render.ESPModule;
import com.nexonclient.modules.render.PlayerESPModuleWrapper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;

public final class EspOutlines {
   private EspOutlines() {
   }

   public static int color(Entity e) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player == null || !(e != mc.player && e instanceof LivingEntity living) || e instanceof ArmorStandEntity) {
         return -1;
      } else if (!living.isAlive()) {
         return -1;
      } else {
         double distSq = mc.player.squaredDistanceTo(e);
         PlayerESPModuleWrapper players = PlayerESPModuleWrapper.getActive();
         if (e instanceof PlayerEntity && players != null && distSq <= sq(players.range.getFloat())) {
            return players.color.get() & 16777215;
         } else {
            ESPModule esp = ESPModule.getActive();
            return esp == null || esp.style.is("Box") || !(distSq <= sq(esp.range.getFloat())) || esp.boxWhenFar.get() && distSq > sq(24.0)
               ? -1
               : esp.color.get() & 16777215;
         }
      }
   }

   private static double sq(double v) {
      return v * v;
   }
}
