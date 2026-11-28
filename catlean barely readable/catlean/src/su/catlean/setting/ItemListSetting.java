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
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ItemListSetting extends Setting {
   private static final long b = xf.a(4151237142841018394L, 2778316001119567690L, MethodHandles.lookup().lookupClass()).a(143150136173815L);
   private static final String[] f;
   private static final String[] g;
   private static final Map k = new HashMap(13);
   private static final long[] m;
   private static final Integer[] n;
   private static final Map q;

   public ItemListSetting(@NotNull String var1, @NotNull ItemList var2, @Nullable Condition var3, long var4, @NotNull Function0 var6) {
      var4 = b ^ var4;
      long i = var4 ^ 96859301190989L;
      Intrinsics.checkNotNullParameter(var1, b<"p">(21388, 3271905272277638356L ^ var4));
      Intrinsics.checkNotNullParameter(var2, b<"p">(14247, 5812301302443407609L ^ var4));
      Intrinsics.checkNotNullParameter(var6, b<"p">(873, 5913368639578164278L ^ var4));
      super(var1, var2, null, var3, var6, i, 4, null);
   }

   public ItemListSetting(long var1, String var3, s4 var4, nl var5, Function0 var6, int var7, DefaultConstructorMarker var8) {
      var1 = b ^ var1;
      long i = var1 ^ 132602797780177L;
      if ((var7 & 4) != 0) {
         var5 = null;
      }

      if ((var7 & d<"e">(3083, 8070954466692661965L ^ var1)) != 0) {
         var6 = ItemListSetting::a;
      }

      this(var3, var4, var5, i, var6);
   }

   @Override
   public void e(@NotNull String var1, long var2) {
      long i = var2 ^ 41610950010183L;
      String[] astring1 = xm.a<"m">(-2473482028851426976L, var2);
      Intrinsics.checkNotNullParameter(var1, b<"p">(3288, 7627137301023800876L ^ var2));
      Json json = Setting.J.W();
      boolean flag1 = false;
      json.getSerializersModule();
      Iterable iterable1 = json.decodeFromString(new ArrayListSerializer<>(StringSerializer.INSTANCE), var1);
      boolean flag = false;
      var arraylist = new ArrayList();
      String[] astring = astring1;
      boolean flag2 = false;
      boolean flag3 = false;
      Iterator iterator = iterable1.iterator();

      while (true) {
         if (iterator.hasNext()) {
            Object object = iterator.next();
            boolean flag4 = false;
            String s = (String)object;
            boolean flag5 = false;
            DefaultedRegistry defaultedregistry = BuiltInRegistries.ITEM;
            Intrinsics.checkNotNullExpressionValue(BuiltInRegistries.ITEM, b<"p">(26636, 3741981731539344121L ^ var2));
            Iterable iterable = (Iterable)defaultedregistry;
            boolean flag6 = false;
            if (astring != null) {
               break;
            }

            Iterator iterator1 = iterable.iterator();

            label53:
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
                     Item item = (Item)astring1;
                     boolean flag7 = false;
                     if (!Intrinsics.areEqual(item.getDescriptionId(), s)) {
                        continue label53;
                     }

                     astring1 = (String[])object1;
                     if (var2 < 0L) {
                        break;
                     }

                     if (astring == null) {
                        break label53;
                     }
                  }
               }
            }

            Item item2 = (Item)astring1;
            if ((Item)astring1 != null) {
               Item item1 = item2;
               boolean flag8 = false;
               arraylist.add(item1);
            }

            if (astring == null) {
               continue;
            }
         }

         if (var2 > 0L) {
         }
         break;
      }

      List list = CollectionsKt.toMutableList(arraylist);
      this.f(new ItemList(i, list));
      int j = xm.a<"m">(-2564286151252139229L, var2);
      if (var2 > 0L) {
         if (j == 0) {
            return;
         }

         j = 3;
      }

      xm.a<"m">(new String[j], -2594047414798475372L, var2);
   }

   @NotNull
   @Override
   public String toString() {
      long i = b ^ 45336431194833L;
      Json json = Setting.J.W();
      String[] astring1 = xm.a<"m">(-7780181288637710133L, i);
      Iterable iterable = ((ItemList)this.v()).a();
      String[] astring = astring1;
      boolean flag = false;
      Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, d<"e">(19613, 8116412023467736235L ^ i)));
      boolean flag1 = false;
      Iterator iterator = iterable.iterator();

      while (true) {
         if (iterator.hasNext()) {
            Object object = iterator.next();
            collection1 = collection;
            Item item = (Item)object;
            if (astring != null) {
               break;
            }

            boolean flag2 = false;
            collection.add(item.getDescriptionId());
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

   private static final boolean a() {
      return true;
   }

   static {
      long i1 = b ^ 63312929940325L;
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
      String s1 = "\u0099\u008e\u00d5\u00cam%CT\u00b5\u00dc\u00a1\u00ca\u00e2\u00b7y\u00cc\u0010R\u0097\u00d4\u008bG\u00e6\u00d6m\u0084KO\u00ae\u00ee\u001a\u009a\u00bb\u0018\u00db?\u00fa\u000eV]_:G\u00cf;\u00e3=\u00e9\u000f\u00aew]\u0006\u00b1J\u00f7^\u00ee";
      int l1 = "\u0099\u008e\u00d5\u00cam%CT\u00b5\u00dc\u00a1\u00ca\u00e2\u00b7y\u00cc\u0010R\u0097\u00d4\u008bG\u00e6\u00d6m\u0084KO\u00ae\u00ee\u001a\u009a\u00bb\u0018\u00db?\u00fa\u000eV]_:G\u00cf;\u00e3=\u00e9\u000f\u00aew]\u0006\u00b1J\u00f7^\u00ee"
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
                     String s = "\u00b1\u00a8\t\u000f\u00a9i\u00d5~\n\\\u00d1@\u00b1pbL";
                     int kx = "\u00b1\u00a8\t\u000f\u00a9i\u00d5~\n\\\u00d1@\u00b1pbL".length();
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

                  s1 = "\u00a0\u00db\u001e\u00b9\u00d9c?x*\u0007\u0091\u00ef\u0019 \u0087\u0019\u0010\u0016^s\u008d\u00a9\u00ca\u00d3<\u00c0\u00d2A\u00f7_J\u00b2\u0091";
                  l1 = "\u00a0\u00db\u001e\u00b9\u00d9c?x*\u0007\u0091\u00ef\u0019 \u0087\u0019\u0010\u0016^s\u008d\u00a9\u00ca\u00d3<\u00c0\u00d2A\u00f7_J\u00b2\u0091"
                     .length();
                  c0 = 16;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 28589;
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
            throw new RuntimeException("su/catlean/h_", exception);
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
         throw new RuntimeException("su/catlean/h_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 9412;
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
            throw new RuntimeException("su/catlean/h_", exception);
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
         throw new RuntimeException("su/catlean/h_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
