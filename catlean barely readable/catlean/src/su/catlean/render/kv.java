package su.catlean.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.jvm.internal.TypeIntrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.gui.widget.DraggablePanel;
import su.catlean.model.ch;
import su.catlean.model.ve;
import su.catlean.net.su;

public final class kv extends DraggablePanel {
   @NotNull
   public static final kv D;
   @NotNull
   private static final List M;
   @Nullable
   private static GuiComponent y;
   @Nullable
   private static GuiComponent B;
   @Nullable
   private static GuiComponent E;
   @Nullable
   private static gp G;
   @NotNull
   private static ch h;
   @NotNull
   private static ch Z;
   @NotNull
   private static ch C;
   private static boolean j;
   private static float t;
   @NotNull
   private static final g3 Y;
   @NotNull
   private static final g3 b;
   @NotNull
   private static final g3 I;
   @NotNull
   private static final g3 u;
   @NotNull
   private static final g3 U;
   private static final long a = xf.a(-7488384586208883559L, -8217695064869806329L, MethodHandles.lookup().lookupClass()).a(281423840828647L);
   private static final String[] f;
   private static final String[] g;
   private static final Map l = new HashMap(13);
   private static final long[] n;
   private static final Integer[] p;
   private static final Map s;

   private kv(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 126250441166606L;
      super(b<"o">(3449, 1993040036363618532L ^ var1), 0.0F, 0.0F, 0.0F, i, 0.0F, d<"y">(17152, 8614630220047261807L ^ var1), null);
   }

   @NotNull
   public final List x() {
      return M;
   }

   @Nullable
   public final GuiComponent P() {
      return y;
   }

   public final void w(@Nullable GuiComponent var1) {
      y = var1;
   }

   @Nullable
   public final GuiComponent M() {
      return E;
   }

   public final void O(@Nullable GuiComponent var1) {
      E = var1;
   }

   @Nullable
   public final gp B() {
      return G;
   }

   public final void W(@Nullable gp var1) {
      G = var1;
   }

   @NotNull
   public final ch F() {
      return h;
   }

   public final void Z(long var1, @NotNull ch var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, b<"o">(18673, 4414636058799427919L ^ var1));
      h = var3;
   }

   @Override
   public void l(long var1) {
      long i = var1 ^ 120285320293823L;
      long i1 = var1 ^ 50701993854140L;
      int jx = (int)((var1 ^ 50701993854140L) >>> 32);
      int k = (int)((var1 ^ 50701993854140L) << 32 >>> 40);
      int lx = (int)(i1 << 56 >>> 56);
      M.clear();
      Iterable iterable = t0.u.I(jx, k, (byte)lx);
      boolean flag = false;

      for (Object object : iterable) {
         ve ve = (ve)object;
         boolean flag1 = false;
         M.add(new gp(ve, i));
         if (var1 > 0L && var1 >= 0L) {
            continue;
         }
         break;
      }
   }

   @Override
   public void u(@NotNull GuiGraphicsExtractor param1, int param2, long param3, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kv.txt]
   }

   private final void Z(String var1, long var2) {
      var2 = a ^ var2;
      long k1 = var2 ^ 6149082750652L;
      int i = (int)((var2 ^ 6149082750652L) >>> 32);
      int jx = (int)((var2 ^ 6149082750652L) << 32 >>> 48);
      int k = (int)(k1 << 48 >>> 48);
      int lx = (int)((var2 ^ 65266228527866L) >>> 32);
      int i1 = (int)((var2 ^ 65266228527866L) << 32 >>> 32);
      long j1 = var2 ^ 126242597410786L;
      t0 t0 = t0.u;
      ve ve = new ve(var1, "", 0, "", "", i, false, 0, d<"y">(8688, 1738005756841132336L ^ var2), (short)jx, k, null);
      t0.r(lx, ve, i1);
      this.l(j1);
      this.K(null);
   }

   @Override
   public void Z(float param1, long param2, float param4, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kv.txt]
   }

   @Override
   public void c(double param1, double param3, long param5, double param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kv.txt]
   }

   private static final Unit I(g3 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kv.txt]
   }

   private static final Unit c(g3 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kv.txt]
   }

   private static final Unit B(g3 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kv.txt]
   }

   private static final Unit d(g3 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kv.txt]
   }

   private static final Unit l(g3 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kv.txt]
   }

   private static final Unit b() {
      long i = a ^ 101722952786287L;
      long jx = i ^ 87240636735975L;
      t0 t0 = t0.u;
      gp gp = G;
      Intrinsics.checkNotNull(G);
      t0.O(gp.v(), jx);
      Collection collection = M;
      gp gpx = G;
      TypeIntrinsics.asMutableCollection(collection).remove(gpx);
      G = null;
      return Unit.INSTANCE;
   }

   private static final Unit o(String var0) {
      long i = a ^ 48573808965200L;
      long jx = i ^ 7575433992924L;
      Intrinsics.checkNotNullParameter(var0, b<"o">(19998, 6170439041292682469L ^ i));
      D.Z(var0, jx);
      return Unit.INSTANCE;
   }

   static {
      long l2 = a ^ 12739321112721L;
      long i3 = l2 ^ 56844726028209L;
      long j3 = l2 ^ 4046919471971L;
      long k3 = l2 ^ 127851585124066L;
      long l3 = l2 ^ 26551511598579L;
      long i4 = l2 ^ 69551076217413L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i2 = 1; i2 < 8; i2++) {
         abyte5[i2] = (byte)(l2 << i2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[18];
      int j2 = 0;
      String s2 = "<encrypted string table #1 — raw/blobs/kv/1.txt>";
      int k2 = 1741 /* encrypted table #0, raw/blobs/kv/0.txt */;
      char c0 = 16;
      int j4 = -1;

      label74:
      while (true) {
         String s3 = s2.substring(++j4, j4 + c0);
         int j5 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = b(abyte4).intern();
            switch (j5) {
               case 0:
                  astring[j2++] = s4;
                  if ((j4 += c0) >= k2) {
                     f = astring;
                     g = new String[18];
                     s = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(l2 << i1 * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[8];
                     int j1 = 0;
                     String s1 = "\u00aa\u00c6n\u00c7/\u00de92\u0080\u0081\u00ce\u00b1x\u00f7\t`\u00b6v;\u00d8n_\u0082C\u0089\u0087\u00925\u0005\u00d8\\\u00ff\u00db\u001e\u00bc\u008f\u00d0\u00fbK\u007f\u001a\u00f2\u0098\u00d3$\u00bc\u00ab1";
                     int k1 = "\u00aa\u00c6n\u00c7/\u00de92\u0080\u0081\u00ce\u00b1x\u00f7\t`\u00b6v;\u00d8n_\u0082C\u0089\u0087\u00925\u0005\u00d8\\\u00ff\u00db\u001e\u00bc\u008f\u00d0\u00fbK\u007f\u001a\u00f2\u0098\u00d3$\u00bc\u00ab1"
                        .length();
                     byte b1 = 0;

                     label56:
                     while (true) {
                        j5 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(j5, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        j5 = j1++;
                        long l4 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long l1 = l4;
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
                           long i5 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along2[j5] = i5;
                                 if (b1 >= k1) {
                                    n = along1;
                                    p = new Integer[8];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int i = 1; i < 8; i++) {
                                       abyte5[i] = (byte)(l2 << i * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                                    long[] along = new long[3];
                                    int jx = 0;
                                    String sx = "\u0092\u00da)\u001e'\u000eFH\u0092\u00da)\u001e'\u000eFH\u00b4p\u00b0)\u0011\u00af4y";
                                    int k = "\u0092\u00da)\u001e'\u000eFH\u0092\u00da)\u001e'\u000eFH\u00b4p\u00b0)\u0011\u00af4y".length();
                                    byte b0 = 0;

                                    do {
                                       int k4 = b0;
                                       b0 += 8;
                                       byte[] abyte = sx.substring(k4, b0).getBytes("ISO-8859-1");
                                       k4 = jx++;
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
                                       i5 = (abyte1[0] & 255L) << 56
                                          | (abyte1[1] & 255L) << 48
                                          | (abyte1[2] & 255L) << 40
                                          | (abyte1[3] & 255L) << 32
                                          | (abyte1[4] & 255L) << 24
                                          | (abyte1[5] & 255L) << 16
                                          | (abyte1[6] & 255L) << 8
                                          | abyte1[7] & 255L;
                                       byte b4 = -1;
                                       along[k4] = i5;
                                    } while (b0 < k);

                                    D = new kv(i3);
                                    M = new ArrayList();
                                    h = new ch(i4, yr.OUT_QUINT, along[1]);
                                    Z = new ch(i4, yr.OUT_QUINT, along[0]);
                                    C = new ch(i4, yr.OUT_QUINT, along[2]);
                                    Y = new g3(b<"o">(15960, 7591724710492990051L ^ l2), k3, D.J(), null, kv::I, 4, null);
                                    b = new g3(b<"o">(8444, 2559895569222661320L ^ l2), k3, D.J(), null, kv::c, 4, null);
                                    I = new g3(b<"o">(20824, 5192784482798241121L ^ l2), k3, D.J(), null, kv::B, 4, null);
                                    u = new g3(b<"o">(13868, 4135922633674252816L ^ l2), k3, D.J(), null, kv::d, 4, null);
                                    U = new g3(b<"o">(5906, 2923305020643689260L ^ l2), k3, D.J(), null, kv::l, 4, null);
                                    t0.u.N(j3);
                                    D.l(l3);
                                    D.w(530.0F);
                                    return;
                                 }
                                 break;
                              default:
                                 along2[j5] = i5;
                                 if (b1 < k1) {
                                    continue label56;
                                 }

                                 s1 = "B\u00b9\u0095\u009f<\u008a\u0013<\u00d6\"\u00cbU\u0005\u001bC\u001c";
                                 k1 = "B\u00b9\u0095\u009f<\u008a\u0013<\u00d6\"\u00cbU\u0005\u001bC\u001c".length();
                                 b1 = 0;
                           }

                           byte b2 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b2, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           j5 = j1++;
                           l4 = (abyte2[0] & 255L) << 56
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

                  c0 = s2.charAt(j4);
                  break;
               default:
                  astring[j2++] = s4;
                  if ((j4 += c0) < k2) {
                     c0 = s2.charAt(j4);
                     continue label74;
                  }

                  s2 = "(e\u00bbF\u0085\t\u00f5\u00b2\u00a9G\f+N\u00aa\u008b\u00eb\u0018{\u0096\u00be\u00af[\\\u000e\u00f4\u00afB\u0013\u00fb\u001aK\u000e\u0017\u00eaqdR\u00de\u00a9}u";
                  k2 = "(e\u00bbF\u0085\t\u00f5\u00b2\u00a9G\f+N\u00aa\u008b\u00eb\u0018{\u0096\u00be\u00af[\\\u000e\u00f4\u00afB\u0013\u00fb\u001aK\u000e\u0017\u00eaqdR\u00de\u00a9}u"
                     .length();
                  c0 = 16;
                  j4 = -1;
            }

            s3 = s2.substring(++j4, j4 + c0);
            j5 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 10924;
      if (g[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])l.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/kv", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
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
         throw new RuntimeException("su/catlean/kv" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 3149;
      if (p[i] == null) {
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
         long jx = n[i];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])s.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               s.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/kv", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         p[i] = k;
      }

      return p[i];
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
         throw new RuntimeException("su/catlean/kv" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
