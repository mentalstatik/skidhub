package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum fg {
   public static final fg PACKET;
   public static final fg ADD_TO_WORLD;
   private static final fg[] y;
   private static final EnumEntries f;

   private fg() {
   }

   @NotNull
   public static EnumEntries l() {
      return f;
   }

   private static final fg[] H() {
      return new fg[]{PACKET, ADD_TO_WORLD};
   }

   static {
      long i1 = xf.a(837515170123411097L, 7911022483819484206L, MethodHandles.lookup().lookupClass()).a(84012485682165L) ^ 125419574101643L;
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
      String s = "+[\u0006\"\u00c7\u00d2m:\u0010\u00d5\u00c7J\u00c1\u001f\u00c6\u00a2\u00df\u00da\u00f5\u0010ss\";m";
      int l = "+[\u0006\"\u00c7\u00d2m:\u0010\u00d5\u00c7J\u00c1\u001f\u00c6\u00a2\u00df\u00da\u00f5\u0010ss\";m".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            PACKET = new fg();
            ADD_TO_WORLD = new fg();
            y = H();
            f = EnumEntriesKt.enumEntries(y);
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
