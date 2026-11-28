package su.catlean.render;

import java.awt.Color;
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
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;

public final class m6 extends ed {
   @NotNull
   public static final m6 o;
   private static final long b = xf.a(-7520837473851662586L, 360285225394298345L, MethodHandles.lookup().lookupClass()).a(188985500598229L);
   private static final String[] d;
   private static final String[] f;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;

   private m6(long var1) {
      var1 = b ^ var1;
      long ix = var1 ^ 139249946243863L;
      super(ix, b<"f">(21206, 4441252691465467924L ^ var1));
   }

   @Override
   public void x(@NotNull GuiGraphicsExtractor param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/m6.txt]
   }

   @Override
   public void k(@NotNull GuiGraphicsExtractor var1, long var2) {
      long ix = var2 ^ 112968329704234L;
      long jx = var2 ^ 117203993428851L;
      long k = var2 ^ 77486025298389L;
      long k1 = var2 ^ 85290871704794L;
      int l = (int)((var2 ^ 85290871704794L) >>> 32);
      int i1 = (int)((var2 ^ 85290871704794L) << 32 >>> 48);
      int j1 = (int)(k1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, b<"f">(25739, 6048840242836050069L ^ var2));
      s6.n(l, (short)i1, (short)j1)
         .Z(var1, b<"f">(3352, 1491423383624612099L ^ var2), ix, this.a(k) + 33.0F, this.T(jx) + 0.5F, d<"h">(18341, 5648071563949603699L ^ var2));
   }

   private final void h(long var1, GuiGraphicsExtractor var3, float var4) {
      var1 = b ^ var1;
      long ix = var1 ^ 89570989437868L;
      long jx = var1 ^ 20045595204446L;
      long k = var1 ^ 124084971676224L;
      var3.pose().pushMatrix();
      sf sf = sf.q;
      Matrix3x2fStack matrix3x2fstack = var3.pose();
      Intrinsics.checkNotNullExpressionValue(matrix3x2fstack, b<"f">(32389, 7961700529867412154L ^ var1));
      Matrix3x2f matrix3x2f = (Matrix3x2f)matrix3x2fstack;
      LocalPlayer localplayer = lz.l(ix);
      Intrinsics.checkNotNull(localplayer, b<"f">(22190, 8937628434935839381L ^ var1));
      Identifier identifier = ((AbstractClientPlayer)localplayer).getSkin().body().texturePath();
      Intrinsics.checkNotNullExpressionValue(identifier, b<"f">(6119, 3899655031414733781L ^ var1));
      float fx = var4 + 3.0F;
      float f1 = this.T(jx) + 1.0F;
      Color color = Color.WHITE;
      Intrinsics.checkNotNullExpressionValue(Color.WHITE, b<"f">(16392, 6107252790506023989L ^ var1));
      sf.B(
         sf,
         matrix3x2f,
         identifier,
         fx,
         f1,
         24.0F,
         24.0F,
         color,
         null,
         null,
         k,
         null,
         0.125F,
         0.125F,
         0.25F,
         0.25F,
         false,
         d<"h">(27035, 439787339664035172L ^ var1),
         null
      );
      sf = sf.q;
      matrix3x2fstack = var3.pose();
      Intrinsics.checkNotNullExpressionValue(matrix3x2fstack, b<"f">(32389, 7961700529867412154L ^ var1));
      Matrix3x2f matrix3x2f1 = (Matrix3x2f)matrix3x2fstack;
      localplayer = lz.l(ix);
      Intrinsics.checkNotNull(localplayer, b<"f">(18194, 2874802109827869478L ^ var1));
      Identifier identifier1 = ((AbstractClientPlayer)localplayer).getSkin().body().texturePath();
      Intrinsics.checkNotNullExpressionValue(identifier1, b<"f">(14422, 7763531270220780654L ^ var1));
      fx = var4 + 1.0F;
      f1 = this.T(jx) - 1.0F;
      color = Color.WHITE;
      Intrinsics.checkNotNullExpressionValue(Color.WHITE, b<"f">(16392, 6107252790506023989L ^ var1));
      sf.B(
         sf,
         matrix3x2f1,
         identifier1,
         fx,
         f1,
         28.0F,
         28.0F,
         color,
         null,
         null,
         k,
         null,
         0.625F,
         0.125F,
         0.75F,
         0.25F,
         false,
         d<"h">(17836, 914085227973452112L ^ var1),
         null
      );
      var3.pose().popMatrix();
   }

   static {
      long l1 = b ^ 48654423540840L;
      long i2 = l1 ^ 118744543610642L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[15];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/m6/2.txt>";
      int k1 = 1821 /* encrypted table #0, raw/blobs/m6/0.txt */;
      char c0 = 16;
      int j2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j2, j2 + c0);
         int i3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (i3) {
               case 0:
                  astring[j1++] = s3;
                  if ((j2 += c0) >= k1) {
                     d = astring;
                     f = new String[15];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int jx = 0;
                     String s = "p\u00c84\u008a\u001b(\u00d7b\u00d7\u00bb\u00b4\u00f1yr\u001bFq\u00bc^\u0093\u008b\u00d5#\u001f";
                     int k = "p\u00c84\u008a\u001b(\u00d7b\u00d7\u00bb\u00b4\u00f1yr\u001bFq\u00bc^\u0093\u008b\u00d5#\u001f".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(i3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i3 = jx++;
                        long k2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = k2;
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
                           long l2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[i3] = l2;
                                 if (b0 >= k) {
                                    h = along;
                                    i = new Integer[5];
                                    o = new m6(i2);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i3] = l2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "c\u0017\u001fR\u00a08\u00af7V\u0088\u00e2O\u00bb\u009c\u0094\u00b2";
                                 k = "c\u0017\u001fR\u00a08\u00af7V\u0088\u00e2O\u00bb\u009c\u0094\u00b2".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i3 = jx++;
                           k2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j2 += c0) < k1) {
                     c0 = s1.charAt(j2);
                     continue label54;
                  }

                  s1 = "<encrypted string table #3 — raw/blobs/m6/3.txt>";
                  k1 = 708 /* encrypted table #1, raw/blobs/m6/1.txt */;
                  c0 = 136;
                  j2 = -1;
            }

            s2 = s1.substring(++j2, j2 + c0);
            i3 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < jx - 2) {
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

   private static String b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 10686;
      if (f[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/m6", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[ix].getBytes("ISO-8859-1");
         f[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return f[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = b(ix, jx);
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
         throw new RuntimeException("su/catlean/m6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 24951;
      if (i[ix] == null) {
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
         long jx = h[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])j.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/m6", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         i[ix] = k;
      }

      return i[ix];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = d(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/m6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
