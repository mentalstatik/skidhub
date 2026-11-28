package su.catlean.module.misc;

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
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.model.ii;
import su.catlean.module.Module;

public final class ChatFilter extends Module {
   @NotNull
   public static final ChatFilter e;
   @NotNull
   private static final BoolSetting c;
   @NotNull
   private static final BoolSetting L;
   @NotNull
   private static final ii q;
   private static final long a = xf.a(-2963277113813211549L, -8588746842578601344L, MethodHandles.lookup().lookupClass()).a(148425472555192L);
   private static final String[] d;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map n;

   private ChatFilter(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 11904886727285L;
      super(b<"q">(12075, 4535518755291673437L ^ var1), SubCategories.H(), null, ix, 4, null);
   }

   private final boolean I(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 111871579551235L;
      return (Boolean)c.p(this, ix, D[0]);
   }

   private final void p(boolean var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 23317229976472L;
      c.E(this, ix, D[0], var1);
   }

   private final boolean C(int var1, int var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 48669667639997L;
      return (Boolean)L.p(this, jx, D[1]);
   }

   private final void M(char var1, int var2, short var3, boolean var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 78984242760883L;
      L.E(this, jx, D[1], var4);
   }

   @Flow
   public final void Q(@NotNull ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChatFilter.txt]
   }

   private final String c(char param1, short param2, int param3, String param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChatFilter.txt]
   }

   static {
      long l1 = a ^ 14334191099580L;
      long i2 = l1 ^ 96248328429385L;
      long j2 = l1 ^ 35800254039590L;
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
      String s1 = "<encrypted string table #1 — raw/blobs/ChatFilter/1.txt>";
      int k1 = 1630 /* encrypted table #0, raw/blobs/ChatFilter/0.txt */;
      char c0 = ' ';
      int k2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((k2 += c0) >= k1) {
                     d = astring;
                     g = new String[14];
                     n = new HashMap(13);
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
                     String s = "\u00d1\u00ee\u000e\u00cb\u00b0S\u0003J\u00e9*\u00c2\u00f3\u00f2\u00fa\u0014&\u00a2\u00be\u001fX\u0097\u00a7\u00fb\u00c6";
                     int k = "\u00d1\u00ee\u000e\u00cb\u00b0S\u0003J\u00e9*\u00c2\u00f3\u00f2\u00fa\u0014&\u00a2\u00be\u001fX\u0097\u00a7\u00fb\u00c6".length();
                     byte b0 = 0;

                     do {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        l2 = jx++;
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
                        long i3 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b1 = -1;
                        along[l2] = i3;
                     } while (b0 < k);

                     i = along;
                     j = new Integer[3];
                     KProperty[] akproperty = new KProperty[]{
                        new MutablePropertyReference1Impl(ChatFilter.class, b<"q">(28140, 2854012555670657059L ^ l1), b<"q">(30932, 3736333898976531L ^ l1), 0),
                        new MutablePropertyReference1Impl(ChatFilter.class, b<"q">(21070, 3785443344244123524L ^ l1), b<"q">(15509, 2979776803815606609L ^ l1), 0)
                     };
                     D = akproperty;
                     e = new ChatFilter(i2);
                     c = SettingFactory.r(e, b<"q">(2378, 2462633893362662532L ^ l1), false, null, null, c<"t">(11022, 6022319737927028604L ^ l1), j2, null);
                     L = SettingFactory.r(e, b<"q">(26656, 3943656521014484457L ^ l1), true, null, null, c<"t">(27780, 4427687763770575095L ^ l1), j2, null);
                     q = new ii();
                     return;
                  }

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k2 += c0) < k1) {
                     c0 = s1.charAt(k2);
                     continue label45;
                  }

                  s1 = "\u009f\u00be\u0091\u00b0\u00b7{\u009d\u0083V{\u009c\u0080\u0007$\u00f7\u00d6\u0010\u0083\u0099:\u0086|\u00fa'\u00a1/\u00f0\u00dfP\u00bb{\u00e8\u00e9";
                  k1 = "\u009f\u00be\u0091\u00b0\u00b7{\u009d\u0083V{\u009c\u0080\u0007$\u00f7\u00d6\u0010\u0083\u0099:\u0086|\u00fa'\u00a1/\u00f0\u00dfP\u00bb{\u00e8\u00e9"
                     .length();
                  c0 = 16;
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            l2 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 23943;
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
            throw new RuntimeException("su/catlean/ar", exception);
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
         throw new RuntimeException("su/catlean/ar" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 19511;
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
            throw new RuntimeException("su/catlean/ar", exception);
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
         throw new RuntimeException("su/catlean/ar" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
