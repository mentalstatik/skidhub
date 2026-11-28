package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.AbstractCauldronBlock;
import net.minecraft.block.AnvilBlock;
import net.minecraft.block.BedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ButtonBlock;
import net.minecraft.block.CakeBlock;
import net.minecraft.block.CartographyTableBlock;
import net.minecraft.block.ComparatorBlock;
import net.minecraft.block.ComposterBlock;
import net.minecraft.block.CraftingTableBlock;
import net.minecraft.block.DaylightDetectorBlock;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.FlowerPotBlock;
import net.minecraft.block.GrindstoneBlock;
import net.minecraft.block.LeverBlock;
import net.minecraft.block.LoomBlock;
import net.minecraft.block.NoteBlock;
import net.minecraft.block.RepeaterBlock;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.block.SmithingTableBlock;
import net.minecraft.block.StonecutterBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.hit.BlockHitResult;

public class AutoMine extends Module {
   private boolean mining;
   private boolean wasUse;

   public AutoMine() {
      super(LarpAddon.MISC, "auto-mine", "mines for you if you press right click with a pick");
   }

   private void release() {
      if (this.mining) {
         this.mining = false;
         if (this.mc.options != null) {
            this.mc.options.attackKey.setPressed(false);
            return;
         }
      }
   }

   @EventHandler
   private void onTick(Pre var1) {
      AutoMine var10000;
      if (this.mc.player != null && this.mc.world != null && this.mc.options != null) {
         boolean var18 = this.mc.options.useKey.isPressed();
         boolean var42;
         if (var18 && !this.wasUse) {
            var42 = true;
         } else {
            var42 = false;
         }

         this.wasUse = var18;
         if (this.mc.currentScreen == null && this.onPick()) {
            if (var42) {
               if (this.mining) {
                  this.release();
               } else if (this.plainBlock()) {
                  this.mining = true;
               }
            }

            if (this.mining) {
               this.mc.options.attackKey.setPressed(true);
               return;
            }

            return;
         }

         var10000 = this;
      } else {
         var10000 = this;
      }

      var10000.release();
   }

   @Override
   public void onDeactivate() {
      this.release();
      this.wasUse = false;
   }

   @Override
   public String getInfoString() {
      return null;
   }

   private boolean plainBlock() {
      if (!(this.mc.crosshairTarget instanceof BlockHitResult var11)) {
         return false;
      } else {
         BlockState var15 = this.mc.world.getBlockState(var11.getBlockPos());
         return var15.isAir() ? false : this.mc.player.isSneaking() || !interactable(var15);
      }
   }

   private boolean onPick() {
      return this.mc.player.getMainHandStack().isIn(ItemTags.PICKAXES);
   }

   private static boolean interactable(BlockState var0) {
      if (var0.hasBlockEntity()) {
         return true;
      } else {
         Block var6 = var0.getBlock();
         return var6 instanceof DoorBlock
            || var6 instanceof TrapdoorBlock
            || var6 instanceof FenceGateBlock
            || var6 instanceof ButtonBlock
            || var6 instanceof LeverBlock
            || var6 instanceof BedBlock
            || var6 instanceof NoteBlock
            || var6 instanceof RepeaterBlock
            || var6 instanceof ComparatorBlock
            || var6 instanceof DaylightDetectorBlock
            || var6 instanceof CakeBlock
            || var6 instanceof ComposterBlock
            || var6 instanceof FlowerPotBlock
            || var6 instanceof RespawnAnchorBlock
            || var6 instanceof AbstractCauldronBlock
            || var6 instanceof CraftingTableBlock
            || var6 instanceof AnvilBlock
            || var6 instanceof GrindstoneBlock
            || var6 instanceof StonecutterBlock
            || var6 instanceof LoomBlock
            || var6 instanceof CartographyTableBlock
            || var6 instanceof SmithingTableBlock;
      }
   }
}
