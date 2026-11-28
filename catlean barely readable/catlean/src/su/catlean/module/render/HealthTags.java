package su.catlean.module.render;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class HealthTags extends Module {
   @NotNull
   public static final HealthTags D;
   static final KProperty[] n;
   @NotNull
   private static final ColorSetting G;
   @NotNull
   private static final ColorSetting U;
   @NotNull
   private static final FloatSetting R;
   @NotNull
   private static final IntSetting X;
   @NotNull
   private static final HashMap F;
   @NotNull
   private static final ArrayList M;
   @NotNull
   private static final DecimalFormat i;
   private static final long a = xf.a(-832577525937259441L, 2788204587171983208L, MethodHandles.lookup().lookupClass()).a(17364777455325L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map j;

   private HealthTags(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 126178215826373L;
      super(b<"e">(24030, 6944098786668483012L ^ var1), SubCategories.M(), null, ix, 4, null);
   }

   private final Color n(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 120138130743519L;
      return (Color)G.p(this, ix, n[0]);
   }

   private final Color r(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 25237146205714L;
      return (Color)U.p(this, ix, n[1]);
   }

   private final float R(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 14094087942589L;
      return ((Number)R.p(this, ix, n[2])).floatValue();
   }

   private final int U(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 66188106165169L;
      return ((Number)X.p(this, ix, n[3])).intValue();
   }

   @NotNull
   public final DecimalFormat C() {
      return i;
   }

   @Override
   public void D(int var1, int var2) {
      M.clear();
      F.clear();
   }

   @Flow
   private final void F(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HealthTags.txt]
   }

   @Flow
   private final void T(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HealthTags.txt]
   }

   private static final boolean z(ge param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HealthTags.txt]
   }

   private static final boolean W(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long l1 = a ^ 16273841310892L;
      long i2 = l1 ^ 48773757959401L;
      long j2 = l1 ^ 35496362872286L;
      long k2 = l1 ^ 41845924113279L;
      long l2 = l1 ^ 89882906134320L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[19];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/HealthTags/1.txt>";
      int k1 = 1910 /* encrypted table #0, raw/blobs/HealthTags/0.txt */;
      char c0 = ' ';
      int i3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i3, i3 + c0);
         int l3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s5 = b(abyte2).intern();
            switch (l3) {
               case 0:
                  astring[j1++] = s5;
                  if ((i3 += c0) >= k1) {
                     c = astring;
                     d = new String[19];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[7];
                     int jx = 0;
                     String s = "e\u00df>\u00f7\u00f9\u00a5\u008c\u00b3\u00e5\u00f3\u00a1\u0093n\u00a1_.\u0094\u00e2\u009b(c\u00d2\u00e5q\u0001R\u0000\u00b9\u0090\u00a1)*,\u00d1\u009e\u00a55\u000e\u00bb\u0015";
                     int k = "e\u00df>\u00f7\u00f9\u00a5\u008c\u00b3\u00e5\u00f3\u00a1\u0093n\u00a1_.\u0094\u00e2\u009b(c\u00d2\u00e5q\u0001R\u0000\u00b9\u0090\u00a1)*,\u00d1\u009e\u00a55\u000e\u00bb\u0015"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l3, b0).getBytes("ISO-8859-1");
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
                                    g = along;
                                    h = new Integer[7];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(HealthTags.class, b<"e">(6009, 2377086069627699939L ^ l1), b<"e">(9387, 6223832452177293625L ^ l1), 0),
                                       new PropertyReference1Impl(
                                          HealthTags.class, b<"e">(31595, 2090794762631819000L ^ l1), b<"e">(4963, 3156359108196222711L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          HealthTags.class, b<"e">(5441, 8033099790872690881L ^ l1), b<"e">(23417, 7353864083697602280L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          HealthTags.class, b<"e">(14273, 3877986889488065088L ^ l1), b<"e">(13396, 5988077566628225474L ^ l1), 0
                                       )
                                    };
                                    n = akproperty;
                                    D = new HealthTags(i2);
                                    fh fh = D;
                                    String s3 = b<"e">(16733, 8014998997172524232L ^ l1);
                                    Color color = Color.GREEN;
                                    Intrinsics.checkNotNullExpressionValue(Color.GREEN, b<"e">(25519, 249379459418961464L ^ l1));
                                    G = SettingFactory.T(fh, s3, color, l2, null, null, c<"q">(11390, 7575892000838108562L ^ l1), null);
                                    fh fhx = D;
                                    String s4 = b<"e">(26753, 3650325914599636248L ^ l1);
                                    Color color1 = Color.RED;
                                    Intrinsics.checkNotNullExpressionValue(Color.RED, b<"e">(2595, 8625947033535733692L ^ l1));
                                    U = SettingFactory.T(fhx, s4, color1, l2, null, null, c<"q">(14684, 4915958720453497011L ^ l1), null);
                                    R = SettingFactory.H(
                                       D,
                                       b<"e">(4468, 7409998956095358184L ^ l1),
                                       0.5F,
                                       RangesKt.rangeTo(0.1F, 3.0F),
                                       null,
                                       null,
                                       c<"q">(15015, 8473327515074909007L ^ l1),
                                       null,
                                       j2
                                    );
                                    X = SettingFactory.i(
                                       D,
                                       k2,
                                       b<"e">(24464, 5623300608893356563L ^ l1),
                                       c<"q">(5982, 1938330066830753463L ^ l1),
                                       new IntRange(5, c<"q">(7139, 2294861153256960521L ^ l1)),
                                       null,
                                       null,
                                       c<"q">(15015, 8473327515074909007L ^ l1),
                                       null
                                    );
                                    F = new HashMap();
                                    M = new ArrayList();
                                    i = new DecimalFormat(b<"e">(9417, 5565331077316669780L ^ l1));
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = k3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u0011=\u00f2\u008d^\u0019\u00aa \u00d5\u00cb\u009a\u009c\u0019\u0086\u008e\u00f7";
                                 k = "\u0011=\u00f2\u008d^\u0019\u00aa \u00d5\u00cb\u009a\u009c\u0019\u0086\u008e\u00f7".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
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
                  astring[j1++] = s5;
                  if ((i3 += c0) < k1) {
                     c0 = s1.charAt(i3);
                     continue label54;
                  }

                  s1 = "\u0088<\u00b2\u0094\u00aa\u00cb\u00fd\"3\u007f\u00a6\u00a4Q\u00a1&`\u0010\u00d7\u008c\u0091\u0090\u0007\u00c7\u00aa\u009by=Q\u0012\u00bf\u00a1\u00ec\u00ba";
                  k1 = "\u0088<\u00b2\u0094\u00aa\u00cb\u00fd\"3\u007f\u00a6\u00a4Q\u00a1&`\u0010\u00d7\u008c\u0091\u0090\u0007\u00c7\u00aa\u009by=Q\u0012\u00bf\u00a1\u00ec\u00ba"
                     .length();
                  c0 = 16;
                  i3 = -1;
            }

            s2 = s1.substring(++i3, i3 + c0);
            l3 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 31829;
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
            throw new RuntimeException("su/catlean/rm", exception);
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
         throw new RuntimeException("su/catlean/rm" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 16430;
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
            throw new RuntimeException("su/catlean/rm", exception);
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
         throw new RuntimeException("su/catlean/rm" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
