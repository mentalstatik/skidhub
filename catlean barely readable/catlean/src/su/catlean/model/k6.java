package su.catlean.model;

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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class k6 {
   private final int O;
   @NotNull
   private final List L;
   private static final long a = xf.a(2373485104699944907L, 8956171145550074490L, MethodHandles.lookup().lookupClass()).a(226761049835740L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public k6(long var1, int var3, @NotNull List var4) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var4, a<"b">(19448, 1082561628818329052L ^ var1));
      super();
      this.O = var3;
      this.L = var4;
   }

   public k6(int var1, List var2, long var3, int var5, DefaultConstructorMarker var6) {
      var3 = a ^ var3;
      long i = var3 ^ 126220253612891L;
      if ((var5 & 2) != 0) {
         var2 = new ArrayList();
      }

      this(i, var1, var2);
   }

   public final int z() {
      return this.O;
   }

   @NotNull
   public final List p() {
      return this.L;
   }

   public final int f() {
      return this.O;
   }

   @NotNull
   public final List h() {
      return this.L;
   }

   @NotNull
   public final k6 n(int var1, char var2, int var3, @NotNull List var4, char var5) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ a;
      long j = i ^ 127247870593373L;
      Intrinsics.checkNotNullParameter(var4, a<"b">(345, 2031713034749552794L ^ i));
      return new k6(j, var3, var4);
   }

   public static k6 Q(k6 var0, int var1, List var2, long var3, int var5, Object var6) {
      var3 = a ^ var3;
      long i1 = var3 ^ 70842406564389L;
      int i = (int)((var3 ^ 70842406564389L) >>> 32);
      int j = (int)((var3 ^ 70842406564389L) << 32 >>> 48);
      int k = (int)(i1 << 48 >>> 48);
      String[] astring = xm.a<"m">(-5298822927434738152L, var3);

      int l;
      label25: {
         label24: {
            try {
               l = var5 & 1;
               if (astring == null) {
                  break label25;
               }

               if (l == 0) {
                  break label24;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -5275519383361114630L, var3);
            }

            var1 = var0.O;
         }

         l = var5 & 2;
      }

      if (l != 0) {
         var2 = var0.L;
      }

      return var0.n(i, (char)j, var1, var2, (char)k);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 77023782772915L;
      int j = this.O;
      List list = this.L;
      return a<"b">(17707, 4436464614508235014L ^ i) + j + a<"b">(23258, 9027899983265797878L ^ i) + list + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 34754644567925L;
      int j = Integer.hashCode(this.O);
      return j * (int)e + this.L.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k6.txt]
   }

   static {
      long k = a ^ 11668423656587L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int i1 = 0;
      String s = "\u00c7\u0080f\u00a4(\u008f\u00aem-\u0096\u00d1\u00ba\u00eb\u00ed\u00e4_Z\u00e3\u0089\u00e5\u00c0\u00c7\u00ea`\r\u0094h\b\u009eJ$d \u00eb\u00de\u00e6\u0085\u0005K\u00f4\u0095\u00ce\u00c9\u00cd{\u00ccU\u00b6mZ\u00e0\u0007\u0003v\u00a1!Pg>\u0084C\u0090%\u0017\r";
      int j1 = "\u00c7\u0080f\u00a4(\u008f\u00aem-\u0096\u00d1\u00ba\u00eb\u00ed\u00e4_Z\u00e3\u0089\u00e5\u00c0\u00c7\u00ea`\r\u0094h\b\u009eJ$d \u00eb\u00de\u00e6\u0085\u0005K\u00f4\u0095\u00ce\u00c9\u00cd{\u00ccU\u00b6mZ\u00e0\u0007\u0003v\u00a1!Pg>\u0084C\u0090%\u0017\r"
         .length();
      char c0 = ' ';
      int k1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[i1++] = s2;
                  if ((k1 += c0) >= j1) {
                     b = astring;
                     c = new String[4];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(k << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 6103958668779278290L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long l1 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     e = l1;
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[i1++] = s2;
                  if ((k1 += c0) < j1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "\u00d8E\u0005Gc\u00bds\u0091\u00ec8-\u00d5\u00d7\u00ea\u00d7\u00a9Q\u0006\u00f7\u00ff&j\u00a4\u0081+\u00bavu\u0003g\u00b2\u00cb6^\u0017d\u00b2\u00a2T\u00bc\u0018Xo\u00d5\u00e8F\u009c!23\u00df$u\u0086\u00be\u00ef\u008e>S\u000f^'R9\u001e";
                  j1 = "\u00d8E\u0005Gc\u00bds\u0091\u00ec8-\u00d5\u00d7\u00ea\u00d7\u00a9Q\u0006\u00f7\u00ff&j\u00a4\u0081+\u00bavu\u0003g\u00b2\u00cb6^\u0017d\u00b2\u00a2T\u00bc\u0018Xo\u00d5\u00e8F\u009c!23\u00df$u\u0086\u00be\u00ef\u008e>S\u000f^'R9\u001e"
                     .length();
                  c0 = '(';
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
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

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 18983;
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
            throw new RuntimeException("su/catlean/k6", exception);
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
         c[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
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
         throw new RuntimeException("su/catlean/k6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
