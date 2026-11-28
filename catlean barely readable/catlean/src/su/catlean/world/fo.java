package su.catlean.world;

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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;
import su.catlean.model.types.op;

public final class fo implements op {
   @NotNull
   public static final fo k;
   private static boolean r;
   private static final long a = xf.a(6649232755981351379L, 4305318178728124909L, MethodHandles.lookup().lookupClass()).a(65059964973849L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private fo() {
   }

   public final boolean C(long var1, @NotNull String var3) {
      var1 = a ^ var1;
      long l = var1 ^ 133401609735896L;
      int i = (int)((var1 ^ 133401609735896L) >>> 32);
      int j = (int)((var1 ^ 133401609735896L) << 32 >>> 48);
      int kx = (int)(l << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var3, a<"i">(7248, 7493570657119881819L ^ var1));
      return un.W.t().V(i, (char)j, kx).contains(var3);
   }

   public final boolean U(@NotNull Player var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 81362658549535L;
      Intrinsics.checkNotNullParameter(var1, a<"i">(14427, 6128639247947286059L ^ var2));
      String s = var1.getGameProfile().name();
      Intrinsics.checkNotNullExpressionValue(s, a<"i">(18336, 7360575350548707795L ^ var2));
      return this.F(s, i);
   }

   public final boolean F(@NotNull String var1, long var2) {
      var2 = a ^ var2;
      long l = var2 ^ 97922704281406L;
      int i = (int)((var2 ^ 97922704281406L) >>> 32);
      int j = (int)((var2 ^ 97922704281406L) << 32 >>> 48);
      int kx = (int)(l << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, a<"i">(15355, 4194816894421593111L ^ var2));
      return un.W.t().V(i, (char)j, kx).add(var1);
   }

   public final boolean S(@NotNull Player var1, int var2, short var3, char var4) {
      long i = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      long j = i ^ 89447662332797L;
      Intrinsics.checkNotNullParameter(var1, a<"i">(25069, 5908222469514530210L ^ i));
      String s = var1.getGameProfile().name();
      Intrinsics.checkNotNullExpressionValue(s, a<"i">(19867, 8767080348701270487L ^ i));
      return this.E(s, j);
   }

   public final boolean E(@NotNull String var1, long var2) {
      var2 = a ^ var2;
      long l = var2 ^ 29458183907682L;
      int i = (int)((var2 ^ 29458183907682L) >>> 32);
      int j = (int)((var2 ^ 29458183907682L) << 32 >>> 48);
      int kx = (int)(l << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, a<"i">(15355, 4194742929104374347L ^ var2));
      return un.W.t().V(i, (char)j, kx).remove(var1);
   }

   public final void J(long var1, short var3) {
      long i = (var1 << 16 | (long)var3 << 48 >>> 48) ^ a;
      long i1 = i ^ 107478491836172L;
      int j = (int)((i ^ 107478491836172L) >>> 32);
      int kx = (int)((i ^ 107478491836172L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      un.W.t().V(j, (char)kx, l).clear();
   }

   static {
      long l = a ^ 126307920965470L;
      xm.a<"m">(false, 1752230952196760931L, l);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int j = 0;
      String s = "\u00e1\u00a4\u00a6\u00ed\\\u008f\u0000\u0080\u00a5\u0095\u00ba\"b\u00b5\u0094\u00fe\u0010h\u00ba[\u00c9\u00fa\u00e6@\u00833\u00c69\u00c9\u00e0\"\u0096\u00c3\u0018n\u00f5\u00bc\u0000\u00b8\u00c6\u00c2\u00c9{\u00fd\u00a7<\u00c4eNo \u00faz\u00ea\u008e\u00134Z \u00d1\u00d1\u00e0\u001c\u00ee\u0014\u00ff\u0088o\u00ae\u00bf\u00f4^\u00fa\u000b\u0094\u00fc8\u0087\u001c\u00dc\frT\u00ac!hj\u00f5XR\u0083";
      int kx = "\u00e1\u00a4\u00a6\u00ed\\\u008f\u0000\u0080\u00a5\u0095\u00ba\"b\u00b5\u0094\u00fe\u0010h\u00ba[\u00c9\u00fa\u00e6@\u00833\u00c69\u00c9\u00e0\"\u0096\u00c3\u0018n\u00f5\u00bc\u0000\u00b8\u00c6\u00c2\u00c9{\u00fd\u00a7<\u00c4eNo \u00faz\u00ea\u008e\u00134Z \u00d1\u00d1\u00e0\u001c\u00ee\u0014\u00ff\u0088o\u00ae\u00bf\u00f4^\u00fa\u000b\u0094\u00fc8\u0087\u001c\u00dc\frT\u00ac!hj\u00f5XR\u0083"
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
                  astring[j++] = s2;
                  if ((i1 += c0) >= kx) {
                     b = astring;
                     c = new String[6];
                     k = new fo();
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < kx) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "\u00d4\u009b\u000bX\u0099\u00cde3\u00f1\u00adZ\u00f5=\u009a\u00a7F\u0010\u00948\u00fe\"M\u00cd\u008ei\u008a\u0098\u0002d\u00970\u0004\u0013";
                  kx = "\u00d4\u009b\u000bX\u0099\u00cde3\u00f1\u00adZ\u00f5=\u009a\u00a7F\u0010\u00948\u00fe\"M\u00cd\u008ei\u008a\u0098\u0002d\u00970\u0004\u0013"
                     .length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   public static void O(boolean var0) {
      r = var0;
   }

   public static boolean t() {
      return r;
   }

   public static boolean Q() {
      boolean flag = t();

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
      int i = var0 ^ (int)(var1 & 32767L) ^ 17571;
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
            throw new RuntimeException("su/catlean/fo", exception);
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
         throw new RuntimeException("su/catlean/fo" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
