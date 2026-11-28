package su.catlean.net;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.NotNull;

public final class mo {
   @NotNull
   public static final mo e;
   private static final long a = xf.a(4042188793365061753L, 4858568392943023557L, MethodHandles.lookup().lookupClass()).a(279942110648250L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   private mo() {
   }

   @NotNull
   public final ItemStack S(short var1, long var2, int var4) {
      long i = ((long)var1 << 48 | var2 << 16 >>> 16) ^ a;
      int i2 = xm.a<"m">(2682449902409141154L, i);
      Object object = null;
      Object object1 = null;
      boolean flag = (boolean)i2;

      label55: {
         label54: {
            label53: {
               label52: {
                  label51: {
                     label50: {
                        label49: {
                           label48: {
                              label47: {
                                 label46: {
                                    try {
                                       i2 = var4;
                                       if (!flag) {
                                          break label53;
                                       }

                                       switch (var4) {
                                          case -16711936:
                                             break label49;
                                          case -16711681:
                                             break label52;
                                          case -6684877:
                                             break label47;
                                          case -3407872:
                                             break;
                                          case -65281:
                                             break label51;
                                          case -39424:
                                             break label48;
                                          case -256:
                                             break label50;
                                          case -1:
                                             break label46;
                                          default:
                                             break label55;
                                       }
                                    } catch (NumberFormatException numberformatexception) {
                                       throw xm.a<"m">(numberformatexception, 2734536819024245174L, i);
                                    }

                                    i2 = 2;
                                    break label53;
                                 }

                                 MobEffectInstance[] amobeffectinstance = new MobEffectInstance[]{
                                    new MobEffectInstance(MobEffects.BLINDNESS, b<"p">(23085, 8595945810102281813L ^ i), 0), null
                                 };
                                 long j2 = 7137471816342872320L ^ i;
                                 amobeffectinstance[1] = new MobEffectInstance(MobEffects.GLOWING, b<"p">(14650, 8236583680151979342L ^ i), 0);
                                 object = CollectionsKt.listOf(amobeffectinstance);
                                 MutableComponent mutablecomponent = Component.literal(a<"b">(30267, j2));
                                 Intrinsics.checkNotNullExpressionValue(mutablecomponent, a<"b">(32550, 6679166448149047327L ^ i));
                                 object1 = (Component)mutablecomponent;
                                 break label54;
                              }

                              MobEffectInstance[] amobeffectinstance4 = new MobEffectInstance[4];
                              amobeffectinstance4[0] = new MobEffectInstance(MobEffects.POISON, b<"p">(11019, 6044761803555837815L ^ i), 1);
                              long i1 = 3247534083158695902L ^ i;
                              amobeffectinstance4[1] = new MobEffectInstance(MobEffects.SLOWNESS, b<"p">(18395, 8660686707899661224L ^ i), 3);
                              amobeffectinstance4[2] = new MobEffectInstance(MobEffects.WEAKNESS, b<"p">(18395, 8660686707899661224L ^ i), 2);
                              amobeffectinstance4[3] = new MobEffectInstance(MobEffects.WITHER, b<"p">(19677, 5908976214362517689L ^ i), 4);
                              object = CollectionsKt.listOf(amobeffectinstance4);
                              MutableComponent mutablecomponent4 = Component.literal(a<"b">(2283, i1));
                              Intrinsics.checkNotNullExpressionValue(mutablecomponent4, a<"b">(32550, 6679166448149047327L ^ i));
                              object1 = (Component)mutablecomponent4;
                              break label54;
                           }

                           MobEffectInstance[] amobeffectinstance2 = new MobEffectInstance[5];
                           amobeffectinstance2[0] = new MobEffectInstance(MobEffects.BLINDNESS, b<"p">(32713, 861336043903337392L ^ i), 0);
                           long k = 8882013443503358345L ^ i;
                           amobeffectinstance2[1] = new MobEffectInstance(MobEffects.GLOWING, b<"p">(16935, 4910859502255046233L ^ i), 0);
                           amobeffectinstance2[2] = new MobEffectInstance(
                              MobEffects.HUNGER, b<"p">(18395, 8660686707899661224L ^ i), b<"p">(7985, 6211612675712131918L ^ i)
                           );
                           amobeffectinstance2[3] = new MobEffectInstance(MobEffects.SLOWNESS, b<"p">(16935, 4910859502255046233L ^ i), 2);
                           amobeffectinstance2[4] = new MobEffectInstance(MobEffects.WITHER, b<"p">(12876, 3521409912414375478L ^ i), 4);
                           object = CollectionsKt.listOf(amobeffectinstance2);
                           MutableComponent mutablecomponent2 = Component.literal(a<"b">(22193, k));
                           Intrinsics.checkNotNullExpressionValue(mutablecomponent2, a<"b">(32550, 6679166448149047327L ^ i));
                           object1 = (Component)mutablecomponent2;
                           break label54;
                        }

                        MobEffectInstance[] amobeffectinstance6 = new MobEffectInstance[4];
                        amobeffectinstance6[0] = new MobEffectInstance(MobEffects.HEALTH_BOOST, b<"p">(16935, 4910859502255046233L ^ i), 1);
                        long k1 = 811127860590144106L ^ i;
                        amobeffectinstance6[1] = new MobEffectInstance(MobEffects.INVISIBILITY, b<"p">(13393, 3698255711936481324L ^ i), 0);
                        amobeffectinstance6[2] = new MobEffectInstance(MobEffects.REGENERATION, b<"p">(20460, 1083448045211218845L ^ i), 1);
                        amobeffectinstance6[3] = new MobEffectInstance(MobEffects.RESISTANCE, b<"p">(1765, 1841686821043452567L ^ i), 0);
                        object = CollectionsKt.listOf(amobeffectinstance6);
                        MutableComponent mutablecomponent6 = Component.literal(a<"b">(15703, k1));
                        Intrinsics.checkNotNullExpressionValue(mutablecomponent6, a<"b">(32550, 6679166448149047327L ^ i));
                        object1 = (Component)mutablecomponent6;
                        break label54;
                     }

                     MobEffectInstance[] amobeffectinstance1 = new MobEffectInstance[5];
                     amobeffectinstance1[0] = new MobEffectInstance(MobEffects.FIRE_RESISTANCE, b<"p">(20669, 4787402377989418200L ^ i), 0);
                     long j = 8238223539454130741L ^ i;
                     amobeffectinstance1[1] = new MobEffectInstance(MobEffects.HASTE, b<"p">(16935, 4910859502255046233L ^ i), 0);
                     amobeffectinstance1[2] = new MobEffectInstance(MobEffects.INVISIBILITY, b<"p">(13393, 3698255711936481324L ^ i), 0);
                     amobeffectinstance1[3] = new MobEffectInstance(MobEffects.SPEED, b<"p">(13393, 3698255711936481324L ^ i), 2);
                     amobeffectinstance1[4] = new MobEffectInstance(MobEffects.STRENGTH, b<"p">(21074, 8945732764824497705L ^ i), 2);
                     object = CollectionsKt.listOf(amobeffectinstance1);
                     MutableComponent mutablecomponent1 = Component.literal(a<"b">(27913, j));
                     Intrinsics.checkNotNullExpressionValue(mutablecomponent1, a<"b">(32550, 6679166448149047327L ^ i));
                     object1 = (Component)mutablecomponent1;
                     break label54;
                  }

                  MobEffectInstance[] amobeffectinstance3 = new MobEffectInstance[]{
                     new MobEffectInstance(MobEffects.HEALTH_BOOST, b<"p">(20365, 1674759222995416061L ^ i), 2), null
                  };
                  long l = 9046878385616006594L ^ i;
                  amobeffectinstance3[1] = new MobEffectInstance(MobEffects.REGENERATION, b<"p">(31878, 2661154819102884080L ^ i), 2);
                  object = CollectionsKt.listOf(amobeffectinstance3);
                  MutableComponent mutablecomponent3 = Component.literal(a<"b">(31478, l));
                  Intrinsics.checkNotNullExpressionValue(mutablecomponent3, a<"b">(32550, 6679166448149047327L ^ i));
                  object1 = (Component)mutablecomponent3;
                  break label54;
               }

               MobEffectInstance[] amobeffectinstance5 = new MobEffectInstance[]{
                  new MobEffectInstance(MobEffects.JUMP_BOOST, b<"p">(16935, 4910859502255046233L ^ i), 0), null
               };
               long j1 = 3542854583697462197L ^ i;
               amobeffectinstance5[1] = new MobEffectInstance(MobEffects.SPEED, b<"p">(16935, 4910859502255046233L ^ i), 2);
               object = CollectionsKt.listOf(amobeffectinstance5);
               MutableComponent mutablecomponent5 = Component.literal(a<"b">(1155, j1));
               Intrinsics.checkNotNullExpressionValue(mutablecomponent5, a<"b">(32550, 6679166448149047327L ^ i));
               object1 = (Component)mutablecomponent5;
               break label54;
            }

            MobEffectInstance[] amobeffectinstance7 = new MobEffectInstance[i2];
            amobeffectinstance7[0] = new MobEffectInstance(MobEffects.RESISTANCE, b<"p">(10406, 9057609807196493011L ^ i), 0);
            long l1 = 5265506639921574928L ^ i;
            amobeffectinstance7[1] = new MobEffectInstance(MobEffects.STRENGTH, b<"p">(984, 6906973902048608175L ^ i), 3);
            object = CollectionsKt.listOf(amobeffectinstance7);
            MutableComponent mutablecomponent7 = Component.literal(a<"b">(9006, l1));
            Intrinsics.checkNotNullExpressionValue(mutablecomponent7, a<"b">(14036, 3252460316981256686L ^ i));
            object1 = (Component)mutablecomponent7;
         }

         ItemStack itemstack = new ItemStack((ItemLike)Items.SPLASH_POTION);
         itemstack.set(DataComponents.POTION_CONTENTS, new PotionContents(Optional.empty(), Optional.empty(), (List)object, Optional.empty()));
         itemstack.set(DataComponents.CUSTOM_NAME, object1);
         return itemstack;
      }

      ItemStack itemstack1 = new ItemStack((ItemLike)Items.SPLASH_POTION);
      itemstack1.set(DataComponents.CUSTOM_NAME, Component.literal(a<"b">(23184, 8501452362491006383L ^ i)));
      return itemstack1;
   }

   static {
      long i1 = a ^ 82153122453049L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[11];
      int k1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/mo/2.txt>";
      int l1 = 2478 /* encrypted table #0, raw/blobs/mo/0.txt */;
      char c0 = 'P';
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
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     b = astring;
                     c = new String[11];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[18];
                     int j = 0;
                     String s = "\u00a1+\u00fc]\u00d7H\u008d]p\u00fdA40\u0099k\u00ea\u0007\u0013W\u00e5\u0015\u008bV\u00e9o\u00d1p\u00ac\u00dd\u00b2\u00b3\u0085\u00de'\u00b1#}H\u00dc\u008bK\u00f4fd\u009e\u00a1Y\u008d1\u00e7\u00ec\u00ea\u001e\"\u0015\u00ad\u007f\u00d4\u0087\u001a\u00ff\u0089\u00b9\u00b8\u00f4\u00cf?\u009bY\u0016\u00a1{\u0005\u0012\u00b5\u00d8A~\u00ecQa\u00e5}\u00f3\u00b8!\u00a3\u00b6A\u00a2\u0006\u00f1`\u00f0BN]\u0005\u00e2~k\u00a8\u009fb\u0080\n\u00e2\u00a2v\u0088\u00f1\u00b8q\u00e1\u00a8\u00f8\u00b98A\u0093@\u0084\u0006\u00bb!\u00b8\u0016=";
                     int k = "\u00a1+\u00fc]\u00d7H\u008d]p\u00fdA40\u0099k\u00ea\u0007\u0013W\u00e5\u0015\u008bV\u00e9o\u00d1p\u00ac\u00dd\u00b2\u00b3\u0085\u00de'\u00b1#}H\u00dc\u008bK\u00f4fd\u009e\u00a1Y\u008d1\u00e7\u00ec\u00ea\u001e\"\u0015\u00ad\u007f\u00d4\u0087\u001a\u00ff\u0089\u00b9\u00b8\u00f4\u00cf?\u009bY\u0016\u00a1{\u0005\u0012\u00b5\u00d8A~\u00ecQa\u00e5}\u00f3\u00b8!\u00a3\u00b6A\u00a2\u0006\u00f1`\u00f0BN]\u0005\u00e2~k\u00a8\u009fb\u0080\n\u00e2\u00a2v\u0088\u00f1\u00b8q\u00e1\u00a8\u00f8\u00b98A\u0093@\u0084\u0006\u00bb!\u00b8\u0016="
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
                                    f = along;
                                    g = new Integer[18];
                                    e = new mo();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "G\u00bf\u008eqf\u00b11\u0010\u00158\u00a5\u00afg)\u0005\u00bc";
                                 k = "G\u00bf\u008eqf\u00b11\u0010\u00158\u00a5\u00afg)\u0005\u00bc".length();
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
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "<encrypted string table #3 — raw/blobs/mo/3.txt>";
                  l1 = 704 /* encrypted table #1, raw/blobs/mo/1.txt */;
                  c0 = 'X';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 29499;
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
            throw new RuntimeException("su/catlean/mo", exception);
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
         throw new RuntimeException("su/catlean/mo" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 6258;
      if (g[i] == null) {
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
         long j = f[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])h.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/mo", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = k;
      }

      return g[i];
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
         throw new RuntimeException("su/catlean/mo" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
