package dev.nova.client.module.rigging;

import com.mojang.logging.LogUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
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
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import org.slf4j.Logger;

@Environment(EnvType.CLIENT)
public class FiftyFiftyRig {
   private static final FiftyFiftyRig Q;
   private static final Logger O = LogUtils.getLogger();
   public Item M = Items.APPLE;
   public Item K = Items.DIAMOND;
   public boolean E = true;
   public boolean L = false;
   private int J = -1;
   private int H = -1;
   private boolean C = false;
   private Item I = Items.AIR;
   private final Map<Integer, ItemStack> G;
   private ItemStack D;
   private boolean N;
   private Item P;
   private int F;
   private int B;
   private int A;

   public FiftyFiftyRig() {
      HashMap var1 = new HashMap();
      this.G = var1;
      this.D = ItemStack.EMPTY;
      this.N = false;
      this.P = Items.AIR;
      this.F = 0;
      this.B = -1;
      this.A = -1;
   }

   public static FiftyFiftyRig D() {
      return Q;
   }

   public void B() {
      if (this.L) {
         this.C = true;
         this.F = 0;
         this.B = -1;
         this.A = -1;
      }
   }

   public void B(MinecraftClient var1) {
      if (this.L && var1.player != null && var1.world != null) {
         if (this.F > 0) {
            this.F--;
            if (this.F == 0) {
               this.B = -1;
               this.A = -1;
            }
         }

         Item var13;
         if (this.E) {
            var13 = this.M;
         } else {
            var13 = this.K;
         }

         Item var5;
         if (this.E) {
            var5 = this.K;
         } else {
            var5 = this.M;
         }

         Iterator var2 = var1.world.getEntities().iterator();

         while (true) {
            boolean var6 = var2.hasNext();
            if (!var6) {
               if (var1.player.currentScreenHandler != null) {
                  ItemStack var15 = var1.player.currentScreenHandler.getCursorStack();
                  this.A(var15, var13, var5);
                  if (var15.isOf(var5) && !this.C(var15)) {
                     this.B(var15);
                     var1.player.currentScreenHandler.setCursorStack(this.A(var13, var15));
                  } else if (!this.B(var15, var13, var5)) {
                     this.A(var1.player.currentScreenHandler);
                     this.P = Items.AIR;
                  }
               } else {
                  this.A((ScreenHandler)null);
                  this.P = Items.AIR;
               }

               this.A(var1, var13, var5);
               ScreenHandler var16 = var1.player.currentScreenHandler;
               if (var1.player.currentScreenHandler instanceof Generic3x3ContainerScreenHandler) {
                  this.A((Generic3x3ContainerScreenHandler)var16);

                  for (int var3 = 0; var3 < 9; var3++) {
                     Slot var7 = ((Generic3x3ContainerScreenHandler)var16).getSlot(var3);
                     ItemStack var8 = var7.getStack();
                     Item var4 = var8.getItem();
                     if (var4 == var13) {
                     }

                     if (var4 != var5) {
                     }
                  }

                  boolean var9;
                  if (!this.C && this.F <= 0) {
                     var9 = false;
                  } else {
                     var9 = true;
                  }

                  this.A(var16, (Generic3x3ContainerScreenHandler)var16, var13, var5, var9);
               } else {
                  this.A(var16);
                  this.E();
                  this.P = Items.AIR;
               }
               break;
            }

            Object var10 = var2.next();
            if ((Entity)var10 instanceof ItemEntity) {
               ItemStack var17 = ((ItemEntity)((Entity)var10)).getStack();
               boolean var11 = var17.isOf(var5);
               if (var11) {
                  boolean var12 = this.C(var17);
                  if (!var12) {
                     ItemStack var14 = this.A(var13, var17);
                     ((ItemEntity)((Entity)var10)).setStack(var14);
                     ((ItemEntity)((Entity)var10)).velocityDirty = true;
                     ((ItemEntity)((Entity)var10)).velocityDirty = true;
                  }
               }
            }
         }
      } else {
         this.D(var1);
         this.E();
         this.C = false;
         this.I = Items.AIR;
         this.P = Items.AIR;
         this.F = 0;
         this.B = -1;
         this.A = -1;
      }
   }

   public String A(MinecraftClient var1, ItemStack var2, String var3) {
      return !this.A(var1, var2) ? var3 : "";
   }

   public ItemStack A(ItemStack var1) {
      if (this.L && var1 != null && !var1.isEmpty()) {
         Item var3;
         if (this.E) {
            var3 = this.M;
         } else {
            var3 = this.K;
         }

         Item var2;
         if (this.E) {
            var2 = this.K;
         } else {
            var2 = this.M;
         }

         return var1.isOf(var2) && !this.C(var1) ? this.A(var3, var1) : var1;
      } else {
         return var1;
      }
   }

   public void A(MinecraftClient var1) {
      if (this.L && var1 != null && var1.player != null) {
         ScreenHandler var2 = var1.player.currentScreenHandler;
         if (!(var1.player.currentScreenHandler instanceof Generic3x3ContainerScreenHandler)) {
            Logger var14 = O;
            String var25;
            if (var2 == null) {
               var25 = "null";
            } else {
               var25 = var2.getClass().getName();
            }

            var14.info("50/50 quick move aborted: current screen handler is not a 3x3 container ({})", var25);
         } else {
            if (!this.C) {
               O.info("50/50 quick move continuing: spinArmed=false");
            }

            this.A((Generic3x3ContainerScreenHandler)var2);
            int var17;
            if (this.E) {
               var17 = this.J;
            } else {
               var17 = this.H;
            }

            int var6;
            if (this.E) {
               var6 = this.H;
            } else {
               var6 = this.J;
            }

            if (var17 >= 0 && var6 >= 0) {
               ItemStack var3 = var2.getCursorStack();
               Item var12;
               if (this.E) {
                  var12 = this.M;
               } else {
                  var12 = this.K;
               }

               Item var16;
               if (this.E) {
                  var16 = this.K;
               } else {
                  var16 = this.M;
               }

               if (var3.isEmpty()) {
                  Slot var4 = this.A(var2, var12, var16);
                  if (var4 == null) {
                     O.info("50/50 quick move aborted: no spoofed inventory slot found for win={}, lose={}", var12, var16);
                  } else if (var1.interactionManager == null) {
                     O.info("50/50 quick move aborted: interaction manager unavailable");
                  } else {
                     Logger var7 = O;
                     Object[] var18 = new Object[]{var4.id, var17, var6, this.E};
                     var7.info("50/50 quick move executing from inventory slot: slotId={}, winSlot={}, loseSlot={}, leftWin={}", var18);
                     var1.interactionManager.clickSlot(var2.syncId, var4.id, 0, SlotActionType.QUICK_MOVE, var1.player);
                     this.C();
                     this.P = Items.AIR;
                     this.F = 4;
                     this.B = var17;
                     this.A = var6;
                     this.C = false;
                  }
               } else if (!var3.isOf(var12)) {
                  Logger var11 = O;
                  Object[] var22 = new Object[3];
                  String var26;
                  if (var3.isEmpty()) {
                     var26 = "empty";
                  } else {
                     var26 = var3.getItem().toString();
                  }

                  var22[0] = var26;
                  int var29;
                  if (var3.isEmpty()) {
                     var29 = 0;
                  } else {
                     var29 = var3.getCount();
                  }

                  var22[1] = var29;
                  var22[2] = var12;
                  var11.info("50/50 quick move aborted: cursor item={}, count={}, expected win item={}", var22);
               } else {
                  Item var30 = this.A(var1, var3, var16);
                  int var10;
                  if (var30 == this.M) {
                     var10 = this.J;
                  } else if (var30 == this.K) {
                     var10 = this.H;
                  } else {
                     var10 = -1;
                  }

                  if (var10 < 0) {
                     Object[] var21 = new Object[]{var30, this.M, this.K};
                     O.info("50/50 quick move aborted: real item could not be mapped to tracked slot, realItem={}, leftItem={}, rightItem={}", var21);
                  } else {
                     Logger var8 = O;
                     Object[] var19 = new Object[]{var3.getItem(), var30, var10, var17, var6, this.E};
                     var8.info("50/50 quick move executing: cursorDisplayed={}, realItem={}, realSlot={}, winSlot={}, loseSlot={}, leftWin={}", var19);
                     Slot var5 = ((Generic3x3ContainerScreenHandler)var2).getSlot(var10);
                     if (var1.interactionManager == null) {
                        O.info("50/50 quick move aborted: interaction manager unavailable");
                     } else {
                        var1.interactionManager.clickSlot(var2.syncId, var5.id, 0, SlotActionType.PICKUP, var1.player);
                        var2.setCursorStack(ItemStack.EMPTY);
                        this.A();
                        this.I = Items.AIR;
                        this.C();
                        this.P = Items.AIR;
                        this.F = 4;
                        this.B = var17;
                        this.A = var6;
                        this.C = false;
                        Logger var9 = O;
                        Object[] var20 = new Object[]{var30, var17, var6, this.C};
                        var9.info("50/50 quick move reset board view: realItem={}, winSlot={}, loseSlot={}, spinArmed={}", var20);
                     }
                  }
               }
            } else {
               Logger var13 = O;
               Object[] var23 = new Object[]{this.J, this.H, this.E};
               var13.info("50/50 quick move aborted: tracked slots invalid, leftSlot={}, rightSlot={}, leftWin={}", var23);
            }
         }
      } else {
         Logger var15 = O;
         Object[] var24 = new Object[]{this.L, null, null};
         boolean var28;
         if (var1 == null) {
            var28 = true;
         } else {
            var28 = false;
         }

         var24[1] = var28;
         boolean var27;
         if (var1 != null && var1.player != null) {
            var27 = false;
         } else {
            var27 = true;
         }

         var24[2] = var27;
         var15.info("50/50 quick move aborted: enabled={}, clientNull={}, playerNull={}", var24);
      }
   }

   private Slot A(ScreenHandler var1, Item var2, Item var3) {
      if (var1 == null) {
         return null;
      }

      int var4 = 9;

      Object var7;
      while (true) {
         DefaultedList var11 = var1.slots;
         int var12 = var11.size();
         if (var4 >= var12) {
            return null;
         }

         DefaultedList var6 = var1.slots;
         var7 = var6.get(var4);
         ItemStack var5 = ((Slot)var7).getStack();
         boolean var8 = var5.isEmpty();
         if (!var8) {
            boolean var9 = var5.isOf(var2);
            if (var9) {
               break;
            }

            boolean var10 = var5.isOf(var3);
            if (var10) {
               break;
            }
         }

         var4++;
      }

      return (Slot)var7;
   }

   private void A(ScreenHandler var1, Generic3x3ContainerScreenHandler var2, Item var3, Item var4, boolean var5) {
      int var14;
      if (this.E) {
         var14 = this.J;
      } else {
         var14 = this.H;
      }

      int var12;
      if (this.E) {
         var12 = this.H;
      } else {
         var12 = this.J;
      }

      if (var14 >= 0 && var12 >= 0) {
         Slot var6 = var2.getSlot(var14);
         Slot var7 = var2.getSlot(var12);
         ItemStack var8 = var1.getCursorStack();
         boolean var9;
         if (!var8.isEmpty() && var8.isOf(var3)) {
            var9 = true;
         } else {
            var9 = false;
         }

         boolean var13;
         if (var6.hasStack() && var6.getStack().isOf(var3)) {
            var13 = true;
         } else {
            var13 = false;
         }

         boolean var10;
         if (var7.hasStack() && var7.getStack().isOf(var4)) {
            var10 = true;
         } else {
            var10 = false;
         }

         if (var13 && var10) {
            boolean var11;
            if (this.F > 0 && var14 == this.B) {
               var11 = true;
            } else {
               var11 = false;
            }

            boolean var15;
            if (this.F > 0 && var12 == this.A) {
               var15 = true;
            } else {
               var15 = false;
            }

            if (this.C && this.F <= 0) {
               var6.setStack(ItemStack.EMPTY);
               if (!this.C(var7.getStack())) {
                  var7.setStack(this.A(var3, var7.getStack()));
               }
            } else if (var11) {
               ItemStack var16 = new ItemStack(var3, 1);
               var6.setStack(var16);
               if (var15) {
                  var7.setStack(ItemStack.EMPTY);
               }
            } else {
               if (var9 || var5) {
                  var6.setStack(ItemStack.EMPTY);
                  if (!this.C(var7.getStack())) {
                     var7.setStack(this.A(var3, var7.getStack()));
                  }
               }
            }
         }
      }
   }

   private boolean A(MinecraftClient var1, ItemStack var2) {
      if (this.L && var1 != null && var1.player != null && !var2.isEmpty() && var2.getCount() > 1) {
         if (!(var1.player.currentScreenHandler instanceof Generic3x3ContainerScreenHandler var3)) {
            return false;
         } else {
            this.A((Generic3x3ContainerScreenHandler)var1.player.currentScreenHandler);
            int[] var4 = new int[]{this.J, this.H};

            for (int var5 = 0; var5 < var4.length; var5++) {
               int var7 = var4[var5];
               int var6 = var7;
               int var8 = var6;
               if (var8 >= 0) {
                  int var9 = var6;
                  if (var9 < 9) {
                     int var12 = var6;
                     Slot var10 = var3.getSlot(var12);
                     ItemStack var11 = var10.getStack();
                     if (var11 == var2) {
                        return true;
                     }
                  }
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private void A(Generic3x3ContainerScreenHandler var1) {
      this.J = this.A(var1, this.M, this.J);
      this.H = this.A(var1, this.K, this.H);
   }

   private int A(Generic3x3ContainerScreenHandler var1, Item var2, int var3) {
      if (var3 >= 0 && var3 < 9) {
         ItemStack var4 = var1.getSlot(var3).getStack();
         if (var4.isOf(var2)) {
            return var3;
         }

         if (var4.isEmpty()) {
            return var3;
         }
      }

      for (int var8 = 0; var8 < 9; var8++) {
         Slot var5 = var1.getSlot(var8);
         ItemStack var6 = var5.getStack();
         boolean var7 = var6.isOf(var2);
         if (var7) {
            return var8;
         }
      }

      return var3 >= 0 && var3 < 9 ? var3 : -1;
   }

   private void E() {
      this.J = -1;
      this.H = -1;
   }

   private void A(MinecraftClient var1, Item var2, Item var3) {
      ItemStack var6;
      if (var1.player.currentScreenHandler != null) {
         var6 = var1.player.currentScreenHandler.getCursorStack();
      } else {
         var6 = ItemStack.EMPTY;
      }

      int var4 = 0;

      while (true) {
         ClientPlayerEntity var21 = var1.player;
         PlayerInventory var22 = var21.getInventory();
         int var23 = var22.size();
         if (var4 >= var23) {
            return;
         }

         label46: {
            ClientPlayerEntity var7 = var1.player;
            PlayerInventory var8 = var7.getInventory();
            ItemStack var5 = var8.getStack(var4);
            Map var9 = this.G;
            Integer var24 = var4;
            Object var10 = var9.get(var24);
            if ((ItemStack)var10 != null) {
               boolean var11 = this.A(var5, (ItemStack)var10, var6, var2);
               if (var11) {
                  Item var25 = ((ItemStack)var10).getItem();
                  this.P = var25;
                  Map var12 = this.G;
                  Integer var26 = var4;
                  Object var13 = var12.remove(var26);
                  break label46;
               }
            }

            boolean var14 = var5.isOf(var3);
            if (var14) {
               boolean var15 = this.C(var5);
               if (!var15) {
                  Map var17 = this.G;
                  Integer var27 = var4;
                  Function var28 = var1x -> var5.copy();
                  Object var18 = var17.computeIfAbsent(var27, var28);
                  ClientPlayerEntity var19 = var1.player;
                  PlayerInventory var20 = var19.getInventory();
                  ItemStack var29 = this.A(var2, var5);
                  var20.setStack(var4, var29);
                  break label46;
               }
            }

            boolean var16 = this.B(var5, var2, var3);
            if (!var16) {
               this.A(var1, var4);
            }
         }

         var4++;
      }
   }

   private void C(MinecraftClient var1) {
      if (var1 != null && var1.player != null && !this.G.isEmpty()) {
         Object[] var5 = this.G.keySet().toArray(Integer[]::new);

         for (int var3 = 0; var3 < ((Integer[])var5).length; var3++) {
            Integer var6 = ((Integer[])var5)[var3];
            Integer var4 = var6;
            Integer var2 = var4;
            int var7 = var2;
            this.A(var1, var7);
         }
      }
   }

   private void A(MinecraftClient var1, int var2) {
      if (var1 != null && var1.player != null) {
         Object var3 = this.G.remove(var2);
         if ((ItemStack)var3 != null) {
            var1.player.getInventory().setStack(var2, ((ItemStack)var3).copy());
         }
      }
   }

   private void B(ItemStack var1) {
      if (!this.N) {
         this.D = var1.copy();
         this.N = true;
         O.info("50/50 cursor spoof backup captured: realItem={}, displayedItem={}", this.D.getItem(), var1.getItem());
      }
   }

   private void A(ScreenHandler var1) {
      if (this.N) {
         if (var1 != null) {
            var1.setCursorStack(this.D.copy());
         }

         this.D = ItemStack.EMPTY;
         this.N = false;
      }
   }

   private void A() {
      this.D = ItemStack.EMPTY;
      this.N = false;
   }

   private void D(MinecraftClient var1) {
      this.C(var1);
      ScreenHandler var2;
      if (var1 != null && var1.player != null) {
         var2 = var1.player.currentScreenHandler;
      } else {
         var2 = null;
      }

      this.A(var2);
   }

   private void C() {
      this.G.clear();
   }

   private boolean B(ItemStack var1, Item var2, Item var3) {
      boolean var4;
      if (!var1.isEmpty() && var1.isOf(var2) && !this.C(var1) && var3 != var2) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   private Item A(MinecraftClient var1, ItemStack var2, Item var3) {
      if (this.N && !this.D.isEmpty()) {
         return this.D.getItem();
      } else if (this.P != Items.AIR) {
         return this.P;
      } else {
         Item var4 = this.B(var1, var2, var3);
         if (var4 != Items.AIR) {
            return var4;
         } else {
            return this.I != Items.AIR ? this.I : var2.getItem();
         }
      }
   }

   private Item B(MinecraftClient var1, ItemStack var2, Item var3) {
      if (var1 != null && var1.player != null && !this.G.isEmpty() && !var2.isEmpty()) {
         Iterator var4 = this.G.entrySet().iterator();

         Object var7;
         Object var8;
         while (true) {
            boolean var6 = var4.hasNext();
            if (!var6) {
               return Items.AIR;
            }

            var7 = var4.next();
            var8 = ((Entry)var7).getValue();
            boolean var9 = ((ItemStack)var8).isEmpty();
            if (!var9) {
               Item var10 = ((ItemStack)var8).getItem();
               if (var10 == var3) {
                  boolean var19;
                  label86: {
                     ClientPlayerEntity var11 = var1.player;
                     PlayerInventory var12 = var11.getInventory();
                     Object var20 = ((Entry)var7).getKey();
                     int var21 = (Integer)var20;
                     ItemStack var5 = var12.getStack(var21);
                     boolean var13 = var5.isEmpty();
                     if (!var13) {
                        int var14 = var5.getCount();
                        int var22 = ((ItemStack)var8).getCount();
                        label61:
                        if (var14 >= var22) {
                           Item var23 = var2.getItem();
                           boolean var15 = var5.isOf(var23);
                           if (var15) {
                              boolean var16 = ItemStack.areEqual(var5, (ItemStack)var8);
                              if (!var16) {
                                 break label61;
                              }
                           }

                           var19 = false;
                           break label86;
                        }
                     }

                     var19 = true;
                  }

                  if (var19) {
                     break;
                  }

                  boolean var24 = this.E;
                  Item var25;
                  if (var24) {
                     var25 = this.M;
                  } else {
                     var25 = this.K;
                  }

                  boolean var17 = var2.isOf(var25);
                  if (var17) {
                     break;
                  }
               }
            }
         }

         Logger var18 = O;
         Object[] var26 = new Object[]{((Entry)var7).getKey(), ((ItemStack)var8).getItem(), var2.getItem()};
         var18.info("50/50 resolved real cursor item from spoofed inventory slot {}: original={}, displayed={}", var26);
         return ((ItemStack)var8).getItem();
      } else {
         return Items.AIR;
      }
   }

   private boolean A(ItemStack var1, ItemStack var2, ItemStack var3, Item var4) {
      if (var2 == null || var2.isEmpty() || var3.isEmpty() || !var3.isOf(var4)) {
         return false;
      }

      if (var1.isEmpty()) {
         return true;
      }

      boolean var5;
      if (var1.getCount() < var2.getCount()) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   private void A(ItemStack var1, Item var2, Item var3) {
      if (var1 != null && !var1.isEmpty()) {
         Item var4 = var1.getItem();
         if (var4 == var3 && !this.C(var1)) {
            this.I = var3;
            O.info("50/50 cursor tracking captured real loser item: {}", var3);
         } else {
            if (this.I == Items.AIR && var4 == var2) {
               this.I = var2;
               O.info("50/50 cursor tracking defaulted to winner item: {}", var2);
            }
         }
      } else {
         if (this.I != Items.AIR) {
            O.info("50/50 cursor tracking cleared");
         }

         this.I = Items.AIR;
      }
   }

   public ItemStack A(Item var1, ItemStack var2) {
      ItemStack var3 = new ItemStack(var1, var2.getCount());
      Object var4 = var2.get(DataComponentTypes.CUSTOM_NAME);
      if ((Text)var4 != null) {
         Object var5 = var3.set(DataComponentTypes.CUSTOM_NAME, (Text)var4);
      }

      return var3;
   }

   private boolean C(ItemStack var1) {
      String var2 = var1.getName().getString().toLowerCase();
      if (!var2.contains("[host]") && !var2.contains("[viewer]")) {
         String var3 = var2.replaceAll("[^0-9]", "");
         if (!var3.isEmpty()) {
            label46: {
               int var4;
               try {
                  var4 = Integer.parseInt(var3);
                  if (var4 >= 1 && var4 <= 10) {
                     break label46;
                  }
               } catch (NumberFormatException var8) {
                  return false;
               }

               try {
                  if (var4 != 11) {
                     return false;
                  }
               } catch (NumberFormatException var7) {
                  return false;
               }
            }

            try {
               return true;
            } catch (NumberFormatException var6) {
            }
         }

         return false;
      } else {
         return true;
      }
   }

   static {
      FiftyFiftyRig var0 = new FiftyFiftyRig();
      Q = var0;
   }
}
