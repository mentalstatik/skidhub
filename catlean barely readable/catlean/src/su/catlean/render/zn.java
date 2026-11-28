package su.catlean.render;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import su.catlean.api.addon.feature.AddonWidgetContext;

public final class zn implements AddonWidgetContext {
   final em v;
   final GuiGraphicsExtractor h;
   private static final long a = xf.a(549181424389103460L, 140470599746543286L, MethodHandles.lookup().lookupClass()).a(204564308537430L);
   private static final String b;

   zn(em var1, GuiGraphicsExtractor var2) {
      this.v = var1;
      this.h = var2;
   }

   @Override
   public void drawSingleLine(String var1) {
      long i = a ^ 5285969912463L;
      long j = i ^ 96974970152818L;
      Intrinsics.checkNotNullParameter(var1, b);
      this.v.U(this.h, j, var1);
   }

   @Override
   public void setBounds(float var1, float var2) {
      em.h(this.v, var1, var2);
   }

   static {
      long i = a ^ 30275915438025L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("\u0086,\u0018--\u007f\u00adM".getBytes("ISO-8859-1"));
      String s = a(abyte).intern();
      byte b0 = -1;
      b = s;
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
