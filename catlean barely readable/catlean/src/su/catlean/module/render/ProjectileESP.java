package su.catlean.module.render;

import com.mojang.blaze3d.vertex.PoseStack;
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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.event.events.world.EntityRemove;
import su.catlean.model.enums.h;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class ProjectileESP extends Module {
   @NotNull
   public static final ProjectileESP Q;
   static final KProperty[] o;
   @NotNull
   private static final GroupSetting t;
   @NotNull
   private static final BoolSetting y;
   @NotNull
   private static final BoolSetting h;
   @NotNull
   private static final BoolSetting q;
   @NotNull
   private static final BoolSetting j;
   @NotNull
   private static final BoolSetting I;
   @NotNull
   private static final BoolSetting P;
   @NotNull
   private static final BoolSetting H;
   @NotNull
   private static final BoolSetting Y;
   @NotNull
   private static final BoolSetting d;
   @NotNull
   private static final BoolSetting U;
   @NotNull
   private static final BoolSetting Z;
   @NotNull
   private static final EnumSetting r;
   private static final long a = xf.a(1523804594613560214L, 3005037807694989740L, MethodHandles.lookup().lookupClass()).a(154441953088943L);
   private static final String[] c;
   private static final String[] e;
   private static final Map g = new HashMap(13);
   private static final long[] i;
   private static final Integer[] n;
   private static final Map p;

   private ProjectileESP(char var1, int var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 78140547730153L;
      super(b<"u">(23473, 4464671076746478803L ^ ix), SubCategories.V(), null, jx, 4, null);
   }

   private final Condition d(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 4833706490164L;
      return (nl)t.p(this, ix, o[0]);
   }

   private final boolean q(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 72334592503944L;
      return (Boolean)y.p(this, ix, o[1]);
   }

   private final boolean J(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 13439251753453L;
      return (Boolean)h.p(this, ix, o[2]);
   }

   private final boolean i(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 56227043412224L;
      return (Boolean)q.p(this, ix, o[3]);
   }

   private final boolean C(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 12737320041240L;
      return (Boolean)j.p(this, ix, o[4]);
   }

   private final boolean L(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 80537590879044L;
      return (Boolean)I.p(this, ix, o[5]);
   }

   private final boolean M(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 108511938518387L;
      return (Boolean)P.p(this, ix, o[c<"l">(29332, 1740157112085446269L ^ var1)]);
   }

   private final boolean S(int var1, short var2, short var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 98591781639246L;
      return (Boolean)H.p(this, jx, o[c<"l">(21535, 6246588204686250445L ^ ix)]);
   }

   private final boolean f(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 124214363585788L;
      return (Boolean)Y.p(this, ix, o[c<"l">(2830, 6132731881875039842L ^ var1)]);
   }

   private final boolean x(long var1, byte var3) {
      long ix = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;
      long jx = ix ^ 71093951485712L;
      return (Boolean)d.p(this, jx, o[c<"l">(14453, 5042838177177763578L ^ ix)]);
   }

   private final boolean Q(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 120342168992719L;
      return (Boolean)U.p(this, ix, o[c<"l">(21989, 8534653437690232767L ^ var1)]);
   }

   private final boolean T(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 94664282809972L;
      return (Boolean)Z.p(this, ix, o[c<"l">(2609, 705148783523020253L ^ var1)]);
   }

   private final pg X(int var1, byte var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 56 >>> 32 | (long)var3 << 40 >>> 40) ^ a;
      long jx = ix ^ 25877809927990L;
      return (pg)r.p(this, jx, o[c<"l">(22241, 3588606743309766721L ^ ix)]);
   }

   @Flow
   private final void o(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ProjectileESP.txt]
   }

   @Flow
   private final void U(EntityRemove param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ProjectileESP.txt]
   }

   private final void X(PoseStack param1, long param2, Entity param4, wg param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ProjectileESP.txt]
   }

   private final void U(PoseStack param1, Vec3 param2, Player param3, long param4, float param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ProjectileESP.txt]
   }

   private static final boolean A() {
      long ix = a ^ 63024620847051L;
      long jx = ix ^ 69505936121511L;
      return Q.q(jx);
   }

   private static final boolean U() {
      long ix = a ^ 2375685215373L;
      long jx = ix ^ 4725225125345L;
      return Q.q(jx);
   }

   static {
      long l1 = a ^ 77615803551227L;
      long i2 = l1 ^ 5903433590059L;
      long j2 = l1 ^ 102901661755512L;
      long k2 = l1 ^ 45307109200925L;
      long l4 = l1 ^ 89979435443346L;
      int l2 = (int)((l1 ^ 89979435443346L) >>> 48);
      int i3 = (int)((l1 ^ 89979435443346L) << 16 >>> 32);
      int j3 = (int)(l4 << 48 >>> 48);
      long k3 = l1 ^ 118092565162277L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[55];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/ProjectileESP/2.txt>";
      int k1 = 6786 /* encrypted table #0, raw/blobs/ProjectileESP/0.txt */;
      char c0 = 24;
      int l3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l3, l3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((l3 += c0) >= k1) {
                     c = astring;
                     e = new String[55];
                     p = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[26];
                     int jx = 0;
                     String s = "<encrypted string table #3 — raw/blobs/ProjectileESP/3.txt>";
                     int k = 797 /* encrypted table #1, raw/blobs/ProjectileESP/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int i4 = jx++;
                        long j4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = j4;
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
                           long k4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[i4] = k4;
                                 if (b0 >= k) {
                                    i = along;
                                    n = new Integer[26];
                                    KProperty[] akproperty = new KProperty[c<"l">(5584, 8761119680670052291L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       ProjectileESP.class, b<"u">(11790, 7501633087807398495L ^ l1), b<"u">(32629, 2918653607210283791L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       ProjectileESP.class, b<"u">(8697, 8791989291204619686L ^ l1), b<"u">(3398, 7626868097460044042L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       ProjectileESP.class, b<"u">(17308, 8643184832386584517L ^ l1), b<"u">(17477, 5615573960348911668L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       ProjectileESP.class, b<"u">(31285, 2693884486445889111L ^ l1), b<"u">(25413, 6010786455452315400L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       ProjectileESP.class, b<"u">(20509, 6194284747752725599L ^ l1), b<"u">(27036, 4204832620421539286L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       ProjectileESP.class, b<"u">(6529, 4776946351513966044L ^ l1), b<"u">(28664, 8118172830320419774L ^ l1), 0
                                    );
                                    akproperty[c<"l">(30325, 5060060198910839909L ^ l1)] = new PropertyReference1Impl(
                                       ProjectileESP.class, b<"u">(24473, 8795975272712197097L ^ l1), b<"u">(28766, 3053368442248231968L ^ l1), 0
                                    );
                                    akproperty[c<"l">(4268, 3069503139266702013L ^ l1)] = new PropertyReference1Impl(
                                       ProjectileESP.class, b<"u">(23194, 2364754493882193618L ^ l1), b<"u">(21931, 9166590308888107511L ^ l1), 0
                                    );
                                    akproperty[c<"l">(13002, 5051553013084358877L ^ l1)] = new PropertyReference1Impl(
                                       ProjectileESP.class, b<"u">(11898, 7290552234800947744L ^ l1), b<"u">(23180, 4280371477996852943L ^ l1), 0
                                    );
                                    akproperty[c<"l">(29387, 2913426784748947663L ^ l1)] = new PropertyReference1Impl(
                                       ProjectileESP.class, b<"u">(32446, 6598445648352801482L ^ l1), b<"u">(11732, 7176200904803983792L ^ l1), 0
                                    );
                                    akproperty[c<"l">(16778, 6343611794098682776L ^ l1)] = new PropertyReference1Impl(
                                       ProjectileESP.class, b<"u">(12835, 5978089152289980006L ^ l1), b<"u">(25175, 5726444419716902452L ^ l1), 0
                                    );
                                    akproperty[c<"l">(32140, 188654178104330116L ^ l1)] = new PropertyReference1Impl(
                                       ProjectileESP.class, b<"u">(16377, 8180821387290096573L ^ l1), b<"u">(21354, 2195836267726626577L ^ l1), 0
                                    );
                                    akproperty[c<"l">(985, 5995698350425160144L ^ l1)] = new PropertyReference1Impl(
                                       ProjectileESP.class, b<"u">(27546, 4362008854585632742L ^ l1), b<"u">(4892, 235378966085672782L ^ l1), 0
                                    );
                                    o = akproperty;
                                    Q = new ProjectileESP((char)l2, i3, j3);
                                    t = SettingFactory.f(Q, b<"u">(23712, 1674208723186536696L ^ l1), ConditionMode.BOOLS, null, 4, k3, null);
                                    y = SettingFactory.r(
                                       Q, b<"u">(7872, 1120875304422216370L ^ l1), true, Q.d(i2), null, c<"l">(13002, 5051553013084358877L ^ l1), k2, null
                                    );
                                    h = SettingFactory.r(Q, b<"u">(8224, 261186978820271192L ^ l1), true, Q.d(i2), null, c<"l">(13002, 5051553013084358877L ^ l1), k2, null);
                                    q = SettingFactory.r(
                                       Q, b<"u">(11093, 2647519679691237150L ^ l1), true, Q.d(i2), null, c<"l">(13002, 5051553013084358877L ^ l1), k2, null
                                    );
                                    j = SettingFactory.r(
                                       Q, b<"u">(1269, 4470535611060127884L ^ l1), true, Q.d(i2), null, c<"l">(13002, 5051553013084358877L ^ l1), k2, null
                                    );
                                    I = SettingFactory.r(
                                       Q, b<"u">(5395, 5932830408718358855L ^ l1), true, Q.d(i2), null, c<"l">(13002, 5051553013084358877L ^ l1), k2, null
                                    );
                                    P = SettingFactory.r(
                                       Q, b<"u">(7502, 2266345907307221263L ^ l1), true, Q.d(i2), null, c<"l">(13002, 5051553013084358877L ^ l1), k2, null
                                    );
                                    H = SettingFactory.r(
                                       Q, b<"u">(29685, 8064648261961416586L ^ l1), true, Q.d(i2), null, c<"l">(13002, 5051553013084358877L ^ l1), k2, null
                                    );
                                    Y = SettingFactory.r(
                                       Q, b<"u">(24510, 6418293786770658243L ^ l1), true, Q.d(i2), null, c<"l">(13002, 5051553013084358877L ^ l1), k2, null
                                    );
                                    d = SettingFactory.r(
                                       Q, b<"u">(10682, 4697049725000001013L ^ l1), true, Q.d(i2), null, c<"l">(13002, 5051553013084358877L ^ l1), k2, null
                                    );
                                    U = SettingFactory.r(Q, b<"u">(25336, 5178040881922961062L ^ l1), true, null, ProjectileESP::A, 4, k2, null);
                                    Z = SettingFactory.r(Q, b<"u">(11844, 4909004790778733079L ^ l1), true, null, ProjectileESP::U, 4, k2, null);
                                    r = SettingFactory.P(Q, b<"u">(17247, 3378984431995670276L ^ l1), pg.DOT, j2, null, null, c<"l">(985, 5995698350425160144L ^ l1), null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i4] = k4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "Bb\u00ffT\u008f\u001fZ\b\u00ca\u00ba,\u00da\u00cd\u00bds\u00f6";
                                 k = "Bb\u00ffT\u008f\u001fZ\b\u00ca\u00ba,\u00da\u00cd\u00bds\u00f6".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i4 = jx++;
                           j4 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b4 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(l3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l3 += c0) < k1) {
                     c0 = s1.charAt(l3);
                     continue label54;
                  }

                  s1 = ",\t\u0095D\u00f5\u007f\u00f6w\u0003\u0005\u00c1\u00d0\u00fbE\u00a5l\u0005\u00b9b%\u00a8\u00c8\u00c9\u00e10-:E\bv\u00e4\u00ea\u0085Ipe\u00ef\u00aa\u00d7q ;~\u0007\u00cd\u00fau\u00fc;`\u00dc\f#\u00e7eT,bj\u00eft\u00bd\u00ce\u000f\"(dCb\u00056E@";
                  k1 = ",\t\u0095D\u00f5\u007f\u00f6w\u0003\u0005\u00c1\u00d0\u00fbE\u00a5l\u0005\u00b9b%\u00a8\u00c8\u00c9\u00e10-:E\bv\u00e4\u00ea\u0085Ipe\u00ef\u00aa\u00d7q ;~\u0007\u00cd\u00fau\u00fc;`\u00dc\f#\u00e7eT,bj\u00eft\u00bd\u00ce\u000f\"(dCb\u00056E@"
                     .length();
                  c0 = '(';
                  l3 = -1;
            }

            s2 = s1.substring(++l3, l3 + c0);
            b1 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 13864;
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
            throw new RuntimeException("su/catlean/eg", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[ix].getBytes("ISO-8859-1");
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
         throw new RuntimeException("su/catlean/eg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 126;
      if (n[ix] == null) {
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
         Object[] aobject = (Object[])p.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/eg", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         n[ix] = k;
      }

      return n[ix];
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
         throw new RuntimeException("su/catlean/eg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
