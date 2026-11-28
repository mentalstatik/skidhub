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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class RotationAim extends Module {
   @NotNull
   public static final RotationAim w;
   static final KProperty[] O;
   @NotNull
   private static final EnumSetting P;
   @NotNull
   private static final EnumSetting c;
   @NotNull
   private static final IntSetting V;
   @NotNull
   private static final IntSetting C;
   @NotNull
   private static final FloatSetting B;
   @NotNull
   private static final FloatSetting N;
   @NotNull
   private static final FloatSetting Z;
   @NotNull
   private static final BoolSetting a;
   private static float I;
   private static float M;
   private static float r;
   private static float U;
   private static final long d = xf.a(-4265311025570924982L, -67225171549479312L, MethodHandles.lookup().lookupClass()).a(268925011913858L);
   private static final String[] e;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map n;

   private RotationAim(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 40028600289055L;
      super(b<"w">(862, 1290269998008506314L ^ var1), SubCategories.H(), null, ix, 4, null);
   }

   private final c3 m(char var1, long var2) {
      long ix = ((long)var1 << 48 | var2 << 16 >>> 16) ^ d;
      long jx = ix ^ 39871407567866L;
      return (c3)P.p(this, jx, O[0]);
   }

   private final c3 I(int var1, int var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 28405226797902L;
      return (c3)c.p(this, jx, O[1]);
   }

   private final int f(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 72244418955089L;
      return ((Number)V.p(this, ix, O[2])).intValue();
   }

   private final void Z(long var1, int var3) {
      var1 = d ^ var1;
      long ix = var1 ^ 105934146230151L;
      V.E(this, ix, O[2], var3);
   }

   private final int v(short var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 65936500457159L;
      return ((Number)C.p(this, jx, O[3])).intValue();
   }

   private final void m(int var1, long var2) {
      var2 = d ^ var2;
      long ix = var2 ^ 69104034415953L;
      C.E(this, ix, O[3], var1);
   }

   private final float c(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 47927148458189L;
      return ((Number)B.p(this, ix, O[4])).floatValue();
   }

   private final void Z(long var1, float var3) {
      var1 = d ^ var1;
      long ix = var1 ^ 13038063094774L;
      B.E(this, ix, O[4], var3);
   }

   private final float k(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 128725671565801L;
      return ((Number)N.p(this, ix, O[5])).floatValue();
   }

   private final void X(int var1, float var2, int var3, char var4) {
      long ix = ((long)var1 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ d;
      long jx = ix ^ 25570614250734L;
      N.E(this, jx, O[5], var2);
   }

   private final float Y(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 19165209813381L;
      return ((Number)Z.p(this, ix, O[c<"o">(5898, 5696864681044657460L ^ var1)])).floatValue();
   }

   private final void v(float var1, byte var2, int var3, int var4) {
      long ix = ((long)var2 << 56 | (long)var3 << 32 >>> 8 | (long)var4 << 40 >>> 40) ^ d;
      long jx = ix ^ 140067790935449L;
      Z.E(this, jx, O[c<"o">(4616, 3561623633044320685L ^ ix)], var1);
   }

   private final boolean U(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 62304300702563L;
      return (Boolean)a.p(this, ix, O[c<"o">(17125, 4432592520152148540L ^ var1)]);
   }

   @Flow(
      priority = 10
   )
   private final void b(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/RotationAim.txt]
   }

   static {
      long l1 = d ^ 23026596811712L;
      long i2 = l1 ^ 106401425258335L;
      long j2 = l1 ^ 105399255620108L;
      long k2 = l1 ^ 48549257317041L;
      long l2 = l1 ^ 46593522019344L;
      long i3 = l1 ^ 47821909157481L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[25];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/RotationAim/1.txt>";
      int k1 = 2968 /* encrypted table #0, raw/blobs/RotationAim/0.txt */;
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
                     e = astring;
                     g = new String[25];
                     n = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[12];
                     int jx = 0;
                     String s = "s\u0097\u0001\u00d5\u0006])o!\u00ebo\u00d9\u00f4b\u00b1\u00a1i\u00d1\u000f\u00eb\u0003\u00b1,\u00c3\u00ea\u0007L\u008a]t3\u00d8F\u00b8\u00b9\u00a0\u001d\u00f4\u001c\u00d2/\u00d1\u000f*R\u008c\u00d5\u00ean\u00e9\u0015\u0011&TzB>\u00e7\u0089\u0094\u00e6J\u00f5\u00947Jy\u009a\u0080/\u00be~\u00f5\u00fcA<F\u0014\u0092\u00a0";
                     int k = "s\u0097\u0001\u00d5\u0006])o!\u00ebo\u00d9\u00f4b\u00b1\u00a1i\u00d1\u000f\u00eb\u0003\u00b1,\u00c3\u00ea\u0007L\u008a]t3\u00d8F\u00b8\u00b9\u00a0\u001d\u00f4\u001c\u00d2/\u00d1\u000f*R\u008c\u00d5\u00ean\u00e9\u0015\u0011&TzB>\u00e7\u0089\u0094\u00e6J\u00f5\u00947Jy\u009a\u0080/\u00be~\u00f5\u00fcA<F\u0014\u0092\u00a0"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        i4 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(i4, b0).getBytes("ISO-8859-1");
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
                                    i = along;
                                    j = new Integer[12];
                                    KProperty[] akproperty = new KProperty[c<"o">(7627, 120032973921466258L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       RotationAim.class, b<"w">(20456, 2956536938737907686L ^ l1), b<"w">(13497, 8094300198031379627L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       RotationAim.class, b<"w">(20723, 7579546813111609594L ^ l1), b<"w">(7749, 5427042523924751942L ^ l1), 0
                                    );
                                    akproperty[2] = new MutablePropertyReference1Impl(
                                       RotationAim.class, b<"w">(20096, 8781036987562473095L ^ l1), b<"w">(9878, 4433602932517527184L ^ l1), 0
                                    );
                                    akproperty[3] = new MutablePropertyReference1Impl(
                                       RotationAim.class, b<"w">(25694, 8951504080616430670L ^ l1), b<"w">(2475, 6184571025615122848L ^ l1), 0
                                    );
                                    akproperty[4] = new MutablePropertyReference1Impl(
                                       RotationAim.class, b<"w">(22587, 9118061798567288881L ^ l1), b<"w">(19062, 4151256477972345470L ^ l1), 0
                                    );
                                    akproperty[5] = new MutablePropertyReference1Impl(
                                       RotationAim.class, b<"w">(17735, 3392759272757738819L ^ l1), b<"w">(2897, 7656002910462735172L ^ l1), 0
                                    );
                                    akproperty[c<"o">(5898, 5696874529845722463L ^ l1)] = new MutablePropertyReference1Impl(
                                       RotationAim.class, b<"w">(12892, 7228775182328515153L ^ l1), b<"w">(533, 8398405599422544409L ^ l1), 0
                                    );
                                    akproperty[c<"o">(28992, 414160778815527704L ^ l1)] = new PropertyReference1Impl(
                                       RotationAim.class, b<"w">(2408, 251916117476274538L ^ l1), b<"w">(3253, 7321078695475737762L ^ l1), 0
                                    );
                                    O = akproperty;
                                    w = new RotationAim(i2);
                                    P = SettingFactory.P(
                                       w, b<"w">(21614, 2639217351947431032L ^ l1), c3.OFF, j2, null, null, c<"o">(14473, 4231870801999696598L ^ l1), null
                                    );
                                    c = SettingFactory.P(
                                       w, b<"w">(17676, 2504971504908123413L ^ l1), c3.OFF, j2, null, null, c<"o">(14473, 4231870801999696598L ^ l1), null
                                    );
                                    V = SettingFactory.i(
                                       w,
                                       k2,
                                       b<"w">(18646, 5035229898960842951L ^ l1),
                                       1,
                                       new IntRange(1, c<"o">(3460, 1830108320253781970L ^ l1)),
                                       null,
                                       null,
                                       c<"o">(28246, 2343681552138978316L ^ l1),
                                       null
                                    );
                                    C = SettingFactory.i(
                                       w,
                                       k2,
                                       b<"w">(5175, 8726458058316966947L ^ l1),
                                       1,
                                       new IntRange(1, c<"o">(9578, 4814678254715408177L ^ l1)),
                                       null,
                                       null,
                                       c<"o">(30818, 2014153805221483071L ^ l1),
                                       null
                                    );
                                    B = SettingFactory.H(
                                       w,
                                       b<"w">(30532, 4931640862465986372L ^ l1),
                                       60.0F,
                                       RangesKt.rangeTo(-360.0F, 360.0F),
                                       null,
                                       null,
                                       c<"o">(30818, 2014153805221483071L ^ l1),
                                       null,
                                       l2
                                    );
                                    N = SettingFactory.H(
                                       w,
                                       b<"w">(20924, 5963978534735784371L ^ l1),
                                       10.0F,
                                       RangesKt.rangeTo(-90.0F, 90.0F),
                                       null,
                                       null,
                                       c<"o">(30818, 2014153805221483071L ^ l1),
                                       null,
                                       l2
                                    );
                                    Z = SettingFactory.H(
                                       w,
                                       b<"w">(7432, 2516260378399171867L ^ l1),
                                       0.0F,
                                       RangesKt.rangeTo(-180.0F, 180.0F),
                                       null,
                                       null,
                                       c<"o">(30818, 2014153805221483071L ^ l1),
                                       null,
                                       l2
                                    );
                                    a = SettingFactory.r(w, b<"w">(26231, 7369422982129655410L ^ l1), true, null, null, c<"o">(14473, 4231870801999696598L ^ l1), i3, null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = l3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u008fH&%\t\u008d\u00ae\u008b.\u008f\u00db\u00e2\u00e6\u009fb(";
                                 k = "\u008fH&%\t\u008d\u00ae\u008b.\u008f\u00db\u00e2\u00e6\u009fb(".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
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

                  s1 = "\u00e2a\b'\u000eK\u0082r\u00ad!5-\u00e7\u00d2\u0082{\u0010\u00da\u009f{Y\u00e5\u001b\u000f\\\u00cb^i\u00f4\u00f3<\u0016\u00cd";
                  k1 = "\u00e2a\b'\u000eK\u0082r\u00ad!5-\u00e7\u00d2\u0082{\u0010\u00da\u009f{Y\u00e5\u001b\u000f\\\u00cb^i\u00f4\u00f3<\u0016\u00cd".length();
                  c0 = 16;
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
            i4 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 28683;
      if (g[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])h.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ad", exception);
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
         g[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[ix];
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
         throw new RuntimeException("su/catlean/ad" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 8790;
      if (j[ix] == null) {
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
         long jx = i[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])n.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ad", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         j[ix] = k;
      }

      return j[ix];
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
         throw new RuntimeException("su/catlean/ad" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
