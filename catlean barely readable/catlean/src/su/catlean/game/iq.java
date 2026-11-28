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
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.i3;

public final class iq extends i3 {
   @NotNull
   public static final iq A;
   private static final long a = xf.a(6197270552104597402L, 3569307592189889927L, MethodHandles.lookup().lookupClass()).a(104988887354244L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);

   private iq(byte var1, int var2, int var3) {
      long i = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ a;
      long j = i ^ 46180968654807L;
      super(j, b<"h">(23285, 6036753681782097784L ^ i));
   }

   @Override
   public void P(@NotNull LiteralArgumentBuilder var1, long var2) {
      long i = var2 ^ 106385283049875L;
      Intrinsics.checkNotNullParameter(var1, b<"h">(13785, 7600056376081110775L ^ var2));
      String s1 = b<"h">(27717, 3085823441090416486L ^ var2);
      StringArgumentType stringargumenttype = StringArgumentType.string();
      Intrinsics.checkNotNullExpressionValue(stringargumenttype, b<"h">(7772, 2629369883086454136L ^ var2));
      RequiredArgumentBuilder requiredargumentbuilder = this.i(i, s1, (ArgumentType)stringargumenttype);
      String s = b<"h">(25189, 7556971763333103938L ^ var2);
      StringArgumentType stringargumenttype1 = StringArgumentType.string();
      Intrinsics.checkNotNullExpressionValue(stringargumenttype1, b<"h">(17621, 7026326926862395380L ^ var2));
      ((LiteralArgumentBuilder)var1.then(requiredargumentbuilder.then(this.i(i, s, (ArgumentType)stringargumenttype1).executes(iq::J)))).executes(iq::A);
   }

   private static final float N(long param0, String param2, float param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/iq.txt]
   }

   private static final int J(CommandContext var0) {
      long i = a ^ 3453669092350L;
      long j = i ^ 20923667283973L;
      long k = i ^ 82000532648808L;
      String s = (String)var0.getArgument(b<"h">(19216, 1048208517916837312L ^ i), String.class);
      String s1 = (String)var0.getArgument(b<"h">(14237, 8875495118947039566L ^ i), String.class);
      LocalPlayer localplayer = lz.l(j);
      Intrinsics.checkNotNull(s);
      localplayer.setYRot(N(k, s, lz.l(j).getYRot()));
      localplayer = lz.l(j);
      Intrinsics.checkNotNull(s1);
      localplayer.setXRot(N(k, s1, lz.l(j).getXRot()));
      return 1;
   }

   private static final int A(CommandContext var0) {
      long i = a ^ 86060004369406L;
      long j = i ^ 17391833939323L;
      A.a(j, b<"h">(19180, 6669059770945768507L ^ i));
      return 1;
   }

   static {
      long l = a ^ 129547053379479L;
      long i2 = l ^ 124711653821166L;
      int i1 = (int)((l ^ 124711653821166L) >>> 56);
      int j1 = (int)((l ^ 124711653821166L) << 8 >>> 32);
      int k1 = (int)(i2 << 40 >>> 40);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int j = 0;
      String s = "<encrypted string table #1 — raw/blobs/iq/1.txt>";
      int k = 682 /* encrypted table #0, raw/blobs/iq/0.txt */;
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
                     g = new String[9];
                     A = new iq((byte)i1, j1, k1);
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

                  s = "\u0084\u0083\u00d3Q<\u0088\u00c2\u0082\u00b8W\u0004\u007f\u0006\u009a|\u001b\u00a3\u00d2\u00f1\u00c2\u0004\u00003\u008b\u00adog\u008d\u00fcg\u00f5C\u0010\u00b2,\u00ae\u00b0\u0097\u0087\\\u0090\u0097\u0010\u00c3o8)\u0018\u00ca";
                  k = "\u0084\u0083\u00d3Q<\u0088\u00c2\u0082\u00b8W\u0004\u007f\u0006\u009a|\u001b\u00a3\u00d2\u00f1\u00c2\u0004\u00003\u008b\u00adog\u008d\u00fcg\u00f5C\u0010\u00b2,\u00ae\u00b0\u0097\u0087\\\u0090\u0097\u0010\u00c3o8)\u0018\u00ca"
                     .length();
                  c0 = ' ';
                  l1 = -1;
            }

            s1 = s.substring(++l1, l1 + c0);
            b0 = 0;
         }
      }
   }

   private static NumberFormatException b(NumberFormatException var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 30962;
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
            throw new RuntimeException("su/catlean/iq", exception);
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
         throw new RuntimeException("su/catlean/iq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
