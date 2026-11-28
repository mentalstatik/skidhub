package su.catlean.world;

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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.game.v1;

public final class u7 extends ud {
   @NotNull
   public static final u7 T;
   private static final long a = xf.a(8461916879512053286L, -516016713687545271L, MethodHandles.lookup().lookupClass()).a(96236848936666L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   private u7(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 75336476154226L;
      super(i);
   }

   @NotNull
   @Override
   public v1 c(@NotNull Entity var1, long var2, @NotNull v1 var4, boolean var5) {
      long i = var2 ^ 83862387186627L;
      long j = var2 ^ 137737898659376L;
      Intrinsics.checkNotNullParameter(var1, b<"i">(26357, 2630788243825998728L ^ var2));
      Intrinsics.checkNotNullParameter(var4, b<"i">(715, 2698465057526243253L ^ var2));
      return new v1(lz.l(i).getYRot(), lz.l(i).getXRot(), false, j, null, (int)e, null);
   }

   @NotNull
   @Override
   public Vec3 j(@NotNull Entity var1, long var2, int var4) {
      long i = var2 << 32 | (long)var4 << 32 >>> 32;
      Intrinsics.checkNotNullParameter(var1, b<"i">(10406, 8137569644466062170L ^ i));
      Vec3 vec3 = var1.getEyePosition();
      Intrinsics.checkNotNullExpressionValue(vec3, b<"i">(5446, 4006320294064225977L ^ i));
      return vec3;
   }

   @Override
   public boolean Z(long var1, short var3) {
      return false;
   }

   @Override
   public boolean D(long var1) {
      return false;
   }

   static {
      long j1 = a ^ 77997076309556L;
      long k1 = j1 ^ 13798374047260L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(j1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int l = 0;
      String s = "\u00c4\u00a3q:\u00b5Sr\u001b\u0098\u0017\u0006,<I\u00e0\u00ff(DE\u0092[\u00e81\u000523\u00be\u001bv\u0095YE\u00f3z\u009a\u0010\"\u00ef\u00f4\u00c0\u001bR\u0005F\u001e\u009c\u00efAp(\u00c2\u00f1\u00f0`CI\u00d1";
      int i1 = "\u00c4\u00a3q:\u00b5Sr\u001b\u0098\u0017\u0006,<I\u00e0\u00ff(DE\u0092[\u00e81\u000523\u00be\u001bv\u0095YE\u00f3z\u009a\u0010\"\u00ef\u00f4\u00c0\u001bR\u0005F\u001e\u009c\u00efAp(\u00c2\u00f1\u00f0`CI\u00d1"
         .length();
      char c0 = 16;
      int l1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++l1, l1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[l++] = s2;
                  if ((l1 += c0) >= i1) {
                     b = astring;
                     c = new String[4];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = -6996731832857676222L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long i2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     e = i2;
                     T = new u7(k1);
                     return;
                  }

                  c0 = s.charAt(l1);
                  break;
               default:
                  astring[l++] = s2;
                  if ((l1 += c0) < i1) {
                     c0 = s.charAt(l1);
                     continue label37;
                  }

                  s = "s\u00ff\u0018eN\u00e9J\u00de\u00c6$Z\u00f5\u00e0\u009f\u00dc\u00f0\u0018\u00c2M\u00e2\u00b5\u00af\u00ca\u00c6S\u00890\u0088|r\u00b6L\u00b8\u0083\u0083\u00d0\u0016\u0005K\u00e4B";
                  i1 = "s\u00ff\u0018eN\u00e9J\u00de\u00c6$Z\u00f5\u00e0\u009f\u00dc\u00f0\u0018\u00c2M\u00e2\u00b5\u00af\u00ca\u00c6S\u00890\u0088|r\u00b6L\u00b8\u0083\u0083\u00d0\u0016\u0005K\u00e4B"
                     .length();
                  c0 = 16;
                  l1 = -1;
            }

            s1 = s.substring(++l1, l1 + c0);
            b0 = 0;
         }
      }
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 28826;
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
            throw new RuntimeException("su/catlean/u7", exception);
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
         c[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = b(i, j);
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
         throw new RuntimeException("su/catlean/u7" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
