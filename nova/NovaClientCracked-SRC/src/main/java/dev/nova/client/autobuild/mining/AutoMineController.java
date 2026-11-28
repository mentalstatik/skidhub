package dev.nova.client.autobuild.mining;

import dev.nova.client.autobuild.MaterialTotals;
import dev.nova.client.autobuild.builder.AutoBuildController;
import dev.nova.client.autobuild.preview.PreviewBounds;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FallingBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.ShovelItem;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class AutoMineController {
   private static final double S = 4.35;
   private static final float Ē = 7.5F;
   private static volatile boolean û;
   private static AutoMineController.MiningMode ª = AutoMineController.MiningMode.NORMAL;
   private static AutoMineController.MiningPhase Ė = AutoMineController.MiningPhase.IDLE;
   private static int å;
   private static int Ď;
   private static int A;
   private static Direction I;
   private static Direction Ë;
   private static BlockPos É;
   private static final List<AutoMineController.State> f = new ArrayList<>();
   private static final List<Integer> X = new ArrayList<>();
   private static final List<Integer> Õ = new ArrayList<>();
   private static final List<Integer> ÿ = new ArrayList<>();
   private static int Ñ;
   private static AutoMineController.State ü;
   private static int P;
   private static int D;
   private static int ċ;
   private static int ò;
   private static float Ã;
   private static float æ;
   private static boolean ú;
   private static boolean T;
   private static boolean ê;
   private static boolean Z;
   private static float q;
   private static float r;
   private static float H;
   private static float þ;
   private static int W;
   private static int Q;
   private static float Þ;
   private static float Ù;
   private static int º;
   private static float Ô = Float.NaN;
   private static float ø = Float.NaN;
   private static int â;
   private static float i;
   private static float h;
   private static float g;
   private static float Ą;
   private static float Ă;
   private static float ā;
   private static int Â;
   private static int recoveredState;
   private static int ¢;
   private static int z;
   private static int j;
   private static int u;
   private static int m;
   private static BlockPos U;
   private static int ć;
   private static int Ò;
   private static int Ó = -1;
   private static int ã = -1;
   private static Object Á;
   private static String ï;
   private static String v;
   private static int ä;
   private static final String t = "b50";
   private static int µ;
   private static int Å;
   private static int é;
   private static int ă;
   private static int y;
   private static BlockPos Í;
   private static BlockPos ĕ;
   private static int Ċ = -1;
   private static int R;
   private static final List<BlockPos> £ = new ArrayList<>();
   private static int ë;
   private static int ē;
   private static BlockPos Đ;
   private static int c;
   private static boolean È;
   private static int à;
   private static int V;
   private static final int ù = 200;
   private static int b = -1;
   private static BlockPos Û;
   private static BlockPos Ĉ;
   private static Direction x;
   private static final Deque<BlockPos> s = new ArrayDeque<>();
   private static BlockPos ý;
   private static AutoMineController.State Ä;
   private static int o;
   private static int ď = 2;
   private static final int Ć = 30;
   private static final Map<BlockPos, Integer> L = new HashMap<>();
   private static final LinkedHashSet<BlockPos> Č = new LinkedHashSet<>();
   private static final Deque<BlockPos> k = new ArrayDeque<>();
   private static BlockPos w;
   private static AutoMineController.MiningPhase C;
   private static float Î;
   private static int ą;
   private static int Ð;
   private static int ó;
   private static int ß;
   private static int Ú;
   private static int e;
   private static double N;
   private static double M;
   private static int ô;
   private static int õ;
   private static int Ü;
   private static int ç;
   private static int Ø;
   private static float B = 1.0F;
   private static int a;
   private static double n;
   private static double í;
   private static int á;
   private static int č;
   private static float î;
   private static float G;
   private static int Ç;
   private static int Ï;
   private static float Ĕ;
   private static int À;
   private static float F = Float.NaN;
   private static float ö = Float.NaN;
   private static boolean E;
   private static final float ñ = 14.0F;
   private static final float đ = 12.0F;
   private static float Ý = 0.3F;
   private static final Deque<BlockPos> O = new ArrayDeque<>();
   private static BlockPos ¤;
   private static BlockPos Ê;
   private static int l;
   private static final int ĉ = 3;
   private static final int K = 1;
   private static final int ì = 3;
   private static int ð;
   private static int è;
   private static int ¥;
   private static final float Ì = 2.2F;
   private static final double Ā = 0.1;
   private static final int Æ = 3;
   private static final int Y = 160;
   private static final int d = 120;
   private static final int Ö = 100;
   private static final int J = 12;
   private static final int p = 20;

   private AutoMineController() {
   }

   public static boolean C() {
      return û;
   }

   public static AutoMineController.MiningMode N() {
      return ª;
   }

   public static void A(AutoMineController.MiningMode var0) {
      if (var0 != null) {
         ª = var0;
      }
   }

   public static void L() {
      ª = ª == AutoMineController.MiningMode.DRILL ? AutoMineController.MiningMode.NORMAL : AutoMineController.MiningMode.DRILL;
   }

   public static String D() {
      return ª == AutoMineController.MiningMode.DRILL ? "Drill (3x3)" : "Pickaxe (1x1)";
   }

   public static String C(int var0, int var1, int var2) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      if (var4.player == null || var4.world == null) {
         return "Player not found.";
      }

      if (PreviewBounds.A()) {
         PreviewBounds.C();
         return "Mine preview off.";
      }

      int var5 = Math.max(1, Math.min(var0, 64));
      int var6 = Math.max(1, Math.min(var1, 64));
      int var7 = Math.max(1, Math.min(var2, 64));
      Direction var8 = var4.player.getHorizontalFacing();
      Direction var9 = var8.rotateYClockwise();
      BlockPos var10 = var4.player.getBlockPos();
      int var3 = ª == AutoMineController.MiningMode.DRILL ? (Math.min(3, var5) - 1) / 2 : (var5 - 1) / 2;
      if (var3 > 0) {
         var10 = var10.offset(var9.getOpposite(), var3);
      }

      PreviewBounds.A(var10, var8, var9, var5, var6, var7, ª == AutoMineController.MiningMode.DRILL);
      return "Mine preview: " + var5 + "x" + var6 + "x" + var7 + " (" + (ª == AutoMineController.MiningMode.DRILL ? "drill 3x3" : "pickaxe") + ").";
   }

   public static String B(int var0, int var1, int var2) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      if (var4.player != null && var4.world != null) {
         if (û) {
            A();
            return "Mining stopped.";
         }

         if (AutoBuildController.E()) {
            AutoBuildController.f();
         }

         å = Math.max(1, Math.min(var0, 64));
         Ď = Math.max(1, Math.min(var1, 64));
         A = Math.max(1, Math.min(var2, 64));
         ClientPlayerEntity var5 = var4.player;
         I = var5.getHorizontalFacing();
         Ë = I.rotateYClockwise();
         É = var5.getBlockPos();
         int var3 = ª == AutoMineController.MiningMode.DRILL ? (Math.min(3, å) - 1) / 2 : (å - 1) / 2;
         if (var3 > 0) {
            É = É.offset(Ë.getOpposite(), var3);
         }

         J();
         ð = 0;
         è = 0;
         P = 0;
         ċ = -1;
         ò = 0;
         µ = 0;
         Å = 0;

         for (AutoMineController.State var6 : f) {
            if (var6.D) {
               Å++;
            }
         }

         if (f.isEmpty()) {
            return "Nothing to mine in that area.";
         }

         PlayerInventory var12 = var5.getInventory();
         ItemStack var13 = var12.getSelectedStack();
         if (!B(var13)) {
            return "Select the required " + (ª == AutoMineController.MiningMode.DRILL ? "Drill 3x3" : "pickaxe") + " before starting AutoMine.";
         }

         ã = var12.getSelectedSlot();
         Á = var13.getItem();
         ï = var13.getName().getString();
         v = var13.getItem().getDefaultStack().getName().getString();
         ä = 0;
         Ó = -1;
         û = true;
         Ñ = 0;
         ü = null;
         y = 0;
         m = 0;
         U = null;
         ć = 0;
         Ò = 0;
         u = 0;
         j = 0;
         z = 0;
         ¢ = 0;
         ß = 0;
         ó = 0;
         Ð = 0;
         Ú = 0;
         ą = 0;
         Î = 0.0F;
         e = 0;
         õ = 0;
         Ü = 0;
         ç = 0;
         Ø = 0;
         B = 1.0F;
         a = 0;
         n = 0.0;
         í = 0.05;
         á = 60;
         č = 0;
         Ç = 0;
         Ï = 0;
         Ċ = -1;
         R = 2;
         â = 0;
         À = 0;
         ë = 0;
         ē = 0;
         Đ = null;
         c = 0;
         £.clear();
         ô = 0;
         Q = 0;
         º = 0;
         Ù = 0.0F;
         Þ = 0.0F;
         ø = Float.NaN;
         Ô = Float.NaN;
         Í = null;
         ĕ = null;
         O.clear();
         ¤ = null;
         Ê = null;
         l = 0;
         Ĕ = 0.0F;
         E = false;
         ö = Float.NaN;
         F = Float.NaN;
         Ý = 0.3F;
         s.clear();
         L.clear();
         Č.clear();
         k.clear();
         w = null;
         C = null;
         ý = null;
         Ä = null;
         o = 0;
         r = 0.0F;
         q = 0.0F;
         æ = 0.0F;
         Ã = 0.0F;
         þ = 0.0F;
         H = 0.0F;
         W = 0;
         Â = 0;
         È = false;
         à = 0;
         Û = null;
         Ĉ = null;
         x = null;
         U = null;
         ć = 0;
         Ò = 0;
         V = 0;
         b = -1;
         G();
         i = Ą;
         h = Ă;
         g = ā;
         a(var4);
         AutoMineController.State var8 = f.get(0);
         double var9 = var5.getEyePos().distanceTo(Vec3d.ofCenter(var8.F));
         if (var9 <= 4.35) {
            ü = var8;
            Ñ = 1;
            Ė = AutoMineController.MiningPhase.LOOK;
            ¢ = 0;
            Q = 0;
            recoveredState = 0;
         } else {
            Ė = AutoMineController.MiningPhase.THINK;
            recoveredState = 1;
         }

         String var11 = ª == AutoMineController.MiningMode.DRILL ? "drill 3x3" : "pickaxe";
         return "Auto-mine (" + var11 + ") " + å + "x" + Ď + "x" + A + " from current hole (" + f.size() + " targets) [b50]";
      } else {
         return "Player not found.";
      }
   }

   public static void A() {
      û = false;
      Ė = AutoMineController.MiningPhase.IDLE;
      f.clear();
      ü = null;
      Í = null;
      ĕ = null;
      O.clear();
      ¤ = null;
      Ê = null;
      l = 0;
      s.clear();
      L.clear();
      Č.clear();
      k.clear();
      w = null;
      C = null;
      ý = null;
      Ä = null;
      MinecraftClient var0 = MinecraftClient.getInstance();
      D(var0);
      ã = -1;
      Á = null;
      ï = null;
      v = null;
      ä = 0;
      ċ = -1;
      Đ = null;
      U = null;
      ć = 0;
      Û = null;
      Ĉ = null;
      x = null;
      a(var0);
      if (var0.interactionManager != null) {
         try {
            var0.interactionManager.cancelBlockBreaking();
         } catch (Throwable var1) {
         }
      }
   }

   public static void o(MinecraftClient var0) {
      if (û) {
         if (var0 == null || var0.player == null || var0.world == null || var0.interactionManager == null) {
            A();
         } else if (var0.currentScreen != null) {
            a(var0);
         } else {
            E();
            O(var0);
            if (!c(var0)) {
               if (Ė != AutoMineController.MiningPhase.DIG_DOWN
                  && Ė != AutoMineController.MiningPhase.GRAVEL_CLEAR
                  && Ė != AutoMineController.MiningPhase.CAVE_FILL
                  && Ė != AutoMineController.MiningPhase.BRIDGE) {
                  I();
               }

               if (recoveredState > 0) {
                  recoveredState--;
                  H(var0);
                  X(var0);
               } else {
                  switch (Ė) {
                     case THINK:
                        e(var0);
                        break;
                     case WALK:
                        K(var0);
                        break;
                     case LOOK:
                        recoveredHelper(var0);
                        break;
                     case BREAK:
                        h(var0);
                        break;
                     case RING:
                        V(var0);
                        break;
                     case GRAVEL_CLEAR:
                        C(var0);
                        break;
                     case DIG_DOWN:
                        T(var0);
                        break;
                     case PLACE_FLOOR:
                        i(var0);
                        break;
                     case CAVE_FILL:
                        U(var0);
                        break;
                     case BRIDGE:
                        L(var0);
                        break;
                     default:
                        A();
                  }

                  if (É != null
                     && Ė != AutoMineController.MiningPhase.BRIDGE
                     && Ė != AutoMineController.MiningPhase.DIG_DOWN
                     && Ė != AutoMineController.MiningPhase.CAVE_FILL
                     && Ė != AutoMineController.MiningPhase.GRAVEL_CLEAR) {
                     BlockPos var2 = var0.player.getBlockPos();
                     int var3 = A(var2, Ë) - A(É, Ë);
                     int var4 = A(var2, I) - A(É, I);
                     boolean var5 = var3 < 0 || var3 >= å;
                     boolean var1 = var4 < 0 || var4 > A;
                     if (var5 || var1) {
                        H(var0);
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean B() {
      return ü != null && I != null && ü.A == I.getOpposite();
   }

   private static void J() {
      f.clear();
      X.clear();
      Õ.clear();
      ÿ.clear();
      if (ª == AutoMineController.MiningMode.DRILL) {
         ArrayList var0 = new ArrayList();
         ArrayList var1 = new ArrayList();
         int var2 = Math.max(M(), Math.min(1, H()));
         var0.add(var2);

         while (var2 - 1 > M()) {
            int var3 = Math.min(2, var2 - 1 - M());
            var1.add(var3);
            var2 -= var3;
            var0.add(var2);
         }

         var1.add(0);
         boolean var24 = false;

         for (int var4 = 0; var4 < var0.size(); var4++) {
            boolean var5 = var4 == var0.size() - 1;
            int var6 = (Integer)var0.get(var4);
            int var7 = (Integer)var1.get(var4);
            int var8 = var4 == 0 ? H() : Õ.get(var4 - 1) - 1;
            int var9 = var5 ? M() : Math.max(M(), var6 - 1);
            X.add(f.size());
            Õ.add(var9);
            ÿ.add(var8);
            int var10 = Math.min(3, å);
            int var11 = (var10 - 1) / 2;
            ArrayList var12 = new ArrayList();

            for (int var13 = var10; var13 < å; var13++) {
               var12.add(var13);
            }

            boolean var30 = !var12.isEmpty();

            for (int var14 = 0; var14 < A; var14++) {
               boolean var15 = !var5 && !var30 && var14 == A - 1;
               f.add(new AutoMineController.State(A(var11, var6, var14), I.getOpposite(), var15, var15 ? var7 : 0, var4));
            }

            List var31 = B(A);

            for (int var32 = 0; var32 < var12.size(); var32++) {
               int var16 = (Integer)var12.get(var32);
               boolean var17 = var32 % 2 == 0 ^ var24;

               for (int var18 = 0; var18 < var31.size(); var18++) {
                  int var19 = var17 ? (Integer)var31.get(var31.size() - 1 - var18) : (Integer)var31.get(var18);
                  boolean var20 = !var5 && var32 == var12.size() - 1 && var18 == var31.size() - 1;
                  f.add(new AutoMineController.State(A(var16, var6, var19), Ë.getOpposite(), var20, var20 ? var7 : 0, var4));
               }
            }

            var24 = !var24;
         }
      } else {
         for (int var21 = 0; var21 < Ď; var21++) {
            boolean var22 = var21 == Ď - 1;
            X.add(f.size());
            Õ.add(-var21);
            ÿ.add(-var21);

            for (int var23 = 0; var23 < å; var23++) {
               boolean var25 = var23 % 2 == 1;
               Direction var26 = var23 == 0 ? I.getOpposite() : Ë.getOpposite();

               for (int var27 = 0; var27 < A; var27++) {
                  int var28 = var25 ? A - 1 - var27 : var27;
                  boolean var29 = !var22 && var23 == å - 1 && var27 == A - 1;
                  f.add(new AutoMineController.State(D(var23, var21, var28), var26, var29, var29 ? 1 : 0, var21));
               }
            }
         }
      }

      D = X.size();
   }

   private static List<Integer> B(int var0) {
      ArrayList var1 = new ArrayList();
      if (var0 <= 0) {
         return var1;
      }

      if (var0 <= 3) {
         var1.add(Math.min(1, var0 - 1));
         return var1;
      }

      int var2 = var0 - 2;

      for (byte var3 = 1; var3 < var2; var3 += 3) {
         var1.add(Integer.valueOf(var3));
      }

      var1.add(var2);
      return var1;
   }

   private static List<Integer> A(int var0) {
      ArrayList var2 = new ArrayList();
      int var3 = 0;

      while (var3 < var0) {
         int var1 = Math.min(3, var0 - var3);
         var2.add(var3 + (var1 - 1) / 2);
         var3 += var1;
      }

      return var2;
   }

   private static BlockPos A(int var0, int var1, int var2) {
      return É.offset(Ë, var0).up(var1).offset(I, var2 + 1);
   }

   private static BlockPos D(int var0, int var1, int var2) {
      return É.offset(Ë, var0).down(var1).offset(I, var2 + 1);
   }

   private static void e(MinecraftClient var0) {
      H(var0);
      X(var0);
      if (!s.isEmpty()) {
         j(var0);
      } else if (ü == null && !W(var0)) {
         Y(var0);
      } else {
         int var1 = 0;

         while (ü != null && A(var0, ü) && var1++ < 10) {
            Q(var0);
            if (Ė != AutoMineController.MiningPhase.THINK) {
               return;
            }

            if (ü == null && !W(var0)) {
               Y(var0);
               return;
            }
         }

         if (ü != null) {
            if (A(var0, ü)) {
               recoveredState = 3;
            } else if (var0.player != null && A(var0.player, ü.F)) {
               recoveredState = 1;
               Ė = AutoMineController.MiningPhase.LOOK;
               ¢ = 0;
               Q = 0;
               K();
               G();
            } else {
               recoveredState = 0;
               Ė = AutoMineController.MiningPhase.WALK;
               ¢ = 0;
               Î = 0.0F;
               ą = 0;
               N = 0.0;
               M = 0.0;
               ô = 9999;
               Ï = 0;
               K();
               G();
               Q = 0;
            }
         }
      }
   }

   private static void K(MinecraftClient var0) {
      ClientPlayerEntity var1 = var0.player;
      BlockPos var2 = ü.F;
      Vec3d var3 = C(var2);
      BlockPos var4 = C(var1, var2);
      double var5 = B(var1.getEntityPos(), var4);
      var1.getEyePos().distanceTo(Vec3d.ofCenter(var2));
      if (!(var5 <= 0.42) && !A(var1, var2)) {
         A(var0, var1, var4, var3);
         if (++¢ > 240) {
            H(var0);
            MaterialTotals.A("Could not reach mining target " + var2.getX() + "," + var2.getY() + "," + var2.getZ() + " — deferring it for the layer sweep.");
            g(var0);
         }
      } else {
         H(var0);
         Î = 0.0F;
         Ė = AutoMineController.MiningPhase.LOOK;
         ¢ = 0;
         recoveredState = 1;
         Q = 0;
         Ċ = -1;
         K();
      }
   }

   private static void recoveredHelper(MinecraftClient var0) {
      H(var0);
      X(var0);
      ClientPlayerEntity var1 = var0.player;
      ¢++;
      if (G(var0, ü.F)) {
         B(var0, var1);
      } else if (¢ >= 30) {
         B(var0, var1);
      } else {
         Vec3d var2 = C(ü.F);
         A(var1, var2, true);
      }
   }

   private static void B(MinecraftClient var0, ClientPlayerEntity var1) {
      Ė = AutoMineController.MiningPhase.BREAK;
      ¢ = 0;
      z = 0;
      e = 0;
      Ċ = 0;
      recoveredState = B() ? 0 : 1;
   }

   private static void h(MinecraftClient var0) {
      ClientPlayerEntity var1 = var0.player;
      ClientPlayerInteractionManager var2 = var0.interactionManager;
      BlockPos var3 = ü.F;
      H(var0);
      if (!F(var0)) {
         X(var0);
         if (++ä > 100) {
            MaterialTotals.A("Mining tool is no longer available in the hotbar - stopping.");
            A();
         }
      } else {
         ä = 0;
         if (D(var0, var3)) {
            X(var0);

            try {
               var2.cancelBlockBreaking();
            } catch (Throwable var6) {
            }

            MaterialTotals.A("Lava adjacent to target - stopping for safety.");
            A();
         } else if (I(var0, var3)) {
            X(var0);
            if (++Ċ >= 12) {
               if (ª == AutoMineController.MiningMode.DRILL) {
                  A(var0, var2, var3);
               } else {
                  B(var0);
               }
            }
         } else {
            Ċ = 0;
            if (!E(var0, var3)) {
               B(var0);
            } else {
               BlockPos var4 = d(var0);
               boolean var5 = A(var0, var1, var3, var4);
               if (var5) {
                  I(var0);
                  if (B()) {
                     var0.options.forwardKey.setPressed(true);
                  }

                  z++;
               } else {
                  X(var0);
               }

               ¢++;
               if (¢ > 160) {
                  try {
                     var2.cancelBlockBreaking();
                  } catch (Throwable var7) {
                  }

                  MaterialTotals.A("Mining target did not receive a confirmed world update - deferring it for a later sweep.");
                  f(var0);
               }
            }
         }
      }
   }

   private static void V(MinecraftClient var0) {
      ClientPlayerEntity var1 = var0.player;
      ClientPlayerInteractionManager var2 = var0.interactionManager;
      H(var0);
      if (!F(var0)) {
         X(var0);
         if (++ä > 100) {
            MaterialTotals.A("Mining tool is no longer available in the hotbar - stopping.");
            A();
         }
      } else {
         ä = 0;
         if (¤ != null) {
            if (I(var0, ¤)) {
               X(var0);
               if (++Ċ >= 12) {
                  try {
                     var2.cancelBlockBreaking();
                  } catch (Throwable var5) {
                  }

                  E(¤);
                  ¤ = null;
                  Ċ = 0;
                  z = 0;
                  ¢ = 0;
               }
            } else {
               Ċ = 0;
               if (!E(var0, ¤)) {
                  f(var0);
               } else if (D(var0, ¤)) {
                  MaterialTotals.A("Lava adjacent to a Drill 3x3 target - stopping for safety.");
                  A();
               } else {
                  BlockPos var7 = O.peekFirst();
                  boolean var4 = A(var0, var1, ¤, var7);
                  ¢++;
                  if (var4) {
                     I(var0);
                     if (B()) {
                        var0.options.forwardKey.setPressed(true);
                     }

                     z++;
                  } else {
                     X(var0);
                  }

                  if (¢ > 120) {
                     try {
                        var2.cancelBlockBreaking();
                     } catch (Throwable var6) {
                     }

                     MaterialTotals.A("Drill-ring target did not receive a confirmed world update - deferring the 3x3 job.");
                     f(var0);
                  }
               }
            }
         } else {
            while (!O.isEmpty()) {
               BlockPos var3 = O.pollFirst();
               if (var3 != null && D(var3)) {
                  ¤ = var3;
                  Ċ = 0;
                  z = 0;
                  ¢ = 0;
                  return;
               }
            }

            if (!A(var0, ü)) {
               ¥ = 0;
               if (ü != null) {
                  B(var0, ü.F);
               }

               if (O.isEmpty()) {
                  B(var0);
               }
            } else if (++¥ >= 12) {
               B(var0);
            }
         }
      }
   }

   private static void A(MinecraftClient var0, ClientPlayerInteractionManager var1, BlockPos var2) {
      X(var0);

      try {
         var1.cancelBlockBreaking();
      } catch (Throwable var3) {
      }

      Ê = var2;
      ¥ = 0;
      Ċ = 0;
      B(var0, var2);
      Ė = AutoMineController.MiningPhase.RING;
      ¢ = 0;
      z = 0;
      recoveredState = 0;
   }

   private static void B(MinecraftClient var0, BlockPos var1) {
      O.clear();
      ¤ = null;
      Direction var2 = A(ü);
      int[][] var3 = new int[][]{{-1, -1}, {0, -1}, {1, -1}, {1, 0}, {1, 1}, {0, 1}, {-1, 1}, {-1, 0}};
      byte var4 = 0;
      ArrayList var6 = new ArrayList(8);

      for (int var7 = 0; var7 < 8; var7++) {
         int var8 = (var4 + var7) % 8;
         BlockPos var9 = var1.offset(var2, var3[var8][0]).offset(Direction.UP, var3[var8][1]);
         if (D(var9) && !I(var0, var9) && E(var0, var9)) {
            var6.add(var9);
         }
      }

      O.addAll(var6);
   }

   private static void B(MinecraftClient var0) {
      X(var0);

      try {
         var0.interactionManager.cancelBlockBreaking();
      } catch (Throwable var2) {
      }

      H(var0);
      O.clear();
      ¤ = null;
      Ê = null;
      l = 0;
      if (ü != null && !A(var0, ü)) {
         f(var0);
      } else {
         if (ü != null) {
            F(var0, ü.F);
         }

         AutoMineController.State var1 = ü;
         recoveredState = 0;
         A(var0, var1, 1);
      }
   }

   private static void Q(MinecraftClient var0) {
      if (ü != null && !A(var0, ü)) {
         f(var0);
      } else {
         A(var0, ü, 2);
      }
   }

   private static void A(MinecraftClient var0, AutoMineController.State var1, int var2) {
      ü = null;
      if (var1 != null && var1.D) {
         B(var0, var1);
      } else {
         Ė = AutoMineController.MiningPhase.THINK;
         recoveredState = var2;
         ¢ = 0;
      }
   }

   private static void B(MinecraftClient var0, AutoMineController.State var1) {
      int var2 = var1.C >= 0 ? var1.C : P;
      int var3 = A(var0, var2);
      if (var3 > 0) {
         A(var0, var2, var3);
      } else {
         ò = 0;
         ċ = Math.min(D - 1, var2 + 1);
         y = Math.max(1, Math.min(2, var1.E));
         ë = (var0.player != null ? var0.player.getBlockPos().getY() : 0) - y;
         m = 0;
         u = 0;
         j = 0;
         Í = null;
         M(var0);
         A(var0);
         Ė = AutoMineController.MiningPhase.DIG_DOWN;
         ¢ = 0;
         recoveredState = 1;
      }
   }

   private static void A(MinecraftClient var0, int var1, int var2) {
      if (var1 >= 0 && var1 < X.size() && ++ò <= 3) {
         P = var1;
         ċ = -1;
         ü = null;
         Ñ = X.get(var1);
         O.clear();
         ¤ = null;
         Ê = null;
         Ė = AutoMineController.MiningPhase.THINK;
         ¢ = 0;
         recoveredState = 2;
         MaterialTotals.A("Layer " + (var1 + 1) + "/" + D + " has " + var2 + " block(s) left - starting recovery pass " + ò + "/3.");
      } else {
         MaterialTotals.A("Layer " + (var1 + 1) + " still contains " + var2 + " occupied block(s) after recovery passes - stopping without false completion.");
         A();
      }
   }

   private static void f(MinecraftClient var0) {
      X(var0);
      H(var0);
      if (var0.interactionManager != null) {
         try {
            var0.interactionManager.cancelBlockBreaking();
         } catch (Throwable var1) {
         }
      }

      g(var0);
   }

   private static void g(MinecraftClient var0) {
      AutoMineController.State var1 = ü;
      if (var1 != null) {
         var1.B++;
      }

      ü = null;
      O.clear();
      ¤ = null;
      Ê = null;
      Ė = AutoMineController.MiningPhase.THINK;
      ¢ = 0;
      recoveredState = 2;
      if (var1 != null && var1.D) {
         A(var0, var1.C, A(var0, var1.C));
      }
   }

   private static void M(MinecraftClient var0) {
      ĕ = null;
      if (var0.player != null && Ñ < f.size()) {
         AutoMineController.State var1 = f.get(Ñ);
         Direction var2 = var1.A != null ? var1.A : I.getOpposite();
         BlockPos var3 = var1.F.offset(var2);
         ĕ = new BlockPos(var3.getX(), var0.player.getBlockPos().getY(), var3.getZ());
      }
   }

   private static void A(MinecraftClient var0) {
      int var10000 = var0 != null && var0.player != null ? var0.player.getBlockPos().getY() : 0;
      int var1 = var10000;
      é = var10000;
      ă = 0;
      String var2 = ĕ == null ? "here" : ĕ.getX() + "," + ĕ.getZ();
      MaterialTotals.A("Descent #" + ++µ + " from Y=" + var1 + " -> expect floor Y=" + ë + ", at " + var2 + " (job " + Ñ + "/" + f.size() + ")");
   }

   private static void R(MinecraftClient var0) {
      if (ċ >= 0 && ċ < D) {
         P = ċ;
         Ñ = X.get(P);
      }

      ċ = -1;
      ò = 0;
      ü = null;
      O.clear();
      ¤ = null;
      Ê = null;
      y = 0;
      U = null;
      ć = 0;
      Í = null;
      ĕ = null;
      Ė = AutoMineController.MiningPhase.THINK;
      ¢ = 0;
      z = 0;
      recoveredState = 3;
      boolean var1 = F(var0);
      int var2 = var0.player != null ? var0.player.getBlockPos().getY() : 0;
      int var3 = A(var0, P);
      MaterialTotals.A(
         "Layer "
            + (P + 1)
            + "/"
            + D
            + " active at Y="
            + var2
            + ", "
            + var3
            + " block(s) remaining, direction="
            + I
            + ", tool="
            + (var1 ? "ready" : "missing")
            + "."
      );
      if (!var1) {
         ä = 1;
      }
   }

   private static int A(MinecraftClient var0, int var1) {
      if (É != null && var0.world != null && var1 >= 0 && var1 < Õ.size()) {
         int var2 = 0;
         int var3 = Õ.get(var1);
         int var4 = ÿ.get(var1);

         for (int var5 = 0; var5 < å; var5++) {
            for (int var6 = 1; var6 <= A; var6++) {
               for (int var7 = var3; var7 <= var4; var7++) {
                  BlockPos var8 = É.offset(Ë, var5).up(var7).offset(I, var6);
                  if (!I(var0, var8)) {
                     var2++;
                  }
               }
            }
         }

         return var2;
      } else {
         return 0;
      }
   }

   private static int G(MinecraftClient var0) {
      if (É != null && var0.world != null) {
         int var1 = 0;

         for (int var2 = 0; var2 < å; var2++) {
            for (int var3 = 1; var3 <= A; var3++) {
               for (int var4 = M(); var4 <= H(); var4++) {
                  BlockPos var5 = É.offset(Ë, var2).up(var4).offset(I, var3);
                  if (!I(var0, var5)) {
                     var1++;
                  }
               }
            }
         }

         return var1;
      } else {
         return 0;
      }
   }

   private static void Y(MinecraftClient var0) {
      int var1 = G(var0);
      if (var1 == 0) {
         a(var0);
         if (++è < 20) {
            Ė = AutoMineController.MiningPhase.THINK;
            recoveredState = 0;
         } else {
            MaterialTotals.A("Auto-mine finished: configured volume stayed verified clear through the final server-update window.");
            A();
         }
      } else {
         è = 0;
         if (J(var0)) {
            Ė = AutoMineController.MiningPhase.THINK;
            recoveredState = 0;
         } else {
            MaterialTotals.A("Auto-mine stopped incomplete: " + var1 + " occupied block(s) remain after bounded cleanup passes.");
            A();
         }
      }
   }

   private static void T(MinecraftClient var0) {
      ClientPlayerEntity var1 = var0.player;
      if (Å > 0 && µ > Å) {
         MaterialTotals.A("Runaway descent (#" + µ + " of " + Å + " planned) — stopping.");
         A();
      } else {
         if (ă == 0 && ĕ != null) {
            if (B(var1.getEntityPos(), ĕ) > 0.42) {
               A(var0, var1, ĕ, Vec3d.ofCenter(ĕ));
               if (++¢ > 240) {
                  ĕ = null;
               }

               return;
            }

            ĕ = null;
            ¢ = 0;
            â = 0;
            ë = var1.getBlockPos().getY() - (y <= 0 ? 2 : Math.max(1, Math.min(2, y)));
         }

         H(var0);
         X(var0);
         if (â < 4) {
            Vec3d var18 = Vec3d.ofCenter(var1.getBlockPos().down()).add(0.0, -0.15, 0.0);
            B(var1, var18);
            â++;
         } else {
            int var2 = y <= 0 ? 2 : Math.max(1, Math.min(2, y));
            int var3 = é - var2;
            int var4 = var1.getBlockPos().getY();
            if (ă > var2 + 3) {
               X(var0);

               try {
                  var0.interactionManager.cancelBlockBreaking();
               } catch (Throwable var10) {
               }

               MaterialTotals.A("Descent stalled (" + ă + " blocks, still Y=" + var4 + ", target " + var3 + ") — stopping.");
               A();
            } else if (var4 <= var3) {
               X(var0);

               try {
                  var0.interactionManager.cancelBlockBreaking();
               } catch (Throwable var11) {
               }

               if (!var1.isOnGround()) {
                  if (++¢ > 80) {
                     MaterialTotals.A("Player did not settle after reaching the next layer - stopping safely.");
                     A();
                  }
               } else {
                  int var19 = var1.getBlockPos().getY();
                  if (var19 < var3) {
                     MaterialTotals.A("Fell past the floor (Y=" + var19 + ", wanted " + var3 + ") — building back up.");
                     ë = var3;
                     Đ = null;
                     ē = 0;
                     Ė = AutoMineController.MiningPhase.CAVE_FILL;
                     ¢ = 0;
                     recoveredState = 2;
                  } else {
                     R(var0);
                  }
               }
            } else if (!var1.isOnGround()) {
               X(var0);

               try {
                  var0.interactionManager.cancelBlockBreaking();
               } catch (Throwable var12) {
               }

               if (++¢ > 200) {
                  MaterialTotals.A("Descent did not settle on the next layer - stopping safely.");
                  A();
               }
            } else {
               Í = var1.getBlockPos().down();
               int var5 = 0;
               int var6 = 1;

               while (var6 <= 4 && I(var0, Í.down(var6))) {
                  var5 = var6++;
               }

               if (var5 >= 2) {
                  X(var0);

                  try {
                     var0.interactionManager.cancelBlockBreaking();
                  } catch (Throwable var13) {
                  }

                  Đ = Í.down();
                  c = var3 - 1;
                  ē = 0;
                  Ė = AutoMineController.MiningPhase.CAVE_FILL;
                  ¢ = 0;
                  recoveredState = 2;
                  MaterialTotals.A("Open cave " + var5 + "+ blocks under the floor — filling in.");
               } else if (var4 - 1 == var3 && I(var0, Í.down())) {
                  X(var0);

                  try {
                     var0.interactionManager.cancelBlockBreaking();
                  } catch (Throwable var14) {
                  }

                  Đ = Í.down();
                  c = var3 - 1;
                  ē = 0;
                  Ė = AutoMineController.MiningPhase.CAVE_FILL;
                  ¢ = 0;
                  recoveredState = 2;
                  MaterialTotals.A("No floor under the descent at Y=" + (Í.getY() - 1) + " — filling in.");
               } else if (I(var0, Í)) {
                  X(var0);
                  z = 0;
                  recoveredState = 2;
                  if (++¢ > 200) {
                     MaterialTotals.A("Descent remained over an unconfirmed floor opening - stopping safely.");
                     A();
                  }
               } else if (!E(var0, Í)) {
                  X(var0);

                  try {
                     var0.interactionManager.cancelBlockBreaking();
                  } catch (Throwable var15) {
                  }

                  MaterialTotals.A("Unbreakable block under the descent at Y=" + Í.getY() + " — stopping.");
                  A();
               } else {
                  Vec3d var7 = Vec3d.ofCenter(Í).add(0.0, -0.15, 0.0);
                  B(var1, var7);
                  float[] var8 = A(var1.getEyePos(), var7);
                  float var9 = Math.abs(var8[1] - var1.getPitch());
                  if (var9 > 15.0F) {
                     X(var0);
                  } else if (!F(var0)) {
                     X(var0);
                     if (++ä > 100) {
                        MaterialTotals.A("Mining tool is no longer available during the layer descent - stopping.");
                        A();
                     }
                  } else {
                     ä = 0;
                     I(var0);
                     z++;
                     if (!I(var0, Í) && E(var0, Í)) {
                        if (z > 160) {
                           X(var0);

                           try {
                              var0.interactionManager.cancelBlockBreaking();
                           } catch (Throwable var16) {
                           }

                           MaterialTotals.A("Layer descent block was not confirmed broken by the world - stopping without advancing layers.");
                           A();
                        }
                     } else {
                        X(var0);

                        try {
                           var0.interactionManager.cancelBlockBreaking();
                        } catch (Throwable var17) {
                        }

                        MaterialTotals.A("  dig " + ++ă + " at Y=" + Í.getY() + " (Y " + var4 + " -> target " + var3 + ")");
                        z = 0;
                        ¢ = 0;
                        recoveredState = 1;
                        F(var0, Í);
                     }
                  }
               }
            }
         }
      }
   }

   private static void i(MinecraftClient var0) {
      ClientPlayerEntity var1 = var0.player;
      ClientPlayerInteractionManager var2 = var0.interactionManager;
      H(var0);
      X(var0);
      if (¢ == 0 && u == 0) {
         A(var1);
      }

      ¢++;
      if (u >= £.size()) {
         var0.options.jumpKey.setPressed(false);
         D(var0);
         Ė = AutoMineController.MiningPhase.THINK;
         recoveredState = 3;
         ¢ = 0;
      } else {
         BlockPos var3 = £.get(u);
         if (!I(var0, var3)) {
            var0.options.jumpKey.setPressed(false);
            u++;
            ¢ = 0;
            recoveredState = 0;
         } else if (!k(var0)) {
            MaterialTotals.A("No blocks in hotbar to place the required floor - stopping without skipping it.");
            var0.options.jumpKey.setPressed(false);
            A();
         } else {
            if (¢ == 0) {
               R = 2;
            }

            boolean var4 = var1.isOnGround();
            if (var4 && ¢ <= R) {
               var0.options.jumpKey.setPressed(true);
            } else {
               var0.options.jumpKey.setPressed(false);
               if (¢ >= R + 2) {
                  if (A(var0, var2, var1, var3)) {
                     u++;
                     m = 0;
                     ¢ = 0;
                     recoveredState = 2;
                  } else {
                     if (++m > 35) {
                        var0.options.jumpKey.setPressed(false);
                        MaterialTotals.A("Floor placement was not confirmed by the world - stopping instead of skipping it.");
                        A();
                     }
                  }
               }
            }
         }
      }
   }

   private static void U(MinecraftClient var0) {
      ClientPlayerEntity var1 = var0.player;
      H(var0);
      X(var0);
      if (Đ != null) {
         var0.options.jumpKey.setPressed(false);
         if (!I(var0, Đ)) {
            if (Đ.getY() <= c) {
               Đ = null;
               D(var0);
               if (!F(var0)) {
                  MaterialTotals.A("Cave support was built, but the mining tool is missing - stopping.");
                  A();
               } else {
                  â = 0;
                  Ė = AutoMineController.MiningPhase.DIG_DOWN;
                  ¢ = 0;
                  z = 0;
                  recoveredState = 3;
                  MaterialTotals.A("Cave support confirmed - resuming the planned layer descent.");
               }
            } else {
               Đ = Đ.down();
               ¢ = 0;
               recoveredState = 1;
            }
         } else if (!k(var0)) {
            MaterialTotals.A("No blocks to build a safe support under the descent - stopping.");
            A();
         } else {
            ¢++;
            A(var0, var0.interactionManager, var1, Đ);
            if (¢ > 200) {
               MaterialTotals.A("Cave support placement was not confirmed by the world - stopping.");
               A();
            }
         }
      } else {
         int var2 = var1.getBlockPos().getY();
         if (var2 >= ë) {
            var0.options.jumpKey.setPressed(false);
            if (var1.isOnGround()) {
               D(var0);
               MaterialTotals.A("Cave recovery complete at Y=" + var2 + " — resuming mining.");
               R(var0);
            } else if (++¢ > 80) {
               MaterialTotals.A("Cave recovery did not settle on solid ground - stopping safely.");
               A();
            }
         } else if (!k(var0)) {
            MaterialTotals.A("No blocks to fill cave — stopping.");
            var0.options.jumpKey.setPressed(false);
            A();
         } else {
            ¢++;
            var1.getBlockPos().down();
            boolean var3 = var1.isOnGround();
            if (var3) {
               var0.options.jumpKey.setPressed(¢ % 8 < 3);
            } else {
               var0.options.jumpKey.setPressed(false);
               BlockPos var4;
               if (¢ % 8 >= 4 && I(var0, var4 = var1.getBlockPos().down())) {
                  A(var0, var0.interactionManager, var1, var4);
               }
            }

            if (¢ > 200) {
               MaterialTotals.A("Cave-fill failed to reach Y=" + ë + " — stopping.");
               var0.options.jumpKey.setPressed(false);
               A();
            }
         }
      }
   }

   private static boolean C(MinecraftClient var0, BlockPos var1) {
      if (var0.world == null) {
         return false;
      }

      BlockState var2 = var0.world.getBlockState(var1);
      return var2 != null && !var2.isAir() ? var2.getBlock() instanceof FallingBlock : false;
   }

   private static int H() {
      return ª == AutoMineController.MiningMode.DRILL ? 2 : 0;
   }

   private static int M() {
      return ª == AutoMineController.MiningMode.DRILL ? 3 - Ď : -(Ď - 1);
   }

   private static boolean G(BlockPos var0) {
      if (É == null) {
         return false;
      }

      int var1 = A(var0, Ë) - A(É, Ë);
      int var2 = A(var0, I) - A(É, I);
      return var1 >= 0 && var1 < å && var2 >= 1 && var2 <= A;
   }

   private static boolean A(BlockPos var0) {
      if (É == null) {
         return false;
      }

      int var1 = A(var0, Ë) - A(É, Ë);
      int var2 = A(var0, I) - A(É, I);
      return var1 >= 0 && var1 < å && var2 >= 0 && var2 <= A;
   }

   private static BlockPos F(BlockPos var0) {
      if (É == null) {
         return var0;
      }

      int var1 = A(var0, Ë) - A(É, Ë);
      int var2 = A(var0, I) - A(É, I);
      var1 = Math.max(0, Math.min(var1, å - 1));
      var2 = Math.max(0, Math.min(var2, A));
      return É.offset(Ë, var1).offset(I, var2);
   }

   private static boolean D(BlockPos var0) {
      if (É != null && G(var0)) {
         int var1 = var0.getY() - É.getY();
         return var1 >= M() && var1 <= H();
      } else {
         return false;
      }
   }

   private static boolean B(BlockPos var0) {
      return É != null && G(var0) ? var0.getY() - É.getY() > H() : false;
   }

   private static int A(BlockPos var0, Direction var1) {
      return var0.getX() * var1.getOffsetX() + var0.getY() * var1.getOffsetY() + var0.getZ() * var1.getOffsetZ();
   }

   private static void E(BlockPos var0) {
      if (var0 != null) {
         if (L.size() <= 96) {
            L.put(var0.toImmutable(), 30);
            Direction[] var4;
            int var3 = (var4 = new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST}).length;

            for (int var2 = 0; var2 < var3; var2++) {
               Direction var1 = var4[var2];
               BlockPos var5 = var0.offset(var1).toImmutable();
               L.putIfAbsent(var5, 30);
            }
         }
      }
   }

   private static void O(MinecraftClient var0) {
      if (û && var0.world != null && É != null && !L.isEmpty()) {
         Iterator var1 = L.entrySet().iterator();

         while (var1.hasNext()) {
            Entry var2 = (Entry)var1.next();
            BlockPos var3 = (BlockPos)var2.getKey();
            int var4 = (Integer)var2.getValue() - 1;

            for (int var5 = -3; var5 <= ď + 6; var5++) {
               BlockPos var6 = var3.up(var5);
               if (C(var0, var6)) {
                  if (D(var6)) {
                     if (!s.contains(var6)) {
                        s.add(var6.toImmutable());
                     }
                  } else if (B(var6) && !Č.contains(var3)) {
                     Č.add(var3.toImmutable());
                  }
               }
            }

            if (var4 <= 0) {
               var1.remove();
            } else {
               var2.setValue(var4);
            }
         }
      }
   }

   private static void F(MinecraftClient var0, BlockPos var1) {
      E(var1);
   }

   private static void j(MinecraftClient var0) {
      if (Ė != AutoMineController.MiningPhase.GRAVEL_CLEAR) {
         Ä = ü;
         o = Ñ;
         C = Ė;
         k.clear();
         k.addAll(O);
         w = ¤;
         ý = s.pollFirst();
         if (ý == null) {
            l(var0);
         } else {
            X(var0);
            if (var0.interactionManager != null) {
               try {
                  var0.interactionManager.cancelBlockBreaking();
               } catch (Throwable var1) {
               }
            }

            b(var0);
            Ė = AutoMineController.MiningPhase.GRAVEL_CLEAR;
            ¢ = 0;
            z = 0;
            Ċ = 0;
            recoveredState = 0;
            K();
         }
      }
   }

   private static void C(MinecraftClient var0) {
      ClientPlayerEntity var1 = var0.player;
      if (var1 == null) {
         A();
      } else if (!b(var0) && !F(var0)) {
         X(var0);
         if (++ä > 100) {
            MaterialTotals.A("No shovel or mining tool is available for gravel recovery - stopping.");
            A();
         }
      } else {
         ä = 0;
         if (ý != null && I(var0, ý)) {
            X(var0);
            if (++Ċ < 12) {
               return;
            }

            BlockPos var2 = ý;
            ý = null;
            Ċ = 0;
            z = 0;
            ¢ = 0;
            F(var0, var2);
         } else if (ý != null && !E(var0, ý)) {
            ý = null;
            Ċ = 0;
         }

         if (ý == null) {
            if (s.isEmpty()) {
               l(var0);
               return;
            }

            ý = s.pollFirst();
            ¢ = 0;
            z = 0;
            Ċ = 0;
            K();
         }

         Ċ = 0;
         if (var1.getEyePos().distanceTo(Vec3d.ofCenter(ý)) > 4.35) {
            if (!D(ý) && !A(ý)) {
               ý = null;
               if (s.isEmpty()) {
                  l(var0);
               } else {
                  ý = s.pollFirst();
                  ¢ = 0;
                  z = 0;
               }
            } else {
               BlockPos var6 = C(var1, ý);
               A(var0, var1, var6, Vec3d.ofCenter(ý));
               if (++¢ > 240) {
                  MaterialTotals.A("Could not reach a gravel target - deferring it and resuming the mining queue.");
                  ý = null;
                  z = 0;
                  ¢ = 0;
               }
            }
         } else {
            BlockPos var5 = s.peekFirst();
            boolean var3 = A(var0, var1, ý, var5);
            ¢++;
            if (!var3) {
               X(var0);
               if (¢ > 120) {
                  MaterialTotals.A("Gravel target could not be aimed at safely - deferring it.");
                  ý = null;
                  z = 0;
                  ¢ = 0;
               }
            } else {
               I(var0);
               z++;
               if (z > 160) {
                  X(var0);

                  try {
                     var0.interactionManager.cancelBlockBreaking();
                  } catch (Throwable var4) {
                  }

                  MaterialTotals.A("Gravel break was not confirmed by the world - deferring it.");
                  ý = null;
                  z = 0;
                  ¢ = 0;
               }
            }
         }
      }
   }

   private static void l(MinecraftClient var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      X(var1);
      if (var1.interactionManager != null) {
         try {
            var1.interactionManager.cancelBlockBreaking();
         } catch (Throwable var4) {
         }
      }

      Z(var1);
      D(var1);
      F(var1);
      if (Ä != null) {
         ü = Ä;
         Ñ = o;
         Ä = null;
         if (C == AutoMineController.MiningPhase.RING && (w != null || !k.isEmpty())) {
            O.clear();

            for (BlockPos var2 : k) {
               if (!I(var0, var2) && E(var0, var2)) {
                  O.add(var2);
               }
            }

            ¤ = w != null && !I(var0, w) && E(var0, w) ? w : null;
            Ė = ¤ == null && O.isEmpty() ? AutoMineController.MiningPhase.THINK : AutoMineController.MiningPhase.RING;
         } else {
            Ė = AutoMineController.MiningPhase.THINK;
         }

         ¢ = 0;
         recoveredState = 0;
      } else {
         ü = null;
         Ė = AutoMineController.MiningPhase.THINK;
         ¢ = 0;
         recoveredState = 0;
      }

      k.clear();
      w = null;
      C = null;
   }

   private static void n(MinecraftClient var0) {
      if (var0.player != null) {
         È = true;
         à = 0;
         V = 0;
         Û = null;
         Ĉ = null;
         x = var0.player.getHorizontalFacing();
         H(var0);
         X(var0);
         if (var0.interactionManager != null) {
            try {
               var0.interactionManager.cancelBlockBreaking();
            } catch (Throwable var4) {
            }
         }

         PlayerInventory var1 = var0.player.getInventory();
         if (Ó < 0) {
            Ó = var1.getSelectedSlot();
         }

         b = -1;

         for (int var2 = 0; var2 < 9; var2++) {
            ItemStack var3 = var1.getStack(var2);
            if (!var3.isEmpty() && var3.getItem() == Items.OBSIDIAN) {
               b = var2;
               var1.setSelectedSlot(var2);
               break;
            }
         }

         if (b < 0) {
            var0.player.networkHandler.sendChatCommand("ah obsidian buy 20");
            MaterialTotals.A("Cliff detected! Buying obsidian from /ah...");
         } else {
            MaterialTotals.A("Cliff detected! Bridging over...");
         }

         Ė = AutoMineController.MiningPhase.BRIDGE;
         ¢ = 0;
      }
   }

   private static void L(MinecraftClient var0) {
      ClientPlayerEntity var1 = var0.player;
      if (var1 == null) {
         A();
      } else {
         ¢++;
         if (++à > 200) {
            MaterialTotals.A("Bridge placement timed out before a safe path was confirmed - stopping.");
            A();
         } else {
            PlayerInventory var2 = var1.getInventory();
            ItemStack var3 = var2.getSelectedStack();
            if (var3.isEmpty() || var3.getItem() != Items.OBSIDIAN) {
               b = -1;

               for (int var4 = 0; var4 < 9; var4++) {
                  ItemStack var5 = var2.getStack(var4);
                  if (!var5.isEmpty() && var5.getItem() == Items.OBSIDIAN) {
                     b = var4;
                     var2.setSelectedSlot(var4);
                     break;
                  }
               }

               if (b < 0 && à > 40) {
                  MaterialTotals.A("No obsidian available for a safe bridge - stopping at the edge.");
                  A();
                  return;
               }

               if (b < 0) {
                  H(var0);
                  var0.options.sneakKey.setPressed(true);
                  return;
               }
            }

            X(var0);
            var0.options.sneakKey.setPressed(true);
            BlockPos var10 = var1.getBlockPos();
            Direction var11 = x != null ? x : var1.getHorizontalFacing();
            BlockPos var6 = var10.offset(var11);
            BlockPos var7 = var6.down();
            if (!I(var0, var6) || !I(var0, var6.up())) {
               MaterialTotals.A("Bridge path is blocked - stopping before mining an unintended block.");
               A();
            } else if (I(var0, var7)) {
               H(var0);
               var0.options.sneakKey.setPressed(true);
               Û = var7.toImmutable();
               A(var0, var0.interactionManager, var1, var7);
            } else {
               if (Û != null && Û.equals(var7)) {
                  Ĉ = var7.toImmutable();
                  Û = null;
                  V++;
               } else {
                  if ((Ĉ == null || !Ĉ.equals(var7)) && V > 0) {
                     N(var0);
                     return;
                  }

                  if (V == 0 && Û == null) {
                     N(var0);
                     return;
                  }
               }

               float var8 = B(var1.getEntityPos(), Vec3d.ofCenter(var6));
               float var9 = Math.abs(MathHelper.wrapDegrees(var8 - var1.getYaw()));
               if (var9 > 5.0F) {
                  B(var1, var8, var1.getPitch(), 1.0F);
                  var0.options.forwardKey.setPressed(false);
               } else {
                  var0.options.forwardKey.setPressed(true);
               }

               var0.options.backKey.setPressed(false);
               var0.options.rightKey.setPressed(false);
               var0.options.leftKey.setPressed(false);
            }
         }
      }
   }

   private static void N(MinecraftClient var0) {
      È = false;
      à = 0;
      Û = null;
      Ĉ = null;
      x = null;
      U = null;
      ć = 0;
      var0.options.sneakKey.setPressed(false);
      H(var0);
      X(var0);
      if (var0.interactionManager != null) {
         try {
            var0.interactionManager.cancelBlockBreaking();
         } catch (Throwable var1) {
         }
      }

      D(var0);
      F(var0);
      MaterialTotals.A("Bridge complete! Resuming mining...");
      Ė = AutoMineController.MiningPhase.THINK;
      ¢ = 0;
      recoveredState = 1;
   }

   private static void A(ClientPlayerEntity var0) {
      £.clear();
      BlockPos var1 = var0.getBlockPos().down();
      £.add(var1.offset(Ë));
      £.add(var1.offset(Ë.getOpposite()));
   }

   private static boolean A(MinecraftClient var0, ClientPlayerInteractionManager var1, ClientPlayerEntity var2, BlockPos var3) {
      if (var0 != null && var1 != null && var2 != null && var3 != null && var0.world != null) {
         if (!I(var0, var3)) {
            if (U != null && U.equals(var3)) {
               U = null;
               ć = 0;
            }

            return true;
         } else {
            if (var2.getBoundingBox().intersects(new Box(var3))) {
               return false;
            }

            if (U != null) {
               if (!I(var0, U)) {
                  U = null;
                  ć = 0;
               } else {
                  if (ć++ < 12) {
                     return false;
                  }

                  U = null;
                  ć = 0;
               }
            }

            Direction[] var7;
            int var6 = (var7 = new Direction[]{Direction.DOWN, I.getOpposite(), I, Ë, Ë.getOpposite(), Direction.UP}).length;

            for (int var5 = 0; var5 < var6; var5++) {
               Direction var4 = var7[var5];
               BlockPos var8 = var3.offset(var4);
               BlockState var9 = var0.world.getBlockState(var8);
               if (var9 != null && !var9.isAir() && !var9.isReplaceable()) {
                  Direction var10 = var4.getOpposite();
                  Vec3d var11 = Vec3d.ofCenter(var8).add(var10.getOffsetX() * 0.5, var10.getOffsetY() * 0.5, var10.getOffsetZ() * 0.5);
                  Vec3d var12 = var2.getEyePos();
                  if (!(var12.distanceTo(var11) > 4.35) && A(var0, var12, var11, var8, var10)) {
                     if (!A(var0, var2, var8, var10)) {
                        A(var2, var11, true);
                        return false;
                     }

                     BlockHitResult var13 = new BlockHitResult(var11, var10, var8, false);

                     try {
                        ActionResult var14 = var1.interactBlock(var2, Hand.MAIN_HAND, var13);
                        if (var14.isAccepted()) {
                           var2.swingHand(Hand.MAIN_HAND);
                           if (I(var0, var3)) {
                              U = var3.toImmutable();
                              ć = 0;
                              return false;
                           }

                           return true;
                        }
                     } catch (Throwable var15) {
                     }
                  }
               }
            }

            return !I(var0, var3);
         }
      } else {
         return false;
      }
   }

   private static boolean A(MinecraftClient var0, Vec3d var1, Vec3d var2, BlockPos var3, Direction var4) {
      RaycastContext var5 = new RaycastContext(var1, var2, ShapeType.COLLIDER, FluidHandling.NONE, var0.player);
      BlockHitResult var6 = var0.world.raycast(var5);
      return var6 != null && var3.equals(var6.getBlockPos()) && var6.getSide() == var4;
   }

   private static boolean A(MinecraftClient var0, ClientPlayerEntity var1, BlockPos var2, Direction var3) {
      Vec3d var4 = var1.getEyePos();
      double var5 = Math.toRadians(var1.getYaw());
      double var7 = Math.toRadians(var1.getPitch());
      double var9 = Math.cos(var7);
      Vec3d var11 = new Vec3d(var4.x - Math.sin(var5) * var9 * 4.35, var4.y - Math.sin(var7) * 4.35, var4.z + Math.cos(var5) * var9 * 4.35);
      RaycastContext var12 = new RaycastContext(var4, var11, ShapeType.COLLIDER, FluidHandling.NONE, var1);
      BlockHitResult var13 = var0.world.raycast(var12);
      return var13 != null && var2.equals(var13.getBlockPos()) && var13.getSide() == var3;
   }

   private static boolean B(ItemStack var0) {
      if (var0 != null && !var0.isEmpty() && !(var0.getItem() instanceof BlockItem) && !(var0.getItem() instanceof ShovelItem)) {
         String var1 = var0.getName().getString();
         String var2 = var0.getItem().getDefaultStack().getName().getString();
         String var3 = (var1 + " " + var2).toLowerCase(Locale.ROOT);
         return ª != AutoMineController.MiningMode.DRILL ? var3.contains("pickaxe") : var3.contains("drill") || var3.contains("3x3") || var3.contains("3 x 3");
      } else {
         return false;
      }
   }

   private static boolean A(ItemStack var0) {
      if (!B(var0)) {
         return false;
      }

      if (ª != AutoMineController.MiningMode.DRILL) {
         return true;
      }

      String var1 = var0.getName().getString();
      String var2 = var0.getItem().getDefaultStack().getName().getString();
      return var1.equals(ï) && var2.equals(v);
   }

   private static boolean F(MinecraftClient var0) {
      if (var0 != null && var0.player != null) {
         PlayerInventory var1 = var0.player.getInventory();
         ItemStack var2 = var1.getSelectedStack();
         if (!var2.isEmpty() && var2.getItem() == Á && A(var2)) {
            ã = var1.getSelectedSlot();
            return true;
         }

         for (int var3 = 0; var3 < 9; var3++) {
            ItemStack var4 = var1.getStack(var3);
            if (!var4.isEmpty() && var4.getItem() == Á && A(var4)) {
               var1.setSelectedSlot(var3);
               ã = var3;
               ItemStack var5 = var1.getSelectedStack();
               if (!var5.isEmpty() && var5.getItem() == Á) {
                  return true;
               }

               return false;
            }
         }

         for (int var6 = 0; var6 < 9; var6++) {
            ItemStack var7 = var1.getStack(var6);
            if (A(var7)) {
               var1.setSelectedSlot(var6);
               ã = var6;
               Á = var7.getItem();
               if (ª == AutoMineController.MiningMode.NORMAL) {
                  ï = var7.getName().getString();
                  v = var7.getItem().getDefaultStack().getName().getString();
               }

               return A(var1.getSelectedStack());
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean k(MinecraftClient var0) {
      ClientPlayerEntity var2 = var0.player;
      PlayerInventory var3 = var2.getInventory();
      if (Ó < 0) {
         Ó = var3.getSelectedSlot();
      }

      ItemStack var1;
      if (!(var1 = var3.getSelectedStack()).isEmpty() && var1.getItem() instanceof BlockItem) {
         return true;
      }

      for (int var4 = 0; var4 < 9; var4++) {
         ItemStack var5 = var3.getStack(var4);
         if (!var5.isEmpty() && var5.getItem() instanceof BlockItem) {
            var3.setSelectedSlot(var4);
            return true;
         }
      }

      return false;
   }

   private static boolean b(MinecraftClient var0) {
      ClientPlayerEntity var1 = var0.player;
      PlayerInventory var2 = var1.getInventory();
      if (Ó < 0) {
         Ó = var2.getSelectedSlot();
      }

      if (var2.getSelectedStack().getItem() instanceof ShovelItem) {
         return true;
      }

      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = var2.getStack(var3);
         if (!var4.isEmpty() && var4.getItem() instanceof ShovelItem) {
            var2.setSelectedSlot(var3);
            return true;
         }
      }

      return false;
   }

   private static void D(MinecraftClient var0) {
      if (var0 != null && var0.player != null) {
         if (Ó >= 0 && Ó < 9) {
            try {
               var0.player.getInventory().setSelectedSlot(Ó);
            } catch (Throwable var1) {
            }
         }

         Ó = -1;
      } else {
         Ó = -1;
      }
   }

   private static boolean W(MinecraftClient var0) {
      if (!s.isEmpty()) {
         j(var0);
         return true;
      } else {
         return S(var0);
      }
   }

   private static boolean S(MinecraftClient var0) {
      while (Ñ < f.size()) {
         AutoMineController.State var1;
         if (!A(var0, var1 = f.get(Ñ++))) {
            ü = var1;
            ¢ = 0;
            z = 0;
            G();
            return true;
         }

         if (var1.D) {
            ü = var1;
            return true;
         }
      }

      return J(var0) ? S(var0) : false;
   }

   private static boolean J(MinecraftClient var0) {
      if (É != null && var0.world != null) {
         if (ð >= 3) {
            return false;
         }

         ð++;
         int var1 = f.size();

         for (int var2 = 0; var2 < å; var2++) {
            for (int var3 = 1; var3 <= A; var3++) {
               for (int var4 = M(); var4 <= H(); var4++) {
                  BlockPos var5 = É.offset(Ë, var2).up(var4).offset(I, var3);
                  if (!I(var0, var5) && E(var0, var5)) {
                     Direction var6 = null;
                     Direction[] var10;
                     int var9 = (var10 = new Direction[]{I.getOpposite(), Ë.getOpposite(), Ë, I}).length;

                     for (int var8 = 0; var8 < var9; var8++) {
                        Direction var7 = var10[var8];
                        if (I(var0, var5.offset(var7))) {
                           var6 = var7;
                           break;
                        }
                     }

                     if (var6 != null) {
                        f.add(new AutoMineController.State(var5, var6, false, 0, -1));
                     }
                  }
               }
            }
         }

         int var11 = f.size() - var1;
         if (var11 > 0) {
            MaterialTotals.A("Sweep " + ð + ": " + var11 + " block(s) left inside the box.");
         }

         return var11 > 0;
      } else {
         return false;
      }
   }

   private static Direction A(AutoMineController.State var0) {
      Direction var1 = var0 != null && var0.A != null ? var0.A : I.getOpposite();
      Direction var2 = var1.getOpposite();
      return var2.getAxis().isHorizontal() ? var2.rotateYClockwise() : Ë;
   }

   private static boolean A(MinecraftClient var0, AutoMineController.State var1) {
      if (var1 == null) {
         return true;
      }

      if (ª != AutoMineController.MiningMode.DRILL) {
         return I(var0, var1.F) || !E(var0, var1.F);
      }

      if (ð > 0) {
         return I(var0, var1.F) || !E(var0, var1.F);
      }

      Direction var2 = A(var1);

      for (int var3 = -1; var3 <= 1; var3++) {
         for (int var4 = -1; var4 <= 1; var4++) {
            BlockPos var5 = var1.F.offset(var2, var4).offset(Direction.UP, var3);
            if (D(var5) && !I(var0, var5) && E(var0, var5)) {
               return false;
            }
         }
      }

      return true;
   }

   private static BlockPos C(ClientPlayerEntity var0, BlockPos var1) {
      int var2 = var0.getBlockPos().getY();
      Direction var3 = ü != null && ü.A != null ? ü.A : I.getOpposite();
      BlockPos var4 = var1.offset(var3);
      return new BlockPos(var4.getX(), var2, var4.getZ());
   }

   private static boolean A(ClientPlayerEntity var0, BlockPos var1) {
      BlockPos var2 = C(var0, var1);
      BlockPos var3 = var0.getBlockPos();
      return var3.getX() == var2.getX() && var3.getZ() == var2.getZ() ? true : B(var0.getEntityPos(), var2) <= 0.42;
   }

   private static boolean D(ClientPlayerEntity var0, BlockPos var1) {
      BlockPos var2 = C(var0, var1);
      double var3 = B(var0.getEntityPos(), var2);
      double var5 = B(var0.getEntityPos(), var1);
      return var5 + 0.15 < var3;
   }

   private static void F() {
      N = 0.0;
      M = 0.0;
      ô = Integer.MAX_VALUE;
   }

   private static void A(MinecraftClient var0, ClientPlayerEntity var1, BlockPos var2, Vec3d var3) {
      Vec3d var4 = var1.getEntityPos();
      var2 = F(var2);
      BlockPos var5 = var1.getBlockPos();
      if (!A(var5)) {
         H(var0);
      } else {
         double var6 = var2.getX() + 0.5;
         double var8 = var2.getZ() + 0.5;
         double var10 = var6 - var4.x;
         double var12 = var8 - var4.z;
         double var14 = Math.sqrt(var10 * var10 + var12 * var12);
         if (var14 < 0.32) {
            H(var0);
            Î = 0.0F;
         } else {
            float var16 = (float)(MathHelper.atan2(var12, var10) * (180.0 / Math.PI)) - 90.0F;
            float var17 = Math.abs(MathHelper.wrapDegrees(var16 - var1.getYaw()));
            if (var17 > 5.0F) {
               H(var0);
               B(var1, var16, var1.getPitch(), 1.0F);
               X(var0);
            } else {
               if (var1.isOnGround() && B() && Ė == AutoMineController.MiningPhase.WALK && var14 > 0.5) {
                  BlockPos var18 = var5.down().offset(var1.getHorizontalFacing(), 2);
                  boolean var19 = É == null || !G(var18);
                  if (var19 && I(var0, var18) && I(var0, var18.down())) {
                     n(var0);
                     return;
                  }
               }

               Î = 1.0F;
               var0.options.forwardKey.setPressed(true);
               var0.options.backKey.setPressed(false);
               var0.options.rightKey.setPressed(false);
               var0.options.leftKey.setPressed(false);
               var0.options.sprintKey.setPressed(var14 > 3.0 && B());
               boolean var21 = var1.horizontalCollision && var14 > 1.0 && var1.isOnGround();
               Ç = var21 ? Ç + 1 : 0;
               if (ç > 0) {
                  ç--;
               }

               if (var21 && ç == 0 && Ç > 8) {
                  var0.options.jumpKey.setPressed(true);
                  ç = 12;
               } else {
                  var0.options.jumpKey.setPressed(false);
               }

               X(var0);
            }
         }
      }
   }

   private static void A(MinecraftClient var0, ClientPlayerEntity var1) {
      var0.options.leftKey.setPressed(false);
      var0.options.rightKey.setPressed(false);
      var0.options.backKey.setPressed(false);
      var0.options.sprintKey.setPressed(false);
      var0.options.jumpKey.setPressed(false);
   }

   private static void H(MinecraftClient var0) {
      if (var0.options != null) {
         var0.options.forwardKey.setPressed(false);
         var0.options.backKey.setPressed(false);
         var0.options.leftKey.setPressed(false);
         var0.options.rightKey.setPressed(false);
         var0.options.jumpKey.setPressed(false);
         var0.options.sprintKey.setPressed(false);
         var0.options.sneakKey.setPressed(false);
      }
   }

   private static void G() {
      ā = 0.0F;
      Ă = 0.0F;
      Ą = 0.0F;
      g = 0.0F;
      h = 0.0F;
      i = 0.0F;
      Â = Integer.MAX_VALUE;
   }

   private static void I() {
   }

   private static Vec3d C(BlockPos var0) {
      return H(var0);
   }

   private static void K() {
      Ĕ = 1.0F;
   }

   private static void E() {
   }

   private static boolean A(ClientPlayerEntity var0, Vec3d var1, boolean var2) {
      float[] var3 = A(var0.getEyePos(), var1);
      return A(var0, var3[0], var3[1], var2);
   }

   private static boolean A(boolean var0, double var1, double var3, double var5) {
      return var0 ? var1 > var5 : var1 > var3;
   }

   private static boolean m(MinecraftClient var0) {
      if (!(var0.crosshairTarget instanceof BlockHitResult var2)) {
         return false;
      } else {
         if (var2.getType() != Type.BLOCK) {
            return false;
         }

         BlockPos var3 = var2.getBlockPos();
         return D(var3) && !I(var0, var3) && E(var0, var3);
      }
   }

   private static boolean G(MinecraftClient var0, BlockPos var1) {
      if (var0 != null && var1 != null) {
         HitResult var3 = var0.crosshairTarget;
         BlockHitResult var2;
         return var3 instanceof BlockHitResult && (var2 = (BlockHitResult)var3).getType() == Type.BLOCK && var2.getBlockPos().equals(var1);
      } else {
         return false;
      }
   }

   private static void D(ClientPlayerEntity var0) {
      float var1 = var0.getYaw() + Ã;
      float var2 = MathHelper.clamp(var0.getPitch() + æ, -90.0F, 90.0F);
      var0.setYaw(var1);
      var0.setPitch(var2);
      var0.setHeadYaw(var1);
      var0.bodyYaw = var0.bodyYaw + MathHelper.wrapDegrees(var1 - var0.bodyYaw) * 0.25F;
   }

   private static void B(ClientPlayerEntity var0, float var1, float var2, float var3) {
      float var5 = MathHelper.wrapDegrees(var1 - var0.getYaw());
      float var4;
      float var6 = (float)Math.sqrt(var5 * var5 + (var4 = var2 - var0.getPitch()) * var4);
      if (var6 <= 0.75F) {
         var0.setYaw(var1);
         var0.setPitch(MathHelper.clamp(var2, -90.0F, 90.0F));
         var0.setHeadYaw(var1);
      } else {
         float var7 = Math.min(var6, 12.0F * Math.max(0.25F, var3));
         float var8 = var5 / var6;
         float var9 = var4 / var6;
         float var10 = var0.getYaw() + var8 * var7;
         float var11 = MathHelper.clamp(var0.getPitch() + var9 * var7, -90.0F, 90.0F);
         var0.setYaw(var10);
         var0.setPitch(var11);
         var0.setHeadYaw(var10);
         var0.bodyYaw = var0.bodyYaw + MathHelper.wrapDegrees(var10 - var0.bodyYaw) * 0.35F;
      }
   }

   private static void C(ClientPlayerEntity var0) {
   }

   private static Vec3d H(BlockPos var0) {
      int var2 = (I.ordinal() * 31 + Ë.ordinal()) * -1640531535;
      if (ü != null && ü.A != null) {
         var2 ^= ü.A.ordinal() * -2048144789;
      }

      double var3 = ((var2 >>> 3 & 0xFF) / 255.0 - 0.5) * 2.0 * 0.1;
      double var5 = ((var2 >>> 13 & 0xFF) / 255.0 - 0.5) * 2.0 * 0.1;
      double var7 = var0.getX() + 0.5;
      double var9 = var0.getY() + 0.5;
      double var11 = var0.getZ() + 0.5;
      Direction var1 = ü != null && ü.A != null ? ü.A : I.getOpposite();
      if (var1.getAxis().isHorizontal()) {
         var9 += var5;
      } else {
         var7 += var3;
         var11 += var5;
      }

      return new Vec3d(var7, var9, var11);
   }

   private static float A(Vec3d var0, BlockPos var1) {
      double var2 = Math.max(0.75, var0.distanceTo(Vec3d.ofCenter(var1)));
      return (float)Math.toDegrees(Math.atan2(0.1, var2));
   }

   private static boolean A(MinecraftClient var0, ClientPlayerEntity var1, BlockPos var2, BlockPos var3) {
      if (var2 == null) {
         return false;
      }

      Vec3d var6 = var1.getEyePos();
      Vec3d var7 = H(var2);
      float[] var8 = A(var6, var7);
      float var9 = A(var6, var2);
      HitResult var10 = var0.crosshairTarget;
      BlockHitResult var4;
      boolean var5 = var10 instanceof BlockHitResult && (var4 = (BlockHitResult)var10).getType() == Type.BLOCK && var4.getBlockPos().equals(var2);
      if (var5) {
         return true;
      }

      float var11 = Math.abs(MathHelper.wrapDegrees(var8[0] - var1.getYaw()));
      float var12 = Math.abs(var8[1] - var1.getPitch());
      if (var11 > var9 || var12 > var9) {
         B(var1, var8[0], var8[1], 1.0F);
      }

      return false;
   }

   private static void A(ClientPlayerEntity var0, float var1, float var2, float var3) {
      B(var0, var1, var2, 1.0F);
   }

   private static boolean A(ClientPlayerEntity var0, float var1, float var2, boolean var3) {
      A(var0, var1, var2, var3 ? 2.0F : 1.6F);
      float var4 = var3 ? 7.5F : 11.5F;
      return Math.abs(MathHelper.wrapDegrees(var1 - var0.getYaw())) <= var4 && Math.abs(var2 - var0.getPitch()) <= var4;
   }

   private static void B(ClientPlayerEntity var0, Vec3d var1) {
      float[] var2 = A(var0.getEyePos(), var1);
      B(var0, var2[0], var2[1], 1.0F);
   }

   private static void A(ClientPlayerEntity var0, Vec3d var1) {
      float[] var2 = A(var0.getEyePos(), var1);
      float var3 = MathHelper.wrapDegrees(var2[0] - var0.getYaw());
      float var4 = var2[1] - var0.getPitch();
      if (Math.abs(var3) < 2.5F && Math.abs(var4) < 2.5F) {
         C(var0);
      } else {
         B(var0, var2[0], var2[1], 1.0F);
      }
   }

   private static void B(ClientPlayerEntity var0) {
   }

   private static float B(Vec3d var0, Vec3d var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.z - var0.z;
      return (float)(MathHelper.atan2(var4, var2) * (180.0 / Math.PI)) - 90.0F;
   }

   private static float[] A(Vec3d var0, Vec3d var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.y - var0.y;
      double var6 = var1.z - var0.z;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      float var10 = (float)(MathHelper.atan2(var6, var2) * (180.0 / Math.PI)) - 90.0F;
      float var11 = (float)(-(MathHelper.atan2(var4, var8) * (180.0 / Math.PI)));
      return new float[]{var10, MathHelper.clamp(var11, -90.0F, 90.0F)};
   }

   private static float A(float var0, float var1, float var2) {
      return var0 + MathHelper.wrapDegrees(var1 - var0) * var2;
   }

   private static Direction B(ClientPlayerEntity var0, BlockPos var1) {
      Vec3d var2 = var0.getRotationVector();
      Direction var3 = Direction.SOUTH;
      double var4 = -2.0;
      Direction[] var9;
      int var8 = (var9 = Direction.values()).length;

      for (int var7 = 0; var7 < var8; var7++) {
         Direction var6 = var9[var7];
         double var10 = -var2.x * var6.getOffsetX() - var2.y * var6.getOffsetY() - var2.z * var6.getOffsetZ();
         if (var10 > var4) {
            var4 = var10;
            var3 = var6;
         }
      }

      return var3;
   }

   private static boolean E(ClientPlayerEntity var0, BlockPos var1) {
      Vec3d var2 = Vec3d.ofCenter(var1).subtract(var0.getEyePos()).normalize();
      return var0.getRotationVector().dotProduct(var2) > 0.08;
   }

   private static boolean A(MinecraftClient var0, ClientPlayerEntity var1, BlockPos var2) {
      HitResult var4 = var0.crosshairTarget;
      BlockHitResult var3;
      if (var4 instanceof BlockHitResult && (var3 = (BlockHitResult)var4).getType() == Type.BLOCK && var3.getBlockPos().equals(var2)) {
         return true;
      }

      Vec3d var5 = var1.getEyePos();
      float[] var6 = A(var5, H(var2));
      float var7 = A(var5, var2);
      float var8 = Math.abs(MathHelper.wrapDegrees(var6[0] - var1.getYaw()));
      float var9 = Math.abs(var6[1] - var1.getPitch());
      return var8 <= var7 && var9 <= var7;
   }

   private static BlockPos d(MinecraftClient var0) {
      if (ª == AutoMineController.MiningMode.DRILL) {
         for (BlockPos var1 : O) {
            if (!I(var0, var1) && E(var0, var1)) {
               return var1;
            }
         }
      }

      int var3 = Ñ;

      while (var3 < f.size()) {
         AutoMineController.State var4;
         if (!A(var0, var4 = f.get(var3++))) {
            return var4.F;
         }
      }

      return null;
   }

   private static void Z(MinecraftClient var0) {
      if (!Č.isEmpty()) {
         Č.clear();
      }
   }

   private static double B(Vec3d var0, BlockPos var1) {
      double var2 = var0.x - (var1.getX() + 0.5);
      double var4 = var0.z - (var1.getZ() + 0.5);
      return Math.sqrt(var2 * var2 + var4 * var4);
   }

   private static boolean I(MinecraftClient var0, BlockPos var1) {
      if (var0.world == null) {
         return true;
      }

      BlockState var2 = var0.world.getBlockState(var1);
      return var2 == null || var2.isAir();
   }

   private static boolean E(MinecraftClient var0, BlockPos var1) {
      if (var0.world == null) {
         return false;
      }

      BlockState var2 = var0.world.getBlockState(var1);
      return var2 != null && !var2.isAir() ? var2.getHardness(var0.world, var1) >= 0.0F : false;
   }

   private static boolean A(MinecraftClient var0, BlockPos var1) {
      if (var0.world == null) {
         return false;
      }

      FluidState var2 = var0.world.getFluidState(var1);
      if (var2.getFluid() == Fluids.LAVA) {
         return true;
      }

      BlockState var3 = var0.world.getBlockState(var1);
      return var3.isOf(Blocks.LAVA);
   }

   private static boolean H(MinecraftClient var0, BlockPos var1) {
      if (var0.world == null) {
         return false;
      }

      FluidState var2 = var0.world.getFluidState(var1);
      if (var2.getFluid() == Fluids.WATER) {
         return true;
      }

      BlockState var3 = var0.world.getBlockState(var1);
      return var3.isOf(Blocks.WATER);
   }

   private static boolean P(MinecraftClient var0) {
      if (var0.player != null && var0.world != null) {
         BlockPos var1 = var0.player.getBlockPos().up();
         BlockState var2 = var0.world.getBlockState(var1);
         return !var2.isAir() && var2.isOpaqueFullCube();
      } else {
         return false;
      }
   }

   private static boolean D(MinecraftClient var0, BlockPos var1) {
      Direction[] var5;
      int var4 = (var5 = Direction.values()).length;

      for (int var3 = 0; var3 < var4; var3++) {
         Direction var2 = var5[var3];
         if (A(var0, var1.offset(var2))) {
            return true;
         }
      }

      return false;
   }

   private static boolean c(MinecraftClient var0) {
      if (var0.player != null && var0.world != null && É != null) {
         BlockPos var5 = var0.player.getBlockPos();
         if (P(var0)) {
            if (++Ø > 100) {
               MaterialTotals.A("Suffocation recovery timed out - stopping for safety.");
               A();
               return true;
            }

            BlockPos var12 = var5.up();
            if (E(var0, var12)) {
               try {
                  var0.interactionManager.attackBlock(var12, Direction.UP);
               } catch (Throwable var7) {
               }

               var0.interactionManager.cancelBlockBreaking();
            }

            var0.options.jumpKey.setPressed(true);
            if (var0.player.getAir() <= 0) {
               MaterialTotals.A("Suffocating with no air — stopping for safety.");
               A();
               return true;
            } else {
               return true;
            }
         } else {
            Ø = 0;
            var0.options.jumpKey.setPressed(false);

            for (int var4 = -1; var4 <= 1; var4++) {
               for (int var3 = -1; var3 <= 1; var3++) {
                  for (int var2 = -1; var2 <= 2; var2++) {
                     BlockPos var1 = var5.add(var4, var2, var3);
                     if (A(var0, var1)) {
                        X(var0);
                        H(var0);
                        MaterialTotals.A("Lava detected near the mine — stopping for safety.");
                        A();
                        return true;
                     }
                  }
               }
            }

            for (int var11 = -1; var11 <= 1; var11++) {
               for (int var10 = -1; var10 <= 1; var10++) {
                  for (int var9 = -1; var9 <= 2; var9++) {
                     BlockPos var8 = var5.add(var11, var9, var10);
                     FluidState var6;
                     if (H(var0, var8) && ((var6 = var0.world.getFluidState(var8)).isStill() || var6.getLevel() >= 8)) {
                        X(var0);
                        H(var0);
                        MaterialTotals.A("Water detected near the mine — stopping for safety.");
                        A();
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

   private static void I(MinecraftClient var0) {
      var0.options.attackKey.setPressed(true);
   }

   private static void X(MinecraftClient var0) {
      var0.options.attackKey.setPressed(false);
   }

   private static void E(MinecraftClient var0) {
      H(var0);
   }

   private static void a(MinecraftClient var0) {
      if (var0 != null && var0.options != null) {
         H(var0);
         X(var0);
      }
   }

   public enum MiningMode {
      NORMAL,
      DRILL;
   }

   private enum MiningPhase {
      IDLE,
      THINK,
      WALK,
      LOOK,
      BREAK,
      RING,
      GRAVEL_CLEAR,
      DIG_DOWN,
      PLACE_FLOOR,
      CAVE_FILL,
      BRIDGE;
   }

   private static final class State {
      public final BlockPos F;
      public final Direction A;
      public final boolean D;
      public final int E;
      public final int C;
      public int B;

      public State(BlockPos var1, Direction var2, boolean var3, int var4, int var5) {
         this.F = var1;
         this.A = var2;
         this.D = var3;
         this.E = var4;
         this.C = var5;
      }
   }
}
