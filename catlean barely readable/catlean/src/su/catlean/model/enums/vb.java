package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum vb {
   public static final vb SHADER;
   public static final vb DEAFULT;
   public static final vb TECHNO;
   public static final vb OFF;
   private static final vb[] b;
   private static final EnumEntries s;

   private vb() {
   }

   @NotNull
   public static EnumEntries S() {
      return s;
   }

   private static final vb[] a() {
      return new vb[]{SHADER, DEAFULT, TECHNO, OFF};
   }

   static {
      long l = xf.a(2325877093887675949L, 4264455951801086616L, MethodHandles.lookup().lookupClass()).a(234800748892450L) ^ 100135572918530L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int j = 0;
      String sx = "\u0015y\u0000\u0002\u008e\u00cd0`\brU\u00a36o\u0012\u008c\u00e8";
      int k = "\u0015y\u0000\u0002\u008e\u00cd0`\brU\u00a36o\u0012\u008c\u00e8".length();
      char c0 = '\b';
      int i1 = -1;

      label28:
      while (true) {
         String s1 = sx.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((i1 += c0) >= k) {
                     SHADER = new vb();
                     DEAFULT = new vb();
                     TECHNO = new vb();
                     OFF = new vb();
                     b = a();
                     s = EnumEntriesKt.enumEntries(b);
                     return;
                  }

                  c0 = sx.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = sx.charAt(i1);
                     continue label28;
                  }

                  sx = "f{K1CN\u00fe\t\b\u00b5S9\u00d2\u0086@[,";
                  k = "f{K1CN\u00fe\t\b\u00b5S9\u00d2\u0086@[,".length();
                  c0 = '\b';
                  i1 = -1;
            }

            s1 = sx.substring(++i1, i1 + c0);
            b0 = 0;
         }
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
