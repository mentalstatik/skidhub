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
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShearsItem;
import net.minecraft.world.phys.EntityHitResult;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.game.oy;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class AutoShear extends Module {
   @NotNull
   public static final AutoShear e;
   static final KProperty[] O;
   @NotNull
   private static final EnumSetting u;
   @NotNull
   private static final IntSetting h;
   @NotNull
   private static final oy L;
   private static final long a = xf.a(-7754845347184987619L, 3211601534843815186L, MethodHandles.lookup().lookupClass()).a(156659337776610L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);

   private AutoShear(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 112601724524883L;
      super(b<"m">(30975, 7038275955162574643L ^ var1), SubCategories.h(), null, i, 4, null);
   }

   private final uv O(short var1, char var2, int var3) {
      long i = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long j = i ^ 116683011993664L;
      return (uv)u.p(this, j, O[0]);
   }

   private final void I(int var1, int var2, uv var3) {
      long i = ((long)var1 << 32 | (long)var2 << 32 >>> 32) ^ a;
      long j = i ^ 24075068652106L;
      u.E(this, j, O[0], var3);
   }

   private final int M(int var1, short var2, char var3) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long j = i ^ 90722990959578L;
      return ((Number)h.p(this, j, O[1])).intValue();
   }

   private final void m(short var1, int var2, long var3) {
      long i = ((long)var1 << 48 | var3 << 16 >>> 16) ^ a;
      long j = i ^ 4437970846645L;
      h.E(this, j, O[1], var2);
   }

   @Flow
   private final void Y(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoShear.txt]
   }

   private static final boolean P(ItemStack var0) {
      long i = a ^ 55185210601785L;
      Intrinsics.checkNotNullParameter(var0, b<"m">(2141, 1604725289381331236L ^ i));
      return var0.getItem() instanceof ShearsItem;
   }

   private static final Unit Y(Entity var0) {
      long i = a ^ 79155354007222L;
      long j = i ^ 59853910037967L;
      long k = i ^ 102856343515250L;
      EntityHitResult entityhitresult = new EntityHitResult(var0, var0.getBoundingBox().getCenter());
      lz.j(k).interact((Player)lz.l(j), var0, entityhitresult, InteractionHand.MAIN_HAND);
      lz.l(j).swing(InteractionHand.MAIN_HAND);
      return Unit.INSTANCE;
   }

   private static final Unit s(ga var0, Entity var1) {
      long i = a ^ 110959765698550L;
      long j1 = i ^ 80646821254738L;
      int j = (int)((i ^ 80646821254738L) >>> 48);
      int k = (int)((i ^ 80646821254738L) << 16 >>> 48);
      int l = (int)(j1 << 32 >>> 32);
      long i1 = i ^ 123014113390049L;
      p2.N.i(var0.S(), e.O((short)j, (char)k, l), i1, AutoShear::Y);
      return Unit.INSTANCE;
   }

   static {
      long l1 = a ^ 84486675565030L;
      long i2 = l1 ^ 2211683765949L;
      long j2 = l1 ^ 125314775408128L;
      long k2 = l1 ^ 135158765957941L;
      long i4 = l1 ^ 139046391718647L;
      int l2 = (int)((l1 ^ 139046391718647L) >>> 48);
      int i3 = (int)((l1 ^ 139046391718647L) << 16 >>> 32);
      int j3 = (int)(i4 << 48 >>> 48);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[11];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/AutoShear/1.txt>";
      int k1 = 1089 /* encrypted table #0, raw/blobs/AutoShear/0.txt */;
      char c0 = '0';
      int k3 = -1;

      label47:
      while (true) {
         String s2 = s1.substring(++k3, k3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((k3 += c0) >= k1) {
                     c = astring;
                     d = new String[11];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int j = 0;
                     String s = "\u00d62z\b\u00f2v\u00d1\u00ab\u00f4\u0005\u00fa\u00c3C'\u00da/T\u008a;\u00a1|\u0005\u00ddC";
                     int k = "\u00d62z\b\u00f2v\u00d1\u00ab\u00f4\u0005\u00fa\u00c3C'\u00da/T\u008a;\u00a1|\u0005\u00ddC".length();
                     byte b0 = 0;

                     do {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        int l3 = j++;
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
                        long j4 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;
                        along[l3] = j4;
                     } while (b0 < k);

                     KProperty[] akproperty = new KProperty[]{
                        new MutablePropertyReference1Impl(AutoShear.class, b<"m">(31075, 2850954032793979076L ^ l1), b<"m">(22325, 4287912387712132756L ^ l1), 0),
                        new MutablePropertyReference1Impl(AutoShear.class, b<"m">(8927, 8091076025203643261L ^ l1), b<"m">(14858, 2709368523739515823L ^ l1), 0)
                     };
                     O = akproperty;
                     e = new AutoShear(k2);
                     u = SettingFactory.P(e, b<"m">(8186, 3781518258883587665L ^ l1), uv.SILENT_FULL, i2, null, null, (int)along[2], null);
                     h = SettingFactory.i(e, j2, b<"m">(21419, 1102132008131961352L ^ l1), 0, new IntRange(0, (int)along[1]), null, null, (int)along[0], null);
                     L = new oy((short)l2, i3, (char)j3);
                     return;
                  }

                  c0 = s1.charAt(k3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k3 += c0) < k1) {
                     c0 = s1.charAt(k3);
                     continue label47;
                  }

                  s1 = "\u0015Z0\u00f95\u00b6\u00a55d!\\ka\u00e6N\u00ca\n\u008b\u00f2\u00fe\u00135\u0083F\u00df\u00ce0\u00d1z\u00e4\u00b4\u00d3\u007fB-&\u00de\u0016\u001c\u00d7\u0010\u00a6\u0086\u00b6\u0018gP\u00c4\u0081\u000e\u0012\u0088\u008f\u00af\u00bfn\u00ca";
                  k1 = "\u0015Z0\u00f95\u00b6\u00a55d!\\ka\u00e6N\u00ca\n\u008b\u00f2\u00fe\u00135\u0083F\u00df\u00ce0\u00d1z\u00e4\u00b4\u00d3\u007fB-&\u00de\u0016\u001c\u00d7\u0010\u00a6\u0086\u00b6\u0018gP\u00c4\u0081\u000e\u0012\u0088\u008f\u00af\u00bfn\u00ca"
                     .length();
                  c0 = '(';
                  k3 = -1;
            }

            s2 = s1.substring(++k3, k3 + c0);
            b1 = 0;
         }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 11546;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/rn", exception);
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
         throw new RuntimeException("su/catlean/rn" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
