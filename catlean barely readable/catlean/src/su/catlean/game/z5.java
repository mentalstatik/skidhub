package su.catlean.game;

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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class z5 {
   @NotNull
   private final Vec3 E;
   private int c;
   private int S;
   private static int[] T;
   private static final long a = xf.a(-2081051936376526629L, 6670289752114225094L, MethodHandles.lookup().lookupClass()).a(6095091354263L);
   private static final String[] b;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   public z5(@NotNull Vec3 var1, long var2, int var4, int var5) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"i">(12428, 3291570133489131874L ^ var2));
      super();
      this.E = var1;
      this.c = var4;
      this.S = var5;
   }

   public z5(Vec3 var1, int var2, int var3, int var4, DefaultConstructorMarker var5, long var6) {
      var6 = a ^ var6;
      long i = var6 ^ 89527320548079L;
      if ((var4 & 2) != 0) {
         var2 = -1;
      }

      if ((var4 & 4) != 0) {
         var3 = 0;
      }

      this(var1, i, var2, var3);
   }

   @NotNull
   public final Vec3 O() {
      return this.E;
   }

   public final int c() {
      return this.c;
   }

   public final void o(int var1) {
      this.c = var1;
   }

   public final int n() {
      return this.S;
   }

   public final void i(int var1) {
      this.S = var1;
   }

   @NotNull
   public final Vec3 p() {
      return this.E;
   }

   public final int y() {
      return this.c;
   }

   public final int u() {
      return this.S;
   }

   @NotNull
   public final z5 C(@NotNull Vec3 var1, int var2, long var3, int var5) {
      var3 = a ^ var3;
      long i = var3 ^ 21735172250308L;
      Intrinsics.checkNotNullParameter(var1, a<"i">(7940, 3892466730975719887L ^ var3));
      return new z5(var1, i, var2, var5);
   }

   public static z5 H(z5 param0, Vec3 param1, int param2, int param3, long param4, int param6, Object param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/z5.txt]
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 93858536205117L;
      int j = this.S;
      int k = this.c;
      Vec3 vec3 = this.E;
      return a<"i">(11623, 7105990143831668070L ^ i) + vec3 + a<"i">(24346, 5700335960819468056L ^ i) + k + a<"i">(23176, 6625378171629240968L ^ i) + j + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 53246591752618L;
      int[] aint1 = xm.a<"m">(-4798545291363123386L, i);
      int k = this.E.hashCode();
      k = k * b<"v">(12895, 6614313965723004067L ^ i) + Integer.hashCode(this.c);
      k = k * b<"v">(24420, 6404454977176650137L ^ i) + Integer.hashCode(this.S);
      int[] aint = aint1;
      if (aint != null) {
         int j = xm.a<"m">(-4790033137245090915L, i);
         xm.a<"m">(++j, -4795713297926441882L, i);
      }

      return k;
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/z5.txt]
   }

   public static void j(int[] var0) {
      T = var0;
   }

   public static int[] g() {
      return T;
   }

   static {
      long l1 = a ^ 2368637465297L;
      xm.a<"m">(null, 1612251915621542216L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j1 = 0;
      String s1 = "\u008a\u009e\u00f2`\r3\u0084c\u0091\u00eaD\u00c7\u00bf\u00f2L\u008b\u00f8w\u00e8\u00cfr\u00bb\u00ec?A\u0010\u00df\u0018B\u009b\u00c6\u00ff\u0010a\u00d8\u00aag:\u0015\u0083bqE\u008ep\u00b5\u001a\u00cc\u0016\u0010fu<\u000e\u00e9\u0091\u0012B,Q\u007fW\u0001@\u00b1\u00fe";
      int k1 = "\u008a\u009e\u00f2`\r3\u0084c\u0091\u00eaD\u00c7\u00bf\u00f2L\u008b\u00f8w\u00e8\u00cfr\u00bb\u00ec?A\u0010\u00df\u0018B\u009b\u00c6\u00ff\u0010a\u00d8\u00aag:\u0015\u0083bqE\u008ep\u00b5\u001a\u00cc\u0016\u0010fu<\u000e\u00e9\u0091\u0012B,Q\u007fW\u0001@\u00b1\u00fe"
         .length();
      char c0 = ' ';
      int i2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int j2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (j2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     d = new String[5];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int j = 0;
                     String s = "}W\u00feyV\u0011\u0096\u008f\u00c9\u00f7]\u0090\u0098Yg}";
                     int k = "}W\u00feyV\u0011\u0096\u008f\u00c9\u00f7]\u0090\u0098Yg}".length();
                     byte b0 = 0;

                     do {
                        j2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j2, b0).getBytes("ISO-8859-1");
                        j2 = j++;
                        long l = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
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
                        long k2 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b1 = -1;
                        along[j2] = k2;
                     } while (b0 < k);

                     f = along;
                     g = new Integer[2];
                     return;
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label45;
                  }

                  s1 = "\u008ax\u00ef\u00db@\u00cb\u00ae\u00f9][\u008a\u00eb\u001a\u00c5B%\u00ce\u0007\u0091\u00e5Y\u00ab\u00b0Q\u0010T\u00ef\u000f\u009a\u00d1\u00a0e\u0098\u00barEp}\u00fd\u0017B";
                  k1 = "\u008ax\u00ef\u00db@\u00cb\u00ae\u00f9][\u008a\u00eb\u001a\u00c5B%\u00ce\u0007\u0091\u00e5Y\u00ab\u00b0Q\u0010T\u00ef\u000f\u009a\u00d1\u00a0e\u0098\u00barEp}\u00fd\u0017B"
                     .length();
                  c0 = 24;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            j2 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 5851;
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
            throw new RuntimeException("su/catlean/z5", exception);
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
         throw new RuntimeException("su/catlean/z5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 8881;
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
            throw new RuntimeException("su/catlean/z5", exception);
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
         throw new RuntimeException("su/catlean/z5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
