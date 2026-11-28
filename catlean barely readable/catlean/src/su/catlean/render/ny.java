package su.catlean.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.config.lm;
import su.catlean.config.t4;
import su.catlean.game.z;
import su.catlean.gui.widget.DraggablePanel;
import su.catlean.model.ch;
import su.catlean.model.ii;
import su.catlean.model.s;
import su.catlean.net.su;

public final class ny extends DraggablePanel {
   @NotNull
   public static final ny T;
   @NotNull
   private static final List U;
   private static float g;
   @NotNull
   private static u P;
   @Nullable
   private static s J;
   @NotNull
   private static final ii x;
   @Nullable
   private static mm Y;
   @NotNull
   private static final z b;
   @NotNull
   private static final z C;
   @NotNull
   private static final ch p;
   private static final long a = xf.a(-2543438958906318259L, -4610146873666428646L, MethodHandles.lookup().lookupClass()).a(207713688448607L);
   private static final String[] f;
   private static final String[] h;
   private static final Map j = new HashMap(13);
   private static final long[] l;
   private static final Integer[] n;
   private static final Map s;

   private ny(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 12828049807658L;
      super(b<"c">(17783, 2132038368358604438L ^ var1), 0.0F, 0.0F, 0.0F, i, 0.0F, d<"n">(906, 8858304958290001167L ^ var1), null);
   }

   @Nullable
   public final mm O() {
      return Y;
   }

   public final void Q(@Nullable mm var1) {
      Y = var1;
   }

   @Override
   public void l(long var1) {
      long i = var1 ^ 114226563562929L;
      long jx = var1 ^ 39748891841889L;
      long k = var1 ^ 122364024014449L;
      List list = new ArrayList();
      Collection collection = un.W.Q().s(jx);
      int lx = 0;
      lm[] alm = collection.toArray(new lm[0]);
      int i1 = 0;
      lx = alm.length;

      Object object;
      while (true) {
         if (i1 < lx) {
            lm lm = alm[i1];
            object = list;
            if (var1 <= 0L) {
               break;
            }

            list.add(new s(lm.D(), 0.0F, i, 0.0F, u.MODULES, d<"n">(28580, 7708800446451159887L ^ var1), null));
            i1++;
            if (var1 >= 0L) {
               continue;
            }
         }

         object = un.W.R().q(k);
         break;
      }

      collection = (Collection)object;
      int k1 = 0;
      t4[] at4 = collection.toArray(new t4[0]);
      int j1 = 0;
      k1 = at4.length;

      while (true) {
         if (j1 < k1) {
            t4 t4 = at4[j1];
            list.add(new s(t4.N(), 0.0F, i, 0.0F, u.WIDGETS, d<"n">(28580, 7708800446451159887L ^ var1), null));
            j1++;
            if (var1 <= 0L) {
               break;
            }

            if (var1 >= 0L) {
               continue;
            }
         }

         U.clear();
         U.addAll(list);
         break;
      }
   }

   @Override
   public void u(@NotNull GuiGraphicsExtractor param1, int param2, long param3, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ny.txt]
   }

   private final void E(long param1, GuiGraphicsExtractor param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ny.txt]
   }

   @Override
   public void Z(float param1, long param2, float param4, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ny.txt]
   }

   static {
      long k2 = a ^ 116917070126665L;
      long l2 = k2 ^ 47317394679629L;
      long i3 = k2 ^ 35972662536781L;
      long j3 = k2 ^ 118352604213604L;
      long k3 = k2 ^ 84402595260114L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k2 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[16];
      int i2 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/ny/2.txt>";
      int j2 = 1388 /* encrypted table #0, raw/blobs/ny/0.txt */;
      char c0 = 24;
      int l3 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++l3, l3 + c0);
         int l4 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte3).intern();
            switch (l4) {
               case 0:
                  astring[i2++] = s3;
                  if ((l3 += c0) >= j2) {
                     f = astring;
                     h = new String[16];
                     s = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int lx = 1; lx < 8; lx++) {
                        abyte4[lx] = (byte)(k2 << lx * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[20];
                     int i1 = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/ny/3.txt>";
                     int j1 = 601 /* encrypted table #1, raw/blobs/ny/1.txt */;
                     byte b0 = 0;

                     label46:
                     while (true) {
                        l4 = b0;
                        b0 += 8;
                        byte[] abyte1 = sx.substring(l4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l4 = i1++;
                        long i4 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long k1 = i4;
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
                           long k4 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along1[l4] = k4;
                                 if (b0 >= j1) {
                                    l = along;
                                    n = new Integer[20];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int jx = 1; jx < 8; jx++) {
                                       abyte4[jx] = (byte)(k2 << jx * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long k = 3941997517884494439L;
                                    byte[] abyte = cipher.doFinal(
                                       new byte[]{
                                          (byte)(k >>> 56),
                                          (byte)(k >>> 48),
                                          (byte)(k >>> 40),
                                          (byte)(k >>> 32),
                                          (byte)(k >>> 24),
                                          (byte)(k >>> 16),
                                          (byte)(k >>> 8),
                                          (byte)k
                                       }
                                    );
                                    long j4 = (abyte[0] & 255L) << 56
                                       | (abyte[1] & 255L) << 48
                                       | (abyte[2] & 255L) << 40
                                       | (abyte[3] & 255L) << 32
                                       | (abyte[4] & 255L) << 24
                                       | (abyte[5] & 255L) << 16
                                       | (abyte[6] & 255L) << 8
                                       | abyte[7] & 255L;
                                    byte b2 = -1;
                                    long i = j4;
                                    T = new ny(l2);
                                    U = new ArrayList();
                                    g = 40.0F;
                                    P = u.MODULES;
                                    x = new ii();
                                    b = new z(
                                       b<"c">(31901, 4886293062058480758L ^ k2),
                                       i3,
                                       d<"n">(30784, 6450447081624843737L ^ k2),
                                       d<"n">(3020, 2045244623560590932L ^ k2)
                                    );
                                    C = new z(
                                       b<"c">(18724, 607681556103733704L ^ k2),
                                       i3,
                                       d<"n">(3020, 2045244623560590932L ^ k2),
                                       d<"n">(3020, 2045244623560590932L ^ k2)
                                    );
                                    p = new ch(k3, yr.OUT_QUINT, i);
                                    T.l(j3);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l4] = k4;
                                 if (b0 < j1) {
                                    continue label46;
                                 }

                                 sx = "\u00b1\u00f8F\u0090A\u00feA/\u009fR\u00bc58\u00c9\u00c0\u00da";
                                 j1 = "\u00b1\u00f8F\u0090A\u00feA/\u009fR\u00bc58\u00c9\u00c0\u00da".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte1 = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l4 = i1++;
                           i4 = (abyte1[0] & 255L) << 56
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

                  c0 = s1.charAt(l3);
                  break;
               default:
                  astring[i2++] = s3;
                  if ((l3 += c0) < j2) {
                     c0 = s1.charAt(l3);
                     continue label64;
                  }

                  s1 = "\u008f\u00ccr\u00c4o\u00c9\u00f3;\u009f\u0015\u0004T_\u00fe\u00a2\u0019\u0018L\u00af0\u009b\u009a9\u001dI\u001b\u00a2D\u000b\u00c48\u00c9\u00c3e(\u00bcI\u00b4\u00fe\u0001k";
                  j2 = "\u008f\u00ccr\u00c4o\u00c9\u00f3;\u009f\u0015\u0004T_\u00fe\u00a2\u0019\u0018L\u00af0\u009b\u009a9\u001dI\u001b\u00a2D\u000b\u00c48\u00c9\u00c3e(\u00bcI\u00b4\u00fe\u0001k"
                     .length();
                  c0 = 16;
                  l3 = -1;
            }

            s2 = s1.substring(++l3, l3 + c0);
            l4 = 0;
         }
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 25314;
      if (h[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])j.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ny", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = f[i].getBytes("ISO-8859-1");
         h[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return h[i];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      String sx = b(i, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/ny" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 18305;
      if (n[i] == null) {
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
         long jx = l[i];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])s.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               s.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ny", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         n[i] = k;
      }

      return n[i];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = d(i, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/ny" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
