package su.catlean.module.player;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.AirItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BrewingStandBlockEntity;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.ii;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class AutoBrew extends Module {
   @NotNull
   public static final AutoBrew s;
   static final KProperty[] L;
   @NotNull
   private static final EnumSetting H;
   @NotNull
   private static final IntSetting W;
   @NotNull
   private static final BoolSetting j;
   @NotNull
   private static final EnumSetting N;
   @NotNull
   private static final BoolSetting S;
   @NotNull
   private static final ii n;
   @NotNull
   private static final Map M;
   @Nullable
   private static BlockPos J;
   private static final long a = xf.a(5602227372945240149L, 1832727829727034283L, MethodHandles.lookup().lookupClass()).a(6610758225249L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private AutoBrew(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 114069815811639L;
      super(b<"p">(27097, 3567703223942784161L ^ var1), SubCategories.K(), null, ix, 4, null);
   }

   private final gz Y(short var1, long var2) {
      long ix = ((long)var1 << 48 | var2 << 16 >>> 16) ^ a;
      long jx = ix ^ 66661595298008L;
      return (gz)H.p(this, jx, L[0]);
   }

   private final int O(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 122085191854637L;
      return ((Number)W.p(this, ix, L[1])).intValue();
   }

   private final boolean a(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 69471463501525L;
      return (Boolean)j.p(this, ix, L[2]);
   }

   private final i d(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 140727719957487L;
      return (i)N.p(this, ix, L[3]);
   }

   private final boolean S(long var1, int var3) {
      long ix = (var1 << 32 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 35893656257832L;
      return (Boolean)S.p(this, jx, L[4]);
   }

   @Flow
   private final void Q(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoBrew.txt]
   }

   private final void f(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoBrew.txt]
   }

   private final boolean r(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoBrew.txt]
   }

   private final boolean g(Potion param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoBrew.txt]
   }

   private final int R(long param1, Potion param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoBrew.txt]
   }

   private final void T(long param1, Item param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoBrew.txt]
   }

   private final boolean T(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 127814901744200L;
      return ((Slot)lz.l(ix).containerMenu.slots.get(4)).getItem().getItem() instanceof AirItem;
   }

   private final int F(Item param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoBrew.txt]
   }

   private static final Unit r(BlockHitResult var0, BlockEntity var1) {
      long ix = a ^ 8043586265912L;
      long jx = ix ^ 119736583431984L;
      long k = ix ^ 7720478376589L;
      lz.j(k).useItemOn(lz.l(jx), InteractionHand.MAIN_HAND, var0);
      J = ((BrewingStandBlockEntity)var1).getBlockPos();
      return Unit.INSTANCE;
   }

   static {
      long l1 = a ^ 84397133965265L;
      long i2 = l1 ^ 26608724084731L;
      long j2 = l1 ^ 118509950490438L;
      long k2 = l1 ^ 119370451041182L;
      long l2 = l1 ^ 135445590661734L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[29];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/AutoBrew/1.txt>";
      int k1 = 3819 /* encrypted table #0, raw/blobs/AutoBrew/0.txt */;
      char c0 = '@';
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
                     d = new String[29];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[12];
                     int jx = 0;
                     String sx = "F\u0085\u0092\u00d3\u001b\u00190\u00df\u00daO}\u0011\u00c2\u00b0\u0098A+\u0092#\u00e4}pq\u008b\u00ce\u0088\u00d0P\u00e8\u00f3\u0092\u00fa\u00c0\u00033K\u00d1\u001d\u00a3Dl\u008e\u00f7\u00eb\u0096\t\u00d5\u0096z\u0001o7\u001eH\u00ba\u00a1PG\u0096\u009e+\u00d2\u00bf\u0090\u00cc\u001a\u00e6\u00db\u009c\u00fd\u00ab\u00eb:\u00a1\u0007\u00eb\u0080%\b\u00cd";
                     int k = "F\u0085\u0092\u00d3\u001b\u00190\u00df\u00daO}\u0011\u00c2\u00b0\u0098A+\u0092#\u00e4}pq\u008b\u00ce\u0088\u00d0P\u00e8\u00f3\u0092\u00fa\u00c0\u00033K\u00d1\u001d\u00a3Dl\u008e\u00f7\u00eb\u0096\t\u00d5\u0096z\u0001o7\u001eH\u00ba\u00a1PG\u0096\u009e+\u00d2\u00bf\u0090\u00cc\u001a\u00e6\u00db\u009c\u00fd\u00ab\u00eb:\u00a1\u0007\u00eb\u0080%\b\u00cd"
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
                                    g = along;
                                    h = new Integer[12];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          AutoBrew.class, b<"p">(28240, 8132964949262666622L ^ l1), b<"p">(8715, 2326322160810706746L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          AutoBrew.class, b<"p">(26880, 7060734771537808428L ^ l1), b<"p">(4875, 8035981404869522989L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          AutoBrew.class, b<"p">(26169, 3130847172869325594L ^ l1), b<"p">(17489, 759883294311752059L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          AutoBrew.class, b<"p">(29361, 3062303135685482370L ^ l1), b<"p">(27090, 5134962146495925476L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(AutoBrew.class, b<"p">(717, 5071473965618980844L ^ l1), b<"p">(16185, 159532675759823389L ^ l1), 0)
                                    };
                                    L = akproperty;
                                    s = new AutoBrew(l2);
                                    H = SettingFactory.P(
                                       s, b<"p">(7558, 3720258438647740600L ^ l1), gz.STRENGTH, i2, null, null, c<"t">(31821, 3553296598477427787L ^ l1), null
                                    );
                                    W = SettingFactory.i(
                                       s,
                                       j2,
                                       b<"p">(14588, 2920870450060189150L ^ l1),
                                       c<"t">(24234, 3610045938793805481L ^ l1),
                                       new IntRange(0, c<"t">(32643, 4469333721724442506L ^ l1)),
                                       null,
                                       null,
                                       c<"t">(10982, 4127386182966805220L ^ l1),
                                       null
                                    );
                                    j = SettingFactory.r(s, b<"p">(13576, 6753391370662432813L ^ l1), true, null, null, c<"t">(8615, 920024211229378982L ^ l1), k2, null);
                                    N = SettingFactory.P(
                                       s,
                                       b<"p">(8256, 6914362449744414063L ^ l1),
                                       su.catlean.model.enums.i.TAKE,
                                       i2,
                                       null,
                                       null,
                                       c<"t">(8615, 920024211229378982L ^ l1),
                                       null
                                    );
                                    S = SettingFactory.r(s, b<"p">(28626, 7147936794574850794L ^ l1), true, null, null, c<"t">(8615, 920024211229378982L ^ l1), k2, null);
                                    n = new ii();
                                    M = new LinkedHashMap();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = k3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "(Q\u00f6\u00a6\u00f2y\u0097\u00b9\u0081Y\u009a\u00e2\u008c9\u0013\u00cf";
                                 k = "(Q\u00f6\u00a6\u00f2y\u0097\u00b9\u0081Y\u009a\u00e2\u008c9\u0013\u00cf".length();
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

                  s1 = "\u0017\u00d6\u0090\u00c9\u00c4v\u00b3\u0081\u0006\u0016\u009dQ\u00bb\u0002\u00e0\\w\u00db^:\u0083\u00d1\u00c6&(#\u001c\u00d9\u00db\u00ae@\u00b9\u0084\u00e8\u0096#.\u009ei\u0015,\u00fe\u00143.6%\u00da]\u001a\u00ef(\u001f\u00d56nH\u000fD'\fY\\wf";
                  k1 = "\u0017\u00d6\u0090\u00c9\u00c4v\u00b3\u0081\u0006\u0016\u009dQ\u00bb\u0002\u00e0\\w\u00db^:\u0083\u00d1\u00c6&(#\u001c\u00d9\u00db\u00ae@\u00b9\u0084\u00e8\u0096#.\u009ei\u0015,\u00fe\u00143.6%\u00da]\u001a\u00ef(\u001f\u00d56nH\u000fD'\fY\\wf"
                     .length();
                  c0 = 24;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 12491;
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
            throw new RuntimeException("su/catlean/aj", exception);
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
         throw new RuntimeException("su/catlean/aj" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 32252;
      if (h[ix] == null) {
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
         long jx = g[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])i.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/aj", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/aj" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
