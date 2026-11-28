package su.catlean.model.enums;

import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum fy {
   @NotNull
   private final qf H;
   public static final fy FIRE_WORK;
   public static final fy BOOST;
   public static final fy CONTROL;
   public static final fy INFINITE;
   public static final fy PACKET;
   public static final fy SILENT_FIRE_WORK;
   private static final fy[] Z;
   private static final EnumEntries V;
   private static final long a = xf.a(-8923598168317028614L, -2282187116577496742L, MethodHandles.lookup().lookupClass()).a(125648648298587L);
   private static final long b;

   private fy(qf var3) {
      this.H = var3;
   }

   @NotNull
   public final qf y() {
      return this.H;
   }

   @NotNull
   public static EnumEntries v() {
      return V;
   }

   private static final fy[] k(long var0) {
      var0 = a ^ var0;
      fy[] afy = new fy[(int)b];
      afy[0] = FIRE_WORK;
      afy[1] = BOOST;
      afy[2] = CONTROL;
      afy[3] = INFINITE;
      afy[4] = PACKET;
      afy[5] = SILENT_FIRE_WORK;
      return afy;
   }

   static {
      long j1 = a ^ 79653712624669L;
      long k1 = j1 ^ 111097950818766L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(j1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int l = 0;
      String s = "E>\u00ca\u00cb\u009f\u00ce\u00b1\u0005\"N\\\u009e\u00a4\u0088\u001a\u008b\u0018\u00b2\u00f2z\u00bf\u0010\u00d1\u00b2\u00e1\u00e9,\u00d3&\u00cd\u00a9\u00dbfd\u008f\u00d0;T\u00da!\u00b8\u00103\u00c3\u00bac\u0001\u001c\u000f\u00ec\u00cc\u0005\ne\u0006\u0083[x\b\u00ac\u00e3\"\u00e1\u00d2E\u000f\u0002";
      int i1 = "E>\u00ca\u00cb\u009f\u00ce\u00b1\u0005\"N\\\u009e\u00a4\u0088\u001a\u008b\u0018\u00b2\u00f2z\u00bf\u0010\u00d1\u00b2\u00e1\u00e9,\u00d3&\u00cd\u00a9\u00dbfd\u008f\u00d0;T\u00da!\u00b8\u00103\u00c3\u00bac\u0001\u001c\u000f\u00ec\u00cc\u0005\ne\u0006\u0083[x\b\u00ac\u00e3\"\u00e1\u00d2E\u000f\u0002"
         .length();
      char c0 = 16;
      int l1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++l1, l1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[l++] = s2;
                  if ((l1 += c0) >= i1) {
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 1462960806813994404L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long i2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     b = i2;
                     FIRE_WORK = new fy(wh.t);
                     BOOST = new fy(_v.H);
                     CONTROL = new fy(hr.n);
                     INFINITE = new fy(dt.C);
                     PACKET = new fy(od.K);
                     SILENT_FIRE_WORK = new fy(v9.Z);
                     Z = k(k1);
                     V = EnumEntriesKt.enumEntries(Z);
                     return;
                  }

                  c0 = s.charAt(l1);
                  break;
               default:
                  astring[l++] = s2;
                  if ((l1 += c0) < i1) {
                     c0 = s.charAt(l1);
                     continue label37;
                  }

                  s = "\\\u00b6\u00c9u\u00abc\u0002\u001e\b:\u00f8\u00a1R8\u001b\"\u0013";
                  i1 = "\\\u00b6\u00c9u\u00abc\u0002\u001e\b:\u00f8\u00a1R8\u001b\"\u0013".length();
                  c0 = '\b';
                  l1 = -1;
            }

            s1 = s.substring(++l1, l1 + c0);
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
