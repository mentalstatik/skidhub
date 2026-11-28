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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.module.Module;

public final class ps extends p8 {
   private static Module[] i;
   private static final long a = xf.a(-8760690706955552371L, 6121790253323403799L, MethodHandles.lookup().lookupClass()).a(79291108877895L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long k;

   public ps(char var1, int var2, @NotNull v1 var3, short var4, int var5, @NotNull Function0 var6) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      long i1 = ix ^ 128126974487819L;
      int j = (int)((ix ^ 128126974487819L) >>> 32);
      int kx = (int)((ix ^ 128126974487819L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var3, b<"h">(31447, 2524337438455452522L ^ ix));
      Intrinsics.checkNotNullParameter(var6, b<"h">(28015, 8934470162158470355L ^ ix));
      super(j, (char)kx, var3, var5, ps::X, l);
   }

   private static final Unit X(Function0 var0) {
      var0.invoke();
      return Unit.INSTANCE;
   }

   public static void F(Module[] var0) {
      i = var0;
   }

   public static Module[] z() {
      return i;
   }

   static {
      long k1 = a ^ 1640690529179L;
      Module[] a_7 = new Module[2];
      xm.a<"m">(a_7, 7016857145804557639L, k1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int kx = 1; kx < 8; kx++) {
         abyte2[kx] = (byte)(k1 << kx * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int i1 = 0;
      String s = "I\u0010\u00d9\u00da\t\u00a2U\u00b9<\u00a7>zp\u0080\u00c6\u0086\u00d6\u0083\u00dc?t\u0007\u0016\u00d4hu\u00f8\u00e9\u00ae@Y\u00c2\u0010\u0013\u00d5I\u00e3\u00d3\u00c2\u00cb\u00cf\u008e\u00ba\u008c\u0004%\u00ddx6";
      int j1 = "I\u0010\u00d9\u00da\t\u00a2U\u00b9<\u00a7>zp\u0080\u00c6\u0086\u00d6\u0083\u00dc?t\u0007\u0016\u00d4hu\u00f8\u00e9\u00ae@Y\u00c2\u0010\u0013\u00d5I\u00e3\u00d3\u00c2\u00cb\u00cf\u008e\u00ba\u008c\u0004%\u00ddx6"
         .length();
      char c0 = ' ';
      int l = -1;

      while (true) {
         byte[] abyte1 = cipher1.doFinal(s.substring(++l, l + c0).getBytes("ISO-8859-1"));
         String s1 = b(abyte1).intern();
         byte b0 = -1;
         astring[i1++] = s1;
         if ((l += c0) >= j1) {
            f = astring;
            g = new String[2];
            Cipher cipher;
            Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int ix = 1; ix < 8; ix++) {
               abyte2[ix] = (byte)(k1 << ix * 8 >>> 56);
            }

            cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
            long j = -2672393585440396758L;
            byte[] abyte = cipher.doFinal(
               new byte[]{(byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j}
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
            k = l1;
            return;
         }

         c0 = s.charAt(l);
      }
   }

   private static String b(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 28444;
      if (g[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])h.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ps", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = f[ix].getBytes("ISO-8859-1");
         g[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = b(ix, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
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
         throw new RuntimeException("su/catlean/ps" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
