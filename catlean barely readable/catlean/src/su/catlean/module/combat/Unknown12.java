package su.catlean.module.combat;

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
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.AfterSendPacket;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class Unknown12 extends Module {
   @NotNull
   public static final Unknown12 G;
   static final KProperty[] i;
   @NotNull
   private static final EnumSetting U;
   @NotNull
   private static final BoolSetting q;
   private static final long a = xf.a(2242711022553246024L, 4084663485341518735L, MethodHandles.lookup().lookupClass()).a(182240159892219L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map j;

   private Unknown12(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 136841889313805L;
      super(b<"c">(10705, 3295898084473976098L ^ var1), SubCategories.r(), null, ix, 4, null);
   }

   private final uv A(byte var1, int var2, int var3) {
      long ix = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ a;
      long jx = ix ^ 26046850722561L;
      return (uv)U.p(this, jx, i[0]);
   }

   private final void Z(uv var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 138436372266955L;
      U.E(this, ix, i[0], var1);
   }

   private final boolean r(int var1, int var2, byte var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ a;
      long jx = ix ^ 32941888329638L;
      return (Boolean)q.p(this, jx, i[1]);
   }

   private final void V(long var1, boolean var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 16965819176750L;
      q.E(this, ix, i[1], var3);
   }

   @Flow
   private final void N(AfterSendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Unknown12.txt]
   }

   private final BlockPos v(int param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Unknown12.txt]
   }

   public final boolean J(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Unknown12.txt]
   }

   private static final Unit J(BlockPos var0) {
      long ix = a ^ 18560440201762L;
      long jx = ix ^ 33037973783958L;
      long k = ix ^ 129671646388267L;
      lz.j(k)
         .useItemOn(
            lz.l(jx),
            InteractionHand.MAIN_HAND,
            new BlockHitResult(new Vec3(var0.getX() + 0.5, var0.above().getY(), var0.getZ() + 0.0), Direction.UP, var0, false)
         );
      return Unit.INSTANCE;
   }

   private static final Unit F(BlockPos var0) {
      long ix = a ^ 80066422231379L;
      long jx = ix ^ 77227176175335L;
      long k = ix ^ 50436115366746L;
      lz.j(k)
         .useItemOn(
            lz.l(jx),
            InteractionHand.MAIN_HAND,
            new BlockHitResult(new Vec3(var0.getX() + 0.5, var0.above().getY() + 0.125, var0.getZ() + 0.5), Direction.UP, var0.above(), false)
         );
      return Unit.INSTANCE;
   }

   private static final Unit X(ga var0, BlockPos var1) {
      long ix = a ^ 47319179282769L;
      long l1 = ix ^ 135331779556276L;
      int jx = (int)((ix ^ 135331779556276L) >>> 56);
      int k = (int)((ix ^ 135331779556276L) << 8 >>> 32);
      int l = (int)(l1 << 40 >>> 40);
      long i1 = ix ^ 104994002519947L;
      int j1 = (int)((ix ^ 123970223008980L) >>> 32);
      int k1 = (int)((ix ^ 123970223008980L) << 32 >>> 32);
      p2.N.i(var0.S(), G.A((byte)jx, k, l), i1, Unknown12::J);
      p2 p2 = p2.N;
      Item item = Items.TNT_MINECART;
      Intrinsics.checkNotNullExpressionValue(Items.TNT_MINECART, b<"c">(29752, 324464776195110798L ^ ix));
      p2.T(item, G.A((byte)jx, k, l), Unknown12::F, j1, k1);
      return Unit.INSTANCE;
   }

   static {
      long l1 = a ^ 137772424161237L;
      long i2 = l1 ^ 84556791493699L;
      long j2 = l1 ^ 89517686861912L;
      long k2 = l1 ^ 61869597231142L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[25];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/Unknown12/1.txt>";
      int k1 = 2906 /* encrypted table #0, raw/blobs/Unknown12/0.txt */;
      char c0 = '(';
      int l2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l2, l2 + c0);
         int k3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (k3) {
               case 0:
                  astring[j1++] = s3;
                  if ((l2 += c0) >= k1) {
                     c = astring;
                     d = new String[25];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int jx = 0;
                     String s = "H\u00a3+\u009eF~Qh[s\u00c2\u0088\u0015\u0017\u0003\\\u00de\u00bc\u00ae\u00b2\u00b7\u0014\u009be";
                     int k = "H\u00a3+\u009eF~Qh[s\u00c2\u0088\u0015\u0017\u0003\\\u00de\u00bc\u00ae\u00b2\u00b7\u0014\u009be".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = jx++;
                        long i3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = i3;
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
                           long j3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[k3] = j3;
                                 if (b0 >= k) {
                                    g = along;
                                    h = new Integer[5];
                                    KProperty[] akproperty = new KProperty[]{
                                       new MutablePropertyReference1Impl(
                                          Unknown12.class, b<"c">(17452, 1947465608655857937L ^ l1), b<"c">(23013, 4879825114170782927L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          Unknown12.class, b<"c">(31473, 3777068849692858309L ^ l1), b<"c">(3688, 8737352856035402577L ^ l1), 0
                                       )
                                    };
                                    i = akproperty;
                                    G = new Unknown12(j2);
                                    U = SettingFactory.P(
                                       G,
                                       b<"c">(24347, 4371680092744708641L ^ l1),
                                       uv.SILENT_FULL,
                                       i2,
                                       null,
                                       null,
                                       c<"m">(26263, 1911950246715757791L ^ l1),
                                       null
                                    );
                                    q = SettingFactory.r(G, b<"c">(19563, 6411551567954731332L ^ l1), false, null, null, c<"m">(14754, 1653923003543014376L ^ l1), k2, null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u0083\u00cc\u0081\u0086\u00b1\u007f<L\u001b\u0011sA\u00fe\u008e\u008f\u00d6";
                                 k = "\u0083\u00cc\u0081\u0086\u00b1\u007f<L\u001b\u0011sA\u00fe\u008e\u008f\u00d6".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = jx++;
                           i3 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b2 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(l2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l2 += c0) < k1) {
                     c0 = s1.charAt(l2);
                     continue label54;
                  }

                  s1 = "\u00d6\u00f5\u0006\u00e3\u00aa2\u0014Ixcpc\u00f5\u00b2w\u00d8\u0090\u00b8\u00bd:\u00f9\u00f21\u00e2\u00c5N\u0089\u008bW@\f\u009c\u0018\u00ea\u0089\r\u00f0\u00f0\u00d6&k\u00a4\u0011/|};*\u00d5\u00dd\u00021\u00e7~\u00a5\u00023";
                  k1 = "\u00d6\u00f5\u0006\u00e3\u00aa2\u0014Ixcpc\u00f5\u00b2w\u00d8\u0090\u00b8\u00bd:\u00f9\u00f21\u00e2\u00c5N\u0089\u008bW@\f\u009c\u0018\u00ea\u0089\r\u00f0\u00f0\u00d6&k\u00a4\u0011/|};*\u00d5\u00dd\u00021\u00e7~\u00a5\u00023"
                     .length();
                  c0 = ' ';
                  l2 = -1;
            }

            s2 = s1.substring(++l2, l2 + c0);
            k3 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 19324;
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
            throw new RuntimeException("su/catlean/j_", exception);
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
         d[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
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
         throw new RuntimeException("su/catlean/j_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 5134;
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
         long jx = g[ix];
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
            throw new RuntimeException("su/catlean/j_", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/j_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
