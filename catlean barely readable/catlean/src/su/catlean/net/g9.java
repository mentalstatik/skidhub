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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import su.catlean.model.zf;

public final class g9 implements ArgumentType {
   @NotNull
   public static final zf y;
   private static final long a = xf.a(-8233852260269640529L, 7106209460169922023L, MethodHandles.lookup().lookupClass()).a(228493025564684L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public g9() {
   }

   @NotNull
   public String u(@NotNull StringReader var1, long var2) throws CommandSyntaxException {
      var2 = a ^ var2;
      long i = var2 ^ 103045420709979L;
      Intrinsics.checkNotNullParameter(var1, a<"p">(32437, 3835704866935010263L ^ var2));
      String s = var1.readString();

      try {
         fo fo = fo.k;
         Intrinsics.checkNotNull(s);
         if (!fo.C(i, s)) {
            CommandSyntaxException commandsyntaxexception1 = new DynamicCommandExceptionType(g9::A).create(s);
            Intrinsics.checkNotNullExpressionValue(commandsyntaxexception1, a<"p">(32196, 4815185837117173925L ^ var2));
            throw (Throwable)commandsyntaxexception1;
         } else {
            return s;
         }
      } catch (CommandSyntaxException commandsyntaxexception) {
         throw xm.a<"m">(commandsyntaxexception, 2056015041880291843L, var2);
      }
   }

   @NotNull
   public CompletableFuture listSuggestions(@NotNull CommandContext var1, @NotNull SuggestionsBuilder var2) {
      long i = a ^ 35848694003596L;
      long i1 = i ^ 80083317294244L;
      int j = (int)((i ^ 80083317294244L) >>> 32);
      int k = (int)((i ^ 80083317294244L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, a<"p">(1732, 3704736749885525760L ^ i));
      Intrinsics.checkNotNullParameter(var2, a<"p">(2904, 6460466319620014744L ^ i));
      CompletableFuture completablefuture = SharedSuggestionProvider.suggest(un.W.t().V(j, (char)k, l), var2);
      Intrinsics.checkNotNullExpressionValue(completablefuture, a<"p">(10000, 8808664821594238677L ^ i));
      return completablefuture;
   }

   @NotNull
   public List x(long var1) {
      var1 = a ^ var1;
      long l = var1 ^ 70294206347323L;
      int i = (int)((var1 ^ 70294206347323L) >>> 32);
      int j = (int)((var1 ^ 70294206347323L) << 32 >>> 48);
      int k = (int)(l << 48 >>> 48);
      List list = un.W.t().V(i, (char)j, k).stream().limit(e).toList();
      Intrinsics.checkNotNullExpressionValue(list, a<"p">(5605, 6355905932674261181L ^ var1));
      return list;
   }

   private static final Message A(Object var0) {
      long i = a ^ 123883190723268L;
      long j = i ^ 17487738729456L;
      t9 t9 = t9.a;
      String s = a<"p">(28958, 2800516540238179733L ^ i);
      Object[] aobject = new Object[1];
      Intrinsics.checkNotNull(var0);
      aobject[0] = var0;
      return (Message)Component.literal(t9.u(s, j, aobject));
   }

   public Object parse(StringReader var1) throws CommandSyntaxException {
      long i = a ^ 96747444885391L;
      long j = i ^ 116644256205823L;
      return this.u(var1, j);
   }

   public Collection getExamples() {
      long i = a ^ 73667485114530L;
      long j = i ^ 38374428230893L;
      return this.x(j);
   }

   static {
      long k = a ^ 19639577283211L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int i1 = 0;
      String s = "\u001f%\u00be\u00f4=\u00df%o[\u00c4K\u00d52t\u00caR\u00faZ\u00ec*\u00841\u00ebz)\u009e\u00e2\u0003K\u0014\u0081\u00fc\u0010\u0085\u0001`,\u00ea\u0082\u0000\u00158@Z\u00a6\u00f3\u0000e\u00d30\u0001M\u00b2\u00e68+\u00ca9\u00e6B\u00cbf\u00c2<\u00de}\t\u00a8Ej\u00e8J\u00ac\u00d8\u00a3\u00c7\u0003 f\r\u009f\u00ad\u009b\u0092\u00d4\u008bD6\u00d0A\u0007\u0010k\u00f2/`\u00edf\u0010{\u00f0<\u008b\u00fcDl\u001a\u00f5\u00f9\u00ce\u008f+\u00d5\u00fc?\u0018M|\u009a\u00bc\u0093\u001d_4{\u00c1\u008e\u00f6O\u0092\u00f6\u009d\u00e9\u0007\nQFN\u008b\u00ce";
      int j1 = "\u001f%\u00be\u00f4=\u00df%o[\u00c4K\u00d52t\u00caR\u00faZ\u00ec*\u00841\u00ebz)\u009e\u00e2\u0003K\u0014\u0081\u00fc\u0010\u0085\u0001`,\u00ea\u0082\u0000\u00158@Z\u00a6\u00f3\u0000e\u00d30\u0001M\u00b2\u00e68+\u00ca9\u00e6B\u00cbf\u00c2<\u00de}\t\u00a8Ej\u00e8J\u00ac\u00d8\u00a3\u00c7\u0003 f\r\u009f\u00ad\u009b\u0092\u00d4\u008bD6\u00d0A\u0007\u0010k\u00f2/`\u00edf\u0010{\u00f0<\u008b\u00fcDl\u001a\u00f5\u00f9\u00ce\u008f+\u00d5\u00fc?\u0018M|\u009a\u00bc\u0093\u001d_4{\u00c1\u008e\u00f6O\u0092\u00f6\u009d\u00e9\u0007\nQFN\u008b\u00ce"
         .length();
      char c0 = ' ';
      int k1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[i1++] = s2;
                  if ((k1 += c0) >= j1) {
                     b = astring;
                     c = new String[7];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(k << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 1579140500850965838L;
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
                     e = l1;
                     y = new zf(null);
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

                  s = "\u00d9=\u0096\u00b4\u0007\u001ag'\u00d8\u0098\u0010ZB\u0088\u00eb\u00bd \u00bf\u00ea-C-J\u00da2H[\u008a;\u00a7\u00f2\u0011\u00e5\u00cc\u0085\u001d\u0006X6gl\u00df\u00c4\u00b1\u00a2\u000f$[Q";
                  j1 = "\u00d9=\u0096\u00b4\u0007\u001ag'\u00d8\u0098\u0010ZB\u0088\u00eb\u00bd \u00bf\u00ea-C-J\u00da2H[\u008a;\u00a7\u00f2\u0011\u00e5\u00cc\u0085\u001d\u0006X6gl\u00df\u00c4\u00b1\u00a2\u000f$[Q"
                     .length();
                  c0 = 16;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 4369;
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
            throw new RuntimeException("su/catlean/g9", exception);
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
         throw new RuntimeException("su/catlean/g9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
