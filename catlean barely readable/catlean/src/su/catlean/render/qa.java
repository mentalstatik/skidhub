package su.catlean.render;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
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
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.phys.Vec2;
import org.jetbrains.annotations.NotNull;

public final class qa {
   @NotNull
   public static final qa c;
   private static long J;
   @NotNull
   private static final GpuTextureView[] x;
   @NotNull
   private static Vec2 m;
   private static final long a = xf.a(-4262015539340841079L, -3635495285076765723L, MethodHandles.lookup().lookupClass()).a(208338848979479L);
   private static final String[] b;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   private qa() {
   }

   @NotNull
   public final GpuTextureView y() {
      return x[0];
   }

   private final GpuTextureView j(short var1, int var2, short var3, int var4) {
      long i = ((long)var1 << 48 | (long)var3 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ a;
      long j = i ^ 102234722661647L;
      double d0 = 1 / Math.pow(2.0, var2);
      int k = (int)(lz.B(j).getWindow().getWidth() * d0);
      int l = (int)(lz.B(j).getWindow().getHeight() * d0);
      GpuTextureView gputextureview = RenderSystem.getDevice()
         .createTextureView(
            RenderSystem.getDevice()
               .createTexture(a<"v">(6428, 3919937711368073242L ^ i) + var2, b<"z">(30937, 2745589263190957068L ^ i), GpuFormat.RGBA8_UNORM, k, l, 1, 1)
         );
      Intrinsics.checkNotNullExpressionValue(gputextureview, a<"v">(11503, 7899309921375143403L ^ i));
      return gputextureview;
   }

   public final void T(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/qa.txt]
   }

   private final void g(long var1, GpuTextureView var3, GpuTextureView var4, RenderPipeline var5) {
      var1 = a ^ var1;
      long i = var1 ^ 18210632336896L;
      long j = var1 ^ 65824864028966L;
      long k = var1 ^ 90989503726429L;
      wg.H(
         new wg(null, 0, false, b<"z">(296, 3983371125243767075L ^ var1), k, null).v(j),
         var5,
         var3,
         null,
         h7.k.d().writeUniform(new cd(0.5F / var3.getWidth(0), 0.5F / var3.getHeight(0), 5.0F)),
         null,
         null,
         MapsKt.mapOf(TuplesKt.to(a<"v">(31065, 5432937827478477959L ^ var1), var4)),
         null,
         b<"z">(1404, 4083761964455456117L ^ var1),
         null,
         i
      );
   }

   private final int h(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/qa.txt]
   }

   static {
      long i2 = a ^ 60718580689457L;
      long i4 = i2 ^ 129297997368082L;
      int j2 = (int)((i2 ^ 129297997368082L) >>> 48);
      int k2 = (int)((i2 ^ 129297997368082L) << 16 >>> 48);
      int l2 = (int)(i4 << 32 >>> 32);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(i2 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int k1 = 0;
      String s1 = "k\u0004\u00e6_\u008b\u0094\u0084\u00b3~\u00c0\u00e5\u0015;\u00cd\u001c\u009e\u00dfL\u00d4(\u008f\u0089\u00d9|\u00bb\u0002}\u00bf\u00f3\u00c7a\u00d6t\u00db\u00c8\b\u0081\u00ed#c\u0018\u00f7\u00c4;(\u00a6Q\u00cc\u00f3\u0086\u0093\r\u00b3d\u00a4\u00a51$Q\u00c6ky\u00bd+~(\u00a7d\u00c7\u00ca\u00ba\u0087\u00d3t\u00f8^\u00cf=\u001c5\u009c\u0011\u00ddJ\u00a2\u00ea\u00ber\r\u00ee\u00c1\u00db\u0017\u0084\u00bf\u00ad\u0005D\u00ea\u0015(\u00c5O\u00b5\u00fcT";
      int l1 = "k\u0004\u00e6_\u008b\u0094\u0084\u00b3~\u00c0\u00e5\u0015;\u00cd\u001c\u009e\u00dfL\u00d4(\u008f\u0089\u00d9|\u00bb\u0002}\u00bf\u00f3\u00c7a\u00d6t\u00db\u00c8\b\u0081\u00ed#c\u0018\u00f7\u00c4;(\u00a6Q\u00cc\u00f3\u0086\u0093\r\u00b3d\u00a4\u00a51$Q\u00c6ky\u00bd+~(\u00a7d\u00c7\u00ca\u00ba\u0087\u00d3t\u00f8^\u00cf=\u001c5\u009c\u0011\u00ddJ\u00a2\u00ea\u00ber\r\u00ee\u00c1\u00db\u0017\u0084\u00bf\u00ad\u0005D\u00ea\u0015(\u00c5O\u00b5\u00fcT"
         .length();
      char c0 = '(';
      int j1 = -1;

      while (true) {
         byte[] abyte2 = cipher1.doFinal(s1.substring(++j1, j1 + c0).getBytes("ISO-8859-1"));
         String s2 = a(abyte2).intern();
         byte b1 = -1;
         astring[k1++] = s2;
         if ((j1 += c0) >= l1) {
            b = astring;
            d = new String[3];
            h = new HashMap(13);
            Cipher cipher;
            cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte3 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int i = 1; i < 8; i++) {
               abyte3[i] = (byte)(i2 << i * 8 >>> 56);
            }

            cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
            long[] along = new long[6];
            int j = 0;
            String s = "\u00f8\u0082\u0001uh\u00ec\u00cc\u00140\u00d3!\u00e1\u00c4\n\u00bb%nQ\u00b0\u00a47\u00b9O1\u00b8K]/\u0005\u00cf\u00e9x";
            int k = "\u00f8\u0082\u0001uh\u00ec\u00cc\u00140\u00d3!\u00e1\u00c4\n\u00bb%nQ\u00b0\u00a47\u00b9O1\u00b8K]/\u0005\u00cf\u00e9x".length();
            byte b0 = 0;

            label42:
            while (true) {
               byte b2 = b0;
               b0 += 8;
               byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
               long[] along1 = along;
               int j3 = j++;
               long k3 = (abyte[0] & 255L) << 56
                  | (abyte[1] & 255L) << 48
                  | (abyte[2] & 255L) << 40
                  | (abyte[3] & 255L) << 32
                  | (abyte[4] & 255L) << 24
                  | (abyte[5] & 255L) << 16
                  | (abyte[6] & 255L) << 8
                  | abyte[7] & 255L;
               byte b4 = -1;

               while (true) {
                  long l = k3;
                  byte[] abyte1 = cipher.doFinal(
                     new byte[]{
                        (byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l
                     }
                  );
                  long l3 = (abyte1[0] & 255L) << 56
                     | (abyte1[1] & 255L) << 48
                     | (abyte1[2] & 255L) << 40
                     | (abyte1[3] & 255L) << 32
                     | (abyte1[4] & 255L) << 24
                     | (abyte1[5] & 255L) << 16
                     | (abyte1[6] & 255L) << 8
                     | abyte1[7] & 255L;
                  switch (b4) {
                     case 0:
                        along1[j3] = l3;
                        if (b0 >= k) {
                           f = along;
                           g = new Integer[6];
                           c = new qa();
                           int i3 = 0;

                           GpuTextureView[] agputextureview;
                           for (agputextureview = new GpuTextureView[b<"z">(11864, 4106440621406779301L ^ i2)];
                              i3 < b<"z">(17378, 914739909516958237L ^ i2);
                              i3++
                           ) {
                              agputextureview[i3] = c.j((short)j2, i3, (short)k2, l2);
                           }

                           x = agputextureview;
                           m = new Vec2(0.0F, 0.0F);
                           return;
                        }
                        break;
                     default:
                        along1[j3] = l3;
                        if (b0 < k) {
                           continue label42;
                        }

                        s = "#\u00a73\u00c4\u0013\u00daV$pb&\u00aa\u00c0\u0019\u00e8$";
                        k = "#\u00a73\u00c4\u0013\u00daV$pb&\u00aa\u00c0\u0019\u00e8$".length();
                        b0 = 0;
                  }

                  byte b3 = b0;
                  b0 += 8;
                  abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                  along1 = along;
                  j3 = j++;
                  k3 = (abyte[0] & 255L) << 56
                     | (abyte[1] & 255L) << 48
                     | (abyte[2] & 255L) << 40
                     | (abyte[3] & 255L) << 32
                     | (abyte[4] & 255L) << 24
                     | (abyte[5] & 255L) << 16
                     | (abyte[6] & 255L) << 8
                     | abyte[7] & 255L;
                  b4 = 0;
               }
            }
         }

         c0 = s1.charAt(j1);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 2087;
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
            throw new RuntimeException("su/catlean/qa", exception);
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
         throw new RuntimeException("su/catlean/qa" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 1523;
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
            throw new RuntimeException("su/catlean/qa", exception);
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
         throw new RuntimeException("su/catlean/qa" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
