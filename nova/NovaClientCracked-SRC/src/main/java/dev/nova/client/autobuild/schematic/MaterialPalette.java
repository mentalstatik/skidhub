package dev.nova.client.autobuild.schematic;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.enums.BedPart;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;

public class MaterialPalette {
   private static boolean M;
   private static int P;
   public final String B;
   public final Path G;
   public BlockState[][][] A;
   private final BlockState[][][] K;
   private final Map<Long, Integer> I;
   public final int D;
   public final int Q;
   public final int F;
   public int H = 0;
   private static final int E = 4;
   private int J = Integer.MIN_VALUE;
   private BlockState[][][] L;
   private List<MaterialPalette.State> C = Collections.emptyList();
   private Map<Item, Long> O = Collections.emptyMap();
   private int N;

   public static boolean H() {
      return M;
   }

   public static void A(boolean var0) {
      if (M != var0) {
         M = var0;
         P++;
      }
   }

   public boolean J() {
      return this.Q != 1 ? false : this.D == 128 && (this.F == 128 || this.F == 129) || this.F == 128 && this.D == 129;
   }

   public boolean E() {
      return M;
   }

   public boolean C(BlockState var1) {
      if (M && var1 != null && !var1.isAir()) {
         String var2 = Registries.BLOCK.getId(var1.getBlock()).toString();
         return "minecraft:cobblestone".equals(var2) || "minecraft:black_carpet".equals(var2) || "minecraft:black_wool".equals(var2);
      } else {
         return false;
      }
   }

   public synchronized void L() {
      this.J = Integer.MIN_VALUE;
      this.M();
   }

   public synchronized List<MaterialPalette.State> D() {
      this.M();
      return this.C;
   }

   public List<MaterialPalette.State> F() {
      return this.D();
   }

   public BlockState F(int var1, int var2, int var3) {
      if (var1 >= 0 && var2 >= 0 && var3 >= 0 && var1 < this.D && var2 < this.Q && var3 < this.F) {
         this.M();
         return this.L[var2][var3][var1];
      } else {
         return Blocks.AIR.getDefaultState();
      }
   }

   public BlockState D(int var1, int var2, int var3) {
      return this.F(var1, var2, var3);
   }

   public boolean C(int var1, int var2, int var3) {
      if (var1 >= 0 && var2 >= 0 && var3 >= 0 && var1 < this.D && var2 < this.Q && var3 < this.F) {
         this.M();
         return this.L[var2][var3][var1] != null;
      } else {
         return false;
      }
   }

   public boolean B(int var1, int var2, int var3) {
      return var1 >= 0 && var2 >= 0 && var3 >= 0 && var1 < this.D && var2 < this.Q && var3 < this.F && this.C(this.A(var1, var2, var3));
   }

   public int G() {
      this.M();
      int var1 = Integer.MAX_VALUE;
      Iterator var2 = this.C.iterator();

      while (true) {
         boolean var3 = var2.hasNext();
         if (!var3) {
            if (var1 == Integer.MAX_VALUE) {
               var1 = 0;
            }

            return var1;
         }

         Object var4 = var2.next();
         int var6 = ((MaterialPalette.State)var4).D;
         int var5 = Math.min(var1, var6);
         var1 = var5;
      }
   }

   private synchronized void M() {
      if (this.J != P) {
         BlockState[][][] var2 = new BlockState[this.Q][this.F][this.D];
         ArrayList var3 = new ArrayList();
         int var4 = 0;
         int var5 = 0;

         while (true) {
            int var32 = this.Q;
            if (var5 >= var32) {
               this.L = var2;
               BlockState[][][] var43 = this.K;
               if (M) {
                  var43 = new BlockState[this.Q][this.F][this.D];
                  BlockState var6 = Blocks.AIR.getDefaultState();
                  int var7 = 0;

                  while (true) {
                     int var33 = this.Q;
                     if (var7 >= var33) {
                        break;
                     }

                     int var8 = 0;

                     while (true) {
                        int var34 = this.F;
                        if (var8 >= var34) {
                           var7++;
                           break;
                        }

                        int var9 = 0;

                        while (true) {
                           int var35 = this.D;
                           if (var9 >= var35) {
                              var8++;
                              break;
                           }

                           BlockState[][] var11 = var2[var7];
                           BlockState[] var12 = var11[var8];
                           BlockState var13 = var12[var9];
                           BlockState var10 = var13;
                           BlockState[][] var14 = var43[var7];
                           BlockState[] var15 = var14[var8];
                           BlockState var40 = var10;
                           BlockState var41;
                           if (var40 == null) {
                              var41 = var6;
                           } else {
                              var41 = var10;
                           }

                           var15[var9] = var41;
                           var9++;
                        }
                     }
                  }
               }

               this.A = var43;
               this.C = Collections.unmodifiableList(var3);
               this.O = Collections.unmodifiableMap(this.A(var3, var2));
               this.N = var4;
               this.J = P;
               if (M) {
                  System.out.println("[AutoBuild] MAPART_WORKING_DATA schematic=" + this.B + " removed=" + var4 + " working=" + var3.size());
               }

               return;
            }

            BlockState[][][] var16 = this.K;
            BlockState[][] var17 = var16[var5];
            if (var17 != null) {
               int var44 = 0;

               while (true) {
                  int var36 = this.F;
                  if (var44 >= var36) {
                     break;
                  }

                  BlockState[][][] var18 = this.K;
                  BlockState[][] var19 = var18[var5];
                  BlockState[] var20 = var19[var44];
                  if (var20 != null) {
                     int var45 = 0;

                     while (true) {
                        int var37 = this.D;
                        if (var45 >= var37) {
                           break;
                        }

                        BlockState[][][] var21 = this.K;
                        BlockState[][] var22 = var21[var5];
                        BlockState[] var23 = var22[var44];
                        BlockState var24 = var23[var45];
                        BlockState var46 = var24;
                        BlockState var25 = var46;
                        if (var25 != null) {
                           BlockState var38 = var46;
                           boolean var26 = this.C(var38);
                           if (var26) {
                              var4++;
                           } else {
                              BlockState[][] var27 = var2[var5];
                              BlockState[] var28 = var27[var44];
                              BlockState var42 = var46;
                              var28[var45] = var42;
                              BlockState var29 = var46;
                              boolean var30 = var29.isAir();
                              if (!var30) {
                                 BlockState var1 = var46;
                                 MaterialPalette.State var39 = new MaterialPalette.State(var45, var5, var44, var1);
                                 boolean var31 = var3.add(var39);
                              }
                           }
                        }

                        var45++;
                     }
                  }

                  var44++;
               }
            }

            var5++;
         }
      }
   }

   public int I() {
      this.M();
      return this.N;
   }

   public MaterialPalette(String var1, Path var2, BlockState[][][] var3, int var4, int var5, int var6) {
      this(var1, var2, var3, var4, var5, var6, Collections.emptyMap());
   }

   public MaterialPalette(String var1, Path var2, BlockState[][][] var3, int var4, int var5, int var6, Map<Long, Integer> var7) {
      this.B = var1;
      this.G = var2;
      this.K = var3;
      this.A = var3;
      this.D = var4;
      this.Q = var5;
      this.F = var6;
      LinkedHashMap var8 = new LinkedHashMap(var7);
      this.I = Collections.unmodifiableMap(var8);
   }

   public MaterialPalette A() {
      int var1 = 0;
      MaterialPalette var43 = this;

      label64:
      while (true) {
         int var10 = var43.Q;
         if (var10 <= 1) {
            break;
         }

         boolean var11 = var43.A(0);
         if (!var11) {
            break;
         }

         int var44 = var1 + 1;
         if (var1 >= 4) {
            break;
         }

         int var12 = var43.Q;
         int var13 = var12 - 1;
         int var22 = var43.F;
         int var31 = var43.D;
         BlockState[][][] var2 = new BlockState[var13][var22][var31];
         int var3 = 1;

         while (true) {
            int var23 = var43.Q;
            if (var3 >= var23) {
               LinkedHashMap var45 = new LinkedHashMap();
               int var4 = 1;

               while (true) {
                  int var25 = var43.Q;
                  if (var4 >= var25) {
                     String var34 = var43.B;
                     Path var38 = var43.G;
                     int var39 = var43.D;
                     int var40 = var43.Q;
                     int var41 = var40 - 1;
                     int var42 = var43.F;
                     MaterialPalette var46 = new MaterialPalette(var34, var38, var2, var39, var41, var42, var45);
                     int var26 = var43.H;
                     int var27 = var26 + 1;
                     var46.H = var27;
                     var43 = var46;
                     var1 = var44;
                     continue label64;
                  }

                  int var5 = 0;

                  while (true) {
                     int var28 = var43.F;
                     if (var5 >= var28) {
                        var4++;
                        break;
                     }

                     int var6 = 0;

                     while (true) {
                        int var29 = var43.D;
                        if (var6 >= var29) {
                           var5++;
                           break;
                        }

                        int var7 = var43.E(var6, var4, var5);
                        if (var7 >= 0) {
                           int var14 = var4 - 1;
                           int var35 = var43.F;
                           long var15 = (long)var14 * var35;
                           long var17 = var15 + var5;
                           int var36 = var43.D;
                           long var19 = var17 * var36;
                           long var8 = var19 + var6;
                           Long var30 = var8;
                           Integer var37 = var7;
                           Object var21 = var45.put(var30, var37);
                        }

                        var6++;
                     }
                  }
               }
            }

            int var24 = var3 - 1;
            BlockState[][][] var32 = var43.A;
            BlockState[][] var33 = var32[var3];
            var2[var24] = var33;
            var3++;
         }
      }

      return var43;
   }

   private boolean A(int var1) {
      if (var1 >= 0 && var1 < this.Q && this.A[var1] != null) {
         BlockState var2 = this.A[var1][0][0];
         if (var2 != null && !var2.isAir()) {
            int var3 = 0;

            while (true) {
               int var18 = this.F;
               if (var3 >= var18) {
                  return true;
               }

               BlockState[][][] var6 = this.A;
               BlockState[][] var7 = var6[var1];
               BlockState[] var8 = var7[var3];
               if (var8 == null) {
                  return false;
               }

               int var4 = 0;

               while (true) {
                  int var19 = this.D;
                  if (var4 >= var19) {
                     var3++;
                     break;
                  }

                  BlockState[][][] var9 = this.A;
                  BlockState[][] var10 = var9[var1];
                  BlockState[] var11 = var10[var3];
                  BlockState var12 = var11[var4];
                  BlockState var5 = var12;
                  BlockState var13 = var5;
                  if (var13 == null) {
                     return false;
                  }

                  BlockState var14 = var5;
                  boolean var15 = var14.isAir();
                  if (var15) {
                     return false;
                  }

                  BlockState var16 = var5;
                  Block var17 = var16.getBlock();
                  Block var20 = var2.getBlock();
                  if (var17 != var20) {
                     return false;
                  }

                  var4++;
               }
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public BlockState G(int var1, int var2, int var3) {
      return var1 >= 0 && var2 >= 0 && var3 >= 0 && var1 < this.D && var2 < this.Q && var3 < this.F ? this.A[var2][var3][var1] : Blocks.AIR.getDefaultState();
   }

   public long H(int var1, int var2, int var3) {
      return ((long)var2 * this.F + var3) * this.D + var1;
   }

   public int E(int var1, int var2, int var3) {
      return !this.B(this.A(var1, var2, var3)) ? -1 : this.I.getOrDefault(this.H(var1, var2, var3), 0) & 511;
   }

   public boolean B(BlockState var1) {
      if (var1 != null && !var1.isAir()) {
         Item var2 = var1.getBlock().asItem();
         return var2 != null && var2 != Items.AIR && "minecraft:crafter".equals(this.A(var2));
      } else {
         return false;
      }
   }

   private BlockState A(int var1, int var2, int var3) {
      return var1 >= 0 && var2 >= 0 && var3 >= 0 && var1 < this.D && var2 < this.Q && var3 < this.F ? this.K[var2][var3][var1] : Blocks.AIR.getDefaultState();
   }

   public int C() {
      return this.D().size();
   }

   public Map<Item, Long> K() {
      this.M();
      return this.O;
   }

   private Map<Item, Long> A(List<MaterialPalette.State> var1, BlockState[][][] var2) {
      LinkedHashMap var3 = new LinkedHashMap();
      long var4 = 0L;
      long var6 = 0L;
      long var8 = 0L;
      Iterator var10 = var1.iterator();

      while (true) {
         boolean var18 = var10.hasNext();
         if (!var18) {
            if (var4 > 0L) {
               Object var38 = var3.put(Items.WATER_BUCKET, var4);
            }

            if (var6 > 0L) {
               Object var39 = var3.put(Items.LAVA_BUCKET, var6);
            }

            if (var8 > 0L) {
               Item var57 = this.A("kelp");
               if (var57 != Items.AIR) {
                  Object var40 = var3.put(var57, var8);
               }
            }

            return var3;
         }

         Object var19 = var10.next();
         int var11 = ((MaterialPalette.State)var19).D;
         int var12 = ((MaterialPalette.State)var19).C;
         int var13 = ((MaterialPalette.State)var19).A;
         BlockState var14 = ((MaterialPalette.State)var19).B;
         Block var41 = Blocks.WATER;
         boolean var15 = var14.isOf(var41);
         Block var42 = Blocks.BUBBLE_COLUMN;
         boolean var16 = var14.isOf(var42);
         if (var16) {
            long var20 = var8 + 1L;
            var8 = var20;
         }

         label73:
         if (var15 || var16) {
            int var22 = var11 + 1;
            int var43 = this.Q;
            if (var22 < var43) {
               int var56 = var11 + 1;
               BlockState var44 = this.A(var2, var13, var56, var12);
               boolean var23 = this.A(var44);
               if (var23) {
                  break label73;
               }
            }

            long var24 = var4 + 1L;
            var4 = var24;
         }

         Block var45 = Blocks.LAVA;
         boolean var26 = var14.isOf(var45);
         if (var26) {
            FluidState var27 = var14.getFluidState();
            boolean var28 = var27.isStill();
            if (var28) {
               long var29 = var6 + 1L;
               var6 = var29;
            }
         }

         if (!var15 && !var16) {
            Block var46 = Blocks.LAVA;
            boolean var31 = var14.isOf(var46);
            if (!var31) {
               EnumProperty var47 = Properties.DOUBLE_BLOCK_HALF;
               boolean var32 = var14.contains(var47);
               if (var32) {
                  EnumProperty var48 = Properties.DOUBLE_BLOCK_HALF;
                  Comparable var33 = var14.get(var48);
                  DoubleBlockHalf var49 = DoubleBlockHalf.UPPER;
                  if (var33 == var49) {
                     continue;
                  }
               }

               EnumProperty var50 = Properties.BED_PART;
               boolean var34 = var14.contains(var50);
               if (var34) {
                  EnumProperty var51 = Properties.BED_PART;
                  Comparable var35 = var14.get(var51);
                  BedPart var52 = BedPart.HEAD;
                  if (var35 == var52) {
                     continue;
                  }
               }

               Block var36 = var14.getBlock();
               Item var17 = var36.asItem();
               if (var17 != null) {
                  Item var53 = Items.AIR;
                  if (var17 != var53) {
                     Long var54 = 1L;
                     BiFunction<Long, Long, Long> var55 = Long::sum;
                     Object var37 = var3.merge(var17, var54, var55);
                  }
               }
            }
         }
      }
   }

   private BlockState A(BlockState[][][] var1, int var2, int var3, int var4) {
      return var1 != null && var2 >= 0 && var3 >= 0 && var4 >= 0 && var2 < this.D && var3 < this.Q && var4 < this.F
         ? var1[var3][var4][var2]
         : Blocks.AIR.getDefaultState();
   }

   private boolean A(BlockState var1) {
      return var1 != null && (var1.isOf(Blocks.WATER) || var1.isOf(Blocks.BUBBLE_COLUMN));
   }

   private Item A(String var1) {
      Object var2;
      try {
         Item var4 = Items.AIR;
         var2 = Registries.ITEM.getEntry(Identifier.of("minecraft", var1)).map(var0 -> (Item)var0.value()).orElse(var4);
      } catch (Throwable var5) {
         return Items.AIR;
      }

      return (Item)var2;
   }

   public String A(Item var1) {
      return Registries.ITEM.getId(var1).getPath();
   }

   public String B() {
      return this.D + " x " + this.Q + " x " + this.F + " (" + this.C() + " blocks)";
   }

   public static final class State {
      public final int A;
      public final int D;
      public final int C;
      public final BlockState B;

      private State(int var1, int var2, int var3, BlockState var4) {
         this.A = var1;
         this.D = var2;
         this.C = var3;
         this.B = var4;
      }
   }
}
