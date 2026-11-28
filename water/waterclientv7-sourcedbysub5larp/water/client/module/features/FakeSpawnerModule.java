package water.client.module.features;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EntityType;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.WorldChunk;
import water.client.internal.BlockSelectionSetting;
import water.client.internal.ModeSetting;
import water.client.internal.SettingValue;
import water.client.internal.SkeletonSpawnerScreen;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class FakeSpawnerModule extends FeatureModule {
  public static FakeSpawnerModule INSTANCE;
  private static final Map<BlockPos, Long> LONG_VALUES_BY_BLOCK_POS = new ConcurrentHashMap<>();
  private final Map<BlockPos, BlockState> blockStatesByBlockPos = new ConcurrentHashMap<>();
  private final Map<BlockPos, MobSpawnerBlockEntity> mobSpawnerBlockEntitysByBlockPos =
      new ConcurrentHashMap<>();
  private final Deque<Long> longValues = new ArrayDeque<>();
  private final Set<Long> longValuesSet = new HashSet<>();
  private final Set<Long> primaryLongValues = new HashSet<>();
  private boolean enabled;
  private final BlockSelectionSetting blocksSetting =
      new BlockSelectionSetting("Blocks", Blocks.DIAMOND_BLOCK);
  private final SettingValue<String> spawnerCountSetting = new SettingValue<>("Spawner Count", "1");
  private final ModeSetting rightClickSetting =
      new ModeSetting("Right Click", "Open Menu", "Open Menu", "Place Only");
  private final SettingValue<Boolean> inventorySetting = new SettingValue<>("Inventory", true);
  private final SettingValue<Boolean> worldSetting = new SettingValue<>("World", true);
  private int count = Integer.MIN_VALUE;
  private int primaryCount = Integer.MIN_VALUE;
  private long timestamp = -1L;
  private int secondaryCount;
  private ClientWorld clientWorld;
  private long updatedAtMillis;

  public FakeSpawnerModule() {
    super("Fake Spawner", FeatureCategory.RENDER);
    this.addSetting(this.blocksSetting);
    this.addSetting(this.spawnerCountSetting);
    this.addSetting(this.rightClickSetting);
    this.addSetting(this.inventorySetting);
    this.addSetting(this.worldSetting);
    INSTANCE = this;
  }

  @Override
  public void onEnable() {
    this.updatedAtMillis = System.currentTimeMillis();
    this.removeForBlockStatesByBlockPos();
    LONG_VALUES_BY_BLOCK_POS.clear();
    this.mobSpawnerBlockEntitysByBlockPos.clear();
    this.clear();
    this.clientWorld = instance.world;
    if (instance.world != null && instance.player != null && this.worldSetting.getValue()) {
      ChunkPos chunkPos = instance.player.getChunkPos();
      this.count = chunkPos.x;
      this.primaryCount = chunkPos.z;
      this.timestamp = this.blocksSetting.getValueForValue();
      this.addLast(chunkPos);
      this.removeWithChunkPos(chunkPos);
    }
  }

  @Override
  public void onDisable() {
    this.updatedAtMillis = 0L;
    this.removeForBlockStatesByBlockPos();
    LONG_VALUES_BY_BLOCK_POS.clear();
    this.clear();
  }

  @Override
  public void onTick() {
    if (instance.world != null && instance.player != null) {
      if (instance.world != this.clientWorld) {
        this.removeForBlockStatesByBlockPos();
        LONG_VALUES_BY_BLOCK_POS.clear();
        this.mobSpawnerBlockEntitysByBlockPos.clear();
        this.clear();
        this.clientWorld = instance.world;
        if (this.worldSetting.getValue()) {
          ChunkPos chunkPos = instance.player.getChunkPos();
          this.count = chunkPos.x;
          this.primaryCount = chunkPos.z;
          this.timestamp = this.blocksSetting.getValueForValue();
          this.removeWithChunkPos(chunkPos);
          this.addLast(chunkPos);
        }
      }
      if (!this.worldSetting.getValue()) {
        this.removeForBlockStatesByBlockPos();
        this.clear();
      } else {
        this.getPos();
        this.removeForPlayer();
      }
    } else {
      this.removeForBlockStatesByBlockPos();
      this.clientWorld = null;
    }
  }

  @Override
  public void onPacketReceive(Packet<?> packet) {
    if (instance.world != null
        && instance.player != null
        && this.isEnabled()
        && this.worldSetting.getValue()) {
      if (packet instanceof BlockUpdateS2CPacket blockUpdateS2CPacket) {
        BlockPos pos = blockUpdateS2CPacket.getPos();
        this.isAir(pos);
        BlockPos pos2 = blockUpdateS2CPacket.getPos();
        this.remove(pos2);
      } else if (packet instanceof ChunkDeltaUpdateS2CPacket chunkDeltaUpdateS2CPacket) {
        chunkDeltaUpdateS2CPacket.visitUpdates(
            (pos3, blockState) -> {
              this.isAir(pos3);
              this.remove(pos3);
            });
      }
    }
  }

  @Override
  public boolean onPacketSend(Packet<?> packet) {
    if (instance.world != null
        && instance.player != null
        && this.isEnabled()
        && this.worldSetting.getValue()) {
      if (packet instanceof PlayerInteractBlockC2SPacket playerInteractBlockC2SPacket) {
        ItemStack itemStack =
            playerInteractBlockC2SPacket.getHand() == Hand.OFF_HAND
                ? instance.player.getOffHandStack()
                : instance.player.getMainHandStack();
        if (isEnabled(itemStack)) {
          BlockPos pos =
              playerInteractBlockC2SPacket
                  .getBlockHitResult()
                  .getBlockPos()
                  .offset(playerInteractBlockC2SPacket.getBlockHitResult().getSide());
          this.isAir(pos, itemStack);
          this.remove(pos);
        }
      }
      return false;
    } else {
      return false;
    }
  }

  public static boolean isBlocks(BlockState blockState) {
    FakeSpawnerModule fakeSpawnerModule = INSTANCE;
    if (fakeSpawnerModule == null
        || !fakeSpawnerModule.isEnabled()
        || !fakeSpawnerModule.worldSetting.getValue()) {
      return false;
    } else {
      return blockState != null && !blockState.isAir() && !blockState.isOf(Blocks.SPAWNER)
          ? fakeSpawnerModule.blocksSetting.matchesBlock(blockState.getBlock())
          : false;
    }
  }

  public static boolean isEnabled(ItemStack itemStack) {
    FakeSpawnerModule fakeSpawnerModule = INSTANCE;
    if (fakeSpawnerModule != null
        && fakeSpawnerModule.isEnabled()
        && fakeSpawnerModule.inventorySetting.getValue()) {
      if (itemStack != null
          && !itemStack.isEmpty()
          && itemStack.getItem() instanceof BlockItem blockItem) {
        Block block = blockItem.getBlock();
        return block != Blocks.SPAWNER && fakeSpawnerModule.blocksSetting.matchesBlock(block);
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  public static ItemStack isEnabledWithItemStack(ItemStack itemStack) {
    if (!isEnabled(itemStack)) {
      return itemStack;
    }
    ItemStack itemStack2 = new ItemStack(Items.SPAWNER, 1);
    itemStack2.set(DataComponentTypes.CUSTOM_NAME, Text.literal("Spawner"));
    return itemStack2;
  }

  public static BlockState isEnabled(BlockPos blockPos, BlockState blockState) {
    FakeSpawnerModule fakeSpawnerModule = INSTANCE;
    if (fakeSpawnerModule == null
        || !fakeSpawnerModule.isEnabled()
        || !fakeSpawnerModule.worldSetting.getValue()) {
      return blockState;
    }
    if (fakeSpawnerModule.enabled) {
      return blockState;
    }
    if (blockState != null && !blockState.isAir() && !blockState.isOf(Blocks.SPAWNER)) {
      if (!fakeSpawnerModule.blocksSetting.matchesBlock(blockState.getBlock())) {
        return blockState;
      }
      BlockPos pos = blockPos == null ? null : blockPos.toImmutable();
      if (pos != null) {
        fakeSpawnerModule.canDefaultState(pos, blockState);
      }
      return Blocks.SPAWNER.getDefaultState();
    } else {
      return blockState;
    }
  }

  public static void isEnabled(
      ClientPlayerEntity clientPlayerEntity, Hand hand, BlockHitResult blockHitResult) {
    FakeSpawnerModule fakeSpawnerModule = INSTANCE;
    if (fakeSpawnerModule != null && clientPlayerEntity != null && blockHitResult != null) {
      if (fakeSpawnerModule.isEnabled() && fakeSpawnerModule.worldSetting.getValue()) {
        ItemStack itemStack =
            hand == Hand.OFF_HAND
                ? clientPlayerEntity.getOffHandStack()
                : clientPlayerEntity.getMainHandStack();
        if (isEnabled(itemStack)) {
          BlockPos pos = blockHitResult.getBlockPos().offset(blockHitResult.getSide());
          fakeSpawnerModule.isAir(pos, itemStack);
          fakeSpawnerModule.remove(pos);
        }
      }
    }
  }

  public static boolean openFakeSpawnerScreen(
      ClientPlayerEntity clientPlayerEntity, BlockHitResult blockHitResult) {
    FakeSpawnerModule fakeSpawnerModule = INSTANCE;
    if (fakeSpawnerModule == null || clientPlayerEntity == null || blockHitResult == null) {
      return false;
    }
    if (!fakeSpawnerModule.isEnabled()
        || !fakeSpawnerModule.worldSetting.getValue()
        || instance.world == null) {
      return false;
    }
    if (!fakeSpawnerModule.rightClickSetting.equalsIgnoreCase("Open Menu")) {
      return false;
    }
    BlockPos pos = blockHitResult.getBlockPos().toImmutable();
    BlockState blockState = instance.world.getBlockState(pos);
    if (!blockState.isOf(Blocks.SPAWNER)) {
      return false;
    }
    int count2 = fakeSpawnerModule.getCount();
    MinecraftClient.getInstance()
        .execute(() -> MinecraftClient.getInstance().setScreen(new SkeletonSpawnerScreen(count2)));
    return true;
  }

  private int getCount() {
    try {
      String text =
          this.spawnerCountSetting.getValue() == null
              ? "1"
              : this.spawnerCountSetting.getValue().trim();
      int intValue = Integer.parseInt(text);
      return Math.max(1, Math.min(999, intValue));
    } catch (Throwable failure) {
      return 1;
    }
  }

  public static int isEnabledForINSTANCE() {
    FakeSpawnerModule fakeSpawnerModule = INSTANCE;
    if (fakeSpawnerModule != null
        && fakeSpawnerModule.isEnabled()
        && fakeSpawnerModule.updatedAtMillis > 0L) {
      long longValue = Math.max(0L, System.currentTimeMillis() - fakeSpawnerModule.updatedAtMillis);
      return Math.min(45, (int) (longValue / 60000L));
    } else {
      return 0;
    }
  }

  public static boolean matchesBlockSelectionSetting(BlockSelectionSetting blockSelectionSetting) {
    FakeSpawnerModule fakeSpawnerModule = INSTANCE;
    return fakeSpawnerModule != null && blockSelectionSetting == fakeSpawnerModule.blocksSetting;
  }

  public static void applyFakeSpawnerModule(BlockPos blockPos) {
    if (blockPos != null) {
      LONG_VALUES_BY_BLOCK_POS.put(blockPos.toImmutable(), System.currentTimeMillis());
    }
  }

  @Override
  public void onRender(MatrixStack matrixStack, float floatValue) {
    if (instance.world != null && instance.player != null) {
      this.remove();
    }
  }

  private void getPos() {
    for (MobSpawnerBlockEntity blockEntity : this.mobSpawnerBlockEntitysByBlockPos.values()) {
      try {
        MobSpawnerBlockEntity.clientTick(
            instance.world, blockEntity.getPos(), Blocks.SPAWNER.getDefaultState(), blockEntity);
      } catch (Throwable failure) {
      }
    }
  }

  private void remove() {
    long longValue = System.currentTimeMillis() - 900L;
    var iterator = LONG_VALUES_BY_BLOCK_POS.entrySet().iterator();
    while (iterator.hasNext()) {
      Entry entry = (Entry) iterator.next();
      if ((Long) entry.getValue() < longValue) {
        iterator.remove();
      }
    }
  }

  private void removeForPlayer() {
    ChunkPos chunkPos = instance.player.getChunkPos();
    if (chunkPos.x != this.count
        || chunkPos.z != this.primaryCount
        || this.blocksSetting.getValueForValue() != this.timestamp) {
      if (this.blocksSetting.getValueForValue() != this.timestamp) {
        this.removeForBlockStatesByBlockPos();
      }
      this.count = chunkPos.x;
      this.primaryCount = chunkPos.z;
      this.timestamp = this.blocksSetting.getValueForValue();
      this.addLast(chunkPos);
    }
    this.secondaryCount++;
    if (this.secondaryCount % 5 == 0) {
      this.removeWithChunkPos(chunkPos);
    }
    for (int index = 0; index < 4 && !this.longValues.isEmpty(); index++) {
      long pos = this.longValues.pollFirst();
      this.longValuesSet.remove(pos);
      if (this.primaryLongValues.add(pos)) {
        int packedX = ChunkPos.getPackedX(pos);
        int packedZ = ChunkPos.getPackedZ(pos);
        WorldChunk worldChunk =
            instance.world.getChunkManager().getWorldChunk(packedX, packedZ, false);
        if (worldChunk != null) {
          this.getPos(worldChunk);
        } else {
          this.primaryLongValues.remove(pos);
          if (this.longValuesSet.add(pos)) {
            this.longValues.addLast(pos);
          }
        }
      }
    }
    this.applyFakeSpawnerModule();
    this.removeForBlockStatesByBlockPos(chunkPos);
  }

  private void addLast(ChunkPos chunkPos) {
    for (int index = 0; index <= 64; index++) {
      for (int index2 = -index; index2 <= index; index2++) {
        int intValue = chunkPos.x + index2;
        int intValue2 = chunkPos.z - index;
        this.addLast(intValue, intValue2);
        intValue = chunkPos.x + index2;
        intValue2 = chunkPos.z + index;
        this.addLast(intValue, intValue2);
      }
      for (int index3 = -index + 1; index3 <= index - 1; index3++) {
        int intValue3 = chunkPos.x - index;
        int intValue4 = chunkPos.z + index3;
        this.addLast(intValue3, intValue4);
        intValue3 = chunkPos.x + index;
        intValue4 = chunkPos.z + index3;
        this.addLast(intValue3, intValue4);
      }
    }
  }

  private void addLast(int chunkX, int chunkZ) {
    long longValue = ChunkPos.toLong(chunkX, chunkZ);
    if (!this.primaryLongValues.contains(longValue) && this.longValuesSet.add(longValue)) {
      this.longValues.addLast(longValue);
    }
  }

  private void remove(BlockPos pos) {
    if (pos != null) {
      ChunkPos chunkPos = new ChunkPos(pos);
      this.remove(chunkPos);
    }
  }

  private void remove(ChunkPos chunkPos) {
    long longValue = chunkPos.toLong();
    this.primaryLongValues.remove(longValue);
    if (this.longValuesSet.remove(longValue)) {
      this.longValues.remove(longValue);
    }
    this.longValuesSet.add(longValue);
    this.longValues.addFirst(longValue);
  }

  private boolean isAir(BlockPos pos) {
    Object value = null;
    return this.isAir(pos, (ItemStack) value);
  }

  private boolean isAir(BlockPos pos, ItemStack itemStack) {
    if (instance.world != null && pos != null) {
      WorldChunk worldChunk =
          instance.world.getChunkManager().getWorldChunk(pos.getX() >> 4, pos.getZ() >> 4, false);
      if (worldChunk == null) {
        return false;
      }
      BlockState blockState = worldChunk.getBlockState(pos);
      if (blockState.isOf(Blocks.SPAWNER)) {
        BlockPos pos2 = pos.toImmutable();
        this.getRandom(worldChunk, pos2);
        applyFakeSpawnerModule(pos);
        return true;
      }
      BlockState blockState2 = blockState;
      if (blockState.isAir()
          && itemStack != null
          && itemStack.getItem() instanceof BlockItem blockItem) {
        blockState2 = blockItem.getBlock().getDefaultState();
      } else if (blockState.isAir() || !this.blocksSetting.matchesBlock(blockState.getBlock())) {
        return false;
      }
      BlockPos pos3 = pos.toImmutable();
      return this.canDefaultState(pos3, blockState2);
    } else {
      return false;
    }
  }

  private boolean canDefaultState(BlockPos pos, BlockState blockState) {
    if (instance.world != null && pos != null && blockState != null) {
      WorldChunk worldChunk =
          instance.world.getChunkManager().getWorldChunk(pos.getX() >> 4, pos.getZ() >> 4, false);
      if (worldChunk == null) {
        return false;
      }
      BlockState blockState2 = worldChunk.getBlockState(pos);
      this.blockStatesByBlockPos.putIfAbsent(pos, blockState);
      try {
        this.enabled = true;
        if (!blockState2.isOf(Blocks.SPAWNER)) {
          worldChunk.setBlockState(pos, Blocks.SPAWNER.getDefaultState(), 0);
        }
      } finally {
        this.enabled = false;
      }
      this.getRandom(worldChunk, pos);
      instance.world.scheduleBlockRerenderIfNeeded(
          pos, blockState2, Blocks.SPAWNER.getDefaultState());
      instance.world.updateListeners(pos, blockState2, Blocks.SPAWNER.getDefaultState(), 3);
      applyFakeSpawnerModule(pos);
      return true;
    } else {
      return false;
    }
  }

  private void removeWithChunkPos(ChunkPos chunkPos) {
    for (int index = -2; index <= 2; index++) {
      for (int index2 = -2; index2 <= 2; index2++) {
        ChunkPos chunkPos2 = new ChunkPos(chunkPos.x + index, chunkPos.z + index2);
        this.remove(chunkPos2);
      }
    }
  }

  private void getPos(WorldChunk worldChunk) {
    int startX = worldChunk.getPos().getStartX();
    int startZ = worldChunk.getPos().getStartZ();
    int bottomY = instance.world.getBottomY();
    int intValue = bottomY + instance.world.getHeight();
    Mutable pos = new Mutable();
    for (int index = bottomY; index < intValue; index++) {
      for (int index2 = 0; index2 < 16; index2++) {
        for (int index3 = 0; index3 < 16; index3++) {
          pos.set(startX + index2, index, startZ + index3);
          BlockState blockState = worldChunk.getBlockState(pos);
          if (blockState.isOf(Blocks.SPAWNER)
              && this.blockStatesByBlockPos.containsKey(pos.toImmutable())) {
            BlockPos pos2 = pos.toImmutable();
            this.getRandom(worldChunk, pos2);
            applyFakeSpawnerModule(pos);
          } else if (this.blocksSetting.matchesBlock(blockState.getBlock())) {
            this.isAir(pos);
          }
        }
      }
    }
  }

  private void getRandom(WorldChunk worldChunk, BlockPos pos) {
    if (!this.mobSpawnerBlockEntitysByBlockPos.containsKey(pos)) {
      try {
        if (worldChunk.getBlockEntity(pos) instanceof MobSpawnerBlockEntity mobSpawnerBlockEntity) {
          mobSpawnerBlockEntity.setEntityType(EntityType.SKELETON, instance.world.getRandom());
          this.mobSpawnerBlockEntitysByBlockPos.put(pos, mobSpawnerBlockEntity);
          return;
        }
        MobSpawnerBlockEntity blockEntity =
            new MobSpawnerBlockEntity(pos, Blocks.SPAWNER.getDefaultState());
        blockEntity.setEntityType(EntityType.SKELETON, instance.world.getRandom());
        worldChunk.setBlockEntity(blockEntity);
        instance.world.loadBlockEntity(blockEntity);
        this.mobSpawnerBlockEntitysByBlockPos.put(pos, blockEntity);
      } catch (Throwable failure) {
      }
    }
  }

  private void applyFakeSpawnerModule() {
    for (BlockPos blockPos : this.blockStatesByBlockPos.keySet()) {
      applyFakeSpawnerModule(blockPos);
    }
  }

  private void removeForBlockStatesByBlockPos(ChunkPos chunkPos) {
    for (BlockPos pos : new ArrayList<>(this.blockStatesByBlockPos.keySet())) {
      ChunkPos chunkPos2 = new ChunkPos(pos);
      if (Math.abs(chunkPos2.x - chunkPos.x) > 66 || Math.abs(chunkPos2.z - chunkPos.z) > 66) {
        this.removeForBlockStatesByBlockPos(pos);
      }
    }
  }

  private void clear() {
    this.longValues.clear();
    this.longValuesSet.clear();
    this.primaryLongValues.clear();
    this.count = Integer.MIN_VALUE;
    this.primaryCount = Integer.MIN_VALUE;
    this.timestamp = -1L;
  }

  private void removeForBlockStatesByBlockPos() {
    for (BlockPos pos : new ArrayList<>(this.blockStatesByBlockPos.keySet())) {
      this.removeForBlockStatesByBlockPos(pos);
    }
  }

  private void removeForBlockStatesByBlockPos(BlockPos pos) {
    if (instance.world != null && pos != null) {
      BlockState state = this.blockStatesByBlockPos.remove(pos);
      this.mobSpawnerBlockEntitysByBlockPos.remove(pos);
      if (state != null) {
        try {
          BlockState blockState = instance.world.getBlockState(pos);
          if (blockState.isOf(Blocks.SPAWNER)) {
            instance.world.setBlockState(pos, state, 3);
            instance.world.scheduleBlockRerenderIfNeeded(pos, blockState, state);
            instance.world.updateListeners(pos, blockState, state, 3);
          }
        } catch (Throwable failure) {
        }
      }
    } else {
      this.blockStatesByBlockPos.remove(pos);
    }
  }
}
