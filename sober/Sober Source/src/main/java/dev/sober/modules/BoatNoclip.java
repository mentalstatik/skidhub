package dev.sober.modules;

import dev.sober.event.Stage;
import dev.sober.event.impl.TickEvent;
import dev.sober.module.BusModule;
import dev.sober.module.ModuleCategory;
import dev.sober.module.ModuleRegistry;
import dev.sober.modules.entitycontrol.EntityControlVehicleHook;
import dev.sober.setting.lite.NumberSetting;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.vehicle.AbstractBoatEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.shape.VoxelShape;

public final class BoatNoclip extends BusModule {
   public static volatile BoatNoclip active;
   private final NumberSetting speed = this.addSetting("speed", new NumberSetting("Speed", 10.0F, 0.0F, 50.0F).step(0.5F));
   private final NumberSetting speedInsideBlocks = this.addSetting(
      "speed-inside-blocks", new NumberSetting("Speed Inside Blocks", 5.0F, 0.0F, 50.0F).step(0.5F)
   );
   private final NumberSetting verticalSpeed = this.addSetting("vertical-speed", new NumberSetting("Vertical Speed", 6.0F, 0.0F, 20.0F).step(0.5F));
   private final NumberSetting fallSpeed = this.addSetting("fall-speed", new NumberSetting("Fall Speed", 0.0F, 0.0F, 10.0F).step(0.1F));
   private AbstractBoatEntity noclipBoat;

   public BoatNoclip() {
      super("boat-noclip", "Boat Noclip", "Fly your boat through blocks and entities.", ModuleCategory.MOVEMENT);
   }

   @Override
   public void onEnable() {
      Boatfly fly = ModuleRegistry.get(Boatfly.class);
      if (fly != null) {
         fly.setEnabled(false);
      }

      active = this;
      EntityControlVehicleHook.refresh();
      this.on(TickEvent.TYPE, Stage.PRE, this::onPreTick);
   }

   @Override
   public void onDisable() {
      active = null;
      EntityControlVehicleHook.refresh();
      this.releaseBoat();
   }

   private void onPreTick(TickEvent event) {
      ClientPlayerEntity player = MinecraftClient.getInstance().player;
      if (this.noclipBoat != null && (player == null || player.getVehicle() != this.noclipBoat)) {
         this.releaseBoat();
      }
   }

   private void releaseBoat() {
      if (this.noclipBoat != null) {
         this.noclipBoat.noClip = false;
      }

      this.noclipBoat = null;
   }

   public Vec3d boatMovement(AbstractBoatEntity boat, ClientPlayerEntity player) {
      if (this.noclipBoat != boat) {
         this.releaseBoat();
         this.noclipBoat = boat;
      }

      boat.noClip = true;
      double blocksPerSecond = isInsideBlock(boat, player) ? this.speedInsideBlocks.get() : this.speed.get();
      Vec3d horizontal = EntityControlVehicleHook.horizontalVelocity(player, blocksPerSecond);
      MinecraftClient mc = MinecraftClient.getInstance();
      double velY = 0.0;
      if (EntityControlVehicleHook.isPhysicallyDown(mc.options.jumpKey)) {
         velY += this.verticalSpeed.get() / 20.0;
      }

      if (EntityControlVehicleHook.isPhysicallyDown(mc.options.sprintKey)) {
         velY -= this.verticalSpeed.get() / 20.0;
      } else {
         velY -= this.fallSpeed.get() / 20.0;
      }

      return new Vec3d(horizontal.x, velY, horizontal.z);
   }

   private static boolean isInsideBlock(AbstractBoatEntity boat, ClientPlayerEntity player) {
      ClientWorld world = MinecraftClient.getInstance().world;
      if (world == null) {
         return false;
      }

      Box boatBox = boat.getBoundingBox();
      Box box = boatBox.shrink(0.0, 0.05, 0.0).expand(0.5, 0.0, 0.5);
      Mutable pos = new Mutable();

      for (int x = MathHelper.floor(box.minX); x <= MathHelper.floor(box.maxX); x++) {
         for (int y = MathHelper.floor(box.minY); y <= MathHelper.floor(box.maxY); y++) {
            for (int z = MathHelper.floor(box.minZ); z <= MathHelper.floor(box.maxZ); z++) {
               BlockState state = world.getBlockState(pos.set(x, y, z));
               if (!state.isAir()) {
                  VoxelShape shape = state.getCollisionShape(world, pos, ShapeContext.absent());
                  if (!shape.isEmpty() && boatBox.intersects(shape.getBoundingBox().offset(pos))) {
                     return true;
                  }
               }
            }
         }
      }

      for (Entity other : world.getOtherEntities(boat, box)) {
         if (other != player && !other.hasPassenger(boat) && !boat.hasPassenger(other) && other.isAlive() && other.getBoundingBox().intersects(box)) {
            return true;
         }
      }

      return false;
   }
}
