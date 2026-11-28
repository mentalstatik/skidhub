package su.catlean.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.NotNull;

public final class wq extends ww {
   @NotNull
   private final List S;
   @NotNull
   private final Function1 v;
   private static final long h = xf.a(8791535508165666958L, 4819782092436810913L, MethodHandles.lookup().lookupClass()).a(123195533076553L);
   private static final String[] m;
   private static final String[] q;
   private static final Map r = new HashMap(13);

   public wq(@NotNull List var1, long var2, @NotNull Function1 var4) {
      var2 = h ^ var2;
      long i = var2 ^ 34380623202991L;
      Intrinsics.checkNotNullParameter(var1, c<"r">(10748, 9092703906756612343L ^ var2));
      Intrinsics.checkNotNullParameter(var4, c<"r">(25219, 7900470145021877129L ^ var2));
      super(c<"r">(24345, 5258578586284402196L ^ var2), i);
      this.S = var1;
      this.v = var4;
   }

   @NotNull
   public final List Q() {
      return this.S;
   }

   @NotNull
   public final Function1 A() {
      return this.v;
   }

   @NotNull
   @Override
   protected List z(long var1) {
      DefaultedRegistry defaultedregistry = BuiltInRegistries.ITEM;
      Intrinsics.checkNotNullExpressionValue(BuiltInRegistries.ITEM, c<"r">(29523, 3753644859844051626L ^ var1));
      return CollectionsKt.toList((Iterable)defaultedregistry);
   }

   @NotNull
   protected String k(@NotNull Item var1, long var2) {
      var2 = h ^ var2;
      Intrinsics.checkNotNullParameter(var1, c<"r">(12135, 3124328216785787356L ^ var2));
      String s = new ItemStack((ItemLike)var1).getHoverName().getString();
      Intrinsics.checkNotNullExpressionValue(s, c<"r">(23824, 6075116527145020332L ^ var2));
      return s;
   }

   protected boolean s(long var1, @NotNull Item var3) {
      var1 = h ^ var1;
      Intrinsics.checkNotNullParameter(var3, c<"r">(9015, 7808283842980932015L ^ var1));
      return this.S.contains(var3);
   }

   public void B(@NotNull GuiGraphicsExtractor var1, short var2, float var3, float var4, @NotNull Item var5, int var6, short var7) {
      long i = ((long)var2 << 48 | (long)var6 << 32 >>> 16 | (long)var7 << 48 >>> 48) ^ h;
      Intrinsics.checkNotNullParameter(var1, c<"r">(15167, 8126981257854576584L ^ i));
      Intrinsics.checkNotNullParameter(var5, c<"r">(12135, 3124263264309638033L ^ i));
      var1.pose().pushMatrix();
      var1.pose().translate(var3 + 8.0F, var4);
      var1.item(var5.getDefaultInstance(), 0, 0);
      var1.pose().popMatrix();
   }

   protected void c(@NotNull Item param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wq.txt]
   }

   @Override
   public String W(Object var1, long var2) {
      long i = var2 ^ 112821433326412L;
      return this.k((Item)var1, i);
   }

   @Override
   public boolean r(Object var1, long var2) {
      long i = var2 ^ 29148710306876L;
      return this.s(i, (Item)var1);
   }

   @Override
   public void k(GuiGraphicsExtractor var1, int var2, short var3, float var4, float var5, char var6, Object var7) {
      long i = (long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var6 << 48 >>> 48;
      long i1 = i ^ 69106521766294L;
      int j = (int)((i ^ 69106521766294L) >>> 48);
      int k = (int)((i ^ 69106521766294L) << 16 >>> 32);
      int l = (int)(i1 << 48 >>> 48);
      this.B(var1, (short)j, var4, var5, (Item)var7, k, (short)l);
   }

   @Override
   public void H(Object var1, long var2) {
      long i = var2 ^ 109041708611085L;
      this.c((Item)var1, i);
   }

   static {
      long i = h ^ 72564947223027L;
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
      String s = "\u00e5\u00af\u001cEW\u00ecr\u001ad'h\u00dal\u00f8\u00b8\u00dd\u0082\u00af\u00c5u\u0000\u00aa^^\u0010\u00ba'\u00b2{\u0095\u00e6\u0099_\u00c5\u00e4\u00aa}\u00cf+\u00f4\t\u0010\u00c0W\u00fd\u00cf\u00e6\u00ab\u00e8\u0006\u00b4\u0081\u0019P@\u00fe\u00fc\u009f\u0010\\\u0084i\u00aef\u0084\u00f5mw2d\u00df\u00c6\u00ff\u00ab$\u0018;\u00e0>I\u00c4\u0004\u00e4\u00a3h\u00fc$\u0086\u00a3\u0000\u0088c\u0098\u00e6\u00b6&\u00e6\u008a\u009bh\u0010R\u00b2\u00c4\u0093\u00d9\f\u00f4\u00b8c\u00a6L\u001b\u0083\u00cb\u00db)";
      int l = "\u00e5\u00af\u001cEW\u00ecr\u001ad'h\u00dal\u00f8\u00b8\u00dd\u0082\u00af\u00c5u\u0000\u00aa^^\u0010\u00ba'\u00b2{\u0095\u00e6\u0099_\u00c5\u00e4\u00aa}\u00cf+\u00f4\t\u0010\u00c0W\u00fd\u00cf\u00e6\u00ab\u00e8\u0006\u00b4\u0081\u0019P@\u00fe\u00fc\u009f\u0010\\\u0084i\u00aef\u0084\u00f5mw2d\u00df\u00c6\u00ff\u00ab$\u0018;\u00e0>I\u00c4\u0004\u00e4\u00a3h\u00fc$\u0086\u00a3\u0000\u0088c\u0098\u00e6\u00b6&\u00e6\u008a\u009bh\u0010R\u00b2\u00c4\u0093\u00d9\f\u00f4\u00b8c\u00a6L\u001b\u0083\u00cb\u00db)"
         .length();
      char c0 = 24;
      int i1 = -1;

      label27:
      while (true) {
         String s1 = s.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = c(abyte).intern();
            switch (b0) {
               case 0:
                  astring[k++] = s2;
                  if ((i1 += c0) >= l) {
                     m = astring;
                     q = new String[8];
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

                  s = "\u00b1xLZ@\u0095\u0017$\u00d5\u00f4\u00fbt\u00b1\u00a3P\u0089\u0018k\u009b\u00ad\u00d7\u00b95\u00daJN1\u00f5q\u0091\u00b6\u0099\u0018\u00b64uD[\u0003-\u00e2";
                  l = "\u00b1xLZ@\u0095\u0017$\u00d5\u00f4\u00fbt\u00b1\u00a3P\u0089\u0018k\u009b\u00ad\u00d7\u00b95\u00daJN1\u00f5q\u0091\u00b6\u0099\u0018\u00b64uD[\u0003-\u00e2"
                     .length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   private static NumberFormatException b(NumberFormatException var0) {
      return var0;
   }

   private static String c(byte[] var0) {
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

   private static String c(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 1799;
      if (q[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])r.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               r.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wq", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = m[i].getBytes("ISO-8859-1");
         q[i] = c(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return q[i];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = c(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/wq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
