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
import net.minecraft.client.player.ClientInput;
import net.minecraft.world.entity.player.Input;
import org.jetbrains.annotations.NotNull;

public final class sy {
   private static final long a = xf.a(2015517634042378730L, 7509649870078734433L, MethodHandles.lookup().lookupClass()).a(115722323969529L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   @NotNull
   public static final ClientInput o(@NotNull ClientInput var0, long var1, boolean var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var0, a<"x">(21477, 6287774170422472347L ^ var1));
      var0.keyPresses = new Input(
         var0.keyPresses.forward(),
         var0.keyPresses.backward(),
         var0.keyPresses.left(),
         var0.keyPresses.right(),
         var0.keyPresses.jump(),
         var3,
         var0.keyPresses.sprint()
      );
      return var0;
   }

   @NotNull
   public static final ClientInput Q(@NotNull ClientInput var0, long var1, boolean var3, byte var4) {
      long i = (var1 << 8 | (long)var4 << 56 >>> 56) ^ a;
      Intrinsics.checkNotNullParameter(var0, a<"x">(5083, 1923510284419580636L ^ i));
      var0.keyPresses = new Input(
         var0.keyPresses.forward(),
         var0.keyPresses.backward(),
         var0.keyPresses.left(),
         var0.keyPresses.right(),
         var3,
         var0.keyPresses.shift(),
         var0.keyPresses.sprint()
      );
      return var0;
   }

   static {
      long i = a ^ 73291593464077L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int l = 0;
      String s = "\u008d\u0083T\u0004\u00e4\u00fc\u00cc\u00ad\u00ce\u008e\u0087\u00b5\u00ec(B\u00cc\u0010\u009d\u00bd_\u000eTIf\u00efFa\n?}\u00e6\u0012\u0090";
      int i1 = "\u008d\u0083T\u0004\u00e4\u00fc\u00cc\u00ad\u00ce\u008e\u0087\u00b5\u00ec(B\u00cc\u0010\u009d\u00bd_\u000eTIf\u00efFa\n?}\u00e6\u0012\u0090"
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
            c = new String[2];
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 2845;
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
            throw new RuntimeException("su/catlean/sy", exception);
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
         throw new RuntimeException("su/catlean/sy" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
