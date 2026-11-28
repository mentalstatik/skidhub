package su.catlean.module.misc;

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
import org.jetbrains.annotations.NotNull;
import su.catlean.api.addon.feature.AddonModule;
import su.catlean.event.bus.Flow;
import su.catlean.event.bus.Gofra;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.va;
import su.catlean.module.Module;

public final class AddonModuleBridge extends Module {
   @NotNull
   private final AddonModule Q;
   @NotNull
   private final va R;
   private static final long a = xf.a(-8316735041023332724L, 4745634350640858693L, MethodHandles.lookup().lookupClass()).a(216741145396689L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   public AddonModuleBridge(@NotNull AddonModule var1, int var2, char var3, @NotNull SubCategory var4, int var5) {
      long i = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ a;
      long j = i ^ 99479774993149L;
      long k = i ^ 39415020155810L;
      Intrinsics.checkNotNullParameter(var1, b<"f">(9110, 5852139744233446159L ^ i));
      Intrinsics.checkNotNullParameter(var4, b<"f">(17762, 3122245195845058042L ^ i));
      super(var1.getId(), k, var4, var1.getAliases());
      this.Q = var1;
      this.R = new va(j, this, this.Q.getSettings());
   }

   @Override
   public void D(int var1, int var2) {
      long i = (long)var1 << 32 | (long)var2 << 32 >>> 32;
      long j = i ^ 82783219908206L;
      long j1 = i ^ 1454344656910L;
      int k = (int)((i ^ 1454344656910L) >>> 48);
      int l = (int)((i ^ 1454344656910L) << 16 >>> 32);
      int i1 = (int)(j1 << 48 >>> 48);
      this.R.U(j);
      Gofra.INSTANCE.unplug(this.Q);
      Gofra.INSTANCE.plug(this.Q);
      this.Q.onEnable();
      this.R.c((short)k, l, (char)i1);
   }

   @Override
   public void P(long var1) {
      long i = var1 ^ 139869497869179L;
      long i1 = var1 ^ 58467429934363L;
      int j = (int)((var1 ^ 58467429934363L) >>> 48);
      int k = (int)((var1 ^ 58467429934363L) << 16 >>> 32);
      int l = (int)(i1 << 48 >>> 48);
      Gofra.INSTANCE.unplug(this.Q);
      this.R.U(i);
      this.Q.onDisable();
      this.R.c((short)j, k, (char)l);
   }

   @Flow
   private final void o(PlayerUpdateEvent var1) {
      long i = a ^ 105438473898652L;
      long j = i ^ 50525436603818L;
      long j1 = i ^ 114260011862986L;
      int k = (int)((i ^ 114260011862986L) >>> 48);
      int l = (int)((i ^ 114260011862986L) << 16 >>> 32);
      int i1 = (int)(j1 << 48 >>> 48);
      this.R.U(j);
      this.Q.onPlayerUpdate();
      this.R.c((short)k, l, (char)i1);
   }

   static {
      long i = a ^ 96214629813339L;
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
      String s = "k\u008d\u00d67\u00a4y\u0004w\u00aft\u0002qa7g\u00f5 C\u009e\u00adZ\u00abyh\u0007\u00c7\u008f\u0086n\u00f0\u0095\u00ac\u00d0jG\u009e\u00a9#+q\u00a3\u00a5\u00e7\u0088\u0086\u00f2\u00ae\u00b2&";
      int i1 = "k\u008d\u00d67\u00a4y\u0004w\u00aft\u0002qa7g\u00f5 C\u009e\u00adZ\u00abyh\u0007\u00c7\u008f\u0086n\u00f0\u0095\u00ac\u00d0jG\u009e\u00a9#+q\u00a3\u00a5\u00e7\u0088\u0086\u00f2\u00ae\u00b2&"
         .length();
      char c0 = 16;
      int k = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++k, k + c0).getBytes("ISO-8859-1"));
         String s1 = b(abyte).intern();
         byte b0 = -1;
         astring[l++] = s1;
         if ((k += c0) >= i1) {
            c = astring;
            d = new String[2];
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 17302;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_p", exception);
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
         throw new RuntimeException("su/catlean/_p" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
