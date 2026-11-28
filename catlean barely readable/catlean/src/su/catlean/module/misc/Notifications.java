package su.catlean.module.misc;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.protocol.game.ServerboundChatPacket;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.PlayerEntityDeathEvent;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.network.SendPacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.event.events.world.EntityRemove;
import su.catlean.event.events.world.EntitySpawn;
import su.catlean.game.z;
import su.catlean.model.g;
import su.catlean.model.ii;
import su.catlean.model.l;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class Notifications extends Module {
   @NotNull
   public static final Notifications Z;
   static final KProperty[] U;
   @NotNull
   private static final BoolSetting y;
   @NotNull
   private static final BoolSetting N;
   @NotNull
   private static final BoolSetting D;
   @NotNull
   private static final BoolSetting w;
   @NotNull
   private static final BoolSetting O;
   @NotNull
   private static final BoolSetting W;
   @NotNull
   private static final BoolSetting r;
   @NotNull
   private static final IntSetting s;
   @NotNull
   private static final IntSetting Q;
   @NotNull
   private static final BoolSetting c;
   @NotNull
   private static final EnumSetting q;
   @NotNull
   private static final EnumSetting R;
   @NotNull
   private static final BoolSetting M;
   @NotNull
   private static final BoolSetting a;
   @NotNull
   private static final BoolSetting S;
   @NotNull
   private static final EnumSetting u;
   @NotNull
   private static final BoolSetting Y;
   @NotNull
   private static final EnumSetting h;
   @NotNull
   private static final z F;
   @NotNull
   private static final z I;
   @NotNull
   private static final z j;
   @NotNull
   private static final z B;
   @NotNull
   private static final z C;
   @NotNull
   private static final z d;
   @NotNull
   private static final z X;
   @NotNull
   private static final ii i;
   @NotNull
   private static final ii p;
   @NotNull
   private static final ii L;
   @NotNull
   private static final ii v;
   @NotNull
   private static final ii o;
   @NotNull
   private static final ii T;
   @NotNull
   private static final ii V;
   @NotNull
   private static final ii J;
   @NotNull
   private static final ii t;
   @NotNull
   private static final List e;
   @NotNull
   private static final List H;
   @NotNull
   private static final ConcurrentHashMap G;
   private static boolean g;
   private static int P;
   private static final long n = xf.a(-6631140865288601732L, 2272409698294049634L, MethodHandles.lookup().lookupClass()).a(183779424557835L);
   private static final String[] ab;
   private static final String[] fb;
   private static final Map gb = new HashMap(13);
   private static final long[] hb;
   private static final Integer[] lb;
   private static final Map mb;
   private static final long[] nb;
   private static final Long[] ob;
   private static final Map pb;

   private Notifications(long var1) {
      var1 = n ^ var1;
      long ix = var1 ^ 3164746739562L;
      super(b<"m">(28121, 4093622658808152521L ^ var1), SubCategories.K(), null, ix, 4, null);
   }

   private final boolean X(long var1) {
      var1 = n ^ var1;
      long ix = var1 ^ 14864877519441L;
      return (Boolean)y.p(this, ix, U[0]);
   }

   private final boolean b(long var1) {
      var1 = n ^ var1;
      long ix = var1 ^ 45834305031581L;
      return (Boolean)N.p(this, ix, U[1]);
   }

   private final boolean H(long var1) {
      var1 = n ^ var1;
      long ix = var1 ^ 92892928540440L;
      return (Boolean)D.p(this, ix, U[2]);
   }

   private final boolean C(long var1) {
      var1 = n ^ var1;
      long ix = var1 ^ 54611535093108L;
      return (Boolean)w.p(this, ix, U[3]);
   }

   private final boolean O(long var1) {
      var1 = n ^ var1;
      long ix = var1 ^ 36684313273040L;
      return (Boolean)O.p(this, ix, U[4]);
   }

   private final boolean T(int var1, int var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ n;
      long jx = ix ^ 92043490812074L;
      return (Boolean)W.p(this, jx, U[5]);
   }

   private final boolean J(long var1) {
      var1 = n ^ var1;
      long ix = var1 ^ 6840167191797L;
      return (Boolean)r.p(this, ix, U[c<"t">(17914, 2653505140145416290L ^ var1)]);
   }

   private final int q(long var1) {
      var1 = n ^ var1;
      long ix = var1 ^ 1356088533565L;
      return ((Number)s.p(this, ix, U[c<"t">(30950, 880077221232960443L ^ var1)])).intValue();
   }

   private final int s(long var1) {
      var1 = n ^ var1;
      long ix = var1 ^ 35452154267882L;
      return ((Number)Q.p(this, ix, U[c<"t">(2167, 5987704040788244974L ^ var1)])).intValue();
   }

   private final boolean N(long var1) {
      var1 = n ^ var1;
      long ix = var1 ^ 69182138130838L;
      return (Boolean)c.p(this, ix, U[c<"t">(23451, 720819784038515539L ^ var1)]);
   }

   private final q9 r(long var1) {
      var1 = n ^ var1;
      long ix = var1 ^ 107228121374309L;
      return (q9)q.p(this, ix, U[c<"t">(13893, 7534673850278039890L ^ var1)]);
   }

   private final q9 x(long var1) {
      var1 = n ^ var1;
      long ix = var1 ^ 122563018757192L;
      return (q9)R.p(this, ix, U[c<"t">(32281, 4542580140165174030L ^ var1)]);
   }

   private final boolean S(long var1) {
      var1 = n ^ var1;
      long ix = var1 ^ 31125408485138L;
      return (Boolean)M.p(this, ix, U[c<"t">(27873, 4192346353113504395L ^ var1)]);
   }

   private final boolean w(long var1) {
      var1 = n ^ var1;
      long ix = var1 ^ 116058455953726L;
      return (Boolean)a.p(this, ix, U[c<"t">(12760, 1463203640632646051L ^ var1)]);
   }

   private final boolean v(long var1) {
      var1 = n ^ var1;
      long ix = var1 ^ 56648125752443L;
      return (Boolean)S.p(this, ix, U[c<"t">(9211, 96934317950762703L ^ var1)]);
   }

   private final q9 h(long var1) {
      var1 = n ^ var1;
      long ix = var1 ^ 56538953537896L;
      return (q9)u.p(this, ix, U[c<"t">(3066, 8328238024331537382L ^ var1)]);
   }

   private final boolean U(long var1) {
      var1 = n ^ var1;
      long ix = var1 ^ 97836614515553L;
      return (Boolean)Y.p(this, ix, U[c<"t">(13211, 4139532445363646876L ^ var1)]);
   }

   private final q9 d(long var1) {
      var1 = n ^ var1;
      long ix = var1 ^ 36696263529600L;
      return (q9)h.p(this, ix, U[c<"t">(11169, 8437170310392465012L ^ var1)]);
   }

   @NotNull
   public final ii Q() {
      return T;
   }

   public final boolean R() {
      return g;
   }

   public final void g(boolean var1) {
      g = var1;
   }

   @Flow
   private final void l(Render2DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Notifications.txt]
   }

   @Flow
   private final void Q(SendPacket var1) {
      long ix = n ^ 52647169246712L;

      try {
         if (var1.getPacket() instanceof ServerboundChatPacket) {
            V.l();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -7598947000852193014L, ix);
      }
   }

   @Flow
   private final void g(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Notifications.txt]
   }

   @Flow
   private final void T(EntitySpawn param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Notifications.txt]
   }

   @Flow
   private final void v(EntityRemove param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Notifications.txt]
   }

   @Flow
   private final void z(PlayerEntityDeathEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Notifications.txt]
   }

   @Flow
   private final void w(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Notifications.txt]
   }

   private final String g(long var1, long var3) {
      var3 = n ^ var3;
      String sx = b<"m">(17287, 7630276623193890509L ^ var3);
      Object[] aobject = new Object[]{(float)var1 / 1000.0F};
      String s1 = String.format(sx, Arrays.copyOf(aobject, aobject.length));
      Intrinsics.checkNotNullExpressionValue(s1, b<"m">(30220, 4264269438946798423L ^ var3));
      return s1;
   }

   private final void J(long param1, GuiGraphicsExtractor param3, z param4, z param5, String param6, String param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Notifications.txt]
   }

   public final void r(long param1, @NotNull String param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Notifications.txt]
   }

   private final int Y(ItemStack var1) {
      return (int)((var1.getMaxDamage() - var1.getDamageValue()) / Math.max(0.1, (double)var1.getMaxDamage()) * 100.0F);
   }

   private static final boolean n() {
      long ix = n ^ 1047634857111L;
      long jx = ix ^ 71914050095494L;
      return Z.J(jx);
   }

   private static final boolean A() {
      long ix = n ^ 100526327719437L;
      long jx = ix ^ 29659911922460L;
      return Z.J(jx);
   }

   private static final boolean I() {
      long ix = n ^ 139596167017182L;
      long jx = ix ^ 94706578126706L;

      try {
         if (Z.x(jx) != q9.OFF) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -6796691732591323604L, ix);
      }

      return false;
   }

   private static final boolean M() {
      long ix = n ^ 85823363936451L;
      long jx = ix ^ 113089091401071L;

      try {
         if (Z.x(jx) != q9.OFF) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 2571691834646713393L, ix);
      }

      return false;
   }

   private static final boolean k() {
      long ix = n ^ 15168279881829L;
      long jx = ix ^ 40817086377417L;

      try {
         if (Z.x(jx) != q9.OFF) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -354025303102583657L, ix);
      }

      return false;
   }

   private static final boolean L() {
      long ix = n ^ 78042471899170L;
      long jx = ix ^ 55225039677614L;

      try {
         if (Z.h(jx) != q9.OFF) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 8309551351972332752L, ix);
      }

      return false;
   }

   private static final boolean Y(List var0, Entry var1) {
      long ix = n ^ 73330771220942L;
      Module[] a_71 = xm.a<"m">(730208862546388215L, ix);
      Intrinsics.checkNotNullParameter(var1, b<"m">(23346, 3038255563555401868L ^ ix));
      Module[] a_7 = a_71;
      a_71 = (Module[])var1.getKey();
      Intrinsics.checkNotNullExpressionValue(a_71, b<"m">(9986, 963482810417122502L ^ ix));
      String sx = (String)a_71;

      try {
         boolean flag = var0.contains(sx);
         if (a_7 == null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 773898572640615740L, ix);
      }

      return false;
   }

   private static final boolean Z(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long l2 = n ^ 9335271199009L;
      long i3 = l2 ^ 107361919034259L;
      long j3 = l2 ^ 126144991498706L;
      long k3 = l2 ^ 99842917719499L;
      long l3 = l2 ^ 1380956029295L;
      long i4 = l2 ^ 6700714175927L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i2 = 1; i2 < 8; i2++) {
         abyte5[i2] = (byte)(l2 << i2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[131];
      int j2 = 0;
      String s2 = "<encrypted string table #2 — raw/blobs/Notifications/2.txt>";
      int k2 = 15908 /* encrypted table #0, raw/blobs/Notifications/0.txt */;
      char c0 = 16;
      int j4 = -1;

      label72:
      while (true) {
         String s3 = s2.substring(++j4, j4 + c0);
         int k5 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = b(abyte4).intern();
            switch (k5) {
               case 0:
                  astring[j2++] = s4;
                  if ((j4 += c0) >= k2) {
                     ab = astring;
                     fb = new String[131];
                     mb = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(l2 << i1 * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[60];
                     int j1 = 0;
                     String s1 = "<encrypted string table #3 — raw/blobs/Notifications/3.txt>";
                     int k1 = 1901 /* encrypted table #1, raw/blobs/Notifications/1.txt */;
                     byte b1 = 0;

                     label54:
                     while (true) {
                        k5 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(k5, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        k5 = j1++;
                        long i5 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long l1 = i5;
                           byte[] abyte3 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(l1 >>> 56),
                                 (byte)(l1 >>> 48),
                                 (byte)(l1 >>> 40),
                                 (byte)(l1 >>> 32),
                                 (byte)(l1 >>> 24),
                                 (byte)(l1 >>> 16),
                                 (byte)(l1 >>> 8),
                                 (byte)l1
                              }
                           );
                           long j5 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along2[k5] = j5;
                                 if (b1 >= k1) {
                                    hb = along1;
                                    lb = new Integer[60];
                                    pb = new HashMap(13);
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte5[ix] = (byte)(l2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                                    long[] along = new long[3];
                                    int jx = 0;
                                    String sx = "#\u000bK\u00e7\u0089\u0088\u0016\nI\u009fd\u00d5WL1\u00eeB\u00d7-\u00ad\u00d1~\u00be\u00ab";
                                    int k = "#\u000bK\u00e7\u0089\u0088\u0016\nI\u009fd\u00d5WL1\u00eeB\u00d7-\u00ad\u00d1~\u00be\u00ab".length();
                                    byte b0 = 0;

                                    do {
                                       int k4 = b0;
                                       b0 += 8;
                                       byte[] abyte = sx.substring(k4, b0).getBytes("ISO-8859-1");
                                       k4 = jx++;
                                       long l = (abyte[0] & 255L) << 56
                                          | (abyte[1] & 255L) << 48
                                          | (abyte[2] & 255L) << 40
                                          | (abyte[3] & 255L) << 32
                                          | (abyte[4] & 255L) << 24
                                          | (abyte[5] & 255L) << 16
                                          | (abyte[6] & 255L) << 8
                                          | abyte[7] & 255L;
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
                                       j5 = (abyte1[0] & 255L) << 56
                                          | (abyte1[1] & 255L) << 48
                                          | (abyte1[2] & 255L) << 40
                                          | (abyte1[3] & 255L) << 32
                                          | (abyte1[4] & 255L) << 24
                                          | (abyte1[5] & 255L) << 16
                                          | (abyte1[6] & 255L) << 8
                                          | abyte1[7] & 255L;
                                       byte b4 = -1;
                                       along[k4] = j5;
                                    } while (b0 < k);

                                    nb = along;
                                    ob = new Long[3];
                                    KProperty[] akproperty = new KProperty[c<"t">(29894, 2640817155188809609L ^ l2)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       Notifications.class, b<"m">(32111, 6979364198070197835L ^ l2), b<"m">(9284, 3495949430237185856L ^ l2), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       Notifications.class, b<"m">(22290, 7605881063758181499L ^ l2), b<"m">(25569, 4924790848581861628L ^ l2), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       Notifications.class, b<"m">(32317, 715094149786246454L ^ l2), b<"m">(25194, 7317340700489318746L ^ l2), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       Notifications.class, b<"m">(3227, 2642502080388755432L ^ l2), b<"m">(9643, 634296295069239012L ^ l2), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       Notifications.class, b<"m">(24679, 6565188116840285053L ^ l2), b<"m">(10035, 2030318969020761121L ^ l2), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       Notifications.class, b<"m">(25517, 7770388952170987675L ^ l2), b<"m">(4606, 2110633972881191598L ^ l2), 0
                                    );
                                    akproperty[c<"t">(24585, 2031521429791067006L ^ l2)] = new PropertyReference1Impl(
                                       Notifications.class, b<"m">(21605, 6914742405080201071L ^ l2), b<"m">(23513, 7974201879209523412L ^ l2), 0
                                    );
                                    akproperty[c<"t">(11525, 5865348459477010013L ^ l2)] = new PropertyReference1Impl(
                                       Notifications.class, b<"m">(31110, 4393943558976871123L ^ l2), b<"m">(11486, 3340984314510200796L ^ l2), 0
                                    );
                                    akproperty[c<"t">(2167, 5987689782611190580L ^ l2)] = new PropertyReference1Impl(
                                       Notifications.class, b<"m">(32552, 6641299864320449602L ^ l2), b<"m">(2726, 7374372976085887444L ^ l2), 0
                                    );
                                    akproperty[c<"t">(2030, 6836735747109170330L ^ l2)] = new PropertyReference1Impl(
                                       Notifications.class, b<"m">(11696, 6389013979785449124L ^ l2), b<"m">(7254, 3002514661321834423L ^ l2), 0
                                    );
                                    akproperty[c<"t">(29530, 7914514008122611753L ^ l2)] = new PropertyReference1Impl(
                                       Notifications.class, b<"m">(4261, 4901767835452371855L ^ l2), b<"m">(2108, 8661913725133974375L ^ l2), 0
                                    );
                                    akproperty[c<"t">(27200, 7439614452624277796L ^ l2)] = new PropertyReference1Impl(
                                       Notifications.class, b<"m">(2445, 5735471986248903278L ^ l2), b<"m">(2804, 4384943006600587689L ^ l2), 0
                                    );
                                    akproperty[c<"t">(11665, 5953993526220228298L ^ l2)] = new PropertyReference1Impl(
                                       Notifications.class, b<"m">(22874, 7978380373670640255L ^ l2), b<"m">(11035, 8569201675930224663L ^ l2), 0
                                    );
                                    akproperty[c<"t">(26276, 3903750210648559081L ^ l2)] = new PropertyReference1Impl(
                                       Notifications.class, b<"m">(24406, 4849619811013934177L ^ l2), b<"m">(10177, 6196121337655215296L ^ l2), 0
                                    );
                                    akproperty[c<"t">(23574, 8422699825175132031L ^ l2)] = new PropertyReference1Impl(
                                       Notifications.class, b<"m">(6933, 5217750074652686380L ^ l2), b<"m">(29883, 7637593733232400348L ^ l2), 0
                                    );
                                    akproperty[c<"t">(31044, 6596712730128339497L ^ l2)] = new PropertyReference1Impl(
                                       Notifications.class, b<"m">(30962, 1543625692294454155L ^ l2), b<"m">(23824, 4502564547852975688L ^ l2), 0
                                    );
                                    akproperty[c<"t">(13211, 4139651578077255885L ^ l2)] = new PropertyReference1Impl(
                                       Notifications.class, b<"m">(5527, 8463445226203608786L ^ l2), b<"m">(11687, 8217422864697609903L ^ l2), 0
                                    );
                                    akproperty[c<"t">(9394, 5107025523536465913L ^ l2)] = new PropertyReference1Impl(
                                       Notifications.class, b<"m">(1207, 9164131860826187669L ^ l2), b<"m">(28543, 7670653191633210448L ^ l2), 0
                                    );
                                    U = akproperty;
                                    Z = new Notifications(k3);
                                    y = SettingFactory.r(Z, b<"m">(14807, 5511654087438260867L ^ l2), false, null, null, c<"t">(11665, 5953993526220228298L ^ l2), i4, null);
                                    N = SettingFactory.r(Z, b<"m">(15840, 4784590418824158933L ^ l2), false, null, null, c<"t">(11665, 5953993526220228298L ^ l2), i4, null);
                                    D = SettingFactory.r(Z, b<"m">(1265, 72992424052549527L ^ l2), false, null, null, c<"t">(11665, 5953993526220228298L ^ l2), i4, null);
                                    w = SettingFactory.r(Z, b<"m">(12982, 7417474531980693919L ^ l2), false, null, null, c<"t">(11665, 5953993526220228298L ^ l2), i4, null);
                                    O = SettingFactory.r(Z, b<"m">(4272, 1022294757219300347L ^ l2), false, null, null, c<"t">(11665, 5953993526220228298L ^ l2), i4, null);
                                    W = SettingFactory.r(Z, b<"m">(11305, 3003537640581812051L ^ l2), false, null, null, c<"t">(11665, 5953993526220228298L ^ l2), i4, null);
                                    r = SettingFactory.r(Z, b<"m">(14344, 8973070919191681891L ^ l2), false, null, null, c<"t">(11665, 5953993526220228298L ^ l2), i4, null);
                                    s = SettingFactory.i(
                                       Z,
                                       l3,
                                       b<"m">(12271, 769936967921814738L ^ l2),
                                       5,
                                       new IntRange(0, c<"t">(27531, 4505805247098667259L ^ l2)),
                                       null,
                                       Notifications::n,
                                       c<"t">(2167, 5987689782611190580L ^ l2),
                                       null
                                    );
                                    Q = SettingFactory.i(
                                       Z,
                                       l3,
                                       b<"m">(5815, 4616547728699094467L ^ l2),
                                       0,
                                       new IntRange(0, c<"t">(27531, 4505805247098667259L ^ l2)),
                                       null,
                                       Notifications::A,
                                       c<"t">(2167, 5987689782611190580L ^ l2),
                                       null
                                    );
                                    c = SettingFactory.r(Z, b<"m">(11696, 6389013979785449124L ^ l2), false, null, null, c<"t">(11665, 5953993526220228298L ^ l2), i4, null);
                                    q = SettingFactory.P(
                                       Z, b<"m">(31263, 2889688938137295187L ^ l2), q9.BOTH, j3, null, null, c<"t">(11665, 5953993526220228298L ^ l2), null
                                    );
                                    R = SettingFactory.P(
                                       Z, b<"m">(15565, 5609683728055492593L ^ l2), q9.BOTH, j3, null, null, c<"t">(11665, 5953993526220228298L ^ l2), null
                                    );
                                    M = SettingFactory.r(Z, b<"m">(31241, 6731724273832499462L ^ l2), true, null, Notifications::I, 4, i4, null);
                                    a = SettingFactory.r(Z, b<"m">(18800, 1672646215553952274L ^ l2), false, null, Notifications::M, 4, i4, null);
                                    S = SettingFactory.r(Z, b<"m">(26628, 7461507600240348019L ^ l2), true, null, Notifications::k, 4, i4, null);
                                    u = SettingFactory.P(
                                       Z, b<"m">(3858, 3095703667832712277L ^ l2), q9.BOTH, j3, null, null, c<"t">(11665, 5953993526220228298L ^ l2), null
                                    );
                                    Y = SettingFactory.r(Z, b<"m">(28095, 3690282776754949801L ^ l2), false, null, Notifications::L, 4, i4, null);
                                    h = SettingFactory.P(
                                       Z, b<"m">(31052, 5152210123790555698L ^ l2), q9.BOTH, j3, null, null, c<"t">(11665, 5953993526220228298L ^ l2), null
                                    );
                                    F = new z(
                                       b<"m">(15362, 5798781061331181338L ^ l2),
                                       i3,
                                       c<"t">(3515, 2454779606965298924L ^ l2),
                                       c<"t">(32016, 1658691529552811628L ^ l2)
                                    );
                                    I = new z(
                                       b<"m">(29070, 7218515267376059069L ^ l2),
                                       i3,
                                       c<"t">(32016, 1658691529552811628L ^ l2),
                                       c<"t">(32016, 1658691529552811628L ^ l2)
                                    );
                                    j = new z(
                                       b<"m">(795, 8654757352639651900L ^ l2),
                                       i3,
                                       c<"t">(32016, 1658691529552811628L ^ l2),
                                       c<"t">(32016, 1658691529552811628L ^ l2)
                                    );
                                    B = new z(
                                       b<"m">(8308, 9036723686411322113L ^ l2),
                                       i3,
                                       c<"t">(32016, 1658691529552811628L ^ l2),
                                       c<"t">(32016, 1658691529552811628L ^ l2)
                                    );
                                    C = new z(
                                       b<"m">(25681, 6665515126812968791L ^ l2),
                                       i3,
                                       c<"t">(32016, 1658691529552811628L ^ l2),
                                       c<"t">(32016, 1658691529552811628L ^ l2)
                                    );
                                    d = new z(
                                       b<"m">(576, 4324353617802780928L ^ l2),
                                       i3,
                                       c<"t">(32016, 1658691529552811628L ^ l2),
                                       c<"t">(32016, 1658691529552811628L ^ l2)
                                    );
                                    X = new z(
                                       b<"m">(32282, 7747679920446479686L ^ l2),
                                       i3,
                                       c<"t">(32016, 1658691529552811628L ^ l2),
                                       c<"t">(32016, 1658691529552811628L ^ l2)
                                    );
                                    i = new ii();
                                    long l4 = 2557304387391321919L ^ l2;
                                    p = new ii();
                                    L = new ii();
                                    v = new ii();
                                    o = new ii();
                                    T = new ii();
                                    V = new ii();
                                    J = new ii();
                                    t = new ii();
                                    e = new ArrayList();
                                    H = new ArrayList();
                                    G = new ConcurrentHashMap();
                                    P = c<"t">(23618, l4);
                                    return;
                                 }
                                 break;
                              default:
                                 along2[k5] = j5;
                                 if (b1 < k1) {
                                    continue label54;
                                 }

                                 s1 = "\u00e3\u00e7m`\u001cl\u00e3p\u00d6\u00e3\u00d6\u00c7\f\u00ce\u00134";
                                 k1 = "\u00e3\u00e7m`\u001cl\u00e3p\u00d6\u00e3\u00d6\u00c7\f\u00ce\u00134".length();
                                 b1 = 0;
                           }

                           byte b2 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b2, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           k5 = j1++;
                           i5 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           b3 = 0;
                        }
                     }
                  }

                  c0 = s2.charAt(j4);
                  break;
               default:
                  astring[j2++] = s4;
                  if ((j4 += c0) < k2) {
                     c0 = s2.charAt(j4);
                     continue label72;
                  }

                  s2 = "\u0017\u000b\u00c4\u00bbT^\u00e5^\u0081<\u009bW\u00f0p\u0082\u008d\u0085\u00fa\u00ca\u00a4\u0086Q\u00d5\u0011\u00c6\u00fe\u00c1)b\u00fa\u00e7+\u0018\u00c9\u00a6w\u00bc\u00a9~J\u00d4/\u00ad\u00fc\u00b2\u00f7\u0080C\u00f1\u00ef\u008fL\u00bcF\u0015\u00f3\u0002";
                  k2 = "\u0017\u000b\u00c4\u00bbT^\u00e5^\u0081<\u009bW\u00f0p\u0082\u008d\u0085\u00fa\u00ca\u00a4\u0086Q\u00d5\u0011\u00c6\u00fe\u00c1)b\u00fa\u00e7+\u0018\u00c9\u00a6w\u00bc\u00a9~J\u00d4/\u00ad\u00fc\u00b2\u00f7\u0080C\u00f1\u00ef\u008fL\u00bcF\u0015\u00f3\u0002"
                     .length();
                  c0 = ' ';
                  j4 = -1;
            }

            s3 = s2.substring(++j4, j4 + c0);
            k5 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 8373;
      if (fb[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])gb.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               gb.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/au", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = ab[ix].getBytes("ISO-8859-1");
         fb[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return fb[ix];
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
         throw new RuntimeException("su/catlean/au" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 26763;
      if (lb[ix] == null) {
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
         long jx = hb[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])mb.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               mb.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/au", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         lb[ix] = k;
      }

      return lb[ix];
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
         throw new RuntimeException("su/catlean/au" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static long e(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 9369;
      if (ob[ix] == null) {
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
         long jx = nb[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])pb.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               pb.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/au", exception);
         }

         long k = (abyte2[0] & 255L) << 56
            | (abyte2[1] & 255L) << 48
            | (abyte2[2] & 255L) << 40
            | (abyte2[3] & 255L) << 32
            | (abyte2[4] & 255L) << 24
            | (abyte2[5] & 255L) << 16
            | (abyte2[6] & 255L) << 8
            | abyte2[7] & 255L;
         ob[ix] = k;
      }

      return ob[ix];
   }

   private static long e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      long k = e(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(long.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/au" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
