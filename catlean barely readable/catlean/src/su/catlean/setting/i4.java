package su.catlean.setting;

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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.model._t;
import su.catlean.net.su;

@Serializable
public final class i4 {
   @NotNull
   public static final _t T;
   private float X;
   private float s;
   private static final long a = xf.a(-5997482839835710005L, -3903980975246645638L, MethodHandles.lookup().lookupClass()).a(77958882351596L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public i4(float var1, float var2) {
      this.X = var1;
      this.s = var2;
   }

   public i4(long var1, float var3, float var4, int var5, DefaultConstructorMarker var6) {
      var1 = a ^ var1;
      if ((var5 & 1) != 0) {
         var3 = 0.5F;
      }

      if ((var5 & 2) != 0) {
         var4 = 0.5F;
      }

      this(var3, var4);
   }

   public final float x() {
      return this.X;
   }

   public final void j(float var1) {
      this.X = var1;
   }

   public final float y() {
      return this.s;
   }

   public final void H(float var1) {
      this.s = var1;
   }

   public final float R() {
      return this.X;
   }

   public final float t() {
      return this.s;
   }

   @NotNull
   public final i4 d(float var1, float var2) {
      return new i4(var1, var2);
   }

   public static i4 g(i4 var0, float var1, float var2, int var3, Object var4, long var5) {
      var5 = a ^ var5;
      String sx = xm.a<"m">(5707085113829723961L, var5);

      int i;
      label25: {
         label24: {
            try {
               i = var3 & 1;
               if (sx != null) {
                  break label25;
               }

               if (i == 0) {
                  break label24;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 5632082647874181228L, var5);
            }

            var1 = var0.X;
         }

         i = var3 & 2;
      }

      if (i != 0) {
         var2 = var0.s;
      }

      return var0.d(var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 57566872446071L;
      float f = this.X;
      float f1 = this.s;
      return a<"v">(11245, 8787495100204278273L ^ i) + f + a<"v">(23552, 859341949252539885L ^ i) + f1 + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 115386379117369L;
      int j = Float.hashCode(this.X);
      return j * (int)e + Float.hashCode(this.s);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/i4.txt]
   }

   @JvmStatic
   public static final void d(i4 param0, CompositeEncoder param1, long param2, SerialDescriptor param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/i4.txt]
   }

   public i4(long param1, int param3, float param4, float param5, SerializationConstructorMarker param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/i4.txt]
   }

   public i4(short var1, long var2) {
      long i = ((long)var1 << 48 | var2 << 16 >>> 16) ^ a;
      long j = i ^ 128488656755354L;
      this(j, 0.0F, 0.0F, 3, null);
   }

   static {
      long k = a ^ 28315597868567L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int j1 = 0;
      String sx = "R\u001e\u008a\to\u009b\u009f.S^\u00a0\u00f2\u00f3\u0017\u00d7\u00c9(\u00b4\u001b\u0003\u0005\u001f\u0094A}=SZd\u009b\u00b9!R\u0002\u008c\u00c4\u00caK\u00cc@\u008e\b\u00f6\u00ef\u00a8\u0019\u00c2\u00b1\u008a~\u001f\u00e2\u00d0\u0087$\u00a9j";
      int k1 = "R\u001e\u008a\to\u009b\u009f.S^\u00a0\u00f2\u00f3\u0017\u00d7\u00c9(\u00b4\u001b\u0003\u0005\u001f\u0094A}=SZd\u009b\u00b9!R\u0002\u008c\u00c4\u00caK\u00cc@\u008e\b\u00f6\u00ef\u00a8\u0019\u00c2\u00b1\u008a~\u001f\u00e2\u00d0\u0087$\u00a9j"
         .length();
      char c0 = 16;
      int i1 = -1;

      while (true) {
         byte[] abyte1 = cipher1.doFinal(sx.substring(++i1, i1 + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte1).intern();
         byte b0 = -1;
         astring[j1++] = s1;
         if ((i1 += c0) >= k1) {
            b = astring;
            c = new String[2];
            Cipher cipher;
            cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int i = 1; i < 8; i++) {
               abyte2[i] = (byte)(k << i * 8 >>> 56);
            }

            cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
            long j = 3107136943451828294L;
            byte[] abyte = cipher.doFinal(
               new byte[]{(byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j}
            );
            long l1 = (abyte[0] & 255L) << 56
               | (abyte[1] & 255L) << 48
               | (abyte[2] & 255L) << 40
               | (abyte[3] & 255L) << 32
               | (abyte[4] & 255L) << 24
               | (abyte[5] & 255L) << 16
               | (abyte[6] & 255L) << 8
               | abyte[7] & 255L;
            b0 = -1;
            e = l1;
            T = new _t(null);
            return;
         }

         c0 = sx.charAt(i1);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 12046;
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
            throw new RuntimeException("su/catlean/i4", exception);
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
         throw new RuntimeException("su/catlean/i4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
