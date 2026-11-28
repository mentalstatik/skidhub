package su.catlean.module.render;

import com.mojang.blaze3d.vertex.VertexConsumer;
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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.ItemCommandEvent;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.event.events.render.ShowFloatingItemEvent;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class ItemRender extends Module {
   @NotNull
   public static final ItemRender n;
   static final KProperty[] g;
   @NotNull
   private static final EnumSetting S;
   @NotNull
   private static final IntSetting c;
   @Nullable
   private static ItemStack P;
   private static int y;
   @Nullable
   private static VertexConsumer G;
   private static final long a = xf.a(2627263776328459865L, 1233103109763239396L, MethodHandles.lookup().lookupClass()).a(11344081223503L);
   private static final String[] d;
   private static final String[] e;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map o;

   private ItemRender(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 56056317611694L;
      super(b<"t">(15452, 5408054871097044420L ^ var1), SubCategories.M(), null, ix, 4, null);
   }

   private final gx C(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 70822347652943L;
      return (gx)S.p(this, ix, g[0]);
   }

   private final int b(int var1, char var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 46469990553110L;
      return ((Number)c.p(this, jx, g[1])).intValue();
   }

   @Flow
   private final void k(ShowFloatingItemEvent var1) {
      long ix = a ^ 1028708126795L;
      long jx = ix ^ 8668352868911L;
      P = var1.getItem();
      y = this.r(jx);
      var1.cancel();
   }

   @Flow
   private final void t(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ItemRender.txt]
   }

   @Flow
   private final void d(Render2DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ItemRender.txt]
   }

   @Flow
   private final void H(ItemCommandEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ItemRender.txt]
   }

   private final int r(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ItemRender.txt]
   }

   static {
      long l1 = a ^ 41673308879784L;
      long i2 = l1 ^ 78401937053318L;
      long j2 = l1 ^ 78518833377461L;
      long k2 = l1 ^ 57803736064008L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[12];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/ItemRender/1.txt>";
      int k1 = 1284 /* encrypted table #0, raw/blobs/ItemRender/0.txt */;
      char c0 = '8';
      int l2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l2, l2 + c0);
         int k3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (k3) {
               case 0:
                  astring[j1++] = s3;
                  if ((l2 += c0) >= k1) {
                     d = astring;
                     e = new String[12];
                     o = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[18];
                     int jx = 0;
                     String s = "C\r\u00e8\u00a4'\u00fa\u00b8h\u00f7\u00d9\u00ea\f\u0090\u009b\u009f\u00ca\u00b5\u001c\u00c6\u00b8\u0001\u00c8\t\u0097\u00ccQ\u00d0\u00e2\u0092\f\u0014\u0006\u00c7\u00a0E\u00a2\u00b5\u009a\u00bd*'\u00d2%\u00d0Z\u00f0g\u00ed\u008d`\"\u0003e\u00a5\f\n;\u00d4\u001f\u00e7N\u001ft\u0092E@W\u00db\u00b13\u0084\u0010\u00acHo\\@\u00e7\"aX\u00dfL\u00d7\u0098ysH\u0014\u00c6p\u0088\u00f41\u00b6\u00c0\u00f5\u00b3\u008d\u00ae\u00fd%\u00b0\u00a8\u00d4\u008d+\u00c6\u0092y\u00ad\u00db\u001dB?\u00d9:\u0006\u00c2W\u00f4\u001f\u00e9S\u00ec\u00c8\u00eb\u007f";
                     int k = "C\r\u00e8\u00a4'\u00fa\u00b8h\u00f7\u00d9\u00ea\f\u0090\u009b\u009f\u00ca\u00b5\u001c\u00c6\u00b8\u0001\u00c8\t\u0097\u00ccQ\u00d0\u00e2\u0092\f\u0014\u0006\u00c7\u00a0E\u00a2\u00b5\u009a\u00bd*'\u00d2%\u00d0Z\u00f0g\u00ed\u008d`\"\u0003e\u00a5\f\n;\u00d4\u001f\u00e7N\u001ft\u0092E@W\u00db\u00b13\u0084\u0010\u00acHo\\@\u00e7\"aX\u00dfL\u00d7\u0098ysH\u0014\u00c6p\u0088\u00f41\u00b6\u00c0\u00f5\u00b3\u008d\u00ae\u00fd%\u00b0\u00a8\u00d4\u008d+\u00c6\u0092y\u00ad\u00db\u001dB?\u00d9:\u0006\u00c2W\u00f4\u001f\u00e9S\u00ec\u00c8\u00eb\u007f"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = jx++;
                        long i3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = i3;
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
                           long j3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[k3] = j3;
                                 if (b0 >= k) {
                                    i = along;
                                    j = new Integer[18];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(ItemRender.class, b<"t">(4935, 7047154942206561615L ^ l1), b<"t">(2508, 4519665029741107150L ^ l1), 0),
                                       new PropertyReference1Impl(
                                          ItemRender.class, b<"t">(14533, 3564226873637922499L ^ l1), b<"t">(9256, 8447246672548657707L ^ l1), 0
                                       )
                                    };
                                    g = akproperty;
                                    n = new ItemRender(i2);
                                    S = SettingFactory.P(
                                       n, b<"t">(25173, 5940961607017708625L ^ l1), gx.FadeOut, j2, null, null, c<"u">(19336, 3601973787085489774L ^ l1), null
                                    );
                                    c = SettingFactory.i(
                                       n,
                                       k2,
                                       b<"t">(25434, 3872750617465077075L ^ l1),
                                       c<"u">(22232, 2706482009525148473L ^ l1),
                                       new IntRange(1, c<"u">(26818, 17534635776435489L ^ l1)),
                                       null,
                                       null,
                                       c<"u">(30904, 8672680938382882117L ^ l1),
                                       null
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "<\u001b\r2\u00ab\u0099\u00c3[\u00e4}Dm\u00f5\u008f1\u007f";
                                 k = "<\u001b\r2\u00ab\u0099\u00c3[\u00e4}Dm\u00f5\u008f1\u007f".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = jx++;
                           i3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l2 += c0) < k1) {
                     c0 = s1.charAt(l2);
                     continue label54;
                  }

                  s1 = "Q\u00ec\u00a9\u0090j\u00a5\u00f8Rkk\u00d4\u00cf\u00a2\u001ca\u008f\u0010jJ#\u0011\u0003\u00e4&\u0002@\u00cd\u00ed\u00bdC)\u00c8\u0084";
                  k1 = "Q\u00ec\u00a9\u0090j\u00a5\u00f8Rkk\u00d4\u00cf\u00a2\u001ca\u008f\u0010jJ#\u0011\u0003\u00e4&\u0002@\u00cd\u00ed\u00bdC)\u00c8\u0084"
                     .length();
                  c0 = 16;
                  l2 = -1;
            }

            s2 = s1.substring(++l2, l2 + c0);
            k3 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 31921;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])h.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ry", exception);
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
         throw new RuntimeException("su/catlean/ry" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 12126;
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
         long jx = i[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])o.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               o.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ry", exception);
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
         throw new RuntimeException("su/catlean/ry" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
