package su.catlean.module.player;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.game.oy;
import su.catlean.model.a;
import su.catlean.module.Module;
import su.catlean.world.wi;

public final class AutoArmor extends Module {
   @NotNull
   public static final AutoArmor X;
   static final KProperty[] n;
   @NotNull
   private static final EnumSetting Y;
   @NotNull
   private static final EnumSetting N;
   @NotNull
   private static final EnumSetting H;
   @NotNull
   private static final EnumSetting Z;
   @NotNull
   private static final EnumSetting T;
   @NotNull
   private static final IntSetting B;
   @NotNull
   private static final BoolSetting P;
   @NotNull
   private static final BoolSetting t;
   @NotNull
   private static final BoolSetting J;
   @NotNull
   private static final BoolSetting u;
   @NotNull
   private static final BoolSetting a;
   @NotNull
   private static oy O;
   @NotNull
   private static oy U;
   @NotNull
   private static final List p;
   private static final long c = xf.a(-2900144744316281418L, -6698534388619662028L, MethodHandles.lookup().lookupClass()).a(144095876601451L);
   private static final String[] d;
   private static final String[] e;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;

   private AutoArmor(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 11806989260374L;
      super(b<"n">(20464, 7497420847040430836L ^ var1), SubCategories.J(), null, ix, 4, null);
   }

   private final _k M(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 116025840546782L;
      return (_k)Y.p(this, ix, n[0]);
   }

   private final _k U(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 1366515869136L;
      return (_k)N.p(this, ix, n[1]);
   }

   private final _k J(char var1, long var2) {
      long ix = ((long)var1 << 48 | var2 << 16 >>> 16) ^ c;
      long jx = ix ^ 108289643613695L;
      return (_k)H.p(this, jx, n[2]);
   }

   private final _k L(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 136623726493074L;
      return (_k)Z.p(this, ix, n[3]);
   }

   private final sq Q(int var1, int var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 35162987766617L;
      return (sq)T.p(this, jx, n[4]);
   }

   private final int t(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 106305981442889L;
      return ((Number)B.p(this, ix, n[5])).intValue();
   }

   private final boolean A(char var1, int var2, char var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 44021553418652L;
      return (Boolean)P.p(this, jx, n[c<"g">(21433, 2664702593169960875L ^ ix)]);
   }

   private final boolean x(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 64967419857479L;
      return (Boolean)t.p(this, ix, n[c<"g">(23314, 8971775680988609746L ^ var1)]);
   }

   private final boolean Y(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 123580166132358L;
      return (Boolean)J.p(this, ix, n[c<"g">(9173, 6405139040235969729L ^ var1)]);
   }

   private final boolean q(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 70301752372191L;
      return (Boolean)u.p(this, ix, n[c<"g">(30975, 8453082591142543024L ^ var1)]);
   }

   private final boolean w(long var1, char var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 55063839243332L;
      return (Boolean)a.p(this, jx, n[c<"g">(27643, 7898294739897956899L ^ ix)]);
   }

   @NotNull
   public final oy c() {
      return O;
   }

   public final void q(@NotNull oy var1, long var2) {
      var2 = c ^ var2;
      Intrinsics.checkNotNullParameter(var1, b<"n">(23865, 3705690537935905254L ^ var2));
      O = var1;
   }

   @Flow(
      priority = -10
   )
   private final void B(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoArmor.txt]
   }

   private final int d(ItemStack param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoArmor.txt]
   }

   private final EquipmentSlot t(long param1, ItemStack param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoArmor.txt]
   }

   public static final int E(AutoArmor var0, long var1, ItemStack var3) {
      var1 = c ^ var1;
      long ix = var1 ^ 135216425794442L;
      return var0.d(var3, ix);
   }

   static {
      long l1 = c ^ 58216977689637L;
      long i2 = l1 ^ 121069098293747L;
      long j2 = l1 ^ 77230935104040L;
      long k2 = l1 ^ 59125970995861L;
      long i5 = l1 ^ 64085376562786L;
      int l2 = (int)((l1 ^ 64085376562786L) >>> 48);
      int i3 = (int)((l1 ^ 64085376562786L) << 16 >>> 32);
      int j3 = (int)(i5 << 48 >>> 48);
      long k3 = l1 ^ 114702401362183L;
      long l3 = l1 ^ 55662518953549L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[40];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/AutoArmor/2.txt>";
      int k1 = 4590 /* encrypted table #0, raw/blobs/AutoArmor/0.txt */;
      char c0 = 24;
      int i4 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i4, i4 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((i4 += c0) >= k1) {
                     d = astring;
                     e = new String[40];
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
                     String s = "<encrypted string table #3 — raw/blobs/AutoArmor/3.txt>";
                     int k = 694 /* encrypted table #1, raw/blobs/AutoArmor/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int j4 = jx++;
                        long k4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = k4;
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
                           long l4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[j4] = l4;
                                 if (b0 >= k) {
                                    h = along;
                                    i = new Integer[25];
                                    KProperty[] akproperty = new KProperty[c<"g">(1756, 4820784383054656155L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       AutoArmor.class, b<"n">(8934, 2591587014231314996L ^ l1), b<"n">(26573, 4805583120503576340L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       AutoArmor.class, b<"n">(17564, 9168541783453512792L ^ l1), b<"n">(31341, 7298654955158899375L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       AutoArmor.class, b<"n">(26260, 3359637971933402693L ^ l1), b<"n">(2853, 7590613751066164201L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       AutoArmor.class, b<"n">(1284, 6272162930315195857L ^ l1), b<"n">(5107, 776474572543157028L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       AutoArmor.class, b<"n">(17825, 6620516691110770034L ^ l1), b<"n">(15917, 4828943415357689558L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       AutoArmor.class, b<"n">(21544, 1201854431604712696L ^ l1), b<"n">(18172, 5833020765578016311L ^ l1), 0
                                    );
                                    akproperty[c<"g">(8639, 3466232090042635746L ^ l1)] = new PropertyReference1Impl(
                                       AutoArmor.class, b<"n">(32685, 209374564227551091L ^ l1), b<"n">(20533, 4895342857506955507L ^ l1), 0
                                    );
                                    akproperty[c<"g">(32766, 7942149772417223604L ^ l1)] = new PropertyReference1Impl(
                                       AutoArmor.class, b<"n">(24935, 8831552475665863101L ^ l1), b<"n">(198, 4628706647923945501L ^ l1), 0
                                    );
                                    akproperty[c<"g">(12602, 649742660926932337L ^ l1)] = new PropertyReference1Impl(
                                       AutoArmor.class, b<"n">(11044, 3485879175118576632L ^ l1), b<"n">(4909, 2843984774519382999L ^ l1), 0
                                    );
                                    akproperty[c<"g">(30515, 4646291972781032296L ^ l1)] = new PropertyReference1Impl(
                                       AutoArmor.class, b<"n">(5230, 4284701430934168762L ^ l1), b<"n">(22948, 6966345380256328036L ^ l1), 0
                                    );
                                    akproperty[c<"g">(18260, 6983590493007016730L ^ l1)] = new PropertyReference1Impl(
                                       AutoArmor.class, b<"n">(28130, 981790642102607137L ^ l1), b<"n">(15737, 7012150279453461939L ^ l1), 0
                                    );
                                    n = akproperty;
                                    X = new AutoArmor(i2);
                                    Y = SettingFactory.P(
                                       X,
                                       b<"n">(16439, 818397035373670648L ^ l1),
                                       _k.PROTECTION,
                                       j2,
                                       null,
                                       null,
                                       c<"g">(29223, 3753528798206903912L ^ l1),
                                       null
                                    );
                                    N = SettingFactory.P(
                                       X,
                                       b<"n">(32592, 1048967456202428328L ^ l1),
                                       _k.PROTECTION,
                                       j2,
                                       null,
                                       null,
                                       c<"g">(1220, 1709141352575119494L ^ l1),
                                       null
                                    );
                                    H = SettingFactory.P(
                                       X,
                                       b<"n">(31367, 7051016307360434808L ^ l1),
                                       _k.PROTECTION,
                                       j2,
                                       null,
                                       null,
                                       c<"g">(1220, 1709141352575119494L ^ l1),
                                       null
                                    );
                                    Z = SettingFactory.P(
                                       X,
                                       b<"n">(21632, 4698227012929922121L ^ l1),
                                       _k.PROTECTION,
                                       j2,
                                       null,
                                       null,
                                       c<"g">(1220, 1709141352575119494L ^ l1),
                                       null
                                    );
                                    T = SettingFactory.P(
                                       X, b<"n">(22847, 4860870127278959046L ^ l1), sq.IGNORE, j2, null, null, c<"g">(1220, 1709141352575119494L ^ l1), null
                                    );
                                    B = SettingFactory.i(
                                       X,
                                       k2,
                                       b<"n">(22317, 468720033560405971L ^ l1),
                                       1,
                                       new IntRange(0, c<"g">(27643, 7898278757217034157L ^ l1)),
                                       null,
                                       null,
                                       c<"g">(3249, 3364243125873424624L ^ l1),
                                       null
                                    );
                                    P = SettingFactory.r(X, b<"n">(3787, 860665974198140428L ^ l1), false, null, null, c<"g">(1220, 1709141352575119494L ^ l1), l3, null);
                                    t = SettingFactory.r(X, b<"n">(27307, 8072772121627957878L ^ l1), false, null, null, c<"g">(1220, 1709141352575119494L ^ l1), l3, null);
                                    J = SettingFactory.r(X, b<"n">(8325, 5073793051966296141L ^ l1), false, null, null, c<"g">(1220, 1709141352575119494L ^ l1), l3, null);
                                    u = SettingFactory.r(X, b<"n">(22665, 6958474386970159172L ^ l1), true, null, null, c<"g">(1220, 1709141352575119494L ^ l1), l3, null);
                                    a = SettingFactory.r(X, b<"n">(4678, 6572387162199155335L ^ l1), false, null, null, c<"g">(1220, 1709141352575119494L ^ l1), l3, null);
                                    O = new oy((short)l2, i3, (char)j3);
                                    U = new oy((short)l2, i3, (char)j3);
                                    wi[] awi = new wi[]{
                                       new wi(EquipmentSlot.FEET, c<"g">(2932, 7906262810418069293L ^ l1), -1, -1, k3, -1),
                                       new wi(EquipmentSlot.LEGS, c<"g">(23618, 3087215954783299595L ^ l1), -1, -1, k3, -1),
                                       new wi(EquipmentSlot.CHEST, c<"g">(380, 1413124918447682876L ^ l1), -1, -1, k3, -1),
                                       new wi(EquipmentSlot.HEAD, c<"g">(4700, 5116309069472704016L ^ l1), -1, -1, k3, -1)
                                    };
                                    p = CollectionsKt.listOf(awi);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j4] = l4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u0098\u00b3\u0093\u00c8I\u00e8\u00b2\u00d6\u00f0%\u008b\to\u00ae\u00cdU";
                                 k = "\u0098\u00b3\u0093\u00c8I\u00e8\u00b2\u00d6\u00f0%\u008b\to\u00ae\u00cdU".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j4 = jx++;
                           k4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i4);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i4 += c0) < k1) {
                     c0 = s1.charAt(i4);
                     continue label54;
                  }

                  s1 = "[\u00ed\u00f1\u0082p\u001fe\u00f64\u0085Eh{p\u0094\u00e2\u009c\u00f4\u0012c#\u00bd\u00b1\u00cb\u0093\u00a2\u00e3zU\u007fF\u0007\u0018\u00e3\u00c6\u00a4\u00cc\u00d1\u00f91\u00b2\u00ef\u00ab\u00ca\u00ae\u00e3\u00dd\u00ea\n\u00d6\u0092\u000e=\u00b9\n\n\u00bc";
                  k1 = "[\u00ed\u00f1\u0082p\u001fe\u00f64\u0085Eh{p\u0094\u00e2\u009c\u00f4\u0012c#\u00bd\u00b1\u00cb\u0093\u00a2\u00e3zU\u007fF\u0007\u0018\u00e3\u00c6\u00a4\u00cc\u00d1\u00f91\u00b2\u00ef\u00ab\u00ca\u00ae\u00e3\u00dd\u00ea\n\u00d6\u0092\u000e=\u00b9\n\n\u00bc"
                     .length();
                  c0 = ' ';
                  i4 = -1;
            }

            s2 = s1.substring(++i4, i4 + c0);
            b1 = 0;
         }
      }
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 30964;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/j5", exception);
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
         throw new RuntimeException("su/catlean/j5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 15456;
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
         long jx = h[ix];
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
            throw new RuntimeException("su/catlean/j5", exception);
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
         throw new RuntimeException("su/catlean/j5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
