package su.catlean.model;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.management.ManagementFactory;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public class p6 {
   @NotNull
   private final String[] c;
   @Nullable
   private kh M;
   private boolean p;
   @Nullable
   private dh a;
   private final long r;
   @NotNull
   private final hk u;
   @NotNull
   private hk Y;
   private static int z;
   private static final long b = xf.a(6455743732886753476L, 2316660334512141172L, MethodHandles.lookup().lookupClass()).a(193967341721796L);
   private static final String[] g;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map n;
   private static final long w;

   public p6(long var1) {
      var1 = b ^ var1;
      long ix = var1 ^ 139714953160398L;
      super();
      String[] astring = new String[]{
         a<"c">(27088, 7210528874630933053L ^ var1),
         a<"c">(12158, 2417889940177988751L ^ var1),
         a<"c">(1358, 8948714172908308128L ^ var1),
         a<"c">(17481, 6427413320310409146L ^ var1)
      };
      this.c = astring;
      this.r = Instant.now().getEpochSecond();
      this.u = new hk(null, null, ix, null, b<"n">(29870, 6386598331020249344L ^ var1), null);
      this.Y = this.u;
   }

   public final long r() {
      return this.r;
   }

   @NotNull
   public final hk V() {
      return this.u;
   }

   @NotNull
   public final hk E() {
      return this.Y;
   }

   public final boolean N(char var1, int var2, char var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ b;

      try {
         if (this.M != null) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -4807794105026435047L, ix);
      }

      return false;
   }

   private final int B(long var1) {
      var1 = b ^ var1;
      String s = ManagementFactory.getRuntimeMXBean().getName();
      Intrinsics.checkNotNullExpressionValue(s, a<"c">(26259, 3157322135079481514L ^ var1));
      return Integer.parseInt(StringsKt.substringBefore$default(s, (char)b<"n">(261, 4484435059520563555L ^ var1), null, 2, null));
   }

   protected final void O(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p6.txt]
   }

   protected final void j(short var1, short var2, long var3, int var5) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var5 << 32 >>> 32) ^ b;
      long j3 = ix ^ 18116966685740L;
      int j = (int)((ix ^ 18116966685740L) >>> 32);
      int k = (int)((ix ^ 18116966685740L) << 32 >>> 48);
      int lx = (int)(j3 << 48 >>> 48);
      j3 = ix ^ 76914680091444L;
      int i1 = (int)((ix ^ 76914680091444L) >>> 32);
      int j1 = (int)((ix ^ 76914680091444L) << 32 >>> 48);
      int k1 = (int)(j3 << 48 >>> 48);
      long l1 = ix ^ 106860585977703L;
      long i2 = ix ^ 51625972257378L;
      j3 = ix ^ 58228272684614L;
      int j2 = (int)((ix ^ 58228272684614L) >>> 48);
      int k2 = (int)((ix ^ 58228272684614L) << 16 >>> 48);
      int l2 = (int)(j3 << 32 >>> 32);
      int i3 = xm.a<"m">(634788712100825769L, ix);

      label58: {
         label46:
         try {
            if (i3 == 0 && this.M != null) {
               break label46;
            }
            break label58;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, 604126251697184060L, ix);
         }

         boolean flag = false;
         this.a(i2);
      }

      kh kh;
      try {
         p6 p6 = this;
         if (var5 < 0) {
            this.M = this.H(j, k, (short)lx);
            if (i3 != 0) {
               return;
            }

            p6 = this;
         }

         kh = p6.M;
         if (p6.M == null) {
            return;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 604126251697184060L, ix);
      }

      kh khx = kh;
      boolean flag2 = false;
      char c0 = (char)j2;
      f2 f2 = f2.HANDSHAKE;
      Json json = ic.K();
      d0 d0 = new d0(1, i1, (short)j1, String.valueOf(var3), k1);
      boolean flag1 = false;
      json.getSerializersModule();
      khx.Y(c0, f2, (char)k2, l2, json.encodeToJsonElement(d0.m.w(), d0));
      this.J(l1);
   }

   protected final void T(@NotNull dh var1, long var2) {
      var2 = b ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"c">(9658, 7740092988589948760L ^ var2));
      this.a = var1;
   }

   @Nullable
   public final Unit a(long var1) {
      var1 = b ^ var1;
      int ix = xm.a<"m">(-2293668288617618867L, var1);

      kh kh;
      label32: {
         try {
            if (ix == 0) {
               kh = this.M;
               if (this.M != null) {
                  break label32;
               }
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -2268070934838839848L, var1);
         }

         return null;
      }

      kh khx = kh;
      boolean flag = false;
      khx.S();
      this.M = null;
      this.p = false;
      this.a = null;
      this.Y = this.u;
      return Unit.INSTANCE;
   }

   private final void I(char var1, long var2) {
      long ix = ((long)var1 << 48 | var2 << 16 >>> 16) ^ b;
      long j = ix ^ 46632344164879L;
      long k = ix ^ 117842684032093L;
      long lx = ix ^ 16201987568297L;
      long i2 = ix ^ 104410761855242L;
      int i1 = (int)((ix ^ 104410761855242L) >>> 48);
      int j1 = (int)((ix ^ 104410761855242L) << 16 >>> 48);
      int k1 = (int)(i2 << 32 >>> 32);
      int l1 = xm.a<"m">(6314067808318635018L, ix);

      label53: {
         kh khx;
         label42:
         try {
            if (l1 != 0) {
               khx = this.M;
               if (this.M != null) {
                  break label42;
               }
            }
            break label53;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, 6281997714594677360L, ix);
         }

         kh khx = khx;
         boolean flag = false;

         label30:
         try {
            if (l1 != 0) {
               dh = this.a;
               if (this.a != null) {
                  break label30;
               }
            }
            break label53;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 6281997714594677360L, ix);
         }

         dh dhx = dh;
         boolean flag1 = false;
         char c0 = (char)i1;
         f2 f2 = f2.FRAME;
         Json json = ic.K();
         dg dg = new dg(md.SET_ACTIVITY, lx, new zq(this.B(j), dhx, k));
         boolean flag2 = false;
         json.getSerializersModule();
         khx.Y(c0, f2, (char)j1, k1, json.encodeToJsonElement(dg.I.x(), dg));
      }

      this.a = null;
   }

   @Nullable
   public final Unit a(long param1, @NotNull tc param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p6.txt]
   }

   private final kh H(int param1, int param2, short param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/p6.txt]
   }

   private final void J(long var1) {
      var1 = b ^ var1;
      ThreadsKt.thread$default(true, true, null, a<"c">(22585, 6661315913346092074L ^ var1), 0, p6::G, b<"n">(11413, 2716026501554538192L ^ var1), null);
   }

   private static final Unit G(p6 var0) {
      long ix = b ^ 77559145854861L;
      long j = ix ^ 47109530670470L;
      long k1 = ix ^ 68376806869903L;
      int k = (int)((ix ^ 68376806869903L) >>> 48);
      int lx = (int)((ix ^ 68376806869903L) << 16 >>> 32);
      int i1 = (int)(k1 << 48 >>> 48);
      int j1 = xm.a<"m">(5540361060791537285L, ix);

      Unit unit;
      while (true) {
         if (var0.N((char)k, lx, (char)i1)) {
            p6 p6 = var0;

            try {
               boolean flag = false;
               p6.O(j);
               unit = Unit.INSTANCE;
               if (j1 != 0) {
                  break;
               }

               Object object1 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable throwable) {
               Object object = Result.constructor-impl(ResultKt.createFailure(throwable));
            }

            Thread.sleep(w);
            if (j1 == 0) {
               continue;
            }
         }

         unit = Unit.INSTANCE;
         break;
      }

      return unit;
   }

   public static void j(int var0) {
      z = var0;
   }

   public static int P() {
      return z;
   }

   public static int T() {
      int ix = P();

      try {
         return ix == 0 ? 113 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long j2 = b ^ 11538795995471L;
      xm.a<"m">(109, 1922199728958758660L, j2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k1 = 1; k1 < 8; k1++) {
         abyte4[k1] = (byte)(j2 << k1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[20];
      int l1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/p6/1.txt>";
      int i2 = 2105 /* encrypted table #0, raw/blobs/p6/0.txt */;
      char c0 = ' ';
      int k2 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int k3 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte3).intern();
            switch (k3) {
               case 0:
                  astring[l1++] = s3;
                  if ((k2 += c0) >= i2) {
                     g = astring;
                     h = new String[20];
                     n = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int k = 1; k < 8; k++) {
                        abyte4[k] = (byte)(j2 << k * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int lx = 0;
                     String s = "h2=\b\t\u008dT}\u0014\u00d7V\u00d64\u009e\u009buP\u00a9qB\bk\u00f2\u0006";
                     int i1 = "h2=\b\t\u008dT}\u0014\u00d7V\u00d64\u009e\u009buP\u00a9qB\bk\u00f2\u0006".length();
                     byte b0 = 0;

                     label46:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = lx++;
                        long l2 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long j1 = l2;
                           byte[] abyte2 = cipher1.doFinal(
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
                           long j3 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along1[k3] = j3;
                                 if (b0 >= i1) {
                                    l = along;
                                    m = new Integer[5];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte4[ix] = (byte)(j2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long j = 2700706240698689994L;
                                    byte[] abyte = cipher.doFinal(
                                       new byte[]{
                                          (byte)(j >>> 56),
                                          (byte)(j >>> 48),
                                          (byte)(j >>> 40),
                                          (byte)(j >>> 32),
                                          (byte)(j >>> 24),
                                          (byte)(j >>> 16),
                                          (byte)(j >>> 8),
                                          (byte)j
                                       }
                                    );
                                    long i3 = (abyte[0] & 255L) << 56
                                       | (abyte[1] & 255L) << 48
                                       | (abyte[2] & 255L) << 40
                                       | (abyte[3] & 255L) << 32
                                       | (abyte[4] & 255L) << 24
                                       | (abyte[5] & 255L) << 16
                                       | (abyte[6] & 255L) << 8
                                       | abyte[7] & 255L;
                                    byte b2 = -1;
                                    w = i3;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < i1) {
                                    continue label46;
                                 }

                                 s = "\r\u0004.$\u0012\u001d2\u00aaD\u00f5\u000bRG\u00d8\u0099\u00c5";
                                 i1 = "\r\u0004.$\u0012\u001d2\u00aaD\u00f5\u000bRG\u00d8\u0099\u00c5".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte1 = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = lx++;
                           l2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           b3 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[l1++] = s3;
                  if ((k2 += c0) < i2) {
                     c0 = s1.charAt(k2);
                     continue label64;
                  }

                  s1 = "\u00ec\u00056;F\u009a\u0005\u00b5\u00ed\u000eD1\u00c6\u00cb\u00c6\u00c9\u0087q\u00ec\u00f5\u00b5\u0095\u00af\u0001\u00a4\u00d9e\u00c0\\?\u00bc\u0096 \u00d8?HM\u00c9)\u00cc\u0083\u0013\u00d7%.\u00edH3\u00a0\u0014\u00c1\u00f4S\f\u0011\u000b\u00f3X\u0086C\u00b1\u0082\u00bc\u00a7\u000b";
                  i2 = "\u00ec\u00056;F\u009a\u0005\u00b5\u00ed\u000eD1\u00c6\u00cb\u00c6\u00c9\u0087q\u00ec\u00f5\u00b5\u0095\u00af\u0001\u00a4\u00d9e\u00c0\\?\u00bc\u0096 \u00d8?HM\u00c9)\u00cc\u0083\u0013\u00d7%.\u00edH3\u00a0\u0014\u00c1\u00f4S\f\u0011\u000b\u00f3X\u0086C\u00b1\u0082\u00bc\u00a7\u000b"
                     .length();
                  c0 = ' ';
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            k3 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[ix++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 24784;
      if (h[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])i.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/p6", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = g[ix].getBytes("ISO-8859-1");
         h[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return h[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(ix, j);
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
         throw new RuntimeException("su/catlean/p6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 7808;
      if (m[ix] == null) {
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
         long j = l[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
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
            throw new RuntimeException("su/catlean/p6", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         m[ix] = k;
      }

      return m[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(ix, j);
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
         throw new RuntimeException("su/catlean/p6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
