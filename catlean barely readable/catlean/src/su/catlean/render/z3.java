package su.catlean.render;

import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

public final class z3 {
   @NotNull
   public static final z3 W;
   @NotNull
   private static final Map S;
   private static final long a = xf.a(-714827708865085550L, -6344577372718141838L, MethodHandles.lookup().lookupClass()).a(166088799249791L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private z3() {
   }

   @NotNull
   public final Map N() {
      return S;
   }

   public final void f(@NotNull PoseStack param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/z3.txt]
   }

   public final void P(@NotNull BlockPos param1, @NotNull Color param2, long param3, @NotNull Color param5, @NotNull yp param6, @NotNull p param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/z3.txt]
   }

   public final boolean l(long var1, @NotNull BlockPos var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"d">(8170, 691956063228169701L ^ var1));
      return S.keySet().stream().anyMatch(z3::q);
   }

   private static final boolean s(BlockPos var0, vh var1) {
      return Intrinsics.areEqual(var1.K(), var0);
   }

   private static final boolean q(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long i = a ^ 3556578119406L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int k = 0;
      String s = "\"\u00ccP\u00c0\u00901_z\u00c3F\u00d6\u009bd\u00b0#\u00f9\u0018 \u00e7\u0090\u00b7Y\u001f5\u0085\u007f*\u00af\u0098H\u00f0\u00a5\u0080\u00d9\u00db\u000e\u00a7q\u00e7\u00fe\u00f9 \u00d5\u00ee`8\u00ac\u0087\u00148\u00fb+lz\u00c7J\u00e1Vf\u00d0voZ?\u0004\u0012\u00b2\u00d7\u00d4I\u0091\u00aea\u00d8\u0018K\u00a8n\u0085\u00bal$\u0001\u00ac\u009a?\u0098?\u0002X\u0095+-y$r\u0005\u00c9b\u0018HH\u00bby\u00b7^\u00f6+\u00e0\u0091\u0086c\u0010\u0093\u009d\u00d7G\u00bd(\u00e3@\u0084\u00a7\u00a1";
      int l = "\"\u00ccP\u00c0\u00901_z\u00c3F\u00d6\u009bd\u00b0#\u00f9\u0018 \u00e7\u0090\u00b7Y\u001f5\u0085\u007f*\u00af\u0098H\u00f0\u00a5\u0080\u00d9\u00db\u000e\u00a7q\u00e7\u00fe\u00f9 \u00d5\u00ee`8\u00ac\u0087\u00148\u00fb+lz\u00c7J\u00e1Vf\u00d0voZ?\u0004\u0012\u00b2\u00d7\u00d4I\u0091\u00aea\u00d8\u0018K\u00a8n\u0085\u00bal$\u0001\u00ac\u009a?\u0098?\u0002X\u0095+-y$r\u0005\u00c9b\u0018HH\u00bby\u00b7^\u00f6+\u00e0\u0091\u0086c\u0010\u0093\u009d\u00d7G\u00bd(\u00e3@\u0084\u00a7\u00a1"
         .length();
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
                  astring[k++] = s2;
                  if ((i1 += c0) >= l) {
                     b = astring;
                     c = new String[7];
                     W = new z3();
                     S = new ConcurrentHashMap();
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[k++] = s2;
                  if ((i1 += c0) < l) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "\u00cb\u00f8p{\u001b0\u00ca]b,\u001b\u0080p\u00f7\u0097=\u00bbuWw\u00e0\u00d3\u0096\u00b9\u00c1\u000b\u0099\u0011[\u0002\u00c8\u0091\u0010\f0*\u00edHd\u00f4\u00ee\u00b3\u00f4D\u00ec\u0019\u0013\u00bb\u00aa";
                  l = "\u00cb\u00f8p{\u001b0\u00ca]b,\u001b\u0080p\u00f7\u0097=\u00bbuWw\u00e0\u00d3\u0096\u00b9\u00c1\u000b\u0099\u0011[\u0002\u00c8\u0091\u0010\f0*\u00edHd\u00f4\u00ee\u00b3\u00f4D\u00ec\u0019\u0013\u00bb\u00aa"
                     .length();
                  c0 = ' ';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 16946;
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
            throw new RuntimeException("su/catlean/z3", exception);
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
         throw new RuntimeException("su/catlean/z3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
