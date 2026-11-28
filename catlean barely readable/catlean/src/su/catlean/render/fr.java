package su.catlean.render;

import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.DynamicUniformStorage;
import org.jetbrains.annotations.NotNull;

public final class fr {
   @NotNull
   public static final fr i;
   private static final int U;
   @NotNull
   private static final DynamicUniformStorage R;

   private fr() {
   }

   public final int g() {
      return U;
   }

   @NotNull
   public final DynamicUniformStorage B() {
      return R;
   }

   static {
      long i1 = xf.a(-1450213726484052673L, 1967103872917614013L, MethodHandles.lookup().lookupClass()).a(35992282563743L) ^ 13755260929721L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(i1 << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      byte[] abyte1 = cipher1.doFinal("U\u00cf\u009d\u00cbolo[_\u00e8\u0083^\u00fc\u00b4}\u00c6".getBytes("ISO-8859-1"));
      String s1 = a(abyte1).intern();
      byte b0 = -1;
      String s = s1;
      Cipher cipher;
      cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
      secretkeyfactory = SecretKeyFactory.getInstance("DES");
      abyte2 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte2[j] = (byte)(i1 << j * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      long k = 8387052238776089176L;
      byte[] abyte = cipher.doFinal(
         new byte[]{(byte)(k >>> 56), (byte)(k >>> 48), (byte)(k >>> 40), (byte)(k >>> 32), (byte)(k >>> 24), (byte)(k >>> 16), (byte)(k >>> 8), (byte)k}
      );
      long j1 = (abyte[0] & 255L) << 56
         | (abyte[1] & 255L) << 48
         | (abyte[2] & 255L) << 40
         | (abyte[3] & 255L) << 32
         | (abyte[4] & 255L) << 24
         | (abyte[5] & 255L) << 16
         | (abyte[6] & 255L) << 8
         | abyte[7] & 255L;
      b0 = -1;
      long ix = j1;
      i = new fr();
      U = new Std140SizeCalculator().putMat4f().putMat4f().get();
      R = new DynamicUniformStorage(s, U, (int)ix);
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
}
