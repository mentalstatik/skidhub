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
import kotlin.Unit;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.ScreenEvent;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.AfterElytraEvent;
import su.catlean.event.events.player.JumpEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.PreElytraEvent;
import su.catlean.event.events.player.SetPoseEvent;
import su.catlean.event.events.world.FireWorkVelocityEvent;
import su.catlean.game.oy;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class ElytraBypass extends Module {
   @NotNull
   public static final ElytraBypass j;
   static final KProperty[] d;
   @NotNull
   private static final EnumSetting o;
   @NotNull
   private static final FloatSetting T;
   @NotNull
   private static final FloatSetting M;
   @NotNull
   private static final BoolSetting g;
   @NotNull
   private static final BoolSetting W;
   @NotNull
   private static final BoolSetting D;
   @NotNull
   private static final IntSetting y;
   private static boolean J;
   private static int v;
   @NotNull
   private static oy i;
   private static float Q;
   private static final long a = xf.a(-4640573261964052910L, 6396430800532158008L, MethodHandles.lookup().lookupClass()).a(225942015549447L);
   private static final String[] c;
   private static final String[] e;
   private static final Map h = new HashMap(13);
   private static final long[] n;
   private static final Integer[] p;
   private static final Map q;

   private ElytraBypass(short var1, short var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 134941902357354L;
      super(b<"u">(6445, 1409977984660485500L ^ ix), SubCategories.k(), null, jx, 4, null);
   }

   private final kj y(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 86975397026513L;
      return (kj)o.p(this, ix, d[0]);
   }

   private final float M(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 24879496352851L;
      return ((Number)T.p(this, ix, d[1])).floatValue();
   }

   private final float m(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 57309777119421L;
      return ((Number)M.p(this, ix, d[2])).floatValue();
   }

   private final boolean T(short var1, short var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 112380795985096L;
      return (Boolean)g.p(this, jx, d[3]);
   }

   private final boolean q(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 133049169220428L;
      return (Boolean)W.p(this, ix, d[4]);
   }

   private final boolean c(short var1, short var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 14031785060566L;
      return (Boolean)D.p(this, jx, d[5]);
   }

   private final int x(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 126786900690583L;
      return ((Number)y.p(this, ix, d[c<"x">(22383, 3384037158101111260L ^ var1)])).intValue();
   }

   @Override
   public void D(int var1, int var2) {
      v = 0;
   }

   @Flow
   private final void V(ScreenEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBypass.txt]
   }

   @Flow
   private final void y(JumpEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBypass.txt]
   }

   @Flow(
      priority = -10
   )
   private final void J(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBypass.txt]
   }

   @Flow
   private final void J(FireWorkVelocityEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBypass.txt]
   }

   @Flow
   private final void w(PreElytraEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBypass.txt]
   }

   @Flow
   private final void E(AfterElytraEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBypass.txt]
   }

   @Flow
   private final void H(SetPoseEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBypass.txt]
   }

   @Flow
   private final void X(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraBypass.txt]
   }

   private static final boolean J() {
      long ix = a ^ 5240034317878L;
      long jx = ix ^ 13684754914563L;

      try {
         if (j.y(jx) == kj.ELYTRA) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 6562419815920119813L, ix);
      }

      return false;
   }

   private static final boolean X() {
      long ix = a ^ 75676347855101L;
      long jx = ix ^ 84000790166472L;

      try {
         if (j.y(jx) == kj.ELYTRA) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -155050817356720434L, ix);
      }

      return false;
   }

   private static final boolean V() {
      long ix = a ^ 88745647179198L;
      long jx = ix ^ 96759243099787L;

      try {
         if (j.y(jx) == kj.ELYTRA) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -8603508616755682419L, ix);
      }

      return false;
   }

   private static final boolean i() {
      long ix = a ^ 28628720942809L;
      long jx = ix ^ 20614033913324L;

      try {
         if (j.y(jx) == kj.ELYTRA) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -865402787285395222L, ix);
      }

      return false;
   }

   private static final Unit U(cz var0, ShulkerBoxBlockEntity var1) {
      long ix = a ^ 132568274538243L;
      long jx = ix ^ 93286921925927L;
      long k = ix ^ 69525941604506L;
      lz.j(k).useItemOn(lz.l(jx), InteractionHand.MAIN_HAND, new BlockHitResult(var0.s(), var0.j(), var1.getBlockPos(), false));
      lz.l(jx).swing(InteractionHand.MAIN_HAND);
      J = true;
      return Unit.INSTANCE;
   }

   private static final void N() {
      long ix = a ^ 136850717490148L;
      long jx = ix ^ 124453383709640L;
      long k = ix ^ 117418734178839L;

      try {
         if (!qo.a(k, c<"x">(22979, 1359985990546620387L ^ ix))) {
            lz.B(jx).options.keyJump.setDown(false);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 3945187077836135895L, ix);
      }
   }

   static {
      long l1 = a ^ 25537507757555L;
      long j6 = l1 ^ 67965098388761L;
      int i2 = (int)((l1 ^ 67965098388761L) >>> 48);
      int j2 = (int)((l1 ^ 67965098388761L) << 16 >>> 48);
      int k2 = (int)(j6 << 32 >>> 32);
      long l2 = l1 ^ 4638263301109L;
      long i3 = l1 ^ 124844589819369L;
      long j3 = l1 ^ 131718090916680L;
      j6 = l1 ^ 132230741524415L;
      int k3 = (int)((l1 ^ 132230741524415L) >>> 48);
      int l3 = (int)((l1 ^ 132230741524415L) << 16 >>> 32);
      int i4 = (int)(j6 << 48 >>> 48);
      long j4 = l1 ^ 123788017659792L;
      j6 = l1 ^ 55343441215031L;
      int k4 = (int)((l1 ^ 55343441215031L) >>> 48);
      int l4 = (int)((l1 ^ 55343441215031L) << 16 >>> 32);
      int i5 = (int)(j6 << 48 >>> 48);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[30];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/ElytraBypass/1.txt>";
      int k1 = 3639 /* encrypted table #0, raw/blobs/ElytraBypass/0.txt */;
      char c0 = '0';
      int j5 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j5, j5 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((j5 += c0) >= k1) {
                     c = astring;
                     e = new String[30];
                     q = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[14];
                     int jx = 0;
                     String s = "\u00b6O\u0002\u00bd\u00fc\u0000\u0007O.\u00a6\"\u00f4\u0001^J\u00f9*2\\C\u0095\u0085\u00d5bi,@@\u0001\u0012{\u00d9\u00d6\u00a6\u00c9\u0089\u0081\f\u0016\u00ab\u00aa\u00e5\u0087\u0012\u00c2s\u008c\u0088\u008d\u0003\u00dc\u00b7\u00ef\u009d3\u0018\u00d7\u00c9\u00ec\u0090<yk\u00efH<\u0099>\u0004\u00b6\u00d2 \u0000\u00fe\u00e0;s\u007fra\u00d3\u00a6\u00f5\u000e\u00a5\u00cb\u008c\u00b1,Z\u00a8\u00ff4\u00d0k\u00fa";
                     int k = "\u00b6O\u0002\u00bd\u00fc\u0000\u0007O.\u00a6\"\u00f4\u0001^J\u00f9*2\\C\u0095\u0085\u00d5bi,@@\u0001\u0012{\u00d9\u00d6\u00a6\u00c9\u0089\u0081\f\u0016\u00ab\u00aa\u00e5\u0087\u0012\u00c2s\u008c\u0088\u008d\u0003\u00dc\u00b7\u00ef\u009d3\u0018\u00d7\u00c9\u00ec\u0090<yk\u00efH<\u0099>\u0004\u00b6\u00d2 \u0000\u00fe\u00e0;s\u007fra\u00d3\u00a6\u00f5\u000e\u00a5\u00cb\u008c\u00b1,Z\u00a8\u00ff4\u00d0k\u00fa"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int k5 = jx++;
                        long l5 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = l5;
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
                           long i6 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[k5] = i6;
                                 if (b0 >= k) {
                                    n = along;
                                    p = new Integer[14];
                                    KProperty[] akproperty = new KProperty[c<"x">(8350, 6466152951093375147L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       ElytraBypass.class, b<"u">(19276, 2769378007747036689L ^ l1), b<"u">(5303, 2948207841208261089L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       ElytraBypass.class, b<"u">(1585, 1203458734392298357L ^ l1), b<"u">(20906, 5278242434447678694L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       ElytraBypass.class, b<"u">(28486, 650840774706799124L ^ l1), b<"u">(13067, 568112063364038219L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       ElytraBypass.class, b<"u">(26713, 7776594952342938907L ^ l1), b<"u">(5725, 6337666644958042908L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       ElytraBypass.class, b<"u">(8760, 3361472431422599023L ^ l1), b<"u">(2058, 6117823945055782228L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       ElytraBypass.class, b<"u">(8356, 527228529371278830L ^ l1), b<"u">(27436, 7247103577137260131L ^ l1), 0
                                    );
                                    akproperty[c<"x">(7473, 5614917872079473934L ^ l1)] = new PropertyReference1Impl(
                                       ElytraBypass.class, b<"u">(29827, 3752619511362304454L ^ l1), b<"u">(10130, 5142877166245898955L ^ l1), 0
                                    );
                                    d = akproperty;
                                    j = new ElytraBypass((short)i2, (short)j2, k2);
                                    o = SettingFactory.P(
                                       j, b<"u">(11156, 3422029330823309018L ^ l1), kj.VANILLA, l2, null, null, c<"x">(25036, 4098165414378009082L ^ l1), null
                                    );
                                    T = SettingFactory.H(
                                       j,
                                       b<"u">(6863, 3427457574622844802L ^ l1),
                                       0.42F,
                                       RangesKt.rangeTo(0.1F, 20.0F),
                                       null,
                                       null,
                                       c<"x">(15660, 2704944533865508118L ^ l1),
                                       null,
                                       i3
                                    );
                                    M = k_.O(
                                       SettingFactory.H(
                                          j,
                                          b<"u">(24859, 3211925267748727875L ^ l1),
                                          0.0F,
                                          RangesKt.rangeTo(0.0F, 5.0F),
                                          null,
                                          null,
                                          c<"x">(11085, 965620459405065075L ^ l1),
                                          null,
                                          i3
                                       ),
                                       0.0F,
                                       (char)k4,
                                       l4,
                                       b<"u">(20788, 8047340115326999663L ^ l1),
                                       i5
                                    );
                                    g = SettingFactory.r(j, b<"u">(12704, 2158146562501410027L ^ l1), false, null, ElytraBypass::J, 4, j4, null);
                                    W = SettingFactory.r(j, b<"u">(17449, 7726858766469138803L ^ l1), false, null, ElytraBypass::X, 4, j4, null);
                                    D = SettingFactory.r(j, b<"u">(22465, 6972174660959509126L ^ l1), false, null, ElytraBypass::V, 4, j4, null);
                                    y = SettingFactory.i(
                                       j,
                                       j3,
                                       b<"u">(5509, 7167556989136623814L ^ l1),
                                       2,
                                       new IntRange(1, c<"x">(19415, 4887521877316623333L ^ l1)),
                                       null,
                                       ElytraBypass::i,
                                       c<"x">(9945, 8949849517892712161L ^ l1),
                                       null
                                    );
                                    i = new oy((short)k3, l3, (char)i4);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k5] = i6;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "H\u00eca\u0094\u00e9\u008a\u0003V~Z\u0010\u007f,\u00801+";
                                 k = "H\u00eca\u0094\u00e9\u008a\u0003V~Z\u0010\u007f,\u00801+".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k5 = jx++;
                           l5 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j5);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j5 += c0) < k1) {
                     c0 = s1.charAt(j5);
                     continue label54;
                  }

                  s1 = "\u0095j\u00d9\u0087\u00desgG\u0019\u00e1\u007f\u00ac\u00d1\u009cum\u00de\u00cd\u00e3\\\u00a3\u0010\u00d3\u00da\u0018\u00d1i\u0002\u00c7\u00d8\u000f\u00bc\u0089\u00bd\u00af\u00beH\u00ab\u000e\u00fb\u00e8\u0080>\u00c9[\u0082WDe";
                  k1 = "\u0095j\u00d9\u0087\u00desgG\u0019\u00e1\u007f\u00ac\u00d1\u009cum\u00de\u00cd\u00e3\\\u00a3\u0010\u00d3\u00da\u0018\u00d1i\u0002\u00c7\u00d8\u000f\u00bc\u0089\u00bd\u00af\u00beH\u00ab\u000e\u00fb\u00e8\u0080>\u00c9[\u0082WDe"
                     .length();
                  c0 = 24;
                  j5 = -1;
            }

            s2 = s1.substring(++j5, j5 + c0);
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 19644;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])h.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bm", exception);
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
         e[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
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
         throw new RuntimeException("su/catlean/bm" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 4545;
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
         long jx = n[ix];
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
            throw new RuntimeException("su/catlean/bm", exception);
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
         throw new RuntimeException("su/catlean/bm" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
