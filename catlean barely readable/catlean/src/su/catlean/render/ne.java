package su.catlean.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import su.catlean.game.z;
import su.catlean.gui.widget.DraggablePanel;
import su.catlean.model.ch;
import su.catlean.net.su;

public final class ne extends DraggablePanel {
   @NotNull
   public static final ne s;
   @NotNull
   private static final z g;
   @NotNull
   private static final List Z;
   private static boolean E;
   @NotNull
   private static ch v;
   @NotNull
   private static ch V;
   private static float G;
   private static final long a = xf.a(-4671354797002180066L, -6196922455498367611L, MethodHandles.lookup().lookupClass()).a(56033928931681L);
   private static final String[] b;
   private static final String[] f;
   private static final Map h = new HashMap(13);
   private static final long[] j;
   private static final Integer[] l;
   private static final Map n;

   private ne(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 133240746747588L;
      super(b<"w">(32586, 3591167695275852470L ^ var1), 0.0F, 0.0F, 0.0F, i, 0.0F, d<"p">(19186, 9120957883334464372L ^ var1), null);
   }

   @NotNull
   public final z V() {
      return g;
   }

   @Override
   public void l(long var1) {
      long i = var1 ^ 9051093827306L;
      long i1 = var1 ^ 6698032047898L;
      int jx = (int)((var1 ^ 6698032047898L) >>> 32);
      int k = (int)((var1 ^ 6698032047898L) << 32 >>> 48);
      int lx = (int)(i1 << 48 >>> 48);
      Z.clear();
      Iterable iterable = un.W.t().V(jx, (char)k, lx);
      boolean flag = false;

      for (Object object : iterable) {
         String sx = (String)object;
         boolean flag1 = false;
         Z.add(new g5(i, sx));
         if (var1 >= 0L && var1 >= 0L) {
            continue;
         }
         break;
      }
   }

   @Override
   public void u(@NotNull GuiGraphicsExtractor param1, int param2, long param3, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ne.txt]
   }

   @Override
   public void Z(float param1, long param2, float param4, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ne.txt]
   }

   @Override
   public void c(double param1, double param3, long param5, double param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ne.txt]
   }

   private static final Unit D(String var0) {
      long i = a ^ 87514395502691L;
      long jx = i ^ 69487880715988L;
      long k = i ^ 43028369563767L;
      Intrinsics.checkNotNullParameter(var0, b<"w">(20111, 4111768332444774434L ^ i));
      fo.k.F(var0, k);
      s.l(jx);
      s.K(null);
      return Unit.INSTANCE;
   }

   static {
      long l2 = a ^ 86448456402878L;
      long i3 = l2 ^ 128808965687840L;
      long j3 = l2 ^ 68398319915273L;
      long k3 = l2 ^ 137741972832596L;
      long l3 = l2 ^ 27842793703103L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i2 = 1; i2 < 8; i2++) {
         abyte5[i2] = (byte)(l2 << i2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int j2 = 0;
      String s2 = "\u0097\u00ccG\u008a,\u00b4\u0087\u0018&\u00da\u0010\u0010\u00ef\u00cag+7-\u00c7\u0015t6Af\u0010\u00d0/\u0017]\u0000\u00c2\u00ad\u008d,\u00e7\\\u00a9N9#4\u0010q\u0094\u00a2Zv\u0015\u00f9\u0015\u0015\u00fcC\u00a5e\u007f\b\u0014 \u008a\u0090\u00c8e\u00cb\u00f6\u00b1\u00a8\u00baW\u00e4v\u00028S\u00a2\u0091\u00a6M0^\u00c3\u00e1\u00eb\u0001\u009ft\u001eK[\u008b\u00fb";
      int k2 = "\u0097\u00ccG\u008a,\u00b4\u0087\u0018&\u00da\u0010\u0010\u00ef\u00cag+7-\u00c7\u0015t6Af\u0010\u00d0/\u0017]\u0000\u00c2\u00ad\u008d,\u00e7\\\u00a9N9#4\u0010q\u0094\u00a2Zv\u0015\u00f9\u0015\u0015\u00fcC\u00a5e\u007f\b\u0014 \u008a\u0090\u00c8e\u00cb\u00f6\u00b1\u00a8\u00baW\u00e4v\u00028S\u00a2\u0091\u00a6M0^\u00c3\u00e1\u00eb\u0001\u009ft\u001eK[\u008b\u00fb"
         .length();
      char c0 = 24;
      int i4 = -1;

      label74:
      while (true) {
         String s3 = s2.substring(++i4, i4 + c0);
         int i5 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = b(abyte4).intern();
            switch (i5) {
               case 0:
                  astring[j2++] = s4;
                  if ((i4 += c0) >= k2) {
                     b = astring;
                     f = new String[6];
                     n = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(l2 << i1 * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[4];
                     int j1 = 0;
                     String s1 = "\u00a6\u0006\u0080k\u00c1\u001c\u0011\u00f9\u0081\u0097.\u00fd\u0084\u00ccB\u00e7";
                     int k1 = "\u00a6\u0006\u0080k\u00c1\u001c\u0011\u00f9\u0081\u0097.\u00fd\u0084\u00ccB\u00e7".length();
                     byte b1 = 0;

                     label56:
                     while (true) {
                        i5 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(i5, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        i5 = j1++;
                        long k4 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long l1 = k4;
                           byte[] abyte3 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(l1 >>> 56),
                                 (byte)(l1 >>> 48),
                                 (byte)(l1 >>> 40),
                                 (byte)(l1 >>> 32),
                                 (byte)(l1 >>> 24),
                                 (byte)(l1 >>> 16),
                                 (byte)(l1 >>> 8),
                                 (byte)l1
                              }
                           );
                           long l4 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along2[i5] = l4;
                                 if (b1 >= k1) {
                                    j = along1;
                                    l = new Integer[4];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int i = 1; i < 8; i++) {
                                       abyte5[i] = (byte)(l2 << i * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                                    long[] along = new long[2];
                                    int jx = 0;
                                    String sx = "\u00df\u0014\u00bc\u00ads\u009b%\u00e79\u0092[\u00dbfO\u008fX";
                                    int k = "\u00df\u0014\u00bc\u00ads\u009b%\u00e79\u0092[\u00dbfO\u008fX".length();
                                    byte b0 = 0;

                                    do {
                                       int j4 = b0;
                                       b0 += 8;
                                       byte[] abyte = sx.substring(j4, b0).getBytes("ISO-8859-1");
                                       j4 = jx++;
                                       long lx = (abyte[0] & 255L) << 56
                                          | (abyte[1] & 255L) << 48
                                          | (abyte[2] & 255L) << 40
                                          | (abyte[3] & 255L) << 32
                                          | (abyte[4] & 255L) << 24
                                          | (abyte[5] & 255L) << 16
                                          | (abyte[6] & 255L) << 8
                                          | abyte[7] & 255L;
                                       byte[] abyte1 = cipher.doFinal(
                                          new byte[]{
                                             (byte)(lx >>> 56),
                                             (byte)(lx >>> 48),
                                             (byte)(lx >>> 40),
                                             (byte)(lx >>> 32),
                                             (byte)(lx >>> 24),
                                             (byte)(lx >>> 16),
                                             (byte)(lx >>> 8),
                                             (byte)lx
                                          }
                                       );
                                       l4 = (abyte1[0] & 255L) << 56
                                          | (abyte1[1] & 255L) << 48
                                          | (abyte1[2] & 255L) << 40
                                          | (abyte1[3] & 255L) << 32
                                          | (abyte1[4] & 255L) << 24
                                          | (abyte1[5] & 255L) << 16
                                          | (abyte1[6] & 255L) << 8
                                          | abyte1[7] & 255L;
                                       byte b4 = -1;
                                       along[j4] = l4;
                                    } while (b0 < k);

                                    s = new ne(k3);
                                    g = new z(
                                       b<"w">(25185, 5812898225337922323L ^ l2),
                                       i3,
                                       d<"p">(17780, 2022385853822365821L ^ l2),
                                       d<"p">(21454, 4994045623040763588L ^ l2)
                                    );
                                    Z = new ArrayList();
                                    v = new ch(l3, yr.OUT_QUINT, along[0]);
                                    V = new ch(l3, yr.OUT_QUINT, along[1]);
                                    s.g(240.0F);
                                    s.w(290.0F);
                                    s.c(110.0F);
                                    s.l(j3);
                                    return;
                                 }
                                 break;
                              default:
                                 along2[i5] = l4;
                                 if (b1 < k1) {
                                    continue label56;
                                 }

                                 s1 = "\u00deC\u00dd\u00c9\u00d1\u00eb\u00be\u001d\u00b0H\u00daU\u0006\u00cc88";
                                 k1 = "\u00deC\u00dd\u00c9\u00d1\u00eb\u00be\u001d\u00b0H\u00daU\u0006\u00cc88".length();
                                 b1 = 0;
                           }

                           byte b2 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b2, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           i5 = j1++;
                           k4 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           b3 = 0;
                        }
                     }
                  }

                  c0 = s2.charAt(i4);
                  break;
               default:
                  astring[j2++] = s4;
                  if ((i4 += c0) < k2) {
                     c0 = s2.charAt(i4);
                     continue label74;
                  }

                  s2 = "\u009dhn\u001d|c>\u0018\u00bav\u00a3Q\u00d3>5\u00e31o\u00e0\u00bb\u001e\u00e0\u00c26\u0010\u00cfYj\u00e0'\u0019\b\u00896\u00bc\u00feb\u0019\u00fc5\u00ff";
                  k2 = "\u009dhn\u001d|c>\u0018\u00bav\u00a3Q\u00d3>5\u00e31o\u00e0\u00bb\u001e\u00e0\u00c26\u0010\u00cfYj\u00e0'\u0019\b\u00896\u00bc\u00feb\u0019\u00fc5\u00ff"
                     .length();
                  c0 = 24;
                  i4 = -1;
            }

            s3 = s2.substring(++i4, i4 + c0);
            i5 = 0;
         }
      }
   }

   private static NumberFormatException b(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 31510;
      if (f[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])h.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ne", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         f[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return f[i];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      String sx = b(i, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/ne" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 24428;
      if (l[i] == null) {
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
         long jx = j[i];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])n.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ne", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         l[i] = k;
      }

      return l[i];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = d(i, jx);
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
         throw new RuntimeException("su/catlean/ne" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
