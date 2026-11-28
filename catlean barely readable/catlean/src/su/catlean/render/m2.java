package su.catlean.render;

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
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;

public final class m2 extends ed {
   @NotNull
   public static final m2 r;
   private static final long b = xf.a(-8722252977073657471L, 585691865717250072L, MethodHandles.lookup().lookupClass()).a(73339564130150L);
   private static final String[] d;
   private static final String[] f;
   private static final Map g = new HashMap(13);

   private m2(long var1) {
      var1 = b ^ var1;
      long i = var1 ^ 31137528319024L;
      super(i, b<"p">(5145, 6331633958343918238L ^ var1));
   }

   @Override
   public void x(@NotNull GuiGraphicsExtractor param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/m2.txt]
   }

   static {
      long l = b ^ 74341537871662L;
      long i1 = l ^ 113077861632883L;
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
      String s = "\u00cf6zc\t?\u009dz\u00cfJ\u00d2\u00bd\u00db\u00ad\u0089@\u0010\u0086\u00c6n b\n\u00a6\u00c2B\u0085t_\u00aaz\u00b37\u0010\u0081\u0089\u00ca\u00a4\u0006\u0015\u00cc(\u00137s[)cm+";
      int k = "\u00cf6zc\t?\u009dz\u00cfJ\u00d2\u00bd\u00db\u00ad\u0089@\u0010\u0086\u00c6n b\n\u00a6\u00c2B\u0085t_\u00aaz\u00b37\u0010\u0081\u0089\u00ca\u00a4\u0006\u0015\u00cc(\u00137s[)cm+"
         .length();
      char c0 = 16;
      int j1 = -1;

      label27:
      while (true) {
         String s1 = s.substring(++j1, j1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((j1 += c0) >= k) {
                     d = astring;
                     f = new String[5];
                     r = new m2(i1);
                     return;
                  }

                  c0 = s.charAt(j1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((j1 += c0) < k) {
                     c0 = s.charAt(j1);
                     continue label27;
                  }

                  s = "3i\u00ff\u00ef[\u0016\u009d%)@\u00c45\u00df\u00d0\u00e2l\u0018W\u0094b\u00e4\u00a9\u00a0\u00d0\u00fe\u00d9vP\f\u00afL\u00ae\u00ff)\u0012\u00852v\n\u00bd\u0095";
                  k = "3i\u00ff\u00ef[\u0016\u009d%)@\u00c45\u00df\u00d0\u00e2l\u0018W\u0094b\u00e4\u00a9\u00a0\u00d0\u00fe\u00d9vP\f\u00afL\u00ae\u00ff)\u0012\u00852v\n\u00bd\u0095"
                     .length();
                  c0 = 16;
                  j1 = -1;
            }

            s1 = s.substring(++j1, j1 + c0);
            b0 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 27358;
      if (f[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/m2", exception);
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
         f[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return f[i];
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
         throw new RuntimeException("su/catlean/m2" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
