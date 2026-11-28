package su.catlean.net;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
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
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

final class id extends ChannelInboundHandlerAdapter {
   private static final long a = xf.a(-5993235106968311874L, -1389601338089242436L, MethodHandles.lookup().lookupClass()).a(5078270428950L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public id() {
   }

   public void channelRead(@NotNull ChannelHandlerContext var1, @NotNull Object var2) {
      long i = a ^ 90970856649436L;
      Intrinsics.checkNotNullParameter(var1, a<"p">(17256, 4129420325239319558L ^ i));
      Intrinsics.checkNotNullParameter(var2, a<"p">(9057, 8263449976013392909L ^ i));
      super.channelRead(var1, var2);
   }

   /** @deprecated */
   @Deprecated(
      message = "Deprecated in Java",
      replaceWith = @ReplaceWith(
         expression = "ctx.close()",
         imports = {}
      )
   )
   public void exceptionCaught(@NotNull ChannelHandlerContext var1, @NotNull Throwable var2) {
      long i = a ^ 46594554200542L;
      Intrinsics.checkNotNullParameter(var1, a<"p">(1191, 2415586398744762570L ^ i));
      Intrinsics.checkNotNullParameter(var2, a<"p">(15103, 8286307916953511568L ^ i));
      var1.close();
   }

   static {
      long i = a ^ 4350063536204L;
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
      String s = "c8\u0010\u009c\u0015\u00e8\u00cc\u00f8\u00ee\u00f9E|\u0096T\u0018\u0013\u0018\u00f0\r \u00db\u00ec\u00e2\u00d9b\u00aa\u00b4w\u00ec\u00d0`\u00fcPa?\u00121\u00df\u00d75\u0085";
      int l = "c8\u0010\u009c\u0015\u00e8\u00cc\u00f8\u00ee\u00f9E|\u0096T\u0018\u0013\u0018\u00f0\r \u00db\u00ec\u00e2\u00d9b\u00aa\u00b4w\u00ec\u00d0`\u00fcPa?\u00121\u00df\u00d75\u0085"
         .length();
      char c0 = 16;
      int i1 = -1;

      label27:
      while (true) {
         String s1 = s.substring(++i1, i1 + c0);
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

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[k++] = s2;
                  if ((i1 += c0) < l) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "\u009b\u000b\u001d[\u00b5m\u0093\u00f7pcf\u0007\u000e\u00ecb\u00f3\u0010l\u001e\u008c8\u00a6\u00d9a\u00f4\u00c0\u00d9\u00a6\u00f9\u00c9\u00bb\u00c2Z";
                  l = "\u009b\u000b\u001d[\u00b5m\u0093\u00f7pcf\u0007\u000e\u00ecb\u00f3\u0010l\u001e\u008c8\u00a6\u00d9a\u00f4\u00c0\u00d9\u00a6\u00f9\u00c9\u00bb\u00c2Z"
                     .length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 454;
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
            throw new RuntimeException("su/catlean/id", exception);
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
         throw new RuntimeException("su/catlean/id" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
