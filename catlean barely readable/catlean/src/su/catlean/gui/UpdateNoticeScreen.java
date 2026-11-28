package su.catlean.gui;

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
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2fStack;
import su.catlean.render.vu;

public final class UpdateNoticeScreen extends Screen {
   @NotNull
   private final Identifier H;
   @NotNull
   private final vu R;
   @NotNull
   private final vu W;
   private static final long a = xf.a(6019080083675295300L, 7405302288783161757L, MethodHandles.lookup().lookupClass()).a(65510253131903L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public UpdateNoticeScreen(short var1, int var2, char var3) {
      long i = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long i2 = i ^ 6610537266671L;
      int j = (int)((i ^ 6610537266671L) >>> 32);
      int k = (int)((i ^ 6610537266671L) << 32 >>> 40);
      int l = (int)(i2 << 56 >>> 56);
      long i1 = i ^ 91440710938654L;
      i2 = i ^ 122558413866439L;
      int j1 = (int)((i ^ 122558413866439L) >>> 56);
      int k1 = (int)((i ^ 122558413866439L) << 8 >>> 32);
      int l1 = (int)(i2 << 40 >>> 40);
      super(Component.nullToEmpty(a<"r">(23863, 4700867679846599703L ^ i)));
      this.H = q4.f(a<"r">(14450, 4235832668155210069L ^ i), (byte)j1, k1, l1, a<"r">(18138, 8135370896740521976L ^ i));
      this.R = new vu(
         0.0F,
         0.0F,
         100.0F,
         25.0F,
         j,
         k,
         t9.a.u(a<"r">(9950, 5146029505753905149L ^ i), i1, new Object[0]),
         UpdateNoticeScreen::z,
         0,
         null,
         (byte)l,
         null,
         0.0F,
         0.0F,
         b<"q">(6054, 6867756684461392745L ^ i),
         null
      );
      this.W = new vu(
         0.0F,
         0.0F,
         100.0F,
         25.0F,
         j,
         k,
         t9.a.u(a<"r">(22685, 6141478250774858163L ^ i), i1, new Object[0]),
         UpdateNoticeScreen::v,
         0,
         null,
         (byte)l,
         null,
         0.0F,
         0.0F,
         b<"q">(6311, 7755656903988399209L ^ i),
         null
      );
   }

   public void extractRenderState(@NotNull GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      long i = a ^ 41032187157112L;
      long j = i ^ 8875390565144L;
      int k = (int)((i ^ 109191623413035L) >>> 56);
      long l = (i ^ 109191623413035L) << 8 >>> 8;
      long i1 = i ^ 115903337885667L;
      long j1 = i ^ 127359667049463L;
      long k1 = i ^ 82212190927409L;
      long l1 = i ^ 139497489926297L;
      long i2 = i ^ 128299461444137L;
      long j2 = i ^ 58982179042997L;
      long k2 = i ^ 65578499856999L;
      long l2 = i ^ 127861084693084L;
      long i3 = i ^ 35888207187378L;
      String s1 = xm.a<"m">(5279636022701981154L, i);
      Intrinsics.checkNotNullParameter(var1, a<"r">(20974, 6833932088790156905L ^ i));
      float f4 = this.width / 2.0F;
      float f5 = this.height / 2.0F;
      String s = s1;
      sf sf = sf.q;
      Matrix3x2fStack matrix3x2fstack6 = var1.pose();
      Intrinsics.checkNotNullExpressionValue(matrix3x2fstack6, a<"r">(22638, 7933707493631954915L ^ i));
      float f13 = this.width;
      float f14 = this.height;
      Color[] acolor = new Color[]{new Color(b<"q">(13783, 6044331358908049333L ^ i))};
      float fx = f14;
      float f1 = f13;
      float f2 = 0.0F;
      float f3 = 0.0F;
      Matrix3x2fStack matrix3x2fstack = matrix3x2fstack6;
      sf.x((byte)k, matrix3x2fstack, f3, f2, l, f1, fx, acolor);
      float f6 = s6.u(i1).z(a<"r">(23005, 7697519297229950557L ^ i), j) / 2.0F;

      label27: {
         label31: {
            label25: {
               try {
                  k4 k4x = s6.u(i1);
                  String s3 = a<"r">(25728, 6506435764717925124L ^ i);
                  f13 = f4 - f6;
                  f14 = f5 - 94.0F;
                  Color color10 = Color.GRAY;
                  Intrinsics.checkNotNullExpressionValue(Color.GRAY, a<"r">(17888, 1370345321963590246L ^ i));
                  k4x.E(var1, l1, s3, f13, f14, color10);
                  k4 k4x = s6.u(i1);
                  s3 = StringsKt.dropLast(a<"r">(25728, 6506435764717925124L ^ i), 3 - (int)(4 * (lz.S() % 1200.0 / 1200.0)));
                  f13 = f4 - f6;
                  f14 = f5 - 94.0F;
                  color10 = Color.WHITE;
                  Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"r">(2847, 1455660186022042780L ^ i));
                  k4x.E(var1, l1, s3, f13, f14, color10);
                  k4 k4xx = s6.u(i1);
                  String s2 = t9.a.u(a<"r">(29390, 6948287950441227585L ^ i), j2, new Object[0]);
                  f14 = f5 - 10.0F;
                  sf sfx = sf.q;
                  Color color11 = Color.WHITE;
                  Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"r">(3052, 3377716765471923309L ^ i));
                  k4xx.B(var1, s2, f4, l2, f14, sfx.x(j1, color11, 0.5F));
                  if (s == null) {
                     break label25;
                  }

                  if (Intrinsics.areEqual(p1.o.E(), p1.o.V())) {
                     break label31;
                  }
               } catch (NumberFormatException numberformatexception) {
                  throw xm.a<"m">(numberformatexception, 5311809830607148729L, i);
               }

               float f7 = f4 - 85.0F;
               float f10 = f5 - 108.0F;
               Color color12 = Color.WHITE;
               Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"r">(3052, 3377716765471923309L ^ i));
               Color color13 = Color.WHITE;
               Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"r">(3052, 3377716765471923309L ^ i));
               Matrix3x2fStack matrix3x2fstack7 = var1.pose();
               Identifier identifier = g4.N.Z(hk.O(p1.o.E(), 0, true, 1, null, i2), i3);
               Matrix3x2fStack matrix3x2fstack1 = matrix3x2fstack7;
               Color color = color13;
               Color color3 = color12;
               wy.P(f7, f10, 65.0F, 65.0F, 32.5F, 2.0F, 0.0F, 1.0F, k2, color3, color, matrix3x2fstack1, identifier);
            }

            if (s != null) {
               break label27;
            }

            int j3 = xm.a<"m">(5327169289928521383L, i);
            xm.a<"m">(++j3, 5323937451166449910L, i);
         }

         float f8 = f4 - 85.0F;
         float f11 = f5 - 108.0F;
         Color color6 = Color.WHITE;
         Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"r">(3052, 3377716765471923309L ^ i));
         Color color8 = Color.WHITE;
         Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"r">(3052, 3377716765471923309L ^ i));
         Matrix3x2fStack matrix3x2fstack4 = var1.pose();
         Identifier identifier1 = g4.N.Z(a<"r">(27147, 1630549207721688449L ^ i), i3);
         Matrix3x2fStack matrix3x2fstack2 = matrix3x2fstack4;
         Color color1 = color8;
         Color color4 = color6;
         wy.P(f8, f11, 65.0F, 65.0F, 32.5F, 2.0F, 0.0F, 1.0F, k2, color4, color1, matrix3x2fstack2, identifier1);
      }

      float f9 = f4 + b<"q">(8215, 2943230582676419185L ^ i);
      float f12 = f5 - b<"q">(16687, 5201101243598672712L ^ i);
      Color color7 = Color.WHITE;
      Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"r">(3052, 3377716765471923309L ^ i));
      Color color9 = Color.WHITE;
      Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"r">(3052, 3377716765471923309L ^ i));
      Matrix3x2fStack matrix3x2fstack5 = var1.pose();
      Identifier identifier2 = this.H;
      Matrix3x2fStack matrix3x2fstack3 = matrix3x2fstack5;
      Color color2 = color9;
      Color color5 = color7;
      wy.P(f9, f12, 65.0F, 65.0F, 32.5F, 2.0F, 0.0F, 1.0F, k2, color5, color2, matrix3x2fstack3, identifier2);
      this.W.P(f4 - 110.0F, k1, f5 + 40.0F, var2, var3, var1);
      this.R.P(f4 + 10.0F, k1, f5 + 40.0F, var2, var3, var1);
   }

   public boolean mouseClicked(@NotNull MouseButtonEvent var1, boolean var2) {
      long i = a ^ 123369458979035L;
      long j = i ^ 136235731267769L;
      Intrinsics.checkNotNullParameter(var1, a<"r">(12243, 5840941104058446578L ^ i));
      double d0 = var1.x();
      double d1 = var1.y();
      this.R.k((float)d0, (float)d1, j);
      this.W.k((float)d0, (float)d1, j);
      return super.mouseClicked(var1, var2);
   }

   private static final Unit z() {
      long i = a ^ 112117344349967L;
      long j = i ^ 37781768726918L;
      long j1 = i ^ 93236390688282L;
      int k = (int)((i ^ 93236390688282L) >>> 32);
      int l = (int)((i ^ 93236390688282L) << 32 >>> 48);
      int i1 = (int)(j1 << 48 >>> 48);
      Unknown1.J.S(true, k, (short)l, i1);
      lz.B(j).gui.setScreen((Screen)(new TitleScreen()));
      return Unit.INSTANCE;
   }

   private static final Unit v() {
      long i = a ^ 101179219660644L;
      long j = i ^ 30378403203565L;
      long j1 = i ^ 120059586123377L;
      int k = (int)((i ^ 120059586123377L) >>> 32);
      int l = (int)((i ^ 120059586123377L) << 32 >>> 48);
      int i1 = (int)(j1 << 48 >>> 48);
      Unknown1.J.S(false, k, (short)l, i1);
      lz.B(j).gui.setScreen((Screen)(new TitleScreen()));
      return Unit.INSTANCE;
   }

   static {
      long i1 = a ^ 83828163400472L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[15];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/UpdateNoticeScreen/1.txt>";
      int l1 = 1608 /* encrypted table #0, raw/blobs/UpdateNoticeScreen/0.txt */;
      char c0 = 16;
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     b = astring;
                     c = new String[15];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int j = 0;
                     String s = "\u0002H\u0014\u000e\u00b5\u0087\u001b.\u00be\u008c\u000b\u00dcN\u00d6\n\u00eb\u00dc\u00c1\u00e49&\u00fa\u008b\u00c4";
                     int k = "\u0002H\u0014\u000e\u00b5\u0087\u001b.\u00be\u008c\u000b\u00dcN\u00d6\n\u00eb\u00dc\u00c1\u00e49&\u00fa\u008b\u00c4".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = j++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j2;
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
                           long k2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= k) {
                                    e = along;
                                    f = new Integer[5];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\f\u00f6\u00a8\u0090\u00d5D\u00ad\u00c6{\u00cd\u0096\u001e \u00c9\f\u00ba";
                                 k = "\f\u00f6\u00a8\u0090\u00d5D\u00ad\u00c6{\u00cd\u0096\u001e \u00c9\f\u00ba".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = j++;
                           j2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u00a6Z/2\u001c`=n\u001b\u00ca0rci\u00a6<(\u00c5\u00ef\u00e31\u00f5\u00a4\u0018VF\u009fp\u0090\u0082+(sZU\u0016 [=\u00c0\u008bv\u00c3\u00d0\u00a0\u008b\u0084\u00ce\u009d\u0012N\u00e0\u00a6\u00b9\\\u0094\u00f0";
                  l1 = "\u00a6Z/2\u001c`=n\u001b\u00ca0rci\u00a6<(\u00c5\u00ef\u00e31\u00f5\u00a4\u0018VF\u009fp\u0090\u0082+(sZU\u0016 [=\u00c0\u008bv\u00c3\u00d0\u00a0\u008b\u0084\u00ce\u009d\u0012N\u00e0\u00a6\u00b9\\\u0094\u00f0"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 8028;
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
            throw new RuntimeException("su/catlean/oi", exception);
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
         throw new RuntimeException("su/catlean/oi" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 6843;
      if (f[i] == null) {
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
         long j = e[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])g.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/oi", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = k;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/oi" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
