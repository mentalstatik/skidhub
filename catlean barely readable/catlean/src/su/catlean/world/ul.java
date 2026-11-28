package su.catlean.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

public final class ul extends ud {
   @NotNull
   public static final ul E;
   private static double u;
   private static int V;
   private static int k;
   private static double A;
   @NotNull
   private static ArrayList G;
   @NotNull
   private static ArrayList O;
   private static double P;
   private static final long a = xf.a(3344211392247873407L, -50705970161413714L, MethodHandles.lookup().lookupClass()).a(239286546520293L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private ul(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 31031009205491L;
      super(i);
   }

   @NotNull
   @Override
   public v1 c(@NotNull Entity param1, long param2, @NotNull v1 param4, boolean param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ul.txt]
   }

   private final List x(List param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ul.txt]
   }

   private final float B(int var1, List var2, char var3, char var4) {
      long i = ((long)var1 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      List list = var2.stream().sorted().collect(Collectors.toList());
      int j = list.size();
      float fx = 0.0F;
      Module[] a_71 = xm.a<"m">(-481514293975978141L, i);
      int kx = 0;
      Module[] a_7 = a_71;

      while (true) {
         if (kx < j) {
            float f2 = (kx + 1.0F) / j;
            Object object = list.get(kx);
            Intrinsics.checkNotNullExpressionValue(object, b<"k">(13687, 430540972757964322L ^ i));
            float f1 = Math.abs(f2 - ((Number)object).floatValue());
            if (var1 > 0) {
               f3 = Math.max(fx, f1);
               if (a_7 != null) {
                  break;
               }

               fx = f3;
               kx++;
            }

            if (a_7 == null) {
               continue;
            }
         }

         f3 = fx;
         break;
      }

      return f3;
   }

   static {
      long l1 = a ^ 43159311141887L;
      long i2 = l1 ^ 58824541165142L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int j1 = 0;
      String s1 = "\u009b\u00dc\u0002\u00c5\u0098\u00e8$\u00bf;\u00fb\u00a7\u00ae\u00d9\u00b1v%\u00a5\u008f\u00fc{\u0014\u001a\\\u0004\u0083*=\u00c2C\u00b2\u00f2\u0093 \u0000\u0098G\u00c5\u00bf\u009f_\u00bd\u00e1\u0090&\u0017\u009e\u0000g\u00f2\u00f5\u00dfh-\u0006\u00e7\u00e6\u0003\u001d\u00f4\tL\u00c7\u0088Eh";
      int k1 = "\u009b\u00dc\u0002\u00c5\u0098\u00e8$\u00bf;\u00fb\u00a7\u00ae\u00d9\u00b1v%\u00a5\u008f\u00fc{\u0014\u001a\\\u0004\u0083*=\u00c2C\u00b2\u00f2\u0093 \u0000\u0098G\u00c5\u00bf\u009f_\u00bd\u00e1\u0090&\u0017\u009e\u0000g\u00f2\u00f5\u00dfh-\u0006\u00e7\u00e6\u0003\u001d\u00f4\tL\u00c7\u0088Eh"
         .length();
      char c0 = ' ';
      int j2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j2, j2 + c0);
         int i3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (i3) {
               case 0:
                  astring[j1++] = s3;
                  if ((j2 += c0) >= k1) {
                     b = astring;
                     c = new String[4];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[9];
                     int j = 0;
                     String s = "\u0010l\u001c\u00de\u0002Q\u00f3\u007fu\u00f16m\u0089m\\\u0088\u001dK\u00d4T\u00113\u000e\u0002\u00f2\u0085/u\u00e4\u00fc\u0083\u0097\u001aj\u00f7\u00d5\u00a8:F\u00cb\u0003|\u00d0aJ\u00dd)\t\u00a3M\u00c9\u0011\u00f7\u00cdO\u00bd";
                     int kx = "\u0010l\u001c\u00de\u0002Q\u00f3\u007fu\u00f16m\u0089m\\\u0088\u001dK\u00d4T\u00113\u000e\u0002\u00f2\u0085/u\u00e4\u00fc\u0083\u0097\u001aj\u00f7\u00d5\u00a8:F\u00cb\u0003|\u00d0aJ\u00dd)\t\u00a3M\u00c9\u0011\u00f7\u00cdO\u00bd"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(i3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i3 = j++;
                        long k2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = k2;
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
                           long l2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[i3] = l2;
                                 if (b0 >= kx) {
                                    e = along;
                                    f = new Integer[9];
                                    E = new ul(i2);
                                    G = new ArrayList();
                                    O = new ArrayList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i3] = l2;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 s = "A\u0012\u00b4<\u00b3\u0080a\fzS\u00bf\r;\u00fa\u0084\u008e";
                                 kx = "A\u0012\u00b4<\u00b3\u0080a\fzS\u00bf\r;\u00fa\u0084\u008e".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i3 = j++;
                           k2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j2 += c0) < k1) {
                     c0 = s1.charAt(j2);
                     continue label54;
                  }

                  s1 = "z\u00b9\u0090\u00b4y\u00d5\u0001\u00ed\u009cs\u00e9\u00be0C\u00a93N\r\t\u0014f7d\u00d3m\u00cd\u00fdS q\u008e\u009d\u0010\u00dbR\u007f#\u0086\u009eb\u008d\u00aekO\u00b6\u00d9\u00e4r\u00cd";
                  k1 = "z\u00b9\u0090\u00b4y\u00d5\u0001\u00ed\u009cs\u00e9\u00be0C\u00a93N\r\t\u0014f7d\u00d3m\u00cd\u00fdS q\u008e\u009d\u0010\u00dbR\u007f#\u0086\u009eb\u008d\u00aekO\u00b6\u00d9\u00e4r\u00cd"
                     .length();
                  c0 = ' ';
                  j2 = -1;
            }

            s2 = s1.substring(++j2, j2 + c0);
            i3 = 0;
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

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 6961;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ul", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         c[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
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
         throw new RuntimeException("su/catlean/ul" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 17603;
      if (f[i] == null) {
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
         long j = e[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])g.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ul", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = kx;
      }

      return f[i];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int kx = c(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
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
         throw new RuntimeException("su/catlean/ul" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
