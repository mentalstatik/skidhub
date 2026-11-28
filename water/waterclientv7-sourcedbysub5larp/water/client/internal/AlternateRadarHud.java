package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.SkinTextures;

@Environment(EnvType.CLIENT)
public final class AlternateRadarHud {
  private static final MinecraftClient instance = MinecraftClient.getInstance();
  private static final List<AlternateRadarHud.RadarPlayer> RADAR_PLAYERS = new ArrayList<>();
  private static final String elementCodec = "radarHUD";

  private AlternateRadarHud() {}

  public static void getX(Renderer2D renderer2D, DrawContext drawContext) {
    if (instance.player != null && instance.world != null) {
      AlternateDragManager.DragState dragState =
          AlternateDragManager.getINSTANCE().beginDrag(elementCodec, 20.0F, 120.0F, 150.0F, 150.0F);
      float amount = dragState.getAmount();
      float primaryAmount = dragState.getPrimaryAmount();
      float floatValue = amount + 75.0F;
      float floatValue2 = primaryAmount + 75.0F;
      int rgbForLEGACY_ANIMATION = Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1);
      int rgbAndAlternateTheme = Renderer2D.Drawing.getRGBAndAlternateTheme();
      renderer2D.applyRenderer2D(floatValue, floatValue2, 75.0F, -653652460);
      int countWithCountCount =
          Renderer2D.Drawing.computeCountWithCountCount(rgbForLEGACY_ANIMATION, 25);
      renderer2D.applyRenderer2D(floatValue, floatValue2, 74.0F, countWithCountCount);
      renderer2D.applyRenderer2D(floatValue, floatValue2, 73.0F, -653652460);
      renderer2D.applyRenderer2D(floatValue, floatValue2, 42.0F, 285212671);
      int countWithCountCount2 =
          Renderer2D.Drawing.computeCountWithCountCount(rgbAndAlternateTheme, 28);
      renderer2D.applyRenderer2D(
          floatValue - 75.0F + 13.0F, floatValue2 - 0.5F, 124.0F, 1.0F, countWithCountCount2);
      renderer2D.applyRenderer2D(
          floatValue - 0.5F, floatValue2 - 75.0F + 13.0F, 1.0F, 124.0F, countWithCountCount2);
      float yaw = instance.player.getYaw();
      String[] textArray = new String[] {"N", "E", "S", "W"};
      float[] floatValues = new float[] {180.0F, 270.0F, 0.0F, 90.0F};
      for (int index = 0; index < textArray.length; index++) {
        float floatValue3 = (float) Math.toRadians(floatValues[index] - yaw - 90.0F);
        float floatValue4 = floatValue + 62.0F * (float) Math.cos(floatValue3);
        float floatValue5 = floatValue2 + 62.0F * (float) Math.sin(floatValue3) + 4.0F;
        String text = textArray[index];
        computeFontObject(renderer2D, text, floatValue4, floatValue5, rgbAndAlternateTheme);
      }
      float floatValue6 = (float) Math.toRadians(-yaw);
      float floatValue7 = (float) Math.cos(floatValue6);
      float floatValue8 = (float) Math.sin(floatValue6);
      for (Entity entity : instance.world.getEntities()) {
        if (entity != instance.player && entity instanceof PlayerEntity playerEntity) {
          double doubleValue = entity.getX() - instance.player.getX();
          double doubleValue2 = entity.getZ() - instance.player.getZ();
          if (!(doubleValue * doubleValue + doubleValue2 * doubleValue2 > 4096.0)) {
            float floatValue9 = (float) (doubleValue * floatValue7 - doubleValue2 * floatValue8);
            float floatValue10 =
                -((float) (doubleValue * floatValue8 + doubleValue2 * floatValue7));
            float floatValue11 = floatValue + floatValue9 * 0.96875F;
            float floatValue12 = floatValue2 + floatValue10 * 0.96875F;
            renderer2D.applyRenderer2D(
                floatValue11 - 6.0F - 1.0F,
                floatValue12 - 6.0F - 1.0F,
                14.0F,
                14.0F,
                3.0F,
                -435680753);
            renderer2D.applyRenderer2D(
                floatValue11 - 6.0F - 1.0F,
                floatValue12 - 6.0F - 1.0F,
                14.0F,
                14.0F,
                3.0F,
                Renderer2D.Drawing.computeCountWithCountCount(rgbForLEGACY_ANIMATION, 210),
                0.8F);
            if (drawContext != null) {
              SkinTextures skin2 = null;
              if (instance.getNetworkHandler() != null) {
                PlayerListEntry playerListEntry =
                    instance.getNetworkHandler().getPlayerListEntry(playerEntity.getUuid());
                if (playerListEntry != null) {
                  skin2 = playerListEntry.getSkinTextures();
                }
              }
              if (skin2 == null) {
                skin2 = DefaultSkinHelper.getSkinTextures(playerEntity.getUuid());
              }
              float quaternaryAmount = dragState.getQuaternaryAmount();
              float floatValue13 = 10.0F * quaternaryAmount;
              float floatValue14 = (float) Math.max(1.0, instance.getWindow().getScaleFactor());
              int x2 =
                  Math.round(
                      ((amount + (floatValue11 - amount) * quaternaryAmount) - floatValue13 * 0.5F)
                          / floatValue14);
              int y2 =
                  Math.round(
                      ((primaryAmount + (floatValue12 - primaryAmount) * quaternaryAmount)
                              - floatValue13 * 0.5F)
                          / floatValue14);
              int size2 = Math.max(2, Math.round(floatValue13 / floatValue14));
              RADAR_PLAYERS.add(new AlternateRadarHud.RadarPlayer(skin2, x2, y2, size2));
            }
          }
        }
      }
      int countWithCountCount3 =
          Renderer2D.Drawing.computeCountWithCountCount(rgbForLEGACY_ANIMATION, 70);
      renderer2D.applyRenderer2D(floatValue, floatValue2, 4.0F, countWithCountCount3);
      renderer2D.applyRenderer2D(floatValue, floatValue2, 2.15F, rgbForLEGACY_ANIMATION);
      AlternateDragManager.getINSTANCE().remove(dragState);
    }
  }

  private static void computeFontObject(
      Renderer2D renderer2D, String text, float floatValue, float floatValue2, int intValue) {
    float amount =
        renderer2D.computeFontObject(FontRegistry.tertiaryFontObject, text, 20.0F).amount;
    renderer2D.applyRenderer2D(
        FontRegistry.tertiaryFontObject,
        floatValue - amount * 0.5F,
        floatValue2,
        20.0F,
        text,
        Renderer2D.Drawing.computeCountWithCountCount(intValue, text.equals("N") ? 225 : 115));
  }

  public static void draw(DrawContext context) {
    if (context != null && !RADAR_PLAYERS.isEmpty()) {
      for (AlternateRadarHud.RadarPlayer radarPlayer : RADAR_PLAYERS) {
        PlayerSkinDrawer.draw(
            context, radarPlayer.skin(), radarPlayer.x(), radarPlayer.y(), radarPlayer.size());
      }
      RADAR_PLAYERS.clear();
    }
  }

  public static void ensureInitialized() {}

  private record RadarPlayer(SkinTextures skin, int x, int y, int size) {
    public SkinTextures skin() {
      return this.skin;
    }

    public int x() {
      return this.x;
    }

    public int y() {
      return this.y;
    }

    public int size() {
      return this.size;
    }
  }
}
