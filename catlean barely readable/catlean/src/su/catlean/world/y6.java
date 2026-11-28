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
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import org.jetbrains.annotations.NotNull;

public final class y6 {
   private static boolean l;
   private static final long a = xf.a(5060955791298368229L, -5626743699825575653L, MethodHandles.lookup().lookupClass()).a(227483843254430L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public static final void Q(long param0, int param2, int param3, @NotNull ContainerInput param4, boolean param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/y6.txt]
   }

   @NotNull
   public static final InteractionResult x(@NotNull InteractionHand var0, float var1, float var2, long var3) {
      var3 = a ^ var3;
      long i = var3 ^ 40168669612607L;
      long j = var3 ^ 87324059905922L;
      Intrinsics.checkNotNullParameter(var0, a<"n">(27170, 1855936310238975123L ^ var3));
      InteractionResult interactionresult = lz.j(j).useItem((Player)lz.l(i), var0);
      Intrinsics.checkNotNullExpressionValue(interactionresult, a<"n">(26009, 1530656754697739051L ^ var3));
      return interactionresult;
   }

   public static void g(boolean var0) {
      l = var0;
   }

   public static boolean q() {
      return l;
   }

   public static boolean Q() {
      boolean flag = q();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long k1 = a ^ 15252727878218L;
      xm.a<"m">(true, 1356584641287169583L, k1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(k1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int i1 = 0;
      String s = "%\u00e9m\u00de\u00da~t\u008a\u00b7\u0095\u00bc\u00aa\u00a9\n\u00e7\u00f4 \u0014\u00b8YJ6V\u000bQ5\u00bc\u00d1\u0013\u00c8\u0099\u00da\u000f\u0097\u0081\u0095\u00b9\u00b4K\u00ec\u0010\u009fx\u00cfm\u00cf\u008c\u00c6\u0001\u0010\u00a9\u000b\u00e4y;\u00b9\u00d6\u00cb\u00ee\u00b8\b\u0082\u0082\u00a4\u00ec\u0012";
      int j1 = "%\u00e9m\u00de\u00da~t\u008a\u00b7\u0095\u00bc\u00aa\u00a9\n\u00e7\u00f4 \u0014\u00b8YJ6V\u000bQ5\u00bc\u00d1\u0013\u00c8\u0099\u00da\u000f\u0097\u0081\u0095\u00b9\u00b4K\u00ec\u0010\u009fx\u00cfm\u00cf\u008c\u00c6\u0001\u0010\u00a9\u000b\u00e4y;\u00b9\u00d6\u00cb\u00ee\u00b8\b\u0082\u0082\u00a4\u00ec\u0012"
         .length();
      char c0 = 16;
      int lx = -1;

      while (true) {
         byte[] abyte1 = cipher1.doFinal(s.substring(++lx, lx + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte1).intern();
         byte b0 = -1;
         astring[i1++] = s1;
         if ((lx += c0) >= j1) {
            b = astring;
            c = new String[3];
            Cipher cipher;
            cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int i = 1; i < 8; i++) {
               abyte2[i] = (byte)(k1 << i * 8 >>> 56);
            }

            cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
            long j = 5601333698995069821L;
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
            return;
         }

         c0 = s.charAt(lx);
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
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 680;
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
            throw new RuntimeException("su/catlean/y6", exception);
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
         throw new RuntimeException("su/catlean/y6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
