package su.catlean.config;

import java.io.File;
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
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;

public final class wa extends wb {
   @NotNull
   private final c0 q;
   @NotNull
   private final File R;
   public List e;
   public ng g;
   private static final long a = xf.a(-6101492290426355562L, 5914858624184408268L, MethodHandles.lookup().lookupClass()).a(239280708170300L);
   private static final String[] c;
   private static final String[] d;
   private static final Map k = new HashMap(13);
   private static final long o;

   public wa(long var1, @NotNull Json var3, @NotNull c0 var4) {
      var1 = a ^ var1;
      long i = var1 ^ 101470741123896L;
      Intrinsics.checkNotNullParameter(var3, b<"t">(20901, 8786160549557884902L ^ var1));
      Intrinsics.checkNotNullParameter(var4, b<"t">(3942, 6999389663947393314L ^ var1));
      super(i, var3);
      this.q = var4;
      this.R = new File(y7.b(), b<"t">(8618, 7585550542093232099L ^ var1));
   }

   @NotNull
   @Override
   public File y() {
      return this.R;
   }

   @NotNull
   public final List F(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wa.txt]
   }

   public final void f(@NotNull List var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, b<"t">(15851, 5336863209703587500L ^ var2));
      this.e = var1;
   }

   @NotNull
   public final ng u(long var1) {
      var1 = a ^ var1;

      try {
         if (this.g != null) {
            return this.g;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 2247558104268457811L, var1);
      }

      Intrinsics.throwUninitializedPropertyAccessException(b<"t">(2046, 2734300948028008728L ^ var1));
      return null;
   }

   public final void v(@NotNull ng var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, b<"t">(14624, 4693739407749325436L ^ var2));
      this.g = var1;
   }

   @Override
   public void b(int param1, char param2, short param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wa.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/wa.txt]
   @Override
   public void m(long var1) {
      long i = var1 ^ 34498121686305L;
      Iterable iterable = this.F(i);
      Module[] a_71 = xm.a<"m">(3390045625920112232L, var1);
      boolean flag = false;
      Iterator iterator = iterable.iterator();
      Module[] a_7 = a_71;

      label38:
      while (iterator.hasNext()) {
         Object object = iterator.next();
         ng ngx = (ng)object;
         boolean flag1 = false;
         File file1 = new File(this.y(), ngx.X() + b<"t">(31370, 5604483334939370906L ^ var1));
         boolean flag2 = false;
         file1.createNewFile();
         File file2 = file1;
         Json json = this.D();
         ng ngx = ngx;
         flag2 = false;

         try {
            json.getSerializersModule();
            FilesKt.writeText$default(file2, json.encodeToString(ng.n.n(), ngx), null, 2, null);
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 3371123295587792555L, var1);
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
               throw xm.a<"m">(numberformatexception1, 3371123295587792555L, var1);
            }
         } while (var1 < 0L);

         return;
      }
   }

   static {
      long kx = a ^ 93005941344157L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(kx >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(kx << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[10];
      int i1 = 0;
      String s = "<encrypted string table #1 — raw/blobs/wa/1.txt>";
      int j1 = 872 /* encrypted table #0, raw/blobs/wa/0.txt */;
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
                     abyte2 = new byte[]{(byte)(kx >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(kx << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = -2659512710170954022L;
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
                     o = l1;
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

                  s = "\u00b8\u00ee:\u00e7Em\u0092\u00f0\u00ecF\u00f3\u00f2\u0019\u009d\u00c1\u0086\u0010\u007f\u00b5\u00ad\u00d5\u00f8\u00cd\u009fz\u00e2\u00b7\u00ea\u00cbn\u00a4\u00d19";
                  j1 = "\u00b8\u00ee:\u00e7Em\u0092\u00f0\u00ecF\u00f3\u00f2\u0019\u009d\u00c1\u0086\u0010\u007f\u00b5\u00ad\u00d5\u00f8\u00cd\u009fz\u00e2\u00b7\u00ea\u00cbn\u00a4\u00d19"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 12602;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])k.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wa", exception);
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
         throw new RuntimeException("su/catlean/wa" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
