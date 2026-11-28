package water.client.module.features;

import dev.wateroffline.OfflineSupport;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.awt.Color;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import water.client.internal.ChunkAlertRenderer;
import water.client.internal.ChunkFinderHud;
import water.client.internal.ChunkScoreFlags;
import water.client.internal.HudMarkers;
import water.client.internal.ModeSetting;
import water.client.internal.NativeChunkScanner;
import water.client.internal.RemoteScanBridge;
import water.client.internal.ScannerAlertSounds;
import water.client.internal.ScannerBudget;
import water.client.internal.ScannerWorldChecks;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class OGChunkFinderModule extends FeatureModule {
  private final SettingValue<Integer> sensSetting = new SettingValue<>("Sens", 0, 0, 3);
  private final ModeSetting detectionSetting =
      new ModeSetting("Detection", "Aggressive", "Smart", "Calm", "Aggressive");
  private final SettingValue<Boolean> soundSetting = new SettingValue<>("Sound", true);
  private boolean enabled;
  private int count;
  private long updatedAtNanos;
  private final SettingValue<Integer> onixScanSetting;
  private final SettingValue<Color> chunkColorSetting;
  private final SettingValue<Integer> chunkAlphaSetting;
  private final SettingValue<Boolean> tracersSetting;
  private final ChunkAlertRenderer chunkAlertRenderer;
  private static final OGChunkFinderModule.ChunkStack CHUNK_STACK =
      new OGChunkFinderModule.ChunkStack(0L, 0, new long[0]);
  private final Long2ObjectOpenHashMap<OGChunkFinderModule.ChunkStack> long2ObjectOpenHashMap;
  private final LongArrayFIFOQueue longArrayFifoQueue;
  private final LongOpenHashSet longOpenHashSet;
  private final LongOpenHashSet primaryLongOpenHashSet;
  private long timestamp;
  private int primaryCount;
  private final List<OGChunkFinderModule.ChunkStack> chunkStacks;
  private final Long2IntOpenHashMap long2IntOpenHashMap;
  private int secondaryCount;
  private LongOpenHashSet secondaryLongOpenHashSet;
  private ClientWorld clientWorld;
  private boolean primaryEnabled;
  private OGChunkFinderModule.StackBounds stackBounds;
  private WeakReference<ClientPlayNetworkHandler> weakReference;
  private boolean secondaryEnabled;
  private boolean tertiaryEnabled;
  private final LongOpenHashSet tertiaryLongOpenHashSet;

  public OGChunkFinderModule() {
    super("OGChunkFinder", FeatureCategory.DONUT);
    this.enabled = true;
    this.onixScanSetting = new SettingValue<>("Onix Scan", 0, 0, 16);
    this.chunkColorSetting = new SettingValue<>("Chunk Color", new Color(1686175488, true));
    this.chunkAlphaSetting = new SettingValue<>("Chunk Alpha", 100, 0, 255);
    this.tracersSetting = new SettingValue<>("Tracers", false);
    this.chunkAlertRenderer = new ChunkAlertRenderer();
    this.long2ObjectOpenHashMap = new Long2ObjectOpenHashMap<>();
    this.longArrayFifoQueue = new LongArrayFIFOQueue();
    this.longOpenHashSet = new LongOpenHashSet();
    this.primaryLongOpenHashSet = new LongOpenHashSet();
    SpawnerProtectModule.ensureInitialized();
    this.timestamp = Long.MIN_VALUE;
    this.chunkStacks = new ArrayList<>();
    this.long2IntOpenHashMap = new Long2IntOpenHashMap();
    this.secondaryLongOpenHashSet = new LongOpenHashSet();
    this.weakReference = new WeakReference(null);
    this.tertiaryLongOpenHashSet = new LongOpenHashSet();
    this.addSetting(this.tracersSetting);
  }

  @Override
  public void onEnable() {
    OfflineSupport.notifyUnavailable(this.getName());
  }

  @Override
  public void onDisable() {
    Object value2 = null;
    ClientWorld clientWorld2 = (ClientWorld) value2;
    this.clear(clientWorld2);
    this.chunkAlertRenderer.close();
    ChunkFinderHud.resetObject();
  }

  private void clear(ClientWorld clientWorld2) {
    RemoteScanBridge.initializeForRemoteScanBridge();
    this.chunkAlertRenderer.clear();
    this.long2ObjectOpenHashMap.clear();
    this.long2IntOpenHashMap.clear();
    SpawnerProtectModule.ensureInitialized();
    int value2 = this.onixScanSetting.getValue();
    this.secondaryCount = value2;
    this.longArrayFifoQueue.clear();
    this.longOpenHashSet.clear();
    this.primaryLongOpenHashSet.clear();
    this.timestamp = Long.MIN_VALUE;
    this.primaryCount = 0;
    this.chunkStacks.clear();
    this.secondaryLongOpenHashSet = new LongOpenHashSet();
    this.enabled = true;
    this.count = 0;
    this.updatedAtNanos = 0L;
    this.clientWorld = clientWorld2;
    this.primaryEnabled =
        (clientWorld2 != null
            && clientWorld2.getRegistryKey() != World.NETHER
            && clientWorld2.getRegistryKey() != World.END);
    if (this.primaryEnabled) {
      ClientPlayNetworkHandler networkHandler = MinecraftClient.getInstance().getNetworkHandler();
      if (networkHandler != this.weakReference.get()) {
        this.weakReference = new WeakReference<>(networkHandler);
        this.secondaryEnabled = true;
        this.tertiaryLongOpenHashSet.clear();
      }
      this.stackBounds = this.getBottomY(clientWorld2);
      this.getViewDistance(clientWorld2);
    }
  }

  private OGChunkFinderModule.StackBounds getBottomY(ClientWorld clientWorld2) {
    int minY2 = Math.max(0, clientWorld2.getBottomY());
    int maxY2 = Math.min(32, clientWorld2.getTopYInclusive());
    return new OGChunkFinderModule.StackBounds(
        minY2, maxY2, Math.min(5, 2 + this.sensSetting.getValue()));
  }

  private void getViewDistance(ClientWorld clientWorld2) {
    Object value2 = null;
    LongOpenHashSet longOpenHashSet2 = (LongOpenHashSet) value2;
    this.getViewDistance(clientWorld2, longOpenHashSet2);
  }

  private void getViewDistance(ClientWorld clientWorld2, LongOpenHashSet longOpenHashSet2) {
    SpawnerProtectModule.ensureInitialized();
    MinecraftClient instance2 = MinecraftClient.getInstance();
    if (instance2.player != null) {
      int intValue = instance2.options.getViewDistance().getValue() + 1;
      ChunkPos chunkPos = instance2.player.getChunkPos();
      for (int index = 0; index <= intValue; index++) {
        for (int index2 = -index; index2 <= index; index2++) {
          for (int index3 = -index; index3 <= index; index3++) {
            if (Math.max(Math.abs(index2), Math.abs(index3)) == index) {
              int chunkX = chunkPos.x + index2;
              int chunkZ = chunkPos.z + index3;
              if (ScannerWorldChecks.isChunkLoaded(clientWorld2, chunkX, chunkZ)) {
                if (!this.primaryLongOpenHashSet.contains(ChunkPos.toLong(chunkX, chunkZ))
                    || longOpenHashSet2 != null
                        && longOpenHashSet2.contains(ChunkPos.toLong(chunkX, chunkZ))) {
                  long x = ChunkPos.toLong(chunkX, chunkZ);
                  this.enqueue(x);
                }
              }
            }
          }
        }
      }
    }
  }

  private void enqueue(long x) {
    SpawnerProtectModule.ensureInitialized();
    if (this.primaryEnabled) {
      if (this.longOpenHashSet.add(x)) {
        this.longArrayFifoQueue.enqueue(x);
      }
    }
  }

  private void getChunkX(Packet packet) {
    SpawnerProtectModule.ensureInitialized();
    if (packet instanceof ChunkDataS2CPacket chunkDataS2CPacket) {
      long x = ChunkPos.toLong(chunkDataS2CPacket.getChunkX(), chunkDataS2CPacket.getChunkZ());
      OGChunkFinderModule ogChunkFinderModule = this;
      this.enqueue(x);
      for (int index = -1; index <= 1; index++) {
        for (int index2 = -1; index2 <= 1; index2++) {
          if (index != 0 || index2 != 0) {
            long x2 =
                ChunkPos.toLong(
                    chunkDataS2CPacket.getChunkX() + index,
                    chunkDataS2CPacket.getChunkZ() + index2);
            ogChunkFinderModule = this;
            this.enqueue(x2);
          }
        }
      }
    }
  }

  private void getY(BlockPos blockPos, BlockState blockState, BlockState blockState2) {
    SpawnerProtectModule.ensureInitialized();
    if (this.primaryEnabled && blockPos != null) {
      int y = blockPos.getY();
      if (y >= this.stackBounds.minY() - 1) {
        if (y <= this.stackBounds.maxY() + 1) {
          if (!canBlock(blockState)) {
            if (!canBlock(blockState2)) {
              return;
            }
          }
          int x = blockPos.getX();
          int z = blockPos.getZ();
          for (int index = x - 2 >> 4; index <= x + 1 >> 4; index++) {
            for (int index2 = z - 2 >> 4; index2 <= z + 2 >> 4; index2++) {
              long x2 = ChunkPos.toLong(index, index2);
              this.enqueue(x2);
            }
          }
        }
      }
    }
  }

  @Override
  public void onTick() {
    SpawnerProtectModule.ensureInitialized();
    ClientWorld world = MinecraftClient.getInstance().world;
    if (world != this.clientWorld) {
      this.clear(world);
    }
    if (this.primaryEnabled) {
      ClientPlayerEntity player = MinecraftClient.getInstance().player;
      if (player != null) {
        long timestamp2 = player.getChunkPos().toLong();
        if (timestamp2 != this.timestamp || ++this.primaryCount >= 20) {
          this.timestamp = timestamp2;
          this.primaryCount = 0;
          this.refreshLoaded(world);
        }
      }
      OGChunkFinderModule.StackBounds bottomY = this.getBottomY(world);
      if (!bottomY.equals(this.stackBounds)) {
        RemoteScanBridge.initializeForRemoteScanBridge();
        this.primaryLongOpenHashSet.clear();
        this.stackBounds = bottomY;
        this.enabled = true;
        this.getViewDistance(world);
      }
      int value2 = this.onixScanSetting.getValue();
      if (value2 != this.secondaryCount) {
        this.secondaryCount = value2;
        this.enabled = true;
        this.long2IntOpenHashMap.clear();
        var objectIterator = this.long2ObjectOpenHashMap.long2ObjectEntrySet().fastIterator();
        while (objectIterator.hasNext()) {
          Entry entry = (Entry) objectIterator.next();
          OGChunkFinderModule.ChunkStack chunkStack =
              (OGChunkFinderModule.ChunkStack) entry.getValue();
          long longKey = entry.getLongKey();
          this.getPackedX(longKey, chunkStack, 1);
        }
      }
      long longValue = System.nanoTime() + 1000000L;
      int index = 0;
      while (true) {
        long pos2;
        OGChunkFinderModule.ChunkStack chunkStack2;
        while (true) {
          if (!ChunkScoreFlags.canCountArray(2)
              || this.longArrayFifoQueue.isEmpty()
              || index++ >= Math.min(2, ScannerBudget.getCOUNT())
              || System.nanoTime() >= longValue) {
            if (this.enabled || ++this.count >= 20) {
              try {
                LongOpenHashSet secondaryLongOpenHashSet2 = this.secondaryLongOpenHashSet;
                this.secondaryLongOpenHashSet = this.getLongOpenHashSet(world);
                this.enabled = false;
                this.count = 0;
                this.getSoundManager(secondaryLongOpenHashSet2);
              } catch (RemoteScanBridge.ScanUnavailableException failure) {
              }
            }
            this.chunkStacks.clear();
            return;
          }
          pos2 = this.longArrayFifoQueue.dequeueLong();
          this.longOpenHashSet.remove(pos2);
          int packedX = ChunkPos.getPackedX(pos2);
          int packedZ = ChunkPos.getPackedZ(pos2);
          if (ScannerWorldChecks.isChunkLoaded(world, packedX, packedZ)) {
            try {
              chunkStack2 = this.getTimestampArray(bottomY);
              break;
            } catch (RemoteScanBridge.ScanUnavailableException failure2) {
              this.longArrayFifoQueue.enqueue(pos2);
              this.longOpenHashSet.add(pos2);
            }
          }
        }
        if (this.tertiaryEnabled) {
          this.clear(pos2);
        }
        if (chunkStack2 != CHUNK_STACK) {
          this.primaryLongOpenHashSet.add(pos2);
          OGChunkFinderModule.ChunkStack chunkStack3 = this.long2ObjectOpenHashMap.get(pos2);
          if (chunkStack2 == null
              ? chunkStack3 != null
              : chunkStack3 == null || !chunkStack3.sameAs(chunkStack2)) {
            this.remove(pos2, chunkStack3, chunkStack2);
            if (chunkStack3 == null) {
              this.chunkStacks.add(chunkStack2);
            }
          }
        }
      }
    }
  }

  private void refreshLoaded(ClientWorld clientWorld2) {
    RemoteScanBridge.primaryInitialize();
    SpawnerProtectModule.ensureInitialized();
    LongIterator iterator = this.primaryLongOpenHashSet.iterator();
    while (iterator.hasNext()) {
      long pos2 = iterator.nextLong();
      if (!ScannerWorldChecks.isChunkLoaded(
          clientWorld2, ChunkPos.getPackedX(pos2), ChunkPos.getPackedZ(pos2))) {
        OGChunkFinderModule.ChunkStack chunkStack = this.long2ObjectOpenHashMap.remove(pos2);
        if (chunkStack != null) {
          this.getPackedX(pos2, chunkStack, -1);
          this.enabled = true;
        }
        iterator.remove();
      }
    }
    LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet(this.longOpenHashSet);
    this.longArrayFifoQueue.clear();
    this.longOpenHashSet.clear();
    for (long x : RemoteScanBridge.getTimestampArray()) {
      this.enqueue(x);
    }
    OGChunkFinderModule ogChunkFinderModule = this;
    this.getViewDistance(clientWorld2, longOpenHashSet2);
    for (long pos3 : longOpenHashSet2) {
      if (ScannerWorldChecks.isChunkLoaded(
          clientWorld2, ChunkPos.getPackedX(pos3), ChunkPos.getPackedZ(pos3))) {
        ogChunkFinderModule = this;
        this.enqueue(pos3);
      }
    }
  }

  private void remove(
      long pos2, OGChunkFinderModule.ChunkStack chunkStack, OGChunkFinderModule.ChunkStack v) {
    SpawnerProtectModule.ensureInitialized();
    this.enabled = true;
    if (chunkStack != null) {
      this.getPackedX(pos2, chunkStack, -1);
    }
    if (v == null) {
      this.long2ObjectOpenHashMap.remove(pos2);
    } else {
      this.long2ObjectOpenHashMap.put(pos2, v);
      this.getPackedX(pos2, v, 1);
    }
  }

  private void getPackedX(long pos2, OGChunkFinderModule.ChunkStack chunkStack, int intValue) {
    int incr = intValue * chunkStack.stacks().length;
    int secondaryCount2 = this.secondaryCount;
    SpawnerProtectModule.ensureInitialized();
    int packedX = ChunkPos.getPackedX(pos2);
    int packedZ = ChunkPos.getPackedZ(pos2);
    for (int index = packedX - secondaryCount2; index <= packedX + secondaryCount2; index++) {
      for (int index2 = packedZ - secondaryCount2; index2 <= packedZ + secondaryCount2; index2++) {
        long longValue = ChunkPos.toLong(index, index2);
        if (this.long2IntOpenHashMap.addTo(longValue, incr) + incr == 0) {
          this.long2IntOpenHashMap.remove(longValue);
        }
      }
    }
  }

  private LongOpenHashSet getLongOpenHashSet(ClientWorld clientWorld2) {
    int[] intValues = new int[this.long2ObjectOpenHashMap.size() * 4];
    int index = 0;
    SpawnerProtectModule.ensureInitialized();
    for (Entry entry : this.long2ObjectOpenHashMap.long2ObjectEntrySet()) {
      long longKey = entry.getLongKey();
      int packedX = ChunkPos.getPackedX(longKey);
      int packedZ = ChunkPos.getPackedZ(longKey);
      if (ScannerWorldChecks.isChunkLoaded(clientWorld2, packedX, packedZ)) {
        OGChunkFinderModule.ChunkStack chunkStack =
            (OGChunkFinderModule.ChunkStack) entry.getValue();
        intValues[index++] = packedX;
        intValues[index++] = packedZ;
        intValues[index++] = chunkStack.height();
        intValues[index++] = chunkStack.stacks().length;
      }
    }
    Arrays.copyOf(intValues, index);
    this.detectionSetting.equalsIgnoreCase("Smart");
    return NativeChunkScanner.getLongOpenHashSet();
  }

  private OGChunkFinderModule.ChunkStack getTimestampArray(
      OGChunkFinderModule.StackBounds stackBounds2) {
    SpawnerProtectModule.ensureInitialized();
    stackBounds2.minY();
    stackBounds2.maxY();
    stackBounds2.stackHeight();
    long[] timestampArray = NativeChunkScanner.getTimestampArray();
    this.tertiaryEnabled = (timestampArray[2] != 0L);
    boolean secondaryEnabled2 = timestampArray[1] != 0L;
    if (this.secondaryEnabled && !secondaryEnabled2) {
      this.tertiaryLongOpenHashSet.clear();
    }
    this.secondaryEnabled = secondaryEnabled2;
    if (timestampArray[0] == 2L) {
      return CHUNK_STACK;
    } else {
      return timestampArray[0] == 0L
          ? null
          : new OGChunkFinderModule.ChunkStack(
              timestampArray[4],
              (int) timestampArray[3],
              Arrays.copyOfRange(timestampArray, 6, timestampArray.length));
    }
  }

  private static byte getBlock(BlockState blockState) {
    SpawnerProtectModule.ensureInitialized();
    Block block = blockState.getBlock();
    if (block == Blocks.STONE) {
      return 1;
    }
    return matchesBlock(block) ? 2 : (byte) (blockState.isAir() ? 3 : 0);
  }

  private static boolean matchesBlock(Block block) {
    SpawnerProtectModule.ensureInitialized();
    return block == Blocks.DIORITE
        || block == Blocks.ANDESITE
        || block == Blocks.GRANITE
        || block == Blocks.GRAVEL;
  }

  private static boolean matchesBlockWithBlock(Block block) {
    SpawnerProtectModule.ensureInitialized();
    return block == Blocks.STONE || block == Blocks.DEEPSLATE;
  }

  private static boolean canBlock(BlockState blockState) {
    SpawnerProtectModule.ensureInitialized();
    if (blockState != null) {
      if (getBlock(blockState) != 0) {
        return true;
      }
      Block block = blockState.getBlock();
      if (matchesBlockWithBlock(block)) {
        return true;
      }
    }
    return false;
  }

  private void clear(long longValue) {
    SpawnerProtectModule.ensureInitialized();
    if (this.secondaryEnabled) {
      if (this.tertiaryLongOpenHashSet.add(longValue)) {
        if (this.tertiaryLongOpenHashSet.size() >= 48) {
          this.secondaryEnabled = false;
          this.tertiaryLongOpenHashSet.clear();
          this.initialize();
        }
      }
    }
  }

  private void getSoundManager(LongOpenHashSet longOpenHashSet2) {
    SpawnerProtectModule.ensureInitialized();
    if (this.soundSetting.getValue() && instance.player != null) {
      long longValue = System.nanoTime();
      if (longValue - this.updatedAtNanos >= 1000000000L) {
        for (long longValue2 : this.secondaryLongOpenHashSet) {
          if (!longOpenHashSet2.contains(longValue2)) {
            ScannerAlertSounds.getSoundManager(0.65F);
            this.updatedAtNanos = System.nanoTime();
            break;
          }
        }
        return;
      }
    }
  }

  private void initialize() {}

  public void handleServerPacket(ClientWorld world, Packet<?> packet) {
    SpawnerProtectModule.ensureInitialized();
    if (world == instance.world && world != null) {
      if (this.clientWorld != world) {
        this.clear(world);
      }
      Packet packet2 = packet;
      OGChunkFinderModule ogChunkFinderModule = this;
      this.getChunkX(packet2);
      if (packet instanceof BlockUpdateS2CPacket blockUpdateS2CPacket) {
        BlockPos pos2 = blockUpdateS2CPacket.getPos();
        BlockState blockState = world.getBlockState(blockUpdateS2CPacket.getPos());
        BlockState state = blockUpdateS2CPacket.getState();
        ogChunkFinderModule = this;
        this.getY(pos2, blockState, state);
      }
      if (packet instanceof ChunkDeltaUpdateS2CPacket chunkDeltaUpdateS2CPacket) {
        ClientWorld clientWorld2 = world;
        chunkDeltaUpdateS2CPacket.visitUpdates(
            (pos3, blockState4) -> {
              BlockState blockState5 = clientWorld2.getBlockState(pos3);
              this.getY(pos3, blockState5, blockState4);
            });
      }
    }
  }

  @Override
  public void onRender(MatrixStack matrixStack, float floatValue) {
    SpawnerProtectModule.ensureInitialized();
    MinecraftClient instance2 = MinecraftClient.getInstance();
    if (instance2.world != null && instance2.player != null) {
      LongOpenHashSet longOpenHashSet2 = new LongOpenHashSet();
      for (long pos2 : this.secondaryLongOpenHashSet) {
        if (ScannerWorldChecks.isChunkLoaded(
            instance2.world, ChunkPos.getPackedX(pos2), ChunkPos.getPackedZ(pos2))) {
          longOpenHashSet2.add(pos2);
        }
      }
      int intValue =
          this.chunkAlphaSetting.getValue() << 24
              | this.chunkColorSetting.getValue().getRGB() & 16777215;
      this.chunkAlertRenderer.draw(
          matrixStack, longOpenHashSet2, intValue, this.tracersSetting.getValue(), true, false);
      this.chunkAlertRenderer.publish(instance2.world, longOpenHashSet2, HudMarkers.Source.OG);
    }
  }

  @Environment(EnvType.CLIENT)
  private record ChunkStack(long pos, int height, long[] stacks) {
    boolean sameAs(OGChunkFinderModule.ChunkStack chunkStack) {
      SpawnerProtectModule.ensureInitialized();
      if (this.pos == chunkStack.pos) {
        if (this.height == chunkStack.height) {
          if (Arrays.equals(this.stacks, chunkStack.stacks)) {
            return true;
          }
        }
      }
      return false;
    }

    public long pos() {
      return this.pos;
    }

    public int height() {
      return this.height;
    }

    public long[] stacks() {
      return this.stacks;
    }
  }

  @Environment(EnvType.CLIENT)
  private record StackBounds(int minY, int maxY, int stackHeight) {
    public int minY() {
      return this.minY;
    }

    public int maxY() {
      return this.maxY;
    }

    public int stackHeight() {
      return this.stackHeight;
    }
  }
}
