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
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.module.combat.AbstractBlockAuraBase;
import su.catlean.net.su;
import su.catlean.setting.BlockList;

public class _w extends AbstractBlockAuraBase {
   static final KProperty[] U;
   @NotNull
   private final BlockListSetting X;
   @NotNull
   private final BoolSetting L;
   private static String[] e;
   private static final long c = xf.a(1991346778970717475L, 3645331185267013434L, MethodHandles.lookup().lookupClass()).a(224071661821277L);
   private static final String[] n;
   private static final String[] w;
   private static final Map C = new HashMap(13);
   private static final long[] J;
   private static final Integer[] Q;
   private static final Map R;

   public _w(@NotNull String var1, @NotNull SubCategory var2, long var3) {
      var3 = c ^ var3;
      long i = var3 ^ 29489709090831L;
      long j = var3 ^ 13874169046008L;
      long k = var3 ^ 80579249792142L;
      int l = (int)((var3 ^ 78659126113016L) >>> 48);
      long i1 = (var3 ^ 78659126113016L) << 16 >>> 16;
      Intrinsics.checkNotNullParameter(var1, c<"c">(27393, 4473267638062737591L ^ var3));
      Intrinsics.checkNotNullParameter(var2, c<"c">(31237, 7763498075468265919L ^ var3));
      super(var1, var2, f<"c">(28775, 18414947089201248L ^ var3), j, true);
      fh fh = this;
      String s = c<"c">(31724, 615424497491114068L ^ var3);
      Block[] ablock = new Block[1];
      Block block = Blocks.OBSIDIAN;
      Intrinsics.checkNotNullExpressionValue(Blocks.OBSIDIAN, c<"c">(20640, 4895008374354236183L ^ var3));
      ablock[0] = block;
      this.X = SettingFactory.w(fh, s, new BlockList((short)l, CollectionsKt.mutableListOf(ablock), i1), null, null, f<"c">(27811, 1367706568633590949L ^ var3), null, i);
      this.L = SettingFactory.r(this, c<"c">(6229, 8607513874439183334L ^ var3), true, null, null, f<"c">(1431, 4644805113359781266L ^ var3), k, null);
   }

   private final BlockList I(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 30332509838062L;
      return (yt)this.X.p(this, i, U[0]);
   }

   private final void p(long var1, yt var3) {
      var1 = c ^ var1;
      long i = var1 ^ 101503600036485L;
      this.X.E(this, i, U[0], var3);
   }

   public final boolean c(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 90165325292157L;
      return (Boolean)this.L.p(this, i, U[1]);
   }

   public final void e(long param1, @Nullable Player param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_w.txt]
   }

   @Override
   protected boolean I(@NotNull Entity var1, long var2) {
      long i = var2 ^ 20624177261436L;
      long j = var2 ^ 77027994495033L;
      long k = var2 ^ 69025744170581L;
      int l = xm.a<"m">(-6968213425273938068L, var2);
      Intrinsics.checkNotNullParameter(var1, c<"c">(20546, 1699783606835300109L ^ var2));
      boolean flag = (boolean)l;

      try {
         float f;
         l = (
                  f = qh.A(qh.C, this.h(var1, k), (Player)lz.l(j), 0, i, false, null, null, f<"c">(19067, 8874024415398467208L ^ var2), null)
                     + 4.0F
                     - (lz.l(j).getHealth() + lz.l(j).getAbsorptionAmount())
               )
               == 0.0F
            ? 0
            : (f < 0.0F ? -1 : 1);
         if (!flag) {
            return (boolean)l;
         }

         if (l < 0) {
            return (boolean)1;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -6967484660614774280L, var2);
      }

      return (boolean)0;
   }

   private final List P(BlockPos param1, Set param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_w.txt]
   }

   @NotNull
   @Override
   protected List t(long var1) {
      long i = var1 ^ 78481022687604L;
      return this.I(i).W();
   }

   static {
      long l1 = c ^ 103045617456224L;
      xm.a<"m">(null, -7977957972587595947L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[14];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/_w/1.txt>";
      int k1 = 1542 /* encrypted table #0, raw/blobs/_w/0.txt */;
      char c0 = ' ';
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = c(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     n = astring;
                     w = new String[14];
                     R = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[6];
                     int j = 0;
                     String s = "\u00d5\u00b3m3D\u001b\u00e8?i\u0010\u00ee`\u00a5\u008c?&&\u0081O\u0099\u00daD\u009c\u00cey\u0010t\u0096\u00cb\u00b0\u0013-";
                     int k = "\u00d5\u00b3m3D\u001b\u00e8?i\u0010\u00ee`\u00a5\u008c?&&\u0081O\u0099\u00daD\u009c\u00cey\u0010t\u0096\u00cb\u00b0\u0013-"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = j++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j2;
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
                           long k2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= k) {
                                    J = along;
                                    Q = new Integer[6];
                                    KProperty[] akproperty = new KProperty[]{
                                       new MutablePropertyReference1Impl(
                                          _w.class, c<"c">(8699, 488867653922109677L ^ l1), c<"c">(23868, 5540418909050717217L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(_w.class, c<"c">(14935, 8541192716368487234L ^ l1), c<"c">(1231, 765389456326794709L ^ l1), 0)
                                    };
                                    U = akproperty;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00af\u001f\u00c1\rg\u00c9\u00e86s\u0013\u001d=\u00d5\u00fb\u00e5\u007f";
                                 k = "\u00af\u001f\u00c1\rg\u00c9\u00e86s\u0013\u001d=\u00d5\u00fb\u00e5\u007f".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = j++;
                           j2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u00f6\u001ca\u001eV\u00fcfSF\u001a\u0011\u00a6\u00a6\u00ce\u00fa\u00cf 'o\u00aa\u00d3\u00deoJ\u00c7\u00dck\u00d7\u00bc\u00b2\u00f2\u00c0,%>Q$\u00e7\u0090{?\u00b8g\u0012\u00e2UF\u0086*";
                  k1 = "\u00f6\u001ca\u001eV\u00fcfSF\u001a\u0011\u00a6\u00a6\u00ce\u00fa\u00cf 'o\u00aa\u00d3\u00deoJ\u00c7\u00dck\u00d7\u00bc\u00b2\u00f2\u00c0,%>Q$\u00e7\u0090{?\u00b8g\u0012\u00e2UF\u0086*"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void c(String[] var0) {
      e = var0;
   }

   public static String[] V() {
      return e;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 2391;
      if (w[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])C.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               C.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_w", exception);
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
         w[i] = c(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return w[i];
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
         throw new RuntimeException("su/catlean/_w" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int f(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 17131;
      if (Q[i] == null) {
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
         long j = J[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])R.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               R.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_w", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         Q[i] = k;
      }

      return Q[i];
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
         throw new RuntimeException("su/catlean/_w" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
