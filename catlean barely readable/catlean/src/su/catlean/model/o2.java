package su.catlean.model;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class o2 {
   private final int C;
   private final int K;
   private final int E;
   private final int M;
   private final char j;
   @NotNull
   private final y_ h;
   private static final long a = xf.a(-4180135716455000748L, 5811227041595270454L, MethodHandles.lookup().lookupClass()).a(101050161140406L);
   private static final String b;

   public o2(int var1, int var2, int var3, int var4, char var5, @NotNull y_ var6, long var7) {
      var7 = a ^ var7;
      Intrinsics.checkNotNullParameter(var6, b);
      super();
      this.C = var1;
      this.K = var2;
      this.E = var3;
      this.M = var4;
      this.j = var5;
      this.h = var6;
   }

   public final int K() {
      return this.C;
   }

   public final int P() {
      return this.K;
   }

   public final int y() {
      return this.E;
   }

   public final int V() {
      return this.M;
   }

   public final char h() {
      return this.j;
   }

   @NotNull
   public final y_ c() {
      return this.h;
   }

   static {
      long i = a ^ 11168089383787L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int jx = 1; jx < 8; jx++) {
         abyte1[jx] = (byte)(i << jx * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      byte[] abyte = cipher.doFinal("Q\u00b5\u00eb=\u00cb\u00c0k\u000b".getBytes("ISO-8859-1"));
      String s = a(abyte).intern();
      byte b0 = -1;
      b = s;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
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
