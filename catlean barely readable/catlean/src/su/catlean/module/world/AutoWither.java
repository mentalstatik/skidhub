package su.catlean.module.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.ii;
import su.catlean.module.Module;

public final class AutoWither extends Module {
   @NotNull
   public static final AutoWither o;
   static final KProperty[] q;
   @NotNull
   private static final EnumSetting j;
   @NotNull
   private static final IntSetting d;
   @NotNull
   private static final IntSetting g;
   @NotNull
   private static final BoolSetting N;
   @NotNull
   private static final EnumSetting D;
   @NotNull
   private static final EnumSetting C;
   @NotNull
   private static final EnumSetting B;
   @NotNull
   private static final FloatSetting Y;
   @NotNull
   private static final FloatSetting t;
   @NotNull
   private static final BoolSetting G;
   @NotNull
   private static final EnumSetting w;
   @NotNull
   private static final List W;
   private static int T;
   @NotNull
   private static ii p;
   private static final long a = xf.a(3961242977870654824L, -1858177447711473059L, MethodHandles.lookup().lookupClass()).a(269762775844322L);
   private static final String[] c;
   private static final String[] e;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] n;
   private static final Map r;

   private AutoWither(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 84556072541122L;
      super(b<"o">(28913, 8774088002022036919L ^ var1), SubCategories.h(), null, ix, 4, null);
   }

   private final u_ G(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 24091267237610L;
      return (u_)j.p(this, ix, q[0]);
   }

   private final void K(u_ var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 52579127190190L;
      j.E(this, ix, q[0], var1);
   }

   private final int Q(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 84411923586269L;
      return ((Number)d.p(this, ix, q[1])).intValue();
   }

   private final void U(int var1, char var2, int var3, char var4) {
      long ix = ((long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      long jx = ix ^ 80392095295322L;
      d.E(this, jx, q[1], var1);
   }

   private final int y(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 20127892740160L;
      return ((Number)g.p(this, ix, q[2])).intValue();
   }

   private final void b(long var1, int var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 136401263704348L;
      g.E(this, ix, q[2], var3);
   }

   private final boolean v(int var1, int var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 19330645323658L;
      return (Boolean)N.p(this, jx, q[3]);
   }

   private final void C(long var1, boolean var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 94262344253206L;
      N.E(this, ix, q[3], var3);
   }

   private final eb J(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 92608142712266L;
      return (eb)D.p(this, ix, q[4]);
   }

   private final void E(long var1, eb var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 73501243770329L;
      D.E(this, ix, q[4], var3);
   }

   private final tm f(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 84864839662619L;
      return (tm)C.p(this, ix, q[5]);
   }

   private final void I(long var1, tm var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 24920827803220L;
      C.E(this, ix, q[5], var3);
   }

   private final iu m(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 112097215942936L;
      return (iu)B.p(this, ix, q[c<"k">(19010, 2744265499889832517L ^ var1)]);
   }

   private final void M(iu var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 97115594111054L;
      B.E(this, ix, q[c<"k">(18044, 5588002454567252665L ^ var2)], var1);
   }

   private final float M(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 28331115833653L;
      return ((Number)Y.p(this, ix, q[c<"k">(14473, 3216999973495838880L ^ var1)])).floatValue();
   }

   private final void v(short var1, char var2, int var3, float var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 116586978321710L;
      Y.E(this, jx, q[c<"k">(7708, 3714441533983700901L ^ ix)], var4);
   }

   private final float A(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 21130741791474L;
      return ((Number)t.p(this, ix, q[c<"k">(25570, 6294601004451991555L ^ var1)])).floatValue();
   }

   private final void q(long var1, float var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 128201171536299L;
      t.E(this, ix, q[c<"k">(6465, 125904748545776766L ^ var1)], var3);
   }

   private final boolean U(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 24804771103939L;
      return (Boolean)G.p(this, ix, q[c<"k">(19743, 1259495566986313926L ^ var1)]);
   }

   private final void b(boolean var1, long var2, short var4) {
      long ix = (var2 << 16 | (long)var4 << 48 >>> 48) ^ a;
      long jx = ix ^ 136969194232322L;
      G.E(this, jx, q[c<"k">(22458, 7406608170982539554L ^ ix)], var1);
   }

   private final y8 I(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 95817461724239L;
      return (y8)w.p(this, ix, q[c<"k">(671, 8632533720017944526L ^ var1)]);
   }

   private final void E(y8 var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 131499303082597L;
      w.E(this, ix, q[c<"k">(671, 8632514427036144744L ^ var2)], var1);
   }

   @Flow
   private final void V(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoWither.txt]
   }

   private final void F(long param1, BlockPos param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoWither.txt]
   }

   private final void m(long param1, BlockPos param3, p8 param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoWither.txt]
   }

   private static final boolean T() {
      long ix = a ^ 24284206834799L;
      long jx = ix ^ 75125652894561L;

      try {
         if (o.G(jx) == u_.Instant) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 2434861076616989160L, ix);
      }

      return false;
   }

   private static final boolean i() {
      long ix = a ^ 86490555436032L;
      long jx = ix ^ 31800752233230L;

      try {
         if (o.G(jx) == u_.Instant) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -3916718253338091129L, ix);
      }

      return false;
   }

   private static final Unit O() {
      return Unit.INSTANCE;
   }

   static {
      long l1 = a ^ 89261080277796L;
      long i2 = l1 ^ 85326603848550L;
      long j2 = l1 ^ 41245467387158L;
      long k2 = l1 ^ 95077043205547L;
      long l2 = l1 ^ 88233627767562L;
      long i3 = l1 ^ 89204318411123L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[35];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/AutoWither/1.txt>";
      int k1 = 4084 /* encrypted table #0, raw/blobs/AutoWither/0.txt */;
      char c0 = 16;
      int j3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j3, j3 + c0);
         int i4 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (i4) {
               case 0:
                  astring[j1++] = s3;
                  if ((j3 += c0) >= k1) {
                     c = astring;
                     e = new String[35];
                     r = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[18];
                     int jx = 0;
                     String s = "j\u00bfj\"P~H\r8\u0000\u00a9\u0088c,74v\u00e8p{\u00a0\u00dbiX\u0087\u0016\u009a\u00fd\u0093\u0098\u00d4\u00f6\u00c2\u0098\u00d7=\u0086\u000fbXF\u00fd\u00fec\u0088\u0082\u00a7\n\u00a5\u0014\u00b9\u00fd\u0085\\y\u008c\u00c7\u00115\u0089\u00f3o\u00f6\u009f!Q\u00a6\u00f0\u0002N\u00ddh\u00d2o\u008d\u0011?j\u00cau\u00e9\u0089\u00d75\u00b3\u00fd/\u008a\u0096\u0096\u00e9\u0086\u0089\u00d9\u00df\u00c9\u00bev\u00b9\u00f93\u00e6\u00c5\u00cc\u00fb\u00fd\u00a5\u0002\u00f2U-\u0093\u00f9\u00b9\u00c4\u00bc=\u00f3\u0090\u000e\u00b4\u0005`\u0082\u00daZC\u00ea";
                     int k = "j\u00bfj\"P~H\r8\u0000\u00a9\u0088c,74v\u00e8p{\u00a0\u00dbiX\u0087\u0016\u009a\u00fd\u0093\u0098\u00d4\u00f6\u00c2\u0098\u00d7=\u0086\u000fbXF\u00fd\u00fec\u0088\u0082\u00a7\n\u00a5\u0014\u00b9\u00fd\u0085\\y\u008c\u00c7\u00115\u0089\u00f3o\u00f6\u009f!Q\u00a6\u00f0\u0002N\u00ddh\u00d2o\u008d\u0011?j\u00cau\u00e9\u0089\u00d75\u00b3\u00fd/\u008a\u0096\u0096\u00e9\u0086\u0089\u00d9\u00df\u00c9\u00bev\u00b9\u00f93\u00e6\u00c5\u00cc\u00fb\u00fd\u00a5\u0002\u00f2U-\u0093\u00f9\u00b9\u00c4\u00bc=\u00f3\u0090\u000e\u00b4\u0005`\u0082\u00daZC\u00ea"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        i4 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(i4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i4 = jx++;
                        long k3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = k3;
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
                           long l3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[i4] = l3;
                                 if (b0 >= k) {
                                    i = along;
                                    n = new Integer[18];
                                    KProperty[] akproperty = new KProperty[c<"k">(12359, 3595324323396231093L ^ l1)];
                                    akproperty[0] = new MutablePropertyReference1Impl(
                                       AutoWither.class, b<"o">(17175, 7542257315174344989L ^ l1), b<"o">(5464, 2022560759203151706L ^ l1), 0
                                    );
                                    akproperty[1] = new MutablePropertyReference1Impl(
                                       AutoWither.class, b<"o">(15215, 2895109774703399285L ^ l1), b<"o">(523, 6771524812771469322L ^ l1), 0
                                    );
                                    akproperty[2] = new MutablePropertyReference1Impl(
                                       AutoWither.class, b<"o">(23043, 8587136527183114269L ^ l1), b<"o">(29879, 3473916096035970751L ^ l1), 0
                                    );
                                    akproperty[3] = new MutablePropertyReference1Impl(
                                       AutoWither.class, b<"o">(27163, 719816972095406110L ^ l1), b<"o">(32448, 1477020217001989331L ^ l1), 0
                                    );
                                    akproperty[4] = new MutablePropertyReference1Impl(
                                       AutoWither.class, b<"o">(8641, 4372036698313100234L ^ l1), b<"o">(18628, 3333842781299368669L ^ l1), 0
                                    );
                                    akproperty[5] = new MutablePropertyReference1Impl(
                                       AutoWither.class, b<"o">(23558, 655849412683625984L ^ l1), b<"o">(30932, 8062738653832336075L ^ l1), 0
                                    );
                                    akproperty[c<"k">(18044, 5588045745442974095L ^ l1)] = new MutablePropertyReference1Impl(
                                       AutoWither.class, b<"o">(3442, 1828282991286855542L ^ l1), b<"o">(3517, 232868280989919122L ^ l1), 0
                                    );
                                    akproperty[c<"k">(7708, 3714416226301227507L ^ l1)] = new MutablePropertyReference1Impl(
                                       AutoWither.class, b<"o">(1914, 1869519270423309686L ^ l1), b<"o">(6142, 4040688908507725309L ^ l1), 0
                                    );
                                    akproperty[c<"k">(6465, 125900843270747821L ^ l1)] = new MutablePropertyReference1Impl(
                                       AutoWither.class, b<"o">(30423, 6678379270140746956L ^ l1), b<"o">(23047, 8534068772088803337L ^ l1), 0
                                    );
                                    akproperty[c<"k">(22458, 7406593440085145688L ^ l1)] = new MutablePropertyReference1Impl(
                                       AutoWither.class, b<"o">(13159, 7343019675644762487L ^ l1), b<"o">(24370, 221281327691527474L ^ l1), 0
                                    );
                                    akproperty[c<"k">(24508, 8343188001733832792L ^ l1)] = new MutablePropertyReference1Impl(
                                       AutoWither.class, b<"o">(5348, 1791453543452622585L ^ l1), b<"o">(7300, 8772788509180868233L ^ l1), 0
                                    );
                                    q = akproperty;
                                    o = new AutoWither(i2);
                                    j = SettingFactory.P(
                                       o, b<"o">(5083, 100378233536035274L ^ l1), u_.Vanilla, j2, null, null, c<"k">(15440, 3257651502540034998L ^ l1), null
                                    );
                                    d = SettingFactory.i(
                                       o,
                                       k2,
                                       b<"o">(27724, 3169034268167652955L ^ l1),
                                       c<"k">(18044, 5588045745442974095L ^ l1),
                                       new IntRange(2, c<"k">(18044, 5588045745442974095L ^ l1)),
                                       null,
                                       AutoWither::T,
                                       c<"k">(6465, 125900843270747821L ^ l1),
                                       null
                                    );
                                    g = SettingFactory.i(
                                       o,
                                       k2,
                                       b<"o">(18320, 2309904090786819468L ^ l1),
                                       0,
                                       new IntRange(0, c<"k">(671, 8632519465890819445L ^ l1)),
                                       null,
                                       AutoWither::i,
                                       c<"k">(6465, 125900843270747821L ^ l1),
                                       null
                                    );
                                    N = SettingFactory.r(o, b<"o">(14599, 5507053728233067295L ^ l1), true, null, null, c<"k">(21723, 1974193698131770170L ^ l1), i3, null);
                                    D = SettingFactory.P(
                                       o,
                                       b<"o">(9372, 5929869698632748722L ^ l1),
                                       su.catlean.model.enums.eb.Normal,
                                       j2,
                                       null,
                                       null,
                                       c<"k">(21723, 1974193698131770170L ^ l1),
                                       null
                                    );
                                    C = SettingFactory.P(
                                       o, b<"o">(6432, 4985477669820379943L ^ l1), tm.Strict, j2, null, null, c<"k">(21723, 1974193698131770170L ^ l1), null
                                    );
                                    B = SettingFactory.P(
                                       o, b<"o">(31901, 8956632764532381330L ^ l1), iu.Silent, j2, null, null, c<"k">(21723, 1974193698131770170L ^ l1), null
                                    );
                                    Y = SettingFactory.H(
                                       o,
                                       b<"o">(26361, 7033077434752388331L ^ l1),
                                       4.0F,
                                       RangesKt.rangeTo(2.0F, 10.0F),
                                       null,
                                       null,
                                       c<"k">(23977, 9131079865628258889L ^ l1),
                                       null,
                                       l2
                                    );
                                    t = SettingFactory.H(
                                       o,
                                       b<"o">(10166, 5445632827098271139L ^ l1),
                                       4.0F,
                                       RangesKt.rangeTo(2.0F, 10.0F),
                                       null,
                                       null,
                                       c<"k">(19151, 890640385830970662L ^ l1),
                                       null,
                                       l2
                                    );
                                    G = SettingFactory.r(o, b<"o">(4990, 6675885278574131539L ^ l1), true, null, null, c<"k">(21723, 1974193698131770170L ^ l1), i3, null);
                                    w = SettingFactory.P(
                                       o, b<"o">(24577, 1848038922924509704L ^ l1), y8.LYING, j2, null, null, c<"k">(21723, 1974193698131770170L ^ l1), null
                                    );
                                    W = new ArrayList();
                                    p = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = l3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00fa8\\\u00a2\u00e2\u00edo\u0089\u0099\u00ef\u00f8\u00e0\u00a92\u008f}";
                                 k = "\u00fa8\\\u00a2\u00e2\u00edo\u0089\u0099\u00ef\u00f8\u00e0\u00a92\u008f}".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i4 = jx++;
                           k3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j3 += c0) < k1) {
                     c0 = s1.charAt(j3);
                     continue label54;
                  }

                  s1 = "\u00cc\u00f0_D*_\f\u0095Si\u00e37\u00f7\u001c\u00ce.\u0099?B\u00ae\u00ee}\u00da5\u00a6&B\u0002\u00ea\u00f5\u00a3\u00ba\u0010]\u00d2T\u00ac\u00aa\u0015\u000e\u00f7\u00f2\u00a9\u00e6\u0096\u00a8\u0003\u00bb@";
                  k1 = "\u00cc\u00f0_D*_\f\u0095Si\u00e37\u00f7\u001c\u00ce.\u0099?B\u00ae\u00ee}\u00da5\u00a6&B\u0002\u00ea\u00f5\u00a3\u00ba\u0010]\u00d2T\u00ac\u00aa\u0015\u000e\u00f7\u00f2\u00a9\u00e6\u0096\u00a8\u0003\u00bb@"
                     .length();
                  c0 = ' ';
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
            i4 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 23839;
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
            throw new RuntimeException("su/catlean/r6", exception);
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
         throw new RuntimeException("su/catlean/r6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 22771;
      if (n[ix] == null) {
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
         Object[] aobject = (Object[])r.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               r.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/r6", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         n[ix] = k;
      }

      return n[ix];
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
         throw new RuntimeException("su/catlean/r6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
