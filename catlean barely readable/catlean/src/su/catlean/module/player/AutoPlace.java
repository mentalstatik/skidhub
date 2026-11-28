package su.catlean.module.player;

import java.awt.Color;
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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.module.Module;

public final class AutoPlace extends Module {
   @NotNull
   public static final AutoPlace G;
   static final KProperty[] o;
   @NotNull
   private static final BoolSetting a;
   @NotNull
   private static final FloatSetting R;
   @NotNull
   private static final ColorSetting i;
   @Nullable
   private static BlockHitResult M;
   private static int J;
   private static final long c = xf.a(1597234583445672759L, -973700643956001110L, MethodHandles.lookup().lookupClass()).a(95081459559482L);
   private static final String[] d;
   private static final String[] e;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] j;
   private static final Map n;

   private AutoPlace(int var1, short var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 107439073179555L;
      super(b<"u">(18580, 6688703842951909678L ^ ix), SubCategories.H(), null, jx, 4, null);
   }

   public final boolean J(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 13234514894096L;
      String[] astring = xm.a<"m">(945070313308680385L, var1);
      boolean flag = (Boolean)a.p(this, ix, o[0]);
      if (astring != null) {
         int jx = xm.a<"m">(992163235133616782L, var1);
         xm.a<"m">(++jx, 993989218427765983L, var1);
      }

      return flag;
   }

   private final float c(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 119482142024375L;
      return ((Number)R.p(this, ix, o[1])).floatValue();
   }

   private final Color b(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 137575864866019L;
      return (Color)i.p(this, ix, o[2]);
   }

   @Flow
   private final void o(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoPlace.txt]
   }

   @Flow
   private final void l(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoPlace.txt]
   }

   static {
      long l1 = c ^ 122327169793622L;
      long i2 = l1 ^ 11146343234727L;
      long j2 = l1 ^ 12357500171998L;
      long k4 = l1 ^ 104065815210613L;
      int k2 = (int)((l1 ^ 104065815210613L) >>> 32);
      int l2 = (int)((l1 ^ 104065815210613L) << 32 >>> 48);
      int i3 = (int)(k4 << 48 >>> 48);
      long j3 = l1 ^ 136154481210953L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[11];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/AutoPlace/1.txt>";
      int k1 = 976 /* encrypted table #0, raw/blobs/AutoPlace/0.txt */;
      char c0 = 24;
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
                     d = astring;
                     e = new String[11];
                     n = new HashMap(13);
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
                     String s = "1~\u00b4WZ)\u00eb\u00a65\u007fiDe\u00cf\u00a95\u00e6*\u00ba\u0000c2/\u00cf\u00e0\u00d9\u00c6N\u00c8\u00d3\u00c0\u00ea\r-\u008a\u00f4\u0019\u0096m\u00ceg\u00abc\u00f8l\u00bdX\u0097";
                     int k = "1~\u00b4WZ)\u00eb\u00a65\u007fiDe\u00cf\u00a95\u00e6*\u00ba\u0000c2/\u00cf\u00e0\u00d9\u00c6N\u00c8\u00d3\u00c0\u00ea\r-\u008a\u00f4\u0019\u0096m\u00ceg\u00abc\u00f8l\u00bdX\u0097"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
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
                                    h = along;
                                    j = new Integer[8];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(AutoPlace.class, b<"u">(5990, 4924074273954366024L ^ l1), b<"u">(7439, 3548191217319413800L ^ l1), 0),
                                       new PropertyReference1Impl(AutoPlace.class, b<"u">(65, 8161945921246008682L ^ l1), b<"u">(9123, 5849516439182259850L ^ l1), 0),
                                       new PropertyReference1Impl(AutoPlace.class, b<"u">(3949, 4942500004617329216L ^ l1), b<"u">(27803, 650076189835360689L ^ l1), 0)
                                    };
                                    o = akproperty;
                                    G = new AutoPlace(k2, (short)l2, i3);
                                    a = SettingFactory.r(G, b<"u">(13202, 6524798092942485178L ^ l1), true, null, null, c<"z">(27258, 802180783443180938L ^ l1), j2, null);
                                    R = SettingFactory.H(
                                       G,
                                       b<"u">(2428, 2279235911031102547L ^ l1),
                                       5.0F,
                                       RangesKt.rangeTo(0.0F, 6.0F),
                                       null,
                                       null,
                                       c<"z">(18892, 9138675468726820415L ^ l1),
                                       null,
                                       i2
                                    );
                                    i = SettingFactory.T(
                                       G,
                                       b<"u">(11063, 7917250131667336731L ^ l1),
                                       new Color(
                                          c<"z">(32671, 753662445866707049L ^ l1),
                                          c<"z">(25925, 9079117204002894512L ^ l1),
                                          c<"z">(30122, 8024618655641723485L ^ l1),
                                          c<"z">(11360, 1568848433377721234L ^ l1)
                                       ),
                                       j3,
                                       null,
                                       null,
                                       c<"z">(11634, 4893901465914292870L ^ l1),
                                       null
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = j4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00f2\u00ecA\u00e7w\u000f\u0012J\u0095G\u0012\u00a5\u0000\u00a7\u0083\u00b7";
                                 k = "\u00f2\u00ecA\u00e7w\u000f\u0012J\u0095G\u0012\u00a5\u0000\u00a7\u0083\u00b7".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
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

                  s1 = "\u008dQc\u0085\u00ce\u009d\u0086'\u0084~\u00fb\u00b2\u00d6\u00c1V\u00f3,\u0098\u0004\u00ea\u00b5\u000b\u0081F\u0018\u001b\u00c8\u0004|b|\u0014\u00a5.\u00bc\u00c7\u00cc\u0015\u00c2\u0088\u009d|p\u009f\u00c7\u00c0\u00b8\u00a4g";
                  k1 = "\u008dQc\u0085\u00ce\u009d\u0086'\u0084~\u00fb\u00b2\u00d6\u00c1V\u00f3,\u0098\u0004\u00ea\u00b5\u000b\u0081F\u0018\u001b\u00c8\u0004|b|\u0014\u00a5.\u00bc\u00c7\u00cc\u0015\u00c2\u0088\u009d|p\u009f\u00c7\u00c0\u00b8\u00a4g"
                     .length();
                  c0 = 24;
                  k3 = -1;
            }

            s2 = s1.substring(++k3, k3 + c0);
            b1 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 3475;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/aa", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[ix].getBytes("ISO-8859-1");
         e[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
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
         throw new RuntimeException("su/catlean/aa" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 3917;
      if (j[ix] == null) {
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
            throw new RuntimeException("su/catlean/aa", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         j[ix] = k;
      }

      return j[ix];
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
         throw new RuntimeException("su/catlean/aa" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
