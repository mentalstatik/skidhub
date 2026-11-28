package su.catlean.module.movement;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.network.protocol.Packet;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.network.SendPacket;
import su.catlean.event.events.player.AfterElytraEvent;
import su.catlean.event.events.player.EventPlayerTravel;
import su.catlean.event.events.player.EventPostPlayerTravel;
import su.catlean.event.events.player.FallFlyingEvent;
import su.catlean.event.events.player.JumpEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.PreElytraEvent;
import su.catlean.event.events.player.SetPoseEvent;
import su.catlean.event.events.player.ShouldStopSprintingEvent;
import su.catlean.model.b;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class ElytraFly extends Module {
   @NotNull
   public static final ElytraFly c;
   static final KProperty[] R;
   @NotNull
   private static final BoolSetting h;
   @NotNull
   private static final BoolSetting I;
   @NotNull
   private static final EnumSetting n;
   @NotNull
   private static final BoolSetting G;
   @NotNull
   private static final BoolSetting y;
   @NotNull
   private static final FloatSetting w;
   @NotNull
   private static final BoolSetting J;
   private static float i;
   private static float a;
   private static float v;
   private static float C;
   private static float X;
   private static boolean T;
   private static boolean p;
   private static boolean u;
   private static boolean j;
   private static int B;
   @NotNull
   private static final Queue H;
   @NotNull
   private static final Queue s;
   @NotNull
   private static final LinkedList S;
   @NotNull
   private static final LinkedList V;
   private static boolean D;
   private static double P;
   private static final long d = xf.a(-2552673184201568738L, -9181120525690971001L, MethodHandles.lookup().lookupClass()).a(211902998731234L);
   private static final String[] e;
   private static final String[] g;
   private static final Map o = new HashMap(13);
   private static final long[] q;
   private static final Integer[] r;
   private static final Map t;

   private ElytraFly(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 115523326949454L;
      super(b<"d">(11121, 5991619451577324836L ^ var1), SubCategories.T(), null, ix, 4, null);
   }

   private final boolean y(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 135557882687218L;
      return (Boolean)h.p(this, ix, R[0]);
   }

   private final void l(char var1, int var2, boolean var3, short var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ d;
      long jx = ix ^ 64435780678968L;
      h.E(this, jx, R[0], var3);
   }

   private final boolean U(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 49069303935483L;
      return (Boolean)I.p(this, ix, R[1]);
   }

   private final void W(boolean var1, long var2) {
      var2 = d ^ var2;
      long ix = var2 ^ 2130251510888L;
      I.E(this, ix, R[1], var1);
   }

   private final i8 N(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 40017058948594L;
      return (i8)n.p(this, ix, R[2]);
   }

   private final void c(long var1, i8 var3) {
      var1 = d ^ var1;
      long ix = var1 ^ 56028962360366L;
      n.E(this, ix, R[2], var3);
   }

   private final boolean R(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 95315099534457L;
      return (Boolean)G.p(this, ix, R[3]);
   }

   private final void j(char var1, int var2, char var3, boolean var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 5061299084745L;
      G.E(this, jx, R[3], var4);
   }

   private final boolean Y(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 102451866607344L;
      return (Boolean)y.p(this, ix, R[4]);
   }

   private final void G(boolean var1, long var2) {
      var2 = d ^ var2;
      long ix = var2 ^ 66543985006450L;
      y.E(this, ix, R[4], var1);
   }

   private final float v(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 27834855648878L;
      return ((Number)w.p(this, ix, R[5])).floatValue();
   }

   private final void Q(float var1, long var2) {
      var2 = d ^ var2;
      long ix = var2 ^ 115966757227163L;
      w.E(this, ix, R[5], var1);
   }

   private final boolean H(char var1, short var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ d;
      long jx = ix ^ 11141171537685L;
      return (Boolean)J.p(this, jx, R[c<"q">(32073, 1067276477294863623L ^ ix)]);
   }

   private final void c(long var1, boolean var3) {
      var1 = d ^ var1;
      long ix = var1 ^ 110229877090283L;
      J.E(this, ix, R[c<"q">(32073, 1067288377455616117L ^ var1)], var3);
   }

   @Override
   public void D(int param1, int param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   }

   @Flow(
      priority = -10
   )
   private final void v(PreElytraEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   }

   @Flow(
      priority = -10
   )
   private final void S(AfterElytraEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   }

   @Flow
   public final void o(@NotNull EventPlayerTravel param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   }

   @Flow
   public final void B(@NotNull EventPostPlayerTravel param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   }

   @Flow(
      priority = -10
   )
   private final void N(JumpEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   }

   @Flow
   private final void u(FallFlyingEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   }

   @Flow
   private final void n(ShouldStopSprintingEvent var1) {
      long ix = d ^ 55095981776256L;
      long jx = ix ^ 17107129342169L;

      try {
         if (this.J(jx)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7635505533530925965L, ix);
      }
   }

   @Flow
   private final void R(SetPoseEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   }

   @Flow
   private final void G(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   }

   @Flow
   private final void k(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   }

   @Flow
   private final void R(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   }

   private final double u(double var1) {
      return var1 - Math.floor(var1);
   }

   @Override
   public void P(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   }

   private final boolean T(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   }

   private final boolean J(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   }

   public final boolean T(@NotNull ItemStack param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   }

   private final boolean M(char param1, int param2, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   private final void b(long var1) {
      var1 = d ^ var1;
      long l = var1 ^ 52453463228026L;
      int ix = (int)((var1 ^ 52453463228026L) >>> 32);
      int jx = (int)((var1 ^ 52453463228026L) << 32 >>> 48);
      int k = (int)(l << 48 >>> 48);
      String[] astring1 = xm.a<"m">(-702894923138853168L, var1);
      j = true;
      String[] astring = astring1;

      label38:
      while (!H.isEmpty()) {
         astring1 = (String[])H.poll();
         Intrinsics.checkNotNullExpressionValue(astring1, b<"d">(15030, 324239067332782274L ^ var1));
         Packet packet = (Packet)astring1;

         try {
            lh.r(ix, packet, jx, k);
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -678211969675791123L, var1);
         }

         do {
            try {
               astring1 = astring;
               if (var1 >= 0L) {
                  if (astring != null) {
                     return;
                  }

                  astring1 = astring;
               }

               if (astring1 == null) {
                  continue label38;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -678211969675791123L, var1);
            }
         } while (var1 <= 0L);
         break;
      }

      j = false;
   }

   private final void I(short param1, int param2, short param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   private final void n(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 51114103893186L;
      long i1 = var1 ^ 47676332905302L;
      int jx = (int)((var1 ^ 47676332905302L) >>> 32);
      int k = (int)((var1 ^ 47676332905302L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      String[] astring1 = xm.a<"m">(1950854834773818364L, var1);
      j = true;
      String[] astring = astring1;

      label38:
      while (!S.isEmpty()) {
         astring1 = (String[])S.poll();
         Intrinsics.checkNotNullExpressionValue(astring1, b<"d">(21704, 6878230195287042962L ^ var1));
         Packet packet = (Packet)astring1;

         try {
            lh.r(jx, packet, k, l);
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 1998055786536212929L, var1);
         }

         do {
            try {
               astring1 = astring;
               if (var1 > 0L) {
                  if (astring != null) {
                     return;
                  }

                  astring1 = astring;
               }

               if (astring1 == null) {
                  continue label38;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 1998055786536212929L, var1);
            }
         } while (var1 <= 0L);
         break;
      }

      j = false;
      X = lz.l(ix).getYRot();
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   private final void Q(long var1) {
      var1 = d ^ var1;
      long l = var1 ^ 86066372898305L;
      int ix = (int)((var1 ^ 86066372898305L) >>> 32);
      int jx = (int)((var1 ^ 86066372898305L) << 32 >>> 48);
      int k = (int)(l << 48 >>> 48);
      String[] astring1 = xm.a<"m">(7369491222466758315L, var1);
      j = true;
      String[] astring = astring1;

      label38:
      while (!V.isEmpty()) {
         astring1 = (String[])V.poll();
         Intrinsics.checkNotNullExpressionValue(astring1, b<"d">(21704, 6878127968062101189L ^ var1));
         Packet packet = (Packet)astring1;

         try {
            lh.r(ix, packet, jx, k);
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 7416830712681194646L, var1);
         }

         do {
            try {
               astring1 = astring;
               if (var1 >= 0L) {
                  if (astring != null) {
                     return;
                  }

                  astring1 = astring;
               }

               if (astring1 == null) {
                  continue label38;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 7416830712681194646L, var1);
            }
         } while (var1 < 0L);
         break;
      }

      j = false;
   }

   private static final boolean d() {
      long ix = d ^ 55746197160300L;
      long jx = ix ^ 15761758502522L;
      return c.y(jx);
   }

   private static final boolean V() {
      long ix = d ^ 35900524755007L;
      long jx = ix ^ 31061208057641L;
      return c.y(jx);
   }

   private static final boolean m() {
      long ix = d ^ 12170835102089L;
      long jx = ix ^ 61533997381279L;
      String[] astring = xm.a<"m">(-191495505167114823L, ix);

      try {
         boolean flag = c.y(jx);
         if (astring != null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -144120830446370940L, ix);
      }

      return false;
   }

   private static final boolean G() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraFly.txt]
   }

   private static final boolean c() {
      long ix = d ^ 32923639548059L;
      long jx = ix ^ 36383197804429L;
      String[] astring = xm.a<"m">(8954771492411055275L, ix);

      try {
         boolean flag = c.y(jx);
         if (astring != null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 9002110982676872854L, ix);
      }

      return false;
   }

   static {
      long l1 = d ^ 13468010047295L;
      long i2 = l1 ^ 58813949541617L;
      long j2 = l1 ^ 116470721691667L;
      long k2 = l1 ^ 31137315075599L;
      long l2 = l1 ^ 32228245961846L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[38];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/ElytraFly/1.txt>";
      int k1 = 8059 /* encrypted table #0, raw/blobs/ElytraFly/0.txt */;
      char c0 = 24;
      int i3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i3, i3 + c0);
         int l3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (l3) {
               case 0:
                  astring[j1++] = s3;
                  if ((i3 += c0) >= k1) {
                     e = astring;
                     g = new String[38];
                     t = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[13];
                     int jx = 0;
                     String sx = "\u0093f\u00e3\u00af\u00a5\u00ed\u00df7\u0091^\u00904F\u00e8p\u00f6\u00a9j\u001fd\u00e9r$>5\u008a\u0098y\u00f7\u009e\u0006\u009cm\u00b0h\u00a9\u00b55)\u00fd\u0091>\u00eb\u00c6\u00d0\u00f59T\u00ab\u00b2\u00d8\u001f\u00ee\u00e0]?\u00f0\u0090N\u0018\u00d1\u0083\u009a\u0098bm\u00aa\u008e\u001d\u00ddP\u00d2\u009f\u00c4\u00eb\u00de\u0090\u009e4{\u008c\u00ed\u00d1\u00e8^/\u00b2<";
                     int k = "\u0093f\u00e3\u00af\u00a5\u00ed\u00df7\u0091^\u00904F\u00e8p\u00f6\u00a9j\u001fd\u00e9r$>5\u008a\u0098y\u00f7\u009e\u0006\u009cm\u00b0h\u00a9\u00b55)\u00fd\u0091>\u00eb\u00c6\u00d0\u00f59T\u00ab\u00b2\u00d8\u001f\u00ee\u00e0]?\u00f0\u0090N\u0018\u00d1\u0083\u009a\u0098bm\u00aa\u008e\u001d\u00ddP\u00d2\u009f\u00c4\u00eb\u00de\u0090\u009e4{\u008c\u00ed\u00d1\u00e8^/\u00b2<"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l3 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(l3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l3 = jx++;
                        long j3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j3;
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
                           long k3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l3] = k3;
                                 if (b0 >= k) {
                                    q = along;
                                    r = new Integer[13];
                                    KProperty[] akproperty = new KProperty[c<"q">(15423, 3618540429933658263L ^ l1)];
                                    akproperty[0] = new MutablePropertyReference1Impl(
                                       ElytraFly.class, b<"d">(28256, 5787612096641047032L ^ l1), b<"d">(11479, 881391719055612747L ^ l1), 0
                                    );
                                    akproperty[1] = new MutablePropertyReference1Impl(
                                       ElytraFly.class, b<"d">(13926, 8675938533584650698L ^ l1), b<"d">(32351, 6053344101592828379L ^ l1), 0
                                    );
                                    akproperty[2] = new MutablePropertyReference1Impl(
                                       ElytraFly.class, b<"d">(28589, 2552352226155730992L ^ l1), b<"d">(3958, 767345748568471803L ^ l1), 0
                                    );
                                    akproperty[3] = new MutablePropertyReference1Impl(
                                       ElytraFly.class, b<"d">(26753, 1067833078015696649L ^ l1), b<"d">(27703, 7240834322123365289L ^ l1), 0
                                    );
                                    akproperty[4] = new MutablePropertyReference1Impl(
                                       ElytraFly.class, b<"d">(16056, 1003243390555703573L ^ l1), b<"d">(3526, 6862751063481317965L ^ l1), 0
                                    );
                                    akproperty[5] = new MutablePropertyReference1Impl(
                                       ElytraFly.class, b<"d">(3756, 7553780272410491192L ^ l1), b<"d">(26997, 6035489806840930038L ^ l1), 0
                                    );
                                    akproperty[c<"q">(32073, 1067245622292972003L ^ l1)] = new MutablePropertyReference1Impl(
                                       ElytraFly.class, b<"d">(15380, 7331026406237850515L ^ l1), b<"d">(467, 6523122082244851273L ^ l1), 0
                                    );
                                    R = akproperty;
                                    c = new ElytraFly(i2);
                                    h = SettingFactory.r(c, b<"d">(3192, 8840660166325238761L ^ l1), true, null, null, c<"q">(25503, 6973343042194677556L ^ l1), l2, null);
                                    I = SettingFactory.r(c, b<"d">(20084, 5851028978612615646L ^ l1), true, null, null, c<"q">(25503, 6973343042194677556L ^ l1), l2, null);
                                    n = SettingFactory.P(c, b<"d">(15153, 3715063398554291387L ^ l1), i8.SEMI, j2, null, ElytraFly::d, 4, null);
                                    G = SettingFactory.r(c, b<"d">(22523, 1115666433152491645L ^ l1), true, null, ElytraFly::V, 4, l2, null);
                                    y = SettingFactory.r(c, b<"d">(16089, 8174741187854387535L ^ l1), true, null, ElytraFly::m, 4, l2, null);
                                    w = SettingFactory.H(
                                       c,
                                       b<"d">(14679, 7421092834998243013L ^ l1),
                                       87.0F,
                                       RangesKt.rangeTo(0.0F, 90.0F),
                                       null,
                                       ElytraFly::G,
                                       c<"q">(18063, 5545284818475399712L ^ l1),
                                       null,
                                       k2
                                    );
                                    J = SettingFactory.r(c, b<"d">(6336, 360170577671188309L ^ l1), true, null, ElytraFly::c, 4, l2, null);
                                    H = new LinkedList();
                                    s = new LinkedList();
                                    S = new LinkedList();
                                    V = new LinkedList();
                                    D = true;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = k3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u0019l\u009b\u00ce?\u0007\u0092\u009fU\u000e\u00d0\u00d0\u00c692\u00ee";
                                 k = "\u0019l\u009b\u00ce?\u0007\u0092\u009fU\u000e\u00d0\u00d0\u00c692\u00ee".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l3 = jx++;
                           j3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i3 += c0) < k1) {
                     c0 = s1.charAt(i3);
                     continue label54;
                  }

                  s1 = "|\u00a0\u0004\u00fa\u00a9\u009f\u00e1]\u00b9\u00b1\u001cwo\u001e$u\u00c3\u0019\u00faO\u001d~\u00e1\u00bf\u0090\u00ab\u008cH\u0092q\u00cdl @\u00bc\u00f3\u0098\u0081\u00d5\u00d1\u00bb*\u009d\u00d2\u0013\u001cX\u00c5\u009c\u00e7\u008c\u008e\u0080\u00c7uzFV\u00ea\u000f\u00b6~\u00f0\u0016\u00c3";
                  k1 = "|\u00a0\u0004\u00fa\u00a9\u009f\u00e1]\u00b9\u00b1\u001cwo\u001e$u\u00c3\u0019\u00faO\u001d~\u00e1\u00bf\u0090\u00ab\u008cH\u0092q\u00cdl @\u00bc\u00f3\u0098\u0081\u00d5\u00d1\u00bb*\u009d\u00d2\u0013\u001cX\u00c5\u009c\u00e7\u008c\u008e\u0080\u00c7uzFV\u00ea\u000f\u00b6~\u00f0\u0016\u00c3"
                     .length();
                  c0 = ' ';
                  i3 = -1;
            }

            s2 = s1.substring(++i3, i3 + c0);
            l3 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 26013;
      if (g[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])o.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               o.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bj", exception);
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
         throw new RuntimeException("su/catlean/bj" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 28342;
      if (r[ix] == null) {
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
         long jx = q[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])t.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               t.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bj", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         r[ix] = k;
      }

      return r[ix];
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
         throw new RuntimeException("su/catlean/bj" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
