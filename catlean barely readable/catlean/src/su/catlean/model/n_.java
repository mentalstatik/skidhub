package su.catlean.model;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.api.addon.feature.AddonAuraRotation;
import su.catlean.api.addon.feature.AddonCommand;
import su.catlean.api.addon.feature.AddonModule;
import su.catlean.api.addon.feature.AddonWidget;
import su.catlean.api.addon.registry.CatLeanRegistry;
import su.catlean.module.Module;
import su.catlean.module.misc.AddonModuleBridge;
import su.catlean.render.em;

final class n_ implements CatLeanRegistry {
   @NotNull
   public static final n_ Y;
   private static final long a = xf.a(726812872285490632L, 6463917572034483791L, MethodHandles.lookup().lookupClass()).a(158452253540227L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private n_() {
   }

   public void f(int var1, long var2, @NotNull Category var4) {
      long i = ((long)var1 << 32 | var2 << 32 >>> 32) ^ a;
      long j = i ^ 117610167894771L;
      Intrinsics.checkNotNullParameter(var4, a<"g">(11866, 3785429897385862443L ^ i));
      cb.Y.m(j, var4);
   }

   @Override
   public void registerModule(@NotNull AddonModule var1) {
      long i = a ^ 128714395431284L;
      long j1 = i ^ 127338128192293L;
      int j = (int)((i ^ 127338128192293L) >>> 32);
      int k = (int)((i ^ 127338128192293L) << 32 >>> 48);
      int l = (int)(j1 << 48 >>> 48);
      long i1 = i ^ 137351985439890L;
      Module[] a_71 = xm.a<"m">(9085954344271129911L, i);
      Intrinsics.checkNotNullParameter(var1, a<"g">(28557, 3086540698768444415L ^ i));
      Module[] a_7 = a_71;
      Sequence sequence = SequencesKt.flatMap(CollectionsKt.asSequence(cb.Y.Y()), n_::A);
      boolean flag = false;
      Iterator iterator = sequence.iterator();

      label41:
      while (true) {
         if (iterator.hasNext()) {
            Object object = iterator.next();
            a_71 = (Module[])object;

            while (true) {
               SubCategory subcategory1 = (SubCategory)a_71;
               boolean flag1 = false;
               if (!Intrinsics.areEqual(subcategory1.U(), var1.getCategoryId())) {
                  continue label41;
               }

               a_71 = (Module[])object;
               if (a_7 != null) {
                  break label41;
               }
            }
         }

         a_71 = null;
         break;
      }

      try {
         subcategory2 = (SubCategory)a_71;
         if ((SubCategory)a_71 == null) {
            throw new IllegalArgumentException(
               a<"g">(24869, 3031520289480443221L ^ i) + var1.getCategoryId() + a<"g">(30852, 8770169049986833661L ^ i) + var1.getId() + "'"
            );
         }
      } catch (IllegalArgumentException illegalargumentexception1) {
         throw xm.a<"m">(illegalargumentexception1, 9096412999742366048L, i);
      }

      SubCategory subcategory = subcategory2;

      try {
         cb.Y.F(i1, new AddonModuleBridge(var1, j, (char)k, subcategory, l));
         if (xm.a<"m">(9115164180201144629L, i) != 0) {
            xm.a<"m">(new Module[1], 9144408582051300138L, i);
         }
      } catch (IllegalArgumentException illegalargumentexception) {
         throw xm.a<"m">(illegalargumentexception, 9096412999742366048L, i);
      }
   }

   @Override
   public void registerCommand(@NotNull AddonCommand var1) {
      long i = a ^ 1047873573369L;
      long j = i ^ 95502576655374L;
      long k = i ^ 94464480202614L;
      Intrinsics.checkNotNullParameter(var1, a<"g">(7531, 8128197727270902173L ^ i));
      vc.r.c(new it(var1, k), j);
   }

   @Override
   public void registerWidget(@NotNull AddonWidget var1) {
      long i = a ^ 129984627756027L;
      long j = i ^ 132307397817603L;
      long k = i ^ 94524674286389L;
      Intrinsics.checkNotNullParameter(var1, a<"g">(6551, 3834841357927745378L ^ i));
      yu.s.p(k, new em(j, var1));
   }

   @Override
   public void registerAuraRotation(@NotNull AddonAuraRotation var1) {
      long i = a ^ 123497640991544L;
      long j = i ^ 86635679599308L;
      Intrinsics.checkNotNullParameter(var1, a<"g">(29931, 2379442170475199195L ^ i));
      u3.n.s(j, var1);
   }

   @Nullable
   public Category t(@NotNull String var1, long var2) {
      var2 = a ^ var2;
      Module[] a_71 = xm.a<"m">(4981511905617483265L, var2);
      Intrinsics.checkNotNullParameter(var1, a<"g">(22530, 540715511773136713L ^ var2));
      Module[] a_7 = a_71;
      Iterable iterable = cb.Y.Y();
      boolean flag = false;

      label27:
      for (Object object1 : iterable) {
         label25:
         while (true) {
            Object object = object1;
            object1 = object;

            do {
               Category category = (Category)object1;
               boolean flag1 = false;
               if (!Intrinsics.areEqual(category.s(), var1)) {
                  continue label27;
               }

               object1 = object;
               if (var2 <= 0L) {
                  continue label25;
               }
            } while (a_7 == null);

            return (Category)object;
         }
      }

      return (Category)null;
   }

   @Nullable
   public SubCategory m(int var1, long var2, @NotNull String var4) {
      long i = ((long)var1 << 32 | var2 << 32 >>> 32) ^ a;
      Module[] a_71 = xm.a<"m">(5231492063924820921L, i);
      Intrinsics.checkNotNullParameter(var4, a<"g">(12906, 6551214631296360604L ^ i));
      Sequence sequence = SequencesKt.flatMap(CollectionsKt.asSequence(cb.Y.Y()), n_::I);
      Module[] a_7 = a_71;
      boolean flag = false;

      label27:
      for (Object object1 : sequence) {
         label25:
         while (true) {
            Object object = object1;
            object1 = object;

            do {
               SubCategory subcategory = (SubCategory)object1;
               boolean flag1 = false;
               if (!Intrinsics.areEqual(subcategory.U(), var4)) {
                  continue label27;
               }

               object1 = object;
               if (var1 <= 0) {
                  continue label25;
               }
            } while (a_7 == null);

            return (SubCategory)object;
         }
      }

      return (SubCategory)null;
   }

   private static final Sequence A(Category var0) {
      long i = a ^ 28064601375752L;
      Intrinsics.checkNotNullParameter(var0, a<"g">(27544, 3584970116994972311L ^ i));
      return CollectionsKt.asSequence(var0.L());
   }

   private static final Sequence I(Category var0) {
      long i = a ^ 60918428363423L;
      Intrinsics.checkNotNullParameter(var0, a<"g">(14434, 2818836947238979575L ^ i));
      return CollectionsKt.asSequence(var0.L());
   }

   static {
      long i = a ^ 104216250448751L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[11];
      int k = 0;
      String s = "<encrypted string table #1 — raw/blobs/n_/1.txt>";
      int l = 829 /* encrypted table #0, raw/blobs/n_/0.txt */;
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
                     c = new String[11];
                     Y = new n_();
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

                  s = "\u00fd\u00b5\u00a2\u00fc0&T0F9\u00ed\u00c19\u00a9a\u00a98\u008chxY4\u00f2\u00ab\u0083\u00b7\u0091\u00b8\u00fb\u001a\u0011\u00aaJ\u00cc\u00b1\u00ed\u00fb\u00da`\u0003&\u008bX\u00bd\u0087\u00e7\u00ad\u00e5d\u00e5AI\u000b\u001b\u00f5O\u0016.\u00e0T+\u001fZI\u001c\u0082\u00156J\u0013\u0096\u00cf\u00ee";
                  l = "\u00fd\u00b5\u00a2\u00fc0&T0F9\u00ed\u00c19\u00a9a\u00a98\u008chxY4\u00f2\u00ab\u0083\u00b7\u0091\u00b8\u00fb\u001a\u0011\u00aaJ\u00cc\u00b1\u00ed\u00fb\u00da`\u0003&\u008bX\u00bd\u0087\u00e7\u00ad\u00e5d\u00e5AI\u000b\u001b\u00f5O\u0016.\u00e0T+\u001fZI\u001c\u0082\u00156J\u0013\u0096\u00cf\u00ee"
                     .length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 6965;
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
            throw new RuntimeException("su/catlean/n_", exception);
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
         throw new RuntimeException("su/catlean/n_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
