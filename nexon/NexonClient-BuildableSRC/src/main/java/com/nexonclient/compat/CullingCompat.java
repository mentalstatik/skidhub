package com.nexonclient.compat;

import java.lang.reflect.Field;

public final class CullingCompat {
   private static boolean looked;
   private static Object config;
   private static Field skipEntities;
   private static Field skipBlockEntities;
   private static boolean paused;
   private static boolean savedEntities;
   private static boolean savedBlockEntities;

   private CullingCompat() {
   }

   public static void update(boolean pause) {
      if (pause != paused && find()) {
         try {
            if (pause) {
               savedEntities = skipEntities.getBoolean(config);
               savedBlockEntities = skipBlockEntities.getBoolean(config);
               skipEntities.setBoolean(config, true);
               skipBlockEntities.setBoolean(config, true);
            } else {
               skipEntities.setBoolean(config, savedEntities);
               skipBlockEntities.setBoolean(config, savedBlockEntities);
            }

            paused = pause;
         } catch (RuntimeException | ReflectiveOperationException var2) {
            config = null;
         }
      }
   }

   private static boolean find() {
      if (config != null) {
         return true;
      } else if (looked) {
         return false;
      } else {
         looked = true;

         try {
            Class<?> base = Class.forName("dev.tr7zw.entityculling.EntityCullingModBase");
            Object instance = base.getField("instance").get(null);
            if (instance == null) {
               looked = false;
               return false;
            } else {
               Object cfg = base.getField("config").get(instance);
               skipEntities = cfg.getClass().getField("skipEntityCulling");
               skipBlockEntities = cfg.getClass().getField("skipBlockEntityCulling");
               config = cfg;
               return true;
            }
         } catch (RuntimeException | LinkageError | ReflectiveOperationException var3) {
            return false;
         }
      }
   }
}
