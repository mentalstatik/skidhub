package su.catlean.model;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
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

public final class _d {
   private final int a;
   private final int S;
   @NotNull
   private final List c;
   private boolean G;
   private static String x;
   private static final long b = xf.a(-3074207278388813460L, -5863016047034924884L, MethodHandles.lookup().lookupClass()).a(151944453459058L);
   private static final String[] d;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   public _d(int var1, long var2, int var4, @NotNull List var5, boolean var6) {
      var2 = b ^ var2;
      Intrinsics.checkNotNullParameter(var5, a<"h">(32593, 2228664058389344538L ^ var2));
      super();
      this.a = var1;
      this.S = var4;
      this.c = var5;
      this.G = var6;
   }

   public final int T() {
      return this.a;
   }

   public final int G() {
      return this.S;
   }

   @NotNull
   public final List d() {
      return this.c;
   }

   public final boolean S() {
      return this.G;
   }

   public final void u(boolean var1) {
      this.G = var1;
   }

   public final int Z() {
      return this.a;
   }

   public final int v() {
      return this.S;
   }

   @NotNull
   public final List U() {
      return this.c;
   }

   public final boolean b() {
      return this.G;
   }

   @NotNull
   public final _d S(int var1, int var2, @NotNull List var3, long var4, boolean var6) {
      var4 = b ^ var4;
      long ix = var4 ^ 104176456100686L;
      Intrinsics.checkNotNullParameter(var3, a<"h">(30059, 8941165466551167048L ^ var4));
      return new _d(var1, ix, var2, var3, var6);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = b ^ 67040998307066L;
      boolean flag = this.G;
      List list = this.c;
      int j = this.S;
      int k = this.a;
      return a<"h">(7291, 8237530405670775068L ^ ix)
         + k
         + a<"h">(1158, 4800968508627186149L ^ ix)
         + j
         + a<"h">(30910, 184910156703632862L ^ ix)
         + list
         + a<"h">(1031, 4681688840041820517L ^ ix)
         + flag
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = b ^ 128664705141560L;
      int j = Integer.hashCode(this.a);
      j = j * b<"u">(2356, 2841995105544506093L ^ ix) + Integer.hashCode(this.S);
      j = j * b<"u">(31743, 520922792700803108L ^ ix) + this.c.hashCode();
      return j * b<"u">(31743, 520922792700803108L ^ ix) + Boolean.hashCode(this.G);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_d.txt]
   }

   public static void f(String var0) {
      x = var0;
   }

   public static String H() {
      return x;
   }

   static {
      long l1 = b ^ 70211105327218L;
      xm.a<"m">("j9qvqb", 8123800382890167556L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int j1 = 0;
      String s1 = "nv\u00bdEe\u0019\u00bf\u00d2\u00baXt\u00edJ\u00c3~T \u0003aa\u00b1SS\u00a3\u0091qu\u00df#cb\u00ea,@\u000bu\u001f\u00bd\u00c2\u00e0\u00b5\u00f3\u00ba\u00952\u0089}\u00a8[\u0010\u00b1y\u00bf\u008c\u00e92I\u00f7\u0081\u00c5\u00e2`\u00e4\u00fe\u0098\u008a\u0010\u00ea\u0090\u0092z7\u0086a8\\A\u0086O\b1\u00bf\u00b3";
      int k1 = "nv\u00bdEe\u0019\u00bf\u00d2\u00baXt\u00edJ\u00c3~T \u0003aa\u00b1SS\u00a3\u0091qu\u00df#cb\u00ea,@\u000bu\u001f\u00bd\u00c2\u00e0\u00b5\u00f3\u00ba\u00952\u0089}\u00a8[\u0010\u00b1y\u00bf\u008c\u00e92I\u00f7\u0081\u00c5\u00e2`\u00e4\u00fe\u0098\u008a\u0010\u00ea\u0090\u0092z7\u0086a8\\A\u0086O\b1\u00bf\u00b3"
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
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     d = astring;
                     e = new String[6];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int j = 0;
                     String s = "\u00ef\u00f9V7\u00cey\u0011\u001e\u00bf\u00a5,\u00826\u009b\u0007\u009d";
                     int k = "\u00ef\u00f9V7\u00cey\u0011\u001e\u00bf\u00a5,\u00826\u009b\u0007\u009d".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = j++;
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
                                 if (b0 >= k) {
                                    g = along;
                                    h = new Integer[4];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u008ev\u00f7\u00e7\u007fPMT[\u00dd'\u00b2W\u0015p\u00ae";
                                 k = "\u008ev\u00f7\u00e7\u007fPMT[\u00dd'\u00b2W\u0015p\u00ae".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = j++;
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
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u00a2g%\u00f2\f\u00d0\u0005\u00bf\u00ceL\u00f4\u00f9P!\u001d\u00b8\n3\u00d3MZ\u00dcf?\u0010\u00b5A\u000e\u0006{}\u0090\u00eb\u009a\u00ffD\u0094m\u00b5\u0087\u00cf";
                  k1 = "\u00a2g%\u00f2\f\u00d0\u0005\u00bf\u00ceL\u00f4\u00f9P!\u001d\u00b8\n3\u00d3MZ\u00dcf?\u0010\u00b5A\u000e\u0006{}\u0090\u00eb\u009a\u00ffD\u0094m\u00b5\u0087\u00cf"
                     .length();
                  c0 = 24;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 14776;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])f.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_d", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[ix].getBytes("ISO-8859-1");
         e[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(ix, j);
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
         throw new RuntimeException("su/catlean/_d" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 28866;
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
         long j = g[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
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
            throw new RuntimeException("su/catlean/_d", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(ix, j);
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
         throw new RuntimeException("su/catlean/_d" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
