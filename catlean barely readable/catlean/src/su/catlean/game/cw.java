package su.catlean.game;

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
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class cw {
   @NotNull
   private final String q;
   private final float A;
   @NotNull
   private final SoundEvent j;
   private static int M;
   private static final long a = xf.a(6519498080159236474L, -3359995888579479310L, MethodHandles.lookup().lookupClass()).a(143062607429039L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public cw(@NotNull String var1, float var2, long var3) {
      var3 = a ^ var3;
      long i = var3 ^ 79931322318940L;
      Intrinsics.checkNotNullParameter(var1, a<"i">(15159, 4951733072867316653L ^ var3));
      super();
      this.q = var1;
      this.A = var2;
      String s = this.q;
      Identifier identifier = q4.Q(a<"i">(23967, 3946446300458169602L ^ var3) + s, i);
      SoundEvent soundevent = SoundEvent.createVariableRangeEvent(identifier);
      Intrinsics.checkNotNullExpressionValue(soundevent, a<"i">(24667, 2631163291077183680L ^ var3));
      this.j = soundevent;
      Registry.register(BuiltInRegistries.SOUND_EVENT, identifier, this.j);
   }

   @NotNull
   public final String y() {
      return this.q;
   }

   public final float X() {
      return this.A;
   }

   public final void a(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 72455204506854L;
      lz.B(i).executeIfPossible(cw::C);
   }

   public final void C(short var1, char var2, int var3, @NotNull Vec3 var4) {
      long i = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long i1 = i ^ 55876316307482L;
      int jx = (int)((i ^ 55876316307482L) >>> 48);
      int k = (int)((i ^ 55876316307482L) << 16 >>> 48);
      int l = (int)(i1 << 32 >>> 32);
      Intrinsics.checkNotNullParameter(var4, a<"i">(11302, 2570290905449627440L ^ i));
      this.h((short)jx, (short)k, var4.x, var4.y, var4.z, l);
   }

   public final void h(short var1, short var2, double var3, double var5, double var7, int var9) {
      long i = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var9 << 32 >>> 32) ^ a;
      long jx = i ^ 107961830480675L;
      lz.B(jx).executeIfPossible(cw::P);
   }

   @NotNull
   public final String K() {
      return this.q;
   }

   public final float G() {
      return this.A;
   }

   @NotNull
   public final cw X(long var1, @NotNull String var3, float var4) {
      var1 = a ^ var1;
      long i = var1 ^ 112234999021372L;
      Intrinsics.checkNotNullParameter(var3, a<"i">(24297, 2813058980854358084L ^ var1));
      return new cw(var3, var4, i);
   }

   public static cw a(cw var0, String var1, float var2, int var3, Object var4, long var5) {
      var5 = a ^ var5;
      long i = var5 ^ 20267288133390L;
      int[] aint = xm.a<"m">(4324136495813717718L, var5);

      int jx;
      label39: {
         label38: {
            try {
               jx = var3 & 1;
               if (aint != null) {
                  break label39;
               }

               if (jx == 0) {
                  break label38;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, 4343042127025891053L, var5);
            }

            var1 = var0.q;
         }

         jx = var3 & 2;
      }

      if (jx != 0) {
         var2 = var0.A;
      }

      try {
         cw cw = var0.X(i, var1, var2);
         int k = xm.a<"m">(4353379310058048113L, var5);
         if (var5 >= 0L) {
            if (k != 0) {
               return cw;
            }

            k = 5;
         }

         xm.a<"m">(new int[k], 4389437130957598429L, var5);
         return cw;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 4343042127025891053L, var5);
      }
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 49741454101654L;
      String s = this.q;
      float f = this.A;
      return a<"i">(14011, 6463796379310622249L ^ i) + s + a<"i">(1526, 1570813056619099489L ^ i) + f + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 61947573131478L;
      int k = this.q.hashCode();
      int[] aint1 = xm.a<"m">(-1118205732168949073L, i);
      k = k * (int)e + Float.hashCode(this.A);
      int[] aint = aint1;
      if (aint != null) {
         int jx = xm.a<"m">(-1087439744431911006L, i);
         xm.a<"m">(++jx, -1087857313578124813L, i);
      }

      return k;
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/cw.txt]
   }

   private static final void C(cw var0) {
      long i = a ^ 65429960436463L;
      long jx = i ^ 46517616777165L;
      SoundManager soundmanager = lz.B(jx).getSoundManager();
      SoundEvent soundevent = var0.j;
      SoundSource soundsource = SoundSource.VOICE;
      RandomSource randomsource = SoundInstance.createUnseededRandom();
      soundmanager.play((SoundInstance)(new wo(soundevent, soundsource, randomsource)));
   }

   private static final void P(double var0, double var2, double var4, cw var6) {
      long i = a ^ 5977692038409L;
      long jx = i ^ 57859001540475L;
      lz.M(jx).playLocalSound(var0, var2, var4, var6.j, SoundSource.PLAYERS, var6.A, 1.0F, true);
   }

   public static void N(int var0) {
      M = var0;
   }

   public static int m() {
      return M;
   }

   public static int U() {
      int i = m();

      try {
         return i == 0 ? 80 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long j1 = a ^ 24418559219263L;
      xm.a<"m">(104, -111739059358214572L, j1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(j1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int l = 0;
      String s = "\u00a5\u000f\u00b7\u00b3\u00c5\u00a5h\u00a5\u00b3\u0094^\u00d1}\u0003:\u00fe\u0010h\u00fa\u0082\u009c\u00ebu\u00fdb\u00f8\u008d\u00e1Q\u00dfroJ \u00d8\u0092@\u00fc Ac\u00dcr\u00ff\u00f9\u0092?\u0085\u00b8\u0091y\u001d\u001a\u00a2\u00be?>\u0014\u00ae\u008c\u0099\u00c43{y7\u0018F\u00e2\u001d%\u00eaU?\u0018\u0002\u0083<\u0082\u000f\u00a0J\u00ea\u009f\\Ig^os\u00800\"\u0006\u00d6(((!9\bI\u00f2\u0093Y\u00f8\u00fa\u00bb\u0099c\u001fp\u001f\u00ddO\u0085s5\u00d4?\u0083TN\u00d0*\u00b0\u00fdtLi\u009a\te\u00afm\f+\u00d2\u00d1\u00dc";
      int i1 = "\u00a5\u000f\u00b7\u00b3\u00c5\u00a5h\u00a5\u00b3\u0094^\u00d1}\u0003:\u00fe\u0010h\u00fa\u0082\u009c\u00ebu\u00fdb\u00f8\u008d\u00e1Q\u00dfroJ \u00d8\u0092@\u00fc Ac\u00dcr\u00ff\u00f9\u0092?\u0085\u00b8\u0091y\u001d\u001a\u00a2\u00be?>\u0014\u00ae\u008c\u0099\u00c43{y7\u0018F\u00e2\u001d%\u00eaU?\u0018\u0002\u0083<\u0082\u000f\u00a0J\u00ea\u009f\\Ig^os\u00800\"\u0006\u00d6(((!9\bI\u00f2\u0093Y\u00f8\u00fa\u00bb\u0099c\u001fp\u001f\u00ddO\u0085s5\u00d4?\u0083TN\u00d0*\u00b0\u00fdtLi\u009a\te\u00afm\f+\u00d2\u00d1\u00dc"
         .length();
      char c0 = 16;
      int k1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[l++] = s2;
                  if ((k1 += c0) >= i1) {
                     b = astring;
                     c = new String[7];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long jx = -8213725972265777400L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(jx >>> 56),
                           (byte)(jx >>> 48),
                           (byte)(jx >>> 40),
                           (byte)(jx >>> 32),
                           (byte)(jx >>> 24),
                           (byte)(jx >>> 16),
                           (byte)(jx >>> 8),
                           (byte)jx
                        }
                     );
                     long l1 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     e = l1;
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[l++] = s2;
                  if ((k1 += c0) < i1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "\u0098X\u0011\u00bd\u00ac\u00e6bJ\u0094\u00bb\u0012\u009f\u0002\u00ea\u0098\r \u0081k\r|\u0082)5\u0084\u00c7\u001a\u00f5\b\u00ba\u0091\u00af\u00a6\u00bf\u0003\u0093i\u0006q\u00cf*\u00a8\u00f0GgG\u00a54\u00b4";
                  i1 = "\u0098X\u0011\u00bd\u00ac\u00e6bJ\u0094\u00bb\u0012\u009f\u0002\u00ea\u0098\r \u0081k\r|\u0082)5\u0084\u00c7\u001a\u00f5\b\u00ba\u0091\u00af\u00a6\u00bf\u0003\u0093i\u0006q\u00cf*\u00a8\u00f0GgG\u00a54\u00b4"
                     .length();
                  c0 = 16;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 21772;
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
            throw new RuntimeException("su/catlean/cw", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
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
      long jx = (Long)var3[1];
      String s = a(i, jx);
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
         throw new RuntimeException("su/catlean/cw" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
