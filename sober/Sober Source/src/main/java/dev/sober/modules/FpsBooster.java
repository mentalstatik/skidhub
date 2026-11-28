package dev.sober.modules;

import dev.sober.module.BusModule;
import dev.sober.module.ModuleCategory;
import dev.sober.module.ModuleRegistry;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.NumberSetting;
import dev.sober.util.MobilePerformance;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.option.GameOptions;
import net.minecraft.particle.ParticlesMode;

public final class FpsBooster extends BusModule {
   private static volatile boolean optimizing;
   private static volatile boolean mobileEffectsOptimizing;
   private static volatile boolean lowEndActive;
   private final BooleanSetting optimize = this.addSetting("optimize-client", new BooleanSetting("Optimize Client", true));
   private final BooleanSetting mobileEffects = this.addSetting("mobile-effects", new BooleanSetting("Optimize Mobile Effects", true));
   private final BooleanSetting lowEnd = this.addSetting("low-end-mode", new BooleanSetting("Low-End Mode", false));
   private final BooleanSetting frustumCulling = this.addSetting("frustum-culling", new BooleanSetting("Frustum Culling", true));
   private final NumberSetting scanBudget = this.addSetting("scan-budget-ms", new NumberSetting("Scan Budget ms", 2.0F, 0.5F, 8.0F).step(0.5F));
   private FpsBooster.Saved saved;

   public FpsBooster() {
      super(
         "fps-booster",
         "FPS Booster",
         "Reduces background work and image memory while keeping effects and features. Low-End Mode makes the game run on weak PCs. Disable to compare FPS.",
         ModuleCategory.CLIENT
      );
      this.optimize.onChange(this::updateOptimizationState);
      this.mobileEffects.onChange(this::updateOptimizationState);
      this.lowEnd.onChange(this::updateOptimizationState);
      this.mobileEffects.visibleWhen(() -> MobilePerformance.isAndroid() && this.optimize.get());
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)client -> this.restoreForShutdown(client));
   }

   public static boolean optimizationsEnabled() {
      return optimizing;
   }

   public static boolean mobileEffectsEnabled() {
      return mobileEffectsOptimizing;
   }

   public static boolean lowEnd() {
      return lowEndActive;
   }

   @Override
   public boolean enabledByDefault() {
      return MobilePerformance.isAndroid();
   }

   @Override
   public void onEnable() {
      this.updateOptimizationState();
   }

   @Override
   public void onDisable() {
      optimizing = false;
      mobileEffectsOptimizing = false;
      this.updateLowEnd(false);
   }

   private void updateOptimizationState() {
      optimizing = this.isEnabled() && this.optimize.get();
      mobileEffectsOptimizing = optimizing && this.mobileEffects.get();
      this.updateLowEnd(this.isEnabled() && this.lowEnd.get());
   }

   private void updateLowEnd(boolean wanted) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client != null && client.options != null) {
         client.execute(() -> this.applyLowEnd(client, wanted));
      }
   }

   private void applyLowEnd(MinecraftClient client, boolean wanted) {
      if (wanted != lowEndActive) {
         GameOptions options = client.options;
         if (wanted) {
            this.saved = FpsBooster.Saved.of(options);
            options.getCloudRenderMode().setValue(CloudRenderMode.OFF);
            options.getParticles().setValue(ParticlesMode.MINIMAL);
            options.getEntityShadows().setValue(false);
            options.getAo().setValue(false);
            options.getBiomeBlendRadius().setValue(0);
            options.getEntityDistanceScaling().setValue(Math.min(this.saved.entityDistance(), 0.75));
         } else if (this.saved != null) {
            this.saved.restore(options);
            this.saved = null;
         }

         lowEndActive = wanted;
         options.write();
      }
   }

   private void restoreForShutdown(MinecraftClient client) {
      if (lowEndActive && this.saved != null && client.options != null) {
         this.saved.restore(client.options);
         client.options.write();
      }
   }

   public static boolean frustumCulling() {
      FpsBooster module = ModuleRegistry.get(FpsBooster.class);
      return module == null || module.frustumCulling.get();
   }

   public static long scanBudgetNanos() {
      FpsBooster module = ModuleRegistry.get(FpsBooster.class);
      return module == null ? 2000000L : (long)(module.scanBudget.get() * 1000000.0F);
   }

   private record Saved(CloudRenderMode clouds, ParticlesMode particles, boolean entityShadows, boolean smoothLighting, int biomeBlend, double entityDistance) {
      static FpsBooster.Saved of(GameOptions options) {
         return new FpsBooster.Saved(
            (CloudRenderMode)options.getCloudRenderMode().getValue(),
            (ParticlesMode)options.getParticles().getValue(),
            (Boolean)options.getEntityShadows().getValue(),
            (Boolean)options.getAo().getValue(),
            (Integer)options.getBiomeBlendRadius().getValue(),
            (Double)options.getEntityDistanceScaling().getValue()
         );
      }

      void restore(GameOptions options) {
         options.getCloudRenderMode().setValue(this.clouds);
         options.getParticles().setValue(this.particles);
         options.getEntityShadows().setValue(this.entityShadows);
         options.getAo().setValue(this.smoothLighting);
         options.getBiomeBlendRadius().setValue(this.biomeBlend);
         options.getEntityDistanceScaling().setValue(this.entityDistance);
      }
   }
}
