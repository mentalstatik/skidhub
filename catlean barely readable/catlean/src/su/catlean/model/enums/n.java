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

public enum n {
   public static final n DolphinGrace;
   public static final n Vanilla;
   public static final n Legit;
   private static final n[] u;
   private static final EnumEntries P;
   private static Module[] D;

   private n() {
   }

   @NotNull
   public static EnumEntries R() {
      return P;
   }

   private static final n[] u() {
      return new n[]{DolphinGrace, Vanilla, Legit};
   }

   static {
      long i1 = xf.a(6270376645538156939L, 3126859253155916105L, MethodHandles.lookup().lookupClass()).a(242430641633972L) ^ 71593130152494L;
      if (xm.a<"m">(-7978862203267245484L, i1) == null) {
         xm.a<"m">(new Module[1], -7972775410107123878L, i1);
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
      String s = "\u00eaz4\u009b\r\u00cd\u0095p\u0010\u00d0\u0017\u00e7\u00f3\u00d7\u0014G\u00c3\u00fb2&\u00ad:\u00eb\u008bG\bJ\u00e7\u00ff\u00b8\u0016\u00b0\n;";
      int l = "\u00eaz4\u009b\r\u00cd\u0095p\u0010\u00d0\u0017\u00e7\u00f3\u00d7\u0014G\u00c3\u00fb2&\u00ad:\u00eb\u008bG\bJ\u00e7\u00ff\u00b8\u0016\u00b0\n;"
         .length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            DolphinGrace = new n();
            Vanilla = new n();
            Legit = new n();
            u = u();
            P = EnumEntriesKt.enumEntries(u);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void U(Module[] var0) {
      D = var0;
   }

   public static Module[] J() {
      return D;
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
