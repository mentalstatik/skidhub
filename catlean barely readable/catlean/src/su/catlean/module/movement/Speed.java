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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.MoveEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.PreSyncEvent;
import su.catlean.model.b;
import su.catlean.model.ii;
import su.catlean.module.Module;

public final class Speed extends Module {
   @NotNull
   public static final Speed O;
   static final KProperty[] h;
   @NotNull
   private static final EnumSetting J;
   @NotNull
   private static final BoolSetting g;
   @NotNull
   private static final BoolSetting I;
   @NotNull
   private static final BoolSetting M;
   @NotNull
   private static final IntSetting r;
   @NotNull
   private static final IntSetting n;
   @NotNull
   private static final BoolSetting S;
   @NotNull
   private static final FloatSetting e;
   @NotNull
   private static final FloatSetting j;
   @NotNull
   private static final FloatSetting T;
   @NotNull
   private static final EnumSetting Y;
   @NotNull
   private static final FloatSetting c;
   @NotNull
   private static final IntSetting F;
   private static double C;
   private static int t;
   private static int U;
   private static float a;
   @NotNull
   private static final ii q;
   private static final long d = xf.a(-4241968740170343714L, 8350812899242094047L, MethodHandles.lookup().lookupClass()).a(211540058735138L);
   private static final String[] i;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final long[] s;
   private static final Integer[] u;
   private static final Map v;

   private Speed(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 27324072835555L;
      super(b<"c">(4014, 3833361497420706236L ^ var1), SubCategories.k(), null, ix, 4, null);
   }

   private final th c(long var1, char var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 106932812062465L;
      return (th)J.p(this, jx, h[0]);
   }

   private final boolean R(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 48404385376930L;
      return (Boolean)g.p(this, ix, h[1]);
   }

   private final void h(boolean var1, long var2) {
      var2 = d ^ var2;
      long ix = var2 ^ 94227545695475L;
      g.E(this, ix, h[1], var1);
   }

   private final boolean n(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 112828687310350L;
      return (Boolean)I.p(this, ix, h[2]);
   }

   private final void X(short var1, int var2, boolean var3, char var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ d;
      long jx = ix ^ 71029095243574L;
      I.E(this, jx, h[2], var3);
   }

   private final boolean V(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 13389994500332L;
      return (Boolean)M.p(this, ix, h[3]);
   }

   private final void b(long var1, boolean var3) {
      var1 = d ^ var1;
      long ix = var1 ^ 33206896589143L;
      M.E(this, ix, h[3], var3);
   }

   private final int M(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 30840812778112L;
      return ((Number)r.p(this, ix, h[4])).intValue();
   }

   private final int O(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 34150545621281L;
      return ((Number)n.p(this, ix, h[5])).intValue();
   }

   private final boolean T(int var1, short var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 92103993009589L;
      return (Boolean)S.p(this, jx, h[c<"d">(1764, 5306102947910228464L ^ ix)]);
   }

   private final float I(int var1, short var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 85432887662743L;
      return ((Number)e.p(this, jx, h[c<"d">(27026, 3148442439188482996L ^ ix)])).floatValue();
   }

   private final void q(float var1, long var2) {
      var2 = d ^ var2;
      long ix = var2 ^ 109937463827217L;
      e.E(this, ix, h[c<"d">(30867, 6918903078162799805L ^ var2)], var1);
   }

   private final float y(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 98388453807573L;
      return ((Number)j.p(this, ix, h[c<"d">(6180, 6285306936888588122L ^ var1)])).floatValue();
   }

   private final void Y(byte var1, float var2, long var3) {
      long ix = ((long)var1 << 56 | var3 << 8 >>> 8) ^ d;
      long jx = ix ^ 34859046275622L;
      j.E(this, jx, h[c<"d">(5892, 4705050761871385116L ^ ix)], var2);
   }

   private final float h(byte var1, long var2) {
      long ix = ((long)var1 << 56 | var2 << 8 >>> 8) ^ d;
      long jx = ix ^ 123023212884807L;
      return ((Number)T.p(this, jx, h[c<"d">(11230, 904406416519242300L ^ ix)])).floatValue();
   }

   private final void v(int var1, char var2, short var3, float var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 77533769364241L;
      T.E(this, jx, h[c<"d">(20330, 2318379220601357137L ^ ix)], var4);
   }

   private final gu U(int var1, int var2, byte var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ d;
      long jx = ix ^ 102816905043962L;
      return (gu)Y.p(this, jx, h[c<"d">(21983, 2358222176356724895L ^ ix)]);
   }

   private final void S(gu var1, long var2) {
      var2 = d ^ var2;
      long ix = var2 ^ 28340522211706L;
      Y.E(this, ix, h[c<"d">(10151, 906669600683131385L ^ var2)], var1);
   }

   private final float a(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 68808719976019L;
      return ((Number)c.p(this, ix, h[c<"d">(19303, 1783192361140729754L ^ var1)])).floatValue();
   }

   private final void t(float var1, long var2) {
      var2 = d ^ var2;
      long ix = var2 ^ 94536746976072L;
      c.E(this, ix, h[c<"d">(17118, 2844323337060810419L ^ var2)], var1);
   }

   private final int b(int var1, int var2) {
      long ix = ((long)var1 << 32 | (long)var2 << 32 >>> 32) ^ d;
      long jx = ix ^ 122679768304036L;
      return ((Number)F.p(this, jx, h[c<"d">(7413, 3445206334801539059L ^ ix)])).intValue();
   }

   private final void f(long var1, int var3) {
      var1 = d ^ var1;
      long ix = var1 ^ 58967952234331L;
      F.E(this, ix, h[c<"d">(24936, 206360866895137039L ^ var1)], var3);
   }

   @Override
   public void D(int var1, int var2) {
      long ix = (long)var1 << 32 | (long)var2 << 32 >>> 32;
      t = 1;
      String s1 = xm.a<"m">(3390636996024173740L, ix);
      U = 0;
      C = 0.2873;
      String sx = s1;
      q.l();
      if (sx == null) {
         int jx = xm.a<"m">(3390534974948200519L, ix);
         xm.a<"m">(++jx, 3387302037630789142L, ix);
      }
   }

   @Flow
   private final void e(PreSyncEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Speed.txt]
   }

   @Flow(
      priority = -10
   )
   private final void T(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Speed.txt]
   }

   @Flow
   private final void A(MoveEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Speed.txt]
   }

   private static final boolean H() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Speed.txt]
   }

   private static final boolean w() {
      long ix = d ^ 49713618619909L;
      long jx = (ix ^ 13036834324704L) >>> 16;
      int k = (int)((ix ^ 13036834324704L) << 48 >>> 48);

      try {
         if (O.c(jx, (char)k) == th.FIREWORK) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -7452967931086983442L, ix);
      }

      return false;
   }

   private static final boolean k() {
      long ix = d ^ 137364759014730L;
      long jx = (ix ^ 98969952674735L) >>> 16;
      int k = (int)((ix ^ 98969952674735L) << 48 >>> 48);

      try {
         if (O.c(jx, (char)k) == th.FIREWORK) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -297539944961749599L, ix);
      }

      return false;
   }

   private static final boolean C() {
      long ix = d ^ 76099899613119L;
      long jx = (ix ^ 109796108718426L) >>> 16;
      int k = (int)((ix ^ 109796108718426L) << 48 >>> 48);

      try {
         if (O.c(jx, (char)k) == th.GRIM_ENTITY) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 5272542155481644884L, ix);
      }

      return false;
   }

   private static final boolean v() {
      long ix = d ^ 24567730668812L;
      long jx = (ix ^ 53556558760937L) >>> 16;
      int k = (int)((ix ^ 53556558760937L) << 48 >>> 48);

      try {
         if (O.c(jx, (char)k) == th.GRIM_ENTITY) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -7811345902405769753L, ix);
      }

      return false;
   }

   private static final boolean Q() {
      long ix = d ^ 6925784016801L;
      long jx = (ix ^ 35876089391428L) >>> 16;
      int k = (int)((ix ^ 35876089391428L) << 48 >>> 48);

      try {
         if (O.c(jx, (char)k) == th.GRIM_ENTITY) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -1065780409899432118L, ix);
      }

      return false;
   }

   private static final boolean i() {
      long ix = d ^ 93815957597345L;
      long jx = (ix ^ 127263096349252L) >>> 16;
      int k = (int)((ix ^ 127263096349252L) << 48 >>> 48);

      try {
         if (O.c(jx, (char)k) == th.GRIM_ENTITY) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 4194475517797796938L, ix);
      }

      return false;
   }

   private static final boolean q() {
      long ix = d ^ 104857409197181L;
      long jx = (ix ^ 133811884366488L) >>> 16;
      int k = (int)((ix ^ 133811884366488L) << 48 >>> 48);

      try {
         if (O.c(jx, (char)k) == th.GRIM_ENTITY) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 209926798662317206L, ix);
      }

      return false;
   }

   private static final boolean f() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Speed.txt]
   }

   private static final boolean N() {
      long ix = d ^ 93441311987961L;
      long jx = (ix ^ 125419575596572L) >>> 16;
      int k = (int)((ix ^ 125419575596572L) << 48 >>> 48);

      try {
         if (O.c(jx, (char)k) == th.GRIM_ENTITY) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -3571982404504520686L, ix);
      }

      return false;
   }

   static {
      long l1 = d ^ 93117685097475L;
      long i2 = l1 ^ 7408323076497L;
      long j2 = l1 ^ 128948046098732L;
      long k2 = l1 ^ 126446673844109L;
      long l2 = l1 ^ 125476004666868L;
      long i3 = l1 ^ 31037221863008L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[45];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/Speed/2.txt>";
      int k1 = 5679 /* encrypted table #0, raw/blobs/Speed/0.txt */;
      char c0 = 24;
      int j3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j3, j3 + c0);
         int i4 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (i4) {
               case 0:
                  astring[j1++] = s3;
                  if ((j3 += c0) >= k1) {
                     i = astring;
                     o = new String[45];
                     v = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[25];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/Speed/3.txt>";
                     int k = 731 /* encrypted table #1, raw/blobs/Speed/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        i4 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(i4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i4 = jx++;
                        long k3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = k3;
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
                           long l3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[i4] = l3;
                                 if (b0 >= k) {
                                    s = along;
                                    u = new Integer[25];
                                    KProperty[] akproperty = new KProperty[c<"d">(30544, 1598778651872079764L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       Speed.class, b<"c">(6640, 1071702233739054593L ^ l1), b<"c">(3618, 8003444194741574108L ^ l1), 0
                                    );
                                    akproperty[1] = new MutablePropertyReference1Impl(
                                       Speed.class, b<"c">(2092, 743489142618578912L ^ l1), b<"c">(4405, 5154419905646249664L ^ l1), 0
                                    );
                                    akproperty[2] = new MutablePropertyReference1Impl(
                                       Speed.class, b<"c">(3607, 3037875692776577488L ^ l1), b<"c">(19645, 6762227788664347456L ^ l1), 0
                                    );
                                    akproperty[3] = new MutablePropertyReference1Impl(
                                       Speed.class, b<"c">(10140, 5181046688384872555L ^ l1), b<"c">(657, 6085275957702808923L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       Speed.class, b<"c">(4343, 670859031167125267L ^ l1), b<"c">(5112, 3353598781501719566L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       Speed.class, b<"c">(6019, 3920878937919602811L ^ l1), b<"c">(837, 7271840366020154559L ^ l1), 0
                                    );
                                    akproperty[c<"d">(1764, 5306087273036701238L ^ l1)] = new PropertyReference1Impl(
                                       Speed.class, b<"c">(3628, 2721583114605713890L ^ l1), b<"c">(9779, 2182811554507059655L ^ l1), 0
                                    );
                                    akproperty[c<"d">(30867, 6918886369995595859L ^ l1)] = new MutablePropertyReference1Impl(
                                       Speed.class, b<"c">(29632, 6556399660179432485L ^ l1), b<"c">(31203, 7111506044583357965L ^ l1), 0
                                    );
                                    akproperty[c<"d">(5892, 4705132662146191301L ^ l1)] = new MutablePropertyReference1Impl(
                                       Speed.class, b<"c">(16722, 7202068839884920475L ^ l1), b<"c">(21770, 8407832099314959072L ^ l1), 0
                                    );
                                    akproperty[c<"d">(20330, 2318402907378751423L ^ l1)] = new MutablePropertyReference1Impl(
                                       Speed.class, b<"c">(20262, 3908328092151322817L ^ l1), b<"c">(30205, 4603954665719243282L ^ l1), 0
                                    );
                                    akproperty[c<"d">(21983, 2358208430673923350L ^ l1)] = new MutablePropertyReference1Impl(
                                       Speed.class, b<"c">(19523, 1780906099831413692L ^ l1), b<"c">(12099, 3665624222200625294L ^ l1), 0
                                    );
                                    akproperty[c<"d">(17118, 2844327494864050692L ^ l1)] = new MutablePropertyReference1Impl(
                                       Speed.class, b<"c">(26978, 5050145396139769510L ^ l1), b<"c">(10290, 8061653862021070801L ^ l1), 0
                                    );
                                    akproperty[c<"d">(7413, 3445247637447230500L ^ l1)] = new MutablePropertyReference1Impl(
                                       Speed.class, b<"c">(11899, 6285000525837728128L ^ l1), b<"c">(4372, 4301527170919810780L ^ l1), 0
                                    );
                                    h = akproperty;
                                    O = new Speed(i3);
                                    J = SettingFactory.P(O, b<"c">(28042, 7853482038253042255L ^ l1), th.NCP, i2, null, null, c<"d">(7413, 3445247637447230500L ^ l1), null);
                                    g = SettingFactory.r(O, b<"c">(32245, 5245047097691318791L ^ l1), false, null, Speed::H, 4, l2, null);
                                    I = SettingFactory.r(O, b<"c">(15372, 5743277563923622880L ^ l1), false, null, null, c<"d">(7413, 3445247637447230500L ^ l1), l2, null);
                                    M = SettingFactory.r(O, b<"c">(13842, 6579020408340931042L ^ l1), false, null, null, c<"d">(7413, 3445247637447230500L ^ l1), l2, null);
                                    r = SettingFactory.i(
                                       O,
                                       j2,
                                       b<"c">(12568, 2437284437754930923L ^ l1),
                                       1,
                                       new IntRange(1, c<"d">(20330, 2318402907378751423L ^ l1)),
                                       null,
                                       Speed::w,
                                       c<"d">(5892, 4705132662146191301L ^ l1),
                                       null
                                    );
                                    n = SettingFactory.i(
                                       O,
                                       j2,
                                       b<"c">(32615, 162555984056592527L ^ l1),
                                       c<"d">(5892, 4705132662146191301L ^ l1),
                                       new IntRange(1, c<"d">(15509, 8629052405870552134L ^ l1)),
                                       null,
                                       Speed::k,
                                       c<"d">(5892, 4705132662146191301L ^ l1),
                                       null
                                    );
                                    S = SettingFactory.r(O, b<"c">(22193, 1383003640262459767L ^ l1), false, null, Speed::C, 4, l2, null);
                                    e = SettingFactory.H(
                                       O,
                                       b<"c">(10343, 6317846037530541957L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(0.1F, 2.0F),
                                       null,
                                       Speed::v,
                                       c<"d">(5892, 4705132662146191301L ^ l1),
                                       null,
                                       k2
                                    );
                                    j = SettingFactory.H(
                                       O,
                                       b<"c">(4014, 3833297609268287560L ^ l1),
                                       8.0F,
                                       RangesKt.rangeTo(0.1F, 10.0F),
                                       null,
                                       Speed::Q,
                                       c<"d">(5892, 4705132662146191301L ^ l1),
                                       null,
                                       k2
                                    );
                                    T = SettingFactory.H(
                                       O,
                                       b<"c">(15215, 3811025183959379087L ^ l1),
                                       8.0F,
                                       RangesKt.rangeTo(0.1F, 10.0F),
                                       null,
                                       Speed::i,
                                       c<"d">(5892, 4705132662146191301L ^ l1),
                                       null,
                                       k2
                                    );
                                    Y = SettingFactory.P(O, b<"c">(8337, 1689229685840508766L ^ l1), gu.SERVER, i2, null, Speed::q, 4, null);
                                    c = SettingFactory.H(
                                       O,
                                       b<"c">(5840, 727077400278810941L ^ l1),
                                       3.0F,
                                       RangesKt.rangeTo(0.0F, 10.0F),
                                       null,
                                       Speed::f,
                                       c<"d">(5892, 4705132662146191301L ^ l1),
                                       null,
                                       k2
                                    );
                                    F = SettingFactory.i(
                                       O,
                                       j2,
                                       b<"c">(21315, 7191252027350811810L ^ l1),
                                       5,
                                       new IntRange(0, c<"d">(18762, 2036500892403667341L ^ l1)),
                                       null,
                                       Speed::N,
                                       c<"d">(5892, 4705132662146191301L ^ l1),
                                       null
                                    );
                                    q = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = l3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = ">\u00c3\"\u00f0\u009c\u00f7\u0012\u00ae\u00b0\u0098.l\u0081%\u00ee\u008c";
                                 k = ">\u00c3\"\u00f0\u009c\u00f7\u0012\u00ae\u00b0\u0098.l\u0081%\u00ee\u008c".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i4 = jx++;
                           k3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j3 += c0) < k1) {
                     c0 = s1.charAt(j3);
                     continue label54;
                  }

                  s1 = "\u0019\u00c2\u000f\u00b6\u00a2\u00ee\u00ed\u00d1n>_\u00c8m\u00db\u00d2\u00aa @4\u000bli\u00ac\u00f3e{@\u0018\u00ccB\u00ea\u0002\u00f20\u00a5\u00f9B\u00b9\u00ff\u0016\u00928\n\u0096\u00cc\u0092\u00b7^3";
                  k1 = "\u0019\u00c2\u000f\u00b6\u00a2\u00ee\u00ed\u00d1n>_\u00c8m\u00db\u00d2\u00aa @4\u000bli\u00ac\u00f3e{@\u0018\u00ccB\u00ea\u0002\u00f20\u00a5\u00f9B\u00b9\u00ff\u0016\u00928\n\u0096\u00cc\u0092\u00b7^3"
                     .length();
                  c0 = 16;
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
            i4 = 0;
         }
      }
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 9337;
      if (o[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])p.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bl", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = i[ix].getBytes("ISO-8859-1");
         o[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return o[ix];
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
         throw new RuntimeException("su/catlean/bl" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 11078;
      if (u[ix] == null) {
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
         long jx = s[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])v.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               v.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bl", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         u[ix] = k;
      }

      return u[ix];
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
         throw new RuntimeException("su/catlean/bl" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
