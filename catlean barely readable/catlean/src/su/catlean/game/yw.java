package su.catlean.game;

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
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public final class yw {
   @NotNull
   private final Vec3 D;
   private final float N;
   private final float U;
   @NotNull
   private final ii x;
   private static int o;
   private static final long a = xf.a(-7279489523674982966L, -48497093999577851L, MethodHandles.lookup().lookupClass()).a(204472644780996L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public yw(@NotNull Vec3 var1, float var2, long var3, float var5, @NotNull ii var6) {
      var3 = a ^ var3;
      Intrinsics.checkNotNullParameter(var1, a<"k">(19629, 667920113739911473L ^ var3));
      Intrinsics.checkNotNullParameter(var6, a<"k">(685, 564088615080107824L ^ var3));
      super();
      int k = xm.a<"m">(4060884295855332257L, var3);
      this.D = var1;
      this.N = var2;
      this.U = var5;
      int i = k;
      this.x = var6;
      if (i != 0) {
         int j = xm.a<"m">(4041249415365299726L, var3);
         xm.a<"m">(++j, 4098610982220771829L, var3);
      }
   }

   @NotNull
   public final Vec3 x() {
      return this.D;
   }

   public final float W() {
      return this.N;
   }

   public final float z() {
      return this.U;
   }

   @NotNull
   public final ii O() {
      return this.x;
   }

   public static void S(int var0) {
      o = var0;
   }

   public static int f() {
      return o;
   }

   public static int M() {
      int i = f();

      try {
         return i == 0 ? 17 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long i1 = a ^ 44647565223385L;
      xm.a<"m">(108, 5241721783466683179L, i1);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int k = 0;
      String s = "~h\u00c6\u00b4\u0017\u00edHw\u00c9\u00c3H\u0000f\u0016W\u0083\u0010\u009c\u00e3\u00a3/\u0093=\u00ac\u0085\u00c1\u00c3\u0087\u001d\u00e6M\u00e1?";
      int l = "~h\u00c6\u00b4\u0017\u00edHw\u00c9\u00c3H\u0000f\u0016W\u0083\u0010\u009c\u00e3\u00a3/\u0093=\u00ac\u0085\u00c1\u00c3\u0087\u001d\u00e6M\u00e1?"
         .length();
      char c0 = 16;
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            b = astring;
            c = new String[2];
            return;
         }

         c0 = s.charAt(j);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 9282;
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
            throw new RuntimeException("su/catlean/yw", exception);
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
         throw new RuntimeException("su/catlean/yw" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
