package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum lp {
   public static final lp SEQUENTIAL;
   public static final lp VANILLA;
   public static final lp GRIM;
   private static final lp[] Q;
   private static final EnumEntries Y;

   private lp() {
   }

   @NotNull
   public static EnumEntries Z() {
      return Y;
   }

   private static final lp[] d() {
      return new lp[]{SEQUENTIAL, VANILLA, GRIM};
   }

   static {
      long i1 = xf.a(-4872720942745765092L, 2138795448289346238L, MethodHandles.lookup().lookupClass()).a(50445354798470L) ^ 43413001479749L;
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
      String s = "\u0011\u00da\u00c3\u0083&,+\u00a3\u0010c\u000eo\u008a-\u0092pv\u00c6u~@hS\u00ad\u001a\b\u00fc\u00c9\u0097\u0080\u000e=\u0098.";
      int l = "\u0011\u00da\u00c3\u0083&,+\u00a3\u0010c\u000eo\u008a-\u0092pv\u00c6u~@hS\u00ad\u001a\b\u00fc\u00c9\u0097\u0080\u000e=\u0098.".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            SEQUENTIAL = new lp();
            VANILLA = new lp();
            GRIM = new lp();
            Q = d();
            Y = EnumEntriesKt.enumEntries(Q);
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
