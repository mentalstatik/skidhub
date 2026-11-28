package su.catlean.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;

public final class m4 extends ed {
   @NotNull
   public static final m4 k;
   @NotNull
   private static final BoolSetting h;
   private static final long b = xf.a(-9110387018721466955L, -4524009363284202173L, MethodHandles.lookup().lookupClass()).a(17422846383330L);
   private static final String[] d;
   private static final String[] f;
   private static final Map g = new HashMap(13);

   private m4(long var1) {
      var1 = b ^ var1;
      long i = var1 ^ 46627119901270L;
      super(i, b<"e">(4394, 7053593352494531711L ^ var1));
   }

   private final boolean X(long var1) {
      var1 = b ^ var1;
      long i = var1 ^ 60993589377738L;
      return (Boolean)h.p(this, i, H[0]);
   }

   @Override
   public void x(@NotNull GuiGraphicsExtractor var1, long var2) {
      long i = var2 ^ 32057407268791L;
      long j = var2 ^ 40677923215170L;
      long kx = var2 ^ 46309488385463L;
      long l = var2 ^ 42190858113446L;
      int j1 = xm.a<"m">(-3124559154043957855L, var2);
      Intrinsics.checkNotNullParameter(var1, b<"e">(24988, 2376394565886966648L ^ var2));
      int i1 = j1;

      label24: {
         label28: {
            try {
               if (i1 == 0 && !this.X(l)) {
                  break label28;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -3099055558691309494L, var2);
            }

            String s1 = b<"e">(21991, 7985562564667854593L ^ var2);
            Object[] aobject = new Object[]{(float)Math.rint(this.N(j) * gl.D.H()) * 0.1};
            String s3 = String.format(s1, Arrays.copyOf(aobject, aobject.length));
            Intrinsics.checkNotNullExpressionValue(s3, b<"e">(567, 8180413561193339098L ^ var2));
            s4 = s3 + b<"e">(27103, 290580668538090289L ^ var2);
            break label24;
         }

         String s2 = b<"e">(3860, 4863329591536948735L ^ var2);
         Object[] aobject1 = new Object[]{(float)Math.rint(this.l(kx) * gl.D.H()) * 0.1};
         String s5 = String.format(s2, Arrays.copyOf(aobject1, aobject1.length));
         Intrinsics.checkNotNullExpressionValue(s5, b<"e">(3907, 1477021435411043754L ^ var2));
         s4 = s5 + b<"e">(26060, 1200718159335653161L ^ var2);
      }

      String s = s4;
      this.U(var1, i, s);
   }

   private final float l(long var1) {
      var1 = b ^ var1;
      long i = var1 ^ 74492775010587L;

      try {
         if (lz.l(i).isFallFlying()) {
            return kk.Q.U() * 720.0F;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -1854211952501257485L, var1);
      }

      return kk.Q.D() * 720.0F;
   }

   private final float N(long var1) {
      var1 = b ^ var1;
      long i = var1 ^ 84805854665710L;

      try {
         if (lz.l(i).isFallFlying()) {
            return kk.Q.U() * 200.0F;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -1391178059548065786L, var1);
      }

      return kk.Q.D() * 200.0F;
   }

   static {
      long k1 = b ^ 73120988427978L;
      long l1 = k1 ^ 115730592921511L;
      long i2 = k1 ^ 90100663020785L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k1 << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[11];
      int i1 = 0;
      String s = "<encrypted string table #1 — raw/blobs/m4/1.txt>";
      int j1 = 770 /* encrypted table #0, raw/blobs/m4/0.txt */;
      char c0 = 16;
      int j2 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++j2, j2 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[i1++] = s2;
                  if ((j2 += c0) >= j1) {
                     d = astring;
                     f = new String[11];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int j = 1; j < 8; j++) {
                        abyte2[j] = (byte)(k1 << j * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long kx = -2790054308442210527L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(kx >>> 56),
                           (byte)(kx >>> 48),
                           (byte)(kx >>> 40),
                           (byte)(kx >>> 32),
                           (byte)(kx >>> 24),
                           (byte)(kx >>> 16),
                           (byte)(kx >>> 8),
                           (byte)kx
                        }
                     );
                     long k2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     long i = k2;
                     KProperty[] akproperty = new KProperty[]{
                        new PropertyReference1Impl(m4.class, b<"e">(24126, 8580413899630282896L ^ k1), b<"e">(25127, 5996682958445556879L ^ k1), 0)
                     };
                     H = akproperty;
                     k = new m4(i2);
                     h = SettingFactory.r(k, b<"e">(27827, 6557841532919265822L ^ k1), false, null, null, (int)i, l1, null);
                     return;
                  }

                  c0 = s.charAt(j2);
                  break;
               default:
                  astring[i1++] = s2;
                  if ((j2 += c0) < j1) {
                     c0 = s.charAt(j2);
                     continue label37;
                  }

                  s = "\u00b3\u0088\u0004\u00d4\u0011$;\u00ccA\u00cb\u00e1\u0089\u00d3zZ\u00c2\u0010\u0013Y\u0017\u00a9\u00a5}}8\u00f7\u00172\u00fc\u00a4\u00a3\r\u008d";
                  j1 = "\u00b3\u0088\u0004\u00d4\u0011$;\u00ccA\u00cb\u00e1\u0089\u00d3zZ\u00c2\u0010\u0013Y\u0017\u00a9\u00a5}}8\u00f7\u00172\u00fc\u00a4\u00a3\r\u008d"
                     .length();
                  c0 = 16;
                  j2 = -1;
            }

            s1 = s.substring(++j2, j2 + c0);
            b0 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 20330;
      if (f[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/m4", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[i].getBytes("ISO-8859-1");
         f[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return f[i];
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
         throw new RuntimeException("su/catlean/m4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
