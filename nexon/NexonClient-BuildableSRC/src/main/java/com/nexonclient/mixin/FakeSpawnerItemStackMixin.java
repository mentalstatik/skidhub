package com.nexonclient.mixin;

import com.nexonclient.modules.visuals.FakeSpawnerModule;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ItemStack.class})
public class FakeSpawnerItemStackMixin {
   private static final int SET_MOB_TYPE_BLUE = 2770632;

   private boolean nexon$isFakeSpawner() {
      return FakeSpawnerModule.active() != null && ((ItemStack)(Object)this).isOf(Items.YELLOW_STAINED_GLASS);
   }

   @Inject(
      method = {"getName"},
      at = {@At("RETURN")},
      cancellable = true,
      require = 0
   )
   private void nexon$spawnerName(CallbackInfoReturnable<Text> cir) {
      if (this.nexon$isFakeSpawner()) {
         cir.setReturnValue(Text.literal("Spawner").formatted(Formatting.LIGHT_PURPLE));
      }
   }

   @Inject(
      method = {"getTooltip"},
      at = {@At("RETURN")},
      cancellable = true,
      require = 0
   )
   private void nexon$spawnerTooltip(CallbackInfoReturnable<List<Text>> cir) {
      if (this.nexon$isFakeSpawner()) {
         List<Text> lines = new ArrayList<>();
         lines.add(Text.literal("Spawner").formatted(Formatting.LIGHT_PURPLE));
         lines.add(Text.literal("Skeleton").styled(s -> s.withColor(15925082)));
         lines.add(Text.empty());
         lines.add(Text.literal("Interact with Spawn Egg:").formatted(Formatting.GRAY));
         lines.add(Text.literal("Sets Mob Type").styled(s -> s.withColor(2770632)));
         cir.setReturnValue(lines);
      }
   }
}
