package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;

@Environment(EnvType.CLIENT)
public class FirstPersonItemEvent extends AlternateCancellableEvent {
  private static final MinecraftClient instance = MinecraftClient.getInstance();
  private final MatrixStack matrixStack;
  private final Hand hand;
  private final ItemStack icon;

  public FirstPersonItemEvent(MatrixStack matrixStack2, Hand hand2) {
    this(matrixStack2, hand2, ItemStack.EMPTY);
  }

  public FirstPersonItemEvent(MatrixStack matrixStack2, Hand hand2, ItemStack icon2) {
    this.matrixStack = matrixStack2;
    this.hand = hand2;
    this.icon = icon2;
  }

  public MatrixStack getMatrixStack() {
    return this.matrixStack;
  }

  public Hand getHand() {
    return this.hand;
  }

  public ItemStack getIcon() {
    return this.icon;
  }

  public boolean canMainArm() {
    AlternateWorldRenderEvent.ensureInitialized();
    if (instance != null && instance.player != null) {
      Arm arm;
      boolean flag;
      label38:
      {
        arm = instance.player.getMainArm();
        if (arm == Arm.RIGHT) {
          if (this.hand == Hand.MAIN_HAND) {
            flag = true;
            break label38;
          }
        }
        flag = false;
      }
      boolean flag2;
      label33:
      {
        flag2 = flag;
        if (arm == Arm.LEFT) {
          if (this.hand == Hand.OFF_HAND) {
            flag = true;
            break label33;
          }
        }
        flag = false;
      }
      return flag2 || flag;
    } else {
      return this.hand == Hand.MAIN_HAND;
    }
  }
}
