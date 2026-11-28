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
import net.minecraft.network.protocol.game.ServerboundChatPacket;

public final class q1 implements Runnable {
   final int d;
   final ServerboundChatPacket m;
   private static final long a = xf.a(-9189641791741176115L, -7689164001356281442L, MethodHandles.lookup().lookupClass()).a(171539219781459L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);

   public q1(int var1, ServerboundChatPacket var2) {
      this.d = var1;
      this.m = var2;
   }

   @Override
   public final void run() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/q1.txt]
   }

   static {
      long i = a ^ 124086229923208L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int l = 0;
      String s = "\u00bb\u0086\u00ad5\u0003\u00c7%\u0099\u00ff\u00fb\u008dh\u0084K\u0007}h2#\u0083\"\u0083f\u0017\u0018)\u009b\u00c2\u001d\u00d7.$\u00ff\u001aR\u00f0b\u0011\u00a6\u00f6=q\u00d2\u00b5 \u00f2&\u00f7\u00a5(\u0019\u00baK\u00b8-Lh\u00df\u00d7FM\u00fc\u00fau\u0011\u00cf\u0005c\u00e5\u00ea\u009f\u008d.\u00e1\u00fd\u00a3#T\u00be\u00147\u00cek8$\u00fd\u0098\u00a2\u00f81";
      int i1 = "\u00bb\u0086\u00ad5\u0003\u00c7%\u0099\u00ff\u00fb\u008dh\u0084K\u0007}h2#\u0083\"\u0083f\u0017\u0018)\u009b\u00c2\u001d\u00d7.$\u00ff\u001aR\u00f0b\u0011\u00a6\u00f6=q\u00d2\u00b5 \u00f2&\u00f7\u00a5(\u0019\u00baK\u00b8-Lh\u00df\u00d7FM\u00fc\u00fau\u0011\u00cf\u0005c\u00e5\u00ea\u009f\u008d.\u00e1\u00fd\u00a3#T\u00be\u00147\u00cek8$\u00fd\u0098\u00a2\u00f81"
         .length();
      char c0 = 24;
      int k = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++k, k + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[l++] = s1;
         if ((k += c0) >= i1) {
            b = astring;
            c = new String[3];
            return;
         }

         c0 = s.charAt(k);
      }
   }

   private static Exception a(Exception var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 21576;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/q1", exception);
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
         throw new RuntimeException("su/catlean/q1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
