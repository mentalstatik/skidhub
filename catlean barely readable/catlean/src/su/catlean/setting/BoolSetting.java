package su.catlean.setting;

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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BoolSetting extends Setting {
   private static String[] g;
   private static final long b = xf.a(-8183736764060159157L, 8800502777809794734L, MethodHandles.lookup().lookupClass()).a(168727937604262L);
   private static final String[] f;
   private static final String[] k;
   private static final Map m = new HashMap(13);
   private static final long n;

   public BoolSetting(int var1, @NotNull String var2, boolean var3, @Nullable Condition var4, int var5, @NotNull Function0 var6, char var7) {
      long i = ((long)var1 << 32 | (long)var5 << 48 >>> 32 | (long)var7 << 48 >>> 48) ^ b;
      long j = i ^ 23111488388990L;
      Intrinsics.checkNotNullParameter(var2, b<"e">(5448, 1049549032903085089L ^ i));
      Intrinsics.checkNotNullParameter(var6, b<"e">(3747, 5547318595829766089L ^ i));
      super(var2, var3, null, var4, var6, j, 4, null);
   }

   @Override
   public void e(@NotNull String var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, b<"e">(29105, 4206624075956270913L ^ var2));
      this.f(Boolean.parseBoolean(var1));
   }

   @NotNull
   @Override
   public String toString() {
      return String.valueOf(((Boolean)this.v()).booleanValue());
   }

   private static final boolean U() {
      return true;
   }

   public static void T(String[] var0) {
      g = var0;
   }

   public static String[] z() {
      return g;
   }

   static {
      long k1 = b ^ 31978704277586L;
      xm.a<"m">(null, -6761571854810488386L, k1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int kx = 1; kx < 8; kx++) {
         abyte2[kx] = (byte)(k1 << kx * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int i1 = 0;
      String s = "H\u00b8\u00d9\u00c5\u00a52\u000b\u00adT\u0087q\u00eb&\u0099\\t\u0010e\u00a0\u00c3\u00cbV\u00f4\u00c8V\u00f3\u00c5\u00b4J\u00ce\u00b0\u009d\u0007\u0010\u00a9\u001d_w\u0003\u00b6\u0099\u0013\u0012-N\u00a9\u00c6\"\u00a2X";
      int j1 = "H\u00b8\u00d9\u00c5\u00a52\u000b\u00adT\u0087q\u00eb&\u0099\\t\u0010e\u00a0\u00c3\u00cbV\u00f4\u00c8V\u00f3\u00c5\u00b4J\u00ce\u00b0\u009d\u0007\u0010\u00a9\u001d_w\u0003\u00b6\u0099\u0013\u0012-N\u00a9\u00c6\"\u00a2X"
         .length();
      char c0 = 16;
      int l = -1;

      while (true) {
         byte[] abyte1 = cipher1.doFinal(s.substring(++l, l + c0).getBytes("ISO-8859-1"));
         String s1 = b(abyte1).intern();
         byte b0 = -1;
         astring[i1++] = s1;
         if ((l += c0) >= j1) {
            f = astring;
            k = new String[3];
            Cipher cipher;
            cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int i = 1; i < 8; i++) {
               abyte2[i] = (byte)(k1 << i * 8 >>> 56);
            }

            cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
            long j = -1017762665101267677L;
            byte[] abyte = cipher.doFinal(
               new byte[]{(byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j}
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
            n = l1;
            return;
         }

         c0 = s.charAt(l);
      }
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 7081;
      if (k[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])m.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               m.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/h2", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = f[i].getBytes("ISO-8859-1");
         k[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return k[i];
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
         throw new RuntimeException("su/catlean/h2" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
