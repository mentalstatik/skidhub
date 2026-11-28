package su.catlean.module.combat;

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
import su.catlean.module.Module;

public final class PigmanAttack extends Module {
   @NotNull
   public static final PigmanAttack S;
   @NotNull
   private static final BoolSetting W;
   @NotNull
   private static final BoolSetting a;
   @NotNull
   private static final BoolSetting M;
   private static final long c = xf.a(-7930129889606965452L, 1509426649624185076L, MethodHandles.lookup().lookupClass()).a(278647836127470L);
   private static final String[] d;
   private static final String[] e;
   private static final Map g = new HashMap(13);

   private PigmanAttack(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 31663828302295L;
      super(b<"l">(23348, 4668906031339164490L ^ var1), SubCategories.H(), null, i, 4, null);
   }

   private final boolean J(long var1, byte var3) {
      long i = (var1 << 8 | (long)var3 << 56 >>> 56) ^ c;
      long j = i ^ 140117785061466L;
      return (Boolean)W.p(this, j, V[0]);
   }

   private final boolean Q(short var1, int var2, short var3) {
      long i = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ c;
      long j = i ^ 17128272447410L;
      return (Boolean)a.p(this, j, V[1]);
   }

   private final boolean x(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 113552536004629L;
      return (Boolean)M.p(this, i, V[2]);
   }

   @Flow
   private final void f(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/PigmanAttack.txt]
   }

   static {
      long l1 = c ^ 17668026083156L;
      long i2 = l1 ^ 101768359836931L;
      long j2 = l1 ^ 89454604622839L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[10];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/PigmanAttack/1.txt>";
      int k1 = 773 /* encrypted table #0, raw/blobs/PigmanAttack/0.txt */;
      char c0 = ' ';
      int k2 = -1;

      label47:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((k2 += c0) >= k1) {
                     d = astring;
                     e = new String[10];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int j = 0;
                     String s = "h\u0004\u00ff\u0097\u00d9\bv\u001a\u00ab\u0094\u00b8\u000b\u0099\u00bc\u00d4Z";
                     int k = "h\u0004\u00ff\u0097\u00d9\bv\u001a\u00ab\u0094\u00b8\u000b\u0099\u00bc\u00d4Z".length();
                     byte b0 = 0;

                     do {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        l2 = j++;
                        long l = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte[] abyte1 = cipher.doFinal(
                           new byte[]{
                              (byte)(l >>> 56),
                              (byte)(l >>> 48),
                              (byte)(l >>> 40),
                              (byte)(l >>> 32),
                              (byte)(l >>> 24),
                              (byte)(l >>> 16),
                              (byte)(l >>> 8),
                              (byte)l
                           }
                        );
                        long i3 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b1 = -1;
                        along[l2] = i3;
                     } while (b0 < k);

                     KProperty[] akproperty = new KProperty[]{
                        new PropertyReference1Impl(PigmanAttack.class, b<"l">(15559, 1278698231141997432L ^ l1), b<"l">(23020, 4597220042263101022L ^ l1), 0),
                        new PropertyReference1Impl(PigmanAttack.class, b<"l">(3301, 7983404150638914399L ^ l1), b<"l">(29960, 7549620610841498292L ^ l1), 0),
                        new PropertyReference1Impl(PigmanAttack.class, b<"l">(880, 5044053523134162123L ^ l1), b<"l">(2802, 5956216907029065034L ^ l1), 0)
                     };
                     V = akproperty;
                     S = new PigmanAttack(i2);
                     W = SettingFactory.r(S, b<"l">(875, 7210586277535163602L ^ l1), true, null, null, (int)along[1], j2, null);
                     a = SettingFactory.r(S, b<"l">(17401, 7445045803495810119L ^ l1), true, null, null, (int)along[0], j2, null);
                     M = SettingFactory.r(S, b<"l">(19421, 167092455953132654L ^ l1), true, null, null, (int)along[0], j2, null);
                     return;
                  }

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k2 += c0) < k1) {
                     c0 = s1.charAt(k2);
                     continue label47;
                  }

                  s1 = "\u008b_\u00c4\u00025\u0015u\u007f\u00e1\u00a8y\u0000\u00ea^\u00ae;|\u0094\u008dg\u001aJ\u00dc0\u0010\u00e3\t\u00a7\u00c5\u00d5\u00be\u00c3\u0083H\u00feKK\u00b8\u0094\u0018/";
                  k1 = "\u008b_\u00c4\u00025\u0015u\u007f\u00e1\u00a8y\u0000\u00ea^\u00ae;|\u0094\u008dg\u001aJ\u00dc0\u0010\u00e3\t\u00a7\u00c5\u00d5\u00be\u00c3\u0083H\u00feKK\u00b8\u0094\u0018/"
                     .length();
                  c0 = 24;
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            l2 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 21038;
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
            throw new RuntimeException("su/catlean/am", exception);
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
         throw new RuntimeException("su/catlean/am" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
