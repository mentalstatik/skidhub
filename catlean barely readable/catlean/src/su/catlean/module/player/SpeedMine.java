package su.catlean.module.player;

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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.CalcBlockBreakingDeltaEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;

public final class SpeedMine extends Module {
   @NotNull
   public static final SpeedMine I;
   @NotNull
   private static final BoolSetting i;
   @NotNull
   private static final BoolSetting n;
   @NotNull
   private static final BoolSetting B;
   @NotNull
   private static final BoolSetting J;
   private static int h;
   private static boolean w;
   private static long L;
   @NotNull
   private static final List Q;
   private static final long a = xf.a(-4104867191594272384L, -7968161158006023404L, MethodHandles.lookup().lookupClass()).a(27236259176751L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] j;
   private static final Map o;

   private SpeedMine(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 111236560852257L;
      super(b<"r">(10185, 8920374339821595619L ^ var1), SubCategories.J(), null, ix, 4, null);
   }

   private final boolean i(int var1, int var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 76824057906657L;
      return (Boolean)i.p(this, jx, v[0]);
   }

   private final boolean y(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 81835586778757L;
      return (Boolean)n.p(this, ix, v[1]);
   }

   private final boolean h(byte var1, int var2, int var3) {
      long ix = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ a;
      long jx = ix ^ 83938148912947L;
      return (Boolean)B.p(this, jx, v[2]);
   }

   private final boolean A(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 58161154426066L;
      return (Boolean)J.p(this, ix, v[3]);
   }

   @Flow
   public final void P(@NotNull PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine.txt]
   }

   @Flow
   public final void f(@NotNull CalcBlockBreakingDeltaEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine.txt]
   }

   private final float h(BlockState param1, long param2, ItemStack param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine.txt]
   }

   private final int n(BlockPos param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SpeedMine.txt]
   }

   private static final boolean m() {
      long ix = a ^ 81216142198437L;
      long i1 = ix ^ 83218696164000L;
      int jx = (int)((ix ^ 83218696164000L) >>> 32);
      int k = (int)((ix ^ 83218696164000L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      boolean flag = xm.a<"m">(7195786531146708646L, ix);

      try {
         boolean flag1 = I.i(jx, k, (short)l);
         if (!flag) {
            return flag1;
         }

         if (!flag1) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7144427792584530006L, ix);
      }

      return false;
   }

   static {
      long l1 = a ^ 91473006250234L;
      long i2 = l1 ^ 1926845924066L;
      long j2 = l1 ^ 112467241959003L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[22];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/SpeedMine/1.txt>";
      int k1 = 2865 /* encrypted table #0, raw/blobs/SpeedMine/0.txt */;
      char c0 = ' ';
      int k2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int j3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (j3) {
               case 0:
                  astring[j1++] = s3;
                  if ((k2 += c0) >= k1) {
                     c = astring;
                     d = new String[22];
                     o = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int jx = 0;
                     String s = "\u00f5o\u00ee\u009eB\u00b09qSp\u000eAr\u009a\u00f5\u00fe\u00b9\u00f2\u0095\u009anRp\u001d";
                     int k = "\u00f5o\u00ee\u009eB\u00b09qSp\u000eAr\u009a\u00f5\u00fe\u00b9\u00f2\u0095\u009anRp\u001d".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        j3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        j3 = jx++;
                        long l2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = l2;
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
                           long i3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[j3] = i3;
                                 if (b0 >= k) {
                                    g = along;
                                    j = new Integer[5];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          SpeedMine.class, b<"r">(25945, 5397281162972656450L ^ l1), b<"r">(8896, 8028277228955645151L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          SpeedMine.class, b<"r">(16132, 3034971827093711115L ^ l1), b<"r">(28814, 1571123292325832340L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          SpeedMine.class, b<"r">(28000, 7683235004569058151L ^ l1), b<"r">(31435, 2127297183728626889L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(SpeedMine.class, b<"r">(3945, 2636340062829320564L ^ l1), b<"r">(8388, 8727496379550742221L ^ l1), 0)
                                    };
                                    v = akproperty;
                                    I = new SpeedMine(j2);
                                    i = SettingFactory.r(I, b<"r">(1441, 2363077184540349345L ^ l1), false, null, null, c<"g">(29254, 7322570252927293704L ^ l1), i2, null);
                                    n = SettingFactory.r(I, b<"r">(22032, 2432673158964461587L ^ l1), true, null, SpeedMine::m, 4, i2, null);
                                    B = SettingFactory.r(I, b<"r">(8724, 3544903864016778256L ^ l1), true, null, null, c<"g">(19025, 1455327568383238430L ^ l1), i2, null);
                                    J = SettingFactory.r(I, b<"r">(12075, 4239849116631710005L ^ l1), true, null, null, c<"g">(19025, 1455327568383238430L ^ l1), i2, null);
                                    Q = new ArrayList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j3] = i3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00d6\u00c5\u00a1\u0089C\u0003\u00e7\u00dcqQ\u00f1a|3A\u00d7";
                                 k = "\u00d6\u00c5\u00a1\u0089C\u0003\u00e7\u00dcqQ\u00f1a|3A\u00d7".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j3 = jx++;
                           l2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k2 += c0) < k1) {
                     c0 = s1.charAt(k2);
                     continue label54;
                  }

                  s1 = "\n\u00cbCY\u00e7\u00a6\u0015nK\u00fdP\u00e7\u001ft\u00e8\u00f1\u00f0j\u0085\u00a7\u0083|\u00d4A\u00d4\u00fa\u0004ZR\u00a8\u0097\u00f2\u0010f\u00afO|u\u0083Ii\u00d2\u00c2T\u0093\u00a3\u0002\u00edm";
                  k1 = "\n\u00cbCY\u00e7\u00a6\u0015nK\u00fdP\u00e7\u001ft\u00e8\u00f1\u00f0j\u0085\u00a7\u0083|\u00d4A\u00d4\u00fa\u0004ZR\u00a8\u0097\u00f2\u0010f\u00afO|u\u0083Ii\u00d2\u00c2T\u0093\u00a3\u0002\u00edm"
                     .length();
                  c0 = ' ';
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            j3 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 31375;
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
            throw new RuntimeException("su/catlean/j7", exception);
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
         throw new RuntimeException("su/catlean/j7" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 18383;
      if (j[ix] == null) {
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
         Object[] aobject = (Object[])o.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               o.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/j7", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         j[ix] = k;
      }

      return j[ix];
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
         throw new RuntimeException("su/catlean/j7" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
