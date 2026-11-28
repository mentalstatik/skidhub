package su.catlean.module.world;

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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.ii;
import su.catlean.module.Module;

public final class AutoEnderChest extends Module {
   @NotNull
   public static final AutoEnderChest a;
   static final KProperty[] y;
   @NotNull
   private static final BoolSetting X;
   @Nullable
   private static BlockPos O;
   @NotNull
   private static final ii C;
   private static final long c = xf.a(-7610702795590720938L, 738970842336336120L, MethodHandles.lookup().lookupClass()).a(249661551971041L);
   private static final String[] d;
   private static final String[] e;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;

   private AutoEnderChest(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 64362769730108L;
      super(b<"h">(27569, 7641926079210826827L ^ var1), SubCategories.l(), null, ix, 4, null);
   }

   private final boolean S(int var1, int var2, byte var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ c;
      long jx = ix ^ 102175592376124L;
      return (Boolean)X.p(this, jx, y[0]);
   }

   @Override
   public void D(int var1, int var2) {
      long ix = (long)var1 << 32 | (long)var2 << 32 >>> 32;
      long jx = ix ^ 55376193214489L;
      long k = ix ^ 82001438350965L;
      xm.a<"m">(3434567252463946017L, ix);
      O = BlockPos.containing((Position)this.h((Entity)lz.l(jx), k));

      try {
         if (xm.a<"m">(3390534974948200519L, ix) != 0) {
            xm.a<"m">(new int[1], 3458060968092825955L, ix);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 3412329013473421624L, ix);
      }
   }

   @Flow
   public final void V(@NotNull PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoEnderChest.txt]
   }

   private final void y(long var1, double var3, float var5) {
      var1 = c ^ var1;
      long ix = var1 ^ 136965106880097L;
      long i1 = var1 ^ 133804344259061L;
      int jx = (int)((var1 ^ 133804344259061L) >>> 32);
      int k = (int)((var1 ^ 133804344259061L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      Packet packet = (Packet)(
         new PosRot(lz.l(ix).getX(), lz.l(ix).getY() + var3, lz.l(ix).getZ(), lz.l(ix).getYRot(), var5, false, lz.l(ix).horizontalCollision)
      );
      lh.r(jx, packet, k, l);
   }

   private static final Packet Q(BlockPos var0, int var1) {
      long ix = c ^ 42871167196626L;
      int jx = (int)((ix ^ 6754246199046L) >>> 32);
      int k = (int)((ix ^ 6754246199046L) << 32 >>> 32);
      return (Packet)(
         new ServerboundUseItemOnPacket(
            InteractionHand.MAIN_HAND, new BlockHitResult(n0.V(jx, var0, k).add(0.0, -0.5, 0.0), Direction.UP, var0.below(), false), var1
         )
      );
   }

   static {
      long l1 = c ^ 2913536862122L;
      long i2 = l1 ^ 103415837229632L;
      long j2 = l1 ^ 114885307043350L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int j1 = 0;
      String s1 = "\u00d2\u00ba\u00fbt\u0004R\u000e\u00a2V\u00d4}\u00cd$'m\u00de\u00a8\u0083fb\u00a6:h\u00c7\u0018;|_v{pI^U\u0087\u00d8\u00bf\u00fap[\u0087i\u001b!R\u00b4}I\u00cb\u0010\u00f4\u00f5P[\u00a6\u00f8\u009c\u009aS1\u00a1g\u0094,\u0013+ ]e\u008b\u001c\u0093#\u009f\u0013\u00f1\u001a\u001a\u00ce\u00e7\u00bb\u00d54\u00e8\u0010\u001f\u0016\u00e7\u0003\u008dy\u00c8\u0003\u00ba\u00dd\u00e6\u00eb~\u0093\u0018iH\u0098\u009e\u00bc<\u007f\u00c0+\u0012\u00e8\u00d4\u00df\u00032\u000f0\u0097\"(\u0093c)\u00cf";
      int k1 = "\u00d2\u00ba\u00fbt\u0004R\u000e\u00a2V\u00d4}\u00cd$'m\u00de\u00a8\u0083fb\u00a6:h\u00c7\u0018;|_v{pI^U\u0087\u00d8\u00bf\u00fap[\u0087i\u001b!R\u00b4}I\u00cb\u0010\u00f4\u00f5P[\u00a6\u00f8\u009c\u009aS1\u00a1g\u0094,\u0013+ ]e\u008b\u001c\u0093#\u009f\u0013\u00f1\u001a\u001a\u00ce\u00e7\u00bb\u00d54\u00e8\u0010\u001f\u0016\u00e7\u0003\u008dy\u00c8\u0003\u00ba\u00dd\u00e6\u00eb~\u0093\u0018iH\u0098\u009e\u00bc<\u007f\u00c0+\u0012\u00e8\u00d4\u00df\u00032\u000f0\u0097\"(\u0093c)\u00cf"
         .length();
      char c0 = 24;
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
                     d = astring;
                     e = new String[7];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int jx = 0;
                     String s = "\u009fO\u0004nAx\u0002>\u00bb \u0098\u00caTK\u00a3\u00f3\u00dc\u00b2Ts\u00b4\n\u0083\u001e";
                     int k = "\u009fO\u0004nAx\u0002>\u00bb \u0098\u00caTK\u00a3\u00f3\u00dc\u00b2Ts\u00b4\n\u0083\u001e".length();
                     byte b0 = 0;

                     do {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        l2 = jx++;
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

                     h = along;
                     i = new Integer[3];
                     KProperty[] akproperty = new KProperty[]{
                        new PropertyReference1Impl(AutoEnderChest.class, b<"h">(16402, 3837925638076695156L ^ l1), b<"h">(22837, 2118016835511360338L ^ l1), 0)
                     };
                     y = akproperty;
                     a = new AutoEnderChest(j2);
                     X = SettingFactory.r(a, b<"h">(30663, 6544644170546853286L ^ l1), true, null, null, c<"s">(14787, 8955478388135325273L ^ l1), i2, null);
                     C = new ii();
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

                  s1 = "A\u00be\u0004m\b\u00a8 \u00de\u001bC\u0016\u0017ss>,\u0010\r\u00f2)\u00aeG\u00cf4\u00166\u00eb:\u00b5R\u0098i\u00b1";
                  k1 = "A\u00be\u0004m\b\u00a8 \u00de\u001bC\u0016\u0017ss>,\u0010\r\u00f2)\u00aeG\u00cf4\u00166\u00eb:\u00b5R\u0098i\u00b1".length();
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
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < jx - 2) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 11840;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/jd", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[ix].getBytes("ISO-8859-1");
         e[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = b(ix, jx);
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
         throw new RuntimeException("su/catlean/jd" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 15289;
      if (i[ix] == null) {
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
         long jx = h[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])j.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/jd", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         i[ix] = k;
      }

      return i[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = c(ix, jx);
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
         throw new RuntimeException("su/catlean/jd" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
