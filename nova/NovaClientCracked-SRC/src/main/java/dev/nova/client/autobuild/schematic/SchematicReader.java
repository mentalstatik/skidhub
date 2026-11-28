package dev.nova.client.autobuild.schematic;

import java.io.DataInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.nbt.NbtByteArray;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtIntArray;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtLongArray;
import net.minecraft.nbt.NbtSizeTracker;
import net.minecraft.registry.Registries;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Property;
import net.minecraft.util.Identifier;

public final class SchematicReader {
   private static final long A = 8000000L;
   private static final String[] B = new String[]{
      "white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray", "light_gray", "cyan", "purple", "blue", "brown", "green", "red", "black"
   };

   private SchematicReader() {
   }

   public static MaterialPalette A(Path var0) throws IOException {
      Throwable var2 = null;
      int var3 = 0;

      NbtCompound var1;
      try {
         DataInputStream var4 = new DataInputStream(Files.newInputStream(var0));

         try {
            var1 = NbtIo.readCompressed(var4, NbtSizeTracker.ofUnlimitedBytes());
         } finally {
            if (var4 != null) {
               var4.close();
            }
         }
      } catch (Throwable var15) {
         if (var2 == null) {
            var2 = var15;
         } else if (var2 != var15) {
            var2.addSuppressed(var15);
         }

         throw dev.nova.client.util.ReconstructedExceptions.rethrow(var2);
      }

      if (var1 == null) {
         throw new IOException("Not an NBT schematic file: " + var0);
      }

      if (var1.get("Regions") instanceof NbtCompound) {
         return A(var1, var0);
      }

      int var16 = B(var1, "Width");
      var3 = B(var1, "Height");
      int var18 = B(var1, "Length");
      if (var16 > 0 && var3 > 0 && var18 > 0) {
         BlockState[][][] var5 = new BlockState[var3][var18][var16];
         NbtElement var6 = var1.get("Blocks");
         if (var6 instanceof NbtByteArray) {
            A(var1, var16, var3, var18, var5);
         } else {
            B(var1, var16, var3, var18, var5);
         }

         LinkedHashMap var7 = new LinkedHashMap();
         A(var1, var5, var16, var3, var18, var7);
         String var8 = var0.getFileName().toString();
         int var9 = var8.lastIndexOf(46);
         if (var9 > 0) {
            var8 = var8.substring(0, var9);
         }

         return new MaterialPalette(var8, var0, var5, var16, var3, var18, var7);
      } else {
         throw new IOException("Schematic has invalid dimensions: " + var16 + "x" + var3 + "x" + var18);
      }
   }

   private static MaterialPalette A(NbtCompound var0, Path var1) throws IOException {
      NbtElement var3 = var0.get("Regions");
      NbtCompound var2;
      if (var3 instanceof NbtCompound && !(var2 = (NbtCompound)var3).isEmpty()) {
         long var4 = Long.MAX_VALUE;
         long var6 = Long.MAX_VALUE;
         long var8 = Long.MAX_VALUE;
         long var10 = Long.MIN_VALUE;
         long var12 = Long.MIN_VALUE;
         long var14 = Long.MIN_VALUE;

         for (String var16 : var2.getKeys()) {
            NbtCompound var18 = (NbtCompound)var2.getCompound(var16).orElse(null);
            if (var18 != null) {
               int[] var19 = C(var18, "Position");
               int[] var20 = C(var18, "Size");
               if (var19 != null && var20 != null) {
                  for (int var21 = 0; var21 < 3; var21++) {
                     int var22 = var19[var21] + (var20[var21] < 0 ? var20[var21] + 1 : 0);
                     int var23 = var19[var21] + (var20[var21] < 0 ? 0 : var20[var21] - 1);
                     int var24 = Math.min(var22, var23);
                     int var25 = Math.max(var22, var23);
                     if (var21 == 0) {
                        var4 = Math.min(var4, var24);
                        var10 = Math.max(var10, var25);
                     } else if (var21 == 1) {
                        var6 = Math.min(var6, var24);
                        var12 = Math.max(var12, var25);
                     } else {
                        var8 = Math.min(var8, var24);
                        var14 = Math.max(var14, var25);
                     }
                  }
               }
            }
         }

         if (var4 <= var10 && var6 <= var12 && var8 <= var14) {
            long var54 = var10 - var4 + 1L;
            long var55 = var12 - var6 + 1L;
            long var56 = var14 - var8 + 1L;
            long var57 = var54 * var55 * var56;
            if (var57 > 0L && var57 <= 8000000L) {
               int var58 = (int)var54;
               int var59 = (int)var55;
               int var26 = (int)var56;
               BlockState var27 = Blocks.AIR.getDefaultState();
               BlockState[][][] var28 = new BlockState[var59][var26][var58];
               LinkedHashMap var29 = new LinkedHashMap();

               for (int var30 = 0; var30 < var59; var30++) {
                  for (int var31 = 0; var31 < var26; var31++) {
                     Arrays.fill(var28[var30][var31], var27);
                  }
               }

               for (String var60 : var2.getKeys()) {
                  NbtCompound var33 = (NbtCompound)var2.getCompound(var60).orElse(null);
                  if (var33 != null) {
                     int[] var34 = C(var33, "Position");
                     int[] var35 = C(var33, "Size");
                     if (var34 != null && var35 != null) {
                        int var36 = Math.abs(var35[0]);
                        int var37 = Math.abs(var35[1]);
                        int var38 = Math.abs(var35[2]);
                        List var32;
                        if (var36 != 0 && var37 != 0 && var38 != 0 && !(var32 = C(var33)).isEmpty()) {
                           long[] var39 = A(var33, "BlockStates");
                           int var40 = Math.max(2, E(var32.size()));
                           long var41 = (1L << var40) - 1L;
                           int var43 = var36 * var38;

                           for (int var44 = 0; var44 < var37; var44++) {
                              for (int var45 = 0; var45 < var38; var45++) {
                                 for (int var46 = 0; var46 < var36; var46++) {
                                    long var48 = (long)var44 * var43 + (long)var45 * var36 + var46;
                                    int var50 = var39.length == 0 ? 0 : (int)A(var39, var48, var40, var41);
                                    BlockState var47 = var50 >= 0 && var50 < var32.size() ? (BlockState)var32.get(var50) : var27;
                                    if (var47 != null && !var47.isAir()) {
                                       int var51 = (int)(A(var34[0], var35[0], var46) - var4);
                                       int var52 = (int)(A(var34[1], var35[1], var44) - var6);
                                       int var53 = (int)(A(var34[2], var35[2], var45) - var8);
                                       if (var51 >= 0 && var52 >= 0 && var53 >= 0 && var51 < var58 && var52 < var59 && var53 < var26) {
                                          var28[var52][var53][var51] = var47;
                                       }
                                    }
                                 }
                              }
                           }

                           A(var33, var34, var35, var4, var6, var8, var28, var58, var59, var26, var29);
                        }
                     }
                  }
               }

               String var61 = var1.getFileName().toString();
               int var63 = var61.lastIndexOf(46);
               if (var63 > 0) {
                  var61 = var61.substring(0, var63);
               }

               return new MaterialPalette(var61, var1, var28, var58, var59, var26, var29);
            } else {
               throw new IOException("Litematic volume " + var54 + "x" + var55 + "x" + var56 + " is too large to load.");
            }
         } else {
            throw new IOException("Litematic regions have no valid bounds: " + var1);
         }
      } else {
         throw new IOException("Litematic has no regions: " + var1);
      }
   }

   private static void A(NbtCompound var0, BlockState[][][] var1, int var2, int var3, int var4, Map<Long, Integer> var5) {
      String[] var9;
      int var8 = (var9 = new String[]{"BlockEntities", "TileEntities", "BlockEntityData"}).length;

      for (int var7 = 0; var7 < var8; var7++) {
         String var6 = var9[var7];
         NbtList var10 = (NbtList)var0.getList(var6).orElse(null);
         if (var10 != null) {
            for (int var11 = 0; var11 < var10.size(); var11++) {
               NbtCompound var12 = (NbtCompound)var10.getCompound(var11).orElse(null);
               int[] var13 = A(var12);
               if (var12 != null && var13 != null) {
                  A(var1, var2, var3, var4, var13[0], var13[1], var13[2], var12, var5);
               }
            }
         }
      }
   }

   private static void A(
      NbtCompound var0,
      int[] var1,
      int[] var2,
      long var3,
      long var5,
      long var7,
      BlockState[][][] var9,
      int var10,
      int var11,
      int var12,
      Map<Long, Integer> var13
   ) {
      NbtList var14 = (NbtList)var0.getList("TileEntities").orElse(null);
      if (var14 == null) {
         var14 = (NbtList)var0.getList("BlockEntities").orElse(null);
      }

      if (var14 != null) {
         int var15 = var1[0] + (var2[0] < 0 ? var2[0] + 1 : 0);
         int var16 = var1[1] + (var2[1] < 0 ? var2[1] + 1 : 0);
         int var17 = var1[2] + (var2[2] < 0 ? var2[2] + 1 : 0);

         for (int var18 = 0; var18 < var14.size(); var18++) {
            NbtCompound var19 = (NbtCompound)var14.getCompound(var18).orElse(null);
            int[] var20 = A(var19);
            if (var19 != null && var20 != null) {
               int[][] var21 = new int[][]{
                  {(int)(A(var1[0], var2[0], var20[0]) - var3), (int)(A(var1[1], var2[1], var20[1]) - var5), (int)(A(var1[2], var2[2], var20[2]) - var7)},
                  {(int)(var20[0] - var3), (int)(var20[1] - var5), (int)(var20[2] - var7)},
                  {(int)(var15 + var20[0] - var3), (int)(var16 + var20[1] - var5), (int)(var17 + var20[2] - var7)}
               };
               int[][] var25 = var21;
               int var24 = var21.length;

               for (int var23 = 0; var23 < var24; var23++) {
                  int[] var22 = var25[var23];
                  if (A(var9, var10, var11, var12, var22[0], var22[1], var22[2], var19, var13)) {
                     break;
                  }
               }
            }
         }
      }
   }

   private static int[] A(NbtCompound var0) {
      if (var0 == null) {
         return null;
      } else {
         int[] var1 = C(var0, "Pos");
         if (var1 != null) {
            return var1;
         } else {
            return var0.contains("x") && var0.contains("y") && var0.contains("z")
               ? new int[]{var0.getInt("x").orElse(0), var0.getInt("y").orElse(0), var0.getInt("z").orElse(0)}
               : null;
         }
      }
   }

   private static boolean A(BlockState[][][] var0, int var1, int var2, int var3, int var4, int var5, int var6, NbtCompound var7, Map<Long, Integer> var8) {
      if (var4 >= 0 && var5 >= 0 && var6 >= 0 && var4 < var1 && var5 < var2 && var6 < var3 && A(var0[var5][var6][var4])) {
         long var9 = ((long)var5 * var3 + var6) * var1 + var4;
         var8.put(var9, A(var7, 0) & 511);
         return true;
      } else {
         return false;
      }
   }

   private static int A(NbtCompound var0, int var1) {
      if (var0 != null && var1 <= 2) {
         String[] var5;
         int var4 = (var5 = new String[]{"disabled_slots", "DisabledSlots"}).length;

         for (int var3 = 0; var3 < var4; var3++) {
            String var2 = var5[var3];
            if (var0.contains(var2)) {
               NbtElement var6 = var0.get(var2);
               int var7 = 0;
               if (var6 instanceof NbtIntArray var8) {
                  int[] var12;
                  int var16 = (var12 = var8.getIntArray()).length;

                  for (int var15 = 0; var15 < var16; var15++) {
                     int var14 = var12[var15];
                     if (var14 >= 0 && var14 < 9) {
                        var7 |= 1 << var14;
                     }
                  }

                  return var7;
               }

               if (var6 instanceof NbtList var9) {
                  for (int var10 = 0; var10 < var9.size(); var10++) {
                     int var11 = var9.getInt(var10).orElse(-1);
                     if (var11 >= 0 && var11 < 9) {
                        var7 |= 1 << var11;
                     }
                  }

                  return var7;
               }

               return var0.getInt(var2).orElse(0) & 511;
            }
         }

         NbtCompound var13 = (NbtCompound)var0.getCompound("Data").orElse(null);
         return var13 == null ? 0 : A(var13, var1 + 1);
      } else {
         return 0;
      }
   }

   private static boolean A(BlockState var0) {
      if (var0 != null && !var0.isAir()) {
         try {
            return "minecraft:crafter".equals(Registries.BLOCK.getId(var0.getBlock()).getPath());
         } catch (Throwable var1) {
            return false;
         }
      } else {
         return false;
      }
   }

   public static int A(int var0, int var1, int var2) {
      int var3 = var0 + (var1 < 0 ? var1 + 1 : 0);
      return var3 + var2;
   }

   private static long A(long[] var0, long var1, int var3, long var4) {
      long var6 = var1 * var3;
      int var8 = (int)(var6 >> 6);
      int var9 = (int)((var1 + 1L) * var3 - 1L >> 6);
      int var10 = (int)(var6 & 63L);
      if (var8 < 0 || var8 >= var0.length) {
         return 0L;
      } else if (var8 == var9) {
         return var0[var8] >>> var10 & var4;
      } else if (var9 >= 0 && var9 < var0.length) {
         int var11 = 64 - var10;
         return (var0[var8] >>> var10 | var0[var9] << var11) & var4;
      } else {
         return var0[var8] >>> var10 & var4;
      }
   }

   private static int[] C(NbtCompound var0, String var1) {
      NbtElement var3 = var0.get(var1);
      if (var3 instanceof NbtCompound var5) {
         return new int[]{var5.getInt("x").orElse(0), var5.getInt("y").orElse(0), var5.getInt("z").orElse(0)};
      } else {
         NbtIntArray var2;
         if (var3 instanceof NbtIntArray && (var2 = (NbtIntArray)var3).size() >= 3) {
            int[] var4 = var2.getIntArray();
            return new int[]{var4[0], var4[1], var4[2]};
         } else {
            return null;
         }
      }
   }

   private static long[] A(NbtCompound var0, String var1) {
      return var0.get(var1) instanceof NbtLongArray var3 ? var3.getLongArray() : new long[0];
   }

   private static List<BlockState> C(NbtCompound var0) {
      ArrayList var1 = new ArrayList();
      if (!(var0.get("BlockStatePalette") instanceof NbtList var3)) {
         return var1;
      } else {
         for (int var4 = 0; var4 < var3.size(); var4++) {
            NbtCompound var5 = (NbtCompound)var3.getCompound(var4).orElse(null);
            if (var5 == null) {
               var1.add(Blocks.AIR.getDefaultState());
            } else {
               String var6 = var5.getString("Name").orElse("minecraft:air");
               Block var7 = A(var6);
               NbtCompound var8 = var5.contains("Properties") ? (NbtCompound)var5.getCompound("Properties").orElse(null) : null;
               var1.add(A(var7, var8));
            }
         }

         return var1;
      }
   }

   private static void A(NbtCompound var0, int var1, int var2, int var3, BlockState[][][] var4) {
      byte[] var5 = (byte[])var0.getByteArray("Blocks").orElse(null);
      byte[] var6 = var0.contains("Data")
         ? var0.getByteArray("Data").orElse(new byte[var5 != null ? var5.length : 0])
         : new byte[var5 != null ? var5.length : 0];
      byte[] var7 = null;
      if (var0.contains("AddBlocks")) {
         var7 = (byte[])var0.getByteArray("AddBlocks").orElse(null);
      } else if (var0.contains("Add")) {
         var7 = (byte[])var0.getByteArray("Add").orElse(null);
      }

      List var8 = B(var0);

      for (int var9 = 0; var9 < var2; var9++) {
         for (int var10 = 0; var10 < var3; var10++) {
            for (int var11 = 0; var11 < var1; var11++) {
               int var14 = (var9 * var3 + var10) * var1 + var11;
               int var13 = var5 != null && var14 < var5.length ? var5[var14] & 0xFF : 0;
               if (var7 != null && var14 < var7.length) {
                  int var15 = var7[var14 / 2] & 255;
                  var13 |= (var14 % 2 == 0 ? var15 & 15 : var15 >> 4 & 15) << 8;
               }

               int var12 = var6 != null && var14 < var6.length ? var6[var14] & 0xFF : 0;
               BlockState var16 = !var8.isEmpty() && var13 < var8.size()
                  ? (BlockState)var8.get(var13)
                  : (var13 == 0 ? Blocks.AIR.getDefaultState() : A(var13, var12));
               var4[var9][var10][var11] = var16;
            }
         }
      }
   }

   private static void B(NbtCompound var0, int var1, int var2, int var3, BlockState[][][] var4) {
      NbtElement var5 = var0.get("BlockData");
      List var6 = B(var0);
      NbtIntArray var7 = null;
      int var8 = 0;
      NbtElement var9 = var0.get("Palette");
      if (var9 instanceof NbtIntArray) {
         var7 = (NbtIntArray)var9;
         var8 = var0.getInt("PaletteMax").orElse(0);
         if (var8 <= 0) {
            var8 = var7.size();
         }
      }

      int var10 = var1 * var2 * var3;
      if (var5 instanceof NbtByteArray var21) {
         byte[] var22 = var21.getByteArray();

         for (int var24 = 0; var24 < var10; var24++) {
            int var25 = var24 < var22.length ? var22[var24] & 0xFF : 0;
            var4[var24 / (var3 * var1)][var24 / var1 % var3][var24 % var1] = A(var6, var7, var25);
         }
      } else if (!(var5 instanceof NbtIntArray var11)) {
         throw new IllegalStateException("Unsupported BlockData type in schematic");
      } else {
         int[] var12 = var11.getIntArray();
         if (var12.length >= var10) {
            for (int var23 = 0; var23 < var10; var23++) {
               var4[var23 / (var3 * var1)][var23 / var1 % var3][var23 % var1] = A(var6, var7, var12[var23]);
            }
         } else {
            int var13 = Math.max(4, E(Math.max(2, var8)));
            int var14 = 64 / var13;
            int var15 = (var10 + var14 - 1) / var14;
            long[] var16 = new long[var15];

            for (int var17 = 0; var17 < var15 && var17 * 2 + 1 < var12.length; var17++) {
               var16[var17] = var12[var17 * 2] & 4294967295L | (var12[var17 * 2 + 1] & 4294967295L) << 32;
            }

            long var26 = (1L << var13) - 1L;

            for (int var19 = 0; var19 < var10; var19++) {
               int var20 = (int)(var16[var19 / var14] >>> var19 % var14 * var13 & var26);
               var4[var19 / (var3 * var1)][var19 / var1 % var3][var19 % var1] = A(var6, var7, var20);
            }
         }
      }
   }

   private static BlockState A(List<BlockState> var0, NbtIntArray var1, int var2) {
      if (!var0.isEmpty()) {
         return var2 >= 0 && var2 < var0.size() ? (BlockState)var0.get(var2) : Blocks.AIR.getDefaultState();
      }

      int var3;
      if (var1 != null && var2 >= 0 && var2 < var1.size() && (var3 = var1.method_10534(var2).intValue()) >= 0) {
         try {
            return Block.getStateFromRawId(var3);
         } catch (Exception var4) {
            return Blocks.AIR.getDefaultState();
         }
      } else {
         return Blocks.AIR.getDefaultState();
      }
   }

   private static List<BlockState> B(NbtCompound var0) {
      ArrayList var1 = new ArrayList();
      if (!(var0.get("Palette") instanceof NbtList var3)) {
         return var1;
      } else {
         for (int var4 = 0; var4 < var3.size(); var4++) {
            NbtCompound var5 = (NbtCompound)var3.getCompound(var4).orElse(null);
            if (var5 != null) {
               String var6 = var5.getString("Name").orElse("");
               if (var6.isEmpty()) {
                  var6 = var5.getString("Id").orElse("");
               }

               Block var7 = A(var6);
               NbtCompound var8 = var5.contains("Properties") ? (NbtCompound)var5.getCompound("Properties").orElse(null) : null;
               var1.add(A(var7, var8));
            }
         }

         return var1;
      }
   }

   private static Block A(String var0) {
      try {
         String var2 = var0;
         if (!var2.contains(":")) {
            var2 = "minecraft:" + var2;
         }

         Block var1;
         return (var1 = (Block)Registries.BLOCK.get(Identifier.of(var2))) != null ? var1 : Blocks.AIR;
      } catch (Exception var3) {
         return Blocks.AIR;
      }
   }

   private static BlockState A(Block var0, NbtCompound var1) {
      BlockState var2 = var0.getDefaultState();
      if (var1 == null) {
         return var2;
      }

      StateManager var3 = var0.getStateManager();

      for (String var4 : var1.getKeys()) {
         Property var6 = var3.getProperty(var4);
         if (var6 != null) {
            String var7 = var1.getString(var4).orElse("");

            try {
               var2 = A(var2, var6, var7);
            } catch (Exception var8) {
            }
         }
      }

      return var2;
   }

   private static <T extends Comparable<T>> BlockState A(BlockState var0, Property<T> var1, String var2) {
      Comparable var3 = (Comparable)var1.parse(var2).orElseThrow();
      return (BlockState)var0.with((Property)var1, var3);
   }

   private static int E(int var0) {
      return 32 - Integer.numberOfLeadingZeros(var0 - 1);
   }

   private static int B(NbtCompound var0, String var1) {
      int var2 = var0.getInt(var1).orElse(0);
      return var2 != 0 ? var2 : var0.getShort(var1).map(Short::intValue).orElse(0);
   }

   private static BlockState A(int var0, int var1) {
      String var2 = switch (var0) {
         case 1 -> "minecraft:stone";
         case 2 -> "minecraft:grass_block";
         case 3 -> "minecraft:dirt";
         case 4 -> "minecraft:cobblestone";
         case 5 -> C(var1);
         default -> null;
         case 7 -> "minecraft:bedrock";
         case 12 -> "minecraft:sand";
         case 13 -> "minecraft:gravel";
         case 14 -> "minecraft:gold_ore";
         case 15 -> "minecraft:iron_ore";
         case 16 -> "minecraft:coal_ore";
         case 17 -> A(var1);
         case 18 -> K(var1);
         case 20 -> "minecraft:glass";
         case 21 -> "minecraft:lapis_ore";
         case 22 -> "minecraft:lapis_block";
         case 24 -> G(var1);
         case 25 -> "minecraft:note_block";
         case 26 -> "minecraft:bed";
         case 30 -> "minecraft:cobweb";
         case 31 -> "minecraft:short_grass";
         case 32 -> "minecraft:dead_bush";
         case 33 -> "minecraft:piston";
         case 35 -> L(var1);
         case 37, 38, 40 -> "minecraft:poppy";
         case 41 -> "minecraft:gold_block";
         case 42 -> "minecraft:iron_block";
         case 43 -> "minecraft:smooth_stone";
         case 44 -> F(var1);
         case 45 -> "minecraft:bricks";
         case 46 -> "minecraft:tnt";
         case 47 -> "minecraft:bookshelf";
         case 48 -> "minecraft:mossy_cobblestone";
         case 49 -> "minecraft:obsidian";
         case 50 -> "minecraft:torch";
         case 53 -> "minecraft:oak_stairs";
         case 54 -> "minecraft:chest";
         case 56 -> "minecraft:diamond_ore";
         case 57 -> "minecraft:diamond_block";
         case 58 -> "minecraft:crafting_table";
         case 61, 62 -> "minecraft:furnace";
         case 65 -> "minecraft:ladder";
         case 67 -> "minecraft:cobblestone_stairs";
         case 69 -> "minecraft:lever";
         case 73 -> "minecraft:redstone_ore";
         case 76 -> "minecraft:redstone_torch";
         case 78 -> "minecraft:snow";
         case 79 -> "minecraft:ice";
         case 80 -> "minecraft:snow_block";
         case 81 -> "minecraft:cactus";
         case 82 -> "minecraft:clay";
         case 85 -> "minecraft:oak_fence";
         case 86 -> "minecraft:pumpkin";
         case 89 -> "minecraft:glowstone";
         case 91 -> "minecraft:jack_o_lantern";
         case 95 -> D(var1);
         case 97 -> "minecraft:infested_stone";
         case 98 -> I(var1);
         case 101 -> "minecraft:iron_bars";
         case 102 -> "minecraft:glass_pane";
         case 103 -> "minecraft:melon";
         case 106 -> "minecraft:vine";
         case 110 -> "minecraft:mycelium";
         case 112 -> "minecraft:nether_bricks";
         case 113 -> "minecraft:nether_brick_fence";
         case 114 -> "minecraft:nether_brick_stairs";
         case 116 -> "minecraft:enchanting_table";
         case 120 -> "minecraft:end_stone";
         case 121 -> "minecraft:end_stone_bricks";
         case 123 -> "minecraft:redstone_lamp";
         case 125 -> "minecraft:oak_door";
         case 128 -> "minecraft:sandstone_stairs";
         case 129 -> "minecraft:emerald_ore";
         case 133 -> "minecraft:emerald_block";
         case 137 -> "minecraft:command_block";
         case 138 -> "minecraft:beacon";
         case 139 -> "minecraft:cobblestone_wall";
         case 145 -> "minecraft:anvil";
         case 152 -> "minecraft:redstone_block";
         case 155 -> J(var1);
         case 158 -> "minecraft:quartz_stairs";
         case 159 -> H(var1);
         case 162 -> M(var1);
         case 168 -> B(var1);
         case 179 -> "minecraft:red_sandstone";
         case 196 -> "minecraft:acacia_door";
         case 216 -> "minecraft:nether_wart_block";
      };
      Block var3 = var2 == null ? Blocks.AIR : A(var2);
      return var3.getDefaultState();
   }

   private static String L(int var0) {
      return "minecraft:" + B[var0 & 15] + "_wool";
   }

   private static String D(int var0) {
      return "minecraft:" + B[var0 & 15] + "_stained_glass";
   }

   private static String H(int var0) {
      return "minecraft:" + B[var0 & 15] + "_terracotta";
   }

   private static String C(int var0) {
      String[] var1 = new String[]{"oak", "spruce", "birch", "jungle", "acacia", "dark_oak"};
      return "minecraft:" + var1[Math.min(var0 & 15, var1.length - 1)] + "_planks";
   }

   private static String A(int var0) {
      String[] var1 = new String[]{"oak", "spruce", "birch", "jungle"};
      return "minecraft:" + var1[Math.min(var0 & 3, var1.length - 1)] + "_log";
   }

   private static String M(int var0) {
      return (var0 & 3) == 1 ? "minecraft:dark_oak_log" : "minecraft:acacia_log";
   }

   private static String K(int var0) {
      String[] var1 = new String[]{"oak", "spruce", "birch", "jungle"};
      return "minecraft:" + var1[Math.min(var0 & 3, var1.length - 1)] + "_leaves";
   }

   private static String G(int var0) {
      return switch (var0 & 3) {
         case 1 -> "minecraft:chiseled_sandstone";
         case 2 -> "minecraft:cut_sandstone";
         default -> "minecraft:sandstone";
      };
   }

   private static String J(int var0) {
      return switch (var0 & 3) {
         case 1 -> "minecraft:chiseled_quartz_block";
         case 2 -> "minecraft:quartz_pillar";
         default -> "minecraft:quartz_block";
      };
   }

   private static String I(int var0) {
      return switch (var0 & 3) {
         case 1 -> "minecraft:mossy_stone_bricks";
         case 2 -> "minecraft:cracked_stone_bricks";
         case 3 -> "minecraft:chiseled_stone_bricks";
         default -> "minecraft:stone_bricks";
      };
   }

   private static String B(int var0) {
      return switch (var0 & 3) {
         case 1 -> "minecraft:prismarine_bricks";
         case 2 -> "minecraft:dark_prismarine";
         default -> "minecraft:prismarine";
      };
   }

   private static String F(int var0) {
      return switch (var0 & 7) {
         case 1 -> "minecraft:sandstone_slab";
         default -> "minecraft:stone_slab";
         case 3 -> "minecraft:cobblestone_slab";
         case 4 -> "minecraft:brick_slab";
         case 5 -> "minecraft:stone_brick_slab";
         case 6 -> "minecraft:nether_brick_slab";
         case 7 -> "minecraft:quartz_slab";
      };
   }
}
