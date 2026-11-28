package su.catlean.module.movement;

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
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.AfterSendPacket;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.AfterElytraEvent;
import su.catlean.event.events.player.MoveEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.PreElytraEvent;
import su.catlean.event.events.player.PreSyncEvent;
import su.catlean.event.events.player.SetPoseEvent;
import su.catlean.event.events.world.FireWorkVelocityEvent;
import su.catlean.model.ii;
import su.catlean.model.o;
import su.catlean.module.Module;
import su.catlean.setting.Keybind;

public final class ElytraAutoSwap extends Module {
   @NotNull
   public static final ElytraAutoSwap P4;
   static final KProperty[] PH;
   @NotNull
   private static final EnumSetting PY;
   @NotNull
   private static final BoolSetting s;
   @NotNull
   private static final KeybindSetting P2;
   @NotNull
   private static final BoolSetting PZ;
   @NotNull
   private static final BoolSetting g;
   @NotNull
   private static final BoolSetting PV;
   @NotNull
   private static final BoolSetting q;
   @NotNull
   private static final EnumSetting r;
   @NotNull
   private static final EnumSetting Q;
   @NotNull
   private static final FloatSetting R;
   @NotNull
   private static final FloatSetting Pw;
   @NotNull
   private static final IntSetting d;
   @NotNull
   private static final BoolSetting Pu;
   @NotNull
   private static final FloatSetting Pz;
   @NotNull
   private static final FloatSetting F;
   @NotNull
   private static final BoolSetting O;
   @NotNull
   private static final BoolSetting PI;
   @NotNull
   private static final BoolSetting B;
   @NotNull
   private static final BoolSetting y;
   @NotNull
   private static final BoolSetting Z;
   @NotNull
   private static final BoolSetting P;
   @NotNull
   private static final BoolSetting i;
   @NotNull
   private static final BoolSetting T;
   @NotNull
   private static final FloatSetting G;
   @NotNull
   private static final FloatSetting Pm;
   @NotNull
   private static final FloatSetting j;
   @NotNull
   private static final BoolSetting M;
   @NotNull
   private static final FloatSetting h;
   @NotNull
   private static final BoolSetting Y;
   @NotNull
   private static final IntSetting N;
   @NotNull
   private static final FloatSetting PK;
   @NotNull
   private static final BoolSetting X;
   @NotNull
   private static final FloatSetting W;
   @NotNull
   private static final FloatSetting Py;
   @NotNull
   private static final FloatSetting Ps;
   @NotNull
   private static final FloatSetting Pd;
   @NotNull
   private static final IntSetting o;
   @NotNull
   private static final EnumSetting p;
   @NotNull
   private static final IntSetting PO;
   @NotNull
   private static final IntSetting C;
   @NotNull
   private static final BoolSetting Pt;
   @NotNull
   private static final BoolSetting D;
   @NotNull
   private static final BoolSetting U;
   @NotNull
   private static final BoolSetting PL;
   @NotNull
   private static final BoolSetting Pg;
   @NotNull
   private static final BoolSetting J;
   @NotNull
   private static final FloatSetting e;
   @NotNull
   private static final FloatSetting H;
   @NotNull
   private static final FloatSetting PW;
   @NotNull
   private static final FloatSetting n;
   @NotNull
   private static final FloatSetting Po;
   @NotNull
   private static final FloatSetting P5;
   @NotNull
   private static final FloatSetting v;
   @NotNull
   private static final FloatSetting Pj;
   @NotNull
   private static final FloatSetting P8;
   @NotNull
   private static final FloatSetting PM;
   @NotNull
   private static final FloatSetting Pa;
   @NotNull
   private static final FloatSetting a;
   @NotNull
   private static final FloatSetting c;
   @NotNull
   private static final FloatSetting Pk;
   @NotNull
   private static final FloatSetting P1;
   @NotNull
   private static final FloatSetting I;
   @NotNull
   private static final FloatSetting Pc;
   @NotNull
   private static final FloatSetting u;
   @NotNull
   private static final FloatSetting P3;
   @NotNull
   private static final ii w;
   @NotNull
   private static final ii t;
   private static boolean V;
   private static boolean L;
   private static float S;
   private static float PR;
   private static float PQ;
   private static int[] P7;
   private static final long ab = xf.a(4895384182895251788L, 7017096127738887921L, MethodHandles.lookup().lookupClass()).a(28255690967579L);
   private static final String[] fb;
   private static final String[] gb;
   private static final Map hb = new HashMap(13);
   private static final long[] lb;
   private static final Integer[] mb;
   private static final Map nb;

   private ElytraAutoSwap(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 106967313615313L;
      super(b<"j">(19365, 402384630256279384L ^ var1), SubCategories.k(), null, ix, 4, null);
   }

   @NotNull
   public final fy jo(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 46970569728795L;
      return (fy)PY.p(this, ix, PH[0]);
   }

   public final boolean Ga(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 16403037619121L;
      return (Boolean)s.p(this, ix, PH[1]);
   }

   @NotNull
   public final Keybind ji(char var1, int var2, char var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 70201209518502L;
      return (dd)P2.p(this, jx, PH[2]);
   }

   public final boolean q(char var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 58743874851901L;
      return (Boolean)PZ.p(this, jx, PH[3]);
   }

   public final boolean Gw(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 90404344607873L;
      return (Boolean)g.p(this, ix, PH[4]);
   }

   public final boolean jb(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 2157049459650L;
      return (Boolean)PV.p(this, ix, PH[5]);
   }

   public final boolean j7(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 103742426866633L;
      return (Boolean)q.p(this, ix, PH[c<"w">(10838, 6738605231698016013L ^ var1)]);
   }

   @NotNull
   public final vs GA(long var1, byte var3) {
      long ix = (var1 << 8 | (long)var3 << 56 >>> 56) ^ ab;
      long jx = ix ^ 1656162596200L;
      return (vs)r.p(this, jx, PH[c<"w">(15254, 522479170079862803L ^ ix)]);
   }

   @NotNull
   public final n1 G_(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 136699343881527L;
      return (n1)Q.p(this, ix, PH[c<"w">(10386, 2928585605308109645L ^ var1)]);
   }

   public final float jK(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 122480364243376L;
      return ((Number)R.p(this, ix, PH[c<"w">(16429, 4489255881847846764L ^ var1)])).floatValue();
   }

   public final float G6(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 61430592368553L;
      return ((Number)Pw.p(this, ix, PH[c<"w">(1497, 1659014388796052622L ^ var1)])).floatValue();
   }

   public final int jQ(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 46092605692674L;
      return ((Number)d.p(this, ix, PH[c<"w">(11752, 3906619260264646665L ^ var1)])).intValue();
   }

   public final boolean jg(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 104648353134201L;
      return (Boolean)Pu.p(this, ix, PH[c<"w">(15110, 100362326937973643L ^ var1)]);
   }

   public final float h(char var1, int var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 116585889419979L;
      return ((Number)Pz.p(this, jx, PH[c<"w">(8660, 4244798341091708367L ^ ix)])).floatValue();
   }

   public final float Y(int var1, byte var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40) ^ ab;
      long jx = ix ^ 71752021622875L;
      return ((Number)F.p(this, jx, PH[c<"w">(30446, 4234933120879691846L ^ ix)])).floatValue();
   }

   public final boolean f(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 117782350724312L;
      return (Boolean)O.p(this, ix, PH[c<"w">(25932, 7165762170536666988L ^ var1)]);
   }

   public final boolean GV(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 85549992309024L;
      return (Boolean)PI.p(this, ix, PH[c<"w">(4741, 6486707631082233153L ^ var1)]);
   }

   public final boolean jv(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 116894712619471L;
      return (Boolean)B.p(this, ix, PH[c<"w">(20486, 2961447319937814288L ^ var1)]);
   }

   public final boolean d(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 37929774732328L;
      return (Boolean)y.p(this, ix, PH[c<"w">(32492, 7282099000948561008L ^ var1)]);
   }

   public final boolean N(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 36651369064977L;
      return (Boolean)Z.p(this, ix, PH[c<"w">(32397, 1461437817426750020L ^ var1)]);
   }

   public final boolean m(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 59328404621371L;
      return (Boolean)P.p(this, ix, PH[c<"w">(645, 5977433445131400296L ^ var1)]);
   }

   public final boolean j6(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 60808905839754L;
      return (Boolean)i.p(this, ix, PH[c<"w">(21566, 6616960361655221844L ^ var1)]);
   }

   public final boolean T(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 93528923247936L;
      return (Boolean)T.p(this, ix, PH[c<"w">(8288, 1788224114285612029L ^ var1)]);
   }

   public final float j5(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 78334368336145L;
      return ((Number)G.p(this, ix, PH[c<"w">(11292, 895012010493696990L ^ var1)])).floatValue();
   }

   public final float Gd(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 33281427259388L;
      return ((Number)Pm.p(this, ix, PH[c<"w">(31181, 5393924764470343866L ^ var1)])).floatValue();
   }

   public final float jf(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 84533571973576L;
      return ((Number)j.p(this, ix, PH[c<"w">(6192, 1687856281049519940L ^ var1)])).floatValue();
   }

   public final boolean U(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 74394886773848L;
      return (Boolean)M.p(this, ix, PH[c<"w">(26846, 5572573761530743417L ^ var1)]);
   }

   public final float Gg(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 2756305735659L;
      return ((Number)h.p(this, ix, PH[c<"w">(25853, 367981179767494093L ^ var1)])).floatValue();
   }

   public final boolean S(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 99133553337635L;
      return (Boolean)Y.p(this, ix, PH[c<"w">(107, 3391202235356994547L ^ var1)]);
   }

   public final int R(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 11103504646143L;
      return ((Number)N.p(this, ix, PH[c<"w">(7618, 1416014391399259382L ^ var1)])).intValue();
   }

   public final float k(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 91712821535367L;
      return ((Number)PK.p(this, ix, PH[c<"w">(20894, 6761855252661030396L ^ var1)])).floatValue();
   }

   public final boolean y(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 63780682807260L;
      return (Boolean)X.p(this, ix, PH[c<"w">(29848, 3206159233721105890L ^ var1)]);
   }

   public final float jY(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 140662888454697L;
      return ((Number)W.p(this, ix, PH[c<"w">(16570, 6564204064849994846L ^ var1)])).floatValue();
   }

   public final float Go(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 71882254943078L;
      return ((Number)Py.p(this, ix, PH[c<"w">(24088, 1916712137185747842L ^ var1)])).floatValue();
   }

   public final float je(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 103839154780597L;
      return ((Number)Ps.p(this, ix, PH[c<"w">(18884, 1712950787454193329L ^ var1)])).floatValue();
   }

   public final float jr(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 40762507019550L;
      return ((Number)Pd.p(this, ix, PH[c<"w">(13172, 7604597704266959054L ^ var1)])).floatValue();
   }

   public final int a(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 101285701443235L;
      return ((Number)o.p(this, ix, PH[c<"w">(3672, 3645364287411351049L ^ var1)])).intValue();
   }

   @NotNull
   public final ck ja(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 23454228280044L;
      return (ck)p.p(this, ix, PH[c<"w">(9483, 6386941612384545067L ^ var1)]);
   }

   public final int GP(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 18162612463809L;
      return ((Number)PO.p(this, ix, PH[c<"w">(8183, 7898512230679267812L ^ var1)])).intValue();
   }

   public final int Ge(short var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 49747739822291L;
      return ((Number)C.p(this, jx, PH[c<"w">(32589, 6585295390193191198L ^ ix)])).intValue();
   }

   public final boolean jc(int var1, int var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 75893806687670L;
      return (Boolean)Pt.p(this, jx, PH[c<"w">(11845, 8728250793842406670L ^ ix)]);
   }

   public final boolean jH(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 38437645791831L;
      return (Boolean)D.p(this, ix, PH[c<"w">(15502, 6365103585330638964L ^ var1)]);
   }

   public final boolean jT(byte var1, int var2, int var3) {
      long ix = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ ab;
      long jx = ix ^ 20370079517724L;
      return (Boolean)U.p(this, jx, PH[c<"w">(29537, 2326706409484501402L ^ ix)]);
   }

   public final boolean jh(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 124781435336090L;
      return (Boolean)PL.p(this, ix, PH[c<"w">(27175, 456090444777546108L ^ var1)]);
   }

   public final boolean jJ(int var1, char var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 47377653848299L;
      return (Boolean)Pg.p(this, jx, PH[c<"w">(387, 8875985753086912393L ^ ix)]);
   }

   public final boolean G5(int var1, int var2, byte var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ ab;
      long jx = ix ^ 97285852733622L;
      return (Boolean)J.p(this, jx, PH[c<"w">(1446, 7091754935623981969L ^ ix)]);
   }

   public final float j2(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 136374970590242L;
      return ((Number)e.p(this, ix, PH[c<"w">(12255, 873595804747085179L ^ var1)])).floatValue();
   }

   public final float GZ(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 733365009752L;
      return ((Number)H.p(this, ix, PH[c<"w">(463, 5749660487374357039L ^ var1)])).floatValue();
   }

   public final float G1(long var1, int var3) {
      long ix = (var1 << 32 | (long)var3 << 32 >>> 32) ^ ab;
      long jx = ix ^ 26933548357454L;
      return ((Number)PW.p(this, jx, PH[c<"w">(14941, 4237263838850913204L ^ ix)])).floatValue();
   }

   public final float Q(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 78471959345912L;
      return ((Number)n.p(this, ix, PH[c<"w">(17053, 7637111878062081768L ^ var1)])).floatValue();
   }

   public final float GN(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 60986417151569L;
      return ((Number)Po.p(this, ix, PH[c<"w">(5812, 9047544250736793205L ^ var1)])).floatValue();
   }

   public final float n(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 42638255168528L;
      return ((Number)P5.p(this, ix, PH[c<"w">(16007, 5825585303831583821L ^ var1)])).floatValue();
   }

   public final float jB(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 136265062390066L;
      return ((Number)v.p(this, ix, PH[c<"w">(5296, 4480384974777332599L ^ var1)])).floatValue();
   }

   public final float Gp(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 56364588101719L;
      return ((Number)Pj.p(this, ix, PH[c<"w">(10595, 3155639942353610691L ^ var1)])).floatValue();
   }

   public final float Gm(char var1, int var2, char var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 61989329642421L;
      return ((Number)P8.p(this, jx, PH[c<"w">(1278, 516480779818473961L ^ ix)])).floatValue();
   }

   public final float jm(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 128832626374956L;
      return ((Number)PM.p(this, ix, PH[c<"w">(32586, 4235656460374571145L ^ var1)])).floatValue();
   }

   public final float c(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 33437557809220L;
      return ((Number)Pa.p(this, ix, PH[c<"w">(6236, 4823483021871990407L ^ var1)])).floatValue();
   }

   public final float v(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 135767782056813L;
      return ((Number)a.p(this, ix, PH[c<"w">(11379, 6310644827935699331L ^ var1)])).floatValue();
   }

   public final float GI(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 59991895952080L;
      return ((Number)c.p(this, ix, PH[c<"w">(19400, 2579383560974352304L ^ var1)])).floatValue();
   }

   public final float jz(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 89201315569201L;
      return ((Number)Pk.p(this, ix, PH[c<"w">(27221, 9015186636851743428L ^ var1)])).floatValue();
   }

   public final float jG(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 6173691640210L;
      return ((Number)P1.p(this, ix, PH[c<"w">(14840, 4551901921268891327L ^ var1)])).floatValue();
   }

   public final float w(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 116702778396185L;
      return ((Number)I.p(this, ix, PH[c<"w">(8020, 9100442644069560307L ^ var1)])).floatValue();
   }

   public final float ju(short var1, int var2, char var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 127171338166396L;
      return ((Number)Pc.p(this, jx, PH[c<"w">(1010, 3140946477800840565L ^ ix)])).floatValue();
   }

   public final float jO(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 21659245322114L;
      return ((Number)u.p(this, ix, PH[c<"w">(22078, 5012615819621431103L ^ var1)])).floatValue();
   }

   public final float jM(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 130824669679518L;
      return ((Number)P3.p(this, ix, PH[c<"w">(13141, 5376841902728856132L ^ var1)])).floatValue();
   }

   @NotNull
   public final ii jC() {
      return w;
   }

   @NotNull
   public final ii GM() {
      return t;
   }

   public final boolean X() {
      return V;
   }

   public final void Q(boolean var1) {
      V = var1;
   }

   public final boolean A() {
      return L;
   }

   public final void D(boolean var1) {
      L = var1;
   }

   public final float j8() {
      return S;
   }

   public final void t(float var1) {
      S = var1;
   }

   public final float jA() {
      return PR;
   }

   public final void M(float var1) {
      PR = var1;
   }

   public final float jI() {
      return PQ;
   }

   public final void D(float var1) {
      PQ = var1;
   }

   @Override
   public void D(int param1, int param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   @Flow
   private final void H(PreElytraEvent var1) {
      long ix = ab ^ 114233030462290L;
      long jx = ix ^ 12027957246381L;
      long j1 = ix ^ 50366032757214L;
      int k = (int)((ix ^ 50366032757214L) >>> 32);
      int l = (int)((ix ^ 50366032757214L) << 32 >>> 48);
      int i1 = (int)(j1 << 48 >>> 48);
      this.jo(jx).y().M(k, (short)l, var1, i1);
   }

   @Flow
   private final void O(AfterElytraEvent var1) {
      long ix = ab ^ 54529966390138L;
      long jx = ix ^ 101759425644933L;
      int k = (int)((ix ^ 72762766847782L) >>> 56);
      long l = (ix ^ 72762766847782L) << 8 >>> 8;
      this.jo(jx).y().l((byte)k, l, var1);
   }

   @Flow
   private final void A(PreSyncEvent var1) {
      long ix = ab ^ 92650206508856L;
      long jx = ix ^ 63047025034695L;
      long k = ix ^ 19073681314135L;
      this.jo(jx).y().M(var1, k);
   }

   @Flow(
      priority = -20
   )
   public final void a(@NotNull MoveEvent var1) {
      long ix = ab ^ 87137935721451L;
      long jx = ix ^ 120976233847994L;
      long k = ix ^ 37748074950932L;
      Intrinsics.checkNotNullParameter(var1, "e");
      this.jo(k).y().L(var1, jx);
   }

   @Flow
   public final void A(@NotNull AfterSendPacket var1) {
      long ix = ab ^ 92018307221037L;
      long jx = ix ^ 68874761303250L;
      long k = ix ^ 95185302955100L;
      Intrinsics.checkNotNullParameter(var1, "e");
      this.jo(jx).y().b(k, var1);
   }

   @Flow
   public final void Z(@NotNull ReceivePacket var1) {
      long ix = ab ^ 68235286860300L;
      long jx = ix ^ 60733292082415L;
      long k = ix ^ 91378871001331L;
      Intrinsics.checkNotNullParameter(var1, "e");
      this.jo(k).y().N(var1, jx);
   }

   @Flow
   public final void r(@NotNull PlayerUpdateEvent var1) {
      long ix = ab ^ 132683308913712L;
      long jx = ix ^ 23880896046799L;
      long k = ix ^ 102618755247317L;
      Intrinsics.checkNotNullParameter(var1, "e");
      this.jo(jx).y().I(var1, k);
   }

   @Flow
   private final void D(FireWorkVelocityEvent var1) {
      long ix = ab ^ 114928543156993L;
      long jx = ix ^ 6126432221694L;
      long j1 = ix ^ 105025035565740L;
      int k = (int)((ix ^ 105025035565740L) >>> 32);
      int l = (int)((ix ^ 105025035565740L) << 32 >>> 48);
      int i1 = (int)(j1 << 48 >>> 48);
      this.jo(jx).y().o(k, l, var1, i1);
   }

   @Flow
   private final void R(SetPoseEvent var1) {
      long ix = ab ^ 43467628587206L;
      long jx = ix ^ 82034171189817L;
      this.jo(jx).y().b(var1);
   }

   @Flow
   private final void c(ReceivePacket var1) {
      long ix = ab ^ 122372387893679L;
      long jx = (ix ^ 19489000874775L) >>> 32;
      int k = (int)((ix ^ 19489000874775L) << 32 >>> 32);
      long l = ix ^ 2579188171600L;
      this.jo(l).y().W(var1, jx, k);
   }

   @Override
   public void P(long var1) {
      long ix = var1 ^ 119678995952554L;
      long i1 = var1 ^ 86894099349108L;
      int jx = (int)((var1 ^ 86894099349108L) >>> 32);
      int k = (int)((var1 ^ 86894099349108L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      this.jo(ix).y().l(jx, (short)k, (short)l);
   }

   public final boolean Gh(long var1) {
      var1 = ab ^ var1;
      long ix = var1 ^ 124361410197424L;
      return Intrinsics.areEqual(lz.l(ix).getInventory().getItem(c<"w">(24064, 2128574217261494519L ^ var1)).getItem(), Items.ELYTRA);
   }

   public final boolean C(long param1, @NotNull ItemStack param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   public final void L(long param1, @NotNull String param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   public static void a(long var0, bk var2, String var3, int var4, Object var5) {
      var0 = ab ^ var0;
      long ix = var0 ^ 33141964358001L;
      if ((var4 & 1) != 0) {
         var3 = "";
      }

      var2.L(ix, var3);
   }

   @NotNull
   public final String N(@NotNull String var1, long var2, @NotNull Object[] var4) {
      var2 = ab ^ var2;
      long ix = var2 ^ 47689800662683L;
      String[] astring1 = xm.a<"m">(1616840415230141890L, var2);
      Intrinsics.checkNotNullParameter(var1, b<"j">(7863, 2875830377851778851L ^ var2));
      String[] astring = astring1;
      Intrinsics.checkNotNullParameter(var4, b<"j">(26374, 7396764602840321736L ^ var2));
      Module _7 = this;
      Object[] aobject = new Object[]{var4};
      String sx = da.E(_7, ix, var1, aobject, false, 4, null);
      if (astring == null) {
         int jx = xm.a<"m">(1599937992695455791L, var2);
         xm.a<"m">(++jx, 1639390765959454676L, var2);
      }

      return sx;
   }

   public final void jx(int var1, char var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ ab;
      long jx = ix ^ 124199976059495L;
      long k = ix ^ 37235381990969L;
      long l = ix ^ 10402834571478L;
      String[] astring = xm.a<"m">(-1545737011344877250L, ix);
      ElytraAutoSwap bk = this;
      Module _7 = this;
      long i1 = jx;
      String sx = b<"j">(11566, 7890098118612105361L ^ ix);
      Object[] aobject = new Object[1];

      try {
         aobject[0] = String.valueOf(this.a(k));
         ElytraAutoSwap.u(da.E(_7, i1, sx, aobject, false, 4, null), l);
         if (xm.a<"m">(-1528896711587046189L, ix) == 0) {
            xm.a<"m">(new String[4], -1441444159162660310L, ix);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -1580183581105411906L, ix);
      }
   }

   private static final boolean jd() {
      long ix = ab ^ 54760983837219L;
      long jx = ix ^ 102093550553308L;

      try {
         if (P4.jo(jx) == fy.BOOST) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -1635082887328453661L, ix);
      }

      return false;
   }

   private static final boolean js() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean j0() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean Gv() {
      long ix = ab ^ 47382621922259L;
      long jx = ix ^ 77020196540716L;

      try {
         if (P4.jo(jx) == fy.PACKET) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -1099126726718148077L, ix);
      }

      return false;
   }

   private static final boolean I() {
      long ix = ab ^ 48926137380510L;
      long jx = ix ^ 71927953906785L;

      try {
         if (P4.jo(jx) == fy.PACKET) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 4463658181238947678L, ix);
      }

      return false;
   }

   private static final boolean L() {
      long ix = ab ^ 133579870576520L;
      long jx = ix ^ 22445324086647L;

      try {
         if (P4.jo(jx) == fy.PACKET) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -3682734527232963000L, ix);
      }

      return false;
   }

   private static final boolean jy() {
      long ix = ab ^ 20870559038281L;
      long jx = ix ^ 140667819674038L;

      try {
         if (P4.jo(jx) == fy.PACKET) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 2892762263184960137L, ix);
      }

      return false;
   }

   private static final boolean j_() {
      long ix = ab ^ 30003852753088L;
      long jx = ix ^ 130143310940735L;

      try {
         if (P4.jo(jx) == fy.FIRE_WORK) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -1464744921247864576L, ix);
      }

      return false;
   }

   private static final boolean jD() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean Gy() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean jP() {
      long ix = ab ^ 127335145603301L;
      long jx = ix ^ 33926201651738L;

      try {
         if (P4.jo(jx) == fy.FIRE_WORK) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -3203951837697437403L, ix);
      }

      return false;
   }

   private static final boolean s() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean GU() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean Gz() {
      long ix = ab ^ 54437180631173L;
      long jx = ix ^ 101800086461050L;

      try {
         if (P4.jo(jx) == fy.FIRE_WORK) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -4906385327111079611L, ix);
      }

      return false;
   }

   private static final boolean jk() {
      long ix = ab ^ 115557052303771L;
      long jx = ix ^ 4456836004708L;

      try {
         if (P4.jo(jx) == fy.FIRE_WORK) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1943122996000938075L, ix);
      }

      return false;
   }

   private static final boolean jL() {
      long ix = ab ^ 134821633674852L;
      long jx = ix ^ 25881787038875L;

      try {
         if (P4.jo(jx) == fy.FIRE_WORK) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -7131362502245359708L, ix);
      }

      return false;
   }

   private static final boolean jp() {
      long ix = ab ^ 138450721477530L;
      long jx = ix ^ 18687859827045L;

      try {
         if (P4.jo(jx) == fy.FIRE_WORK) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 4681009004381995610L, ix);
      }

      return false;
   }

   private static final boolean jt() {
      long ix = ab ^ 86756660738833L;
      long jx = ix ^ 39526900451822L;

      try {
         if (P4.jo(jx) == fy.FIRE_WORK) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 2917624402071481041L, ix);
      }

      return false;
   }

   private static final boolean jE() {
      long ix = ab ^ 66131826376564L;
      long jx = ix ^ 89271116057995L;

      try {
         if (P4.jo(jx) == fy.FIRE_WORK) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 3177299627708673716L, ix);
      }

      return false;
   }

   private static final boolean i() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean M() {
      long ix = ab ^ 139673152513238L;
      long jx = ix ^ 19914581497385L;

      try {
         if (P4.jo(jx) == fy.BOOST) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 4015603385140606230L, ix);
      }

      return false;
   }

   private static final boolean b() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean O() {
      long ix = ab ^ 65888422041775L;
      long jx = ix ^ 95624742578768L;

      try {
         if (P4.jo(jx) == fy.BOOST) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 5459223546615499119L, ix);
      }

      return false;
   }

   private static final boolean Gl() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean jZ() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean GW() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean GR() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean j9() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean t() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean jq() {
      long ix = ab ^ 124491289340474L;
      long jx = ix ^ 30983528749253L;

      try {
         if (P4.jo(jx) == fy.CONTROL) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -480121330849629190L, ix);
      }

      return false;
   }

   private static final boolean jj() {
      long ix = ab ^ 52486888972274L;
      long jx = ix ^ 73289446911245L;

      try {
         if (P4.jo(jx) == fy.BOOST) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -8314178499856970190L, ix);
      }

      return false;
   }

   private static final boolean C() {
      long ix = ab ^ 15153269526422L;
      long jx = ix ^ 106500895997289L;

      try {
         if (P4.jo(jx) == fy.BOOST) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -7135328258979668394L, ix);
      }

      return false;
   }

   private static final boolean j1() {
      long ix = ab ^ 87469180372580L;
      long jx = ix ^ 38040663848091L;

      try {
         if (P4.jo(jx) == fy.BOOST) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1515595987935451044L, ix);
      }

      return false;
   }

   private static final boolean jN() {
      long ix = ab ^ 140391668352637L;
      long jx = ix ^ 20598439294082L;

      try {
         if (P4.jo(jx) == fy.BOOST) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 6129762651515852733L, ix);
      }

      return false;
   }

   private static final boolean H() {
      long ix = ab ^ 7843994770771L;
      long jx = ix ^ 116783846010796L;

      try {
         if (P4.jo(jx) == fy.BOOST) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 5638280417414941843L, ix);
      }

      return false;
   }

   private static final boolean j4() {
      long ix = ab ^ 64024816441350L;
      long jx = ix ^ 95857116277497L;

      try {
         if (P4.jo(jx) == fy.INFINITE) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 822486589689711046L, ix);
      }

      return false;
   }

   private static final boolean jn() {
      long ix = ab ^ 26326872798472L;
      long jx = ix ^ 135124952483831L;

      try {
         if (P4.jo(jx) == fy.SILENT_FIRE_WORK) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7378060543747957960L, ix);
      }

      return false;
   }

   private static final boolean x() {
      long ix = ab ^ 103433878438765L;
      long jx = ix ^ 56101311132050L;

      try {
         if (P4.jo(jx) == fy.SILENT_FIRE_WORK) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -3458365277532613971L, ix);
      }

      return false;
   }

   private static final boolean jw() {
      long ix = ab ^ 133581204619291L;
      long jx = ix ^ 22442368938724L;

      try {
         if (P4.jo(jx) == fy.SILENT_FIRE_WORK) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -3209012143298276901L, ix);
      }

      return false;
   }

   private static final boolean J() {
      long ix = ab ^ 114072963663144L;
      long jx = ix ^ 11730215761879L;

      try {
         if (P4.jo(jx) == fy.SILENT_FIRE_WORK) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -7618873722380692248L, ix);
      }

      return false;
   }

   private static final boolean jl() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean GY() {
      long ix = ab ^ 7778773827787L;
      long jx = ix ^ 116581151584820L;

      try {
         if (P4.jo(jx) == fy.SILENT_FIRE_WORK) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -3195530315803684597L, ix);
      }

      return false;
   }

   private static final boolean G() {
      long ix = ab ^ 132218388175066L;
      long jx = ix ^ 23454667696677L;

      try {
         if (P4.jo(jx) == fy.SILENT_FIRE_WORK) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -8379425082417231590L, ix);
      }

      return false;
   }

   private static final boolean jV() {
      long ix = ab ^ 67563465871774L;
      long jx = ix ^ 88400381059937L;

      try {
         if (P4.jo(jx) == fy.SILENT_FIRE_WORK) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -4399444564920205218L, ix);
      }

      return false;
   }

   private static final boolean GJ() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean jS() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean Gu() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean GQ() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean G3() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean GD() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean Gr() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean r() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean jU() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean jW() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean jX() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean jF() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean V() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean GS() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean j3() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean jR() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean Gq() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean Gk() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean GT() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   private static final boolean G4() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraAutoSwap.txt]
   }

   static {
      long l1 = ab ^ 72010374702174L;
      long j5 = l1 ^ 65481021202591L;
      int i2 = (int)((l1 ^ 65481021202591L) >>> 32);
      int j2 = (int)((l1 ^ 65481021202591L) << 32 >>> 48);
      int k2 = (int)(j5 << 48 >>> 48);
      long l2 = l1 ^ 103411233556451L;
      long i3 = l1 ^ 133966024434725L;
      long j3 = l1 ^ 13654475444793L;
      long k3 = l1 ^ 11186397525144L;
      long l3 = l1 ^ 14796960618560L;
      long i4 = l1 ^ 123576171548175L;
      int[] aint = new int[3];
      xm.a<"m">(aint, 4005730749977580121L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[200];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/ElytraAutoSwap/2.txt>";
      int k1 = 24866 /* encrypted table #0, raw/blobs/ElytraAutoSwap/0.txt */;
      char c0 = '(';
      int j4 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j4, j4 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((j4 += c0) >= k1) {
                     fb = astring;
                     gb = new String[200];
                     nb = new HashMap(13);
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[123];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/ElytraAutoSwap/3.txt>";
                     int k = 3997 /* encrypted table #1, raw/blobs/ElytraAutoSwap/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int k4 = jx++;
                        long l4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = l4;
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
                           long i5 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[k4] = i5;
                                 if (b0 >= k) {
                                    lb = along;
                                    mb = new Integer[123];
                                    KProperty[] akproperty = new KProperty[c<"w">(26046, 620050793746234582L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(14233, 4450136237948731334L ^ l1), b<"j">(24878, 8947595415674759539L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(10350, 6040444241294156012L ^ l1), b<"j">(7937, 4842667603494688598L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(5432, 8098101395277569294L ^ l1), b<"j">(16016, 2026238784388396720L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(3635, 3157298333073000111L ^ l1), b<"j">(27003, 8966368203083227425L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(17803, 8095236167770934702L ^ l1), b<"j">(13969, 6352285472336412277L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(15133, 7527123854500721659L ^ l1), b<"j">(14741, 4158470807750635776L ^ l1), 0
                                    );
                                    akproperty[c<"w">(7782, 2457085952486967165L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(32740, 8781442814865684366L ^ l1), b<"j">(4435, 4478048598010419560L ^ l1), 0
                                    );
                                    akproperty[c<"w">(17475, 8612463406276271415L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(1079, 8175867760473820334L ^ l1), b<"j">(4237, 463828946031892700L ^ l1), 0
                                    );
                                    akproperty[c<"w">(28682, 8385098967538723194L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(6263, 6175967157412810842L ^ l1), b<"j">(2829, 1351600070797148964L ^ l1), 0
                                    );
                                    akproperty[c<"w">(13857, 3668689498504408906L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(13148, 3198641837478935393L ^ l1), b<"j">(4263, 4634603206765533391L ^ l1), 0
                                    );
                                    akproperty[c<"w">(22398, 2836403264306662927L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(12746, 8105716343299930509L ^ l1), b<"j">(8296, 5224826231365560328L ^ l1), 0
                                    );
                                    akproperty[c<"w">(21878, 4829843257171168293L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(5097, 8626710422091979727L ^ l1), b<"j">(5316, 619193985812716656L ^ l1), 0
                                    );
                                    akproperty[c<"w">(23102, 180227278490714898L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(11977, 2519654852580861626L ^ l1), b<"j">(28643, 2615504555459192826L ^ l1), 0
                                    );
                                    akproperty[c<"w">(19429, 4097842299127583368L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(23332, 6724370572495065972L ^ l1), b<"j">(4159, 3591135588659943562L ^ l1), 0
                                    );
                                    akproperty[c<"w">(26029, 6952987896000609495L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(22346, 1918227499923742525L ^ l1), b<"j">(5777, 7238052907203124799L ^ l1), 0
                                    );
                                    akproperty[c<"w">(10359, 225190939228057909L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(11235, 5596707135090811821L ^ l1), b<"j">(19140, 4866256791134012071L ^ l1), 0
                                    );
                                    akproperty[c<"w">(27631, 3017524650886132376L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(2949, 5900879981719372772L ^ l1), b<"j">(8344, 3689338063286790199L ^ l1), 0
                                    );
                                    akproperty[c<"w">(24693, 4507146038586997101L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(16314, 3875028538614249431L ^ l1), b<"j">(16449, 817623551634868390L ^ l1), 0
                                    );
                                    akproperty[c<"w">(20910, 5017795996184594686L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(15046, 1080607289617412822L ^ l1), b<"j">(11344, 5857792521912017964L ^ l1), 0
                                    );
                                    akproperty[c<"w">(20532, 3053425375698962737L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(16408, 8940790020871424041L ^ l1), b<"j">(31216, 5467005000745791989L ^ l1), 0
                                    );
                                    akproperty[c<"w">(31035, 246622024802918412L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(27958, 6652226399793227137L ^ l1), b<"j">(15885, 7140730750200968707L ^ l1), 0
                                    );
                                    akproperty[c<"w">(21347, 5982729641356773943L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(5875, 5995951130086792907L ^ l1), b<"j">(1244, 3894355870696197263L ^ l1), 0
                                    );
                                    akproperty[c<"w">(25487, 8377152556363807374L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(17522, 3161373449697594486L ^ l1), b<"j">(19523, 170726217771582673L ^ l1), 0
                                    );
                                    akproperty[c<"w">(9681, 2935903357683186887L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(23277, 9182045775972110932L ^ l1), b<"j">(17176, 5333220419306916721L ^ l1), 0
                                    );
                                    akproperty[c<"w">(32764, 2195560901652604629L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(19177, 1360741337641058937L ^ l1), b<"j">(24488, 1022489421707548622L ^ l1), 0
                                    );
                                    akproperty[c<"w">(14994, 5213992361908347871L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(17779, 5189185853699230981L ^ l1), b<"j">(14405, 4866570845363433575L ^ l1), 0
                                    );
                                    akproperty[c<"w">(6435, 7589277969599463495L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(4438, 6801902027525609980L ^ l1), b<"j">(4636, 8953832388107065860L ^ l1), 0
                                    );
                                    akproperty[c<"w">(12331, 5812558085156743525L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(30842, 45126036155347097L ^ l1), b<"j">(32164, 188740202192090577L ^ l1), 0
                                    );
                                    akproperty[c<"w">(27629, 1435604449329771216L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(12699, 7431041915173534003L ^ l1), b<"j">(31428, 5759237049507361475L ^ l1), 0
                                    );
                                    akproperty[c<"w">(966, 4286524954642094756L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(24611, 4074914006856149023L ^ l1), b<"j">(21905, 504668870428827043L ^ l1), 0
                                    );
                                    akproperty[c<"w">(13378, 6634196768079818066L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(8045, 6142464004254685021L ^ l1), b<"j">(26838, 2597485140328980712L ^ l1), 0
                                    );
                                    akproperty[c<"w">(1014, 2777164934862215859L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(18582, 4562513185151189192L ^ l1), b<"j">(14522, 6294513441020768301L ^ l1), 0
                                    );
                                    akproperty[c<"w">(5911, 4703165220336275065L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(6907, 6192503063235154558L ^ l1), b<"j">(14188, 4437975388836298520L ^ l1), 0
                                    );
                                    akproperty[c<"w">(4538, 2216170372362864876L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(25091, 2480474456230603319L ^ l1), b<"j">(8973, 2035756135939205934L ^ l1), 0
                                    );
                                    akproperty[c<"w">(21100, 8194528309070711660L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(22444, 1163929599164030923L ^ l1), b<"j">(11327, 320314387688547444L ^ l1), 0
                                    );
                                    akproperty[c<"w">(31064, 7034915594341474327L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(31424, 6030486783471661811L ^ l1), b<"j">(15493, 3452818826879366280L ^ l1), 0
                                    );
                                    akproperty[c<"w">(26293, 6269651987655098304L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(11703, 399065460935091609L ^ l1), b<"j">(30295, 8120465416682421799L ^ l1), 0
                                    );
                                    akproperty[c<"w">(32248, 48676792253474039L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(17272, 7067554880822709037L ^ l1), b<"j">(2663, 5388461567380669120L ^ l1), 0
                                    );
                                    akproperty[c<"w">(24064, 2128515365912692544L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(23594, 8812346767095665838L ^ l1), b<"j">(20858, 6217164575420455227L ^ l1), 0
                                    );
                                    akproperty[c<"w">(28532, 1380537647768204909L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(20709, 2697302952171837630L ^ l1), b<"j">(30182, 8423453682250890713L ^ l1), 0
                                    );
                                    akproperty[c<"w">(27402, 3346036639103480345L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(8370, 1864277022017644765L ^ l1), b<"j">(6144, 3462035508448448604L ^ l1), 0
                                    );
                                    akproperty[c<"w">(889, 9110267123771677242L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(2080, 2148810106127335431L ^ l1), b<"j">(1682, 411957057755598344L ^ l1), 0
                                    );
                                    akproperty[c<"w">(5257, 4430913524925599111L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(30123, 4874319279693348234L ^ l1), b<"j">(23810, 3042837118979478830L ^ l1), 0
                                    );
                                    akproperty[c<"w">(27277, 5941717584205214632L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(954, 1293448593048554483L ^ l1), b<"j">(2972, 2489884802473411550L ^ l1), 0
                                    );
                                    akproperty[c<"w">(31174, 4556571471776801016L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(13400, 4456993699320036467L ^ l1), b<"j">(4146, 5900260186820204682L ^ l1), 0
                                    );
                                    akproperty[c<"w">(20179, 7446271482725914541L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(10754, 6444231905963565591L ^ l1), b<"j">(21239, 4705770221958994531L ^ l1), 0
                                    );
                                    akproperty[c<"w">(2720, 6976150134523892694L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(20123, 7147302572463261418L ^ l1), b<"j">(21793, 8526520187981110623L ^ l1), 0
                                    );
                                    akproperty[c<"w">(21287, 1508054452254722572L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(1373, 8244205095676890572L ^ l1), b<"j">(23440, 4293266818337379215L ^ l1), 0
                                    );
                                    akproperty[c<"w">(28346, 7428836347769092018L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(31760, 6102500024736789523L ^ l1), b<"j">(4826, 4535763228491930270L ^ l1), 0
                                    );
                                    akproperty[c<"w">(31736, 1628001660826575505L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(19900, 8476350039339435510L ^ l1), b<"j">(14206, 1543139786168991737L ^ l1), 0
                                    );
                                    akproperty[c<"w">(13375, 7827035407935188284L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(23749, 6014722667930588230L ^ l1), b<"j">(17241, 3621661596011760492L ^ l1), 0
                                    );
                                    akproperty[c<"w">(19506, 5441068746594964830L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(7599, 8721695053309597123L ^ l1), b<"j">(17143, 486613881882675964L ^ l1), 0
                                    );
                                    akproperty[c<"w">(12063, 8922221428839921250L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(2902, 7173753174869721933L ^ l1), b<"j">(27142, 1801453021238141567L ^ l1), 0
                                    );
                                    akproperty[c<"w">(6532, 3500342371333800188L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(12539, 2642876270010005576L ^ l1), b<"j">(29819, 8847610052728634384L ^ l1), 0
                                    );
                                    akproperty[c<"w">(32058, 2629395865447818291L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(3673, 5161577142984263376L ^ l1), b<"j">(25806, 1650341845752065273L ^ l1), 0
                                    );
                                    akproperty[c<"w">(1271, 975636884902583724L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(11757, 7004962752485549548L ^ l1), b<"j">(3792, 8440598073164711679L ^ l1), 0
                                    );
                                    akproperty[c<"w">(31088, 2200912493478076530L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(18079, 7326741738717941477L ^ l1), b<"j">(32448, 5346474903330272877L ^ l1), 0
                                    );
                                    akproperty[c<"w">(13103, 8109679353384249857L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(154, 4797065965035342053L ^ l1), b<"j">(15214, 2821814949883212792L ^ l1), 0
                                    );
                                    akproperty[c<"w">(26264, 32217140365328329L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(32330, 1904131230809241328L ^ l1), b<"j">(10268, 8851143350883246236L ^ l1), 0
                                    );
                                    akproperty[c<"w">(28713, 1825955705821292804L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(25660, 6804671158563318890L ^ l1), b<"j">(12389, 2940285700058118249L ^ l1), 0
                                    );
                                    akproperty[c<"w">(21379, 6004773232238381770L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(889, 7215899319945481072L ^ l1), b<"j">(6831, 192010178299646541L ^ l1), 0
                                    );
                                    akproperty[c<"w">(3015, 4683952497971663555L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(19707, 186084169042232416L ^ l1), b<"j">(7061, 3878393719759655891L ^ l1), 0
                                    );
                                    akproperty[c<"w">(1508, 2711290264599928041L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(17535, 1253627386854575348L ^ l1), b<"j">(6660, 2282736613804888580L ^ l1), 0
                                    );
                                    akproperty[c<"w">(10717, 2329389469361385615L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(6558, 578674978589167906L ^ l1), b<"j">(30791, 8576472303435296848L ^ l1), 0
                                    );
                                    akproperty[c<"w">(12230, 7995664941014300391L ^ l1)] = new PropertyReference1Impl(
                                       ElytraAutoSwap.class, b<"j">(9590, 8107608070970961302L ^ l1), b<"j">(13404, 4148159107812359214L ^ l1), 0
                                    );
                                    PH = akproperty;
                                    P4 = new ElytraAutoSwap(i4);
                                    PY = SettingFactory.P(
                                       P4, b<"j">(8768, 949695509533092568L ^ l1), fy.FIRE_WORK, i3, null, null, c<"w">(23102, 180227278490714898L ^ l1), null
                                    );
                                    s = SettingFactory.r(P4, b<"j">(13814, 6558238912918977867L ^ l1), false, null, ElytraAutoSwap::jd, 4, l3, null);
                                    P2 = SettingFactory.B(
                                       i2,
                                       P4,
                                       b<"j">(19219, 3740188972572410665L ^ l1),
                                       new Keybind(0, l2, false, false, c<"w">(17475, 8612463406276271415L ^ l1), null),
                                       (char)j2,
                                       null,
                                       ElytraAutoSwap::js,
                                       4,
                                       (short)k2,
                                       null
                                    );
                                    PZ = SettingFactory.r(P4, b<"j">(1533, 1135555350332165493L ^ l1), true, null, ElytraAutoSwap::j0, 4, l3, null);
                                    g = SettingFactory.r(P4, b<"j">(24806, 1717848282299803817L ^ l1), false, null, ElytraAutoSwap::Gv, 4, l3, null);
                                    PV = SettingFactory.r(P4, b<"j">(28283, 245007532333868759L ^ l1), true, null, ElytraAutoSwap::I, 4, l3, null);
                                    q = SettingFactory.r(P4, b<"j">(10402, 463204375973617671L ^ l1), false, null, ElytraAutoSwap::L, 4, l3, null);
                                    r = SettingFactory.P(P4, b<"j">(22692, 2009302963961663493L ^ l1), vs.Off, i3, null, ElytraAutoSwap::jy, 4, null);
                                    Q = SettingFactory.P(P4, b<"j">(6887, 5114836057323491928L ^ l1), n1.Jitter, i3, null, ElytraAutoSwap::j_, 4, null);
                                    R = SettingFactory.H(
                                       P4,
                                       b<"j">(26450, 2798022560425783252L ^ l1),
                                       1.55F,
                                       RangesKt.rangeTo(0.1F, 10.0F),
                                       null,
                                       ElytraAutoSwap::jD,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    Pw = SettingFactory.H(
                                       P4,
                                       b<"j">(15073, 3012260754979418859L ^ l1),
                                       0.47F,
                                       RangesKt.rangeTo(0.0F, 2.0F),
                                       null,
                                       ElytraAutoSwap::Gy,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    d = SettingFactory.i(
                                       P4,
                                       k3,
                                       b<"j">(274, 3843864272709634460L ^ l1),
                                       1,
                                       new IntRange(1, c<"w">(13857, 3668689498504408906L ^ l1)),
                                       null,
                                       ElytraAutoSwap::jP,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null
                                    );
                                    Pu = SettingFactory.r(P4, b<"j">(28006, 1122382635757708547L ^ l1), false, null, ElytraAutoSwap::s, 4, l3, null);
                                    Pz = SettingFactory.H(
                                       P4,
                                       b<"j">(13330, 1631087814878919844L ^ l1),
                                       9.0F,
                                       RangesKt.rangeTo(0.1F, 10.0F),
                                       null,
                                       ElytraAutoSwap::GU,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    F = SettingFactory.H(
                                       P4,
                                       b<"j">(13115, 7159399670641261464L ^ l1),
                                       1.5F,
                                       RangesKt.rangeTo(0.0F, 1.5F),
                                       null,
                                       ElytraAutoSwap::Gz,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    O = SettingFactory.r(P4, b<"j">(2344, 9115343107875094965L ^ l1), true, null, ElytraAutoSwap::jk, 4, l3, null);
                                    PI = SettingFactory.r(P4, b<"j">(31295, 2384813377736422069L ^ l1), false, null, ElytraAutoSwap::jL, 4, l3, null);
                                    B = SettingFactory.r(P4, b<"j">(12097, 5565597521105676103L ^ l1), false, null, ElytraAutoSwap::jp, 4, l3, null);
                                    y = SettingFactory.r(P4, b<"j">(4567, 3168057145940367791L ^ l1), false, null, ElytraAutoSwap::jt, 4, l3, null);
                                    Z = SettingFactory.r(P4, b<"j">(20192, 8055919768182851142L ^ l1), false, null, ElytraAutoSwap::jE, 4, l3, null);
                                    P = SettingFactory.r(P4, b<"j">(10099, 6464665131177865058L ^ l1), true, null, ElytraAutoSwap::i, 4, l3, null);
                                    i = SettingFactory.r(P4, b<"j">(363, 6386293658223004134L ^ l1), false, null, ElytraAutoSwap::M, 4, l3, null);
                                    T = SettingFactory.r(P4, b<"j">(2215, 603152862100340806L ^ l1), false, null, ElytraAutoSwap::b, 4, l3, null);
                                    G = SettingFactory.H(
                                       P4,
                                       b<"j">(16352, 1619920579500930931L ^ l1),
                                       1.5F,
                                       RangesKt.rangeTo(0.1F, 50.0F),
                                       null,
                                       ElytraAutoSwap::O,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    Pm = SettingFactory.H(
                                       P4,
                                       b<"j">(4476, 3008727406123833726L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(0.01F, 5.0F),
                                       null,
                                       ElytraAutoSwap::Gl,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    j = SettingFactory.H(
                                       P4,
                                       b<"j">(26940, 5915502082694422808L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(0.0F, 2.0F),
                                       null,
                                       ElytraAutoSwap::jZ,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    M = SettingFactory.r(P4, b<"j">(13213, 2714842043755494205L ^ l1), true, null, ElytraAutoSwap::GW, 4, l3, null);
                                    h = SettingFactory.H(
                                       P4,
                                       b<"j">(26105, 2114534557438062009L ^ l1),
                                       0.5F,
                                       RangesKt.rangeTo(0.1F, 5.0F),
                                       null,
                                       ElytraAutoSwap::GR,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    Y = SettingFactory.r(P4, b<"j">(8585, 8716659179093977541L ^ l1), false, null, ElytraAutoSwap::j9, 4, l3, null);
                                    N = SettingFactory.i(
                                       P4,
                                       k3,
                                       b<"j">(26211, 130067497811652305L ^ l1),
                                       c<"w">(2814, 5233698672815543180L ^ l1),
                                       new IntRange(1, c<"w">(30531, 7969789295921393189L ^ l1)),
                                       null,
                                       ElytraAutoSwap::t,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null
                                    );
                                    PK = SettingFactory.H(
                                       P4,
                                       b<"j">(31797, 4129656005541246091L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(0.01F, 5.0F),
                                       null,
                                       ElytraAutoSwap::jq,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    X = SettingFactory.r(P4, b<"j">(5395, 616937853874691574L ^ l1), true, null, ElytraAutoSwap::jj, 4, l3, null);
                                    W = SettingFactory.H(
                                       P4,
                                       b<"j">(13651, 4046325644072123694L ^ l1),
                                       2.5F,
                                       RangesKt.rangeTo(0.1F, 10.0F),
                                       null,
                                       ElytraAutoSwap::C,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    Py = SettingFactory.H(
                                       P4,
                                       b<"j">(989, 349707589199154022L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(0.1F, 5.0F),
                                       null,
                                       ElytraAutoSwap::j1,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    Ps = SettingFactory.H(
                                       P4,
                                       b<"j">(22876, 366013153655951624L ^ l1),
                                       5.0F,
                                       RangesKt.rangeTo(0.1F, 20.0F),
                                       null,
                                       ElytraAutoSwap::jN,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    Pd = SettingFactory.H(
                                       P4,
                                       b<"j">(7846, 3796659687838865151L ^ l1),
                                       0.5F,
                                       RangesKt.rangeTo(0.1F, 1.0F),
                                       null,
                                       ElytraAutoSwap::H,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    o = SettingFactory.i(
                                       P4,
                                       k3,
                                       b<"j">(27108, 457924418663981376L ^ l1),
                                       c<"w">(29991, 9146685543386180630L ^ l1),
                                       new IntRange(c<"w">(13375, 7827035407935188284L ^ l1), c<"w">(24985, 2221501862900136146L ^ l1)),
                                       null,
                                       ElytraAutoSwap::j4,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null
                                    );
                                    p = SettingFactory.P(P4, b<"j">(1934, 1832720360030359541L ^ l1), ck.BLOCK, i3, null, ElytraAutoSwap::jn, 4, null);
                                    PO = SettingFactory.i(
                                       P4,
                                       k3,
                                       b<"j">(13700, 1127086928782097711L ^ l1),
                                       2,
                                       new IntRange(0, c<"w">(27402, 3346036639103480345L ^ l1)),
                                       null,
                                       ElytraAutoSwap::x,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null
                                    );
                                    C = SettingFactory.i(
                                       P4,
                                       k3,
                                       b<"j">(24457, 7477968311912372119L ^ l1),
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       new IntRange(0, c<"w">(27402, 3346036639103480345L ^ l1)),
                                       null,
                                       ElytraAutoSwap::jw,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null
                                    );
                                    Pt = SettingFactory.r(P4, b<"j">(3591, 4840382873460262426L ^ l1), true, null, ElytraAutoSwap::J, 4, l3, null);
                                    D = SettingFactory.r(P4, b<"j">(31706, 6036367295457604488L ^ l1), false, null, ElytraAutoSwap::jl, 4, l3, null);
                                    U = SettingFactory.r(P4, b<"j">(19520, 676369489949459560L ^ l1), true, null, ElytraAutoSwap::GY, 4, l3, null);
                                    PL = SettingFactory.r(P4, b<"j">(32442, 4269543228747855414L ^ l1), false, null, ElytraAutoSwap::G, 4, l3, null);
                                    Pg = SettingFactory.r(P4, b<"j">(10388, 3897661690873831674L ^ l1), false, null, ElytraAutoSwap::jV, 4, l3, null);
                                    J = SettingFactory.r(P4, b<"j">(3904, 418629003551393619L ^ l1), false, null, ElytraAutoSwap::GJ, 4, l3, null);
                                    e = SettingFactory.H(
                                       P4,
                                       b<"j">(11615, 7176159890483668285L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraAutoSwap::jS,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    H = SettingFactory.H(
                                       P4,
                                       b<"j">(2109, 3876889911282712688L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraAutoSwap::Gu,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    PW = SettingFactory.H(
                                       P4,
                                       b<"j">(2233, 3524657378236416175L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraAutoSwap::GQ,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    n = SettingFactory.H(
                                       P4,
                                       b<"j">(27080, 5704697827060523370L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraAutoSwap::G3,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    Po = SettingFactory.H(
                                       P4,
                                       b<"j">(7248, 4100819332817736910L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraAutoSwap::GD,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    P5 = SettingFactory.H(
                                       P4,
                                       b<"j">(25880, 7022205136840371580L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraAutoSwap::Gr,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    v = SettingFactory.H(
                                       P4,
                                       b<"j">(20390, 692077798931302332L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraAutoSwap::r,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    Pj = SettingFactory.H(
                                       P4,
                                       b<"j">(23317, 7058388204037903292L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraAutoSwap::jU,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    P8 = SettingFactory.H(
                                       P4,
                                       b<"j">(9706, 947222208762604907L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraAutoSwap::jW,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    PM = SettingFactory.H(
                                       P4,
                                       b<"j">(29409, 4924841183033866832L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraAutoSwap::jX,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    Pa = SettingFactory.H(
                                       P4,
                                       b<"j">(20553, 6519439879669225484L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraAutoSwap::jF,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    a = SettingFactory.H(
                                       P4,
                                       b<"j">(13923, 4128937197035912794L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraAutoSwap::V,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    c = SettingFactory.H(
                                       P4,
                                       b<"j">(16391, 5693309300862093327L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraAutoSwap::GS,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    Pk = SettingFactory.H(
                                       P4,
                                       b<"j">(86, 2366805600259622933L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraAutoSwap::j3,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    P1 = SettingFactory.H(
                                       P4,
                                       b<"j">(6598, 3425264308621824374L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraAutoSwap::jR,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    I = SettingFactory.H(
                                       P4,
                                       b<"j">(13707, 5531445172674788767L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraAutoSwap::Gq,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    Pc = SettingFactory.H(
                                       P4,
                                       b<"j">(27579, 4504546152784372660L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraAutoSwap::Gk,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    u = SettingFactory.H(
                                       P4,
                                       b<"j">(15261, 456530282717049783L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraAutoSwap::GT,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    P3 = SettingFactory.H(
                                       P4,
                                       b<"j">(31187, 4268079440185373067L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraAutoSwap::G4,
                                       c<"w">(28682, 8385098967538723194L ^ l1),
                                       null,
                                       j3
                                    );
                                    w = new ii();
                                    t = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k4] = i5;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u009dPA\u009a\u0086\u00f6a\u00de\u00d7\u00f6Tr\u00d6$\u00a76";
                                 k = "\u009dPA\u009a\u0086\u00f6a\u00de\u00d7\u00f6Tr\u00d6$\u00a76".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k4 = jx++;
                           l4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j4);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j4 += c0) < k1) {
                     c0 = s1.charAt(j4);
                     continue label54;
                  }

                  s1 = "\u0090M~K\u008e\u0004\u00c9&\u0013\u00fa\u0089n\u00ab\u00ac\u00b4\u00cf\u00f5\u0012:6\tn\u000b\u00f91)`4,\u00e8\u0088_U&W\u009dl\u0017)C \u00b7%k\u001b\u00d1\u00f2\"\u008d.\\\\\u00e3\u008d\u00ac\u00e1\u00e2s\u00ea\u00e4.\u00f3\u009c\u00b3\n\u00d0\u0003\u00da\u0098.\f\u0098]";
                  k1 = "\u0090M~K\u008e\u0004\u00c9&\u0013\u00fa\u0089n\u00ab\u00ac\u00b4\u00cf\u00f5\u0012:6\tn\u000b\u00f91)`4,\u00e8\u0088_U&W\u009dl\u0017)C \u00b7%k\u001b\u00d1\u00f2\"\u008d.\\\\\u00e3\u008d\u00ac\u00e1\u00e2s\u00ea\u00e4.\u00f3\u009c\u00b3\n\u00d0\u0003\u00da\u0098.\f\u0098]"
                     .length();
                  c0 = '(';
                  j4 = -1;
            }

            s2 = s1.substring(++j4, j4 + c0);
            b1 = 0;
         }
      }
   }

   public static void O(int[] var0) {
      P7 = var0;
   }

   public static int[] GO() {
      return P7;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 32258;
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
            throw new RuntimeException("su/catlean/bk", exception);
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
         throw new RuntimeException("su/catlean/bk" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 12033;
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
            throw new RuntimeException("su/catlean/bk", exception);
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
         throw new RuntimeException("su/catlean/bk" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
