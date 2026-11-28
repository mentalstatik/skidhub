package su.catlean.module.combat;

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
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.ReachStateEvent;
import su.catlean.module.Module;

public final class Reach2 extends Module {
   @NotNull
   public static final Reach2 Q;
   @NotNull
   private static final FloatSetting j;
   @NotNull
   private static final FloatSetting i;
   private static final long a = xf.a(-5438556353889276809L, -8089929135957272220L, MethodHandles.lookup().lookupClass()).a(264712963872821L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private Reach2(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 113759174551586L;
      super(b<"a">(4770, 3683815092976800979L ^ var1), SubCategories.r(), null, ix, 4, null);
   }

   private final float A(char var1, int var2, char var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 11277958266410L;
      return ((Number)j.p(this, jx, u[0])).floatValue();
   }

   private final float c(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 92891382044169L;
      return ((Number)i.p(this, ix, u[1])).floatValue();
   }

   @Flow
   private final void E(ReachStateEvent var1) {
      long ix = a ^ 75563545834346L;
      long jx = ix ^ 96133425198215L;
      long j1 = ix ^ 10260170316964L;
      int k = (int)((ix ^ 10260170316964L) >>> 48);
      int l = (int)((ix ^ 10260170316964L) << 16 >>> 32);
      int i1 = (int)(j1 << 48 >>> 48);
      var1.setBlockRange(this.A((char)k, l, (char)i1));
      var1.setEntityRange(this.c(jx));
      var1.cancel();
   }

   static {
      long l1 = a ^ 107754202093638L;
      long i2 = l1 ^ 93620765463524L;
      long j2 = l1 ^ 67870973992738L;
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
      String s1 = "@\u00c0\u00f3\u00bc\u00b4\u0014x\u009a\u00ffL\u00bb\u00b2_\u00d1\u0011= \u00816\u00f1\u00a1Q3D\u00de\u00a4`\u001cY\b\u0004\u00e0Q\u0014x\u00ed\u0088\u00cd\u00ab@\u0083\u00b1\u009dO\u00d8\u0090\u00efZF\u0010Dc\u0080\u00dc\u008d\u0006=\u00dd\u0010g\u00d1\"G\u00fd\u00af0 K\u00a6U\u00ae\u00e9\u0095\u00f1\u0081\u00d7\u0084\u00c3\u00ff\u00d39\u00a5\u00ed\u0090\u00ab\u0082\u00ff?@\u0007B]\u0093\u0013\u00f9\u00bd\u0094\u00d8\u00cd(o\u00e5\u00f2\u00aa9K\u00d9\u00fd\u00be\u0010=4\u0014:u\u009a\u00f6Kd\u00c0\u0010\u00af\u00149\u00b1\u00052\u00d4,\u00c6(\u00bd\u00afQA\u0083\u00f4ny\u00e7";
      int k1 = "@\u00c0\u00f3\u00bc\u00b4\u0014x\u009a\u00ffL\u00bb\u00b2_\u00d1\u0011= \u00816\u00f1\u00a1Q3D\u00de\u00a4`\u001cY\b\u0004\u00e0Q\u0014x\u00ed\u0088\u00cd\u00ab@\u0083\u00b1\u009dO\u00d8\u0090\u00efZF\u0010Dc\u0080\u00dc\u008d\u0006=\u00dd\u0010g\u00d1\"G\u00fd\u00af0 K\u00a6U\u00ae\u00e9\u0095\u00f1\u0081\u00d7\u0084\u00c3\u00ff\u00d39\u00a5\u00ed\u0090\u00ab\u0082\u00ff?@\u0007B]\u0093\u0013\u00f9\u00bd\u0094\u00d8\u00cd(o\u00e5\u00f2\u00aa9K\u00d9\u00fd\u00be\u0010=4\u0014:u\u009a\u00f6Kd\u00c0\u0010\u00af\u00149\u00b1\u00052\u00d4,\u00c6(\u00bd\u00afQA\u0083\u00f4ny\u00e7"
         .length();
      char c0 = 16;
      int k2 = -1;

      label47:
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
                     c = astring;
                     d = new String[7];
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
                     String s = "\u00bc\u0087\u001b\u00f6~3\u0086\u00d9\u009d\u00d9\u007f`>`v\u00e8";
                     int k = "\u00bc\u0087\u001b\u00f6~3\u0086\u00d9\u009d\u00d9\u007f`>`v\u00e8".length();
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

                     KProperty[] akproperty = new KProperty[]{
                        new PropertyReference1Impl(Reach2.class, b<"a">(25283, 550988219066602537L ^ l1), b<"a">(10869, 2803699926248725656L ^ l1), 0),
                        new PropertyReference1Impl(Reach2.class, b<"a">(2900, 6165366655849872829L ^ l1), b<"a">(16603, 4496408619504891447L ^ l1), 0)
                     };
                     u = akproperty;
                     Q = new Reach2(i2);
                     j = SettingFactory.H(Q, b<"a">(4615, 548253086229603567L ^ l1), 3.0F, RangesKt.rangeTo(0.1F, 10.0F), null, null, (int)along[0], null, j2);
                     i = SettingFactory.H(Q, b<"a">(6900, 5969612323077532699L ^ l1), 3.0F, RangesKt.rangeTo(0.1F, 10.0F), null, null, (int)along[1], null, j2);
                     return;
                  }

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k2 += c0) < k1) {
                     c0 = s1.charAt(k2);
                     continue label47;
                  }

                  s1 = "\u00bbM\u00de3\u00c8\u0082\u0004\u00c8\u0006\u0098O\u001f\u00e0I\u00e9\u00a1\u0007C\u00d2\u00ef2\u00e8o\u00a2KY <\u00e0\u00c4S\u008c \u00b4FJW'}Kz\u001e\u000f0\u007f\u00f3g\u00fe\u00b0=\u00f8\u00eb\u0018}{\u0096\r\u00b9\u008b\u0083a<\u00f0\u00cb\u00b0";
                  k1 = "\u00bbM\u00de3\u00c8\u0082\u0004\u00c8\u0006\u0098O\u001f\u00e0I\u00e9\u00a1\u0007C\u00d2\u00ef2\u00e8o\u00a2KY <\u00e0\u00c4S\u008c \u00b4FJW'}Kz\u001e\u000f0\u007f\u00f3g\u00fe\u00b0=\u00f8\u00eb\u0018}{\u0096\r\u00b9\u008b\u0083a<\u00f0\u00cb\u00b0"
                     .length();
                  c0 = ' ';
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            l2 = 0;
         }
      }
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 3537;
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
            throw new RuntimeException("su/catlean/jz", exception);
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
         throw new RuntimeException("su/catlean/jz" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
