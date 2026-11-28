package su.catlean.game;

import java.awt.Color;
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
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;

public final class fp {
   @NotNull
   private final AABB o;
   @NotNull
   private final Color a;
   @NotNull
   private final Direction h;
   private static final long b = xf.a(-8553802635729068906L, -5160591753418427186L, MethodHandles.lookup().lookupClass()).a(25784702415814L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   public fp(int var1, char var2, @NotNull AABB var3, @NotNull Color var4, @NotNull Direction var5, char var6) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var6 << 48 >>> 48) ^ b;
      Intrinsics.checkNotNullParameter(var3, a<"u">(25107, 8882164478020197565L ^ i));
      Intrinsics.checkNotNullParameter(var4, a<"u">(26790, 1282884251942524426L ^ i));
      Intrinsics.checkNotNullParameter(var5, a<"u">(4377, 8612572741616103348L ^ i));
      super();
      this.o = var3;
      this.a = var4;
      this.h = var5;
   }

   @NotNull
   public final AABB N() {
      return this.o;
   }

   @NotNull
   public final Color o() {
      return this.a;
   }

   @NotNull
   public final Direction l() {
      return this.h;
   }

   static {
      long i = b ^ 29296736700743L;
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
      String s = "\u00ab\u007f#\u0000@\u00db\u00a4\u0010\u00e3\u001bj\u0084)\u0013\u0089\u00c1\u0010\u008e=L,\u00c5K\u00d1q\u00e61o\u00e4\u0088\\\u00b5\u000b\u0010\u00da.\u00c5\u0000\u0000\u00d7\u009d\u00f4\u0014\u0090O\u00c1\u00ae\u00b4FY";
      int i1 = "\u00ab\u007f#\u0000@\u00db\u00a4\u0010\u00e3\u001bj\u0084)\u0013\u0089\u00c1\u0010\u008e=L,\u00c5K\u00d1q\u00e61o\u00e4\u0088\\\u00b5\u000b\u0010\u00da.\u00c5\u0000\u0000\u00d7\u009d\u00f4\u0014\u0090O\u00c1\u00ae\u00b4FY"
         .length();
      char c0 = 16;
      int k = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++k, k + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[l++] = s1;
         if ((k += c0) >= i1) {
            c = astring;
            d = new String[3];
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 24706;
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
            throw new RuntimeException("su/catlean/fp", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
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
         throw new RuntimeException("su/catlean/fp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
