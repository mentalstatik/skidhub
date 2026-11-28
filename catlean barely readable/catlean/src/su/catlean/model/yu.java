package su.catlean.model;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.InputEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.CrosshairRenderEvent;
import su.catlean.event.events.render.FrameBufferEvent;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.event.events.render.ScreenMouseCoordsEvent;
import su.catlean.model.types.op;
import su.catlean.net.su;
import su.catlean.render._m;
import su.catlean.render.ed;

public final class yu implements op {
   @NotNull
   public static final yu s;
   @NotNull
   private static List h;
   @NotNull
   private static final _m b;
   @NotNull
   private static List U;
   @NotNull
   private static List d;
   @Nullable
   private static ed v;
   @Nullable
   private static ed Y;
   private static float I;
   private static float j;
   public static final float z = 5.0F;
   private static String[] P;
   private static final long a = xf.a(-24192018837184516L, -5629410747095846429L, MethodHandles.lookup().lookupClass()).a(76306158402478L);
   private static final String[] c;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] i;
   private static final Map k;

   private yu() {
   }

   @NotNull
   public final List l() {
      return h;
   }

   public final void o(long var1, @NotNull List var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"g">(14463, 8739632654317628244L ^ var1));
      h = var3;
   }

   @NotNull
   public final _m K() {
      return b;
   }

   @NotNull
   public final List e() {
      return U;
   }

   public final void U(long var1, @NotNull List var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"g">(14463, 8739571885585450601L ^ var1));
      U = var3;
   }

   @NotNull
   public final List C() {
      return d;
   }

   public final void Y(long var1, @NotNull List var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"g">(15518, 3958113337239613972L ^ var1));
      d = var3;
   }

   @Nullable
   public final ed b() {
      return v;
   }

   public final void l(@Nullable ed var1) {
      v = var1;
   }

   @Nullable
   public final ed a() {
      return Y;
   }

   public final void a(@Nullable ed var1) {
      Y = var1;
   }

   public final float x() {
      return I;
   }

   public final void r(float var1) {
      I = var1;
   }

   public final float z() {
      return j;
   }

   public final void b(float var1) {
      j = var1;
   }

   @Flow
   private final void X(ScreenMouseCoordsEvent var1) {
      I = var1.getX();
      j = var1.getY();
   }

   @Flow
   private final void v(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/yu.txt]
   }

   @Flow(
      priority = -20
   )
   private final void B(Render2DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/yu.txt]
   }

   @Flow
   private final void G(InputEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/yu.txt]
   }

   @Flow
   private final void W(FrameBufferEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/yu.txt]
   }

   @Flow
   private final void P(CrosshairRenderEvent var1) {
      long ix = a ^ 39295104539359L;
      long i1 = ix ^ 70538997586058L;
      int jx = (int)((ix ^ 70538997586058L) >>> 32);
      int kx = (int)((ix ^ 70538997586058L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);

      try {
         if (ep.R.t(jx, (short)kx, (char)l)) {
            var1.cancel();
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2664987272729191123L, ix);
      }
   }

   private final void k(long var1) {
      var1 = a ^ var1;
      List list = h;
      ed[] aed = new ed[b<"c">(2267, 3594929998773146971L ^ var1)];
      aed[0] = e7.H;
      aed[1] = er.q;
      aed[2] = eq.w;
      aed[3] = ee.H;
      aed[4] = mv.Z;
      aed[5] = mj.l;
      aed[b<"c">(13343, 2351479374761355654L ^ var1)] = mn.f;
      aed[b<"c">(16787, 7226992340563434521L ^ var1)] = m2.r;
      aed[b<"c">(8818, 454649521400479729L ^ var1)] = m6.o;
      aed[b<"c">(16208, 3905394396005720799L ^ var1)] = eh.b;
      aed[b<"c">(3480, 5147086639725694981L ^ var1)] = m4.k;
      aed[b<"c">(1555, 4310968688840661905L ^ var1)] = el.j;
      aed[b<"c">(32103, 8879104021641994495L ^ var1)] = e0.q;
      aed[b<"c">(7748, 8688463127924392905L ^ var1)] = ei.m;
      aed[b<"c">(22610, 4216785414419842515L ^ var1)] = e3.o;
      aed[b<"c">(18733, 3296723233479595190L ^ var1)] = et.j;
      aed[b<"c">(27723, 801920157036753351L ^ var1)] = ms.Z;
      aed[b<"c">(15139, 2100602316374894245L ^ var1)] = m8.W;
      aed[b<"c">(1191, 2632075397531293993L ^ var1)] = ep.R;
      aed[b<"c">(22521, 4764516345871796848L ^ var1)] = ew.X;
      aed[b<"c">(23037, 6475955727078917242L ^ var1)] = ey.k;
      aed[b<"c">(18723, 8060779267208418489L ^ var1)] = e5.F;
      aed[b<"c">(7865, 5448280131963634492L ^ var1)] = ec.G;
      list.addAll(CollectionsKt.listOf(aed));
   }

   public final void p(long param1, @NotNull ed param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/yu.txt]
   }

   public final void I(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 36892596274298L;
      Iterable iterable = h;
      boolean flag = false;

      for (Object object : iterable) {
         ed ed = (ed)object;
         boolean flag1 = false;
         this.Q(ix, ed);
         if (var1 > 0L && var1 > 0L) {
            continue;
         }
         break;
      }
   }

   private final void Q(long var1, ed var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 8707758420271L;
      long jx = var1 ^ 26410896580918L;
      Iterable iterable = var3.o();
      boolean flag = false;

      for (Object object : iterable) {
         Setting hs = (Setting)object;
         boolean flag1 = false;
         Iterable iterable1 = un.W.R().F(ix).q();
         if (var1 >= 0L) {
            Iterator iterator = iterable1.iterator();

            Object object3;
            label79:
            while (true) {
               if (!iterator.hasNext()) {
                  object3 = null;
                  break;
               }

               Object object1 = iterator.next();
               object3 = (Logger)object1;

               while (true) {
                  oe oex = (oe)object3;
                  boolean flag2 = false;
                  if (!Intrinsics.areEqual(oex.l(), var3.U())) {
                     break;
                  }

                  object3 = (Logger)object1;
                  if (var1 >= 0L) {
                     break label79;
                  }
               }
            }

            label90: {
               try {
                  object3 = (oe)object3;
                  if ((oe)object3 == null) {
                     break label90;
                  }
               } catch (Exception exception2) {
                  throw xm.a<"m">(exception2, 4456325769541909489L, var1);
               }

               oe oex = (oe)object3;
               Iterable iterable2 = oex.J();
               Iterator iterator1 = iterable2.iterator();

               label61:
               while (true) {
                  if (iterator1.hasNext()) {
                     Object object2 = iterator1.next();
                     object3 = object2;

                     while (true) {
                        s7 s7x = (s7)object3;
                        boolean flag3 = false;
                        if (!Intrinsics.areEqual(s7x.a(), hs.J())) {
                           continue label61;
                        }

                        object3 = object2;
                        if (var1 >= 0L) {
                           break label61;
                        }
                     }
                  }

                  object3 = null;
                  break;
               }

               try {
                  object3 = (s7)object3;
                  if ((s7)object3 == null) {
                     break label90;
                  }
               } catch (Exception exception1) {
                  throw xm.a<"m">(exception1, 4456325769541909489L, var1);
               }

               s7 s7x = (s7)object3;

               try {
                  hs.e(s7x.Q(), jx);
               } catch (Exception exception) {
                  hs.w();
                  object3 = lz.c();
                  String s3 = hs.d();
                  String s4 = var3.i();
                  String sx = exception.getMessage();
                  String s1 = s4;
                  String s2 = s3;
                  object3.warn(
                     a<"g">(21605, 5305155209543984318L ^ var1)
                        + s2
                        + a<"g">(10765, 5329962871313521370L ^ var1)
                        + s1
                        + a<"g">(28322, 2004072143892225655L ^ var1)
                        + sx
                  );
               }
            }

            if (var1 >= 0L) {
               continue;
            }
         }
         break;
      }
   }

   private static final boolean B(wg var0, Color var1, _u var2) {
      long ix = a ^ 15772694877185L;
      long jx = ix ^ 65933961639278L;
      long kx = ix ^ 138475816600806L;
      Intrinsics.checkNotNullParameter(var2, a<"g">(5651, 3321220949208747714L ^ ix));
      var0.K(jx, var2.a(), var2.r(), var2.k() + var2.y(), 0.0F)
         .q(var1, kx)
         .K(jx, var2.a(), var2.r() + var2.G(), var2.k() + var2.y(), 0.0F)
         .q(var1, kx)
         .K(jx, var2.a(), var2.r() + var2.G(), var2.k(), 0.0F)
         .q(var1, kx)
         .K(jx, var2.a(), var2.r(), var2.k(), 0.0F)
         .q(var1, kx);
      return true;
   }

   private static final boolean V(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final boolean a(zm var0) {
      long ix = a ^ 9430619474938L;
      int jx = (int)((ix ^ 35416272304213L) >>> 48);
      long kx = (ix ^ 35416272304213L) << 16 >>> 16;
      Intrinsics.checkNotNullParameter(var0, a<"g">(17586, 6376775042157101983L ^ ix));
      su.catlean.game.z.K(
         var0.l(), var0.g(), var0.e(), var0.v(), (short)jx, kx, var0.N(), var0.B(), null, null, var0.Z(), b<"c">(24989, 767738147357962787L ^ ix), null
      );
      return true;
   }

   private static final boolean p(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long l1 = a ^ 31312094233050L;
      long i2 = l1 ^ 3120228350371L;
      long j2 = l1 ^ 107468470502518L;
      String[] astring1 = new String[3];
      xm.a<"m">(astring1, -9180862709782284051L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[10];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/yu/2.txt>";
      int k1 = 715 /* encrypted table #0, raw/blobs/yu/0.txt */;
      char c0 = 16;
      int k2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int j3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (j3) {
               case 0:
                  astring[j1++] = s3;
                  if ((k2 += c0) >= k1) {
                     c = astring;
                     e = new String[10];
                     k = new HashMap(13);
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[21];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/yu/3.txt>";
                     int kx = 605 /* encrypted table #1, raw/blobs/yu/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        j3 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(j3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        j3 = jx++;
                        long l2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = l2;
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
                           long i3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[j3] = i3;
                                 if (b0 >= kx) {
                                    g = along;
                                    i = new Integer[21];
                                    s = new yu();
                                    h = new ArrayList();
                                    b = new _m();
                                    U = new ArrayList();
                                    d = new ArrayList();
                                    s.k(j2);
                                    s.I(i2);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j3] = i3;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 sx = "W\u0018w+\u00bc$9pL/\u000b\u00deW!4 ";
                                 kx = "W\u0018w+\u00bc$9pL/\u000b\u00deW!4 ".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j3 = jx++;
                           l2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k2 += c0) < k1) {
                     c0 = s1.charAt(k2);
                     continue label54;
                  }

                  s1 = "[\u00bb\rR\u00c2\u001cYJ5\u00f8YR\u00af\u00e5\u001f\u00970\u00db2\u001e\u0098O))\u0088;\u00f8\u0085\u00cb\"BW\u0011\u00a7\u0086\u00d4e\u00b6\u00cb*\u00e1\u00a4\u00cd\u0083\u00f3\u007fl\u0087\u0003\u00e8;;\u009a3zG\u00bc\u00e0\u000e\u001dL<Tfb";
                  k1 = "[\u00bb\rR\u00c2\u001cYJ5\u00f8YR\u00af\u00e5\u001f\u00970\u00db2\u001e\u0098O))\u0088;\u00f8\u0085\u00cb\"BW\u0011\u00a7\u0086\u00d4e\u00b6\u00cb*\u00e1\u00a4\u00cd\u0083\u00f3\u007fl\u0087\u0003\u00e8;;\u009a3zG\u00bc\u00e0\u000e\u001dL<Tfb"
                     .length();
                  c0 = 16;
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            j3 = 0;
         }
      }
   }

   public static void T(String[] var0) {
      P = var0;
   }

   public static String[] P() {
      return P;
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int kx = 0; kx < jx; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < jx - 2) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 19645;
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
            throw new RuntimeException("su/catlean/yu", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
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
      long jx = (Long)var3[1];
      String sx = a(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/yu" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 6181;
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
         long jx = g[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])k.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/yu", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         i[ix] = kx;
      }

      return i[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int kx = b(ix, jx);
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
         throw new RuntimeException("su/catlean/yu" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
