package su.catlean.render;

import com.mojang.blaze3d.platform.NativeImage;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

public final class g4 {
   @NotNull
   public static final g4 N;
   @NotNull
   private static final ConcurrentHashMap t;
   @NotNull
   private static final ConcurrentHashMap b;
   @NotNull
   private static final Identifier J;
   private static int M;
   private static final long a = xf.a(4605875082360242371L, 8844212969990379748L, MethodHandles.lookup().lookupClass()).a(26141461907025L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   private g4() {
   }

   @NotNull
   public final Identifier Z(@NotNull String var1, long var2) {
      var2 = a ^ var2;
      boolean flag2 = xm.a<"m">(5550152692857571505L, var2);
      Intrinsics.checkNotNullParameter(var1, a<"t">(4547, 4551459998468402560L ^ var2));
      boolean flag = flag2;

      label22: {
         Object object2;
         label21: {
            try {
               object1 = (Identifier)t.get(var1);
               object2 = object1;
               if (!flag) {
                  break label21;
               }

               if (object1 != null) {
                  break label22;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 5573782322835508230L, var2);
            }

            object1 = b.computeIfAbsent(var1, g4::b);
            object2 = object1;
         }

         Intrinsics.checkNotNullExpressionValue(object2, a<"t">(1428, 4953305014516447699L ^ var2));
         CompletableFuture completablefuture = (CompletableFuture)object1;
         return J;
      }

      Object object = object1;
      boolean flag1 = false;
      return (Identifier)object;
   }

   @NotNull
   public final BufferedImage e(@NotNull BufferedImage var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"t">(11414, 2398950442767020913L ^ var2));
      int i = var1.getWidth();
      int j = var1.getHeight();
      int k = Math.min(i, j);
      int l = (i - k) / 2;
      int i1 = (j - k) / 2;
      BufferedImage bufferedimage = var1.getSubimage(l, i1, k, k);
      Intrinsics.checkNotNullExpressionValue(bufferedimage, a<"t">(11209, 1432647920378213412L ^ var2));
      return bufferedimage;
   }

   @NotNull
   public final NativeImage G(@NotNull NativeImage param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/g4.txt]
   }

   private static final String x(int var0) {
      long i = a ^ 7683329498294L;
      return a<"t">(13623, 5211041899657416878L ^ i) + var0;
   }

   private static final void d(Identifier var0, NativeImage var1, String var2, CompletableFuture var3, int var4) {
      long i = a ^ 89084472052364L;
      long j = i ^ 70864400979894L;
      lz.B(j).getTextureManager().register(var0, (AbstractTexture)(new DynamicTexture(g4::x, var1)));
      t.put(var2, var0);
      var3.complete(var0);
      b.remove(var2);
   }

   private static final void l(String var0, CompletableFuture var1) {
      long i = a ^ 45747080130132L;
      long j = i ^ 62593465627502L;
      long k = i ^ 21223069080205L;

      try {
         Identifier identifier = q4.Q(a<"t">(23893, 5790834936842111530L ^ i) + (int)(Random.Default.nextFloat() * b<"m">(5677, 3905989415039682371L ^ i)), k);
         InputStream inputstream = URI.create(var0).toURL().openStream();
         NativeImage nativeimage1 = NativeImage.read(inputstream);
         Intrinsics.checkNotNullExpressionValue(nativeimage1, a<"t">(17400, 3554613869822170253L ^ i));
         NativeImage nativeimage = nativeimage1;
         M++;
         int l = M;
         lz.B(j).execute(g4::d);
      } catch (Exception exception) {
         var1.complete(J);
         b.remove(var0);
      }
   }

   private static final CompletableFuture J(String var0, String var1) {
      long i = a ^ 35930894670133L;
      Intrinsics.checkNotNullParameter(var1, a<"t">(15477, 2508233162268269677L ^ i));
      CompletableFuture completablefuture = new CompletableFuture();
      boolean flag = false;
      new Thread(g4::l).start();
      return completablefuture;
   }

   private static final CompletableFuture b(Function1 var0, Object var1) {
      return (CompletableFuture)var0.invoke(var1);
   }

   static {
      long l1 = a ^ 20562700605208L;
      long j3 = l1 ^ 115216714864063L;
      int i2 = (int)((l1 ^ 115216714864063L) >>> 56);
      int j2 = (int)((l1 ^ 115216714864063L) << 8 >>> 32);
      int k2 = (int)(j3 << 40 >>> 40);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[11];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/g4/1.txt>";
      int k1 = 1139 /* encrypted table #0, raw/blobs/g4/0.txt */;
      char c0 = '(';
      int l2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++l2, l2 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((l2 += c0) >= k1) {
                     c = astring;
                     d = new String[11];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int j = 0;
                     String s = "\u0001\u00c2\u00c5\u00b1h\u0096<\u001b\u0090\u00b0N\u00a0\u0002\u0007\u00f0>_*L\u0099\u00c7\u0093\u000ez";
                     int k = "\u0001\u00c2\u00c5\u00b1h\u0096<\u001b\u0090\u00b0N\u00a0\u0002\u0007\u00f0>_*L\u0099\u00c7\u0093\u000ez".length();
                     byte b0 = 0;

                     do {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        int i3 = j++;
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
                        long k3 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;
                        along[i3] = k3;
                     } while (b0 < k);

                     f = along;
                     g = new Integer[3];
                     N = new g4();
                     t = new ConcurrentHashMap();
                     b = new ConcurrentHashMap();
                     J = q4.f(a<"t">(17582, 2833825258886965908L ^ l1), (byte)i2, j2, k2, a<"t">(30325, 2055768680251922499L ^ l1));
                     return;
                  }

                  c0 = s1.charAt(l2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l2 += c0) < k1) {
                     c0 = s1.charAt(l2);
                     continue label45;
                  }

                  s1 = "yC:\u00a1q\u00bd\u00a5&\r\u00a3[i\u0005T\u00c9\u0083\u00db\u00ab\\\u00cc\u001a\u00e3\u00af\u00fdF\u007fmu\u00aea\u00f4\u00b0\u0010\u00b9\u0013G-Gu\u0091Nb\u0082\u00d6n\u001f\u0083\u00e8d";
                  k1 = "yC:\u00a1q\u00bd\u00a5&\r\u00a3[i\u0005T\u00c9\u0083\u00db\u00ab\\\u00cc\u001a\u00e3\u00af\u00fdF\u007fmu\u00aea\u00f4\u00b0\u0010\u00b9\u0013G-Gu\u0091Nb\u0082\u00d6n\u001f\u0083\u00e8d"
                     .length();
                  c0 = ' ';
                  l2 = -1;
            }

            s2 = s1.substring(++l2, l2 + c0);
            b1 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 12350;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/g4", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
         d[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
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
         throw new RuntimeException("su/catlean/g4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 30253;
      if (g[i] == null) {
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
         long j = f[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])h.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/g4", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = k;
      }

      return g[i];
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
         throw new RuntimeException("su/catlean/g4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
