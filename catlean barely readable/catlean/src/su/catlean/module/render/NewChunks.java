package su.catlean.module.render;

import java.awt.Color;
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
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.AfterReceivePacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.event.events.world.BlockStateEvent;
import su.catlean.model.ii;
import su.catlean.module.Module;
import su.catlean.net.su;
import su.catlean.setting.BlockList;
import su.catlean.setting.EntityTypeList;

public final class NewChunks extends Module {
   @NotNull
   public static final NewChunks L;
   static final KProperty[] H;
   @NotNull
   private static final BlockListSetting h;
   @NotNull
   private static final EntityTypeListSetting U;
   @NotNull
   private static final BoolSetting a;
   @NotNull
   private static final IntSetting M;
   @NotNull
   private static final BoolSetting B;
   @NotNull
   private static final ColorSetting s;
   @NotNull
   private static final BoolSetting S;
   @NotNull
   private static final BoolSetting c;
   @NotNull
   private static final BoolSetting w;
   @NotNull
   private static final ArrayList D;
   private static final ExecutorService Q;
   @NotNull
   private static final ii G;
   private static long n;
   private static boolean g;
   private static final long d = xf.a(-221972239991326293L, -387689042042166812L, MethodHandles.lookup().lookupClass()).a(20146912868079L);
   private static final String[] e;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final long[] o;
   private static final Integer[] p;
   private static final Map q;

   private NewChunks(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 140654379643862L;
      super(b<"r">(1737, 4862055438281892673L ^ var1), SubCategories.V(), null, ix, 4, null);
   }

   private final BlockList m(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 21412250084868L;
      return (yt)h.p(this, ix, H[0]);
   }

   private final void E(long var1, yt var3, int var4) {
      long ix = (var1 << 32 | (long)var4 << 32 >>> 32) ^ d;
      long jx = ix ^ 126789185237520L;
      h.E(this, jx, H[0], var3);
   }

   private final EntityTypeList k(char var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 9337863805672L;
      return (z_)U.p(this, jx, H[1]);
   }

   private final void i(int var1, z_ var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var3 << 32 >>> 32) ^ d;
      long jx = ix ^ 66359153562841L;
      U.E(this, jx, H[1], var2);
   }

   private final boolean i(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 136490951066056L;
      return (Boolean)a.p(this, ix, H[2]);
   }

   private final int s(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 58775150488826L;
      return ((Number)M.p(this, ix, H[3])).intValue();
   }

   private final boolean I(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 58217479188130L;
      return (Boolean)B.p(this, ix, H[4]);
   }

   private final Color n(int var1, int var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 49527321652780L;
      return (Color)s.p(this, jx, H[5]);
   }

   private final boolean a(int var1, int var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 78417265129057L;
      return (Boolean)S.p(this, jx, H[c<"i">(23027, 7206130328622733510L ^ ix)]);
   }

   private final boolean A(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 17397248884842L;
      return (Boolean)c.p(this, ix, H[c<"i">(5865, 7970781364368548312L ^ var1)]);
   }

   private final boolean h(int var1, short var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 107935637467921L;
      return (Boolean)w.p(this, jx, H[c<"i">(3471, 3502529717332527567L ^ ix)]);
   }

   @Override
   public void D(int var1, int var2) {
      D.clear();
      n = System.currentTimeMillis();
      g = true;
   }

   @Flow
   public final void C(@NotNull PlayerUpdateEvent var1) {
      long ix = d ^ 16284503447319L;

      try {
         Intrinsics.checkNotNullParameter(var1, "e");
         if (g) {
            Q.submit(NewChunks::S);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1672979570325344129L, ix);
      }
   }

   @Flow
   public final void x(@NotNull BlockStateEvent var1) {
      Intrinsics.checkNotNullParameter(var1, "e");
      Q.submit(NewChunks::C);
   }

   @Flow
   public final void x(@NotNull AfterReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NewChunks.txt]
   }

   private final void H() {
      g = false;
      Q.submit(NewChunks::t);
   }

   private final List s(long param1, ChunkPos param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NewChunks.txt]
   }

   @Flow
   public final void t(@NotNull Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NewChunks.txt]
   }

   private final boolean U(Block var1, long var2) {
      var2 = d ^ var2;
      long ix = var2 ^ 122442244505101L;
      return this.m(ix).W().contains(var1);
   }

   private static final boolean J() {
      long ix = d ^ 133230018990868L;
      long jx = ix ^ 73272014259000L;
      return L.i(jx);
   }

   private static final boolean U() {
      long ix = d ^ 19865132884085L;
      long jx = ix ^ 106993526824755L;
      String sx = xm.a<"m">(6942214337826869007L, ix);

      try {
         boolean flag = L.I(jx);
         if (sx == null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 6941598233001015523L, ix);
      }

      return false;
   }

   private static final void S() {
      L.H();
   }

   private static final void C(BlockStateEvent param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NewChunks.txt]
   }

   private static final void O(ClientboundLevelChunkWithLightPacket param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NewChunks.txt]
   }

   private static final boolean a(int var0, int var1, _d var2) {
      long ix = d ^ 128564509924885L;
      long jx = ix ^ 90932017679121L;
      String s1 = xm.a<"m">(-2434241965466128017L, ix);
      Intrinsics.checkNotNullParameter(var2, b<"r">(32033, 5047236381613348817L ^ ix));
      String sx = s1;

      try {
         double d0;
         int k = (
                  d0 = Math.hypot((double)var0 - var2.T(), (double)var1 - var2.G())
                     - (((Number)lz.B(jx).options.renderDistance().get()).intValue() + 4) * c<"i">(13297, 2549667046386354810L ^ ix)
               )
               == 0.0
            ? 0
            : (d0 < 0.0 ? -1 : 1);
         if (sx == null) {
            return (boolean)k;
         }

         if (k > 0) {
            return (boolean)1;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2434789144212240765L, ix);
      }

      return (boolean)0;
   }

   private static final boolean y(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final void t() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NewChunks.txt]
   }

   static {
      long l1 = d ^ 2222242135500L;
      long i2 = l1 ^ 48748924970257L;
      long j2 = l1 ^ 32074374053382L;
      int k2 = (int)((l1 ^ 96278973444242L) >>> 48);
      long l2 = (l1 ^ 96278973444242L) << 16 >>> 16;
      long i3 = l1 ^ 81265232641631L;
      long j3 = l1 ^ 50280848584090L;
      long k3 = l1 ^ 86520766009991L;
      long l3 = l1 ^ 88291853552371L;
      long i4 = l1 ^ 68553928790544L;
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
      String s1 = "<encrypted string table #1 — raw/blobs/NewChunks/1.txt>";
      int k1 = 4821 /* encrypted table #0, raw/blobs/NewChunks/0.txt */;
      char c0 = '8';
      int j4 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j4, j4 + c0);
         int i5 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (i5) {
               case 0:
                  astring[j1++] = s3;
                  if ((j4 += c0) >= k1) {
                     e = astring;
                     i = new String[38];
                     q = new HashMap(13);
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
                     String sx = "\tBT\u00edS/\u00ae\u0093\u00d0\u00ba\r!N\u00fc\u0016\u00fb\u00a9\u0085{/}\u00d5\u001f\u00ff\u00e0\u00d8\u00e1\u0082\u0017\u00fe\u008f\u00c8}\u00e6?\u001d:e\u001f\u00ed\u00a1\u00f0\u008eV\u0093\u0090\u0003\u0004\u00e3i\u00c7H\u00c33\u00ee\u00f8\u0083\u008c\u0006;\u00d9I\u0015\u00b3\u00f8\u00af\u00c1\u001f\u00cf\u00f9\u00a2\u00b5\b\u00c0W\u0097uO\u00ca\u00d1\u0080\u0019\u0089=\u00e1lB\u008d\u00a7\u00a3jn]\u00e9\u00da\u00f7\u001e\u00feE\u00f6V8\rLD&\u00cb\u0095\u00cd]\u00053\u00f6\u0011\u00ae\u001d\u00b9|\u00e4\u00d7\ryK~\u00dc\u0098\u009c\u009d\u00c2\u00be\u0085\u00fe\"DBN";
                     int k = "\tBT\u00edS/\u00ae\u0093\u00d0\u00ba\r!N\u00fc\u0016\u00fb\u00a9\u0085{/}\u00d5\u001f\u00ff\u00e0\u00d8\u00e1\u0082\u0017\u00fe\u008f\u00c8}\u00e6?\u001d:e\u001f\u00ed\u00a1\u00f0\u008eV\u0093\u0090\u0003\u0004\u00e3i\u00c7H\u00c33\u00ee\u00f8\u0083\u008c\u0006;\u00d9I\u0015\u00b3\u00f8\u00af\u00c1\u001f\u00cf\u00f9\u00a2\u00b5\b\u00c0W\u0097uO\u00ca\u00d1\u0080\u0019\u0089=\u00e1lB\u008d\u00a7\u00a3jn]\u00e9\u00da\u00f7\u001e\u00feE\u00f6V8\rLD&\u00cb\u0095\u00cd]\u00053\u00f6\u0011\u00ae\u001d\u00b9|\u00e4\u00d7\ryK~\u00dc\u0098\u009c\u009d\u00c2\u00be\u0085\u00fe\"DBN"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        i5 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(i5, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i5 = jx++;
                        long k4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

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
                           switch (b2) {
                              case 0:
                                 along1[i5] = l4;
                                 if (b0 >= k) {
                                    o = along;
                                    p = new Integer[19];
                                    KProperty[] akproperty = new KProperty[c<"i">(9564, 8854004671847628546L ^ l1)];
                                    akproperty[0] = new MutablePropertyReference1Impl(
                                       NewChunks.class, b<"r">(28941, 2012034745502758969L ^ l1), b<"r">(31140, 1087177972451176581L ^ l1), 0
                                    );
                                    akproperty[1] = new MutablePropertyReference1Impl(
                                       NewChunks.class, b<"r">(25931, 8488393911303695480L ^ l1), b<"r">(313, 3334061108684326930L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       NewChunks.class, b<"r">(19229, 9220013296169239055L ^ l1), b<"r">(4111, 3366795801766893868L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       NewChunks.class, b<"r">(31317, 2256015769149240171L ^ l1), b<"r">(5105, 3624650197390432966L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       NewChunks.class, b<"r">(29650, 2083208057280723700L ^ l1), b<"r">(369, 4714350029858965578L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       NewChunks.class, b<"r">(13226, 8720044222745852554L ^ l1), b<"r">(5851, 1271587948481421258L ^ l1), 0
                                    );
                                    akproperty[c<"i">(26005, 1604697470901632991L ^ l1)] = new PropertyReference1Impl(
                                       NewChunks.class, b<"r">(21200, 7692617389663575017L ^ l1), b<"r">(4826, 2996178761486048245L ^ l1), 0
                                    );
                                    akproperty[c<"i">(3952, 2814009680332707112L ^ l1)] = new PropertyReference1Impl(
                                       NewChunks.class, b<"r">(22504, 3391772725660540620L ^ l1), b<"r">(9847, 4162402076747018069L ^ l1), 0
                                    );
                                    akproperty[c<"i">(2650, 4038185570449444867L ^ l1)] = new PropertyReference1Impl(
                                       NewChunks.class, b<"r">(29689, 1941664570426948329L ^ l1), b<"r">(24360, 128708927380182549L ^ l1), 0
                                    );
                                    H = akproperty;
                                    L = new NewChunks(j3);
                                    h = SettingFactory.w(
                                       L,
                                       b<"r">(14405, 946782219583697269L ^ l1),
                                       new BlockList(null, i2, 1, null),
                                       null,
                                       null,
                                       c<"i">(16219, 2612598668760966406L ^ l1),
                                       null,
                                       j2
                                    );
                                    U = SettingFactory.X(
                                       L,
                                       b<"r">(3587, 8840197447461570363L ^ l1),
                                       new EntityTypeList(l3, null, 1, null),
                                       null,
                                       (short)k2,
                                       null,
                                       c<"i">(18929, 8930097486582059949L ^ l1),
                                       l2,
                                       null
                                    );
                                    a = SettingFactory.r(L, b<"r">(31348, 4889241242889712472L ^ l1), true, null, null, c<"i">(18929, 8930097486582059949L ^ l1), k3, null);
                                    M = SettingFactory.i(
                                       L,
                                       i3,
                                       b<"r">(25832, 429811636332948941L ^ l1),
                                       c<"i">(14556, 5201904979646636683L ^ l1),
                                       new IntRange(1, c<"i">(22233, 4499965963428301964L ^ l1)),
                                       null,
                                       NewChunks::J,
                                       c<"i">(2650, 4038185570449444867L ^ l1),
                                       null
                                    );
                                    B = SettingFactory.r(L, b<"r">(19672, 7077860095550801386L ^ l1), false, null, null, c<"i">(18929, 8930097486582059949L ^ l1), k3, null);
                                    s = SettingFactory.T(
                                       L,
                                       b<"r">(22232, 8666029053892255730L ^ l1),
                                       new Color(c<"i">(31661, 8529049312580575741L ^ l1), 0, 0, c<"i">(24514, 6257221942503835019L ^ l1)),
                                       i4,
                                       null,
                                       NewChunks::U,
                                       4,
                                       null
                                    );
                                    S = SettingFactory.r(L, b<"r">(26780, 3099999687455269289L ^ l1), false, null, null, c<"i">(18929, 8930097486582059949L ^ l1), k3, null);
                                    c = SettingFactory.r(L, b<"r">(28296, 968248194212063141L ^ l1), true, null, null, c<"i">(18929, 8930097486582059949L ^ l1), k3, null);
                                    w = SettingFactory.r(L, b<"r">(11524, 6987966554021307409L ^ l1), true, null, null, c<"i">(18929, 8930097486582059949L ^ l1), k3, null);
                                    D = new ArrayList();
                                    Q = Executors.newSingleThreadExecutor();
                                    G = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i5] = l4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u00d0\u00d5\u0090W\u00b7\u00f5\u0017\u00b9\u0001\u00c4\u00d5_\u009cz\u0099\u0082";
                                 k = "\u00d0\u00d5\u0090W\u00b7\u00f5\u0017\u00b9\u0001\u00c4\u00d5_\u009cz\u0099\u0082".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i5 = jx++;
                           k4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j4);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j4 += c0) < k1) {
                     c0 = s1.charAt(j4);
                     continue label54;
                  }

                  s1 = "\u00e2\u00db}\u0017\u00bd\u000fn\u00dcu\u00de\u00c9\u00a8\u009ey\u0080\u00a5\u0018\u0086\u00b0!s\u00a5\f\u00b0\u00dfH[\u00ff^\u00e7J~\u00c7\u0018\u0001\u00b6:\u009ev\u0012\u00cb";
                  k1 = "\u00e2\u00db}\u0017\u00bd\u000fn\u00dcu\u00de\u00c9\u00a8\u009ey\u0080\u00a5\u0018\u0086\u00b0!s\u00a5\f\u00b0\u00dfH[\u00ff^\u00e7J~\u00c7\u0018\u0001\u00b6:\u009ev\u0012\u00cb"
                     .length();
                  c0 = 16;
                  j4 = -1;
            }

            s2 = s1.substring(++j4, j4 + c0);
            i5 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 30165;
      if (i[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])j.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/es", exception);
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
         i[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return i[ix];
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
         throw new RuntimeException("su/catlean/es" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 9919;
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
            throw new RuntimeException("su/catlean/es", exception);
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
         throw new RuntimeException("su/catlean/es" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
