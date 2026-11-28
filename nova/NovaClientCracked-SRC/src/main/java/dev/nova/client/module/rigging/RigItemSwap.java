package dev.nova.client.module.rigging;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public final class RigItemSwap {
   private static final int I = 36;
   private static final double E = 16.0;
   private static final Map<String, RigItemSwap.State3> G;
   private static final Deque<RigItemSwap.State2> C;
   private static final Map<Integer, RigItemSwap.State2> A;
   private static final Deque<RigItemSwap.State4> B;
   private static final DispenserSlotTracker.State H;
   private static RigItemSwap.State F;
   private static Map<String, DispenserSlotTracker.Snapshot3> D;

   private RigItemSwap() {
   }

   public static synchronized void A() {
      G.clear();
      C.clear();
      A.clear();
      B.clear();
      H.B();
      F = null;
      D = null;
   }

   public static synchronized void C() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0 != null && var0.player != null) {
         B(var0);
         D = C(var0);
      }
   }

   public static synchronized boolean B(ItemStack var0) {
      boolean var1;
      if (A(MinecraftClient.getInstance(), var0) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static synchronized void A(int var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var0 >= 1 && var0 <= 10 && var1 != null && var1.player != null) {
         RigItemSwap.State var2 = new RigItemSwap.State(H.E(), var0, C(var1), A(var1));
         F = var2;
      } else {
         F = null;
         H.C();
      }
   }

   public static synchronized void B() {
      F = null;
      H.C();
   }

   public static synchronized void B(MapIdComponent var0) {
      if (var0 != null) {
         int var1 = var0.id();
         boolean var2 = G.entrySet().removeIf(var1x -> {
            boolean var2x;
            if (var1x.getValue() != null && var1x.getValue().B == var1) {
               var2x = true;
            } else {
               var2x = false;
            }

            return var2x;
         });
         boolean var3 = B.removeIf(var1x -> {
            boolean var2x;
            if (var1x.C == var1) {
               var2x = true;
            } else {
               var2x = false;
            }

            return var2x;
         });
         F = null;
         H.C();
         D = C(MinecraftClient.getInstance());
      }
   }

   public static synchronized void A(String var0, ItemStack var1, MapIdComponent var2, int var3) {
      if (var0 != null && var1 != null && !var1.isEmpty() && var2 != null && var3 >= 1 && var3 <= 10) {
         RigItemSwap.State var5;
         if (F != null && F.F == var3) {
            var5 = F;
         } else {
            var5 = null;
         }

         long var6;
         if (var5 == null) {
            var6 = -1L;
         } else {
            var6 = var5.E;
         }

         boolean var4 = H.A(var6, A(var0, var2.id(), var3, Math.max(1, var1.getCount())));
         if (var5 != null) {
            F = null;
         }

         if (var4) {
            A(var0, var2.id(), var3);
            A(G.get(var0), Math.max(1, var1.getCount()));
            D = C(MinecraftClient.getInstance());
         }
      }
   }

   public static synchronized void A(String var0, ItemStack var1, MapIdComponent var2, int var3, boolean var4) {
      if (!var4) {
         A(var0, var1, var2, var3);
      } else if (var0 != null && var1 != null && !var1.isEmpty() && var2 != null && var3 >= 1 && var3 <= 10) {
         A(var0, var2.id(), var3);
         A(G.get(var0), Math.max(1, var1.getCount()));
         D = C(MinecraftClient.getInstance());
      }
   }

   public static synchronized void A(String var0, MapIdComponent var1, int var2) {
      if (var0 != null && var1 != null && var2 >= 1) {
         int var3 = var1.id();
         Object var4 = G.get(var0);
         boolean var5;
         if ((RigItemSwap.State3)var4 != null && ((RigItemSwap.State3)var4).B == var3 && ((RigItemSwap.State3)var4).A.removeFirstOccurrence(var2)) {
            var5 = true;
         } else {
            var5 = false;
         }

         if ((RigItemSwap.State3)var4 != null && ((RigItemSwap.State3)var4).A.isEmpty()) {
            Object var6 = G.remove(var0);
         }

         if (!var5) {
            boolean var7 = B(var0, var3, var2);
         }
      }
   }

   public static synchronized void A(ItemFrameEntity var0, ItemStack var1, MapIdComponent var2, int var3) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      if (var0 != null && var1 != null && !var1.isEmpty() && var2 != null && var3 >= 1 && var3 <= 10 && var4 != null && var4.player != null) {
         RigItemSwap.Snapshot var5 = new RigItemSwap.Snapshot(var0.getId(), var0.getUuid());
         Iterator var6 = C.iterator();

         while (true) {
            boolean var9 = var6.hasNext();
            if (!var9) {
               Map var7 = C(var4);
               Map var8 = A(var4);
               Deque var10 = C;
               RigItemSwap.State2 var20 = new RigItemSwap.State2(var5, var2.id(), var3, var0.getX(), var0.getY(), var0.getZ(), var7, var8);
               var10.addLast(var20);
               D = var7;
               return;
            }

            Object var11 = var6.next();
            RigItemSwap.Snapshot var12 = ((RigItemSwap.State2)var11).A;
            boolean var13 = var12.equals(var5);
            if (var13) {
               boolean var14 = ((RigItemSwap.State2)var11).E;
               if (!var14) {
                  int var15 = ((RigItemSwap.State2)var11).C;
                  int var21 = var2.id();
                  if (var15 == var21) {
                     int var16 = ((RigItemSwap.State2)var11).D;
                     if (var16 == var3) {
                        return;
                     }
                  }

                  int var17 = ((RigItemSwap.State2)var11).K;
                  if (var17 >= 0) {
                     Map var18 = A;
                     int var22 = ((RigItemSwap.State2)var11).K;
                     Integer var23 = var22;
                     Object var19 = var18.remove(var23);
                  }

                  var6.remove();
               }
            }
         }
      }
   }

   public static synchronized ItemStack A(Entity var0, ItemStack var1) {
      if (var0 instanceof ItemEntity && var1 != null && !var1.isEmpty()) {
         MapIdComponent var3 = C(var1);
         if (var3 == null) {
            return var1;
         }

         Object var5 = A.get(((ItemEntity)var0).getId());
         RigItemSwap.State2 var4 = (RigItemSwap.State2)var5;
         if ((RigItemSwap.State2)var5 != null && !((RigItemSwap.State2)var5).A((ItemEntity)var0, var3)) {
            Object var6 = A.remove(((ItemEntity)var0).getId());
            var4 = null;
         }

         if (var4 == null) {
            var4 = B((ItemEntity)var0, var1, var3);
         }

         if (var4 == null) {
            RigItemSwap.State var2 = A((ItemEntity)var0, var1, var3);
            if (var2 != null) {
               return A(var1, var2.F);
            }
         }

         return var4 == null ? var1 : A(var1, var4.D);
      } else {
         return var1;
      }
   }

   public static synchronized ItemStack A(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         B(var1);
         Integer var2 = A(A(var1, var0), var0);
         if (var2 != null) {
            var0 = A(var0, var2);
         }

         return var0;
      } else {
         return var0;
      }
   }

   public static synchronized Integer A(String var0, ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (var0 == null) {
            var0 = A(var2, var1);
         }

         if (var0 == null) {
            return null;
         }

         MapIdComponent var3 = C(var1);
         Object var4 = G.get(var0);
         if ((RigItemSwap.State3)var4 != null && var3 != null && ((RigItemSwap.State3)var4).B == var3.id() && !((RigItemSwap.State3)var4).A.isEmpty()) {
            A((RigItemSwap.State3)var4, Math.max(1, var1.getCount()));
            if (((RigItemSwap.State3)var4).A.isEmpty()) {
               Object var5 = G.remove(var0);
               return null;
            } else {
               return DispenserSlotTracker.A(B(((RigItemSwap.State3)var4).B), Math.max(1, var1.getCount()), ((RigItemSwap.State3)var4).A);
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static int B(int var0) {
      BlackjackRig var1 = BlackjackRig.R();

      for (int var2 = 1; var2 <= 10; var2++) {
         MapIdComponent var3 = var1.C(var2);
         if (var3 != null) {
            int var4 = var3.id();
            if (var4 == var0) {
               return var2;
            }
         }
      }

      return -1;
   }

   public static synchronized void B(MinecraftClient var0) {
      if (var0 != null && var0.player != null) {
         Map var2 = C(var0);
         Iterator var3 = C.iterator();

         while (true) {
            boolean var5 = var3.hasNext();
            if (!var5) {
               if (F != null && F.C >= 0) {
                  DispenserSlotTracker.Snapshot4 var1 = DispenserSlotTracker.C(F.C, F.B, var2);
                  if (var1 != null) {
                     int var13 = F.C;
                     int var19 = F.F;
                     if (H.A(F.E, A(var1.component1(), var13, var19, var1.component3()))) {
                        int var14 = F.C;
                        A(var1.component1(), var14, F.F);
                     }

                     F = null;
                  }
               }

               if (D != null) {
                  A(D, var2);
               }

               D = var2;
               A(var2);
               return;
            }

            Object var6 = var3.next();
            boolean var7 = ((RigItemSwap.State2)var6).E;
            if (var7) {
               var3.remove();
            } else {
               int var8 = ((RigItemSwap.State2)var6).C;
               Map var15 = ((RigItemSwap.State2)var6).F;
               DispenserSlotTracker.Snapshot4 var4 = DispenserSlotTracker.C(var8, var15, var2);
               if (var4 != null) {
                  String var9 = var4.component1();
                  int var16 = ((RigItemSwap.State2)var6).C;
                  int var20 = ((RigItemSwap.State2)var6).D;
                  A(var9, var16, var20);
                  ((RigItemSwap.State2)var6).E = true;
                  int var10 = ((RigItemSwap.State2)var6).K;
                  if (var10 >= 0) {
                     Map var11 = A;
                     int var17 = ((RigItemSwap.State2)var6).K;
                     Integer var18 = var17;
                     Object var12 = var11.remove(var18);
                  }

                  var3.remove();
               }
            }
         }
      } else {
         A();
      }
   }

   private static void A(Map<String, DispenserSlotTracker.Snapshot3> var0, Map<String, DispenserSlotTracker.Snapshot3> var1) {
      LinkedHashSet var3 = new LinkedHashSet();
      Iterator var4 = G.values().iterator();

      while (true) {
         boolean var10 = var4.hasNext();
         if (!var10) {
            ArrayList var13 = new ArrayList<>(G.entrySet());
            Iterator var57 = var13.iterator();

            while (true) {
               boolean var14 = var57.hasNext();
               if (!var14) {
                  Iterator var58 = var3.iterator();

                  while (true) {
                     boolean var15 = var58.hasNext();
                     if (!var15) {
                        ArrayList var16 = new ArrayList<>(B);
                        Iterator var59 = var16.iterator();

                        while (true) {
                           boolean var17 = var59.hasNext();
                           if (!var17) {
                              return;
                           }

                           Object var18 = var59.next();
                           int var19 = ((RigItemSwap.State4)var18).C;
                           String var51 = ((RigItemSwap.State4)var18).B;
                           String var5 = A(var19, var0, var1, var51);
                           if (var5 != null) {
                              String var20 = ((RigItemSwap.State4)var18).B;
                              int var47 = ((RigItemSwap.State4)var18).C;
                              Deque var52 = ((RigItemSwap.State4)var18).A;
                              int var53 = var52.size();
                              A(var20, var5, var47, var53);
                           }
                        }
                     }

                     Object var21 = var58.next();
                     int var60 = (Integer)var21;
                     List var61 = DispenserSlotTracker.B(var60, var0, var1);
                     int var22 = var61.size();
                     if (var22 == 1) {
                        Object var23 = var61.getFirst();
                        String var24 = ((DispenserSlotTracker.Snapshot2)var23).component1();
                        String var41 = ((DispenserSlotTracker.Snapshot2)var23).component2();
                        int var54 = ((DispenserSlotTracker.Snapshot2)var23).component3();
                        A(var24, var41, var60, var54);
                     }
                  }
               }

               Object var25 = var57.next();
               Object var26 = ((Entry)var25).getKey();
               Object var27 = ((Entry)var25).getValue();
               DispenserSlotTracker.Snapshot3 var48 = DispenserSlotTracker.Snapshot3.C();
               Object var28 = var0.getOrDefault((String)var26, var48);
               int var42 = ((RigItemSwap.State3)var27).B;
               int var6 = ((DispenserSlotTracker.Snapshot3)var28).A(var42);
               DispenserSlotTracker.Snapshot3 var2 = DispenserSlotTracker.Snapshot3.C();
               Object var49 = var1.getOrDefault((String)var26, var2);
               int var55 = ((RigItemSwap.State3)var27).B;
               int var50 = ((DispenserSlotTracker.Snapshot3)var49).A(var55);
               int var43 = var6 - var50;
               int var7 = Math.max(0, var43);
               if (var7 > 0) {
                  Deque var29 = ((RigItemSwap.State3)var27).A;
                  boolean var30 = var29.isEmpty();
                  if (!var30) {
                     ArrayDeque var8 = new ArrayDeque();

                     for (int var9 = 0; var9 < var7; var9++) {
                        Deque var31 = ((RigItemSwap.State3)var27).A;
                        boolean var32 = var31.isEmpty();
                        if (var32) {
                           break;
                        }

                        Deque var44 = ((RigItemSwap.State3)var27).A;
                        Object var45 = var44.removeFirst();
                        var8.addLast((Integer)var45);
                     }

                     boolean var33 = var8.isEmpty();
                     if (!var33) {
                        Deque var34 = B;
                        int var56 = ((RigItemSwap.State3)var27).B;
                        RigItemSwap.State4 var46 = new RigItemSwap.State4((String)var26, var56, var8);
                        var34.addLast(var46);
                     }

                     Deque var35 = ((RigItemSwap.State3)var27).A;
                     boolean var36 = var35.isEmpty();
                     if (var36) {
                        Map var37 = G;
                        Object var38 = var37.remove((String)var26);
                     }
                  }
               }
            }
         }

         Object var11 = var4.next();
         int var39 = ((RigItemSwap.State3)var11).B;
         Integer var40 = var39;
         boolean var12 = var3.add(var40);
      }
   }

   private static void A(String var0, String var1, int var2, int var3) {
      if (var0 != null && var1 != null && var3 > 0) {
         Iterator var4 = B.iterator();

         while (true) {
            boolean var6 = var4.hasNext();
            if (!var6) {
               return;
            }

            Object var7 = var4.next();
            int var8 = ((RigItemSwap.State4)var7).C;
            if (var8 == var2) {
               String var12 = ((RigItemSwap.State4)var7).B;
               boolean var9 = var0.equals(var12);
               if (var9) {
                  for (int var5 = 0; var5 < var3; var5++) {
                     Deque var10 = ((RigItemSwap.State4)var7).A;
                     boolean var11 = var10.isEmpty();
                     if (var11) {
                        break;
                     }

                     Deque var13 = ((RigItemSwap.State4)var7).A;
                     Object var14 = var13.removeFirst();
                     int var15 = (Integer)var14;
                     A(var1, var2, var15);
                  }

                  if (((RigItemSwap.State4)var7).A.isEmpty()) {
                     var4.remove();
                  }

                  return;
               }
            }
         }
      }
   }

   private static boolean B(String var0, int var1, int var2) {
      RigItemSwap.State4 var3 = null;
      Iterator var4 = B.iterator();

      while (true) {
         boolean var5 = var4.hasNext();
         if (!var5) {
            break;
         }

         Object var6 = var4.next();
         int var7 = ((RigItemSwap.State4)var6).C;
         if (var7 == var1) {
            String var17 = ((RigItemSwap.State4)var6).B;
            boolean var8 = var0.equals(var17);
            if (var8) {
               Deque var9 = ((RigItemSwap.State4)var6).A;
               Integer var18 = var2;
               boolean var10 = var9.contains(var18);
               if (var10) {
                  var3 = (RigItemSwap.State4)var6;
                  break;
               }
            }
         }
      }

      if (var3 == null) {
         Iterator var20 = B.iterator();

         while (true) {
            boolean var11 = var20.hasNext();
            if (!var11) {
               break;
            }

            Object var12 = var20.next();
            int var13 = ((RigItemSwap.State4)var12).C;
            if (var13 == var1) {
               Deque var14 = ((RigItemSwap.State4)var12).A;
               Integer var19 = var2;
               boolean var15 = var14.contains(var19);
               if (var15) {
                  if (var3 != null) {
                     return false;
                  }

                  var3 = (RigItemSwap.State4)var12;
               }
            }
         }
      }

      if (var3 != null && var3.A.removeFirstOccurrence(var2)) {
         if (var3.A.isEmpty()) {
            boolean var16 = B.remove(var3);
         }

         return true;
      } else {
         return false;
      }
   }

   private static String A(int var0, Map<String, DispenserSlotTracker.Snapshot3> var1, Map<String, DispenserSlotTracker.Snapshot3> var2, String var3) {
      String var5 = null;
      Iterator var6 = var2.entrySet().iterator();

      while (true) {
         boolean var9 = var6.hasNext();
         if (!var9) {
            return var5;
         }

         Object var10 = var6.next();
         Object var11 = ((Entry)var10).getKey();
         boolean var12 = ((String)var11).equals(var3);
         if (!var12) {
            DispenserSlotTracker.Snapshot3 var4 = DispenserSlotTracker.Snapshot3.C();
            Object var13 = var1.getOrDefault((String)var11, var4);
            int var7 = ((DispenserSlotTracker.Snapshot3)var13).A(var0);
            Object var14 = ((Entry)var10).getValue();
            int var8 = ((DispenserSlotTracker.Snapshot3)var14).A(var0);
            if (var8 > var7) {
               if (var5 != null) {
                  return null;
               }

               var5 = (String)var11;
            }
         }
      }
   }

   private static RigItemSwap.State2 B(ItemEntity var0, ItemStack var1, MapIdComponent var2) {
      RigItemSwap.State2 var3 = null;
      double var4 = Double.MAX_VALUE;
      Iterator var6 = C.iterator();

      while (true) {
         boolean var15 = var6.hasNext();
         if (!var15) {
            if (var3 != null) {
               var3.K = var0.getId();
               var3.J = var0.getUuid();
               Object var35 = A.put(var3.K, var3);
            }

            return var3;
         }

         Object var16 = var6.next();
         boolean var17 = ((RigItemSwap.State2)var16).E;
         if (!var17) {
            int var18 = ((RigItemSwap.State2)var16).K;
            if (var18 < 0) {
               int var19 = ((RigItemSwap.State2)var16).C;
               int var36 = var2.id();
               if (var19 == var36) {
                  Object var21;
                  boolean var24;
                  label60: {
                     Map var20 = ((RigItemSwap.State2)var16).B;
                     int var37 = var0.getId();
                     Integer var38 = var37;
                     var21 = var20.get(var38);
                     if ((RigItemSwap.Snapshot2)var21 != null) {
                        UUID var22 = ((RigItemSwap.Snapshot2)var21).component1;
                        UUID var39 = var0.getUuid();
                        boolean var23 = var22.equals(var39);
                        if (var23) {
                           var24 = false;
                           break label60;
                        }
                     }

                     var24 = true;
                  }

                  boolean var28;
                  label55: {
                     if ((RigItemSwap.Snapshot2)var21 != null) {
                        UUID var25 = ((RigItemSwap.Snapshot2)var21).component1;
                        UUID var40 = var0.getUuid();
                        boolean var26 = var25.equals(var40);
                        if (var26) {
                           int var27 = var1.getCount();
                           int var41 = ((RigItemSwap.Snapshot2)var21).component3;
                           if (var27 > var41) {
                              var28 = true;
                              break label55;
                           }
                        }
                     }

                     var28 = false;
                  }

                  if (var24 || var28) {
                     double var29 = var0.getX();
                     double var42 = ((RigItemSwap.State2)var16).I;
                     double var11 = var29 - var42;
                     double var31 = var11 * var11;
                     double var44 = var0.getY();
                     double var52 = ((RigItemSwap.State2)var16).H;
                     double var9 = var44 - var52;
                     double var46 = var9 * var9;
                     double var33 = var31 + var46;
                     double var48 = var0.getZ();
                     double var54 = ((RigItemSwap.State2)var16).G;
                     double var7 = var48 - var54;
                     double var50 = var7 * var7;
                     double var13 = var33 + var50;
                     if (!(var13 > 16.0) && !(var13 >= var4)) {
                        var3 = (RigItemSwap.State2)var16;
                        var4 = var13;
                     }
                  }
               }
            }
         }
      }
   }

   private static RigItemSwap.State A(ItemEntity var0, ItemStack var1, MapIdComponent var2) {
      RigItemSwap.State var3 = F;
      if (F == null || !A(var2)) {
         return null;
      }

      if (var3.A >= 0) {
         RigItemSwap.State var25;
         if (var3.A == var0.getId() && var3.G != null && var3.G.equals(var0.getUuid()) && var3.C == var2.id()) {
            var25 = var3;
         } else {
            var25 = null;
         }

         return var25;
      } else {
         Object var10 = var3.D.get(var0.getId());
         boolean var26;
         if ((RigItemSwap.Snapshot2)var10 != null && ((RigItemSwap.Snapshot2)var10).component1.equals(var0.getUuid())) {
            var26 = false;
         } else {
            var26 = true;
         }

         boolean var11;
         if ((RigItemSwap.Snapshot2)var10 != null
            && ((RigItemSwap.Snapshot2)var10).component1.equals(var0.getUuid())
            && var1.getCount() > ((RigItemSwap.Snapshot2)var10).component3) {
            var11 = true;
         } else {
            var11 = false;
         }

         if (!var26 && !var11) {
            return null;
         }

         MinecraftClient var4 = MinecraftClient.getInstance();
         if (var4 != null && var4.world != null) {
            int var5 = -1;
            int var6 = 0;
            Iterator var7 = var4.world.getEntities().iterator();

            while (true) {
               boolean var12 = var7.hasNext();
               if (!var12) {
                  if (var6 == 1 && var5 == var0.getId()) {
                     var3.A = var0.getId();
                     var3.G = var0.getUuid();
                     var3.C = var2.id();
                     return var3;
                  }

                  return null;
               }

               Object var13 = var7.next();
               if ((Entity)var13 instanceof ItemEntity) {
                  ItemStack var8 = ((ItemEntity)((Entity)var13)).getStack();
                  MapIdComponent var9 = C(var8);
                  if (var9 != null) {
                     boolean var14 = A(var9);
                     if (var14) {
                        Object var16;
                        boolean var24;
                        label115: {
                           Map var15 = var3.D;
                           int var27 = ((ItemEntity)((Entity)var13)).getId();
                           Integer var28 = var27;
                           var16 = var15.get(var28);
                           if ((RigItemSwap.Snapshot2)var16 != null) {
                              UUID var17 = ((RigItemSwap.Snapshot2)var16).component1;
                              UUID var29 = ((ItemEntity)((Entity)var13)).getUuid();
                              boolean var18 = var17.equals(var29);
                              if (var18) {
                                 var24 = false;
                                 break label115;
                              }
                           }

                           var24 = true;
                        }

                        boolean var23;
                        label110: {
                           if ((RigItemSwap.Snapshot2)var16 != null) {
                              UUID var19 = ((RigItemSwap.Snapshot2)var16).component1;
                              UUID var30 = ((ItemEntity)((Entity)var13)).getUuid();
                              boolean var20 = var19.equals(var30);
                              if (var20) {
                                 int var21 = var8.getCount();
                                 int var31 = ((RigItemSwap.Snapshot2)var16).component3;
                                 if (var21 > var31) {
                                    var23 = true;
                                    break label110;
                                 }
                              }
                           }

                           var23 = false;
                        }

                        if (var24 || var23) {
                           int var22 = ((ItemEntity)((Entity)var13)).getId();
                           var5 = var22;
                           var6++;
                        }
                     }
                  }
               }
            }
         } else {
            return null;
         }
      }
   }

   private static boolean A(MapIdComponent var0) {
      if (var0 == null) {
         return false;
      }

      BlackjackRig var1 = BlackjackRig.R();

      for (int var2 = 1; var2 <= 10; var2++) {
         MapIdComponent var3 = var1.C(var2);
         if (var3 != null) {
            int var4 = var3.id();
            int var5 = var0.id();
            if (var4 == var5) {
               return true;
            }
         }
      }

      return false;
   }

   private static void A(String var0, int var1, int var2) {
      if (var0 != null && var1 >= 0 && var2 >= 1 && var2 <= 10) {
         Object var4 = G.get(var0);
         RigItemSwap.State3 var3 = (RigItemSwap.State3)var4;
         if ((RigItemSwap.State3)var4 == null || ((RigItemSwap.State3)var4).B != var1) {
            var3 = new RigItemSwap.State3(var1);
            Object var5 = G.put(var0, var3);
         }

         var3.A.addFirst(var2);
      }
   }

   private static DispenserSlotTracker.Snapshot A(String var0, int var1, int var2, int var3) {
      return new DispenserSlotTracker.Snapshot(var0, var1, var2, var3);
   }

   private static ItemStack A(ItemStack var0, int var1) {
      MapIdComponent var3 = BlackjackRig.R().C(var1);
      if (var3 == null) {
         return var0;
      }

      ItemStack var4 = var0.copy();
      ComponentType var6 = DataComponentTypes.MAP_ID;
      MapIdComponent var2 = new MapIdComponent(var3.id());
      Object var5 = var4.set(var6, var2);
      return var4;
   }

   private static Map<String, DispenserSlotTracker.Snapshot3> C(MinecraftClient var0) {
      LinkedHashMap var1 = new LinkedHashMap();
      if (var0 != null && var0.player != null) {
         PlayerInventory var2 = var0.player.getInventory();
         int var3 = Math.min(36, var2.size());

         for (int var4 = 0; var4 < var3; var4++) {
            String var9 = "inventory[" + var4 + "]";
            ItemStack var10 = var2.getStack(var4);
            DispenserSlotTracker.Snapshot3 var11 = D(var10);
            Object var7 = var1.put(var9, var11);
         }

         Object var5 = var1.put("offhand", D(var0.player.getOffHandStack()));
         ItemStack var8;
         if (var0.player.currentScreenHandler == null) {
            var8 = ItemStack.EMPTY;
         } else {
            var8 = var0.player.currentScreenHandler.getCursorStack();
         }

         Object var6 = var1.put("cursor", D(var8));
         return var1;
      } else {
         return var1;
      }
   }

   private static Map<Integer, RigItemSwap.Snapshot2> A(MinecraftClient var0) {
      HashMap var2 = new HashMap();
      if (var0 != null && var0.world != null) {
         Iterator var3 = var0.world.getEntities().iterator();

         while (true) {
            boolean var6 = var3.hasNext();
            if (!var6) {
               return var2;
            }

            Object var7 = var3.next();
            if ((Entity)var7 instanceof ItemEntity) {
               ItemStack var4 = ((ItemEntity)((Entity)var7)).getStack();
               MapIdComponent var5 = C(var4);
               if (var5 != null) {
                  int var9 = ((ItemEntity)((Entity)var7)).getId();
                  Integer var10 = var9;
                  UUID var11 = ((ItemEntity)((Entity)var7)).getUuid();
                  int var12 = var5.id();
                  int var14 = var4.getCount();
                  int var13 = Math.max(1, var14);
                  RigItemSwap.Snapshot2 var1 = new RigItemSwap.Snapshot2(var11, var12, var13);
                  Object var8 = var2.put(var10, var1);
               }
            }
         }
      } else {
         return var2;
      }
   }

   private static DispenserSlotTracker.Snapshot3 D(ItemStack var0) {
      MapIdComponent var1 = C(var0);
      DispenserSlotTracker.Snapshot3 var2;
      if (var1 == null) {
         var2 = DispenserSlotTracker.Snapshot3.C();
      } else {
         var2 = new DispenserSlotTracker.Snapshot3(var1.id(), Math.max(1, var0.getCount()));
      }

      return var2;
   }

   private static MapIdComponent C(ItemStack var0) {
      return var0 != null && !var0.isEmpty() && var0.isOf(Items.FILLED_MAP) ? (MapIdComponent)var0.getComponents().get(DataComponentTypes.MAP_ID) : null;
   }

   private static String A(MinecraftClient var0, ItemStack var1) {
      if (var0 != null && var0.player != null && var1 != null) {
         PlayerInventory var2 = var0.player.getInventory();
         int var3 = Math.min(36, var2.size());

         for (int var4 = 0; var4 < var3; var4++) {
            ItemStack var5 = var2.getStack(var4);
            if (var5 == var1) {
               return "inventory[" + var4 + "]";
            }
         }

         if (var0.player.getOffHandStack() == var1) {
            return "offhand";
         } else {
            return var0.player.currentScreenHandler != null && var0.player.currentScreenHandler.getCursorStack() == var1 ? "cursor" : null;
         }
      } else {
         return null;
      }
   }

   private static void A(Map<String, DispenserSlotTracker.Snapshot3> var0) {
      Iterator var2 = G.entrySet().iterator();

      while (true) {
         boolean var3 = var2.hasNext();
         if (!var3) {
            return;
         }

         Object var4 = var2.next();
         Object var11 = ((Entry)var4).getKey();
         DispenserSlotTracker.Snapshot3 var1 = DispenserSlotTracker.Snapshot3.C();
         Object var5 = var0.getOrDefault(var11, var1);
         Object var6 = ((Entry)var4).getValue();
         int var7 = ((DispenserSlotTracker.Snapshot3)var5).component1();
         int var12 = ((RigItemSwap.State3)var6).B;
         if (var7 == var12) {
            int var8 = ((DispenserSlotTracker.Snapshot3)var5).component2();
            if (var8 > 0) {
               int var13 = ((DispenserSlotTracker.Snapshot3)var5).component2();
               A((RigItemSwap.State3)var6, var13);
               Deque var9 = ((RigItemSwap.State3)var6).A;
               boolean var10 = var9.isEmpty();
               if (var10) {
                  var2.remove();
               }
               continue;
            }
         }

         var2.remove();
      }
   }

   private static void A(RigItemSwap.State3 var0, int var1) {
      while (var0 != null) {
         Deque var2 = var0.A;
         int var3 = var2.size();
         if (var3 > var1) {
            Deque var4 = var0.A;
            Object var5 = var4.removeLast();
            continue;
         }
         break;
      }
   }

   static {
      LinkedHashMap var0 = new LinkedHashMap();
      G = var0;
      ArrayDeque var1 = new ArrayDeque();
      C = var1;
      HashMap var2 = new HashMap();
      A = var2;
      ArrayDeque var3 = new ArrayDeque();
      B = var3;
      DispenserSlotTracker.State var4 = new DispenserSlotTracker.State();
      H = var4;
   }

   private static final class Snapshot {
      private final int component1;
      private final UUID component2;

      private Snapshot(int component1, UUID component2) {
         this.component1 = component1;
         this.component2 = component2;
      }

      public int component1() { return this.component1; }

      public UUID component2() { return this.component2; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != Snapshot.class) return false;
         Snapshot other = (Snapshot) candidate;
         return this.component1 == other.component1
            && java.util.Objects.equals(this.component2, other.component2);
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + Integer.hashCode(this.component1);
         hash = 31 * hash + java.util.Objects.hashCode(this.component2);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("Snapshot[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         return text.append(']').toString();
      }

   }

   private static final class Snapshot2 {
      private final UUID component1;
      private final int component2;
      private final int component3;

      private Snapshot2(UUID component1, int component2, int component3) {
         this.component1 = component1;
         this.component2 = component2;
         this.component3 = component3;
      }

      public UUID component1() { return this.component1; }

      public int component2() { return this.component2; }

      public int component3() { return this.component3; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != Snapshot2.class) return false;
         Snapshot2 other = (Snapshot2) candidate;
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
         StringBuilder text = new StringBuilder("Snapshot2[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         text.append(", component3=").append((Object) this.component3);
         return text.append(']').toString();
      }

   }

   private static final class State {
      private final long E;
      private final int F;
      private final Map<String, DispenserSlotTracker.Snapshot3> B;
      private final Map<Integer, RigItemSwap.Snapshot2> D;
      private int A = -1;
      private UUID G;
      private int C = -1;

      private State(long var1, int var3, Map<String, DispenserSlotTracker.Snapshot3> var4, Map<Integer, RigItemSwap.Snapshot2> var5) {
         this.E = var1;
         this.F = var3;
         this.B = var4;
         this.D = var5;
      }
   }

   private static final class State2 {
      private final RigItemSwap.Snapshot A;
      private final int C;
      private final int D;
      private final double I;
      private final double H;
      private final double G;
      private final Map<String, DispenserSlotTracker.Snapshot3> F;
      private final Map<Integer, RigItemSwap.Snapshot2> B;
      private int K = -1;
      private UUID J;
      private boolean E;

      private State2(
         RigItemSwap.Snapshot var1,
         int var2,
         int var3,
         double var4,
         double var6,
         double var8,
         Map<String, DispenserSlotTracker.Snapshot3> var10,
         Map<Integer, RigItemSwap.Snapshot2> var11
      ) {
         this.A = var1;
         this.C = var2;
         this.D = var3;
         this.I = var4;
         this.H = var6;
         this.G = var8;
         this.F = var10;
         this.B = var11;
      }

      private boolean A(ItemEntity var1, MapIdComponent var2) {
         boolean var3;
         if (var1 != null && var2 != null && var1.getId() == this.K && this.J != null && this.J.equals(var1.getUuid()) && var2.id() == this.C && !this.E) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }
   }

   private static final class State3 {
      private final int B;
      private final Deque<Integer> A;

      private State3(int var1) {
         ArrayDeque var2 = new ArrayDeque();
         this.A = var2;
         this.B = var1;
      }
   }

   private static final class State4 {
      private final String B;
      private final int C;
      private final Deque<Integer> A;

      private State4(String var1, int var2, Deque<Integer> var3) {
         this.B = var1;
         this.C = var2;
         this.A = var3;
      }
   }
}
