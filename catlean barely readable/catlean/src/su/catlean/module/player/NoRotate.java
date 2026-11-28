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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.player.FlagEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;

public final class NoRotate extends Module {
   @NotNull
   public static final NoRotate v;
   @NotNull
   private static final BoolSetting D;
   private static float F;
   private static float c;
   private static final long a = xf.a(17769240497808039L, -4988445046502051154L, MethodHandles.lookup().lookupClass()).a(115031784202254L);
   private static final String[] d;
   private static final String[] e;
   private static final Map g = new HashMap(13);

   private NoRotate(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 11082775317130L;
      super(b<"x">(28809, 3636498951677759458L ^ var1), SubCategories.H(), null, i, 4, null);
   }

   public final boolean J(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 2015119670601L;
      Module[] a_7 = xm.a<"m">(-1332544712313560115L, var1);
      boolean flag = (Boolean)D.p(this, i, w[0]);
      if (a_7 != null) {
         int j = xm.a<"m">(-1324670817515760937L, var1);
         xm.a<"m">(++j, -1327904168278072186L, var1);
      }

      return flag;
   }

   @Flow
   private final void g(PlayerUpdateEvent var1) {
      long i = a ^ 43938881079421L;
      long j = i ^ 60136359345259L;
      F = lz.l(j).getYRot();
      c = lz.l(j).getXRot();
   }

   @Flow
   private final void c(FlagEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoRotate.txt]
   }

   @Flow
   private final void u(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoRotate.txt]
   }

   static {
      long k1 = a ^ 9398386103427L;
      long l1 = k1 ^ 90358792632530L;
      long i2 = k1 ^ 91033948781961L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k1 << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int i1 = 0;
      String s = "<encrypted string table #1 — raw/blobs/NoRotate/1.txt>";
      int j1 = 970 /* encrypted table #0, raw/blobs/NoRotate/0.txt */;
      char c0 = 16;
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
                     d = astring;
                     e = new String[6];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int j = 1; j < 8; j++) {
                        abyte2[j] = (byte)(k1 << j * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long k = 8073875557028835454L;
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
                        new PropertyReference1Impl(NoRotate.class, b<"x">(32712, 4828590084148789017L ^ k1), b<"x">(29384, 1660346566585872927L ^ k1), 0)
                     };
                     w = akproperty;
                     v = new NoRotate(i2);
                     D = SettingFactory.r(v, b<"x">(2065, 6923329517876676804L ^ k1), true, null, null, (int)i, l1, null);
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

                  s = "\u00d1g\u00b6\u00aaJ\u00db\t\u00c7\u001d\u00ff\u00d2rL\u00bbJ((\u00bes\u00b2i\u0099\u00fbKG\u008f\u00f9\u008a\u00c9\u00f1\u00e5KJl\u00a4\t8\u0013\u008a*\u00bf\u0081\u0096\u00f2\u00c9*\u009d\u00c5\u00c6\u00cdu\u00ce<\u008c\u00d3le";
                  j1 = "\u00d1g\u00b6\u00aaJ\u00db\t\u00c7\u001d\u00ff\u00d2rL\u00bbJ((\u00bes\u00b2i\u0099\u00fbKG\u008f\u00f9\u008a\u00c9\u00f1\u00e5KJl\u00a4\t8\u0013\u008a*\u00bf\u0081\u0096\u00f2\u00c9*\u009d\u00c5\u00c6\u00cdu\u00ce<\u008c\u00d3le"
                     .length();
                  c0 = 16;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 22116;
      if (e[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ae", exception);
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
         e[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[i];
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
         throw new RuntimeException("su/catlean/ae" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
