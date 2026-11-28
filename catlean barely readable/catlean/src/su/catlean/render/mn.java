package su.catlean.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.model.ch;
import su.catlean.net.su;

public final class mn extends ed {
   @NotNull
   public static final mn f;
   @NotNull
   private static final List F;
   @Nullable
   private static LivingEntity U;
   @NotNull
   private static final ch R;
   @NotNull
   private static final ch z;
   private static int l;
   private static final long b = xf.a(770499008892275822L, -632373115851183210L, MethodHandles.lookup().lookupClass()).a(76271064990129L);
   private static final String[] d;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;

   private mn(long var1) {
      var1 = b ^ var1;
      long ix = var1 ^ 114135703154438L;
      super(ix, b<"n">(23344, 3439320934014240395L ^ var1));
   }

   @Nullable
   public final LivingEntity B() {
      return U;
   }

   public final void l(@Nullable LivingEntity var1) {
      U = var1;
   }

   @NotNull
   public final ch k() {
      return R;
   }

   @Override
   public void D(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/mn.txt]
   }

   @Override
   public void x(@NotNull GuiGraphicsExtractor var1, long var2) {
      long ix = var2 ^ 31147559171485L;
      Intrinsics.checkNotNullParameter(var1, b<"n">(31092, 445193265651215928L ^ var2));
      this.h(var1, false, ix);
   }

   @Override
   public void k(@NotNull GuiGraphicsExtractor var1, long var2) {
      long ix = var2 ^ 3501711670718L;
      Intrinsics.checkNotNullParameter(var1, b<"n">(5267, 8078982702544194533L ^ var2));
      this.h(var1, true, ix);
   }

   private final void h(GuiGraphicsExtractor param1, boolean param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/mn.txt]
   }

   private final void o(GuiGraphicsExtractor param1, Player param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/mn.txt]
   }

   private final void I(GuiGraphicsExtractor param1, LivingEntity param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/mn.txt]
   }

   private final void p(long param1, GuiGraphicsExtractor param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/mn.txt]
   }

   private final void U(GuiGraphicsExtractor param1, LivingEntity param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/mn.txt]
   }

   private final void f(GuiGraphicsExtractor param1, long param2, List param4, boolean param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/mn.txt]
   }

   private static final boolean P(mr param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/mn.txt]
   }

   private static final boolean h(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long l2 = b ^ 134739678946835L;
      long i3 = l2 ^ 39990589110648L;
      long j3 = l2 ^ 10826402413314L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i2 = 1; i2 < 8; i2++) {
         abyte5[i2] = (byte)(l2 << i2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[23];
      int j2 = 0;
      String s2 = "<encrypted string table #2 — raw/blobs/mn/2.txt>";
      int k2 = 3180 /* encrypted table #0, raw/blobs/mn/0.txt */;
      char c0 = '(';
      int k3 = -1;

      label74:
      while (true) {
         String s3 = s2.substring(++k3, k3 + c0);
         int k4 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = b(abyte4).intern();
            switch (k4) {
               case 0:
                  astring[j2++] = s4;
                  if ((k3 += c0) >= k2) {
                     d = astring;
                     g = new String[23];
                     k = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(l2 << i1 * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[35];
                     int j1 = 0;
                     String s1 = "<encrypted string table #3 — raw/blobs/mn/3.txt>";
                     int k1 = 1100 /* encrypted table #1, raw/blobs/mn/1.txt */;
                     byte b1 = 0;

                     label56:
                     while (true) {
                        k4 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(k4, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        k4 = j1++;
                        long i4 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long l1 = i4;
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
                           long j4 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along2[k4] = j4;
                                 if (b1 >= k1) {
                                    i = along1;
                                    j = new Integer[35];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte5[ix] = (byte)(l2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                                    long[] along = new long[2];
                                    int jx = 0;
                                    String s = "\u00d4scx\u00eau'j\u00d4scx\u00eau'j";
                                    int kx = "\u00d4scx\u00eau'j\u00d4scx\u00eau'j".length();
                                    byte b0 = 0;

                                    do {
                                       int l3 = b0;
                                       b0 += 8;
                                       byte[] abyte = s.substring(l3, b0).getBytes("ISO-8859-1");
                                       l3 = jx++;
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
                                       j4 = (abyte1[0] & 255L) << 56
                                          | (abyte1[1] & 255L) << 48
                                          | (abyte1[2] & 255L) << 40
                                          | (abyte1[3] & 255L) << 32
                                          | (abyte1[4] & 255L) << 24
                                          | (abyte1[5] & 255L) << 16
                                          | (abyte1[6] & 255L) << 8
                                          | abyte1[7] & 255L;
                                       byte b4 = -1;
                                       along[l3] = j4;
                                    } while (b0 < kx);

                                    f = new mn(i3);
                                    F = new ArrayList();
                                    R = new ch(j3, yr.OUT_BACK, along[0]);
                                    z = new ch(j3, yr.OUT_QUINT, along[1]);
                                    return;
                                 }
                                 break;
                              default:
                                 along2[k4] = j4;
                                 if (b1 < k1) {
                                    continue label56;
                                 }

                                 s1 = "D:\u00d9\u00d1\u000f\u00ed4\u0017\u00ea\u00b1\u0094t\u00ed\u00c8\u0088\u00cb";
                                 k1 = "D:\u00d9\u00d1\u000f\u00ed4\u0017\u00ea\u00b1\u0094t\u00ed\u00c8\u0088\u00cb".length();
                                 b1 = 0;
                           }

                           byte b2 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b2, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           k4 = j1++;
                           i4 = (abyte2[0] & 255L) << 56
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

                  c0 = s2.charAt(k3);
                  break;
               default:
                  astring[j2++] = s4;
                  if ((k3 += c0) < k2) {
                     c0 = s2.charAt(k3);
                     continue label74;
                  }

                  s2 = "\u0082\u0003u\u001b\u00f0\u00e8\u00cb\u00af]},\u00a2\u008c\u00f0\u00b4\u00c2\u00b3\u00f7\u0088Qq\u00c9\u008b\u00fdA\u00be\u0011\u00a0\u00ee\u00ab\u00edr\u000b\u00b7\u00e0\u00bbM\u00f3\u0018Z\u0010\u00f3-a\u0002\u00be LA\u00bd\u009b\u0010\u00bd')\u0099\u00ba";
                  k2 = "\u0082\u0003u\u001b\u00f0\u00e8\u00cb\u00af]},\u00a2\u008c\u00f0\u00b4\u00c2\u00b3\u00f7\u0088Qq\u00c9\u008b\u00fdA\u00be\u0011\u00a0\u00ee\u00ab\u00edr\u000b\u00b7\u00e0\u00bbM\u00f3\u0018Z\u0010\u00f3-a\u0002\u00be LA\u00bd\u009b\u0010\u00bd')\u0099\u00ba"
                     .length();
                  c0 = '(';
                  k3 = -1;
            }

            s3 = s2.substring(++k3, k3 + c0);
            k4 = 0;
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

   private static String b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 17115;
      if (g[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])h.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/mn", exception);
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
         g[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[ix];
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
         throw new RuntimeException("su/catlean/mn" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 17277;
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
            throw new RuntimeException("su/catlean/mn", exception);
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
         throw new RuntimeException("su/catlean/mn" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
