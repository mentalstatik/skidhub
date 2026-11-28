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
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.NotNull;

public final class wl extends ww {
   @NotNull
   private final Setting B;
   private static final long h = xf.a(-4277070630299267292L, 2689098961633946236L, MethodHandles.lookup().lookupClass()).a(11278325858569L);
   private static final String[] m;
   private static final String[] q;
   private static final Map r = new HashMap(13);

   public wl(@NotNull Setting var1, long var2) {
      var2 = h ^ var2;
      long i = var2 ^ 123464011080112L;
      Intrinsics.checkNotNullParameter(var1, c<"q">(13704, 5563737785974303362L ^ var2));
      super(c<"q">(16430, 9193300689321778982L ^ var2), i);
      this.B = var1;
   }

   @NotNull
   public final Setting Q() {
      return this.B;
   }

   @NotNull
   @Override
   protected List z(long var1) {
      DefaultedRegistry defaultedregistry = BuiltInRegistries.ENTITY_TYPE;
      Intrinsics.checkNotNullExpressionValue(BuiltInRegistries.ENTITY_TYPE, c<"q">(2933, 3057857811707164572L ^ var1));
      return CollectionsKt.toList((Iterable)defaultedregistry);
   }

   @NotNull
   protected String c(long var1, @NotNull EntityType var3) {
      var1 = h ^ var1;
      Intrinsics.checkNotNullParameter(var3, c<"q">(16280, 3673001332854513248L ^ var1));
      String s = var3.getDescription().getString();
      Intrinsics.checkNotNullExpressionValue(s, c<"q">(32413, 472565471952805732L ^ var1));
      return s;
   }

   protected boolean J(short var1, int var2, @NotNull EntityType var3, short var4) {
      long i = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ h;
      Intrinsics.checkNotNullParameter(var3, c<"q">(12175, 2437194144391280901L ^ i));
      return ((EntityTypeList)this.B.v()).M().contains(var3);
   }

   public void y(@NotNull GuiGraphicsExtractor var1, float var2, float var3, @NotNull EntityType var4, long var5) {
      var5 = h ^ var5;
      Intrinsics.checkNotNullParameter(var1, c<"q">(27351, 5335878581773253783L ^ var5));
      Intrinsics.checkNotNullParameter(var4, c<"q">(20473, 4132531198300559800L ^ var5));
      Optional optional1 = SpawnEggItem.byId(var4);
      Intrinsics.checkNotNullExpressionValue(optional1, c<"q">(22059, 5000997496236638316L ^ var5));
      Optional optional = optional1;

      ItemStack itemstack;
      label17: {
         try {
            var1.pose().pushMatrix();
            var1.pose().translate(var2 + 8.0F, var3);
            guigraphicsextractor = var1;
            if (optional.isPresent()) {
               itemstack = new ItemStack((Holder)optional.get());
               break label17;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -7129474453362414181L, var5);
         }

         itemstack = new ItemStack((ItemLike)Items.BARRIER);
      }

      guigraphicsextractor.item(itemstack, 0, 0);
      var1.pose().popMatrix();
   }

   protected void Y(long param1, @NotNull EntityType param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wl.txt]
   }

   @Override
   public String W(Object var1, long var2) {
      long i = var2 ^ 81870604518704L;
      return this.c(i, (EntityType)var1);
   }

   @Override
   public boolean r(Object var1, long var2) {
      long l = var2 ^ 49849066819856L;
      int i = (int)((var2 ^ 49849066819856L) >>> 48);
      int j = (int)((var2 ^ 49849066819856L) << 16 >>> 32);
      int k = (int)(l << 48 >>> 48);
      return this.J((short)i, j, (EntityType)var1, (short)k);
   }

   @Override
   public void k(GuiGraphicsExtractor var1, int var2, short var3, float var4, float var5, char var6, Object var7) {
      long i = (long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var6 << 48 >>> 48;
      long j = i ^ 118902241999389L;
      this.y(var1, var4, var5, (EntityType)var7, j);
   }

   @Override
   public void H(Object var1, long var2) {
      long i = var2 ^ 134367549748661L;
      this.Y(i, (EntityType)var1);
   }

   static {
      long i = h ^ 138786753725532L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int k = 0;
      String s = "<encrypted string table #1 — raw/blobs/wl/1.txt>";
      int l = 671 /* encrypted table #0, raw/blobs/wl/0.txt */;
      char c0 = ' ';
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
                     q = new String[9];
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

                  s = "l\u00bb\u00aajyq\u0091JHW='\u0089>\u0019i\u0018\u00bf\u00feF\u00a6>\u008d\u00d5\u00ec\u00b6\u0015\u0085\u008c\u00a3A6i\u0081q\u00955\u00c8q\u00cc\u00d3";
                  l = "l\u00bb\u00aajyq\u0091JHW='\u0089>\u0019i\u0018\u00bf\u00feF\u00a6>\u008d\u00d5\u00ec\u00b6\u0015\u0085\u008c\u00a3A6i\u0081q\u00955\u00c8q\u00cc\u00d3"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 18969;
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
            throw new RuntimeException("su/catlean/wl", exception);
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
         throw new RuntimeException("su/catlean/wl" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
