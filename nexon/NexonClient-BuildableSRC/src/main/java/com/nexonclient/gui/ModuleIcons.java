package com.nexonclient.gui;

import com.nexonclient.modules.Module;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public final class ModuleIcons {
   private static final Map<String, ItemStack> CACHE = new HashMap<>();
   private static final Map<String, String> EXACT = new HashMap<>();
   private static final String[][] WORDS = new String[][]{
      {"totem", "totem_of_undying"},
      {"crystal", "end_crystal"},
      {"anchor", "respawn_anchor"},
      {"mace", "mace"},
      {"elytra", "elytra"},
      {"pearl", "ender_pearl"},
      {"wind charge", "wind_charge"},
      {"spawner", "spawner"},
      {"amethyst", "amethyst_shard"},
      {"chunk", "amethyst_cluster"},
      {"storage", "chest"},
      {"stash", "chest"},
      {"chest", "chest"},
      {"staff", "spyglass"},
      {"admin", "spyglass"},
      {"player", "player_head"},
      {"freecam", "ender_eye"},
      {"freelook", "ender_eye"},
      {"vanish", "ender_eye"},
      {"esp", "glass"},
      {"tracer", "lead"},
      {"nametag", "name_tag"},
      {"name tag", "name_tag"},
      {"name", "name_tag"},
      {"trajector", "bow"},
      {"spotify", "music_disc_cat"},
      {"music", "music_disc_cat"},
      {"armor", "diamond_chestplate"},
      {"particle", "blaze_powder"},
      {"aura", "blaze_powder"},
      {"trail", "firework_rocket"},
      {"firework", "firework_rocket"},
      {"jump", "slime_ball"},
      {"glint", "enchanted_book"},
      {"sky", "daylight_detector"},
      {"time", "clock"},
      {"weather", "lightning_rod"},
      {"zoom", "spyglass"},
      {"fov", "spyglass"},
      {"crosshair", "target"},
      {"hitbox", "target"},
      {"hit box", "target"},
      {"aim", "target"},
      {"trigger", "crossbow"},
      {"relog", "clock"},
      {"reconnect", "clock"},
      {"respawn", "red_bed"},
      {"home", "red_bed"},
      {"rtp", "compass"},
      {"tpa", "ender_pearl"},
      {"coord", "compass"},
      {"radar", "compass"},
      {"map", "filled_map"},
      {"region", "filled_map"},
      {"schematic", "bricks"},
      {"build", "bricks"},
      {"mine", "diamond_pickaxe"},
      {"tool", "iron_pickaxe"},
      {"tunnel", "iron_pickaxe"},
      {"ore", "diamond_ore"},
      {"netherite", "ancient_debris"},
      {"light", "torch"},
      {"bright", "torch"},
      {"hole", "obsidian"},
      {"surround", "obsidian"},
      {"trap", "obsidian"},
      {"burrow", "obsidian"},
      {"pot", "splash_potion"},
      {"eat", "cooked_beef"},
      {"sell", "gold_ingot"},
      {"pay", "emerald"},
      {"drop", "dropper"},
      {"loot", "hopper"},
      {"inventory", "chest"},
      {"inv", "chest"},
      {"macro", "writable_book"},
      {"chat", "writable_book"},
      {"notifier", "bell"},
      {"sensor", "sculk_sensor"},
      {"detector", "sculk_sensor"},
      {"skin", "leather_chestplate"},
      {"fake", "armor_stand"},
      {"friend", "poppy"},
      {"keys", "note_block"},
      {"key", "tripwire_hook"},
      {"sprint", "sugar"},
      {"speed", "sugar"},
      {"fly", "feather"},
      {"boat", "oak_boat"},
      {"walk", "leather_boots"},
      {"fall", "water_bucket"},
      {"velocity", "piston"},
      {"knockback", "anvil"},
      {"shield", "shield"},
      {"reach", "blaze_rod"},
      {"click", "stone_button"},
      {"critical", "diamond_sword"},
      {"kill", "netherite_sword"},
      {"swing", "golden_sword"},
      {"spear", "trident"},
      {"delay", "clock"},
      {"place", "cobblestone"},
      {"use", "golden_apple"},
      {"physics", "apple"},
      {"outline", "glass"},
      {"aspect", "painting"},
      {"motion", "feather"},
      {"hud", "item_frame"},
      {"seed", "wheat_seeds"},
      {"suspicious", "spyglass"},
      {"sim", "diamond_ore"},
      {"protect", "shield"},
      {"trim", "smithing_table"},
      {"role", "paper"},
      {"stat", "paper"},
      {"panic", "emerald"}
   };

   private ModuleIcons() {
   }

   public static ItemStack of(Module m) {
      return CACHE.computeIfAbsent(m.getName(), k -> make(m));
   }

   private static ItemStack make(Module m) {
      String n = m.getName().toLowerCase(Locale.ROOT);
      String id = EXACT.get(n);
      if (id == null) {
         for (String[] w : WORDS) {
            if (n.contains(w[0])) {
               id = w[1];
               break;
            }
         }
      }

      if (id == null) {
         String var7 = m.getCategory();

         id = switch (var7) {
            case "COMBAT" -> "iron_sword";
            case "DONUT" -> "cake";
            case "VISUALS" -> "spyglass";
            case "RENDER" -> "glass";
            case "MISC" -> "redstone";
            case "AC OFF" -> "barrier";
            default -> "nether_star";
         };
      }

      Item item = Registries.ITEM.get(Identifier.of("minecraft", id));
      if (item == null || item == Items.AIR) {
         item = Registries.ITEM.get(Identifier.of("minecraft", "paper"));
      }

      return new ItemStack(item);
   }

   static {
      EXACT.put("hud", "item_frame");
      EXACT.put("sus chunk finder", "amethyst_cluster");
      EXACT.put("chunk finder", "amethyst_shard");
      EXACT.put("activity sensor", "sculk_sensor");
      EXACT.put("perfect coords finder", "recovery_compass");
      EXACT.put("speed mine", "golden_pickaxe");
      EXACT.put("auto area mine", "diamond_pickaxe");
      EXACT.put("keystrokes", "oak_button");
      EXACT.put("hand aura", "blaze_powder");
      EXACT.put("aspect ratio", "painting");
      EXACT.put("render reload", "redstone_torch");
      EXACT.put("item physics", "apple");
      EXACT.put("block outline", "glass");
      EXACT.put("custom sky", "daylight_detector");
      EXACT.put("anti vanish", "ender_eye");
      EXACT.put("player detector", "player_head");
   }
}
