package su.catlean.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.AfterReceivePacket;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.combat.AbstractBlockAuraBase;
import su.catlean.net.su;

public final class _e extends AbstractBlockAuraBase {
   @NotNull
   public static final _e L;
   static final KProperty[] c;
   @NotNull
   private static final FloatSetting J;
   @NotNull
   private static final BoolSetting C;
   @NotNull
   private static final BoolSetting R;
   @NotNull
   private static List D;
   private static final long e = xf.a(2176048721266847982L, -8604637473099069801L, MethodHandles.lookup().lookupClass()).a(1699624079090L);
   private static final String[] g;
   private static final String[] n;
   private static final Map w = new HashMap(13);
   private static final long[] P;
   private static final Integer[] Q;
   private static final Map S;

   private _e(long var1) {
      var1 = e ^ var1;
      long i = var1 ^ 51380744424776L;
      super(c<"a">(25785, 6101271212003977726L ^ var1), SubCategories.l(), f<"n">(23497, 1054010491846183728L ^ var1), i, false);
   }

   private final float c(long var1, char var3) {
      long i = (var1 << 16 | (long)var3 << 48 >>> 48) ^ e;
      long j = i ^ 49096928000088L;
      return ((Number)J.p(this, j, c[0])).floatValue();
   }

   private final void P(float var1, long var2) {
      var2 = e ^ var2;
      long i = var2 ^ 100640092296989L;
      J.E(this, i, c[0], var1);
   }

   private final boolean w(long var1) {
      var1 = e ^ var1;
      long i = var1 ^ 115978567620948L;
      return (Boolean)C.p(this, i, c[1]);
   }

   private final void n(boolean var1, long var2) {
      var2 = e ^ var2;
      long i = var2 ^ 39677202763849L;
      C.E(this, i, c[1], var1);
   }

   private final boolean L(long var1) {
      var1 = e ^ var1;
      long i = var1 ^ 123251765175372L;
      return (Boolean)R.p(this, i, c[2]);
   }

   private final void c(int var1, boolean var2, byte var3, int var4) {
      long i = ((long)var1 << 32 | (long)var3 << 56 >>> 32 | (long)var4 << 40 >>> 40) ^ e;
      long j = i ^ 59830959360271L;
      R.E(this, j, c[2], var2);
   }

   @Flow
   private final void r(AfterReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_e.txt]
   }

   @Flow
   private final void g(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_e.txt]
   }

   private final List L(int param1, short param2, BlockPos param3, boolean param4, char param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_e.txt]
   }

   private final List H(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_e.txt]
   }

   private static final boolean g(t1 param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_e.txt]
   }

   private static final boolean N(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long l1 = e ^ 65606191726655L;
      long i2 = l1 ^ 54447672512737L;
      long j2 = l1 ^ 53442673482392L;
      long k2 = l1 ^ 40089773253730L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[20];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/_e/1.txt>";
      int k1 = 2606 /* encrypted table #0, raw/blobs/_e/0.txt */;
      char c0 = '(';
      int l2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l2, l2 + c0);
         int k3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = c(abyte2).intern();
            switch (k3) {
               case 0:
                  astring[j1++] = s3;
                  if ((l2 += c0) >= k1) {
                     g = astring;
                     n = new String[20];
                     S = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[8];
                     int j = 0;
                     String s = "\u0014\u00bd\u0006\u00e6\u00bdM\u00e3UG\u00dc%\u00b8\u00fe\u00d9\u00d5\u00fe\u0015\u00f9\u00c8\u0082\u000b r4\u00aa\u00d3ko\u00ac\u00bdh\u009e-@\u0080\u00f1\u008a\u0013\u00bf\u0005\u00e2\u00bb51\u00db\u00d8\u00e8L";
                     int k = "\u0014\u00bd\u0006\u00e6\u00bdM\u00e3UG\u00dc%\u00b8\u00fe\u00d9\u00d5\u00fe\u0015\u00f9\u00c8\u0082\u000b r4\u00aa\u00d3ko\u00ac\u00bdh\u009e-@\u0080\u00f1\u008a\u0013\u00bf\u0005\u00e2\u00bb51\u00db\u00d8\u00e8L"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = j++;
                        long i3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = i3;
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
                           long j3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[k3] = j3;
                                 if (b0 >= k) {
                                    P = along;
                                    Q = new Integer[8];
                                    KProperty[] akproperty = new KProperty[]{
                                       new MutablePropertyReference1Impl(
                                          _e.class, c<"a">(22276, 4345812531119672038L ^ l1), c<"a">(24426, 5114291828825408132L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          _e.class, c<"a">(2241, 3959624100627682605L ^ l1), c<"a">(473, 307191877487467564L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          _e.class, c<"a">(3011, 7053933232161592887L ^ l1), c<"a">(7976, 6254196243406652127L ^ l1), 0
                                       )
                                    };
                                    c = akproperty;
                                    L = new _e(k2);
                                    J = SettingFactory.H(
                                       L,
                                       c<"a">(11194, 4261828933164381786L ^ l1),
                                       0.8F,
                                       RangesKt.rangeTo(0.0F, 0.9F),
                                       null,
                                       null,
                                       f<"n">(11292, 8106006636365163585L ^ l1),
                                       null,
                                       i2
                                    );
                                    C = SettingFactory.r(L, c<"a">(29159, 703321395313142784L ^ l1), true, null, null, f<"n">(31197, 5795967786686380422L ^ l1), j2, null);
                                    R = SettingFactory.r(L, c<"a">(5901, 2738644990063020779L ^ l1), true, null, null, f<"n">(31257, 5809965488783129157L ^ l1), j2, null);
                                    D = new ArrayList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "I\u00a1<\u00f7\u00e7\u0086{h\u0087|\u0016\u00c1\u00e0\u0095\u0003\u00ec";
                                 k = "I\u00a1<\u00f7\u00e7\u0086{h\u0087|\u0016\u00c1\u00e0\u0095\u0003\u00ec".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = j++;
                           i3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l2 += c0) < k1) {
                     c0 = s1.charAt(l2);
                     continue label54;
                  }

                  s1 = "KB\u00a9\u00b4[\u0006\u00957<e\u00cc7yc\u00b4\u0003r\u00ee`\u0011\u00f5\u00bc\u00a8\u0015\u00ce\u0000\u0098\u00af_\u00e5w\u0003 \\zUS\u00a0\u00cb\u0098o\u008dh\u0003v\u0085<t\u00c9\u0017\u0018]\n\u001a7\u00e1b\u00f9\u00c6\u001c\u0092@\u00fb\u0084\u00a7";
                  k1 = "KB\u00a9\u00b4[\u0006\u00957<e\u00cc7yc\u00b4\u0003r\u00ee`\u0011\u00f5\u00bc\u00a8\u0015\u00ce\u0000\u0098\u00af_\u00e5w\u0003 \\zUS\u00a0\u00cb\u0098o\u008dh\u0003v\u0085<t\u00c9\u0017\u0018]\n\u001a7\u00e1b\u00f9\u00c6\u001c\u0092@\u00fb\u0084\u00a7"
                     .length();
                  c0 = ' ';
                  l2 = -1;
            }

            s2 = s1.substring(++l2, l2 + c0);
            k3 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String c(byte[] var0) {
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

   private static String c(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 26910;
      if (n[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])w.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               w.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_e", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = g[i].getBytes("ISO-8859-1");
         n[i] = c(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return n[i];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = c(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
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
         throw new RuntimeException("su/catlean/_e" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int f(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 29859;
      if (Q[i] == null) {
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
         long j = P[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])S.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               S.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_e", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         Q[i] = k;
      }

      return Q[i];
   }

   private static int f(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = f(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/_e" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
