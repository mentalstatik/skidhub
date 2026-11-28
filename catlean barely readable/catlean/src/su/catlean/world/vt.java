package su.catlean.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class vt {
   @NotNull
   public static final vt z;
   @NotNull
   private static final Set r;
   private static final long a = xf.a(2564887437530069161L, 6414859519674071398L, MethodHandles.lookup().lookupClass()).a(87000105757300L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private vt() {
   }

   @NotNull
   public final Set I() {
      return r;
   }

   @Nullable
   public final Entity i(char param1, @Nullable Entity param2, int param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vt.txt]
   }

   private final Entity D(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vt.txt]
   }

   private final boolean T(long param1, Entity param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vt.txt]
   }

   private final boolean z(long param1, Entity param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vt.txt]
   }

   private final boolean s(Entity param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vt.txt]
   }

   private final boolean V(long var1, Entity var3) {
      var1 = a ^ var1;
      long i2 = var1 ^ 52224065735014L;
      int i = (int)((var1 ^ 52224065735014L) >>> 32);
      int j = (int)((var1 ^ 52224065735014L) << 32 >>> 48);
      int k = (int)(i2 << 48 >>> 48);
      long l = (var1 ^ 111517358625705L) >>> 32;
      int i1 = (int)((var1 ^ 111517358625705L) << 32 >>> 32);
      long j1 = var1 ^ 133923090588644L;
      long k1 = var1 ^ 39607836388357L;
      String s = xm.a<"m">(657015312786188808L, var1);

      try {
         float fx;
         int l1 = (fx = kk.Q.E(j1, KillAura.I.x(i, j, (short)k).v().j(var3, l, i1)) - this.B(k1)) == 0.0F ? 0 : (fx < 0.0F ? -1 : 1);
         if (s != null) {
            return (boolean)l1;
         }

         if (l1 <= 0) {
            return (boolean)1;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, 594212900228853395L, var1);
      }

      return (boolean)0;
   }

   private final float b(LivingEntity var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 73463513928771L;
      return (float)Math.abs(
         Mth.wrapDegrees(Math.toDegrees(Math.atan2(var1.getZ() - lz.l(i).getZ(), var1.getX() - lz.l(i).getX())) - 90.0) - Mth.wrapDegrees(lz.l(i).getYRot())
      );
   }

   private final float B(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vt.txt]
   }

   public final void m(@NotNull Function0 param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vt.txt]
   }

   private final void q(int param1, char param2, Player param3, char param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vt.txt]
   }

   private final void W(Player param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vt.txt]
   }

   private final boolean i(Player param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vt.txt]
   }

   public final boolean S(int param1, short param2, short param3, @NotNull Player param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vt.txt]
   }

   static {
      long l1 = a ^ 94733591521273L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/vt/1.txt>";
      int k1 = 914 /* encrypted table #0, raw/blobs/vt/0.txt */;
      char c0 = 16;
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     c = new String[7];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int j = 0;
                     String s = "M\u009b\u00d4\u00db\u00ad\u00a6\u0084\u00f1|\u00ba\u001f\u009euX)\r.Z\u0094\u0010+\u00d8\u008e\u008b";
                     int k = "M\u009b\u00d4\u00db\u00ad\u00a6\u0084\u00f1|\u00ba\u001f\u009euX)\r.Z\u0094\u0010+\u00d8\u008e\u008b".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = j++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j2;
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
                           long k2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= k) {
                                    e = along;
                                    f = new Integer[5];
                                    z = new vt();
                                    Item[] aitem = new Item[b<"f">(17480, 3712321332090417724L ^ l1)];
                                    aitem[0] = Items.LEATHER_BOOTS;
                                    aitem[1] = Items.LEATHER_LEGGINGS;
                                    aitem[2] = Items.LEATHER_CHESTPLATE;
                                    aitem[3] = Items.LEATHER_HELMET;
                                    aitem[4] = Items.IRON_BOOTS;
                                    aitem[5] = Items.IRON_LEGGINGS;
                                    aitem[b<"f">(27223, 7198475808780164129L ^ l1)] = Items.IRON_CHESTPLATE;
                                    aitem[b<"f">(27877, 1346149965104945810L ^ l1)] = Items.IRON_HELMET;
                                    r = SetsKt.setOf(aitem);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "u\u00ab\u00b1\u0001K[\u00ad*KV1\u0083\u00b2\u00e4\u00da\u00c0";
                                 k = "u\u00ab\u00b1\u0001K[\u00ad*KV1\u0083\u00b2\u00e4\u00da\u00c0".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = j++;
                           j2 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b2 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u009d\u008b\u00b5\u00e0zF\u0000w\u00e4\u00ff^\u00a8\u0016p\r\u00eep\u0093Z!\u001f?\u00ebvM\u00ec\u00a6O\u00fcL\b\u0010\u00a1\u00c2__x3j \u00d9\"\u0003.\u00f6\u00d8\u00f0\u0084P\u00fc\u0012\u0015\u00f6\u0096\u0012\u00ea\u0002\u008d\u00b3k[\u00e3\u00c6\u00cc\u0099\u00c3\u00004\u0014\u009dU\"\u00bf\u008d\u0017}?\u0092?\u00f3\u00a3`6W\f\"\u00aeh\u00cc\u0082\u00ec\u00d1\u00f2@\u00eegw--\u00f86\u009b\u00b9\u00fas\u00d6I8\"\u008a\u00ab\u0014\u00e9s\u00e0\u0098k|\u0087\u00b1\u0013\u00de\u0002$\u00a2Z\u00ab\u001eB";
                  k1 = "\u009d\u008b\u00b5\u00e0zF\u0000w\u00e4\u00ff^\u00a8\u0016p\r\u00eep\u0093Z!\u001f?\u00ebvM\u00ec\u00a6O\u00fcL\b\u0010\u00a1\u00c2__x3j \u00d9\"\u0003.\u00f6\u00d8\u00f0\u0084P\u00fc\u0012\u0015\u00f6\u0096\u0012\u00ea\u0002\u008d\u00b3k[\u00e3\u00c6\u00cc\u0099\u00c3\u00004\u0014\u009dU\"\u00bf\u008d\u0017}?\u0092?\u00f3\u00a3`6W\f\"\u00aeh\u00cc\u0082\u00ec\u00d1\u00f2@\u00eegw--\u00f86\u009b\u00b9\u00fas\u00d6I8\"\u008a\u00ab\u0014\u00e9s\u00e0\u0098k|\u0087\u00b1\u0013\u00de\u0002$\u00a2Z\u00ab\u001eB"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 14556;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/vt", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         c[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/vt" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 22826;
      if (f[i] == null) {
         byte[] abyte = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long j = e[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])g.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/vt", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = k;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/vt" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
