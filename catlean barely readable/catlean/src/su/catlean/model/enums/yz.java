package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum yz {
   public static final yz FREE;
   public static final yz FOCUS;
   private static final yz[] E;
   private static final EnumEntries N;
   private static int[] W;

   private yz() {
   }

   @NotNull
   public static EnumEntries h() {
      return N;
   }

   private static final yz[] F() {
      return new yz[]{FREE, FOCUS};
   }

   static {
      long i1 = xf.a(813561522506424889L, -4375173608292537856L, MethodHandles.lookup().lookupClass()).a(142644234589263L) ^ 20908726422382L;
      if (xm.a<"m">(-872253866063180813L, i1) == null) {
         xm.a<"m">(new int[4], -911694230087808266L, i1);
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
      int k = 0;
      String s = "\u00a3`\u00f9\u00db\u00c9\u009e\u0096c\b\u00de4\u0091-\u0016\u00a1\u00ba'";
      int l = "\u00a3`\u00f9\u00db\u00c9\u009e\u0096c\b\u00de4\u0091-\u0016\u00a1\u00ba'".length();
      char c0 = '\b';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            FREE = new yz();
            FOCUS = new yz();
            E = F();
            N = EnumEntriesKt.enumEntries(E);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   public static void V(int[] var0) {
      W = var0;
   }

   public static int[] m() {
      return W;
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
