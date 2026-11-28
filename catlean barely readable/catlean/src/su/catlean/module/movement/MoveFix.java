package su.catlean.module.movement;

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
import kotlin.math.MathKt;
import net.minecraft.client.player.ClientInput;
import net.minecraft.world.phys.Vec2;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.KeyboardInputEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.mixin.accessors.ClientInputAccessor;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class MoveFix extends Module {
   @NotNull
   public static final MoveFix C;
   private static boolean U;
   private static final long a = xf.a(-6295227606415741452L, -6762745009511779645L, MethodHandles.lookup().lookupClass()).a(9099402539039L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private MoveFix(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 116387441089306L;
      super(b<"k">(18165, 1474130838535791819L ^ var1), SubCategories.T(), null, i, 4, null);
   }

   @Flow
   private final void W(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/MoveFix.txt]
   }

   @Flow(
      priority = 10
   )
   private final void N(KeyboardInputEvent var1) {
      long i = a ^ 84292200255082L;
      long j = i ^ 63068365560165L;
      long k = i ^ 5220904208472L;
      int l = xm.a<"m">(-1276612780020808952L, i);

      boolean flag;
      label22: {
         try {
            flag = U;
            if (l == 0) {
               break label22;
            }

            if (!U) {
               return;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -1267627751937217971L, i);
         }

         flag = false;
      }

      U = flag;
      float f = lz.l(j).input.getMoveVector().y;
      float f1 = lz.l(j).input.getMoveVector().x;
      float f2 = (lz.l(j).getYRot() - kk.Q.A(k)) * (float) (Math.PI / 180.0);
      float f3 = (float)Math.cos(f2);
      float f4 = (float)Math.sin(f2);
      ClientInput clientinput = lz.l(j).input;
      Intrinsics.checkNotNull(clientinput, b<"k">(4490, 2449513810349974638L ^ i));
      ((ClientInputAccessor)clientinput).setMoveVector(new Vec2(MathKt.roundToInt(f1 * f3 - f * f4), MathKt.roundToInt(f * f3 + f1 * f4)));
   }

   static {
      long i1 = a ^ 3101647020741L;
      long j1 = i1 ^ 65264531839583L;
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
      String s = "<encrypted string table #1 — raw/blobs/MoveFix/1.txt>";
      int l = 694 /* encrypted table #0, raw/blobs/MoveFix/0.txt */;
      char c0 = ' ';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = b(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            c = astring;
            d = new String[2];
            C = new MoveFix(j1);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 6820;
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
            throw new RuntimeException("su/catlean/b1", exception);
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
         d[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = b(i, j);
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
         throw new RuntimeException("su/catlean/b1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
