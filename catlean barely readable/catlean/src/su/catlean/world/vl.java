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
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;

public final class vl {
   @NotNull
   private final BlockPos c;
   @NotNull
   private final q3 A;
   @NotNull
   private final zg m;
   private static final long a = xf.a(878429100570972593L, 5110552795874696837L, MethodHandles.lookup().lookupClass()).a(44263929721984L);
   private static final String[] b;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   public vl(long var1, @NotNull BlockPos var3, @NotNull q3 var4, @NotNull zg var5) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"h">(3486, 3905988076183979820L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"h">(6035, 5224957928080055584L ^ var1));
      Intrinsics.checkNotNullParameter(var5, a<"h">(12513, 3410114114436315729L ^ var1));
      super();
      this.c = var3;
      this.A = var4;
      this.m = var5;
   }

   @NotNull
   public final BlockPos M() {
      return this.c;
   }

   @NotNull
   public final q3 r() {
      return this.A;
   }

   @NotNull
   public final zg Y() {
      return this.m;
   }

   @NotNull
   public final AABB r(float var1, long var2) {
      var2 = a ^ var2;
      double d0 = this.c.getX();
      double d1 = this.c.getY();
      double d2 = this.c.getZ();

      try {
         switch (vy.T[this.m.ordinal()]) {
            case 1:
               return new AABB(d0, d1, d2, d0 + 2.0, d1 + var1, d2 + 1.0);
            case 2:
               return new AABB(d0, d1, d2, d0 + 1.0, d1 + var1, d2 + 2.0);
            case 3:
               return new AABB(d0, d1, d2, d0 + 2.0, d1 + var1, d2 + 2.0);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2555770488386552205L, var2);
      }

      return new AABB(d0, d1, d2, d0 + 1.0, d1 + var1, d2 + 1.0);
   }

   static {
      long i = a ^ 113383475953678L;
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
      String s = "eV\u00c7&#\u007f\u00b5\u00da!\u00d6\u00bbV\u000f0p!\u0010\u008f\u0000\u0090$\u00b6i\u00baT8\u0002\u001fM\u000e\u00ea \u00d7\u0010+\u00c8Q\u001a\u00ee\u0096\u00df\u00ff\u008df\u00c8\u00a1G\u00d8\u00cdw";
      int i1 = "eV\u00c7&#\u007f\u00b5\u00da!\u00d6\u00bbV\u000f0p!\u0010\u008f\u0000\u0090$\u00b6i\u00baT8\u0002\u001fM\u000e\u00ea \u00d7\u0010+\u00c8Q\u001a\u00ee\u0096\u00df\u00ff\u008df\u00c8\u00a1G\u00d8\u00cdw"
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
            d = new String[3];
            return;
         }

         c0 = s.charAt(k);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 20726;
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
            throw new RuntimeException("su/catlean/vl", exception);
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
         throw new RuntimeException("su/catlean/vl" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
