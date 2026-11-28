package dev.nova.client.overlay;
import net.minecraft.client.util.Window;

import dev.nova.client.module.rigging.BlackjackRig;
import dev.nova.client.network.NetworkGuard;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BiFunction;
import java.util.random.RandomGenerator;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.InputUtil;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.Generic3x3ContainerScreenHandler;
import net.minecraft.screen.slot.Slot;

public final class PaperAndBlackjackOverlay {
   private static final int I = 10;
   private static final int g = 20;
   private static final int[] L;
   private static final List<Integer> Y;
   private static final List<Integer> i;
   private static final Deque<Integer> C;
   private static final Deque<Integer> T;
   private static final Deque<PaperAndBlackjackOverlay.State> h;
   private static final Map<Integer, Integer> V;
   private static final Map<Integer, PaperAndBlackjackOverlay.State2> E;
   private static final Map<Integer, Integer> a;
   private static final Map<Integer, Integer> R;
   private static final Map<Field, Integer> d;
   private static boolean K;
   private static boolean B;
   private static boolean F;
   private static boolean H;
   private static boolean A;
   private static boolean f;
   private static boolean M;
   private static boolean Q;
   private static boolean e;
   private static int O;
   private static int b = -1;
   private static int X;
   private static int recoveredState;
   private static int Z;
   private static int G = -1;
   private static int S;
   private static int c;
   private static int P;
   private static int N;
   private static int U;
   private static Object J;
   private static int D = -1;
   private static long W = -1L;

   private PaperAndBlackjackOverlay() {
   }

   public static void B(Object var0) {
      E(var0);
   }

   public static void A() {
      N = 20;
   }

   public static void C() {
      U = 20;
   }

   public static String G(Object var0) {
      E(var0);
      return !K ? "" : F();
   }

   private static String F() {
      String var0;
      if (Y.isEmpty()) {
         var0 = "-";
      } else {
         var0 = String.valueOf(B(Y));
      }

      String var1;
      if (i.isEmpty()) {
         var1 = "-";
      } else {
         var1 = String.valueOf(B(i));
      }

      if (H) {
         return "P " + var0 + " | D " + var1;
      }

      boolean var3;
      if (O < 3) {
         if (O != 1) {
            var3 = true;
         } else {
            var3 = false;
         }
      } else if (!F) {
         var3 = true;
      } else {
         var3 = false;
      }

      String var4;
      if (var3) {
         String var2;
         if (e) {
            var2 = "[P>] ";
         } else if (M) {
            var2 = "[P+] ";
         } else {
            var2 = "[P] ";
         }

         var4 = var2 + var0 + " | D " + var1;
      } else {
         var4 = "P " + var0 + " | [D] " + var1;
      }

      return var4;
   }

   private static void E(Object var0) {
      boolean var1 = F(var0);
      MinecraftClient var2 = MinecraftClient.getInstance();
      BlackjackRig var3 = BlackjackRig.R();
      if (var1 && var2 != null && var3 != null) {
         B();
         P++;
         if (N > 0) {
            N--;
         }

         if (U > 0) {
            U--;
         }

         if (!K) {
            K = true;
            A(true);
            V.putAll(A(var3));
            W = B(var3, "forcedDealSequence");
         }

         Map var4 = A(var2);
         int var5 = A(var4);
         if (var4 != null) {
            if (G >= 0) {
               Iterator var38 = var4.entrySet().iterator();

               label92:
               while (true) {
                  boolean var8 = var38.hasNext();
                  if (!var8) {
                     Iterator var39 = a.entrySet().iterator();

                     while (true) {
                        boolean var9 = var39.hasNext();
                        if (!var9) {
                           break label92;
                        }

                        Object var10 = var39.next();
                        Object var11 = ((Entry)var10).getValue();
                        int var12 = (Integer)var11;
                        Object var32 = ((Entry)var10).getKey();
                        Integer var35 = 0;
                        Object var23 = var4.getOrDefault(var32, var35);
                        int var24 = (Integer)var23;
                        int var7 = var12 - var24;
                        if (var7 > 0) {
                           Map var13 = R;
                           Object var25 = ((Entry)var10).getKey();
                           Integer var33 = var7;
                           BiFunction<Integer,Integer,Integer> var36 = Integer::sum;
                           Object var14 = var13.merge((Integer)var25, var33, var36);
                           int var15 = S;
                           int var16 = var15 + var7;
                           S = var16;
                           Object var26 = ((Entry)var10).getKey();
                           int var27 = (Integer)var26;
                           B(var0, var27);
                        }
                     }
                  }

                  Object var18 = var38.next();
                  Object var19 = ((Entry)var18).getValue();
                  int var20 = (Integer)var19;
                  Map var28 = a;
                  Object var34 = ((Entry)var18).getKey();
                  Integer var37 = 0;
                  Object var29 = var28.getOrDefault(var34, var37);
                  int var30 = (Integer)var29;
                  if (var20 > var30) {
                     Map var21 = E;
                     Object var31 = ((Entry)var18).getKey();
                     Object var22 = var21.remove(var31);
                  }
               }
            }

            if (S > 0) {
               c = 20;
            }

            G = var5;
            a.clear();
            a.putAll(var4);
            if (!f) {
               recoveredState = Math.max(recoveredState, var5);
            } else if (recoveredState > 0 && var5 >= recoveredState) {
               int var17 = Z + 1;
               Z = var17;
               if (var17 >= 10) {
                  A(true);
                  V.putAll(A(var3));
                  W = B(var3, "forcedDealSequence");
                  return;
               }
            } else {
               Z = 0;
            }
         } else {
            G = -1;
            a.clear();
         }

         G();
         A(var0, var3);
         H(var0);
         B(var0, var3);
         boolean var6 = A(var2, 74);
         if (B(var2) && var6 && !B) {
            C(var0);
         }

         B = var6;
         A(var0, var3, var2);
      } else {
         if (K) {
            A(false);
         }

         K = false;
         B = false;
         D();
      }
   }

   private static void A(boolean var0) {
      Y.clear();
      i.clear();
      V.clear();
      O = 0;
      F = false;
      H = false;
      A = false;
      f = false;
      M = false;
      Q = false;
      e = false;
      C.clear();
      T.clear();
      b = -1;
      X = 0;
      Z = 0;
      G = -1;
      S = 0;
      c = 0;
      h.clear();
      E.clear();
      a.clear();
      R.clear();
      P = 0;
      J = null;
      D = -1;
      W = -1L;
      N = 0;
      U = 0;
      if (!var0) {
         recoveredState = 0;
      }
   }

   private static void A(Object var0, BlackjackRig var1) {
      Map var2 = A(var1);
      Iterator var3 = V.entrySet().iterator();

      while (true) {
         boolean var8 = var3.hasNext();
         if (!var8) {
            Iterator var31 = var2.entrySet().iterator();

            while (true) {
               boolean var14 = var31.hasNext();
               if (!var14) {
                  V.clear();
                  V.putAll(var2);
                  return;
               }

               Object var15 = var31.next();
               Object var16 = ((Entry)var15).getKey();
               int var32 = (Integer)var16;
               Object var17 = ((Entry)var15).getValue();
               int var18 = (Integer)var17;
               Map var24 = V;
               Integer var28 = var32;
               Integer var30 = 0;
               Object var25 = var24.getOrDefault(var28, var30);
               int var26 = (Integer)var25;
               int var5 = var18 - var26;

               for (int var6 = 0; var6 < var5; var6++) {
                  int var19 = N;
                  if (var19 <= 0) {
                     int var7 = A(var1, var32);
                     if (var7 >= 1) {
                        int var20 = O;
                        if (var20 >= 3) {
                           boolean var21 = A;
                           if (var21) {
                              continue;
                           }
                        }

                        A(var32, var7);
                     }
                  }
               }
            }
         }

         Object var9 = var3.next();
         Object var10 = ((Entry)var9).getValue();
         int var11 = (Integer)var10;
         Object var27 = ((Entry)var9).getKey();
         Integer var29 = 0;
         Object var22 = var2.getOrDefault(var27, var29);
         int var23 = (Integer)var22;
         int var4 = var11 - var23;
         if (var4 > 0) {
            Object var12 = ((Entry)var9).getKey();
            int var13 = (Integer)var12;
            B(var13, var4);
         }
      }
   }

   private static void H(Object var0) {
      Iterator var2 = h.iterator();

      while (true) {
         boolean var3 = var2.hasNext();
         if (!var3) {
            return;
         }

         Object var4 = var2.next();
         int var5 = ((PaperAndBlackjackOverlay.State)var4).B;
         int var1 = P;
         if (var5 <= var1) {
            var2.remove();
            int var6 = ((PaperAndBlackjackOverlay.State)var4).D;
            C(var0, var6);
         }
      }
   }

   private static void A(int var0, int var1) {
      Object var2 = E.get(var0);
      if ((PaperAndBlackjackOverlay.State2)var2 != null && ((PaperAndBlackjackOverlay.State2)var2).A >= P && ((PaperAndBlackjackOverlay.State2)var2).B > 0) {
         int var5 = ((PaperAndBlackjackOverlay.State2)var2).B - 1;
         ((PaperAndBlackjackOverlay.State2)var2).B = var5;
         if (var5 == 0) {
            Object var3 = E.remove(var0);
         }
      } else {
         Deque var4 = h;
         PaperAndBlackjackOverlay.State var6 = new PaperAndBlackjackOverlay.State(var0, var1, P + 20, P + 20);
         var4.addLast(var6);
      }
   }

   private static void B(Object var0, int var1) {
      int var2 = R.getOrDefault(var1, 0);
      if (var2 > 0) {
         int var3 = A(BlackjackRig.R(), var1);
         if (var3 >= 1) {
            for (int var4 = 0; var4 < var2; var4++) {
               C(var0, var3);
            }

            Map var5 = E;
            Integer var8 = var1;
            PaperAndBlackjackOverlay.State2 var9 = new PaperAndBlackjackOverlay.State2(var2, P + 20);
            Object var6 = var5.put(var8, var9);
            Object var7 = R.remove(var1);
            S = Math.max(0, S - var2);
         }
      }
   }

   private static void B(int var0, int var1) {
      Iterator var2 = h.iterator();

      while (true) {
         boolean var3 = var2.hasNext();
         if (!var3 || var1 <= 0) {
            if (var1 > 0) {
               Object var6 = E.get(var0);
               if ((PaperAndBlackjackOverlay.State2)var6 != null && ((PaperAndBlackjackOverlay.State2)var6).A >= P) {
                  ((PaperAndBlackjackOverlay.State2)var6).B += var1;
                  ((PaperAndBlackjackOverlay.State2)var6).A = P + 20;
               } else {
                  Map var7 = E;
                  Integer var9 = var0;
                  PaperAndBlackjackOverlay.State2 var10 = new PaperAndBlackjackOverlay.State2(var1, P + 20);
                  Object var8 = var7.put(var9, var10);
               }
            }

            return;
         }

         Object var4 = var2.next();
         int var5 = ((PaperAndBlackjackOverlay.State)var4).C;
         if (var5 == var0) {
            var2.remove();
            var1 += -1;
         }
      }
   }

   private static void B(Object var0, BlackjackRig var1) {
      long var2 = B(var1, "forcedDealSequence");
      if (var2 >= 0L && var2 != W) {
         W = var2;
         int var4 = D(var1, "lastForcedDealValue");
         if (var4 >= 1 && var4 <= 10 && O >= 3 && A && !H) {
            C(var0, var4);
         }
      }
   }

   private static void G() {
      while (true) {
         Deque var0 = h;
         boolean var2 = var0.isEmpty();
         if (!var2) {
            Deque var3 = h;
            Object var4 = var3.peekFirst();
            int var5 = ((PaperAndBlackjackOverlay.State)var4).A;
            int var1 = P;
            if (var5 < var1) {
               Deque var6 = h;
               Object var7 = var6.removeFirst();
               continue;
            }
         }

         boolean var8 = E.entrySet().removeIf(var0x -> {
            boolean var1x;
            if (var0x.getValue().A < P) {
               var1x = true;
            } else {
               var1x = false;
            }

            return var1x;
         });
         if (S > 0) {
            int var9 = c - 1;
            c = var9;
            if (var9 <= 0) {
               S = 0;
               c = 0;
               R.clear();
            }
         }

         return;
      }
   }

   private static void C(Object var0, int var1) {
      if (!H) {
         A = false;
         f = true;
         O++;
         if (O != 1 && O != 3 && (F || O <= 3)) {
            boolean var3 = i.add(var1);
         } else {
            boolean var4 = Y.add(var1);
         }

         if (O >= 3) {
            if (!F) {
               int var2 = B(Y);
               if (var2 > 21) {
                  E();
               } else if (var2 == 21) {
                  D(var0);
               } else if (e) {
                  I(var0);
               } else if (Q) {
                  K(var0);
               }
            } else {
               J(var0);
            }
         }
      }
   }

   private static boolean B(List<Integer> var0, List<Integer> var1) {
      int var2 = B(var0);
      if (var2 > 21) {
         return true;
      }

      int var3 = B(var1);
      return var3 >= 17 && var3 <= 21 && !C(var1) && (var2 != 21 ? var3 > var2 : var3 == 21);
   }

   private static void C(Object var0) {
      if (O >= 3 && !H && !F) {
         b = -1;
         A = false;
         Q = false;
         M = false;
         e = true;
         D(var0);
      }
   }

   private static void A(Object var0) {
      if (O >= 3 && !H && !F) {
         b = -1;
         A = false;
         Q = false;
         M = false;
         e = true;
         D(var0);
      }
   }

   private static void I(Object var0) {
      F = true;
      e = false;
      M = false;
      Q = false;
      T.clear();
      A = false;
      if (C.isEmpty() && C(i)) {
         boolean var1 = C.addAll(B(i, ThreadLocalRandom.current()));
      }

      J(var0);
   }

   private static void D(Object var0) {
      List var1 = Y;
      List var2 = i;
      ArrayList var3 = new ArrayList<>(C);
      if (!A(var1, var2, var3)) {
         List var4 = A(Y, i, ThreadLocalRandom.current());
         if (var4 == null) {
            F = false;
            e = true;
            M = true;
            Q = true;
            T.clear();
            boolean var5 = T.addAll(A(Y, ThreadLocalRandom.current()));
            A = false;
            K(var0);
            return;
         }

         C.clear();
         boolean var6 = C.addAll(var4);
      }

      F = true;
      e = false;
      M = false;
      Q = false;
      T.clear();
      A = false;
      J(var0);
   }

   private static void J(Object var0) {
      if (B(i) <= 21 && C(i)) {
         if (C.isEmpty()) {
            boolean var1 = C.addAll(B(i, ThreadLocalRandom.current()));
         }

         if (C.isEmpty()) {
            E();
         } else {
            D(var0, C.removeFirst());
         }
      } else {
         E();
      }
   }

   private static boolean A(List<Integer> var0, List<Integer> var1) {
      int var2 = B(var0);
      int var3 = B(var1);
      return var2 <= 21 && var3 <= 21 ? C(var1) : false;
   }

   private static boolean C(List<Integer> var0) {
      int var1 = B(var0);
      boolean var2;
      if (var1 >= 17 && (var1 != 17 || !A(var0))) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private static int A(RandomGenerator var0) {
      return L[var0.nextInt(L.length)];
   }

   private static List<Integer> B(List<Integer> var0, RandomGenerator var1) {
      ArrayList var2 = new ArrayList(var0);
      ArrayList var3 = new ArrayList();

      while (true) {
         int var5 = B(var2);
         if (var5 > 21) {
            break;
         }

         boolean var6 = C(var2);
         if (!var6) {
            break;
         }

         int var4 = A(var1);
         Integer var9 = var4;
         boolean var7 = var2.add(var9);
         Integer var10 = var4;
         boolean var8 = var3.add(var10);
      }

      return var3;
   }

   private static boolean A(List<Integer> var0, List<Integer> var1, List<Integer> var2) {
      ArrayList var3 = new ArrayList(var1);
      boolean var4 = var3.addAll(var2);
      return B(var0, var3);
   }

   private static List<Integer> A(List<Integer> var0, List<Integer> var1, RandomGenerator var2) {
      ArrayList var3 = new ArrayList(var1);
      ArrayList var4 = new ArrayList();
      ArrayList var5;
      if (A(var0, var3, var4, var2.nextInt(L.length), 0)) {
         var5 = var4;
      } else {
         var5 = null;
      }

      return var5;
   }

   private static boolean A(List<Integer> var0, List<Integer> var1, List<Integer> var2, int var3, int var4) {
      if (!C(var1)) {
         return B(var0, var1);
      }

      if (B(var1) <= 21 && var4 < 8) {
         boolean[] var5 = new boolean[11];
         int var6 = 0;

         while (true) {
            int[] var20 = L;
            if (var6 >= var20.length) {
               return false;
            }

            int[] var8 = L;
            int var21 = var3 + var6;
            int[] var31 = L;
            int var22 = var21 % var31.length;
            int var9 = var8[var22];
            int var7 = var9;
            int var23 = var7;
            boolean var10 = var5[var23];
            if (!var10) {
               int var11 = var7;
               boolean var12 = A(var11);
               if (var12) {
                  int var24 = var7;
                  Integer var25 = var24;
                  boolean var13 = var2.contains(var25);
                  if (!var13) {
                     int var26 = var7;
                     var5[var26] = true;
                     int var27 = var7;
                     Integer var28 = var27;
                     boolean var14 = var1.add(var28);
                     int var29 = var7;
                     Integer var30 = var29;
                     boolean var15 = var2.add(var30);
                     int var16 = B(var1);
                     if (var16 <= 21) {
                        int var32 = var3 + var6;
                        int var33 = var32 + 1;
                        int var34 = var4 + 1;
                        boolean var17 = A(var0, var1, var2, var33, var34);
                        if (var17) {
                           return true;
                        }
                     }

                     Object var18 = var2.removeLast();
                     Object var19 = var1.removeLast();
                  }
               }
            }

            var6++;
         }
      } else {
         return false;
      }
   }

   private static List<Integer> A(List<Integer> var0, RandomGenerator var1) {
      ArrayList var2 = new ArrayList(var0);
      ArrayList var3 = new ArrayList();

      while (true) {
         int var5 = B(var2);
         if (var5 > 21) {
            return var3;
         }

         int var4 = A(var1);
         Integer var8 = var4;
         boolean var6 = var2.add(var8);
         Integer var9 = var4;
         boolean var7 = var3.add(var9);
      }
   }

   private static void K(Object var0) {
      Q = false;
      M = false;
      A = false;
      E();
   }

   private static void E() {
      H = true;
      A = false;
      M = false;
      Q = false;
      e = false;
      C.clear();
      T.clear();
      b = -1;
      X = 0;
   }

   private static void D(Object var0, int var1) {
      b = var1;
      X = 0;
      A = true;
   }

   private static void A(Object var0, BlackjackRig var1, MinecraftClient var2) {
      if (b >= 1 && var0 != null && var1 != null && var2 != null) {
         if (var1.E() == -1) {
            int var3 = b;
            b = -1;
            X = 0;

            try {
               Class var5 = var0.getClass();
               Class[] var8 = new Class[]{int.class};
               Method var4 = dev.nova.client.loader.MappedReflection.getMethod(var5, "queueForce", var8);
               Object[] var9 = new Object[]{var3};
               Object var6 = NetworkGuard.invoke(var4, var0, var9);
            } catch (Throwable var10) {
               A = false;
               if (!F) {
                  Q = false;
                  M = false;
                  D(var0);
               } else {
                  E();
               }
            }
         }
      }
   }

   private static boolean B(BlackjackRig var0) {
      return A(var0, "activeManualForce");
   }

   private static boolean C(BlackjackRig var0) {
      return A(var0, "activeManualInTransit");
   }

   private static boolean A(BlackjackRig var0, String var1) {
      try {
         Field var2 = dev.nova.client.loader.MappedReflection.getDeclaredField(BlackjackRig.class, var1);
         var2.setAccessible(true);
         return var2.getBoolean(var0);
      } catch (Throwable var5) {
         return false;
      }
   }

   private static boolean A(BlackjackRig var0, MinecraftClient var1) {
      if (var1.player == null) {
         return false;
      }

      Object var3;
      try {
         Field var2 = dev.nova.client.loader.MappedReflection.getDeclaredField(BlackjackRig.class, "activeManualStack");
         var2.setAccessible(true);
         var3 = var2.get(var0);
         if (var3 == null) {
            return false;
         }
      } catch (Throwable var18) {
         return true;
      }

      int var4;
      int var5;
      try {
         var4 = var1.player.getInventory().size();
         var5 = 0;
      } catch (Throwable var15) {
         return true;
      }

      while (true) {
         label94: {
            try {
               if (var5 < var4) {
                  ClientPlayerEntity var8 = var1.player;
                  PlayerInventory var9 = var8.getInventory();
                  ItemStack var10 = var9.getStack(var5);
                  if (var10 != var3) {
                     break label94;
                  }

                  return true;
               }
            } catch (Throwable var17) {
               return true;
            }

            boolean var7;
            label70: {
               label69: {
                  try {
                     if (var1.player.getOffHandStack() != var3
                        && (var1.player.currentScreenHandler == null || var1.player.currentScreenHandler.getCursorStack() != var3)) {
                        break label69;
                     }
                  } catch (Throwable var16) {
                     return true;
                  }

                  try {
                     var7 = true;
                     break label70;
                  } catch (Throwable var13) {
                     return true;
                  }
               }

               try {
                  var7 = false;
               } catch (Throwable var12) {
                  return true;
               }
            }

            try {
               return var7;
            } catch (Throwable var11) {
               return true;
            }
         }

         try {
            var5++;
         } catch (Throwable var14) {
            return true;
         }
      }
   }

   private static int B(List<Integer> var0) {
      int var1 = 0;
      int var2 = 0;
      Iterator var3 = var0.iterator();

      while (true) {
         boolean var5 = var3.hasNext();
         if (!var5) {
            while (var1 > 21) {
               int var8 = var2 + -1;
               if (var2 <= 0) {
                  break;
               }

               var1 += -10;
               var2 = var8;
            }

            return var1;
         }

         Object var6 = var3.next();
         int var4 = (Integer)var6;
         if (var4 == 1) {
            var1 += 11;
            var2++;
         } else {
            int var7 = var1 + var4;
            var1 = var7;
         }
      }
   }

   private static boolean C(int var0) {
      ArrayList var1 = new ArrayList<>(Y);
      boolean var2 = var1.add(var0);
      boolean var3;
      if (B(var1) > 21) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private static boolean A(List<Integer> var0) {
      int var1 = 0;
      boolean var2 = false;
      Iterator var3 = var0.iterator();

      while (true) {
         boolean var5 = var3.hasNext();
         if (!var5) {
            boolean var8;
            if (var2 && var1 + 10 <= 21) {
               var8 = true;
            } else {
               var8 = false;
            }

            return var8;
         }

         Object var6 = var3.next();
         int var4 = (Integer)var6;
         if (var4 == 1) {
            var1++;
            var2 = true;
         } else {
            int var7 = var1 + var4;
            var1 = var7;
         }
      }
   }

   private static int A(BlackjackRig var0, int var1) {
      if (var0.D(1) == var1) {
         return 1;
      }

      if (var0.D(3) == var1) {
         return 3;
      }

      if (var0.D(4) == var1) {
         return 4;
      }

      if (var0.D(5) == var1) {
         return 5;
      }

      if (var0.D(6) == var1) {
         return 6;
      }

      if (var0.D(7) == var1) {
         return 7;
      }

      if (var0.D(8) == var1) {
         return 8;
      }

      if (var0.D(9) == var1) {
         return 9;
      }

      if (var0.D(10) == var1) {
         return 10;
      }

      switch (var1) {
         case 5471574:
            var0.D(10, 5471574);
            var0.D(3, 7236806);
            var0.D(4, 7239512);
            var0.D(5, 7277497);
            var0.D(6, 7930044);
            var0.D(7, 7936417);
            var0.D(8, 8167080);
            var0.D(9, 8299547);
            var0.D(1, 8418249);
            return 10;
         case 7236806:
            var0.D(10, 5471574);
            var0.D(3, 7236806);
            var0.D(4, 7239512);
            var0.D(5, 7277497);
            var0.D(6, 7930044);
            var0.D(7, 7936417);
            var0.D(8, 8167080);
            var0.D(9, 8299547);
            var0.D(1, 8418249);
            return 3;
         case 7239512:
            var0.D(10, 5471574);
            var0.D(3, 7236806);
            var0.D(4, 7239512);
            var0.D(5, 7277497);
            var0.D(6, 7930044);
            var0.D(7, 7936417);
            var0.D(8, 8167080);
            var0.D(9, 8299547);
            var0.D(1, 8418249);
            return 4;
         case 7277497:
            var0.D(10, 5471574);
            var0.D(3, 7236806);
            var0.D(4, 7239512);
            var0.D(5, 7277497);
            var0.D(6, 7930044);
            var0.D(7, 7936417);
            var0.D(8, 8167080);
            var0.D(9, 8299547);
            var0.D(1, 8418249);
            return 5;
         case 7930044:
            var0.D(10, 5471574);
            var0.D(3, 7236806);
            var0.D(4, 7239512);
            var0.D(5, 7277497);
            var0.D(6, 7930044);
            var0.D(7, 7936417);
            var0.D(8, 8167080);
            var0.D(9, 8299547);
            var0.D(1, 8418249);
            return 6;
         case 7936417:
            var0.D(10, 5471574);
            var0.D(3, 7236806);
            var0.D(4, 7239512);
            var0.D(5, 7277497);
            var0.D(6, 7930044);
            var0.D(7, 7936417);
            var0.D(8, 8167080);
            var0.D(9, 8299547);
            var0.D(1, 8418249);
            return 7;
         case 8167080:
            var0.D(10, 5471574);
            var0.D(3, 7236806);
            var0.D(4, 7239512);
            var0.D(5, 7277497);
            var0.D(6, 7930044);
            var0.D(7, 7936417);
            var0.D(8, 8167080);
            var0.D(9, 8299547);
            var0.D(1, 8418249);
            return 8;
         case 8299547:
            var0.D(10, 5471574);
            var0.D(3, 7236806);
            var0.D(4, 7239512);
            var0.D(5, 7277497);
            var0.D(6, 7930044);
            var0.D(7, 7936417);
            var0.D(8, 8167080);
            var0.D(9, 8299547);
            var0.D(1, 8418249);
            return 9;
         case 8418249:
            var0.D(10, 5471574);
            var0.D(3, 7236806);
            var0.D(4, 7239512);
            var0.D(5, 7277497);
            var0.D(6, 7930044);
            var0.D(7, 7936417);
            var0.D(8, 8167080);
            var0.D(9, 8299547);
            var0.D(1, 8418249);
            return 1;
         default:
            return -1;
      }
   }

   private static Map<Integer, Integer> A(BlackjackRig var0) {
      HashMap var1 = new HashMap();

      Iterator var4;
      try {
         Field var2 = dev.nova.client.loader.MappedReflection.getDeclaredField(BlackjackRig.class, "activeCardMapCounts");
         var2.setAccessible(true);
         Object var3 = var2.get(var0);
         if (!(var3 instanceof Map)) {
            return var1;
         }

         var4 = ((Map)var3).entrySet().iterator();
      } catch (Throwable var12) {
         return var1;
      }

      while (true) {
         try {
            boolean var6 = var4.hasNext();
            if (!var6) {
               break;
            }

            Object var7 = var4.next();
            Object var5 = ((Entry)var7).getKey();
            if (var5 instanceof Integer) {
               Object var11 = ((Entry)var7).getValue();
               if (var11 instanceof Integer) {
                  int var8 = (Integer)var11;
                  if (var8 > 0) {
                     Object var9 = var1.put((Integer)var5, (Integer)var11);
                  }
               }
            }
         } catch (Throwable var13) {
            break;
         }
      }

      return var1;
   }

    private static int C(BlackjackRig blackjackRig, String string) {
        try {
            Field field = dev.nova.client.loader.MappedReflection.getDeclaredField(BlackjackRig.class, "activeManualForce");
            Field field2 = dev.nova.client.loader.MappedReflection.getDeclaredField(BlackjackRig.class, string);
            field.setAccessible(true);
            field2.setAccessible(true);
            int n = field.getBoolean(blackjackRig) ? field2.getInt(blackjackRig) : -1;
            return n;
        }
        catch (Throwable throwable) {
            return -1;
        }
    }

   private static int D(BlackjackRig var0, String var1) {
      try {
         Field var2 = dev.nova.client.loader.MappedReflection.getDeclaredField(BlackjackRig.class, var1);
         var2.setAccessible(true);
         return var2.getInt(var0);
      } catch (Throwable var5) {
         return -1;
      }
   }

   private static long B(BlackjackRig var0, String var1) {
      try {
         Field var2 = dev.nova.client.loader.MappedReflection.getDeclaredField(BlackjackRig.class, var1);
         var2.setAccessible(true);
         return var2.getLong(var0);
      } catch (Throwable var6) {
         return -1L;
      }
   }

   private static boolean F(Object var0) {
      try {
         return dev.nova.client.loader.MappedReflection.getField(var0.getClass(), "enabled").getBoolean(var0);
      } catch (Throwable var3) {
         return false;
      }
   }

   private static boolean A(MinecraftClient var0, int var1) {
      try {
         return InputUtil.isKeyPressed(var0.getWindow(), var1);
      } catch (Throwable var4) {
         return false;
      }
   }

   private static boolean B(MinecraftClient var0) {
      boolean var1;
      if (var0 != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static Map<Integer, Integer> A(MinecraftClient var0) {
      if (var0.player != null && var0.player.currentScreenHandler != null) {
         if (!(var0.player.currentScreenHandler instanceof Generic3x3ContainerScreenHandler)) {
            return null;
         }

         HashMap var2 = new HashMap();
         boolean var3 = false;
         Iterator var4 = var0.player.currentScreenHandler.slots.iterator();

         while (true) {
            boolean var6 = var4.hasNext();
            if (!var6) {
               HashMap var14;
               if (var3) {
                  var14 = var2;
               } else {
                  var14 = null;
               }

               return var14;
            }

            Object var7 = var4.next();
            if ((Slot)var7 != null) {
               Inventory var8 = ((Slot)var7).inventory;
               if (!(var8 instanceof PlayerInventory)) {
                  var3 = true;
                  ItemStack var5 = ((Slot)var7).getStack();
                  if (var5 != null) {
                     boolean var9 = var5.isEmpty();
                     if (!var9) {
                        Item var15 = Items.FILLED_MAP;
                        boolean var10 = var5.isOf(var15);
                        if (var10) {
                           ComponentMap var11 = var5.getComponents();
                           ComponentType var16 = DataComponentTypes.MAP_ID;
                           Object var12 = var11.get(var16);
                           if ((MapIdComponent)var12 != null) {
                              int var17 = ((MapIdComponent)var12).id();
                              Integer var18 = var17;
                              int var19 = var5.getCount();
                              Integer var20 = var19;
                              BiFunction<Integer,Integer,Integer> var1 = Integer::sum;
                              Object var13 = var2.merge(var18, var20, var1);
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         return null;
      }
   }

   private static int A(Map<Integer, Integer> var0) {
      if (var0 == null) {
         return -1;
      }

      int var1 = 0;
      Iterator var2 = var0.values().iterator();

      while (true) {
         boolean var4 = var2.hasNext();
         if (!var4) {
            return var1;
         }

         Object var5 = var2.next();
         int var3 = (Integer)var5;
         int var7 = Math.max(0, var3);
         int var6 = var1 + var7;
         var1 = var6;
      }
   }

   private static void A(Map<Integer, Integer> var0, int var1, int var2) {
      int var3 = var0.getOrDefault(var1, 0) - var2;
      if (var3 > 0) {
         Object var5 = var0.put(var1, var3);
      } else {
         Object var4 = var0.remove(var1);
      }
   }

   private static void B() {
      if (d.isEmpty()) {
         Class var0;
         Object var1;
         try {
            var0 = dev.nova.client.loader.MappedReflection.forName("dev.nova.client.core.CasinoRiggerClient");
            var1 = NetworkGuard.invoke(dev.nova.client.loader.MappedReflection.getMethod(var0, "getInstance"), null, new Object[0]);
            if (var1 == null) {
               return;
            }
         } catch (Throwable var25) {
            d.clear();
            return;
         }

         Field[] var2;
         int var3;
         try {
            var2 = var0.getDeclaredFields();
            var3 = 0;
         } catch (Throwable var22) {
            d.clear();
            return;
         }

         while (true) {
            label69: {
               Field var4;
               try {
                  if (var3 >= var2.length) {
                     break;
                  }

                  Field var6 = var2[var3];
                  var4 = var6;
                  Field var7 = var4;
                  Class var8 = var7.getType();
                  Class var18 = int.class;
                  if (var8 != var18) {
                     break label69;
                  }

                  Field var9 = var4;
                  String var10 = var9.getName();
                  boolean var11 = var10.endsWith("KeyCode");
                  if (!var11) {
                     break label69;
                  }
               } catch (Throwable var24) {
                  d.clear();
                  break;
               }

               try {
                  Field var12 = var4;
                  var12.setAccessible(true);
                  Field var13 = var4;
                  int var5 = var13.getInt(var1);
                  if (var5 == 74) {
                     Map var14 = d;
                     Field var19 = var4;
                     Integer var20 = var5;
                     Object var15 = var14.put(var19, var20);
                     Field var16 = var4;
                     var16.setInt(var1, -1);
                  }
               } catch (Throwable var23) {
                  d.clear();
                  break;
               }
            }

            try {
               var3++;
            } catch (Throwable var21) {
               d.clear();
               break;
            }
         }
      }
   }

   private static void D() {
      if (!d.isEmpty()) {
         label38: {
            Object var0;
            Iterator var1;
            try {
               var0 = NetworkGuard.invoke(dev.nova.client.loader.MappedReflection.getMethod(dev.nova.client.loader.MappedReflection.forName("dev.nova.client.core.CasinoRiggerClient"), "getInstance"), null, new Object[0]);
               if (var0 == null) {
                  break label38;
               }

               var1 = d.entrySet().iterator();
            } catch (Throwable var10) {
               d.clear();
               return;
            }

            while (true) {
               try {
                  boolean var3 = var1.hasNext();
                  if (!var3) {
                     break;
                  }

                  Object var4 = var1.next();
                  Object var5 = ((Entry)var4).getKey();
                  ((Field)var5).setAccessible(true);
                  int var6 = ((Field)var5).getInt(var0);
                  if (var6 == -1) {
                     Object var8 = ((Entry)var4).getValue();
                     int var9 = (Integer)var8;
                     ((Field)var5).setInt(var0, var9);
                  }
               } catch (Throwable var12) {
                  d.clear();
                  return;
               }
            }
         }

         d.clear();
      }
   }

   static {
      int[] var0 = new int[]{1, 3, 4, 5, 6, 7, 8, 9, 10, 10, 10, 10};
      L = var0;
      ArrayList var1 = new ArrayList();
      Y = var1;
      ArrayList var2 = new ArrayList();
      i = var2;
      ArrayDeque var3 = new ArrayDeque();
      C = var3;
      ArrayDeque var4 = new ArrayDeque();
      T = var4;
      ArrayDeque var5 = new ArrayDeque();
      h = var5;
      HashMap var6 = new HashMap();
      V = var6;
      HashMap var7 = new HashMap();
      E = var7;
      HashMap var8 = new HashMap();
      a = var8;
      HashMap var9 = new HashMap();
      R = var9;
      HashMap var10 = new HashMap();
      d = var10;
   }

   public static void A(Object var0, int var1) {
      if (var1 >= 1 && var1 <= 10 && F && O >= 3 && A && !H) {
         C(var0, var1);
      }
   }

   public static boolean A(int var0) {
      return var0 >= 1 && var0 <= 10 && !Y.contains(var0) && !i.contains(var0) && BlackjackRig.R().D(var0) >= 0 && !B(var0);
   }

   private static boolean B(int var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.player != null) {
         BlackjackRig var2 = BlackjackRig.R();
         PlayerInventory var3 = var1.player.getInventory();
         int var4 = 0;

         while (true) {
            int var6 = var3.size();
            if (var4 >= var6) {
               if (!A(var2, var1.player.getOffHandStack(), var0)
                  && (var1.player.currentScreenHandler == null || !A(var2, var1.player.currentScreenHandler.getCursorStack(), var0))) {
                  return false;
               }
               break;
            }

            ItemStack var7 = var3.getStack(var4);
            boolean var5 = A(var2, var7, var0);
            if (var5) {
               break;
            }

            var4++;
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean A(BlackjackRig var0, ItemStack var1, int var2) {
      if (var0 != null && var1 != null && !var1.isEmpty() && var1.isOf(Items.FILLED_MAP)) {
         ComponentType var4 = DataComponentTypes.MAP_ID;
         Object var3 = var1.getComponents().get(var4);
         if ((MapIdComponent)var3 != null && A(var0, ((MapIdComponent)var3).id()) == var2) {
            return true;
         }
      }

      return false;
   }

   private static final class State {
      private final int C;
      private final int D;
      private final int B;
      private final int A;

      private State(int var1, int var2, int var3, int var4) {
         this.C = var1;
         this.D = var2;
         this.B = var3;
         this.A = var4;
      }
   }

   private static final class State2 {
      private int B;
      private int A;

      private State2(int var1, int var2) {
         this.B = var1;
         this.A = var2;
      }
   }
}
