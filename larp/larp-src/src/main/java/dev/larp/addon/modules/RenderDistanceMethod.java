package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.util.MineState;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;

public class RenderDistanceMethod extends Module {
   private final SettingGroup sgGeneral;
   private final Setting<Integer> renderDistance;
   private MineState phase;

   public RenderDistanceMethod() {
      super(LarpAddon.MISC, "render-distance-method", "changes render distance for you");
      SettingGroup var12 = this.settings.getDefaultGroup();
      this.sgGeneral = var12;
      Setting var15 = this.sgGeneral
         .add(new Builder().name("render-distance").description("what to set to").defaultValue(12).min(2).max(32).sliderRange(2, 32).build());
      this.renderDistance = var15;
      this.phase = MineState.IDLE;
   }

   private void setRD(int var1) {
      this.mc.options.getViewDistance().setValue(var1);
      this.mc.options.write();
   }

   @EventHandler
   private void onTick(Post var1) {
      if (this.mc.player != null) {
         double var6 = this.mc.player.getY();
         switch (this.phase) {
            case IDLE:
               if (var6 >= 63.0) {
                  this.phase = MineState.ARMED;
                  return;
               }
               break;
            case ARMED:
               if (var6 < 50.0) {
                  this.setRD(2);
                  this.phase = MineState.MID;
                  return;
               }
               break;
            case MID:
               if (var6 < -5.0) {
                  int var43 = this.renderDistance.get();
                  this.setRD(var43);
                  this.phase = MineState.DONE;
                  return;
               }
               break;
            case DONE:
               if (var6 >= 63.0) {
                  this.phase = MineState.ARMED;
                  return;
               }
         }
      }
   }

   @Override
   public void onActivate() {
      this.phase = MineState.IDLE;
   }

   @Override
   public String getInfoString() {
      return null;
   }
}
