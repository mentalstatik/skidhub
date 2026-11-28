package com.zenya.module.modules.donut;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.utils.ChunkDebugToast;
import com.zenya.utils.RenderUtils;
import java.awt.Color;
import java.util.*;
import net.minecraft.block.*;
import net.minecraft.block.entity.BeehiveBlockEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.passive.PolarBearEntity;
import net.minecraft.registry.tag.*;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.*;
import net.minecraft.world.chunk.WorldChunk;

/** Loaded-chunk heuristics, scanned incrementally on the client thread. */
public final class ChunkDebug extends Module {
  private static final int RADIUS = 3, MAX_MARKERS = 64, BLOCK_BUDGET = 8192;
  private static final double RENDER_Y = 63;
  private static final Color MARKER_COLOR = new Color(70, 225, 118);
  private final Setting<Integer> opacity = new Setting<>("Opacity", 30, 0, 100);
  private final Setting<Double> thickness = new Setting<>("Thickness", .16, .04, .5);
  private final Setting<Boolean> andesiteDetection = new Setting<>("Andesite", true);
  private final Setting<Integer> minAndesiteCount = new Setting<>("Min Andesite Count", 12, 3, 64);
  private final Setting<Integer> straightLineMinimum = new Setting<>("Straight Line Minimum", 3, 3, 12);
  private final Setting<Integer> neighborSearchRadius = new Setting<>("Neighbor Search Radius", 5, 1, 12);
  private final Setting<Integer> minDetect = new Setting<>("Min Detect", 5, 1, 10);
  private final Setting<Integer> andesiteYMin = new Setting<>("Andesite Y Min", -64, -64, 320);
  private final Setting<Integer> andesiteYMax = new Setting<>("Andesite Y Max", 96, -64, 320);
  private final Setting<Boolean> debugRendering = new Setting<>("Debug Rendering", false);
  private final ArrayDeque<ChunkPos> pending = new ArrayDeque<>();
  private final LinkedHashMap<ChunkPos, Marker> markers = new LinkedHashMap<>();
  private final LinkedHashSet<Long> accepted = new LinkedHashSet<>();

  private record Marker(long created) {}

  private record Detection(ChunkPos pos, String reason) {}

  private final ArrayList<Detection> detections = new ArrayList<>();
  private Scan scan;
  private long nextCycle, lastMark;
  private Object world;

  public ChunkDebug() {
    super("Chunk Finder V1", Category.DONUT);
    addSetting(opacity);
    addSetting(thickness);
    addSetting(andesiteDetection); addSetting(minAndesiteCount); addSetting(straightLineMinimum);
    minAndesiteCount.visibleWhen(andesiteDetection::getValue);
    straightLineMinimum.visibleWhen(andesiteDetection::getValue);
    neighborSearchRadius.visibleWhen(andesiteDetection::getValue);
    minDetect.visibleWhen(andesiteDetection::getValue);
    andesiteYMin.visibleWhen(andesiteDetection::getValue);
    andesiteYMax.visibleWhen(andesiteDetection::getValue);
    debugRendering.visibleWhen(andesiteDetection::getValue);
    addSetting(neighborSearchRadius); addSetting(minDetect); addSetting(andesiteYMin); addSetting(andesiteYMax); addSetting(debugRendering);
    setDescription("Finds cached loaded-chunk anomalies and geometric player-like block patterns.");
  }

  @Override
  public void onEnable() {
    clear();
    world = mc.world;
  }

  @Override
  public void onDisable() {
    clear();
  }

  @Override
  public void onWorldChange() {
    clear();
  }

  private void clear() {
    pending.clear();
    detections.clear();
    markers.clear();
    accepted.clear();
    scan = null;
    nextCycle = lastMark = 0;
    world = null;
  }

  @Override
  public void onTick() {
    if (mc.player == null || mc.world == null) {
      clear();
      return;
    }
    if (world != mc.world) {
      clear();
      world = mc.world;
    }
    long now = System.currentTimeMillis();
    ChunkPos center = mc.player.getChunkPos();
    markers
        .keySet()
        .removeIf(
            p ->
                Math.abs(p.x - center.x) > mc.options.getViewDistance().getValue() + 2
                    || Math.abs(p.z - center.z) > mc.options.getViewDistance().getValue() + 2
                    || loaded(p) == null);
    if (scan == null && pending.isEmpty()) {
      if (now < nextCycle) return;
      nextCycle = now + 2000;
      detections.clear();
      ArrayList<ChunkPos> candidates = new ArrayList<>();
      for (int x = -RADIUS; x <= RADIUS; x++)
        for (int z = -RADIUS; z <= RADIUS; z++) {
          ChunkPos p = new ChunkPos(center.x + x, center.z + z);
          if (!accepted.contains(p.toLong()) && loaded(p) != null) candidates.add(p);
        }
      candidates.sort(
          Comparator.comparingInt(
              p -> (p.x - center.x) * (p.x - center.x) + (p.z - center.z) * (p.z - center.z)));
      pending.addAll(candidates);
      scanPolarBears();
    }
    long deadline = System.nanoTime() + 1_500_000L;
    int reads = 0;
    while (reads < BLOCK_BUDGET && System.nanoTime() < deadline) {
      if (scan == null) {
        ChunkPos p = pending.poll();
        if (p == null) {
          publishDetections();
          break;
        }
        WorldChunk chunk = loaded(p);
        if (chunk == null) continue;
        scan = new Scan(p, chunk);
      }
      if (loaded(scan.pos) != scan.chunk
          || Math.abs(scan.pos.x - center.x) > RADIUS
          || Math.abs(scan.pos.z - center.z) > RADIUS) {
        scan = null;
        continue;
      }
      var sections = scan.chunk.getSectionArray();
      if (scan.section >= sections.length) {
        String reason = scan.signals.reason();
        if (reason != null) detections.add(new Detection(scan.pos, reason));
        if (andesiteDetection.getValue()) {
          AndesiteAnalyzer.Result result = scan.signals.andesite.analyze(
              minAndesiteCount.getValue(), straightLineMinimum.getValue(),
              neighborSearchRadius.getValue(), minDetect.getValue());
          if (result != null) detections.add(new Detection(scan.pos, result.reason()));
        }
        scan = null;
        continue;
      }
      var section = sections[scan.section];
      int bottom = scan.chunk.getBottomY() + scan.section * 16;
      if (scan.index == 0
          && (section == null || section.isEmpty() || !section.hasAny(s -> relevant(s, bottom)))) {
        scan.section++;
        continue;
      }
      int stop = Math.min(4096, scan.index + 256);
      for (; scan.index < stop; scan.index++) {
        int x = scan.index & 15, z = (scan.index >> 4) & 15, y = (scan.index >> 8) & 15;
        accept(scan, section.getBlockState(x, y, z), bottom + y, x, z);
        reads++;
      }
      if (scan.index == 4096) {
        scan.index = 0;
        scan.section++;
      }
    }
    if (scan == null && pending.isEmpty()) publishDetections();
  }

  private WorldChunk loaded(ChunkPos p) {
    WorldChunk c = mc.world.getChunkManager().getWorldChunk(p.x, p.z, false);
    return c == null || c.isEmpty() ? null : c;
  }

  private static boolean relevant(BlockState s, int bottom) {
    return s.isOf(Blocks.KELP)
        || s.isOf(Blocks.SUGAR_CANE)
        || s.isOf(Blocks.SWEET_BERRY_BUSH)
        || s.isOf(Blocks.TALL_SEAGRASS)
        || s.isOf(Blocks.REPEATER)
        || s.isOf(Blocks.VINE)
        || s.isOf(Blocks.GLOW_LICHEN)
        || (bottom <= 31 && s.isOf(Blocks.SEAGRASS))
        || s.isOf(Blocks.ANDESITE) || s.isOf(Blocks.POINTED_DRIPSTONE) || s.isOf(Blocks.DRIPSTONE_BLOCK)
        || s.isOf(Blocks.MOSS_BLOCK) || s.isOf(Blocks.MOSS_CARPET)
        || light(s.getBlock()) || activity(s.getBlock())
        || (bottom <= 50 && bottom + 15 >= 0 && s.isOf(Blocks.COBBLED_DEEPSLATE))
        || (bottom <= 63
            && bottom + 15 >= 0
            && s.isOf(Blocks.DEEPSLATE)
            && s.get(Properties.AXIS) != Direction.Axis.Y)
        || (bottom <= 1 && bottom + 15 >= -1 && light(s.getBlock()));
  }

  private void accept(Scan scan, BlockState s, int y, int x, int z) {
    var c = scan.signals;
    BlockPos absolute = new BlockPos(scan.pos.getStartX() + x, y, scan.pos.getStartZ() + z);
    if (andesiteDetection.getValue() && y >= Math.min(andesiteYMin.getValue(), andesiteYMax.getValue())
        && y <= Math.max(andesiteYMin.getValue(), andesiteYMax.getValue()) && s.isOf(Blocks.ANDESITE)) c.andesite.addAndesite(absolute);
    if (activity(s.getBlock())) c.andesite.addActivity(absolute);
    if (s.isOf(Blocks.POINTED_DRIPSTONE) || s.isOf(Blocks.DRIPSTONE_BLOCK)) c.dripstone++;
    if (s.isOf(Blocks.MOSS_BLOCK) || s.isOf(Blocks.MOSS_CARPET)) c.moss++;
    if (light(s.getBlock())) {
      c.artificialLights++;
      int radius = neighborSearchRadius.getValue();
      for (var player : mc.world.getPlayers()) if (player.squaredDistanceTo(Vec3d.ofCenter(absolute)) <= radius * radius) { c.lightNearPlayer = true; break; }
    }
    if (!c.tallKelp && s.isOf(Blocks.KELP))
      c.tallKelp = columnAtLeast(scan, x, y, z, Blocks.KELP_PLANT, 24);
    if (!c.tallSugarCane && s.isOf(Blocks.SUGAR_CANE))
      c.tallSugarCane = columnAtLeast(scan, x, y, z, Blocks.SUGAR_CANE, 16);
    if (s.isOf(Blocks.SWEET_BERRY_BUSH) && s.get(SweetBerryBushBlock.AGE) == 3) c.grownBerries++;
    if (s.isOf(Blocks.TALL_SEAGRASS)) c.tallSeagrass++;
    if (s.isOf(Blocks.REPEATER)) {
      c.repeaters++;
      if (s.get(RepeaterBlock.POWERED)) c.poweredRepeaters++;
    }
    if (y >= -1 && y <= 1 && light(s.getBlock())) c.light = true;
    if (y >= 0 && y <= 50 && s.isOf(Blocks.COBBLED_DEEPSLATE)) c.cobbled++;
    if (y >= 0 && y <= 63 && s.isOf(Blocks.DEEPSLATE) && s.get(Properties.AXIS) != Direction.Axis.Y)
      c.rotated++;
    if (s.isOf(Blocks.VINE)) c.vines++;
    if (y <= 31) {
      if (s.isOf(Blocks.SEAGRASS) || s.isOf(Blocks.TALL_SEAGRASS)) c.seagrass++;
    }
    if (!c.lichenNearPlayer && s.isOf(Blocks.GLOW_LICHEN))
      for (var player : mc.world.getPlayers()) {
        if (player == mc.player) continue;
        double dx = player.getX() - (scan.pos.getStartX() + x + .5),
            dz = player.getZ() - (scan.pos.getStartZ() + z + .5);
        if (dx * dx + dz * dz <= 112 * 112) {
          c.lichenNearPlayer = true;
          break;
        }
      }
  }

  private static boolean columnAtLeast(Scan scan, int x, int y, int z, Block body, int height) {
    if (y - height + 1 < scan.chunk.getBottomY()) return false;
    BlockPos.Mutable pos = new BlockPos.Mutable();
    for (int offset = 1; offset < height; offset++) {
      pos.set(scan.pos.getStartX() + x, y - offset, scan.pos.getStartZ() + z);
      if (!scan.chunk.getBlockState(pos).isOf(body)) return false;
    }
    return true;
  }

  private static boolean light(Block b) {
    return b == Blocks.TORCH
        || b == Blocks.WALL_TORCH
        || b == Blocks.SOUL_TORCH
        || b == Blocks.SOUL_WALL_TORCH
        || b == Blocks.LANTERN
        || b == Blocks.SOUL_LANTERN
        || b == Blocks.GLOWSTONE
        || b == Blocks.SHROOMLIGHT
        || b == Blocks.SEA_LANTERN
        || b == Blocks.JACK_O_LANTERN
        || b == Blocks.CAMPFIRE
        || b == Blocks.SOUL_CAMPFIRE
        || b == Blocks.REDSTONE_LAMP
        || b == Blocks.END_ROD
        || b == Blocks.CRYING_OBSIDIAN
        || b == Blocks.OCHRE_FROGLIGHT
        || b == Blocks.VERDANT_FROGLIGHT
        || b == Blocks.PEARLESCENT_FROGLIGHT;
  }

  private static boolean activity(Block b) {
    return light(b) || b == Blocks.COBBLESTONE || b == Blocks.COBBLED_DEEPSLATE
        || b == Blocks.REDSTONE_WIRE || b == Blocks.REPEATER || b == Blocks.COMPARATOR
        || b == Blocks.PISTON || b == Blocks.STICKY_PISTON || b == Blocks.HOPPER
        || b == Blocks.CHEST || b == Blocks.TRAPPED_CHEST || b == Blocks.BARREL
        || b == Blocks.FURNACE || b == Blocks.BLAST_FURNACE || b == Blocks.SMOKER
        || b == Blocks.CRAFTING_TABLE || b == Blocks.RAIL || b == Blocks.POWERED_RAIL
        || b == Blocks.DETECTOR_RAIL || b == Blocks.ACTIVATOR_RAIL;
  }

  private void scanPolarBears() {
    var bears =
        mc.world.getEntitiesByClass(
            PolarBearEntity.class,
            mc.player.getBoundingBox().expand(48, 128, 48),
            PolarBearEntity::isAlive);
    if (bears.size() < 2) return;
    for (var bear : bears) {
      var pos = bear.getBlockPos();
      var biome = mc.world.getBiome(pos);
      boolean found =
          biome.isIn(BiomeTags.IS_OCEAN)
              || biome.isIn(BiomeTags.SPAWNS_SNOW_FOXES)
              || biome.isIn(BiomeTags.POLAR_BEARS_SPAWN_ON_ALTERNATE_BLOCKS);
      int ice = 0;
      if (!found)
        for (int x = -3; x <= 3; x++)
          for (int z = -3; z <= 3; z++) {
            var b = mc.world.getBlockState(pos.add(x, 0, z)).getBlock();
            if (b == Blocks.ICE
                || b == Blocks.PACKED_ICE
                || b == Blocks.BLUE_ICE
                || b == Blocks.SNOW_BLOCK
                || b == Blocks.POWDER_SNOW) ice++;
          }
      if (found || ice >= 5) {
        detections.add(new Detection(new ChunkPos(pos), "Polar bears"));
        return;
      }
    }
  }

  private void publishDetections() {
    detections.sort(Comparator.comparingInt(d -> priority(d.reason)));
    for (Detection detection : detections) {
      boolean urgent = priority(detection.reason) < 5 || detection.reason.equals("Repeaters");
      if (mark(detection.pos, detection.reason, urgent)) break;
    }
    detections.clear();
  }

  private static int priority(String reason) {
    return switch (reason) {
      case "Tall seagrass" -> 0;
      case "Powered repeaters" -> 1;
      case "Light near Y=0" -> 2;
      case "Lichen near player" -> 3;
      case "Polar bears" -> 4;
      default -> 5;
    };
  }

  private boolean mark(ChunkPos p, String reason, boolean urgent) {
    if (loaded(p) == null) return false;
    long now = System.currentTimeMillis();
    if (accepted.contains(p.toLong()) || (!urgent && lastMark != 0 && now - lastMark < 50000))
      return false;
    for (long other : accepted) {
      long dx = (long) p.x - ChunkPos.getPackedX(other),
          dz = (long) p.z - ChunkPos.getPackedZ(other);
      if (dx * dx + dz * dz < 24 * 24) return false;
    }
    if (accepted.size() >= 256) accepted.remove(accepted.iterator().next());
    accepted.add(p.toLong());
    lastMark = now;
    if (markers.size() >= MAX_MARKERS) markers.remove(markers.keySet().iterator().next());
    markers.put(p, new Marker(now));
    int x = p.getStartX() + 8, z = p.getStartZ() + 8;
    mc.getToastManager().add(new ChunkDebugToast(x, 63, z, MARKER_COLOR));
    mc.inGameHud
        .getChatHud()
        .addMessage(
            Text.literal(debugRendering.getValue() ? "Chunk signature: " + reason : "Chunk signature found")
                .styled(style -> style.withColor(MARKER_COLOR.getRGB() & 0xffffff))
                .append(
                    Text.literal(" | X: " + x + "  Y: 63  Z: " + z).formatted(Formatting.GRAY)));
    return true;
  }

  private static final class Scan {
    final ChunkPos pos;
    final WorldChunk chunk;
    final ChunkDebugSignals signals = new ChunkDebugSignals();
    int section, index;

    Scan(ChunkPos pos, WorldChunk chunk) {
      this.pos = pos;
      this.chunk = chunk;
      for (var entity : chunk.getBlockEntities().values())
        if (entity instanceof BeehiveBlockEntity hive && hive.getBeeCount() > 0) {
          signals.occupiedHive = true;
          break;
        }
    }
  }

  @Override
  public void onRender(MatrixStack matrices, float delta) {
    if (mc.world == null || mc.player == null || markers.isEmpty() || opacity.getValue() == 0)
      return;
    var camera = RenderUtils.getCamera();
    if (camera == null) return;
    Vec3d cam = RenderUtils.getCameraPos(camera);
    var batch = RenderUtils.beginVisualBatch(matrices);
    int alpha = Math.round(opacity.getValue() * 2.55f);
    Color fill = new Color(MARKER_COLOR.getRed(), MARKER_COLOR.getGreen(), MARKER_COLOR.getBlue(), alpha);
    Color edge = new Color(88, 244, 136, Math.min(255, alpha * 2 + 35));
    double y = RENDER_Y - cam.y, h = thickness.getValue(), line = .09;
    // Exactly one chunk, with a shallow slab and a crisp top rim. No expanding grid or bloom.
    for (ChunkPos chunk : markers.keySet()) {
      double x = chunk.getStartX() - cam.x, z = chunk.getStartZ() - cam.z;
      batch.renderFilledBox(x, y, z, x + 16, y + h, z + 16, fill);
      batch.renderFilledBox(x, y + h, z, x + 16, y + h + .015, z + line, edge);
      batch.renderFilledBox(x, y + h, z + 16 - line, x + 16, y + h + .015, z + 16, edge);
      batch.renderFilledBox(x, y + h, z + line, x + line, y + h + .015, z + 16 - line, edge);
      batch.renderFilledBox(x + 16 - line, y + h, z + line, x + 16, y + h + .015, z + 16 - line, edge);
    }
    batch.flush();
  }
}
