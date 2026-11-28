package su.catlean.render;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BindGroupLayout;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.vertex.VertexFormat;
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

public final class hw {
   private static final long a = xf.a(6456020716972400451L, -4955622463690969257L, MethodHandles.lookup().lookupClass()).a(143704599081406L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private static final Builder h(long var0, Builder var2, String var3, UniformType var4) {
      var0 = a ^ var0;
      Builder builder = var2.withBindGroupLayout(BindGroupLayout.builder().withUniform(var3, var4).build());
      Intrinsics.checkNotNullExpressionValue(builder, a<"t">(20944, 2498105028285653461L ^ var0));
      return builder;
   }

   private static final Builder T(long var0, Builder var2, String var3) {
      var0 = a ^ var0;
      Builder builder = var2.withBindGroupLayout(BindGroupLayout.builder().withSampler(var3).build());
      Intrinsics.checkNotNullExpressionValue(builder, a<"t">(32368, 4942601881558662424L ^ var0));
      return builder;
   }

   private static final Builder D(Builder var0, VertexFormat var1, PrimitiveTopology var2, long var3) {
      var3 = a ^ var3;
      Builder builder = var0.withVertexBinding(0, var1).withPrimitiveTopology(var2);
      Intrinsics.checkNotNullExpressionValue(builder, a<"t">(17022, 1514527301989188699L ^ var3));
      return builder;
   }

   public static final Builder B(Builder var0, char var1, String var2, UniformType var3, int var4, short var5) {
      long i = ((long)var1 << 48 | (long)var4 << 32 >>> 16 | (long)var5 << 48 >>> 48) ^ a;
      long j = i ^ 120642357586313L;
      return h(j, var0, var2, var3);
   }

   public static final Builder R(Builder var0, long var1, String var3) {
      var1 = a ^ var1;
      long i = var1 ^ 135106982091376L;
      return T(i, var0, var3);
   }

   public static final Builder s(Builder var0, VertexFormat var1, PrimitiveTopology var2, long var3) {
      var3 = a ^ var3;
      long i = var3 ^ 139632956902955L;
      return D(var0, var1, var2, i);
   }

   static {
      long i = a ^ 88732462287600L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int l = 0;
      String s = "<encrypted string table #1 — raw/blobs/hw/1.txt>";
      int i1 = 635 /* encrypted table #0, raw/blobs/hw/0.txt */;
      char c0 = '0';
      int k = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++k, k + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[l++] = s1;
         if ((k += c0) >= i1) {
            b = astring;
            c = new String[3];
            return;
         }

         c0 = s.charAt(k);
      }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 5289;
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
            throw new RuntimeException("su/catlean/hw", exception);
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
         throw new RuntimeException("su/catlean/hw" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
