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
import su.catlean.game.z;
import su.catlean.model.ch;
import su.catlean.net.su;

public final class t_ {
   @NotNull
   private final ed Q;
   @NotNull
   private final ch F;
   @NotNull
   private final ch D;
   @NotNull
   private final z n;
   private float S;
   private float x;
   private float w;
   private float o;
   private static String[] h;
   private static final long a = xf.a(-2005796762530381453L, 6799910354883919741L, MethodHandles.lookup().lookupClass()).a(25184330516068L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final long[] i;
   private static final Long[] j;
   private static final Map k;

   public t_(@NotNull ed var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 102266734654744L;
      long jx = var2 ^ 54386618595719L;
      Intrinsics.checkNotNullParameter(var1, a<"b">(22932, 7690538801024344634L ^ var2));
      super();
      this.Q = var1;
      this.F = new ch(jx, yr.OUT_QUINT, c<"f">(194, 254067740196983498L ^ var2));
      this.D = new ch(jx, yr.OUT_QUINT, c<"f">(17226, 5185794374743232835L ^ var2));
      this.n = new z(a<"b">(2093, 872826180361843585L ^ var2), ix, b<"e">(23131, 3213905802427694655L ^ var2), b<"e">(32101, 9184416670318516483L ^ var2));
      this.w = 116.0F;
      this.o = 13.0F;
   }

   @NotNull
   public final ed F() {
      return this.Q;
   }

   public final float G() {
      return this.S;
   }

   public final void y(float var1) {
      this.S = var1;
   }

   public final float S() {
      return this.x;
   }

   public final void w(float var1) {
      this.x = var1;
   }

   public final float Q() {
      return this.w;
   }

   public final void M(float var1) {
      this.w = var1;
   }

   public final float c() {
      return this.o;
   }

   public final void G(float var1) {
      this.o = var1;
   }

   public final void z(int param1, @NotNull GuiGraphicsExtractor param2, int param3, int param4, float param5, char param6, float param7, int param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t_.txt]
   }

   public final void N(double param1, double param3, long param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t_.txt]
   }

   public static void m(String[] var0) {
      h = var0;
   }

   public static String[] z() {
      return h;
   }

   static {
      long l2 = a ^ 32907854870925L;
      xm.a<"m">(null, 8390271786853969361L, l2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i2 = 1; i2 < 8; i2++) {
         abyte5[i2] = (byte)(l2 << i2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j2 = 0;
      String s2 = "AC{\u0017\u00d8\u007fp\u00fc\u00f6\u0088\u00dd\u00dc(y\"\r \u0005'\u00dd\u00a3\u00ef\u0007\u00a9=*d\u00da5k\u0014\u009e\u0000\u00ae6\u00e6dJ8w8\u00ef3\u00b7\u00deB\u0096\u008f\u008a\u0010]\u0014\u00b744 \u00db:\u00a6+8\u00f8\u00ae\u00c4()";
      int k2 = "AC{\u0017\u00d8\u007fp\u00fc\u00f6\u0088\u00dd\u00dc(y\"\r \u0005'\u00dd\u00a3\u00ef\u0007\u00a9=*d\u00da5k\u0014\u009e\u0000\u00ae6\u00e6dJ8w8\u00ef3\u00b7\u00deB\u0096\u008f\u008a\u0010]\u0014\u00b744 \u00db:\u00a6+8\u00f8\u00ae\u00c4()"
         .length();
      char c0 = 16;
      int i3 = -1;

      label72:
      while (true) {
         String s3 = s2.substring(++i3, i3 + c0);
         int i4 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = a(abyte4).intern();
            switch (i4) {
               case 0:
                  astring[j2++] = s4;
                  if ((i3 += c0) >= k2) {
                     b = astring;
                     c = new String[5];
                     g = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(l2 << i1 * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[5];
                     int j1 = 0;
                     String s1 = "\u00ef\u00de\u00fc\f\u00ac\u00f5\u00e3\u0016Kb\u00f3\u00d8\u00c8\u00f7\u00dai\u008eJ\u00e0\u0088W\u008ak\u00df";
                     int k1 = "\u00ef\u00de\u00fc\f\u00ac\u00f5\u00e3\u0016Kb\u00f3\u00d8\u00c8\u00f7\u00dai\u008eJ\u00e0\u0088W\u008ak\u00df".length();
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
                                    e = along1;
                                    f = new Integer[5];
                                    k = new HashMap(13);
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
                                    String s = "3\u009bK\u00f8U\u00802\u00bdB\u00c5kJ\u00d6(\u0081\u0010";
                                    int kx = "3\u009bK\u00f8U\u00802\u00bdB\u00c5kJ\u00d6(\u0081\u0010".length();
                                    byte b0 = 0;

                                    do {
                                       int j3 = b0;
                                       b0 += 8;
                                       byte[] abyte = s.substring(j3, b0).getBytes("ISO-8859-1");
                                       j3 = jx++;
                                       long l = (abyte[0] & 255L) << 56
                                          | (abyte[1] & 255L) << 48
                                          | (abyte[2] & 255L) << 40
                                          | (abyte[3] & 255L) << 32
                                          | (abyte[4] & 255L) << 24
                                          | (abyte[5] & 255L) << 16
                                          | (abyte[6] & 255L) << 8
                                          | abyte[7] & 255L;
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

                                    i = along;
                                    j = new Long[2];
                                    return;
                                 }
                                 break;
                              default:
                                 along2[i4] = l3;
                                 if (b1 < k1) {
                                    continue label54;
                                 }

                                 s1 = "1\u0088(\u00a31\u009d\u00f3\u001er<VJ>\u0006\u00b6\u00d5";
                                 k1 = "1\u0088(\u00a31\u009d\u00f3\u001er<VJ>\u0006\u00b6\u00d5".length();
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
                  astring[j2++] = s4;
                  if ((i3 += c0) < k2) {
                     c0 = s2.charAt(i3);
                     continue label72;
                  }

                  s2 = "o\u00e7A\u0088\u00b3l\u00efJ\u00c7\u00dbV\u00adS\u00e7\u0003\u00ea\u0001\u00cb\u00c3\u0005q\u00d0\u0098\u00a17\u00d1\u009f\u00ae\u0086\u0093\u00cd>\u0010 F\u0083\u00e5\u00ffft\u00cc\u00c1\"4N\r\u0098N\u0004";
                  k2 = "o\u00e7A\u0088\u00b3l\u00efJ\u00c7\u00dbV\u00adS\u00e7\u0003\u00ea\u0001\u00cb\u00c3\u0005q\u00d0\u0098\u00a17\u00d1\u009f\u00ae\u0086\u0093\u00cd>\u0010 F\u0083\u00e5\u00ffft\u00cc\u00c1\"4N\r\u0098N\u0004"
                     .length();
                  c0 = ' ';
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

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 28401;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/t_", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
         c[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[ix];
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
         throw new RuntimeException("su/catlean/t_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 12602;
      if (f[ix] == null) {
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
         long jx = e[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])g.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/t_", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[ix] = kx;
      }

      return f[ix];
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
         throw new RuntimeException("su/catlean/t_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static long c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 18263;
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
            throw new RuntimeException("su/catlean/t_", exception);
         }

         long kx = (abyte2[0] & 255L) << 56
            | (abyte2[1] & 255L) << 48
            | (abyte2[2] & 255L) << 40
            | (abyte2[3] & 255L) << 32
            | (abyte2[4] & 255L) << 24
            | (abyte2[5] & 255L) << 16
            | (abyte2[6] & 255L) << 8
            | abyte2[7] & 255L;
         j[ix] = kx;
      }

      return j[ix];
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
         throw new RuntimeException("su/catlean/t_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
