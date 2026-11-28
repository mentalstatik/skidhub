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
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.EventPlayerTravel;
import su.catlean.event.events.player.EventPostPlayerTravel;
import su.catlean.event.events.player.JumpEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.UpdateCrosshairTarget;
import su.catlean.game.v1;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class AimRotation extends Module {
   @NotNull
   public static final AimRotation W;
   @NotNull
   private static v1 T;
   @NotNull
   private static v1 H;
   private static final long a = xf.a(-2487933839337001118L, 6793235835288965603L, MethodHandles.lookup().lookupClass()).a(63370300154542L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private AimRotation(long var1, short var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ a;
      long j = ix ^ 22044922897932L;
      super(b<"i">(7162, 6626801640395962491L ^ ix), SubCategories.M(), null, j, 4, null);
   }

   @NotNull
   public final v1 X() {
      return T;
   }

   public final void K(long var1, @NotNull v1 var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, b<"i">(26008, 5127608350040450196L ^ var1));
      T = var3;
   }

   @Override
   public void D(int param1, int param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AimRotation.txt]
   }

   @Override
   public void P(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AimRotation.txt]
   }

   @Flow
   private final void y(PlayerUpdateEvent var1) {
      long ix = a ^ 39484333662500L;
      long j = ix ^ 27374342914415L;
      n8.D.v(T, j, 0);
   }

   @Flow
   private final void O(JumpEvent var1) {
      var1.setYaw(T.V());
      var1.cancel();
   }

   @Flow
   public final void R(@NotNull EventPlayerTravel var1) {
      long ix = a ^ 12780878962838L;
      long j = ix ^ 31507760349090L;
      long k = ix ^ 50198933219921L;
      boolean flag1 = xm.a<"m">(-8583130237424812039L, ix);
      Intrinsics.checkNotNullParameter(var1, "e");
      H = new v1(lz.l(j).getYRot(), lz.l(j).getXRot(), false, k, null, c<"u">(3911, 7699301507625377397L ^ ix), null);
      lz.l(j).setYRot(T.V());
      boolean flag = flag1;
      lz.l(j).setXRot(T.a());
      if (!flag) {
         int l = xm.a<"m">(-8625125919567298986L, ix);
         xm.a<"m">(++l, -8594781535247334995L, ix);
      }
   }

   @Flow
   public final void X(@NotNull EventPostPlayerTravel param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AimRotation.txt]
   }

   @Flow
   private final void a(UpdateCrosshairTarget param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AimRotation.txt]
   }

   static {
      long i2 = a ^ 121368880316266L;
      long j2 = (i2 ^ 46445550582502L) >>> 16;
      int k2 = (int)((i2 ^ 46445550582502L) << 48 >>> 48);
      long l2 = i2 ^ 79553442248109L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(i2 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int k1 = 0;
      String s1 = "\u00acx\u008b4\u00e2x\u00ca\u00ea\u00c93\u0014'\u0003\u00eat'\u0018\u00cf\u00063\u00b1\u0082@9\u008fU\u009c\u00d6{\u00c9x5\u0017\u00e0\u00dc\u00db\u00a9\u008a\u009cT\u0094";
      int l1 = "\u00acx\u008b4\u00e2x\u00ca\u00ea\u00c93\u0014'\u0003\u00eat'\u0018\u00cf\u00063\u00b1\u0082@9\u008fU\u009c\u00d6{\u00c9x5\u0017\u00e0\u00dc\u00db\u00a9\u008a\u009cT\u0094"
         .length();
      char c0 = 16;
      int j1 = -1;

      while (true) {
         byte[] abyte2 = cipher1.doFinal(s1.substring(++j1, j1 + c0).getBytes("ISO-8859-1"));
         String s2 = b(abyte2).intern();
         int i3 = -1;
         astring[k1++] = s2;
         if ((j1 += c0) >= l1) {
            c = astring;
            d = new String[2];
            i = new HashMap(13);
            Cipher cipher;
            cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte3 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int ix = 1; ix < 8; ix++) {
               abyte3[ix] = (byte)(i2 << ix * 8 >>> 56);
            }

            cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
            long[] along = new long[2];
            int j = 0;
            String s = "\u00e0]\u008dI\u0096F\u00b7\u00b6AC\u00bc\u00f1\u00be8\u0092u";
            int k = "\u00e0]\u008dI\u0096F\u00b7\u00b6AC\u00bc\u00f1\u00be8\u0092u".length();
            byte b0 = 0;

            do {
               i3 = b0;
               b0 += 8;
               byte[] abyte = s.substring(i3, b0).getBytes("ISO-8859-1");
               i3 = j++;
               long l = (abyte[0] & 255L) << 56
                  | (abyte[1] & 255L) << 48
                  | (abyte[2] & 255L) << 40
                  | (abyte[3] & 255L) << 32
                  | (abyte[4] & 255L) << 24
                  | (abyte[5] & 255L) << 16
                  | (abyte[6] & 255L) << 8
                  | abyte[7] & 255L;
               byte[] abyte1 = cipher.doFinal(
                  new byte[]{
                     (byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l
                  }
               );
               long j3 = (abyte1[0] & 255L) << 56
                  | (abyte1[1] & 255L) << 48
                  | (abyte1[2] & 255L) << 40
                  | (abyte1[3] & 255L) << 32
                  | (abyte1[4] & 255L) << 24
                  | (abyte1[5] & 255L) << 16
                  | (abyte1[6] & 255L) << 8
                  | abyte1[7] & 255L;
               byte b1 = -1;
               along[i3] = j3;
            } while (b0 < k);

            g = along;
            h = new Integer[2];
            W = new AimRotation(j2, (short)k2);
            T = new v1(0.0F, 0.0F, false, l2, null, c<"u">(8199, 4558387940754894536L ^ i2), null);
            H = new v1(0.0F, 0.0F, false, l2, null, c<"u">(8199, 4558387940754894536L ^ i2), null);
            return;
         }

         c0 = s1.charAt(j1);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 9740;
      if (d[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/r5", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[ix].getBytes("ISO-8859-1");
         d[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = b(ix, j);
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
         throw new RuntimeException("su/catlean/r5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 22709;
      if (h[ix] == null) {
         byte[] abyte = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long j = g[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])i.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/r5", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = c(ix, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/r5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
