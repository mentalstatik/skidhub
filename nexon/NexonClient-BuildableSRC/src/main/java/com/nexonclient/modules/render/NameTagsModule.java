package com.nexonclient.modules.render;

import com.nexonclient.render.NameTagsRenderer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;

public final class NameTagsModule {
   public static boolean players = true;
   public static boolean self = false;
   public static boolean items = true;
   public static boolean hidePlayerTags = true;
   public static boolean hideOwnTag = true;
   public static boolean hideOtherTags = false;
   public static boolean armor = true;
   public static boolean heldItem = true;
   public static boolean health = true;
   public static boolean distance = true;
   public static boolean itemAmount = true;
   public static float scale = 1.0F;
   public static float opacity = 100.0F;
   public static float range = 64.0F;
   private static boolean active;

   private NameTagsModule() {
   }

   public static void init() {
      WorldRenderEvents.AFTER_ENTITIES.register(NameTagsRenderer::render);
      ClientLifecycleEvents.CLIENT_STOPPING.register(client -> active = false);
   }

   public static boolean isActive() {
      return active;
   }

   public static void setEnabled(boolean enabled) {
      active = enabled;
   }

   public static boolean shouldSeeThrough(Entity entity) {
      if (!active) {
         return false;
      } else if (entity instanceof PlayerEntity) {
         return players;
      } else {
         return entity instanceof ItemEntity ? items : entity.hasCustomName();
      }
   }

   public static boolean shouldHideVanillaTag(Entity entity) {
      if (active && entity instanceof PlayerEntity) {
         boolean isSelf = entity == MinecraftClient.getInstance().player;
         if (hidePlayerTags) {
            return true;
         } else {
            return isSelf ? hideOwnTag : hideOtherTags;
         }
      } else {
         return false;
      }
   }
}
