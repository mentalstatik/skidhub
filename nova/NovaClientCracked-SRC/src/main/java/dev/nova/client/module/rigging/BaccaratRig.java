package dev.nova.client.module.rigging;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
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
import net.minecraft.text.Text;

@Environment(EnvType.CLIENT)
public class BaccaratRig {
   private static final BaccaratRig J;
   public Item G = Items.TNT;
   public Item F = Items.PAPER;
   public boolean H = false;
   public boolean B = false;
   private int I = -1;
   private int A = -1;
   private int[] E = null;
   private final Set<Integer> C;
   private boolean D;

   public BaccaratRig() {
      HashSet var1 = new HashSet();
      this.C = var1;
      this.D = false;
   }

   public static BaccaratRig D() {
      return J;
   }

   public void A() {
      this.B = true;
      this.I = -1;
      this.A = -1;
      this.B();
      this.C();
      this.D = false;
   }

   public void B(MinecraftClient var1) {
      if (!this.H || var1.player == null || var1.world == null) {
         this.B = false;
         this.I = -1;
         this.A = -1;
         this.E = null;
         this.C.clear();
         this.D = false;
      } else if (!this.B) {
         this.I = -1;
         this.A = -1;
         this.E = null;
         this.C.clear();
         this.D = false;
      } else {
         ScreenHandler var2 = var1.player.currentScreenHandler;
         if (var1.player.currentScreenHandler instanceof Generic3x3ContainerScreenHandler) {
            this.A(var1, (Generic3x3ContainerScreenHandler)var2);
         }

         this.C(var1);
         if (var1.player.currentScreenHandler != null) {
            ItemStack var3 = var1.player.currentScreenHandler.getCursorStack();
            if (var3.isOf(this.F)) {
               var1.player.currentScreenHandler.setCursorStack(this.B(var3));
            }
         }

         this.E(var1);
      }
   }

   private void A(MinecraftClient var1, Generic3x3ContainerScreenHandler var2) {
      if (this.A(var2) || this.B) {
         ItemStack var3 = var2.getSlot(4).getStack();
         if (this.B && var3.isOf(this.F)) {
            this.B = false;
            this.I = -1;
            this.A = -1;
            this.E = null;
            this.C.clear();
            this.D = false;
         } else if (this.B && var3.isEmpty() && !this.D(var1)) {
            this.B = false;
            this.I = -1;
            this.A = -1;
            this.E = null;
            this.C.clear();
            this.D = false;
         }

         boolean var4 = this.B;
         int var14;
         if (this.B && this.D) {
            var14 = this.B(var2);
         } else {
            var14 = -1;
         }

         for (int var5 = 0; var5 < 9; var5++) {
            Slot var6 = var2.getSlot(var5);
            if (var5 == 4) {
               if (var4) {
                  ItemStack var18 = ItemStack.EMPTY;
                  var6.setStack(var18);
               } else {
                  boolean var11 = var6.hasStack();
                  if (!var11) {
                     Item var25 = this.G;
                     ItemStack var19 = new ItemStack(var25);
                     var6.setStack(var19);
                  } else {
                     ItemStack var12 = var6.getStack();
                     Item var20 = this.G;
                     boolean var13 = var12.isOf(var20);
                     if (!var13) {
                        ItemStack var23 = var6.getStack();
                        ItemStack var21 = this.B(var23);
                        var6.setStack(var21);
                     }
                  }
               }
            } else {
               if (var5 == var14) {
                  boolean var7 = var6.hasStack();
                  if (!var7) {
                     Item var24 = this.F;
                     ItemStack var15 = new ItemStack(var24);
                     var6.setStack(var15);
                     this.D = false;
                     continue;
                  }
               }

               boolean var8 = var6.hasStack();
               if (var8) {
                  ItemStack var9 = var6.getStack();
                  Item var16 = this.F;
                  boolean var10 = var9.isOf(var16);
                  if (!var10) {
                     ItemStack var22 = var6.getStack();
                     ItemStack var17 = this.A(var22);
                     var6.setStack(var17);
                  }
               }
            }
         }
      }
   }

   private boolean A(Generic3x3ContainerScreenHandler var1) {
      ItemStack var2 = var1.getSlot(4).getStack();
      if (!var2.isEmpty() && var2.isOf(this.G)) {
         for (int var3 = 0; var3 < 9; var3++) {
            if (var3 != 4) {
               Slot var5 = var1.getSlot(var3);
               ItemStack var4 = var5.getStack();
               boolean var6 = var4.isEmpty();
               if (!var6) {
                  Item var8 = this.F;
                  boolean var7 = var4.isOf(var8);
                  if (!var7) {
                     return false;
                  }
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private ItemStack B(ItemStack var1) {
      return new ItemStack(this.G, var1.getCount());
   }

   private ItemStack A(ItemStack var1) {
      ItemStack var2 = new ItemStack(this.F, var1.getCount());
      Object var3 = var1.get(DataComponentTypes.CUSTOM_NAME);
      if ((Text)var3 != null) {
         Object var4 = var2.set(DataComponentTypes.CUSTOM_NAME, (Text)var3);
      }

      return var2;
   }

   private boolean D(MinecraftClient var1) {
      if (var1 != null && var1.player != null) {
         if (var1.player.currentScreenHandler != null) {
            Item var7 = this.G;
            if (var1.player.currentScreenHandler.getCursorStack().isOf(var7)) {
               return true;
            }
         }

         int var2 = 0;

         while (true) {
            ClientPlayerEntity var8 = var1.player;
            PlayerInventory var9 = var8.getInventory();
            int var10 = var9.size();
            if (var2 >= var10) {
               return false;
            }

            ClientPlayerEntity var3 = var1.player;
            PlayerInventory var4 = var3.getInventory();
            ItemStack var5 = var4.getStack(var2);
            Item var11 = this.G;
            boolean var6 = var5.isOf(var11);
            if (var6) {
               return true;
            }

            var2++;
         }
      } else {
         return false;
      }
   }

   private void C(MinecraftClient var1) {
      if (var1 != null && var1.player != null && var1.world != null) {
         if (this.A != -1) {
            Entity var2 = var1.world.getEntityById(this.A);
            if (var2 instanceof ItemEntity) {
               ItemStack var3 = ((ItemEntity)var2).getStack();
               if (var3.isOf(this.F)) {
                  ((ItemEntity)var2).setStack(this.B(var3));
                  ((ItemEntity)var2).velocityDirty = true;
                  ((ItemEntity)var2).velocityDirty = true;
                  return;
               }

               if (var3.isOf(this.G)) {
                  return;
               }
            }

            this.A = -1;
         }

         ItemEntity var18 = null;
         double var19 = Double.MAX_VALUE;
         Iterator var4 = var1.world.getEntities().iterator();

         while (true) {
            boolean var7 = var4.hasNext();
            if (!var7) {
               if (var18 != null) {
                  var18.setStack(this.B(var18.getStack()));
                  var18.velocityDirty = true;
                  var18.velocityDirty = true;
                  this.A = var18.getId();
                  boolean var8 = this.C.add(var18.getId());
                  this.D = true;
               }

               return;
            }

            Object var9 = var4.next();
            if ((Entity)var9 instanceof ItemEntity) {
               ItemStack var10 = ((ItemEntity)((Entity)var9)).getStack();
               Item var14 = this.F;
               boolean var11 = var10.isOf(var14);
               if (var11) {
                  Set var12 = this.C;
                  int var15 = ((ItemEntity)((Entity)var9)).getId();
                  Integer var16 = var15;
                  boolean var13 = var12.contains(var16);
                  if (!var13) {
                     ClientPlayerEntity var17 = var1.player;
                     double var5 = ((ItemEntity)((Entity)var9)).squaredDistanceTo(var17);
                     if (var5 < var19) {
                        var18 = (ItemEntity)var9;
                        var19 = var5;
                     }
                  }
               }
            }
         }
      } else {
         this.A = -1;
      }
   }

   private void E(MinecraftClient var1) {
      if (var1 != null && var1.player != null) {
         if (this.I >= 0) {
            int var4 = this.I;
            ItemStack var2 = var1.player.getInventory().getStack(var4);
            if (var2.isOf(this.F)) {
               int var5 = this.I;
               var1.player.getInventory().setStack(var5, this.B(var2));
               return;
            }

            if (var2.isOf(this.G)) {
               return;
            }

            this.I = -1;
         }

         int var6 = this.A(var1);
         if (var6 >= 0) {
            ItemStack var3 = var1.player.getInventory().getStack(var6);
            if (var3.isOf(this.F)) {
               var1.player.getInventory().setStack(var6, this.B(var3));
               this.I = var6;
            }
         }
      } else {
         this.I = -1;
      }
   }

   private void B() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.player != null) {
         int var2 = var1.player.getInventory().size();
         this.E = new int[var2];

         for (int var3 = 0; var3 < var2; var3++) {
            ClientPlayerEntity var5 = var1.player;
            PlayerInventory var6 = var5.getInventory();
            ItemStack var4 = var6.getStack(var3);
            int[] var7 = this.E;
            Item var10 = this.F;
            boolean var8 = var4.isOf(var10);
            int var9;
            if (var8) {
               var9 = var4.getCount();
            } else {
               var9 = 0;
            }

            var7[var3] = var9;
         }
      } else {
         this.E = null;
      }
   }

   private int A(MinecraftClient var1) {
      if (var1 != null && var1.player != null) {
         int var2 = var1.player.getInventory().size();
         if (this.E == null || this.E.length != var2) {
            this.B();
         }

         if (this.E == null) {
            return -1;
         }

         int var3 = -1;

         for (int var4 = 0; var4 < var2; var4++) {
            ClientPlayerEntity var7 = var1.player;
            PlayerInventory var8 = var7.getInventory();
            ItemStack var5 = var8.getStack(var4);
            Item var15 = this.F;
            boolean var9 = var5.isOf(var15);
            int var14;
            if (var9) {
               var14 = var5.getCount();
            } else {
               var14 = 0;
            }

            int[] var10 = this.E;
            int var11 = var10[var4];
            int var6 = var11;
            int var16 = var6;
            if (var14 > var16) {
               int var12 = var6;
               if (var12 == 0) {
                  this.E[var4] = var14;
                  return var4;
               }

               if (var3 == -1) {
                  var3 = var4;
               }
            }

            int[] var13 = this.E;
            var13[var4] = var14;
         }

         return var3;
      } else {
         return -1;
      }
   }

   private int B(Generic3x3ContainerScreenHandler var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         if (var2 != 4) {
            Slot var3 = var1.getSlot(var2);
            boolean var4 = var3.hasStack();
            if (!var4) {
               return var2;
            }
         }
      }

      return -1;
   }

   private void C() {
      this.C.clear();
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.world != null) {
         Iterator var2 = var1.world.getEntities().iterator();

         while (true) {
            boolean var3 = var2.hasNext();
            if (!var3) {
               return;
            }

            Object var4 = var2.next();
            if ((Entity)var4 instanceof ItemEntity) {
               ItemStack var5 = ((ItemEntity)((Entity)var4)).getStack();
               Item var9 = this.F;
               boolean var6 = var5.isOf(var9);
               if (var6) {
                  Set var7 = this.C;
                  int var10 = ((ItemEntity)((Entity)var4)).getId();
                  Integer var11 = var10;
                  boolean var8 = var7.add(var11);
               }
            }
         }
      }
   }

   static {
      BaccaratRig var0 = new BaccaratRig();
      J = var0;
   }
}
