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

public final class s {
   @NotNull
   private String A;
   private float r;
   private float N;
   @NotNull
   private final u W;
   private static final long a = xf.a(8567561696416762047L, 1623577292483233969L, MethodHandles.lookup().lookupClass()).a(151278604500440L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public s(long var1, @NotNull String var3, float var4, float var5, @NotNull u var6) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"y">(22009, 3860837822455617951L ^ var1));
      Intrinsics.checkNotNullParameter(var6, a<"y">(30583, 5030409166892219155L ^ var1));
      super();
      this.A = var3;
      this.r = var4;
      this.N = var5;
      this.W = var6;
   }

   @NotNull
   public final String M() {
      return this.A;
   }

   public final void Z(long var1, @NotNull String var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"y">(27754, 8620198153381206194L ^ var1));
      this.A = var3;
   }

   public final float y() {
      return this.r;
   }

   public final void f(float var1) {
      this.r = var1;
   }

   public final float x() {
      return this.N;
   }

   public final void E(float var1) {
      this.N = var1;
   }

   @NotNull
   public final u L() {
      return this.W;
   }

   static {
      long i = a ^ 8283737684144L;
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
      String s = ";\u008f`5\u00b1\u00c2]j\u00a3]\u00f1\u0010\u00fa\u00a9\u00bb\u00b0\u0010\u0000\u0019\\['\u00c6\u00cd\u00d9\u00b4N\u00be;t\u00b4\t\b\u0010\u00ec\u00f1P\u00e4T\u00dc\u00e0I\u00aa9\u008as2V\u00ef\u00c7";
      int i1 = ";\u008f`5\u00b1\u00c2]j\u00a3]\u00f1\u0010\u00fa\u00a9\u00bb\u00b0\u0010\u0000\u0019\\['\u00c6\u00cd\u00d9\u00b4N\u00be;t\u00b4\t\b\u0010\u00ec\u00f1P\u00e4T\u00dc\u00e0I\u00aa9\u008as2V\u00ef\u00c7"
         .length();
      char c0 = 16;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 9907;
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
            throw new RuntimeException("su/catlean/s", exception);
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
         throw new RuntimeException("su/catlean/s" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
