package water.client.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map.Entry;
import java.util.TreeMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;

@Environment(EnvType.CLIENT)
public class AlternateScoreboardHud {
  public static MinecraftClient instance = MinecraftClient.getInstance();
  private static final String elementCodec = "scoreboardHUD";

  public static void scoreboard(Renderer2D renderer2D) {
    AlternateRadarHud.ensureInitialized();
    if (instance.player != null && instance.world != null) {
      Scoreboard scoreboard2 = instance.world.getScoreboard();
      ScoreboardObjective objectiveForSlot =
          scoreboard2.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
      if (objectiveForSlot == null) {
        for (ScoreboardDisplaySlot slot : ScoreboardDisplaySlot.values()) {
          ScoreboardObjective objectiveForSlot2 = scoreboard2.getObjectiveForSlot(slot);
          if (objectiveForSlot2 != null) {
            objectiveForSlot = objectiveForSlot2;
            break;
          }
        }
      }
      if (objectiveForSlot != null) {
        String string = objectiveForSlot.getDisplayName().getString();
        float amount =
            renderer2D.computeFontObject(FontRegistry.tertiaryFontObject, string, 22.0F).amount;
        TreeMap treeMap = new TreeMap(Collections.reverseOrder());
        for (ScoreboardEntry scoreboardEntry : scoreboard2.getScoreboardEntries(objectiveForSlot)) {
          if (!scoreboardEntry.hidden()) {
            int intValue = scoreboardEntry.value();
            String string2 = scoreboardEntry.name().getString();
            ((java.util.List) treeMap.computeIfAbsent(intValue, value2 -> new ArrayList<>()))
                .add(string2);
          }
        }
        if (!treeMap.isEmpty()) {
          float floatValue = amount;
          for (Entry entry :
              (java.lang.Iterable<Entry>) (java.lang.Iterable<?>) treeMap.entrySet()) {
            for (String text :
                (java.lang.Iterable<String>) (java.lang.Iterable<?>) ((List) entry.getValue())) {
              String text2 = text + " " + entry.getKey();
              float amount2 =
                  renderer2D.computeFontObject(FontRegistry.fontObject, text2, 20.0F).amount;
              if (amount2 > floatValue) {
                floatValue = amount2;
              }
            }
          }
          float floatValue2 = floatValue + 16.0F;
          int intValue2 = 0;
          for (Entry entry2 :
              (java.lang.Iterable<Entry>) (java.lang.Iterable<?>) treeMap.entrySet()) {
            intValue2 += ((List) entry2.getValue()).size();
          }
          float floatValue3 = 24.0F + intValue2 * 15.0F + 8.0F;
          float floatValue4 = instance.getWindow().getScaledWidth() - floatValue2 - 10.0F;
          AlternateDragManager.DragState dragState =
              AlternateDragManager.getINSTANCE()
                  .beginDrag(elementCodec, floatValue4, 30.0F, floatValue2, floatValue3);
          float amount3 = dragState.getAmount();
          float primaryAmount = dragState.getPrimaryAmount();
          water.client.internal.alternate.HudModule.applyRenderer2D(
              renderer2D, amount3, primaryAmount, floatValue2, floatValue3, 10.0F, 1.0F);
          float floatValue5 = amount3 + (floatValue2 - amount) / 2.0F;
          renderer2D.applyRenderer2D(
              FontRegistry.tertiaryFontObject,
              floatValue5,
              primaryAmount + 4.0F + 6.0F,
              22.0F,
              string,
              Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1));
          renderer2D.applyRenderer2D(
              amount3 + 4.0F,
              primaryAmount + 22.0F,
              floatValue2 - 8.0F,
              1.0F,
              AlternateColorUtils.getColor(Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1), 60));
          float floatValue6 = primaryAmount + 26.0F;
          for (Entry entry3 :
              (java.lang.Iterable<Entry>) (java.lang.Iterable<?>) treeMap.entrySet()) {
            for (String text3 :
                (java.lang.Iterable<String>) (java.lang.Iterable<?>) ((List) entry3.getValue())) {
              renderer2D.applyRenderer2D(
                  FontRegistry.fontObject,
                  amount3 + 4.0F + 2.0F,
                  floatValue6 + 3.0F,
                  20.0F,
                  text3,
                  Renderer2D.Drawing.getRGBAndAlternateTheme());
              String text4 = String.valueOf(entry3.getKey());
              float amount4 =
                  renderer2D.computeFontObject(FontRegistry.tertiaryFontObject, text4, 20.0F)
                      .amount;
              renderer2D.applyRenderer2D(
                  FontRegistry.tertiaryFontObject,
                  amount3 + floatValue2 - 4.0F - amount4 - 2.0F,
                  floatValue6 + 3.0F,
                  20.0F,
                  text4,
                  Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1));
              floatValue6 += 15.0F;
            }
          }
          AlternateDragManager.getINSTANCE().remove(dragState);
        }
      }
    }
  }
}
