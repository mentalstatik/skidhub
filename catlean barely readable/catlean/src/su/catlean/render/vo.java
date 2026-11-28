package su.catlean.render;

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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.game.z;
import su.catlean.model.types.op;
import su.catlean.net.su;

public final class vo implements op {
   @NotNull
   public static final vo W;
   @NotNull
   private static final List U;
   @NotNull
   private static final z b;
   @NotNull
   private static final z C;
   @NotNull
   private static final z k;
   @NotNull
   private static final z F;
   @NotNull
   private static final z J;
   @NotNull
   private static final z V;
   private static boolean z;
   private static boolean D;
   private static final long a = xf.a(8992713809754696607L, -899118887048525512L, MethodHandles.lookup().lookupClass()).a(266007434603653L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   private vo() {
   }

   @NotNull
   public final z u() {
      return b;
   }

   @NotNull
   public final z i() {
      return C;
   }

   @NotNull
   public final z a() {
      return k;
   }

   @NotNull
   public final z G() {
      return F;
   }

   @NotNull
   public final z J() {
      return J;
   }

   @NotNull
   public final z z() {
      return V;
   }

   public final boolean Q() {
      return z;
   }

   public final void o(boolean var1) {
      z = var1;
   }

   public final void O(@NotNull String param1, long param2, @NotNull String param4, int param5, @NotNull gi param6, @Nullable ItemStack param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vo.txt]
   }

   public static void E(long var0, vo var2, String var3, String var4, int var5, gi var6, ItemStack var7, int var8, Object var9) {
      var0 = a ^ var0;
      long i = var0 ^ 21669641386965L;
      if ((var8 & b<"e">(20846, 680762004421894602L ^ var0)) != 0) {
         var7 = null;
      }

      var2.O(var3, i, var4, var5, var6, var7);
   }

   @Flow
   public final void k(@NotNull Render2DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vo.txt]
   }

   private final void F(df param1, GuiGraphicsExtractor param2, float param3, long param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vo.txt]
   }

   private final float f(float var1, float var2) {
      return var1 + (var2 - var1) / 8.0F;
   }

   private static final void O(String param0, String param1, gi param2, int param3, ItemStack param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vo.txt]
   }

   private static final boolean R(df var0) {
      long i = a ^ 24515956681588L;
      long j = i ^ 112292270257886L;
      Intrinsics.checkNotNullParameter(var0, a<"z">(12869, 8414930632715309526L ^ i));
      return var0.O(j);
   }

   private static final boolean h(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long l1 = a ^ 9404060203160L;
      long i2 = l1 ^ 108860548586905L;
      xm.a<"m">(false, 4347398399492590350L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[13];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/vo/1.txt>";
      int k1 = 934 /* encrypted table #0, raw/blobs/vo/0.txt */;
      char c0 = 16;
      int j2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j2, j2 + c0);
         int i3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (i3) {
               case 0:
                  astring[j1++] = s3;
                  if ((j2 += c0) >= k1) {
                     c = astring;
                     d = new String[13];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[12];
                     int j = 0;
                     String s = "\u00bb\u0001\u00aa\u00c8\u00a1\u0002\u00e9\u00bf\u00f1Op7\u009b\u0091\u00c5P&\u00a6&9\n\u009b\u00b7\u001bV\u00c6\u00be\u00f3~\u00e1\u00d5\u00c3\u00d6~\u00bf\u009fe\u0087\u00b1\u00e2\u00b6\u00bd\u00eaE\u00c0\u00c7\u00c5\u00edE\b\u0084\u00b8\u0084?\u00dc\u00f6*y\u0014\u009f#W\u0018H\u00ae\u00c8\u0007<S\u00ba\u0090m#Yx?)'\u0096/";
                     int kx = "\u00bb\u0001\u00aa\u00c8\u00a1\u0002\u00e9\u00bf\u00f1Op7\u009b\u0091\u00c5P&\u00a6&9\n\u009b\u00b7\u001bV\u00c6\u00be\u00f3~\u00e1\u00d5\u00c3\u00d6~\u00bf\u009fe\u0087\u00b1\u00e2\u00b6\u00bd\u00eaE\u00c0\u00c7\u00c5\u00edE\b\u0084\u00b8\u0084?\u00dc\u00f6*y\u0014\u009f#W\u0018H\u00ae\u00c8\u0007<S\u00ba\u0090m#Yx?)'\u0096/"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(i3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i3 = j++;
                        long k2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = k2;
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
                           long l2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[i3] = l2;
                                 if (b0 >= kx) {
                                    f = along;
                                    g = new Integer[12];
                                    W = new vo();
                                    U = new ArrayList();
                                    b = new z(
                                       a<"z">(27934, 6338594233286303075L ^ l1),
                                       i2,
                                       b<"e">(18480, 880094213012717452L ^ l1),
                                       b<"e">(19481, 5344757835445894061L ^ l1)
                                    );
                                    C = new z(
                                       a<"z">(17882, 4371059523741660576L ^ l1),
                                       i2,
                                       b<"e">(19481, 5344757835445894061L ^ l1),
                                       b<"e">(19481, 5344757835445894061L ^ l1)
                                    );
                                    k = new z(
                                       a<"z">(4723, 7066586114116379138L ^ l1),
                                       i2,
                                       b<"e">(19481, 5344757835445894061L ^ l1),
                                       b<"e">(19481, 5344757835445894061L ^ l1)
                                    );
                                    F = new z(
                                       a<"z">(32505, 4662424685851381388L ^ l1),
                                       i2,
                                       b<"e">(19481, 5344757835445894061L ^ l1),
                                       b<"e">(19481, 5344757835445894061L ^ l1)
                                    );
                                    J = new z(
                                       a<"z">(26745, 399888337644132362L ^ l1),
                                       i2,
                                       b<"e">(19481, 5344757835445894061L ^ l1),
                                       b<"e">(19481, 5344757835445894061L ^ l1)
                                    );
                                    V = new z(
                                       a<"z">(1583, 197381251298981471L ^ l1),
                                       i2,
                                       b<"e">(19481, 5344757835445894061L ^ l1),
                                       b<"e">(19481, 5344757835445894061L ^ l1)
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i3] = l2;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 s = "&%\u0094\u00deF\u009c\u008f\u0007'\u00ceq\u00a6er\u00e1U";
                                 kx = "&%\u0094\u00deF\u009c\u008f\u0007'\u00ceq\u00a6er\u00e1U".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i3 = j++;
                           k2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j2 += c0) < k1) {
                     c0 = s1.charAt(j2);
                     continue label54;
                  }

                  s1 = "v\u00d3\u008ai\u00e7SuqQ\u00fb\r\u00bev@\"\u00e6\u0010\u00ed\u00e9\u00deh)\u00ce\u00b1\u00dc\u00feV\u009a\u0099e\u0000\u00f2\u00fd";
                  k1 = "v\u00d3\u008ai\u00e7SuqQ\u00fb\r\u00bev@\"\u00e6\u0010\u00ed\u00e9\u00deh)\u00ce\u00b1\u00dc\u00feV\u009a\u0099e\u0000\u00f2\u00fd"
                     .length();
                  c0 = 16;
                  j2 = -1;
            }

            s2 = s1.substring(++j2, j2 + c0);
            i3 = 0;
         }
      }
   }

   public static void U(boolean var0) {
      D = var0;
   }

   public static boolean s() {
      return D;
   }

   public static boolean L() {
      boolean flag = s();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 19880;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/vo", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
         d[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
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
         throw new RuntimeException("su/catlean/vo" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 2659;
      if (g[i] == null) {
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
         long j = f[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])h.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/vo", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = kx;
      }

      return g[i];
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
         throw new RuntimeException("su/catlean/vo" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
