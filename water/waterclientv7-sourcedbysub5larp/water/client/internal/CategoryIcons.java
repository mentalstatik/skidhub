package water.client.internal;

public final class CategoryIcons {
  public static int computeCount(GuiCategory SETTINGS2) {
    byte byteValue;
    switch (SETTINGS2) {
      case BASEFINDING:
        byteValue = 1;
        break;
      case COMBAT:
        byteValue = 2;
        break;
      case RENDER:
        byteValue = 3;
        break;
      case CLIENT:
        byteValue = 4;
        break;
      case MISC:
        byteValue = 5;
        break;
      case SETTINGS:
        byteValue = 6;
        break;
      default:
        byteValue = -1;
    }
    return byteValue;
  }

  public static void applyCategoryIcons(
      GuiRenderer guiRenderer, int intValue, float floatValue, float floatValue2, int intValue2) {
    float floatValue3 = Math.max(0.8F, 1.1666666F);
    float floatValue4 = floatValue - 7.0F;
    float floatValue5 = floatValue2 - 7.0F;
    switch (intValue) {
      case 1:
        guiRenderer.applyGuiRenderer(floatValue, floatValue2, 5.833333F, floatValue3, intValue2);
        guiRenderer.applyGuiRenderer(floatValue, floatValue2, 3.5F, floatValue3, intValue2);
        guiRenderer.applyGuiRenderer(floatValue, floatValue2, 1.1666666F, floatValue3, intValue2);
        break;
      case 2:
        float[] floatValues =
            new float[] {
              11.0F, 19.0F, 5.0F, 13.0F, 5.0F, 21.0F, 3.0F, 19.0F, 8.0F, 16.0F, 4.0F, 20.0F
            };
        float[] floatValues2 = floatValues;
        int intValue3 = intValue2;
        GuiRenderer guiRenderer2 = guiRenderer;
        applyCategoryIcons(
            guiRenderer2, floatValue4, floatValue5, floatValue3, intValue3, floatValues2);
        floatValues =
            new float[] {
              9.5F, 17.5F, 20.4F, 6.6F, 21.0F, 5.2F, 21.0F, 3.0F, 18.8F, 3.0F, 17.4F, 3.6F, 6.5F,
              14.5F
            };
        float[] floatValues3 = floatValues;
        int intValue4 = intValue2;
        GuiRenderer guiRenderer3 = guiRenderer;
        applyCategoryIcons(
            guiRenderer3, floatValue4, floatValue5, floatValue3, intValue4, floatValues3);
        break;
      case 3:
        float[] floatValues4 =
            new float[] {
              2.0F, 12.0F, 4.5F, 8.5F, 8.0F, 6.2F, 12.0F, 5.5F, 16.0F, 6.2F, 19.5F, 8.5F, 22.0F,
              12.0F, 19.5F, 15.5F, 16.0F, 17.8F, 12.0F, 18.5F, 8.0F, 17.8F, 4.5F, 15.5F, 2.0F, 12.0F
            };
        int intValue5 = intValue2;
        GuiRenderer guiRenderer4 = guiRenderer;
        applyCategoryIcons(
            guiRenderer4, floatValue4, floatValue5, floatValue3, intValue5, floatValues4);
        guiRenderer.applyGuiRenderer(floatValue, floatValue2, 1.75F, floatValue3, intValue2);
        break;
      case 4:
        float waterclient_chatAnimDisplacement = floatValue5 + 2.9166665F;
        int intValue6 = intValue2;
        float floatValue6 = floatValue;
        GuiRenderer guiRenderer5 = guiRenderer;
        applyCategoryIcons(
            guiRenderer5, floatValue6, waterclient_chatAnimDisplacement, floatValue3, intValue6);
        float[] floatValues5 =
            new float[] {
              3.0F, 5.0F, 3.0F, 19.0F, 5.0F, 21.0F, 9.0F, 22.0F, 15.0F, 22.0F, 19.0F, 21.0F, 21.0F,
              19.0F, 21.0F, 5.0F
            };
        float[] floatValues6 = floatValues5;
        int intValue7 = intValue2;
        GuiRenderer guiRenderer6 = guiRenderer;
        applyCategoryIcons(
            guiRenderer6, floatValue4, floatValue5, floatValue3, intValue7, floatValues6);
        floatValues5 =
            new float[] {
              3.0F, 12.0F, 5.0F, 14.0F, 9.0F, 15.0F, 15.0F, 15.0F, 19.0F, 14.0F, 21.0F, 12.0F
            };
        float[] floatValues7 = floatValues5;
        int intValue8 = intValue2;
        GuiRenderer guiRenderer7 = guiRenderer;
        applyCategoryIcons(
            guiRenderer7, floatValue4, floatValue5, floatValue3, intValue8, floatValues7);
        break;
      case 5:
        float[] floatValues8 =
            new float[] {
              12.0F, 2.0F, 21.0F, 7.0F, 21.0F, 17.0F, 12.0F, 22.0F, 3.0F, 17.0F, 3.0F, 7.0F, 12.0F,
              2.0F, 21.0F, 7.0F, 12.0F, 12.0F, 3.0F, 7.0F
            };
        float[] floatValues9 = floatValues8;
        int intValue9 = intValue2;
        GuiRenderer guiRenderer8 = guiRenderer;
        applyCategoryIcons(
            guiRenderer8, floatValue4, floatValue5, floatValue3, intValue9, floatValues9);
        floatValues8 = new float[] {12.0F, 12.0F, 12.0F, 22.0F, 7.5F, 4.3F, 16.5F, 9.4F};
        float[] floatValues10 = floatValues8;
        int intValue10 = intValue2;
        GuiRenderer guiRenderer9 = guiRenderer;
        applyCategoryIcons(
            guiRenderer9, floatValue4, floatValue5, floatValue3, intValue10, floatValues10);
        break;
      case 6:
        guiRenderer.applyGuiRenderer(floatValue, floatValue2, 1.75F, floatValue3, intValue2);
        guiRenderer.applyGuiRenderer(floatValue, floatValue2, 4.6666665F, floatValue3, intValue2);
        for (int index = 0; index < 8; index++) {
          double doubleValue = index * Math.PI / 4.0;
          float floatValue7 = floatValue + (float) Math.cos(doubleValue) * 8.0F * 0.5833333F;
          float waterclient_chatAnimDisplacement2 =
              floatValue2 + (float) Math.sin(doubleValue) * 8.0F * 0.5833333F;
          float floatValue8 = floatValue + (float) Math.cos(doubleValue) * 10.0F * 0.5833333F;
          float floatValue9 = floatValue2 + (float) Math.sin(doubleValue) * 10.0F * 0.5833333F;
          guiRenderer.line(
              floatValue7,
              waterclient_chatAnimDisplacement2,
              floatValue8,
              floatValue9,
              floatValue3,
              intValue2);
        }
    }
  }

  private static void applyCategoryIcons(
      GuiRenderer guiRenderer,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue,
      float... floatValues) {
    for (byte index = 2; index < floatValues.length; index += 2) {
      guiRenderer.line(
          floatValue + floatValues[index - 2] * 0.5833333F,
          floatValue2 + floatValues[index - 1] * 0.5833333F,
          floatValue + floatValues[index] * 0.5833333F,
          floatValue2 + floatValues[index + 1] * 0.5833333F,
          floatValue3,
          intValue);
    }
  }

  private static void applyCategoryIcons(
      GuiRenderer guiRenderer,
      float floatValue,
      float waterclient_chatAnimDisplacement,
      float floatValue2,
      int intValue) {
    float floatValue3 = floatValue + 5.25F;
    float waterclient_chatAnimDisplacement2 = waterclient_chatAnimDisplacement;
    for (int index = 1; index <= 16; index++) {
      double doubleValue = index * Math.PI * 2.0 / 16.0;
      float floatValue4 = floatValue + (float) Math.cos(doubleValue) * 5.25F;
      float floatValue5 = waterclient_chatAnimDisplacement + (float) Math.sin(doubleValue) * 1.75F;
      guiRenderer.line(
          floatValue3,
          waterclient_chatAnimDisplacement2,
          floatValue4,
          floatValue5,
          floatValue2,
          intValue);
      floatValue3 = floatValue4;
      waterclient_chatAnimDisplacement2 = floatValue5;
    }
  }

  public static String computeString(int intValue) {
    String text;
    switch (intValue) {
      case 1:
        text = "base_hunting";
        break;
      case 2:
        text = "combat";
        break;
      case 3:
        text = "render";
        break;
      case 4:
        text = "client";
        break;
      case 5:
        text = "misc";
        break;
      default:
        text = null;
    }
    return text == null ? null : "water:textures/gui/categories/" + text + ".png";
  }
}
