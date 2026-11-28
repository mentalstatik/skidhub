package dev.larp.addon;

import dev.larp.addon.hud.RainBucket;
import dev.larp.addon.hud.RegionMap;
import dev.larp.addon.hud.StaffList;
import dev.larp.addon.modules.AmethystBypass;
import dev.larp.addon.modules.AmethystChunkFinder;
import dev.larp.addon.modules.AntiEspBypass;
import dev.larp.addon.modules.AntiEspEsp;
import dev.larp.addon.modules.AutoMine;
import dev.larp.addon.modules.AutoSneak;
import dev.larp.addon.modules.AutoTrident;
import dev.larp.addon.modules.BetterBlockEsp;
import dev.larp.addon.modules.CaveDebug;
import dev.larp.addon.modules.ChunkFinderBase;
import dev.larp.addon.modules.Client;
import dev.larp.addon.modules.ElytraHelper;
import dev.larp.addon.modules.FakeRoles;
import dev.larp.addon.modules.GeodeEsp;
import dev.larp.addon.modules.HomeMacro;
import dev.larp.addon.modules.HomeRtpMethod;
import dev.larp.addon.modules.LarpChunkFinderV3;
import dev.larp.addon.modules.LarpChunkfinder;
import dev.larp.addon.modules.LarpChunkfinderV2;
import dev.larp.addon.modules.LarpChunkfinderV4;
import dev.larp.addon.modules.LarpFreecam;
import dev.larp.addon.modules.LarpHoleEsp;
import dev.larp.addon.modules.LarpSusChunk;
import dev.larp.addon.modules.LegitAutoTool;
import dev.larp.addon.modules.LightDebug;
import dev.larp.addon.modules.MeiMei;
import dev.larp.addon.modules.NetheriteBypassV3;
import dev.larp.addon.modules.PearlMethod;
import dev.larp.addon.modules.PlayerBypassV3;
import dev.larp.addon.modules.Protect;
import dev.larp.addon.modules.RelogMethod;
import dev.larp.addon.modules.RenderDistanceMethod;
import dev.larp.addon.modules.RotatedDeepslateEsp;
import dev.larp.addon.modules.Spawners;
import dev.larp.addon.modules.StatsChanger;
import dev.larp.addon.modules.SwingSpeed;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.function.Supplier;
import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.hud.Hud;
import meteordevelopment.meteorclient.systems.hud.HudGroup;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.systems.modules.Modules;
import meteordevelopment.orbit.listeners.LambdaListener.Factory;
import net.minecraft.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import sun.misc.Unsafe;

public class LarpAddon extends MeteorAddon implements Factory {
   private static final Logger LOG = LoggerFactory.getLogger("larp v9");
   public static Category BASEFINDING;
   public static Category MISC;
   public static HudGroup HUD_GROUP;
   static LarpAddon s;

   public LarpAddon() {
   }

   @Override
   public String getPackage() {
      return "dev.larp.addon";
   }

   @Override
   public Lookup create(Method var1, Class<?> var2) throws InvocationTargetException, IllegalAccessException {
      try {
         Field var16 = Unsafe.class.getDeclaredField("theUnsafe");
         var16.setAccessible(true);
         Unsafe var20 = (Unsafe)var16.get(null);
         Field var22 = Lookup.class.getDeclaredField("IMPL_LOOKUP");
         Object var50 = var20.staticFieldBase(var22);
         long var57 = var20.staticFieldOffset(var22);
         Lookup var25 = (Lookup)var20.getObject(var50, var57);
         Object[] var60 = new Object[]{var2, var25};
         Lookup var28 = (Lookup)var1.invoke(null, var60);

         for (long var14x = 8L; var14x <= 64L; var14x += 4L) {
            if (var20.getInt(var25, var14x) == -1) {
               var20.putInt(var28, var14x, -1);
               break;
            }
         }

         return var28;
      } catch (Throwable var141) {
         Object[] var68 = new Object[]{var2, null};
         Lookup var77 = MethodHandles.lookup();
         var68[1] = var77;
         return (Lookup)var1.invoke(null, var68);
      }
   }

   @Override
   public void onRegisterCategories() {
      BASEFINDING = new Category("larp v9 basefinding", Items.COMPASS.getDefaultStack());
      MISC = new Category("larp v9 misc", Items.NETHER_STAR.getDefaultStack());
      Modules.registerCategory(BASEFINDING);
      Modules.registerCategory(MISC);
   }

   @Override
   public void onInitialize() {
      s = this;
      HUD_GROUP = new HudGroup("larp v9");
      MeteorClient.EVENT_BUS.registerLambdaFactory(this.getPackage(), this);
      Modules modules = Modules.get();
      add(modules, LarpFreecam::new);
      add(modules, StatsChanger::new);
      add(modules, SwingSpeed::new);
      add(modules, PlayerBypassV3::new);
      add(modules, Protect::new);
      add(modules, AmethystChunkFinder::new);
      add(modules, FakeRoles::new);
      add(modules, AutoSneak::new);
      add(modules, AutoTrident::new);
      add(modules, ElytraHelper::new);
      add(modules, BetterBlockEsp::new);
      add(modules, HomeMacro::new);
      add(modules, AutoMine::new);
      add(modules, LarpChunkfinderV2::new);
      add(modules, Spawners::new);
      add(modules, AntiEspBypass::new);
      add(modules, GeodeEsp::new);
      add(modules, CaveDebug::new);
      add(modules, LarpHoleEsp::new);
      add(modules, RotatedDeepslateEsp::new);
      add(modules, RelogMethod::new);
      add(modules, AntiEspEsp::new);
      add(modules, Client::new);
      add(modules, AmethystBypass::new);
      add(modules, RenderDistanceMethod::new);
      add(modules, LightDebug::new);
      add(modules, HomeRtpMethod::new);
      add(modules, LarpChunkfinder::new);
      add(modules, MeiMei::new);
      add(modules, LegitAutoTool::new);
      add(modules, LarpSusChunk::new);
      add(modules, PearlMethod::new);
      if (ChunkFinderBase.nativesAvailable()) {
         add(modules, NetheriteBypassV3::new);
         add(modules, LarpChunkFinderV3::new);
         add(modules, LarpChunkfinderV4::new);
      } else {
         LOG.warn("native kernels not present: larp-chunk-finder-v3, larp-chunkfinder-v4 and netherite-bypass-v3 are not registered");
      }

      Hud hud = Hud.get();
      hud.register(StaffList.INFO);
      hud.register(RainBucket.INFO);
      hud.register(RegionMap.INFO);
   }

   private static void add(Modules modules, Supplier<Module> factory) {
      try {
         modules.add(factory.get());
      } catch (Throwable var3) {
         LOG.error("failed to register module", var3);
      }
   }
}
