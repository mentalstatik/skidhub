package su.catlean.module.movement;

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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.network.SendPacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;

public final class VelocityBase extends Module {
   @NotNull
   public static final VelocityBase X;
   static final KProperty[] a;
   @NotNull
   private static final EnumSetting G;
   @NotNull
   private static final BoolSetting h;
   @NotNull
   private static final BoolSetting R;
   @NotNull
   private static final BoolSetting I;
   @NotNull
   private static final BoolSetting Y;
   @NotNull
   private static final BoolSetting M;
   @NotNull
   private static final BoolSetting g;
   @NotNull
   private static final BoolSetting i;
   @NotNull
   private static final BoolSetting r;
   @NotNull
   private static final FloatSetting Q;
   @NotNull
   private static final FloatSetting D;
   private static boolean e;
   private static boolean S;
   private static int u;
   private static String Z;
   private static final long c = xf.a(5377783312765171795L, 6123976081750772837L, MethodHandles.lookup().lookupClass()).a(181062358259868L);
   private static final String[] d;
   private static final String[] j;
   private static final Map n = new HashMap(13);
   private static final long[] o;
   private static final Integer[] p;
   private static final Map q;
   private static final long[] s;
   private static final Long[] t;
   private static final Map v;

   private VelocityBase(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 74212227835416L;
      super(b<"n">(13274, 3346857827138116523L ^ var1), SubCategories.T(), null, ix, 4, null);
   }

   private final yi M(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 16318002798203L;
      return (yi)G.p(this, ix, a[0]);
   }

   private final boolean f(int var1, int var2) {
      long ix = ((long)var1 << 32 | (long)var2 << 32 >>> 32) ^ c;
      long jx = ix ^ 108530080205486L;
      return (Boolean)h.p(this, jx, a[1]);
   }

   private final void F(boolean var1, long var2) {
      var2 = c ^ var2;
      long ix = var2 ^ 131603190109144L;
      h.E(this, ix, a[1], var1);
   }

   private final boolean Y(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 46631948948141L;
      return (Boolean)R.p(this, ix, a[2]);
   }

   private final void E(long var1, boolean var3) {
      var1 = c ^ var1;
      long ix = var1 ^ 101521451162275L;
      R.E(this, ix, a[2], var3);
   }

   private final boolean V(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 1271761438379L;
      return (Boolean)I.p(this, ix, a[3]);
   }

   private final void X(long var1, boolean var3) {
      var1 = c ^ var1;
      long ix = var1 ^ 40077375811662L;
      I.E(this, ix, a[3], var3);
   }

   private final boolean C(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 76498630128179L;
      return (Boolean)Y.p(this, ix, a[4]);
   }

   private final void h(boolean var1, long var2) {
      var2 = c ^ var2;
      long ix = var2 ^ 48712654996445L;
      Y.E(this, ix, a[4], var1);
   }

   private final boolean h(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 120079258793103L;
      return (Boolean)M.p(this, ix, a[5]);
   }

   private final void o(int var1, int var2, boolean var3, char var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ c;
      long jx = ix ^ 98329772207127L;
      M.E(this, jx, a[5], var3);
   }

   private final boolean G(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 101210246458014L;
      return (Boolean)g.p(this, ix, a[c<"j">(1230, 5890041517871519748L ^ var1)]);
   }

   private final void e(long var1, boolean var3) {
      var1 = c ^ var1;
      long ix = var1 ^ 106411945279453L;
      g.E(this, ix, a[c<"j">(23622, 2395632146005119052L ^ var1)], var3);
   }

   private final boolean c(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 71513197964730L;
      return (Boolean)i.p(this, ix, a[c<"j">(11696, 3651374637932328535L ^ var1)]);
   }

   private final void k(long var1, boolean var3) {
      var1 = c ^ var1;
      long ix = var1 ^ 98478476021049L;
      i.E(this, ix, a[c<"j">(17510, 1577527828697299590L ^ var1)], var3);
   }

   private final boolean X(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 97413259114403L;
      return (Boolean)r.p(this, ix, a[c<"j">(15164, 409864884218723009L ^ var1)]);
   }

   private final void N(long var1, boolean var3) {
      var1 = c ^ var1;
      long ix = var1 ^ 34028363391473L;
      r.E(this, ix, a[c<"j">(24186, 4543344600354540625L ^ var1)], var3);
   }

   private final float d(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 37417489125021L;
      return ((Number)Q.p(this, ix, a[c<"j">(9014, 2011524821008817148L ^ var1)])).floatValue();
   }

   private final void u(float var1, long var2) {
      var2 = c ^ var2;
      long ix = var2 ^ 117989980496642L;
      Q.E(this, ix, a[c<"j">(15175, 3383368893419285392L ^ var2)], var1);
   }

   private final float A(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 24340461614772L;
      return ((Number)D.p(this, ix, a[c<"j">(7160, 7786046696550472464L ^ var1)])).floatValue();
   }

   private final void c(long var1, float var3) {
      var1 = c ^ var1;
      long ix = var1 ^ 110157480644174L;
      D.E(this, ix, a[c<"j">(18998, 247152690130565038L ^ var1)], var3);
   }

   @Flow
   private final void p(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/VelocityBase.txt]
   }

   private final boolean s(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/VelocityBase.txt]
   }

   @Flow(
      priority = -10
   )
   private final void u(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/VelocityBase.txt]
   }

   @Flow
   private final void G(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/VelocityBase.txt]
   }

   public final void x(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 131143178901122L;
      String sx = xm.a<"m">(3979786505670108130L, var1);

      boolean flag;
      label20: {
         try {
            flag = this.X(ix);
            if (sx == null) {
               break label20;
            }

            if (!flag) {
               return;
            }
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
            throw xm.a<"m">(nowhenbranchmatchedexception, 3986071829196339534L, var1);
         }

         flag = false;
      }

      S = flag;
   }

   @Override
   public void D(int var1, int var2) {
      u = 0;
   }

   private static final boolean J() {
      long ix = c ^ 104030385504515L;
      long jx = ix ^ 26279224807068L;

      try {
         if (X.M(jx) == yi.GrimNew) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -4136721345422718840L, ix);
      }

      return false;
   }

   private static final boolean N() {
      long ix = c ^ 57258870838117L;
      long jx = ix ^ 33573860718094L;
      return X.h(jx);
   }

   private static final boolean q() {
      long ix = c ^ 52993074266303L;
      long jx = ix ^ 60012079545569L;
      return X.c(jx);
   }

   private static final boolean R() {
      long ix = c ^ 46184097970679L;
      long jx = ix ^ 109379918526056L;

      try {
         if (X.M(jx) == yi.Custom) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -4727902993504931716L, ix);
      }

      return false;
   }

   private static final boolean m() {
      long ix = c ^ 77906812019768L;
      long jx = ix ^ 17184066349991L;

      try {
         if (X.M(jx) == yi.Custom) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 7182240424448896435L, ix);
      }

      return false;
   }

   private static final Packet f(int var0) {
      long ix = c ^ 118081345381725L;
      long jx = ix ^ 43795213473098L;
      int k = (int)((ix ^ 86300614442519L) >>> 32);
      int l = (int)((ix ^ 86300614442519L) << 32 >>> 32);
      long i1 = ix ^ 104582100128550L;

      ServerboundPlayerActionPacket serverboundplayeractionpacket;
      ServerboundPlayerActionPacket serverboundplayeractionpacket1;
      Action action;
      BlockPos blockpos;
      label21: {
         label20: {
            try {
               serverboundplayeractionpacket = new ServerboundPlayerActionPacket;
               serverboundplayeractionpacket1 = serverboundplayeractionpacket;
               action = Action.STOP_DESTROY_BLOCK;
               if (lz.l(jx).isVisuallyCrawling() || X.f(k, l)) {
                  break label20;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
               throw xm.a<"m">(nowhenbranchmatchedexception, 2506635973098761430L, ix);
            }

            blockpos = lz.l(jx).blockPosition().above();
            break label21;
         }

         blockpos = BlockPos.containing((Position)X.h((Entity)lz.l(jx), i1));
      }

      serverboundplayeractionpacket1./* $VF: Unable to resugar constructor */<init>(action, blockpos, Direction.DOWN, var0);
      return (Packet)serverboundplayeractionpacket;
   }

   static {
      long l2 = c ^ 115439322348244L;
      long i3 = l2 ^ 29730173562593L;
      long j3 = l2 ^ 121729356388605L;
      long k3 = l2 ^ 122768732951172L;
      long l3 = l2 ^ 136133334761292L;
      xm.a<"m">("mB8Tjc", 9052161030726308759L, l2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i2 = 1; i2 < 8; i2++) {
         abyte5[i2] = (byte)(l2 << i2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[37];
      int j2 = 0;
      String s2 = "<encrypted string table #1 — raw/blobs/VelocityBase/1.txt>";
      int k2 = 5054 /* encrypted table #0, raw/blobs/VelocityBase/0.txt */;
      char c0 = '(';
      int i4 = -1;

      label72:
      while (true) {
         String s3 = s2.substring(++i4, i4 + c0);
         int i5 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = b(abyte4).intern();
            switch (i5) {
               case 0:
                  astring[j2++] = s4;
                  if ((i4 += c0) >= k2) {
                     d = astring;
                     j = new String[37];
                     q = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(l2 << i1 * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[13];
                     int j1 = 0;
                     String s1 = "\r<D\u0088\u000er\u0080_QS\u00cb\u00cb\u00d7\u0004\u00ee\u0090\u00dd\u0006:\u00c1Bz\u00d8\u0096\u00afC{\u00bfi\u0097x\u00cb\u009aX\u0013sN\u00a5\u00008'B\u008a\n\u009bweI2`\u00fam7\u00f70\u00f0\u00d0\u00b5g*\u00d4\u0084OV\u00b52\u00aa\u00c9\u00f0A\u00e9z\u00c0\u00fe_\u00a7t\u00bb\u0010y\u0000\u0016#\u00e7\u00b3z0\u00bf";
                     int k1 = "\r<D\u0088\u000er\u0080_QS\u00cb\u00cb\u00d7\u0004\u00ee\u0090\u00dd\u0006:\u00c1Bz\u00d8\u0096\u00afC{\u00bfi\u0097x\u00cb\u009aX\u0013sN\u00a5\u00008'B\u008a\n\u009bweI2`\u00fam7\u00f70\u00f0\u00d0\u00b5g*\u00d4\u0084OV\u00b52\u00aa\u00c9\u00f0A\u00e9z\u00c0\u00fe_\u00a7t\u00bb\u0010y\u0000\u0016#\u00e7\u00b3z0\u00bf"
                        .length();
                     byte b1 = 0;

                     label54:
                     while (true) {
                        i5 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(i5, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        i5 = j1++;
                        long k4 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long l1 = k4;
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
                           long l4 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along2[i5] = l4;
                                 if (b1 >= k1) {
                                    o = along1;
                                    p = new Integer[13];
                                    v = new HashMap(13);
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte5[ix] = (byte)(l2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                                    long[] along = new long[2];
                                    int jx = 0;
                                    String sx = "vJ\u00d3$)\u0007O\u00d8\u00b4\u008d\u00be\u0010\u00d2\u00ed;\u00c5";
                                    int k = "vJ\u00d3$)\u0007O\u00d8\u00b4\u008d\u00be\u0010\u00d2\u00ed;\u00c5".length();
                                    byte b0 = 0;

                                    do {
                                       int j4 = b0;
                                       b0 += 8;
                                       byte[] abyte = sx.substring(j4, b0).getBytes("ISO-8859-1");
                                       j4 = jx++;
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
                                       l4 = (abyte1[0] & 255L) << 56
                                          | (abyte1[1] & 255L) << 48
                                          | (abyte1[2] & 255L) << 40
                                          | (abyte1[3] & 255L) << 32
                                          | (abyte1[4] & 255L) << 24
                                          | (abyte1[5] & 255L) << 16
                                          | (abyte1[6] & 255L) << 8
                                          | abyte1[7] & 255L;
                                       byte b4 = -1;
                                       along[j4] = l4;
                                    } while (b0 < k);

                                    s = along;
                                    t = new Long[2];
                                    KProperty[] akproperty = new KProperty[c<"j">(21443, 1266018691560687775L ^ l2)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       VelocityBase.class, b<"n">(27957, 7130469246292294682L ^ l2), b<"n">(4053, 8312211512879128279L ^ l2), 0
                                    );
                                    akproperty[1] = new MutablePropertyReference1Impl(
                                       VelocityBase.class, b<"n">(23369, 2762894497026165337L ^ l2), b<"n">(9867, 1042247388763338626L ^ l2), 0
                                    );
                                    akproperty[2] = new MutablePropertyReference1Impl(
                                       VelocityBase.class, b<"n">(29904, 1282706286609950205L ^ l2), b<"n">(4558, 969519893713912004L ^ l2), 0
                                    );
                                    akproperty[3] = new MutablePropertyReference1Impl(
                                       VelocityBase.class, b<"n">(22688, 8270627931902134688L ^ l2), b<"n">(3827, 3728485932966027236L ^ l2), 0
                                    );
                                    akproperty[4] = new MutablePropertyReference1Impl(
                                       VelocityBase.class, b<"n">(5038, 380844247691788969L ^ l2), b<"n">(8844, 334360946081313690L ^ l2), 0
                                    );
                                    akproperty[5] = new MutablePropertyReference1Impl(
                                       VelocityBase.class, b<"n">(5866, 2870350782771726326L ^ l2), b<"n">(1136, 237428251283461486L ^ l2), 0
                                    );
                                    akproperty[c<"j">(23622, 2395585134143555358L ^ l2)] = new MutablePropertyReference1Impl(
                                       VelocityBase.class, b<"n">(2753, 3596733380193426393L ^ l2), b<"n">(14804, 834997636148046041L ^ l2), 0
                                    );
                                    akproperty[c<"j">(17510, 1577549762924437296L ^ l2)] = new MutablePropertyReference1Impl(
                                       VelocityBase.class, b<"n">(24842, 4518125756398497822L ^ l2), b<"n">(17773, 5869828879970391167L ^ l2), 0
                                    );
                                    akproperty[c<"j">(24186, 4543393842553079087L ^ l2)] = new MutablePropertyReference1Impl(
                                       VelocityBase.class, b<"n">(1287, 2098552534068499476L ^ l2), b<"n">(29547, 2168583547735007840L ^ l2), 0
                                    );
                                    akproperty[c<"j">(9014, 2011457123810883682L ^ l2)] = new MutablePropertyReference1Impl(
                                       VelocityBase.class, b<"n">(14151, 1311052991886861932L ^ l2), b<"n">(29136, 7946081515722858698L ^ l2), 0
                                    );
                                    akproperty[c<"j">(7160, 7786110920672641191L ^ l2)] = new MutablePropertyReference1Impl(
                                       VelocityBase.class, b<"n">(31990, 1278011332963331578L ^ l2), b<"n">(138, 910706004214092174L ^ l2), 0
                                    );
                                    a = akproperty;
                                    X = new VelocityBase(l3);
                                    G = SettingFactory.P(
                                       X, b<"n">(31515, 4379327193126103556L ^ l2), yi.GrimNew, i3, null, null, c<"j">(23363, 1261332294630653969L ^ l2), null
                                    );
                                    h = SettingFactory.r(X, b<"n">(21739, 7946728011749148146L ^ l2), false, null, VelocityBase::J, 4, k3, null);
                                    R = SettingFactory.r(X, b<"n">(935, 88702818766852776L ^ l2), false, null, null, c<"j">(26382, 3119578979355917397L ^ l2), k3, null);
                                    I = SettingFactory.r(X, b<"n">(19852, 2330773495138835593L ^ l2), true, null, null, c<"j">(26382, 3119578979355917397L ^ l2), k3, null);
                                    Y = SettingFactory.r(X, b<"n">(918, 2561240186307351189L ^ l2), false, null, null, c<"j">(26382, 3119578979355917397L ^ l2), k3, null);
                                    M = SettingFactory.r(X, b<"n">(25648, 835791382281712945L ^ l2), false, null, null, c<"j">(26382, 3119578979355917397L ^ l2), k3, null);
                                    g = SettingFactory.r(X, b<"n">(12653, 6282730073111601272L ^ l2), false, null, VelocityBase::N, 4, k3, null);
                                    i = SettingFactory.r(X, b<"n">(29817, 7925846756795376981L ^ l2), false, null, null, c<"j">(26382, 3119578979355917397L ^ l2), k3, null);
                                    r = SettingFactory.r(X, b<"n">(18167, 1678292965022685164L ^ l2), false, null, VelocityBase::q, 4, k3, null);
                                    Q = SettingFactory.H(
                                       X,
                                       b<"n">(29120, 2673862074613063889L ^ l2),
                                       0.0F,
                                       RangesKt.rangeTo(0.0F, 100.0F),
                                       null,
                                       VelocityBase::R,
                                       c<"j">(24186, 4543393842553079087L ^ l2),
                                       null,
                                       j3
                                    );
                                    D = SettingFactory.H(
                                       X,
                                       b<"n">(27556, 6032667700016839306L ^ l2),
                                       0.0F,
                                       RangesKt.rangeTo(0.0F, 100.0F),
                                       null,
                                       VelocityBase::m,
                                       c<"j">(24186, 4543393842553079087L ^ l2),
                                       null,
                                       j3
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along2[i5] = l4;
                                 if (b1 < k1) {
                                    continue label54;
                                 }

                                 s1 = "\u00eb\u00dc\u00fd\u0000\u00b7\u00b4\u00ffG\u0088\u008ej\u00ba%4\u00b0 ";
                                 k1 = "\u00eb\u00dc\u00fd\u0000\u00b7\u00b4\u00ffG\u0088\u008ej\u00ba%4\u00b0 ".length();
                                 b1 = 0;
                           }

                           byte b2 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b2, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           i5 = j1++;
                           k4 = (abyte2[0] & 255L) << 56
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

                  c0 = s2.charAt(i4);
                  break;
               default:
                  astring[j2++] = s4;
                  if ((i4 += c0) < k2) {
                     c0 = s2.charAt(i4);
                     continue label72;
                  }

                  s2 = "\u00ddY\u00f6WD\u00d0\u00b7\u00d0\u00c57s\u00db\u0006n\u00db\u00de\u00cb;\u00e5\u00be\u00ce\u00fd\u00e7*\u0018n\u00f7cRt\u00e7\u0002\u00f8U\u00be\u001b\u00ed\u0001\u008b\u008cb\u00b8i\u0098\u00ddQv\u00d1J";
                  k2 = "\u00ddY\u00f6WD\u00d0\u00b7\u00d0\u00c57s\u00db\u0006n\u00db\u00de\u00cb;\u00e5\u00be\u00ce\u00fd\u00e7*\u0018n\u00f7cRt\u00e7\u0002\u00f8U\u00be\u001b\u00ed\u0001\u008b\u008cb\u00b8i\u0098\u00ddQv\u00d1J"
                     .length();
                  c0 = 24;
                  i4 = -1;
            }

            s3 = s2.substring(++i4, i4 + c0);
            i5 = 0;
         }
      }
   }

   public static void b(String var0) {
      Z = var0;
   }

   public static String k() {
      return Z;
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 28136;
      if (j[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])n.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bs", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[ix].getBytes("ISO-8859-1");
         j[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return j[ix];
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
         throw new RuntimeException("su/catlean/bs" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 26553;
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
         long jx = o[ix];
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
            throw new RuntimeException("su/catlean/bs", exception);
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
         throw new RuntimeException("su/catlean/bs" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static long e(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 27851;
      if (t[ix] == null) {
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
         long jx = s[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])v.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               v.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bs", exception);
         }

         long k = (abyte2[0] & 255L) << 56
            | (abyte2[1] & 255L) << 48
            | (abyte2[2] & 255L) << 40
            | (abyte2[3] & 255L) << 32
            | (abyte2[4] & 255L) << 24
            | (abyte2[5] & 255L) << 16
            | (abyte2[6] & 255L) << 8
            | abyte2[7] & 255L;
         t[ix] = k;
      }

      return t[ix];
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
         throw new RuntimeException("su/catlean/bs" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
