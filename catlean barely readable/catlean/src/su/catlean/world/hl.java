package su.catlean.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.types.op;

public final class hl implements op {
   @NotNull
   public static final hl i;
   @NotNull
   private static final ConcurrentHashMap k;
   private static final long a = xf.a(5032795201066449400L, -4251495008607911365L, MethodHandles.lookup().lookupClass()).a(18794097780421L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private hl() {
   }

   public final boolean w(@NotNull BlockPos var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"s">(7851, 4013169407998996244L ^ var2));
      return k.containsKey(var1);
   }

   public final void k(@NotNull BlockPos var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"s">(26305, 1205434064428838028L ^ var2));
      k.put(var1, lz.S());
   }

   public final void M(long var1, @NotNull BlockPos var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"s">(16201, 1222178361800489842L ^ var1));
      k.remove(var3);
   }

   @Flow(
      priority = 10
   )
   private final void A(PlayerUpdateEvent var1) {
      long ix = a ^ 50589574278356L;
      long j = ix ^ 63697106821884L;
      boolean flag1 = xm.a<"m">(-620622631824382536L, ix);
      Iterator iterator = k.entrySet().iterator();
      boolean flag = flag1;

      while (iterator.hasNext()) {
         Object object = iterator.next();
         Intrinsics.checkNotNullExpressionValue(object, a<"s">(9711, 7937980609182433381L ^ ix));
         Object object1 = ((Entry)object).getValue();
         Intrinsics.checkNotNullExpressionValue(object1, a<"s">(11039, 6276770316587994775L ^ ix));
         Long olong = (Long)object1;

         label25: {
            try {
               if (flag) {
                  break label25;
               }

               if (lz.S() - olong <= ws.w(ws.K, null, 1, j, null) * 3) {
                  continue;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -662226742208661613L, ix);
            }

            iterator.remove();
         }

         if (flag) {
            break;
         }
      }
   }

   static {
      long ix = a ^ 16388236003007L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(ix >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(ix << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int kx = 0;
      String s = "\u00e2V2Ra\u00f8\u00a8\u0005\u0004\u0090\u00b1z\u00a8$\u0085\u00af\u0018l\u00e9\u00fbx\u00c3\u00b6.\u00ebh\u00abop,\u0093\nFj\u00a0;I-\u0083\u00fe\u00cd\u0010\u00cb\u0000yU)re\u00f7\f\u00f3\u00aen\u001d\u00cfi\u00d1";
      int l = "\u00e2V2Ra\u00f8\u00a8\u0005\u0004\u0090\u00b1z\u00a8$\u0085\u00af\u0018l\u00e9\u00fbx\u00c3\u00b6.\u00ebh\u00abop,\u0093\nFj\u00a0;I-\u0083\u00fe\u00cd\u0010\u00cb\u0000yU)re\u00f7\f\u00f3\u00aen\u001d\u00cfi\u00d1"
         .length();
      char c0 = 16;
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
                  astring[kx++] = s2;
                  if ((i1 += c0) >= l) {
                     b = astring;
                     c = new String[5];
                     i = new hl();
                     k = new ConcurrentHashMap();
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[kx++] = s2;
                  if ((i1 += c0) < l) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "\u00aa\u00ae\u00dc\u0090\u00c5jX\u008b9[\u000e\u0000\u00847\u00a8\u0092\u00b5\u0001\u0012\u00ba#\u0011\u0002\u00d5\u0098^\u00b8+\rINF\u0010\u00d6\u0083\u00c6\u0002\u0011\u009d\u00dbo\u00a8Z\u00de\u00f8\u0018\u00b7k\u0017";
                  l = "\u00aa\u00ae\u00dc\u0090\u00c5jX\u008b9[\u000e\u0000\u00847\u00a8\u0092\u00b5\u0001\u0012\u00ba#\u0011\u0002\u00d5\u0098^\u00b8+\rINF\u0010\u00d6\u0083\u00c6\u0002\u0011\u009d\u00dbo\u00a8Z\u00de\u00f8\u0018\u00b7k\u0017"
                     .length();
                  c0 = ' ';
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

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 21018;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/hl", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
         c[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[ix];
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
         throw new RuntimeException("su/catlean/hl" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
