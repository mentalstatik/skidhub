package su.catlean.gui.widget;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import su.catlean.module.Module;

public abstract class SettingRowWidget {
   @NotNull
   private final Setting Z;
   private float a;
   private float p;
   private float e;
   private float I;
   private static Module[] H;
   private static final long h = xf.a(8363758111194072567L, 6979380158209858402L, MethodHandles.lookup().lookupClass()).a(8434179810459L);
   private static final String n;

   public SettingRowWidget(@NotNull Setting var1, long var2) {
      var2 = h ^ var2;
      Intrinsics.checkNotNullParameter(var1, n);
      super();
      this.Z = var1;
      this.e = 116.0F;
      this.I = 13.0F;
   }

   @NotNull
   public Setting K() {
      return this.Z;
   }

   public final float Y() {
      return this.a;
   }

   public final void K(float var1) {
      this.a = var1;
   }

   public final float d() {
      return this.p;
   }

   public final void E(float var1) {
      this.p = var1;
   }

   public final float E() {
      return this.e;
   }

   public final void N(float var1) {
      this.e = var1;
   }

   public final float W() {
      return this.I;
   }

   public final void p(float var1) {
      this.I = var1;
   }

   public abstract void S(@NotNull GuiGraphicsExtractor var1, long var2, int var4, int var5, float var6);

   public abstract void v(double var1, long var3, double var5, int var7);

   public abstract void O(double var1, double var3, int var5);

   public abstract void z(int var1, long var2);

   public abstract void D(char var1, long var2);

   public abstract boolean S(double var1, long var3, double var5, double var7);

   public abstract void o();

   public static void T(Module[] var0) {
      H = var0;
   }

   public static Module[] T() {
      return H;
   }

   static {
      long j = h ^ 54888858889649L;
      if (xm.a<"m">(5337236409349504024L, j) != null) {
         xm.a<"m">(new Module[1], 5385763030710919632L, j);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(j >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(j << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("r\u00b0=-\u00e8\u00fb\u00bd\u00ce".getBytes("ISO-8859-1"));
      String s = a(abyte).intern();
      byte b0 = -1;
      n = s;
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
