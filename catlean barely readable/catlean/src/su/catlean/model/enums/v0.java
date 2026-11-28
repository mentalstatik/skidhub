package su.catlean.model.enums;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum v0 {
   private final float m;
   private final float k;
   private final float y;
   private final float K;
   public static final v0 SMOKE;
   public static final v0 CIRCLE;
   public static final v0 CRACK;
   public static final v0 CLOUD;
   public static final v0 DOLLAR;
   public static final v0 DROP;
   public static final v0 FIREFLY;
   public static final v0 FIREFLY_ALT;
   public static final v0 HEART;
   public static final v0 SNOWFLAKE;
   public static final v0 STAR;
   public static final v0 TRIANGLE1;
   public static final v0 TRIANGLE2;
   public static final v0 TRIANGLE3;
   public static final v0 TRIANGLE4;
   public static final v0 HALO;
   public static final v0 TRIANGLE5;
   private static String i;
   private static final long a = xf.a(-4503889071277129349L, -1415416580239347249L, MethodHandles.lookup().lookupClass()).a(254475646603602L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d;

   private v0(float var3, float var4, float var5, float var6) {
      this.m = var3;
      this.k = var4;
      this.y = var5;
      this.K = var6;
   }

   public final float R() {
      return this.m;
   }

   public final float N() {
      return this.k;
   }

   public final float A() {
      return this.y;
   }

   public final float b() {
      return this.K;
   }

   @NotNull
   public static EnumEntries z() {
      return B;
   }

   static {
      long l1 = a ^ 82415572106283L;
      long i2 = l1 ^ 47177030374033L;
      if (xm.a<"m">(6889286357213488514L, l1) == null) {
         xm.a<"m">("athmhb", 6833545808530956937L, l1);
      }

      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[17];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/v0/2.txt>";
      int k1 = 768 /* encrypted table #0, raw/blobs/v0/0.txt */;
      char c0 = 16;
      int j2 = -1;

      label58:
      while (true) {
         String s2 = s1.substring(++j2, j2 + c0);
         int i3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (i3) {
               case 0:
                  astring[j1++] = s3;
                  if ((j2 += c0) >= k1) {
                     d = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[23];
                     int j = 0;
                     String s = "<encrypted string table #3 — raw/blobs/v0/3.txt>";
                     int kx = 712 /* encrypted table #1, raw/blobs/v0/1.txt */;
                     byte b0 = 0;

                     label40:
                     while (true) {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(i3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i3 = j++;
                        long k2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = k2;
                           byte[] abyte1 = cipher.doFinal(
                              new byte[]{
                                 (byte)(l >>> 56),
                                 (byte)(l >>> 48),
                                 (byte)(l >>> 40),
                                 (byte)(l >>> 32),
                                 (byte)(l >>> 24),
                                 (byte)(l >>> 16),
                                 (byte)(l >>> 8),
                                 (byte)l
                              }
                           );
                           long l2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[i3] = l2;
                                 if (b0 >= kx) {
                                    b = along;
                                    c = new Integer[23];
                                    SMOKE = new v0(0.0F, 0.0F, 0.3906F, 0.3906F);
                                    CIRCLE = new v0(0.3906F, 0.0F, 0.6406F, 0.25F);
                                    CRACK = new v0(0.6406F, 0.0F, 0.8906F, 0.25F);
                                    CLOUD = new v0(0.8906F, 0.0F, 0.9531F, 0.0625F);
                                    DOLLAR = new v0(0.8906F, 0.0625F, 0.9531F, 0.125F);
                                    DROP = new v0(0.8906F, 0.125F, 0.9531F, 0.1875F);
                                    FIREFLY = new v0(0.8906F, 0.1875F, 0.9531F, 0.25F);
                                    FIREFLY_ALT = new v0(0.3906F, 0.25F, 0.4531F, 0.3125F);
                                    HEART = new v0(0.4531F, 0.25F, 0.5156F, 0.3125F);
                                    SNOWFLAKE = new v0(0.5156F, 0.25F, 0.5781F, 0.3125F);
                                    STAR = new v0(0.5781F, 0.25F, 0.6406F, 0.3125F);
                                    TRIANGLE1 = new v0(0.6406F, 0.25F, 0.7031F, 0.3125F);
                                    TRIANGLE2 = new v0(0.7031F, 0.25F, 0.7656F, 0.3125F);
                                    TRIANGLE3 = new v0(0.7656F, 0.25F, 0.8281F, 0.3125F);
                                    TRIANGLE4 = new v0(0.8281F, 0.25F, 0.8906F, 0.3125F);
                                    HALO = new v0(0.8906F, 0.25F, 0.9531F, 0.3096F);
                                    TRIANGLE5 = new v0(0.3906F, 0.3125F, 0.4531F, 0.3701F);
                                    B = EnumEntriesKt.enumEntries(W);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i3] = l2;
                                 if (b0 < kx) {
                                    continue label40;
                                 }

                                 s = "\u0004\u00d4\n\u0005FV\u0083\u00f5uA\u00f7\u00f2\u00c3T\u00da\u00fd";
                                 kx = "\u0004\u00d4\n\u0005FV\u0083\u00f5uA\u00f7\u00f2\u00c3T\u00da\u00fd".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i3 = j++;
                           k2 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b2 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(j2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j2 += c0) < k1) {
                     c0 = s1.charAt(j2);
                     continue label58;
                  }

                  s1 = "nE<t\u00ae#S\u00ac\b\u001c\u0019\u00e3ESo\u009a#";
                  k1 = "nE<t\u00ae#S\u00ac\b\u001c\u0019\u00e3ESo\u009a#".length();
                  c0 = '\b';
                  j2 = -1;
            }

            s2 = s1.substring(++j2, j2 + c0);
            i3 = 0;
         }
      }
   }

   public static void f(String var0) {
      i = var0;
   }

   public static String L() {
      return i;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static int a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 6810;
      if (c[ix] == null) {
         byte[] abyte = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long j = b[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])d.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/v0", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         c[ix] = kx;
      }

      return c[ix];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int kx = a(ix, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/v0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
