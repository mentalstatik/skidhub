package su.catlean.module.misc;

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
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.PostTasksProcessEvent;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.model.ii;
import su.catlean.module.Module;

public final class TabComplete extends Module {
   @NotNull
   public static final TabComplete S;
   static final KProperty[] Q;
   @NotNull
   private static final IntSetting c;
   @NotNull
   private static final EnumSetting Y;
   @NotNull
   private static final IntSetting B;
   @NotNull
   private static final ArrayDeque X;
   @NotNull
   private static final ii I;
   @NotNull
   private static final ii J;
   @NotNull
   private static final ii r;
   private static long v;
   private static int o;
   private static final long a = xf.a(4672733868515158100L, 9042694755782923697L, MethodHandles.lookup().lookupClass()).a(247835106003105L);
   private static final String[] d;
   private static final String[] e;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;
   private static final long n;

   private TabComplete(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 130011227344269L;
      super(b<"h">(19167, 1035852340760742557L ^ var1), SubCategories.K(), null, ix, 4, null);
   }

   private final int U(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 103788559780622L;
      return ((Number)c.p(this, ix, Q[0])).intValue();
   }

   private final tr t(short var1, int var2, char var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 20396809293039L;
      return (tr)Y.p(this, jx, Q[1]);
   }

   private final int a(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 37588181826976L;
      return ((Number)B.p(this, ix, Q[2])).intValue();
   }

   public final int J() {
      return o;
   }

   public final void H(int var1) {
      o = var1;
   }

   @Flow
   private final void N(PostTasksProcessEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/TabComplete.txt]
   }

   @Flow
   private final void f(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/TabComplete.txt]
   }

   static {
      long j2 = a ^ 29958741571640L;
      long k2 = j2 ^ 84529026440907L;
      long l2 = j2 ^ 69385709702774L;
      long i3 = j2 ^ 67426232030773L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k1 = 1; k1 < 8; k1++) {
         abyte4[k1] = (byte)(j2 << k1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[13];
      int l1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/TabComplete/1.txt>";
      int i2 = 1889 /* encrypted table #0, raw/blobs/TabComplete/0.txt */;
      char c0 = ' ';
      int j3 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++j3, j3 + c0);
         int j4 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte3).intern();
            switch (j4) {
               case 0:
                  astring[l1++] = s3;
                  if ((j3 += c0) >= i2) {
                     d = astring;
                     e = new String[13];
                     j = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int k = 1; k < 8; k++) {
                        abyte4[k] = (byte)(j2 << k * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[14];
                     int l = 0;
                     String s = "\u00bcV\u000f\u00a7s\u00f4\u00e6Z\u00d0\u000b\ts<\u00b7p'\u00d7\u0099\u00ece\u0086\u00e7z\u0017\u00ba\u00c0\u00ca\u0002B\u00d6\u00003\u00a2F\u0095\u00a4\u00f3\u0013U\u00a1*\u00a6\u00b1\u00b3`\u00b0l^\u00f2n\u00c3\u000e\u00a3\u0099\u00e1#\u0017\u00df{Z\u00ecE\u0001\u00a9\u00c2\u0006\u00aeX\u009f(\u00be\u00ce\u0019\u00c9\u00179\u00b3f$!\u000e\u0082\u0017\u0003\u0012\u0002\u00b5\u00b1\u0018\u00c9\u00a4\u00ecT\u0013\u00ec\u00b8";
                     int i1 = "\u00bcV\u000f\u00a7s\u00f4\u00e6Z\u00d0\u000b\ts<\u00b7p'\u00d7\u0099\u00ece\u0086\u00e7z\u0017\u00ba\u00c0\u00ca\u0002B\u00d6\u00003\u00a2F\u0095\u00a4\u00f3\u0013U\u00a1*\u00a6\u00b1\u00b3`\u00b0l^\u00f2n\u00c3\u000e\u00a3\u0099\u00e1#\u0017\u00df{Z\u00ecE\u0001\u00a9\u00c2\u0006\u00aeX\u009f(\u00be\u00ce\u0019\u00c9\u00179\u00b3f$!\u000e\u0082\u0017\u0003\u0012\u0002\u00b5\u00b1\u0018\u00c9\u00a4\u00ecT\u0013\u00ec\u00b8"
                        .length();
                     byte b0 = 0;

                     label46:
                     while (true) {
                        j4 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(j4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        j4 = l++;
                        long k3 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long j1 = k3;
                           byte[] abyte2 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(j1 >>> 56),
                                 (byte)(j1 >>> 48),
                                 (byte)(j1 >>> 40),
                                 (byte)(j1 >>> 32),
                                 (byte)(j1 >>> 24),
                                 (byte)(j1 >>> 16),
                                 (byte)(j1 >>> 8),
                                 (byte)j1
                              }
                           );
                           long i4 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along1[j4] = i4;
                                 if (b0 >= i1) {
                                    h = along;
                                    i = new Integer[14];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte4[ix] = (byte)(j2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long jx = 7684672032096982690L;
                                    byte[] abyte = cipher.doFinal(
                                       new byte[]{
                                          (byte)(jx >>> 56),
                                          (byte)(jx >>> 48),
                                          (byte)(jx >>> 40),
                                          (byte)(jx >>> 32),
                                          (byte)(jx >>> 24),
                                          (byte)(jx >>> 16),
                                          (byte)(jx >>> 8),
                                          (byte)jx
                                       }
                                    );
                                    long l3 = (abyte[0] & 255L) << 56
                                       | (abyte[1] & 255L) << 48
                                       | (abyte[2] & 255L) << 40
                                       | (abyte[3] & 255L) << 32
                                       | (abyte[4] & 255L) << 24
                                       | (abyte[5] & 255L) << 16
                                       | (abyte[6] & 255L) << 8
                                       | abyte[7] & 255L;
                                    byte b2 = -1;
                                    n = l3;
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          TabComplete.class, b<"h">(11050, 5929545852335016354L ^ j2), b<"h">(18719, 3778815431743318932L ^ j2), 0
                                       ),
                                       new PropertyReference1Impl(
                                          TabComplete.class, b<"h">(14912, 1308776682650327237L ^ j2), b<"h">(20709, 1173035786993316451L ^ j2), 0
                                       ),
                                       new PropertyReference1Impl(
                                          TabComplete.class, b<"h">(25551, 415550475210948929L ^ j2), b<"h">(28500, 1023201885982232029L ^ j2), 0
                                       )
                                    };
                                    Q = akproperty;
                                    S = new TabComplete(i3);
                                    c = SettingFactory.i(
                                       S,
                                       l2,
                                       b<"h">(27381, 4471989778197448817L ^ j2),
                                       c<"n">(8523, 2145088253090779424L ^ j2),
                                       new IntRange(0, c<"n">(4401, 2542231806909833558L ^ j2)),
                                       null,
                                       null,
                                       c<"n">(28163, 3960871719551049317L ^ j2),
                                       null
                                    );
                                    Y = SettingFactory.P(
                                       S, b<"h">(23966, 578359960754896669L ^ j2), tr.CHAT, k2, null, null, c<"n">(11431, 3325118667974302918L ^ j2), null
                                    );
                                    B = SettingFactory.i(
                                       S,
                                       l2,
                                       b<"h">(17571, 4972113530643064361L ^ j2),
                                       c<"n">(24070, 9146949365974838895L ^ j2),
                                       new IntRange(0, c<"n">(20836, 2120787187152396554L ^ j2)),
                                       null,
                                       null,
                                       c<"n">(20806, 6237153851413504300L ^ j2),
                                       null
                                    );
                                    X = new ArrayDeque(c<"n">(20402, 968478478710063070L ^ j2));
                                    I = new ii();
                                    J = new ii();
                                    r = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j4] = i4;
                                 if (b0 < i1) {
                                    continue label46;
                                 }

                                 s = "\u00dd\u00aa\u00b4\u00b5\u00a7gM~G\u00b9\u00e182h\u0090\u0012";
                                 i1 = "\u00dd\u00aa\u00b4\u00b5\u00a7gM~G\u00b9\u00e182h\u0090\u0012".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte1 = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j4 = l++;
                           k3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           b3 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[l1++] = s3;
                  if ((j3 += c0) < i2) {
                     c0 = s1.charAt(j3);
                     continue label64;
                  }

                  s1 = "\u0015\u00b1\u00df\u00aa\u0089?\u0099\fj\u00bc\u00ecDTp\u0086W\u00c1\u00b4\u0082\fX\u001bv\u00cd-\u00faL\u0084r\u00854\nY\u00f4\u0090\u0082\u00a1\u000eF\u00ad zH\u0001\u009f^!\u00b2\u00e8*\u0014\u00ee+\u00a03\u008f+\u00a7lM\u0085\u00f5\u00ef\u00bcE(F,\u009c\u007f\u00db\u00e6\u00cc";
                  i2 = "\u0015\u00b1\u00df\u00aa\u0089?\u0099\fj\u00bc\u00ecDTp\u0086W\u00c1\u00b4\u0082\fX\u001bv\u00cd-\u00faL\u0084r\u00854\nY\u00f4\u0090\u0082\u00a1\u000eF\u00ad zH\u0001\u009f^!\u00b2\u00e8*\u0014\u00ee+\u00a03\u008f+\u00a7lM\u0085\u00f5\u00ef\u00bcE(F,\u009c\u007f\u00db\u00e6\u00cc"
                     .length();
                  c0 = '(';
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
            j4 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 11855;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/a6", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[ix].getBytes("ISO-8859-1");
         e[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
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
         throw new RuntimeException("su/catlean/a6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 15521;
      if (i[ix] == null) {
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
         long jx = h[ix];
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
            throw new RuntimeException("su/catlean/a6", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         i[ix] = k;
      }

      return i[ix];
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
         throw new RuntimeException("su/catlean/a6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
