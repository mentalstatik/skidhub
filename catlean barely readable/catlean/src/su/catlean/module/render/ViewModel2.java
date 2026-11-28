package su.catlean.module.render;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.MainTarget;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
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
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.renderer.DynamicUniformStorage;
import net.minecraft.world.phys.Vec2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.GofraState;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.FrameBufferEvent;
import su.catlean.event.events.render.PostRenderHandEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.event.events.render.RenderHandEvent;
import su.catlean.model.t;
import su.catlean.module.Module;
import su.catlean.net.su;
import su.catlean.render.dj;
import su.catlean.render.dr;
import su.catlean.render.wg;
import su.catlean.render.zh;
import su.catlean.render.zk;

public final class ViewModel2 extends Module {
   @NotNull
   public static final ViewModel2 B;
   static final KProperty[] Q;
   @NotNull
   private static final EnumSetting s;
   @NotNull
   private static final ColorSetting T;
   @NotNull
   private static final BoolSetting v;
   @NotNull
   private static final FloatSetting S;
   @NotNull
   private static final BoolSetting D;
   @NotNull
   private static final FloatSetting t;
   @NotNull
   private static final FloatSetting g;
   @NotNull
   private static final FloatSetting w;
   @NotNull
   private static final FloatSetting H;
   @NotNull
   private static final EnumSetting O;
   @NotNull
   private static final ColorSetting L;
   @NotNull
   private static final IntSetting I;
   @NotNull
   private static final FloatSetting P;
   @NotNull
   private static final FloatSetting y;
   @NotNull
   private static final FloatSetting d;
   @NotNull
   private static final FloatSetting i;
   @NotNull
   private static final FloatSetting G;
   @Nullable
   private static MainTarget u;
   @Nullable
   private static MainTarget M;
   @Nullable
   private static MainTarget C;
   private static boolean a;
   private static boolean r;
   @NotNull
   private static final float[] U;
   private static int Y;
   private static int[] Z;
   private static final long c = xf.a(2461473128671147996L, 7973678849542689773L, MethodHandles.lookup().lookupClass()).a(39950738121247L);
   private static final String[] e;
   private static final String[] h;
   private static final Map j = new HashMap(13);
   private static final long[] n;
   private static final Integer[] o;
   private static final Map p;

   private ViewModel2(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 96181340106134L;
      super(b<"a">(9311, 6251921711166717191L ^ var1), SubCategories.M(), null, ix, 4, null);
   }

   private final kl M(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 47796218123329L;
      return (kl)s.p(this, ix, Q[0]);
   }

   private final void k(int var1, int var2, kl var3, int var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ c;
      long jx = ix ^ 75482699086745L;
      s.E(this, jx, Q[0], var3);
   }

   private final Color G(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 122948692194226L;
      return (Color)T.p(this, ix, Q[1]);
   }

   private final void v(short var1, int var2, Color var3, short var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ c;
      long jx = ix ^ 30449683300388L;
      T.E(this, jx, Q[1], var3);
   }

   private final boolean L(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 76468905507981L;
      return (Boolean)v.p(this, ix, Q[2]);
   }

   private final void i(boolean var1, long var2) {
      var2 = c ^ var2;
      long ix = var2 ^ 56501133671678L;
      v.E(this, ix, Q[2], var1);
   }

   private final float b(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 20351998691558L;
      return ((Number)S.p(this, ix, Q[3])).floatValue();
   }

   private final void h(float var1, long var2) {
      var2 = c ^ var2;
      long ix = var2 ^ 1489884906273L;
      S.E(this, ix, Q[3], var1);
   }

   private final boolean a(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 85237783408205L;
      return (Boolean)D.p(this, ix, Q[4]);
   }

   private final void R(long var1, boolean var3) {
      var1 = c ^ var1;
      long ix = var1 ^ 92277014887292L;
      D.E(this, ix, Q[4], var3);
   }

   private final float r(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 121701085158127L;
      return ((Number)t.p(this, ix, Q[5])).floatValue();
   }

   private final void x(long var1, float var3) {
      var1 = c ^ var1;
      long ix = var1 ^ 97881246139143L;
      t.E(this, ix, Q[5], var3);
   }

   private final float t(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 52575548574627L;
      return ((Number)g.p(this, ix, Q[c<"z">(8845, 1362452854327396465L ^ var1)])).floatValue();
   }

   private final void d(float var1, long var2) {
      var2 = c ^ var2;
      long ix = var2 ^ 1089691713403L;
      g.E(this, ix, Q[c<"z">(8845, 1362437549883881765L ^ var2)], var1);
   }

   private final float O(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 69110421174449L;
      return ((Number)w.p(this, ix, Q[c<"z">(16834, 5391281820998277183L ^ var1)])).floatValue();
   }

   private final void g(long var1, float var3) {
      var1 = c ^ var1;
      long ix = var1 ^ 62315672749434L;
      w.E(this, ix, Q[c<"z">(16834, 5391293670087139448L ^ var1)], var3);
   }

   private final float f(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 103568789002111L;
      return ((Number)H.p(this, ix, Q[c<"z">(25054, 1288624778563475435L ^ var1)])).floatValue();
   }

   private final void S(long var1, float var3) {
      var1 = c ^ var1;
      long ix = var1 ^ 4619878763881L;
      H.E(this, ix, Q[c<"z">(32246, 5010478986084242504L ^ var1)], var3);
   }

   private final d5 n(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 10643207015443L;
      return (d5)O.p(this, ix, Q[c<"z">(8869, 5488078437408051198L ^ var1)]);
   }

   private final void c(d5 var1, long var2) {
      var2 = c ^ var2;
      long ix = var2 ^ 50156524951311L;
      O.E(this, ix, Q[c<"z">(1135, 4223976482939631551L ^ var2)], var1);
   }

   private final Color S(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 35897898822590L;
      return (Color)L.p(this, ix, Q[c<"z">(255, 4565128502492858895L ^ var1)]);
   }

   private final void y(Color var1, long var2) {
      var2 = c ^ var2;
      long ix = var2 ^ 40811501222665L;
      L.E(this, ix, Q[c<"z">(255, 4565115824398360372L ^ var2)], var1);
   }

   private final int c(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 139558772628655L;
      return ((Number)I.p(this, ix, Q[c<"z">(15059, 4680143336480540454L ^ var1)])).intValue();
   }

   private final void X(int var1, long var2) {
      var2 = c ^ var2;
      long ix = var2 ^ 14333985457399L;
      I.E(this, ix, Q[c<"z">(15059, 4680180394510752498L ^ var2)], var1);
   }

   private final float U(int var1, char var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 48000995247874L;
      return ((Number)P.p(this, jx, Q[c<"z">(19381, 6871926438781971943L ^ ix)])).floatValue();
   }

   private final void n(long var1, float var3) {
      var1 = c ^ var1;
      long ix = var1 ^ 89979304920160L;
      P.E(this, ix, Q[c<"z">(4739, 2098112207333356090L ^ var1)], var3);
   }

   private final float C(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 118464253495535L;
      return ((Number)y.p(this, ix, Q[c<"z">(17493, 1248707897991704051L ^ var1)])).floatValue();
   }

   private final void W(long var1, float var3) {
      var1 = c ^ var1;
      long ix = var1 ^ 66762791644387L;
      y.E(this, ix, Q[c<"z">(24095, 887046933298320948L ^ var1)], var3);
   }

   private final float A(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 55435066206227L;
      return ((Number)d.p(this, ix, Q[c<"z">(31844, 1903845869086995750L ^ var1)])).floatValue();
   }

   private final void T(long var1, float var3) {
      var1 = c ^ var1;
      long ix = var1 ^ 68764417084829L;
      d.E(this, ix, Q[c<"z">(18252, 7735094391216483858L ^ var1)], var3);
   }

   private final float R(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 118814822141669L;
      return ((Number)i.p(this, ix, Q[c<"z">(23500, 8422411354301314153L ^ var1)])).floatValue();
   }

   private final void B(long var1, float var3) {
      var1 = c ^ var1;
      long ix = var1 ^ 90740188613416L;
      i.E(this, ix, Q[c<"z">(16799, 6838912629195861625L ^ var1)], var3);
   }

   private final float V(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 92970387763409L;
      return ((Number)G.p(this, ix, Q[c<"z">(5194, 1640286020718626253L ^ var1)])).floatValue();
   }

   private final void D(long var1, float var3) {
      var1 = c ^ var1;
      long ix = var1 ^ 122175289682886L;
      G.E(this, ix, Q[c<"z">(5194, 1640257844391238486L ^ var1)], var3);
   }

   @Flow
   private final void C(FrameBufferEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ViewModel2.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/ViewModel2.txt]
   @Flow(
      priority = -10
   )
   private final void R(RenderHandEvent var1) {
      long ix = c ^ 21259559275103L;
      String sx = xm.a<"m">(248854767936409953L, ix);

      label33: {
         label32: {
            boolean flag;
            label31: {
               try {
                  flag = r;
                  if (sx != null) {
                     break label31;
                  }

                  if (r) {
                     break label32;
                  }
               } catch (NumberFormatException numberformatexception3) {
                  throw xm.a<"m">(numberformatexception3, 229755435136985753L, ix);
               }

               flag = a;
            }

            try {
               if (!flag) {
                  break label33;
               }
            } catch (NumberFormatException numberformatexception2) {
               throw xm.a<"m">(numberformatexception2, 229755435136985753L, ix);
            }
         }

         try {
            var1.cancel();
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, 229755435136985753L, ix);
         }
      }

      try {
         ;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 229755435136985753L, ix);
      }
   }

   @Flow(
      priority = -10
   )
   private final void F(PostRenderHandEvent var1) {
      long ix = c ^ 61943469771667L;
      long jx = ix ^ 37156086205704L;
      long l5 = ix ^ 92715290484085L;
      int k = (int)((ix ^ 92715290484085L) >>> 32);
      int l = (int)((ix ^ 92715290484085L) << 32 >>> 48);
      int i1 = (int)(l5 << 48 >>> 48);
      long j1 = ix ^ 19058149949592L;
      long k1 = ix ^ 47780259097254L;
      long l1 = ix ^ 120364278878865L;
      long i2 = ix ^ 130107429869156L;
      long j2 = ix ^ 85281220653668L;
      long k2 = ix ^ 117896535592087L;
      long l2 = ix ^ 71613910065862L;
      long i3 = ix ^ 64281202910970L;
      long j3 = ix ^ 104852200944073L;
      long k3 = ix ^ 22286384927384L;
      long l3 = ix ^ 118100889475042L;
      long i4 = ix ^ 17767586507205L;
      long j4 = ix ^ 21944413295762L;
      long k4 = ix ^ 92919523135030L;
      long l4 = ix ^ 1199916992216L;
      long i5 = ix ^ 55521453028410L;
      long j5 = ix ^ 88149327122900L;
      long k5 = ix ^ 93369834204352L;
      String sx = xm.a<"m">(-9027404891920101203L, ix);

      MainTarget maintarget;
      label36: {
         try {
            maintarget = u;
            if (sx != null) {
               break label36;
            }

            if (u == null) {
               return;
            }
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, -9008208218014897323L, ix);
         }

         maintarget = M;
      }

      label28: {
         try {
            if (sx != null) {
               break label28;
            }

            if (maintarget == null) {
               return;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -9008208218014897323L, ix);
         }

         maintarget = C;
      }

      if (maintarget != null) {
         GofraState.INSTANCE.setModifyBuffer(false);
         r = false;
         CommandEncoder commandencoder = RenderSystem.getDevice().createCommandEncoder();
         GpuTexture gputexture = lz.B(l3).gameRenderer.mainRenderTarget().getDepthTexture();
         Intrinsics.checkNotNull(gputexture);
         commandencoder.clearDepthTexture(gputexture, 0.0);
         this.N(k2, null);
         GofraState.INSTANCE.setModifyBuffer(true);
         r = true;
         kl kl = this.M(k4);
         Color color = this.G(i4);
         MainTarget maintarget1 = u;
         Intrinsics.checkNotNull(u);
         MainTarget maintarget2 = M;
         Intrinsics.checkNotNull(M);
         this.G(
            kl,
            color,
            maintarget1,
            maintarget2,
            this.L(i3),
            k5,
            this.a(i5),
            this.r(j1),
            this.t(j5),
            this.O(l2),
            this.f(jx),
            this.n(i2).ordinal(),
            this.G(i4),
            this.S(j3),
            this.c(l4),
            this.U(k, (char)l, (short)i1),
            this.C(k3),
            this.A(j2),
            this.R(j4),
            this.V(k1),
            this.b(l1)
         );
         r = false;
         GofraState.INSTANCE.setModifyBuffer(false);
      }
   }

   @Flow(
      priority = -10
   )
   public final void L(@NotNull Render3DEvent var1) {
      long ix = c ^ 17707692588106L;
      long jx = ix ^ 74171386510158L;
      long j1 = ix ^ 20024307656580L;
      int k = (int)((ix ^ 20024307656580L) >>> 56);
      int l = (int)((ix ^ 20024307656580L) << 8 >>> 32);
      int i1 = (int)(j1 << 40 >>> 40);
      xm.a<"m">(8458076041473189748L, ix);
      Intrinsics.checkNotNullParameter(var1, b<"a">(12667, 8896632290023133751L ^ ix));
      GofraState.INSTANCE.setModifyBuffer(true);

      try {
         r = true;
         this.Q((byte)k, l, i1);
         this.N(jx, u);
         r = false;
         GofraState.INSTANCE.setModifyBuffer(false);
         if (xm.a<"m">(8441938052804840045L, ix) != 0) {
            xm.a<"m">("dAzGl", 8448625528349037191L, ix);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 8441225742528633996L, ix);
      }
   }

   public final void G(
      @Nullable kl param1,
      @NotNull Color param2,
      @NotNull MainTarget param3,
      @NotNull MainTarget param4,
      boolean param5,
      long param6,
      boolean param8,
      float param9,
      float param10,
      float param11,
      float param12,
      int param13,
      @NotNull Color param14,
      @NotNull Color param15,
      int param16,
      float param17,
      float param18,
      float param19,
      float param20,
      float param21,
      float param22
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ViewModel2.txt]
   }

   private final void y(Color var1, MainTarget var2) {
   }

   private final void W(long param1, Color param3, MainTarget param4, MainTarget param5, float param6, float param7, float param8, float param9) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ViewModel2.txt]
   }

   private final void Q(byte param1, int param2, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ViewModel2.txt]
   }

   private final void N(long var1, MainTarget var3) {
      var1 = c ^ var1;
      long ix = var1 ^ 32469570425366L;
      int jx = (int)((var1 ^ 67035591053850L) >>> 56);
      long k = (var1 ^ 67035591053850L) << 8 >>> 8;
      RenderSystem.backupProjectionMatrix();
      a = false;
      this.D(h3.M.I((byte)jx, k), ix, var3);
      a = true;
      RenderSystem.restoreProjectionMatrix();
   }

   private final void s(
      int var1,
      Color var2,
      Color var3,
      int var4,
      float var5,
      int var6,
      float var7,
      int var8,
      byte var9,
      float var10,
      float var11,
      float var12,
      MainTarget var13
   ) {
      long ix = ((long)var6 << 32 | (long)var8 << 40 >>> 32 | (long)var9 << 56 >>> 56) ^ c;
      long jx = ix ^ 23383869968684L;
      long k = ix ^ 138235520583168L;
      long l = ix ^ 89970755756510L;
      long i1 = ix ^ 57492560163620L;
      long j1 = ix ^ 62452519725989L;
      long k1 = ix ^ 93792531810391L;
      long l1 = ix ^ 41112181997071L;
      wg wg = new wg(null, 0, false, c<"z">(16834, 5391332299889276010L ^ ix), j1, null).v(l);
      RenderPipeline renderpipeline = l0.f.h();
      RenderTarget rendertarget = lz.B(jx).gameRenderer.mainRenderTarget();
      Intrinsics.checkNotNullExpressionValue(rendertarget, b<"a">(26434, 8287859068580050186L ^ ix));
      GpuBufferSlice gpubufferslice = qk.w
         .X()
         .writeUniform(
            new zh(
               Math.abs(sf.q.E((lz.l(i1).tickCount - 1) / 6.0F, lz.l(i1).tickCount / 6.0F, sf.q.a(k))),
               var2,
               var3,
               var1,
               var4,
               var5,
               var7,
               1,
               k1,
               var10,
               new Vec2(1.0F / var13.width, 1.0F / var13.height),
               var11,
               var12
            )
         );
      String sx = b<"a">(4483, 8163079157712339913L ^ ix);
      GpuTextureView gputextureview = var13.getColorTextureView();
      Intrinsics.checkNotNull(gputextureview);
      wg.P(
         wg,
         renderpipeline,
         rendertarget,
         gpubufferslice,
         null,
         null,
         MapsKt.mapOf(TuplesKt.to(sx, gputextureview)),
         null,
         c<"z">(27050, 366261459536272410L ^ ix),
         null,
         l1
      );
   }

   private final void R(Color var1, float var2, MainTarget var3, long var4) {
      var4 = c ^ var4;
      long ix = var4 ^ 121145680173384L;
      long jx = var4 ^ 46977892428218L;
      long k = var4 ^ 74383636308929L;
      long l = var4 ^ 103415220287083L;
      long i1 = var4 ^ 55172266035973L;
      wg wg = new wg(null, 0, false, c<"z">(16834, 5391274137803406350L ^ var4), k, null).v(jx);
      RenderPipeline renderpipeline = l0.f.W();
      RenderTarget rendertarget = lz.B(ix).gameRenderer.mainRenderTarget();
      Intrinsics.checkNotNullExpressionValue(rendertarget, b<"a">(26434, 8287776166887980398L ^ var4));
      GpuBufferSlice gpubufferslice = nf.M.R().writeUniform(new dr(1.0F / var3.width, i1, 1.0F / var3.height, var1, var2));
      String sx = b<"a">(4483, 8163177108431834029L ^ var4);
      GpuTextureView gputextureview = var3.getColorTextureView();
      Intrinsics.checkNotNull(gputextureview);
      wg.P(
         wg,
         renderpipeline,
         rendertarget,
         gpubufferslice,
         null,
         null,
         MapsKt.mapOf(TuplesKt.to(sx, gputextureview)),
         null,
         c<"z">(27050, 366273373412234366L ^ var4),
         null,
         l
      );
   }

   private final void y(Color var1, Color var2, Color var3, long var4, Color var6, float var7, MainTarget var8) {
      var4 = c ^ var4;
      long ix = var4 ^ 96271251764731L;
      long jx = var4 ^ 69767072948951L;
      long k = var4 ^ 20999914374409L;
      long l = var4 ^ 130294696908787L;
      long i1 = var4 ^ 134167308324722L;
      long j1 = var4 ^ 52064600849253L;
      long k1 = var4 ^ 114000033536728L;
      wg wg = new wg(null, 0, false, c<"z">(16834, 5391264927111270589L ^ var4), i1, null).v(k);
      RenderPipeline renderpipeline = l0.f.v();
      RenderTarget rendertarget = lz.B(ix).gameRenderer.mainRenderTarget();
      Intrinsics.checkNotNullExpressionValue(rendertarget, b<"a">(26434, 8287785652464292317L ^ var4));
      GpuBufferSlice gpubufferslice = y3.o
         .K()
         .writeUniform(
            new dj(
               1.0F / var8.width,
               1.0F / var8.height,
               var1,
               j1,
               var2,
               var3,
               var6,
               var7,
               Math.abs(sf.q.E((lz.l(l).tickCount - 1) / 1000.0F, lz.l(l).tickCount / 1000.0F, sf.q.a(jx)))
            )
         );
      String sx = b<"a">(4483, 8163152508866717470L ^ var4);
      GpuTextureView gputextureview = var8.getColorTextureView();
      Intrinsics.checkNotNull(gputextureview);
      wg.P(
         wg,
         renderpipeline,
         rendertarget,
         gpubufferslice,
         null,
         null,
         MapsKt.mapOf(TuplesKt.to(sx, gputextureview)),
         null,
         c<"z">(27050, 366333161356097741L ^ var4),
         null,
         k1
      );
   }

   private final void o(MainTarget var1, Color var2, long var3, boolean var5, boolean var6, float var7, char var8) {
      long ix = (var3 << 16 | (long)var8 << 48 >>> 48) ^ c;
      long jx = ix ^ 99993155304029L;
      long k = ix ^ 92330423765368L;
      long l = ix ^ 25764765432202L;
      long i1 = ix ^ 139028043133937L;
      long j1 = ix ^ 109783866664539L;

      wg wg;
      RenderPipeline renderpipeline;
      RenderTarget rendertarget;
      DynamicUniformStorage dynamicuniformstorage;
      zk zkx;
      zk zkx;
      Vec2 vec22;
      Vec2 vec23;
      float f1;
      float f2;
      label22: {
         try {
            wg = new wg(null, 0, false, c<"z">(24553, 8452279482098381326L ^ ix), i1, null).v(l);
            renderpipeline = l0.f.w();
            rendertarget = lz.B(k).gameRenderer.mainRenderTarget();
            Intrinsics.checkNotNullExpressionValue(rendertarget, b<"a">(15890, 6889108585694426129L ^ ix));
            dynamicuniformstorage = s5.H.h();
            zkx = new zk;
            zkx = zkx;
            vec22 = new Vec2;
            vec23 = vec22;
            f1 = 0.0F;
            if (var6) {
               f2 = 0.0F;
               break label22;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 6658100129703884239L, ix);
         }

         f2 = 0.5F;
      }

      vec23./* $VF: Unable to resugar constructor */<init>(f1, f2);
      vec23 = new Vec2(1.0F / var1.width, 1.0F / var1.height);
      float f = var5 ? 1.0F : 0.0F;
      Vec2 vec2 = vec23;
      Vec2 vec21 = vec22;
      zkx./* $VF: Unable to resugar constructor */<init>(jx, vec21, vec2, var2, f, var7, var7);
      GpuBufferSlice gpubufferslice = dynamicuniformstorage.writeUniform(zkx);
      Pair[] apair = new Pair[2];
      String sx = b<"a">(23163, 5812641392047722575L ^ ix);
      GpuTextureView gputextureview = var1.getColorTextureView();
      Intrinsics.checkNotNull(gputextureview);
      apair[0] = TuplesKt.to(sx, gputextureview);
      apair[1] = TuplesKt.to(b<"a">(12121, 5234614707032319351L ^ ix), qa.c.y());
      wg.P(wg, renderpipeline, rendertarget, gpubufferslice, null, null, MapsKt.mapOf(apair), null, c<"z">(25856, 3186367907684436204L ^ ix), null, j1);
   }

   private final void D(float param1, long param2, MainTarget param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ViewModel2.txt]
   }

   private final float Q(int var1) {
      return (float)(0.06649038007 * Math.exp(-(var1 * var1) / 72.0));
   }

   private static final boolean N() {
      long ix = c ^ 105180373561165L;
      long jx = ix ^ 56615779035880L;

      try {
         if (B.M(jx) == kl.MIRROR) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 2747773725208809355L, ix);
      }

      return false;
   }

   private static final boolean k() {
      long ix = c ^ 82010966321843L;
      long jx = ix ^ 42067043266326L;

      try {
         if (B.M(jx) == kl.MIRROR) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7195653356792531573L, ix);
      }

      return false;
   }

   private static final boolean X() {
      long ix = c ^ 9028891531770L;
      long jx = ix ^ 110925691952223L;

      try {
         if (B.M(jx) == kl.MIRROR) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -3416725536948618948L, ix);
      }

      return false;
   }

   private static final boolean i() {
      long ix = c ^ 102017578487477L;
      long jx = ix ^ 52896887376656L;

      try {
         if (B.M(jx) == kl.BLOOM) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 5177466960508776051L, ix);
      }

      return false;
   }

   private static final boolean m() {
      long ix = c ^ 108905935947783L;
      long jx = ix ^ 17422367591842L;

      try {
         if (B.M(jx) == kl.BLOOM) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -4510301148135757631L, ix);
      }

      return false;
   }

   private static final boolean x() {
      long ix = c ^ 5506675856699L;
      long jx = ix ^ 116371247403166L;

      try {
         if (B.M(jx) == kl.BLOOM) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2570333769017723395L, ix);
      }

      return false;
   }

   private static final boolean H() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ViewModel2.txt]
   }

   private static final boolean I() {
      long ix = c ^ 27351718755339L;
      long jx = ix ^ 127768915524014L;

      try {
         if (B.M(jx) == kl.DOUBLE) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 8458968379352308941L, ix);
      }

      return false;
   }

   private static final boolean q() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ViewModel2.txt]
   }

   private static final boolean w() {
      long ix = c ^ 13876741173388L;
      long jx = ix ^ 105871943284009L;

      try {
         if (B.M(jx) == kl.DOUBLE) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -440404353790062518L, ix);
      }

      return false;
   }

   private static final boolean h() {
      long ix = c ^ 129403931953113L;
      long jx = ix ^ 27925454635644L;

      try {
         if (B.M(jx) == kl.DOUBLE) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1060078455188694815L, ix);
      }

      return false;
   }

   private static final boolean y() {
      long ix = c ^ 70775130898629L;
      long jx = ix ^ 48972477564256L;

      try {
         if (B.M(jx) == kl.DOUBLE) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -3915296779855339517L, ix);
      }

      return false;
   }

   private static final boolean s() {
      long ix = c ^ 71380003173819L;
      long jx = ix ^ 48651880886302L;

      try {
         if (B.M(jx) == kl.DOUBLE) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 4383149121948554621L, ix);
      }

      return false;
   }

   private static final boolean v() {
      long ix = c ^ 53656847914811L;
      long jx = ix ^ 101258701853342L;

      try {
         if (B.M(jx) == kl.DOUBLE) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -7037891737449613315L, ix);
      }

      return false;
   }

   private static final boolean J() {
      long ix = c ^ 33584585376612L;
      long jx = ix ^ 125753704335041L;

      try {
         if (B.M(jx) == kl.DOUBLE) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -8499615725844126814L, ix);
      }

      return false;
   }

   static {
      long l1 = c ^ 118540935756278L;
      long i2 = l1 ^ 42578704475053L;
      long j2 = l1 ^ 91284897977777L;
      long k2 = l1 ^ 93743239820048L;
      long l2 = l1 ^ 90279849140168L;
      long i3 = l1 ^ 119731566262240L;
      long j3 = l1 ^ 38423603863391L;
      xm.a<"m">(null, 8136678192097846935L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[73];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/ViewModel2/2.txt>";
      int k1 = 10105 /* encrypted table #0, raw/blobs/ViewModel2/0.txt */;
      char c0 = '(';
      int k3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++k3, k3 + c0);
         int j4 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (j4) {
               case 0:
                  astring[j1++] = s3;
                  if ((k3 += c0) >= k1) {
                     e = astring;
                     h = new String[73];
                     p = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[29];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/ViewModel2/3.txt>";
                     int k = 868 /* encrypted table #1, raw/blobs/ViewModel2/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        j4 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(j4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        j4 = jx++;
                        long l3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = l3;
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
                           long i4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[j4] = i4;
                                 if (b0 >= k) {
                                    n = along;
                                    o = new Integer[29];
                                    KProperty[] akproperty = new KProperty[c<"z">(1920, 224106991378499218L ^ l1)];
                                    akproperty[0] = new MutablePropertyReference1Impl(
                                       ViewModel2.class, b<"a">(4992, 3932124955391456519L ^ l1), b<"a">(1113, 4141105915123196595L ^ l1), 0
                                    );
                                    akproperty[1] = new MutablePropertyReference1Impl(
                                       ViewModel2.class, b<"a">(24272, 6886912715563317309L ^ l1), b<"a">(6954, 1645878154337746404L ^ l1), 0
                                    );
                                    akproperty[2] = new MutablePropertyReference1Impl(
                                       ViewModel2.class, b<"a">(20978, 458456890556626740L ^ l1), b<"a">(8851, 740757550649754692L ^ l1), 0
                                    );
                                    akproperty[3] = new MutablePropertyReference1Impl(
                                       ViewModel2.class, b<"a">(29888, 5687308235834790443L ^ l1), b<"a">(30576, 8099891669187629476L ^ l1), 0
                                    );
                                    akproperty[4] = new MutablePropertyReference1Impl(
                                       ViewModel2.class, b<"a">(21022, 7352205640721642735L ^ l1), b<"a">(2158, 6386743526598635159L ^ l1), 0
                                    );
                                    akproperty[5] = new MutablePropertyReference1Impl(
                                       ViewModel2.class, b<"a">(21136, 5654698946294953047L ^ l1), b<"a">(8265, 3756433020951021242L ^ l1), 0
                                    );
                                    akproperty[c<"z">(8845, 1362384449969726365L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel2.class, b<"a">(22951, 8906206535936098143L ^ l1), b<"a">(14932, 3954905072887291018L ^ l1), 0
                                    );
                                    akproperty[c<"z">(16834, 5391355889090314433L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel2.class, b<"a">(12735, 4102598671099123528L ^ l1), b<"a">(18724, 2062141898519031788L ^ l1), 0
                                    );
                                    akproperty[c<"z">(32246, 5010456975147105506L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel2.class, b<"a">(18572, 9191595463530360406L ^ l1), b<"a">(19209, 4005036002318560726L ^ l1), 0
                                    );
                                    akproperty[c<"z">(1135, 4224035124267746675L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel2.class, b<"a">(19291, 6119686971634986370L ^ l1), b<"a">(10226, 8217996110734213498L ^ l1), 0
                                    );
                                    akproperty[c<"z">(255, 4565200384471958014L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel2.class, b<"a">(17242, 3842800480084862431L ^ l1), b<"a">(1883, 8626381820628525470L ^ l1), 0
                                    );
                                    akproperty[c<"z">(15059, 4680131144324332486L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel2.class, b<"a">(13244, 2819134203849987452L ^ l1), b<"a">(26024, 3083721420369789779L ^ l1), 0
                                    );
                                    akproperty[c<"z">(19381, 6871848724734593706L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel2.class, b<"a">(32539, 8642367506025159122L ^ l1), b<"a">(11536, 236428167582731234L ^ l1), 0
                                    );
                                    akproperty[c<"z">(24095, 886963877416328980L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel2.class, b<"a">(8417, 6306785105476863523L ^ l1), b<"a">(1087, 8292122132953228013L ^ l1), 0
                                    );
                                    akproperty[c<"z">(31844, 1903759130395344250L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel2.class, b<"a">(6813, 6305318132702477415L ^ l1), b<"a">(7915, 2694319760130832435L ^ l1), 0
                                    );
                                    akproperty[c<"z">(16799, 6838874897380393106L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel2.class, b<"a">(3193, 682392172861549213L ^ l1), b<"a">(1425, 907387438552867710L ^ l1), 0
                                    );
                                    akproperty[c<"z">(23132, 5131175735360150346L ^ l1)] = new MutablePropertyReference1Impl(
                                       ViewModel2.class, b<"a">(27299, 2532356605506554985L ^ l1), b<"a">(17441, 9027545122287657633L ^ l1), 0
                                    );
                                    Q = akproperty;
                                    B = new ViewModel2(i3);
                                    s = SettingFactory.P(
                                       B, b<"a">(2088, 6430477852666818261L ^ l1), kl.MIRROR, i2, null, null, c<"z">(19381, 6871848724734593706L ^ l1), null
                                    );
                                    T = SettingFactory.T(
                                       B,
                                       b<"a">(10967, 904340049847864344L ^ l1),
                                       new Color(
                                          c<"z">(10376, 7491830880198666628L ^ l1),
                                          c<"z">(8189, 7810128988878413567L ^ l1),
                                          c<"z">(22072, 8071347063103444796L ^ l1)
                                       ),
                                       j3,
                                       null,
                                       null,
                                       c<"z">(19381, 6871848724734593706L ^ l1),
                                       null
                                    );
                                    v = SettingFactory.r(B, b<"a">(6400, 2754140668114599925L ^ l1), false, null, ViewModel2::N, 4, l2, null);
                                    S = SettingFactory.H(
                                       B,
                                       b<"a">(5103, 449740254521390343L ^ l1),
                                       0.2F,
                                       RangesKt.rangeTo(0.0F, 2.0F),
                                       null,
                                       ViewModel2::k,
                                       c<"z">(32246, 5010456975147105506L ^ l1),
                                       null,
                                       j2
                                    );
                                    D = SettingFactory.r(B, b<"a">(13870, 5368395495746949293L ^ l1), false, null, ViewModel2::X, 4, l2, null);
                                    t = SettingFactory.H(
                                       B,
                                       b<"a">(2786, 8590691634956332067L ^ l1),
                                       6.0F,
                                       RangesKt.rangeTo(0.0F, 15.0F),
                                       null,
                                       ViewModel2::i,
                                       c<"z">(32246, 5010456975147105506L ^ l1),
                                       null,
                                       j2
                                    );
                                    g = SettingFactory.H(
                                       B,
                                       b<"a">(2877, 3317426443611041227L ^ l1),
                                       1.3F,
                                       RangesKt.rangeTo(0.0F, 15.0F),
                                       null,
                                       ViewModel2::m,
                                       c<"z">(32246, 5010456975147105506L ^ l1),
                                       null,
                                       j2
                                    );
                                    w = SettingFactory.H(
                                       B,
                                       b<"a">(22989, 9198989080789532491L ^ l1),
                                       1.7F,
                                       RangesKt.rangeTo(1.0F, 5.0F),
                                       null,
                                       ViewModel2::x,
                                       c<"z">(32246, 5010456975147105506L ^ l1),
                                       null,
                                       j2
                                    );
                                    H = SettingFactory.H(
                                       B,
                                       b<"a">(2977, 5164088361939004757L ^ l1),
                                       4.0F,
                                       RangesKt.rangeTo(1.0F, 4.0F),
                                       null,
                                       ViewModel2::H,
                                       c<"z">(32246, 5010456975147105506L ^ l1),
                                       null,
                                       j2
                                    );
                                    O = SettingFactory.P(B, b<"a">(9708, 1756586727789675278L ^ l1), d5.RGB, i2, null, ViewModel2::I, 4, null);
                                    L = SettingFactory.T(
                                       B,
                                       b<"a">(19117, 8970241943981108298L ^ l1),
                                       new Color(
                                          c<"z">(8189, 7810128988878413567L ^ l1),
                                          c<"z">(8189, 7810128988878413567L ^ l1),
                                          c<"z">(11456, 3936665637057474013L ^ l1)
                                       ),
                                       j3,
                                       null,
                                       ViewModel2::q,
                                       4,
                                       null
                                    );
                                    I = SettingFactory.i(
                                       B,
                                       k2,
                                       b<"a">(30703, 2843361733506273571L ^ l1),
                                       2,
                                       new IntRange(1, 4),
                                       null,
                                       ViewModel2::w,
                                       c<"z">(32246, 5010456975147105506L ^ l1),
                                       null
                                    );
                                    P = SettingFactory.H(
                                       B,
                                       b<"a">(26759, 5837266383225097802L ^ l1),
                                       4.0F,
                                       RangesKt.rangeTo(1.0F, 16.0F),
                                       null,
                                       ViewModel2::h,
                                       c<"z">(32246, 5010456975147105506L ^ l1),
                                       null,
                                       j2
                                    );
                                    y = SettingFactory.H(
                                       B,
                                       b<"a">(14971, 7435161597154024698L ^ l1),
                                       2.0F,
                                       RangesKt.rangeTo(0.0F, 4.0F),
                                       null,
                                       ViewModel2::y,
                                       c<"z">(32246, 5010456975147105506L ^ l1),
                                       null,
                                       j2
                                    );
                                    d = SettingFactory.H(
                                       B,
                                       b<"a">(25744, 3074304409261113966L ^ l1),
                                       0.6F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ViewModel2::s,
                                       c<"z">(32246, 5010456975147105506L ^ l1),
                                       null,
                                       j2
                                    );
                                    i = SettingFactory.H(
                                       B,
                                       b<"a">(23214, 3007643653244533826L ^ l1),
                                       0.7F,
                                       RangesKt.rangeTo(0.0F, 5.0F),
                                       null,
                                       ViewModel2::v,
                                       c<"z">(32246, 5010456975147105506L ^ l1),
                                       null,
                                       j2
                                    );
                                    G = SettingFactory.H(
                                       B,
                                       b<"a">(27652, 5298741383652215505L ^ l1),
                                       2.0F,
                                       RangesKt.rangeTo(0.0F, 45.0F),
                                       null,
                                       ViewModel2::J,
                                       c<"z">(32246, 5010456975147105506L ^ l1),
                                       null,
                                       j2
                                    );
                                    U = new float[c<"z">(5194, 1640228330607449427L ^ l1)];
                                    Y = -1;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j4] = i4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u009fz)`\u0092r\u0099\u0003\u00d3\u0012\u0016\u00ed\u0099L\b\u00bd";
                                 k = "\u009fz)`\u0092r\u0099\u0003\u00d3\u0012\u0016\u00ed\u0099L\b\u00bd".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j4 = jx++;
                           l3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(k3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k3 += c0) < k1) {
                     c0 = s1.charAt(k3);
                     continue label54;
                  }

                  s1 = "\u00c5\u00b9\f\u0085bW\u00cbJ\u00d8\u00f9\u00aeae3c\u000f\u00eaR\u00b3\u00d1y0\u0007\u00f5@\u00fe\u001b\u00de\u0088\n\u00cd\u008e\u0081.\u0015\u00c8\u0095\u00bbl\u00dc\u00c2B\u0099lEe,?\u00fc;\u0099\u00fd\u00d7\u000bz-\u000bnQ\u00fd\u00d7\"E\f2/Z\u00de\u00b3\u000e\u00b6\u0086\nW\"\u0012\u0000\\^[i\u00e2:B\u000bB\u00fb\u00cb\u00f1";
                  k1 = "\u00c5\u00b9\f\u0085bW\u00cbJ\u00d8\u00f9\u00aeae3c\u000f\u00eaR\u00b3\u00d1y0\u0007\u00f5@\u00fe\u001b\u00de\u0088\n\u00cd\u008e\u0081.\u0015\u00c8\u0095\u00bbl\u00dc\u00c2B\u0099lEe,?\u00fc;\u0099\u00fd\u00d7\u000bz-\u000bnQ\u00fd\u00d7\"E\f2/Z\u00de\u00b3\u000e\u00b6\u0086\nW\"\u0012\u0000\\^[i\u00e2:B\u000bB\u00fb\u00cb\u00f1"
                     .length();
                  c0 = 24;
                  k3 = -1;
            }

            s2 = s1.substring(++k3, k3 + c0);
            j4 = 0;
         }
      }
   }

   public static void w(int[] var0) {
      Z = var0;
   }

   public static int[] Y() {
      return Z;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 5995;
      if (h[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])j.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/rp", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = e[ix].getBytes("ISO-8859-1");
         h[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/rp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 28860;
      if (o[ix] == null) {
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
         long jx = n[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])p.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/rp", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         o[ix] = k;
      }

      return o[ix];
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
         throw new RuntimeException("su/catlean/rp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
