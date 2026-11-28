package su.catlean.module.player;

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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PickUpBlockEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.game.v1;
import su.catlean.model.ii;
import su.catlean.model.p8;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class MiddleClickPearl extends Module {
   @NotNull
   public static final MiddleClickPearl r;
   static final KProperty[] F;
   @NotNull
   private static final EnumSetting C;
   @NotNull
   private static final EnumSetting Z;
   @NotNull
   private static final EnumSetting J;
   @NotNull
   private static final EnumSetting I;
   @NotNull
   private static final BoolSetting O;
   @NotNull
   private static final BoolSetting h;
   @NotNull
   private static final IntSetting o;
   @NotNull
   private static final BoolSetting V;
   @NotNull
   private static final IntSetting N;
   @NotNull
   private static final IntSetting q;
   @NotNull
   private static final BoolSetting t;
   @NotNull
   private static final ii W;
   private static boolean w;
   private static final long a = xf.a(7387939068562712977L, 6543497378781707053L, MethodHandles.lookup().lookupClass()).a(70133979386849L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] i;
   private static final Map j;

   private MiddleClickPearl(short var1, int var2, char var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 14401529018549L;
      super(b<"q">(16921, 3935056172784224971L ^ ix), SubCategories.J(), null, jx, 4, null);
   }

   private final dn H(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 18154874928128L;
      return (dn)C.p(this, ix, F[0]);
   }

   private final dn R(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 137358952522899L;
      return (dn)Z.p(this, ix, F[1]);
   }

   private final dn v(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 61399633433175L;
      return (dn)J.p(this, ix, F[2]);
   }

   private final dn c(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 132229533308959L;
      return (dn)I.p(this, ix, F[3]);
   }

   private final boolean Y(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 48662084630573L;
      return (Boolean)O.p(this, ix, F[4]);
   }

   private final boolean m(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 70758025906706L;
      return (Boolean)h.p(this, ix, F[5]);
   }

   private final int G(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 57969572736954L;
      return ((Number)o.p(this, ix, F[c<"k">(32590, 7535209542229386224L ^ var1)])).intValue();
   }

   private final boolean t(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 12805991211645L;
      return (Boolean)V.p(this, ix, F[c<"k">(6751, 1348081096461077311L ^ var1)]);
   }

   private final int X(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 3105331578077L;
      return ((Number)N.p(this, ix, F[c<"k">(15899, 7093842067417483720L ^ var1)])).intValue();
   }

   private final int h(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 77387456929039L;
      return ((Number)q.p(this, ix, F[c<"k">(27469, 8576467859231753549L ^ var1)])).intValue();
   }

   private final boolean b(int var1, char var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 124153986224619L;
      return (Boolean)t.p(this, jx, F[c<"k">(20045, 1786490486099127468L ^ ix)]);
   }

   @Flow
   private final void O(PickUpBlockEvent var1) {
      var1.cancel();
   }

   @Flow(
      priority = -10
   )
   private final void T(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/MiddleClickPearl.txt]
   }

   @Flow
   private final void K(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/MiddleClickPearl.txt]
   }

   private final boolean i(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/MiddleClickPearl.txt]
   }

   private final void M(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/MiddleClickPearl.txt]
   }

   private final void A(int param1, int param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/MiddleClickPearl.txt]
   }

   private final void O(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/MiddleClickPearl.txt]
   }

   private final void q(int var1, short var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 7048505259816L;
      long j2 = ix ^ 62852855187737L;
      int k = (int)((ix ^ 62852855187737L) >>> 32);
      int l = (int)((ix ^ 62852855187737L) << 32 >>> 48);
      int i1 = (int)(j2 << 48 >>> 48);
      long j1 = ix ^ 1048127345815L;
      long k1 = ix ^ 127309305659563L;
      long l1 = ix ^ 54924713640292L;
      if (this.i(k1)) {
         n8 n8 = n8.D;
         v1 v1 = new v1(lz.l(j1).getYRot(), 90.0F, false, l1, null, c<"k">(26676, 741723966028015737L ^ ix), null);
         int k2 = c<"k">(21134, 3305791076261647070L ^ ix);
         Function0 function0 = MiddleClickPearl::r;
         int i2 = k2;
         v1 v1x = v1;
         n8.p(jx, new p8(k, (char)l, v1x, i2, function0, i1));
      }
   }

   private static final boolean k() {
      long ix = a ^ 73934675169802L;
      long jx = ix ^ 44878070971331L;
      int[] aint = xm.a<"m">(478786621952134424L, ix);

      try {
         boolean flag = r.Y(jx);
         if (aint == null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 489491420213765614L, ix);
      }

      return false;
   }

   private static final Unit q(int param0, int param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/MiddleClickPearl.txt]
   }

   private static final Unit r() {
      long ix = a ^ 16275066745026L;
      long jx = ix ^ 94224945360119L;
      long k = ix ^ 16508902259753L;
      long l = ix ^ 17034311520293L;
      p2 p2 = p2.N;
      p2 p2x = p2.N;
      Item[] aitem = new Item[1];
      Item item = Items.EXPERIENCE_BOTTLE;
      Intrinsics.checkNotNullExpressionValue(Items.EXPERIENCE_BOTTLE, b<"q">(7183, 555031982678092452L ^ ix));
      aitem[0] = item;
      p2.E(p2x.T(aitem, jx).S(), l, r.h(k));
      return Unit.INSTANCE;
   }

   public static final void n(char var0, short var1, int var2, jc var3) {
      long ix = ((long)var0 << 48 | (long)var1 << 48 >>> 16 | (long)var2 << 32 >>> 32) ^ a;
      long jx = ix ^ 7167755672611L;
      var3.M(jx);
   }

   public static final void l(char var0, jc var1, char var2, int var3) {
      long ix = ((long)var0 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      int jx = (int)((ix ^ 83066169710939L) >>> 32);
      int k = (int)((ix ^ 83066169710939L) << 32 >>> 32);
      var1.A(jx, k);
   }

   public static final boolean D(MiddleClickPearl var0, long var1) {
      var1 = a ^ var1;
      long l = var1 ^ 127151193216638L;
      int ix = (int)((var1 ^ 127151193216638L) >>> 32);
      int jx = (int)((var1 ^ 127151193216638L) << 32 >>> 48);
      int k = (int)(l << 48 >>> 48);
      return var0.b(ix, (char)jx, (char)k);
   }

   public static final void M(long var0, jc var2) {
      var0 = a ^ var0;
      long ix = var0 ^ 56829780130103L;
      var2.O(ix);
   }

   public static final void F(int var0, jc var1, int var2, char var3) {
      long ix = ((long)var0 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long i1 = ix ^ 70133108207244L;
      int jx = (int)((ix ^ 70133108207244L) >>> 32);
      int k = (int)((ix ^ 70133108207244L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      var1.q(jx, (short)k, (short)l);
   }

   static {
      long l1 = a ^ 71373244614083L;
      long i2 = l1 ^ 43564242420295L;
      long j2 = l1 ^ 92792688579322L;
      long k4 = l1 ^ 32589462707958L;
      int k2 = (int)((l1 ^ 32589462707958L) >>> 48);
      int l2 = (int)((l1 ^ 32589462707958L) << 16 >>> 32);
      int i3 = (int)(k4 << 48 >>> 48);
      long j3 = l1 ^ 91523033693730L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[45];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/MiddleClickPearl/2.txt>";
      int k1 = 6302 /* encrypted table #0, raw/blobs/MiddleClickPearl/0.txt */;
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
                     d = new String[45];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[25];
                     int jx = 0;
                     String s = "<encrypted string table #3 — raw/blobs/MiddleClickPearl/3.txt>";
                     int k = 783 /* encrypted table #1, raw/blobs/MiddleClickPearl/1.txt */;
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
                                    g = along;
                                    i = new Integer[25];
                                    KProperty[] akproperty = new KProperty[c<"k">(26617, 5061159761895626053L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       MiddleClickPearl.class, b<"q">(29645, 3321814047604338778L ^ l1), b<"q">(699, 3264179294374428975L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       MiddleClickPearl.class, b<"q">(21346, 6851663201500090579L ^ l1), b<"q">(5250, 3154673604357166887L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       MiddleClickPearl.class, b<"q">(11192, 2874106376278190081L ^ l1), b<"q">(9865, 1673260041868059950L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       MiddleClickPearl.class, b<"q">(3656, 8299915509723303414L ^ l1), b<"q">(21446, 1771835847223890006L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       MiddleClickPearl.class, b<"q">(4392, 3288482831560512187L ^ l1), b<"q">(9490, 9167355564538504880L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       MiddleClickPearl.class, b<"q">(11025, 3040221110682232999L ^ l1), b<"q">(6981, 2859881097550141652L ^ l1), 0
                                    );
                                    akproperty[c<"k">(30492, 5589998038123873698L ^ l1)] = new PropertyReference1Impl(
                                       MiddleClickPearl.class, b<"q">(6956, 6260216269540989061L ^ l1), b<"q">(10035, 3290286291447293080L ^ l1), 0
                                    );
                                    akproperty[c<"k">(1444, 1197868973614462732L ^ l1)] = new PropertyReference1Impl(
                                       MiddleClickPearl.class, b<"q">(29586, 6594236158584156198L ^ l1), b<"q">(14772, 8604073097816554018L ^ l1), 0
                                    );
                                    akproperty[c<"k">(11281, 9022938644683513512L ^ l1)] = new PropertyReference1Impl(
                                       MiddleClickPearl.class, b<"q">(12697, 300131707402400310L ^ l1), b<"q">(26616, 7901602009379693643L ^ l1), 0
                                    );
                                    akproperty[c<"k">(24115, 9153744025763130526L ^ l1)] = new PropertyReference1Impl(
                                       MiddleClickPearl.class, b<"q">(27838, 4630179827931737888L ^ l1), b<"q">(11061, 5504514242066229417L ^ l1), 0
                                    );
                                    akproperty[c<"k">(8088, 6659581660989189436L ^ l1)] = new PropertyReference1Impl(
                                       MiddleClickPearl.class, b<"q">(30672, 7081035853385823347L ^ l1), b<"q">(6939, 7502884057496066227L ^ l1), 0
                                    );
                                    F = akproperty;
                                    r = new MiddleClickPearl((short)k2, l2, (char)i3);
                                    C = SettingFactory.P(r, b<"q">(19869, 2324199586320731705L ^ l1), dn.XP, i2, null, null, c<"k">(21791, 800580882521499577L ^ l1), null);
                                    Z = SettingFactory.P(
                                       r, b<"q">(27285, 5189360165775927605L ^ l1), dn.PEARL, i2, null, null, c<"k">(26676, 741750509507877515L ^ l1), null
                                    );
                                    J = SettingFactory.P(
                                       r, b<"q">(31605, 7204659961503938752L ^ l1), dn.FRIEND, i2, null, null, c<"k">(26676, 741750509507877515L ^ l1), null
                                    );
                                    I = SettingFactory.P(
                                       r, b<"q">(383, 6016532428071633604L ^ l1), dn.FIREWORK, i2, null, null, c<"k">(26676, 741750509507877515L ^ l1), null
                                    );
                                    O = SettingFactory.r(r, b<"q">(21085, 6885132056092496367L ^ l1), true, null, null, c<"k">(26676, 741750509507877515L ^ l1), j3, null);
                                    h = SettingFactory.r(r, b<"q">(18569, 3619359840168102713L ^ l1), true, null, null, c<"k">(26676, 741750509507877515L ^ l1), j3, null);
                                    o = SettingFactory.i(
                                       r,
                                       j2,
                                       b<"q">(18999, 4055518296881547688L ^ l1),
                                       c<"k">(23453, 4256669668961724724L ^ l1),
                                       new IntRange(0, c<"k">(14670, 3667890963306466286L ^ l1)),
                                       null,
                                       MiddleClickPearl::k,
                                       c<"k">(15899, 7093733692065008816L ^ l1),
                                       null
                                    );
                                    V = SettingFactory.r(r, b<"q">(31056, 5687894460834020077L ^ l1), true, null, null, c<"k">(26676, 741750509507877515L ^ l1), j3, null);
                                    N = SettingFactory.i(
                                       r,
                                       j2,
                                       b<"q">(30595, 5132674764747469870L ^ l1),
                                       c<"k">(2738, 7581524387506288649L ^ l1),
                                       new IntRange(0, c<"k">(5527, 8985689019639162681L ^ l1)),
                                       null,
                                       null,
                                       c<"k">(10075, 4129577003221800446L ^ l1),
                                       null
                                    );
                                    q = SettingFactory.i(
                                       r,
                                       j2,
                                       b<"q">(18630, 8854415020338793322L ^ l1),
                                       1,
                                       new IntRange(1, c<"k">(16514, 4939068869736084014L ^ l1)),
                                       null,
                                       null,
                                       c<"k">(23566, 5541186196329836211L ^ l1),
                                       null
                                    );
                                    t = SettingFactory.r(r, b<"q">(5150, 5056910116617852807L ^ l1), true, null, null, c<"k">(26676, 741750509507877515L ^ l1), j3, null);
                                    W = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = j4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u008e\u0084J\u00f6\u0016{\u0016\u0092\u001a\u00f5wI'=b\u0084";
                                 k = "\u008e\u0084J\u00f6\u0016{\u0016\u0092\u001a\u00f5wI'=b\u0084".length();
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

                  s1 = "o$\u00b0\u00a7D\u00e53#s\u0098\u0093\u0005H\u00c4mm\u001e\u00f2\u00de\u00f7\u00dbwY\u00e1\u00fb\u0011G@\u00ba\u00f2\u00c9\u00cb(mq\u008d\u00b4\u00e9\u0084\u00d7X,\u001dY}\u00c2\u00f3\u00d7R\u0090\u00eb\u00aa\u00f9\u0003u\u00d3\u0092\u00ab\u00ef\u00e7\u00ac\u00f4q\u00ffP\u008fB\u009b\u00feK\u00a7\u0095\u00cd";
                  k1 = "o$\u00b0\u00a7D\u00e53#s\u0098\u0093\u0005H\u00c4mm\u001e\u00f2\u00de\u00f7\u00dbwY\u00e1\u00fb\u0011G@\u00ba\u00f2\u00c9\u00cb(mq\u008d\u00b4\u00e9\u0084\u00d7X,\u001dY}\u00c2\u00f3\u00d7R\u0090\u00eb\u00aa\u00f9\u0003u\u00d3\u0092\u00ab\u00ef\u00e7\u00ac\u00f4q\u00ffP\u008fB\u009b\u00feK\u00a7\u0095\u00cd"
                     .length();
                  c0 = ' ';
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 5108;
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
            throw new RuntimeException("su/catlean/jc", exception);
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
         throw new RuntimeException("su/catlean/jc" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 25325;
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
            throw new RuntimeException("su/catlean/jc", exception);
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
         throw new RuntimeException("su/catlean/jc" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
