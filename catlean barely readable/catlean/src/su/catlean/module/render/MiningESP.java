package su.catlean.module.render;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.mixin.accessors.InteractionManagerAccessor;
import su.catlean.model.l;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class MiningESP extends Module {
   @NotNull
   public static final MiningESP L;
   static final KProperty[] j;
   @NotNull
   private static final BoolSetting c;
   @NotNull
   private static final EnumSetting h;
   @NotNull
   private static final ColorSetting s;
   @NotNull
   private static final ColorSetting e;
   @NotNull
   private static final ColorSetting d;
   private static float Z;
   private static float N;
   @NotNull
   private static final CopyOnWriteArrayList p;
   private static final long a = xf.a(-488651696744482L, -2010149282289527216L, MethodHandles.lookup().lookupClass()).a(226513030577786L);
   private static final String[] g;
   private static final String[] i;
   private static final Map n = new HashMap(13);
   private static final long[] o;
   private static final Integer[] q;
   private static final Map r;

   private MiningESP(int var1, char var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 104299415642436L;
      super(b<"i">(10910, 1217401425666975577L ^ ix), SubCategories.V(), null, jx, 4, null);
   }

   private final boolean s(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 55896689852168L;
      return (Boolean)c.p(this, ix, j[0]);
   }

   private final hd S(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 117161303874776L;
      return (hd)h.p(this, ix, j[1]);
   }

   private final Color c(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 74597784645690L;
      return (Color)s.p(this, ix, j[2]);
   }

   private final Color U(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 131845153020377L;
      return (Color)e.p(this, ix, j[3]);
   }

   private final Color x(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 83797406538552L;
      return (Color)d.p(this, ix, j[4]);
   }

   @Flow
   private final void k(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/MiningESP.txt]
   }

   @Flow
   private final void Q(PlayerUpdateEvent var1) {
      long ix = a ^ 44454787729295L;
      long jx = ix ^ 36390923382076L;
      p.removeIf(MiningESP::a);
      N = Z;
      MultiPlayerGameMode multiplayergamemode = lz.j(jx);
      Intrinsics.checkNotNull(multiplayergamemode, b<"i">(18242, 5656392292163892989L ^ ix));
      Z = ((InteractionManagerAccessor)multiplayergamemode).getCurBlockDamageMP();
   }

   @Flow
   public final void d(@NotNull Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/MiningESP.txt]
   }

   private final void v(long var1, BlockPos var3, float var4) {
      var1 = a ^ var1;
      long ix = var1 ^ 76196515970542L;
      long jx = var1 ^ 68523523912317L;
      long k = var1 ^ 32721069824660L;
      long l = var1 ^ 82521131866442L;
      long i1 = (var1 ^ 94652745839061L) >>> 16;
      int j1 = (int)((var1 ^ 94652745839061L) << 48 >>> 48);
      long k1 = var1 ^ 139896802439337L;
      long l1 = var1 ^ 75743058096712L;
      int i2 = (int)((var1 ^ 14048098200682L) >>> 32);
      int j2 = (int)((var1 ^ 14048098200682L) << 32 >>> 32);
      long k2 = var1 ^ 138283678049109L;
      AABB aabb = this.u(var3, i2, var4, j2);
      h3.f(h3.M, aabb, ix, sf.q.P(this.c(l), this.U(k1), var4, jx), null, 4, null);
      h3.w(k2, h3.M, aabb, sf.q.x(k, sf.q.P(this.c(l), this.U(k1), var4, jx), 1.0F), null, 4, null);
      h3 h3 = h3.M;
      String sx = (int)(var4 * c<"v">(1777, 7416461481266994006L ^ var1)) + "%";
      Vec3 vec3 = aabb.getCenter();
      Intrinsics.checkNotNullExpressionValue(vec3, b<"i">(24838, 3445492670131695546L ^ var1));
      h3.G(h3, i1, sx, vec3, this.x(l1), 0.0F, 0.0F, false, (char)j1, null, c<"v">(24754, 8565361524567653649L ^ var1), null);
   }

   private final AABB u(BlockPos var1, int var2, float var3, int var4) {
      long ix = ((long)var2 << 32 | (long)var4 << 32 >>> 32) ^ a;
      long jx = ix ^ 56471326728424L;

      label49: {
         label50: {
            label51: {
               try {
                  switch (iv.o[this.S(jx).ordinal()]) {
                     case 1:
                        return new AABB(var1);
                     case 2:
                        break label49;
                     case 3:
                        break label50;
                     case 4:
                        break label51;
                     case 5:
                        break;
                     default:
                        throw new NoWhenBranchMatchedException();
                  }
               } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
                  throw xm.a<"m">(nowhenbranchmatchedexception, 1532447363499823054L, ix);
               }

               AABB aabb = new AABB(var1).setMaxY((double)var1.getY() + (1.0F - var3));
               Intrinsics.checkNotNull(aabb);
               return aabb;
            }

            AABB aabb1 = new AABB(var1).setMaxY((double)var1.getY() + var3);
            Intrinsics.checkNotNull(aabb1);
            return aabb1;
         }

         AABB aabb2 = new AABB(var1).contract(var3, var3, var3).move((double)var3 / 2.0F, (double)var3 / 2.0F, (double)var3 / 2.0F);
         Intrinsics.checkNotNull(aabb2);
         return aabb2;
      }

      float f = 1.0F - var3;
      AABB aabb3 = new AABB(var1).contract(f, f, f).move((double)f / 2.0F, (double)f / 2.0F, (double)f / 2.0F);
      Intrinsics.checkNotNull(aabb3);
      return aabb3;
   }

   private static final boolean h(c7 var0) {
      long ix = a ^ 44180625548427L;
      long jx = ix ^ 95759195124052L;
      return var0.J(jx);
   }

   private static final boolean a(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long l1 = a ^ 25780250708913L;
      long i2 = l1 ^ 82054688366749L;
      long j2 = l1 ^ 68180765957368L;
      long k4 = l1 ^ 28575936350581L;
      int k2 = (int)((l1 ^ 28575936350581L) >>> 32);
      int l2 = (int)((l1 ^ 28575936350581L) << 32 >>> 48);
      int i3 = (int)(k4 << 48 >>> 48);
      long j3 = l1 ^ 86772453284975L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[22];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/MiningESP/1.txt>";
      int k1 = 3382 /* encrypted table #0, raw/blobs/MiningESP/0.txt */;
      char c0 = ' ';
      int k3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++k3, k3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((k3 += c0) >= k1) {
                     g = astring;
                     i = new String[22];
                     r = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[8];
                     int jx = 0;
                     String sx = "\u0096q\u0080\u00f3k\u0081$[pW\u00d0\u00b4\u0091\u00ad\u00a7\u0016\u0015n\u00e1\u0088\u00f3!\u00c0\u00b9\u00e8\u0006\u0006\u00c0\u0085\u0004\u00bb\u00e3\\\u009fCoi6\u00a3\u0095I\u0089\u00ce\u0083\u00d0nIF";
                     int k = "\u0096q\u0080\u00f3k\u0081$[pW\u00d0\u00b4\u0091\u00ad\u00a7\u0016\u0015n\u00e1\u0088\u00f3!\u00c0\u00b9\u00e8\u0006\u0006\u00c0\u0085\u0004\u00bb\u00e3\\\u009fCoi6\u00a3\u0095I\u0089\u00ce\u0083\u00d0nIF"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int l3 = jx++;
                        long i4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = i4;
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
                           long j4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[l3] = j4;
                                 if (b0 >= k) {
                                    o = along;
                                    q = new Integer[8];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          MiningESP.class, b<"i">(28432, 530929260552245910L ^ l1), b<"i">(24187, 6237530516808459240L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          MiningESP.class, b<"i">(16886, 9127206453084617833L ^ l1), b<"i">(11127, 3602351645434091242L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(MiningESP.class, b<"i">(220, 740279700651359565L ^ l1), b<"i">(12175, 669751994315444744L ^ l1), 0),
                                       new PropertyReference1Impl(
                                          MiningESP.class, b<"i">(30929, 9144169941265564996L ^ l1), b<"i">(27790, 4057500772059894041L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          MiningESP.class, b<"i">(23553, 4032006610177974687L ^ l1), b<"i">(11411, 7299097706943385873L ^ l1), 0
                                       )
                                    };
                                    j = akproperty;
                                    L = new MiningESP(k2, (char)l2, (short)i3);
                                    c = SettingFactory.r(L, b<"i">(15384, 8286459141843681674L ^ l1), true, null, null, c<"v">(17227, 2557048084307160527L ^ l1), j2, null);
                                    h = SettingFactory.P(
                                       L, b<"i">(31154, 3384031110540641318L ^ l1), hd.SHRINK, i2, null, null, c<"v">(25178, 4477400930050084058L ^ l1), null
                                    );
                                    s = SettingFactory.T(
                                       L,
                                       b<"i">(14551, 3411027775577556295L ^ l1),
                                       new Color(
                                          c<"v">(20456, 5880302502021210473L ^ l1),
                                          c<"v">(21560, 2179668518071614139L ^ l1),
                                          c<"v">(21560, 2179668518071614139L ^ l1),
                                          c<"v">(15192, 5278294515219715549L ^ l1)
                                       ),
                                       j3,
                                       null,
                                       null,
                                       c<"v">(25178, 4477400930050084058L ^ l1),
                                       null
                                    );
                                    e = SettingFactory.T(
                                       L,
                                       b<"i">(25502, 3334934542492950020L ^ l1),
                                       new Color(
                                          c<"v">(21560, 2179668518071614139L ^ l1),
                                          c<"v">(21560, 2179668518071614139L ^ l1),
                                          c<"v">(21560, 2179668518071614139L ^ l1),
                                          c<"v">(1777, 7416523032461633651L ^ l1)
                                       ),
                                       j3,
                                       null,
                                       null,
                                       c<"v">(25178, 4477400930050084058L ^ l1),
                                       null
                                    );
                                    d = SettingFactory.T(
                                       L,
                                       b<"i">(22179, 524334352377408319L ^ l1),
                                       new Color(
                                          c<"v">(21560, 2179668518071614139L ^ l1),
                                          c<"v">(21560, 2179668518071614139L ^ l1),
                                          c<"v">(21560, 2179668518071614139L ^ l1),
                                          c<"v">(21560, 2179668518071614139L ^ l1)
                                       ),
                                       j3,
                                       null,
                                       null,
                                       c<"v">(25178, 4477400930050084058L ^ l1),
                                       null
                                    );
                                    p = new CopyOnWriteArrayList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = j4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u00e4mam\u00e9\u0017\u0084\u0012vBZ\u00c5\u00f3G\u00fb\u0081";
                                 k = "\u00e4mam\u00e9\u0017\u0084\u0012vBZ\u00c5\u00f3G\u00fb\u0081".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l3 = jx++;
                           i4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(k3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k3 += c0) < k1) {
                     c0 = s1.charAt(k3);
                     continue label54;
                  }

                  s1 = "0M\u00efK&uG\u0098\u00fd\u00c4>_\u0007\u00e2\u00d5\u0080ZR\u00b5/.\u0084g\u00e48\u00c3\u00b9.q\u00ad\u00a8.\u00dd\u00bb\u00a5\u00abY\u00fd\u0088\u008b\u00b1\u00ebi\u00b6\u0088L\u0007d\u00ef\u00a2\u001b\u001e+\u00ad\u0007\u00a5\u00ef\u0013\u00f1\u00b6*(]\u00c4^\u00b0\u00d0\u00ac|\u001fX\u009a\"\u0090`\u00ef\u00c4\u00af\u0093\u00d0,";
                  k1 = "0M\u00efK&uG\u0098\u00fd\u00c4>_\u0007\u00e2\u00d5\u0080ZR\u00b5/.\u0084g\u00e48\u00c3\u00b9.q\u00ad\u00a8.\u00dd\u00bb\u00a5\u00abY\u00fd\u0088\u008b\u00b1\u00ebi\u00b6\u0088L\u0007d\u00ef\u00a2\u001b\u001e+\u00ad\u0007\u00a5\u00ef\u0013\u00f1\u00b6*(]\u00c4^\u00b0\u00d0\u00ac|\u001fX\u009a\"\u0090`\u00ef\u00c4\u00af\u0093\u00d0,"
                     .length();
                  c0 = 24;
                  k3 = -1;
            }

            s2 = s1.substring(++k3, k3 + c0);
            b1 = 0;
         }
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 3849;
      if (i[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])n.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/e4", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = g[ix].getBytes("ISO-8859-1");
         i[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return i[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String sx = b(ix, jx);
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
         throw new RuntimeException("su/catlean/e4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 23578;
      if (q[ix] == null) {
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
         long jx = o[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])r.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               r.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/e4", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         q[ix] = k;
      }

      return q[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = c(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/e4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
