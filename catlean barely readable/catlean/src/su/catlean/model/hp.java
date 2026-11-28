package su.catlean.model;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.fabricmc.loader.api.FabricLoader;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.addon.CatLeanAddon;

public final class hp {
   @NotNull
   public static final hp h;
   private static boolean Z;
   private static final long a = xf.a(2741477345235203255L, -6761159557002037696L, MethodHandles.lookup().lookupClass()).a(119189497637243L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private hp() {
   }

   public final void w(char var1, int var2, int var3) {
      long i = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      Module[] a_7 = xm.a<"m">(8058496319425133813L, i);

      boolean flag2;
      label46: {
         try {
            flag2 = Z;
            if (a_7 == null) {
               break label46;
            }

            if (Z) {
               return;
            }
         } catch (Throwable throwable1) {
            throw xm.a<"m">(throwable1, 8027939093427457886L, i);
         }

         flag2 = true;
      }

      Z = flag2;
      List list = FabricLoader.getInstance().getEntrypoints(a<"i">(26304, 2756367975872981101L ^ i), CatLeanAddon.class);
      Intrinsics.checkNotNull(list);
      Iterable iterable = list;
      boolean flag = false;
      Iterator iterator = iterable.iterator();

      while (true) {
         if (iterator.hasNext()) {
            Object object = iterator.next();
            CatLeanAddon catleanaddon = (CatLeanAddon)object;
            boolean flag1 = false;

            label30: {
               try {
                  catleanaddon.onCatLeanAddon(_1.y);
               } catch (Throwable throwable) {
                  lz.c().error(a<"i">(32192, 7664379613049221996L ^ i) + catleanaddon.getClass().getName(), throwable);
                  break label30;
               }

               if (a_7 == null) {
                  break;
               }
            }

            if (a_7 != null) {
               continue;
            }
         }

         if (var1 >= 0) {
         }
         break;
      }
   }

   static {
      long i = a ^ 10827348703308L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int l = 0;
      String s = "\u00cav\u0014'T\u0090\u00f0\u00bb\u0004\u00fe\u00f9\u0099\u001d\u00c6'F\u00c8\u00a9J\u00e7\u00d4\u0000\u00e7p\u00b5\u00df\u0083\u00c9m2I\u00ae0\u00e6\u008e\u0089\u0082\u00b2,ZN\u00f1\u0094\u00c20BS\u0011\u00ee\u00fb\u00e8'\u00e8\u00ffr\u0004g\u00f9\u0099\u00b9UM\u00ae\u00e2*\u00aa\u00ff\u00e3\u00d1,\u00ad;$ABH\u009d\u00c9\u001fM\u0094";
      int i1 = "\u00cav\u0014'T\u0090\u00f0\u00bb\u0004\u00fe\u00f9\u0099\u001d\u00c6'F\u00c8\u00a9J\u00e7\u00d4\u0000\u00e7p\u00b5\u00df\u0083\u00c9m2I\u00ae0\u00e6\u008e\u0089\u0082\u00b2,ZN\u00f1\u0094\u00c20BS\u0011\u00ee\u00fb\u00e8'\u00e8\u00ffr\u0004g\u00f9\u0099\u00b9UM\u00ae\u00e2*\u00aa\u00ff\u00e3\u00d1,\u00ad;$ABH\u009d\u00c9\u001fM\u0094"
         .length();
      char c0 = ' ';
      int k = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++k, k + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[l++] = s1;
         if ((k += c0) >= i1) {
            b = astring;
            c = new String[2];
            h = new hp();
            return;
         }

         c0 = s.charAt(k);
      }
   }

   private static Throwable a(Throwable var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 24608;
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
            throw new RuntimeException("su/catlean/hp", exception);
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
         throw new RuntimeException("su/catlean/hp" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
