package com.zenya.module.modules.smps;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.ModuleManager;
import com.zenya.module.modules.render.BlockESP;
import com.zenya.module.modules.render.StorageESP;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;

import java.awt.Color;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Packet-first block entity inspector. Chunk block-entity payloads are decoded
 * directly so entries are captured even before the client world constructs them.
 */
public final class BlockEntityDebug extends Module {
    /** Outermost ESP layer: exactly the full one-block hitbox. */
    private static final double MARKER_INSET = 0.0D;
    /** Only block entities at or below this Y level are tracked and drawn. */
    private static final int MAX_TRACKED_Y = 32;
    private static final Color DEFAULT_STORAGE_CHEST_COLOR = new Color(150,85,3);

    private final Setting<Integer> renderDistance = new Setting<>("Render Distance", 256, 16, 512);
    private final Setting<Integer> opacity = new Setting<>("Block Alpha", 110, 0, 255);
    private final Setting<Boolean> tracers = new Setting<>("Tracers", true);
    private final Setting<Boolean> coordinateTracers = new Setting<>("Coordinate Based Tracers", false);
    private final Setting<Integer> tracerAlpha = new Setting<>("Tracer Alpha", 255, 0, 255);
    private final Setting<Boolean> chests = new Setting<>("Chests", true);
    private final Setting<Boolean> signs = new Setting<>("Signs", true);
    private final Setting<Boolean> barrels = new Setting<>("Barrels", true);
    private final Setting<Boolean> shulkers = new Setting<>("Shulker Boxes", true);
    private final Setting<Boolean> furnaces = new Setting<>("Furnaces", true);
    private final Setting<Boolean> hoppers = new Setting<>("Hoppers", true);
    private final Setting<Boolean> spawners = new Setting<>("Spawners", true);
    private final Setting<Boolean> beacons = new Setting<>("Beacons", true);
    private final Setting<Boolean> beds = new Setting<>("Beds", true);
    private final Setting<Boolean> utility = new Setting<>("Utility Blocks", true);
    private final Setting<Boolean> portals = new Setting<>("Portals", true);
    private final Setting<Boolean> decorative = new Setting<>("Decorative", true);
    private final Setting<Boolean> other = new Setting<>("Other Block Entities", true);

    private final Map<Long, DebugEntry> entries = new ConcurrentHashMap<>();
    private int scanTicker;

    public BlockEntityDebug() {
        super("Block Entity Debug", Category.SMPS);
        setDescription("Catches block-entity and block-NBT packets, then marks their exact coordinates.");
        addSetting(renderDistance);
        addSetting(opacity);
        addSetting(tracers);
        addSetting(coordinateTracers);
        addSetting(tracerAlpha);
        addSetting(chests);
        addSetting(signs);
        addSetting(barrels);
        addSetting(shulkers);
        addSetting(furnaces);
        addSetting(hoppers);
        addSetting(spawners);
        addSetting(beacons);
        addSetting(beds);
        addSetting(utility);
        addSetting(portals);
        addSetting(decorative);
        addSetting(other);
    }

    @Override
    public void onEnable() {
        clear();
        scanLoadedBlockEntities();
    }

    @Override
    public void onDisable() {
        clear();
    }

    @Override
    public void onWorldChange() {
        clear();
    }

    @Override
    public void onTick() {
        if (mc.world == null || mc.player == null) {
            return;
        }
        if (++scanTicker >= 40) {
            scanTicker = 0;
            scanLoadedBlockEntities();
        }
    }

    @Override
    public void onPacketReceive(Packet<?> packet) {
        if (packet instanceof ChunkDataS2CPacket chunkData) {
            chunkData.getChunkData().getBlockEntities(chunkData.getChunkX(), chunkData.getChunkZ())
                    .accept((pos, type, nbt) -> remember(pos, type, nbt));
            return;
        }
        if (packet instanceof BlockEntityUpdateS2CPacket update) {
            remember(update.getPos(), update.getBlockEntityType(), update.getNbt());
            return;
        }
    }

    @Override
    public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.world == null || mc.player == null || entries.isEmpty()) return;

        Camera camera = RenderUtils.getCamera();
        if (camera == null) return;

        Vec3d cameraPos = RenderUtils.getCameraPos(camera);
        float tracerPixelWidth = 1.5F;
        double maxDistanceSq = (double) renderDistance.getValue() * renderDistance.getValue();

        RenderUtils.WorldBatch batch = RenderUtils.beginWorldBatch(matrices);
        Vec3d tracerStart = RenderUtils.getTracerStart(batch, cameraPos, tickDelta, coordinateTracers.getValue());
        boolean layeredEsp=com.zenya.utils.EspOverlap.active();
        Module blockModule=ModuleManager.INSTANCE.getModuleByName("Block ESP");
        BlockESP blockEsp=blockModule instanceof BlockESP value?value:null;
        Module storageModule=ModuleManager.INSTANCE.getModuleByName("Storage ESP");
        StorageESP storageEsp=storageModule instanceof StorageESP value?value:null;
        DebugEntry[] frameEntries = entries.values().toArray(DebugEntry[]::new);
        for (DebugEntry entry : frameEntries) {
            if (!isTypeEnabled(entry.type())) continue;
            BlockPos pos = entry.pos();
            if (pos.getY() > MAX_TRACKED_Y) continue;
            double x = pos.getX() - cameraPos.x;
            double y = pos.getY() - cameraPos.y;
            double z = pos.getZ() - cameraPos.z;
            double cx = x + 0.5D;
            double cy = y + 0.5D;
            double cz = z + 0.5D;
            if (cx * cx + cy * cy + cz * cz > maxDistanceSq) continue;

            Color base = getEntryColor(entry, opacity.getValue());
            com.zenya.utils.EspOverlap.box(batch,
                    x + MARKER_INSET, y + MARKER_INSET, z + MARKER_INSET,
                    x + 1.0D - MARKER_INSET, y + 1.0D - MARKER_INSET, z + 1.0D - MARKER_INSET,
                    base,layeredEsp
            );

            net.minecraft.block.Block liveBlock=mc.world.getBlockState(pos).getBlock();
            // Every visible debug marker owns a tracer. Block entities are a
            // bounded set supplied by loaded chunks, so silently truncating
            // this list only leaves apparently random boxes disconnected.
            if (tracers.getValue()) {
                Color tracerColor = new Color(base.getRed(), base.getGreen(), base.getBlue(), tracerAlpha.getValue());
                RenderUtils.renderTracer(batch, tracerColor, tracerStart, new Vec3d(cx, cy, cz), tracerPixelWidth);
            }
        }
        batch.flush();
    }

    private void scanLoadedBlockEntities() {
        if (mc.world == null || mc.player == null) return;
        int radius = Math.min(mc.options.getClampedViewDistance(), renderDistance.getValue() / 16 + 1);
        ChunkPos center = mc.player.getChunkPos();
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(center.x + dx, center.z + dz, false);
                if (chunk == null) continue;
                for (BlockEntity blockEntity : chunk.getBlockEntities().values()) {
                    rememberLoaded(blockEntity);
                }
            }
        }
    }

    private void remember(BlockPos pos, BlockEntityType<?> type, NbtCompound nbt) {
        if (pos == null || pos.getY() > MAX_TRACKED_Y) return;
        BlockPos immutable = pos.toImmutable();
        if (type == null && mc.world != null) {
            BlockEntity live = mc.world.getBlockEntity(immutable);
            if (live != null) type = live.getType();
        }
        // A coordinate is never admitted unless the server packet or live
        // world confirms that it is an actual block entity.
        if (type == null) return;
        BlockEntityType<?> confirmedType = type;
        NbtCompound copy = nbt == null ? null : nbt.copy();
        entries.compute(immutable.asLong(), (key, previous) -> new DebugEntry(
                immutable,
                confirmedType,
                copy != null ? copy : previous == null ? null : previous.nbt()
        ));
    }

    private void rememberLoaded(BlockEntity blockEntity) {
        BlockPos pos = blockEntity.getPos().toImmutable();
        if (pos.getY() > MAX_TRACKED_Y) return;
        entries.compute(pos.asLong(), (key, previous) -> {
            if (previous == null) return new DebugEntry(pos, blockEntity.getType(), null);
            if (previous.type() == null) return new DebugEntry(pos, blockEntity.getType(), previous.nbt());
            return previous;
        });
    }

    private Color getEntryColor(DebugEntry entry, int alpha) {
        if (!isChest(entry.type())) return new Color(255, 255, 255, alpha);
        return new Color(
                DEFAULT_STORAGE_CHEST_COLOR.getRed(),
                DEFAULT_STORAGE_CHEST_COLOR.getGreen(),
                DEFAULT_STORAGE_CHEST_COLOR.getBlue(),
                alpha
        );
    }

    private boolean isChest(BlockEntityType<?> type) {
        return type == BlockEntityType.CHEST
                || type == BlockEntityType.TRAPPED_CHEST
                || type == BlockEntityType.ENDER_CHEST;
    }

    /** Keeps the filter mapping string-based so newly mapped Minecraft versions
     * do not lose an entire category when Mojang adds another block-entity class. */
    private boolean isTypeEnabled(BlockEntityType<?> type) {
        if (type == null) return other.getValue();
        String id = Registries.BLOCK_ENTITY_TYPE.getId(type).getPath();
        if (id.contains("chest")) return chests.getValue();
        if (id.contains("sign")) return signs.getValue();
        if (id.contains("barrel")) return barrels.getValue();
        if (id.contains("shulker")) return shulkers.getValue();
        if (id.contains("furnace") || id.contains("smoker") || id.contains("blast_furnace")) return furnaces.getValue();
        if (id.contains("hopper")) return hoppers.getValue();
        if (id.contains("spawner")) return spawners.getValue();
        if (id.contains("beacon")) return beacons.getValue();
        if (id.contains("bed")) return beds.getValue();
        if (id.contains("portal") || id.contains("gateway")) return portals.getValue();
        if (id.contains("banner") || id.contains("skull") || id.contains("pot") || id.contains("jukebox")) return decorative.getValue();
        if (id.contains("brewing") || id.contains("enchant") || id.contains("lectern")
                || id.contains("campfire") || id.contains("bell") || id.contains("conduit")
                || id.contains("command") || id.contains("structure") || id.contains("jigsaw")
                || id.contains("vault") || id.contains("crafter") || id.contains("trial")) return utility.getValue();
        return other.getValue();
    }

    private void clear() {
        entries.clear();
        scanTicker = 0;
    }

    private record DebugEntry(BlockPos pos, BlockEntityType<?> type, NbtCompound nbt) {
    }
}
