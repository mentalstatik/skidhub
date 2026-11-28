package dev.nova.client.autobuild.debug;

import dev.nova.client.autobuild.builder.AutoBuildController;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;

public final class InstanceTraceRecorder {
   private static final Path C;
   private static final String[] D = new String[36];
   private static final boolean[] E = new boolean[9];
   private static final Map<BlockPos, BlockState> I;
   private static final int G = 6;
   private static final int A = 5;
   private static boolean B;
   private static String H = "";
   private static Object F;

   static {
      String[] var1 = new String[]{"minecraft-instance-trace.enabled"};
      C = Path.of("config", var1);
      HashMap var0 = new HashMap();
      I = var0;
   }

   private InstanceTraceRecorder() {
   }

   public static boolean A() {
      return Files.exists(C);
   }

   public static void A(MinecraftClient var0) {
      if (A() && var0 != null && var0.player != null && var0.options != null) {
         if (!B) {
            B = true;
            Arrays.fill(D, null);
            String[] var16 = new String[]{"scope", "client_world_blocks_inputs_inventory_screen"};
            AutoBuildController.A("INSTANCE_TRACE_START", var16);
         }

         ClientPlayerEntity var1 = var0.player;
         if (F != var0.world) {
            I.clear();
            F = var0.world;
         }

         boolean[] var2 = new boolean[]{
            var0.options.forwardKey.isPressed(),
            var0.options.backKey.isPressed(),
            var0.options.leftKey.isPressed(),
            var0.options.rightKey.isPressed(),
            var0.options.jumpKey.isPressed(),
            var0.options.sneakKey.isPressed(),
            var0.options.sprintKey.isPressed(),
            var0.options.attackKey.isPressed(),
            var0.options.useKey.isPressed()
         };
         String[] var3 = new String[]{"forward", "back", "left", "right", "jump", "sneak", "sprint", "attack", "use"};

         for (int var4 = 0; var4 < var2.length; var4++) {
            boolean var6 = var2[var4];
            boolean[] var17 = E;
            boolean var18 = var17[var4];
            if (var6 != var18) {
               String[] var19 = new String[4];
               var19[0] = "input";
               String var28 = var3[var4];
               var19[1] = var28;
               var19[2] = "pressed";
               boolean var29 = var2[var4];
               String var30 = Boolean.toString(var29);
               var19[3] = var30;
               AutoBuildController.A("INPUT_EDGE", var19);
               boolean[] var7 = E;
               boolean var27 = var2[var4];
               var7[var4] = var27;
            }
         }

         int var40 = 0;

         while (true) {
            String[] var20 = D;
            if (var40 >= var20.length) {
               String var8;
               if (var0.currentScreen == null) {
                  var8 = "none";
               } else {
                  var8 = var0.currentScreen.getClass().getName();
               }

               if (!var8.equals(H)) {
                  String[] var21 = new String[]{"before", H, "after", var8};
                  AutoBuildController.A("SCREEN_CHANGE", var21);
                  H = var8;
               }

               A(var0, var1);
               return;
            }

            String var15;
            label88: {
               PlayerInventory var9 = var1.getInventory();
               ItemStack var5 = var9.getStack(var40);
               if (var5 != null) {
                  boolean var10 = var5.isEmpty();
                  if (!var10) {
                     Item var11 = var5.getItem();
                     String var12 = var11.toString();
                     int var22 = var5.getCount();
                     var15 = var12 + " x" + var22;
                     break label88;
                  }
               }

               var15 = "empty";
            }

            String[] var23 = D;
            String var24 = var23[var40];
            boolean var13 = var15.equals(var24);
            if (!var13) {
               String[] var25 = new String[8];
               var25[0] = "slot";
               String var31 = Integer.toString(var40);
               var25[1] = var31;
               var25[2] = "before";
               String[] var32 = D;
               String var33 = var32[var40];
               String var36;
               if (var33 == null) {
                  var36 = "unknown";
               } else {
                  String[] var34 = D;
                  var36 = var34[var40];
               }

               var25[3] = var36;
               var25[4] = "after";
               var25[5] = var15;
               var25[6] = "selected";
               PlayerInventory var38 = var1.getInventory();
               int var39 = var38.getSelectedSlot();
               boolean var37;
               if (var40 == var39) {
                  var37 = true;
               } else {
                  var37 = false;
               }

               String var35 = Boolean.toString(var37);
               var25[7] = var35;
               AutoBuildController.A("INVENTORY_SLOT_CHANGE", var25);
               String[] var14 = D;
               var14[var40] = var15;
            }

            var40++;
         }
      } else {
         if (B) {
            String[] var26 = new String[]{"reason", "marker_or_player_absent"};
            AutoBuildController.A("INSTANCE_TRACE_END", var26);
            B = false;
            Arrays.fill(D, null);
            I.clear();
            F = null;
         }
      }
   }

   private static void A(MinecraftClient var0, ClientPlayerEntity var1) {
      if (var0.world != null) {
         double var6 = Math.floor(var1.getX());
         double var8 = Math.floor(var1.getY());
         double var10 = Math.floor(var1.getZ());
         int var2 = (int)var8 - 5;

         while (true) {
            int var29 = (int)var8 + 5;
            if (var2 > var29) {
               Iterator var32 = I.keySet().iterator();

               while (true) {
                  boolean var12 = var32.hasNext();
                  if (!var12) {
                     return;
                  }

                  Object var13 = var32.next();
                  int var14 = ((BlockPos)var13).getX();
                  int var15 = var14 - (int)var6;
                  int var16 = Math.abs(var15);
                  if (var16 <= 6) {
                     int var17 = ((BlockPos)var13).getY();
                     int var18 = var17 - (int)var8;
                     int var19 = Math.abs(var18);
                     if (var19 <= 5) {
                        int var20 = ((BlockPos)var13).getZ();
                        int var21 = var20 - (int)var10;
                        int var22 = Math.abs(var21);
                        if (var22 <= 6) {
                           continue;
                        }
                     }
                  }

                  var32.remove();
               }
            }

            int var23 = (int)var10 - 6;
            int var33 = var23;

            while (true) {
               int var30 = (int)var10 + 6;
               if (var33 > var30) {
                  var2++;
                  break;
               }

               int var24 = (int)var6 - 6;
               int var3 = var24;

               while (true) {
                  int var31 = (int)var6 + 6;
                  if (var3 > var31) {
                     var33++;
                     break;
                  }

                  BlockPos var4 = new BlockPos(var3, var2, var33);
                  ClientWorld var25 = var0.world;
                  BlockState var5 = var25.getBlockState(var4);
                  Map var26 = I;
                  Object var27 = var26.put(var4, var5);
                  if ((BlockState)var27 != null) {
                     boolean var28 = ((BlockState)var27).equals(var5);
                     if (!var28) {
                        A(var4, (BlockState)var27, var5, 0, true);
                     }
                  }

                  var3++;
               }
            }
         }
      }
   }

   public static void A(BlockPos var0, BlockState var1, BlockState var2, int var3, boolean var4) {
      if (A() && var4 && var1 != null && var2 != null && !var1.equals(var2)) {
         boolean var5 = var1.isAir();
         boolean var6 = var2.isAir();
         String var8;
         if (var5 && !var6) {
            var8 = "BLOCK_APPEARED_OR_PLACED";
         } else if (!var5 && var6) {
            var8 = "BLOCK_REMOVED_OR_BROKEN";
         } else {
            var8 = "BLOCK_STATE_CHANGED";
         }

         MinecraftClient var7 = MinecraftClient.getInstance();
         double var9;
         if (var7.player == null) {
            var9 = -1.0;
         } else {
            var9 = var7.player.getEyePos().squaredDistanceTo(var0.toCenterPos());
         }

         String[] var11 = new String[]{
            "pos",
            var0.toShortString(),
            "x",
            Integer.toString(var0.getX()),
            "y",
            Integer.toString(var0.getY()),
            "z",
            Integer.toString(var0.getZ()),
            "beforeBlock",
            var1.getBlock().toString(),
            "afterBlock",
            var2.getBlock().toString(),
            "beforeState",
            var1.toString(),
            "afterState",
            var2.toString(),
            "flags",
            Integer.toString(var3),
            "eyeDistanceSq",
            Double.toString(var9)
         };
         AutoBuildController.A(var8, var11);
      }
   }
}
