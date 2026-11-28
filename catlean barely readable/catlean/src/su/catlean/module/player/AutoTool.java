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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;

public final class AutoTool extends Module {
   @NotNull
   public static final AutoTool W;
   @NotNull
   private static final IntSetting O;
   private static final long a = xf.a(1650022410130457135L, -4461699119127895151L, MethodHandles.lookup().lookupClass()).a(84834042595777L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private AutoTool(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 43707517988089L;
      super(b<"d">(410, 3592818691530088235L ^ var1), SubCategories.J(), null, ix, 4, null);
   }

   private final int X(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 83147382396124L;
      return ((Number)O.p(this, ix, B[0])).intValue();
   }

   @Flow
   public final void N(@NotNull PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoTool.txt]
   }

   static {
      long l1 = a ^ 67119069116778L;
      long i2 = l1 ^ 82017750939155L;
      long j2 = l1 ^ 32261463864596L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int j1 = 0;
      String s1 = "\u001et\u00ad\r$\u00d5~2\u00c7\u00e6\u0018\u00a3\u0094\u00ba\u00ec\u00fcQ\u0005\u0095M4\f9\u00b4\u00af\u00b3\u00c1\u0010Z\u00e1\u0098\u001e\u0016\u00f4C\u0085\u00e5\u0096\u00ceT \u00a8|\u001f\u00b5uf&E>\u00d1\u00fc\u00ba\u00b3\u00fb\u0004\u0094T\u00e3\u00d4\u0098\u00e4\u00e6\u008d78\fy\u0086\u00025\u008ef \u00a9^/\u00c6\u0001s\u00a7=\u009ex\u0012\u00d9\u008fe\u00ca\u00af(\u0001+\u0002\u00be\u00ed\u0017\u0015>\u0090\u00f8#l=\u00e7\u001e \u00b36I\u00f3u\u00aa\u00b6`\u00afcZ\u00c3\u00a2\u00bc\u00c6\u0086b!\u00fd\u00b4F\u0086\u00a9\t\u00db\u00c4\u00a3r\u001ag\u001d4";
      int k1 = "\u001et\u00ad\r$\u00d5~2\u00c7\u00e6\u0018\u00a3\u0094\u00ba\u00ec\u00fcQ\u0005\u0095M4\f9\u00b4\u00af\u00b3\u00c1\u0010Z\u00e1\u0098\u001e\u0016\u00f4C\u0085\u00e5\u0096\u00ceT \u00a8|\u001f\u00b5uf&E>\u00d1\u00fc\u00ba\u00b3\u00fb\u0004\u0094T\u00e3\u00d4\u0098\u00e4\u00e6\u008d78\fy\u0086\u00025\u008ef \u00a9^/\u00c6\u0001s\u00a7=\u009ex\u0012\u00d9\u008fe\u00ca\u00af(\u0001+\u0002\u00be\u00ed\u0017\u0015>\u0090\u00f8#l=\u00e7\u001e \u00b36I\u00f3u\u00aa\u00b6`\u00afcZ\u00c3\u00a2\u00bc\u00c6\u0086b!\u00fd\u00b4F\u0086\u00a9\t\u00db\u00c4\u00a3r\u001ag\u001d4"
         .length();
      char c0 = '(';
      int k2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int j3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (j3) {
               case 0:
                  astring[j1++] = s3;
                  if ((k2 += c0) >= k1) {
                     c = astring;
                     d = new String[6];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int j = 0;
                     String s = "*\u00da\u00bb\u00f5&b$|I\u00b5\u00efT}\u00d3\u00ee\u0083";
                     int k = "*\u00da\u00bb\u00f5&b$|I\u00b5\u00efT}\u00d3\u00ee\u0083".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        j3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        j3 = j++;
                        long l2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = l2;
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
                           switch (b2) {
                              case 0:
                                 along1[j3] = i3;
                                 if (b0 >= k) {
                                    g = along;
                                    h = new Integer[4];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(AutoTool.class, b<"d">(6546, 663601141178138610L ^ l1), b<"d">(22336, 5717674836680552742L ^ l1), 0)
                                    };
                                    B = akproperty;
                                    W = new AutoTool(i2);
                                    O = SettingFactory.i(
                                       W,
                                       j2,
                                       b<"d">(30230, 7512668929971064949L ^ l1),
                                       c<"r">(12193, 6920212636059592359L ^ l1),
                                       new IntRange(1, c<"r">(28024, 1166258001734509692L ^ l1)),
                                       null,
                                       null,
                                       c<"r">(23052, 8156225810417685259L ^ l1),
                                       null
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j3] = i3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "*\u00f5:\u00d2o'\u00d6\u00ae\u00c7l\u00e5N\u00c3\u00ee\u00970";
                                 k = "*\u00f5:\u00d2o'\u00d6\u00ae\u00c7l\u00e5N\u00c3\u00ee\u00970".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j3 = j++;
                           l2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k2 += c0) < k1) {
                     c0 = s1.charAt(k2);
                     continue label54;
                  }

                  s1 = "\u00c80\u0017OB\u00bb/Q\u00ec\u00fc\u00c6\u00fe\u0005\u0019\u0016\u0010\u00c4\u0005\u008a8v\u00c7Ba\u00cb\u00cag\u0099\u0013qW\u00ddS\u0082\u00ec\u0018\r\u00b0o\u00cd\u0018\u0011oO\u00ec&\u00c4\u00c1$41\u00c4G\u00a8\u00df\u0016\u00bd\u008f\u00da\u008dI\u008aP\u00ff\u00fc";
                  k1 = "\u00c80\u0017OB\u00bb/Q\u00ec\u00fc\u00c6\u00fe\u0005\u0019\u0016\u0010\u00c4\u0005\u008a8v\u00c7Ba\u00cb\u00cag\u0099\u0013qW\u00ddS\u0082\u00ec\u0018\r\u00b0o\u00cd\u0018\u0011oO\u00ec&\u00c4\u00c1$41\u00c4G\u00a8\u00df\u0016\u00bd\u008f\u00da\u008dI\u008aP\u00ff\u00fc"
                     .length();
                  c0 = '(';
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            j3 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 4557;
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
            throw new RuntimeException("su/catlean/jy", exception);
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
         throw new RuntimeException("su/catlean/jy" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 16041;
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
            throw new RuntimeException("su/catlean/jy", exception);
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
         throw new RuntimeException("su/catlean/jy" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
