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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.TickEvent;
import su.catlean.module.Module;

public final class AutoSprint extends Module {
   @NotNull
   public static final AutoSprint s;
   @NotNull
   private static final BoolSetting n;
   private static boolean F;
   private static final long a = xf.a(1383817239934736938L, -6361837473587719551L, MethodHandles.lookup().lookupClass()).a(198495436776006L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private AutoSprint(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 71150989906625L;
      super(b<"b">(24558, 8648532095423453779L ^ var1), SubCategories.T(), null, i, 4, null);
   }

   private final boolean R(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 44062881720126L;
      return (Boolean)n.p(this, i, J[0]);
   }

   public final boolean X() {
      return F;
   }

   public final void K(boolean var1) {
      F = var1;
   }

   @Flow(
      priority = 10
   )
   private final void z(TickEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoSprint.txt]
   }

   static {
      long k1 = a ^ 133695995476332L;
      long l1 = k1 ^ 115987916769325L;
      long i2 = k1 ^ 55432822357290L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k1 << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int i1 = 0;
      String sx = "\u00c0G\u0099nC\u007f`\u00c9\u00c8\u00e0\u00aawWSM\u00ac\u0088\u0000L\u00f7\u00e5<y\u0082\u00b5\u00f9s\u009a\u00c1\u00d9\u00b6\u00aa\r2\u00f2q\u00ed\u00ad\u00f8O \u0089\u0084\u009ar\u0088\u009c\u00e6l\u0084\u0005\u00d7\u00bbG\u008fB\u00a7\u00ecS\u0016\u00cc\u00d1\u00c1\u00e9A\u00c9\u00f9Y'\u00df\u00c3\u00db\u00ec";
      int j1 = "\u00c0G\u0099nC\u007f`\u00c9\u00c8\u00e0\u00aawWSM\u00ac\u0088\u0000L\u00f7\u00e5<y\u0082\u00b5\u00f9s\u009a\u00c1\u00d9\u00b6\u00aa\r2\u00f2q\u00ed\u00ad\u00f8O \u0089\u0084\u009ar\u0088\u009c\u00e6l\u0084\u0005\u00d7\u00bbG\u008fB\u00a7\u00ecS\u0016\u00cc\u00d1\u00c1\u00e9A\u00c9\u00f9Y'\u00df\u00c3\u00db\u00ec"
         .length();
      char c0 = '(';
      int j2 = -1;

      label37:
      while (true) {
         String s1 = sx.substring(++j2, j2 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[i1++] = s2;
                  if ((j2 += c0) >= j1) {
                     c = astring;
                     d = new String[4];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int j = 1; j < 8; j++) {
                        abyte2[j] = (byte)(k1 << j * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long k = 5576410593997478822L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(k >>> 56), (byte)(k >>> 48), (byte)(k >>> 40), (byte)(k >>> 32), (byte)(k >>> 24), (byte)(k >>> 16), (byte)(k >>> 8), (byte)k
                        }
                     );
                     long k2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     long i = k2;
                     KProperty[] akproperty = new KProperty[]{
                        new PropertyReference1Impl(AutoSprint.class, b<"b">(29414, 5425165851032163666L ^ k1), b<"b">(26494, 3795300813411614921L ^ k1), 0)
                     };
                     J = akproperty;
                     s = new AutoSprint(l1);
                     n = SettingFactory.r(s, b<"b">(25539, 441693699743188085L ^ k1), false, null, null, (int)i, i2, null);
                     return;
                  }

                  c0 = sx.charAt(j2);
                  break;
               default:
                  astring[i1++] = s2;
                  if ((j2 += c0) < j1) {
                     c0 = sx.charAt(j2);
                     continue label37;
                  }

                  sx = "|\u0091\u00ad\u00ef\u00ecq}1iPW\u0092YK\u00c9L\u0018\u0099\u00e4>;\u00b8\u008a\u0019R\u00c0\u0013\u0007\u00a8\u009dA\u00a3\u0095b\u00002Y;\u00b7\u00e1\u0012";
                  j1 = "|\u0091\u00ad\u00ef\u00ecq}1iPW\u0092YK\u00c9L\u0018\u0099\u00e4>;\u00b8\u008a\u0019R\u00c0\u0013\u0007\u00a8\u009dA\u00a3\u0095b\u00002Y;\u00b7\u00e1\u0012"
                     .length();
                  c0 = 16;
                  j2 = -1;
            }

            s1 = sx.substring(++j2, j2 + c0);
            b0 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 29950;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bf", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
         d[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String sx = b(i, j);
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
         throw new RuntimeException("su/catlean/bf" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
