package com.nexonclient;

import com.nexonclient.combat.AttackHooks;
import com.nexonclient.gui.HudEditor;
import com.nexonclient.keybinds.KeybindHandler;
import com.nexonclient.modules.KeybindSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.client.JumpCirclesModule;
import com.nexonclient.modules.combat.AntiTrapModule;
import com.nexonclient.modules.combat.AutoTotemModule;
import com.nexonclient.modules.misc.ActivitySensorModule;
import com.nexonclient.modules.misc.BlockNotifierModule;
import com.nexonclient.modules.misc.KeyStrokesModule;
import com.nexonclient.modules.misc.RadarModule;
import com.nexonclient.modules.misc.StaffDetectorModule;
import com.nexonclient.modules.misc.StaffTracker;
import com.nexonclient.modules.misc.SusChunkFinderModuleWrapper;
import com.nexonclient.modules.render.AmethystEspModule;
import com.nexonclient.modules.render.BlockEntityEspModule;
import com.nexonclient.modules.render.FreecamHandler;
import com.nexonclient.modules.render.FreecamModule;
import com.nexonclient.modules.render.FreelookModule;
import com.nexonclient.modules.render.FullbrightModule;
import com.nexonclient.modules.render.HudModule;
import com.nexonclient.modules.render.NameTagsModule;
import com.nexonclient.modules.render.PlayerESPModule;
import com.nexonclient.modules.render.SpawnerBeamModule;
import com.nexonclient.modules.render.SpotifyHUDModule;
import com.nexonclient.modules.render.StaffHudModule;
import com.nexonclient.modules.render.TargetHudModule;
import com.nexonclient.modules.visuals.AmbientParticlesModule;
import com.nexonclient.modules.visuals.CrystalParticlesModule;
import com.nexonclient.modules.visuals.HitBubblesModule;
import com.nexonclient.modules.visuals.HitParticlesModule;
import com.nexonclient.modules.visuals.TrailsModule;
import com.nexonclient.render.BlockEspRenderer;
import com.nexonclient.render.EntityEspRenderer;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.HoleEspRenderer;
import com.nexonclient.render.SpawnerNametagsRenderer;
import com.nexonclient.render.StorageEspRenderer;
import com.nexonclient.render.TrajectoriesRenderer;
import java.nio.file.Path;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.util.InputUtil;

public class NexonClient implements ClientModInitializer {
   public static final String MOD_ID = "nexonclient";
   public static ModuleManager moduleManager;

   @Override
   public void onInitializeClient() {
      moduleManager = new ModuleManager();
      KeybindHandler.register();
      Esp3D.init();
      AttackHooks.init();
      HudEditor.init();
      HitParticlesModule.init();
      JumpCirclesModule.init();
      AntiTrapModule.init();
      AutoTotemModule.init();
      StaffDetectorModule.init();
      StaffTracker.init();
      SpotifyHUDModule.init();
      SusChunkFinderModuleWrapper.init();
      BlockEntityEspModule.init();
      KeyStrokesModule.init();
      RadarModule.init();
      FreecamModule.init();
      FreecamHandler.register();
      FreelookModule.init();
      FullbrightModule.init();
      PlayerESPModule.init();
      NameTagsModule.init();
      StaffHudModule.init();
      HudModule.init();
      TargetHudModule.init();
      AmethystEspModule.init();
      SpawnerBeamModule.init();
      ActivitySensorModule.init();
      BlockNotifierModule.init();
      TrailsModule.init();
      HitBubblesModule.init();
      AmbientParticlesModule.init();
      CrystalParticlesModule.init();
      ClientTickEvents.END_CLIENT_TICK.register(StorageEspRenderer::scan);
      WorldRenderEvents.AFTER_ENTITIES.register(StorageEspRenderer::render);
      ClientLifecycleEvents.CLIENT_STOPPING.register(client -> StorageEspRenderer.clear());
      ClientTickEvents.END_CLIENT_TICK.register(HoleEspRenderer::scan);
      WorldRenderEvents.AFTER_ENTITIES.register(HoleEspRenderer::render);
      WorldRenderEvents.AFTER_ENTITIES.register(EntityEspRenderer::render);
      WorldRenderEvents.AFTER_ENTITIES.register(TrajectoriesRenderer::render);
      ClientTickEvents.END_CLIENT_TICK.register(BlockEspRenderer::scan);
      WorldRenderEvents.AFTER_ENTITIES.register(BlockEspRenderer::render);
      ClientLifecycleEvents.CLIENT_STOPPING.register(client -> BlockEspRenderer.clear());
      WorldRenderEvents.AFTER_ENTITIES.register(SpawnerNametagsRenderer::render);
      ClientLifecycleEvents.CLIENT_STOPPING.register(client -> moduleManager.disableAll());
      ClientTickEvents.END_CLIENT_TICK.register(client -> {
         if (client.currentScreen == null) {
            for (Module module : moduleManager.getModules()) {
               KeybindSetting keybind = module.keybind;
               int key = keybind.getValue();
               if (key != -1) {
                  boolean pressed = InputUtil.isKeyPressed(client.getWindow(), key);
                  if (pressed && !module.keybindWasPressed) {
                     moduleManager.setEnabled(module, !module.isEnabled());
                     module.keybindWasPressed = true;
                  } else if (!pressed) {
                     module.keybindWasPressed = false;
                  }
               }
            }

            for (Module modulex : moduleManager.getModules()) {
               if (modulex.isEnabled()) {
                  modulex.onTick();
               }
            }
         }
      });
      System.out.println("[Nexon Client] Initialized");
   }

   public static Path configDirectory() {
      return FabricLoader.getInstance().getConfigDir().resolve("nexonclient");
   }
}
