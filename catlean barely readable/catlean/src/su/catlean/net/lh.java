package su.catlean.net;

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
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.multiplayer.prediction.BlockStatePredictionHandler;
import net.minecraft.client.multiplayer.prediction.PredictiveAction;
import net.minecraft.network.protocol.Packet;
import org.jetbrains.annotations.NotNull;

public final class lh {
   private static boolean L;
   private static final long a = xf.a(-1502359559432018409L, -2910548899877162265L, MethodHandles.lookup().lookupClass()).a(261503222231447L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public static final void r(int var0, @NotNull Packet var1, int var2, int var3) {
      long i = ((long)var0 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long j = i ^ 7157595414301L;
      Intrinsics.checkNotNullParameter(var1, a<"x">(12849, 1934164007769857144L ^ i));
      lz.x(j).send(var1);
   }

   public static final void M(@NotNull Packet[] param0, long param1, byte param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/lh.txt]
   }

   public static final void a(long var0, @NotNull PredictiveAction var2) {
      var0 = a ^ var0;
      long i = var0 ^ 189176639248L;
      long k1 = var0 ^ 4665060881884L;
      int j = (int)((var0 ^ 4665060881884L) >>> 32);
      int k = (int)((var0 ^ 4665060881884L) << 32 >>> 48);
      int l = (int)(k1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var2, a<"x">(28801, 1630611947662988855L ^ var0));
      int j1 = xm.a<"m">(-170503647098214102L, var0);
      var autocloseable = (AutoCloseable & BlockStatePredictionHandler)lz.M(i).getBlockStatePredictionHandler().startPredicting();
      byte b0 = (byte)j1;
      Throwable throwable = null;

      try {
         BlockStatePredictionHandler blockstatepredictionhandler = (BlockStatePredictionHandler)autocloseable;
         boolean flag = false;
         Packet packet1 = var2.predict(blockstatepredictionhandler.currentSequence());
         Intrinsics.checkNotNullExpressionValue(packet1, a<"x">(10004, 740643908160881056L ^ var0));
         Packet packet = packet1;
         r(j, packet, k, l);
         Unit unit = Unit.INSTANCE;
      } catch (Throwable throwable1) {
         throwable = throwable1;
         throw throwable1;
      } finally {
         AutoCloseableKt.closeFinally(autocloseable, throwable);
      }

      j1 = b0;
      if (var0 >= 0L) {
         if (b0 != 0) {
            return;
         }

         j1 = xm.a<"m">(-190089224305147370L, var0);
      }

      int i1 = j1;
      xm.a<"m">(++i1, -192759770069175225L, var0);
   }

   public static final void h(@NotNull String var0, int var1, int var2, byte var3) {
      long i = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ a;
      long j = i ^ 106779329777882L;
      Intrinsics.checkNotNullParameter(var0, a<"x">(12067, 7911014073309335215L ^ i));
      lz.x(j).sendCommand(var0);
   }

   public static void H(boolean var0) {
      L = var0;
   }

   public static boolean W() {
      return L;
   }

   public static boolean B() {
      boolean flag = W();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long l = a ^ 60238361180895L;
      xm.a<"m">(true, -8777588144583414063L, l);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j = 0;
      String s = "\u0010\u0095\u00b7\u00ed\u0014\u008f^\u00cf-\u0085\u00f1\u00c0\u0001\u008ddf\u008b\u00fc\u0003\u00f5\u00b4!>\u00db\u0010P\u0087\u0017\nE\u00c9\u0007\fR\u009co\u00dfNn\u008cz\u0018\u00a4\u00b7\u00fcX\u0017\u00d4\u00d3\u00de\u00f3`\u00a0\b\u00f5\u00ad\u0095x\u00b6\u00af\u0006\u00a65\u0002\u00c4\u00b0";
      int k = "\u0010\u0095\u00b7\u00ed\u0014\u008f^\u00cf-\u0085\u00f1\u00c0\u0001\u008ddf\u008b\u00fc\u0003\u00f5\u00b4!>\u00db\u0010P\u0087\u0017\nE\u00c9\u0007\fR\u009co\u00dfNn\u008cz\u0018\u00a4\u00b7\u00fcX\u0017\u00d4\u00d3\u00de\u00f3`\u00a0\b\u00f5\u00ad\u0095x\u00b6\u00af\u0006\u00a65\u0002\u00c4\u00b0"
         .length();
      char c0 = 24;
      int i1 = -1;

      label27:
      while (true) {
         String s1 = s.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((i1 += c0) >= k) {
                     b = astring;
                     c = new String[5];
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "h\u0086=@;3\u00a8[H\u00ac<\u00e3\u00ad\u00d5\u0099w\u0010!^9\u00f70A<P\u00c7\u00dd\u00ed\u0017\u00f9\"5p";
                  k = "h\u0086=@;3\u00a8[H\u00ac<\u00e3\u00ad\u00d5\u0099w\u0010!^9\u00f70A<P\u00c7\u00dd\u00ed\u0017\u00f9\"5p".length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 23258;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/lh", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         c[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(i, j);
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
         throw new RuntimeException("su/catlean/lh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
