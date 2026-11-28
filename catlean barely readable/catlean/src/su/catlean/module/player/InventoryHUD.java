package su.catlean.module.player;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.PostTasksProcessEvent;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.ClickSlotEvent;
import su.catlean.event.events.player.PostSyncEvent;
import su.catlean.event.events.player.UpdateSelectedSlotEvent;
import su.catlean.event.events.render.HotBarRenderEventPost;
import su.catlean.event.events.render.HotBarRenderEventPre;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.model.ii;
import su.catlean.module.Module;
import su.catlean.net.s1;
import su.catlean.net.su;
import su.catlean.render.q;
import su.catlean.setting.ActionPayload;
import su.catlean.setting.Keybind;

public final class InventoryHUD extends Module {
   @NotNull
   public static final InventoryHUD r;
   static final KProperty[] O;
   @NotNull
   private static final IntSetting h;
   @NotNull
   private static final FloatSetting Z;
   @NotNull
   private static final FloatSetting S;
   @NotNull
   private static final BoolSetting T;
   @NotNull
   private static final EnumSetting xO;
   @NotNull
   private static final BoolSetting W;
   @NotNull
   private static final KeybindSetting F;
   @NotNull
   private static final EnumSetting H;
   @NotNull
   private static final GroupSetting p;
   @NotNull
   private static final ActionSetting o;
   @NotNull
   private static final StringSetting xK;
   @NotNull
   private static final StringSetting s;
   @NotNull
   private static final StringSetting X;
   @NotNull
   private static final StringSetting v;
   @NotNull
   private static final StringSetting V;
   @NotNull
   private static final StringSetting G;
   @NotNull
   private static final StringSetting I;
   @NotNull
   private static final StringSetting a;
   @NotNull
   private static final StringSetting Y;
   @NotNull
   private static final BoolSetting B;
   @NotNull
   private static final BoolSetting xy;
   @NotNull
   private static final BoolSetting L;
   @NotNull
   private static final EnumSetting J;
   @NotNull
   private static final EnumSetting M;
   @NotNull
   private static final BoolSetting xf;
   @NotNull
   private static final BoolSetting C;
   @NotNull
   private static final BoolSetting j;
   @NotNull
   private static final GroupSetting y;
   @NotNull
   private static final BoolSetting P;
   @NotNull
   private static final BoolSetting w;
   @NotNull
   private static final BoolSetting d;
   @NotNull
   private static final BoolSetting u;
   @NotNull
   private static final BoolSetting D;
   @NotNull
   private static final Identifier c;
   @NotNull
   private static final Identifier x2;
   @NotNull
   private static ItemStack q;
   private static int n;
   private static int g;
   @NotNull
   private static AtomicBoolean t;
   private static int xF;
   @NotNull
   private static final ii xB;
   @Nullable
   private static ItemStack e;
   private static long Q;
   private static float N;
   private static float i;
   private static float U;
   private static Module[] R;
   private static final long ab = su.catlean.obf.xf.a(-3115786660121534543L, 7789395913780685490L, MethodHandles.lookup().lookupClass()).a(20827448164417L);
   private static final String[] fb;
   private static final String[] gb;
   private static final Map hb = new HashMap(13);
   private static final long[] lb;
   private static final Integer[] mb;
   private static final Map nb;
   private static final long[] ob;
   private static final Long[] pb;
   private static final Map qb;

   private InventoryHUD(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 65598093242979L;
      String sx = b<"d">(4521, 1798548922058022874L ^ var1);
      SubCategory subcategory = SubCategories.l();
      String[] astring = new String[]{b<"d">(19523, 5042265178432258749L ^ var1), b<"d">(12366, 6448489248681442893L ^ var1)};
      super(sx, ix, subcategory, CollectionsKt.listOf(astring));
   }

   private final int UJ(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 113717459381320L;
      return ((Number)h.p(this, ix, O[0])).intValue();
   }

   private final float UR(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 105905507287104L;
      return ((Number)Z.p(this, ix, O[1])).floatValue();
   }

   private final float R(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 41435094397507L;
      return ((Number)S.p(this, ix, O[2])).floatValue();
   }

   private final boolean G(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 123273272035655L;
      return (Boolean)T.p(this, ix, O[3]);
   }

   private final n2 C(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 107381176419782L;
      return (n2)xO.p(this, ix, O[4]);
   }

   private final boolean L(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 120623115081022L;
      return (Boolean)W.p(this, ix, O[5]);
   }

   private final Keybind UI(char var1, int var2, char var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 47326429834692L;
      return (dd)F.p(this, jx, O[c<"g">(9388, 2616374545840925663L ^ ix)]);
   }

   private final cu U6(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 74912470277824L;
      return (cu)H.p(this, ix, O[c<"g">(31476, 3524231618148779679L ^ var1)]);
   }

   private final Condition U1(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 97456456094703L;
      return (nl)p.p(this, ix, O[c<"g">(7553, 2079609242777414906L ^ var1)]);
   }

   private final ActionPayload d(char var1, long var2) {
      long ix = ((long)var1 << 48 | var2 << 16 >>> 16) ^ ab;
      long jx = ix ^ 87924606708879L;
      return (g6)o.p(this, jx, O[c<"g">(30457, 5285595201407777011L ^ ix)]);
   }

   private final void I(long var1, g6 var3) {
      var1 = ab ^ var1;
      long ix = var1 ^ 78527494042904L;
      o.E(this, ix, O[c<"g">(30457, 5285587110045983976L ^ var1)], var3);
   }

   private final String n(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 86945210073867L;
      return (String)xK.p(this, ix, O[c<"g">(3275, 973002568592141677L ^ var1)]);
   }

   private final void a(long var1, String var3) {
      var1 = ab ^ var1;
      long ix = var1 ^ 41602693634514L;
      xK.E(this, ix, O[c<"g">(3275, 972979123628012088L ^ var1)], var3);
   }

   private final String Um(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 108154039043753L;
      return (String)s.p(this, ix, O[c<"g">(13416, 777885011651072065L ^ var1)]);
   }

   private final void X(short var1, short var2, String var3, int var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ ab;
      long jx = ix ^ 11845426009785L;
      s.E(this, jx, O[c<"g">(13416, 777965927814333917L ^ ix)], var3);
   }

   private final String h(int var1, int var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 102898563731948L;
      return (String)X.p(this, jx, O[c<"g">(20021, 4474918200612797765L ^ ix)]);
   }

   private final void M(long var1, String var3) {
      var1 = ab ^ var1;
      long ix = var1 ^ 20265515351641L;
      X.E(this, ix, O[c<"g">(24801, 2435804475809921426L ^ var1)], var3);
   }

   private final String Ug(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 6847713646297L;
      return (String)v.p(this, ix, O[c<"g">(9807, 3132575027670291002L ^ var1)]);
   }

   private final void t(int var1, String var2, short var3, int var4) {
      long ix = ((long)var1 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ ab;
      long jx = ix ^ 136983154600113L;
      v.E(this, jx, O[c<"g">(1241, 2076491818141895509L ^ ix)], var2);
   }

   private final String H(long var1, int var3) {
      long ix = (var1 << 32 | (long)var3 << 32 >>> 32) ^ ab;
      long jx = ix ^ 12827848242730L;
      return (String)V.p(this, jx, O[c<"g">(915, 2887568155994511156L ^ ix)]);
   }

   private final void C(String var1, int var2, char var3, char var4) {
      long ix = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ ab;
      long jx = ix ^ 23265747443791L;
      V.E(this, jx, O[c<"g">(915, 2887577303747216605L ^ ix)], var1);
   }

   private final String V(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 100829213119929L;
      return (String)G.p(this, ix, O[c<"g">(5274, 7371470161351566224L ^ var1)]);
   }

   private final void h(String var1, long var2) {
      var2 = ab ^ var2;
      long ix = var2 ^ 62161519017993L;
      G.E(this, ix, O[c<"g">(5274, 7371489904946803628L ^ var2)], var1);
   }

   private final String U3(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 16387645125306L;
      return (String)I.p(this, ix, O[c<"g">(23374, 2668234485019003753L ^ var1)]);
   }

   private final void w(long var1, String var3) {
      var1 = ab ^ var1;
      long ix = var1 ^ 84034034089855L;
      I.E(this, ix, O[c<"g">(23374, 2668148147373638432L ^ var1)], var3);
   }

   private final String r(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 80529478189911L;
      return (String)a.p(this, ix, O[c<"g">(8929, 3632431972243407700L ^ var1)]);
   }

   private final void N(long var1, String var3) {
      var1 = ab ^ var1;
      long ix = var1 ^ 44501118401081L;
      a.E(this, ix, O[c<"g">(8929, 3632309052147204022L ^ var1)], var3);
   }

   private final String UH(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 37890120592333L;
      return (String)Y.p(this, ix, O[c<"g">(31884, 206726804786410947L ^ var1)]);
   }

   private final void j(short var1, int var2, int var3, String var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 128716902617126L;
      Y.E(this, jx, O[c<"g">(70, 6735444479460980598L ^ ix)], var4);
   }

   private final boolean Uv(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 9185684455402L;
      return (Boolean)B.p(this, ix, O[c<"g">(28418, 8495583388211294817L ^ var1)]);
   }

   private final boolean N(char var1, int var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 29038728613247L;
      return (Boolean)xy.p(this, jx, O[c<"g">(7763, 4776280173676114324L ^ ix)]);
   }

   private final boolean Us(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 97928512962917L;
      return (Boolean)L.p(this, ix, O[c<"g">(28602, 3234370331542703166L ^ var1)]);
   }

   private final dc UF(short var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 13168708311445L;
      return (dc)J.p(this, jx, O[c<"g">(17456, 983440992722140966L ^ ix)]);
   }

   private final v6 y(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 113634100291865L;
      return (v6)M.p(this, ix, O[c<"g">(2465, 5512150604922323464L ^ var1)]);
   }

   private final boolean q(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 7856763798961L;
      return (Boolean)xf.p(this, ix, O[c<"g">(18022, 2129594971903713652L ^ var1)]);
   }

   private final boolean U8(int var1, int var2, byte var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ ab;
      long jx = ix ^ 131315090777402L;
      return (Boolean)C.p(this, jx, O[c<"g">(7446, 7375200500768627352L ^ ix)]);
   }

   private final boolean a(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 33728985116434L;
      return (Boolean)j.p(this, ix, O[c<"g">(23045, 7765861545939916733L ^ var1)]);
   }

   private final Condition T(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 18672369731836L;
      return (nl)y.p(this, ix, O[c<"g">(8110, 3926870531326621131L ^ var1)]);
   }

   private final boolean i(int var1, char var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 111761038813154L;
      return (Boolean)P.p(this, jx, O[c<"g">(26665, 6876780918167170404L ^ ix)]);
   }

   private final boolean w(int var1, long var2) {
      long ix = ((long)var1 << 32 | var2 << 32 >>> 32) ^ ab;
      long jx = ix ^ 87436082067651L;
      return (Boolean)w.p(this, jx, O[c<"g">(26059, 8739707820813877182L ^ ix)]);
   }

   private final boolean S(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 115718131389337L;
      return (Boolean)d.p(this, ix, O[c<"g">(14201, 2500939618148746870L ^ var1)]);
   }

   private final boolean J(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 140084246708367L;
      return (Boolean)u.p(this, ix, O[c<"g">(9494, 1129468143030961926L ^ var1)]);
   }

   private final boolean UD(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 69723152001847L;
      return (Boolean)D.p(this, ix, O[c<"g">(19128, 5596821443920937757L ^ var1)]);
   }

   public final int Uo() {
      return xF;
   }

   public final void d(int var1) {
      xF = var1;
   }

   @Flow
   private final void d(Render2DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   @Flow
   private final void q(PostTasksProcessEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   @Flow
   private final void H(PostSyncEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   @Flow
   private final void y(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   @Flow
   private final void j(UpdateSelectedSlotEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   @Flow
   private final void f(ClickSlotEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   @Flow
   private final void i(HotBarRenderEventPre param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   @Flow
   private final void U(HotBarRenderEventPost param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private final void t(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private final void W(int param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private final int U(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private final y5 B(long param1, y5 param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private final y5 J(long param1, Item param3, boolean param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private final float b(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private final boolean f(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private final float s(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 102903595765931L;
      return lz.l(ix).getHealth() + lz.l(ix).getAbsorptionAmount();
   }

   private final int W(int var1, int var2) {
      return (var1 % var2 + var2) % var2;
   }

   private final List Ur(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private static final boolean Q() {
      long ix = ab ^ 44223269313357L;
      long jx = ix ^ 15657597947759L;

      try {
         if (r.C(jx) == n2.OFF) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 7619594677113609133L, ix);
      }

      return false;
   }

   private static final boolean M() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private static final boolean c() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private static final boolean UO() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private static final boolean v() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private static final boolean Y() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private static final boolean UE() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private static final boolean UK() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private static final boolean UV() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private static final boolean O() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private static final boolean m() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private static final boolean UY() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private static final boolean k() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private static final boolean Uh() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private static final boolean X() {
      long ix = ab ^ 133190477783580L;
      long jx = ix ^ 60287908236306L;
      return r.Uv(jx);
   }

   private static final boolean A() {
      long ix = ab ^ 92256009367305L;
      long i1 = ix ^ 34903785138040L;
      int jx = (int)((ix ^ 34903785138040L) >>> 48);
      int k = (int)((ix ^ 34903785138040L) << 16 >>> 32);
      int l = (int)(i1 << 48 >>> 48);

      try {
         if (r.UF((short)jx, k, (short)l) != dc.OFF) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -2451568786349166615L, ix);
      }

      return false;
   }

   private static final boolean I() {
      long ix = ab ^ 135082806996164L;
      long jx = ix ^ 102110488934630L;

      try {
         if (r.C(jx) == n2.GAPPLE) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -7046042012857160668L, ix);
      }

      return false;
   }

   private static final boolean d(ItemStack param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/InventoryHUD.txt]
   }

   private static final boolean I(ItemStack var0, ItemStack var1) {
      long ix = ab ^ 35176674371234L;
      Intrinsics.checkNotNullParameter(var1, b<"d">(13084, 8447376510143435379L ^ ix));
      return Intrinsics.areEqual(var1, var0);
   }

   private static final boolean C(ItemStack var0, ItemStack var1) {
      long ix = ab ^ 97830610849995L;
      Intrinsics.checkNotNullParameter(var1, b<"d">(13084, 8447445761086776346L ^ ix));
      Item item = var1.getItem();
      Intrinsics.checkNotNull(var0);
      return Intrinsics.areEqual(item, var0.getItem());
   }

   static {
      long l2 = ab ^ 82280147512413L;
      long i9 = l2 ^ 94659472427289L;
      int i3 = (int)((l2 ^ 94659472427289L) >>> 32);
      int j3 = (int)((l2 ^ 94659472427289L) << 32 >>> 48);
      int k3 = (int)(i9 << 48 >>> 48);
      long l3 = l2 ^ 56723917188709L;
      long i4 = l2 ^ 22321892216227L;
      i9 = l2 ^ 134964086301164L;
      int j4 = (int)((l2 ^ 134964086301164L) >>> 32);
      int k4 = (int)((l2 ^ 134964086301164L) << 32 >>> 56);
      int l4 = (int)(i9 << 40 >>> 40);
      long i5 = l2 ^ 114034946383134L;
      long j5 = l2 ^ 107689645456319L;
      long k5 = l2 ^ 106581537354182L;
      long l5 = l2 ^ 17824825054867L;
      long i6 = l2 ^ 38190881672446L;
      long j6 = l2 ^ 41027053517657L;
      i9 = l2 ^ 69957655070779L;
      int k6 = (int)((l2 ^ 69957655070779L) >>> 48);
      int l6 = (int)((l2 ^ 69957655070779L) << 16 >>> 32);
      int i7 = (int)(i9 << 48 >>> 48);
      long j7 = l2 ^ 32446602278213L;
      Module[] a_7 = new Module[3];
      xm.a<"m">(a_7, -7030707460840174687L, l2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i2 = 1; i2 < 8; i2++) {
         abyte5[i2] = (byte)(l2 << i2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[163];
      int j2 = 0;
      String s2 = "<encrypted string table #2 — raw/blobs/InventoryHUD/2.txt>";
      int k2 = 22850 /* encrypted table #0, raw/blobs/InventoryHUD/0.txt */;
      char c0 = 16;
      int k7 = -1;

      label81:
      while (true) {
         String s3 = s2.substring(++k7, k7 + c0);
         byte b2 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = b(abyte4).intern();
            switch (b2) {
               case 0:
                  astring[j2++] = s4;
                  if ((k7 += c0) >= k2) {
                     fb = astring;
                     gb = new String[163];
                     nb = new HashMap(13);
                     Cipher cipher1;
                     Cipher cipher4 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(l2 << i1 * 8 >>> 56);
                     }

                     cipher4.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[71];
                     int j1 = 0;
                     String s1 = "<encrypted string table #3 — raw/blobs/InventoryHUD/3.txt>";
                     int k1 = 2408 /* encrypted table #1, raw/blobs/InventoryHUD/1.txt */;
                     byte b1 = 0;

                     label63:
                     while (true) {
                        byte b3 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(b3, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        int l7 = j1++;
                        long j8 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b7 = -1;

                        while (true) {
                           long l1 = j8;
                           byte[] abyte3 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(l1 >>> 56),
                                 (byte)(l1 >>> 48),
                                 (byte)(l1 >>> 40),
                                 (byte)(l1 >>> 32),
                                 (byte)(l1 >>> 24),
                                 (byte)(l1 >>> 16),
                                 (byte)(l1 >>> 8),
                                 (byte)l1
                              }
                           );
                           long l8 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b7) {
                              case 0:
                                 along2[l7] = l8;
                                 if (b1 >= k1) {
                                    lb = along1;
                                    mb = new Integer[71];
                                    qb = new HashMap(13);
                                    Cipher cipher;
                                    Cipher cipher5 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte5[ix] = (byte)(l2 << ix * 8 >>> 56);
                                    }

                                    cipher5.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                                    long[] along = new long[4];
                                    int jx = 0;
                                    String sx = "\u00b2Z\u0083Z\u0016\u00d5n9?\u00e6F\u00ef\u00efO{\u00e9";
                                    int k = "\u00b2Z\u0083Z\u0016\u00d5n9?\u00e6F\u00ef\u00efO{\u00e9".length();
                                    byte b0 = 0;

                                    label47:
                                    while (true) {
                                       byte b5 = b0;
                                       b0 += 8;
                                       byte[] abyte = sx.substring(b5, b0).getBytes("ISO-8859-1");
                                       long[] along3 = along;
                                       int i8 = jx++;
                                       long k8 = (abyte[0] & 255L) << 56
                                          | (abyte[1] & 255L) << 48
                                          | (abyte[2] & 255L) << 40
                                          | (abyte[3] & 255L) << 32
                                          | (abyte[4] & 255L) << 24
                                          | (abyte[5] & 255L) << 16
                                          | (abyte[6] & 255L) << 8
                                          | abyte[7] & 255L;
                                       byte b8 = -1;

                                       while (true) {
                                          long l = k8;
                                          byte[] abyte1 = cipher.doFinal(
                                             new byte[]{
                                                (byte)(l >>> 56),
                                                (byte)(l >>> 48),
                                                (byte)(l >>> 40),
                                                (byte)(l >>> 32),
                                                (byte)(l >>> 24),
                                                (byte)(l >>> 16),
                                                (byte)(l >>> 8),
                                                (byte)l
                                             }
                                          );
                                          l8 = (abyte1[0] & 255L) << 56
                                             | (abyte1[1] & 255L) << 48
                                             | (abyte1[2] & 255L) << 40
                                             | (abyte1[3] & 255L) << 32
                                             | (abyte1[4] & 255L) << 24
                                             | (abyte1[5] & 255L) << 16
                                             | (abyte1[6] & 255L) << 8
                                             | abyte1[7] & 255L;
                                          switch (b8) {
                                             case 0:
                                                along3[i8] = l8;
                                                if (b0 >= k) {
                                                   ob = along;
                                                   pb = new Long[4];
                                                   KProperty[] akproperty = new KProperty[c<"g">(12898, 3867432184083619510L ^ l2)];
                                                   akproperty[0] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(4954, 4492960503662442526L ^ l2), b<"d">(230, 8373646474151521242L ^ l2), 0
                                                   );
                                                   i9 = 6669817512647163795L ^ l2;
                                                   akproperty[1] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(9788, 3017404415650942284L ^ l2), b<"d">(22030, 341570973280877961L ^ l2), 0
                                                   );
                                                   akproperty[2] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(9347, 1848113487186710479L ^ l2), b<"d">(23738, 1138758840800065463L ^ l2), 0
                                                   );
                                                   akproperty[3] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(8881, 7653927302663653844L ^ l2), b<"d">(13847, 4776395055645089033L ^ l2), 0
                                                   );
                                                   akproperty[4] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(21431, 614466124709247123L ^ l2), b<"d">(13041, 157017472724392426L ^ l2), 0
                                                   );
                                                   akproperty[5] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(32742, 1757433282102891657L ^ l2), b<"d">(21491, 7950365266617677921L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(4008, 5388868664661156683L ^ l2)] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(15891, 8498092416586962317L ^ l2), b<"d">(16588, 5112278467076074440L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(7276, 4990480130760585356L ^ l2)] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(30392, 5551593887460892138L ^ l2), b<"d">(10810, 4996021456025796928L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(22455, 1162625500426533709L ^ l2)] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(18337, 197031070192446521L ^ l2), b<"d">(9496, 6877356351602118220L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(30457, 5285581993203456573L ^ l2)] = new MutablePropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(30841, 5884321272194962256L ^ l2), b<"d">(8764, 595346469986716077L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(14776, 400397815145764189L ^ l2)] = new MutablePropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(27545, 4811286246814056691L ^ l2), b<"d">(22911, 4187980217679819371L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(19311, 2049517849687025542L ^ l2)] = new MutablePropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(9876, 256086422563114396L ^ l2), b<"d">(8204, 1193744292615244634L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(20021, 4474911186330968808L ^ l2)] = new MutablePropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(25008, 2534463664745286302L ^ l2), b<"d">(16599, 3327015702543117302L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(9807, 3132659996870412962L ^ l2)] = new MutablePropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(30488, 6935887547517410412L ^ l2), b<"d">(14319, 8823449942622002373L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(915, 2887629418439749471L ^ l2)] = new MutablePropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(11784, 2263561416786527614L ^ l2), b<"d">(30640, 5273886998156975355L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(12881, 6026936828266454701L ^ l2)] = new MutablePropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(24113, 7170086066404865394L ^ l2), b<"d">(22510, 5116391312663264445L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(7034, 95293925817006007L ^ l2)] = new MutablePropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(13338, 984122357158338338L ^ l2), b<"d">(18547, 6997326019480364014L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(4360, 5089373209105513928L ^ l2)] = new MutablePropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(7585, 2166916724677473833L ^ l2), b<"d">(27903, 4316568343859693424L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(70, 6735463932384423069L ^ l2)] = new MutablePropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(25326, 5017037296107784660L ^ l2), b<"d">(21450, 5565078322634635459L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(1017, 5973222184478453506L ^ l2)] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(29360, 8335375883703622100L ^ l2), b<"d">(15687, 7236444943693829658L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(25278, 6965599840983797329L ^ l2)] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(9325, 4769823870938926943L ^ l2), b<"d">(18871, 2696889687014777499L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(20449, 1776737024078471975L ^ l2)] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(32767, 7851872553737000037L ^ l2), b<"d">(26083, 891344681349385871L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(1738, 7105399197522897452L ^ l2)] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(31485, 6166698489528095100L ^ l2), b<"d">(6235, 1804207104527168276L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(23663, 7636709286614790289L ^ l2)] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(27586, 837555000513462461L ^ l2), b<"d">(20843, 4713365149217045022L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(15288, 6854821419714516805L ^ l2)] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(1337, 3022280726395186801L ^ l2), b<"d">(1551, 1687873889349332303L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(4477, 1389297501133323662L ^ l2)] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(15491, 8816415212291806997L ^ l2), b<"d">(9074, 8453710857523841239L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(17164, 199627041733046217L ^ l2)] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(26148, 7962099465105706266L ^ l2), b<"d">(4589, 4029413523810318945L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(8947, 8735462261643906641L ^ l2)] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(21676, 5065534859303436245L ^ l2), b<"d">(31987, 2160253472116873168L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(7141, 70583114846779183L ^ l2)] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(28370, 4467084763274806748L ^ l2), b<"d">(7331, 6029921139503003534L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(13376, 2702315571709647073L ^ l2)] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(22964, 5294789885019304682L ^ l2), b<"d">(13273, 2036395247362398404L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(811, 2489030324929048531L ^ l2)] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(2977, 3122551494784671964L ^ l2), b<"d">(15855, 2105795772906952435L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(18726, 2229170825534170499L ^ l2)] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(7251, 7740244886450534217L ^ l2), b<"d">(17029, 24703464686987548L ^ l2), 0
                                                   );
                                                   akproperty[c<"g">(17685, 5102242963871164851L ^ l2)] = new PropertyReference1Impl(
                                                      InventoryHUD.class, b<"d">(1369, 7265034485550575202L ^ l2), b<"d">(22310, 1338170871790058559L ^ l2), 0
                                                   );
                                                   O = akproperty;
                                                   r = new InventoryHUD(l5);
                                                   h = SettingFactory.i(
                                                      r,
                                                      i5,
                                                      b<"d">(148, 7039214004458515367L ^ l2),
                                                      0,
                                                      new IntRange(0, c<"g">(3275, 973006557713866791L ^ l2)),
                                                      null,
                                                      null,
                                                      c<"g">(18022, 2129502851181144708L ^ l2),
                                                      null
                                                   );
                                                   Z = SettingFactory.H(
                                                      r,
                                                      b<"d">(15960, 1500950589005321519L ^ l2),
                                                      16.0F,
                                                      RangesKt.rangeTo(0.0F, 36.0F),
                                                      null,
                                                      null,
                                                      c<"g">(18022, 2129502851181144708L ^ l2),
                                                      null,
                                                      j5
                                                   );
                                                   S = SettingFactory.H(
                                                      r,
                                                      b<"d">(26810, 4620605486947238808L ^ l2),
                                                      16.0F,
                                                      RangesKt.rangeTo(0.0F, 36.0F),
                                                      null,
                                                      null,
                                                      c<"g">(18022, 2129502851181144708L ^ l2),
                                                      null,
                                                      j5
                                                   );
                                                   T = SettingFactory.r(
                                                      r,
                                                      b<"d">(27254, 7910402643955810602L ^ l2),
                                                      false,
                                                      null,
                                                      null,
                                                      c<"g">(20021, 4474911186330968808L ^ l2),
                                                      k5,
                                                      null
                                                   );
                                                   xO = SettingFactory.P(
                                                      r,
                                                      b<"d">(6387, 8615860690953630575L ^ l2),
                                                      n2.OFF,
                                                      i4,
                                                      null,
                                                      null,
                                                      c<"g">(20021, 4474911186330968808L ^ l2),
                                                      null
                                                   );
                                                   W = SettingFactory.r(r, b<"d">(32206, 5860126893658248768L ^ l2), false, null, InventoryHUD::Q, 4, k5, null);
                                                   F = SettingFactory.B(
                                                      i3,
                                                      r,
                                                      b<"d">(29093, 2233797001164626470L ^ l2),
                                                      new Keybind(0, l3, false, false, c<"g">(7276, 4990480130760585356L ^ l2), null),
                                                      (char)j3,
                                                      null,
                                                      InventoryHUD::M,
                                                      4,
                                                      (short)k3,
                                                      null
                                                   );
                                                   H = SettingFactory.P(r, b<"d">(31247, 176112725559939336L ^ l2), cu.GAPPLE_SHIELD, i4, null, InventoryHUD::c, 4, null);
                                                   p = SettingFactory.f(r, b<"d">(17606, 2491301030315044792L ^ l2), null, InventoryHUD::UO, 2, i6, null);
                                                   o = SettingFactory.o(
                                                      r,
                                                      b<"d">(23782, 6796374680822036391L ^ l2),
                                                      new ActionPayload(b<"d">(31252, 2109349265865543954L ^ l2), j6),
                                                      j4,
                                                      (byte)k4,
                                                      null,
                                                      InventoryHUD::v,
                                                      4,
                                                      null,
                                                      l4
                                                   );
                                                   xK = SettingFactory.r(r, (char)k6, b<"d">(8426, 6480007212798233541L ^ l2), "", l6, null, InventoryHUD::Y, 4, null, (short)i7);
                                                   s = SettingFactory.r(r, (char)k6, b<"d">(18919, 199675197293372063L ^ l2), "", l6, null, InventoryHUD::UE, 4, null, (short)i7);
                                                   X = SettingFactory.r(r, (char)k6, b<"d">(9296, 9100215939436695387L ^ l2), "", l6, null, InventoryHUD::UK, 4, null, (short)i7);
                                                   v = SettingFactory.r(r, (char)k6, b<"d">(21152, 679226032319117745L ^ l2), "", l6, null, InventoryHUD::UV, 4, null, (short)i7);
                                                   V = SettingFactory.r(r, (char)k6, b<"d">(15280, 4100496235294937264L ^ l2), "", l6, null, InventoryHUD::O, 4, null, (short)i7);
                                                   G = SettingFactory.r(r, (char)k6, b<"d">(3292, 2772222294812190668L ^ l2), "", l6, null, InventoryHUD::m, 4, null, (short)i7);
                                                   I = SettingFactory.r(r, (char)k6, b<"d">(6935, 7161620354904649859L ^ l2), "", l6, null, InventoryHUD::UY, 4, null, (short)i7);
                                                   a = SettingFactory.r(r, (char)k6, b<"d">(29715, 3845441707492843348L ^ l2), "", l6, null, InventoryHUD::k, 4, null, (short)i7);
                                                   Y = SettingFactory.r(r, (char)k6, b<"d">(16074, 1807574610077668825L ^ l2), "", l6, null, InventoryHUD::Uh, 4, null, (short)i7);
                                                   B = SettingFactory.r(
                                                      r,
                                                      b<"d">(13773, 7730278092464512702L ^ l2),
                                                      false,
                                                      null,
                                                      null,
                                                      c<"g">(20021, 4474911186330968808L ^ l2),
                                                      k5,
                                                      null
                                                   );
                                                   xy = SettingFactory.r(r, b<"d">(4940, 3270887025176541262L ^ l2), false, null, InventoryHUD::X, 4, k5, null);
                                                   L = SettingFactory.r(
                                                      r,
                                                      b<"d">(10207, 5532035182675512558L ^ l2),
                                                      false,
                                                      null,
                                                      null,
                                                      c<"g">(20021, 4474911186330968808L ^ l2),
                                                      k5,
                                                      null
                                                   );
                                                   J = SettingFactory.P(
                                                      r,
                                                      b<"d">(3890, 195468965600617528L ^ l2),
                                                      dc.OFF,
                                                      i4,
                                                      null,
                                                      null,
                                                      c<"g">(20021, 4474911186330968808L ^ l2),
                                                      null
                                                   );
                                                   M = SettingFactory.P(r, b<"d">(23040, 2667847126262067623L ^ l2), v6.ENCHANTED, i4, null, InventoryHUD::A, 4, null);
                                                   xf = SettingFactory.r(r, b<"d">(26571, 1864926333929622607L ^ l2), true, null, InventoryHUD::I, 4, k5, null);
                                                   C = SettingFactory.r(
                                                      r,
                                                      b<"d">(9440, 6614277755989380969L ^ l2),
                                                      true,
                                                      null,
                                                      null,
                                                      c<"g">(20021, 4474911186330968808L ^ l2),
                                                      k5,
                                                      null
                                                   );
                                                   j = SettingFactory.r(
                                                      r,
                                                      b<"d">(6730, 5977893732767232349L ^ l2),
                                                      true,
                                                      null,
                                                      null,
                                                      c<"g">(20021, 4474911186330968808L ^ l2),
                                                      k5,
                                                      null
                                                   );
                                                   y = SettingFactory.f(r, b<"d">(17708, 5503900694700076642L ^ l2), ConditionMode.BOOLS, null, 4, i6, null);
                                                   P = SettingFactory.r(
                                                      r,
                                                      b<"d">(5886, 2773041196459687355L ^ l2),
                                                      false,
                                                      r.T(j7),
                                                      null,
                                                      c<"g">(22455, 1162625500426533709L ^ l2),
                                                      k5,
                                                      null
                                                   );
                                                   w = SettingFactory.r(
                                                      r,
                                                      b<"d">(17167, 5573769945224128551L ^ l2),
                                                      true,
                                                      r.T(j7),
                                                      null,
                                                      c<"g">(22455, 1162625500426533709L ^ l2),
                                                      k5,
                                                      null
                                                   );
                                                   d = SettingFactory.r(
                                                      r,
                                                      b<"d">(14672, 5504152395722838736L ^ l2),
                                                      true,
                                                      r.T(j7),
                                                      null,
                                                      c<"g">(22455, 1162625500426533709L ^ l2),
                                                      k5,
                                                      null
                                                   );
                                                   u = SettingFactory.r(
                                                      r,
                                                      b<"d">(9872, 6294014061351226645L ^ l2),
                                                      true,
                                                      r.T(j7),
                                                      null,
                                                      c<"g">(22455, 1162625500426533709L ^ l2),
                                                      k5,
                                                      null
                                                   );
                                                   D = SettingFactory.r(
                                                      r,
                                                      b<"d">(19271, 7019346345704136789L ^ l2),
                                                      true,
                                                      r.T(j7),
                                                      null,
                                                      c<"g">(22455, 1162625500426533709L ^ l2),
                                                      k5,
                                                      null
                                                   );
                                                   Identifier identifier = Identifier.withDefaultNamespace(b<"d">(19643, 4491552971252705250L ^ l2));
                                                   Intrinsics.checkNotNullExpressionValue(identifier, b<"d">(3660, 2398857206014240211L ^ l2));
                                                   c = identifier;
                                                   Identifier identifier1 = Identifier.withDefaultNamespace(b<"d">(14177, 2098590712839330900L ^ l2));
                                                   Intrinsics.checkNotNullExpressionValue(identifier1, b<"d">(14760, 8845800659154784957L ^ l2));
                                                   x2 = identifier1;
                                                   ItemStack itemstack = ItemStack.EMPTY;
                                                   Intrinsics.checkNotNullExpressionValue(ItemStack.EMPTY, b<"d">(13359, 6900836931188317962L ^ l2));
                                                   q = itemstack;
                                                   t = new AtomicBoolean(false);
                                                   xB = new ii();
                                                   Q = e<"k">(18722, i9);
                                                   return;
                                                }
                                                break;
                                             default:
                                                along3[i8] = l8;
                                                if (b0 < k) {
                                                   continue label47;
                                                }

                                                sx = "\u00a7\u0098\u008ct\u00a22|\u0086\u001d\u00c8XPyD\u00c9\u00d8";
                                                k = "\u00a7\u0098\u008ct\u00a22|\u0086\u001d\u00c8XPyD\u00c9\u00d8".length();
                                                b0 = 0;
                                          }

                                          byte b6 = b0;
                                          b0 += 8;
                                          abyte = sx.substring(b6, b0).getBytes("ISO-8859-1");
                                          along3 = along;
                                          i8 = jx++;
                                          k8 = (abyte[0] & 255L) << 56
                                             | (abyte[1] & 255L) << 48
                                             | (abyte[2] & 255L) << 40
                                             | (abyte[3] & 255L) << 32
                                             | (abyte[4] & 255L) << 24
                                             | (abyte[5] & 255L) << 16
                                             | (abyte[6] & 255L) << 8
                                             | abyte[7] & 255L;
                                          b8 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 along2[l7] = l8;
                                 if (b1 < k1) {
                                    continue label63;
                                 }

                                 s1 = "Q\u00f4K\u00d18\u0018\u0001\u00f2\u00cf\u00c3\u00a4j\u00ee\u00afr\u00f7";
                                 k1 = "Q\u00f4K\u00d18\u0018\u0001\u00f2\u00cf\u00c3\u00a4j\u00ee\u00afr\u00f7".length();
                                 b1 = 0;
                           }

                           byte b4 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b4, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           l7 = j1++;
                           j8 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           b7 = 0;
                        }
                     }
                  }

                  c0 = s2.charAt(k7);
                  break;
               default:
                  astring[j2++] = s4;
                  if ((k7 += c0) < k2) {
                     c0 = s2.charAt(k7);
                     continue label81;
                  }

                  s2 = "\u00e9Q\u00ffN\u00a8fW\u00faA\u00ae\u009f\u00f5q\u000e\u00fbu\u0018\u00d7\u0005~=\u00df\u00ad\u001b\u00db\u00b8M\u00a0,w[\u00f8\u0094\u00c1\u00f2>@\u00e1\u00f9\u000er";
                  k2 = "\u00e9Q\u00ffN\u00a8fW\u00faA\u00ae\u009f\u00f5q\u000e\u00fbu\u0018\u00d7\u0005~=\u00df\u00ad\u001b\u00db\u00b8M\u00a0,w[\u00f8\u0094\u00c1\u00f2>@\u00e1\u00f9\u000er"
                     .length();
                  c0 = 16;
                  k7 = -1;
            }

            s3 = s2.substring(++k7, k7 + c0);
            b2 = 0;
         }
      }
   }

   public static void Z(Module[] var0) {
      R = var0;
   }

   public static Module[] x() {
      return R;
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < jx - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 29856;
      if (gb[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])hb.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               hb.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/j3", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = fb[ix].getBytes("ISO-8859-1");
         gb[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return gb[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String sx = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/j3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 13126;
      if (mb[ix] == null) {
         byte[] abyte = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long jx = lb[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])nb.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               nb.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/j3", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         mb[ix] = k;
      }

      return mb[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = c(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/j3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static long e(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 10517;
      if (pb[ix] == null) {
         byte[] abyte = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long jx = ob[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])qb.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               qb.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/j3", exception);
         }

         long k = (abyte2[0] & 255L) << 56
            | (abyte2[1] & 255L) << 48
            | (abyte2[2] & 255L) << 40
            | (abyte2[3] & 255L) << 32
            | (abyte2[4] & 255L) << 24
            | (abyte2[5] & 255L) << 16
            | (abyte2[6] & 255L) << 8
            | abyte2[7] & 255L;
         pb[ix] = k;
      }

      return pb[ix];
   }

   private static long e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      long k = e(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(long.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/j3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
