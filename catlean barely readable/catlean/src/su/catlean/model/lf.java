package su.catlean.model;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.render.lu;

public final class lf extends lu {
   private static final long b = xf.a(6734820155325973265L, -4135620647538591035L, MethodHandles.lookup().lookupClass()).a(257806652724039L);
   private static final String[] j;
   private static final String[] l;
   private static final Map m = new HashMap(13);

   public lf(long var1, @NotNull Setting var3) {
      var1 = b ^ var1;
      long i = var1 ^ 126577712884474L;
      Intrinsics.checkNotNullParameter(var3, b<"h">(29149, 6393353972591458909L ^ var1));
      super(var3, i);
   }

   @Override
   public void J(long param1, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lf.txt]
   }

   @Override
   public float O(long var1) {
      long i = var1 ^ 53130287144605L;
      return Math.clamp(
         (((Number)this.K().v()).floatValue() - ((Number)this.A(i).getStart()).floatValue())
            / (((Number)this.A(i).getEndInclusive()).floatValue() - ((Number)this.A(i).getStart()).floatValue()),
         0.0F,
         1.0F
      );
   }

   @NotNull
   public Float Q(@NotNull String var1, long var2) {
      var2 = b ^ var2;
      Intrinsics.checkNotNullParameter(var1, b<"h">(16091, 1462198851786262095L ^ var2));
      return Float.parseFloat(var1);
   }

   @Override
   public void o() {
      this.O(false);
   }

   @NotNull
   public Float Z(float var1, int var2) {
      return new BigDecimal(String.valueOf(var2 * 0.1)).add(new BigDecimal(String.valueOf(((Number)this.K().v()).floatValue()))).floatValue();
   }

   @Override
   public Number N(long var1, String var3) {
      long i = var1 ^ 51345130482577L;
      return this.Q(var3, i);
   }

   @Override
   public Number D(long var1, Number var3, int var4) {
      return this.Z(var3.floatValue(), var4);
   }

   static {
      long i = b ^ 16841961776806L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int jx = 1; jx < 8; jx++) {
         abyte1[jx] = (byte)(i << jx * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int lx = 0;
      String s = "?\u0088J\u00b7\u0005\u00a3W\u00c1P\u00f9g\u009amb\u008cM\u0010\u0004'A\u00e33\u000bw\u00c2\u00c5\u00cfH\u00b4\u008d\u00c9\u00d8z";
      int i1 = "?\u0088J\u00b7\u0005\u00a3W\u00c1P\u00f9g\u009amb\u008cM\u0010\u0004'A\u00e33\u000bw\u00c2\u00c5\u00cfH\u00b4\u008d\u00c9\u00d8z".length();
      char c0 = 16;
      int k = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++k, k + c0).getBytes("ISO-8859-1"));
         String s1 = c(abyte).intern();
         byte b0 = -1;
         astring[lx++] = s1;
         if ((k += c0) >= i1) {
            j = astring;
            l = new String[2];
            return;
         }

         c0 = s.charAt(k);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String c(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 26059;
      if (l[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])m.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               m.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/lf", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = j[i].getBytes("ISO-8859-1");
         l[i] = c(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return l[i];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = b(i, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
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
         throw new RuntimeException("su/catlean/lf" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
