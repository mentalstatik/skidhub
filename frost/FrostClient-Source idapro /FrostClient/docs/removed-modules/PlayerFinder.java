package com.zenya.module.modules.smps;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.SectionSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import net.minecraft.block.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.*;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;

import java.awt.Color;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.*;
import java.util.concurrent.ConcurrentLinkedQueue;

/** Finds loaded chunks containing underground redstone or live player activity. */
public final class PlayerFinder extends Module {
    private final Setting<Integer> scanDelay = new Setting<>("Scan Delay Ticks", 4, 1, 40);
    private final Setting<Integer> updateThreshold = new Setting<>("Update Score Threshold", 3, 1, 20);
    private final Setting<Integer> alertCooldown = new Setting<>("Alert Cooldown Seconds", 60, 10, 600);
    private final Setting<Boolean> showScanned = new Setting<>("Show Scanned Chunks", true);
    private final Setting<Integer> plateY = new Setting<>("Plate Y", 16, -64, 128);
    private final Setting<Color> scannedColor = new Setting<>("Scanned Color", new Color(40, 220, 90, 115));
    private final Setting<Color> foundColor = new Setting<>("Found Color", new Color(255, 45, 45, 210));

    private final Map<Long, Snapshot> baseline = new HashMap<>();
    private final Map<Long, Finding> findings = new HashMap<>();
    private final Map<Long, Long> lastAlerts = new HashMap<>();
    private final ArrayDeque<Long> scanQueue = new ArrayDeque<>();
    private final Queue<PacketSignal> packetSignals = new ConcurrentLinkedQueue<>();
    private int ticks, lastCenterX = Integer.MIN_VALUE, lastCenterZ = Integer.MIN_VALUE;
    private boolean dirty;
    private Object worldIdentity;

    public PlayerFinder() {
        super("Player Finder", Category.SMPS);
        setDescription("Marks loaded chunks containing underground redstone or live player activity.");
        addSetting(new SectionSetting("Detection"));
        addSetting(scanDelay); addSetting(updateThreshold); addSetting(alertCooldown);
        addSetting(new SectionSetting("Rendering"));
        addSetting(showScanned); addSetting(plateY); addSetting(scannedColor); addSetting(foundColor);
    }

    private Path cacheFile() {
        return mc.runDirectory.toPath().resolve("config").resolve("frost").resolve("player-finder.jsonl");
    }

    @Override public void onEnable() {
        baseline.clear(); findings.clear(); lastAlerts.clear(); scanQueue.clear(); packetSignals.clear();
        loadCache(); ticks = 0; lastCenterX = lastCenterZ = Integer.MIN_VALUE;
        worldIdentity = mc.world;
        message("Scanning loaded Overworld chunks below Y=0. Red chunks contain probable activity.");
    }

    @Override public void onDisable() { saveCache(); clearRuntime(); }
    @Override public void onWorldChange() { saveCache(); clearRuntime(); worldIdentity = mc.world; }

    private void clearRuntime() {
        findings.clear(); lastAlerts.clear(); scanQueue.clear(); packetSignals.clear();
        lastCenterX = lastCenterZ = Integer.MIN_VALUE;
    }

    private boolean overworld() {
        return mc.player != null && mc.world != null && mc.world.getRegistryKey() == World.OVERWORLD;
    }

    @Override public void onTick() {
        if (!overworld()) return;
        if (worldIdentity != mc.world) { onWorldChange(); worldIdentity = mc.world; }
        ChunkPos center = mc.player.getChunkPos();
        if (center.x != lastCenterX || center.z != lastCenterZ || scanQueue.isEmpty()) refill(center);
        if (++ticks % scanDelay.getValue() == 0 && !scanQueue.isEmpty()) scan(scanQueue.removeFirst());
        PacketSignal signal;
        while ((signal = packetSignals.poll()) != null) flag(new ChunkPos(signal.pos).toLong(), signal.score, -1, signal.reason);
        if (ticks % 20 == 0) {
            for (var player : mc.world.getPlayers()) {
                if (player == mc.player || player.isSpectator() || !player.isAlive()) continue;
                flag(player.getChunkPos().toLong(), 100, -1, "visible player: " + player.getName().getString());
            }
        }
        if (dirty && ticks % 200 == 0) saveCache();
    }

    private void refill(ChunkPos center) {
        lastCenterX = center.x; lastCenterZ = center.z; scanQueue.clear();
        for (int dz = -9; dz < 9; dz++) for (int dx = -9; dx < 9; dx++) {
            int cx = center.x + dx, cz = center.z + dz;
            if (mc.world.getChunkManager().getWorldChunk(cx, cz, false) != null)
                scanQueue.addLast(ChunkPos.toLong(cx, cz));
        }
    }

    private void scan(long key) {
        int cx = ChunkPos.getPackedX(key), cz = ChunkPos.getPackedZ(key);
        WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(cx, cz, false);
        if (chunk == null) return;
        long hash = 0xcbf29ce484222325L;
        int components = 0;
        List<String> examples = new ArrayList<>();
        BlockPos.Mutable pos = new BlockPos.Mutable();
        int maxY = Math.min(-1, mc.world.getTopYInclusive());
        for (int y = mc.world.getBottomY(); y <= maxY; y++) for (int z = 0; z < 16; z++) for (int x = 0; x < 16; x++) {
            pos.set((cx << 4) + x, y, (cz << 4) + z);
            BlockState state = chunk.getBlockState(pos);
            if (!redstone(state)) continue;
            components++;
            hash ^= ((long) Block.getRawIdFromState(state) << 32) ^ pos.asLong();
            hash *= 0x100000001b3L;
            if (examples.size() < 4) examples.add(Registries.BLOCK.getId(state.getBlock()) + "@" + pos.toShortString());
        }
        for (var entity : chunk.getBlockEntities().values()) {
            if (entity.getPos().getY() >= 0) continue;
            components++;
            hash ^= entity.getPos().asLong() ^ Registries.BLOCK_ENTITY_TYPE.getRawId(entity.getType());
            hash *= 0x100000001b3L;
            if (examples.size() < 4) examples.add("block entity " + Registries.BLOCK_ENTITY_TYPE.getId(entity.getType()));
        }
        Snapshot previous = baseline.put(key, new Snapshot(hash, components));
        boolean changed = previous != null && (previous.hash != hash || previous.components != components);
        if (components > 0 || changed) flag(key, components > 0 ? 5 : 2, components,
                components > 0 ? "underground machinery: " + String.join(", ", examples) : "cached signature changed");
        if (baseline.size() > 10_000) baseline.remove(baseline.keySet().iterator().next());
        dirty = true;
    }

    @Override public void onPacketReceive(Packet<?> packet) {
        if (!isEnabled() || mc.world == null) return;
        if (packet instanceof BlockUpdateS2CPacket update) inspectUpdate(update.getPos(), update.getState());
        else if (packet instanceof ChunkDeltaUpdateS2CPacket update)
            update.visitUpdates(this::inspectUpdate);
        else if (packet instanceof BlockEventS2CPacket event && event.getPos().getY() < 0 && redstone(event.getBlock().getDefaultState()))
            enqueue(event.getPos(), 4, "redstone block event");
        else if (packet instanceof BlockEntityUpdateS2CPacket update && update.getPos().getY() < 0)
            enqueue(update.getPos(), 3, "block entity update");
        else if (packet instanceof PlaySoundS2CPacket sound && sound.getY() < 0) {
            String id = Registries.SOUND_EVENT.getId(sound.getSound().value()).toString();
            if (id.contains("piston") || id.contains("dispenser") || id.contains("comparator")
                    || id.contains("tripwire") || id.contains("lever") || id.contains("button")
                    || id.contains("pressure_plate") || id.contains("crafter") || id.contains("sculk_sensor"))
                enqueue(BlockPos.ofFloored(sound.getX(), sound.getY(), sound.getZ()), 2, "redstone sound: " + id);
        } else if (packet instanceof ParticleS2CPacket particle && particle.getY() < 0) {
            String id = Registries.PARTICLE_TYPE.getId(particle.getParameters().getType()).toString();
            if (id.contains("dust") || id.contains("electric_spark") || id.contains("sculk_charge"))
                enqueue(BlockPos.ofFloored(particle.getX(), particle.getY(), particle.getZ()), 1, "redstone particle: " + id);
        }
    }

    private void inspectUpdate(BlockPos pos, BlockState incoming) {
        if (pos.getY() >= 0 || mc.world == null) return;
        if (redstone(incoming) || redstone(mc.world.getBlockState(pos)))
            enqueue(pos, signalWeight(incoming), "redstone update: " + Registries.BLOCK.getId(incoming.getBlock()));
    }

    private void enqueue(BlockPos pos, int score, String reason) {
        if (packetSignals.size() < 2048) packetSignals.offer(new PacketSignal(pos.toImmutable(), score, reason));
    }

    private void flag(long key, int addScore, int components, String reason) {
        Finding old = findings.get(key);
        int score = Math.min(100, (old == null ? 0 : old.score) + addScore);
        int count = components < 0 && old != null ? old.components : Math.max(components, 0);
        findings.put(key, new Finding(score, count, System.currentTimeMillis(), reason));
        boolean probable = count > 0 || score >= updateThreshold.getValue();
        long now = System.currentTimeMillis(), last = lastAlerts.getOrDefault(key, 0L);
        if (probable && now - last >= alertCooldown.getValue() * 1000L) {
            lastAlerts.put(key, now);
            message("Probable activity near chunk " + ChunkPos.getPackedX(key) + ", " + ChunkPos.getPackedZ(key) + " (" + reason + ")");
        }
    }

    private static int signalWeight(BlockState state) {
        Block block = state.getBlock();
        if (block instanceof RedstoneWireBlock || block instanceof RepeaterBlock || block instanceof ComparatorBlock) return 2;
        if (block instanceof ObserverBlock || block instanceof PistonBlock || block instanceof DispenserBlock) return 3;
        return 1;
    }

    public static boolean redstone(BlockState state) {
        Block block = state.getBlock();
        return block instanceof RedstoneWireBlock || block instanceof RedstoneTorchBlock
                || block instanceof RepeaterBlock || block instanceof ComparatorBlock || block instanceof ObserverBlock
                || block instanceof PistonBlock || block instanceof DispenserBlock || block instanceof HopperBlock
                || block instanceof LeverBlock || block instanceof ButtonBlock || block instanceof AbstractPressurePlateBlock
                || block instanceof TripwireBlock || block instanceof TripwireHookBlock || block instanceof SculkSensorBlock
                || block instanceof DaylightDetectorBlock || block instanceof NoteBlock
                || block == Blocks.REDSTONE_BLOCK || block == Blocks.TARGET;
    }

    @Override public void onRender(MatrixStack matrices, float tickDelta) {
        if (!overworld()) return;
        var camera = RenderUtils.getCamera();
        if (camera == null) return;
        var cam = RenderUtils.getCameraPos(camera);
        var batch = RenderUtils.beginVisualBatch(matrices);
        ChunkPos center = mc.player.getChunkPos();
        for (int dz = -9; dz < 9; dz++) for (int dx = -9; dx < 9; dx++) {
            int cx = center.x + dx, cz = center.z + dz;
            if (mc.world.getChunkManager().getWorldChunk(cx, cz, false) == null) continue;
            Finding finding = findings.get(ChunkPos.toLong(cx, cz));
            boolean found = finding != null && (finding.components > 0 || finding.score >= updateThreshold.getValue());
            if (!showScanned.getValue() && !found) continue;
            Color line = found ? foundColor.getValue() : scannedColor.getValue();
            Color fill = new Color(line.getRed(), line.getGreen(), line.getBlue(), Math.min(45, line.getAlpha() / 4));
            double x = (cx << 4) - cam.x, z = (cz << 4) - cam.z, y = plateY.getValue() - cam.y;
            batch.renderFilledBox(x, y, z, x + 16, y + .08, z + 16, fill);
            batch.renderOutlineBox(x, y, z, x + 16, y + .08, z + 16, line);
            if (found) batch.renderOutlineBox(x, mc.world.getBottomY() - cam.y, z, x + 16, -cam.y, z + 16, line);
        }
        batch.flush();
    }

    private void loadCache() {
        Path path = cacheFile();
        if (!Files.isRegularFile(path)) return;
        try {
            for (String line : Files.readAllLines(path, StandardCharsets.UTF_8)) {
                JsonObject json = JsonParser.parseString(line).getAsJsonObject();
                baseline.put(json.get("chunk").getAsLong(), new Snapshot(json.get("hash").getAsLong(), json.get("components").getAsInt()));
            }
        } catch (Exception e) { message("Cache could not be read; starting fresh."); }
    }

    private void saveCache() {
        if (!dirty && Files.exists(cacheFile())) return;
        try {
            Files.createDirectories(cacheFile().getParent());
            List<String> lines = new ArrayList<>(baseline.size());
            for (var entry : baseline.entrySet()) {
                JsonObject json = new JsonObject();
                json.addProperty("chunk", entry.getKey()); json.addProperty("hash", entry.getValue().hash);
                json.addProperty("components", entry.getValue().components); lines.add(json.toString());
            }
            Files.write(cacheFile(), lines, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            dirty = false;
        } catch (Exception e) { message("Cache could not be saved."); }
    }

    private void message(String text) {
        if (mc.player != null) mc.player.sendMessage(Text.literal("[Player Finder] " + text), false);
    }

    private record Snapshot(long hash, int components) {}
    private record Finding(int score, int components, long lastSeen, String reason) {}
    private record PacketSignal(BlockPos pos, int score, String reason) {}
}
