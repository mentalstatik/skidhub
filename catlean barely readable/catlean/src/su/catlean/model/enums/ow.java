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

public enum ow {
   public static final ow OBBY;
   public static final ow WEB;
   private static final ow[] k;
   private static final EnumEntries s;
   private static Module[] r;

   private ow() {
   }

   @NotNull
   public static EnumEntries Q() {
      return s;
   }

   private static final ow[] h() {
      return new ow[]{OBBY, WEB};
   }

   static {
      long i1 = xf.a(-7598324839539654281L, -5850873843912964543L, MethodHandles.lookup().lookupClass()).a(91697409000178L) ^ 65059555892999L;
      if (xm.a<"m">(4653184426537906853L, i1) != null) {
         xm.a<"m">(new Module[4], 4672624127922448586L, i1);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int kx = 0;
      String sx = "\u00d6,\u00eec\f\u00c4ds\b\u001fvri\u00fa\u00be\u0016\u00e5";
      int l = "\u00d6,\u00eec\f\u00c4ds\b\u001fvri\u00fa\u00be\u0016\u00e5".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(sx.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[kx++] = s1;
         if ((j += c0) >= l) {
            OBBY = new ow();
            WEB = new ow();
            k = h();
            s = EnumEntriesKt.enumEntries(k);
            return;
         }

         c0 = sx.charAt(j);
      }
   }

   public static void u(Module[] var0) {
      r = var0;
   }

   public static Module[] v() {
      return r;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }
}
