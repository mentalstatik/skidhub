package dev.sober.util;

import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongSet;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.debug.gizmo.Gizmo;
import net.minecraft.world.debug.gizmo.GizmoDrawer;
import net.minecraft.world.debug.gizmo.GizmoDrawing;

@Environment(EnvType.CLIENT)
public final class ChunkTileOverlay {
   public static final double MARKER_Y = 63.0;
   private double height = 63.0;

   public void setHeight(double height) {
      this.height = height;
   }

   public void drawFilled(LongSet chunks, int color) {
      if (!chunks.isEmpty() && color >>> 24 >= 3) {
         Vec3d[][] squares = new Vec3d[chunks.size()][];
         double y = this.height;
         int i = 0;
         LongIterator keys = chunks.iterator();

         while (keys.hasNext() && i < squares.length) {
            long key = keys.nextLong();
            double x0 = ChunkPos.getPackedX(key) << 4;
            double z0 = ChunkPos.getPackedZ(key) << 4;
            squares[i++] = new Vec3d[]{new Vec3d(x0, y, z0), new Vec3d(x0 + 16.0, y, z0), new Vec3d(x0 + 16.0, y, z0 + 16.0), new Vec3d(x0, y, z0 + 16.0)};
         }

         GizmoDrawing.collect(new ChunkTileOverlay.Squares(squares, i, color)).ignoreOcclusion();
      }
   }

   private record Squares(Vec3d[][] squares, int count, int color) implements Gizmo {
      public void draw(GizmoDrawer consumer, float opacity) {
         int faded = ColorHelper.withAlpha(Math.round(ColorHelper.getAlpha(this.color) * opacity), this.color);

         for (int i = 0; i < this.count; i++) {
            consumer.addPolygon(this.squares[i], faded);
         }
      }
   }
}
