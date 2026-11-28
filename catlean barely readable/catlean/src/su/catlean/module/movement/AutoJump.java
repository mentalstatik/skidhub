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
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.MoveEvent;
import su.catlean.module.Module;

public final class AutoJump extends Module {
   @NotNull
   public static final AutoJump e;
   static final KProperty[] d;
   @NotNull
   private static final EnumSetting j;
   @NotNull
   private static final BoolSetting U;
   private static final long a = xf.a(459773885407508281L, -1707073860536830629L, MethodHandles.lookup().lookupClass()).a(42053385518170L);
   private static final String[] c;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] n;
   private static final Map o;

   private AutoJump(byte var1, int var2, int var3) {
      long ix = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ a;
      long jx = ix ^ 120310023741988L;
      super(b<"p">(469, 1022794482197046904L ^ ix), SubCategories.k(), null, jx, 4, null);
   }

   private final d_ a(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 38153702027074L;
      return (d_)j.p(this, ix, d[0]);
   }

   private final void L(long var1, d_ var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 115681899827807L;
      j.E(this, ix, d[0], var3);
   }

   private final boolean r(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 6080964692020L;
      return (Boolean)U.p(this, ix, d[1]);
   }

   private final void h(boolean var1, int var2, short var3, int var4) {
      long ix = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      long jx = ix ^ 14899721352121L;
      U.E(this, jx, d[1], var1);
   }

   @Flow(
      priority = -20
   )
   public final void U(@NotNull MoveEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoJump.txt]
   }

   private final boolean Q(byte param1, int param2, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoJump.txt]
   }

   private static final boolean I() {
      long ix = a ^ 110190614649654L;
      long jx = ix ^ 1271857194384L;

      try {
         if (e.a(jx) == d_.NCP) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 2273555693841421236L, ix);
      }

      return false;
   }

   static {
      long l1 = a ^ 127460779237770L;
      long l3 = l1 ^ 86673379188782L;
      int i2 = (int)((l1 ^ 86673379188782L) >>> 56);
      int j2 = (int)((l1 ^ 86673379188782L) << 8 >>> 32);
      int k2 = (int)(l3 << 40 >>> 40);
      long l2 = l1 ^ 44724494268030L;
      long i3 = l1 ^ 101221395286555L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/AutoJump/1.txt>";
      int k1 = 633 /* encrypted table #0, raw/blobs/AutoJump/0.txt */;
      char c0 = '(';
      int j3 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++j3, j3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((j3 += c0) >= k1) {
                     c = astring;
                     g = new String[7];
                     o = new HashMap(13);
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
                     String s = "\u008b\u00f1\u00ce8>\u00da\u00d4\u00fe;\u00c9\u001e\u00d7j\u00cf\r:";
                     int k = "\u008b\u00f1\u00ce8>\u00da\u00d4\u00fe;\u00c9\u001e\u00d7j\u00cf\r:".length();
                     byte b0 = 0;

                     do {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        int k3 = jx++;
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
                        long i4 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;
                        along[k3] = i4;
                     } while (b0 < k);

                     i = along;
                     n = new Integer[2];
                     KProperty[] akproperty = new KProperty[]{
                        new MutablePropertyReference1Impl(AutoJump.class, b<"p">(30474, 1977968575027819901L ^ l1), b<"p">(3046, 2134330255919073686L ^ l1), 0),
                        new MutablePropertyReference1Impl(AutoJump.class, b<"p">(4203, 6271976209172222494L ^ l1), b<"p">(24042, 7873693780191813534L ^ l1), 0)
                     };
                     d = akproperty;
                     e = new AutoJump((byte)i2, j2, k2);
                     j = SettingFactory.P(e, b<"p">(8689, 5257181630782432135L ^ l1), d_.TIMER, l2, null, null, c<"t">(7537, 3482575159048815436L ^ l1), null);
                     U = SettingFactory.r(e, b<"p">(8013, 6129049987695664446L ^ l1), true, null, AutoJump::I, 4, i3, null);
                     return;
                  }

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j3 += c0) < k1) {
                     c0 = s1.charAt(j3);
                     continue label45;
                  }

                  s1 = "\u00e5CS\u00eaI\u00fb\u00b4_V\u0004\u0003\u00fa\u0012\u00e2N!\u00eb:!Z\u00e8\u00e7\u0007\u00c6\u00013\u0083\u00d8\u00f1$QUbN\u0093\u00df\u00e3\u0013\u00ad{B\u00ce\u0092\u0004\u00136\b\u008c_\u00d6 |L\u00a9t\u00de\u0018\u0089z\r\u00de\u0099&R\u00f4m\u0018k\u00c8a\u00d6Y\u0016\u00b4\u00ad\u00e9\u0012\u00e6k\u008f\u0095";
                  k1 = "\u00e5CS\u00eaI\u00fb\u00b4_V\u0004\u0003\u00fa\u0012\u00e2N!\u00eb:!Z\u00e8\u00e7\u0007\u00c6\u00013\u0083\u00d8\u00f1$QUbN\u0093\u00df\u00e3\u0013\u00ad{B\u00ce\u0092\u0004\u00136\b\u008c_\u00d6 |L\u00a9t\u00de\u0018\u0089z\r\u00de\u0099&R\u00f4m\u0018k\u00c8a\u00d6Y\u0016\u00b4\u00ad\u00e9\u0012\u00e6k\u008f\u0095"
                     .length();
                  c0 = '8';
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 26125;
      if (g[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])h.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/b_", exception);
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
         g[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[ix];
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
         throw new RuntimeException("su/catlean/b_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 31301;
      if (n[ix] == null) {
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
            throw new RuntimeException("su/catlean/b_", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         n[ix] = k;
      }

      return n[ix];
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
         throw new RuntimeException("su/catlean/b_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
