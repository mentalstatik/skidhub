package water.client.internal;

import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Items;
import net.minecraft.item.ShieldItem;
import net.minecraft.util.hit.BlockHitResult;
import org.lwjgl.glfw.GLFW;

public final class CombatAnchorMacro extends CombatModule {
  private final CombatNumberSettingValue combatNumberSettingValue;
  private final CombatNumberSettingValue primaryCombatNumberSettingValue;
  private final CombatNumberSettingValue secondaryCombatNumberSettingValue;
  private final CombatNumberSettingValue tertiaryCombatNumberSettingValue;
  private int count;
  private int primaryCount;
  private int secondaryCount;

  public CombatAnchorMacro() {
    String string = CombatText.computeString("Anchor Macro");
    CombatText.computeString("Automatically blows up respawn anchors for you");
    CombatModuleCategory COMBAT = CombatModuleCategory.COMBAT;
    super(string, COMBAT);
    this.combatNumberSettingValue =
        new CombatNumberSettingValue(CombatText.computeString("Switch Delay"), 0.0, 20.0, 0.0, 1.0);
    this.primaryCombatNumberSettingValue =
        new CombatNumberSettingValue(
            CombatText.computeString("Glowstone Delay"), 0.0, 20.0, 0.0, 1.0);
    this.secondaryCombatNumberSettingValue =
        new CombatNumberSettingValue(
            CombatText.computeString("Explode Delay"), 0.0, 20.0, 0.0, 1.0);
    this.tertiaryCombatNumberSettingValue =
        new CombatNumberSettingValue(CombatText.computeString("Totem Slot"), 1.0, 9.0, 1.0, 1.0);
    this.count = 0;
    this.primaryCount = 0;
    this.secondaryCount = 0;
    CombatSettingValue[] combatSettingValueArray = new CombatSettingValue[4];
    combatSettingValueArray[0] = this.combatNumberSettingValue;
    combatSettingValueArray[1] = this.primaryCombatNumberSettingValue;
    combatSettingValueArray[2] = this.secondaryCombatNumberSettingValue;
    combatSettingValueArray[3] = this.tertiaryCombatNumberSettingValue;
    this.addAll(combatSettingValueArray);
  }

  @Override
  public void onEnable() {
    this.resetCount();
    super.onEnable();
  }

  @Override
  public void onDisable() {
    super.onDisable();
  }

  @CombatSubscribe
  public void onTick(CombatTickEvent combatTickEvent) {
    if (this.instance.currentScreen == null && !this.canItem() && CombatKeyNames.canWindow(1)) {
      this.getBlockPos();
    }
  }

  private boolean canItem() {
    boolean flag =
        this.instance
                .player
                .getMainHandStack()
                .getItem()
                .getComponents()
                .contains(DataComponentTypes.FOOD)
            || this.instance
                .player
                .getOffHandStack()
                .getItem()
                .getComponents()
                .contains(DataComponentTypes.FOOD);
    boolean flag2 =
        this.instance.player.getMainHandStack().getItem() instanceof ShieldItem
            || this.instance.player.getOffHandStack().getItem() instanceof ShieldItem;
    boolean flag3 = GLFW.glfwGetMouseButton(this.instance.getWindow().getHandle(), 1) == 1;
    return (flag || flag2) && flag3;
  }

  private void getBlockPos() {
    if (this.instance.crosshairTarget instanceof BlockHitResult hitResult
        && CombatBlockUtils.canBlockState(hitResult.getBlockPos(), Blocks.RESPAWN_ANCHOR)) {
      this.instance.options.useKey.setPressed(false);
      if (CombatBlockUtils.canBlockStateForWorld(hitResult.getBlockPos())) {
        this.getMainHandStack(hitResult);
      } else if (CombatBlockUtils.canBlockState(hitResult.getBlockPos())) {
        this.getInventory(hitResult);
      }
    }
  }

  private void getMainHandStack(BlockHitResult hitResult) {
    if (!this.instance.player.getMainHandStack().isOf(Items.GLOWSTONE)) {
      if (this.count < this.combatNumberSettingValue.getCount()) {
        this.count = (this.count + 1);
        return;
      }
      this.count = 0;
      CombatInventoryUtils.swap(Items.GLOWSTONE);
    }
    if (this.instance.player.getMainHandStack().isOf(Items.GLOWSTONE)) {
      if (this.primaryCount < this.primaryCombatNumberSettingValue.getCount()) {
        this.primaryCount = (this.primaryCount + 1);
        return;
      }
      this.primaryCount = 0;
      CombatBlockUtils.isAccepted(hitResult);
    }
  }

  private void getInventory(BlockHitResult hitResult) {
    int slot = this.tertiaryCombatNumberSettingValue.getCount() - 1;
    if (this.instance.player.getInventory().getSelectedSlot() != slot) {
      if (this.count < this.combatNumberSettingValue.getCount()) {
        this.count = (this.count + 1);
        return;
      }
      this.count = 0;
      this.instance.player.getInventory().setSelectedSlot(slot);
    }
    if (this.instance.player.getInventory().getSelectedSlot() == slot) {
      if (this.secondaryCount < this.secondaryCombatNumberSettingValue.getCount()) {
        this.secondaryCount = (this.secondaryCount + 1);
        return;
      }
      this.secondaryCount = 0;
      CombatBlockUtils.isAccepted(hitResult);
    }
  }

  private void resetCount() {
    this.count = 0;
    this.primaryCount = 0;
    this.secondaryCount = 0;
  }
}
