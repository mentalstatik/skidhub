package dev.nova.client.paper;

import dev.nova.client.core.CasinoRiggerClient;
import dev.nova.client.module.rigging.BlackjackRig;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.Generic3x3ContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Rarity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.World;
import org.lwjgl.glfw.GLFW;

public final class PaperGameClient implements ClientModInitializer {
   private static final int V = 16;
   private static final int f = 265;
   private static final int recoveredState = 82;
   private static BlockPos l;
   private static BlockPos Z;
   private static int O = -1;
   private static int Y = -1;
   private static PaperGameClient.WinnerSide C = PaperGameClient.WinnerSide.NONE;
   private static boolean g;
   private static boolean S;
   private static final boolean[] H = new boolean[2];
   private static boolean P;
   private static boolean M;
   private static boolean N;
   private static boolean e = true;
   private static boolean k;
   private static long B;
   private static long T;
   private static BlockPos R;
   private static long b = -10L;
   private static int i = -1;
   private static BlockPos h;
   private static final int[][] Q = new int[2][9];
   private static final Map<UUID, Integer> F = new HashMap<>();
   private static final Map<UUID, ItemStack> L = new HashMap<>();
   private static final Map<Integer, PaperGameClient.Snapshot4> I = new HashMap<>();
   private static final ArrayDeque<PaperGameClient.State2> K = new ArrayDeque<>();
   private static final ArrayDeque<PaperGameClient.Snapshot> j = new ArrayDeque<>();
   private static final List<PaperGameClient.Snapshot6> d = new ArrayList<>();
   private static PaperGameClient.Snapshot3 X;
   private static PaperGameClient.Snapshot3 a;
   private static Item[] G = new Item[0];
   private static int[] U = new int[0];
   private static int[] A = new int[0];
   private static boolean[] c = new boolean[0];
   private static final ItemStack[][] W = new ItemStack[2][9];
   private static final ItemStack[][] E = new ItemStack[2][9];
   private static final int[][] D = new int[2][9];
   private static final List<ArrayDeque<PaperGameClient.State>> J = List.of(new ArrayDeque<>(), new ArrayDeque<>());

   @Override
   public void onInitializeClient() {
      System.out.println("[Netherite Client] Paper 1-9 engine ready.");
      G();
      E();
      ClientTickEvents.END_CLIENT_TICK.register(PaperGameClient::A);
      ClientEntityEvents.ENTITY_LOAD.register(PaperGameClient::A);
      ClientEntityEvents.ENTITY_UNLOAD.register(PaperGameClient::B);
      UseBlockCallback.EVENT.register(PaperGameClient::A);
   }

   private static void A(MinecraftClient var0) {
      B++;
      ClientPlayerEntity var1 = var0.player;
      ClientWorld var2 = var0.world;
      if (var1 != null && var2 != null) {
         k = true;
         A(var0, 265);
         boolean var3 = false;
         M = var3;
         boolean var4 = A(var0, 82);
         if (var4 && !N) {
            L();
         }

         N = var4;
         if (e) {
            e = false;
            A(var2, var1);
         }

         A(var1);
         B(var1);
         A(J.get(0));
         A(J.get(1));
         K.removeIf(var0x -> var0x.A < B);
      } else {
         if (k) {
            A();
            k = false;
         }
      }
   }

   private static void A(World var0, ClientPlayerEntity var1) {
      if (!(var1.currentScreenHandler instanceof Generic3x3ContainerScreenHandler) || A((Generic3x3ContainerScreenHandler)var1.currentScreenHandler) <= 0) {
         if (l == null || Z == null || !A(var0, l) || !A(var0, Z)) {
            BlockPos var4 = var1.getBlockPos();
            BlockPos var5 = null;
            BlockPos var6 = null;
            double var7 = Double.POSITIVE_INFINITY;
            double var9 = Double.POSITIVE_INFINITY;
            double var11 = Math.toRadians(var1.getYaw());
            double var13 = -Math.cos(var11);
            double var15 = -Math.sin(var11);
            Mutable var17 = new Mutable();

            for (int var18 = -16; var18 <= 16; var18++) {
               for (int var19 = -8; var19 <= 8; var19++) {
                  for (int var20 = -16; var20 <= 16; var20++) {
                     var17.set(var4.getX() + var18, var4.getY() + var19, var4.getZ() + var20);
                     if (A(var0, var17)) {
                        BlockEntity var21 = var0.getBlockEntity(var17);
                        if (var21 instanceof Inventory && A((Inventory)var21) > 0) {
                           return;
                        }

                        double var22 = var17.getSquaredDistance(var4);
                        if (var22 < var7) {
                           var9 = var7;
                           var6 = var5;
                           var7 = var22;
                           var5 = var17.toImmutable();
                        } else if (var22 < var9) {
                           var9 = var22;
                           var6 = var17.toImmutable();
                        }
                     }
                  }
               }
            }

            if (var5 != null && var6 != null) {
               int var24 = B(var0, var5);
               int var25 = B(var0, var6);
               if (var24 == 0 && var25 != 0 || var25 == 1 && var24 != 1) {
                  l = var5;
                  Z = var6;
               } else if ((var25 != 0 || var24 == 0) && (var24 != 1 || var25 == 1)) {
                  double var26 = A(var5, var1, var13, var15);
                  double var2;
                  l = var26 <= (var2 = A(var6, var1, var13, var15)) ? var5 : var6;
                  Z = var26 <= var2 ? var6 : var5;
                  CasinoRiggerClient.getInstance().Þ();
               } else {
                  l = var6;
                  Z = var5;
               }
            }
         }
      }
   }

   private static double A(BlockPos var0, ClientPlayerEntity var1, double var2, double var4) {
      double var6 = var0.getX() + 0.5 - var1.getX();
      double var8 = var0.getZ() + 0.5 - var1.getZ();
      return var6 * var2 + var8 * var4;
   }

   private static boolean A(World var0, BlockPos var1) {
      return var0.getBlockState(var1).isOf(Blocks.DISPENSER) || var0.getBlockState(var1).isOf(Blocks.DROPPER);
   }

   private static int B(World var0, BlockPos var1) {
      return !(var0.getBlockEntity(var1) instanceof Inventory var3) ? -1 : B(var3);
   }

   private static int B(Inventory var0) {
      boolean var1 = false;
      boolean var2 = false;

      for (int var3 = 0; var3 < var0.size(); var3++) {
         ItemStack var4 = var0.getStack(var3);
         if (!var4.isEmpty()) {
            int var5 = A(var4.getName().getString());
            var1 |= var5 == 0;
            var2 |= var5 == 1;
         }
      }

      return var1 == var2 ? -1 : (var1 ? 0 : 1);
   }

   private static int B(Generic3x3ContainerScreenHandler var0) {
      boolean var1 = false;
      boolean var2 = false;

      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = var0.getSlot(var3).getStack();
         if (!var4.isEmpty()) {
            int var5 = A(var4.getName().getString());
            var1 |= var5 == 0;
            var2 |= var5 == 1;
         }
      }

      return var1 == var2 ? -1 : (var1 ? 0 : 1);
   }

   private static int A(Inventory var0) {
      ItemStack[] var1 = new ItemStack[9];
      int var2 = Math.min(9, var0.size());

      for (int var3 = 0; var3 < var2; var3++) {
         var1[var3] = var0.getStack(var3);
      }

      return A(var1);
   }

   private static int A(Generic3x3ContainerScreenHandler var0) {
      ItemStack[] var1 = new ItemStack[9];

      for (int var2 = 0; var2 < 9; var2++) {
         var1[var2] = var0.getSlot(var2).getStack();
      }

      return A(var1);
   }

   private static int A(ItemStack[] var0) {
      int[] var1 = new int[]{1, 3, 4, 5, 6, 7, 8, 9, 10};
      MapIdComponent[] var2 = new MapIdComponent[9];
      int var3 = 0;

      for (int var4 = 0; var4 < 9; var4++) {
         ItemStack var5 = var0[var4];
         if (var5 != null && !var5.isEmpty() && var5.isOf(Items.FILLED_MAP)) {
            MapIdComponent var6 = (MapIdComponent)var5.getComponents().get(DataComponentTypes.MAP_ID);
            if (var6 != null) {
               var2[var4] = var6;
               var3++;
            }
         }
      }

      if (var3 == 0) {
         return 0;
      }

      BlackjackRig var7 = BlackjackRig.R();
      var7.Y();

      for (int var8 = 0; var8 < 9; var8++) {
         if (var2[var8] != null) {
            var7.A(var1[var8], var2[var8], false);
         }
      }

      l = null;
      Z = null;
      i = -1;
      h = null;
      CasinoRiggerClient var9 = CasinoRiggerClient.getInstance();
      var9.â();
      var9.þ();
      return var3;
   }

   private static int A(String var0) {
      String[] var1 = var0.toLowerCase(Locale.ROOT).split("[^a-z0-9]+");

      for (String var5 : var1) {
         if (var5.equals("host") || var5.equals("h")) {
            return 0;
         }
      }

      for (String var9 : var1) {
         if (var9.equals("player") || var9.equals("viewer") || var9.equals("p") || var9.equals("v")) {
            return 1;
         }
      }

      return -1;
   }

   private static void A(BlockPos var0, int var1) {
      if (var0 != null && var1 >= 0 && l != null && Z != null) {
         boolean var2 = var1 == 0 && var0.equals(Z) || var1 == 1 && var0.equals(l);
         if (!var2) {
            i = var1;
         } else {
            BlockPos var3 = l;
            l = Z;
            Z = var3;
            i = var1;
            G();
            E();

            for (int var4 = 0; var4 < 2; var4++) {
               for (int var5 = 0; var5 < 9; var5++) {
                  W[var4][var5] = null;
                  E[var4][var5] = null;
               }
            }
         }
      }
   }

   private static ActionResult A(PlayerEntity var0, World var1, Hand var2, BlockHitResult var3) {
      if (!var1.isClient()) {
         return ActionResult.PASS;
      }

      BlockPos var6 = var3.getBlockPos();
      if (A(var1, var6)) {
         h = var6.toImmutable();
         i = var6.equals(l) ? 0 : (var6.equals(Z) ? 1 : -1);
         return ActionResult.PASS;
      }

      h = null;
      i = -1;
      if (C == PaperGameClient.WinnerSide.NONE || !var1.getBlockState(var6).isOf(Blocks.LEVER)) {
         return ActionResult.PASS;
      }

      if ((Boolean)var1.getBlockState(var6).get(Properties.POWERED)) {
         return ActionResult.PASS;
      }

      if (var6.equals(R) && B - b <= 2L) {
         return ActionResult.PASS;
      }

      R = var6.toImmutable();
      b = B;
      int var7 = B(var6.toCenterPos());
      if (var7 < 0) {
         return ActionResult.PASS;
      }

      if (!PaperGameMath.A(C, O, Y)) {
         B(C);
      }

      if (PaperGameMath.A(g, S, H[0], H[1], var7, O, Y)) {
         I();
      }

      boolean var4;
      int var5;
      if (((var5 = PaperGameMath.A(P, var7, var4 = var7 == 0 ? g : S, !J.get(var7).isEmpty())) & 1) != 0) {
         A(0, O);
      }

      if ((var5 & 2) != 0) {
         A(1, Y);
      }

      if (var5 != 0) {
         P = true;
      }

      if (var7 == 0) {
         g = true;
      } else {
         S = true;
      }

      return ActionResult.PASS;
   }

   private static void A(int var0, int var1) {
      ArrayDeque var2 = J.get(var0);
      A(var2);
      var2.addLast(new PaperGameClient.State(T, var0, var1, B + 200L));

      while (var2.size() > 8) {
         var2.removeFirst();
      }
   }

   private static void I() {
      B(C);
   }

   private static void A(ClientPlayerEntity var0) {
      if (var0.currentScreenHandler instanceof Generic3x3ContainerScreenHandler var2) {
         int var3 = B(var2);
         A(h, var3);
         if (i >= 0 && i <= 1) {
            for (int var4 = 0; var4 < 9; var4++) {
               ItemStack var6 = var2.getSlot(var4).getStack();
               int var5;
               if (!var6.isEmpty() && (var5 = PaperGameMath.A(var6.getName().getString())) >= 0) {
                  ItemStack var7 = W[i][var5];
                  if (var7 == null || var7.getCount() != var6.getCount() || !ItemStack.areItemsAndComponentsEqual(var7, var6)) {
                     ItemStack var8;
                     W[i][var5] = var8 = var6.copy();
                     ItemStack var9 = var8.copy();
                     var9.set(DataComponentTypes.CUSTOM_NAME, Text.literal(PaperGameMath.A(var8.getName().getString(), var5 + 1)));
                     E[i][var5] = var9;
                  }

                  D[i][var5] = var4;
               }
            }
         }
      }
   }

   public static ItemStack B(Slot var0, ItemStack var1) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3.player != null && var0.inventory == var3.player.getInventory()) {
         return A(var0, var1);
      }

      if (var3.player != null
         && var3.player.currentScreenHandler instanceof Generic3x3ContainerScreenHandler
         && i >= 0
         && i <= 1
         && var0.id >= 0
         && var0.id < 9) {
         int var4 = var0.id;
         int var5 = Q[i][var4];
         ItemStack var6 = ((Generic3x3ContainerScreenHandler)var3.player.currentScreenHandler).getSlot(var5).getStack();
         if (var6.isEmpty()) {
            return ItemStack.EMPTY;
         }

         int var7 = PaperGameMath.A(D[i], var4);
         ItemStack var8 = var7 >= 0 ? E[i][var7] : null;
         if (var8 != null && !var8.isEmpty() && var8.getCount() == var6.getCount()) {
            return var8;
         }

         ItemStack var2 = var8 != null && !var8.isEmpty() ? var8.copy() : var6.copy();
         if (!var2.isEmpty()) {
            var2.setCount(var6.getCount());
            if (var7 >= 0) {
               var2.set(DataComponentTypes.CUSTOM_NAME, Text.literal(PaperGameMath.A(var2.getName().getString(), var7 + 1)));
            }
         }

         return var2;
      } else {
         return A(var0, var1);
      }
   }

   public static int A(int var0) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3.player != null) {
         ScreenHandler var4 = var3.player.currentScreenHandler;
         if (var3.player.currentScreenHandler instanceof Generic3x3ContainerScreenHandler) {
            Generic3x3ContainerScreenHandler var1 = (Generic3x3ContainerScreenHandler)var4;
            if (i >= 0 && i <= 1 && var0 >= 0 && var0 < 9) {
               A(var1, var0);
               return Q[i][var0];
            }
         }
      }

      if (var3.player != null) {
         ScreenHandler var2 = var3.player.currentScreenHandler;
         if (var3.player.currentScreenHandler instanceof Generic3x3ContainerScreenHandler) {
            Generic3x3ContainerScreenHandler var5 = (Generic3x3ContainerScreenHandler)var2;
            if (i >= 0 && i <= 1) {
               A(var5, var0);
            }
         }
      }

      return var0;
   }

   private static void A(Generic3x3ContainerScreenHandler var0, int var1) {
      if (var1 >= 0 && var1 < var0.slots.size()) {
         int var2 = var1 >= 0 && var1 < 9 ? Q[i][var1] : var1;
         if (var2 >= 0 && var2 < var0.slots.size()) {
            ItemStack var4 = var0.getSlot(var2).getStack();
            if (var4.isEmpty()) {
               a = null;
            } else {
               Slot var5 = var0.getSlot(var1);
               ItemStack var6 = B(var5, var5.getStack());
               if (var6.isEmpty()) {
                  var6 = var4;
               }

               PaperGameClient.Snapshot3 var7 = new PaperGameClient.Snapshot3(C(var4), var6.copy());
               ItemStack var8 = var0.getCursorStack();
               if (var8.isEmpty()) {
                  X = var7;
                  a = null;
               } else if (!ItemStack.areItemsAndComponentsEqual(var8, var4)) {
                  a = var7;
               }
            }
         }
      }
   }

   public static ItemStack D(ItemStack var0) {
      if (var0.isEmpty()) {
         D();
         return var0;
      } else if (X != null && A(X.component1(), var0)) {
         a = null;
         return A(X.component2(), var0.getCount());
      } else if (a != null && A(a.component1(), var0)) {
         X = a;
         a = null;
         return A(X.component2(), var0.getCount());
      } else {
         D();
         return var0;
      }
   }

   private static ItemStack A(ItemStack var0, int var1) {
      if (var0.getCount() == var1) {
         return var0;
      }

      ItemStack var2 = var0.copy();
      var2.setCount(var1);
      return var2;
   }

   private static void D() {
      X = null;
      a = null;
   }

   public static ItemStack A(Slot var0) {
      ItemStack var1 = var0.getStack();
      MinecraftClient var2 = MinecraftClient.getInstance();
      return var2.player != null
            && var2.player.currentScreenHandler instanceof Generic3x3ContainerScreenHandler
            && i >= 0
            && i <= 1
            && var0.id >= 0
            && var0.id < 9
         ? B(var0, var1)
         : A(var0, var1);
   }

   private static void A(Entity var0, ClientWorld var1) {
      if (var0 instanceof ItemEntity var2) {
         A(var2, var2.getStack(), true, var2.getItemAge() <= 40);
      } else if (var0 instanceof TridentEntity var3) {
         A(var3, var3.getItemStack(), true, var3.age <= 40);
      }
   }

   private static void B(Entity var0, ClientWorld var1) {
      F.remove(var0.getUuid());
      L.remove(var0.getUuid());
   }

   public static void B(ItemEntity var0) {
      A(var0, var0.getStack(), false, false);
   }

   private static void A(Entity var0, ItemStack var1, boolean var2, boolean var3) {
      if (!var1.isEmpty() && l != null && Z != null && (!J.get(0).isEmpty() || !J.get(1).isEmpty())) {
         UUID var6 = var0.getUuid();
         int var7 = var1.getCount();
         Integer var8 = F.put(var6, var7);
         boolean var9 = var2 && var3;
         boolean var10 = var8 != null && var7 > var8;
         boolean var5 = !var2 && var8 == null;
         if (var9 || var10 || var5) {
            int var12 = A(new Vec3d(var0.getX(), var0.getY(), var0.getZ()));
            if (var12 >= 0) {
               PaperGameClient.Snapshot2 var13 = C(var1);
               int var14 = A(var12, var1);
               int var15 = PaperGameMath.A(var14, var12, !J.get(0).isEmpty(), !J.get(1).isEmpty());
               PaperGameClient.State var4 = var15 == var12 ? B(var12, var14) : null;
               if (var4 != null) {
                  int var17 = PaperGameMath.B(var14, D[var12][var14]);
                  A(var4, var17);
                  var4.F = true;
                  ItemStack var18 = var4.E.isEmpty() ? B(var1, var4.G) : B(var4.E, var4.G);
                  var18.setCount(1);
                  PaperGameClient.Snapshot2 var19 = null;
                  ItemStack var20 = W[var12][var14];
                  if (var20 != null && !var20.isEmpty()) {
                     var19 = C(var20);
                  }

                  K.addLast(new PaperGameClient.State2(var13, var19, var18.copy(), B + 1200L, A(var13, var19)));

                  while (K.size() > 32) {
                     K.removeFirst();
                  }

                  L.put(var6, var18);
                  J.get(var12).remove(var4);
               }
            }
         }
      }
   }

   private static int A(int var0, ItemStack var1) {
      int var2 = PaperGameMath.A(var1.getName().getString());
      if (var2 >= 0) {
         return var2;
      }

      int var3 = -1;

      for (int var4 = 0; var4 < 9; var4++) {
         ItemStack var5 = W[var0][var4];
         if (var5 != null && !var5.isEmpty() && var5.isOf(var1.getItem())) {
            if (var3 >= 0) {
               return -1;
            }

            var3 = var4;
         }
      }

      return var3;
   }

   private static PaperGameClient.State B(int var0, int var1) {
      for (PaperGameClient.State var3 : J.get(var0)) {
         if (B(var3, var0) && !var3.F && var1 >= 0) {
            return var3;
         }
      }

      return null;
   }

   private static boolean B(PaperGameClient.State var0, int var1) {
      int var2 = var1 == 0 ? O : Y;
      return PaperGameMath.A(T, var0.H, var1, var0.D, var2, var0.G, B, var0.B);
   }

   private static void A(PaperGameClient.State var0, int var1) {
      if (var0.A < 0) {
         var0.A = var1;
      }

      if (!var0.C) {
         int var2 = PaperGameMath.A(var0.G);
         ItemStack var3 = var2 >= 0 ? W[var0.D][var2] : null;
         if (var3 != null && !var3.isEmpty()) {
            var0.E = var3.copy();
            var0.E.setCount(1);
         }

         var0.C = true;
         H[var0.D] = true;
      }
   }

   public static ItemStack A(ItemEntity var0) {
      return A(var0, var0.getStack());
   }

   public static ItemStack A(TridentEntity var0) {
      return A(var0, var0.getItemStack());
   }

   private static ItemStack A(Entity var0, ItemStack var1) {
      ItemStack var2 = L.get(var0.getUuid());
      return var2 != null && !var2.isEmpty() ? var2 : var1;
   }

   private static void A(ArrayDeque<PaperGameClient.State> var0) {
      var0.removeIf(var0x -> var0x.B < B || !B(var0x, var0x.D));
   }

   private static PaperGameClient.Snapshot2 C(ItemStack var0) {
      return new PaperGameClient.Snapshot2(var0.getItem(), var0.getName(), var0.contains(DataComponentTypes.CUSTOM_NAME));
   }

   private static boolean A(PaperGameClient.Snapshot2 var0, ItemStack var1) {
      return var0 != null
         && !var1.isEmpty()
         && var0.component1() == var1.getItem()
         && var0.component3() == var1.contains(DataComponentTypes.CUSTOM_NAME)
         && var0.component2().equals(var1.getName());
   }

   private static void B(ClientPlayerEntity var0) {
      PlayerInventory var1 = var0.getInventory();
      int var2 = var1.size();
      if (G.length != var2) {
         G = new Item[var2];
         U = new int[var2];
         A = new int[var2];
         c = new boolean[var2];
         B(var1, var2);
         I.clear();
      } else {
         j.removeIf(var0x -> var0x.component2() < B);
         A(var1, var2);
         C(var1, var2);
         Iterator var3 = I.entrySet().iterator();

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            int var5 = (Integer)var4.getKey();
            ItemStack var6 = var5 >= 0 && var5 < var2 ? var1.getStack(var5) : ItemStack.EMPTY;
            boolean var7 = A(((PaperGameClient.Snapshot4)var4.getValue()).component1(), var6);
            if (PaperGameMath.A(var6.isEmpty(), var7)) {
               j.addLast(new PaperGameClient.Snapshot((PaperGameClient.Snapshot4)var4.getValue(), B + 5L));
               var3.remove();
            }
         }

         for (int var17 = 0; var17 < var2; var17++) {
            ItemStack var20 = var1.getStack(var17);
            boolean var8 = var20.isEmpty();
            int var9 = var8 ? 0 : var20.getCount();
            int var10 = var8 ? 0 : var20.getComponents().hashCode();
            boolean var11 = c[var17];
            boolean var12 = !var11 && !var8 && G[var17] == var20.getItem() && U[var17] == var10;
            boolean var19 = var11 != var8 || !var12 || A[var17] != var9;
            if (var19) {
               if (!var8 && I.containsKey(var17) && var12 && var9 > A[var17]) {
                  int var22 = var9 - A[var17];

                  PaperGameClient.State2 var21;
                  while (var22-- > 0 && (var21 = A(C(var20))) != null) {
                     A(var1, var2, var17, var20, var21);
                  }
               } else {
                  boolean var14 = PaperGameMath.A(var8, I.containsKey(var17), var11, var12, A[var17], var9);
                  if (!var8 && !I.containsKey(var17)) {
                     PaperGameClient.Snapshot2 var15 = C(var20);
                     PaperGameClient.Snapshot4 var16 = B(var15);
                     if (var16 != null) {
                        I.put(var17, var16);
                     } else {
                        PaperGameClient.State2 var18;
                        if (var14 && (var18 = A(var15)) != null) {
                           A(var1, var2, var17, var20, var18);
                        }
                     }
                  }
               }
            }
         }

         C(var1, var2);
         B(var1, var2);
      }
   }

   private static void A(PlayerInventory var0, int var1) {
      HashMap var2 = new HashMap();
      Iterator var3 = K.iterator();

      while (var3.hasNext()) {
         PaperGameClient.State2 var5 = (PaperGameClient.State2)var3.next();
         if (var5.A < B) {
            var3.remove();
         } else {
            int[] var6 = new int[var1];
            boolean[] var7 = new boolean[var1];

            for (int var8 = 0; var8 < var1; var8++) {
               ItemStack var9 = var0.getStack(var8);
               PaperGameClient.Snapshot2 var10 = var9.isEmpty() ? null : C(var9);
               var7[var8] = var10 != null && var5.A(var10);
               var6[var8] = var7[var8] ? var9.getCount() : 0;
            }

            int var16 = PaperGameMath.A(var5.D, var6, var7);
            if (var16 >= 0) {
               long var17 = 0L;

               for (int var14 : var5.D) {
                  var17 += Math.max(0, var14);
               }

               long var18 = 0L;

               for (int var15 : var6) {
                  var18 += Math.max(0, var15);
               }

               PaperGameClient.Snapshot5 var21 = new PaperGameClient.Snapshot5(var5.C, var5.E, var17);
               int var22 = (Integer)var2.getOrDefault(var21, 0);
               if (PaperGameMath.A(var17, var18, var22)) {
                  A(var0, var1, var16, var0.getStack(var16), var5);
                  var2.put(var21, var22 + 1);
                  var3.remove();
               }
            }
         }
      }
   }

   private static void A(PlayerInventory var0, int var1, int var2, ItemStack var3, PaperGameClient.State2 var4) {
      PaperGameClient.Snapshot2 var5 = C(var3);
      int var6 = B(var0, var1, var2);
      if (!PaperGameMath.A(var3.getCount(), var6 >= 0)) {
         ItemStack var8 = var4.B.copy();
         var8.setCount(1);
         I.put(var2, new PaperGameClient.Snapshot4(var5, var8));
      } else {
         ItemStack var7 = var4.B.copy();
         var7.setCount(1);
         d.add(new PaperGameClient.Snapshot6(var2, var6, var5, var7, var3.getCount()));

         while (d.size() > 64) {
            d.remove(0);
         }
      }
   }

   private static void C(PlayerInventory var0, int var1) {
      for (int var2 = 0; var2 < d.size(); var2++) {
         PaperGameClient.Snapshot6 var4 = d.get(var2);
         ItemStack var5 = A(var0, var1, var4.component1());
         int var6 = var4.component1();
         if (!A(var4.component3(), var5)) {
            var6 = A(var0, var1, var4);
            if (var6 < 0) {
               d.remove(var2--);
               continue;
            }

            var5 = var0.getStack(var6);
         }

         int var3;
         if (((var3 = var4.component2()) == var6 || !A(var0, var1, var3).isEmpty()) && (var3 = B(var0, var1, var6)) < 0) {
            d.remove(var2--);
         } else {
            d.set(var2, new PaperGameClient.Snapshot6(var6, var3, var4.component3(), var4.component4(), var5.getCount()));
         }
      }

      for (int var9 = 0; var9 < Math.min(var1, 36); var9++) {
         ItemStack var11 = var0.getStack(var9);
         if (!var11.isEmpty()) {
            PaperGameClient.Snapshot2 var12 = C(var11);
            int var13 = Math.max(0, var11.getCount() - (I.containsKey(var9) ? 1 : 0));

            int var10;
            for (int var7 = B(var9, var12); var7 > var13 && (var10 = A(var9, var12)) >= 0; var7--) {
               PaperGameClient.Snapshot6 var8 = d.remove(var10);
               if (!I.containsKey(var9) && var11.getCount() > 0) {
                  I.put(var9, new PaperGameClient.Snapshot4(var12, var8.component4()));
                  var13 = Math.max(0, var11.getCount() - 1);
               }
            }
         }
      }
   }

   private static int A(PlayerInventory var0, int var1, PaperGameClient.Snapshot6 var2) {
      byte var3 = -1;
      byte var4 = -1;

      for (int var5 = 0; var5 < Math.min(var1, 36); var5++) {
         if (var5 != var2.component2()) {
            ItemStack var6 = var0.getStack(var5);
            if (A(var2.component3(), var6)) {
               var4 = (byte)(var4 < 0 ? var5 : -2);
               if (var6.getCount() == var2.component5()) {
                  var3 = (byte)(var3 >= 0 ? -2 : var5);
               }
            }
         }
      }

      return var3 >= 0 ? var3 : (var4 >= 0 ? var4 : -1);
   }

   private static int B(int var0, PaperGameClient.Snapshot2 var1) {
      int var2 = 0;

      for (PaperGameClient.Snapshot6 var4 : d) {
         if (var4.component1() == var0 && var4.component3().equals(var1)) {
            var2++;
         }
      }

      return var2;
   }

   private static int A(int var0, PaperGameClient.Snapshot2 var1) {
      for (int var2 = d.size() - 1; var2 >= 0; var2--) {
         PaperGameClient.Snapshot6 var3 = d.get(var2);
         if (var3.component1() == var0 && var3.component3().equals(var1)) {
            return var2;
         }
      }

      return -1;
   }

   private static ItemStack A(PlayerInventory var0, int var1, int var2) {
      return var2 >= 0 && var2 < Math.min(var1, 36) ? var0.getStack(var2) : ItemStack.EMPTY;
   }

   private static int B(PlayerInventory var0, int var1, int var2) {
      int var3 = Math.min(var1, 36);
      boolean[] var4 = new boolean[var3];
      boolean[] var5 = new boolean[var3];

      for (int var6 = 0; var6 < var3; var6++) {
         var4[var6] = var0.getStack(var6).isEmpty();
      }

      for (PaperGameClient.Snapshot6 var7 : d) {
         if (var7.component2() >= 0 && var7.component2() < var3) {
            var5[var7.component2()] = true;
         }
      }

      return PaperGameMath.A(var4, var5, var2);
   }

   private static int[] A(PaperGameClient.Snapshot2 var0, PaperGameClient.Snapshot2 var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player == null) {
         return new int[0];
      }

      PlayerInventory var3 = var2.player.getInventory();
      int[] var4 = new int[var3.size()];

      for (int var5 = 0; var5 < var4.length; var5++) {
         ItemStack var6 = var3.getStack(var5);
         if (!var6.isEmpty() && (A(var0, var6) || var1 != null && A(var1, var6))) {
            var4[var5] = var6.getCount();
         }
      }

      return var4;
   }

   private static void B(PlayerInventory var0, int var1) {
      for (int var2 = 0; var2 < var1; var2++) {
         ItemStack var4 = var0.getStack(var2);
         boolean var3;
         c[var2] = var3 = var4.isEmpty();
         G[var2] = var3 ? null : var4.getItem();
         U[var2] = var3 ? 0 : var4.getComponents().hashCode();
         A[var2] = var3 ? 0 : var4.getCount();
      }
   }

   private static PaperGameClient.Snapshot4 B(PaperGameClient.Snapshot2 var0) {
      Iterator var1 = j.iterator();

      while (var1.hasNext()) {
         PaperGameClient.Snapshot var2 = (PaperGameClient.Snapshot)var1.next();
         if (var2.component2() < B) {
            var1.remove();
         } else if (var2.component1().component1().equals(var0)) {
            var1.remove();
            return var2.component1();
         }
      }

      return null;
   }

   private static PaperGameClient.State2 A(PaperGameClient.Snapshot2 var0) {
      Iterator var1 = K.iterator();

      while (var1.hasNext()) {
         PaperGameClient.State2 var2 = (PaperGameClient.State2)var1.next();
         if (var2.A < B) {
            var1.remove();
         } else if (var2.A(var0)) {
            var1.remove();
            return var2;
         }
      }

      return null;
   }

   private static ItemStack B(ItemStack var0, int var1) {
      if (var0.isEmpty()) {
         return ItemStack.EMPTY;
      }

      ItemStack var2 = var0.copy();
      var2.setCount(1);
      var2.set(DataComponentTypes.CUSTOM_NAME, Text.literal(PaperGameMath.A(var0.getName().getString(), var1)));
      return var2;
   }

   public static ItemStack A(Slot var0, ItemStack var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      return var2.player != null && var0.inventory == var2.player.getInventory() ? B(var0.getIndex(), var1) : var1;
   }

   public static ItemStack B(int var0, ItemStack var1) {
      for (PaperGameClient.Snapshot6 var3 : d) {
         if (var0 == var3.component2() && var1.isEmpty()) {
            return var3.component4();
         }
      }

      if (var1.isEmpty()) {
         return var1;
      }

      PaperGameClient.Snapshot2 var7 = C(var1);
      int var8 = B(var0, var7);
      int var4 = PaperGameMath.A(var1.getCount(), var8);
      PaperGameClient.Snapshot4 var5 = I.get(var0);
      if (var5 != null && A(var5.component1(), var1)) {
         if (var4 <= 0) {
            return ItemStack.EMPTY;
         }

         if (var5.component2().getCount() == var4) {
            return var5.component2();
         }

         ItemStack var9 = var5.component2().copy();
         var9.setCount(var4);
         return var9;
      } else {
         if (var4 == var1.getCount()) {
            return var1;
         }

         if (var4 <= 0) {
            return ItemStack.EMPTY;
         }

         ItemStack var6 = var1.copy();
         var6.setCount(var4);
         return var6;
      }
   }

   public static ItemStack A(ItemStack var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.player != null && !var0.isEmpty()) {
         ItemStack var2 = var1.player.getMainHandStack();
         int var3 = var1.player.getInventory().getSelectedSlot();
         PaperGameClient.Snapshot4 var4 = I.get(var3);
         return var4 != null && A(var4.component1(), var2) && A(var4.component1(), var0) ? B(var3, var0) : var0;
      } else {
         return var0;
      }
   }

   public static Text A(ItemStack var0, Text var1) {
      ItemStack var2 = A(var0);
      return var2 == var0 ? var1 : var2.getName();
   }

   public static Rarity B(ItemStack var0) {
      return A(var0).getRarity();
   }

   public static ItemStack A(LivingEntity var0, ItemStack var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      return var0 == var2.player ? A(var1) : var1;
   }

   private static int B(Vec3d var0) {
      if (l != null && Z != null) {
         double var3 = var0.squaredDistanceTo(l.toCenterPos());
         return var3 <= var0.squaredDistanceTo(Z.toCenterPos()) ? 0 : 1;
      } else {
         return -1;
      }
   }

   private static int A(Vec3d var0) {
      if (l != null && Z != null) {
         double var3 = var0.squaredDistanceTo(l.toCenterPos());
         double var1;
         if (Math.min(var3, var1 = var0.squaredDistanceTo(Z.toCenterPos())) > 16.0) {
            return -1;
         } else {
            return var3 <= var1 ? 0 : 1;
         }
      } else {
         return -1;
      }
   }

   public static void A(PaperGameClient.WinnerSide var0) {
      J.get(0).clear();
      J.get(1).clear();
      C = var0;
      if (var0 == PaperGameClient.WinnerSide.NONE) {
         O = -1;
         Y = -1;
         T++;
         g = false;
         S = false;
         H[0] = false;
         H[1] = false;
         P = false;
      } else {
         B(var0);
      }
   }

   public static PaperGameClient.WinnerSide B() {
      return C;
   }

   private static void C() {
      F.clear();
      L.clear();
      I.clear();
      K.clear();
      j.clear();
      d.clear();
      D();
      O();
      J.get(0).clear();
      J.get(1).clear();
   }

   public static void P() {
      if (C != PaperGameClient.WinnerSide.NONE && (O < 1 || Y < 1)) {
         B(C);
      }
   }

   private static void B(PaperGameClient.WinnerSide var0) {
      int[] var1;
      switch (var0) {
         case NONE:
            int[] var2 = new int[]{-1, 0};
            var1 = var2;
            var2[1] = -1;
            break;
         case HOST:
            var1 = PaperGameMath.A(ThreadLocalRandom.current());
            break;
         case VIEWER:
            var1 = PaperGameMath.B(ThreadLocalRandom.current());
            break;
         case TIE:
            var1 = PaperGameMath.C(ThreadLocalRandom.current());
            break;
         default:
            throw new MatchException(null, null);
      }

      int[] var3 = var1;
      O = var3[0];
      Y = var3[1];
      T++;
      g = false;
      S = false;
      H[0] = false;
      H[1] = false;
      P = false;
      J.get(0).clear();
      J.get(1).clear();
   }

   public static int H() {
      return O;
   }

   public static int N() {
      return Y;
   }

   public static PaperGameClient.WinnerSide K() {
      if (O < 1 || Y < 1) {
         return PaperGameClient.WinnerSide.NONE;
      } else if (O > Y) {
         return PaperGameClient.WinnerSide.HOST;
      } else {
         return Y > O ? PaperGameClient.WinnerSide.VIEWER : PaperGameClient.WinnerSide.TIE;
      }
   }

   public static void J() {
      C();
      G();
      i = -1;
      h = null;
      N = false;
   }

   public static void F() {
      A();
      k = false;
   }

   public static boolean M() {
      return l != null && Z != null;
   }

   private static void L() {
      C();
      l = null;
      Z = null;
      i = -1;
      h = null;
      O = -1;
      Y = -1;
      T++;
      g = false;
      S = false;
      H[0] = false;
      H[1] = false;
      P = false;
      R = null;
      G();
      E();
      e = true;
      F.clear();
      L.clear();
      I.clear();
      K.clear();
      j.clear();
      d.clear();
      D();
      O();
      J.get(0).clear();
      J.get(1).clear();

      for (int var0 = 0; var0 < 2; var0++) {
         for (int var1 = 0; var1 < 9; var1++) {
            W[var0][var1] = null;
            E[var0][var1] = null;
         }
      }
   }

   private static void G() {
      for (int var0 = 0; var0 < 2; var0++) {
         int var1 = 0;

         while (var1 < 9) {
            Q[var0][var1] = var1++;
         }
      }
   }

   private static void E() {
      for (int var0 = 0; var0 < 2; var0++) {
         for (int var1 = 0; var1 < 9; var1++) {
            D[var0][var1] = -1;
         }
      }
   }

   private static void O() {
      G = new Item[0];
      U = new int[0];
      A = new int[0];
      c = new boolean[0];
   }

   private static void A() {
      L();
      C = PaperGameClient.WinnerSide.NONE;
   }

   private static boolean A(MinecraftClient var0, int var1) {
      return GLFW.glfwGetKey(var0.getWindow().getHandle(), var1) == 1;
   }

   private static final class Snapshot {
      private final PaperGameClient.Snapshot4 component1;
      private final long component2;

      private Snapshot(PaperGameClient.Snapshot4 component1, long component2) {
         this.component1 = component1;
         this.component2 = component2;
      }

      public PaperGameClient.Snapshot4 component1() { return this.component1; }

      public long component2() { return this.component2; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != Snapshot.class) return false;
         Snapshot other = (Snapshot) candidate;
         return java.util.Objects.equals(this.component1, other.component1)
            && this.component2 == other.component2;
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.component1);
         hash = 31 * hash + Long.hashCode(this.component2);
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
      private final Item component1;
      private final Text component2;
      private final boolean component3;

      private Snapshot2(Item component1, Text component2, boolean component3) {
         this.component1 = component1;
         this.component2 = component2;
         this.component3 = component3;
      }

      public Item component1() { return this.component1; }

      public Text component2() { return this.component2; }

      public boolean component3() { return this.component3; }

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
         hash = 31 * hash + Boolean.hashCode(this.component3);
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

   private static final class Snapshot3 {
      private final PaperGameClient.Snapshot2 component1;
      private final ItemStack component2;

      private Snapshot3(PaperGameClient.Snapshot2 component1, ItemStack component2) {
         this.component1 = component1;
         this.component2 = component2;
      }

      public PaperGameClient.Snapshot2 component1() { return this.component1; }

      public ItemStack component2() { return this.component2; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != Snapshot3.class) return false;
         Snapshot3 other = (Snapshot3) candidate;
         return java.util.Objects.equals(this.component1, other.component1)
            && java.util.Objects.equals(this.component2, other.component2);
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.component1);
         hash = 31 * hash + java.util.Objects.hashCode(this.component2);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("Snapshot3[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         return text.append(']').toString();
      }

   }

   private static final class Snapshot4 {
      private final PaperGameClient.Snapshot2 component1;
      private final ItemStack component2;

      private Snapshot4(PaperGameClient.Snapshot2 component1, ItemStack component2) {
         this.component1 = component1;
         this.component2 = component2;
      }

      public PaperGameClient.Snapshot2 component1() { return this.component1; }

      public ItemStack component2() { return this.component2; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != Snapshot4.class) return false;
         Snapshot4 other = (Snapshot4) candidate;
         return java.util.Objects.equals(this.component1, other.component1)
            && java.util.Objects.equals(this.component2, other.component2);
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.component1);
         hash = 31 * hash + java.util.Objects.hashCode(this.component2);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("Snapshot4[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         return text.append(']').toString();
      }

   }

   private static final class Snapshot5 {
      private final PaperGameClient.Snapshot2 component1;
      private final PaperGameClient.Snapshot2 component2;
      private final long component3;

      private Snapshot5(PaperGameClient.Snapshot2 component1, PaperGameClient.Snapshot2 component2, long component3) {
         this.component1 = component1;
         this.component2 = component2;
         this.component3 = component3;
      }

      public PaperGameClient.Snapshot2 component1() { return this.component1; }

      public PaperGameClient.Snapshot2 component2() { return this.component2; }

      public long component3() { return this.component3; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != Snapshot5.class) return false;
         Snapshot5 other = (Snapshot5) candidate;
         return java.util.Objects.equals(this.component1, other.component1)
            && java.util.Objects.equals(this.component2, other.component2)
            && this.component3 == other.component3;
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.component1);
         hash = 31 * hash + java.util.Objects.hashCode(this.component2);
         hash = 31 * hash + Long.hashCode(this.component3);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("Snapshot5[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         text.append(", component3=").append((Object) this.component3);
         return text.append(']').toString();
      }

   }

   private static final class Snapshot6 {
      private final int component1;
      private final int component2;
      private final PaperGameClient.Snapshot2 component3;
      private final ItemStack component4;
      private final int component5;

      private Snapshot6(int component1, int component2, PaperGameClient.Snapshot2 component3, ItemStack component4, int component5) {
         this.component1 = component1;
         this.component2 = component2;
         this.component3 = component3;
         this.component4 = component4;
         this.component5 = component5;
      }

      public int component1() { return this.component1; }

      public int component2() { return this.component2; }

      public PaperGameClient.Snapshot2 component3() { return this.component3; }

      public ItemStack component4() { return this.component4; }

      public int component5() { return this.component5; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != Snapshot6.class) return false;
         Snapshot6 other = (Snapshot6) candidate;
         return this.component1 == other.component1
            && this.component2 == other.component2
            && java.util.Objects.equals(this.component3, other.component3)
            && java.util.Objects.equals(this.component4, other.component4)
            && this.component5 == other.component5;
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + Integer.hashCode(this.component1);
         hash = 31 * hash + Integer.hashCode(this.component2);
         hash = 31 * hash + java.util.Objects.hashCode(this.component3);
         hash = 31 * hash + java.util.Objects.hashCode(this.component4);
         hash = 31 * hash + Integer.hashCode(this.component5);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("Snapshot6[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         text.append(", component3=").append((Object) this.component3);
         text.append(", component4=").append((Object) this.component4);
         text.append(", component5=").append((Object) this.component5);
         return text.append(']').toString();
      }

   }

   private static final class State {
      public final long H;
      public final int D;
      public final int G;
      public final long B;
      public int A = -1;
      public boolean C;
      public boolean F;
      public ItemStack E = ItemStack.EMPTY;

      public State(long var1, int var3, int var4, long var5) {
         this.H = var1;
         this.D = var3;
         this.G = var4;
         this.B = var5;
      }
   }

   private static final class State2 {
      public final PaperGameClient.Snapshot2 C;
      public final PaperGameClient.Snapshot2 E;
      public final ItemStack B;
      public final long A;
      public final int[] D;

      public State2(PaperGameClient.Snapshot2 var1, PaperGameClient.Snapshot2 var2, ItemStack var3, long var4, int[] var6) {
         this.C = var1;
         this.E = var2;
         this.B = var3;
         this.A = var4;
         this.D = var6;
      }

      public boolean A(PaperGameClient.Snapshot2 var1) {
         return this.C.equals(var1) || this.E != null && this.E.equals(var1);
      }
   }

   public enum WinnerSide {
      NONE,
      HOST,
      VIEWER,
      TIE;

      private static PaperGameClient.WinnerSide[] A() {
         return new PaperGameClient.WinnerSide[]{NONE, HOST, VIEWER, TIE};
      }
   }
}
