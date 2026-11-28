package su.catlean.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.renderer.DynamicUniformStorage.DynamicUniform;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class dr implements DynamicUniform {
   private final float N;
   private final float b;
   @NotNull
   private final Color V;
   private final float Z;
   private static final long a = xf.a(7579507854354045094L, 3917338269247754999L, MethodHandles.lookup().lookupClass()).a(257580292537760L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   public dr(float var1, long var2, float var4, @NotNull Color var5, float var6) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var5, a<"e">(14223, 1805100045746364226L ^ var2));
      super();
      this.N = var1;
      this.b = var4;
      this.V = var5;
      this.Z = var6;
   }

   public final float Q() {
      return this.N;
   }

   public final float C() {
      return this.b;
   }

   @NotNull
   public final Color W() {
      return this.V;
   }

   public final float A() {
      return this.Z;
   }

   public void write(@NotNull ByteBuffer var1) {
      long i = a ^ 101517317641405L;
      long j = i ^ 101396661383445L;
      long k = i ^ 9014074921551L;
      long l1 = i ^ 123630057364973L;
      int l = (int)((i ^ 123630057364973L) >>> 48);
      int i1 = (int)((i ^ 123630057364973L) << 16 >>> 48);
      int j1 = (int)(l1 << 32 >>> 32);
      long k1 = i ^ 68336509504623L;
      Intrinsics.checkNotNullParameter(var1, a<"e">(28032, 417791186640344978L ^ i));
      Std140Builder.intoBuffer(var1)
         .putVec2(this.N, this.b)
         .putVec4(sf.q.o(k1, this.V), sf.q.z(this.V, k), sf.q.Y((short)l, (short)i1, j1, this.V), sf.q.g(j, this.V))
         .putFloat(this.Z);
   }

   public final float E() {
      return this.N;
   }

   public final float U() {
      return this.b;
   }

   @NotNull
   public final Color a() {
      return this.V;
   }

   public final float p() {
      return this.Z;
   }

   @NotNull
   public final dr b(float var1, long var2, float var4, @NotNull Color var5, float var6) {
      var2 = a ^ var2;
      long i = var2 ^ 117265089786609L;
      Intrinsics.checkNotNullParameter(var5, a<"e">(32098, 2160937057652217483L ^ var2));
      return new dr(var1, i, var4, var5, var6);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/dr.txt]
   public static dr i(dr var0, float var1, float var2, long var3, Color var5, float var6, int var7, Object var8) {
      var3 = a ^ var3;
      long i = var3 ^ 88188728264806L;
      int[] aint = xm.a<"m">(-3707582754484158975L, var3);

      int j;
      label65: {
         label64: {
            try {
               j = var7 & 1;
               if (aint == null) {
                  break label65;
               }

               if (j == 0) {
                  break label64;
               }
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, -3616692369251615109L, var3);
            }

            var1 = var0.N;
         }

         j = var7 & 2;
      }

      int[] aint1;
      label56: {
         label55: {
            label54: {
               try {
                  aint1 = aint;
                  if (var3 <= 0L) {
                     break label56;
                  }

                  if (aint == null) {
                     break label55;
                  }

                  if (j == 0) {
                     break label54;
                  }
               } catch (NumberFormatException numberformatexception2) {
                  throw xm.a<"m">(numberformatexception2, -3616692369251615109L, var3);
               }

               var2 = var0.b;
            }

            j = var7 & 4;
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -3616692369251615109L, var3);
         }
      }

      label43: {
         label42: {
            try {
               if (aint1 == null) {
                  break label43;
               }

               if (j == 0) {
                  break label42;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -3616692369251615109L, var3);
            }

            var5 = var0.V;
         }

         j = var7 & b<"m">(8490, 5530640075326769619L ^ var3);
      }

      if (j != 0) {
         var6 = var0.Z;
      }

      return var0.b(var1, i, var2, var5, var6);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 45727508072433L;
      float fx = this.Z;
      Color color = this.V;
      float f1 = this.b;
      float f2 = this.N;
      return a<"e">(16320, 8210961634571998875L ^ i)
         + f2
         + a<"e">(22891, 2360634838841864244L ^ i)
         + f1
         + a<"e">(5726, 8947205972503363332L ^ i)
         + color
         + a<"e">(23774, 2167778215040890246L ^ i)
         + fx
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 21646999672543L;
      int j = Float.hashCode(this.N);
      j = j * b<"m">(4258, 81324335536804465L ^ i) + Float.hashCode(this.b);
      j = j * b<"m">(2631, 8387148979181979798L ^ i) + this.V.hashCode();
      return j * b<"m">(2631, 8387148979181979798L ^ i) + Float.hashCode(this.Z);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dr.txt]
   }

   static {
      long i1 = a ^ 78564155941442L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int k1 = 0;
      String s1 = "\u00d7\u00ce\u00da1\u0095\u001f;\u00ff0$>\u00c0\u00eeBd8(\u0014,dt\u00a4\u0089+\u00ec,\u0085\u00ec)\u00d9\u008b\u00c0t\u00a4\u007f\u00ee\u00c4\u0015\u00bf\u0085\u0099\\\u0004\u00d7\u001d\u00c3]\u0082\u008cy\n\u00dec\u00ab\u0004(E\u0010\u0087\u009d\u00d7m.\u00c5\u00de\u00f5K\u00fcg\u0011=\u0088$%\u0010\u0091\u00df)\u00e6\u00b7\u00ce8\u00dd\u0010\u0011\u00af@q\u00b5(\u00c1\u0018yRN\u0086P\u00f97\u0003\u0011\u00f1\u00f7\u009a\u0000)\u00a6\u0001\u00ef\u0095\u00ab\u00fa\u00cdC\u00e7\\";
      int l1 = "\u00d7\u00ce\u00da1\u0095\u001f;\u00ff0$>\u00c0\u00eeBd8(\u0014,dt\u00a4\u0089+\u00ec,\u0085\u00ec)\u00d9\u008b\u00c0t\u00a4\u007f\u00ee\u00c4\u0015\u00bf\u0085\u0099\\\u0004\u00d7\u001d\u00c3]\u0082\u008cy\n\u00dec\u00ab\u0004(E\u0010\u0087\u009d\u00d7m.\u00c5\u00de\u00f5K\u00fcg\u0011=\u0088$%\u0010\u0091\u00df)\u00e6\u00b7\u00ce8\u00dd\u0010\u0011\u00af@q\u00b5(\u00c1\u0018yRN\u0086P\u00f97\u0003\u0011\u00f1\u00f7\u009a\u0000)\u00a6\u0001\u00ef\u0095\u00ab\u00fa\u00cdC\u00e7\\"
         .length();
      char c0 = 16;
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
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     c = astring;
                     d = new String[7];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int j = 0;
                     String s = "`O\u00e6aK\u008aS\u0001K\u008dq\u00f3s\u00c4GT[5\u001c\be\u00c9\u00dcC";
                     int k = "`O\u00e6aK\u008aS\u0001K\u008dq\u00f3s\u00c4GT[5\u001c\be\u00c9\u00dcC".length();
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

                     f = along;
                     g = new Integer[3];
                     return;
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label45;
                  }

                  s1 = "?s\u0086\u00a9\u00e9u\u00eaD\u001d\u000b\u00b1@\u0089\u00fc\u00ad\u00ectt \u00e4\u00ec`\u000eX\u00be\u00e2\u000b\u00e4\u00cc\u00adW(#\u009c\u00f1\u00cc\u009f\u00a2\u00d2\u0095t\u008c\u00e85\u00e6\u00ce\u0001\u0093\u0003\u0091\u000b\u008c1\u0099\u0087\u009b \u0090\u00e7\u0084b;8i\u009eW\u008e\u001co\u0017\u00d5\u0084w\\7\u008e\u0016\f\u00a1\u00824-I\u001bb\u00f7J\u00ba\u009a";
                  l1 = "?s\u0086\u00a9\u00e9u\u00eaD\u001d\u000b\u00b1@\u0089\u00fc\u00ad\u00ectt \u00e4\u00ec`\u000eX\u00be\u00e2\u000b\u00e4\u00cc\u00adW(#\u009c\u00f1\u00cc\u009f\u00a2\u00d2\u0095t\u008c\u00e85\u00e6\u00ce\u0001\u0093\u0003\u0091\u000b\u008c1\u0099\u0087\u009b \u0090\u00e7\u0084b;8i\u009eW\u008e\u001co\u0017\u00d5\u0084w\\7\u008e\u0016\f\u00a1\u00824-I\u001bb\u00f7J\u00ba\u009a"
                     .length();
                  c0 = '8';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            j2 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 8059;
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
            throw new RuntimeException("su/catlean/dr", exception);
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
         throw new RuntimeException("su/catlean/dr" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 9690;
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
            throw new RuntimeException("su/catlean/dr", exception);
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
         throw new RuntimeException("su/catlean/dr" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
