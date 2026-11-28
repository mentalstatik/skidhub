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
import su.catlean.module.Module;

public final class l5 {
   private static Module[] U;
   private static final long a = xf.a(-5231399983716054042L, 7977978197154806771L, MethodHandles.lookup().lookupClass()).a(215231717711451L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public static final void R(@NotNull IPasteable var0, long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 84290605670270L;
      long j = var1 ^ 53836007157201L;
      long l5 = var1 ^ 74739525104125L;
      int k = (int)((var1 ^ 74739525104125L) >>> 32);
      int l = (int)((var1 ^ 74739525104125L) << 32 >>> 48);
      int i1 = (int)(l5 << 48 >>> 48);
      l5 = var1 ^ 96281991221871L;
      int j1 = (int)((var1 ^ 96281991221871L) >>> 32);
      int k1 = (int)((var1 ^ 96281991221871L) << 32 >>> 40);
      int l1 = (int)(l5 << 56 >>> 56);
      long i2 = var1 ^ 61756440377597L;
      long j2 = var1 ^ 100766893882670L;
      l5 = var1 ^ 108998483449124L;
      int k2 = (int)((var1 ^ 108998483449124L) >>> 48);
      int l2 = (int)((var1 ^ 108998483449124L) << 16 >>> 32);
      int i3 = (int)(l5 << 48 >>> 48);
      l5 = var1 ^ 41316032749064L;
      int j3 = (int)((var1 ^ 41316032749064L) >>> 48);
      int k3 = (int)((var1 ^ 41316032749064L) << 16 >>> 32);
      int l3 = (int)(l5 << 48 >>> 48);
      l5 = var1 ^ 42344500982235L;
      int i4 = (int)((var1 ^ 42344500982235L) >>> 32);
      int j4 = (int)((var1 ^ 42344500982235L) << 32 >>> 48);
      int k4 = (int)(l5 << 48 >>> 48);
      l5 = var1 ^ 75052454468557L;
      int l4 = (int)((var1 ^ 75052454468557L) >>> 32);
      int i5 = (int)((var1 ^ 75052454468557L) << 32 >>> 40);
      int j5 = (int)(l5 << 56 >>> 56);
      long k5 = var1 ^ 58573824257894L;
      Intrinsics.checkNotNullParameter(var0, a<"h">(21207, 6543182836670138054L ^ var1));
      s6.H(s6.H(7.5F, a<"h">(17826, 3355982703730495921L ^ var1), l4, i5, (byte)j5), j2);
      xm.a<"m">(-4271583651821378538L, var1);
      s6.V(i, s6.H(8.0F, a<"h">(18025, 3912379873092833913L ^ var1), l4, i5, (byte)j5));
      s6.P(s6.H(9.5F, a<"h">(18025, 3912379873092833913L ^ var1), l4, i5, (byte)j5), i4, j4, k4);
      s6.I(j, s6.H(6.5F, a<"h">(18025, 3912379873092833913L ^ var1), l4, i5, (byte)j5));

      try {
         s6.f(k5, s6.H(12.0F, a<"h">(14663, 2008323641869102418L ^ var1), l4, i5, (byte)j5));
         s6.M(s6.H(8.0F, a<"h">(5365, 3543931582695817443L ^ var1), l4, i5, (byte)j5), (char)k2, l2, (char)i3);
         s6.B(s6.H(20.0F, a<"h">(5365, 3543931582695817443L ^ var1), l4, i5, (byte)j5), i2);
         s6.u((short)j3, k3, s6.H(25.0F, a<"h">(5365, 3543931582695817443L ^ var1), l4, i5, (byte)j5), (short)l3);
         s6.Y(k, (char)l, s6.H(12.0F, a<"h">(23174, 6330800663935028882L ^ var1), l4, i5, (byte)j5), (char)i1);
         s6.y(j1, s6.H(7.5F, a<"h">(10356, 9211864911009381475L ^ var1), l4, i5, (byte)j5), k1, (byte)l1);
         Gofra.INSTANCE.plug(fz.w);
         if (xm.a<"m">(-4257841469575171342L, var1) == 0) {
            xm.a<"m">(new Module[3], -4301553918705696810L, var1);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -4296702320806670124L, var1);
      }
   }

   public static void G(Module[] var0) {
      U = var0;
   }

   public static Module[] w() {
      return U;
   }

   static {
      long l = a ^ 132873935618243L;
      xm.a<"m">(null, 2635886365659733775L, l);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int j = 0;
      String s = "\u00e8\u0016\u000etf\u008a\u00ef\u001ed\u008f]d\u00db\u00c8\u00e4, {\u00d8\u00bazS\u00a37\u0080\u0007J\u00e9\u00a5{\u00bf\u00a8\u00b1n\u00b9\u00151[\u00b20tU_\u00ff\u00fbM\u00a9JS\u0018\u0094\u00c0\u00e9\u001f\r\u00c4\u00f1\u00c3]\u00c4\u00da\u0094C7\u00f7\u00d0\u00ba\u007f\u0003Y\u00af\u0094]\u001b\u0010n\u00f9x\u0098\u0095 \u009b\u00fd8^\u0081\u0091\u00d1\u00a4\u00b0\u008b\u0010M\u00b1\u0003\u00e5\u00db\u001f\u008c_\u00e0\u00b2\u0014\u00e1\u00af\u0011*\u001b";
      int k = "\u00e8\u0016\u000etf\u008a\u00ef\u001ed\u008f]d\u00db\u00c8\u00e4, {\u00d8\u00bazS\u00a37\u0080\u0007J\u00e9\u00a5{\u00bf\u00a8\u00b1n\u00b9\u00151[\u00b20tU_\u00ff\u00fbM\u00a9JS\u0018\u0094\u00c0\u00e9\u001f\r\u00c4\u00f1\u00c3]\u00c4\u00da\u0094C7\u00f7\u00d0\u00ba\u007f\u0003Y\u00af\u0094]\u001b\u0010n\u00f9x\u0098\u0095 \u009b\u00fd8^\u0081\u0091\u00d1\u00a4\u00b0\u008b\u0010M\u00b1\u0003\u00e5\u00db\u001f\u008c_\u00e0\u00b2\u0014\u00e1\u00af\u0011*\u001b"
         .length();
      char c0 = 16;
      int i1 = -1;

      label27:
      while (true) {
         String s1 = s.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((i1 += c0) >= k) {
                     b = astring;
                     c = new String[7];
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "\u00ef\u00a1\u00d8\u00d5\u00c5\u00a2;\u00a6[%0}[_\u001e`3\u00ba\u008bH\u00a3\u00e6\u0089\u00f9\u00e6\u00d6\u00a8:2v\u00feE \u00bb-\u00f1\u00c1\u00ca\u0010\u0091ix\u00e1\t|2\u00daE\u00c2\u00b9\u00ca\u0089\u0097\u000e\u00a0TV\u00de\u000e\u00c0+\u0082Z\u00d5]";
                  k = "\u00ef\u00a1\u00d8\u00d5\u00c5\u00a2;\u00a6[%0}[_\u001e`3\u00ba\u008bH\u00a3\u00e6\u0089\u00f9\u00e6\u00d6\u00a8:2v\u00feE \u00bb-\u00f1\u00c1\u00ca\u0010\u0091ix\u00e1\t|2\u00daE\u00c2\u00b9\u00ca\u0089\u0097\u000e\u00a0TV\u00de\u000e\u00c0+\u0082Z\u00d5]"
                     .length();
                  c0 = ' ';
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 4407;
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
            throw new RuntimeException("su/catlean/l5", exception);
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
         throw new RuntimeException("su/catlean/l5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
