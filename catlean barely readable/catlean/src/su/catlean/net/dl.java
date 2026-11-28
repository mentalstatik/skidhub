package su.catlean.net;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.model.ii;

public final class dl {
   @NotNull
   private final BlockPos B;
   private float b;
   private float u;
   @NotNull
   private final ArrayDeque L;
   private int m;
   @NotNull
   private final ii d;
   private static Module[] W;
   private static final long a = xf.a(-1817823380955094117L, -21798313163241342L, MethodHandles.lookup().lookupClass()).a(106303448976138L);
   private static final String[] c;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   public dl(@NotNull BlockPos var1, @Nullable Direction var2, long var3) {
      var3 = a ^ var3;
      long ix = var3 ^ 72847923363062L;
      Intrinsics.checkNotNullParameter(var1, a<"e">(23722, 450003658496161817L ^ var3));
      super();
      this.B = var1;
      this.L = new ArrayDeque();
      this.d = new ii();
      this.R(ix, var2);
   }

   @NotNull
   public final BlockPos n() {
      return this.B;
   }

   public final float H() {
      return this.b;
   }

   public final float Q() {
      return this.u;
   }

   public final int J() {
      return this.m;
   }

   public final void J(int var1) {
      this.m = var1;
   }

   public final void R(long param1, @Nullable Direction param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dl.txt]
   }

   public final boolean r(int param1, boolean param2, int param3, short param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dl.txt]
   }

   public static boolean a(dl var0, boolean var1, long var2, int var4, Object var5) {
      var2 = a ^ var2;
      long i1 = var2 ^ 45744718608844L;
      int ix = (int)((var2 ^ 45744718608844L) >>> 32);
      int j = (int)((var2 ^ 45744718608844L) << 32 >>> 48);
      int k = (int)(i1 << 48 >>> 48);
      Module[] a_7 = xm.a<"m">(576383104354450184L, var2);

      try {
         int l = var4 & 1;
         if (a_7 != null) {
            return (boolean)l;
         }

         if (l == 0) {
            return var0.r(ix, var1, j, (short)k);
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 543769138323035983L, var2);
      }

      var1 = false;
      return var0.r(ix, var1, j, (short)k);
   }

   public final boolean c(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dl.txt]
   }

   private final void W(int param1, int param2, Direction param3, long param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dl.txt]
   }

   public final void q(long param1, @NotNull lk param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dl.txt]
   }

   public final void f(long var1) {
      var1 = a ^ var1;
      long i1 = var1 ^ 63026572296536L;
      int ix = (int)((var1 ^ 63026572296536L) >>> 32);
      int j = (int)((var1 ^ 63026572296536L) << 32 >>> 48);
      int k = (int)(i1 << 48 >>> 48);
      Module[] a_71 = xm.a<"m">(678314005538043294L, var1);
      this.L.clear();
      Module[] a_7 = a_71;

      label26: {
         label25: {
            try {
               float fx;
               l = (fx = this.b - 0.0F) == 0.0F ? 0 : (fx < 0.0F ? -1 : 1);
               if (a_7 != null) {
                  break label26;
               }

               if (!l) {
                  break label25;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
               throw xm.a<"m">(nowhenbranchmatchedexception, 656884228969044441L, var1);
            }

            l = 0;
            break label26;
         }

         l = 1;
      }

      if (!l) {
         Packet packet = (Packet)(new ServerboundPlayerActionPacket(Action.ABORT_DESTROY_BLOCK, this.B, Direction.DOWN));
         lh.r(ix, packet, j, k);
      }
   }

   private static final Packet b(dl var0, Direction var1, int var2) {
      return (Packet)(new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, var0.B, var1, var2));
   }

   private static final Packet s(dl var0, Direction var1, int var2) {
      return (Packet)(new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var0.B, var1, var2));
   }

   private static final Packet C(dl var0, Direction var1, int var2) {
      return (Packet)(new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, var0.B, var1, var2));
   }

   private static final Packet d(dl var0, Direction var1, int var2) {
      return (Packet)(new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var0.B, var1, var2));
   }

   private static final Packet t(dl var0, Direction var1, int var2) {
      return (Packet)(new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, var0.B, var1, var2));
   }

   private static final Packet v(dl var0, Direction var1, int var2) {
      return (Packet)(new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var0.B, var1, var2));
   }

   private static final void C(int var0, int var1) {
      long ix = a ^ 102788997645683L;
      long i1 = ix ^ 69603235017870L;
      int j = (int)((ix ^ 69603235017870L) >>> 32);
      int k = (int)((ix ^ 69603235017870L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      SpeedMine2.E(j, SpeedMine2.H, k, (char)l, var0, var1);
      SpeedMine2.H.R().set(false);
   }

   private static final Unit E(boolean var0, dl var1, int var2, Direction var3) {
      long ix = a ^ 17375426926759L;
      long j = ix ^ 83490192348154L;
      long k = ix ^ 55546676970366L;

      try {
         if (!var0) {
            var1.W(var2, lz.l(j).getInventory().getSelectedSlot(), var3, k);
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -6616967473200220945L, ix);
      }

      return Unit.INSTANCE;
   }

   private static final Packet Y(dl var0, Direction var1, int var2) {
      return (Packet)(new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var0.B, var1, var2));
   }

   private static final Packet q(dl var0, Direction var1, int var2) {
      return (Packet)(new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var0.B, var1, var2));
   }

   private static final Packet P(dl var0, Direction var1, int var2) {
      return (Packet)(new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, var0.B, var1, var2));
   }

   private static final void I(int var0, int var1) {
      long ix = a ^ 113484067407872L;
      long i1 = ix ^ 5528565496317L;
      int j = (int)((ix ^ 5528565496317L) >>> 32);
      int k = (int)((ix ^ 5528565496317L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      SpeedMine2.E(j, SpeedMine2.H, k, (char)l, var0, var1);
   }

   private static final Packet N(dl var0, Direction var1, int var2) {
      return (Packet)(new ServerboundPlayerActionPacket(Action.START_DESTROY_BLOCK, var0.B, var1, var2));
   }

   public static void e(Module[] var0) {
      W = var0;
   }

   public static Module[] s() {
      return W;
   }

   static {
      long l1 = a ^ 127554895963460L;
      xm.a<"m">(null, -7433641322287767494L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int j1 = 0;
      String s1 = "\u00d9\u00beS_\u00003\u00f8\u00ebL\u00c5H-\u00cf\u00a1\u0006p\u0010\f_/G\u0002\u00cf\u000b\f\u00d0Rz\u00923\u009a\u00bb\u0087(^uz\u0007\u001e\u0014\u00c2PeuK+\u00fd\u00de\u007f\u008dd\u008d\u00d5\u0098o\u0086r\u00c5\u0011\u0006g\u0095>B\n\u00ff\u00bb\u00dfD\u0098|\u0017\u001eW\u0018s\u0016\u0085\u00efj]\u00a6\u0014Y\u00fdI\u00e5\u00f8^\u00db\u001fFQ\u00c1Z\u00db\u00e4\u00d3\u008d(\u00e4^\u0013\u00d3\\\u00b8\u0013\u00aa\u00b0\u00c0\u00a5\u00e9\u0006\u00ba#\u00af\u0093\u0090b\u00f3u\u00f7=\u009a\u009d \u00dd*\u00f6\u000f\u0004\u0000KKJ\u008fiZY\u001c";
      int k1 = "\u00d9\u00beS_\u00003\u00f8\u00ebL\u00c5H-\u00cf\u00a1\u0006p\u0010\f_/G\u0002\u00cf\u000b\f\u00d0Rz\u00923\u009a\u00bb\u0087(^uz\u0007\u001e\u0014\u00c2PeuK+\u00fd\u00de\u007f\u008dd\u008d\u00d5\u0098o\u0086r\u00c5\u0011\u0006g\u0095>B\n\u00ff\u00bb\u00dfD\u0098|\u0017\u001eW\u0018s\u0016\u0085\u00efj]\u00a6\u0014Y\u00fdI\u00e5\u00f8^\u00db\u001fFQ\u00c1Z\u00db\u00e4\u00d3\u008d(\u00e4^\u0013\u00d3\\\u00b8\u0013\u00aa\u00b0\u00c0\u00a5\u00e9\u0006\u00ba#\u00af\u0093\u0090b\u00f3u\u00f7=\u009a\u009d \u00dd*\u00f6\u000f\u0004\u0000KKJ\u008fiZY\u001c"
         .length();
      char c0 = 16;
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     c = astring;
                     e = new String[7];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[6];
                     int j = 0;
                     String s = "#\u00f5l\u00f2\u0006\u00e2X\u00dd)\u009c5\u00b6R\u000b\u00a6{b.\u00a8 \u009e\u00fe\u00b7n\u00d6\u00e9\u0094I\u00c3\u00e1\u00e4\\";
                     int k = "#\u00f5l\u00f2\u0006\u00e2X\u00dd)\u009c5\u00b6R\u000b\u00a6{b.\u00a8 \u009e\u00fe\u00b7n\u00d6\u00e9\u0094I\u00c3\u00e1\u00e4\\"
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
                                    g = along;
                                    h = new Integer[6];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "ZD\u001ehVza\u00804\u00fb-\u000eg\u00a1\u00dd\u00eb";
                                 k = "ZD\u001ehVza\u00804\u00fb-\u000eg\u00a1\u00dd\u00eb".length();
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

                  s1 = "E\u00bd\u00b4m0\u00f8\b\u00c6\u00ad\u00c2\u00a7\f\u00f4p\u00df\u001a\u00a7\u00b2@\u001e\u00b2\u00a5\u00b5\u0098\u00f9\u0001\u00fd\u00ee\u00fa]\u00ce\u0014\u00f7\u00e6O\u0089\u00de\u00a6\u00c6'0o\u00d5 \u00b4\u0099\u00bf\u00ca\u00ebY\u00d3\u0097\u000e\u001ecQ\"\u000b\u00195\u00c1\u00c4\u00c5\u00d0\u00f5$\u00f9\u00f3\u00d01U\u00c8#I\u0003\u0092\u00e0\u0004\f\u00f7\u00b1d\t\u008cu]\u001e\u00a6\u00d8";
                  k1 = "E\u00bd\u00b4m0\u00f8\b\u00c6\u00ad\u00c2\u00a7\f\u00f4p\u00df\u001a\u00a7\u00b2@\u001e\u00b2\u00a5\u00b5\u0098\u00f9\u0001\u00fd\u00ee\u00fa]\u00ce\u0014\u00f7\u00e6O\u0089\u00de\u00a6\u00c6'0o\u00d5 \u00b4\u0099\u00bf\u00ca\u00ebY\u00d3\u0097\u000e\u001ecQ\"\u000b\u00195\u00c1\u00c4\u00c5\u00d0\u00f5$\u00f9\u00f3\u00d01U\u00c8#I\u0003\u0092\u00e0\u0004\f\u00f7\u00b1d\t\u008cu]\u001e\u00a6\u00d8"
                     .length();
                  c0 = '(';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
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

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 14303;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])f.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/dl", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[ix].getBytes("ISO-8859-1");
         e[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(ix, j);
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
         throw new RuntimeException("su/catlean/dl" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 24999;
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
         long j = g[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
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
            throw new RuntimeException("su/catlean/dl", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(ix, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/dl" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
