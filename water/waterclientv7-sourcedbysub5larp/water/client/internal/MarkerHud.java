package water.client.internal;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.entity.player.SkinTextures;

public final class MarkerHud {
  private MarkerHud() {}

  public static void draw(
      DrawContext context,
      GuiRenderer guiRenderer,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue) {
    HudMarkers.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.player != null && instance.world != null) {
      int intValue2 = Math.max(1, intValue);
      Stream<AbstractClientPlayerEntity> stream = instance.world.getPlayers().stream();
      stream =
          stream.filter(
              abstractClientPlayerEntity -> {
                HudMarkers.ensureInitialized();
                return abstractClientPlayerEntity != instance.player
                    && abstractClientPlayerEntity.isAlive()
                    && !abstractClientPlayerEntity.isSpectator();
              });
      List list =
          stream
              .filter(
                  abstractClientPlayerEntity2 -> {
                    HudMarkers.ensureInitialized();
                    return Math.hypot(
                            abstractClientPlayerEntity2.getX() - instance.player.getX(),
                            abstractClientPlayerEntity2.getZ() - instance.player.getZ())
                        <= intValue2;
                  })
              .sorted(
                  Comparator.comparingDouble(
                      abstractClientPlayerEntity3 ->
                          -abstractClientPlayerEntity3.squaredDistanceTo(instance.player)))
              .toList();
      float floatValue5 = Math.min(floatValue3, floatValue4) / 2.0F - 2.0F;
      float floatValue6 = floatValue + floatValue3 / 2.0F;
      float waterclient_chatAnimDisplacement = floatValue2 + floatValue4 / 2.0F;
      float floatValue7 = floatValue5 - 18.0F;
      water.client.module.features.HudModule.clamp(
          context,
          guiRenderer,
          floatValue6 - floatValue5,
          waterclient_chatAnimDisplacement - floatValue5,
          floatValue5 * 2.0F,
          floatValue5 * 2.0F,
          floatValue5);
      guiRenderer.applyGuiRenderer(
          floatValue6, waterclient_chatAnimDisplacement, floatValue5 - 1.0F, -1342177280);
      guiRenderer.applyGuiRenderer(
          floatValue6, waterclient_chatAnimDisplacement, floatValue5 - 1.0F, 2.0F, -2142220208);
      guiRenderer.applyGuiRenderer(
          floatValue6, waterclient_chatAnimDisplacement, floatValue5 - 3.0F, 0.6F, 947550842);
      guiRenderer.applyGuiRenderer(
          floatValue6, waterclient_chatAnimDisplacement, floatValue7 * 0.57F, 808267053);
      guiRenderer.applyGuiRenderer(
          floatValue6, waterclient_chatAnimDisplacement, floatValue7 * 0.57F, 0.65F, 716222640);
      guiRenderer.line(
          floatValue6 - floatValue5 + 9.0F,
          waterclient_chatAnimDisplacement,
          floatValue6 - 5.0F,
          waterclient_chatAnimDisplacement,
          0.6F,
          899258777);
      guiRenderer.line(
          floatValue6 + 5.0F,
          waterclient_chatAnimDisplacement,
          floatValue6 + floatValue5 - 9.0F,
          waterclient_chatAnimDisplacement,
          0.6F,
          899258777);
      guiRenderer.line(
          floatValue6,
          waterclient_chatAnimDisplacement - floatValue5 + 9.0F,
          floatValue6,
          waterclient_chatAnimDisplacement - 5.0F,
          0.6F,
          899258777);
      guiRenderer.line(
          floatValue6,
          waterclient_chatAnimDisplacement + 5.0F,
          floatValue6,
          waterclient_chatAnimDisplacement + floatValue5 - 9.0F,
          0.6F,
          899258777);
      guiRenderer.applyGuiRenderer(
          floatValue6, waterclient_chatAnimDisplacement - floatValue5 + 3.0F, 1.5F, -942879540);
      float yaw = instance.player.getYaw();
      String[] textArray = new String[] {"N", "E", "S", "W"};
      double[][] doubleValuesArray =
          new double[][] {{0.0, -1.0}, {1.0, 0.0}, {0.0, 1.0}, {-1.0, 0.0}};
      for (int index = 0; index < textArray.length; index++) {
        double[] distanceArray =
            MarkerProjection.computeDistanceArray(
                doubleValuesArray[index][0],
                doubleValuesArray[index][1],
                yaw,
                floatValue5 - 9.0F,
                1.0);
        String c = textArray[index];
        float floatValue8 = floatValue6 + (float) distanceArray[0];
        float floatValue9 = waterclient_chatAnimDisplacement + (float) distanceArray[1];
        guiRenderer.text(
            c,
            floatValue8 - guiRenderer.matchesState(c, 7.5F) / 2.0F,
            floatValue9,
            7.5F,
            index == 0 ? -855310 : -1078281542);
      }
      int[][] intValuesArray = new int[list.size()][2];
      for (int index2 = 0; index2 < list.size(); index2++) {
        AbstractClientPlayerEntity abstractClientPlayerEntity4 =
            (AbstractClientPlayerEntity) list.get(index2);
        double[] distanceArray2 =
            MarkerProjection.computeDistanceArray(
                abstractClientPlayerEntity4.getX() - instance.player.getX(),
                abstractClientPlayerEntity4.getZ() - instance.player.getZ(),
                yaw,
                (floatValue7 - 10.0F),
                intValue2);
        int intValue3 = Math.round(floatValue6 + (float) distanceArray2[0]);
        int intValue4 = Math.round(waterclient_chatAnimDisplacement + (float) distanceArray2[1]);
        intValuesArray[index2][0] = intValue3;
        intValuesArray[index2][1] = intValue4;
        guiRenderer.applyGuiRenderer(intValue3 - 8, intValue4 - 8, 16.0F, 16.0F, 3.0F, -536344568);
        guiRenderer.rectOutline(
            intValue3 - 8, intValue4 - 8, 16.0F, 16.0F, 3.0F, 0.8F, -1194537780);
      }
      Render2D.flush();
      for (int index3 = 0; index3 < list.size(); index3++) {
        AbstractClientPlayerEntity abstractClientPlayerEntity5 =
            (AbstractClientPlayerEntity) list.get(index3);
        PlayerListEntry playerListEntry =
            instance.getNetworkHandler() == null
                ? null
                : instance
                    .getNetworkHandler()
                    .getPlayerListEntry(abstractClientPlayerEntity5.getUuid());
        SkinTextures textures =
            playerListEntry == null
                ? DefaultSkinHelper.getSkinTextures(abstractClientPlayerEntity5.getUuid())
                : playerListEntry.getSkinTextures();
        PlayerSkinDrawer.draw(
            context, textures, intValuesArray[index3][0] - 6, intValuesArray[index3][1] - 6, 12);
      }
      Render2D.getBatchedBlurRenderer(context);
      for (int index4 = 0; index4 < list.size(); index4++) {
        double doubleValue =
            ((AbstractClientPlayerEntity) list.get(index4)).getY() - instance.player.getY();
        if (Math.abs(doubleValue) > 4.0) {
          guiRenderer.text(
              doubleValue > 0.0 ? "+" : "-",
              intValuesArray[index4][0] + 8,
              intValuesArray[index4][1] - 7,
              7.0F,
              -1973791);
        }
      }
      guiRenderer.applyGuiRenderer(floatValue6, waterclient_chatAnimDisplacement, 5.0F, 408245589);
      guiRenderer.applyGuiRenderer(floatValue6, waterclient_chatAnimDisplacement, 2.7F, 1438366651);
      guiRenderer.applyGuiRenderer(floatValue6, waterclient_chatAnimDisplacement, 1.5F, -1644826);
      guiRenderer.line(
          floatValue6 - 1.8F,
          waterclient_chatAnimDisplacement + 3.5F,
          floatValue6,
          waterclient_chatAnimDisplacement + 2.0F,
          1.0F,
          -1597190964);
      guiRenderer.line(
          floatValue6,
          waterclient_chatAnimDisplacement + 2.0F,
          floatValue6 + 1.8F,
          waterclient_chatAnimDisplacement + 3.5F,
          1.0F,
          -1597190964);
    }
  }
}
