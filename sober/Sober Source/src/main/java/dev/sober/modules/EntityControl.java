package dev.sober.modules;

import dev.sober.event.impl.PacketReceiveNettyEvent;
import dev.sober.module.BusModule;
import dev.sober.module.ModuleCategory;
import dev.sober.modules.entitycontrol.EntityControlVehicleHook;
import dev.sober.setting.lite.BooleanSetting;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.network.packet.s2c.play.VehicleMoveS2CPacket;

public final class EntityControl extends BusModule {
   public static volatile EntityControl active;
   private final BooleanSetting boats = this.addSetting("boats", new BooleanSetting("Boats", true));
   private final BooleanSetting horses = this.addSetting("horses", new BooleanSetting("Horses", true));
   private final BooleanSetting camels = this.addSetting("camels", new BooleanSetting("Camels", true));
   private final BooleanSetting pigs = this.addSetting("pigs", new BooleanSetting("Pigs", true));
   private final BooleanSetting striders = this.addSetting("striders", new BooleanSetting("Striders", true));
   private final BooleanSetting nautiluses = this.addSetting("nautiluses", new BooleanSetting("Nautiluses", true));
   private final BooleanSetting happyGhasts = this.addSetting("happy-ghasts", new BooleanSetting("Happy Ghasts", true));
   private final BooleanSetting spoofSaddle = this.addSetting("spoof-saddle", new BooleanSetting("Spoof Saddle", false));
   private final BooleanSetting maxJump = this.addSetting("max-jump", new BooleanSetting("Max Jump", true));
   private final BooleanSetting lockYaw = this.addSetting("lock-yaw", new BooleanSetting("Lock Yaw", true));
   private final BooleanSetting cancelServerPackets = this.addSetting("cancel-server-packets", new BooleanSetting("Cancel Server Packets", false));

   public EntityControl() {
      super("entity-control", "Entity Control", "Lets you control rideable entities without a saddle.", ModuleCategory.MOVEMENT);
   }

   @Override
   public void onEnable() {
      active = this;
      EntityControlVehicleHook.refresh();
      this.on(PacketReceiveNettyEvent.TYPE, this::onPacketReceive);
   }

   @Override
   public void onDisable() {
      active = null;
      EntityControlVehicleHook.refresh();
   }

   private void onPacketReceive(PacketReceiveNettyEvent event) {
      if (this.cancelServerPackets.get() && event.packet instanceof VehicleMoveS2CPacket) {
         event.setCancelled(true);
      }
   }

   public static boolean spoofSaddle() {
      EntityControl module = active;
      return module != null && module.spoofSaddle.get();
   }

   public static boolean maxJump() {
      EntityControl module = active;
      return module != null && module.maxJump.get();
   }

   public boolean locksYaw(Entity vehicle) {
      return this.lockYaw.get() && this.isTarget(vehicle);
   }

   private boolean isTarget(Entity entity) {
      if (entity instanceof AbstractBoatEntity) {
         return this.boats.get();
      } else {
         EntityType<?> type = entity.getType();
         if (type == EntityType.HORSE
            || type == EntityType.DONKEY
            || type == EntityType.MULE
            || type == EntityType.SKELETON_HORSE
            || type == EntityType.ZOMBIE_HORSE) {
            return this.horses.get();
         } else if (type == EntityType.CAMEL || type == EntityType.CAMEL_HUSK) {
            return this.camels.get();
         } else if (type == EntityType.PIG) {
            return this.pigs.get();
         } else if (type == EntityType.STRIDER) {
            return this.striders.get();
         } else if (type != EntityType.NAUTILUS && type != EntityType.ZOMBIE_NAUTILUS) {
            return type == EntityType.HAPPY_GHAST ? this.happyGhasts.get() : false;
         } else {
            return this.nautiluses.get();
         }
      }
   }
}
