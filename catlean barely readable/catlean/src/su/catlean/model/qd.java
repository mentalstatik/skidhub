package su.catlean.model;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class qd {
   private final float e;
   private final float X;
   private final float I;
   @NotNull
   private final Setting g;
   @NotNull
   private final ch E;
   private static final long a = xf.a(-1444804490872597976L, -2719312136397510289L, MethodHandles.lookup().lookupClass()).a(113119548983021L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] f;
   private static final Integer[] h;
   private static final Map i;
   private static final long j;

   public qd(float var1, long var2, float var4, float var5, @NotNull Setting var6, @NotNull ch var7) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var6, a<"z">(27543, 8267967427004455421L ^ var2));
      Intrinsics.checkNotNullParameter(var7, a<"z">(11568, 1165662721634180959L ^ var2));
      super();
      this.e = var1;
      this.X = var4;
      this.I = var5;
      this.g = var6;
      this.E = var7;
   }

   public final float T() {
      return this.e;
   }

   public final float s() {
      return this.X;
   }

   public final float A() {
      return this.I;
   }

   @NotNull
   public final Setting t() {
      return this.g;
   }

   @NotNull
   public final ch d() {
      return this.E;
   }

   public final float z() {
      return this.e;
   }

   public final float g() {
      return this.X;
   }

   public final float y() {
      return this.I;
   }

   @NotNull
   public final Setting u() {
      return this.g;
   }

   @NotNull
   public final ch M() {
      return this.E;
   }

   @NotNull
   public final qd m(float var1, float var2, long var3, float var5, @NotNull Setting var6, @NotNull ch var7) {
      var3 = a ^ var3;
      long ix = var3 ^ 61864466327224L;
      Intrinsics.checkNotNullParameter(var6, a<"z">(21686, 6589838597648095044L ^ var3));
      Intrinsics.checkNotNullParameter(var7, a<"z">(12528, 3387161846065361669L ^ var3));
      return new qd(var1, ix, var2, var5, var6, var7);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 2896399319563L;
      ch ch = this.E;
      Setting hs = this.g;
      float fx = this.I;
      float f1 = this.X;
      float f2 = this.e;
      return a<"z">(531, 250309202783554380L ^ ix)
         + f2
         + a<"z">(18841, 5452826867779141824L ^ ix)
         + f1
         + a<"z">(14481, 6093843443471806914L ^ ix)
         + fx
         + a<"z">(25562, 9028433613661907590L ^ ix)
         + hs
         + a<"z">(25101, 6124767311243029333L ^ ix)
         + ch
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 71693009007985L;
      int jx = Float.hashCode(this.e);
      jx = jx * b<"x">(30722, 3907805983140143729L ^ ix) + Float.hashCode(this.X);
      jx = jx * b<"x">(14483, 8978325108831134433L ^ ix) + Float.hashCode(this.I);
      jx = jx * b<"x">(14483, 8978325108831134433L ^ ix) + this.g.hashCode();
      return jx * b<"x">(14483, 8978325108831134433L ^ ix) + this.E.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/qd.txt]
   }

   static {
      long k1 = a ^ 139732359897010L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k1 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int i2 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/qd/1.txt>";
      int j2 = 683 /* encrypted table #0, raw/blobs/qd/0.txt */;
      char c0 = 16;
      int k2 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int k3 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte3).intern();
            switch (k3) {
               case 0:
                  astring[i2++] = s3;
                  if ((k2 += c0) >= j2) {
                     b = astring;
                     c = new String[9];
                     i = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int k = 1; k < 8; k++) {
                        abyte4[k] = (byte)(k1 << k * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int l = 0;
                     String s = "#\u00d0\u00c6^\u00ca\u0017\u00ae\u0010\u00a4@\u00dc!\\\u0082+\u00ebp\u00f2U\u000f\u00db\u0085\u00a1\u0015";
                     int i1 = "#\u00d0\u00c6^\u00ca\u0017\u00ae\u0010\u00a4@\u00dc!\\\u0082+\u00ebp\u00f2U\u000f\u00db\u0085\u00a1\u0015".length();
                     byte b0 = 0;

                     label46:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = l++;
                        long l2 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long j1 = l2;
                           byte[] abyte2 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(j1 >>> 56),
                                 (byte)(j1 >>> 48),
                                 (byte)(j1 >>> 40),
                                 (byte)(j1 >>> 32),
                                 (byte)(j1 >>> 24),
                                 (byte)(j1 >>> 16),
                                 (byte)(j1 >>> 8),
                                 (byte)j1
                              }
                           );
                           long j3 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along1[k3] = j3;
                                 if (b0 >= i1) {
                                    f = along;
                                    h = new Integer[5];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte4[ix] = (byte)(k1 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long jx = -7910016298751273760L;
                                    byte[] abyte = cipher.doFinal(
                                       new byte[]{
                                          (byte)(jx >>> 56),
                                          (byte)(jx >>> 48),
                                          (byte)(jx >>> 40),
                                          (byte)(jx >>> 32),
                                          (byte)(jx >>> 24),
                                          (byte)(jx >>> 16),
                                          (byte)(jx >>> 8),
                                          (byte)jx
                                       }
                                    );
                                    long i3 = (abyte[0] & 255L) << 56
                                       | (abyte[1] & 255L) << 48
                                       | (abyte[2] & 255L) << 40
                                       | (abyte[3] & 255L) << 32
                                       | (abyte[4] & 255L) << 24
                                       | (abyte[5] & 255L) << 16
                                       | (abyte[6] & 255L) << 8
                                       | abyte[7] & 255L;
                                    byte b2 = -1;
                                    j = i3;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < i1) {
                                    continue label46;
                                 }

                                 s = "\u00eb\u0005\u00ee\u0014\u0004\u0087h\u00b5\u00a3aH\u00f9m\u00a36[";
                                 i1 = "\u00eb\u0005\u00ee\u0014\u0004\u0087h\u00b5\u00a3aH\u00f9m\u00a36[".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte1 = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = l++;
                           l2 = (abyte1[0] & 255L) << 56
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

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[i2++] = s3;
                  if ((k2 += c0) < j2) {
                     c0 = s1.charAt(k2);
                     continue label64;
                  }

                  s1 = "fJ<\u00b5\u00a3\u00d3w\u00a0\u00b4\u00cb?>\u00b8\u008b\u00af\u00bbz\u00b3!VT\u00c2\u00c8\u001e\u009a\u001a\u0007\u007f\u00a5\u0096\u00afH\u0010M\b\u00ab\u00d8\u0006\u0016\u0007\u0001\u00e4\u000b\u00b4*\u0000\u00f9:R";
                  j2 = "fJ<\u00b5\u00a3\u00d3w\u00a0\u00b4\u00cb?>\u00b8\u008b\u00af\u00bbz\u00b3!VT\u00c2\u00c8\u001e\u009a\u001a\u0007\u007f\u00a5\u0096\u00afH\u0010M\b\u00ab\u00d8\u0006\u0016\u0007\u0001\u00e4\u000b\u00b4*\u0000\u00f9:R"
                     .length();
                  c0 = ' ';
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            k3 = 0;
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

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < jx - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 23670;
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
            throw new RuntimeException("su/catlean/qd", exception);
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
         throw new RuntimeException("su/catlean/qd" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 30759;
      if (h[ix] == null) {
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
         long jx = f[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])i.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/qd", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/qd" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
