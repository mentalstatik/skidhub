package su.catlean.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.net.su;

public final class t5 {
   @NotNull
   public static final t5 U;
   @NotNull
   private static final Map I;
   @NotNull
   private static final Map y;
   private static boolean k;
   private static final long a = xf.a(71089872719974780L, -1721731139480960815L, MethodHandles.lookup().lookupClass()).a(214407500251989L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final long h;

   private t5() {
   }

   @Flow(
      priority = 10
   )
   private final void U(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t5.txt]
   }

   @Flow(
      priority = 10
   )
   private final void U(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t5.txt]
   }

   public final int E(long var1, @NotNull Player var3) {
      var1 = a ^ var1;
      long i = var1 ^ 98634092198415L;
      Intrinsics.checkNotNullParameter(var3, a<"q">(5339, 9154507530543673131L ^ var1));
      String s = var3.getName().getString();
      Intrinsics.checkNotNullExpressionValue(s, a<"q">(5189, 7430627057447186366L ^ var1));
      return this.T(i, s);
   }

   public final int T(long param1, @NotNull String param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t5.txt]
   }

   @Nullable
   public final Player C(float var1, @NotNull oc var2, boolean var3, boolean var4, long var5) {
      var5 = a ^ var5;
      long j1 = var5 ^ 119846078107380L;
      int i = (int)((var5 ^ 119846078107380L) >>> 48);
      int j = (int)((var5 ^ 119846078107380L) << 16 >>> 32);
      int kx = (int)(j1 << 48 >>> 48);
      long l = var5 ^ 93843560402223L;
      long i1 = var5 ^ 39741752513536L;

      try {
         Intrinsics.checkNotNullParameter(var2, a<"q">(6282, 5078173312067902880L ^ var5));
         switch (nx.a[var2.ordinal()]) {
            case 1:
               return this.W(var1, var3, (char)i, j, var4, (char)kx);
            case 2:
               return this.T(var1, var3, i1, var4);
            case 3:
               return this.G(var1, l, var3, var4);
            default:
               throw new NoWhenBranchMatchedException();
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -6305683439223202108L, var5);
      }
   }

   public static Player R(t5 var0, float var1, oc var2, boolean var3, boolean var4, int var5, long var6, Object var8) {
      var6 = a ^ var6;
      long i = var6 ^ 31410324936492L;
      boolean flag = xm.a<"m">(6940784834771390153L, var6);

      int j;
      label37: {
         label36: {
            try {
               j = var5 & 4;
               if (!flag) {
                  break label37;
               }

               if (j == 0) {
                  break label36;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception1) {
               throw xm.a<"m">(nowhenbranchmatchedexception1, 6922299757901665961L, var6);
            }

            var3 = false;
         }

         j = var5 & b<"t">(20431, 7767902096310702993L ^ var6);
      }

      label27: {
         try {
            if (!flag) {
               break label27;
            }

            if (j == 0) {
               return var0.C(var1, var2, var3, (boolean)var4, i);
            }
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
            throw xm.a<"m">(nowhenbranchmatchedexception, 6922299757901665961L, var6);
         }

         j = 0;
      }

      var4 = j;
      return var0.C(var1, var2, var3, (boolean)var4, i);
   }

   private final List E(float param1, boolean param2, boolean param3, long param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t5.txt]
   }

   static List z(t5 var0, float var1, boolean var2, boolean var3, int var4, long var5, Object var7) {
      var5 = a ^ var5;
      long i = var5 ^ 11887269067959L;
      boolean flag = xm.a<"m">(7536982819668592131L, var5);

      int j;
      label37: {
         label36: {
            try {
               j = var4 & 2;
               if (!flag) {
                  break label37;
               }

               if (j == 0) {
                  break label36;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception1) {
               throw xm.a<"m">(nowhenbranchmatchedexception1, 7555580081887141475L, var5);
            }

            var2 = false;
         }

         j = var4 & 4;
      }

      label27: {
         try {
            if (!flag) {
               break label27;
            }

            if (j == 0) {
               return var0.E(var1, var2, (boolean)var3, i);
            }
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
            throw xm.a<"m">(nowhenbranchmatchedexception, 7555580081887141475L, var5);
         }

         j = 0;
      }

      var3 = j;
      return var0.E(var1, var2, (boolean)var3, i);
   }

   @Nullable
   public final Player G(float param1, long param2, boolean param4, boolean param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t5.txt]
   }

   public static Player S(long var0, t5 var2, float var3, boolean var4, boolean var5, int var6, Object var7) {
      var0 = a ^ var0;
      long i = var0 ^ 48759137981441L;
      boolean flag = xm.a<"m">(-1090126137939910140L, var0);

      int j;
      label37: {
         label36: {
            try {
               j = var6 & 2;
               if (flag) {
                  break label37;
               }

               if (j == 0) {
                  break label36;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception1) {
               throw xm.a<"m">(nowhenbranchmatchedexception1, -1057273531642558486L, var0);
            }

            var4 = false;
         }

         j = var6 & 4;
      }

      label27: {
         try {
            if (flag) {
               break label27;
            }

            if (j == 0) {
               return var2.G(var3, i, var4, (boolean)var5);
            }
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
            throw xm.a<"m">(nowhenbranchmatchedexception, -1057273531642558486L, var0);
         }

         j = 0;
      }

      var5 = j;
      return var2.G(var3, i, var4, (boolean)var5);
   }

   @Nullable
   public final Player T(float param1, boolean param2, long param3, boolean param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t5.txt]
   }

   public static Player o(t5 var0, char var1, float var2, int var3, boolean var4, int var5, boolean var6, int var7, Object var8) {
      long i = ((long)var1 << 48 | (long)var3 << 32 >>> 16 | (long)var5 << 48 >>> 48) ^ a;
      long j = i ^ 107258646065193L;
      boolean flag = xm.a<"m">(5609273625178840835L, i);

      int kx;
      label37: {
         label36: {
            try {
               kx = var7 & 2;
               if (flag) {
                  break label37;
               }

               if (kx == 0) {
                  break label36;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception1) {
               throw xm.a<"m">(nowhenbranchmatchedexception1, 5500289300723170029L, i);
            }

            var4 = false;
         }

         kx = var7 & 4;
      }

      label27: {
         try {
            if (flag) {
               break label27;
            }

            if (kx == 0) {
               return var0.T(var2, var4, j, (boolean)var6);
            }
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
            throw xm.a<"m">(nowhenbranchmatchedexception, 5500289300723170029L, i);
         }

         kx = 0;
      }

      var6 = kx;
      return var0.T(var2, var4, j, (boolean)var6);
   }

   @Nullable
   public final Player W(float param1, boolean param2, char param3, int param4, boolean param5, char param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t5.txt]
   }

   public static Player a(t5 var0, float var1, boolean var2, boolean var3, int var4, long var5, Object var7) {
      var5 = a ^ var5;
      long i1 = var5 ^ 87703922653909L;
      int i = (int)((var5 ^ 87703922653909L) >>> 48);
      int j = (int)((var5 ^ 87703922653909L) << 16 >>> 32);
      int kx = (int)(i1 << 48 >>> 48);
      boolean flag = xm.a<"m">(-2463396190377799925L, var5);

      int l;
      label37: {
         label36: {
            try {
               l = var4 & 2;
               if (flag) {
                  break label37;
               }

               if (l == 0) {
                  break label36;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception1) {
               throw xm.a<"m">(nowhenbranchmatchedexception1, -2568013405734049051L, var5);
            }

            var2 = false;
         }

         l = var4 & 4;
      }

      label27: {
         try {
            if (flag) {
               break label27;
            }

            if (l == 0) {
               return var0.W(var1, var2, (char)i, j, (boolean)var3, (char)kx);
            }
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
            throw xm.a<"m">(nowhenbranchmatchedexception, -2568013405734049051L, var5);
         }

         l = 0;
      }

      var3 = l;
      return var0.W(var1, var2, (char)i, j, (boolean)var3, (char)kx);
   }

   @Nullable
   public final Player r(long param1, float param3, float param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t5.txt]
   }

   @Nullable
   public final Player b(float var1, long var2, @NotNull oc var4, @NotNull Function1 var5) {
      var2 = a ^ var2;
      long i = var2 ^ 105791188128479L;
      long j = var2 ^ 127138476822934L;
      long kx = var2 ^ 138891396272576L;

      try {
         Intrinsics.checkNotNullParameter(var4, a<"q">(24974, 1262340869655797972L ^ var2));
         Intrinsics.checkNotNullParameter(var5, a<"q">(32241, 4091439065470647469L ^ var2));
         switch (nx.a[var4.ordinal()]) {
            case 1:
               return this.O(var1, var5, i);
            case 2:
               return this.s(var1, var5, j);
            case 3:
               return this.w(kx, var1, var5);
            default:
               throw new NoWhenBranchMatchedException();
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -1438725035099170127L, var2);
      }
   }

   @Nullable
   public final Player w(long param1, float param3, @NotNull Function1 param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t5.txt]
   }

   @Nullable
   public final Player s(float param1, @NotNull Function1 param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t5.txt]
   }

   @Nullable
   public final Player O(float param1, @NotNull Function1 param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t5.txt]
   }

   private final float i(int var1, char var2, LivingEntity var3, short var4) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      long j = i ^ 99450274345449L;
      return Math.abs(
         (float)Mth.wrapDegrees(Math.toDegrees(Math.atan2(var3.getZ() - lz.l(j).getZ(), var3.getX() - lz.l(j).getX())) - 90.0)
            - Mth.wrapDegrees(lz.l(j).getYRot())
      );
   }

   static {
      long j2 = a ^ 104089650389393L;
      xm.a<"m">(true, -4674509152238534965L, j2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k1 = 1; k1 < 8; k1++) {
         abyte4[k1] = (byte)(j2 << k1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[10];
      int l1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/t5/1.txt>";
      int i2 = 1002 /* encrypted table #0, raw/blobs/t5/0.txt */;
      char c0 = 24;
      int k2 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int k3 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte3).intern();
            switch (k3) {
               case 0:
                  astring[l1++] = s3;
                  if ((k2 += c0) >= i2) {
                     b = astring;
                     c = new String[10];
                     g = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int kx = 1; kx < 8; kx++) {
                        abyte4[kx] = (byte)(j2 << kx * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int l = 0;
                     String s = "0\u000f\u00f0\u008b\u00ab\u00ee\u009f\u00b2\u00bd\u0006\u00cdn\u00c8$\u00d1\u00b2";
                     int i1 = "0\u000f\u00f0\u008b\u00ab\u00ee\u009f\u00b2\u00bd\u0006\u00cdn\u00c8$\u00d1\u00b2".length();
                     byte b0 = 0;

                     label46:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = l++;
                        long l2 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long j1 = l2;
                           byte[] abyte2 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(j1 >>> 56),
                                 (byte)(j1 >>> 48),
                                 (byte)(j1 >>> 40),
                                 (byte)(j1 >>> 32),
                                 (byte)(j1 >>> 24),
                                 (byte)(j1 >>> 16),
                                 (byte)(j1 >>> 8),
                                 (byte)j1
                              }
                           );
                           long j3 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along1[k3] = j3;
                                 if (b0 >= i1) {
                                    e = along;
                                    f = new Integer[4];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int i = 1; i < 8; i++) {
                                       abyte4[i] = (byte)(j2 << i * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long j = -2067049152352211743L;
                                    byte[] abyte = cipher.doFinal(
                                       new byte[]{
                                          (byte)(j >>> 56),
                                          (byte)(j >>> 48),
                                          (byte)(j >>> 40),
                                          (byte)(j >>> 32),
                                          (byte)(j >>> 24),
                                          (byte)(j >>> 16),
                                          (byte)(j >>> 8),
                                          (byte)j
                                       }
                                    );
                                    long i3 = (abyte[0] & 255L) << 56
                                       | (abyte[1] & 255L) << 48
                                       | (abyte[2] & 255L) << 40
                                       | (abyte[3] & 255L) << 32
                                       | (abyte[4] & 255L) << 24
                                       | (abyte[5] & 255L) << 16
                                       | (abyte[6] & 255L) << 8
                                       | abyte[7] & 255L;
                                    byte b2 = -1;
                                    h = i3;
                                    U = new t5();
                                    I = new LinkedHashMap();
                                    y = new LinkedHashMap();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < i1) {
                                    continue label46;
                                 }

                                 s = "\u0084a\u008fW)\u0018\u00b9q>\u00cf\u00cb\u0080F|48";
                                 i1 = "\u0084a\u008fW)\u0018\u00b9q>\u00cf\u00cb\u0080F|48".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte1 = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = l++;
                           l2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           b3 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[l1++] = s3;
                  if ((k2 += c0) < i2) {
                     c0 = s1.charAt(k2);
                     continue label64;
                  }

                  s1 = "\u0017\u001cs\u0015(\u0015+ K \u00b1\u00c2\u00a0<la\u0010\u0095\u00ff\u00b3\u001ab\u0081\u0088(*\u0081\u00b1\u00db9u\u009d>";
                  i2 = "\u0017\u001cs\u0015(\u0015+ K \u00b1\u00c2\u00a0<la\u0010\u0095\u00ff\u00b3\u001ab\u0081\u0088(*\u0081\u00b1\u00db9u\u009d>".length();
                  c0 = 16;
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            k3 = 0;
         }
      }
   }

   public static void E(boolean var0) {
      k = var0;
   }

   public static boolean U() {
      return k;
   }

   public static boolean L() {
      boolean flag = U();

      try {
         return !flag;
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw a(nowhenbranchmatchedexception);
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 11304;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/t5", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         c[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/t5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 15665;
      if (f[i] == null) {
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
         long j = e[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])g.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/t5", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = kx;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int kx = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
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
         throw new RuntimeException("su/catlean/t5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
