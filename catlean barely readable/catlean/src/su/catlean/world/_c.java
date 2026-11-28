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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.game.oy;
import su.catlean.module.combat.AbstractBlockAuraBase;
import su.catlean.net.su;

public final class _c extends AbstractBlockAuraBase {
   @NotNull
   public static final _c R;
   static final KProperty[] L;
   @NotNull
   private static final BoolSetting X;
   @NotNull
   private static final IntSetting P;
   @NotNull
   private static final BoolSetting n;
   @NotNull
   private static final oy g;
   @NotNull
   private static final oy e;
   @Nullable
   private static BlockHitResult C;
   @Nullable
   private static BlockPos D;
   private static final long c = xf.a(6016187365857552807L, -7759963918793476837L, MethodHandles.lookup().lookupClass()).a(122378322294583L);
   private static final String[] w;
   private static final String[] J;
   private static final Map Q = new HashMap(13);
   private static final long[] S;
   private static final Integer[] U;
   private static final Map Z;

   private _c(long var1, char var3) {
      long i = (var1 << 16 | (long)var3 << 48 >>> 48) ^ c;
      long j = i ^ 98912866050291L;
      super(c<"s">(26481, 1030899345852881314L ^ i), SubCategories.s(), 0, j, false, f<"r">(23343, 2680926013467736541L ^ i), null);
   }

   private final boolean b(short var1, long var2) {
      long i = ((long)var1 << 48 | var2 << 16 >>> 16) ^ c;
      long j = i ^ 65932169874220L;
      return (Boolean)X.p(this, j, L[0]);
   }

   private final int H(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 112585763553004L;
      return ((Number)P.p(this, i, L[1])).intValue();
   }

   private final boolean I(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 36714304744547L;
      return (Boolean)n.p(this, i, L[2]);
   }

   @Flow
   private final void v(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_c.txt]
   }

   public final boolean L(@NotNull BlockPos var1, long var2) {
      var2 = c ^ var2;
      long i = var2 ^ 53824544839447L;
      long j = var2 ^ 7030475113169L;
      long k = var2 ^ 40821884511734L;
      int l = (int)((var2 ^ 92932875988380L) >>> 32);
      int i1 = (int)((var2 ^ 92932875988380L) << 32 >>> 32);
      xm.a<"m">(-3810876939921193447L, var2);
      Intrinsics.checkNotNullParameter(var1, c<"s">(12881, 2054677343460099208L ^ var2));

      try {
         boolean flag = w4.W.D(var1, this.Y(i), this.N(), k, this.R(j), this.O(l, i1));
         if (xm.a<"m">(-3770596530863899209L, var2) == 0) {
            xm.a<"m">("D8I2Vb", -3749268765749465865L, var2);
         }

         return flag;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -3804166010884203694L, var2);
      }
   }

   @NotNull
   @Override
   protected List t(long var1) {
      return CollectionsKt.listOf(Blocks.OBSIDIAN);
   }

   private static final boolean L() {
      long i = c ^ 15102116307359L;
      int j = (int)((i ^ 125239147477847L) >>> 48);
      long k = (i ^ 125239147477847L) << 16 >>> 16;
      return R.b((short)j, k);
   }

   public static final void Y(BlockHitResult var0) {
      C = var0;
   }

   public static final boolean B(_c var0, int var1, short var2, char var3) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ c;
      long j = i ^ 16359044428223L;
      return var0.I(j);
   }

   static {
      long l1 = c ^ 136198396944589L;
      long i2 = (l1 ^ 57897206276773L) >>> 16;
      int j2 = (int)((l1 ^ 57897206276773L) << 48 >>> 48);
      long k2 = l1 ^ 91685888385819L;
      long l4 = l1 ^ 102169028829164L;
      int l2 = (int)((l1 ^ 102169028829164L) >>> 48);
      int i3 = (int)((l1 ^ 102169028829164L) << 16 >>> 32);
      int j3 = (int)(l4 << 48 >>> 48);
      long k3 = l1 ^ 92612079521731L;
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
      String s1 = "<encrypted string table #1 — raw/blobs/_c/1.txt>";
      int k1 = 1443 /* encrypted table #0, raw/blobs/_c/0.txt */;
      char c0 = '0';
      int l3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l3, l3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = c(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((l3 += c0) >= k1) {
                     w = astring;
                     J = new String[14];
                     Z = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[8];
                     int j = 0;
                     String s = "\u0092\u001cX\u00ef\u0018y\u0010\u00f0\u009e\u00a5;P\u007f{\u00faD-~\u00f5\u0082\u00d6\u00ec\u008c\u00e0\u00bec\u00a1{N\u00ec\u001c\u00e5\u00b35\u00be>@( \u0097s\u0003\u00dc\u008d\u009b\u00b5\u00d6\u000b";
                     int k = "\u0092\u001cX\u00ef\u0018y\u0010\u00f0\u009e\u00a5;P\u007f{\u00faD-~\u00f5\u0082\u00d6\u00ec\u008c\u00e0\u00bec\u00a1{N\u00ec\u001c\u00e5\u00b35\u00be>@( \u0097s\u0003\u00dc\u008d\u009b\u00b5\u00d6\u000b"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int i4 = j++;
                        long j4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = j4;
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
                           long k4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[i4] = k4;
                                 if (b0 >= k) {
                                    S = along;
                                    U = new Integer[8];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(_c.class, c<"s">(8224, 8071112532771454262L ^ l1), c<"s">(1978, 4285993060912175786L ^ l1), 0),
                                       new PropertyReference1Impl(
                                          _c.class, c<"s">(27384, 1537434637448542191L ^ l1), c<"s">(12544, 3503951029894065170L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          _c.class, c<"s">(25701, 1164454077453138294L ^ l1), c<"s">(10895, 3530453706595219344L ^ l1), 0
                                       )
                                    };
                                    L = akproperty;
                                    R = new _c(i2, (char)j2);
                                    X = SettingFactory.r(R, c<"s">(32405, 8493151069557121924L ^ l1), false, null, null, f<"r">(21479, 5803546899359732447L ^ l1), k3, null);
                                    P = SettingFactory.i(
                                       R,
                                       k2,
                                       c<"s">(29090, 2101944721726106807L ^ l1),
                                       f<"r">(8332, 2132799325111378354L ^ l1),
                                       new IntRange(0, f<"r">(1869, 1038316836062938742L ^ l1)),
                                       null,
                                       _c::L,
                                       f<"r">(20411, 5710354319038680710L ^ l1),
                                       null
                                    );
                                    n = SettingFactory.r(R, c<"s">(6622, 1125129048455414983L ^ l1), false, null, null, f<"r">(21479, 5803546899359732447L ^ l1), k3, null);
                                    g = new oy((short)l2, i3, (char)j3);
                                    e = new oy((short)l2, i3, (char)j3);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = k4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "S\u0083\u0081\u007f\u00f7\u00a1\u0004\u0018\u0099\u001b\u0081\u00d5\u00a1\u000f[\u008c";
                                 k = "S\u0083\u0081\u007f\u00f7\u00a1\u0004\u0018\u0099\u001b\u0081\u00d5\u00a1\u000f[\u008c".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i4 = j++;
                           j4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l3 += c0) < k1) {
                     c0 = s1.charAt(l3);
                     continue label54;
                  }

                  s1 = ":\u00ec#\u0003\u001d[r\u0096\u00b9\u00a5\u00f8\u00bfx\u00e4\u0097\u00c7(\u00d7\u00ec\u00adg\u008e\u0019\u00f5\u008er\n3,\u0081\t\u0089\u00ab`?\u00cb\u0090,\u00cd\u0011Ho\u0001\u00c7\u00f8\u00ed7(n\u00f0\b!\u00b6\u00dd\u0083\u00c9\u00ea";
                  k1 = ":\u00ec#\u0003\u001d[r\u0096\u00b9\u00a5\u00f8\u00bfx\u00e4\u0097\u00c7(\u00d7\u00ec\u00adg\u008e\u0019\u00f5\u008er\n3,\u0081\t\u0089\u00ab`?\u00cb\u0090,\u00cd\u0011Ho\u0001\u00c7\u00f8\u00ed7(n\u00f0\b!\u00b6\u00dd\u0083\u00c9\u00ea"
                     .length();
                  c0 = 16;
                  l3 = -1;
            }

            s2 = s1.substring(++l3, l3 + c0);
            b1 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 31922;
      if (J[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])Q.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               Q.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_c", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = w[i].getBytes("ISO-8859-1");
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
         throw new RuntimeException("su/catlean/_c" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int f(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 8351;
      if (U[i] == null) {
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
         long j = S[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])Z.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               Z.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_c", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         U[i] = k;
      }

      return U[i];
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
         throw new RuntimeException("su/catlean/_c" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
