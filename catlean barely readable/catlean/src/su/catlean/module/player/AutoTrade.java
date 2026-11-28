package su.catlean.module.player;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.phys.EntityHitResult;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;
import su.catlean.net.su;
import su.catlean.setting.ItemList;

public final class AutoTrade extends Module {
   @NotNull
   public static final AutoTrade T;
   static final KProperty[] t;
   @NotNull
   private static final BoolSetting w;
   @NotNull
   private static final ItemListSetting O;
   @NotNull
   private static final BoolSetting Y;
   @NotNull
   private static final ItemListSetting B;
   @NotNull
   private static final IntSetting S;
   @NotNull
   private static final IntSetting q;
   private static int n;
   private static int h;
   private static int v;
   @NotNull
   private static final Map c;
   private static final long a = xf.a(9009535750588706045L, 523547582475301884L, MethodHandles.lookup().lookupClass()).a(100533042441727L);
   private static final String[] d;
   private static final String[] e;
   private static final Map g = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map o;

   private AutoTrade(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 40512744487245L;
      super(b<"m">(20656, 3948945923232837066L ^ var1), SubCategories.K(), null, ix, 4, null);
   }

   private final boolean k(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 73411623653497L;
      return (Boolean)w.p(this, ix, t[0]);
   }

   private final ItemList Q(char var1, char var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 7620032391788L;
      return (s4)O.p(this, jx, t[1]);
   }

   private final void w(int var1, int var2, s4 var3, short var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      long jx = ix ^ 37279817719013L;
      O.E(this, jx, t[1], var3);
   }

   private final boolean T(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 70540573142572L;
      return (Boolean)Y.p(this, ix, t[2]);
   }

   private final ItemList f(short var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 79837350587533L;
      return (s4)B.p(this, jx, t[3]);
   }

   private final void r(long var1, s4 var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 36293840616267L;
      B.E(this, ix, t[3], var3);
   }

   private final int X(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 44805930670559L;
      return ((Number)S.p(this, ix, t[4])).intValue();
   }

   private final void X(int var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 67664757956016L;
      S.E(this, ix, t[4], var1);
   }

   private final int m(char var1, long var2) {
      long ix = ((long)var1 << 48 | var2 << 16 >>> 16) ^ a;
      long jx = ix ^ 40777011864777L;
      return ((Number)q.p(this, jx, t[5])).intValue();
   }

   private final void l(char var1, int var2, int var3, char var4) {
      long ix = ((long)var1 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      long jx = ix ^ 38559174507704L;
      q.E(this, jx, t[5], var2);
   }

   @Flow
   private final void r(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoTrade.txt]
   }

   private final boolean Q(long param1, short param3, MerchantOffer param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoTrade.txt]
   }

   private static final boolean z(Entry param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoTrade.txt]
   }

   private static final boolean K(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final Unit j(Entity var0) {
      long ix = a ^ 90280329441665L;
      long jx = ix ^ 50719349613758L;
      long k = ix ^ 76702949277955L;
      long l = ix ^ 67553633352122L;
      EntityHitResult entityhitresult = new EntityHitResult(var0, var0.getBoundingBox().getCenter());
      lz.j(k).interact((Player)lz.l(jx), var0, entityhitresult, InteractionHand.MAIN_HAND);
      v = var0.getId();
      n = T.X(l);
      return Unit.INSTANCE;
   }

   static {
      long l1 = a ^ 2750728585995L;
      long i2 = l1 ^ 6913970534106L;
      long j2 = l1 ^ 20491914064119L;
      long k2 = l1 ^ 129792874977734L;
      long l2 = l1 ^ 54981608235691L;
      long i3 = l1 ^ 58655327030899L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[28];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/AutoTrade/1.txt>";
      int k1 = 3735 /* encrypted table #0, raw/blobs/AutoTrade/0.txt */;
      char c0 = ' ';
      int j3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j3, j3 + c0);
         int i4 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (i4) {
               case 0:
                  astring[j1++] = s3;
                  if ((j3 += c0) >= k1) {
                     d = astring;
                     e = new String[28];
                     o = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[10];
                     int jx = 0;
                     String s = "Ym:\u00fe\u00a6\u000e\u00b40\u009b4\u0096\u00d8\u009f\u0081fyj'|\u00d6\\Xy/\u00f5T\u009d!l^\u00ea\u0088\u0012\u0093j<\u0091RY\u0011\u00bd\u00a3\u000b\u00c91W\u00f4\u008f\r\u00b4f?{\u001dy\u00d8Rg\u00d9\u00ba\u00d65\u0098d";
                     int k = "Ym:\u00fe\u00a6\u000e\u00b40\u009b4\u0096\u00d8\u009f\u0081fyj'|\u00d6\\Xy/\u00f5T\u009d!l^\u00ea\u0088\u0012\u0093j<\u0091RY\u0011\u00bd\u00a3\u000b\u00c91W\u00f4\u008f\r\u00b4f?{\u001dy\u00d8Rg\u00d9\u00ba\u00d65\u0098d"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        i4 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(i4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i4 = jx++;
                        long k3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = k3;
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
                           long l3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[i4] = l3;
                                 if (b0 >= k) {
                                    i = along;
                                    j = new Integer[10];
                                    KProperty[] akproperty = new KProperty[c<"m">(27474, 3362631404176868021L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       AutoTrade.class, b<"m">(15781, 1106560482244950535L ^ l1), b<"m">(841, 2132711586444330221L ^ l1), 0
                                    );
                                    akproperty[1] = new MutablePropertyReference1Impl(
                                       AutoTrade.class, b<"m">(15693, 5780228971428608743L ^ l1), b<"m">(20003, 4633788413754214808L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       AutoTrade.class, b<"m">(27964, 8442677014608226950L ^ l1), b<"m">(20753, 1329500732724385456L ^ l1), 0
                                    );
                                    akproperty[3] = new MutablePropertyReference1Impl(
                                       AutoTrade.class, b<"m">(18410, 4956919002195525719L ^ l1), b<"m">(22465, 7314231000183902327L ^ l1), 0
                                    );
                                    akproperty[4] = new MutablePropertyReference1Impl(
                                       AutoTrade.class, b<"m">(30177, 5943366207333937732L ^ l1), b<"m">(22305, 2112748633858773142L ^ l1), 0
                                    );
                                    akproperty[5] = new MutablePropertyReference1Impl(
                                       AutoTrade.class, b<"m">(2960, 5115333299602181156L ^ l1), b<"m">(410, 52116081105258024L ^ l1), 0
                                    );
                                    t = akproperty;
                                    T = new AutoTrade(k2);
                                    w = SettingFactory.r(T, b<"m">(326, 7019017194507683578L ^ l1), true, null, null, c<"m">(18376, 3408996772258885152L ^ l1), i3, null);
                                    O = SettingFactory.h(
                                       T,
                                       b<"m">(3176, 6817545766972902359L ^ l1),
                                       new ItemList(null, 1, null, i2),
                                       j2,
                                       null,
                                       null,
                                       c<"m">(22253, 4473331644668362509L ^ l1),
                                       null
                                    );
                                    Y = SettingFactory.r(T, b<"m">(12811, 8630991752825501088L ^ l1), false, null, null, c<"m">(22253, 4473331644668362509L ^ l1), i3, null);
                                    B = SettingFactory.h(
                                       T,
                                       b<"m">(21958, 8178562422344749695L ^ l1),
                                       new ItemList(null, 1, null, i2),
                                       j2,
                                       null,
                                       null,
                                       c<"m">(22253, 4473331644668362509L ^ l1),
                                       null
                                    );
                                    S = SettingFactory.i(
                                       T,
                                       l2,
                                       b<"m">(14042, 8784477091070570873L ^ l1),
                                       c<"m">(22253, 4473331644668362509L ^ l1),
                                       new IntRange(0, c<"m">(10740, 703457737559949328L ^ l1)),
                                       null,
                                       null,
                                       c<"m">(20186, 7021097093546682163L ^ l1),
                                       null
                                    );
                                    q = SettingFactory.i(
                                       T,
                                       l2,
                                       b<"m">(27724, 3139730496126790634L ^ l1),
                                       3,
                                       new IntRange(0, c<"m">(19897, 7391311617917854811L ^ l1)),
                                       null,
                                       null,
                                       c<"m">(21906, 5096823342838627444L ^ l1),
                                       null
                                    );
                                    c = new LinkedHashMap();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = l3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00e2\u0094x\u008far4\u00db\u0089\u00c6Hp\u00be\u0002$]";
                                 k = "\u00e2\u0094x\u008far4\u00db\u0089\u00c6Hp\u00be\u0002$]".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i4 = jx++;
                           k3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j3 += c0) < k1) {
                     c0 = s1.charAt(j3);
                     continue label54;
                  }

                  s1 = "\u00cf\u00eb&\u0098\u001c\u00e0\u00c5\u0087\u0091\u00bd\u00ca\u00f6x\u00cc\u0098\u00b7\u00cc\u0088\u00f4[\u000f\u009b\u00e0RJH?\u00e2\u00f7F\u0010\u00d1\u0018\u00d3dY\u00b8n\u0004 {\u0015F\u00d8\u0090bC\u0091\u00a2\u00e5U\u00d7\u0089\u0011\u00a0\u00e1z";
                  k1 = "\u00cf\u00eb&\u0098\u001c\u00e0\u00c5\u0087\u0091\u00bd\u00ca\u00f6x\u00cc\u0098\u00b7\u00cc\u0088\u00f4[\u000f\u009b\u00e0RJH?\u00e2\u00f7F\u0010\u00d1\u0018\u00d3dY\u00b8n\u0004 {\u0015F\u00d8\u0090bC\u0091\u00a2\u00e5U\u00d7\u0089\u0011\u00a0\u00e1z"
                     .length();
                  c0 = ' ';
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
            i4 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < jx - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 10147;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/an", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[ix].getBytes("ISO-8859-1");
         e[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = b(ix, jx);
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
         throw new RuntimeException("su/catlean/an" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 2545;
      if (j[ix] == null) {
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
         long jx = i[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])o.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               o.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/an", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         j[ix] = k;
      }

      return j[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = c(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/an" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
