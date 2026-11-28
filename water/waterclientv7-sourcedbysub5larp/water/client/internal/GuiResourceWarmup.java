package water.client.internal;

import net.minecraft.client.gui.DrawContext;

public final class GuiResourceWarmup {
  private static final GuiResourceWarmup INSTANCE = new GuiResourceWarmup();
  private static volatile int count = 5;

  private GuiResourceWarmup() {}

  public static void resetCount() {
    count = 5;
  }

  public static void getINSTANCE() {
    EventBus.getINSTANCE().subscribe(INSTANCE);
  }

  @Subscribe
  public void onHud(GuiRenderEvent guiRenderEvent) {
    applyRender2D(guiRenderEvent.getDrawContext());
  }

  public static void applyRender2D(DrawContext drawContext) {
    if (count > 0) {
      count = (count - 1);
      Render2D.getBatchedBlurRenderer(drawContext);
      Render2D.applyRender2DWithAmountAmountAmount(
          -20.0F, 0.0F, 2.0F, 2.0F, 1.0F, 8.0F, 1.0F, 33554431);
      Render2D.applyRender2DForRender2D();
      float[] floatValues = new float[] {1.0F, 1.0F, 1.0F, 1.0F};
      Render2D.enqueue(
          -20.0F,
          0.0F,
          2.0F,
          2.0F,
          floatValues,
          1.0F,
          0,
          1.0F,
          25.0F,
          33554431,
          0.5F,
          0.5F,
          0.1F,
          1.0F);
      Render2D.applyRender2DWithAmountAmountAmount(-20.0F, 0.0F, 2.0F, 2.0F, 1.0F, 33554431);
      Render2D.applyRender2D(
          -20.0F, 0.0F, 2.0F, 2.0F, 1.0F, 0.0F, 0.0F, 1.0F, 33554431, 33554431, 33554431, 33554431);
      Render2D.applyRender2D(
          -20.0F, 0.0F, 2.0F, 2.0F, 1.0F, 1.0F, 1.0F, 1.0F, 0.7F, 0, 25859059, 0, 25859059);
      Render2D.applyRender2D(-20.0F, 0.0F, 2.0F, 2.0F, 1.0F, 1.0F, 33554431);
      Render2D.applyRender2D(-20.0F, 1.0F, 1.0F, 33554431);
      Render2D.applyRender2DWithAmountAmountAmount(-20.0F, 0.0F, 2.0F, 2.0F, 0.003921569F);
      Render2D.enqueue(-20.0F, 0.0F, 2.0F, 2.0F, 33554431, 0.003921569F);
      Render2D.applyRender2D();
      Render2D.enqueue(-20.0F, 0.0F, 2.0F, 2.0F, 1.0F, 33554431, 33554431, 1.0F, 2.0F);
      Render2D.getRippleRendererForRender2D();
      Render2D.enqueue();
      FontFamily.WATERCLIENT.msdf("pjri", -20.0F, 0.0F, 6.5F, 33554431);
      FontFamily.EVENT_ICONS.msdf("\ue104\ue106\ue105", -20.0F, 0.0F, 8.0F, 33554431);
      FontFamily.MONTSERRAT_MEDIUM.draw("Ag", -20.0F, 0.0F, 7.0F, 33554431);
      FontFamily.MONTSERRAT_MEDIUM.fade(
          "Ag", -20.0F, 0.0F, 5.5F, 33554431, 0.0F, 10.0F, 5.0F, 1.0F, 1.0F);
      FontFamily.MONTSERRAT_MEDIUM.shimmer(
          "Ag", -20.0F, 0.0F, 7.0F, 33554431, 0.5F, 0.35F, 0.5F, 0.003921569F);
      GifLoader.draw(-20.0F, 0.0F, 2.0F, 2.0F, 1.0F, "waterclient:gif/kity.gif", 0.003921569F);
      LegacyClickGuiScreen.INSTANCE.warmupRender();
      Render2D.flush();
    }
  }

  public static void ensureInitialized() {}
}
