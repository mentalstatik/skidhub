package water.client.internal;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Arm;
import water.client.legacy.LegacyModuleManager;
import water.client.legacy.module.InterfaceModule;

public final class CustomHotbarModule extends HudModule {
  private final Timer timer = new Timer();
  private boolean enabled;

  public CustomHotbarModule() {
    super("Custom Hotbar", "Заменяет ванильный хотбар клиентским стеклянным дизайном.");
  }

  public static CustomHotbarModule isInstance() {
    return LegacyModuleManager.getINSTANCE().isInstance(CustomHotbarModule.class);
  }

  public static boolean canCustomHotbarModule() {
    CustomHotbarModule customHotbarModule = isInstance();
    return customHotbarModule != null && customHotbarModule.isEnabled();
  }

  public void getMatrices(DrawContext drawContext) {
    if (this.isEnabled() && drawContext != null && this.instance.player != null) {
      int selectedSlot = this.instance.player.getInventory().getSelectedSlot();
      if (!this.enabled) {
        this.timer.computeTimerWithDistance(selectedSlot);
        this.enabled = true;
      }
      this.timer.matchesState(selectedSlot, 0.22, Easings.quaternaryEASING_FUNCTION, true);
      this.timer.matchesState();
      float floatValue = drawContext.getScaledWindowWidth() * 0.5F - 1.0F;
      float y = drawContext.getScaledWindowHeight() - 22.0F;
      float xy = GuiTransforms.getWindow() / 2.0F;
      drawContext.getMatrices().pushMatrix();
      drawContext.getMatrices().scale(xy);
      Render2D.getBatchedBlurRenderer(drawContext);
      HudDrawing.applyHudDrawing((floatValue - 91.0F), y, 182.0F, 22.0F, min(182.0F, 22.0F), 1.0F);
      float x = (floatValue - 90.0F) + this.timer.getAmount() * 20.0F;
      float floatValue2 = min(20.0F, 20.0F);
      HudDrawing.getFloat(x, (y + 1.0F), 20.0F, 20.0F, floatValue2, 0.9F);
      int[] amountWithAmount = ClientPaletteBuffer.computeAmountWithAmount(0.74509805F);
      Render2D.applyRender2D(
          x,
          (y + 1.0F),
          20.0F,
          20.0F,
          floatValue2,
          0.75F,
          amountWithAmount[0],
          amountWithAmount[1],
          amountWithAmount[2],
          amountWithAmount[3]);
      if (!this.instance.player.getOffHandStack().isEmpty()) {
        boolean flag = this.instance.player.getMainArm().getOpposite() == Arm.LEFT;
        float floatValue3 = min(24.0F, 24.0F);
        HudDrawing.applyHudDrawing(
            (flag ? floatValue - 120.0F : floatValue + 97.0F),
            (y - 1.0F),
            24.0F,
            24.0F,
            floatValue3,
            1.0F);
        int[] amountWithAmount2 = ClientPaletteBuffer.computeAmountWithAmount(0.5647059F);
        Render2D.applyRender2D(
            (flag ? floatValue - 120.0F : floatValue + 97.0F),
            (y - 1.0F),
            24.0F,
            24.0F,
            floatValue3,
            0.5F,
            amountWithAmount2[0],
            amountWithAmount2[1],
            amountWithAmount2[2],
            amountWithAmount2[3]);
      }
      Render2D.flush();
      drawContext.getMatrices().popMatrix();
    }
  }

  @Override
  protected void onDisable() {
    this.enabled = false;
  }

  private static float min(float floatValue, float floatValue2) {
    InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
    float floatValue3 =
        instanceForINSTANCE != null ? instanceForINSTANCE.rectCornerRadiusSetting.getFloat() : 7.0F;
    return Math.min(floatValue3, Math.min(floatValue, floatValue2) * 0.5F);
  }
}
