package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import java.util.function.Predicate;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;

public class AutoHitCrystal extends Module {
   private final Setting<Boolean> obsidian = this.add(new BoolSetting("Place Obsidian", "Also places obsidian first when you look at another block.", true));
   private final Setting<Integer> placeDelay = this.add(new IntSetting("Place Delay", "Ticks between placing obsidian and the crystal.", 1, 0, 10));
   private final Setting<Integer> breakDelay = this.add(new IntSetting("Break Delay", "Ticks between placing the crystal and hitting it.", 1, 0, 10));
   private final Setting<Boolean> switchBack = this.add(new BoolSetting("Switch Back", "Goes back to the slot you held before when you let go.", true));
   private int timer;
   private int previous = -1;

   public AutoHitCrystal() {
      super("Auto Hit Crystal", "Hold right click: places obsidian, puts an end crystal on it and hits the crystal, again and again.", Category.COMBAT);
   }

   @Override
   public void onDisable() {
      this.restore();
   }

   @Override
   public void onTick() {
      if (mc.player != null && mc.world != null && mc.interactionManager != null && !mc.player.isSpectator()) {
         if (mc.currentScreen != null || !mc.options.useKey.isPressed()) {
            this.restore();
         } else if (this.timer > 0) {
            this.timer--;
         } else {
            HitResult hit = mc.crosshairTarget;
            if (hit instanceof EntityHitResult entityHit && entityHit.getEntity() instanceof EndCrystalEntity crystal) {
               mc.interactionManager.attackEntity(mc.player, crystal);
               mc.player.swingHand(Hand.MAIN_HAND);
               this.timer = this.placeDelay.get();
            } else if (hit instanceof BlockHitResult blockHit && hit.getType() == Type.BLOCK) {
               BlockPos pos = blockHit.getBlockPos();
               BlockState state = mc.world.getBlockState(pos);
               if (!state.isOf(Blocks.OBSIDIAN) && !state.isOf(Blocks.BEDROCK)) {
                  if (this.obsidian.get() && this.use(stack -> stack.isOf(Items.OBSIDIAN), blockHit)) {
                     this.timer = this.placeDelay.get();
                  }
               } else if (this.freeAbove(pos)) {
                  if (this.use(stack -> stack.isOf(Items.END_CRYSTAL), blockHit)) {
                     this.timer = this.breakDelay.get();
                  }
               }
            }
         }
      }
   }

   private boolean freeAbove(BlockPos pos) {
      BlockPos above = pos.up();
      if (!mc.world.isAir(above)) {
         return false;
      }

      Box space = new Box(above.getX(), above.getY(), above.getZ(), above.getX() + 1, above.getY() + 2, above.getZ() + 1);
      return mc.world.getOtherEntities(null, space).isEmpty();
   }

   private boolean use(Predicate<ItemStack> item, BlockHitResult hit) {
      int slot = CombatItems.hotbarSlot(item);
      if (slot < 0) {
         return false;
      }

      if (this.previous < 0) {
         this.previous = mc.player.getInventory().getSelectedSlot();
      }

      mc.player.getInventory().setSelectedSlot(slot);
      mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, hit);
      mc.player.swingHand(Hand.MAIN_HAND);
      return true;
   }

   private void restore() {
      if (this.previous >= 0 && this.switchBack.get() && mc.player != null) {
         mc.player.getInventory().setSelectedSlot(this.previous);
      }

      this.previous = -1;
   }
}
