package su.catlean.world;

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
import kotlin.math.MathKt;
import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class ct {
   @NotNull
   private final Player C;
   @NotNull
   private final ch t;
   private boolean T;
   private static final long a = xf.a(2117037056744815579L, -4278488404164152791L, MethodHandles.lookup().lookupClass()).a(258266116528568L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final long h;

   public ct(@NotNull Player var1, @NotNull ch var2, long var3, boolean var5) {
      var3 = a ^ var3;
      Intrinsics.checkNotNullParameter(var1, a<"x">(30921, 825220771130208743L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"x">(25833, 6381338888493100494L ^ var3));
      super();
      this.C = var1;
      this.t = var2;
      this.T = var5;
   }

   @NotNull
   public final Player M() {
      return this.C;
   }

   @NotNull
   public final ch R() {
      return this.t;
   }

   public final boolean Y() {
      return this.T;
   }

   public final void h(boolean var1) {
      this.T = var1;
   }

   @NotNull
   public final String f(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 73547009680915L;
      int j = (int)((var1 ^ 38800100098322L) >>> 32);
      long k = (var1 ^ 38800100098322L) << 32 >>> 32;
      long j2 = var1 ^ 22307364464371L;
      int l = (int)((var1 ^ 22307364464371L) >>> 48);
      int i1 = (int)((var1 ^ 22307364464371L) << 16 >>> 48);
      int j1 = (int)(j2 << 32 >>> 32);

      ChatFormatting chatformatting1;
      label17: {
         try {
            if (my.K(j, k, this.C)) {
               chatformatting1 = ChatFormatting.GREEN;
               break label17;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -7953382289300002538L, var1);
         }

         chatformatting1 = ChatFormatting.WHITE;
      }

      String s1 = chatformatting1.toString();
      String s2 = this.C.getGameProfile().name();
      ChatFormatting chatformatting2 = ChatFormatting.RESET;
      int k2 = MathKt.roundToInt(this.C.getHealth() + this.C.getAbsorptionAmount());
      int l2 = MathKt.roundToInt(lz.l(i).distanceTo((Entity)this.C));
      int k1 = ws.K.L((char)l, this.C, (char)i1, j1);
      int l1 = l2;
      int i2 = k2;
      ChatFormatting chatformatting = chatformatting2;
      String s = s2;
      return s1
         + s
         + chatformatting
         + a<"x">(6960, 2500967115113716888L ^ var1)
         + i2
         + a<"x">(5214, 3974800799981655033L ^ var1)
         + l1
         + a<"x">(19492, 6024483785267645312L ^ var1)
         + k1
         + a<"x">(5829, 300039364090777967L ^ var1);
   }

   @NotNull
   public final Player I() {
      return this.C;
   }

   @NotNull
   public final ch K() {
      return this.t;
   }

   public final boolean Q() {
      return this.T;
   }

   @NotNull
   public final ct R(@NotNull Player var1, @NotNull ch var2, boolean var3, long var4) {
      var4 = a ^ var4;
      long i = var4 ^ 987901827961L;
      Intrinsics.checkNotNullParameter(var1, a<"x">(3323, 3878987545525653327L ^ var4));
      Intrinsics.checkNotNullParameter(var2, a<"x">(31327, 2402144049627134441L ^ var4));
      return new ct(var1, var2, i, var3);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 54019653264119L;
      boolean flag = this.T;
      ch ch = this.t;
      Player player = this.C;
      return a<"x">(16559, 5476442497236100139L ^ i)
         + player
         + a<"x">(16240, 719144882089729008L ^ i)
         + ch
         + a<"x">(26754, 5136978307404254213L ^ i)
         + flag
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 130522956185485L;
      int j = this.C.hashCode();
      j = j * b<"l">(21830, 5518030978906002393L ^ i) + this.t.hashCode();
      return j * b<"l">(18064, 8286830059816747022L ^ i) + Boolean.hashCode(this.T);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ct.txt]
   }

   static {
      long k1 = a ^ 110012804537096L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k1 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[11];
      int i2 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/ct/1.txt>";
      int j2 = 838 /* encrypted table #0, raw/blobs/ct/0.txt */;
      char c0 = 16;
      int k2 = -1;

      label56:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int i3 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte3).intern();
            switch (i3) {
               case 0:
                  astring[i2++] = s3;
                  if ((k2 += c0) >= j2) {
                     b = astring;
                     c = new String[11];
                     g = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int k = 1; k < 8; k++) {
                        abyte4[k] = (byte)(k1 << k * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int l = 0;
                     String s = "\u00ca\u0000\u00f3f$D\u009e\u0083\u00b1\u008c\u00d7w\u0085\u009d\u00c0\u0080";
                     int i1 = "\u00ca\u0000\u00f3f$D\u009e\u0083\u00b1\u008c\u00d7w\u0085\u009d\u00c0\u0080".length();
                     byte b0 = 0;

                     do {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(i3, b0).getBytes("ISO-8859-1");
                        i3 = l++;
                        long j1 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte[] abyte2 = cipher1.doFinal(
                           new byte[]{
                              (byte)(j1 >>> 56),
                              (byte)(j1 >>> 48),
                              (byte)(j1 >>> 40),
                              (byte)(j1 >>> 32),
                              (byte)(j1 >>> 24),
                              (byte)(j1 >>> 16),
                              (byte)(j1 >>> 8),
                              (byte)j1
                           }
                        );
                        long j3 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b2 = -1;
                        along[i3] = j3;
                     } while (b0 < i1);

                     e = along;
                     f = new Integer[2];
                     Cipher cipher;
                     cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte4[i] = (byte)(k1 << i * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long j = -2830061152237055446L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long l2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     byte b1 = -1;
                     h = l2;
                     return;
                  }

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[i2++] = s3;
                  if ((k2 += c0) < j2) {
                     c0 = s1.charAt(k2);
                     continue label56;
                  }

                  s1 = "P\u00f4\u0001\u00fa:\u00cclN\u00e7c\u00bc\u00b1\u00d0+@\u00d38\u00dcs\u0083\u00e7k0\u0001\u0010\u00d3\u00e5\u00bbY\u00f1\u0080\u0013\u00d1\u0099\u0003\u0015\u00ccSp\u0087?";
                  j2 = "P\u00f4\u0001\u00fa:\u00cclN\u00e7c\u00bc\u00b1\u00d0+@\u00d38\u00dcs\u0083\u00e7k0\u0001\u0010\u00d3\u00e5\u00bbY\u00f1\u0080\u0013\u00d1\u0099\u0003\u0015\u00ccSp\u0087?"
                     .length();
                  c0 = 24;
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            i3 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 22423;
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
            throw new RuntimeException("su/catlean/ct", exception);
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
         throw new RuntimeException("su/catlean/ct" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 26865;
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
            throw new RuntimeException("su/catlean/ct", exception);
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
         throw new RuntimeException("su/catlean/ct" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
