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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.AfterSendPacket;
import su.catlean.event.events.network.SendPacket;
import su.catlean.module.Module;

public final class MaceSwap extends Module {
   @NotNull
   public static final MaceSwap R;
   static final KProperty[] C;
   @NotNull
   private static final IntSetting F;
   @NotNull
   private static final EnumSetting U;
   @NotNull
   private static final BoolSetting V;
   @NotNull
   private static final BoolSetting r;
   @NotNull
   private static final BoolSetting M;
   @NotNull
   private static final BoolSetting g;
   @NotNull
   private static final IntSetting u;
   private static int G;
   private static final long a = xf.a(-6654529086397561221L, -6565979181552504218L, MethodHandles.lookup().lookupClass()).a(95329721921650L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;

   private MaceSwap(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 48525969455543L;
      super(b<"m">(30235, 8664351465332552439L ^ var1), SubCategories.s(), null, ix, 4, null);
   }

   private final int Q(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 49853937695721L;
      return ((Number)F.p(this, ix, C[0])).intValue();
   }

   private final ya H(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 140715476323118L;
      return (ya)U.p(this, ix, C[1]);
   }

   private final boolean J(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 42165390260186L;
      return (Boolean)V.p(this, ix, C[2]);
   }

   private final boolean x(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 98443770529929L;
      return (Boolean)r.p(this, ix, C[3]);
   }

   private final boolean k(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 130261903470892L;
      return (Boolean)M.p(this, ix, C[4]);
   }

   private final boolean m(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 99344521351378L;
      return (Boolean)g.p(this, ix, C[5]);
   }

   private final int N(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 2377835033123L;
      return ((Number)u.p(this, ix, C[c<"s">(27491, 3418644990986795403L ^ var1)])).intValue();
   }

   @Flow
   private final void C(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/MaceSwap.txt]
   }

   @Flow
   private final void E(AfterSendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/MaceSwap.txt]
   }

   private static final boolean v() {
      long ix = a ^ 56084419437910L;
      long jx = ix ^ 91224967758696L;
      return R.J(jx);
   }

   private static final boolean G() {
      long ix = a ^ 61711665114717L;
      long jx = ix ^ 41603573313387L;
      return R.m(jx);
   }

   private static final boolean Y(ItemStack var0) {
      long ix = a ^ 106890547511448L;
      Intrinsics.checkNotNullParameter(var0, b<"m">(24167, 1198439717922127164L ^ ix));
      return Intrinsics.areEqual(var0.getItem(), Items.MACE);
   }

   private static final boolean g(ItemStack param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/MaceSwap.txt]
   }

   private static final boolean r(ItemStack param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/MaceSwap.txt]
   }

   private static final boolean x(ItemStack param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/MaceSwap.txt]
   }

   private static final void u(ga var0, Entity var1) {
      long ix = a ^ 97568478629684L;
      long jx = ix ^ 23411858792707L;
      long k = ix ^ 12011191878687L;
      long l = ix ^ 106718563000738L;
      p2.N.T(var0.S(), jx);
      lz.j(l).attack((Player)lz.l(k), var1);
      lz.l(k).swing(InteractionHand.MAIN_HAND);
   }

   private static final void m(int var0) {
      long ix = a ^ 20716070459801L;
      long jx = ix ^ 104596529821614L;
      p2.N.T(var0, jx);
   }

   static {
      long l1 = a ^ 28667233079154L;
      long i2 = l1 ^ 130863850086523L;
      long j2 = l1 ^ 5493015720134L;
      long k2 = l1 ^ 112579224360261L;
      long l2 = l1 ^ 4017263795230L;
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
      String s1 = "<encrypted string table #1 — raw/blobs/MaceSwap/1.txt>";
      int k1 = 2889 /* encrypted table #0, raw/blobs/MaceSwap/0.txt */;
      char c0 = '(';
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
                     c = astring;
                     d = new String[27];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[8];
                     int jx = 0;
                     String s = "O\u0013\u00d5J:\u0094\u00fa\u00d8\u00b570\u007fL\\\u007f\u00f9\u00ad\u0011\u00e1\u008b\u00bf\u0081|\u007f\u00e7\u00b9\u00b6!N|w\u009d0X\u008c\u0084\u00dc\u00b3\u0017\u0006\r\u00ed\b\t\u00f5\u00af\u00e4\u00b6";
                     int k = "O\u0013\u00d5J:\u0094\u00fa\u00d8\u00b570\u007fL\\\u007f\u00f9\u00ad\u0011\u00e1\u008b\u00bf\u0081|\u007f\u00e7\u00b9\u00b6!N|w\u009d0X\u008c\u0084\u00dc\u00b3\u0017\u0006\r\u00ed\b\t\u00f5\u00af\u00e4\u00b6"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l3, b0).getBytes("ISO-8859-1");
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
                                    h = along;
                                    i = new Integer[8];
                                    KProperty[] akproperty = new KProperty[c<"s">(18129, 1152974627863758213L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       MaceSwap.class, b<"m">(18659, 4122779012095042626L ^ l1), b<"m">(23753, 193926774689689712L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       MaceSwap.class, b<"m">(31936, 1186425308265664639L ^ l1), b<"m">(31483, 8721359684960966229L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       MaceSwap.class, b<"m">(31593, 3562532695566702538L ^ l1), b<"m">(1058, 3258798860282079385L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       MaceSwap.class, b<"m">(21451, 8193706488822955893L ^ l1), b<"m">(30793, 4057873208106538209L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       MaceSwap.class, b<"m">(12347, 4935204010102529179L ^ l1), b<"m">(5280, 7620255003544598546L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       MaceSwap.class, b<"m">(6390, 5251488607239976027L ^ l1), b<"m">(16127, 6349242771918885462L ^ l1), 0
                                    );
                                    akproperty[c<"s">(6771, 6241025405618837792L ^ l1)] = new PropertyReference1Impl(
                                       MaceSwap.class, b<"m">(13084, 594782494027194276L ^ l1), b<"m">(3436, 5118544276982604227L ^ l1), 0
                                    );
                                    C = akproperty;
                                    R = new MaceSwap(k2);
                                    F = SettingFactory.i(
                                       R,
                                       j2,
                                       b<"m">(9253, 4349724777795946638L ^ l1),
                                       0,
                                       new IntRange(0, 5),
                                       null,
                                       null,
                                       c<"s">(24963, 2788800870557524694L ^ l1),
                                       null
                                    );
                                    U = SettingFactory.P(
                                       R, b<"m">(18659, 3645578822263465054L ^ l1), ya.ANY, i2, null, null, c<"s">(30665, 1015236173145617560L ^ l1), null
                                    );
                                    V = SettingFactory.r(R, b<"m">(2924, 3070938438752413654L ^ l1), true, null, null, c<"s">(24137, 8227472250262822169L ^ l1), l2, null);
                                    r = SettingFactory.r(R, b<"m">(27304, 5779684425867150850L ^ l1), true, null, MaceSwap::v, 4, l2, null);
                                    M = SettingFactory.r(R, b<"m">(29808, 8389405712946649300L ^ l1), true, null, null, c<"s">(24137, 8227472250262822169L ^ l1), l2, null);
                                    g = SettingFactory.r(R, b<"m">(17830, 3924764949737269514L ^ l1), true, null, null, c<"s">(24137, 8227472250262822169L ^ l1), l2, null);
                                    u = SettingFactory.i(
                                       R,
                                       j2,
                                       b<"m">(26516, 6071698655912512305L ^ l1),
                                       4,
                                       new IntRange(1, c<"s">(13486, 9209218286175057913L ^ l1)),
                                       null,
                                       MaceSwap::G,
                                       c<"s">(20679, 1180759144028148625L ^ l1),
                                       null
                                    );
                                    G = -1;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = k3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u0015\u0014\u00ea\u00ca\u0000\u00a7\u0081\u0095\u00bfQ\u00c1\u0013\u000f\u00a5\u0080\u00df";
                                 k = "\u0015\u0014\u00ea\u00ca\u0000\u00a7\u0081\u0095\u00bfQ\u00c1\u0013\u000f\u00a5\u0080\u00df".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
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

                  s1 = "\u0082\u00c6/rC\b\u00c9\u00b0\u0083[\u0095\u00bdn\u00df\u0095\u00bd \u00fe75E\u00dc\u00a5\u00f5\u00f3\u00d6\rq\u00ac\u0017\u00ec\u00f8h\u00c5\bbIv\u00be\u00ac\"\u0097\u0001{^p\u00b24\u009f";
                  k1 = "\u0082\u00c6/rC\b\u00c9\u00b0\u0083[\u0095\u00bdn\u00df\u0095\u00bd \u00fe75E\u00dc\u00a5\u00f5\u00f3\u00d6\rq\u00ac\u0017\u00ec\u00f8h\u00c5\bbIv\u00be\u00ac\"\u0097\u0001{^p\u00b24\u009f"
                     .length();
                  c0 = 16;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 7893;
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
            throw new RuntimeException("su/catlean/j6", exception);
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
         throw new RuntimeException("su/catlean/j6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 28975;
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
            throw new RuntimeException("su/catlean/j6", exception);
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
         throw new RuntimeException("su/catlean/j6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
