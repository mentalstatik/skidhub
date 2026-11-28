package su.catlean.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;

public final class hi {
   @NotNull
   public static final hi k;
   @NotNull
   private static final Map u;
   private static String P;
   private static final long a = xf.a(5628494280467823418L, 4349911964511017508L, MethodHandles.lookup().lookupClass()).a(34380796424662L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   private hi() {
   }

   @NotNull
   public final Map B() {
      return u;
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/hi.txt]
   public final void z(long var1, int var3) {
      var1 = a ^ var1;
      long i = var1 ^ 26334340950942L;
      long j = var1 ^ 138602613478162L;
      String s1 = xm.a<"m">(4160622179907659481L, var1);
      List list2 = lz.M(i).players();
      Intrinsics.checkNotNullExpressionValue(list2, a<"j">(15332, 7884678726596563872L ^ var1));
      Iterable iterable = list2;
      String s = s1;
      boolean flag = false;

      label60:
      for (Object object : iterable) {
         AbstractClientPlayer abstractclientplayer = (AbstractClientPlayer)object;
         boolean flag1 = false;

         try {
            hi hi = k;
            Intrinsics.checkNotNull(abstractclientplayer);
            hi.i((Player)abstractclientplayer, var3, j);
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 4135761043169375659L, var1);
         }

         do {
            try {
               s1 = s;
               if (var1 >= 0L) {
                  if (s == null) {
                     break label60;
                  }

                  s1 = s;
               }

               if (s1 != null) {
                  continue label60;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 4135761043169375659L, var1);
            }
         } while (var1 < 0L);

         int kx = xm.a<"m">(4166600434299848344L, var1);
         xm.a<"m">(++kx, 4169552454868644041L, var1);
         break;
      }

      List list1 = lz.M(i).players();
      Intrinsics.checkNotNullExpressionValue(list1, a<"j">(26854, 4212125117434085543L ^ var1));
      Iterable iterable1 = list1;
      boolean flag3 = false;
      Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable1, (int)e));
      boolean flag4 = false;
      Iterator iterator = iterable1.iterator();

      label40:
      while (true) {
         if (iterator.hasNext()) {
            s1 = (String)iterator.next();
         } else {
            s1 = collection;
            if (var1 > 0L) {
               break;
            }
         }

         while (true) {
            Object object1 = s1;
            s1 = collection;
            AbstractClientPlayer abstractclientplayer1 = (AbstractClientPlayer)object1;
            if (s == null) {
               break label40;
            }

            boolean flag2 = false;
            collection.add(abstractclientplayer1.getId());
            if (s != null) {
               break;
            }

            s1 = collection;
            if (var1 > 0L) {
               break label40;
            }
         }
      }

      List list = (List)s1;
      u.keySet().removeIf(hi::o);
   }

   private final void i(Player param1, int param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/hi.txt]
   }

   private static final boolean N(List var0, Integer var1) {
      long i = a ^ 96530091536267L;
      String s1 = xm.a<"m">(1291470505136869000L, i);
      Intrinsics.checkNotNullParameter(var1, a<"j">(25944, 362953795001509199L ^ i));
      String s = s1;

      try {
         boolean flag = var0.contains(var1);
         if (s == null) {
            return flag;
         }

         if (!flag) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1239732901605563898L, i);
      }

      return false;
   }

   private static final boolean o(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final ArrayDeque g(Integer var0) {
      long i = a ^ 129415962873771L;
      Intrinsics.checkNotNullParameter(var0, a<"j">(32188, 4625665321522716040L ^ i));
      return new ArrayDeque();
   }

   private static final ArrayDeque M(Function1 var0, Object var1) {
      return (ArrayDeque)var0.invoke(var1);
   }

   static {
      long j1 = a ^ 103415850387003L;
      xm.a<"m">("hS0l1b", 4040510760450038181L, j1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int kx = 1; kx < 8; kx++) {
         abyte2[kx] = (byte)(j1 << kx * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int l = 0;
      String s = "\u0012\u00b5Z\u00aeb\u00a2\u0000 B\u00ad?\u00d1U\u00f8nw\u00ae\u00f6\u00fc\u0093\u00f4+\u00b1i\u0002\u00a0\u00c8\u00da}{\u00dd\u00f1 \u00e1#0\u00d1\u00be\u00e4.\\\u00dd\u00f1\u0019C\u00fe\u008422\u0002&\u0082\u00fb\u00b5\u00ae\u00d1x5pRO~\u0003W!(\u00020J\u00e8\u0097@\u009c,\u00e7ND_\u0085s/\u00a3\u00dd\f\u00ce\u0002z\u00cc+e\u008d\u00c8\u00d9\u0099\u008e\u00c9\u00c8\u00f8\u00e4s\u00e7\u00db\u00dd\u0081\u00fa\u00d6";
      int i1 = "\u0012\u00b5Z\u00aeb\u00a2\u0000 B\u00ad?\u00d1U\u00f8nw\u00ae\u00f6\u00fc\u0093\u00f4+\u00b1i\u0002\u00a0\u00c8\u00da}{\u00dd\u00f1 \u00e1#0\u00d1\u00be\u00e4.\\\u00dd\u00f1\u0019C\u00fe\u008422\u0002&\u0082\u00fb\u00b5\u00ae\u00d1x5pRO~\u0003W!(\u00020J\u00e8\u0097@\u009c,\u00e7ND_\u0085s/\u00a3\u00dd\f\u00ce\u0002z\u00cc+e\u008d\u00c8\u00d9\u0099\u008e\u00c9\u00c8\u00f8\u00e4s\u00e7\u00db\u00dd\u0081\u00fa\u00d6"
         .length();
      char c0 = ' ';
      int k1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[l++] = s2;
                  if ((k1 += c0) >= i1) {
                     b = astring;
                     c = new String[5];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 6822631154265755588L;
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
                     e = l1;
                     k = new hi();
                     u = new LinkedHashMap();
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[l++] = s2;
                  if ((k1 += c0) < i1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "o\u00c4\u00a8\u00dd\u009b\u00da\u001f?\u00dc\u009b\u00e7p/\u008c\r\"\u0018}\u00bf\u001f\u00d3\u00aa\u00cc_N\u00e5g\u0019\u00e93\u009e\u00b7\t\u00c9\u00d7\u00e2\u00c2\u00e8*\u00f6\u00cc";
                  i1 = "o\u00c4\u00a8\u00dd\u009b\u00da\u001f?\u00dc\u009b\u00e7p/\u008c\r\"\u0018}\u00bf\u001f\u00d3\u00aa\u00cc_N\u00e5g\u0019\u00e93\u009e\u00b7\t\u00c9\u00d7\u00e2\u00c2\u00e8*\u00f6\u00cc"
                     .length();
                  c0 = 16;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
   }

   public static void C(String var0) {
      P = var0;
   }

   public static String s() {
      return P;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 4263;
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
            throw new RuntimeException("su/catlean/hi", exception);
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
         throw new RuntimeException("su/catlean/hi" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
