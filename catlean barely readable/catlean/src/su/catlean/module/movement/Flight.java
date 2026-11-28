package su.catlean.module.movement;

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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.network.SendPacket;
import su.catlean.event.events.player.MoveEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.PreSyncEvent;
import su.catlean.module.Module;

public final class Flight extends Module {
   @NotNull
   public static final Flight o;
   static final KProperty[] V;
   @NotNull
   private static final EnumSetting g;
   @NotNull
   private static final FloatSetting r;
   @NotNull
   private static final FloatSetting t;
   @NotNull
   private static final BoolSetting j;
   @Nullable
   private static Vec3 B;
   private static final long a = xf.a(-5010117900912494863L, 6685439638754149004L, MethodHandles.lookup().lookupClass()).a(202887372779266L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map n;

   private Flight(int var1, long var2) {
      long ix = ((long)var1 << 32 | var2 << 32 >>> 32) ^ a;
      long jx = ix ^ 36117952662910L;
      super(b<"l">(16274, 5756536235180864418L ^ ix), SubCategories.k(), null, jx, 4, null);
   }

   private final uy f(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 105994432920606L;
      return (uy)g.p(this, ix, V[0]);
   }

   private final float G(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 131760542675034L;
      return ((Number)r.p(this, ix, V[1])).floatValue();
   }

   private final float C(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 59687387562183L;
      return ((Number)t.p(this, ix, V[2])).floatValue();
   }

   private final boolean w(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 126191904822173L;
      return (Boolean)j.p(this, ix, V[3]);
   }

   @Flow
   private final void r(PreSyncEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Flight.txt]
   }

   @Flow
   public final void d(@NotNull PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Flight.txt]
   }

   @Flow
   private final void M(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Flight.txt]
   }

   @Flow
   private final void T(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Flight.txt]
   }

   @Flow
   public final void b(@NotNull MoveEvent var1) {
      long ix = a ^ 132925991879568L;
      long jx = ix ^ 92340219125623L;
      long k = ix ^ 104656662474346L;
      long k1 = ix ^ 22284828573269L;
      int l = (int)((ix ^ 22284828573269L) >>> 48);
      int i1 = (int)((ix ^ 22284828573269L) << 16 >>> 32);
      int j1 = (int)(k1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, b<"l">(17364, 6218647688734312514L ^ ix));
      if (this.f(k) == uy.GRIM_GLIDE) {
         double[] adouble = kk.C(kk.Q, (short)l, i1, (char)j1, 0.3F, false, 1.0F, 0.0F, 0.0F, c<"a">(17542, 7628387739926178361L ^ ix), null);
         var1.cancel();
         var1.setY(-0.03);
         var1.setX(adouble[0]);
         var1.setZ(adouble[1]);
         lz.l(jx).setDeltaMovement(var1.getX(), -0.03, var1.getZ());
      }
   }

   @Override
   public void P(long var1) {
      long ix = var1 ^ 6746748052748L;
      int k = xm.a<"m">(1364143476711102161L, var1);
      lz.l(ix).getAbilities().flying = false;
      int jx = k;

      try {
         lz.l(ix).getAbilities().setFlyingSpeed(0.05F);
         if (xm.a<"m">(1303983300100320594L, var1) != 0) {
            xm.a<"m">(++jx, 1335590731263023424L, var1);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1358581686816191536L, var1);
      }
   }

   private static final boolean k() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Flight.txt]
   }

   static {
      long l1 = a ^ 79529772972767L;
      long i2 = l1 ^ 101213413327386L;
      long j2 = l1 ^ 45843925742598L;
      int k2 = (int)((l1 ^ 62528413029409L) >>> 32);
      long l2 = (l1 ^ 62528413029409L) << 32 >>> 32;
      long i3 = l1 ^ 44735831277183L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[15];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/Flight/1.txt>";
      int k1 = 1299 /* encrypted table #0, raw/blobs/Flight/0.txt */;
      char c0 = 16;
      int j3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j3, j3 + c0);
         int i4 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (i4) {
               case 0:
                  astring[j1++] = s3;
                  if ((j3 += c0) >= k1) {
                     c = astring;
                     d = new String[15];
                     n = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[7];
                     int jx = 0;
                     String s = "\u00c9 \u00f7\u00b7\u00c9:\u0086\u00f6\u00f5\u0004\u00c0\u00ffK=\u00a7\u00f0z\u008b!\u00e3\u00d3\u00dc\u00ac\u00e2\u00a2\b\u009a:\u00a9QI^\u00c3b?\u00f6{J\u00a9\u008c";
                     int k = "\u00c9 \u00f7\u00b7\u00c9:\u0086\u00f6\u00f5\u0004\u00c0\u00ffK=\u00a7\u00f0z\u008b!\u00e3\u00d3\u00dc\u00ac\u00e2\u00a2\b\u009a:\u00a9QI^\u00c3b?\u00f6{J\u00a9\u008c"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        i4 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(i4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i4 = jx++;
                        long k3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = k3;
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
                           long l3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[i4] = l3;
                                 if (b0 >= k) {
                                    h = along;
                                    i = new Integer[7];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          Flight.class, b<"l">(30400, 5943266168418354196L ^ l1), b<"l">(5572, 8732038515908290331L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          Flight.class, b<"l">(29756, 7057184618685974242L ^ l1), b<"l">(9722, 7939091014851991330L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(Flight.class, b<"l">(7464, 3009122916221464562L ^ l1), b<"l">(4422, 7795976212499473309L ^ l1), 0),
                                       new PropertyReference1Impl(
                                          Flight.class, b<"l">(17696, 7246672040833677309L ^ l1), b<"l">(10997, 7161862094092998691L ^ l1), 0
                                       )
                                    };
                                    V = akproperty;
                                    o = new Flight(k2, l2);
                                    g = SettingFactory.P(
                                       o, b<"l">(2198, 6156829097835215430L ^ l1), uy.Vanilla, i2, null, null, c<"a">(12208, 6275591798013573185L ^ l1), null
                                    );
                                    r = SettingFactory.H(
                                       o,
                                       b<"l">(31364, 7196204504065034325L ^ l1),
                                       1.0F,
                                       RangesKt.rangeTo(0.0F, 10.0F),
                                       null,
                                       null,
                                       c<"a">(6516, 6892179021199806081L ^ l1),
                                       null,
                                       j2
                                    );
                                    t = SettingFactory.H(
                                       o,
                                       b<"l">(3879, 7376766274559458811L ^ l1),
                                       0.78F,
                                       RangesKt.rangeTo(0.0F, 5.0F),
                                       null,
                                       null,
                                       c<"a">(5549, 2893866234298171993L ^ l1),
                                       null,
                                       j2
                                    );
                                    j = SettingFactory.r(o, b<"l">(3981, 856579528267939162L ^ l1), false, null, Flight::k, 4, i3, null);
                                    B = Vec3.ZERO;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = l3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "6\u00d7\u00b5\u009b\u00c4{\u008aFX\u00f5g\u00fd\u00c5+\u0083\u00ba";
                                 k = "6\u00d7\u00b5\u009b\u00c4{\u008aFX\u00f5g\u00fd\u00c5+\u0083\u00ba".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i4 = jx++;
                           k3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j3 += c0) < k1) {
                     c0 = s1.charAt(j3);
                     continue label54;
                  }

                  s1 = "\u00b61\u00e2\u00c9u\u00c4\u00b2\u00d2\u00a3*O\b{I\u00fa0\u0091U\u0017\u00eco\u00c0\u009d\u0086\u00f3\u00e6>\u00f8\u00da1i\u00e2\u0010\u00b3V\u00fd\u00f3\u00b2\u001b7\u00baT\u00df\u00ca`a\\\u00b9\u0094";
                  k1 = "\u00b61\u00e2\u00c9u\u00c4\u00b2\u00d2\u00a3*O\b{I\u00fa0\u0091U\u0017\u00eco\u00c0\u009d\u0086\u00f3\u00e6>\u00f8\u00da1i\u00e2\u0010\u00b3V\u00fd\u00f3\u00b2\u001b7\u00baT\u00df\u00ca`a\\\u00b9\u0094"
                     .length();
                  c0 = ' ';
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
            i4 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 8902;
      if (d[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bd", exception);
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
         d[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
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
         throw new RuntimeException("su/catlean/bd" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 2025;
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
         long jx = h[ix];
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
            throw new RuntimeException("su/catlean/bd", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         i[ix] = k;
      }

      return i[ix];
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
         throw new RuntimeException("su/catlean/bd" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
