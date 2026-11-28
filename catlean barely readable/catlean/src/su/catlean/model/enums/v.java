package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.module.Module;

public enum v {
   public static final v ONLY_SELF;
   public static final v FRIENDS;
   public static final v ALL;
   private static final v[] a;
   private static final EnumEntries o;
   private static Module[] P;

   private v() {
   }

   @NotNull
   public static EnumEntries L() {
      return o;
   }

   private static final v[] X() {
      return new v[]{ONLY_SELF, FRIENDS, ALL};
   }

   static {
      long i1 = xf.a(-1496524497192267943L, -6145467097376555111L, MethodHandles.lookup().lookupClass()).a(216651935392549L) ^ 57273454335967L;
      if (xm.a<"m">(1370763150697085695L, i1) != null) {
         xm.a<"m">(new Module[4], 1404031690406016665L, i1);
      }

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
      String s = "\u00aa\u00cbPDQ\u00b6\u00af\u009e\u0010Z\u0003\u0088\u00b4\u00bc\u00cc\u00b1g\u00c9,<v \u00e9\u008a\u00aa\b2\u00deW\u00f9\u0007@\u0098\u008c";
      int l = "\u00aa\u00cbPDQ\u00b6\u00af\u009e\u0010Z\u0003\u0088\u00b4\u00bc\u00cc\u00b1g\u00c9,<v \u00e9\u008a\u00aa\b2\u00deW\u00f9\u0007@\u0098\u008c"
         .length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            ONLY_SELF = new v();
            FRIENDS = new v();
            ALL = new v();
            a = X();
            o = EnumEntriesKt.enumEntries(a);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void W(Module[] var0) {
      P = var0;
   }

   public static Module[] j() {
      return P;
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
