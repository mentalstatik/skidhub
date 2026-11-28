package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum qq {
   public static final qq Distance;
   public static final qq Health;
   public static final qq FOV;

   private qq() {
   }

   @NotNull
   public static EnumEntries W() {
      return Z;
   }

   static {
      long i1 = xf.a(4439403919474813562L, 1238915959516388444L, MethodHandles.lookup().lookupClass()).a(52290837057294L) ^ 112872185581529L;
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
      String s = "\u00e3\u00e1\u0092g\u009c\u00ea\u0083\u00e0\u00ff\u00adr\u00ff\u00cc/b\u00db\b\u009fq\u00d6/\u00e6$\u001b3\b\u00ffa_\u0084\u0000\u00f6\u00a9\u0005";
      int l = "\u00e3\u00e1\u0092g\u009c\u00ea\u0083\u00e0\u00ff\u00adr\u00ff\u00cc/b\u00db\b\u009fq\u00d6/\u00e6$\u001b3\b\u00ffa_\u0084\u0000\u00f6\u00a9\u0005"
         .length();
      char c0 = 16;
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            Distance = new qq();
            Health = new qq();
            FOV = new qq();
            Z = EnumEntriesKt.enumEntries(A);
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
