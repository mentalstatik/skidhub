package dev.larp.addon.esp;

import dev.larp.addon.modules.BetterBlockEsp;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public class EspBlock {
   private static final BetterBlockEsp blockEsp = Modules.get().get(BetterBlockEsp.class);
   public static final int FO = 2;
   public static final int FO_RI = 4;
   public static final int RI = 8;
   public static final int BA_RI = 16;
   public static final int BA = 32;
   public static final int BA_LE = 64;
   public static final int LE = 128;
   public static final int FO_LE = 256;
   public static final int TO = 512;
   public static final int TO_FO = 1024;
   public static final int TO_BA = 2048;
   public static final int TO_RI = 4096;
   public static final int TO_LE = 8192;
   public static final int BO = 16384;
   public static final int BO_FO = 32768;
   public static final int BO_BA = 65536;
   public static final int BO_RI = 131072;
   public static final int BO_LE = 262144;
   public static final int[] SIDES;
   public final int x;
   public final int y;
   public final int z;
   BlockState state;
   public int neighbours;
   public EspBlockGroup group;
   public boolean loaded = true;
   private static final Color LINE_TMP = new Color();
   private static final Color SIDE_TMP = new Color();

   public EspBlock(int var1, int var2, int var3) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
   }

   public void update() {
      this.neighbours = 0;
      int var11 = SIDES.length;

      for (int var6 = 0; var6 < var11; var6++) {
         int var18 = SIDES[var6];
         EspBlock var20 = this.getSideBlock(var18);
         if (var20 != null && var20.state.getBlock() == this.state.getBlock()) {
            int var33 = this.neighbours | var18;
            this.neighbours = var33;
         }
      }

      if (this.group == null) {
         this.assignGroup();
      }
   }

   public static long getKey(int var0, int var1, int var2) {
      return (long)var1 << 16 | (long)(var2 & 15) << 8 | var0 & 15;
   }

   public static long getKey(BlockPos var0) {
      return getKey(var0.getX(), var0.getY(), var0.getZ());
   }

   @EventHandler
   public void render(Render3DEvent var1) {
      int var110 = this.y;
      if (!blockEsp.hiddenByY(var110)) {
         double var20 = blockEsp.boxScale() / 2.0;
         double var22 = this.x + 0.5 - var20;
         double var24 = this.y + 0.5 - var20;
         double var26 = this.z + 0.5 - var20;
         double var28 = this.x + 0.5 + var20;
         double var30 = this.y + 0.5 + var20;
         double var32 = this.z + 0.5 + var20;
         Block var113 = this.state.getBlock();
         BlockConfig var93 = blockEsp.getBlockData(var113);
         ShapeMode var35 = var93.shapeMode;
         Object var36 = var93.lineColor;
         Object var37 = var93.sideColor;
         if (blockEsp.overrideAlpha()) {
            int var115 = ((Color)var36).r;
            int var145 = ((Color)var36).g;
            int var148 = ((Color)var36).b;
            int var153 = blockEsp.lineAlpha();
            LINE_TMP.set(var115, var145, var148, var153);
            int var117 = ((Color)var37).r;
            int var147 = ((Color)var37).g;
            int var150 = ((Color)var37).b;
            int var155 = blockEsp.sideAlpha();
            SIDE_TMP.set(var117, var147, var150, var155);
            var36 = LINE_TMP;
            var37 = SIDE_TMP;
         }

         var1.renderer.box(var22, var24, var26, var28, var30, var32, (Color)var37, (Color)var36, var35, 0);
      }
   }

   public double distanceSq(Vec3d var1) {
      double var7 = this.x + 0.5 - var1.x;
      double var9 = this.y + 0.5 - var1.y;
      double var11 = this.z + 0.5 - var1.z;
      return var7 * var7 + var9 * var9 + var11 * var11;
   }

   private void assignGroup() {
      EspBlockGroup var3 = null;
      int var11 = SIDES.length;

      for (int var6 = 0; var6 < var11; var6++) {
         int var15 = SIDES[var6];
         if ((this.neighbours & var15) == var15) {
            EspBlock var20 = this.getSideBlock(var15);
            if (var20 != null && var20.group != null) {
               if (var3 == null) {
                  var3 = var20.group;
               } else if (var3 != var20.group) {
                  var3.merge(var20.group);
               }
            }
         }
      }

      if (var3 == null) {
         Block var43 = this.state.getBlock();
         var3 = blockEsp.newGroup(var43);
      }

      var3.add(this);
   }

   public EspBlock getSideBlock(int var1) {
      switch (var1) {
         case 2:
            int var17 = this.x;
            int var30 = this.y;
            int var45 = this.z + 1;
            return blockEsp.getBlock(var17, var30, var45);
         case 8:
            int var22 = this.x + 1;
            int var36 = this.y;
            int var50 = this.z;
            return blockEsp.getBlock(var22, var36, var50);
         case 32:
            int var26 = this.x;
            int var41 = this.y;
            int var56 = this.z - 1;
            return blockEsp.getBlock(var26, var41, var56);
         case 128:
            int var15 = this.x - 1;
            int var28 = this.y;
            int var42 = this.z;
            return blockEsp.getBlock(var15, var28, var42);
         case 512:
            int var19 = this.x;
            int var33 = this.y + 1;
            int var48 = this.z;
            return blockEsp.getBlock(var19, var33, var48);
         case 16384:
            int var24 = this.x;
            int var39 = this.y - 1;
            int var53 = this.z;
            return blockEsp.getBlock(var24, var39, var53);
         default:
            return null;
      }
   }

   static {
      int[] var7 = new int[]{2, 32, 128, 8, 512, 16384};
      SIDES = var7;
   }
}
