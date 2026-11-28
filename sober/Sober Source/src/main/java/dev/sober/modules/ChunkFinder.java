package dev.sober.modules;

import dev.sober.gui.Notifications;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.Color;
import dev.sober.render.Render3D;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.ColorSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Join;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public class ChunkFinder extends Module {
   private static final int SETTLE_TICKS = 200;
   private static final int PER_TICK = 8;
   private static final double BASE_Y = 55.0;
   private final Setting<Integer> mergeRadius = this.add(
      new IntSetting("Merge Radius", "Hives within this many chunks of each other merge to one middle flag", 4, 1, 8)
   );
   private final Setting<Boolean> notify = this.add(new BoolSetting("Notifications", "Pop a notification for every new chunk", true));
   private final Setting<Boolean> beam = this.add(new BoolSetting("Beam", "Light beam above every flag", false));
   private final Setting<Color> color = this.add(new ColorSetting("Color", "Color of the flagged chunks.", new Color(255, 178, 36, 255)));
   private final LongSet hits = new LongOpenHashSet();
   private final LongSet announced = new LongOpenHashSet();
   private final Long2IntOpenHashMap seen = new Long2IntOpenHashMap();
   private final Long2LongOpenHashMap appeared = new Long2LongOpenHashMap();
   private LongSet flags = LongSet.of();
   private int cursor;
   private int ticks;
   private boolean dirty;
   private int builtRadius;

   public ChunkFinder() {
      super("ChunkFinder", "Highlights Donut SMP chunks that match a rare world signal worth checking.", Category.BASE_FINDING);
      ClientPlayConnectionEvents.JOIN.register((Join)(handler, sender, client) -> this.reset());
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(handler, client) -> this.reset());
   }

   @Override
   public void onEnable() {
      this.reset();
   }

   @Override
   public void onDisable() {
      this.reset();
   }

   @Override
   public String getInfoString() {
      return this.flags.isEmpty() ? null : String.valueOf(this.flags.size());
   }

   @Override
   public void onTick() {
      if (mc.world != null && mc.player != null) {
         this.ticks++;
         int view = (Integer)mc.options.getViewDistance().getValue();
         ChunkPos center = mc.player.getChunkPos();
         int width = view * 2 + 1;
         int area = width * width;
         if (area > 0) {
            for (int i = 0; i < 8; i++) {
               int index = this.cursor % area;
               this.cursor = (this.cursor + 1) % area;
               int x = center.x + index % width - view;
               int z = center.z + index / width - view;
               WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(x, z, false);
               if (chunk != null && !chunk.isEmpty()) {
                  long key = ChunkPos.toLong(x, z);
                  this.seen.putIfAbsent(key, this.ticks);
                  boolean settled = this.ticks - this.seen.get(key) >= 200;
                  if (settled && hasFullHive(chunk)) {
                     if (this.hits.add(key)) {
                        this.dirty = true;
                     }

                     if (this.announced.add(key)) {
                        this.announce(x, z);
                     }
                  } else if (this.hits.remove(key)) {
                     this.dirty = true;
                  }
               }
            }

            if (this.hits.removeIf(keyx -> outside(keyx, center, view))) {
               this.dirty = true;
            }

            this.seen.keySet().removeIf(keyx -> outside(keyx, center, view));
            if (this.dirty || this.mergeRadius.get() != this.builtRadius) {
               this.rebuild();
            }
         }
      }
   }

   private void rebuild() {
      this.dirty = false;
      this.builtRadius = this.mergeRadius.get();
      if (this.hits.size() < 2) {
         this.flags = new LongOpenHashSet(this.hits);
      } else {
         int radius = Math.max(1, this.builtRadius);
         LongSet out = new LongOpenHashSet();
         LongSet visited = new LongOpenHashSet();
         LongIterator var4 = this.hits.iterator();

         while (var4.hasNext()) {
            long start = (Long)var4.next();
            if (visited.add(start)) {
               LongArrayList group = new LongArrayList();
               LongArrayFIFOQueue queue = new LongArrayFIFOQueue();
               queue.enqueue(start);

               while (!queue.isEmpty()) {
                  long key = queue.dequeueLong();
                  group.add(key);
                  int cx = ChunkPos.getPackedX(key);
                  int cz = ChunkPos.getPackedZ(key);

                  for (int dx = -radius; dx <= radius; dx++) {
                     for (int dz = -radius; dz <= radius; dz++) {
                        if (dx != 0 || dz != 0) {
                           long next = ChunkPos.toLong(cx + dx, cz + dz);
                           if (this.hits.contains(next) && visited.add(next)) {
                              queue.enqueue(next);
                           }
                        }
                     }
                  }
               }

               out.add(group.size() == 1 ? group.getLong(0) : middle(group));
            }
         }

         this.flags = out;
      }
   }

   private static long middle(LongArrayList group) {
      long sx = 0L;
      long sz = 0L;

      for (int i = 0; i < group.size(); i++) {
         sx += ChunkPos.getPackedX(group.getLong(i));
         sz += ChunkPos.getPackedZ(group.getLong(i));
      }

      return ChunkPos.toLong((int)Math.round((double)sx / group.size()), (int)Math.round((double)sz / group.size()));
   }

   private static boolean hasFullHive(WorldChunk chunk) {
      for (ChunkSection section : chunk.getSectionArray()) {
         if (section != null && !section.isEmpty() && section.getBlockStateContainer().hasAny(ChunkFinder::fullHive)) {
            for (int x = 0; x < 16; x++) {
               for (int y = 0; y < 16; y++) {
                  for (int z = 0; z < 16; z++) {
                     if (fullHive(section.getBlockState(x, y, z))) {
                        return true;
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   private static boolean fullHive(BlockState state) {
      return (state.isOf(Blocks.BEEHIVE) || state.isOf(Blocks.BEE_NEST))
         && state.contains(Properties.HONEY_LEVEL)
         && (Integer)state.get(Properties.HONEY_LEVEL) == 5;
   }

   private static boolean outside(long key, ChunkPos center, int view) {
      return Math.abs(ChunkPos.getPackedX(key) - center.x) > view || Math.abs(ChunkPos.getPackedZ(key) - center.z) > view;
   }

   private void announce(int x, int z) {
      if (this.notify.get()) {
         Notifications.push("Chunk Finder", "X " + (x * 16 + 8) + "  Z " + (z * 16 + 8), Notifications.Type.INFO);
      }
   }

   private void reset() {
      this.hits.clear();
      this.announced.clear();
      this.seen.clear();
      this.appeared.clear();
      this.flags = LongSet.of();
      this.cursor = 0;
      this.ticks = 0;
      this.dirty = false;
      this.builtRadius = this.mergeRadius.get();
   }

   @Override
   public void onRender(Render3D renderer) {
      LongSet current = this.flags;
      this.appeared.keySet().removeIf(keyx -> !current.contains(keyx));
      if (!current.isEmpty()) {
         long now = System.currentTimeMillis();
         Color base = this.color.get();
         double pulse = 0.82 + 0.18 * Math.sin(now / 420.0);
         double spin = now / 2600.0;
         LongIterator var10 = current.iterator();

         while (var10.hasNext()) {
            long key = (Long)var10.next();
            long since = this.appeared.computeIfAbsent(key, k -> now);
            double fade = Math.min(1.0, (now - since) / 350.0);
            double ease = 1.0 - Math.pow(1.0 - fade, 3.0);
            double x1 = ChunkPos.getPackedX(key) * 16.0;
            double z1 = ChunkPos.getPackedZ(key) * 16.0;
            double x2 = x1 + 16.0;
            double z2 = z1 + 16.0;
            double cx = x1 + 8.0;
            double cz = z1 + 8.0;
            double y = this.surface(55.0, cx, cz);
            if (renderer.inView(x1, y - 1.0, z1, x2, y + 1.0, z2)) {
               renderer.quad(x1, y, z1, x1, y, z2, x2, y, z2, x2, y, z1, base.withAlpha((int)(34.0 * ease)));
               renderer.disc(cx, y + 0.01, cz, 0.0, 8.0 * (0.6 + 0.4 * ease), base.withAlpha((int)(120.0 * pulse * ease)), base.withAlpha(0), 40);
               renderer.setLineWidth(2.5F);
               Color edge = base.withAlpha((int)(235.0 * ease));
               double arm = 4.0;
               corner(renderer, x1, z1, arm, arm, y, edge);
               corner(renderer, x2, z1, -arm, arm, y, edge);
               corner(renderer, x2, z2, -arm, -arm, y, edge);
               corner(renderer, x1, z2, arm, -arm, y, edge);
               renderer.setLineWidth(2.0F);
               hexagon(renderer, cx, cz, y + 0.02, 2.4 * ease, spin, base.withAlpha((int)(255.0 * ease)));
               hexagon(renderer, cx, cz, y + 0.02, 1.2 * ease, -spin, Color.WHITE.withAlpha((int)(170.0 * pulse * ease)));
               if (this.beam.get()) {
                  renderer.beam(cx, cz, y, y + 80.0, 0.28, base.withAlpha((int)(200.0 * ease)), pulse);
               }
            }
         }

         renderer.setLineWidth(2.0F);
      }
   }

   private static void corner(Render3D renderer, double x, double z, double ax, double az, double y, Color color) {
      renderer.line(x, y, z, x + ax, y, z, color);
      renderer.line(x, y, z, x, y, z + az, color);
   }

   private static void hexagon(Render3D renderer, double cx, double cz, double y, double radius, double rotation, Color color) {
      if (!(radius <= 0.01)) {
         for (int i = 0; i < 6; i++) {
            double a0 = rotation + (Math.PI / 3) * i;
            double a1 = a0 + (Math.PI / 3);
            renderer.line(cx + Math.cos(a0) * radius, y, cz + Math.sin(a0) * radius, cx + Math.cos(a1) * radius, y, cz + Math.sin(a1) * radius, color);
         }
      }
   }

   private double surface(double base, double x, double z) {
      if (mc.world == null) {
         return base;
      } else {
         int bx = (int)Math.floor(x);
         int bz = (int)Math.floor(z);
         int top = mc.world.getTopY(Type.WORLD_SURFACE, bx, bz);
         if (top <= mc.world.getBottomY()) {
            return base;
         } else {
            return mc.world.getFluidState(new BlockPos(bx, top - 1, bz)).isEmpty() ? base : Math.max(base, top + 0.04);
         }
      }
   }

   public LongSet radarChunks() {
      return this.isActive() ? this.flags : LongSet.of();
   }

   public int radarColor() {
      return -1728053248 | this.color.get().packed() & 16777215;
   }
}
