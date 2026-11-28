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
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.EntityAlphaEvent;
import su.catlean.event.events.render.FrameBufferEvent;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.event.events.render.RenderArmorEvent;
import su.catlean.event.events.render.RenderNameTagEvent;
import su.catlean.model.enums.u;
import su.catlean.model.g;
import su.catlean.module.Module;
import su.catlean.render.fn;

public final class EntityRender extends Module {
   @NotNull
   public static final EntityRender s;
   static final KProperty[] T;
   @NotNull
   private static final GroupSetting r;
   @NotNull
   private static final EnumSetting O;
   @NotNull
   private static final EnumSetting Q;
   @NotNull
   private static final EnumSetting Y;
   @NotNull
   private static final BoolSetting v;
   @NotNull
   private static final BoolSetting I;
   @NotNull
   private static final BoolSetting U;
   @NotNull
   private static final BoolSetting n;
   @NotNull
   private static final BoolSetting D;
   @NotNull
   private static final BoolSetting a;
   @NotNull
   private static final ColorSetting d;
   @NotNull
   private static final ColorSetting q;
   @NotNull
   private static final ColorSetting W;
   @NotNull
   private static final ColorSetting C;
   @NotNull
   private static final ColorSetting F;
   @NotNull
   private static final ColorSetting X;
   @NotNull
   private static final ColorSetting H;
   @NotNull
   private static final ColorSetting w;
   @NotNull
   private static final ColorSetting V;
   @NotNull
   private static final ColorSetting i;
   @NotNull
   private static final ColorSetting Z;
   @NotNull
   private static final BoolSetting G;
   @NotNull
   private static final BoolSetting c;
   @NotNull
   private static final FloatSetting S;
   @NotNull
   private static final FloatSetting N;
   @NotNull
   private static final FloatSetting u;
   @NotNull
   private static final FloatSetting M;
   @NotNull
   private static final FloatSetting p;
   @NotNull
   private static final ColorSetting j;
   @NotNull
   private static final IntSetting L;
   @NotNull
   private static final FloatSetting h;
   @NotNull
   private static final FloatSetting R;
   @NotNull
   private static final FloatSetting J;
   @NotNull
   private static final FloatSetting y;
   @NotNull
   private static final FloatSetting P;
   @NotNull
   private static final IntSetting B;
   @NotNull
   private static final IntSetting t;
   @NotNull
   private static final fn o;
   private static final long e = xf.a(-5513393190683631314L, -4428969937611603114L, MethodHandles.lookup().lookupClass()).a(183916573035472L);
   private static final String[] g;
   private static final String[] ab;
   private static final Map fb = new HashMap(13);
   private static final long[] gb;
   private static final Integer[] hb;
   private static final Map lb;

   private EntityRender(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 1514163706005L;
      super(b<"w">(7861, 3833617116698720527L ^ var1), SubCategories.V(), null, ix, 4, null);
   }

   private final Condition XT(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 9147154025957L;
      return (nl)r.p(this, ix, T[0]);
   }

   private final c2 M(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 137729925315013L;
      return (c2)O.p(this, ix, T[1]);
   }

   private final kl Xl(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 29474966200575L;
      return (kl)Q.p(this, ix, T[2]);
   }

   private final d5 XS(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 49884445871941L;
      return (d5)Y.p(this, ix, T[3]);
   }

   private final void Q(int var1, char var2, short var3, d5 var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ e;
      long jx = ix ^ 10026047023830L;
      Y.E(this, jx, T[3], var4);
   }

   private final boolean XR(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 58742270948630L;
      return (Boolean)v.p(this, ix, T[4]);
   }

   private final void I(boolean var1, long var2) {
      var2 = e ^ var2;
      long ix = var2 ^ 95691682471771L;
      v.E(this, ix, T[4], var1);
   }

   private final boolean XQ(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 28567060689839L;
      return (Boolean)I.p(this, ix, T[5]);
   }

   private final void Y(boolean var1, long var2) {
      var2 = e ^ var2;
      long ix = var2 ^ 85461671710074L;
      I.E(this, ix, T[5], var1);
   }

   private final boolean U(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 125818204442793L;
      return (Boolean)U.p(this, ix, T[c<"e">(13167, 3086149531604210129L ^ var1)]);
   }

   private final void C(long var1, boolean var3) {
      var1 = e ^ var1;
      long ix = var1 ^ 113550775419308L;
      U.E(this, ix, T[c<"e">(13167, 3086145236109739352L ^ var1)], var3);
   }

   private final boolean XU(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 61170384262239L;
      return (Boolean)n.p(this, ix, T[c<"e">(1375, 6871080620984787828L ^ var1)]);
   }

   private final void P(long var1, boolean var3) {
      var1 = e ^ var1;
      long ix = var1 ^ 33811993399683L;
      n.E(this, ix, T[c<"e">(28415, 3012301057418070232L ^ var1)], var3);
   }

   private final boolean V(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 100762881697656L;
      return (Boolean)D.p(this, ix, T[c<"e">(2311, 7649884201899400259L ^ var1)]);
   }

   private final void R(boolean var1, long var2) {
      var2 = e ^ var2;
      long ix = var2 ^ 87695448999858L;
      D.E(this, ix, T[c<"e">(21913, 5537609077706597788L ^ var2)], var1);
   }

   private final boolean Xz(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 73577476354183L;
      return (Boolean)a.p(this, ix, T[c<"e">(21463, 4415210301443707238L ^ var1)]);
   }

   private final void q(long var1, boolean var3) {
      var1 = e ^ var1;
      long ix = var1 ^ 38552962364575L;
      a.E(this, ix, T[c<"e">(3641, 4434481821743942968L ^ var1)], var3);
   }

   private final Color m(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 129577185933745L;
      return (Color)d.p(this, ix, T[c<"e">(23927, 8606876410076960437L ^ var1)]);
   }

   private final Color N(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 66868606181641L;
      return (Color)q.p(this, ix, T[c<"e">(15781, 2469258930508705423L ^ var1)]);
   }

   private final Color a(long var1, int var3) {
      long ix = (var1 << 32 | (long)var3 << 32 >>> 32) ^ e;
      long jx = ix ^ 110112899063984L;
      return (Color)W.p(this, jx, T[c<"e">(22630, 4746767975632538309L ^ ix)]);
   }

   private final Color d(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 14586986014256L;
      return (Color)C.p(this, ix, T[c<"e">(16423, 4292467094384956519L ^ var1)]);
   }

   private final Color v(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 11205344572882L;
      return (Color)F.p(this, ix, T[c<"e">(31457, 5465510260041514269L ^ var1)]);
   }

   private final Color Xw(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 126124529261512L;
      return (Color)X.p(this, ix, T[c<"e">(28924, 279369936054049085L ^ var1)]);
   }

   private final Color Xq(int var1, byte var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40) ^ e;
      long jx = ix ^ 35448195225068L;
      return (Color)H.p(this, jx, T[c<"e">(29675, 8292510439727682606L ^ ix)]);
   }

   private final Color h(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 41223873135020L;
      return (Color)w.p(this, ix, T[c<"e">(28433, 3227856571722390684L ^ var1)]);
   }

   private final Color X_(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 63075782359093L;
      return (Color)V.p(this, ix, T[c<"e">(16148, 7495578063490544932L ^ var1)]);
   }

   private final Color XI(int var1, byte var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40) ^ e;
      long jx = ix ^ 78220189182179L;
      return (Color)i.p(this, jx, T[c<"e">(17649, 3050713871426739750L ^ ix)]);
   }

   private final Color Xy(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 106624963935915L;
      return (Color)Z.p(this, ix, T[c<"e">(28551, 4340576433956889397L ^ var1)]);
   }

   private final boolean r(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 103085015830908L;
      return (Boolean)G.p(this, ix, T[c<"e">(27197, 586475445756414307L ^ var1)]);
   }

   private final void x(boolean var1, long var2) {
      var2 = e ^ var2;
      long ix = var2 ^ 54063154806565L;
      G.E(this, ix, T[c<"e">(27197, 586569204786274998L ^ var2)], var1);
   }

   private final boolean X(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 130882596086888L;
      return (Boolean)c.p(this, ix, T[c<"e">(9199, 530835793285690757L ^ var1)]);
   }

   private final void Q(long var1, boolean var3) {
      var1 = e ^ var1;
      long ix = var1 ^ 124401772828042L;
      c.E(this, ix, T[c<"e">(23094, 249939738818983957L ^ var1)], var3);
   }

   private final float x(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 43821299015875L;
      return ((Number)S.p(this, ix, T[c<"e">(27987, 8214054618355859334L ^ var1)])).floatValue();
   }

   private final void P(long var1, float var3) {
      var1 = e ^ var1;
      long ix = var1 ^ 29801487784198L;
      S.E(this, ix, T[c<"e">(11730, 6918037407179080553L ^ var1)], var3);
   }

   private final float Xp(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 88760716316503L;
      return ((Number)N.p(this, ix, T[c<"e">(31781, 5690305941051670899L ^ var1)])).floatValue();
   }

   private final void F(char var1, short var2, int var3, float var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ e;
      long jx = ix ^ 7084391667866L;
      N.E(this, jx, T[c<"e">(19556, 5581235174146876258L ^ ix)], var4);
   }

   private final float C(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 6573483642778L;
      return ((Number)u.p(this, ix, T[c<"e">(24508, 1948634017082384980L ^ var1)])).floatValue();
   }

   private final void p(char var1, int var2, char var3, float var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ e;
      long jx = ix ^ 101107520846797L;
      u.E(this, jx, T[c<"e">(19516, 369815179004346435L ^ ix)], var4);
   }

   private final float Xg(char var1, short var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ e;
      long jx = ix ^ 103423000407007L;
      return ((Number)M.p(this, jx, T[c<"e">(10437, 6799287955155382576L ^ ix)])).floatValue();
   }

   private final void s(float var1, long var2) {
      var2 = e ^ var2;
      long ix = var2 ^ 97204983500839L;
      M.E(this, ix, T[c<"e">(10437, 6799304136891780932L ^ var2)], var1);
   }

   private final float w(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 94217639865412L;
      return ((Number)p.p(this, ix, T[c<"e">(983, 8479292144246267295L ^ var1)])).floatValue();
   }

   private final void O(long var1, float var3) {
      var1 = e ^ var1;
      long ix = var1 ^ 127100255796272L;
      p.E(this, ix, T[c<"e">(17294, 1885263476227622964L ^ var1)], var3);
   }

   private final Color A(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 25796629327074L;
      return (Color)j.p(this, ix, T[c<"e">(9747, 5357802554801912002L ^ var1)]);
   }

   private final int XP(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 109494145445905L;
      return ((Number)L.p(this, ix, T[c<"e">(20183, 8329369425445915870L ^ var1)])).intValue();
   }

   private final void S(long var1, int var3) {
      var1 = e ^ var1;
      long ix = var1 ^ 133529445197563L;
      L.E(this, ix, T[c<"e">(25829, 1180840286839010730L ^ var1)], var3);
   }

   private final float X7(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 140312174245663L;
      return ((Number)h.p(this, ix, T[c<"e">(7424, 1225915071176284210L ^ var1)])).floatValue();
   }

   private final void b(float var1, long var2) {
      var2 = e ^ var2;
      long ix = var2 ^ 71662376850131L;
      h.E(this, ix, T[c<"e">(7424, 1225960700298197106L ^ var2)], var1);
   }

   private final float S(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 124165770787031L;
      return ((Number)R.p(this, ix, T[c<"e">(223, 35159839034870294L ^ var1)])).floatValue();
   }

   private final void Y(long var1, float var3) {
      var1 = e ^ var1;
      long ix = var1 ^ 11648163723769L;
      R.E(this, ix, T[c<"e">(223, 35046839927393972L ^ var1)], var3);
   }

   private final float L(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 45338612170416L;
      return ((Number)J.p(this, ix, T[c<"e">(28406, 1742961447950000749L ^ var1)])).floatValue();
   }

   private final void q(int var1, int var2, char var3, float var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ e;
      long jx = ix ^ 111632143519774L;
      J.E(this, jx, T[c<"e">(26498, 2388448804424843318L ^ ix)], var4);
   }

   private final float Xe(char var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ e;
      long jx = ix ^ 49402718111341L;
      return ((Number)y.p(this, jx, T[c<"e">(14604, 2104875765341900124L ^ ix)])).floatValue();
   }

   private final void v(float var1, long var2) {
      var2 = e ^ var2;
      long ix = var2 ^ 117321371905204L;
      y.E(this, ix, T[c<"e">(30702, 8715495880573316342L ^ var2)], var1);
   }

   private final float s(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 13019917134978L;
      return ((Number)P.p(this, ix, T[c<"e">(32075, 8570085098276807664L ^ var1)])).floatValue();
   }

   private final void e(float var1, long var2) {
      var2 = e ^ var2;
      long ix = var2 ^ 80502567361460L;
      P.E(this, ix, T[c<"e">(27155, 9211311443238602272L ^ var2)], var1);
   }

   private final int Xj(long var1, byte var3) {
      long ix = (var1 << 8 | (long)var3 << 56 >>> 56) ^ e;
      long jx = ix ^ 99845272301400L;
      return ((Number)B.p(this, jx, T[c<"e">(14358, 8790430547287565631L ^ ix)])).intValue();
   }

   private final void u(int var1, long var2) {
      var2 = e ^ var2;
      long ix = var2 ^ 113811963842117L;
      B.E(this, ix, T[c<"e">(14358, 8790409095201374638L ^ var2)], var1);
   }

   private final int c(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 32061640774179L;
      return ((Number)t.p(this, ix, T[c<"e">(22715, 2938140507966011532L ^ var1)])).intValue();
   }

   private final void e(int var1, long var2) {
      var2 = e ^ var2;
      long ix = var2 ^ 74707816604089L;
      t.E(this, ix, T[c<"e">(2568, 1137638474903526438L ^ var2)], var1);
   }

   @NotNull
   public final fn O() {
      return o;
   }

   @Flow
   private final void q(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   @Flow
   private final void f(RenderNameTagEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   @Flow
   private final void Z(Render2DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   @Flow
   private final void z(RenderArmorEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   @Flow
   private final void u(EntityAlphaEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   @Flow
   private final void N(FrameBufferEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   @Flow
   private final void h(PlayerUpdateEvent var1) {
   }

   private static final boolean Y() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   private static final boolean Xk() {
      long ix = e ^ 128900377789214L;
      long jx = ix ^ 5725645342373L;
      return s.XU(jx);
   }

   private static final boolean G() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   private static final boolean k() {
      long ix = e ^ 100714984779685L;
      long jx = ix ^ 78690747881785L;
      return s.V(jx);
   }

   private static final boolean XY() {
      long ix = e ^ 114796979888467L;
      long jx = ix ^ 26829301834984L;
      return s.XU(jx);
   }

   private static final boolean XG() {
      long ix = e ^ 18831219444706L;
      long jx = ix ^ 14467242032510L;
      return s.V(jx);
   }

   private static final boolean T() {
      long ix = e ^ 44124510887153L;
      long jx = ix ^ 57353369758317L;
      return s.V(jx);
   }

   private static final boolean XZ() {
      long ix = e ^ 76562748349153L;
      long jx = ix ^ 30742702209194L;
      return s.XQ(jx);
   }

   private static final boolean f() {
      long ix = e ^ 103321348276679L;
      long jx = ix ^ 4052585816972L;
      return s.XQ(jx);
   }

   private static final boolean i() {
      long ix = e ^ 104994763782013L;
      long jx = ix ^ 1280154670390L;
      return s.XQ(jx);
   }

   private static final boolean R() {
      long ix = e ^ 83842696217328L;
      long jx = ix ^ 19889298546875L;
      return s.XQ(jx);
   }

   private static final boolean b() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   private static final boolean n() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   private static final boolean t() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   private static final boolean y() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   private static final boolean X0() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   private static final boolean XB() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   private static final boolean J() {
      long ix = e ^ 131871516987037L;
      long jx = ix ^ 46788018765702L;

      try {
         if (s.Xl(jx) == kl.MIRROR) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 3437182010655062376L, ix);
      }

      return false;
   }

   private static final boolean q() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   private static final boolean XV() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   private static final boolean Xf() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   private static final boolean Xn() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   private static final boolean H() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   private static final boolean Q() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   private static final boolean I() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityRender.txt]
   }

   static {
      long l1 = e ^ 21441488153698L;
      long i2 = l1 ^ 103021810720480L;
      long j2 = l1 ^ 73339162875767L;
      long k2 = l1 ^ 44044504426748L;
      long l2 = l1 ^ 50892382588509L;
      long i3 = l1 ^ 45152600466053L;
      long j3 = l1 ^ 98926848041490L;
      long k3 = l1 ^ 117938123562941L;
      long l3 = l1 ^ 101692907925603L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[112];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/EntityRender/2.txt>";
      int k1 = 15295 /* encrypted table #0, raw/blobs/EntityRender/0.txt */;
      char c0 = ' ';
      int i4 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i4, i4 + c0);
         int l4 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (l4) {
               case 0:
                  astring[j1++] = s3;
                  if ((i4 += c0) >= k1) {
                     g = astring;
                     ab = new String[112];
                     lb = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[70];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/EntityRender/3.txt>";
                     int k = 2186 /* encrypted table #1, raw/blobs/EntityRender/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l4 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(l4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l4 = jx++;
                        long j4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j4;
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
                           long k4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l4] = k4;
                                 if (b0 >= k) {
                                    gb = along;
                                    hb = new Integer[70];
                                    KProperty[] akproperty = new KProperty[c<"e">(21338, 4421416039210400850L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       EntityRender.class, b<"w">(4861, 788854376631616225L ^ l1), b<"w">(7374, 1433787848340688038L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       EntityRender.class, b<"w">(26524, 2626069410620651466L ^ l1), b<"w">(4826, 8052631196564537999L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       EntityRender.class, b<"w">(21936, 7488770864403809773L ^ l1), b<"w">(28834, 5473362891132149972L ^ l1), 0
                                    );
                                    akproperty[3] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(14758, 7571144722793654716L ^ l1), b<"w">(26119, 3185840534039115317L ^ l1), 0
                                    );
                                    akproperty[4] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(23400, 268754727852182390L ^ l1), b<"w">(19989, 3780926446579457637L ^ l1), 0
                                    );
                                    akproperty[5] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(25586, 8387808428448887747L ^ l1), b<"w">(31649, 5685225568085715854L ^ l1), 0
                                    );
                                    akproperty[c<"e">(7466, 8183514355765998120L ^ l1)] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(32609, 64755720853663489L ^ l1), b<"w">(29769, 5447231254746702928L ^ l1), 0
                                    );
                                    akproperty[c<"e">(28415, 3012277199058829781L ^ l1)] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(27822, 3354307069395582110L ^ l1), b<"w">(12616, 3397070203451826475L ^ l1), 0
                                    );
                                    akproperty[c<"e">(21913, 5537684689428036256L ^ l1)] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(24628, 8923426305830301814L ^ l1), b<"w">(14325, 4071486877110036372L ^ l1), 0
                                    );
                                    akproperty[c<"e">(3641, 4434455283453649193L ^ l1)] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(18474, 2168010632370272L ^ l1), b<"w">(30476, 1761833744170952489L ^ l1), 0
                                    );
                                    akproperty[c<"e">(19199, 1257413679313298882L ^ l1)] = new PropertyReference1Impl(
                                       EntityRender.class, b<"w">(11186, 6705300273573264383L ^ l1), b<"w">(13894, 6716201996897347161L ^ l1), 0
                                    );
                                    akproperty[c<"e">(26137, 4213869129581037838L ^ l1)] = new PropertyReference1Impl(
                                       EntityRender.class, b<"w">(31009, 2596426565934328150L ^ l1), b<"w">(9488, 9607755141543235L ^ l1), 0
                                    );
                                    akproperty[c<"e">(27396, 6514145942108046364L ^ l1)] = new PropertyReference1Impl(
                                       EntityRender.class, b<"w">(29843, 2214854281211225309L ^ l1), b<"w">(1766, 170464672832444150L ^ l1), 0
                                    );
                                    akproperty[c<"e">(17125, 2472540314569190888L ^ l1)] = new PropertyReference1Impl(
                                       EntityRender.class, b<"w">(6854, 8707928039702841991L ^ l1), b<"w">(32581, 1438087166985449314L ^ l1), 0
                                    );
                                    akproperty[c<"e">(29579, 7264099438591843507L ^ l1)] = new PropertyReference1Impl(
                                       EntityRender.class, b<"w">(12269, 6440883976796536765L ^ l1), b<"w">(16137, 6739952805316095825L ^ l1), 0
                                    );
                                    akproperty[c<"e">(28920, 2355423588236894199L ^ l1)] = new PropertyReference1Impl(
                                       EntityRender.class, b<"w">(10105, 5612829429548283756L ^ l1), b<"w">(7665, 1709529287174278568L ^ l1), 0
                                    );
                                    akproperty[c<"e">(24191, 1613430973944639840L ^ l1)] = new PropertyReference1Impl(
                                       EntityRender.class, b<"w">(32321, 8706799751427075588L ^ l1), b<"w">(342, 4676330121488879914L ^ l1), 0
                                    );
                                    akproperty[c<"e">(8358, 4149206564955377617L ^ l1)] = new PropertyReference1Impl(
                                       EntityRender.class, b<"w">(25895, 4156447857683117326L ^ l1), b<"w">(18906, 8005234206092827043L ^ l1), 0
                                    );
                                    akproperty[c<"e">(5707, 2741838727240841546L ^ l1)] = new PropertyReference1Impl(
                                       EntityRender.class, b<"w">(13452, 5484095424361915578L ^ l1), b<"w">(32679, 3598605316243500982L ^ l1), 0
                                    );
                                    akproperty[c<"e">(3327, 6414495137428857825L ^ l1)] = new PropertyReference1Impl(
                                       EntityRender.class, b<"w">(547, 2988155967754752604L ^ l1), b<"w">(26370, 3968752535569545040L ^ l1), 0
                                    );
                                    akproperty[c<"e">(27129, 2072652136538310399L ^ l1)] = new PropertyReference1Impl(
                                       EntityRender.class, b<"w">(29616, 2616189089993302957L ^ l1), b<"w">(12176, 1501307626213932986L ^ l1), 0
                                    );
                                    akproperty[c<"e">(32242, 945539709098758871L ^ l1)] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(23507, 5399672819899665319L ^ l1), b<"w">(5723, 2452487968407307839L ^ l1), 0
                                    );
                                    akproperty[c<"e">(9199, 530726923717528815L ^ l1)] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(8001, 3158513765410688781L ^ l1), b<"w">(22230, 1198519612494546577L ^ l1), 0
                                    );
                                    akproperty[c<"e">(27987, 8214023594160816711L ^ l1)] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(18657, 2936215464675252428L ^ l1), b<"w">(20691, 1893562633738322076L ^ l1), 0
                                    );
                                    akproperty[c<"e">(19556, 5581238249270322038L ^ l1)] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(14072, 2289708031259436682L ^ l1), b<"w">(28324, 7692227110552059616L ^ l1), 0
                                    );
                                    akproperty[c<"e">(19516, 369726434593547008L ^ l1)] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(26029, 7759425072831018374L ^ l1), b<"w">(57, 360454355559141456L ^ l1), 0
                                    );
                                    akproperty[c<"e">(9228, 657842577223961378L ^ l1)] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(7085, 6396310127914896310L ^ l1), b<"w">(11422, 3941855346962300044L ^ l1), 0
                                    );
                                    akproperty[c<"e">(17294, 1885237484951579786L ^ l1)] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(15587, 2474166017947888831L ^ l1), b<"w">(1457, 418268950611482002L ^ l1), 0
                                    );
                                    akproperty[c<"e">(5360, 1112904427581635573L ^ l1)] = new PropertyReference1Impl(
                                       EntityRender.class, b<"w">(30696, 3625875858484570068L ^ l1), b<"w">(29167, 2090438361910780337L ^ l1), 0
                                    );
                                    akproperty[c<"e">(25829, 1180890541226036191L ^ l1)] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(11419, 6988599500615220413L ^ l1), b<"w">(5995, 1199990676588676950L ^ l1), 0
                                    );
                                    akproperty[c<"e">(10307, 3495332308838303598L ^ l1)] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(8175, 3669105999247298436L ^ l1), b<"w">(23145, 330681909990066712L ^ l1), 0
                                    );
                                    akproperty[c<"e">(25891, 1468868772481698321L ^ l1)] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(27964, 6859714014976163087L ^ l1), b<"w">(7293, 7050474581726284834L ^ l1), 0
                                    );
                                    akproperty[c<"e">(28406, 1742907360902906335L ^ l1)] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(218, 6017143986805723375L ^ l1), b<"w">(5439, 866098438455575837L ^ l1), 0
                                    );
                                    akproperty[c<"e">(14604, 2104926742826931763L ^ l1)] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(8604, 4988621368828785114L ^ l1), b<"w">(1458, 3811624649931478485L ^ l1), 0
                                    );
                                    akproperty[c<"e">(32075, 8570102870969717360L ^ l1)] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(11853, 3883970093730692656L ^ l1), b<"w">(27481, 1655930507076418425L ^ l1), 0
                                    );
                                    akproperty[c<"e">(240, 4728590525762269178L ^ l1)] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(17890, 2749356568012789124L ^ l1), b<"w">(22441, 3631395694372358121L ^ l1), 0
                                    );
                                    akproperty[c<"e">(22715, 2938132684815185837L ^ l1)] = new MutablePropertyReference1Impl(
                                       EntityRender.class, b<"w">(11672, 5954832534953753995L ^ l1), b<"w">(18222, 1346458846680323942L ^ l1), 0
                                    );
                                    T = akproperty;
                                    s = new EntityRender(j2);
                                    r = SettingFactory.f(s, b<"w">(13313, 6088971216203375715L ^ l1), ConditionMode.BOOLS, null, 4, k3, null);
                                    O = SettingFactory.P(s, b<"w">(21584, 787629807205418097L ^ l1), c2.BOTH, i2, null, EntityRender::Y, 4, null);
                                    Q = SettingFactory.P(s, b<"w">(15383, 4322194261511072819L ^ l1), kl.DEFAULT, i2, null, EntityRender::Xk, 4, null);
                                    Y = SettingFactory.P(s, b<"w">(29208, 1101410713778266743L ^ l1), d5.RGB, i2, null, EntityRender::G, 4, null);
                                    v = SettingFactory.r(
                                       s, b<"w">(3167, 8800144774052076648L ^ l1), false, s.XT(l3), null, c<"e">(21913, 5537684689428036256L ^ l1), i3, null
                                    );
                                    I = SettingFactory.r(
                                       s, b<"w">(10200, 8495010087949989876L ^ l1), false, s.XT(l3), null, c<"e">(21913, 5537684689428036256L ^ l1), i3, null
                                    );
                                    U = SettingFactory.r(
                                       s, b<"w">(9564, 4583560081068291442L ^ l1), false, s.XT(l3), null, c<"e">(21913, 5537684689428036256L ^ l1), i3, null
                                    );
                                    n = SettingFactory.r(
                                       s, b<"w">(9368, 6753880599894488227L ^ l1), false, s.XT(l3), null, c<"e">(21913, 5537684689428036256L ^ l1), i3, null
                                    );
                                    D = SettingFactory.r(
                                       s, b<"w">(27266, 4007717176248580757L ^ l1), false, s.XT(l3), null, c<"e">(21913, 5537684689428036256L ^ l1), i3, null
                                    );
                                    a = SettingFactory.r(s, b<"w">(30730, 7410990724358613086L ^ l1), false, null, EntityRender::k, 4, i3, null);
                                    d = SettingFactory.T(
                                       s,
                                       b<"w">(27978, 2631236816323034460L ^ l1),
                                       new Color(
                                          c<"e">(18090, 3093011410474215865L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1)
                                       ),
                                       j3,
                                       null,
                                       EntityRender::XY,
                                       4,
                                       null
                                    );
                                    q = SettingFactory.T(
                                       s,
                                       b<"w">(14238, 8672111764294232036L ^ l1),
                                       new Color(
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1)
                                       ),
                                       j3,
                                       null,
                                       EntityRender::XG,
                                       4,
                                       null
                                    );
                                    W = SettingFactory.T(
                                       s,
                                       b<"w">(20916, 2966467683518939552L ^ l1),
                                       new Color(
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1)
                                       ),
                                       j3,
                                       null,
                                       EntityRender::T,
                                       4,
                                       null
                                    );
                                    C = SettingFactory.T(
                                       s,
                                       b<"w">(8190, 42137411354808253L ^ l1),
                                       new Color(
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(18923, 3421101493182670582L ^ l1)
                                       ),
                                       j3,
                                       null,
                                       null,
                                       c<"e">(27396, 6514145942108046364L ^ l1),
                                       null
                                    );
                                    F = SettingFactory.T(
                                       s,
                                       b<"w">(9881, 5544002202285733582L ^ l1),
                                       new Color(
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1)
                                       ),
                                       j3,
                                       null,
                                       null,
                                       c<"e">(27396, 6514145942108046364L ^ l1),
                                       null
                                    );
                                    X = SettingFactory.T(
                                       s,
                                       b<"w">(7599, 2209327748757671413L ^ l1),
                                       new Color(0, c<"e">(15676, 7544803230932816393L ^ l1), 0, c<"e">(27878, 1103897259555587025L ^ l1)),
                                       j3,
                                       null,
                                       null,
                                       c<"e">(27396, 6514145942108046364L ^ l1),
                                       null
                                    );
                                    H = SettingFactory.T(
                                       s,
                                       b<"w">(27264, 9138311402354195124L ^ l1),
                                       new Color(0, c<"e">(15676, 7544803230932816393L ^ l1), 0, c<"e">(15676, 7544803230932816393L ^ l1)),
                                       j3,
                                       null,
                                       null,
                                       c<"e">(27396, 6514145942108046364L ^ l1),
                                       null
                                    );
                                    w = SettingFactory.T(
                                       s,
                                       b<"w">(14771, 5720052454794750406L ^ l1),
                                       new Color(
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(27878, 1103897259555587025L ^ l1)
                                       ),
                                       j3,
                                       null,
                                       EntityRender::XZ,
                                       4,
                                       null
                                    );
                                    V = SettingFactory.T(
                                       s,
                                       b<"w">(16342, 589094543755898830L ^ l1),
                                       new Color(
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1)
                                       ),
                                       j3,
                                       null,
                                       EntityRender::f,
                                       4,
                                       null
                                    );
                                    i = SettingFactory.T(
                                       s,
                                       b<"w">(10133, 4000640040022570948L ^ l1),
                                       new Color(0, c<"e">(15676, 7544803230932816393L ^ l1), 0, c<"e">(27878, 1103897259555587025L ^ l1)),
                                       j3,
                                       null,
                                       EntityRender::i,
                                       4,
                                       null
                                    );
                                    Z = SettingFactory.T(
                                       s,
                                       b<"w">(22531, 5225049154808383611L ^ l1),
                                       new Color(0, c<"e">(15676, 7544803230932816393L ^ l1), 0, c<"e">(15676, 7544803230932816393L ^ l1)),
                                       j3,
                                       null,
                                       EntityRender::R,
                                       4,
                                       null
                                    );
                                    G = SettingFactory.r(s, b<"w">(8062, 1724005212551270197L ^ l1), false, null, EntityRender::b, 4, i3, null);
                                    c = SettingFactory.r(s, b<"w">(5404, 5766145030911608135L ^ l1), false, null, EntityRender::n, 4, i3, null);
                                    S = SettingFactory.H(
                                       s,
                                       b<"w">(3272, 7658097197752605942L ^ l1),
                                       6.0F,
                                       RangesKt.rangeTo(0.1F, 15.0F),
                                       null,
                                       EntityRender::t,
                                       c<"e">(21913, 5537684689428036256L ^ l1),
                                       null,
                                       k2
                                    );
                                    N = SettingFactory.H(
                                       s,
                                       b<"w">(28704, 6582423200846585925L ^ l1),
                                       1.3F,
                                       RangesKt.rangeTo(0.1F, 15.0F),
                                       null,
                                       EntityRender::y,
                                       c<"e">(21913, 5537684689428036256L ^ l1),
                                       null,
                                       k2
                                    );
                                    u = SettingFactory.H(
                                       s,
                                       b<"w">(8426, 8659638481956106450L ^ l1),
                                       1.7F,
                                       RangesKt.rangeTo(1.0F, 5.0F),
                                       null,
                                       EntityRender::X0,
                                       c<"e">(21913, 5537684689428036256L ^ l1),
                                       null,
                                       k2
                                    );
                                    M = SettingFactory.H(
                                       s,
                                       b<"w">(4013, 6411895488069853127L ^ l1),
                                       4.0F,
                                       RangesKt.rangeTo(1.0F, 4.0F),
                                       null,
                                       EntityRender::XB,
                                       c<"e">(21913, 5537684689428036256L ^ l1),
                                       null,
                                       k2
                                    );
                                    p = SettingFactory.H(
                                       s,
                                       b<"w">(32336, 9052849314962321016L ^ l1),
                                       0.2F,
                                       RangesKt.rangeTo(0.0F, 2.0F),
                                       null,
                                       EntityRender::J,
                                       c<"e">(21913, 5537684689428036256L ^ l1),
                                       null,
                                       k2
                                    );
                                    j = SettingFactory.T(
                                       s,
                                       b<"w">(8689, 6931011656173384095L ^ l1),
                                       new Color(
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1),
                                          c<"e">(15676, 7544803230932816393L ^ l1)
                                       ),
                                       j3,
                                       null,
                                       EntityRender::q,
                                       4,
                                       null
                                    );
                                    L = SettingFactory.i(
                                       s,
                                       l2,
                                       b<"w">(23994, 4522351157511032265L ^ l1),
                                       2,
                                       new IntRange(1, 4),
                                       null,
                                       EntityRender::XV,
                                       c<"e">(21913, 5537684689428036256L ^ l1),
                                       null
                                    );
                                    h = SettingFactory.H(
                                       s,
                                       b<"w">(21874, 5847737367245227294L ^ l1),
                                       4.0F,
                                       RangesKt.rangeTo(1.0F, 16.0F),
                                       null,
                                       EntityRender::Xf,
                                       c<"e">(21913, 5537684689428036256L ^ l1),
                                       null,
                                       k2
                                    );
                                    R = SettingFactory.H(
                                       s,
                                       b<"w">(12804, 8907357696708076091L ^ l1),
                                       2.0F,
                                       RangesKt.rangeTo(0.0F, 4.0F),
                                       null,
                                       EntityRender::Xn,
                                       c<"e">(21913, 5537684689428036256L ^ l1),
                                       null,
                                       k2
                                    );
                                    J = SettingFactory.H(
                                       s,
                                       b<"w">(16956, 6097108756384780805L ^ l1),
                                       0.6F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       EntityRender::H,
                                       c<"e">(21913, 5537684689428036256L ^ l1),
                                       null,
                                       k2
                                    );
                                    y = SettingFactory.H(
                                       s,
                                       b<"w">(28642, 9181671954559647631L ^ l1),
                                       0.7F,
                                       RangesKt.rangeTo(0.0F, 5.0F),
                                       null,
                                       EntityRender::Q,
                                       c<"e">(21913, 5537684689428036256L ^ l1),
                                       null,
                                       k2
                                    );
                                    P = SettingFactory.H(
                                       s,
                                       b<"w">(8640, 1069026109220155898L ^ l1),
                                       2.0F,
                                       RangesKt.rangeTo(0.0F, 45.0F),
                                       null,
                                       EntityRender::I,
                                       c<"e">(21913, 5537684689428036256L ^ l1),
                                       null,
                                       k2
                                    );
                                    B = SettingFactory.i(
                                       s,
                                       l2,
                                       b<"w">(15041, 5386166843518380735L ^ l1),
                                       c<"e">(3914, 4343046276364197958L ^ l1),
                                       new IntRange(1, c<"e">(26981, 7939580277200750165L ^ l1)),
                                       null,
                                       null,
                                       c<"e">(19556, 5581238249270322038L ^ l1),
                                       null
                                    );
                                    t = SettingFactory.i(
                                       s,
                                       l2,
                                       b<"w">(13593, 6191478683109680482L ^ l1),
                                       c<"e">(28406, 1742907360902906335L ^ l1),
                                       new IntRange(1, c<"e">(9871, 8401532514283637161L ^ l1)),
                                       null,
                                       null,
                                       c<"e">(19556, 5581238249270322038L ^ l1),
                                       null
                                    );
                                    o = new fn();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l4] = k4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u00bb\u00854N9RLkI\f\u00ed\u00beh\u00ab}\u0087";
                                 k = "\u00bb\u00854N9RLkI\f\u00ed\u00beh\u00ab}\u0087".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l4 = jx++;
                           j4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i4);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i4 += c0) < k1) {
                     c0 = s1.charAt(i4);
                     continue label54;
                  }

                  s1 = "\u00f7aIE\u000215u\u00e48\u00e1\\<B$\u00ab8\u00b2\u00ab\u00ca\u00e6\u00ed\u00b4\u0096\u0017\u00db\u00eb\u00b3F\u008c\u00c0\u00c0'\u00a9i\u001e\u00f9\u00ea\u00d7\u008ae\u00b3\u00cd1\u00f8\u00b3*F\u0003\u009eY\u0089\u00e9\u00f9\u00f7\u00c8\u0093\u008b\u00d2vN\u00ee=\u00bb\u00ed\u00b7\u00cbM\u0012\r4\u00b0\u00bd";
                  k1 = "\u00f7aIE\u000215u\u00e48\u00e1\\<B$\u00ab8\u00b2\u00ab\u00ca\u00e6\u00ed\u00b4\u0096\u0017\u00db\u00eb\u00b3F\u008c\u00c0\u00c0'\u00a9i\u001e\u00f9\u00ea\u00d7\u008ae\u00b3\u00cd1\u00f8\u00b3*F\u0003\u009eY\u0089\u00e9\u00f9\u00f7\u00c8\u0093\u008b\u00d2vN\u00ee=\u00bb\u00ed\u00b7\u00cbM\u0012\r4\u00b0\u00bd"
                     .length();
                  c0 = 16;
                  i4 = -1;
            }

            s2 = s1.substring(++i4, i4 + c0);
            l4 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 7318;
      if (ab[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])fb.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               fb.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/eu", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = g[ix].getBytes("ISO-8859-1");
         ab[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return ab[ix];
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
         throw new RuntimeException("su/catlean/eu" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 9173;
      if (hb[ix] == null) {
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
         long jx = gb[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])lb.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               lb.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/eu", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         hb[ix] = k;
      }

      return hb[ix];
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
         throw new RuntimeException("su/catlean/eu" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
