package su.catlean.module.render;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.CrystalRenderEvent;
import su.catlean.event.events.render.CrystalYOffsetEvent;
import su.catlean.event.events.render.FrameBufferEvent;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.event.events.render.SetCrystalScaleEvent;
import su.catlean.event.events.world.CrystalCreateEvent;
import su.catlean.model.t;
import su.catlean.module.Module;
import su.catlean.render.fn;

public final class CrystalRender extends Module {
   @NotNull
   public static final CrystalRender H;
   static final KProperty[] v;
   @NotNull
   private static final GroupSetting r;
   @NotNull
   private static final BoolSetting B;
   @NotNull
   private static final BoolSetting q;
   @NotNull
   private static final BoolSetting s;
   @NotNull
   private static final BoolSetting o;
   @NotNull
   private static final EnumSetting O;
   @NotNull
   private static final EnumSetting d;
   @NotNull
   private static final ColorSetting V;
   @NotNull
   private static final ColorSetting c;
   @NotNull
   private static final ColorSetting G;
   @NotNull
   private static final BoolSetting e;
   @NotNull
   private static final BoolSetting Y;
   @NotNull
   private static final FloatSetting Z;
   @NotNull
   private static final FloatSetting w;
   @NotNull
   private static final FloatSetting g;
   @NotNull
   private static final FloatSetting L;
   @NotNull
   private static final FloatSetting h;
   @NotNull
   private static final ColorSetting T;
   @NotNull
   private static final EnumSetting N;
   @NotNull
   private static final IntSetting U;
   @NotNull
   private static final FloatSetting D;
   @NotNull
   private static final FloatSetting p;
   @NotNull
   private static final FloatSetting u;
   @NotNull
   private static final FloatSetting F;
   @NotNull
   private static final FloatSetting I;
   @NotNull
   private static final IntSetting y;
   @NotNull
   private static final IntSetting Q;
   @NotNull
   private static final BoolSetting R;
   @NotNull
   private static final FloatSetting a;
   @NotNull
   private static final BoolSetting J;
   @NotNull
   private static final FloatSetting P;
   @NotNull
   private static final FloatSetting S;
   @NotNull
   private static final fn C;
   private static final long i = xf.a(-6353971683463845582L, 2906298757450309203L, MethodHandles.lookup().lookupClass()).a(227999400159971L);
   private static final String[] j;
   private static final String[] n;
   private static final Map t = new HashMap(13);
   private static final long[] M;
   private static final Integer[] W;
   private static final Map X;

   private CrystalRender(long var1, short var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ i;
      long jx = ix ^ 109780387507076L;
      super(b<"v">(7472, 3807749009389486190L ^ ix), SubCategories.M(), null, jx, 4, null);
   }

   private final Condition o6(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 56953125041177L;
      return (nl)r.p(this, ix, v[0]);
   }

   private final boolean o0(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 16670299083358L;
      return (Boolean)B.p(this, ix, v[1]);
   }

   private final void P(long var1, boolean var3) {
      var1 = i ^ var1;
      long ix = var1 ^ 51946877087580L;
      B.E(this, ix, v[1], var3);
   }

   private final boolean M(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 87723789880297L;
      return (Boolean)q.p(this, ix, v[2]);
   }

   private final void W(char var1, boolean var2, char var3, int var4) {
      long ix = ((long)var1 << 48 | (long)var3 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ i;
      long jx = ix ^ 116427131294783L;
      q.E(this, jx, v[2], var2);
   }

   private final boolean h(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 140231083662779L;
      return (Boolean)s.p(this, ix, v[3]);
   }

   private final void V(boolean var1, long var2) {
      var2 = i ^ var2;
      long ix = var2 ^ 45901534245813L;
      s.E(this, ix, v[3], var1);
   }

   private final boolean s(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 16852747125646L;
      return (Boolean)o.p(this, ix, v[4]);
   }

   private final void l(boolean var1, long var2) {
      var2 = i ^ var2;
      long ix = var2 ^ 102453504471505L;
      o.E(this, ix, v[4], var1);
   }

   private final c2 k(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 21793871097967L;
      return (c2)O.p(this, ix, v[5]);
   }

   private final kl oV(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 95143877046212L;
      return (kl)d.p(this, ix, v[c<"h">(17102, 1030121177909362144L ^ var1)]);
   }

   private final Color o2(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 9346378257685L;
      return (Color)V.p(this, ix, v[c<"h">(22220, 8893981903886406460L ^ var1)]);
   }

   private final Color b(int var1, int var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ i;
      long jx = ix ^ 34567207618855L;
      return (Color)c.p(this, jx, v[c<"h">(31716, 7238582578352005639L ^ ix)]);
   }

   private final Color oZ(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 92808970303148L;
      return (Color)G.p(this, ix, v[c<"h">(9716, 691516310959162284L ^ var1)]);
   }

   private final boolean O(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 46357696935982L;
      return (Boolean)e.p(this, ix, v[c<"h">(13083, 2317750060520053740L ^ var1)]);
   }

   private final void G(long var1, boolean var3) {
      var1 = i ^ var1;
      long ix = var1 ^ 131699059125041L;
      e.E(this, ix, v[c<"h">(31863, 7098109723883536931L ^ var1)], var3);
   }

   private final boolean T(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 30054721187201L;
      return (Boolean)Y.p(this, ix, v[c<"h">(23445, 6704812201852954337L ^ var1)]);
   }

   private final void F(boolean var1, long var2) {
      var2 = i ^ var2;
      long ix = var2 ^ 7635936965520L;
      Y.E(this, ix, v[c<"h">(23068, 384291049628908774L ^ var2)], var1);
   }

   private final float oR(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 83794192829061L;
      return ((Number)Z.p(this, ix, v[c<"h">(13361, 5764362109690408533L ^ var1)])).floatValue();
   }

   private final void g(long var1, float var3) {
      var1 = i ^ var1;
      long ix = var1 ^ 134776292836833L;
      Z.E(this, ix, v[c<"h">(8271, 6207415581580898550L ^ var1)], var3);
   }

   private final float x(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 112904224359440L;
      return ((Number)w.p(this, ix, v[c<"h">(27382, 4395765893963677238L ^ var1)])).floatValue();
   }

   private final void S(short var1, int var2, char var3, float var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ i;
      long jx = ix ^ 48164549409868L;
      w.E(this, jx, v[c<"h">(32568, 2887223644430620223L ^ ix)], var4);
   }

   private final float R(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 98741856530086L;
      return ((Number)g.p(this, ix, v[c<"h">(30995, 3570288217550178129L ^ var1)])).floatValue();
   }

   private final void K(float var1, long var2) {
      var2 = i ^ var2;
      long ix = var2 ^ 73289629735795L;
      g.E(this, ix, v[c<"h">(30995, 3570294994718717704L ^ var2)], var1);
   }

   private final float oz(short var1, short var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ i;
      long jx = ix ^ 111857115933826L;
      return ((Number)L.p(this, jx, v[c<"h">(11776, 8012870189435081338L ^ ix)])).floatValue();
   }

   private final void G(float var1, long var2) {
      var2 = i ^ var2;
      long ix = var2 ^ 82436728648307L;
      L.E(this, ix, v[c<"h">(11776, 8012836713989392647L ^ var2)], var1);
   }

   private final float A(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 71014075886930L;
      return ((Number)h.p(this, ix, v[c<"h">(25390, 7338689204596137632L ^ var1)])).floatValue();
   }

   private final void Z(long var1, float var3) {
      var1 = i ^ var1;
      long ix = var1 ^ 15503788707571L;
      h.E(this, ix, v[c<"h">(23588, 4306604195524953996L ^ var1)], var3);
   }

   private final Color q(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 28775495116305L;
      return (Color)T.p(this, ix, v[c<"h">(28993, 2159207031312680867L ^ var1)]);
   }

   private final d5 o1(char var1, char var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ i;
      long jx = ix ^ 99347478488953L;
      return (d5)N.p(this, jx, v[c<"h">(29124, 5431632110639089262L ^ ix)]);
   }

   private final void y(long var1, d5 var3) {
      var1 = i ^ var1;
      long ix = var1 ^ 60108057686222L;
      N.E(this, ix, v[c<"h">(18682, 3506753938302332240L ^ var1)], var3);
   }

   private final int r(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 9475893314787L;
      return ((Number)U.p(this, ix, v[c<"h">(28655, 6478084385121893371L ^ var1)])).intValue();
   }

   private final void e(int var1, long var2) {
      var2 = i ^ var2;
      long ix = var2 ^ 113804336254859L;
      U.E(this, ix, v[c<"h">(7060, 7883605436834201922L ^ var2)], var1);
   }

   private final float U(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 50220869541435L;
      return ((Number)D.p(this, ix, v[c<"h">(25048, 8934543282477264672L ^ var1)])).floatValue();
   }

   private final void c(float var1, long var2) {
      var2 = i ^ var2;
      long ix = var2 ^ 40652625809976L;
      D.E(this, ix, v[c<"h">(28857, 1235544432847124467L ^ var2)], var1);
   }

   private final float S(int var1, int var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ i;
      long jx = ix ^ 85451550074284L;
      return ((Number)p.p(this, jx, v[c<"h">(11110, 1447773648390544927L ^ ix)])).floatValue();
   }

   private final void W(float var1, short var2, int var3, short var4) {
      long ix = ((long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ i;
      long jx = ix ^ 123704153172133L;
      p.E(this, jx, v[c<"h">(8065, 5355123425770201687L ^ ix)], var1);
   }

   private final float os(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 19299083238958L;
      return ((Number)u.p(this, ix, v[c<"h">(32744, 5980508581363847449L ^ var1)])).floatValue();
   }

   private final void j(long var1, float var3) {
      var1 = i ^ var1;
      long ix = var1 ^ 8664825500560L;
      u.E(this, ix, v[c<"h">(23643, 2532028861798144645L ^ var1)], var3);
   }

   private final float H(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 112227826570504L;
      return ((Number)F.p(this, ix, v[c<"h">(11433, 7124438162147895679L ^ var1)])).floatValue();
   }

   private final void M(float var1, short var2, char var3, int var4) {
      long ix = ((long)var2 << 48 | (long)var3 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ i;
      long jx = ix ^ 64579005445038L;
      F.E(this, jx, v[c<"h">(14154, 384748651839476121L ^ ix)], var1);
   }

   private final float Q(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 59434291918712L;
      return ((Number)I.p(this, ix, v[c<"h">(26506, 4198237518319468601L ^ var1)])).floatValue();
   }

   private final void t(long var1, float var3) {
      var1 = i ^ var1;
      long ix = var1 ^ 37705132615640L;
      I.E(this, ix, v[c<"h">(9137, 2122384110773080371L ^ var1)], var3);
   }

   private final int w(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 32790690082355L;
      return ((Number)y.p(this, ix, v[c<"h">(29741, 6896050808854547171L ^ var1)])).intValue();
   }

   private final void N(long var1, int var3) {
      var1 = i ^ var1;
      long ix = var1 ^ 49295780200011L;
      y.E(this, ix, v[c<"h">(10566, 8878652408472437363L ^ var1)], var3);
   }

   private final int oH(char var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ i;
      long jx = ix ^ 3716322672074L;
      return ((Number)Q.p(this, jx, v[c<"h">(21045, 7104132577604157223L ^ ix)])).intValue();
   }

   private final void S(int var1, long var2) {
      var2 = i ^ var2;
      long ix = var2 ^ 40862922044879L;
      Q.E(this, ix, v[c<"h">(23237, 4778818181921225323L ^ var2)], var1);
   }

   public final boolean d(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 8035966221310L;
      return (Boolean)R.p(this, ix, v[c<"h">(8822, 8063026109327411521L ^ var1)]);
   }

   public final void u(boolean var1, long var2) {
      var2 = i ^ var2;
      long ix = var2 ^ 109026871249538L;
      R.E(this, ix, v[c<"h">(16771, 3889210953982762576L ^ var2)], var1);
   }

   private final float n(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 98204940069177L;
      return ((Number)a.p(this, ix, v[c<"h">(1422, 4276298023241169985L ^ var1)])).floatValue();
   }

   private final boolean N(int var1, char var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ i;
      long jx = ix ^ 18533095921225L;
      return (Boolean)J.p(this, jx, v[c<"h">(24372, 358143553550145937L ^ ix)]);
   }

   private final float v(long var1) {
      var1 = i ^ var1;
      long ix = var1 ^ 137467171287763L;
      return ((Number)P.p(this, ix, v[c<"h">(32031, 847910754566741815L ^ var1)])).floatValue();
   }

   private final float X(int var1, int var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ i;
      long jx = ix ^ 43863797039568L;
      return ((Number)S.p(this, jx, v[c<"h">(9871, 2094184661909829552L ^ ix)])).floatValue();
   }

   @NotNull
   public final fn od() {
      return C;
   }

   @Flow
   public final void L(@NotNull Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   @Flow
   public final void a(@NotNull Render2DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   @Flow
   public final void T(@NotNull CrystalCreateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   @Flow
   public final void z(@NotNull FrameBufferEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   @Flow
   private final void u(CrystalRenderEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   @Flow
   private final void F(SetCrystalScaleEvent var1) {
      long ix = i ^ 33927751561306L;
      long jx = ix ^ 35820349890283L;
      var1.setScale(this.Y(jx, var1.getAge()));
      var1.cancel();
   }

   @Flow
   private final void M(CrystalYOffsetEvent var1) {
      long ix = i ^ 58607020328557L;
      long jx = ix ^ 87788175122304L;
      var1.setOffset(this.B(jx, var1.getAge()));
      var1.cancel();
   }

   public final float Y(long param1, float param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   private final float B(long var1, float var3) {
      var1 = i ^ var1;
      long ix = var1 ^ 3447644971823L;
      long i1 = var1 ^ 98685199601708L;
      int jx = (int)((var1 ^ 98685199601708L) >>> 32);
      int k = (int)((var1 ^ 98685199601708L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      float f = (float)Math.sin(var3 * this.v(ix)) / 2.0F + 0.5F;
      f = (f * f + f) * this.X(jx, k, (short)l);
      return f - 1.4F;
   }

   private static final boolean oS() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   private static final boolean G() {
      long ix = i ^ 24787444178441L;
      long jx = ix ^ 103853013699683L;
      return H.s(jx);
   }

   private static final boolean c() {
      long ix = i ^ 82401715007891L;
      long jx = ix ^ 2262571164665L;
      return H.s(jx);
   }

   private static final boolean m() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   private static final boolean C() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   private static final boolean oJ() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   private static final boolean i() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   private static final boolean I() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   private static final boolean J() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   private static final boolean a() {
      long ix = i ^ 139067875210441L;
      long jx = ix ^ 122456270523113L;

      try {
         if (H.oV(jx) == kl.MIRROR) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7782509218749646229L, ix);
      }

      return false;
   }

   private static final boolean f() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   private static final boolean oT() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   private static final boolean y() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   private static final boolean Y() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   private static final boolean L() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   private static final boolean V() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   private static final boolean t() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   private static final boolean om() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalRender.txt]
   }

   private static final boolean oj() {
      long ix = i ^ 38644369445491L;
      long jx = ix ^ 67998732429998L;
      String sx = xm.a<"m">(-8486760100405017073L, ix);

      int k;
      label34: {
         label33: {
            try {
               float f;
               k = (f = H.n(jx) - 1.0F) == 0.0F ? 0 : (f < 0.0F ? -1 : 1);
               if (sx != null) {
                  break label34;
               }

               if (!k) {
                  break label33;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -8450059428112997585L, ix);
            }

            k = 0;
            break label34;
         }

         k = 1;
      }

      try {
         if (!k) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -8450059428112997585L, ix);
      }

      return false;
   }

   static {
      long l1 = i ^ 136850808145433L;
      long i2 = l1 ^ 69778608066026L;
      long j2 = l1 ^ 8898504680420L;
      long k2 = l1 ^ 82234971356150L;
      long l2 = l1 ^ 84170439777623L;
      long i3 = (l1 ^ 87944278216221L) >>> 16;
      int j3 = (int)((l1 ^ 87944278216221L) << 48 >>> 48);
      long k3 = l1 ^ 83377461735823L;
      long l3 = l1 ^ 65133328593176L;
      long i4 = l1 ^ 10478122093751L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[98];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/CrystalRender/2.txt>";
      int k1 = 12239 /* encrypted table #0, raw/blobs/CrystalRender/0.txt */;
      char c0 = '(';
      int j4 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j4, j4 + c0);
         int i5 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (i5) {
               case 0:
                  astring[j1++] = s3;
                  if ((j4 += c0) >= k1) {
                     j = astring;
                     n = new String[98];
                     X = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[60];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/CrystalRender/3.txt>";
                     int k = 1900 /* encrypted table #1, raw/blobs/CrystalRender/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        i5 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(i5, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i5 = jx++;
                        long k4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = k4;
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
                           long l4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[i5] = l4;
                                 if (b0 >= k) {
                                    M = along;
                                    W = new Integer[60];
                                    KProperty[] akproperty = new KProperty[c<"h">(17570, 8116880799967042131L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       CrystalRender.class, b<"v">(10754, 2312048185798877314L ^ l1), b<"v">(7130, 6099954775319859522L ^ l1), 0
                                    );
                                    akproperty[1] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(12976, 2923013879622432792L ^ l1), b<"v">(17236, 8901107935804230028L ^ l1), 0
                                    );
                                    akproperty[2] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(30339, 2229683389566630922L ^ l1), b<"v">(13754, 7923509606117113633L ^ l1), 0
                                    );
                                    akproperty[3] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(13775, 8784728108871483137L ^ l1), b<"v">(3376, 6684473518336526228L ^ l1), 0
                                    );
                                    akproperty[4] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(19427, 556668342633398590L ^ l1), b<"v">(31309, 136543002213134494L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       CrystalRender.class, b<"v">(11549, 8515831690742097829L ^ l1), b<"v">(9181, 1298358322785610087L ^ l1), 0
                                    );
                                    akproperty[c<"h">(8824, 1093068082383371448L ^ l1)] = new PropertyReference1Impl(
                                       CrystalRender.class, b<"v">(5045, 26381129496942853L ^ l1), b<"v">(1703, 2711313301040647206L ^ l1), 0
                                    );
                                    akproperty[c<"h">(20566, 5781361834154610365L ^ l1)] = new PropertyReference1Impl(
                                       CrystalRender.class, b<"v">(15439, 3616326669075707631L ^ l1), b<"v">(1327, 5602073142893531030L ^ l1), 0
                                    );
                                    akproperty[c<"h">(18540, 106266735689717410L ^ l1)] = new PropertyReference1Impl(
                                       CrystalRender.class, b<"v">(1053, 1292959580992261771L ^ l1), b<"v">(21873, 7388407481040510940L ^ l1), 0
                                    );
                                    akproperty[c<"h">(26289, 1151496318761236587L ^ l1)] = new PropertyReference1Impl(
                                       CrystalRender.class, b<"v">(8048, 4542412055472854442L ^ l1), b<"v">(444, 4747461380463905559L ^ l1), 0
                                    );
                                    akproperty[c<"h">(31863, 7098116190798144150L ^ l1)] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(6401, 4393743053799510982L ^ l1), b<"v">(22590, 274244226793509509L ^ l1), 0
                                    );
                                    akproperty[c<"h">(23068, 384259131046380786L ^ l1)] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(280, 1980315286945975199L ^ l1), b<"v">(4816, 4157265651256842324L ^ l1), 0
                                    );
                                    akproperty[c<"h">(8271, 6207430299301494419L ^ l1)] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(5528, 1199833046922714968L ^ l1), b<"v">(7566, 8384448090229528370L ^ l1), 0
                                    );
                                    akproperty[c<"h">(32568, 2887151151503368695L ^ l1)] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(8505, 4803806898201521135L ^ l1), b<"v">(3893, 2387227986436539819L ^ l1), 0
                                    );
                                    akproperty[c<"h">(24186, 160755201640972437L ^ l1)] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(4372, 2418543660971678674L ^ l1), b<"v">(26392, 1869367883805240754L ^ l1), 0
                                    );
                                    akproperty[c<"h">(4492, 5513853341289811777L ^ l1)] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(10855, 7130847488565862608L ^ l1), b<"v">(20541, 3152452546080479884L ^ l1), 0
                                    );
                                    akproperty[c<"h">(23588, 4306644462985036539L ^ l1)] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(20138, 5931829766200329272L ^ l1), b<"v">(28739, 1501246584747899614L ^ l1), 0
                                    );
                                    akproperty[c<"h">(8594, 3570891789182386033L ^ l1)] = new PropertyReference1Impl(
                                       CrystalRender.class, b<"v">(28076, 3718581132980299525L ^ l1), b<"v">(31825, 199654771080967818L ^ l1), 0
                                    );
                                    akproperty[c<"h">(18682, 3506652038367958554L ^ l1)] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(24855, 100550521468136379L ^ l1), b<"v">(26371, 4159358493962055095L ^ l1), 0
                                    );
                                    akproperty[c<"h">(7060, 7883620521254257997L ^ l1)] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(25321, 6523437084615092322L ^ l1), b<"v">(3524, 6223840653019334513L ^ l1), 0
                                    );
                                    akproperty[c<"h">(28857, 1235609305857355343L ^ l1)] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(7233, 5641816757485164223L ^ l1), b<"v">(25747, 1870839940103253536L ^ l1), 0
                                    );
                                    akproperty[c<"h">(11110, 1447822655316702651L ^ l1)] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(26609, 7434276287559478614L ^ l1), b<"v">(22105, 4198752299440315546L ^ l1), 0
                                    );
                                    akproperty[c<"h">(23643, 2532145375239881361L ^ l1)] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(6744, 3310005971830853851L ^ l1), b<"v">(1848, 6296038785731317167L ^ l1), 0
                                    );
                                    akproperty[c<"h">(11433, 7124422041296286335L ^ l1)] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(23353, 8140314204737212908L ^ l1), b<"v">(17962, 8155101138127457466L ^ l1), 0
                                    );
                                    akproperty[c<"h">(26506, 4198318028789905737L ^ l1)] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(6531, 7143229213897020252L ^ l1), b<"v">(11618, 3400838759670540237L ^ l1), 0
                                    );
                                    akproperty[c<"h">(29741, 6896089340072684248L ^ l1)] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(14527, 8506991054255977064L ^ l1), b<"v">(31517, 4369966418900988322L ^ l1), 0
                                    );
                                    akproperty[c<"h">(21045, 7104016475667123429L ^ l1)] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(15129, 3780614566402683320L ^ l1), b<"v">(87, 1509514978563312270L ^ l1), 0
                                    );
                                    akproperty[c<"h">(8822, 8063097001637493943L ^ l1)] = new MutablePropertyReference1Impl(
                                       CrystalRender.class, b<"v">(6315, 2982638678228259424L ^ l1), b<"v">(13014, 3659543571132348444L ^ l1), 0
                                    );
                                    akproperty[c<"h">(23266, 7906286399996281872L ^ l1)] = new PropertyReference1Impl(
                                       CrystalRender.class, b<"v">(10434, 408484509913670159L ^ l1), b<"v">(8088, 367435178135016785L ^ l1), 0
                                    );
                                    akproperty[c<"h">(28351, 5447808519622455383L ^ l1)] = new PropertyReference1Impl(
                                       CrystalRender.class, b<"v">(1172, 1448736828041678424L ^ l1), b<"v">(16060, 4495072668632282164L ^ l1), 0
                                    );
                                    akproperty[c<"h">(471, 6824727362678988591L ^ l1)] = new PropertyReference1Impl(
                                       CrystalRender.class, b<"v">(17281, 6684929170765908235L ^ l1), b<"v">(4990, 2014365875869604316L ^ l1), 0
                                    );
                                    akproperty[c<"h">(19680, 1411168129863701012L ^ l1)] = new PropertyReference1Impl(
                                       CrystalRender.class, b<"v">(22665, 8976414900039979541L ^ l1), b<"v">(31116, 690762785273426697L ^ l1), 0
                                    );
                                    v = akproperty;
                                    H = new CrystalRender(i3, (short)j3);
                                    r = SettingFactory.f(H, b<"v">(25893, 3270861304283967423L ^ l1), ConditionMode.BOOLS, null, 4, i4, null);
                                    B = SettingFactory.r(
                                       H, b<"v">(8932, 3993852846998841381L ^ l1), false, H.o6(j2), null, c<"h">(18540, 106266735689717410L ^ l1), k3, null
                                    );
                                    q = SettingFactory.r(
                                       H, b<"v">(1052, 181053397296467602L ^ l1), false, H.o6(j2), null, c<"h">(18540, 106266735689717410L ^ l1), k3, null
                                    );
                                    s = SettingFactory.r(
                                       H, b<"v">(2605, 2066023137602420867L ^ l1), false, H.o6(j2), null, c<"h">(18540, 106266735689717410L ^ l1), k3, null
                                    );
                                    o = SettingFactory.r(
                                       H, b<"v">(29041, 3045677850330217468L ^ l1), false, H.o6(j2), null, c<"h">(18540, 106266735689717410L ^ l1), k3, null
                                    );
                                    O = SettingFactory.P(H, b<"v">(23110, 7168093608108789911L ^ l1), c2.BOTH, i2, null, CrystalRender::oS, 4, null);
                                    d = SettingFactory.P(H, b<"v">(28037, 421210481125533496L ^ l1), kl.DEFAULT, i2, null, CrystalRender::G, 4, null);
                                    V = SettingFactory.T(
                                       H,
                                       b<"v">(32144, 5320965757324343118L ^ l1),
                                       new Color(
                                          c<"h">(15263, 5237442148199245132L ^ l1),
                                          c<"h">(29873, 3883594874364062329L ^ l1),
                                          c<"h">(29873, 3883594874364062329L ^ l1),
                                          c<"h">(29873, 3883594874364062329L ^ l1)
                                       ),
                                       l3,
                                       null,
                                       CrystalRender::c,
                                       4,
                                       null
                                    );
                                    c = SettingFactory.T(
                                       H,
                                       b<"v">(25162, 4351162134772590735L ^ l1),
                                       new Color(
                                          c<"h">(29873, 3883594874364062329L ^ l1),
                                          c<"h">(29873, 3883594874364062329L ^ l1),
                                          c<"h">(29873, 3883594874364062329L ^ l1),
                                          c<"h">(6720, 7495484501347861641L ^ l1)
                                       ),
                                       l3,
                                       null,
                                       null,
                                       c<"h">(8271, 6207430299301494419L ^ l1),
                                       null
                                    );
                                    G = SettingFactory.T(
                                       H,
                                       b<"v">(22742, 9051466038172946964L ^ l1),
                                       new Color(
                                          c<"h">(29873, 3883594874364062329L ^ l1),
                                          c<"h">(29873, 3883594874364062329L ^ l1),
                                          c<"h">(29873, 3883594874364062329L ^ l1),
                                          c<"h">(29873, 3883594874364062329L ^ l1)
                                       ),
                                       l3,
                                       null,
                                       null,
                                       c<"h">(8271, 6207430299301494419L ^ l1),
                                       null
                                    );
                                    e = SettingFactory.r(H, b<"v">(17236, 3103265921178700279L ^ l1), false, null, CrystalRender::m, 4, k3, null);
                                    Y = SettingFactory.r(H, b<"v">(18711, 3733345944406066062L ^ l1), false, null, CrystalRender::C, 4, k3, null);
                                    Z = SettingFactory.H(
                                       H,
                                       b<"v">(9842, 1038153544648125644L ^ l1),
                                       6.0F,
                                       RangesKt.rangeTo(0.0F, 15.0F),
                                       null,
                                       CrystalRender::oJ,
                                       c<"h">(18540, 106266735689717410L ^ l1),
                                       null,
                                       k2
                                    );
                                    w = SettingFactory.H(
                                       H,
                                       b<"v">(4270, 2620866660873263677L ^ l1),
                                       1.3F,
                                       RangesKt.rangeTo(0.0F, 15.0F),
                                       null,
                                       CrystalRender::i,
                                       c<"h">(18540, 106266735689717410L ^ l1),
                                       null,
                                       k2
                                    );
                                    g = SettingFactory.H(
                                       H,
                                       b<"v">(4251, 2621642656513808957L ^ l1),
                                       1.7F,
                                       RangesKt.rangeTo(1.0F, 5.0F),
                                       null,
                                       CrystalRender::I,
                                       c<"h">(18540, 106266735689717410L ^ l1),
                                       null,
                                       k2
                                    );
                                    L = SettingFactory.H(
                                       H,
                                       b<"v">(31482, 5002004648045097078L ^ l1),
                                       4.0F,
                                       RangesKt.rangeTo(1.0F, 4.0F),
                                       null,
                                       CrystalRender::J,
                                       c<"h">(18540, 106266735689717410L ^ l1),
                                       null,
                                       k2
                                    );
                                    h = SettingFactory.H(
                                       H,
                                       b<"v">(30059, 5764709799243628538L ^ l1),
                                       0.2F,
                                       RangesKt.rangeTo(0.0F, 2.0F),
                                       null,
                                       CrystalRender::a,
                                       c<"h">(18540, 106266735689717410L ^ l1),
                                       null,
                                       k2
                                    );
                                    T = SettingFactory.T(
                                       H,
                                       b<"v">(9888, 3725510530835475560L ^ l1),
                                       new Color(
                                          c<"h">(29873, 3883594874364062329L ^ l1),
                                          c<"h">(29873, 3883594874364062329L ^ l1),
                                          c<"h">(29873, 3883594874364062329L ^ l1),
                                          c<"h">(29873, 3883594874364062329L ^ l1)
                                       ),
                                       l3,
                                       null,
                                       CrystalRender::f,
                                       4,
                                       null
                                    );
                                    N = SettingFactory.P(H, b<"v">(8231, 4512957693128927976L ^ l1), d5.RGB, i2, null, CrystalRender::oT, 4, null);
                                    U = SettingFactory.i(
                                       H,
                                       l2,
                                       b<"v">(16600, 1257857204404619804L ^ l1),
                                       2,
                                       new IntRange(1, 4),
                                       null,
                                       CrystalRender::y,
                                       c<"h">(18540, 106266735689717410L ^ l1),
                                       null
                                    );
                                    D = SettingFactory.H(
                                       H,
                                       b<"v">(3629, 9084709751894197501L ^ l1),
                                       4.0F,
                                       RangesKt.rangeTo(1.0F, 16.0F),
                                       null,
                                       CrystalRender::Y,
                                       c<"h">(18540, 106266735689717410L ^ l1),
                                       null,
                                       k2
                                    );
                                    p = SettingFactory.H(
                                       H,
                                       b<"v">(8442, 4197015890627291686L ^ l1),
                                       2.0F,
                                       RangesKt.rangeTo(0.0F, 4.0F),
                                       null,
                                       CrystalRender::L,
                                       c<"h">(18540, 106266735689717410L ^ l1),
                                       null,
                                       k2
                                    );
                                    u = SettingFactory.H(
                                       H,
                                       b<"v">(3108, 1123807305291941622L ^ l1),
                                       0.6F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       CrystalRender::V,
                                       c<"h">(18540, 106266735689717410L ^ l1),
                                       null,
                                       k2
                                    );
                                    F = SettingFactory.H(
                                       H,
                                       b<"v">(16349, 6867875865774617929L ^ l1),
                                       0.7F,
                                       RangesKt.rangeTo(0.0F, 5.0F),
                                       null,
                                       CrystalRender::t,
                                       c<"h">(18540, 106266735689717410L ^ l1),
                                       null,
                                       k2
                                    );
                                    I = SettingFactory.H(
                                       H,
                                       b<"v">(3669, 8548214815095866538L ^ l1),
                                       2.0F,
                                       RangesKt.rangeTo(0.0F, 45.0F),
                                       null,
                                       CrystalRender::om,
                                       c<"h">(18540, 106266735689717410L ^ l1),
                                       null,
                                       k2
                                    );
                                    y = SettingFactory.i(
                                       H,
                                       l2,
                                       b<"v">(21070, 1543053384510118042L ^ l1),
                                       c<"h">(5798, 7846008449766656116L ^ l1),
                                       new IntRange(1, c<"h">(6523, 8701417733675386769L ^ l1)),
                                       null,
                                       null,
                                       c<"h">(26506, 4198318028789905737L ^ l1),
                                       null
                                    );
                                    Q = SettingFactory.i(
                                       H,
                                       l2,
                                       b<"v">(19155, 6828342076408725580L ^ l1),
                                       c<"h">(16095, 33795003813371933L ^ l1),
                                       new IntRange(1, c<"h">(2690, 3166126062628607076L ^ l1)),
                                       null,
                                       null,
                                       c<"h">(26506, 4198318028789905737L ^ l1),
                                       null
                                    );
                                    R = SettingFactory.r(H, b<"v">(14411, 3648496372200436429L ^ l1), true, null, null, c<"h">(8271, 6207430299301494419L ^ l1), k3, null);
                                    a = SettingFactory.H(
                                       H,
                                       b<"v">(23495, 1952988988142260552L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(0.1F, 2.0F),
                                       null,
                                       null,
                                       c<"h">(26506, 4198318028789905737L ^ l1),
                                       null,
                                       k2
                                    );
                                    J = SettingFactory.r(H, b<"v">(18791, 8089307352802788309L ^ l1), false, null, CrystalRender::oj, 4, k3, null);
                                    P = SettingFactory.H(
                                       H,
                                       b<"v">(26633, 467112594393244316L ^ l1),
                                       0.2F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       null,
                                       c<"h">(26506, 4198318028789905737L ^ l1),
                                       null,
                                       k2
                                    );
                                    S = SettingFactory.H(
                                       H,
                                       b<"v">(14888, 1719613609586749581L ^ l1),
                                       0.4F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       null,
                                       c<"h">(26506, 4198318028789905737L ^ l1),
                                       null,
                                       k2
                                    );
                                    C = new fn();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i5] = l4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "$^\u00d7$/A\u0019(\u001a\u008cV\u000f\u00e2\u0098ef";
                                 k = "$^\u00d7$/A\u0019(\u001a\u008cV\u000f\u00e2\u0098ef".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i5 = jx++;
                           k4 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b2 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(j4);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j4 += c0) < k1) {
                     c0 = s1.charAt(j4);
                     continue label54;
                  }

                  s1 = "\b\u009cq\u0085\u00ec\u00b0L\u00ee\u00b8]\u0003\u00059\u00b3\u0084\u0011B$=\u00e1/zk\u00a9UZ\u00ae\u0011\u0093F\u00f0\u00ff A\u0006^\u00bc9J\u00bb\u00b7od\u00ca\u00ebA\u00e3\u00c5\u00e6\u008d\u0090\u00dfg\u001a\"h\u00e9uZQ\u00afU\u0080\u00d0\u00c5";
                  k1 = "\b\u009cq\u0085\u00ec\u00b0L\u00ee\u00b8]\u0003\u00059\u00b3\u0084\u0011B$=\u00e1/zk\u00a9UZ\u00ae\u0011\u0093F\u00f0\u00ff A\u0006^\u00bc9J\u00bb\u00b7od\u00ca\u00ebA\u00e3\u00c5\u00e6\u008d\u0090\u00dfg\u001a\"h\u00e9uZQ\u00afU\u0080\u00d0\u00c5"
                     .length();
                  c0 = ' ';
                  j4 = -1;
            }

            s2 = s1.substring(++j4, j4 + c0);
            i5 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 5491;
      if (n[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])t.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               t.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/rd", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = j[ix].getBytes("ISO-8859-1");
         n[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return n[ix];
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
         throw new RuntimeException("su/catlean/rd" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 16662;
      if (W[ix] == null) {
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
         long jx = M[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])X.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               X.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/rd", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         W[ix] = k;
      }

      return W[ix];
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
         throw new RuntimeException("su/catlean/rd" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
