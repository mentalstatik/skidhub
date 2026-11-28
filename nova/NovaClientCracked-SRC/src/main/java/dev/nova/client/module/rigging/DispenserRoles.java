package dev.nova.client.module.rigging;

import java.util.Iterator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.Generic3x3ContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;

@Environment(EnvType.CLIENT)
public class DispenserRoles {
   private static final DispenserRoles N;
   private static final Text J = Text.literal("\u200b");
   public Item K;
   public Item L;
   public Item B;
   public DispenserRoles.RigSide E;
   public boolean I;
   private int F = -1;
   private final ItemStack[] D = new ItemStack[9];
   private DispenserRoles.RigSide C = DispenserRoles.RigSide.FIRST;
   private static final int[] A;
   private static final int[] H;
   private static final int M = 4;
   private final DispenserRoles.RigSide[] G = new DispenserRoles.RigSide[9];

   public DispenserRoles() {
      this.K = Items.STONE;
      this.L = Items.COBBLESTONE;
      this.B = Items.DIAMOND;
      this.E = DispenserRoles.RigSide.FIRST;
      this.I = false;
      int var1 = 0;

      while (true) {
         ItemStack[] var3 = this.D;
         if (var1 >= var3.length) {
            this.B();
            this.C = this.E;
            return;
         }

         ItemStack[] var2 = this.D;
         var2[var1] = null;
         var1++;
      }
   }

   public static DispenserRoles A() {
      return N;
   }

   public void E() {
      this.E = this.E.A();
   }

   public Item D() {
      return switch (this.E) {
         case FIRST -> this.K;
         case SECOND -> this.L;
         case MIDDLE -> this.B;
         default -> {
            MatchException var1 = new MatchException(null, null);
            throw var1;
         }
      };
   }

   public ItemStack A(ItemStack var1) {
      if (this.I && var1 != null && !var1.isEmpty()) {
         Item var2 = this.D();
         Item var3 = var1.getItem();
         if (var3 == var2) {
            return var1;
         }

         if ((var3 == this.K || var3 == this.L || var3 == this.B) && !C(var1)) {
            boolean var4;
            if (this.E != DispenserRoles.RigSide.MIDDLE) {
               var4 = true;
            } else {
               var4 = false;
            }

            return A(var2, var1, var4);
         } else {
            return var1;
         }
      } else {
         return var1;
      }
   }

   public String A(ItemStack var1, String var2) {
      if (this.I && var1 != null && !var1.isEmpty() && var1.getCount() > 1) {
         Item var3 = var1.getItem();
         return var3 != this.K && var3 != this.L && var3 != this.B ? var2 : "";
      } else {
         return var2;
      }
   }

   public void B() {
      int var1 = 0;

      while (true) {
         DispenserRoles.RigSide[] var11 = this.G;
         if (var1 >= var11.length) {
            int[] var4;
            if (A != null) {
               var4 = A;
            } else {
               var4 = new int[]{0, 1, 3, 6};
            }

            int[] var9;
            if (H != null) {
               var9 = H;
            } else {
               var9 = new int[]{2, 5, 7, 8};
            }

            for (int var2 = 0; var2 < var4.length; var2++) {
               int var7 = var4[var2];
               int var17 = var7;
               DispenserRoles.RigSide[] var8 = this.G;
               int var13 = var17;
               DispenserRoles.RigSide var15 = DispenserRoles.RigSide.FIRST;
               var8[var13] = var15;
            }

            for (int var16 = 0; var16 < var9.length; var16++) {
               int var5 = var9[var16];
               int var3 = var5;
               DispenserRoles.RigSide[] var6 = this.G;
               int var12 = var3;
               DispenserRoles.RigSide var14 = DispenserRoles.RigSide.SECOND;
               var6[var12] = var14;
            }

            this.G[4] = DispenserRoles.RigSide.MIDDLE;
            return;
         }

         DispenserRoles.RigSide[] var10 = this.G;
         var10[var1] = null;
         var1++;
      }
   }

   public DispenserRoles.RigSide B(int var1) {
      if (var1 < 0 || var1 >= this.G.length) {
         return null;
      } else {
         return var1 == 4 ? DispenserRoles.RigSide.MIDDLE : this.G[var1];
      }
   }

   public void A(int var1, DispenserRoles.RigSide var2) {
      if (var1 >= 0 && var1 < this.G.length) {
         if (var1 == 4) {
            this.G[var1] = DispenserRoles.RigSide.MIDDLE;
         } else if (var2 == null) {
            this.G[var1] = null;
         } else if (var2 != DispenserRoles.RigSide.MIDDLE) {
            this.G[var1] = var2;
         }
      }
   }

   public void C(int var1) {
      if (var1 >= 0 && var1 < this.G.length) {
         if (var1 != 4) {
            this.G[var1] = null;
         }
      }
   }

   public int[] C() {
      int[] var1 = new int[9];

      for (int var2 = 0; var2 < var1.length; var2++) {
         DispenserRoles.RigSide var3 = this.B(var2);
         if (var3 == null) {
            var1[var2] = 0;
         } else {
            int var4 = var3.ordinal();

            var1[var2] = switch (var4) {
               case 0 -> 1;
               case 1 -> 2;
               case 2 -> 3;
               default -> {
                  MatchException var5 = new MatchException(null, null);
                  throw var5;
               }
            };
         }
      }

      return var1;
   }

   public void A(int[] var1) {
      if (var1 != null && var1.length == 9) {
         int var2 = 0;

         while (true) {
            DispenserRoles.RigSide[] var9 = this.G;
            if (var2 >= var9.length) {
               this.G[4] = DispenserRoles.RigSide.MIDDLE;
               return;
            }

            int var5 = var1[var2];
            int var3 = var5;
            int var6 = var3;

            DispenserRoles.RigSide var8 = switch (var6) {
               case 1 -> DispenserRoles.RigSide.FIRST;
               case 2 -> DispenserRoles.RigSide.SECOND;
               case 3 -> DispenserRoles.RigSide.MIDDLE;
               default -> null;
            };
            DispenserRoles.RigSide var4 = var8;
            if (var2 != 4) {
               DispenserRoles.RigSide var10 = DispenserRoles.RigSide.MIDDLE;
               if (var8 == var10) {
                  var4 = null;
               }
            }

            DispenserRoles.RigSide[] var7 = this.G;
            var7[var2] = var4;
            var2++;
         }
      } else {
         this.B();
      }
   }

   public int[] A(DispenserRoles.RigSide var1) {
      if (var1 == null) {
         return new int[0];
      }

      if (var1 == DispenserRoles.RigSide.MIDDLE) {
         return new int[]{4};
      }

      int var2 = 0;
      int var3 = 0;

      while (true) {
         DispenserRoles.RigSide[] var9 = this.G;
         if (var3 >= var9.length) {
            int[] var11 = new int[var2];
            int var4 = 0;
            int var5 = 0;

            while (true) {
               DispenserRoles.RigSide[] var10 = this.G;
               if (var5 >= var10.length) {
                  return var11;
               }

               DispenserRoles.RigSide var6 = this.B(var5);
               if (var6 == var1) {
                  int var12 = var4 + 1;
                  var11[var4] = var5;
                  var4 = var12;
               }

               var5++;
            }
         }

         DispenserRoles.RigSide var7 = this.B(var3);
         if (var7 == var1) {
            var2++;
         }

         var3++;
      }
   }

   public void A(MinecraftClient var1) {
      if (this.I && var1 != null && var1.player != null && var1.world != null) {
         Item var2 = this.D();
         boolean var21;
         if (this.E != DispenserRoles.RigSide.MIDDLE) {
            var21 = true;
         } else {
            var21 = false;
         }

         Item var3 = this.K;
         Item var4 = this.L;
         Item var5 = this.B;
         Iterator var6 = var1.world.getEntities().iterator();

         while (true) {
            boolean var11 = var6.hasNext();
            if (!var11) {
               ScreenHandler var27 = var1.player.currentScreenHandler;
               if (var1.player.currentScreenHandler != null) {
                  ItemStack var7 = var27.getCursorStack();
                  if (var7 != null && !var7.isEmpty()) {
                     Item var8 = var7.getItem();
                     if (var8 != var2 && (var8 == var3 || var8 == var4 || var8 == var5) && !C(var7)) {
                        var27.setCursorStack(A(var2, var7, var21));
                     }
                  }
               }

               int var28 = 0;

               while (true) {
                  ClientPlayerEntity var22 = var1.player;
                  PlayerInventory var23 = var22.getInventory();
                  int var24 = var23.size();
                  if (var28 >= var24) {
                     if (var27 instanceof Generic3x3ContainerScreenHandler) {
                        this.A(var27, (Generic3x3ContainerScreenHandler)var27);
                     }

                     return;
                  }

                  ClientPlayerEntity var12 = var1.player;
                  PlayerInventory var13 = var12.getInventory();
                  ItemStack var29 = var13.getStack(var28);
                  if (var29 != null) {
                     boolean var14 = var29.isEmpty();
                     if (!var14) {
                        Item var9 = var29.getItem();
                        if (var9 != var2 && (var9 == var3 || var9 == var4 || var9 == var5)) {
                           boolean var15 = C(var29);
                           if (!var15) {
                              ClientPlayerEntity var16 = var1.player;
                              PlayerInventory var17 = var16.getInventory();
                              ItemStack var26 = A(var2, var29, var21);
                              var17.setStack(var28, var26);
                           }
                        }
                     }
                  }

                  var28++;
               }
            }

            Object var18 = var6.next();
            if ((Entity)var18 instanceof ItemEntity) {
               ItemStack var30 = ((ItemEntity)((Entity)var18)).getStack();
               if (var30 != null) {
                  boolean var19 = var30.isEmpty();
                  if (!var19) {
                     Item var10 = var30.getItem();
                     if (var10 != var2 && (var10 == var3 || var10 == var4 || var10 == var5)) {
                        boolean var20 = C(var30);
                        if (!var20) {
                           ItemStack var25 = A(var2, var30, var21);
                           ((ItemEntity)((Entity)var18)).setStack(var25);
                           ((ItemEntity)((Entity)var18)).velocityDirty = true;
                           ((ItemEntity)((Entity)var18)).velocityDirty = true;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void A(ScreenHandler var1, Generic3x3ContainerScreenHandler var2) {
      if (var2 != null && var1 != null) {
         boolean var3 = false;

         for (int var4 = 0; var4 < 9; var4++) {
            Slot var16 = var2.getSlot(var4);
            ItemStack var5 = var16.getStack();
            if (var5 != null) {
               boolean var17 = var5.isEmpty();
               if (!var17) {
                  Item var6 = var5.getItem();
                  Item var47 = this.K;
                  if (var6 != var47) {
                     Item var48 = this.L;
                     if (var6 != var48) {
                        Item var49 = this.B;
                        if (var6 != var49) {
                           var3 = true;
                           break;
                        }
                     }
                  }
               }
            }
         }

         if (!var3) {
            int var65 = var1.syncId;
            boolean var44;
            if (var1.syncId != this.F) {
               var44 = true;
            } else {
               var44 = false;
            }

            boolean var18;
            if (this.E != this.C) {
               var18 = true;
            } else {
               var18 = false;
            }

            if (var44 || var18) {
               if (var18 && !var44) {
                  for (int var7 = 0; var7 < 9; var7++) {
                     ItemStack[] var19 = this.D;
                     ItemStack var20 = var19[var7];
                     if (var20 != null) {
                        Slot var8;
                        boolean var46;
                        label222: {
                           var8 = var2.getSlot(var7);
                           ItemStack var9 = var8.getStack();
                           if (var9 != null) {
                              boolean var21 = var9.isEmpty();
                              if (!var21) {
                                 boolean var22 = B(var9);
                                 if (!var22) {
                                    var46 = false;
                                    break label222;
                                 }
                              }
                           }

                           var46 = true;
                        }

                        if (var46) {
                           ItemStack[] var50 = this.D;
                           ItemStack var51 = var50[var7];
                           var8.setStack(var51);
                        }

                        ItemStack[] var23 = this.D;
                        var23[var7] = null;
                     }
                  }
               }

               this.F = var65;

               for (int var66 = 0; var66 < 9; var66++) {
                  ItemStack[] var24 = this.D;
                  var24[var66] = null;
               }

               this.C = this.E;
            }

            boolean[] var67 = new boolean[9];
            boolean[] var68 = new boolean[9];
            int var69 = 0;

            for (int var70 = 0; var70 < 9; var70++) {
               boolean var45;
               label206: {
                  Slot var40 = var2.getSlot(var70);
                  ItemStack var72 = var40.getStack();
                  if (var72 != null) {
                     boolean var41 = var72.isEmpty();
                     if (!var41) {
                        boolean var42 = B(var72);
                        if (!var42) {
                           var45 = true;
                           break label206;
                        }
                     }
                  }

                  var45 = false;
               }

               boolean var64;
               label200: {
                  if (!var45) {
                     ItemStack[] var59 = this.D;
                     ItemStack var60 = var59[var70];
                     if (var60 == null) {
                        var64 = false;
                        break label200;
                     }
                  }

                  var64 = true;
               }

               boolean var63;
               label195: {
                  var67[var70] = var64;
                  if (!var45) {
                     ItemStack[] var61 = this.D;
                     ItemStack var62 = var61[var70];
                     if (var62 == null) {
                        var63 = true;
                        break label195;
                     }
                  }

                  var63 = false;
               }

               var68[var70] = var63;
               boolean var43 = var68[var70];
               if (var43) {
                  var69++;
               }
            }

            boolean[] var71 = this.A(var68, var69);

            for (int var10 = 0; var10 < 9; var10++) {
               Slot var11;
               ItemStack var12;
               boolean var27;
               label185: {
                  var11 = var2.getSlot(var10);
                  var12 = var11.getStack();
                  if (var12 != null) {
                     boolean var25 = var12.isEmpty();
                     if (!var25) {
                        boolean var26 = B(var12);
                        if (!var26) {
                           var27 = false;
                           break label185;
                        }
                     }
                  }

                  var27 = true;
               }

               boolean var13 = var27;
               boolean var28 = var71[var10];
               if (var28) {
                  if (!var27) {
                     ItemStack[] var29 = this.D;
                     ItemStack var30 = var29[var10];
                     if (var30 == null) {
                        ItemStack[] var31 = this.D;
                        ItemStack var57 = var12.copy();
                        var31[var10] = var57;
                     }
                  }

                  if (!var27) {
                     ItemStack var52 = ItemStack.EMPTY;
                     var11.setStack(var52);
                  }
               } else {
                  ItemStack[] var32 = this.D;
                  ItemStack var33 = var32[var10];
                  if (var33 != null) {
                     if (var27) {
                        ItemStack[] var53 = this.D;
                        ItemStack var54 = var53[var10];
                        var11.setStack(var54);
                     }

                     boolean var39;
                     label175: {
                        ItemStack[] var34 = this.D;
                        var34[var10] = null;
                        ItemStack var73 = var11.getStack();
                        if (var73 != null) {
                           boolean var35 = var73.isEmpty();
                           if (!var35) {
                              boolean var36 = B(var73);
                              if (!var36) {
                                 var39 = false;
                                 break label175;
                              }
                           }
                        }

                        var39 = true;
                     }

                     var13 = var39;
                  }

                  Item var14 = this.A(var10);
                  if (var14 != null) {
                     Item var55 = Items.AIR;
                     if (var14 != var55) {
                        boolean var37 = var67[var10];
                        if (!var37 && var13) {
                           ItemStack var15 = new ItemStack(var14, 1);
                           ComponentType var56 = DataComponentTypes.CUSTOM_NAME;
                           Text var58 = J;
                           Object var38 = var15.set(var56, var58);
                           var11.setStack(var15);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private DispenserRoles.RigSide D(int var1) {
      if (var1 == 4) {
         return DispenserRoles.RigSide.MIDDLE;
      }

      DispenserRoles.RigSide var2 = this.B(var1);
      DispenserRoles.RigSide var3;
      if (var2 != null) {
         var3 = var2;
      } else {
         var3 = DispenserRoles.RigSide.MIDDLE;
      }

      return var3;
   }

   private boolean[] A(boolean[] var1, int var2) {
      boolean[] var3 = new boolean[9];
      if (var2 <= 0) {
         return var3;
      }

      if (this.E == DispenserRoles.RigSide.MIDDLE) {
         var3[4] = true;
         return var3;
      }

      int[] var4 = this.A(this.E);
      if (var4.length == 0) {
         return var3;
      }

      boolean[] var5 = new boolean[9];

      for (int var6 = 0; var6 < 9; var6++) {
         boolean var11 = var1[var6];
         if (var11) {
            DispenserRoles.RigSide var8 = this.D(var6);
            DispenserRoles.RigSide var14 = this.E;
            int var18 = var6;
            if (var8 != var14) {
               int var9 = this.B(var6, var8);
               if (var9 < 0) {
                  var9 = 0;
               }

               int var16 = var4.length - 1;
               int var15 = Math.min(var9, var16);
               int var12 = var4[var15];
               var18 = var12;
            }

            int var19 = this.A(var18, var5, var4);
            var5[var19] = true;
            var3[var19] = true;
         }
      }

      boolean var17 = false;

      for (int var7 = 0; var7 < 9; var7++) {
         boolean var10 = var3[var7];
         if (var10) {
            var17 = true;
            break;
         }
      }

      if (!var17 && var4.length > 0) {
         int var13 = var4[0];
         var3[var13] = true;
      }

      return var3;
   }

   private int A(int var1, boolean[] var2, int[] var3) {
      if (var3 != null && var3.length != 0) {
         if (!var2[var1]) {
            return var1;
         }

         int var4 = 0;

         for (int var5 = 0; var5 < var3.length; var5++) {
            int var7 = var3[var5];
            if (var7 == var1) {
               var4 = var5;
               break;
            }
         }

         for (int var13 = 1; var13 < var3.length; var13++) {
            int var10 = var4 + var13;
            int var11 = var10 % var3.length;
            int var8 = var3[var11];
            int var6 = var8;
            int var12 = var6;
            boolean var9 = var2[var12];
            if (!var9) {
               return var6;
            }
         }

         return var1;
      } else {
         return var1;
      }
   }

   private int B(int var1, DispenserRoles.RigSide var2) {
      if (var2 == DispenserRoles.RigSide.MIDDLE) {
         return 0;
      }

      int[] var3 = this.A(var2);

      for (int var4 = 0; var4 < var3.length; var4++) {
         int var5 = var3[var4];
         if (var5 == var1) {
            return var4;
         }
      }

      return -1;
   }

   private Item A(int var1) {
      if (var1 == 4) {
         return this.B;
      }

      DispenserRoles.RigSide var2 = this.B(var1);
      if (var2 == null) {
         return null;
      }

      return switch (var2) {
         case FIRST -> this.K;
         case SECOND -> this.L;
         case MIDDLE -> this.B;
         default -> {
            MatchException var3 = new MatchException(null, null);
            throw var3;
         }
      };
   }

   public static ItemStack A(Item var0, ItemStack var1, boolean var2) {
      ItemStack var3 = new ItemStack(var0, 1);
      if (var2) {
         Object var4 = var1.get(DataComponentTypes.CUSTOM_NAME);
         if ((Text)var4 != null) {
            Object var5 = var3.set(DataComponentTypes.CUSTOM_NAME, (Text)var4);
         }
      }

      return var3;
   }

   private static boolean C(ItemStack var0) {
      String var1 = var0.getName().getString().toLowerCase();
      boolean var2;
      if (!var1.contains("[host]") && !var1.contains("[viewer]")) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private static boolean B(ItemStack var0) {
      Object var1 = var0.get(DataComponentTypes.CUSTOM_NAME);
      boolean var2;
      if ((Text)var1 != null && "\u200b".equals(((Text)var1).getString())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   static {
      DispenserRoles var0 = new DispenserRoles();
      N = var0;
      int[] var1 = new int[]{0, 1, 3, 6};
      A = var1;
      int[] var2 = new int[]{2, 5, 7, 8};
      H = var2;
   }

   public enum RigSide {
   FIRST("1st (45%)"),
   SECOND("2nd (45%)"),
   MIDDLE("Middle (10%)");

      public final String A;

      RigSide(String var3) {
         this.A = var3;
      }

      public DispenserRoles.RigSide A() {
         return switch (this) {
            case FIRST -> MIDDLE;
            case SECOND -> FIRST;
            case MIDDLE -> SECOND;
            default -> {
               MatchException var1 = new MatchException(null, null);
               throw var1;
            }
         };
      }

      private static DispenserRoles.RigSide[] B() {
         return new DispenserRoles.RigSide[]{FIRST, SECOND, MIDDLE};
      }

   }
}
