package dev.larp.addon.geode;

import dev.larp.addon.mixin.ChanceAccessor;
import dev.larp.addon.mixin.HeightRangeAccessor;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.lang.reflect.Field;
import java.util.List;
import net.minecraft.registry.BuiltinRegistries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper.WrapperLookup;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
import net.minecraft.util.math.random.CheckedRandom;
import net.minecraft.util.math.random.ChunkRandom;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.math.random.ChunkRandom.RandomProvider;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.dimension.DimensionOptions;
import net.minecraft.world.gen.HeightContext;
import net.minecraft.world.gen.WorldPresets;
import net.minecraft.world.gen.GenerationStep.Feature;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.GeodeCrackConfig;
import net.minecraft.world.gen.feature.GeodeFeatureConfig;
import net.minecraft.world.gen.feature.GeodeLayerThicknessConfig;
import net.minecraft.world.gen.feature.PlacedFeature;
import net.minecraft.world.gen.feature.UndergroundPlacedFeatures;
import net.minecraft.world.gen.feature.util.PlacedFeatureIndexer;
import net.minecraft.world.gen.feature.util.PlacedFeatureIndexer.IndexedFeatures;
import net.minecraft.world.gen.heightprovider.HeightProvider;
import net.minecraft.world.gen.placementmodifier.HeightRangePlacementModifier;
import net.minecraft.world.gen.placementmodifier.PlacementModifier;
import net.minecraft.world.gen.placementmodifier.RarityFilterPlacementModifier;

public final class GeodeSimulator {
   private final long seed;
   private final int index;
   private final int step;
   private final int rarity;
   private final HeightProvider height;
   private final HeightContext heightContext;
   private final GeodeFeatureConfig config;
   private final DoublePerlinNoiseSampler noise;

   private GeodeSimulator(
      long var1, int var3, int var4, int var5, HeightProvider var6, HeightContext var7, GeodeFeatureConfig var8, DoublePerlinNoiseSampler var9
   ) {
      this.seed = var1;
      this.index = var3;
      this.step = var4;
      this.rarity = var5;
      this.height = var6;
      this.heightContext = var7;
      this.config = var8;
      this.noise = var9;
   }

   private static Object read(Object var0, String var1) {
      try {
         Field var11 = var0.getClass().getDeclaredField(var1);
         var11.setAccessible(true);
         return var11.get(var0);
      } catch (ReflectiveOperationException var5) {
         String var21 = var0.getClass().getName();
         String var19 = "cannot read " + var1 + " off " + var21;
         throw new IllegalStateException(var19, var5);
      }
   }

   public static GeodeSimulator build(long var0) {
      WrapperLookup var2 = BuiltinRegistries.createWrapperLookup();
      PlacedFeature var36 = var2.getOrThrow(RegistryKeys.PLACED_FEATURE).getOrThrow(UndergroundPlacedFeatures.AMETHYST_GEODE).value();
      ChunkGenerator var47 = var2.getOrThrow(RegistryKeys.WORLD_PRESET)
         .getOrThrow(WorldPresets.DEFAULT)
         .value()
         .createDimensionsRegistryHolder()
         .dimensions()
         .get(DimensionOptions.OVERWORLD)
         .chunkGenerator();
      List var10000 = PlacedFeatureIndexer.collectIndexedFeatures(
         var47.getBiomeSource().getBiomes().stream().toList(), var0x -> var0x.value().getGenerationSettings().getFeatures(), true
      );
      int var56 = Feature.LOCAL_MODIFICATIONS.ordinal();
      int var61 = ((IndexedFeatures)var10000.get(var56)).indexMapping().applyAsInt(var36);
      if (var61 < 0) {
         throw new IllegalStateException("amethyst geode is not in the LOCAL_MODIFICATIONS feature sort \u2014 index lookup failed");
      } else {
         int var24 = 1;
         HeightProvider var25 = null;

         for (PlacementModifier var87 : var36.placementModifiers()) {
            if (var87 instanceof RarityFilterPlacementModifier) {
               var24 = chanceOf(var87);
            } else if (var87 instanceof HeightRangePlacementModifier) {
               var25 = heightOf(var87);
            }
         }

         if (var25 == null) {
            throw new IllegalStateException("geode has no height range modifier");
         } else {
            HeightLimitView var74 = HeightLimitView.create(-64, 384);
            HeightContext var75 = new HeightContext(var47, var74);
            GeodeFeatureConfig var81 = (GeodeFeatureConfig)var36.feature().value().config();
            CheckedRandom var111 = new CheckedRandom(var0);
            ChunkRandom var121 = new ChunkRandom(var111);
            double[] var113 = new double[]{1.0};
            DoublePerlinNoiseSampler var83 = DoublePerlinNoiseSampler.create(var121, -4, var113);
            return new GeodeSimulator(var0, var61, var56, var24, var25, var75, var81, var83);
         }
      }
   }

   private void generate(Geode var1, ChunkRandom var2, int var3, int var4, int var5) {
      GeodeLayerThicknessConfig var15 = this.config.layerThicknessConfig;
      GeodeCrackConfig var16 = this.config.crackConfig;
      int var66 = this.config.distributionPoints.get(var2);
      double var18 = (double)var66 / this.config.outerWallDistance.getMax();
      double var291 = Math.sqrt(var15.filling);
      double var20 = 1.0 / var291;
      double var298 = Math.sqrt(var15.innerLayer + var18);
      double var22 = 1.0 / var298;
      Math.sqrt(var15.middleLayer + var18);
      double var312 = Math.sqrt(var15.outerLayer + var18);
      double var26 = 1.0 / var312;
      double var317 = var16.baseCrackSize + var2.nextDouble() / 2.0;
      double var462;
      if (var66 > 3) {
         var462 = var18;
      } else {
         var462 = 0.0;
      }

      double var321 = Math.sqrt(var317 + var462);
      double var28 = 1.0 / var321;
      boolean var97;
      if (var2.nextFloat() < var16.generateCrackChance) {
         var97 = true;
      } else {
         var97 = false;
      }

      boolean var30 = var97;
      int[][] var99 = new int[var66][4];

      for (int var32 = 0; var32 < var66; var32++) {
         int var105 = this.config.outerWallDistance.get(var2);
         int var109 = this.config.outerWallDistance.get(var2);
         int var113 = this.config.outerWallDistance.get(var2);
         int var117 = this.config.pointOffset.get(var2);
         int[] var327 = new int[4];
         int var465 = var3 + var105;
         var327[0] = var465;
         int var467 = var4 + var109;
         var327[1] = var467;
         int var469 = var5 + var113;
         var327[2] = var469;
         var327[3] = var117;
         var99[var32] = var327;
      }

      int[][] var605 = null;
      if (var97) {
         int var122 = var2.nextInt(4);
         int var125 = var66 * 2 + 1;
         if (var122 == 0) {
            int[][] var128 = new int[3][];
            int[] var390 = new int[3];
            int var515 = var3 + var125;
            var390[0] = var515;
            int var517 = var4 + 7;
            var390[1] = var517;
            var390[2] = var5;
            var128[0] = var390;
            int[] var392 = new int[3];
            int var520 = var3 + var125;
            var392[0] = var520;
            int var522 = var4 + 5;
            var392[1] = var522;
            var392[2] = var5;
            var128[1] = var392;
            int[] var394 = new int[3];
            int var525 = var3 + var125;
            var394[0] = var525;
            int var527 = var4 + 1;
            var394[1] = var527;
            var394[2] = var5;
            var128[2] = var394;
            var605 = var128;
         } else if (var122 == 1) {
            int[][] var236 = new int[3][];
            int[] var412 = new int[]{var3, 0, 0};
            int var569 = var4 + 7;
            var412[1] = var569;
            int var571 = var5 + var125;
            var412[2] = var571;
            var236[0] = var412;
            int[] var414 = new int[]{var3, 0, 0};
            int var574 = var4 + 5;
            var414[1] = var574;
            int var576 = var5 + var125;
            var414[2] = var576;
            var236[1] = var414;
            int[] var416 = new int[]{var3, 0, 0};
            int var579 = var4 + 1;
            var416[1] = var579;
            int var581 = var5 + var125;
            var416[2] = var581;
            var236[2] = var416;
            var605 = var236;
         } else if (var122 == 2) {
            int[][] var232 = new int[3][];
            int[] var400 = new int[3];
            int var538 = var3 + var125;
            var400[0] = var538;
            int var540 = var4 + 7;
            var400[1] = var540;
            int var542 = var5 + var125;
            var400[2] = var542;
            var232[0] = var400;
            int[] var402 = new int[3];
            int var544 = var3 + var125;
            var402[0] = var544;
            int var546 = var4 + 5;
            var402[1] = var546;
            int var548 = var5 + var125;
            var402[2] = var548;
            var232[1] = var402;
            int[] var404 = new int[3];
            int var550 = var3 + var125;
            var404[0] = var550;
            int var552 = var4 + 1;
            var404[1] = var552;
            int var554 = var5 + var125;
            var404[2] = var554;
            var232[2] = var404;
            var605 = var232;
         } else {
            int[][] var234 = new int[3][];
            int[] var406 = new int[]{var3, 0, 0};
            int var557 = var4 + 7;
            var406[1] = var557;
            var406[2] = var5;
            var234[0] = var406;
            int[] var408 = new int[]{var3, 0, 0};
            int var561 = var4 + 5;
            var408[1] = var561;
            var408[2] = var5;
            var234[1] = var408;
            int[] var410 = new int[]{var3, 0, 0};
            int var565 = var4 + 1;
            var410[1] = var565;
            var410[2] = var5;
            var234[2] = var410;
            var605 = var234;
         }
      }

      double var607 = this.config.noiseMultiplier;
      int var134 = var16.crackPointOffset;
      int var137 = this.config.minGenOffset;
      int var140 = this.config.maxGenOffset;

      for (int var38 = var3 + var137; var38 <= var3 + var140; var38++) {
         for (int var39 = var4 + var137; var39 <= var4 + var140; var39++) {
            for (int var40 = var5 + var137; var40 <= var5 + var140; var40++) {
               double var41 = this.noise.sample(var38, var39, var40) * var607;
               double var43 = 0.0;

               for (int[] var164 : var99) {
                  double var49 = var38 - var164[0];
                  double var52 = var39 - var164[1];
                  double var54 = var40 - var164[2];
                  var43 += MathHelper.inverseSqrt(var49 * var49 + var52 * var52 + var54 * var54 + var164[3]) + var41;
               }

               if (!(var43 < var26) && !(var43 >= var20)) {
                  if (var30) {
                     double var612 = 0.0;

                     for (int[] var212 : var605) {
                        double var619 = var38 - var212[0];
                        double var621 = var39 - var212[1];
                        double var56 = var40 - var212[2];
                        var612 += MathHelper.inverseSqrt(var619 * var619 + var621 * var621 + var56 * var56 + var134) + var41;
                     }

                     if (var612 >= var28) {
                        continue;
                     }
                  }

                  long var614 = BlockPos.asLong(var38, var39, var40);
                  if (var43 >= var22) {
                     var1.amethyst.add(var614);
                  } else {
                     var1.shell.add(var614);
                  }

                  var1.extend(var38, var39, var40);
               }
            }
         }
      }
   }

   private static int chanceOf(PlacementModifier var0) {
      try {
         return ((ChanceAccessor)var0).getChance();
      } catch (ClassCastException var2) {
         return (Integer)read(var0, "chance");
      }
   }

   public Geode simulate(int var1, int var2) {
      int var19 = var1 << 4;
      int var21 = var2 << 4;
      Random var63 = RandomProvider.XOROSHIRO.create(0L);
      ChunkRandom var22 = new ChunkRandom(var63);
      long var51 = this.seed;
      long var53 = var22.setPopulationSeed(var51, var19, var21);
      int var73 = this.index;
      int var77 = this.step;
      var22.setDecoratorSeed(var53, var73, var77);
      float var10000 = var22.nextFloat();
      float var66 = this.rarity;
      if (var10000 >= 1.0F / var66) {
         return null;
      } else {
         int var33 = var22.nextInt(16) + var19;
         int var36 = var22.nextInt(16) + var21;
         int var39 = this.height.get(var22, this.heightContext);
         LongOpenHashSet var9 = new LongOpenHashSet();
         LongOpenHashSet var81 = new LongOpenHashSet();
         Geode var40 = new Geode(var33, var39, var36, var9, var81);
         this.generate(var40, var22, var33, var39, var36);
         return var40.amethyst.isEmpty() && var40.shell.isEmpty() ? null : var40;
      }
   }

   private static HeightProvider heightOf(PlacementModifier var0) {
      try {
         return ((HeightRangeAccessor)var0).getHeight();
      } catch (ClassCastException var2) {
         return (HeightProvider)read(var0, "height");
      }
   }
}
