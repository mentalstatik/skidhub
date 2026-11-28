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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

final class k2 {
   @NotNull
   private final Runnable X;
   private int B;
   private byte k;
   private boolean p;
   private long o;
   private static final long a = xf.a(-3576027837721028263L, -1235901156059322899L, MethodHandles.lookup().lookupClass()).a(100766954860518L);
   private static final String b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e;

   public k2(@NotNull Runnable var1, long var2, int var4, byte var5, int var6, boolean var7, long var8) {
      long i = (var2 << 32 | (long)var6 << 32 >>> 32) ^ a;
      String s1 = xm.a<"m">(876308571373820671L, i);
      Intrinsics.checkNotNullParameter(var1, b);
      String s = s1;
      super();
      this.X = var1;
      this.B = var4;
      this.k = var5;
      this.p = var7;
      this.o = var8;
      if (s == null) {
         int j = xm.a<"m">(882957999173038858L, i);
         xm.a<"m">(++j, 887034606567523675L, i);
      }
   }

   public k2(long var1, Runnable var3, int var4, byte var5, boolean var6, long var7, int var9, DefaultConstructorMarker var10) {
      var1 = a ^ var1;
      long i = (var1 ^ 94157629980166L) >>> 32;
      int j = (int)((var1 ^ 94157629980166L) << 32 >>> 32);
      if ((var9 & 4) != 0) {
         var5 = a<"h">(3571, 3265697034002840757L ^ var1);
      }

      if ((var9 & a<"h">(12831, 8551072924324299610L ^ var1)) != 0) {
         var6 = true;
      }

      if ((var9 & a<"h">(3021, 7620295838663424649L ^ var1)) != 0) {
         var7 = lz.S();
      }

      this(var3, i, var4, (byte)var5, j, var6, var7);
   }

   @NotNull
   public final Runnable r() {
      return this.X;
   }

   public final int O() {
      return this.B;
   }

   public final void P(int var1) {
      this.B = var1;
   }

   public final byte b() {
      return this.k;
   }

   public final void Z(byte var1) {
      this.k = var1;
   }

   public final boolean K() {
      return this.p;
   }

   public final void p(boolean var1) {
      this.p = var1;
   }

   public final long j() {
      return this.o;
   }

   public final void b(long var1) {
      this.o = var1;
   }

   public final boolean k(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k2.txt]
   }

   static {
      long i1 = a ^ 35869711606205L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      byte[] abyte2 = cipher1.doFinal("\u00ecP<\u008fm\u00aczK".getBytes("ISO-8859-1"));
      String s1 = a(abyte2).intern();
      int k1 = -1;
      b = s1;
      e = new HashMap(13);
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
      String s = "K\u00eaz\u00b9u;\u00c0sq\u008e\u00bb\u0007\u00c0\u00e9T\u0019x\u00ecb\u00f4\u0080f\u007fZ";
      int kx = "K\u00eaz\u00b9u;\u00c0sq\u008e\u00bb\u0007\u00c0\u00e9T\u0019x\u00ecb\u00f4\u0080f\u007fZ".length();
      byte b0 = 0;

      do {
         k1 = b0;
         b0 += 8;
         byte[] abyte = s.substring(k1, b0).getBytes("ISO-8859-1");
         k1 = j++;
         long l = (abyte[0] & 255L) << 56
            | (abyte[1] & 255L) << 48
            | (abyte[2] & 255L) << 40
            | (abyte[3] & 255L) << 32
            | (abyte[4] & 255L) << 24
            | (abyte[5] & 255L) << 16
            | (abyte[6] & 255L) << 8
            | abyte[7] & 255L;
         byte[] abyte1 = cipher.doFinal(
            new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l}
         );
         long l1 = (abyte1[0] & 255L) << 56
            | (abyte1[1] & 255L) << 48
            | (abyte1[2] & 255L) << 40
            | (abyte1[3] & 255L) << 32
            | (abyte1[4] & 255L) << 24
            | (abyte1[5] & 255L) << 16
            | (abyte1[6] & 255L) << 8
            | abyte1[7] & 255L;
         byte b1 = -1;
         along[k1] = l1;
      } while (b0 < kx);

      c = along;
      d = new Integer[3];
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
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

   private static int a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 7391;
      if (d[i] == null) {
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
         long j = c[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])e.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/k2", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         d[i] = kx;
      }

      return d[i];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int kx = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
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
         throw new RuntimeException("su/catlean/k2" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
