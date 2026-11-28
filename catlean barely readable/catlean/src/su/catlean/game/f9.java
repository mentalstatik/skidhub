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
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class f9 {
   private long R;
   private int m;
   @NotNull
   private Vec3 o;
   private boolean D;
   private double f;
   private static final long a = xf.a(-933862150351895826L, 4904133094603789108L, MethodHandles.lookup().lookupClass()).a(219928250567276L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] g;
   private static final Map h;
   private static final long i;

   public f9(long var1, int var3, @NotNull Vec3 var4, boolean var5, long var6) {
      var6 = a ^ var6;
      long ix = var6 ^ 63233877294537L;
      Intrinsics.checkNotNullParameter(var4, a<"c">(16082, 6283591455486395022L ^ var6));
      super();
      this.R = var1;
      this.m = var3;
      this.o = var4;
      this.D = var5;
      this.f = lz.l(ix).distanceToSqr(this.o);
   }

   public final long t() {
      return this.R;
   }

   public final void x(long var1) {
      this.R = var1;
   }

   @NotNull
   public final Vec3 h() {
      return this.o;
   }

   public final void B(int var1, int var2, short var3, @NotNull Vec3 var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var4, a<"c">(32682, 9094277260661429478L ^ ix));
      this.o = var4;
   }

   public final boolean J() {
      return this.D;
   }

   public final void V(boolean var1) {
      this.D = var1;
   }

   public final double f() {
      return this.f;
   }

   public final void R(double var1) {
      this.f = var1;
   }

   public final boolean Y(int param1, int param2, char param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f9.txt]
   }

   public final void L(int param1, int param2, char param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f9.txt]
   }

   public final boolean U(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f9.txt]
   }

   public final long T() {
      return this.R;
   }

   private final int v() {
      return this.m;
   }

   @NotNull
   public final Vec3 H() {
      return this.o;
   }

   public final boolean j() {
      return this.D;
   }

   @NotNull
   public final f9 v(long var1, long var3, int var5, @NotNull Vec3 var6, boolean var7) {
      var3 = a ^ var3;
      long ix = var3 ^ 120933907105514L;
      Intrinsics.checkNotNullParameter(var6, a<"c">(20503, 6585060676992087670L ^ var3));
      return new f9(var1, var5, var6, var7, ix);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 22774756996814L;
      boolean flag = this.D;
      Vec3 vec3 = this.o;
      int j = this.m;
      long k = this.R;
      return a<"c">(6466, 3886730073086674159L ^ ix)
         + k
         + a<"c">(10711, 4127271502190441595L ^ ix)
         + j
         + a<"c">(22250, 5365491510407826252L ^ ix)
         + vec3
         + a<"c">(22358, 7232176671115610873L ^ ix)
         + flag
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 51452105062408L;
      int j = Long.hashCode(this.R);
      j = j * b<"y">(11692, 6235129185605843537L ^ ix) + Integer.hashCode(this.m);
      j = j * b<"y">(27469, 3244727042629090482L ^ ix) + this.o.hashCode();
      return j * b<"y">(27469, 3244727042629090482L ^ ix) + Boolean.hashCode(this.D);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f9.txt]
   }

   static {
      long k1 = a ^ 106368860488278L;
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
      String s1 = "<encrypted string table #1 — raw/blobs/f9/1.txt>";
      int j2 = 943 /* encrypted table #0, raw/blobs/f9/0.txt */;
      char c0 = 24;
      int k2 = -1;

      label56:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int i3 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte3).intern();
            switch (i3) {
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
                     long[] along = new long[3];
                     int l = 0;
                     String s = "\u0012Z\u0013\u000e\u007f|\u00e9\u001eO\u0000\u008d\u00a3\u00d2\u00dd?\u0084j\u00f6\u0012\u00bd\u00cd\u009cf;";
                     int i1 = "\u0012Z\u0013\u000e\u007f|\u00e9\u001eO\u0000\u008d\u00a3\u00d2\u00dd?\u0084j\u00f6\u0012\u00bd\u00cd\u009cf;".length();
                     byte b0 = 0;

                     do {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(i3, b0).getBytes("ISO-8859-1");
                        i3 = l++;
                        long j1 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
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
                        byte b2 = -1;
                        along[i3] = j3;
                     } while (b0 < i1);

                     e = along;
                     g = new Integer[3];
                     Cipher cipher;
                     cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte4[ix] = (byte)(k1 << ix * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long j = 920962043133082030L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long l2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     byte b1 = -1;
                     i = l2;
                     return;
                  }

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[i2++] = s3;
                  if ((k2 += c0) < j2) {
                     c0 = s1.charAt(k2);
                     continue label56;
                  }

                  s1 = "E\u0097O\u000b\u000eu\u001d]\u0013S%'\u00a6\u00f6\u00c8\u00d8\u00103\u00c3\u00b8X\u00e7\u000f\u0095L\u0003\u00a4\u00fa\u00cfO\u00d2\u00b0\u008d";
                  j2 = "E\u0097O\u000b\u000eu\u001d]\u0013S%'\u00a6\u00f6\u00c8\u00d8\u00103\u00c3\u00b8X\u00e7\u000f\u0095L\u0003\u00a4\u00fa\u00cfO\u00d2\u00b0\u008d"
                     .length();
                  c0 = 16;
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            i3 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 14267;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/f9", exception);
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
         throw new RuntimeException("su/catlean/f9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 13101;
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
         long j = e[ix];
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
            throw new RuntimeException("su/catlean/f9", exception);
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
         throw new RuntimeException("su/catlean/f9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
