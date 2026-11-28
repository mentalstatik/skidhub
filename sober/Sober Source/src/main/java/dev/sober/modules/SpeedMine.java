package dev.sober.modules;

import dev.sober.mixin.InteractionManagerAccessor;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.math.BlockPos;

public class SpeedMine extends Module {
   private final Setting<SpeedMine.Mode> mode = this.add(
      new EnumSetting<>(
         "Mode",
         "Damage mines every block faster by the speed below. Early Finish breaks the block as soon as it reaches the progress below. Haste gives you a Haste effect that only you can see.",
         SpeedMine.Mode.Damage
      )
   );
   private final Setting<Integer> speed = this.add(new IntSetting("Speed", "How much faster you mine in percent. 100 is normal speed.", 140, 100, 300))
      .visible(() -> this.mode.get() == SpeedMine.Mode.Damage);
   private final Setting<Integer> finishAt = this.add(new IntSetting("Finish At", "Progress in percent at which the block breaks.", 75, 40, 100))
      .visible(() -> this.mode.get() == SpeedMine.Mode.Finish);
   private final Setting<Integer> haste = this.add(new IntSetting("Haste Level", "Level of the Haste effect.", 2, 1, 4))
      .visible(() -> this.mode.get() == SpeedMine.Mode.Haste);
   private final Setting<Boolean> noDelay = this.add(new BoolSetting("No Break Delay", "Removes the short pause before you can start on the next block.", true));
   private BlockPos lastPos;
   private float lastProgress;
   private boolean gaveHaste;

   public SpeedMine() {
      super("Speed Mine", "Mines blocks faster. Servers with an anticheat can flag it, so keep the speed low there.", Category.MOVEMENT);
   }

   @Override
   public void onDisable() {
      this.removeHaste();
      this.lastPos = null;
   }

   @Override
   public void onTick() {
      if (mc.player != null && mc.interactionManager != null) {
         InteractionManagerAccessor manager = (InteractionManagerAccessor)mc.interactionManager;
         if (this.noDelay.get()) {
            manager.sober$setBreakingCooldown(0);
         }

         if (this.mode.get() != SpeedMine.Mode.Haste) {
            this.removeHaste();
            if (!manager.sober$breaking()) {
               this.lastPos = null;
            } else {
               BlockPos pos = manager.sober$breakingPos();
               float progress = manager.sober$breakingProgress();
               if (this.mode.get() == SpeedMine.Mode.Finish) {
                  if (progress >= this.finishAt.get().intValue() / 100.0F && progress < 1.0F) {
                     manager.sober$setBreakingProgress(1.0F);
                  }
               } else if (pos != null && pos.equals(this.lastPos) && progress > this.lastProgress) {
                  float boosted = progress + (progress - this.lastProgress) * (this.speed.get().intValue() / 100.0F - 1.0F);
                  manager.sober$setBreakingProgress(Math.min(1.0F, boosted));
                  progress = Math.min(1.0F, boosted);
               }

               this.lastPos = pos == null ? null : pos.toImmutable();
               this.lastProgress = progress;
            }
         } else {
            StatusEffectInstance current = mc.player.getStatusEffect(StatusEffects.HASTE);
            if (current == null || current.getDuration() < 40 && this.gaveHaste) {
               mc.player.addStatusEffect(new StatusEffectInstance(StatusEffects.HASTE, 200, this.haste.get() - 1, false, false, false));
               this.gaveHaste = true;
            }
         }
      }
   }

   private void removeHaste() {
      if (this.gaveHaste && mc.player != null) {
         mc.player.removeStatusEffect(StatusEffects.HASTE);
         this.gaveHaste = false;
      }
   }

   @Override
   public String getInfoString() {
      return switch ((SpeedMine.Mode)this.mode.get()) {
         case Damage -> this.speed.get() + "%";
         case Finish -> this.finishAt.get() + "%";
         case Haste -> "Haste " + this.haste.get();
      };
   }

   public enum Mode {
      Damage("Damage"),
      Finish("Early Finish"),
      Haste("Haste");

      private final String title;

      Mode(String title) {
         this.title = title;
      }

      @Override
      public String toString() {
         return this.title;
      }
   }
}
