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
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.world.entity.Pose;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.network.SendPacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.SetPoseEvent;
import su.catlean.event.events.world.FireWorkVelocityEvent;
import su.catlean.game.oy;
import su.catlean.model.s;
import su.catlean.module.Module;

public final class ElytraBoost extends Module {
   @NotNull
   public static final ElytraBoost D;
   static final KProperty[] i;
   @NotNull
   private static final IntSetting w;
   @NotNull
   private static final IntSetting S;
   @NotNull
   private static final IntSetting n;
   @NotNull
   private static final BoolSetting h;
   @NotNull
   private static final BoolSetting a;
   @NotNull
   private static final BoolSetting u;
   @NotNull
   private static final BoolSetting H;
   @NotNull
   private static final BoolSetting O;
   @NotNull
   private static final BoolSetting R;
   @NotNull
   private static final BoolSetting P;
   @NotNull
   private static final BoolSetting g;
   @NotNull
   private static final FloatSetting r;
   @NotNull
   private static final FloatSetting L;
   @NotNull
   private static final FloatSetting U;
   @NotNull
   private static final FloatSetting j;
   @NotNull
   private static final FloatSetting q;
   @NotNull
   private static final FloatSetting Q;
   @NotNull
   private static final FloatSetting C;
   @NotNull
   private static final FloatSetting X;
   @NotNull
   private static final FloatSetting G;
   @NotNull
   private static final FloatSetting I;
   @NotNull
   private static final FloatSetting Z;
   @NotNull
   private static final FloatSetting o;
   @NotNull
   private static final FloatSetting y;
   @NotNull
   private static final FloatSetting d;
   @NotNull
   private static final FloatSetting M;
   @NotNull
   private static final FloatSetting N;
   @NotNull
   private static final FloatSetting F;
   @NotNull
   private static final FloatSetting t;
   @NotNull
   private static final FloatSetting V;
   @NotNull
   private static final oy c;
   @NotNull
   private static final oy s;
   @NotNull
   private static final oy W;
   @NotNull
   private static HashMap Y;
   private static boolean v;
   private static int p;
   private static final long e = xf.a(5387360168282064939L, 5688506717807047086L, MethodHandles.lookup().lookupClass()).a(118201460861892L);
   private static final String[] B;
   private static final String[] J;
   private static final Map T = new HashMap(13);
   private static final long[] ab;
   private static final Integer[] fb;
   private static final Map gb;

   private ElytraBoost(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 22300002501584L;
      super(b<"a">(6625, 4331758698982740102L ^ var1), SubCategories.k(), null, ix, 4, null);
   }

   private final int s(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 125951110317805L;
      return ((Number)w.p(this, ix, i[0])).intValue();
   }

   private final int Y(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 33885208899791L;
      return ((Number)S.p(this, ix, i[1])).intValue();
   }

   private final int jt(byte var1, int var2, int var3) {
      long ix = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ e;
      long jx = ix ^ 555511055014L;
      return ((Number)n.p(this, jx, i[2])).intValue();
   }

   private final boolean k(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 69140730821612L;
      return (Boolean)h.p(this, ix, i[3]);
   }

   private final boolean jh(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 4054184391312L;
      return (Boolean)a.p(this, ix, i[4]);
   }

   private final boolean J(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 35696393862755L;
      return (Boolean)u.p(this, ix, i[5]);
   }

   private final boolean jy(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 69362744049175L;
      return (Boolean)H.p(this, ix, i[c<"k">(12987, 3569289783574377149L ^ var1)]);
   }

   private final boolean S(int var1, int var2) {
      long ix = ((long)var1 << 32 | (long)var2 << 32 >>> 32) ^ e;
      long jx = ix ^ 92440478139315L;
      return (Boolean)O.p(this, jx, i[c<"k">(32452, 3350971082605822810L ^ ix)]);
   }

   private final boolean jG(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 81794729318195L;
      return (Boolean)R.p(this, ix, i[c<"k">(29429, 1434798830609423346L ^ var1)]);
   }

   private final boolean v(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 81371301448628L;
      return (Boolean)P.p(this, ix, i[c<"k">(7227, 1992150384322718140L ^ var1)]);
   }

   private final boolean jw(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 47341069275577L;
      return (Boolean)g.p(this, ix, i[c<"k">(3911, 3985286370445041872L ^ var1)]);
   }

   private final float je(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 133604893464571L;
      return ((Number)r.p(this, ix, i[c<"k">(18310, 5913500403426848367L ^ var1)])).floatValue();
   }

   private final float jI(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 59654187400366L;
      return ((Number)L.p(this, ix, i[c<"k">(16300, 6010678056892251425L ^ var1)])).floatValue();
   }

   private final float n(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 58668812427842L;
      return ((Number)U.p(this, ix, i[c<"k">(2553, 6096668592660272525L ^ var1)])).floatValue();
   }

   private final float jn(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 46138545692646L;
      return ((Number)j.p(this, ix, i[c<"k">(12958, 8511950335306847083L ^ var1)])).floatValue();
   }

   private final float G(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 42440318699600L;
      return ((Number)q.p(this, ix, i[c<"k">(22105, 5526080775267491890L ^ var1)])).floatValue();
   }

   private final float x(long var1, short var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ e;
      long jx = ix ^ 83804425799695L;
      return ((Number)Q.p(this, jx, i[c<"k">(10028, 78260453835002120L ^ ix)])).floatValue();
   }

   private final float b(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 38693254016977L;
      return ((Number)C.p(this, ix, i[c<"k">(21825, 9012801102786380981L ^ var1)])).floatValue();
   }

   private final float m(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 69240446215586L;
      return ((Number)X.p(this, ix, i[c<"k">(12650, 6587858394195749571L ^ var1)])).floatValue();
   }

   private final float jE(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 89771876825551L;
      return ((Number)G.p(this, ix, i[c<"k">(22417, 4333454915302903896L ^ var1)])).floatValue();
   }

   private final float R(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 97155728940635L;
      return ((Number)I.p(this, ix, i[c<"k">(4294, 3888134998573199519L ^ var1)])).floatValue();
   }

   private final float L(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 19602877215298L;
      return ((Number)Z.p(this, ix, i[c<"k">(8638, 4798041439509442047L ^ var1)])).floatValue();
   }

   private final float jx(int var1, short var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ e;
      long jx = ix ^ 38433442491003L;
      return ((Number)o.p(this, jx, i[c<"k">(10808, 256203084618104423L ^ ix)])).floatValue();
   }

   private final float I(short var1, int var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ e;
      long jx = ix ^ 76944875681603L;
      return ((Number)y.p(this, jx, i[c<"k">(10748, 4996509608976441495L ^ ix)])).floatValue();
   }

   private final float jL(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 71417043230260L;
      return ((Number)d.p(this, ix, i[c<"k">(10805, 7343453470729996812L ^ var1)])).floatValue();
   }

   private final float f(byte var1, int var2, int var3) {
      long ix = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ e;
      long jx = ix ^ 116655125694154L;
      return ((Number)M.p(this, jx, i[c<"k">(29725, 8982497403658816745L ^ ix)])).floatValue();
   }

   private final float X(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 62381524189760L;
      return ((Number)N.p(this, ix, i[c<"k">(17454, 7707995408640964714L ^ var1)])).floatValue();
   }

   private final float H(int var1, int var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ e;
      long jx = ix ^ 61086016628657L;
      return ((Number)F.p(this, jx, i[c<"k">(10069, 6593065979370110684L ^ ix)])).floatValue();
   }

   private final float j6(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 49077469721192L;
      return ((Number)t.p(this, ix, i[c<"k">(28406, 6447684125289341611L ^ var1)])).floatValue();
   }

   private final float O(short var1, short var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ e;
      long jx = ix ^ 45880097376998L;
      return ((Number)V.p(this, jx, i[c<"k">(19798, 516563867067120002L ^ ix)])).floatValue();
   }

   @Flow(
      priority = -10
   )
   private final void y(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private final void w(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private final void g(int param1, char param2, int param3, char param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private final void G(int param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private final void y(char param1, long param2, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   @Flow
   private final void O(FireWorkVelocityEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   @Flow
   private final void w(SetPoseEvent var1) {
      var1.cancel();
      var1.setPose(Pose.STANDING);
   }

   @Flow
   private final void z(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   @Flow
   private final void Q(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   public final boolean Q(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private final void a(long var1) {
      var1 = e ^ var1;
      long k7 = var1 ^ 7919826093890L;
      int ix = (int)((var1 ^ 7919826093890L) >>> 48);
      int jx = (int)((var1 ^ 7919826093890L) << 16 >>> 32);
      int k = (int)(k7 << 48 >>> 48);
      long l = var1 ^ 136552741328291L;
      long i1 = var1 ^ 121403033944681L;
      long j1 = var1 ^ 128134833147055L;
      long k1 = var1 ^ 65196356249594L;
      long l1 = var1 ^ 107718253322192L;
      long i2 = var1 ^ 91382997369411L;
      long j2 = var1 ^ 131473246638659L;
      k7 = var1 ^ 44873931863755L;
      int k2 = (int)((var1 ^ 44873931863755L) >>> 56);
      int l2 = (int)((var1 ^ 44873931863755L) << 8 >>> 32);
      int i3 = (int)(k7 << 40 >>> 40);
      k7 = var1 ^ 118140314368743L;
      int j3 = (int)((var1 ^ 118140314368743L) >>> 48);
      int k3 = (int)((var1 ^ 118140314368743L) << 16 >>> 48);
      int l3 = (int)(k7 << 32 >>> 32);
      long i4 = var1 ^ 134641604866625L;
      k7 = var1 ^ 128944980547504L;
      int j4 = (int)((var1 ^ 128944980547504L) >>> 32);
      int k4 = (int)((var1 ^ 128944980547504L) << 32 >>> 48);
      int l4 = (int)(k7 << 48 >>> 48);
      long i5 = var1 ^ 117916484825063L;
      long j5 = var1 ^ 29223782100570L;
      long k5 = var1 ^ 2460864130613L;
      k7 = var1 ^ 105813469256314L;
      int l5 = (int)((var1 ^ 105813469256314L) >>> 32);
      int i6 = (int)((var1 ^ 105813469256314L) << 32 >>> 48);
      int j6 = (int)(k7 << 48 >>> 48);
      long k6 = var1 ^ 110301430052945L;
      long l6 = var1 ^ 21359967373774L;
      long i7 = (var1 ^ 16427588745230L) >>> 16;
      int j7 = (int)((var1 ^ 16427588745230L) << 48 >>> 48);
      Pair[] apair = new Pair[c<"k">(10765, 3359707953333954116L ^ var1)];
      apair[0] = TuplesKt.to(0.0F, this.je(k1));
      apair[1] = TuplesKt.to(5.0F, this.jI(j1));
      apair[2] = TuplesKt.to(10.0F, this.n(j2));
      apair[3] = TuplesKt.to(15.0F, this.jn(i5));
      apair[4] = TuplesKt.to(20.0F, this.G(k6));
      apair[5] = TuplesKt.to(25.0F, this.x(i7, (short)j7));
      apair[c<"k">(13846, 1355271434385554019L ^ var1)] = TuplesKt.to(30.0F, this.b(l1));
      apair[c<"k">(32452, 3351013142322229942L ^ var1)] = TuplesKt.to(35.0F, this.m(l));
      apair[c<"k">(27142, 4013046298871211605L ^ var1)] = TuplesKt.to(40.0F, this.jE(l6));
      apair[c<"k">(1951, 2285332571653786623L ^ var1)] = TuplesKt.to(45.0F, this.R(j5));
      apair[c<"k">(9165, 5102332875379044259L ^ var1)] = TuplesKt.to(50.0F, this.L(i2));
      apair[c<"k">(7868, 3357852739185398467L ^ var1)] = TuplesKt.to(55.0F, this.jx(l5, (short)i6, (char)j6));
      apair[c<"k">(26064, 3656932626437974424L ^ var1)] = TuplesKt.to(60.0F, this.I((short)ix, jx, k));
      apair[c<"k">(11091, 2011618179360712497L ^ var1)] = TuplesKt.to(65.0F, this.jL(k5));
      apair[c<"k">(13913, 5342597287479114281L ^ var1)] = TuplesKt.to(70.0F, this.f((byte)k2, l2, i3));
      apair[c<"k">(3900, 5263264237651116889L ^ var1)] = TuplesKt.to(75.0F, this.X(i4));
      apair[c<"k">(527, 2601699715237269056L ^ var1)] = TuplesKt.to(80.0F, this.H(j4, k4, (short)l4));
      apair[c<"k">(14315, 7992876529921063857L ^ var1)] = TuplesKt.to(85.0F, this.j6(i1));
      apair[c<"k">(24388, 5097948671615079183L ^ var1)] = TuplesKt.to(90.0F, this.O((short)j3, (short)k3, l3));
      Y = MapsKt.hashMapOf(apair);
   }

   private static final boolean j5() {
      long ix = e ^ 96886908387163L;
      long jx = ix ^ 36629901268307L;
      return D.k(jx);
   }

   private static final boolean V() {
      long ix = e ^ 104166781895526L;
      int jx = (int)((ix ^ 84677308617009L) >>> 32);
      int k = (int)((ix ^ 84677308617009L) << 32 >>> 32);
      return D.S(jx, k);
   }

   private static final boolean j2() {
      long ix = e ^ 311826500589L;
      long jx = ix ^ 15279765082557L;
      return D.v(jx);
   }

   private static final boolean jU() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private static final boolean jT() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private static final boolean t() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private static final boolean A() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private static final boolean r() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private static final boolean N() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private static final boolean q() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private static final boolean h() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private static final boolean C() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private static final boolean M() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private static final boolean jo() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private static final boolean d() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private static final boolean i() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private static final boolean c() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private static final boolean T() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private static final boolean y() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private static final boolean j_() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private static final boolean jJ() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private static final boolean U() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBoost.txt]
   }

   private static final void jF() {
      long ix = e ^ 2773590851781L;
      long jx = ix ^ 53625891788471L;
      long k = ix ^ 47553382049640L;

      try {
         if (!qo.a(k, c<"k">(31189, 279270137067787403L ^ ix))) {
            lz.B(jx).options.keyJump.setDown(false);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 235491345880459212L, ix);
      }
   }

   static {
      long l1 = e ^ 57902213484560L;
      long i2 = l1 ^ 118038650097909L;
      long j2 = l1 ^ 119969788966484L;
      long k2 = l1 ^ 123911331098688L;
      long l4 = l1 ^ 110863300848642L;
      int l2 = (int)((l1 ^ 110863300848642L) >>> 48);
      int i3 = (int)((l1 ^ 110863300848642L) << 16 >>> 32);
      int j3 = (int)(l4 << 48 >>> 48);
      long k3 = l1 ^ 118758615809069L;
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
      String s1 = "<encrypted string table #2 — raw/blobs/ElytraBoost/2.txt>";
      int k1 = 12264 /* encrypted table #0, raw/blobs/ElytraBoost/0.txt */;
      char c0 = '(';
      int l3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l3, l3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((l3 += c0) >= k1) {
                     B = astring;
                     J = new String[98];
                     gb = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[56];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/ElytraBoost/3.txt>";
                     int k = 1740 /* encrypted table #1, raw/blobs/ElytraBoost/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int i4 = jx++;
                        long j4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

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
                           switch (b4) {
                              case 0:
                                 along1[i4] = k4;
                                 if (b0 >= k) {
                                    ab = along;
                                    fb = new Integer[56];
                                    KProperty[] akproperty = new KProperty[c<"k">(26125, 2656814476289498030L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(22825, 5322330503135502850L ^ l1), b<"a">(869, 8594470365937236035L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(18464, 1010215878771913474L ^ l1), b<"a">(14913, 1269626526540251399L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(18539, 1171605539628528440L ^ l1), b<"a">(646, 8555476371016317349L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(9164, 4483307141515303099L ^ l1), b<"a">(11896, 7503626082362611007L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(24653, 6363362944025140071L ^ l1), b<"a">(11292, 6640509193101137760L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(8611, 2468027156761533159L ^ l1), b<"a">(16552, 8061278673674517384L ^ l1), 0
                                    );
                                    akproperty[c<"k">(12987, 3569325009730113280L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(18198, 1042675115276876923L ^ l1), b<"a">(3673, 5737407601380554022L ^ l1), 0
                                    );
                                    akproperty[c<"k">(32452, 3350961246566826819L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(29496, 917398258381064202L ^ l1), b<"a">(3411, 5443011433942087275L ^ l1), 0
                                    );
                                    akproperty[c<"k">(27142, 4012994884550350752L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(5135, 5389194968260308821L ^ l1), b<"a">(4515, 3103328336548653785L ^ l1), 0
                                    );
                                    akproperty[c<"k">(7227, 1992173398356795810L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(2915, 8432792216170229776L ^ l1), b<"a">(31596, 8156200483851075670L ^ l1), 0
                                    );
                                    akproperty[c<"k">(3911, 3985369868495172291L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(15601, 2742937880628840362L ^ l1), b<"a">(25013, 4216667886434687696L ^ l1), 0
                                    );
                                    akproperty[c<"k">(18310, 5913472418376972862L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(8904, 7786221655907883418L ^ l1), b<"a">(16121, 5379953507609134472L ^ l1), 0
                                    );
                                    akproperty[c<"k">(26064, 3656985655522646125L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(31497, 6859449147434795069L ^ l1), b<"a">(340, 6861897128199846497L ^ l1), 0
                                    );
                                    akproperty[c<"k">(11091, 2011567373328062148L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(12360, 6303574881833503596L ^ l1), b<"a">(8122, 8105895149213639892L ^ l1), 0
                                    );
                                    akproperty[c<"k">(13913, 5342542530205912028L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(8048, 6483376326975546416L ^ l1), b<"a">(2623, 8173009542613102878L ^ l1), 0
                                    );
                                    akproperty[c<"k">(22105, 5526176956511022024L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(16808, 2194786819667475078L ^ l1), b<"a">(20714, 8105114241051896775L ^ l1), 0
                                    );
                                    akproperty[c<"k">(10028, 78278978467797677L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(1512, 3624532593845272195L ^ l1), b<"a">(17738, 9102993303322312309L ^ l1), 0
                                    );
                                    akproperty[c<"k">(14315, 7992859191481928260L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(10415, 3877208103890473968L ^ l1), b<"a">(24527, 2441776188963726491L ^ l1), 0
                                    );
                                    akproperty[c<"k">(24388, 5098000577031693050L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(17720, 8050278516914044492L ^ l1), b<"a">(18042, 6500003282637012248L ^ l1), 0
                                    );
                                    akproperty[c<"k">(22417, 4333457846187387453L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(233, 3384236245846293420L ^ l1), b<"a">(7467, 1073798344662967926L ^ l1), 0
                                    );
                                    akproperty[c<"k">(29921, 2912853968512600428L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(21317, 5330756334082566158L ^ l1), b<"a">(3795, 4125666315153503740L ^ l1), 0
                                    );
                                    akproperty[c<"k">(7317, 370081695328936200L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(3555, 8874345842144966313L ^ l1), b<"a">(30172, 8360008100926066304L ^ l1), 0
                                    );
                                    akproperty[c<"k">(28830, 5199245608495959304L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(19529, 9219856133242828656L ^ l1), b<"a">(15265, 3020740460528681157L ^ l1), 0
                                    );
                                    akproperty[c<"k">(3210, 7330559836654940455L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(19773, 7691096964576196188L ^ l1), b<"a">(18156, 5656866114166963674L ^ l1), 0
                                    );
                                    akproperty[c<"k">(1651, 6499265732512037849L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(28130, 6418130339287242400L ^ l1), b<"a">(16561, 3124993956912348038L ^ l1), 0
                                    );
                                    akproperty[c<"k">(10607, 8548840409973429453L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(23918, 3629134664736089647L ^ l1), b<"a">(22184, 3388281413981285880L ^ l1), 0
                                    );
                                    akproperty[c<"k">(18189, 4451977108073413262L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(20050, 6408579952719607081L ^ l1), b<"a">(16214, 169267739607745639L ^ l1), 0
                                    );
                                    akproperty[c<"k">(7095, 2488248209543145023L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(32499, 2633166641761813914L ^ l1), b<"a">(2903, 1855990303238320128L ^ l1), 0
                                    );
                                    akproperty[c<"k">(8763, 7165401830143139739L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(242, 4157131418202799061L ^ l1), b<"a">(19265, 7798833957914456072L ^ l1), 0
                                    );
                                    akproperty[c<"k">(9348, 5583198197889407262L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBoost.class, b<"a">(9231, 8659498047132327732L ^ l1), b<"a">(11195, 1802319660916658396L ^ l1), 0
                                    );
                                    i = akproperty;
                                    D = new ElytraBoost(k2);
                                    w = SettingFactory.i(
                                       D,
                                       i2,
                                       b<"a">(1606, 8268105177031671054L ^ l1),
                                       c<"k">(10607, 8548840409973429453L ^ l1),
                                       new IntRange(c<"k">(10607, 8548840409973429453L ^ l1), c<"k">(21606, 6902470111050557920L ^ l1)),
                                       null,
                                       null,
                                       c<"k">(1651, 6499265732512037849L ^ l1),
                                       null
                                    );
                                    S = SettingFactory.i(
                                       D,
                                       i2,
                                       b<"a">(17646, 4638981237561474945L ^ l1),
                                       2,
                                       new IntRange(0, c<"k">(27930, 8377009461885063305L ^ l1)),
                                       null,
                                       null,
                                       c<"k">(1651, 6499265732512037849L ^ l1),
                                       null
                                    );
                                    n = SettingFactory.i(
                                       D,
                                       i2,
                                       b<"a">(27055, 6370351007696884450L ^ l1),
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       new IntRange(0, c<"k">(752, 3668105658957643611L ^ l1)),
                                       null,
                                       null,
                                       c<"k">(1651, 6499265732512037849L ^ l1),
                                       null
                                    );
                                    h = SettingFactory.r(D, b<"a">(31748, 5464173079790683949L ^ l1), true, null, null, c<"k">(26064, 3656985655522646125L ^ l1), k3, null);
                                    a = SettingFactory.r(D, b<"a">(30825, 2512509350167118597L ^ l1), false, null, ElytraBoost::j5, 4, k3, null);
                                    u = SettingFactory.r(D, b<"a">(3786, 4149070865687508361L ^ l1), true, null, null, c<"k">(26064, 3656985655522646125L ^ l1), k3, null);
                                    H = SettingFactory.r(D, b<"a">(980, 7295928404968306897L ^ l1), false, null, null, c<"k">(26064, 3656985655522646125L ^ l1), k3, null);
                                    O = SettingFactory.r(D, b<"a">(25642, 7610863530979663680L ^ l1), true, null, null, c<"k">(26064, 3656985655522646125L ^ l1), k3, null);
                                    R = SettingFactory.r(D, b<"a">(24303, 5626572866185045471L ^ l1), true, null, ElytraBoost::V, 4, k3, null);
                                    P = SettingFactory.r(D, b<"a">(1091, 4108627150058782477L ^ l1), false, null, null, c<"k">(26064, 3656985655522646125L ^ l1), k3, null);
                                    g = SettingFactory.r(D, b<"a">(29572, 7455385511732939002L ^ l1), false, null, ElytraBoost::j2, 4, k3, null);
                                    r = SettingFactory.H(
                                       D,
                                       b<"a">(22507, 7767289184331148441L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraBoost::jU,
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       null,
                                       j2
                                    );
                                    L = SettingFactory.H(
                                       D,
                                       b<"a">(24989, 1413889817407953568L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraBoost::jT,
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       null,
                                       j2
                                    );
                                    U = SettingFactory.H(
                                       D,
                                       b<"a">(15751, 8531885666363590391L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraBoost::t,
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       null,
                                       j2
                                    );
                                    j = SettingFactory.H(
                                       D,
                                       b<"a">(13444, 7797782638523469788L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraBoost::A,
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       null,
                                       j2
                                    );
                                    q = SettingFactory.H(
                                       D,
                                       b<"a">(10584, 4947450853269099028L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraBoost::r,
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       null,
                                       j2
                                    );
                                    Q = SettingFactory.H(
                                       D,
                                       b<"a">(30750, 4223420146881037181L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraBoost::N,
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       null,
                                       j2
                                    );
                                    C = SettingFactory.H(
                                       D,
                                       b<"a">(18663, 2916066503425668025L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraBoost::q,
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       null,
                                       j2
                                    );
                                    X = SettingFactory.H(
                                       D,
                                       b<"a">(17113, 5027646824012298748L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraBoost::h,
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       null,
                                       j2
                                    );
                                    G = SettingFactory.H(
                                       D,
                                       b<"a">(1755, 3912639119186099687L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraBoost::C,
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       null,
                                       j2
                                    );
                                    I = SettingFactory.H(
                                       D,
                                       b<"a">(18646, 7765847773195121543L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraBoost::M,
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       null,
                                       j2
                                    );
                                    Z = SettingFactory.H(
                                       D,
                                       b<"a">(5804, 4704916018666302937L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraBoost::jo,
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       null,
                                       j2
                                    );
                                    o = SettingFactory.H(
                                       D,
                                       b<"a">(11288, 668703825734850430L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraBoost::d,
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       null,
                                       j2
                                    );
                                    y = SettingFactory.H(
                                       D,
                                       b<"a">(31699, 5549754811348582571L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraBoost::i,
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       null,
                                       j2
                                    );
                                    d = SettingFactory.H(
                                       D,
                                       b<"a">(3037, 4205229381556236526L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraBoost::c,
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       null,
                                       j2
                                    );
                                    M = SettingFactory.H(
                                       D,
                                       b<"a">(22767, 4696555346909176762L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraBoost::T,
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       null,
                                       j2
                                    );
                                    N = SettingFactory.H(
                                       D,
                                       b<"a">(5572, 824269239667355368L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraBoost::y,
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       null,
                                       j2
                                    );
                                    F = SettingFactory.H(
                                       D,
                                       b<"a">(1385, 4830067638013132397L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraBoost::j_,
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       null,
                                       j2
                                    );
                                    t = SettingFactory.H(
                                       D,
                                       b<"a">(10801, 26743389346255119L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraBoost::jJ,
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       null,
                                       j2
                                    );
                                    V = SettingFactory.H(
                                       D,
                                       b<"a">(32353, 2699290218948592924L ^ l1),
                                       0.15F,
                                       RangesKt.rangeTo(0.0F, 1.0F),
                                       null,
                                       ElytraBoost::U,
                                       c<"k">(27142, 4012994884550350752L ^ l1),
                                       null,
                                       j2
                                    );
                                    c = new oy((short)l2, i3, (char)j3);
                                    l4 = 4333457846187387453L ^ l1;
                                    s = new oy((short)l2, i3, (char)j3);
                                    W = new oy((short)l2, i3, (char)j3);
                                    Pair[] apair = new Pair[c<"k">(22417, l4)];
                                    apair[0] = TuplesKt.to(0.0F, 0.155F);
                                    apair[1] = TuplesKt.to(5.0F, 0.16F);
                                    apair[2] = TuplesKt.to(10.0F, 0.19F);
                                    apair[3] = TuplesKt.to(15.0F, 0.22F);
                                    apair[4] = TuplesKt.to(20.0F, 0.22F);
                                    apair[5] = TuplesKt.to(25.0F, 0.27F);
                                    apair[c<"k">(12987, 3569325009730113280L ^ l1)] = TuplesKt.to(30.0F, 0.28F);
                                    apair[c<"k">(32452, 3350961246566826819L ^ l1)] = TuplesKt.to(35.0F, 0.34F);
                                    apair[c<"k">(27142, 4012994884550350752L ^ l1)] = TuplesKt.to(40.0F, 0.37F);
                                    apair[c<"k">(7227, 1992173398356795810L ^ l1)] = TuplesKt.to(45.0F, 0.37F);
                                    apair[c<"k">(3911, 3985369868495172291L ^ l1)] = TuplesKt.to(50.0F, 0.34F);
                                    apair[c<"k">(18310, 5913472418376972862L ^ l1)] = TuplesKt.to(55.0F, 0.34F);
                                    apair[c<"k">(26064, 3656985655522646125L ^ l1)] = TuplesKt.to(60.0F, 0.2F);
                                    apair[c<"k">(11091, 2011567373328062148L ^ l1)] = TuplesKt.to(65.0F, 0.18F);
                                    apair[c<"k">(13913, 5342542530205912028L ^ l1)] = TuplesKt.to(70.0F, 0.16F);
                                    apair[c<"k">(22105, 5526176956511022024L ^ l1)] = TuplesKt.to(75.0F, 0.16F);
                                    apair[c<"k">(10028, 78278978467797677L ^ l1)] = TuplesKt.to(80.0F, 0.13F);
                                    apair[c<"k">(14315, 7992859191481928260L ^ l1)] = TuplesKt.to(85.0F, 0.13F);
                                    apair[c<"k">(24388, 5098000577031693050L ^ l1)] = TuplesKt.to(90.0F, 0.13F);
                                    Y = MapsKt.hashMapOf(apair);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = k4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "7\u0083O\u00e5Tl<\u00ae\u00af\u009e\u001b\u00aa\u009d\u00ef\u00fd\u00bb";
                                 k = "7\u0083O\u00e5Tl<\u00ae\u00af\u009e\u001b\u00aa\u009d\u00ef\u00fd\u00bb".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i4 = jx++;
                           j4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l3 += c0) < k1) {
                     c0 = s1.charAt(l3);
                     continue label54;
                  }

                  s1 = "\u00e2Ng\u0083\u00bc\u00f6\u0089m/\u0083\u00de`\u0002r\u00c6\u00d6F\u00b6\u0004\u0090\u009b\u00b7\u00f466\u008ds\u00c4\u00abed\u00ad\u0018\u00be\u009f\u0017\u00a4T\u0093\u00b9\u00fc\r\u008e\u0004\u0097\u0011\u0011r\u00a8(\u00e6&D\u00fb\u00b8\u00f1;";
                  k1 = "\u00e2Ng\u0083\u00bc\u00f6\u0089m/\u0083\u00de`\u0002r\u00c6\u00d6F\u00b6\u0004\u0090\u009b\u00b7\u00f466\u008ds\u00c4\u00abed\u00ad\u0018\u00be\u009f\u0017\u00a4T\u0093\u00b9\u00fc\r\u008e\u0004\u0097\u0011\u0011r\u00a8(\u00e6&D\u00fb\u00b8\u00f1;"
                     .length();
                  c0 = ' ';
                  l3 = -1;
            }

            s2 = s1.substring(++l3, l3 + c0);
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 26923;
      if (J[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])T.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               T.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/b5", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = B[ix].getBytes("ISO-8859-1");
         J[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return J[ix];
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
         throw new RuntimeException("su/catlean/b5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 12224;
      if (fb[ix] == null) {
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
         long jx = ab[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])gb.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               gb.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/b5", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         fb[ix] = k;
      }

      return fb[ix];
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
         throw new RuntimeException("su/catlean/b5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
