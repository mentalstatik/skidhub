package su.catlean.render;

import dev.redstones.mediaplayerinfo.MediaInfo;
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
import kotlin.Unit;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.model.ch;
import su.catlean.model.ii;
import su.catlean.net.su;

public final class ei extends ed {
   @NotNull
   public static final ei m;
   @Nullable
   private static MediaInfo O;
   @NotNull
   private static Identifier k;
   @NotNull
   private static Vec2 f;
   private static boolean E;
   @NotNull
   private static String t;
   @NotNull
   private static final ch z;
   @NotNull
   private static final ch p;
   private static boolean w;
   private static int H;
   @NotNull
   private static ii A;
   private static final long b = xf.a(-7593987698672929601L, 3742551302715018380L, MethodHandles.lookup().lookupClass()).a(219532543621820L);
   private static final String[] d;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map l;

   private ei(long var1) {
      var1 = b ^ var1;
      long ix = var1 ^ 52731384611864L;
      super(ix, b<"g">(30078, 7120407715361126158L ^ var1));
   }

   @Override
   public void x(@NotNull GuiGraphicsExtractor param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ei.txt]
   }

   @Override
   public void D(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ei.txt]
   }

   private static final Unit k() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ei.txt]
   }

   static {
      long l2 = b ^ 104138200055491L;
      long i3 = l2 ^ 79547885882038L;
      long k5 = l2 ^ 36698858539544L;
      int j3 = (int)((l2 ^ 36698858539544L) >>> 56);
      int k3 = (int)((l2 ^ 36698858539544L) << 8 >>> 32);
      int l3 = (int)(k5 << 40 >>> 40);
      long i4 = l2 ^ 47618279894385L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i2 = 1; i2 < 8; i2++) {
         abyte5[i2] = (byte)(l2 << i2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int j2 = 0;
      String s2 = "<encrypted string table #1 — raw/blobs/ei/1.txt>";
      int k2 = 776 /* encrypted table #0, raw/blobs/ei/0.txt */;
      char c0 = ' ';
      int j4 = -1;

      label74:
      while (true) {
         String s3 = s2.substring(++j4, j4 + c0);
         byte b2 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = b(abyte4).intern();
            switch (b2) {
               case 0:
                  astring[j2++] = s4;
                  if ((j4 += c0) >= k2) {
                     d = astring;
                     g = new String[9];
                     l = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(l2 << i1 * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[7];
                     int j1 = 0;
                     String s1 = "\u00b2:\u00eb\u00cf\u007f\u0094q\u0086&_\u00ear}\u00e6\u00c2\u00a6\u00c6\u0091\u009b\u00b7\u00db\u0005\u00c3p\u00dc\u00f6.\u00d2<\u0099\u000b\u00d0\u00e1\f\u0018\u00fa\u008d\u00c3\u00d1\u00cf";
                     int k1 = "\u00b2:\u00eb\u00cf\u007f\u0094q\u0086&_\u00ear}\u00e6\u00c2\u00a6\u00c6\u0091\u009b\u00b7\u00db\u0005\u00c3p\u00dc\u00f6.\u00d2<\u0099\u000b\u00d0\u00e1\f\u0018\u00fa\u008d\u00c3\u00d1\u00cf"
                        .length();
                     byte b1 = 0;

                     label56:
                     while (true) {
                        byte b3 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(b3, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        int k4 = j1++;
                        long i5 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b6 = -1;

                        while (true) {
                           long l1 = i5;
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
                           long j5 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b6) {
                              case 0:
                                 along2[k4] = j5;
                                 if (b1 >= k1) {
                                    i = along1;
                                    j = new Integer[7];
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
                                    String s = "s?\u00bbx\r\u00e7,\u001c\u00a7\u0090\u008f3TB5$";
                                    int kx = "s?\u00bbx\r\u00e7,\u001c\u00a7\u0090\u008f3TB5$".length();
                                    byte b0 = 0;

                                    do {
                                       byte b5 = b0;
                                       b0 += 8;
                                       byte[] abyte = s.substring(b5, b0).getBytes("ISO-8859-1");
                                       int l4 = jx++;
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
                                       j5 = (abyte1[0] & 255L) << 56
                                          | (abyte1[1] & 255L) << 48
                                          | (abyte1[2] & 255L) << 40
                                          | (abyte1[3] & 255L) << 32
                                          | (abyte1[4] & 255L) << 24
                                          | (abyte1[5] & 255L) << 16
                                          | (abyte1[6] & 255L) << 8
                                          | abyte1[7] & 255L;
                                       byte b7 = -1;
                                       along[l4] = j5;
                                    } while (b0 < kx);

                                    m = new ei(i3);
                                    k = q4.f(b<"g">(11550, 2991851376652835504L ^ l2), (byte)j3, k3, l3, b<"g">(31653, 7800133505223887882L ^ l2));
                                    f = new Vec2(1.0F, 1.0F);
                                    E = true;
                                    t = "";
                                    z = new ch(i4, yr.OUT_QUINT, along[1]);
                                    p = new ch(i4, yr.OUT_BACK, along[0]);
                                    A = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along2[k4] = j5;
                                 if (b1 < k1) {
                                    continue label56;
                                 }

                                 s1 = "\u00a6D3D\u0018\u001a\u00a3\u00df\u0080d\u00b5Z\u00ef\u00a7\u0094\u00dd";
                                 k1 = "\u00a6D3D\u0018\u001a\u00a3\u00df\u0080d\u00b5Z\u00ef\u00a7\u0094\u00dd".length();
                                 b1 = 0;
                           }

                           byte b4 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b4, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           k4 = j1++;
                           i5 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           b6 = 0;
                        }
                     }
                  }

                  c0 = s2.charAt(j4);
                  break;
               default:
                  astring[j2++] = s4;
                  if ((j4 += c0) < k2) {
                     c0 = s2.charAt(j4);
                     continue label74;
                  }

                  s2 = "\n\f\u00f7u\u008cH4\u0001\u0006\u0010\u00e1a\u00ddVCQ\u0010\"\u00f5\u00d5\u0004\u00cde\u0097\u00a2\u00d9\u00deq\u00d0\u00cd\u0012\u008fj";
                  k2 = "\n\f\u00f7u\u008cH4\u0001\u0006\u0010\u00e1a\u00ddVCQ\u0010\"\u00f5\u00d5\u0004\u00cde\u0097\u00a2\u00d9\u00deq\u00d0\u00cd\u0012\u008fj"
                     .length();
                  c0 = 16;
                  j4 = -1;
            }

            s3 = s2.substring(++j4, j4 + c0);
            b2 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 30211;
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
            throw new RuntimeException("su/catlean/ei", exception);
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
         throw new RuntimeException("su/catlean/ei" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 15353;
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
         Object[] aobject = (Object[])l.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ei", exception);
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
         throw new RuntimeException("su/catlean/ei" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
