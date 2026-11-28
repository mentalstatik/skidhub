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
import kotlin.jvm.JvmStatic;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

@Serializable
public final class k0 {
   @NotNull
   public static final _2 k;
   @Nullable
   private final hk J;
   @Nullable
   private final Integer j;
   @Nullable
   private final String T;
   private static final long a = xf.a(-5735502046688675239L, -448864529214536140L, MethodHandles.lookup().lookupClass()).a(264601184463225L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public k0(@Nullable hk var1, @Nullable Integer var2, @Nullable String var3) {
      this.J = var1;
      this.j = var2;
      this.T = var3;
   }

   @Nullable
   public final hk a() {
      return this.J;
   }

   @Nullable
   public final Integer l() {
      return this.j;
   }

   @Nullable
   public final String d() {
      return this.T;
   }

   @Nullable
   public final hk S() {
      return this.J;
   }

   @Nullable
   public final Integer c() {
      return this.j;
   }

   @Nullable
   public final String E() {
      return this.T;
   }

   @NotNull
   public final k0 g(@Nullable hk var1, @Nullable Integer var2, @Nullable String var3) {
      return new k0(var1, var2, var3);
   }

   public static k0 b(k0 var0, byte var1, hk var2, Integer var3, String var4, int var5, Object var6, long var7) {
      long i = ((long)var1 << 56 | var7 << 8 >>> 8) ^ a;
      Module[] a_7 = xm.a<"m">(5372094533827068689L, i);

      int jx;
      label41: {
         label40: {
            try {
               jx = var5 & 1;
               if (a_7 == null) {
                  break label41;
               }

               if (jx == 0) {
                  break label40;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 5342278850320577692L, i);
            }

            var2 = var0.J;
         }

         jx = var5 & 2;
      }

      label32: {
         label31: {
            try {
               if (a_7 == null) {
                  break label32;
               }

               if (jx == 0) {
                  break label31;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 5342278850320577692L, i);
            }

            var3 = var0.j;
         }

         jx = var5 & 4;
      }

      if (jx != 0) {
         var4 = var0.T;
      }

      return var0.g(var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 90058484215717L;
      String s = this.T;
      Integer integer = this.j;
      hk hk = this.J;
      return a<"u">(13402, 5708433012701805020L ^ i)
         + hk
         + a<"u">(21991, 289816590991644771L ^ i)
         + integer
         + a<"u">(21067, 4369685802211925964L ^ i)
         + s
         + ")";
   }

   @Override
   public int hashCode() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k0.txt]
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k0.txt]
   }

   @JvmStatic
   public static final void I(k0 var0, CompositeEncoder var1, SerialDescriptor var2) {
      var1.encodeNullableSerializableElement(var2, 0, sr.c, var0.J);
      var1.encodeNullableSerializableElement(var2, 1, IntSerializer.INSTANCE, var0.j);
      var1.encodeNullableSerializableElement(var2, 2, StringSerializer.INSTANCE, var0.T);
   }

   public k0(int var1, hk var2, Integer var3, String var4, long var5, SerializationConstructorMarker var7) {
      var5 = a ^ var5;
      if (b<"q">(32361, 2683286866469725189L ^ var5) != (b<"q">(6255, 6339958116780556802L ^ var5) & var1)) {
         PluginExceptionsKt.throwMissingFieldException(var1, b<"q">(6255, 6339958116780556802L ^ var5), po.B.getDescriptor());
      }

      super();
      this.J = var2;
      this.j = var3;
      this.T = var4;
   }

   static {
      long i1 = a ^ 6479430280029L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int l1 = 0;
      String s1 = "\u009f\u001d\u00ff7\u00deA\u00fe\u00a4\u00ce\u0013\u00b2T\u0004\u00afg~k\u000f\u0089w\u0090e'\u00e4\u0093?tH\u009a\u00e3\u00f0\u00c8)\u0004>\u00e4\t\u0081\u00b07\u00182\u00d7G\u00c8q\u00a1\\\u00fa+\u00ecE\u009f\u009d\u00f5\u00da;\u00abS$\"/\u0096\u001eG\u0010Z\u0093N\u00d2q\u00b5X\u00df\u00bb\u00d6\u00daP\u00e0\u00c4\u00bf,";
      int i2 = "\u009f\u001d\u00ff7\u00deA\u00fe\u00a4\u00ce\u0013\u00b2T\u0004\u00afg~k\u000f\u0089w\u0090e'\u00e4\u0093?tH\u009a\u00e3\u00f0\u00c8)\u0004>\u00e4\t\u0081\u00b07\u00182\u00d7G\u00c8q\u00a1\\\u00fa+\u00ecE\u009f\u009d\u00f5\u00da;\u00abS$\"/\u0096\u001eG\u0010Z\u0093N\u00d2q\u00b5X\u00df\u00bb\u00d6\u00daP\u00e0\u00c4\u00bf,"
         .length();
      char c0 = '(';
      int k1 = -1;

      while (true) {
         byte[] abyte2 = cipher1.doFinal(s1.substring(++k1, k1 + c0).getBytes("ISO-8859-1"));
         String s2 = a(abyte2).intern();
         int l2 = -1;
         astring[l1++] = s2;
         if ((k1 += c0) >= i2) {
            b = astring;
            c = new String[3];
            g = new HashMap(13);
            Cipher cipher;
            cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int i = 1; i < 8; i++) {
               abyte3[i] = (byte)(i1 << i * 8 >>> 56);
            }

            cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
            long[] along = new long[4];
            int jx = 0;
            String s = "\u0002A\u0092\u0012\u00ea\u00a2Q\u00ecPa\u009d\\\u0006\u00c3D,";
            int kx = "\u0002A\u0092\u0012\u00ea\u00a2Q\u00ecPa\u009d\\\u0006\u00c3D,".length();
            byte b0 = 0;

            label32:
            while (true) {
               l2 = b0;
               b0 += 8;
               byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
               long[] along1 = along;
               l2 = jx++;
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
                  long l = j2;
                  byte[] abyte1 = cipher.doFinal(
                     new byte[]{
                        (byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l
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
                        if (b0 >= kx) {
                           e = along;
                           f = new Integer[4];
                           k = new _2(null);
                           return;
                        }
                        break;
                     default:
                        along1[l2] = k2;
                        if (b0 < kx) {
                           continue label32;
                        }

                        s = "\u00e1\u00cc\u009d\u00cd,\u00fa\u00bb8\u0086H3\u000en\u00b5\u00b7\u0084";
                        kx = "\u00e1\u00cc\u009d\u00cd,\u00fa\u00bb8\u0086H3\u000en\u00b5\u00b7\u0084".length();
                        b0 = 0;
                  }

                  byte b1 = b0;
                  b0 += 8;
                  abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                  along1 = along;
                  l2 = jx++;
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

         c0 = s1.charAt(k1);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int kx = 0; kx < jx; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < jx - 2) {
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

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 32034;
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
            throw new RuntimeException("su/catlean/k0", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         c[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = a(i, jx);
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
         throw new RuntimeException("su/catlean/k0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 4569;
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
         long jx = e[i];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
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
            throw new RuntimeException("su/catlean/k0", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = kx;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      int kx = b(i, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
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
         throw new RuntimeException("su/catlean/k0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
