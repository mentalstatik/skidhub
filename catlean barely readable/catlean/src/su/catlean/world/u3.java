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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.addon.feature.AddonAuraRotation;
import su.catlean.net.su;

public final class u3 extends ud {
   @NotNull
   public static final u3 n;
   @Nullable
   private static volatile AddonAuraRotation Z;
   private static Module[] T;
   private static final long a = xf.a(5792871368390394283L, 7326203422483295189L, MethodHandles.lookup().lookupClass()).a(280636737376609L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private u3(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 49739820533144L;
      super(i);
   }

   public final void s(long var1, @NotNull AddonAuraRotation var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, b<"n">(14205, 5632122363321049659L ^ var1));
      Z = var3;
   }

   @NotNull
   @Override
   public v1 c(@NotNull Entity param1, long param2, @NotNull v1 param4, boolean param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/u3.txt]
   }

   @NotNull
   @Override
   public Vec3 j(@NotNull Entity param1, long param2, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/u3.txt]
   }

   @Override
   public boolean Z(long param1, short param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/u3.txt]
   }

   @Override
   public boolean D(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/u3.txt]
   }

   static {
      long l = a ^ 117215013713572L;
      long i1 = l ^ 80676059279974L;
      xm.a<"m">(null, 7003774979211470391L, l);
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
      String s = "tO\u0083y\u0089t\u0081\u00cb\u00ac\u0005I\u00fd\u0006\u00fb\u008d\u009c d<\u0081\u00edL\u00c1\u0086\u0019\u0013\u00ba0\u00eb\u00b1\u0099\u00deK\u001a\u008a\u00c3\u00d9\u001b\u00e6\u00c2cc\u00ec\u00c3\u00cas\u0019\u00bc\u00cf \u00ac\u00aa\u00b2 \u00e1U\u00da\u00fd\u00f6\u0003o\u0002L{\u0084,A\u0090\u0019[Q\u0084j\u00e4\u0007\u0084\u00b1%\u0096Oi\u00c7";
      int k = "tO\u0083y\u0089t\u0081\u00cb\u00ac\u0005I\u00fd\u0006\u00fb\u008d\u009c d<\u0081\u00edL\u00c1\u0086\u0019\u0013\u00ba0\u00eb\u00b1\u0099\u00deK\u001a\u008a\u00c3\u00d9\u001b\u00e6\u00c2cc\u00ec\u00c3\u00cas\u0019\u00bc\u00cf \u00ac\u00aa\u00b2 \u00e1U\u00da\u00fd\u00f6\u0003o\u0002L{\u0084,A\u0090\u0019[Q\u0084j\u00e4\u0007\u0084\u00b1%\u0096Oi\u00c7"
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
                     b = astring;
                     c = new String[5];
                     n = new u3(i1);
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

                  s = "\u00c7\u0011 \u008b\u000b\u0096/\u0098$\u009d\u00c7\u0012\u00aa\u00f4\u00fe\t(\u0002\n\u00a0[\u00ee\u007f\u001d\u00a8\u0096\u00c4\u00ec\u00f2dTf~\u0000\u00deD\u00f6wD\u0094\u00d5\u009f$T\u001c/[@\u00d6\u00c4\u00da\u00190Y\u00c7\u00bd\r";
                  k = "\u00c7\u0011 \u008b\u000b\u0096/\u0098$\u009d\u00c7\u0012\u00aa\u00f4\u00fe\t(\u0002\n\u00a0[\u00ee\u007f\u001d\u00a8\u0096\u00c4\u00ec\u00f2dTf~\u0000\u00deD\u00f6wD\u0094\u00d5\u009f$T\u001c/[@\u00d6\u00c4\u00da\u00190Y\u00c7\u00bd\r"
                     .length();
                  c0 = 16;
                  j1 = -1;
            }

            s1 = s.substring(++j1, j1 + c0);
            b0 = 0;
         }
      }
   }

   public static void d(Module[] var0) {
      T = var0;
   }

   public static Module[] U() {
      return T;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 7286;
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
            throw new RuntimeException("su/catlean/u3", exception);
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
         c[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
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
         throw new RuntimeException("su/catlean/u3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
