package su.catlean.module.misc;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jetbrains.annotations.NotNull;
import su.catlean.module.Module;

public final class Unknown2 extends Module {
   @NotNull
   public static final Unknown2 G;
   private static final long a = xf.a(-4373773812351535404L, -7332289603719546276L, MethodHandles.lookup().lookupClass()).a(59171574101771L);
   private static final String c;

   private Unknown2(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 36005760887186L;
      super(c, SubCategories.K(), null, i, 4, null);
   }

   static {
      long j = a ^ 21323255945928L;
      long k = j ^ 109438555312346L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(j >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(j << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("\u008e,+5\u00c3\u00d8\u00f4\u00df>\u00db\u00ef\u008c\u00d2\u00ab:\u0083".getBytes("ISO-8859-1"));
      String s = b(abyte).intern();
      byte b0 = -1;
      c = s;
      G = new Unknown2(k);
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
