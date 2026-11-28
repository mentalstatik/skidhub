package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.BlockEntityProvider;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public class BlockEntityEsp extends Module {

    private static final String OTHER;

    private static final int MAX_ENTRIES;

    public final ItemListSetting blockEntities = this.addSetting(new ItemListSetting("Block Entities", "Which block-entity types to highlight"));

    public final ModeSetting mode = this.addSetting(new ModeSetting("Mode", "Box style — hollow outline or translucent fill", "Full", "Full", "Outline"));

    public final NumberSetting range = this.addSetting(new NumberSetting("Range", "Max distance a block entity is highlighted", 128.0, 16.0, 512.0, 8.0));

    public final NumberSetting highlightAlpha = this.addSetting(new NumberSetting("Highlight Alpha", "Box opacity (0-255)", 180.0, 0.0, 255.0, 1.0));

    public final BoolSetting tracers = this.addSetting(new BoolSetting("Tracers", "Thin lines from the crosshair to nearby block entities", false));

    public final BoolSetting showGhosts = this.addSetting(new BoolSetting("Show Ghosts", "Keep entries the server sent but that are gone client-side", true));

    public final ColorSetting ghostTint = this.addSetting(new ColorSetting("Ghost Tint", "Color blended into ghost entries", -922791856));

    public final BoolSetting chunkPackets = this.addSetting(new BoolSetting("Chunk Packets", "Read block entities from chunk-data packets", true));

    public final BoolSetting beUpdatePackets = this.addSetting(new BoolSetting("BE Update Packets", "Read block entities from block-entity update packets", true));

    public final BoolSetting worldRescan = this.addSetting(new BoolSetting("World Rescan", "Also snapshot already-loaded chunks when enabled", true));

    private final Map<String, String> aliases = new HashMap<>();

    private final Map<Long, TrackedBlockEntity> cache = new ConcurrentHashMap<>();

    public BlockEntityEsp() {
        super("BlockEntityESP", "Highlights block entities from raw packets", Category.RENDER);
        this.ghostTint.visibleWhen(this.showGhosts::get);
        this.type("minecraft:chest", "Chest", Items.CHEST, -22016, true);
        this.type("minecraft:trapped_chest", "Trapped Chest", Items.TRAPPED_CHEST, -65536, true);
        this.type("minecraft:ender_chest", "Ender Chest", Items.ENDER_CHEST, -8912641, true);
        this.type("minecraft:shulker_box", "Shulker Box", Items.SHULKER_BOX, -47873, true);
        this.type("minecraft:barrel", "Barrel", Items.BARREL, -7842560, true);
        this.type("minecraft:mob_spawner", "Spawner", Items.SPAWNER, -16711936, true);
        this.type("minecraft:hopper", "Hopper", Items.HOPPER, -7829368, false);
        this.type("minecraft:furnace", "Furnace", Items.FURNACE, -7566196, false);
        this.alias("minecraft:blast_furnace", "minecraft:furnace");
        this.alias("minecraft:smoker", "minecraft:furnace");
        this.type("minecraft:dispenser", "Dispenser", Items.DISPENSER, -10066330, false);
        this.alias("minecraft:dropper", "minecraft:dispenser");
        this.type("minecraft:brewing_stand", "Brewing Stand", Items.BREWING_STAND, -3372801, false);
        this.type("minecraft:beehive", "Beehive", Items.BEEHIVE, -13312, false);
        this.type("minecraft:enchanting_table", "Enchanting Table", Items.ENCHANTING_TABLE, -7864065, false);
        this.type("minecraft:sign", "Sign", Items.OAK_SIGN, -3355444, false);
        this.alias("minecraft:hanging_sign", "minecraft:sign");
        this.type("minecraft:bed", "Bed", Items.RED_BED, -30584, false);
        this.type("minecraft:skull", "Skull", Items.SKELETON_SKULL, -2236963, false);
        this.type("minecraft:banner", "Banner", Items.WHITE_BANNER, -1118482, false);
        this.type("minecraft:crafter", "Crafter", Items.CRAFTER, -12276993, false);
        this.type("minecraft:vault", "Vault", Items.VAULT, -10496, false);
        this.type("minecraft:trial_spawner", "Trial Spawner", Items.TRIAL_SPAWNER, -16711766, false);
        this.type("other", "Other", Items.BEDROCK, -5592406, true);
    }

    private void type(String id, String displayName, Item item, int color, boolean enabled) {
        this.blockEntities.add(id, displayName, item, enabled, color);
    }

    private void alias(String aliasId, String targetId) {
        this.aliases.put(aliasId, targetId);
    }

    private String canonicalKey(String key) {
        if (this.blockEntities.get(key) != null) {
            return key;
        }
        String aliasTarget = this.aliases.get(key);
        if (aliasTarget != null) {
            return aliasTarget;
        }
        int colonIndex = key.indexOf(58);
        if (colonIndex >= 0) {
            String path = key.substring(colonIndex + 1);
            String namespaced = "minecraft:" + path;
            if (this.blockEntities.get(namespaced) != null) {
                return namespaced;
            }
            if (this.aliases.containsKey(namespaced)) {
                return this.aliases.get(namespaced);
            }
        }
        return "other";
    }

    public boolean chunkPacketsEnabled() {
        return this.chunkPackets.get();
    }

    public boolean beUpdatePacketsEnabled() {
        return this.beUpdatePackets.get();
    }

    public void record(BlockPos pos, BlockEntityType<?> entityType) {
        if (pos != null && entityType != null) {
            Identifier id = Registries.BLOCK_ENTITY_TYPE.getId(entityType);
            String key = this.canonicalKey(id != null ? id.toString() : String.valueOf(entityType));
            this.cache.put(pos.asLong(), new TrackedBlockEntity(pos.toImmutable(), key, System.currentTimeMillis()));
            if (this.cache.size() > 8192) {
                this.pruneOldest();
            }
        }
    }

    private void pruneOldest() {
        long oldestSeen = Long.MAX_VALUE;
        Long oldestKey = null;
        for (Entry entry : this.cache.entrySet()) {
            if (((TrackedBlockEntity) entry.getValue()).lastSeenMs() < oldestSeen) {
                oldestSeen = ((TrackedBlockEntity) entry.getValue()).lastSeenMs();
                oldestKey = (Long) entry.getKey();
            }
        }
        if (oldestKey != null) {
            this.cache.remove(oldestKey);
        }
    }

    public Collection<TrackedBlockEntity> entries() {
        return this.cache.values();
    }

    public void clear() {
        this.cache.clear();
    }

    public int cachedCount() {
        return this.cache.size();
    }

    @Override
    protected void onEnable() {
        this.cache.clear();
        if (this.worldRescan.get()) {
            this.rescanLoadedChunks();
        }
    }

    @Override
    protected void onDisable() {
        this.cache.clear();
    }

    @Override
    public void onTick() {
    }

    private void rescanLoadedChunks() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientWorld world = client.world;
        ClientPlayerEntity entity = client.player;
        if (world != null && entity != null) {
            int radiusChunks = Math.min(32, (int) Math.ceil(this.range.get() / 16.0) + 2);
            int centerChunkX = entity.getChunkPos().x;
            int centerChunkZ = entity.getChunkPos().z;
            Mutable mutable = new Mutable();
            for (int chunkX = centerChunkX - radiusChunks; chunkX <= centerChunkX + radiusChunks; chunkX++) {
                for (int chunkZ = centerChunkZ - radiusChunks; chunkZ <= centerChunkZ + radiusChunks; chunkZ++) {
                    if (world.getChunkManager().isChunkLoaded(chunkX, chunkZ)) {
                        WorldChunk worldChunk = world.getChunk(chunkX, chunkZ);
                        ChunkSection[] sections = worldChunk.getSectionArray();
                        int bottomSectionY = worldChunk.getBottomSectionCoord();
                        int startX = worldChunk.getPos().getStartX();
                        int startZ = worldChunk.getPos().getStartZ();
                        for (int sectionIndex = 0; sectionIndex < sections.length; sectionIndex++) {
                            ChunkSection section = sections[sectionIndex];
                            if (!section.isEmpty() && section.hasAny(AbstractBlockState::hasBlockEntity)) {
                                int sectionY = bottomSectionY + sectionIndex << 4;
                                for (int y = 0; y < 16; y++) {
                                    for (int z = 0; z < 16; z++) {
                                        for (int x = 0; x < 16; x++) {
                                            BlockState blockState = section.getBlockState(x, y, z);
                                            if (blockState.hasBlockEntity() && blockState.getBlock() instanceof BlockEntityProvider blockEntityProvider) {
                                                mutable.set(startX + x, sectionY + y, startZ + z);
                                                try {
                                                    BlockEntity blockEntity = blockEntityProvider.createBlockEntity(mutable.toImmutable(), blockState);
                                                    if (blockEntity != null) {
                                                        this.record(mutable, blockEntity.getType());
                                                    }
                                                } catch (Exception exception) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    static {
        MAX_ENTRIES = 8192;
        OTHER = "other";
    }
}
