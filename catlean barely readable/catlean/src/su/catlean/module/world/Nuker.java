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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.game.oy;
import su.catlean.model.c;
import su.catlean.module.Module;
import su.catlean.net.su;
import su.catlean.setting.Keybind;

public final class Nuker extends Module {
   @NotNull
   public static final Nuker M;
   static final KProperty[] O;
   @NotNull
   private static final BoolSetting j;
   @NotNull
   private static final BoolSetting N;
   @NotNull
   private static final BoolSetting Q;
   @NotNull
   private static final BoolSetting Y;
   @NotNull
   private static final BoolSetting o;
   @NotNull
   private static final KeybindSetting G;
   @NotNull
   private static final BoolSetting C;
   @NotNull
   private static final BoolSetting e;
   @NotNull
   private static final GroupSetting r;
   @NotNull
   private static final BoolSetting w;
   @NotNull
   private static final BoolSetting p;
   @NotNull
   private static final BoolSetting I;
   @NotNull
   private static final oy u;
   @NotNull
   private static List q;
   private static final long a = xf.a(6557795787225633221L, 5067206223507094611L, MethodHandles.lookup().lookupClass()).a(114268052384218L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map n;

   private Nuker(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 87420244075311L;
      super(b<"f">(7521, 8181095263135529940L ^ var1), SubCategories.s(), null, ix, 4, null);
   }

   private final boolean t(short var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 54433713546563L;
      return (Boolean)j.p(this, jx, O[0]);
   }

   private final boolean C(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 138366057077265L;
      return (Boolean)N.p(this, ix, O[1]);
   }

   private final boolean a(char var1, int var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 82689651511552L;
      return (Boolean)Q.p(this, jx, O[2]);
   }

   private final boolean i(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 132916174852502L;
      return (Boolean)Y.p(this, ix, O[3]);
   }

   private final boolean G(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 139845666403841L;
      return (Boolean)o.p(this, ix, O[4]);
   }

   private final Keybind m(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 56485789267215L;
      return (dd)G.p(this, ix, O[5]);
   }

   private final boolean Q(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 5930181904784L;
      return (Boolean)C.p(this, ix, O[c<"p">(32120, 4199167534248513863L ^ var1)]);
   }

   private final boolean T(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 114538460087527L;
      return (Boolean)e.p(this, ix, O[c<"p">(16176, 3369861408843193969L ^ var1)]);
   }

   private final Condition M(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 67272967025438L;
      return (nl)r.p(this, ix, O[c<"p">(7918, 1034618001455417431L ^ var1)]);
   }

   private final boolean R(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 59231307555253L;
      return (Boolean)w.p(this, ix, O[c<"p">(13439, 1028869549161066610L ^ var1)]);
   }

   private final boolean n(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 117484751753073L;
      return (Boolean)p.p(this, ix, O[c<"p">(21486, 5576553332359051571L ^ var1)]);
   }

   private final boolean V(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 38870840027674L;
      return (Boolean)I.p(this, ix, O[c<"p">(7913, 7345340820623020382L ^ var1)]);
   }

   @Flow
   private final void Y(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Nuker.txt]
   }

   private final void G(long param1, Player param3, List param4, List param5, short param6, boolean param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Nuker.txt]
   }

   static void S(Nuker var0, Player var1, List var2, List var3, boolean var4, int var5, long var6, Object var8) {
      var6 = a ^ var6;
      long ix = (var6 ^ 10450090297437L) >>> 16;
      int jx = (int)((var6 ^ 10450090297437L) << 48 >>> 48);
      boolean flag = xm.a<"m">(2469355223511843195L, var6);

      label21: {
         int k;
         label20: {
            try {
               k = var5 & c<"p">(7918, 1034657776136014088L ^ var6);
               if (!flag) {
                  break label20;
               }

               if (k == 0) {
                  break label21;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 2499155063308686849L, var6);
            }

            k = 0;
         }

         var4 = k;
      }

      var0.G(ix, var1, var2, var3, (short)jx, (boolean)var4);
   }

   private final BlockState T(long var1, BlockPos var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 44373563098192L;
      BlockState blockstate = lz.M(ix).getBlockState(var3);
      Intrinsics.checkNotNullExpressionValue(blockstate, b<"f">(98, 2226961195749781850L ^ var1));
      return blockstate;
   }

   private final boolean f(Player param1, long param2, List param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Nuker.txt]
   }

   @Flow
   private final void d(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Nuker.txt]
   }

   private final boolean s(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Nuker.txt]
   }

   private final boolean I(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Nuker.txt]
   }

   private final boolean f(long param1, Player param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Nuker.txt]
   }

   private final void o(BlockPos param1, boolean param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Nuker.txt]
   }

   public final void U(long var1, byte var3) {
      long ix = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;
      long jx = ix ^ 3010315095258L;
      u.n(jx);
   }

   private static final boolean c() {
      long ix = a ^ 19330307824530L;
      long jx = ix ^ 68256042421905L;
      return M.T(jx);
   }

   private static final boolean r() {
      long ix = a ^ 105713875893077L;
      long jx = ix ^ 87573427727958L;
      return M.T(jx);
   }

   private static final boolean S() {
      long ix = a ^ 100000363708207L;
      long jx = ix ^ 129139183970860L;
      return M.T(jx);
   }

   private static final boolean b() {
      long ix = a ^ 95486024108530L;
      long jx = ix ^ 133422010096881L;
      return M.T(jx);
   }

   static {
      long l1 = a ^ 72916464112927L;
      long k6 = l1 ^ 135018614307977L;
      int i2 = (int)((l1 ^ 135018614307977L) >>> 32);
      int j2 = (int)((l1 ^ 135018614307977L) << 32 >>> 48);
      int k2 = (int)(k6 << 48 >>> 48);
      k6 = l1 ^ 72988978603048L;
      int l2 = (int)((l1 ^ 72988978603048L) >>> 32);
      int i3 = (int)((l1 ^ 72988978603048L) << 32 >>> 48);
      int j3 = (int)(k6 << 48 >>> 48);
      long k3 = l1 ^ 102804854216112L;
      long l3 = l1 ^ 43854349845332L;
      k6 = l1 ^ 136666832637144L;
      int i4 = (int)((l1 ^ 136666832637144L) >>> 48);
      int j4 = (int)((l1 ^ 136666832637144L) << 16 >>> 32);
      int k4 = (int)(k6 << 48 >>> 48);
      long l4 = l1 ^ 128208006716663L;
      long i5 = l1 ^ 66441841215887L;
      long j5 = l1 ^ 62477338310629L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[50];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/Nuker/2.txt>";
      int k1 = 6256 /* encrypted table #0, raw/blobs/Nuker/0.txt */;
      char c0 = ' ';
      int k5 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++k5, k5 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((k5 += c0) >= k1) {
                     c = astring;
                     d = new String[50];
                     n = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[19];
                     int jx = 0;
                     String s = "<encrypted string table #3 — raw/blobs/Nuker/3.txt>";
                     int k = 603 /* encrypted table #1, raw/blobs/Nuker/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int l5 = jx++;
                        long i6 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = i6;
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
                           long j6 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[l5] = j6;
                                 if (b0 >= k) {
                                    h = along;
                                    i = new Integer[19];
                                    KProperty[] akproperty = new KProperty[c<"p">(11184, 395101703388015982L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       Nuker.class, b<"f">(19265, 5902345063200448469L ^ l1), b<"f">(23637, 5113710602267085011L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       Nuker.class, b<"f">(26975, 5728319026694716914L ^ l1), b<"f">(17297, 2352205211180881720L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       Nuker.class, b<"f">(19599, 4659946855471503366L ^ l1), b<"f">(18082, 634279472606302766L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       Nuker.class, b<"f">(15732, 6364580431810046443L ^ l1), b<"f">(32618, 6100069332883041231L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       Nuker.class, b<"f">(8298, 177550362291811529L ^ l1), b<"f">(27409, 1656628731748974467L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       Nuker.class, b<"f">(23538, 1292279593671872369L ^ l1), b<"f">(30203, 1619866640072860020L ^ l1), 0
                                    );
                                    akproperty[c<"p">(11767, 6584590437880998703L ^ l1)] = new PropertyReference1Impl(
                                       Nuker.class, b<"f">(7694, 3656064286072703670L ^ l1), b<"f">(6777, 7058567492260695778L ^ l1), 0
                                    );
                                    akproperty[c<"p">(12192, 6517752438741739899L ^ l1)] = new PropertyReference1Impl(
                                       Nuker.class, b<"f">(906, 3655828939373811479L ^ l1), b<"f">(27998, 2707529461288401397L ^ l1), 0
                                    );
                                    akproperty[c<"p">(7918, 1034641813931399225L ^ l1)] = new PropertyReference1Impl(
                                       Nuker.class, b<"f">(32348, 818669428435249915L ^ l1), b<"f">(23910, 3947288532200311263L ^ l1), 0
                                    );
                                    akproperty[c<"p">(21279, 5304289853613888966L ^ l1)] = new PropertyReference1Impl(
                                       Nuker.class, b<"f">(29175, 4884331203365234016L ^ l1), b<"f">(32264, 1091354577221905068L ^ l1), 0
                                    );
                                    akproperty[c<"p">(21003, 1050838628189656282L ^ l1)] = new PropertyReference1Impl(
                                       Nuker.class, b<"f">(20258, 8868739695271271337L ^ l1), b<"f">(1086, 3495390909351334038L ^ l1), 0
                                    );
                                    akproperty[c<"p">(19227, 8330456379630538192L ^ l1)] = new PropertyReference1Impl(
                                       Nuker.class, b<"f">(16093, 696137338317023811L ^ l1), b<"f">(8250, 5209517684568568988L ^ l1), 0
                                    );
                                    O = akproperty;
                                    M = new Nuker(k3);
                                    j = SettingFactory.r(M, b<"f">(23559, 3019946681036130469L ^ l1), true, null, null, c<"p">(11184, 395101703388015982L ^ l1), l4, null);
                                    N = SettingFactory.r(M, b<"f">(13585, 3400265463511687574L ^ l1), true, null, null, c<"p">(11184, 395101703388015982L ^ l1), l4, null);
                                    Q = SettingFactory.r(M, b<"f">(26774, 4798391112083536908L ^ l1), true, null, null, c<"p">(11184, 395101703388015982L ^ l1), l4, null);
                                    Y = SettingFactory.r(M, b<"f">(8435, 8074488978290619491L ^ l1), false, null, null, c<"p">(11184, 395101703388015982L ^ l1), l4, null);
                                    o = SettingFactory.r(M, b<"f">(27431, 6328443224110301067L ^ l1), true, null, null, c<"p">(11184, 395101703388015982L ^ l1), l4, null);
                                    G = SettingFactory.B(
                                       l2,
                                       M,
                                       b<"f">(2845, 2171842445976281015L ^ l1),
                                       new Keybind(0, l3, false, false, c<"p">(12192, 6517752438741739899L ^ l1), null),
                                       (char)i3,
                                       null,
                                       null,
                                       c<"p">(11184, 395101703388015982L ^ l1),
                                       (short)j3,
                                       null
                                    );
                                    C = SettingFactory.r(M, b<"f">(3903, 9209807758990254L ^ l1), false, null, null, c<"p">(11184, 395101703388015982L ^ l1), l4, null);
                                    e = SettingFactory.r(M, b<"f">(15098, 87566709173366377L ^ l1), true, null, null, c<"p">(11184, 395101703388015982L ^ l1), l4, null);
                                    r = SettingFactory.U(M, b<"f">(14039, 2267974226024505942L ^ l1), ConditionMode.BOOLS, Nuker::c, i5);
                                    w = SettingFactory.i(M, b<"f">(8555, 32972807430485473L ^ l1), true, M.M(j5), i2, j2, Nuker::r, (short)k2);
                                    p = SettingFactory.i(M, b<"f">(7514, 1357220576617728478L ^ l1), true, M.M(j5), i2, j2, Nuker::S, (short)k2);
                                    I = SettingFactory.i(M, b<"f">(12553, 3763109145979725224L ^ l1), true, M.M(j5), i2, j2, Nuker::b, (short)k2);
                                    u = new oy((short)i4, j4, (char)k4);
                                    q = new ArrayList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l5] = j6;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00be\u0081\u001d\u00f7\u00bbx\u00ab C{X)\u00f9\u008a\u00d0Q";
                                 k = "\u00be\u0081\u001d\u00f7\u00bbx\u00ab C{X)\u00f9\u008a\u00d0Q".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l5 = jx++;
                           i6 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(k5);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k5 += c0) < k1) {
                     c0 = s1.charAt(k5);
                     continue label54;
                  }

                  s1 = "CE\u00b2\u00ab\n\t\u00ee\u0090\u00ef\u00c4N\u00cf\u0091J\u0097\u00b7\u0018\u00b7\t7\u0003\u0010\u00b1\u00c0uA\u00c3\u0094\u0019\u0088\u001aI\u0003\u00ac\u00db\u00ce\u00c8\u00ab^\f\u00e1i\u0091\u00e6.}\u00d2\u00a8\u00cam\u001d2\u00d1\u00c1CL \u00cd\u00a5\u0006\u00ca\u00ef\u00b5\u00b6q\u00d4T\u0000\u001d=\u0083\u00930)\u00d5\u009e1\u00c1\u00be\u0005\u00ae]\u00f8\u00ff\u00fam\u0004B\u00ac";
                  k1 = "CE\u00b2\u00ab\n\t\u00ee\u0090\u00ef\u00c4N\u00cf\u0091J\u0097\u00b7\u0018\u00b7\t7\u0003\u0010\u00b1\u00c0uA\u00c3\u0094\u0019\u0088\u001aI\u0003\u00ac\u00db\u00ce\u00c8\u00ab^\f\u00e1i\u0091\u00e6.}\u00d2\u00a8\u00cam\u001d2\u00d1\u00c1CL \u00cd\u00a5\u0006\u00ca\u00ef\u00b5\u00b6q\u00d4T\u0000\u001d=\u0083\u00930)\u00d5\u009e1\u00c1\u00be\u0005\u00ae]\u00f8\u00ff\u00fam\u0004B\u00ac"
                     .length();
                  c0 = '8';
                  k5 = -1;
            }

            s2 = s1.substring(++k5, k5 + c0);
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 26141;
      if (d[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/jj", exception);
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
         throw new RuntimeException("su/catlean/jj" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 29774;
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
         Object[] aobject = (Object[])n.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/jj", exception);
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
         throw new RuntimeException("su/catlean/jj" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
