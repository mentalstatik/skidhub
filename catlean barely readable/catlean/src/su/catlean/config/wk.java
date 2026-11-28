package su.catlean.config;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import su.catlean.model.g;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class wk extends wb {
   @NotNull
   private final c0 g;
   @NotNull
   private final File r;
   public List V;
   public lm S;
   private static String[] T;
   private static final long a = xf.a(-3899978061736988459L, 3032874555278491033L, MethodHandles.lookup().lookupClass()).a(111235908921311L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] k;
   private static final Integer[] o;
   private static final Map p;

   public wk(long var1, @NotNull Json var3, @NotNull c0 var4) {
      var1 = a ^ var1;
      long i = var1 ^ 136576349665723L;
      Intrinsics.checkNotNullParameter(var3, b<"g">(21201, 7276359886641268338L ^ var1));
      Intrinsics.checkNotNullParameter(var4, b<"g">(2213, 4467679156507761675L ^ var1));
      super(i, var3);
      this.g = var4;
      this.r = new File(y7.b(), b<"g">(8641, 996475083514836328L ^ var1));
   }

   @NotNull
   @Override
   public File y() {
      return this.r;
   }

   @NotNull
   public final List s(long var1) {
      var1 = a ^ var1;

      try {
         if (this.V != null) {
            return this.V;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2924205537331139826L, var1);
      }

      Intrinsics.throwUninitializedPropertyAccessException(b<"g">(13448, 4969478509518924785L ^ var1));
      return null;
   }

   public final void u(long var1, @NotNull List var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, b<"g">(21420, 5252440722251621269L ^ var1));
      this.V = var3;
   }

   @NotNull
   public final lm Y(long var1) {
      var1 = a ^ var1;

      try {
         if (this.S != null) {
            return this.S;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 2088304039914266782L, var1);
      }

      Intrinsics.throwUninitializedPropertyAccessException(b<"g">(20467, 1686349695229926160L ^ var1));
      return null;
   }

   public final void o(long var1, @NotNull lm var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, b<"g">(4176, 4402991567037764755L ^ var1));
      this.S = var3;
   }

   @Override
   public void b(int param1, char param2, short param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wk.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/wk.txt]
   @Override
   public void m(long var1) {
      long i = var1 ^ 23227718893613L;
      Module[] a_71 = xm.a<"m">(3390045625920112232L, var1);
      Iterable iterable = this.s(i);
      Module[] a_7 = a_71;
      boolean flag = false;

      label38:
      for (Object object : iterable) {
         lm lmx = (lm)object;
         boolean flag1 = false;
         File file1 = new File(this.y(), lmx.D() + b<"g">(3840, 8987330980427753588L ^ var1));
         boolean flag2 = false;
         file1.createNewFile();
         File file2 = file1;
         Json json = this.D();
         lm lmx = lmx;
         flag2 = false;

         try {
            json.getSerializersModule();
            FilesKt.writeText$default(file2, json.encodeToString(lm.a.P(), lmx), null, 2, null);
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 3414693837660640006L, var1);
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
               throw xm.a<"m">(numberformatexception1, 3414693837660640006L, var1);
            }
         } while (var1 <= 0L);

         return;
      }
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/wk.txt]
   public final void U(long var1, @NotNull List var3, @NotNull String var4) {
      var1 = a ^ var1;
      long i = var1 ^ 113747881729138L;
      long i2 = var1 ^ 58300965792421L;
      int j = (int)((var1 ^ 58300965792421L) >>> 48);
      int kx = (int)((var1 ^ 58300965792421L) << 16 >>> 48);
      int l = (int)(i2 << 32 >>> 32);
      long i1 = var1 ^ 16881046394641L;
      long j1 = var1 ^ 23370837786082L;
      long k1 = var1 ^ 80358321239864L;
      Intrinsics.checkNotNullParameter(var3, b<"g">(3022, 5332597506425510828L ^ var1));
      Module[] a_71 = xm.a<"m">(1737968055038505341L, var1);
      Intrinsics.checkNotNullParameter(var4, b<"g">(15013, 1903049850835266240L ^ var1));
      Iterable iterable1 = this.s(k1);
      Module[] a_7 = a_71;
      boolean flag = false;
      Iterator iterator = iterable1.iterator();

      label100:
      while (true) {
         if (!iterator.hasNext()) {
            a_71 = null;
            break;
         }

         a_71 = (Module[])iterator.next();

         while (true) {
            Object object = a_71;
            a_71 = (Module[])object;

            while (true) {
               lm lmx = (lm)a_71;
               boolean flag1 = false;
               if (!Intrinsics.areEqual(lmx.D(), var4)) {
                  continue label100;
               }

               a_71 = (Module[])object;
               if (var1 < 0L) {
                  break;
               }

               if (a_7 == null) {
                  break label100;
               }
            }
         }
      }

      try {
         lmxx = (lm)a_71;
         if (var1 >= 0L && (lm)a_71 == null) {
            lmxx = new lm(i, var4, null, 2, null);
         }
      } catch (NumberFormatException numberformatexception1) {
         throw xm.a<"m">(numberformatexception1, 1762651012996555795L, var1);
      }

      lm lmx = lmxx;
      Iterable iterable = var3;
      boolean flag6 = false;
      var arraylist2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, d<"c">(15139, 5004000924620718137L ^ var1)));
      boolean flag7 = false;
      Iterator iterator2 = iterable.iterator();

      label79:
      while (true) {
         if (iterator2.hasNext()) {
            Object object2 = iterator2.next();
            Module _7 = (Module)object2;
            ArrayList arraylist1 = arraylist2;
            boolean flag2 = false;
            Iterable iterable2 = _7.o();
            String s = _7.g();
            boolean flag3 = false;
            Iterable iterable3 = iterable2;
            var arraylist = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, d<"c">(8268, 919346295028063063L ^ var1)));
            boolean flag4 = false;
            if (var1 < 0L) {
               break;
            }

            a_71 = a_7;

            label74:
            while (true) {
               if (a_71 != null) {
                  break label79;
               }

               Iterator iterator1 = iterable3.iterator();

               while (true) {
                  if (iterator1.hasNext()) {
                     a_71 = (Module[])iterator1.next();
                  } else {
                     List list = arraylist;
                     arraylist1.add(new oe(s, (short)j, list, (char)kx, l));
                     a_71 = a_7;
                     if (var1 >= 0L) {
                        break label74;
                     }
                  }

                  while (true) {
                     Object object1 = a_71;
                     Setting hs = (Setting)object1;
                     boolean flag5 = false;
                     arraylist.add(new s7(j1, hs.J(), hs.toString()));
                     if (a_7 != null) {
                        continue label79;
                     }

                     a_71 = a_7;
                     if (var1 < 0L) {
                        continue label74;
                     }

                     if (a_7 == null) {
                        break;
                     }

                     List list1 = arraylist;
                     arraylist1.add(new oe(s, (short)j, list1, (char)kx, l));
                     a_71 = a_7;
                     if (var1 >= 0L) {
                        break label74;
                     }
                  }
               }
            }

            if (a_71 == null) {
               continue;
            }
         }

         lmx.a(i1, arraylist2);
         this.s(k1).removeIf(wk::V);
         this.s(k1).add(lmx);
         if (var1 > 0L) {
         }
         break;
      }

      try {
         int l1 = xm.a<"m">(1800440890683010791L, var1);
         if (var1 > 0L) {
            if (l1 != 0) {
               return;
            }

            l1 = 1;
         }

         xm.a<"m">(new Module[l1], 1735282731703198722L, var1);
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1762651012996555795L, var1);
      }
   }

   private static final boolean e(String var0, lm var1) {
      long i = a ^ 67251928533296L;
      Intrinsics.checkNotNullParameter(var1, b<"g">(30582, 3042436789695467320L ^ i));
      return Intrinsics.areEqual(var1.D(), var0);
   }

   private static final boolean V(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   public static void e(String[] var0) {
      T = var0;
   }

   public static String[] l() {
      return T;
   }

   static {
      long l1 = a ^ 122698593762949L;
      String[] astring1 = new String[1];
      xm.a<"m">(astring1, -8706096675182225034L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[13];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/wk/1.txt>";
      int k1 = 1107 /* encrypted table #0, raw/blobs/wk/0.txt */;
      char c0 = 16;
      int i2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int j2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (j2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     c = astring;
                     d = new String[13];
                     p = new HashMap(13);
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int j = 0;
                     String s = "\u00f7\u00eb\\\u00af3\u00dcY\u001c=aY\bv\u00b3\u0012\u00aa";
                     int kx = "\u00f7\u00eb\\\u00af3\u00dcY\u001c=aY\bv\u00b3\u0012\u00aa".length();
                     byte b0 = 0;

                     do {
                        j2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j2, b0).getBytes("ISO-8859-1");
                        j2 = j++;
                        long l = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte[] abyte1 = cipher.doFinal(
                           new byte[]{
                              (byte)(l >>> 56),
                              (byte)(l >>> 48),
                              (byte)(l >>> 40),
                              (byte)(l >>> 32),
                              (byte)(l >>> 24),
                              (byte)(l >>> 16),
                              (byte)(l >>> 8),
                              (byte)l
                           }
                        );
                        long k2 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b1 = -1;
                        along[j2] = k2;
                     } while (b0 < kx);

                     k = along;
                     o = new Integer[2];
                     return;
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label45;
                  }

                  s1 = "u5E\u008ewZ\u00a9/\u009d\u00a4&S\u008a\u0010\u0014\u00bc\u0010\u00bfR\u00aa\u00a6\u009cv\u0096\u00a0a\u00ddk]\u00a9E\u00be\u009d";
                  k1 = "u5E\u008ewZ\u00a9/\u009d\u00a4&S\u008a\u0010\u0014\u00bc\u0010\u00bfR\u00aa\u00a6\u009cv\u0096\u00a0a\u00ddk]\u00a9E\u00be\u009d"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            j2 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 18768;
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
            throw new RuntimeException("su/catlean/wk", exception);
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
         throw new RuntimeException("su/catlean/wk" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 8748;
      if (o[i] == null) {
         byte[] abyte = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long j = k[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])p.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wk", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         o[i] = kx;
      }

      return o[i];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int kx = d(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/wk" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
