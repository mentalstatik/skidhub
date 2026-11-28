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
import kotlin.reflect.KMutableProperty0;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2fStack;

public final class n6 {
   @NotNull
   private KMutableProperty0 Z;
   private float u;
   private float M;
   private final int i;
   private boolean j;
   @NotNull
   private String k;
   private static final long a = xf.a(-2838017904078327225L, 1253548039500272910L, MethodHandles.lookup().lookupClass()).a(143700260925844L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public n6(@NotNull KMutableProperty0 var1, float var2, float var3, int var4, long var5) {
      var5 = a ^ var5;
      Intrinsics.checkNotNullParameter(var1, a<"w">(29293, 1353805889918585318L ^ var5));
      super();
      this.Z = var1;
      this.u = var2;
      this.M = var3;
      this.i = var4;
      this.k = "-";
   }

   @NotNull
   public final KMutableProperty0 o() {
      return this.Z;
   }

   public final void s(@NotNull KMutableProperty0 var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"w">(14254, 2361360516619173254L ^ var2));
      this.Z = var1;
   }

   public final float M() {
      return this.u;
   }

   public final void m(float var1) {
      this.u = var1;
   }

   public final float O() {
      return this.M;
   }

   public final void c(float var1) {
      this.M = var1;
   }

   public final int u() {
      return this.i;
   }

   public final void e(long param1, @Nullable Matrix3x2fStack param3, @NotNull GuiGraphicsExtractor param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n6.txt]
   }

   public final void j(int param1, short param2, int param3, int param4, char param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n6.txt]
   }

   public final void V(char param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n6.txt]
   }

   public final void B(int param1, int param2, byte param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n6.txt]
   }

   public final void j(double param1, char param3, short param4, int param5, double param6, double param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/n6.txt]
   }

   static {
      long i1 = a ^ 110443594005481L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int k1 = 0;
      String s1 = "\u0015\u00a5\u00b2\u0080\u00c3\u00c7\u00b7C\u00ef\u00c2\u00fe\u00af\u0002\u008a\u00f7\u007f\u0010+gn\u001f\u00a6\u0097\u0094%\u0090\u00cf\u008f\u00d6Pf\u00e4\u00c6 \u00fc\u001c \u00c8\u00bc#\u00c2\u00ea:\u00a71@\u000f\u001c4\u0089\u0000U*\u0092x\u00b4\u00e1\u0089\u0084\u00c6}#\u00e3T9y\u0010A\u0003\u0005\u00d4e}Oy\u0091\u00d9\u00c7\u00e2\u00f9\u0097}\u009b";
      int l1 = "\u0015\u00a5\u00b2\u0080\u00c3\u00c7\u00b7C\u00ef\u00c2\u00fe\u00af\u0002\u008a\u00f7\u007f\u0010+gn\u001f\u00a6\u0097\u0094%\u0090\u00cf\u008f\u00d6Pf\u00e4\u00c6 \u00fc\u001c \u00c8\u00bc#\u00c2\u00ea:\u00a71@\u000f\u001c4\u0089\u0000U*\u0092x\u00b4\u00e1\u0089\u0084\u00c6}#\u00e3T9y\u0010A\u0003\u0005\u00d4e}Oy\u0091\u00d9\u00c7\u00e2\u00f9\u0097}\u009b"
         .length();
      char c0 = 16;
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     b = astring;
                     c = new String[6];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(i1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int jx = 0;
                     String s = "\u00e6e\u00bbio\u00a2\u0097\u0013\u000b\u00ebj\u00b3m\u0093\u008f\u00cd";
                     int kx = "\u00e6e\u00bbio\u00a2\u0097\u0013\u000b\u00ebj\u00b3m\u0093\u008f\u00cd".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = jx++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j2;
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
                           long k2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= kx) {
                                    e = along;
                                    f = new Integer[4];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 s = "\u0005}\u0088\u0092HM3\u00a0\u00ea.V\u0098\u00e7\u00a8\u0004F";
                                 kx = "\u0005}\u0088\u0092HM3\u00a0\u00ea.V\u0098\u00e7\u00a8\u0004F".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = jx++;
                           j2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "0\u000e'\u0016\u00fd\u0003x\u008clz^\tm\u00f2CtM\u0080\u00ed\u00e7\u0094\u009b\u00f6\u00e4\u00107\u0097\u009cJ\u00c5 \u00cd\u008eg\u0089x+u\u00cbj\u00d1";
                  l1 = "0\u000e'\u0016\u00fd\u0003x\u008clz^\tm\u00f2CtM\u0080\u00ed\u00e7\u0094\u009b\u00f6\u00e4\u00107\u0097\u009cJ\u00c5 \u00cd\u008eg\u0089x+u\u00cbj\u00d1"
                     .length();
                  c0 = 24;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 4404;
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
            throw new RuntimeException("su/catlean/n6", exception);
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
         throw new RuntimeException("su/catlean/n6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 29125;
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
            throw new RuntimeException("su/catlean/n6", exception);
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
         throw new RuntimeException("su/catlean/n6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
