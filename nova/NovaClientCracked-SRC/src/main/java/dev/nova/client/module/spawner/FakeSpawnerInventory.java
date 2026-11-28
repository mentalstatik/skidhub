package dev.nova.client.module.spawner;

import dev.nova.client.config.NovaSettings;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public final class FakeSpawnerInventory {
   private static final String F = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀsᴛᴜᴠᴡxʏᴢ";
   private static final int N = 5046092;
   private static final int D = 45;
   private static final int A = 45;
   private static final int J = 48;
   private static final int E = 49;
   private static final int L = 50;
   private static final int G = 53;
   private static GenericContainerScreen M;
   private static SimpleInventory H;
   private static BlockPos K;
   private static int C;
   private static int I;
   private static int B;

   private FakeSpawnerInventory() {
   }

   public static void C() {
   }

   public static void A(BlockPos var0) {
   }

   private static void A(BlockPos var0, int var1) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      if (var4.player != null) {
         int var15;
         if (var0 == null) {
            var15 = Math.max(1, NovaSettings.getFakeSkeletonSpawnerCount());
         } else {
            var15 = Math.max(1, NovaSettings.G(var0));
         }

         long var5 = NovaSettings.J(var0);
         FakeSpawnerInventory.SpawnerInventoryLayout var7 = A(var0, var15, Math.max(0L, System.currentTimeMillis() - var5));
         List var8 = B(var7);
         int var9 = Math.max(1, (int)Math.ceil(var8.size() / 45.0));
         int var10 = Math.max(0, Math.min(var9 - 1, var1));
         SimpleInventory var11 = new SimpleInventory(54);
         int var12 = var10 * 45;

         for (int var13 = 0; var13 < 45; var13++) {
            int var3 = var12 + var13;
            int var16 = var8.size();
            if (var3 >= var16) {
               break;
            }

            Object var17 = var8.get(var3);
            var11.setStack(var13, (ItemStack)var17);
         }

         if (var10 > 0) {
            ItemStack var18 = new ItemStack(Items.ARROW);
            var11.setStack(45, A(var18, A("PREVIOUS", 5046092), List.of(A("Click to go to the previous page", Formatting.WHITE))));
         }

         ItemStack var19 = new ItemStack(Items.GOLD_INGOT);
         var11.setStack(
            48,
            A(
               var19,
               Text.literal("Sell All").styled(var0x -> var0x.withColor(Formatting.WHITE).withItalic(false).withBold(false)),
               List.of(Text.literal("Click to sell all loot").styled(var0x -> var0x.withColor(Formatting.GRAY).withItalic(true).withBold(false)))
            )
         );
         ItemStack var20 = new ItemStack(Items.SKELETON_SKULL);
         String var23;
         if (var15 == 1) {
            var23 = "";
         } else {
            var23 = "s";
         }

         var11.setStack(49, A(var20, A(A(var15 + " skeleton spawner" + var23), 5046092), A(var7)));
         ItemStack var21 = new ItemStack(Items.DROPPER);
         var11.setStack(
            50,
            A(
               var21,
               Text.literal("Drop Loot").styled(var0x -> var0x.withColor(Formatting.WHITE).withItalic(false).withBold(false)),
               List.of(Text.literal("Click to drop all loot on the page").styled(var0x -> var0x.withColor(Formatting.GRAY).withItalic(true).withBold(false)))
            )
         );
         if (var10 + 1 < var9) {
            ItemStack var22 = new ItemStack(Items.ARROW);
            var11.setStack(53, A(var22, A("NEXT", 5046092), List.of(A("Click to go to the next page", Formatting.WHITE))));
         }

         PlayerInventory var25 = var4.player.getInventory();
         GenericContainerScreenHandler var14 = GenericContainerScreenHandler.createGeneric9x6(0, var25, var11);
         GenericContainerScreen var2;
         String var24;
         if (var15 == 1) {
            var24 = "";
         } else {
            var24 = "s";
         }

         var2 = new GenericContainerScreen(var14, var25, Text.literal(var15 + " " + A("skeleton spawner" + var24)));
         M = var2;
         H = var11;
         K = var0;
         C = var10;
         var4.setScreen(var2);
      }
   }

   public static boolean A(Object var0, Slot var1, int var2, int var3, SlotActionType var4) {
      return false;
   }

   private static void A(int var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.player != null && H != null && var0 >= 0 && var0 < 45) {
         ItemStack var2 = H.getStack(var0);
         if (var2 != null && !var2.isEmpty()) {
            ItemStack var3 = var2.copy();
            int var4 = Math.max(0, Math.max(0, var3.getCount()) - A(var1.player.getInventory(), var3));
            if (var4 > 0) {
               NovaSettings.A(K, var2, var4);
               A(var2, var4);
               int var5 = Math.max(0, var2.getCount() - var4);
               if (var5 <= 0) {
                  H.setStack(var0, ItemStack.EMPTY);
               } else {
                  var2.setCount(var5);
                  H.setStack(var0, var2);
               }

               if (D()) {
                  NovaSettings.I(K);
               }

               H.markDirty();
            }
         }
      }
   }

   private static void A() {
      A(Items.BONE);
      A(Items.ARROW);
      B();
   }

   private static void A(Item var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.player != null && H != null && var0 != null) {
         boolean var8;
         if (var0 == Items.BONE) {
            var8 = true;
         } else {
            var8 = false;
         }

         boolean var17;
         if (var0 == Items.ARROW) {
            var17 = true;
         } else {
            var17 = false;
         }

         if (!var8 && !var17) {
            for (int var2 = 0; var2 < 45; var2++) {
               SimpleInventory var9 = H;
               ItemStack var5 = var9.getStack(var2);
               if (var5 != null) {
                  boolean var10 = var5.isEmpty();
                  if (!var10) {
                     boolean var11 = var5.isOf(var0);
                     if (var11) {
                        ItemStack var3 = var5.copy();
                        int var22 = var3.getCount();
                        int var18 = Math.max(0, var22);
                        ClientPlayerEntity var23 = var1.player;
                        PlayerInventory var24 = var23.getInventory();
                        int var25 = A(var24, var3);
                        int var19 = var18 - var25;
                        int var4 = Math.max(0, var19);
                        if (var4 > 0) {
                           BlockPos var12 = K;
                           NovaSettings.A(var12, var5, var4);
                           A(var5, var4);
                           int var20 = var5.getCount();
                           int var21 = var20 - var4;
                           int var6 = Math.max(0, var21);
                           if (var6 <= 0) {
                              SimpleInventory var13 = H;
                              ItemStack var26 = ItemStack.EMPTY;
                              var13.setStack(var2, var26);
                           } else {
                              var5.setCount(var6);
                              SimpleInventory var14 = H;
                              var14.setStack(var2, var5);
                           }
                        }
                     }
                  }
               }
            }

            H.markDirty();
         } else {
            int var15;
            if (K == null) {
               var15 = Math.max(1, NovaSettings.getFakeSkeletonSpawnerCount());
            } else {
               var15 = Math.max(1, NovaSettings.G(K));
            }

            long var27 = NovaSettings.J(K);
            FakeSpawnerInventory.SpawnerInventoryLayout var29 = A(K, var15, Math.max(0L, System.currentTimeMillis() - var27));
            int var16;
            if (var8) {
               var16 = var29.component1();
            } else {
               var16 = var29.component2();
            }

            if (var16 > 0) {
               ItemStack var30 = new ItemStack(var0, var16);
               int var7 = Math.max(0, var16 - A(var1.player.getInventory(), var30));
               if (var7 > 0) {
                  NovaSettings.A(K, var30, var7);
                  A(var30, var7);
               }
            }
         }
      }
   }

   private static void B() {
      int var3;
      if (K == null) {
         var3 = Math.max(1, NovaSettings.getFakeSkeletonSpawnerCount());
      } else {
         var3 = Math.max(1, NovaSettings.G(K));
      }

      long var0 = NovaSettings.J(K);
      FakeSpawnerInventory.SpawnerInventoryLayout var2 = A(K, var3, Math.max(0L, System.currentTimeMillis() - var0));
      if (var2.component1() <= 0 && var2.component2() <= 0) {
         NovaSettings.I(K);
      }

      A(K, C);
   }

   private static boolean D() {
      if (H == null) {
         return true;
      }

      for (int var0 = 0; var0 < 45; var0++) {
         SimpleInventory var2 = H;
         ItemStack var1 = var2.getStack(var0);
         if (var1 != null) {
            boolean var3 = var1.isEmpty();
            if (!var3) {
               return false;
            }
         }
      }

      return true;
   }

   private static int A(PlayerInventory var0, ItemStack var1) {
      if (var0 != null && var1 != null && !var1.isEmpty()) {
         int var3 = Math.max(0, var1.getCount());

         for (int var2 = 0; var2 < 36 && var3 > 0; var2++) {
            ItemStack var5 = var0.getStack(var2);
            if (var5 != null) {
               boolean var7 = var5.isEmpty();
               if (!var7) {
                  Item var12 = var1.getItem();
                  boolean var8 = var5.isOf(var12);
                  if (var8) {
                     int var16 = var5.getCount();
                     int var13 = 64 - var16;
                     int var4 = Math.max(0, var13);
                     if (var4 > 0) {
                        int var6 = Math.min(var4, var3);
                        int var14 = var5.getCount();
                        int var15 = var14 + var6;
                        var5.setCount(var15);
                        var0.setStack(var2, var5);
                        int var9 = var3 - var6;
                        var3 = var9;
                     }
                  }
               }
            }
         }

         while (var3 > 0) {
            int var17 = -1;
            int var20 = 0;

            while (var20 < 36) {
               ItemStack var18 = var0.getStack(var20);
               if (var18 != null) {
                  boolean var10 = var18.isEmpty();
                  if (!var10) {
                     var20++;
                     continue;
                  }
               }

               var17 = var20;
               break;
            }

            if (var17 < 0) {
               break;
            }

            int var21 = Math.min(64, var3);
            ItemStack var19 = var1.copy();
            var19.setCount(var21);
            var0.setStack(var17, var19);
            int var11 = var3 - var21;
            var3 = var11;
         }

         var0.markDirty();
         return Math.max(0, var3);
      } else {
         return 0;
      }
   }

   private static void A(ItemStack var0, int var1) {
      if (var0 != null && !var0.isEmpty() && var1 > 0) {
         if (var0.isOf(Items.BONE)) {
            I += var1;
         } else {
            if (var0.isOf(Items.ARROW)) {
               B += var1;
            }
         }
      }
   }

   private static boolean A(Slot var0, int var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.player != null && var2.world != null && var0 != null) {
         ItemStack var3 = var0.getStack();
         if (var3 != null && !var3.isEmpty()) {
            boolean var4 = var3.isOf(Items.BONE);
            boolean var5 = var3.isOf(Items.ARROW);
            if (!var4 && !var5) {
               return false;
            }

            int var11;
            if (var4) {
               var11 = I;
            } else {
               var11 = B;
            }

            if (var11 <= 0) {
               return false;
            }

            int var10;
            if (var1 == 1) {
               var10 = Math.max(1, var3.getCount());
            } else {
               var10 = 1;
            }

            int var6 = Math.min(Math.max(1, var10), Math.min(var3.getCount(), var11));
            ItemStack var7 = var3.copy();
            var7.setCount(var6);
            int var8 = Math.max(0, var3.getCount() - var6);
            if (var8 <= 0) {
               var0.setStackNoCallbacks(ItemStack.EMPTY);
            } else {
               var3.setCount(var8);
               var0.setStackNoCallbacks(var3);
            }

            var0.markDirty();
            var2.player.getInventory().markDirty();
            if (var4) {
               I = Math.max(0, I - var6);
            } else {
               B = Math.max(0, B - var6);
            }

            ItemEntity var9 = A(var7, var2.world);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean A(boolean var0) {
      return false;
   }

   private static ItemEntity A(ItemStack var0, ClientWorld var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.player != null && var1 != null && var0 != null && !var0.isEmpty()) {
         ItemEntity var3 = new ItemEntity(var1, var2.player.getX(), var2.player.getY() + 0.9, var2.player.getZ(), var0.copy());
         float var4 = var2.player.getPitch() * (float) (Math.PI / 180.0);
         float var5 = var2.player.getYaw() * (float) (Math.PI / 180.0);
         var3.setVelocity(
            MathHelper.sin(var5) * MathHelper.cos(var4) * 0.3F, MathHelper.sin(var4) * 0.3F + 0.1F, MathHelper.cos(var5) * MathHelper.cos(var4) * 0.3F
         );
         var1.addEntity(var3);
         return var3;
      } else {
         return null;
      }
   }

   private static FakeSpawnerInventory.SpawnerInventoryLayout A(BlockPos var0, int var1, long var2) {
      int var4 = Math.max(1, var1);
      long var5 = Math.max(0L, var2 - 30000L);
      double var7 = var5 / 60000.0;
      double var9 = C(var4);
      int var11 = Math.max(0, (int)Math.floor(var9 * var7));
      int var12 = Math.max(0, (int)Math.floor(var9 * 0.45 * var7));
      int var13 = NovaSettings.E(var0);
      int var14 = NovaSettings.B(var0);
      int var15 = Math.max(0, var11 - var13);
      int var16 = Math.max(0, var12 - var14);
      return new FakeSpawnerInventory.SpawnerInventoryLayout(
         var15, var16, Math.min(100, (int)(((long)var15 + var16) * 100.0 / Math.max(64L, 64L * (10L * var4 + 4L * var4)))), var4 * 1315423911L ^ var5 / 1000L
      );
   }

   private static double C(int var0) {
      return 123.75;
   }

   private static List<ItemStack> B(FakeSpawnerInventory.SpawnerInventoryLayout var0) {
      ArrayList var6 = new ArrayList();
      int var7 = var0.component1();
      if (var7 > 0) {
         int var5 = var7 / 64;
         int var4 = var7 % 64;

         for (int var3 = 0; var3 < var5; var3++) {
            Item var1 = Items.BONE;
            ItemStack var12 = new ItemStack(var1, 64);
            boolean var8 = var6.add(var12);
         }

         if (var4 > 0) {
            ItemStack var13 = new ItemStack(Items.BONE, var4);
            boolean var9 = var6.add(var13);
         }
      }

      int var2 = var0.component2();
      if (var2 > 0) {
         int var19 = var2 / 64;
         int var18 = var2 % 64;

         for (int var17 = 0; var17 < var19; var17++) {
            Item var16 = Items.ARROW;
            ItemStack var14 = new ItemStack(var16, 64);
            boolean var10 = var6.add(var14);
         }

         if (var18 > 0) {
            ItemStack var15 = new ItemStack(Items.ARROW, var18);
            boolean var11 = var6.add(var15);
         }
      }

      return var6;
   }

   private static ItemStack A(ItemStack var0, Text var1, List<Text> var2) {
      Object var3 = var0.set(DataComponentTypes.CUSTOM_NAME, var1);
      ComponentType var5 = DataComponentTypes.LORE;
      LoreComponent var6 = new LoreComponent(var2);
      Object var4 = var0.set(var5, var6);
      return var0;
   }

   private static String B(int var0) {
      if (var0 >= 1000) {
         double var1 = var0 / 1000.0;
         String var5;
         if (var1 >= 10.0) {
            Locale var3 = Locale.ROOT;
            Object[] var6 = new Object[]{var1};
            var5 = String.format(var3, "%.0fk", var6);
         } else {
            Locale var4 = Locale.ROOT;
            Object[] var7 = new Object[]{var1};
            var5 = String.format(var4, "%.1fk", var7);
         }

         return var5.replace(".0k", "k");
      } else {
         return Integer.toString(var0);
      }
   }

   private static MutableText A(String var0, Formatting var1) {
      return Text.literal(var0).styled(var1x -> var1x.withColor(var1).withItalic(false));
   }

   private static MutableText A(String var0, int var1) {
      return Text.literal(var0).styled(var1x -> var1x.withColor(TextColor.fromRgb(var1)).withItalic(false));
   }

   private static Text A(String var0, String var1) {
      return Text.empty().append(A(var0, 5046092)).append(A(var1, Formatting.WHITE));
   }

   private static List<Text> A(FakeSpawnerInventory.SpawnerInventoryLayout var0) {
      ArrayList var1 = new ArrayList();
      if (var0.component2() > 0) {
         boolean var2 = var1.add(A(B(var0.component2()), " Arrows"));
      }

      if (var0.component1() > 0) {
         boolean var3 = var1.add(A(B(var0.component1()), " Bones"));
      }

      boolean var4 = var1.add(A("(" + var0.component3() + "% filled)", 5046092));
      return var1;
   }

   private static String A(String var0) {
      StringBuilder var1 = new StringBuilder();
      int var2 = 0;

      while (true) {
         int var7 = var0.length();
         if (var2 >= var7) {
            return var1.toString();
         }

         char var3 = var0.charAt(var2);
         if (var3 >= 'A' && var3 <= 'Z') {
            int var10 = var3 - 'A';
            char var8 = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀsᴛᴜᴠᴡxʏᴢ".charAt(var10);
            StringBuilder var4 = var1.append(var8);
         } else if (var3 >= 'a' && var3 <= 'z') {
            int var11 = var3 - 'a';
            char var9 = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀsᴛᴜᴠᴡxʏᴢ".charAt(var11);
            StringBuilder var5 = var1.append(var9);
         } else {
            StringBuilder var6 = var1.append(var3);
         }

         var2++;
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class SpawnerInventoryLayout {
      private final int component1;
      private final int component2;
      private final int component3;
      private final long component4;

      private SpawnerInventoryLayout(int component1, int component2, int component3, long component4) {
         this.component1 = component1;
         this.component2 = component2;
         this.component3 = component3;
         this.component4 = component4;
      }

      public int component1() { return this.component1; }

      public int component2() { return this.component2; }

      public int component3() { return this.component3; }

      public long component4() { return this.component4; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != SpawnerInventoryLayout.class) return false;
         SpawnerInventoryLayout other = (SpawnerInventoryLayout) candidate;
         return this.component1 == other.component1
            && this.component2 == other.component2
            && this.component3 == other.component3
            && this.component4 == other.component4;
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + Integer.hashCode(this.component1);
         hash = 31 * hash + Integer.hashCode(this.component2);
         hash = 31 * hash + Integer.hashCode(this.component3);
         hash = 31 * hash + Long.hashCode(this.component4);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("SpawnerInventoryLayout[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         text.append(", component3=").append((Object) this.component3);
         text.append(", component4=").append((Object) this.component4);
         return text.append(']').toString();
      }

   }
}
