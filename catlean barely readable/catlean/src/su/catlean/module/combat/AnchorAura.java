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
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.game.oy;
import su.catlean.module.Module;
import su.catlean.setting.Keybind;

public final class AnchorAura extends Module {
   @NotNull
   public static final AnchorAura Q;
   static final KProperty[] U;
   @NotNull
   private static final IntSetting y;
   @NotNull
   private static final BoolSetting W;
   @NotNull
   private static final KeybindSetting Y;
   @NotNull
   private static oy v;
   private static final long a = xf.a(-8408799044278066558L, 3233058175772471483L, MethodHandles.lookup().lookupClass()).a(20457354849714L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private AnchorAura(int var1, char var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long j = ix ^ 43335072698589L;
      super(b<"p">(13504, 2379167353808927972L ^ ix), SubCategories.r(), null, j, 4, null);
   }

   private final int w(int var1, int var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long j = ix ^ 118987441725634L;
      return ((Number)y.p(this, j, U[0])).intValue();
   }

   private final boolean J(short var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long j = ix ^ 62906941243122L;
      return (Boolean)W.p(this, j, U[1]);
   }

   private final Keybind X(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 30076878362416L;
      return (dd)Y.p(this, ix, U[2]);
   }

   @Flow
   private final void o(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AnchorAura.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/AnchorAura.txt]
   private final void m(char var1, long var2, int[] var4) {
      long ix = ((long)var1 << 48 | var2 << 16 >>> 16) ^ a;
      Function0 function0 = null;
      boolean flag3 = xm.a<"m">(-7105124905197606156L, ix);
      function0 = AnchorAura::A;
      Iterable iterable = ArraysKt.reversed(var4);
      boolean flag1 = false;
      boolean flag = flag3;

      label38:
      for (Object object : iterable) {
         int j = ((Number)object).intValue();
         boolean flag2 = false;
         function0 = AnchorAura::A;

         try {
            ;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -7115403390829302991L, ix);
         }

         do {
            try {
               flag3 = flag;
               if (var1 >= 0) {
                  if (!flag) {
                     return;
                  }

                  flag3 = flag;
               }

               if (flag3) {
                  continue label38;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -7115403390829302991L, ix);
            }
         } while (var1 < 0);
         break;
      }

      function0.invoke();
   }

   private static final Unit A() {
      return Unit.INSTANCE;
   }

   private static final void o(Function0 var0) {
      var0.invoke();
   }

   private static final void C(Function0 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AnchorAura.txt]
   }

   private static final Unit A(int param0, Function0 param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AnchorAura.txt]
   }

   static {
      long l1 = a ^ 110871919403717L;
      long i6 = l1 ^ 47510574666055L;
      int i2 = (int)((l1 ^ 47510574666055L) >>> 32);
      int j2 = (int)((l1 ^ 47510574666055L) << 32 >>> 48);
      int k2 = (int)(i6 << 48 >>> 48);
      long l2 = l1 ^ 86540809713211L;
      i6 = l1 ^ 21908485198232L;
      int i3 = (int)((l1 ^ 21908485198232L) >>> 32);
      int j3 = (int)((l1 ^ 21908485198232L) << 32 >>> 48);
      int k3 = (int)(i6 << 48 >>> 48);
      long l3 = l1 ^ 29225619752256L;
      i6 = l1 ^ 23208976349623L;
      int i4 = (int)((l1 ^ 23208976349623L) >>> 48);
      int j4 = (int)((l1 ^ 23208976349623L) << 16 >>> 32);
      int k4 = (int)(i6 << 48 >>> 48);
      long l4 = l1 ^ 32767253146008L;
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
      String s1 = "<encrypted string table #1 — raw/blobs/AnchorAura/1.txt>";
      int k1 = 2398 /* encrypted table #0, raw/blobs/AnchorAura/0.txt */;
      char c0 = '8';
      int i5 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i5, i5 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((i5 += c0) >= k1) {
                     c = astring;
                     d = new String[14];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[7];
                     int j = 0;
                     String s = "\u00dd\u00b2\u000f9\u00dbW5\u00c9sq\u00dd\u00bb\u00b7\u00cf\u00d7\u0081l)8\u00df\u00b2\u00bdV\u00c3\u00d0\u00faE\b\u009f[\u00e7\u008fR]\u000b\u00e0\u00c6T\u0091'";
                     int k = "\u00dd\u00b2\u000f9\u00dbW5\u00c9sq\u00dd\u00bb\u00b7\u00cf\u00d7\u0081l)8\u00df\u00b2\u00bdV\u00c3\u00d0\u00faE\b\u009f[\u00e7\u008fR]\u000b\u00e0\u00c6T\u0091'"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int j5 = j++;
                        long k5 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = k5;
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
                           long l5 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[j5] = l5;
                                 if (b0 >= k) {
                                    g = along;
                                    h = new Integer[7];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          AnchorAura.class, b<"p">(29630, 6493291831821963056L ^ l1), b<"p">(28819, 7407486705151773719L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          AnchorAura.class, b<"p">(17516, 2606193968311580903L ^ l1), b<"p">(5794, 8701574843396024872L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          AnchorAura.class, b<"p">(11786, 317060019922981515L ^ l1), b<"p">(27054, 4318766471538480424L ^ l1), 0
                                       )
                                    };
                                    U = akproperty;
                                    Q = new AnchorAura(i3, (char)j3, (short)k3);
                                    y = SettingFactory.i(
                                       Q,
                                       l3,
                                       b<"p">(20940, 3987455818432621889L ^ l1),
                                       1,
                                       new IntRange(0, 5),
                                       null,
                                       null,
                                       c<"c">(17595, 6364483563229654794L ^ l1),
                                       null
                                    );
                                    W = SettingFactory.r(Q, b<"p">(21228, 82647192963165807L ^ l1), false, null, null, c<"c">(13216, 9087328812013508628L ^ l1), l4, null);
                                    Y = SettingFactory.B(
                                       i2,
                                       Q,
                                       b<"p">(14564, 5214816419976823908L ^ l1),
                                       new Keybind(0, l2, false, false, c<"c">(30824, 8193103449626907614L ^ l1), null),
                                       (char)j2,
                                       null,
                                       null,
                                       c<"c">(19563, 5135437876355213278L ^ l1),
                                       (short)k2,
                                       null
                                    );
                                    v = new oy((short)i4, j4, (char)k4);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j5] = l5;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00b6?%,K\u0004\u001f\u0011\u00c3k\u0084R\u00db\u009a[\u00f0";
                                 k = "\u00b6?%,K\u0004\u001f\u0011\u00c3k\u0084R\u00db\u009a[\u00f0".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j5 = j++;
                           k5 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i5);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i5 += c0) < k1) {
                     c0 = s1.charAt(i5);
                     continue label54;
                  }

                  s1 = "\u0015\r\u00a6\u00b0\u00f0\u0083\u00e9\u0081\u00c0\u001d*\u0096\u0090\u0098D\u00bc$\u00bbCt\u00ba\u0091\u0086\u00f4\u0091\u00fcZ3\u00cbty\u00bc>\u00a5SP:\u009aU\u009f\u0018r\u0010J\u00f6\u001d;\u00c1\u0019\")\u00ca\u00e0\u001c\u00a5\u0004\u0011\u0004\u008e\u001bK\u007f\rQ6";
                  k1 = "\u0015\r\u00a6\u00b0\u00f0\u0083\u00e9\u0081\u00c0\u001d*\u0096\u0090\u0098D\u00bc$\u00bbCt\u00ba\u0091\u0086\u00f4\u0091\u00fcZ3\u00cbty\u00bc>\u00a5SP:\u009aU\u009f\u0018r\u0010J\u00f6\u001d;\u00c1\u0019\")\u00ca\u00e0\u001c\u00a5\u0004\u0011\u0004\u008e\u001bK\u007f\rQ6"
                     .length();
                  c0 = '(';
                  i5 = -1;
            }

            s2 = s1.substring(++i5, i5 + c0);
            b1 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 31613;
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
            throw new RuntimeException("su/catlean/jf", exception);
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
         throw new RuntimeException("su/catlean/jf" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 27727;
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
            throw new RuntimeException("su/catlean/jf", exception);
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
         throw new RuntimeException("su/catlean/jf" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
