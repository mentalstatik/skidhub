package su.catlean.module.player;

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
import kotlin.Unit;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.world.InteractionHand;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;

public final class AutoSoup extends Module {
   @NotNull
   public static final AutoSoup D;
   @NotNull
   private static final FloatSetting C;
   @NotNull
   private static final EnumSetting V;
   private static final long a = xf.a(8866808599835805393L, 6203927264811784364L, MethodHandles.lookup().lookupClass()).a(47725583923728L);
   private static final String[] d;
   private static final String[] e;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;

   private AutoSoup(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 100405794582629L;
      super(b<"r">(11288, 8972917465742518412L ^ var1), SubCategories.K(), null, ix, 4, null);
   }

   private final float w(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 32488685513678L;
      return ((Number)C.p(this, ix, c[0])).floatValue();
   }

   private final uv X(short var1, int var2, char var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 102719977289138L;
      return (uv)V.p(this, jx, c[1]);
   }

   private final void R(long var1, uv var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 62715810393410L;
      V.E(this, ix, c[1], var3);
   }

   @Flow(
      priority = -10
   )
   private final void z(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoSoup.txt]
   }

   private static final Unit A() {
      long ix = a ^ 112902331857219L;
      long jx = ix ^ 50059260129621L;
      y6.I(InteractionHand.MAIN_HAND, 0.0F, 0.0F, c<"w">(780, 3734632276621816593L ^ ix), null, jx);
      return Unit.INSTANCE;
   }

   static {
      long l1 = a ^ 38983412665560L;
      long i2 = l1 ^ 44488050794301L;
      long j2 = l1 ^ 36658913313576L;
      long k2 = l1 ^ 93368745293108L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[8];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/AutoSoup/1.txt>";
      int k1 = 701 /* encrypted table #0, raw/blobs/AutoSoup/0.txt */;
      char c0 = ' ';
      int l2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++l2, l2 + c0);
         int i3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (i3) {
               case 0:
                  astring[j1++] = s3;
                  if ((l2 += c0) >= k1) {
                     d = astring;
                     e = new String[8];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int jx = 0;
                     String s = "\u00b5~\u00d8<r\u00ed\u00b3R\f\u00e8\u0093\u008akm\u00bb\u00fanN\u00bf\u0015\u00a1\u00dd\u00afw";
                     int k = "\u00b5~\u00d8<r\u00ed\u00b3R\f\u00e8\u0093\u008akm\u00bb\u00fanN\u00bf\u0015\u00a1\u00dd\u00afw".length();
                     byte b0 = 0;

                     do {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(i3, b0).getBytes("ISO-8859-1");
                        i3 = jx++;
                        long l = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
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
                        byte b1 = -1;
                        along[i3] = j3;
                     } while (b0 < k);

                     h = along;
                     i = new Integer[3];
                     KProperty[] akproperty = new KProperty[]{
                        new PropertyReference1Impl(AutoSoup.class, b<"r">(16715, 3001979943612319504L ^ l1), b<"r">(3629, 1138820034801551476L ^ l1), 0),
                        new MutablePropertyReference1Impl(AutoSoup.class, b<"r">(31923, 4690669743088712431L ^ l1), b<"r">(12104, 5074491798108498192L ^ l1), 0)
                     };
                     c = akproperty;
                     D = new AutoSoup(i2);
                     C = SettingFactory.H(
                        D,
                        b<"r">(23340, 5223973100693200242L ^ l1),
                        5.0F,
                        RangesKt.rangeTo(1.0F, 20.0F),
                        null,
                        null,
                        c<"w">(3477, 4293214665604024337L ^ l1),
                        null,
                        k2
                     );
                     V = SettingFactory.P(D, b<"r">(17336, 7353680668655289826L ^ l1), uv.SILENT_FULL, j2, null, null, c<"w">(21486, 6555600035015005803L ^ l1), null);
                     return;
                  }

                  c0 = s1.charAt(l2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l2 += c0) < k1) {
                     c0 = s1.charAt(l2);
                     continue label45;
                  }

                  s1 = "\u000b\u001d\n\u00e5\u00b1\u001d\u00bfV\u0089\u009f\u00ff\u00d6\u0084\u009e(\u00ca\u0004L\u0002\u000bc\u0014)/\u0018'\u000f\u00cc&9\u00c3\u00e1\u001b\u0095\u0089\u00b5,dz\u008e\u0096}\u001c\u00d2\u00deHZ\u0086\u00bb";
                  k1 = "\u000b\u001d\n\u00e5\u00b1\u001d\u00bfV\u0089\u009f\u00ff\u00d6\u0084\u009e(\u00ca\u0004L\u0002\u000bc\u0014)/\u0018'\u000f\u00cc&9\u00c3\u00e1\u001b\u0095\u0089\u00b5,dz\u008e\u0096}\u001c\u00d2\u00deHZ\u0086\u00bb"
                     .length();
                  c0 = 24;
                  l2 = -1;
            }

            s2 = s1.substring(++l2, l2 + c0);
            i3 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 6007;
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
            throw new RuntimeException("su/catlean/aw", exception);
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
         throw new RuntimeException("su/catlean/aw" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 5290;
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
         Object[] aobject = (Object[])j.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/aw", exception);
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
         throw new RuntimeException("su/catlean/aw" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
