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
import kotlin.Unit;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.SendPacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.game.v1;
import su.catlean.model.ii;
import su.catlean.model.p8;
import su.catlean.module.Module;

public final class AntiVoid extends Module {
   @NotNull
   public static final AntiVoid L;
   static final KProperty[] r;
   @NotNull
   private static final EnumSetting o;
   @NotNull
   private static final EnumSetting y;
   @NotNull
   private static final IntSetting T;
   @NotNull
   private static final BoolSetting j;
   @NotNull
   private static final BoolSetting w;
   @NotNull
   private static final BoolSetting d;
   @NotNull
   private static final BoolSetting V;
   @NotNull
   private static final BoolSetting p;
   @NotNull
   private static final BoolSetting P;
   @NotNull
   private static final ii e;
   private static boolean a;
   private static int B;
   private static int q;
   private static boolean W;
   private static final long c = xf.a(3961626822788127034L, 851972365374659351L, MethodHandles.lookup().lookupClass()).a(28245173016891L);
   private static final String[] g;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final long[] n;
   private static final Integer[] s;
   private static final Map t;

   private AntiVoid(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 128839142420285L;
      super(b<"d">(12158, 209934652104115909L ^ var1), SubCategories.k(), null, ix, 4, null);
   }

   private final ni h(int var1, char var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 86399727935571L;
      return (ni)o.p(this, jx, r[0]);
   }

   private final qi r(short var1, char var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ c;
      long jx = ix ^ 137318903620312L;
      return (qi)y.p(this, jx, r[1]);
   }

   private final int R(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 28190266961386L;
      return ((Number)T.p(this, ix, r[2])).intValue();
   }

   private final boolean S(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 87883870841902L;
      return (Boolean)j.p(this, ix, r[3]);
   }

   private final boolean Y(char var1, int var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 39023499669546L;
      return (Boolean)w.p(this, jx, r[4]);
   }

   private final boolean s(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 127513783404553L;
      return (Boolean)d.p(this, ix, r[5]);
   }

   private final boolean V(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 104904346019918L;
      return (Boolean)V.p(this, ix, r[c<"s">(27030, 5717097287108429149L ^ var1)]);
   }

   private final boolean b(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 106591380258131L;
      return (Boolean)p.p(this, ix, r[c<"s">(17564, 2434317276375924039L ^ var1)]);
   }

   private final boolean G(int var1, short var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 21025350417182L;
      return (Boolean)P.p(this, jx, r[c<"s">(30571, 3139942490531121393L ^ ix)]);
   }

   @Flow
   public final void V(@NotNull PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AntiVoid.txt]
   }

   private final void D(ga var1, long var2) {
      var2 = c ^ var2;
      long ix = var2 ^ 21852098300822L;
      long jx = var2 ^ 23376507332649L;
      long k1 = var2 ^ 36555556810810L;
      int k = (int)((var2 ^ 36555556810810L) >>> 32);
      int l = (int)((var2 ^ 36555556810810L) << 32 >>> 48);
      int i1 = (int)(k1 << 48 >>> 48);
      long j1 = var2 ^ 39869730766298L;
      n8.D
         .p(
            ix,
            new p8(new v1(lz.l(jx).getYRot(), 90.0F, false, j1, null, c<"s">(20912, 7747335034472897247L ^ var2), null), 0, k, AntiVoid::n, 2, null, (short)l, i1)
         );
   }

   private final void T(long var1, ga var3, BlockPos var4) {
      var1 = c ^ var1;
      long ix = var1 ^ 13968271151750L;
      long jx = var1 ^ 77907392364394L;
      long k = var1 ^ 70670072847573L;
      long k1 = var1 ^ 95086500989060L;
      int l = (int)((var1 ^ 95086500989060L) >>> 32);
      int i1 = (int)((var1 ^ 95086500989060L) << 32 >>> 48);
      int j1 = (int)(k1 << 48 >>> 48);
      int[] aint = xm.a<"m">(-1476913650040509940L, var1);

      w4 w4;
      int l1;
      tm tm;
      label38: {
         try {
            w4 = w4.W;
            blockpos = var4;
            l1 = var3.S();
            if (this.G(l, (short)i1, (char)j1)) {
               tm = tm.GRIM;
               break label38;
            }
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception1) {
            throw xm.a<"m">(nowhenbranchmatchedexception1, -1505413712269592252L, var1);
         }

         tm = tm.Strict;
      }

      p8 p8 = w4.j(
         w4,
         blockpos,
         l1,
         tm,
         su.catlean.model.enums.eb.Normal,
         t2.ALL,
         (float)lz.l(k).blockInteractionRange(),
         0.0F,
         c<"s">(10258, 6336455482486855563L ^ var1),
         iu.Silent,
         null,
         ix,
         false,
         c<"s">(11174, 5884702319228458033L ^ var1),
         null
      );

      try {
         if (aint != null || p8 == null) {
            return;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -1505413712269592252L, var1);
      }

      boolean flag = false;
      n8.D.p(jx, p8);
      e.l();
   }

   private final boolean T(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AntiVoid.txt]
   }

   @Flow
   public final void U(@NotNull SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AntiVoid.txt]
   }

   private final void M(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 10593924813092L;
      long jx = var1 ^ 44723154940716L;
      lz.l(jx).setSprinting(false);
      lz.B(ix).options.keyUp.setDown(false);
      lz.B(ix).options.keyDown.setDown(false);
      lz.B(ix).options.keyLeft.setDown(false);
      lz.B(ix).options.keyRight.setDown(false);
      lz.B(ix).options.keyJump.setDown(false);
   }

   @Override
   public void D(int var1, int var2) {
      W = false;
   }

   private static final boolean n() {
      long ix = c ^ 27340694905531L;
      long i1 = ix ^ 39124822315399L;
      int jx = (int)((ix ^ 39124822315399L) >>> 48);
      int k = (int)((ix ^ 39124822315399L) << 16 >>> 48);
      int l = (int)(i1 << 32 >>> 32);

      try {
         if (L.r((short)jx, (char)k, l) == qi.Custom) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 3161148849304041857L, ix);
      }

      return false;
   }

   private static final boolean c() {
      long ix = c ^ 20005893990786L;
      long i1 = ix ^ 29728758159413L;
      int jx = (int)((ix ^ 29728758159413L) >>> 32);
      int k = (int)((ix ^ 29728758159413L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);

      try {
         if (L.h(jx, (char)k, l) == ni.Items) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 2371042732211368632L, ix);
      }

      return false;
   }

   private static final boolean A() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AntiVoid.txt]
   }

   private static final boolean U() {
      long ix = c ^ 132952679786726L;
      long i1 = ix ^ 125152350542161L;
      int jx = (int)((ix ^ 125152350542161L) >>> 32);
      int k = (int)((ix ^ 125152350542161L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);

      try {
         if (L.h(jx, (char)k, l) == ni.Items) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 7026679848794764252L, ix);
      }

      return false;
   }

   private static final boolean J() {
      long ix = c ^ 47709653339017L;
      long i1 = ix ^ 37780626684478L;
      int jx = (int)((ix ^ 37780626684478L) >>> 32);
      int k = (int)((ix ^ 37780626684478L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);

      try {
         if (L.h(jx, (char)k, l) == ni.Items) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -4400971655480995661L, ix);
      }

      return false;
   }

   private static final boolean a() {
      long ix = c ^ 103633711072538L;
      long i1 = ix ^ 96177784403117L;
      int jx = (int)((ix ^ 96177784403117L) >>> 32);
      int k = (int)((ix ^ 96177784403117L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);

      try {
         if (L.h(jx, (char)k, l) == ni.Items) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 5512386967092305440L, ix);
      }

      return false;
   }

   private static final boolean C() {
      long ix = c ^ 84744672262072L;
      long i1 = ix ^ 74951746094607L;
      int jx = (int)((ix ^ 74951746094607L) >>> 32);
      int k = (int)((ix ^ 74951746094607L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);

      try {
         if (L.h(jx, (char)k, l) == ni.Items) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 9141742024466672770L, ix);
      }

      return false;
   }

   private static final Unit n(ga param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AntiVoid.txt]
   }

   static {
      long l1 = c ^ 96796081394472L;
      long i2 = l1 ^ 41507119434145L;
      long j2 = l1 ^ 94814843459868L;
      long k2 = l1 ^ 89483156698564L;
      long l2 = l1 ^ 137952317742997L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[38];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/AntiVoid/1.txt>";
      int k1 = 5490 /* encrypted table #0, raw/blobs/AntiVoid/0.txt */;
      char c0 = '(';
      int i3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i3, i3 + c0);
         int l3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (l3) {
               case 0:
                  astring[j1++] = s3;
                  if ((i3 += c0) >= k1) {
                     g = astring;
                     h = new String[38];
                     t = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[18];
                     int jx = 0;
                     String sx = "s\u0087\u001b\u00d1\t\u008c\u0017)>\u0011\u00ecL\u0081|\u00ab\u0094\u00ce\u00a4Nm\u009a\u00c13\u0085w\u00fa\u0092Z\u008fc\rq:\u00fcj\u009d@\u00c34\u00b7\u00cb9\u00f0\u00c6\u00d2\u0099\u000e\u00ebs\u00d8\u00b4pK\u00b6\u0083\u009b\u00b7\n:\u001e3\u00cb5\u00f2\u00fb\u00fc>\u00ff\u0084r\u00e3rQ\u0015*\u0086\u00e1\tw\u00f3\u0000fi&\u0014Kr`bv\u00b0z?\u00e6\u00d4k\u0000C\u00d3\u0007\u00c4\u00f3D\u00fa\u0095s\u00f3\u008ej\u0082:\u00d5%\u0010*\u00bb!$;'\u00ba\u00bc\b\u0093\b\u001a5w";
                     int k = "s\u0087\u001b\u00d1\t\u008c\u0017)>\u0011\u00ecL\u0081|\u00ab\u0094\u00ce\u00a4Nm\u009a\u00c13\u0085w\u00fa\u0092Z\u008fc\rq:\u00fcj\u009d@\u00c34\u00b7\u00cb9\u00f0\u00c6\u00d2\u0099\u000e\u00ebs\u00d8\u00b4pK\u00b6\u0083\u009b\u00b7\n:\u001e3\u00cb5\u00f2\u00fb\u00fc>\u00ff\u0084r\u00e3rQ\u0015*\u0086\u00e1\tw\u00f3\u0000fi&\u0014Kr`bv\u00b0z?\u00e6\u00d4k\u0000C\u00d3\u0007\u00c4\u00f3D\u00fa\u0095s\u00f3\u008ej\u0082:\u00d5%\u0010*\u00bb!$;'\u00ba\u00bc\b\u0093\b\u001a5w"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l3 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(l3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l3 = jx++;
                        long j3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j3;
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
                           long k3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l3] = k3;
                                 if (b0 >= k) {
                                    n = along;
                                    s = new Integer[18];
                                    KProperty[] akproperty = new KProperty[c<"s">(28189, 7338196897883447518L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       AntiVoid.class, b<"d">(30638, 9189931063614736652L ^ l1), b<"d">(27704, 3630461019367215761L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       AntiVoid.class, b<"d">(29657, 4082171077799218533L ^ l1), b<"d">(408, 668459055280127798L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       AntiVoid.class, b<"d">(24632, 6922374961694482048L ^ l1), b<"d">(5289, 2227924350906526235L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       AntiVoid.class, b<"d">(22743, 5334580911697536637L ^ l1), b<"d">(16713, 3690362988508889087L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       AntiVoid.class, b<"d">(21502, 6595035824861556037L ^ l1), b<"d">(30621, 5270268345383291182L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       AntiVoid.class, b<"d">(15159, 4807135057138894211L ^ l1), b<"d">(890, 6704508906686873028L ^ l1), 0
                                    );
                                    akproperty[c<"s">(172, 5145623884712480376L ^ l1)] = new PropertyReference1Impl(
                                       AntiVoid.class, b<"d">(23596, 1526632700407915139L ^ l1), b<"d">(14951, 4190589906667652312L ^ l1), 0
                                    );
                                    akproperty[c<"s">(29195, 5483578968172428485L ^ l1)] = new PropertyReference1Impl(
                                       AntiVoid.class, b<"d">(30264, 1310895320712120484L ^ l1), b<"d">(9877, 8230420692671223858L ^ l1), 0
                                    );
                                    akproperty[c<"s">(3512, 4104674658379432817L ^ l1)] = new PropertyReference1Impl(
                                       AntiVoid.class, b<"d">(16544, 9071006761538502169L ^ l1), b<"d">(29543, 5481887709616049626L ^ l1), 0
                                    );
                                    r = akproperty;
                                    L = new AntiVoid(l2);
                                    o = SettingFactory.P(
                                       L,
                                       b<"d">(6992, 1536154449811957232L ^ l1),
                                       ni.Rubberband,
                                       i2,
                                       null,
                                       null,
                                       c<"s">(24400, 7262965939513086364L ^ l1),
                                       null
                                    );
                                    y = SettingFactory.P(
                                       L, b<"d">(29963, 8677112645886577596L ^ l1), qi.Calc, i2, null, null, c<"s">(24400, 7262965939513086364L ^ l1), null
                                    );
                                    T = SettingFactory.i(
                                       L,
                                       j2,
                                       b<"d">(26335, 283631614273919099L ^ l1),
                                       c<"s">(7424, 7066528377198187464L ^ l1),
                                       new IntRange(2, c<"s">(30321, 5350800006454540467L ^ l1)),
                                       null,
                                       AntiVoid::n,
                                       c<"s">(30571, 3139889028840487340L ^ l1),
                                       null
                                    );
                                    j = SettingFactory.r(L, b<"d">(32567, 2516980478500700562L ^ l1), true, null, AntiVoid::c, 4, k2, null);
                                    w = SettingFactory.r(L, b<"d">(1222, 6901692035445914206L ^ l1), true, null, AntiVoid::A, 4, k2, null);
                                    d = SettingFactory.r(L, b<"d">(27389, 8775359204131837004L ^ l1), true, null, AntiVoid::U, 4, k2, null);
                                    V = SettingFactory.r(L, b<"d">(24943, 9160934657889247171L ^ l1), true, null, AntiVoid::J, 4, k2, null);
                                    p = SettingFactory.r(L, b<"d">(10920, 2378165421712004147L ^ l1), true, null, AntiVoid::a, 4, k2, null);
                                    P = SettingFactory.r(L, b<"d">(14707, 4023009128783923160L ^ l1), true, null, AntiVoid::C, 4, k2, null);
                                    e = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = k3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u00942\u00d3\u008e\u0084U\u00b4\u00c7\u00df5ww\bS\u0006P";
                                 k = "\u00942\u00d3\u008e\u0084U\u00b4\u00c7\u00df5ww\bS\u0006P".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l3 = jx++;
                           j3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i3 += c0) < k1) {
                     c0 = s1.charAt(i3);
                     continue label54;
                  }

                  s1 = "\u00ee\u00155\u008e\u00e0\u00f10\u0003\u00a6IN\u00ebZ\u00adj\u0001\u00c8\"\u001f\u0003S)\u009b\u00d7 9m`\u0088\u0018*,\u00ebJ\u00e4\u0094\u00d9\u00d9\u00e5\u000e\u008f\u00db\u000e;\u0005\u001fyC\u00b3\u00c1\u0001R\u001f\u00f6[%Q";
                  k1 = "\u00ee\u00155\u008e\u00e0\u00f10\u0003\u00a6IN\u00ebZ\u00adj\u0001\u00c8\"\u001f\u0003S)\u009b\u00d7 9m`\u0088\u0018*,\u00ebJ\u00e4\u0094\u00d9\u00d9\u00e5\u000e\u008f\u00db\u000e;\u0005\u001fyC\u00b3\u00c1\u0001R\u001f\u00f6[%Q"
                     .length();
                  c0 = 24;
                  i3 = -1;
            }

            s2 = s1.substring(++i3, i3 + c0);
            l3 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 9503;
      if (h[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])i.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/b7", exception);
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
         throw new RuntimeException("su/catlean/b7" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 21859;
      if (s[ix] == null) {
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
         Object[] aobject = (Object[])t.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               t.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/b7", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         s[ix] = k;
      }

      return s[ix];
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
         throw new RuntimeException("su/catlean/b7" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
