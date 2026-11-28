package su.catlean.game;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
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

public final class iw extends i3 {
   @NotNull
   public static final iw x;
   private static final long a = xf.a(-7832412574392750888L, 391080018344651925L, MethodHandles.lookup().lookupClass()).a(144696522927659L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);

   private iw(int var1, int var2, byte var3) {
      long i = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ a;
      long j = i ^ 20529786026928L;
      super(j, b<"h">(17934, 4587730272576874492L ^ i));
   }

   @Override
   public void P(@NotNull LiteralArgumentBuilder var1, long var2) {
      long i = var2 ^ 17553682396431L;
      long j = var2 ^ 106385283049875L;
      Intrinsics.checkNotNullParameter(var1, b<"h">(22920, 5353911530293451444L ^ var2));
      var1.then(this.y(b<"h">(22591, 7812079525827926784L ^ var2), i).executes(iw::T));
      var1.then(this.y(b<"h">(32564, 4554624315156265994L ^ var2), i).then(this.i(j, b<"h">(20739, 3073705016938943038L ^ var2), cf.D.o()).executes(iw::k)));
      var1.then(this.y(b<"h">(32048, 4694564246755900938L ^ var2), i).then(this.i(j, b<"h">(20739, 3073705016938943038L ^ var2), g9.y.w()).executes(iw::J)));
      var1.then(this.y(b<"h">(24120, 3830900770540608779L ^ var2), i).executes(iw::D));
      var1.executes(iw::h);
   }

   private static final int T(CommandContext var0) {
      long i = a ^ 95271045508494L;
      long j = i ^ 15306722425626L;
      long k = (i ^ 30549745089983L) >>> 16;
      int l = (int)((i ^ 30549745089983L) << 48 >>> 48);
      long i1 = i ^ 46196232701480L;
      fo.k.J(k, (short)l);
      x.a(j, t9.a.u(b<"h">(16460, 100176588960538860L ^ i), i1, new Object[0]));
      return 1;
   }

   private static final int k(CommandContext var0) {
      long i = a ^ 5687413364812L;
      long j = i ^ 103774720052952L;
      long k = i ^ 133632917877738L;
      long l = i ^ 123755111475279L;
      String s = (String)var0.getArgument(b<"h">(20739, 3073666719530140776L ^ i), String.class);
      fo fo = fo.k;
      Intrinsics.checkNotNull(s);
      fo.F(s, l);
      iw iw = x;
      t9 t9 = t9.a;
      String s1 = b<"h">(10157, 5419219119171318476L ^ i);
      Object[] aobject = new Object[]{s};
      iw.a(j, t9.u(s1, k, aobject));
      return 1;
   }

   private static final int J(CommandContext var0) {
      long i = a ^ 62802869900521L;
      long j = i ^ 108111672361597L;
      long k = i ^ 17016884986550L;
      long l = i ^ 76671811665743L;
      String s = (String)var0.getArgument(b<"h">(16565, 5921860970592557427L ^ i), String.class);
      fo fo = fo.k;
      Intrinsics.checkNotNull(s);
      fo.E(s, k);
      iw iw = x;
      t9 t9 = t9.a;
      String s1 = b<"h">(22603, 2483798518803251592L ^ i);
      Object[] aobject = new Object[]{s};
      iw.a(j, t9.u(s1, l, aobject));
      return 1;
   }

   private static final int D(CommandContext param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/iw.txt]
   }

   private static final int h(CommandContext var0) {
      long i = a ^ 50124417182494L;
      long j = i ^ 130684497116554L;
      x.a(j, ChatFormatting.RED.toString() + b<"h">(28057, 8427346154401532838L ^ i));
      return 1;
   }

   static {
      long l = a ^ 4134668474572L;
      long i2 = l ^ 70193524597202L;
      int i1 = (int)((l ^ 70193524597202L) >>> 32);
      int j1 = (int)((l ^ 70193524597202L) << 32 >>> 40);
      int k1 = (int)(i2 << 56 >>> 56);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[16];
      int j = 0;
      String s = "<encrypted string table #1 — raw/blobs/iw/1.txt>";
      int k = 1924 /* encrypted table #0, raw/blobs/iw/0.txt */;
      char c0 = '(';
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
                     g = new String[16];
                     x = new iw(i1, j1, (byte)k1);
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

                  s = "\u00cf\u000e\tKE\u00ae\u0088\b\u00a8Y\u00a6\u00ad\u0082V\u0085\u00d6\"\u00fb\u00a5\u00d4\u00a0X\u0005\u00c2VO\u00ae\u00b6\u00d6\u00a8a\u00a4\u00f1W\u00f1\u00a4}[Q?\u0010\u00073&\u00dc\r/Qyt\u0089\u00d9\u00c6\u00ca\u0003\u00f7u";
                  k = "\u00cf\u000e\tKE\u00ae\u0088\b\u00a8Y\u00a6\u00ad\u0082V\u0085\u00d6\"\u00fb\u00a5\u00d4\u00a0X\u0005\u00c2VO\u00ae\u00b6\u00d6\u00a8a\u00a4\u00f1W\u00f1\u00a4}[Q?\u0010\u00073&\u00dc\r/Qyt\u0089\u00d9\u00c6\u00ca\u0003\u00f7u"
                     .length();
                  c0 = '(';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 6371;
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
            throw new RuntimeException("su/catlean/iw", exception);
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
         throw new RuntimeException("su/catlean/iw" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
