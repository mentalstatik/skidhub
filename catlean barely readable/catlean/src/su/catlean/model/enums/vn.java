package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum vn {
   public static final vn NO_REACTION;
   public static final vn ATTACK;
   public static final vn ACTION_X;
   private static final vn[] V;
   private static final EnumEntries G;

   private vn() {
   }

   @NotNull
   public static EnumEntries R() {
      return G;
   }

   private static final vn[] V() {
      return new vn[]{NO_REACTION, ATTACK, ACTION_X};
   }

   static {
      long i1 = xf.a(-8514978467477953979L, -8046533023487772073L, MethodHandles.lookup().lookupClass()).a(171826185775734L) ^ 111370035631339L;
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
      String s = "l\u0096\u00c5\u00a3\u008dCEP\u0004\b\u00b6\u00ae/\u00ee\u0089Q\bn\u00c8\u00f9\u009b\u00b1\u008eC`\u0010\u00f9[\u0082U\u0014\u00a9\u00cc\u00b6\u00a8\bW\u00a1\u0083\u000b8u";
      int l = "l\u0096\u00c5\u00a3\u008dCEP\u0004\b\u00b6\u00ae/\u00ee\u0089Q\bn\u00c8\u00f9\u009b\u00b1\u008eC`\u0010\u00f9[\u0082U\u0014\u00a9\u00cc\u00b6\u00a8\bW\u00a1\u0083\u000b8u"
         .length();
      char c0 = 16;
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            NO_REACTION = new vn();
            ATTACK = new vn();
            ACTION_X = new vn();
            V = V();
            G = EnumEntriesKt.enumEntries(V);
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
