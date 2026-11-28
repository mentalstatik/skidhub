package su.catlean.game;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Iterator;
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

public final class i7 extends i3 {
   @NotNull
   public static final i7 V;
   private static final long a = xf.a(-6120911251199613054L, 7326218543051324168L, MethodHandles.lookup().lookupClass()).a(96301162709585L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);

   private i7(int var1, short var2, char var3) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long j = i ^ 17606008201350L;
      super(j, b<"b">(28814, 5368798820505521875L ^ i));
   }

   @Override
   public void P(@NotNull LiteralArgumentBuilder var1, long var2) {
      long i = var2 ^ 17553682396431L;
      long j = var2 ^ 106385283049875L;
      Intrinsics.checkNotNullParameter(var1, b<"b">(17183, 6662708770989163685L ^ var2));
      var1.then(this.y(b<"b">(10797, 6100234894213033345L ^ var2), i).executes(i7::x));
      int i1 = xm.a<"m">(1877979307027554008L, var2);
      var1.then(this.y(b<"b">(4979, 4065166035527800024L ^ var2), i).executes(i7::i));
      int k = i1;
      var1.then(this.y(b<"b">(22180, 9137477237904265473L ^ var2), i).executes(i7::M));
      LiteralArgumentBuilder literalargumentbuilder = this.y(b<"b">(27360, 8330206379329449282L ^ var2), i);
      String s = b<"b">(29448, 6560405114689483947L ^ var2);
      StringArgumentType stringargumenttype = StringArgumentType.word();
      Intrinsics.checkNotNullExpressionValue(stringargumenttype, b<"b">(21681, 5388814123190670101L ^ var2));
      var1.then(literalargumentbuilder.then(this.i(j, s, (ArgumentType)stringargumenttype).executes(i7::u)));
      var1.then(this.y(b<"b">(6836, 8960417659352194329L ^ var2), i).then(this.i(j, b<"b">(29448, 6560405114689483947L ^ var2), kg.u.P()).executes(i7::m)));
      var1.then(this.y(b<"b">(13013, 3685818108367484270L ^ var2), i).then(this.i(j, b<"b">(29448, 6560405114689483947L ^ var2), kg.u.P()).executes(i7::V)));
      var1.executes(i7::k);
      if (k == 0) {
         int l = xm.a<"m">(1937816566610617774L, var2);
         xm.a<"m">(++l, 1939649834182153215L, var2);
      }
   }

   private static final int x(CommandContext param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/i7.txt]
   }

   private static final int i(CommandContext param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/i7.txt]
   }

   private static final int M(CommandContext var0) {
      long i = a ^ 125707036856250L;
      long j = i ^ 10463381246195L;
      long k = i ^ 6587436713093L;
      int i1 = xm.a<"m">(-4045752701030464755L, i);
      Iterator iterator2 = cb.Y.u().iterator();
      Intrinsics.checkNotNullExpressionValue(iterator2, b<"b">(449, 2320143575937080251L ^ i));
      Iterator iterator = iterator2;
      int l = i1;

      label49:
      while (iterator.hasNext()) {
         Object object = iterator.next();
         Intrinsics.checkNotNullExpressionValue(object, b<"b">(1594, 8505256199626120262L ^ i));
         Module _7x = (Module)object;

         while (true) {
            Module _7x = _7x;
            if (l != 0) {
               try {
                  if (_7x.l(j)) {
                     _7x.p(k);
                  }
               } catch (NumberFormatException numberformatexception1) {
                  throw xm.a<"m">(numberformatexception1, -4078658781918933553L, i);
               }

               _7x = _7x;
            }

            Iterator iterator1 = _7x.o().iterator();

            while (true) {
               if (!iterator1.hasNext()) {
                  continue label49;
               }

               Setting hs = (Setting)iterator1.next();
               hs.w();
               if (l == 0) {
                  break;
               }

               try {
                  if (l == 0 || l == 0) {
                     return 1;
                  }
               } catch (NumberFormatException numberformatexception) {
                  throw xm.a<"m">(numberformatexception, -4078658781918933553L, i);
               }
            }
         }
      }

      return 1;
   }

   private static final int u(CommandContext var0) {
      long i = a ^ 37450977892641L;
      long k1 = i ^ 132813458327382L;
      int j = (int)((i ^ 132813458327382L) >>> 48);
      int k = (int)((i ^ 132813458327382L) << 16 >>> 32);
      int l = (int)(k1 << 48 >>> 48);
      long i1 = i ^ 104108626662336L;
      long j1 = i ^ 133348341001970L;
      String s = (String)var0.getArgument(b<"b">(29448, 6560364267075141605L ^ i), String.class);
      Intrinsics.checkNotNull(s);
      yf.x((char)j, k, s, u.MODULES, (char)l);
      i7 i7 = V;
      t9 t9 = t9.a;
      String s1 = b<"b">(6077, 715235490505595741L ^ i);
      Object[] aobject = new Object[]{s};
      i7.a(i1, t9.u(s1, j1, aobject));
      return 1;
   }

   private static final int m(CommandContext var0) {
      long i = a ^ 132073130882246L;
      long j = i ^ 5217269775911L;
      long k = i ^ 38854493471509L;
      long l = i ^ 114448221009416L;
      String s = (String)var0.getArgument(b<"b">(29448, 6560410519845130754L ^ i), String.class);
      Intrinsics.checkNotNull(s);
      yf.E(s, u.MODULES, l);
      i7 i7 = V;
      t9 t9 = t9.a;
      String s1 = b<"b">(22734, 8667271349117581790L ^ i);
      Object[] aobject = new Object[]{s};
      i7.a(j, t9.u(s1, k, aobject));
      return 1;
   }

   private static final int V(CommandContext var0) {
      long i = a ^ 71285616132502L;
      long j = i ^ 66474959817591L;
      long k = i ^ 117203375399798L;
      long l = i ^ 30362492679749L;
      String s = (String)var0.getArgument(b<"b">(15665, 595180832696412527L ^ i), String.class);
      Intrinsics.checkNotNull(s);
      yf.q(k, s, u.MODULES);
      i7 i7 = V;
      t9 t9 = t9.a;
      String s1 = b<"b">(25262, 5663415563116410621L ^ i);
      Object[] aobject = new Object[]{s};
      i7.a(j, t9.u(s1, l, aobject));
      return 1;
   }

   private static final int k(CommandContext var0) {
      long i = a ^ 46277259912760L;
      long j = i ^ 95343210228953L;
      V.a(j, ChatFormatting.RED.toString() + b<"b">(20424, 1347929329545673785L ^ i));
      return 1;
   }

   static {
      long l = a ^ 65894715060578L;
      long i2 = l ^ 5854430040906L;
      int i1 = (int)((l ^ 5854430040906L) >>> 32);
      int j1 = (int)((l ^ 5854430040906L) << 32 >>> 48);
      int k1 = (int)(i2 << 48 >>> 48);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[19];
      int j = 0;
      String s = "<encrypted string table #1 — raw/blobs/i7/1.txt>";
      int k = 1860 /* encrypted table #0, raw/blobs/i7/0.txt */;
      char c0 = 16;
      int l1 = -1;

      label27:
      while (true) {
         String s1 = s.substring(++l1, l1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((l1 += c0) >= k) {
                     f = astring;
                     g = new String[19];
                     V = new i7(i1, (short)j1, (char)k1);
                     return;
                  }

                  c0 = s.charAt(l1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((l1 += c0) < k) {
                     c0 = s.charAt(l1);
                     continue label27;
                  }

                  s = "5\u00a0\u00dfTD\u00f8\u0081zq\f\u007f\u009f=9\u009ef(>\u00be\u0099\u0083\u00d3\u00eb\u00ee\u00c9QO\u0000\u00cbap\u00cf#\u00cc\u00e4\u00a8\u00d6\u009b\u00c7\u00fd\\\u00bdL\u0080\u009cm\u00a7\u008em}\u00e8\u00e1\u0081\u00c0*\u00e5\"";
                  k = "5\u00a0\u00dfTD\u00f8\u0081zq\f\u007f\u009f=9\u009ef(>\u00be\u0099\u0083\u00d3\u00eb\u00ee\u00c9QO\u0000\u00cbap\u00cf#\u00cc\u00e4\u00a8\u00d6\u009b\u00c7\u00fd\\\u00bdL\u0080\u009cm\u00a7\u008em}\u00e8\u00e1\u0081\u00c0*\u00e5\""
                     .length();
                  c0 = 16;
                  l1 = -1;
            }

            s1 = s.substring(++l1, l1 + c0);
            b0 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 7295;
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
            throw new RuntimeException("su/catlean/i7", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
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
      long j = (Long)var3[1];
      String s = b(i, j);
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
         throw new RuntimeException("su/catlean/i7" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
