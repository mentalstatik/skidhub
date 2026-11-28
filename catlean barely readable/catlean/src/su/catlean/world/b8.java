package su.catlean.world;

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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.TickEvent;
import su.catlean.event.events.network.AfterReceivePacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.world.WorldUpdateEvent;
import su.catlean.model.ii;
import su.catlean.module.combat.AbstractBlockAuraBase;
import su.catlean.net.su;
import su.catlean.setting.BlockList;

public final class b8 extends AbstractBlockAuraBase {
   @NotNull
   public static final b8 C;
   static final KProperty[] R;
   @NotNull
   private static final BoolSetting X;
   @NotNull
   private static final BoolSetting g;
   @NotNull
   private static final IntSetting U;
   @NotNull
   private static final BlockListSetting S;
   @NotNull
   private static final EnumSetting D;
   @NotNull
   private static final BoolSetting L;
   private static boolean Q;
   @NotNull
   private static ii e;
   @NotNull
   private static ii w;
   private static final long c = xf.a(-9207870658053800859L, 8980255691564103835L, MethodHandles.lookup().lookupClass()).a(70747445255268L);
   private static final String[] n;
   private static final String[] J;
   private static final Map P = new HashMap(13);
   private static final long[] Z;
   private static final Integer[] ob;
   private static final Map pb;

   private b8(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 36930534151780L;
      super(c<"l">(30967, 7090044790181797774L ^ var1), SubCategories.l(), f<"c">(13114, 4186120002978381785L ^ var1), i, false);
   }

   private final boolean w(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 43339826622214L;
      return (Boolean)X.p(this, i, R[0]);
   }

   private final boolean b(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 101103315076071L;
      return (Boolean)g.p(this, i, R[1]);
   }

   private final int V(int var1, char var2, short var3) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ c;
      long j = i ^ 22142143251325L;
      return ((Number)U.p(this, j, R[2])).intValue();
   }

   private final BlockList I(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 81829582493474L;
      return (yt)S.p(this, i, R[3]);
   }

   private final void a(int var1, int var2, byte var3, yt var4) {
      long i = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ c;
      long j = i ^ 95722329972528L;
      S.E(this, j, R[3], var4);
   }

   private final we L(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 115056512081972L;
      return (we)D.p(this, i, R[4]);
   }

   private final void r(we var1, long var2) {
      var2 = c ^ var2;
      long i = var2 ^ 44824967269759L;
      D.E(this, i, R[4], var1);
   }

   private final boolean s8(int var1, long var2) {
      long i = ((long)var1 << 32 | var2 << 32 >>> 32) ^ c;
      long j = i ^ 78382073826716L;
      return (Boolean)L.p(this, j, R[5]);
   }

   private final void B(int var1, int var2, boolean var3, short var4) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ c;
      long j = i ^ 64213044140350L;
      L.E(this, j, R[5], var3);
   }

   @Override
   public void D(int param1, int param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/b8.txt]
   }

   @Flow
   private final void B(TickEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/b8.txt]
   }

   @Flow
   private final void Y(WorldUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/b8.txt]
   }

   @Flow(
      priority = 10
   )
   private final void Y(AfterReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/b8.txt]
   }

   @Flow
   private final void C(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/b8.txt]
   }

   private final List H(BlockPos param1, List param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/b8.txt]
   }

   @NotNull
   @Override
   protected List t(long var1) {
      long i = var1 ^ 51186357782065L;
      return this.I(i).W();
   }

   private static final boolean H() {
      long i = c ^ 33528413077824L;
      long j = i ^ 2341750870851L;
      return C.b(j);
   }

   private static final boolean c() {
      long i = c ^ 34543477183189L;
      long j = i ^ 53200956023557L;

      try {
         if (C.L(j) != we.OFF) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 368032176743336732L, i);
      }

      return false;
   }

   static {
      long l1 = c ^ 69623159806679L;
      long i2 = l1 ^ 52376767538598L;
      long j2 = l1 ^ 15610920668821L;
      long k2 = l1 ^ 45130234257009L;
      long l2 = l1 ^ 99988442484428L;
      long i3 = l1 ^ 102984613388820L;
      int j3 = (int)((l1 ^ 91718649525346L) >>> 48);
      long k3 = (l1 ^ 91718649525346L) << 16 >>> 16;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[26];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/b8/1.txt>";
      int k1 = 2971 /* encrypted table #0, raw/blobs/b8/0.txt */;
      char c0 = ' ';
      int l3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l3, l3 + c0);
         int k4 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s4 = c(abyte2).intern();
            switch (k4) {
               case 0:
                  astring[j1++] = s4;
                  if ((l3 += c0) >= k1) {
                     n = astring;
                     J = new String[26];
                     pb = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[11];
                     int j = 0;
                     String s = "1\u00f3H\u009c\u0099\u00feMx\u00eb\u00d3029\u000bLv\u008e\u001f\u0017W\u00de}:`c\u00c2T\u00b9\u00edh\u0003\u008a\u001a\u00a5\u0017\u0006\u0090*\u00c7O\u00ae\u0087\u00aa(\u00a7]\u00f0\u0090Sd\u00cb\u00c0\u0018\u0082\u00fczf\u0013\u00de\u00ca\\xC\u00ae\u00faw\u0007\u0080=dJ\u00e7";
                     int k = "1\u00f3H\u009c\u0099\u00feMx\u00eb\u00d3029\u000bLv\u008e\u001f\u0017W\u00de}:`c\u00c2T\u00b9\u00edh\u0003\u008a\u001a\u00a5\u0017\u0006\u0090*\u00c7O\u00ae\u0087\u00aa(\u00a7]\u00f0\u0090Sd\u00cb\u00c0\u0018\u0082\u00fczf\u0013\u00de\u00ca\\xC\u00ae\u00faw\u0007\u0080=dJ\u00e7"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        k4 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k4 = j++;
                        long i4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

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
                           switch (b2) {
                              case 0:
                                 along1[k4] = j4;
                                 if (b0 >= k) {
                                    Z = along;
                                    ob = new Integer[11];
                                    KProperty[] akproperty = new KProperty[f<"c">(18978, 2156691997587568068L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       b8.class, c<"l">(6018, 889369988002120691L ^ l1), c<"l">(23369, 2543185585712811808L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       b8.class, c<"l">(15633, 3545395351357827436L ^ l1), c<"l">(13646, 3980545945921757477L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       b8.class, c<"l">(30211, 7558066253501325932L ^ l1), c<"l">(5873, 5140326718973313671L ^ l1), 0
                                    );
                                    akproperty[3] = new MutablePropertyReference1Impl(
                                       b8.class, c<"l">(1686, 4924593267429774054L ^ l1), c<"l">(6051, 4517694308845683661L ^ l1), 0
                                    );
                                    akproperty[4] = new MutablePropertyReference1Impl(
                                       b8.class, c<"l">(26725, 8487602863941221391L ^ l1), c<"l">(31294, 867002751789297234L ^ l1), 0
                                    );
                                    akproperty[5] = new MutablePropertyReference1Impl(
                                       b8.class, c<"l">(15285, 8401175162487877589L ^ l1), c<"l">(15255, 7533402187911737317L ^ l1), 0
                                    );
                                    R = akproperty;
                                    C = new b8(i2);
                                    X = SettingFactory.r(C, c<"l">(14297, 7394435361059775402L ^ l1), true, null, null, f<"c">(10001, 3994881792682498288L ^ l1), i3, null);
                                    g = SettingFactory.r(C, c<"l">(13569, 721764592394707317L ^ l1), true, null, null, f<"c">(5087, 3635674844528585777L ^ l1), i3, null);
                                    U = SettingFactory.i(
                                       C,
                                       l2,
                                       c<"l">(20524, 2079449644944442454L ^ l1),
                                       0,
                                       new IntRange(0, f<"c">(22870, 348990894212376250L ^ l1)),
                                       null,
                                       b8::H,
                                       f<"c">(20111, 4901466123917160815L ^ l1),
                                       null
                                    );
                                    fh fh = C;
                                    String s3 = c<"l">(32089, 1339572535942736161L ^ l1);
                                    Block[] ablock = new Block[3];
                                    Block block = Blocks.OBSIDIAN;
                                    Intrinsics.checkNotNullExpressionValue(Blocks.OBSIDIAN, c<"l">(19098, 7328950259485400801L ^ l1));
                                    ablock[0] = block;
                                    block = Blocks.ENDER_CHEST;
                                    Intrinsics.checkNotNullExpressionValue(Blocks.ENDER_CHEST, c<"l">(6828, 1242788690660003521L ^ l1));
                                    ablock[1] = block;
                                    block = Blocks.NETHERITE_BLOCK;
                                    Intrinsics.checkNotNullExpressionValue(Blocks.NETHERITE_BLOCK, c<"l">(6846, 272829949287927519L ^ l1));
                                    ablock[2] = block;
                                    S = SettingFactory.w(
                                       fh,
                                       s3,
                                       new BlockList((short)j3, CollectionsKt.mutableListOf(ablock), k3),
                                       null,
                                       null,
                                       f<"c">(5087, 3635674844528585777L ^ l1),
                                       null,
                                       j2
                                    );
                                    D = SettingFactory.P(C, c<"l">(17007, 4201320051665098266L ^ l1), we.OFF, k2, null, null, f<"c">(5087, 3635674844528585777L ^ l1), null);
                                    L = SettingFactory.r(C, c<"l">(11391, 1178345435195586583L ^ l1), false, null, b8::c, 4, i3, null);
                                    e = new ii();
                                    w = new ii();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k4] = j4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "./\u0088\u001ayi\u00d9w\u0089]\u00c0\u001fqI\u00c4\u00cf";
                                 k = "./\u0088\u001ayi\u00d9w\u0089]\u00c0\u001fqI\u00c4\u00cf".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k4 = j++;
                           i4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l3);
                  break;
               default:
                  astring[j1++] = s4;
                  if ((l3 += c0) < k1) {
                     c0 = s1.charAt(l3);
                     continue label54;
                  }

                  s1 = "\u00ba\u00bc\u00f6\u00d1cg\u00d1\u0092%\u00bb#.\u00bbE>\u0016\u00b0\u00a5\u00e9\u00ef\u00fe\u00f28\u008d\u00deL\u0003\u00d8D\u00c7\u0092\u00bf\u0018LX-k\u0082v\u009f\u00c7\u00c0h\u0086\u0003\u00dbG4\u00c4\u0011\u00fc\u0007X\u00a0Y\u00b6e";
                  k1 = "\u00ba\u00bc\u00f6\u00d1cg\u00d1\u0092%\u00bb#.\u00bbE>\u0016\u00b0\u00a5\u00e9\u00ef\u00fe\u00f28\u008d\u00deL\u0003\u00d8D\u00c7\u0092\u00bf\u0018LX-k\u0082v\u009f\u00c7\u00c0h\u0086\u0003\u00dbG4\u00c4\u0011\u00fc\u0007X\u00a0Y\u00b6e"
                     .length();
                  c0 = ' ';
                  l3 = -1;
            }

            s2 = s1.substring(++l3, l3 + c0);
            k4 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String c(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String c(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 6158;
      if (J[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])P.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               P.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/b8", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = n[i].getBytes("ISO-8859-1");
         J[i] = c(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return J[i];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = c(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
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
         throw new RuntimeException("su/catlean/b8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int f(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 13203;
      if (ob[i] == null) {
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
         long j = Z[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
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
            throw new RuntimeException("su/catlean/b8", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         ob[i] = k;
      }

      return ob[i];
   }

   private static int f(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = f(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/b8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
