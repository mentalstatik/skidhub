package su.catlean.game;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.ChatFormatting;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.i3;
import su.catlean.net.su;

public final class i5 extends i3 {
   @NotNull
   public static final i5 G;
   private static final long a = xf.a(-5404797737053495474L, -7571934912056098755L, MethodHandles.lookup().lookupClass()).a(189088704535524L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] j;
   private static final Integer[] k;
   private static final Map l;

   private i5(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 34668137688593L;
      super(i, b<"w">(2501, 4077630575799184076L ^ var1));
   }

   @Override
   public void P(@NotNull LiteralArgumentBuilder var1, long var2) {
      long i = var2 ^ 17553682396431L;
      long jx = var2 ^ 106385283049875L;
      int lx = xm.a<"m">(1929749556843175454L, var2);
      Intrinsics.checkNotNullParameter(var1, b<"w">(30456, 829367493421326991L ^ var2));
      int kx = lx;

      try {
         RequiredArgumentBuilder requiredargumentbuilder = this.i(jx, b<"w">(1316, 917821516339810640L ^ var2), su.catlean.net.d.q.N());
         String s = b<"w">(15983, 881673375641381407L ^ var2);
         StringArgumentType stringargumenttype = StringArgumentType.word();
         Intrinsics.checkNotNullExpressionValue(stringargumenttype, b<"w">(29428, 7222320916810426009L ^ var2));
         var1.then(requiredargumentbuilder.then(this.i(jx, s, (ArgumentType)stringargumenttype).executes(i5::T)));
         var1.then(this.y(b<"w">(31268, 3514252920004013650L ^ var2), i).executes(i5::I));
         var1.then(this.y(b<"w">(7629, 2107886161400269247L ^ var2), i).executes(i5::C));
         var1.then(this.y(b<"w">(7528, 8122876438694824207L ^ var2), i).executes(i5::d));
         var1.executes(i5::M);
         if (xm.a<"m">(1882314603803749380L, var2) == 0) {
            xm.a<"m">(++kx, 1890168993988784903L, var2);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1877568750519996826L, var2);
      }
   }

   private static final int T(CommandContext param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/i5.txt]
   }

   private static final int I(CommandContext param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/i5.txt]
   }

   private static final int C(CommandContext param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/i5.txt]
   }

   private static final int d(CommandContext param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/i5.txt]
   }

   private static final int M(CommandContext var0) {
      long i = a ^ 132542343345183L;
      long jx = i ^ 67308393802344L;
      G.a(jx, ChatFormatting.RED.toString() + b<"w">(3623, 5871963751791880382L ^ i));
      return 1;
   }

   static {
      long l1 = a ^ 16822961440978L;
      long i2 = l1 ^ 68673429382253L;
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
      String s1 = "<encrypted string table #1 — raw/blobs/i5/1.txt>";
      int k1 = 2496 /* encrypted table #0, raw/blobs/i5/0.txt */;
      char c0 = 16;
      int j2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++j2, j2 + c0);
         int k2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (k2) {
               case 0:
                  astring[j1++] = s3;
                  if ((j2 += c0) >= k1) {
                     f = astring;
                     g = new String[26];
                     l = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int jx = 0;
                     String s = "\u001c\u00ce0\u0080\u0098\u0098\u000f\u0001*\u00bd>5\u00f2\u0086\u00c8\u0091";
                     int kx = "\u001c\u00ce0\u0080\u0098\u0098\u000f\u0001*\u00bd>5\u00f2\u0086\u00c8\u0091".length();
                     byte b0 = 0;

                     do {
                        k2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k2, b0).getBytes("ISO-8859-1");
                        k2 = jx++;
                        long lx = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte[] abyte1 = cipher.doFinal(
                           new byte[]{
                              (byte)(lx >>> 56),
                              (byte)(lx >>> 48),
                              (byte)(lx >>> 40),
                              (byte)(lx >>> 32),
                              (byte)(lx >>> 24),
                              (byte)(lx >>> 16),
                              (byte)(lx >>> 8),
                              (byte)lx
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
                        byte b1 = -1;
                        along[k2] = l2;
                     } while (b0 < kx);

                     j = along;
                     k = new Integer[2];
                     G = new i5(i2);
                     return;
                  }

                  c0 = s1.charAt(j2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j2 += c0) < k1) {
                     c0 = s1.charAt(j2);
                     continue label45;
                  }

                  s1 = "v\u0085\u00ad\u00b3\u00aaG\u00bc\u00c2\u00cb=\u009cefi\n\u00f6P\u00cb>\u008c\u007ft\u009agE\u00a8\u0003G\u00a3\u00e0\u008a\u00178j\u0011s\u000b\u00d8'^\u001d@\u00ad\u0080\u00e7U\u0007\u00b2T\u000b\u0088h\u0005\u001ca(l\u00ec\u00b0\u00bb\u00e9!IQ,O/\u00d5\u00a1G\u00a2\u00e0\u0002\u009c\u00b7\u000b\u00b1\u00ad\u001es\u00ae\u00f8J\u00few\u0086\u0092Y\u000fhC\u000e+*\b9\u00d2";
                  k1 = "v\u0085\u00ad\u00b3\u00aaG\u00bc\u00c2\u00cb=\u009cefi\n\u00f6P\u00cb>\u008c\u007ft\u009agE\u00a8\u0003G\u00a3\u00e0\u008a\u00178j\u0011s\u000b\u00d8'^\u001d@\u00ad\u0080\u00e7U\u0007\u00b2T\u000b\u0088h\u0005\u001ca(l\u00ec\u00b0\u00bb\u00e9!IQ,O/\u00d5\u00a1G\u00a2\u00e0\u0002\u009c\u00b7\u000b\u00b1\u00ad\u001es\u00ae\u00f8J\u00few\u0086\u0092Y\u000fhC\u000e+*\b9\u00d2"
                     .length();
                  c0 = 16;
                  j2 = -1;
            }

            s2 = s1.substring(++j2, j2 + c0);
            k2 = 0;
         }
      }
   }

   private static NumberFormatException b(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int kx = 0; kx < jx; kx++) {
         int lx;
         if ((lx = 255 & var0[kx]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < jx - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 4018;
      if (g[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])h.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/i5", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = f[i].getBytes("ISO-8859-1");
         g[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[i];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = b(i, jx);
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
         throw new RuntimeException("su/catlean/i5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 25793;
      if (k[i] == null) {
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
         long jx = j[i];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])l.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/i5", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         k[i] = kx;
      }

      return k[i];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      int kx = c(i, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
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
         throw new RuntimeException("su/catlean/i5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
