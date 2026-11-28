package su.catlean.module.render;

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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.GetFogBufferEvent;
import su.catlean.event.GofraState;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.render.BossBarRenderEvent;
import su.catlean.event.events.render.DarknessEffectEvent;
import su.catlean.event.events.render.EntityAlphaEvent;
import su.catlean.event.events.render.HurtTiltEvent;
import su.catlean.event.events.render.ItemNameRenderEvent;
import su.catlean.event.events.render.MapRenderEvent;
import su.catlean.event.events.render.NauseaRenderEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.event.events.render.RenderArmorEvent;
import su.catlean.event.events.render.RenderFireOnEntityEvent;
import su.catlean.event.events.render.RenderFireOverlayEvent;
import su.catlean.event.events.render.RenderGuiBackgroundEvent;
import su.catlean.event.events.render.RenderInWallOverlayEvent;
import su.catlean.event.events.render.RenderNameTagEvent;
import su.catlean.event.events.render.RenderParticleEvent;
import su.catlean.event.events.render.RenderPortalOverlayEvent;
import su.catlean.event.events.render.RenderSpawnerEntityEvent;
import su.catlean.event.events.render.RenderUnderwaterOverlayEvent;
import su.catlean.event.events.render.RenderVignetteOverlayEvent;
import su.catlean.event.events.render.ScoreBoardRenderEvent;
import su.catlean.event.events.render.ShouldRenderEntityEvent;
import su.catlean.event.events.render.SignTextRenderEvent;
import su.catlean.event.events.render.StatusEffectsRenderEvent;
import su.catlean.event.events.render.WeatherRenderEvent;
import su.catlean.event.events.world.GetFogModifierEvent;
import su.catlean.module.Module;

public final class NoRender extends Module {
   @NotNull
   public static final NoRender T;
   static final KProperty[] Q;
   @NotNull
   private static final GroupSetting v;
   @NotNull
   private static final BoolSetting D;
   @NotNull
   private static final BoolSetting B;
   @NotNull
   private static final BoolSetting t;
   @NotNull
   private static final BoolSetting p;
   @NotNull
   private static final BoolSetting C;
   @NotNull
   private static final BoolSetting V;
   @NotNull
   private static final BoolSetting i;
   @NotNull
   private static final BoolSetting s;
   @NotNull
   private static final BoolSetting U;
   @NotNull
   private static final BoolSetting u;
   @NotNull
   private static final BoolSetting j;
   @NotNull
   private static final BoolSetting I;
   @NotNull
   private static final BoolSetting d;
   @NotNull
   private static final BoolSetting r;
   @NotNull
   private static final GroupSetting L;
   @NotNull
   private static final BoolSetting e;
   @NotNull
   private static final BoolSetting h;
   @NotNull
   private static final BoolSetting y;
   @NotNull
   private static final BoolSetting g;
   @NotNull
   private static final BoolSetting a;
   @NotNull
   private static final BoolSetting O;
   @NotNull
   private static final BoolSetting w;
   @NotNull
   private static final BoolSetting R;
   @NotNull
   private static final BoolSetting W;
   @NotNull
   private static final GroupSetting X;
   @NotNull
   private static final BoolSetting G;
   @NotNull
   private static final BoolSetting P;
   @NotNull
   private static final BoolSetting H;
   @NotNull
   private static final BoolSetting S;
   @NotNull
   private static final GroupSetting n;
   @NotNull
   private static final BoolSetting M;
   @NotNull
   private static final BoolSetting o;
   @NotNull
   private static final BoolSetting Y;
   @NotNull
   private static final BoolSetting q;
   @NotNull
   private static final BoolSetting N;
   @NotNull
   private static final BoolSetting c;
   @NotNull
   private static final GroupSetting F;
   @NotNull
   private static final BoolSetting Z;
   private static final long J = xf.a(-5123637202114625629L, -4067025426193508044L, MethodHandles.lookup().lookupClass()).a(231016204750906L);
   private static final String[] ab;
   private static final String[] fb;
   private static final Map gb = new HashMap(13);
   private static final long[] hb;
   private static final Integer[] lb;
   private static final Map mb;

   private NoRender(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 125015237795285L;
      super(b<"o">(12960, 5038304766274813455L ^ var1), SubCategories.h(), null, ix, 4, null);
   }

   private final Condition S(short var1, int var2, char var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ J;
      long jx = ix ^ 55281648939886L;
      return (nl)v.p(this, jx, Q[0]);
   }

   private final boolean tU(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 11412939173109L;
      return (Boolean)D.p(this, ix, Q[1]);
   }

   private final boolean R(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 36474867943567L;
      return (Boolean)B.p(this, ix, Q[2]);
   }

   private final boolean c(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 14506247032199L;
      return (Boolean)t.p(this, ix, Q[3]);
   }

   private final boolean G(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 114799837789923L;
      return (Boolean)p.p(this, ix, Q[4]);
   }

   private final boolean L(int var1, char var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ J;
      long jx = ix ^ 12011162924471L;
      return (Boolean)C.p(this, jx, Q[5]);
   }

   private final boolean N(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 24408141998530L;
      return (Boolean)V.p(this, ix, Q[c<"p">(13694, 6935319563626295601L ^ var1)]);
   }

   private final boolean C(int var1, char var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ J;
      long jx = ix ^ 77420694587838L;
      return (Boolean)i.p(this, jx, Q[c<"p">(2294, 5537499815187311814L ^ ix)]);
   }

   private final boolean V(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 29650693459201L;
      return (Boolean)s.p(this, ix, Q[c<"p">(16445, 6324587628287778974L ^ var1)]);
   }

   private final boolean b(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 112253278265708L;
      return (Boolean)U.p(this, ix, Q[c<"p">(19169, 7044966865952982581L ^ var1)]);
   }

   private final boolean k(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 133496247358632L;
      return (Boolean)u.p(this, ix, Q[c<"p">(21134, 366709234934148001L ^ var1)]);
   }

   private final boolean T(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 92277774302472L;
      return (Boolean)j.p(this, ix, Q[c<"p">(4054, 6224989058015207200L ^ var1)]);
   }

   private final boolean d(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 108728324590176L;
      return (Boolean)I.p(this, ix, Q[c<"p">(31019, 615119038382628562L ^ var1)]);
   }

   private final boolean X(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 45482643599896L;
      return (Boolean)d.p(this, ix, Q[c<"p">(16977, 713507513207938517L ^ var1)]);
   }

   private final boolean q(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 42331261146022L;
      return (Boolean)r.p(this, ix, Q[c<"p">(2698, 5501149339866084524L ^ var1)]);
   }

   private final Condition f(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 45570742350613L;
      return (nl)L.p(this, ix, Q[c<"p">(20543, 8899725214421028505L ^ var1)]);
   }

   private final boolean H(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 92874138648197L;
      return (Boolean)e.p(this, ix, Q[c<"p">(18691, 2002277008823228988L ^ var1)]);
   }

   private final boolean O(char var1, int var2, char var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ J;
      long jx = ix ^ 79576369817470L;
      return (Boolean)h.p(this, jx, Q[c<"p">(5305, 9145661275629444693L ^ ix)]);
   }

   private final boolean Y(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 126726125310623L;
      return (Boolean)y.p(this, ix, Q[c<"p">(5150, 2170745543378070326L ^ var1)]);
   }

   private final boolean J(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 14871763199628L;
      return (Boolean)g.p(this, ix, Q[c<"p">(18095, 8409976068968304061L ^ var1)]);
   }

   private final boolean x(short var1, short var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ J;
      long jx = ix ^ 88576165496768L;
      return (Boolean)a.p(this, jx, Q[c<"p">(17479, 2928991747790351894L ^ ix)]);
   }

   private final boolean m(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 108448675887398L;
      return (Boolean)O.p(this, ix, Q[c<"p">(7537, 60660990387931627L ^ var1)]);
   }

   private final boolean U(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 68975057847117L;
      return (Boolean)w.p(this, ix, Q[c<"p">(31887, 3876193557518652025L ^ var1)]);
   }

   private final boolean y(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 125179306718064L;
      return (Boolean)R.p(this, ix, Q[c<"p">(28075, 3224489709554463571L ^ var1)]);
   }

   private final boolean v(char var1, int var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ J;
      long jx = ix ^ 80097878319142L;
      return (Boolean)W.p(this, jx, Q[c<"p">(9805, 4068257503147600843L ^ ix)]);
   }

   private final Condition te(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 86245412129122L;
      return (nl)X.p(this, ix, Q[c<"p">(17763, 6106796544983278012L ^ var1)]);
   }

   private final boolean s(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 108542508766841L;
      return (Boolean)G.p(this, ix, Q[c<"p">(12966, 5949549249102678351L ^ var1)]);
   }

   private final boolean I(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 7177076719158L;
      return (Boolean)P.p(this, ix, Q[c<"p">(23691, 1225074764673404699L ^ var1)]);
   }

   private final boolean h(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 2655723935164L;
      return (Boolean)H.p(this, ix, Q[c<"p">(11547, 2257819791678297365L ^ var1)]);
   }

   private final boolean w(short var1, short var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ J;
      long jx = ix ^ 74994065667179L;
      return (Boolean)S.p(this, jx, Q[c<"p">(13740, 6589984506018884708L ^ ix)]);
   }

   private final Condition M(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 30680085884977L;
      return (nl)n.p(this, ix, Q[c<"p">(11247, 9159701328207083078L ^ var1)]);
   }

   private final boolean a(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 75013139568045L;
      return (Boolean)M.p(this, ix, Q[c<"p">(21276, 9049736571255614269L ^ var1)]);
   }

   private final boolean Q(int var1, long var2) {
      long ix = ((long)var1 << 32 | var2 << 32 >>> 32) ^ J;
      long jx = ix ^ 25098785442311L;
      return (Boolean)o.p(this, jx, Q[c<"p">(674, 6766545564152456511L ^ ix)]);
   }

   private final boolean r(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 97771584949881L;
      return (Boolean)Y.p(this, ix, Q[c<"p">(31833, 6153071498453507978L ^ var1)]);
   }

   private final boolean i(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 68248982883086L;
      return (Boolean)q.p(this, ix, Q[c<"p">(16100, 8078662590966601822L ^ var1)]);
   }

   private final boolean n(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 38735869561054L;
      return (Boolean)N.p(this, ix, Q[c<"p">(4862, 243597219432069045L ^ var1)]);
   }

   private final boolean tF(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 29817781591113L;
      return (Boolean)c.p(this, ix, Q[c<"p">(14583, 5560686368590629137L ^ var1)]);
   }

   private final Condition tC(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 138612209980576L;
      return (nl)F.p(this, ix, Q[c<"p">(6225, 2013335234381193589L ^ var1)]);
   }

   private final boolean A(long var1) {
      var1 = J ^ var1;
      long ix = var1 ^ 62496982735429L;
      return (Boolean)Z.p(this, ix, Q[c<"p">(22078, 7798597365900403155L ^ var1)]);
   }

   @Flow
   private final void n(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoRender.txt]
   }

   @Flow
   private final void V(SignTextRenderEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoRender.txt]
   }

   @Flow
   private final void r(RenderArmorEvent var1) {
      long ix = J ^ 56542302600319L;
      long i1 = ix ^ 39922795752027L;
      int jx = (int)((ix ^ 39922795752027L) >>> 48);
      int k = (int)((ix ^ 39922795752027L) << 16 >>> 48);
      int l = (int)(i1 << 32 >>> 32);

      try {
         if (this.x((short)jx, (short)k, l)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 8121981267462024396L, ix);
      }
   }

   @Flow
   private final void p(MapRenderEvent var1) {
      long ix = J ^ 107129114978917L;
      long jx = ix ^ 108830485409324L;

      try {
         if (this.a(jx)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -1824730891516577066L, ix);
      }
   }

   @Flow
   private final void P(RenderFireOverlayEvent var1) {
      long ix = J ^ 134681319454769L;
      long jx = ix ^ 48257172766743L;

      try {
         if (this.N(jx)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 3817183310092380290L, ix);
      }
   }

   @Flow
   private final void T(WeatherRenderEvent var1) {
      long ix = J ^ 116769884573194L;
      long i1 = ix ^ 116186531195781L;
      int jx = (int)((ix ^ 116186531195781L) >>> 48);
      int k = (int)((ix ^ 116186531195781L) << 16 >>> 48);
      int l = (int)(i1 << 32 >>> 32);

      try {
         if (this.w((short)jx, (short)k, l)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -9024567478041010503L, ix);
      }
   }

   @Flow
   private final void e(RenderUnderwaterOverlayEvent var1) {
      long ix = J ^ 77374659700996L;
      long i1 = ix ^ 78728375234910L;
      int jx = (int)((ix ^ 78728375234910L) >>> 32);
      int k = (int)((ix ^ 78728375234910L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);

      try {
         if (this.C(jx, (char)k, l)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 2723666076921772471L, ix);
      }
   }

   @Flow
   private final void U(RenderGuiBackgroundEvent var1) {
      long ix = J ^ 115656165406113L;
      long jx = ix ^ 137928082757965L;

      try {
         if (this.T(jx)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -5086454371776420590L, ix);
      }
   }

   @Flow
   private final void h(RenderInWallOverlayEvent var1) {
      long ix = J ^ 128630689612728L;
      long jx = ix ^ 45793020010333L;

      try {
         if (this.V(jx)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -3499202902992301301L, ix);
      }
   }

   @Flow
   private final void q(DarknessEffectEvent var1) {
      long ix = J ^ 108423147292332L;
      long jx = ix ^ 6641758166934L;

      try {
         if (this.n(jx)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 748797237458441759L, ix);
      }
   }

   @Flow
   private final void r(RenderSpawnerEntityEvent var1) {
      long ix = J ^ 36025512134141L;
      int jx = (int)((ix ^ 125055134096926L) >>> 32);
      long k = (ix ^ 125055134096926L) << 32 >>> 32;

      try {
         if (this.Q(jx, k)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -8559934137267022514L, ix);
      }
   }

   @Flow
   private final void X(NauseaRenderEvent var1) {
      long ix = J ^ 68027235446754L;
      long jx = ix ^ 31243383119722L;

      try {
         if (this.b(jx)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 2533868922543488849L, ix);
      }
   }

   @Flow
   private final void S(StatusEffectsRenderEvent var1) {
      long ix = J ^ 107465776628493L;
      long jx = ix ^ 7961221995110L;

      try {
         if (this.R(jx)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1136385123191493566L, ix);
      }
   }

   @Flow
   private final void i(RenderPortalOverlayEvent var1) {
      long ix = J ^ 91371641852076L;
      long jx = ix ^ 137294216331179L;

      try {
         if (this.G(jx)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 6657572150195404831L, ix);
      }
   }

   @Flow
   private final void Z(RenderVignetteOverlayEvent var1) {
      long ix = J ^ 134817910062028L;
      long jx = ix ^ 52778624018351L;

      try {
         if (this.c(jx)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 8576079780280822655L, ix);
      }
   }

   @Flow
   private final void b(ScoreBoardRenderEvent var1) {
      long ix = J ^ 92902830781662L;
      long jx = ix ^ 124456611753818L;

      try {
         if (this.d(jx)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 4041547442289976429L, ix);
      }
   }

   @Flow
   private final void q(ItemNameRenderEvent var1) {
      long ix = J ^ 52699412540492L;
      long jx = ix ^ 71603281006512L;

      try {
         if (this.X(jx)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -6880358469645583105L, ix);
      }
   }

   @Flow
   private final void O(RenderFireOnEntityEvent var1) {
      long ix = J ^ 101814156383299L;
      long jx = ix ^ 74603401235422L;

      try {
         if (this.r(jx)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2843041182484740880L, ix);
      }
   }

   @Flow
   private final void e(BossBarRenderEvent var1) {
      long ix = J ^ 87400615717987L;
      long i1 = ix ^ 2463743363120L;
      int jx = (int)((ix ^ 2463743363120L) >>> 32);
      int k = (int)((ix ^ 2463743363120L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);

      try {
         if (this.L(jx, (char)k, l)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 2354097273640074448L, ix);
      }
   }

   @Flow
   private final void o(HurtTiltEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoRender.txt]
   }

   @Flow
   private final void W(EntityAlphaEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoRender.txt]
   }

   @Flow
   private final void c(RenderParticleEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoRender.txt]
   }

   @Flow
   private final void V(ShouldRenderEntityEvent var1) {
      long ix = J ^ 76751019825705L;
      int jx = (int)((ix ^ 29400577822054L) >>> 32);
      long k = (ix ^ 29400577822054L) << 32 >>> 32;

      try {
         if (this.P(jx, var1.getEntity(), k)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2962976789268608358L, ix);
      }
   }

   @Flow
   private final void J(RenderNameTagEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoRender.txt]
   }

   @Flow
   private final void M(GetFogBufferEvent var1) {
      long ix = J ^ 102961709108205L;
      long jx = ix ^ 1195669014080L;

      try {
         if (this.tF(jx)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -4096731781817443490L, ix);
      }
   }

   @Flow
   private final void G(GetFogModifierEvent var1) {
      long ix = J ^ 76120054231321L;
      long jx = ix ^ 136329402774613L;

      try {
         if (this.k(jx)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -157233762283429462L, ix);
      }
   }

   @Flow
   public final void T(@NotNull Render3DEvent var1) {
      long ix = J ^ 29720992216334L;
      long j1 = ix ^ 94239100139123L;
      int jx = (int)((ix ^ 94239100139123L) >>> 32);
      int k = (int)((ix ^ 94239100139123L) << 32 >>> 48);
      int l = (int)(j1 << 48 >>> 48);
      Module[] a_71 = xm.a<"m">(-469937067682110814L, ix);
      Intrinsics.checkNotNullParameter(var1, b<"o">(21633, 5026748904310972115L ^ ix));
      Module[] a_7 = a_71;
      GofraState.INSTANCE.setShouldRender(this.t(jx, k, (char)l));
      if (a_7 != null) {
         int i1 = xm.a<"m">(-488567618646618333L, ix);
         xm.a<"m">(++i1, -446959991570730792L, ix);
      }
   }

   private final boolean P(int param1, Object param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoRender.txt]
   }

   private final boolean t(int param1, int param2, char param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoRender.txt]
   }

   static {
      long l1 = J ^ 10659889615482L;
      long i2 = l1 ^ 113726576783499L;
      long k5 = l1 ^ 136726136828144L;
      int j2 = (int)((l1 ^ 136726136828144L) >>> 48);
      int k2 = (int)((l1 ^ 136726136828144L) << 16 >>> 32);
      int l2 = (int)(k5 << 48 >>> 48);
      long i3 = l1 ^ 471791717116L;
      long j3 = l1 ^ 94532368855983L;
      long k3 = l1 ^ 44331570310191L;
      long l3 = l1 ^ 107812873368036L;
      long i4 = l1 ^ 52829713897278L;
      long j4 = l1 ^ 35585268321500L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[119];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/NoRender/2.txt>";
      int k1 = 14301 /* encrypted table #0, raw/blobs/NoRender/0.txt */;
      char c0 = 16;
      int k4 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++k4, k4 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((k4 += c0) >= k1) {
                     ab = astring;
                     fb = new String[119];
                     mb = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[67];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/NoRender/3.txt>";
                     int k = 2188 /* encrypted table #1, raw/blobs/NoRender/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int l4 = jx++;
                        long i5 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = i5;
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
                           long j5 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[l4] = j5;
                                 if (b0 >= k) {
                                    hb = along;
                                    lb = new Integer[67];
                                    KProperty[] akproperty = new KProperty[c<"p">(2779, 3257903093708400910L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(25269, 2080484496507588528L ^ l1), b<"o">(3860, 2743929515653079666L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(29886, 3659040197404678590L ^ l1), b<"o">(19540, 6909302043244814666L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(15718, 6385057070520504359L ^ l1), b<"o">(9269, 7651415201997195615L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(25638, 3067421343466965302L ^ l1), b<"o">(12040, 2370467038011523661L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(30505, 4376630950346381829L ^ l1), b<"o">(28012, 3773219613303455857L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(19873, 4513395910090383523L ^ l1), b<"o">(13002, 3873460397135175587L ^ l1), 0
                                    );
                                    akproperty[c<"p">(2428, 2500965915269573257L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(4392, 4157226923617795127L ^ l1), b<"o">(23623, 4670094352338415901L ^ l1), 0
                                    );
                                    akproperty[c<"p">(22745, 4636921896413068054L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(947, 3133818601301716666L ^ l1), b<"o">(12864, 2375678348534030097L ^ l1), 0
                                    );
                                    akproperty[c<"p">(3761, 1487388506656943478L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(32204, 7988393031975391407L ^ l1), b<"o">(15126, 4482387024205223440L ^ l1), 0
                                    );
                                    akproperty[c<"p">(28971, 8597270795297837783L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(15576, 3919642922563015161L ^ l1), b<"o">(26720, 6492967390794073376L ^ l1), 0
                                    );
                                    akproperty[c<"p">(18041, 8167874428977210813L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(11898, 664768576880870225L ^ l1), b<"o">(27302, 362628291434334168L ^ l1), 0
                                    );
                                    akproperty[c<"p">(18755, 1392621738854968031L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(19516, 2662882437678621002L ^ l1), b<"o">(7215, 8220283979460096327L ^ l1), 0
                                    );
                                    akproperty[c<"p">(23913, 8028422067723828982L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(15843, 6584971752132219135L ^ l1), b<"o">(8326, 4179256699322568083L ^ l1), 0
                                    );
                                    akproperty[c<"p">(6478, 6627617117799889564L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(22178, 2667810013449812865L ^ l1), b<"o">(19726, 4526657756079972418L ^ l1), 0
                                    );
                                    akproperty[c<"p">(30304, 3550976171817194881L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(1273, 4518427732022602211L ^ l1), b<"o">(5197, 2484554772645591352L ^ l1), 0
                                    );
                                    akproperty[c<"p">(30021, 2075936139993241223L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(27147, 4170978432401033001L ^ l1), b<"o">(1185, 1696473979703962021L ^ l1), 0
                                    );
                                    akproperty[c<"p">(16042, 6378628310506413405L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(30443, 8277923787774876548L ^ l1), b<"o">(15684, 6437024000927830095L ^ l1), 0
                                    );
                                    akproperty[c<"p">(25735, 5750821799382206287L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(18780, 5900091994374693912L ^ l1), b<"o">(13002, 7159387736071675842L ^ l1), 0
                                    );
                                    akproperty[c<"p">(20669, 1220469813516301171L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(16204, 3575219699363615256L ^ l1), b<"o">(10718, 4373905538293662861L ^ l1), 0
                                    );
                                    akproperty[c<"p">(19794, 1918838471007563400L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(28835, 9170974026535493072L ^ l1), b<"o">(3309, 4812564510833189297L ^ l1), 0
                                    );
                                    akproperty[c<"p">(8391, 8101288476585329453L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(18935, 996328301935289513L ^ l1), b<"o">(30862, 2624029120859428280L ^ l1), 0
                                    );
                                    akproperty[c<"p">(13869, 2989521212963460603L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(27300, 4111537694351706097L ^ l1), b<"o">(6768, 6380079546612168517L ^ l1), 0
                                    );
                                    akproperty[c<"p">(15207, 8144627097009592467L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(17937, 6767371046061468515L ^ l1), b<"o">(11301, 4235392441458655552L ^ l1), 0
                                    );
                                    akproperty[c<"p">(25456, 3321976577973960856L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(377, 841663088092589162L ^ l1), b<"o">(7089, 4573490314599413393L ^ l1), 0
                                    );
                                    akproperty[c<"p">(5952, 6051343188279833784L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(27488, 8166811133804758585L ^ l1), b<"o">(876, 8030949514846514804L ^ l1), 0
                                    );
                                    akproperty[c<"p">(26982, 1231612676872817283L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(10612, 4364081162816750709L ^ l1), b<"o">(18765, 5957216236355839025L ^ l1), 0
                                    );
                                    akproperty[c<"p">(19471, 4881560193755344851L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(4655, 7803144268353945440L ^ l1), b<"o">(6140, 1476384508512254596L ^ l1), 0
                                    );
                                    akproperty[c<"p">(28713, 8818051433156924367L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(14704, 9142639187952997380L ^ l1), b<"o">(30036, 3568845836413982773L ^ l1), 0
                                    );
                                    akproperty[c<"p">(14506, 6106171763023682400L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(16780, 4657262259430255807L ^ l1), b<"o">(31449, 8603540975448479741L ^ l1), 0
                                    );
                                    akproperty[c<"p">(10358, 8468374856495827846L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(4017, 3567883402546717376L ^ l1), b<"o">(24015, 1319464511136624813L ^ l1), 0
                                    );
                                    akproperty[c<"p">(16590, 2925099352133526291L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(17553, 8550825628432755124L ^ l1), b<"o">(29618, 7198880887128481535L ^ l1), 0
                                    );
                                    akproperty[c<"p">(3043, 5289264099886999598L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(6240, 6958649520373183818L ^ l1), b<"o">(4280, 1874483156633009591L ^ l1), 0
                                    );
                                    akproperty[c<"p">(15461, 1763664762715611043L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(14997, 2903863022246631390L ^ l1), b<"o">(27587, 5844893349419763428L ^ l1), 0
                                    );
                                    akproperty[c<"p">(4900, 4598842937188856006L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(26433, 1554897712198142487L ^ l1), b<"o">(5853, 5818915210966449075L ^ l1), 0
                                    );
                                    akproperty[c<"p">(27393, 9223344895155587304L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(20575, 9198072331137809749L ^ l1), b<"o">(32217, 207839390317793425L ^ l1), 0
                                    );
                                    akproperty[c<"p">(22399, 411797586992755841L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(8554, 5685031521442008120L ^ l1), b<"o">(9194, 5317592650452504199L ^ l1), 0
                                    );
                                    akproperty[c<"p">(15521, 1946190997531795277L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(29368, 6452800860443926496L ^ l1), b<"o">(23387, 4741875031126210155L ^ l1), 0
                                    );
                                    akproperty[c<"p">(18847, 6001505280763947596L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(9781, 4306289096787331959L ^ l1), b<"o">(26449, 2961188273803446806L ^ l1), 0
                                    );
                                    akproperty[c<"p">(19156, 6995284869343471924L ^ l1)] = new PropertyReference1Impl(
                                       NoRender.class, b<"o">(21493, 3127329879373512418L ^ l1), b<"o">(15027, 7016408146124969939L ^ l1), 0
                                    );
                                    Q = akproperty;
                                    T = new NoRender(k3);
                                    v = SettingFactory.f(T, b<"o">(22388, 4437063903238126135L ^ l1), ConditionMode.BOOLS, null, 4, j4, null);
                                    D = SettingFactory.r(
                                       T,
                                       b<"o">(577, 2298339996461903726L ^ l1),
                                       true,
                                       T.S((short)j2, k2, (char)l2),
                                       null,
                                       c<"p">(16445, 6324524011313587196L ^ l1),
                                       l3,
                                       null
                                    );
                                    B = SettingFactory.r(
                                       T,
                                       b<"o">(28070, 7513616382690115745L ^ l1),
                                       false,
                                       T.S((short)j2, k2, (char)l2),
                                       null,
                                       c<"p">(16445, 6324524011313587196L ^ l1),
                                       l3,
                                       null
                                    );
                                    t = SettingFactory.r(
                                       T,
                                       b<"o">(1215, 2621986183398107537L ^ l1),
                                       true,
                                       T.S((short)j2, k2, (char)l2),
                                       null,
                                       c<"p">(16445, 6324524011313587196L ^ l1),
                                       l3,
                                       null
                                    );
                                    p = SettingFactory.r(
                                       T,
                                       b<"o">(27672, 2289373542020956485L ^ l1),
                                       true,
                                       T.S((short)j2, k2, (char)l2),
                                       null,
                                       c<"p">(16445, 6324524011313587196L ^ l1),
                                       l3,
                                       null
                                    );
                                    C = SettingFactory.r(
                                       T,
                                       b<"o">(9717, 3137781499854129383L ^ l1),
                                       false,
                                       T.S((short)j2, k2, (char)l2),
                                       null,
                                       c<"p">(16445, 6324524011313587196L ^ l1),
                                       l3,
                                       null
                                    );
                                    V = SettingFactory.r(
                                       T,
                                       b<"o">(31712, 7703939138216187551L ^ l1),
                                       false,
                                       T.S((short)j2, k2, (char)l2),
                                       null,
                                       c<"p">(16445, 6324524011313587196L ^ l1),
                                       l3,
                                       null
                                    );
                                    i = SettingFactory.r(
                                       T,
                                       b<"o">(91, 1156888265751997770L ^ l1),
                                       false,
                                       T.S((short)j2, k2, (char)l2),
                                       null,
                                       c<"p">(16445, 6324524011313587196L ^ l1),
                                       l3,
                                       null
                                    );
                                    s = SettingFactory.r(
                                       T,
                                       b<"o">(4789, 715749510560366542L ^ l1),
                                       false,
                                       T.S((short)j2, k2, (char)l2),
                                       null,
                                       c<"p">(16445, 6324524011313587196L ^ l1),
                                       l3,
                                       null
                                    );
                                    U = SettingFactory.r(
                                       T,
                                       b<"o">(1113, 7624298317083978097L ^ l1),
                                       false,
                                       T.S((short)j2, k2, (char)l2),
                                       null,
                                       c<"p">(16445, 6324524011313587196L ^ l1),
                                       l3,
                                       null
                                    );
                                    u = SettingFactory.r(
                                       T,
                                       b<"o">(20825, 8322712827308407872L ^ l1),
                                       false,
                                       T.S((short)j2, k2, (char)l2),
                                       null,
                                       c<"p">(16445, 6324524011313587196L ^ l1),
                                       l3,
                                       null
                                    );
                                    j = SettingFactory.r(
                                       T,
                                       b<"o">(15438, 6302772035974992227L ^ l1),
                                       true,
                                       T.S((short)j2, k2, (char)l2),
                                       null,
                                       c<"p">(16445, 6324524011313587196L ^ l1),
                                       l3,
                                       null
                                    );
                                    I = SettingFactory.r(
                                       T,
                                       b<"o">(22651, 2056820442283341087L ^ l1),
                                       true,
                                       T.S((short)j2, k2, (char)l2),
                                       null,
                                       c<"p">(16445, 6324524011313587196L ^ l1),
                                       l3,
                                       null
                                    );
                                    d = SettingFactory.r(
                                       T,
                                       b<"o">(21318, 826314491591818868L ^ l1),
                                       false,
                                       T.S((short)j2, k2, (char)l2),
                                       null,
                                       c<"p">(16445, 6324524011313587196L ^ l1),
                                       l3,
                                       null
                                    );
                                    r = SettingFactory.r(
                                       T,
                                       b<"o">(12941, 163382564223819764L ^ l1),
                                       false,
                                       T.S((short)j2, k2, (char)l2),
                                       null,
                                       c<"p">(16445, 6324524011313587196L ^ l1),
                                       l3,
                                       null
                                    );
                                    L = SettingFactory.f(T, b<"o">(29594, 506857461397774070L ^ l1), ConditionMode.BOOLS, null, 4, j4, null);
                                    e = SettingFactory.r(
                                       T, b<"o">(27217, 8949585051066844997L ^ l1), false, T.f(i2), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null
                                    );
                                    h = SettingFactory.r(
                                       T, b<"o">(19944, 9157230929961902271L ^ l1), false, T.f(i2), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null
                                    );
                                    y = SettingFactory.r(
                                       T, b<"o">(24579, 8715771824261025037L ^ l1), false, T.f(i2), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null
                                    );
                                    g = SettingFactory.r(T, b<"o">(805, 15592407367822888L ^ l1), false, T.f(i2), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null);
                                    a = SettingFactory.r(
                                       T, b<"o">(30989, 1039365086118696029L ^ l1), false, T.f(i2), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null
                                    );
                                    O = SettingFactory.r(
                                       T, b<"o">(24924, 228493437141208173L ^ l1), false, T.f(i2), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null
                                    );
                                    w = SettingFactory.r(
                                       T, b<"o">(21339, 7698529781792603665L ^ l1), false, T.f(i2), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null
                                    );
                                    R = SettingFactory.r(
                                       T, b<"o">(19317, 3695038141325403663L ^ l1), false, T.f(i2), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null
                                    );
                                    W = SettingFactory.r(
                                       T, b<"o">(8023, 4514451886079160880L ^ l1), false, T.f(i2), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null
                                    );
                                    X = SettingFactory.f(T, b<"o">(27873, 2866128219429683631L ^ l1), ConditionMode.BOOLS, null, 4, j4, null);
                                    G = SettingFactory.r(
                                       T, b<"o">(3759, 798813635483444184L ^ l1), true, T.te(i3), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null
                                    );
                                    P = SettingFactory.r(
                                       T, b<"o">(30944, 5859607350207403430L ^ l1), false, T.te(i3), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null
                                    );
                                    H = SettingFactory.r(
                                       T, b<"o">(4165, 2749608451872832841L ^ l1), true, T.te(i3), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null
                                    );
                                    S = SettingFactory.r(
                                       T, b<"o">(7421, 1957162797767668198L ^ l1), false, T.te(i3), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null
                                    );
                                    n = SettingFactory.f(T, b<"o">(8120, 2255206860203373267L ^ l1), ConditionMode.BOOLS, null, 4, j4, null);
                                    M = SettingFactory.r(
                                       T, b<"o">(22960, 6167453963234899183L ^ l1), false, T.M(j3), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null
                                    );
                                    o = SettingFactory.r(
                                       T, b<"o">(14496, 743179441029453307L ^ l1), false, T.M(j3), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null
                                    );
                                    Y = SettingFactory.r(
                                       T, b<"o">(5866, 1952127582034115491L ^ l1), true, T.M(j3), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null
                                    );
                                    q = SettingFactory.r(
                                       T, b<"o">(28973, 5270821524556962862L ^ l1), false, T.M(j3), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null
                                    );
                                    N = SettingFactory.r(
                                       T, b<"o">(21207, 7351945508354326496L ^ l1), false, T.M(j3), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null
                                    );
                                    c = SettingFactory.r(
                                       T, b<"o">(1494, 2737392725748590784L ^ l1), false, T.M(j3), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null
                                    );
                                    F = SettingFactory.f(T, b<"o">(8301, 5629504865488964893L ^ l1), ConditionMode.BOOLS, null, 4, j4, null);
                                    Z = SettingFactory.r(
                                       T, b<"o">(15342, 6779812010077198023L ^ l1), true, T.tC(i4), null, c<"p">(16445, 6324524011313587196L ^ l1), l3, null
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l4] = j5;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u00b9\u00cf\u00bf\u00da0S{\u00eb\u00af^_|\u001b\u0099E\u00f8";
                                 k = "\u00b9\u00cf\u00bf\u00da0S{\u00eb\u00af^_|\u001b\u0099E\u00f8".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l4 = jx++;
                           i5 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b4 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(k4);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k4 += c0) < k1) {
                     c0 = s1.charAt(k4);
                     continue label54;
                  }

                  s1 = "\u001a\bg\u00a2\u0000\u0014\n!f\u00ee\u00e2\u00a9m\u00c0v\u00a4W\u008bX\u009e\u00af\u00da\u00bc\u00b5\u0018\u00eb\u00ac\u00e4\u00e4\u0096\u001f\u00a1\b6\u00cf\u008fm\u00b3|\u000ek\u00b4\u00de\u001a\u001a\u00f5\u009c=\u0001";
                  k1 = "\u001a\bg\u00a2\u0000\u0014\n!f\u00ee\u00e2\u00a9m\u00c0v\u00a4W\u008bX\u009e\u00af\u00da\u00bc\u00b5\u0018\u00eb\u00ac\u00e4\u00e4\u0096\u001f\u00a1\b6\u00cf\u008fm\u00b3|\u000ek\u00b4\u00de\u001a\u001a\u00f5\u009c=\u0001"
                     .length();
                  c0 = 24;
                  k4 = -1;
            }

            s2 = s1.substring(++k4, k4 + c0);
            b1 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 12996;
      if (fb[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])gb.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               gb.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/rf", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = ab[ix].getBytes("ISO-8859-1");
         fb[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return fb[ix];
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
         throw new RuntimeException("su/catlean/rf" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 15450;
      if (lb[ix] == null) {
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
         long jx = hb[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])mb.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               mb.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/rf", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         lb[ix] = k;
      }

      return lb[ix];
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
         throw new RuntimeException("su/catlean/rf" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
