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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;

public final class ms extends ed {
   @NotNull
   public static final ms Z;
   @NotNull
   private static final BoolSetting o;
   @NotNull
   private static final BoolSetting F;
   @NotNull
   private static final BoolSetting S;
   @NotNull
   private static final BoolSetting t;
   @NotNull
   private static final BoolSetting d;
   @NotNull
   private static final BoolSetting y;
   @NotNull
   private static final BoolSetting q;
   private static final long b = xf.a(-5112835795063466715L, 3253375073079702485L, MethodHandles.lookup().lookupClass()).a(81533112475551L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map k;

   private ms(char var1, long var2) {
      long ix = ((long)var1 << 48 | var2 << 16 >>> 16) ^ b;
      long jx = ix ^ 95514754611765L;
      super(jx, b<"r">(32098, 3525092147879176269L ^ ix));
   }

   private final boolean k(long var1) {
      var1 = b ^ var1;
      long ix = var1 ^ 15903842852509L;
      return (Boolean)o.p(this, ix, M[0]);
   }

   private final boolean X(long var1) {
      var1 = b ^ var1;
      long ix = var1 ^ 16173990971280L;
      return (Boolean)F.p(this, ix, M[1]);
   }

   private final boolean K(long var1) {
      var1 = b ^ var1;
      long ix = var1 ^ 121057156447246L;
      return (Boolean)S.p(this, ix, M[2]);
   }

   private final boolean v(byte var1, int var2, int var3) {
      long ix = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ b;
      long jx = ix ^ 81789828422929L;
      return (Boolean)t.p(this, jx, M[3]);
   }

   private final boolean c(long var1) {
      var1 = b ^ var1;
      long ix = var1 ^ 9586719206541L;
      return (Boolean)d.p(this, ix, M[4]);
   }

   private final boolean q(int var1, char var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      long jx = ix ^ 85779860875716L;
      return (Boolean)y.p(this, jx, M[5]);
   }

   private final boolean g(long var1) {
      var1 = b ^ var1;
      long ix = var1 ^ 31946473466430L;
      return (Boolean)q.p(this, ix, M[d<"n">(10274, 3988579408767525667L ^ var1)]);
   }

   @Override
   public void x(@NotNull GuiGraphicsExtractor param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ms.txt]
   }

   @Override
   public void k(@NotNull GuiGraphicsExtractor var1, long var2) {
      long ix = var2 ^ 65498780054924L;
      long jx = var2 ^ 50269969389657L;
      Intrinsics.checkNotNullParameter(var1, b<"r">(9882, 2694981505369384010L ^ var2));
      s6.i(jx).o(ix);
   }

   static {
      long l1 = b ^ 12399366464551L;
      long i2 = l1 ^ 12783718113912L;
      int j2 = (int)((l1 ^ 110513613942399L) >>> 48);
      long k2 = (l1 ^ 110513613942399L) << 16 >>> 16;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[34];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/ms/1.txt>";
      int k1 = 3612 /* encrypted table #0, raw/blobs/ms/0.txt */;
      char c0 = 16;
      int l2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l2, l2 + c0);
         int k3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (k3) {
               case 0:
                  astring[j1++] = s3;
                  if ((l2 += c0) >= k1) {
                     f = astring;
                     g = new String[34];
                     k = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[8];
                     int jx = 0;
                     String s = "\u00c7b\u0016\u009a\u008at,\u00b8\"Rh\u0018\u001fbe\u00b1\u00f5\u0013\u0003\u00dc_\u0095\u00f8b\u0089\u00a7\u00ea\u00f2\u00efp\u009e\u00dcVH\u00e9OZ\u0011H\u00fb\rv\u0091a\u000b\u008d\u0096\u00fb";
                     int kx = "\u00c7b\u0016\u009a\u008at,\u00b8\"Rh\u0018\u001fbe\u00b1\u00f5\u0013\u0003\u00dc_\u0095\u00f8b\u0089\u00a7\u00ea\u00f2\u00efp\u009e\u00dcVH\u00e9OZ\u0011H\u00fb\rv\u0091a\u000b\u008d\u0096\u00fb"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = jx++;
                        long i3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = i3;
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
                           long j3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[k3] = j3;
                                 if (b0 >= kx) {
                                    i = along;
                                    j = new Integer[8];
                                    KProperty[] akproperty = new KProperty[d<"n">(27146, 6513439426621888203L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       ms.class, b<"r">(11967, 5954426137690586587L ^ l1), b<"r">(16809, 280722751629480649L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       ms.class, b<"r">(11272, 1356061713315118972L ^ l1), b<"r">(20681, 1791353472602063800L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       ms.class, b<"r">(3952, 615331892855938070L ^ l1), b<"r">(1075, 7187660928686102363L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       ms.class, b<"r">(17415, 8831934717111129957L ^ l1), b<"r">(13584, 3308161703283566199L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       ms.class, b<"r">(16571, 6394109755524436935L ^ l1), b<"r">(12426, 1026742543358960625L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       ms.class, b<"r">(2822, 6942663506976774247L ^ l1), b<"r">(4694, 6919540767190614305L ^ l1), 0
                                    );
                                    akproperty[d<"n">(20698, 8187360225941548060L ^ l1)] = new PropertyReference1Impl(
                                       ms.class, b<"r">(24673, 3513917630207161133L ^ l1), b<"r">(6622, 2749351581738601140L ^ l1), 0
                                    );
                                    M = akproperty;
                                    Z = new ms((char)j2, k2);
                                    o = SettingFactory.r(Z, b<"r">(10774, 1953777851977218415L ^ l1), true, null, null, d<"n">(32271, 7265450071200940748L ^ l1), i2, null);
                                    F = SettingFactory.r(Z, b<"r">(18728, 3368487661850581571L ^ l1), true, null, null, d<"n">(2719, 4787909979041936989L ^ l1), i2, null);
                                    S = SettingFactory.r(Z, b<"r">(17698, 7675056483799914066L ^ l1), true, null, null, d<"n">(2719, 4787909979041936989L ^ l1), i2, null);
                                    t = SettingFactory.r(Z, b<"r">(30639, 4209262433195582672L ^ l1), false, null, null, d<"n">(2719, 4787909979041936989L ^ l1), i2, null);
                                    d = SettingFactory.r(Z, b<"r">(15489, 7460086092002111460L ^ l1), true, null, null, d<"n">(2719, 4787909979041936989L ^ l1), i2, null);
                                    y = SettingFactory.r(Z, b<"r">(27451, 1977990563696343126L ^ l1), true, null, null, d<"n">(2719, 4787909979041936989L ^ l1), i2, null);
                                    q = SettingFactory.r(Z, b<"r">(26361, 4835821496683951510L ^ l1), false, null, null, d<"n">(2719, 4787909979041936989L ^ l1), i2, null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 s = "U(h\u00e3-\u001f\u00f0\u00a1{\u008f\u0088\u00daZ^\u00f9h";
                                 kx = "U(h\u00e3-\u001f\u00f0\u00a1{\u008f\u0088\u00daZ^\u00f9h".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = jx++;
                           i3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l2 += c0) < k1) {
                     c0 = s1.charAt(l2);
                     continue label54;
                  }

                  s1 = "\u008cn\u00f6\u00edvT*NR#\u00c5s\u00c0\u009f\u00c1\u008b\u00b8\u00db4?B&+v\u00e41\u00ad\u00ccl\u0099\u00efy\u0010\u0012z\u0017\u0010\u0005\u00a0\u00dfW'\u00db\u000f\u00bat\u00acs0";
                  k1 = "\u008cn\u00f6\u00edvT*NR#\u00c5s\u00c0\u009f\u00c1\u008b\u00b8\u00db4?B&+v\u00e41\u00ad\u00ccl\u0099\u00efy\u0010\u0012z\u0017\u0010\u0005\u00a0\u00dfW'\u00db\u000f\u00bat\u00acs0"
                     .length();
                  c0 = ' ';
                  l2 = -1;
            }

            s2 = s1.substring(++l2, l2 + c0);
            k3 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 24438;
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
            throw new RuntimeException("su/catlean/ms", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = f[ix].getBytes("ISO-8859-1");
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
         throw new RuntimeException("su/catlean/ms" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 28890;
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
            throw new RuntimeException("su/catlean/ms", exception);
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
         throw new RuntimeException("su/catlean/ms" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
