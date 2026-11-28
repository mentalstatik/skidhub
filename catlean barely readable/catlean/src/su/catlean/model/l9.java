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
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.render.lu;

public final class l9 extends lu {
   private static final long b = xf.a(6288262540854472427L, -7803926770898723711L, MethodHandles.lookup().lookupClass()).a(175680128641502L);
   private static final String[] j;
   private static final String[] l;
   private static final Map m = new HashMap(13);

   public l9(long var1, @NotNull Setting var3) {
      var1 = b ^ var1;
      long i = var1 ^ 33414751348376L;
      Intrinsics.checkNotNullParameter(var3, b<"k">(32219, 7879544471615043321L ^ var1));
      super(var3, i);
   }

   @Override
   public void J(long var1, int var3) {
      long i = var1 ^ 117426060032904L;
      int[] aint = xm.a<"m">(2537566915895450242L, var1);

      int jx;
      label20: {
         try {
            jx = this.Q();
            if (aint == null) {
               break label20;
            }

            if (jx == 0) {
               return;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 2580303146924866883L, var1);
         }

         jx = var3;
      }

      float f = Math.clamp((jx - this.Y()) / (this.E() - 7.0F), 0.0F, 1.0F);
      this.K().f(MathKt.roundToInt(this.j(i).getFirst() + (this.j(i).getLast() - this.j(i).getFirst()) * f));
   }

   @Override
   public float O(long var1) {
      long i = var1 ^ 31676351336845L;
      return Math.clamp(((float)((Number)this.K().v()).intValue() - this.j(i).getFirst()) / (this.j(i).getLast() - this.j(i).getFirst()), 0.0F, 1.0F);
   }

   @NotNull
   public Integer l(long var1, @NotNull String var3) {
      var1 = b ^ var1;
      Intrinsics.checkNotNullParameter(var3, b<"k">(21837, 3633300058277666548L ^ var1));
      return Integer.parseInt(var3);
   }

   @NotNull
   public Integer S(int var1, int var2, int var3, int var4, short var5) {
      long i = ((long)var3 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ b;
      long jx = i ^ 98674587896737L;
      return RangesKt.coerceIn(var1 + var2, this.j(jx).getFirst(), this.j(jx).getLast());
   }

   @Override
   public void o() {
      this.O(false);
   }

   @Override
   public Number N(long var1, String var3) {
      long i = var1 ^ 122183462708160L;
      return this.l(i, var3);
   }

   @Override
   public Number D(long var1, Number var3, int var4) {
      long lx = var1 ^ 114484460068134L;
      int i = (int)((var1 ^ 114484460068134L) >>> 32);
      int jx = (int)((var1 ^ 114484460068134L) << 32 >>> 48);
      int k = (int)(lx << 48 >>> 48);
      return this.S(var3.intValue(), var4, i, jx, (short)k);
   }

   static {
      long i = b ^ 122985739136923L;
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
      String s = "p\u00e9\u0005\u00a9s\u0000\u00e2\\w}\u0000\u00bc\u0081\u00fd\u0014i\u0010\u00d5\b(\u00aa\u0015\u0089\u0089\u0012\u0088\u008f%&\u00de]\u00818";
      int i1 = "p\u00e9\u0005\u00a9s\u0000\u00e2\\w}\u0000\u00bc\u0081\u00fd\u0014i\u0010\u00d5\b(\u00aa\u0015\u0089\u0089\u0012\u0088\u008f%&\u00de]\u00818"
         .length();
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 26890;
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
            throw new RuntimeException("su/catlean/l9", exception);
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
         throw new RuntimeException("su/catlean/l9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
