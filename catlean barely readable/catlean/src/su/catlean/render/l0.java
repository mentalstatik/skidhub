package su.catlean.render;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.DepthStencilState;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.BlendFactor;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.ShaderApplyEvent;

public final class l0 {
   @NotNull
   public static final l0 f;
   @NotNull
   private static final List P;
   private static boolean l;
   @NotNull
   private static final Snippet w;
   @NotNull
   private static final Lazy S;
   @NotNull
   private static final Lazy O;
   @NotNull
   private static final Lazy v;
   @NotNull
   private static final Lazy t;
   @NotNull
   private static final Lazy h;
   @NotNull
   private static final Lazy C;
   @NotNull
   private static final Lazy J;
   @NotNull
   private static final Lazy x;
   @NotNull
   private static final Lazy M;
   @NotNull
   private static final Lazy Z;
   @NotNull
   private static final Lazy d;
   @NotNull
   private static final Lazy Y;
   @NotNull
   private static final Lazy Q;
   @NotNull
   private static final Lazy k;
   @NotNull
   private static final Lazy L;
   @NotNull
   private static final Lazy A;
   @NotNull
   private static final Lazy u;
   @NotNull
   private static final Lazy R;
   @NotNull
   private static final Lazy I;
   @NotNull
   private static final Lazy B;
   @NotNull
   private static final Lazy r;
   @NotNull
   private static final Lazy g;
   @NotNull
   private static final Lazy W;
   @NotNull
   private static final Lazy F;
   @NotNull
   private static final Lazy G;
   @NotNull
   private static final Lazy U;
   private static String q;
   private static final long a = xf.a(-2558366673901075760L, -8662767457980403457L, MethodHandles.lookup().lookupClass()).a(128275161450832L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);

   private l0() {
   }

   public final boolean D() {
      return l;
   }

   public final void R(boolean var1) {
      l = var1;
   }

   @NotNull
   public final RenderPipeline W() {
      Lazy lazy = S;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline v() {
      Lazy lazy = O;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline h() {
      Lazy lazy = v;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline w() {
      Lazy lazy = t;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline X() {
      Lazy lazy = h;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline q() {
      Lazy lazy = C;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline y() {
      Lazy lazy = J;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline c() {
      Lazy lazy = x;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline a() {
      Lazy lazy = M;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline Z() {
      Lazy lazy = Z;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline u() {
      Lazy lazy = d;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline z() {
      Lazy lazy = Y;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline N() {
      Lazy lazy = Q;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline s() {
      Lazy lazy = k;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline i() {
      Lazy lazy = L;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline G() {
      Lazy lazy = A;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline K() {
      Lazy lazy = u;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline r() {
      Lazy lazy = R;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline Y() {
      Lazy lazy = I;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline b() {
      Lazy lazy = B;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline P() {
      Lazy lazy = r;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline k() {
      Lazy lazy = g;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline NU() {
      Lazy lazy = W;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline N0() {
      Lazy lazy = F;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline T() {
      Lazy lazy = G;
      return (RenderPipeline)lazy.getValue();
   }

   @NotNull
   public final RenderPipeline A() {
      Lazy lazy = U;
      return (RenderPipeline)lazy.getValue();
   }

   @Flow
   private final void P(ShaderApplyEvent var1) {
      long i = a ^ 34161961309790L;
      boolean flag3 = xm.a<"m">(1155211098455758271L, i);
      RenderSystem.getDevice().clearPipelineCache();
      Iterable iterable = P;
      boolean flag1 = false;
      boolean flag = flag3;
      Iterator iterator = iterable.iterator();

      while (true) {
         if (iterator.hasNext()) {
            Object object = iterator.next();
            RenderPipeline renderpipeline = (RenderPipeline)object;
            boolean flag2 = false;

            try {
               RenderSystem.getDevice().precompilePipeline(renderpipeline, l0::a);
               if (!flag) {
                  break;
               }

               if (flag) {
                  continue;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 1156745058664903850L, i);
            }
         }

         l = true;
         break;
      }
   }

   private final RenderPipeline E(RenderPipeline var1) {
      P.add(var1);
      return var1;
   }

   private static final RenderPipeline C() {
      long i = a ^ 85040062693157L;
      long j = i ^ 85875223180732L;
      long j2 = i ^ 83666051871677L;
      int kx = (int)((i ^ 83666051871677L) >>> 56);
      int lx = (int)((i ^ 83666051871677L) << 8 >>> 32);
      int i1 = (int)(j2 << 40 >>> 40);
      j2 = i ^ 16632519013675L;
      int j1 = (int)((i ^ 16632519013675L) >>> 48);
      int k1 = (int)((i ^ 16632519013675L) << 16 >>> 32);
      int l1 = (int)(j2 << 48 >>> 48);
      long i2 = i ^ 64229192164523L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985715177536743109L ^ i), (byte)kx, lx, i1, a<"k">(2396, 1068195540787651383L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(29210, 7171772019931125810L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION, a<"k">(4197, 8460327431523203628L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, i2)
         .withVertexShader(q4.f(a<"k">(3243, 4985715177536743109L ^ i), (byte)kx, lx, i1, a<"k">(31264, 5457600736819777630L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985715177536743109L ^ i), (byte)kx, lx, i1, a<"k">(30897, 1347299706358371048L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(6068, 1461949761213169122L ^ i));
      RenderPipeline renderpipeline = hw.B(
            hw.R(builder, j, a<"k">(32463, 7240472225306940546L ^ i)),
            (char)j1,
            a<"k">(26211, 2857691459219164174L ^ i),
            UniformType.UNIFORM_BUFFER,
            k1,
            (short)l1
         )
         .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044588103903601471L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline g() {
      long i = a ^ 21554653535653L;
      long j = i ^ 18516038244156L;
      long j2 = i ^ 20708159705405L;
      int kx = (int)((i ^ 20708159705405L) >>> 56);
      int lx = (int)((i ^ 20708159705405L) << 8 >>> 32);
      int i1 = (int)(j2 << 40 >>> 40);
      j2 = i ^ 90082454198187L;
      int j1 = (int)((i ^ 90082454198187L) >>> 48);
      int k1 = (int)((i ^ 90082454198187L) << 16 >>> 32);
      int l1 = (int)(j2 << 48 >>> 48);
      long i2 = i ^ 110672681829931L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985642312531182661L ^ i), (byte)kx, lx, i1, a<"k">(23248, 5315489125577314866L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(29210, 7171734376283732658L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION, a<"k">(4197, 8460363967555115180L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, i2)
         .withVertexShader(q4.f(a<"k">(3243, 4985642312531182661L ^ i), (byte)kx, lx, i1, a<"k">(31264, 5457540559155524318L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985642312531182661L ^ i), (byte)kx, lx, i1, a<"k">(30494, 1278840822519037934L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(6068, 1461907647897673570L ^ i));
      RenderPipeline renderpipeline = hw.B(
            hw.R(builder, j, a<"k">(32463, 7240396141384005122L ^ i)),
            (char)j1,
            a<"k">(26211, 2857764795168386702L ^ i),
            UniformType.UNIFORM_BUFFER,
            k1,
            (short)l1
         )
         .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044503119548907967L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline l() {
      long i = a ^ 38782394388914L;
      long j = i ^ 35219642063659L;
      long j2 = i ^ 37427706076458L;
      int kx = (int)((i ^ 37427706076458L) >>> 56);
      int lx = (int)((i ^ 37427706076458L) << 8 >>> 32);
      int i1 = (int)(j2 << 40 >>> 40);
      j2 = i ^ 106871051393980L;
      int j1 = (int)((i ^ 106871051393980L) >>> 48);
      int k1 = (int)((i ^ 106871051393980L) << 16 >>> 32);
      int l1 = (int)(j2 << 48 >>> 48);
      long i2 = i ^ 92877900466748L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985695462225135698L ^ i), (byte)kx, lx, i1, a<"k">(16509, 5963713630294246542L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(29210, 7171752290267281061L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION, a<"k">(4197, 8460417530467701947L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, i2)
         .withVertexShader(q4.f(a<"k">(3243, 4985695462225135698L ^ i), (byte)kx, lx, i1, a<"k">(31264, 5457558893844545225L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985695462225135698L ^ i), (byte)kx, lx, i1, a<"k">(5771, 3581405660263436872L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(6068, 1461855262477308789L ^ i));
      RenderPipeline renderpipeline = hw.B(
            hw.R(builder, j, a<"k">(32463, 7240448114240109077L ^ i)),
            (char)j1,
            a<"k">(26211, 2857781557760893593L ^ i),
            UniformType.UNIFORM_BUFFER,
            k1,
            (short)l1
         )
         .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044555196604140968L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline f() {
      long i = a ^ 103980022843191L;
      long j = i ^ 103200292408750L;
      long j2 = i ^ 105408557747119L;
      int kx = (int)((i ^ 105408557747119L) >>> 56);
      int lx = (int)((i ^ 105408557747119L) << 8 >>> 32);
      int i1 = (int)(j2 << 40 >>> 40);
      j2 = i ^ 31777884867897L;
      int j1 = (int)((i ^ 31777884867897L) >>> 48);
      int k1 = (int)((i ^ 31777884867897L) << 16 >>> 32);
      int l1 = (int)(j2 << 48 >>> 48);
      long i2 = i ^ 45822280981689L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985698434451300055L ^ i), (byte)kx, lx, i1, a<"k">(20709, 4208894341163090614L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(29210, 7171792611328237600L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION, a<"k">(30200, 4858427541837195176L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, i2)
         .withVertexShader(q4.f(a<"k">(3243, 4985698434451300055L ^ i), (byte)kx, lx, i1, a<"k">(25947, 698851063485445907L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985698434451300055L ^ i), (byte)kx, lx, i1, a<"k">(23457, 8410482410725607829L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(6068, 1461963753443214832L ^ i));
      RenderPipeline renderpipeline = hw.B(
            hw.R(hw.R(builder, j, a<"k">(32463, 7240452185759788176L ^ i)), j, a<"k">(6305, 6778430555088931554L ^ i)),
            (char)j1,
            a<"k">(32271, 7444265240469875805L ^ i),
            UniformType.UNIFORM_BUFFER,
            k1,
            (short)l1
         )
         .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044570229098470189L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline F() {
      long i = a ^ 93559176504623L;
      long j = i ^ 94948807241654L;
      long j2 = i ^ 92739526748599L;
      int kx = (int)((i ^ 92739526748599L) >>> 56);
      int lx = (int)((i ^ 92739526748599L) << 8 >>> 32);
      int i1 = (int)(j2 << 40 >>> 40);
      j2 = i ^ 25701363380001L;
      int j1 = (int)((i ^ 25701363380001L) >>> 48);
      int k1 = (int)((i ^ 25701363380001L) << 16 >>> 32);
      int l1 = (int)(j2 << 48 >>> 48);
      long i2 = i ^ 37564219113121L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985706653758831823L ^ i), (byte)kx, lx, i1, a<"k">(13348, 1501738711234413569L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(29210, 7171798681137824312L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION, a<"k">(4197, 8460300770803163174L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, i2)
         .withVertexShader(q4.f(a<"k">(3243, 4985706653758831823L ^ i), (byte)kx, lx, i1, a<"k">(31264, 5457609259775478356L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985706653758831823L ^ i), (byte)kx, lx, i1, a<"k">(20081, 5944367084274318866L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(6068, 1461976422604253160L ^ i));
      RenderPipeline renderpipeline = hw.B(
            hw.R(hw.R(builder, j, a<"k">(32463, 7240463701822787208L ^ i)), j, a<"k">(17727, 8219927658298209663L ^ i)),
            (char)j1,
            a<"k">(26211, 2857700528029980164L ^ i),
            UniformType.UNIFORM_BUFFER,
            k1,
            (short)l1
         )
         .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044579584395491637L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline R() {
      long i = a ^ 129998388675462L;
      long j = i ^ 129150057777439L;
      long j2 = i ^ 131341982109470L;
      int kx = (int)((i ^ 131341982109470L) >>> 56);
      int lx = (int)((i ^ 131341982109470L) << 8 >>> 32);
      int i1 = (int)(j2 << 40 >>> 40);
      j2 = i ^ 57505218431368L;
      int j1 = (int)((i ^ 57505218431368L) >>> 48);
      int k1 = (int)((i ^ 57505218431368L) << 16 >>> 32);
      int l1 = (int)(j2 << 48 >>> 48);
      long i2 = i ^ 1129363789832L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985743059605314150L ^ i), (byte)kx, lx, i1, a<"k">(27251, 2732100838381763739L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(29210, 7171837047704495249L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION, a<"k">(4197, 8460334697175828111L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, i2)
         .withVertexShader(q4.f(a<"k">(3243, 4985743059605314150L ^ i), (byte)kx, lx, i1, a<"k">(2438, 4423690809107406718L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985743059605314150L ^ i), (byte)kx, lx, i1, a<"k">(27126, 1878683799357767545L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(6068, 1461938025975955777L ^ i));
      RenderPipeline renderpipeline = hw.B(
            hw.R(builder, j, a<"k">(32463, 7240495505430390817L ^ i)),
            (char)j1,
            a<"k">(26211, 2857732226321232045L ^ i),
            UniformType.UNIFORM_BUFFER,
            k1,
            (short)l1
         )
         .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044613753635659676L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline Q() {
      long i = a ^ 11016324777509L;
      long j = i ^ 10211229584572L;
      long j2 = i ^ 12417217546941L;
      int kx = (int)((i ^ 12417217546941L) >>> 56);
      int lx = (int)((i ^ 12417217546941L) << 8 >>> 32);
      int i1 = (int)(j2 << 40 >>> 40);
      j2 = i ^ 79661207473195L;
      int j1 = (int)((i ^ 79661207473195L) >>> 48);
      int k1 = (int)((i ^ 79661207473195L) << 16 >>> 32);
      int l1 = (int)(j2 << 48 >>> 48);
      long i2 = i ^ 137686328581547L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985650653813776325L ^ i), (byte)kx, lx, i1, a<"k">(5128, 2065576032728549196L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(29210, 7171709678656610610L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION, a<"k">(4197, 8460391963717567276L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, i2)
         .withVertexShader(q4.f(a<"k">(3243, 4985650653813776325L ^ i), (byte)kx, lx, i1, a<"k">(16346, 6723225876269182193L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985650653813776325L ^ i), (byte)kx, lx, i1, a<"k">(8041, 5690421630522625095L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(6068, 1461880823053124834L ^ i));
      RenderPipeline renderpipeline = hw.B(
            hw.R(builder, j, a<"k">(32463, 7240403312449351042L ^ i)),
            (char)j1,
            a<"k">(26211, 2857754341810861326L ^ i),
            UniformType.UNIFORM_BUFFER,
            k1,
            (short)l1
         )
         .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044512593656388159L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline J() {
      long i = a ^ 27877907293506L;
      long j = i ^ 28687568515035L;
      long j2 = i ^ 26479533861338L;
      int kx = (int)((i ^ 26479533861338L) >>> 56);
      int lx = (int)((i ^ 26479533861338L) << 8 >>> 32);
      int i1 = (int)(j2 << 40 >>> 40);
      j2 = i ^ 100251870146380L;
      int j1 = (int)((i ^ 100251870146380L) >>> 48);
      int k1 = (int)((i ^ 100251870146380L) << 16 >>> 32);
      int l1 = (int)(j2 << 48 >>> 48);
      long i2 = i ^ 121391820472012L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985631593342270626L ^ i), (byte)kx, lx, i1, a<"k">(14176, 3241298596884989814L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(29210, 7171723654947668565L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION, a<"k">(4197, 8460375788386410571L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, i2)
         .withVertexShader(q4.f(a<"k">(3243, 4985631593342270626L ^ i), (byte)kx, lx, i1, a<"k">(31264, 5457552379957545529L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985631593342270626L ^ i), (byte)kx, lx, i1, a<"k">(8472, 7154954892600398093L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(6068, 1461901326772037509L ^ i));
      RenderPipeline renderpipeline = hw.B(
            hw.R(builder, j, a<"k">(32463, 7240388718634733285L ^ i)),
            (char)j1,
            a<"k">(26211, 2857774966698776169L ^ i),
            UniformType.UNIFORM_BUFFER,
            k1,
            (short)l1
         )
         .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044495696778852696L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline j() {
      long i = a ^ 6144014648205L;
      long j = i ^ 7537925146900L;
      long j2 = i ^ 5331802967829L;
      int kx = (int)((i ^ 5331802967829L) >>> 56);
      int lx = (int)((i ^ 5331802967829L) << 8 >>> 32);
      int i1 = (int)(j2 << 40 >>> 40);
      j2 = i ^ 79035486357891L;
      int j1 = (int)((i ^ 79035486357891L) >>> 48);
      int k1 = (int)((i ^ 79035486357891L) << 16 >>> 32);
      int l1 = (int)(j2 << 48 >>> 48);
      long i2 = i ^ 126082713589763L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985653324988291693L ^ i), (byte)kx, lx, i1, a<"k">(23495, 4654738395006848282L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(29210, 7171710169672410266L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION, a<"k">(4197, 8460388173679888004L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, i2)
         .withVertexShader(q4.f(a<"k">(3243, 4985653324988291693L ^ i), (byte)kx, lx, i1, a<"k">(31264, 5457520750929407222L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985653324988291693L ^ i), (byte)kx, lx, i1, a<"k">(13478, 3691365702946923044L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(6068, 1461887907867787594L ^ i));
      RenderPipeline renderpipeline = hw.B(
            hw.R(builder, j, a<"k">(32463, 7240411483387291690L ^ i)),
            (char)j1,
            a<"k">(26211, 2857753851884794022L ^ i),
            UniformType.UNIFORM_BUFFER,
            k1,
            (short)l1
         )
         .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044527360503193495L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline x() {
      long i = a ^ 78693069339987L;
      long j = i ^ 75727335061450L;
      long j2 = i ^ 77918282117579L;
      int kx = (int)((i ^ 77918282117579L) >>> 56);
      int lx = (int)((i ^ 77918282117579L) << 8 >>> 32);
      int i1 = (int)(j2 << 40 >>> 40);
      j2 = i ^ 6482341459805L;
      int j1 = (int)((i ^ 6482341459805L) >>> 48);
      int k1 = (int)((i ^ 6482341459805L) << 16 >>> 32);
      int l1 = (int)(j2 << 48 >>> 48);
      long i2 = i ^ 53529266169565L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985725907408921779L ^ i), (byte)kx, lx, i1, a<"k">(16687, 2764005564235147580L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(29210, 7171782717667760708L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION, a<"k">(4197, 8460315625634740314L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, i2)
         .withVertexShader(q4.f(a<"k">(3243, 4985725907408921779L ^ i), (byte)kx, lx, i1, a<"k">(15479, 502217462277051470L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985725907408921779L ^ i), (byte)kx, lx, i1, a<"k">(21454, 4670009669451873169L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(6068, 1461956058671497108L ^ i));
      RenderPipeline renderpipeline = hw.B(
            hw.R(builder, j, a<"k">(32463, 7240479667441587956L ^ i)),
            (char)j1,
            a<"k">(26211, 2857681264144993912L ^ i),
            UniformType.UNIFORM_BUFFER,
            k1,
            (short)l1
         )
         .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044595515921932617L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline B() {
      long i = a ^ 90406822970612L;
      long j = i ^ 89562785762925L;
      long j2 = i ^ 91768710678636L;
      int kx = (int)((i ^ 91768710678636L) >>> 56);
      int lx = (int)((i ^ 91768710678636L) << 8 >>> 32);
      int i1 = (int)(j2 << 40 >>> 40);
      j2 = i ^ 17927651249914L;
      int j1 = (int)((i ^ 17927651249914L) >>> 48);
      int k1 = (int)((i ^ 17927651249914L) << 16 >>> 32);
      int l1 = (int)(j2 << 48 >>> 48);
      long i2 = i ^ 40699412422522L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985712280247344404L ^ i), (byte)kx, lx, i1, a<"k">(12632, 1464329121864065226L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(29210, 7171806249011340259L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, a<"k">(11778, 6034008232911060917L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, i2)
         .withVertexShader(q4.f(a<"k">(3243, 4985712280247344404L ^ i), (byte)kx, lx, i1, a<"k">(17862, 4747694129290433659L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985712280247344404L ^ i), (byte)kx, lx, i1, a<"k">(17862, 4747694129290433659L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(6068, 1461977599247386163L ^ i));
      RenderPipeline renderpipeline = hw.B(
            hw.R(builder, j, a<"k">(32463, 7240464723948040019L ^ i)),
            (char)j1,
            a<"k">(26211, 2857692650868766687L ^ i),
            UniformType.UNIFORM_BUFFER,
            k1,
            (short)l1
         )
         .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044574181428959470L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline S() {
      long i = a ^ 132984418145787L;
      long j = i ^ 136061704953698L;
      long j2 = i ^ 133853510785379L;
      int kx = (int)((i ^ 133853510785379L) >>> 56);
      int lx = (int)((i ^ 133853510785379L) << 8 >>> 32);
      int i1 = (int)(j2 << 40 >>> 40);
      j2 = i ^ 64346006249461L;
      int j1 = (int)((i ^ 64346006249461L) >>> 48);
      int k1 = (int)((i ^ 64346006249461L) << 16 >>> 32);
      int l1 = (int)(j2 << 48 >>> 48);
      long i2 = i ^ 17384712015477L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985735669086325787L ^ i), (byte)kx, lx, i1, a<"k">(20173, 895611928896196200L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(29210, 7171829586243613420L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, a<"k">(11778, 6034032191839841978L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, i2)
         .withVertexShader(q4.f(a<"k">(3243, 4985735669086325787L ^ i), (byte)kx, lx, i1, a<"k">(16370, 6548696717300252532L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985735669086325787L ^ i), (byte)kx, lx, i1, a<"k">(17862, 4747665285874500980L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(6068, 1461935033478059836L ^ i));
      RenderPipeline renderpipeline = hw.B(
            hw.R(builder, j, a<"k">(32463, 7240493550100282972L ^ i)),
            (char)j1,
            a<"k">(26211, 2857739129453962960L ^ i),
            UniformType.UNIFORM_BUFFER,
            k1,
            (short)l1
         )
         .withDepthStencilState(new DepthStencilState(CompareOp.LESS_THAN_OR_EQUAL, true))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044603071015848417L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline M() {
      long i = a ^ 79372030808405L;
      long i2 = i ^ 80813404511693L;
      int j = (int)((i ^ 80813404511693L) >>> 56);
      int kx = (int)((i ^ 80813404511693L) << 8 >>> 32);
      int lx = (int)(i2 << 40 >>> 40);
      i2 = i ^ 11301609462619L;
      int i1 = (int)((i ^ 11301609462619L) >>> 48);
      int j1 = (int)((i ^ 11301609462619L) << 16 >>> 32);
      int k1 = (int)(i2 << 48 >>> 48);
      long l1 = i ^ 69326495746779L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985718906423347381L ^ i), (byte)j, kx, lx, a<"k">(24518, 3706483497194904570L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(29210, 7171777624041944642L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_COLOR, a<"k">(25560, 8762330818579359688L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, l1)
         .withVertexShader(q4.f(a<"k">(3243, 4985718906423347381L ^ i), (byte)j, kx, lx, a<"k">(20789, 2271858429509227812L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985718906423347381L ^ i), (byte)j, kx, lx, a<"k">(3162, 6742158010101991506L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(6068, 1461953439098082194L ^ i));
      RenderPipeline renderpipeline = hw.B(builder, (char)i1, a<"k">(26211, 2857686082775212670L ^ i), UniformType.UNIFORM_BUFFER, j1, (short)k1)
         .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044585216359533903L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline m() {
      long i = a ^ 61015377498430L;
      long j = i ^ 57396658477991L;
      long k1 = i ^ 59587639221670L;
      int kx = (int)((i ^ 59587639221670L) >>> 56);
      int lx = (int)((i ^ 59587639221670L) << 8 >>> 32);
      int i1 = (int)(k1 << 40 >>> 40);
      long j1 = i ^ 70657974094512L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985673491400706270L ^ i), (byte)kx, lx, i1, a<"k">(27566, 7525222101175414674L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(29210, 7171765314702030377L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, a<"k">(11778, 6034119555184683647L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, j1)
         .withVertexShader(q4.f(a<"k">(3243, 4985673491400706270L ^ i), (byte)kx, lx, i1, a<"k">(25761, 6343981391365873908L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985673491400706270L ^ i), (byte)kx, lx, i1, a<"k">(25761, 6343981391365873908L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(6068, 1461868493204837369L ^ i));
      RenderPipeline renderpipeline = hw.R(builder, j, a<"k">(32463, 7240425945681377945L ^ i))
         .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044542034730372388L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline I() {
      long i = a ^ 136029892833302L;
      long j = i ^ 133016779668111L;
      long k1 = i ^ 135205680037006L;
      int kx = (int)((i ^ 135205680037006L) >>> 56);
      int lx = (int)((i ^ 135205680037006L) << 8 >>> 32);
      int i1 = (int)(k1 << 40 >>> 40);
      long j1 = i ^ 13789091359640L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985739229407701494L ^ i), (byte)kx, lx, i1, a<"k">(19539, 9202665858963155263L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(29210, 7171830981238593281L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, a<"k">(11778, 6034035194754976599L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, j1)
         .withVertexShader(q4.f(a<"k">(3243, 4985739229407701494L ^ i), (byte)kx, lx, i1, a<"k">(25761, 6343906937278235100L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985739229407701494L ^ i), (byte)kx, lx, i1, a<"k">(25761, 6343906937278235100L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(6068, 1461934230657921745L ^ i));
      RenderPipeline renderpipeline = hw.R(builder, j, a<"k">(32463, 7240492703657106353L ^ i))
         .withDepthStencilState(new DepthStencilState(CompareOp.LESS_THAN_OR_EQUAL, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044600061121489932L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline p() {
      long i = a ^ 82069225669197L;
      long j = i ^ 81268156745940L;
      long k1 = i ^ 83476195593941L;
      int kx = (int)((i ^ 83476195593941L) >>> 56);
      int lx = (int)((i ^ 83476195593941L) << 8 >>> 32);
      int i1 = (int)(k1 << 40 >>> 40);
      long j1 = i ^ 67728742259139L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985720607139732397L ^ i), (byte)kx, lx, i1, a<"k">(9391, 3475267872163705754L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(29210, 7171779359318336858L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, a<"k">(11778, 6033981386168776972L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, j1)
         .withVertexShader(q4.f(a<"k">(3243, 4985720607139732397L ^ i), (byte)kx, lx, i1, a<"k">(25761, 6343923349124608903L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985720607139732397L ^ i), (byte)kx, lx, i1, a<"k">(25761, 6343923349124608903L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(6068, 1461950776109858954L ^ i));
      RenderPipeline renderpipeline = hw.R(builder, j, a<"k">(32463, 7240474092320713194L ^ i))
         .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(true)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044583652898676311L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline L() {
      long i = a ^ 21729528423722L;
      long j = i ^ 18205297143731L;
      long k1 = i ^ 20395309001138L;
      int kx = (int)((i ^ 20395309001138L) >>> 56);
      int lx = (int)((i ^ 20395309001138L) << 8 >>> 32);
      int i1 = (int)(k1 << 40 >>> 40);
      long j1 = i ^ 111042693054116L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985642144333118666L ^ i), (byte)kx, lx, i1, a<"k">(32611, 8704652294338236182L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(29210, 7171734136682201661L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, a<"k">(11778, 6034079675023695467L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, j1)
         .withVertexShader(q4.f(a<"k">(3243, 4985642144333118666L ^ i), (byte)kx, lx, i1, a<"k">(25761, 6344021339648120032L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985642144333118666L ^ i), (byte)kx, lx, i1, a<"k">(25761, 6344021339648120032L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(6068, 1461907478911068141L ^ i));
      RenderPipeline renderpipeline = hw.R(builder, j, a<"k">(32463, 7240395893510786701L ^ i))
         .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, true))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044502944937752880L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline n() {
      long i = a ^ 41919185851395L;
      long j = i ^ 41152744578714L;
      long k1 = i ^ 43361886656667L;
      int kx = (int)((i ^ 43361886656667L) >>> 56);
      int lx = (int)((i ^ 43361886656667L) << 8 >>> 32);
      int i1 = (int)(k1 << 40 >>> 40);
      long j1 = i ^ 89187054915469L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985690388133907939L ^ i), (byte)kx, lx, i1, a<"k">(27974, 9016377291717143580L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(29210, 7171749105952125716L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, a<"k">(11778, 6034100699670589250L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, j1)
         .withVertexShader(q4.f(a<"k">(3243, 4985690388133907939L ^ i), (byte)kx, lx, i1, a<"k">(25761, 6343962363951408585L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985690388133907939L ^ i), (byte)kx, lx, i1, a<"k">(25761, 6343962363951408585L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(6068, 1461850153194821316L ^ i));
      RenderPipeline renderpipeline = hw.R(builder, j, a<"k">(32463, 7240442774105128868L ^ i))
         .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.LIGHTNING))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044561095078512665L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline U() {
      long i = a ^ 99829805276551L;
      long j = i ^ 98436296906526L;
      long k1 = i ^ 100625109192991L;
      int kx = (int)((i ^ 100625109192991L) >>> 56);
      int lx = (int)((i ^ 100625109192991L) << 8 >>> 32);
      int i1 = (int)(k1 << 40 >>> 40);
      long j1 = i ^ 50534996264457L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985702582119253095L ^ i), (byte)kx, lx, i1, a<"k">(27891, 7074629697851270157L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(29210, 7171796842873240208L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, a<"k">(11778, 6033999376529450694L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, j1)
         .withVertexShader(q4.f(a<"k">(3243, 4985702582119253095L ^ i), (byte)kx, lx, i1, a<"k">(25761, 6343941041019628621L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985702582119253095L ^ i), (byte)kx, lx, i1, a<"k">(25761, 6343941041019628621L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(6068, 1461967918550835008L ^ i));
      RenderPipeline renderpipeline = hw.R(builder, j, a<"k">(32463, 7240456400393877024L ^ i))
         .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.LIGHTNING))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044565582812496285L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline d() {
      long i = a ^ 77316321770428L;
      long j = i ^ 75986954793253L;
      long k1 = i ^ 78196054931236L;
      int kx = (int)((i ^ 78196054931236L) >>> 56);
      int lx = (int)((i ^ 78196054931236L) << 8 >>> 32);
      int i1 = (int)(k1 << 40 >>> 40);
      long j1 = i ^ 54344010457138L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder1 = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(13627, 3027685092100955023L ^ i), (byte)kx, lx, i1, a<"k">(19608, 2174781602688213609L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder1, a<"k">(25935, 6729522823963839403L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, a<"k">(26473, 7016415800442030473L ^ i));
      Builder builder = hw.s(builder1, vertexformat, PrimitiveTopology.TRIANGLES, j1)
         .withVertexShader(q4.f(a<"k">(3243, 4985725098050151004L ^ i), (byte)kx, lx, i1, a<"k">(8242, 8145367937471205087L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985725098050151004L ^ i), (byte)kx, lx, i1, a<"k">(25761, 6343927387990723190L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(20838, 2578679160537661359L ^ i));
      RenderPipeline renderpipeline = hw.R(builder, j, a<"k">(20889, 4744822464851328853L ^ i))
         .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
         .withColorTargetState(new ColorTargetState(new BlendFunction(BlendFactor.ZERO, BlendFactor.ONE_MINUS_SRC_COLOR, BlendFactor.ONE, BlendFactor.ZERO)))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(25881, 4009618014674914263L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline V() {
      long i = a ^ 27765801293174L;
      long j1 = i ^ 26454067665390L;
      int j = (int)((i ^ 26454067665390L) >>> 56);
      int kx = (int)((i ^ 26454067665390L) << 8 >>> 32);
      int lx = (int)(j1 << 40 >>> 40);
      long i1 = i ^ 121486676168440L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985631703438101654L ^ i), (byte)j, kx, lx, a<"k">(5055, 4810270597331260350L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(29210, 7171723681483715169L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_COLOR, a<"k">(5750, 8778283133643626054L ^ i));
      RenderPipeline renderpipeline = hw.s(builder, vertexformat, PrimitiveTopology.TRIANGLES, i1)
         .withVertexShader(q4.f(a<"k">(3243, 4985631703438101654L ^ i), (byte)j, kx, lx, a<"k">(10021, 9027396923643275017L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985631703438101654L ^ i), (byte)j, kx, lx, a<"k">(10021, 9027396923643275017L ^ i)))
         .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, true))
         .withColorTargetState(new ColorTargetState(BlendFunction.LIGHTNING))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044495810089617772L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline O() {
      long i = a ^ 69564261938666L;
      long j1 = i ^ 68218490747250L;
      int j = (int)((i ^ 68218490747250L) >>> 56);
      int kx = (int)((i ^ 68218490747250L) << 8 >>> 32);
      int lx = (int)(j1 << 40 >>> 40);
      long i1 = i ^ 79688178052708L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985664671533804554L ^ i), (byte)j, kx, lx, a<"k">(13926, 470964834607306446L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(29210, 7171756683871507197L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_COLOR, a<"k">(5750, 8778250165313582810L ^ i));
      RenderPipeline renderpipeline = hw.s(builder, vertexformat, PrimitiveTopology.TRIANGLES, i1)
         .withVertexShader(q4.f(a<"k">(3243, 4985664671533804554L ^ i), (byte)j, kx, lx, a<"k">(10021, 9027438688095700885L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985664671533804554L ^ i), (byte)j, kx, lx, a<"k">(10021, 9027438688095700885L ^ i)))
         .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044533210553821680L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline E() {
      long i = a ^ 72466539638129L;
      long j1 = i ^ 71088246432233L;
      int j = (int)((i ^ 71088246432233L) >>> 56);
      int kx = (int)((i ^ 71088246432233L) << 8 >>> 32);
      int lx = (int)(j1 << 40 >>> 40);
      long i1 = i ^ 60288570160895L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985728013052802193L ^ i), (byte)j, kx, lx, a<"k">(8929, 2731257342208039622L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(29210, 7171784597757528678L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_COLOR, a<"k">(5750, 8778327839079591489L ^ i));
      RenderPipeline renderpipeline = hw.s(builder, vertexformat, PrimitiveTopology.TRIANGLES, i1)
         .withVertexShader(q4.f(a<"k">(3243, 4985728013052802193L ^ i), (byte)j, kx, lx, a<"k">(10021, 9027352223043378958L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985728013052802193L ^ i), (byte)j, kx, lx, a<"k">(10021, 9027352223043378958L ^ i)))
         .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044593221367624043L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline t() {
      long i = a ^ 103266756985931L;
      long j1 = i ^ 101860546005203L;
      int j = (int)((i ^ 101860546005203L) >>> 56);
      int kx = (int)((i ^ 101860546005203L) << 8 >>> 32);
      int lx = (int)(j1 << 40 >>> 40);
      long i1 = i ^ 47101879427013L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985697223439130027L ^ i), (byte)j, kx, lx, a<"k">(3563, 1922798292738809037L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(29210, 7171789011977036636L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_COLOR, a<"k">(5750, 8778358635136190331L ^ i));
      RenderPipeline renderpipeline = hw.s(builder, vertexformat, PrimitiveTopology.TRIANGLES, i1)
         .withVertexShader(q4.f(a<"k">(3243, 4985697223439130027L ^ i), (byte)j, kx, lx, a<"k">(10021, 9027330244554602036L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985697223439130027L ^ i), (byte)j, kx, lx, a<"k">(10021, 9027330244554602036L ^ i)))
         .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044571217109555281L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline H() {
      long i = a ^ 41984667159716L;
      long j1 = i ^ 43296405274684L;
      int j = (int)((i ^ 43296405274684L) >>> 56);
      int kx = (int)((i ^ 43296405274684L) << 8 >>> 32);
      int lx = (int)(j1 << 40 >>> 40);
      long i1 = i ^ 89138719659818L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985690333423572292L ^ i), (byte)j, kx, lx, a<"k">(9413, 3117618789263359258L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(29210, 7171749169286278067L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_COLOR, a<"k">(5750, 8778225338794938260L ^ i));
      RenderPipeline renderpipeline = hw.s(builder, vertexformat, PrimitiveTopology.DEBUG_LINES, i1)
         .withVertexShader(q4.f(a<"k">(3243, 4985690333423572292L ^ i), (byte)j, kx, lx, a<"k">(18186, 8400643218915417804L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985690333423572292L ^ i), (byte)j, kx, lx, a<"k">(10021, 9027464094439128795L ^ i)))
         .withDepthStencilState(new DepthStencilState(CompareOp.ALWAYS_PASS, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044561063956943038L ^ i));
      return l0.E(renderpipeline);
   }

   private static final RenderPipeline o() {
      long i = a ^ 100025221276228L;
      long j1 = i ^ 100841608392412L;
      int j = (int)((i ^ 100841608392412L) >>> 56);
      int kx = (int)((i ^ 100841608392412L) << 8 >>> 32);
      int lx = (int)(j1 << 40 >>> 40);
      long i1 = i ^ 50326402824650L;
      l0 l0 = f;
      Snippet[] asnippet = new Snippet[]{w};
      Builder builder = RenderPipeline.builder(asnippet)
         .withLocation(q4.f(a<"k">(3243, 4985702657720843172L ^ i), (byte)j, kx, lx, a<"k">(32584, 2200581489389701242L ^ i)));
      Intrinsics.checkNotNullExpressionValue(builder, a<"k">(29210, 7171796625820910931L ^ i));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_COLOR, a<"k">(5750, 8778353194445103476L ^ i));
      RenderPipeline renderpipeline = hw.s(builder, vertexformat, PrimitiveTopology.DEBUG_LINES, i1)
         .withVertexShader(q4.f(a<"k">(3243, 4985702657720843172L ^ i), (byte)j, kx, lx, a<"k">(10021, 9027327000855400507L ^ i)))
         .withFragmentShader(q4.f(a<"k">(3243, 4985702657720843172L ^ i), (byte)j, kx, lx, a<"k">(10021, 9027327000855400507L ^ i)))
         .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
         .withColorTargetState(new ColorTargetState(BlendFunction.LIGHTNING))
         .withCull(false)
         .build();
      Intrinsics.checkNotNullExpressionValue(renderpipeline, a<"k">(2377, 2044565662685986398L ^ i));
      return l0.E(renderpipeline);
   }

   private static final String a(Identifier var0, ShaderType var1) {
      long i = a ^ 117094434020574L;
      long j = i ^ 259371864027L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(10186, 417045401517239878L ^ i));
      Intrinsics.checkNotNullParameter(var1, a<"k">(26418, 5080360687988108966L ^ i));
      return lz.B(j).getShaderManager().getShader(var0, var1);
   }

   static {
      long lx = a ^ 5641794692621L;
      long i2 = lx ^ 78438802287619L;
      int i1 = (int)((lx ^ 78438802287619L) >>> 48);
      int j1 = (int)((lx ^ 78438802287619L) << 16 >>> 32);
      int k1 = (int)(i2 << 48 >>> 48);
      xm.a<"m">(null, -6872481765327837946L, lx);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(lx >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(lx << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[74];
      int j = 0;
      String s = "<encrypted string table #1 — raw/blobs/l0/1.txt>";
      int kx = 12285 /* encrypted table #0, raw/blobs/l0/0.txt */;
      char c0 = 16;
      int l1 = -1;

      label27:
      while (true) {
         String s1 = s.substring(++l1, l1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((l1 += c0) >= kx) {
                     b = astring;
                     c = new String[74];
                     f = new l0();
                     P = new ArrayList();
                     Builder builder = RenderPipeline.builder(new Snippet[0]);
                     Intrinsics.checkNotNullExpressionValue(builder, a<"k">(31134, 7735616256469748464L ^ lx));
                     Snippet snippet = hw.B(builder, (char)i1, a<"k">(26076, 7272785964893558449L ^ lx), UniformType.UNIFORM_BUFFER, j1, (short)k1)
                        .buildSnippet();
                     Intrinsics.checkNotNullExpressionValue(snippet, a<"k">(20720, 2841390927725126578L ^ lx));
                     w = snippet;
                     S = LazyKt.lazy(l0::C);
                     O = LazyKt.lazy(l0::g);
                     v = LazyKt.lazy(l0::l);
                     t = LazyKt.lazy(l0::f);
                     h = LazyKt.lazy(l0::F);
                     C = LazyKt.lazy(l0::R);
                     J = LazyKt.lazy(l0::Q);
                     x = LazyKt.lazy(l0::J);
                     M = LazyKt.lazy(l0::j);
                     Z = LazyKt.lazy(l0::x);
                     d = LazyKt.lazy(l0::B);
                     Y = LazyKt.lazy(l0::S);
                     Q = LazyKt.lazy(l0::M);
                     k = LazyKt.lazy(l0::m);
                     L = LazyKt.lazy(l0::I);
                     A = LazyKt.lazy(l0::p);
                     u = LazyKt.lazy(l0::L);
                     R = LazyKt.lazy(l0::n);
                     I = LazyKt.lazy(l0::U);
                     B = LazyKt.lazy(l0::d);
                     r = LazyKt.lazy(l0::V);
                     g = LazyKt.lazy(l0::O);
                     W = LazyKt.lazy(l0::E);
                     F = LazyKt.lazy(l0::t);
                     G = LazyKt.lazy(l0::H);
                     U = LazyKt.lazy(l0::o);
                     return;
                  }

                  c0 = s.charAt(l1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((l1 += c0) < kx) {
                     c0 = s.charAt(l1);
                     continue label27;
                  }

                  s = "\u00e2\u00fd\u00a1\u00147\u00e6\u00c3_\u00cfn\u001c\u00bf\u001b\u00be\u00bf\u00a2\u0092\u00cb\u0082\u0086\u0090\u00d6\u008c\u0002\u001f\u00ab\u0089Ldv\u00b3\u00eb\u0012\u0092\u00b0s\u00ce\u008d\u00f5a5,\u0091=\u0005\u00d6\u00ea\u00918\u00cc\u00e7S\u0012X\u00c1A]b{0$\u0002\u00ad\u00f3\"\u0094\u00ec\u0088m\n\u00d0\u0084\u00ce \u00a8\u0087\u000bZ\u00a4\u00cdk_\u0012]$:$vd\u0080\u0012\u00d8.O\u0014u\u00d6\u00d6%\u00d0}\u00d0\u00f8\u00cff";
                  kx = "\u00e2\u00fd\u00a1\u00147\u00e6\u00c3_\u00cfn\u001c\u00bf\u001b\u00be\u00bf\u00a2\u0092\u00cb\u0082\u0086\u0090\u00d6\u008c\u0002\u001f\u00ab\u0089Ldv\u00b3\u00eb\u0012\u0092\u00b0s\u00ce\u008d\u00f5a5,\u0091=\u0005\u00d6\u00ea\u00918\u00cc\u00e7S\u0012X\u00c1A]b{0$\u0002\u00ad\u00f3\"\u0094\u00ec\u0088m\n\u00d0\u0084\u00ce \u00a8\u0087\u000bZ\u00a4\u00cdk_\u0012]$:$vd\u0080\u0012\u00d8.O\u0014u\u00d6\u00d6%\u00d0}\u00d0\u00f8\u00cff"
                     .length();
                  c0 = '0';
                  l1 = -1;
            }

            s1 = s.substring(++l1, l1 + c0);
            b0 = 0;
         }
      }
   }

   public static void S(String var0) {
      q = var0;
   }

   public static String e() {
      return q;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int lx;
         if ((lx = 255 & var0[kx]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 4706;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/l0", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         c[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/l0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
