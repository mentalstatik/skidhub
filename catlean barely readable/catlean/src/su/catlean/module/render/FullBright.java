package su.catlean.module.render;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.LightMapUpdateEvent;
import su.catlean.module.Module;

public final class FullBright extends Module {
   @NotNull
   public static final FullBright J;
   private static final long a = xf.a(-3322940920598731667L, 2843905981814195007L, MethodHandles.lookup().lookupClass()).a(153579942588777L);
   private static final String c;

   private FullBright(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 79926725179793L;
      super(c, SubCategories.M(), null, i, 4, null);
   }

   @Flow
   private final void q(LightMapUpdateEvent var1) {
      var1.cancel();
   }

   static {
      long j = a ^ 33440099548748L;
      long k = j ^ 7196904973405L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(j >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(j << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("\u0005\u00f3\u000ex\u00af=h\u0014\u00dd\u00e2\u0086\u00e0\u00d29\u00eba".getBytes("ISO-8859-1"));
      String s = b(abyte).intern();
      byte b0 = -1;
      c = s;
      J = new FullBright(k);
   }

   private static String b(byte[] var0) {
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
}
