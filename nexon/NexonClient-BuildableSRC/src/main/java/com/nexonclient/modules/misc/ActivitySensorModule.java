package com.nexonclient.modules.misc;

import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Notifications;
import com.nexonclient.gui.Ui;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.Glow;
import com.nexonclient.render.WorldLabel;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;

public class ActivitySensorModule extends Module {
   private static final Map<Block, ActivitySensorModule.Sign> SIGNS = new HashMap<>();
   private static final Map<Block, Optional<ActivitySensorModule.Sign>> CACHE = new ConcurrentHashMap<>();
   private static final ActivitySensorModule.Sign SHULKER = new ActivitySensorModule.Sign(ActivitySensorModule.Cat.STORAGE, 5.0, 8);
   private static final ActivitySensorModule.Sign BED = new ActivitySensorModule.Sign(ActivitySensorModule.Cat.BUILD, 1.0, 4);
   private static final ActivitySensorModule.Sign CONCRETE = new ActivitySensorModule.Sign(ActivitySensorModule.Cat.BUILD, 0.5, 20);
   private static final ActivitySensorModule.Sign STAINED_GLASS = new ActivitySensorModule.Sign(ActivitySensorModule.Cat.BUILD, 0.4, 20);
   private static final ActivitySensorModule.Sign LIGHT_SIGN = new ActivitySensorModule.Sign(ActivitySensorModule.Cat.LIGHT, 0.6, 12);
   public final SliderSetting radius = this.addSetting(new SliderSetting("Scan radius", 2.0F, 16.0F, 8.0F, 1.0F, " chunks"));
   public final SliderSetting sensitivity = this.addSetting(new SliderSetting("Sensitivity", 1.0F, 10.0F, 5.0F, 0.5F));
   public final SliderSetting minChance = this.addSetting(new SliderSetting("Show from", 10.0F, 95.0F, 45.0F, 5.0F, "%"));
   public final BooleanSetting tunnels = this.addSetting(new BooleanSetting("Detect tunnels", true));
   public final BooleanSetting heatmap = this.addSetting(new BooleanSetting("Heat map", true));
   public final BooleanSetting labels = this.addSetting(new BooleanSetting("Chance labels", true));
   public final BooleanSetting scanner = this.addSetting(new BooleanSetting("Scanner animation", true));
   public final BooleanSetting alerts = this.addSetting(new BooleanSetting("Alerts", true));
   public final SliderSetting alertChance = this.addSetting(new SliderSetting("Alert from", 30.0F, 99.0F, 75.0F, 1.0F, "%"));
   private static ActivitySensorModule instance;
   private final Map<Long, ActivitySensorModule.ChunkScan> scans = new HashMap<>();
   private final ArrayDeque<Long> queue = new ArrayDeque<>();
   private final Set<Long> alerted = new HashSet<>();
   private List<ActivitySensorModule.Flag> flags = List.of();
   private ChunkPos queueCenter;
   private int ticks;
   private static final long RESCAN_MS = 20000L;
   private static final long BUDGET_NANOS = 2500000L;

   private static void sign(ActivitySensorModule.Cat cat, double weight, int cap, Block... blocks) {
      for (Block b : blocks) {
         SIGNS.put(b, new ActivitySensorModule.Sign(cat, weight, cap));
      }
   }

   private static ActivitySensorModule.Sign signOf(BlockState state) {
      return CACHE.computeIfAbsent(state.getBlock(), b -> Optional.ofNullable(lookup(state))).orElse(null);
   }

   private static ActivitySensorModule.Sign lookup(BlockState state) {
      ActivitySensorModule.Sign s = SIGNS.get(state.getBlock());
      if (s != null) {
         return s;
      } else {
         Block b = state.getBlock();
         if (b instanceof ShulkerBoxBlock) {
            return SHULKER;
         } else if (state.isIn(BlockTags.BEDS)) {
            return BED;
         } else {
            String id = Registries.BLOCK.getId(b).getPath();
            if (id.endsWith("_concrete") || id.endsWith("_concrete_powder")) {
               return CONCRETE;
            } else if (id.endsWith("stained_glass") || id.endsWith("stained_glass_pane")) {
               return STAINED_GLASS;
            } else {
               return !id.equals("torch")
                     && !id.equals("wall_torch")
                     && !id.equals("lantern")
                     && !id.equals("soul_lantern")
                     && !id.equals("soul_torch")
                     && !id.equals("soul_wall_torch")
                     && !id.equals("jack_o_lantern")
                  ? null
                  : LIGHT_SIGN;
            }
         }
      }
   }

   private static boolean candidate(BlockState state) {
      return !state.isAir() && (SIGNS.containsKey(state.getBlock()) || signOf(state) != null || state.isOf(Blocks.BELL));
   }

   public ActivitySensorModule() {
      super("Activity Sensor", "RENDER", "Reads the terrain for signs of players and shows the chance of a base on each chunk.");
      this.alertChance.visibleWhen(this.alerts::get);
      instance = this;
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(client -> {
         if (instance != null && instance.isEnabled()) {
            instance.tick(client);
         }
      });
      WorldRenderEvents.AFTER_ENTITIES.register(context -> {
         if (instance != null && instance.isEnabled()) {
            instance.render(context);
         }
      });
      ClientPlayConnectionEvents.JOIN.register((h, s, c) -> {
         if (instance != null) {
            instance.clear();
         }
      });
   }

   @Override
   protected void onDisable() {
      this.clear();
   }

   private void clear() {
      this.scans.clear();
      this.queue.clear();
      this.alerted.clear();
      this.flags = List.of();
      this.queueCenter = null;
   }

   private void tick(MinecraftClient client) {
      World world = client.world;
      if (world != null && client.player != null) {
         ChunkPos here = client.player.getChunkPos();
         int r = this.radius.getInt();
         if (this.queue.isEmpty() || this.queueCenter == null || Math.max(Math.abs(here.x - this.queueCenter.x), Math.abs(here.z - this.queueCenter.z)) >= 2) {
            this.queueCenter = here;
            this.queue.clear();
            List<Long> keys = new ArrayList<>();

            for (int dx = -r; dx <= r; dx++) {
               for (int dz = -r; dz <= r; dz++) {
                  keys.add(ChunkPos.toLong(here.x + dx, here.z + dz));
               }
            }

            keys.sort(Comparator.comparingLong(k -> {
               long dxx = ChunkPos.getPackedX(k) - here.x;
               long dz = ChunkPos.getPackedZ(k) - here.z;
               return dxx * dxx + dz * dz;
            }));
            this.queue.addAll(keys);
         }

         long now = System.currentTimeMillis();
         long deadline = System.nanoTime() + 2500000L;
         boolean changed = false;

         while (!this.queue.isEmpty() && System.nanoTime() < deadline) {
            long key = this.queue.poll();
            ActivitySensorModule.ChunkScan old = this.scans.get(key);
            if (old == null || now - old.time() >= 20000L) {
               WorldChunk chunk = world.getChunkManager().getWorldChunk(ChunkPos.getPackedX(key), ChunkPos.getPackedZ(key), false);
               if (chunk == null) {
                  changed |= this.scans.remove(key) != null;
               } else {
                  this.scans.put(key, this.scan(world, chunk, now));
                  changed = true;
               }
            }
         }

         if (changed || ++this.ticks % 20 == 0) {
            this.scans.keySet().removeIf(k -> Math.max(Math.abs(ChunkPos.getPackedX(k) - here.x), Math.abs(ChunkPos.getPackedZ(k) - here.z)) > r + 2);
            this.rebuild(client);
         }
      }
   }

   private ActivitySensorModule.ChunkScan scan(World world, WorldChunk chunk, long now) {
      int startX = chunk.getPos().getStartX();
      int startZ = chunk.getPos().getStartZ();
      Map<Block, int[]> counts = new HashMap<>();
      Map<Block, ActivitySensorModule.Sign> signFor = new HashMap<>();
      float[] heat = new float[16];
      int[] surface = new int[16];
      boolean village = false;
      Heightmap hm = chunk.getHeightmap(Type.WORLD_SURFACE);
      int top = Integer.MIN_VALUE;
      int[] colTop = new int[256];

      for (int x = 0; x < 16; x++) {
         for (int z = 0; z < 16; z++) {
            int h = hm.get(x, z);
            colTop[x * 16 + z] = h;
            int cell = x / 4 * 4 + z / 4;
            surface[cell] = Math.max(surface[cell], h);
            top = Math.max(top, h);
         }
      }

      ChunkSection[] sections = chunk.getSectionArray();
      int bottomY = chunk.getBottomY();

      for (int i = 0; i < sections.length; i++) {
         ChunkSection section = sections[i];
         if (section != null && !section.isEmpty() && section.hasAny(ActivitySensorModule::candidate)) {
            int sy = bottomY + (i << 4);

            for (int y = 0; y < 16; y++) {
               for (int z = 0; z < 16; z++) {
                  for (int x = 0; x < 16; x++) {
                     BlockState st = section.getBlockState(x, y, z);
                     if (!st.isAir()) {
                        if (st.isOf(Blocks.BELL)) {
                           village = true;
                        } else {
                           ActivitySensorModule.Sign s = signOf(st);
                           if (s != null && (s.cat() != ActivitySensorModule.Cat.LIGHT || sy + y <= colTop[x * 16 + z] - 4)) {
                              counts.computeIfAbsent(st.getBlock(), k -> new int[1])[0]++;
                              signFor.put(st.getBlock(), s);
                              heat[x / 4 * 4 + z / 4] = heat[x / 4 * 4 + z / 4] + (float)s.weight();
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      EnumMap<ActivitySensorModule.Cat, Double> reasons = new EnumMap<>(ActivitySensorModule.Cat.class);

      for (Entry<Block, int[]> e : counts.entrySet()) {
         ActivitySensorModule.Sign s = signFor.get(e.getKey());
         reasons.merge(s.cat(), s.weight() * Math.min(e.getValue()[0], s.cap()), Double::sum);
      }

      if (this.tunnels.get()) {
         int straight = tunnelCells(world, chunk, colTop, heat);
         if (straight > 0) {
            reasons.put(ActivitySensorModule.Cat.TUNNELS, Math.min(straight, 60) * 0.12);
         }
      }

      Box box = new Box(startX, world.getBottomY(), startZ, startX + 16, world.getBottomY() + world.getHeight(), startZ + 16);
      int decor = 0;

      for (Entity e : world.getOtherEntities(null, box, ex -> ex instanceof ItemFrameEntity || ex instanceof ArmorStandEntity || ex instanceof EndCrystalEntity)) {
         decor++;
         int cell = Math.floorMod((int)Math.floor(e.getX()), 16) / 4 * 4 + Math.floorMod((int)Math.floor(e.getZ()), 16) / 4;
         heat[cell] += 2.0F;
      }

      if (decor > 0) {
         reasons.put(ActivitySensorModule.Cat.ENTITIES, Math.min(decor, 8) * 2.0);
      }

      double score = 0.0;

      for (double v : reasons.values()) {
         score += v;
      }

      if (village) {
         score *= 0.2;
      }

      return new ActivitySensorModule.ChunkScan(
         chunk.getPos().toLong(), score, reasons, heat, surface, top == Integer.MIN_VALUE ? world.getBottomY() : top, village, now
      );
   }

   private static int tunnelCells(World world, WorldChunk chunk, int[] colTop, float[] heat) {
      int startX = chunk.getPos().getStartX();
      int startZ = chunk.getPos().getStartZ();
      int bottom = world.getBottomY() + 2;
      Mutable p = new Mutable();
      int count = 0;

      for (int lx = 0; lx < 16; lx++) {
         for (int lz = 0; lz < 16; lz++) {
            int x = startX + lx;
            int z = startZ + lz;
            int maxY = colTop[lx * 16 + lz] - 5;

            for (int y = bottom; y < maxY; y++) {
               if (air(chunk, p.set(x, y, z)) && air(chunk, p.set(x, y + 1, z)) && !air(chunk, p.set(x, y - 1, z)) && !air(chunk, p.set(x, y + 2, z))) {
                  boolean alongZ = solid(world, p.set(x + 1, y, z))
                     && solid(world, p.set(x - 1, y, z))
                     && solid(world, p.set(x + 1, y + 1, z))
                     && solid(world, p.set(x - 1, y + 1, z));
                  boolean alongX = !alongZ
                     && solid(world, p.set(x, y, z + 1))
                     && solid(world, p.set(x, y, z - 1))
                     && solid(world, p.set(x, y + 1, z + 1))
                     && solid(world, p.set(x, y + 1, z - 1));
                  if (alongZ || alongX) {
                     int dx = alongX ? 1 : 0;
                     int dz = alongZ ? 1 : 0;
                     if (sameProfile(world, p, x + dx, y, z + dz, alongZ) && sameProfile(world, p, x - dx, y, z - dz, alongZ)) {
                        count++;
                        heat[lx / 4 * 4 + lz / 4] = heat[lx / 4 * 4 + lz / 4] + 0.12F;
                        y++;
                     }
                  }
               }
            }
         }
      }

      return count;
   }

   private static boolean sameProfile(World w, Mutable p, int x, int y, int z, boolean alongZ) {
      if (!w.getBlockState(p.set(x, y, z)).isAir() || !w.getBlockState(p.set(x, y + 1, z)).isAir()) {
         return false;
      } else if (!w.getBlockState(p.set(x, y - 1, z)).isAir() && !w.getBlockState(p.set(x, y + 2, z)).isAir()) {
         return alongZ ? solid(w, p.set(x + 1, y, z)) && solid(w, p.set(x - 1, y, z)) : solid(w, p.set(x, y, z + 1)) && solid(w, p.set(x, y, z - 1));
      } else {
         return false;
      }
   }

   private static boolean air(WorldChunk chunk, BlockPos pos) {
      return chunk.getBlockState(pos).isAir();
   }

   private static boolean solid(World w, BlockPos pos) {
      BlockState s = w.getBlockState(pos);
      return !s.isAir() && s.isOpaqueFullCube();
   }

   private void rebuild(MinecraftClient client) {
      double k = 2.0 + (10.0 - this.sensitivity.getFloat()) * 1.6;
      int min = this.minChance.getInt();
      List<ActivitySensorModule.Flag> out = new ArrayList<>();

      for (ActivitySensorModule.ChunkScan s : this.scans.values()) {
         if (!(s.score() <= 0.0)) {
            double near = 0.0;
            int cx = ChunkPos.getPackedX(s.key());
            int cz = ChunkPos.getPackedZ(s.key());

            for (int dx = -1; dx <= 1; dx++) {
               for (int dz = -1; dz <= 1; dz++) {
                  if (dx != 0 || dz != 0) {
                     ActivitySensorModule.ChunkScan n = this.scans.get(ChunkPos.toLong(cx + dx, cz + dz));
                     if (n != null) {
                        near += n.score();
                     }
                  }
               }
            }

            double total = s.score() + near * 0.25;
            int chance = (int)Math.min(99L, Math.round(100.0 * (1.0 - Math.exp(-total / k))));
            if (chance >= min) {
               out.add(new ActivitySensorModule.Flag(s.key(), chance, s, topReasons(s)));
            }
         }
      }

      out.sort(Comparator.comparingInt(ActivitySensorModule.Flag::chance).reversed());
      this.flags = List.copyOf(out);
      if (this.alerts.get() && client.player != null) {
         for (ActivitySensorModule.Flag f : this.flags) {
            if (f.chance() >= this.alertChance.getInt() && this.alerted.add(f.key())) {
               int x = ChunkPos.getPackedX(f.key()) * 16 + 8;
               int z = ChunkPos.getPackedZ(f.key()) * 16 + 8;
               int dist = (int)Math.round(Math.hypot(x - client.player.getX(), z - client.player.getZ()));
               Notifications.push(
                  "Possible base  " + f.chance() + "%",
                  x + ", " + z + "   ·   " + dist + "m   ·   " + f.reason(),
                  Icons.Type.MAP_PIN,
                  chanceColor(f.chance()),
                  7000L
               );
            }
         }
      }
   }

   private static String topReasons(ActivitySensorModule.ChunkScan s) {
      List<Entry<ActivitySensorModule.Cat, Double>> list = new ArrayList<>(s.reasons().entrySet());
      list.sort(Entry.<ActivitySensorModule.Cat, Double>comparingByValue().reversed());
      StringBuilder b = new StringBuilder();

      for (int i = 0; i < Math.min(2, list.size()); i++) {
         if (i > 0) {
            b.append(", ");
         }

         b.append(list.get(i).getKey().label);
      }

      if (s.village()) {
         b.append(b.length() > 0 ? " (village)" : "Village");
      }

      return b.toString();
   }

   private static int chanceColor(int chance) {
      float t = Math.max(0.0F, Math.min(1.0F, (chance - 30) / 65.0F));
      return t < 0.5F ? Ui.lerp(-10300533, -14249, t * 2.0F) : Ui.lerp(-14249, -41892, (t - 0.5F) * 2.0F);
   }

   private void render(WorldRenderContext context) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.world != null && mc.player != null && !this.flags.isEmpty()) {
         Matrix4f m = Esp3D.matrix(context);
         VertexConsumer soft = Esp3D.soft(context);
         VertexConsumer lines = Esp3D.lines(context);
         VertexConsumer glow = Esp3D.glow(context);
         double time = System.currentTimeMillis() % 1000000L / 1000.0;

         for (ActivitySensorModule.Flag f : this.flags) {
            ActivitySensorModule.ChunkScan s = f.scan();
            int c = chanceColor(f.chance()) | 0xFF000000;
            int rgb = c & 16777215;
            double x1 = ChunkPos.getPackedX(f.key()) * 16.0;
            double z1 = ChunkPos.getPackedZ(f.key()) * 16.0;
            double x2 = x1 + 16.0;
            double z2 = z1 + 16.0;
            float topY = s.top() + 0.08F;
            float strength = f.chance() / 100.0F;
            double phase = x1 * 0.013 + z1 * 0.017;
            if (this.heatmap.get()) {
               float maxHeat = 0.01F;

               for (float h : s.heat()) {
                  maxHeat = Math.max(maxHeat, h);
               }

               for (int cell = 0; cell < 16; cell++) {
                  float h = s.heat()[cell] / maxHeat;
                  float wave = 0.85F + 0.15F * (float)Math.sin(time * 2.4 + cell * 0.7 + phase);
                  float a = (0.05F + 0.38F * h) * wave * (0.5F + 0.5F * strength);
                  double tx = x1 + cell / 4 * 4;
                  double tz = z1 + cell % 4 * 4;
                  float ty = s.surface()[cell] + 0.06F;
                  tile(soft, m, tx + 0.15, tz + 0.15, tx + 3.85, tz + 3.85, ty, alpha(a) << 24 | rgb);
               }
            }

            float bl = 3.2F;
            int lc = -436207616 | rgb;
            bracket(lines, m, x1, z1, 1, 1, topY, bl, lc);
            bracket(lines, m, x2, z1, -1, 1, topY, bl, lc);
            bracket(lines, m, x1, z2, 1, -1, topY, bl, lc);
            bracket(lines, m, x2, z2, -1, -1, topY, bl, lc);
            if (this.scanner.get()) {
               double cycle = (time * 0.45 + phase) % 1.0;
               float sy = topY + (float)(cycle * 22.0);
               int sc = alpha((float)(1.0 - cycle) * 0.9F) << 24 | rgb;
               double in = cycle * 2.5;
               square(lines, m, x1 + in, z1 + in, x2 - in, z2 - in, sy, sc);

               for (int i = 0; i < 4; i++) {
                  double px = i % 2 == 0 ? x1 + 0.5 : x2 - 0.5;
                  double pz = i < 2 ? z1 + 0.5 : z2 - 0.5;
                  lines.vertex(m, (float)px, topY, (float)pz).color(-1073741824 | rgb).lineWidth(1.6F);
                  lines.vertex(m, (float)px, topY + 10.0F * strength + 4.0F, (float)pz).color(rgb).lineWidth(1.6F);
               }

               double pulse = (time * 0.7 + phase) % 1.0;
               Glow.groundRing(glow, m, x1 + 8.0, topY + 0.02, z1 + 8.0, 1.5 + 5.5 * pulse, 0.35, alpha((float)(1.0 - pulse) * 0.7F) << 24 | rgb, 48);
            }

            if (this.labels.get()) {
               double cxm = x1 + 8.0;
               double czm = z1 + 8.0;
               Text big = Ui.bold(f.chance() + "%");
               Text small = Ui.t(f.reason().isEmpty() ? "Possible base" : f.reason());
               WorldLabel.draw(context, cxm, topY + 5.5, czm, big, small, c, -4670526, -1206906346, 1.0F, true);
            }
         }
      }
   }

   private static void tile(VertexConsumer b, Matrix4f m, double x1, double z1, double x2, double z2, float y, int color) {
      b.vertex(m, (float)x1, y, (float)z1).color(color);
      b.vertex(m, (float)x2, y, (float)z1).color(color);
      b.vertex(m, (float)x2, y, (float)z2).color(color);
      b.vertex(m, (float)x1, y, (float)z2).color(color);
   }

   private static void bracket(VertexConsumer l, Matrix4f m, double x, double z, int sx, int sz, float y, float len, int color) {
      l.vertex(m, (float)x, y, (float)z).color(color).lineWidth(2.2F);
      l.vertex(m, (float)(x + sx * len), y, (float)z).color(color & 16777215).lineWidth(2.2F);
      l.vertex(m, (float)x, y, (float)z).color(color).lineWidth(2.2F);
      l.vertex(m, (float)x, y, (float)(z + sz * len)).color(color & 16777215).lineWidth(2.2F);
      l.vertex(m, (float)x, y, (float)z).color(color).lineWidth(2.2F);
      l.vertex(m, (float)x, y + len * 0.6F, (float)z).color(color & 16777215).lineWidth(2.2F);
   }

   private static void square(VertexConsumer l, Matrix4f m, double x1, double z1, double x2, double z2, float y, int c) {
      double[][] e = new double[][]{{x1, z1, x2, z1}, {x2, z1, x2, z2}, {x2, z2, x1, z2}, {x1, z2, x1, z1}};

      for (double[] s : e) {
         l.vertex(m, (float)s[0], y, (float)s[1]).color(c).lineWidth(1.6F);
         l.vertex(m, (float)s[2], y, (float)s[3]).color(c).lineWidth(1.6F);
      }
   }

   private static int alpha(float a) {
      return Math.max(0, Math.min(255, Math.round(a * 255.0F)));
   }

   static {
      sign(ActivitySensorModule.Cat.STORAGE, 1.5, 10, Blocks.CHEST, Blocks.BARREL);
      sign(ActivitySensorModule.Cat.STORAGE, 2.0, 6, Blocks.TRAPPED_CHEST);
      sign(ActivitySensorModule.Cat.STORAGE, 4.0, 8, Blocks.ENDER_CHEST);
      sign(ActivitySensorModule.Cat.STORAGE, 2.5, 8, Blocks.HOPPER);
      sign(ActivitySensorModule.Cat.STATIONS, 2.0, 3, Blocks.CRAFTING_TABLE);
      sign(ActivitySensorModule.Cat.STATIONS, 1.5, 6, Blocks.FURNACE);
      sign(ActivitySensorModule.Cat.STATIONS, 1.0, 4, Blocks.BLAST_FURNACE, Blocks.SMITHING_TABLE, Blocks.CARTOGRAPHY_TABLE);
      sign(ActivitySensorModule.Cat.STATIONS, 0.5, 4, Blocks.SMOKER, Blocks.GRINDSTONE, Blocks.STONECUTTER, Blocks.LOOM);
      sign(ActivitySensorModule.Cat.STATIONS, 3.0, 3, Blocks.ANVIL, Blocks.CHIPPED_ANVIL, Blocks.DAMAGED_ANVIL);
      sign(ActivitySensorModule.Cat.STATIONS, 3.5, 2, Blocks.ENCHANTING_TABLE);
      sign(ActivitySensorModule.Cat.STATIONS, 1.5, 3, Blocks.BREWING_STAND);
      sign(ActivitySensorModule.Cat.STATIONS, 0.6, 12, Blocks.BOOKSHELF);
      sign(ActivitySensorModule.Cat.RARE, 6.0, 3, Blocks.BEACON, Blocks.NETHERITE_BLOCK, Blocks.DIAMOND_BLOCK);
      sign(ActivitySensorModule.Cat.RARE, 5.0, 3, Blocks.RESPAWN_ANCHOR, Blocks.LODESTONE);
      sign(ActivitySensorModule.Cat.RARE, 4.0, 2, Blocks.CONDUIT);
      sign(ActivitySensorModule.Cat.RARE, 0.5, 12, Blocks.NETHER_PORTAL);
      sign(ActivitySensorModule.Cat.RARE, 2.5, 4, Blocks.EMERALD_BLOCK, Blocks.GOLD_BLOCK, Blocks.IRON_BLOCK);
      sign(ActivitySensorModule.Cat.REDSTONE, 2.0, 6, Blocks.PISTON, Blocks.STICKY_PISTON, Blocks.COMPARATOR);
      sign(ActivitySensorModule.Cat.REDSTONE, 2.5, 6, Blocks.OBSERVER);
      sign(ActivitySensorModule.Cat.REDSTONE, 1.0, 8, Blocks.REPEATER, Blocks.DROPPER);
      sign(ActivitySensorModule.Cat.REDSTONE, 1.5, 6, Blocks.POWERED_RAIL, Blocks.DETECTOR_RAIL, Blocks.ACTIVATOR_RAIL);
      sign(ActivitySensorModule.Cat.REDSTONE, 0.4, 10, Blocks.REDSTONE_WIRE);
      sign(ActivitySensorModule.Cat.BUILD, 0.4, 20, Blocks.GLASS, Blocks.QUARTZ_BLOCK, Blocks.SMOOTH_QUARTZ);
      sign(ActivitySensorModule.Cat.BUILD, 0.25, 20, Blocks.OBSIDIAN);
      sign(ActivitySensorModule.Cat.BUILD, 1.5, 6, Blocks.SCAFFOLDING);
      sign(ActivitySensorModule.Cat.FARM, 0.3, 30, Blocks.FARMLAND);
      sign(ActivitySensorModule.Cat.FARM, 1.0, 6, Blocks.COMPOSTER);
   }

   private static enum Cat {
      STORAGE("Storage"),
      STATIONS("Work blocks"),
      RARE("Rare blocks"),
      REDSTONE("Redstone"),
      BUILD("Built blocks"),
      LIGHT("Lights"),
      FARM("Farms"),
      TUNNELS("Tunnels"),
      ENTITIES("Decorations");

      final String label;

      private Cat(String label) {
         this.label = label;
      }
   }

   private record ChunkScan(
      long key, double score, EnumMap<ActivitySensorModule.Cat, Double> reasons, float[] heat, int[] surface, int top, boolean village, long time
   ) {
   }

   private record Flag(long key, int chance, ActivitySensorModule.ChunkScan scan, String reason) {
   }

   private record Sign(ActivitySensorModule.Cat cat, double weight, int cap) {
   }
}
