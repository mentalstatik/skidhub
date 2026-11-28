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
import su.catlean.api.IPasteable;
import su.catlean.event.bus.Gofra;

public final class yx {
   private static final long a = xf.a(-996970262254044504L, -1606379906089964674L, MethodHandles.lookup().lookupClass()).a(73212059806475L);
   private static final String b;
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e;

   public static final void F(@NotNull IPasteable var0, long var1) {
      var1 = a ^ var1;
      Module[] a_71 = xm.a<"m">(4180749544175688363L, var1);
      Intrinsics.checkNotNullParameter(var0, b);
      Gofra gofra = Gofra.INSTANCE;
      Object[] aobject = new Object[a<"z">(17669, 5667050923838025118L ^ var1)];
      aobject[0] = var0;
      aobject[1] = un.W;
      aobject[2] = cb.Y;
      aobject[3] = zc.g;
      aobject[4] = qh.C;
      aobject[5] = yu.s;
      aobject[a<"z">(22323, 2769963330853191584L ^ var1)] = su.r;
      aobject[a<"z">(24184, 1804316903974450943L ^ var1)] = ws.K;
      aobject[a<"z">(9999, 5866165428189450123L ^ var1)] = n8.D;
      aobject[a<"z">(6445, 8697298546247233973L ^ var1)] = p2.N;
      aobject[a<"z">(32385, 4713052081852421642L ^ var1)] = vc.r;
      aobject[a<"z">(7882, 8142255323935471187L ^ var1)] = gl.D;
      aobject[a<"z">(16764, 7384940505826994678L ^ var1)] = vo.W;
      aobject[a<"z">(17822, 6832187423582039319L ^ var1)] = kk.Q;
      aobject[a<"z">(4186, 3398975390054742223L ^ var1)] = t5.U;
      aobject[a<"z">(18589, 6094568286893416448L ^ var1)] = w7.g;
      aobject[a<"z">(15919, 708068498746267312L ^ var1)] = ty.E;
      aobject[a<"z">(22469, 6850854881282244421L ^ var1)] = lo.C;
      aobject[a<"z">(14240, 5804524146992897841L ^ var1)] = t0.u;
      aobject[a<"z">(7010, 7018137821990515683L ^ var1)] = tf.a;
      aobject[a<"z">(19939, 886515371841496430L ^ var1)] = px.v;
      aobject[a<"z">(13468, 1152530080770841626L ^ var1)] = hl.i;
      aobject[a<"z">(20088, 6962245969774520038L ^ var1)] = w4.W;
      aobject[a<"z">(11731, 4052095091376604489L ^ var1)] = zi.N;
      aobject[a<"z">(26310, 2202802898447765060L ^ var1)] = dz.i;
      aobject[a<"z">(30289, 3897156654142299843L ^ var1)] = m7.M;
      aobject[a<"z">(8789, 5253295878603852509L ^ var1)] = cn.z;
      aobject[a<"z">(21907, 3417713408675069188L ^ var1)] = u6.H;
      aobject[a<"z">(597, 3876629933937486537L ^ var1)] = mt.h;
      aobject[a<"z">(28533, 7894783354348341238L ^ var1)] = vg.d;
      aobject[a<"z">(23634, 1095243755484132550L ^ var1)] = sf.q;
      aobject[a<"z">(5627, 1871812276792393067L ^ var1)] = h3.M;
      aobject[a<"z">(11773, 3780033211032978808L ^ var1)] = l0.f;
      aobject[a<"z">(2430, 6202267530090668520L ^ var1)] = t9.a;
      gofra.plugAll(aobject);
      Module[] a_7 = a_71;
      if (a_7 != null) {
         int i = xm.a<"m">(4228741181197993445L, var1);
         xm.a<"m">(++i, 4224382404237505460L, var1);
      }
   }

   static {
      long i1 = a ^ 125568715438255L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      byte[] abyte2 = cipher1.doFinal("\u00d25\u00a9Y{\u00ec\u00f3Q".getBytes("ISO-8859-1"));
      String s1 = a(abyte2).intern();
      int i2 = -1;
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
      long[] along = new long[29];
      int j = 0;
      String s = "<encrypted string table #1 — raw/blobs/yx/1.txt>";
      int k = 886 /* encrypted table #0, raw/blobs/yx/0.txt */;
      byte b0 = 0;

      label29:
      while (true) {
         i2 = b0;
         b0 += 8;
         byte[] abyte = s.substring(i2, b0).getBytes("ISO-8859-1");
         long[] along1 = along;
         i2 = j++;
         long k1 = (abyte[0] & 255L) << 56
            | (abyte[1] & 255L) << 48
            | (abyte[2] & 255L) << 40
            | (abyte[3] & 255L) << 32
            | (abyte[4] & 255L) << 24
            | (abyte[5] & 255L) << 16
            | (abyte[6] & 255L) << 8
            | abyte[7] & 255L;
         byte b2 = -1;

         while (true) {
            long l = k1;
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
            switch (b2) {
               case 0:
                  along1[i2] = l1;
                  if (b0 >= k) {
                     c = along;
                     d = new Integer[29];
                     return;
                  }
                  break;
               default:
                  along1[i2] = l1;
                  if (b0 < k) {
                     continue label29;
                  }

                  s = "S\u00fcNH#\u0087\u0019\\*\u00913{\u00ad\u00da\u00be\"";
                  k = "S\u00fcNH#\u0087\u0019\\*\u00913{\u00ad\u00da\u00be\"".length();
                  b0 = 0;
            }

            byte b1 = b0;
            b0 += 8;
            abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
            along1 = along;
            i2 = j++;
            k1 = (abyte[0] & 255L) << 56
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

   private static int a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 21262;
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
            throw new RuntimeException("su/catlean/yx", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         d[i] = k;
      }

      return d[i];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/yx" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
