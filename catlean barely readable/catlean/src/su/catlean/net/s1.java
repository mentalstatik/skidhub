package su.catlean.net;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.NotNull;

public final class s1 {
   private static final long a = xf.a(-1140298146213935781L, 5986063975360832883L, MethodHandles.lookup().lookupClass()).a(154780415829704L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   @NotNull
   public static final MutableComponent X(@NotNull MutableComponent var0, long var1, @NotNull String var3, @NotNull ChatFormatting var4) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var0, a<"k">(10076, 2155430699563804543L ^ var1));
      Intrinsics.checkNotNullParameter(var3, a<"k">(781, 732723334557385517L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"k">(27476, 2334811090196966259L ^ var1));
      MutableComponent mutablecomponent = var0.append((Component)Component.literal(var3).withStyle(var4));
      Intrinsics.checkNotNullExpressionValue(mutablecomponent, a<"k">(20326, 1494344190301015879L ^ var1));
      return mutablecomponent;
   }

   @NotNull
   public static final MutableComponent G(@NotNull MutableComponent var0, @NotNull String var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 46934789513898L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(10076, 2155468742813919363L ^ var2));
      Intrinsics.checkNotNullParameter(var1, a<"k">(781, 732754502556814545L ^ var2));
      return X(var0, i, var1, ChatFormatting.BLACK);
   }

   @NotNull
   public static final MutableComponent Q(@NotNull MutableComponent var0, char var1, int var2, int var3, @NotNull String var4) {
      long i = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long j = i ^ 140422445214858L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(10076, 2155419372055848611L ^ i));
      Intrinsics.checkNotNullParameter(var4, a<"k">(781, 732698395494597361L ^ i));
      return X(var0, j, var4, ChatFormatting.GREEN);
   }

   @NotNull
   public static final MutableComponent X(long var0, @NotNull MutableComponent var2, @NotNull String var3) {
      var0 = a ^ var0;
      long i = var0 ^ 21876557350874L;
      Intrinsics.checkNotNullParameter(var2, a<"k">(10076, 2155528965991386611L ^ var0));
      Intrinsics.checkNotNullParameter(var3, a<"k">(781, 732816924318984609L ^ var0));
      return X(var2, i, var3, ChatFormatting.WHITE);
   }

   @NotNull
   public static final MutableComponent n(long var0, @NotNull MutableComponent var2, @NotNull String var3) {
      var0 = a ^ var0;
      long i = var0 ^ 66376985252923L;
      Intrinsics.checkNotNullParameter(var2, a<"k">(10076, 2155488743341284882L ^ var0));
      Intrinsics.checkNotNullParameter(var3, a<"k">(781, 732770242591455808L ^ var0));
      return X(var2, i, var3, ChatFormatting.GRAY);
   }

   @NotNull
   public static final MutableComponent u(long var0, @NotNull MutableComponent var2, @NotNull String var3) {
      var0 = a ^ var0;
      long i = var0 ^ 99607082483271L;
      Intrinsics.checkNotNullParameter(var2, a<"k">(10076, 2155451115335971950L ^ var0));
      Intrinsics.checkNotNullParameter(var3, a<"k">(781, 732737012364726332L ^ var0));
      return X(var2, i, var3, ChatFormatting.AQUA);
   }

   @NotNull
   public static final MutableComponent S(@NotNull MutableComponent var0, long var1, @NotNull String var3) {
      var1 = a ^ var1;
      long i = var1 ^ 37226517999136L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(10076, 2155473877951898633L ^ var1));
      Intrinsics.checkNotNullParameter(var3, a<"k">(781, 732766375489224795L ^ var1));
      return X(var0, i, var3, ChatFormatting.DARK_BLUE);
   }

   @NotNull
   public static final MutableComponent V(@NotNull MutableComponent var0, @NotNull String var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 95864547587783L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(10076, 2155463874082209006L ^ var2));
      Intrinsics.checkNotNullParameter(var1, a<"k">(781, 732742902367475900L ^ var2));
      return X(var0, i, var1, ChatFormatting.DARK_GREEN);
   }

   @NotNull
   public static final MutableComponent B(int var0, int var1, @NotNull MutableComponent var2, byte var3, @NotNull String var4) {
      long i = ((long)var0 << 32 | (long)var1 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ a;
      long j = i ^ 91886277060370L;
      Intrinsics.checkNotNullParameter(var2, a<"k">(10076, 2155458787693178171L ^ i));
      Intrinsics.checkNotNullParameter(var4, a<"k">(781, 732746882671184233L ^ i));
      return X(var2, j, var4, ChatFormatting.DARK_AQUA);
   }

   @NotNull
   public static final MutableComponent l(long var0, char var2, @NotNull MutableComponent var3, @NotNull String var4) {
      long i = (var0 << 16 | (long)var2 << 48 >>> 48) ^ a;
      long j = i ^ 63836718852120L;
      Intrinsics.checkNotNullParameter(var3, a<"k">(10076, 2155486745043804721L ^ i));
      Intrinsics.checkNotNullParameter(var4, a<"k">(781, 732772782197180003L ^ i));
      return X(var3, j, var4, ChatFormatting.DARK_RED);
   }

   @NotNull
   public static final MutableComponent b(int var0, int var1, @NotNull MutableComponent var2, @NotNull String var3, char var4) {
      long i = ((long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      long j = i ^ 118982714605656L;
      Intrinsics.checkNotNullParameter(var2, a<"k">(10076, 2155401230340655729L ^ i));
      Intrinsics.checkNotNullParameter(var3, a<"k">(781, 732682454362697251L ^ i));
      return X(var2, j, var3, ChatFormatting.DARK_PURPLE);
   }

   @NotNull
   public static final MutableComponent F(long var0, @NotNull MutableComponent var2, @NotNull String var3) {
      var0 = a ^ var0;
      long i = var0 ^ 116280038959813L;
      Intrinsics.checkNotNullParameter(var2, a<"k">(10076, 2155394671054938348L ^ var0));
      Intrinsics.checkNotNullParameter(var3, a<"k">(781, 732687302239306942L ^ var0));
      return X(var2, i, var3, ChatFormatting.GOLD);
   }

   @NotNull
   public static final MutableComponent Y(long var0, @NotNull MutableComponent var2, @NotNull String var3) {
      var0 = a ^ var0;
      long i = var0 ^ 99324989407268L;
      Intrinsics.checkNotNullParameter(var2, a<"k">(10076, 2155451383533488653L ^ var0));
      Intrinsics.checkNotNullParameter(var3, a<"k">(781, 732737278886375007L ^ var0));
      return X(var2, i, var3, ChatFormatting.DARK_GRAY);
   }

   @NotNull
   public static final MutableComponent C(short var0, @NotNull MutableComponent var1, int var2, short var3, @NotNull String var4) {
      long i = ((long)var0 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long j = i ^ 138472629021330L;
      Intrinsics.checkNotNullParameter(var1, a<"k">(10076, 2155416872215404731L ^ i));
      Intrinsics.checkNotNullParameter(var4, a<"k">(781, 732700293902255337L ^ i));
      return X(var1, j, var4, ChatFormatting.BLUE);
   }

   @NotNull
   public static final MutableComponent e(byte var0, @NotNull MutableComponent var1, @NotNull String var2, long var3) {
      long i = ((long)var0 << 56 | var3 << 8 >>> 8) ^ a;
      long j = i ^ 824891698860L;
      Intrinsics.checkNotNullParameter(var1, a<"k">(10076, 2155510121939412101L ^ i));
      Intrinsics.checkNotNullParameter(var2, a<"k">(781, 732800558362198231L ^ i));
      return X(var1, j, var2, ChatFormatting.RED);
   }

   @NotNull
   public static final MutableComponent R(@NotNull MutableComponent var0, long var1, @NotNull String var3) {
      var1 = a ^ var1;
      long i = var1 ^ 124151259791792L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(10076, 2155422273067568025L ^ var1));
      Intrinsics.checkNotNullParameter(var3, a<"k">(781, 732712433826557899L ^ var1));
      return X(var0, i, var3, ChatFormatting.LIGHT_PURPLE);
   }

   @NotNull
   public static final MutableComponent M(long var0, @NotNull MutableComponent var2, @NotNull String var3) {
      var0 = a ^ var0;
      long i = var0 ^ 55448522475684L;
      Intrinsics.checkNotNullParameter(var2, a<"k">(10076, 2155495407078670989L ^ var0));
      Intrinsics.checkNotNullParameter(var3, a<"k">(781, 732781171183658719L ^ var0));
      return X(var2, i, var3, ChatFormatting.YELLOW);
   }

   @NotNull
   public static final MutableComponent p(short var0, int var1, @NotNull MutableComponent var2, short var3, @NotNull String var4) {
      long i = ((long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long j = i ^ 91979392197605L;
      Intrinsics.checkNotNullParameter(var2, a<"k">(10076, 2155458880537815500L ^ i));
      Intrinsics.checkNotNullParameter(var4, a<"k">(781, 732746839354035614L ^ i));
      return X(var2, j, var4, ChatFormatting.OBFUSCATED);
   }

   @NotNull
   public static final MutableComponent s(char var0, @NotNull MutableComponent var1, short var2, int var3, @NotNull String var4) {
      long i = ((long)var0 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long j = i ^ 21610665920121L;
      Intrinsics.checkNotNullParameter(var1, a<"k">(18598, 564797001258099628L ^ i));
      Intrinsics.checkNotNullParameter(var4, a<"k">(5700, 2910361450862296397L ^ i));
      return X(var1, j, var4, ChatFormatting.BOLD);
   }

   @NotNull
   public static final MutableComponent f(int var0, @NotNull MutableComponent var1, byte var2, @NotNull String var3, int var4) {
      long i = ((long)var0 << 32 | (long)var2 << 56 >>> 32 | (long)var4 << 40 >>> 40) ^ a;
      long j = i ^ 80361567413377L;
      Intrinsics.checkNotNullParameter(var1, a<"k">(10076, 2155430779435921064L ^ i));
      Intrinsics.checkNotNullParameter(var3, a<"k">(781, 732723271856720634L ^ i));
      return X(var1, j, var3, ChatFormatting.STRIKETHROUGH);
   }

   @NotNull
   public static final MutableComponent N(@NotNull MutableComponent var0, short var1, int var2, short var3, @NotNull String var4) {
      long i = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long j = i ^ 96187192917189L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(10076, 2155463569660081900L ^ i));
      Intrinsics.checkNotNullParameter(var4, a<"k">(781, 732742598920524478L ^ i));
      return X(var0, j, var4, ChatFormatting.UNDERLINE);
   }

   @NotNull
   public static final MutableComponent T(@NotNull MutableComponent var0, long var1, @NotNull String var3) {
      var1 = a ^ var1;
      long i = var1 ^ 11330911598040L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(10076, 2155504066545893361L ^ var1));
      Intrinsics.checkNotNullParameter(var3, a<"k">(781, 732790103901379491L ^ var1));
      return X(var0, i, var3, ChatFormatting.ITALIC);
   }

   @NotNull
   public static final MutableComponent U(@NotNull MutableComponent var0, @NotNull String var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 107427849267798L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(10076, 2155403968843227263L ^ var2));
      Intrinsics.checkNotNullParameter(var1, a<"k">(781, 732696191485609005L ^ var2));
      return X(var0, i, var1, ChatFormatting.RESET);
   }

   @NotNull
   public static final MutableComponent B(long var0) {
      var0 = a ^ var0;
      MutableComponent mutablecomponent = Component.empty();
      Intrinsics.checkNotNullExpressionValue(mutablecomponent, a<"k">(24797, 2961378915194999906L ^ var0));
      return mutablecomponent;
   }

   @NotNull
   public static final Component l(@NotNull String var0, long var1) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var0, a<"k">(10076, 2155407470797348279L ^ var1));
      Component component = Component.nullToEmpty(var0);
      Intrinsics.checkNotNullExpressionValue(component, a<"k">(10317, 2984310909467677345L ^ var1));
      return component;
   }

   static {
      long i = a ^ 128119210180398L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[8];
      int k = 0;
      String s = "<encrypted string table #1 — raw/blobs/s1/1.txt>";
      int l = 666 /* encrypted table #0, raw/blobs/s1/0.txt */;
      char c0 = ' ';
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
                     c = new String[8];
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

                  s = "\u0098\u001cK\u0018\u00c9\u0090yF1O\u00cf\u00a7l\u00b4\u00c3UO\u00e7(D\u00e6\u00b7\u000e\u0019\u00d9\u0016\u00d3\u0081\u00bcFiX\u0010u6\u0093\u0089\u00b9\u00c2\u0014\u0010\u0093s\u00f4\u00d1 \u008a%\u00aev\u009e\u00a8,h}\u00a6\u000f";
                  l = "\u0098\u001cK\u0018\u00c9\u0090yF1O\u00cf\u00a7l\u00b4\u00c3UO\u00e7(D\u00e6\u00b7\u000e\u0019\u00d9\u0016\u00d3\u0081\u00bcFiX\u0010u6\u0093\u0089\u00b9\u00c2\u0014\u0010\u0093s\u00f4\u00d1 \u008a%\u00aev\u009e\u00a8,h}\u00a6\u000f"
                     .length();
                  c0 = '(';
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 21761;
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
            throw new RuntimeException("su/catlean/s1", exception);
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
         throw new RuntimeException("su/catlean/s1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
