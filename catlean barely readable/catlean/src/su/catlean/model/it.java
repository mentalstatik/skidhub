package su.catlean.model;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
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
import su.catlean.api.addon.feature.AddonCommand;
import su.catlean.net.i3;

public final class it extends i3 {
   @NotNull
   private final AddonCommand g;
   private static final long a = xf.a(-3307936058281210322L, -5921748269134508299L, MethodHandles.lookup().lookupClass()).a(204631320939634L);
   private static final String[] f;
   private static final String[] h;
   private static final Map j = new HashMap(13);

   public it(@NotNull AddonCommand var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 83548201133590L;
      Intrinsics.checkNotNullParameter(var1, b<"d">(21441, 777938949650815380L ^ var2));
      super(i, var1.getName());
      this.g = var1;
   }

   @NotNull
   public final AddonCommand b() {
      return this.g;
   }

   @Override
   public void P(@NotNull LiteralArgumentBuilder var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, b<"d">(12927, 8342961483007248199L ^ var2));
      var1.executes(it::x);
   }

   private static final int x(it var0, CommandContext var1) {
      return var0.g.execute(new u2(var0));
   }

   static {
      long i = a ^ 29777441724263L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int jx = 1; jx < 8; jx++) {
         abyte1[jx] = (byte)(i << jx * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int l = 0;
      String s = "\u000f/\u00b0\u00c5S\u00cb\u00aa\u008b\u0082\u00e1x\u008d\u00f4\u00d0X\u0095\u0010\u00df!*9\u0012\u009f\u00ec\u0019W\u00d7\u0098\u0093\u00e8\u00aa\u00bb\u00c4";
      int i1 = "\u000f/\u00b0\u00c5S\u00cb\u00aa\u008b\u0082\u00e1x\u008d\u00f4\u00d0X\u0095\u0010\u00df!*9\u0012\u009f\u00ec\u0019W\u00d7\u0098\u0093\u00e8\u00aa\u00bb\u00c4"
         .length();
      char c0 = 16;
      int k = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++k, k + c0).getBytes("ISO-8859-1"));
         String s1 = b(abyte).intern();
         byte b0 = -1;
         astring[l++] = s1;
         if ((k += c0) >= i1) {
            f = astring;
            h = new String[2];
            return;
         }

         c0 = s.charAt(k);
      }
   }

   private static String b(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 28397;
      if (h[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])j.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/it", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = f[i].getBytes("ISO-8859-1");
         h[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return h[i];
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
         throw new RuntimeException("su/catlean/it" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
