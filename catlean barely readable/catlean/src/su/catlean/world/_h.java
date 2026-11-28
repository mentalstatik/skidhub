package su.catlean.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.combat.AbstractBlockAuraBase;

public final class _h extends AbstractBlockAuraBase {
   @NotNull
   public static final _h w;
   static final KProperty[] D;
   @NotNull
   private static final EnumSetting R;
   @NotNull
   private static final EnumSetting J;
   private static final long c = xf.a(9202953571376992795L, -2947699532905840383L, MethodHandles.lookup().lookupClass()).a(50669466639057L);
   private static final String[] e;
   private static final String[] g;
   private static final Map n = new HashMap(13);
   private static final long[] C;
   private static final Integer[] L;
   private static final Map P;

   private _h(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 13411792113622L;
      super(
         c<"q">(4500, 3231922424646588965L ^ var1),
         SubCategories.s(),
         f<"v">(14393, 5844156291341275102L ^ var1),
         i,
         false,
         f<"v">(32433, 332249705729132884L ^ var1),
         null
      );
   }

   private final _b V(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 64607600882008L;
      return (_b)R.p(this, i, D[0]);
   }

   private final void Z(_b var1, long var2) {
      var2 = c ^ var2;
      long i = var2 ^ 43606445336937L;
      R.E(this, i, D[0], var1);
   }

   private final dv b(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 43031188442206L;
      return (dv)J.p(this, i, D[1]);
   }

   private final void E(dv var1, long var2) {
      var2 = c ^ var2;
      long i = var2 ^ 49950123515819L;
      J.E(this, i, D[1], var1);
   }

   @Flow
   public final void l(@NotNull PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_h.txt]
   }

   private final void k(Player param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_h.txt]
   }

   @NotNull
   @Override
   protected List t(long var1) {
      return CollectionsKt.listOf(Blocks.COBWEB);
   }

   @NotNull
   @Override
   protected t2 N() {
      return t2.NONE;
   }

   static {
      long l1 = c ^ 98850321174788L;
      long i2 = l1 ^ 85884116290861L;
      long j2 = l1 ^ 74041647676489L;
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
      String s1 = "<encrypted string table #1 — raw/blobs/_h/1.txt>";
      int k1 = 1447 /* encrypted table #0, raw/blobs/_h/0.txt */;
      char c0 = '0';
      int k2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int j3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = c(abyte2).intern();
            switch (j3) {
               case 0:
                  astring[j1++] = s3;
                  if ((k2 += c0) >= k1) {
                     e = astring;
                     g = new String[10];
                     P = new HashMap(13);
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
                     String s = ">\u00bax\u000b\u0085\u001a>s\u00da\u00a4`\u001f\u0090C\u00f7\u00f4n\u00ef\u008a\u00ff\u0087z\u0099#";
                     int k = ">\u00bax\u000b\u0085\u001a>s\u00da\u00a4`\u001f\u0090C\u00f7\u00f4n\u00ef\u008a\u00ff\u0087z\u0099#".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        j3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        j3 = j++;
                        long l2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = l2;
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
                           switch (b2) {
                              case 0:
                                 along1[j3] = i3;
                                 if (b0 >= k) {
                                    C = along;
                                    L = new Integer[5];
                                    KProperty[] akproperty = new KProperty[]{
                                       new MutablePropertyReference1Impl(
                                          _h.class, c<"q">(21662, 5757794700094877007L ^ l1), c<"q">(16084, 5220667446830483206L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          _h.class, c<"q">(18279, 280763812017946300L ^ l1), c<"q">(591, 8581809423883074453L ^ l1), 0
                                       )
                                    };
                                    D = akproperty;
                                    w = new _h(j2);
                                    R = SettingFactory.P(
                                       w, c<"q">(26558, 1148090913247993451L ^ l1), _b.AUTO, i2, null, null, f<"v">(30500, 2902594122107826849L ^ l1), null
                                    );
                                    J = SettingFactory.P(w, c<"q">(12146, 6846745989559867041L ^ l1), dv.ON, i2, null, null, f<"v">(1416, 5671467105083113482L ^ l1), null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j3] = i3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "k\u0018\u001f\\l\u001c\u0015\u009a1\u00f8\u00a0M\u00d4q\u00da\u00ae";
                                 k = "k\u0018\u001f\\l\u001c\u0015\u009a1\u00f8\u00a0M\u00d4q\u00da\u00ae".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j3 = j++;
                           l2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k2 += c0) < k1) {
                     c0 = s1.charAt(k2);
                     continue label54;
                  }

                  s1 = "\u00faDp.\u00af\u00df-)\u00da\u00daWJ\u00a6\f\u00c6\u0093\u00c3Uq\u009c\u00d8\u00b5\u00fb\u00c3+(\u0083\u00b7\u00b2\u00d5\u00ad\u0089\u0016\u00a6\u0012\u00cdf\u0085\u00a1\u001ce\\\u00ac\u00ac\t\u00fd\u00a1\u0005$\u001e\u00ee\u00a6\u0012K^\u0086\u0010\u0019cE\n\u00dd\u00b9\u00b1n\u009d\u00d0WnJ\u001f{\u009b";
                  k1 = "\u00faDp.\u00af\u00df-)\u00da\u00daWJ\u00a6\f\u00c6\u0093\u00c3Uq\u009c\u00d8\u00b5\u00fb\u00c3+(\u0083\u00b7\u00b2\u00d5\u00ad\u0089\u0016\u00a6\u0012\u00cdf\u0085\u00a1\u001ce\\\u00ac\u00ac\t\u00fd\u00a1\u0005$\u001e\u00ee\u00a6\u0012K^\u0086\u0010\u0019cE\n\u00dd\u00b9\u00b1n\u009d\u00d0WnJ\u001f{\u009b"
                     .length();
                  c0 = '8';
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            j3 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 26361;
      if (g[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])n.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_h", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = e[i].getBytes("ISO-8859-1");
         g[i] = c(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[i];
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
         throw new RuntimeException("su/catlean/_h" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int f(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 23210;
      if (L[i] == null) {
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
         long j = C[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])P.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               P.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_h", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         L[i] = k;
      }

      return L[i];
   }

   private static int f(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = f(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/_h" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
