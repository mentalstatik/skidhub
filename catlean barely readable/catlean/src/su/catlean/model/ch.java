package su.catlean.model;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class ch {
   @NotNull
   private final yr o;
   private final long C;
   private float f;
   private long b;
   private float V;
   private float h;
   private boolean y;
   private static boolean d;
   private static final long a = xf.a(-2899532704302289587L, -3634081307059537915L, MethodHandles.lookup().lookupClass()).a(219076698679351L);
   private static final String c;

   public ch(long var1, @NotNull yr var3, long var4) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, c);
      super();
      this.o = var3;
      this.C = var4;
      this.b = lz.S();
   }

   public final float v() {
      return this.f;
   }

   public final void i(float var1) {
      this.f = var1;
   }

   public final boolean w() {
      return this.y;
   }

   public final void Y(boolean var1) {
      this.y = var1;
   }

   public final void I(float param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ch.txt]
   }

   public final void p(float var1) {
      this.b = lz.S();
      this.V = var1;
      this.y = false;
   }

   public final void i() {
      this.p(this.f);
   }

   public static void u(boolean var0) {
      d = var0;
   }

   public static boolean P() {
      return d;
   }

   public static boolean E() {
      boolean flag = P();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long j = a ^ 90568517735739L;
      if (!xm.a<"m">(-503383059757831073L, j)) {
         xm.a<"m">(true, -436722841302615668L, j);
      }

      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(j >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(j << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("\u00c7qA\t\u00ab[\u00f5^".getBytes("ISO-8859-1"));
      String s = a(abyte).intern();
      byte b0 = -1;
      c = s;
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
