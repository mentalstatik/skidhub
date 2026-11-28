package su.catlean.module.world;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.AfterReceivePacket;
import su.catlean.event.events.network.AfterSendPacket;
import su.catlean.event.events.player.AttackBlockEvent;
import su.catlean.event.events.player.CollisionEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.event.events.world.UpdateBlockBreakingProgressEvent;
import su.catlean.model.c;
import su.catlean.model.enums.v;
import su.catlean.model.enums.y;
import su.catlean.model.ii;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class SpeedMine2 extends Module {
   @NotNull
   public static final SpeedMine2 H;
   static final KProperty[] p;
   @NotNull
   private static final EnumSetting G;
   @NotNull
   private static final EnumSetting y;
   @NotNull
   private static final EnumSetting c;
   @NotNull
   private static final BoolSetting B;
   @NotNull
   private static final BoolSetting Y;
   @NotNull
   private static final BoolSetting o;
   @NotNull
   private static final EnumSetting O;
   @NotNull
   private static final EnumSetting U;
   @NotNull
   private static final EnumSetting X;
   @NotNull
   private static final BoolSetting v;
   @NotNull
   private static final EnumSetting N;
   @NotNull
   private static final FloatSetting a;
   @NotNull
   private static final FloatSetting w;
   @NotNull
   private static final BoolSetting q;
   @NotNull
   private static final BoolSetting P;
   @NotNull
   private static final BoolSetting n;
   @NotNull
   private static final BoolSetting R;
   @NotNull
   private static final EnumSetting i;
   @NotNull
   private static final GroupSetting e;
   @NotNull
   private static final EnumSetting F;
   @NotNull
   private static final EnumSetting Z;
   @NotNull
   private static final ColorSetting M;
   @NotNull
   private static final ColorSetting d;
   @NotNull
   private static final ii T;
   @Nullable
   private static BlockPos W;
   @Nullable
   private static BlockPos g;
   @NotNull
   private static AtomicBoolean L;
   @NotNull
   private static LinkedList V;
   @NotNull
   private static ConcurrentHashMap h;
   private static String Q;
   private static final long j = xf.a(4097649172029099556L, -8625038147815443862L, MethodHandles.lookup().lookupClass()).a(275252025136123L);
   private static final String[] r;
   private static final String[] s;
   private static final Map t = new HashMap(13);
   private static final long[] u;
   private static final Integer[] C;
   private static final Map D;
   private static final long[] I;
   private static final Long[] J;
   private static final Map S;

   private SpeedMine2(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 27225530326616L;
      super(b<"c">(16116, 3652032268389591580L ^ var1), SubCategories.H(), null, ix, 4, null);
   }

   @NotNull
   public final vp v(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 7967742763980L;
      return (vp)G.p(this, ix, p[0]);
   }

   @NotNull
   public final yc H(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 2901562178932L;
      return (yc)y.p(this, ix, p[1]);
   }

   @NotNull
   public final ka b(short var1, long var2) {
      long ix = ((long)var1 << 48 | var2 << 16 >>> 16) ^ j;
      long jx = ix ^ 111095009420602L;
      return (ka)c.p(this, jx, p[2]);
   }

   private final boolean c(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 26801444827000L;
      return (Boolean)B.p(this, ix, p[3]);
   }

   private final boolean IQ(char var1, short var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ j;
      long jx = ix ^ 137703838814344L;
      return (Boolean)Y.p(this, jx, p[4]);
   }

   public final boolean A(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 106614318080083L;
      return (Boolean)o.p(this, ix, p[5]);
   }

   private final kb C(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 101590161733533L;
      return (kb)O.p(this, ix, p[c<"a">(32469, 1247595114428412218L ^ var1)]);
   }

   private final vd O(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 96815472555682L;
      return (vd)U.p(this, ix, p[c<"a">(7030, 5614451489010406815L ^ var1)]);
   }

   @NotNull
   public final hq i(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 12460310472353L;
      return (hq)X.p(this, ix, p[c<"a">(5952, 7810066285261638023L ^ var1)]);
   }

   private final boolean IL(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 52553739194825L;
      return (Boolean)v.p(this, ix, p[c<"a">(31310, 2726692151637234684L ^ var1)]);
   }

   private final _x q(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 19225119196785L;
      return (_x)N.p(this, ix, p[c<"a">(3307, 8789189225936253662L ^ var1)]);
   }

   private final float V(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 7692491274523L;
      return ((Number)a.p(this, ix, p[c<"a">(11141, 2432526641516866279L ^ var1)])).floatValue();
   }

   private final float Iu(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 25180167799602L;
      return ((Number)w.p(this, ix, p[c<"a">(5969, 4946911226985475095L ^ var1)])).floatValue();
   }

   private final boolean m(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 63236057994926L;
      return (Boolean)q.p(this, ix, p[c<"a">(7365, 5152011301009027611L ^ var1)]);
   }

   private final boolean IB(char var1, char var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ j;
      long jx = ix ^ 7836928076975L;
      return (Boolean)P.p(this, jx, p[c<"a">(8959, 8456272724206302737L ^ ix)]);
   }

   private final boolean In(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 39572627768198L;
      return (Boolean)n.p(this, ix, p[c<"a">(14201, 1752482862760201402L ^ var1)]);
   }

   public final boolean L(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 61216231694404L;
      return (Boolean)R.p(this, ix, p[c<"a">(6526, 7000696854055207263L ^ var1)]);
   }

   private final tp Ih(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 128046624283246L;
      return (tp)i.p(this, ix, p[c<"a">(12348, 1747064038794744347L ^ var1)]);
   }

   private final Condition IW(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 92755853921710L;
      return (nl)e.p(this, ix, p[c<"a">(27641, 5339824734546320919L ^ var1)]);
   }

   private final m3 I0(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 100817164393179L;
      return (m3)F.p(this, ix, p[c<"a">(8949, 5098437139713065053L ^ var1)]);
   }

   private final l7 k(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 69704569102518L;
      return (l7)Z.p(this, ix, p[c<"a">(10848, 551793387649397408L ^ var1)]);
   }

   private final Color d(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 81426750089903L;
      return (Color)M.p(this, ix, p[c<"a">(14075, 7145305573452440637L ^ var1)]);
   }

   private final Color IF(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 58492805988164L;
      return (Color)d.p(this, ix, p[c<"a">(8204, 2564578240895313679L ^ var1)]);
   }

   @NotNull
   public final AtomicBoolean R() {
      return L;
   }

   public final void i(@NotNull AtomicBoolean var1, long var2) {
      var2 = j ^ var2;
      Intrinsics.checkNotNullParameter(var1, b<"c">(21672, 3015060301537767405L ^ var2));
      L = var1;
   }

   @NotNull
   public final LinkedList r() {
      return V;
   }

   public final void b(@NotNull LinkedList var1, long var2) {
      var2 = j ^ var2;
      Intrinsics.checkNotNullParameter(var1, b<"c">(9544, 8276282536335407976L ^ var2));
      V = var1;
   }

   @Override
   public void P(long var1) {
      long ix = var1 ^ 122117005761882L;
      this.t(lk.TOGGLE, ix);
   }

   @Override
   public void D(int var1, int var2) {
      long ix = (long)var1 << 32 | (long)var2 << 32 >>> 32;
      long jx = ix ^ 100532490985551L;
      this.t(lk.TOGGLE, jx);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   private final void t(lk var1, long var2) {
      var2 = j ^ var2;
      long ix = var2 ^ 123124763749749L;
      Module[] a_71 = xm.a<"m">(-1188226080305540235L, var2);
      Iterable iterable = V;
      Module[] a_7 = a_71;
      boolean flag = false;

      label38:
      for (Object object : iterable) {
         dl dl = (dl)object;
         boolean flag1 = false;

         try {
            dl.q(ix, var1);
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
            throw xm.a<"m">(nowhenbranchmatchedexception, -1201055225447746306L, var2);
         }

         do {
            try {
               a_71 = a_7;
               if (var2 > 0L) {
                  if (a_7 != null) {
                     return;
                  }

                  a_71 = a_7;
               }

               if (a_71 == null) {
                  continue label38;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception1) {
               throw xm.a<"m">(nowhenbranchmatchedexception1, -1201055225447746306L, var2);
            }
         } while (var2 < 0L);
         break;
      }

      V.clear();
      W = null;
      L.set(false);
   }

   @Flow(
      priority = -10
   )
   private final void C(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   @Flow
   private final void p(UpdateBlockBreakingProgressEvent var1) {
      long ix = j ^ 110749113940317L;
      long jx = ix ^ 39764196608885L;

      try {
         if (this.v(jx) == vp.PACKET) {
            var1.cancel();
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 6375914539007329233L, ix);
      }
   }

   @Flow
   private final void w(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   @Flow
   private final void u(AttackBlockEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   public final void G(@NotNull BlockPos param1, @NotNull Direction param2, byte param3, int param4, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   @Flow
   private final void O(AfterReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   @Flow
   private final void n(AfterSendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   @Flow
   private final void w(CollisionEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   public final boolean Y(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   public final boolean u(@NotNull BlockPos param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   private final void J(long var1) {
      var1 = j ^ var1;
      long ix = var1 ^ 47001345258820L;
      long i1 = var1 ^ 52360862665424L;
      int jx = (int)((var1 ^ 52360862665424L) >>> 32);
      int k = (int)((var1 ^ 52360862665424L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      Packet packet = (Packet)(new ServerboundContainerClosePacket(lz.l(ix).containerMenu.containerId));
      lh.r(jx, packet, k, l);
   }

   private final float E(BlockState param1, BlockPos param2, long param3, int param5, boolean param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   private final boolean x(BlockPos param1, short param2, int param3, short param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   private final float g(long param1, BlockState param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   private final float o(BlockState param1, long param2, int param4, boolean param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   private final int T(BlockPos param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   private final int c(BlockPos param1, boolean param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   private final boolean j(BlockPos param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   private final void Q(int param1, int param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   public final boolean a(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   @NotNull
   public final List u(long param1, boolean param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   public static List e(SpeedMine2 var0, long var1, boolean var3, int var4, Object var5) {
      var1 = j ^ var1;
      long ix = var1 ^ 78261897139840L;
      Module[] a_7 = xm.a<"m">(6039305285634240312L, var1);

      int jx;
      label20: {
         try {
            jx = var4 & 1;
            if (a_7 != null) {
               break label20;
            }

            if (jx == 0) {
               return var0.u(ix, (boolean)var3);
            }
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
            throw xm.a<"m">(nowhenbranchmatchedexception, 5987958083506784435L, var1);
         }

         jx = 1;
      }

      var3 = jx;
      return var0.u(ix, (boolean)var3);
   }

   private final boolean S(long param1, dl param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   private static final boolean IN() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   private static final boolean Q() {
      long ix = j ^ 108194545086535L;
      long jx = ix ^ 38433953481327L;

      try {
         if (H.v(jx) != vp.DAMAGE) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 1252504973740247755L, ix);
      }

      return false;
   }

   private static final boolean M() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   private static final boolean Ie() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   private static final boolean IC() {
      long ix = j ^ 135989322188483L;
      long jx = ix ^ 65136944887019L;

      try {
         if (H.v(jx) != vp.DAMAGE) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 2874936390664174671L, ix);
      }

      return false;
   }

   private static final boolean x() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   private static final boolean N() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine2.txt]
   }

   private static final boolean y() {
      long ix = j ^ 96763910319762L;
      long jx = ix ^ 27015374199994L;

      try {
         if (H.v(jx) != vp.DAMAGE) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 5743480156603798558L, ix);
      }

      return false;
   }

   private static final boolean X() {
      long ix = j ^ 89566462740829L;
      long jx = ix ^ 19680789674869L;

      try {
         if (H.v(jx) != vp.DAMAGE) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 2917199726139782097L, ix);
      }

      return false;
   }

   private static final boolean I6() {
      long ix = j ^ 93328717098472L;
      long jx = ix ^ 22481239777216L;

      try {
         if (H.v(jx) != vp.DAMAGE) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -8300419823069292700L, ix);
      }

      return false;
   }

   private static final boolean I() {
      long ix = j ^ 77834559459096L;
      long jx = ix ^ 6983047232816L;

      try {
         if (H.v(jx) != vp.DAMAGE) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -5891009516725914220L, ix);
      }

      return false;
   }

   private static final boolean IK() {
      long ix = j ^ 40795529162462L;
      long jx = ix ^ 111642982358262L;

      try {
         if (H.v(jx) == vp.DAMAGE) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 1150825690578916434L, ix);
      }

      return false;
   }

   private static final boolean U() {
      long ix = j ^ 4686794128370L;
      long jx = ix ^ 75662861453786L;

      try {
         if (H.v(jx) != vp.DAMAGE) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -2678326182341164674L, ix);
      }

      return false;
   }

   private static final boolean IO() {
      long ix = j ^ 140078747005692L;
      long jx = ix ^ 70321579000020L;

      try {
         if (H.v(jx) != vp.DAMAGE) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -7792679111579989904L, ix);
      }

      return false;
   }

   private static final boolean n() {
      long ix = j ^ 66663166537088L;
      long jx = ix ^ 136556892676008L;

      try {
         if (H.v(jx) != vp.DAMAGE) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 5523265154730678028L, ix);
      }

      return false;
   }

   private static final boolean IA() {
      long ix = j ^ 19610047070470L;
      long jx = ix ^ 89362342343470L;

      try {
         if (H.v(jx) != vp.DAMAGE) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -2296632323405481078L, ix);
      }

      return false;
   }

   private static final boolean f() {
      long ix = j ^ 49143441087775L;
      long jx = ix ^ 118891171901239L;

      try {
         if (H.v(jx) != vp.DAMAGE) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 8951331377505560467L, ix);
      }

      return false;
   }

   private static final boolean S() {
      long ix = j ^ 140504923383333L;
      long jx = ix ^ 69656874587149L;

      try {
         if (H.v(jx) != vp.DAMAGE) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 505484037995076777L, ix);
      }

      return false;
   }

   private static final boolean t() {
      long ix = j ^ 45920040083101L;
      long jx = ix ^ 115792534662325L;

      try {
         if (H.v(jx) != vp.DAMAGE) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 9204092133243544593L, ix);
      }

      return false;
   }

   private static final boolean h() {
      long ix = j ^ 134511784087614L;
      long jx = ix ^ 64621747888662L;

      try {
         if (H.v(jx) != vp.DAMAGE) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -1073876985525802318L, ix);
      }

      return false;
   }

   private static final boolean T() {
      long ix = j ^ 124069502442221L;
      long jx = ix ^ 53071666669765L;

      try {
         if (H.v(jx) != vp.DAMAGE) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -302910973386071967L, ix);
      }

      return false;
   }

   private static final boolean IP() {
      long ix = j ^ 123653174079033L;
      long jx = ix ^ 53762870483985L;

      try {
         if (H.v(jx) != vp.DAMAGE) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 1089827894028113077L, ix);
      }

      return false;
   }

   private static final boolean k(dl var0) {
      long ix = j ^ 102503366570542L;
      long jx = ix ^ 101039063722328L;
      Intrinsics.checkNotNull(var0);
      return dl.a(var0, false, jx, 1, null);
   }

   private static final boolean V(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final void Ip() {
      long ix = j ^ 49124554024626L;
      long jx = ix ^ 23297941636533L;
      Module[] a_71 = xm.a<"m">(-8700135998282007627L, ix);
      Iterable iterable = V;
      boolean flag = false;
      Module[] a_7 = a_71;

      for (Object object : iterable) {
         dl dl = (dl)object;
         boolean flag1 = false;

         try {
            dl.q(jx, lk.SWITCH);
            if (a_7 == null && a_7 == null) {
               continue;
            }
            break;
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
            throw xm.a<"m">(nowhenbranchmatchedexception, -8677164993285186498L, ix);
         }
      }
   }

   public static final int A(SpeedMine2 var0, BlockPos var1, long var2) {
      var2 = j ^ var2;
      long ix = var2 ^ 28762395609622L;
      return var0.T(var1, ix);
   }

   public static final _x l(long var0, int var2, rs var3) {
      long ix = (var0 << 32 | (long)var2 << 32 >>> 32) ^ j;
      long jx = ix ^ 122344632727488L;
      return var3.q(jx);
   }

   public static final void E(int var0, rs var1, int var2, char var3, int var4, int var5) {
      long ix = ((long)var0 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ j;
      long jx = ix ^ 48802722607042L;
      var1.Q(var4, var5, jx);
   }

   public static final kb E(long var0, rs var2) {
      var0 = j ^ var0;
      long ix = var0 ^ 25419838428077L;
      return var2.C(ix);
   }

   public static final vd Y(int var0, rs var1, char var2, short var3) {
      long ix = ((long)var0 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ j;
      long jx = ix ^ 113332784560897L;
      return var1.O(jx);
   }

   public static final boolean Z(SpeedMine2 var0, byte var1, int var2, int var3) {
      long ix = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ j;
      long jx = ix ^ 26235049019712L;
      return var0.IL(jx);
   }

   public static final BlockPos G() {
      return g;
   }

   public static final boolean H(long var0, rs var2, BlockPos var3) {
      var0 = j ^ var0;
      long ix = var0 ^ 15010512911639L;
      return var2.j(var3, ix);
   }

   public static final float Z(SpeedMine2 var0, long var1, BlockState var3, BlockPos var4, int var5, boolean var6) {
      var1 = j ^ var1;
      long ix = var1 ^ 9173029716084L;
      return var0.E(var3, var4, ix, var5, var6);
   }

   public static final tp t(long var0, rs var2) {
      var0 = j ^ var0;
      long ix = var0 ^ 34010998422591L;
      return var2.Ih(ix);
   }

   public static final ConcurrentHashMap IS() {
      return h;
   }

   public static final boolean R(SpeedMine2 var0, long var1) {
      var1 = j ^ var1;
      long l = var1 ^ 56649163109325L;
      int ix = (int)((var1 ^ 56649163109325L) >>> 48);
      int jx = (int)((var1 ^ 56649163109325L) << 16 >>> 48);
      int k = (int)(l << 32 >>> 32);
      return var0.IB((char)ix, (char)jx, k);
   }

   public static final boolean K(long var0, char var2, rs var3) {
      long ix = (var0 << 16 | (long)var2 << 48 >>> 48) ^ j;
      long jx = ix ^ 30241710166607L;
      return var3.m(jx);
   }

   public static final boolean m(SpeedMine2 var0, long var1, BlockPos var3) {
      var1 = j ^ var1;
      long l = var1 ^ 117571577182367L;
      int ix = (int)((var1 ^ 117571577182367L) >>> 48);
      int jx = (int)((var1 ^ 117571577182367L) << 16 >>> 32);
      int k = (int)(l << 48 >>> 48);
      return var0.x(var3, (short)ix, jx, (short)k);
   }

   public static final boolean I(long var0, byte var2, rs var3) {
      long ix = (var0 << 8 | (long)var2 << 56 >>> 56) ^ j;
      long jx = ix ^ 27759219261110L;
      return var3.c(jx);
   }

   public static final ii s() {
      return T;
   }

   public static final void N(BlockPos var0) {
      W = var0;
   }

   static {
      long l2 = j ^ 57398658836232L;
      long i3 = l2 ^ 43726862875458L;
      long l6 = l2 ^ 73864257544100L;
      int j3 = (int)((l2 ^ 73864257544100L) >>> 48);
      int k3 = (int)((l2 ^ 73864257544100L) << 16 >>> 32);
      int l3 = (int)(l6 << 48 >>> 48);
      long i4 = l2 ^ 45310462317951L;
      long j4 = l2 ^ 137052255673040L;
      long k4 = l2 ^ 101747261842275L;
      long l4 = l2 ^ 102906893855002L;
      long i5 = l2 ^ 34929150366754L;
      long j5 = l2 ^ 19016897139247L;
      xm.a<"m">(null, -8678603356213992245L, l2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i2 = 1; i2 < 8; i2++) {
         abyte5[i2] = (byte)(l2 << i2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[91];
      int j2 = 0;
      String s2 = "<encrypted string table #2 — raw/blobs/SpeedMine2/2.txt>";
      int k2 = 12955 /* encrypted table #0, raw/blobs/SpeedMine2/0.txt */;
      char c0 = 24;
      int k5 = -1;

      label72:
      while (true) {
         String s3 = s2.substring(++k5, k5 + c0);
         byte b2 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = b(abyte4).intern();
            switch (b2) {
               case 0:
                  astring[j2++] = s4;
                  if ((k5 += c0) >= k2) {
                     r = astring;
                     s = new String[91];
                     D = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(l2 << i1 * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[43];
                     int j1 = 0;
                     String s1 = "<encrypted string table #3 — raw/blobs/SpeedMine2/3.txt>";
                     int k1 = 1362 /* encrypted table #1, raw/blobs/SpeedMine2/1.txt */;
                     byte b1 = 0;

                     label54:
                     while (true) {
                        byte b3 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(b3, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        int l5 = j1++;
                        long j6 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b6 = -1;

                        while (true) {
                           long l1 = j6;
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
                           long k6 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b6) {
                              case 0:
                                 along2[l5] = k6;
                                 if (b1 >= k1) {
                                    u = along1;
                                    C = new Integer[43];
                                    S = new HashMap(13);
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte5[ix] = (byte)(l2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                                    long[] along = new long[2];
                                    int jx = 0;
                                    String sx = "u\u00f7n\u0013\u00e6\u008a\u00b385\u0001%\u00e4\u00de\u009b\u00a5D";
                                    int k = "u\u00f7n\u0013\u00e6\u008a\u00b385\u0001%\u00e4\u00de\u009b\u00a5D".length();
                                    byte b0 = 0;

                                    do {
                                       byte b5 = b0;
                                       b0 += 8;
                                       byte[] abyte = sx.substring(b5, b0).getBytes("ISO-8859-1");
                                       int i6 = jx++;
                                       long l = (abyte[0] & 255L) << 56
                                          | (abyte[1] & 255L) << 48
                                          | (abyte[2] & 255L) << 40
                                          | (abyte[3] & 255L) << 32
                                          | (abyte[4] & 255L) << 24
                                          | (abyte[5] & 255L) << 16
                                          | (abyte[6] & 255L) << 8
                                          | abyte[7] & 255L;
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
                                       k6 = (abyte1[0] & 255L) << 56
                                          | (abyte1[1] & 255L) << 48
                                          | (abyte1[2] & 255L) << 40
                                          | (abyte1[3] & 255L) << 32
                                          | (abyte1[4] & 255L) << 24
                                          | (abyte1[5] & 255L) << 16
                                          | (abyte1[6] & 255L) << 8
                                          | abyte1[7] & 255L;
                                       byte b7 = -1;
                                       along[i6] = k6;
                                    } while (b0 < k);

                                    I = along;
                                    J = new Long[2];
                                    KProperty[] akproperty = new KProperty[c<"a">(31358, 2677802424213705897L ^ l2)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(1466, 8643462959305550823L ^ l2), b<"c">(15539, 6229617870837240535L ^ l2), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(27791, 5909994326821995258L ^ l2), b<"c">(4774, 1082940387488529603L ^ l2), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(7625, 1916557078471766952L ^ l2), b<"c">(29048, 2342018941628915513L ^ l2), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(10895, 3038526677789361327L ^ l2), b<"c">(16113, 6762676924440367291L ^ l2), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(23582, 6183923738128822888L ^ l2), b<"c">(25272, 6375505666119863492L ^ l2), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(7049, 190839548716316122L ^ l2), b<"c">(5074, 8958204411144404410L ^ l2), 0
                                    );
                                    akproperty[c<"a">(26485, 7854499112054622592L ^ l2)] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(14951, 2256214829806310465L ^ l2), b<"c">(4679, 9182421476373625879L ^ l2), 0
                                    );
                                    akproperty[c<"a">(4815, 6927221726191287352L ^ l2)] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(25521, 4827439137347669497L ^ l2), b<"c">(18108, 4939522166723127434L ^ l2), 0
                                    );
                                    akproperty[c<"a">(4229, 2635535219325566587L ^ l2)] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(29302, 5463403376711343130L ^ l2), b<"c">(4257, 817820111041265299L ^ l2), 0
                                    );
                                    akproperty[c<"a">(31310, 2726763921613755560L ^ l2)] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(8486, 5023181978188009243L ^ l2), b<"c">(29431, 5692527492674526385L ^ l2), 0
                                    );
                                    akproperty[c<"a">(6073, 1438460794914699610L ^ l2)] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(22963, 3730849507613456276L ^ l2), b<"c">(1726, 527659072580643031L ^ l2), 0
                                    );
                                    akproperty[c<"a">(16555, 5623741028727172690L ^ l2)] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(17565, 8962840163510627004L ^ l2), b<"c">(30369, 5594867096008235152L ^ l2), 0
                                    );
                                    akproperty[c<"a">(22150, 8372562538966431860L ^ l2)] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(7084, 1704500394191091158L ^ l2), b<"c">(7462, 8075697516663993176L ^ l2), 0
                                    );
                                    akproperty[c<"a">(31088, 1999958923572778886L ^ l2)] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(16594, 2905235886377348744L ^ l2), b<"c">(24414, 8198247683063263593L ^ l2), 0
                                    );
                                    akproperty[c<"a">(6470, 6750424105303144378L ^ l2)] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(19810, 3193813472578380576L ^ l2), b<"c">(15885, 4269635980997480566L ^ l2), 0
                                    );
                                    akproperty[c<"a">(5427, 6758295865994705874L ^ l2)] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(32381, 7959927967370317824L ^ l2), b<"c">(1377, 3611513584664505144L ^ l2), 0
                                    );
                                    akproperty[c<"a">(6436, 4260159783642003417L ^ l2)] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(10246, 7345660345295849073L ^ l2), b<"c">(28900, 8221932916492312206L ^ l2), 0
                                    );
                                    akproperty[c<"a">(15851, 7459681436891403009L ^ l2)] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(11063, 3274192637329425735L ^ l2), b<"c">(25962, 3210548230641388334L ^ l2), 0
                                    );
                                    akproperty[c<"a">(25154, 2909466776429857981L ^ l2)] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(6110, 5276563971670768102L ^ l2), b<"c">(9236, 3928745514284599910L ^ l2), 0
                                    );
                                    akproperty[c<"a">(27361, 4597985979760870416L ^ l2)] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(32252, 2664075480901424066L ^ l2), b<"c">(3549, 5108314048211018661L ^ l2), 0
                                    );
                                    akproperty[c<"a">(24734, 4071602613297942085L ^ l2)] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(10345, 545860723409110605L ^ l2), b<"c">(10772, 8869377284334732404L ^ l2), 0
                                    );
                                    akproperty[c<"a">(4439, 8580284985959219131L ^ l2)] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(31243, 2651536619437397106L ^ l2), b<"c">(11840, 1835772084426096685L ^ l2), 0
                                    );
                                    akproperty[c<"a">(25884, 6618979468445551611L ^ l2)] = new PropertyReference1Impl(
                                       SpeedMine2.class, b<"c">(4834, 4161599199577078993L ^ l2), b<"c">(17755, 2679873981905185550L ^ l2), 0
                                    );
                                    p = akproperty;
                                    H = new SpeedMine2(j4);
                                    G = SettingFactory.P(
                                       H, b<"c">(23807, 8918034291294515927L ^ l2), vp.PACKET, i4, null, null, c<"a">(5969, 4946797242445003192L ^ l2), null
                                    );
                                    y = SettingFactory.P(H, b<"c">(1309, 1698592567988808575L ^ l2), yc.SEQUENTIAL, i4, null, SpeedMine2::IN, 4, null);
                                    c = SettingFactory.P(H, b<"c">(26721, 3406466540190467628L ^ l2), ka.OFF, i4, null, SpeedMine2::Q, 4, null);
                                    B = SettingFactory.r(H, b<"c">(25817, 413711394049788594L ^ l2), true, null, SpeedMine2::M, 4, l4, null);
                                    Y = SettingFactory.r(H, b<"c">(23211, 9192276672870495391L ^ l2), true, null, SpeedMine2::Ie, 4, l4, null);
                                    o = SettingFactory.r(H, b<"c">(8318, 3312115885849038349L ^ l2), false, null, SpeedMine2::IC, 4, l4, null);
                                    O = SettingFactory.P(H, b<"c">(5140, 2662306958963014214L ^ l2), su.catlean.model.enums.kb.NEW, i4, null, SpeedMine2::x, 4, null);
                                    U = SettingFactory.P(H, b<"c">(4742, 2931020110660271297L ^ l2), vd.ABORT, i4, null, SpeedMine2::N, 4, null);
                                    X = SettingFactory.P(H, b<"c">(4297, 2652060674405826186L ^ l2), hq.Alternative, i4, null, SpeedMine2::y, 4, null);
                                    v = SettingFactory.r(H, b<"c">(21852, 1575400101346196269L ^ l2), false, null, SpeedMine2::X, 4, l4, null);
                                    N = SettingFactory.P(H, b<"c">(31601, 7524440664443196755L ^ l2), _x.ONCE, i4, null, SpeedMine2::I6, 4, null);
                                    a = SettingFactory.H(
                                       H,
                                       b<"c">(3986, 718886836822761948L ^ l2),
                                       1.0F,
                                       RangesKt.rangeTo(0.5F, 2.0F),
                                       null,
                                       SpeedMine2::I,
                                       c<"a">(5952, 7809954475092670907L ^ l2),
                                       null,
                                       k4
                                    );
                                    w = SettingFactory.H(
                                       H,
                                       b<"c">(13687, 4915881354947156744L ^ l2),
                                       0.5F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       SpeedMine2::IK,
                                       c<"a">(5952, 7809954475092670907L ^ l2),
                                       null,
                                       k4
                                    );
                                    q = SettingFactory.r(H, b<"c">(22294, 3835618847857916253L ^ l2), true, null, SpeedMine2::U, 4, l4, null);
                                    P = SettingFactory.r(H, b<"c">(6863, 1104859758084420854L ^ l2), true, null, SpeedMine2::IO, 4, l4, null);
                                    n = SettingFactory.r(H, b<"c">(2253, 5100349041731626658L ^ l2), true, null, SpeedMine2::n, 4, l4, null);
                                    R = SettingFactory.r(H, b<"c">(9536, 1471845520755968874L ^ l2), true, null, SpeedMine2::IA, 4, l4, null);
                                    i = SettingFactory.P(H, b<"c">(28408, 2263287448666177745L ^ l2), tp.NONE, i4, null, SpeedMine2::f, 4, null);
                                    e = SettingFactory.f(H, b<"c">(26273, 2366547633654139126L ^ l2), null, SpeedMine2::S, 2, i5, null);
                                    F = SettingFactory.n(H, b<"c">(26677, 1592148763596228218L ^ l2), m3.Shrink, (short)j3, H.IW(i3), k3, (short)l3, SpeedMine2::t);
                                    Z = SettingFactory.n(H, b<"c">(13177, 5672643420455132508L ^ l2), l7.AIR_REBREAK, (short)j3, H.IW(i3), k3, (short)l3, SpeedMine2::h);
                                    M = SettingFactory.B(
                                       H,
                                       b<"c">(26906, 5490696157512107844L ^ l2),
                                       new Color(c<"a">(8247, 1453607152031059652L ^ l2), 0, 0, c<"a">(14829, 2460647032454403855L ^ l2)),
                                       j5,
                                       H.IW(i3),
                                       SpeedMine2::T
                                    );
                                    d = SettingFactory.B(
                                       H,
                                       b<"c">(3064, 418294553184953763L ^ l2),
                                       new Color(
                                          c<"a">(15959, 8093901495859138743L ^ l2),
                                          c<"a">(26367, 3810765006891517967L ^ l2),
                                          0,
                                          c<"a">(14829, 2460647032454403855L ^ l2)
                                       ),
                                       j5,
                                       H.IW(i3),
                                       SpeedMine2::IP
                                    );
                                    T = new ii();
                                    L = new AtomicBoolean(false);
                                    V = new LinkedList();
                                    h = new ConcurrentHashMap();
                                    return;
                                 }
                                 break;
                              default:
                                 along2[l5] = k6;
                                 if (b1 < k1) {
                                    continue label54;
                                 }

                                 s1 = "\u00eb\u00b5\u0085T\u00a2\u00d9RUQ\u0092Du\u00de\u0081] ";
                                 k1 = "\u00eb\u00b5\u0085T\u00a2\u00d9RUQ\u0092Du\u00de\u0081] ".length();
                                 b1 = 0;
                           }

                           byte b4 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b4, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           l5 = j1++;
                           j6 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           b6 = 0;
                        }
                     }
                  }

                  c0 = s2.charAt(k5);
                  break;
               default:
                  astring[j2++] = s4;
                  if ((k5 += c0) < k2) {
                     c0 = s2.charAt(k5);
                     continue label72;
                  }

                  s2 = "\u00f2-\u0094Ff\u00c4\u00a9\u007f\u001f\u00b4`\u00d1}P\u00f9%\u00ee'\u00a93\u00ee\u00b4\u0088\u0014\u000e\u0018d\u00cf76\u00ac\r \u00e7r\u00fe\u009b\u001a\u0097\u00d6X\u0084yJ\u00c2\u00b8y\u00a6\u00f5\u00a7W\u00f2\u008b_\u0013\u00f1\u0017\u00d2m5\u0094\u00171D\u00be";
                  k2 = "\u00f2-\u0094Ff\u00c4\u00a9\u007f\u001f\u00b4`\u00d1}P\u00f9%\u00ee'\u00a93\u00ee\u00b4\u0088\u0014\u000e\u0018d\u00cf76\u00ac\r \u00e7r\u00fe\u009b\u001a\u0097\u00d6X\u0084yJ\u00c2\u00b8y\u00a6\u00f5\u00a7W\u00f2\u008b_\u0013\u00f1\u0017\u00d2m5\u0094\u00171D\u00be"
                     .length();
                  c0 = ' ';
                  k5 = -1;
            }

            s3 = s2.substring(++k5, k5 + c0);
            b2 = 0;
         }
      }
   }

   public static void x(String var0) {
      Q = var0;
   }

   public static String w() {
      return Q;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 26889;
      if (s[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])t.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               t.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/rs", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = r[ix].getBytes("ISO-8859-1");
         s[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return s[ix];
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
         throw new RuntimeException("su/catlean/rs" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 27015;
      if (C[ix] == null) {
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
         long jx = u[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])D.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               D.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/rs", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         C[ix] = k;
      }

      return C[ix];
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
         throw new RuntimeException("su/catlean/rs" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static long e(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 9469;
      if (J[ix] == null) {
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
         long jx = I[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])S.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               S.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/rs", exception);
         }

         long k = (abyte2[0] & 255L) << 56
            | (abyte2[1] & 255L) << 48
            | (abyte2[2] & 255L) << 40
            | (abyte2[3] & 255L) << 32
            | (abyte2[4] & 255L) << 24
            | (abyte2[5] & 255L) << 16
            | (abyte2[6] & 255L) << 8
            | abyte2[7] & 255L;
         J[ix] = k;
      }

      return J[ix];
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
         throw new RuntimeException("su/catlean/rs" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
