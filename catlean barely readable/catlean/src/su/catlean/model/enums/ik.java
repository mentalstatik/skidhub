package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum ik {
   public static final ik NONE;
   public static final ik WHITE_LIST;
   public static final ik BLACK_LIST;
   private static final ik[] j;
   private static final EnumEntries U;

   private ik() {
   }

   @NotNull
   public static EnumEntries P() {
      return U;
   }

   private static final ik[] g() {
      return new ik[]{NONE, WHITE_LIST, BLACK_LIST};
   }

   static {
      long i1 = xf.a(-8044181153028341277L, -1142384005501828675L, MethodHandles.lookup().lookupClass()).a(28475247196535L) ^ 113214887616670L;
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
      String s = "\u00f7\u00fek\u00d4\u0084\u00d0V .\u00b9\u00cfYZ=\u001f\u00c6\b\u00c8\u00b2\u00ba\u00103\u00cb\u0007`\u0010o \u001f\u00e1\u00db\u001aO\u00fd8QC\u00f7\u0081@\u00b4E";
      int l = "\u00f7\u00fek\u00d4\u0084\u00d0V .\u00b9\u00cfYZ=\u001f\u00c6\b\u00c8\u00b2\u00ba\u00103\u00cb\u0007`\u0010o \u001f\u00e1\u00db\u001aO\u00fd8QC\u00f7\u0081@\u00b4E"
         .length();
      char c0 = 16;
      int jx = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++jx, jx + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((jx += c0) >= l) {
            NONE = new ik();
            WHITE_LIST = new ik();
            BLACK_LIST = new ik();
            j = g();
            U = EnumEntriesKt.enumEntries(j);
            return;
         }

         c0 = s.charAt(jx);
      }
   }

   private static String a(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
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
