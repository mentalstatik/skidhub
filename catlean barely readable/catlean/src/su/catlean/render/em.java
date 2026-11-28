package su.catlean.render;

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
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import su.catlean.api.addon.feature.AddonWidget;
import su.catlean.model.va;

public final class em extends ed {
   @NotNull
   private final AddonWidget S;
   @NotNull
   private final va E;
   private static final long b = xf.a(8079717876737771719L, 7422676067522576541L, MethodHandles.lookup().lookupClass()).a(156359648246444L);
   private static final String[] d;
   private static final String[] f;
   private static final Map g = new HashMap(13);

   public em(long var1, @NotNull AddonWidget var3) {
      var1 = b ^ var1;
      long i = var1 ^ 119191443533018L;
      long j = var1 ^ 85311380323653L;
      Intrinsics.checkNotNullParameter(var3, b<"c">(4713, 1170278535314579865L ^ var1));
      super(j, var3.getId());
      this.S = var3;
      this.E = new va(i, this, this.S.getSettings());
   }

   @Override
   public void x(@NotNull GuiGraphicsExtractor var1, long var2) {
      long i = var2 ^ 87656536835541L;
      long i1 = var2 ^ 6192359646133L;
      int j = (int)((var2 ^ 6192359646133L) >>> 48);
      int k = (int)((var2 ^ 6192359646133L) << 16 >>> 32);
      int l = (int)(i1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, b<"c">(25958, 1318942269262843449L ^ var2));
      this.E.U(i);
      this.S.render(new zn(this, var1));
      this.E.c((short)j, k, (char)l);
   }

   @Override
   public void D(long var1) {
      long i = var1 ^ 34709369661012L;
      long i1 = var1 ^ 94049088176180L;
      int j = (int)((var1 ^ 94049088176180L) >>> 48);
      int k = (int)((var1 ^ 94049088176180L) << 16 >>> 32);
      int l = (int)(i1 << 48 >>> 48);
      this.E.U(i);
      this.S.update();
      this.E.c((short)j, k, (char)l);
   }

   public static final void h(em var0, float var1, float var2) {
      var0.B(var1, var2);
   }

   static {
      long i = b ^ 32829839968591L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int l = 0;
      String s = "r\u0085\u00ea\u00a8i/F\u0004\u00c8H\u00a1\u00a1Ug\u00b0\u00b6\u0010\u0086YT\u00f7+F\u0019),v\u00b9\u00c5\u00f2\u00eb_\u00f2";
      int i1 = "r\u0085\u00ea\u00a8i/F\u0004\u00c8H\u00a1\u00a1Ug\u00b0\u00b6\u0010\u0086YT\u00f7+F\u0019),v\u00b9\u00c5\u00f2\u00eb_\u00f2".length();
      char c0 = 16;
      int k = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++k, k + c0).getBytes("ISO-8859-1"));
         String s1 = b(abyte).intern();
         byte b0 = -1;
         astring[l++] = s1;
         if ((k += c0) >= i1) {
            d = astring;
            f = new String[2];
            return;
         }

         c0 = s.charAt(k);
      }
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 32473;
      if (f[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/em", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[i].getBytes("ISO-8859-1");
         f[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return f[i];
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
         throw new RuntimeException("su/catlean/em" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
