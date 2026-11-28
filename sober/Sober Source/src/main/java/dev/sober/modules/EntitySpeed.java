package dev.sober.modules;

import dev.sober.module.BusModule;
import dev.sober.module.ModuleCategory;
import dev.sober.modules.entitycontrol.EntityControlVehicleHook;
import dev.sober.setting.lite.BooleanSetting;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.entity.Entity;

public final class EntitySpeed extends BusModule {
   public static volatile EntitySpeed active;
   private final NumberSetting horizontalSpeed = this.addSetting("horizontal-speed", new NumberSetting("Horizontal Speed", 10.0F, 0.0F, 50.0F).step(0.5F));
   private final BooleanSetting onlyOnGround = this.addSetting("only-on-ground", new BooleanSetting("Only On Ground", false));
   private final BooleanSetting inWater = this.addSetting("in-water", new BooleanSetting("In Water", true));

   public EntitySpeed() {
      super("entity-speed", "Entity Speed", "Makes you go faster horizontally when riding entities.", ModuleCategory.MOVEMENT);
   }

   @Override
   public void onEnable() {
      active = this;
      EntityControlVehicleHook.refresh();
   }

   @Override
   public void onDisable() {
      active = null;
      EntityControlVehicleHook.refresh();
   }

   public boolean appliesTo(Entity vehicle) {
      return (!this.onlyOnGround.get() || vehicle.isOnGround() || vehicle.isFlyingVehicle()) && (this.inWater.get() || !vehicle.isTouchingWater());
   }

   public double horizontalSpeed() {
      return this.horizontalSpeed.get();
   }
}
