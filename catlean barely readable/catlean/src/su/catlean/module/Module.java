package su.catlean.module;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Gofra;
import su.catlean.interfaces.IEntity;
import su.catlean.model.types.fh;
import su.catlean.setting.Keybind;

public abstract class Module implements fh, cj {
   @NotNull
   private final String A;
   @NotNull
   private final SubCategory m;
   @NotNull
   private final List K;
   @NotNull
   private final List l;
   @NotNull
   private final List k;
   @NotNull
   private final String f;
   @NotNull
   private final BoolSetting E;
   @NotNull
   private final KeybindSetting b;
   private static int z;
   private static final long bb = xf.a(2049891064759752064L, 8780640985088441788L, MethodHandles.lookup().lookupClass()).a(110361205345949L);
   private static final String[] cb;
   private static final String[] db;
   private static final Map eb = new HashMap(13);
   private static final long[] ib;
   private static final Integer[] jb;
   private static final Map kb;

   public Module(@NotNull String var1, long var2, @NotNull SubCategory var4, @NotNull List var5) {
      var2 = bb ^ var2;
      long k1 = var2 ^ 84080417779931L;
      int i = (int)((var2 ^ 84080417779931L) >>> 32);
      int j = (int)((var2 ^ 84080417779931L) << 32 >>> 48);
      int kx = (int)(k1 << 48 >>> 48);
      long lx = var2 ^ 46148613740455L;
      long i1 = var2 ^ 134693093230596L;
      Intrinsics.checkNotNullParameter(var1, a<"p">(9775, 8417367543207995220L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"p">(9842, 3479476779464566528L ^ var2));
      Intrinsics.checkNotNullParameter(var5, a<"p">(4619, 2807103209805157244L ^ var2));
      super();
      this.A = var1;
      this.m = var4;
      this.K = var5;
      this.l = new ArrayList();
      this.k = new ArrayList();
      StringBuilder stringbuilder = new StringBuilder();
      StringBuilder stringbuilder1 = stringbuilder;
      boolean flag = false;
      CharSequence charsequence1 = this.A;
      String[] astring = new String[]{"-"};
      Iterable iterable = StringsKt.split$default(charsequence1, astring, false, 0, d<"j">(4433, 4026292200197735254L ^ var2), null);
      boolean flag1 = false;
      Iterator iterator = iterable.iterator();

      while (true) {
         if (iterator.hasNext()) {
            Object object = iterator.next();
            String s = (String)object;
            boolean flag2 = false;
            if (var2 <= 0L) {
               break;
            }

            StringBuilder stringbuilder3 = stringbuilder1;
            String s1 = s;

            label35: {
               try {
                  j1 = s1.length();
                  if (var2 <= 0L) {
                     break label35;
                  }

                  if (j1 > 0) {
                     j1 = 1;
                     break label35;
                  }
               } catch (NumberFormatException numberformatexception) {
                  throw xm.a<"m">(numberformatexception, 2828095038209254098L, var2);
               }

               j1 = 0;
            }

            String s4;
            if (j1 != 0) {
               StringBuilder stringbuilder4 = new StringBuilder();
               char c0 = s.charAt(0);
               StringBuilder stringbuilder2 = stringbuilder4;
               byte b0 = 0;
               String s2 = String.valueOf(c0);
               Intrinsics.checkNotNull(s2, a<"p">(2042, 8712111907518383750L ^ var2));
               String s3 = s2.toUpperCase(Locale.ROOT);
               Intrinsics.checkNotNullExpressionValue(s3, a<"p">(22638, 8581663713540856070L ^ var2));
               CharSequence charsequence = s3;
               stringbuilder3 = stringbuilder1;
               StringBuilder stringbuilder5 = stringbuilder2.append((Object)charsequence);
               b0 = 1;
               String s5 = s.substring(b0);
               Intrinsics.checkNotNullExpressionValue(s5, a<"p">(7634, 2808230058593262753L ^ var2));
               s4 = stringbuilder5.append(s5).toString();
            } else {
               s4 = s;
            }

            stringbuilder3.append(s4);
            stringbuilder1.append((char)d<"j">(30444, 6655468616646632680L ^ var2));
            StringsKt.trim(stringbuilder1);
            if (var2 >= 0L) {
               continue;
            }
         }

         this.f = stringbuilder.toString();
         this.E = SettingFactory.r(this, a<"p">(3423, 6852340635162053665L ^ var2), false, null, null, d<"j">(13219, 1952310585016836515L ^ var2), i1, null);
         this.b = SettingFactory.B(
            i,
            this,
            a<"p">(7910, 5608463797643779993L ^ var2),
            new Keybind(0, lx, false, false, d<"j">(27242, 385759566026487913L ^ var2), null),
            (char)j,
            null,
            null,
            d<"j">(16166, 8289261066622692644L ^ var2),
            (short)kx,
            null
         );
         break;
      }
   }

   @NotNull
   public final String g() {
      return this.A;
   }

   @NotNull
   public final SubCategory Z() {
      return this.m;
   }

   @NotNull
   public final List K() {
      return this.K;
   }

   @NotNull
   @Override
   public List o() {
      return this.l;
   }

   @NotNull
   @Override
   public List e() {
      return this.k;
   }

   @NotNull
   public final String B() {
      return this.f;
   }

   public boolean l(long var1) {
      var1 = bb ^ var1;
      long i = var1 ^ 71761267223004L;
      return (Boolean)this.E.p(this, i, x[0]);
   }

   public void S(boolean var1, int var2, short var3, int var4) {
      long i = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ bb;
      long j = i ^ 89254674903314L;
      this.E.E(this, j, x[0], var1);
   }

   @NotNull
   public Keybind u(short var1, short var2, int var3) {
      long i = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ bb;
      long j = i ^ 36301804610747L;
      return (dd)this.b.p(this, j, x[1]);
   }

   public void A(long var1, @NotNull Keybind var3) {
      var1 = bb ^ var1;
      long i = var1 ^ 69513575156126L;
      Intrinsics.checkNotNullParameter(var3, a<"p">(20972, 8283127462241069832L ^ var1));
      this.b.E(this, i, x[1], var3);
   }

   public final boolean F(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Module.txt]
   }

   @Override
   public void W(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Module.txt]
   }

   @Override
   public void z(long var1) {
      long j2 = var1 ^ 94033093529014L;
      int i = (int)((var1 ^ 94033093529014L) >>> 32);
      int j = (int)((var1 ^ 94033093529014L) << 32 >>> 48);
      int kx = (int)(j2 << 48 >>> 48);
      int lx = (int)((var1 ^ 53079261456443L) >>> 32);
      int i1 = (int)((var1 ^ 53079261456443L) << 32 >>> 32);
      j2 = var1 ^ 34155666175559L;
      int j1 = (int)((var1 ^ 34155666175559L) >>> 32);
      int k1 = (int)((var1 ^ 34155666175559L) << 32 >>> 48);
      int l1 = (int)(j2 << 48 >>> 48);
      long i2 = var1 ^ 76343872289167L;
      this.S(true, i, (short)j, kx);
      Gofra.INSTANCE.unplug(this);
      Gofra.INSTANCE.plug(this);
      this.D(lx, i1);
      vo.E(
         i2,
         vo.W,
         this.f,
         da.g(this, a<"p">(17990, 5877190581005084506L ^ var1), j1, new Object[0], (short)k1, (char)l1, true),
         1,
         gi.ENABLED,
         null,
         d<"j">(32694, 7328050458603228630L ^ var1),
         null
      );
   }

   public final void u(@NotNull String var1, long var2) {
      var2 = bb ^ var2;
      long i = var2 ^ 131169710178591L;
      long j = var2 ^ 1314828838811L;
      Intrinsics.checkNotNullParameter(var1, a<"p">(26853, 3123555706695232244L ^ var2));
      this.p(j);
      da.T(this, var1, false, i, 2, null);
   }

   @Override
   public void p(long var1) {
      long i2 = var1 ^ 14434822883636L;
      int i = (int)((var1 ^ 14434822883636L) >>> 32);
      int j = (int)((var1 ^ 14434822883636L) << 32 >>> 48);
      int kx = (int)(i2 << 48 >>> 48);
      i2 = var1 ^ 78844510335685L;
      int lx = (int)((var1 ^ 78844510335685L) >>> 32);
      int i1 = (int)((var1 ^ 78844510335685L) << 32 >>> 48);
      int j1 = (int)(i2 << 48 >>> 48);
      long k1 = var1 ^ 101829145694636L;
      long l1 = var1 ^ 32754062195981L;
      this.S(false, i, (short)j, kx);
      Gofra.INSTANCE.unplug(this);
      this.P(k1);
      vo.E(
         l1,
         vo.W,
         this.f,
         da.g(this, a<"p">(14587, 5963266920383946089L ^ var1), lx, new Object[0], (short)i1, (char)j1, true),
         1,
         gi.DISABLED,
         null,
         d<"j">(13948, 5553277660425502873L ^ var1),
         null
      );
   }

   public void D(int var1, int var2) {
   }

   public void P(long var1) {
   }

   @NotNull
   public final Vec3 h(@NotNull Entity var1, long var2) {
      var2 = bb ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"p">(6001, 8601811659327074028L ^ var2));
      Vec3 vec3 = ((IEntity)var1).catLean$getPosition();
      Intrinsics.checkNotNullExpressionValue(vec3, a<"p">(22971, 3739920300713222190L ^ var2));
      return vec3;
   }

   static {
      long l1 = bb ^ 100966801733090L;
      xm.a<"m">(0, 1880011946663121667L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[18];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/Module/1.txt>";
      int k1 = 1942 /* encrypted table #0, raw/blobs/Module/0.txt */;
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
                     cb = astring;
                     db = new String[18];
                     kb = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[7];
                     int j = 0;
                     String s = "\u0013/\u00d6x\u00f5(\u0091\u001dc\u0010U\u000b\u00ebR#\u009c\u00d0\u0010\u0080W\u00ce[B\u00f4\u00fb\u009d\u000b\u00ba\u00f5\u00b9\u009d\u00ae\u00b9\t>\u00d6]F\u0096\u0083";
                     int kx = "\u0013/\u00d6x\u00f5(\u0091\u001dc\u0010U\u000b\u00ebR#\u009c\u00d0\u0010\u0080W\u00ce[B\u00f4\u00fb\u009d\u000b\u00ba\u00f5\u00b9\u009d\u00ae\u00b9\t>\u00d6]F\u0096\u0083"
                        .length();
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
                           long lx = j2;
                           byte[] abyte1 = cipher.doFinal(
                              new byte[]{
                                 (byte)(lx >>> 56),
                                 (byte)(lx >>> 48),
                                 (byte)(lx >>> 40),
                                 (byte)(lx >>> 32),
                                 (byte)(lx >>> 24),
                                 (byte)(lx >>> 16),
                                 (byte)(lx >>> 8),
                                 (byte)lx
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
                                 if (b0 >= kx) {
                                    ib = along;
                                    jb = new Integer[7];
                                    KProperty[] akproperty = new KProperty[]{
                                       new MutablePropertyReference1Impl(
                                          Module.class, a<"p">(19536, 3826520664385810539L ^ l1), a<"p">(32138, 8486692767022301628L ^ l1), 0
                                       ),
                                       new MutablePropertyReference1Impl(
                                          Module.class, a<"p">(24313, 6258632162179572428L ^ l1), a<"p">(14252, 6705306787521203093L ^ l1), 0
                                       )
                                    };
                                    x = akproperty;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 s = "=\u00ec\u00e6\u00f6\u001f\u00a8\u00be\u0085\u00b6.\u00b5Z\u00bd\u00c5\u0091\u00b2";
                                 kx = "=\u00ec\u00e6\u00f6\u001f\u00a8\u00be\u0085\u00b6.\u00b5Z\u00bd\u00c5\u0091\u00b2".length();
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

                  s1 = "\u00b6\u0015\u0015\u00e3\u00eb\u00b0\u00e8\u001eM\u00ac(\u00e8HF\u00e5t,\u00a3s\u00a4J\tK\u00e7\u00fe\u00ce\u00db0\u00fb\u008ei\u00d4\u00a1Gg\u00ea[B+\u0018\u0010\u00c6\u0006\u0082\u009a\u008c'\u00c05\u00b1\u00c8\u0097\u00f9\u00b7\u009a\u0083f";
                  k1 = "\u00b6\u0015\u0015\u00e3\u00eb\u00b0\u00e8\u001eM\u00ac(\u00e8HF\u00e5t,\u00a3s\u00a4J\tK\u00e7\u00fe\u00ce\u00db0\u00fb\u008ei\u00d4\u00a1Gg\u00ea[B+\u0018\u0010\u00c6\u0006\u0082\u009a\u008c'\u00c05\u00b1\u00c8\u0097\u00f9\u00b7\u009a\u0083f"
                     .length();
                  c0 = '(';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void F(int var0) {
      z = var0;
   }

   public static int j() {
      return z;
   }

   public static int E() {
      int i = j();

      try {
         return i == 0 ? 14 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw b(numberformatexception);
      }
   }

   private static NumberFormatException b(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int lx;
         if ((lx = 255 & var0[kx]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 10015;
      if (db[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])eb.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               eb.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_7", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = cb[i].getBytes("ISO-8859-1");
         db[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return db[i];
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
         throw new RuntimeException("su/catlean/_7" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 29797;
      if (jb[i] == null) {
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
         long j = ib[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])kb.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               kb.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_7", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         jb[i] = kx;
      }

      return jb[i];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int kx = d(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/_7" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
