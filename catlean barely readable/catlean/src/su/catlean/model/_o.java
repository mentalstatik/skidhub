package su.catlean.model;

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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import su.catlean.net.su;

public final class _o {
   @NotNull
   private final Matrix3x2f l;
   private final float Y;
   private final float M;
   private final float c;
   private final float G;
   private final float U;
   private static final long a = xf.a(-7844027233815109173L, 3813575972988130969L, MethodHandles.lookup().lookupClass()).a(125339791544926L);
   private static final String[] b;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   public _o(@NotNull Matrix3x2f var1, float var2, float var3, float var4, float var5, float var6) {
      Intrinsics.checkNotNullParameter(var1, "m");
      super();
      this.l = var1;
      this.Y = var2;
      this.M = var3;
      this.c = var4;
      this.G = var5;
      this.U = var6;
   }

   @NotNull
   public final Matrix3x2f S() {
      return this.l;
   }

   public final float z() {
      return this.Y;
   }

   public final float r() {
      return this.M;
   }

   public final float B() {
      return this.c;
   }

   public final float T() {
      return this.G;
   }

   public final float I() {
      return this.U;
   }

   @NotNull
   public final Matrix3x2f x() {
      return this.l;
   }

   public final float W() {
      return this.Y;
   }

   public final float G() {
      return this.M;
   }

   public final float d() {
      return this.c;
   }

   public final float a() {
      return this.G;
   }

   public final float s() {
      return this.U;
   }

   @NotNull
   public final _o A(@NotNull Matrix3x2f var1, float var2, float var3, float var4, float var5, float var6) {
      Intrinsics.checkNotNullParameter(var1, "m");
      return new _o(var1, var2, var3, var4, var5, var6);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 65568536799852L;
      float fx = this.U;
      float f1 = this.G;
      float f2 = this.c;
      float f3 = this.M;
      float f4 = this.Y;
      Matrix3x2f matrix3x2f = this.l;
      return a<"m">(26499, 5306626937953886167L ^ i)
         + matrix3x2f
         + a<"m">(9671, 3331313682020752790L ^ i)
         + f4
         + a<"m">(3606, 8659514767645046339L ^ i)
         + f3
         + a<"m">(4140, 6497563355436181628L ^ i)
         + f2
         + a<"m">(12066, 3020319988415059825L ^ i)
         + f1
         + a<"m">(23029, 8670661572044726695L ^ i)
         + fx
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 99997727930536L;
      int k = this.l.hashCode();
      String s1 = xm.a<"m">(7803794028654459742L, i);
      k = k * b<"f">(23610, 4081696981264956477L ^ i) + Float.hashCode(this.Y);
      String s = s1;
      k = k * b<"f">(22026, 6249300682680169996L ^ i) + Float.hashCode(this.M);
      k = k * b<"f">(22026, 6249300682680169996L ^ i) + Float.hashCode(this.c);
      k = k * b<"f">(22026, 6249300682680169996L ^ i) + Float.hashCode(this.G);
      k = k * b<"f">(22026, 6249300682680169996L ^ i) + Float.hashCode(this.U);
      if (s == null) {
         int j = xm.a<"m">(7804242553197156949L, i);
         xm.a<"m">(++j, 7834692525253191086L, i);
      }

      return k;
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_o.txt]
   }

   static {
      long i1 = a ^ 898643040256L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int k1 = 0;
      String s1 = "\u00c7\u00b8\u00b3\u0001G\u00bch\u0083\"\u0093\u00ef\u0083d\u00d8J\u00cf\u0010\u0002\u00d4(\u00d1h%\u00ee\u009c\u0092\u00ad}\u00cd\u00a0\u00bc\u00e3\u00c4\u0010\u00b94\u00fe\u0097:\u0087\u00b0\u0089xp\u00fb!w\u00ca\u00c9\u00ff\u0010\u001a?\u008c\u00b5Q\u0097\u00af\u00cc\u0093\u00e1;1\u00e7)\u00a6\u00e0";
      int l1 = "\u00c7\u00b8\u00b3\u0001G\u00bch\u0083\"\u0093\u00ef\u0083d\u00d8J\u00cf\u0010\u0002\u00d4(\u00d1h%\u00ee\u009c\u0092\u00ad}\u00cd\u00a0\u00bc\u00e3\u00c4\u0010\u00b94\u00fe\u0097:\u0087\u00b0\u0089xp\u00fb!w\u00ca\u00c9\u00ff\u0010\u001a?\u008c\u00b5Q\u0097\u00af\u00cc\u0093\u00e1;1\u00e7)\u00a6\u00e0"
         .length();
      char c0 = 16;
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     b = astring;
                     d = new String[6];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int j = 0;
                     String s = "\u00b44\n\u00af\u001d\u00fd\u0000]N3\u0003\u00bb\r\u00fb\u0084\u00b9\u00fc\u00e4%\u0088\u00ec\u0093\u00f22";
                     int k = "\u00b44\n\u00af\u001d\u00fd\u0000]N3\u0003\u00bb\r\u00fb\u0084\u00b9\u00fc\u00e4%\u0088\u00ec\u0093\u00f22".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = j++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long lx = j2;
                           byte[] abyte1 = cipher.doFinal(
                              new byte[]{
                                 (byte)(lx >>> 56),
                                 (byte)(lx >>> 48),
                                 (byte)(lx >>> 40),
                                 (byte)(lx >>> 32),
                                 (byte)(lx >>> 24),
                                 (byte)(lx >>> 16),
                                 (byte)(lx >>> 8),
                                 (byte)lx
                              }
                           );
                           long k2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= k) {
                                    f = along;
                                    g = new Integer[5];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00b8\u00a1zH\u0084\u008a\u0097\u00a8B\u00da\u0004\u0084\u00bc\u0086\u00d1R";
                                 k = "\u00b8\u00a1zH\u0084\u008a\u0097\u00a8B\u00da\u0004\u0084\u00bc\u0086\u00d1R".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = j++;
                           j2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "-\u00d5:\u001d\u0085\u009d\u00a7\u00b9\u00bd\u0099%\u00cda\u00c8\u0006R}\u00df\u0018\u0081B\f\u00b3\u00e9\u0086\u00ae\u0003r\u0017#\u00da\u008fb\u009d}\u009d\u008b\u00f6c\u0001\u00f2\u00a3\u00e1\u001c\u0080E;\u001c\u0010~\u00c9`z\u00e9\u00c0\u0016\u0081\u00c7y\u00f1\u00c0\u0017\u00df\u0086\u0012";
                  l1 = "-\u00d5:\u001d\u0085\u009d\u00a7\u00b9\u00bd\u0099%\u00cda\u00c8\u0006R}\u00df\u0018\u0081B\f\u00b3\u00e9\u0086\u00ae\u0003r\u0017#\u00da\u008fb\u009d}\u009d\u008b\u00f6c\u0001\u00f2\u00a3\u00e1\u001c\u0080E;\u001c\u0010~\u00c9`z\u00e9\u00c0\u0016\u0081\u00c7y\u00f1\u00c0\u0017\u00df\u0086\u0012"
                     .length();
                  c0 = '0';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 1809;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_o", exception);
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
         d[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/_o" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 19840;
      if (g[i] == null) {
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
         long j = f[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])h.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_o", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = k;
      }

      return g[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/_o" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
