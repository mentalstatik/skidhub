package com.nexonclient.modules.combat;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.registry.tag.DamageTypeTags;

public final class AntiTrapModule {
   private static boolean active;

   private AntiTrapModule() {
   }

   public static void init() {
      active = false;
   }

   public static boolean isActive() {
      return active;
   }

   public static void setEnabled(boolean enabled) {
      active = enabled;
   }

   public static boolean isLocalPlayer(Entity entity) {
      MinecraftClient client = MinecraftClient.getInstance();
      return client.player != null && entity.getUuid().equals(client.player.getUuid());
   }

   public static boolean isEnvironmental(DamageSource source) {
      if (source.isIn(DamageTypeTags.IS_FALL)) {
         return true;
      } else if (source.isIn(DamageTypeTags.IS_FIRE)) {
         return true;
      } else if (source.isIn(DamageTypeTags.IS_DROWNING)) {
         return true;
      } else if (source.isIn(DamageTypeTags.IS_FREEZING)) {
         return true;
      } else if (source.isIn(DamageTypeTags.IS_LIGHTNING)) {
         return true;
      } else if (source.isOf(DamageTypes.CACTUS)) {
         return true;
      } else if (source.isOf(DamageTypes.SWEET_BERRY_BUSH)) {
         return true;
      } else if (source.isOf(DamageTypes.STARVE)) {
         return true;
      } else if (source.isOf(DamageTypes.MAGIC)) {
         return true;
      } else if (source.isOf(DamageTypes.INDIRECT_MAGIC)) {
         return true;
      } else {
         return source.isOf(DamageTypes.WITHER) ? true : source.isOf(DamageTypes.OUT_OF_WORLD);
      }
   }
}
