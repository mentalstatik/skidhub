package su.catlean.config;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

public final class wz extends wb {
   @NotNull
   private final c0 G;
   @NotNull
   private final File R;
   public wx D;
   public List z;
   private static final long a = xf.a(-4737453426443666145L, -2306039278898169338L, MethodHandles.lookup().lookupClass()).a(81044186443500L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long g;

   public wz(@NotNull Json var1, @NotNull c0 var2, long var3) {
      var3 = a ^ var3;
      long i = var3 ^ 41243185335621L;
      Intrinsics.checkNotNullParameter(var1, b<"w">(26424, 3230263276846846642L ^ var3));
      Intrinsics.checkNotNullParameter(var2, b<"w">(21017, 1499496248998504341L ^ var3));
      super(i, var1);
      this.G = var2;
      this.R = new File(y7.b(), b<"w">(28560, 8284335335317543453L ^ var3));
   }

   @NotNull
   @Override
   public File y() {
      return this.R;
   }

   @NotNull
   public final wx v(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wz.txt]
   }

   public final void H(long var1, @NotNull wx var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, b<"w">(11667, 2473438686446462765L ^ var1));
      this.D = var3;
   }

   @NotNull
   public final List E(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wz.txt]
   }

   public final void H(@NotNull List var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, b<"w">(31913, 5633854555964801845L ^ var2));
      this.z = var1;
   }

   @Override
   public void b(int param1, char param2, short param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wz.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/wz.txt]
   @Override
   public void m(long var1) {
      long i = var1 ^ 115304702138818L;
      Module[] a_71 = xm.a<"m">(3390045625920112232L, var1);
      Iterable iterable = this.E(i);
      Module[] a_7 = a_71;
      boolean flag = false;

      label38:
      for (Object object : iterable) {
         wx wxx = (wx)object;
         boolean flag1 = false;
         File file1 = new File(this.y(), wxx.K() + b<"w">(10854, 7287667017785006275L ^ var1));
         boolean flag2 = false;
         file1.createNewFile();
         File file2 = file1;
         Json json = this.D();
         wx wxx = wxx;
         flag2 = false;

         try {
            json.getSerializersModule();
            FilesKt.writeText$default(file2, json.encodeToString(wx.r.Z(), wxx), null, 2, null);
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 3453997203450057106L, var1);
         }

         do {
            try {
               a_71 = a_7;
               if (var1 >= 0L) {
                  if (a_7 != null) {
                     return;
                  }

                  a_71 = a_7;
               }

               if (a_71 == null) {
                  continue label38;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 3453997203450057106L, var1);
            }
         } while (var1 <= 0L);

         return;
      }
   }

   static {
      long k = a ^ 50229121903648L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[10];
      int i1 = 0;
      String s = "<encrypted string table #1 — raw/blobs/wz/1.txt>";
      int j1 = 927 /* encrypted table #0, raw/blobs/wz/0.txt */;
      char c0 = 16;
      int k1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[i1++] = s2;
                  if ((k1 += c0) >= j1) {
                     c = astring;
                     d = new String[10];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(k << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = -6279370615870985581L;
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
                     g = l1;
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[i1++] = s2;
                  if ((k1 += c0) < j1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "\u00fa\u0094I+R\u00cf\u00c2\u0012|\u00d6\u00bc\u00c7\u0096\rY\u0019\u0010v\u00c9\b\u00bc\u008c\u000b\u00e6s_^\u008e}\tl\u00b65";
                  j1 = "\u00fa\u0094I+R\u00cf\u00c2\u0012|\u00d6\u00bc\u00c7\u0096\rY\u0019\u0010v\u00c9\b\u00bc\u008c\u000b\u00e6s_^\u008e}\tl\u00b65"
                     .length();
                  c0 = 16;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 23694;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wz", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
         d[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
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
         throw new RuntimeException("su/catlean/wz" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
