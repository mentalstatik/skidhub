package com.nexonclient.modules.render;

import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class FullbrightModule extends Module {
   public static FullbrightModule instance;
   public final ModeSetting mode = this.addSetting(new ModeSetting("Mode", new String[]{"Gamma", "Night Vision"}, "Gamma"));
   public final SliderSetting brightness = this.addSetting(new SliderSetting("Brightness", 0.0F, 100.0F, 100.0F));
   private static double oldGamma = 1.0;
   private static boolean gammaChanged = false;

   public FullbrightModule() {
      super("Fullbright", "RENDER", "Full brightness.");
      instance = this;
   }

   @Override
   public void setEnabled(boolean enabled) {
      super.setEnabled(enabled);
      if (enabled) {
         if ("Gamma".equals(this.mode.getValue())) {
            applyGamma(this.brightness.getValue());
         }
      } else {
         clearGamma();
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.player != null) {
            mc.player.removeStatusEffect(StatusEffects.NIGHT_VISION);
         }
      }
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(client -> {
         if (instance != null && instance.isEnabled() && client.player != null) {
            if ("Night Vision".equals(instance.mode.getValue()) && !client.player.hasStatusEffect(StatusEffects.NIGHT_VISION)) {
               client.player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 300, 255));
            }
         }
      });
   }

   private static void applyGamma(float brightness) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.options != null) {
         SimpleOption<Double> gamma = mc.options.getGamma();
         if (gamma != null) {
            if (gamma.getValue() instanceof Number number) {
               if (!gammaChanged) {
                  oldGamma = number.doubleValue();
                  gammaChanged = true;
               }

               gamma.setValue(brightness / 100.0 * 15.0 + 1.0);
            }
         }
      }
   }

   private static void clearGamma() {
      if (gammaChanged) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.options == null) {
            gammaChanged = false;
         } else {
            SimpleOption<Double> gamma = mc.options.getGamma();
            if (gamma == null) {
               gammaChanged = false;
            } else {
               gamma.setValue(oldGamma);
               gammaChanged = false;
            }
         }
      }
   }
}
