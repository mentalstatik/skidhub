package su.catlean.game;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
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
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.commands.SharedSuggestionProvider;
import org.jetbrains.annotations.NotNull;
import su.catlean.model.om;

public final class cf implements ArgumentType {
   @NotNull
   public static final om D;
   private static final long a = xf.a(3532855518097200568L, 3805459591629763630L, MethodHandles.lookup().lookupClass()).a(61299265946385L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public cf() {
   }

   @NotNull
   public String I(int param1, int param2, @NotNull StringReader param3, short param4) throws CommandSyntaxException {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/cf.txt]
   }

   @NotNull
   public CompletableFuture listSuggestions(@NotNull CommandContext var1, @NotNull SuggestionsBuilder var2) {
      long i = a ^ 91271401675565L;
      long j = i ^ 107284963481441L;
      Intrinsics.checkNotNullParameter(var1, a<"i">(16012, 7378065953984387878L ^ i));
      Intrinsics.checkNotNullParameter(var2, a<"i">(723, 466263164323014526L ^ i));
      ClientPacketListener clientpacketlistener = lz.B(j).getConnection();
      Intrinsics.checkNotNull(clientpacketlistener);
      CompletableFuture completablefuture = SharedSuggestionProvider.suggest(clientpacketlistener.getOnlinePlayers().stream().map(cf::R), var2);
      Intrinsics.checkNotNullExpressionValue(completablefuture, a<"i">(9475, 8354574643950583983L ^ i));
      return completablefuture;
   }

   @NotNull
   public List D(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 131033947548068L;
      ClientPacketListener clientpacketlistener = lz.B(i).getConnection();
      Intrinsics.checkNotNull(clientpacketlistener);
      List list = clientpacketlistener.getOnlinePlayers().stream().map(cf::C).limit(e).toList();
      Intrinsics.checkNotNullExpressionValue(list, a<"i">(9999, 439249250475736161L ^ var1));
      return list;
   }

   private static final boolean y(String var0, PlayerInfo var1) {
      return Intrinsics.areEqual(var0, var1.getProfile().name());
   }

   private static final boolean U(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final String I(PlayerInfo var0) {
      return var0.getProfile().name();
   }

   private static final String R(Function1 var0, Object var1) {
      return (String)var0.invoke(var1);
   }

   private static final String q(PlayerInfo var0) {
      return var0.getProfile().name();
   }

   private static final String C(Function1 var0, Object var1) {
      return (String)var0.invoke(var1);
   }

   public Object parse(StringReader var1) throws CommandSyntaxException {
      long i = a ^ 30595414934021L;
      long i1 = i ^ 61200945448901L;
      int j = (int)((i ^ 61200945448901L) >>> 32);
      int k = (int)((i ^ 61200945448901L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return this.I(j, k, var1, (short)l);
   }

   public Collection getExamples() {
      long i = a ^ 133819293801664L;
      long j = i ^ 18430788116808L;
      return this.D(j);
   }

   static {
      long k = a ^ 52437303985640L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int i1 = 0;
      String s = "\\A\u0007\b\u00e5m\u00b3F\u009a\u00b9\u001b5\u00f6nW0 GY>\u00e4\n\u00c3A\u0014\u009c-)*\u009aw\u0017\u009a\u0088\n\u00ee\u0003\u0000T\u00d7[\u008b\u008dl;\u008eD\u00abp\u0010\u0085o=\u00a2\u0018\u00acR\u00be@\u00df\u0012m\u00bb\u00d5\u0081\u00e3\u0018:kgE\u00d3Cl\u0095\u00e6}\u00f2\u00d1lm\u00f2\u00daUm\u0018{\u00f7\u00b3\u009e\u00f5";
      int j1 = "\\A\u0007\b\u00e5m\u00b3F\u009a\u00b9\u001b5\u00f6nW0 GY>\u00e4\n\u00c3A\u0014\u009c-)*\u009aw\u0017\u009a\u0088\n\u00ee\u0003\u0000T\u00d7[\u008b\u008dl;\u008eD\u00abp\u0010\u0085o=\u00a2\u0018\u00acR\u00be@\u00df\u0012m\u00bb\u00d5\u0081\u00e3\u0018:kgE\u00d3Cl\u0095\u00e6}\u00f2\u00d1lm\u00f2\u00daUm\u0018{\u00f7\u00b3\u009e\u00f5"
         .length();
      char c0 = 16;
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
                     c = new String[6];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(k << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 8387290095071505262L;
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
                     D = new om(null);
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

                  s = "W\u00ca\u00f19'Zf\u0016\u008c6\u00ae\u008f#\u00aaU\u00ff\u00b0\u00e9\u00c5/\u00f6\\\u00e5\u00a7Q\u00f3\n\u00eeg\u0004Z\u00b4\u0010\u009a\u00ae\u00f4r\u00f12\u00cf\u00a0\u00f7\u00ba\u00e7\u00f3>\u00aa7\u00b9";
                  j1 = "W\u00ca\u00f19'Zf\u0016\u008c6\u00ae\u008f#\u00aaU\u00ff\u00b0\u00e9\u00c5/\u00f6\\\u00e5\u00a7Q\u00f3\n\u00eeg\u0004Z\u00b4\u0010\u009a\u00ae\u00f4r\u00f12\u00cf\u00a0\u00f7\u00ba\u00e7\u00f3>\u00aa7\u00b9"
                     .length();
                  c0 = ' ';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 26338;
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
            throw new RuntimeException("su/catlean/cf", exception);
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
         throw new RuntimeException("su/catlean/cf" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
