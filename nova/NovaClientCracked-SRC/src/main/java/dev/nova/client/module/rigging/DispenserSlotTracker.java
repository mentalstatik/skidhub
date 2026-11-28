package dev.nova.client.module.rigging;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class DispenserSlotTracker {
   private DispenserSlotTracker() {
   }

   public static Integer A(int var0, int var1, Iterable<Integer> var2) {
      if (var0 >= 1 && var1 > 0 && var2 != null) {
         Integer var3 = null;
         int var4 = 0;
         Iterator var5 = var2.iterator();

         while (true) {
            boolean var6 = var5.hasNext();
            if (!var6) {
               if (var3 == null) {
                  return null;
               }

               if (var4 != var1 && var3 != var0) {
                  var3 = null;
               }

               return var3;
            }

            Object var7 = var5.next();
            if ((Integer)var7 == null) {
               break;
            }

            int var8 = (Integer)var7;
            if (var8 < 1) {
               break;
            }

            int var9 = (Integer)var7;
            if (var9 > 10 || var4 >= var1) {
               break;
            }

            if (var3 == null) {
               var3 = (Integer)var7;
            } else {
               boolean var10 = var3.equals((Integer)var7);
               if (!var10) {
                  return null;
               }
            }

            var4++;
         }

         return null;
      } else {
         return null;
      }
   }

   public static DispenserSlotTracker.Snapshot4 A(int var0, Map<String, DispenserSlotTracker.Snapshot3> var1, Map<String, DispenserSlotTracker.Snapshot3> var2) {
      int var3 = A(var0, var1);
      if (A(var0, var2) - var3 != 1) {
         return null;
      }

      DispenserSlotTracker.Snapshot4 var4 = null;
      Iterator var5 = var2.entrySet().iterator();

      while (true) {
         boolean var8 = var5.hasNext();
         if (!var8) {
            return var4;
         }

         Object var9 = var5.next();
         Object var10 = ((Entry)var9).getKey();
         DispenserSlotTracker.Snapshot3 var11 = A(var1, (String)var10);
         int var6 = var11.A(var0);
         Object var12 = ((Entry)var9).getValue();
         int var7 = ((DispenserSlotTracker.Snapshot3)var12).A(var0);
         if (var7 > var6) {
            int var13 = var7 - var6;
            if (var13 != 1 || var4 != null) {
               return null;
            }

            DispenserSlotTracker.Snapshot4 var14 = new DispenserSlotTracker.Snapshot4((String)var10, var6, var7);
            var4 = var14;
         }
      }
   }

   public static DispenserSlotTracker.Snapshot4 C(int var0, Map<String, DispenserSlotTracker.Snapshot3> var1, Map<String, DispenserSlotTracker.Snapshot3> var2) {
      int var3 = A(var0, var2) - A(var0, var1);
      if (var3 <= 0) {
         return null;
      }

      DispenserSlotTracker.Snapshot4 var4 = null;
      Iterator var5 = A(var1, var2).iterator();

      while (true) {
         boolean var9 = var5.hasNext();
         if (!var9) {
            return var4;
         }

         Object var10 = var5.next();
         DispenserSlotTracker.Snapshot3 var11 = A(var1, (String)var10);
         int var6 = var11.A(var0);
         DispenserSlotTracker.Snapshot3 var12 = A(var2, (String)var10);
         int var7 = var12.A(var0);
         int var8 = var7 - var6;
         if (var8 > 0) {
            if (var8 != var3 || var4 != null) {
               return null;
            }

            DispenserSlotTracker.Snapshot4 var13 = new DispenserSlotTracker.Snapshot4((String)var10, var6, var7);
            var4 = var13;
         }
      }
   }

   public static List<DispenserSlotTracker.Snapshot2> B(
      int var0, Map<String, DispenserSlotTracker.Snapshot3> var1, Map<String, DispenserSlotTracker.Snapshot3> var2
   ) {
      LinkedHashMap var3 = new LinkedHashMap();
      LinkedHashMap var4 = new LinkedHashMap();
      Iterator var5 = A(var1, var2).iterator();

      while (true) {
         boolean var8 = var5.hasNext();
         if (!var8) {
            if (var3.size() == 1 && var4.size() == 1) {
               Object var14 = var3.entrySet().iterator().next();
               Object var15 = var4.entrySet().iterator().next();
               int var21 = Math.min((Integer)((Entry)var14).getValue(), (Integer)((Entry)var15).getValue());
               if (var21 <= 0) {
                  return List.of();
               }

               DispenserSlotTracker.Snapshot2 var16 = new DispenserSlotTracker.Snapshot2(
                  (String)((Entry)var14).getKey(), (String)((Entry)var15).getKey(), var21
               );
               return List.of(var16);
            }

            return List.of();
         }

         Object var9 = var5.next();
         DispenserSlotTracker.Snapshot3 var10 = A(var1, (String)var9);
         int var6 = var10.A(var0);
         DispenserSlotTracker.Snapshot3 var11 = A(var2, (String)var9);
         int var7 = var11.A(var0);
         if (var6 > var7) {
            int var17 = var6 - var7;
            Integer var18 = var17;
            Object var12 = var3.put((String)var9, var18);
         } else if (var7 > var6) {
            int var19 = var7 - var6;
            Integer var20 = var19;
            Object var13 = var4.put((String)var9, var20);
         }
      }
   }

   public static int A(int var0, Map<String, DispenserSlotTracker.Snapshot3> var1) {
      int var2 = 0;
      if (var1 == null) {
         return 0;
      }

      Iterator var3 = var1.values().iterator();

      while (true) {
         boolean var4 = var3.hasNext();
         if (!var4) {
            return var2;
         }

         Object var5 = var3.next();
         int var7 = ((DispenserSlotTracker.Snapshot3)var5).A(var0);
         int var6 = var2 + var7;
         var2 = var6;
      }
   }

   private static DispenserSlotTracker.Snapshot3 A(Map<String, DispenserSlotTracker.Snapshot3> var0, String var1) {
      return var0 == null ? DispenserSlotTracker.Snapshot3.C() : var0.getOrDefault(var1, DispenserSlotTracker.Snapshot3.C());
   }

   private static List<String> A(Map<String, DispenserSlotTracker.Snapshot3> var0, Map<String, DispenserSlotTracker.Snapshot3> var1) {
      ArrayList var2 = new ArrayList();
      if (var0 != null) {
         boolean var4 = var2.addAll(var0.keySet());
      }

      if (var1 != null) {
         Iterator var3 = var1.keySet().iterator();

         while (true) {
            boolean var5 = var3.hasNext();
            if (!var5) {
               break;
            }

            Object var6 = var3.next();
            boolean var7 = var2.contains((String)var6);
            if (!var7) {
               boolean var8 = var2.add((String)var6);
            }
         }
      }

      return var2;
   }

   public static final class Snapshot {
      private final String component1;
      private final int component2;
      private final int component3;
      private final int component4;

      public String component1() { return this.component1; }

      public int component2() { return this.component2; }

      public int component3() { return this.component3; }

      public int component4() { return this.component4; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != Snapshot.class) return false;
         Snapshot other = (Snapshot) candidate;
         return java.util.Objects.equals(this.component1, other.component1)
            && this.component2 == other.component2
            && this.component3 == other.component3
            && this.component4 == other.component4;
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.component1);
         hash = 31 * hash + Integer.hashCode(this.component2);
         hash = 31 * hash + Integer.hashCode(this.component3);
         hash = 31 * hash + Integer.hashCode(this.component4);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("Snapshot[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         text.append(", component3=").append((Object) this.component3);
         text.append(", component4=").append((Object) this.component4);
         return text.append(']').toString();
      }

      public Snapshot(String component1, int component2, int component3, int component4) {
         if (component1 == null) {
            component1 = "";
         }

         int var5 = Math.max(0, component4);
         this.component1 = component1;
         this.component2 = component2;
         this.component3 = component3;
         this.component4 = var5;
      }

      public boolean A(DispenserSlotTracker.Snapshot var1) {
         boolean var2;
         if (var1 != null && this.component2 == var1.component2 && this.component3 == var1.component3 && this.component1.equals(var1.component1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public boolean B(DispenserSlotTracker.Snapshot var1) {
         boolean var2;
         if (var1 != null && this.component2 == var1.component2 && this.component3 == var1.component3) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   public static final class Snapshot2 {
      private final String component1;
      private final String component2;
      private final int component3;

      public Snapshot2(String component1, String component2, int component3) {
         this.component1 = component1;
         this.component2 = component2;
         this.component3 = component3;
      }

      public String component1() { return this.component1; }

      public String component2() { return this.component2; }

      public int component3() { return this.component3; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != Snapshot2.class) return false;
         Snapshot2 other = (Snapshot2) candidate;
         return java.util.Objects.equals(this.component1, other.component1)
            && java.util.Objects.equals(this.component2, other.component2)
            && this.component3 == other.component3;
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.component1);
         hash = 31 * hash + java.util.Objects.hashCode(this.component2);
         hash = 31 * hash + Integer.hashCode(this.component3);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("Snapshot2[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         text.append(", component3=").append((Object) this.component3);
         return text.append(']').toString();
      }

   }

   public static final class Snapshot3 {
      private final int component1;
      private final int component2;

      public int component1() { return this.component1; }

      public int component2() { return this.component2; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != Snapshot3.class) return false;
         Snapshot3 other = (Snapshot3) candidate;
         return this.component1 == other.component1
            && this.component2 == other.component2;
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + Integer.hashCode(this.component1);
         hash = 31 * hash + Integer.hashCode(this.component2);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("Snapshot3[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         return text.append(']').toString();
      }

      public Snapshot3(int component1, int component2) {
         int var3 = Math.max(0, component2);
         this.component1 = component1;
         this.component2 = var3;
      }

      public static DispenserSlotTracker.Snapshot3 C() {
         return new DispenserSlotTracker.Snapshot3(-1, 0);
      }

      public int A(int var1) {
         int var2;
         if (this.component1 == var1) {
            var2 = this.component2;
         } else {
            var2 = 0;
         }

         return var2;
      }
   }

   public static final class Snapshot4 {
      private final String component1;
      private final int component2;
      private final int component3;

      public Snapshot4(String component1, int component2, int component3) {
         this.component1 = component1;
         this.component2 = component2;
         this.component3 = component3;
      }

      public String component1() { return this.component1; }

      public int component2() { return this.component2; }

      public int component3() { return this.component3; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != Snapshot4.class) return false;
         Snapshot4 other = (Snapshot4) candidate;
         return java.util.Objects.equals(this.component1, other.component1)
            && this.component2 == other.component2
            && this.component3 == other.component3;
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.component1);
         hash = 31 * hash + Integer.hashCode(this.component2);
         hash = 31 * hash + Integer.hashCode(this.component3);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("Snapshot4[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         text.append(", component3=").append((Object) this.component3);
         return text.append(']').toString();
      }

      public boolean A() {
         boolean var1;
         if (this.component2 > 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   public static final class State {
      private long A;
      private Long C;
      private long D = -1L;
      private DispenserSlotTracker.Snapshot B;

      public long E() {
         long var1 = this.A + 1L;
         this.A = var1;
         this.C = var1;
         return var1;
      }

      public Long D() {
         return this.C;
      }

      public void C() {
         this.C = null;
      }

      public boolean A(long var1, DispenserSlotTracker.Snapshot var3) {
         if (var3 == null) {
            return false;
         }

         if (var1 >= 0L) {
            if (var1 == this.D) {
               this.A(var1);
               return false;
            } else {
               this.D = var1;
               this.B = var3;
               this.A(var1);
               return true;
            }
         } else {
            if (this.B != null && this.B.B(var3)) {
               return false;
            }

            this.D = -1L;
            this.B = var3;
            return true;
         }
      }

      public DispenserSlotTracker.Snapshot A() {
         return this.B;
      }

      public void B() {
         this.A = 0L;
         this.C = null;
         this.D = -1L;
         this.B = null;
      }

      private void A(long var1) {
         if (this.C != null && this.C == var1) {
            this.C = null;
         }
      }
   }
}
