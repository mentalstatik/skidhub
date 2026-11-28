package com.nexonclient.modules.misc;

import com.nexonclient.gui.Ui;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ButtonSetting;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.ChunkPaint;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.EspBoxRenderer;
import com.nexonclient.render.WorldLabel;
import com.nexonclient.schematic.Schematic;
import com.nexonclient.util.Colors;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;

public class ActivitySensorShaftModule extends Module {
   private static ActivitySensorShaftModule instance;
   public final SliderSetting simDistance = this.addSetting(
      new SliderSetting(
         "Simulation distance",
         "Amethyst only grows within the server's simulation distance of a player, so the base is assumed to be within this many chunks of a geode. Use your server's value; if you don't know it, this is a guess.",
         1.0F,
         10.0F,
         4.0F,
         1.0F,
         " chunks"
      )
   );
   public final SliderSetting centreBias = this.addSetting(
      new SliderSetting(
         "Centre bias",
         "How much chunks nearer the middle of the geodes are preferred. An assumption, not a rule: 0% treats every chunk in range the same.",
         0.0F,
         100.0F,
         30.0F,
         5.0F,
         "%"
      )
   );
   public final SliderSetting minRating = this.addSetting(
      new SliderSetting(
         "Min rating", "Chunks rated at least this are flagged red. The best chunk of each area is always shown.", 10.0F, 100.0F, 55.0F, 5.0F, "%"
      )
   );
   public final SliderSetting maxFlags = this.addSetting(new SliderSetting("Max flags per area", 1.0F, 9.0F, 4.0F, 1.0F));
   public final SliderSetting holeWeight = this.addSetting(
      new SliderSetting(
         "Drill hole weight", "How much each drill hole lowers the chunks around it (0 = holes are shown but don't change the rating).", 0.0F, 2.0F, 0.8F, 0.1F
      )
   );
   public final SliderSetting minDepth = this.addSetting(
      new SliderSetting("Min hole depth", "How far a straight, roughly 3x3 shaft must go down to count as a drill hole.", 6.0F, 48.0F, 12.0F, 1.0F, " blocks")
   );
   public final SliderSetting minHoleConfidence = this.addSetting(
      new SliderSetting("Min hole confidence", "Shafts the check is less sure about than this are ignored.", 30.0F, 95.0F, 55.0F, 5.0F, "%")
   );
   public final ModeSetting beamFor = this.addSetting(new ModeSetting("Beams", new String[]{"Best only", "All flags", "Off"}, "Best only"));
   public final ColorSetting flagColor = this.addSetting(new ColorSetting("Beam colour", -1759698));
   public final SliderSetting beamWidth = this.addSetting(new SliderSetting("Beam width", 0.5F, 8.0F, 2.0F, 0.5F, " blocks"));
   public final SliderSetting beamOpacity = this.addSetting(new SliderSetting("Beam opacity", 10.0F, 90.0F, 40.0F, 5.0F, "%"));
   public final BooleanSetting highlight = this.addSetting(new BooleanSetting("Chunk squares", false));
   public final ModeSetting labelMode = this.addSetting(new ModeSetting("Label mode", new String[]{"Best only", "All flags", "Off"}, "Off"));
   public final BooleanSetting showHoles = this.addSetting(new BooleanSetting("Show drill holes", false));
   public final BooleanSetting showGeodes = this.addSetting(new BooleanSetting("Show geode centres", false));
   public final BooleanSetting tracer = this.addSetting(new BooleanSetting("Tracer to best", false));
   public final BooleanSetting notifyBest = this.addSetting(new BooleanSetting("Notify on new best", true));
   public final ButtonSetting report = this.addSetting(
      new ButtonSetting("Report in chat", "Prints why the chunks near you were flagged: geodes, drill holes and the rating.", this::report)
   );
   private static final byte SOLID = 0;
   private static final byte AIR = 1;
   private static final byte CAVE_AIR = 2;
   private static final byte FLUID = 3;
   private static final int PAD = 3;
   private static final int W = 22;
   private static final int[] CORE = offsets(0, 1);
   private static final int[] RING2 = offsets(2, 2);
   private static final int[] RING3 = offsets(3, 3);
   private static final int[] ALL = offsets(0, 3);
   private static final int[][] SPOKES = spokes();
   private static final long RESCAN_MS = 60000L;
   private static final long PARTIAL_RESCAN_MS = 10000L;
   private static final long BUDGET_NANOS = 2000000L;
   private static Block caveAir;
   private final Map<Long, ActivitySensorShaftModule.ChunkHoles> scanned = new HashMap<>();
   private final ArrayDeque<Long> queue = new ArrayDeque<>();
   private volatile List<ActivitySensorShaftModule.Area> areas = List.of();
   private final Map<Long, long[]> notified = new HashMap<>();
   private String worldKey;
   private int ticks;
   private boolean hinted;
   private byte[] grid = new byte[0];
   private final int[] surface = new int[484];
   private final boolean[] known = new boolean[484];

   public ActivitySensorShaftModule() {
      super(
         "Activity Sensor",
         "DONUT",
         "Estimates which chunk near a geode (from Chunk Finder) is worth searching for a base, and treats drill holes nearby as signs the area was already searched."
      );
      instance = this;
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
      WorldRenderEvents.AFTER_ENTITIES.register(this::render);
   }

   static boolean active() {
      ActivitySensorShaftModule m = instance;
      return m != null && m.isEnabled();
   }

   @Override
   protected void onDisable() {
      this.clear();
      this.worldKey = null;
      SusChunkFinderModuleWrapper.releaseScan();
   }

   private void clear() {
      this.scanned.clear();
      this.queue.clear();
      this.areas = List.of();
      this.notified.clear();
      this.hinted = false;
   }

   private void tick(MinecraftClient mc) {
      this.report.poll();
      if (this.isEnabled() && mc.world != null && mc.player != null) {
         ClientWorld world = mc.world;
         String key = (mc.getCurrentServerEntry() != null ? mc.getCurrentServerEntry().address : "singleplayer") + "|" + world.getRegistryKey();
         if (!key.equals(this.worldKey)) {
            this.clear();
            this.worldKey = key;
         }

         if (++this.ticks % 20 == 1) {
            this.refresh(mc);
         }

         if ((this.ticks & 1) != 0) {
            long deadline = System.nanoTime() + 2000000L;
            long now = System.currentTimeMillis();

            while (!this.queue.isEmpty() && System.nanoTime() < deadline) {
               long k = this.queue.poll();
               WorldChunk chunk = world.getChunkManager().getWorldChunk(ChunkPos.getPackedX(k), ChunkPos.getPackedZ(k), false);
               if (chunk != null) {
                  this.scanned.put(k, this.scanChunk(world, chunk, now));
               }
            }
         }
      }
   }

   private void refresh(MinecraftClient mc) {
      List<SusChunkFinderModuleWrapper.GeodeEstimate> geodes = SusChunkFinderModuleWrapper.geodeEstimates();
      if (geodes.isEmpty() && !SusChunkFinderModuleWrapper.geodeSignalOn() && !this.hinted) {
         this.hinted = true;
         chat("Activity Sensor uses Chunk Finder's geodes: turn on §fGrown amethyst (geodes)§7 in Chunk Finder's Signals.");
      }

      int r = this.simDistance.getInt();
      List<List<SusChunkFinderModuleWrapper.GeodeEstimate>> groups = group(geodes, r);
      Set<Long> want = new HashSet<>();

      for (SusChunkFinderModuleWrapper.GeodeEstimate g : geodes) {
         int gx = chunkOf(g.x());
         int gz = chunkOf(g.z());

         for (int dx = -r - 1; dx <= r + 1; dx++) {
            for (int dz = -r - 1; dz <= r + 1; dz++) {
               want.add(ChunkPos.toLong(gx + dx, gz + dz));
            }
         }
      }

      this.scanned.keySet().retainAll(want);
      long now = System.currentTimeMillis();
      List<Long> todo = new ArrayList<>();

      for (long k : want) {
         ActivitySensorShaftModule.ChunkHoles c = this.scanned.get(k);
         if (c == null || now - c.scannedAt() > (c.partial() ? 10000L : 60000L)) {
            todo.add(k);
         }
      }

      int px = mc.player.getChunkPos().x;
      int pz = mc.player.getChunkPos().z;
      todo.sort(Comparator.comparingLong(kx -> {
         long dx = ChunkPos.getPackedX(kx) - px;
         long dz = ChunkPos.getPackedZ(kx) - pz;
         return dx * dx + dz * dz;
      }));
      this.queue.clear();
      this.queue.addAll(todo);
      List<ActivitySensorShaftModule.Area> built = new ArrayList<>();

      for (List<SusChunkFinderModuleWrapper.GeodeEstimate> g : groups) {
         built.add(this.rate(g, r));
      }

      this.areas = List.copyOf(built);
      if (this.notifyBest.get()) {
         for (ActivitySensorShaftModule.Area a : built) {
            this.announce(a);
         }
      }
   }

   private static List<List<SusChunkFinderModuleWrapper.GeodeEstimate>> group(List<SusChunkFinderModuleWrapper.GeodeEstimate> geodes, int r) {
      int n = geodes.size();
      int[] parent = new int[n];
      int i = 0;

      while (i < n) {
         parent[i] = i++;
      }

      for (int ix = 0; ix < n; ix++) {
         for (int j = ix + 1; j < n; j++) {
            SusChunkFinderModuleWrapper.GeodeEstimate a = geodes.get(ix);
            SusChunkFinderModuleWrapper.GeodeEstimate b = geodes.get(j);
            int d = Math.max(Math.abs(chunkOf(a.x()) - chunkOf(b.x())), Math.abs(chunkOf(a.z()) - chunkOf(b.z())));
            if (d <= 2 * r) {
               parent[find(parent, ix)] = find(parent, j);
            }
         }
      }

      Map<Integer, List<SusChunkFinderModuleWrapper.GeodeEstimate>> out = new HashMap<>();

      for (int ix = 0; ix < n; ix++) {
         out.computeIfAbsent(find(parent, ix), k -> new ArrayList<>()).add(geodes.get(ix));
      }

      return new ArrayList<>(out.values());
   }

   private static int find(int[] parent, int i) {
      while (parent[i] != i) {
         parent[i] = parent[parent[i]];
         i = parent[i];
      }

      return i;
   }

   private static double weight(SusChunkFinderModuleWrapper.GeodeEstimate g) {
      return 0.5 + 0.5 * Math.min(g.cells(), 12) / 12.0;
   }

   private ActivitySensorShaftModule.Area rate(List<SusChunkFinderModuleWrapper.GeodeEstimate> geodes, int r) {
      double wsum = 0.0;
      double mx = 0.0;
      double mz = 0.0;

      for (SusChunkFinderModuleWrapper.GeodeEstimate g : geodes) {
         double w = weight(g);
         wsum += w;
         mx += g.x() * w;
         mz += g.z() * w;
      }

      mx /= wsum;
      mz /= wsum;
      Set<Long> candidates = new HashSet<>();

      for (SusChunkFinderModuleWrapper.GeodeEstimate g : geodes) {
         int gx = chunkOf(g.x());
         int gz = chunkOf(g.z());

         for (int dx = -r; dx <= r; dx++) {
            for (int dz = -r; dz <= r; dz++) {
               candidates.add(ChunkPos.toLong(gx + dx, gz + dz));
            }
         }
      }

      List<ActivitySensorShaftModule.Hole> found = new ArrayList<>();
      Set<Long> around = new HashSet<>();

      for (long k : candidates) {
         for (int dx = -1; dx <= 1; dx++) {
            for (int dz = -1; dz <= 1; dz++) {
               around.add(ChunkPos.toLong(ChunkPos.getPackedX(k) + dx, ChunkPos.getPackedZ(k) + dz));
            }
         }
      }

      float minConf = this.minHoleConfidence.getFloat() / 100.0F;
      int minD = this.minDepth.getInt();

      for (long k : around) {
         ActivitySensorShaftModule.ChunkHoles c = this.scanned.get(k);
         if (c != null) {
            for (ActivitySensorShaftModule.Hole h : c.holes()) {
               if (h.confidence() >= minConf && h.depth() >= minD) {
                  found.add(h);
               }
            }
         }
      }

      List<ActivitySensorShaftModule.Hole> holes = suppress(found);
      double total = 0.0;

      for (ActivitySensorShaftModule.Hole hx : holes) {
         total += hx.confidence();
      }

      double hw = this.holeWeight.getFloat();
      float areaHoles = (float)Math.exp(-0.2 * hw * total);
      float evidence = (float)(0.55 + 0.45 * (1.0 - Math.exp(-0.6 * wsum)));
      double bias = this.centreBias.getFloat() / 100.0;
      List<ActivitySensorShaftModule.Flag> rated = new ArrayList<>();
      int checked = 0;

      for (long kx : candidates) {
         int cx = ChunkPos.getPackedX(kx);
         int cz = ChunkPos.getPackedZ(kx);
         double cover = 0.0;

         for (SusChunkFinderModuleWrapper.GeodeEstimate g : geodes) {
            if (Math.max(Math.abs(chunkOf(g.x()) - cx), Math.abs(chunkOf(g.z()) - cz)) <= r) {
               cover += weight(g);
            }
         }

         cover /= wsum;
         double d = Math.hypot(cx * 16.0 + 8.0 - mx, cz * 16.0 + 8.0 - mz) / 16.0;
         double centre = 1.0 - bias * Math.min(1.0, d / (r + 0.5));
         double near = 0.0;
         int holesNear = 0;

         for (ActivitySensorShaftModule.Hole hx : holes) {
            int dx = Math.abs((hx.x() >> 4) - cx);
            int dz = Math.abs((hx.z() >> 4) - cz);
            int cheb = Math.max(dx, dz);
            if (cheb == 0) {
               near += hx.confidence();
            } else if (cheb == 1) {
               near += 0.4 * hx.confidence();
            }

            if (cheb <= 1) {
               holesNear++;
            }
         }

         float holesHere = (float)Math.exp(-hw * near);
         boolean isChecked = this.scanned.containsKey(kx);
         if (isChecked) {
            checked++;
         }

         float rating = (float)(cover * centre) * holesHere * areaHoles * evidence;
         rated.add(new ActivitySensorShaftModule.Flag(kx, rating, (float)cover, (float)centre, holesHere, areaHoles, evidence, holesNear, isChecked, false));
      }

      final double centroidX = mx;
      final double centroidZ = mz;
      rated.sort(
         Comparator.comparingDouble(ActivitySensorShaftModule.Flag::rating)
            .reversed()
            .thenComparingDouble(fx -> Math.hypot(ChunkPos.getPackedX(fx.key()) * 16.0 + 8.0 - centroidX, ChunkPos.getPackedZ(fx.key()) * 16.0 + 8.0 - centroidZ))
            .thenComparingLong(ActivitySensorShaftModule.Flag::key)
      );
      List<ActivitySensorShaftModule.Flag> flags = new ArrayList<>();
      float min = this.minRating.getFloat() / 100.0F;
      int max = this.maxFlags.getInt();

      for (int i = 0; i < rated.size() && flags.size() < max; i++) {
         ActivitySensorShaftModule.Flag f = rated.get(i);
         if (i == 0) {
            flags.add(
               new ActivitySensorShaftModule.Flag(
                  f.key(), f.rating(), f.geodes(), f.centre(), f.holesHere(), f.areaHoles(), f.evidence(), f.holesNear(), f.checked(), true
               )
            );
         } else if (f.rating() >= min) {
            flags.add(f);
         }
      }

      return new ActivitySensorShaftModule.Area(List.copyOf(geodes), mx, mz, flags, holes, candidates.size(), checked);
   }

   private static List<ActivitySensorShaftModule.Hole> suppress(List<ActivitySensorShaftModule.Hole> in) {
      List<ActivitySensorShaftModule.Hole> sorted = new ArrayList<>(in);
      sorted.sort(Comparator.comparingDouble(ActivitySensorShaftModule.Hole::confidence).reversed());
      List<ActivitySensorShaftModule.Hole> kept = new ArrayList<>();

      for (ActivitySensorShaftModule.Hole h : sorted) {
         boolean dup = false;

         for (ActivitySensorShaftModule.Hole k : kept) {
            if (Math.max(Math.abs(h.x() - k.x()), Math.abs(h.z() - k.z())) <= 2 && h.bottom() <= k.top() && k.bottom() <= h.top()) {
               dup = true;
               break;
            }
         }

         if (!dup) {
            kept.add(h);
         }
      }

      return kept;
   }

   private void announce(ActivitySensorShaftModule.Area a) {
      if (!a.flags().isEmpty()) {
         ActivitySensorShaftModule.Flag best = a.flags().get(0);
         long areaKey = ChunkPos.toLong(chunkOf(a.x()), chunkOf(a.z()));
         long[] last = this.notified.get(areaKey);
         long now = System.currentTimeMillis();
         if (last == null || last[0] != best.key() && now - last[1] >= 60000L) {
            this.notified.put(areaKey, new long[]{best.key(), now});
            int cx = ChunkPos.getPackedX(best.key());
            int cz = ChunkPos.getPackedZ(best.key());
            chat(
               "Activity Sensor: best guess is chunk §f"
                  + cx
                  + ", "
                  + cz
                  + "§7 (blocks §f"
                  + (cx * 16 + 8)
                  + ", "
                  + (cz * 16 + 8)
                  + "§7), rating §f"
                  + pct(best.rating())
                  + "%§7, "
                  + plural(best.holesNear(), "drill hole")
                  + " in or next to it. An estimate, not certain."
            );
         }
      }
   }

   static int countHoles(World world, WorldChunk chunk, int minDepth, float minConf) {
      ActivitySensorShaftModule m = instance;
      if (m == null) {
         return 0;
      } else {
         int n = 0;

         for (ActivitySensorShaftModule.Hole h : m.scanChunk(world, chunk, System.currentTimeMillis()).holes()) {
            if (h.depth() >= minDepth && h.confidence() >= minConf) {
               n++;
            }
         }

         return n;
      }
   }

   private static int[] offsets(int from, int to) {
      List<Integer> out = new ArrayList<>();

      for (int dz = -to; dz <= to; dz++) {
         for (int dx = -to; dx <= to; dx++) {
            if (Math.max(Math.abs(dx), Math.abs(dz)) >= from) {
               out.add(dz * 22 + dx);
            }
         }
      }

      return out.stream().mapToInt(Integer::intValue).toArray();
   }

   private static int[][] spokes() {
      int[][] dirs = new int[][]{{0, 1}, {1, 1}, {1, 0}, {1, -1}, {0, -1}, {-1, -1}, {-1, 0}, {-1, 1}};
      int[][] out = new int[8][];

      for (int i = 0; i < 8; i++) {
         int ux = dirs[i][0];
         int uz = dirs[i][1];
         int px = 3 * ux;
         int pz = 3 * uz;
         if (ux != 0 && uz != 0) {
            out[i] = new int[]{pz * 22 + px, pz * 22 + (px - ux), (pz - uz) * 22 + px};
         } else {
            out[i] = new int[]{pz * 22 + px, (pz + ux) * 22 + px + uz, (pz - ux) * 22 + (px - uz)};
         }
      }

      return out;
   }

   private static boolean elongated(byte[] g, int c, int levels, int i) {
      boolean[] open = new boolean[8];
      int sides = 0;

      for (int d = 0; d < 8; d++) {
         int n = 0;

         for (int o : SPOKES[d]) {
            if (g[(c + o) * levels + i] != 0) {
               n++;
            }
         }

         open[d] = n >= 2;
         if (open[d]) {
            sides++;
         }
      }

      for (int d = 0; d < 4; d++) {
         if (open[d] && open[d + 4]) {
            return true;
         }
      }

      return sides >= 3;
   }

   private static byte code(BlockState state) {
      if (state.isAir()) {
         if (caveAir == null) {
            caveAir = Schematic.block("minecraft:cave_air");
         }

         return (byte)(state.getBlock() == caveAir ? 2 : 1);
      } else {
         return (byte)(state.getFluidState().isEmpty() ? 0 : 3);
      }
   }

   private ActivitySensorShaftModule.ChunkHoles scanChunk(World world, WorldChunk chunk, long now) {
      int cx = chunk.getPos().x;
      int cz = chunk.getPos().z;
      int bx = cx << 4;
      int bz = cz << 4;
      int minY = world.getBottomY();
      WorldChunk[] near = new WorldChunk[9];

      for (int dz = -1; dz <= 1; dz++) {
         for (int dx = -1; dx <= 1; dx++) {
            near[dx + 1 + 3 * (dz + 1)] = dx == 0 && dz == 0 ? chunk : world.getChunkManager().getWorldChunk(cx + dx, cz + dz, false);
         }
      }

      int top = Integer.MIN_VALUE;

      for (int wz = 0; wz < 22; wz++) {
         for (int wx = 0; wx < 22; wx++) {
            int x = bx + wx - 3;
            int z = bz + wz - 3;
            int col = wz * 22 + wx;
            WorldChunk ch = near[(x >> 4) - cx + 1 + 3 * ((z >> 4) - cz + 1)];
            this.known[col] = ch != null;
            if (ch != null) {
               this.surface[col] = world.getTopY(Type.MOTION_BLOCKING, x, z);
               top = Math.max(top, this.surface[col]);
            }
         }
      }

      if (top == Integer.MIN_VALUE) {
         return new ActivitySensorShaftModule.ChunkHoles(List.of(), now, true);
      } else {
         int levels = Math.min(top + 2, minY + 400) - minY + 1;
         if (this.grid.length < 484 * levels) {
            this.grid = new byte[484 * levels];
         }

         byte[] g = this.grid;

         for (int wz = 0; wz < 22; wz++) {
            for (int wxx = 0; wxx < 22; wxx++) {
               int col = wz * 22 + wxx;
               if (this.known[col]) {
                  int x = bx + wxx - 3;
                  int z = bz + wz - 3;
                  WorldChunk ch = near[(x >> 4) - cx + 1 + 3 * ((z >> 4) - cz + 1)];
                  ChunkSection[] sections = ch.getSectionArray();
                  int chunkBottom = ch.getBottomY();
                  int lx = x & 15;
                  int lz = z & 15;
                  int base = col * levels;

                  for (int i = 0; i < levels; i++) {
                     int y = minY + i;
                     int si = y - chunkBottom >> 4;
                     byte v;
                     if (si >= 0 && si < sections.length) {
                        ChunkSection s = sections[si];
                        v = s != null && !s.isEmpty() ? code(s.getBlockState(lx, y & 15, lz)) : 1;
                     } else {
                        v = 0;
                     }

                     g[base + i] = v;
                  }
               }
            }
         }

         int minD = 6;
         boolean partial = false;
         List<ActivitySensorShaftModule.Hole> found = new ArrayList<>();

         for (int lz = 0; lz < 16; lz++) {
            for (int lx = 0; lx < 16; lx++) {
               int c = (lz + 3) * 22 + lx + 3;
               boolean all = true;

               for (int o : ALL) {
                  if (!this.known[c + o]) {
                     all = false;
                     break;
                  }
               }

               if (!all) {
                  partial = true;
               } else {
                  int ground = Integer.MAX_VALUE;

                  for (int ox : RING2) {
                     ground = Math.min(ground, this.surface[c + ox]);
                  }

                  int hi = Math.min(ground - 1, minY + levels - 1) - minY;
                  if (hi >= minD) {
                     int open = 0;
                     int mid = c * levels;

                     for (int i = 1; i <= hi; i++) {
                        if (g[mid + i] != 0) {
                           open++;
                        }
                     }

                     if (open >= minD) {
                        ActivitySensorShaftModule.Hole h = shaftAt(g, c, levels, hi, minY, bx + lx, bz + lz);
                        if (h != null) {
                           found.add(h);
                        }
                     }
                  }
               }
            }
         }

         return new ActivitySensorShaftModule.ChunkHoles(suppress(found), now, partial);
      }
   }

   private static ActivitySensorShaftModule.Hole shaftAt(byte[] g, int c, int levels, int hi, int minY, int x, int z) {
      ActivitySensorShaftModule.Hole best = null;
      int good = 0;
      int gap = 0;
      int runTop = 0;
      int runBottom = 0;
      int coreOpen = 0;
      int full = 0;
      int ring2 = 0;
      int ring3 = 0;
      int dug = 0;

      for (int i = hi; i >= 1; i--) {
         int open = 0;
         int air = 0;

         for (int o : CORE) {
            byte v = g[(c + o) * levels + i];
            if (v != 0) {
               open++;
               if (v == 1) {
                  air++;
               }
            }
         }

         boolean ok = false;
         int r2 = 0;
         int r3 = 0;
         if (open >= 7) {
            for (int ox : RING2) {
               if (g[(c + ox) * levels + i] == 0) {
                  r2++;
               }
            }

            if (r2 >= 9) {
               for (int oxx : RING3) {
                  if (g[(c + oxx) * levels + i] == 0) {
                     r3++;
                  }
               }

               ok = r3 >= 16 && !elongated(g, c, levels, i);
            }
         }

         if (ok) {
            if (good == 0) {
               runTop = i;
               dug = 0;
               ring3 = 0;
               ring2 = 0;
               full = 0;
               coreOpen = 0;
            }

            good++;
            gap = 0;
            runBottom = i;
            coreOpen += open;
            if (open == 9) {
               full++;
            }

            ring2 += r2;
            ring3 += r3;
            dug += air;
         } else if (good > 0) {
            if (++gap > 2) {
               best = better(best, judge(good, runTop, runBottom, hi, coreOpen, full, ring2, ring3, dug, minY, x, z));
               good = 0;
               gap = 0;
            }
         }
      }

      if (good > 0) {
         best = better(best, judge(good, runTop, runBottom, hi, coreOpen, full, ring2, ring3, dug, minY, x, z));
      }

      return best;
   }

   private static ActivitySensorShaftModule.Hole better(ActivitySensorShaftModule.Hole a, ActivitySensorShaftModule.Hole b) {
      return a != null && (b == null || !(b.confidence() > a.confidence())) ? a : b;
   }

   private static ActivitySensorShaftModule.Hole judge(
      int good, int runTop, int runBottom, int hi, int coreOpen, int full, int ring2, int ring3, int dug, int minY, int x, int z
   ) {
      if (good >= 6 && coreOpen != 0) {
         float dugF = (float)dug / coreOpen;
         if (dugF < 0.5F) {
            return null;
         } else {
            boolean surface = runTop >= hi - 2;
            float depthF = Math.min(1.0F, good / 40.0F);
            float wallF = clamp((ring2 / (16.0F * good) - 0.56F) / 0.44F);
            float farF = clamp((ring3 / (24.0F * good) - 0.66F) / 0.34F);
            float fullF = (float)full / good;
            float conf = 0.3F * depthF + 0.2F * wallF + 0.1F * farF + 0.15F * dugF + 0.1F * fullF + 0.15F * (surface ? 1.0F : 0.35F);
            return new ActivitySensorShaftModule.Hole(x, z, minY + runTop, minY + runBottom, conf, surface);
         }
      } else {
         return null;
      }
   }

   private static float clamp(float v) {
      return Math.max(0.0F, Math.min(1.0F, v));
   }

   private void render(WorldRenderContext context) {
      List<ActivitySensorShaftModule.Area> list = this.areas;
      if (this.isEnabled() && !list.isEmpty()) {
         MinecraftClient mc = MinecraftClient.getInstance();
         ClientWorld world = mc.world;
         if (world != null && mc.player != null) {
            Matrix4f m = Esp3D.matrix(context);
            VertexConsumer quads = Esp3D.quads(context);
            VertexConsumer lines = Esp3D.lines(context);
            int base = this.flagColor.get() | 0xFF000000;
            double px = mc.player.getX();
            double pz = mc.player.getZ();
            double view = (mc.options.getClampedViewDistance() + 2) * 16.0;
            String mode = this.labelMode.get();
            String beams = this.beamFor.get();
            int holeLabels = 0;
            double bottom = world.getBottomY();
            double top = bottom + 384.0;
            double half = this.beamWidth.getFloat() / 2.0;
            float opacity = this.beamOpacity.getFloat() / 100.0F;

            for (ActivitySensorShaftModule.Area a : list) {
               if (!beams.equals("Off")) {
                  for (ActivitySensorShaftModule.Flag f : a.flags()) {
                     if (f.best() || beams.equals("All flags")) {
                        double bx = ChunkPos.getPackedX(f.key()) * 16.0 + 8.0;
                        double bz = ChunkPos.getPackedZ(f.key()) * 16.0 + 8.0;
                        EspBoxRenderer.fill(
                           quads, m, bx - half, bottom, bz - half, bx + half, top, bz + half, Colors.withAlpha(base, f.best() ? opacity : opacity * 0.6F)
                        );
                        if (f.best() && this.tracer.get()) {
                           EspBoxRenderer.tracerFromEye(lines, m, bx, mc.player.getY(), bz, Colors.withAlpha(base, 0.85F), 1.2F);
                        }
                     }
                  }
               }

               if (this.highlight.get() || !mode.equals("Off")) {
                  for (ActivitySensorShaftModule.Flag fx : a.flags()) {
                     int cx = ChunkPos.getPackedX(fx.key());
                     int cz = ChunkPos.getPackedZ(fx.key());
                     double x1 = cx * 16.0;
                     double z1 = cz * 16.0;
                     double mxp = x1 + 8.0;
                     double mzp = z1 + 8.0;
                     if (!((mxp - px) * (mxp - px) + (mzp - pz) * (mzp - pz) > view * view)) {
                        double y = ChunkPaint.level(world, List.of(fx.key()));
                        if (!Double.isNaN(y)) {
                           float k = Math.max(0.0F, Math.min(1.0F, fx.rating()));
                           int fill = Colors.withAlpha(base, 0.12F + 0.33F * k);
                           int edge = Colors.withAlpha(Colors.lighten(base, fx.best() ? 0.3F : 0.15F), 0.55F + 0.4F * k);
                           if (this.highlight.get()) {
                              ChunkPaint.flatRect(quads, m, x1 + 0.2, z1 + 0.2, x1 + 15.8, z1 + 15.8, y, fill);
                              ChunkPaint.flatOutline(lines, m, x1 + 0.2, z1 + 0.2, x1 + 15.8, z1 + 15.8, y, edge, fx.best() ? 3.0F : 1.6F);
                           }

                           if (mode.equals("All flags") || fx.best() && mode.equals("Best only")) {
                              Text big = Ui.bold((fx.best() ? "Best guess · " : "") + pct(fx.rating()) + "%");
                              Text small = Ui.t("estimate · " + plural(fx.holesNear(), "drill hole") + " near" + (fx.checked() ? "" : " · not checked"));
                              WorldLabel.draw(context, mxp, y + 2.5, mzp, big, small, base, -4670526, -1206906346, 0.8F, true);
                           }
                        }
                     }
                  }
               }

               if (this.showGeodes.get()) {
                  for (SusChunkFinderModuleWrapper.GeodeEstimate g : a.geodes()) {
                     EspBoxRenderer.outline(lines, m, g.x() - 0.5, g.y() - 0.5, g.z() - 0.5, g.x() + 0.5, g.y() + 0.5, g.z() + 0.5, -424383233, 2.0F);
                  }
               }

               if (this.showHoles.get()) {
                  for (ActivitySensorShaftModule.Hole h : a.holes()) {
                     int c = Colors.withAlpha(-24006, 0.35F + 0.55F * h.confidence());
                     EspBoxRenderer.outline(lines, m, h.x() - 1.0, h.bottom(), h.z() - 1.0, h.x() + 2.0, h.top() + 1.0, h.z() + 2.0, c, 1.5F);
                     double dx = h.x() + 0.5 - px;
                     double dz = h.z() + 0.5 - pz;
                     if (dx * dx + dz * dz < 2304.0 && holeLabels++ < 6) {
                        WorldLabel.draw(
                           context,
                           h.x() + 0.5,
                           h.top() + 2.0,
                           h.z() + 0.5,
                           Ui.bold("Drill hole · " + pct(h.confidence()) + "%"),
                           Ui.t(h.depth() + " deep" + (h.fromSurface() ? " · from the surface" : "")),
                           -24006,
                           -4670526,
                           -1206906346,
                           0.6F,
                           true
                        );
                     }
                  }
               }
            }
         }
      }
   }

   private void report() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null) {
         if (!this.isEnabled()) {
            chat("Turn Activity Sensor on first.");
         } else {
            List<ActivitySensorShaftModule.Area> list = new ArrayList<>(this.areas);
            if (list.isEmpty()) {
               chat(
                  SusChunkFinderModuleWrapper.geodeSignalOn()
                     ? "No geodes yet: Chunk Finder hasn't found grown amethyst near you."
                     : "No geodes: turn on §fGrown amethyst (geodes)§7 in Chunk Finder's Signals."
               );
            } else {
               double px = mc.player.getX();
               double pz = mc.player.getZ();
               list.sort(Comparator.comparingDouble(ax -> Math.hypot(ax.x() - px, ax.z() - pz)));
               chat(
                  "§fActivity Sensor§7 (estimates, not certain). Assumes the base is within §f"
                     + this.simDistance.getInt()
                     + " chunks§7 of a geode (Simulation distance). Rating = geodes × centre × holes here × holes in area × evidence."
               );

               for (ActivitySensorShaftModule.Area a : list.subList(0, Math.min(3, list.size()))) {
                  StringBuilder gs = new StringBuilder();

                  for (int i = 0; i < Math.min(3, a.geodes().size()); i++) {
                     SusChunkFinderModuleWrapper.GeodeEstimate g = a.geodes().get(i);
                     gs.append(i == 0 ? "" : ", ")
                        .append((int)Math.floor(g.x()))
                        .append(' ')
                        .append((int)Math.floor(g.y()))
                        .append(' ')
                        .append((int)Math.floor(g.z()));
                  }

                  chat(
                     "§fArea§7: "
                        + plural(a.geodes().size(), "geode")
                        + " at §f"
                        + gs
                        + (a.geodes().size() > 3 ? "…" : "")
                        + "§7, "
                        + plural(a.holes().size(), "drill hole")
                        + " found, "
                        + a.checked()
                        + "/"
                        + a.candidates()
                        + " chunks checked."
                  );

                  for (int i = 0; i < Math.min(4, a.holes().size()); i++) {
                     ActivitySensorShaftModule.Hole h = a.holes().get(i);
                     chat(
                        "  • hole at §f"
                           + h.x()
                           + " "
                           + h.z()
                           + "§7, y "
                           + h.top()
                           + " to "
                           + h.bottom()
                           + " ("
                           + h.depth()
                           + " deep), "
                           + pct(h.confidence())
                           + "% sure"
                           + (h.fromSurface() ? ", from the surface" : "")
                     );
                  }

                  for (ActivitySensorShaftModule.Flag f : a.flags()) {
                     int cx = ChunkPos.getPackedX(f.key());
                     int cz = ChunkPos.getPackedZ(f.key());
                     chat(
                        (f.best() ? "  §cBest chunk§7 " : "  §cFlag§7 ")
                           + cx
                           + ", "
                           + cz
                           + " (x "
                           + cx * 16
                           + "..."
                           + (cx * 16 + 15)
                           + ", z "
                           + cz * 16
                           + "..."
                           + (cz * 16 + 15)
                           + "): §f"
                           + pct(f.rating())
                           + "%§7 = "
                           + two(f.geodes())
                           + " × "
                           + two(f.centre())
                           + " × "
                           + two(f.holesHere())
                           + " × "
                           + two(f.areaHoles())
                           + " × "
                           + two(f.evidence())
                           + (f.checked() ? "" : " (not checked for holes: not loaded)")
                     );
                  }
               }
            }
         }
      }
   }

   private static int chunkOf(double v) {
      return (int)Math.floor(v / 16.0);
   }

   private static int pct(float v) {
      return Math.round(Math.max(0.0F, Math.min(1.0F, v)) * 100.0F);
   }

   private static String two(float v) {
      return String.format(Locale.ROOT, "%.2f", v);
   }

   private static String plural(int n, String word) {
      return n + " " + word + (n == 1 ? "" : "s");
   }

   private static void chat(String text) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null) {
         mc.player.sendMessage(Text.literal("§8[§fNexon§8] §7" + text), false);
      }
   }

   private record Area(
      List<SusChunkFinderModuleWrapper.GeodeEstimate> geodes,
      double x,
      double z,
      List<ActivitySensorShaftModule.Flag> flags,
      List<ActivitySensorShaftModule.Hole> holes,
      int candidates,
      int checked
   ) {
   }

   private record ChunkHoles(List<ActivitySensorShaftModule.Hole> holes, long scannedAt, boolean partial) {
   }

   private record Flag(
      long key, float rating, float geodes, float centre, float holesHere, float areaHoles, float evidence, int holesNear, boolean checked, boolean best
   ) {
   }

   private record Hole(int x, int z, int top, int bottom, float confidence, boolean fromSurface) {
      int depth() {
         return this.top - this.bottom + 1;
      }
   }
}
