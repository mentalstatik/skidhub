package com.nexonclient.modules.misc;

import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Notifications;
import com.nexonclient.modules.BlockListSetting;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public class BlockNotifierModule extends Module {
   public final BlockListSetting blocks;
   public final BooleanSetting chat;
   public final BooleanSetting distance;
   private static BlockNotifierModule instance;
   private final Set<BlockPos> reported = new HashSet<>();
   private final Map<Long, Long> scannedAt = new HashMap<>();
   private final ArrayDeque<Long> queue = new ArrayDeque<>();
   private World lastWorld;
   private ChunkPos queueCenter;
   private long refilledAt;
   private static final long BUDGET_NANOS = 1500000L;
   private static final long RESCAN_MS = 15000L;

   public BlockNotifierModule() {
      super("Block Notifier", "MISC", "Notifies you with the name and coordinates when a chosen block is found.");
      this.blocks = this.addSetting(new BlockListSetting("Blocks", "Blocks to be notified about."));
      this.chat = this.addSetting(new BooleanSetting("Also in chat", false));
      this.distance = this.addSetting(new BooleanSetting("Show distance", true));
      this.blocks.add(Blocks.SPAWNER, true, -10300533);
      instance = this;
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(client -> {
         if (instance != null && instance.isEnabled()) {
            instance.tick(client);
         }
      });
   }

   @Override
   protected void onEnable() {
      this.clear();
   }

   private void clear() {
      this.reported.clear();
      this.scannedAt.clear();
      this.queue.clear();
      this.queueCenter = null;
      this.refilledAt = 0L;
   }

   private void tick(MinecraftClient mc) {
      if (mc.world != null && mc.player != null) {
         if (mc.world != this.lastWorld) {
            this.clear();
            this.lastWorld = mc.world;
         }

         long now = System.currentTimeMillis();
         ChunkPos pc = mc.player.getChunkPos();
         boolean moved = this.queueCenter == null || Math.max(Math.abs(pc.x - this.queueCenter.x), Math.abs(pc.z - this.queueCenter.z)) >= 2;
         if (moved || this.queue.isEmpty() && now - this.refilledAt > 1000L) {
            this.refilledAt = now;
            this.queueCenter = pc;
            this.queue.clear();
            int r = mc.options.getClampedViewDistance();

            for (int ring = 0; ring <= r; ring++) {
               for (int dx = -ring; dx <= ring; dx++) {
                  for (int dz = -ring; dz <= ring; dz++) {
                     if (Math.max(Math.abs(dx), Math.abs(dz)) == ring) {
                        long key = ChunkPos.toLong(pc.x + dx, pc.z + dz);
                        Long last = this.scannedAt.get(key);
                        if (last == null || now - last >= 15000L) {
                           this.queue.add(key);
                        }
                     }
                  }
               }
            }
         }

         if (!this.queue.isEmpty()) {
            long deadline = System.nanoTime() + 1500000L;
            LinkedHashMap<String, List<BlockPos>> found = new LinkedHashMap<>();

            while (!this.queue.isEmpty() && System.nanoTime() < deadline) {
               long key = this.queue.poll();
               Long last = this.scannedAt.get(key);
               if (last == null || now - last >= 15000L) {
                  WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(ChunkPos.getPackedX(key), ChunkPos.getPackedZ(key), false);
                  if (chunk == null) {
                     this.scannedAt.remove(key);
                  } else {
                     this.scannedAt.put(key, now);
                     this.scan(mc.world, chunk, found);
                  }
               }
            }

            for (Entry<String, List<BlockPos>> e : found.entrySet()) {
               this.announce(mc, e.getKey(), e.getValue());
            }
         }
      }
   }

   private void scan(World world, WorldChunk chunk, Map<String, List<BlockPos>> found) {
      ChunkSection[] sections = chunk.getSectionArray();
      int bottomY = chunk.getBottomY();
      int sx = chunk.getPos().getStartX();
      int sz = chunk.getPos().getStartZ();

      for (int i = 0; i < sections.length; i++) {
         ChunkSection section = sections[i];
         if (section != null && !section.isEmpty() && section.hasAny(st -> this.blocks.isActive(st.getBlock()))) {
            int sy = bottomY + (i << 4);

            for (int y = 0; y < 16; y++) {
               for (int z = 0; z < 16; z++) {
                  for (int x = 0; x < 16; x++) {
                     BlockState st2 = section.getBlockState(x, y, z);
                     if (this.blocks.isActive(st2.getBlock())) {
                        BlockPos pos = new BlockPos(sx + x, sy + y, sz + z);
                        if (this.reported.add(pos)) {
                           found.computeIfAbsent(nameOf(world, chunk, st2.getBlock(), pos), k -> new ArrayList<>()).add(pos);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static String nameOf(World world, WorldChunk chunk, Block block, BlockPos pos) {
      String name = block.getName().getString();
      if (block == Blocks.SPAWNER && chunk.getBlockEntity(pos) instanceof MobSpawnerBlockEntity spawner) {
         try {
            Entity mob = spawner.getLogic().getRenderedEntity(world, pos);
            if (mob != null) {
               return mob.getType().getName().getString() + " Spawner";
            }
         } catch (Throwable var7) {
         }
      }

      return name;
   }

   private void announce(MinecraftClient mc, String name, List<BlockPos> list) {
      BlockPos nearest = list.get(0);
      double best = Double.MAX_VALUE;

      for (BlockPos p : list) {
         double d = mc.player.squaredDistanceTo(p.toCenterPos());
         if (d < best) {
            best = d;
            nearest = p;
         }
      }

      int color = this.blocks.colorFor(mc.world.getBlockState(nearest).getBlock()) | 0xFF000000;
      String coords = "X " + nearest.getX() + "   Y " + nearest.getY() + "   Z " + nearest.getZ();
      if (this.distance.get()) {
         coords = coords + "   ·   " + Math.round(Math.sqrt(best)) + "m";
      }

      String title = list.size() == 1 ? name + " found" : list.size() + "x " + name + " found";
      Notifications.push(title, coords, Icons.Type.CUBE, color, 7000L);
      if (this.chat.get()) {
         mc.player.sendMessage(Text.literal("§7[§fNexon§7] §f" + title + " §7at §b" + nearest.getX() + ", " + nearest.getY() + ", " + nearest.getZ()), false);
      }
   }
}
