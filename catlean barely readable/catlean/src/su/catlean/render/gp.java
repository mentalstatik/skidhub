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
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import su.catlean.gui.widget.GuiComponent;
import su.catlean.model.ch;
import su.catlean.model.o;

public final class gp extends GuiComponent {
   @NotNull
   private ve K;
   @NotNull
   private final ch m;
   private static int f;
   private static final long a = xf.a(-822094075520721992L, 1548653172450153180L, MethodHandles.lookup().lookupClass()).a(69554129940783L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] g;
   private static final Map h;
   private static final long i;

   public gp(@NotNull ve var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 128111290788048L;
      Intrinsics.checkNotNullParameter(var1, a<"w">(21121, 3663447452865729521L ^ var2));
      super();
      this.K = var1;
      this.m = new ch(ix, yr.OUT_QUINT, i);
   }

   @NotNull
   public final ve v() {
      return this.K;
   }

   public final void b(@NotNull ve var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"w">(8674, 5382593500797934578L ^ var2));
      this.K = var1;
   }

   @Override
   public void W(@NotNull GuiGraphicsExtractor param1, long param2, float param4, float param5, float param6, float param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/gp.txt]
   }

   @Override
   public boolean j(float var1, long var2, float var4, int var5) {
      return false;
   }

   public static void y(int var0) {
      f = var0;
   }

   public static int f() {
      return f;
   }

   public static int X() {
      int ix = f();

      try {
         return ix == 0 ? 92 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long j2 = a ^ 55947819179093L;
      xm.a<"m">(10, -8098886776168835733L, j2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k1 = 1; k1 < 8; k1++) {
         abyte4[k1] = (byte)(j2 << k1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int l1 = 0;
      String s1 = "\u00c3\u00f0\u0017\u00c3'\u00fb\u0085i\u0087\u00bc\u00df0\u009c\u00c1\u0084\u0093\u0010\t\u009a\u00bc\u00fb\u00ba1A\u000b\u0012\u000e\u00f7p\u00ccL\u00d3\u00f8\u0010\u0092[\u008bw\u00e3\u00db\u0086\u0013\u00e2\u00a5\u00a2\u00f3M\u00e8\u00a7\u00d5 \u00e2\u00f6\u001b`q~\" \n\u00a1\u0083\u00f9\u0091@o\u00a0\u0083\u00fft}\u0096\u00cc\u0097\u0080\u00e2\u00ba\u0013^l\u00a3C\u00d4\u0010t|\u00c1\u0007\u0018\u00be\u00e5J\u00f2h\u0003\u00af\u000f2\u0096\u00fa\u0010Xw\u00b0U~\u00db\u00e0\u0085v\u0099o\u00a1\u00b1\u00cfSj\u0010e\u0082\u00af\u00ebe\u00d4\u00df\u00cbS\u008f\u00a2\u001bN\u00d9\u0082\u009a";
      int i2 = "\u00c3\u00f0\u0017\u00c3'\u00fb\u0085i\u0087\u00bc\u00df0\u009c\u00c1\u0084\u0093\u0010\t\u009a\u00bc\u00fb\u00ba1A\u000b\u0012\u000e\u00f7p\u00ccL\u00d3\u00f8\u0010\u0092[\u008bw\u00e3\u00db\u0086\u0013\u00e2\u00a5\u00a2\u00f3M\u00e8\u00a7\u00d5 \u00e2\u00f6\u001b`q~\" \n\u00a1\u0083\u00f9\u0091@o\u00a0\u0083\u00fft}\u0096\u00cc\u0097\u0080\u00e2\u00ba\u0013^l\u00a3C\u00d4\u0010t|\u00c1\u0007\u0018\u00be\u00e5J\u00f2h\u0003\u00af\u000f2\u0096\u00fa\u0010Xw\u00b0U~\u00db\u00e0\u0085v\u0099o\u00a1\u00b1\u00cfSj\u0010e\u0082\u00af\u00ebe\u00d4\u00df\u00cbS\u008f\u00a2\u001bN\u00d9\u0082\u009a"
         .length();
      char c0 = 16;
      int k2 = -1;

      label56:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int i3 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte3).intern();
            switch (i3) {
               case 0:
                  astring[l1++] = s3;
                  if ((k2 += c0) >= i2) {
                     b = astring;
                     c = new String[9];
                     h = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int k = 1; k < 8; k++) {
                        abyte4[k] = (byte)(j2 << k * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int l = 0;
                     String s = "t\u00c7\u00f4\u00aa\u0088d\u00d6\u00e2\u00b1\u0098\u0007\u00f03nd\u009c";
                     int i1 = "t\u00c7\u00f4\u00aa\u0088d\u00d6\u00e2\u00b1\u0098\u0007\u00f03nd\u009c".length();
                     byte b0 = 0;

                     do {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(i3, b0).getBytes("ISO-8859-1");
                        i3 = l++;
                        long j1 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte[] abyte2 = cipher1.doFinal(
                           new byte[]{
                              (byte)(j1 >>> 56),
                              (byte)(j1 >>> 48),
                              (byte)(j1 >>> 40),
                              (byte)(j1 >>> 32),
                              (byte)(j1 >>> 24),
                              (byte)(j1 >>> 16),
                              (byte)(j1 >>> 8),
                              (byte)j1
                           }
                        );
                        long j3 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b2 = -1;
                        along[i3] = j3;
                     } while (b0 < i1);

                     e = along;
                     g = new Integer[2];
                     Cipher cipher;
                     cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte4[ix] = (byte)(j2 << ix * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long j = -6903468260058320508L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long l2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     byte b1 = -1;
                     i = l2;
                     return;
                  }

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[l1++] = s3;
                  if ((k2 += c0) < i2) {
                     c0 = s1.charAt(k2);
                     continue label56;
                  }

                  s1 = "\\f\u009c9\u0097}\u001d\u0088P\u00b0>\u00b4L\u00fa\u00f2Y\u00e0\u00deR=\u0080_\u00a3\u00bd\u0001\r\u000b\u00fef\u00a0\u00c5\u000e\u0010\u00d4\u00d6\u008d\u00b7\u0094\u00af\u00ef\nc\u00fb\u00d84\u008f\u0084\u00d3\u0017";
                  i2 = "\\f\u009c9\u0097}\u001d\u0088P\u00b0>\u00b4L\u00fa\u00f2Y\u00e0\u00deR=\u0080_\u00a3\u00bd\u0001\r\u000b\u00fef\u00a0\u00c5\u000e\u0010\u00d4\u00d6\u008d\u00b7\u0094\u00af\u00ef\nc\u00fb\u00d84\u008f\u0084\u00d3\u0017"
                     .length();
                  c0 = ' ';
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            i3 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 1392;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/gp", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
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
      long j = (Long)var3[1];
      String s = a(ix, j);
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
         throw new RuntimeException("su/catlean/gp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 12884;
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
         long j = e[ix];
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
            throw new RuntimeException("su/catlean/gp", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[ix] = k;
      }

      return g[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(ix, j);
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
         throw new RuntimeException("su/catlean/gp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
