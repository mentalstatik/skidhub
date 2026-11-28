package su.catlean.model;

import com.google.common.collect.Lists;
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
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.PostTickEvent;
import su.catlean.event.events.client.TickEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.types.op;
import su.catlean.net.d;

public final class tf implements op {
   @NotNull
   public static final tf a;
   @NotNull
   private static AtomicBoolean k;
   @NotNull
   private static ExecutorService v;
   @NotNull
   private static List o;
   private static boolean j;
   private static final long b = xf.a(-5827111963807075662L, -5232006520781857892L, MethodHandles.lookup().lookupClass()).a(154510608159279L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private tf() {
   }

   @NotNull
   public final AtomicBoolean Y() {
      return k;
   }

   public final void d(long var1, @NotNull AtomicBoolean var3) {
      var1 = b ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"k">(2271, 3701095136305651087L ^ var1));
      k = var3;
   }

   @NotNull
   public final ExecutorService r() {
      return v;
   }

   public final void f(@NotNull ExecutorService var1, long var2) {
      var2 = b ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"k">(2271, 3701021562361124828L ^ var2));
      v = var1;
   }

   @NotNull
   public final List e() {
      return o;
   }

   public final void Z(short var1, long var2, @NotNull List var4) {
      long i = ((long)var1 << 48 | var2 << 16 >>> 16) ^ b;
      Intrinsics.checkNotNullParameter(var4, a<"k">(26058, 301617872413316974L ^ i));
      o = var4;
   }

   @Flow(
      priority = 20
   )
   private final void e(TickEvent var1) {
      k.set(true);
   }

   @Flow(
      priority = -20
   )
   private final void Z(PostTickEvent var1) {
      k.set(false);
   }

   public final boolean d(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/tf.txt]
   }

   @Flow(
      priority = 20
   )
   public final void J(@NotNull PlayerUpdateEvent var1) {
      long i = b ^ 84223251039279L;
      long jx = i ^ 30172811998069L;
      Intrinsics.checkNotNullParameter(var1, "e");
      ArrayList arraylist = Lists.newArrayList(lz.M(jx).players());
      Intrinsics.checkNotNullExpressionValue(arraylist, a<"k">(1685, 2275372121076880584L ^ i));
      o = arraylist;
   }

   public final void D(int var1, @NotNull Function0 var2, long var3) {
      var3 = b ^ var3;
      Intrinsics.checkNotNullParameter(var2, a<"k">(10868, 2246625435298714198L ^ var3));
      boolean flag = false;
      this.r().execute(new tg(var1, var2));
   }

   public static void n(long var0, tf var2, int var3, Function0 var4, int var5, Object var6) {
      var0 = b ^ var0;
      byte b0 = xm.a<"m">(7895679497511550870L, var0);

      label31: {
         label30: {
            try {
               int kx = var5 & 1;
               if (b0 == 0) {
                  break label31;
               }

               if (kx == 0) {
                  break label30;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 7909178263816944408L, var0);
            }

            var3 = 0;
         }

         Intrinsics.checkNotNullParameter(var4, a<"k">(29967, 8756262037797268352L ^ var0));
         boolean flag = false;
      }

      var2.r().execute(new tg(var3, var4));
      int jx = b0;
      if (var0 > 0L) {
         if (b0 != 0) {
            return;
         }

         jx = xm.a<"m">(7921423619753251492L, var0);
      }

      int i = jx;
      xm.a<"m">(++i, 7917618455403816181L, var0);
   }

   static {
      long l = b ^ 137756747222037L;
      xm.a<"m">(false, 2978527441987775405L, l);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int jx = 0;
      String s = "<encrypted string table #1 — raw/blobs/tf/1.txt>";
      int kx = 611 /* encrypted table #0, raw/blobs/tf/0.txt */;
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
                  astring[jx++] = s2;
                  if ((i1 += c0) >= kx) {
                     c = astring;
                     d = new String[6];
                     a = new tf();
                     k = new AtomicBoolean(false);
                     ExecutorService executorservice = Executors.newVirtualThreadPerTaskExecutor();
                     Intrinsics.checkNotNullExpressionValue(executorservice, a<"k">(17949, 8388377882000563321L ^ l));
                     v = executorservice;
                     o = CollectionsKt.emptyList();
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[jx++] = s2;
                  if ((i1 += c0) < kx) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "n\u00a7\u00d1\u00bb1\"Kz\u00cdg6'\u009c\u0018\u00ff\u009aC\u00e9\u00b5\u00d8DD\u00eb@\u0010\u00ef\u00df\u00ebkK\u00e7(D\u00df&\u008fd\u00c7\u00f7\u00a2F";
                  kx = "n\u00a7\u00d1\u00bb1\"Kz\u00cdg6'\u009c\u0018\u00ff\u009aC\u00e9\u00b5\u00d8DD\u00eb@\u0010\u00ef\u00df\u00ebkK\u00e7(D\u00df&\u008fd\u00c7\u00f7\u00a2F"
                     .length();
                  c0 = 24;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   public static void W(boolean var0) {
      j = var0;
   }

   public static boolean W() {
      return j;
   }

   public static boolean G() {
      boolean flag = W();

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
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int kx = 0; kx < jx; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < jx - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 29269;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/tf", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
         d[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = a(i, jx);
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
         throw new RuntimeException("su/catlean/tf" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
