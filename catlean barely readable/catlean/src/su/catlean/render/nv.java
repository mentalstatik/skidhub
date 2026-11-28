package su.catlean.render;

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
import kotlin.ranges.RangesKt;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public final class nv {
   @NotNull
   private final PlayerModel M;
   @NotNull
   private final AvatarRenderState r;
   @NotNull
   private Vec3 X;
   @NotNull
   private final Identifier v;
   private float W;
   private float A;
   @NotNull
   private Vec3 F;
   private static String[] k;
   private static final long a = xf.a(8485489887796494800L, -2624911763921397620L, MethodHandles.lookup().lookupClass()).a(190524302563739L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public nv(@NotNull PlayerModel var1, @NotNull AvatarRenderState var2, long var3, @NotNull Vec3 var5, @NotNull Identifier var6, float var7) {
      var3 = a ^ var3;
      Intrinsics.checkNotNullParameter(var1, a<"s">(28792, 3286715719662671064L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"s">(21257, 2006888132303337384L ^ var3));
      Intrinsics.checkNotNullParameter(var5, a<"s">(25151, 4373847577100748445L ^ var3));
      Intrinsics.checkNotNullParameter(var6, a<"s">(20586, 5662979337707861198L ^ var3));
      super();
      this.M = var1;
      String[] astring1 = xm.a<"m">(-6712602300986544182L, var3);
      this.r = var2;
      this.X = var5;
      this.v = var6;
      this.W = var7;
      String[] astring = astring1;
      this.A = this.W;
      this.F = this.X;
      if (astring == null) {
         int i = xm.a<"m">(-6711139195726850874L, var3);
         xm.a<"m">(++i, -6761758591363699907L, var3);
      }
   }

   @NotNull
   public final PlayerModel L() {
      return this.M;
   }

   @NotNull
   public final AvatarRenderState Y() {
      return this.r;
   }

   @NotNull
   public final Vec3 r() {
      return this.X;
   }

   public final void k(@NotNull Vec3 var1, int var2, short var3, short var4) {
      long i = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"s">(9504, 7479634786024348011L ^ i));
      this.X = var1;
   }

   @NotNull
   public final Identifier a() {
      return this.v;
   }

   public final float W() {
      return this.W;
   }

   public final void p(float var1) {
      this.W = var1;
   }

   public final boolean D(long param1, float param3, float param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/nv.txt]
   }

   public final float h(long var1) {
      var1 = a ^ var1;
      int i = (int)((var1 ^ 82100355531151L) >>> 56);
      long j = (var1 ^ 82100355531151L) << 8 >>> 8;
      String[] astring = xm.a<"m">(6151731119829932109L, var1);

      try {
         float f = RangesKt.coerceIn(sf.q.E(this.A, this.W, h3.M.I((byte)i, j)), 0.0F, 255.0F) / 255.0F;
         if (xm.a<"m">(6170408275082095339L, var1) != 0) {
            xm.a<"m">(new String[5], 6159523698971831962L, var1);
         }

         return f;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 6158187444613759732L, var1);
      }
   }

   @NotNull
   public final Vec3 l(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 3357673288505L;
      int j = (int)((var1 ^ 67705194331550L) >>> 56);
      long kx = (var1 ^ 67705194331550L) << 8 >>> 8;
      return h3.M.X(this.F, this.X, h3.M.I((byte)j, kx), i);
   }

   public static void p(String[] var0) {
      k = var0;
   }

   public static String[] j() {
      return k;
   }

   static {
      long l = a ^ 111611073980031L;
      String[] astring1 = new String[2];
      xm.a<"m">(astring1, 2620352911715901372L, l);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j = 0;
      String s = "\u00b7\u0016\u00cbO\u00c5nTibm<\u00ba\u00b1\u00f8\u001e\u0084\u0010\u00e6\u00c7\u00ec\u00e9E\u0089K\u00d0\u009d\u00fdV\"1\u00ean\u0002\u0010\u00c5H3rV;6\u00ae\u00b1\u00ad\u00c4\u00f26)L\u00b3";
      int kx = "\u00b7\u0016\u00cbO\u00c5nTibm<\u00ba\u00b1\u00f8\u001e\u0084\u0010\u00e6\u00c7\u00ec\u00e9E\u0089K\u00d0\u009d\u00fdV\"1\u00ean\u0002\u0010\u00c5H3rV;6\u00ae\u00b1\u00ad\u00c4\u00f26)L\u00b3"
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
                  astring[j++] = s2;
                  if ((i1 += c0) >= kx) {
                     b = astring;
                     c = new String[5];
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < kx) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "B\u00ad\u0013\u00ffp#\u008e_\u00bfG\u0005z\u00f3\r>\u00cf\u00100\u0002\u00b7\u0019-\u00e3~#Vc\n\u0080\n\u00ebkB";
                  kx = "B\u00ad\u0013\u00ffp#\u008e_\u00bfG\u0005z\u00f3\r>\u00cf\u00100\u0002\u00b7\u0019-\u00e3~#Vc\n\u0080\n\u00ebkB".length();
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 18358;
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
            throw new RuntimeException("su/catlean/nv", exception);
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
         throw new RuntimeException("su/catlean/nv" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
