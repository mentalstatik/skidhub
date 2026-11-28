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
import net.minecraft.world.effect.MobEffectInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class wm {
   private final int Y;
   @Nullable
   private final MobEffectInstance h;
   private static Module[] j;
   private static final long a = xf.a(1895659057251085119L, -2888345920638854753L, MethodHandles.lookup().lookupClass()).a(81349262200552L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public wm(int var1, @Nullable MobEffectInstance var2) {
      this.Y = var1;
      this.h = var2;
   }

   public final int S() {
      return this.Y;
   }

   @Nullable
   public final MobEffectInstance X() {
      return this.h;
   }

   public final int l() {
      return this.Y;
   }

   @Nullable
   public final MobEffectInstance b() {
      return this.h;
   }

   @NotNull
   public final wm I(int var1, @Nullable MobEffectInstance var2) {
      return new wm(var1, var2);
   }

   public static wm a(long var0, wm var2, int var3, MobEffectInstance var4, int var5, Object var6) {
      var0 = a ^ var0;
      Module[] a_7 = xm.a<"m">(803926034251864362L, var0);

      int i;
      label39: {
         label38: {
            try {
               i = var5 & 1;
               if (a_7 == null) {
                  break label39;
               }

               if (i == 0) {
                  break label38;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 812691448736136655L, var0);
            }

            var3 = var2.Y;
         }

         i = var5 & 2;
      }

      if (i != 0) {
         var4 = var2.h;
      }

      try {
         wm wm = var2.I(var3, var4);
         int jx = xm.a<"m">(792788694464885834L, var0);
         if (var0 > 0L) {
            if (jx == 0) {
               return wm;
            }

            jx = 1;
         }

         xm.a<"m">(new Module[jx], 858663078060248540L, var0);
         return wm;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 812691448736136655L, var0);
      }
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 137006492716715L;
      int jx = this.Y;
      MobEffectInstance mobeffectinstance = this.h;
      return a<"b">(1704, 8009458467116452978L ^ i) + jx + a<"b">(31186, 6476679092119532297L ^ i) + mobeffectinstance + ")";
   }

   @Override
   public int hashCode() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wm.txt]
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wm.txt]
   }

   public static void g(Module[] var0) {
      j = var0;
   }

   public static Module[] I() {
      return j;
   }

   static {
      long k1 = a ^ 62021328940766L;
      Module[] a_7 = new Module[4];
      xm.a<"m">(a_7, 1436615624912754137L, k1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(k1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int i1 = 0;
      String s = "\u0004\u00e8=|\u0017qPJ\u0013\u0097\u00b0G\u0019{G\u009e\u0013\u00c5\u00f3Bsr\u0082\u001f\u0018\u00c2\u0014\u00a4U\u0006\u00f27\u00a6r\u00eb\u008f\u008d\u00f4U\u0095\u00cb\u00016^\u00a8]\u00ec~\u0018";
      int j1 = "\u0004\u00e8=|\u0017qPJ\u0013\u0097\u00b0G\u0019{G\u009e\u0013\u00c5\u00f3Bsr\u0082\u001f\u0018\u00c2\u0014\u00a4U\u0006\u00f27\u00a6r\u00eb\u008f\u008d\u00f4U\u0095\u00cb\u00016^\u00a8]\u00ec~\u0018"
         .length();
      char c0 = 24;
      int l = -1;

      while (true) {
         byte[] abyte1 = cipher1.doFinal(s.substring(++l, l + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte1).intern();
         byte b0 = -1;
         astring[i1++] = s1;
         if ((l += c0) >= j1) {
            b = astring;
            c = new String[2];
            Cipher cipher;
            Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int i = 1; i < 8; i++) {
               abyte2[i] = (byte)(k1 << i * 8 >>> 56);
            }

            cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
            long jx = -357761752156592229L;
            byte[] abyte = cipher.doFinal(
               new byte[]{
                  (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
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
            e = l1;
            return;
         }

         c0 = s.charAt(l);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 14490;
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
            throw new RuntimeException("su/catlean/wm", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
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
      long jx = (Long)var3[1];
      String s = a(i, jx);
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
         throw new RuntimeException("su/catlean/wm" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
