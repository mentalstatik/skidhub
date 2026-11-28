package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum c4 {
   public static final c4 GLOBAL;
   public static final c4 LOCAL;
   public static final c4 WHISPERS;
   private static final c4[] e;
   private static final EnumEntries p;

   private c4() {
   }

   @NotNull
   public static EnumEntries W() {
      return p;
   }

   private static final c4[] a() {
      return new c4[]{GLOBAL, LOCAL, WHISPERS};
   }

   static {
      long i1 = xf.a(-5754779931298619794L, -925918547267258101L, MethodHandles.lookup().lookupClass()).a(175721058200879L) ^ 139438601266631L;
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
      String s = "+\u008b}\u00bf\u0018k\u00eb\\\b,\u00f3\u00f5\u00e4\u00fa\u0097\u0096\u001f\u0010\u00d4\u00b4\u0087P\u0019\u0086\u00da\u00f2\u0088\u00d7\u00f3y\u00d3\u00fd\u0086\u0003";
      int l = "+\u008b}\u00bf\u0018k\u00eb\\\b,\u00f3\u00f5\u00e4\u00fa\u0097\u0096\u001f\u0010\u00d4\u00b4\u0087P\u0019\u0086\u00da\u00f2\u0088\u00d7\u00f3y\u00d3\u00fd\u0086\u0003"
         .length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            GLOBAL = new c4();
            LOCAL = new c4();
            WHISPERS = new c4();
            e = a();
            p = EnumEntriesKt.enumEntries(e);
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
