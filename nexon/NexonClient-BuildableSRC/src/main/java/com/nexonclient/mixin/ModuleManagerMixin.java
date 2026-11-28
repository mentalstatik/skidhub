package com.nexonclient.mixin;

import com.nexonclient.ModuleManager;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.anticheat.AntiCheatOffModules;
import com.nexonclient.modules.combat.KeyPearlModule;
import com.nexonclient.modules.combat.LungeMacroModule;
import com.nexonclient.modules.combat.MaceBomberModule;
import com.nexonclient.modules.combat.PearlCatchModule;
import com.nexonclient.modules.misc.ActivitySensorModule;
import com.nexonclient.modules.misc.ActivitySensorShaftModule;
import com.nexonclient.modules.misc.AntiVanishModule;
import com.nexonclient.modules.misc.AutoAreaMineModule;
import com.nexonclient.modules.misc.AutoRelogModule;
import com.nexonclient.modules.misc.AutoToolModule;
import com.nexonclient.modules.misc.CreamyKeysModule;
import com.nexonclient.modules.misc.FriendsModule;
import com.nexonclient.modules.misc.GambleRiggerModule;
import com.nexonclient.modules.misc.KeyCommandModule;
import com.nexonclient.modules.misc.KeyRtpModule;
import com.nexonclient.modules.misc.PanicPayModule;
import com.nexonclient.modules.misc.PerfectCoordsFinderModule;
import com.nexonclient.modules.misc.PlayerDetectorModule;
import com.nexonclient.modules.misc.SchematicBuilderModule;
import com.nexonclient.modules.misc.SilentHomeSetModule;
import com.nexonclient.modules.misc.SusChunkFinderModule;
import com.nexonclient.modules.misc.SusChunkFinderModuleWrapper;
import com.nexonclient.modules.render.AmethystEspModule;
import com.nexonclient.modules.render.AntiBaseLeakModule;
import com.nexonclient.modules.render.ArmorHudModule;
import com.nexonclient.modules.render.HandAuraModule;
import com.nexonclient.modules.render.SpawnerBeamModule;
import com.nexonclient.modules.render.StaffHudModule;
import com.nexonclient.modules.render.StashNotifierModule;
import com.nexonclient.modules.render.TargetHudModule;
import com.nexonclient.modules.render.TimeChangerModule;
import com.nexonclient.modules.visuals.AspectRatioModule;
import com.nexonclient.modules.visuals.BlockOutlineModule;
import com.nexonclient.modules.visuals.CriticalHitFxModule;
import com.nexonclient.modules.visuals.CustomGlintModule;
import com.nexonclient.modules.visuals.CustomSkyModule;
import com.nexonclient.modules.visuals.FakeMediaModule;
import com.nexonclient.modules.visuals.FakeSpawnerModule;
import com.nexonclient.modules.visuals.GroundAuraModule;
import com.nexonclient.modules.visuals.ItemPhysicsModule;
import com.nexonclient.modules.visuals.OrbitingOrbsModule;
import com.nexonclient.modules.visuals.PearlTrailModule;
import com.nexonclient.modules.visuals.SwingTrailsModule;
import com.nexonclient.modules.visuals.VoidMistModule;
import com.nexonclient.util.FocusFix;
import java.lang.reflect.Field;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {ModuleManager.class},
   remap = false
)
public abstract class ModuleManagerMixin {
   @Shadow
   @Final
   private List<Module> modules;

   @Inject(
      method = {"registerDefaults"},
      at = {@At("HEAD")}
   )
   private void legion$licenceFirst(CallbackInfo var1) {
   }

   @Inject(
      method = {"registerDefaults"},
      at = {@At("TAIL")}
   )
   private void legion$extraModules(CallbackInfo ci) {
      FocusFix.init();
      this.modules.add(new SchematicBuilderModule());
      this.modules.add(new BlockOutlineModule());
      String acCategory = "MISC";

      try {
         if (Boolean.TRUE.equals(Class.forName("com.nexonclient.util.AcOffPage").getMethod("install").invoke(null))) {
            acCategory = "AC OFF";
         }
      } catch (Throwable var5) {
      }

      this.modules.addAll(AntiCheatOffModules.all(acCategory));
      this.modules.add(new AutoToolModule());
      this.modules.add(new AutoRelogModule());
      this.modules.add(new TimeChangerModule());
      this.modules.add(new StashNotifierModule());
      this.modules.add(new AutoAreaMineModule());
      this.modules.add(new CreamyKeysModule());
      this.modules.add(new FriendsModule());
      this.modules.add(new ArmorHudModule());
      this.modules.add(new ItemPhysicsModule());
      this.modules.add(new CustomSkyModule());
      this.modules.add(new KeyCommandModule("Key Homesetter", "One key runs /delhome 1 then /sethome 1.", "delhome 1", "sethome 1"));
      this.modules.add(new KeyRtpModule());
      this.modules.add(new SusChunkFinderModule());
      this.modules.add(new ActivitySensorShaftModule());
      this.modules.add(new PerfectCoordsFinderModule());
      this.modules.add(new PanicPayModule());
      this.modules.add(new AntiVanishModule());
      this.modules.add(new AspectRatioModule());
      this.modules.add(new PlayerDetectorModule());
      this.modules.add(new HandAuraModule());
      this.modules.add(new FakeSpawnerModule());
      this.modules.add(new FakeMediaModule());
      this.modules.add(new AntiBaseLeakModule());
      this.modules.add(new KeyPearlModule());
      this.modules.add(new PearlCatchModule());
      this.modules.add(new LungeMacroModule());
      this.modules.add(new SwingTrailsModule());
      this.modules.add(new PearlTrailModule());
      this.modules.add(new OrbitingOrbsModule());
      this.modules.add(new CriticalHitFxModule());
      this.modules.add(new GroundAuraModule());
      this.modules.add(new VoidMistModule());

      for (Module m : this.modules) {
         if (m instanceof AmethystEspModule
            || m instanceof SusChunkFinderModuleWrapper
            || m instanceof StaffHudModule
            || m instanceof SpawnerBeamModule
            || m instanceof SchematicBuilderModule
            || m.getName().equals("Auto TPA")
            || m.getName().equals("Spawner Protect")) {
            legion$setCategory(m, "DONUT");
         } else if (m instanceof TargetHudModule) {
            legion$setCategory(m, "VISUALS");
         }
      }

      this.modules
         .removeIf(
            mx -> mx instanceof CustomGlintModule
               || mx instanceof GambleRiggerModule
               || mx instanceof ActivitySensorModule
               || mx instanceof MaceBomberModule
               || mx.getName().equals("Fake Roles")
               || mx.getName().equals("Fake Stats")
         );
   }

   @Inject(
      method = {"setEnabled"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void legion$gate(Module module, boolean enabled, CallbackInfo ci) {
      if (module instanceof KeyCommandModule button && MinecraftClient.getInstance().currentScreen == null) {
         if (true) {
            button.fire();
         }

         ci.cancel();
      } else if (module instanceof KeyPearlModule pearl && MinecraftClient.getInstance().currentScreen == null) {
         if (true) {
            pearl.fire();
         }

         ci.cancel();
      } else if (module instanceof LungeMacroModule lunge && MinecraftClient.getInstance().currentScreen == null) {
         if (true) {
            lunge.fire();
         }

         ci.cancel();
      } else if (module instanceof PearlCatchModule catcher && MinecraftClient.getInstance().currentScreen == null) {
         if (true) {
            catcher.fire();
         }

         ci.cancel();
      } else if (module instanceof SilentHomeSetModule home && MinecraftClient.getInstance().currentScreen == null) {
         if (true) {
            home.fire();
         }

         ci.cancel();
      } else {
         if (enabled && false) {
            ci.cancel();
         }
      }
   }

   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")}
   )
   private void legion$maintenance(CallbackInfo ci) {
      for (Module m : this.modules) {
         if (m.getName().equals("Spawner Protect")) {
            m.setEnabled(false);
            m.setUnderMaintenance(true);
         }
      }
   }

   private static void legion$setCategory(Module m, String category) {
      try {
         Field f = Module.class.getDeclaredField("category");
         f.setAccessible(true);
         f.set(m, category);
      } catch (ReflectiveOperationException var3) {
         System.out.println("[Nexon Client] Couldn't move " + m.getName() + " to " + category + ": " + var3);
      }
   }
}
