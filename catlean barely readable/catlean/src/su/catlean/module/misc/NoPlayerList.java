package su.catlean.module.misc;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.PlayerListSizeEvent;
import su.catlean.module.Module;

public final class NoPlayerList extends Module {
   @NotNull
   public static final NoPlayerList U;
   private static final long a = xf.a(-7089529670886358760L, -1408506201668336788L, MethodHandles.lookup().lookupClass()).a(163470041700016L);
   private static final String c;

   private NoPlayerList(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 89285422296817L;
      super(c, SubCategories.K(), null, i, 4, null);
   }

   @Flow
   private final void R(PlayerListSizeEvent var1) {
      var1.cancel();
   }

   static {
      long j = a ^ 56979113613633L;
      long k = j ^ 55753902298160L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(j >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(j << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("\u0088N!\u00a5W\u00fc\u00a5\u00b0\u00e1\u00e3\u00da5R\u00eb\u00ff0".getBytes("ISO-8859-1"));
      String s = b(abyte).intern();
      byte b0 = -1;
      c = s;
      U = new NoPlayerList(k);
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
