package su.catlean.config;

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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.model.z8;
import su.catlean.net.su;

@Serializable
public final class r {
   @NotNull
   public static final z8 o;
   @NotNull
   private String K;
   @NotNull
   private String D;
   @NotNull
   private String W;
   @NotNull
   private String O;
   private boolean s;
   private static int B;
   private static final long a = xf.a(905990023675414466L, -148342964389666443L, MethodHandles.lookup().lookupClass()).a(33321654524405L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public r(@NotNull String var1, long var2, @NotNull String var4, @NotNull String var5, @NotNull String var6, boolean var7) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"r">(11113, 5738005560216528334L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"r">(29408, 2923259367716355148L ^ var2));
      Intrinsics.checkNotNullParameter(var5, a<"r">(3846, 8037382653002908094L ^ var2));
      Intrinsics.checkNotNullParameter(var6, a<"r">(17927, 6012062687412242594L ^ var2));
      super();
      this.K = var1;
      this.D = var4;
      this.W = var5;
      this.O = var6;
      this.s = var7;
   }

   public r(String var1, String var2, String var3, long var4, String var6, boolean var7, int var8, DefaultConstructorMarker var9) {
      var4 = a ^ var4;
      long i = var4 ^ 32362250538575L;
      if ((var8 & 1) != 0) {
         var1 = a<"r">(6641, 603201208939921095L ^ var4);
      }

      if ((var8 & 2) != 0) {
         var2 = a<"r">(6641, 603201208939921095L ^ var4);
      }

      if ((var8 & 4) != 0) {
         var3 = a<"r">(6641, 603201208939921095L ^ var4);
      }

      if ((var8 & b<"c">(23858, 3009488327340959328L ^ var4)) != 0) {
         var6 = m1.Y().X();
      }

      if ((var8 & b<"c">(22848, 322132203883373075L ^ var4)) != 0) {
         var7 = false;
      }

      this(var1, i, var2, var3, var6, var7);
   }

   @NotNull
   public final String e() {
      return this.K;
   }

   public final void l(long var1, @NotNull String var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"r">(22017, 528803287291387459L ^ var1));
      this.K = var3;
   }

   @NotNull
   public final String n() {
      return this.D;
   }

   public final void s(@NotNull String var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"r">(2666, 1398165155010759936L ^ var2));
      this.D = var1;
   }

   @NotNull
   public final String E() {
      return this.W;
   }

   public final void Q(@NotNull String var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"r">(2666, 1398127083288840720L ^ var2));
      this.W = var1;
   }

   @NotNull
   public final String u() {
      return this.O;
   }

   public final void c(@NotNull String var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"r">(2666, 1398095330116663511L ^ var2));
      this.O = var1;
   }

   public final boolean t() {
      return this.s;
   }

   public final void j(boolean var1) {
      this.s = var1;
   }

   @NotNull
   public final String Q() {
      return this.K;
   }

   @NotNull
   public final String L() {
      return this.D;
   }

   @NotNull
   public final String W() {
      return this.W;
   }

   @NotNull
   public final String S() {
      return this.O;
   }

   public final boolean g() {
      return this.s;
   }

   @NotNull
   public final r o(@NotNull String var1, @NotNull String var2, @NotNull String var3, long var4, @NotNull String var6, boolean var7) {
      var4 = a ^ var4;
      long i = var4 ^ 127876337868318L;
      Intrinsics.checkNotNullParameter(var1, a<"r">(20770, 2503936477778077259L ^ var4));
      Intrinsics.checkNotNullParameter(var2, a<"r">(27487, 7434989470225161274L ^ var4));
      Intrinsics.checkNotNullParameter(var3, a<"r">(29177, 4683383371951621785L ^ var4));
      Intrinsics.checkNotNullParameter(var6, a<"r">(1331, 7923883026959053394L ^ var4));
      return new r(var1, i, var2, var3, var6, var7);
   }

   public static r Q(r param0, String param1, String param2, long param3, String param5, String param6, boolean param7, int param8, Object param9) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/r.txt]
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 88414852506292L;
      boolean flag = this.s;
      String sx = this.O;
      String s1 = this.W;
      String s2 = this.D;
      String s3 = this.K;
      return a<"r">(9024, 6017058544449844395L ^ i)
         + s3
         + a<"r">(12241, 5881267515404548157L ^ i)
         + s2
         + a<"r">(9118, 7818803127268471921L ^ i)
         + s1
         + a<"r">(24025, 5490947779590064691L ^ i)
         + sx
         + a<"r">(25021, 6340356178213025368L ^ i)
         + flag
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 96069080906478L;
      int j = this.K.hashCode();
      j = j * b<"c">(9317, 5413315873729918908L ^ i) + this.D.hashCode();
      j = j * b<"c">(17964, 4300217171455432182L ^ i) + this.W.hashCode();
      j = j * b<"c">(17964, 4300217171455432182L ^ i) + this.O.hashCode();
      return j * b<"c">(17964, 4300217171455432182L ^ i) + Boolean.hashCode(this.s);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/r.txt]
   }

   @JvmStatic
   public static final void Y(r param0, CompositeEncoder param1, int param2, short param3, int param4, SerialDescriptor param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/r.txt]
   }

   public r(int param1, String param2, String param3, String param4, String param5, long param6, boolean param8, SerializationConstructorMarker param9) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/r.txt]
   }

   public r(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 73609641959534L;
      this(null, null, null, i, null, false, b<"c">(17964, 4300109044169063113L ^ var1), null);
   }

   static {
      long l1 = a ^ 72255269148272L;
      xm.a<"m">(0, 3522373501774610568L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[17];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/r/1.txt>";
      int k1 = 1862 /* encrypted table #0, raw/blobs/r/0.txt */;
      char c0 = '(';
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
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     c = new String[17];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[6];
                     int j = 0;
                     String sx = "\u0089F\u00eb\u00fb!\u00f1'\u00d0T\u001c/\u00016\u0006\u00ef~\u00f5R\u009f\u001by\u00b8\u0005\u00f9\f\u009a\u00bf\u0018\u00a3\u008dTy";
                     int k = "\u0089F\u00eb\u00fb!\u00f1'\u00d0T\u001c/\u00016\u0006\u00ef~\u00f5R\u009f\u001by\u00b8\u0005\u00f9\f\u009a\u00bf\u0018\u00a3\u008dTy"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(l2, b0).getBytes("ISO-8859-1");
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
                           long l = j2;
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
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= k) {
                                    e = along;
                                    f = new Integer[6];
                                    o = new z8(null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "~f\u00d9\u0081\u0012Q\u0097a\u00a2\u00ec\u00bd\u0089\u00fd/Q^";
                                 k = "~f\u00d9\u0081\u0012Q\u0097a\u00a2\u00ec\u00bd\u0089\u00fd/Q^".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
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
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u00b3\u00b4#\\\u00b9*\u00ac\u0084\u0080G\u00d8\u00e6\n\u00d7\u0082\u00aa\u0006\u009c\u00a9|\u009d\u00ec\u00ef`|d\u00ed\u000e\u0093\u00dc+\u00d2(\u00c4\u00f8=\u00d0\u00adZ\u00ee\u00b4\u00dd\f\u00fby\t\u0004Ov\u008d\u00e9\u00ad\u00e9\u00f6H\u00b7\u00c3G\u008d\u0084\u00be\u001b&\u0091\u0010\u00ca\u00ba\u00c5\u008cO\u00a6\u000f\u00ad";
                  k1 = "\u00b3\u00b4#\\\u00b9*\u00ac\u0084\u0080G\u00d8\u00e6\n\u00d7\u0082\u00aa\u0006\u009c\u00a9|\u009d\u00ec\u00ef`|d\u00ed\u000e\u0093\u00dc+\u00d2(\u00c4\u00f8=\u00d0\u00adZ\u00ee\u00b4\u00dd\f\u00fby\t\u0004Ov\u008d\u00e9\u00ad\u00e9\u00f6H\u00b7\u00c3G\u008d\u0084\u00be\u001b&\u0091\u0010\u00ca\u00ba\u00c5\u008cO\u00a6\u000f\u00ad"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void z(int var0) {
      B = var0;
   }

   public static int j() {
      return B;
   }

   public static int N() {
      int i = j();

      try {
         return i == 0 ? 85 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 4741;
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
            throw new RuntimeException("su/catlean/r", exception);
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
      String sx = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/r" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 20200;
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
            throw new RuntimeException("su/catlean/r", exception);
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
         throw new RuntimeException("su/catlean/r" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
