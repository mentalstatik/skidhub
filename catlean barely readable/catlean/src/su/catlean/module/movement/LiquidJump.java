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
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PreSyncEvent;
import su.catlean.module.Module;

public final class LiquidJump extends Module {
   @NotNull
   public static final LiquidJump c;
   static final KProperty[] w;
   @NotNull
   private static final EnumSetting y;
   @NotNull
   private static final FloatSetting q;
   @NotNull
   private static final FloatSetting B;
   @NotNull
   private static final BoolSetting o;
   private static final long a = xf.a(4521495723620033320L, -6788919149750081616L, MethodHandles.lookup().lookupClass()).a(48929785091042L);
   private static final String[] d;
   private static final String[] e;
   private static final Map g = new HashMap(13);

   private LiquidJump(int var1, int var2, int var3) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long j = i ^ 129112234204657L;
      super(b<"o">(981, 8970324785850290895L ^ i), SubCategories.k(), null, j, 4, null);
   }

   private final ns r(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 17210167433965L;
      return (ns)y.p(this, i, w[0]);
   }

   private final float y(long var1, char var3) {
      long i = (var1 << 16 | (long)var3 << 48 >>> 48) ^ a;
      long j = i ^ 79293385011430L;
      return ((Number)q.p(this, j, w[1])).floatValue();
   }

   private final float J(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 132120566043877L;
      return ((Number)B.p(this, i, w[2])).floatValue();
   }

   private final boolean q(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 118271232100171L;
      return (Boolean)o.p(this, i, w[3]);
   }

   @Flow
   public final void X(@NotNull PreSyncEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/LiquidJump.txt]
   }

   private static final boolean h() {
      long i = a ^ 133239122393208L;
      long j = i ^ 54037438788465L;

      try {
         if (c.r(j) == ns.Timer) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1980631850837219002L, i);
      }

      return false;
   }

   private static final boolean U() {
      long i = a ^ 70546672021457L;
      long j = i ^ 8945771734232L;

      try {
         if (c.r(j) == ns.Motion) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 924829105380524307L, i);
      }

      return false;
   }

   static {
      long l1 = a ^ 48380035395881L;
      long i2 = l1 ^ 97396165492959L;
      long j2 = l1 ^ 49652048869059L;
      long k2 = l1 ^ 48612671257786L;
      long k4 = l1 ^ 10162961239896L;
      int l2 = (int)((l1 ^ 10162961239896L) >>> 32);
      int i3 = (int)((l1 ^ 10162961239896L) << 32 >>> 48);
      int j3 = (int)(k4 << 48 >>> 48);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[13];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/LiquidJump/1.txt>";
      int k1 = 1238 /* encrypted table #0, raw/blobs/LiquidJump/0.txt */;
      char c0 = 16;
      int k3 = -1;

      label55:
      while (true) {
         String s2 = s1.substring(++k3, k3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((k3 += c0) >= k1) {
                     d = astring;
                     e = new String[13];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int j = 0;
                     String s = "\u00b0\t\u00dd\u00e8W\u0004\u0003h\u00af\u00c7\u00d0\u00d3\u0099\u00ac\\z";
                     int k = "\u00b0\t\u00dd\u00e8W\u0004\u0003h\u00af\u00c7\u00d0\u00d3\u0099\u00ac\\z".length();
                     byte b0 = 0;

                     label37:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int l3 = j++;
                        long i4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = i4;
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
                           long j4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[l3] = j4;
                                 if (b0 >= k) {
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          LiquidJump.class, b<"o">(14997, 4210183810721417007L ^ l1), b<"o">(15909, 1264735854787330964L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          LiquidJump.class, b<"o">(8507, 8430079665276492935L ^ l1), b<"o">(12243, 4008378435765768807L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          LiquidJump.class, b<"o">(20830, 8430196588547534048L ^ l1), b<"o">(29763, 440463714938341886L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(LiquidJump.class, b<"o">(19290, 3252575296735278826L ^ l1), b<"o">(790, 7201985791702351535L ^ l1), 0)
                                    };
                                    w = akproperty;
                                    c = new LiquidJump(l2, i3, j3);
                                    y = SettingFactory.P(c, b<"o">(26848, 4039898898713990495L ^ l1), ns.Motion, i2, null, null, (int)along[2], null);
                                    q = SettingFactory.H(
                                       c, b<"o">(20256, 3209043754327372443L ^ l1), 3.0F, RangesKt.rangeTo(1.0F, 5.0F), null, LiquidJump::h, (int)along[3], null, j2
                                    );
                                    B = SettingFactory.H(
                                       c, b<"o">(18053, 5734253635712711485L ^ l1), 1.0F, RangesKt.rangeTo(0.1F, 2.0F), null, LiquidJump::U, (int)along[1], null, j2
                                    );
                                    o = SettingFactory.r(c, b<"o">(27549, 4237845784068249134L ^ l1), false, null, null, (int)along[0], k2, null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = j4;
                                 if (b0 < k) {
                                    continue label37;
                                 }

                                 s = "\u009a\u00cf\u00ecz\u00f1\u00c2Yk\u00d9\u00ecA\u00af\u00d2h.\u000f";
                                 k = "\u009a\u00cf\u00ecz\u00f1\u00c2Yk\u00d9\u00ecA\u00af\u00d2h.\u000f".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l3 = j++;
                           i4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(k3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k3 += c0) < k1) {
                     c0 = s1.charAt(k3);
                     continue label55;
                  }

                  s1 = "K\u009a\u0002!\u00f0\u0099\u00e2\u00b9\u001bTH\u0096m\u0084b\u00fd\u00bf\u00b31\u00f5\u00e4\u00e0\u00b7)\u00bc\u00ef\u00c7\u00f2?p\u00c8} \u001fN\u00da\u000e?\u00f1\u00f1;/LM\u000b\u00dc\u00e02\u001aW@\u0010e\u00fb\u00c2\u00e4(][T\u00eb\u0097|\u0084\u00c2";
                  k1 = "K\u009a\u0002!\u00f0\u0099\u00e2\u00b9\u001bTH\u0096m\u0084b\u00fd\u00bf\u00b31\u00f5\u00e4\u00e0\u00b7)\u00bc\u00ef\u00c7\u00f2?p\u00c8} \u001fN\u00da\u000e?\u00f1\u00f1;/LM\u000b\u00dc\u00e02\u001aW@\u0010e\u00fb\u00c2\u00e4(][T\u00eb\u0097|\u0084\u00c2"
                     .length();
                  c0 = ' ';
                  k3 = -1;
            }

            s2 = s1.substring(++k3, k3 + c0);
            b1 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 12129;
      if (e[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bw", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[i].getBytes("ISO-8859-1");
         e[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[i];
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
         throw new RuntimeException("su/catlean/bw" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
