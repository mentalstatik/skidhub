package su.catlean.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;
import su.catlean.world.mw;

public final class wr extends ww {
   @NotNull
   private final Setting m;
   private static final long h = xf.a(4762196668262943600L, -3915261680726754645L, MethodHandles.lookup().lookupClass()).a(184774895416986L);
   private static final String[] q;
   private static final String[] r;
   private static final Map t = new HashMap(13);

   public wr(long var1, @NotNull Setting var3) {
      var1 = h ^ var1;
      long i = var1 ^ 18308725932182L;
      Intrinsics.checkNotNullParameter(var3, c<"q">(4430, 3768709601210141322L ^ var1));
      super(c<"q">(22557, 4493640862478549983L ^ var1), i);
      this.m = var3;
   }

   @NotNull
   public final Setting X() {
      return this.m;
   }

   @NotNull
   @Override
   protected List z(long var1) {
      List list = new ArrayList();
      Collection collection = list;
      DefaultedRegistry defaultedregistry = BuiltInRegistries.BLOCK;
      Intrinsics.checkNotNullExpressionValue(BuiltInRegistries.BLOCK, c<"q">(28577, 780390636989609642L ^ var1));
      CollectionsKt.addAll(collection, (Iterable)defaultedregistry);
      list.remove(Blocks.AIR);
      Iterable iterable = list;
      boolean flag = false;
      CollectionsKt.sortedWith(iterable, new mw());
      return list;
   }

   @NotNull
   protected String W(@NotNull Block var1, long var2) {
      var2 = h ^ var2;
      Intrinsics.checkNotNullParameter(var1, c<"q">(28642, 7817906510885813071L ^ var2));
      String s = var1.getName().getString();
      Intrinsics.checkNotNullExpressionValue(s, c<"q">(8891, 7240915855684220437L ^ var2));
      return s;
   }

   protected boolean C(long var1, @NotNull Block var3) {
      var1 = h ^ var1;
      Intrinsics.checkNotNullParameter(var3, c<"q">(14559, 6643826886558785256L ^ var1));
      return ((BlockList)this.m.v()).W().contains(var3);
   }

   public void N(@NotNull GuiGraphicsExtractor var1, long var2, float var4, float var5, @NotNull Block var6) {
      var2 = h ^ var2;
      Intrinsics.checkNotNullParameter(var1, c<"q">(3866, 1719798886673695318L ^ var2));
      Intrinsics.checkNotNullParameter(var6, c<"q">(87, 3356976748867538202L ^ var2));
      var1.pose().pushMatrix();
      var1.pose().translate(var4 + 8.0F, var5);
      var1.item(var6.asItem().getDefaultInstance(), 0, 0);
      var1.pose().popMatrix();
   }

   protected void x(long param1, @NotNull Block param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wr.txt]
   }

   @Override
   public String W(Object var1, long var2) {
      long i = var2 ^ 63035521283447L;
      return this.W((Block)var1, i);
   }

   @Override
   public boolean r(Object var1, long var2) {
      long i = var2 ^ 10588818351294L;
      return this.C(i, (Block)var1);
   }

   @Override
   public void k(GuiGraphicsExtractor var1, int var2, short var3, float var4, float var5, char var6, Object var7) {
      long i = (long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var6 << 48 >>> 48;
      long j = i ^ 74229682906116L;
      this.N(var1, j, var4, var5, (Block)var7);
   }

   @Override
   public void H(Object var1, long var2) {
      long i = var2 ^ 100091619474719L;
      this.x(i, (Block)var1);
   }

   static {
      long i = h ^ 17808309269720L;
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
      String s = "\u00f7\u009d?\u00a1<_Zgpt0\u00ef\u00dfO\u0019\t\b\u0015\u00f1C^\u00d3\u008cc\u0010\u00e2\u00dc\u009d\u0014\u00c7\u00bd\u00e3}\u00fe\u00ec\u00b9\u0006y\u0089\u00b9B\u0010\u00c5K\u0006\u0098\u0098y\u0006\u00a4\u00f8\u0080\u0006\u0019\u00c2\u00e5y\u00ee\u0010\u007f\u00f9\u00c8o\u0002\u00c0}G4\u00a9A\u00b3\u00e7\u00fb\u008cq\u0018\u00ba\u00a5Ec\u0097\u00152\n\u0014\u00c5\u00f4\u00d2\u00ef\u0097!\u00cc\u00e5\u001dP\u00b8\u00ba>\u0085\u009e\u0010\u00f2\u009cq:lp\u00a6TZT\u00a6o\u00a1\u00bb\u0086\u00dd";
      int l = "\u00f7\u009d?\u00a1<_Zgpt0\u00ef\u00dfO\u0019\t\b\u0015\u00f1C^\u00d3\u008cc\u0010\u00e2\u00dc\u009d\u0014\u00c7\u00bd\u00e3}\u00fe\u00ec\u00b9\u0006y\u0089\u00b9B\u0010\u00c5K\u0006\u0098\u0098y\u0006\u00a4\u00f8\u0080\u0006\u0019\u00c2\u00e5y\u00ee\u0010\u007f\u00f9\u00c8o\u0002\u00c0}G4\u00a9A\u00b3\u00e7\u00fb\u008cq\u0018\u00ba\u00a5Ec\u0097\u00152\n\u0014\u00c5\u00f4\u00d2\u00ef\u0097!\u00cc\u00e5\u001dP\u00b8\u00ba>\u0085\u009e\u0010\u00f2\u009cq:lp\u00a6TZT\u00a6o\u00a1\u00bb\u0086\u00dd"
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
                     q = astring;
                     r = new String[8];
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

                  s = "!\u00fa\u0003aD\u00e0\u00b4\u00e6\u0016l\u00d0R>>y\u0085\u0010uF\u00bcZ\u0018>T%\u008e\u009f\u00a0\u00c7\u0087V\u00f7#";
                  l = "!\u00fa\u0003aD\u00e0\u00b4\u00e6\u0016l\u00d0R>>y\u0085\u0010uF\u00bcZ\u0018>T%\u008e\u009f\u00a0\u00c7\u0087V\u00f7#".length();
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 12274;
      if (r[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])t.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               t.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wr", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = q[i].getBytes("ISO-8859-1");
         r[i] = c(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return r[i];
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
         throw new RuntimeException("su/catlean/wr" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
