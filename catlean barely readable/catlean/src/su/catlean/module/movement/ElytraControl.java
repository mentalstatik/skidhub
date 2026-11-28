package su.catlean.module.movement;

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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.SendPacket;
import su.catlean.event.events.player.MoveEvent;
import su.catlean.module.Module;

public final class ElytraControl extends Module {
   @NotNull
   public static final ElytraControl w;
   @NotNull
   private static final BoolSetting Z;
   private static final long a = xf.a(-4450636611248124997L, 2435442405349336138L, MethodHandles.lookup().lookupClass()).a(268496315652739L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private ElytraControl(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 54092837570300L;
      super(b<"i">(1107, 1972759381917229300L ^ var1), SubCategories.k(), null, i, 4, null);
   }

   private final boolean O(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 129265155655424L;
      return (Boolean)Z.p(this, i, F[0]);
   }

   @Flow
   private final void g(MoveEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraControl.txt]
   }

   @Flow
   private final void H(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraControl.txt]
   }

   private final boolean f(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ElytraControl.txt]
   }

   static {
      long k1 = a ^ 140479215935163L;
      long l1 = k1 ^ 11623391205886L;
      long i2 = k1 ^ 33683417725895L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k1 << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int i1 = 0;
      String s = "w\u00b5$\u00d5Q\u0093\u0014\u008e\u00d0\u00daN 8\u00e7\u00dc\u00d1\u0083\u00fb\u0087\u00b8\u00dan\u001f\u00c81\u0096\u00b0\u00d6\u00fa\u00caj_ }\u0011\u00adT\u00ec>\u0002v\u001cn}@;\u00fc\u000e\u0015p\u00e8\u001f$\u00e2\u00c0\u0000Wi\u00e0\u0001\u00e1\u0096]\u00e8\u008e";
      int j1 = "w\u00b5$\u00d5Q\u0093\u0014\u008e\u00d0\u00daN 8\u00e7\u00dc\u00d1\u0083\u00fb\u0087\u00b8\u00dan\u001f\u00c81\u0096\u00b0\u00d6\u00fa\u00caj_ }\u0011\u00adT\u00ec>\u0002v\u001cn}@;\u00fc\u000e\u0015p\u00e8\u001f$\u00e2\u00c0\u0000Wi\u00e0\u0001\u00e1\u0096]\u00e8\u008e"
         .length();
      char c0 = ' ';
      int j2 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++j2, j2 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[i1++] = s2;
                  if ((j2 += c0) >= j1) {
                     c = astring;
                     d = new String[4];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int j = 1; j < 8; j++) {
                        abyte2[j] = (byte)(k1 << j * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long k = 5911578993050198081L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(k >>> 56), (byte)(k >>> 48), (byte)(k >>> 40), (byte)(k >>> 32), (byte)(k >>> 24), (byte)(k >>> 16), (byte)(k >>> 8), (byte)k
                        }
                     );
                     long k2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     long i = k2;
                     KProperty[] akproperty = new KProperty[]{
                        new PropertyReference1Impl(ElytraControl.class, b<"i">(20912, 3507918881910925300L ^ k1), b<"i">(30632, 4709343110303711725L ^ k1), 0)
                     };
                     F = akproperty;
                     w = new ElytraControl(i2);
                     Z = SettingFactory.r(w, b<"i">(10663, 3948701466953113568L ^ k1), false, null, null, (int)i, l1, null);
                     return;
                  }

                  c0 = s.charAt(j2);
                  break;
               default:
                  astring[i1++] = s2;
                  if ((j2 += c0) < j1) {
                     c0 = s.charAt(j2);
                     continue label37;
                  }

                  s = "%!x\u0086\u00e2\u00bc\u00df\u00aat,\u001e\u009f\u00eaX(\u00fb.'`\u009b\u00bd\u00f3O\u00f1\u0010\u00d6t\u0096;\u00b5e\u0094\u00e5\u00bbD\u00ecX\\Z}X";
                  j1 = "%!x\u0086\u00e2\u00bc\u00df\u00aat,\u001e\u009f\u00eaX(\u00fb.'`\u009b\u00bd\u00f3O\u00f1\u0010\u00d6t\u0096;\u00b5e\u0094\u00e5\u00bbD\u00ecX\\Z}X"
                     .length();
                  c0 = 24;
                  j2 = -1;
            }

            s1 = s.substring(++j2, j2 + c0);
            b0 = 0;
         }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 474;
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
            throw new RuntimeException("su/catlean/bz", exception);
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
         throw new RuntimeException("su/catlean/bz" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
