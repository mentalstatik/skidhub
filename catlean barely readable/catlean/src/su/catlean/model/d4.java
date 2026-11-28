package su.catlean.model;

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
import kotlin.jvm.internal.MutablePropertyReference0Impl;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/d4.txt]
final class d4 extends MutablePropertyReference0Impl {
   private static final long a = xf.a(-4533549198223654773L, -31849578974056827L, MethodHandles.lookup().lookupClass()).a(150862785906003L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   d4(short var1, Object var2, short var3, int var4) {
      long i = ((long)var1 << 48 | (long)var3 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ a;
      super(var2, ks.class, a<"f">(31550, 7336151064920827015L ^ i), a<"f">(24585, 5575557710992949169L ^ i), 0);
   }

   @Override
   public Object get() {
      return ((ks)this.receiver).F();
   }

   @Override
   public void set(Object var1) {
      ((ks)this.receiver).K((GuiComponent)var1);
   }

   static {
      long i = a ^ 57334403031508L;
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
      String s = "^\u001e\u00d1\u00e7\u0086f\u00bd\u00b8\u0007y$\u00c8\u00ff\u0011\u009a\u0085\u00b8\u0097\u00f3\u0018\u00bfor\u00d8i$Y\u00dc?\u007f\u00f2^\u0090\u00d8\u00a7kI\u00f5\u00e3\u008b'&\u0093\u008c\u001d\u00c5a\u00aa1x\u00cbd\u0002!\u00f8\u00d4:\u00b2\u00fd\u00e6\u00a4\u00f5\u007f%(\u0013\u009d\u00d8\u00a2M\u00b0$\u00a5\u0090^\u00e2jX\u00ba\u00c2\u00a1\u00f4@]\u00bd\u00d31<$9\u00f4~\u00c5\u0090\u00b7?\u0012_\u008c\u009b\u00be\u008b\u000f\u0084\u00a6";
      int i1 = "^\u001e\u00d1\u00e7\u0086f\u00bd\u00b8\u0007y$\u00c8\u00ff\u0011\u009a\u0085\u00b8\u0097\u00f3\u0018\u00bfor\u00d8i$Y\u00dc?\u007f\u00f2^\u0090\u00d8\u00a7kI\u00f5\u00e3\u008b'&\u0093\u008c\u001d\u00c5a\u00aa1x\u00cbd\u0002!\u00f8\u00d4:\u00b2\u00fd\u00e6\u00a4\u00f5\u007f%(\u0013\u009d\u00d8\u00a2M\u00b0$\u00a5\u0090^\u00e2jX\u00ba\u00c2\u00a1\u00f4@]\u00bd\u00d31<$9\u00f4~\u00c5\u0090\u00b7?\u0012_\u008c\u009b\u00be\u008b\u000f\u0084\u00a6"
         .length();
      char c0 = '@';
      int k = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++k, k + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[l++] = s1;
         if ((k += c0) >= i1) {
            b = astring;
            c = new String[2];
            return;
         }

         c0 = s.charAt(k);
      }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 28554;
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
            throw new RuntimeException("su/catlean/d4", exception);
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
         throw new RuntimeException("su/catlean/d4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
