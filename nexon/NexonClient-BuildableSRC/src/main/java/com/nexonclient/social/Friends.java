package com.nexonclient.social;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.nexonclient.NexonClient;
import com.nexonclient.modules.misc.FriendsModule;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;

public final class Friends {
   private static final Map<String, String> names = new LinkedHashMap<>();
   private static final Map<String, Long> fightingUntil = new HashMap<>();
   private static boolean loaded;

   private Friends() {
   }

   private static Path file() {
      return NexonClient.configDirectory().resolve("friends.json");
   }

   private static void ensureLoaded() {
      if (!loaded) {
         loaded = true;
         Path f = file();
         if (Files.exists(f)) {
            try (Reader r = Files.newBufferedReader(f)) {
               JsonElement root = JsonParser.parseReader(r);
               if (root.isJsonArray()) {
                  for (JsonElement e : root.getAsJsonArray()) {
                     if (e.isJsonPrimitive()) {
                        put(e.getAsString());
                     }
                  }
               }
            } catch (Exception var7) {
               System.out.println("[Nexon Client] Could not load friends.json: " + var7.getMessage());
            }
         }
      }
   }

   private static void save() {
      try {
         Files.createDirectories(file().getParent());
         JsonArray arr = new JsonArray();

         for (String n : names.values()) {
            arr.add(n);
         }

         try (Writer w = Files.newBufferedWriter(file())) {
            w.write(arr.toString());
         }
      } catch (Exception var6) {
         System.out.println("[Nexon Client] Could not save friends.json: " + var6.getMessage());
      }
   }

   private static boolean put(String name) {
      String clean = clean(name);
      return clean == null ? false : names.putIfAbsent(clean.toLowerCase(Locale.ROOT), clean) == null;
   }

   public static String clean(String raw) {
      if (raw == null) {
         return null;
      } else {
         String s = raw.trim();
         return s.matches("[A-Za-z0-9_]{1,16}") ? s : null;
      }
   }

   public static synchronized boolean add(String name) {
      ensureLoaded();
      boolean added = put(name);
      if (added) {
         save();
      }

      return added;
   }

   public static synchronized boolean remove(String name) {
      ensureLoaded();
      if (name == null) {
         return false;
      } else {
         boolean removed = names.remove(name.trim().toLowerCase(Locale.ROOT)) != null;
         if (removed) {
            save();
         }

         return removed;
      }
   }

   public static synchronized boolean toggle(String name) {
      if (isFriend(name)) {
         remove(name);
         return false;
      } else {
         add(name);
         return true;
      }
   }

   public static synchronized List<String> list() {
      ensureLoaded();
      return new ArrayList<>(names.values());
   }

   public static synchronized boolean isFriend(String name) {
      ensureLoaded();
      return name != null && names.containsKey(name.toLowerCase(Locale.ROOT));
   }

   public static String nameOf(Entity e) {
      return e instanceof PlayerEntity p ? p.getGameProfile().name() : null;
   }

   public static boolean isFriend(Entity e) {
      String n = nameOf(e);
      return n != null && isFriend(n);
   }

   public static boolean protects(Entity e) {
      FriendsModule m = FriendsModule.get();
      if (m != null && m.isEnabled() && m.protect.get() && isFriend(e)) {
         Long until = fightingUntil.get(nameOf(e).toLowerCase(Locale.ROOT));
         return until == null || until < System.currentTimeMillis();
      } else {
         return false;
      }
   }

   public static void watchDamage(ClientPlayerEntity me, long fightMs) {
      DamageSource src = me.getRecentDamageSource();
      if (src != null) {
         Entity attacker = src.getAttacker();
         if (attacker != null && attacker != me && isFriend(attacker)) {
            fightingUntil.put(nameOf(attacker).toLowerCase(Locale.ROOT), System.currentTimeMillis() + fightMs);
         }
      }
   }

   public static boolean fighting(String name) {
      Long until = name == null ? null : fightingUntil.get(name.toLowerCase(Locale.ROOT));
      return until != null && until > System.currentTimeMillis();
   }
}
