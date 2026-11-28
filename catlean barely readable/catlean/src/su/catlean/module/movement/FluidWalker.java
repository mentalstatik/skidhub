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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.material.Fluid;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.EntityPushEvent;
import su.catlean.event.events.player.PushOutOfBlocksEvent;
import su.catlean.event.events.world.WaterPushEvent;
import su.catlean.module.Module;

public final class FluidWalker extends Module {
   @NotNull
   public static final FluidWalker F;
   static final KProperty[] Y;
   @NotNull
   private static final BoolSetting S;
   @NotNull
   private static final BoolSetting J;
   @NotNull
   private static final BoolSetting T;
   @NotNull
   private static final BoolSetting y;
   private static final long a = xf.a(-5913476840252443067L, -5991280082327269296L, MethodHandles.lookup().lookupClass()).a(35250209521035L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private FluidWalker(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 58508226945025L;
      super(b<"j">(29258, 7492839499468677865L ^ var1), SubCategories.T(), null, ix, 4, null);
   }

   private final boolean L(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 45091111768871L;
      return (Boolean)S.p(this, ix, Y[0]);
   }

   private final void z(boolean var1, byte var2, long var3) {
      long ix = ((long)var2 << 56 | var3 << 8 >>> 8) ^ a;
      long j = ix ^ 71766883333843L;
      S.E(this, j, Y[0], var1);
   }

   private final boolean G(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 102022867188079L;
      return (Boolean)J.p(this, ix, Y[1]);
   }

   private final void b(long var1, boolean var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 62982295300773L;
      J.E(this, ix, Y[1], var3);
   }

   private final boolean O(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 7213064630699L;
      return (Boolean)T.p(this, ix, Y[2]);
   }

   private final void P(long var1, boolean var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 128159922355438L;
      T.E(this, ix, Y[2], var3);
   }

   private final boolean w(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 40749250614846L;
      return (Boolean)y.p(this, ix, Y[3]);
   }

   private final void x(int var1, long var2, boolean var4) {
      long ix = ((long)var1 << 32 | var2 << 32 >>> 32) ^ a;
      long j = ix ^ 8278817124728L;
      y.E(this, j, Y[3], var4);
   }

   @Flow
   private final void s(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/FluidWalker.txt]
   }

   @Flow
   private final void i(WaterPushEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/FluidWalker.txt]
   }

   @Flow
   private final void b(PushOutOfBlocksEvent var1) {
      long ix = a ^ 45615743837066L;
      long j = ix ^ 78969696428361L;

      try {
         if (this.L(j)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 3606756041625837090L, ix);
      }
   }

   @Flow
   private final void U(EntityPushEvent var1) {
      long ix = a ^ 114439200481581L;
      long j = ix ^ 126934639397286L;

      try {
         if (this.G(j)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -5716610632656380795L, ix);
      }
   }

   private final boolean n(long param1, Fluid param3, BlockPos param4, Direction param5, short param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/FluidWalker.txt]
   }

   static {
      long l1 = a ^ 69089662712663L;
      long i2 = l1 ^ 100827031206102L;
      long j2 = l1 ^ 104712352777547L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[20];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/FluidWalker/1.txt>";
      int k1 = 2391 /* encrypted table #0, raw/blobs/FluidWalker/0.txt */;
      char c0 = ' ';
      int k2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((k2 += c0) >= k1) {
                     c = astring;
                     d = new String[20];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int j = 0;
                     String s = "\u00b9GE\u001a\u0015\u00c5\u00a28\u00d5\u00ab\u00e01\u00dd\u00f19g^\u00f3\u0097<\u00aci\u0013j";
                     int k = "\u00b9GE\u001a\u0015\u00c5\u00a28\u00d5\u00ab\u00e01\u00dd\u00f19g^\u00f3\u0097<\u00aci\u0013j".length();
                     byte b0 = 0;

                     do {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        l2 = j++;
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
                              (byte)(l >>> 56),
                              (byte)(l >>> 48),
                              (byte)(l >>> 40),
                              (byte)(l >>> 32),
                              (byte)(l >>> 24),
                              (byte)(l >>> 16),
                              (byte)(l >>> 8),
                              (byte)l
                           }
                        );
                        long i3 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b1 = -1;
                        along[l2] = i3;
                     } while (b0 < k);

                     g = along;
                     h = new Integer[3];
                     KProperty[] akproperty = new KProperty[]{
                        new MutablePropertyReference1Impl(FluidWalker.class, b<"j">(21101, 380383932468914798L ^ l1), b<"j">(29743, 7121999424418335786L ^ l1), 0),
                        new MutablePropertyReference1Impl(FluidWalker.class, b<"j">(29301, 8900118715438156396L ^ l1), b<"j">(1517, 2709649673320840694L ^ l1), 0),
                        new MutablePropertyReference1Impl(FluidWalker.class, b<"j">(2079, 8351532308762734599L ^ l1), b<"j">(26721, 7036388265973567594L ^ l1), 0),
                        new MutablePropertyReference1Impl(FluidWalker.class, b<"j">(20240, 6131876574089082653L ^ l1), b<"j">(10654, 208995006265004439L ^ l1), 0)
                     };
                     Y = akproperty;
                     F = new FluidWalker(i2);
                     S = SettingFactory.r(F, b<"j">(1193, 2912053078670425267L ^ l1), true, null, null, c<"q">(6258, 7181492688642737468L ^ l1), j2, null);
                     J = SettingFactory.r(F, b<"j">(11025, 8336136160611930897L ^ l1), true, null, null, c<"q">(12942, 6974480421301956545L ^ l1), j2, null);
                     T = SettingFactory.r(F, b<"j">(30394, 465629783292300987L ^ l1), true, null, null, c<"q">(12942, 6974480421301956545L ^ l1), j2, null);
                     y = SettingFactory.r(F, b<"j">(1789, 9139059100391522037L ^ l1), true, null, null, c<"q">(12942, 6974480421301956545L ^ l1), j2, null);
                     return;
                  }

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k2 += c0) < k1) {
                     c0 = s1.charAt(k2);
                     continue label45;
                  }

                  s1 = "\u00f5\u00e2\u00ea\r\u00b42\u0011\u00f6\u0082!N|\"\u00d1\u008c\u00e6\u0018\u0086v\u00a7\u00f0j\u00a8\u001cGP\u00efqG\u00b4\u00be\u00ab\u00a4u\"0\u0087S\u00b5@'";
                  k1 = "\u00f5\u00e2\u00ea\r\u00b42\u0011\u00f6\u0082!N|\"\u00d1\u008c\u00e6\u0018\u0086v\u00a7\u00f0j\u00a8\u001cGP\u00efqG\u00b4\u00be\u00ab\u00a4u\"0\u0087S\u00b5@'"
                     .length();
                  c0 = 16;
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            l2 = 0;
         }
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 4896;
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
            throw new RuntimeException("su/catlean/bu", exception);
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
         throw new RuntimeException("su/catlean/bu" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 13927;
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
            throw new RuntimeException("su/catlean/bu", exception);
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
         throw new RuntimeException("su/catlean/bu" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
