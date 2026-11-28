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
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class AutoTotem extends Module {
   @NotNull
   public static final AutoTotem O;
   private static int I;
   private static int R;
   private static final long a = xf.a(-8992688786530680539L, -5588102015526480186L, MethodHandles.lookup().lookupClass()).a(57861876924996L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private AutoTotem(short var1, char var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long j = ix ^ 12095567923748L;
      super(b<"c">(10929, 3796560061847728526L ^ ix), SubCategories.r(), null, j, 4, null);
   }

   @Flow
   private final void A(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoTotem.txt]
   }

   private final ga n(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoTotem.txt]
   }

   private static final void x() {
      long ix = a ^ 46308097711904L;
      long j = ix ^ 79249203309184L;
      long k = ix ^ 115576907221128L;
      long l = (ix ^ 102495924589092L) >>> 16;
      int i1 = (int)((ix ^ 102495924589092L) << 48 >>> 48);
      lz.l(k).clientSideCloseContainer();
      lz.l(k).closeContainer();
      lz.B(j).gui.setScreen(null);
      kk.Q.X(l, (char)i1);
   }

   static {
      long i2 = a ^ 49107827717060L;
      long l3 = i2 ^ 131919301827168L;
      int j2 = (int)((i2 ^ 131919301827168L) >>> 48);
      int k2 = (int)((i2 ^ 131919301827168L) << 16 >>> 48);
      int l2 = (int)(l3 << 32 >>> 32);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(i2 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int k1 = 0;
      String s1 = ".W0\u0081\u00fc\u00d7\u00ac\u00cc\u00c6\u0001\u00e7>$\u000b\u0019\u000eB\u00eb\r\u00c3p\u00dc\tt\u001baS\u00e0\u0012\u009aLLp\u001f\u00c3e\n\u00b63\u0095\u0007w\u00d7\u008d`b\u000e\u00d4\u008cm\u00cd\u00ff\u00d3\u0099!\u009e\u00d4`c\u00b2\u0089\u009a\u0080M\u00f7\u0088\u0099\u00c3\u0082\u0012\u00e9\u00c8\u0012\u00ca\u00dd\u00f8\u007fa\u001d\u00c1=\u008a\u00ae\u00bfu\u0092e-\rT1=B\u0011\u0087\u000b\u00a3^\u00d6\u00d3\u000f\u00fd\u00c0\u00dcK?\u0007\u00c2\u00f1\u0085\u0016\u00e1\\u'^\u001bM\u00f7\u00eb\u00ac\u00039\u00f1\u00eb L\u00b5oA\u00c1&\u00ab6#\u00f0\u00fe\u0012Z\u001b\u00a9[T\u00d0j";
      int l1 = ".W0\u0081\u00fc\u00d7\u00ac\u00cc\u00c6\u0001\u00e7>$\u000b\u0019\u000eB\u00eb\r\u00c3p\u00dc\tt\u001baS\u00e0\u0012\u009aLLp\u001f\u00c3e\n\u00b63\u0095\u0007w\u00d7\u008d`b\u000e\u00d4\u008cm\u00cd\u00ff\u00d3\u0099!\u009e\u00d4`c\u00b2\u0089\u009a\u0080M\u00f7\u0088\u0099\u00c3\u0082\u0012\u00e9\u00c8\u0012\u00ca\u00dd\u00f8\u007fa\u001d\u00c1=\u008a\u00ae\u00bfu\u0092e-\rT1=B\u0011\u0087\u000b\u00a3^\u00d6\u00d3\u000f\u00fd\u00c0\u00dcK?\u0007\u00c2\u00f1\u0085\u0016\u00e1\\u'^\u001bM\u00f7\u00eb\u00ac\u00039\u00f1\u00eb L\u00b5oA\u00c1&\u00ab6#\u00f0\u00fe\u0012Z\u001b\u00a9[T\u00d0j"
         .length();
      char c0 = ' ';
      int j1 = -1;

      while (true) {
         byte[] abyte2 = cipher1.doFinal(s1.substring(++j1, j1 + c0).getBytes("ISO-8859-1"));
         String s2 = b(abyte2).intern();
         byte b1 = -1;
         astring[k1++] = s2;
         if ((j1 += c0) >= l1) {
            c = astring;
            d = new String[2];
            i = new HashMap(13);
            Cipher cipher;
            cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte3 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int ix = 1; ix < 8; ix++) {
               abyte3[ix] = (byte)(i2 << ix * 8 >>> 56);
            }

            cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
            long[] along = new long[10];
            int j = 0;
            String s = "\u00c0\u00d8\u0080\u0087M\u00c9\u0095\b@\u00c50\u00e1@\u0007\u00f4YP\u00a6\u00d7\u00a64\u00baQ>#O\u00dfZ\u0002~*\u0082\u00dc\u00fe\u008f\u00bf~\u0086\u00b3\u008eCV\u00c6P\u00c8^=!\u001a\u00b6\u0003p\u00d15s9af\u00b2\u0094\u00b0\u00cc\u00d5\u007f";
            int k = "\u00c0\u00d8\u0080\u0087M\u00c9\u0095\b@\u00c50\u00e1@\u0007\u00f4YP\u00a6\u00d7\u00a64\u00baQ>#O\u00dfZ\u0002~*\u0082\u00dc\u00fe\u008f\u00bf~\u0086\u00b3\u008eCV\u00c6P\u00c8^=!\u001a\u00b6\u0003p\u00d15s9af\u00b2\u0094\u00b0\u00cc\u00d5\u007f"
               .length();
            byte b0 = 0;

            label32:
            while (true) {
               byte b2 = b0;
               b0 += 8;
               byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
               long[] along1 = along;
               int i3 = j++;
               long j3 = (abyte[0] & 255L) << 56
                  | (abyte[1] & 255L) << 48
                  | (abyte[2] & 255L) << 40
                  | (abyte[3] & 255L) << 32
                  | (abyte[4] & 255L) << 24
                  | (abyte[5] & 255L) << 16
                  | (abyte[6] & 255L) << 8
                  | abyte[7] & 255L;
               byte b4 = -1;

               while (true) {
                  long l = j3;
                  byte[] abyte1 = cipher.doFinal(
                     new byte[]{
                        (byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l
                     }
                  );
                  long k3 = (abyte1[0] & 255L) << 56
                     | (abyte1[1] & 255L) << 48
                     | (abyte1[2] & 255L) << 40
                     | (abyte1[3] & 255L) << 32
                     | (abyte1[4] & 255L) << 24
                     | (abyte1[5] & 255L) << 16
                     | (abyte1[6] & 255L) << 8
                     | abyte1[7] & 255L;
                  switch (b4) {
                     case 0:
                        along1[i3] = k3;
                        if (b0 >= k) {
                           g = along;
                           h = new Integer[10];
                           O = new AutoTotem((short)j2, (char)k2, l2);
                           return;
                        }
                        break;
                     default:
                        along1[i3] = k3;
                        if (b0 < k) {
                           continue label32;
                        }

                        s = "\u00f7m\u00ceaP\u00e5\f9\u00d7\u00a5\u00ee\u00e6\u00f1\u00d1\u009e\u0096";
                        k = "\u00f7m\u00ceaP\u00e5\f9\u00d7\u00a5\u00ee\u00e6\u00f1\u00d1\u009e\u0096".length();
                        b0 = 0;
                  }

                  byte b3 = b0;
                  b0 += 8;
                  abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                  along1 = along;
                  i3 = j++;
                  j3 = (abyte[0] & 255L) << 56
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

         c0 = s1.charAt(j1);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 29339;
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
            throw new RuntimeException("su/catlean/jb", exception);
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
         d[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = b(ix, j);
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
         throw new RuntimeException("su/catlean/jb" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 9664;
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
            throw new RuntimeException("su/catlean/jb", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = c(ix, j);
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
         throw new RuntimeException("su/catlean/jb" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
