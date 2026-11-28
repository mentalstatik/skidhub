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
import su.catlean.net.su;

public final class ks extends DraggablePanel {
   @NotNull
   public static final ks f;
   @NotNull
   private static List n;
   @Nullable
   private static GuiComponent M;
   @Nullable
   private static GuiComponent P;
   @Nullable
   private static GuiComponent U;
   @Nullable
   private static gw p;
   @NotNull
   private static ch G;
   @NotNull
   private static ch I;
   @NotNull
   private static ch B;
   private static boolean R;
   private static float y;
   @NotNull
   private static final g3 Q;
   @NotNull
   private static final g3 N;
   @NotNull
   private static final g3 j;
   @NotNull
   private static final g3 C;
   @NotNull
   private static final g3 W;
   private static final long a = xf.a(7123088812760868479L, -2033162097314035442L, MethodHandles.lookup().lookupClass()).a(20643571190046L);
   private static final String[] b;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] l;
   private static final Integer[] s;
   private static final Map t;

   private ks(char var1, char var2, int var3) {
      long i = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long jx = i ^ 23047528873598L;
      super(b<"i">(14045, 4965489727863944144L ^ i), 0.0F, 0.0F, 0.0F, jx, 0.0F, d<"y">(4586, 5071116961989856703L ^ i), null);
   }

   @NotNull
   public final List b() {
      return n;
   }

   public final void G(short var1, @NotNull List var2, long var3) {
      long i = ((long)var1 << 48 | var3 << 16 >>> 16) ^ a;
      Intrinsics.checkNotNullParameter(var2, b<"i">(15480, 8785226990888296564L ^ i));
      n = var2;
   }

   @Nullable
   public final GuiComponent F() {
      return M;
   }

   public final void K(@Nullable GuiComponent var1) {
      M = var1;
   }

   @Nullable
   public final GuiComponent s() {
      return U;
   }

   public final void W(@Nullable GuiComponent var1) {
      U = var1;
   }

   @Nullable
   public final gw n() {
      return p;
   }

   public final void c(@Nullable gw var1) {
      p = var1;
   }

   @NotNull
   public final ch c() {
      return G;
   }

   public final void x(long var1, @NotNull ch var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, b<"i">(21240, 139682273837746359L ^ var1));
      G = var3;
   }

   @Override
   public void l(long var1) {
      long i = var1 ^ 73966675659048L;
      long i1 = var1 ^ 89654109275629L;
      int jx = (int)((var1 ^ 89654109275629L) >>> 32);
      int k = (int)((var1 ^ 89654109275629L) << 32 >>> 48);
      int lx = (int)(i1 << 48 >>> 48);
      n.clear();
      Iterable iterable = lo.C.K(i);
      boolean flag = false;

      for (Object object : iterable) {
         zs zs = (zs)object;
         boolean flag1 = false;
         n.add(new gw(zs, jx, (char)k, (char)lx));
         if (var1 > 0L && var1 >= 0L) {
            continue;
         }
         break;
      }
   }

   @Override
   public void u(@NotNull GuiGraphicsExtractor param1, int param2, long param3, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ks.txt]
   }

   private final void D(long param1, String param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ks.txt]
   }

   @Override
   public void Z(float param1, long param2, float param4, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ks.txt]
   }

   @Override
   public void c(double param1, double param3, long param5, double param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ks.txt]
   }

   private static final Unit B(g3 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ks.txt]
   }

   private static final Unit L(g3 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ks.txt]
   }

   private static final Unit O(g3 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ks.txt]
   }

   private static final Unit G(g3 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ks.txt]
   }

   private static final Unit o(g3 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ks.txt]
   }

   private static final Unit R() {
      long i = a ^ 118180479911190L;
      long jx = i ^ 78440985819720L;
      lo lo = lo.C;
      gw gw = p;
      Intrinsics.checkNotNull(p);
      lo.g(gw.o(), jx);
      Collection collection = n;
      gw gwx = p;
      TypeIntrinsics.asMutableCollection(collection).remove(gwx);
      p = null;
      return Unit.INSTANCE;
   }

   private static final Unit r(String var0) {
      long i = a ^ 12109169107573L;
      long jx = i ^ 123123179886785L;
      Intrinsics.checkNotNullParameter(var0, b<"i">(4086, 7088675768556573461L ^ i));
      f.D(jx, var0);
      return Unit.INSTANCE;
   }

   static {
      long l2 = a ^ 4626509738107L;
      long i3 = l2 ^ 122818110025426L;
      long j3 = l2 ^ 4200829001155L;
      long l5 = l2 ^ 99182757670443L;
      int k3 = (int)((l2 ^ 99182757670443L) >>> 48);
      int l3 = (int)((l2 ^ 99182757670443L) << 16 >>> 48);
      int i4 = (int)(l5 << 32 >>> 32);
      long j4 = l2 ^ 80076704725348L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i2 = 1; i2 < 8; i2++) {
         abyte5[i2] = (byte)(l2 << i2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[16];
      int j2 = 0;
      String s2 = "<encrypted string table #1 — raw/blobs/ks/1.txt>";
      int k2 = 1897 /* encrypted table #0, raw/blobs/ks/0.txt */;
      char c0 = 16;
      int k4 = -1;

      label74:
      while (true) {
         String s3 = s2.substring(++k4, k4 + c0);
         byte b2 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = b(abyte4).intern();
            switch (b2) {
               case 0:
                  astring[j2++] = s4;
                  if ((k4 += c0) >= k2) {
                     b = astring;
                     g = new String[16];
                     t = new HashMap(13);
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
                     String s1 = "\u00c8\u0083\u00fb\u00e2\u00d7\u008b\u009c|\u00c7,\u00f24\u00da\u000eQ\u00aex \u00f3\u000e\u00d2\u00ea\u00f4\u00d6M\u00f0\u00f4S\u001f\u00b2\u00c0exm9%\u0005\u00ab\r\u00b9\u00f8\u00ae\u0097\u0099\u001b\u001e\u0016\u00d2";
                     int k1 = "\u00c8\u0083\u00fb\u00e2\u00d7\u008b\u009c|\u00c7,\u00f24\u00da\u000eQ\u00aex \u00f3\u000e\u00d2\u00ea\u00f4\u00d6M\u00f0\u00f4S\u001f\u00b2\u00c0exm9%\u0005\u00ab\r\u00b9\u00f8\u00ae\u0097\u0099\u001b\u001e\u0016\u00d2"
                        .length();
                     byte b1 = 0;

                     label56:
                     while (true) {
                        byte b3 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(b3, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        int l4 = j1++;
                        long j5 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b6 = -1;

                        while (true) {
                           long l1 = j5;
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
                           long k5 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b6) {
                              case 0:
                                 along2[l4] = k5;
                                 if (b1 >= k1) {
                                    l = along1;
                                    s = new Integer[8];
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
                                    String sx = "\u0085R\u0097L\u00e9\u00f6`|7\u00e5c\u00f8a&,;\u0085R\u0097L\u00e9\u00f6`|";
                                    int k = "\u0085R\u0097L\u00e9\u00f6`|7\u00e5c\u00f8a&,;\u0085R\u0097L\u00e9\u00f6`|".length();
                                    byte b0 = 0;

                                    do {
                                       byte b5 = b0;
                                       b0 += 8;
                                       byte[] abyte = sx.substring(b5, b0).getBytes("ISO-8859-1");
                                       int i5 = jx++;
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
                                       k5 = (abyte1[0] & 255L) << 56
                                          | (abyte1[1] & 255L) << 48
                                          | (abyte1[2] & 255L) << 40
                                          | (abyte1[3] & 255L) << 32
                                          | (abyte1[4] & 255L) << 24
                                          | (abyte1[5] & 255L) << 16
                                          | (abyte1[6] & 255L) << 8
                                          | abyte1[7] & 255L;
                                       byte b7 = -1;
                                       along[i5] = k5;
                                    } while (b0 < k);

                                    f = new ks((char)k3, (char)l3, i4);
                                    n = new ArrayList();
                                    G = new ch(j4, yr.OUT_QUINT, along[2]);
                                    I = new ch(j4, yr.OUT_QUINT, along[0]);
                                    B = new ch(j4, yr.OUT_QUINT, along[1]);
                                    Q = new g3(b<"i">(30045, 8896177697438677950L ^ l2), j3, f.J(), null, ks::B, 4, null);
                                    N = new g3(b<"i">(22754, 1002761249658082826L ^ l2), j3, f.J(), null, ks::L, 4, null);
                                    j = new g3("X", j3, f.J(), null, ks::O, 4, null);
                                    C = new g3("Y", j3, f.J(), null, ks::G, 4, null);
                                    W = new g3("Z", j3, f.J(), null, ks::o, 4, null);
                                    f.l(i3);
                                    f.w(290.0F);
                                    return;
                                 }
                                 break;
                              default:
                                 along2[l4] = k5;
                                 if (b1 < k1) {
                                    continue label56;
                                 }

                                 s1 = "\u00b2\u00ad\t\u00d9\u00fb\u00cf\u0004 \u00d2\u00d5\u0014\u0004\u0006W\u00c5\u008e";
                                 k1 = "\u00b2\u00ad\t\u00d9\u00fb\u00cf\u0004 \u00d2\u00d5\u0014\u0004\u0006W\u00c5\u008e".length();
                                 b1 = 0;
                           }

                           byte b4 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b4, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           l4 = j1++;
                           j5 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           b6 = 0;
                        }
                     }
                  }

                  c0 = s2.charAt(k4);
                  break;
               default:
                  astring[j2++] = s4;
                  if ((k4 += c0) < k2) {
                     c0 = s2.charAt(k4);
                     continue label74;
                  }

                  s2 = "%j\u007f\u0007\u00c5\u00fa\u00dc\u00d4-=A\u00d4y}K\n\u0010\u00f8\u0006\u0091\r\u00a6\u0089\u00f4\u00c3F\u0092\u00ea\u00ce\u0018B*\u00f8";
                  k2 = "%j\u007f\u0007\u00c5\u00fa\u00dc\u00d4-=A\u00d4y}K\n\u0010\u00f8\u0006\u0091\r\u00a6\u0089\u00f4\u00c3F\u0092\u00ea\u00ce\u0018B*\u00f8"
                     .length();
                  c0 = 16;
                  k4 = -1;
            }

            s3 = s2.substring(++k4, k4 + c0);
            b2 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 6993;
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
            throw new RuntimeException("su/catlean/ks", exception);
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
         throw new RuntimeException("su/catlean/ks" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 16898;
      if (s[i] == null) {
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
         long jx = l[i];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])t.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               t.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ks", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         s[i] = k;
      }

      return s[i];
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
         throw new RuntimeException("su/catlean/ks" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
