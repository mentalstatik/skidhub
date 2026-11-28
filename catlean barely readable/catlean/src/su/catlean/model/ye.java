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
import su.catlean.net.su;

public final class ye {
   @NotNull
   private final String b;
   @NotNull
   private final String X;
   @NotNull
   private final String n;
   @NotNull
   private final ch Z;
   private boolean M;
   private static int P;
   private static final long a = xf.a(640598308876277807L, 8200016623604536651L, MethodHandles.lookup().lookupClass()).a(204740484135590L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;
   private static final long i;

   public ye(@NotNull String var1, @NotNull String var2, @NotNull String var3, long var4, @NotNull ch var6, boolean var7) {
      var4 = a ^ var4;
      Intrinsics.checkNotNullParameter(var1, a<"l">(31220, 2417359638645345926L ^ var4));
      Intrinsics.checkNotNullParameter(var2, a<"l">(22449, 5109286741995692225L ^ var4));
      Intrinsics.checkNotNullParameter(var3, a<"l">(28360, 302485494276004277L ^ var4));
      Intrinsics.checkNotNullParameter(var6, a<"l">(17201, 4409678571982337098L ^ var4));
      super();
      this.b = var1;
      this.X = var2;
      this.n = var3;
      this.Z = var6;
      this.M = var7;
   }

   @NotNull
   public final String T() {
      return this.b;
   }

   @NotNull
   public final String b() {
      return this.X;
   }

   @NotNull
   public final String i() {
      return this.n;
   }

   @NotNull
   public final ch M() {
      return this.Z;
   }

   public final boolean C() {
      return this.M;
   }

   public final void o(boolean var1) {
      this.M = var1;
   }

   @NotNull
   public final String o() {
      return this.b;
   }

   @NotNull
   public final String I() {
      return this.X;
   }

   @NotNull
   public final String Y() {
      return this.n;
   }

   @NotNull
   public final ch F() {
      return this.Z;
   }

   public final boolean S() {
      return this.M;
   }

   @NotNull
   public final ye I(int var1, @NotNull String var2, @NotNull String var3, int var4, @NotNull String var5, @NotNull ch var6, boolean var7) {
      long ix = ((long)var1 << 32 | (long)var4 << 32 >>> 32) ^ a;
      long j = ix ^ 49521573440848L;
      Intrinsics.checkNotNullParameter(var2, a<"l">(1494, 1322940804221199137L ^ ix));
      Intrinsics.checkNotNullParameter(var3, a<"l">(25151, 7613515352881464521L ^ ix));
      Intrinsics.checkNotNullParameter(var5, a<"l">(21460, 8725870415751329060L ^ ix));
      Intrinsics.checkNotNullParameter(var6, a<"l">(18919, 4362321635833884446L ^ ix));
      return new ye(var2, var3, var5, j, var6, var7);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 51930629833746L;
      boolean flag = this.M;
      ch ch = this.Z;
      String s = this.n;
      String s1 = this.X;
      String s2 = this.b;
      return a<"l">(2746, 7057588425594124043L ^ ix)
         + s2
         + a<"l">(28994, 4900607001952275710L ^ ix)
         + s1
         + a<"l">(20491, 7423324861186993584L ^ ix)
         + s
         + a<"l">(27835, 756636640630493449L ^ ix)
         + ch
         + a<"l">(23009, 2538475501189031004L ^ ix)
         + flag
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 29513557541094L;
      int j = this.b.hashCode();
      j = j * b<"p">(18975, 6087449415124494362L ^ ix) + this.X.hashCode();
      j = j * b<"p">(3778, 560228433109839040L ^ ix) + this.n.hashCode();
      j = j * b<"p">(3778, 560228433109839040L ^ ix) + this.Z.hashCode();
      return j * b<"p">(3778, 560228433109839040L ^ ix) + Boolean.hashCode(this.M);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ye.txt]
   }

   public static void E(int var0) {
      P = var0;
   }

   public static int K() {
      return P;
   }

   public static int t() {
      int ix = K();

      try {
         return ix == 0 ? 45 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long j2 = a ^ 30027730660794L;
      xm.a<"m">(0, 1211497771891239921L, j2);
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
      String s1 = "<encrypted string table #1 — raw/blobs/ye/1.txt>";
      int i2 = 1065 /* encrypted table #0, raw/blobs/ye/0.txt */;
      char c0 = 16;
      int k2 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int k3 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte3).intern();
            switch (k3) {
               case 0:
                  astring[l1++] = s3;
                  if ((k2 += c0) >= i2) {
                     c = astring;
                     d = new String[13];
                     h = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int k = 1; k < 8; k++) {
                        abyte4[k] = (byte)(j2 << k * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[6];
                     int l = 0;
                     String s = "\u00baU\u00e4\u00c4\u00a5x\u00e4\u00bd!\u00b5\u00fb\u00e9\u0091'\u00eb\u0085\u00b9\u0013AKP\u0090\u00f7\u008e\u00e5\u00b8\u00fe\u00c8\u00dbE\r\u00f1";
                     int i1 = "\u00baU\u00e4\u00c4\u00a5x\u00e4\u00bd!\u00b5\u00fb\u00e9\u0091'\u00eb\u0085\u00b9\u0013AKP\u0090\u00f7\u008e\u00e5\u00b8\u00fe\u00c8\u00dbE\r\u00f1"
                        .length();
                     byte b0 = 0;

                     label46:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = l++;
                        long l2 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long j1 = l2;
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
                           long j3 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along1[k3] = j3;
                                 if (b0 >= i1) {
                                    f = along;
                                    g = new Integer[6];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte4[ix] = (byte)(j2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long j = -1754491887666756710L;
                                    byte[] abyte = cipher.doFinal(
                                       new byte[]{
                                          (byte)(j >>> 56),
                                          (byte)(j >>> 48),
                                          (byte)(j >>> 40),
                                          (byte)(j >>> 32),
                                          (byte)(j >>> 24),
                                          (byte)(j >>> 16),
                                          (byte)(j >>> 8),
                                          (byte)j
                                       }
                                    );
                                    long i3 = (abyte[0] & 255L) << 56
                                       | (abyte[1] & 255L) << 48
                                       | (abyte[2] & 255L) << 40
                                       | (abyte[3] & 255L) << 32
                                       | (abyte[4] & 255L) << 24
                                       | (abyte[5] & 255L) << 16
                                       | (abyte[6] & 255L) << 8
                                       | abyte[7] & 255L;
                                    byte b2 = -1;
                                    i = i3;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < i1) {
                                    continue label46;
                                 }

                                 s = "jxuA&qJ^\u00d0J\u0091x\u00eaz\u00ba*";
                                 i1 = "jxuA&qJ^\u00d0J\u0091x\u00eaz\u00ba*".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte1 = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = l++;
                           l2 = (abyte1[0] & 255L) << 56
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

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[l1++] = s3;
                  if ((k2 += c0) < i2) {
                     c0 = s1.charAt(k2);
                     continue label64;
                  }

                  s1 = "\u00c4\u00e6y}\u00e6 \u0095\u00f2\u00eeZD\u0089Q\u00e6\u00b3\u00cb\u00d9\u00fb\u00d2b5_\u00c6\u0080\u0010j\u0088_\u00c4\u00e3+i\u00dd\u00c8tFb)\u00c1\"b";
                  i2 = "\u00c4\u00e6y}\u00e6 \u0095\u00f2\u00eeZD\u0089Q\u00e6\u00b3\u00cb\u00d9\u00fb\u00d2b5_\u00c6\u0080\u0010j\u0088_\u00c4\u00e3+i\u00dd\u00c8tFb)\u00c1\"b"
                     .length();
                  c0 = 24;
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            k3 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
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

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 1402;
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
            throw new RuntimeException("su/catlean/ye", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[ix].getBytes("ISO-8859-1");
         d[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(ix, j);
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
         throw new RuntimeException("su/catlean/ye" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 24112;
      if (g[ix] == null) {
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
         long j = f[ix];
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
            throw new RuntimeException("su/catlean/ye", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[ix] = k;
      }

      return g[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(ix, j);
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
         throw new RuntimeException("su/catlean/ye" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
