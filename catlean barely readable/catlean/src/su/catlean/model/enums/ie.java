package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum ie {
   public static final ie BOX;
   public static final ie OUTLINE;
   public static final ie FRAME;
   public static final ie SHADER;
   public static final ie OFF;

   private ie() {
   }

   @NotNull
   public static EnumEntries K() {
      return b;
   }

   static {
      long l = xf.a(7065279305443729940L, -3401991521966272178L, MethodHandles.lookup().lookupClass()).a(35772565359947L) ^ 110140330831986L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j = 0;
      String s = "\u00f1\u00c4'\u00b2\u0085\u00b1\u008a\u00a1\b\u00a2Z\u00f9mR\u00b2\u00ffk\b\u009d\u0019z\u00df\u00deW\u0013\u00eb";
      int k = "\u00f1\u00c4'\u00b2\u0085\u00b1\u008a\u00a1\b\u00a2Z\u00f9mR\u00b2\u00ffk\b\u009d\u0019z\u00df\u00deW\u0013\u00eb".length();
      char c0 = '\b';
      int i1 = -1;

      label28:
      while (true) {
         String s1 = s.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((i1 += c0) >= k) {
                     BOX = new ie();
                     OUTLINE = new ie();
                     FRAME = new ie();
                     SHADER = new ie();
                     OFF = new ie();
                     b = EnumEntriesKt.enumEntries(Y);
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label28;
                  }

                  s = "D\u001d\u00b6y\u007f\u00da\u00b9\u0018\bJC&\u00d1\u0092\u009c\u00c7%";
                  k = "D\u001d\u00b6y\u007f\u00da\u00b9\u0018\bJC&\u00d1\u0092\u009c\u00c7%".length();
                  c0 = '\b';
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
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
