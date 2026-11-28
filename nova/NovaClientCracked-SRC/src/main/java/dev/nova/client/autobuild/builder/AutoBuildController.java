package dev.nova.client.autobuild.builder;
import dev.nova.client.autobuild.builder.BaritoneBridge;
import java.lang.invoke.CallSite;
import java.nio.file.LinkOption;
import java.util.HashSet;
import java.util.Iterator;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3i;

import dev.nova.client.autobuild.AutoBuildClient;
import dev.nova.client.autobuild.MaterialTotals;
import dev.nova.client.autobuild.mining.AutoMineController;
import dev.nova.client.autobuild.preview.LitematicaPreview;
import dev.nova.client.autobuild.preview.MapArtOptions;
import dev.nova.client.autobuild.purchase.AuctionScreenParser;
import dev.nova.client.autobuild.schematic.MaterialPalette;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.block.BlockEntityProvider;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FallingBlock;
import net.minecraft.block.entity.CrafterBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.screen.CrafterScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.lwjgl.glfw.GLFW;

public final class AutoBuildController {
   private static final String č = "strict-layer-human-turns";
   private static final double f = 4.5;
   private static final double ¤ = 0.42;
   private static final double x = 0.82;
   private static final int Į = 100;
   private static final int ǌ = 10;
   private static final int ź = 10;
   private static final int ŗ = 4;
   private static final int Q = 10;
   private static final int ų = 1;
   private static final int b = 2;
   private static final int Ē = 4;
   private static final int v = 16;
   private static final int Ŭ = 6;
   private static final int Ɨ = 360;
   private static final int Ĕ = 3;
   private static final int ĝ = 20;
   private static final int Ī = 2;
   private static final int O = 1;
   private static final int ř = 1;
   private static final int ĕ = 1;
   private static final int Ƙ = 10;
   private static final int y = 1;
   private static final int Ʀ = 3;
   private static final int Ÿ = 4;
   private static final int ƥ = 8;
   private static final int Ɔ = 12;
   private static final int ǚ = 60;
   private static final double Ô = 6.0;
   private static final int Ŗ = 5;
   private static final int J = 20;
   private static final int ǃ = 12;
   private static final int Ǜ = 2;
   private static final int è = 4;
   private static final double œ = 8.0;
   private static final double û = 3.0;
   private static final int ǧ = 3;
   private static final int ƹ = 9;
   private static final int Ĉ = 24;
   private static final int w = 8;
   private static final int ǝ = 6;
   private static final int Ĵ = 3;
   private static final double å = 12.0;
   private static final int Ŝ = 7;
   private static final int ǽ = 3;
   private static final int Ǝ = 12;
   private static final double ƙ = 3.75;
   private static final double Ŋ = 1.25;
   private static final double G = 1.75;
   private static final float Ý = 7.8F;
   private static final int C = 10;
   private static final int Ʈ = 32;
   private static final int W = 2;
   private static final int Ģ = 4;
   private static final int ü = 6;
   private static final int ƞ = 24000;
   private static final int ď = 12000;
   private static final int Ā = 2;
   private static final int ë = 2;
   private static final int Ź = 40;
   private static final int Ţ = 10;
   private static final int Ğ = 120;
   private static final int Ǚ = 5;
   private static final int Ĥ = 16;
   private static final int ş = 20;
   private static final int ő = 40;
   private static final int ǜ = 2;
   private static final int Ǵ = 12;
   private static final int Ȁ = 24;
   private static final int ǲ = 10;
   private static final double ƾ = 0.12;
   private static final double Ǩ = 0.006;
   private static final double Ɗ = 1.35;
   private static final double Ǿ = 0.38;
   private static volatile boolean ĭ;
   private static MaterialPalette Ƨ;
   private static BlockPos Ǘ;
   private static int ã;
   private static final LinkedHashMap<Long, int[]> ċ = new LinkedHashMap<>();
   private static final List<int[]> ǋ = new ArrayList<>();
   private static final AutoBuildController.State3 ù = new AutoBuildController.State3();
   private static final Set<Long> Ð = ù.C;
   private static final Map<Long, AutoBuildController.BlockVerification> Ǐ = ù.B;
   private static final Map<Long, int[]> Ó = ù.A;
   private static final Map<Long, Integer> ƃ = new LinkedHashMap<>();
   private static final Set<Long> ǣ = new LinkedHashSet<>();
   private static final Set<Long> Ħ = new LinkedHashSet<>();
   private static final Map<Long, Integer> ƌ = new LinkedHashMap<>();
   private static final Map<Long, Map<Long, AutoBuildController.State5>> ć = new LinkedHashMap<>();
   private static final Set<Item> į = new LinkedHashSet<>();
   private static final List<AutoBuildController.State6> Ą = new ArrayList<>();
   private static AutoBuildController.BuildPhase Ã = AutoBuildController.BuildPhase.TARGET;
   private static AutoBuildController.BuildPhase Ɛ = AutoBuildController.BuildPhase.POSITION;
   private static int Ɠ;
   private static int Ņ;
   private static int[] K;
   private static BlockPos U;
   private static AutoBuildController.State6 ¢;
   private static int Ǎ;
   private static int Ŕ;
   private static int ø;
   private static int £;
   private static int Ƣ;
   private static int Ü;
   private static int ƈ;
   private static int Ǣ;
   private static int ĉ;
   private static int Ƶ = Integer.MIN_VALUE;
   private static int Ǧ;
   private static int Á;
   private static BlockPos ı;
   private static double d = Double.MAX_VALUE;
   private static int î;
   private static double ƀ = Double.MAX_VALUE;
   private static int ö;
   private static int ħ;
   private static int Õ;
   private static boolean j;
   private static int ǉ;
   private static boolean ƺ;
   private static int Ę;
   private static int Ɩ;
   private static BlockPos ě;
   private static final Set<Long> ƪ = new LinkedHashSet<>();
   private static boolean ŷ;
   private static long ǆ = Long.MIN_VALUE;
   private static int ǳ = -1;
   private static int a;
   private static int Ʊ = Integer.MIN_VALUE;
   private static int Ö;
   private static int Ǽ = -1;
   private static int Ŧ;
   private static final Map<Long, AutoBuildController.State5> L = new LinkedHashMap<>();
   private static int ż;
   private static boolean ǥ;
   private static boolean ơ;
   private static int ġ = -1;
   private static int Ŷ = -1;
   private static int ƍ = -1;
   private static int Ƴ = -1000;
   private static int ŉ;
   private static int Î;
   private static int ï = -1000;
   private static double Ú = Double.MAX_VALUE;
   private static int ǘ;
   private static int ē;
   private static int recoveredState;
   private static double M = Double.MAX_VALUE;
   private static double ƻ = Double.MAX_VALUE;
   private static double Ø = Double.MAX_VALUE;
   private static double e;
   private static double ĩ;
   private static double Ƃ;
   private static double ſ;
   private static double ǻ;
   private static double ǵ;
   private static int Ď;
   private static float Ű = Float.MAX_VALUE;
   private static int ą;
   private static String Ï = "none";
   private static boolean æ;
   private static String ň = "STOP";
   private static boolean ǡ;
   private static int Ş;
   private static volatile boolean ò;
   private static long Ò;
   private static long Ő;
   private static long Â;
   private static double Ě;
   private static double ę;
   private static float Ň;
   private static float Ƈ;
   private static volatile Vec3d Ñ;
   private static final List<BlockPos> Í = new ArrayList<>();
   private static int ǀ;
   private static long Ŏ = Long.MIN_VALUE;
   private static long đ = Long.MIN_VALUE;
   private static int Y = -1;
   private static int Š = -1;
   private static int Ƅ;
   private static boolean z;
   private static boolean š;
   private static int o;
   private static int ñ;
   private static boolean Ż;
   private static int ĺ;
   private static double ǂ;
   private static double ǁ;
   private static double ƿ;
   private static int ß;
   private static float Ë;
   private static float Ĺ;
   private static float D;
   private static float ņ;
   private static float Û;
   private static float Ǉ;
   private static float Ǖ;
   private static boolean Ċ;
   private static BlockPos Ɯ;
   private static BlockPos H;
   private static Direction Đ;
   private static Vec3d Ƭ;
   private static BlockPos õ;
   private static Item Ǟ;
   private static boolean Ř;
   private static boolean Č;
   private static boolean ū;
   private static int ƨ;
   private static final Map<Long, Set<Long>> Ǭ = new LinkedHashMap<>();
   private static double ƣ = Double.MAX_VALUE;
   private static int q;
   private static float ƒ = Float.MAX_VALUE;
   private static long S = Long.MIN_VALUE;
   private static int ǿ = -1;
   private static int ƫ;
   private static int ũ;
   private static int s = Integer.MIN_VALUE;
   private static int r = Integer.MIN_VALUE;
   private static int Ç;
   private static int Ä;
   private static int ƚ;
   private static boolean º;
   private static double È;
   private static double Æ;
   private static double Å;
   private static double ŏ = Double.MAX_VALUE;
   private static int ä;
   private static final Map<Long, Set<Long>> Ġ = new LinkedHashMap<>();
   private static final Set<Long> ð = new LinkedHashSet<>();
   private static int ģ;
   private static BlockPos á;
   private static BlockPos ƛ;
   private static BlockPos à;
   private static Direction B;
   private static Vec3d Ư;
   private static boolean ŧ;
   private static boolean Ų;
   private static boolean ǯ;
   private static boolean Ū;
   private static int ǖ;
   private static int h;
   private static double ţ;
   private static double P;
   private static int F = Integer.MIN_VALUE;
   private static int ă;
   private static int ƴ;
   private static AutoBuildController.BuildPhase ŭ = AutoBuildController.BuildPhase.POSITION;
   private static boolean n;
   private static int Ƹ;
   private static int t;
   private static final Set<Long> ť = new LinkedHashSet<>();
   private static boolean ł;
   private static final LinkedHashSet<BlockPos> ǭ = new LinkedHashSet<>();
   private static BlockPos ǅ;
   private static boolean ğ;
   private static double ė = Double.MAX_VALUE;
   private static int À;
   private static boolean Œ;
   private static boolean ª;
   private static final List<BlockPos> Ǔ = new ArrayList<>();
   private static final Set<Long> Ɵ = new LinkedHashSet<>();
   private static Field ú;
   private static Field ÿ;
   private static boolean ê;
   private static int ǈ;
   private static boolean Ń;
   private static Item Ō;
   private static Item ǔ;
   private static int ž;
   private static int Ɲ;
   private static int ǫ;
   private static String ǟ = "TIMEOUT";
   private static AutoBuildController.RestockPhase Ì = AutoBuildController.RestockPhase.SEND;
   private static AuctionScreenParser.Snapshot V;
   private static boolean Ǫ;
   private static final Map<Long, Integer> â = new LinkedHashMap<>();
   private static final int Ƌ = 36;
   private static boolean Ʃ = false;
   private static int Ŵ = -1000;
   private static BlockPos Ɓ;
   private static BlockPos E;
   private static Item ń;
   private static Item ō;
   private static Item ŵ;
   private static int m = -1000;
   private static int Ũ;
   private static int þ = -1000;
   private static BlockPos Þ;
   private static final Map<Long, Integer> Ļ = new LinkedHashMap<>();
   private static final Set<Long> ŀ = new LinkedHashSet<>();
   private static long ś = Long.MIN_VALUE;
   private static final Set<Long> ƶ = new LinkedHashSet<>();
   private static long c = Long.MIN_VALUE;
   private static int g;
   private static final Map<Long, Integer> Ǡ = new LinkedHashMap<>();
   private static final Map<Long, Integer> ó = new LinkedHashMap<>();
   private static BlockPos Ć;
   private static int T;
   private static int Ž = -1;
   private static Boolean Ƥ;
   private static int É;
   private static int ű;
   private static int ĳ;
   private static float Z = Float.MAX_VALUE;
   private static int I;
   private static int ǩ;
   private static final Map<Long, Integer> Ǻ = new LinkedHashMap<>();
   private static int ƕ = Integer.MIN_VALUE;
   private static int Ķ = Integer.MIN_VALUE;
   private static int Ǥ = Integer.MIN_VALUE;
   private static int Ǯ;
   private static final Map<Long, Integer> Ǳ = new LinkedHashMap<>();
   private static final Set<Long> N = new LinkedHashSet<>();
   private static AutoBuildController.State Ů;
   private static int Ǆ = Integer.MIN_VALUE;
   private static final Map<Item, Integer> ĸ = new LinkedHashMap<>();
   private static int Ŀ;
   private static boolean ý;
   private static int Ť;
   private static int é;
   private static int X;
   private static boolean Ǌ;
   private static BlockPos R;
   private static BlockPos µ;
   private static int l = Integer.MIN_VALUE;
   private static int k = Integer.MIN_VALUE;
   private static long ç = Long.MIN_VALUE;
   private static int A = Integer.MIN_VALUE;
   private static boolean Ɣ;
   private static int Ĩ;
   private static int p;
   private static long Ƒ = Long.MIN_VALUE;
   private static String ů = "idle";
   private static long í;
   private static long ì;
   private static long ĥ;
   private static final List<Long> ǒ = new ArrayList<>();
   private static final List<int[]> Ĳ = new ArrayList<>();
   private static BlockPos u;
   private static long ƅ = Long.MIN_VALUE;
   private static AutoBuildController.State2 Ɖ;
   private static boolean i;
   private static int Ĝ = Integer.MIN_VALUE;
   private static boolean ǎ;
   private static final Set<Integer> Ə = new LinkedHashSet<>();
   private static final Map<Long, AutoBuildController.State5> ā = new LinkedHashMap<>();
   private static final Map<Long, Boolean> ǰ = new LinkedHashMap<>();
   private static int Ê = -1;
   private static int ļ;
   private static final ArrayDeque<AutoBuildController.State4> ƽ = new ArrayDeque<>();
   private static int ǐ = -16;
   private static boolean Ĭ;
   private static AutoBuildController.WaterPhase ŋ = AutoBuildController.WaterPhase.IDLE;
   private static int Ś = Integer.MIN_VALUE;
   private static int ŝ;
   private static int ī;
   private static double Ł;
   private static long ŕ;
   private static long ô;
   private static long Ľ;
   private static long ¥;
   private static long ľ;
   private static long Ă;
   private static long ƭ;
   private static long ķ;
   private static long Ʋ;
   private static long Ė;
   private static long Ơ;
   private static long Ù;
   private static long Ƽ;
   private static long İ;
   private static long ĵ;
   private static int Ʒ;
   private static volatile int[] Ǒ;
   private static volatile int[] ư;

   private AutoBuildController() {
   }

   public static boolean E() {
      return ĭ;
   }

   public static void A(MaterialPalette var0) {
      if (ĭ && var0 != null && Ƨ == var0) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1 != null && var1.player != null && var1.world != null) {
            º(var1);
            C();
            ċ.clear();
            ǋ.clear();
            ǣ.clear();
            ļ++;
            ã = Ƨ.C();
            S();
            C(var1, "working_schematic_rebuilt");
            ƈ = Math.max(0, ã - Ð.size());
            Ǣ = 0;
            v(var1);
            A(Ð.isEmpty() ? AutoBuildController.BuildPhase.FINAL_VERIFY : AutoBuildController.BuildPhase.TARGET);
         }
      }
   }

   public static boolean Q() {
      return false;
   }

   public static void C(boolean var0) {
      Ʃ = false;
   }

   private static boolean e() {
      return false;
   }

   public static String Y() {
      return ĭ ? Ã.name() : "IDLE";
   }

   public static int L() {
      return ƈ;
   }

   public static int c() {
      return ã;
   }

   public static int R() {
      return ĉ;
   }

   public static int g() {
      return Ƨ == null ? 0 : Ƨ.Q;
   }

   public static int V() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      return var0 != null && var0.world != null ? K(var0) : ǋ.size();
   }

   public static int G() {
      return Ħ.size();
   }

   public static int a() {
      return ĭ ? Math.max(0, Ņ - É) : 0;
   }

   public static String W() {
      return Ō == null ? null : Ō.getDefaultStack().getName().getString();
   }

   private static void G(String var0) {
      System.out.println("[AutoBuild strict-layer-human-turns|" + Ņ + "|" + Ã + "] " + var0);
   }

   private static void B(String var0, String... var1) {
      if (æ) {
         StringBuilder var2 = new StringBuilder(192);
         var2.append("{\"ts\":")
            .append(System.currentTimeMillis())
            .append(",\"event\":\"")
            .append(E(var0))
            .append("\",\"operationId\":\"")
            .append(E(Ï))
            .append("\",\"tick\":")
            .append(Ņ)
            .append(",\"state\":\"")
            .append(Ã)
            .append('"');

         for (byte var3 = 0; var3 + 1 < var1.length; var3 = (byte)(var3 + 2)) {
            var2.append(",\"").append(E(var1[var3])).append("\":\"").append(E(var1[var3 + 1])).append('"');
         }

         System.out.println("AUTOBUILD_JSON " + var2.append('}'));
      }
   }

   public static void A(String var0, String... var1) {
      if (!æ && Files.exists(Path.of("config", "minecraft-instance-trace.enabled"))) {
         æ = true;
         if (Ï == null || Ï.isBlank()) {
            Ï = "instance-" + Long.toUnsignedString(System.currentTimeMillis(), 36);
         }
      }

      B(var0, var1);
   }

   private static String E(String var0) {
      return var0 == null ? "" : var0.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r");
   }

   public static String A(MaterialPalette var0, BlockPos var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player == null || var2.world == null) {
         return "Player not found.";
      }

      if (ĭ) {
         f();
         return "Auto-build stopped.";
      }

      if (var0 != null && var0.A != null) {
         BlockPos var3 = LitematicaPreview.B(var0);
         if (var3 != null) {
            var1 = var3;
         }

         if (var1 == null) {
            return "No origin set.";
         }

         if (AutoMineController.C()) {
            AutoMineController.A();
         }

         try {
            if (BaritoneBridge.A()) {
               BaritoneBridge.D();
            }
         } catch (Throwable var6) {
         }

         Ƨ = var0;
         Ǘ = var1;
         ã = Ƨ.C();
         if (ã <= 0) {
            return "Nothing to build.";
         }

         ĭ = true;
         Ï = Long.toUnsignedString(System.currentTimeMillis(), 36) + "-" + Long.toUnsignedString(System.nanoTime(), 36);
         æ = Boolean.getBoolean("autobuild.trace")
            || "1".equals(System.getenv("AUTOBUILD_TRACE"))
            || Files.exists(Path.of("config", "autobuild-trace.enabled"));
         w(var2);
         Ņ = 0;
         í = System.nanoTime();
         ì = í;
         ĥ = 0L;
         ǒ.clear();
         Ĳ.clear();
         u = null;
         ƅ = Long.MIN_VALUE;
         Ɖ = null;
         i = false;
         Ĝ = Integer.MIN_VALUE;
         ǎ = false;
         Ə.clear();
         ŕ = í;
         ô = 0L;
         Ľ = 0L;
         ¥ = 0L;
         ľ = 0L;
         Ă = 0L;
         ƭ = 0L;
         ķ = 0L;
         Ʋ = 0L;
         Ė = 0L;
         Ơ = 0L;
         Ù = 0L;
         Ƽ = 0L;
         İ = 0L;
         ĵ = 0L;
         Ʒ = 0;
         ĸ.clear();
         Ŀ = 0;
         ý = false;
         Ť = -1;
         é = -12;
         X = -1;
         Ɣ = false;
         R = null;
         µ = null;
         l = Integer.MIN_VALUE;
         k = Integer.MIN_VALUE;
         ç = Long.MIN_VALUE;
         A = Integer.MIN_VALUE;
         S = Long.MIN_VALUE;
         ǿ = -1;
         ƒ = Float.MAX_VALUE;
         Ƅ = 0;
         ļ = 0;
         ā.clear();
         ǰ.clear();
         Ê = -1;
         Ñ = null;
         D = 0.0F;
         ņ = 0.0F;
         Û = 0.0F;
         Ǉ = 0.0F;
         Ǖ = 0.0F;
         Â = 0L;
         Ĩ = 0;
         p = 0;
         Ƒ = Long.MIN_VALUE;
         ů = "build-start";
         Ǣ = 0;
         ĉ = 0;
         Ƶ = Ǘ.getY();
         Ǧ = 0;
         Á = 0;
         ı = null;
         d = Double.MAX_VALUE;
         î = 0;
         ƀ = Double.MAX_VALUE;
         ö = 0;
         ħ = 0;
         Õ = 0;
         j = false;
         ǉ = 0;
         ƺ = false;
         Ę = -1;
         Ɩ = -1;
         ě = null;
         ƪ.clear();
         ŷ = false;
         ǆ = Long.MIN_VALUE;
         ǳ = -1;
         a = 0;
         Ʊ = Integer.MIN_VALUE;
         Ö = 0;
         Ǽ = -1;
         Ŧ = 0;
         L.clear();
         ż = 0;
         ǥ = false;
         ġ = -1;
         ï = -1000;
         ċ.clear();
         ǋ.clear();
         ù.A();
         ƃ.clear();
         ǣ.clear();
         Ħ.clear();
         ƌ.clear();
         ć.clear();
         Ǭ.clear();
         į.clear();
         ǭ.clear();
         Ġ.clear();
         ð.clear();
         ģ = 0;
         Ų = false;
         ǯ = false;
         Ū = false;
         ǖ = -1;
         ť.clear();
         I();
         s = Integer.MIN_VALUE;
         r = Integer.MIN_VALUE;
         Ç = 0;
         Ä = 0;
         ł = false;
         Ǔ.clear();
         Ɵ.clear();
         š = false;
         o = 0;
         T();
         ñ = 0;
         Ż = false;
         ĺ = 0;
         Vec3d var4 = var2.player.getEntityPos();
         ǂ = var4.x;
         ǁ = var4.y;
         ƿ = var4.z;
         ß = 0;
         B(var4, (BlockPos)null);
         Ë = 0.0F;
         Ĺ = 0.0F;
         ê = false;
         ǈ = 0;
         Ń = false;
         Ŵ = -1000;
         Ō = null;
         É = 0;
         ű = 0;
         ĳ = 0;
         Z = Float.MAX_VALUE;
         I = -10;
         ǩ = 0;
         Ǻ.clear();
         Ķ = Integer.MIN_VALUE;
         Ǥ = Integer.MIN_VALUE;
         ƕ = Integer.MIN_VALUE;
         â.clear();
         ƶ.clear();
         T = 0;
         Ž = -1;
         c = Long.MIN_VALUE;
         g = 0;
         Ǡ.clear();
         ó.clear();
         Ć = null;
         ś = Long.MIN_VALUE;
         Ɓ = null;
         E = null;
         ń = null;
         ō = null;
         ŵ = null;
         m = -1000;
         Ũ = 0;
         þ = -1000;
         Þ = null;
         Ļ.clear();
         ŀ.clear();
         Ǯ = 0;
         Ǳ.clear();
         N.clear();
         Ů = null;
         Ǆ = Integer.MIN_VALUE;
         ƽ.clear();
         ǐ = -16;
         Ĭ = false;
         ŋ = AutoBuildController.WaterPhase.IDLE;
         Ś = Integer.MIN_VALUE;
         ŝ = 0;
         ī = 0;
         Ł = 0.0;
         C(var2, "build_start");
         ƈ = Math.max(0, ã - Ð.size());
         C();
         v(var2);
         A(AutoBuildController.BuildPhase.TARGET);
         B("BUILD_START", "origin", var1.toShortString(), "total", Integer.toString(ã), "alreadyCorrect", Integer.toString(ƈ));
         MapArtOptions.A(Ǣ);
         String var5 = "Auto-build "
            + Ƨ.D
            + "x"
            + Ƨ.Q
            + "x"
            + Ƨ.F
            + " ("
            + ã
            + " blocks) [strict-layer-human-turns] jobs="
            + ǋ.size()
            + " origin="
            + var1.toShortString()
            + " already-correct="
            + ƈ;
         MaterialTotals.A(var5);
         return var5;
      } else {
         return "No schematic selected.";
      }
   }

   public static void f() {
      if (Ã == AutoBuildController.BuildPhase.RESTOCK) {
         AuctionScreenParser.A();
      }

      T();
      ĭ = false;
      q(MinecraftClient.getInstance());
      MapArtOptions.A(-1);
      ċ.clear();
      ǋ.clear();
      Ð.clear();
      Ǐ.clear();
      Ó.clear();
      ƃ.clear();
      ǣ.clear();
      ƽ.clear();
      Ĭ = false;
      ŋ = AutoBuildController.WaterPhase.IDLE;
      Ƶ = Integer.MIN_VALUE;
      ĉ = -1;
      Ą.clear();
      C();
      MinecraftClient var0 = MinecraftClient.getInstance();
      Ö(var0);
      º(var0);
   }

   private static void w(MinecraftClient var0) {
      try {
         if (var0 == null || var0.options == null) {
            return;
         }

         if (Ƥ == null) {
            Ƥ = var0.options.pauseOnLostFocus;
         }

         var0.options.pauseOnLostFocus = false;
         G("INPUT pause-on-lost-focus suspended for the build");
      } catch (Throwable var1) {
      }
   }

   private static void q(MinecraftClient var0) {
      try {
         if (Ƥ == null) {
            return;
         }

         if (var0 != null && var0.options != null) {
            var0.options.pauseOnLostFocus = Ƥ;
         }
      } catch (Throwable var4) {
         return;
      } finally {
         Ƥ = null;
      }
   }

   public static void b(MinecraftClient var0) {
      Î(var0);
      if (ĭ) {
         if (var0 != null && var0.player != null && var0.world != null && var0.interactionManager != null) {
            if (ñ > 0) {
               G("CLIENT restored after " + ñ + " tick(s); invalidating stale movement state");
               ñ = 0;
               Í.clear();
               ǀ = 0;
               Ŏ = Long.MIN_VALUE;
               đ = Long.MIN_VALUE;
               Y = -1;
               Š = -1;
               ¢ = null;
               Ą.clear();
               Ǎ = 0;
               Ċ = true;
               C(var0.player.getEntityPos());
               if (á == null) {
                  A(d() ? AutoBuildController.BuildPhase.POSITION : AutoBuildController.BuildPhase.TARGET);
               }
            }

            boolean var1 = Ã == AutoBuildController.BuildPhase.CONFIGURE && var0.player.currentScreenHandler instanceof CrafterScreenHandler;
            if (var0.currentScreen instanceof HandledScreen && Ã != AutoBuildController.BuildPhase.RESTOCK && !var1) {
               Õ(var0);
            } else {
               boolean var2 = var0.currentScreen instanceof ChatScreen || var0.currentScreen instanceof GameMenuScreen;
               if (var0.currentScreen != null && !var2 && Ã != AutoBuildController.BuildPhase.RESTOCK && !var1) {
                  h(var0);
                  o++;
                  if (!š) {
                     G("SCREEN paused without closing: " + var0.currentScreen.getClass().getSimpleName());
                     š = true;
                  }
               } else {
                  if (š) {
                     G("SCREEN closed; AutoBuild resumed");
                     š = false;
                  }

                  o = 0;
                  Ņ++;
                  Ŕ = 0;
                  ǈ = 0;
                  Ń = false;
                  Ɠ++;
                  if (Ã == AutoBuildController.BuildPhase.RESTOCK) {
                     ǫ++;
                  }

                  Þ(var0);
                  if (!O(var0) && !s(var0) && !f(var0)) {
                     if (K != null && ++Ü > 360) {
                        if (á != null) {
                           G("TARGET watchdog yielded to active water cleanup");
                           Ü = 260;
                        } else if (Œ) {
                           A(var0, "extra-removal target-wide timeout after " + Ü + " ticks");
                        } else {
                           B("target-wide timeout after " + Ü + " ticks across all recovery states");
                        }
                     } else if (Ɠ > Ã.I) {
                        £(var0);
                     } else {
                        d(var0);
                     }
                  }
               }
            }
         } else {
            º(var0);
            if (++ñ == 1) {
               G("CLIENT unavailable; preserving AutoBuild state until the world returns");
            }
         }
      }
   }

   private static void Î(MinecraftClient var0) {
      Ş++;
      boolean var1 = Files.exists(Path.of("config", "manual-build-trace.enabled"));
      if (!var1) {
         if (ǡ) {
            B("MANUAL_TRACE_END", "reason", "marker_removed");
         }

         ǡ = false;
         ò = false;
      } else if (var0 != null && var0.player != null && var0.options != null) {
         if (!ǡ) {
            ǡ = true;
            æ = true;
            Ï = "manual-" + Long.toUnsignedString(System.currentTimeMillis(), 36) + "-" + Long.toUnsignedString(System.nanoTime(), 36);
            B("MANUAL_TRACE_START", "mode", "every_client_tick");
            Ò = 0L;
            Ő = 0L;
         }

         ò = Files.exists(Path.of("config", "autobuild-frame-trace.enabled"));
         ClientPlayerEntity var2 = var0.player;
         Vec3d var3 = var2.getEntityPos();
         Vec3d var4 = var2.getVelocity();
         String var5 = "none";
         String var6 = "none";
         if (var0.crosshairTarget instanceof BlockHitResult var7) {
            var5 = var7.getBlockPos().toShortString();
            var6 = var7.getSide().toString();
         }

         ItemStack var8 = var2.getInventory().getStack(var2.getInventory().getSelectedSlot());
         B(
            "MANUAL_TICK",
            "manualTick",
            Integer.toString(Ş),
            "x",
            Double.toString(var3.x),
            "y",
            Double.toString(var3.y),
            "z",
            Double.toString(var3.z),
            "vx",
            Double.toString(var4.x),
            "vy",
            Double.toString(var4.y),
            "vz",
            Double.toString(var4.z),
            "yaw",
            Float.toString(var2.getYaw()),
            "pitch",
            Float.toString(var2.getPitch()),
            "forward",
            Boolean.toString(var0.options.forwardKey.isPressed()),
            "back",
            Boolean.toString(var0.options.backKey.isPressed()),
            "left",
            Boolean.toString(var0.options.leftKey.isPressed()),
            "right",
            Boolean.toString(var0.options.rightKey.isPressed()),
            "jump",
            Boolean.toString(var0.options.jumpKey.isPressed()),
            "sneak",
            Boolean.toString(var0.options.sneakKey.isPressed()),
            "sprint",
            Boolean.toString(var0.options.sprintKey.isPressed()),
            "attack",
            Boolean.toString(var0.options.attackKey.isPressed()),
            "use",
            Boolean.toString(var0.options.useKey.isPressed()),
            "onGround",
            Boolean.toString(var2.isOnGround()),
            "slot",
            Integer.toString(var2.getInventory().getSelectedSlot()),
            "item",
            var8 != null && !var8.isEmpty() ? var8.getItem().toString() : "empty",
            "crosshairBlock",
            var5,
            "crosshairFace",
            var6,
            "screen",
            var0.currentScreen == null ? "none" : var0.currentScreen.getClass().getSimpleName()
         );
      }
   }

   public static void p(MinecraftClient var0) {
      long var1 = System.nanoTime();
      if (ĭ) {
         A(var0, var1);
      }

      if (ò && ǡ && var0 != null && var0.player != null && var0.options != null) {
         long var3 = Ő == 0L ? 0L : var1 - Ő;
         Ő = var1;
         ClientPlayerEntity var5 = var0.player;
         long var6 = var0.getWindow().getHandle();
         double[] var8 = new double[1];
         double[] var9 = new double[1];
         GLFW.glfwGetCursorPos(var6, var8, var9);
         double var10 = Ò == 0L ? 0.0 : var8[0] - Ě;
         double var12 = Ò == 0L ? 0.0 : var9[0] - ę;
         float var14 = var5.getYaw();
         float var15 = var5.getPitch();
         float var16 = Ò == 0L ? 0.0F : MathHelper.wrapDegrees(var14 - Ň);
         float var17 = Ò == 0L ? 0.0F : var15 - Ƈ;
         Ě = var8[0];
         ę = var9[0];
         Ň = var14;
         Ƈ = var15;
         Vec3d var18 = var5.getEntityPos();
         Vec3d var19 = var5.getVelocity();
         ItemStack var20 = var5.getInventory().getStack(var5.getInventory().getSelectedSlot());
         String var21 = "none";
         String var22 = "none";
         if (var0.crosshairTarget instanceof BlockHitResult var23) {
            var21 = var23.getBlockPos().toShortString();
            var22 = var23.getSide().toString();
         }

         Vec3d var24 = var5.getEyePos();
         double var25 = U == null ? -1.0 : var24.distanceTo(Vec3d.ofCenter(U));
         B(
            "MOVEMENT_FRAME",
            "frame",
            Long.toString(++Ò),
            "monoNs",
            Long.toString(var1),
            "frameDeltaNs",
            Long.toString(var3),
            "cursorX",
            Double.toString(var8[0]),
            "cursorY",
            Double.toString(var9[0]),
            "cursorDx",
            Double.toString(var10),
            "cursorDy",
            Double.toString(var12),
            "yawDelta",
            Float.toString(var16),
            "pitchDelta",
            Float.toString(var17),
            "manualTick",
            Integer.toString(Ş),
            "stateTicks",
            Integer.toString(Ɠ),
            "targetTicks",
            Integer.toString(Ü),
            "target",
            F(),
            "targetDistance",
            Double.toString(var25),
            "pathNode",
            Integer.toString(ǀ),
            "pathSize",
            Integer.toString(Í.size()),
            "candidate",
            Integer.toString(Ǎ),
            "candidateCount",
            Integer.toString(Ą.size()),
            "x",
            Double.toString(var18.x),
            "y",
            Double.toString(var18.y),
            "z",
            Double.toString(var18.z),
            "vx",
            Double.toString(var19.x),
            "vy",
            Double.toString(var19.y),
            "vz",
            Double.toString(var19.z),
            "yaw",
            Float.toString(var5.getYaw()),
            "pitch",
            Float.toString(var5.getPitch()),
            "bodyYaw",
            Float.toString(var5.bodyYaw),
            "headYaw",
            Float.toString(var5.headYaw),
            "forward",
            Boolean.toString(var0.options.forwardKey.isPressed()),
            "back",
            Boolean.toString(var0.options.backKey.isPressed()),
            "left",
            Boolean.toString(var0.options.leftKey.isPressed()),
            "right",
            Boolean.toString(var0.options.rightKey.isPressed()),
            "jump",
            Boolean.toString(var0.options.jumpKey.isPressed()),
            "sneak",
            Boolean.toString(var0.options.sneakKey.isPressed()),
            "sprint",
            Boolean.toString(var0.options.sprintKey.isPressed()),
            "attack",
            Boolean.toString(var0.options.attackKey.isPressed()),
            "use",
            Boolean.toString(var0.options.useKey.isPressed()),
            "rawW",
            Boolean.toString(GLFW.glfwGetKey(var6, 87) == 1),
            "rawA",
            Boolean.toString(GLFW.glfwGetKey(var6, 65) == 1),
            "rawS",
            Boolean.toString(GLFW.glfwGetKey(var6, 83) == 1),
            "rawD",
            Boolean.toString(GLFW.glfwGetKey(var6, 68) == 1),
            "rawSpace",
            Boolean.toString(GLFW.glfwGetKey(var6, 32) == 1),
            "rawShift",
            Boolean.toString(GLFW.glfwGetKey(var6, 340) == 1),
            "rawCtrl",
            Boolean.toString(GLFW.glfwGetKey(var6, 341) == 1),
            "mouse0",
            Boolean.toString(GLFW.glfwGetMouseButton(var6, 0) == 1),
            "mouse1",
            Boolean.toString(GLFW.glfwGetMouseButton(var6, 1) == 1),
            "mouse2",
            Boolean.toString(GLFW.glfwGetMouseButton(var6, 2) == 1),
            "mouse3",
            Boolean.toString(GLFW.glfwGetMouseButton(var6, 3) == 1),
            "mouse4",
            Boolean.toString(GLFW.glfwGetMouseButton(var6, 4) == 1),
            "mouse5",
            Boolean.toString(GLFW.glfwGetMouseButton(var6, 5) == 1),
            "mouse6",
            Boolean.toString(GLFW.glfwGetMouseButton(var6, 6) == 1),
            "mouse7",
            Boolean.toString(GLFW.glfwGetMouseButton(var6, 7) == 1),
            "onGround",
            Boolean.toString(var5.isOnGround()),
            "horizontalCollision",
            Boolean.toString(var5.horizontalCollision),
            "slot",
            Integer.toString(var5.getInventory().getSelectedSlot()),
            "item",
            var20 != null && !var20.isEmpty() ? var20.getItem().toString() : "empty",
            "crosshairBlock",
            var21,
            "crosshairFace",
            var22,
            "screen",
            var0.currentScreen == null ? "none" : var0.currentScreen.getClass().getSimpleName(),
            "lastAction",
            ů
         );
      }
   }

   private static void Õ(MinecraftClient var0) {
      AutoBuildController.BuildPhase var1 = Ã;
      º(var0);
      o++;
      G("CONTAINER screen intercepted: " + var0.currentScreen.getClass().getSimpleName());

      try {
         var0.player.closeHandledScreen();
      } catch (Throwable var3) {
         var0.setScreen(null);
      }

      if (var0.currentScreen != null && o >= 3) {
         var0.setScreen(null);
      }

      š = false;
      A(¢, "container_opened");
      if (õ != null) {
         P().add(õ.asLong());
      }

      X();
      ¢ = null;
      Ą.clear();
      Ǎ = 0;
      Í.clear();
      ǀ = 0;
      Ŏ = Long.MIN_VALUE;
      đ = Long.MIN_VALUE;
      Y = -1;
      Š = -1;
      Ɣ = false;
      Ċ = true;
      £ = 0;
      Ë = 0.0F;
      Ĺ = 0.0F;
      boolean var2 = var1 == AutoBuildController.BuildPhase.WATER_PLACE
         || var1 == AutoBuildController.BuildPhase.WATER_SWIM
         || var1 == AutoBuildController.BuildPhase.WATER_PICKUP;
      A(var2 ? var1 : (d() ? AutoBuildController.BuildPhase.POSITION : AutoBuildController.BuildPhase.TARGET));
   }

   private static void d(MinecraftClient var0) {
      G(var0);
      switch (J()[Ã.ordinal()]) {
         case 1:
            a(var0);
            break;
         case 2:
            i(var0);
            break;
         case 3:
            Â(var0);
            break;
         case 4:
            k(var0);
            break;
         case 5:
            t(var0);
            break;
         case 6:
            r(var0);
            break;
         case 7:
            j(var0);
            break;
         case 8:
            F(var0);
            break;
         case 9:
            C(var0);
            break;
         case 10:
            V(var0);
            break;
         case 11:
            P(var0);
            break;
         case 12:
            z(var0);
            break;
         case 13:
            I(var0);
            break;
         case 14:
            X(var0);
            break;
         case 15:
            R(var0);
            break;
         case 16:
            Z(var0);
      }
   }

   private static void a(MinecraftClient var0) {
      if (e()) {
         Ɠ = 0;
      } else {
         C();
         int var1 = 0;

         while (var1++ < 12) {
            int[] var2 = ¢(var0);
            if (var2 == null) {
               if (ù.B() == 0) {
                  h(var0);
                  Ƣ = 0;
                  A(AutoBuildController.BuildPhase.FINAL_VERIFY);
                  return;
               }

               h(var0);
               Ò(var0);
               return;
            }

            BlockPos var3 = B(var2);
            if (A(var0, var3, var2)) {
               Ħ.remove(var3.asLong());
            } else {
               K = var2;
               U = var3;
               A(var2[1], "target_selected");
               long var4 = var3.asLong();
               Ǻ.putIfAbsent(var4, Ņ);
               if (Ƒ != Long.MIN_VALUE && Ƒ != var4) {
                  String var6 = i ? "pose_batch" : (ƶ.contains(var4) ? "active_cluster" : "active_frontier");
                  String var7 = BlockPos.fromLong(Ƒ).toShortString();
                  G("TARGET_SWITCH from=" + var7 + " to=" + var3.toShortString() + " reason=" + var6);
                  B("TARGET_SWITCH", "from", var7, "to", var3.toShortString(), "reason", var6);
               }

               Ƒ = var4;
               if (ƶ.isEmpty() || !ƶ.contains(var3.asLong())) {
                  C(var0, var3);
               }

               ô = System.nanoTime();
               Ľ = ô;
               ¥ = 0L;
               ľ = 0L;
               Ă = 0L;
               ƭ = 0L;
               ķ = 0L;
               Ʋ = 0L;
               A(var2);
               if (B(var0, var3, var2) && E(var2)) {
                  A("waiting for vanilla fluid/bubble physics");
               } else if (D(var0, var3, var2)) {
                  A("double-chest half is waiting for its paired half");
               } else {
                  BlockState var11 = var0.world.getBlockState(var3);
                  BlockState var12 = A(var2);
                  if (E(var0, var3, var2) || D(var11, var12) || E(var11, var12)) {
                     Ũ = 0;
                     þ = -1000;
                     Þ = null;
                     A(AutoBuildController.BuildPhase.CONFIGURE);
                     return;
                  }

                  if (!F(var0, var3, var2)) {
                     Œ = false;
                     N();
                     G("REPAIR wrong solid BlockState at " + var3.toShortString());
                     A(AutoBuildController.BuildPhase.BREAK_WRONG);
                     return;
                  }

                  J(var0);
                  Ǎ = 0;
                  if (Ø(var0)) {
                     ¥ = System.nanoTime();
                     Ơ = Ơ + (¥ - Ľ);
                     G("PATH_READY ms=" + U() + " target=" + var3.toShortString() + " pathMs=" + A(¥ - Ľ));
                     if (¥ == 0L) {
                        ¥ = System.nanoTime();
                     }

                     Ɛ = AutoBuildController.BuildPhase.POSITION;
                     B();
                     p = Ņ;
                     ů = "target-selected";
                     G("TARGET_SELECTED ms=" + U() + " target=" + var3.toShortString() + " remaining=" + K(var0) + "/" + ǋ.size() + " attempt=" + C(var3));
                     AutoBuildController.State6 var8 = Ą.isEmpty() ? null : Ą.get(0);
                     if (var8 != null) {
                        if (!Í.isEmpty()) {
                           BlockPos var9 = Í.get(0);
                           Vec3d var10 = var0.player.getEyePos();
                           A(var0.player, new Vec3d(var9.getX() + 0.5, var10.y, var9.getZ() + 0.5));
                        } else {
                           A(var0.player, var8.D);
                        }
                     }

                     String var13 = var8 == null ? "current" : var8.C.toShortString();
                     String var14 = var8 == null ? "0" : String.format(Locale.ROOT, "%.3f", var8.F);
                     G("TARGET_SELECTED block=" + var3.toShortString() + " stand=" + var13 + " cluster=" + Long.toUnsignedString(c) + " score=" + var14);
                     B("TARGET_SELECTED", "block", var3.toShortString(), "stand", var13, "cluster", Long.toUnsignedString(c), "score", var14);
                     A(AutoBuildController.BuildPhase.MATERIAL);
                     i(var0);
                     return;
                  }

                  if (Ń) {
                     B(var3);
                     C();
                     Ɠ = 0;
                     return;
                  }

                  ĺ++;
                  if (Ż) {
                     G("PREFLIGHT recovery committing unreachable target " + var3.toShortString());
                     Ħ.remove(var3.asLong());
                     Ɛ = AutoBuildController.BuildPhase.POSITION;
                     B();
                     A(AutoBuildController.BuildPhase.MATERIAL);
                     i(var0);
                     return;
                  }

                  Ħ.add(var3.asLong());
                  G("PREFLIGHT deferred unreachable target " + var3.toShortString());
                  C();
               }
            }
         }

         Ɠ = 0;
         h(var0);
      }
   }

   private static int[] ¢(MinecraftClient var0) {
      Vec3d var1 = var0.player.getEntityPos();
      Vec3d var2 = var0.player.getEyePos();
      Item var3 = var0.player.getInventory().getSelectedStack().getItem();
      int[] var4 = E(var0);
      if (var4 != null) {
         G("COMPOUND continuation target=" + B(var4).toShortString());
         return A(var0, var4);
      }

      if (ƶ.isEmpty() || Ž != Ǣ || !x(var0)) {
         A(var0, var1);
      }

      int[] var5 = A(var0, var1, var2);
      if (var5 != null) {
         return A(var0, var5);
      }

      int[] var6 = recoveredHelper(var0);
      if (var6 != null) {
         return A(var0, var6);
      }

      int[] var7 = u(var0);
      if (var7 != null && A(var0, var7, B(var7))) {
         G("PREFETCH consumed reachable target=" + B(var7).toShortString());
         return A(var0, var7);
      }

      int[] var8 = B(var0, var1, var2, var3);
      if (var8 != null) {
         if (var7 != null) {
            Ĳ.add(0, var7);
         }

         return A(var0, var8);
      } else {
         if (var7 != null) {
            G("PREFETCH consumed target=" + B(var7).toShortString());
            return A(var0, var7);
         }

         for (int var9 = 0; var9 < 2; var9++) {
            if (ƶ.isEmpty() || Ž != Ǣ || !x(var0)) {
               A(var0, var1);
            }

            if (ƶ.isEmpty()) {
               return null;
            }

            int[] var10 = A(var0, var1, var2, var3);
            if (var10 != null) {
               T = 0;
               return A(var0, var10);
            }

            T++;
            F("all members temporarily unreachable");
         }

         return null;
      }
   }

   private static int[] E(MinecraftClient var0) {
      if (ś == Long.MIN_VALUE) {
         return null;
      }

      int[] var1 = Ó.get(ś);
      if (var1 != null && !A(var0, B(var1), var1)) {
         return G(var0, var1) ? var1 : null;
      }

      ś = Long.MIN_VALUE;
      return null;
   }

   private static int[] A(MinecraftClient var0, Vec3d var1, Vec3d var2) {
      if (ō != null && Ņ - m <= 120) {
         int[] var3 = null;
         double var4 = Double.MAX_VALUE;

         for (int[] var6 : ǋ) {
            if (H(var6) == ō && G(var0, var6)) {
               BlockPos var8 = B(var6);
               boolean var9 = ƶ.isEmpty() || ƶ.contains(var8.asLong()) || G(var0, var8, var6);
               if (var9) {
                  double var10 = var1.distanceTo(Vec3d.ofCenter(var8));
                  boolean var12 = var10 <= 5.5 && A(var0, var6, var8);
                  float[] var13 = A(var2, Vec3d.ofCenter(var8));
                  double var14 = var10 + Math.abs(MathHelper.wrapDegrees(var13[0] - var0.player.getYaw())) * 0.04;
                  if (var12) {
                     var14 -= 30.0;
                  }

                  var14 += A(var8, var6);
                  if (G(var0, var8, var6)) {
                     var14 -= 500.0;
                  }

                  if (var14 < var4) {
                     var4 = var14;
                     var3 = var6;
                  }
               }
            }
         }

         if (var3 != null) {
            G("MATERIAL_COMMIT item=" + ō + " target=" + B(var3).toShortString());
         }

         return var3;
      } else {
         return null;
      }
   }

   private static int[] recoveredHelper(MinecraftClient var0) {
      À(var0);

      while (Ɖ != null && !Ɖ.A.isEmpty()) {
         int[] var1 = Ɖ.A.removeFirst();
         BlockPos var2 = B(var1);
         long var3 = var2.asLong();
         if (G(var0, var1) && ƶ.contains(var3) && A(var0, var1, var2)) {
            Ĳ.removeIf(var2x -> B(var2x).asLong() == var3);
            i = true;
            return var1;
         }
      }

      D("exhausted");
      D(var0);
      return null;
   }

   private static void À(MinecraftClient var0) {
      if (var0 != null && var0.player != null && !ƶ.isEmpty()) {
         BlockPos var1 = U(var0);
         if (Ɖ != null) {
            if (Ɖ.C == c && Ɖ.E.equals(var1) && !Ɖ.A.isEmpty()) {
               return;
            }

            D("pose_or_cluster_changed");
         }

         Vec3d var2 = var0.player.getEntityPos();
         Vec3d var3 = var0.player.getEyePos();
         Item var4 = var0.player.getInventory().getSelectedStack().getItem();
         ArrayList var5 = new ArrayList();

         for (int[] var6 : ǋ) {
            BlockPos var8 = B(var6);
            Item var9 = H(var6);
            boolean var10 = var9 != null && var9 != Items.AIR && (var9 == var4 || A(var0, var9, 0, 35) >= 0);
            if (ƶ.contains(var8.asLong()) && G(var0, var6) && var10 && !(var2.distanceTo(Vec3d.ofCenter(var8)) > 5.5) && A(var0, var6, var8)) {
               var5.add(var6);
            }
         }

         var5.sort(Comparator.comparingDouble((int[] var4x) -> {
            BlockPos var5x = B(var4x);
            float[] var6x = A(var3, Vec3d.ofCenter(var5x));
            double var7 = Math.abs(MathHelper.wrapDegrees(var6x[0] - var0.player.getYaw())) + Math.abs(var6x[1] - var0.player.getPitch());
            double var9x = A(var5x, var4x) + var7 * 0.035 - A(var2, var5x, var4x) * 12.0;
            if (H(var4x) == var4) {
               var9x -= 5.0;
            }

            if (Ɓ != null && Ɓ.getManhattanDistance(var5x) <= 1.0) {
               var9x -= 18.0;
            }

            if (G(var0, var5x, var4x)) {
               var9x -= 500.0;
            }

            return var9x;
         }));
         if (!var5.isEmpty()) {
            if (var5.size() > 12) {
               var5.subList(12, var5.size()).clear();
            }

            Ɖ = new AutoBuildController.State2(var1, c, ļ, var5);
            G("POSE_BATCH stand=" + var1.toShortString() + " count=" + var5.size() + " cluster=" + Long.toUnsignedString(c));
            B("POSE_BATCH", "stand", var1.toShortString(), "count", Integer.toString(var5.size()), "cluster", Long.toUnsignedString(c));
         }
      }
   }

   private static void D(String var0) {
      if (Ɖ != null) {
         G("POSE_BATCH_COMPLETE placed=" + Ɖ.D + " planned=" + Ɖ.B + " stand=" + Ɖ.E.toShortString() + " reason=" + var0);
         B("POSE_BATCH_COMPLETE", "stand", Ɖ.E.toShortString(), "placed", Integer.toString(Ɖ.D), "planned", Integer.toString(Ɖ.B), "reason", var0);
         Ɖ = null;
         i = false;
      }
   }

   private static int[] u(MinecraftClient var0) {
      while (!Ĳ.isEmpty()) {
         int[] var1 = Ĳ.remove(0);
         BlockPos var2 = B(var1);
         if (G(var0, var1) && (ƶ.isEmpty() || ƶ.contains(var2.asLong()) || G(var0, var2, var1))) {
            u = null;
            return var1;
         }
      }

      u = null;
      return null;
   }

   private static int[] B(MinecraftClient var0, Vec3d var1, Vec3d var2, Item var3) {
      int[] var4 = null;
      double var5 = Double.MAX_VALUE;

      for (int var7 = 0; var7 < ǋ.size(); var7++) {
         int[] var8 = ǋ.get(var7);
         if (G(var0, var8)) {
            BlockPos var9 = B(var8);
            if (ƶ.isEmpty() || ƶ.contains(var9.asLong()) || G(var0, var9, var8)) {
               double var10 = var1.distanceTo(Vec3d.ofCenter(var9));
               if (!(var10 > 5.5) && A(var0, var8, var9)) {
                  float[] var12 = A(var2, Vec3d.ofCenter(var9));
                  double var13 = Math.abs(MathHelper.wrapDegrees(var12[0] - var0.player.getYaw())) + Math.abs(var12[1] - var0.player.getPitch());
                  int var15 = A(var1, var9, var8);
                  double var16 = var10 + var13 * 0.06 + (H(var8) == var3 ? -1.0 : 0.0) + A(var9, var8) - var15 * 12.0;
                  if (G(var0, var9, var8)) {
                     var16 -= 500.0;
                  }

                  if (var16 < var5) {
                     var5 = var16;
                     var4 = var8;
                  }
               }
            }
         }
      }

      return var4;
   }

   private static int[] A(MinecraftClient var0, Vec3d var1, Vec3d var2, Item var3) {
      int[] var4 = null;
      double var5 = Double.MAX_VALUE;

      for (int var7 = 0; var7 < ǋ.size(); var7++) {
         int[] var8 = ǋ.get(var7);
         BlockPos var9 = B(var8);
         boolean var10 = G(var0, var9, var8);
         if ((ƶ.contains(var9.asLong()) || var10) && G(var0, var8)) {
            double var11 = var9.getX() + 0.5 - var1.x;
            double var13 = var9.getY() + 0.5 - var1.y;
            double var15 = var9.getZ() + 0.5 - var1.z;
            double var17 = Math.sqrt(var11 * var11 + var15 * var15);
            double var19 = var17 + Math.abs(var13) * 1.5;
            if (!F(var0, var9)) {
               var19 += 40.0;
            }

            boolean var21 = A(var0, var8, var9);
            if (var21) {
               var19 -= 10.0;
               var19 -= A(var1, var9, var8) * 12.0;
            }

            if (H(var8) == var3) {
               var19 -= 1.5;
            }

            if (ń != null && H(var8) == ń) {
               var19 -= 3.0;
            }

            if (Ɓ != null && Ɓ.getManhattanDistance(var9) <= 1) {
               var19 -= 4.0;
            }

            var19 += A(var9, var8);
            var19 -= B(var0, var9) * 3.0;
            double var22 = O(var8);
            if (var22 < 0.0 && var17 > 6.0) {
               var22 = 0.0;
            }

            var19 += var22;
            if (var10) {
               var19 -= 500.0;
            }

            float[] var24 = A(var2, Vec3d.ofCenter(var9));
            var19 += Math.abs(MathHelper.wrapDegrees(var24[0] - var0.player.getYaw())) * 0.05;
            var19 += C(var9) * 8.0;
            if (var19 < var5) {
               var5 = var19;
               var4 = var8;
            }
         }
      }

      return var4;
   }

   private static int B(MinecraftClient var0, BlockPos var1) {
      int var2 = 0;
      Direction[] var3;
      int var4 = (var3 = Direction.values()).length;

      for (int var5 = 0; var5 < var4; var5++) {
         Direction var6 = var3[var5];
         if (var6.getOffsetY() == 0 && L(var0, var1.offset(var6))) {
            var2++;
         }
      }

      return var2;
   }

   private static int[] µ(MinecraftClient var0) {
      int[] var1 = null;
      int var2 = Integer.MAX_VALUE;

      for (int var3 = 0; var3 < ǋ.size(); var3++) {
         int[] var4 = ǋ.get(var3);
         BlockPos var5 = B(var4);
         if (ƶ.contains(var5.asLong()) && H(var0, var4)) {
            int var6 = C(var5);
            if (var6 < var2) {
               var2 = var6;
               var1 = var4;
            }
         }
      }

      return var1;
   }

   private static boolean x(MinecraftClient var0) {
      for (int var1 = 0; var1 < ǋ.size(); var1++) {
         int[] var2 = ǋ.get(var1);
         BlockPos var3 = B(var2);
         if (ƶ.contains(var3.asLong()) && !A(var0, var3, var2)) {
            return true;
         }
      }

      return false;
   }

   private static void A(MinecraftClient var0, Vec3d var1) {
      int[] var2 = null;
      double var3 = Double.MAX_VALUE;

      for (int var5 = 0; var5 < ǋ.size(); var5++) {
         int[] var6 = ǋ.get(var5);
         if (G(var0, var6)) {
            BlockPos var7 = B(var6);
            long var8 = var7.asLong();
            if (Ǡ.getOrDefault(var8, -1) != ļ || Ņ >= ó.getOrDefault(var8, 0)) {
               Ǡ.remove(var8);
               ó.remove(var8);
               double var10 = var1.distanceTo(Vec3d.ofCenter(var7));
               if (Ɓ != null) {
                  var10 += Math.min(12.0, Math.sqrt(Ɓ.getManhattanDistance(var7))) * 0.35;
               }

               if (var10 < var3) {
                  var3 = var10;
                  var2 = var6;
               }
            }
         }
      }

      if (var2 != null) {
         C(var0, B(var2));
      }
   }

   private static void C(MinecraftClient var0, BlockPos var1) {
      long var2 = c;
      ƶ.clear();
      T = 0;
      Ž = Ǣ;
      if (var1 != null) {
         ArrayList var4 = new ArrayList();
         ƶ.add(var1.asLong());
         var4.add(var1);

         for (int var5 = 0; var5 < var4.size() && ƶ.size() < 24; var5++) {
            BlockPos var6 = (BlockPos)var4.get(var5);

            for (int var7 = 0; var7 < ǋ.size(); var7++) {
               int[] var8 = ǋ.get(var7);
               BlockPos var9 = B(var8);
               long var10 = var9.asLong();
               if (!ƶ.contains(var10) && !A(var0, var9, var8) && var9.getManhattanDistance(var6) <= 3 && var9.getManhattanDistance(var1) <= 9) {
                  ƶ.add(var10);
                  var4.add(var9);
                  if (ƶ.size() >= 24) {
                     break;
                  }
               }
            }
         }

         c = A(ƶ);
         g = 0;
         if (var2 != Long.MIN_VALUE && var2 != c) {
            G("CLUSTER_SWITCH old=" + Long.toUnsignedString(var2) + " new=" + Long.toUnsignedString(c) + " reason=previous_cluster_complete_or_blocked");
            B("CLUSTER_SWITCH", "old", Long.toUnsignedString(var2), "new", Long.toUnsignedString(c), "reason", "previous_cluster_complete_or_blocked");
         }

         G("ACTIVE_CLUSTER id=" + Long.toUnsignedString(c) + " size=" + ƶ.size() + " remaining=" + N(var0) + " seed=" + var1.toShortString());
         B("ACTIVE_CLUSTER", "id", Long.toUnsignedString(c), "size", Integer.toString(ƶ.size()), "remaining", Integer.toString(N(var0)));
      }
   }

   private static long A(Set<Long> var0) {
      ArrayList<Long> var1 = new ArrayList<Long>(var0);
      var1.sort(Long::compareUnsigned);
      long var2 = -3750763034362895579L;

      for (Long var4 : (Iterable<Long>)(Iterable<?>)(var1)) {
         var2 ^= var4;
         var2 *= 1099511628211L;
      }

      return var2;
   }

   private static int N(MinecraftClient var0) {
      int var1 = 0;

      for (Long var2 : ƶ) {
         int[] var4 = Ó.get(var2);
         if (var4 != null && Ð.contains(var2) && !A(var0, B(var4), var4)) {
            var1++;
         }
      }

      return var1;
   }

   private static void F(String var0) {
      if (!ƶ.isEmpty()) {
         long var1 = c;

         for (Long var3 : ƶ) {
            Ǡ.put(var3, ļ);
            ó.put(var3, Ņ + 120);
         }

         G("CLUSTER_SWITCH old=" + Long.toUnsignedString(var1) + " new=none reason=" + var0 + " remaining=" + ƶ.size());
         B("CLUSTER_SWITCH", "old", Long.toUnsignedString(var1), "new", "none", "reason", var0);
         ƶ.clear();
         T = 0;
         Ž = -1;
         c = Long.MIN_VALUE;
         g = 0;
         Ć = null;
      }
   }

   private static void I(String var0) {
      int var1 = 0;

      for (Long var2 : new ArrayList<>(Ð)) {
         if (Ǡ.remove(var2) != null) {
            var1++;
         }

         ó.remove(var2);
      }

      ƶ.clear();
      T = 0;
      Ž = -1;
      c = Long.MIN_VALUE;
      g = 0;
      Ć = null;
      Ħ.clear();
      â.clear();
      ō = null;
      ŵ = null;
      m = -1000;
      G("TARGET_STARVATION_RECOVERY layer=" + Ǣ + " remaining=" + ù.B() + " releasedClusters=" + var1 + " reason=" + var0);
      B(
         "TARGET_STARVATION_RECOVERY",
         "layer",
         Integer.toString(Ǣ),
         "remaining",
         Integer.toString(ù.B()),
         "releasedClusters",
         Integer.toString(var1),
         "reason",
         var0
      );
   }

   private static int K(MinecraftClient var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < ǋ.size(); var2++) {
         if (G(var0, ǋ.get(var2))) {
            var1++;
         }
      }

      return var1;
   }

   private static void F(BlockPos var0) {
      if (var0 != null) {
         for (int var1 = 0; var1 < ǋ.size(); var1++) {
            BlockPos var2 = B(ǋ.get(var1));
            if (var2.getManhattanDistance(var0) <= 4) {
               long var3 = var2.asLong();
               â.remove(var3);
               ƌ.remove(var3);
               Ħ.remove(var3);
               ć.remove(var3);
               Ǭ.remove(var3);
            }
         }
      }
   }

   private static int C(BlockPos var0) {
      return â.getOrDefault(var0.asLong(), 0);
   }

   private static int[] A(MinecraftClient var0, int[] var1) {
      BlockPos var2 = B(var1);
      if (Ž == Ǣ && !ƶ.isEmpty()) {
         if (!ƶ.contains(var2.asLong())) {
            ƶ.add(var2.asLong());
         }
      } else {
         C(var0, var2);
      }

      â.merge(var2.asLong(), 1, Integer::sum);
      return var1;
   }

   private static void B(BlockPos var0) {
      if (var0 != null) {
         long var1 = var0.asLong();
         int var3 = â.getOrDefault(var1, 0);
         if (var3 > 0) {
            â.put(var1, var3 - 1);
         }
      }
   }

   private static boolean G(MinecraftClient var0, int[] var1) {
      return H(var0, var1) && C(B(var1)) < 2;
   }

   private static boolean H(MinecraftClient var0, int[] var1) {
      if (var1 != null && var1[1] == Ǣ) {
         BlockPos var2 = B(var1);
         return !A(var0, var2, var1) && !Ħ.contains(var2.asLong()) && (Ż || F(var0, var2));
      } else {
         return false;
      }
   }

   private static boolean G(MinecraftClient var0, BlockPos var1, int[] var2) {
      BlockState var3 = A(var2);
      if (var3 != null && A(var3, Properties.CHEST_TYPE) != null && A(A(var3, Properties.CHEST_TYPE)) != 0) {
         BlockPos var4 = B(var1, var2);
         if (var4 == null) {
            return false;
         }

         BlockState var5 = var0.world.getBlockState(var4);
         return var5 != null && var5.getBlock() == var3.getBlock() && A(A(var5, Properties.CHEST_TYPE)) == 0 && A(var5, var3, Properties.HORIZONTAL_FACING);
      } else {
         return false;
      }
   }

   private static boolean F(MinecraftClient var0, BlockPos var1) {
      int[] var2 = var1 == null ? null : Ó.get(var1.asLong());
      if (var2 != null && C(var2) && H(var2) == J("kelp") && B(var0.world.getBlockState(var1.down()))) {
         return true;
      }

      Direction[] var3;
      int var4 = (var3 = Direction.values()).length;

      for (int var5 = 0; var5 < var4; var5++) {
         Direction var6 = var3[var5];
         if (L(var0, var1.offset(var6))) {
            return true;
         }
      }

      return false;
   }

    private static boolean A(MinecraftClient minecraftClient, int[] nArray, BlockPos blockPos) {
        if (minecraftClient != null && minecraftClient.player != null && blockPos != null && AutoBuildController.K(minecraftClient, blockPos) && AutoBuildController.A(minecraftClient, minecraftClient.player.getBoundingBox(), blockPos)) {
            int[] nArray2 = K;
            BlockPos blockPos2 = U;
            K = nArray;
            U = blockPos;
            try {
                Vec3d vec3d = minecraftClient.player.getEyePos();
                Direction[] directionArray = Direction.values();
                int n = directionArray.length;
                int n2 = 0;
                while (n2 < n) {
                    Direction direction;
                    Vec3d vec3d2;
                    Direction direction2 = directionArray[n2];
                    BlockPos blockPos3 = blockPos.offset(direction2);
                    if (AutoBuildController.J(minecraftClient, blockPos3) && vec3d.distanceTo(vec3d2 = AutoBuildController.A(blockPos3, direction = direction2.getOpposite())) <= 4.5 && AutoBuildController.A(minecraftClient, direction2, direction, vec3d, vec3d2) && AutoBuildController.A(minecraftClient, vec3d, vec3d2, blockPos3, direction)) {
                        K = nArray2;
                        U = blockPos2;
                        return true;
                    }
                    ++n2;
                }
                K = nArray2;
                U = blockPos2;
                return false;
            }
            catch (Throwable throwable) {
                K = nArray2;
                U = blockPos2;
                throw throwable;
            }
        }
        return false;
    }

   private static boolean Ø(MinecraftClient var0) {
      if (Ü(var0)) {
         return true;
      }

      BlockPos var1 = U(var0);
      int var2 = 0;

      for (int var3 = 0; var3 < Ą.size(); var3++) {
         AutoBuildController.State6 var4 = Ą.get(var3);
         boolean var5 = G(var0, var4);
         boolean var6 = false;
         boolean var7 = false;
         if (!var5 && E(var0, var4)) {
            if (var2++ >= 2) {
               continue;
            }

            Vec3d var8 = A(var0.player, var4.C, var4.A);
            boolean var9 = var8.distanceTo(var4.D) <= 4.5 && A(var0, var8, var4.D, var4.E, var4.B);
            if (var9) {
               var7 = true;
               var5 = K(var0, var1, var4.C);
            }

            var6 = var5;
            if (var6 && !E(var0.player.getEntityPos(), var4.C)) {
               var5 = false;
               var6 = false;
               B("PATH_EXECUTION_STALLED", "target", F(), "progressRate", "0", "reason", "nonlocal_detour");
            }
         }

         if (!var5) {
            if (var7 && !Ń) {
               A(var4, "no_route");
            }

            Í.clear();
            ǀ = 0;
            Ŏ = Long.MIN_VALUE;
         } else {
            if (F(var0, var4)) {
               if (var3 > 0) {
                  Ą.remove(var3);
                  Ą.add(0, var4);
               }

               if (var6) {
                  ǀ = 0;
                  Ŏ = var4.C.asLong() ^ Long.rotateLeft(var4.E.asLong(), 17);
                  đ = U.asLong();
                  Y = Ƅ;
                  Š = Ņ;
                  B(var0.player.getEntityPos(), var4.C);
               } else {
                  Í.clear();
                  ǀ = 0;
                  Ŏ = Long.MIN_VALUE;
               }

               return true;
            }

            A(var4, "unsafe_post_placement_escape");
            Í.clear();
            ǀ = 0;
            Ŏ = Long.MIN_VALUE;
         }
      }

      Ą.clear();
      ¢ = null;
      return false;
   }

   private static boolean Ü(MinecraftClient var0) {
      for (int var1 = 0; var1 < Ą.size(); var1++) {
         AutoBuildController.State6 var2 = Ą.get(var1);
         if (!A(U, var2) && D(var0, var2) && F(var0, var2)) {
            if (var1 > 0) {
               Ą.remove(var1);
               Ą.add(0, var2);
            }

            ¢ = var2;
            Ǎ = 0;
            Ċ = false;
            Í.clear();
            ǀ = 0;
            Ŏ = Long.MIN_VALUE;
            đ = Long.MIN_VALUE;
            Y = -1;
            Š = -1;
            G("DIRECT_PLACE_FROM_CURRENT_POSE target=" + F() + " stand=" + U(var0).toShortString());
            B("DIRECT_PLACE_FROM_CURRENT_POSE", "target", F(), "stand", U(var0).toShortString());
            return true;
         }
      }

      return false;
   }

   private static void i(MinecraftClient var0) {
      if (!d()) {
         A(AutoBuildController.BuildPhase.TARGET);
      } else if (!ª(var0)) {
         G("NAVIGATION cancelled stale active target=" + F());
         º(var0);
         C();
         A(AutoBuildController.BuildPhase.TARGET);
      } else if (M(var0)) {
         A(AutoBuildController.BuildPhase.NEXT);
      } else if (Ɯ == null && !ū || !l(var0)) {
         Item var1 = H(K);
         if (var1 == null || var1 == Items.AIR) {
            B(E(K) ? "physics-derived state will be revisited after neighboring sources update" : "schematic state has no vanilla placeable item");
         } else if (į.contains(var1) && A(var0, var1, 0, 35) < 0) {
            B("material already confirmed unavailable this pass: " + var1);
         } else {
            į.remove(var1);
            AutoBuildController.PlacementReadiness var2 = E(var0, var1);
            if (var2 == AutoBuildController.PlacementReadiness.READY) {
               A(var1);
               z = false;
               G("MATERIAL ready item=" + var1 + " slot=" + var0.player.getInventory().getSelectedSlot());
               AutoBuildController.BuildPhase var3 = Ɛ;
               A(var3);
               if (var3 == AutoBuildController.BuildPhase.POSITION) {
                  k(var0);
               } else if (var3 == AutoBuildController.BuildPhase.AIM) {
                  t(var0);
               }
            } else if (var2 == AutoBuildController.PlacementReadiness.UNAVAILABLE) {
               if (!z) {
                  ItemStack var4 = var0.player.getInventory().getSelectedStack();
                  G(
                     "MATERIAL unavailable want="
                        + var1
                        + " held="
                        + (var4.isEmpty() ? "empty" : var4.getItem())
                        + " selected="
                        + var0.player.getInventory().getSelectedSlot()
                  );
                  z = true;
               }

               if (Ɠ >= 20) {
                  Ō = var1;
                  C(var0, var1);
               }
            } else if (var2 == AutoBuildController.PlacementReadiness.FAILED) {
               B("inventory selection did not acknowledge after " + ŉ + " action(s)");
            }
         }
      }
   }

   private static void A(Item var0) {
      if (var0 != null && var0 != ō) {
         ŵ = ō;
         ō = var0;
         m = Ņ;
         G("MATERIAL_COMMIT_CHANGED previous=" + ŵ + " current=" + ō);
      } else if (var0 != null) {
         m = Ņ;
      }
   }

   private static double A(BlockPos var0, int[] var1) {
      if (Ɓ != null && var0 != null) {
         double var2 = Ɓ.getManhattanDistance(var0);
         double var4 = Math.min(18.0, var2 * 0.9);
         if (var2 <= 1.0) {
            var4 -= 14.0;
         } else if (var2 <= 3.0) {
            var4 -= 8.0;
         }

         if (ō != null && H(var1) == ō) {
            var4 -= 36.0;
         } else if (ń != null && H(var1) == ń) {
            var4 -= 16.0;
         }

         if (E != null) {
            int var6 = Ɓ.getX() - E.getX();
            int var7 = Ɓ.getY() - E.getY();
            int var8 = Ɓ.getZ() - E.getZ();
            int var9 = var0.getX() - Ɓ.getX();
            int var10 = var0.getY() - Ɓ.getY();
            int var11 = var0.getZ() - Ɓ.getZ();
            int var12 = var6 * var9 + var7 * var10 + var8 * var11;
            if (var12 > 0) {
               var4 -= 3.0;
            } else if (var12 < 0) {
               var4 += 2.0;
            }
         }

         return var4;
      } else {
         return 0.0;
      }
   }

   private static int A(Vec3d var0, BlockPos var1, int[] var2) {
      if (var0 != null && var1 != null && var2 != null) {
         Item var3 = H(var2);
         if (var3 == null) {
            return 0;
         }

         int var4 = A(var0, var1, var3, true);
         int var5 = A(var0, var1, var3, false);
         return Math.max(var4, var5);
      } else {
         return 0;
      }
   }

   private static int A(Vec3d var0, BlockPos var1, Item var2, boolean var3) {
      double var4 = (var3 ? var1.getX() : var1.getZ()) + 0.5;
      double var6 = var3 ? var0.x : var0.z;
      double var8 = var3 ? Math.abs(var1.getZ() + 0.5 - var0.z) : Math.abs(var1.getX() + 0.5 - var0.x);
      if (!(Math.abs(var4 - var6) < 1.25) && !(var8 > 4.5)) {
         int var10 = var4 > var6 ? -1 : 1;
         int var11 = 0;

         for (int var12 = 1; var12 <= 3; var12++) {
            int var13 = var3 ? var10 * var12 : 0;
            int var14 = var3 ? 0 : var10 * var12;
            BlockPos var15 = var1.add(var13, 0, var14);
            long var16 = var15.asLong();
            int[] var18 = Ó.get(var16);
            if (var18 == null || !Ð.contains(var16) || !ƶ.isEmpty() && !ƶ.contains(var16) || H(var18) != var2) {
               break;
            }

            double var19 = (var3 ? var15.getX() : var15.getZ()) + 0.5;
            if (Math.abs(var19 - var6) >= Math.abs(var4 - var6)) {
               break;
            }

            var11++;
         }

         return var11;
      } else {
         return 0;
      }
   }

   private static void Ç(MinecraftClient var0) {
      if (U != null && var0 != null && var0.player != null) {
         long var1 = U.asLong();
         if (ƅ != var1) {
            ƅ = var1;
            Ĳ.clear();
            u = null;
            if (i && Ɖ != null && !Ɖ.A.isEmpty()) {
               for (int[] var3 : Ɖ.A) {
                  if (H(var0, var3)) {
                     Ĳ.add(var3);
                     if (Ĳ.size() >= 6) {
                        break;
                     }
                  }
               }

               if (!Ĳ.isEmpty()) {
                  u = Ɖ.E;
                  int[] var30 = Ĳ.get(0);
                  A(var0.player, Vec3d.ofCenter(B(var30)));
                  G("PREFETCH pose-batch next=" + B(var30).toShortString() + " remaining=" + Ĳ.size());
                  return;
               }
            }

            LinkedHashSet var29 = new LinkedHashSet();
            BlockPos var31 = U;
            BlockPos var5 = Ɓ;
            Item var6 = H(K);
            Vec3d var7 = var0.player.getEntityPos();

            for (int var8 = 0; var8 < 6; var8++) {
               int[] var9 = null;
               BlockPos var10 = null;
               double var11 = Double.MAX_VALUE;

               for (int[] var13 : ǋ) {
                  BlockPos var15 = B(var13);
                  long var16 = var15.asLong();
                  if (var16 != var1 && !var29.contains(var16) && H(var0, var13) && (ƶ.isEmpty() || ƶ.contains(var16) || G(var0, var15, var13))) {
                     double var18 = var31.getManhattanDistance(var15);
                     double var20 = var18 * 2.0 + var7.distanceTo(Vec3d.ofCenter(var15)) * 0.25;
                     if (var18 <= 1.0) {
                        var20 -= 24.0;
                     } else if (var18 <= 3.0) {
                        var20 -= 12.0;
                     } else if (var18 > 64.0) {
                        var20 += 50.0;
                     }

                     if (var6 != null && H(var13) == var6) {
                        var20 -= 8.0;
                     }

                     if (A(var0, var13, var15)) {
                        var20 -= 80.0;
                        var20 -= A(var7, var15, var13) * 12.0;
                     } else {
                        var20 += 20.0;
                     }

                     if (F(var0, var15)) {
                        var20 -= 3.0;
                     }

                     if (G(var0, var15, var13)) {
                        var20 -= 500.0;
                     }

                     var20 -= B(var0, var15) * 2.0;
                     var20 += C(var15) * 8.0;
                     if (var5 != null) {
                        int var22 = var31.getX() - var5.getX();
                        int var23 = var31.getY() - var5.getY();
                        int var24 = var31.getZ() - var5.getZ();
                        int var25 = var15.getX() - var31.getX();
                        int var26 = var15.getY() - var31.getY();
                        int var27 = var15.getZ() - var31.getZ();
                        int var28 = var22 * var25 + var23 * var26 + var24 * var27;
                        if (var28 > 0) {
                           var20 -= 5.0;
                        } else if (var28 < 0) {
                           var20 += 4.0;
                        }
                     }

                     if (var20 < var11) {
                        var11 = var20;
                        var9 = var13;
                        var10 = var15;
                     }
                  }
               }

               if (var9 == null || var10 == null) {
                  break;
               }

               Ĳ.add(var9);
               var29.add(var10.asLong());
               var5 = var31;
               var31 = var10;
               var6 = H(var9);
            }

            if (!Ĳ.isEmpty()) {
               int[] var32 = Ĳ.get(0);
               u = F(var0, var32);
               Item var33 = H(var32);
               if (var33 != null) {
                  A(var0, var33, 0, 35);
               }

               G("PREFETCH planned " + Ĳ.size() + " target(s), next=" + B(var32).toShortString() + " stand=" + (u == null ? "current" : u.toShortString()));
            }
         }
      }
   }

   private static BlockPos F(MinecraftClient var0, int[] var1) {
      BlockPos var2 = B(var1);
      if (A(var0, var1, var2)) {
         return U(var0);
      }

      BlockPos var3 = U(var0);
      Vec3d var4 = var0.player.getEntityPos();
      LinkedHashSet var5 = new LinkedHashSet();

      for (int var6 = 1; var6 <= 4; var6++) {
         for (int var7 = -var6; var7 <= var6; var7++) {
            for (int var8 = -var6; var8 <= var6; var8++) {
               if (Math.max(Math.abs(var7), Math.abs(var8)) == var6) {
                  int[] var9;
                  int var10 = (var9 = new int[]{var3.getY(), var3.getY() + 1, var3.getY() - 1}).length;

                  for (int var11 = 0; var11 < var10; var11++) {
                     int var12 = var9[var11];
                     var5.add(new BlockPos(var2.getX() + var7, var12, var2.getZ() + var8));
                  }
               }
            }
         }
      }

      BlockPos var17 = null;
      double var18 = Double.MAX_VALUE;

      for (BlockPos var19 : (Iterable<BlockPos>)(Iterable<?>)(var5)) {
         if (!var19.equals(U)
            && !var19.up().equals(U)
            && !var19.equals(var2)
            && !var19.up().equals(var2)
            && E(var0, var19)
            && A(var0, A(var19), var2)
            && D(var0, var3, var19)) {
            Vec3d var21 = A(var0.player, var19, N(var1));
            double var22 = var21.distanceTo(Vec3d.ofCenter(var2));
            if (!(var22 > 5.25)) {
               double var14 = var4.distanceTo(Vec3d.ofCenter(var19)) + Math.abs(var22 - 3.0) * 0.35;
               if (N(var0, var19)) {
                  var14 -= 4.0;
               }

               int var16 = H();
               if (var19.getY() < var16 && var3.getY() >= var16) {
                  var14 += (var16 - var19.getY()) * 80.0;
               }

               if (var14 < var18) {
                  var18 = var14;
                  var17 = var19;
               }
            }
         }
      }

      return var17;
   }

   private static boolean Ì(MinecraftClient var0) {
      if (Ĳ.isEmpty() || var0 == null || var0.player == null) {
         return false;
      }

      if (!var0.player.isOnGround()) {
         h(var0);
         Ɣ = false;
         return false;
      }

      int[] var1 = Ĳ.get(0);
      if (!H(var0, var1)) {
         return false;
      }

      BlockPos var2 = B(var1);
      if (!ƶ.isEmpty() && !ƶ.contains(var2.asLong())) {
         return false;
      }

      A(var0.player, Vec3d.ofCenter(var2));
      if (A(var0, var1, var2)) {
         if (Ɣ && Ó(var0)) {
            return true;
         }

         h(var0);
         Ɣ = false;
         return false;
      } else {
         if (u == null || !E(var0, u)) {
            u = F(var0, var1);
         }

         if (u == null) {
            return false;
         } else {
            Vec3d var3 = var0.player.getEntityPos();
            double var4 = u.getX() + 0.5;
            double var6 = u.getZ() + 0.5;
            double var8 = var4 - var3.x;
            double var10 = var6 - var3.z;
            double var12 = Math.sqrt(var8 * var8 + var10 * var10);
            double var14 = u.getY() - var3.y;
            if (var12 <= 0.42) {
               return Ɣ;
            } else {
               return !(var12 > 5.0) && !(Math.abs(var14) > 0.75) && D(var0, U(var0), u) ? A(var0, var4, var6, var12, var14) : false;
            }
         }
      }
   }

   private static void C(MinecraftClient var0, Item var1) {
      º(var0);
      ǔ = var1;
      ž = A(var0, var1);
      Ɲ = 0;
      ǟ = "TIMEOUT";
      V = null;
      Ǫ = false;
      Ì = AutoBuildController.RestockPhase.SEND;
      ǫ = 0;
      G("RESTOCK begin item=" + Ƨ.A(var1) + " before=" + ž);
      A(AutoBuildController.BuildPhase.RESTOCK);
   }

   private static void Â(MinecraftClient var0) {
      º(var0);
      switch (M()[Ì.ordinal()]) {
         case 1:
            String var1 = AutoBuildClient.D != null && AutoBuildClient.D.J != null ? AutoBuildClient.D.J : "/ah ";
            ž = A(var0, ǔ);
            AuctionScreenParser.C(var1 + Ƨ.A(ǔ));
            A(AutoBuildController.RestockPhase.WAIT_SCREEN);
            break;
         case 2:
            if (var0.currentScreen instanceof HandledScreen && AuctionScreenParser.A(var0.currentScreen)) {
               A(AutoBuildController.RestockPhase.SCAN);
            } else if (ǫ > 100) {
               C("SCREEN_FAIL");
            }
            break;
         case 3:
            if (!(var0.currentScreen instanceof HandledScreen var2)) {
               C("SCREEN_FAIL");
               return;
            }

            V = AuctionScreenParser.A(var2.getScreenHandler(), ǔ);
            if (V == null) {
               String var9 = AuctionScreenParser.A(var2.getScreenHandler(), var0.currentScreen);
               C(var9 != null ? var9 : (AuctionScreenParser.A(var2.getScreenHandler()) < 0 ? "NO_LISTINGS" : "WRONG_ITEM"));
            } else {
               G("RESTOCK listing slot=" + V.component1() + " price=" + V.component3());
               A(AutoBuildController.RestockPhase.CLICK);
            }
            break;
         case 4:
            if (!(var0.currentScreen instanceof HandledScreen var3)) {
               C("SCREEN_FAIL");
               return;
            }

            AuctionScreenParser.A(var3.getScreenHandler(), V.component1());
            Ǫ = false;
            A(AutoBuildController.RestockPhase.WAIT_RESULT);
            break;
         case 5:
            int var4 = A(var0, ǔ);
            if (var4 > ž) {
               G("RESTOCK verified item=" + Ƨ.A(ǔ) + " delta=" + (var4 - ž));
               A(AutoBuildController.RestockPhase.DONE);
               return;
            }

            if (AutoBuildClient.D != null
               && AutoBuildClient.D.C
               && !Ǫ
               && AutoBuildClient.D.L >= 0
               && ǫ >= 2
               && var0.currentScreen instanceof HandledScreen var5) {
               AuctionScreenParser.A(var5.getScreenHandler(), AutoBuildClient.D.L);
               Ǫ = true;
            }

            if (ǫ > 80) {
               String var10 = var0.currentScreen instanceof HandledScreen var12 ? AuctionScreenParser.A(var12.getScreenHandler(), var0.currentScreen) : null;
               C(var10 != null ? var10 : "TIMEOUT");
            }
            break;
         case 6:
            AuctionScreenParser.A();
            B();
            T();
            b();
            A(AutoBuildController.BuildPhase.MATERIAL);
            break;
         case 7:
            Ɲ++;
            int var6 = AutoBuildClient.D != null ? Math.max(1, AutoBuildClient.D.V) : 3;
            AuctionScreenParser.A();
            if (Ɲ >= var6) {
               Item var11 = ǔ;
               String var8 = ǟ;
               G("RESTOCK_FAILED " + Ƨ.A(var11) + " " + var8);
               į.add(var11);
               T();
               B("RESTOCK_FAILED " + var8);
            } else {
               A(AutoBuildController.RestockPhase.BACKOFF);
            }
            break;
         case 8:
            int var7 = AutoBuildClient.D != null ? Math.max(1, AutoBuildClient.D.N / 50) : 30;
            if (ǫ >= var7) {
               A(AutoBuildController.RestockPhase.SEND);
            }
      }
   }

   private static int A(MinecraftClient var0, Item var1) {
      if (var0 != null && var0.player != null && var1 != null) {
         int var2 = 0;
         PlayerInventory var3 = var0.player.getInventory();

         for (int var4 = 0; var4 <= 35; var4++) {
            ItemStack var5 = var3.getStack(var4);
            if (A(var5, var1)) {
               var2 += var5.getCount();
            }
         }

         return var2;
      } else {
         return 0;
      }
   }

   private static void A(AutoBuildController.RestockPhase var0) {
      Ì = var0;
      ǫ = 0;
      É = Ņ;
   }

   private static void C(String var0) {
      ǟ = var0;
      A(AutoBuildController.RestockPhase.FAIL);
   }

   private static void T() {
      ǔ = null;
      ž = 0;
      Ɲ = 0;
      ǫ = 0;
      ǟ = "TIMEOUT";
      V = null;
      Ǫ = false;
      Ì = AutoBuildController.RestockPhase.SEND;
   }

   private static void k(MinecraftClient var0) {
      if (!d()) {
         A(AutoBuildController.BuildPhase.TARGET);
      } else if (M(var0)) {
         A(AutoBuildController.BuildPhase.NEXT);
      } else if (ƚ > 0) {
         if (!Û(var0) && !A(var0, AutoBuildController.BuildPhase.POSITION)) {
            B("safe outward escape could not leave the blocked navigation island");
         }
      } else if (Ɯ == null && !ū) {
         if (Ą.isEmpty()) {
            J(var0);
            Ǎ = 0;
            if (Ą.isEmpty()) {
               if (!º && Y(var0)) {
                  return;
               }

               if (A(var0)) {
                  return;
               }

               if (l(var0)) {
                  return;
               }

               if (A(var0, AutoBuildController.BuildPhase.POSITION)) {
                  return;
               }

               B("no vanilla-reachable support/face/standing position");
               return;
            }
         }

         if (Ǎ >= Ą.size()) {
            B("all " + Ą.size() + " placement interactions exhausted");
         } else {
            Ü(var0);
            ¢ = Ą.get(Ǎ);
            if (!E(var0, ¢)) {
               D(var0, "candidate invalidated before movement");
            } else if (!F(var0, ¢)) {
               D(var0, "placement would seal the selected standing cell from every safe exit");
            } else {
               ClientPlayerEntity var1 = var0.player;
               if (D(var0, ¢)) {
                  Ċ = false;
                  Ë = 0.0F;
                  Ĺ = 0.0F;
                  G("POSITION current pose already valid candidate=" + (Ǎ + 1) + "/" + Ą.size());
                  A(AutoBuildController.BuildPhase.AIM);
                  t(var0);
               } else {
                  Vec3d var2 = var1.getEntityPos();
                  long var3 = ¢.C.asLong() ^ Long.rotateLeft(¢.E.asLong(), 17);
                  long var5 = U.asLong();
                  boolean var7 = Ŏ != var3 || đ != var5 || Y != Ƅ || Š < 0 || Ņ - Š > 100;
                  if (var7) {
                     Í.clear();
                     ǀ = 0;
                     Ŏ = var3;
                     đ = var5;
                     Y = Ƅ;
                     Š = Ņ;
                     Ű = Float.MAX_VALUE;
                     ą = 0;
                     C(var1.getEntityPos());
                     if (Ċ && U(var0).equals(¢.C)) {
                        D(var0, "rejected interaction requires a different real standing cell");
                        return;
                     }

                     if (!K(var0, U(var0), ¢.C)) {
                        if (Ń) {
                           Ŏ = Long.MIN_VALUE;
                           đ = Long.MIN_VALUE;
                           return;
                        }

                        D(var0, "no bounded local walking route to candidate");
                        return;
                     }

                     if (!E(var2, ¢.C)) {
                        B("PATH_EXECUTION_STALLED", "target", F(), "progressRate", "0", "reason", "nonlocal_detour");
                        D(var0, "planner path is a nonlocal detour for this standing pose");
                        return;
                     }

                     B(var2, ¢.C);
                  }

                  while (ǀ < Í.size()) {
                     BlockPos var8 = Í.get(ǀ);
                     double var9 = var8.getX() + 0.5 - var2.x;
                     double var11 = var8.getZ() + 0.5 - var2.z;
                     if (Math.sqrt(var9 * var9 + var11 * var11) > 0.42 || Math.abs(var8.getY() - var2.y) > 0.75) {
                        break;
                     }

                     ǀ++;
                     Ú = Double.MAX_VALUE;
                     ǘ = 0;
                     ű = Ņ;
                  }

                  BlockPos var32 = ǀ < Í.size() ? Í.get(ǀ) : ¢.C;
                  if (!var1.isOnGround() || E(var0, var32)) {
                     double var33 = var32.getX() + 0.5;
                     double var34 = var32.getY();
                     double var13 = var32.getZ() + 0.5;
                     double var15 = var33 - var2.x;
                     double var17 = var34 - var2.y;
                     double var19 = var13 - var2.z;
                     double var21 = Math.sqrt(var15 * var15 + var19 * var19);
                     if (var21 <= 0.42 && var17 < -0.75 && var1.isOnGround()) {
                        D(var0, "planned waypoint is below a grounded player; vertical-only route cannot progress");
                     } else if (var21 <= 0.42 && Math.abs(var17) <= 0.75 && G(var0, ¢)) {
                        Ċ = false;
                        Ë = 0.0F;
                        Ĺ = 0.0F;
                        G("POSITION ready walk=" + ¢.C.toShortString() + " candidate=" + (Ǎ + 1) + "/" + Ą.size());
                        A(AutoBuildController.BuildPhase.AIM);
                        t(var0);
                     } else if (var21 <= 0.42 && Math.abs(var17) <= 0.75 && !G(var0, ¢)) {
                        D(var0, "actual AABB/reach/LOS invalid at planned stand point");
                     } else {
                        double var23 = M(var0, U(var0), var32) ? 1.0 : var17;
                        if (var21 <= 3.0) {
                           A(var1, ¢.D);
                        }

                        if (!A(var0, var33, var13, var21, var23)) {
                           D(var0, "unsafe or non-traversable movement toward standing position");
                        } else {
                           String var25 = A(var0, var2, ¢.C);
                           if (var25 != null) {
                              A(¢, var25);
                              D(var0, var25);
                           } else {
                              boolean var26 = Ɠ <= 1 || var21 + 0.025 < Ú;
                              if (var26) {
                                 Ú = var21;
                                 ǘ = 0;
                                 ű = Ņ;
                              } else {
                                 ǘ++;
                              }

                              boolean var27 = B(var2);
                              if (var1.horizontalCollision && !var26 && !var27) {
                                 ē++;
                              } else if (!var1.horizontalCollision || var26) {
                                 ē = 0;
                              }

                              boolean var28 = Ņ - ß >= 10;
                              boolean var29 = ǘ >= 10;
                              boolean var30 = ē >= 4;
                              if (var28 || var29 || var30) {
                                 String var31 = var30
                                    ? "collision prevented approach"
                                    : (var28 ? "movement produced no displacement" : "route distance failed to improve");
                                 G("POSITION_STALLED target=" + F() + " stand=" + ¢.C.toShortString() + " reason=" + var31);
                                 B("POSITION_STALLED", "target", F(), "stand", ¢.C.toShortString(), "reason", var31, "pathNode", ǀ + "/" + Í.size());
                                 if (recoveredState < 1) {
                                    A(var0, var2, var31, "movement");
                                    return;
                                 }

                                 if (Ǎ + 1 < Ą.size()) {
                                    D(var0, "route to this stand made no progress");
                                    return;
                                 }

                                 A(¢, "position_stalled");
                                 Ą.clear();
                                 ¢ = null;
                                 Ǎ = 0;
                                 if (!º && Y(var0)) {
                                    return;
                                 }

                                 if (A(var0)) {
                                    return;
                                 }

                                 if (l(var0)) {
                                    return;
                                 }

                                 if (A(var0, AutoBuildController.BuildPhase.POSITION)) {
                                    return;
                                 }

                                 B("route blocked and no safe temporary support was reachable");
                              }
                           }
                        }
                     }
                  } else if (!A(var0, var2, "live collision geometry invalidated path segment", "collision")) {
                     D(var0, "live path remained obstructed after bounded replanning");
                  }
               }
            }
         }
      } else if (!l(var0)) {
         B("temporary-support route failed its bounded attempt");
      }
   }

   private static void t(MinecraftClient var0) {
      if (!d() || ¢ == null) {
         D(var0, "aim state lost its candidate");
      } else if (M(var0)) {
         A(AutoBuildController.BuildPhase.NEXT);
      } else {
         Item var1 = H(K);
         if (!B(var0, var1)) {
            Ɛ = AutoBuildController.BuildPhase.AIM;
            B();
            A(AutoBuildController.BuildPhase.MATERIAL);
         } else if (!G(var0, ¢)) {
            D(var0, "actual interaction became invalid while aiming");
         } else {
            C(var0, ¢);
            A(var0, ¢.A || Ǌ);
            if (!A(var0, ¢)) {
               float[] var2 = A(var0.player.getEyePos(), ¢.D);
               float var3 = Math.abs(MathHelper.wrapDegrees(var2[0] - var0.player.getYaw()));
               float var4 = Math.abs(var2[1] - var0.player.getPitch());
               float var5 = (float)Math.sqrt(var3 * var3 + var4 * var4);
               if (Ɠ > 1 && !(var5 + 0.04F < Z)) {
                  if (Ņ - ĳ >= 10) {
                     G("AIM_STALLED target=" + F() + " stand=" + ¢.C.toShortString() + " angularError=" + var5);
                     D(var0, "camera made no angular progress");
                     return;
                  }
               } else {
                  Z = var5;
                  ĳ = Ņ;
               }

               B(var0.player, ¢.D);
            } else if (!¢.A || Ɠ >= 1) {
               Ë = 0.0F;
               Ĺ = 0.0F;
               A(AutoBuildController.BuildPhase.PLACE);
               r(var0);
            }
         }
      }
   }

   private static void r(MinecraftClient var0) {
      if (!d() || ¢ == null) {
         D(var0, "place state lost its candidate");
      } else if (M(var0)) {
         £ = 0;
         A(AutoBuildController.BuildPhase.VERIFY);
      } else {
         Item var1 = H(K);
         if (var1 == null || var1 == Items.AIR || !B(var0, var1)) {
            Ɛ = AutoBuildController.BuildPhase.AIM;
            B();
            A(AutoBuildController.BuildPhase.MATERIAL);
         } else if (!G(var0, ¢)) {
            D(var0, "final actual AABB/support/reach/LOS validation failed");
         } else {
            A(var0, ¢.A || Ǌ);
            if (!A(var0, ¢)) {
               A(AutoBuildController.BuildPhase.AIM);
            } else if (!B(var0, ¢)) {
               ø++;
               String var5 = "vanilla placement context predicts the wrong schematic BlockState";
               if (ø >= 2) {
                  Ż = true;
                  B(var5 + "; bounded live-context failures=" + ø);
               } else {
                  D(var0, var5);
               }
            } else {
               ø = 0;
               Ũ = 0;
               þ = -1000;
               Þ = null;
               Ļ.remove(U.asLong());
               if (K(K) >= 0) {
                  ŀ.add(U.asLong());
               }

               if (!F(var0, ¢)) {
                  D(var0, "final post-placement escape simulation rejected this stand");
               } else if (Ņ - ï >= 1) {
                  BlockHitResult var2 = new BlockHitResult(¢.D, ¢.B, ¢.E, false);
                  ů = "place-attempt";
                  Ʋ = System.nanoTime();
                  G("PLACE_ATTEMPT ms=" + U() + " target=" + U.toShortString());
                  B("PLACE_ATTEMPT", "target", U.toShortString(), "moving", Boolean.toString(Ɣ));

                  try {
                     ActionResult var3 = var0.interactionManager.interactBlock(var0.player, Hand.MAIN_HAND, var2);
                     if (!var3.isAccepted() && B(var1)) {
                        var3 = var0.interactionManager.interactItem(var0.player, Hand.MAIN_HAND);
                     }

                     if (!var3.isAccepted()) {
                        D(var0, "vanilla interaction rejected before a packet-confirmable placement");
                        return;
                     }

                     var0.player.swingHand(Hand.MAIN_HAND);
                  } catch (Throwable var4) {
                     D(var0, "vanilla interactBlock threw " + var4.getClass().getSimpleName());
                     return;
                  }

                  ï = Ņ;
                  £ = 0;
                  G("PLACE sent once target=" + U.toShortString() + " support=" + ¢.E.toShortString() + " face=" + ¢.B + " candidate=" + (Ǎ + 1));
                  B("PLACE_SENT", "target", U.toShortString(), "support", ¢.E.toShortString(), "face", ¢.B.toString());
                  A(AutoBuildController.BuildPhase.VERIFY);
               }
            }
         }
      }
   }

   private static void j(MinecraftClient var0) {
      if (¢ != null && ¢.A) {
         A(var0, true);
      }

      if (!d()) {
         A(AutoBuildController.BuildPhase.TARGET);
      } else {
         BlockState var1 = var0.world.getBlockState(U);
         BlockState var2 = A(K);
         if (E(var0, U, K) || D(var1, var2)) {
            h(var0);
            Ĳ.clear();
            u = null;
            Ũ = 0;
            þ = -1000;
            Þ = null;
            A(AutoBuildController.BuildPhase.CONFIGURE);
            F(var0);
            return;
         }

         if (E(var1, var2)) {
            A("placed component is waiting for derived redstone state");
            return;
         }

         if (ľ == 0L) {
            ľ = System.nanoTime();
            G("MOVEMENT_START ms=" + U() + " target=" + U.toShortString());
         }

         Ç(var0);
         boolean var3 = Ì(var0);
         if (!var3 && Ɠ >= 1) {
            h(var0);
         }

         if (M(var0)) {
            £++;
            if (G(var0, U) && Ɠ < 1) {
               return;
            }

            if (Ɠ >= 1 && £ >= 1) {
               G("VERIFY confirmed exact BlockState at " + U.toShortString());
               A(AutoBuildController.BuildPhase.NEXT);
               C(var0);
            }
         } else {
            £ = 0;
            if (G(var0, U) && Ɠ < 10) {
               return;
            }

            if (Ɠ >= 1 && C(K) && B(var0.world.getBlockState(U))) {
               G("BUBBLE_KELP_STAGED block=" + U.toShortString());
               B("BUBBLE_KELP_STAGED", "block", U.toShortString());
               b();
               M(var0, U);
               ơ = true;
               A("kelp source conversion staged; continuing vertical column");
               return;
            }

            if (Ɠ >= 1 && B(var0, U, K)) {
               A("one fluid placement acknowledged; waiting for vanilla physics");
               return;
            }

            if (Ɠ >= 1 && C(var0, U, K)) {
               G("VERIFY partial glow-lichen state acknowledged; selecting next required face");
               Ą.clear();
               ¢ = null;
               Ǎ = 0;
               A(AutoBuildController.BuildPhase.POSITION);
               return;
            }

            if (Ɠ >= 1 && D(var0, U, K)) {
               Ô(var0);
               b();
               F(U);
               A("first chest half acknowledged; placing paired half next");
               return;
            }

            if (Ɠ >= 10) {
               D(var0, "server did not confirm placement within the bounded rejection window");
            }
         }
      }
   }

   private static void F(MinecraftClient var0) {
      if (d() && var0 != null && var0.player != null) {
         BlockState var1 = var0.world.getBlockState(U);
         BlockState var2 = A(K);
         int var3 = K(K);
         if (var3 >= 0 && C(var1, var2)) {
            if (A(var0, U, var3)) {
               G("CRAFTER_CONFIG_CONFIRMED target=" + U.toShortString() + " mask=" + var3);
               A(AutoBuildController.BuildPhase.NEXT);
               C(var0);
            } else {
               A(var0, var3);
            }
         } else if (C(var1, var2)) {
            G("CONFIGURE_CONFIRMED target=" + U.toShortString() + " interactions=" + Ũ);
            B("CONFIGURE_CONFIRMED", "target", U.toShortString(), "interactions", Integer.toString(Ũ));
            A(AutoBuildController.BuildPhase.NEXT);
            C(var0);
         } else if (E(var1, var2)) {
            A("configuration complete; waiting for derived redstone state");
         } else if (!D(var1, var2)) {
            N();
            A(AutoBuildController.BuildPhase.BREAK_WRONG);
         } else {
            Vec3d var4 = Vec3d.ofCenter(U);
            if (B(var0, var4)) {
               h(var0);
               A(var0.player, var4);
               BlockHitResult var5 = Á(var0);
               if (var5 != null && U.equals(var5.getBlockPos())) {
                  if (Ņ - þ >= 2) {
                     if (Ũ >= 32) {
                        B("state configuration exhausted bounded interactions");
                     } else {
                        try {
                           ActionResult var6 = var0.interactionManager.interactBlock(var0.player, Hand.MAIN_HAND, var5);
                           Ũ++;
                           þ = Ņ;
                           ů = "configure-state";
                           G("CONFIGURE_INTERACT target=" + U.toShortString() + " attempt=" + Ũ);
                           B("CONFIGURE_INTERACT", "target", U.toShortString(), "attempt", Integer.toString(Ũ));
                           if (var6.isAccepted()) {
                              var0.player.swingHand(Hand.MAIN_HAND);
                           }
                        } catch (Throwable var7) {
                           B("state configuration threw " + var7.getClass().getSimpleName());
                        }
                     }
                  }
               }
            }
         }
      } else {
         A(AutoBuildController.BuildPhase.TARGET);
      }
   }

   private static void A(MinecraftClient var0, int var1) {
      if (!(var0.player.currentScreenHandler instanceof CrafterScreenHandler var2)) {
         Vec3d var10 = Vec3d.ofCenter(U);
         if (B(var0, var10)) {
            h(var0);
            A(var0.player, var10);
            BlockHitResult var12 = Á(var0);
            if (var12 != null && U.equals(var12.getBlockPos()) && Ņ - þ >= 2) {
               try {
                  ActionResult var14 = var0.interactionManager.interactBlock(var0.player, Hand.MAIN_HAND, var12);
                  Ũ++;
                  þ = Ņ;
                  ů = "open-crafter-config";
                  G("CRAFTER_CONFIG_OPEN target=" + U.toShortString() + " desiredMask=" + var1);
                  if (var14.isAccepted()) {
                     var0.player.swingHand(Hand.MAIN_HAND);
                  }
               } catch (Throwable var9) {
                  B("opening crafter configuration threw " + var9.getClass().getSimpleName());
               }
            }
         }
      } else {
         h(var0);
         int var3 = -1;

         for (int var4 = 0; var4 < 9; var4++) {
            boolean var5 = (var1 & 1 << var4) != 0;
            if (var2.isSlotDisabled(var4) != var5) {
               var3 = var4;
               break;
            }
         }

         if (var3 < 0) {
            if (Ņ - þ >= 2) {
               Ļ.put(U.asLong(), var1);
               ŀ.remove(U.asLong());
               G("CRAFTER_CONFIG_VERIFIED target=" + U.toShortString() + " disabledMask=" + var1);
               B("CRAFTER_CONFIG_VERIFIED", "target", U.toShortString(), "disabledMask", Integer.toString(var1));

               try {
                  var0.player.closeHandledScreen();
               } catch (Throwable var7) {
                  var0.setScreen(null);
               }

               b();
               M(var0, U);
               A(AutoBuildController.BuildPhase.NEXT);
               C(var0);
            }
         } else if (Ņ - þ >= 2) {
            if (Ũ >= 32) {
               B("crafter exact disabled-slot configuration was rejected");
            } else {
               boolean var11 = (var1 & 1 << var3) != 0;
               boolean var13 = !var11;

               try {
                  var2.setSlotEnabled(var3, var13);
                  var0.interactionManager.slotChangedState(var2.syncId, var3, var13);
                  Ũ++;
                  þ = Ņ;
                  ů = "configure-crafter-slot";
                  G("CRAFTER_SLOT_SET target=" + U.toShortString() + " slot=" + var3 + " disabled=" + var11);
                  B("CRAFTER_SLOT_SET", "target", U.toShortString(), "slot", Integer.toString(var3), "disabled", Boolean.toString(var11));
               } catch (Throwable var8) {
                  B("crafter slot configuration threw " + var8.getClass().getSimpleName());
               }
            }
         }
      }
   }

   private static boolean B(MinecraftClient var0, Vec3d var1) {
      A(var0, false);
      Vec3d var2 = var0.player.getEyePos();
      if (var2.distanceTo(var1) <= 4.5 && A(var0, var2, var1, U)) {
         return true;
      }

      if (Þ == null || !E(var0, Þ)) {
         Þ = Ú(var0);
         Í.clear();
         ǀ = 0;
      }

      if (Þ == null) {
         B("state configuration has no reachable interaction pose");
         return false;
      }

      Vec3d var3 = var0.player.getEntityPos();
      if (Í.isEmpty() && !K(var0, U(var0), Þ)) {
         B("state configuration interaction pose has no route");
         return false;
      }

      BlockPos var4 = ǀ < Í.size() ? Í.get(ǀ) : Þ;
      double var5 = var4.getX() + 0.5;
      double var7 = var4.getZ() + 0.5;
      double var9 = var5 - var3.x;
      double var11 = var7 - var3.z;
      double var13 = Math.sqrt(var9 * var9 + var11 * var11);
      if (var13 <= 0.48 && Math.abs(var4.getY() - var3.y) <= 0.75 && ǀ < Í.size()) {
         ǀ++;
         return false;
      }

      if (!A(var0, var5, var7, var13, var4.getY() - var3.y)) {
         B("state configuration route became unsafe");
      }

      return false;
   }

   private static BlockPos Ú(MinecraftClient var0) {
      Vec3d var1 = var0.player.getEntityPos();
      BlockPos var2 = null;
      double var3 = Double.MAX_VALUE;

      for (BlockPos var5 : A(U, U)) {
         if (E(var0, var5) && A(var0, A(var5), U)) {
            Vec3d var7 = A(var0.player, var5, false);
            Vec3d var8 = Vec3d.ofCenter(U);
            if (!(var7.distanceTo(var8) > 4.5) && A(var0, var7, var8, U)) {
               double var9 = var1.distanceTo(Vec3d.ofCenter(var5));
               if (Ć != null && var5.equals(Ć)) {
                  var9 -= 20.0;
               }

               if (var9 < var3) {
                  var3 = var9;
                  var2 = var5;
               }
            }
         }
      }

      return var2;
   }

   private static void C(MinecraftClient var0) {
      if (!d()) {
         A(AutoBuildController.BuildPhase.TARGET);
      } else if (!M(var0)) {
         D(var0, "world state reverted before NEXT");
      } else {
         long var1 = U.asLong();
         ċ.remove(var1);
         Ħ.remove(var1);
         ƌ.remove(var1);
         ć.remove(var1);
         Ǭ.remove(var1);
         Ġ.remove(var1);
         ð.clear();
         ģ = 0;
         if (var0.player.getEntityPos().y >= H() - 0.25) {
            Ų = false;
         }

         ơ = true;
         Ō = null;
         b();
         M(var0, U);
         ƈ = Math.max(0, ã - Ð.size());
         E = Ɓ;
         Ɓ = U;
         ń = H(K);
         Ć = U(var0);
         if (i && Ɖ != null) {
            Ɖ.D++;
         }

         boolean var3 = i && Ɖ != null && !Ɖ.A.isEmpty();
         if (!var3) {
            Ñ(var0);
            D(var0);
         }

         g++;
         Ŵ = Ņ;
         long var4 = System.nanoTime();
         if (ĥ > 0L) {
            ǒ.add(var4 - ĥ);
         }

         ĥ = var4;
         ů = "place-confirmed";
         G("PLACE_CONFIRMED ms=" + U() + " target=" + U.toShortString() + " placed=" + ƈ + "/" + ã);
         B("PLACE_CONFIRMED", "target", U.toShortString(), "placed", Integer.toString(ƈ), "total", Integer.toString(ã));
         G(
            "PLACEMENT_LIFECYCLE target="
               + U.toShortString()
               + " targetSelectionMs="
               + A(ô - ŕ)
               + " pathMs="
               + A(¥ == 0L ? 0L : ¥ - Ľ)
               + " movementMs="
               + A(ľ != 0L && Ă != 0L ? Ă - ľ : 0L)
               + " rotationMs="
               + A(ƭ != 0L && ķ != 0L ? ķ - ƭ : 0L)
               + " verificationMs="
               + A(Ʋ == 0L ? 0L : var4 - Ʋ)
         );
         F(U);
         if (ƈ % 10 == 0 || ƈ == ã) {
            MaterialTotals.A("Placed and world-verified " + ƈ + "/" + ã);
         }

         C();
         Í(var0);
         if (Ã == AutoBuildController.BuildPhase.NEXT) {
            A(AutoBuildController.BuildPhase.TARGET);
            a(var0);
         }
      }
   }

   private static void R(MinecraftClient var0) {
      º(var0);
      if (ǭ.isEmpty()) {
         C();
         boolean var1 = ł;
         ł = false;
         A(var1 ? AutoBuildController.BuildPhase.FINAL_VERIFY : AutoBuildController.BuildPhase.TARGET);
      } else {
         BlockPos var4 = ǭ.iterator().next();
         if (K(var0, var4)) {
            ǭ.remove(var4);
            var0.interactionManager.cancelBlockBreaking();
            A(AutoBuildController.BuildPhase.CLEANUP);
         } else {
            Vec3d var2 = var0.player.getEyePos();
            Vec3d var3 = Vec3d.ofCenter(var4);
            if (var2.distanceTo(var3) > 4.5) {
               G("CLEANUP deferred unreachable scaffold at " + var4.toShortString());
               ł = false;
               A(AutoBuildController.BuildPhase.FINAL_VERIFY);
            } else {
               B(var0.player, var3);
               if (Ɠ == 1) {
                  var0.interactionManager.attackBlock(var4, Direction.UP);
               } else {
                  var0.interactionManager.updateBlockBreakingProgress(var4, Direction.UP);
               }

               var0.options.attackKey.setPressed(true);
               var0.player.swingHand(Hand.MAIN_HAND);
            }
         }
      }
   }

   private static void V(MinecraftClient var0) {
      º(var0);
      if (J(U)) {
         G("MAPART protected ignored foundation at " + U.toShortString());
         N();
         C();
         v(var0);
         A(AutoBuildController.BuildPhase.TARGET);
      } else {
         if (U != null && K != null) {
            BlockState var1 = A(K);
            BlockState var2 = var0.world.getBlockState(U);
            if (C(var2, var1) && !ª) {
               if (!G(var0, U) || Ɠ >= 10) {
                  var0.interactionManager.cancelBlockBreaking();
                  boolean var21 = Œ;
                  BlockPos var24 = U;
                  N();
                  if (var21) {
                     ǭ.remove(var24);
                     Ǳ.remove(var24.asLong());
                     b();
                     C();
                     Ƣ = 0;
                     A(AutoBuildController.BuildPhase.FINAL_VERIFY);
                  } else {
                     A(AutoBuildController.BuildPhase.NEXT);
                  }
               }
            } else if (var2 != null && !var2.isAir() && !var2.isReplaceable()) {
               Vec3d var19 = var0.player.getEyePos();
               Vec3d var23 = Vec3d.ofCenter(U);
               if (ǅ == null && (var19.distanceTo(var23) > 4.5 || !A(var0, var19, var23, U)) && !¤(var0)) {
                  A(var0, "no vanilla walking route/raycast for wrong block repair");
               } else {
                  if (ǅ != null) {
                     Vec3d var25 = var0.player.getEntityPos();

                     while (true) {
                        if (ǀ < Í.size()) {
                           BlockPos var27 = Í.get(ǀ);
                           double var7 = var27.getX() + 0.5 - var25.x;
                           double var9 = var27.getZ() + 0.5 - var25.z;
                           if (!(Math.sqrt(var7 * var7 + var9 * var9) > 0.48) && !(Math.abs(var27.getY() - var25.y) > 0.75)) {
                              ǀ++;
                              ė = Double.MAX_VALUE;
                              À = 0;
                              continue;
                           }
                        }

                        BlockPos var28 = ǀ < Í.size() ? Í.get(ǀ) : ǅ;
                        double var29 = var28.getX() + 0.5 - var25.x;
                        double var30 = var28.getZ() + 0.5 - var25.z;
                        double var11 = Math.sqrt(var29 * var29 + var30 * var30);
                        double var13 = var28.getY() - var25.y;
                        if (var11 > 0.42 || Math.abs(var13) > 0.75) {
                           double var15 = M(var0, U(var0), var28) ? 1.0 : var13;
                           boolean var17 = A(var0, var28.getX() + 0.5, var28.getZ() + 0.5, var11, var15);
                           if (!var17) {
                              A(var0, "unsafe or non-traversable route to wrong-block repair stand");
                              return;
                           }

                           if (var17) {
                              if (var11 + 0.03 < ė) {
                                 ė = var11;
                                 À = 0;
                              } else {
                                 À++;
                              }

                              B(var25);
                           }

                           if (À >= 12 || Ņ - ß >= 12) {
                              A(var0, "movement stalled during wrong-block repair");
                           }

                           return;
                        }

                        ǅ = null;
                        Í.clear();
                        ǀ = 0;
                        break;
                     }
                  }

                  var19 = var0.player.getEyePos();
                  if (!(var19.distanceTo(var23) > 4.5) && A(var0, var19, var23, U)) {
                     B(var0.player, var23);
                     BlockHitResult var26 = Á(var0);
                     if (var26 != null && U.equals(var26.getBlockPos()) && B(var0, var2)) {
                        if (!ğ) {
                           if (!var0.interactionManager.attackBlock(U, var26.getSide())) {
                              return;
                           }

                           ğ = true;
                           G("REPAIR breaking wrong block at " + U.toShortString());
                        } else {
                           var0.interactionManager.updateBlockBreakingProgress(U, var26.getSide());
                        }

                        var0.options.attackKey.setPressed(true);
                        var0.player.swingHand(Hand.MAIN_HAND);
                     }
                  } else {
                     A(var0, "repair ray became blocked at the selected stand");
                  }
               }
            } else if (!G(var0, U) || Ɠ >= 10) {
               var0.interactionManager.cancelBlockBreaking();
               if (ª) {
                  if (U != null) {
                     Ɵ.add(U.asLong());
                     ƌ.remove(U.asLong());
                     Ħ.remove(U.asLong());
                  }

                  if (!Ǔ.isEmpty()) {
                     BlockPos var3 = Ǔ.remove(0);
                     int var4 = var3.getX() - Ǘ.getX();
                     int var5 = var3.getY() - Ǘ.getY();
                     int var6 = var3.getZ() - Ǘ.getZ();
                     N();
                     B();
                     K = new int[]{var4, var5, var6};
                     U = var3;
                     Ü = 0;
                     G("ESCAPE BREAK continuing opening at " + var3.toShortString());
                     A(AutoBuildController.BuildPhase.BREAK_WRONG);
                  } else {
                     ª = false;
                     recoveredHelper();
                     N();
                     Ą.clear();
                     ¢ = null;
                     Ǎ = 0;
                     º = false;
                     ģ = 0;
                     ð.clear();
                     if (Y(var0)) {
                        G("ESCAPE BREAK opening confirmed; leaving before restoration");
                        A(AutoBuildController.BuildPhase.POSITION);
                     } else {
                        G("ESCAPE BREAK opened wall; no jump landing yet, requeueing repair");
                        C();
                        v(var0);
                        A(AutoBuildController.BuildPhase.TARGET);
                     }
                  }
               } else {
                  boolean var18 = Œ;
                  BlockPos var22 = U;
                  N();
                  if (var18) {
                     ǭ.remove(var22);
                     Ǳ.remove(var22.asLong());
                     b();
                     C();
                     Ƣ = 0;
                     A(AutoBuildController.BuildPhase.FINAL_VERIFY);
                  } else {
                     Ą.clear();
                     ¢ = null;
                     Ǎ = 0;
                     Ɛ = AutoBuildController.BuildPhase.POSITION;
                     B();
                     A(AutoBuildController.BuildPhase.MATERIAL);
                  }
               }
            }
         } else {
            N();
            A(Œ ? AutoBuildController.BuildPhase.FINAL_VERIFY : AutoBuildController.BuildPhase.TARGET);
         }
      }
   }

   private static void Z(MinecraftClient var0) {
      º(var0);
      AutoBuildController.State var1 = Q(var0);
      if (!var1.B()) {
         Ƣ = 0;
         m(var0);
      } else if (B(var0) && Ǯ < 4) {
         Ƣ = 0;
      } else {
         Ƣ++;
         if (Ɠ >= 60 && Ƣ >= 60) {
            m(var0);
         }
      }
   }

   private static void b() {
      É = Ņ;
      ǩ = 0;
      ļ++;
      ƃ.clear();
      ƪ.clear();
      L.clear();
      Ǡ.entrySet().removeIf(var0 -> var0.getValue() < ļ);
      ó.keySet().retainAll(Ǡ.keySet());
      ƽ.clear();
      Ǻ.clear();
      Ƅ++;
      S = Long.MIN_VALUE;
      ǿ = -1;
      if (ā.size() > 4096) {
         ā.clear();
      }

      Ǯ = 0;
      S();
   }

   private static boolean s(MinecraftClient var0) {
      if (var0 != null && var0.player != null && (Ã == AutoBuildController.BuildPhase.POSITION || Ã == AutoBuildController.BuildPhase.LAYER_ACCESS)) {
         boolean var1 = var0.options.forwardKey.isPressed()
            || var0.options.backKey.isPressed()
            || var0.options.leftKey.isPressed()
            || var0.options.rightKey.isPressed();
         if (!var1) {
            return false;
         }

         Vec3d var2 = var0.player.getEntityPos();
         long var3;
         double var5;
         if (Ã == AutoBuildController.BuildPhase.LAYER_ACCESS) {
            var3 = ǆ ^ (ı == null ? 0L : Long.rotateLeft(ı.asLong(), 13));
            var5 = ı == null ? Double.MAX_VALUE : A(var2);
         } else {
            long var7 = U == null ? 0L : U.asLong();
            long var9 = ¢ == null ? 0L : ¢.C.asLong();
            var3 = var7 ^ Long.rotateLeft(var9, 23);
            var5 = ¢ == null ? Double.MAX_VALUE : var2.distanceTo(Vec3d.ofCenter(¢.C));
         }

         ƽ.addLast(new AutoBuildController.State4(Ņ, var2.x, var2.z, var3, var5));

         while (ƽ.size() > 16) {
            ƽ.removeFirst();
         }

         if (ƽ.size() >= 12 && Ņ - ǐ >= 16) {
            ArrayList var24 = new ArrayList<>(ƽ);
            AutoBuildController.State4 var8 = (AutoBuildController.State4)var24.get(0);
            AutoBuildController.State4 var25 = (AutoBuildController.State4)var24.get(var24.size() - 1);
            double var10 = 0.0;
            int var12 = 0;
            double var13 = 0.0;
            double var15 = 0.0;

            for (int var17 = 1; var17 < var24.size(); var17++) {
               AutoBuildController.State4 var18 = (AutoBuildController.State4)var24.get(var17 - 1);
               AutoBuildController.State4 var19 = (AutoBuildController.State4)var24.get(var17);
               if (var19.B != var8.B) {
                  return false;
               }

               double var20 = var19.A - var18.A;
               double var22 = var19.E - var18.E;
               var10 += Math.sqrt(var20 * var20 + var22 * var22);
               if (var17 > 1 && var20 * var13 + var22 * var15 < -0.0015) {
                  var12++;
               }

               if (var20 * var20 + var22 * var22 > 4.0E-4) {
                  var13 = var20;
                  var15 = var22;
               }
            }

            double var26 = Math.hypot(var25.A - var8.A, var25.E - var8.E);
            double var27 = var8.D != Double.MAX_VALUE && var25.D != Double.MAX_VALUE ? var8.D - var25.D : 0.0;
            if (!(var10 < 1.2) && !(var26 > 0.45) && !(var27 > 0.25) && var12 >= 2) {
               ǐ = Ņ;
               ƽ.clear();
               G(
                  "OSCILLATION_DETECTED target="
                     + F()
                     + " netDisplacement="
                     + String.format(Locale.ROOT, "%.3f", var26)
                     + " travelled="
                     + String.format(Locale.ROOT, "%.3f", var10)
                     + " reversals="
                     + var12
               );
               B(
                  "OSCILLATION_DETECTED",
                  "target",
                  F(),
                  "netDisplacement",
                  Double.toString(var26),
                  "travelled",
                  Double.toString(var10),
                  "reversals",
                  Integer.toString(var12)
               );
               h(var0);
               if (Ã == AutoBuildController.BuildPhase.LAYER_ACCESS) {
                  A(ı, "oscillation");
                  ı = null;
                  Í.clear();
                  ǀ = 0;
                  d = Double.MAX_VALUE;
                  ƀ = Double.MAX_VALUE;
                  A(AutoBuildController.BuildPhase.LAYER_ACCESS);
                  return true;
               } else if (¢ != null) {
                  D(var0, "oscillation detected in route execution");
                  return true;
               } else {
                  F("oscillation without an executable candidate");
                  v(var0);
                  A(AutoBuildController.BuildPhase.TARGET);
                  return true;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         ƽ.clear();
         return false;
      }
   }

   private static void B(long var0) {
      if (var0 != S || ǿ != Ƅ) {
         S = var0;
         ǿ = Ƅ;
         ű = Ņ;
         ů = "recovery-objective";
      }
   }

   private static long O() {
      long var0 = U == null ? 0L : U.asLong();
      long var2 = Ɯ == null ? 0L : Ɯ.asLong();
      long var4 = õ == null ? 0L : õ.asLong();
      return var0 ^ Long.rotateLeft(var2, 19) ^ Long.rotateLeft(var4, 41);
   }

   private static void Ê(MinecraftClient var0) {
      if (var0 != null && var0.player != null && Ƭ != null) {
         float[] var1 = A(var0.player.getEyePos(), Ƭ);
         float var2 = Math.abs(MathHelper.wrapDegrees(var1[0] - var0.player.getYaw()));
         float var3 = Math.abs(var1[1] - var0.player.getPitch());
         float var4 = (float)Math.sqrt(var2 * var2 + var3 * var3);
         if (var4 + 0.04F < ƒ) {
            ƒ = var4;
            ű = Ņ;
            ů = "scaffold-aim-progress";
         }
      }
   }

   private static boolean f(MinecraftClient var0) {
      int var1 = AutoBuildClient.D == null ? 20 : Math.max(16, Math.min(20, AutoBuildClient.D.X));
      int var2 = É;
      if (Ņ - var2 >= var1
         && Ņ - I >= 10
         && Ã != AutoBuildController.BuildPhase.RESTOCK
         && Ã != AutoBuildController.BuildPhase.WATER_PLACE
         && Ã != AutoBuildController.BuildPhase.WATER_SWIM
         && Ã != AutoBuildController.BuildPhase.WATER_PICKUP
         && Ã != AutoBuildController.BuildPhase.CLEANUP
         && Ã != AutoBuildController.BuildPhase.FINAL_VERIFY
         && Ã != AutoBuildController.BuildPhase.BREAK_WRONG
         && Ã != AutoBuildController.BuildPhase.CONFIGURE) {
         if (d()) {
            int var3 = Ǻ.getOrDefault(U.asLong(), p);
            if (Ņ - var3 <= 10) {
               return false;
            }
         }

         boolean var15 = ¢ != null && Y == Ƅ && (ǀ < Í.size() || Ɣ);
         boolean var4 = Ɯ != null || Ã == AutoBuildController.BuildPhase.LAYER_ACCESS && (ı != null || ƚ > 0);
         boolean var5 = var15
            || var4
            || Ã == AutoBuildController.BuildPhase.POSITION && d()
            || Ã == AutoBuildController.BuildPhase.LAYER_ACCESS && (d() || ı != null);
         boolean var6 = var5 && Ņ - ű <= 10;
         boolean var7 = Ã == AutoBuildController.BuildPhase.AIM && ¢ != null && Ņ - ĳ <= 10;
         boolean var8 = Ã == AutoBuildController.BuildPhase.PLACE && Ɠ <= 3 || Ã == AutoBuildController.BuildPhase.VERIFY && Ɠ <= 10;
         if (!var6 && !var7 && !var8) {
            int var9 = Ŵ <= 0 ? Ņ : Ņ - Ŵ;
            I = Ņ;
            ǩ = Math.min(5, ǩ + 1);
            Ʒ++;
            Vec3d var10 = var0.player.getEntityPos();
            double var11 = ¢ == null ? -1.0 : var10.distanceTo(Vec3d.ofCenter(¢.C));
            float var13 = ¢ == null ? 0.0F : MathHelper.wrapDegrees(A(var0.player.getEyePos(), ¢.D)[0] - var0.player.getYaw());
            G(
               "STALL DETECTED state="
                  + Ã
                  + " target="
                  + F()
                  + " timeSinceProgress="
                  + (Ņ - var2)
                  + " lastPlacementAgo="
                  + var9
                  + " player="
                  + var10
                  + " interactionDistance="
                  + var11
                  + " path="
                  + ǀ
                  + "/"
                  + Í.size()
                  + " pathAge="
                  + (Š < 0 ? -1 : Ņ - Š)
                  + " yawError="
                  + var13
                  + " lastMovementAgo="
                  + (Ņ - Ĩ)
                  + " lastNavigationProgressAgo="
                  + (Ņ - ű)
                  + " lastAimProgressAgo="
                  + (Ņ - ĳ)
                  + " lastTargetChangeAgo="
                  + (Ņ - p)
                  + " lastAction="
                  + ů
                  + " reason=no verified world progress recoveryLevel="
                  + ǩ
            );
            B(
               "STALL_RECOVERY",
               "subsystem",
               "build_watchdog",
               "reason",
               "no_verified_world_progress",
               "elapsedTicks",
               Integer.toString(Ņ - var2),
               "target",
               F(),
               "level",
               Integer.toString(ǩ)
            );
            if (Ã == AutoBuildController.BuildPhase.LAYER_ACCESS) {
               B(var0, "progress_watchdog_no_objective_reduction");
               return true;
            }

            if (ǩ == 1 && ¢ != null) {
               G("POSITION_STALLED target=" + F() + " stand=" + ¢.C.toShortString() + " recovery=local_route_repair");
               B("POSITION_STALLED", "target", F(), "stand", ¢.C.toShortString(), "reason", "local_route_repair");
               Í.clear();
               ǀ = 0;
               Ŏ = Long.MIN_VALUE;
               Y = -1;
               Ċ = true;
               C(var10);
               A(AutoBuildController.BuildPhase.POSITION);
               return true;
            }

            if (¢ != null && Ǎ + 1 < Ą.size()) {
               D(var0, "progress watchdog switched failed standing position");
               return true;
            }

            if (d()) {
               Ż = true;
               B("progress watchdog deferred one stalled target");
               return true;
            }

            if (!ƶ.isEmpty()) {
               F("progress watchdog exhausted local cluster");
               v(var0);
               A(AutoBuildController.BuildPhase.TARGET);
               return true;
            }

            S();
            AutoBuildController.State var14 = ¥(var0);
            G("STALL RESCAN missing=" + var14.C + " wrongBlock=" + var14.E + " wrongState=" + var14.B + " earliestLayer=" + var14.F);
            if (Ð.isEmpty()) {
               Ƣ = 0;
               A(AutoBuildController.BuildPhase.FINAL_VERIFY);
               return true;
            }

            if (var14.F != Integer.MAX_VALUE) {
               Ǣ = var14.F;
               MapArtOptions.A(Ǣ);
            }

            Ż = true;
            ƌ.clear();
            Ħ.clear();
            â.clear();
            I("global_watchdog_rescan");
            v(var0);
            A(AutoBuildController.BuildPhase.TARGET);
            ǩ = 0;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void £(MinecraftClient var0) {
      G("STATE TIMEOUT after " + Ɠ + " ticks");
      switch (J()[Ã.ordinal()]) {
         case 1:
            C();
            v(var0);
            A(AutoBuildController.BuildPhase.TARGET);
            break;
         case 2:
            Item var1 = K == null ? null : H(K);
            if (var1 != null) {
               į.add(var1);
            }

            B("MATERIAL timeout");
            break;
         case 3:
            C("TIMEOUT");
            break;
         case 4:
            B("POSITION timeout; route will be reconsidered later");
            break;
         case 5:
            if (¢ != null && Ņ - ĳ <= 10) {
               G("AIM continuing responsive large turn; error=" + Z);
               Ɠ = 0;
            } else {
               D(var0, "AIM timeout without angular progress");
            }
            break;
         case 6:
            D(var0, "PLACE timeout");
            break;
         case 7:
            if (M(var0)) {
               A(AutoBuildController.BuildPhase.NEXT);
            } else if (B(var0, U, K)) {
               B("VERIFY timeout while waiting for vanilla fluid/bubble physics");
            } else {
               D(var0, "VERIFY timeout without exact server-visible BlockState");
            }
            break;
         case 8:
            B("CONFIGURE timeout without exact server-visible state");
            break;
         case 9:
            C();
            A(AutoBuildController.BuildPhase.TARGET);
            break;
         case 10:
            A(var0, "wrong-block repair timeout");
            break;
         case 11:
            G("WATER PLACE timeout; abandoning unused escape plan");
            I();
            B("water escape could not place a verified source");
            break;
         case 12:
            º(var0);
            B();
            A(AutoBuildController.BuildPhase.WATER_PICKUP);
            break;
         case 13:
            if (á != null && D(var0.world.getBlockState(á))) {
               G("WATER PICKUP timeout; source still exists, re-entering climb column");
               n = false;
               Ƹ = 0;
               ă = 0;
               h = Ņ;
               B();
               A(AutoBuildController.BuildPhase.WATER_SWIM);
            } else {
               e(var0);
            }
            break;
         case 14:
            if (Ĭ && A(var0, AutoBuildController.BuildPhase.LAYER_ACCESS, true)) {
               return;
            }

            B(var0, "state_timeout_without_progress");
            break;
         case 15:
            G("CLEANUP timeout; retaining temporary supports and resuming verification");
            ł = false;
            A(AutoBuildController.BuildPhase.FINAL_VERIFY);
            break;
         case 16:
            AutoBuildController.State var2 = ¥(var0);
            if (!var2.B()) {
               m(var0);
            } else if (++Ǯ <= 4) {
               G("FINAL VERIFY exact but quiet barrier incomplete; restarting bounded barrier " + Ǯ + "/4");
               Ƣ = 0;
               A(AutoBuildController.BuildPhase.FINAL_VERIFY);
            } else {
               G("FINAL VERIFY exact across " + Ǯ + " barriers; accepting completion");
               A(var0, var2);
            }
      }
   }

   private static void A(AutoBuildController.BuildPhase var0) {
      if (var0 == AutoBuildController.BuildPhase.LAYER_ACCESS
         && D()
         && Ã != AutoBuildController.BuildPhase.WATER_PLACE
         && Ã != AutoBuildController.BuildPhase.WATER_SWIM
         && Ã != AutoBuildController.BuildPhase.WATER_PICKUP) {
         G("LAYER_ACCESS_SUPPRESSED reason=planner_owns_fall_recovery worldRevision=" + ļ);
         B("LAYER_ACCESS_SUPPRESSED", "reason", "planner_owns_fall_recovery", "worldRevision", Integer.toString(ļ));
         var0 = AutoBuildController.BuildPhase.TARGET;
      }

      long var1 = System.nanoTime();
      if (Ã != var0) {
         long var3 = ì == 0L ? 0L : var1 - ì;
         long var5 = var3 / 1000000L;
         switch (J()[Ã.ordinal()]) {
            case 1:
               Ė += var3;
               break;
            case 2:
            case 3:
               İ += var3;
               break;
            case 4:
            case 14:
               Ù += var3;
               break;
            case 5:
               Ƽ += var3;
            case 6:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            default:
               break;
            case 7:
            case 8:
               ĵ += var3;
         }

         G("STATE " + Ã + " -> " + var0 + " previousMs=" + var5);
         B("STATE_CHANGE", "from", Ã.name(), "to", var0.name(), "elapsedMs", Long.toString(var5), "target", F());
         if (var0 == AutoBuildController.BuildPhase.AIM) {
            Ă = var1;
            ƭ = var1;
            ĳ = Ņ;
            Z = Float.MAX_VALUE;
            G("IN_RANGE ms=" + U() + " target=" + F() + " movementMs=" + A(ľ == 0L ? 0L : var1 - ľ));
            G("AIM_BEGIN ms=" + U() + " target=" + F());
         } else if (var0 == AutoBuildController.BuildPhase.PLACE) {
            ķ = var1;
            G("AIM_READY ms=" + U() + " target=" + F() + " rotationMs=" + A(ƭ == 0L ? 0L : var1 - ƭ));
         } else if (var0 == AutoBuildController.BuildPhase.TARGET) {
            ŕ = var1;
            G("NEXT_TARGET ms=" + U());
         }
      }

      Ã = var0;
      Ɠ = 0;
      ì = var1;
      ů = "state-" + var0.name().toLowerCase();
   }

   private static long U() {
      return í == 0L ? 0L : (System.nanoTime() - í) / 1000000L;
   }

   private static long A(long var0) {
      return Math.max(0L, var0) / 1000000L;
   }

   private static String F() {
      return U == null ? "none" : U.toShortString();
   }

   private static void A(int var0, String var1) {
      if (Ƨ != null && var0 >= 0 && var0 < Ƨ.Q && ĉ != var0) {
         int var2 = ĉ;
         ĉ = var0;
         MapArtOptions.A(var0);
         G("VISIBLE_LAYER old=" + var2 + " new=" + var0 + " reason=" + var1);
         B("VISIBLE_LAYER", "old", Integer.toString(var2), "new", Integer.toString(var0), "reason", var1);
      }
   }

   private static boolean d() {
      return K != null && U != null;
   }

   private static boolean D() {
      return Ĭ && Ǽ == ļ;
   }

   private static void C() {
      K = null;
      U = null;
      ¢ = null;
      Ą.clear();
      Ǎ = 0;
      ø = 0;
      Ũ = 0;
      þ = -1000;
      Þ = null;
      Ċ = false;
      Ú = Double.MAX_VALUE;
      ǘ = 0;
      ē = 0;
      recoveredState = 0;
      B((Vec3d)null, (BlockPos)null);
      Z = Float.MAX_VALUE;
      Ű = Float.MAX_VALUE;
      ą = 0;
      Í.clear();
      ǀ = 0;
      Ŏ = Long.MIN_VALUE;
      đ = Long.MIN_VALUE;
      Y = -1;
      Š = -1;
      if (Ɖ == null || Ɖ.A.isEmpty()) {
         Ɣ = false;
      }

      R = null;
      µ = null;
      l = Integer.MIN_VALUE;
      k = Integer.MIN_VALUE;
      if (Ɖ == null || Ɖ.A.isEmpty()) {
         Ñ = null;
         Ǖ = 0.0F;
      }

      i = false;
      Z();
      £ = 0;
      Ü = 0;
      ƫ = 0;
      ũ = 0;
      ƚ = 0;
      º = false;
      ģ = 0;
      ð.clear();
      t = 0;
      ª = false;
      Ǔ.clear();
      ŏ = Double.MAX_VALUE;
      ä = 0;
      Ë = 0.0F;
      Ĺ = 0.0F;
      Œ = false;
      N();
      B();
   }

   private static void recoveredHelper() {
      if (!Ɵ.isEmpty() && Ǘ != null && Ƨ != null) {
         int var0 = Integer.MAX_VALUE;

         for (Long var1 : Ɵ) {
            BlockPos var3 = BlockPos.fromLong(var1);
            int var4 = var3.getY() - Ǘ.getY();
            if (var4 >= 0 && var4 < Ƨ.Q) {
               var0 = Math.min(var0, var4);
            }

            ƌ.remove(var1);
            Ħ.remove(var1);
         }

         Ɵ.clear();
         if (var0 != Integer.MAX_VALUE) {
            G("ESCAPE BREAK opening queued for rebuild from layer " + var0);
         }
      }
   }

   private static void N() {
      ǅ = null;
      ğ = false;
      ė = Double.MAX_VALUE;
      À = 0;
      Í.clear();
      ǀ = 0;
      Ŏ = Long.MIN_VALUE;
   }

   private static void A(MinecraftClient var0, String var1) {
      try {
         var0.interactionManager.cancelBlockBreaking();
      } catch (Throwable var3) {
      }

      boolean var2 = Œ;
      N();
      if (var2) {
         G("REPAIR deferred extra at " + U.toShortString() + ": " + var1);
         C();
         Ƣ = 0;
         A(AutoBuildController.BuildPhase.FINAL_VERIFY);
      } else {
         B(var1);
      }
   }

   private static void B() {
      Ŷ = -1;
      ƍ = -1;
      Ƴ = -1000;
      ŉ = 0;
      Î = 0;
      z = false;
   }

   private static void B(String var0) {
      if (U != null) {
         A(¢, var0);
         long var1 = U.asLong();
         Ħ.add(var1);
         ƌ.put(var1, ƌ.getOrDefault(var1, 0) + 1);
         G("DEFER " + U.toShortString() + ": " + var0 + " failures=" + ƌ.get(var1));
         if (¢ == null && !ć.containsKey(var1)) {
            B("TARGET_DEFERRED", "block", U.toShortString(), "stand", "none", "reason", var0, "worldRevision", Integer.toString(Ƅ));
         }
      }

      C();
      º(MinecraftClient.getInstance());
      A(Ĭ && !D() ? AutoBuildController.BuildPhase.LAYER_ACCESS : AutoBuildController.BuildPhase.TARGET);
   }

   private static void A(String var0) {
      if (U != null) {
         Ħ.add(U.asLong());
         G("PROVISIONAL " + U.toShortString() + ": " + var0);
      }

      C();
      º(MinecraftClient.getInstance());
      A(Ĭ && !D() ? AutoBuildController.BuildPhase.LAYER_ACCESS : AutoBuildController.BuildPhase.TARGET);
   }

   private static void D(MinecraftClient var0, String var1) {
      AutoBuildController.BuildPhase var2 = Ã;
      º(var0);
      String var3 = ¢ == null ? "none" : ¢.C.toShortString();
      A(¢, var1);
      if (Ã == AutoBuildController.BuildPhase.VERIFY || Ã == AutoBuildController.BuildPhase.PLACE) {
         Ċ = true;
      }

      Ǎ++;
      p = Ņ;
      ů = "candidate-switched";
      ¢ = null;
      Í.clear();
      ǀ = 0;
      Ŏ = Long.MIN_VALUE;
      recoveredState = 0;
      Ű = Float.MAX_VALUE;
      ą = 0;
      £ = 0;
      Ë = 0.0F;
      Ĺ = 0.0F;
      String var4 = Ǎ < Ą.size() ? Ą.get(Ǎ).C.toShortString() : "none";
      G("CANDIDATE_SWITCH old=" + var3 + " new=" + var4 + " reason=" + var1);
      B("CANDIDATE_SWITCH", "old", var3, "new", var4, "reason", var1, "block", F());
      if (Ǎ >= Ą.size()) {
         Ą.clear();
         Ǎ = 0;
         A(AutoBuildController.BuildPhase.POSITION);
         if (!º && Y(var0)) {
            return;
         }

         if (A(var0)) {
            return;
         }

         if (l(var0)) {
            return;
         }

         if (A(var0, AutoBuildController.BuildPhase.POSITION)) {
            return;
         }

         B("all distinct interactions and scaffold plans failed; last=" + var1);
      } else {
         A(AutoBuildController.BuildPhase.POSITION);
         if (var2 == AutoBuildController.BuildPhase.POSITION && ++Ŕ <= 8) {
            k(var0);
         }
      }
   }

   private static void B(AutoBuildController.State6 var0) {
      A(var0, "candidate_failed");
   }

   private static void A(AutoBuildController.State6 var0, String var1) {
      if (U != null && var0 != null) {
         String var2 = var1 != null && !var1.isBlank() ? var1 : "candidate_failed";
         ć.computeIfAbsent(U.asLong(), var0x -> new LinkedHashMap<>())
            .put(C(var0), new AutoBuildController.State5(ļ, H(MinecraftClient.getInstance(), U, var0.C), Ņ + 120, var2));
         G("TARGET_DEFERRED block=" + U.toShortString() + " stand=" + var0.C.toShortString() + " reason=" + var2 + " worldRevision=" + ļ);
         B("TARGET_DEFERRED", "block", U.toShortString(), "stand", var0.C.toShortString(), "reason", var2, "worldRevision", Integer.toString(ļ));
      }
   }

   private static long C(AutoBuildController.State6 var0) {
      return var0 == null ? Long.MIN_VALUE : var0.C.asLong() ^ Long.rotateLeft(var0.E.asLong(), 17) ^ Long.rotateLeft(var0.B.ordinal() + 1L, 41);
   }

   private static boolean A(BlockPos var0, AutoBuildController.State6 var1) {
      if (var0 != null && var1 != null) {
         Map var2 = ć.get(var0.asLong());
         if (var2 == null) {
            return false;
         }

         long var3 = C(var1);
         AutoBuildController.State5 var5 = (AutoBuildController.State5)var2.get(var3);
         if (var5 == null) {
            return false;
         }

         if (var5.A == H(MinecraftClient.getInstance(), var0, var1.C) && Ņ < var5.C) {
            return true;
         }

         var2.remove(var3);
         if (var2.isEmpty()) {
            ć.remove(var0.asLong());
         }

         return false;
      } else {
         return false;
      }
   }

   private static long H(MinecraftClient var0, BlockPos var1, BlockPos var2) {
      if (var0 != null && var0.world != null && var1 != null && var2 != null) {
         long var3 = -3750763034362895579L;

         for (int var5 = -1; var5 <= 1; var5++) {
            for (int var6 = -1; var6 <= 1; var6++) {
               for (int var7 = -1; var7 <= 1; var7++) {
                  BlockPos var8 = var1.add(var5, var6, var7);
                  BlockState var9 = var0.world.getBlockState(var8);
                  var3 ^= var9 == null ? 0 : var9.hashCode();
                  var3 *= 1099511628211L;
               }
            }
         }

         for (int var12 = -1; var12 <= 2; var12++) {
            BlockState var13 = var0.world.getBlockState(var2.up(var12));
            var3 ^= var13 == null ? 0 : var13.hashCode();
            var3 *= 1099511628211L;
         }

         return var3;
      } else {
         return Long.MIN_VALUE;
      }
   }

   private static Set<Long> P() {
      long var0 = U == null ? Long.MIN_VALUE : U.asLong();
      return Ǭ.computeIfAbsent(var0, var0x -> new LinkedHashSet<>());
   }

   private static void v(MinecraftClient var0) {
      D("frontier_rebuild");
      Ĳ.clear();
      u = null;
      ƅ = Long.MIN_VALUE;
      int var1 = Ý(var0);
      D(var0);
      ơ = false;
      ĺ = 0;
      â.clear();
      if (Ž != Ǣ) {
         ƶ.clear();
         T = 0;
         Ž = -1;
         c = Long.MIN_VALUE;
         g = 0;
         Ć = null;
      } else {
         ƶ.retainAll(Ð);
         if (ƶ.isEmpty()) {
            Ž = -1;
            c = Long.MIN_VALUE;
            g = 0;
            Ć = null;
         }
      }

      į.clear();
      G("QUEUE layer=" + Ǣ + " remaining=" + var1 + " frontier=" + ǋ.size());
   }

   private static void Í(MinecraftClient var0) {
      if (Ǣ >= 0 && Ǣ < Ƨ.Q) {
         boolean var1 = false;

         for (int[] var2 : Ó.values()) {
            if (var2[1] == Ǣ && (!J(var2) || ǥ) && !E(var0, var2) && Ð.contains(B(var2).asLong())) {
               var1 = true;
               break;
            }
         }

         if (!var1) {
            C(var0, Ǣ);

            for (int[] var4 : Ó.values()) {
               if (var4[1] == Ǣ && (!J(var4) || ǥ) && !E(var0, var4) && Ð.contains(B(var4).asLong())) {
                  var1 = true;
                  break;
               }
            }

            if (!var1) {
               if (Ə.add(Ǣ)) {
                  int var5 = Ǘ.getY() + Ǣ;
                  G("LAYER_COMPLETE y=" + var5 + " verifiedRemaining=0 scheduling=strict_layer");
                  B("LAYER_COMPLETE", "y", Integer.toString(var5), "verifiedRemaining", "0", "scheduling", "strict_layer");
               }

               H(var0);
               return;
            }
         }
      }
   }

   private static void Ò(MinecraftClient var0) {
      if (Ǣ >= 0 && Ǣ < Ƨ.Q) {
         C(var0, Ǣ);
         Ñ(var0);
         B(true);
      }

      Í(var0);
      if (Ã != AutoBuildController.BuildPhase.LAYER_ACCESS && Ã != AutoBuildController.BuildPhase.FINAL_VERIFY) {
         D(var0);
         int var1 = ù.B();
         if (var1 == 0) {
            h(var0);
            Ƣ = 0;
            A(AutoBuildController.BuildPhase.FINAL_VERIFY);
         } else if (ǥ || !ǋ.isEmpty() || !o(var0) && !A()) {
            if (ơ) {
               Ǧ = 0;
               Á = 0;
               Ż = false;
               ƌ.clear();
               Ǭ.clear();
               Ġ.clear();
               Ħ.clear();
            } else {
               Ǧ++;
               Ż = true;
               F("frontier pass found no executable member");
            }

            G("FRONTIER_PASS_END remaining=" + var1 + " progress=" + ơ + " stalledPasses=" + Ǧ);
            if (Ǧ >= 2) {
               G("FRONTIER_RECOVERY unresolved=" + var1 + " preferredLayer=" + Ǣ);
               Ǧ = 0;
               Á++;
               ƌ.clear();
               Ħ.clear();
               į.clear();
               Ǭ.clear();
               Ġ.clear();
               Ż = true;
               I("no_executable_target_after_full_frontier_sweep");
               AutoBuildController.State var2 = ¥(var0);
               if (var2.F != Integer.MAX_VALUE) {
                  Ǣ = var2.F;
                  MapArtOptions.A(Ǣ);
               }
            }

            v(var0);
            A(AutoBuildController.BuildPhase.TARGET);
         } else {
            ǥ = true;
            Ħ.clear();
            â.clear();
            G("FRONTIER PHYSICS WAIT remaining=" + var1);
            v(var0);
            A(AutoBuildController.BuildPhase.TARGET);
         }
      }
   }

   private static boolean A() {
      if (Ð.isEmpty()) {
         return false;
      }

      for (Long var0 : Ð) {
         int[] var2 = Ó.get(var0);
         if (var2 == null || !E(var2)) {
            return false;
         }
      }

      return true;
   }

   private static void H(MinecraftClient var0) {
      if (Ǣ >= 0 && Ǣ < Ƨ.Q) {
         y(var0);
         if (!ǣ.isEmpty()) {
            int var2 = Ǘ.getY() + Ǣ;
            G("LAYER_ADVANCE_BLOCKED y=" + var2 + " remaining=" + ǣ.size());
            B(true);
            ƺ = false;
            v(var0);
            A(AutoBuildController.BuildPhase.TARGET);
            return;
         }
      }

      boolean var1 = ƺ;
      ƺ = false;
      if (!var1 && Ǣ + 1 < Ƨ.Q && !F(var0, Ǣ + 1)) {
         A(var0, Ǣ, true);
      } else {
         Ǣ++;
         Ķ = Integer.MIN_VALUE;
         Ǥ = Integer.MIN_VALUE;
         Á = 0;
         Ż = false;
         ƶ.clear();
         T = 0;
         Ž = -1;
         c = Long.MIN_VALUE;
         g = 0;
         Ć = null;
         ś = Long.MIN_VALUE;
         ć.clear();
         Ǭ.clear();
         Ġ.clear();
         C();
         if (Ǣ < Ƨ.Q) {
            MapArtOptions.A(Ǣ);
            v(var0);
            A(AutoBuildController.BuildPhase.TARGET);
         } else if (!ǥ && Å(var0) > 0) {
            ǥ = true;
            Ǣ = 0;
            Ǧ = 0;
            ƌ.clear();
            Ħ.clear();
            į.clear();
            MapArtOptions.A(Ǣ);
            v(var0);
            A(AutoBuildController.BuildPhase.TARGET);
         } else {
            Ƣ = 0;
            A(AutoBuildController.BuildPhase.FINAL_VERIFY);
         }
      }
   }

   private static boolean F(MinecraftClient var0, int var1) {
      if (var0 != null && var0.player != null && var1 >= 0 && var1 < Ƨ.Q) {
         for (Entry var2 : Ó.entrySet()) {
            int[] var4 = (int[])var2.getValue();
            if (var4[1] == var1 && Ð.contains(var2.getKey())) {
               BlockPos var5 = B(var4);
               if (A(var0, var4, var5)) {
                  G("LAYER_ACCESS_BYPASS layer=" + var1 + " directTarget=" + var5.toShortString());
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static void A(MinecraftClient var0, int var1, boolean var2) {
      if (D()
         && Ã != AutoBuildController.BuildPhase.WATER_PLACE
         && Ã != AutoBuildController.BuildPhase.WATER_SWIM
         && Ã != AutoBuildController.BuildPhase.WATER_PICKUP) {
         º(var0);
         v(var0);
         G("LAYER_ACCESS_SUPPRESSED reason=unchanged_handoff worldRevision=" + ļ);
         B("LAYER_ACCESS_SUPPRESSED", "reason", "unchanged_handoff", "worldRevision", Integer.toString(ļ));
         A(AutoBuildController.BuildPhase.TARGET);
      } else {
         int var3 = Math.max(0, Math.min(Ƨ.Q - 1, var1));
         int var4 = var2 ? Math.min(Ƨ.Q - 1, Ǣ + 1) : Ǣ;
         BlockPos var5 = G(var0, var4);
         long var6 = 5494771174636340035L ^ Long.rotateLeft(var3, 7) ^ (var2 ? 4611686018427387904L : 0L) ^ (var5 == null ? 0L : var5.asLong());
         boolean var8 = ŷ && ǆ == var6 && ǳ == ļ;
         if (var8) {
            º(var0);
            if (d()) {
               C();
            }

            A(AutoBuildController.BuildPhase.LAYER_ACCESS);
         } else {
            ŷ = true;
            ǆ = var6;
            ǳ = ļ;
            a = 0;
            Ʊ = Ǘ.getY() + var3 + 1;
            Ö = 0;
            ě = var5;
            º(var0);
            C();
            ı = null;
            d = Double.MAX_VALUE;
            î = 0;
            ƀ = Double.MAX_VALUE;
            ö = 0;
            ħ = 0;
            ƺ = var2;
            Ę = var3;
            Ɩ = Ę;
            Õ = 0;
            j = false;
            ƪ.clear();
            ǉ = 0;
            Ġ.remove(Long.MIN_VALUE);
            Í.clear();
            ǀ = 0;
            Ŏ = Long.MIN_VALUE;
            C(var0.player.getEntityPos());
            B(var6);
            G("LAYER_ACCESS_OBJECTIVE goalY=" + Ʊ + " anchor=" + (ě == null ? "none" : ě.toShortString()) + " worldRevision=" + ļ);
            A(AutoBuildController.BuildPhase.LAYER_ACCESS);
         }
      }
   }

   private static BlockPos G(MinecraftClient var0, int var1) {
      if (var0 != null && var0.player != null && var0.world != null && Ƨ != null && Ǘ != null && var1 >= 0 && var1 < Ƨ.Q) {
         Vec3d var2 = var0.player.getEntityPos();
         BlockPos var3 = null;
         double var4 = Double.MAX_VALUE;

         for (int var6 = 0; var6 < Ƨ.F; var6++) {
            for (int var7 = 0; var7 < Ƨ.D; var7++) {
               BlockState var8 = Ƨ.G(var7, var1, var6);
               if (var8 != null && !var8.isAir() && !D(var8) && !C(var8)) {
                  BlockPos var9 = Ǘ.add(var7, var1, var6);
                  if (!C(var0.world.getBlockState(var9), var8)) {
                     double var10 = var9.getX() + 0.5 - var2.x;
                     double var12 = var9.getZ() + 0.5 - var2.z;
                     double var14 = var10 * var10 + var12 * var12;
                     if (var14 < var4) {
                        var4 = var14;
                        var3 = var9;
                     }
                  }
               }
            }
         }

         if (var3 != null) {
            G("LAYER RECOVERY anchor=" + var3.toShortString());
         }

         return var3;
      } else {
         return null;
      }
   }

   private static void X(MinecraftClient var0) {
      ClientPlayerEntity var1 = var0.player;
      Vec3d var2 = var1.getEntityPos();
      if (Ņ < a) {
         h(var0);
      } else {
         if (ƚ > 0) {
            if (Û(var0)) {
               return;
            }

            ƚ = 0;
            ı = null;
            Í.clear();
            ǀ = 0;
            C(var1.getEntityPos());
         }

         if (ı != null && !A(var0, ı, Ę, false)) {
            A(ı, "support_geometry_changed");
            º(var0);
            ı = null;
            Í.clear();
            ǀ = 0;
            d = Double.MAX_VALUE;
            î = 0;
            ƀ = Double.MAX_VALUE;
            ö = 0;
            C(var2);
         }

         if (ı != null) {
            double var3 = ı.getX() + 0.5 - var2.x;
            double var5 = ı.getZ() + 0.5 - var2.z;
            if (Math.sqrt(var3 * var3 + var5 * var5) <= 0.5 && Math.abs(ı.getY() - var2.y) <= 0.75 && A(var0, ı, Ę, false)) {
               É(var0);
               return;
            }
         } else if (ě == null && A(var0, U(var0), Ę, ƺ)) {
            ı = U(var0);
            É(var0);
            return;
         }

         if (ı == null) {
            if (!L(var0)) {
               if (j) {
                  return;
               }

               if (!º && Y(var0)) {
                  return;
               }

               if (ǉ == 0) {
                  ǉ++;
                  if (A(var0, AutoBuildController.BuildPhase.LAYER_ACCESS, true)) {
                     return;
                  }
               }

               G("LAYER ACCESS bounded recovery exhausted; returning to target selection");
               Æ(var0);
               return;
            }

            var2 = var1.getEntityPos();
         }

         while (ǀ < Í.size()) {
            BlockPos var23 = Í.get(ǀ);
            double var4 = var23.getX() + 0.5 - var2.x;
            double var6 = var23.getZ() + 0.5 - var2.z;
            if (Math.sqrt(var4 * var4 + var6 * var6) > 0.48 || Math.abs(var23.getY() - var2.y) > 0.75) {
               break;
            }

            ǀ++;
            d = Double.MAX_VALUE;
            î = 0;
            ű = Ņ;
            Ɠ = 0;
         }

         BlockPos var24 = ǀ < Í.size() ? Í.get(ǀ) : ı;
         double var25 = A(var2);
         double var26 = var24.getX() + 0.5;
         double var8 = var24.getZ() + 0.5;
         double var10 = var26 - var2.x;
         double var12 = var8 - var2.z;
         double var14 = Math.sqrt(var10 * var10 + var12 * var12);
         double var16 = M(var0, U(var0), var24) ? 1.0 : var24.getY() - var2.y;
         boolean var18 = A(var0, var26, var8, var14, var16);
         if (!var18) {
            G("POSITION_STALLED target=layer_access stand=" + ı.toShortString() + " reason=non_traversable_step");
            B("POSITION_STALLED", "target", "layer_access", "stand", ı.toShortString(), "reason", "non_traversable_step");
            A(ı, "non_traversable_step");
            º(var0);
            ı = null;
            Í.clear();
            ǀ = 0;
            ħ++;
            d = Double.MAX_VALUE;
            î = 0;
            ƀ = Double.MAX_VALUE;
            ö = 0;
            C(var2);
         } else {
            if (var14 + 0.03 < d) {
               d = var14;
               î = 0;
               ű = Ņ;
            } else {
               î++;
            }

            if (var25 + 0.03 < ƀ) {
               ƀ = var25;
               ö = 0;
               ű = Ņ;
               Ɠ = 0;
            } else {
               ö++;
            }

            boolean var19 = B(var2);
            if (var1.horizontalCollision && î > 0 && !var19) {
               ē++;
            } else if (!var1.horizontalCollision || î == 0) {
               ē = 0;
            }

            boolean var20 = Ņ - ß >= 10;
            boolean var21 = î >= 10 || ö >= 10;
            boolean var22 = ē >= 4;
            if (var20 || var21 || var22) {
               G("POSITION_STALLED target=layer_access stand=" + ı.toShortString());
               B(
                  "POSITION_STALLED",
                  "target",
                  "layer_access",
                  "stand",
                  ı.toShortString(),
                  "reason",
                  var22 ? "collision" : (var20 ? "no_displacement" : "not_approaching")
               );
               A(ı, var22 ? "collision" : (var20 ? "no_displacement" : "not_approaching"));
               º(var0);
               ı = null;
               Í.clear();
               ǀ = 0;
               ħ++;
               d = Double.MAX_VALUE;
               î = 0;
               ƀ = Double.MAX_VALUE;
               ö = 0;
               C(var2);
            }
         }
      }
   }

   private static double A(Vec3d var0) {
      if (var0 != null && ı != null) {
         double var1 = 0.0;
         double var3 = var0.x;
         double var5 = var0.y;
         double var7 = var0.z;
         BlockPos var9 = null;

         for (int var10 = ǀ; var10 < Í.size(); var10++) {
            BlockPos var11 = Í.get(var10);
            double var12 = var11.getX() + 0.5 - var3;
            double var14 = var11.getZ() + 0.5 - var7;
            var1 += Math.sqrt(var12 * var12 + var14 * var14) + Math.abs(var11.getY() - var5) * 1.5;
            var3 = var11.getX() + 0.5;
            var5 = var11.getY();
            var7 = var11.getZ() + 0.5;
            var9 = var11;
         }

         if (!ı.equals(var9)) {
            double var16 = ı.getX() + 0.5 - var3;
            double var17 = ı.getZ() + 0.5 - var7;
            var1 += Math.sqrt(var16 * var16 + var17 * var17) + Math.abs(ı.getY() - var5) * 1.5;
         }

         return var1;
      } else {
         return Double.MAX_VALUE;
      }
   }

   private static void A(BlockPos var0, String var1) {
      if (var0 != null) {
         long var2 = var0.asLong();
         ƪ.add(var2);
         L.put(var2, new AutoBuildController.State5(ļ, H(MinecraftClient.getInstance(), var0, var0), Ņ + 40, var1));
         G("LAYER_ACCESS_FAILED goalY=" + Ʊ + " stand=" + var0.toShortString() + " reason=" + var1 + " worldRevision=" + ļ);
         B("LAYER_ACCESS_FAILED", "goalY", Integer.toString(Ʊ), "stand", var0.toShortString(), "reason", var1, "worldRevision", Integer.toString(ļ));
      }
   }

   private static boolean H(MinecraftClient var0, BlockPos var1) {
      if (var1 == null) {
         return true;
      }

      long var2 = var1.asLong();
      AutoBuildController.State5 var4 = L.get(var2);
      if (var4 == null) {
         return ƪ.contains(var2);
      }

      long var5 = H(var0, var1, var1);
      if (var4.B == ļ && var4.A == var5 && Ņ < var4.C) {
         return true;
      }

      L.remove(var2);
      ƪ.remove(var2);
      return false;
   }

   private static boolean L(MinecraftClient var0) {
      j = false;
      Vec3d var1 = var0.player.getEntityPos();
      BlockPos var2 = U(var0);
      int var3 = Ɩ;
      ArrayList var4 = new ArrayList();
      var4.add(var3);
      if (!ƺ && var3 > 0) {
         var4.add(var3 - 1);
      }

      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      int var7 = var3;
      int var8 = var3;

      for (int var9 : (Iterable<Integer>)(Iterable<?>)(var4)) {
         ArrayList var11 = new ArrayList();
         ArrayList var12 = new ArrayList();

         for (int var13 = 0; var13 < Ƨ.F; var13++) {
            for (int var14 = 0; var14 < Ƨ.D; var14++) {
               BlockPos var15 = Ǘ.add(var14, var9 + 1, var13);
               if (!H(var0, var15) && (ƺ || !var15.equals(var2)) && A(var0, var15, var9, false)) {
                  var12.add(var15);
                  if (A(var0, var15, var9, true)) {
                     var11.add(var15);
                  }
               }
            }
         }

         if (!ƺ && !var12.isEmpty()) {
            var5.addAll(var12);
            var7 = var9;
            break;
         }

         if (!var11.isEmpty()) {
            var5.addAll(var11);
            var7 = var9;
            break;
         }

         if (var6.isEmpty() && !var12.isEmpty()) {
            var6.addAll(var12);
            var8 = var9;
         }
      }

      if (var5.isEmpty()) {
         var5.addAll(var6);
         var7 = var8;
      }

      if (var5.isEmpty()) {
         ħ++;
         return false;
      }

      BlockPos var16 = ě;
      var5.sort(Comparator.comparingDouble((BlockPos var2x) -> {
         double var3x = var1.distanceTo(Vec3d.ofCenter(var2x));
         if (var16 == null) {
            return var3x;
         }

         double var5x = var2x.getX() - var16.getX();
         double var7x = var2x.getZ() - var16.getZ();
         return var5x * var5x + var7x * var7x + var3x * 0.2;
      }));
      int var17 = 0;

      for (BlockPos var18 : (Iterable<BlockPos>)(Iterable<?>)(var5)) {
         if (Õ >= 16) {
            break;
         }

         if (var17++ >= 4) {
            j = true;
            break;
         }

         Õ++;
         if (K(var0, var2, var18)) {
            Ę = var7;
            ı = var18;
            ǀ = 0;
            d = Double.MAX_VALUE;
            î = 0;
            ƀ = A(var1);
            ö = 0;
            C(var1);
            B(5494771174636736321L ^ Long.rotateLeft(var18.asLong(), 17) ^ var7);
            G("LAYER ACCESS supportLayer=" + Ę + " goal=" + var18.toShortString() + " path=" + Í.size());
            G("LAYER_ACCESS_START goalY=" + Ʊ + " stand=" + var18.toShortString() + " path=" + Í.size());
            B("LAYER_ACCESS_START", "goalY", Integer.toString(Ʊ), "stand", var18.toShortString(), "pathSize", Integer.toString(Í.size()));
            return true;
         }

         if (Ń) {
            Í.clear();
            ǀ = 0;
            j = true;
            return false;
         }

         A(var18, "no_route");
      }

      Í.clear();
      ǀ = 0;
      if (j) {
         return false;
      }

      ħ++;
      return false;
   }

   private static void É(MinecraftClient var0) {
      º(var0);
      ı = null;
      Í.clear();
      ǀ = 0;
      ƪ.clear();
      ħ = 0;
      Õ = 0;
      j = false;
      ǉ = 0;
      Ö = 0;
      ě = null;
      if (Ĭ) {
         ŋ = AutoBuildController.WaterPhase.STABILIZING;
         a = Ņ + 2;
      } else {
         ŷ = false;
         ǆ = Long.MIN_VALUE;
         Ʊ = Integer.MIN_VALUE;
         if (ƺ) {
            y(var0);
            int var1 = ǣ.size();
            if (var1 == 0) {
               H(var0);
            } else {
               G("LAYER ACCESS recheck retained layer=" + Ǣ + " unresolved=" + var1);
               v(var0);
               A(AutoBuildController.BuildPhase.TARGET);
            }
         } else {
            v(var0);
            A(AutoBuildController.BuildPhase.TARGET);
         }
      }
   }

   private static void Æ(MinecraftClient var0) {
      boolean var1;
      label51: {
         º(var0);
         Ö++;
         ı = null;
         Í.clear();
         ǀ = 0;
         Ġ.remove(Long.MIN_VALUE);
         Õ = 0;
         j = false;
         if (Ĭ) {
            double var2 = Ś;
            if (var0.player.getEntityPos().y < var2 - 0.2) {
               var1 = true;
               break label51;
            }
         }

         var1 = false;
      }

      boolean var4 = var1;
      if (var4 && Ö >= 2) {
         if (!A(var0, AutoBuildController.BuildPhase.LAYER_ACCESS, true)) {
            Ǽ = ļ;
            Ŧ = Ņ + 40;
            ħ = 0;
            ǉ = 0;
            ě = null;
            ŷ = false;
            ǆ = Long.MIN_VALUE;
            Ʊ = Integer.MIN_VALUE;
            v(var0);
            G("FALL_RECOVERY_PLANNER_HANDOFF goalY=" + Ś + " worldRevision=" + ļ + " remaining=" + ǣ.size());
            B("FALL_RECOVERY_PLANNER_HANDOFF", "goalY", Integer.toString(Ś), "worldRevision", Integer.toString(ļ), "remaining", Integer.toString(ǣ.size()));
            A(AutoBuildController.BuildPhase.TARGET);
         }
      } else if ((!var4 || Ö >= 2) && (!ƺ || Ö >= 3)) {
         if (ƺ && Ö >= 3) {
            G("LAYER_ACCESS_FAILED reason=bounded_access_exhausted action=advance_scheduler_with_global_truth");
            ŷ = false;
            ǆ = Long.MIN_VALUE;
            Ʊ = Integer.MIN_VALUE;
            ǉ = 0;
            ě = null;
            H(var0);
         } else {
            ħ = 0;
            ǉ = 0;
            ě = null;
            ŷ = false;
            ǆ = Long.MIN_VALUE;
            Ʊ = Integer.MIN_VALUE;
            y(var0);
            if (ƺ && ǣ.isEmpty()) {
               H(var0);
            } else {
               v(var0);
               A(AutoBuildController.BuildPhase.TARGET);
            }
         }
      } else {
         ŋ = AutoBuildController.WaterPhase.NORMAL_PATH;
         a = Ņ + 20;
         Ɠ = 0;
         G("LAYER_ACCESS_FAILED reason=all_access_candidates_exhausted goalY=" + Ś + " retryAfterTick=" + a);
         B("LAYER_ACCESS_FAILED", "reason", "all_access_candidates_exhausted", "goalY", Integer.toString(Ś), "retryAfterTick", Integer.toString(a));
         A(AutoBuildController.BuildPhase.LAYER_ACCESS);
      }
   }

   private static void A(MinecraftClient var0, AutoBuildController.State var1) {
      var1 = ¥(var0);
      if (Ð.isEmpty() && var1.A() == 0) {
         ƈ = Ð(var0);
         ċ.clear();
         ǋ.clear();
         Ħ.clear();
         MaterialTotals.A(
            "AutoBuild Complete: exact world verification passed for "
               + ƈ
               + "/"
               + ã
               + " blocks."
               + (N.isEmpty() ? "" : " (" + N.size() + " unremovable extra block(s) left in the world.)")
         );
         B(
            "BUILD_COMPLETE",
            "placed",
            Integer.toString(ƈ),
            "total",
            Integer.toString(ã),
            "missing",
            Integer.toString(var1.C),
            "wrongBlock",
            Integer.toString(var1.E),
            "wrongState",
            Integer.toString(var1.B),
            "extras",
            Integer.toString(var1.D),
            "totalMissing",
            "0"
         );
         G("BUILD_COMPLETE remaining=0");
         G("BUILD_COMPLETE totalMissing=0");
         A(var1);
         f();
      } else {
         G("BUILD_COMPLETE_BLOCKED remaining=" + Ð.size());
         m(var0);
      }
   }

   private static void B(MinecraftClient var0, String var1) {
      º(var0);
      if (ı != null) {
         A(ı, var1);
      }

      BlockPos var2 = ı;
      ı = null;
      Í.clear();
      ǀ = 0;
      Ŏ = Long.MIN_VALUE;
      đ = Long.MIN_VALUE;
      Y = -1;
      Š = -1;
      j = false;
      Õ = 0;
      a = 0;
      ħ = 0;
      ǉ = 0;
      ě = null;
      ŷ = false;
      ǆ = Long.MIN_VALUE;
      Ʊ = Integer.MIN_VALUE;
      if (Ĭ) {
         Ǽ = ļ;
         Ŧ = Ņ + 40;
      }

      y(var0);
      v(var0);
      G(
         "LAYER_ACCESS_PLANNER_HANDOFF reason="
            + var1
            + " stand="
            + (var2 == null ? "none" : var2.toShortString())
            + " worldRevision="
            + ļ
            + " remaining="
            + ǣ.size()
      );
      B(
         "LAYER_ACCESS_PLANNER_HANDOFF",
         "reason",
         var1,
         "stand",
         var2 == null ? "none" : var2.toShortString(),
         "worldRevision",
         Integer.toString(ļ),
         "remaining",
         Integer.toString(ǣ.size())
      );
      A(AutoBuildController.BuildPhase.TARGET);
   }

   private static void A(AutoBuildController.State var0) {
      ArrayList<Long> var1 = new ArrayList<>(ǒ);
      var1.sort(Long::compareTo);
      double var2 = 0.0;

      for (long var4 : (Iterable<Long>)(Iterable<?>)(var1)) {
         var2 += var4 / 1000000.0;
      }

      if (!var1.isEmpty()) {
         var2 /= var1.size();
      }

      double var13 = var1.isEmpty() ? 0.0 : ((Long)var1.get(var1.size() / 2)).longValue() / 1000000.0;
      int var14 = var1.isEmpty() ? 0 : Math.min(var1.size() - 1, (int)Math.ceil(var1.size() * 0.95) - 1);
      double var7 = var1.isEmpty() ? 0.0 : ((Long)var1.get(var14)).longValue() / 1000000.0;
      double var9 = í == 0L ? 0.0 : (System.nanoTime() - í) / 1.0E9;
      double var11 = var9 <= 0.0 ? 0.0 : ƈ * 60.0 / var9;
      G(
         String.format(
            Locale.ROOT,
            "PERF_COMPLETE averageMs=%.1f medianMs=%.1f p95Ms=%.1f blocksPerMinute=%.2f totalSeconds=%.2f targetSelectionMs=%.1f pathMs=%.1f movementMs=%.1f rotationMs=%.1f inventoryMs=%.1f verificationMs=%.1f stalls=%d missing=%d wrong=%d extras=%d",
            var2,
            var13,
            var7,
            var11,
            var9,
            Ė / 1000000.0,
            Ơ / 1000000.0,
            Ù / 1000000.0,
            Ƽ / 1000000.0,
            İ / 1000000.0,
            ĵ / 1000000.0,
            Ʒ,
            var0.C,
            var0.A,
            var0.D
         )
      );
   }

   private static void m(MinecraftClient var0) {
      S();
      AutoBuildController.State var1 = Q(var0);
      ƈ = Ð(var0);
      G("FINAL_SWEEP remaining=" + var1.A());
      B("FINAL_SWEEP", "remaining", Integer.toString(var1.A()), "missing", Integer.toString(var1.C), "wrong", Integer.toString(var1.A));
      G("FINAL_VERIFY missing=" + var1.C + " wrongBlock=" + var1.E + " wrongState=" + var1.B + " extras=" + var1.D + " pendingJobs=" + ċ.size());
      B(
         "FINAL_VERIFY",
         "missing",
         Integer.toString(var1.C),
         "wrongBlock",
         Integer.toString(var1.E),
         "wrongState",
         Integer.toString(var1.B),
         "extras",
         Integer.toString(var1.D)
      );
      if (var1.B()) {
         A(var0, var1);
      } else if (var1.A() > 0 && var1.F != Integer.MAX_VALUE) {
         ż++;
         MaterialTotals.A("Final scan found missing=" + var1.C + ", wrong-state=" + var1.A + ", extra=" + var1.D + ". Repair pass " + ż + ".");
         if (ż % 6 == 0) {
            ć.clear();
            Ǭ.clear();
            Ġ.clear();
            ƪ.clear();
            ť.clear();
         }

         Ǣ = var1.F;
         Ǧ = 0;
         ƌ.clear();
         Ħ.clear();
         į.clear();
         MapArtOptions.A(Ǣ);
         v(var0);
         A(AutoBuildController.BuildPhase.TARGET);
      } else {
         int[] var2 = c(var0);
         if (var2 != null) {
            BlockPos var3 = B(var2);
            long var4 = var3.asLong();
            int var6 = Ǳ.getOrDefault(var4, 0) + 1;
            Ǳ.put(var4, var6);
            if (var6 > 6) {
               N.add(var4);
               S();
               G("FINAL REPAIR giving up on unremovable extra at " + var3.toShortString() + " after " + (var6 - 1) + " attempts");
               MaterialTotals.A("AutoBuild could not remove an unexpected block at " + var3.toShortString() + "; continuing.");
               C();
               Ƣ = 0;
               A(AutoBuildController.BuildPhase.FINAL_VERIFY);
            } else {
               K = var2;
               U = var3;
               Œ = true;
               Ü = 0;
               N();
               G("FINAL REPAIR removing unintended block at " + U.toShortString() + " attempt " + var6);
               A(AutoBuildController.BuildPhase.BREAK_WRONG);
            }
         } else {
            G("FINAL VERIFY retained: extras were reported but no loaded repair target was found");
            Ƣ = 0;
            if (++Ǯ > 4) {
               G("FINAL VERIFY unreachable extras persist; completing on required blocks");
               A(var0, var1);
            } else {
               A(AutoBuildController.BuildPhase.FINAL_VERIFY);
            }
         }
      }
   }

   private static int[] c(MinecraftClient var0) {
      Vec3d var1 = var0.player.getEntityPos();
      int[] var2 = null;
      double var3 = Double.MAX_VALUE;

      for (int var5 = 0; var5 < Ƨ.Q; var5++) {
         if (Ƨ.A[var5] != null) {
            for (int var6 = 0; var6 < Ƨ.F; var6++) {
               if (Ƨ.A[var5][var6] != null) {
                  for (int var7 = 0; var7 < Ƨ.D; var7++) {
                     if (!Ƨ.B(var7, var5, var6)) {
                        BlockState var8 = Ƨ.A[var5][var6][var7];
                        if (var8 == null || var8.isAir()) {
                           BlockPos var9 = Ǘ.add(var7, var5, var6);
                           BlockState var10 = var0.world.getBlockState(var9);
                           if (var10 != null && !var10.isAir()) {
                              double var11 = var1.distanceTo(Vec3d.ofCenter(var9));
                              if (var11 < var3) {
                                 var3 = var11;
                                 var2 = new int[]{var7, var5, var6};
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var2;
   }

   private static AutoBuildController.PlacementReadiness E(MinecraftClient var0, Item var1) {
      PlayerInventory var2 = var0.player.getInventory();
      if (ġ < 0) {
         ġ = var2.getSelectedSlot();
      }

      if (B(var0, var1)) {
         int var8 = ƍ >= 0 ? 2 : 1;
         if (Ņ - Ƴ < var8) {
            Î = 0;
            return AutoBuildController.PlacementReadiness.WAITING;
         }

         int var9 = ƍ < 0 && Ŷ < 0 ? 1 : 2;
         if (++Î < var9) {
            return AutoBuildController.PlacementReadiness.WAITING;
         }

         ƍ = -1;
         return AutoBuildController.PlacementReadiness.READY;
      } else {
         Î = 0;
         if (Ŷ >= 0 && Ŷ < 9 && A(var2.getStack(Ŷ), var1)) {
            if (var2.getSelectedSlot() != Ŷ && Ņ - Ƴ >= 2) {
               var2.setSelectedSlot(Ŷ);
               Ƴ = Ņ;
            }

            return AutoBuildController.PlacementReadiness.WAITING;
         } else {
            int var3 = A(var0, var1, 0, 8);
            if (var3 >= 0) {
               Ŷ = var3;
               if (var2.getSelectedSlot() != var3 && Ņ - Ƴ >= 2) {
                  var2.setSelectedSlot(var3);
                  Ƴ = Ņ;
               }

               return AutoBuildController.PlacementReadiness.WAITING;
            } else {
               int var4 = A(var0, var1, 9, 35);
               if (var4 >= 0) {
                  if (ŉ >= 3) {
                     return AutoBuildController.PlacementReadiness.FAILED;
                  }

                  if (ƍ == var4 && Ņ - Ƴ <= 2) {
                     return AutoBuildController.PlacementReadiness.WAITING;
                  }

                  int var5 = A(var2);

                  try {
                     var0.interactionManager.clickSlot(var0.player.playerScreenHandler.syncId, var4, var5, SlotActionType.SWAP, var0.player);
                     ƍ = var4;
                     Ŷ = var5;
                     ĸ.put(var1, var5);
                     ŉ++;
                     Ƴ = Ņ;
                     var2.setSelectedSlot(var5);
                  } catch (Throwable var7) {
                     G("MATERIAL inventory action failed: " + var7.getClass().getSimpleName());
                     return AutoBuildController.PlacementReadiness.FAILED;
                  }

                  return AutoBuildController.PlacementReadiness.WAITING;
               } else {
                  return ƍ >= 0 && Ņ - Ƴ <= 2 ? AutoBuildController.PlacementReadiness.WAITING : AutoBuildController.PlacementReadiness.UNAVAILABLE;
               }
            }
         }
      }
   }

   private static int A(PlayerInventory var0) {
      int var1 = var0.getSelectedSlot();

      for (int var2 = 0; var2 < 9; var2++) {
         if (var0.getStack(var2).isEmpty()) {
            return var2;
         }
      }

      return var1 >= 0 && var1 < 9 ? var1 : 0;
   }

   private static int A(MinecraftClient var0, Item var1, int var2, int var3) {
      if (var1 != null && var0 != null && var0.player != null) {
         PlayerInventory var4 = var0.player.getInventory();
         Integer var5 = ĸ.get(var1);
         if (var5 != null && var5 >= var2 && var5 <= var3 && A(var4.getStack(var5), var1)) {
            return var5;
         }

         if (var5 != null) {
            ĸ.remove(var1);
         }

         for (int var6 = var2; var6 <= var3; var6++) {
            if (A(var4.getStack(var6), var1)) {
               ĸ.put(var1, var6);
               return var6;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   private static boolean A(ItemStack var0, Item var1) {
      return var0 != null && !var0.isEmpty() && var0.getItem() == var1;
   }

   private static boolean B(MinecraftClient var0, Item var1) {
      return var1 != null && var1 != Items.AIR && var0 != null && var0.player != null && A(var0.player.getInventory().getSelectedStack(), var1);
   }

   private static void Ö(MinecraftClient var0) {
      if (var0 != null && var0.player != null) {
         if (ġ >= 0 && ġ < 9) {
            try {
               var0.player.getInventory().setSelectedSlot(ġ);
            } catch (Throwable var1) {
            }
         }

         ġ = -1;
      } else {
         ġ = -1;
      }
   }

   private static Item A(MinecraftClient var0, BlockState var1) {
      if (var0 != null && var0.player != null && var1 != null) {
         PlayerInventory var2 = var0.player.getInventory();
         Item var3 = null;
         float var4 = 1.0F;
         boolean var5 = false;

         for (int var6 = 0; var6 <= 35; var6++) {
            ItemStack var7 = var2.getStack(var6);
            if (var7 != null && !var7.isEmpty()) {
               float var8;
               boolean var9;
               try {
                  var8 = var7.getMiningSpeedMultiplier(var1);
                  var9 = var7.isSuitableFor(var1);
               } catch (Throwable var10) {
                  continue;
               }

               if (var9 && !var5 || var9 == var5 && var8 > var4) {
                  var5 = var9;
                  var4 = var8;
                  var3 = var7.getItem();
               }
            }
         }

         return var3;
      } else {
         return null;
      }
   }

   private static boolean B(MinecraftClient var0, BlockState var1) {
      Item var2 = A(var0, var1);
      if (var2 != null && !B(var0, var2)) {
         AutoBuildController.PlacementReadiness var3 = E(var0, var2);
         if (var3 == AutoBuildController.PlacementReadiness.WAITING) {
            return false;
         }

         if (var3 == AutoBuildController.PlacementReadiness.READY) {
            G("BREAK tool selected " + var2);
         }

         return true;
      } else {
         return true;
      }
   }

   private static void Z() {
      X();
   }

   private static void X() {
      Ɯ = null;
      H = null;
      Đ = null;
      Ƭ = null;
      õ = null;
      Ǟ = null;
      Ř = false;
      Č = false;
      ū = false;
      ƨ = 0;
      ƣ = Double.MAX_VALUE;
      q = 0;
      ƒ = Float.MAX_VALUE;
   }

   private static boolean l(MinecraftClient var0) {
      ƨ++;
      if (Ɯ != null && !K(var0, Ɯ)) {
         BlockState var19 = var0.world.getBlockState(Ɯ);
         if (Ǟ == null || var19.getBlock().asItem() != Ǟ) {
            G("SCAFFOLD occupied by unexpected state at " + Ɯ.toShortString());
            P().add(õ == null ? Ɯ.asLong() : õ.asLong());
            Z();
            return false;
         }

         if (ū && G(var0, Ɯ) && ƨ < 10) {
            return true;
         }

         boolean var21 = Č;
         ǭ.add(Ɯ);
         ƫ++;
         G("SCAFFOLD verified at " + Ɯ.toShortString());
         ű = Ņ;
         P().clear();
         ć.remove(U.asLong());
         B();
         Z();
         if (var21) {
            º(var0);
         }

         Ą.clear();
         ¢ = null;
         Ǎ = 0;
         Ċ = false;
         A(AutoBuildController.BuildPhase.POSITION);
         return true;
      } else if (ū) {
         if (Č) {
            var0.options.jumpKey.setPressed(true);
         }

         if (ƨ > 10) {
            G("SCAFFOLD server did not confirm temporary support");
            º(var0);
            Z();
            return false;
         } else {
            return true;
         }
      } else {
         if (Ɯ == null && !Ã(var0)) {
            return false;
         }

         if (ƚ > 0) {
            return Û(var0);
         }

         if (Ǟ == null) {
            return false;
         }

         if (Č) {
            return Ù(var0);
         }

         if (n(var0)) {
            º(var0);
            AutoBuildController.PlacementReadiness var18 = E(var0, Ǟ);
            if (var18 == AutoBuildController.PlacementReadiness.WAITING) {
               return true;
            } else if (var18 != AutoBuildController.PlacementReadiness.READY) {
               Z();
               return false;
            } else {
               AutoBuildController.State6 var20 = new AutoBuildController.State6(U(var0), H, Đ, Ƭ, 0.0, Ř);
               A(var0, Ř);
               if (!H(var0, var20)) {
                  Ê(var0);
                  B(var0.player, Ƭ);
                  return true;
               } else {
                  BlockHitResult var3 = new BlockHitResult(Ƭ, Đ, H, false);
                  ActionResult var23 = var0.interactionManager.interactBlock(var0.player, Hand.MAIN_HAND, var3);
                  if (!var23.isAccepted()) {
                     Z();
                     return false;
                  } else {
                     var0.player.swingHand(Hand.MAIN_HAND);
                     ū = true;
                     ũ++;
                     ƨ = 0;
                     ű = Ņ;
                     A(AutoBuildController.BuildPhase.POSITION);
                     G("SCAFFOLD sent temporary support at " + Ɯ.toShortString());
                     return true;
                  }
               }
            }
         } else {
            if (õ == null) {
               Z();
               return false;
            }

            A(var0, false);
            Vec3d var1 = var0.player.getEntityPos();
            long var2 = õ.asLong() ^ Long.rotateLeft(H.asLong(), 17);
            if (Ŏ != var2) {
               Í.clear();
               ǀ = 0;
               Ŏ = var2;
               C(var0.player.getEntityPos());
               if (!K(var0, U(var0), õ)) {
                  Ŏ = Long.MIN_VALUE;
                  if (Ń) {
                     return true;
                  }

                  P().add(õ.asLong());
                  X();
                  return Ã(var0);
               }
            }

            while (ǀ < Í.size()) {
               BlockPos var4 = Í.get(ǀ);
               double var5 = var4.getX() + 0.5 - var1.x;
               double var7 = var4.getZ() + 0.5 - var1.z;
               if (Math.sqrt(var5 * var5 + var7 * var7) > 0.48 || Math.abs(var4.getY() - var1.y) > 0.75) {
                  break;
               }

               ǀ++;
               ƣ = Double.MAX_VALUE;
               q = 0;
               ű = Ņ;
            }

            BlockPos var22 = ǀ < Í.size() ? Í.get(ǀ) : õ;
            double var24 = var22.getX() + 0.5;
            double var25 = var22.getZ() + 0.5;
            double var9 = var24 - var1.x;
            double var11 = var25 - var1.z;
            double var13 = Math.sqrt(var9 * var9 + var11 * var11);
            if (ǀ >= Í.size() && var13 <= 0.42 && Math.abs(õ.getY() - var1.y) <= 0.75) {
               P().add(õ.asLong());
               X();
               return Ã(var0);
            }

            double var15 = M(var0, U(var0), var22) ? 1.0 : var22.getY() - var1.y;
            boolean var17 = A(var0, var24, var25, var13, var15);
            if (!var17) {
               P().add(õ.asLong());
               X();
               return Ã(var0);
            }

            if (var13 + 0.03 < ƣ) {
               ƣ = var13;
               q = 0;
               ű = Ņ;
            } else if (++q > 8) {
               P().add(õ.asLong());
               X();
               return Ã(var0);
            }

            B(var1);
            if (Ņ - ß >= 10) {
               P().add(õ.asLong());
               º(var0);
               X();
               return Ã(var0);
            }

            if (q > 8) {
               var0.options.jumpKey.setPressed(var0.player.isOnGround());
            }

            return true;
         }
      }
   }

   private static boolean Ù(MinecraftClient var0) {
      º(var0);
      AutoBuildController.PlacementReadiness var1 = E(var0, Ǟ);
      if (var1 == AutoBuildController.PlacementReadiness.WAITING) {
         return true;
      }

      if (var1 == AutoBuildController.PlacementReadiness.READY && ƨ <= 40) {
         A(var0, false);
         AutoBuildController.State6 var2 = new AutoBuildController.State6(U(var0), H, Đ, Ƭ, 0.0, false);
         if (!H(var0, var2)) {
            Ê(var0);
            B(var0.player, Ƭ);
            return true;
         } else {
            var0.options.jumpKey.setPressed(true);
            if (var0.player.isOnGround()) {
               return true;
            } else {
               BlockHitResult var3 = new BlockHitResult(Ƭ, Đ, H, false);
               ActionResult var4 = var0.interactionManager.interactBlock(var0.player, Hand.MAIN_HAND, var3);
               if (!var4.isAccepted()) {
                  º(var0);
                  Z();
                  return false;
               } else {
                  var0.player.swingHand(Hand.MAIN_HAND);
                  ū = true;
                  ũ++;
                  ƨ = 0;
                  ű = Ņ;
                  A(AutoBuildController.BuildPhase.POSITION);
                  G("SCAFFOLD jump-placed block under player at " + Ɯ.toShortString());
                  return true;
               }
            }
         }
      } else {
         Z();
         return false;
      }
   }

   private static boolean Ã(MinecraftClient var0) {
      if (ƫ < 8 && ũ < 12) {
         Set var1 = P();
         if (var1.size() >= 4) {
            G("SCAFFOLD route island exhausted after " + var1.size() + " distinct stand failures");
            return !º && Y(var0);
         }

         Item var2 = W(var0);
         if (!(var2 instanceof BlockItem)) {
            return false;
         }

         Box var3 = var0.player.getBoundingBox();
         LinkedHashSet<BlockPos> var4 = new LinkedHashSet<>();
         int var5 = Ǘ.getX();
         int var6 = var5 + Ƨ.D - 1;
         int var7 = Ǘ.getZ();
         int var8 = var7 + Ƨ.F - 1;
         BlockPos var9 = U(var0);
         boolean var10 = F(var0, U);
         if (!var10) {
            for (int var11 = Ǘ.getY(); var11 < U.getY(); var11++) {
               var4.add(new BlockPos(U.getX(), var11, U.getZ()));
            }
         }

         A(var4);
         if (var10) {
            G("SCAFFOLD access stair required: support exists but every stand route failed");
         }

         boolean var33 = var9.getX() < var5 || var9.getX() > var6 || var9.getZ() < var7 || var9.getZ() > var8;
         if (U.getY() >= Ǘ.getY() + 2 && var9.getY() <= U.getY() && var33 && K(var0, var9) && D(var9) && L(var0, var9.down())) {
            BlockPos var12 = var9.down();
            Direction[] var13;
            int var14 = (var13 = Direction.values()).length;

            for (int var15 = 0; var15 < var14; var15++) {
               Direction var16 = var13[var15];
               if (var9.offset(var16).equals(var12)) {
                  Ɯ = var9;
                  H = var12;
                  Đ = var16.getOpposite();
                  Ƭ = A(var12, Đ);
                  õ = var9;
                  Ǟ = var2;
                  Ř = false;
                  Č = true;
                  ƨ = 0;
                  B(O());
                  G("SCAFFOLD preparing jump-place under player at " + Ɯ.toShortString());
                  return true;
               }
            }
         }

         Vec3d var34 = var0.player.getEntityPos();
         int var35 = s == Integer.MIN_VALUE ? Integer.MAX_VALUE : Math.abs(s - U.getX()) + Math.abs(r - U.getZ());
         if (s == Integer.MIN_VALUE || var35 > 10) {
            int var36 = Math.max(var5, Math.min(var6, U.getX()));
            int var38 = Math.max(var7, Math.min(var8, U.getZ()));
            int[][] var41 = new int[][]{
               {var5 - 1, var38, 0, var38 <= (var7 + var8) / 2 ? 1 : -1},
               {var6 + 1, var38, 0, var38 <= (var7 + var8) / 2 ? 1 : -1},
               {var36, var7 - 1, var36 <= (var5 + var6) / 2 ? 1 : -1, 0},
               {var36, var8 + 1, var36 <= (var5 + var6) / 2 ? 1 : -1, 0}
            };
            double var17 = Double.MAX_VALUE;
            int[][] var19 = var41;
            int var20 = var41.length;

            for (int var21 = 0; var21 < var20; var21++) {
               int[] var22 = var19[var21];
               double var23 = var22[0] - U.getX();
               double var25 = var22[1] - U.getZ();
               double var27 = var22[0] + 0.5 - var34.x;
               double var29 = var22[1] + 0.5 - var34.z;
               double var31 = (var23 * var23 + var25 * var25) * 4.0 + var27 * var27 + var29 * var29;
               if (var31 < var17) {
                  var17 = var31;
                  s = var22[0];
                  r = var22[1];
                  Ç = var22[2];
                  Ä = var22[3];
               }
            }

            G("SCAFFOLD fixed exterior stair anchor " + s + "," + Ǘ.getY() + "," + r);
         }

         int var37 = Math.max(1, U.getY() - Ǘ.getY() + 1);

         for (int var39 = 0; var39 < var37; var39++) {
            int var42 = s + Ç * var39;
            int var44 = r + Ä * var39;
            int var18 = Ǘ.getY() + var39;

            for (int var47 = Ǘ.getY(); var47 <= var18; var47++) {
               var4.add(new BlockPos(var42, var47, var44));
            }
         }

         for (BlockPos var40 : (Iterable<BlockPos>)(Iterable<?>)(var4)) {
            if (K(var0, var40) && D(var40) && !var3.intersects(new Box(var40))) {
               Direction[] var45;
               int var46 = (var45 = Direction.values()).length;

               for (int var48 = 0; var48 < var46; var48++) {
                  Direction var49 = var45[var48];
                  BlockPos var50 = var40.offset(var49);
                  if (!var50.equals(U) && L(var0, var50)) {
                     Direction var51 = var49.getOpposite();
                     Vec3d var52 = A(var50, var51);
                     BlockPos var24 = null;
                     Vec3d var53 = var0.player.getEyePos();
                     if (!var3.intersects(new Box(var40)) && var53.distanceTo(var52) <= 4.5 && A(var0, var53, var52, var50, var51)) {
                        var24 = U(var0);
                     }

                     if (var24 == null) {
                        var24 = A(var0, var40, var50, var51, var52);
                     }

                     if (var24 != null) {
                        BlockState var26 = var0.world.getBlockState(var50);
                        Ɯ = var40;
                        H = var50;
                        Đ = var51;
                        Ƭ = var52;
                        õ = var24;
                        Ǟ = var2;
                        Ř = A(var0, var50, var26);
                        ƨ = 0;
                        ƣ = Double.MAX_VALUE;
                        q = 0;
                        Í.clear();
                        ǀ = 0;
                        Ŏ = Long.MIN_VALUE;
                        B(O());
                        G("SCAFFOLD planned " + var40.toShortString() + " walk=" + var24.toShortString() + " for hanging target " + U.toShortString());
                        return true;
                     }
                  }
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean A(MinecraftClient var0) {
      if (var0 != null && var0.player != null && var0.world != null && Ǘ != null && Ƨ != null && !ª) {
         if (C(var0, U(var0), null, null)) {
            G("ESCAPE BREAK declined: a walkable route out still exists");
            return false;
         }

         BlockPos var1 = U(var0);
         Vec3d var2 = var0.player.getEyePos();
         Direction[] var3 = new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST};
         BlockPos var4 = null;
         int[] var5 = null;
         double var6 = Double.MAX_VALUE;
         int var8 = Math.max(var1.getY(), Ǘ.getY() + 1);
         int[] var9;
         int var10 = (var9 = new int[]{0, 1}).length;

         for (int var11 = 0; var11 < var10; var11++) {
            int var12 = var9[var11];
            BlockPos var13 = new BlockPos(var1.getX(), var8 + var12, var1.getZ());
            Direction[] var14 = var3;
            int var15 = var3.length;

            for (int var16 = 0; var16 < var15; var16++) {
               Direction var17 = var14[var16];
               BlockPos var18 = var13.offset(var17);
               int var19 = var18.getX() - Ǘ.getX();
               int var20 = var18.getY() - Ǘ.getY();
               int var21 = var18.getZ() - Ǘ.getZ();
               if (var19 >= 0 && var19 < Ƨ.D && var20 >= 0 && var20 < Ƨ.Q && var21 >= 0 && var21 < Ƨ.F && var20 > 0) {
                  BlockState var22 = Ƨ.G(var19, var20, var21);
                  BlockState var23 = var0.world.getBlockState(var18);
                  if (E(var22) && var23 != null && !var23.isAir() && !var23.isReplaceable()) {
                     Vec3d var24 = Vec3d.ofCenter(var18);
                     double var25 = var2.distanceTo(var24);
                     if (!(var25 > 4.5) && A(var0, var2, var24, var18) && var25 < var6) {
                        var6 = var25;
                        var4 = var18;
                        var5 = new int[]{var19, var20, var21};
                     }
                  }
               }
            }
         }

         if (var4 == null) {
            return false;
         }

         º(var0);
         Ǔ.clear();
         BlockPos var27 = var4.getY() == var8 ? var4.up() : var4.down();
         if (var27.getY() >= var8 && var27.getY() <= var8 + 1 && var27.getY() > Ǘ.getY() && H(var27)) {
            BlockState var28 = var0.world.getBlockState(var27);
            if (var28 != null && !var28.isAir() && !var28.isReplaceable()) {
               Ǔ.add(var27);
            }
         }

         K = var5;
         U = var4;
         Ą.clear();
         ¢ = null;
         Ǎ = 0;
         ª = true;
         Œ = false;
         N();
         B();
         G("ESCAPE BREAK opening " + (Ǔ.size() + 1) + " block(s) for a walk-through at " + var4.toShortString());
         A(AutoBuildController.BuildPhase.BREAK_WRONG);
         return true;
      } else {
         return false;
      }
   }

   private static boolean Y(MinecraftClient var0) {
      º = true;
      ŏ = Double.MAX_VALUE;
      ä = 0;
      BlockPos var1 = U(var0);
      if (ģ >= 2) {
         G("ESCAPE local recovery exhausted; escalating to water");
         return false;
      }

      long var2 = U == null ? Long.MIN_VALUE : U.asLong();
      Set var4 = Ġ.computeIfAbsent(var2, var0x -> new LinkedHashSet<>());
      var4.add(var1.asLong());
      ð.add(var1.asLong());
      int var5 = Ǘ.getX();
      int var6 = var5 + Ƨ.D - 1;
      int var7 = Ǘ.getZ();
      int var8 = var7 + Ƨ.F - 1;
      BlockPos var9 = null;
      double var10 = Double.MAX_VALUE;
      int[][] var12 = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
      boolean var13 = K(var0, var1.up(2));
      int[][] var14 = var12;
      int var15 = var12.length;

      for (int var16 = 0; var16 < var15; var16++) {
         int[] var17 = var14[var16];
         int[] var18;
         int var19 = (var18 = new int[]{0, 1, -1}).length;

         for (int var20 = 0; var20 < var19; var20++) {
            int var21 = var18[var20];
            if (var21 != 1 || var13) {
               BlockPos var22 = new BlockPos(var1.getX() + var17[0], var1.getY() + var21, var1.getZ() + var17[1]);
               long var23 = var22.asLong();
               if (!var4.contains(var23) && !ð.contains(var23) && I(var0, var22)) {
                  int var25 = var22.getX();
                  int var26 = var22.getZ();
                  int var27 = U == null ? 0 : Math.abs(var25 - U.getX()) + Math.abs(var26 - U.getZ());
                  boolean var28 = var25 < var5 || var25 > var6 || var26 < var7 || var26 > var8;
                  double var29 = var27 * 0.15 + Math.abs(var21) * 0.5;
                  if (var21 == 1) {
                     var29 -= 300.0;
                  }

                  if (N(var0, var22)) {
                     var29 -= 100.0;
                  } else if (var28) {
                     var29 += 80.0;
                  } else {
                     var29 -= 10.0;
                  }

                  if (var29 < var10) {
                     var10 = var29;
                     var9 = var22;
                  }
               }
            }
         }
      }

      if (var9 == null) {
         var14 = var12;
         var15 = var12.length;

         for (int var33 = 0; var33 < var15; var33++) {
            int[] var34 = var14[var33];
            BlockPos var35 = new BlockPos(var1.getX() + var34[0], var1.getY(), var1.getZ() + var34[1]);
            if (!var4.contains(var35.asLong()) && !ð.contains(var35.asLong()) && K(var0, var35) && K(var0, var35.up())) {
               Box var36 = A(var35);
               if (A(var0, var36, null)) {
                  var9 = var35;
                  break;
               }
            }
         }
      }

      if (var9 == null) {
         return false;
      }

      var4.add(var9.asLong());
      ð.add(var9.asLong());
      ģ++;
      È = var9.getX() + 0.5;
      Æ = var9.getY();
      Å = var9.getZ() + 0.5;
      ƚ = 18;
      ŏ = Double.MAX_VALUE;
      ä = 0;
      X();
      B(4995410359482667860L ^ var9.asLong());
      G("ESCAPE committed " + (var9.getY() > var1.getY() ? "jump-up " : "cardinal step ") + var9.toShortString());
      return true;
   }

   private static boolean Û(MinecraftClient var0) {
      Vec3d var1 = var0.player.getEntityPos();
      double var2 = È - var1.x;
      double var4 = Å - var1.z;
      double var6 = Math.sqrt(var2 * var2 + var4 * var4);
      if (var6 <= 0.42 && Math.abs(Æ - var1.y) <= 0.75) {
         ƚ = 0;
         P().clear();
         Ą.clear();
         ¢ = null;
         Í.clear();
         Ŏ = Long.MIN_VALUE;
         º(var0);
         G("ESCAPE completed cardinal step");
         return true;
      }

      if (--ƚ <= 0) {
         º(var0);
         return false;
      }

      boolean var8 = A(var0, È, Å, var6, Æ - var1.y);
      if (!var8) {
         º(var0);
         return false;
      }

      if (var6 + 0.025 < ŏ) {
         ŏ = var6;
         ä = 0;
         ű = Ņ;
      } else {
         ä++;
      }

      if (ä >= 10) {
         º(var0);
         return false;
      }

      if (ä >= 4 && var0.player.isOnGround()) {
         var0.options.jumpKey.setPressed(true);
      }

      return true;
   }

   private static boolean A(MinecraftClient var0, AutoBuildController.BuildPhase var1) {
      return A(var0, var1, Ë(var0));
   }

   private static boolean O(MinecraftClient var0) {
      if (var0 != null
         && var0.player != null
         && Ǘ != null
         && Ƨ != null
         && Ǣ > 0
         && Ã != AutoBuildController.BuildPhase.RESTOCK
         && Ã != AutoBuildController.BuildPhase.BREAK_WRONG
         && Ã != AutoBuildController.BuildPhase.CLEANUP
         && Ã != AutoBuildController.BuildPhase.FINAL_VERIFY) {
         ClientPlayerEntity var1 = var0.player;
         if (Ĭ) {
            double var5 = var1.getEntityPos().y;
            if (var5 >= Ś - 0.2 && var1.isOnGround()) {
               ŋ = AutoBuildController.WaterPhase.STABILIZING;
               h(var0);
               boolean var4 = ǯ && á != null && D(var0.world.getBlockState(á));
               if (!var4) {
                  if (++ī >= 2) {
                     È(var0);
                  }

                  return true;
               } else {
                  if (Ã == AutoBuildController.BuildPhase.WATER_PICKUP) {
                     ŋ = AutoBuildController.WaterPhase.WATER;
                     return false;
                  }

                  if (++ī >= 2) {
                     B();
                     h = -1000;
                     G("RECOVERY_REACHED_HEIGHT sourcePending=true; retrieving water");
                     A(AutoBuildController.BuildPhase.WATER_PICKUP);
                  }

                  return true;
               }
            } else {
               ī = 0;
               if (D()
                  && Ã != AutoBuildController.BuildPhase.LAYER_ACCESS
                  && Ã != AutoBuildController.BuildPhase.WATER_PLACE
                  && Ã != AutoBuildController.BuildPhase.WATER_SWIM
                  && Ã != AutoBuildController.BuildPhase.WATER_PICKUP) {
                  return false;
               } else if (Ã == AutoBuildController.BuildPhase.WATER_PLACE
                  || Ã == AutoBuildController.BuildPhase.WATER_SWIM
                  || Ã == AutoBuildController.BuildPhase.WATER_PICKUP) {
                  ŋ = AutoBuildController.WaterPhase.WATER;
                  return false;
               } else if (Ã == AutoBuildController.BuildPhase.LAYER_ACCESS) {
                  ŋ = AutoBuildController.WaterPhase.NORMAL_PATH;
                  return false;
               } else if (!var1.isOnGround()) {
                  h(var0);
                  ů = "settle-emergency-fall";
                  return true;
               } else {
                  A(var0, Ǣ - 1, false);
                  return true;
               }
            }
         } else if (Ã != AutoBuildController.BuildPhase.WATER_PLACE
            && Ã != AutoBuildController.BuildPhase.WATER_SWIM
            && Ã != AutoBuildController.BuildPhase.WATER_PICKUP
            && Ã != AutoBuildController.BuildPhase.LAYER_ACCESS) {
            int var2 = H();
            double var3 = var2 - var1.getEntityPos().y;
            if (var3 < 1.75) {
               return false;
            } else if (T(var0)) {
               return false;
            } else {
               Ĭ = true;
               ŋ = AutoBuildController.WaterPhase.DETECTED;
               Ś = var2;
               ŝ = Ņ;
               ī = 0;
               Ł = var1.getEntityPos().y;
               Ǽ = -1;
               Ŧ = 0;
               ǯ = false;
               Ū = false;
               ǖ = -1;
               G("FALL_DETECTED currentY=" + String.format(Locale.ROOT, "%.2f", Ł) + " workingY=" + Ś + " deficit=" + String.format(Locale.ROOT, "%.2f", var3));
               B("FALL_DETECTED", "currentY", Double.toString(Ł), "workingY", Integer.toString(Ś), "deficit", Double.toString(var3));
               G("RECOVERY_STARTED goalY=" + Ś + " cluster=" + Long.toUnsignedString(c));
               B("RECOVERY_STARTED", "goalY", Integer.toString(Ś), "cluster", Long.toUnsignedString(c));
               if (!var1.isOnGround()) {
                  h(var0);
                  ů = "settle-emergency-fall";
                  return true;
               } else {
                  ů = "recover-grounded-fall";
                  A(var0, Ǣ - 1, false);
                  return true;
               }
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void È(MinecraftClient var0) {
      double var1 = var0.player.getEntityPos().y;
      G("RECOVERY_REACHED_HEIGHT currentY=" + String.format(Locale.ROOT, "%.2f", var1) + " goalY=" + Ś);
      B("RECOVERY_REACHED_HEIGHT", "currentY", Double.toString(var1), "goalY", Integer.toString(Ś));
      G("RECOVERY_COMPLETE currentY=" + String.format(Locale.ROOT, "%.2f", var1) + " elapsedTicks=" + (Ņ - ŝ));
      B("RECOVERY_COMPLETE", "currentY", Double.toString(var1), "elapsedTicks", Integer.toString(Ņ - ŝ));
      if (Ū && ǯ) {
         G("WATER_RECOVERY_COMPLETE currentY=" + String.format(Locale.ROOT, "%.2f", var1) + " elapsedTicks=" + (Ņ - ǖ));
         B("WATER_RECOVERY_COMPLETE", "currentY", Double.toString(var1), "elapsedTicks", Integer.toString(Ņ - ǖ));
      }

      Ū = false;
      ǖ = -1;
      Ĭ = false;
      ŋ = AutoBuildController.WaterPhase.IDLE;
      Ś = Integer.MIN_VALUE;
      ī = 0;
      Ǽ = -1;
      Ŧ = 0;
      ǯ = false;
      I();
      B();
      ŷ = false;
      ı = null;
      Í.clear();
      ǀ = 0;
      ƪ.clear();
      L.clear();
      v(var0);
      A(AutoBuildController.BuildPhase.TARGET);
   }

   private static void Þ(MinecraftClient var0) {
      if (var0 != null && var0.player != null && Ǘ != null && Ƨ != null) {
         if (Ƶ == Integer.MIN_VALUE) {
            Ƶ = Ǘ.getY();
         }

         if (var0.player.isOnGround()) {
            BlockPos var1 = U(var0);
            int var2 = var1.getY() - Ǘ.getY() - 1;
            if (var2 >= 0 && var2 < Ƨ.Q && A(var0, var1, var2, false) && var1.getY() > Ƶ) {
               int var3 = Ƶ;
               Ƶ = var1.getY();
               G("WORKING_SURFACE_Y old=" + var3 + " new=" + Ƶ + " supportLayer=" + var2);
               B("WORKING_SURFACE_Y", "old", Integer.toString(var3), "new", Integer.toString(Ƶ), "supportLayer", Integer.toString(var2));
            }
         }
      }
   }

   private static boolean T(MinecraftClient var0) {
      return var0 != null && var0.player != null && U != null && ¢ != null && Ƶ != Integer.MIN_VALUE && ¢.C.getY() < Ƶ
         ? var0.player.getEntityPos().y >= ¢.C.getY() - 0.35
         : false;
   }

   private static int H() {
      if (Ǘ == null) {
         return Integer.MIN_VALUE;
      }

      if (Ĭ && Ś != Integer.MIN_VALUE) {
         return Ś;
      }

      int var0 = Ƶ == Integer.MIN_VALUE ? Ǘ.getY() : Ƶ;
      if (Ã == AutoBuildController.BuildPhase.LAYER_ACCESS && Ę >= 0) {
         var0 = Math.max(var0, Ǘ.getY() + Ę + 1);
      }

      return var0;
   }

   private static boolean Ë(MinecraftClient var0) {
      return var0 != null && var0.player != null && U != null ? U.getY() > U(var0).getY() + 1 : false;
   }

   private static boolean g(MinecraftClient var0) {
      if (var0 != null && var0.player != null && Ǘ != null && Ĭ && !ǯ && var0.player.isOnGround()) {
         double var1 = H() - var0.player.getEntityPos().y;
         if (var1 < 1.75) {
            G("WATER ESCAPE declined: normal traversal covers height deficit=" + String.format(Locale.ROOT, "%.2f", var1));
            return false;
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   private static boolean A(MinecraftClient var0, AutoBuildController.BuildPhase var1, boolean var2) {
      if (var0 != null && var0.player != null && á == null) {
         if (!g(var0)) {
            return false;
         }

         if (!var2 && C(var0, U(var0), null, null)) {
            G("WATER ESCAPE declined: a walkable route out still exists");
            return false;
         }

         if (t >= 2) {
            G("WATER ESCAPE exhausted for current target; using physical opening fallback");
            return false;
         }

         if (A(var0, Items.WATER_BUCKET, 0, 35) < 0) {
            G("WATER ESCAPE unavailable: no water bucket in inventory slots 0-35");
            return false;
         }

         BlockPos var3 = U(var0);
         int var4 = var2 ? Math.max(var3.getY() + 1, H()) : var3.getY() + 1;
         Vec3d var5 = var0.player.getEyePos();
         BlockPos var6 = null;
         BlockPos var7 = null;
         BlockPos var8 = null;
         Direction var9 = null;
         Vec3d var10 = null;
         double var11 = Double.MAX_VALUE;
         int var13 = 0;
         int var14 = 0;
         int var15 = 0;
         int var16 = 0;
         int var17 = 0;

         for (int var18 = -3; var18 <= 3; var18++) {
            for (int var19 = -3; var19 <= 3; var19++) {
               int var20 = Math.abs(var18) + Math.abs(var19);
               if (var20 <= 3) {
                  for (int var21 = 4; var21 >= 1; var21--) {
                     BlockPos var22 = new BlockPos(var3.getX() + var18, var3.getY() + var21, var3.getZ() + var19);
                     if (K(var0, var22) && !D(var0.world.getBlockState(var22)) && !ť.contains(var22.asLong())) {
                        var13++;
                        Direction[] var23;
                        int var24 = (var23 = Direction.values()).length;

                        for (int var25 = 0; var25 < var24; var25++) {
                           Direction var26 = var23[var25];
                           if (var26.getOffsetY() <= 0) {
                              BlockPos var27 = var22.offset(var26);
                              if (L(var0, var27) && var0.world.getBlockEntity(var27) == null) {
                                 boolean var28 = var26.getOffsetY() == 0;
                                 int var29 = var28 ? var27.getY() + 1 : var22.getY();
                                 if (!var2 || var29 >= var4) {
                                    if (var28) {
                                       BlockPos var30 = var27.up();
                                       if (!K(var0, var30) || !K(var0, var30.up()) || !A(var0, A(var30), null)) {
                                          continue;
                                       }
                                    }

                                    var14++;
                                    Direction var35 = var26.getOpposite();
                                    Vec3d var31 = A(var27, var35);
                                    if (!(var5.distanceTo(var31) > 4.5) && A(var0, var5, var31, var27, var35)) {
                                       var15++;
                                       BlockPos var32 = B(var0, var3, var22);
                                       if (var32 != null) {
                                          var16++;
                                          if (B(var0, var3, var22, var32)) {
                                             var17++;
                                             double var33 = var20 * 40.0 - var21 * 10.0;
                                             if (var28) {
                                                var33 += 2.0;
                                             }

                                             if (var32.equals(var22)) {
                                                var33 -= 8.0;
                                             }

                                             if (var33 < var11) {
                                                var11 = var33;
                                                var6 = var22;
                                                var7 = var27;
                                                var8 = var32;
                                                var9 = var35;
                                                var10 = var31;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         if (var6 == null) {
            if (!ť.isEmpty()) {
               G("WATER ESCAPE exhausted " + ť.size() + " failed source(s); allowing a fresh server-world rescan");
               ť.clear();
            }

            G(
               "WATER ESCAPE unavailable: no dry reachable source/support above "
                  + var3.toShortString()
                  + " sources="
                  + var13
                  + " supports="
                  + var14
                  + " visible="
                  + var15
                  + " climbs="
                  + var16
                  + " safe="
                  + var17
            );
            return false;
         } else {
            á = var6;
            ƛ = var7;
            à = var8;
            B = var9;
            Ư = var10;
            ŧ = false;
            h = -1000;
            P = var0.player.getEntityPos().y;
            ţ = P;
            F = var4;
            ă = 0;
            ƴ = 0;
            n = false;
            Ƹ = 0;
            ŭ = var1;
            º(var0);
            B();
            G("WATER ESCAPE planned source=" + var6.toShortString() + " support=" + var7.toShortString() + " climb=" + var8.toShortString() + " goalY=" + F);
            if (!Ū) {
               Ū = true;
               ǖ = Ņ;
               G("WATER_RECOVERY_START source=" + var6.toShortString() + " goalY=" + F);
               B("WATER_RECOVERY_START", "source", var6.toShortString(), "goalY", Integer.toString(F));
            }

            A(AutoBuildController.BuildPhase.WATER_PLACE);
            return true;
         }
      } else {
         return false;
      }
   }

   private static boolean C(MinecraftClient var0, BlockPos var1, BlockPos var2) {
      int var3 = Integer.signum(var2.getX() - var1.getX());
      int var4 = Integer.signum(var2.getZ() - var1.getZ());

      for (int var5 = var1.getY(); var5 <= var2.getY(); var5++) {
         BlockPos var6 = new BlockPos(var2.getX(), var5, var2.getZ());
         if (!K(var0, var6)) {
            return false;
         }

         if ((var3 != 0 || var4 != 0) && var5 <= var1.getY() + 1) {
            BlockPos var7 = new BlockPos(var1.getX() + var3, var5, var1.getZ() + var4);
            if (!K(var0, var7)) {
               return false;
            }
         }
      }

      return true;
   }

   private static BlockPos B(MinecraftClient var0, BlockPos var1, BlockPos var2) {
      int var3 = Math.abs(var2.getX() - var1.getX());
      int var4 = Math.abs(var2.getZ() - var1.getZ());
      if (var3 + var4 == 1) {
         boolean var5 = true;

         for (int var6 = var1.getY(); var6 <= var2.getY(); var6++) {
            if (!K(var0, new BlockPos(var1.getX(), var6, var1.getZ()))) {
               var5 = false;
               break;
            }
         }

         if (var5) {
            return new BlockPos(var1.getX(), var2.getY(), var1.getZ());
         }
      }

      BlockPos var14 = null;
      int var15 = Integer.MAX_VALUE;
      ArrayList var7 = new ArrayList();
      var7.add(var2);
      Direction[] var8;
      int var9 = (var8 = new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST}).length;

      for (int var10 = 0; var10 < var9; var10++) {
         Direction var11 = var8[var10];
         var7.add(var2.offset(var11));
      }

      for (BlockPos var16 : (Iterable<BlockPos>)(Iterable<?>)(var7)) {
         boolean var12 = true;

         for (int var13 = var1.getY(); var13 <= var2.getY(); var13++) {
            if (!K(var0, new BlockPos(var16.getX(), var13, var16.getZ()))) {
               var12 = false;
               break;
            }
         }

         if (var12 && A(var0, var1, new BlockPos(var16.getX(), var1.getY(), var16.getZ()))) {
            int var18 = Math.abs(var16.getX() - var1.getX()) + Math.abs(var16.getZ() - var1.getZ());
            if (var18 < var15) {
               var15 = var18;
               var14 = var16;
            }
         }
      }

      return var14;
   }

   private static boolean A(MinecraftClient var0, BlockPos var1, BlockPos var2) {
      BlockPos var3 = new BlockPos(var1.getX(), var1.getY(), var1.getZ());
      BlockPos var4 = new BlockPos(var2.getX(), var1.getY(), var2.getZ());
      ArrayDeque var5 = new ArrayDeque();
      LinkedHashMap var6 = new LinkedHashMap();
      var5.add(var3);
      var6.put(var3.asLong(), 0);

      while (!var5.isEmpty()) {
         BlockPos var7 = (BlockPos)var5.removeFirst();
         int var8 = (Integer)var6.get(var7.asLong());
         if (var7.equals(var4)) {
            return true;
         }

         if (var8 < 6) {
            Direction[] var9;
            int var10 = (var9 = new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST}).length;

            for (int var11 = 0; var11 < var10; var11++) {
               Direction var12 = var9[var11];
               BlockPos var13 = var7.offset(var12);
               if (Math.abs(var13.getX() - var3.getX()) + Math.abs(var13.getZ() - var3.getZ()) <= 6
                  && !var6.containsKey(var13.asLong())
                  && K(var0, var13)
                  && K(var0, var13.up())) {
                  var6.put(var13.asLong(), var8 + 1);
                  var5.addLast(var13);
               }
            }
         }
      }

      return false;
   }

   private static boolean B(MinecraftClient var0, BlockPos var1, BlockPos var2, BlockPos var3) {
      LinkedHashSet var4 = new LinkedHashSet();

      for (int var5 = var1.getY(); var5 <= var2.getY(); var5++) {
         BlockPos[] var6;
         int var7 = (var6 = new BlockPos[]{var2, var3}).length;

         for (int var8 = 0; var8 < var7; var8++) {
            BlockPos var9 = var6[var8];
            BlockPos var10 = new BlockPos(var9.getX(), var5, var9.getZ());
            var4.add(var10);
            Direction[] var11;
            int var12 = (var11 = new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST}).length;

            for (int var13 = 0; var13 < var12; var13++) {
               Direction var14 = var11[var13];
               var4.add(var10.offset(var14));
            }
         }
      }

      for (BlockPos var15 : (Iterable<BlockPos>)(Iterable<?>)(var4)) {
         BlockState var17 = var0.world.getBlockState(var15);
         if (var17 != null && !var17.isAir()) {
            Item var18 = var17.getBlock().asItem();
            String var19 = String.valueOf(var18);
            if (var19.contains("redstone")
               || var19.contains("repeater")
               || var19.contains("comparator")
               || var19.contains("rail")
               || var19.contains("torch")
               || var19.contains("button")
               || var19.contains("lever")
               || var19.contains("tripwire")
               || var19.contains("lichen")) {
               return false;
            }
         }
      }

      return true;
   }

   private static void P(MinecraftClient var0) {
      º(var0);
      if (á == null || ƛ == null || à == null || B == null || Ư == null) {
         I();
         B("water escape lost its placement plan");
      } else if (D(var0.world.getBlockState(á))) {
         ţ = var0.player.getEntityPos().y;
         ă = 0;
         G("WATER ESCAPE source confirmed; swimming from y=" + String.format(Locale.ROOT, "%.2f", P));
         A(AutoBuildController.BuildPhase.WATER_SWIM);
      } else if (!ŧ) {
         AutoBuildController.PlacementReadiness var1 = E(var0, Items.WATER_BUCKET);
         if (var1 != AutoBuildController.PlacementReadiness.WAITING) {
            if (var1 != AutoBuildController.PlacementReadiness.READY) {
               I();
               B("water bucket became unavailable during escape");
            } else if (Math.abs(var0.player.getEntityPos().y - P) > 0.2) {
               A(var0, "player settled after bucket selection", false);
            } else if (K(var0, á)
               && L(var0, ƛ)
               && var0.world.getBlockEntity(ƛ) == null
               && !(var0.player.getEyePos().distanceTo(Ư) > 4.5)
               && A(var0, var0.player.getEyePos(), Ư, ƛ, B)) {
               AutoBuildController.State6 var2 = new AutoBuildController.State6(á, ƛ, B, Ư, 0.0, false);
               if (!H(var0, var2)) {
                  B(var0.player, Ư);
               } else {
                  try {
                     ActionResult var3 = var0.interactionManager.interactItem(var0.player, Hand.MAIN_HAND);
                     if (!var3.isAccepted()) {
                        I();
                        B("vanilla rejected emergency water placement");
                        return;
                     }

                     var0.player.swingHand(Hand.MAIN_HAND);
                     ŧ = true;
                     Ų = true;
                     ǯ = true;
                     h = Ņ;
                  } catch (Throwable var4) {
                     I();
                     B("emergency water placement threw " + var4.getClass().getSimpleName());
                  }
               }
            } else {
               A(var0, "support/reach/line-of-sight changed", true);
            }
         }
      }
   }

   private static void z(MinecraftClient var0) {
      º(var0);
      if (á == null) {
         e(var0);
      } else if (!D(var0.world.getBlockState(á))) {
         B();
         A(AutoBuildController.BuildPhase.WATER_PICKUP);
      } else {
         Vec3d var1 = var0.player.getEntityPos();
         boolean var2 = ƛ.getY() == á.getY();
         boolean var3 = var1.y >= á.getY() - 0.2;
         BlockPos var4 = var2 && var3 ? ƛ.up() : (var3 ? á : à);
         double var5 = var4.getX() + 0.5;
         double var7 = var4.getZ() + 0.5;
         double var9 = var5 - var1.x;
         double var11 = var7 - var1.z;
         double var13 = Math.sqrt(var9 * var9 + var11 * var11);
         if (var13 > 0.32) {
            A(var0, var5, var7, var13, á.getY() - var1.y);
         }

         var0.options.jumpKey.setPressed(true);
         if (var1.y > ţ + 0.025) {
            ţ = var1.y;
            ă = 0;
         } else if (var0.player.isTouchingWater() || Ņ - h > 20) {
            ă++;
         }

         double var15 = var2 ? ƛ.getY() + 0.78 : Math.max(P + 0.85, á.getY() - 0.15);
         if (F != Integer.MIN_VALUE) {
            var15 = Math.max(var15, F - 0.2);
         }

         BlockPos var17 = var2 ? ƛ.up() : á;
         double var18 = var17.getX() + 0.5 - var1.x;
         double var20 = var17.getZ() + 0.5 - var1.z;
         double var22 = Math.sqrt(var18 * var18 + var20 * var20);
         boolean var24 = !var2 || var0.player.isOnGround();
         if (var1.y >= var15 && var22 <= 0.52 && var24 && L(var0, ƛ)) {
            Ƹ++;
         } else {
            Ƹ = 0;
         }

         if (Ƹ >= 3) {
            n = true;
         }

         if (n) {
            G("WATER ESCAPE climb confirmed at y=" + String.format(Locale.ROOT, "%.2f", var1.y) + "; retrieving source");
            º(var0);
            B();
            h = -1000;
            A(AutoBuildController.BuildPhase.WATER_PICKUP);
         } else if (ă >= 35) {
            G("WATER ESCAPE column made no upward progress; retrieving and replanning");
            º(var0);
            B();
            h = -1000;
            A(AutoBuildController.BuildPhase.WATER_PICKUP);
         }
      }
   }

   private static void I(MinecraftClient var0) {
      º(var0);
      if (á != null && D(var0.world.getBlockState(á))) {
         AutoBuildController.PlacementReadiness var1 = E(var0, Items.BUCKET);
         if (var1 != AutoBuildController.PlacementReadiness.WAITING) {
            if (var1 != AutoBuildController.PlacementReadiness.READY) {
               ƴ++;
               B();
            } else {
               Vec3d var2 = Vec3d.ofCenter(á);
               if (var0.player.getEyePos().distanceTo(var2) > 4.5) {
                  if (++ƴ >= 8) {
                     n = false;
                     Ƹ = 0;
                     ă = 0;
                     h = Ņ;
                     B();
                     A(AutoBuildController.BuildPhase.WATER_SWIM);
                  } else {
                     var0.options.jumpKey.setPressed(true);
                  }
               } else if (!D(var0, á)) {
                  B(var0.player, var2);
               } else if (Ņ - h >= 5) {
                  try {
                     ActionResult var3 = var0.interactionManager.interactItem(var0.player, Hand.MAIN_HAND);
                     if (var3.isAccepted()) {
                        var0.player.swingHand(Hand.MAIN_HAND);
                        h = Ņ;
                        ƴ++;
                     }
                  } catch (Throwable var4) {
                     ƴ++;
                  }
               }
            }
         }
      } else {
         G("WATER_RECOVERED source=" + (á == null ? "none" : á.toShortString()));
         B("WATER_RECOVERED", "source", á == null ? "none" : á.toShortString());
         e(var0);
      }
   }

   private static boolean D(MinecraftClient var0, BlockPos var1) {
      ClientPlayerEntity var2 = var0.player;
      Vec3d var3 = var2.getEyePos();
      double var4 = Math.toRadians(var2.getYaw());
      double var6 = Math.toRadians(var2.getPitch());
      double var8 = Math.cos(var6);
      Vec3d var10 = new Vec3d(var3.x - Math.sin(var4) * var8 * 4.5, var3.y - Math.sin(var6) * 4.5, var3.z + Math.cos(var4) * var8 * 4.5);
      RaycastContext var11 = new RaycastContext(var3, var10, ShapeType.COLLIDER, FluidHandling.SOURCE_ONLY, var2);
      BlockHitResult var12 = var0.world.raycast(var11);
      return var12 != null && var1.equals(var12.getBlockPos());
   }

   private static void e(MinecraftClient var0) {
      AutoBuildController.BuildPhase var1 = ŭ;
      BlockPos var2 = á;
      boolean var3 = n;
      I();
      B();
      º(var0);
      Ą.clear();
      ¢ = null;
      Í.clear();
      ǀ = 0;
      Ŏ = Long.MIN_VALUE;
      Ċ = true;
      if (var3) {
         long var4 = U == null ? Long.MIN_VALUE : U.asLong();
         ć.remove(var4);
         Ǭ.remove(var4);
         Ġ.remove(var4);
         ð.clear();
         ģ = 0;
      }

      ħ = var3 ? 0 : ħ + 1;
      ı = null;
      if (var3) {
         ť.clear();
         t = 0;
      } else if (var2 != null) {
         ť.add(var2.asLong());
         t++;
      }

      C(var0.player.getEntityPos());
      A(
         var1 == AutoBuildController.BuildPhase.LAYER_ACCESS
            ? AutoBuildController.BuildPhase.LAYER_ACCESS
            : (d() ? AutoBuildController.BuildPhase.POSITION : AutoBuildController.BuildPhase.TARGET)
      );
   }

   private static void A(MinecraftClient var0, String var1, boolean var2) {
      AutoBuildController.BuildPhase var3 = ŭ;
      BlockPos var4 = á;
      if (var2 && var4 != null) {
         ť.add(var4.asLong());
      }

      I();
      B();
      º(var0);
      if (A(var0, var3)) {
         G("WATER ESCAPE replanned: " + var1);
      } else {
         G("WATER ESCAPE replan unavailable: " + var1);
         A(
            var3 == AutoBuildController.BuildPhase.LAYER_ACCESS
               ? AutoBuildController.BuildPhase.LAYER_ACCESS
               : (d() ? AutoBuildController.BuildPhase.POSITION : AutoBuildController.BuildPhase.TARGET)
         );
      }
   }

   private static void I() {
      á = null;
      ƛ = null;
      à = null;
      B = null;
      Ư = null;
      ŧ = false;
      h = -1000;
      ţ = 0.0;
      P = 0.0;
      F = Integer.MIN_VALUE;
      ă = 0;
      ƴ = 0;
      ŭ = AutoBuildController.BuildPhase.POSITION;
      n = false;
      Ƹ = 0;
   }

   private static boolean n(MinecraftClient var0) {
      if (var0 != null && var0.player != null && Ɯ != null && H != null && Đ != null && Ƭ != null) {
         Box var1 = var0.player.getBoundingBox();
         Vec3d var2 = var0.player.getEyePos();
         return A(var0, var1, Ɯ) && var2.distanceTo(Ƭ) <= 4.5 && A(var0, var2, Ƭ, H, Đ);
      } else {
         return false;
      }
   }

   private static BlockPos A(MinecraftClient var0, BlockPos var1, BlockPos var2, Direction var3, Vec3d var4) {
      Vec3d var5 = var0.player.getEyePos();
      BlockPos var6 = U(var0);
      Set var7 = P();
      if (var7.size() >= 4) {
         return null;
      }

      if (!var7.contains(var6.asLong()) && A(var0, var0.player.getBoundingBox(), var1) && var5.distanceTo(var4) <= 4.5 && A(var0, var5, var4, var2, var3)) {
         return U(var0);
      }

      Vec3d var8 = var0.player.getEntityPos();
      ArrayList var9 = new ArrayList<>(A(var1, var2));
      var9.sort(Comparator.comparingDouble((BlockPos var1x) -> var8.distanceTo(Vec3d.ofCenter(var1x))));

      for (BlockPos var10 : (Iterable<BlockPos>)(Iterable<?>)(var9)) {
         if (!var7.contains(var10.asLong()) && E(var0, var10) && A(var0, A(var10), var1)) {
            Vec3d var12 = new Vec3d(var10.getX() + 0.5, var10.getY() + 1.62, var10.getZ() + 0.5);
            if (!(var12.distanceTo(var4) > 4.5) && A(var0, var12, var4, var2, var3)) {
               if (K(var0, var6, var10)) {
                  Í.clear();
                  ǀ = 0;
                  Ŏ = Long.MIN_VALUE;
                  return var10;
               }

               if (Ń) {
                  return null;
               }

               var7.add(var10.asLong());
               if (var7.size() >= 4) {
                  break;
               }
            }
         }
      }

      Í.clear();
      ǀ = 0;
      Ŏ = Long.MIN_VALUE;
      return null;
   }

   private static Item W(MinecraftClient var0) {
      PlayerInventory var1 = var0.player.getInventory();

      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = var1.getStack(var2);
         if (var3 != null && !var3.isEmpty() && C(var3.getItem()) && A(var1, var3.getItem()) > D(var0, var3.getItem())) {
            return var3.getItem();
         }
      }

      return null;
   }

   private static int A(PlayerInventory var0, Item var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         ItemStack var4 = var0.getStack(var3);
         if (A(var4, var1)) {
            var2 += var4.getCount();
         }
      }

      return var2;
   }

   private static int D(MinecraftClient var0, Item var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < Ƨ.Q; var3++) {
         if (Ƨ.A[var3] != null) {
            for (int var4 = 0; var4 < Ƨ.F; var4++) {
               if (Ƨ.A[var3][var4] != null) {
                  for (int var5 = 0; var5 < Ƨ.D; var5++) {
                     int[] var6 = new int[]{var5, var3, var4};
                     if (H(var6) == var1) {
                        BlockPos var7 = Ǘ.add(var5, var3, var4);
                        if (!C(var0.world.getBlockState(var7), Ƨ.A[var3][var4][var5])) {
                           var2++;
                        }
                     }
                  }
               }
            }
         }
      }

      return var2;
   }

   private static boolean C(Item var0) {
      if (var0 instanceof BlockItem var1) {
         if (!(var1.getBlock() instanceof BlockEntityProvider) && !(var1.getBlock() instanceof FallingBlock)) {
            BlockState var2 = var1.getBlock().getDefaultState();
            return var2 != null && !var2.isAir() && !var2.isReplaceable() && var2.getEntries().isEmpty();
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean D(BlockPos var0) {
      int var1 = var0.getX() - Ǘ.getX();
      int var2 = var0.getY() - Ǘ.getY();
      int var3 = var0.getZ() - Ǘ.getZ();
      return var1 >= 0 && var2 >= 0 && var3 >= 0 && var1 < Ƨ.D && var2 < Ƨ.Q && var3 < Ƨ.F && Ƨ.B(var1, var2, var3)
         ? false
         : var1 < 0 || var2 < 0 || var3 < 0 || var1 >= Ƨ.D || var2 >= Ƨ.Q || var3 >= Ƨ.F || Ƨ.G(var1, var2, var3).isAir();
   }

   private static boolean J(BlockPos var0) {
      if (var0 != null && Ǘ != null && Ƨ != null) {
         int var1 = var0.getX() - Ǘ.getX();
         int var2 = var0.getY() - Ǘ.getY();
         int var3 = var0.getZ() - Ǘ.getZ();
         return Ƨ.B(var1, var2, var3);
      } else {
         return false;
      }
   }

   private static boolean H(BlockPos var0) {
      if (var0 != null && Ǘ != null && Ƨ != null) {
         int var1 = var0.getX() - Ǘ.getX();
         int var2 = var0.getY() - Ǘ.getY();
         int var3 = var0.getZ() - Ǘ.getZ();
         return var1 >= 0 && var1 < Ƨ.D && var2 >= 0 && var2 < Ƨ.Q && var3 >= 0 && var3 < Ƨ.F;
      } else {
         return false;
      }
   }

   private static boolean E(BlockPos var0) {
      if (var0 != null && Ǘ != null && Ƨ != null) {
         int var1 = var0.getX() - Ǘ.getX();
         int var2 = var0.getZ() - Ǘ.getZ();
         return var1 >= 0 && var1 < Ƨ.D && var2 >= 0 && var2 < Ƨ.F;
      } else {
         return false;
      }
   }

   private static boolean N(MinecraftClient var0, BlockPos var1) {
      if (var0 != null && var0.world != null && var1 != null) {
         BlockPos var2 = var1.down();
         if (!H(var2)) {
            return false;
         }

         int var3 = var2.getX() - Ǘ.getX();
         int var4 = var2.getY() - Ǘ.getY();
         int var5 = var2.getZ() - Ǘ.getZ();
         BlockState var6 = Ƨ.G(var3, var4, var5);
         return var6 != null && !var6.isAir() && C(var0.world.getBlockState(var2), var6);
      } else {
         return false;
      }
   }

   private static boolean A(MinecraftClient var0, BlockPos var1, int var2, boolean var3) {
      if (var0 != null && var0.world != null && var1 != null && var2 >= 0 && var2 < Ƨ.Q && var1.getY() == Ǘ.getY() + var2 + 1) {
         BlockPos var4 = var1.down();
         int var5 = var4.getX() - Ǘ.getX();
         int var6 = var4.getZ() - Ǘ.getZ();
         if (var5 >= 0 && var5 < Ƨ.D && var6 >= 0 && var6 < Ƨ.F) {
            BlockState var7 = Ƨ.G(var5, var2, var6);
            return var7 != null
                  && !var7.isAir()
                  && C(var0.world.getBlockState(var4), var7)
                  && L(var0, var4)
                  && K(var0, var1)
                  && K(var0, var1.up())
                  && A(var0, A(var1), null)
               ? !var3 || A(var5, var2, var6)
               : false;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean B(MinecraftClient var0, int var1) {
      if (var1 >= 0 && var1 < Ƨ.Q) {
         for (int var2 = 0; var2 < Ƨ.F; var2++) {
            for (int var3 = 0; var3 < Ƨ.D; var3++) {
               if (A(var0, Ǘ.add(var3, var1 + 1, var2), var1, false)) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean A(int var0, int var1, int var2) {
      Direction[] var3;
      int var4 = (var3 = Direction.values()).length;

      for (int var5 = 0; var5 < var4; var5++) {
         Direction var6 = var3[var5];
         if (var6.getOffsetY() == 0) {
            int var7 = var0 + var6.getOffsetX();
            int var8 = var2 + var6.getOffsetZ();
            if (var7 < 0 || var7 >= Ƨ.D || var8 < 0 || var8 >= Ƨ.F) {
               return true;
            }

            BlockState var9 = Ƨ.G(var7, var1, var8);
            if (var9 == null || var9.isAir()) {
               return true;
            }
         }
      }

      return false;
   }

   private static void J(MinecraftClient var0) {
      Ą.clear();
      ¢ = null;
      if (d()) {
         Vec3d var1 = var0.player.getEntityPos();
         LinkedHashSet var2 = new LinkedHashSet();
         Direction[] var3;
         int var4 = (var3 = Direction.values()).length;

         for (int var5 = 0; var5 < var4; var5++) {
            Direction var6 = var3[var5];
            if (A(var6)) {
               BlockPos var7 = U.offset(var6);
               if (J(var0, var7)) {
                  Direction var8 = var6.getOpposite();
                  BlockState var9 = var0.world.getBlockState(var7);
                  boolean var10 = A(var0, var7, var9);
                  boolean var11 = I(K);
                  BlockState var12 = A(K);
                  BlockPos var13 = var11 ? B(U, K) : null;
                  boolean var14 = var13 != null && var13.equals(var7) && var0.world.getBlockState(var13).getBlock() == var12.getBlock();
                  boolean var15 = var10 || N(K);
                  List var16 = B(var7, var8);
                  ArrayList var17 = new ArrayList();

                  for (BlockPos var18 : A(U, var7)) {
                     Vec3d var20 = new Vec3d(var18.getX() + 0.5, var18.getY() + (var15 ? 1.27 : 1.62), var18.getZ() + 0.5);
                     if (!(var20.distanceTo(A(var7, var8)) > 5.05) && E(var0, var18) && I(var18) && A(var0, A(var18), U)) {
                        var17.add(var18);
                     }
                  }

                  for (int var47 = 0; var47 < var16.size(); var47++) {
                     Vec3d var48 = (Vec3d)var16.get(var47);
                     BlockPos var49 = U(var0);
                     boolean var21 = var15 || J(var0, var49, U);
                     String var22 = var7.asLong() + ":actual:" + var49.asLong() + ":" + var47;
                     double var23 = N(var0, var49) ? -1000.0 : (E(var49) ? -200.0 : 75.0);
                     if (var14) {
                        var23 -= 1000.0;
                     }

                     int var25 = H();
                     if (var49.getY() < var25) {
                        var23 += (var25 - var49.getY()) * 250.0;
                     }

                     float[] var26 = A(A(var0.player, var21), var48);
                     var23 += Math.abs(MathHelper.wrapDegrees(var26[0] - var0.player.getYaw())) * 0.25;
                     var23 += Math.abs(var26[1] - var0.player.getPitch()) * 0.08;
                     AutoBuildController.State6 var27 = new AutoBuildController.State6(var49, var7, var8, var48, var23, var21);
                     if (var2.add(var22) && I(var49) && !A(U, var27) && D(var0, var27)) {
                        Ą.add(var27);
                     }

                     for (BlockPos var28 : (Iterable<BlockPos>)(Iterable<?>)(var17)) {
                        String var30 = var7.asLong() + ":" + var28.asLong() + ":" + var47;
                        if (var2.add(var30)) {
                           boolean var31 = var15 || J(var0, var28, U);
                           Vec3d var32 = A(var0.player, var28, var31);
                           double var33 = var32.distanceTo(var48);
                           if (!(var33 > 4.5)) {
                              double var35 = var1.distanceTo(Vec3d.ofCenter(var28));
                              double var37 = var35 + var33 * 0.2;
                              if (N(var0, var28)) {
                                 var37 -= 600.0;
                              } else if (E(var28)) {
                                 var37 -= 15.0;
                              } else {
                                 var37 += 100.0;
                              }

                              if (var28.getY() < var25) {
                                 var37 += (var25 - var28.getY()) * 250.0;
                              }

                              if (A(var0, var32, var48, var7, var8)) {
                                 boolean var39 = A(var0, var6, var8, var32, var48);
                                 BlockState var40 = A(K);
                                 if (A(var40, Properties.CHEST_TYPE) == null || var39) {
                                    if (!var39) {
                                       var37 += 200.0;
                                    }

                                    if (var6 == Direction.UP || var6 == Direction.DOWN) {
                                       var37 += 1.5;
                                    }

                                    if (var28.getX() == U.getX() && var28.getZ() == U.getZ()) {
                                       var37 += 20.0;
                                    }

                                    if (var10) {
                                       var37 += var11 ? 4.0 : 50.0;
                                    }

                                    if (var14) {
                                       var37 -= 1000.0;
                                    }

                                    AutoBuildController.State6 var41 = new AutoBuildController.State6(var28, var7, var8, var48, var37, var31);
                                    if (!A(U, var41)) {
                                       if (S(var0) && D(var0, var41)) {
                                          float[] var42 = A(A(var0.player, var31), var48);
                                          double var43 = Math.abs(MathHelper.wrapDegrees(var42[0] - var0.player.getYaw()))
                                             + Math.abs(var42[1] - var0.player.getPitch());
                                          var41 = new AutoBuildController.State6(var28, var7, var8, var48, var37 - 500.0 + var43 * 0.15, var31);
                                       }

                                       Ą.add(var41);
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         Ą.sort(Comparator.comparingDouble(var0x -> var0x.F));
         LinkedHashSet var45 = new LinkedHashSet();
         LinkedHashMap var46 = new LinkedHashMap();
         Ą.removeIf(var2x -> {
            String var3x = var2x.E.asLong() + ":" + var2x.B;
            String var4x = var3x + ":" + var2x.C.asLong();
            if (!var45.add(var4x)) {
               return true;
            }

            int var5x = (Integer)var46.getOrDefault(var3x, 0);
            var46.put(var3x, var5x + 1);
            return var5x >= 3;
         });
         G("POSITION generated " + Ą.size() + " distinct safe interaction(s)");
      }
   }

   private static boolean A(Direction var0) {
      BlockState var1 = A(K);
      if (var1 == null) {
         return true;
      }

      Object var2 = A(var1, Properties.HOPPER_FACING);
      return !(var2 instanceof Direction) || var2 == var0;
   }

   private static boolean I(BlockPos var0) {
      BlockState var1 = A(K);
      if (var1 != null && A(var1, Properties.CHEST_TYPE) != null) {
         Object var3;
         if ((var3 = A(var1, Properties.HORIZONTAL_FACING)) instanceof Direction) {
            Direction var2 = (Direction)var3;
            int var4 = var0.getX() - U.getX();
            int var5 = var0.getZ() - U.getZ();
            int var6 = var4 * var2.getOffsetX() + var5 * var2.getOffsetZ();
            int var7 = Math.abs(var4 * var2.getOffsetZ() - var5 * var2.getOffsetX());
            return var6 > 0 && var6 >= var7;
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   private static boolean S(MinecraftClient var0) {
      return var0 != null && var0.player != null && I(U(var0));
   }

   private static LinkedHashSet<BlockPos> A(BlockPos var0, BlockPos var1) {
      LinkedHashSet var2 = new LinkedHashSet();
      BlockPos[] var3;
      int var4 = (var3 = new BlockPos[]{var0, var1}).length;

      for (int var5 = 0; var5 < var4; var5++) {
         BlockPos var6 = var3[var5];

         for (int var7 = 1; var7 <= 5; var7++) {
            for (int var8 = -var7; var8 <= var7; var8++) {
               for (int var9 = -var7; var9 <= var7; var9++) {
                  if (Math.max(Math.abs(var8), Math.abs(var9)) == var7) {
                     for (int var10 = -3; var10 <= 2; var10++) {
                        var2.add(new BlockPos(var6.getX() + var8, var0.getY() + var10, var6.getZ() + var9));
                     }
                  }
               }
            }
         }
      }

      return var2;
   }

   private static boolean E(MinecraftClient var0, AutoBuildController.State6 var1) {
      if (var1 != null && F(var0, U, K) && J(var0, var1.E) && E(var0, var1.C)) {
         Box var2 = A(var1.C);
         if (!A(var0, var2, U)) {
            return false;
         }

         Vec3d var3 = A(var0.player, var1.C, var1.A);
         return var3.distanceTo(var1.D) <= 4.5;
      } else {
         return false;
      }
   }

   private static boolean D(MinecraftClient var0, AutoBuildController.State6 var1) {
      if (var0 == null || var0.player == null || U == null || var1 == null) {
         return false;
      }

      if (F(var0, U, K) && J(var0, var1.E) && S(var0)) {
         Box var2 = var0.player.getBoundingBox();
         if (!A(var0, var2, U)) {
            return false;
         }

         Vec3d var3 = A(var0.player, var1.A);
         Direction var4 = G(var1.E);
         return var4 != null && A(var0, var4, var1.B, var3, var1.D) && var3.distanceTo(var1.D) <= 4.5 && A(var0, var3, var1.D, var1.E, var1.B);
      } else {
         return false;
      }
   }

   private static boolean G(MinecraftClient var0, AutoBuildController.State6 var1) {
      if (var0 != null && var0.player != null && U != null && var1 != null && F(var0, U, K) && J(var0, var1.E) && S(var0)) {
         if (!A(var0, var0.player.getBoundingBox(), U)) {
            return false;
         }

         Vec3d var2 = A(var0.player, var1.A);
         return var2.distanceTo(var1.D) <= 4.5 && A(var0, var2, var1.D, var1.E, var1.B);
      } else {
         return false;
      }
   }

   private static Vec3d A(ClientPlayerEntity var0, BlockPos var1, boolean var2) {
      float var3 = var0.getEyeHeight(var2 ? EntityPose.CROUCHING : EntityPose.STANDING);
      return new Vec3d(var1.getX() + 0.5, var1.getY() + var3, var1.getZ() + 0.5);
   }

   private static Vec3d A(ClientPlayerEntity var0, boolean var1) {
      Vec3d var2 = var0.getEntityPos();
      float var3 = var0.getEyeHeight(var1 ? EntityPose.CROUCHING : EntityPose.STANDING);
      return new Vec3d(var2.x, var2.y + var3, var2.z);
   }

   private static Direction G(BlockPos var0) {
      if (U != null && var0 != null) {
         Direction[] var1;
         int var2 = (var1 = Direction.values()).length;

         for (int var3 = 0; var3 < var2; var3++) {
            Direction var4 = var1[var3];
            if (U.offset(var4).equals(var0)) {
               return var4;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static boolean A(MinecraftClient var0, Box var1, BlockPos var2) {
      if (var2 != null && var1.intersects(new Box(var2))) {
         return false;
      }

      try {
         return var0.world.isBlockSpaceEmpty(var0.player, var1);
      } catch (Throwable var13) {
         int var3 = (int)Math.floor(var1.minX + 1.0E-7);
         int var4 = (int)Math.floor(var1.maxX - 1.0E-7);
         int var5 = (int)Math.floor(var1.minY + 1.0E-7);
         int var6 = (int)Math.floor(var1.maxY - 1.0E-7);
         int var7 = (int)Math.floor(var1.minZ + 1.0E-7);
         int var8 = (int)Math.floor(var1.maxZ - 1.0E-7);

         for (int var9 = var3; var9 <= var4; var9++) {
            for (int var10 = var5; var10 <= var6; var10++) {
               for (int var11 = var7; var11 <= var8; var11++) {
                  BlockPos var12 = new BlockPos(var9, var10, var11);
                  if (!var12.equals(var2) && L(var0, var12) && var1.intersects(new Box(var12))) {
                     return false;
                  }
               }
            }
         }

         return true;
      }
   }

   private static Box A(BlockPos var0) {
      double var1 = var0.getX() + 0.5;
      double var3 = var0.getY();
      double var5 = var0.getZ() + 0.5;
      return new Box(var1 - 0.3, var3, var5 - 0.3, var1 + 0.3, var3 + 1.8, var5 + 0.3);
   }

   private static Vec3d A(BlockPos var0, Direction var1) {
      return new Vec3d(var0.getX() + 0.5 + var1.getOffsetX() * 0.48, var0.getY() + 0.5 + var1.getOffsetY() * 0.48, var0.getZ() + 0.5 + var1.getOffsetZ() * 0.48);
   }

   private static List<Vec3d> B(BlockPos var0, Direction var1) {
      ArrayList var2 = new ArrayList();
      Vec3d var3 = A(var0, var1);
      var2.add(var3);
      double var4 = 0.28;
      if (var1 == Direction.DOWN || var1 == Direction.UP) {
         var2.add(new Vec3d(var3.x + var4, var3.y, var3.z + var4));
         var2.add(new Vec3d(var3.x + var4, var3.y, var3.z - var4));
         var2.add(new Vec3d(var3.x - var4, var3.y, var3.z + var4));
         var2.add(new Vec3d(var3.x - var4, var3.y, var3.z - var4));
      } else if (var1 != Direction.NORTH && var1 != Direction.SOUTH) {
         var2.add(new Vec3d(var3.x, var3.y + var4, var3.z + var4));
         var2.add(new Vec3d(var3.x, var3.y + var4, var3.z - var4));
         var2.add(new Vec3d(var3.x, var3.y - var4, var3.z + var4));
         var2.add(new Vec3d(var3.x, var3.y - var4, var3.z - var4));
      } else {
         var2.add(new Vec3d(var3.x + var4, var3.y + var4, var3.z));
         var2.add(new Vec3d(var3.x + var4, var3.y - var4, var3.z));
         var2.add(new Vec3d(var3.x - var4, var3.y + var4, var3.z));
         var2.add(new Vec3d(var3.x - var4, var3.y - var4, var3.z));
      }

      return var2;
   }

   private static boolean A(MinecraftClient var0, Vec3d var1, Vec3d var2, BlockPos var3, Direction var4) {
      RaycastContext var5 = new RaycastContext(var1, var2, ShapeType.COLLIDER, FluidHandling.NONE, var0.player);
      BlockHitResult var6 = var0.world.raycast(var5);
      return var6 != null && var3.equals(var6.getBlockPos()) && var6.getSide() == var4;
   }

   private static boolean A(MinecraftClient var0, Vec3d var1, Vec3d var2, BlockPos var3) {
      RaycastContext var4 = new RaycastContext(var1, var2, ShapeType.COLLIDER, FluidHandling.NONE, var0.player);
      BlockHitResult var5 = var0.world.raycast(var4);
      return var5 != null && var3.equals(var5.getBlockPos());
   }

   private static BlockHitResult Á(MinecraftClient var0) {
      ClientPlayerEntity var1 = var0.player;
      Vec3d var2 = var1.getEyePos();
      double var3 = Math.toRadians(var1.getYaw());
      double var5 = Math.toRadians(var1.getPitch());
      double var7 = Math.cos(var5);
      Vec3d var9 = new Vec3d(var2.x - Math.sin(var3) * var7 * 4.5, var2.y - Math.sin(var5) * 4.5, var2.z + Math.cos(var3) * var7 * 4.5);
      RaycastContext var10 = new RaycastContext(var2, var9, ShapeType.COLLIDER, FluidHandling.NONE, var1);
      return var0.world.raycast(var10);
   }

   private static boolean ¤(MinecraftClient var0) {
      BlockPos var1 = U(var0);
      Vec3d var2 = var0.player.getEntityPos();
      Vec3d var3 = Vec3d.ofCenter(U);
      ArrayList var4 = new ArrayList<>(A(U, U));
      var4.sort(Comparator.comparingDouble((BlockPos var1x) -> var2.distanceTo(Vec3d.ofCenter(var1x))));

      int var9 = 0;
      for (BlockPos var6 : (Iterable<BlockPos>)(Iterable<?>)(var4)) {
         if (++var9 <= 48 && E(var0, var6)) {
            Vec3d var8 = new Vec3d(var6.getX() + 0.5, var6.getY() + 1.62, var6.getZ() + 0.5);
            if (!(var8.distanceTo(var3) > 4.5) && A(var0, var8, var3, U) && K(var0, var1, var6)) {
               ǅ = var6;
               ǀ = 0;
               ė = Double.MAX_VALUE;
               À = 0;
               C(var2);
               G("REPAIR stand=" + var6.toShortString() + " target=" + U.toShortString());
               return true;
            }
         }
      }

      Í.clear();
      ǀ = 0;
      return false;
   }

   private static boolean H(MinecraftClient var0, AutoBuildController.State6 var1) {
      if (var0 != null && var0.player != null && var1 != null) {
         ClientPlayerEntity var2 = var0.player;
         Vec3d var3 = var2.getEyePos();
         double var4 = Math.toRadians(var2.getYaw());
         double var6 = Math.toRadians(var2.getPitch());
         double var8 = Math.cos(var6);
         Vec3d var10 = new Vec3d(var3.x - Math.sin(var4) * var8 * 4.5, var3.y - Math.sin(var6) * 4.5, var3.z + Math.cos(var4) * var8 * 4.5);
         RaycastContext var11 = new RaycastContext(var3, var10, ShapeType.COLLIDER, FluidHandling.NONE, var2);
         BlockHitResult var12 = var0.world.raycast(var11);
         return var12 != null && var1.E.equals(var12.getBlockPos()) && var12.getSide() == var1.B;
      } else {
         return false;
      }
   }

   private static boolean A(MinecraftClient var0, AutoBuildController.State6 var1) {
      return H(var0, var1);
   }

   private static Map<?, ?> Ä(MinecraftClient var0) {
      if (!ê && var0 != null && var0.world != null) {
         try {
            if (ú == null || ÿ == null) {
               for (Class var1 = var0.world.getClass(); var1 != null && ú == null; var1 = var1.getSuperclass()) {
                  Field[] var2;
                  int var3 = (var2 = var1.getDeclaredFields()).length;

                  for (int var4 = 0; var4 < var3; var4++) {
                     Field var5 = var2[var4];
                     Class var6 = var5.getType();
                     if (AutoCloseable.class.isAssignableFrom(var6)) {
                        Field var7 = null;
                        boolean var8 = false;
                        boolean var9 = false;
                        Field[] var10;
                        int var11 = (var10 = var6.getDeclaredFields()).length;

                        for (int var12 = 0; var12 < var11; var12++) {
                           Field var13 = var10[var12];
                           if (Map.class.isAssignableFrom(var13.getType())) {
                              if (var7 != null) {
                                 var7 = null;
                                 break;
                              }

                              var7 = var13;
                           } else if (var13.getType() == int.class) {
                              var8 = true;
                           } else if (var13.getType() == boolean.class) {
                              var9 = true;
                           }
                        }

                        if (var7 != null && var8 && var9) {
                           var5.setAccessible(true);
                           var7.setAccessible(true);
                           ú = var5;
                           ÿ = var7;
                           break;
                        }
                     }
                  }
               }
            }

            if (ú != null && ÿ != null) {
               Object var15 = ú.get(var0.world);
               if (var15 == null) {
                  return null;
               }

               Object var16 = ÿ.get(var15);
               return var16 instanceof Map ? (Map)var16 : null;
            } else {
               ê = true;
               G("SERVER ACK probe unavailable; retaining conservative timing barriers");
               return null;
            }
         } catch (Throwable var14) {
            ê = true;
            G("SERVER ACK probe failed; retaining conservative timing barriers: " + var14.getClass().getSimpleName());
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean G(MinecraftClient var0, BlockPos var1) {
      Map var2 = Ä(var0);
      return var2 != null && var1 != null && var2.containsKey(var1.asLong());
   }

   private static boolean B(MinecraftClient var0) {
      Map var1 = Ä(var0);
      if (var1 != null && !var1.isEmpty()) {
         for (Object var2 : var1.keySet()) {
            if (var2 instanceof Long && H(BlockPos.fromLong((Long)var2))) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean B(MinecraftClient var0, AutoBuildController.State6 var1) {
      if (d() && var1 != null) {
         BlockState var2 = A(K);
         if (var2 == null) {
            return false;
         }

         if (var2.isOf(Blocks.GLOW_LICHEN)) {
            Direction var7 = G(var1.E);
            Property var8 = B(var7);
            BlockState var9 = var0.world.getBlockState(U);
            return var8 != null && Boolean.TRUE.equals(A(var2, var8)) && !Boolean.TRUE.equals(A(var9, var8));
         }

         Item var3 = var2.getBlock().asItem();
         if (var3 != null && var3 != Items.AIR && B(var0, var3)) {
            BlockHitResult var4 = new BlockHitResult(var1.D, var1.B, var1.E, false);
            ItemPlacementContext var5 = new ItemPlacementContext(var0.player, Hand.MAIN_HAND, var0.player.getInventory().getSelectedStack(), var4);
            BlockState var6 = var2.getBlock().getPlacementState(var5);
            if (var6 == null) {
               return false;
            } else if (C(var6, var2)) {
               return true;
            } else if (D(var6, var2) || E(var6, var2)) {
               return true;
            } else if (A(var0, var6, var2)) {
               return true;
            } else {
               return B(var6, var2) ? true : F(var6, var2);
            }
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   private static Object A(BlockState var0, Property<?> var1) {
      return var0 != null && var1 != null && var0.contains(var1) ? var0.get(var1) : null;
   }

   private static Property<?> B(Direction var0) {
      if (var0 == Direction.DOWN) {
         return Properties.DOWN;
      } else if (var0 == Direction.UP) {
         return Properties.UP;
      } else if (var0 == Direction.NORTH) {
         return Properties.NORTH;
      } else if (var0 == Direction.SOUTH) {
         return Properties.SOUTH;
      } else if (var0 == Direction.WEST) {
         return Properties.WEST;
      } else {
         return var0 == Direction.EAST ? Properties.EAST : null;
      }
   }

   private static Direction B(Vec3d var0, Vec3d var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.z - var0.z;
      if (Math.abs(var2) > Math.abs(var4)) {
         return var2 >= 0.0 ? Direction.EAST : Direction.WEST;
      } else {
         return var4 >= 0.0 ? Direction.SOUTH : Direction.NORTH;
      }
   }

   private static boolean A(MinecraftClient var0, Direction var1, Direction var2, Vec3d var3, Vec3d var4) {
      BlockState var5 = A(K);
      BlockState var6 = var0.world.getBlockState(U);
      if (var5 == null) {
         return false;
      }

      if (!var5.isOf(Blocks.GLOW_LICHEN)) {
         return A(var0, var5, var2, var3, var4);
      }

      Property var7 = B(var1);
      return !Boolean.TRUE.equals(A(var5, var7)) ? false : var6 == null || !var6.isOf(Blocks.GLOW_LICHEN) || !Boolean.TRUE.equals(A(var6, var7));
   }

   private static boolean A(MinecraftClient var0, BlockState var1, Direction var2, Vec3d var3, Vec3d var4) {
      if (var0 != null && var0.player != null && var1 != null && U != null) {
         Item var5 = var1.getBlock().asItem();
         return var5 != null && var5 != Items.AIR ? var3 != null && var4 != null && var3.distanceTo(var4) <= 4.51 : true;
      } else {
         return false;
      }
   }

   private static boolean C(MinecraftClient var0, AutoBuildController.State6 var1) {
      if (var0 != null && var0.player != null && var1 != null && E(var0, var1.C)) {
         Vec3d var2 = var0.player.getEntityPos();
         double var3 = var1.C.getX() + 0.5;
         double var5 = var1.C.getZ() + 0.5;
         double var7 = var3 - var2.x;
         double var9 = var5 - var2.z;
         double var11 = Math.sqrt(var7 * var7 + var9 * var9);
         double var13 = var1.C.getY() - var2.y;
         if (var11 <= 0.42) {
            if (Ɣ && Ɠ <= 7 && G(var0, var1) && Ó(var0)) {
               return true;
            }

            h(var0);
            Ɣ = false;
            return false;
         } else if (!(var11 > 3.0) && !(Math.abs(var13) > 0.75)) {
            BlockPos var15 = U(var0);
            if (!D(var0, var15, var1.C)) {
               h(var0);
               Ɣ = false;
               return false;
            } else {
               return A(var0, var3, var5, var11, var13);
            }
         } else {
            h(var0);
            Ɣ = false;
            return false;
         }
      } else {
         h(var0);
         Ɣ = false;
         return false;
      }
   }

   private static boolean A(MinecraftClient var0, double var1, double var3, double var5, double var7) {
      ClientPlayerEntity var9 = var0.player;
      boolean var10 = var5 > 0.42 || var7 < -0.75;
      Ɣ = var10;
      if (!var10) {
         º(var0);
         Ŀ = 0;
         ý = false;
         A("STOP", var5, 0.0F);
         return false;
      }

      if (var5 <= 0.42 && var7 < -0.75) {
         º(var0);
         if (!var9.isOnGround()) {
            return true;
         }

         Ɣ = false;
         return false;
      } else {
         Vec3d var11 = var9.getEntityPos();
         boolean var12 = A(var0, var1, var3, var7);
         if (var12) {
            double var13 = var1;
            double var15 = var3;
            BlockPos var17 = U(var0);
            int var18 = var17.getX() + Integer.signum((int)Math.floor(var13) - var17.getX());
            int var19 = var17.getZ() + Integer.signum((int)Math.floor(var15) - var17.getZ());
            long var20 = new BlockPos(var18, var17.getY(), var19).asLong();
            if (var20 != ç || Ņ - A >= 20) {
               int var22 = A(var0, var18, var17.getY(), var19);
               ç = var20;
               A = Ņ;
               G("EDGE_RISK predictedDrop=" + var22 + " target=" + var18 + "," + var19);
               B("EDGE_RISK", "predictedDrop", Integer.toString(var22), "targetX", Integer.toString(var18), "targetZ", Integer.toString(var19));
            }

            BlockPos var34 = C(var0, var13, var15);
            B(
               "EDGE_GUARD",
               "targetX",
               Double.toString(var13),
               "targetZ",
               Double.toString(var15),
               "workingY",
               Integer.toString(H()),
               "detour",
               var34 == null ? "none" : var34.toShortString()
            );
            if (var34 == null) {
               h(var0);
               Ɣ = false;
               ý = false;
               Ŀ = 0;
               Ǌ = true;
               A(var0, true);
               A("STOP", var5, 0.0F);
               return false;
            }

            var1 = var34.getX() + 0.5;
            var3 = var34.getZ() + 0.5;
            double var23 = var1 - var11.x;
            double var25 = var3 - var11.z;
            var5 = Math.sqrt(var23 * var23 + var25 * var25);
            var7 = var34.getY() - var11.y;
         } else {
            R = null;
            µ = null;
            l = Integer.MIN_VALUE;
            k = Integer.MIN_VALUE;
            ç = Long.MIN_VALUE;
         }

         float var28 = (float)(MathHelper.atan2(var3 - var11.z, var1 - var11.x) * (180.0 / Math.PI)) - 90.0F;
         float var14 = Math.abs(MathHelper.wrapDegrees(var28 - var9.getYaw()));
         boolean var29 = !var12 && Ã != AutoBuildController.BuildPhase.LAYER_ACCESS && Ñ != null && var5 <= 3.0 && Math.abs(var7) <= 0.55;
         if (!var29 || var14 > 112.0F) {
            A(var9, var1, var3);
         }

         float var16 = MathHelper.wrapDegrees(var28 - var9.getYaw());
         float var30 = Math.abs(var16);
         boolean var31 = false;
         boolean var32 = false;
         boolean var33;
         if (var29 && var30 <= 112.0F) {
            var33 = var30 < 68.0F;
            if (var30 >= 24.0F) {
               var32 = var16 > 0.0F;
               var31 = var16 < 0.0F;
            }
         } else {
            var33 = var30 < 58.0F;
            if (var33 && var30 >= 32.0F) {
               var32 = var16 > 0.0F;
               var31 = var16 < 0.0F;
            }
         }

         boolean var21 = !var33 && !var31 && !var32;
         Ŀ = var31 ? -1 : (var32 ? 1 : 0);
         var10 = var33 || var31 || var32 || var21;
         var0.options.forwardKey.setPressed(var33);
         var0.options.backKey.setPressed(false);
         var0.options.leftKey.setPressed(var31);
         var0.options.rightKey.setPressed(var32);
         Ǌ = var12;
         A(var0, var12);
         double var35 = A(var11, var5);
         boolean var24 = !var12 && var33 && var5 > 1.25 && var35 > 3.75 && Math.abs(var7) <= 0.55 && var9.isOnGround() && B(var0, var1, var3);
         if (var24 && !var9.isSprinting() && Ņ - é >= 12) {
            Ť = Ņ + 3;
            é = Ņ;
         }

         if (!var33 || var5 < 2.0) {
            Ť = -1;
         }

         ý = var24 && Ņ < Ť;
         var0.options.sprintKey.setPressed(ý);
         boolean var36 = !var12 && var33 && var7 > 0.55 && A(var0, var1, var3);
         if (var36 && var9.isOnGround()) {
            X = Ņ + 3;
         }

         if (!var36) {
            X = -1;
         }

         var0.options.jumpKey.setPressed(!K() && !var12 && var10 && Ņ < X);
         String var26 = (var33 ? "F" : "") + (var31 ? "L" : "") + (var32 ? "R" : "");
         A(var26.isEmpty() ? "TURNING" : var26, var5, var30);
         return var10;
      }
   }

   private static double A(Vec3d var0, double var1) {
      double var3 = var1;
      if (var0 != null && ǀ < Í.size()) {
         BlockPos var5 = Í.get(ǀ);

         for (int var6 = ǀ + 1; var6 < Í.size(); var6++) {
            BlockPos var7 = Í.get(var6);
            double var8 = var7.getX() - var5.getX();
            double var10 = var7.getZ() - var5.getZ();
            var3 += Math.sqrt(var8 * var8 + var10 * var10) + Math.abs(var7.getY() - var5.getY()) * 1.5;
            var5 = var7;
         }

         return var3;
      } else {
         return var3;
      }
   }

   private static boolean B(MinecraftClient var0, double var1, double var3) {
      BlockPos var5 = U(var0);
      if (var5.getY() < H()) {
         return false;
      }

      int var6 = Integer.signum((int)Math.floor(var1) - var5.getX());
      int var7 = Integer.signum((int)Math.floor(var3) - var5.getZ());
      if (var6 == 0 && var7 == 0) {
         return false;
      }

      BlockPos var8 = var5;

      for (int var9 = 0; var9 < 2; var9++) {
         BlockPos var10 = new BlockPos(var8.getX() + var6, var8.getY(), var8.getZ() + var7);
         if (!E(var0, var10) || var6 != 0 && var7 != 0 && !L(var0, var8, var10)) {
            return false;
         }

         var8 = var10;
      }

      return true;
   }

   private static boolean Ó(MinecraftClient var0) {
      if (var0 != null && var0.player != null && var0.player.isOnGround()) {
         ClientPlayerEntity var1 = var0.player;
         Vec3d var2 = var1.getEntityPos();
         Vec3d var3 = var1.getVelocity();
         double var4 = Math.sqrt(var3.x * var3.x + var3.z * var3.z);
         if (var4 < 0.015) {
            return false;
         } else {
            BlockPos var6 = U(var0);
            double var7 = Math.min(8.0, Math.max(3.0, 0.85 / var4));
            BlockPos var9 = new BlockPos((int)Math.floor(var2.x + var3.x * var7), var6.getY(), (int)Math.floor(var2.z + var3.z * var7));
            if (var9.equals(var6)) {
               return E(var0, var6);
            } else {
               return var6.getY() >= H() && var9.getY() < H() ? false : D(var0, var6, var9);
            }
         }
      } else {
         return false;
      }
   }

   private static BlockPos C(MinecraftClient var0, double var1, double var3) {
      if (var0 != null && var0.player != null) {
         BlockPos var5 = U(var0);
         int var6 = (int)Math.floor(var1);
         int var7 = (int)Math.floor(var3);
         if (l != var6 || k != var7) {
            R = null;
            µ = null;
            l = var6;
            k = var7;
         }

         if (R != null && E(var0, R)) {
            Vec3d var8 = var0.player.getEntityPos();
            double var9 = R.getX() + 0.5 - var8.x;
            double var11 = R.getZ() + 0.5 - var8.z;
            if (var9 * var9 + var11 * var11 > 0.17639999999999997) {
               return R;
            }

            R = null;
         }

         double var32 = var1 - (var5.getX() + 0.5);
         double var10 = var3 - (var5.getZ() + 0.5);
         double var12 = var32 * var32 + var10 * var10;
         BlockPos var14 = null;
         double var15 = Double.MAX_VALUE;
         int[][] var17 = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
         BlockPos var18 = ǀ < Í.size() ? Í.get(ǀ) : null;
         int[][] var19 = var17;
         int var20 = var17.length;

         for (int var21 = 0; var21 < var20; var21++) {
            int[] var22 = var19[var21];
            BlockPos var23 = new BlockPos(var5.getX() + var22[0], var5.getY(), var5.getZ() + var22[1]);
            if (!var23.equals(µ) && E(var0, var23) && (var5.getY() < H() || var23.getY() >= H())) {
               double var24 = var1 - (var23.getX() + 0.5);
               double var26 = var3 - (var23.getZ() + 0.5);
               double var28 = var24 * var24 + var26 * var26;
               double var30 = var28;
               if (var28 > var12 + 0.35) {
                  var30 += 20.0;
               }

               if (var18 != null && var23.equals(var18)) {
                  var30 -= 50.0;
               }

               if (N(var0, var23)) {
                  var30 -= 4.0;
               }

               if (var30 < var15) {
                  var15 = var30;
                  var14 = var23;
               }
            }
         }

         if (var14 == null) {
            return null;
         }

         µ = var5;
         R = var14;
         return var14;
      } else {
         return null;
      }
   }

   private static boolean J(MinecraftClient var0, BlockPos var1, BlockPos var2) {
      if (var0 != null && var1 != null && var2 != null && E(var0, var1)) {
         int var3 = var2.getX() - var1.getX();
         int var4 = var2.getZ() - var1.getZ();
         if (var3 == 0 && var4 == 0) {
            return false;
         }

         int var5 = Math.abs(var3) >= Math.abs(var4) ? Integer.signum(var3) : 0;
         int var6 = var5 == 0 ? Integer.signum(var4) : 0;
         BlockPos var7 = new BlockPos(var1.getX() + var5, var1.getY(), var1.getZ() + var6);
         return !E(var0, var7) && !E(var0, var7.up());
      } else {
         return false;
      }
   }

   private static boolean A(MinecraftClient var0, double var1, double var3, double var5) {
      if (var0 != null && var0.player != null && var0.player.isOnGround() && !(var5 < -0.55) && !(var5 > 0.55)) {
         BlockPos var7 = U(var0);
         int var8 = Integer.signum((int)Math.floor(var1) - var7.getX());
         int var9 = Integer.signum((int)Math.floor(var3) - var7.getZ());
         if (var8 == 0 && var9 == 0) {
            return false;
         }

         BlockPos var10 = new BlockPos(var7.getX() + var8, var7.getY(), var7.getZ() + var9);
         return var8 != 0 && var9 != 0 && !L(var0, var7, var10) ? true : !E(var0, var10) && !E(var0, var10.up());
      } else {
         return false;
      }
   }

   private static int A(MinecraftClient var0, int var1, int var2, int var3) {
      for (int var4 = var2 - 1; var4 >= var2 - 9; var4--) {
         if (L(var0, new BlockPos(var1, var4, var3))) {
            return var2 - (var4 + 1);
         }
      }

      return 9;
   }

   private static boolean A(MinecraftClient var0, double var1, double var3) {
      if (var0 != null && var0.player != null) {
         BlockPos var5 = U(var0);
         BlockPos var6 = new BlockPos((int)Math.floor(var1), var5.getY(), (int)Math.floor(var3));
         BlockPos var7 = var6.up();
         int var8 = Math.abs(var6.getX() - var5.getX());
         int var9 = Math.abs(var6.getZ() - var5.getZ());
         if (var8 + var9 == 1 && E(var0, var7)) {
            BlockPos var10 = var7;
            int var11 = H();
            return var5.getY() >= var11 && var10.getY() < var11 ? false : A(var0, A(var10), null) && K(var0, var5.up(2));
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void A(String var0, double var1, float var3) {
      if (!var0.equals(ň)) {
         boolean var4 = !var0.equals("STOP") && !var0.equals("TURNING");
         B(var4 ? "MOVEMENT_START" : "MOVEMENT_STOP", "command", var0, "distance", Double.toString(var1), "yawError", Float.toString(var3), "target", F());
         ň = var0;
      }
   }

   private static void C(Vec3d var0) {
      ǂ = var0.x;
      ǁ = var0.y;
      ƿ = var0.z;
      ß = Ņ;
      ē = 0;
   }

   private static void B(Vec3d var0, BlockPos var1) {
      Ď = 0;
      e = 0.0;
      ĩ = 0.0;
      M = Double.MAX_VALUE;
      ƻ = Double.MAX_VALUE;
      Ø = Double.MAX_VALUE;
      if (var0 == null) {
         ǵ = 0.0;
         ǻ = 0.0;
         ſ = 0.0;
         Ƃ = 0.0;
      } else {
         Ƃ = ǻ = var0.x;
         ſ = ǵ = var0.z;
         if (var1 != null) {
            M = D(var0, var1);
            ƻ = M;
            Ø = M;
         }
      }
   }

   private static double D(Vec3d var0, BlockPos var1) {
      if (var0 != null && var1 != null) {
         double var2 = var1.getX() + 0.5 - var0.x;
         double var4 = var1.getZ() + 0.5 - var0.z;
         return Math.sqrt(var2 * var2 + var4 * var4) + Math.abs(var1.getY() - var0.y) * 1.5;
      } else {
         return Double.MAX_VALUE;
      }
   }

   private static boolean E(Vec3d var0, BlockPos var1) {
      if (var0 != null && var1 != null && !Í.isEmpty()) {
         double var2 = D(var0, var1);
         double var4 = 0.0;
         double var6 = var0.x;
         double var8 = var0.y;
         double var10 = var0.z;

         for (BlockPos var12 : Í) {
            double var14 = var12.getX() + 0.5;
            double var16 = var12.getY();
            double var18 = var12.getZ() + 0.5;
            var4 += Math.hypot(var14 - var6, var18 - var10) + Math.abs(var16 - var8) * 1.5;
            var6 = var14;
            var8 = var16;
            var10 = var18;
         }

         double var20 = ǎ ? Math.max(12.0, var2 * 4.0 + 4.0) : Math.max(7.0, var2 * 2.6 + 3.0);
         return var4 <= var20;
      } else {
         return true;
      }
   }

   private static String A(MinecraftClient var0, Vec3d var1, BlockPos var2) {
      if (var0 != null && var1 != null && var2 != null) {
         boolean var3 = var0.options.forwardKey.isPressed()
            || var0.options.backKey.isPressed()
            || var0.options.leftKey.isPressed()
            || var0.options.rightKey.isPressed();
         if (!var3) {
            return null;
         } else if (M == Double.MAX_VALUE) {
            B(var1, var2);
            return null;
         } else {
            double var4 = Math.hypot(var1.x - ǻ, var1.z - ǵ);
            ĩ += var4;
            ǻ = var1.x;
            ǵ = var1.z;
            double var6 = D(var1, var2);
            double var8 = Ø - var6;
            e = Ď == 0 ? var8 : e * 0.72 + var8 * 0.28;
            Ø = var6;
            ƻ = Math.min(ƻ, var6);
            Ď++;
            if (Ď < 10) {
               return null;
            } else {
               double var10 = M - ƻ;
               double var12 = Math.hypot(var1.x - Ƃ, var1.z - ſ);
               double var14 = ĩ <= 0.001 ? 1.0 : var12 / ĩ;
               if (ĩ >= 1.35 && var14 < 0.38 && var10 < 0.24) {
                  G("OSCILLATION_DETECTED target=" + F() + " net=" + var12 + " pathLength=" + ĩ + " goalReduction=" + var10);
                  B(
                     "OSCILLATION_DETECTED",
                     "target",
                     F(),
                     "net",
                     Double.toString(var12),
                     "pathLength",
                     Double.toString(ĩ),
                     "goalReduction",
                     Double.toString(var10)
                  );
                  return "oscillatory route execution made no goal progress";
               } else if (e <= 0.006 && var10 < 0.12) {
                  G("PATH_EXECUTION_STALLED target=" + F() + " progressRate=" + e + " remaining=" + var6);
                  B("PATH_EXECUTION_STALLED", "target", F(), "progressRate", Double.toString(e), "remainingDistance", Double.toString(var6));
                  return "path execution did not converge on the standing pose";
               } else {
                  return null;
               }
            }
         }
      } else {
         return null;
      }
   }

   private static boolean B(Vec3d var0) {
      double var1 = var0.x - ǂ;
      double var3 = var0.y - ǁ;
      double var5 = var0.z - ƿ;
      if (var1 * var1 + var3 * var3 + var5 * var5 >= 0.04) {
         Ĩ = Ņ;
         ů = "movement-progress";
         C(var0);
         return true;
      } else {
         return false;
      }
   }

   private static void A(LinkedHashSet<BlockPos> var0) {
      BlockState var1 = A(K);
      Object var3;
      if (var1 != null && A(var1, Properties.CHEST_TYPE) != null && (var3 = A(var1, Properties.HORIZONTAL_FACING)) instanceof Direction) {
         Direction var2 = (Direction)var3;
         if (var2.getOffsetX() != 0 || var2.getOffsetZ() != 0) {
            BlockPos var4 = U.offset(var2);
            BlockPos var5 = var4.down();
            if (D(var4) && D(var5)) {
               var0.add(var5);
               var0.add(var4);
               G("SCAFFOLD directional chest stance target=" + U.toShortString() + " base=" + var5.toShortString() + " support=" + var4.toShortString());
            }
         }
      }
   }

   private static boolean A(MinecraftClient var0, Vec3d var1, String var2, String var3) {
      if (recoveredState >= 1) {
         B("REPLAN_REJECTED", "subsystem", var3, "reason", var2, "attempt", Integer.toString(recoveredState), "limit", Integer.toString(1), "target", F());
         return false;
      } else {
         A(var0, var1, var2);
         B("REPLAN_ACCEPTED", "subsystem", var3, "reason", var2, "attempt", Integer.toString(recoveredState), "limit", Integer.toString(1), "target", F());
         return true;
      }
   }

   private static void A(MinecraftClient var0, Vec3d var1, String var2) {
      º(var0);
      recoveredState++;
      G(
         "NAV REPLAN target="
            + F()
            + " candidate="
            + (Ǎ + 1)
            + "/"
            + Ą.size()
            + " attempt="
            + recoveredState
            + "/1 pathNode="
            + ǀ
            + "/"
            + Í.size()
            + " player=("
            + var1.x
            + ","
            + var1.y
            + ","
            + var1.z
            + ") reason="
            + var2
      );
      Í.clear();
      ǀ = 0;
      Ŏ = Long.MIN_VALUE;
      đ = Long.MIN_VALUE;
      Š = -1;
      Ú = Double.MAX_VALUE;
      ǘ = 0;
      Ű = Float.MAX_VALUE;
      ą = 0;
      Ë = 0.0F;
      Ɣ = false;
      C(var1);
   }

   private static boolean A(ClientPlayerEntity var0, double var1, double var3) {
      Vec3d var5 = var0.getEntityPos();
      float var6 = (float)(MathHelper.atan2(var3 - var5.z, var1 - var5.x) * (180.0 / Math.PI)) - 90.0F;
      float var7 = MathHelper.wrapDegrees(var6 - var0.getYaw());
      A(var0, new Vec3d(var1, var0.getEyePos().y, var3));
      return Math.abs(var7) <= 35.0F;
   }

   private static boolean B(ClientPlayerEntity var0, Vec3d var1) {
      A(var0, var1);
      float[] var2 = A(var0.getEyePos(), var1);
      float var3 = MathHelper.wrapDegrees(var2[0] - var0.getYaw());
      float var4 = var2[1] - var0.getPitch();
      return Math.abs(var3) <= 1.0F && Math.abs(var4) <= 1.0F;
   }

   private static void A(ClientPlayerEntity var0, Vec3d var1) {
      if (var1 == null) {
         Ñ = null;
         Ǖ = 0.0F;
      } else {
         boolean var2 = Ñ == null || Math.abs(Ñ.x - var1.x) > 0.05 || Math.abs(Ñ.y - var1.y) > 0.05 || Math.abs(Ñ.z - var1.z) > 0.05;
         Ñ = var1;
         if (var2 && var0 != null) {
            float[] var3 = A(var0.getEyePos(), var1);
            float var4 = MathHelper.wrapDegrees(var3[0] - var0.getYaw());
            float var5 = var3[1] - var0.getPitch();
            if (D * var4 < 0.0F) {
               D = 0.0F;
               Û = 0.0F;
            }

            if (ņ * var5 < 0.0F) {
               ņ = 0.0F;
               Ǉ = 0.0F;
            }

            Ǖ = Math.max(Math.abs(var4), Math.abs(var5));
         }
      }
   }

   private static float[] A(Vec3d var0, Vec3d var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.y - var0.y;
      double var6 = var1.z - var0.z;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      float var10 = (float)(MathHelper.atan2(var6, var2) * (180.0 / Math.PI)) - 90.0F;
      float var11 = (float)(-(MathHelper.atan2(var4, var8) * (180.0 / Math.PI)));
      return new float[]{var10, MathHelper.clamp(var11, -90.0F, 90.0F)};
   }

   private static void º(MinecraftClient var0) {
      if (var0 != null && var0.options != null) {
         h(var0);
         var0.options.sneakKey.setPressed(false);
         if (var0.player != null) {
            var0.player.setSprinting(false);
         }
      }
   }

   private static void G(MinecraftClient var0) {
      if (Ã != AutoBuildController.BuildPhase.BREAK_WRONG && var0 != null && var0.options != null) {
         var0.options.attackKey.setPressed(false);
         if (var0.interactionManager != null) {
            try {
               var0.interactionManager.cancelBlockBreaking();
            } catch (Throwable var1) {
            }
         }
      }
   }

   private static void A(MinecraftClient var0, long var1) {
      if (var0 != null && var0.player != null && Ñ != null) {
         long var3 = Â == 0L ? 2800000L : Math.max(250000L, Math.min(50000000L, var1 - Â));
         Â = var1;
         float var5 = (float)var3 / 1.0E9F;
         ClientPlayerEntity var6 = var0.player;
         float[] var7 = A(var6.getEyePos(), Ñ);
         float var8 = MathHelper.wrapDegrees(var7[0] - var6.getYaw());
         float var9 = var7[1] - var6.getPitch();
         float var10 = Math.max(Math.abs(var8), Math.abs(var9));
         if (var10 > Ǖ) {
            Ǖ = var10;
         }

         if (Math.abs(var8) <= 0.08F && Math.abs(var9) <= 0.08F) {
            D = 0.0F;
            ņ = 0.0F;
            Û = 0.0F;
            Ǉ = 0.0F;
            Ǖ = 0.0F;
         } else {
            float var11 = B(Math.abs(var8), Ǖ, false);
            float var12 = C(Math.abs(var8), Ǖ, false);
            Û = A(var8, D, Û, var11, var12, A(Math.abs(var8), Ǖ, false), var5);
            D = A(var8, D, Û, var11, var12, var5);
            float var13 = B(Math.abs(var9), Ǖ, true);
            float var14 = C(Math.abs(var9), Ǖ, true);
            Ǉ = A(var9, ņ, Ǉ, var13, var14, A(Math.abs(var9), Ǖ, true), var5);
            ņ = A(var9, ņ, Ǉ, var13, var14, var5);
            float var15 = D * var5;
            float var16 = ņ * var5;
            if (var15 * var8 < 0.0F) {
               var15 = 0.0F;
            } else if (Math.abs(var15) > Math.abs(var8)) {
               var15 = var8;
               D = 0.0F;
            }

            if (var16 * var9 < 0.0F) {
               var16 = 0.0F;
            } else if (Math.abs(var16) > Math.abs(var9)) {
               var16 = var9;
               ņ = 0.0F;
            }

            float var17 = (float)Math.sqrt(var15 * var15 + var16 * var16);
            boolean var18 = Ǖ >= 45.0F && var10 >= 38.0F;
            boolean var19 = Ǖ >= 18.0F && var10 >= 15.0F;
            float var20 = var18 ? 7.8F : (var19 ? 2.8F : 1.9F);
            float var21 = Math.min(var20, 1000.0F * var5);
            if (var17 > var21) {
               float var22 = var21 / var17;
               var15 *= var22;
               var16 *= var22;
            }

            float var24 = var6.getYaw() + var15;
            float var23 = MathHelper.clamp(var6.getPitch() + var16, -90.0F, 90.0F);
            var6.setYaw(var24);
            var6.setPitch(var23);
            var6.setHeadYaw(var24);
            var6.bodyYaw = var24;
         }
      } else {
         Â = var1;
         D = 0.0F;
         ņ = 0.0F;
         Û = 0.0F;
         Ǉ = 0.0F;
         Ǖ = 0.0F;
      }
   }

   private static float B(float var0, float var1, boolean var2) {
      if (var1 <= 8.0F) {
         if (var0 <= 0.25F) {
            return var2 ? 1.8F : 2.5F;
         } else if (var0 <= 1.0F) {
            return var2 ? 5.0F : 7.0F;
         } else if (var0 <= 3.0F) {
            return var2 ? 17.0F : 24.0F;
         } else {
            return var2 ? 45.0F : 64.0F;
         }
      } else if (var1 <= 30.0F) {
         if (var0 <= 0.35F) {
            return var2 ? 3.5F : 5.0F;
         } else if (var0 <= 1.5F) {
            return var2 ? 13.0F : 18.0F;
         } else if (var0 <= 5.0F) {
            return var2 ? 48.0F : 70.0F;
         } else if (var0 <= 12.0F) {
            return var2 ? 115.0F : 165.0F;
         } else {
            return var2 ? 250.0F : 350.0F;
         }
      } else if (var0 <= 1.5F) {
         return var2 ? 5.0F : 6.5F;
      } else if (var0 <= 6.0F) {
         return var2 ? 22.0F : 30.0F;
      } else if (var0 <= 20.0F) {
         return var2 ? 72.0F : 100.0F;
      } else if (var0 <= 45.0F) {
         return var2 ? 170.0F : 235.0F;
      } else if (var0 <= 90.0F) {
         return var2 ? 330.0F : 470.0F;
      } else {
         return var2 ? 650.0F : 900.0F;
      }
   }

   private static float C(float var0, float var1, boolean var2) {
      if (var1 <= 8.0F) {
         return var2 ? 2500.0F : 3500.0F;
      } else if (var1 <= 30.0F) {
         return var2 ? 4500.0F : 6200.0F;
      } else if (var0 <= 6.0F) {
         return var2 ? 1600.0F : 2200.0F;
      } else if (var0 <= 20.0F) {
         return var2 ? 2300.0F : 3200.0F;
      } else if (var0 <= 45.0F) {
         return var2 ? 800.0F : 1100.0F;
      } else if (var0 <= 90.0F) {
         return var2 ? 1700.0F : 2300.0F;
      } else {
         return var2 ? 3100.0F : 4200.0F;
      }
   }

   private static float A(float var0, float var1, boolean var2) {
      float var3 = var1 <= 8.0F ? 4.0F : (var1 <= 30.0F ? 9.0F : (var0 <= 20.0F ? 16.0F : 24.0F));
      return (var2 ? 48000.0F : 60000.0F) * var3;
   }

   private static float A(float var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      if (Math.abs(var0) <= 0.03F) {
         return 0.0F;
      }

      float var7 = (float)Math.sqrt(2.0F * var4 * Math.abs(var0));
      float var8 = Math.copySign(Math.min(var3, var7), var0);
      float var9 = Math.max(0.012F, var6 * 2.0F);
      float var10 = MathHelper.clamp((var8 - var1) / var9, -var4, var4);
      float var11 = var5 * var6;
      return var2 < var10 ? Math.min(var2 + var11, var10) : Math.max(var2 - var11, var10);
   }

   private static float A(float var0, float var1, float var2, float var3, float var4, float var5) {
      if (Math.abs(var0) <= 0.03F) {
         return 0.0F;
      }

      float var6 = (float)Math.sqrt(2.0F * var4 * Math.abs(var0));
      float var7 = Math.copySign(Math.min(var3, var6), var0);
      float var8 = var1 + var2 * var5;
      if (var1 <= var7 && var8 > var7 || var1 >= var7 && var8 < var7) {
         var8 = var7;
      }

      return MathHelper.clamp(var8, -var3, var3);
   }

   private static void h(MinecraftClient var0) {
      if (var0 != null && var0.options != null) {
         var0.options.forwardKey.setPressed(E(var0, 87));
         var0.options.backKey.setPressed(E(var0, 83));
         var0.options.leftKey.setPressed(E(var0, 65));
         var0.options.rightKey.setPressed(E(var0, 68));
         var0.options.jumpKey.setPressed(E(var0, 32));
         var0.options.sprintKey.setPressed(E(var0, 341));
         if (Ǌ) {
            A(var0, E(var0, 340));
            Ǌ = false;
         }

         ý = false;
         Ť = -1;
         X = -1;
      }
   }

   private static boolean E(MinecraftClient var0, int var1) {
      try {
         return var0 != null && var0.getWindow() != null && GLFW.glfwGetKey(var0.getWindow().getHandle(), var1) == 1;
      } catch (Throwable var2) {
         return false;
      }
   }

   private static void A(MinecraftClient var0, boolean var1) {
      if (var0 != null && var0.options != null) {
         var0.options.sneakKey.setPressed(var1);
      }
   }

   private static boolean M(MinecraftClient var0) {
      return d() && A(var0, U, K);
   }

   private static boolean ª(MinecraftClient var0) {
      if (d() && var0 != null && var0.world != null) {
         BlockPos var1 = B(K);
         return U.equals(var1) && A(K) != null;
      } else {
         return false;
      }
   }

   private static boolean A(MinecraftClient var0, BlockPos var1, int[] var2) {
      return A(var0, var1, var0.world.getBlockState(var1), var2);
   }

   private static boolean C(BlockState var0, BlockState var1) {
      return var0 == var1 || var0 != null && var1 != null && var0.equals(var1);
   }

   private static boolean J(int[] var0) {
      if (var0 != null && Ƨ != null && var0[1] >= 0 && var0[1] + 1 < Ƨ.Q) {
         BlockState var1 = A(var0);
         BlockState var2 = A(new int[]{var0[0], var0[1] + 1, var0[2]});
         return A(var1) && A(var2);
      } else {
         return false;
      }
   }

   private static boolean A(BlockState var0) {
      return var0 != null && (var0.isOf(Blocks.WATER) || var0.isOf(Blocks.BUBBLE_COLUMN));
   }

   private static boolean A(BlockState var0, int[] var1) {
      return C(var0, A(var1)) || J(var1) && !C(var1) && D(var0);
   }

   private static boolean A(MinecraftClient var0, BlockPos var1, BlockState var2, int[] var3) {
      if (!A(var2, var3)) {
         return false;
      }

      int var4 = K(var3);
      return var4 < 0 || A(var0, var1, var4);
   }

   private static int K(int[] var0) {
      return var0 != null && Ƨ != null ? Ƨ.E(var0[0], var0[1], var0[2]) : -1;
   }

   private static boolean E(MinecraftClient var0, BlockPos var1, int[] var2) {
      int var3 = K(var2);
      return var3 >= 0 && A(var0.world.getBlockState(var1), var2) && !A(var0, var1, var3);
   }

   private static boolean A(MinecraftClient var0, BlockPos var1, int var2) {
      if (var0 != null && var0.world != null && var1 != null) {
         Integer var3 = Ļ.get(var1.asLong());
         if (var3 != null) {
            return var3 == var2;
         }

         if (ŀ.contains(var1.asLong())) {
            return false;
         }

         if (var0.world.getBlockEntity(var1) instanceof CrafterBlockEntity var5) {
            int var6 = 0;

            for (int var7 = 0; var7 < 9; var7++) {
               if (var5.isSlotDisabled(var7)) {
                  var6 |= 1 << var7;
               }
            }

            if (var6 == var2) {
               Ļ.put(var1.asLong(), var6);
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean D(BlockState var0, BlockState var1) {
      if (var0 != null && var1 != null && var0.getBlock() == var1.getBlock() && !C(var0, var1)) {
         String var2 = String.valueOf(var1.getBlock().asItem());
         boolean var3 = false;

         for (Entry var4 : var1.getEntries().entrySet()) {
            Property var6 = (Property)var4.getKey();
            Object var7 = var4.getValue();
            Object var8 = var0.getEntries().get(var6);
            if (var7 == null ? var8 != null : !var7.equals(var8)) {
               String var9 = var6.getName();
               if (A(var2, var9)) {
                  var3 = true;
               } else if (!H(var9)) {
                  return false;
               }
            }
         }

         return var3;
      } else {
         return false;
      }
   }

   private static boolean A(String var0, String var1) {
      if (var0 == null || var1 == null) {
         return false;
      } else if (var0.contains("repeater")) {
         return var1.equals("delay");
      } else if (var0.contains("comparator")) {
         return var1.equals("mode");
      } else if (!var0.contains("lever") && !var0.contains("button")) {
         return (var0.contains("iron_") || !var0.contains("trapdoor") && !var0.contains("door")) && !var0.contains("fence_gate")
            ? var0.contains("note_block") && var1.equals("note")
            : var1.equals("open");
      } else {
         return var1.equals("powered");
      }
   }

   private static boolean H(String var0) {
      return var0 != null
         && (
            var0.equals("powered")
               || var0.equals("lit")
               || var0.equals("locked")
               || var0.equals("extended")
               || var0.equals("triggered")
               || var0.equals("enabled")
         );
   }

   private static boolean E(BlockState var0, BlockState var1) {
      if (var0 != null && var1 != null && var0.getBlock() == var1.getBlock() && !C(var0, var1)) {
         boolean var2 = false;

         for (Entry var3 : var1.getEntries().entrySet()) {
            Property var5 = (Property)var3.getKey();
            Object var6 = var3.getValue();
            Object var7 = var0.getEntries().get(var5);
            if (var6 == null ? var7 != null : !var6.equals(var7)) {
               if (!H(var5.getName())) {
                  return false;
               }

               var2 = true;
            }
         }

         return var2;
      } else {
         return false;
      }
   }

   private static BlockPos B(int[] var0) {
      return Ǘ.add(var0[0], var0[1], var0[2]);
   }

   private static BlockState A(int[] var0) {
      return var0 != null
            && var0[1] >= 0
            && var0[1] < Ƨ.Q
            && var0[2] >= 0
            && var0[2] < Ƨ.F
            && var0[0] >= 0
            && var0[0] < Ƨ.D
            && Ƨ.A[var0[1]] != null
            && Ƨ.A[var0[1]][var0[2]] != null
         ? Ƨ.A[var0[1]][var0[2]][var0[0]]
         : null;
   }

   private static boolean K() {
      if (Ƨ != null && Ƨ.E() && K != null) {
         BlockState var0 = A(K);
         if (var0 != null && !var0.isAir()) {
            String var1 = Registries.BLOCK.getId(var0.getBlock()).toString();
            return var1.endsWith("_carpet");
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static Item H(int[] var0) {
      BlockState var1 = A(var0);
      if (var1 == null || var1.isAir()) {
         return Items.AIR;
      }

      if (J(var0) && !C(var0)) {
         return Items.AIR;
      }

      if (!C(var0)) {
         Item var4 = var1.getBlock().asItem();
         if (var4 != null && var4 != Items.AIR) {
            return var4;
         } else if (var1.isOf(Blocks.WATER) && var1.getFluidState().isStill()) {
            return Items.WATER_BUCKET;
         } else {
            return var1.isOf(Blocks.LAVA) && var1.getFluidState().isStill() ? Items.LAVA_BUCKET : Items.AIR;
         }
      } else {
         MinecraftClient var2 = MinecraftClient.getInstance();
         BlockState var3 = var2 != null && var2.world != null && Ǘ != null ? var2.world.getBlockState(B(var0)) : null;
         if (B(var3)) {
            return Items.AIR;
         } else if (D(var3)) {
            return J("kelp");
         } else {
            return M(var0) ? Items.WATER_BUCKET : Items.AIR;
         }
      }
   }

   private static Item J(String var0) {
      try {
         return Registries.ITEM.getEntry(Identifier.of("minecraft", var0)).map(var0x -> (Item)var0x.value()).orElse(Items.AIR);
      } catch (Throwable var1) {
         return Items.AIR;
      }
   }

   private static boolean C(int[] var0) {
      BlockState var1 = A(var0);
      return var1 != null && var1.isOf(Blocks.BUBBLE_COLUMN);
   }

   private static boolean M(int[] var0) {
      return var0 != null && (var0[1] + 1 >= Ƨ.Q || !A(A(new int[]{var0[0], var0[1] + 1, var0[2]})));
   }

   private static boolean D(int[] var0) {
      return var0 != null && (var0[1] <= 0 || !C(new int[]{var0[0], var0[1] - 1, var0[2]}));
   }

   private static boolean B(BlockState var0) {
      if (var0 == null) {
         return false;
      }

      Item var1 = var0.getBlock().asItem();
      return var1 != null && String.valueOf(var1).contains("kelp");
   }

   private static boolean C(MinecraftClient var0, int[] var1) {
      if (var0 != null && var0.world != null && C(var1)) {
         int var2 = var1[1];
         int var3 = var1[1];

         while (var2 > 0 && C(new int[]{var1[0], var2 - 1, var1[2]})) {
            var2--;
         }

         while (var3 + 1 < Ƨ.Q && C(new int[]{var1[0], var3 + 1, var1[2]})) {
            var3++;
         }

         for (int var4 = var2; var4 <= var3; var4++) {
            if (!B(var0.world.getBlockState(B(new int[]{var1[0], var4, var1[2]})))) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private static boolean E(MinecraftClient var0, int[] var1) {
      return C(var1) && var0 != null && var0.world != null && B(var0.world.getBlockState(B(var1))) ? !D(var1) || !C(var0, var1) : false;
   }

   private static boolean B(Item var0) {
      return var0 == Items.WATER_BUCKET || var0 == Items.LAVA_BUCKET;
   }

   private static boolean L(int[] var0) {
      return B(H(var0));
   }

   private static boolean N(int[] var0) {
      Item var1 = H(var0);
      if (var1 == null) {
         return false;
      }

      String var2 = String.valueOf(var1);
      BlockState var3 = A(var0);
      Object var4 = A(var3, Properties.CHEST_TYPE);
      return var2.contains("chest") && var4 != null
         ? A(var4) == 0
         : var2.contains("hopper")
            || var2.contains("repeater")
            || var2.contains("comparator")
            || var2.contains("observer")
            || var2.contains("piston")
            || var2.contains("dispenser")
            || var2.contains("dropper")
            || var2.contains("lever")
            || var2.contains("button")
            || var2.contains("pressure_plate")
            || var2.contains("rail")
            || var2.contains("tripwire")
            || var2.contains("redstone");
   }

   private static boolean A(MinecraftClient var0, BlockPos var1, BlockState var2) {
      if (var0.world.getBlockEntity(var1) == null && A(var2, Properties.CHEST_TYPE) == null && A(var2, Properties.HOPPER_FACING) == null) {
         String var3 = String.valueOf(var2.getBlock().asItem());
         return var3.contains("crafting_table")
            || var3.contains("stonecutter")
            || var3.contains("loom")
            || var3.contains("cartography_table")
            || var3.contains("grindstone")
            || var3.contains("smithing_table")
            || var3.contains("anvil")
            || var3.contains("enchanting_table")
            || var3.contains("jukebox")
            || var3.contains("note_block")
            || var3.contains("bell")
            || var3.contains("respawn_anchor")
            || var3.contains("bed")
            || var3.contains("cake")
            || var3.contains("door")
            || var3.contains("trapdoor")
            || var3.contains("fence_gate")
            || var3.contains("button")
            || var3.contains("lever");
      } else {
         return true;
      }
   }

   private static double O(int[] var0) {
      Item var1 = H(var0);
      if (var1 == null) {
         return 0.0;
      } else {
         String var2 = String.valueOf(var1);
         if (var2.contains("chest")) {
            return -60.0;
         } else if (var2.contains("hopper")) {
            return -50.0;
         } else if (var2.contains("redstone")
            || var2.contains("repeater")
            || var2.contains("comparator")
            || var2.contains("observer")
            || var2.contains("piston")
            || var2.contains("dispenser")
            || var2.contains("dropper")
            || var2.contains("lever")
            || var2.contains("button")
            || var2.contains("pressure_plate")
            || var2.contains("rail")
            || var2.contains("tripwire")) {
            return -40.0;
         } else if (var2.contains("glass")) {
            return 15.0;
         } else if (var2.contains("glow_lichen")) {
            return 30.0;
         } else {
            return B(var1) ? 1000.0 : 0.0;
         }
      }
   }

   private static boolean D(MinecraftClient var0, int[] var1) {
      if (!L(var1)) {
         return true;
      }

      Direction[] var2;
      int var3 = (var2 = Direction.values()).length;

      for (int var4 = 0; var4 < var3; var4++) {
         Direction var5 = var2[var4];
         int var6 = var1[0] + var5.getOffsetX();
         int var7 = var1[1] + var5.getOffsetY();
         int var8 = var1[2] + var5.getOffsetZ();
         if (var6 >= 0 && var7 >= 0 && var8 >= 0 && var6 < Ƨ.D && var7 < Ƨ.Q && var8 < Ƨ.F) {
            BlockState var9 = Ƨ.A[var7][var8][var6];
            if (var9 != null && !var9.isAir() && !D(var9) && !C(var9) && !C(var0.world.getBlockState(Ǘ.add(var6, var7, var8)), var9)) {
               return false;
            }
         }
      }

      return true;
   }

   private static boolean B(MinecraftClient var0, int[] var1) {
      BlockState var2 = A(var1);
      if (var2 != null && var2.isOf(Blocks.GLOW_LICHEN)) {
         BlockPos var3 = B(var1);
         boolean var4 = false;
         Direction[] var5;
         int var6 = (var5 = Direction.values()).length;

         for (int var7 = 0; var7 < var6; var7++) {
            Direction var8 = var5[var7];
            Property var9 = B(var8);
            if (Boolean.TRUE.equals(A(var2, var9))) {
               var4 = true;
               if (!L(var0, var3.offset(var8))) {
                  return false;
               }
            }
         }

         return var4;
      } else {
         return true;
      }
   }

   private static boolean G(int[] var0) {
      BlockState var1 = A(var0);
      if (var1 != null && var1.isOf(Blocks.GLOW_LICHEN)) {
         Direction[] var2;
         int var3 = (var2 = Direction.values()).length;

         for (int var4 = 0; var4 < var3; var4++) {
            Direction var5 = var2[var4];
            Property var6 = B(var5);
            if (Boolean.TRUE.equals(A(var1, var6)) && var0[1] + var5.getOffsetY() > var0[1] && var0[1] + var5.getOffsetY() < Ƨ.Q) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean E(int[] var0) {
      BlockState var1 = A(var0);
      return var1 != null && !var1.getFluidState().isEmpty() && H(var0) == Items.AIR;
   }

   private static boolean D(BlockState var0) {
      return var0 == null ? false : var0.getFluidState().getFluid() == Fluids.WATER || var0.getFluidState().getFluid() == Fluids.FLOWING_WATER;
   }

   private static boolean C(BlockState var0) {
      return var0 == null ? false : var0.getFluidState().getFluid() == Fluids.LAVA || var0.getFluidState().getFluid() == Fluids.FLOWING_LAVA;
   }

   private static boolean B(MinecraftClient var0, BlockPos var1, int[] var2) {
      if (var0 != null && var0.world != null && var1 != null && var2 != null) {
         BlockState var3 = A(var2);
         BlockState var4 = var0.world.getBlockState(var1);
         if (var3 == null || var4 == null || A(var4, var2)) {
            return false;
         } else if (var3.isOf(Blocks.BUBBLE_COLUMN)) {
            return false;
         } else {
            return D(var3) ? D(var4) : C(var3) && C(var4);
         }
      } else {
         return false;
      }
   }

   private static boolean F(MinecraftClient var0, BlockPos var1, int[] var2) {
      return K(var0, var1) || C(var0, var1, var2);
   }

   private static boolean A(BlockState var0, BlockState var1, Property<?> var2) {
      Object var3 = A(var0, var2);
      Object var4 = A(var1, var2);
      return var3 == null && var4 == null || var3 != null && var3.equals(var4);
   }

   private static boolean D(MinecraftClient var0, BlockPos var1, int[] var2) {
      if (var0 != null && var0.world != null && var1 != null && var2 != null) {
         BlockState var3 = A(var2);
         BlockState var4 = var0.world.getBlockState(var1);
         if (!A(var4, var3)) {
            return false;
         }

         BlockPos var5 = B(var1, var2);
         return var5 != null && K(var0, var5);
      } else {
         return false;
      }
   }

   private static boolean I(int[] var0) {
      BlockState var1 = A(var0);
      Object var2 = A(var1, Properties.CHEST_TYPE);
      return var2 != null && A(var2) != 0;
   }

   private static void Ô(MinecraftClient var0) {
      if (U != null && K != null) {
         BlockPos var1 = B(U, K);
         if (var1 != null) {
            int var2 = var1.getX() - Ǘ.getX();
            int var3 = var1.getY() - Ǘ.getY();
            int var4 = var1.getZ() - Ǘ.getZ();
            if (var2 >= 0 && var3 >= 0 && var4 >= 0 && var2 < Ƨ.D && var3 < Ƨ.Q && var4 < Ƨ.F) {
               int[] var5 = new int[]{var2, var3, var4};
               if (!A(var0, var1, var5)) {
                  ś = var1.asLong();
                  Ħ.remove(ś);
                  ƌ.remove(ś);
                  Ž = Ǣ;
                  ƶ.add(U.asLong());
                  ƶ.add(ś);
                  Ĳ.removeIf(var0x -> B(var0x).asLong() == ś);
                  Ĳ.add(0, var5);
                  G("COMPOUND pinned current=" + U.toShortString() + " next=" + var1.toShortString());
               }
            }
         }
      }
   }

   private static BlockPos B(BlockPos var0, int[] var1) {
      BlockState var2 = A(var1);
      if (var0 != null && var2 != null && I(var1)) {
         int var3 = A(A(var2, Properties.CHEST_TYPE));
         Direction[] var4;
         int var5 = (var4 = new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST}).length;

         for (int var6 = 0; var6 < var5; var6++) {
            Direction var7 = var4[var6];
            int var8 = var1[0] + var7.getOffsetX();
            int var9 = var1[2] + var7.getOffsetZ();
            if (var8 >= 0 && var9 >= 0 && var8 < Ƨ.D && var9 < Ƨ.F) {
               BlockState var10 = Ƨ.G(var8, var1[1], var9);
               if (var10 != null && var10.getBlock() == var2.getBlock()) {
                  int var11 = A(A(var10, Properties.CHEST_TYPE));
                  if (var11 != 0 && var11 != var3 && A(var10, var2, Properties.HORIZONTAL_FACING)) {
                     return var0.offset(var7);
                  }
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static boolean B(BlockState var0, BlockState var1) {
      return var0 != null && var1 != null && A(var1, Properties.HOPPER_FACING) != null && var0.getBlock() == var1.getBlock()
         ? A(var0, var1, Properties.HOPPER_FACING) && A(var0, var1, Properties.WATERLOGGED)
         : false;
   }

   private static boolean A(BlockState var0, BlockState var1) {
      if (var1 != null && var0 != null && var1.getBlock() == var0.getBlock()) {
         Object var2 = A(var1, Properties.CHEST_TYPE);
         Object var3 = A(var0, Properties.CHEST_TYPE);
         return var2 != null && var3 != null && A(var2) != 0 && A(var3) == 0
            ? A(var1, var0, Properties.HORIZONTAL_FACING) && A(var1, var0, Properties.WATERLOGGED)
            : false;
      } else {
         return false;
      }
   }

   private static boolean A(MinecraftClient var0, BlockState var1, BlockState var2) {
      if (A(var1, var2) && var0 != null && var0.world != null && U != null && K != null) {
         BlockPos var3 = B(U, K);
         return var3 != null && K(var0, var3);
      } else {
         return false;
      }
   }

   private static int A(Object var0) {
      return var0 instanceof Enum var1 ? var1.ordinal() : -1;
   }

   private static boolean C(MinecraftClient var0, BlockPos var1, int[] var2) {
      if (var0 != null && var0.world != null && var1 != null && var2 != null) {
         BlockState var3 = A(var2);
         BlockState var4 = var0.world.getBlockState(var1);
         return !C(var4, var3) && F(var4, var3);
      } else {
         return false;
      }
   }

   private static boolean F(BlockState var0, BlockState var1) {
      if (var1 != null && var0 != null && var1.isOf(Blocks.GLOW_LICHEN) && var0.isOf(Blocks.GLOW_LICHEN) && A(var1, var0, Properties.WATERLOGGED)) {
         boolean var2 = false;
         Direction[] var3;
         int var4 = (var3 = Direction.values()).length;

         for (int var5 = 0; var5 < var4; var5++) {
            Direction var6 = var3[var5];
            Property var7 = B(var6);
            boolean var8 = Boolean.TRUE.equals(A(var1, var7));
            boolean var9 = Boolean.TRUE.equals(A(var0, var7));
            if (var9 && !var8) {
               return false;
            }

            var2 |= var8 && !var9;
         }

         return var2;
      } else {
         return false;
      }
   }

   private static boolean L(MinecraftClient var0, BlockPos var1) {
      BlockState var2 = var0.world.getBlockState(var1);
      return var2 != null && !var2.isAir() && !var2.isReplaceable();
   }

   private static boolean J(MinecraftClient var0, BlockPos var1) {
      return L(var0, var1) ? true : U != null && K != null && C(K) && H(K) == J("kelp") && var1.equals(U.down()) && B(var0.world.getBlockState(var1));
   }

   private static boolean K(MinecraftClient var0, BlockPos var1) {
      BlockState var2 = var0.world.getBlockState(var1);
      return var2 == null || var2.isAir() || var2.isReplaceable();
   }

   private static boolean E(MinecraftClient var0, BlockPos var1) {
      return K(var0, var1) && K(var0, var1.up()) && L(var0, var1.down()) && A(var0, A(var1), U);
   }

   private static BlockPos U(MinecraftClient var0) {
      if (var0 != null && var0.player != null) {
         BlockPos var1 = var0.player.getBlockPos();
         if (I(var0, var1)) {
            return var1;
         }

         Vec3d var2 = var0.player.getEntityPos();
         BlockPos var3 = var1.up();
         if (Math.abs(var2.y - var3.getY()) <= 0.55 && I(var0, var3)) {
            return var3;
         }

         BlockPos var4 = var1.down();
         return Math.abs(var2.y - var4.getY()) <= 0.55 && I(var0, var4) ? var4 : var1;
      } else {
         return BlockPos.ORIGIN;
      }
   }

   private static boolean D(MinecraftClient var0, BlockPos var1, BlockPos var2) {
      if (var1 != null && var2 != null) {
         if (var1.getY() != var2.getY()) {
            int var12 = Math.max(Math.abs(var2.getX() - var1.getX()), Math.abs(var2.getZ() - var1.getZ()));
            if (var12 <= 1 && E(var0, var2)) {
               return var2.getY() > var1.getY() && !K(var0, var1.up().up()) ? false : var2.getY() >= var1.getY() - 1 || I(var0, var1, var2);
            } else {
               return false;
            }
         } else {
            int var3 = Integer.compare(var2.getX(), var1.getX());
            int var4 = Integer.compare(var2.getZ(), var1.getZ());
            int var5 = var1.getX();
            int var6 = var1.getY();
            int var7 = var1.getZ();
            int var8 = 0;

            while ((var5 != var2.getX() || var7 != var2.getZ()) && var8++ < 64) {
               int var9 = var5;
               int var10 = var7;
               if (var5 != var2.getX()) {
                  var5 += var3;
               }

               if (var7 != var2.getZ()) {
                  var7 += var4;
               }

               BlockPos var11 = new BlockPos(var5, var6, var7);
               if (!E(var0, var11)) {
                  return false;
               }

               if (var5 != var9 && var7 != var10 && !E(var0, new BlockPos(var9, var6, var10), var11)) {
                  return false;
               }
            }

            return var8 < 64;
         }
      } else {
         return false;
      }
   }

   private static boolean I(MinecraftClient var0, BlockPos var1) {
      return K(var0, var1) && K(var0, var1.up()) && L(var0, var1.down()) && A(var0, A(var1), null);
   }

   private static boolean F(MinecraftClient var0, AutoBuildController.State6 var1) {
      if (var0 != null && var1 != null && U != null) {
         BlockState var2 = A(K);
         if (!E(var2)) {
            return true;
         }

         BlockPos var3 = var1.C;
         if (G(var0, var1)) {
            var3 = U(var0);
         }

         if (Ê != Ƅ) {
            ǰ.clear();
            Ê = Ƅ;
         }

         long var4 = U.asLong() ^ Long.rotateLeft(C(var1), 11) ^ Long.rotateLeft(var3.asLong(), 37) ^ Long.rotateLeft(H(var0, U, var3), 51);
         Boolean var6 = ǰ.get(var4);
         if (var6 != null) {
            return var6;
         }

         boolean var7 = C(var0, var3, U, var2);
         if (ǰ.size() >= 4096) {
            ǰ.clear();
         }

         ǰ.put(var4, var7);
         return var7;
      } else {
         return false;
      }
   }

   private static boolean E(BlockState var0) {
      return var0 != null && !var0.isAir() && !var0.isReplaceable() && !D(var0) && !C(var0) && !var0.isOf(Blocks.GLOW_LICHEN);
   }

   private static boolean C(MinecraftClient var0, BlockPos var1, BlockPos var2, BlockState var3) {
      if (var0 == null || var1 == null || Ǘ == null || Ƨ == null) {
         return false;
      }

      if (B(var0, var1, var2, var3)) {
         return true;
      }

      ArrayList var4 = new ArrayList();
      LinkedHashSet var5 = new LinkedHashSet();
      var4.add(var1);
      var5.add(var1.asLong());
      int var6 = Ǘ.getX() - 3;
      int var7 = Ǘ.getX() + Ƨ.D + 2;
      int var8 = Ǘ.getZ() - 3;
      int var9 = Ǘ.getZ() + Ƨ.F + 2;
      int var10 = Ǘ.getY() - 1;
      int var11 = Ǘ.getY() + Ƨ.Q + 3;
      int[][] var12 = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

      for (int var13 = 0; var13 < var4.size() && var13 < 2500; var13++) {
         BlockPos var14 = (BlockPos)var4.get(var13);
         int[][] var15 = var12;
         int var16 = var12.length;

         for (int var17 = 0; var17 < var16; var17++) {
            int[] var18 = var15[var17];
            int[] var19;
            int var20 = (var19 = new int[]{0, 1, -1, -2, -3}).length;

            for (int var21 = 0; var21 < var20; var21++) {
               int var22 = var19[var21];
               BlockPos var23 = new BlockPos(var14.getX() + var18[0], var14.getY() + var22, var14.getZ() + var18[1]);
               if (var23.getX() >= var6
                  && var23.getX() <= var7
                  && var23.getZ() >= var8
                  && var23.getZ() <= var9
                  && var23.getY() >= var10
                  && var23.getY() <= var11
                  && !var5.contains(var23.asLong())
                  && A(var0, var23, var2, var3)
                  && (var22 <= 0 || G(var0, var14.up().up(), var2))
                  && (var22 >= -1 || A(var0, var14, var23, var2))) {
                  var5.add(var23.asLong());
                  if (B(var0, var23, var2, var3)) {
                     return true;
                  }

                  var4.add(var23);
               }
            }
         }
      }

      return false;
   }

   private static boolean A(MinecraftClient var0, BlockPos var1, BlockPos var2, BlockState var3) {
      if (G(var0, var1, var2) && G(var0, var1.up(), var2)) {
         BlockPos var4 = var1.down();
         boolean var5 = L(var0, var4) || var4.equals(var2) && E(var3);
         return var5 && A(var0, A(var1), var2);
      } else {
         return false;
      }
   }

   private static boolean G(MinecraftClient var0, BlockPos var1, BlockPos var2) {
      return !var1.equals(var2) && K(var0, var1);
   }

   private static boolean A(MinecraftClient var0, BlockPos var1, BlockPos var2, BlockPos var3) {
      for (int var4 = var2.getY() + 2; var4 <= var1.getY() + 1; var4++) {
         if (!G(var0, new BlockPos(var2.getX(), var4, var2.getZ()), var3)) {
            return false;
         }
      }

      return true;
   }

   private static boolean B(MinecraftClient var0, BlockPos var1, BlockPos var2, BlockState var3) {
      if (!A(var0, var1, var2, var3)) {
         return false;
      }

      if (!E(var1)) {
         int[][] var10 = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
         int[][] var11 = var10;
         int var12 = var10.length;

         for (int var13 = 0; var13 < var12; var13++) {
            int[] var14 = var11[var13];
            BlockPos var15 = new BlockPos(var1.getX() + var14[0], var1.getY(), var1.getZ() + var14[1]);
            if (!E(var15) && A(var0, var15, var2, var3)) {
               return true;
            }
         }

         return false;
      } else {
         BlockPos var4 = var1.down();
         if (!H(var4)) {
            return false;
         }

         int var5 = var4.getX() - Ǘ.getX();
         int var6 = var4.getY() - Ǘ.getY();
         int var7 = var4.getZ() - Ǘ.getZ();
         BlockState var8 = Ƨ.G(var5, var6, var7);
         boolean var9 = var4.equals(var2) ? C(var8, var3) : C(var0.world.getBlockState(var4), var8);
         return var9 && var8 != null && !var8.isAir() && A(var5, var6, var7);
      }
   }

   private static boolean K(MinecraftClient var0, BlockPos var1, BlockPos var2) {
      long var3 = var1.asLong() ^ Long.rotateLeft(var2.asLong(), 23);
      long var5 = F(var0, var1, var2);
      AutoBuildController.State5 var7 = ā.get(var3);
      if (var7 != null) {
         if (var7.A == var5 && Ņ < var7.C) {
            Í.clear();
            return false;
         }

         ā.remove(var3);
      }

      long var8 = System.nanoTime();
      B("PATH_REQUEST", "start", var1 == null ? "null" : var1.toShortString(), "goal", var2 == null ? "null" : var2.toShortString());
      Í.clear();
      if (var1.equals(var2)) {
         B("PATH_SUCCESS", "nodes", "0", "elapsedMs", "0");
         return true;
      }

      int var10 = Math.min(Math.min(var1.getX(), var2.getX()), Ǘ.getX() - 4);
      int var11 = Math.max(Math.max(var1.getX(), var2.getX()), Ǘ.getX() + Ƨ.D + 3);
      int var12 = Math.min(Math.min(var1.getZ(), var2.getZ()), Ǘ.getZ() - 4);
      int var13 = Math.max(Math.max(var1.getZ(), var2.getZ()), Ǘ.getZ() + Ƨ.F + 3);
      int var14 = Math.min(Math.min(var1.getY(), var2.getY()), Ǘ.getY() - 1);
      int var15 = Math.max(Math.max(var1.getY(), var2.getY()), Ǘ.getY() + Ƨ.Q + 2);
      PriorityQueue var16 = new PriorityQueue<>(Comparator.comparingLong((long[] var0x) -> var0x[2]));
      LinkedHashMap var17 = new LinkedHashMap();
      LinkedHashMap var18 = new LinkedHashMap();
      LinkedHashMap var19 = new LinkedHashMap();
      long var20 = var1.asLong();
      long var22 = var2.asLong();
      int var24 = Math.abs(var1.getX() - var2.getX()) + Math.abs(var1.getY() - var2.getY()) * 2 + Math.abs(var1.getZ() - var2.getZ());
      int var25 = H();
      boolean var26 = var2.getY() < var25;
      var16.add(new long[]{var20, 0L, var24});
      var17.put(var20, var20);
      var18.put(var20, var1);
      var19.put(var20, 0);
      int[][] var27 = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};
      int var28 = 0;
      int var29 = Math.min(12000, Math.max(0, 24000 - ǈ));

      while (!var16.isEmpty() && var28++ < var29) {
         ǈ++;
         long[] var30 = (long[])var16.remove();
         long var31 = var30[0];
         Integer var33 = (Integer)var19.get(var31);
         if (var33 != null && var33 == (int)var30[1]) {
            BlockPos var34 = (BlockPos)var18.get(var31);
            if (var34 != null) {
               if (var31 == var22) {
                  long var54 = var22;

                  while (var54 != var20) {
                     BlockPos var55 = (BlockPos)var18.get(var54);
                     if (var55 == null) {
                        return false;
                     }

                     Í.add(0, var55);
                     Long var56 = (Long)var17.get(var54);
                     if (var56 == null || var56 == var54) {
                        return false;
                     }

                     var54 = var56;
                  }

                  A(var0, var1);
                  B("PATH_SUCCESS", "nodes", Integer.toString(Í.size()), "elapsedMs", Long.toString((System.nanoTime() - var8) / 1000000L));
                  ā.remove(var3);
                  return true;
               }

               int[][] var35 = var27;
               int var36 = var27.length;

               for (int var37 = 0; var37 < var36; var37++) {
                  int[] var38 = var35[var37];
                  int[] var39;
                  int var40 = (var39 = new int[]{0, 1, -1, -2, -3}).length;

                  for (int var41 = 0; var41 < var40; var41++) {
                     int var42 = var39[var41];
                     BlockPos var43 = new BlockPos(var34.getX() + var38[0], var34.getY() + var42, var34.getZ() + var38[1]);
                     int var44 = var43.getX();
                     int var45 = var43.getY();
                     int var46 = var43.getZ();
                     if (var44 >= var10
                        && var44 <= var11
                        && var45 >= var14
                        && var45 <= var15
                        && var46 >= var12
                        && var46 <= var13
                        && (var26 || var1.getY() < var25 || var45 >= var25)) {
                        long var47 = var43.asLong();
                        if (E(var0, var43)
                           && (var38[0] == 0 || var38[1] == 0 || var42 == 0 && E(var0, var34, var43))
                           && (var42 <= 0 || K(var0, var34.up().up()))
                           && (var42 >= -1 || I(var0, var34, var43))
                           && (var42 > -2 || var45 >= var2.getY() || !E(var43))) {
                           int var49 = !var26 && var42 < 0 ? -var42 * 40 : 0;
                           int var50 = !var26 && var45 < var25 ? (var25 - var45) * 80 : 0;
                           int var51 = var33 + 1 + Math.abs(var42) + var49 + var50 + (var38[0] != 0 && var38[1] != 0 ? 1 : 0);
                           Integer var52 = (Integer)var19.get(var47);
                           if (var52 == null || var51 < var52) {
                              var17.put(var47, var31);
                              var18.put(var47, var43);
                              var19.put(var47, var51);
                              int var53 = Math.abs(var44 - var2.getX()) + Math.abs(var45 - var2.getY()) * 2 + Math.abs(var46 - var2.getZ());
                              var16.add(new long[]{var47, var51, var51 + var53});
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      if (var28 >= var29 && !var16.isEmpty()) {
         Ń = true;
      } else {
         ā.put(var3, new AutoBuildController.State5(ļ, var5, Ņ + 120, "no_route"));
      }

      B(
         "PATH_FAILURE",
         "reason",
         Ń ? "tick_budget" : "no_route",
         "explored",
         Integer.toString(var28),
         "elapsedMs",
         Long.toString((System.nanoTime() - var8) / 1000000L)
      );
      return false;
   }

   private static long F(MinecraftClient var0, BlockPos var1, BlockPos var2) {
      if (var0 != null && var0.world != null && var1 != null && var2 != null) {
         int var3 = var2.getX() - var1.getX();
         int var4 = var2.getY() - var1.getY();
         int var5 = var2.getZ() - var1.getZ();
         int var6 = Math.max(1, Math.max(Math.abs(var3), Math.max(Math.abs(var4), Math.abs(var5))));
         long var7 = -3750763034362895579L;
         long var9 = Long.MIN_VALUE;

         for (int var11 = 0; var11 <= var6; var11++) {
            double var12 = (double)var11 / var6;
            int var14 = (int)Math.round(var1.getX() + var3 * var12);
            int var15 = (int)Math.round(var1.getY() + var4 * var12);
            int var16 = (int)Math.round(var1.getZ() + var5 * var12);
            BlockPos var17 = new BlockPos(var14, var15, var16);
            if (var17.asLong() != var9) {
               var9 = var17.asLong();

               for (int var18 = -1; var18 <= 1; var18++) {
                  for (int var19 = -1; var19 <= 2; var19++) {
                     for (int var20 = -1; var20 <= 1; var20++) {
                        BlockState var21 = var0.world.getBlockState(var17.add(var18, var19, var20));
                        var7 ^= var21 == null ? 0 : var21.hashCode();
                        var7 *= 1099511628211L;
                     }
                  }
               }
            }
         }

         return var7;
      } else {
         return Long.MIN_VALUE;
      }
   }

   private static boolean I(MinecraftClient var0, BlockPos var1, BlockPos var2) {
      int var3 = var1.getY() + 1;

      for (int var4 = var2.getY() + 2; var4 <= var3; var4++) {
         if (!K(var0, new BlockPos(var2.getX(), var4, var2.getZ()))) {
            return false;
         }
      }

      return true;
   }

   private static boolean L(MinecraftClient var0, BlockPos var1, BlockPos var2) {
      BlockPos var3 = new BlockPos(var2.getX(), var1.getY(), var1.getZ());
      BlockPos var4 = new BlockPos(var1.getX(), var1.getY(), var2.getZ());
      return K(var0, var3) && K(var0, var3.up()) && K(var0, var4) && K(var0, var4.up());
   }

   private static boolean M(MinecraftClient var0, BlockPos var1, BlockPos var2) {
      return false;
   }

   private static boolean E(MinecraftClient var0, BlockPos var1, BlockPos var2) {
      if (!L(var0, var1, var2)) {
         return false;
      }

      BlockPos var3 = new BlockPos(var2.getX(), var1.getY(), var1.getZ());
      BlockPos var4 = new BlockPos(var1.getX(), var1.getY(), var2.getZ());
      return L(var0, var3.down()) && L(var0, var4.down());
   }

   private static void A(MinecraftClient var0, BlockPos var1) {
      if (Í.size() >= 3) {
         ArrayList var2 = new ArrayList();
         BlockPos var3 = var1;
         int var4 = Integer.MIN_VALUE;
         int var5 = Integer.MIN_VALUE;
         boolean var6 = false;

         for (BlockPos var7 : Í) {
            int var9 = Integer.signum(var7.getX() - var3.getX());
            int var10 = Integer.signum(var7.getZ() - var3.getZ());
            boolean var11 = M(var0, var3, var7);
            if (!var2.isEmpty() && !var6 && !var11 && var9 == var4 && var10 == var5 && var7.getY() == var3.getY()) {
               var2.set(var2.size() - 1, var7);
            } else {
               var2.add(var7);
            }

            var4 = var9;
            var5 = var10;
            var6 = var11;
            var3 = var7;
         }

         Í.clear();
         Í.addAll(var2);
      }
   }

   private static int Ý(MinecraftClient var0) {
      if (Ǣ >= 0 && Ǣ < Ƨ.Q && Ƨ.A[Ǣ] != null) {
         C(var0, Ǣ);
         return Ñ(var0);
      } else {
         ċ.clear();
         ǣ.clear();
         return 0;
      }
   }

   private static int Ñ(MinecraftClient var0) {
      ċ.clear();
      ǣ.clear();

      for (Entry var1 : Ó.entrySet()) {
         int[] var3 = (int[])var1.getValue();
         if (var3[1] == Ǣ && Ð.contains(var1.getKey())) {
            if (J(var3) && !ǥ) {
               ƃ.put((Long)var1.getKey(), ļ);
               Ǐ.put((Long)var1.getKey(), AutoBuildController.BlockVerification.DEPENDENCY_BLOCKED);
            } else if (E(var0, var3)) {
               ƃ.put((Long)var1.getKey(), ļ);
               Ǐ.put((Long)var1.getKey(), AutoBuildController.BlockVerification.DEPENDENCY_BLOCKED);
            } else {
               ǣ.add((Long)var1.getKey());
               if (!E(var3) || ǥ) {
                  if (L(var3) && !D(var0, var3)) {
                     ƃ.put((Long)var1.getKey(), ļ);
                     Ǐ.put((Long)var1.getKey(), AutoBuildController.BlockVerification.DEPENDENCY_BLOCKED);
                  } else {
                     if (!F(var0, B(var3))) {
                        ƃ.put((Long)var1.getKey(), ļ);
                        Ǐ.put((Long)var1.getKey(), AutoBuildController.BlockVerification.DEPENDENCY_BLOCKED);
                     }

                     ċ.put((Long)var1.getKey(), var3);
                  }
               }
            }
         }
      }

      B(false);
      A(false);
      return ǣ.size();
   }

   private static AutoBuildController.BlockVerification G(BlockState var0, BlockState var1) {
      if (var0 != null && !var0.isAir()) {
         return var1 != null && var0.getBlock() == var1.getBlock()
            ? AutoBuildController.BlockVerification.WRONG_STATE
            : AutoBuildController.BlockVerification.WRONG_BLOCK;
      } else {
         return AutoBuildController.BlockVerification.MISSING;
      }
   }

   private static void B(MinecraftClient var0, int var1, int var2, int var3) {
      if (var0 != null
         && var0.world != null
         && Ƨ != null
         && Ǘ != null
         && var2 >= 0
         && var2 < Ƨ.Q
         && var3 >= 0
         && var3 < Ƨ.F
         && var1 >= 0
         && var1 < Ƨ.D
         && Ƨ.A[var2] != null
         && Ƨ.A[var2][var3] != null) {
         BlockState var4 = Ƨ.A[var2][var3][var1];
         if (var4 != null && !var4.isAir()) {
            BlockPos var5 = Ǘ.add(var1, var2, var3);
            long var6 = var5.asLong();
            BlockState var8 = var0.world.getBlockState(var5);
            if (A(var0, var5, var8, new int[]{var1, var2, var3})) {
               Ð.remove(var6);
               Ǐ.put(var6, AutoBuildController.BlockVerification.CORRECT);
               Ó.remove(var6);
               ƃ.remove(var6);
            } else {
               Ð.add(var6);
               Ó.put(var6, new int[]{var1, var2, var3});
               if (ƃ.getOrDefault(var6, -1) == ļ) {
                  Ǐ.put(var6, AutoBuildController.BlockVerification.DEPENDENCY_BLOCKED);
               } else {
                  Ǐ.put(var6, G(var8, var4));
               }
            }
         }
      }
   }

   private static void C(MinecraftClient var0, int var1) {
      if (var1 >= 0 && var1 < Ƨ.Q && Ƨ.A[var1] != null) {
         for (int var2 = 0; var2 < Ƨ.F; var2++) {
            if (Ƨ.A[var1][var2] != null) {
               for (int var3 = 0; var3 < Ƨ.D; var3++) {
                  B(var0, var3, var1, var2);
               }
            }
         }
      }
   }

   private static void M(MinecraftClient var0, BlockPos var1) {
      if (var1 != null && Ǘ != null && Ƨ != null) {
         int var2 = var1.getX() - Ǘ.getX();
         int var3 = var1.getY() - Ǘ.getY();
         int var4 = var1.getZ() - Ǘ.getZ();

         for (int var5 = -1; var5 <= 1; var5++) {
            for (int var6 = -1; var6 <= 1; var6++) {
               for (int var7 = -1; var7 <= 1; var7++) {
                  B(var0, var2 + var7, var3 + var5, var4 + var6);
               }
            }
         }

         A(false);
      }
   }

   private static void C(MinecraftClient var0, String var1) {
      ù.A();
      ƃ.clear();

      for (int var2 = 0; var2 < Ƨ.Q; var2++) {
         if (Ƨ.A[var2] != null) {
            for (int var3 = 0; var3 < Ƨ.F; var3++) {
               if (Ƨ.A[var2][var3] != null) {
                  for (int var4 = 0; var4 < Ƨ.D; var4++) {
                     B(var0, var4, var2, var3);
                  }
               }
            }
         }
      }

      A(true);
      G("GLOBAL VERIFY reason=" + var1 + " remaining=" + Ð.size());
   }

   private static void A(boolean var0) {
      int var1 = Ð.size();
      if (var0 || ƕ != var1) {
         ƕ = var1;
         G("GLOBAL_REMAINING count=" + var1);
         B("GLOBAL_REMAINING", "count", Integer.toString(var1), "worldRevision", Integer.toString(ļ));
         G("GLOBAL_MISMATCH count=" + var1);
         B("GLOBAL_MISMATCH", "count", Integer.toString(var1), "worldRevision", Integer.toString(ļ));
      }
   }

   private static boolean o(MinecraftClient var0) {
      if (ǣ.isEmpty()) {
         return false;
      }

      for (int var1 = 0; var1 < Ƨ.F; var1++) {
         if (Ƨ.A[Ǣ][var1] != null) {
            for (int var2 = 0; var2 < Ƨ.D; var2++) {
               BlockPos var3 = Ǘ.add(var2, Ǣ, var1);
               if (ǣ.contains(var3.asLong()) && !E(new int[]{var2, Ǣ, var1})) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   private static void B(boolean var0) {
      if (Ǘ != null && Ƨ != null && Ǣ >= 0 && Ǣ < Ƨ.Q) {
         int var1 = ǣ.size();
         if (var0 || Ķ != Ǣ || Ǥ != var1) {
            Ķ = Ǣ;
            Ǥ = var1;
            int var2 = Ǘ.getY() + Ǣ;
            G("LAYER_REMAINING y=" + var2 + " count=" + var1);
            B("LAYER_REMAINING", "y", Integer.toString(var2), "count", Integer.toString(var1));
         }
      }
   }

   private static void y(MinecraftClient var0) {
      Ý(var0);
      Ï(var0);
   }

   private static void D(MinecraftClient var0) {
      ǋ.clear();

      for (Entry var1 : Ó.entrySet()) {
         long var3 = (Long)var1.getKey();
         int[] var5 = (int[])var1.getValue();
         if ((!J(var5) || ǥ) && !E(var0, var5) && var5[1] == Ǣ && Ð.contains(var3) && (!E(var5) || ǥ)) {
            BlockPos var6 = B(var5);
            AutoBuildController.BlockVerification var7 = Ǐ.getOrDefault(var3, AutoBuildController.BlockVerification.MISSING);
            boolean var8 = var7 == AutoBuildController.BlockVerification.WRONG_BLOCK
               || var7 == AutoBuildController.BlockVerification.WRONG_STATE
               || F(var0, var6);
            if (L(var5) && !D(var0, var5)) {
               var8 = false;
            }

            if (!var8) {
               ƃ.put(var3, ļ);
               Ǐ.put(var3, AutoBuildController.BlockVerification.DEPENDENCY_BLOCKED);
               if (!Ż || L(var5) || E(var5)) {
                  continue;
               }
            }

            if (var8 && var7 == AutoBuildController.BlockVerification.DEPENDENCY_BLOCKED) {
               BlockState var9 = var0.world.getBlockState(var6);
               Ǐ.put(var3, G(var9, A(var5)));
               ƃ.remove(var3);
            }

            ǋ.add(var5);
         }
      }

      Vec3d var10 = var0.player.getEntityPos();
      ǋ.sort(Comparator.comparingDouble(var1x -> {
         BlockPos var2 = B(var1x);
         double var3x = var2.getX() + 0.5 - var10.x;
         double var5x = var2.getY() + 0.5 - var10.y;
         double var7x = var2.getZ() + 0.5 - var10.z;
         double var9x = ƶ.contains(var2.asLong()) ? -80.0 : 0.0;
         return Math.sqrt(var3x * var3x + var7x * var7x) + Math.abs(var5x) * 1.25 + var9x + O(var1x);
      }));
      â.keySet().retainAll(Ð);
      Ħ.retainAll(Ð);
      ƌ.keySet().retainAll(Ð);
      ć.keySet().retainAll(Ð);
      ƶ.retainAll(Ð);
      if (Ĝ != ǋ.size()) {
         Ĝ = ǋ.size();
         G("ACTIVE_FRONTIER count=" + ǋ.size() + " global=" + ù.B() + " preferredLayer=" + Ǣ);
         B("ACTIVE_FRONTIER", "count", Integer.toString(ǋ.size()), "global", Integer.toString(ù.B()), "preferredLayer", Integer.toString(Ǣ));
      }

      boolean var11 = ù.B() > 0 && ù.B() <= 24;
      if (var11 && !ǎ) {
         ǎ = true;
         G("CLEANUP_START remaining=" + ù.B());
         B("CLEANUP_START", "remaining", Integer.toString(ù.B()));
      } else if (!var11 && ǎ) {
         if (ù.B() == 0) {
            G("CLEANUP_COMPLETE remaining=0");
            B("CLEANUP_COMPLETE", "remaining", "0");
         }

         ǎ = false;
      }
   }

   private static void Ï(MinecraftClient var0) {
      D(var0);
   }

   private static int D(MinecraftClient var0, int var1) {
      if (var1 >= 0 && var1 < Ƨ.Q && Ƨ.A[var1] != null) {
         int var2 = 0;

         for (int var3 = 0; var3 < Ƨ.F; var3++) {
            if (Ƨ.A[var1][var3] != null) {
               for (int var4 = 0; var4 < Ƨ.D; var4++) {
                  BlockState var5 = Ƨ.A[var1][var3][var4];
                  if (var5 != null && !var5.isAir()) {
                     int[] var6 = new int[]{var4, var1, var3};
                     BlockPos var7 = Ǘ.add(var4, var1, var3);
                     if (!A(var0, var7, var0.world.getBlockState(var7), var6)) {
                        var2++;
                     }
                  }
               }
            }
         }

         return var2;
      } else {
         return 0;
      }
   }

   private static int Å(MinecraftClient var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < Ƨ.Q; var2++) {
         if (Ƨ.A[var2] != null) {
            for (int var3 = 0; var3 < Ƨ.F; var3++) {
               if (Ƨ.A[var2][var3] != null) {
                  for (int var4 = 0; var4 < Ƨ.D; var4++) {
                     int[] var5 = new int[]{var4, var2, var3};
                     if (L(var5) || E(var5)) {
                        BlockState var10000 = Ƨ.A[var2][var3][var4];
                        BlockPos var6 = Ǘ.add(var4, var2, var3);
                        if (!A(var0, var6, var0.world.getBlockState(var6), var5)) {
                           var1++;
                        }
                     }
                  }
               }
            }
         }
      }

      return var1;
   }

   private static int Ð(MinecraftClient var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < Ƨ.Q; var2++) {
         if (Ƨ.A[var2] != null) {
            for (int var3 = 0; var3 < Ƨ.F; var3++) {
               if (Ƨ.A[var2][var3] != null) {
                  for (int var4 = 0; var4 < Ƨ.D; var4++) {
                     BlockState var5 = Ƨ.A[var2][var3][var4];
                     if (var5 != null
                        && !var5.isAir()
                        && A(var0, Ǘ.add(var4, var2, var3), var0.world.getBlockState(Ǘ.add(var4, var2, var3)), new int[]{var4, var2, var3})) {
                        var1++;
                     }
                  }
               }
            }
         }
      }

      return var1;
   }

   private static AutoBuildController.State Q(MinecraftClient var0) {
      if (Ů != null && Ņ - Ǆ < 10) {
         return Ů;
      }

      Ů = ¥(var0);
      Ǆ = Ņ;
      return Ů;
   }

   private static void S() {
      Ů = null;
      Ǆ = Integer.MIN_VALUE;
   }

   private static AutoBuildController.State ¥(MinecraftClient var0) {
      AutoBuildController.State var1 = new AutoBuildController.State();
      C(var0, "full_verify");

      for (Long var2 : Ð) {
         AutoBuildController.BlockVerification var4 = Ǐ.getOrDefault(var2, AutoBuildController.BlockVerification.MISSING);
         if (var4 == AutoBuildController.BlockVerification.MISSING) {
            var1.C++;
         } else if (var4 == AutoBuildController.BlockVerification.WRONG_STATE) {
            var1.B++;
            var1.A++;
         } else if (var4 == AutoBuildController.BlockVerification.WRONG_BLOCK) {
            var1.E++;
            var1.A++;
         } else {
            int[] var5 = Ó.get(var2);
            BlockState var6 = var5 == null ? null : A(var5);
            BlockState var7 = var0.world.getBlockState(BlockPos.fromLong(var2));
            AutoBuildController.BlockVerification var8 = G(var7, var6);
            if (var8 == AutoBuildController.BlockVerification.MISSING) {
               var1.C++;
            } else if (var8 == AutoBuildController.BlockVerification.WRONG_STATE) {
               var1.B++;
               var1.A++;
            } else {
               var1.E++;
               var1.A++;
            }
         }

         int[] var12 = Ó.get(var2);
         if (var12 != null) {
            var1.F = Math.min(var1.F, var12[1]);
         }
      }

      for (int var9 = 0; var9 < Ƨ.Q; var9++) {
         if (Ƨ.A[var9] != null) {
            for (int var10 = 0; var10 < Ƨ.F; var10++) {
               if (Ƨ.A[var9][var10] != null) {
                  for (int var11 = 0; var11 < Ƨ.D; var11++) {
                     if (!Ƨ.B(var11, var9, var10)) {
                        BlockState var13 = Ƨ.A[var9][var10][var11];
                        BlockPos var14 = Ǘ.add(var11, var9, var10);
                        BlockState var15 = var0.world.getBlockState(var14);
                        if ((var13 == null || var13.isAir()) && var15 != null && !var15.isAir() && !N.contains(var14.asLong())) {
                           var1.D++;
                        }
                     }
                  }
               }
            }
         }
      }

      return var1;
   }

   public static int[] J() {
      if (Ǒ != null) {
         return Ǒ;
      }

      int[] var0 = new int[AutoBuildController.BuildPhase.values().length];

      try {
         var0[AutoBuildController.BuildPhase.AIM.ordinal()] = 5;
      } catch (NoSuchFieldError var16) {
      }

      try {
         var0[AutoBuildController.BuildPhase.BREAK_WRONG.ordinal()] = 10;
      } catch (NoSuchFieldError var15) {
      }

      try {
         var0[AutoBuildController.BuildPhase.CLEANUP.ordinal()] = 15;
      } catch (NoSuchFieldError var14) {
      }

      try {
         var0[AutoBuildController.BuildPhase.CONFIGURE.ordinal()] = 8;
      } catch (NoSuchFieldError var13) {
      }

      try {
         var0[AutoBuildController.BuildPhase.FINAL_VERIFY.ordinal()] = 16;
      } catch (NoSuchFieldError var12) {
      }

      try {
         var0[AutoBuildController.BuildPhase.LAYER_ACCESS.ordinal()] = 14;
      } catch (NoSuchFieldError var11) {
      }

      try {
         var0[AutoBuildController.BuildPhase.MATERIAL.ordinal()] = 2;
      } catch (NoSuchFieldError var10) {
      }

      try {
         var0[AutoBuildController.BuildPhase.NEXT.ordinal()] = 9;
      } catch (NoSuchFieldError var9) {
      }

      try {
         var0[AutoBuildController.BuildPhase.PLACE.ordinal()] = 6;
      } catch (NoSuchFieldError var8) {
      }

      try {
         var0[AutoBuildController.BuildPhase.POSITION.ordinal()] = 4;
      } catch (NoSuchFieldError var7) {
      }

      try {
         var0[AutoBuildController.BuildPhase.RESTOCK.ordinal()] = 3;
      } catch (NoSuchFieldError var6) {
      }

      try {
         var0[AutoBuildController.BuildPhase.TARGET.ordinal()] = 1;
      } catch (NoSuchFieldError var5) {
      }

      try {
         var0[AutoBuildController.BuildPhase.VERIFY.ordinal()] = 7;
      } catch (NoSuchFieldError var4) {
      }

      try {
         var0[AutoBuildController.BuildPhase.WATER_PICKUP.ordinal()] = 13;
      } catch (NoSuchFieldError var3) {
      }

      try {
         var0[AutoBuildController.BuildPhase.WATER_PLACE.ordinal()] = 11;
      } catch (NoSuchFieldError var2) {
      }

      try {
         var0[AutoBuildController.BuildPhase.WATER_SWIM.ordinal()] = 12;
      } catch (NoSuchFieldError var1) {
      }

      Ǒ = var0;
      return var0;
   }

   public static int[] M() {
      if (ư != null) {
         return ư;
      }

      int[] var0 = new int[AutoBuildController.RestockPhase.values().length];

      try {
         var0[AutoBuildController.RestockPhase.BACKOFF.ordinal()] = 8;
      } catch (NoSuchFieldError var8) {
      }

      try {
         var0[AutoBuildController.RestockPhase.CLICK.ordinal()] = 4;
      } catch (NoSuchFieldError var7) {
      }

      try {
         var0[AutoBuildController.RestockPhase.DONE.ordinal()] = 6;
      } catch (NoSuchFieldError var6) {
      }

      try {
         var0[AutoBuildController.RestockPhase.FAIL.ordinal()] = 7;
      } catch (NoSuchFieldError var5) {
      }

      try {
         var0[AutoBuildController.RestockPhase.SCAN.ordinal()] = 3;
      } catch (NoSuchFieldError var4) {
      }

      try {
         var0[AutoBuildController.RestockPhase.SEND.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         var0[AutoBuildController.RestockPhase.WAIT_RESULT.ordinal()] = 5;
      } catch (NoSuchFieldError var2) {
      }

      try {
         var0[AutoBuildController.RestockPhase.WAIT_SCREEN.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }

      ư = var0;
      return var0;
   }

   private enum BlockVerification {
      CORRECT,
      MISSING,
      WRONG_BLOCK,
      WRONG_STATE,
      DEPENDENCY_BLOCKED;
   }

   private enum BuildPhase {
      TARGET(20),
      MATERIAL(60),
      RESTOCK(260),
      POSITION(200),
      AIM(60),
      PLACE(8),
      VERIFY(40),
      CONFIGURE(80),
      NEXT(8),
      BREAK_WRONG(240),
      WATER_PLACE(60),
      WATER_SWIM(120),
      WATER_PICKUP(100),
      LAYER_ACCESS(20),
      CLEANUP(80),
      FINAL_VERIFY(260);

      public final int I;

      BuildPhase(int var3) {
         this.I = var3;
      }
   }

   private enum PlacementReadiness {
      READY,
      WAITING,
      UNAVAILABLE,
      FAILED;
   }

   private enum RestockPhase {
      SEND,
      WAIT_SCREEN,
      SCAN,
      CLICK,
      WAIT_RESULT,
      DONE,
      FAIL,
      BACKOFF;
   }

   private static final class State {
      public int C;
      public int A;
      public int E;
      public int B;
      public int D;
      public int F = Integer.MAX_VALUE;

      public int A() {
         return this.C + this.A;
      }

      public boolean B() {
         return this.A() == 0 && this.D == 0;
      }
   }

   private static final class State2 {
      public final BlockPos E;
      public final long C;
      public final int F;
      public final ArrayDeque<int[]> A = new ArrayDeque<>();
      public final int B;
      public int D;

      public State2(BlockPos var1, long var2, int var4, List<int[]> var5) {
         this.E = var1;
         this.C = var2;
         this.F = var4;
         this.A.addAll(var5);
         this.B = var5.size();
      }
   }

   private static final class State3 {
      public final Set<Long> C = new LinkedHashSet<>();
      public final Map<Long, AutoBuildController.BlockVerification> B = new LinkedHashMap<>();
      public final Map<Long, int[]> A = new LinkedHashMap<>();

      public void A() {
         this.C.clear();
         this.B.clear();
         this.A.clear();
      }

      public int B() {
         return this.C.size();
      }
   }

   private static final class State4 {
      public final int C;
      public final double A;
      public final double E;
      public final long B;
      public final double D;

      public State4(int var1, double var2, double var4, long var6, double var8) {
         this.C = var1;
         this.A = var2;
         this.E = var4;
         this.B = var6;
         this.D = var8;
      }
   }

   private static final class State5 {
      public final int B;
      public final long A;
      public final int C;
      public final String D;

      public State5(int var1, long var2, int var4, String var5) {
         this.B = var1;
         this.A = var2;
         this.C = var4;
         this.D = var5;
      }
   }

   private static final class State6 {
      public final BlockPos C;
      public final BlockPos E;
      public final Direction B;
      public final Vec3d D;
      public final double F;
      public final boolean A;

      public State6(BlockPos var1, BlockPos var2, Direction var3, Vec3d var4, double var5, boolean var7) {
         this.C = var1;
         this.E = var2;
         this.B = var3;
         this.D = var4;
         this.F = var5;
         this.A = var7;
      }
   }

   private enum WaterPhase {
      IDLE,
      DETECTED,
      NORMAL_PATH,
      WATER,
      STABILIZING;
   }
}
