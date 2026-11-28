package com.nexonclient.modules.combat;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import java.util.Set;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

public class MaceSwapModule extends Module {
   private static final Set<Item> SWORDS = Set.of(
      Items.WOODEN_SWORD, Items.STONE_SWORD, Items.IRON_SWORD, Items.GOLDEN_SWORD, Items.DIAMOND_SWORD, Items.NETHERITE_SWORD
   );
   public final BooleanSetting switchBack;
   public final SliderSetting switchDelay;
   private int returnSlot = -1;
   private boolean waitingToSwapBack;
   private int switchBackTicks;
   private static MaceSwapModule instance;
   public SliderSetting minFall;

   public static MaceSwapModule getActive() {
      return instance != null && instance.isEnabled() ? instance : null;
   }

   public MaceSwapModule() {
      super("Mace Swap", "COMBAT", "Swaps to your mace when you hit while falling, then back.");
      this.switchBack = this.addSetting(new BooleanSetting("Switch Back", true));
      this.switchDelay = this.addSetting(new SliderSetting("Switch Delay", 0.0F, 20.0F, 2.0F, 1.0F));
      this.minFall = this.addSetting(new SliderSetting("Min fall height", 0.0F, 10.0F, 1.5F, 0.5F, " blocks"));
      instance = this;
   }

   @Override
   protected void onEnable() {
      this.resetState();
   }

   @Override
   protected void onDisable() {
      this.resetState();
   }

   private void resetState() {
      this.returnSlot = -1;
      this.waitingToSwapBack = false;
      this.switchBackTicks = 0;
   }
}
