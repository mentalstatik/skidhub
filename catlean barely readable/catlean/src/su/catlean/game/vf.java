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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.model.b;
import su.catlean.net.su;

final class vf {
   @NotNull
   private final Item z;
   private final int B;
   private final int O;
   private final int Q;
   private static final long a = xf.a(3842909492236268506L, 7451269441442471081L, MethodHandles.lookup().lookupClass()).a(227943249080003L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public vf(@NotNull Item var1, int var2, long var3, int var5, int var6) {
      var3 = a ^ var3;
      Intrinsics.checkNotNullParameter(var1, a<"j">(3275, 6186098762603581085L ^ var3));
      super();
      this.z = var1;
      this.B = var2;
      this.O = var5;
      this.Q = var6;
   }

   @NotNull
   public final Item f() {
      return this.z;
   }

   public final int S() {
      return this.B;
   }

   public final int e() {
      return this.O;
   }

   public final int j() {
      return this.Q;
   }

   @NotNull
   public final Item W() {
      return this.z;
   }

   public final int T() {
      return this.B;
   }

   public final int F() {
      return this.O;
   }

   public final int J() {
      return this.Q;
   }

   @NotNull
   public final vf o(@NotNull Item var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      long i = ((long)var5 << 32 | (long)var6 << 48 >>> 32 | (long)var7 << 48 >>> 48) ^ a;
      long j = i ^ 79658847076870L;
      Intrinsics.checkNotNullParameter(var1, a<"j">(15437, 1713563464141363602L ^ i));
      return new vf(var1, var2, j, var3, var4);
   }

   public static vf D(int param0, byte param1, vf param2, Item param3, int param4, int param5, int param6, int param7, Object param8, int param9) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vf.txt]
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 104489292248838L;
      int j = this.Q;
      int k = this.O;
      int l = this.B;
      Item item = this.z;
      return a<"j">(10249, 9153233654090375194L ^ i)
         + item
         + a<"j">(5886, 128408970490552046L ^ i)
         + l
         + a<"j">(3060, 601781267476677602L ^ i)
         + k
         + a<"j">(5431, 2972815081273433376L ^ i)
         + j
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 44221786743899L;
      int[] aint1 = xm.a<"m">(-4566495360737786543L, i);
      int k = this.z.hashCode();
      k = k * b<"l">(7233, 9127059152621446038L ^ i) + Integer.hashCode(this.B);
      k = k * b<"l">(8935, 1579906569741704497L ^ i) + Integer.hashCode(this.O);
      int[] aint = aint1;
      k = k * b<"l">(8935, 1579906569741704497L ^ i) + Integer.hashCode(this.Q);
      if (aint != null) {
         int j = xm.a<"m">(-4546438293698134099L, i);
         xm.a<"m">(++j, -4546301718664558084L, i);
      }

      return k;
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vf.txt]
   }

   static {
      long i1 = a ^ 22546434514649L;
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
      String s1 = "OH\u00d0\u00c0\u00ea\u008f\u001f\u00fd\u001d5\u007fj\u008d\t5\u00ad \u0090\f\u0002\u0093\u00d2\u009c\u0090\u00e9k\u00c1V\u00ddr\u0090\f\u00dc\u0097X\u00b5\u0011@\u00853\u00b1\u0094\u008f\u00d6\u008b\u00d4\u009d\u00ad#\u0018\u00c0\u00a3\u00a3\u00d2\u00ed\u00b366\u00a3\u00df\u00aeK\u00aa\u00f7@b\u0088tC+\u00d7)\u00c8%\u0010m\u008e\u0011\u00fc@\u00b8\u0090\u008b\u00ecT\u00a0\u0088#\u00f2\u001aY";
      int l1 = "OH\u00d0\u00c0\u00ea\u008f\u001f\u00fd\u001d5\u007fj\u008d\t5\u00ad \u0090\f\u0002\u0093\u00d2\u009c\u0090\u00e9k\u00c1V\u00ddr\u0090\f\u00dc\u0097X\u00b5\u0011@\u00853\u00b1\u0094\u008f\u00d6\u008b\u00d4\u009d\u00ad#\u0018\u00c0\u00a3\u00a3\u00d2\u00ed\u00b366\u00a3\u00df\u00aeK\u00aa\u00f7@b\u0088tC+\u00d7)\u00c8%\u0010m\u008e\u0011\u00fc@\u00b8\u0090\u008b\u00ecT\u00a0\u0088#\u00f2\u001aY"
         .length();
      char c0 = 16;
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
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     b = astring;
                     c = new String[6];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int j = 0;
                     String s = "C\u00fb\u009f\u00ae5\u00db\u00bf\u001b\u00e4\u00db\u00d65\u0003\u00d2\u00b46\u000f\u00044uK\u009fg\u00bb";
                     int k = "C\u00fb\u009f\u00ae5\u00db\u00bf\u001b\u00e4\u00db\u00d65\u0003\u00d2\u00b46\u000f\u00044uK\u009fg\u00bb".length();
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

                     e = along;
                     f = new Integer[3];
                     return;
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label45;
                  }

                  s1 = "p\u00fb\u008e\u00c6m\u00d4\u001d\u00e1\u00de\u00b4\u0016\u009aJs\u00179\u00e4\u00ce\u0016O$`b,$\u009f\u0088\u008c\u00f3\u00cbme\u0010\u00c7\u00ef/Y\u001b\r\u009e*A\u00ab;|\u00e5_s+";
                  l1 = "p\u00fb\u008e\u00c6m\u00d4\u001d\u00e1\u00de\u00b4\u0016\u009aJs\u00179\u00e4\u00ce\u0016O$`b,$\u009f\u0088\u008c\u00f3\u00cbme\u0010\u00c7\u00ef/Y\u001b\r\u009e*A\u00ab;|\u00e5_s+"
                     .length();
                  c0 = ' ';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 6808;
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
            throw new RuntimeException("su/catlean/vf", exception);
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
         throw new RuntimeException("su/catlean/vf" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 32256;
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
            throw new RuntimeException("su/catlean/vf", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = k;
      }

      return f[i];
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
         throw new RuntimeException("su/catlean/vf" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
