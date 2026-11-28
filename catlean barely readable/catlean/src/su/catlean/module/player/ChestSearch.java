package su.catlean.module.player;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.event.events.render.SlotRenderEvent;
import su.catlean.game.ld;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class ChestSearch extends Module {
   @NotNull
   public static final ChestSearch a;
   static final KProperty[] d;
   @NotNull
   private static final BoolSetting L;
   @NotNull
   private static final BoolSetting y;
   private static final boolean O;
   @NotNull
   private static final List G;
   @NotNull
   private static final List r;
   @NotNull
   private static final IntArrayList R;
   private static final long c = xf.a(-5583370564897952346L, -781971372496486270L, MethodHandles.lookup().lookupClass()).a(255157222572561L);
   private static final String[] e;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map n;
   private static final long o;

   private ChestSearch(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 125583041960736L;
      super(b<"g">(11084, 5231309134255058783L ^ var1), SubCategories.h(), null, ix, 4, null);
   }

   private final boolean Y(int var1, short var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 44773303965797L;
      return (Boolean)L.p(this, jx, d[0]);
   }

   private final boolean C(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 86769125198464L;
      return (Boolean)y.p(this, ix, d[1]);
   }

   @Flow
   private final void c(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChestSearch.txt]
   }

   @Flow
   private final void t(Render2DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChestSearch.txt]
   }

   @Flow
   private final void W(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChestSearch.txt]
   }

   private final String d(ItemStack var1) {
      String s = var1.getItem().getDescriptionId();
      Intrinsics.checkNotNull(s);
      return s;
   }

   @Flow
   private final void f(SlotRenderEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChestSearch.txt]
   }

   private final int K(ItemStack param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChestSearch.txt]
   }

   private final List b(BlockPos param1, int param2, int param3, long param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChestSearch.txt]
   }

   private static final void s(ReceivePacket var0) {
      long ix = c ^ 133351316207401L;
      long jx = ix ^ 38909211304769L;
      List list = G;
      Vec3 vec3 = new Vec3(
         ((ClientboundSoundPacket)var0.getPacket()).getX(),
         ((ClientboundSoundPacket)var0.getPacket()).getY(),
         ((ClientboundSoundPacket)var0.getPacket()).getZ()
      );
      long k = lz.S() + o;
      Item item = Items.NETHERITE_SCRAP;
      Intrinsics.checkNotNullExpressionValue(Items.NETHERITE_SCRAP, b<"g">(14050, 8121811312781303976L ^ ix));
      list.add(new ld(vec3, k, jx, item));
   }

   private static final void T(BlockPos param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChestSearch.txt]
   }

   private static final boolean v(ld var0) {
      long ix = c ^ 26569098886574L;
      int[] aint1 = xm.a<"m">(-6843604094940732169L, ix);
      Intrinsics.checkNotNullParameter(var0, b<"g">(23085, 3853976939462133501L ^ ix));
      int[] aint = aint1;

      try {
         long k;
         int jx = (k = lz.S() - var0.t() - 0L) == 0L ? 0 : (k < 0L ? -1 : 1);
         if (aint != null) {
            return (boolean)jx;
         }

         if (jx >= 0) {
            return (boolean)1;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -6877156494884554612L, ix);
      }

      return (boolean)0;
   }

   private static final boolean w(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final boolean w(int param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChestSearch.txt]
   }

   static {
      long j2 = c ^ 79970105764730L;
      long k2 = j2 ^ 88205281138886L;
      long l2 = j2 ^ 117509308814298L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k1 = 1; k1 < 8; k1++) {
         abyte4[k1] = (byte)(j2 << k1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[38];
      int l1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/ChestSearch/2.txt>";
      int i2 = 5615 /* encrypted table #0, raw/blobs/ChestSearch/0.txt */;
      char c0 = 168;
      int i3 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++i3, i3 + c0);
         int i4 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte3).intern();
            switch (i4) {
               case 0:
                  astring[l1++] = s3;
                  if ((i3 += c0) >= i2) {
                     e = astring;
                     g = new String[38];
                     n = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int k = 1; k < 8; k++) {
                        abyte4[k] = (byte)(j2 << k * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[23];
                     int l = 0;
                     String s = "<encrypted string table #3 — raw/blobs/ChestSearch/3.txt>";
                     int i1 = 674 /* encrypted table #1, raw/blobs/ChestSearch/1.txt */;
                     byte b0 = 0;

                     label46:
                     while (true) {
                        i4 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(i4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i4 = l++;
                        long j3 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long j1 = j3;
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
                           long l3 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along1[i4] = l3;
                                 if (b0 >= i1) {
                                    i = along;
                                    j = new Integer[23];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte4[ix] = (byte)(j2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long jx = 7333195592168082756L;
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
                                    long k3 = (abyte[0] & 255L) << 56
                                       | (abyte[1] & 255L) << 48
                                       | (abyte[2] & 255L) << 40
                                       | (abyte[3] & 255L) << 32
                                       | (abyte[4] & 255L) << 24
                                       | (abyte[5] & 255L) << 16
                                       | (abyte[6] & 255L) << 8
                                       | abyte[7] & 255L;
                                    byte b2 = -1;
                                    o = k3;
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(ChestSearch.class, b<"g">(7142, 3235755693448729061L ^ j2), b<"g">(8427, 3221281291077888706L ^ j2), 0),
                                       new PropertyReference1Impl(
                                          ChestSearch.class, b<"g">(13443, 503458468772789931L ^ j2), b<"g">(24302, 4690767233955026113L ^ j2), 0
                                       )
                                    };
                                    d = akproperty;
                                    a = new ChestSearch(l2);
                                    L = SettingFactory.r(a, b<"g">(9101, 5575787219351644555L ^ j2), true, null, null, c<"n">(2007, 3070493357237269203L ^ j2), k2, null);
                                    y = SettingFactory.r(a, b<"g">(14313, 5789205698524822983L ^ j2), true, null, null, c<"n">(19303, 3511259532117327481L ^ j2), k2, null);
                                    G = new ArrayList();
                                    r = new ArrayList();
                                    R = new IntArrayList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = l3;
                                 if (b0 < i1) {
                                    continue label46;
                                 }

                                 s = "$\u00a9\u00b3\u0095\u001c\u00ee5\b\u00d9r\u00d1|\u00a5\u0013\u0010#";
                                 i1 = "$\u00a9\u00b3\u0095\u001c\u00ee5\b\u00d9r\u00d1|\u00a5\u0013\u0010#".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte1 = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i4 = l++;
                           j3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           b3 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(i3);
                  break;
               default:
                  astring[l1++] = s3;
                  if ((i3 += c0) < i2) {
                     c0 = s1.charAt(i3);
                     continue label64;
                  }

                  s1 = "\u00f9\u00ce\u00a6\u0014\n\u0092\u00b1\u00bc\u008e\u00e6,\u00eb\u008a\u0083\u00ee\u00f63'#h\u00ce\u00d4U\u009c\u0089\u00f5\u00ccJ\u00d2\u00b7\u0014\u00d0(\u00b4\u0083\u0090\u00d6\u0015\u00e4\u0004Q\u001d\u0019B\u001d\n.\u0088\u0098\u00cb\u00bc\u00d3\u00c9\u00b2)$\u00da\u0006\u0006\u00a7\u00ce\u00a0{\u0086)52\u00d2\u00b2\\\u00c9nu";
                  i2 = "\u00f9\u00ce\u00a6\u0014\n\u0092\u00b1\u00bc\u008e\u00e6,\u00eb\u008a\u0083\u00ee\u00f63'#h\u00ce\u00d4U\u009c\u0089\u00f5\u00ccJ\u00d2\u00b7\u0014\u00d0(\u00b4\u0083\u0090\u00d6\u0015\u00e4\u0004Q\u001d\u0019B\u001d\n.\u0088\u0098\u00cb\u00bc\u00d3\u00c9\u00b2)$\u00da\u0006\u0006\u00a7\u00ce\u00a0{\u0086)52\u00d2\u00b2\\\u00c9nu"
                     .length();
                  c0 = ' ';
                  i3 = -1;
            }

            s2 = s1.substring(++i3, i3 + c0);
            i4 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 31912;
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
            throw new RuntimeException("su/catlean/ru", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = e[ix].getBytes("ISO-8859-1");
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
         throw new RuntimeException("su/catlean/ru" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 939;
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
         long jx = i[ix];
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
            throw new RuntimeException("su/catlean/ru", exception);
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
         throw new RuntimeException("su/catlean/ru" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
