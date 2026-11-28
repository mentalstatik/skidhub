package su.catlean.world;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.NotNull;

final class c7 {
   @NotNull
   private final BlockPos H;
   private float E;
   private float m;
   private static final long a = xf.a(-2338898818136898411L, -2529565723380320086L, MethodHandles.lookup().lookupClass()).a(262549554489032L);
   private static final String b;

   public c7(@NotNull BlockPos var1, long var2, float var4, float var5) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, b);
      super();
      this.H = var1;
      this.E = var4;
      this.m = var5;
   }

   public c7(BlockPos var1, float var2, float var3, int var4, DefaultConstructorMarker var5, long var6) {
      var6 = a ^ var6;
      long i = var6 ^ 118946786643833L;
      if ((var4 & 2) != 0) {
         var2 = 0.0F;
      }

      if ((var4 & 4) != 0) {
         var3 = 0.0F;
      }

      this(var1, i, var2, var3);
   }

   @NotNull
   public final BlockPos Z() {
      return this.H;
   }

   public final float y() {
      return this.E;
   }

   public final void D(float var1) {
      this.E = var1;
   }

   public final float M() {
      return this.m;
   }

   public final void K(float var1) {
      this.m = var1;
   }

   public final boolean J(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/c7.txt]
   }

   static {
      long i = a ^ 24493415034731L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("\u0003S\u00b4\u009d\t\u00ad\u00d6\u00a5".getBytes("ISO-8859-1"));
      String s = a(abyte).intern();
      byte b0 = -1;
      b = s;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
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
