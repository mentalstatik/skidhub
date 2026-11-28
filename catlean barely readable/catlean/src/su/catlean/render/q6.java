package su.catlean.render;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.ProjectionMatrixBuffer;
import org.jetbrains.annotations.NotNull;

public final class q6 {
   @NotNull
   public static final q6 B;
   @NotNull
   private static final ProjectionMatrixBuffer C;

   private q6() {
   }

   @NotNull
   public final ProjectionMatrixBuffer N() {
      return C;
   }

   static {
      long j = xf.a(-3226565118666344817L, -6289815851268333557L, MethodHandles.lookup().lookupClass()).a(8904939587661L) ^ 79862678954081L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(j >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(j << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal(
         "\u00bd\u00fd\u00d9z-}\u0089P\u00aa\u00a0\u00b9\u00b6.\u0001\u0012\u00ee\u00ba\u0083\u0095!\u001e\u00d1\u00cd\u0018\u009e\\\u00ce\u00d2\u00de\u0017\u00c6K"
            .getBytes("ISO-8859-1")
      );
      String s1 = a(abyte).intern();
      byte b0 = -1;
      String s = s1;
      B = new q6();
      C = new ProjectionMatrixBuffer(s);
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
