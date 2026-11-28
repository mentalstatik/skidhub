package Yuki.lumiclient.module.impl;

import Yuki.lumiclient.module.Category;
import Yuki.lumiclient.module.Module;
import Yuki.lumiclient.settings.KeybindSetting;
import Yuki.lumiclient.settings.SliderSetting;
import Yuki.lumiclient.util.BlockHelper;
import Yuki.lumiclient.util.InventoryHelper;
import java.util.List;
import net.minecraft.util.Hand;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.world.World;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.hit.HitResult;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.hit.HitResult.Type;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;

public class AutoCrystalModule extends Module {
   public final KeybindSetting activateKey = (KeybindSetting)this.addSetting(new KeybindSetting("Activate Key", "Hold to place + break (default RMB)", 1));
   public final SliderSetting breakDelay = (SliderSetting)this.addSetting(new SliderSetting("Break Delay", "Ticks between crystal breaks", (double)1.0F, (double)0.0F, (double)20.0F, (double)1.0F, "t"));
   public final SliderSetting placeDelay = (SliderSetting)this.addSetting(new SliderSetting("Place Delay", "Ticks between crystal places", (double)1.0F, (double)0.0F, (double)20.0F, (double)1.0F, "t"));
   public final SliderSetting range = (SliderSetting)this.addSetting(new SliderSetting("Break Range", "Max distance to a crystal you'll break (vanilla reach ~3)", (double)3.0F, (double)1.0F, (double)6.0F, (double)0.5F, "m"));
   private int breakCooldown;
   private int placeCooldown;
   private int savedSlot = -1;
   private int lastBrokenId = -1;
   private boolean wasActive;

   public AutoCrystalModule() {
      super("Auto Crystal", "Hold RMB to auto place + break crystals on obsidian or bedrock", Category.COMBAT);
   }

   protected void onEnable() {
      this.resetAll();
   }

   protected void onDisable() {
      this.restoreSlot();
      this.resetAll();
   }

   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && mc.interactionManager != null && mc.world != null && mc.currentScreen == null && this.isTriggerHeld(mc)) {
         this.wasActive = true;
         this.tickCooldowns();
         if ((Integer)this.activateKey.get() == 1) {
            mc.options.useKey.setPressed(false);
         }

         HitResult hitResult = mc.crosshairTarget;
         if (hitResult instanceof EntityHitResult) {
            EntityHitResult ehr = (EntityHitResult)hitResult;
            Entity var5 = ehr.getEntity();
            if (var5 instanceof EndCrystalEntity) {
               EndCrystalEntity crystal = (EndCrystalEntity)var5;
               if (this.tryBreak(mc, crystal)) {
                  this.lastBrokenId = crystal.getId();
               }

               return;
            }
         }

         if (hitResult instanceof BlockHitResult) {
            BlockHitResult hit = (BlockHitResult)hitResult;
            if (hit.getType() == Type.BLOCK) {
               BlockPos clicked = hit.getBlockPos();
               if (isCrystalBase(mc.world, clicked)) {
                  this.serviceBase(mc, hit, clicked);
               }
            }
         }
      } else {
         this.endActiveHold();
      }

   }

   private void serviceBase(MinecraftClient mc, BlockHitResult hit, BlockPos base) {
      EndCrystalEntity crystal = crystalOn(mc.world, base);
      if (crystal != null) {
         if (this.tryBreak(mc, crystal)) {
            this.lastBrokenId = crystal.getId();
         }
      } else {
         this.lastBrokenId = -1;
         if (this.placeCooldown == 0 && canFitCrystal(mc.world, base)) {
            Hand hand = this.equip(mc, Items.END_CRYSTAL);
            if (hand != null) {
               BlockHelper.interactBlock(hit, hand, true);
               this.placeCooldown = this.placeDelay.getInt();
            }
         }
      }

   }

   private boolean tryBreak(MinecraftClient mc, EndCrystalEntity crystal) {
      if (this.breakCooldown != 0) {
         return false;
      } else if (crystal.getId() == this.lastBrokenId) {
         return false;
      } else if (mc.player.getEyePos().distanceTo(crystal.getEntityPos()) > (Double)this.range.get()) {
         return false;
      } else {
         mc.interactionManager.attackEntity(mc.player, crystal);
         mc.player.swingHand(Hand.MAIN_HAND);
         this.breakCooldown = this.breakDelay.getInt();
         return true;
      }
   }

   private @Nullable Hand equip(MinecraftClient mc, Item item) {
      ClientPlayerEntity player = mc.player;
      if (player.getMainHandStack().isOf(item)) {
         return Hand.MAIN_HAND;
      } else if (player.getOffHandStack().isOf(item)) {
         return Hand.OFF_HAND;
      } else {
         int slot = InventoryHelper.getHotbarSlot(item);
         if (slot < 0) {
            return null;
         } else {
            if (this.savedSlot < 0) {
               this.savedSlot = player.getInventory().getSelectedSlot();
            }

            InventoryHelper.selectHotbarSlot(slot);
            return Hand.MAIN_HAND;
         }
      }
   }

   private static boolean isCrystalBase(World level, BlockPos pos) {
      BlockState state = level.getBlockState(pos);
      return state.isOf(Blocks.OBSIDIAN) || state.isOf(Blocks.BEDROCK);
   }

   private static @Nullable EndCrystalEntity crystalOn(World level, BlockPos base) {
      BlockPos up = base.up();
      Box region = new Box((double)up.getX() + (double)0.125F, (double)up.getY() - 0.1, (double)up.getZ() + (double)0.125F, (double)up.getX() + (double)0.875F, (double)up.getY() + (double)2.5F, (double)up.getZ() + (double)0.875F);
      List<EndCrystalEntity> found = level.getEntitiesByClass(EndCrystalEntity.class, region, (e) -> true);
      return found.isEmpty() ? null : (EndCrystalEntity)found.get(0);
   }

   private static boolean canFitCrystal(World level, BlockPos base) {
      BlockPos up = base.up();
      if (!level.getBlockState(up).isAir()) {
         return false;
      } else {
         Box box = new Box((double)up.getX(), (double)up.getY(), (double)up.getZ(), (double)up.getX() + (double)1.0F, (double)up.getY() + (double)2.0F, (double)up.getZ() + (double)1.0F);
         return level.getNonSpectatingEntities(Entity.class, box).isEmpty();
      }
   }

   private void tickCooldowns() {
      if (this.breakCooldown > 0) {
         --this.breakCooldown;
      }

      if (this.placeCooldown > 0) {
         --this.placeCooldown;
      }

   }

   private boolean isTriggerHeld(MinecraftClient mc) {
      int key = (Integer)this.activateKey.get();
      if (key == -1) {
         return false;
      } else if (key <= 7) {
         return GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), key) == 1;
      } else {
         return InputUtil.isKeyPressed(mc.getWindow(), key);
      }
   }

   private void endActiveHold() {
      if (this.wasActive) {
         this.restoreSlot();
         this.breakCooldown = 0;
         this.placeCooldown = 0;
         this.lastBrokenId = -1;
         this.wasActive = false;
      }

   }

   private void restoreSlot() {
      if (this.savedSlot >= 0) {
         InventoryHelper.selectHotbarSlot(this.savedSlot);
      }

      this.savedSlot = -1;
   }

   private void resetAll() {
      this.breakCooldown = 0;
      this.placeCooldown = 0;
      this.savedSlot = -1;
      this.lastBrokenId = -1;
      this.wasActive = false;
   }
}
