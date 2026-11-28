package dev.larp.addon.esp;

import dev.larp.addon.modules.BetterBlockEsp;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import java.util.ArrayDeque;
import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.renderer.Renderer3D;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.meteorclient.utils.misc.UnorderedArrayList;
import meteordevelopment.meteorclient.utils.render.RenderUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.util.math.Vec3d;

public class EspBlockGroup {
   private static final BetterBlockEsp blockEsp = Modules.get().get(BetterBlockEsp.class);
   private static final Color TRACER_TMP = new Color();
   private final Block block;
   public final UnorderedArrayList<EspBlock> blocks;
   private double sumX;
   private double sumY;
   private double sumZ;

   public EspBlockGroup(Block var1) {
      UnorderedArrayList var3 = new UnorderedArrayList();
      this.blocks = var3;
      this.block = var1;
   }

   public void remove(EspBlock var1, boolean var2) {
      this.blocks.remove(var1);
      double var19 = this.sumX - var1.x;
      this.sumX = var19;
      double var23 = this.sumY - var1.y;
      this.sumY = var23;
      double var27 = this.sumZ - var1.z;
      this.sumZ = var27;
      if (this.blocks.isEmpty()) {
         EspBlockGroup var30 = var1.group;
         blockEsp.removeGroup(var30);
      } else if (var2) {
         this.trySplit(var1);
      }
   }

   public void remove(EspBlock var1) {
      this.remove(var1, true);
   }

   public void add(EspBlock var1) {
      this.add(var1, true, true);
   }

   public void add(EspBlock var1, boolean var2, boolean var3) {
      this.blocks.add(var1);
      double var21 = this.sumX + var1.x;
      this.sumX = var21;
      double var25 = this.sumY + var1.y;
      this.sumY = var25;
      double var29 = this.sumZ + var1.z;
      this.sumZ = var29;
      if (var1.group != null && var2) {
         var1.group.remove(var1, var3);
      }

      var1.group = this;
   }

   public void merge(EspBlockGroup var1) {
      this.blocks.ensureCapacity(this.blocks.size() + var1.blocks.size());

      for (EspBlock var16 : var1.blocks) {
         this.add(var16, false, false);
      }

      blockEsp.removeGroup(var1);
   }

   private void trySplit(EspBlock var1) {
      ObjectOpenHashSet<EspBlock> var2 = new ObjectOpenHashSet<>(6);
      int var16 = EspBlock.SIDES.length;

      for (int var8 = 0; var8 < var16; var8++) {
         int var110 = EspBlock.SIDES[var8];
         if ((var1.neighbours & var110) == var110) {
            EspBlock var115 = var1.getSideBlock(var110);
            if (var115 != null) {
               var2.add(var115);
            }
         }
      }

      if (var2.size() > 1) {
         ObjectOpenHashSet<EspBlock> var21 = new ObjectOpenHashSet<>(this.blocks);
         ArrayDeque var22 = new ArrayDeque();
         EspBlock var124 = this.blocks.getFirst();
         var22.offer(var124);
         Object var127 = this.blocks.getFirst();
         var21.remove(var127);
         var2.remove(this.blocks.getFirst());

         label80:
         while (!var22.isEmpty()) {
            EspBlock var33 = (EspBlock)var22.poll();
            int var36 = EspBlock.SIDES.length;

            for (int var11 = 0; var11 < var36; var11++) {
               int var40 = EspBlock.SIDES[var11];
               if ((var33.neighbours & var40) == var40) {
                  EspBlock var45 = var33.getSideBlock(var40);
                  if (var45 != null && var21.contains(var45)) {
                     var22.offer(var45);
                     var21.remove(var45);
                     var2.remove(var45);
                     if (var2.isEmpty()) {
                        break label80;
                     }
                  }
               }
            }
         }

         if (!var2.isEmpty()) {
            Block var141 = this.block;
            EspBlockGroup var60 = blockEsp.newGroup(var141);
            var60.blocks.ensureCapacity(var21.size());
            this.blocks.removeIf(var21::contains);

            for (EspBlock var104 : var21) {
               var60.add(var104, false, false);
               double var176 = this.sumX - var104.x;
               this.sumX = var176;
               double var180 = this.sumY - var104.y;
               this.sumY = var180;
               double var184 = this.sumZ - var104.z;
               this.sumZ = var184;
            }

            if (var2.size() > 1) {
               var1.neighbours = 0;

               for (EspBlock var80 : var2) {
                  int var83 = var80.x - var1.x;
                  if (var83 == 1) {
                     int var153 = var1.neighbours | 8;
                     var1.neighbours = var153;
                  } else if (var83 == -1) {
                     int var172 = var1.neighbours | 128;
                     var1.neighbours = var172;
                  }

                  int var88 = var80.y - var1.y;
                  if (var88 == 1) {
                     int var169 = var1.neighbours | 512;
                     var1.neighbours = var169;
                  } else if (var88 == -1) {
                     int var159 = var1.neighbours | 16384;
                     var1.neighbours = var159;
                  }

                  int var94 = var80.z - var1.z;
                  if (var94 == 1) {
                     int var164 = var1.neighbours | 2;
                     var1.neighbours = var164;
                  } else if (var94 == -1) {
                     int var167 = var1.neighbours | 32;
                     var1.neighbours = var167;
                  }
               }

               var60.trySplit(var1);
               return;
            }
         }
      }
   }

   @EventHandler
   public void render(Render3DEvent var1) {
      Block var52 = this.block;
      BlockConfig var15 = blockEsp.getBlockData(var52);
      if (var15.tracer && !this.blocks.isEmpty() && RenderUtils.center != null) {
         Object var12 = var15.tracerColor;
         if (blockEsp.overrideAlpha()) {
            int var54 = ((Color)var12).r;
            int var65 = ((Color)var12).g;
            int var86 = ((Color)var12).b;
            int var89 = blockEsp.lineAlpha();
            TRACER_TMP.set(var54, var65, var86, var89);
            var12 = TRACER_TMP;
         }

         if (!blockEsp.tracerPerBlock()) {
            double var129 = this.sumY / this.blocks.size() + 0.5;
            if (blockEsp.tracerBlockedByY(var129)) {
               return;
            }

            double var84 = this.sumX / this.blocks.size() + 0.5;
            double var118 = this.sumZ / this.blocks.size() + 0.5;
            this.tracer(var1, var84, var129, var118, (Color)var12);
            return;
         }

         for (EspBlock var38 : this.blocks) {
            double var59 = var38.y + 0.5;
            if (!blockEsp.tracerBlockedByY(var59)) {
               double var70 = var38.x + 0.5;
               double var96 = var38.y + 0.5;
               double var111 = var38.z + 0.5;
               this.tracer(var1, var70, var96, var111, (Color)var12);
            }
         }
      }
   }

   private void tracer(Render3DEvent var1, double var2, double var4, double var6, Color var8) {
      double var41 = RenderUtils.center.x;
      double var43 = RenderUtils.center.y;
      double var45 = RenderUtils.center.z;
      double var47 = blockEsp.tracerThickness();
      Renderer3D var10000;
      double var10001;
      double var10002;
      double var10003;
      double var10004;
      double var10005;
      double var10006;
      Color var10007;
      if (var47 <= 1.0) {
         var10000 = var1.renderer;
         var10001 = var41;
         var10002 = var43;
         var10003 = var45;
         var10004 = var2;
         var10005 = var4;
         var10006 = var6;
         var10007 = var8;
      } else {
         Vec3d var100 = MeteorClient.mc.gameRenderer.getCamera().getCameraPos();
         double var50 = var41 - var100.x;
         double var52 = var43 - var100.y;
         double var54 = var45 - var100.z;
         double var56 = Math.sqrt(var50 * var50 + var52 * var52 + var54 * var54);
         double var245 = var100.x;
         double var58 = var2 - var245;
         double var248 = var100.y;
         double var60 = var4 - var248;
         double var251 = var100.z;
         double var62 = var6 - var251;
         double var64 = var60 * var54 - var62 * var52;
         double var66 = var62 * var50 - var58 * var54;
         double var68 = var58 * var52 - var60 * var50;
         double var70 = Math.sqrt(var64 * var64 + var66 * var66 + var68 * var68);
         float var72 = Math.abs(RenderUtils.projection.m11());
         if (!(var56 < 1.0E-9) && !(var70 < 1.0E-9) && !(var72 < 1.0E-6)) {
            double var449 = var64 / var70;
            double var451 = var66 / var70;
            double var453 = var68 / var70;
            double var73 = (var58 * var50 + var60 * var52 + var62 * var54) / var56;
            if (var73 < 0.05) {
               var73 = 0.05;
            }

            double var75 = var47 / (var72 * MeteorClient.mc.getWindow().getFramebufferHeight());
            double var77 = var75 * var56;
            double var79 = var75 * var73;
            var10001 = var41 + var449 * var77;
            var10002 = var43 + var451 * var77;
            var10003 = var45 + var453 * var77;
            var10004 = var41 - var449 * var77;
            var10005 = var43 - var451 * var77;
            var10006 = var45 - var453 * var77;
            double var406 = var449 * var79;
            double var461 = var2 - var406;
            double var414 = var451 * var79;
            double var10008 = var4 - var414;
            double var422 = var453 * var79;
            double var10009 = var6 - var422;
            double var430 = var449 * var79;
            double var10010 = var2 + var430;
            double var438 = var451 * var79;
            double var10011 = var4 + var438;
            double var446 = var453 * var79;
            var1.renderer.quad(var10001, var10002, var10003, var10004, var10005, var10006, var461, var10008, var10009, var10010, var10011, var6 + var446, var8);
            return;
         }

         var10000 = var1.renderer;
         var10001 = var41;
         var10002 = var43;
         var10003 = var45;
         var10004 = var2;
         var10005 = var4;
         var10006 = var6;
         var10007 = var8;
      }

      var10000.line(var10001, var10002, var10003, var10004, var10005, var10006, var10007);
   }

   public double distanceSq(Vec3d var1) {
      int var14 = this.blocks.size();
      if (var14 == 0) {
         return 0.0;
      } else {
         double var7 = this.sumX / var14 + 0.5 - var1.x;
         double var9 = this.sumY / var14 + 0.5 - var1.y;
         double var11 = this.sumZ / var14 + 0.5 - var1.z;
         return var7 * var7 + var9 * var9 + var11 * var11;
      }
   }

   public void removeUnloaded() {
      ObjectOpenHashSet<EspBlock> var1 = new ObjectOpenHashSet<>();

      for (EspBlock var64 : this.blocks) {
         if (var64.loaded) {
            var1.add(var64);
         }
      }

      this.blocks.clear();
      this.sumZ = 0.0;
      this.sumY = 0.0;
      this.sumX = 0.0;
      if (var1.isEmpty()) {
         blockEsp.removeGroup(this);
      } else {
         boolean var85 = true;
         ArrayDeque var27 = new ArrayDeque();

         while (!var1.isEmpty()) {
            EspBlockGroup var69;
            if (var85) {
               var69 = this;
            } else {
               Block var80 = this.block;
               var69 = blockEsp.newGroup(var80);
            }

            EspBlockGroup var8 = var69;
            var85 = false;
            EspBlock var35 = var1.iterator().next();
            var1.remove(var35);
            var27.add(var35);

            while (!var27.isEmpty()) {
               EspBlock var44 = (EspBlock)var27.remove();
               var8.add(var44, false, false);
               int var48 = EspBlock.SIDES.length;

               for (int var13 = 0; var13 < var48; var13++) {
                  int var52 = EspBlock.SIDES[var13];
                  EspBlock var54 = var44.getSideBlock(var52);
                  if (var54 != null && var1.remove(var54)) {
                     var27.add(var54);
                  }
               }
            }
         }
      }
   }
}
