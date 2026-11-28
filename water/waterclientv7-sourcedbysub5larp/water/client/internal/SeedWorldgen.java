package water.client.internal;

import com.mojang.serialization.Lifecycle;
import java.io.Serializable;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.DynamicRegistryManager.ImmutableImpl;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryBuilder;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper.WrapperLookup;
import net.minecraft.registry.SimpleRegistry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.structure.processor.StructureProcessorLists;
import net.minecraft.util.collection.IndexedIterable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.random.CheckedRandom;
import net.minecraft.util.math.random.ChunkRandom;
import net.minecraft.util.math.random.RandomSeed;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.biome.BuiltinBiomes;
import net.minecraft.world.biome.GenerationSettings;
import net.minecraft.world.biome.source.BiomeAccess;
import net.minecraft.world.biome.source.BiomeCoords;
import net.minecraft.world.biome.source.MultiNoiseBiomeSource;
import net.minecraft.world.biome.source.MultiNoiseBiomeSourceParameterLists;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.PaletteProvider;
import net.minecraft.world.chunk.PalettesFactory;
import net.minecraft.world.chunk.ProtoChunk;
import net.minecraft.world.chunk.UpgradeData;
import net.minecraft.world.gen.GeneratorOptions;
import net.minecraft.world.gen.HeightContext;
import net.minecraft.world.gen.StructureAccessor;
import net.minecraft.world.gen.carver.CarverContext;
import net.minecraft.world.gen.carver.CarvingMask;
import net.minecraft.world.gen.carver.ConfiguredCarver;
import net.minecraft.world.gen.carver.ConfiguredCarvers;
import net.minecraft.world.gen.chunk.AquiferSampler;
import net.minecraft.world.gen.chunk.Blender;
import net.minecraft.world.gen.chunk.ChunkGeneratorSettings;
import net.minecraft.world.gen.chunk.ChunkNoiseSampler;
import net.minecraft.world.gen.chunk.NoiseChunkGenerator;
import net.minecraft.world.gen.densityfunction.DensityFunctions;
import net.minecraft.world.gen.feature.ConfiguredFeatures;
import net.minecraft.world.gen.feature.PlacedFeatures;
import net.minecraft.world.gen.feature.util.PlacedFeatureIndexer;
import net.minecraft.world.gen.noise.BuiltinNoiseParameters;
import net.minecraft.world.gen.noise.NoiseConfig;

@Environment(EnvType.CLIENT)
public final class SeedWorldgen {
  public final long seed;
  final NoiseChunkGenerator noiseChunkGenerator;
  final NoiseConfig noiseConfig;
  final MultiNoiseBiomeSource biomeSource;
  final ChunkGeneratorSettings chunkGeneratorSettings;
  private final List<OrePlacement> orePlacements;
  private final PalettesFactory palettesFactory;
  private final StructureAccessor structureAccessor;
  private final HeightLimitView world = HeightLimitView.create(-64, 384);
  private final long hashSeed;
  private final Map<Long, GenerationSettings> generationSettingssByLong = new ConcurrentHashMap<>();
  private final Map<Long, short[]> longValues = new ConcurrentHashMap<>();
  private final List<RegistryEntry<Biome>> biomes;
  private final Map<RegistryEntry<Biome>, Integer> integersByRegistryEntry =
      new IdentityHashMap<>();
  private final BiomeAccess biomeAccess;
  private static final DynamicRegistryManager registryManager =
      new ImmutableImpl(
          List.of(new SimpleRegistry<>(RegistryKeys.BIOME, Lifecycle.stable()).freeze()));
  private static final Set<RegistryKey<Biome>> BIOMES =
      Set.of(
          BiomeKeys.JUNGLE,
          BiomeKeys.BAMBOO_JUNGLE,
          BiomeKeys.SPARSE_JUNGLE,
          BiomeKeys.OLD_GROWTH_PINE_TAIGA,
          BiomeKeys.OLD_GROWTH_SPRUCE_TAIGA,
          BiomeKeys.MANGROVE_SWAMP);

  private SeedWorldgen(long seed2) {
    StructureBlockClassifier.ensureInitialized();
    this.seed = seed2;
    WrapperLookup wrapperLookup =
        new RegistryBuilder()
            .addRegistry(RegistryKeys.CONFIGURED_CARVER, ConfiguredCarvers::bootstrap)
            .addRegistry(RegistryKeys.PROCESSOR_LIST, StructureProcessorLists::bootstrap)
            .addRegistry(RegistryKeys.CONFIGURED_FEATURE, ConfiguredFeatures::bootstrap)
            .addRegistry(RegistryKeys.PLACED_FEATURE, PlacedFeatures::bootstrap)
            .addRegistry(RegistryKeys.BIOME, BuiltinBiomes::bootstrap)
            .addRegistry(
                RegistryKeys.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST,
                MultiNoiseBiomeSourceParameterLists::bootstrap)
            .addRegistry(RegistryKeys.NOISE_PARAMETERS, BuiltinNoiseParameters::bootstrap)
            .addRegistry(RegistryKeys.DENSITY_FUNCTION, DensityFunctions::bootstrap)
            .addRegistry(RegistryKeys.CHUNK_GENERATOR_SETTINGS, ChunkGeneratorSettings::bootstrap)
            .createWrapperLookup(DynamicRegistryManager.of(Registries.REGISTRIES));
    var orThrow =
        wrapperLookup
            .getOrThrow(RegistryKeys.CHUNK_GENERATOR_SETTINGS)
            .getOrThrow(ChunkGeneratorSettings.OVERWORLD);
    this.chunkGeneratorSettings = orThrow.value();
    this.noiseConfig =
        NoiseConfig.create(
            this.chunkGeneratorSettings,
            wrapperLookup.getOrThrow(RegistryKeys.NOISE_PARAMETERS),
            seed2);
    var orThrow2 =
        wrapperLookup
            .getOrThrow(RegistryKeys.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST)
            .getOrThrow(MultiNoiseBiomeSourceParameterLists.OVERWORLD);
    this.biomeSource = MultiNoiseBiomeSource.create(orThrow2);
    this.noiseChunkGenerator = new NoiseChunkGenerator(this.biomeSource, orThrow);
    var biomes2 = List.copyOf(this.biomeSource.getBiomes());
    var list =
        PlacedFeatureIndexer.collectIndexedFeatures(
            biomes2,
            registryEntry ->
                this.noiseChunkGenerator.getGenerationSettings(registryEntry).getFeatures(),
            true);
    IdentityHashMap identityHashMap = new IdentityHashMap();
    wrapperLookup
        .getOrThrow(RegistryKeys.PLACED_FEATURE)
        .streamEntries()
        .forEach(
            reference ->
                identityHashMap.put(
                    reference.value(), reference.registryKey().getValue().getPath()));
    NoiseChunkGenerator noiseChunkGenerator2 = this.noiseChunkGenerator;
    Function function = value2 -> identityHashMap.getOrDefault(value2, "?");
    this.orePlacements = OrePlacement.copyOf(list, biomes2, noiseChunkGenerator2, function);
    var orThrow3 = wrapperLookup.getOrThrow(RegistryKeys.BIOME).getOrThrow(BiomeKeys.PLAINS);
    ArrayList val$list = new ArrayList(biomes2);
    if (!val$list.contains(orThrow3)) {
      val$list.add(orThrow3);
    }
    this.biomes = List.copyOf(val$list);
    for (int index = 0; index < this.biomes.size(); index++) {
      this.integersByRegistryEntry.put(this.biomes.get(index), index);
    }
    var blockStatesStrategy = PaletteProvider.forBlockStates(Block.STATE_IDS);
    BlockState defaultState = Blocks.AIR.getDefaultState();
    this.palettesFactory =
        new PalettesFactory(
            blockStatesStrategy,
            defaultState,
            null,
            PaletteProvider.forBiomes(computeIndexedIterable(val$list)),
            orThrow3,
            null);
    HeightLimitView world2 = this.world;
    PalettesFactory palettesFactory2 = this.palettesFactory;
    this.structureAccessor =
        new StructureAccessor(
            emptyLevel(palettesFactory2, world2), new GeneratorOptions(seed2, false, false), null);
    this.hashSeed = BiomeAccess.hashSeed(seed2);
    this.biomeAccess = new BiomeAccess(this::computeEntries, this.hashSeed);
  }

  public static SeedWorldgen computeSeedWorldgen(long seed2) {
    return new SeedWorldgen(seed2);
  }

  public List<OrePlacement> getOrePlacements() {
    return this.orePlacements;
  }

  public int isPresent(int intValue, int intValue2) {
    StructureBlockClassifier.ensureInitialized();
    for (int index = -1; index <= 1; index++) {
      for (int index2 = -1; index2 <= 1; index2++) {
        int intValue3 = (intValue + index << 4) + 8;
        int intValue4 = (intValue2 + index2 << 4) + 8;
        for (byte byteValue = 60; byteValue <= 130; byteValue += 10) {
          if (this.getBiome(intValue3, byteValue, intValue4)
              .getKey()
              .filter(BIOMES::contains)
              .isPresent()) {
            return SurfaceAllowance.primaryCOUNT;
          }
        }
      }
    }
    return SurfaceAllowance.COUNT;
  }

  public RegistryEntry<Biome> getBiome(int intValue, int intValue2, int intValue3) {
    return this.biomeAccess.getBiome(new BlockPos(intValue, intValue2, intValue3));
  }

  RegistryEntry<Biome> computeEntries(int biomeCoord, int intValue, int biomeCoord2) {
    int intValue2 = Math.max(-16, Math.min(intValue, 79));
    int intValue3 = BiomeCoords.toChunk(biomeCoord);
    int intValue4 = BiomeCoords.toChunk(biomeCoord2);
    short[] posForLongValues = this.getPosForLongValues(intValue3, intValue4);
    return this.biomes.get(
        posForLongValues[((intValue2 - -16) * 4 + (biomeCoord2 & 3)) * 4 + (biomeCoord & 3)]);
  }

  private short[] getPosForLongValues(int chunkX, int chunkZ) {
    long longValue = ChunkPos.toLong(chunkX, chunkZ);
    StructureBlockClassifier.ensureInitialized();
    short[] shortValues = this.longValues.get(longValue);
    if (shortValues != null) {
      return shortValues;
    }
    ProtoChunk chunk =
        new ProtoChunk(
            new ChunkPos(chunkX, chunkZ),
            UpgradeData.NO_UPGRADE_DATA,
            this.world,
            this.palettesFactory,
            null);
    return this.getPos(chunk);
  }

  private short[] getPos(ProtoChunk chunk) {
    this.noiseChunkGenerator
        .populateBiomes(this.noiseConfig, Blender.getNoBlending(), this.structureAccessor, chunk)
        .join();
    StructureBlockClassifier.ensureInitialized();
    chunk.setStatus(ChunkStatus.BIOMES);
    int intValue = BiomeCoords.fromBlock(chunk.getPos().getStartX());
    int intValue2 = BiomeCoords.fromBlock(chunk.getPos().getStartZ());
    short[] shortValues = new short[1536];
    for (int index = 0; index < 96; index++) {
      for (int index2 = 0; index2 < 4; index2++) {
        for (int index3 = 0; index3 < 4; index3++) {
          Integer intValue3 =
              this.integersByRegistryEntry.get(
                  chunk.getBiomeForNoiseGen(intValue + index3, -16 + index, intValue2 + index2));
          shortValues[(index * 4 + index2) * 4 + index3] =
              (short) (intValue3 == null ? 0 : intValue3);
        }
      }
    }
    if (this.longValues.size() > 4096) {
      this.longValues.clear();
    }
    this.longValues.put(chunk.getPos().toLong(), shortValues);
    return shortValues;
  }

  public ProtoChunk getStatus(int x, int z) {
    ProtoChunk chunk =
        new ProtoChunk(
            new ChunkPos(x, z),
            UpgradeData.NO_UPGRADE_DATA,
            this.world,
            this.palettesFactory,
            null);
    this.getPos(chunk);
    this.noiseChunkGenerator
        .populateNoise(Blender.getNoBlending(), this.noiseConfig, this.structureAccessor, chunk)
        .join();
    chunk.setStatus(ChunkStatus.NOISE);
    this.noiseChunkGenerator.buildSurface(
        chunk,
        new HeightContext(this.noiseChunkGenerator, chunk),
        this.noiseConfig,
        this.structureAccessor,
        this.biomeAccess,
        null,
        Blender.getNoBlending());
    chunk.setStatus(ChunkStatus.SURFACE);
    this.carve(chunk);
    chunk.setStatus(ChunkStatus.CARVERS);
    return chunk;
  }

  public PredictedTerrainChunk getPos(int x, int z) {
    return PredictedTerrainChunk.getPos(this.getStatus(x, z));
  }

  void carve(ProtoChunk chunk) {
    StructureBlockClassifier.ensureInitialized();
    if (this.generationSettingssByLong.size() > 65536) {
      this.generationSettingssByLong.clear();
    }
    BiomeAccess biomeAccess2 =
        new BiomeAccess(
            (x, y, z) ->
                this.biomeSource.getBiome(x, y, z, this.noiseConfig.getMultiNoiseSampler()),
            this.hashSeed);
    ChunkRandom random = new ChunkRandom(new CheckedRandom(RandomSeed.getSeed()));
    ChunkPos pos = chunk.getPos();
    ChunkNoiseSampler orCreateChunkNoiseSampler =
        chunk.getOrCreateChunkNoiseSampler(
            chunk2 -> {
              throw new IllegalStateException("carving before the noise fill");
            });
    AquiferSampler aquiferSampler = orCreateChunkNoiseSampler.getAquiferSampler();
    CarverContext context =
        new CarverContext(
            this.noiseChunkGenerator,
            registryManager,
            chunk.getHeightLimitView(),
            orCreateChunkNoiseSampler,
            this.noiseConfig,
            this.chunkGeneratorSettings.surfaceRule());
    CarvingMask orCreateCarvingMask = chunk.getOrCreateCarvingMask();
    for (int index = -8; index <= 8; index++) {
      for (int index2 = -8; index2 <= 8; index2++) {
        ChunkPos pos2 = new ChunkPos(pos.x + index, pos.z + index2);
        GenerationSettings ifAbsent =
            this.generationSettingssByLong.computeIfAbsent(
                pos2.toLong(),
                longValue ->
                    this.noiseChunkGenerator.getGenerationSettings(
                        this.biomeSource.getBiome(
                            BiomeCoords.fromBlock(pos2.getStartX()),
                            0,
                            BiomeCoords.fromBlock(pos2.getStartZ()),
                            this.noiseConfig.getMultiNoiseSampler())));
        int index3 = 0;
        for (RegistryEntry registryEntry : ifAbsent.getCarversForStep()) {
          random.setCarverSeed(this.seed + index3, pos2.x, pos2.z);
          if (((ConfiguredCarver) registryEntry.value()).shouldCarve(random)) {
            ((ConfiguredCarver<?>) registryEntry.value())
                .carve(
                    context,
                    chunk,
                    biomeAccess2::getBiome,
                    random,
                    aquiferSampler,
                    pos2,
                    orCreateCarvingMask);
          }
          index3++;
        }
      }
    }
  }

  private static IndexedIterable computeIndexedIterable(final List val$list) {
    final IdentityHashMap identityHashMap = new IdentityHashMap();
    StructureBlockClassifier.ensureInitialized();
    for (int index = 0; index < val$list.size(); index++) {
      identityHashMap.put((RegistryEntry) val$list.get(index), index);
    }
    return new IndexedIterable<RegistryEntry<Biome>>() {
      public int getRawId(RegistryEntry<Biome> registryEntry) {
        StructureBlockClassifier.ensureInitialized();
        Integer intValue = (Integer) identityHashMap.get(registryEntry);
        return intValue == null ? -1 : intValue;
      }

      public RegistryEntry<Biome> get(int intValue2) {
        StructureBlockClassifier.ensureInitialized();
        return intValue2 >= 0 && intValue2 < val$list.size()
            ? (RegistryEntry) val$list.get(intValue2)
            : null;
      }

      @Override
      public int size() {
        return val$list.size();
      }

      @Override
      public Iterator<RegistryEntry<Biome>> iterator() {
        return val$list.iterator();
      }
    };
  }

  private static WorldAccess emptyLevel(PalettesFactory palettesFactory2, HeightLimitView world2) {
    ProtoChunk protoChunk =
        new ProtoChunk(
            new ChunkPos(0, 0), UpgradeData.NO_UPGRADE_DATA, world2, palettesFactory2, null);
    InvocationHandler invocationHandler =
        (value2, method, valueArray) -> {
          StructureBlockClassifier.ensureInitialized();
          if (method.getDeclaringClass() == Object.class) {
            Serializable serializable;
            switch (method.getName()) {
              case "equals":
                serializable = value2 == valueArray[0];
                break;
              case "hashCode":
                serializable = System.identityHashCode(value2);
                break;
              default:
                serializable = "SeedWorldgen.emptyLevel";
            }
            return serializable;
          } else if (Chunk.class.isAssignableFrom(method.getReturnType())
              && method.getParameterCount() == 4) {
            return protoChunk;
          } else if (method.isDefault()) {
            return InvocationHandler.invokeDefault(value2, method, valueArray);
          } else {
            throw new UnsupportedOperationException("structure-free level: " + method);
          }
        };
    return (WorldAccess)
        Proxy.newProxyInstance(
            WorldAccess.class.getClassLoader(), new Class[] {WorldAccess.class}, invocationHandler);
  }
}
