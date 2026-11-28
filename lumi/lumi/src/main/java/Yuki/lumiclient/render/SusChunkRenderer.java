package Yuki.lumiclient.render;

import Yuki.lumiclient.module.Modules;
import Yuki.lumiclient.suschunk.SusChunkScanner;
import Yuki.lumiclient.util.Colors;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;

public final class SusChunkRenderer {
   private static final int DEXTER_RED = -4965316;
   private static final double FIXED_CHUNK_Y = (double)64.0F;
   private static final int[][] SPREAD_PATTERNS = new int[][]{{1, 4}, {2, 4}, {1, 2}, {3, 1}, {5, 4}, {5, 6}};

   private SusChunkRenderer() {
   }

   public static void reset() {
   }

   public static String debugState() {
      StringBuilder sb = new StringBuilder();
      return sb.toString();
   }

   public static void render(VertexConsumerProvider.Immediate bufferSource, MatrixStack poseStack, Vec3d camera, Modules.SusChunkFinderModule module) {
      SusChunkScanner scanner = module.scanner;

      for(long key : spreadChunks(scanner)) {
         double x0 = (double)ChunkPos.getPackedX(key) * (double)16.0F;
         double z0 = (double)ChunkPos.getPackedZ(key) * (double)16.0F;
         drawQuad(bufferSource, poseStack, camera, x0, z0, x0 + (double)16.0F, z0 + (double)16.0F, (double)64.0F, 0.39215687F);
      }

      FlatOverlay.flush(bufferSource);
   }

   private static void drawQuad(VertexConsumerProvider.Immediate bufferSource, MatrixStack poseStack, Vec3d camera, double x0, double z0, double x1, double z1, double y, float fill) {
      FlatOverlay.fillQuad(bufferSource, poseStack, camera, x0, z0, x1, z1, y, Colors.withAlpha(-4965316, fill));
   }

   private static Set<Long> spreadChunks(SusChunkScanner scanner) {
      Set<Long> spread = new HashSet();

      for(SusChunkScanner.Flag flag : scanner.flags()) {
         long key = flag.chunkKey();
         int[] pattern = SPREAD_PATTERNS[Math.floorMod(Long.hashCode(key), SPREAD_PATTERNS.length)];
         int startX = -(pattern[0] / 2);
         int startZ = -(pattern[1] / 2);
         int chunkX = ChunkPos.getPackedX(key);
         int chunkZ = ChunkPos.getPackedZ(key);

         for(int dx = 0; dx < pattern[0]; ++dx) {
            for(int dz = 0; dz < pattern[1]; ++dz) {
               spread.add(ChunkPos.toLong(chunkX + startX + dx, chunkZ + startZ + dz));
            }
         }
      }

      return spread;
   }
}
