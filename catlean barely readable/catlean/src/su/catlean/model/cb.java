package su.catlean.model;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import su.catlean.Category;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.InputEvent;
import su.catlean.model.types.op;
import su.catlean.module.Module;

public final class cb implements op {
   @NotNull
   public static final cb Y;
   @NotNull
   private static final ArrayList Q;
   @NotNull
   private static ArrayList O;
   @NotNull
   private static final ArrayList Z;
   private static String[] J;
   private static final long a = xf.a(-86644133928462975L, -7238166508626471911L, MethodHandles.lookup().lookupClass()).a(168511415212246L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private cb() {
   }

   @NotNull
   public final ArrayList Y() {
      return Q;
   }

   @NotNull
   public final ArrayList u() {
      return O;
   }

   public final void C(@NotNull ArrayList var1, short var2, int var3, int var4) {
      long i = ((long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"m">(11787, 8214668096355384900L ^ i));
      O = var1;
   }

   @NotNull
   public final ArrayList x() {
      return Z;
   }

   private final boolean j(long var1) {
      var1 = a ^ var1;
      ArrayList arraylist = O;
      Module[] a_7 = new Module[b<"d">(12146, 6191280428269771874L ^ var1)];
      a_7[0] = ElytraFirework.c;
      a_7[1] = Unknown12.G;
      a_7[2] = ElytraControl.w;
      a_7[3] = ModelTweaks.s;
      a_7[4] = NoPlayerList.U;
      a_7[5] = BlockSoundFix.r;
      a_7[b<"d">(29588, 168141496021073988L ^ var1)] = RotationAim.w;
      a_7[b<"d">(12048, 6239003944060427374L ^ var1)] = HoleESP.g;
      a_7[b<"d">(3654, 6793079386853981480L ^ var1)] = AspectRatio.i;
      a_7[b<"d">(24202, 6501901068173209074L ^ var1)] = Unknown4.P;
      a_7[b<"d">(26803, 4273175805921156038L ^ var1)] = NameProtect.P;
      a_7[b<"d">(7946, 1666162377159322722L ^ var1)] = AnchorAura.Q;
      a_7[b<"d">(18802, 3876705774363769455L ^ var1)] = WaterClutch.Z;
      a_7[b<"d">(19104, 2260399594864114054L ^ var1)] = Unknown2.G;
      a_7[b<"d">(22079, 8020054849835296056L ^ var1)] = AutoHarvest.q;
      a_7[b<"d">(3382, 5877501957439208982L ^ var1)] = VoidESP.s;
      a_7[b<"d">(25155, 1499058437678485788L ^ var1)] = _i.P;
      a_7[b<"d">(27634, 1592958422918420708L ^ var1)] = ElytraBoost.D;
      a_7[b<"d">(671, 7626425777575276981L ^ var1)] = HealthTags.D;
      a_7[b<"d">(32690, 2299050149248257233L ^ var1)] = AutoElytra.h;
      a_7[b<"d">(12323, 4861277700387210225L ^ var1)] = Sprint.d;
      a_7[b<"d">(7255, 7980891280280006410L ^ var1)] = NoContainerClose.v;
      a_7[b<"d">(29104, 6732366741529543382L ^ var1)] = PigmanAttack.S;
      a_7[b<"d">(1569, 8912062623264978403L ^ var1)] = PopCounter.G;
      a_7[b<"d">(23277, 579054626499815730L ^ var1)] = ChestSearch.a;
      a_7[b<"d">(7722, 4479810482090028347L ^ var1)] = VehicleFly.Z;
      a_7[b<"d">(9916, 7871026906076845465L ^ var1)] = Zoom.X;
      a_7[b<"d">(17607, 6443293684313749262L ^ var1)] = WindChargeJump.R;
      a_7[b<"d">(13589, 6039198224199255572L ^ var1)] = b1.C;
      a_7[b<"d">(5763, 7456823756968666529L ^ var1)] = Velocity2.g;
      a_7[b<"d">(11386, 5752948233631702904L ^ var1)] = AimRotation.W;
      a_7[b<"d">(6401, 7318662571128203791L ^ var1)] = Surround.v;
      a_7[b<"d">(17488, 6430913988520113986L ^ var1)] = TabComplete.S;
      a_7[b<"d">(22727, 7516671998667221905L ^ var1)] = PingSpoof.I;
      a_7[b<"d">(20086, 2844109569619426566L ^ var1)] = AutoMend.i;
      a_7[b<"d">(5002, 303096794892476498L ^ var1)] = _e.L;
      a_7[b<"d">(25303, 2845358622505062662L ^ var1)] = AutoShear.e;
      a_7[b<"d">(5217, 3874595439998904152L ^ var1)] = AutoTill.o;
      a_7[b<"d">(18051, 6665554868876047850L ^ var1)] = SwingModifier.w;
      a_7[b<"d">(10334, 5952900136837454707L ^ var1)] = ImageESP.a;
      a_7[b<"d">(7225, 5381345469065506794L ^ var1)] = AutoTrade.T;
      a_7[b<"d">(11873, 2078489659901058420L ^ var1)] = PotionESP.r;
      a_7[b<"d">(28646, 8226176449046469787L ^ var1)] = MovementKeys.s;
      a_7[b<"d">(4954, 3072598527309488251L ^ var1)] = AutoBrew.s;
      a_7[b<"d">(4442, 4789381240440332814L ^ var1)] = AutoPlant.J;
      a_7[b<"d">(26232, 3129078394493883674L ^ var1)] = VelocityBase.X;
      a_7[b<"d">(27051, 4870456132177648197L ^ var1)] = EnderChestStealer.c;
      a_7[b<"d">(10001, 5658765564903265374L ^ var1)] = CameraTweaks.h;
      a_7[b<"d">(10855, 244549763383826752L ^ var1)] = BlockCollision.J;
      a_7[b<"d">(30226, 4977564038768051457L ^ var1)] = MiningESP.L;
      a_7[b<"d">(24235, 9167850324983180775L ^ var1)] = XRay.t;
      a_7[b<"d">(1379, 5036880384712717878L ^ var1)] = ElytraFly.c;
      a_7[b<"d">(17779, 4128807316513584764L ^ var1)] = _c.R;
      a_7[b<"d">(30157, 7935510236434417381L ^ var1)] = InvMove.R;
      a_7[b<"d">(10173, 3204403216316929160L ^ var1)] = ClientSettings.u;
      a_7[b<"d">(9478, 5661414280127518316L ^ var1)] = FluidWalker.F;
      a_7[b<"d">(18063, 7456767801786922375L ^ var1)] = AutoSprint.s;
      a_7[b<"d">(9980, 8608098718723708201L ^ var1)] = MaceSwap.R;
      a_7[b<"d">(9576, 2338078535027725869L ^ var1)] = AutoJump.e;
      a_7[b<"d">(7875, 7689424585261264330L ^ var1)] = NoWeb.R;
      a_7[b<"d">(10377, 5370674895252822951L ^ var1)] = ElytraAutoSwap.P4;
      a_7[b<"d">(14991, 2396278087412419069L ^ var1)] = Flight.o;
      a_7[b<"d">(11639, 6150338529287773865L ^ var1)] = NoLevitation.i;
      a_7[b<"d">(3822, 7075583522562784562L ^ var1)] = Velocity.U;
      a_7[b<"d">(10110, 4695052426086454452L ^ var1)] = PlayerRender.L;
      a_7[b<"d">(25420, 4974833307240681551L ^ var1)] = AntiVoid.L;
      a_7[b<"d">(7628, 1365567136509275863L ^ var1)] = NoSlow.q;
      a_7[b<"d">(14354, 6364014293741177853L ^ var1)] = b0.Q;
      a_7[b<"d">(31176, 6482124843870603923L ^ var1)] = LiquidJump.c;
      a_7[b<"d">(1211, 4345842168222398434L ^ var1)] = Speed.O;
      a_7[b<"d">(11078, 729410047502325794L ^ var1)] = Step.Y;
      a_7[b<"d">(5213, 7020488782713005945L ^ var1)] = Timer.T;
      a_7[b<"d">(24710, 41746782560506846L ^ var1)] = DolphinGrace.i;
      a_7[b<"d">(15424, 5775795930540740439L ^ var1)] = KillAura.I;
      a_7[b<"d">(30323, 9196859150015448377L ^ var1)] = Blink.V;
      a_7[b<"d">(10812, 5003620801022302500L ^ var1)] = NameTags.Z;
      a_7[b<"d">(731, 6933114247194390937L ^ var1)] = bv.L;
      a_7[b<"d">(27716, 6935944531747626814L ^ var1)] = _h.w;
      a_7[b<"d">(3373, 2510032529154194994L ^ var1)] = ChatItemShare.h;
      a_7[b<"d">(27902, 9221700944872693754L ^ var1)] = j1.t;
      a_7[b<"d">(31075, 9126251505700719153L ^ var1)] = _y.U;
      a_7[b<"d">(27606, 1209740704252024984L ^ var1)] = AutoPot.Y;
      a_7[b<"d">(1368, 3808598938872952383L ^ var1)] = AutoRelease.C;
      a_7[b<"d">(22945, 29989991877175914L ^ var1)] = Reach2.Q;
      a_7[b<"d">(1908, 8894044909860107370L ^ var1)] = AutoWither.o;
      a_7[b<"d">(21756, 8095876093783009220L ^ var1)] = ElytraBypass.j;
      a_7[b<"d">(13626, 4707132713590130193L ^ var1)] = FrustumCulling.Y;
      a_7[b<"d">(26881, 1873273907545889333L ^ var1)] = _q.w;
      a_7[b<"d">(6932, 3705305777246447732L ^ var1)] = AutoGapple.y;
      a_7[b<"d">(31282, 425786336924584308L ^ var1)] = AutoEnderChest.a;
      a_7[b<"d">(26229, 3860382257031402755L ^ var1)] = AutoTotem.O;
      a_7[b<"d">(20123, 4724614936345181648L ^ var1)] = j3.r;
      a_7[b<"d">(20068, 5231609436038659506L ^ var1)] = b8.C;
      a_7[b<"d">(14772, 2321203784584989413L ^ var1)] = AutoArmor.X;
      a_7[b<"d">(32143, 9000083835321339471L ^ var1)] = SpeedMine.I;
      a_7[b<"d">(26767, 944076311078558654L ^ var1)] = AutoFirework.J;
      a_7[b<"d">(12194, 9220101640246009007L ^ var1)] = ChestStealer.a;
      a_7[b<"d">(8190, 4586369764094815483L ^ var1)] = InventoryThrow.Y;
      a_7[b<"d">(19221, 3446173134824863775L ^ var1)] = MiddleClickPearl.r;
      a_7[b<"d">(20705, 7753912782731731866L ^ var1)] = Nuker.M;
      a_7[b<"d">(16352, 2211329110094351513L ^ var1)] = HeldSlotSync.e;
      a_7[b<"d">(18771, 8154192656759814768L ^ var1)] = AutoTotemStack.I;
      a_7[b<"d">(31685, 6656889986469382145L ^ var1)] = AutoTool.W;
      a_7[b<"d">(12883, 207915255009870084L ^ var1)] = Unknown3.C;
      a_7[b<"d">(16042, 8473082309025500570L ^ var1)] = ResourcePackBypass.V;
      a_7[b<"d">(30197, 2261961332079543960L ^ var1)] = GlobalSettings.y;
      a_7[b<"d">(2811, 1531693266749045192L ^ var1)] = _r.Z;
      a_7[b<"d">(18109, 2608717247965918602L ^ var1)] = _l.P;
      a_7[b<"d">(1221, 8497631723908347895L ^ var1)] = ChatObfuscator.o;
      a_7[b<"d">(463, 4625574241825206786L ^ var1)] = Notifications.Z;
      a_7[b<"d">(21806, 1538550808362608147L ^ var1)] = Unknown1.J;
      a_7[b<"d">(23767, 3709426038987550491L ^ var1)] = ChatSpammer.i;
      a_7[b<"d">(29280, 7581065111431561512L ^ var1)] = PacketInteract.V;
      a_7[b<"d">(15611, 7388115706496519968L ^ var1)] = ChatRelay.a;
      a_7[b<"d">(19073, 8939717923625662791L ^ var1)] = AutoPlace.G;
      a_7[b<"d">(10475, 5027000605661371349L ^ var1)] = ElytraDurability.i;
      a_7[b<"d">(14685, 2303152910850001511L ^ var1)] = MovePacketBlocker.p;
      a_7[b<"d">(12106, 7344070575775587335L ^ var1)] = ChatHighlighter.h;
      a_7[b<"d">(8397, 7265471595577643792L ^ var1)] = AutoFish.a;
      a_7[b<"d">(6151, 8722532170838846406L ^ var1)] = AutoRespawn.T;
      a_7[b<"d">(15877, 5203525582698777962L ^ var1)] = ChatFilter.e;
      a_7[b<"d">(13303, 8310259319359242286L ^ var1)] = ChorusControl.e;
      a_7[b<"d">(27377, 490146539316500983L ^ var1)] = AutoClicker.Z;
      a_7[b<"d">(8492, 8349805613792367218L ^ var1)] = ItemUseTweaks.W;
      a_7[b<"d">(17364, 8650927004867227665L ^ var1)] = Reach.T;
      a_7[b<"d">(13445, 9188675815839827906L ^ var1)] = NoRotate.v;
      a_7[b<"d">(12861, 7015715018599989578L ^ var1)] = AutoHorseJump.Q;
      a_7[b<"d">(19655, 4619279965489201134L ^ var1)] = PortalFinder.n;
      a_7[b<"d">(1456, 9004572424137225831L ^ var1)] = SpeedMine2.H;
      a_7[b<"d">(26597, 8310492109880513686L ^ var1)] = SignGlow.S;
      a_7[b<"d">(10811, 4889589103252773365L ^ var1)] = FakePlayer.L;
      a_7[b<"d">(27565, 7337373809037138105L ^ var1)] = Freecam.o;
      a_7[b<"d">(6718, 2826363425164372286L ^ var1)] = NoRender.T;
      a_7[b<"d">(19935, 6146991495211482864L ^ var1)] = Nuker2.r;
      a_7[b<"d">(28745, 3230881484178146102L ^ var1)] = PearlLanding.j;
      a_7[b<"d">(546, 703187853967241566L ^ var1)] = Tower.V;
      a_7[b<"d">(2389, 2837190882000124526L ^ var1)] = CrystalRender.H;
      a_7[b<"d">(14046, 6413042636454593967L ^ var1)] = FullBright.J;
      a_7[b<"d">(25192, 7108131303896437035L ^ var1)] = ViewModel2.B;
      a_7[b<"d">(5107, 2297063099545198752L ^ var1)] = HitBoxes.B;
      a_7[b<"d">(25342, 8244886072130490798L ^ var1)] = ItemRender.n;
      a_7[b<"d">(14861, 5663228768724289812L ^ var1)] = Trajectories.J;
      a_7[b<"d">(15099, 4846875483210844583L ^ var1)] = ViewModel.O;
      a_7[b<"d">(17657, 3332951908279646179L ^ var1)] = Ambience.n;
      a_7[b<"d">(28110, 5559113606390898185L ^ var1)] = b2.c;
      a_7[b<"d">(27758, 1172543605130813223L ^ var1)] = AutoCrystal.y;
      a_7[b<"d">(21601, 8419487773593331477L ^ var1)] = NewChunks.L;
      a_7[b<"d">(31309, 1840318085305714953L ^ var1)] = BlockESP.s;
      a_7[b<"d">(11665, 8673370726122692270L ^ var1)] = VehicleBoost.O;
      a_7[b<"d">(1416, 8985249745472566866L ^ var1)] = ItemESP.g;
      a_7[b<"d">(29065, 8924923641799295621L ^ var1)] = TabList.p;
      a_7[b<"d">(5319, 1453015151685216235L ^ var1)] = DripstoneTrap.T;
      a_7[b<"d">(12486, 4870572769731085219L ^ var1)] = ElytraFly2.N;
      a_7[b<"d">(20456, 240606232201198724L ^ var1)] = Phase.e;
      a_7[b<"d">(13598, 1905872359996687874L ^ var1)] = AutoLog.X;
      a_7[b<"d">(20694, 1770323903434613534L ^ var1)] = AutoSoup.D;
      a_7[b<"d">(6781, 7649294075123050921L ^ var1)] = AutoEat.I;
      a_7[b<"d">(2967, 3156690439004502230L ^ var1)] = HUD.i;
      a_7[b<"d">(1690, 2238513673538942380L ^ var1)] = ProjectileESP.Q;
      a_7[b<"d">(8090, 4820634765013986389L ^ var1)] = EntityRender.s;
      a_7[b<"d">(14793, 4224009302034614946L ^ var1)] = StorageESP.M;
      a_7[b<"d">(12718, 6421236680226636495L ^ var1)] = ESP.e;
      a_7[b<"d">(28746, 1280053723764146960L ^ var1)] = NoInteract.S;
      a_7[b<"d">(17378, 125595163633381609L ^ var1)] = DeathMessage.B;
      a_7[b<"d">(1541, 5590849361674712518L ^ var1)] = CrystalAura.w;
      a_7[b<"d">(5017, 4676579991328628953L ^ var1)] = Trident.Q;
      a_7[b<"d">(23445, 1118332347437115561L ^ var1)] = AutoTippedArrow.N;
      return arraylist.addAll(CollectionsKt.listOf(a_7));
   }

   public final void m(long param1, @NotNull Category param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/cb.txt]
   }

   public final void F(long param1, @NotNull Module param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/cb.txt]
   }

   public final void w(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 11965071745077L;
      Iterable iterable = O;
      boolean flag = false;

      for (Object object : iterable) {
         Module _7 = (Module)object;
         boolean flag1 = false;
         this.T(_7, i);
         if (var1 > 0L && var1 > 0L) {
            continue;
         }
         break;
      }
   }

   private final void T(Module var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 88720825061614L;
      long j = var2 ^ 119535192123432L;
      Iterable iterable = var1.o();
      boolean flag = false;

      for (Object object : iterable) {
         Setting hs = (Setting)object;
         boolean flag1 = false;
         Iterable iterable1 = un.W.Q().Y(i).y();
         if (var2 > 0L) {
            Iterator iterator = iterable1.iterator();

            Object object3;
            label79:
            while (true) {
               if (!iterator.hasNext()) {
                  object3 = null;
                  break;
               }

               Object object1 = iterator.next();
               object3 = (Logger)object1;

               while (true) {
                  oe oex = (oe)object3;
                  boolean flag2 = false;
                  if (!Intrinsics.areEqual(oex.l(), var1.g())) {
                     break;
                  }

                  object3 = (Logger)object1;
                  if (var2 >= 0L) {
                     break label79;
                  }
               }
            }

            label90: {
               try {
                  object3 = (oe)object3;
                  if ((oe)object3 == null) {
                     break label90;
                  }
               } catch (Exception exception2) {
                  throw xm.a<"m">(exception2, -826800866917928042L, var2);
               }

               oe oex = (oe)object3;
               Iterable iterable2 = oex.J();
               Iterator iterator1 = iterable2.iterator();

               label61:
               while (true) {
                  if (iterator1.hasNext()) {
                     Object object2 = iterator1.next();
                     object3 = object2;

                     while (true) {
                        s7 s7x = (s7)object3;
                        boolean flag3 = false;
                        if (!Intrinsics.areEqual(s7x.a(), hs.J())) {
                           continue label61;
                        }

                        object3 = object2;
                        if (var2 > 0L) {
                           break label61;
                        }
                     }
                  }

                  object3 = null;
                  break;
               }

               try {
                  object3 = (s7)object3;
                  if ((s7)object3 == null) {
                     break label90;
                  }
               } catch (Exception exception1) {
                  throw xm.a<"m">(exception1, -826800866917928042L, var2);
               }

               s7 s7x = (s7)object3;

               try {
                  hs.e(s7x.Q(), j);
               } catch (Exception exception) {
                  hs.w();
                  object3 = lz.c();
                  String s3 = hs.d();
                  String s4 = var1.B();
                  String s = exception.getMessage();
                  String s1 = s4;
                  String s2 = s3;
                  object3.warn(
                     a<"m">(15517, 9096211028187169824L ^ var2)
                        + s2
                        + a<"m">(20106, 1443274589939414580L ^ var2)
                        + s1
                        + a<"m">(21724, 3876802535431810144L ^ var2)
                        + s
                  );
               }
            }

            if (var2 > 0L) {
               continue;
            }
         }
         break;
      }
   }

   public final void n(@Nullable lm param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/cb.txt]
   }

   public static void P(cb var0, lm var1, int var2, long var3, Object var5) {
      var3 = a ^ var3;
      long i = var3 ^ 65239832997226L;
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      var0.n(var1, i);
   }

   public final void r(@NotNull String param1, long param2, @NotNull String param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/cb.txt]
   }

   @Nullable
   public final Module s(long var1, int var3, @NotNull String var4) {
      long i = (var1 << 32 | (long)var3 << 32 >>> 32) ^ a;
      Intrinsics.checkNotNullParameter(var4, a<"m">(3104, 7719519584950153087L ^ i));
      Module[] a_71 = xm.a<"m">(7998876495655200672L, i);
      Iterable iterable = O;
      Iterator iterator = iterable.iterator();
      Module[] a_7 = a_71;

      label27:
      while (iterator.hasNext()) {
         a_71 = (Module[])iterator.next();

         label25:
         while (true) {
            Object object = a_71;
            a_71 = (Module[])object;

            do {
               Module _7 = (Module)a_71;
               boolean flag = false;
               if (!Intrinsics.areEqual(_7.g(), var4)) {
                  continue label27;
               }

               a_71 = (Module[])object;
               if (var1 < 0L) {
                  continue label25;
               }
            } while (a_7 == null);

            return (_7)object;
         }
      }

      return (_7)null;
   }

   @Flow
   private final void y(InputEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/cb.txt]
   }

   static {
      long l1 = a ^ 45270167200352L;
      long i2 = l1 ^ 28191694017584L;
      long j2 = l1 ^ 1562494057805L;
      long k2 = l1 ^ 83388687129529L;
      xm.a<"m">(null, 1137809017342242461L, l1);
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
      String s1 = "<encrypted string table #2 — raw/blobs/cb/2.txt>";
      int k1 = 745 /* encrypted table #0, raw/blobs/cb/0.txt */;
      char c0 = 16;
      int l2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l2, l2 + c0);
         int k3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (k3) {
               case 0:
                  astring[j1++] = s3;
                  if ((l2 += c0) >= k1) {
                     b = astring;
                     c = new String[10];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[162];
                     int j = 0;
                     String s = "<encrypted string table #3 — raw/blobs/cb/3.txt>";
                     int k = 5160 /* encrypted table #1, raw/blobs/cb/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = j++;
                        long i3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = i3;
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
                           long j3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[k3] = j3;
                                 if (b0 >= k) {
                                    e = along;
                                    f = new Integer[162];
                                    Y = new cb();
                                    Category[] acategory = new Category[]{Categories.C(), Categories.X(), Categories.R(), Categories.a()};
                                    Q = CollectionsKt.arrayListOf(acategory);
                                    O = new ArrayList();
                                    Z = new ArrayList();
                                    Y.j(i2);
                                    Y.w(k2);
                                    P(Y, null, 1, j2, null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "u\u009a|k\u00bd\u00ed\u000b\u00a7\u00a0\u0002\u000eA\bE\u0088\u0090";
                                 k = "u\u009a|k\u00bd\u00ed\u000b\u00a7\u00a0\u0002\u000eA\bE\u0088\u0090".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = j++;
                           i3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l2 += c0) < k1) {
                     c0 = s1.charAt(l2);
                     continue label54;
                  }

                  s1 = "\u00f7iiD7X\u00ae\u0080\u00d0\u00a5\u00a4\u0086\u00f4p/\u00f9 \u0094\u00f5)\u00b9;\u00aa<\u00e4\u00d4Z\u00c6\u00f5rF\u00d1\u00eb\u00b9\u0095L\u00c4R\u00c7\u00abx\u009c;%\u00f6\u00d5\n\u009cn";
                  k1 = "\u00f7iiD7X\u00ae\u0080\u00d0\u00a5\u00a4\u0086\u00f4p/\u00f9 \u0094\u00f5)\u00b9;\u00aa<\u00e4\u00d4Z\u00c6\u00f5rF\u00d1\u00eb\u00b9\u0095L\u00c4R\u00c7\u00abx\u009c;%\u00f6\u00d5\n\u009cn"
                     .length();
                  c0 = 16;
                  l2 = -1;
            }

            s2 = s1.substring(++l2, l2 + c0);
            k3 = 0;
         }
      }
   }

   public static void p(String[] var0) {
      J = var0;
   }

   public static String[] h() {
      return J;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 3534;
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
            throw new RuntimeException("su/catlean/cb", exception);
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
         throw new RuntimeException("su/catlean/cb" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 17694;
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
            throw new RuntimeException("su/catlean/cb", exception);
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
         throw new RuntimeException("su/catlean/cb" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
