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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.network.SendPacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;

public final class ProjectilePredict extends Module {
   @NotNull
   public static final ProjectilePredict I;
   static final KProperty[] M;
   @NotNull
   private static final BoolSetting O;
   @NotNull
   private static final EnumSetting R;
   @NotNull
   private static final IntSetting o;
   @NotNull
   private static final BoolSetting X;
   @NotNull
   private static final BoolSetting T;
   private static final long a = xf.a(5372637541451097731L, 5359477371770307590L, MethodHandles.lookup().lookupClass()).a(174597348617491L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private ProjectilePredict(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 127057345624876L;
      super(b<"i">(998, 2105983076088925522L ^ var1), SubCategories.s(), null, ix, 4, null);
   }

   private final boolean f(short var1, int var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long j = ix ^ 46507570708319L;
      return (Boolean)O.p(this, j, M[0]);
   }

   private final void A(int var1, short var2, boolean var3, short var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      long j = ix ^ 14991876396814L;
      O.E(this, j, M[0], var3);
   }

   private final si L(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 67133664746899L;
      return (si)R.p(this, ix, M[1]);
   }

   private final void m(si var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 63789580201152L;
      R.E(this, ix, M[1], var1);
   }

   private final int J(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 21296809402467L;
      return ((Number)o.p(this, ix, M[2])).intValue();
   }

   private final void S(int var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 7519635923173L;
      o.E(this, ix, M[2], var1);
   }

   private final boolean G(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 58808079215166L;
      return (Boolean)X.p(this, ix, M[3]);
   }

   private final void g(short var1, char var2, int var3, boolean var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long j = ix ^ 102621276772323L;
      X.E(this, j, M[3], var4);
   }

   private final boolean N(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 135521692208671L;
      return (Boolean)T.p(this, ix, M[4]);
   }

   private final void k(boolean var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 108254683933004L;
      T.E(this, ix, M[4], var1);
   }

   @Flow
   private final void D(SendPacket var1) {
      System.out.println(var1.getPacket().getClass().getSimpleName());
   }

   @Flow
   private final void S(ReceivePacket var1) {
      System.out.println(var1.getPacket().getClass().getSimpleName());
   }

   @Flow
   private final void U(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ProjectilePredict.txt]
   }

   public final void F(@NotNull Item param1, float param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ProjectilePredict.txt]
   }

   private static final boolean i() {
      long ix = a ^ 98631124657946L;
      long j = ix ^ 38578036501357L;

      try {
         if (I.L(j) == si.CUSTOM) {
            return true;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 8579823280487945013L, ix);
      }

      return false;
   }

   static {
      long l1 = a ^ 76155554904371L;
      long i2 = l1 ^ 112831517663647L;
      long j2 = l1 ^ 68503089986205L;
      long k2 = l1 ^ 85445997521440L;
      long l2 = l1 ^ 82393922832120L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[22];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/ProjectilePredict/1.txt>";
      int k1 = 2440 /* encrypted table #0, raw/blobs/ProjectilePredict/0.txt */;
      char c0 = ' ';
      int i3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i3, i3 + c0);
         int l3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (l3) {
               case 0:
                  astring[j1++] = s3;
                  if ((i3 += c0) >= k1) {
                     c = astring;
                     d = new String[22];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[6];
                     int j = 0;
                     String s = "\u00c6vD\u00e8\u008asX\u008f^\u00aa6\u00b0@\u0091\u00d8\u00d8\u00d4\u001996\u00f1\u0019\u00ac\u00c5\u00aba\u00d4\u001d\u00db\u00e3\u00a1\\";
                     int k = "\u00c6vD\u00e8\u008asX\u008f^\u00aa6\u00b0@\u0091\u00d8\u00d8\u00d4\u001996\u00f1\u0019\u00ac\u00c5\u00aba\u00d4\u001d\u00db\u00e3\u00a1\\"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l3 = j++;
                        long j3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j3;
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
                           long k3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l3] = k3;
                                 if (b0 >= k) {
                                    g = along;
                                    h = new Integer[6];
                                    KProperty[] akproperty = new KProperty[]{
                                       new MutablePropertyReference1Impl(
                                          ProjectilePredict.class, b<"i">(28962, 6225307973281927101L ^ l1), b<"i">(32588, 5547038715844215236L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          ProjectilePredict.class, b<"i">(16581, 510858962346376783L ^ l1), b<"i">(12086, 1921055166476980671L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          ProjectilePredict.class, b<"i">(26011, 7552277971481451287L ^ l1), b<"i">(1135, 3137083760656104170L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          ProjectilePredict.class, b<"i">(30242, 90176182418524350L ^ l1), b<"i">(22092, 5608100326402517195L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          ProjectilePredict.class, b<"i">(437, 7677974514556485416L ^ l1), b<"i">(21855, 8953452784180456391L ^ l1), 0
                                       )
                                    };
                                    M = akproperty;
                                    I = new ProjectilePredict(i2);
                                    O = SettingFactory.r(I, b<"i">(5344, 8270269216809691746L ^ l1), true, null, null, c<"w">(29456, 6240345795090638675L ^ l1), l2, null);
                                    R = SettingFactory.P(
                                       I, b<"i">(29899, 3411464901733698125L ^ l1), si.SMART, j2, null, null, c<"w">(28229, 2477871413230107140L ^ l1), null
                                    );
                                    o = SettingFactory.i(
                                       I,
                                       k2,
                                       b<"i">(3389, 7183440509549949859L ^ l1),
                                       1,
                                       new IntRange(1, c<"w">(19674, 4206031052803791006L ^ l1)),
                                       null,
                                       ProjectilePredict::i,
                                       c<"w">(2886, 7258456763430149894L ^ l1),
                                       null
                                    );
                                    X = SettingFactory.r(I, b<"i">(31341, 4287238999730472160L ^ l1), true, null, null, c<"w">(28229, 2477871413230107140L ^ l1), l2, null);
                                    T = SettingFactory.r(I, b<"i">(11337, 8709879942683759309L ^ l1), true, null, null, c<"w">(28229, 2477871413230107140L ^ l1), l2, null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = k3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = ",\u00b5g3~\u008d\u00b8\u0016\u00bc\u0003\u00ea?q\u008ea\u0002";
                                 k = ",\u00b5g3~\u008d\u00b8\u0016\u00bc\u0003\u00ea?q\u008ea\u0002".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l3 = j++;
                           j3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i3 += c0) < k1) {
                     c0 = s1.charAt(i3);
                     continue label54;
                  }

                  s1 = "\u00c7\u0004\u00fd\u00e3\u0088\u00e86\u00e7;\u00d8r\u0081\u00ad\u009e6\u0015\u00d7\u00cbL/\u00ea\u00aa,l\u008eXZP\u00aa\u001a\u00e1\u00f5\u001b\u008a:\u00aaf1\u00e9\u0016(\u009ft\u00cd`\u00df\u00ea\u00db\u00db3\u0094C\u00ff\u00ed\u00f8\u00d5\t\t-\u00f2[\u00de\u00e1\u0001K\u00a4G\u00bc\u00f4W\u00ef;\u0013\u008es\u0019\u00b4s\n\u00d0\u00c9";
                  k1 = "\u00c7\u0004\u00fd\u00e3\u0088\u00e86\u00e7;\u00d8r\u0081\u00ad\u009e6\u0015\u00d7\u00cbL/\u00ea\u00aa,l\u008eXZP\u00aa\u001a\u00e1\u00f5\u001b\u008a:\u00aaf1\u00e9\u0016(\u009ft\u00cd`\u00df\u00ea\u00db\u00db3\u0094C\u00ff\u00ed\u00f8\u00d5\t\t-\u00f2[\u00de\u00e1\u0001K\u00a4G\u00bc\u00f4W\u00ef;\u0013\u008es\u0019\u00b4s\n\u00d0\u00c9"
                     .length();
                  c0 = '(';
                  i3 = -1;
            }

            s2 = s1.substring(++i3, i3 + c0);
            l3 = 0;
         }
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 22039;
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
            throw new RuntimeException("su/catlean/j2", exception);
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
         throw new RuntimeException("su/catlean/j2" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 31962;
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
            throw new RuntimeException("su/catlean/j2", exception);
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
         throw new RuntimeException("su/catlean/j2" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
