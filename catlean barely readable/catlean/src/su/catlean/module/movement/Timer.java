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
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.ii;
import su.catlean.module.Module;

public final class Timer extends Module {
   @NotNull
   public static final Timer T;
   @NotNull
   private static final FloatSetting S;
   @NotNull
   private static final BoolSetting Y;
   @NotNull
   private static final IntSetting d;
   @NotNull
   private static final ii X;
   private static final long a = xf.a(9071258026757531143L, -5053687751424558351L, MethodHandles.lookup().lookupClass()).a(136003820405966L);
   private static final String[] c;
   private static final String[] e;
   private static final Map g = new HashMap(13);

   private Timer(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 65860804960927L;
      super(b<"b">(26085, 4132883049276531588L ^ var1), SubCategories.k(), null, i, 4, null);
   }

   public final float H(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 63311515834995L;
      return ((Number)S.p(this, i, Q[0])).floatValue();
   }

   public final boolean h(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 99773299522873L;
      Module[] a_7 = xm.a<"m">(7874059598057395246L, var1);

      try {
         boolean flag = (Boolean)Y.p(this, i, Q[1]);
         if (xm.a<"m">(7921138517693633191L, var1) != 0) {
            xm.a<"m">(new Module[4], 7925217438613544984L, var1);
         }

         return flag;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7879144066663648146L, var1);
      }
   }

   public final int X(long var1, byte var3) {
      long i = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;
      long j = i ^ 71824127432761L;
      Module[] a_7 = xm.a<"m">(596265778278183214L, i);
      int l = ((Number)d.p(this, j, Q[2])).intValue();
      if (a_7 != null) {
         int k = xm.a<"m">(643331327629883303L, i);
         xm.a<"m">(++k, 640099069051634166L, i);
      }

      return l;
   }

   @NotNull
   public final ii f() {
      return X;
   }

   @Override
   public void D(int var1, int var2) {
      X.l();
   }

   @Flow
   private final void c(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Timer.txt]
   }

   private static final boolean A() {
      long i = a ^ 18359079897102L;
      long j = i ^ 14982981805267L;
      return T.h(j);
   }

   static {
      long l1 = a ^ 87676075424500L;
      long i2 = l1 ^ 115146964799309L;
      long j2 = l1 ^ 122037645847020L;
      long k2 = l1 ^ 39620688411627L;
      long l2 = l1 ^ 116169140028724L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[10];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/Timer/1.txt>";
      int k1 = 818 /* encrypted table #0, raw/blobs/Timer/0.txt */;
      char c0 = 16;
      int i3 = -1;

      label55:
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
                     c = astring;
                     e = new String[10];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int j = 0;
                     String s = "d\u00de\u00c6\u00c4t\u00cfJA\u009a\u00f7\u00c8\u00dc#<\u00b3\u00f5";
                     int k = "d\u00de\u00c6\u00c4t\u00cfJA\u009a\u00f7\u00c8\u00dc#<\u00b3\u00f5".length();
                     byte b0 = 0;

                     label37:
                     while (true) {
                        l3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l3 = j++;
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
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          Timer.class, b<"b">(2763, 7867663746424530663L ^ l1), b<"b">(16814, 7437668012294647172L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(Timer.class, b<"b">(20878, 3130918717848534435L ^ l1), b<"b">(72, 2563600134914763878L ^ l1), 0),
                                       new PropertyReference1Impl(
                                          Timer.class, b<"b">(22646, 8630110016690205789L ^ l1), b<"b">(3237, 1666787539539943562L ^ l1), 0
                                       )
                                    };
                                    Q = akproperty;
                                    T = new Timer(k2);
                                    S = SettingFactory.H(
                                       T, b<"b">(12204, 5054573452406866820L ^ l1), 1.0F, RangesKt.rangeTo(0.1F, 10.0F), null, null, (int)along[0], null, i2
                                    );
                                    Y = SettingFactory.r(T, b<"b">(20935, 5273420784784096738L ^ l1), false, null, null, (int)along[1], l2, null);
                                    d = SettingFactory.i(
                                       T, j2, b<"b">(28694, 4331200263827987506L ^ l1), 1, new IntRange(1, (int)along[3]), null, Timer::A, (int)along[2], null
                                    );
                                    X = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = k3;
                                 if (b0 < k) {
                                    continue label37;
                                 }

                                 s = "j\u000e<:\u00f9\u00a2\u00b3.\u00f1vQ,\u00d0\u00cb\u00a78";
                                 k = "j\u000e<:\u00f9\u00a2\u00b3.\u00f1vQ,\u00d0\u00cb\u00a78".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l3 = j++;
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
                     continue label55;
                  }

                  s1 = "\u00ac \u00a3\u008c\u00f2\n\u00c1\u00fdt\u008e\u0013\u0002\u00d2\u00c4\u0018\u00cd\u0018\u00edt\u00c4\u00e0B\u00ee\u00da$sR\\\u00c3\u00b3e\u00b3\u00e6z\u0081\u00cba\u00b8\u00ce@\u00aa";
                  k1 = "\u00ac \u00a3\u008c\u00f2\n\u00c1\u00fdt\u008e\u0013\u0002\u00d2\u00c4\u0018\u00cd\u0018\u00edt\u00c4\u00e0B\u00ee\u00da$sR\\\u00c3\u00b3e\u00b3\u00e6z\u0081\u00cba\u00b8\u00ce@\u00aa"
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
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 18298;
      if (e[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bh", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
         e[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[i];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = b(i, j);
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
         throw new RuntimeException("su/catlean/bh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
