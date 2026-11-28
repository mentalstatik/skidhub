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
import net.minecraft.client.CameraType;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.CameraOffsetEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.model.ch;
import su.catlean.module.Module;

public final class CameraTweaks extends Module {
   @NotNull
   public static final CameraTweaks h;
   @NotNull
   private static final FloatSetting I;
   @NotNull
   private static ch e;
   @NotNull
   private static CameraType G;
   private static final long a = xf.a(-523599953255168800L, 7270760420925339202L, MethodHandles.lookup().lookupClass()).a(170837492261633L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);

   private CameraTweaks(char var1, int var2, char var3) {
      long i = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long j = i ^ 94060122447422L;
      super(b<"q">(22229, 8748628270550637397L ^ i), SubCategories.M(), null, j, 4, null);
   }

   private final float k(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 80028743809758L;
      return ((Number)I.p(this, i, p[0])).floatValue();
   }

   private final void e(long var1, float var3) {
      var1 = a ^ var1;
      long i = var1 ^ 37674289483808L;
      I.E(this, i, p[0], var3);
   }

   @Flow
   private final void w(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CameraTweaks.txt]
   }

   @Flow
   private final void r(CameraOffsetEvent var1) {
      long i = a ^ 34881665124334L;
      long j = i ^ 18537492573396L;
      var1.setOffset(1.0F + (this.k(j) - 1.0F) * e.v());
      var1.cancel();
   }

   static {
      long j2 = a ^ 24481754821103L;
      long k4 = j2 ^ 21557042416721L;
      int k2 = (int)((j2 ^ 21557042416721L) >>> 48);
      int l2 = (int)((j2 ^ 21557042416721L) << 16 >>> 32);
      int i3 = (int)(k4 << 48 >>> 48);
      long j3 = j2 ^ 5328442538326L;
      long k3 = j2 ^ 15460030214548L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k1 = 1; k1 < 8; k1++) {
         abyte3[k1] = (byte)(j2 << k1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int l1 = 0;
      String s = "Yx[\u0097\u00cf\u00c4\u00c4\u0093\u00d5\u0084\u00c3O\u0094\u00c2\u000b\u00af:\u00e9o\u0010\u00b3Hf\u00cdX\u00d3\u00e1\u00eb>\u00c9\u00ac\u00a4\u0018wFv\u0012\u00eb8\u00a56\u00ef%\u00ee\u00d9y\u000b\u00f0\u000f!\u00fa\u00cd\u00e9\u00c3\u0094\u00ed\u0097 \u008a\u008a\u00ffz\u00cdj\u009f\u001dq\u009a\u009c\u009b\u00c1oTth\u00ac\u00d4\u00c2\u0019\u00b9\u00c1\u00c5&\u001a\u00a9Z-\u00b2Q\u00c4";
      int i2 = "Yx[\u0097\u00cf\u00c4\u00c4\u0093\u00d5\u0084\u00c3O\u0094\u00c2\u000b\u00af:\u00e9o\u0010\u00b3Hf\u00cdX\u00d3\u00e1\u00eb>\u00c9\u00ac\u00a4\u0018wFv\u0012\u00eb8\u00a56\u00ef%\u00ee\u00d9y\u000b\u00f0\u000f!\u00fa\u00cd\u00e9\u00c3\u0094\u00ed\u0097 \u008a\u008a\u00ffz\u00cdj\u009f\u001dq\u009a\u009c\u009b\u00c1oTth\u00ac\u00d4\u00c2\u0019\u00b9\u00c1\u00c5&\u001a\u00a9Z-\u00b2Q\u00c4"
         .length();
      char c0 = ' ';
      int l3 = -1;

      label49:
      while (true) {
         String s1 = s.substring(++l3, l3 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte2 = cipher2.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte2).intern();
            switch (b0) {
               case 0:
                  astring[l1++] = s2;
                  if ((l3 += c0) >= i2) {
                     c = astring;
                     d = new String[5];
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte3[i1] = (byte)(j2 << i1 * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long j1 = -4351399167536034229L;
                     byte[] abyte1 = cipher1.doFinal(
                        new byte[]{
                           (byte)(j1 >>> 56),
                           (byte)(j1 >>> 48),
                           (byte)(j1 >>> 40),
                           (byte)(j1 >>> 32),
                           (byte)(j1 >>> 24),
                           (byte)(j1 >>> 16),
                           (byte)(j1 >>> 8),
                           (byte)j1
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
                     byte b1 = -1;
                     long l = i4;
                     Cipher cipher;
                     cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int j = 1; j < 8; j++) {
                        abyte3[j] = (byte)(j2 << j * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long k = -389109230309128573L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(k >>> 56), (byte)(k >>> 48), (byte)(k >>> 40), (byte)(k >>> 32), (byte)(k >>> 24), (byte)(k >>> 16), (byte)(k >>> 8), (byte)k
                        }
                     );
                     long j4 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     byte b2 = -1;
                     long i = j4;
                     KProperty[] akproperty = new KProperty[]{
                        new MutablePropertyReference1Impl(CameraTweaks.class, b<"q">(23880, 1474672376467517496L ^ j2), b<"q">(1031, 6811078190074702198L ^ j2), 0)
                     };
                     p = akproperty;
                     h = new CameraTweaks((char)k2, l2, (char)i3);
                     I = SettingFactory.H(h, b<"q">(9013, 8527796673201409601L ^ j2), 3.0F, RangesKt.rangeTo(1.0F, 20.0F), null, null, (int)l, null, j3);
                     e = new ch(k3, yr.OUT_QUINT, i);
                     G = CameraType.FIRST_PERSON;
                     return;
                  }

                  c0 = s.charAt(l3);
                  break;
               default:
                  astring[l1++] = s2;
                  if ((l3 += c0) < i2) {
                     c0 = s.charAt(l3);
                     continue label49;
                  }

                  s = "\u00d9\u00ba\u00a0\u0088\u0016r;\r\\\u00ce\u009c\u00ae\u001b\"\u0080=\u0013\u00d9\u00a5c=t\u00b5{\u009c9\u00e4\u00c1\u00c4\u001d\u0083\u0082!\u0087\u00a3\u00e1\u0005O\u00c6C\u0018!\"#\u00a6\u00ab?\u0085\u0096\u00d4\u0000\u00cc\u00db\u00ce\u0017\u009e\u0095p\n(\u009a\u00db8\u00a7\u0014";
                  i2 = "\u00d9\u00ba\u00a0\u0088\u0016r;\r\\\u00ce\u009c\u00ae\u001b\"\u0080=\u0013\u00d9\u00a5c=t\u00b5{\u009c9\u00e4\u00c1\u00c4\u001d\u0083\u0082!\u0087\u00a3\u00e1\u0005O\u00c6C\u0018!\"#\u00a6\u00ab?\u0085\u0096\u00d4\u0000\u00cc\u00db\u00ce\u0017\u009e\u0095p\n(\u009a\u00db8\u00a7\u0014"
                     .length();
                  c0 = '(';
                  l3 = -1;
            }

            s1 = s.substring(++l3, l3 + c0);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 12348;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/rw", exception);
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
      String s = b(i, j);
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
         throw new RuntimeException("su/catlean/rw" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
