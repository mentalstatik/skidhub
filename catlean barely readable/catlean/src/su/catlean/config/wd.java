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
import su.catlean.net.su;

public final class wd extends wb {
   @NotNull
   private final c0 s;
   @NotNull
   private final File d;
   public t4 R;
   public List a;
   private static final long c = xf.a(954008158088333945L, 98312782159306464L, MethodHandles.lookup().lookupClass()).a(32396683415970L);
   private static final String[] e;
   private static final String[] g;
   private static final Map k = new HashMap(13);
   private static final long[] o;
   private static final Integer[] p;
   private static final Map q;

   public wd(byte var1, @NotNull Json var2, @NotNull c0 var3, long var4) {
      long i = ((long)var1 << 56 | var4 << 8 >>> 8) ^ c;
      long j = i ^ 82924626408198L;
      Intrinsics.checkNotNullParameter(var2, b<"g">(15159, 2738699233491988974L ^ i));
      Intrinsics.checkNotNullParameter(var3, b<"g">(18779, 2204271247199454092L ^ i));
      super(j, var2);
      this.s = var3;
      this.d = new File(y7.b(), b<"g">(26387, 1640341831720463816L ^ i));
   }

   @NotNull
   @Override
   public File y() {
      return this.d;
   }

   @NotNull
   public final t4 F(long var1) {
      var1 = c ^ var1;

      try {
         if (this.R != null) {
            return this.R;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 4014121827307013130L, var1);
      }

      Intrinsics.throwUninitializedPropertyAccessException(b<"g">(30884, 1062119925512393524L ^ var1));
      return null;
   }

   public final void x(long var1, @NotNull t4 var3) {
      var1 = c ^ var1;
      Intrinsics.checkNotNullParameter(var3, b<"g">(7387, 837515778726771215L ^ var1));
      this.R = var3;
   }

   @NotNull
   public final List q(long var1) {
      var1 = c ^ var1;

      try {
         if (this.a != null) {
            return this.a;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -8652987224538188715L, var1);
      }

      Intrinsics.throwUninitializedPropertyAccessException(b<"g">(12821, 1740391613027953108L ^ var1));
      return null;
   }

   public final void G(@NotNull List var1, long var2) {
      var2 = c ^ var2;
      Intrinsics.checkNotNullParameter(var1, b<"g">(22131, 4279463064606670694L ^ var2));
      this.a = var1;
   }

   @Override
   public void b(int param1, char param2, short param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wd.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/wd.txt]
   @Override
   public void m(long var1) {
      long i = var1 ^ 103683821163325L;
      Module[] a_71 = xm.a<"m">(3390045625920112232L, var1);
      Iterable iterable = this.q(i);
      Module[] a_7 = a_71;
      boolean flag = false;

      label38:
      for (Object object : iterable) {
         t4 t4x = (t4)object;
         boolean flag1 = false;
         File file1 = new File(this.y(), t4x.N() + b<"g">(28117, 8695895122238594663L ^ var1));
         boolean flag2 = false;
         file1.createNewFile();
         File file2 = file1;
         Json json = this.D();
         t4 t4x = t4x;
         flag2 = false;

         try {
            json.getSerializersModule();
            FilesKt.writeText$default(file2, json.encodeToString(t4.w.k(), t4x), null, 2, null);
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 3428786123708292138L, var1);
         }

         do {
            try {
               a_71 = a_7;
               if (var1 > 0L) {
                  if (a_7 != null) {
                     return;
                  }

                  a_71 = a_7;
               }

               if (a_71 == null) {
                  continue label38;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 3428786123708292138L, var1);
            }
         } while (var1 < 0L);

         return;
      }
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/wd.txt]
   public final void b(char var1, @NotNull List var2, @NotNull String var3, long var4) {
      long i = ((long)var1 << 48 | var4 << 16 >>> 16) ^ c;
      long j2 = i ^ 108650237455645L;
      int j = (int)((i ^ 108650237455645L) >>> 48);
      int kx = (int)((i ^ 108650237455645L) << 16 >>> 48);
      int l = (int)(j2 << 32 >>> 32);
      int i1 = (int)((i ^ 138006921320444L) >>> 48);
      long j1 = (i ^ 138006921320444L) << 16 >>> 16;
      long k1 = i ^ 97972844606578L;
      long l1 = i ^ 73212699228762L;
      long i2 = i ^ 94207442133904L;
      Intrinsics.checkNotNullParameter(var2, b<"g">(15394, 9163427145538961211L ^ i));
      Intrinsics.checkNotNullParameter(var3, b<"g">(29836, 8207326375222720413L ^ i));
      Module[] a_71 = xm.a<"m">(-2330938899383306555L, i);
      Iterable iterable1 = this.q(i2);
      Module[] a_7 = a_71;
      boolean flag = false;
      Iterator iterator = iterable1.iterator();

      label83:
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
               t4 t4xx = (t4)a_71;
               boolean flag1 = false;
               if (!Intrinsics.areEqual(t4xx.N(), var3)) {
                  continue label83;
               }

               a_71 = (Module[])object;
               if (var4 < 0L) {
                  break;
               }

               if (a_7 == null) {
                  break label83;
               }
            }
         }
      }

      try {
         t4 = (t4)a_71;
         if (var1 >= 0 && (t4)a_71 == null) {
            t4 = new t4(var3, (char)i1, null, 2, null, j1);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2362009144696755065L, i);
      }

      t4 t4x = t4;
      Iterable iterable = var2;
      boolean flag6 = false;
      var arraylist2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, d<"g">(30694, 2849490064964067885L ^ i)));
      boolean flag7 = false;
      Iterator iterator2 = iterable.iterator();

      label62:
      while (true) {
         if (iterator2.hasNext()) {
            Object object2 = iterator2.next();
            ed ed = (ed)object2;
            ArrayList arraylist1 = arraylist2;
            boolean flag2 = false;
            Iterable iterable2 = ed.o();
            String sx = ed.U();
            boolean flag3 = false;
            Iterable iterable3 = iterable2;
            var arraylist = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, d<"g">(22953, 169022554501319779L ^ i)));
            boolean flag4 = false;
            a_71 = a_7;

            label57:
            while (true) {
               if (a_71 != null) {
                  return;
               }

               Iterator iterator1 = iterable3.iterator();

               while (true) {
                  if (iterator1.hasNext()) {
                     a_71 = (Module[])iterator1.next();
                  } else {
                     List list = arraylist;
                     arraylist1.add(new oe(sx, (short)j, list, (char)kx, l));
                     a_71 = a_7;
                     if (var1 >= 0) {
                        break label57;
                     }
                  }

                  while (true) {
                     Object object1 = a_71;
                     Setting hs = (Setting)object1;
                     boolean flag5 = false;
                     arraylist.add(new s7(l1, hs.J(), hs.toString()));
                     if (a_7 != null) {
                        continue label62;
                     }

                     a_71 = a_7;
                     if (var4 < 0L) {
                        continue label57;
                     }

                     if (a_7 == null) {
                        break;
                     }

                     List list1 = arraylist;
                     arraylist1.add(new oe(sx, (short)j, list1, (char)kx, l));
                     a_71 = a_7;
                     if (var1 >= 0) {
                        break label57;
                     }
                  }
               }
            }

            if (a_71 == null) {
               continue;
            }
         }

         t4x.d(arraylist2, k1);
         this.q(i2).removeIf(wd::y);
         this.q(i2).add(t4x);
         if (var4 > 0L) {
         }
         break;
      }
   }

   private static final boolean c(String var0, t4 var1) {
      long i = c ^ 138656351563246L;
      Intrinsics.checkNotNullParameter(var1, b<"g">(5625, 4796397096415813312L ^ i));
      return Intrinsics.areEqual(var1.N(), var0);
   }

   private static final boolean y(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long i1 = c ^ 7984163096885L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[13];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/wd/1.txt>";
      int l1 = 1187 /* encrypted table #0, raw/blobs/wd/0.txt */;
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
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     e = astring;
                     g = new String[13];
                     q = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int j = 0;
                     String sx = "\u00b5\u00dbD\u0088o\u0015\u0084\u00f4\u0011\u00e0\u009a\u001a\u00ed\u008e9\u0083";
                     int kx = "\u00b5\u00dbD\u0088o\u0015\u0084\u00f4\u0011\u00e0\u009a\u001a\u00ed\u008e9\u0083".length();
                     byte b0 = 0;

                     do {
                        j2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(j2, b0).getBytes("ISO-8859-1");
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

                     o = along;
                     p = new Integer[2];
                     return;
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label45;
                  }

                  s1 = "\u00c8\u001b\u00b2\u00bdn(zVn\u00bd\u001a\u00f2\u001fkFv\u0010\u00e4<Z\u009bA\u00f7\u00e6\u00d0\"\u00f7\u00a2\u008b\u009a\u00aa\u00e7>";
                  l1 = "\u00c8\u001b\u00b2\u00bdn(zVn\u00bd\u001a\u00f2\u001fkFv\u0010\u00e4<Z\u009bA\u00f7\u00e6\u00d0\"\u00f7\u00a2\u008b\u009a\u00aa\u00e7>"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 7572;
      if (g[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])k.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wd", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = e[i].getBytes("ISO-8859-1");
         g[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[i];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String sx = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/wd" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 2884;
      if (p[i] == null) {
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
         long j = o[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])q.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               q.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wd", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         p[i] = kx;
      }

      return p[i];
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
         throw new RuntimeException("su/catlean/wd" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
