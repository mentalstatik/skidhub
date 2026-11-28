package com.nexonclient.modules.visuals;

import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.FakeSwaps;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.client.render.block.entity.MobSpawnerBlockEntityRenderer;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.SkeletonEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;

public class FakeSpawnerModule extends Module {
   private static final int SCAN_RADIUS = 8;
   private static final int FULL_BRIGHT = 15728880;
   private static final float BASE_SCALE = 0.53125F;
   private static final float SPIN_PER_TICK = 52.0F;
   private static FakeSpawnerModule instance;
   public final SliderSetting count = this.addSetting(
      new SliderSetting("Spawners per stack", "What the fake spawner menu says it holds.", 1.0F, 64.0F, 64.0F, 1.0F)
   );
   private final List<BlockPos> cages = new ArrayList<>();
   private final ItemStack spawnerStack = new ItemStack(Items.SPAWNER);
   private SkeletonEntity display;
   private int rescanCooldown;
   private float spin;
   private BlockPos lastScan;

   public FakeSpawnerModule() {
      super("Fake Spawner", "VISUALS", "Yellow stained glass looks like a skeleton spawner. Only you see it.");
      instance = this;
      WorldRenderEvents.AFTER_ENTITIES.register(this::renderCages);
   }

   public static FakeSpawnerModule active() {
      return instance != null && instance.isEnabled() ? instance : null;
   }

   public ItemStack spawnerStack() {
      return this.spawnerStack;
   }

   @Override
   protected void onEnable() {
      FakeSwaps.reloadChunks();
   }

   @Override
   protected void onDisable() {
      this.cages.clear();
      this.lastScan = null;
      FakeSwaps.reloadChunks();
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      ClientWorld world = mc.world;
      if (world != null && mc.player != null) {
         BlockPos at = mc.player.getBlockPos();
         boolean moved = this.lastScan == null || this.lastScan.getSquaredDistance(at) > 9.0;
         if (--this.rescanCooldown <= 0 && (moved || this.cages.isEmpty())) {
            this.rescanCooldown = moved ? 20 : 80;
            this.lastScan = at.toImmutable();
            this.rescan(world, at);
         }

         ParticleManager particles = mc.particleManager;

         for (BlockPos pos : this.cages) {
            double x = pos.getX() + world.random.nextDouble();
            double y = pos.getY() + world.random.nextDouble();
            double z = pos.getZ() + world.random.nextDouble();
            particles.addParticle(ParticleTypes.SMOKE, x, y, z, 0.0, 0.0, 0.0);
            particles.addParticle(ParticleTypes.FLAME, x, y, z, 0.0, 0.0, 0.0);
         }

         this.spin = (this.spin + 52.0F) % 360.0F;
      }
   }

   private void rescan(ClientWorld world, BlockPos center) {
      this.cages.clear();
      Mutable p = new Mutable();

      for (int x = -8; x <= 8; x++) {
         for (int y = -8; y <= 8; y++) {
            for (int z = -8; z <= 8; z++) {
               p.set(center.getX() + x, center.getY() + y, center.getZ() + z);
               if (world.getBlockState(p).isOf(Blocks.YELLOW_STAINED_GLASS)) {
                  this.cages.add(p.toImmutable());
               }
            }
         }
      }
   }

   private void renderCages(WorldRenderContext context) {
      if (this.isEnabled() && !this.cages.isEmpty() && context.matrices() != null) {
         MinecraftClient mc = MinecraftClient.getInstance();
         ClientWorld world = mc.world;
         if (world != null && mc.player != null) {
            if (this.display == null || this.display.getEntityWorld() != world) {
               this.display = new SkeletonEntity(EntityType.SKELETON, world);
            }

            float tickDelta = mc.getRenderTickCounter().getTickProgress(true);
            EntityRenderManager dispatcher = mc.getEntityRenderDispatcher();
            EntityRenderState state = dispatcher.getAndUpdateRenderState(this.display, tickDelta);
            state.light = 15728880;
            float scale = 0.53125F;
            float maxDim = Math.max(this.display.getWidth(), this.display.getHeight());
            if (maxDim > 1.0F) {
               scale /= maxDim;
            }

            MatrixStack matrices = context.matrices();
            CameraRenderState camera = context.worldState().cameraRenderState;
            Vec3d cam = camera.pos;

            for (BlockPos pos : this.cages) {
               matrices.push();
               matrices.translate(pos.getX() - cam.x, pos.getY() - cam.y, pos.getZ() - cam.z);
               MobSpawnerBlockEntityRenderer.renderDisplayEntity(matrices, context.commandQueue(), state, dispatcher, this.spin, scale, camera);
               matrices.pop();
            }
         }
      }
   }
}
