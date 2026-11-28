package su.catlean.game;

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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.InputEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.mixin.accessors.MinecraftAccessor;
import su.catlean.model.enums.k;
import su.catlean.model.types.op;
import su.catlean.net.su;

public final class ty implements op {
   @NotNull
   public static final ty E;
   @Nullable
   private static Function0 e;
   private static int o;
   private static boolean K;
   @NotNull
   private static final Map S;
   private static final long a = xf.a(-7913906065919734535L, -3467258473021998376L, MethodHandles.lookup().lookupClass()).a(32153981070318L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   private ty() {
   }

   @NotNull
   public final List P(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 29457277655452L;
      return un.W.B().i(i);
   }

   public final boolean I(@NotNull ze var1, short var2, int var3, short var4) {
      long i = ((long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      long j = i ^ 89292507354927L;
      Intrinsics.checkNotNullParameter(var1, a<"s">(16541, 3617550134916516088L ^ i));
      return this.P(j).add(var1);
   }

   public final boolean c(@NotNull ze var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 50238622149624L;
      Intrinsics.checkNotNullParameter(var1, a<"s">(18567, 6838498369673346105L ^ var2));
      return this.P(i).remove(var1);
   }

   @Flow
   private final void U(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ty.txt]
   }

   @Flow
   private final void F(InputEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ty.txt]
   }

   private final void m(ze param1, boolean param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ty.txt]
   }

   private final void j(long param1, v4 param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ty.txt]
   }

   private final void f(long param1, vx param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ty.txt]
   }

   private final void p(tw param1, char param2, int param3, int param4, boolean param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ty.txt]
   }

   @Nullable
   public final Item N(@NotNull String param1, long param2, char param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ty.txt]
   }

   private static final void O(ze var0) {
      long i = a ^ 34548520022166L;
      long j = i ^ 83244863625424L;
      E.f(j, (vx)var0);
   }

   private static final void p() {
      long i = a ^ 8338612588693L;
      long j = i ^ 23159968991523L;
      long k = i ^ 57304080378667L;
      Minecraft minecraft = lz.B(j);
      Intrinsics.checkNotNull(minecraft, a<"s">(3056, 6893339181076415259L ^ i));
      ((MinecraftAccessor)minecraft).idoItemUse();
      lz.l(k).swing(InteractionHand.MAIN_HAND);
   }

   private static final Unit P(vx param0, ga param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ty.txt]
   }

   static {
      long i1 = a ^ 113444038138835L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[16];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/ty/1.txt>";
      int l1 = 2431 /* encrypted table #0, raw/blobs/ty/0.txt */;
      char c0 = 136;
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
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     b = astring;
                     c = new String[16];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[7];
                     int j = 0;
                     String s = "\u00b2\u00eb\u0089\u00cf\u00a1X\u001d\u00a3N\u0002f_A\u00c4u\u00af\\\u00152O\u0081\u00e3$\u00aeh\u000b\u0083\u001b\f\u00b6\u00f0\u00c7G\u009f\u00aa\u00f0\n\u00b5\u008b\u00c0";
                     int k = "\u00b2\u00eb\u0089\u00cf\u00a1X\u001d\u00a3N\u0002f_A\u00c4u\u00af\\\u00152O\u0081\u00e3$\u00aeh\u000b\u0083\u001b\f\u00b6\u00f0\u00c7G\u009f\u00aa\u00f0\n\u00b5\u008b\u00c0"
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
                                    f = along;
                                    g = new Integer[7];
                                    E = new ty();
                                    S = new LinkedHashMap();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00cb\u00b1\u00cfR\u00a4GBS\u00c1\u00ae\u009d\u00de-2;w";
                                 k = "\u00cb\u00b1\u00cfR\u00a4GBS\u00c1\u00ae\u009d\u00de-2;w".length();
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
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "8?\u0000Vl\u0015\u00c6\bD\u00cf{*Z\u00ac%[\u0080\u0089\u0003\t\u00c2\u00bf\u00f5\u00f5x\u00f4=\u00cb4\u00c8\u008b\u0084\u00b0\u0011\u00f8:\u00e9NN\u000bA+O\u00a7\u0005\u0097\u0006*d\u008f\u00ce\u00939\u00df@\u009f\u001f\u00cb\u0000\u00c7))MC\u00986|}\u00ff\u001bq\u00d8zU\u00fd\u00a39Ur7\u00b5\u00f7.c7\u00f2\r\u0007\u00ab\u0097\u00fa\u0080\u0097I\u009a\u00f1[;<\u00ee\u00b6\u00d8\u00b2\u00a0|\u008b\u00c1]P\u0018\u0001\u00ff\u00b4g\u00e1\u00a5\u000b\u00f1i\u00a9\u00fb\u00af\u008d\\\u00c1$\u00d5R\u00d1\u001f`o[\u00adP\u000f\u00e2\u00ac.\u00f7\u00d9\u009e\u0091\u009c\u0005";
                  l1 = "8?\u0000Vl\u0015\u00c6\bD\u00cf{*Z\u00ac%[\u0080\u0089\u0003\t\u00c2\u00bf\u00f5\u00f5x\u00f4=\u00cb4\u00c8\u008b\u0084\u00b0\u0011\u00f8:\u00e9NN\u000bA+O\u00a7\u0005\u0097\u0006*d\u008f\u00ce\u00939\u00df@\u009f\u001f\u00cb\u0000\u00c7))MC\u00986|}\u00ff\u001bq\u00d8zU\u00fd\u00a39Ur7\u00b5\u00f7.c7\u00f2\r\u0007\u00ab\u0097\u00fa\u0080\u0097I\u009a\u00f1[;<\u00ee\u00b6\u00d8\u00b2\u00a0|\u008b\u00c1]P\u0018\u0001\u00ff\u00b4g\u00e1\u00a5\u000b\u00f1i\u00a9\u00fb\u00af\u008d\\\u00c1$\u00d5R\u00d1\u001f`o[\u00adP\u000f\u00e2\u00ac.\u00f7\u00d9\u009e\u0091\u009c\u0005"
                     .length();
                  c0 = 16;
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

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 5604;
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
            throw new RuntimeException("su/catlean/ty", exception);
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
         throw new RuntimeException("su/catlean/ty" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 13902;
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
            throw new RuntimeException("su/catlean/ty", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = k;
      }

      return g[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(i, j);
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
         throw new RuntimeException("su/catlean/ty" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
