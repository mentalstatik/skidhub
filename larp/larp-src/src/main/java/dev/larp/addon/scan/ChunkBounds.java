package dev.larp.addon.scan;

public record ChunkBounds(int minX, int minZ, int maxX, int maxZ) {
   public ChunkBounds meet(ChunkBounds var1) {
      int var13 = Math.max(this.minX, var1.minX);
      int var16 = Math.min(this.maxX, var1.maxX);
      int var19 = Math.max(this.minZ, var1.minZ);
      int var22 = Math.min(this.maxZ, var1.maxZ);
      return var13 <= var16 && var19 <= var22 ? new ChunkBounds(var13, var19, var16, var22) : null;
   }

   public static ChunkBounds around(int var0, int var1, int var2) {
      int var9 = var0 - var2;
      int var11 = var1 - var2;
      int var13 = var0 + var2;
      int var15 = var1 + var2;
      return new ChunkBounds(var9, var11, var13, var15);
   }

   public boolean holds(int var1, int var2) {
      int var9 = this.minX;
      if (var1 >= var9) {
         int var11 = this.maxX;
         if (var1 <= var11) {
            int var13 = this.minZ;
            if (var2 >= var13) {
               int var15 = this.maxZ;
               if (var2 <= var15) {
                  return true;
               }
            }
         }
      }

      return false;
   }
}
