package su.catlean.world;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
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
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.i3;

public final class ir extends i3 {
   @NotNull
   public static final ir p;
   private static final long a = xf.a(-8162058839622151836L, 3793701245911235134L, MethodHandles.lookup().lookupClass()).a(19971642092606L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);

   private ir(int var1, long var2) {
      long i = ((long)var1 << 32 | var2 << 32 >>> 32) ^ a;
      long j = i ^ 1259561821150L;
      super(j, b<"j">(14560, 4529659398684570395L ^ i));
   }

   @Override
   public void P(@NotNull LiteralArgumentBuilder var1, long var2) {
      long i = var2 ^ 17553682396431L;
      long j = var2 ^ 106385283049875L;
      Intrinsics.checkNotNullParameter(var1, b<"j">(29131, 3366808151485513874L ^ var2));
      var1.then(this.y(b<"j">(1776, 1526366621016782765L ^ var2), i).executes(ir::m));
      IntegerArgumentType integerargumenttype = IntegerArgumentType.integer();
      Intrinsics.checkNotNullExpressionValue(integerargumenttype, b<"j">(22276, 8457377291218658908L ^ var2));
      RequiredArgumentBuilder requiredargumentbuilder = this.i(j, "x", (ArgumentType)integerargumenttype);
      IntegerArgumentType integerargumenttype1 = IntegerArgumentType.integer();
      Intrinsics.checkNotNullExpressionValue(integerargumenttype1, b<"j">(17864, 2959486859283051670L ^ var2));
      var1.then(requiredargumentbuilder.then(this.i(j, "z", (ArgumentType)integerargumenttype1).executes(ir::D)));
      var1.executes(ir::p);
   }

   private static final int m(CommandContext var0) {
      vc.r.M(null);
      return 1;
   }

   private static final int D(CommandContext var0) {
      Integer integer = (Integer)var0.getArgument("x", int.class);
      Integer integer1 = (Integer)var0.getArgument("z", int.class);
      vc vc = vc.r;
      Intrinsics.checkNotNull(integer);
      int i = integer;
      Intrinsics.checkNotNull(integer1);
      vc.M(new BlockPos(i, 0, integer1));
      return 1;
   }

   private static final int p(CommandContext var0) {
      long i = a ^ 80324447438602L;
      long j = i ^ 123911310182934L;
      p.a(j, b<"j">(15861, 4282091700200250929L ^ i));
      return 1;
   }

   static {
      long l = a ^ 58581541706173L;
      int i1 = (int)((l ^ 29535411566797L) >>> 32);
      long j1 = (l ^ 29535411566797L) << 32 >>> 32;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int j = 0;
      String s = "\u00cf\u0089\u0013;\r!\u00b5\u00ec\u00cd\u009f\u009eu,\u00c65\u00f0 \u00ad0&\u00e6\u0007\u00d0\u00ac\u0011{\u000b\u009f\u0082\u00166\u00a5\u008f\u00e6a\u00baT\u00b5\u00e1\u0002D\u00ed\\\u008f\u008c\u0015\u001a\u00c2\u00cb\u0010y\u00da\u00e5\u008d|dB\u00c1\u00a2\u008e\u00eb\u008f_\u008f\u007f\u00b5\u0018\u00cc\u00b0\u00b8\u0018\u008f\u00abI\u0000\u0002Bv%\u0081J\u00ed\u0010\u001flu\u00ca\u0005\u009e>1";
      int k = "\u00cf\u0089\u0013;\r!\u00b5\u00ec\u00cd\u009f\u009eu,\u00c65\u00f0 \u00ad0&\u00e6\u0007\u00d0\u00ac\u0011{\u000b\u009f\u0082\u00166\u00a5\u008f\u00e6a\u00baT\u00b5\u00e1\u0002D\u00ed\\\u008f\u008c\u0015\u001a\u00c2\u00cb\u0010y\u00da\u00e5\u008d|dB\u00c1\u00a2\u008e\u00eb\u008f_\u008f\u007f\u00b5\u0018\u00cc\u00b0\u00b8\u0018\u008f\u00abI\u0000\u0002Bv%\u0081J\u00ed\u0010\u001flu\u00ca\u0005\u009e>1"
         .length();
      char c0 = 16;
      int k1 = -1;

      label27:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((k1 += c0) >= k) {
                     f = astring;
                     g = new String[6];
                     p = new ir(i1, j1);
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((k1 += c0) < k) {
                     c0 = s.charAt(k1);
                     continue label27;
                  }

                  s = "\u00b8\u00b0\u0007\u009f\u00dbpS\u00d9\u000e\u0092m\u00839\u0083\u0087\u00f2\u0018+\u0005\u0015\u0084n\u00b4\u00ae\u0097\u00a0o\u00ae*i\u0095,w\u00bdH^\u000e\b\u00ae~\u00e5";
                  k = "\u00b8\u00b0\u0007\u009f\u00dbpS\u00d9\u000e\u0092m\u00839\u0083\u0087\u00f2\u0018+\u0005\u0015\u0084n\u00b4\u00ae\u0097\u00a0o\u00ae*i\u0095,w\u00bdH^\u000e\b\u00ae~\u00e5"
                     .length();
                  c0 = 16;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 27273;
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
            throw new RuntimeException("su/catlean/ir", exception);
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
         throw new RuntimeException("su/catlean/ir" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
