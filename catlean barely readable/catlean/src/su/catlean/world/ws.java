package su.catlean.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.types.op;

public final class ws implements op {
   @NotNull
   public static final ws K;
   @NotNull
   private static final ArrayDeque j;
   private static long i;
   private static float H;
   private static int C;
   @NotNull
   private static List p;
   private static long D;
   private static long B;
   private static boolean c;
   private static final long a = xf.a(258535378744136430L, 2448218031834050598L, MethodHandles.lookup().lookupClass()).a(67349031749563L);
   private static final String[] b;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   private ws() {
   }

   @NotNull
   public final List c() {
      return p;
   }

   public final void U(@NotNull List var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"i">(28092, 4082560892119222840L ^ var2));
      p = var1;
   }

   public final long m() {
      return D;
   }

   public final float x() {
      return new BigDecimal((double)H).setScale(2, RoundingMode.HALF_UP).floatValue();
   }

   public final float K(long var1, byte var3) {
      long ix = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;
      long jx = ix ^ 70631079633771L;
      return new BigDecimal(20.0 * this.n(jx)).setScale(2, RoundingMode.HALF_UP).floatValue();
   }

   public final float n(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ws.txt]
   }

   @Flow(
      priority = 10
   )
   private final void R(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ws.txt]
   }

   @Flow
   private final void W(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ws.txt]
   }

   public final int L(char param1, @NotNull Player param2, char param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ws.txt]
   }

   public final boolean q(int param1, int param2, char param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ws.txt]
   }

   private final List r(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 110942159644995L;
      boolean flag1 = xm.a<"m">(4411612046900522978L, var1);
      List list = new ArrayList();
      Iterator iterator = this.d(ix).iterator();
      boolean flag = flag1;

      label34:
      while (iterator.hasNext()) {
         LevelChunk levelchunk = (LevelChunk)iterator.next();

         do {
            try {
               if (var1 > 0L) {
                  if (flag) {
                     return list;
                  }

                  list.addAll(levelchunk.getBlockEntities().values());
               }

               if (!flag) {
                  continue label34;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 4337342635640573657L, var1);
            }
         } while (var1 < 0L);
         break;
      }

      return list;
   }

   @NotNull
   public final List d(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ws.txt]
   }

   @NotNull
   public final List O(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ws.txt]
   }

   public final boolean u(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ws.txt]
   }

   public final long U() {
      return B - D;
   }

   static {
      long l1 = a ^ 21606490645142L;
      xm.a<"m">(false, 6163569245817011183L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j1 = 0;
      String s1 = "\u009a\u00cf\u009d\u0086;\u009c\u0006\u00f7\u00a65\u008a\rC MX\u00ba\u00ab\u00d3r\u0001\u00daF\u0096.\u00c8\u0091\u00cd\u00e9\u00a6\u008am\u0010\u00b6\u00a3\u00e2\u00b8\u00b4\u00ba\u00dfX#\u0086\u0085\u00a7\u00f2\u009f\u00ed((\u0089UI\t\u001a_\u008a\u0000t\u00c1<\u0003\u0091Q\u00f8\u0017\u00d2X\u00f0\u00e2\u0084\u00efy\u00fc:\u0019^\u00e0?N(\u00a9Eb\u00b1@\b\u001f\u0006\u009d";
      int k1 = "\u009a\u00cf\u009d\u0086;\u009c\u0006\u00f7\u00a65\u008a\rC MX\u00ba\u00ab\u00d3r\u0001\u00daF\u0096.\u00c8\u0091\u00cd\u00e9\u00a6\u008am\u0010\u00b6\u00a3\u00e2\u00b8\u00b4\u00ba\u00dfX#\u0086\u0085\u00a7\u00f2\u009f\u00ed((\u0089UI\t\u001a_\u008a\u0000t\u00c1<\u0003\u0091Q\u00f8\u0017\u00d2X\u00f0\u00e2\u0084\u00efy\u00fc:\u0019^\u00e0?N(\u00a9Eb\u00b1@\b\u001f\u0006\u009d"
         .length();
      char c0 = ' ';
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     d = new String[5];
                     h = new HashMap(13);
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
                     String s = "i\u00beW\u00c6\t\u0003B\u0012\u00da8\u00187?\u00dbE,";
                     int k = "i\u00beW\u00c6\t\u0003B\u0012\u00da8\u00187?\u00dbE,".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = jx++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j2;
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
                           long k2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= k) {
                                    f = along;
                                    g = new Integer[4];
                                    K = new ws();
                                    j = new ArrayDeque(b<"i">(22932, 2827924903855727131L ^ l1));
                                    i = 1L;
                                    p = new ArrayList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00dfM\u00ee\u00e8^y\u00b9\u00abB<z\u00eb\u0011x\u00fa:";
                                 k = "\u00dfM\u00ee\u00e8^y\u00b9\u00abB<z\u00eb\u0011x\u00fa:".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = jx++;
                           j2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u008c\u0096\f\u00e1\u0087\u00a7c|C\u00cc\\gV8f\u001a}l\u00e0l,\u00ce\u0094\u0019y\u00e3\u00eflv\u0019i\u00bb\u0010]\u0004e\u0006\u00ce\u00bf\"\u00ca\u00e5#\u00ecf\u00a8\u0098q\u0007";
                  k1 = "\u008c\u0096\f\u00e1\u0087\u00a7c|C\u00cc\\gV8f\u001a}l\u00e0l,\u00ce\u0094\u0019y\u00e3\u00eflv\u0019i\u00bb\u0010]\u0004e\u0006\u00ce\u00bf\"\u00ca\u00e5#\u00ecf\u00a8\u0098q\u0007"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void L(boolean var0) {
      c = var0;
   }

   public static boolean y() {
      return c;
   }

   public static boolean Y() {
      boolean flag = y();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 9719;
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
            throw new RuntimeException("su/catlean/ws", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
         d[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = a(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/ws" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 12199;
      if (g[ix] == null) {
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
         long jx = f[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])h.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ws", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[ix] = k;
      }

      return g[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/ws" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
