package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

enum ql {
   public static final ql None;
   public static final ql Command;
   public static final ql Leave;
   private static final ql[] o;
   private static final EnumEntries l;

   private ql() {
   }

   @NotNull
   public static EnumEntries t() {
      return l;
   }

   private static final ql[] k() {
      return new ql[]{None, Command, Leave};
   }

   static {
      long i1 = xf.a(3835199716304432952L, 9210626197496245467L, MethodHandles.lookup().lookupClass()).a(121985965514973L) ^ 68216322511315L;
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
      String s = "\u0089\u009f\u00a2\u0085Ot\u00de}\b+\u00acA0\u00fd\u0002\u00d7\u0000\b\u00e1r\u009c1GPj>";
      int lx = "\u0089\u009f\u00a2\u0085Ot\u00de}\b+\u00acA0\u00fd\u0002\u00d7\u0000\b\u00e1r\u009c1GPj>".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= lx) {
            None = new ql();
            Command = new ql();
            Leave = new ql();
            o = k();
            l = EnumEntriesKt.enumEntries(o);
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
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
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
