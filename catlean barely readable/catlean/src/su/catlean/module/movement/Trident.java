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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.TridentUseEvent;
import su.catlean.event.events.player.TridentWeatherEvent;
import su.catlean.module.Module;

public final class Trident extends Module {
   @NotNull
   public static final Trident Q;
   static final KProperty[] r;
   @NotNull
   private static final EnumSetting n;
   @NotNull
   private static final FloatSetting Z;
   @NotNull
   private static final IntSetting t;
   @NotNull
   private static final BoolSetting T;
   private static final long a = xf.a(-800166559370272301L, 1082525823257457246L, MethodHandles.lookup().lookupClass()).a(75198059805029L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private Trident(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 48528158071668L;
      super(b<"i">(20959, 51155914279097245L ^ var1), SubCategories.k(), null, ix, 4, null);
   }

   private final v7 C(int var1, int var2) {
      long ix = ((long)var1 << 32 | (long)var2 << 32 >>> 32) ^ a;
      long j = ix ^ 53994001779863L;
      return (v7)n.p(this, j, r[0]);
   }

   private final float J(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 79884035706989L;
      return ((Number)Z.p(this, ix, r[1])).floatValue();
   }

   public final int R(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Trident.txt]
   }

   private final boolean n(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 3540964438373L;
      return (Boolean)T.p(this, ix, r[3]);
   }

   @Flow
   public final void Z(@NotNull TridentUseEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Trident.txt]
   }

   @Flow
   public final void u(@NotNull TridentWeatherEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Trident.txt]
   }

   static {
      long l1 = a ^ 134405398525329L;
      long i2 = l1 ^ 96932983431746L;
      long j2 = l1 ^ 6924698340709L;
      long k2 = l1 ^ 50116688843870L;
      long l2 = l1 ^ 48185574109951L;
      long i3 = l1 ^ 48974217338407L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[13];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/Trident/1.txt>";
      int k1 = 1416 /* encrypted table #0, raw/blobs/Trident/0.txt */;
      char c0 = '8';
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
                     c = astring;
                     d = new String[13];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[7];
                     int j = 0;
                     String s = "6Q\u00d1i\u00a6\u0017\u009aPd\u0005\u009f\u0091\u0015\u001c\u00e0\u008b\u00e4-\u0096\u00ce\u000f\u009828\u008bwt\u0084\u00dbY\u00e3\f\u00b2\r\u0096\u00c7\u00b6\u00bb\u00f3\u001f";
                     int k = "6Q\u00d1i\u00a6\u0017\u009aPd\u0005\u009f\u0091\u0015\u001c\u00e0\u008b\u00e4-\u0096\u00ce\u000f\u009828\u008bwt\u0084\u00dbY\u00e3\f\u00b2\r\u0096\u00c7\u00b6\u00bb\u00f3\u001f"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        i4 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(i4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i4 = j++;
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
                                    g = along;
                                    h = new Integer[7];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          Trident.class, b<"i">(19215, 6582754616517198325L ^ l1), b<"i">(30837, 4574712180813345422L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          Trident.class, b<"i">(22605, 4905441274636374717L ^ l1), b<"i">(27381, 8853346841323118592L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          Trident.class, b<"i">(3002, 7143418071619158342L ^ l1), b<"i">(15566, 3469902119467316791L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          Trident.class, b<"i">(5533, 4964962911065988962L ^ l1), b<"i">(11540, 6059614944020719591L ^ l1), 0
                                       )
                                    };
                                    r = akproperty;
                                    Q = new Trident(j2);
                                    n = SettingFactory.P(
                                       Q, b<"i">(19964, 2932573453913982722L ^ l1), v7.Motion, i2, null, null, c<"s">(17125, 8956485048927757114L ^ l1), null
                                    );
                                    Z = SettingFactory.H(
                                       Q,
                                       b<"i">(32160, 6759930784718632792L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(0.1F, 20.0F),
                                       null,
                                       null,
                                       c<"s">(21579, 1186009910542874005L ^ l1),
                                       null,
                                       k2
                                    );
                                    t = SettingFactory.i(
                                       Q,
                                       l2,
                                       b<"i">(7828, 5449855252674597989L ^ l1),
                                       c<"s">(31133, 8849564598006618183L ^ l1),
                                       new IntRange(0, c<"s">(705, 3734634026438714140L ^ l1)),
                                       null,
                                       null,
                                       c<"s">(9387, 7164623049975350643L ^ l1),
                                       null
                                    );
                                    T = SettingFactory.r(Q, b<"i">(29307, 4895288295090468998L ^ l1), true, null, null, c<"s">(24441, 438356131882122914L ^ l1), i3, null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = l3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "3\u0084L\t\u00f0\u001e@\u009b\u00fd\u0098\u0085.}@\u000e\u00ca";
                                 k = "3\u0084L\t\u00f0\u001e@\u009b\u00fd\u0098\u0085.}@\u000e\u00ca".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i4 = j++;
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

                  s1 = "4\u0081g\u00cbx\u0083Vj\u00fd\u00fd\u001b^\u00c7\u00e8\u00aa[\u00efbQ<\u00d7\u008a\u00ed ^\u0090\u000ef\u00c9+A\u001b\u0018uH\u00bf\u00f7n\u0092\u00b0\u00f4\u00d1\u00e3\u00a0\u00b4w \u00bb-\u00d3\u00a4\u0011\u00a9\u00a2\u00b5\u00a2\u00ed";
                  k1 = "4\u0081g\u00cbx\u0083Vj\u00fd\u00fd\u001b^\u00c7\u00e8\u00aa[\u00efbQ<\u00d7\u008a\u00ed ^\u0090\u000ef\u00c9+A\u001b\u0018uH\u00bf\u00f7n\u0092\u00b0\u00f4\u00d1\u00e3\u00a0\u00b4w \u00bb-\u00d3\u00a4\u0011\u00a9\u00a2\u00b5\u00a2\u00ed"
                     .length();
                  c0 = ' ';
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
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 31421;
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
            throw new RuntimeException("su/catlean/by", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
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
      long j = (Long)var3[1];
      String s = b(ix, j);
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
         throw new RuntimeException("su/catlean/by" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 20890;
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
         long j = g[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])i.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/by", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = c(ix, j);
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
         throw new RuntimeException("su/catlean/by" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
