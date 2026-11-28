package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.ChunkPos;

public final class ArrowTexture {
  private static final String elementCodec = "waterclient:textures/arrows/arrows1.png";

  public static void getMatrices(
      DrawContext drawContext, GuiRenderer guiRenderer, float x, float y, float floatValue) {
    HudMarkers.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.player != null && instance.world != null) {
      float floatValue2 = floatValue - 12.0F;
      float floatValue3 = floatValue2 / 33.0F;
      float x2 = x + 6.0F;
      float y2 = y + 6.0F;
      guiRenderer.applyGuiRenderer(x, y, floatValue, floatValue, 8.0F, -284153051);
      guiRenderer.rectOutline(x, y, floatValue, floatValue, 8.0F, 1.0F, -12202592);
      guiRenderer.applyGuiRenderer(x2, y2, floatValue2, floatValue2, 2.0F, -14364373);
      ChunkPos chunkPos = instance.player.getChunkPos();
      float floatValue4 = x + floatValue / 2.0F;
      float waterclient_chatAnimDisplacement = y + floatValue / 2.0F;
      int[][] intValuesArray = new int[35][35];
      int z = chunkPos.z;
      int x3 = chunkPos.x;
      for (HudMarkers.ChunkMarker chunkMarker : HudMarkers.INSTANCE.nearby(x3, z)) {
        HudMarkers.Source source =
            chunkMarker.sources().contains(HudMarkers.Source.FUTURE)
                ? HudMarkers.Source.FUTURE
                : chunkMarker.sources().getFirst();
        intValuesArray[chunkMarker.z() - chunkPos.z + 17][chunkMarker.x() - chunkPos.x + 17] =
            source == HudMarkers.Source.OG ? -16221099 : source.color;
      }
      for (int index = 0; index < 35; index++) {
        int index2 = 0;
        while (index2 < 35) {
          int color = intValuesArray[index][index2];
          int index3 = index2 + 1;
          while (index3 < 35 && intValuesArray[index][index3] == color) {
            index3++;
          }
          if (color != 0) {
            float floatValue5 =
                floatValue4
                    + (float) (chunkPos.x + index2 - 17 - instance.player.getX() / 16.0)
                        * floatValue3;
            float floatValue6 =
                waterclient_chatAnimDisplacement
                    + (float) (chunkPos.z + index - 17 - instance.player.getZ() / 16.0)
                        * floatValue3;
            int x1 = (int) Math.floor(Math.max(x2, floatValue5));
            int x22 =
                (int)
                    Math.floor(
                        Math.min(x2 + floatValue2, floatValue5 + (index3 - index2) * floatValue3));
            int y1 = (int) Math.floor(Math.max(y2, floatValue6));
            int y22 = (int) Math.floor(Math.min(y2 + floatValue2, floatValue6 + floatValue3));
            if (x22 > x1 && y22 > y1) {
              drawContext.fill(x1, y1, x22, y22, color);
            }
          }
          index2 = index3;
        }
      }
      guiRenderer.getMatrices();
      try {
        guiRenderer.getMatrices(floatValue4, waterclient_chatAnimDisplacement);
        guiRenderer.getMatricesForDrawContext((float) Math.toRadians(instance.player.getYaw()));
        guiRenderer.image(elementCodec, -6.5F, -6.5F, 13.0F, 13.0F, -1);
      } finally {
        guiRenderer.getMatricesForBooleanValues();
      }
    }
  }
}
