package su.catlean.net;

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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.LiquidBlock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.events.network.AfterSendPacket;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.AfterElytraEvent;
import su.catlean.event.events.player.MoveEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.PreElytraEvent;
import su.catlean.event.events.player.PreSyncEvent;
import su.catlean.event.events.player.SetPoseEvent;
import su.catlean.event.events.world.FireWorkVelocityEvent;
import su.catlean.model.types.qf;

public final class wh implements qf {
   @NotNull
   public static final wh t;
   private static boolean g;
   private static boolean p;
   private static float E;
   @Nullable
   private static ItemStack K;
   @Nullable
   private static ItemStack d;
   @NotNull
   private static Item j;
   @NotNull
   private static Item m;
   private static int S;
   private static int O;
   private static long W;
   private static final long a = xf.a(-3046074806766594987L, -7779236766382865347L, MethodHandles.lookup().lookupClass()).a(44990048270143L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] h;
   private static final Map i;

   private wh() {
   }

   public final boolean U() {
      return g;
   }

   public final void T(boolean var1) {
      g = var1;
   }

   public final boolean Y() {
      return p;
   }

   public final void N(boolean var1) {
      p = var1;
   }

   public final float b() {
      return E;
   }

   public final void A(float var1) {
      E = var1;
   }

   @Nullable
   public final ItemStack i() {
      return K;
   }

   public final void B(@Nullable ItemStack var1) {
      K = var1;
   }

   @Nullable
   public final ItemStack k() {
      return d;
   }

   public final void j(@Nullable ItemStack var1) {
      d = var1;
   }

   @NotNull
   public final Item K() {
      return j;
   }

   public final void b(@NotNull Item var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"f">(2806, 1000366257097352616L ^ var2));
      j = var1;
   }

   @NotNull
   public final Item M() {
      return m;
   }

   public final void C(@NotNull Item var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"f">(11124, 558099797175365351L ^ var2));
      m = var1;
   }

   public final int N() {
      return S;
   }

   public final void V(int var1) {
      S = var1;
   }

   public final int C() {
      return O;
   }

   public final void K(int var1) {
      O = var1;
   }

   public final long p() {
      return W;
   }

   public final void Q(long var1) {
      W = var1;
   }

   @Override
   public void M(@NotNull PreSyncEvent param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wh.txt]
   }

   @Override
   public void M(int param1, short param2, @NotNull PreElytraEvent param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wh.txt]
   }

   @Override
   public void l(byte var1, long var2, @NotNull AfterElytraEvent var4) {
      long ix = (long)var1 << 56 | var2 << 8 >>> 8;
      long jx = ix ^ 127938372235269L;

      try {
         Intrinsics.checkNotNullParameter(var4, "e");
         if (kk.Q.P() < 4) {
            lz.l(jx).setXRot(ElytraAutoSwap.P4.jI());
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -8714507004437470407L, ix);
      }
   }

   @Override
   public void L(@NotNull MoveEvent param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wh.txt]
   }

   @Override
   public void b(long param1, @NotNull AfterSendPacket param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wh.txt]
   }

   private final void L(int param1, short param2, boolean param3, short param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wh.txt]
   }

   @Override
   public void N(@NotNull ReceivePacket param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wh.txt]
   }

   @Override
   public void I(@NotNull PlayerUpdateEvent param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wh.txt]
   }

   @Override
   public void m(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wh.txt]
   }

   @Override
   public void l(int param1, short param2, short param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wh.txt]
   }

   @Override
   public void o(int var1, int var2, @NotNull FireWorkVelocityEvent var3, int var4) {
      Intrinsics.checkNotNullParameter(var3, "e");
   }

   @Override
   public void b(@NotNull SetPoseEvent var1) {
      Intrinsics.checkNotNullParameter(var1, "e");
   }

   @Override
   public void W(@NotNull ReceivePacket var1, long var2, int var4) {
      Intrinsics.checkNotNullParameter(var1, "e");
   }

   private final int x(long var1, boolean var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 7913709001985L;
      int jx = (int)((var1 ^ 72813809435123L) >>> 32);
      long k = (var1 ^ 72813809435123L) << 32 >>> 32;
      int l;
      if (var3) {
         p2 p2x = p2.N;
         Item[] aitem = new Item[1];
         Item item1 = Items.FIREWORK_ROCKET;
         Intrinsics.checkNotNullExpressionValue(Items.FIREWORK_ROCKET, a<"f">(4320, 1408988915132269059L ^ var1));
         aitem[0] = item1;
         l = p2x.T(aitem, ix).S();
      } else {
         p2 p2 = p2.N;
         Item[] aitem1 = new Item[1];
         Item item = Items.FIREWORK_ROCKET;
         Intrinsics.checkNotNullExpressionValue(Items.FIREWORK_ROCKET, a<"f">(11832, 5426012942294138060L ^ var1));
         aitem1[0] = item;
         l = p2.w(jx, k, aitem1).S();
      }

      return l;
   }

   private final void f(int var1, int var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 115531939253737L;
      long k = ix ^ 129656041669447L;
      ElytraAutoSwap.P4.L(k, t9.a.u(a<"f">(12675, 7166681397513307204L ^ ix), jx, new Object[0]));
      g = false;
   }

   private final void c(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 18732388161071L;
      long jx = var1 ^ 15333019228289L;
      ElytraAutoSwap.P4.L(jx, t9.a.u(a<"f">(11298, 6628237171162759713L ^ var1), ix, new Object[0]));
      g = false;
   }

   private final void Y(long var1, int var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 109216569927555L;
      long jx = var1 ^ 69544656364263L;
      y6.V(jx, var3, 0, null, false, b<"k">(31409, 5226200493754835984L ^ var1), null);
      y6.V(jx, ElytraAutoSwap.P4.jQ(ix) - 1 + b<"k">(7069, 3890052053625079090L ^ var1), 0, null, false, b<"k">(31409, 5226200493754835984L ^ var1), null);
      y6.V(jx, var3, 0, null, true, b<"k">(27402, 6698615496181970346L ^ var1), null);
   }

   private final void O(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wh.txt]
   }

   private final void t(long var1) {
      var1 = a ^ var1;
      S = -1;
      Item item = Items.AIR;
      Intrinsics.checkNotNullExpressionValue(Items.AIR, a<"f">(31177, 6380858527198098118L ^ var1));
      j = item;
      K = null;
   }

   private final int M(ItemStack param1, long param2, Item param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wh.txt]
   }

   private final int B(char param1, int param2, char param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wh.txt]
   }

   private final boolean v(long param1, short param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wh.txt]
   }

   private final boolean S(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wh.txt]
   }

   private final void x(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wh.txt]
   }

   private final void P(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wh.txt]
   }

   private final int a(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wh.txt]
   }

   public final boolean w(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wh.txt]
   }

   public final boolean X(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 41072095184548L;
      long jx = var1 ^ 40031708455932L;
      return lz.M(ix).getBlockState(BlockPos.containing(lz.l(jx).getX(), lz.l(jx).getY() - 0.1, lz.l(jx).getZ())).getBlock() instanceof LiquidBlock;
   }

   private static final void D() {
      long ix = a ^ 65168512149930L;
      long jx = ix ^ 122617823880631L;
      long k = ix ^ 31353733489959L;
      long l = ix ^ 35348427957487L;
      long i2 = ix ^ 28194057476787L;
      int i1 = (int)((ix ^ 28194057476787L) >>> 32);
      int j1 = (int)((ix ^ 28194057476787L) << 32 >>> 48);
      int k1 = (int)(i2 << 48 >>> 48);
      long l1 = ix ^ 67705692303993L;
      Packet packet = (Packet)(new ServerboundPlayerCommandPacket((Entity)lz.l(k), Action.START_FALL_FLYING));
      lh.r(i1, packet, j1, k1);
      t.O(l1);
      O = -1;
      Item item = Items.AIR;
      Intrinsics.checkNotNullExpressionValue(Items.AIR, a<"f">(23554, 8711021043566987590L ^ ix));
      m = item;
      d = null;
      t.P(jx);
      t.t(l);
   }

   static {
      long l1 = a ^ 22911625925835L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[17];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/wh/1.txt>";
      int k1 = 2991 /* encrypted table #0, raw/blobs/wh/0.txt */;
      char c0 = 16;
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     c = new String[17];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[12];
                     int jx = 0;
                     String s = "yI\u00fc\u00b1>\r\u0096\u00db/av[b\u0081Q\u0096\u00cc]\u00bc\u00bdX:.\u0096\u00c9\u00cb\u008a\u0087\u00c61\f\u00c8\u00e48\u00caq\"9\u001c\u00eaq]:\u008e\u00abc8\u00ac\u00a6\u00f3\u00cf\u001e\b\u0093?\u00f5h\u00c5\u00b2\u00d3\u0092\u00b0\u00b6\u0083S\u00b4D\u00c9\u00c4\u0094\u00d7,(\u009d\r\u00d9\\\u0096=\u00b2";
                     int k = "yI\u00fc\u00b1>\r\u0096\u00db/av[b\u0081Q\u0096\u00cc]\u00bc\u00bdX:.\u0096\u00c9\u00cb\u008a\u0087\u00c61\f\u00c8\u00e48\u00caq\"9\u001c\u00eaq]:\u008e\u00abc8\u00ac\u00a6\u00f3\u00cf\u001e\b\u0093?\u00f5h\u00c5\u00b2\u00d3\u0092\u00b0\u00b6\u0083S\u00b4D\u00c9\u00c4\u0094\u00d7,(\u009d\r\u00d9\\\u0096=\u00b2"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = jx++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j2;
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
                           long k2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= k) {
                                    f = along;
                                    h = new Integer[12];
                                    t = new wh();
                                    Item item = Items.AIR;
                                    Intrinsics.checkNotNullExpressionValue(Items.AIR, a<"f">(31177, 6380837773758894561L ^ l1));
                                    j = item;
                                    Item item1 = Items.AIR;
                                    Intrinsics.checkNotNullExpressionValue(Items.AIR, a<"f">(31177, 6380837773758894561L ^ l1));
                                    m = item1;
                                    S = -1;
                                    O = -1;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = ":\u00df\u00d7D\u00edX\u00f2+\u0002\u00dd4\u0007\u00c4\u007f\u00a3\u00c1";
                                 k = ":\u00df\u00d7D\u00edX\u00f2+\u0002\u00dd4\u0007\u00c4\u007f\u00a3\u00c1".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = jx++;
                           j2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u00f1\u0007\u00fa\u0099_t\u00e5\u00e9P+\u0089\u00c2\u0085r[.\u0018\u00ac\u00fd\u0094\u00e8\u008b>\u00ba\u00ebme\u00b2\u00d4\u00fe\u00d1\u00a37\u008f\u00a3\u00e4\u00c9T\u0082|\u007f";
                  k1 = "\u00f1\u0007\u00fa\u0099_t\u00e5\u00e9P+\u0089\u00c2\u0085r[.\u0018\u00ac\u00fd\u0094\u00e8\u008b>\u00ba\u00ebme\u00b2\u00d4\u00fe\u00d1\u00a37\u008f\u00a3\u00e4\u00c9T\u0082|\u007f"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 17989;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wh", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
         c[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = a(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/wh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 25022;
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
         long jx = f[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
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
            throw new RuntimeException("su/catlean/wh", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/wh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
