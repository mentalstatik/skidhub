package su.catlean.game;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

public final class hh {
   @NotNull
   private static final Identifier A;
   private static String[] n;

   @NotNull
   public static final Identifier S() {
      return A;
   }

   static {
      long i1 = xf.a(3700483241520159368L, -6788962039521915594L, MethodHandles.lookup().lookupClass()).a(115346870122633L) ^ 135538726737765L;
      long i2 = i1 ^ 87093253398452L;
      int j1 = (int)((i1 ^ 87093253398452L) >>> 56);
      int k1 = (int)((i1 ^ 87093253398452L) << 8 >>> 32);
      int l1 = (int)(i2 << 40 >>> 40);
      if (xm.a<"m">(-7643486291102046160L, i1) != null) {
         xm.a<"m">(new String[2], -7669685919129670664L, i1);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int k = 0;
      String s = "\u0098\u00ceJ\u001c\u00d5G\u00df\u00f8\u0018\u00e4\u0013\u00fee{\u00199\u00fd=\u000fQ\u0013N\u00cd\u00eb\u00e6\u00e5\u0003\u009d\u0083g\u00b4\u001b\u00b8";
      int l = "\u0098\u00ceJ\u001c\u00d5G\u00df\u00f8\u0018\u00e4\u0013\u00fee{\u00199\u00fd=\u000fQ\u0013N\u00cd\u00eb\u00e6\u00e5\u0003\u009d\u0083g\u00b4\u001b\u00b8"
         .length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            A = q4.f(astring[0], (byte)j1, k1, l1, astring[1]);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void v(String[] var0) {
      n = var0;
   }

   public static String[] q() {
      return n;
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
}
