package dev.larp.addon.geode;

import dev.larp.addon.util.ScoreMath;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.ChunkNibbleArray;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.chunk.light.ChunkLightingView;

public final class GeodeFinder {
   private static final Direction[] FACES = Direction.values();
   private static final Direction[] REFERENCE_FACES;
   private final Map<ChunkPos, long[]> found;
   private final ArrayDeque<ChunkPos> queue;
   private final LinkedHashSet<ChunkPos> urgent;
   private final LinkedHashSet<ChunkPos> incoming;
   private final LinkedHashSet<ChunkPos> geometryDirty;
   private final Map<ChunkPos, long[]> referenceCenters;
   private final Map<ChunkPos, WorldChunk> referenceOwners;
   private final Map<ChunkPos, Integer> settle;
   private final Map<Long, ChunkNibbleArray> lights;
   private final Map<Long, Boolean> readyColumns;
   private final Map<ChunkSection, Boolean> geodes;
   private final LongArrayList pending;
   private final Mutable at;
   private final Mutable neighbor;
   private volatile ClientWorld world;
   private WorldChunk current;
   private int section;
   private int cell;
   private int cooldown;
   private int centerX;
   private int centerZ;
   private int radius;
   private int tick;
   private int urgentStreak;
   private int bestHash;
   private long bestPosition;
   private boolean hasBest;
   private boolean currentChanged;
   private final boolean palette;
   private final boolean reference;
   private int referencePhase;
   private int geodeCount;
   private int geodeX;
   private int geodeY;
   private int geodeZ;
   private long geodeSumX;
   private long geodeSumY;
   private long geodeSumZ;
   private volatile boolean rescan;
   private volatile boolean resetCenters;

   public GeodeFinder(boolean var1, boolean var2) {
      HashMap var4 = new HashMap();
      this.found = var4;
      ArrayDeque var21 = new ArrayDeque();
      this.queue = var21;
      LinkedHashSet var22 = new LinkedHashSet();
      this.urgent = var22;
      LinkedHashSet var23 = new LinkedHashSet();
      this.incoming = var23;
      LinkedHashSet var24 = new LinkedHashSet();
      this.geometryDirty = var24;
      HashMap var25 = new HashMap();
      this.referenceCenters = var25;
      HashMap var26 = new HashMap();
      this.referenceOwners = var26;
      HashMap var27 = new HashMap();
      this.settle = var27;
      HashMap var28 = new HashMap();
      this.lights = var28;
      HashMap var29 = new HashMap();
      this.readyColumns = var29;
      HashMap var30 = new HashMap();
      this.geodes = var30;
      LongArrayList var31 = new LongArrayList();
      this.pending = var31;
      Mutable var32 = new Mutable();
      this.at = var32;
      Mutable var33 = new Mutable();
      this.neighbor = var33;
      this.palette = var1;
      boolean var37;
      if (var2 && !var1) {
         var37 = true;
      } else {
         var37 = false;
      }

      this.reference = var37;
   }

   public GeodeFinder(boolean var1) {
      this(var1, false);
   }

   public GeodeFinder() {
      this(false);
   }

   public void clear() {
      LinkedHashSet<ChunkPos> var6 = this.incoming;
      synchronized (var6) {
         this.world = null;
         this.incoming.clear();
         this.geometryDirty.clear();
      }

      this.current = null;
      this.found.clear();
      this.queue.clear();
      this.urgent.clear();
      this.settle.clear();
      this.pending.clear();
      this.lights.clear();
      this.readyColumns.clear();
      this.geodes.clear();
      this.cooldown = 0;
      this.cell = 0;
      this.section = 0;
      this.rescan = false;
      this.urgentStreak = 0;
      this.tick = 0;
      this.currentChanged = false;
      this.referenceCenters.clear();
      this.referenceOwners.clear();
      this.resetCenters = false;
   }

   private boolean matches() {
      int var21 = this.at.getX() >> 4;
      int var25 = this.at.getZ() >> 4;
      if (!this.world.isOutOfHeightLimit(this.at) && this.world.isChunkLoaded(var21, var25) && this.lightingReady(var21, var25)) {
         BlockState var36 = this.world.getBlockState(this.at);
         if (!var36.isAir() && !var36.isOf(Blocks.AMETHYST_CLUSTER)) {
            return false;
         }

         ChunkLightingView var45 = this.world.getChunkManager().getLightingProvider().get(LightType.BLOCK);
         int var47 = var45.getLightLevel(this.at);
         if (var47 == 0) {
            int var138 = this.at.getY() >> 4;
            if (this.light(var21, var138, var25) == null) {
               return false;
            }

            int var11 = 0;
            int var12 = 0;
            boolean var13 = false;
            int var14 = 0;

            while (true) {
               if (var14 >= FACES.length) {
                  return ScoreMath.matches(var47, var13, 63, var11, var12);
               }

               Direction var59 = FACES[var14];
               this.neighbor.set(this.at.getX() + var59.getOffsetX(), this.at.getY() + var59.getOffsetY(), this.at.getZ() + var59.getOffsetZ());
               int var66 = this.neighbor.getX() >> 4;
               int var70 = this.neighbor.getZ() >> 4;
               if (this.world.isOutOfHeightLimit(this.neighbor) || !this.world.isChunkLoaded(var66, var70)) {
                  break;
               }

               if (!this.lightingReady(var66, var70)) {
                  return false;
               }

               BlockState var81 = this.world.getBlockState(this.neighbor);
               var13 |= isGeode(var81);
               if (var81.isAir()) {
                  if (var45.getLightLevel(this.neighbor) != 4) {
                     return false;
                  }

                  var11 |= 1 << var14;
                  var12 |= 1 << var14;
               }

               var14++;
            }
         }
      }

      return false;
   }

   private void enqueue(int var1, int var2) {
      if (this.world.isChunkLoaded(var1, var2)) {
         this.queue.addLast(new ChunkPos(var1, var2));
      }
   }

   public boolean advance(ClientWorld var1, int var2, int var3, int var4) {
      boolean var9 = false;
      if (this.world != var1) {
         this.clear();
         this.world = var1;
         var9 = true;
      }

      if (this.world == null) {
         return var9;
      } else {
         int var354 = this.tick + 1;
         this.tick = var354;
         if (this.cooldown > 0) {
            int var356 = this.cooldown - 1;
            this.cooldown = var356;
         }

         this.lights.clear();
         this.readyColumns.clear();
         this.geodes.clear();
         if (this.resetCenters) {
            this.resetCenters = false;
            this.referenceCenters.clear();
            this.referenceOwners.clear();
         }

         int var50;
         label290: {
            int var359 = Math.min(32, var4);
            var50 = Math.max(0, var359);
            int var361 = this.centerX;
            if (var2 == var361) {
               int var363 = this.centerZ;
               if (var3 == var363 && this.radius == var50) {
                  break label290;
               }
            }

            this.queue.clear();
            this.rescan = true;
         }

         this.centerX = var2;
         this.centerZ = var3;
         this.radius = var50;
         if (this.reference && this.tick % 20 == 0) {
            this.referenceCenters.keySet().removeIf(var1x -> !this.inView(var1x) || this.loaded(var1x) != this.referenceOwners.get(var1x));
            this.referenceOwners.keySet().retainAll(this.referenceCenters.keySet());
         }

         boolean var619;
         var619 = var9 | this.found.keySet().removeIf(var1x -> {
            if (this.inView(var1x) && this.world.isChunkLoaded(var1x.x, var1x.z)) {
               if (!this.palette) {
                  int var17x = var1x.x;
                  int var20x = var1x.z;
                  if (!this.lightingReady(var17x, var20x)) {
                     return true;
                  }
               }

               return false;
            } else {
               return true;
            }
         });
         label283:
         if (this.current != null) {
            ChunkPos var381 = this.current.getPos();
            if (this.inView(var381)) {
               ChunkPos var384 = this.current.getPos();
               if (this.loaded(var384) == this.current) {
                  break label283;
               }
            }

            this.current = null;
         }

         if (!this.palette && this.current != null) {
            int var391 = this.current.getPos().x;
            int var531 = this.current.getPos().z;
            if (!this.lightingReady(var391, var531)) {
               this.settle.put(this.current.getPos(), this.tick + 2);
               this.current = null;
            }
         }

         LinkedHashSet<ChunkPos> var94 = this.incoming;
         synchronized (var94) {
            for (ChunkPos var102 : this.geometryDirty) {
               this.referenceCenters.remove(var102);
               this.referenceOwners.remove(var102);
               if (this.current != null && this.current.getPos().equals(var102)) {
                  this.currentChanged = true;
               }
            }

            for (ChunkPos var344 : this.incoming) {
               if (this.inView(var344)) {
                  boolean var593;
                  if (!this.reference) {
                     var593 = true;
                  } else {
                     var593 = false;
                  }

                  this.prioritize(var344, var593);
                  this.settle.putIfAbsent(var344, this.tick + 2);
               }
            }

            this.incoming.clear();
            this.geometryDirty.clear();
         }

         Iterator var132 = this.settle.entrySet().iterator();

         while (var132.hasNext()) {
            Entry var332 = (Entry)var132.next();
            ChunkPos var514 = (ChunkPos)var332.getKey();
            if (!this.inView(var514)) {
               var132.remove();
            } else if ((Integer)var332.getValue() <= this.tick) {
               ChunkPos var519 = (ChunkPos)var332.getKey();
               this.prioritize(var519, false);
               var132.remove();
            }
         }

         this.urgent.removeIf(var1x -> !this.inView(var1x));
         if (this.queue.isEmpty() && (this.rescan || this.cooldown == 0)) {
            this.rescan = false;
            this.cooldown = 20;

            for (int var621 = 0; var621 <= this.radius; var621++) {
               for (int var625 = -var621; var625 <= var621; var625++) {
                  int var408 = var2 + var625;
                  int var538 = var3 - var621;
                  this.enqueue(var408, var538);
                  if (var621 != 0) {
                     int var410 = var2 + var625;
                     int var541 = var3 + var621;
                     this.enqueue(var410, var541);
                  }
               }

               for (int var626 = -var621 + 1; var626 < var621; var626++) {
                  int var414 = var2 - var621;
                  int var544 = var3 + var626;
                  this.enqueue(var414, var544);
                  int var416 = var2 + var621;
                  int var547 = var3 + var626;
                  this.enqueue(var416, var547);
               }
            }
         }

         long var622 = System.nanoTime() + 1000000L;
         int var628 = 0;

         while (System.nanoTime() < var622) {
            if (++var628 > 128) {
               break;
            }

            if (this.current == null) {
               ChunkPos var631;
               if (!this.urgent.isEmpty() && (this.urgentStreak < 4 || this.queue.isEmpty())) {
                  Iterator var182 = this.urgent.iterator();
                  var631 = (ChunkPos)var182.next();
                  var182.remove();
                  this.queue.remove(var631);
                  int var421 = this.urgentStreak + 1;
                  this.urgentStreak = var421;
               } else {
                  var631 = this.queue.pollFirst();
                  this.urgentStreak = 0;
               }

               if (var631 == null) {
                  break;
               }

               if (!this.inView(var631)) {
                  continue;
               }

               WorldChunk var424 = this.loaded(var631);
               this.current = var424;
               if (var424 == null) {
                  continue;
               }

               if (!this.palette) {
                  int var426 = var631.x;
                  int var555 = var631.z;
                  if (!this.lightingReady(var426, var555)) {
                     boolean var430;
                     if (this.found.remove(var631) != null) {
                        var430 = true;
                     } else {
                        var430 = false;
                     }

                     var619 |= var430;
                     this.settle.put(var631, this.tick + 2);
                     this.current = null;
                     continue;
                  }
               }

               this.cell = 0;
               this.section = 0;
               this.pending.clear();
               this.currentChanged = false;
               this.hasBest = false;
               this.bestHash = Integer.MAX_VALUE;
               this.geodeCount = 0;
               this.referencePhase = 0;
               this.geodeSumZ = 0L;
               this.geodeSumY = 0L;
               this.geodeSumX = 0L;
               if (this.reference && this.referenceOwners.get(var631) == this.current) {
                  long[] var221 = this.referenceCenters.get(var631);
                  if (var221 != null) {
                     int var446 = (int)var221[0];
                     this.geodeX = var446;
                     int var450 = (int)var221[1];
                     this.geodeY = var450;
                     int var454 = (int)var221[2];
                     this.geodeZ = var454;
                     this.referencePhase = 1;
                  }
               }
            }

            ChunkSection[] var229 = this.current.getSectionArray();
            if (this.reference && this.referencePhase < 2) {
               var619 |= this.scanReference(var229);
            } else if (this.section >= var229.length) {
               label306: {
                  if (!this.reference) {
                     if (this.currentChanged) {
                        break label306;
                     }

                     ChunkPos var463 = this.current.getPos();
                     if (this.hasQueuedChange(var463)) {
                        break label306;
                     }
                  }

                  long[] var264;
                  if (this.reference) {
                     var264 = this.validReferenceHits();
                  } else {
                     var264 = this.pending.toLongArray();
                  }

                  ChunkPos var250 = this.current.getPos();
                  long[] var351;
                  if (var264.length == 0) {
                     var351 = this.found.remove(var250);
                  } else {
                     var351 = this.found.put(var250, var264);
                  }

                  long[] var470;
                  if (var351 == null) {
                     var470 = new long[0];
                  } else {
                     var470 = var351;
                  }

                  boolean var523;
                  if (!Arrays.equals(var470, var264)) {
                     var523 = true;
                  } else {
                     var523 = false;
                  }

                  var619 |= var523;
                  this.current = null;
                  continue;
               }

               this.current = null;
            } else {
               int var268 = this.current.getBottomSectionCoord() + this.section;
               ChunkPos var271 = this.current.getPos();
               if (this.palette) {
                  ChunkSection var475 = var229[this.section];
                  int var602 = var268 * 16;
                  int var617 = var229.length;
                  this.scanPalette(var475, var271, var602, var617);
               } else {
                  if (this.cell == 0) {
                     int var477 = var271.x;
                     int var604 = var271.z;
                     if (!this.nearGeodeSection(var477, var268, var604)) {
                        int var510 = this.section + 1;
                        this.section = var510;
                        continue;
                     }
                  }

                  int var479 = var271.x;
                  int var606 = var271.z;
                  ChunkNibbleArray var280 = this.light(var479, var268, var606);
                  if (var280 == null) {
                     int var481 = this.section + 1;
                     this.section = var481;
                     this.cell = 0;
                  } else {
                     ChunkSection var285 = var229[this.section];
                     int var487 = this.cell + 64;
                     int var287 = Math.min(4096, var487);

                     while (this.cell < var287) {
                        int var292 = this.cell & 15;
                        int var296 = this.cell >> 4 & 15;
                        int var299 = this.cell >> 8;
                        if (var280.get(var292, var299, var296) == 0) {
                           BlockState var318;
                           if (var285 == null) {
                              var318 = Blocks.AIR.getDefaultState();
                           } else {
                              var318 = var285.getBlockState(var292, var299, var296);
                           }

                           if (var318.isAir() || var318.isOf(Blocks.AMETHYST_CLUSTER)) {
                              this.at.set(var271.getStartX() + var292, var268 * 16 + var299, var271.getStartZ() + var296);
                              if (this.matches()) {
                                 this.pending.add(this.at.asLong());
                              }
                           }
                        }

                        int var495 = this.cell + 1;
                        this.cell = var495;
                     }

                     if (this.cell == 4096) {
                        this.cell = 0;
                        int var508 = this.section + 1;
                        this.section = var508;
                     }
                  }
               }
            }
         }

         return var619;
      }
   }

   public Map<ChunkPos, long[]> results() {
      return this.found;
   }

   private WorldChunk loaded(ChunkPos var1) {
      return this.world.getChunkManager().getWorldChunk(var1.x, var1.z, false);
   }

   private ChunkNibbleArray light(int var1, int var2, int var3) {
      long var10 = ChunkSectionPos.asLong(var1, var2, var3);
      if (!this.lights.containsKey(var10)) {
         this.lights
            .put(var10, this.world.getChunkManager().getLightingProvider().get(LightType.BLOCK).getLightSection(ChunkSectionPos.from(var1, var2, var3)));
      }

      return this.lights.get(var10);
   }

   private void prioritize(ChunkPos var1, boolean var2) {
      this.urgent.add(var1);
      if (var2 && this.current != null && this.current.getPos().equals(var1)) {
         this.currentChanged = true;
      }
   }

   private static boolean isBud(BlockState var0) {
      return var0.isOf(Blocks.SMALL_AMETHYST_BUD) || var0.isOf(Blocks.MEDIUM_AMETHYST_BUD) || var0.isOf(Blocks.LARGE_AMETHYST_BUD);
   }

   private static boolean isGeode(BlockState var0) {
      return var0.isOf(Blocks.AMETHYST_BLOCK) || var0.isOf(Blocks.BUDDING_AMETHYST);
   }

   private boolean knownLight(BlockPos var1) {
      int var9 = var1.getX() >> 4;
      int var12 = var1.getZ() >> 4;
      if (!this.world.isOutOfHeightLimit(var1) && this.world.isChunkLoaded(var9, var12) && this.lightingReady(var9, var12)) {
         int var32 = var1.getY() >> 4;
         if (this.light(var9, var32, var12) != null) {
            return true;
         }
      }

      return false;
   }

   private static int scatter(int var0, int var1, int var2) {
      long var8 = var0 * -7046029254386353131L ^ var1 * -4417276706812531889L ^ var2 * 1609587929392839161L;
      long var60 = (var8 ^ var8 >>> 29) * -4658895280553007687L;
      return Math.floorMod(var60 ^ var60 >>> 32, 100);
   }

   private boolean inView(ChunkPos var1) {
      return Math.abs((long)var1.x - this.centerX) <= this.radius && Math.abs((long)var1.z - this.centerZ) <= this.radius;
   }

   private boolean nearGeodeSection(int var1, int var2, int var3) {
      if (this.geodeSection(var1, var2, var3)) {
         return true;
      } else {
         int var16 = FACES.length;

         for (int var11 = 0; var11 < var16; var11++) {
            Direction var20 = FACES[var11];
            int var31 = var20.getOffsetX();
            int var29 = var1 + var31;
            int var35 = var20.getOffsetY();
            int var33 = var2 + var35;
            int var38 = var20.getOffsetZ();
            int var37 = var3 + var38;
            if (this.geodeSection(var29, var33, var37)) {
               return true;
            }
         }

         return false;
      }
   }

   public void requestRescan() {
      this.resetCenters = true;
      this.rescan = true;
   }

   private boolean scanReference(ChunkSection[] var1) {
      ChunkPos var19 = this.current.getPos();
      if (this.referencePhase == 0) {
         while (this.section < var1.length) {
            int var78 = (this.current.getBottomSectionCoord() + this.section) * 16;
            int var190 = this.section;
            ChunkSection var80 = var1[var190];
            if (var78 <= 30 && var78 + 15 >= -58 && var80 != null && (this.cell != 0 || var80.hasAny(GeodeFinder::isGeode))) {
               break;
            }

            int var260 = this.section + 1;
            this.section = var260;
            this.cell = 0;
         }

         if (this.section >= var1.length) {
            if (this.geodeCount != 0) {
               int var203 = (int)(this.geodeSumX / this.geodeCount);
               this.geodeX = var203;
               int var209 = (int)(this.geodeSumY / this.geodeCount);
               this.geodeY = var209;
               int var215 = (int)(this.geodeSumZ / this.geodeCount);
               this.geodeZ = var215;
               LinkedHashSet<ChunkPos> var99 = this.incoming;
               synchronized (var99) {
                  if (!this.currentChanged && !this.geometryDirty.contains(var19)) {
                     long[] var278 = new long[3];
                     long var338 = this.geodeX;
                     var278[0] = var338;
                     long var342 = this.geodeY;
                     var278[1] = var342;
                     long var346 = this.geodeZ;
                     var278[2] = var346;
                     this.referenceCenters.put(var19, var278);
                     this.referenceOwners.put(var19, this.current);
                  }
               }

               this.referencePhase = 1;
               this.cell = 0;
               return false;
            }

            this.referencePhase = 2;
         } else {
            int var122 = (this.current.getBottomSectionCoord() + this.section) * 16;
            int var225 = this.section;
            ChunkSection var124 = var1[var225];
            int var228 = this.cell + 64;
            int var126 = Math.min(4096, var228);

            while (this.cell < var126) {
               int var131 = this.cell & 15;
               int var135 = this.cell >> 4 & 15;
               int var137 = var122 + (this.cell >> 8);
               if (var137 >= -58 && var137 <= 30 && isGeode(var124.getBlockState(var131, var137 & 15, var135))) {
                  int var242 = this.geodeCount + 1;
                  this.geodeCount = var242;
                  long var245 = this.geodeSumX + (var19.getStartX() + var131);
                  this.geodeSumX = var245;
                  long var249 = this.geodeSumY + var137;
                  this.geodeSumY = var249;
                  long var253 = this.geodeSumZ + (var19.getStartZ() + var135);
                  this.geodeSumZ = var253;
               }

               int var240 = this.cell + 1;
               this.cell = var240;
            }

            if (this.cell == 4096) {
               this.cell = 0;
               int var258 = this.section + 1;
               this.section = var258;
               return false;
            }
         }

         return false;
      } else {
         int var24 = this.pending.size();
         int var156 = this.cell + 64;
         int var26 = Math.min(4913, var156);

         while (this.cell < var26) {
            this.at.set(this.geodeX - 8 + this.cell / 289, this.geodeY - 8 + this.cell / 17 % 17, this.geodeZ - 8 + this.cell % 17);
            if (this.matchesReference()) {
               this.pending.add(this.at.asLong());
            }

            int var167 = this.cell + 1;
            this.cell = var167;
         }

         if (this.cell == 4913) {
            this.referencePhase = 2;
            int var171 = var1.length;
            this.section = var171;
         }

         if (this.pending.size() == var24) {
            return false;
         } else {
            long[] var49 = this.found.get(var19);
            LongOpenHashSet var50 = new LongOpenHashSet();
            if (var49 != null) {
               for (long var176 : var49) {
                  var50.add(var176);
               }
            }

            boolean var356 = false;

            for (int var358 = var24; var358 < this.pending.size(); var358++) {
               var356 |= var50.add(this.pending.getLong(var358));
            }

            if (var356) {
               this.found.put(var19, var50.toLongArray());
            }

            return var356;
         }
      }
   }

   private long[] validReferenceHits() {
      LongArrayList var1 = new LongArrayList();

      for (int var7 = 0; var7 < this.pending.size(); var7++) {
         long var8 = this.pending.getLong(var7);
         this.at.set(BlockPos.unpackLongX(var8), BlockPos.unpackLongY(var8), BlockPos.unpackLongZ(var8));
         if (this.matchesReference()) {
            var1.add(var8);
         }
      }

      return var1.toLongArray();
   }

   public void requestChunk(ClientWorld var1, int var2, int var3) {
      this.requestChunk(var1, var2, var3, true);
   }

   private void requestChunk(ClientWorld var1, int var2, int var3, boolean var4) {
      LinkedHashSet<ChunkPos> var13 = this.incoming;
      synchronized (var13) {
         if (var1 != null && var1 == this.world) {
            if (this.incoming.size() >= 4225) {
               this.requestRescan();
            } else {
               if (this.reference && var4) {
                  this.geometryDirty.add(new ChunkPos(var2, var3));
               }

               this.incoming.add(new ChunkPos(var2, var3));
               int var70 = var2 - 1;
               this.incoming.add(new ChunkPos(var70, var3));
               int var72 = var2 + 1;
               this.incoming.add(new ChunkPos(var72, var3));
               int var83 = var3 - 1;
               this.incoming.add(new ChunkPos(var2, var83));
               int var85 = var3 + 1;
               this.incoming.add(new ChunkPos(var2, var85));
               if (this.reference) {
                  for (int var10 = -1; var10 <= 1; var10 += 2) {
                     for (int var11 = -1; var11 <= 1; var11 += 2) {
                        int var76 = var2 + var10;
                        int var88 = var3 + var11;
                        this.incoming.add(new ChunkPos(var76, var88));
                     }
                  }
               }
            }
         }
      }
   }

   private void scanPalette(ChunkSection var1, ChunkPos var2, int var3, int var4) {
      if (var1 == null) {
         int var90 = this.section + 1;
         this.section = var90;
         this.cell = 0;
      } else {
         if (this.cell == 0 && !var1.hasAny(GeodeFinder::isBud)) {
            int var94 = this.section + 1;
            this.section = var94;
            return;
         }

         int var97 = this.cell + 64;
         int var26 = Math.min(4096, var97);

         while (this.cell < var26) {
            int var31 = this.cell & 15;
            int var35 = this.cell >> 4 & 15;
            int var38 = this.cell >> 8;
            if (var1.getBlockState(var31, var38, var35).isAir()) {
               this.at.set(var2.getStartX() + var31, var3 + var38, var2.getStartZ() + var35);
               boolean var13 = false;
               int var48 = FACES.length;

               for (int var16 = 0; var16 < var48; var16++) {
                  Direction var52 = FACES[var16];
                  this.neighbor.set(this.at.getX() + var52.getOffsetX(), this.at.getY() + var52.getOffsetY(), this.at.getZ() + var52.getOffsetZ());
                  if (this.neighbor.getX() >> 4 == var2.x
                     && this.neighbor.getZ() >> 4 == var2.z
                     && !this.world.isOutOfHeightLimit(this.neighbor)
                     && isGeode(this.world.getBlockState(this.neighbor))) {
                     var13 = true;
                     break;
                  }
               }

               if (var13) {
                  int var76 = scatter(this.at.getX(), this.at.getY(), this.at.getZ());
                  int var127 = this.bestHash;
                  if (var76 < var127) {
                     this.bestHash = var76;
                     long var131 = this.at.asLong();
                     this.bestPosition = var131;
                     this.hasBest = true;
                  }
               }
            }

            int var135 = this.cell + 1;
            this.cell = var135;
         }

         if (this.cell == 4096) {
            LongArrayList var85 = this.pending;
            long var145;
            if (this.hasBest) {
               var145 = this.bestPosition;
            } else {
               var145 = BlockPos.asLong(var2.getStartX() + 8, var3 + 8, var2.getStartZ() + 8);
            }

            var85.add(var145);
            this.section = var4;
            this.cell = 0;
            return;
         }
      }
   }

   public void beginValidation() {
      this.lights.clear();
      this.readyColumns.clear();
   }

   private boolean hasQueuedChange(ChunkPos var1) {
      LinkedHashSet<ChunkPos> var5 = this.incoming;
      synchronized (var5) {
         return this.incoming.contains(var1);
      }
   }

   private boolean lightingReady(int var1, int var2) {
      long var10000 = ChunkSectionPos.withZeroY(var1, var2);
      Map<Long, Boolean> var11 = this.readyColumns;
      Long var17 = var10000;
      return var11.computeIfAbsent(var17, var1x -> this.world.getChunkManager().getLightingProvider().isLightingEnabled(var1x));
   }

   public void requestLightChunk(ClientWorld var1, int var2, int var3) {
      this.requestChunk(var1, var2, var3, false);
   }

   public boolean matchesCurrent(ClientWorld var1, int var2, int var3, int var4) {
      if (var1 != null && var1 == this.world) {
         this.at.set(var2, var3, var4);
         return this.reference ? this.matchesReference() : this.matches();
      } else {
         return false;
      }
   }

   private boolean matchesReference() {
      if (this.knownLight(this.at)) {
         BlockState var23 = this.world.getBlockState(this.at);
         if (!var23.isOf(Blocks.AIR) && !var23.isOf(Blocks.AMETHYST_CLUSTER)) {
            return false;
         }

         ChunkLightingView var32 = this.world.getChunkManager().getLightingProvider().get(LightType.BLOCK);
         if (var32.getLightLevel(this.at) != 0) {
            return false;
         }

         boolean var8 = false;
         boolean var9 = false;
         int var10 = 0;
         int var11 = 0;
         int var12 = 0;
         int var13 = 0;
         int var43 = REFERENCE_FACES.length;

         for (int var16 = 0; var16 < var43; var16++) {
            Direction var47 = REFERENCE_FACES[var16];
            this.neighbor.set(this.at.getX() + var47.getOffsetX(), this.at.getY() + var47.getOffsetY(), this.at.getZ() + var47.getOffsetZ());
            if (!this.knownLight(this.neighbor)) {
               return false;
            }

            int var54 = var32.getLightLevel(this.neighbor);
            if (var54 > 4) {
               return false;
            }

            BlockState var58 = this.world.getBlockState(this.neighbor);
            var9 |= isGeode(var58);
            if (var58.isAir()) {
               if (var54 != 4) {
                  return false;
               }

               var10++;
            }

            if (!var8 && var54 == 4 && var58.isOf(Blocks.AIR)) {
               var8 = true;
               var11 = this.neighbor.getX();
               var12 = this.neighbor.getY();
               var13 = this.neighbor.getZ();
            }
         }

         if (!var8) {
            return false;
         }

         if (var23.isOf(Blocks.AIR)) {
            if (!var9) {
               return false;
            }

            if (var10 < 3) {
               return false;
            }
         }

         int var90 = REFERENCE_FACES.length;
         int var167 = 0;

         while (true) {
            if (var167 >= var90) {
               return true;
            }

            Direction var95 = REFERENCE_FACES[var167];
            this.neighbor.set(var11 + var95.getOffsetX(), var12 + var95.getOffsetY(), var13 + var95.getOffsetZ());
            if (!this.knownLight(this.neighbor)) {
               break;
            }

            if (var32.getLightLevel(this.neighbor) > 4) {
               return false;
            }

            var167++;
         }
      }

      return false;
   }

   private boolean geodeSection(int var1, int var2, int var3) {
      WorldChunk var13 = this.world.getChunkManager().getWorldChunk(var1, var3, false);
      if (var13 != null) {
         int var34 = var13.getBottomSectionCoord();
         int var17 = var2 - var34;
         ChunkSection[] var19 = var13.getSectionArray();
         if (var17 >= 0 && var17 < var19.length && var19[var17] != null) {
            if (var19[var17].isEmpty()) {
               return false;
            }

            return this.geodes.computeIfAbsent(var19[var17], var0 -> var0.hasAny(GeodeFinder::isGeode));
         }
      }

      return false;
   }

   static {
      Direction[] var4 = new Direction[]{Direction.EAST, Direction.WEST, Direction.UP, Direction.DOWN, Direction.SOUTH, Direction.NORTH};
      REFERENCE_FACES = var4;
   }
}
