package dev.larp.addon.util;

import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;
import java.util.function.LongPredicate;

public final class FlagTracker {
   public static final long COOLDOWN_NANOS = 10000000000L;
   public static final FlagTracker SHARED = new FlagTracker();
   private WeakReference<Object> world;
   private Set<Long> flagged;
   private boolean hasNewFlag;
   private long lastNewFlag;

   public FlagTracker() {
      WeakReference var2 = new WeakReference(null);
      this.world = var2;
      HashSet var6 = new HashSet();
      this.flagged = var6;
   }

   private void scope(Object var1) {
      if (this.world.get() != var1) {
         WeakReference var11 = new WeakReference<>(var1);
         this.world = var11;
         this.flagged.clear();
         this.hasNewFlag = false;
      }
   }

   private void added(long var1) {
      this.lastNewFlag = var1;
      this.hasNewFlag = true;
   }

   public void publish(Object var1, int[] var2, long var3) {
      if (var1 != null && var2 != null) {
         this.scope(var1);
         HashSet var17 = new HashSet();

         for (int var12 = 0; var12 + 1 < var2.length; var12 += 2) {
            long var10000 = var2[var12] & 4294967295L;
            int var55 = var12 + 1;
            long var13 = var10000 | (long)var2[var55] << 32;
            var17.add(var13);
            if (!this.flagged.contains(var13)) {
               this.added(var3);
            }
         }

         this.flagged = var17;
      }
   }

   public void forget(Object var1, long var2) {
      if (var1 != null && this.world.get() == var1) {
         this.flagged.remove(var2);
      }
   }

   public void retain(Object var1, LongPredicate var2) {
      if (var1 != null && this.world.get() == var1) {
         this.flagged.removeIf(var1x -> {
            long var6 = var1x;
            return !var2.test(var6);
         });
      }
   }

   public void observe(Object var1, long var2, boolean var4, long var5) {
      if (var1 != null) {
         this.scope(var1);
         if (!var4) {
            this.flagged.remove(var2);
            return;
         }

         if (this.flagged.add(var2)) {
            this.added(var5);
            return;
         }
      }
   }

   public boolean hasRecent(Object var1, long var2) {
      long var25 = this.lastNewFlag;
      long var8 = var2 - var25;
      return var1 != null && this.world.get() == var1 && this.hasNewFlag && var8 >= 0L && var8 < 10000000000L;
   }
}
