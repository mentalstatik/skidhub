package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum sq {
   public static final sq NONE;
   public static final sq ALWAYS;
   public static final sq ELYTRA_PLUS;
   public static final sq IGNORE;
   private static final sq[] N;
   private static final EnumEntries S;

   private sq() {
   }

   @NotNull
   public static EnumEntries e() {
      return S;
   }

   private static final sq[] q() {
      return new sq[]{NONE, ALWAYS, ELYTRA_PLUS, IGNORE};
   }

   static {
      long l = xf.a(782978056671973315L, -2932267768803380703L, MethodHandles.lookup().lookupClass()).a(248316969547072L) ^ 116847489634229L;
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
      String s = "Ao\u0016\u00b4V\u0093\u001aB\u0010\u00b1#\u00a2\u00a2r\u00c6\t<1?V\b\u009b\u00be\u007fR";
      int k = "Ao\u0016\u00b4V\u0093\u001aB\u0010\u00b1#\u00a2\u00a2r\u00c6\t<1?V\b\u009b\u00be\u007fR".length();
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
                     NONE = new sq();
                     ALWAYS = new sq();
                     ELYTRA_PLUS = new sq();
                     IGNORE = new sq();
                     N = q();
                     S = EnumEntriesKt.enumEntries(N);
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

                  s = "8\u00eb\u00f2_\u00ab\u00ef\u00b4\u00b9\b\u00a9\u0015\u0003\u00c1\u0098xSH";
                  k = "8\u00eb\u00f2_\u00ab\u00ef\u00b4\u00b9\b\u00a9\u0015\u0003\u00c1\u0098xSH".length();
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
