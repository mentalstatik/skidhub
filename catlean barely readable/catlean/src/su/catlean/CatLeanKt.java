package su.catlean;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import org.jetbrains.annotations.NotNull;

public final class CatLeanKt {
   @NotNull
   public static final String Y;
   @NotNull
   private static final ModContainer r;

   @NotNull
   public static final ModContainer T() {
      return r;
   }

   static {
      long i1 = xf.a(-6567097981448078011L, 9135190742041810876L, MethodHandles.lookup().lookupClass()).a(240662202952721L) ^ 28731146873400L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int k = 0;
      String s = "t>`)\u00ac2\u00abW\u0018\u0091\u00b2\u008c\u00a6\\\u001a\u00ac\u00d4\u00fb\\\u0088\u00fb\u001d\u00ce\u00bdZ\u001fh\u00a0S\u00a3\u008dw\u00fb\bt>`)\u00ac2\u00abW";
      int l = "t>`)\u00ac2\u00abW\u0018\u0091\u00b2\u008c\u00a6\\\u001a\u00ac\u00d4\u00fb\\\u0088\u00fb\u001d\u00ce\u00bdZ\u001fh\u00a0S\u00a3\u008dw\u00fb\bt>`)\u00ac2\u00abW"
         .length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            Y = astring[0];
            Object object = FabricLoader.getInstance().getModContainer(astring[2]).orElseThrow();
            Intrinsics.checkNotNullExpressionValue(object, astring[1]);
            r = (ModContainer)object;
            return;
         }

         c0 = s.charAt(j);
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
}
