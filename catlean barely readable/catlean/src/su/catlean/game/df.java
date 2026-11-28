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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

final class df {
   @NotNull
   private final String T;
   @NotNull
   private final String A;
   @NotNull
   private final gi v;
   private final int U;
   @Nullable
   private final ItemStack Z;
   private float N;
   @NotNull
   private final ch J;
   private final float P;
   @NotNull
   private final ii r;
   @NotNull
   private final z d;
   private static final long a = xf.a(-8228427225100361641L, -4383389109357073051L, MethodHandles.lookup().lookupClass()).a(55421928175489L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;
   private static final long i;

   public df(@NotNull String param1, @NotNull String param2, @NotNull gi param3, int param4, @Nullable ItemStack param5, long param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/df.txt]
   }

   public df(String var1, String var2, gi var3, long var4, int var6, ItemStack var7, int var8, DefaultConstructorMarker var9, byte var10) {
      long ix = (var4 << 8 | (long)var10 << 56 >>> 56) ^ a;
      long j = ix ^ 58118985530691L;
      if ((var8 & b<"c">(24767, 7608459796517173669L ^ ix)) != 0) {
         var7 = null;
      }

      this(var1, var2, var3, var6, var7, j);
   }

   @NotNull
   public final String U() {
      return this.T;
   }

   @NotNull
   public final String l() {
      return this.A;
   }

   @NotNull
   public final gi S() {
      return this.v;
   }

   public final int E() {
      return this.U;
   }

   @Nullable
   public final ItemStack b() {
      return this.Z;
   }

   public final float m() {
      return this.N;
   }

   public final void l(float var1) {
      this.N = var1;
   }

   @NotNull
   public final ch a() {
      return this.J;
   }

   public final float H() {
      return this.P;
   }

   @NotNull
   public final ii g() {
      return this.r;
   }

   @NotNull
   public final z f() {
      return this.d;
   }

   public final boolean O(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 113515692094040L;
      return this.r.X(ix, this.U);
   }

   @NotNull
   public final String v() {
      return this.T;
   }

   @NotNull
   public final String X() {
      return this.A;
   }

   @NotNull
   public final gi y() {
      return this.v;
   }

   public final int P() {
      return this.U;
   }

   @Nullable
   public final ItemStack r() {
      return this.Z;
   }

   @NotNull
   public final df c(long var1, @NotNull String var3, @NotNull String var4, @NotNull gi var5, int var6, @Nullable ItemStack var7) {
      var1 = a ^ var1;
      long ix = var1 ^ 66198928340958L;
      Intrinsics.checkNotNullParameter(var3, a<"h">(14577, 5703918018199832346L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"h">(4467, 5386040455595028112L ^ var1));
      Intrinsics.checkNotNullParameter(var5, a<"h">(4198, 8017821779601616780L ^ var1));
      return new df(var3, var4, var5, var6, var7, ix);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/df.txt]
   public static df s(df var0, String var1, String var2, gi var3, int var4, long var5, ItemStack var7, int var8, byte var9, Object var10) {
      long ix = (var5 << 8 | (long)var9 << 56 >>> 56) ^ a;
      long j = ix ^ 34536530449210L;
      String s = xm.a<"m">(-4022327212689492514L, ix);

      int k;
      label89: {
         label88: {
            try {
               k = var8 & 1;
               if (s == null) {
                  break label89;
               }

               if (k == 0) {
                  break label88;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception5) {
               throw xm.a<"m">(nowhenbranchmatchedexception5, -3986880505379732266L, ix);
            }

            var1 = var0.T;
         }

         k = var8 & 2;
      }

      String s1;
      label80: {
         label79: {
            label78: {
               try {
                  s1 = s;
                  if (var5 <= 0L) {
                     break label80;
                  }

                  if (s == null) {
                     break label79;
                  }

                  if (k == 0) {
                     break label78;
                  }
               } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception4) {
                  throw xm.a<"m">(nowhenbranchmatchedexception4, -3986880505379732266L, ix);
               }

               var2 = var0.A;
            }

            k = var8 & 4;
         }

         try {
            s1 = s;
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception1) {
            throw xm.a<"m">(nowhenbranchmatchedexception1, -3986880505379732266L, ix);
         }
      }

      label67: {
         label66: {
            label65: {
               try {
                  if (var9 >= 0) {
                     break label67;
                  }

                  if (s1 == null) {
                     break label66;
                  }

                  if (k == 0) {
                     break label65;
                  }
               } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception3) {
                  throw xm.a<"m">(nowhenbranchmatchedexception3, -3986880505379732266L, ix);
               }

               var3 = var0.v;
            }

            k = var8 & b<"c">(12702, 2807066080335560669L ^ ix);
         }

         try {
            s1 = s;
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
            throw xm.a<"m">(nowhenbranchmatchedexception, -3986880505379732266L, ix);
         }
      }

      label54: {
         label53: {
            try {
               if (s1 == null) {
                  break label54;
               }

               if (k == 0) {
                  break label53;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception2) {
               throw xm.a<"m">(nowhenbranchmatchedexception2, -3986880505379732266L, ix);
            }

            var4 = var0.U;
         }

         k = var8 & b<"c">(1299, 9118744067908422484L ^ ix);
      }

      if (k != 0) {
         var7 = var0.Z;
      }

      return var0.c(j, var1, var2, var3, var4, var7);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 126658137626435L;
      ItemStack itemstack = this.Z;
      int j = this.U;
      gi gi = this.v;
      String s = this.A;
      String s1 = this.T;
      return a<"h">(6628, 8107975514013641560L ^ ix)
         + s1
         + a<"h">(12696, 645140170323985190L ^ ix)
         + s
         + a<"h">(32193, 7461443026342301564L ^ ix)
         + gi
         + a<"h">(28041, 7723821093170143025L ^ ix)
         + j
         + a<"h">(1824, 618856844055983519L ^ ix)
         + itemstack
         + ")";
   }

   @Override
   public int hashCode() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/df.txt]
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/df.txt]
   }

   static {
      long k1 = a ^ 68715713165104L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k1 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[11];
      int i2 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/df/1.txt>";
      int j2 = 744 /* encrypted table #0, raw/blobs/df/0.txt */;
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
                  astring[i2++] = s3;
                  if ((k2 += c0) >= j2) {
                     b = astring;
                     c = new String[11];
                     h = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int k = 1; k < 8; k++) {
                        abyte4[k] = (byte)(k1 << k * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int l = 0;
                     String s = "\u0012g\u0000\u00b5\u00e1r\r\u00a1\u00a9:\u008f8lrO\u00f1\u00e5\u00e4\u00db\u00c4S\u00cc\u00ac\t";
                     int i1 = "\u0012g\u0000\u00b5\u00e1r\r\u00a1\u00a9:\u008f8lrO\u00f1\u00e5\u00e4\u00db\u00c4S\u00cc\u00ac\t".length();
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
                                    g = new Integer[5];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte4[ix] = (byte)(k1 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long j = -3214021680229365084L;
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

                                 s = "k\u00e4F\u008e\u0015\u00cd\u0083\u00b4\u0099\u00946)\u00caT\u00c7*";
                                 i1 = "k\u00e4F\u008e\u0015\u00cd\u0083\u00b4\u0099\u00946)\u00caT\u00c7*".length();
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
                  astring[i2++] = s3;
                  if ((k2 += c0) < j2) {
                     c0 = s1.charAt(k2);
                     continue label64;
                  }

                  s1 = "gR\u0080\u008cw\u00c4K\u00ce\u00e03]\u0013\u00f4\u00db\u0095J\u00102\u00f8>8\u0087L\u00cc(\u008e\u0083\u0005\u00bf\u00b6\u00db\u00b6\u0093";
                  j2 = "gR\u0080\u008cw\u00c4K\u00ce\u00e03]\u0013\u00f4\u00db\u0095J\u00102\u00f8>8\u0087L\u00cc(\u008e\u0083\u0005\u00bf\u00b6\u00db\u00b6\u0093"
                     .length();
                  c0 = 16;
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            k3 = 0;
         }
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 11015;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/df", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
         c[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[ix];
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
         throw new RuntimeException("su/catlean/df" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 1898;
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
            throw new RuntimeException("su/catlean/df", exception);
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
         throw new RuntimeException("su/catlean/df" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
