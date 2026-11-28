package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum n7 {
   public static final n7 Select;
   public static final n7 All;
   public static final n7 BlackList;
   public static final n7 WhiteList;
   private static final n7[] r;
   private static final EnumEntries Y;

   private n7() {
   }

   @NotNull
   public static EnumEntries a() {
      return Y;
   }

   private static final n7[] X() {
      return new n7[]{Select, All, BlackList, WhiteList};
   }

   static {
      long l = xf.a(161686307021916567L, 976477027661167351L, MethodHandles.lookup().lookupClass()).a(161297262458799L) ^ 104114300568819L;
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
      String s = "\u00e2\u00c6\u0098\u00cf{\u00fe;\t\u0010\u00f6\u000fj\u00fa\u0089\u001e\u00abr\u00d4-\u009d\u000b\u00fc\u008a%<";
      int k = "\u00e2\u00c6\u0098\u00cf{\u00fe;\t\u0010\u00f6\u000fj\u00fa\u0089\u001e\u00abr\u00d4-\u009d\u000b\u00fc\u008a%<".length();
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
                     Select = new n7();
                     All = new n7();
                     BlackList = new n7();
                     WhiteList = new n7();
                     r = X();
                     Y = EnumEntriesKt.enumEntries(r);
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

                  s = "\"H|\u00a4\u00926\u0016\u00eaqn\u0015\u00ed\u0013\u00fa\u00dcv\b\u00ba\u00fc\u00ebo\u00ed\u0010\u00a9S";
                  k = "\"H|\u00a4\u00926\u0016\u00eaqn\u0015\u00ed\u0013\u00fa\u00dcv\b\u00ba\u00fc\u00ebo\u00ed\u0010\u00a9S".length();
                  c0 = 16;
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
