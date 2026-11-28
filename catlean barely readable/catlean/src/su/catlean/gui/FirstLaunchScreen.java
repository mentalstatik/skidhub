package su.catlean.gui;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;
import org.jetbrains.annotations.NotNull;
import su.catlean.game.z;
import su.catlean.render.vu;

public final class FirstLaunchScreen extends Screen {
   @NotNull
   private final z E;
   @NotNull
   private final vu y;
   @NotNull
   private final vu c;
   private static final long a = xf.a(-6040315428506798122L, 4402211644510997837L, MethodHandles.lookup().lookupClass()).a(200635722058444L);
   private static final String[] b;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   public FirstLaunchScreen(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 78109988477725L;
      long j1 = var1 ^ 79321430001859L;
      int j = (int)((var1 ^ 79321430001859L) >>> 32);
      int k = (int)((var1 ^ 79321430001859L) << 32 >>> 40);
      int l = (int)(j1 << 56 >>> 56);
      long i1 = var1 ^ 31943349945650L;
      super(Component.nullToEmpty(a<"y">(14890, 1021969687224398867L ^ var1)));
      this.E = new z(a<"y">(17615, 154441291110599415L ^ var1), i, b<"g">(32426, 1312590103685416050L ^ var1), b<"g">(10359, 5337606552135275169L ^ var1));
      this.y = new vu(
         0.0F,
         0.0F,
         100.0F,
         25.0F,
         j,
         k,
         t9.a.u(a<"y">(13470, 4067514259287980714L ^ var1), i1, new Object[0]),
         FirstLaunchScreen::C,
         0,
         null,
         (byte)l,
         null,
         0.0F,
         0.0F,
         b<"g">(11492, 6898095815624300086L ^ var1),
         null
      );
      this.c = new vu(
         0.0F,
         0.0F,
         100.0F,
         25.0F,
         j,
         k,
         t9.a.u(a<"y">(27841, 1427470461590004467L ^ var1), i1, new Object[0]),
         FirstLaunchScreen::u,
         0,
         null,
         (byte)l,
         null,
         0.0F,
         0.0F,
         b<"g">(23764, 2295270345456870913L ^ var1),
         null
      );
   }

   public void extractRenderState(@NotNull GuiGraphicsExtractor param1, int param2, int param3, float param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/FirstLaunchScreen.txt]
   }

   public boolean mouseClicked(@NotNull MouseButtonEvent var1, boolean var2) {
      long i = a ^ 82726262473436L;
      long j = i ^ 59865753114285L;
      Intrinsics.checkNotNullParameter(var1, a<"y">(20474, 6396797203609378559L ^ i));
      double d0 = var1.x();
      double d1 = var1.y();
      this.y.k((float)d0, (float)d1, j);
      this.c.k((float)d0, (float)d1, j);
      return super.mouseClicked(var1, var2);
   }

   public void onClose() {
   }

   private static final Unit C() {
      long i = a ^ 96595246430242L;
      String s = a<"y">(20552, 1901133921386036144L ^ i);
      Util.getPlatform().openUri(URI.create(s));
      return Unit.INSTANCE;
   }

   private static final Unit u() {
      long i = a ^ 71044273531459L;
      long j = i ^ 124956052920537L;
      lz.B(j).close();
      return Unit.INSTANCE;
   }

   static {
      long i1 = a ^ 73817926878407L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[14];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/FirstLaunchScreen/1.txt>";
      int l1 = 1196 /* encrypted table #0, raw/blobs/FirstLaunchScreen/0.txt */;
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
                     d = new String[14];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[10];
                     int j = 0;
                     String s = "\u0017\u00a9\u00da\u0006k\u0010\u0099'C\u0010\u00fc\u00c6\u0006\u00da\u00a6x\u00db\u0097\u00d2\u0084-\u0096\u0004\u00bc9\u00a9\u00d9\u00c8\u00c6\u00ea\u0098\u00d9M\u00ac\u0082/{[\u001f\u00f1/Tdw\u0094\u00b1\u00ff\u0084\u001e\u0080\u0004d\u0019%\u0083]\u00f3\u001b\u00cc\u00d6u\u001e+\u0012";
                     int k = "\u0017\u00a9\u00da\u0006k\u0010\u0099'C\u0010\u00fc\u00c6\u0006\u00da\u00a6x\u00db\u0097\u00d2\u0084-\u0096\u0004\u00bc9\u00a9\u00d9\u00c8\u00c6\u00ea\u0098\u00d9M\u00ac\u0082/{[\u001f\u00f1/Tdw\u0094\u00b1\u00ff\u0084\u001e\u0080\u0004d\u0019%\u0083]\u00f3\u001b\u00cc\u00d6u\u001e+\u0012"
                        .length();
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
                                    f = along;
                                    g = new Integer[10];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00ed\u0096\u0011\u009d$3{\u0090\u00d5@\u009f\u00b4\u0083\u00a0\u0083[";
                                 k = "\u00ed\u0096\u0011\u009d$3{\u0090\u00d5@\u009f\u00b4\u0083\u00a0\u0083[".length();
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

                  s1 = "\u008e\u00ba5\u0001*\u0016j\u00b1L\u0089\u00a8\u00dd\u00abs\u0098Q\u0003\u00be\u00d0\u00b1\u0087\u00a0\u008fm\u00c4\u00c7\u000f\u00e6\u0083\u00f6pm\u0016Dn\u00dc\u0085>\u00a4@\u0010p6\u00daF\u0005\u00ca\u0014\f&\u00bf\u00cd\u008f]/i\u00dd";
                  l1 = "\u008e\u00ba5\u0001*\u0016j\u00b1L\u0089\u00a8\u00dd\u00abs\u0098Q\u0003\u00be\u00d0\u00b1\u0087\u00a0\u008fm\u00c4\u00c7\u000f\u00e6\u0083\u00f6pm\u0016Dn\u00dc\u0085>\u00a4@\u0010p6\u00daF\u0005\u00ca\u0014\f&\u00bf\u00cd\u008f]/i\u00dd"
                     .length();
                  c0 = '(';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 30057;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/qm", exception);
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
         d[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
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
         throw new RuntimeException("su/catlean/qm" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 16779;
      if (g[i] == null) {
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
         long j = f[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])h.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/qm", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = k;
      }

      return g[i];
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
         throw new RuntimeException("su/catlean/qm" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
