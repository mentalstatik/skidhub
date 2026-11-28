package su.catlean.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import su.catlean.model.ch;
import su.catlean.net.su;

public final class e5 extends ed {
   @NotNull
   public static final e5 F;
   @NotNull
   private static final List p;
   @NotNull
   private static final ch g;
   private static final long b = xf.a(6399160951819827918L, -8874101462953142452L, MethodHandles.lookup().lookupClass()).a(58962383282975L);
   private static final String[] d;
   private static final String[] f;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;

   private e5(long var1) {
      var1 = b ^ var1;
      long ix = var1 ^ 4517140820193L;
      super(ix, b<"j">(20052, 2661127608502248657L ^ var1));
   }

   @Override
   public void x(@NotNull GuiGraphicsExtractor param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/e5.txt]
   }

   @NotNull
   public final String H(long var1, int var3) {
      var1 = b ^ var1;
      int ix = var3 / d<"s">(3946, 1659897364876944772L ^ var1);
      String s = b<"j">(12761, 8668362448920236262L ^ var1);
      Object[] aobject = new Object[]{var3 % d<"s">(4589, 4516518245822462722L ^ var1) / d<"s">(24317, 1907586602961318935L ^ var1)};
      String s1 = String.format(s, Arrays.copyOf(aobject, aobject.length));
      Intrinsics.checkNotNullExpressionValue(s1, b<"j">(4879, 8730776013264712252L ^ var1));
      return ix + ":" + s1;
   }

   private static final boolean o(nc param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/e5.txt]
   }

   private static final boolean F(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long k2 = b ^ 94862532802503L;
      long l2 = k2 ^ 117955260135243L;
      long i3 = k2 ^ 12848814937240L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k2 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[15];
      int i2 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/e5/1.txt>";
      int j2 = 2996 /* encrypted table #0, raw/blobs/e5/0.txt */;
      char c0 = ' ';
      int j3 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++j3, j3 + c0);
         int j4 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte3).intern();
            switch (j4) {
               case 0:
                  astring[i2++] = s3;
                  if ((j3 += c0) >= j2) {
                     d = astring;
                     f = new String[15];
                     k = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int l = 1; l < 8; l++) {
                        abyte4[l] = (byte)(k2 << l * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[8];
                     int i1 = 0;
                     String s = "U\u0083\u00df\u0093-R\u00b0b\u0007%\bp0Q\u0004\u00cb\u00eb*\u00fc\u00a5/\u00b6\u000e_\u0019\u0082\u00c4\u0001\u0001\u0085\u001a\u0097\u00cc\u008c[\u00c3\u00fbA\u008c\u00cb\u00b1}\u00ac\u0083\u000f\u00ce\r\u00af";
                     int j1 = "U\u0083\u00df\u0093-R\u00b0b\u0007%\bp0Q\u0004\u00cb\u00eb*\u00fc\u00a5/\u00b6\u000e_\u0019\u0082\u00c4\u0001\u0001\u0085\u001a\u0097\u00cc\u008c[\u00c3\u00fbA\u008c\u00cb\u00b1}\u00ac\u0083\u000f\u00ce\r\u00af"
                        .length();
                     byte b0 = 0;

                     label46:
                     while (true) {
                        j4 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(j4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        j4 = i1++;
                        long k3 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long k1 = k3;
                           byte[] abyte2 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(k1 >>> 56),
                                 (byte)(k1 >>> 48),
                                 (byte)(k1 >>> 40),
                                 (byte)(k1 >>> 32),
                                 (byte)(k1 >>> 24),
                                 (byte)(k1 >>> 16),
                                 (byte)(k1 >>> 8),
                                 (byte)k1
                              }
                           );
                           long i4 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along1[j4] = i4;
                                 if (b0 >= j1) {
                                    i = along;
                                    j = new Integer[8];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int jx = 1; jx < 8; jx++) {
                                       abyte4[jx] = (byte)(k2 << jx * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long kx = -4176845022140673761L;
                                    byte[] abyte = cipher.doFinal(
                                       new byte[]{
                                          (byte)(kx >>> 56),
                                          (byte)(kx >>> 48),
                                          (byte)(kx >>> 40),
                                          (byte)(kx >>> 32),
                                          (byte)(kx >>> 24),
                                          (byte)(kx >>> 16),
                                          (byte)(kx >>> 8),
                                          (byte)kx
                                       }
                                    );
                                    long l3 = (abyte[0] & 255L) << 56
                                       | (abyte[1] & 255L) << 48
                                       | (abyte[2] & 255L) << 40
                                       | (abyte[3] & 255L) << 32
                                       | (abyte[4] & 255L) << 24
                                       | (abyte[5] & 255L) << 16
                                       | (abyte[6] & 255L) << 8
                                       | abyte[7] & 255L;
                                    byte b2 = -1;
                                    long ix = l3;
                                    F = new e5(l2);
                                    p = new ArrayList();
                                    g = new ch(i3, yr.OUT_BACK, ix);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j4] = i4;
                                 if (b0 < j1) {
                                    continue label46;
                                 }

                                 s = "\u001c\u00f2]\u009f\u00fe,$P\u00d0\u00fc/z\u001e\u00f5\u00b8b";
                                 j1 = "\u001c\u00f2]\u009f\u00fe,$P\u00d0\u00fc/z\u001e\u00f5\u00b8b".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte1 = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j4 = i1++;
                           k3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           b3 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[i2++] = s3;
                  if ((j3 += c0) < j2) {
                     c0 = s1.charAt(j3);
                     continue label64;
                  }

                  s1 = "!\u00b9\u000f%\r\u00c7s\u00a03\u00d6\u00dc\u00bd\u00e5\u00f5P\u00e6\u0010\u0004\u00907|\u00dc\u0006\u0001\u008d\\>k9\u0083\u0091\u00164";
                  j2 = "!\u00b9\u000f%\r\u00c7s\u00a03\u00d6\u00dc\u00bd\u00e5\u00f5P\u00e6\u0010\u0004\u00907|\u00dc\u0006\u0001\u008d\\>k9\u0083\u0091\u00164"
                     .length();
                  c0 = 16;
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
            j4 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int kx = 0; kx < jx; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < jx - 2) {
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

   private static String b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 27149;
      if (f[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])h.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/e5", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[ix].getBytes("ISO-8859-1");
         f[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return f[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/e5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 25043;
      if (j[ix] == null) {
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
         long jx = i[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])k.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/e5", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         j[ix] = kx;
      }

      return j[ix];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int kx = d(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/e5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
