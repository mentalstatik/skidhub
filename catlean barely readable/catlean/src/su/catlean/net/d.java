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
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import su.catlean.model.i_;

public final class d implements ArgumentType {
   @NotNull
   public static final i_ q;
   @NotNull
   private static final Collection z;
   private static final long a = xf.a(-1377398310177841396L, -1530428200675162510L, MethodHandles.lookup().lookupClass()).a(157258374073403L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public d() {
   }

   @NotNull
   public Module F(long var1, @NotNull StringReader var3) throws CommandSyntaxException {
      var1 = a ^ var1;
      long i = (var1 ^ 81913948277237L) >>> 32;
      int j = (int)((var1 ^ 81913948277237L) << 32 >>> 32);
      int l = xm.a<"m">(5399493506475331127L, var1);
      Intrinsics.checkNotNullParameter(var3, a<"n">(31941, 2585032140082434834L ^ var1));
      int k = l;
      if (k == 0) {
         cb cb = cb.Y;
         String s1 = var3.readString();
         Intrinsics.checkNotNullExpressionValue(s1, a<"n">(28561, 2301759063279059012L ^ var1));
         String s = s1;

         try {
            Module _7 = cb.s(i, j, s);
            if (_7 != null) {
               return _7;
            }
         } catch (CommandSyntaxException commandsyntaxexception) {
            throw xm.a<"m">(commandsyntaxexception, 5356986955581472579L, var1);
         }
      }

      CommandSyntaxException commandsyntaxexception1 = new DynamicCommandExceptionType(d::b).create(var3.readString());
      Intrinsics.checkNotNullExpressionValue(commandsyntaxexception1, a<"n">(6521, 722639589613876911L ^ var1));
      throw (Throwable)commandsyntaxexception1;
   }

   @NotNull
   public CompletableFuture listSuggestions(@NotNull CommandContext var1, @NotNull SuggestionsBuilder var2) {
      long i = a ^ 19487243397422L;
      Intrinsics.checkNotNullParameter(var1, a<"n">(25072, 6186830468791397399L ^ i));
      Intrinsics.checkNotNullParameter(var2, a<"n">(6562, 5589088453739844679L ^ i));
      CompletableFuture completablefuture = SharedSuggestionProvider.suggest(cb.Y.u().stream().map(d::o), var2);
      Intrinsics.checkNotNullExpressionValue(completablefuture, a<"n">(25103, 116209667456561134L ^ i));
      return completablefuture;
   }

   @NotNull
   public Collection getExamples() {
      return z;
   }

   private static final Message b(Object var0) {
      long i = a ^ 59911867170003L;
      long j = i ^ 108141995278941L;
      t9 t9 = t9.a;
      String s = a<"n">(11353, 4608616616077734976L ^ i);
      Object[] aobject = new Object[1];
      Intrinsics.checkNotNull(var0);
      aobject[0] = var0;
      return (Message)Component.literal(t9.u(s, j, aobject));
   }

   private static final String O(Module var0) {
      return var0.g();
   }

   private static final String o(Function1 var0, Object var1) {
      return (String)var0.invoke(var1);
   }

   private static final String F(Module var0) {
      return var0.g();
   }

   private static final String O(Function1 var0, Object var1) {
      return (String)var0.invoke(var1);
   }

   public Object parse(StringReader var1) throws CommandSyntaxException {
      long i = a ^ 107186046077148L;
      long j = i ^ 130055251411745L;
      return this.F(j, var1);
   }

   static {
      long k1 = a ^ 139161870977366L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k1 << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[8];
      int i1 = 0;
      String s = "<encrypted string table #1 — raw/blobs/d/1.txt>";
      int j1 = 663 /* encrypted table #0, raw/blobs/d/0.txt */;
      char c0 = ' ';
      int l1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++l1, l1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[i1++] = s2;
                  if ((l1 += c0) >= j1) {
                     b = astring;
                     c = new String[8];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int j = 1; j < 8; j++) {
                        abyte2[j] = (byte)(k1 << j * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long k = 1188600853692005831L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(k >>> 56), (byte)(k >>> 48), (byte)(k >>> 40), (byte)(k >>> 32), (byte)(k >>> 24), (byte)(k >>> 16), (byte)(k >>> 8), (byte)k
                        }
                     );
                     long i2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     long i = i2;
                     q = new i_(null);
                     List list = cb.Y.u().stream().map(d::O).limit(i).toList();
                     Intrinsics.checkNotNullExpressionValue(list, a<"n">(2156, 6158679029678450162L ^ k1));
                     z = list;
                     return;
                  }

                  c0 = s.charAt(l1);
                  break;
               default:
                  astring[i1++] = s2;
                  if ((l1 += c0) < j1) {
                     c0 = s.charAt(l1);
                     continue label37;
                  }

                  s = "%.v\u00f6\u00b5\u00b3G\u009e,A\u008cTd:2\u0080 *\u0005\u00c6\u00b0o\u00a6\u0097\u00bb\u00ed\u009b\u000b!5\u00f3H\u00ee0\"<\u0018`4~\u00cf\u0086)*B|\u0085\u0099A";
                  j1 = "%.v\u00f6\u00b5\u00b3G\u009e,A\u008cTd:2\u0080 *\u0005\u00c6\u00b0o\u00a6\u0097\u00bb\u00ed\u009b\u000b!5\u00f3H\u00ee0\"<\u0018`4~\u00cf\u0086)*B|\u0085\u0099A"
                     .length();
                  c0 = 16;
                  l1 = -1;
            }

            s1 = s.substring(++l1, l1 + c0);
            b0 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 25641;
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
            throw new RuntimeException("su/catlean/d", exception);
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
         throw new RuntimeException("su/catlean/d" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
