package su.catlean.model;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class ky extends kh {
   private final Selector I;
   private final SocketChannel W;
   @Nullable
   private f2 e;
   @Nullable
   private Integer L;
   @Nullable
   private ByteBuffer J;
   private final ByteBuffer V;
   private static final long b = xf.a(7072078129445797200L, -8945154213495474740L, MethodHandles.lookup().lookupClass()).a(200546791572216L);
   private static final String[] d;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final long k;

   public ky(int var1, int var2, short var3, @NotNull String var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      Module[] a_71 = xm.a<"m">(-2234401502405359586L, ix);
      Intrinsics.checkNotNullParameter(var4, b<"t">(544, 2275449465124643717L ^ ix));
      Module[] a_7 = a_71;
      super();
      this.I = Selector.open();
      this.W = SocketChannel.open(UnixDomainSocketAddress.of(var4));
      this.V = ByteBuffer.allocate(4);
      this.W.configureBlocking(false);
      this.W.register(this.I, 1);
      ThreadsKt.thread$default(true, false, null, b<"t">(17803, 3567673831911072813L ^ ix), 0, ky::Q, (int)k, null);
      if (a_7 != null) {
         int j = xm.a<"m">(-2302786597982527680L, ix);
         xm.a<"m">(++j, -2304331098750228207L, ix);
      }
   }

   private final void P(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ky.txt]
   }

   @Override
   protected void n(int var1, char var2, @NotNull ByteBuffer var3, short var4) {
      long ix = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48;
      Intrinsics.checkNotNullParameter(var3, b<"t">(27, 8611665964083977241L ^ ix));
      ky kyx = this;

      try {
         ky kyx = kyx;
         boolean flag = false;
         kyx = (ky)Result.constructor-impl(kyx.W.write(var3));
      } catch (Throwable throwable) {
         Object object = Result.constructor-impl(ResultKt.createFailure(throwable));
      }
   }

   @Override
   public void S() {
      ky kyx = this;

      try {
         ky kyx = kyx;
         boolean flag = false;
         kyx.W.close();
         kyx.I.close();
         kyx = (ky)Result.constructor-impl(Unit.INSTANCE);
      } catch (Throwable throwable) {
         Object object = Result.constructor-impl(ResultKt.createFailure(throwable));
      }
   }

   private final tc Q(long param1, ReadableByteChannel param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ky.txt]
   }

   private final boolean X(long param1, ReadableByteChannel param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ky.txt]
   }

   private static final Unit Q(ky var0) {
      long ix = b ^ 131204427981567L;
      long j = ix ^ 7300181720611L;
      var0.P(j);
      return Unit.INSTANCE;
   }

   private static final boolean Z(ky var0, SelectionKey var1) {
      long ix = b ^ 72529228549902L;
      long j = ix ^ 108850278034307L;
      long kx = ix ^ 65487376223229L;
      Module[] a_7 = xm.a<"m">(-3562389461638732180L, ix);

      label51: {
         try {
            boolean flag1 = var1.isReadable();
            if (a_7 != null) {
               return flag1;
            }

            if (flag1) {
               break label51;
            }
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, -3476945130005228917L, ix);
         }

         return false;
      }

      SocketChannel socketchannel = var0.W;
      Intrinsics.checkNotNullExpressionValue(var0.W, b<"t">(12272, 5871821380600881189L ^ ix));
      tc tcxx = var0.Q(j, socketchannel);

      tc tcx;
      label30: {
         try {
            tcx = tcxx;
            if (a_7 != null) {
               break label30;
            }

            if (tcxx == null) {
               return false;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -3476945130005228917L, ix);
         }

         tcx = tcxx;
      }

      tc tcxx = tcx;
      boolean flag = false;
      p1.o.a(kx, tcxx);
      return true;
   }

   private static final boolean O(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long kx = b ^ 38703355172018L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(kx >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(kx << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int i1 = 0;
      String s = "BB\u00af\u0017F\u00e9\u0080\u00fbj\u001c\u009d\r\u00af\u0019I7 N\u00d8\u0090H'\u00d0\u00aa\u0003\u00a9{\u00e1_\u00cb\u0094]\u00ada\u00e2\u00b4(`%\u00e7X\u00d0\u0000\u00e3\u00ad;\u0010\u00c8\u0082\u0010\u00e3\u0092\u00a9\u0019S\u00a1\u00bf\u0085\\\u00fcZ=\u00fe\u00b9\u0006\r";
      int j1 = "BB\u00af\u0017F\u00e9\u0080\u00fbj\u001c\u009d\r\u00af\u0019I7 N\u00d8\u0090H'\u00d0\u00aa\u0003\u00a9{\u00e1_\u00cb\u0094]\u00ada\u00e2\u00b4(`%\u00e7X\u00d0\u0000\u00e3\u00ad;\u0010\u00c8\u0082\u0010\u00e3\u0092\u00a9\u0019S\u00a1\u00bf\u0085\\\u00fcZ=\u00fe\u00b9\u0006\r"
         .length();
      char c0 = 16;
      int k1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[i1++] = s2;
                  if ((k1 += c0) >= j1) {
                     d = astring;
                     h = new String[5];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(kx >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte2[ix] = (byte)(kx << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = -3252093270671765064L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long l1 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     k = l1;
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[i1++] = s2;
                  if ((k1 += c0) < j1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "\u00c5\r\u0088\u00b7\u0092\u0005Nq\u00b6\u00bb\u00fe\u0016.f\u00f06\u00d1\u00bdfG\u00ed\u00e3\u00acjt\u001d\u00db\u00a6\u0081\u00ca\u00eb\u0092\u008b\u00e9\u0089;\u009c\u000e\u00be_::$1\u00b6x\u007f?N[\u00063\u0080\u0092l\u001a\u0010a\u00b9\"\u00d3\u00df\u000e|F\u00e8\u00e5k\u0001\u00a9\r\u009e\u0087";
                  j1 = "\u00c5\r\u0088\u00b7\u0092\u0005Nq\u00b6\u00bb\u00fe\u0016.f\u00f06\u00d1\u00bdfG\u00ed\u00e3\u00acjt\u001d\u00db\u00a6\u0081\u00ca\u00eb\u0092\u008b\u00e9\u0089;\u009c\u000e\u00be_::$1\u00b6x\u007f?N[\u00063\u0080\u0092l\u001a\u0010a\u00b9\"\u00d3\u00df\u000e|F\u00e8\u00e5k\u0001\u00a9\r\u009e\u0087"
                     .length();
                  c0 = '8';
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 159;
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
            throw new RuntimeException("su/catlean/ky", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[ix].getBytes("ISO-8859-1");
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
         throw new RuntimeException("su/catlean/ky" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
