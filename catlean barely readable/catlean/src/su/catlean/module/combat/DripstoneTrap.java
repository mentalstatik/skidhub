package su.catlean.module.combat;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.game.oy;
import su.catlean.model.p8;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class DripstoneTrap extends Module {
   @NotNull
   public static final DripstoneTrap T;
   static final KProperty[] d;
   @NotNull
   private static final IntSetting B;
   @NotNull
   private static final EnumSetting H;
   @NotNull
   private static final BoolSetting I;
   @NotNull
   private static oy u;
   @NotNull
   private static oy v;
   private static final long a = xf.a(303908378245350005L, -2522788779675921946L, MethodHandles.lookup().lookupClass()).a(62145104964548L);
   private static final String[] c;
   private static final String[] e;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;

   private DripstoneTrap(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 19635486796116L;
      super(b<"s">(17755, 2941438576089307150L ^ var1), SubCategories.s(), null, ix, 4, null);
   }

   private final int r(int var1, short var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 123292025586247L;
      return ((Number)B.p(this, jx, d[0])).intValue();
   }

   private final void S(long var1, int var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 4520755959647L;
      B.E(this, ix, d[0], var3);
   }

   private final uv a(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 4111798993730L;
      return (uv)H.p(this, ix, d[1]);
   }

   private final void X(uv var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 46995576657367L;
      H.E(this, ix, d[1], var1);
   }

   private final boolean q(long var1, char var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 2224568959132L;
      return (Boolean)I.p(this, jx, d[2]);
   }

   private final void w(short var1, int var2, boolean var3, char var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      long jx = ix ^ 93421429102189L;
      I.E(this, jx, d[2], var3);
   }

   @Flow
   private final void o(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/DripstoneTrap.txt]
   }

   private final boolean q(BlockPos var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 72595063964768L;
      long jx = var2 ^ 131570862536378L;
      long k = var2 ^ 65148599586487L;
      long j2 = var2 ^ 80172866570379L;
      int l = (int)((var2 ^ 80172866570379L) >>> 32);
      int i1 = (int)((var2 ^ 80172866570379L) << 32 >>> 48);
      int j1 = (int)(j2 << 48 >>> 48);
      long k1 = var2 ^ 124470977287429L;
      long l1 = var2 ^ 114024965291123L;
      long i2 = var2 ^ 115957615540448L;
      String s1 = xm.a<"m">(-6743942295389922031L, var2);
      ga ga = p2.N.i(DripstoneTrap::j, k, this.a(ix));
      String s = s1;

      try {
         boolean flag = ga.b();
         if (s == null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception1) {
         throw xm.a<"m">(numberformatexception1, -6643243453599594317L, var2);
      }

      w4 w4 = w4.W;
      BlockPos blockpos = var1.below();
      Intrinsics.checkNotNullExpressionValue(blockpos, b<"s">(19180, 7500763236354145863L ^ var2));
      BlockHitResult blockhitresult = w4.a(
         w4,
         blockpos,
         -1,
         tm.Strict,
         i2,
         t2.ALL,
         (float)lz.l(k1).blockInteractionRange(),
         (float)lz.l(k1).blockInteractionRange(),
         null,
         c<"m">(13631, 6204333176326984012L ^ var2),
         null
      );

      try {
         if (var2 >= 0L && blockhitresult != null) {
            n8 n8 = n8.D;
            na na = v1.C;
            Vec3 vec3 = blockhitresult.getLocation();
            Intrinsics.checkNotNullExpressionValue(vec3, b<"s">(12718, 803667817206039810L ^ var2));
            n8.p(jx, new p8(l, (char)i1, na.x(vec3, l1), c<"m">(3548, 286536088920664489L ^ var2), DripstoneTrap::v, j1));
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -6643243453599594317L, var2);
      }

      return true;
   }

   private final void h(BlockPos var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 50864642700679L;
      long jx = var2 ^ 76558063571002L;
      double d0 = Random.Default.nextDouble() / 10.0 + 0.5;
      BlockHitResult blockhitresult = new BlockHitResult(new Vec3(var1.getX() + d0, var1.getY(), var1.getZ() + d0), Direction.DOWN, var1, false);
      lz.j(jx).useItemOn(lz.l(ix), InteractionHand.MAIN_HAND, blockhitresult);
      lz.l(ix).swing(InteractionHand.MAIN_HAND);
   }

   public final float N(byte var1, long var2, @NotNull BlockPos var4) {
      long ix = ((long)var1 << 56 | var2 << 8 >>> 8) ^ a;
      long jx = ix ^ 99946149630123L;
      int k = (int)((ix ^ 120337164154834L) >>> 32);
      int l = (int)((ix ^ 120337164154834L) << 32 >>> 32);
      String s1 = xm.a<"m">(-6357218019309971265L, ix);
      Intrinsics.checkNotNullParameter(var4, b<"s">(20031, 7189175517058875175L ^ ix));
      String s = s1;
      float f = (float)Math.abs(
         Mth.wrapDegrees(Math.toDegrees(Math.atan2(n0.V(k, var4, l).z - lz.l(jx).getZ(), n0.V(k, var4, l).x - lz.l(jx).getX())) - 90.0)
            - Mth.wrapDegrees(lz.l(jx).getYRot())
      );
      if (s == null) {
         int i1 = xm.a<"m">(-6393946066062995105L, ix);
         xm.a<"m">(++i1, -6363456555075162460L, ix);
      }

      return f;
   }

   private static final Unit g(Entry var0) {
      long ix = a ^ 28718650922256L;
      long jx = ix ^ 12133230401203L;
      T.h((BlockPos)var0.getKey(), jx);
      return Unit.INSTANCE;
   }

   private static final boolean j(ItemStack var0) {
      long ix = a ^ 84943276163391L;
      Intrinsics.checkNotNullParameter(var0, b<"s">(17596, 3621824320916645864L ^ ix));
      return Intrinsics.areEqual(var0.getItem(), Items.POINTED_DRIPSTONE);
   }

   private static final Packet z(BlockHitResult var0, int var1) {
      return (Packet)(new ServerboundUseItemOnPacket(InteractionHand.MAIN_HAND, var0, var1));
   }

   private static final Unit X(BlockPos param0, BlockHitResult param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/DripstoneTrap.txt]
   }

   private static final Unit v(ga var0, BlockPos var1, BlockHitResult var2) {
      long ix = a ^ 50142830225341L;
      long jx = ix ^ 116046442198299L;
      long k = ix ^ 35323450154256L;
      p2.N.i(var0.S(), T.a(jx), k, DripstoneTrap::X);
      return Unit.INSTANCE;
   }

   static {
      long l1 = a ^ 20792244077338L;
      long i2 = l1 ^ 99565922477307L;
      long j2 = l1 ^ 45587109819462L;
      long l4 = l1 ^ 42852215802033L;
      int k2 = (int)((l1 ^ 42852215802033L) >>> 48);
      int l2 = (int)((l1 ^ 42852215802033L) << 16 >>> 32);
      int i3 = (int)(l4 << 48 >>> 48);
      long j3 = l1 ^ 50782446049438L;
      long k3 = l1 ^ 91678255712718L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[19];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/DripstoneTrap/1.txt>";
      int k1 = 2202 /* encrypted table #0, raw/blobs/DripstoneTrap/0.txt */;
      char c0 = ' ';
      int l3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l3, l3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((l3 += c0) >= k1) {
                     c = astring;
                     e = new String[19];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[7];
                     int jx = 0;
                     String s = "\u00feC\u0090\u00aaE\u0089y;a\u0018\u00fd\u00f7\u00e44\u00ba\u00a8\u00a8@\u00cd\u00dc\u00d1\u00d5'R\u00c8\u0006\u00b5bW\u008a\u0010\u0097\u00e3\u009d\u0098\u00f2\u00a7O\u00d6^";
                     int k = "\u00feC\u0090\u00aaE\u0089y;a\u0018\u00fd\u00f7\u00e44\u00ba\u00a8\u00a8@\u00cd\u00dc\u00d1\u00d5'R\u00c8\u0006\u00b5bW\u008a\u0010\u0097\u00e3\u009d\u0098\u00f2\u00a7O\u00d6^"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int i4 = jx++;
                        long j4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = j4;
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
                           long k4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[i4] = k4;
                                 if (b0 >= k) {
                                    h = along;
                                    i = new Integer[7];
                                    KProperty[] akproperty = new KProperty[]{
                                       new MutablePropertyReference1Impl(
                                          DripstoneTrap.class, b<"s">(28154, 6498053239119056009L ^ l1), b<"s">(4204, 9012625020769890579L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          DripstoneTrap.class, b<"s">(8249, 6566243769701974337L ^ l1), b<"s">(3651, 8112703183413112629L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          DripstoneTrap.class, b<"s">(16533, 4027173268286710251L ^ l1), b<"s">(6515, 2435557263494674442L ^ l1), 0
                                       )
                                    };
                                    d = akproperty;
                                    T = new DripstoneTrap(k3);
                                    B = SettingFactory.i(
                                       T,
                                       j2,
                                       b<"s">(15340, 3688370166736902814L ^ l1),
                                       0,
                                       new IntRange(0, c<"m">(22644, 3795531733687429599L ^ l1)),
                                       null,
                                       null,
                                       c<"m">(11370, 2411110167379910080L ^ l1),
                                       null
                                    );
                                    H = SettingFactory.P(
                                       T,
                                       b<"s">(28465, 6123415926152924747L ^ l1),
                                       uv.SILENT_FULL,
                                       i2,
                                       null,
                                       null,
                                       c<"m">(26501, 842433617877915181L ^ l1),
                                       null
                                    );
                                    I = SettingFactory.r(T, b<"s">(12662, 7355336923705331725L ^ l1), true, null, null, c<"m">(20946, 7059623396556857471L ^ l1), j3, null);
                                    u = new oy((short)k2, l2, (char)i3);
                                    v = new oy((short)k2, l2, (char)i3);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = k4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "h\u0003V\u008f;\u00fdm\u00af2\u0016w\u001e\u00ebI\u00c2\u00f4";
                                 k = "h\u0003V\u008f;\u00fdm\u00af2\u0016w\u001e\u00ebI\u00c2\u00f4".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i4 = jx++;
                           j4 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b4 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(l3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l3 += c0) < k1) {
                     c0 = s1.charAt(l3);
                     continue label54;
                  }

                  s1 = "\u00b1\u00e5\u0091\u00bc\u008f\u00ea\u00e4\u00c6Z\u00db\u00b1\u00d0do\u009d\u008f\u00b9\u00ae]\u00f0&\u00b3\t\u0089*\nY\u0016\u00acx6t\u00a7i\u0001\u007f\u009a\u00ca\u0000\u00bc\u0010\tH]T\u0091'\u008aj\u0093vi\u0011\u00f8\u00ff\u0011\u00b7";
                  k1 = "\u00b1\u00e5\u0091\u00bc\u008f\u00ea\u00e4\u00c6Z\u00db\u00b1\u00d0do\u009d\u008f\u00b9\u00ae]\u00f0&\u00b3\t\u0089*\nY\u0016\u00acx6t\u00a7i\u0001\u007f\u009a\u00ca\u0000\u00bc\u0010\tH]T\u0091'\u008aj\u0093vi\u0011\u00f8\u00ff\u0011\u00b7"
                     .length();
                  c0 = '(';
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 22405;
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
            throw new RuntimeException("su/catlean/j4", exception);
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
         throw new RuntimeException("su/catlean/j4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 1876;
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
            throw new RuntimeException("su/catlean/j4", exception);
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
         throw new RuntimeException("su/catlean/j4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
