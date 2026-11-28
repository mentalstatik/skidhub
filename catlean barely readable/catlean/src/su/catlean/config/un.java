package su.catlean.config;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.FilesDraggedEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.gui.ConfigScreen;
import su.catlean.model.ii;
import su.catlean.model.types.op;
import su.catlean.model.zw;
import su.catlean.net.su;

public final class un implements op {
   @NotNull
   public static final un W;
   @NotNull
   private static final Json d;
   @NotNull
   private static final c0 V;
   @NotNull
   private static final wd E;
   @NotNull
   private static final wk N;
   @NotNull
   private static final wa w;
   @NotNull
   private static final st k;
   @NotNull
   private static final mi J;
   @NotNull
   private static final cq M;
   @NotNull
   private static final oq T;
   @NotNull
   private static final wz a;
   @NotNull
   private static final ii U;
   private static int S;
   private static final long b = xf.a(-9136085877182168100L, 7379603335719036319L, MethodHandles.lookup().lookupClass()).a(79937344607091L);
   private static final String[] c;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private un() {
   }

   @NotNull
   public final c0 Z() {
      return V;
   }

   @NotNull
   public final wd R() {
      return E;
   }

   @NotNull
   public final wk Q() {
      return N;
   }

   @NotNull
   public final wa h() {
      return w;
   }

   @NotNull
   public final st r() {
      return k;
   }

   @NotNull
   public final mi w() {
      return J;
   }

   @NotNull
   public final cq B() {
      return M;
   }

   @NotNull
   public final oq t() {
      return T;
   }

   @NotNull
   public final wz a() {
      return a;
   }

   private final void J(long var1) {
      var1 = b ^ var1;
      long l1 = var1 ^ 103365833340406L;
      int ix = (int)((var1 ^ 103365833340406L) >>> 32);
      int j = (int)((var1 ^ 103365833340406L) << 32 >>> 48);
      int kx = (int)(l1 << 48 >>> 48);
      Object object = y7.C();
      boolean flag = false;
      int l = 0;
      int i1 = ((Object[])object).length;

      while (true) {
         if (l < i1) {
            Object object1 = ((Object[])object)[l];
            boolean flag1 = false;
            object1.mkdirs();
            l++;
            if (var1 <= 0L) {
               break;
            }

            if (var1 >= 0L) {
               continue;
            }
         }

         Field[] afield = this.getClass().getDeclaredFields();
         Intrinsics.checkNotNullExpressionValue(afield, a<"w">(17389, 9118344288798877056L ^ var1));
         object = afield;
         flag = false;
         break;
      }

      Object object3 = object;
      var arraylist = new ArrayList();
      boolean flag3 = false;
      int j1 = 0;
      int k1 = ((Object[])object).length;

      while (j1 < k1) {
         Object object2 = ((Object[])object3)[j1];
         Field field = (Field)object2;
         boolean flag2 = false;

         label47: {
            try {
               if (var1 <= 0L) {
                  break label47;
               }

               if (tb.class.isAssignableFrom(field.getType())) {
                  arraylist.add(object2);
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -7016400201660494718L, var1);
            }

            j1++;
         }

         if (var1 < 0L) {
            break;
         }
      }

      object = arraylist;
      flag = false;

      for (Object object4 : object) {
         Field field1 = (Field)object4;
         boolean flag4 = false;
         field1.setAccessible(true);
         Object object5 = field1.get(W);
         Intrinsics.checkNotNull(object5, a<"w">(6598, 1205991167271698345L ^ var1));
         ((tb)object5).b(ix, (char)j, (short)kx);
         if (var1 > 0L && var1 > 0L) {
            continue;
         }
         break;
      }
   }

   public final void j(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/un.txt]
   }

   @Flow
   private final void O(FilesDraggedEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/un.txt]
   }

   @Flow
   private final void N(PlayerUpdateEvent var1) {
      long ix = b ^ 90292391724734L;
      long j = ix ^ 37796335421676L;
      long i2 = ix ^ 126371100317275L;
      int kx = (int)((ix ^ 126371100317275L) >>> 48);
      int l = (int)((ix ^ 126371100317275L) << 16 >>> 48);
      int i1 = (int)(i2 << 32 >>> 32);
      int k1 = xm.a<"m">(-7191624644304513132L, ix);

      ii ii;
      label26: {
         label25: {
            try {
               ii = U;
               l1 = lz.B(j).gui.screen() instanceof ConfigScreen;
               if (k1 != 0) {
                  break label26;
               }

               if (l1 != 0) {
                  break label25;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -7083372810860687472L, ix);
            }

            l1 = b<"m">(3749, 5847121164397105248L ^ ix);
            break label26;
         }

         l1 = b<"m">(29662, 1476205312341323034L ^ ix);
      }

      int j1 = l1;
      if (ii.m((short)kx, (char)l, j1, i1)) {
         tf tf = tf.a;
         byte b0 = 0;
         boolean flag = false;
         tf.r().execute(new zw(b0));
      }
   }

   private static final Unit Q(JsonBuilder var0) {
      long ix = b ^ 103871742611015L;
      Intrinsics.checkNotNullParameter(var0, a<"w">(26673, 1999030159458190769L ^ ix));
      var0.setPrettyPrint(true);
      var0.setIgnoreUnknownKeys(true);
      var0.setEncodeDefaults(true);
      return Unit.INSTANCE;
   }

   static {
      long l1 = b ^ 125528401441125L;
      int i2 = (int)((l1 ^ 122622183655197L) >>> 56);
      long j2 = (l1 ^ 122622183655197L) << 8 >>> 8;
      long k2 = l1 ^ 107928755701369L;
      long l2 = l1 ^ 83472546647751L;
      long i3 = l1 ^ 40196604365143L;
      long l6 = l1 ^ 31077691624948L;
      int j3 = (int)((l1 ^ 31077691624948L) >>> 56);
      int k3 = (int)((l1 ^ 31077691624948L) << 8 >>> 32);
      int l3 = (int)(l6 << 40 >>> 40);
      long i4 = l1 ^ 69088510176951L;
      long j4 = l1 ^ 81596454705692L;
      long k4 = l1 ^ 58070044540991L;
      l6 = l1 ^ 95693195690812L;
      int l4 = (int)((l1 ^ 95693195690812L) >>> 48);
      int i5 = (int)((l1 ^ 95693195690812L) << 16 >>> 32);
      int j5 = (int)(l6 << 48 >>> 48);
      long k5 = l1 ^ 110883011373912L;
      xm.a<"m">(0, 3079849441090116606L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[14];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/un/1.txt>";
      int k1 = 2264 /* encrypted table #0, raw/blobs/un/0.txt */;
      char c0 = '0';
      int l5 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l5, l5 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((l5 += c0) >= k1) {
                     c = astring;
                     e = new String[14];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[6];
                     int j = 0;
                     String s = "\u001d\u00c9gV$n\u00e6Y\u00e7+\u001d8:U\u00a1\u0014\u0015\u0086\u00ff\u00c5(\u00a9\u00c6\u001c\u00ea\u0012\u00fd\u000f\u00f6\u00f8\u00e8\u00b2";
                     int kx = "\u001d\u00c9gV$n\u00e6Y\u00e7+\u001d8:U\u00a1\u0014\u0015\u0086\u00ff\u00c5(\u00a9\u00c6\u001c\u00ea\u0012\u00fd\u000f\u00f6\u00f8\u00e8\u00b2"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int i6 = j++;
                        long j6 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = j6;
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
                           long k6 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[i6] = k6;
                                 if (b0 >= kx) {
                                    g = along;
                                    h = new Integer[6];
                                    W = new un();
                                    d = JsonKt.Json$default(null, un::Q, 1, null);
                                    V = new c0(k5, d);
                                    E = new wd((byte)i2, d, V, j2);
                                    N = new wk(l2, d, V);
                                    w = new wa(k2, d, V);
                                    k = new st(j4, d);
                                    J = new mi(k4, d);
                                    M = new cq((byte)j3, k3, d, l3);
                                    T = new oq((short)l4, i5, d, (char)j5);
                                    a = new wz(d, V, i3);
                                    U = new ii();
                                    W.J(i4);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i6] = k6;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 s = "8L\u0017\u0098\u00e6\u001dx\u0014!I\u00b0:#\f\u00c9\u00df";
                                 kx = "8L\u0017\u0098\u00e6\u001dx\u0014!I\u00b0:#\f\u00c9\u00df".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i6 = j++;
                           j6 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b4 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(l5);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l5 += c0) < k1) {
                     c0 = s1.charAt(l5);
                     continue label54;
                  }

                  s1 = "\u00f7\u00d1\t\u0093\u00d9\u00c2\u00a4d\u008ccjF[wX_(\u00e4[\u00c6\u0002\u0086\u0083\u00d2\u00aaT4\u00b3QD\u00e7\u00b2m\u00e1J\u001f\u0005\u00c5\u00d3\u00de\u00b9#P_/\u008c\u00c9\u0093i_\u0097\u001b\u00ea\u00a33f1";
                  k1 = "\u00f7\u00d1\t\u0093\u00d9\u00c2\u00a4d\u008ccjF[wX_(\u00e4[\u00c6\u0002\u0086\u0083\u00d2\u00aaT4\u00b3QD\u00e7\u00b2m\u00e1J\u001f\u0005\u00c5\u00d3\u00de\u00b9#P_/\u008c\u00c9\u0093i_\u0097\u001b\u00ea\u00a33f1"
                     .length();
                  c0 = 16;
                  l5 = -1;
            }

            s2 = s1.substring(++l5, l5 + c0);
            b1 = 0;
         }
      }
   }

   public static void Y(int var0) {
      S = var0;
   }

   public static int H() {
      return S;
   }

   public static int Y() {
      int ix = H();

      try {
         return ix == 0 ? 100 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 31160;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])f.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/un", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[ix].getBytes("ISO-8859-1");
         e[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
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
         throw new RuntimeException("su/catlean/un" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 16900;
      if (h[ix] == null) {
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
         long j = g[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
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
            throw new RuntimeException("su/catlean/un", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = kx;
      }

      return h[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int kx = b(ix, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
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
         throw new RuntimeException("su/catlean/un" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
