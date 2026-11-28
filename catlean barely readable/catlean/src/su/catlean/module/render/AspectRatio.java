package su.catlean.module.render;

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
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.BasicProjectionMatrixEvent;
import su.catlean.module.Module;

public final class AspectRatio extends Module {
   @NotNull
   public static final AspectRatio i;
   @NotNull
   private static final FloatSetting t;
   private static final long a = xf.a(4329288229870599084L, 3616704200662460417L, MethodHandles.lookup().lookupClass()).a(44552173750663L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private AspectRatio(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 55793433403972L;
      super(b<"w">(7422, 2557449367479943424L ^ var1), SubCategories.M(), null, ix, 4, null);
   }

   public final float J(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 124623484004996L;
      String[] astring = xm.a<"m">(-5009976175231345427L, var1);

      try {
         float f = ((Number)t.p(this, ix, h[0])).floatValue();
         if (xm.a<"m">(-4995775480447169360L, var1) == 0) {
            xm.a<"m">(new String[2], -4977119657427606346L, var1);
         }

         return f;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -5015200249860132639L, var1);
      }
   }

   public final void u(float var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 21218925521102L;
      String[] astring = xm.a<"m">(9060835708319013675L, var2);
      t.E(this, ix, h[0], var1);
      if (astring == null) {
         int j = xm.a<"m">(9049650580582761180L, var2);
         xm.a<"m">(++j, 9050359040230093965L, var2);
      }
   }

   @Flow
   private final void s(BasicProjectionMatrixEvent var1) {
      long ix = a ^ 97653575602223L;
      long j = ix ^ 121101667789647L;
      var1.setRatio(this.J(j));
      var1.cancel();
   }

   static {
      long k1 = a ^ 87700393637596L;
      long l1 = k1 ^ 49675871745816L;
      long i2 = k1 ^ 71940333689534L;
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
      String s = ")@\u00f6\u00f6\f\b\u00bb\u00e1\u0088x\b\u00f8\u001a\u00f7h\r #\u00b5\u00a8\u000f\u00c5kV\u001c\u0085%\u0019U\u00b4\u0085\u0092[\u00b7\u009d\u00d0y\u0011\u00b5\u0099Pd\u00d6\u00d6d\u0083\u009a7a";
      int j1 = ")@\u00f6\u00f6\f\b\u00bb\u00e1\u0088x\b\u00f8\u001a\u00f7h\r #\u00b5\u00a8\u000f\u00c5kV\u001c\u0085%\u0019U\u00b4\u0085\u0092[\u00b7\u009d\u00d0y\u0011\u00b5\u0099Pd\u00d6\u00d6d\u0083\u009a7a"
         .length();
      char c0 = 16;
      int j2 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++j2, j2 + c0);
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
                     long k = 5874263205209470612L;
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
                     long ix = k2;
                     KProperty[] akproperty = new KProperty[]{
                        new MutablePropertyReference1Impl(AspectRatio.class, b<"w">(28427, 7124634098594598295L ^ k1), b<"w">(13165, 3219886777869406706L ^ k1), 0)
                     };
                     h = akproperty;
                     i = new AspectRatio(l1);
                     t = SettingFactory.H(i, b<"w">(10991, 8024123641737087090L ^ k1), 1.0F, RangesKt.rangeTo(0.1F, 10.0F), null, null, (int)ix, null, i2);
                     return;
                  }

                  c0 = s.charAt(j2);
                  break;
               default:
                  astring[i1++] = s2;
                  if ((j2 += c0) < j1) {
                     c0 = s.charAt(j2);
                     continue label37;
                  }

                  s = "\\\u00aa6\u00da\u00f8kL\u008b\u00db@\u0018\u009d\u0017s\u001eR\u0010\t4\u0097\u00e5\u0006\u00acQ\u00a8I\u00ce\u009f\u00bb\u00e1\u00ac\u00e7\u009b";
                  j1 = "\\\u00aa6\u00da\u00f8kL\u008b\u00db@\u0018\u009d\u0017s\u001eR\u0010\t4\u0097\u00e5\u0006\u00acQ\u00a8I\u00ce\u009f\u00bb\u00e1\u00ac\u00e7\u009b"
                     .length();
                  c0 = 16;
                  j2 = -1;
            }

            s1 = s.substring(++j2, j2 + c0);
            b0 = 0;
         }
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 23610;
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
            throw new RuntimeException("su/catlean/rk", exception);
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
         throw new RuntimeException("su/catlean/rk" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
