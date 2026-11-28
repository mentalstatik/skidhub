package dev.nova.client.module.rigging;

import dev.nova.client.paper.PaperGameClient;
import java.util.HashSet;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

@Environment(EnvType.CLIENT)
public class PaperWinnerTracker {
   private static final Item[] H;
   private static final PaperWinnerTracker P;
   public Item K;
   public Item I;
   public boolean D = true;
   public boolean J = false;
   public int B;
   public final Set<Integer> E;
   private final Item[] G = new Item[9];
   private final Item[] M = new Item[9];
   private boolean F;
   private boolean O;
   private String C;
   private String N;
   private boolean L;
   private boolean A;

   public PaperWinnerTracker() {
      this.K = Items.APPLE;
      this.I = Items.DIAMOND;

      for (int var1 = 0; var1 < 9; var1++) {
         Item[] var2 = this.G;
         Item[] var5 = H;
         Item var6 = var5[var1];
         var2[var1] = var6;
         Item[] var3 = this.M;
         Item[] var7 = H;
         Item var8 = var7[var1];
         var3[var1] = var8;
      }

      this.F = true;
      this.O = false;
      this.C = "Host";
      this.N = "Viewer";
      this.B = -1;
      HashSet var4 = new HashSet();
      this.E = var4;
      this.A = this.D;
   }

   public static PaperWinnerTracker I() {
      return P;
   }

   public boolean A() {
      return this.F;
   }

   public void C(boolean var1) {
      this.F = var1;
      if (var1) {
         System.arraycopy(this.G, 0, this.M, 0, 9);
      }
   }

   public boolean G() {
      return this.O;
   }

   public void A(boolean var1) {
      this.O = var1;
   }

   public String K() {
      return this.C;
   }

   public void B(String var1) {
      String var2 = C(var1);
      if (var2 != null) {
         this.C = var2;
      }
   }

   public String F() {
      return this.N;
   }

   public void A(String var1) {
      String var2 = C(var1);
      if (var2 != null) {
         this.N = var2;
      }
   }

   public String B(boolean var1) {
      String var2;
      if (var1) {
         var2 = this.C;
      } else {
         var2 = this.N;
      }

      return var2;
   }

   public ItemStack M() {
      PaperGameClient.WinnerSide var1 = this.E();
      if (var1 != PaperGameClient.WinnerSide.TIE && var1 != PaperGameClient.WinnerSide.NONE) {
         Item var2;
         if (var1 == PaperGameClient.WinnerSide.HOST) {
            var2 = this.K;
         } else {
            var2 = this.I;
         }

         return new ItemStack(var2);
      } else {
         return ItemStack.EMPTY;
      }
   }

   public String B() {
      PaperGameClient.WinnerSide var1 = this.E();
      int var2 = PaperGameClient.H();
      int var3 = PaperGameClient.N();
      String var4;
      if (var2 > 0 && var3 > 0) {
         var4 = " • H " + var2 + " / V " + var3;
      } else {
         var4 = "";
      }

      if (var1 == PaperGameClient.WinnerSide.HOST) {
         return this.C + var4;
      } else if (var1 == PaperGameClient.WinnerSide.VIEWER) {
         return this.N + var4;
      } else {
         return var1 == PaperGameClient.WinnerSide.TIE ? "Tie" : "Auto";
      }
   }

   public void A(MinecraftClient var1) {
      if (this.J) {
         PaperGameClient.WinnerSide var2;
         if (this.D) {
            var2 = PaperGameClient.WinnerSide.HOST;
         } else {
            var2 = PaperGameClient.WinnerSide.VIEWER;
         }

         if (PaperGameClient.B() != var2) {
            PaperGameClient.A(var2);
         }

         PaperGameClient.P();
         int var3;
         if (this.D) {
            var3 = PaperGameClient.H();
         } else {
            var3 = PaperGameClient.N();
         }

         if (var3 < 1 || var3 > 9) {
            var3 = -1;
         }

         this.B = var3;
      } else if (this.L) {
         PaperGameClient.A(PaperGameClient.WinnerSide.NONE);
         PaperGameClient.J();
         this.B = -1;
      }

      this.L = this.J;
      this.A = this.D;
   }

   public String J() {
      String var1;
      if (PaperGameClient.M()) {
         var1 = "Dispensers detected";
      } else {
         var1 = "Scanning for dispensers";
      }

      return var1;
   }

   public String D() {
      int var1 = PaperGameClient.H();
      int var2 = PaperGameClient.N();
      String var3;
      if (var1 > 0 && var2 > 0) {
         var3 = "Host " + var1 + "  •  Viewer " + var2;
      } else {
         var3 = "Waiting for round";
      }

      return var3;
   }

   public void C() {
      PaperGameClient.WinnerSide var1;
      if (this.D) {
         var1 = PaperGameClient.WinnerSide.HOST;
      } else {
         var1 = PaperGameClient.WinnerSide.VIEWER;
      }

      PaperGameClient.F();
      if (this.J) {
         PaperGameClient.A(var1);
      }
   }

   public void L() {
      if (this.J) {
         PaperGameClient.WinnerSide var1;
         if (this.D) {
            var1 = PaperGameClient.WinnerSide.HOST;
         } else {
            var1 = PaperGameClient.WinnerSide.VIEWER;
         }

         PaperGameClient.A(var1);
         int var2;
         if (this.D) {
            var2 = PaperGameClient.H();
         } else {
            var2 = PaperGameClient.N();
         }

         this.B = var2;
      }
   }

   public ItemStack A(ItemStack var1, String var2) {
      return var1;
   }

   public ItemStack B(ItemStack var1, boolean var2) {
      return var1;
   }

   public void H() {
      this.J = false;
      this.B = -1;
      this.E.clear();
      PaperGameClient.A(PaperGameClient.WinnerSide.NONE);
      PaperGameClient.J();
      this.L = false;
   }

   public Item A(boolean var1, int var2) {
      if (var2 < 0 || var2 >= 9) {
         return Items.PAPER;
      }

      if (this.F) {
         return this.G[var2];
      }

      Item var3;
      if (var1) {
         var3 = this.G[var2];
      } else {
         var3 = this.M[var2];
      }

      return var3;
   }

   public void A(boolean var1, int var2, Item var3) {
      if (var2 >= 0 && var2 < 9 && var3 != null && var3 != Items.AIR) {
         if (this.F) {
            this.G[var2] = var3;
            this.M[var2] = var3;
         } else if (var1) {
            this.G[var2] = var3;
         } else {
            this.M[var2] = var3;
         }
      }
   }

   public boolean B(ItemStack var1, String var2) {
      boolean var3;
      if (var1 != null && !var1.isEmpty()) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public boolean A(ItemStack var1, boolean var2) {
      boolean var3;
      if (var1 != null && !var1.isEmpty()) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private PaperGameClient.WinnerSide E() {
      PaperGameClient.WinnerSide var1 = PaperGameClient.B();
      PaperGameClient.WinnerSide var2;
      if (var1 != PaperGameClient.WinnerSide.NONE) {
         var2 = var1;
      } else {
         var2 = PaperGameClient.K();
      }

      return var2;
   }

   private static String C(String var0) {
      if (var0 == null) {
         return null;
      }

      String var1 = var0.trim();
      String var2;
      if (var1.length() > 24) {
         var2 = var1.substring(0, 24);
      } else {
         var2 = var1;
      }

      return var2;
   }

   static {
      Item[] var0 = new Item[]{
         Items.DIRT,
         Items.COPPER_INGOT,
         Items.IRON_INGOT,
         Items.DIAMOND,
         Items.GILDED_BLACKSTONE,
         Items.ANCIENT_DEBRIS,
         Items.NETHERITE_INGOT,
         Items.MACE,
         Items.TRIDENT
      };
      H = var0;
      PaperWinnerTracker var1 = new PaperWinnerTracker();
      P = var1;
   }
}
