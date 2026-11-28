package su.catlean.world;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import org.jetbrains.annotations.NotNull;
import su.catlean.model.ci;
import su.catlean.net.i3;

public final class i0 extends i3 {
   @NotNull
   public static final i0 L;
   private static final long a = xf.a(8997734441393383337L, -2940234836808533510L, MethodHandles.lookup().lookupClass()).a(256581446316729L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long j;

   private i0(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 122898841343929L;
      super(i, b<"s">(20000, 3778473564378364043L ^ var1));
   }

   @Override
   public void P(@NotNull LiteralArgumentBuilder var1, long var2) {
      long i = var2 ^ 106385283049875L;
      Intrinsics.checkNotNullParameter(var1, b<"s">(30998, 4708226705974706553L ^ var2));
      String s = b<"s">(17255, 9153384115950320393L ^ var2);
      IntegerArgumentType integerargumenttype = IntegerArgumentType.integer();
      Intrinsics.checkNotNullExpressionValue(integerargumenttype, b<"s">(6212, 5403722142261321775L ^ var2));
      var1.then(this.i(i, s, (ArgumentType)integerargumenttype).executes(i0::l));
      var1.executes(i0::R);
   }

   public final void z(long var1, long var3) {
      var3 = a ^ var3;
      long i = var3 ^ 84570453138738L;
      long jx = var3 ^ 59793795940507L;
      long k = var3 ^ 42921202808975L;
      lz.x(jx).sendCommand(b<"s">(13831, 715206823235010223L ^ var3));
      lz.j(k).handleContainerInput(lz.l(i).containerMenu.containerId, 1, lz.l(i).getInventory().getSelectedSlot(), ContainerInput.SWAP, (Player)lz.l(i));
      tf tf = tf.a;
      byte b0 = 0;
      boolean flag = false;
      tf.r().execute(new ci(b0, var1));
   }

   private static final int l(CommandContext var0) {
      long i = a ^ 55796210220400L;
      long jx = i ^ 71473464153702L;
      long k = ((Number)var0.getArgument(b<"s">(19972, 6226337698985555927L ^ i), int.class)).intValue();
      L.z(k, jx);
      return 1;
   }

   private static final int R(CommandContext var0) {
      long i = a ^ 102885348597459L;
      long jx = i ^ 50770734806469L;
      L.z(j, jx);
      return 1;
   }

   static {
      long j1 = a ^ 58708635493585L;
      long k1 = j1 ^ 127671550095814L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(j1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int l = 0;
      String s = "\u00b5\u00a4\u00e0'\u009d\u0092\u0086\u00adr\u00069\u00e9~\u001eS,$v\u00bd\u00e9j\u00b0\u0080sX\u00b9b>\u00e0?\u0080%\u0018\u00ae}\u0089>=\u00a1^\u00ef\u008a\u009e\u00be \u00f3_-\u00dfj\u00d5\u00a5\u008f\u00ba\u00fbG\u0098\u0010\u00ea\u001b\u00956\u00ab.{-\u001d\f\u00d4Yo\u00bc\u0091\u0003\u0010@[\u001c\u0086\u00e7+\u00f7+\u0005\u00abhg\u00e7\u009c\u00bdP";
      int i1 = "\u00b5\u00a4\u00e0'\u009d\u0092\u0086\u00adr\u00069\u00e9~\u001eS,$v\u00bd\u00e9j\u00b0\u0080sX\u00b9b>\u00e0?\u0080%\u0018\u00ae}\u0089>=\u00a1^\u00ef\u008a\u009e\u00be \u00f3_-\u00dfj\u00d5\u00a5\u008f\u00ba\u00fbG\u0098\u0010\u00ea\u001b\u00956\u00ab.{-\u001d\f\u00d4Yo\u00bc\u0091\u0003\u0010@[\u001c\u0086\u00e7+\u00f7+\u0005\u00abhg\u00e7\u009c\u00bdP"
         .length();
      char c0 = ' ';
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
                     f = astring;
                     g = new String[6];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long jx = 4626367849354258374L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(jx >>> 56),
                           (byte)(jx >>> 48),
                           (byte)(jx >>> 40),
                           (byte)(jx >>> 32),
                           (byte)(jx >>> 24),
                           (byte)(jx >>> 16),
                           (byte)(jx >>> 8),
                           (byte)jx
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
                     j = i2;
                     L = new i0(k1);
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

                  s = "\u0089\u0010\u00cd\u00d8#\u00df\u00da\u0014\u00e7\u00f2\n\u00cd\u00db!\u00ef:\u0010\u0016\tY\u00854Ad\u00b4\u008ei\u00ec\u00cfRm.Z";
                  i1 = "\u0089\u0010\u00cd\u00d8#\u00df\u00da\u0014\u00e7\u00f2\n\u00cd\u00db!\u00ef:\u0010\u0016\tY\u00854Ad\u00b4\u008ei\u00ec\u00cfRm.Z"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 9151;
      if (g[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])h.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/i0", exception);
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
         g[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[i];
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
         throw new RuntimeException("su/catlean/i0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
