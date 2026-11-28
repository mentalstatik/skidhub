package su.catlean.world;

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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class ux {
   @NotNull
   private final List D;
   private static Module[] Y;
   private static final long a = xf.a(1003255338691745976L, -1404806276885414291L, MethodHandles.lookup().lookupClass()).a(121671196243069L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public ux(short var1, @NotNull List var2, int var3, char var4) {
      long i = ((long)var1 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var2, a<"w">(3872, 7151541881234404138L ^ i));
      super();
      this.D = var2;
   }

   @NotNull
   public final List V() {
      return this.D;
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/ux.txt]
   @NotNull
   public final Vec3 y(short var1, char var2, int var3) {
      long i = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long j = i ^ 123071144309244L;
      long l1 = i ^ 20893602255940L;
      int k = (int)((i ^ 20893602255940L) >>> 32);
      int l = (int)((i ^ 20893602255940L) << 32 >>> 48);
      int i1 = (int)(l1 << 48 >>> 48);
      Module[] a_7 = xm.a<"m">(-4768981313959293279L, i);

      try {
         if (this.D.isEmpty()) {
            Vec3 vec3 = Vec3.ZERO;
            Intrinsics.checkNotNullExpressionValue(Vec3.ZERO, a<"w">(11906, 7660876472216997998L ^ i));
            return vec3;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -4817736177597995556L, i);
      }

      double d0 = 0.0;
      double d1 = 0.0;
      double d2 = 0.0;
      Iterator iterator = this.D.iterator();

      label26:
      while (true) {
         Object object;
         if (iterator.hasNext()) {
            object = iterator.next();
         } else {
            object = this.D;
            if (var1 >= 0) {
               int k1 = this.D.size();
               return new Vec3(d0 / k1, d1 / k1 + 0.7, d2 / k1);
            }
         }

         do {
            ItemEntity itementity = (ItemEntity)object;
            d0 += sf.q.w(itementity.xo, k, cv.m(j, (Entity)itementity).x, (short)l, (short)i1);
            d1 += sf.q.w(itementity.yo, k, cv.m(j, (Entity)itementity).y, (short)l, (short)i1);
            d2 += sf.q.w(itementity.zo, k, cv.m(j, (Entity)itementity).z, (short)l, (short)i1);
            if (a_7 == null) {
               continue label26;
            }

            object = this.D;
         } while (var1 < 0);

         int j1 = this.D.size();
         return new Vec3(d0 / j1, d1 / j1 + 0.7, d2 / j1);
      }
   }

   @NotNull
   public final List a(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ux.txt]
   }

   @NotNull
   public final List n() {
      return this.D;
   }

   @NotNull
   public final ux Y(long var1, @NotNull List var3) {
      var1 = a ^ var1;
      long l = var1 ^ 39991674688872L;
      int i = (int)((var1 ^ 39991674688872L) >>> 48);
      int j = (int)((var1 ^ 39991674688872L) << 16 >>> 32);
      int k = (int)(l << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var3, a<"w">(32465, 7252696015530819162L ^ var1));
      return new ux((short)i, var3, j, (char)k);
   }

   public static ux q(ux var0, long var1, List var3, int var4, Object var5) {
      var1 = a ^ var1;
      long i = var1 ^ 69426437226779L;
      if ((var4 & 1) != 0) {
         var3 = var0.D;
      }

      return var0.Y(i, var3);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 109727891828175L;
      List list = this.D;
      return a<"w">(23991, 814179028152081164L ^ i) + list + ")";
   }

   @Override
   public int hashCode() {
      return this.D.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ux.txt]
   }

   public static void p(Module[] var0) {
      Y = var0;
   }

   public static Module[] f() {
      return Y;
   }

   static {
      long l = a ^ 8040777732042L;
      xm.a<"m">(null, 2867804329505474183L, l);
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
      String s = "*\u00d0\u0086\u00d1Zy\u00cf\u00da\u0015\u0092\u00a0T\u00ab<Ln(\u00eb\u00b2\u00fc1]\u00cf\u0087^\u007f'\u00c9\u00ce\u0080\u00fc\u0091\u0016N\u00f1\u0089\u0084C@H\u0006>\u00db\u00d4|16Z\u00c2Y\t\u009f,P\u001ce\u0080\u0010\u00dd\u00d6g\u00f5\u00e1\u00f1\fO\n\u000b\u00a4\u0013\f\u00a9\u00d2+";
      int k = "*\u00d0\u0086\u00d1Zy\u00cf\u00da\u0015\u0092\u00a0T\u00ab<Ln(\u00eb\u00b2\u00fc1]\u00cf\u0087^\u007f'\u00c9\u00ce\u0080\u00fc\u0091\u0016N\u00f1\u0089\u0084C@H\u0006>\u00db\u00d4|16Z\u00c2Y\t\u009f,P\u001ce\u0080\u0010\u00dd\u00d6g\u00f5\u00e1\u00f1\fO\n\u000b\u00a4\u0013\f\u00a9\u00d2+"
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
                  if ((i1 += c0) >= k) {
                     b = astring;
                     c = new String[5];
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "(\u0092\u00cc\u00dd\u000b$K\u0005\u008d \u00dd\u00e0\u00beV\u0096\u0017\u0010g$\n\u00b6X\u00f0\u00cf\u00d6\u00fb;98\u00c7#\u00d8,";
                  k = "(\u0092\u00cc\u00dd\u000b$K\u0005\u008d \u00dd\u00e0\u00beV\u0096\u0017\u0010g$\n\u00b6X\u00f0\u00cf\u00d6\u00fb;98\u00c7#\u00d8,"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 17050;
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
            throw new RuntimeException("su/catlean/ux", exception);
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
         throw new RuntimeException("su/catlean/ux" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
