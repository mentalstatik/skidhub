package su.catlean.net;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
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
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.NotNull;
import su.catlean.module.Module;

public abstract class i3 {
   @NotNull
   private final String o;
   @NotNull
   private final String F;
   private static Module[] i;
   private static final long b = xf.a(-6395047559947574902L, 8827576440666510491L, MethodHandles.lookup().lookupClass()).a(243853648774420L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   public i3(long var1, @NotNull String var3) {
      var1 = b ^ var1;
      long ix = var1 ^ 82810208097149L;
      Intrinsics.checkNotNullParameter(var3, a<"h">(8778, 2016300392699812642L ^ var1));
      super();
      this.o = var3;
      String s = this.o;
      this.F = t9.a.u(a<"h">(583, 1067288313909639972L ^ var1) + s, ix, new Object[0]);
   }

   @NotNull
   public final String C() {
      return this.o;
   }

   public abstract void P(@NotNull LiteralArgumentBuilder var1, long var2);

   public final void Q(long var1, @NotNull CommandDispatcher var3) {
      var1 = b ^ var1;
      long ix = var1 ^ 32794782272775L;
      Intrinsics.checkNotNullParameter(var3, a<"h">(28123, 2335766569280483191L ^ var1));
      LiteralArgumentBuilder literalargumentbuilder = LiteralArgumentBuilder.literal(this.o);
      Intrinsics.checkNotNull(literalargumentbuilder);
      this.P(literalargumentbuilder, ix);
      var3.register(literalargumentbuilder);
   }

   @NotNull
   public final RequiredArgumentBuilder i(long var1, @NotNull String var3, @NotNull ArgumentType var4) {
      var1 = b ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"h">(3932, 6871832900419290846L ^ var1));
      xm.a<"m">(-2570069042358129355L, var1);
      Intrinsics.checkNotNullParameter(var4, a<"h">(30125, 5639179114143906861L ^ var1));

      try {
         RequiredArgumentBuilder requiredargumentbuilder = RequiredArgumentBuilder.argument(var3, var4);
         Intrinsics.checkNotNullExpressionValue(requiredargumentbuilder, a<"h">(18788, 8639007630636663010L ^ var1));
         if (xm.a<"m">(-2536426256690732154L, var1) != 0) {
            xm.a<"m">(new Module[1], -2586835312092199770L, var1);
         }

         return requiredargumentbuilder;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2567794816815501664L, var1);
      }
   }

   @NotNull
   public final LiteralArgumentBuilder y(@NotNull String var1, long var2) {
      var2 = b ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"h">(3932, 6871869245371980354L ^ var2));
      LiteralArgumentBuilder literalargumentbuilder = LiteralArgumentBuilder.literal(var1);
      Intrinsics.checkNotNullExpressionValue(literalargumentbuilder, a<"h">(2618, 3486655679442755361L ^ var2));
      return literalargumentbuilder;
   }

   public final void a(long var1, @NotNull String var3) {
      var1 = b ^ var1;
      long ix = var1 ^ 64675027084434L;
      long j = var1 ^ 87197981830748L;
      Intrinsics.checkNotNullParameter(var3, a<"h">(22760, 3695431597785964656L ^ var1));
      this.w(s1.l(var3, j), ix);
   }

   public final void w(@NotNull Component param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/i3.txt]
   }

   private static final void e(MutableComponent var0) {
      long ix = b ^ 88228999445845L;
      long j = ix ^ 74283431257290L;
      lz.l(j).sendSystemMessage((Component)var0);
   }

   public static void f(Module[] var0) {
      i = var0;
   }

   public static Module[] y() {
      return i;
   }

   static {
      long l = b ^ 62481650611438L;
      Module[] a_7 = new Module[3];
      xm.a<"m">(a_7, 6534999690130375183L, l);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int ix = 1; ix < 8; ix++) {
         abyte1[ix] = (byte)(l << ix * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int j = 0;
      String s = "<encrypted string table #1 — raw/blobs/i3/1.txt>";
      int k = 644 /* encrypted table #0, raw/blobs/i3/0.txt */;
      char c0 = 16;
      int i1 = -1;

      label27:
      while (true) {
         String s1 = s.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((i1 += c0) >= k) {
                     c = astring;
                     d = new String[9];
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "`\u009b\u00e8H\u0019\\v\u00b7\u0085\u00cb\n\u00b0\u008c\u001e>\u001d(\u0080TJF\u0095E\u00dd!\u000b\u00d9\u008e:\u00ff5\u00c8t\u00a9\u00ab\u00f9+LQ\u00f1\u00cf&\u00c0\u00e8\u00cf\u00d98\u00be\u00b4\u0010\u008e^|\u0087\u00b6(\u0000";
                  k = "`\u009b\u00e8H\u0019\\v\u00b7\u0085\u00cb\n\u00b0\u008c\u001e>\u001d(\u0080TJF\u0095E\u00dd!\u000b\u00d9\u008e:\u00ff5\u00c8t\u00a9\u00ab\u00f9+LQ\u00f1\u00cf&\u00c0\u00e8\u00cf\u00d98\u00be\u00b4\u0010\u008e^|\u0087\u00b6(\u0000"
                     .length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 21630;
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
            throw new RuntimeException("su/catlean/i3", exception);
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
         d[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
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
         throw new RuntimeException("su/catlean/i3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
