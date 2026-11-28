package su.catlean.module;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jetbrains.annotations.NotNull;
import su.catlean.SubCategory;

public final class SubCategories {
   @NotNull
   private static final SubCategory f;
   @NotNull
   private static final SubCategory O;
   @NotNull
   private static final SubCategory j;
   @NotNull
   private static final SubCategory x;
   @NotNull
   private static final SubCategory g;
   @NotNull
   private static final SubCategory p;
   @NotNull
   private static final SubCategory k;
   @NotNull
   private static final SubCategory q;
   @NotNull
   private static final SubCategory C;
   @NotNull
   private static final SubCategory E;
   @NotNull
   private static final SubCategory a;
   private static String L;

   @NotNull
   public static final SubCategory l() {
      return f;
   }

   @NotNull
   public static final SubCategory s() {
      return O;
   }

   @NotNull
   public static final SubCategory r() {
      return j;
   }

   @NotNull
   public static final SubCategory T() {
      return x;
   }

   @NotNull
   public static final SubCategory k() {
      return g;
   }

   @NotNull
   public static final SubCategory M() {
      return p;
   }

   @NotNull
   public static final SubCategory V() {
      return k;
   }

   @NotNull
   public static final SubCategory h() {
      return q;
   }

   @NotNull
   public static final SubCategory J() {
      return C;
   }

   @NotNull
   public static final SubCategory H() {
      return E;
   }

   @NotNull
   public static final SubCategory K() {
      return a;
   }

   static {
      long l = xf.a(-672093942901057832L, -2046896071135491225L, MethodHandles.lookup().lookupClass()).a(221611934638020L) ^ 11624145693640L;
      long i1 = l ^ 18807331018428L;
      if (xm.a<"m">(-3003383340901467941L, l) != null) {
         xm.a<"m">("v7wIz", -3015686620852106072L, l);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[11];
      int jx = 0;
      String s = "d\u009f\u0085$\u00fb\n[\u0001\b\u0086\u00cbD!\u0085H\u009b\u00fc\u0010\u00a1<\u009d\u00c3\u00ba>:\u00ad2\u00fb\u007fF\u00fe\u0015\u00d4\u00dd\bo#\u009aq\u00e4l7$\bu\u009f\u00f3[$\u008d\u00ef\u0005\b\u008du\u0098\u00a6\u000f\u00b8\u0011\u0092\bg\u00c1\u00e2\u00ca\u0088\u00d2\n\u00f9\b,}\u001a\u00c8[\u00ee\u00fc\u00df\b\u0080\u00ca=qs\u0097D\u009e";
      int kx = "d\u009f\u0085$\u00fb\n[\u0001\b\u0086\u00cbD!\u0085H\u009b\u00fc\u0010\u00a1<\u009d\u00c3\u00ba>:\u00ad2\u00fb\u007fF\u00fe\u0015\u00d4\u00dd\bo#\u009aq\u00e4l7$\bu\u009f\u00f3[$\u008d\u00ef\u0005\b\u008du\u0098\u00a6\u000f\u00b8\u0011\u0092\bg\u00c1\u00e2\u00ca\u0088\u00d2\n\u00f9\b,}\u001a\u00c8[\u00ee\u00fc\u00df\b\u0080\u00ca=qs\u0097D\u009e"
         .length();
      char c0 = '\b';
      int j1 = -1;

      label32:
      while (true) {
         String s1 = s.substring(++j1, j1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[jx++] = s2;
                  if ((j1 += c0) >= kx) {
                     f = new SubCategory(astring[0], i1);
                     O = new SubCategory(astring[4], i1);
                     j = new SubCategory(astring[10], i1);
                     x = new SubCategory(astring[7], i1);
                     g = new SubCategory(astring[9], i1);
                     p = new SubCategory(astring[2], i1);
                     k = new SubCategory(astring[8], i1);
                     q = new SubCategory(astring[5], i1);
                     C = new SubCategory(astring[3], i1);
                     E = new SubCategory(astring[6], i1);
                     a = new SubCategory(astring[1], i1);
                     return;
                  }

                  c0 = s.charAt(j1);
                  break;
               default:
                  astring[jx++] = s2;
                  if ((j1 += c0) < kx) {
                     c0 = s.charAt(j1);
                     continue label32;
                  }

                  s = "\u009aV\u0086AV\u0012\u008f_\b\u00db\u0088\u0089\u00a4@\u00c3\u00b5c";
                  kx = "\u009aV\u0086AV\u0012\u008f_\b\u00db\u0088\u0089\u00a4@\u00c3\u00b5c".length();
                  c0 = '\b';
                  j1 = -1;
            }

            s1 = s.substring(++j1, j1 + c0);
            b0 = 0;
         }
      }
   }

   public static void d(String var0) {
      L = var0;
   }

   public static String g() {
      return L;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int kx = 0; kx < jx; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < jx - 2) {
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
