package water.client.internal;

public final class DragHints {
  private static final String elementCodec = "Press RMB to cancel the action.";

  public static void getAmount(
      DragPosition dragPosition,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    float amount = dragPosition.getAmount();
    float primaryAmount = dragPosition.getPrimaryAmount();
    float senaryAmount = dragPosition.getSenaryAmount();
    float septenaryAmount = dragPosition.getSeptenaryAmount();
    int intValue = clamp(235, floatValue5);
    DragCoordinates.ensureInitialized();
    int color = clamp(65, floatValue5);
    for (int index = 2; index >= 0; index--) {
      float floatValue6 = index * 2.5F;
      Render2D.applyRender2D(
          amount - floatValue6,
          primaryAmount - floatValue6,
          floatValue3 + floatValue6 * 2.0F,
          floatValue4 + floatValue6 * 2.0F,
          7.0F + floatValue6,
          0.9F,
          index == 0 ? intValue : color);
    }
    clamp(senaryAmount, septenaryAmount, amount, primaryAmount, floatValue5);
    float floatValue7 = senaryAmount + floatValue;
    float floatValue8 = amount + floatValue3;
    clamp(floatValue7, septenaryAmount, floatValue8, primaryAmount, floatValue5);
    float floatValue11 = septenaryAmount + floatValue2;
    float floatValue12 = primaryAmount + floatValue4;
    clamp(senaryAmount, floatValue11, amount, floatValue12, floatValue5);
    floatValue7 = senaryAmount + floatValue;
    floatValue11 = septenaryAmount + floatValue2;
    floatValue8 = amount + floatValue3;
    floatValue12 = primaryAmount + floatValue4;
    clamp(floatValue7, floatValue11, floatValue8, floatValue12, floatValue5);
    Render2D.enqueue(
        amount, 0.0F, amount, DragCoordinates.getWindowAndFramebufferHeight(), 0.5F, color);
    Render2D.enqueue(
        0.0F,
        primaryAmount,
        DragCoordinates.getWindowAndFramebufferWidth(),
        primaryAmount,
        0.5F,
        color);
    String elementCodec2 = elementCodec;
    float floatValue19 = FontFamily.MONTSERRAT_MEDIUM.width(elementCodec2, 6.5F);
    float width = floatValue19 + 18.0F;
    float x = DragCoordinates.max(amount + (floatValue3 - width) * 0.5F, width);
    float y = DragCoordinates.maxWithAmountAmount(primaryAmount + floatValue4 + 12.0F, 17.0F);
    Render2D.applyRender2DWithAmountAmountAmount(
        x, y, width, 17.0F, 8.0F, (int) (195.0F * floatValue5) << 24 | 3155512);
    FontFamily.MONTSERRAT_MEDIUM.draw(elementCodec2, x + 9.0F, y + 5.0F, 6.5F, intValue);
  }

  private static int clamp(int intValue, float floatValue) {
    return (int) (intValue * Math.clamp(floatValue, 0.0F, 1.0F)) << 24 | 16777215;
  }

  private static void clamp(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    DragCoordinates.ensureInitialized();
    float floatValue6 = (float) Math.hypot(floatValue3 - floatValue, floatValue4 - floatValue2);
    if (!(floatValue6 < 1.0F)) {
      for (float floatValue7 = 0.0F; floatValue7 < floatValue6; floatValue7 += 8.0F) {
        float floatValue8 = floatValue7 / floatValue6;
        float floatValue9 = Math.min(floatValue7 + 4.0F, floatValue6) / floatValue6;
        Render2D.enqueue(
            (floatValue + (floatValue3 - floatValue) * floatValue8),
            (floatValue2 + (floatValue4 - floatValue2) * floatValue8),
            (floatValue + (floatValue3 - floatValue) * floatValue9),
            (floatValue2 + (floatValue4 - floatValue2) * floatValue9),
            0.8F,
            clamp(165, floatValue5));
      }
    }
  }

  public static void getAmount(DragPosition dragPosition, float floatValue, float floatValue2) {
    dragPosition.updateAmount(DragCoordinates.max(dragPosition.getAmount(), floatValue));
    dragPosition.updatePrimaryAmount(
        DragCoordinates.maxWithAmountAmount(dragPosition.getPrimaryAmount(), floatValue2));
  }

  public static void initialize() {}
}
