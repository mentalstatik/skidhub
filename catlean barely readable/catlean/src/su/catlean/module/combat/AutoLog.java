package su.catlean.module.combat;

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
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.ii;
import su.catlean.module.Module;

public final class AutoLog extends Module {
   @NotNull
   public static final AutoLog X;
   static final KProperty[] Z;
   @NotNull
   private static final BoolSetting Q;
   @NotNull
   private static final BoolSetting u;
   @NotNull
   private static final BoolSetting N;
   @NotNull
   private static final BoolSetting G;
   @NotNull
   private static final IntSetting i;
   @NotNull
   private static final FloatSetting U;
   @NotNull
   private static final EnumSetting J;
   @NotNull
   private static final StringSetting q;
   @NotNull
   private static final IntSetting p;
   @NotNull
   private static final ii t;
   private static final long a = xf.a(5654016352455832260L, 5769540966174920629L, MethodHandles.lookup().lookupClass()).a(203226284363921L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map j;

   private AutoLog(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 23071313585556L;
      super(b<"r">(10002, 6098133829862233412L ^ var1), SubCategories.K(), null, ix, 4, null);
   }

   private final boolean O(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 133774298210605L;
      return (Boolean)Q.p(this, ix, Z[0]);
   }

   private final boolean m(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 134461767700630L;
      return (Boolean)u.p(this, ix, Z[1]);
   }

   private final boolean r(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 18511837153814L;
      return (Boolean)N.p(this, ix, Z[2]);
   }

   private final boolean J(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 18992884254877L;
      return (Boolean)G.p(this, ix, Z[3]);
   }

   private final int b(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 50622771595855L;
      return ((Number)i.p(this, ix, Z[4])).intValue();
   }

   private final float n(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 122448720750993L;
      return ((Number)U.p(this, ix, Z[5])).floatValue();
   }

   private final ql M(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 25103673037138L;
      return (ql)J.p(this, ix, Z[c<"n">(5935, 7209020955880577656L ^ var1)]);
   }

   private final String G(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 4807193696297L;
      return (String)q.p(this, ix, Z[c<"n">(14595, 4381455157055847720L ^ var1)]);
   }

   private final void B(int var1, char var2, String var3, char var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      long jx = ix ^ 37899930205184L;
      q.E(this, jx, Z[c<"n">(2017, 3640864448807002729L ^ ix)], var3);
   }

   private final int A(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 11342255672747L;
      return ((Number)p.p(this, ix, Z[c<"n">(2318, 4140513531150407855L ^ var1)])).intValue();
   }

   @Flow
   private final void U(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoLog.txt]
   }

   private final void m(String param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoLog.txt]
   }

   private static final boolean v() {
      long ix = a ^ 38761605064694L;
      long jx = ix ^ 129375062195855L;
      return X.J(jx);
   }

   private static final boolean x() {
      long ix = a ^ 64639440012516L;
      long jx = ix ^ 120605577060118L;
      return X.r(jx);
   }

   private static final boolean d() {
      long ix = a ^ 87571741208592L;
      long jx = ix ^ 33935546871974L;

      try {
         if (X.M(jx) == ql.Command) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 2908624883565914267L, ix);
      }

      return false;
   }

   private static final boolean L() {
      long ix = a ^ 132825231699735L;
      long jx = ix ^ 45859889819553L;

      try {
         if (X.M(jx) != ql.None) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 8600386014332630940L, ix);
      }

      return false;
   }

   static {
      long l1 = a ^ 111500062252471L;
      long i2 = l1 ^ 95384846456510L;
      long j2 = l1 ^ 40937211266563L;
      long k2 = l1 ^ 39018847215778L;
      long l2 = l1 ^ 37807678253787L;
      long i3 = l1 ^ 37109479054243L;
      long i5 = l1 ^ 137636299215654L;
      int j3 = (int)((l1 ^ 137636299215654L) >>> 48);
      int k3 = (int)((l1 ^ 137636299215654L) << 16 >>> 32);
      int l3 = (int)(i5 << 48 >>> 48);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[35];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/AutoLog/1.txt>";
      int k1 = 3532 /* encrypted table #0, raw/blobs/AutoLog/0.txt */;
      char c0 = 16;
      int i4 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i4, i4 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((i4 += c0) >= k1) {
                     c = astring;
                     d = new String[35];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[14];
                     int jx = 0;
                     String s = "(\\#\u00bd8\u001b{\u0011\u009c\u00f2\u00eb7E\u0003X\u0090@X\u0087}\u00ebw7\r\u00d9\u00fc\u00b4\u00e8\u00bbX\u00db\u0013 lk%\u00f2$\u00a9a\u00e0\u00e6\u009fIW\u00db\u0085\u0084$\u00df\u00b6\u00caNG$O\u00d17Q\u00d6\u001f\u0012\u00c0\u00d8\u00a3\u007f1\u00ea\u00a4\u0012T\u00c9\u0094\u00e7\u0086o\u00aa\u0012;;:\u0013\u00d1\u00ad\u00da\u001b_\u008f\u00e9\u00e5*\u00dc\u0082X\u0084D";
                     int k = "(\\#\u00bd8\u001b{\u0011\u009c\u00f2\u00eb7E\u0003X\u0090@X\u0087}\u00ebw7\r\u00d9\u00fc\u00b4\u00e8\u00bbX\u00db\u0013 lk%\u00f2$\u00a9a\u00e0\u00e6\u009fIW\u00db\u0085\u0084$\u00df\u00b6\u00caNG$O\u00d17Q\u00d6\u001f\u0012\u00c0\u00d8\u00a3\u007f1\u00ea\u00a4\u0012T\u00c9\u0094\u00e7\u0086o\u00aa\u0012;;:\u0013\u00d1\u00ad\u00da\u001b_\u008f\u00e9\u00e5*\u00dc\u0082X\u0084D"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int j4 = jx++;
                        long k4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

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
                           switch (b4) {
                              case 0:
                                 along1[j4] = l4;
                                 if (b0 >= k) {
                                    g = along;
                                    h = new Integer[14];
                                    KProperty[] akproperty = new KProperty[c<"n">(11753, 674404925831046330L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       AutoLog.class, b<"r">(5064, 2493086222081221382L ^ l1), b<"r">(27407, 7458572011096742856L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       AutoLog.class, b<"r">(2785, 3720405199957490230L ^ l1), b<"r">(22469, 4997931314503952158L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       AutoLog.class, b<"r">(6578, 5173396186598304109L ^ l1), b<"r">(2801, 4463515238575569465L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       AutoLog.class, b<"r">(18248, 7387465800112093061L ^ l1), b<"r">(5576, 7106615690193429780L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       AutoLog.class, b<"r">(1459, 4408746260102804810L ^ l1), b<"r">(8910, 7784860062223454740L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       AutoLog.class, b<"r">(6665, 9199420532914219721L ^ l1), b<"r">(7442, 5648591963624041924L ^ l1), 0
                                    );
                                    akproperty[c<"n">(30812, 2172125327579263233L ^ l1)] = new PropertyReference1Impl(
                                       AutoLog.class, b<"r">(6255, 2755484393215518908L ^ l1), b<"r">(24849, 4878160637238809040L ^ l1), 0
                                    );
                                    akproperty[c<"n">(14595, 4381469588481110109L ^ l1)] = new MutablePropertyReference1Impl(
                                       AutoLog.class, b<"r">(7447, 1121544422757133778L ^ l1), b<"r">(9428, 2974158523011093513L ^ l1), 0
                                    );
                                    akproperty[c<"n">(12796, 1732934795378981036L ^ l1)] = new PropertyReference1Impl(
                                       AutoLog.class, b<"r">(25335, 8850182580078088743L ^ l1), b<"r">(27209, 7730852130728483462L ^ l1), 0
                                    );
                                    Z = akproperty;
                                    X = new AutoLog(i3);
                                    Q = SettingFactory.r(X, b<"r">(17712, 5759934608017634760L ^ l1), true, null, null, c<"n">(22431, 1157594748308332234L ^ l1), l2, null);
                                    u = SettingFactory.r(X, b<"r">(15377, 2952687460907896023L ^ l1), true, null, null, c<"n">(24471, 837570557424277195L ^ l1), l2, null);
                                    N = SettingFactory.r(X, b<"r">(21190, 5032050928852509203L ^ l1), false, null, null, c<"n">(24471, 837570557424277195L ^ l1), l2, null);
                                    G = SettingFactory.r(X, b<"r">(18248, 7387465800112093061L ^ l1), false, null, null, c<"n">(24471, 837570557424277195L ^ l1), l2, null);
                                    i = SettingFactory.i(
                                       X,
                                       j2,
                                       b<"r">(28022, 8845467510125698484L ^ l1),
                                       2,
                                       new IntRange(0, c<"n">(6084, 3765649337514516123L ^ l1)),
                                       null,
                                       AutoLog::v,
                                       c<"n">(2318, 4140519108769562712L ^ l1),
                                       null
                                    );
                                    U = SettingFactory.H(
                                       X,
                                       b<"r">(1376, 2605355794561332649L ^ l1),
                                       8.0F,
                                       RangesKt.rangeTo(1.0F, 20.0F),
                                       null,
                                       AutoLog::x,
                                       c<"n">(2318, 4140519108769562712L ^ l1),
                                       null,
                                       k2
                                    );
                                    J = SettingFactory.P(
                                       X, b<"r">(28028, 3477860805159329198L ^ l1), ql.Leave, i2, null, null, c<"n">(24471, 837570557424277195L ^ l1), null
                                    );
                                    q = SettingFactory.r(
                                       X,
                                       (char)j3,
                                       b<"r">(19519, 6491339324717776117L ^ l1),
                                       b<"r">(10064, 7075497032368183172L ^ l1),
                                       k3,
                                       null,
                                       AutoLog::d,
                                       4,
                                       null,
                                       (short)l3
                                    );
                                    p = SettingFactory.i(
                                       X,
                                       j2,
                                       b<"r">(1727, 2937266578685523579L ^ l1),
                                       c<"n">(28879, 7351211600748165534L ^ l1),
                                       new IntRange(4, c<"n">(26431, 2826638299780296299L ^ l1)),
                                       null,
                                       AutoLog::L,
                                       c<"n">(2318, 4140519108769562712L ^ l1),
                                       null
                                    );
                                    t = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j4] = l4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00ce.@Q\u00ca\u00ae\u00b4|H\u0012\u0098\u00be\u00ca\u0000m\u00cb";
                                 k = "\u00ce.@Q\u00ca\u00ae\u00b4|H\u0012\u0098\u00be\u00ca\u0000m\u00cb".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j4 = jx++;
                           k4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i4);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i4 += c0) < k1) {
                     c0 = s1.charAt(i4);
                     continue label54;
                  }

                  s1 = "h\u00e26\u000e[\u0098\u00e5\u009b0\u00a1\u008d\u00a4Q\u001b\u00f1\u00bc\u00e3IW\u00d6\u00f1\u00cck\u0007 \u00e0\u00fdN;qsw5Z\u00ee\u000e\u0011\u00c9\u00f8\u00b8\u00a2s\u00d8\nEu5\u00c3\u0013\u008a\u00db\u00b1\u00dd\u00b9\u001f\u0014\u0010";
                  k1 = "h\u00e26\u000e[\u0098\u00e5\u009b0\u00a1\u008d\u00a4Q\u001b\u00f1\u00bc\u00e3IW\u00d6\u00f1\u00cck\u0007 \u00e0\u00fdN;qsw5Z\u00ee\u000e\u0011\u00c9\u00f8\u00b8\u00a2s\u00d8\nEu5\u00c3\u0013\u008a\u00db\u00b1\u00dd\u00b9\u001f\u0014\u0010"
                     .length();
                  c0 = 24;
                  i4 = -1;
            }

            s2 = s1.substring(++i4, i4 + c0);
            b1 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 29792;
      if (d[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/a4", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[ix].getBytes("ISO-8859-1");
         d[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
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
         throw new RuntimeException("su/catlean/a4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 19948;
      if (h[ix] == null) {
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
         long jx = g[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])j.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/a4", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/a4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
