package dev.larp.addon.util;

import java.util.Arrays;

public final class IntList {
   private int[] data;
   private int size;

   public IntList() {
      int[] var4 = new int[256];
      this.data = var4;
   }

   public void add(int var1) {
      if (this.size == this.data.length) {
         int[] var14 = Arrays.copyOf(this.data, this.size * 2);
         this.data = var14;
      }

      int[] var10000 = this.data;
      int var18 = this.size;
      int var20 = var18 + 1;
      this.size = var20;
      var10000[var18] = var1;
   }

   public int[] array() {
      return Arrays.copyOf(this.data, this.size);
   }
}
