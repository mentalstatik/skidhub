package su.catlean.net;

import com.mojang.brigadier.Message;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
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
import java.util.concurrent.CompletableFuture;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import su.catlean.model.kx;

public final class kg implements ArgumentType {
   @NotNull
   public static final kx u;
   private static final long a = xf.a(-8466766539729746751L, -3052489682314671114L, MethodHandles.lookup().lookupClass()).a(21498078832032L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final long h;

   public kg() {
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/kg.txt]
   @NotNull
   public String Q(long var1, @NotNull StringReader var3) throws CommandSyntaxException {
      var1 = a ^ var1;
      long i = var1 ^ 77066538384965L;
      Intrinsics.checkNotNullParameter(var3, a<"p">(4867, 6102230841195170433L ^ var1));
      String s1 = var3.readString();
      Intrinsics.checkNotNullExpressionValue(s1, a<"p">(25268, 268272061362731826L ^ var1));
      String s = s1;
      Iterable iterable = un.W.Q().s(i);
      int k = xm.a<"m">(-3345678214113290938L, var1);
      boolean flag = false;
      int j = k;
      var arraylist = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, b<"n">(18706, 8533433341907465830L ^ var1)));
      boolean flag1 = false;
      Iterator iterator = iterable.iterator();

      label42:
      while (true) {
         if (iterator.hasNext()) {
            Object object = iterator.next();
            lm lm = (lm)object;
            ArrayList arraylist1 = arraylist;
            boolean flag2 = false;

            try {
               s1 = lm.D();
               if (var1 <= 0L) {
                  return s1;
               }

               arraylist1.add(s1);
            } catch (CommandSyntaxException commandsyntaxexception1) {
               throw xm.a<"m">(commandsyntaxexception1, -3334199783133767894L, var1);
            }

            do {
               try {
                  if (j == 0) {
                     return s;
                  }

                  if (j != 0) {
                     continue label42;
                  }
               } catch (CommandSyntaxException commandsyntaxexception2) {
                  throw xm.a<"m">(commandsyntaxexception2, -3334199783133767894L, var1);
               }
            } while (var1 < 0L);
         }

         try {
            if (!arraylist.contains(s)) {
               CommandSyntaxException commandsyntaxexception3 = new DynamicCommandExceptionType(kg::f).create(s);
               Intrinsics.checkNotNullExpressionValue(commandsyntaxexception3, a<"p">(26091, 336616719403711596L ^ var1));
               throw (Throwable)commandsyntaxexception3;
            }

            return s;
         } catch (CommandSyntaxException commandsyntaxexception) {
            throw xm.a<"m">(commandsyntaxexception, -3334199783133767894L, var1);
         }
      }
   }

   @NotNull
   public CompletableFuture listSuggestions(@NotNull CommandContext var1, @NotNull SuggestionsBuilder var2) {
      long i = a ^ 136453423473413L;
      long j = i ^ 78421294337871L;
      Intrinsics.checkNotNullParameter(var1, a<"p">(29753, 2995878713803758775L ^ i));
      int l = xm.a<"m">(6961371119135958092L, i);
      Intrinsics.checkNotNullParameter(var2, a<"p">(27195, 1997826166278439601L ^ i));
      int k = l;
      Iterable iterable = un.W.Q().s(j);
      boolean flag = false;
      var arraylist = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, b<"n">(18706, 8533434176964052844L ^ i)));
      boolean flag1 = false;
      Iterator iterator = iterable.iterator();

      while (true) {
         if (iterator.hasNext()) {
            Object object = iterator.next();
            object1 = arraylist;
            lm lm = (lm)object;
            if (k == 0) {
               break;
            }

            boolean flag2 = false;
            arraylist.add(lm.D());
            if (k != 0) {
               continue;
            }
         }

         object1 = arraylist;
         break;
      }

      CompletableFuture completablefuture = SharedSuggestionProvider.suggest((Iterable)object1, var2);
      Intrinsics.checkNotNullExpressionValue(completablefuture, a<"p">(22526, 2003323666729500535L ^ i));
      return completablefuture;
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/kg.txt]
   @NotNull
   public List S(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 18016313391324L;
      Iterable iterable = un.W.Q().s(i);
      int k = xm.a<"m">(-7511826248618650855L, var1);
      boolean flag = false;
      Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, b<"n">(6652, 2521569057595940880L ^ var1)));
      boolean flag1 = false;
      Iterator iterator = iterable.iterator();
      int j = k;

      label22:
      while (true) {
         if (iterator.hasNext()) {
            object1 = iterator.next();
         } else {
            object1 = collection;
            if (var1 > 0L) {
               break;
            }
         }

         while (true) {
            Object object = object1;
            object1 = collection;
            lm lm = (lm)object;
            if (j != 0) {
               break label22;
            }

            boolean flag2 = false;
            collection.add(lm.D());
            if (j == 0) {
               break;
            }

            object1 = collection;
            if (var1 > 0L) {
               break label22;
            }
         }
      }

      List list = ((List)object1).stream().limit(h).toList();
      Intrinsics.checkNotNullExpressionValue(list, a<"p">(5452, 2251665255008619092L ^ var1));
      return list;
   }

   private static final Message f(Object var0) {
      long i = a ^ 94457208500569L;
      long j = i ^ 100685665144180L;
      t9 t9 = t9.a;
      String s = a<"p">(14435, 1456033524769735344L ^ i);
      Object[] aobject = new Object[1];
      Intrinsics.checkNotNull(var0);
      aobject[0] = var0;
      return (Message)Component.literal(t9.u(s, j, aobject));
   }

   public Object parse(StringReader var1) throws CommandSyntaxException {
      long i = a ^ 136273604710533L;
      long j = i ^ 72424095531215L;
      return this.Q(j, var1);
   }

   public Collection getExamples() {
      long i = a ^ 609174401414L;
      long j = i ^ 119667427321685L;
      return this.S(j);
   }

   static {
      long k1 = a ^ 112340820216814L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k1 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[8];
      int i2 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/kg/1.txt>";
      int j2 = 664 /* encrypted table #0, raw/blobs/kg/0.txt */;
      char c0 = 16;
      int k2 = -1;

      label56:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int i3 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte3).intern();
            switch (i3) {
               case 0:
                  astring[i2++] = s3;
                  if ((k2 += c0) >= j2) {
                     b = astring;
                     c = new String[8];
                     g = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int k = 1; k < 8; k++) {
                        abyte4[k] = (byte)(k1 << k * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int l = 0;
                     String s = "C\u00b5\u00cb\u00b1Z\u00b9u\u00dc50\u00e8\u00be\u0084\u00b2\u0010\u008f";
                     int i1 = "C\u00b5\u00cb\u00b1Z\u00b9u\u00dc50\u00e8\u00be\u0084\u00b2\u0010\u008f".length();
                     byte b0 = 0;

                     do {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(i3, b0).getBytes("ISO-8859-1");
                        i3 = l++;
                        long j1 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte[] abyte2 = cipher1.doFinal(
                           new byte[]{
                              (byte)(j1 >>> 56),
                              (byte)(j1 >>> 48),
                              (byte)(j1 >>> 40),
                              (byte)(j1 >>> 32),
                              (byte)(j1 >>> 24),
                              (byte)(j1 >>> 16),
                              (byte)(j1 >>> 8),
                              (byte)j1
                           }
                        );
                        long j3 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b2 = -1;
                        along[i3] = j3;
                     } while (b0 < i1);

                     e = along;
                     f = new Integer[2];
                     Cipher cipher;
                     cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte4[i] = (byte)(k1 << i * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long j = -5794750571488632797L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long l2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     byte b1 = -1;
                     h = l2;
                     u = new kx(null);
                     return;
                  }

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[i2++] = s3;
                  if ((k2 += c0) < j2) {
                     c0 = s1.charAt(k2);
                     continue label56;
                  }

                  s1 = "\u007f\u0097\u00bd\u0014}/\u00db\u00d5\u00a4\u008a\u00d3\u00c6\u00fb\u0003\u00af\u00c78\u00c9\u00faA\u00ca\u00c10s\u000b<hU\u008a\u00e4\u00d7w\u00c3\u00aag\u00c9\u0003:\u0083\u0007\u000f0\u00ec<\u00e9\u001e\u00ec,\u0090,:\u00bcv\u00d0q\u00cc\u0085\u0089\r\u00af\u0096}\u00db\u00fc\u00b9Cj\u00c0\u009f]\u00c1\u00fb\u00d3";
                  j2 = "\u007f\u0097\u00bd\u0014}/\u00db\u00d5\u00a4\u008a\u00d3\u00c6\u00fb\u0003\u00af\u00c78\u00c9\u00faA\u00ca\u00c10s\u000b<hU\u008a\u00e4\u00d7w\u00c3\u00aag\u00c9\u0003:\u0083\u0007\u000f0\u00ec<\u00e9\u001e\u00ec,\u0090,:\u00bcv\u00d0q\u00cc\u0085\u0089\r\u00af\u0096}\u00db\u00fc\u00b9Cj\u00c0\u009f]\u00c1\u00fb\u00d3"
                     .length();
                  c0 = 16;
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            i3 = 0;
         }
      }
   }

   private static CommandSyntaxException a(CommandSyntaxException var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 18888;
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
            throw new RuntimeException("su/catlean/kg", exception);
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
         throw new RuntimeException("su/catlean/kg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 28478;
      if (f[i] == null) {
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
         long j = e[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])g.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/kg", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = k;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/kg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
