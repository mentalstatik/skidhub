package su.catlean.config;

import java.io.File;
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
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;

public final class c0 implements tb {
   @NotNull
   private final Json D;
   @NotNull
   private final File n;
   public r m;
   private static Module[] W;
   private static final long a = xf.a(-9143682462880834357L, -3556395136825233L, MethodHandles.lookup().lookupClass()).a(94630551129978L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public c0(long var1, @NotNull Json var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"c">(27347, 2448077785398829342L ^ var1));
      super();
      this.D = var3;
      this.n = new File(y7.b(), a<"c">(25372, 8278902998481529047L ^ var1));
   }

   @NotNull
   public final r i(long param1, char param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/c0.txt]
   }

   public final void y(int var1, int var2, byte var3, @NotNull r var4) {
      long i = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ a;
      Intrinsics.checkNotNullParameter(var4, a<"c">(16592, 6780535741316802831L ^ i));
      this.m = var4;
   }

   @Override
   public void b(int var1, char var2, short var3) {
      long i = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      long j1 = i ^ 59080508000370L;
      int j = (int)((i ^ 59080508000370L) >>> 32);
      int k = (int)((i ^ 59080508000370L) << 32 >>> 40);
      int l = (int)(j1 << 56 >>> 56);
      long i1 = i ^ 124026730559558L;

      c0 c0x;
      label29: {
         try {
            c0x = this;
            if (this.n.createNewFile()) {
               r = new r(null, null, null, i1, null, false, b<"x">(12436, 3194529951846737827L ^ i), null);
               break label29;
            }
         } catch (Exception exception1) {
            throw xm.a<"m">(exception1, -6090684826632643343L, i);
         }

         c0 c0x = c0x;

         r rx;
         try {
            c0x = c0x;
            Json json = this.D;
            String s = FilesKt.readText$default(this.n, null, 1, null);
            boolean flag = false;
            json.getSerializersModule();
            rx = json.decodeFromString(r.o.q(), s);
         } catch (Exception exception) {
            c0x = c0x;
            lz.c().warn(a<"c">(29307, 4340837072648784244L ^ i));
            rx = new r(null, null, null, i1, null, false, b<"x">(12677, 6357168601244313267L ^ i), null);
         }

         r = rx;
      }

      r rxx = r;
      c0x.y(j, k, (byte)l, rxx);
   }

   @Override
   public void m(long var1) {
      long i = (var1 ^ 77457996306725L) >>> 16;
      int j = (int)((var1 ^ 77457996306725L) << 48 >>> 48);
      File file1 = this.n;
      Json json = this.D;
      r r = this.i(i, (char)j);
      boolean flag = false;
      json.getSerializersModule();
      FilesKt.writeText$default(file1, json.encodeToString(r.o.q(), r), null, 2, null);
   }

   public static void C(Module[] var0) {
      W = var0;
   }

   public static Module[] C() {
      return W;
   }

   static {
      long l1 = a ^ 989241667093L;
      xm.a<"m">(null, -749888409506346623L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j1 = 0;
      String s1 = "\u008f\u001c\u001e\u00ec.\u0011\u0080\u00a4\u00c9(\u009b\u0096\u0013\u00c5&{\u00d1%\u00c6S\u001c\u001b.X\u008cIr\f\u00cc\u00a2\u00b7\u0098\u00a3\u00fdK3\u00d4\u00f2g\u0088\u0093j\u000f\u00e8Moy9\u001dA\u00dc}\u009cB\u00c7\u00ec\u00e1\u001a\u0088Mt\u00a9\u0019o\u00b0\u009e\u00ed\u0087\u00e8Q\u0092\t0\u00d5L!\u0003\u00a1\u00ba\u00f1\u00c9D\u0094\u00c2\u00a6;\u0011\b\u0010`+\u00021\r\u00b7\u00baaX\u00b3\u008e\u00f5[\u0091\u00d4\u00ba\u0018>\u00fbO\u00b9\u00b5\u00e0\u0004\u00d96P\u00f8M?o8xo\\\u00bc\u0096\u00f8\u00f7\u00f8\u00c0";
      int k1 = "\u008f\u001c\u001e\u00ec.\u0011\u0080\u00a4\u00c9(\u009b\u0096\u0013\u00c5&{\u00d1%\u00c6S\u001c\u001b.X\u008cIr\f\u00cc\u00a2\u00b7\u0098\u00a3\u00fdK3\u00d4\u00f2g\u0088\u0093j\u000f\u00e8Moy9\u001dA\u00dc}\u009cB\u00c7\u00ec\u00e1\u001a\u0088Mt\u00a9\u0019o\u00b0\u009e\u00ed\u0087\u00e8Q\u0092\t0\u00d5L!\u0003\u00a1\u00ba\u00f1\u00c9D\u0094\u00c2\u00a6;\u0011\b\u0010`+\u00021\r\u00b7\u00baaX\u00b3\u008e\u00f5[\u0091\u00d4\u00ba\u0018>\u00fbO\u00b9\u00b5\u00e0\u0004\u00d96P\u00f8M?o8xo\\\u00bc\u0096\u00f8\u00f7\u00f8\u00c0"
         .length();
      char c0 = 'X';
      int i2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int j2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (j2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     c = new String[5];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int j = 0;
                     String s = "\u00f4bB\u00b2\u00b0A\u0088\u00b0\u00ed\u00ed\u00e6xb\u00802^";
                     int k = "\u00f4bB\u00b2\u00b0A\u0088\u00b0\u00ed\u00ed\u00e6xb\u00802^".length();
                     byte b0 = 0;

                     do {
                        j2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j2, b0).getBytes("ISO-8859-1");
                        j2 = j++;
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
                        long k2 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b1 = -1;
                        along[j2] = k2;
                     } while (b0 < k);

                     e = along;
                     f = new Integer[2];
                     return;
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label45;
                  }

                  s1 = "J\u0099\"\u0015'\u00a0\u00fe\u00ec\u00a9\u00a5\u00d4\u00a6\u0017\u00f1\u00b2\u00d7\u0010\u00cc\u00889\u00b9\u00b7B\u0088G\u00fb\u007f\u0094\u00b4\u00d5\u0002\u00bc\u00a6";
                  k1 = "J\u0099\"\u0015'\u00a0\u00fe\u00ec\u00a9\u00a5\u00d4\u00a6\u0017\u00f1\u00b2\u00d7\u0010\u00cc\u00889\u00b9\u00b7B\u0088G\u00fb\u007f\u0094\u00b4\u00d5\u0002\u00bc\u00a6"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            j2 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 4395;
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
            throw new RuntimeException("su/catlean/c0", exception);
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
         throw new RuntimeException("su/catlean/c0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 15635;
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
            throw new RuntimeException("su/catlean/c0", exception);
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
         throw new RuntimeException("su/catlean/c0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
