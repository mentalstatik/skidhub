package su.catlean.module.misc;

import java.io.UnsupportedEncodingException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.net.MalformedURLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.network.SendPacket;
import su.catlean.model.o;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class ChatRelay extends Module {
   @NotNull
   public static final ChatRelay a;
   static final KProperty[] M;
   @NotNull
   private static final EnumSetting c;
   @NotNull
   private static final EnumSetting W;
   @NotNull
   private static final List T;
   @Nullable
   private static String u;
   private static final long d = xf.a(-772552946421616833L, 1581512297747614128L, MethodHandles.lookup().lookupClass()).a(33216654215721L);
   private static final String[] e;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map n;

   private ChatRelay(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 84804624459422L;
      super(b<"u">(10738, 5021540137150718864L ^ var1), SubCategories.K(), null, ix, 4, null);
   }

   private final d8 J(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 11761647487293L;
      return (d8)c.p(this, ix, M[0]);
   }

   private final d8 H(long var1) {
      var1 = d ^ var1;
      long ix = var1 ^ 102845734449732L;
      return (d8)W.p(this, ix, M[1]);
   }

   @Flow
   private final void g(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChatRelay.txt]
   }

   @Flow
   private final void h(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChatRelay.txt]
   }

   private final String z(short param1, String param2, String param3, long param4) throws UnsupportedEncodingException, MalformedURLException {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChatRelay.txt]
   }

   public static final String x(ChatRelay var0, String var1, String var2, long var3) {
      var3 = d ^ var3;
      int ix = (int)((var3 ^ 99255263035926L) >>> 48);
      long jx = (var3 ^ 99255263035926L) << 16 >>> 16;
      return var0.z((short)ix, var1, var2, jx);
   }

   public static final d8 o(long var0, ab var2) {
      var0 = d ^ var0;
      long ix = var0 ^ 127927693864349L;
      return var2.J(ix);
   }

   public static final d8 f(ChatRelay var0, int var1, char var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ d;
      long jx = ix ^ 116232461592971L;
      return var0.H(jx);
   }

   public static final void z(String var0) {
      u = var0;
   }

   static {
      long l1 = d ^ 68125802804692L;
      long i2 = l1 ^ 30286445689047L;
      long j2 = l1 ^ 35768327909578L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[23];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/ChatRelay/1.txt>";
      int k1 = 4649 /* encrypted table #0, raw/blobs/ChatRelay/0.txt */;
      char c0 = 16;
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
                     e = astring;
                     g = new String[23];
                     n = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int jx = 0;
                     String s = "\u00fagm\u00b6\u00f10\u00ab\u00bc\u00a81#\u00db\u00aav\u00ff\f";
                     int k = "\u00fagm\u00b6\u00f10\u00ab\u00bc\u00a81#\u00db\u00aav\u00ff\f".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        j3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        j3 = jx++;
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
                                    i = along;
                                    j = new Integer[4];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          ChatRelay.class, b<"u">(22016, 4246615189672375212L ^ l1), b<"u">(5115, 8737651932418471492L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(ChatRelay.class, b<"u">(3758, 3801878158971661071L ^ l1), b<"u">(24962, 801586196359775295L ^ l1), 0)
                                    };
                                    M = akproperty;
                                    a = new ChatRelay(j2);
                                    c = SettingFactory.P(a, b<"u">(24688, 5338949835331831254L ^ l1), d8.RU, i2, null, null, c<"s">(30907, 1690540672863442238L ^ l1), null);
                                    W = SettingFactory.P(a, b<"u">(22202, 8574994348376666910L ^ l1), d8.UK, i2, null, null, c<"s">(28994, 3664949945768680644L ^ l1), null);
                                    String[] astring1 = new String[]{
                                       b<"u">(8793, 7106517245311207411L ^ l1),
                                       b<"u">(30962, 5032842838786743645L ^ l1),
                                       b<"u">(4014, 4231532716971158037L ^ l1),
                                       b<"u">(12872, 140521000374294512L ^ l1)
                                    };
                                    T = CollectionsKt.listOf(astring1);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j3] = i3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "b\u00faKv\u00b3\u00e2\u00b2\u00f6\u009a0\u00eds\u00a4\u0099X\u0082";
                                 k = "b\u00faKv\u00b3\u00e2\u00b2\u00f6\u009a0\u00eds\u00a4\u0099X\u0082".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j3 = jx++;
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

                  s1 = "$\u00b6\u00fc99xj\u00fc\u00d3\u00d1+\u00ad\u0005\u00a7)-\u00aa\u0019t/\u0012i\u00a5\u00b0\u00d8)\u00c9Nz\u00eec\u008d\u00e1\u0083\u0012\u001b6\u00ben\u00fc(V\u0002\u00bc\u0084V \u0093\u008d\u00ee?\u009b\u007f\u009d\u0097\u008a\u0016\u00ca\u00e6\u0019\u008f0^\u00b7\f2\u00b4r\u00f3\u00cf\u00f3\u0019c\u00da\u00d4\u00c9H\u00ce\u00a8b#";
                  k1 = "$\u00b6\u00fc99xj\u00fc\u00d3\u00d1+\u00ad\u0005\u00a7)-\u00aa\u0019t/\u0012i\u00a5\u00b0\u00d8)\u00c9Nz\u00eec\u008d\u00e1\u0083\u0012\u001b6\u00ben\u00fc(V\u0002\u00bc\u0084V \u0093\u008d\u00ee?\u009b\u007f\u009d\u0097\u008a\u0016\u00ca\u00e6\u0019\u008f0^\u00b7\f2\u00b4r\u00f3\u00cf\u00f3\u0019c\u00da\u00d4\u00c9H\u00ce\u00a8b#"
                     .length();
                  c0 = '(';
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            j3 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 3967;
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
            throw new RuntimeException("su/catlean/ab", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = e[ix].getBytes("ISO-8859-1");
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
         throw new RuntimeException("su/catlean/ab" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 1878;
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
            throw new RuntimeException("su/catlean/ab", exception);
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
         throw new RuntimeException("su/catlean/ab" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
