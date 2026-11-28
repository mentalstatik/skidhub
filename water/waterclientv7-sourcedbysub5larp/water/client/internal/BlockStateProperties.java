package water.client.internal;

import java.util.Map;
import java.util.Set;
import water.client.module.features.SpawnerProtectModule;

public final class BlockStateProperties {
  private static final Set<String> STRINGS =
      Set.of("minecraft:air", "minecraft:cave_air", "minecraft:void_air");
  private static final Set<String> STRINGSSet = Set.of("minecraft:water", "minecraft:lava");
  private static final Set<String> primarySTRINGS =
      Set.of(
          "minecraft:grass_block",
          "minecraft:dirt",
          "minecraft:mycelium",
          "minecraft:podzol",
          "minecraft:farmland",
          "minecraft:dirt_path");
  private static final Set<String> secondarySTRINGS =
      Set.of(
          "stone",
          "granite",
          "diorite",
          "andesite",
          "deepslate",
          "tuff",
          "calcite",
          "dripstone_block",
          "dirt",
          "coarse_dirt",
          "rooted_dirt",
          "grass_block",
          "podzol",
          "mycelium",
          "mud",
          "clay",
          "sand",
          "red_sand",
          "gravel",
          "sandstone",
          "red_sandstone",
          "snow_block",
          "ice",
          "packed_ice",
          "blue_ice",
          "netherrack",
          "basalt",
          "smooth_basalt",
          "blackstone",
          "soul_sand",
          "soul_soil",
          "end_stone",
          "obsidian",
          "crying_obsidian",
          "magma_block",
          "ancient_debris",
          "moss_block",
          "pale_moss_block",
          "amethyst_block",
          "budding_amethyst",
          "cobblestone",
          "mossy_cobblestone");
  private static final Set<String> tertiarySTRINGS =
      Set.of("axis", "facing", "rotation", "half", "type", "face", "attachment", "part", "hinge");
  private static final Set<String> quaternarySTRINGS =
      Set.of("open", "powered", "lit", "enabled", "extended", "triggered", "power");

  public static boolean containsKey(
      String text, String msdfFont, Map<String, String> map, Map<String, String> map2) {
    SpawnerProtectModule.ensureInitialized();
    if (text.equals(msdfFont) && containsKeyForSTRINGS(text, msdfFont, map, map2)) {
      for (String text2 : tertiarySTRINGS) {
        if (map.containsKey(text2)
            && map2.containsKey(text2)
            && !map.get(text2).equals(map2.get(text2))) {
          return true;
        }
      }
      for (String text3 : quaternarySTRINGS) {
        if (!text3.equals("power")
            && map.containsKey(text3)
            && map2.containsKey(text3)
            && !map.get(text3).equals(map2.get(text3))) {
          return true;
        }
      }
      return false;
    } else {
      return false;
    }
  }

  public static boolean containsKeyForSTRINGS(
      String text, String msdfFont, Map<String, String> map, Map<String, String> map2) {
    SpawnerProtectModule.ensureInitialized();
    if (STRINGS.contains(msdfFont)) {
      return false;
    }
    if (STRINGS.contains(text)) {
      return canStartsWith(msdfFont);
    }
    if (text.equals(msdfFont)) {
      String text2 = map.get("type");
      String text3 = map2.get("type");
      if ("double".equals(text2) && ("bottom".equals(text3) || "top".equals(text3))) {
        return false;
      }
      if (("left".equals(text2) || "right".equals(text2)) && "single".equals(text3)) {
        return false;
      }
    }
    if (text.equals(msdfFont)) {
      for (String text4 : tertiarySTRINGS) {
        if (map.containsKey(text4)
            && map2.containsKey(text4)
            && !map.get(text4).equals(map2.get(text4))) {
          return true;
        }
      }
      for (String text5 : quaternarySTRINGS) {
        if (map.containsKey(text5)
            && map2.containsKey(text5)
            && !map.get(text5).equals(map2.get(text5))) {
          return true;
        }
      }
      return false;
    } else {
      return STRINGSSet.contains(text) || STRINGSSet.contains(msdfFont)
          ? false
          : !primarySTRINGS.contains(text) || !primarySTRINGS.contains(msdfFont);
    }
  }

  public static boolean canStartsWith(String text, String text2) {
    SpawnerProtectModule.ensureInitialized();
    if (!canStartsWith(text)) {
      if (!canStartsWith(text2)) {
        return false;
      }
    }
    return true;
  }

  private static boolean canStartsWith(String text) {
    SpawnerProtectModule.ensureInitialized();
    if (!text.startsWith("minecraft:")) {
      return false;
    }
    String text2 = text.substring("minecraft:".length());
    return secondarySTRINGS.contains(text2)
        || text2.endsWith("_log")
        || text2.endsWith("_wood")
        || text2.endsWith("_ore")
        || text2.equals("crimson_stem")
        || text2.equals("warped_stem")
        || text2.equals("crimson_hyphae")
        || text2.equals("warped_hyphae");
  }
}
