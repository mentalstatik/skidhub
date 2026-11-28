package su.catlean.module.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.InputEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.ii;
import su.catlean.module.Module;
import su.catlean.setting.Keybind;

public final class Surround extends Module {
   @NotNull
   public static final Surround v;
   static final KProperty[] B;
   @NotNull
   private static final KeybindSetting V;
   @NotNull
   private static final KeybindSetting P;
   @NotNull
   private static final BoolSetting d;
   @NotNull
   private static final BoolSetting i;
   @NotNull
   private static ii O;
   @NotNull
   private static ii Q;
   private static boolean y;
   @NotNull
   private static List D;
   private static final long a = xf.a(2046779311129108887L, -8187088209474442098L, MethodHandles.lookup().lookupClass()).a(253806005763193L);
   private static final String[] c;
   private static final String[] e;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] j;
   private static final Map n;

   private Surround(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 23211364753917L;
      super(b<"d">(14544, 6434142863597995287L ^ var1), SubCategories.s(), null, ix, 4, null);
   }

   private final Keybind L(char var1, long var2) {
      long ix = ((long)var1 << 48 | var2 << 16 >>> 16) ^ a;
      long jx = ix ^ 85246605655467L;
      return (dd)V.p(this, jx, B[0]);
   }

   private final Keybind y(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 47098958166200L;
      return (dd)P.p(this, ix, B[1]);
   }

   private final boolean x(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 46489679939631L;
      return (Boolean)d.p(this, ix, B[2]);
   }

   private final boolean h(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 17326680113581L;
      return (Boolean)i.p(this, ix, B[3]);
   }

   @Flow
   private final void f(InputEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Surround.txt]
   }

   @Flow
   private final void D(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Surround.txt]
   }

   private final int b(short param1, int param2, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Surround.txt]
   }

   private final boolean t(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 66637324814486L;
      long jx = var1 ^ 67798113250766L;
      int[] aint2 = xm.a<"m">(-7278480570125811776L, var1);
      BlockPos blockpos1 = BlockPos.containing((Position)lz.l(jx).getEyePosition()).above();
      Intrinsics.checkNotNullExpressionValue(blockpos1, b<"d">(28842, 6260134358248248571L ^ var1));
      BlockPos blockpos = blockpos1;
      int[] aint = aint2;
      int k = c<"t">(15734, 7224687542981066511L ^ var1);

      label85:
      while (true) {
         int j1 = k;

         label79:
         while (j1 < c<"t">(3289, 1202899819880107681L ^ var1)) {
            int k1 = c<"t">(9357, 7977881226340460278L ^ var1);
            if (aint == null) {
               return (boolean)k1;
            }

            int l = k1;

            label77:
            while (true) {
               j1 = l;

               label74:
               while (true) {
                  if (j1 < c<"t">(28395, 2238826194577435807L ^ var1)) {
                     j1 = c<"t">(9357, 7977881226340460278L ^ var1);
                     int[] aint1 = aint;

                     label69:
                     while (true) {
                        if (aint1 == null) {
                           continue label79;
                        }

                        int i1 = j1;

                        while (true) {
                           if (i1 >= c<"t">(28395, 2238826194577435807L ^ var1)) {
                              break label69;
                           }

                           j1 = D.contains(lz.M(ix).getBlockState(blockpos.offset(k, l, i1)).getBlock());
                           if (aint == null) {
                              continue label74;
                           }

                           try {
                              aint1 = aint;
                              if (var1 <= 0L) {
                                 break;
                              }

                              if (aint == null) {
                                 return (boolean)j1;
                              }

                              if (j1 != 0) {
                                 return (boolean)1;
                              }
                           } catch (NumberFormatException numberformatexception) {
                              throw xm.a<"m">(numberformatexception, -7327544009360919837L, var1);
                           }

                           i1++;
                           if (aint == null) {
                              break label69;
                           }
                        }
                     }

                     l++;
                     aint2 = aint;
                     if (var1 < 0L) {
                        break;
                     }

                     if (aint != null) {
                        continue label77;
                     }
                  }

                  k++;
                  if (var1 < 0L) {
                     return (boolean)0;
                  }

                  aint2 = aint;
                  break;
               }

               if (aint2 != null) {
                  continue label85;
               }

               return (boolean)0;
            }
         }

         return (boolean)0;
      }
   }

   private final void v(long var1) {
      var1 = a ^ var1;
      long i1 = var1 ^ 1861944703040L;
      int ix = (int)((var1 ^ 1861944703040L) >>> 48);
      int jx = (int)((var1 ^ 1861944703040L) << 16 >>> 48);
      int k = (int)(i1 << 32 >>> 32);
      long l = var1 ^ 140146031340557L;
      this.C((short)ix, (short)jx, k);
      y = true;
      mt.U(mt.h, c<"t">(29716, 2486866630705024867L ^ var1), (byte)0, false, Surround::Y, c<"t">(28395, 2238727863474296210L ^ var1), l, null);
   }

   private final void C(short param1, short param2, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Surround.txt]
   }

   private static final void Y() {
      y = false;
   }

   private static final boolean u(ItemStack var0) {
      long ix = a ^ 8498179291473L;
      Intrinsics.checkNotNullParameter(var0, b<"d">(28802, 2093636399709747194L ^ ix));
      return Intrinsics.areEqual(var0.getItem(), Items.NETHERITE_SCRAP);
   }

   private static final boolean j(ItemStack var0) {
      long ix = a ^ 67951322906923L;
      Intrinsics.checkNotNullParameter(var0, b<"d">(20351, 1427363307286966385L ^ ix));
      return Intrinsics.areEqual(var0.getItem(), Items.NETHERITE_SCRAP);
   }

   static {
      long l1 = a ^ 121513735292196L;
      long i2 = l1 ^ 48152549361497L;
      long k4 = l1 ^ 19233288655390L;
      int j2 = (int)((l1 ^ 19233288655390L) >>> 32);
      int k2 = (int)((l1 ^ 19233288655390L) << 32 >>> 48);
      int l2 = (int)(k4 << 48 >>> 48);
      long i3 = l1 ^ 128637114463586L;
      long j3 = l1 ^ 43459897486017L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[24];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/Surround/1.txt>";
      int k1 = 3029 /* encrypted table #0, raw/blobs/Surround/0.txt */;
      char c0 = ' ';
      int k3 = -1;

      label54:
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
                     e = new String[24];
                     n = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[15];
                     int jx = 0;
                     String s = "\u00d9>CO'\u0096\u0092m\u0011\u0093\u0019\u00cbC0\u000e\u0094\u00f7\b\u0086\u0011\u00b6\u00c9J\u0082\u00fb\u001c3Wv(\u0088<\u0013\u001fwL\u0019\u00c9\u0099r\u0096\u00e8\u00fc\u0016X\u000bp\u00a5\u001bB\u0005\u00d9\b\u00d0\u00f6\u00bd\u00caQ\u00f4\u00131\u00c7\u00c0\u00c5j\u00c1[\u00d3\u00a2\u0085\u00f40'-\u0018\u00da\u00ddK]\u00c5u\u0018\u00b7hm\u00de\u00c0\u0098\u00e9#\u00e8i%d3\u00e3\u00deZ\u0088\u00d5(\u00e1\u00d8\u00dc";
                     int k = "\u00d9>CO'\u0096\u0092m\u0011\u0093\u0019\u00cbC0\u000e\u0094\u00f7\b\u0086\u0011\u00b6\u00c9J\u0082\u00fb\u001c3Wv(\u0088<\u0013\u001fwL\u0019\u00c9\u0099r\u0096\u00e8\u00fc\u0016X\u000bp\u00a5\u001bB\u0005\u00d9\b\u00d0\u00f6\u00bd\u00caQ\u00f4\u00131\u00c7\u00c0\u00c5j\u00c1[\u00d3\u00a2\u0085\u00f40'-\u0018\u00da\u00ddK]\u00c5u\u0018\u00b7hm\u00de\u00c0\u0098\u00e9#\u00e8i%d3\u00e3\u00deZ\u0088\u00d5(\u00e1\u00d8\u00dc"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int l3 = jx++;
                        long i4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = i4;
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
                           switch (b4) {
                              case 0:
                                 along1[l3] = j4;
                                 if (b0 >= k) {
                                    h = along;
                                    j = new Integer[15];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          Surround.class, b<"d">(31651, 1685700645580390569L ^ l1), b<"d">(25926, 5622147949468114498L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          Surround.class, b<"d">(11358, 2907196940491134789L ^ l1), b<"d">(1869, 1164891007994018895L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(Surround.class, b<"d">(16361, 5784992309125580001L ^ l1), b<"d">(2904, 972684964353323101L ^ l1), 0),
                                       new PropertyReference1Impl(
                                          Surround.class, b<"d">(2202, 2143709124182389658L ^ l1), b<"d">(17220, 4104390703916742744L ^ l1), 0
                                       )
                                    };
                                    B = akproperty;
                                    v = new Surround(i2);
                                    V = SettingFactory.B(
                                       j2,
                                       v,
                                       b<"d">(559, 8988648909994670374L ^ l1),
                                       new Keybind(0, i3, false, false, c<"t">(13428, 1010280947069315403L ^ l1), null),
                                       (char)k2,
                                       null,
                                       null,
                                       c<"t">(25492, 8256908351031721633L ^ l1),
                                       (short)l2,
                                       null
                                    );
                                    P = SettingFactory.B(
                                       j2,
                                       v,
                                       b<"d">(26242, 6373837395988536708L ^ l1),
                                       new Keybind(0, i3, false, false, c<"t">(26166, 2250045038942468878L ^ l1), null),
                                       (char)k2,
                                       null,
                                       null,
                                       c<"t">(25492, 8256908351031721633L ^ l1),
                                       (short)l2,
                                       null
                                    );
                                    d = SettingFactory.r(v, b<"d">(8562, 9089594396174785148L ^ l1), true, null, null, c<"t">(25492, 8256908351031721633L ^ l1), j3, null);
                                    i = SettingFactory.r(v, b<"d">(27327, 7677758246735401396L ^ l1), false, null, null, c<"t">(25492, 8256908351031721633L ^ l1), j3, null);
                                    O = new ii();
                                    Q = new ii();
                                    Block[] ablock = new Block[5];
                                    Block block = Blocks.COAL_BLOCK;
                                    Intrinsics.checkNotNullExpressionValue(Blocks.COAL_BLOCK, b<"d">(16794, 6183222685090577053L ^ l1));
                                    ablock[0] = block;
                                    Block block1 = Blocks.DIAMOND_ORE;
                                    Intrinsics.checkNotNullExpressionValue(Blocks.DIAMOND_ORE, b<"d">(15130, 2262804189050503173L ^ l1));
                                    ablock[1] = block1;
                                    Block block2 = Blocks.DIAMOND_BLOCK;
                                    Intrinsics.checkNotNullExpressionValue(Blocks.DIAMOND_BLOCK, b<"d">(18034, 7307819448933940605L ^ l1));
                                    ablock[2] = block2;
                                    Block block3 = Blocks.EMERALD_ORE;
                                    Intrinsics.checkNotNullExpressionValue(Blocks.EMERALD_ORE, b<"d">(31944, 3420896196352919509L ^ l1));
                                    ablock[3] = block3;
                                    Block block4 = Blocks.ANCIENT_DEBRIS;
                                    Intrinsics.checkNotNullExpressionValue(Blocks.ANCIENT_DEBRIS, b<"d">(8005, 6993579003692622943L ^ l1));
                                    ablock[4] = block4;
                                    D = CollectionsKt.listOf(ablock);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = j4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00bb\u0005\u00e7EQ*Q\u0012~\f\u00c3\u0000Z\u00bc\u00cf\u0084";
                                 k = "\u00bb\u0005\u00e7EQ*Q\u0012~\f\u00c3\u0000Z\u00bc\u00cf\u0084".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l3 = jx++;
                           i4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(k3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k3 += c0) < k1) {
                     c0 = s1.charAt(k3);
                     continue label54;
                  }

                  s1 = "\u00d1\u009c\u00a8\u0099\u0093L\u00dck\u00b7\u0014\u00b9K\u009cd\u0018%\u00e9\u00f8\u0005BX\u00d2\u00ce[\u00c7G\u009c\u0017\u001f\t\u0010\u0099\u00f9\u00c1\u0097\u008b\rV\u0002r \u000f\u0006\u00f6\u0092\u00cd++\u00e8\u00fd\u00fe{At\u00f3\u0012\u00fa\u0010}\u0005:\u00f9h\u00b7\u00a0\u00a2\u00b5\u00fb#G\u00146C";
                  k1 = "\u00d1\u009c\u00a8\u0099\u0093L\u00dck\u00b7\u0014\u00b9K\u009cd\u0018%\u00e9\u00f8\u0005BX\u00d2\u00ce[\u00c7G\u009c\u0017\u001f\t\u0010\u0099\u00f9\u00c1\u0097\u008b\rV\u0002r \u000f\u0006\u00f6\u0092\u00cd++\u00e8\u00fd\u00fe{At\u00f3\u0012\u00fa\u0010}\u0005:\u00f9h\u00b7\u00a0\u00a2\u00b5\u00fb#G\u00146C"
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 16296;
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
            throw new RuntimeException("su/catlean/jn", exception);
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
         throw new RuntimeException("su/catlean/jn" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 22931;
      if (j[ix] == null) {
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
         Object[] aobject = (Object[])n.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/jn", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         j[ix] = k;
      }

      return j[ix];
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
         throw new RuntimeException("su/catlean/jn" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
