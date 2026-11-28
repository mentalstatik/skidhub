package su.catlean.module.player;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.TickEvent;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class MovementKeys extends Module {
   @NotNull
   public static final MovementKeys s;
   static final KProperty[] w;
   @NotNull
   private static final ButtonSetting v;
   @NotNull
   private static final ButtonSetting j;
   @NotNull
   private static final ButtonSetting q;
   @NotNull
   private static final BoolSetting B;
   @NotNull
   private static final Map O;
   private static boolean u;
   private static boolean n;
   private static int C;
   private static boolean i;
   private static final long a = xf.a(4701207184122703812L, -7708179618061151715L, MethodHandles.lookup().lookupClass()).a(200950573794994L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private MovementKeys(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 121097564308235L;
      super(b<"g">(9480, 6358913939482385667L ^ var1), SubCategories.H(), null, ix, 4, null);
   }

   private final CallbackPayload h(char var1, char var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 3994535331194L;
      return (cr)v.p(this, jx, w[0]);
   }

   private final CallbackPayload T(long var1, int var3) {
      long ix = (var1 << 32 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 91647509773464L;
      return (cr)j.p(this, jx, w[1]);
   }

   private final CallbackPayload d(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 59646695423761L;
      return (cr)q.p(this, ix, w[2]);
   }

   private final boolean C(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 117597145436378L;
      return (Boolean)B.p(this, ix, w[3]);
   }

   @Flow
   private final void g(TickEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/MovementKeys.txt]
   }

   private final void U(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/MovementKeys.txt]
   }

   private static final Unit r() {
      long ix = a ^ 64733478215234L;
      int jx = xm.a<"m">(-949300743737380774L, ix);

      boolean flag;
      label38: {
         label37: {
            try {
               flag = u;
               if (jx == 0) {
                  break label38;
               }

               if (!u) {
                  break label37;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -970700783233858033L, ix);
            }

            flag = 0;
            break label38;
         }

         flag = 1;
      }

      label28: {
         try {
            u = (boolean)flag;
            flag = u;
            if (jx == 0) {
               break label28;
            }

            if (!u) {
               return Unit.INSTANCE;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -970700783233858033L, ix);
         }

         flag = 0;
      }

      C = flag;
      return Unit.INSTANCE;
   }

   private static final boolean s() {
      long ix = a ^ 30422025717891L;
      int jx = xm.a<"m">(-2012465320623282533L, ix);

      try {
         if (jx == 0) {
            return n;
         }

         if (!n) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -1997837147203759922L, ix);
      }

      return false;
   }

   private static final Unit R() {
      long ix = a ^ 97084869651923L;
      int jx = xm.a<"m">(-9196312609979524066L, ix);

      boolean flag;
      label38: {
         label37: {
            try {
               flag = n;
               if (jx != 0) {
                  break label38;
               }

               if (!n) {
                  break label37;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -9145119431868451426L, ix);
            }

            flag = 0;
            break label38;
         }

         flag = 1;
      }

      label28: {
         try {
            n = (boolean)flag;
            flag = n;
            if (jx != 0) {
               break label28;
            }

            if (!n) {
               return Unit.INSTANCE;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -9145119431868451426L, ix);
         }

         flag = 0;
      }

      C = flag;
      return Unit.INSTANCE;
   }

   private static final boolean S() {
      long ix = a ^ 59514293681743L;
      int jx = xm.a<"m">(-3252050830254616489L, ix);

      try {
         if (jx == 0) {
            return u;
         }

         if (!u) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -3275686787031554558L, ix);
      }

      return false;
   }

   private static final Unit O() {
      O.clear();
      u = false;
      n = false;
      C = 0;
      i = false;
      return Unit.INSTANCE;
   }

   static {
      long l1 = a ^ 35370910459352L;
      long i2 = l1 ^ 40660372995244L;
      long j2 = l1 ^ 33378245559635L;
      long k2 = l1 ^ 57085552813812L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[13];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/MovementKeys/1.txt>";
      int k1 = 1433 /* encrypted table #0, raw/blobs/MovementKeys/0.txt */;
      char c0 = '0';
      int l2 = -1;

      label47:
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
                     c = astring;
                     d = new String[13];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int jx = 0;
                     String sx = "\u00edf*\u00c5,\u00e2\u00f6\u00a6\u00f0\u00a3\u0090\u0019\u00b7\u00cb\u009f\u00c5";
                     int k = "\u00edf*\u00c5,\u00e2\u00f6\u00a6\u00f0\u00a3\u0090\u0019\u00b7\u00cb\u009f\u00c5".length();
                     byte b0 = 0;

                     do {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(i3, b0).getBytes("ISO-8859-1");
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

                     KProperty[] akproperty = new KProperty[]{
                        new PropertyReference1Impl(MovementKeys.class, b<"g">(26137, 1723897659228435970L ^ l1), b<"g">(26389, 3341106790621099787L ^ l1), 0),
                        new PropertyReference1Impl(MovementKeys.class, b<"g">(11601, 6327245495166008653L ^ l1), b<"g">(1990, 2289032779714222034L ^ l1), 0),
                        new PropertyReference1Impl(MovementKeys.class, b<"g">(24226, 8484987817086127796L ^ l1), b<"g">(28259, 6933425070552759932L ^ l1), 0),
                        new PropertyReference1Impl(MovementKeys.class, b<"g">(18768, 3355298394393286986L ^ l1), b<"g">(25760, 5419877660454270141L ^ l1), 0)
                     };
                     w = akproperty;
                     s = new MovementKeys(j2);
                     v = SettingFactory.D(s, b<"g">(25267, 1346775230633390762L ^ l1), MovementKeys::r, null, MovementKeys::s, 4, i2, null);
                     j = SettingFactory.D(s, b<"g">(11504, 3498316377150225640L ^ l1), MovementKeys::R, null, MovementKeys::S, 4, i2, null);
                     q = SettingFactory.D(s, b<"g">(20487, 3186053423354904594L ^ l1), MovementKeys::O, null, null, (int)along[1], i2, null);
                     B = SettingFactory.r(s, b<"g">(27930, 489539715661413641L ^ l1), false, null, null, (int)along[0], k2, null);
                     O = new LinkedHashMap();
                     return;
                  }

                  c0 = s1.charAt(l2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l2 += c0) < k1) {
                     c0 = s1.charAt(l2);
                     continue label47;
                  }

                  s1 = "`\u0081M\n\u009f\u00b3\u00d1\u00ff\u00fb{\u00d5\u0084\u0098\u00e3x&\u0004\u00f5p\u00ab\u00c1b\u0088\u0019U<*\u00cf\u00da}H\u00b8\u0086+\u00a5\u00a8H\u009b\u00ce\u00b9\u00c7l\u0019m\u0098\u0088\u00a7\u00ef\"\u0081\u00db\n\u00e1\u00d1\u00f7L\u0018\u00f7\u0083j\u0000\u0011\u00c4\u0088\u00ef\u00abp\u00b96\u009dv\u00bfT\u0098\u0015\u00c2\u00a9\u00edX\u00f0\u0082";
                  k1 = "`\u0081M\n\u009f\u00b3\u00d1\u00ff\u00fb{\u00d5\u0084\u0098\u00e3x&\u0004\u00f5p\u00ab\u00c1b\u0088\u0019U<*\u00cf\u00da}H\u00b8\u0086+\u00a5\u00a8H\u009b\u00ce\u00b9\u00c7l\u0019m\u0098\u0088\u00a7\u00ef\"\u0081\u00db\n\u00e1\u00d1\u00f7L\u0018\u00f7\u0083j\u0000\u0011\u00c4\u0088\u00ef\u00abp\u00b96\u009dv\u00bfT\u0098\u0015\u00c2\u00a9\u00edX\u00f0\u0082"
                     .length();
                  c0 = '8';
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 22664;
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
            throw new RuntimeException("su/catlean/ak", exception);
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
         throw new RuntimeException("su/catlean/ak" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
