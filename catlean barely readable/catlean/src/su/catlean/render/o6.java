package su.catlean.render;

import com.mojang.blaze3d.buffers.Std140Builder;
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
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public final class o6 implements DynamicUniform {
   @NotNull
   private final Matrix4f s;
   @NotNull
   private final Matrix4f f;
   private static final long a = xf.a(7288971732367138149L, 1886373345843038949L, MethodHandles.lookup().lookupClass()).a(171250565318957L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public o6(@NotNull Matrix4f var1, long var2, @NotNull Matrix4f var4) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"s">(23377, 1549965208012261881L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"s">(23525, 2472191612690008398L ^ var2));
      super();
      this.s = var1;
      this.f = var4;
   }

   public void write(@NotNull ByteBuffer var1) {
      long i = a ^ 57582049046524L;
      Intrinsics.checkNotNullParameter(var1, a<"s">(7172, 7427037131669558908L ^ i));
      Std140Builder std140builder1 = Std140Builder.intoBuffer(var1);
      Intrinsics.checkNotNullExpressionValue(std140builder1, a<"s">(524, 236807013770479735L ^ i));
      Std140Builder std140builder = std140builder1;
      std140builder.putMat4f((Matrix4fc)this.s);
      std140builder.putMat4f((Matrix4fc)this.f);
   }

   static {
      long i = a ^ 41422810315654L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int k = 0;
      String sx = "\u00f4\u0000h\u0096)y\u00f7\u009c=\u0081\bk\u008cL-\u00a5\u0010\u00e1B\u00ffb\u00c3`W\u00f4\u00fb1\u0005\u0095\u00b8\u0088_\u00ea";
      int l = "\u00f4\u0000h\u0096)y\u00f7\u009c=\u0081\bk\u008cL-\u00a5\u0010\u00e1B\u00ffb\u00c3`W\u00f4\u00fb1\u0005\u0095\u00b8\u0088_\u00ea".length();
      char c0 = 16;
      int i1 = -1;

      label27:
      while (true) {
         String s1 = sx.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[k++] = s2;
                  if ((i1 += c0) >= l) {
                     b = astring;
                     c = new String[4];
                     return;
                  }

                  c0 = sx.charAt(i1);
                  break;
               default:
                  astring[k++] = s2;
                  if ((i1 += c0) < l) {
                     c0 = sx.charAt(i1);
                     continue label27;
                  }

                  sx = "\u00c1\u00f4 |/jF\u00bc\tV\u0004H\u00cbz\u00e5\u00991\u001b=\u00f2\u00e7\u00c5Gw .X\u0082\u008b1\u00eb0\u00a8\u00f9\u00fa\u000725'zH\u0085\u00c8\u00f2\u00f86VE\u000e9c\u00e4\u00cbl\u00eb\u001e\u0088";
                  l = "\u00c1\u00f4 |/jF\u00bc\tV\u0004H\u00cbz\u00e5\u00991\u001b=\u00f2\u00e7\u00c5Gw .X\u0082\u008b1\u00eb0\u00a8\u00f9\u00fa\u000725'zH\u0085\u00c8\u00f2\u00f86VE\u000e9c\u00e4\u00cbl\u00eb\u001e\u0088"
                     .length();
                  c0 = 24;
                  i1 = -1;
            }

            s1 = sx.substring(++i1, i1 + c0);
            b0 = 0;
         }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 20659;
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
            throw new RuntimeException("su/catlean/o6", exception);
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
      String sx = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/o6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
