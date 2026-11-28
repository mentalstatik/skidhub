package su.catlean.model;

import java.io.RandomAccessFile;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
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
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import su.catlean.module.Module;

public final class ke extends kh {
   @NotNull
   private final RandomAccessFile Y;
   private static Module[] d;
   private static final long b = xf.a(-2717352905737824669L, -1496254567055379525L, MethodHandles.lookup().lookupClass()).a(239898025397304L);
   private static final String[] e;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final long k;
   private static final long l;

   public ke(long var1, @NotNull String var3) {
      var1 = b ^ var1;
      xm.a<"m">(7123456192832932408L, var1);
      Intrinsics.checkNotNullParameter(var3, b<"m">(940, 7104600410878445207L ^ var1));
      super();
      this.Y = new RandomAccessFile(var3, b<"m">(1041, 4699151441302520109L ^ var1));
      ThreadsKt.thread$default(true, false, null, b<"m">(24032, 2083157918897559774L ^ var1), 0, ke::K, (int)k, null);

      try {
         if (xm.a<"m">(7122265801781138636L, var1) == 0) {
            xm.a<"m">(new Module[2], 7104163425815714990L, var1);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7118224195482698763L, var1);
      }
   }

   @Override
   protected void n(int var1, char var2, @NotNull ByteBuffer var3, short var4) {
      long ix = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48;
      long j = ix ^ 95073242040284L;
      Intrinsics.checkNotNullParameter(var3, b<"m">(23392, 665571201847665114L ^ ix));
      ke ke = this;

      Object object;
      try {
         object = ke;
         boolean flag = false;
         ((ke)object).Y.write(var3.array());
         object = Result.constructor-impl(Unit.INSTANCE);
      } catch (Throwable throwable) {
         object = Result.constructor-impl(ResultKt.createFailure(throwable));
      }

      if (Result.exceptionOrNull-impl(object) != null) {
         boolean flag1 = false;
         p1.o.a(j);
      }
   }

   private final void N(short var1, long var2) {
      long ix = ((long)var1 << 48 | var2 << 16 >>> 16) ^ b;
      long j = ix ^ 11427106974071L;
      long kx = ix ^ 112944102424553L;
      long lx = ix ^ 133557705643447L;
      ByteBuffer bytebuffer = ByteBuffer.allocate(4);

      while (true) {
         Intrinsics.checkNotNull(bytebuffer);
         this.Q(bytebuffer, kx);
         f2 f2 = (f2)f2.g().get(Integer.reverseBytes(bytebuffer.getInt(0)));
         this.Q(bytebuffer, kx);
         int i1 = Integer.reverseBytes(bytebuffer.getInt(0));
         ByteBuffer bytebuffer1 = ByteBuffer.allocate(i1);
         Intrinsics.checkNotNull(bytebuffer1);
         this.Q(bytebuffer1, kx);
         String s1 = Charset.defaultCharset().decode(bytebuffer1.rewind()).toString();
         Intrinsics.checkNotNullExpressionValue(s1, b<"m">(9722, 3831448318505947865L ^ ix));
         String s = s1;
         p1 p1 = p1.o;
         Json json = ic.K();
         boolean flag = false;
         json.getSerializersModule();
         p1.a(lx, new tc(j, f2, json.decodeFromString(gj.m.b(), s)));
      }
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/ke.txt]
   private final void Q(ByteBuffer var1, long var2) {
      var2 = b ^ var2;
      Module[] a_71 = xm.a<"m">(-6763570002231244095L, var2);
      var1.rewind();
      Module[] a_7 = a_71;

      label41:
      while (this.Y.length() < var1.remaining()) {
         try {
            Thread.onSpinWait();
            Thread.sleep(l);
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -6759794800896015118L, var2);
         }

         do {
            try {
               a_71 = a_7;
               if (var2 >= 0L) {
                  if (a_7 != null) {
                     return;
                  }

                  a_71 = a_7;
               }

               if (a_71 == null) {
                  continue label41;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -6759794800896015118L, var2);
            }
         } while (var2 <= 0L);
         break;
      }

      while (var1.hasRemaining()) {
         this.Y.getChannel().read(var1);
         if (a_7 != null) {
            return;
         }
      }
   }

   @Override
   public void S() {
      ke kex = this;

      try {
         ke kex = kex;
         boolean flag = false;
         kex.Y.close();
         kex = (ke)Result.constructor-impl(Unit.INSTANCE);
      } catch (Throwable throwable) {
         Object object = Result.constructor-impl(ResultKt.createFailure(throwable));
      }
   }

   private static final Unit K(ke var0) {
      long ix = b ^ 53358295480575L;
      int j = (int)((ix ^ 47483779656189L) >>> 48);
      long kx = (ix ^ 47483779656189L) << 16 >>> 16;
      var0.N((short)j, kx);
      return Unit.INSTANCE;
   }

   public static void A(Module[] var0) {
      d = var0;
   }

   public static Module[] m() {
      return d;
   }

   static {
      long l1 = b ^ 66058352875864L;
      xm.a<"m">(null, -7647905207466808348L, l1);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j1 = 0;
      String s = ",\u0089\u00fc\u00c1?Y\u00f8l\u00bc\u00ed\u00bd\u00dc\u00e4Y\u009d\u00038J\u009bq\u00fc\u0080\u0080\u00c2,Ri\u00f9\u00a420_\n\u00e2v\u00aaB\u0097\u00db,\u00ca\u00f2/\u00c1\u00a6=\u00e0\u00a0\u009c\u0093\u0007\u00b3#H\u00dbX\u00fc\u0086\u00aaAN\u00b0\u00e74\u00c6\u00c4e^\u00f6\u00d4\u001f\u00127\u0018\u00db\u0001k\u00fd6Va\u00f4\u00d8X\u00e0\u00bbz<\u00b06G\u00b8c\u0002F\u00b8E\u00ae";
      int k1 = ",\u0089\u00fc\u00c1?Y\u00f8l\u00bc\u00ed\u00bd\u00dc\u00e4Y\u009d\u00038J\u009bq\u00fc\u0080\u0080\u00c2,Ri\u00f9\u00a420_\n\u00e2v\u00aaB\u0097\u00db,\u00ca\u00f2/\u00c1\u00a6=\u00e0\u00a0\u009c\u0093\u0007\u00b3#H\u00dbX\u00fc\u0086\u00aaAN\u00b0\u00e74\u00c6\u00c4e^\u00f6\u00d4\u001f\u00127\u0018\u00db\u0001k\u00fd6Va\u00f4\u00d8X\u00e0\u00bbz<\u00b06G\u00b8c\u0002F\u00b8E\u00ae"
         .length();
      char c0 = 16;
      int i2 = -1;

      label49:
      while (true) {
         String s1 = s.substring(++i2, i2 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte2 = cipher2.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte2).intern();
            switch (b0) {
               case 0:
                  astring[j1++] = s2;
                  if ((i2 += c0) >= k1) {
                     e = astring;
                     h = new String[5];
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int kx = 1; kx < 8; kx++) {
                        abyte3[kx] = (byte)(l1 << kx * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long lx = 5743512257450745588L;
                     byte[] abyte1 = cipher1.doFinal(
                        new byte[]{
                           (byte)(lx >>> 56),
                           (byte)(lx >>> 48),
                           (byte)(lx >>> 40),
                           (byte)(lx >>> 32),
                           (byte)(lx >>> 24),
                           (byte)(lx >>> 16),
                           (byte)(lx >>> 8),
                           (byte)lx
                        }
                     );
                     long j2 = (abyte1[0] & 255L) << 56
                        | (abyte1[1] & 255L) << 48
                        | (abyte1[2] & 255L) << 40
                        | (abyte1[3] & 255L) << 32
                        | (abyte1[4] & 255L) << 24
                        | (abyte1[5] & 255L) << 16
                        | (abyte1[6] & 255L) << 8
                        | abyte1[7] & 255L;
                     b0 = -1;
                     k = j2;
                     Cipher cipher;
                     cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long j = 4685216676562262013L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long k2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     l = k2;
                     return;
                  }

                  c0 = s.charAt(i2);
                  break;
               default:
                  astring[j1++] = s2;
                  if ((i2 += c0) < k1) {
                     c0 = s.charAt(i2);
                     continue label49;
                  }

                  s = "_\u00ae\u00efQYe(\u0002@\u00a9Z\u00b9p\u00fb\u00d7\u009c\u0010mI)#\u00df\u00b8\u00c9\u009b2s\u0013\u0006\u009b\u0018\u0010J";
                  k1 = "_\u00ae\u00efQYe(\u0002@\u00a9Z\u00b9p\u00fb\u00d7\u009c\u0010mI)#\u00df\u00b8\u00c9\u009b2s\u0013\u0006\u009b\u0018\u0010J".length();
                  c0 = 16;
                  i2 = -1;
            }

            s1 = s.substring(++i2, i2 + c0);
            b0 = 0;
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

      for (int kx = 0; kx < j; kx++) {
         int lx;
         if ((lx = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 26147;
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
            throw new RuntimeException("su/catlean/ke", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = e[ix].getBytes("ISO-8859-1");
         h[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/ke" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
