package su.catlean.game;

import com.mojang.authlib.GameProfile;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.multiplayer.PlayerInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class qc {
   @NotNull
   private final GameProfile f;
   private boolean Y;
   @NotNull
   private final PlayerInfo u;
   @Nullable
   private String d;
   private static final long a = xf.a(8820143492982886399L, 6643413832177609588L, MethodHandles.lookup().lookupClass()).a(132403400505873L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);

   public qc(char var1, int var2, int var3, @NotNull GameProfile var4, boolean var5) {
      long i = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var4, a<"j">(1051, 4221064702592626252L ^ i));
      super();
      this.f = var4;
      this.Y = var5;
      this.u = new PlayerInfo(this.f, false);
   }

   @NotNull
   public final GameProfile i() {
      return this.f;
   }

   public final boolean q() {
      return this.Y;
   }

   public final void r(boolean var1) {
      this.Y = var1;
   }

   @NotNull
   public final PlayerInfo R() {
      return this.u;
   }

   @Nullable
   public final String Y(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/qc.txt]
   }

   private final String O(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/qc.txt]
   }

   @NotNull
   public final String W(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 31074223425824L;
      long j = var1 ^ 48898297569404L;
      return this.O(j) + " " + this.Y(i);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/qc.txt]
   }

   @Override
   public int hashCode() {
      return this.getClass().hashCode();
   }

   private static final String O(PlayerInfo var0) {
      return var0.getProfile().name();
   }

   private static final String J(Function1 var0, Object var1) {
      return (String)var0.invoke(var1);
   }

   private static final boolean C(String var0, String var1) {
      return var1.equals(var0);
   }

   private static final boolean L(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long i = a ^ 22832417712078L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int k = 0;
      String s = "_\u00851\u009d\u00df\u00e2\u0010w\u00d3\u001c\u001b\u0094\u00877{\u0094\u0010\u0001\u00d93\u0004\u0089_X\u00cc\u00d1=u\u00ab\u00e3?<~";
      int l = "_\u00851\u009d\u00df\u00e2\u0010w\u00d3\u001c\u001b\u0094\u00877{\u0094\u0010\u0001\u00d93\u0004\u0089_X\u00cc\u00d1=u\u00ab\u00e3?<~".length();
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
                  astring[k++] = s2;
                  if ((i1 += c0) >= l) {
                     b = astring;
                     c = new String[4];
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[k++] = s2;
                  if ((i1 += c0) < l) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "p8\u00bc!i\u00e9kx+\u0015\u00b5r\u00fe$\u00f8\"\u0010g\u00f9\u00d5\u0003V\u00c0\u00f2\u000f\u0002$\u00a5\u00ddE\u00ff\u00e8\u00bf";
                  l = "p8\u00bc!i\u00e9kx+\u0015\u00b5r\u00fe$\u00f8\"\u0010g\u00f9\u00d5\u0003V\u00c0\u00f2\u000f\u0002$\u00a5\u00ddE\u00ff\u00e8\u00bf"
                     .length();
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 21643;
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
            throw new RuntimeException("su/catlean/qc", exception);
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
         throw new RuntimeException("su/catlean/qc" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
