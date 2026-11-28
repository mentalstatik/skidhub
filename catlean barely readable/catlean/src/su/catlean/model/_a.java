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

public final class _a {
   @NotNull
   private final String V;
   @NotNull
   private final ch o;
   private boolean t;
   private static final long a = xf.a(4343835838197181299L, 3153795648940647331L, MethodHandles.lookup().lookupClass()).a(81655923336724L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final long h;

   public _a(@NotNull String var1, @NotNull ch var2, long var3, boolean var5) {
      var3 = a ^ var3;
      Intrinsics.checkNotNullParameter(var1, a<"x">(10326, 914044455402887298L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"x">(23791, 8327037800085728316L ^ var3));
      super();
      this.V = var1;
      this.o = var2;
      this.t = var5;
   }

   @NotNull
   public final String f() {
      return this.V;
   }

   @NotNull
   public final ch g() {
      return this.o;
   }

   public final boolean d() {
      return this.t;
   }

   public final void D(boolean var1) {
      this.t = var1;
   }

   @NotNull
   public final String F() {
      return this.V;
   }

   @NotNull
   public final ch y() {
      return this.o;
   }

   public final boolean l() {
      return this.t;
   }

   @NotNull
   public final _a y(int var1, @NotNull String var2, @NotNull ch var3, boolean var4, int var5, char var6) {
      long i = ((long)var1 << 32 | (long)var5 << 48 >>> 32 | (long)var6 << 48 >>> 48) ^ a;
      long j = i ^ 118069491860473L;
      Intrinsics.checkNotNullParameter(var2, a<"x">(7394, 5168382815086787853L ^ i));
      Intrinsics.checkNotNullParameter(var3, a<"x">(14395, 7105223125485590993L ^ i));
      return new _a(var2, var3, j, var4);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 32193326355128L;
      boolean flag = this.t;
      ch ch = this.o;
      String s = this.V;
      return a<"x">(20402, 5908322385992664008L ^ i) + s + a<"x">(21794, 3032087117374904668L ^ i) + ch + a<"x">(18998, 8312141716319585869L ^ i) + flag + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 26719467247744L;
      int j = this.V.hashCode();
      j = j * b<"c">(8501, 7169458480310217414L ^ i) + this.o.hashCode();
      return j * b<"c">(28384, 3044298959275631890L ^ i) + Boolean.hashCode(this.t);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_a.txt]
   }

   static {
      long k1 = a ^ 23376284275746L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k1 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int i2 = 0;
      String s1 = "T\u0013\u000bao$x;\u00c0<\u00c8\u00d5\u00a7\u009a\u00e1U1\u008b\u00e6\u0094\u008c\u008f\u00beM\u00b2\u00a7w\u00bbX\u0093\u008d\u00fc \u00ccS\u00d5:^\u001e/\u00e0\u00e1\u00b2Fb\u00c2:mg\u00e1\u0003\u00fa1\u008a\u00df\u00a5\u00ae8\u00f6\n\u00dd!-\u008dF\u0010I\u00bf+0\u00dd\u0092%>\u0019\u0086\u0001\u00adH\u00dc\u00b2^\u0010?\u00d0\u00b1)\u0002+]\u00cc\u0086\u00d8r\bbq\u009d\u00b9 qr\u00be\u00f3\u0001\u0085\u00df>\u00a4n\u00fd\u00df\u007f\u0001\u0089\u00da\u0012\u00fe\u00fe\u00b4\u00b7\n\u00b7\u0010\u009a\u00cfL?g_\u00f5}";
      int j2 = "T\u0013\u000bao$x;\u00c0<\u00c8\u00d5\u00a7\u009a\u00e1U1\u008b\u00e6\u0094\u008c\u008f\u00beM\u00b2\u00a7w\u00bbX\u0093\u008d\u00fc \u00ccS\u00d5:^\u001e/\u00e0\u00e1\u00b2Fb\u00c2:mg\u00e1\u0003\u00fa1\u008a\u00df\u00a5\u00ae8\u00f6\n\u00dd!-\u008dF\u0010I\u00bf+0\u00dd\u0092%>\u0019\u0086\u0001\u00adH\u00dc\u00b2^\u0010?\u00d0\u00b1)\u0002+]\u00cc\u0086\u00d8r\bbq\u009d\u00b9 qr\u00be\u00f3\u0001\u0085\u00df>\u00a4n\u00fd\u00df\u007f\u0001\u0089\u00da\u0012\u00fe\u00fe\u00b4\u00b7\n\u00b7\u0010\u009a\u00cfL?g_\u00f5}"
         .length();
      char c0 = ' ';
      int k2 = -1;

      label56:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int i3 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte3).intern();
            switch (i3) {
               case 0:
                  astring[i2++] = s3;
                  if ((k2 += c0) >= j2) {
                     b = astring;
                     c = new String[7];
                     g = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int k = 1; k < 8; k++) {
                        abyte4[k] = (byte)(k1 << k * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int l = 0;
                     String s = "\u009c6>\u0002\b\u00e5\u0014\u0080=\\\u0096\u001c\u00c3\u0096\u00c7\u0086";
                     int i1 = "\u009c6>\u0002\b\u00e5\u0014\u0080=\\\u0096\u001c\u00c3\u0096\u00c7\u0086".length();
                     byte b0 = 0;

                     do {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(i3, b0).getBytes("ISO-8859-1");
                        i3 = l++;
                        long j1 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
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
                        byte b2 = -1;
                        along[i3] = j3;
                     } while (b0 < i1);

                     e = along;
                     f = new Integer[2];
                     Cipher cipher;
                     cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte4[i] = (byte)(k1 << i * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long j = -8776931592219920713L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long l2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     byte b1 = -1;
                     h = l2;
                     return;
                  }

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[i2++] = s3;
                  if ((k2 += c0) < j2) {
                     c0 = s1.charAt(k2);
                     continue label56;
                  }

                  s1 = "\u001d\u00f2\u00f4x\b`\u00f4\u00ef\u008b\u00f2\r^\u001c,oe\u0084C5\u00a3\u00c2\u0088Y\u00b0 \u0089\u0012;\u00a6\u00c2NO\u00fb_\u008f\u00b42\u008c!\u000f&\u000b\u00f9\u009eGB\u0010*\u00eb_#e\u0011\u00e5\u00f8\u001e\u008c";
                  j2 = "\u001d\u00f2\u00f4x\b`\u00f4\u00ef\u008b\u00f2\r^\u001c,oe\u0084C5\u00a3\u00c2\u0088Y\u00b0 \u0089\u0012;\u00a6\u00c2NO\u00fb_\u008f\u00b42\u008c!\u000f&\u000b\u00f9\u009eGB\u0010*\u00eb_#e\u0011\u00e5\u00f8\u001e\u008c"
                     .length();
                  c0 = 24;
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            i3 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 19457;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_a", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         c[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(i, j);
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
         throw new RuntimeException("su/catlean/_a" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 432;
      if (f[i] == null) {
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
         long j = e[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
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
            throw new RuntimeException("su/catlean/_a", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = k;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(i, j);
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
         throw new RuntimeException("su/catlean/_a" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
