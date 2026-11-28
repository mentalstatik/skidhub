package su.catlean.render;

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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import su.catlean.gui.widget.SettingRowWidget;
import su.catlean.model.ch;
import su.catlean.net.su;

public final class l_ extends SettingRowWidget {
   @NotNull
   private final Setting G;
   @NotNull
   private final ch o;
   private boolean B;
   private static final long b = xf.a(2293755008729957284L, 8800054058304063788L, MethodHandles.lookup().lookupClass()).a(234364925255943L);
   private static final String[] c;
   private static final String[] d;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] i;
   private static final Map j;
   private static final long[] k;
   private static final Long[] l;
   private static final Map m;

   public l_(@NotNull Setting var1, char var2, int var3, int var4) {
      long ix = ((long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ b;
      long jx = ix ^ 80780242418322L;
      long kx = ix ^ 87219420088083L;
      Intrinsics.checkNotNullParameter(var1, a<"b">(13124, 6075345838611661164L ^ ix));
      super(var1, jx);
      this.G = var1;
      this.o = new ch(kx, yr.OUT_QUINT, c<"s">(28897, 8133973233528463569L ^ ix));
   }

   @NotNull
   @Override
   public Setting K() {
      return this.G;
   }

   @Override
   public void S(@NotNull GuiGraphicsExtractor param1, long param2, int param4, int param5, float param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/l_.txt]
   }

   @Override
   public void v(double param1, long param3, double param5, int param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/l_.txt]
   }

   @Override
   public void O(double var1, double var3, int var5) {
   }

   @Override
   public void z(int param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/l_.txt]
   }

   @Override
   public void D(char param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/l_.txt]
   }

   @Override
   public boolean S(double var1, long var3, double var5, double var7) {
      return false;
   }

   @Override
   public void o() {
      this.B = false;
   }

   static {
      long i2 = b ^ 59917115566640L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j2 = 1; j2 < 8; j2++) {
         abyte5[j2] = (byte)(i2 << j2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int k2 = 0;
      String s2 = "m\u0095\u008cbM\u00ca\u00b6`ci\u0096\u001e-)#\f\u00c1\u001d\u00e7s\u0099\u009d\u00b9\u0007\u00demep\u00d9l\u00ea\u00f6 \u00deh\u00c6\u00c3,\u00cbLd\u0018\u00ef@\u008f\u0019*\u008e\u00b6zg]\u00c0J\u00e5~\u00fc2\u008d\u0018\u00bb)\u00ed\u001c\u0082";
      int l2 = "m\u0095\u008cbM\u00ca\u00b6`ci\u0096\u001e-)#\f\u00c1\u001d\u00e7s\u0099\u009d\u00b9\u0007\u00demep\u00d9l\u00ea\u00f6 \u00deh\u00c6\u00c3,\u00cbLd\u0018\u00ef@\u008f\u0019*\u008e\u00b6zg]\u00c0J\u00e5~\u00fc2\u008d\u0018\u00bb)\u00ed\u001c\u0082"
         .length();
      char c0 = ' ';
      int i3 = -1;

      label72:
      while (true) {
         String s3 = s2.substring(++i3, i3 + c0);
         int i4 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = b(abyte4).intern();
            switch (i4) {
               case 0:
                  astring[k2++] = s4;
                  if ((i3 += c0) >= l2) {
                     c = astring;
                     d = new String[4];
                     j = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(i2 << i1 * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[5];
                     int j1 = 0;
                     String s1 = "\u0010G\b\u00ff\u0006\u00cd\u00e3\u00c6\u00c3\u008fI\u0002\u00ab\u00cbX\u00c6-\u00fb\u00eb\u00bf\u00e1\u00b0\u00d2.";
                     int k1 = "\u0010G\b\u00ff\u0006\u00cd\u00e3\u00c6\u00c3\u008fI\u0002\u00ab\u00cbX\u00c6-\u00fb\u00eb\u00bf\u00e1\u00b0\u00d2.".length();
                     byte b1 = 0;

                     label54:
                     while (true) {
                        i4 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(i4, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        i4 = j1++;
                        long k3 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long l1 = k3;
                           byte[] abyte3 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(l1 >>> 56),
                                 (byte)(l1 >>> 48),
                                 (byte)(l1 >>> 40),
                                 (byte)(l1 >>> 32),
                                 (byte)(l1 >>> 24),
                                 (byte)(l1 >>> 16),
                                 (byte)(l1 >>> 8),
                                 (byte)l1
                              }
                           );
                           long l3 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along2[i4] = l3;
                                 if (b1 >= k1) {
                                    g = along1;
                                    i = new Integer[5];
                                    m = new HashMap(13);
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte5 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte5[ix] = (byte)(i2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                                    long[] along = new long[2];
                                    int jx = 0;
                                    String s = " \u0098\u000e\u0015\u00d8DO\u00d8\u00dao\u0012\u0094\u001f\u0084\u0013~";
                                    int kx = " \u0098\u000e\u0015\u00d8DO\u00d8\u00dao\u0012\u0094\u001f\u0084\u0013~".length();
                                    byte b0 = 0;

                                    do {
                                       int j3 = b0;
                                       b0 += 8;
                                       byte[] abyte = s.substring(j3, b0).getBytes("ISO-8859-1");
                                       j3 = jx++;
                                       long lx = (abyte[0] & 255L) << 56
                                          | (abyte[1] & 255L) << 48
                                          | (abyte[2] & 255L) << 40
                                          | (abyte[3] & 255L) << 32
                                          | (abyte[4] & 255L) << 24
                                          | (abyte[5] & 255L) << 16
                                          | (abyte[6] & 255L) << 8
                                          | abyte[7] & 255L;
                                       byte[] abyte1 = cipher.doFinal(
                                          new byte[]{
                                             (byte)(lx >>> 56),
                                             (byte)(lx >>> 48),
                                             (byte)(lx >>> 40),
                                             (byte)(lx >>> 32),
                                             (byte)(lx >>> 24),
                                             (byte)(lx >>> 16),
                                             (byte)(lx >>> 8),
                                             (byte)lx
                                          }
                                       );
                                       l3 = (abyte1[0] & 255L) << 56
                                          | (abyte1[1] & 255L) << 48
                                          | (abyte1[2] & 255L) << 40
                                          | (abyte1[3] & 255L) << 32
                                          | (abyte1[4] & 255L) << 24
                                          | (abyte1[5] & 255L) << 16
                                          | (abyte1[6] & 255L) << 8
                                          | abyte1[7] & 255L;
                                       byte b4 = -1;
                                       along[j3] = l3;
                                    } while (b0 < kx);

                                    k = along;
                                    l = new Long[2];
                                    return;
                                 }
                                 break;
                              default:
                                 along2[i4] = l3;
                                 if (b1 < k1) {
                                    continue label54;
                                 }

                                 s1 = "z\u0017*\u00f4\u00d9\u0086\u00bc\u0083\u00b32\u0001\u0002\u00e3G\u00a9\u0095";
                                 k1 = "z\u0017*\u00f4\u00d9\u0086\u00bc\u0083\u00b32\u0001\u0002\u00e3G\u00a9\u0095".length();
                                 b1 = 0;
                           }

                           byte b2 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b2, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           i4 = j1++;
                           k3 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           b3 = 0;
                        }
                     }
                  }

                  c0 = s2.charAt(i3);
                  break;
               default:
                  astring[k2++] = s4;
                  if ((i3 += c0) < l2) {
                     c0 = s2.charAt(i3);
                     continue label72;
                  }

                  s2 = "\u00ed\u00d0\u0007\u009a\u00a3&\u009f\u00a7\u0010j\u00a1\u0019:\u00d8\u00d7\u00e5\u0010IB\u000be6\u00c6\u00f4)<\u00f5\u00dbH\u0090U\u00bd\u00c6";
                  l2 = "\u00ed\u00d0\u0007\u009a\u00a3&\u009f\u00a7\u0010j\u00a1\u0019:\u00d8\u00d7\u00e5\u0010IB\u000be6\u00c6\u00f4)<\u00f5\u00dbH\u0090U\u00bd\u00c6"
                     .length();
                  c0 = 16;
                  i3 = -1;
            }

            s3 = s2.substring(++i3, i3 + c0);
            i4 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int kx = 0; kx < jx; kx++) {
         int lx;
         if ((lx = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < jx - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 6624;
      if (d[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])f.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/l_", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[ix].getBytes("ISO-8859-1");
         d[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = a(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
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
         throw new RuntimeException("su/catlean/l_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 16827;
      if (i[ix] == null) {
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
         long jx = g[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])j.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/l_", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         i[ix] = kx;
      }

      return i[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int kx = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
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
         throw new RuntimeException("su/catlean/l_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static long c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 15355;
      if (l[ix] == null) {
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
         long jx = k[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])m.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               m.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/l_", exception);
         }

         long kx = (abyte2[0] & 255L) << 56
            | (abyte2[1] & 255L) << 48
            | (abyte2[2] & 255L) << 40
            | (abyte2[3] & 255L) << 32
            | (abyte2[4] & 255L) << 24
            | (abyte2[5] & 255L) << 16
            | (abyte2[6] & 255L) << 8
            | abyte2[7] & 255L;
         l[ix] = kx;
      }

      return l[ix];
   }

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      long kx = c(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(long.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/l_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
