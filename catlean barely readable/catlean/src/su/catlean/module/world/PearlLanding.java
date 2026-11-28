package su.catlean.module.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.world.AfterEntitySpawn;
import su.catlean.model.ii;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class PearlLanding extends Module {
   @NotNull
   public static final PearlLanding j;
   static final KProperty[] D;
   @NotNull
   private static final BoolSetting C;
   @NotNull
   private static final EnumSetting d;
   @NotNull
   private static final ii e;
   @Nullable
   private static BlockPos G;
   private static int v;
   private static int T;
   @NotNull
   private static final HashMap X;
   private static final long a = xf.a(5049867908144288118L, 5993113349928829268L, MethodHandles.lookup().lookupClass()).a(1897347074862L);
   private static final String[] c;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] n;
   private static final Map o;
   private static final long p;

   private PearlLanding(int var1, char var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 90292390525804L;
      super(b<"j">(8474, 7610839597724306442L ^ ix), SubCategories.h(), null, jx, 4, null);
   }

   private final boolean U(char var1, int var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 131251482043068L;
      return (Boolean)C.p(this, jx, D[0]);
   }

   private final uv H(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 139219283610080L;
      return (uv)d.p(this, ix, D[1]);
   }

   @Flow
   private final void l(AfterEntitySpawn var1) {
      long ix = a ^ 75972104235174L;
      long jx = ix ^ 31577986000057L;

      try {
         if (var1.getEntity() instanceof ThrownEnderpearl) {
            lz.M(jx).players().stream().min(Comparator.comparingDouble(PearlLanding::T)).ifPresent(PearlLanding::B);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -673273712726720418L, ix);
      }
   }

   @Flow(
      priority = -10
   )
   private final void m(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/PearlLanding.txt]
   }

   private final float F(BlockPos param1, float param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/PearlLanding.txt]
   }

   private final BlockPos N(float var1, float var2, long var3) {
      var3 = a ^ var3;
      long ix = var3 ^ 139477406853399L;
      long jx = var3 ^ 90130497270100L;
      long k = var3 ^ 113117082570796L;
      Vec3 vec3 = lz.l(jx).getEyePosition();
      Intrinsics.checkNotNullExpressionValue(vec3, b<"j">(31988, 7052707176836959866L ^ var3));
      return this.i(vec3, this.T(var2, var1, ix), k);
   }

   private final BlockPos i(Vec3 param1, Vec3 param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/PearlLanding.txt]
   }

   private final Vec3 D(Vec3 var1, long var2, Vec3 var4) {
      var2 = a ^ var2;
      long ix = var2 ^ 73658443477109L;

      Vec3 vec3;
      double d0;
      label17: {
         try {
            vec3 = var1;
            if (lz.M(ix).getBlockState(BlockPos.containing((Position)var4)).getBlock() instanceof LiquidBlock) {
               d0 = 0.8;
               break label17;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 2478197391432881298L, var2);
         }

         d0 = 0.99;
      }

      vec3 = vec3.scale(d0);
      Intrinsics.checkNotNullExpressionValue(vec3, b<"j">(15264, 3830907652659998042L ^ var2));
      return vec3;
   }

   private final Vec3 T(float param1, float param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/PearlLanding.txt]
   }

   private static final double N(AfterEntitySpawn var0, AbstractClientPlayer var1) {
      long ix = a ^ 38260665479177L;
      long jx = ix ^ 2850937347874L;
      return var1.distanceToSqr(j.h(var0.getEntity(), jx));
   }

   private static final double T(Function1 var0, Object var1) {
      return ((Number)var0.invoke(var1)).doubleValue();
   }

   private static final Unit F(AfterEntitySpawn param0, AbstractClientPlayer param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/PearlLanding.txt]
   }

   private static final void B(Function1 var0, Object var1) {
      var0.invoke(var1);
   }

   private static final Unit k(v1 var0) {
      long ix = a ^ 75903212681565L;
      long jx = ix ^ 122055530716134L;
      long j1 = ix ^ 27188357803918L;
      int k = (int)((ix ^ 27188357803918L) >>> 32);
      int l = (int)((ix ^ 27188357803918L) << 32 >>> 48);
      int i1 = (int)(j1 << 48 >>> 48);
      y6.x(InteractionHand.MAIN_HAND, var0.V(), var0.a(), jx);
      Packet packet = (Packet)(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
      lh.r(k, packet, l, i1);
      return Unit.INSTANCE;
   }

   private static final Unit E(v1 var0) {
      long ix = a ^ 97901498533007L;
      int jx = (int)((ix ^ 93169643683833L) >>> 32);
      int k = (int)((ix ^ 93169643683833L) << 32 >>> 32);
      long l = ix ^ 105794755042443L;
      p2 p2 = p2.N;
      Item item = Items.ENDER_PEARL;
      Intrinsics.checkNotNullExpressionValue(Items.ENDER_PEARL, b<"j">(2955, 368775277825959318L ^ ix));
      p2.T(item, j.H(l), PearlLanding::k, jx, k);
      return Unit.INSTANCE;
   }

   static {
      long j2 = a ^ 52533452779237L;
      long i5 = j2 ^ 50073374193161L;
      int k2 = (int)((j2 ^ 50073374193161L) >>> 32);
      int l2 = (int)((j2 ^ 50073374193161L) << 32 >>> 48);
      int i3 = (int)(i5 << 48 >>> 48);
      long j3 = j2 ^ 79242757153664L;
      long k3 = j2 ^ 66728469766117L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k1 = 1; k1 < 8; k1++) {
         abyte4[k1] = (byte)(j2 << k1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[23];
      int l1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/PearlLanding/1.txt>";
      int i2 = 3362 /* encrypted table #0, raw/blobs/PearlLanding/0.txt */;
      char c0 = '(';
      int l3 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++l3, l3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte3).intern();
            switch (b1) {
               case 0:
                  astring[l1++] = s3;
                  if ((l3 += c0) >= i2) {
                     c = astring;
                     g = new String[23];
                     o = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int k = 1; k < 8; k++) {
                        abyte4[k] = (byte)(j2 << k * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[8];
                     int l = 0;
                     String s = "%\u0004\u0003]P\u00a8\u00cf\u00fe\u00f9\u00c8\nK\u0007n\u009b&\u0086l\u0098\u0095\n\u00aa\u0010\u00fc\u00e4B\u00f0\u00d6\u00f4\u000e\u00adim\u00bafR\u00ddZ\u009b\u00e5\u00a9\u0003\u00973Od\u0001m";
                     int i1 = "%\u0004\u0003]P\u00a8\u00cf\u00fe\u00f9\u00c8\nK\u0007n\u009b&\u0086l\u0098\u0095\n\u00aa\u0010\u00fc\u00e4B\u00f0\u00d6\u00f4\u000e\u00adim\u00bafR\u00ddZ\u009b\u00e5\u00a9\u0003\u00973Od\u0001m"
                        .length();
                     byte b0 = 0;

                     label46:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int i4 = l++;
                        long j4 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b5 = -1;

                        while (true) {
                           long j1 = j4;
                           byte[] abyte2 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(j1 >>> 56),
                                 (byte)(j1 >>> 48),
                                 (byte)(j1 >>> 40),
                                 (byte)(j1 >>> 32),
                                 (byte)(j1 >>> 24),
                                 (byte)(j1 >>> 16),
                                 (byte)(j1 >>> 8),
                                 (byte)j1
                              }
                           );
                           long l4 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           switch (b5) {
                              case 0:
                                 along1[i4] = l4;
                                 if (b0 >= i1) {
                                    i = along;
                                    n = new Integer[8];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte4[ix] = (byte)(j2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long jx = -6146827665827036162L;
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
                                    long k4 = (abyte[0] & 255L) << 56
                                       | (abyte[1] & 255L) << 48
                                       | (abyte[2] & 255L) << 40
                                       | (abyte[3] & 255L) << 32
                                       | (abyte[4] & 255L) << 24
                                       | (abyte[5] & 255L) << 16
                                       | (abyte[6] & 255L) << 8
                                       | abyte[7] & 255L;
                                    byte b4 = -1;
                                    p = k4;
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          PearlLanding.class, b<"j">(18116, 3222089351777108667L ^ j2), b<"j">(2602, 7804665614256115290L ^ j2), 0
                                       ),
                                       new PropertyReference1Impl(
                                          PearlLanding.class, b<"j">(2597, 7668467334493900372L ^ j2), b<"j">(13040, 6233216448483407501L ^ j2), 0
                                       )
                                    };
                                    D = akproperty;
                                    j = new PearlLanding(k2, (char)l2, i3);
                                    C = SettingFactory.r(j, b<"j">(23935, 5626250303701866764L ^ j2), false, null, null, c<"q">(18266, 8528900935912444696L ^ j2), k3, null);
                                    d = SettingFactory.P(
                                       j,
                                       b<"j">(18396, 4082870937734562728L ^ j2),
                                       uv.SILENT_FULL,
                                       j3,
                                       null,
                                       null,
                                       c<"q">(14259, 5240631935982511088L ^ j2),
                                       null
                                    );
                                    e = new ii();
                                    X = new HashMap();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = l4;
                                 if (b0 < i1) {
                                    continue label46;
                                 }

                                 s = "\u00b6\u00a7O\u00e6\u00d8\u0088\u00b8+\u00ee`\u009e?:\u001e(\u00ea";
                                 i1 = "\u00b6\u00a7O\u00e6\u00d8\u0088\u00b8+\u00ee`\u009e?:\u001e(\u00ea".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte1 = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i4 = l++;
                           j4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           b5 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(l3);
                  break;
               default:
                  astring[l1++] = s3;
                  if ((l3 += c0) < i2) {
                     c0 = s1.charAt(l3);
                     continue label64;
                  }

                  s1 = "\u0080\u0090L\u00can}1\u0013[f\u00b0w\u00d8\u009f`E_\u00fa\u00b3\u00c3\u0002/`\u00cf1\u0095V4\u00f5^0A\u00cc\u0006\u00ed\u00faW\u00a4\u00e95\u00db5pb\u009fl%,(Wm*{\u0097\u0012j\u00fd*\u00b7Ri\u00ec\u00fa\u00f4\bTr\u00d8\u00dee\u00ed6\u00070O\u0010\u009e.'\u00e7\u0012T2L\u0094N\u00bf.\u00fa";
                  i2 = "\u0080\u0090L\u00can}1\u0013[f\u00b0w\u00d8\u009f`E_\u00fa\u00b3\u00c3\u0002/`\u00cf1\u0095V4\u00f5^0A\u00cc\u0006\u00ed\u00faW\u00a4\u00e95\u00db5pb\u009fl%,(Wm*{\u0097\u0012j\u00fd*\u00b7Ri\u00ec\u00fa\u00f4\bTr\u00d8\u00dee\u00ed6\u00070O\u0010\u009e.'\u00e7\u0012T2L\u0094N\u00bf.\u00fa"
                     .length();
                  c0 = '0';
                  l3 = -1;
            }

            s2 = s1.substring(++l3, l3 + c0);
            b1 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 30206;
      if (g[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])h.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/r_", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[ix].getBytes("ISO-8859-1");
         g[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[ix];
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
         throw new RuntimeException("su/catlean/r_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 26048;
      if (n[ix] == null) {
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
         long jx = i[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])o.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               o.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/r_", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         n[ix] = k;
      }

      return n[ix];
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
         throw new RuntimeException("su/catlean/r_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
