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
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BlockListSetting extends Setting {
   private static String[] n;
   private static final long b = xf.a(2686779038341004378L, -9198408671150083427L, MethodHandles.lookup().lookupClass()).a(29505729644638L);
   private static final String[] f;
   private static final String[] g;
   private static final Map k = new HashMap(13);
   private static final long[] m;
   private static final Integer[] q;
   private static final Map t;

   public BlockListSetting(byte var1, @NotNull String var2, long var3, @NotNull BlockList var5, @Nullable Condition var6, @NotNull Function0 var7) {
      long i = ((long)var1 << 56 | var3 << 8 >>> 8) ^ b;
      long j = i ^ 11961490411819L;
      Intrinsics.checkNotNullParameter(var2, b<"b">(13893, 3925887051080264200L ^ i));
      Intrinsics.checkNotNullParameter(var5, b<"b">(21752, 8789568977127246006L ^ i));
      Intrinsics.checkNotNullParameter(var7, b<"b">(28781, 4260206358884199458L ^ i));
      super(var2, var5, null, var6, var7, j, 4, null);
   }

   public BlockListSetting(String var1, yt var2, nl var3, long var4, Function0 var6, int var7, DefaultConstructorMarker var8) {
      var4 = b ^ var4;
      int i = (int)((var4 ^ 74012931009096L) >>> 56);
      long j = (var4 ^ 74012931009096L) << 8 >>> 8;
      if ((var7 & 4) != 0) {
         var3 = null;
      }

      if ((var7 & d<"i">(18524, 3784236619005005598L ^ var4)) != 0) {
         var6 = BlockListSetting::C;
      }

      this((byte)i, var1, j, var2, var3, var6);
   }

   @Override
   public void e(@NotNull String var1, long var2) {
      int i = (int)((var2 ^ 67858488386892L) >>> 48);
      long j = (var2 ^ 67858488386892L) << 16 >>> 16;
      String[] astring1 = xm.a<"m">(-2473482028851426976L, var2);
      Intrinsics.checkNotNullParameter(var1, b<"b">(18066, 7147028812750744342L ^ var2));
      Json json = Setting.J.W();
      boolean flag1 = false;
      json.getSerializersModule();
      Iterable iterable1 = json.decodeFromString(new ArrayListSerializer<>(StringSerializer.INSTANCE), var1);
      boolean flag = false;
      String[] astring = astring1;
      var arraylist = new ArrayList();
      boolean flag2 = false;
      boolean flag3 = false;

      label56:
      for (Object object : iterable1) {
         boolean flag4 = false;
         String s = (String)object;
         boolean flag5 = false;
         DefaultedRegistry defaultedregistry = BuiltInRegistries.BLOCK;
         Intrinsics.checkNotNullExpressionValue(BuiltInRegistries.BLOCK, b<"b">(26036, 6556617793189890102L ^ var2));
         Iterable iterable = (Iterable)defaultedregistry;
         boolean flag8 = false;

         while (astring == null) {
            Iterator iterator = iterable.iterator();

            label48:
            while (true) {
               if (!iterator.hasNext()) {
                  astring1 = null;
                  break;
               }

               astring1 = (String[])iterator.next();

               while (true) {
                  Object object1 = astring1;
                  astring1 = (String[])object1;

                  while (true) {
                     Block block = (Block)astring1;
                     boolean flag6 = false;
                     if (!Intrinsics.areEqual(block.getDescriptionId(), s)) {
                        continue label48;
                     }

                     astring1 = (String[])object1;
                     if (var2 < 0L) {
                        break;
                     }

                     if (astring == null) {
                        break label48;
                     }
                  }
               }
            }

            Block block2 = (Block)astring1;
            if ((Block)astring1 != null) {
               Block block1 = block2;
               boolean flag7 = false;
               arraylist.add(block1);
            }

            if (astring == null) {
               continue label56;
            }

            int kx = xm.a<"m">(-2564286151252139229L, var2);
            kx++;
            if (var2 >= 0L) {
               xm.a<"m">(kx, -2565266671358290574L, var2);
               break label56;
            }
         }
         break;
      }

      List list = CollectionsKt.toMutableList(arraylist);
      this.f(new BlockList((short)i, list, j));
   }

   @NotNull
   @Override
   public String toString() {
      long i = b ^ 50316736169159L;
      String[] astring1 = xm.a<"m">(5633515646134524642L, i);
      Json json = Setting.J.W();
      String[] astring = astring1;
      Iterable iterable = ((BlockList)this.v()).W();
      boolean flag = false;
      Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, d<"i">(7172, 3974998525080754527L ^ i)));
      boolean flag1 = false;
      Iterator iterator = iterable.iterator();

      while (true) {
         if (iterator.hasNext()) {
            Object object = iterator.next();
            collection1 = collection;
            Block block = (Block)object;
            if (astring != null) {
               break;
            }

            boolean flag2 = false;
            collection.add(block.getDescriptionId());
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

   private static final boolean C() {
      return true;
   }

   public static void i(String[] var0) {
      n = var0;
   }

   public static String[] n() {
      return n;
   }

   static {
      long l1 = b ^ 48535582029804L;
      xm.a<"m">(null, -286284976061606929L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j1 = 0;
      String s1 = "4:`7\u0088\u00cb%\u00bd\u00cb\u008aj\u00a2\u008fX\u00e7u=\u00a0\u00fe\u00a2\u0013*6\u00c0\u00a3\u00d2\u00f8*\u00a5\u00d5V`\u0010x\u0088o\u001as\u0012\u00f9\u00b7\u00851A\u00f9#a\u0006\u000e\u0010\u00dcR\t-t\u00d3\u00b7L\u00f6\u00ee\u0080\u00074j\u00bd\u00c0";
      int k1 = "4:`7\u0088\u00cb%\u00bd\u00cb\u008aj\u00a2\u008fX\u00e7u=\u00a0\u00fe\u00a2\u0013*6\u00c0\u00a3\u00d2\u00f8*\u00a5\u00d5V`\u0010x\u0088o\u001as\u0012\u00f9\u00b7\u00851A\u00f9#a\u0006\u000e\u0010\u00dcR\t-t\u00d3\u00b7L\u00f6\u00ee\u0080\u00074j\u00bd\u00c0"
         .length();
      char c0 = ' ';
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
                     f = astring;
                     g = new String[5];
                     t = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int j = 0;
                     String s = "\u008c\u001b\u00cfx\u00ecx\u00e2\u00d9\u00ef\u00d5`\u00bc\u00e3\u00fe\u0001\u00a9";
                     int kx = "\u008c\u001b\u00cfx\u00ecx\u00e2\u00d9\u00ef\u00d5`\u00bc\u00e3\u00fe\u0001\u00a9".length();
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
                     q = new Integer[2];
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

                  s1 = "\u00fd^q\u00d5D\b\u00e3\"k\u0082\u00869\u00d3,S\u008b\u0010\u00a6\u0001\u00bd\u00a7\u009c\u0018\u00b9\u00c0\u00b2\u0006\u00f0b%V\u0010\u00e0";
                  k1 = "\u00fd^q\u00d5D\b\u00e3\"k\u0082\u00869\u00d3,S\u008b\u0010\u00a6\u0001\u00bd\u00a7\u009c\u0018\u00b9\u00c0\u00b2\u0006\u00f0b%V\u0010\u00e0"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 28889;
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
            throw new RuntimeException("su/catlean/hn", exception);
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
         throw new RuntimeException("su/catlean/hn" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 2944;
      if (q[i] == null) {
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
         Object[] aobject = (Object[])t.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               t.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/hn", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         q[i] = kx;
      }

      return q[i];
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
         throw new RuntimeException("su/catlean/hn" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
