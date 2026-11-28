package su.catlean.render;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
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
import net.minecraft.client.KeyMapping;
import org.jetbrains.annotations.NotNull;
import su.catlean.mixin.accessors.KeyMappingAccessor;
import su.catlean.model.types.gy;

public final class h0 implements gy {
   @NotNull
   public static final h0 h;
   private static boolean p;
   private static boolean G;
   private static final long a = xf.a(-2118313568053834098L, -7181133826845453415L, MethodHandles.lookup().lookupClass()).a(253382787829235L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   private h0() {
   }

   public final boolean H() {
      return G;
   }

   public final void G(boolean var1) {
      G = var1;
   }

   @Override
   public void P(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/h0.txt]
   }

   @Override
   public void r(@NotNull v1 param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/h0.txt]
   }

   @Override
   public void k(long var1) {
   }

   public final void S(boolean param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/h0.txt]
   }

   public final boolean J(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/h0.txt]
   }

   public final boolean U(char param1, long param2, boolean param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/h0.txt]
   }

   private static final void p(boolean var0) {
      long i = a ^ 28987481832023L;
      long j = i ^ 140451781344558L;
      long k = (i ^ 117196491146634L) >>> 16;
      int l = (int)((i ^ 117196491146634L) << 48 >>> 48);

      try {
         G = false;
         KeyMapping keymapping = lz.B(j).options.keySprint;
         Window window = lz.B(j).getWindow();
         KeyMapping keymapping1 = lz.B(j).options.keySprint;
         Intrinsics.checkNotNull(keymapping1, a<"z">(17651, 9209748310580153388L ^ i));
         keymapping.setDown(InputConstants.isKeyDown(window, ((KeyMappingAccessor)keymapping1).getKey().getValue()));
         if (var0) {
            kk.Q.X(k, (char)l);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -1713525765160846871L, i);
      }
   }

   static {
      long k = a ^ 131383280123763L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int j1 = 0;
      String s = "<encrypted string table #1 — raw/blobs/h0/1.txt>";
      int k1 = 1236 /* encrypted table #0, raw/blobs/h0/0.txt */;
      char c0 = 136;
      int i1 = -1;

      while (true) {
         byte[] abyte1 = cipher1.doFinal(s.substring(++i1, i1 + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte1).intern();
         byte b0 = -1;
         astring[j1++] = s1;
         if ((i1 += c0) >= k1) {
            b = astring;
            c = new String[3];
            Cipher cipher;
            cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int i = 1; i < 8; i++) {
               abyte2[i] = (byte)(k << i * 8 >>> 56);
            }

            cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
            long j = 8073571199477131095L;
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
            h = new h0();
            return;
         }

         c0 = s.charAt(i1);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 25052;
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
            throw new RuntimeException("su/catlean/h0", exception);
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
         throw new RuntimeException("su/catlean/h0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
