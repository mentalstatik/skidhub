package dev.larp.addon.esp;

import dev.larp.addon.scan.AmethystScanner;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import meteordevelopment.meteorclient.renderer.Renderer3D;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.utils.render.color.Color;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;

public final class AmethystRenderer {
   private static final Color BOX = new Color(180, 100, 255, 180);
   private static final Color TRACER = new Color(180, 100, 255, 220);

   private AmethystRenderer() {
   }

   public static void render(Renderer3D var0, Map<ChunkPos, Set<BlockPos>> var1, Vec3d var2, int var3, int var4, boolean var5) {
      HashSet var6 = new HashSet();
      Iterator<Set<BlockPos>> var29 = var1.values().iterator();

      while (var29.hasNext()) {
         for (BlockPos var41 : var29.next()) {
            if (AmethystScanner.inRange(var41.getX() >> 4, var41.getZ() >> 4, var3, var4) && var6.add(var41)) {
               double var60 = var41.getX() + 0.25;
               double var72 = var41.getY() + 0.25;
               double var81 = var41.getZ() + 0.25;
               double var90 = var41.getX() + 0.75;
               double var102 = var41.getY() + 0.75;
               double var116 = var41.getZ() + 0.75;
               var0.box(var60, var72, var81, var90, var102, var116, BOX, BOX, ShapeMode.Both, 0);
               if (var5) {
                  double var63 = var2.x;
                  double var75 = var2.y;
                  double var84 = var2.z;
                  double var96 = var41.getX() + 0.5;
                  double var110 = var41.getY() + 0.5;
                  double var124 = var41.getZ() + 0.5;
                  var0.line(var63, var75, var84, var96, var110, var124, TRACER);
               }
            }
         }
      }
   }
}
