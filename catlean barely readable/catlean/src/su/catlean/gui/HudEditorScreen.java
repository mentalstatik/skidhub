package su.catlean.gui;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import su.catlean.model.ch;
import su.catlean.render.t_;

public final class HudEditorScreen extends Screen {
   @NotNull
   public static final HudEditorScreen m;
   @NotNull
   private static final ch h;
   private static float y;
   private static float U;
   private static float I;
   private static float P;
   private static boolean j;
   private static float d;
   private static float A;
   private static boolean n;
   private static boolean Y;
   @NotNull
   private static ArrayList K;
   private static int w;
   private static final long a = xf.a(-1294304738054034579L, -2056021397191057916L, MethodHandles.lookup().lookupClass()).a(220414008735337L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;

   private HudEditorScreen(long var1) {
      var1 = a ^ var1;
      super(Component.nullToEmpty(a<"z">(2071, 4765197082656834898L ^ var1)));
   }

   public void extractRenderState(@NotNull GuiGraphicsExtractor param1, int param2, int param3, float param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HudEditorScreen.txt]
   }

   public boolean mouseClicked(@NotNull MouseButtonEvent var1, boolean var2) {
      long ix = a ^ 116808742398836L;
      long jx = ix ^ 123948892865147L;
      long k = ix ^ 136111833195201L;
      Intrinsics.checkNotNullParameter(var1, a<"z">(1299, 3446058746222531151L ^ ix));
      double d0 = var1.x();
      double d1 = var1.y();
      String[] astring1 = xm.a<"m">(-5457028778833436352L, ix);
      int l = var1.button();
      o5.k.B(d0, k, d1, l);
      j = true;
      d = (float)d0;
      A = (float)d1;
      Y = n;
      y = (float)d0 - I;
      String[] astring = astring1;
      U = (float)d1 - P;
      Iterable iterable = K;
      boolean flag = false;

      for (Object object : iterable) {
         t_ t_ = (t_)object;
         boolean flag1 = false;

         try {
            t_.N(d0, d1, jx);
            if (astring != null && astring != null) {
               continue;
            }
            break;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, -5390176372721995484L, ix);
         }
      }

      try {
         boolean flag2 = super.mouseClicked(var1, var2);
         if (xm.a<"m">(-5472043440384966124L, ix) == 0) {
            xm.a<"m">(new String[2], -5447797401984417734L, ix);
         }

         return flag2;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -5390176372721995484L, ix);
      }
   }

   public boolean mouseReleased(@NotNull MouseButtonEvent var1) {
      long ix = a ^ 2870965803221L;
      long jx = ix ^ 63540454105413L;
      Intrinsics.checkNotNullParameter(var1, a<"z">(8420, 5705021681558881307L ^ ix));
      double d0 = var1.x();
      double d1 = var1.y();
      int k = var1.button();
      j = false;
      Y = false;
      o5.k.U(d0, d1, k, jx);
      return super.mouseReleased(var1);
   }

   public boolean charTyped(@NotNull CharacterEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/HudEditorScreen.txt]
   }

   public boolean isPauseScreen() {
      return false;
   }

   public void extractBackground(@NotNull GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      long ix = a ^ 13670328633865L;
      Intrinsics.checkNotNullParameter(var1, a<"z">(28453, 1797482596513470727L ^ ix));
   }

   static {
      long k2 = a ^ 119216544479370L;
      long l2 = k2 ^ 137240669558614L;
      long i3 = k2 ^ 61264431234857L;
      long j3 = k2 ^ 99014125570786L;
      xm.a<"m">(0, -6346692212593815941L, k2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k2 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[13];
      int i2 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/HudEditorScreen/1.txt>";
      int j2 = 1008 /* encrypted table #0, raw/blobs/HudEditorScreen/0.txt */;
      char c0 = 16;
      int k3 = -1;

      label76:
      while (true) {
         String s2 = s1.substring(++k3, k3 + c0);
         int k4 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte3).intern();
            switch (k4) {
               case 0:
                  astring[i2++] = s3;
                  if ((k3 += c0) >= j2) {
                     b = astring;
                     c = new String[13];
                     i = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int l = 1; l < 8; l++) {
                        abyte4[l] = (byte)(k2 << l * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int i1 = 0;
                     String s = "l\r@U\u00eb\u00a0m\u0002\u001aX`h\u00ba\u0007\u00c6Y";
                     int j1 = "l\r@U\u00eb\u00a0m\u0002\u001aX`h\u00ba\u0007\u00c6Y".length();
                     byte b0 = 0;

                     label58:
                     while (true) {
                        k4 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(k4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k4 = i1++;
                        long l3 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long k1 = l3;
                           byte[] abyte2 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(k1 >>> 56),
                                 (byte)(k1 >>> 48),
                                 (byte)(k1 >>> 40),
                                 (byte)(k1 >>> 32),
                                 (byte)(k1 >>> 24),
                                 (byte)(k1 >>> 16),
                                 (byte)(k1 >>> 8),
                                 (byte)k1
                              }
                           );
                           long j4 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along1[k4] = j4;
                                 if (b0 >= j1) {
                                    f = along;
                                    g = new Integer[4];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int jx = 1; jx < 8; jx++) {
                                       abyte4[jx] = (byte)(k2 << jx * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long k = 1146875995444991964L;
                                    byte[] abyte = cipher.doFinal(
                                       new byte[]{
                                          (byte)(k >>> 56),
                                          (byte)(k >>> 48),
                                          (byte)(k >>> 40),
                                          (byte)(k >>> 32),
                                          (byte)(k >>> 24),
                                          (byte)(k >>> 16),
                                          (byte)(k >>> 8),
                                          (byte)k
                                       }
                                    );
                                    long i4 = (abyte[0] & 255L) << 56
                                       | (abyte[1] & 255L) << 48
                                       | (abyte[2] & 255L) << 40
                                       | (abyte[3] & 255L) << 32
                                       | (abyte[4] & 255L) << 24
                                       | (abyte[5] & 255L) << 16
                                       | (abyte[6] & 255L) << 8
                                       | abyte[7] & 255L;
                                    byte b2 = -1;
                                    long ix = i4;
                                    m = new HudEditorScreen(l2);
                                    h = new ch(j3, yr.OUT_QUINT, ix);
                                    I = -1.0F;
                                    P = -1.0F;
                                    d = -1.0F;
                                    A = -1.0F;
                                    K = new ArrayList();
                                    Iterable iterable = yu.s.l();
                                    boolean flag = false;

                                    for (Object object : iterable) {
                                       ed ed = (ed)object;
                                       boolean flag1 = false;
                                       K.add(new t_(ed, i3));
                                    }

                                    return;
                                 }
                                 break;
                              default:
                                 along1[k4] = j4;
                                 if (b0 < j1) {
                                    continue label58;
                                 }

                                 s = "x7h,Q\u00b1\u00f8\u0013\u00ee|2\u00e3(\u00fd\u00c8\u0015";
                                 j1 = "x7h,Q\u00b1\u00f8\u0013\u00ee|2\u00e3(\u00fd\u00c8\u0015".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte1 = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k4 = i1++;
                           l3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           b3 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(k3);
                  break;
               default:
                  astring[i2++] = s3;
                  if ((k3 += c0) < j2) {
                     c0 = s1.charAt(k3);
                     continue label76;
                  }

                  s1 = "\u00ab)fYqWY+\u00c7~\u00cd\u00f7v>\u00d4\u001d\u00a2\u00d5\u0015|`\u00bdV_\u0083\u00c0\u00c0q/\u001e\u00945\u000fd\u0017\u0095\u0016b\u00aeS\u00c5\u000e'\u00bb5\u009a]q 1T\u00f55\u00efY\u00f2\u00f6L\u0094\u008e\u00bb\u0083eY\u00f6\u009eJ\u00c6\u00ec\u0016\u00da\u00eeb\u0099\u00a5\u000bn\u00c9\u0004O\u00c9";
                  j2 = "\u00ab)fYqWY+\u00c7~\u00cd\u00f7v>\u00d4\u001d\u00a2\u00d5\u0015|`\u00bdV_\u0083\u00c0\u00c0q/\u001e\u00945\u000fd\u0017\u0095\u0016b\u00aeS\u00c5\u000e'\u00bb5\u009a]q 1T\u00f55\u00efY\u00f2\u00f6L\u0094\u008e\u00bb\u0083eY\u00f6\u009eJ\u00c6\u00ec\u0016\u00da\u00eeb\u0099\u00a5\u000bn\u00c9\u0004O\u00c9"
                     .length();
                  c0 = '0';
                  k3 = -1;
            }

            s2 = s1.substring(++k3, k3 + c0);
            k4 = 0;
         }
      }
   }

   public static void B(int var0) {
      w = var0;
   }

   public static int x() {
      return w;
   }

   public static int R() {
      int ix = x();

      try {
         return ix == 0 ? 44 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 25242;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/mp", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
         c[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = a(ix, jx);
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
         throw new RuntimeException("su/catlean/mp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 17591;
      if (g[ix] == null) {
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
         long jx = f[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])i.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/mp", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[ix] = k;
      }

      return g[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = b(ix, jx);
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
         throw new RuntimeException("su/catlean/mp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
