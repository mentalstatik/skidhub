package dev.larp.addon.scan;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import org.slf4j.LoggerFactory;

public final class AmethystScanner {
   public static final int MAX_DISTANCE = 32;
   private static final int[][] NEIGHBORS;
   public final Map<ChunkPos, Set<BlockPos>> foundPositions;
   private final Set<Long> queuedChunks;
   private final LinkedBlockingQueue<long[]> scanQueue;
   private final AtomicBoolean scannerRunning;
   private final AtomicLong revision;
   private final ClientWorld world;
   private final ExecutorService executor;
   private volatile boolean active;
   private volatile long viewCenter;
   private int tickCounter;

   public AmethystScanner(ClientWorld var1, ExecutorService var2, int var3, int var4) {
      ConcurrentHashMap var6 = new ConcurrentHashMap();
      this.foundPositions = var6;
      KeySetView var16 = ConcurrentHashMap.newKeySet();
      this.queuedChunks = var16;
      LinkedBlockingQueue var17 = new LinkedBlockingQueue();
      this.scanQueue = var17;
      AtomicBoolean var18 = new AtomicBoolean();
      this.scannerRunning = var18;
      AtomicLong var19 = new AtomicLong();
      this.revision = var19;
      this.active = true;
      this.world = var1;
      this.executor = var2;
      long var24 = ChunkPos.toLong(var3, var4);
      this.viewCenter = var24;
   }

   public void close() {
      this.active = false;
      this.foundPositions.clear();
      this.scanQueue.clear();
      this.queuedChunks.clear();
      this.revision.incrementAndGet();
   }

   public void unload(int var1, int var2) {
      ChunkPos var3 = new ChunkPos(var1, var2);
      if (this.foundPositions.remove(var3) != null) {
         this.revision.incrementAndGet();
      }
   }

   public static boolean inRange(int var0, int var1, int var2, int var3) {
      return Math.abs((long)var0 - var2) <= 32L && Math.abs((long)var1 - var3) <= 32L;
   }

   private boolean inRange(int var1, int var2) {
      long var10 = this.viewCenter;
      int var16 = (int)var10;
      int var19 = (int)(var10 >> 32);
      return inRange(var1, var2, var16, var19);
   }

   public void tick(int var1, int var2) {
      long var7 = ChunkPos.toLong(var1, var2);
      boolean var42;
      if (this.viewCenter != var7) {
         var42 = true;
      } else {
         var42 = false;
      }

      this.viewCenter = var7;
      if (var42) {
         this.revision.incrementAndGet();
      }

      for (ChunkPos var33 : List.copyOf(this.foundPositions.keySet())) {
         int var46 = var33.x;
         int var54 = var33.z;
         if (!this.inRange(var46, var54)) {
            int var48 = var33.x;
            int var56 = var33.z;
            this.unload(var48, var56);
         }
      }

      int var50 = this.tickCounter + 1;
      this.tickCounter = var50;
      if (var50 % 60 != 0 && !var42) {
         this.kick();
      } else {
         this.enqueueFullScan(var1, var2);
      }
   }

   private void scanChunk(WorldChunk var1) {
      Set var9 = scanPositions(this.world, var1);
      if (this.active) {
         ChunkPos var13 = var1.getPos();
         int var30 = var13.x;
         int var39 = var13.z;
         if (this.inRange(var30, var39)) {
            if (this.world.getChunkManager().getWorldChunk(var13.x, var13.z, false) != var1) {
               return;
            }

            if (var9.isEmpty()) {
               int var35 = var13.x;
               int var43 = var13.z;
               this.unload(var35, var43);
               return;
            }

            if (!var9.equals(this.foundPositions.put(var13, var9))) {
               this.revision.incrementAndGet();
               return;
            }
         }
      }
   }

   private void drain() {
      label37: {
         try {
            try {
               while (true) {
                  if (!this.active) {
                     break label37;
                  }

                  long[] var14 = this.scanQueue.poll();
                  if (var14 == null) {
                     break label37;
                  }

                  int var18 = (int)var14[0];
                  int var22 = (int)var14[1];
                  this.queuedChunks.remove(ChunkPos.toLong(var18, var22));
                  if (this.inRange(var18, var22)) {
                     WorldChunk var44 = this.world.getChunkManager().getWorldChunk(var18, var22, false);
                     if (var44 != null) {
                        this.scanChunk(var44);
                     }
                  }
               }
            } catch (Throwable var5) {
               LoggerFactory.getLogger("amethyst-scan").error("Amethyst scan failed", var5);
            }
         } catch (Throwable var6) {
            this.scannerRunning.set(false);
            this.kick();
            throw var6;
         }

         this.scannerRunning.set(false);
         this.kick();
         return;
      }

      this.scannerRunning.set(false);
      this.kick();
   }

   public long revision() {
      return this.revision.get();
   }

   public void kick() {
      if (this.active && !this.scanQueue.isEmpty() && this.scannerRunning.compareAndSet(false, true)) {
         this.executor.submit(this::drain);
      }
   }

   public void enqueueFullScan(int var1, int var2) {
      long var24 = ChunkPos.toLong(var1, var2);
      this.viewCenter = var24;
      this.enqueueChunk(var1, var2);

      for (int var7 = 1; var7 <= 32; var7++) {
         for (int var8 = -var7; var8 <= var7; var8++) {
            int var36 = var1 + var8;
            int var48 = var2 - var7;
            this.enqueueChunk(var36, var48);
            int var38 = var1 + var8;
            int var51 = var2 + var7;
            this.enqueueChunk(var38, var51);
         }

         for (int var55 = -var7 + 1; var55 < var7; var55++) {
            int var32 = var1 - var7;
            int var42 = var2 + var55;
            this.enqueueChunk(var32, var42);
            int var34 = var1 + var7;
            int var45 = var2 + var55;
            this.enqueueChunk(var34, var45);
         }
      }

      this.kick();
   }

   public static BlockPos findGeodeCenter(ClientWorld var0, WorldChunk var1) {
      boolean var9 = false;

      for (ChunkSection var30 : var1.getSectionArray()) {
         if (var30 != null && var30.hasAny(var0x -> var0x.isOf(Blocks.AMETHYST_BLOCK) || var0x.isOf(Blocks.BUDDING_AMETHYST))) {
            var9 = true;
            break;
         }
      }

      if (!var9) {
         return null;
      } else {
         long var123 = 0L;
         long var125 = 0L;
         long var14 = 0L;
         int var16 = 0;
         ChunkPos var45 = var1.getPos();
         Mutable var46 = new Mutable();

         for (int var19 = 0; var19 < 16; var19++) {
            for (int var20 = 0; var20 < 16; var20++) {
               for (int var21 = -58; var21 <= 30; var21++) {
                  var46.set(var45.getStartX() + var19, var21, var45.getStartZ() + var20);
                  BlockState var56 = var0.getBlockState(var46);
                  if (var56.isOf(Blocks.AMETHYST_BLOCK) || var56.isOf(Blocks.BUDDING_AMETHYST)) {
                     var123 += var46.getX();
                     var125 += var46.getY();
                     var14 += var46.getZ();
                     var16++;
                  }
               }
            }
         }

         if (var16 == 0) {
            return null;
         } else {
            int var103 = (int)(var123 / var16);
            int var110 = (int)(var125 / var16);
            int var118 = (int)(var14 / var16);
            return new BlockPos(var103, var110, var118);
         }
      }
   }

   public static Set<BlockPos> scanPositions(ClientWorld var0, WorldChunk var1) {
      HashSet var2 = new HashSet();
      BlockPos var25 = findGeodeCenter(var0, var1);
      if (var25 == null) {
         return var2;
      } else {
         Mutable var28 = new Mutable();
         Mutable var29 = new Mutable();

         for (int var11 = -8; var11 <= 8; var11++) {
            for (int var12 = -8; var12 <= 8; var12++) {
               for (int var13 = -8; var13 <= 8; var13++) {
                  var28.set(var25.getX() + var11, var25.getY() + var12, var25.getZ() + var13);
                  BlockState var39 = var0.getBlockState(var28);
                  if ((var39.isOf(Blocks.AIR) || var39.isOf(Blocks.AMETHYST_CLUSTER)) && var0.getLightLevel(LightType.BLOCK, var28) == 0) {
                     int var15 = Integer.MIN_VALUE;
                     int var16 = 0;
                     int var17 = 0;
                     boolean var18 = false;
                     int var52 = NEIGHBORS.length;

                     for (int var21 = 0; var21 < var52; var21++) {
                        int[] var56 = NEIGHBORS[var21];
                        var29.set(var28.getX() + var56[0], var28.getY() + var56[1], var28.getZ() + var56[2]);
                        int var60 = var0.getLightLevel(LightType.BLOCK, var29);
                        if (var60 > 4) {
                           var18 = true;
                           break;
                        }

                        if (var15 == Integer.MIN_VALUE && var60 == 4 && var0.getBlockState(var29).isOf(Blocks.AIR)) {
                           var15 = var29.getX();
                           var16 = var29.getY();
                           var17 = var29.getZ();
                        }
                     }

                     if (!var18 && var15 != Integer.MIN_VALUE) {
                        int var78 = NEIGHBORS.length;

                        for (int var164 = 0; var164 < var78; var164++) {
                           int[] var82 = NEIGHBORS[var164];
                           var29.set(var15 + var82[0], var16 + var82[1], var17 + var82[2]);
                           if (var0.getLightLevel(LightType.BLOCK, var29) > 4) {
                              var18 = true;
                              break;
                           }
                        }

                        if (!var18) {
                           var2.add(var28.toImmutable());
                           if (var2.size() >= 9000) {
                              break;
                           }
                        }
                     }
                  }
               }
            }
         }

         return var2;
      }
   }

   public void enqueueChunk(int var1, int var2) {
      if (this.active && this.inRange(var1, var2) && this.queuedChunks.add(ChunkPos.toLong(var1, var2))) {
         long[] var22 = new long[2];
         long var25 = var1;
         var22[0] = var25;
         long var28 = var2;
         var22[1] = var28;
         this.scanQueue.offer(var22);
      }
   }

   public Map<ChunkPos, Integer> chunkCounts() {
      HashMap<ChunkPos, Integer> var1 = new HashMap<>();
      HashSet var11 = new HashSet();
      Iterator<Set<BlockPos>> var15 = this.foundPositions.values().iterator();

      while (var15.hasNext()) {
         for (BlockPos var27 : var15.next()) {
            ChunkPos var28 = new ChunkPos(var27);
            int var37 = var28.x;
            int var41 = var28.z;
            if (this.inRange(var37, var41) && var11.add(var27)) {
               var1.merge(var28, 1, Integer::sum);
            }
         }
      }

      return var1;
   }

   static {
      int[][] var21 = new int[6][];
      int[] var42 = new int[]{1, 0, 0};
      var21[0] = var42;
      int[] var44 = new int[]{-1, 0, 0};
      var21[1] = var44;
      int[] var46 = new int[]{0, 1, 0};
      var21[2] = var46;
      int[] var48 = new int[]{0, -1, 0};
      var21[3] = var48;
      int[] var50 = new int[]{0, 0, 1};
      var21[4] = var50;
      int[] var52 = new int[]{0, 0, -1};
      var21[5] = var52;
      NEIGHBORS = var21;
   }
}
