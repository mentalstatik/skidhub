package dev.nova.client.module.rigging;

import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.Generic3x3ContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public class BlackjackRig {
   private static final BlackjackRig e;
   private static final int f = 10;
   private static final int W = 20;
   private static final int q = 1200;
   private static final Text K = Text.literal("\u200b");
   private static final Logger Ï = LoggerFactory.getLogger("CasinoRigger BlackjackMapRig");
   private final Deque<Integer> F;
   private Integer ¤;
   private Integer l;
   private final Set<MapIdComponent> µ;
   private final Map<Integer, Integer> º;
   private final Set<ItemStack> k;
   private final Set<MapIdComponent> M;
   private final Set<Integer> ª;
   private final Map<MapIdComponent, Integer> r;
   private final Map<String, BlackjackRig.State> Ê;
   private final Map<ItemStack, Integer> C;
   private final Map<ItemStack, Integer> Ó;
   private final Map<ItemStack, Integer> U;
   private final Set<ItemStack> recoveredState;
   private final Map<ItemStack, BlackjackRig.State4> A;
   private int x;
   private final Map<Integer, BlackjackRig.State3> Î;
   private final Map<Integer, Integer> J;
   private final Map<Integer, BlackjackRig.State3> X;
   private final Map<Integer, Integer> I;
   private final Map<Integer, Deque<Integer>> H;
   private final Map<Integer, Deque<Integer>> É;
   private final Map<Integer, Integer> O;
   private BlackjackRig.State3 n;
   private final Map<String, Integer> c;
   private final Map<String, Integer> p;
   private int E;
   private BlackjackRig.State Ä;
   private String Ð;
   private int G;
   private final Map<Integer, Integer> dropperVisualDeltas;
   private final Map<Integer, Integer> dropperSlotValueHints;
   private final Deque<BlackjackRig.State2> y;
   private final Map<Integer, Integer> Ã;
   private final Map<Integer, Integer> m;
   private final MapIdComponent[] ¥;
   private final MapIdComponent[] P;
   private Set<MapIdComponent> Ë;
   private Map<String, String> Í;
   private Map<Integer, Integer> Ô;
   private Map<Integer, Integer> £;
   private Map<String, Integer> À;
   private Map<String, Integer> Ì;
   private int ¢;
   private String V;
   private int Y;
   private String L;
   private int Â;
   private int b;
   private String R;
   private int w;
   private int Ç;
   private int d;
   private boolean v;
   private String D;
   private ItemStack Z;
   private Integer Å;
   private int renderingDropperSlot;
   private int È;
   private boolean h;
   private int t;
   private boolean blackjackEnabled;
   private boolean o;
   private boolean u;
   private boolean Ò;
   private String S;
   private ItemStack N;
   private ItemFrameEntity g;
   private boolean Q;
   private boolean Ñ;
   private int i;
   private int s;
   private int j;
   private long T;
   private int a;
   private int Á;
   private int Æ;
   private String B;
   private int z;

   private BlackjackRig() {
      ArrayDeque var1 = new ArrayDeque();
      this.F = var1;
      HashSet var2 = new HashSet();
      this.µ = var2;
      HashMap var3 = new HashMap();
      this.º = var3;
      IdentityHashMap var4 = new IdentityHashMap();
      this.k = Collections.newSetFromMap(var4);
      HashSet var5 = new HashSet();
      this.M = var5;
      HashSet var6 = new HashSet();
      this.ª = var6;
      HashMap var7 = new HashMap();
      this.r = var7;
      HashMap var8 = new HashMap();
      this.Ê = var8;
      IdentityHashMap var9 = new IdentityHashMap();
      this.C = var9;
      IdentityHashMap var10 = new IdentityHashMap();
      this.Ó = var10;
      IdentityHashMap var11 = new IdentityHashMap();
      this.U = var11;
      IdentityHashMap var12 = new IdentityHashMap();
      this.recoveredState = Collections.newSetFromMap(var12);
      IdentityHashMap var13 = new IdentityHashMap();
      this.A = var13;
      HashMap var14 = new HashMap();
      this.Î = var14;
      HashMap var15 = new HashMap();
      this.J = var15;
      HashMap var16 = new HashMap();
      this.X = var16;
      HashMap var17 = new HashMap();
      this.I = var17;
      HashMap var18 = new HashMap();
      this.H = var18;
      HashMap var19 = new HashMap();
      this.É = var19;
      HashMap var20 = new HashMap();
      this.O = var20;
      HashMap var21 = new HashMap();
      this.c = var21;
      HashMap var22 = new HashMap();
      this.p = var22;
      HashMap var23 = new HashMap();
      this.dropperVisualDeltas = var23;
      HashMap var24 = new HashMap();
      this.dropperSlotValueHints = var24;
      ArrayDeque var25 = new ArrayDeque();
      this.y = var25;
      HashMap var26 = new HashMap();
      this.Ã = var26;
      HashMap var27 = new HashMap();
      this.m = var27;
      this.¥ = new MapIdComponent[10];
      this.P = new MapIdComponent[10];
      this.¢ = -1;
      this.Â = -1;
      this.w = -1;
      this.Ç = -1;
      this.renderingDropperSlot = -1;
      this.s = -1;
      this.j = -1;
      this.a = -1;
      this.Á = -1;
      this.Æ = -1;
      this.B = "";
   }

   public static BlackjackRig R() {
      return e;
   }

   public void A(boolean var1) {
      if (this.blackjackEnabled != var1) {
         this.blackjackEnabled = var1;
         if (!var1) {
            this.l = null;
            this.Y();
         }
      }
   }

   public void C(boolean var1) {
      if (this.o != var1) {
         this.Y();
         this.o = var1;
      }
   }

   public boolean A() {
      return this.o;
   }

   private MapIdComponent[] e() {
      MapIdComponent[] var1;
      if (this.o) {
         var1 = this.P;
      } else {
         var1 = this.¥;
      }

      return var1;
   }

   public void A(int var1) {
      if (!this.blackjackEnabled) {
         this.N();
      } else if (var1 >= 1 && var1 <= 10) {
         Integer var12 = this.¤;
         this.b();
         this.¤ = var1;
         this.l = var1;
         this.u = true;
         RigItemSwap.A(var1);
         this.B = "";
         this.F.clear();
         this.j();
         Object[] var4 = new Object[]{this.B(var1)};
         this.A("Blackjack force key pressed value={}", var4);
         Object[] var5 = new Object[5];
         var5[0] = this.B(var1);
         String var11;
         if (var12 == null) {
            var11 = "none";
         } else {
            var11 = this.B(var12.intValue());
         }

         var5[1] = var11;
         var5[2] = this.C(this.C(var1));
         int var9;
         if (this.Í == null) {
            var9 = 0;
         } else {
            var9 = this.Í.size();
         }

         var5[3] = var9;
         int var10;
         if (this.Ë == null) {
            var10 = 0;
         } else {
            var10 = this.Ë.size();
         }

         var5[4] = var10;
         this.A("Blackjack keybind queued value={} replaced={} template={} armedSources={} armedMaps={}", var5);
         Object[] var3 = new Object[7];
         var3[0] = this.B(var1);
         String var6;
         if (var12 == null) {
            var6 = "none";
         } else {
            var6 = this.B(var12.intValue());
         }

         var3[1] = var6;
         var3[2] = this.C(this.C(var1));
         var3[3] = this.µ.size();
         var3[4] = this.r.size();
         int var7;
         if (this.Ë == null) {
            var7 = 0;
         } else {
            var7 = this.Ë.size();
         }

         var3[5] = var7;
         int var8;
         if (this.Í == null) {
            var8 = 0;
         } else {
            var8 = this.Í.size();
         }

         var3[6] = var8;
         this.È = 0;
         this.h = false;
      } else {
         Object[] var2 = new Object[]{this.B(var1), this.C(this.C(var1)), this.V()};
      }
   }

   public void N() {
      RigItemSwap.B();
      if (this.¤ != null || !this.F.isEmpty()) {
         String var1 = this.m();
         Integer var2 = this.F.size();
         Object[] var3 = new Object[1];
         String var4;
         if (this.¤ == null) {
            var4 = "none";
         } else {
            var4 = this.B(this.¤.intValue());
         }

         var3[0] = var4;
         this.A("Blackjack queued value cleared value={} reason=clearQueue", var3);
      }

      this.¤ = null;
      this.u = false;
      this.F.clear();
      this.g();
      this.W();
   }

   public void n() {
      this.l = null;
      this.Z = null;
      this.Å = null;
      this.N();
   }

   public void f() {
      RigItemSwap.A();
      if (!this.r.isEmpty()) {
         Integer var1 = this.r.size();
      }

      this.r.clear();
      this.Ê.clear();
      this.C.clear();
      this.Ó.clear();
      this.U.clear();
      this.recoveredState.clear();
      this.A.clear();
      this.x = 0;
      this.Î.clear();
      this.J.clear();
      this.X.clear();
      this.I.clear();
      this.c();
      this.H.clear();
      this.É.clear();
      this.O.clear();
      PaperRigValues.A();
      this.M.clear();
      this.ª.clear();
      this.Æ = -1;
      this.d();
   }

   private void b() {
      this.d();
   }

   private void d() {
      this.Ò = false;
      this.S = null;
      this.N = null;
      this.g = null;
      this.Q = false;
      this.Ñ = false;
      this.i = 0;
      this.s = -1;
      this.j = -1;
   }

   public void G() {
      this.N();
      this.F("dispenser-state-cleared");
      this.F();
      this.È = 0;
      this.h = false;
      this.q();
   }

   public void Y() {
      this.N();
      this.f();
      this.F("reset-all");
      this.F();
      this.È = 0;
      this.h = false;
      this.q();
   }

   public int E() {
      Integer var1;
      if (this.¤ != null) {
         var1 = this.¤;
      } else {
         var1 = this.l;
      }

      int var2;
      if (var1 == null) {
         var2 = -1;
      } else {
         var2 = var1;
      }

      return var2;
   }

   public int i() {
      return this.Á;
   }

   public int o() {
      return this.Æ;
   }

   public String Q() {
      String var1;
      if (this.B == null) {
         var1 = "";
      } else {
         var1 = this.B;
      }

      return var1;
   }

   public void q() {
      this.Á = -1;
      this.Æ = -1;
      this.B = "";
   }

   public void O() {
      this.z = 20;
   }

   public String m() {
      int var1 = this.E();
      String var2;
      if (var1 == -1) {
         var2 = "none";
      } else {
         var2 = this.B(var1);
      }

      return var2;
   }

   public void A(int var1, MapIdComponent var2) {
      this.A(var1, var2, this.o);
   }

   public void A(int var1, MapIdComponent var2, boolean var3) {
      if (var1 >= 1 && var1 <= 10) {
         MapIdComponent[] var4;
         if (var3) {
            var4 = this.P;
         } else {
            var4 = this.¥;
         }

         MapIdComponent var5;
         if (var2 == null) {
            var5 = null;
         } else {
            var5 = new MapIdComponent(var2.id());
         }

         var4[var1 - 1] = var5;
      }
   }

   public MapIdComponent C(int var1) {
      return this.B(var1, this.o);
   }

   public MapIdComponent B(int var1, boolean var2) {
      if (var1 >= 1 && var1 <= 10) {
         MapIdComponent[] var3;
         if (var2) {
            var3 = this.P;
         } else {
            var3 = this.¥;
         }

         return var3[var1 - 1];
      } else {
         return null;
      }
   }

   public int D(int var1) {
      MapIdComponent var2 = this.C(var1);
      int var3;
      if (var2 == null) {
         var3 = -1;
      } else {
         var3 = var2.id();
      }

      return var3;
   }

   public int A(int var1, boolean var2) {
      MapIdComponent var3 = this.B(var1, var2);
      int var4;
      if (var3 == null) {
         var4 = -1;
      } else {
         var4 = var3.id();
      }

      return var4;
   }

   public void D(int var1, int var2) {
      MapIdComponent var3;
      if (var2 < 0) {
         var3 = null;
      } else {
         var3 = new MapIdComponent(var2);
      }

      this.A(var1, var3);
   }

   public void A(int var1, int var2, boolean var3) {
      MapIdComponent var4;
      if (var2 < 0) {
         var4 = null;
      } else {
         var4 = new MapIdComponent(var2);
      }

      this.A(var1, var4, var3);
   }

   public int X() {
      return this.B(this.o);
   }

   public int B(boolean var1) {
      int var2 = 0;
      MapIdComponent[] var7;
      if (var1) {
         var7 = this.P;
      } else {
         var7 = this.¥;
      }

      for (int var3 = 0; var3 < var7.length; var3++) {
         MapIdComponent var5 = var7[var3];
         MapIdComponent var4 = var5;
         MapIdComponent var6 = var4;
         if (var6 != null) {
            var2++;
         }
      }

      return var2;
   }

   public Integer F(MapIdComponent var1) {
      return null;
   }

   public void A(String var1, String var2, ItemStack var3) {
   }

   public MapIdComponent A(MapIdComponent var1) {
      Integer var2 = this.F(var1);
      MapIdComponent var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = this.C(var2);
      }

      return var3;
   }

   public MapIdComponent M(ItemStack var1) {
      if (!this.blackjackEnabled || var1 == null || var1.isEmpty() || !var1.isOf(Items.FILLED_MAP)) {
         return null;
      }

      if (this.L(var1) == null) {
         return null;
      }

      if (this.v) {
         Integer var2 = this.H(this.D, var1);
         MapIdComponent var3;
         if (var2 == null) {
            var3 = null;
         } else {
            var3 = this.C(var2);
         }

         return var3;
      } else {
         if (this.D == null) {
            return null;
         }

         Integer var5 = this.B(this.D, var1);
         MapIdComponent var4;
         if (var5 == null) {
            var4 = null;
         } else {
            var4 = this.C(var5);
         }

         return var4;
      }
   }

   public void B(int var1, ItemStack var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (this.blackjackEnabled && var3 != null && var3.player != null) {
         RigItemSwap.B(var3);
         String var4 = this.B(var3, var1);
         if (var4 != null) {
            this.A(var4, this.B(var4), true);
            this.G(var3);
         }
      }
   }

   public void C(int var1, ItemStack var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      this.W();
      if (this.blackjackEnabled && this.¤ != null && this.u && var3 != null && var3.player != null && var2 != null && !var2.isEmpty()) {
         String var4 = this.B(var3, var1);
         MapIdComponent var5 = this.L(var2);
         if (var4 != null && var5 != null && this.A(var3, var4, var2, var5)) {
            this.R = var4;
            this.w = var5.id();
            this.Ç = this.¤;
            this.d = 4;
         }
      }
   }

   public void captureCurrentInventoryNow() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (this.blackjackEnabled && var1.player != null) {
         RigItemSwap.B(var1);
         boolean var2;
         if (this.¤ != null && this.u) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.A(var1, var2);
      }
   }

   public void S() {
      if (this.blackjackEnabled) {
         RigItemSwap.C();
         this.A.clear();
         this.x = 0;
      }
   }

   public void h() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (this.blackjackEnabled
         && this.¤ != null
         && var1 != null
         && var1.player != null
         && var1.player.currentScreenHandler instanceof Generic3x3ContainerScreenHandler) {
         int var2 = var1.player.getInventory().size();

         for (int var3 = 0; var3 < var2; var3++) {
            String var4 = "inventory[" + var3 + "]";
            ClientPlayerEntity var7 = var1.player;
            PlayerInventory var8 = var7.getInventory();
            ItemStack var5 = var8.getStack(var3);
            MapIdComponent var6 = this.L(var5);
            if (var6 != null) {
               boolean var9 = this.C(var4, var5);
               if (var9) {
                  boolean var10 = this.A(var1, var6);
                  if (var10) {
                     boolean var11 = this.D(var1, var6);
                     if (var11) {
                        boolean var12 = this.B(var1, var6);
                        if (!var12) {
                           this.A(var4, var5, true);
                           this.G(var1);
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public ItemStack E(ItemStack var1) {
      ItemStack var4 = RigItemSwap.A(var1);
      if (var4 != var1) {
         return var4;
      }

      if (this.blackjackEnabled && var1 != null && !var1.isEmpty()) {
         Integer var3 = this.O(var1);
         if (var3 != null) {
            MapIdComponent var2 = this.C(var3);
            if (var2 != null) {
               ItemStack var5 = var1.copy();
               Object var6 = var5.set(DataComponentTypes.MAP_ID, var2);
               return var5;
            }
         }
      }

      return var1;
   }

   public ItemStack I(ItemStack var1) {
      if (this.blackjackEnabled && var1 != null && !var1.isEmpty() && this.L != null && this.Â >= 0) {
         String var2 = this.D(var1);
         MapIdComponent var3 = this.L(var1);
         if (this.L.equals(var2) && var3 != null && var3.id() == this.Â && var1.getCount() > this.b) {
            ItemStack var4 = var1.copy();
            var4.setCount(Math.max(1, this.b));
            Integer var5 = this.E(var2, var1);
            MapIdComponent var7;
            if (var5 == null) {
               var7 = null;
            } else {
               var7 = this.C(var5);
            }

            if (var7 != null) {
               ComponentType var8 = DataComponentTypes.MAP_ID;
               MapIdComponent var9 = new MapIdComponent(var7.id());
               Object var6 = var4.set(var8, var9);
            }

            return var4;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public Text F(ItemStack var1) {
      Integer var2 = this.O(var1);
      MutableText var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = Text.literal(this.B(var2.intValue()));
      }

      return var3;
   }

   private Integer O(ItemStack var1) {
      Integer var2 = RigItemSwap.A((String)null, var1);
      return var2 != null ? var2 : null;
   }

   public MapIdComponent A(ItemFrameEntity var1, ItemStack var2, MapIdComponent var3) {
      if (this.blackjackEnabled && var1 != null && var2 != null && !var2.isEmpty() && var2.isOf(Items.FILLED_MAP) && var3 != null) {
         Integer var4 = this.C(var1, var2, var3);
         MapIdComponent var6;
         if (var4 == null) {
            var6 = null;
         } else {
            var6 = this.C(var4);
         }

         if (var6 == null) {
            return var3;
         }

         int var5 = this.A(var1);
         if (this.ª.add(var5)) {
            Object[] var7 = new Object[]{var5, this.C(var1), this.C(var3), this.B(var4.intValue())};
            this.A("Blackjack frame render accepted frame={} uuid={} map={} forced={}", var7);
            Object[] var8 = new Object[]{var5, var1.getUuid(), this.C(var3), this.B(var4.intValue()), this.C(var6)};
            this.A("Blackjack item frame render uses forced visual frame={} uuid={} realMap={} forced={} visualMap={}", var8);
         }

         this.A(var3, var4);
         return var6;
      } else {
         this.E(var1);
         return var3;
      }
   }

   public void A(ItemFrameEntity var1, ItemStack var2) {
      if (this.blackjackEnabled && var1 != null && var2 != null && !var2.isEmpty() && var2.isOf(Items.FILLED_MAP)) {
         MapIdComponent var3 = this.L(var2);
         if (var3 != null) {
            String var4 = this.D(var2);
            Integer var5 = this.B(var4, var2);
            if (var5 != null) {
               int var6 = this.A(var1);
               Object var8 = this.X.get(var6);
               if ((BlackjackRig.State3)var8 == null
                  || !((BlackjackRig.State3)var8).A(var1)
                  || !((BlackjackRig.State3)var8).A(var3)
                  || ((BlackjackRig.State3)var8).A.isEmpty()
                  || !var5.equals(((BlackjackRig.State3)var8).A.peekFirst())
                  || (var4 == null ? ((BlackjackRig.State3)var8).F != null : !var4.equals(((BlackjackRig.State3)var8).F))) {
                  BlackjackRig.State3 var7 = new BlackjackRig.State3(var1, var3, var2, var4);
                  var7.A.addLast(var5);
                  Object var9 = this.X.put(var6, var7);
                  Object var10 = this.I.put(var6, 40);
                  Object[] var11 = new Object[]{var6, this.C(var1), var4, this.C(var3), this.B(var5.intValue())};
                  this.A("Blackjack forced held stack detected before item-frame placement frame={} uuid={} source={} map={} forced={}", var11);
                  Object[] var12 = new Object[]{var6, this.C(var1), this.C(var3), this.B(var5.intValue())};
                  this.A("Blackjack item frame registered frame={} uuid={} map={} forced={} state=pending", var12);
               }
            }
         }
      }
   }

   public void F(ItemFrameEntity var1) {
      if (this.blackjackEnabled && var1 != null) {
         Object var4 = this.Î.get(this.A(var1));
         ItemStack var2 = var1.getHeldItemStack();
         MapIdComponent var3 = this.L(var2);
         if ((BlackjackRig.State3)var4 != null
            && ((BlackjackRig.State3)var4).A(var1)
            && ((BlackjackRig.State3)var4).A(var3)
            && !((BlackjackRig.State3)var4).A.isEmpty()) {
            Object var5 = ((BlackjackRig.State3)var4).A.peekFirst();
            if ((Integer)var5 != null) {
               RigItemSwap.A(var1, var2, var3, (Integer)var5);
            }
         }
      }
   }

   public void B(ItemFrameEntity var1) {
      if (var1 != null) {
         boolean var2 = this.B(var1, "placement-return");
      }
   }

   private boolean B(ItemFrameEntity var1, String var2) {
      int var3 = this.A(var1);
      Object var6 = this.X.get(var3);
      if ((BlackjackRig.State3)var6 == null) {
         return false;
      }

      if (!((BlackjackRig.State3)var6).A(var1)) {
         Object var7 = this.X.remove(var3);
         Object var8 = this.I.remove(var3);
         Object[] var15 = new Object[]{var3, this.C(var1), ((BlackjackRig.State3)var6).B, ((BlackjackRig.State3)var6).E};
         this.A("Blackjack frame render rejected frame={} uuid={} reason=frame-identity-mismatch expectedEntity={} expectedUuid={}", var15);
         Object[] var16 = new Object[]{var3, this.C(var1)};
         this.A("Blackjack stale frame mapping removed frame={} uuid={} reason=frame-identity-mismatch", var16);
         return false;
      }

      ItemStack var4 = var1.getHeldItemStack();
      if (var4 != null && !var4.isEmpty() && var4.isOf(Items.FILLED_MAP)) {
         MapIdComponent var5 = this.L(var4);
         if (((BlackjackRig.State3)var6).A(var5) && !((BlackjackRig.State3)var6).A.isEmpty()) {
            Object var11 = this.X.remove(var3);
            Object var12 = this.I.remove(var3);
            Object var13 = ((BlackjackRig.State3)var6).A.peekFirst();
            Object var14 = this.Î.get(var3);
            if ((BlackjackRig.State3)var14 != null
               && ((BlackjackRig.State3)var14).A(var1)
               && ((BlackjackRig.State3)var14).A(var5)
               && !((BlackjackRig.State3)var14).A.isEmpty()
               && (Integer)var13 != null
               && ((Integer)var13).equals(((BlackjackRig.State3)var14).A.peekFirst())) {
               return true;
            }

            this.A(var1, var4, var5, (Integer)var13, ((BlackjackRig.State3)var6).F);
            Object[] var19 = new Object[]{var3, this.C(var1), this.C(var5), this.B(((Integer)var13).intValue()), var2};
            this.A("Blackjack forced visual assigned to item frame frame={} uuid={} map={} forced={} source={}", var19);
            return true;
         } else {
            Object var9 = this.X.remove(var3);
            Object var10 = this.I.remove(var3);
            Object[] var17 = new Object[]{var3, this.C(var1), this.C(((BlackjackRig.State3)var6).C), this.C(var5)};
            this.A("Blackjack map ID mismatch detected frame={} uuid={} expected={} actual={}", var17);
            Object[] var18 = new Object[]{var3, this.C(var1)};
            this.A("Blackjack stale frame mapping removed frame={} uuid={} reason=pending-map-mismatch", var18);
            return false;
         }
      } else {
         return false;
      }
   }

   public void D(ItemFrameEntity var1) {
      if (var1 != null) {
         ItemStack var2 = var1.getHeldItemStack();
         if (var2 != null && !var2.isEmpty() && var2.isOf(Items.FILLED_MAP)) {
            MapIdComponent var3 = this.L(var2);
            boolean var5 = this.B(var1, "frame-render");
            int var4 = this.A(var1);
            Object var6 = this.Î.get(var4);
            if ((BlackjackRig.State3)var6 == null || ((BlackjackRig.State3)var6).A(var1) && ((BlackjackRig.State3)var6).A(var3)) {
               if ((BlackjackRig.State3)var6 != null) {
                  ((BlackjackRig.State3)var6).D = var2;
               }
            } else {
               Object var7 = this.Î.remove(var4);
               boolean var8 = this.ª.remove(var4);
            }
         } else {
            BlackjackRig.State3 var9 = this.A(var1, "no-map-in-frame");
         }
      }
   }

   public void recoveredHelper() {
      this.E((String)null);
   }

   public void E(String var1) {
      this.v = true;
      this.D = var1;
   }

   public void P(ItemStack var1) {
      String var2 = this.D(var1);
      if (var2 == null && this.H(null, var1) == null && !this.J(var1)) {
         this.v = false;
         this.D = null;
      } else {
         this.v = true;
         this.D = var2;
      }
   }

   public void D(String var1, ItemStack var2) {
      if (var2 != null && !var2.isEmpty()) {
         this.v = true;
         this.D = var1;
      } else {
         this.v = false;
         this.D = null;
      }
   }

   public void I() {
      this.v = false;
      this.D = null;
   }

   public void A(int var1, ItemStack var2) {
      this.Z = null;
      this.Å = null;
      if (this.blackjackEnabled && var2 != null && !var2.isEmpty() && var2.isOf(Items.FILLED_MAP)) {
         MapIdComponent var3 = this.L(var2);
         if (this.D(var3) != -1) {
            Object var4 = this.J.get(var1);
            if ((Integer)var4 != null && this.C((Integer)var4) != null) {
               this.Z = var2;
               this.Å = (Integer)var4;
               this.A(var3, (Integer)var4);
            }
         }
      }
   }

   public void D() {
      this.Z = null;
      this.Å = null;
   }

   public void A(ScreenHandler var1, Slot var2) {
      this.renderingDropperSlot = -1;
      if (this.blackjackEnabled && var1 instanceof Generic3x3ContainerScreenHandler && var2 != null) {
         for (int var3 = 0; var3 < 9; var3++) {
            Slot var4 = ((Generic3x3ContainerScreenHandler)var1).getSlot(var3);
            if (var4 == var2) {
               this.renderingDropperSlot = var3;
               this.D(var3, var2.getStack());
               return;
            }
         }
      }
   }

   public void setRenderingDropperSlot() {
      this.renderingDropperSlot = -1;
   }

   public void A(ScreenHandler var1, Slot var2, SlotActionType var3) {
   }

   public ItemStack getDropperSlotVisualStack(ItemStack var1) {
      if (this.blackjackEnabled && this.renderingDropperSlot >= 0 && !this.dropperVisualDeltas.isEmpty()) {
         int var2 = this.dropperValueForRenderedStack(var1);
         if (var2 == -1) {
            Object var3 = this.dropperSlotValueHints.get(this.renderingDropperSlot);
            int var5;
            if ((Integer)var3 == null) {
               var5 = -1;
            } else {
               var5 = (Integer)var3;
            }

            var2 = var5;
         }

         if (var2 == -1) {
            return var1;
         }

         Object var4 = this.dropperVisualDeltas.get(var2);
         if ((Integer)var4 != null && (Integer)var4 != 0) {
            Integer var6 = this.B(var2, var1, (Integer)var4);
            if (var6 != null && var6 != 0) {
               ItemStack var7 = this.A(var2, var1, var6);
               if (var7 != null) {
                  var1 = var7;
               }

               return var1;
            } else {
               return var1;
            }
         } else {
            return var1;
         }
      } else {
         return var1;
      }
   }

   private boolean J(ItemStack var1) {
      return false;
   }

   public void H(MinecraftClient var1) {
      if (!this.blackjackEnabled) {
         this.Y();
      } else if (var1 != null && var1.player != null) {
         RigItemSwap.B(var1);
         if (this.t > 0) {
            this.t--;
         }

         if (this.z > 0) {
            this.z--;
         }

         if (this.d > 0) {
            int var3 = this.d - 1;
            this.d = var3;
            if (var3 <= 0) {
               this.W();
            }
         }

         if (this.x > 0) {
            int var4 = this.x - 1;
            this.x = var4;
            if (var4 <= 0) {
               this.A.clear();
            }
         }

         if (var1.world != null && !this.J.isEmpty()) {
            boolean var2 = this.J.entrySet().removeIf(var1x -> {
               boolean var2x;
               if (!(var1.world.getEntityById(var1x.getKey()) instanceof ItemEntity)) {
                  var2x = true;
               } else {
                  var2x = false;
               }

               return var2x;
            });
         }

         this.B(var1);
         this.A(var1, true);
         this.G(var1);
         this.p();
         this.A(var1.player.currentScreenHandler);
         this.observeDropperReturns(var1.player.currentScreenHandler);
         this.K();
         this.B();
         this.c();
      } else {
         this.µ.clear();
         this.J.clear();
         this.F();
         this.N();
         this.q();
      }
   }

   private void B() {
      if (!this.I.isEmpty()) {
         HashSet var1 = new HashSet();
         Iterator var2 = this.I.entrySet().iterator();

         while (true) {
            boolean var4 = var2.hasNext();
            if (!var4) {
               Iterator var21 = var1.iterator();

               while (true) {
                  boolean var5 = var21.hasNext();
                  if (!var5) {
                     return;
                  }

                  Object var6 = var21.next();
                  Map var7 = this.I;
                  Object var8 = var7.remove((Integer)var6);
                  Map var9 = this.X;
                  Object var10 = var9.remove((Integer)var6);
                  if (var10 != null) {
                     Set var11 = this.ª;
                     boolean var12 = var11.remove((Integer)var6);
                     Object[] var20 = new Object[]{(Integer)var6};
                     this.A("Blackjack item frame mapping cleared frame={} reason=pending-placement-expired", var20);
                  }
               }
            }

            Object var13 = var2.next();
            Object var14 = ((Entry)var13).getValue();
            int var15 = (Integer)var14;
            int var3 = var15 - 1;
            if (var3 <= 0) {
               Object var18 = ((Entry)var13).getKey();
               boolean var16 = var1.add((Integer)var18);
            } else {
               Integer var19 = var3;
               Object var17 = ((Entry)var13).setValue(var19);
            }
         }
      }
   }

   private void A(ScreenHandler var1) {
      if (!(var1 instanceof Generic3x3ContainerScreenHandler)) {
         this.È = 0;
      } else {
         boolean var2 = false;
         Iterator var3 = var1.slots.iterator();

         while (true) {
            boolean var5 = var3.hasNext();
            if (!var5) {
               break;
            }

            Object var6 = var3.next();
            if ((Slot)var6 != null) {
               Inventory var7 = ((Slot)var6).inventory;
               if (!(var7 instanceof PlayerInventory)) {
                  ItemStack var4 = ((Slot)var6).getStack();
                  if (var4 != null) {
                     Item var10 = Items.FILLED_MAP;
                     boolean var8 = var4.isOf(var10);
                     if (var8) {
                        var2 = true;
                        break;
                     }
                  }
               }
            }
         }

         if (var2) {
            this.È = 0;
            this.h = false;
         } else if (this.¤ != null || !this.F.isEmpty()) {
            this.È = 0;
         } else if (!this.h) {
            this.È++;
            if (this.È >= 60) {
               Object[] var9 = new Object[]{this.È, this.r.size(), this.µ.size()};
               this.G();
               this.h = true;
            }
         }
      }
   }

   private void C(int var1, int var2) {
      if (this.E(var1) && this.E(var2) && var1 != var2) {
         this.A(var1, 1);
         this.A(var2, -1);
         Deque var3 = this.y;
         BlackjackRig.State2 var6 = new BlackjackRig.State2(var1, var2);
         var3.addLast(var6);
         Object var4 = this.Ã.remove(var1);
         Object var5 = this.m.remove(var1);
         Object[] var7 = new Object[]{this.B(var1), this.B(var2), this.k()};
         this.A("Blackjack dropper count delta recorded real={} forced={} deltas={}", var7);
      }
   }

   private void A(int var1, int var2) {
      if (this.E(var1) && var2 != 0) {
         int var3 = this.dropperVisualDeltas.getOrDefault(var1, 0) + var2;
         if (var3 == 0) {
            Object var4 = this.dropperVisualDeltas.remove(var1);
         } else {
            Object var5 = this.dropperVisualDeltas.put(var1, var3);
         }
      }
   }

   private void F(String var1) {
      if (!this.dropperVisualDeltas.isEmpty()) {
         Object[] var2 = new Object[]{var1, this.k()};
         this.A("Blackjack dropper count deltas cleared reason={} deltas={}", var2);
         this.dropperVisualDeltas.clear();
         this.dropperSlotValueHints.clear();
         this.y.clear();
         this.Ã.clear();
         this.m.clear();
      }
   }

   private boolean A(int var1, int var2, String var3) {
      if (this.E(var1) && this.E(var2)) {
         Iterator var4 = this.y.iterator();

         while (true) {
            boolean var5 = var4.hasNext();
            if (!var5) {
               return false;
            }

            Object var6 = var4.next();
            int var7 = ((BlackjackRig.State2)var6).B;
            if (var7 == var1) {
               int var8 = ((BlackjackRig.State2)var6).A;
               if (var8 == var2) {
                  var4.remove();
                  this.A(var1, -1);
                  this.A(var2, 1);
                  if (!this.F(var1)) {
                     Object var9 = this.Ã.remove(var1);
                     Object var10 = this.m.remove(var1);
                  }

                  Object[] var11 = new Object[]{this.B(var1), this.B(var2), var3, this.k()};
                  this.A("Blackjack dropper return detected real={} forced={} reason={} deltas={}", var11);
                  this.B(var1, var2);
                  return true;
               }
            }
         }
      } else {
         return false;
      }
   }

   private boolean A(ItemStack var1, String var2) {
      int var3 = this.dropperValueForRenderedStack(var1);
      if (!this.E(var3)) {
         return false;
      }

      int var7;
      if (var1 != null && !var1.isEmpty()) {
         var7 = Math.max(1, var1.getCount());
      } else {
         var7 = 1;
      }

      boolean var4 = false;

      for (int var5 = 0; var5 < var7; var5++) {
         boolean var6 = this.A(var3, var2);
         if (!var6) {
            break;
         }

         var4 = true;
      }

      return var4;
   }

   private Integer B(int var1, ItemStack var2, int var3) {
      if (var3 > 0 && var2 != null && !var2.isEmpty() && this.F(var1)) {
         int var4 = Math.max(1, var2.getCount());
         Object var6 = this.m.get(var1);
         Integer var5 = (Integer)var6;
         if ((Integer)var6 == null) {
            Object var7 = this.Ã.get(var1);
            int var15;
            if ((Integer)var7 == null) {
               var15 = var4;
            } else {
               var15 = (Integer)var7;
            }

            var5 = var15 + var3;
            Object var8 = this.m.put(var1, var5);
         }

         while (var3 > 0) {
            int var9 = var4 + var3;
            int var16 = var5;
            if (var9 <= var16) {
               break;
            }

            boolean var10 = this.A(var1, "render-target-exceeded");
            if (!var10) {
               break;
            }

            Map var11 = this.dropperVisualDeltas;
            Integer var17 = var1;
            Object var12 = var11.get(var17);
            int var14;
            if ((Integer)var12 == null) {
               var14 = 0;
            } else {
               var14 = (Integer)var12;
            }

            var3 = var14;
         }

         if (!this.F(var1)) {
            Object var13 = this.m.remove(var1);
         }

         return this.dropperVisualDeltas.get(var1);
      } else {
         return var3;
      }
   }

   private void E(int var1, ItemStack var2) {
      if (this.F(var1) && var2 != null && !var2.isEmpty()) {
         Object var5 = this.Ã.get(var1);
         if ((Integer)var5 != null) {
            int var3 = Math.max(1, var2.getCount());

            for (int var4 = var3 - (Integer)var5; var4 > 0; var4 += -1) {
               boolean var6 = this.A(var1, "render-count-increased");
               if (!var6) {
                  break;
               }
            }

            if (this.F(var1)) {
               Object var7 = this.Ã.put(var1, var3);
            } else {
               Object var8 = this.Ã.remove(var1);
            }
         }
      }
   }

   private void observeDropperReturns(ScreenHandler var1) {
      if (var1 instanceof Generic3x3ContainerScreenHandler && !this.y.isEmpty()) {
         Map var2 = this.B((Generic3x3ContainerScreenHandler)var1);
         HashSet var3 = new HashSet();
         Iterator var4 = this.y.iterator();

         while (true) {
            boolean var7 = var4.hasNext();
            if (!var7) {
               Iterator var32 = var3.iterator();

               while (true) {
                  boolean var8 = var32.hasNext();
                  if (!var8) {
                     return;
                  }

                  Object var9 = var32.next();
                  Integer var29 = 0;
                  Object var10 = var2.getOrDefault((Integer)var9, var29);
                  int var5 = (Integer)var10;
                  Map var11 = this.Ã;
                  Object var12 = var11.get((Integer)var9);
                  if ((Integer)var12 == null) {
                     Map var13 = this.Ã;
                     Integer var30 = var5;
                     Object var14 = var13.put((Integer)var9, var30);
                  } else {
                     int var24 = (Integer)var12;
                     int var15 = var5 - var24;
                     int var6 = var15;

                     while (true) {
                        if (var6 > 0) {
                           int var25 = (Integer)var9;
                           boolean var16 = this.A(var25, "dropper-count-increased");
                           if (var16) {
                              var6 += -1;
                              continue;
                           }
                        }

                        int var26 = (Integer)var9;
                        boolean var17 = this.F(var26);
                        if (var17) {
                           Map var20 = this.Ã;
                           Integer var31 = var5;
                           Object var21 = var20.put((Integer)var9, var31);
                        } else {
                           Map var18 = this.Ã;
                           Object var19 = var18.remove((Integer)var9);
                        }
                        break;
                     }
                  }
               }
            }

            Object var22 = var4.next();
            int var27 = ((BlackjackRig.State2)var22).B;
            Integer var28 = var27;
            boolean var23 = var3.add(var28);
         }
      }
   }

   private boolean A(int var1, String var2) {
      Iterator var3 = this.y.iterator();

      Object var7;
      int var8;
      do {
         boolean var6 = var3.hasNext();
         if (!var6) {
            return false;
         }

         var7 = var3.next();
         var8 = ((BlackjackRig.State2)var7).B;
      } while (var8 != var1);

      int var4 = ((BlackjackRig.State2)var7).B;
      int var5 = ((BlackjackRig.State2)var7).A;
      var3.remove();
      this.A(var4, -1);
      this.A(var5, 1);
      if (!this.F(var4)) {
         Object var9 = this.Ã.remove(var4);
         Object var10 = this.m.remove(var4);
      }

      Object[] var11 = new Object[]{this.B(var4), this.B(var5), var2, this.k()};
      this.A("Blackjack dropper return detected real={} forced={} reason={} deltas={}", var11);
      this.B(var4, var5);
      return true;
   }

   private boolean F(int var1) {
      Iterator var2 = this.y.iterator();

      int var5;
      do {
         boolean var3 = var2.hasNext();
         if (!var3) {
            return false;
         }

         Object var4 = var2.next();
         var5 = ((BlackjackRig.State2)var4).B;
      } while (var5 != var1);

      return true;
   }

   private Map<Integer, Integer> B(Generic3x3ContainerScreenHandler var1) {
      HashMap var2 = new HashMap();
      if (var1 == null) {
         return var2;
      }

      for (int var3 = 0; var3 < 9; var3++) {
         Slot var6 = var1.getSlot(var3);
         ItemStack var4 = var6.getStack();
         int var5 = this.dropperValueForRenderedStack(var4);
         if (var5 != -1) {
            Integer var8 = var5;
            Integer var13 = var5;
            Integer var15 = 0;
            Object var9 = var2.getOrDefault(var13, var15);
            int var10 = (Integer)var9;
            int var16 = var4.getCount();
            int var14 = Math.max(1, var16);
            int var11 = var10 + var14;
            Integer var12 = var11;
            Object var7 = var2.put(var8, var12);
         }
      }

      return var2;
   }

   private ItemStack A(int var1, ItemStack var2, int var3) {
      boolean var4 = this.isEmptyOrDropperGhost(var2);
      if (!var4 && !this.isBlackjackTemplateStack(var2)) {
         return null;
      }

      int var6;
      if (var4) {
         var6 = 0;
      } else {
         var6 = var2.getCount();
      }

      int var5 = var6 + var3;
      return var5 > 0 ? this.createBlackjackDropperGhost(var1, var5) : ItemStack.EMPTY;
   }

   private void D(int var1, ItemStack var2) {
      int var3 = this.dropperValueForRenderedStack(var2);
      if (var3 != -1) {
         Object var4 = this.dropperSlotValueHints.put(var1, var3);
      } else if (var2 != null && !var2.isEmpty()) {
         Object var5 = this.dropperSlotValueHints.remove(var1);
      }
   }

   private int dropperValueForRenderedStack(ItemStack var1) {
      return var1 != null && !var1.isEmpty() && var1.isOf(Items.FILLED_MAP) ? this.D(this.L(var1)) : -1;
   }

   private boolean E(int var1) {
      boolean var2;
      if (var1 >= 1 && var1 <= 10) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private boolean A(Generic3x3ContainerScreenHandler var1) {
      if (var1 == null) {
         return false;
      }

      for (int var2 = 0; var2 < 9; var2++) {
         Slot var4 = var1.getSlot(var2);
         ItemStack var3 = var4.getStack();
         boolean var5 = this.isEmptyOrDropperGhost(var3);
         if (!var5) {
            boolean var6 = this.isBlackjackTemplateStack(var3);
            if (!var6) {
               return false;
            }
         }
      }

      return true;
   }

   private boolean isEmptyOrDropperGhost(ItemStack var1) {
      boolean var2;
      if (var1 != null && !var1.isEmpty() && !this.C(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private boolean isBlackjackTemplateStack(ItemStack var1) {
      if (var1 != null && !var1.isEmpty() && var1.isOf(Items.FILLED_MAP)) {
         boolean var2;
         if (this.D(this.L(var1)) != -1) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   private boolean C(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         Object var2 = var1.get(DataComponentTypes.CUSTOM_NAME);
         boolean var3;
         if ((Text)var2 != null && "\u200b".equals(((Text)var2).getString())) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      } else {
         return false;
      }
   }

   private ItemStack createBlackjackDropperGhost(int var1, int var2) {
      MapIdComponent var3 = this.C(var1);
      if (var3 == null) {
         return ItemStack.EMPTY;
      }

      ItemStack var4 = new ItemStack(Items.FILLED_MAP, Math.max(1, var2));
      ComponentType var7 = DataComponentTypes.MAP_ID;
      MapIdComponent var8 = new MapIdComponent(var3.id());
      Object var5 = var4.set(var7, var8);
      Object var6 = var4.set(DataComponentTypes.CUSTOM_NAME, K);
      return var4;
   }

   private boolean E(MinecraftClient var1) {
      return false;
   }

   private int A(ScreenHandler var1, int var2) {
      Iterator var3 = var1.slots.iterator();

      while (true) {
         boolean var5 = var3.hasNext();
         if (!var5) {
            return -1;
         }

         Object var6 = var3.next();
         if ((Slot)var6 != null) {
            Inventory var4 = ((Slot)var6).inventory;
            if (var4 instanceof PlayerInventory) {
               int var7 = ((Slot)var6).getIndex();
               if (var7 == var2) {
                  MinecraftClient var8 = MinecraftClient.getInstance();
                  ClientPlayerEntity var9 = var8.player;
                  PlayerInventory var10 = var9.getInventory();
                  if ((PlayerInventory)var4 == var10) {
                     return ((Slot)var6).id;
                  }
               }
            }
         }
      }
   }

   private void A(MinecraftClient var1, boolean var2) {
      int var3 = var1.player.getInventory().size();

      for (int var4 = 0; var4 < var3; var4++) {
         ClientPlayerEntity var12 = var1.player;
         PlayerInventory var13 = var12.getInventory();
         ItemStack var20 = var13.getStack(var4);
         if (var20 != null) {
            boolean var14 = var20.isEmpty();
            if (!var14) {
               Item var18 = Items.FILLED_MAP;
               boolean var15 = var20.isOf(var18);
               if (var15) {
                  String var19 = "inventory[" + var4 + "]";
                  this.A(var19, var20, var2);
               }
            }
         }
      }

      ItemStack var21 = var1.player.getOffHandStack();
      if (var21 != null && !var21.isEmpty() && var21.isOf(Items.FILLED_MAP)) {
         this.A("offhand", var21, var2);
      }

      ItemStack var7;
      if (var1.player.currentScreenHandler == null) {
         var7 = ItemStack.EMPTY;
      } else {
         var7 = var1.player.currentScreenHandler.getCursorStack();
      }

      if (var7 != null && !var7.isEmpty() && var7.isOf(Items.FILLED_MAP)) {
         this.A("cursor", var7, var2);
      }

      for (int var5 = 0; var5 < var3; var5++) {
         ClientPlayerEntity var8 = var1.player;
         PlayerInventory var9 = var8.getInventory();
         ItemStack var6 = var9.getStack(var5);
         if (var6 != null) {
            boolean var10 = var6.isEmpty();
            if (!var10) {
               Item var16 = Items.FILLED_MAP;
               boolean var11 = var6.isOf(var16);
               if (var11) {
                  continue;
               }
            }
         }

         String var17 = "inventory[" + var5 + "]";
         this.A(var17, var6, var2);
      }

      if (var21 == null || var21.isEmpty() || !var21.isOf(Items.FILLED_MAP)) {
         this.A("offhand", var21, var2);
      }

      if (var1.player.currentScreenHandler != null && (var7 == null || var7.isEmpty() || !var7.isOf(Items.FILLED_MAP))) {
         this.A("cursor", var7, var2);
      }
   }

   private void A(String var1, ItemStack var2, boolean var3) {
      if (!this.blackjackEnabled) {
         this.D(var1);
      } else if (var2 != null && !var2.isEmpty() && var2.isOf(Items.FILLED_MAP)) {
         ComponentType var11 = DataComponentTypes.MAP_ID;
         Object var5 = var2.getComponents().get(var11);
         boolean var10;
         if (var3 && this.¤ != null && this.C(var1, var2)) {
            var10 = true;
         } else {
            var10 = false;
         }

         int var4 = this.D((MapIdComponent)var5);
         this.F(var1, var2, (MapIdComponent)var5);
         this.D(var1, var2, (MapIdComponent)var5);
         this.A((MapIdComponent)var5, this.J(var1, var2, (MapIdComponent)var5));
         if ((MapIdComponent)var5 != null) {
            boolean var9;
            if (var10 && this.A(var1, var2, (MapIdComponent)var5)) {
               var9 = true;
            } else {
               var9 = false;
            }

            if (!var9 || !this.A(var1, var2, (MapIdComponent)var5, var4, var10, true)) {
               if (var10 && !var9) {
                  Object[] var12 = new Object[]{var1, this.C((MapIdComponent)var5), this.B(var4), this.m()};
                  this.A("Blackjack armed arrival pending confirmation source={} map={} real={} queued={}", var12);
               } else if (var10 || !this.A(this.µ, (MapIdComponent)var5)) {
                  if (!var10 && this.Ë != null && this.A(this.Ë, (MapIdComponent)var5)) {
                     boolean var7 = this.µ.add((MapIdComponent)var5);
                     Object[] var8 = new Object[]{var1, this.C((MapIdComponent)var5), this.m(), this.F.size()};
                  } else {
                     Object[] var13 = new Object[]{var1, this.C((MapIdComponent)var5), this.B(var4), this.m()};
                     this.A("Blackjack card appears source={} map={} real={} queued={}", var13);
                     boolean var6 = this.µ.add((MapIdComponent)var5);
                  }
               }
            }
         }
      } else {
         this.D(var1);
      }
   }

   private boolean A(String var1, ItemStack var2, MapIdComponent var3, int var4, boolean var5, boolean var6) {
      if (this.¤ == null || !this.u || var4 == -1) {
         return false;
      }

      if (var6 && var5) {
         int var7 = this.¤;
         Object[] var14 = new Object[]{var1, this.C(var3), this.B(var4), this.B(var7), var5, var6};
         this.A("Blackjack next card detected source={} map={} real={} queued={} changedAfterArm={} confirmedArrival={}", var14);
         MapIdComponent var8 = this.C(var7);
         if (var8 == null) {
            Object[] var15 = new Object[]{var1, this.C(var3), this.B(var4), this.B(var7)};
            this.A("Blackjack safety fallback triggered source={} map={} real={} queued={} reason=missing-template", var15);
            this.b();
            this.A(var3, (Integer)null);
            this.N();
            return true;
         }

         boolean var10 = this.I(var1, var2, var3);
         Object[] var16 = new Object[]{var1, this.C(var3), this.B(var4), this.B(var7), this.H(), false};
         this.A("Blackjack force safety check source={} realMap={} real={} queued={} activeMaps={} conflict={}", var16);
         Object[] var17 = new Object[]{var1, this.C(var3), this.B(var4), this.B(var7), this.H()};
         this.A("Blackjack force allowed source={} map={} real={} queued={} activeMaps={} reason=no-active-real-map-conflict", var17);
         Integer var9 = this.L();
         if (var9 == null) {
            return true;
         }

         this.B = "";
         boolean var11 = this.µ.add(var3);
         Object var12 = this.r.put(var3, var9);
         this.C(var1, var2, var3, var9);
         RigInventoryTracker.A(var1, var8, var2);
         this.Ò = true;
         this.S = var1;
         this.N = var2;
         this.Q = false;
         this.Ñ = false;
         this.i = 0;
         this.s = var3.id();
         this.j = var9;
         this.W();
         this.A(var3, var9);
         this.C(var4, var9);
         this.T++;
         this.a = var9;
         this.È = 0;
         this.h = false;
         Object[] var18 = new Object[]{var1, this.C(var3), this.B(var4), this.B(var9.intValue()), this.C(var8)};
         this.A("Blackjack queued value applied source={} map={} real={} forced={} template={}", var18);
         Object[] var19 = new Object[]{this.B(var9.intValue())};
         this.A("Blackjack queued value cleared value={} reason=applied", var19);
         this.l = null;
         return true;
      } else {
         return false;
      }
   }

   private void E(String var1, ItemStack var2, MapIdComponent var3) {
      if (var3 != null) {
         int var4 = var3.id();
         boolean var5 = this.r.entrySet().removeIf(var1x -> {
            boolean var2x;
            if (var1x.getKey() != null && var1x.getKey().id() == var4) {
               var2x = true;
            } else {
               var2x = false;
            }

            return var2x;
         });
         if (var1 != null) {
            Object var6 = this.Ê.remove(var1);
         }

         this.R(var2);
         Object var7 = this.H.remove(var4);
         Object var8 = this.É.remove(var4);
         Object var9 = this.O.remove(var4);
         PaperRigValues.A(var4);
         RigItemSwap.B(var3);
         Object[] var10 = new Object[]{var1, this.C(var3)};
         this.A("Blackjack collision visual state cleared source={} realMap={}", var10);
      }
   }

   private void A(MapIdComponent var1, Integer var2) {
      int var3 = this.D(var1);
      if (var3 != -1) {
         this.Á = var3;
         int var4;
         if (var2 == null) {
            var4 = -1;
         } else {
            var4 = var2;
         }

         this.Æ = var4;
      }
   }

   private Integer J(String var1, ItemStack var2, MapIdComponent var3) {
      Integer var4 = this.B(var1, var2);
      return var4 != null ? var4 : null;
   }

   private Integer C(String var1) {
      if (var1 != null && !var1.isBlank()) {
         Integer var3;
         label41: {
            try {
               int var2 = Integer.parseInt(var1.trim());
               if (var2 >= 1 && var2 <= 10) {
                  var3 = var2;
                  break label41;
               }
            } catch (NumberFormatException var7) {
               return null;
            }

            try {
               var3 = null;
            } catch (NumberFormatException var6) {
               return null;
            }
         }

         try {
            return var3;
         } catch (NumberFormatException var5) {
            return null;
         }
      } else {
         return null;
      }
   }

   private int D(MapIdComponent var1) {
      if (var1 == null) {
         return -1;
      }

      int var2 = var1.id();

      for (int var3 = 1; var3 <= 10; var3++) {
         MapIdComponent var4 = this.C(var3);
         if (var4 != null) {
            int var5 = var4.id();
            if (var5 == var2) {
               return var3;
            }
         }
      }

      return -1;
   }

   private boolean A(Set<MapIdComponent> var1, MapIdComponent var2) {
      if (var1 != null && var2 != null) {
         int var3 = var2.id();
         Iterator var4 = var1.iterator();

         while (true) {
            boolean var5 = var4.hasNext();
            if (!var5) {
               return false;
            }

            Object var6 = var4.next();
            if ((MapIdComponent)var6 != null) {
               int var7 = ((MapIdComponent)var6).id();
               if (var7 == var3) {
                  return true;
               }
            }
         }
      } else {
         return false;
      }
   }

   private boolean I(String var1, ItemStack var2, MapIdComponent var3) {
      if (var3 == null) {
         return false;
      }

      this.A(MinecraftClient.getInstance(), var1, var2);
      int var4 = this.E(var3);
      boolean var5;
      if (var4 > 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      Object[] var6 = new Object[]{var1, this.C(var3), this.H(), var4, var5};
      this.A("Blackjack active real map check source={} incomingMap={} activeMapIds={} activeCardCount={} conflict={}", var6);
      return var5;
   }

   private void B(MinecraftClient var1) {
      this.A(var1, (ItemStack)null);
   }

   private void A(MinecraftClient var1, ItemStack var2) {
      this.A(var1, null, var2);
   }

   private void A(MinecraftClient var1, String var2, ItemStack var3) {
      this.F();
      if (var1 != null && var1.player != null) {
         int var4 = var1.player.getInventory().size();

         for (int var5 = 0; var5 < var4; var5++) {
            String var6 = "inventory[" + var5 + "]";
            ClientPlayerEntity var7 = var1.player;
            PlayerInventory var8 = var7.getInventory();
            ItemStack var9 = var8.getStack(var5);
            this.A(var6, var9, var2, var3);
         }

         this.A("offhand", var1.player.getOffHandStack(), var2, var3);
         if (var1.player.currentScreenHandler != null) {
            this.A("cursor", var1.player.currentScreenHandler.getCursorStack(), var2, var3);
         }

         if (this.g != null) {
            this.A("item_frame:" + System.identityHashCode(this.g), this.g.getHeldItemStack(), var2, var3);
         }
      }
   }

   private void F() {
      this.º.clear();
      this.k.clear();
   }

   private void K(ItemStack var1) {
      this.A(var1, (ItemStack)null);
   }

   private void A(ItemStack var1, ItemStack var2) {
      this.A(null, var1, null, var2);
   }

   private void A(String var1, ItemStack var2, String var3, ItemStack var4) {
      if (var2 != null && !var2.isEmpty() && var2.isOf(Items.FILLED_MAP)) {
         if (this.k.add(var2)) {
            ComponentType var11 = DataComponentTypes.MAP_ID;
            Object var7 = var2.getComponents().get(var11);
            if ((MapIdComponent)var7 != null) {
               int var5 = ((MapIdComponent)var7).id();
               int var6 = Math.max(1, var2.getCount());
               if (var2 == var4 || var1 != null && var1.equals(var3)) {
                  var6 += -1;
                  if (var6 <= 0) {
                     return;
                  }
               }

               Object var8 = this.º.get(var5);
               Map var9 = this.º;
               Integer var12 = var5;
               if ((Integer)var8 != null) {
                  var6 += (Integer)var8;
               }

               Object var10 = var9.put(var12, var6);
            }
         }
      }
   }

   private int E(MapIdComponent var1) {
      if (var1 == null) {
         return 0;
      }

      Object var2 = this.º.get(var1.id());
      int var3;
      if ((Integer)var2 == null) {
         var3 = 0;
      } else {
         var3 = (Integer)var2;
      }

      return var3;
   }

   private String H() {
      if (this.º.isEmpty()) {
         return "none";
      }

      StringBuilder var1 = new StringBuilder();
      Iterator var2 = this.º.entrySet().iterator();

      while (true) {
         boolean var3 = var2.hasNext();
         if (!var3) {
            return var1.toString();
         }

         Object var4 = var2.next();
         int var5 = var1.length();
         if (var5 > 0) {
            StringBuilder var6 = var1.append((char)44);
         }

         Object var10 = ((Entry)var4).getKey();
         StringBuilder var7 = var1.append(var10);
         StringBuilder var8 = var7.append((char)120);
         Object var11 = ((Entry)var4).getValue();
         StringBuilder var9 = var8.append(var11);
      }
   }

   private String k() {
      if (this.dropperVisualDeltas.isEmpty()) {
         return "none";
      }

      StringBuilder var1 = new StringBuilder();
      Iterator var2 = this.dropperVisualDeltas.entrySet().iterator();

      while (true) {
         boolean var3 = var2.hasNext();
         if (!var3) {
            return var1.toString();
         }

         Object var4 = var2.next();
         int var5 = var1.length();
         if (var5 > 0) {
            StringBuilder var6 = var1.append((char)44);
         }

         Object var15 = ((Entry)var4).getKey();
         int var16 = (Integer)var15;
         String var10 = this.B(var16);
         StringBuilder var7 = var1.append(var10);
         Object var11 = ((Entry)var4).getValue();
         int var12 = (Integer)var11;
         String var13;
         if (var12 >= 0) {
            var13 = "+";
         } else {
            var13 = "";
         }

         StringBuilder var8 = var7.append(var13);
         Object var14 = ((Entry)var4).getValue();
         StringBuilder var9 = var8.append(var14);
      }
   }

   private boolean B(ItemStack var1, int var2) {
      if (var1 != null && !var1.isEmpty() && var1.isOf(Items.FILLED_MAP)) {
         Object var3 = var1.getComponents().get(DataComponentTypes.MAP_ID);
         boolean var4;
         if ((MapIdComponent)var3 != null && ((MapIdComponent)var3).id() == var2) {
            var4 = true;
         } else {
            var4 = false;
         }

         return var4;
      } else {
         return false;
      }
   }

   private void A(String var1, Object... var2) {
      try {
         if (Ï != null) {
            Ï.info(var1, var2);
         }
      } catch (Throwable var4) {
      }
   }

   private Integer B(String var1, ItemStack var2) {
      return this.H(var1, var2);
   }

   private Integer C(ItemFrameEntity var1, ItemStack var2, MapIdComponent var3) {
      if (var1 != null && var3 != null) {
         int var4 = this.A(var1);
         Object var5 = this.X.get(var4);
         if ((BlackjackRig.State3)var5 != null) {
            if (((BlackjackRig.State3)var5).A(var1) && ((BlackjackRig.State3)var5).A(var3) && !((BlackjackRig.State3)var5).A.isEmpty()) {
               return ((BlackjackRig.State3)var5).A.peekFirst();
            }

            if (!((BlackjackRig.State3)var5).A(var1) || !((BlackjackRig.State3)var5).A(var3)) {
               Object var6 = this.X.remove(var4);
               Object var7 = this.I.remove(var4);
            }
         }

         Object var8 = this.Î.get(var4);
         if ((BlackjackRig.State3)var8 != null) {
            if (!((BlackjackRig.State3)var8).A(var1)) {
               Object var11 = this.Î.remove(var4);
               boolean var12 = this.ª.remove(var4);
               Object[] var15 = new Object[]{var4, this.C(var1), ((BlackjackRig.State3)var8).B, ((BlackjackRig.State3)var8).E};
               this.A("Blackjack frame render rejected frame={} uuid={} reason=frame-identity-mismatch expectedEntity={} expectedUuid={}", var15);
               Object[] var16 = new Object[]{var4, this.C(var1)};
               this.A("Blackjack stale frame mapping removed frame={} uuid={} reason=frame-identity-mismatch", var16);
               return null;
            }

            if (((BlackjackRig.State3)var8).A(var3) && !((BlackjackRig.State3)var8).A.isEmpty()) {
               ((BlackjackRig.State3)var8).D = var2;
               return ((BlackjackRig.State3)var8).A.peekFirst();
            }

            Object var9 = this.Î.remove(var4);
            boolean var10 = this.ª.remove(var4);
            Object[] var13 = new Object[]{var4, this.C(var1), this.C(((BlackjackRig.State3)var8).C), this.C(var3)};
            this.A("Blackjack map ID mismatch detected frame={} uuid={} expected={} actual={}", var13);
            Object[] var14 = new Object[]{var4, this.C(var1)};
            this.A("Blackjack stale frame mapping removed frame={} uuid={} reason=committed-map-mismatch", var14);
         }

         return null;
      } else {
         return null;
      }
   }

   private Integer L() {
      if (this.¤ == null) {
         return null;
      }

      Integer var1 = this.¤;
      this.¤ = null;
      this.u = false;
      this.F.clear();
      this.g();
      Object[] var2 = new Object[]{this.B(var1.intValue())};
      this.A("Blackjack queued value cleared value={} reason=consumed", var2);
      return var1;
   }

   private void j() {
      HashSet var1 = new HashSet();
      this.Ë = var1;
      HashMap var8 = new HashMap();
      this.Í = var8;
      HashMap var9 = new HashMap();
      this.À = var9;
      HashMap var10 = new HashMap();
      this.Ì = var10;
      this.a();
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.player != null) {
         this.Ô = this.A(var2);
         this.£ = this.F(var2);
         int var3 = var2.player.getInventory().size();

         for (int var4 = 0; var4 < var3; var4++) {
            ClientPlayerEntity var6 = var2.player;
            PlayerInventory var7 = var6.getInventory();
            ItemStack var5 = var7.getStack(var4);
            String var13 = "inventory[" + var4 + "]";
            this.F(var13, var5);
         }

         this.F("offhand", var2.player.getOffHandStack());
         if (var2.player.currentScreenHandler != null) {
            this.F("cursor", var2.player.currentScreenHandler.getCursorStack());
         }
      } else {
         HashMap var11 = new HashMap();
         this.Ô = var11;
         HashMap var12 = new HashMap();
         this.£ = var12;
      }
   }

   private void F(String var1, ItemStack var2) {
      Object var4 = this.Í.put(var1, this.Q(var2));
      MapIdComponent var3 = this.L(var2);
      Map var5 = this.À;
      int var9;
      if (var3 == null) {
         var9 = -1;
      } else {
         var9 = var3.id();
      }

      Object var6 = var5.put(var1, var9);
      Map var7 = this.Ì;
      int var10;
      if (var2 != null && !var2.isEmpty()) {
         var10 = Math.max(1, var2.getCount());
      } else {
         var10 = 0;
      }

      Object var8 = var7.put(var1, var10);
      this.N(var2);
   }

   private void N(ItemStack var1) {
      if (this.Ë != null && var1 != null && !var1.isEmpty() && var1.isOf(Items.FILLED_MAP)) {
         ComponentType var5 = DataComponentTypes.MAP_ID;
         Object var2 = var1.getComponents().get(var5);
         if ((MapIdComponent)var2 != null) {
            Set var3 = this.Ë;
            MapIdComponent var6 = new MapIdComponent(((MapIdComponent)var2).id());
            boolean var4 = var3.add(var6);
         }
      }
   }

   private boolean C(String var1, ItemStack var2) {
      if (this.À != null && this.Ì != null && this.À.containsKey(var1)) {
         MapIdComponent var3 = this.L(var2);
         int var5;
         if (var3 == null) {
            var5 = -1;
         } else {
            var5 = var3.id();
         }

         int var6;
         if (var2 != null && !var2.isEmpty()) {
            var6 = Math.max(1, var2.getCount());
         } else {
            var6 = 0;
         }

         boolean var4;
         if (this.À.get(var1) == var5 && this.Ì.getOrDefault(var1, 0) == var6) {
            var4 = false;
         } else {
            var4 = true;
         }

         return var4;
      } else {
         return false;
      }
   }

   private Map<Integer, Integer> A(MinecraftClient var1) {
      HashMap var2 = new HashMap();
      if (var1 != null && var1.player != null) {
         int var3 = var1.player.getInventory().size();

         for (int var4 = 0; var4 < var3; var4++) {
            ClientPlayerEntity var5 = var1.player;
            PlayerInventory var6 = var5.getInventory();
            ItemStack var7 = var6.getStack(var4);
            this.A(var2, var7);
         }

         this.A(var2, var1.player.getOffHandStack());
         if (var1.player.currentScreenHandler != null) {
            this.A(var2, var1.player.currentScreenHandler.getCursorStack());
         }

         return var2;
      } else {
         return var2;
      }
   }

   private Map<Integer, Integer> F(MinecraftClient var1) {
      HashMap var2 = new HashMap();
      if (var1 != null && var1.player != null && var1.player.currentScreenHandler instanceof Generic3x3ContainerScreenHandler var3) {
         int var4 = Math.min(9, ((Generic3x3ContainerScreenHandler)var1.player.currentScreenHandler).slots.size());

         for (int var5 = 0; var5 < var4; var5++) {
            Slot var6 = var3.getSlot(var5);
            ItemStack var7 = var6.getStack();
            this.A(var2, var7);
         }

         return var2;
      } else {
         return var2;
      }
   }

   private boolean D(MinecraftClient var1, MapIdComponent var2) {
      if (var2 != null && this.£ != null) {
         int var3 = var2.id();
         boolean var4;
         if (this.£.getOrDefault(var3, 0) - this.F(var1).getOrDefault(var3, 0) == 1) {
            var4 = true;
         } else {
            var4 = false;
         }

         return var4;
      } else {
         return false;
      }
   }

   private void A(Map<Integer, Integer> var1, ItemStack var2) {
      if (var2 != null && !var2.isEmpty() && var2.isOf(Items.FILLED_MAP)) {
         MapIdComponent var3 = this.L(var2);
         if (var3 != null) {
            Object var4 = var1.merge(var3.id(), Math.max(1, var2.getCount()), Integer::sum);
         }
      }
   }

   private int C(MinecraftClient var1, MapIdComponent var2) {
      if (var2 != null && this.Ô != null) {
         int var3 = var2.id();
         return this.A(var1).getOrDefault(var3, 0) - this.Ô.getOrDefault(var3, 0);
      } else {
         return 0;
      }
   }

   private boolean A(MinecraftClient var1, MapIdComponent var2) {
      boolean var3;
      if (this.C(var1, var2) == 1) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private boolean A(String var1, MapIdComponent var2, int var3) {
      if (var1 != null && var2 != null && this.À != null && this.Ì != null) {
         int var4;
         if (this.À.getOrDefault(var1, -1) == var2.id()) {
            var4 = this.Ì.getOrDefault(var1, 0);
         } else {
            var4 = 0;
         }

         boolean var5;
         if (var3 > var4) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      } else {
         return false;
      }
   }

   private boolean B(MinecraftClient var1, MapIdComponent var2) {
      if (var1 != null && var1.player != null && var2 != null && var1.player.currentScreenHandler != null) {
         ItemStack var3 = var1.player.currentScreenHandler.getCursorStack();
         MapIdComponent var4 = this.L(var3);
         if (var4 != null && var4.id() == var2.id()) {
            int var7;
            if (this.À == null) {
               var7 = -1;
            } else {
               var7 = this.À.getOrDefault("cursor", -1);
            }

            int var8;
            if (this.Ì == null) {
               var8 = 0;
            } else {
               var8 = this.Ì.getOrDefault("cursor", 0);
            }

            int var6;
            if (var3 != null && !var3.isEmpty()) {
               var6 = Math.max(1, var3.getCount());
            } else {
               var6 = 0;
            }

            boolean var5;
            if (var7 == var4.id() && var8 == var6) {
               var5 = false;
            } else {
               var5 = true;
            }

            return var5;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean A(String var1, ItemStack var2, MapIdComponent var3) {
      if (var1 != null && var1.startsWith("inventory[") && var2 != null && !var2.isEmpty() && var3 != null) {
         MinecraftClient var4 = MinecraftClient.getInstance();
         if (this.z > 0 || !this.A(var4, var3) || this.B(var4, var3)) {
            return false;
         }

         if (this.¢ >= 0) {
            boolean var7;
            if (this.¢ == var3.id() && var1.equals(this.V)) {
               var7 = true;
            } else {
               var7 = false;
            }

            return var7;
         } else {
            int var6;
            if (this.À == null) {
               var6 = -1;
            } else {
               var6 = this.À.getOrDefault(var1, -1);
            }

            int var5;
            if (this.Ì == null) {
               var5 = 0;
            } else {
               var5 = this.Ì.getOrDefault(var1, 0);
            }

            boolean var8;
            if (var6 == var3.id() && var5 >= var2.getCount()) {
               var8 = false;
            } else {
               var8 = true;
            }

            return var8;
         }
      } else {
         return false;
      }
   }

   private boolean A(MinecraftClient var1, String var2, ItemStack var3, MapIdComponent var4) {
      if (var1 != null && var2 != null && var3 != null && var4 != null && this.z <= 0 && this.À != null && this.Ì != null && this.D(var1, var4)) {
         int var6;
         if (this.À.getOrDefault(var2, -1) == var4.id()) {
            var6 = this.Ì.getOrDefault(var2, 0);
         } else {
            var6 = 0;
         }

         boolean var5;
         if (Math.max(1, var3.getCount()) == var6 + 1 && this.C(var1, var4) == 0) {
            var5 = true;
         } else {
            var5 = false;
         }

         return var5;
      } else {
         return false;
      }
   }

   private void a() {
      this.¢ = -1;
      this.V = null;
      this.Y = 0;
   }

   private void l() {
      this.L = null;
      this.Â = -1;
      this.b = 0;
   }

   private void g() {
      this.Ë = null;
      this.Í = null;
      this.Ô = null;
      this.£ = null;
      this.À = null;
      this.Ì = null;
      this.l();
      this.a();
   }

   private String Q(ItemStack var1) {
      String var2 = PaperRigValues.D(var1);
      int var3;
      if (var1 == null) {
         var3 = 0;
      } else {
         var3 = var1.getCount();
      }

      return var2 + "#" + var3;
   }

   private void F(String var1, ItemStack var2, MapIdComponent var3) {
      if (var3 == null) {
         this.D(var1);
      } else {
         Object var4 = this.Ê.remove(var1);
      }
   }

   private void C(String var1, ItemStack var2, MapIdComponent var3, int var4) {
      if (var3 != null) {
         RigItemSwap.A(var1, var2, var3, var4);
         Object var5 = this.Ê.remove(var1);
      }
   }

   private void D(String var1) {
      Object var2 = this.Ê.remove(var1);
   }

   private void B(int var1, int var2) {
      if (this.F(var1)) {
         Object[] var15 = new Object[]{this.B(var1), this.B(var2)};
         this.A("Blackjack returned card keeps shared backing state real={} forced={} reason=another-copy-outstanding", var15);
      } else {
         MapIdComponent var3 = this.C(var1);
         if (var3 != null) {
            int var4 = var3.id();
            Object var5 = this.r.get(var3);
            if ((Integer)var5 != null && (Integer)var5 == var2) {
               Object var6 = this.r.remove(var3);
            }

            boolean var7 = this.µ.remove(var3);
            PaperRigValues.A(var4);
            Object var8 = this.H.get(var4);
            if ((Deque)var8 != null) {
               boolean var9 = ((Deque)var8).removeFirstOccurrence(var2);
               if (((Deque)var8).isEmpty()) {
                  Object var10 = this.H.remove(var4);
               }
            }

            Object var11 = this.É.get(var4);
            if ((Deque)var11 != null) {
               boolean var12 = ((Deque)var11).removeFirstOccurrence(var2);
               if (((Deque)var11).isEmpty()) {
                  Object var13 = this.É.remove(var4);
                  Object var14 = this.O.remove(var4);
               }
            }

            if (this.Ò && this.s == var4 && this.j == var2) {
               this.d();
            }

            Object[] var16 = new Object[]{var4, this.B(var1), this.B(var2)};
            this.A("Blackjack returned card state purged map={} real={} forced={}", var16);
         }
      }
   }

   private void D(String var1, ItemStack var2, MapIdComponent var3) {
   }

   private void G(String var1, ItemStack var2, MapIdComponent var3) {
   }

   private void B(ItemFrameEntity var1, ItemStack var2, MapIdComponent var3) {
   }

   private void A(ItemFrameEntity var1, ItemStack var2, MapIdComponent var3, Integer var4) {
      this.A(var1, var2, var3, var4, this.S);
   }

   private void A(ItemFrameEntity var1, ItemStack var2, MapIdComponent var3, Integer var4, String var5) {
      if (var1 != null && var2 != null && var3 != null && var4 != null) {
         RigItemSwap.A(var5, var3, var4);
         int var6 = this.A(var1);
         this.g = var1;
         this.S = "item_frame:" + var6;
         this.N = var2;
         this.s = var3.id();
         this.j = var4;
         this.Ò = true;
         Integer var8 = this.C(var3, var4);
         this.Q = false;
         this.Ñ = false;
         this.i = 0;
         Object var9 = this.r.put(var3, var4);
         if (var5 != null) {
            Object var10 = this.Ê.remove(var5);
         }

         this.R(var2);
         BlackjackRig.State3 var7 = new BlackjackRig.State3(var1, var3, var2);
         var7.A.addLast(var4);
         Object var11 = this.Î.put(var6, var7);
         boolean var12 = this.ª.remove(var6);
         Object[] var13 = new Object[]{var6, this.C(var1), this.C(var3), this.B(var4.intValue())};
         this.A("Blackjack item frame registered frame={} uuid={} map={} forced={} state=committed", var13);
         Object[] var14 = new Object[]{var6, this.C(var1), this.C(var3), this.B(var4.intValue())};
         this.A("Blackjack forced visual bound to item frame frame={} uuid={} map={} forced={}", var14);
      }
   }

   private boolean D(String var1, MapIdComponent var2) {
      return false;
   }

   private void A(String var1, ItemStack var2, MapIdComponent var3, int var4) {
   }

   private boolean A(String var1, MapIdComponent var2) {
      MinecraftClient var6 = MinecraftClient.getInstance();
      if (var6 != null && var6.player != null && var1 != null && var2 != null) {
         int var7 = var2.id();
         int var8 = 0;
         int var9 = var6.player.getInventory().size();

         for (int var10 = 0; var10 < var9; var10++) {
            ClientPlayerEntity var12 = var6.player;
            PlayerInventory var13 = var12.getInventory();
            ItemStack var11 = var13.getStack(var10);
            MapIdComponent var5 = this.L(var11);
            if (var5 != null) {
               int var14 = var5.id();
               if (var14 == var7) {
                  int var18 = var11.getCount();
                  int var17 = Math.max(1, var18);
                  int var15 = var8 + var17;
                  var8 = var15;
               }
            }
         }

         ItemStack var20 = var6.player.getOffHandStack();
         MapIdComponent var21 = this.L(var20);
         if (var21 != null && var21.id() == var7) {
            var8 += Math.max(1, var20.getCount());
         }

         if (var6.player.currentScreenHandler != null) {
            ItemStack var3 = var6.player.currentScreenHandler.getCursorStack();
            MapIdComponent var4 = this.L(var3);
            if (var4 != null && var4.id() == var7) {
               var8 += Math.max(1, var3.getCount());
            }
         }

         MapIdComponent var19 = this.L(this.B(var1));
         boolean var16;
         if (var8 == 1 && var19 != null && var19.id() == var7) {
            var16 = true;
         } else {
            var16 = false;
         }

         return var16;
      } else {
         return false;
      }
   }

   private BlackjackRig.State B(String var1, ItemStack var2, MapIdComponent var3, int var4) {
      return null;
   }

   private void B(String var1, BlackjackRig.State var2) {
      if (var1 != null && var2 != null && !var2.A.isEmpty()) {
         if (this.Ä != null && !var1.equals(this.Ð)) {
            this.Ä = null;
            this.Ð = null;
            this.G = 0;
         } else {
            this.Ä = var2;
            this.Ð = var1;
            this.G = 8;
         }
      }
   }

   private BlackjackRig.State B(String var1, ItemStack var2, MapIdComponent var3) {
      if (this.Ä != null && this.G > 0 && var1 != null && var2 != null && this.Ä.A(var3)) {
         String var4 = this.Ð;
         if (this.Ð != null && !this.Ð.equals(var1) && ("cursor".equals(var4) || "cursor".equals(var1))) {
            BlackjackRig.State var5 = this.Ä;
            this.Ä = null;
            this.Ð = null;
            this.G = 0;
            return var5;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private void A(BlackjackRig.State3 var1) {
      this.c();
      if (var1 != null && var1.C != null && !var1.A.isEmpty()) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (var2 != null && var2.player != null) {
            this.n = var1;
            this.E = 40;
            PlayerInventory var3 = var2.player.getInventory();
            int var4 = 0;

            while (true) {
               int var5 = var3.size();
               if (var4 >= var5) {
                  this.A("offhand", var2.player.getOffHandStack());
                  if (var2.player.currentScreenHandler != null) {
                     this.A("cursor", var2.player.currentScreenHandler.getCursorStack());
                  }

                  return;
               }

               String var6 = "inventory[" + var4 + "]";
               ItemStack var7 = var3.getStack(var4);
               this.A(var6, var7);
               var4++;
            }
         }
      }
   }

   private void A(String var1, ItemStack var2) {
      MapIdComponent var3 = this.L(var2);
      Map var4 = this.c;
      int var8;
      if (var3 == null) {
         var8 = -1;
      } else {
         var8 = var3.id();
      }

      Object var5 = var4.put(var1, var8);
      Map var6 = this.p;
      int var9;
      if (var2 != null && !var2.isEmpty()) {
         var9 = Math.max(1, var2.getCount());
      } else {
         var9 = 0;
      }

      Object var7 = var6.put(var1, var9);
   }

   private BlackjackRig.State K(String var1, ItemStack var2, MapIdComponent var3) {
      if (this.n != null && this.E > 0 && var1 != null && var2 != null && this.n.A(var3)) {
         int var4 = this.c.getOrDefault(var1, -1);
         int var5 = this.p.getOrDefault(var1, 0);
         int var6 = Math.max(1, var2.getCount());
         if (var4 == var3.id() && var6 <= var5) {
            return null;
         }

         BlackjackRig.State var7 = new BlackjackRig.State(var3);
         boolean var8 = var7.A.addAll(this.n.A);
         this.c();
         return var7;
      } else {
         return null;
      }
   }

   private void P() {
      if (this.G > 0) {
         int var1 = this.G - 1;
         this.G = var1;
         if (var1 <= 0) {
            this.Ä = null;
            this.Ð = null;
         }
      }

      if (this.E > 0) {
         int var2 = this.E - 1;
         this.E = var2;
         if (var2 <= 0) {
            this.c();
         }
      }
   }

   private void c() {
      this.n = null;
      this.c.clear();
      this.p.clear();
      this.E = 0;
      this.Ä = null;
      this.Ð = null;
      this.G = 0;
   }

   private boolean H(String var1, ItemStack var2, MapIdComponent var3) {
      if (this.Ò && var2 != null && var3 != null && var3.id() == this.s) {
         boolean var4;
         if (var2 != this.N && !this.B(var1, var3) && !this.C(var1, var3)) {
            var4 = false;
         } else {
            var4 = true;
         }

         return var4;
      } else {
         return false;
      }
   }

   private boolean B(String var1, MapIdComponent var2) {
      return false;
   }

   private boolean C(String var1, MapIdComponent var2) {
      return false;
   }

   private boolean A(ItemFrameEntity var1, MapIdComponent var2) {
      boolean var3;
      if (this.Ò && var1 != null && var1 == this.g && var2 != null && var2.id() == this.s) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private int A(ItemFrameEntity var1) {
      if (var1 == null) {
         return 0;
      }

      int var2 = var1.getId();
      int var3;
      if (var2 != 0) {
         var3 = var2;
      } else {
         var3 = System.identityHashCode(var1);
      }

      return var3;
   }

   private String C(ItemFrameEntity var1) {
      String var2;
      if (var1 != null && var1.getUuid() != null) {
         var2 = var1.getUuid().toString();
      } else {
         var2 = "none";
      }

      return var2;
   }

   private void E(ItemFrameEntity var1) {
      if (var1 != null) {
         int var2 = this.A(var1);
         BlackjackRig.State3 var3 = this.A(var1, "frame-state-changed");
         Object var4 = this.X.remove(var2);
         Object var5 = this.I.remove(var2);
         if (var3 != null || (BlackjackRig.State3)var4 != null) {
            Object[] var6 = new Object[]{var2, this.C(var1)};
            this.A("Blackjack item frame mapping cleared frame={} uuid={}", var6);
         }
      }
   }

   private BlackjackRig.State3 A(ItemFrameEntity var1, String var2) {
      if (var1 == null) {
         return null;
      }

      int var3 = this.A(var1);
      Object var4 = this.Î.remove(var3);
      boolean var5 = this.ª.remove(var3);
      if ((BlackjackRig.State3)var4 != null) {
         this.A(var1, (BlackjackRig.State3)var4, var2);
         Object[] var6 = new Object[]{var3, this.C(var1), var2};
         this.A("Blackjack stale frame mapping removed frame={} uuid={} reason={}", var6);
         Object[] var7 = new Object[]{var3, this.C(var1), var2};
         this.A("Blackjack item frame mapping cleared frame={} uuid={} reason={}", var7);
      }

      return (BlackjackRig.State3)var4;
   }

   private void A(ItemFrameEntity var1, BlackjackRig.State3 var2, String var3) {
      if (var2 != null && !var2.A.isEmpty() && var2.C != null) {
         if (var1 != null && !var2.A(var1)) {
            Object[] var4 = new Object[]{this.A(var1), this.C(var1)};
            this.A("Blackjack frame release rejected frame={} uuid={} reason=frame-identity-mismatch", var4);
         } else {
            if (this.g == var1 && this.s == var2.C.id() && this.j == var2.A.peekFirst()) {
               this.d();
            }

            Object[] var5 = new Object[]{var2.B, var2.E, var3};
            this.A("Blackjack frame visual released frame={} uuid={} reason={} lifecycleReturn=true", var5);
         }
      }
   }

   private void A(String var1) {
      if (this.Ò && this.s >= 0 && this.j >= 0) {
         if (this.g != null) {
            int var2 = this.A(this.g);
            Object var3 = this.Î.remove(var2);
            boolean var4 = this.ª.remove(var2);
            if ((BlackjackRig.State3)var3 != null && ((BlackjackRig.State3)var3).A(this.g) && ((BlackjackRig.State3)var3).C.id() == this.s) {
               this.A(this.g, (BlackjackRig.State3)var3, var1);
               return;
            }
         }

         Object[] var5 = new Object[]{this.s, this.B(this.j), var1};
         this.A("Blackjack forced frame release cleared map={} forced={} reason={} identity=missing", var5);
         this.d();
      }
   }

   private MapIdComponent L(ItemStack var1) {
      if (var1 != null && !var1.isEmpty() && var1.isOf(Items.FILLED_MAP)) {
         boolean var2 = this.v;
         String var3 = this.D;
         this.v = false;
         this.D = null;

         Object var5;
         try {
            ComponentType var6 = DataComponentTypes.MAP_ID;
            var5 = var1.getComponents().get(var6);
         } catch (Throwable var7) {
            this.v = var2;
            this.D = var3;
            throw var7;
         }

         this.v = var2;
         this.D = var3;
         return (MapIdComponent)var5;
      } else {
         return null;
      }
   }

   private boolean C() {
      if (this.Ò && this.s >= 0) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1 != null && var1.player != null) {
            int var2 = var1.player.getInventory().size();

            for (int var3 = 0; var3 < var2; var3++) {
               ClientPlayerEntity var6 = var1.player;
               PlayerInventory var7 = var6.getInventory();
               ItemStack var8 = var7.getStack(var3);
               boolean var4 = this.B(var8);
               if (var4) {
                  return false;
               }
            }

            if (this.B(var1.player.getOffHandStack())) {
               return false;
            }

            boolean var5;
            if (var1.player.currentScreenHandler != null && this.B(var1.player.currentScreenHandler.getCursorStack())) {
               var5 = false;
            } else {
               var5 = true;
            }

            return var5;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean B(ItemStack var1) {
      if (var1 == null || var1.isEmpty() || !var1.isOf(Items.FILLED_MAP)) {
         return false;
      }

      if (var1 == this.N) {
         return true;
      }

      String var2 = this.D(var1);
      MapIdComponent var3 = this.L(var1);
      boolean var4;
      if (var2 != null && var3 != null && this.D(var2, var3)) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   private boolean U() {
      if (this.S == null) {
         return false;
      }

      ItemStack var1 = this.B(this.S);
      if (var1 != null && !var1.isEmpty() && var1.isOf(Items.FILLED_MAP)) {
         ComponentType var4 = DataComponentTypes.MAP_ID;
         Object var2 = var1.getComponents().get(var4);
         boolean var3;
         if ((MapIdComponent)var2 != null && ((MapIdComponent)var2).id() == this.s && var1 == this.N) {
            var3 = false;
         } else {
            var3 = true;
         }

         return var3;
      } else {
         return true;
      }
   }

   private boolean T() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      return var1 != null && var1.player != null && var1.player.currentScreenHandler != null && this.s >= 0
         ? this.B(var1.player.currentScreenHandler.getCursorStack(), this.s)
         : false;
   }

   private void K() {
      if (this.Ò && this.g == null && !RigItemSwap.B(this.N)) {
         this.d();
      }
   }

   private boolean J() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.player != null) {
         int var2 = var1.player.getInventory().size();

         for (int var3 = 0; var3 < var2; var3++) {
            String var5 = "inventory[" + var3 + "]";
            ClientPlayerEntity var6 = var1.player;
            PlayerInventory var7 = var6.getInventory();
            ItemStack var8 = var7.getStack(var3);
            boolean var4 = this.G(var5, var8);
            if (var4) {
               return true;
            }
         }

         if (this.G("offhand", var1.player.getOffHandStack())) {
            return true;
         } else {
            return var1.player.currentScreenHandler != null && this.G("cursor", var1.player.currentScreenHandler.getCursorStack()) ? true : this.M();
         }
      } else {
         return false;
      }
   }

   private boolean M() {
      return false;
   }

   private boolean G(String var1, ItemStack var2) {
      return false;
   }

   private boolean C(String var1, ItemStack var2, MapIdComponent var3) {
      boolean var4;
      if (this.Ò
         && this.N != null
         && this.g == null
         && !this.Q
         && !this.Ñ
         && this.z <= 0
         && var2 != null
         && var2.getCount() == 1
         && this.C()
         && this.A(var1, var3)) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   private boolean A(String var1, BlackjackRig.State var2) {
      ItemStack var3 = this.B(var1);
      if (var3 != null && !var3.isEmpty() && var3.isOf(Items.FILLED_MAP)) {
         ComponentType var5 = DataComponentTypes.MAP_ID;
         boolean var4;
         if (!var2.A((MapIdComponent)var3.getComponents().get(var5))) {
            var4 = true;
         } else {
            var4 = false;
         }

         return var4;
      } else {
         return true;
      }
   }

   private ItemStack B(String var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 == null || var2.player == null || var1 == null) {
         return ItemStack.EMPTY;
      }

      if ("offhand".equals(var1)) {
         return var2.player.getOffHandStack();
      }

      if ("cursor".equals(var1)) {
         ItemStack var4;
         if (var2.player.currentScreenHandler == null) {
            var4 = ItemStack.EMPTY;
         } else {
            var4 = var2.player.currentScreenHandler.getCursorStack();
         }

         return var4;
      } else if (var1.startsWith("inventory[") && var1.endsWith("]")) {
         ItemStack var6;
         label68: {
            try {
               int var3 = Integer.parseInt(var1.substring("inventory[".length(), var1.length() - 1));
               if (var3 >= 0 && var3 < var2.player.getInventory().size()) {
                  var6 = var2.player.getInventory().getStack(var3);
                  break label68;
               }
            } catch (NumberFormatException var9) {
               return ItemStack.EMPTY;
            }

            try {
               var6 = ItemStack.EMPTY;
            } catch (NumberFormatException var8) {
               return ItemStack.EMPTY;
            }
         }

         try {
            return var6;
         } catch (NumberFormatException var7) {
            return ItemStack.EMPTY;
         }
      } else {
         return ItemStack.EMPTY;
      }
   }

   private void A(BlackjackRig.State var1) {
      while (true) {
         Deque var2 = var1.A;
         boolean var3 = var2.isEmpty();
         if (var3) {
            return;
         }

         MapIdComponent var4 = var1.B;
         Deque var5 = var1.A;
         Object var6 = var5.removeLast();
         int var7 = (Integer)var6;
         this.D(var4, var7);
      }
   }

   private Integer H(String var1, ItemStack var2) {
      Integer var3 = RigItemSwap.A(var1, var2);
      return var3 != null ? var3 : null;
   }

   private Integer G(ItemStack var1) {
      if (this.d > 0 && this.R != null && this.w >= 0 && this.Ç >= 1) {
         String var2 = this.D(var1);
         MapIdComponent var3 = this.L(var1);
         return this.R.equals(var2) && var3 != null && var3.id() == this.w ? this.Ç : null;
      } else {
         return null;
      }
   }

   private Integer H(ItemStack var1) {
      if (this.n != null && this.E > 0 && !this.n.A.isEmpty() && var1 != null && !var1.isEmpty()) {
         String var2 = this.D(var1);
         MapIdComponent var3 = this.L(var1);
         if (var2 != null && var3 != null && this.n.A(var3)) {
            int var4 = this.c.getOrDefault(var2, -1);
            int var5 = this.p.getOrDefault(var2, 0);
            int var6 = Math.max(1, var1.getCount());
            return var4 == var3.id() && var6 <= var5 ? null : this.n.A.peekFirst();
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private void W() {
      this.R = null;
      this.w = -1;
      this.Ç = -1;
      this.d = 0;
   }

   private String B(MinecraftClient var1, int var2) {
      return var1 != null && var1.player != null && var2 >= 0 ? this.A(var1, var2) : null;
   }

   private String A(MinecraftClient var1, int var2) {
      if (var2 >= 0 && var2 < var1.player.getInventory().size()) {
         return "inventory[" + var2 + "]";
      }

      String var3;
      if (var2 == 40) {
         var3 = "offhand";
      } else {
         var3 = null;
      }

      return var3;
   }

   private void A(ItemStack var1, int var2) {
      MapIdComponent var3 = this.L(var1);
      if (var1 != null && !var1.isEmpty() && var3 != null) {
         Object var4 = this.C.put(var1, var2);
         Object var5 = this.Ó.put(var1, var3.id());
         Object var6 = this.U.put(var1, Math.max(1, var1.getCount()));
      } else {
         this.R(var1);
      }
   }

   private Integer A(ItemStack var1) {
      if (var1 != null && !var1.isEmpty()) {
         Object var3 = this.C.get(var1);
         Object var4 = this.Ó.get(var1);
         Object var5 = this.U.get(var1);
         MapIdComponent var2 = this.L(var1);
         if ((Integer)var3 != null
            && (Integer)var4 != null
            && (Integer)var5 != null
            && var2 != null
            && (Integer)var4 == var2.id()
            && (Integer)var5 == Math.max(1, var1.getCount())) {
            return (Integer)var3;
         }

         this.R(var1);
         return null;
      } else {
         return null;
      }
   }

   private void R(ItemStack var1) {
      if (var1 != null) {
         Object var2 = this.C.remove(var1);
         Object var3 = this.Ó.remove(var1);
         Object var4 = this.U.remove(var1);
      }
   }

   private Integer E(String var1, ItemStack var2) {
      return null;
   }

   private void G(MinecraftClient var1) {
      this.recoveredState.clear();
      if (var1 != null && var1.player != null) {
         int var3 = var1.player.getInventory().size();

         for (int var4 = 0; var4 < var3; var4++) {
            ClientPlayerEntity var10 = var1.player;
            PlayerInventory var11 = var10.getInventory();
            ItemStack var16 = var11.getStack(var4);
            if (var16 != null) {
               boolean var12 = var16.isEmpty();
               if (!var12) {
                  Set var13 = this.recoveredState;
                  boolean var14 = var13.add(var16);
               }
            }
         }

         ItemStack var2 = var1.player.getOffHandStack();
         if (var2 != null && !var2.isEmpty()) {
            boolean var5 = this.recoveredState.add(var2);
         }

         if (var1.player.currentScreenHandler != null) {
            ItemStack var15 = var1.player.currentScreenHandler.getCursorStack();
            if (var15 != null && !var15.isEmpty()) {
               boolean var6 = this.recoveredState.add(var15);
            }
         }

         this.D(var1);
         this.C(var1);
         boolean var7 = this.C.keySet().retainAll(this.recoveredState);
         boolean var8 = this.Ó.keySet().retainAll(this.recoveredState);
         boolean var9 = this.U.keySet().retainAll(this.recoveredState);
      } else {
         this.C.clear();
         this.Ó.clear();
         this.U.clear();
      }
   }

   private void D(MinecraftClient var1) {
      if (this.n != null && this.E > 0 && !this.n.A.isEmpty() && var1 != null && var1.player != null) {
         ItemStack var2 = null;
         int var3 = var1.player.getInventory().size();

         for (int var4 = 0; var4 < var3; var4++) {
            String var7 = "inventory[" + var4 + "]";
            ClientPlayerEntity var8 = var1.player;
            PlayerInventory var9 = var8.getInventory();
            ItemStack var10 = var9.getStack(var4);
            ItemStack var5 = this.A(var2, var7, var10);
            var2 = var5;
         }

         ItemStack var11 = this.A(var2, "offhand", var1.player.getOffHandStack());
         if (var1.player.currentScreenHandler != null) {
            var11 = this.A(var11, "cursor", var1.player.currentScreenHandler.getCursorStack());
         }

         if (var11 != null && !var11.isEmpty()) {
            Object var6 = this.n.A.peekFirst();
            if ((Integer)var6 != null) {
               this.A(var11, ((Integer)var6).intValue());
            }

            this.c();
            this.d();
         }
      }
   }

   private ItemStack A(ItemStack var1, String var2, ItemStack var3) {
      if (var3 != null && !var3.isEmpty() && this.n != null && this.n.A(this.L(var3))) {
         int var4 = this.c.getOrDefault(var2, -1);
         int var5 = this.p.getOrDefault(var2, 0);
         MapIdComponent var6 = this.L(var3);
         if (var6 != null && var4 == var6.id() && Math.max(1, var3.getCount()) <= var5) {
            return var1;
         }

         if (var1 != null) {
            var3 = ItemStack.EMPTY;
         }

         return var3;
      } else {
         return var1;
      }
   }

   private void C(MinecraftClient var1) {
      if (this.x > 0 && !this.A.isEmpty() && var1 != null && var1.player != null) {
         Iterator var2 = this.A.entrySet().iterator();

         while (true) {
            boolean var4 = var2.hasNext();
            if (!var4) {
               if (this.A.isEmpty()) {
                  this.x = 0;
               }

               return;
            }

            Object var5 = var2.next();
            Object var6 = ((Entry)var5).getKey();
            Object var7 = ((Entry)var5).getValue();
            Set var8 = this.recoveredState;
            boolean var9 = var8.contains((ItemStack)var6);
            if (!var9) {
               ItemStack var3 = this.A(var1, (BlackjackRig.State4)var7);
               if (var3 != null) {
                  int var10 = ((BlackjackRig.State4)var7).B;
                  this.A(var3, var10);
               }

               var2.remove();
            }
         }
      }
   }

   private ItemStack A(MinecraftClient var1, BlackjackRig.State4 var2) {
      ItemStack var3 = null;
      int var4 = 0;
      int var5 = var1.player.getInventory().size();

      for (int var6 = 0; var6 < var5; var6++) {
         ClientPlayerEntity var8 = var1.player;
         PlayerInventory var9 = var8.getInventory();
         ItemStack var17 = var9.getStack(var6);
         ItemStack var10 = this.A(var3, var17, var2);
         var3 = var10;
         boolean var11 = this.A(var17, var2);
         if (var11) {
            int var14 = var17.getCount();
            int var13 = Math.max(1, var14);
            int var12 = var4 + var13;
            var4 = var12;
         }
      }

      ItemStack var16 = var1.player.getOffHandStack();
      ItemStack var15 = this.A(var3, var16, var2);
      if (this.A(var16, var2)) {
         var4 += Math.max(1, var16.getCount());
      }

      if (var1.player.currentScreenHandler != null) {
         ItemStack var7 = var1.player.currentScreenHandler.getCursorStack();
         var15 = this.A(var15, var7, var2);
         if (this.A(var7, var2)) {
            var4 += Math.max(1, var7.getCount());
         }
      }

      if (var4 != 1) {
         var15 = null;
      }

      return var15;
   }

   private ItemStack A(ItemStack var1, ItemStack var2, BlackjackRig.State4 var3) {
      if (this.A(var2, var3) && this.A(var2) == null) {
         if (var1 != null) {
            var2 = ItemStack.EMPTY;
         }

         return var2;
      } else {
         return var1;
      }
   }

   private boolean A(ItemStack var1, BlackjackRig.State4 var2) {
      MapIdComponent var3 = this.L(var1);
      boolean var4;
      if (var1 != null && !var1.isEmpty() && var1.getCount() == 1 && var3 != null && var3.id() == var2.A) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   private void B(BlackjackRig.State var1) {
      while (true) {
         Deque var2 = var1.A;
         boolean var3 = var2.isEmpty();
         if (var3) {
            return;
         }

         MapIdComponent var4 = var1.B;
         Deque var5 = var1.A;
         Object var6 = var5.removeLast();
         int var7 = (Integer)var6;
         this.A(var4, var7);
      }
   }

   private void A(MapIdComponent var1, int var2) {
      int var3 = var1.id();
      this.É.computeIfAbsent(var3, var0 -> new ArrayDeque<>()).addFirst(var2);
      Object var4 = this.O.put(var3, 10);
   }

   private Integer G(MapIdComponent var1) {
      int var2 = var1.id();
      Object var3 = this.É.get(var2);
      if ((Deque)var3 == null) {
         return null;
      }

      Object var4 = ((Deque)var3).pollFirst();
      if (((Deque)var3).isEmpty()) {
         Object var5 = this.É.remove(var2);
         Object var6 = this.O.remove(var2);
      }

      return (Integer)var4;
   }

   private void p() {
      Iterator var1 = this.O.entrySet().iterator();

      while (true) {
         boolean var3 = var1.hasNext();
         if (!var3) {
            return;
         }

         Object var4 = var1.next();
         Object var5 = ((Entry)var4).getValue();
         int var6 = (Integer)var5;
         int var2 = var6 - 1;
         if (var2 > 0) {
            Integer var11 = var2;
            Object var9 = ((Entry)var4).setValue(var11);
         } else {
            Map var7 = this.É;
            Object var10 = ((Entry)var4).getKey();
            Object var8 = var7.remove(var10);
            var1.remove();
         }
      }
   }

   private void D(MapIdComponent var1, int var2) {
      this.H.computeIfAbsent(var1.id(), var0 -> new ArrayDeque<>()).addFirst(var2);
   }

   private Integer B(MapIdComponent var1) {
      Object var2 = this.H.get(var1.id());
      if ((Deque)var2 == null) {
         return null;
      }

      Object var3 = ((Deque)var2).pollFirst();
      if (((Deque)var2).isEmpty()) {
         Object var4 = this.H.remove(var1.id());
      }

      return (Integer)var3;
   }

   private Integer C(MapIdComponent var1, int var2) {
      if (var1 == null) {
         return null;
      }

      Object var4 = this.H.get(var1.id());
      if ((Deque)var4 == null) {
         return null;
      }

      Integer var3 = var2;
      if (!((Deque)var4).removeFirstOccurrence(var3)) {
         return null;
      }

      if (((Deque)var4).isEmpty()) {
         Object var5 = this.H.remove(var1.id());
      }

      return var3;
   }

   private boolean B(MapIdComponent var1, int var2) {
      if (var1 != null) {
         Object var3 = this.H.get(var1.id());
         if ((Deque)var3 != null && ((Deque)var3).contains(var2)) {
            return true;
         }
      }

      return false;
   }

   private String D(ItemStack var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.player != null && var1 != null) {
         int var3 = var2.player.getInventory().size();

         for (int var4 = 0; var4 < var3; var4++) {
            ClientPlayerEntity var5 = var2.player;
            PlayerInventory var6 = var5.getInventory();
            ItemStack var7 = var6.getStack(var4);
            if (var7 == var1) {
               return "inventory[" + var4 + "]";
            }
         }

         if (var2.player.getOffHandStack() == var1) {
            return "offhand";
         } else {
            return var2.player.currentScreenHandler != null && var2.player.currentScreenHandler.getCursorStack() == var1 ? "cursor" : null;
         }
      } else {
         return null;
      }
   }

   private String C(MapIdComponent var1) {
      String var2;
      if (var1 == null) {
         var2 = "none";
      } else {
         var2 = String.valueOf(var1.id());
      }

      return var2;
   }

   private String B(int var1) {
      String var2;
      if (var1 == 1) {
         var2 = "1/11";
      } else {
         var2 = String.valueOf(var1);
      }

      return var2;
   }

   private String V() {
      StringBuilder var1 = new StringBuilder();

      for (int var2 = 1; var2 <= 10; var2++) {
         if (var2 > 1) {
            StringBuilder var3 = var1.append((char)44);
         }

         String var7 = this.B(var2);
         StringBuilder var4 = var1.append(var7);
         StringBuilder var5 = var4.append((char)61);
         MapIdComponent var9 = this.C(var2);
         String var8 = this.C(var9);
         StringBuilder var6 = var5.append(var8);
      }

      return var1.toString();
   }

   private static BlackjackRig.State A(MapIdComponent var0, String var1) {
      return new BlackjackRig.State(var0);
   }

   static {
      BlackjackRig var0 = new BlackjackRig();
      e = var0;
   }

   private static final class State {
      private final MapIdComponent B;
      private final Deque<Integer> A;

      private State(MapIdComponent var1) {
         ArrayDeque var2 = new ArrayDeque();
         this.A = var2;
         MapIdComponent var3 = new MapIdComponent(var1.id());
         this.B = var3;
      }

      private boolean A(MapIdComponent var1) {
         boolean var2;
         if (var1 != null && this.B.id() == var1.id()) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   private static final class State2 {
      private final int B;
      private final int A;

      private State2(int var1, int var2) {
         this.B = var1;
         this.A = var2;
      }
   }

   private static final class State3 {
      private final int B;
      private final String E;
      private final MapIdComponent C;
      private ItemStack D;
      private final String F;
      private final Deque<Integer> A;

      private State3(ItemFrameEntity var1, MapIdComponent var2, ItemStack var3) {
         this(var1, var2, var3, null);
      }

      private State3(ItemFrameEntity var1, MapIdComponent var2, ItemStack var3, String var4) {
         ArrayDeque var5 = new ArrayDeque();
         this.A = var5;
         this.B = var1.getId();
         String var6;
         if (var1.getUuid() == null) {
            var6 = "none";
         } else {
            var6 = var1.getUuid().toString();
         }

         this.E = var6;
         MapIdComponent var7 = new MapIdComponent(var2.id());
         this.C = var7;
         this.D = var3;
         this.F = var4;
      }

      private boolean A(ItemFrameEntity var1) {
         if (var1 == null) {
            return false;
         }

         String var2;
         if (var1.getUuid() == null) {
            var2 = "none";
         } else {
            var2 = var1.getUuid().toString();
         }

         boolean var3;
         if (this.B == var1.getId() && this.E.equals(var2)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      private boolean A(MapIdComponent var1) {
         boolean var2;
         if (var1 != null && this.C.id() == var1.id()) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   private static final class State4 {
      private final int A;
      private final int B;

      private State4(int var1, int var2) {
         this.A = var1;
         this.B = var2;
      }
   }
}
