package su.catlean.module.player;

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
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.BoxContractEvent;
import su.catlean.module.Module;

public final class Phase extends Module {
   @NotNull
   public static final Phase e;
   private static boolean p;
   private static final long a = xf.a(-3510709095999317189L, 685432475701111384L, MethodHandles.lookup().lookupClass()).a(65791726627293L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);

   private Phase(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 111679212506505L;
      super(b<"f">(14747, 3155539925212407171L ^ var1), SubCategories.H(), null, i, 4, null);
   }

   public final boolean M() {
      return p;
   }

   public final void T(boolean var1) {
      p = var1;
   }

   @Flow
   private final void L(BoxContractEvent var1) {
      long i = a ^ 127402107519539L;
      long j = i ^ 5870212795708L;
      Module[] a_7 = xm.a<"m">(-5004292378336495283L, i);

      boolean flag;
      label22: {
         try {
            flag = p;
            if (a_7 == null) {
               break label22;
            }

            if (p) {
               return;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -5030183384555118856L, i);
         }

         p = true;
         AABB aabb = lz.l(j).getBoundingBox().inflate(-1.0E-12, 0.0, -1.0E-12);
         Intrinsics.checkNotNullExpressionValue(aabb, b<"f">(22518, 6958147619173408510L ^ i));
         var1.setValue(aabb);
         flag = false;
      }

      p = flag;
      var1.cancel();
   }

   static {
      long i1 = a ^ 5470395819019L;
      long j1 = i1 ^ 54120187529730L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int k = 0;
      String s = "\u00ae\n\u00f5\u00f0\u00feJ\u00be\u00cd\u00d6\u009d\u00ba,P\u00f7\f\u0088\u00ef\u00c8Z\u00d1\u00e2\u0091y\f\u0018D\u00d6\u00b5\u00fb4\u00f5\u0010\u00d9\u008e\u00e5O\u00d67\u0001Z\u00b9\u00a8<D\u001e\u0007\u00f0!\u0083";
      int l = "\u00ae\n\u00f5\u00f0\u00feJ\u00be\u00cd\u00d6\u009d\u00ba,P\u00f7\f\u0088\u00ef\u00c8Z\u00d1\u00e2\u0091y\f\u0018D\u00d6\u00b5\u00fb4\u00f5\u0010\u00d9\u008e\u00e5O\u00d67\u0001Z\u00b9\u00a8<D\u001e\u0007\u00f0!\u0083"
         .length();
      char c0 = 24;
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = b(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            c = astring;
            d = new String[2];
            e = new Phase(j1);
            return;
         }

         c0 = s.charAt(j);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 29201;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/al", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
         d[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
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
         throw new RuntimeException("su/catlean/al" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
