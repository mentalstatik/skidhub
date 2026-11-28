package su.catlean.setting;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EntityTypeListSetting extends Setting {
   private static final long b = xf.a(-742063581659612682L, 4712597257751715307L, MethodHandles.lookup().lookupClass()).a(36342353833445L);
   private static final String[] f;
   private static final String[] g;
   private static final Map k = new HashMap(13);
   private static final long[] m;
   private static final Integer[] n;
   private static final Map q;

   public EntityTypeListSetting(@NotNull String var1, @NotNull EntityTypeList var2, int var3, @Nullable Condition var4, int var5, char var6, @NotNull Function0 var7) {
      long i = ((long)var3 << 32 | (long)var5 << 48 >>> 32 | (long)var6 << 48 >>> 48) ^ b;
      long j = i ^ 92724240750058L;
      Intrinsics.checkNotNullParameter(var1, b<"m">(21321, 127146351026403460L ^ i));
      Intrinsics.checkNotNullParameter(var2, b<"m">(8098, 4561115566714401899L ^ i));
      Intrinsics.checkNotNullParameter(var7, b<"m">(19531, 8834580317670107015L ^ i));
      super(var1, var2, null, var4, var7, j, 4, null);
   }

   public EntityTypeListSetting(String var1, z_ var2, nl var3, long var4, Function0 var6, int var7, DefaultConstructorMarker var8) {
      var4 = b ^ var4;
      long l = var4 ^ 66008023753150L;
      int i = (int)((var4 ^ 66008023753150L) >>> 32);
      int j = (int)((var4 ^ 66008023753150L) << 32 >>> 48);
      int kx = (int)(l << 48 >>> 48);
      if ((var7 & 4) != 0) {
         var3 = null;
      }

      if ((var7 & d<"s">(10095, 1563140734964177618L ^ var4)) != 0) {
         var6 = EntityTypeListSetting::Z;
      }

      this(var1, var2, i, var3, j, (char)kx, var6);
   }

   @Override
   public void e(@NotNull String var1, long var2) {
      long i = var2 ^ 122572312976254L;
      Intrinsics.checkNotNullParameter(var1, b<"m">(25406, 8372126557408345598L ^ var2));
      Json json = Setting.J.W();
      boolean flag1 = false;
      json.getSerializersModule();
      Iterable iterable1 = json.decodeFromString(new ArrayListSerializer<>(StringSerializer.INSTANCE), var1);
      String[] astring1 = xm.a<"m">(-2473482028851426976L, var2);
      boolean flag = false;
      String[] astring = astring1;
      var arraylist = new ArrayList();
      boolean flag2 = false;
      boolean flag3 = false;
      Iterator iterator = iterable1.iterator();

      while (true) {
         if (iterator.hasNext()) {
            Object object = iterator.next();
            boolean flag4 = false;
            String s = (String)object;
            boolean flag5 = false;
            DefaultedRegistry defaultedregistry = BuiltInRegistries.ENTITY_TYPE;
            Intrinsics.checkNotNullExpressionValue(BuiltInRegistries.ENTITY_TYPE, b<"m">(8784, 1473012097163984017L ^ var2));
            Iterable iterable = (Iterable)defaultedregistry;
            boolean flag6 = false;
            if (astring != null) {
               break;
            }

            Iterator iterator1 = iterable.iterator();

            label43:
            while (true) {
               if (!iterator1.hasNext()) {
                  astring1 = null;
                  break;
               }

               astring1 = (String[])iterator1.next();

               while (true) {
                  Object object1 = astring1;
                  astring1 = (String[])object1;

                  while (true) {
                     EntityType entitytype = (EntityType)astring1;
                     boolean flag7 = false;
                     if (!Intrinsics.areEqual(entitytype.getDescriptionId(), s)) {
                        continue label43;
                     }

                     astring1 = (String[])object1;
                     if (var2 <= 0L) {
                        break;
                     }

                     if (astring == null) {
                        break label43;
                     }
                  }
               }
            }

            EntityType entitytype2 = (EntityType)astring1;
            if ((EntityType)astring1 != null) {
               EntityType entitytype1 = entitytype2;
               boolean flag8 = false;
               arraylist.add(entitytype1);
            }

            if (astring == null) {
               continue;
            }
         }

         if (var2 >= 0L) {
         }
         break;
      }

      List list = CollectionsKt.toMutableList(arraylist);
      this.f(new EntityTypeList(list, i));
   }

   @NotNull
   @Override
   public String toString() {
      long i = b ^ 43115639184625L;
      Json json = Setting.J.W();
      Iterable iterable = ((EntityTypeList)this.v()).M();
      boolean flag = false;
      String[] astring1 = xm.a<"m">(8101146850841011361L, i);
      Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, d<"s">(24552, 2416904808088614733L ^ i)));
      boolean flag1 = false;
      String[] astring = astring1;
      Iterator iterator = iterable.iterator();

      while (true) {
         if (iterator.hasNext()) {
            Object object = iterator.next();
            collection1 = collection;
            EntityType entitytype = (EntityType)object;
            if (astring != null) {
               break;
            }

            boolean flag2 = false;
            collection.add(entitytype.getDescriptionId());
            if (astring == null) {
               continue;
            }
         }

         collection1 = collection;
         break;
      }

      List list = (List)collection1;
      flag = false;
      json.getSerializersModule();
      return json.encodeToString(new ArrayListSerializer<>(StringSerializer.INSTANCE), list);
   }

   private static final boolean Z() {
      return true;
   }

   static {
      long i1 = b ^ 10386986325511L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int k1 = 0;
      String s1 = "\u00aa\u008e/I\u008bn>\u00b2\u00aeX\u0017\u00c9\u001c\u009f9\u00e6\u0010n\u00b9\u00ce#\u0017\u00b0\u0000!@\u00a9\u0093\u0004\u00a6%\u00e4\u00ad\u0010O\u0087\u00f2\u00d9\u009es\u00ef\"&U\u008f\u0092\u00b4\u00d5\u0091p";
      int l1 = "\u00aa\u008e/I\u008bn>\u00b2\u00aeX\u0017\u00c9\u001c\u009f9\u00e6\u0010n\u00b9\u00ce#\u0017\u00b0\u0000!@\u00a9\u0093\u0004\u00a6%\u00e4\u00ad\u0010O\u0087\u00f2\u00d9\u009es\u00ef\"&U\u008f\u0092\u00b4\u00d5\u0091p"
         .length();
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
                     f = astring;
                     g = new String[5];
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
                     String s = "\u00ce\u001d_{\u009a\u00a8\u00ad\u00f6\u00a1\u0011$\b\u0087\u00d9\u00b4\u00f4";
                     int kx = "\u00ce\u001d_{\u009a\u00a8\u00ad\u00f6\u00a1\u0011$\b\u0087\u00d9\u00b4\u00f4".length();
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

                     m = along;
                     n = new Integer[2];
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

                  s1 = "\u00b7@eqa\u0082\u00e5\u00fa,2l@\u0013\tu\u00b5\u0090F\u00be\u00aa\u0085\u00f8\u008c, \u00ca\u00f5\u00aa\u00ddr\u0082dH\u00c5\u00cc\u00a8\u00c6J\u000fA\u0007\u0011h\u00e5)aRyi\u00e05\u00f3\u001c\u00d4\u00b2F\u00b7";
                  l1 = "\u00b7@eqa\u0082\u00e5\u00fa,2l@\u0013\tu\u00b5\u0090F\u00be\u00aa\u0085\u00f8\u008c, \u00ca\u00f5\u00aa\u00ddr\u0082dH\u00c5\u00cc\u00a8\u00c6J\u000fA\u0007\u0011h\u00e5)aRyi\u00e05\u00f3\u001c\u00d4\u00b2F\u00b7"
                     .length();
                  c0 = 24;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            j2 = 0;
         }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 923;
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
            throw new RuntimeException("su/catlean/h1", exception);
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
         g[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[i];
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
         throw new RuntimeException("su/catlean/h1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 6204;
      if (n[i] == null) {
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
         long j = m[i];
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
            throw new RuntimeException("su/catlean/h1", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         n[i] = kx;
      }

      return n[i];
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
         throw new RuntimeException("su/catlean/h1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
