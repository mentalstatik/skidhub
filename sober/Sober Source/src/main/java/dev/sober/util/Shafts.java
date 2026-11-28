package dev.sober.util;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.World;

public final class Shafts {
   private Shafts() {
   }

   public static List<Shafts.Shaft> find(World world, ChunkPos chunkPos, int minDepth, boolean oneByOne, boolean threeByOne) {
      List<Shafts.Shaft> found = new ArrayList<>();
      if (!oneByOne && !threeByOne) {
         return found;
      }

      int bottomY = world.getBottomY();
      int topY = world.getTopYInclusive();
      Mutable m = new Mutable();

      for (int x = chunkPos.getStartX(); x < chunkPos.getStartX() + 16; x++) {
         for (int z = chunkPos.getStartZ(); z < chunkPos.getStartZ() + 16; z++) {
            if (oneByOne) {
               scanColumn(world, found, m, x, z, bottomY, topY, minDepth, Shafts.Shape.ONE);
            }

            if (threeByOne) {
               scanColumn(world, found, m, x, z, bottomY, topY, minDepth, Shafts.Shape.THREE_X);
               scanColumn(world, found, m, x, z, bottomY, topY, minDepth, Shafts.Shape.THREE_Z);
            }
         }
      }

      return found;
   }

   private static void scanColumn(World world, List<Shafts.Shaft> out, Mutable m, int x, int z, int bottomY, int topY, int depth, Shafts.Shape shape) {
      int run = 0;

      for (int y = bottomY; y <= topY + 1; y++) {
         if (y <= topY && matches(world, m, x, y, z, shape)) {
            run++;
         } else {
            if (run >= depth) {
               out.add(new Shafts.Shaft(x, y - run, z, y, shape));
            }

            run = 0;
         }
      }
   }

   private static boolean matches(World w, Mutable m, int x, int y, int z, Shafts.Shape shape) {
      return switch (shape) {
         case ONE -> open(w, m, x, y, z) && !open(w, m, x - 1, y, z) && !open(w, m, x + 1, y, z) && !open(w, m, x, y, z - 1) && !open(w, m, x, y, z + 1);
         case THREE_X -> open(w, m, x, y, z)
            && open(w, m, x + 1, y, z)
            && open(w, m, x + 2, y, z)
            && !open(w, m, x - 1, y, z)
            && !open(w, m, x + 3, y, z)
            && !open(w, m, x, y, z - 1)
            && !open(w, m, x, y, z + 1)
            && !open(w, m, x + 1, y, z - 1)
            && !open(w, m, x + 1, y, z + 1)
            && !open(w, m, x + 2, y, z - 1)
            && !open(w, m, x + 2, y, z + 1);
         case THREE_Z -> open(w, m, x, y, z)
            && open(w, m, x, y, z + 1)
            && open(w, m, x, y, z + 2)
            && !open(w, m, x, y, z - 1)
            && !open(w, m, x, y, z + 3)
            && !open(w, m, x - 1, y, z)
            && !open(w, m, x + 1, y, z)
            && !open(w, m, x - 1, y, z + 1)
            && !open(w, m, x + 1, y, z + 1)
            && !open(w, m, x - 1, y, z + 2)
            && !open(w, m, x + 1, y, z + 2);
      };
   }

   private static boolean open(World world, Mutable m, int x, int y, int z) {
      m.set(x, y, z);
      return world.getBlockState(m).getCollisionShape(world, m).isEmpty();
   }

   public record Shaft(int x, int minY, int z, int maxY, Shafts.Shape shape) {
   }

   public enum Shape {
      ONE(1, 1),
      THREE_X(3, 1),
      THREE_Z(1, 3);

      public final int sizeX;
      public final int sizeZ;

      Shape(int sizeX, int sizeZ) {
         this.sizeX = sizeX;
         this.sizeZ = sizeZ;
      }
   }
}
