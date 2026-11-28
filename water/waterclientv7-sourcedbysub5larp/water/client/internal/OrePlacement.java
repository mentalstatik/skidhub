package water.client.internal;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.structure.rule.RuleTest;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.OreFeatureConfig;
import net.minecraft.world.gen.feature.OreFeatureConfig.Target;
import net.minecraft.world.gen.feature.PlacedFeature;
import net.minecraft.world.gen.feature.util.PlacedFeatureIndexer.IndexedFeatures;
import net.minecraft.world.gen.placementmodifier.PlacementModifier;

@Environment(EnvType.CLIENT)
public record OrePlacement(
    String id,
    int step,
    int index,
    int order,
    int countMin,
    int countMax,
    int rarity,
    boolean trapezoid,
    int yMin,
    int yMax,
    int plateau,
    int size,
    float discard,
    byte kind,
    Set<RegistryEntry<Biome>> biomes) {
  private static final int[] COUNT_ARRAY;

  public int reach() {
    return MathHelper.ceil((this.size / 16.0F * 2.0F + 1.0F) / 2.0F);
  }

  public int halfWidth() {
    return MathHelper.ceil(this.size / 8.0F) + this.reach();
  }

  public boolean drawsOnTerrain() {
    StructureBlockClassifier.ensureInitialized();
    return this.discard > 0.0F && this.discard < 1.0F;
  }

  int sampleCount(WorldgenRandom worldgenRandom) {
    StructureBlockClassifier.ensureInitialized();
    if (this.rarity > 0) {
      return worldgenRandom.nextFloat() < 1.0F / this.rarity ? 1 : 0;
    } else {
      return this.countMin == this.countMax
          ? this.countMin
          : worldgenRandom.nextIntInclusive(this.countMin, this.countMax);
    }
  }

  int sampleY(WorldgenRandom worldgenRandom) {
    StructureBlockClassifier.ensureInitialized();
    if (this.yMin > this.yMax) {
      return this.yMin;
    }
    if (!this.trapezoid) {
      return worldgenRandom.nextIntInclusive(this.yMin, this.yMax);
    }
    int intValue = this.yMax - this.yMin;
    if (this.plateau >= intValue) {
      return worldgenRandom.nextIntInclusive(this.yMin, this.yMax);
    }
    int yMax2 = (intValue - this.plateau) / 2;
    return this.yMin
        + worldgenRandom.nextIntInclusive(0, (intValue - yMax2))
        + worldgenRandom.nextIntInclusive(0, yMax2);
  }

  boolean inBiome(RegistryEntry<Biome> registryEntry) {
    StructureBlockClassifier.ensureInitialized();
    return this.biomes == null || this.biomes.contains(registryEntry);
  }

  @Override
  public String toString() {
    return this.id + "(" + this.step + ":" + this.index + ")";
  }

  static List<OrePlacement> copyOf(
      List<IndexedFeatures> list,
      List<RegistryEntry<Biome>> list2,
      ChunkGenerator chunkGenerator,
      Function<PlacedFeature, String> function) {
    addAll();
    StructureBlockClassifier.ensureInitialized();
    ArrayList arrayList = new ArrayList();
    for (int step2 : COUNT_ARRAY) {
      if (step2 < list.size()) {
        var list3 = list.get(step2).features();
        for (int index2 = 0; index2 < list3.size(); index2++) {
          PlacedFeature feature = list3.get(index2);
          ConfiguredFeature configuredFeature = feature.feature().value();
          if (configuredFeature.feature() == Feature.ORE) {
            OreFeatureConfig oreFeatureConfig = (OreFeatureConfig) configuredFeature.config();
            String id2 = function.apply(feature);
            Set set = Collections.newSetFromMap(new IdentityHashMap());
            for (RegistryEntry biomeEntry : list2) {
              if (chunkGenerator.getGenerationSettings(biomeEntry).isFeatureAllowed(feature)) {
                set.add(biomeEntry);
              }
            }
            int size2 = arrayList.size();
            Set biomes2 = set.size() == list2.size() ? null : Set.copyOf(set);
            arrayList.add(
                getAsJsonObject(id2, step2, index2, size2, feature, oreFeatureConfig, biomes2));
          }
        }
      }
    }
    return List.copyOf(arrayList);
  }

  private static OrePlacement getAsJsonObject(
      String id2,
      int step2,
      int index2,
      int order2,
      PlacedFeature placedFeature,
      OreFeatureConfig oreFeatureConfig,
      Set<RegistryEntry<Biome>> biomes2) {
    StructureBlockClassifier.ensureInitialized();
    var list = placedFeature.placementModifiers();
    if (list.size() != 4) {
      throw computeIllegalStateException(id2, "placement " + list.size() + " modifiers");
    }
    JsonObject jsonObject = getAsJsonObject(id2, list.get(0));
    int rarity2 = 0;
    int countMin2;
    int countMax2;
    switch (computeString(jsonObject)) {
      case "minecraft:count":
        JsonElement jsonElement = jsonObject.get("count");
        if (jsonElement.isJsonPrimitive()) {
          countMin2 = countMax2 = jsonElement.getAsInt();
        } else {
          JsonObject asJsonObject = jsonElement.getAsJsonObject();
          if (!computeString(asJsonObject).equals("minecraft:uniform")) {
            throw computeIllegalStateException(id2, "count " + asJsonObject);
          }
          countMin2 = asJsonObject.get("min_inclusive").getAsInt();
          countMax2 = asJsonObject.get("max_inclusive").getAsInt();
        }
        break;
      case "minecraft:rarity_filter":
        countMax2 = 1;
        countMin2 = 1;
        rarity2 = jsonObject.get("chance").getAsInt();
        break;
      default:
        throw computeIllegalStateException(id2, "first modifier " + jsonObject);
    }
    if (!computeString(getAsJsonObject(id2, list.get(1))).equals("minecraft:in_square")) {
      throw computeIllegalStateException(id2, "second modifier");
    }
    JsonObject jsonObject2 = getAsJsonObject(id2, list.get(2));
    if (!computeString(jsonObject2).equals("minecraft:height_range")) {
      throw computeIllegalStateException(id2, "third modifier");
    }
    if (!computeString(getAsJsonObject(id2, list.get(3))).equals("minecraft:biome")) {
      throw computeIllegalStateException(id2, "fourth modifier");
    }
    JsonObject asJsonObject2 = jsonObject2.getAsJsonObject("height");
    boolean flag;
    switch (computeString(asJsonObject2)) {
      case "minecraft:uniform":
        flag = false;
        break;
      case "minecraft:trapezoid":
        flag = true;
        break;
      default:
        throw computeIllegalStateException(id2, "height " + asJsonObject2);
    }
    int plateau2 = asJsonObject2.has("plateau") ? asJsonObject2.get("plateau").getAsInt() : 0;
    JsonObject asJsonObject3 = asJsonObject2.getAsJsonObject("min_inclusive");
    int yMin2 = has(id2, asJsonObject3);
    JsonObject asJsonObject4 = asJsonObject2.getAsJsonObject("max_inclusive");
    int yMax2 = has(id2, asJsonObject4);
    return new OrePlacement(
        id2,
        step2,
        index2,
        order2,
        countMin2,
        countMax2,
        rarity2,
        flag,
        yMin2,
        yMax2,
        plateau2,
        oreFeatureConfig.size,
        oreFeatureConfig.discardOnAirChance,
        getOrThrow(id2, oreFeatureConfig),
        biomes2);
  }

  private static int has(String text, JsonObject root) {
    StructureBlockClassifier.ensureInitialized();
    if (root.has("absolute")) {
      return root.get("absolute").getAsInt();
    } else if (root.has("above_bottom")) {
      return -64 + root.get("above_bottom").getAsInt();
    } else if (root.has("below_top")) {
      return 319 - root.get("below_top").getAsInt();
    } else {
      throw computeIllegalStateException(text, "anchor " + root);
    }
  }

  private static byte getOrThrow(String text, OreFeatureConfig oreFeatureConfig) {
    HashSet hashSet = new HashSet();
    StructureBlockClassifier.ensureInitialized();
    byte byteValue = -1;
    for (Target target : oreFeatureConfig.targets) {
      JsonObject asJsonObject =
          RuleTest.TYPE_CODEC
              .encodeStart(JsonOps.INSTANCE, target.target)
              .getOrThrow()
              .getAsJsonObject();
      if (!asJsonObject.get("predicate_type").getAsString().equals("minecraft:tag_match")) {
        throw computeIllegalStateException(text, "target " + asJsonObject);
      }
      hashSet.add(asJsonObject.get("tag").getAsString());
      byte air = OreBlobKinds.isAir(target.state);
      if (air == 12 || air == 0 || byteValue != -1 && byteValue != air) {
        throw computeIllegalStateException(text, "writes " + target.state);
      }
      byteValue = air;
    }
    boolean flag =
        hashSet.equals(Set.of("minecraft:base_stone_overworld"))
            || hashSet.equals(
                Set.of("minecraft:stone_ore_replaceables", "minecraft:deepslate_ore_replaceables"));
    if (flag && byteValue != -1) {
      return byteValue;
    } else {
      throw computeIllegalStateException(text, "targets " + hashSet);
    }
  }

  static void addAll() {
    addAll(
        BlockTags.BASE_STONE_OVERWORLD,
        Blocks.STONE,
        Blocks.GRANITE,
        Blocks.DIORITE,
        Blocks.ANDESITE,
        Blocks.TUFF,
        Blocks.DEEPSLATE);
    addAll(
        BlockTags.STONE_ORE_REPLACEABLES,
        Blocks.STONE,
        Blocks.GRANITE,
        Blocks.DIORITE,
        Blocks.ANDESITE);
    addAll(BlockTags.DEEPSLATE_ORE_REPLACEABLES, Blocks.DEEPSLATE, Blocks.TUFF);
  }

  private static void addAll(TagKey<Block> root, Block... blockArray) {
    Set set = Collections.newSetFromMap(new IdentityHashMap());
    Collections.addAll(set, blockArray);
    Set set2 = Collections.newSetFromMap(new IdentityHashMap());
    StructureBlockClassifier.ensureInitialized();
    for (RegistryEntry registryEntry : Registries.BLOCK.iterateEntries(root)) {
      set2.add((Block) registryEntry.value());
    }
    if (!set2.equals(set)) {
      throw new IllegalStateException("block tag " + root + " is not vanilla's: " + set2);
    }
  }

  private static JsonObject getAsJsonObject(String text, PlacementModifier root) {
    try {
      return PlacementModifier.CODEC
          .encodeStart(JsonOps.INSTANCE, root)
          .getOrThrow()
          .getAsJsonObject();
    } catch (RuntimeException failure) {
      throw computeIllegalStateException(text, "modifier " + root + ": " + failure.getMessage());
    }
  }

  private static String computeString(JsonObject jsonObject) {
    StructureBlockClassifier.ensureInitialized();
    JsonElement jsonElement = jsonObject.get("type");
    return jsonElement == null ? "" : jsonElement.getAsString();
  }

  private static IllegalStateException computeIllegalStateException(String text, String text2) {
    return new IllegalStateException(
        "feature " + text + " is not placed like a vanilla ore: " + text2);
  }

  static {
    int[] intValues;
    int[] COUNT_ARRAY2 = intValues = new int[2];
    intValues[0] = net.minecraft.world.gen.GenerationStep.Feature.UNDERGROUND_ORES.ordinal();
    COUNT_ARRAY2[1] =
        net.minecraft.world.gen.GenerationStep.Feature.UNDERGROUND_DECORATION.ordinal();
    COUNT_ARRAY = COUNT_ARRAY2;
  }
}
