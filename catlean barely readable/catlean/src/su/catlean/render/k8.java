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
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.gui.widget.DraggablePanel;
import su.catlean.model._5;
import su.catlean.model.ch;
import su.catlean.net.su;

public final class k8 extends DraggablePanel {
   @NotNull
   public static final k8 Z;
   @NotNull
   private static final List D;
   @Nullable
   private static GuiComponent P;
   @Nullable
   private static GuiComponent R;
   @Nullable
   private static GuiComponent h;
   private static boolean N;
   @Nullable
   private static g7 T;
   @Nullable
   private static g7 H;
   @NotNull
   private static final ch v;
   @NotNull
   private static final ch Q;
   @NotNull
   private static final ch O;
   private static boolean I;
   private static float l;
   @NotNull
   private static final g3 a;
   @NotNull
   private static final g3 V;
   @NotNull
   private static final g3 W;
   @NotNull
   private static final g3 G;
   @NotNull
   private static final g3 J;
   @NotNull
   private static final g3 u;
   @NotNull
   private static final g3 U;
   private static int[] j;
   private static final long b = xf.a(-8456360286890026876L, 1197126502403562308L, MethodHandles.lookup().lookupClass()).a(45307432831867L);
   private static final String[] f;
   private static final String[] g;
   private static final Map n = new HashMap(13);
   private static final long[] p;
   private static final Integer[] s;
   private static final Map t;

   private k8(short var1, int var2, short var3) {
      long i = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ b;
      long jx = i ^ 32244131880131L;
      super(b<"r">(27458, 3123206273352925395L ^ i), 0.0F, 0.0F, 0.0F, jx, 0.0F, d<"e">(32134, 4366992213126047378L ^ i), null);
   }

   @NotNull
   public final List n() {
      return D;
   }

   @Nullable
   public final GuiComponent Y() {
      return P;
   }

   public final void o(@Nullable GuiComponent var1) {
      P = var1;
   }

   @Nullable
   public final GuiComponent O() {
      return h;
   }

   public final void m(@Nullable GuiComponent var1) {
      h = var1;
   }

   public final boolean T() {
      return N;
   }

   public final void d(boolean var1) {
      N = var1;
   }

   @Nullable
   public final g7 a() {
      return T;
   }

   public final void M(@Nullable g7 var1) {
      T = var1;
   }

   @Nullable
   public final g7 d() {
      return H;
   }

   public final void g(@Nullable g7 var1) {
      H = var1;
   }

   @NotNull
   public final ch L() {
      return v;
   }

   @Override
   public void l(long var1) {
      long i = var1 ^ 109271352347001L;
      long jx = var1 ^ 109191198372299L;
      D.clear();
      Iterable iterable = ty.E.P(jx);
      boolean flag = false;

      for (Object object : iterable) {
         ze ze = (ze)object;
         boolean flag1 = false;
         D.add(new g7(i, ze));
         if (var1 > 0L && var1 >= 0L) {
            continue;
         }
         break;
      }
   }

   @Override
   public void u(@NotNull GuiGraphicsExtractor param1, int param2, long param3, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k8.txt]
   }

   @Override
   public void b(int param1, int param2, int param3, long param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k8.txt]
   }

   @Override
   public void Z(float param1, long param2, float param4, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k8.txt]
   }

   @Override
   public void c(double param1, double param3, long param5, double param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k8.txt]
   }

   private static final Unit u(g3 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k8.txt]
   }

   private static final Unit o(g3 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k8.txt]
   }

   private static final Unit N(g3 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k8.txt]
   }

   private static final Unit p(g3 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k8.txt]
   }

   private static final Unit I(g3 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k8.txt]
   }

   private static final Unit G(g3 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k8.txt]
   }

   private static final Unit H(g3 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/k8.txt]
   }

   private static final Unit m() {
      long i = b ^ 111939907022781L;
      long jx = i ^ 65032954063681L;
      ty ty = ty.E;
      g7 g7 = T;
      Intrinsics.checkNotNull(T);
      ty.c(g7.R(), jx);
      Collection collection = D;
      g7 g7x = T;
      TypeIntrinsics.asMutableCollection(collection).remove(g7x);
      T = null;
      return Unit.INSTANCE;
   }

   static {
      long l2 = b ^ 129305035902642L;
      long j6 = l2 ^ 37652150219359L;
      int i3 = (int)((l2 ^ 37652150219359L) >>> 48);
      int j3 = (int)((l2 ^ 37652150219359L) << 16 >>> 32);
      int k3 = (int)(j6 << 48 >>> 48);
      long l3 = l2 ^ 4678378189873L;
      long i4 = l2 ^ 5706834145014L;
      long j4 = l2 ^ 138115148344627L;
      long k4 = l2 ^ 115798708854247L;
      long l4 = l2 ^ 85997638634065L;
      xm.a<"m">(null, 2833938069501628596L, l2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i2 = 1; i2 < 8; i2++) {
         abyte5[i2] = (byte)(l2 << i2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[33];
      int j2 = 0;
      String s2 = "<encrypted string table #1 — raw/blobs/k8/1.txt>";
      int k2 = 6230 /* encrypted table #0, raw/blobs/k8/0.txt */;
      char c0 = 136;
      int i5 = -1;

      label101:
      while (true) {
         String s4 = s2.substring(++i5, i5 + c0);
         byte b2 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s4.getBytes("ISO-8859-1"));
            String s9 = b(abyte4).intern();
            switch (b2) {
               case 0:
                  astring[j2++] = s9;
                  if ((i5 += c0) >= k2) {
                     f = astring;
                     g = new String[33];
                     t = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(l2 << i1 * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[9];
                     int j1 = 0;
                     String s1 = "~\u00cb\u00f7\u00ca\u00e7y\u001f@\u00d3\u0015\u00e8\u00dd\u00bfw\u00d59\u009a\u00fe\fW%\u00e5\u0093\u00e7\u00ba\u00b7\"\u00a1\u00cd\u00ce\u00ad\u00ea}n\u00ca\u00b5\u0084&\u0080\u00b5\u0000\u00dd\u0089}\u001e\u00eeu:\u00e4\u00ff}\u0094\u00e31D\u0096";
                     int k1 = "~\u00cb\u00f7\u00ca\u00e7y\u001f@\u00d3\u0015\u00e8\u00dd\u00bfw\u00d59\u009a\u00fe\fW%\u00e5\u0093\u00e7\u00ba\u00b7\"\u00a1\u00cd\u00ce\u00ad\u00ea}n\u00ca\u00b5\u0084&\u0080\u00b5\u0000\u00dd\u0089}\u001e\u00eeu:\u00e4\u00ff}\u0094\u00e31D\u0096"
                        .length();
                     byte b1 = 0;

                     label83:
                     while (true) {
                        byte b3 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(b3, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        int j5 = j1++;
                        long l5 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b6 = -1;

                        while (true) {
                           long l1 = l5;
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
                           long i6 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b6) {
                              case 0:
                                 along2[j5] = i6;
                                 if (b1 >= k1) {
                                    p = along1;
                                    s = new Integer[9];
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
                                    String sx = "\u00c2\u00a1\u00ff\u0084\u00f5\u00d6\u00d2\u00e46\u0086o\u00b2\u009e\u00fdo\u00e76\u0086o\u00b2\u009e\u00fdo\u00e7";
                                    int k = "\u00c2\u00a1\u00ff\u0084\u00f5\u00d6\u00d2\u00e46\u0086o\u00b2\u009e\u00fdo\u00e76\u0086o\u00b2\u009e\u00fdo\u00e7"
                                       .length();
                                    byte b0 = 0;

                                    do {
                                       byte b5 = b0;
                                       b0 += 8;
                                       byte[] abyte = sx.substring(b5, b0).getBytes("ISO-8859-1");
                                       int k5 = jx++;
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
                                       i6 = (abyte1[0] & 255L) << 56
                                          | (abyte1[1] & 255L) << 48
                                          | (abyte1[2] & 255L) << 40
                                          | (abyte1[3] & 255L) << 32
                                          | (abyte1[4] & 255L) << 24
                                          | (abyte1[5] & 255L) << 16
                                          | (abyte1[6] & 255L) << 8
                                          | abyte1[7] & 255L;
                                       byte b7 = -1;
                                       along[k5] = i6;
                                    } while (b0 < k);

                                    Z = new k8((short)i3, j3, (short)k3);
                                    D = new ArrayList();
                                    v = new ch(l4, yr.OUT_QUINT, along[1]);
                                    Q = new ch(l4, yr.OUT_QUINT, along[2]);
                                    O = new ch(l4, yr.OUT_QUINT, along[0]);
                                    a = new g3(b<"r">(7097, 1322665968707611207L ^ l2), i4, Z.J(), null, k8::u, 4, null);
                                    V = new g3(b<"r">(13567, 5600814380051465485L ^ l2), i4, Z.J(), null, k8::o, 4, null);
                                    String s5 = b<"r">(21711, 3984829396019897646L ^ l2);
                                    float f1 = Z.J();
                                    List list = new ArrayList();
                                    float fx = f1;
                                    String s3 = s5;
                                    boolean flag1 = false;
                                    DefaultedRegistry defaultedregistry = BuiltInRegistries.BLOCK;
                                    Intrinsics.checkNotNullExpressionValue(BuiltInRegistries.BLOCK, b<"r">(27315, 8471190545210858312L ^ l2));
                                    Iterable iterable = (Iterable)defaultedregistry;
                                    boolean flag3 = false;
                                    var arraylist = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, d<"e">(3763, 1649004862502457282L ^ l2)));
                                    boolean flag4 = false;

                                    for (Object object1 : iterable) {
                                       Block block = (Block)object1;
                                       boolean flag5 = false;
                                       String s6 = block.getDescriptionId();
                                       Intrinsics.checkNotNullExpressionValue(s6, b<"r">(27186, 3030498138097441745L ^ l2));
                                       arraylist.add(StringsKt.replace$default(s6, b<"r">(19106, 1312296342774545227L ^ l2), "", false, 4, null));
                                    }

                                    list.addAll(arraylist);
                                    DefaultedRegistry defaultedregistry1 = BuiltInRegistries.ITEM;
                                    Intrinsics.checkNotNullExpressionValue(BuiltInRegistries.ITEM, b<"r">(32489, 2594231005398454040L ^ l2));
                                    iterable = (Iterable)defaultedregistry1;
                                    flag3 = false;
                                    arraylist = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, d<"e">(10100, 5582952740040861187L ^ l2)));
                                    flag4 = false;

                                    for (Object object2 : iterable) {
                                       Item item = (Item)object2;
                                       boolean flag6 = false;
                                       String s7 = item.getDescriptionId();
                                       Intrinsics.checkNotNullExpressionValue(s7, b<"r">(10391, 5496013127189338474L ^ l2));
                                       arraylist.add(StringsKt.replace$default(s7, b<"r">(20486, 4009737801144328698L ^ l2), "", false, 4, null));
                                    }

                                    list.addAll(arraylist);
                                    j6 = 6881942713041322691L ^ l2;
                                    Unit unit = Unit.INSTANCE;
                                    _5 _5x = new _5(j4, list);
                                    Function1 function1 = k8::N;
                                    _5 _5x = _5x;
                                    W = new g3(s3, l3, fx, _5x, function1);
                                    String s8 = b<"r">(13095, j6);
                                    float f2 = Z.J();
                                    Iterable iterable1 = su.catlean.model.cb.Y.u();
                                    fx = f2;
                                    s3 = s8;
                                    boolean flag = false;
                                    var arraylist1 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable1, d<"e">(10100, 5582952740040861187L ^ l2)));
                                    boolean flag2 = false;

                                    for (Object object : iterable1) {
                                       Module _7 = (Module)object;
                                       flag4 = false;
                                       arraylist1.add(_7.g());
                                    }

                                    List list1 = arraylist1;
                                    _5 _5xx = new _5(j4, list1);
                                    Function1 function11 = k8::p;
                                    _5 _5xxx = _5xx;
                                    G = new g3(s3, l3, fx, _5xxx, function11);
                                    J = new g3(b<"r">(31439, 6510431668334512938L ^ l2), i4, Z.J(), null, k8::I, 4, null);
                                    u = new g3(b<"r">(9498, 5063931885483889911L ^ l2), i4, Z.J(), null, k8::G, 4, null);
                                    U = new g3(b<"r">(1150, 1985592398026683806L ^ l2), i4, Z.J(), null, k8::H, 4, null);
                                    Z.l(k4);
                                    Z.g(240.0F);
                                    return;
                                 }
                                 break;
                              default:
                                 along2[j5] = i6;
                                 if (b1 < k1) {
                                    continue label83;
                                 }

                                 s1 = "+\u00d2\u009dq\u00a2\u00a5J\u00b5\u00de\u0017<\u00ee\u00a0b\u00e5\u00c4";
                                 k1 = "+\u00d2\u009dq\u00a2\u00a5J\u00b5\u00de\u0017<\u00ee\u00a0b\u00e5\u00c4".length();
                                 b1 = 0;
                           }

                           byte b4 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b4, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           j5 = j1++;
                           l5 = (abyte2[0] & 255L) << 56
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

                  c0 = s2.charAt(i5);
                  break;
               default:
                  astring[j2++] = s9;
                  if ((i5 += c0) < k2) {
                     c0 = s2.charAt(i5);
                     continue label101;
                  }

                  s2 = "\u0091\u0017\u00b5\u00da \u00de\u00c9\u00a3)\u00f6\u00da\u00a7_\u000e\u00d8\r\u0010|\u0016\u00c7\u00ca\u00d7>L#\u0011w\f\u0094\u001a\u0088R\u009d";
                  k2 = "\u0091\u0017\u00b5\u00da \u00de\u00c9\u00a3)\u00f6\u00da\u00a7_\u000e\u00d8\r\u0010|\u0016\u00c7\u00ca\u00d7>L#\u0011w\f\u0094\u001a\u0088R\u009d"
                     .length();
                  c0 = 16;
                  i5 = -1;
            }

            s4 = s2.substring(++i5, i5 + c0);
            b2 = 0;
         }
      }
   }

   public static void y(int[] var0) {
      j = var0;
   }

   public static int[] s() {
      return j;
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 5999;
      if (g[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])n.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/k8", exception);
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
         throw new RuntimeException("su/catlean/k8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 26622;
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
         long jx = p[i];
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
            throw new RuntimeException("su/catlean/k8", exception);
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
         throw new RuntimeException("su/catlean/k8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
