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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.core.Holder;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.game.oy;
import su.catlean.game.v1;
import su.catlean.model.c;
import su.catlean.model.p8;
import su.catlean.module.Module;

public final class AutoPot extends Module {
   @NotNull
   public static final AutoPot Y;
   static final KProperty[] j;
   @NotNull
   private static final BoolSetting D;
   @NotNull
   private static final BoolSetting i;
   @NotNull
   private static final BoolSetting c;
   @NotNull
   private static final BoolSetting V;
   @NotNull
   private static final IntSetting d;
   @NotNull
   private static final BoolSetting T;
   @NotNull
   private static final EnumSetting B;
   @NotNull
   private static final IntSetting r;
   @NotNull
   private static final IntSetting X;
   @NotNull
   private static final EnumSetting S;
   @NotNull
   private static final oy y;
   private static int u;
   private static final long a = xf.a(6509146682450140354L, 6046538025950917249L, MethodHandles.lookup().lookupClass()).a(46409944619383L);
   private static final String[] e;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] n;
   private static final Integer[] o;
   private static final Map p;

   private AutoPot(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 31042401844880L;
      super(b<"s">(21282, 2208251961864659321L ^ var1), SubCategories.r(), null, ix, 4, null);
   }

   private final boolean M(char var1, long var2) {
      long ix = ((long)var1 << 48 | var2 << 16 >>> 16) ^ a;
      long jx = ix ^ 53114277717143L;
      return (Boolean)D.p(this, jx, j[0]);
   }

   private final boolean U(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 103173867719307L;
      return (Boolean)i.p(this, ix, j[1]);
   }

   private final boolean w(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 68702318124134L;
      return (Boolean)c.p(this, ix, j[2]);
   }

   private final boolean x(short var1, int var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 20961240765198L;
      return (Boolean)V.p(this, jx, j[3]);
   }

   private final int O(short var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 120625117690136L;
      return ((Number)d.p(this, jx, j[4])).intValue();
   }

   private final boolean H(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 3249573318328L;
      return (Boolean)T.p(this, ix, j[5]);
   }

   private final fd i(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 37764966277067L;
      return (fd)B.p(this, ix, j[c<"l">(11935, 7267303525186941872L ^ var1)]);
   }

   private final int v(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 65580405494976L;
      return ((Number)r.p(this, ix, j[c<"l">(25077, 7780539288995837912L ^ var1)])).intValue();
   }

   private final int J(long var1, byte var3) {
      long ix = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;
      long jx = ix ^ 135240130589660L;
      return ((Number)X.p(this, jx, j[c<"l">(25197, 2055197358707725150L ^ ix)])).intValue();
   }

   private final uv T(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 2781324991994L;
      return (uv)S.p(this, ix, j[c<"l">(23452, 550739616586318986L ^ var1)]);
   }

   private final void P(uv var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 92556248382736L;
      S.E(this, ix, j[c<"l">(15422, 1446694658306786883L ^ var2)], var1);
   }

   @Flow(
      priority = -10
   )
   private final void K(PlayerUpdateEvent var1) {
      long ix = a ^ 7882023667370L;
      long jx = ix ^ 78316697229759L;
      long k = ix ^ 57253696619721L;
      long j2 = ix ^ 132463491196814L;
      int l = (int)((ix ^ 132463491196814L) >>> 32);
      int i1 = (int)((ix ^ 132463491196814L) << 32 >>> 48);
      int j1 = (int)(j2 << 48 >>> 48);
      long k1 = ix ^ 118843227820623L;
      long l1 = ix ^ 123865603125235L;
      u = 0;
      if (this.A(k1)) {
         n8 n8 = n8.D;
         v1 v1 = new v1(kk.Q.C(k), 90.0F, false, l1, null, c<"l">(21677, 4425121072651275144L ^ ix), null);
         int k2 = c<"l">(15161, 8786600666124477466L ^ ix);
         Function0 function0 = AutoPot::d;
         int i2 = k2;
         v1 v1x = v1;
         n8.p(jx, new p8(l, (char)i1, v1x, i2, function0, j1));
      }
   }

   private final void s(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoPot.txt]
   }

   private final void k(long param1, Holder param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoPot.txt]
   }

   private final int F(Holder var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 18208201628012L;
      long jx = var2 ^ 98254922838634L;
      return p2.N.i(AutoPot::V, ix, this.T(jx)).S();
   }

   private final boolean u(Holder param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoPot.txt]
   }

   private final boolean R(ItemStack param1, long param2, Holder param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoPot.txt]
   }

   private final boolean A(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoPot.txt]
   }

   private static final boolean n() {
      long ix = a ^ 56935899444643L;
      long jx = ix ^ 94815737609100L;

      try {
         if (Y.i(jx) == fd.Health) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -4733055023316520728L, ix);
      }

      return false;
   }

   private static final Unit d() {
      long ix = a ^ 101078304305893L;
      long jx = ix ^ 61979169251443L;
      Y.s(jx);
      return Unit.INSTANCE;
   }

   private static final Unit h() {
      long ix = a ^ 41895045641259L;
      long jx = ix ^ 25128339221317L;
      long k1 = ix ^ 111835152201493L;
      int k = (int)((ix ^ 111835152201493L) >>> 32);
      int l = (int)((ix ^ 111835152201493L) << 32 >>> 48);
      int i1 = (int)(k1 << 48 >>> 48);
      y6.I(InteractionHand.MAIN_HAND, 0.0F, 0.0F, c<"l">(11935, 7267292727835837242L ^ ix), null, jx);
      Packet packet = (Packet)(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
      lh.r(k, packet, l, i1);
      int j1 = u++;
      return Unit.INSTANCE;
   }

   private static final boolean V(Holder var0, ItemStack var1) {
      long ix = a ^ 7904097101364L;
      long jx = ix ^ 76303008977345L;
      Intrinsics.checkNotNullParameter(var1, b<"s">(13983, 970258143365969258L ^ ix));
      return Y.R(var1, jx, var0);
   }

   static {
      long l1 = a ^ 44476649462456L;
      long i2 = l1 ^ 89853986341424L;
      long j2 = l1 ^ 37671946441357L;
      long l4 = l1 ^ 50356119219834L;
      int k2 = (int)((l1 ^ 50356119219834L) >>> 48);
      int l2 = (int)((l1 ^ 50356119219834L) << 16 >>> 32);
      int i3 = (int)(l4 << 48 >>> 48);
      long j3 = l1 ^ 40795883748949L;
      long k3 = l1 ^ 110067999950760L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[43];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/AutoPot/1.txt>";
      int k1 = 4705 /* encrypted table #0, raw/blobs/AutoPot/0.txt */;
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
                     e = astring;
                     g = new String[43];
                     p = new HashMap(13);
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
                     String s = "\u00d5<\u009c\u00d7/6\u00f5\u00e8\u00ab5\u00b0x1\u0005\u00b0\u00df\u00d5\u00fch\u00d6\u00d8c_\"\u00d0B\"\u00d0\u0093Z8\u00a5.\u00f4\u00c9\u00af\u0092\u00a3\u00e6\u00c6v\u001eJ\u00e6\u00f2%A\u00b9\u00e3\u00ed\u00fa\u0081e\u0083\u00bbm\u008b#\u00aad,\u00a7p\u00b4\u008dm\u00ab\u001d\u00ed\u008e\u001as\u008d\u00ed\u00acc\u00ba\"j\u00a9`\u00cb\u00db\u00c5\u008a\u00f1\u008ez\u0082\u00ec,\u0016@\u00c27\u001c\u00aa\u0080\u00dd_\u00c6\u00f2}6\u00e1\u00a3e\u00d2\u00a5\u008fb=i\u00a3\u0099\u00c4\u0080\u00eaO\u00a2";
                     int k = "\u00d5<\u009c\u00d7/6\u00f5\u00e8\u00ab5\u00b0x1\u0005\u00b0\u00df\u00d5\u00fch\u00d6\u00d8c_\"\u00d0B\"\u00d0\u0093Z8\u00a5.\u00f4\u00c9\u00af\u0092\u00a3\u00e6\u00c6v\u001eJ\u00e6\u00f2%A\u00b9\u00e3\u00ed\u00fa\u0081e\u0083\u00bbm\u008b#\u00aad,\u00a7p\u00b4\u008dm\u00ab\u001d\u00ed\u008e\u001as\u008d\u00ed\u00acc\u00ba\"j\u00a9`\u00cb\u00db\u00c5\u008a\u00f1\u008ez\u0082\u00ec,\u0016@\u00c27\u001c\u00aa\u0080\u00dd_\u00c6\u00f2}6\u00e1\u00a3e\u00d2\u00a5\u008fb=i\u00a3\u0099\u00c4\u0080\u00eaO\u00a2"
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
                                    n = along;
                                    o = new Integer[17];
                                    KProperty[] akproperty = new KProperty[c<"l">(4813, 7351856499791335925L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       AutoPot.class, b<"s">(8923, 4946965976005418400L ^ l1), b<"s">(8086, 1797655061122261241L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       AutoPot.class, b<"s">(2761, 4935140213707322777L ^ l1), b<"s">(2921, 3598500940160840717L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       AutoPot.class, b<"s">(28945, 6456340399594786409L ^ l1), b<"s">(25244, 5179449554847161852L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       AutoPot.class, b<"s">(12513, 3823324371211947964L ^ l1), b<"s">(16756, 4271430576788405785L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       AutoPot.class, b<"s">(2061, 2917074101673867099L ^ l1), b<"s">(27906, 8506347567968834155L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       AutoPot.class, b<"s">(20062, 2498104013383364875L ^ l1), b<"s">(22853, 1351882158324082225L ^ l1), 0
                                    );
                                    akproperty[c<"l">(11935, 7267281831829646761L ^ l1)] = new PropertyReference1Impl(
                                       AutoPot.class, b<"s">(2448, 2861341272536692418L ^ l1), b<"s">(6450, 7506375174665479748L ^ l1), 0
                                    );
                                    akproperty[c<"l">(25113, 9223267307725480227L ^ l1)] = new PropertyReference1Impl(
                                       AutoPot.class, b<"s">(9508, 7851491795174660687L ^ l1), b<"s">(18759, 1280541301318088245L ^ l1), 0
                                    );
                                    akproperty[c<"l">(9023, 6877204864688889871L ^ l1)] = new PropertyReference1Impl(
                                       AutoPot.class, b<"s">(14025, 2029553001294105016L ^ l1), b<"s">(27746, 8477244515103494915L ^ l1), 0
                                    );
                                    akproperty[c<"l">(15422, 1446748646246072077L ^ l1)] = new MutablePropertyReference1Impl(
                                       AutoPot.class, b<"s">(7160, 6188853894402483375L ^ l1), b<"s">(21985, 7031484456980376219L ^ l1), 0
                                    );
                                    j = akproperty;
                                    Y = new AutoPot(k3);
                                    D = SettingFactory.r(Y, b<"s">(1684, 1787131722235001335L ^ l1), true, null, null, c<"l">(31456, 849424861221124559L ^ l1), j3, null);
                                    i = SettingFactory.r(Y, b<"s">(3530, 1281656913194398358L ^ l1), true, null, null, c<"l">(31456, 849424861221124559L ^ l1), j3, null);
                                    c = SettingFactory.r(Y, b<"s">(15447, 5852019643954266920L ^ l1), true, null, null, c<"l">(31456, 849424861221124559L ^ l1), j3, null);
                                    V = SettingFactory.r(Y, b<"s">(18816, 6462289504348468979L ^ l1), true, null, null, c<"l">(31456, 849424861221124559L ^ l1), j3, null);
                                    d = SettingFactory.i(
                                       Y,
                                       j2,
                                       b<"s">(18609, 5659830132646541267L ^ l1),
                                       c<"l">(9023, 6877204864688889871L ^ l1),
                                       new IntRange(0, c<"l">(21863, 5610561784904635987L ^ l1)),
                                       null,
                                       null,
                                       c<"l">(30677, 8120120315083650272L ^ l1),
                                       null
                                    );
                                    T = SettingFactory.r(Y, b<"s">(4101, 7157143605296967538L ^ l1), true, null, null, c<"l">(31456, 849424861221124559L ^ l1), j3, null);
                                    B = SettingFactory.P(
                                       Y,
                                       b<"s">(13355, 2894493581655968577L ^ l1),
                                       fd.LackOfRegen,
                                       i2,
                                       null,
                                       null,
                                       c<"l">(31456, 849424861221124559L ^ l1),
                                       null
                                    );
                                    r = SettingFactory.i(
                                       Y,
                                       j2,
                                       b<"s">(18088, 7205123399193557440L ^ l1),
                                       c<"l">(9023, 6877204864688889871L ^ l1),
                                       new IntRange(0, c<"l">(29543, 4086494651239886939L ^ l1)),
                                       null,
                                       AutoPot::n,
                                       c<"l">(9023, 6877204864688889871L ^ l1),
                                       null
                                    );
                                    X = SettingFactory.i(
                                       Y,
                                       j2,
                                       b<"s">(8896, 261786989382114718L ^ l1),
                                       3,
                                       new IntRange(1, 3),
                                       null,
                                       null,
                                       c<"l">(12587, 8677160125244125712L ^ l1),
                                       null
                                    );
                                    S = SettingFactory.P(
                                       Y,
                                       b<"s">(17499, 9178248343213636362L ^ l1),
                                       uv.SILENT_FULL,
                                       i2,
                                       null,
                                       null,
                                       c<"l">(31456, 849424861221124559L ^ l1),
                                       null
                                    );
                                    y = new oy((short)k2, l2, (char)i3);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = k4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "Dv\u00bc\u00d3\u0092L\u0001\u00c9\u00c9\u00bci\u00b3\u00c5b'\u0090";
                                 k = "Dv\u00bc\u00d3\u0092L\u0001\u00c9\u00c9\u00bci\u00b3\u00c5b'\u0090".length();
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

                  s1 = "#\u00a0\u00fe\u0002\u00ea5t\u00f1\u00c3m\u00b1J\u00dac$\u0013(\u00c2\u0003?g\u0095\u00db/\u0085\u00b0J\u009c\u0017\u00ff:\u00b3`H\u00fcuZ\u00b5Y\u00bcv \u00c2=\u0010\u00b0\u00b8z\u0089o\u008b[\u00f4j|\u00b5\u00a5";
                  k1 = "#\u00a0\u00fe\u0002\u00ea5t\u00f1\u00c3m\u00b1J\u00dac$\u0013(\u00c2\u0003?g\u0095\u00db/\u0085\u00b0J\u009c\u0017\u00ff:\u00b3`H\u00fcuZ\u00b5Y\u00bcv \u00c2=\u0010\u00b0\u00b8z\u0089o\u008b[\u00f4j|\u00b5\u00a5"
                     .length();
                  c0 = 16;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 28482;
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
            throw new RuntimeException("su/catlean/j9", exception);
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
         throw new RuntimeException("su/catlean/j9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 21257;
      if (o[ix] == null) {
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
         long jx = n[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])p.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/j9", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         o[ix] = k;
      }

      return o[ix];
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
         throw new RuntimeException("su/catlean/j9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
