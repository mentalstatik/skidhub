package su.catlean.module.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.MoveEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.LightMapUpdateEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.event.events.render.XRayBlockEvent;
import su.catlean.model.ii;
import su.catlean.module.Module;
import su.catlean.setting.BlockList;

public final class XRay extends Module {
   @NotNull
   public static final XRay t;
   @NotNull
   private static final BlockListSetting w;
   @NotNull
   private static final BoolSetting s;
   @NotNull
   private static final BoolSetting G;
   @NotNull
   private static final IntSetting X;
   @NotNull
   private static final IntSetting J;
   @NotNull
   private static final IntSetting d;
   @NotNull
   private static final IntSetting n;
   @NotNull
   private static final ii N;
   @NotNull
   private static final ArrayList W;
   @Nullable
   private static BlockPos e;
   @NotNull
   private static AABB S;
   private static boolean H;
   private static final long a = xf.a(5493569891503719491L, 5559540342636490178L, MethodHandles.lookup().lookupClass()).a(133935512795855L);
   private static final String[] c;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map o;

   private XRay(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 126483384883137L;
      super(b<"g">(23783, 654679314552053969L ^ var1), SubCategories.V(), null, ix, 4, null);
   }

   private final BlockList V(long var1, int var3) {
      long ix = (var1 << 32 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 131809157990166L;
      return (yt)w.p(this, jx, F[0]);
   }

   private final void N(long var1, yt var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 82457613454387L;
      w.E(this, ix, F[0], var3);
   }

   private final boolean O(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 84800600830517L;
      return (Boolean)s.p(this, ix, F[1]);
   }

   private final boolean G(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 68813566661054L;
      return (Boolean)G.p(this, ix, F[2]);
   }

   private final int U(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 127184793615809L;
      return ((Number)X.p(this, ix, F[3])).intValue();
   }

   private final int H(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 134087879726549L;
      return ((Number)J.p(this, ix, F[4])).intValue();
   }

   private final int y(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 33786996784032L;
      return ((Number)d.p(this, ix, F[5])).intValue();
   }

   private final int r(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 31501600879251L;
      return ((Number)n.p(this, ix, F[c<"x">(5407, 5271738022774235535L ^ var1)])).intValue();
   }

   @Flow
   private final void n(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/XRay.txt]
   }

   @Flow
   private final void E(XRayBlockEvent var1) {
      long ix = a ^ 3340256244292L;
      long jx = (ix ^ 56368122897590L) >>> 32;
      int k = (int)((ix ^ 56368122897590L) << 32 >>> 32);

      try {
         if (this.V(jx, k).W().contains(var1.getBlock())) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1446525180009412454L, ix);
      }
   }

   @Override
   public void D(int param1, int param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/XRay.txt]
   }

   @Override
   public void P(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/XRay.txt]
   }

   @Flow
   private final void e(MoveEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/XRay.txt]
   }

   @Flow
   private final void E(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/XRay.txt]
   }

   @Flow
   private final void B(LightMapUpdateEvent var1) {
      var1.cancel();
   }

   private final AABB Q(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 73489399286854L;
      long jx = var1 ^ 71239443940725L;
      long k = var1 ^ 12132891688460L;
      long l = var1 ^ 43447222299392L;
      return new AABB(
         lz.l(k).getX() - this.H(l),
         lz.l(k).getY() - this.r(ix),
         lz.l(k).getZ() - this.H(l),
         lz.l(k).getX() + this.H(l),
         lz.l(k).getY() + this.y(jx),
         lz.l(k).getZ() + this.H(l)
      );
   }

   private final ArrayList x(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/XRay.txt]
   }

   private static final boolean A() {
      long ix = a ^ 32803012034712L;
      long jx = ix ^ 25671546118985L;
      return t.O(jx);
   }

   private static final boolean b() {
      long ix = a ^ 33940414323577L;
      long jx = ix ^ 22345822812328L;
      return t.O(jx);
   }

   private static final boolean f() {
      long ix = a ^ 58552229295564L;
      long jx = ix ^ 70146820511261L;
      return t.O(jx);
   }

   private static final boolean h() {
      long ix = a ^ 123356019728448L;
      long jx = ix ^ 134954771989393L;
      return t.O(jx);
   }

   private static final boolean J() {
      long ix = a ^ 122117846043390L;
      long jx = ix ^ 111722070796591L;
      return t.O(jx);
   }

   static {
      long l1 = a ^ 15831873787208L;
      long i2 = l1 ^ 49736756715785L;
      long j2 = l1 ^ 5276724949171L;
      long k2 = l1 ^ 88023100944618L;
      long l2 = l1 ^ 96034923289650L;
      int i3 = (int)((l1 ^ 98495674927684L) >>> 48);
      long j3 = (l1 ^ 98495674927684L) << 16 >>> 16;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[27];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/XRay/1.txt>";
      int k1 = 2726 /* encrypted table #0, raw/blobs/XRay/0.txt */;
      char c0 = ' ';
      int k3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++k3, k3 + c0);
         int j4 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s4 = b(abyte2).intern();
            switch (j4) {
               case 0:
                  astring[j1++] = s4;
                  if ((k3 += c0) >= k1) {
                     c = astring;
                     g = new String[27];
                     o = new HashMap(13);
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
                     String sx = "\u008cH\u0096\r\u00e4+\u00dfq\u00ab\u00bb\u00d5=r+\u001d\u00de\u00c5\u0013\u0097[\u0095\u0090&\u00a8oZC \u00bc\u00b0\u00e1\u00c8\u0001\u00b0x\"\u00e7v1u\u00fcM\u008d\u008aM\u00e4\u00e9QF&\u00ed\u00a1\u00129\u00deb-\u00c6\u00a5Q()n\u0085\u00f3i\u00fc\u00d2R\u000e\u00e2\u00dc\u00f2I\u00d6\u0095\u001dW\u008e\u00f8";
                     int k = "\u008cH\u0096\r\u00e4+\u00dfq\u00ab\u00bb\u00d5=r+\u001d\u00de\u00c5\u0013\u0097[\u0095\u0090&\u00a8oZC \u00bc\u00b0\u00e1\u00c8\u0001\u00b0x\"\u00e7v1u\u00fcM\u008d\u008aM\u00e4\u00e9QF&\u00ed\u00a1\u00129\u00deb-\u00c6\u00a5Q()n\u0085\u00f3i\u00fc\u00d2R\u000e\u00e2\u00dc\u00f2I\u00d6\u0095\u001dW\u008e\u00f8"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        j4 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(j4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        j4 = jx++;
                        long l3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = l3;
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
                           long i4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[j4] = i4;
                                 if (b0 >= k) {
                                    i = along;
                                    j = new Integer[12];
                                    KProperty[] akproperty = new KProperty[c<"x">(11632, 4908141235637471429L ^ l1)];
                                    akproperty[0] = new MutablePropertyReference1Impl(
                                       XRay.class, b<"g">(199, 6278635228321888999L ^ l1), b<"g">(22604, 7978031329874764414L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       XRay.class, b<"g">(12324, 5185711615505402392L ^ l1), b<"g">(13725, 1492081440874794935L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       XRay.class, b<"g">(19758, 5866376270469723926L ^ l1), b<"g">(10064, 2494216825176890745L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       XRay.class, b<"g">(4711, 4184432882466891846L ^ l1), b<"g">(28747, 7625663539888147069L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       XRay.class, b<"g">(26673, 225281227093463567L ^ l1), b<"g">(9928, 8324101044516723946L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       XRay.class, b<"g">(4895, 5592762698168478011L ^ l1), b<"g">(17680, 7205120222540857123L ^ l1), 0
                                    );
                                    akproperty[c<"x">(17639, 8825399882404503888L ^ l1)] = new PropertyReference1Impl(
                                       XRay.class, b<"g">(16217, 8269675138610824570L ^ l1), b<"g">(5819, 5264528531860597902L ^ l1), 0
                                    );
                                    F = akproperty;
                                    t = new XRay(i2);
                                    fh fh = t;
                                    String s3 = b<"g">(29507, 5604445920427690364L ^ l1);
                                    Block[] ablock = new Block[3];
                                    Block block = Blocks.DIAMOND_ORE;
                                    Intrinsics.checkNotNullExpressionValue(Blocks.DIAMOND_ORE, b<"g">(14442, 8770830596517102170L ^ l1));
                                    ablock[0] = block;
                                    block = Blocks.DEEPSLATE_DIAMOND_ORE;
                                    Intrinsics.checkNotNullExpressionValue(Blocks.DEEPSLATE_DIAMOND_ORE, b<"g">(21863, 2855990330793553750L ^ l1));
                                    ablock[1] = block;
                                    block = Blocks.ANCIENT_DEBRIS;
                                    Intrinsics.checkNotNullExpressionValue(Blocks.ANCIENT_DEBRIS, b<"g">(4466, 7794234050751474501L ^ l1));
                                    ablock[2] = block;
                                    w = SettingFactory.w(
                                       fh,
                                       s3,
                                       new BlockList((short)i3, CollectionsKt.mutableListOf(ablock), j3),
                                       null,
                                       null,
                                       c<"x">(7138, 7845209179040874074L ^ l1),
                                       null,
                                       j2
                                    );
                                    s = SettingFactory.r(t, b<"g">(1042, 8135224030202445365L ^ l1), false, null, null, c<"x">(29342, 2269670646458521383L ^ l1), l2, null);
                                    G = SettingFactory.r(t, b<"g">(30136, 8584561575319785349L ^ l1), false, null, XRay::A, 4, l2, null);
                                    X = SettingFactory.i(
                                       t,
                                       k2,
                                       b<"g">(21588, 7814575828384837233L ^ l1),
                                       c<"x">(26430, 4180626991369912975L ^ l1),
                                       new IntRange(1, c<"x">(23285, 6635845423484059457L ^ l1)),
                                       null,
                                       XRay::b,
                                       c<"x">(16874, 2275951101423002705L ^ l1),
                                       null
                                    );
                                    J = SettingFactory.i(
                                       t,
                                       k2,
                                       b<"g">(11515, 1037413625324246721L ^ l1),
                                       5,
                                       new IntRange(1, c<"x">(10797, 8912623120005386141L ^ l1)),
                                       null,
                                       XRay::f,
                                       c<"x">(3320, 3016742895324555594L ^ l1),
                                       null
                                    );
                                    d = SettingFactory.i(
                                       t,
                                       k2,
                                       b<"g">(11515, 1037413625324246721L ^ l1),
                                       5,
                                       new IntRange(1, c<"x">(23708, 5299787533641988390L ^ l1)),
                                       null,
                                       XRay::h,
                                       c<"x">(3320, 3016742895324555594L ^ l1),
                                       null
                                    );
                                    n = SettingFactory.i(
                                       t,
                                       k2,
                                       b<"g">(4082, 6693503912499262923L ^ l1),
                                       5,
                                       new IntRange(1, c<"x">(23459, 8902308925148642832L ^ l1)),
                                       null,
                                       XRay::J,
                                       c<"x">(3320, 3016742895324555594L ^ l1),
                                       null
                                    );
                                    N = new ii();
                                    W = new ArrayList();
                                    S = new AABB(BlockPos.ZERO);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j4] = i4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "c~|_vX\u0011\u00bf\u0087j\u00ce\u00d1\u00c8\u00be\u00e8\u00d2";
                                 k = "c~|_vX\u0011\u00bf\u0087j\u00ce\u00d1\u00c8\u00be\u00e8\u00d2".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j4 = jx++;
                           l3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(k3);
                  break;
               default:
                  astring[j1++] = s4;
                  if ((k3 += c0) < k1) {
                     c0 = s1.charAt(k3);
                     continue label54;
                  }

                  s1 = "o\u00ad\u00ae\u009e\u00ac\u0014\u008c\u00f7\u00b3\u00ca\u0081`\u0012\u00b7A\u00c8r\u001a\u00bb\u00c6eC\u001b\u009f\u001c*2:\u008e 8\u0092 \u001f\u00e8z\u0018\rHE\u00c9\u00c5Y0\u00d7\u0082C\u0095\u0017?\u0086\u00f7\u001b\u0097\nS\u00da\u00dd\u0084K,\u009e`E8";
                  k1 = "o\u00ad\u00ae\u009e\u00ac\u0014\u008c\u00f7\u00b3\u00ca\u0081`\u0012\u00b7A\u00c8r\u001a\u00bb\u00c6eC\u001b\u009f\u001c*2:\u008e 8\u0092 \u001f\u00e8z\u0018\rHE\u00c9\u00c5Y0\u00d7\u0082C\u0095\u0017?\u0086\u00f7\u001b\u0097\nS\u00da\u00dd\u0084K,\u009e`E8"
                     .length();
                  c0 = ' ';
                  k3 = -1;
            }

            s2 = s1.substring(++k3, k3 + c0);
            j4 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 18529;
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
            throw new RuntimeException("su/catlean/ex", exception);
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
      String sx = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/ex" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 6113;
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
            throw new RuntimeException("su/catlean/ex", exception);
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
         throw new RuntimeException("su/catlean/ex" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
