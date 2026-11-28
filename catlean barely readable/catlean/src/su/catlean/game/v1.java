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
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.mixin.accessors.LocalPlayerAccessor;
import su.catlean.model.enums.n;
import su.catlean.net.su;

public final class v1 {
   @NotNull
   public static final na C;
   private float d;
   private float E;
   private boolean e;
   @NotNull
   private nr y;
   private static int[] V;
   private static final long a = xf.a(-8958651141132161529L, -4774389152220670351L, MethodHandles.lookup().lookupClass()).a(277912316625860L);
   private static final String[] b;
   private static final String[] c;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   public v1(float var1, long var2, float var4, boolean var5, @NotNull nr var6) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var6, a<"e">(26615, 714850687375538390L ^ var2));
      super();
      this.d = var1;
      this.E = var4;
      this.e = var5;
      this.y = var6;
   }

   public v1(float var1, float var2, boolean var3, long var4, nr var6, int var7, DefaultConstructorMarker var8) {
      var4 = a ^ var4;
      long ix = var4 ^ 16816309176789L;
      if ((var7 & 4) != 0) {
         var3 = false;
      }

      if ((var7 & b<"v">(13195, 6731459965163579799L ^ var4)) != 0) {
         var6 = nr.NONE;
      }

      this(var1, ix, var2, var3, var6);
   }

   public final float V() {
      return this.d;
   }

   public final void v(float var1) {
      this.d = var1;
   }

   public final float a() {
      return this.E;
   }

   public final void K(float var1) {
      this.E = var1;
   }

   public final boolean W() {
      return this.e;
   }

   public final void a(boolean var1) {
      this.e = var1;
   }

   @NotNull
   public final nr n() {
      return this.y;
   }

   public final void D(@NotNull nr var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"e">(1319, 677128055571380529L ^ var2));
      this.y = var1;
   }

   @NotNull
   public final v1 v(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 61463401052547L;
      long j = var1 ^ 25189661072267L;
      double d0 = Math.pow(((Number)lz.B(ix).options.sensitivity().get()).doubleValue() * 0.6 + 0.2, 3) * 8.0 * 0.15F;
      float f2 = this.d;
      LocalPlayer localplayer = lz.l(j);
      Intrinsics.checkNotNull(localplayer, a<"e">(18068, 7900466969251175961L ^ var1));
      float fx = Mth.wrapDegrees(f2 - ((LocalPlayerAccessor)localplayer).getLastYaw());
      f2 = this.E;
      localplayer = lz.l(j);
      Intrinsics.checkNotNull(localplayer, a<"e">(4561, 5072838446494419295L ^ var1));
      float f1 = Mth.wrapDegrees(f2 - ((LocalPlayerAccessor)localplayer).getLastPitch());
      double d1 = MathKt.roundToInt(fx / d0) * d0;
      double d2 = MathKt.roundToInt(f1 / d0) * d0;
      localplayer = lz.l(j);
      Intrinsics.checkNotNull(localplayer, a<"e">(4561, 5072838446494419295L ^ var1));
      this.d = ((LocalPlayerAccessor)localplayer).getLastYaw() + (float)d1;
      localplayer = lz.l(j);
      Intrinsics.checkNotNull(localplayer, a<"e">(4561, 5072838446494419295L ^ var1));
      this.E = RangesKt.coerceIn(((LocalPlayerAccessor)localplayer).getLastPitch() + (float)d2, -90.0F, 90.0F);
      return this;
   }

   @NotNull
   public final v1 A(@NotNull nr var1) {
      Intrinsics.checkNotNullParameter(var1, "v");
      this.y = var1;
      return this;
   }

   @NotNull
   public final v1 Y(boolean var1) {
      this.e = var1;
      return this;
   }

   public final float U() {
      return this.d;
   }

   public final float e() {
      return this.E;
   }

   public final boolean Y() {
      return this.e;
   }

   @NotNull
   public final nr l() {
      return this.y;
   }

   @NotNull
   public final v1 s(float var1, float var2, boolean var3, @NotNull nr var4, long var5) {
      var5 = a ^ var5;
      long ix = var5 ^ 29687012193933L;
      Intrinsics.checkNotNullParameter(var4, a<"e">(22379, 798813200277221117L ^ var5));
      return new v1(var1, ix, var2, var3, var4);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/v1.txt]
   public static v1 x(v1 var0, float var1, float var2, boolean var3, long var4, nr var6, int var7, Object var8) {
      var4 = a ^ var4;
      long ix = var4 ^ 135945986562275L;
      String s = xm.a<"m">(391075725644755505L, var4);

      int j;
      label65: {
         label64: {
            try {
               j = var7 & 1;
               if (s == null) {
                  break label65;
               }

               if (j == 0) {
                  break label64;
               }
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, 395203054081137381L, var4);
            }

            var1 = var0.d;
         }

         j = var7 & 2;
      }

      String s1;
      label56: {
         label55: {
            label54: {
               try {
                  s1 = s;
                  if (var4 <= 0L) {
                     break label56;
                  }

                  if (s == null) {
                     break label55;
                  }

                  if (j == 0) {
                     break label54;
                  }
               } catch (NumberFormatException numberformatexception2) {
                  throw xm.a<"m">(numberformatexception2, 395203054081137381L, var4);
               }

               var2 = var0.E;
            }

            j = var7 & 4;
         }

         try {
            s1 = s;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 395203054081137381L, var4);
         }
      }

      label43: {
         label42: {
            try {
               if (s1 == null) {
                  break label43;
               }

               if (j == 0) {
                  break label42;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 395203054081137381L, var4);
            }

            var3 = var0.e;
         }

         j = var7 & b<"v">(7708, 6445631913253155718L ^ var4);
      }

      if (j != 0) {
         var6 = var0.y;
      }

      return var0.s(var1, var2, var3, var6, ix);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 107098651808337L;
      nr nr = this.y;
      boolean flag = this.e;
      float fx = this.E;
      float f1 = this.d;
      return a<"e">(24611, 2552718038785595240L ^ ix)
         + f1
         + a<"e">(7723, 4317502480244926821L ^ ix)
         + fx
         + a<"e">(6558, 4557150064490737364L ^ ix)
         + flag
         + a<"e">(3914, 8019553100367820803L ^ ix)
         + nr
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 108115476895254L;
      int j = Float.hashCode(this.d);
      j = j * b<"v">(1666, 1412860065385048414L ^ ix) + Float.hashCode(this.E);
      j = j * b<"v">(10424, 4541411813177870182L ^ ix) + Boolean.hashCode(this.e);
      return j * b<"v">(10424, 4541411813177870182L ^ ix) + this.y.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/v1.txt]
   }

   static {
      long l1 = a ^ 115361350932705L;
      int[] aint = new int[1];
      xm.a<"m">(aint, -3918969021114797183L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/v1/1.txt>";
      int k1 = 1567 /* encrypted table #0, raw/blobs/v1/0.txt */;
      char c0 = ' ';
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
                     c = new String[9];
                     i = new HashMap(13);
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int j = 0;
                     String s = "\u001a\u00c7C\u00c9x\u0098\u00e8\u00ee\u0085\u00b9\u00afz\u00ac\u00e8\u00e0\u00f3";
                     int k = "\u001a\u00c7C\u00c9x\u0098\u00e8\u00ee\u0085\u00b9\u00afz\u00ac\u00e8\u00e0\u00f3".length();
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
                                    g = along;
                                    h = new Integer[4];
                                    C = new na(null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "r\u0004\u0000\u00ea\u00fau\u008f\u009b4Y\u00e6\u0080\u0015\u00d7\u00b6h";
                                 k = "r\u0004\u0000\u00ea\u00fau\u008f\u009b4Y\u00e6\u0080\u0015\u00d7\u00b6h".length();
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
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u00c7p-?\u0080M\u009a\u001e:D\u00b8\u0006\u0011\u007f\u00ee\u0088\u00ean)\u00b4b\u00d9\u00b9\u00e9 \u00e2:gV\u00df\u00cfV\u0010F\u00c7\u00a7\u008bw\u008b\u00d9\u00c4\u00c8\u00fe\u00e8\u0010\u0098\u00ba7`";
                  k1 = "\u00c7p-?\u0080M\u009a\u001e:D\u00b8\u0006\u0011\u007f\u00ee\u0088\u00ean)\u00b4b\u00d9\u00b9\u00e9 \u00e2:gV\u00df\u00cfV\u0010F\u00c7\u00a7\u008bw\u008b\u00d9\u00c4\u00c8\u00fe\u00e8\u0010\u0098\u00ba7`"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void V(int[] var0) {
      V = var0;
   }

   public static int[] i() {
      return V;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 13600;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])f.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/v1", exception);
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
         throw new RuntimeException("su/catlean/v1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 10741;
      if (h[ix] == null) {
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
         long j = g[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])i.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/v1", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/v1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
