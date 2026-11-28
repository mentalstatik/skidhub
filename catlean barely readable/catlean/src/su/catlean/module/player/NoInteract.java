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
import su.catlean.event.events.player.InteractBlockEvent;
import su.catlean.module.Module;

public final class NoInteract extends Module {
   @NotNull
   public static final NoInteract S;
   @NotNull
   private static final BoolSetting n;
   private static final long a = xf.a(-8757816872186680473L, -5524700388114131743L, MethodHandles.lookup().lookupClass()).a(246685213742711L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private NoInteract(byte var1, int var2, int var3) {
      long i = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ a;
      long j = i ^ 26436025403201L;
      super(b<"m">(25081, 3464201430681562840L ^ i), SubCategories.H(), null, j, 4, null);
   }

   private final boolean i(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 70841386093574L;
      return (Boolean)n.p(this, i, P[0]);
   }

   @Flow
   private final void D(InteractBlockEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoInteract.txt]
   }

   static {
      long k1 = a ^ 32028984297728L;
      long j3 = k1 ^ 93979863690689L;
      int l1 = (int)((k1 ^ 93979863690689L) >>> 56);
      int i2 = (int)((k1 ^ 93979863690689L) << 8 >>> 32);
      int j2 = (int)(j3 << 40 >>> 40);
      long k2 = k1 ^ 49667032867286L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k1 << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int i1 = 0;
      String s = "Y\u008c\u00ff\u00b5\u009f\u0017\u0087\u0087\u00ad+\u00fc\u0016\u00e6\u00bf\u00f6T\u00f0\u00ac\u00ba\u00ee\u00de\u00a0\u0006\t\u0095\u00a8\u00ad\u008e\u00c2\u009b\u00e8\u00e0\u0018\u00dd\u0089\u0099%\u00eb\n\u00a4\u0091\u00b1\u00e9\u0092\u0097^\u0011_\u0094\u0090:(\u0000\u00fb \u00dd:\u0018\u00cf\u0099\u00bc\u000f\u0092\u00a0c\u00b7\u0004\u00d0)\u00f1\u00e1\u00ff4\u00f5s\u00c7c\u0004\u00ea\u00a3Z\u00df";
      int j1 = "Y\u008c\u00ff\u00b5\u009f\u0017\u0087\u0087\u00ad+\u00fc\u0016\u00e6\u00bf\u00f6T\u00f0\u00ac\u00ba\u00ee\u00de\u00a0\u0006\t\u0095\u00a8\u00ad\u008e\u00c2\u009b\u00e8\u00e0\u0018\u00dd\u0089\u0099%\u00eb\n\u00a4\u0091\u00b1\u00e9\u0092\u0097^\u0011_\u0094\u0090:(\u0000\u00fb \u00dd:\u0018\u00cf\u0099\u00bc\u000f\u0092\u00a0c\u00b7\u0004\u00d0)\u00f1\u00e1\u00ff4\u00f5s\u00c7c\u0004\u00ea\u00a3Z\u00df"
         .length();
      char c0 = ' ';
      int l2 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++l2, l2 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[i1++] = s2;
                  if ((l2 += c0) >= j1) {
                     c = astring;
                     d = new String[5];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int j = 1; j < 8; j++) {
                        abyte2[j] = (byte)(k1 << j * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long k = 2288286857806052494L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(k >>> 56), (byte)(k >>> 48), (byte)(k >>> 40), (byte)(k >>> 32), (byte)(k >>> 24), (byte)(k >>> 16), (byte)(k >>> 8), (byte)k
                        }
                     );
                     long i3 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     byte b1 = -1;
                     long i = i3;
                     KProperty[] akproperty = new KProperty[]{
                        new PropertyReference1Impl(NoInteract.class, b<"m">(20381, 8710069977721334730L ^ k1), b<"m">(4043, 1949939773838109599L ^ k1), 0)
                     };
                     P = akproperty;
                     S = new NoInteract((byte)l1, i2, j2);
                     n = SettingFactory.r(S, b<"m">(23812, 6145479083756943698L ^ k1), false, null, null, (int)i, k2, null);
                     return;
                  }

                  c0 = s.charAt(l2);
                  break;
               default:
                  astring[i1++] = s2;
                  if ((l2 += c0) < j1) {
                     c0 = s.charAt(l2);
                     continue label37;
                  }

                  s = "\u0083\u00e6H!\u0094rDmv\u00c9[T\u00e7S\u0088\u00a4\u00e3\u0018\\X'\u0019\u00ed\u0089\u00d5h\t[d\u009bt\u00b5 7\u0000\u00ae]\u00baU#\u00c0\u001f&\u00aaq\u0097D\u00cd\u00e5\u008d;\u00dd\u008bqT\u0082\u0082\u00eb'\u00f3\u0092\rL\u00d2\u0090";
                  j1 = "\u0083\u00e6H!\u0094rDmv\u00c9[T\u00e7S\u0088\u00a4\u00e3\u0018\\X'\u0019\u00ed\u0089\u00d5h\t[d\u009bt\u00b5 7\u0000\u00ae]\u00baU#\u00c0\u001f&\u00aaq\u0097D\u00cd\u00e5\u008d;\u00dd\u008bqT\u0082\u0082\u00eb'\u00f3\u0092\rL\u00d2\u0090"
                     .length();
                  c0 = ' ';
                  l2 = -1;
            }

            s1 = s.substring(++l2, l2 + c0);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 11233;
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
            throw new RuntimeException("su/catlean/ay", exception);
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
         throw new RuntimeException("su/catlean/ay" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
