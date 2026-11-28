package dev.larp.addon.geode;

import it.unimi.dsi.fastutil.ints.IntSet;
import it.unimi.dsi.fastutil.ints.IntSets;
import it.unimi.dsi.fastutil.longs.LongSet;

public final class Geode {
   public final LongSet amethyst;
   public final LongSet shell;
   public volatile IntSet confirmed = IntSets.EMPTY_SET;
   public final int originX;
   public final int originY;
   public final int originZ;
   public int minX = Integer.MAX_VALUE;
   public int minY = Integer.MAX_VALUE;
   public int minZ = Integer.MAX_VALUE;
   public int maxX = Integer.MIN_VALUE;
   public int maxY = Integer.MIN_VALUE;
   public int maxZ = Integer.MIN_VALUE;

   Geode(int var1, int var2, int var3, LongSet var4, LongSet var5) {
      this.originX = var1;
      this.originY = var2;
      this.originZ = var3;
      this.amethyst = var4;
      this.shell = var5;
   }

   void extend(int var1, int var2, int var3) {
      int var17 = this.minX;
      if (var1 < var17) {
         this.minX = var1;
      }

      int var20 = this.minY;
      if (var2 < var20) {
         this.minY = var2;
      }

      int var23 = this.minZ;
      if (var3 < var23) {
         this.minZ = var3;
      }

      int var26 = this.maxX;
      if (var1 > var26) {
         this.maxX = var1;
      }

      int var29 = this.maxY;
      if (var2 > var29) {
         this.maxY = var2;
      }

      int var32 = this.maxZ;
      if (var3 > var32) {
         this.maxZ = var3;
      }
   }

   static {
      byte[] var10000 = new byte[]{
         106,
         53,
         15,
         25,
         72,
         32,
         89,
         69,
         42,
         66,
         58,
         74,
         18,
         70,
         79,
         51,
         87,
         43,
         54,
         112,
         34,
         40,
         33,
         103,
         57,
         108,
         97,
         114,
         68,
         2,
         92,
         121,
         73,
         64,
         50,
         94,
         126,
         74,
         9,
         118,
         56,
         63,
         17,
         17,
         124,
         32,
         58,
         12,
         107,
         10,
         82,
         1,
         53,
         49,
         23,
         19,
         41,
         43,
         94,
         32,
         125,
         126,
         88,
         119,
         64,
         60,
         106,
         94,
         91,
         1,
         14,
         15,
         120,
         96,
         43,
         26,
         112,
         102,
         30,
         35,
         9,
         78,
         119,
         66,
         122,
         38,
         84,
         35,
         45,
         17,
         28,
         104,
         97,
         13,
         119,
         52,
         97,
         43,
         101
      };
   }
}
