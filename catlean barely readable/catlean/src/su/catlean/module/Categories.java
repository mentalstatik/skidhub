package su.catlean.module;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.Category;
import su.catlean.SubCategory;

public final class Categories {
   @NotNull
   private static final Category K;
   @NotNull
   private static final Category n;
   @NotNull
   private static final Category o;
   @NotNull
   private static final Category x;

   @NotNull
   public static final Category C() {
      return K;
   }

   @NotNull
   public static final Category X() {
      return n;
   }

   @NotNull
   public static final Category R() {
      return o;
   }

   @NotNull
   public static final Category a() {
      return x;
   }

   static {
      long l = xf.a(4493569599177463194L, -3108184000413451401L, MethodHandles.lookup().lookupClass()).a(161930015015448L) ^ 67036925561335L;
      long i1 = (l ^ 135408164730669L) >>> 16;
      int j1 = (int)((l ^ 135408164730669L) << 48 >>> 48);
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
      String s = "\u00f5\u0090.\u009b\u0018i\u0018\u00a0\b\u00dar\u00fb\u00c7\\\u0098\u0017\f";
      int k = "\u00f5\u0090.\u009b\u0018i\u0018\u00a0\b\u00dar\u00fb\u00c7\\\u0098\u0017\f".length();
      char c0 = '\b';
      int k1 = -1;

      label28:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((k1 += c0) >= k) {
                     String s3 = astring[3];
                     SubCategory[] asubcategory = new SubCategory[]{SubCategories.s(), SubCategories.r(), SubCategories.l()};
                     K = new Category(i1, s3, CollectionsKt.arrayListOf(asubcategory), (char)j1);
                     String s4 = astring[2];
                     asubcategory = new SubCategory[]{SubCategories.T(), SubCategories.k()};
                     n = new Category(i1, s4, CollectionsKt.arrayListOf(asubcategory), (char)j1);
                     String s5 = astring[1];
                     asubcategory = new SubCategory[]{SubCategories.M(), SubCategories.V()};
                     o = new Category(i1, s5, CollectionsKt.arrayListOf(asubcategory), (char)j1);
                     String s6 = astring[0];
                     asubcategory = new SubCategory[]{SubCategories.h(), SubCategories.J(), SubCategories.H(), SubCategories.K()};
                     x = new Category(i1, s6, CollectionsKt.arrayListOf(asubcategory), (char)j1);
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((k1 += c0) < k) {
                     c0 = s.charAt(k1);
                     continue label28;
                  }

                  s = "\u0098:\u00eb=\u0001:\u00f0\u0015\u00b8\u00cc\u00cc\u0099\u00f6\u00b2\"$\b]\u001a\u00f0\u0086\u00aet\u00978";
                  k = "\u0098:\u00eb=\u0001:\u00f0\u0015\u00b8\u00cc\u00cc\u0099\u00f6\u00b2\"$\b]\u001a\u00f0\u0086\u00aet\u00978".length();
                  c0 = 16;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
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
