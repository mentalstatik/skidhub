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

public abstract class ud {
   @NotNull
   private Vec3 r;
   private static String U;
   private static final long ab = xf.a(-7851960656105108344L, -5164518754113852070L, MethodHandles.lookup().lookupClass()).a(51587645289712L);
   private static final String[] cb;
   private static final String[] db;
   private static final Map eb = new HashMap(13);
   private static final long ib;

   public ud(long var1) {
      var1 = ab ^ var1;
      super();
      Vec3 vec3 = Vec3.ZERO;
      Intrinsics.checkNotNullExpressionValue(Vec3.ZERO, a<"o">(4568, 8482880383834232864L ^ var1));
      this.r = vec3;
   }

   @NotNull
   public abstract v1 c(@NotNull Entity var1, long var2, @NotNull v1 var4, boolean var5);

   @NotNull
   public Vec3 j(@NotNull Entity param1, long param2, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ud.txt]
   }

   public boolean Z(long var1, short var3) {
      return true;
   }

   public boolean D(long var1) {
      return true;
   }

   public static void e(String var0) {
      U = var0;
   }

   public static String F() {
      return U;
   }

   static {
      long j1 = ab ^ 66753852028306L;
      xm.a<"m">("oGyI9", 7459927712179048782L, j1);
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
      String s = "\u00f8\"\u00cf&%\u00bfmS\u008a\u00d6\u008dZ\u0093*\u00fe\u00b09\u00ceg\u009f\u00b3\u001fi\u00f3\u00b6\u0003J\u0088\f\u0097\u009c\u00afY\u0005\u0018\u00dd\u0091\u00c5\u00bc\u009e\u0010\u00c2$\u00d2\u0090*\u00d7&\u00a5\u0080\u00f0\\\t\u00a4\u001b\u00df\u0018";
      int i1 = "\u00f8\"\u00cf&%\u00bfmS\u008a\u00d6\u008dZ\u0093*\u00fe\u00b09\u00ceg\u009f\u00b3\u001fi\u00f3\u00b6\u0003J\u0088\f\u0097\u009c\u00afY\u0005\u0018\u00dd\u0091\u00c5\u00bc\u009e\u0010\u00c2$\u00d2\u0090*\u00d7&\u00a5\u0080\u00f0\\\t\u00a4\u001b\u00df\u0018"
         .length();
      char c0 = '(';
      int k1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[l++] = s2;
                  if ((k1 += c0) >= i1) {
                     cb = astring;
                     db = new String[4];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = -8419957526501648870L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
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
                     ib = l1;
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[l++] = s2;
                  if ((k1 += c0) < i1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "\u008b\u00eb\u00ca\u00cb\u0014\u00e8\u00a7\u00d5\u00fa\u00e9\u0012Y\u000ejuQi\u009b\b\u001cd1\u0081\u00f9v!\u00df\u0015h\u00a4\u00d8\u001b\u0010\u0080\u00c9\u00ad<\u0006\u009dh\u001epn\u00df\u00d2\u00d2d7\u00b9";
                  i1 = "\u008b\u00eb\u00ca\u00cb\u0014\u00e8\u00a7\u00d5\u00fa\u00e9\u0012Y\u000ejuQi\u009b\b\u001cd1\u0081\u00f9v!\u00df\u0015h\u00a4\u00d8\u001b\u0010\u0080\u00c9\u00ad<\u0006\u009dh\u001epn\u00df\u00d2\u00d2d7\u00b9"
                     .length();
                  c0 = ' ';
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
   }

   private static NumberFormatException b(NumberFormatException var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 6927;
      if (db[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])eb.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               eb.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ud", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = cb[i].getBytes("ISO-8859-1");
         db[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return db[i];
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
         throw new RuntimeException("su/catlean/ud" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
