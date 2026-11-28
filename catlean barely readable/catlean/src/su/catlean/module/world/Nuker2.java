package su.catlean.module.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.AttackBlockEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.event.events.world.BlockStateEvent;
import su.catlean.model.ii;
import su.catlean.module.Module;
import su.catlean.net.su;
import su.catlean.setting.BlockList;

public final class Nuker2 extends Module {
   @NotNull
   public static final Nuker2 r;
   static final KProperty[] M;
   @NotNull
   private static final EnumSetting a;
   @NotNull
   private static final EnumSetting d;
   @NotNull
   private static final BlockListSetting n;
   @NotNull
   private static final IntSetting Y;
   @NotNull
   private static final FloatSetting R;
   @NotNull
   private static final IntSetting c;
   @NotNull
   private static final BoolSetting X;
   @NotNull
   private static final BoolSetting T;
   @NotNull
   private static final BoolSetting S;
   @NotNull
   private static final BoolSetting s;
   @Nullable
   private static Block G;
   @Nullable
   private static zl C;
   @NotNull
   private static final ii o;
   private static boolean H;
   private static boolean U;
   private static final long e = xf.a(8029561773044025478L, 1503225139918497659L, MethodHandles.lookup().lookupClass()).a(155617098134114L);
   private static final String[] g;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final long[] j;
   private static final Integer[] p;
   private static final Map q;

   private Nuker2(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 54115857954349L;
      super(b<"m">(24508, 9111576431780945598L ^ var1), SubCategories.h(), null, ix, 4, null);
   }

   private final n7 G(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 444020975359L;
      return (n7)a.p(this, ix, M[0]);
   }

   private final ij L(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 65514085961050L;
      return (ij)d.p(this, ix, M[1]);
   }

   private final BlockList Q(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 44134989698734L;
      return (yt)n.p(this, ix, M[2]);
   }

   private final void T(BlockList var1, long var2) {
      var2 = e ^ var2;
      long ix = var2 ^ 81366090753048L;
      n.E(this, ix, M[2], var1);
   }

   private final int t(int var1, short var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ e;
      long jx = ix ^ 12137376467697L;
      return ((Number)Y.p(this, jx, M[3])).intValue();
   }

   private final float U(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 55564428766393L;
      return ((Number)R.p(this, ix, M[4])).floatValue();
   }

   private final int h(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 86992031281493L;
      return ((Number)c.p(this, ix, M[5])).intValue();
   }

   private final boolean a(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 30808496931019L;
      return (Boolean)X.p(this, ix, M[c<"f">(1884, 4747812204612472696L ^ var1)]);
   }

   private final boolean I(long var1, short var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ e;
      long jx = ix ^ 137395012397115L;
      return (Boolean)T.p(this, jx, M[c<"f">(27056, 6727468330045524320L ^ ix)]);
   }

   private final boolean C(short var1, long var2) {
      long ix = ((long)var1 << 48 | var2 << 16 >>> 16) ^ e;
      long jx = ix ^ 87190522930941L;
      return (Boolean)S.p(this, jx, M[c<"f">(17834, 5296835319748897721L ^ ix)]);
   }

   private final boolean i(long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 3867915938526L;
      return (Boolean)s.p(this, ix, M[c<"f">(25836, 11980479061182168L ^ var1)]);
   }

   @Flow
   public final void R(@NotNull AttackBlockEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Nuker2.txt]
   }

   @Flow
   public final void D(@NotNull BlockStateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Nuker2.txt]
   }

   @Flow
   public final void c(@Nullable PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Nuker2.txt]
   }

   public final synchronized void d(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Nuker2.txt]
   }

   @Flow
   public final void k(@NotNull Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Nuker2.txt]
   }

   private final zl O(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Nuker2.txt]
   }

   private final boolean q(BlockPos var1, long var2) {
      var2 = e ^ var2;
      long ix = var2 ^ 80129147385437L;
      boolean flag1 = xm.a<"m">(2647646893822413208L, var2);
      Iterator iterator = tz.s.iterator();
      boolean flag = flag1;

      while (iterator.hasNext()) {
         Direction direction = (Direction)iterator.next();
         flag1 = Intrinsics.areEqual(lz.M(ix).getBlockState(var1.relative(direction)).getBlock(), Blocks.LAVA);

         while (flag1) {
            flag1 = true;
            if (var2 > 0L && !flag) {
               return true;
            }
         }
      }

      return false;
   }

   private final void y(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Nuker2.txt]
   }

   private final boolean O(Block param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Nuker2.txt]
   }

   private static final Unit Y() {
      return Unit.INSTANCE;
   }

   private static final Packet I(BlockPos var0, int var1) {
      return (Packet)(new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, var0, Direction.UP, var1));
   }

   private static final Packet S(BlockPos var0, int var1) {
      return (Packet)(new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var0, Direction.UP, var1));
   }

   public static final ij X(Nuker2 var0, long var1) {
      var1 = e ^ var1;
      long ix = var1 ^ 60030271285582L;
      return var0.L(ix);
   }

   static {
      long l1 = e ^ 90076321022475L;
      long i2 = l1 ^ 94064285083563L;
      long j2 = l1 ^ 110985574399164L;
      long k2 = l1 ^ 74534179433560L;
      long l2 = l1 ^ 52992300924133L;
      long i3 = l1 ^ 59878759275076L;
      long j3 = l1 ^ 53362801989542L;
      long k3 = l1 ^ 60935344574525L;
      xm.a<"m">(false, -4647476229105535486L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[44];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/Nuker2/1.txt>";
      int k1 = 5075 /* encrypted table #0, raw/blobs/Nuker2/0.txt */;
      char c0 = ' ';
      int l3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l3, l3 + c0);
         int k4 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (k4) {
               case 0:
                  astring[j1++] = s3;
                  if ((l3 += c0) >= k1) {
                     g = astring;
                     h = new String[44];
                     q = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[17];
                     int jx = 0;
                     String sx = "\u00dc\u00a8\u0019\u009c\u00df\u00b9\u00c3\u007f\u0085\fT&\u00c7RW\u0000\u008c\u00ad\u00acvRzJ\u001b\u00d6o\u0012i\u00d9\u00e5\u00a0)t$\u0018\u00ba\u00e3.\u00a1N\u009d\u00cb)2\u0083\u0090H\u009a/\u00e1\bX\u001f\tl\u0091#\f\u001d\u0098=\u00b6\u008c0=\t\u00e9\u0086\u000b\u0096\u00a9\u00b5\u00fa\u00ec\u0094\u0007\u009c\u001c\u00cc\u00ffD\u0001\u00a7GyM{\u00a7!\u00c2\u0004\u0013\u00dd\u00c0\u00dd=\u00d6\u000bN\u00d7\u00f1%\u00bf\u00a1\u0084\u00afc\u00bb\u00af,\u00804$\r\u0080\u008c,\u00bd\u001d\u00bd";
                     int k = "\u00dc\u00a8\u0019\u009c\u00df\u00b9\u00c3\u007f\u0085\fT&\u00c7RW\u0000\u008c\u00ad\u00acvRzJ\u001b\u00d6o\u0012i\u00d9\u00e5\u00a0)t$\u0018\u00ba\u00e3.\u00a1N\u009d\u00cb)2\u0083\u0090H\u009a/\u00e1\bX\u001f\tl\u0091#\f\u001d\u0098=\u00b6\u008c0=\t\u00e9\u0086\u000b\u0096\u00a9\u00b5\u00fa\u00ec\u0094\u0007\u009c\u001c\u00cc\u00ffD\u0001\u00a7GyM{\u00a7!\u00c2\u0004\u0013\u00dd\u00c0\u00dd=\u00d6\u000bN\u00d7\u00f1%\u00bf\u00a1\u0084\u00afc\u00bb\u00af,\u00804$\r\u0080\u008c,\u00bd\u001d\u00bd"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        k4 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(k4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k4 = jx++;
                        long i4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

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
                           switch (b2) {
                              case 0:
                                 along1[k4] = j4;
                                 if (b0 >= k) {
                                    j = along;
                                    p = new Integer[17];
                                    KProperty[] akproperty = new KProperty[c<"f">(27074, 3329430934928035483L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       Nuker2.class, b<"m">(20973, 6725818396780575493L ^ l1), b<"m">(32541, 5403450797567907279L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       Nuker2.class, b<"m">(10494, 3114897920502252060L ^ l1), b<"m">(8423, 8695946011417659953L ^ l1), 0
                                    );
                                    akproperty[2] = new MutablePropertyReference1Impl(
                                       Nuker2.class, b<"m">(20023, 8669964230036301005L ^ l1), b<"m">(31868, 1893623154789095063L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       Nuker2.class, b<"m">(8788, 2560366593833027754L ^ l1), b<"m">(27793, 3991902225380050496L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       Nuker2.class, b<"m">(22762, 6245435333616415239L ^ l1), b<"m">(22559, 1906274339206705868L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       Nuker2.class, b<"m">(21664, 5695449317039881812L ^ l1), b<"m">(31931, 6693607473329641052L ^ l1), 0
                                    );
                                    akproperty[c<"f">(32656, 417418326176110797L ^ l1)] = new PropertyReference1Impl(
                                       Nuker2.class, b<"m">(7937, 7673337392664573425L ^ l1), b<"m">(1225, 1641084174595878463L ^ l1), 0
                                    );
                                    akproperty[c<"f">(10377, 1826443706430312410L ^ l1)] = new PropertyReference1Impl(
                                       Nuker2.class, b<"m">(16541, 1989944061333973600L ^ l1), b<"m">(1599, 541113526112316640L ^ l1), 0
                                    );
                                    akproperty[c<"f">(19633, 4136305511720922089L ^ l1)] = new PropertyReference1Impl(
                                       Nuker2.class, b<"m">(17969, 7881550154161204425L ^ l1), b<"m">(23458, 2211568430091645264L ^ l1), 0
                                    );
                                    akproperty[c<"f">(26039, 3903583748597449445L ^ l1)] = new PropertyReference1Impl(
                                       Nuker2.class, b<"m">(23866, 733536929447557059L ^ l1), b<"m">(9921, 7023598928840870962L ^ l1), 0
                                    );
                                    M = akproperty;
                                    r = new Nuker2(j3);
                                    a = SettingFactory.P(
                                       r, b<"m">(9156, 7842550704039151904L ^ l1), n7.Select, k2, null, null, c<"f">(23361, 7735811471028173853L ^ l1), null
                                    );
                                    d = SettingFactory.P(r, b<"m">(11141, 2388247355767243110L ^ l1), ij.FOV, k2, null, null, c<"f">(2495, 916702018832592627L ^ l1), null);
                                    n = SettingFactory.w(
                                       r,
                                       b<"m">(16889, 7128408944321801005L ^ l1),
                                       new BlockList(null, i2, 1, null),
                                       null,
                                       null,
                                       c<"f">(2495, 916702018832592627L ^ l1),
                                       null,
                                       j2
                                    );
                                    Y = SettingFactory.i(
                                       r,
                                       l2,
                                       b<"m">(9002, 8726102187500685770L ^ l1),
                                       c<"f">(15623, 8394415060463147613L ^ l1),
                                       new IntRange(0, c<"f">(20845, 638978193756108339L ^ l1)),
                                       null,
                                       null,
                                       c<"f">(1730, 7285319291311448468L ^ l1),
                                       null
                                    );
                                    R = SettingFactory.H(
                                       r,
                                       b<"m">(31751, 6239049675852191467L ^ l1),
                                       4.2F,
                                       RangesKt.rangeTo(3.0F, 7.0F),
                                       null,
                                       null,
                                       c<"f">(20322, 5420290264878000181L ^ l1),
                                       null,
                                       i3
                                    );
                                    c = SettingFactory.i(
                                       r,
                                       l2,
                                       b<"m">(31997, 2330517095308891690L ^ l1),
                                       c<"f">(27445, 5832292595373739114L ^ l1),
                                       new IntRange(5, c<"f">(17794, 5835845516493955801L ^ l1)),
                                       null,
                                       null,
                                       c<"f">(20322, 5420290264878000181L ^ l1),
                                       null
                                    );
                                    X = SettingFactory.r(r, b<"m">(22426, 2880702969090620784L ^ l1), false, null, null, c<"f">(2495, 916702018832592627L ^ l1), k3, null);
                                    T = SettingFactory.r(r, b<"m">(29380, 6274454524055984161L ^ l1), false, null, null, c<"f">(2495, 916702018832592627L ^ l1), k3, null);
                                    S = SettingFactory.r(r, b<"m">(6455, 8118682322539475921L ^ l1), false, null, null, c<"f">(2495, 916702018832592627L ^ l1), k3, null);
                                    s = SettingFactory.r(r, b<"m">(12300, 6085582599755029212L ^ l1), false, null, null, c<"f">(2495, 916702018832592627L ^ l1), k3, null);
                                    o = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k4] = j4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u0005q\u0006\u0010$$\u00c9\u0095\u00f4v\u00f9|\u0018L\u00aa\r";
                                 k = "\u0005q\u0006\u0010$$\u00c9\u0095\u00f4v\u00f9|\u0018L\u00aa\r".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k4 = jx++;
                           i4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l3 += c0) < k1) {
                     c0 = s1.charAt(l3);
                     continue label54;
                  }

                  s1 = "\u00ff\u00c6\u0017\u0089e\u00e2Y\u0005'^\u0012Z\u00e5\u0000\u00ef2\u00db\u0099\u0012XS\u0015P\u00c3 \u00f6\u0097\u008f\u001d\u00c2\u00be\u00d2:\u00ab\u0095d\u00bd\u00c5t\u0012\u00fc6\u00de\u008d\u00cd\u00cc\u0085\u00b1\u00d5\u00947\u00e2\u00a6\u00e1\u0002\u0010)";
                  k1 = "\u00ff\u00c6\u0017\u0089e\u00e2Y\u0005'^\u0012Z\u00e5\u0000\u00ef2\u00db\u0099\u0012XS\u0015P\u00c3 \u00f6\u0097\u008f\u001d\u00c2\u00be\u00d2:\u00ab\u0095d\u00bd\u00c5t\u0012\u00fc6\u00de\u008d\u00cd\u00cc\u0085\u00b1\u00d5\u00947\u00e2\u00a6\u00e1\u0002\u0010)"
                     .length();
                  c0 = 24;
                  l3 = -1;
            }

            s2 = s1.substring(++l3, l3 + c0);
            k4 = 0;
         }
      }
   }

   public static void e(boolean var0) {
      U = var0;
   }

   public static boolean m() {
      return U;
   }

   public static boolean V() {
      boolean flag = m();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 21674;
      if (h[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])i.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/r9", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = g[ix].getBytes("ISO-8859-1");
         h[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/r9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 22786;
      if (p[ix] == null) {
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
         long jx = j[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])q.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               q.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/r9", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         p[ix] = k;
      }

      return p[ix];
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
         throw new RuntimeException("su/catlean/r9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
