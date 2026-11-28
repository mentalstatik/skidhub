package dev.sober.module;

import dev.sober.SoberClient;
import dev.sober.gui.UiSounds;
import dev.sober.modules.ClickGui;
import dev.sober.render.Render3D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.WorldChunk;

public final class ModuleManager {
   private final List<Module> modules = new ArrayList<>();
   private final Set<Integer> heldKeys = new HashSet<>();

   public void add(Module module) {
      this.modules.add(module);
   }

   public List<Module> all() {
      return Collections.unmodifiableList(this.modules);
   }

   public List<Module> inCategory(Category category) {
      List<Module> list = new ArrayList<>();

      for (Module module : this.modules) {
         if (module.category == category) {
            list.add(module);
         }
      }

      return list;
   }

   public <T extends Module> T get(Class<T> type) {
      for (Module module : this.modules) {
         if (module.getClass() == type) {
            return (T)module;
         }
      }

      return null;
   }

   public Module byName(String name) {
      for (Module module : this.modules) {
         if (module.name.equals(name)) {
            return module;
         }
      }

      return null;
   }

   public boolean isBound(int key) {
      if (key < 0) {
         return false;
      }

      for (Module module : this.modules) {
         if (module.getKey() == key) {
            return true;
         }
      }

      return false;
   }

   public void pollKeybinds(MinecraftClient mc) {
      if (mc.getWindow() != null) {
         Set<Integer> checked = new HashSet<>();
         Set<Integer> fresh = new HashSet<>();

         for (Module module : this.modules) {
            int key = module.getKey();
            if (key >= 0 && checked.add(key)) {
               boolean pressed = InputUtil.isKeyPressed(mc.getWindow(), key);
               if (pressed && this.heldKeys.add(key)) {
                  fresh.add(key);
               } else if (!pressed) {
                  this.heldKeys.remove(key);
               }
            }
         }

         if (!fresh.isEmpty() && mc.currentScreen == null) {
            boolean changed = false;

            for (Module module : this.modules) {
               if (fresh.contains(module.getKey())) {
                  module.toggle();
                  if (!(module instanceof ClickGui)) {
                     UiSounds.moduleToggle(module.isActive());
                  }

                  changed = true;
               }
            }

            if (changed) {
               SoberClient.CONFIG.save();
            }
         }
      }
   }

   public void onTick() {
      for (Module module : this.modules) {
         if (module.isActive()) {
            safely(module, module::onTick);
         }
      }
   }

   public void onRender(Render3D renderer) {
      for (Module module : this.modules) {
         if (module.isActive()) {
            renderer.setAlpha(module.fadeIn());
            safely(module, () -> module.onRender(renderer));
         }
      }

      renderer.setAlpha(1.0F);
   }

   public void onChunkLoad(WorldChunk chunk) {
      for (Module module : this.modules) {
         if (module.isActive()) {
            safely(module, () -> module.onChunkLoad(chunk));
         }
      }
   }

   public void onBlockUpdate(BlockPos pos, BlockState oldState, BlockState newState) {
      for (Module module : this.modules) {
         if (module.isActive()) {
            safely(module, () -> module.onBlockUpdate(pos, oldState, newState));
         }
      }
   }

   public void onGameLeft() {
      for (Module module : this.modules) {
         if (module.isActive()) {
            safely(module, module::onGameLeft);
         }
      }
   }

   public boolean onEntitySpawn(EntitySpawnS2CPacket packet) {
      for (Module module : this.modules) {
         if (module.isActive()) {
            try {
               if (module.onEntitySpawn(packet)) {
                  return true;
               }
            } catch (Exception e) {
               SoberClient.LOG.error("Module {} threw an exception", module.name, e);
            }
         }
      }

      return false;
   }

   private static void safely(Module module, Runnable action) {
      try {
         action.run();
      } catch (Exception e) {
         SoberClient.LOG.error("Module {} threw an exception", module.name, e);
      }
   }
}
