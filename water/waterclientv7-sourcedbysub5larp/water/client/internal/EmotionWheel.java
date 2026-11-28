package water.client.internal;

import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import water.client.legacy.module.EmotionsModule;

public class EmotionWheel {
  private final List<Emotion> emotions;
  private boolean enabled;
  private int commandSuggestionScroll;
  private float amount;
  private long updatedAtMillis;
  private static final String elementCodec = "Emotions";

  public EmotionWheel(List<Emotion> emotions2) {
    this.commandSuggestionScroll = -1;
    this.amount = 0.0F;
    this.updatedAtMillis = System.currentTimeMillis();
    this.emotions = emotions2;
  }

  public void resetEnabled() {
    this.enabled = true;
  }

  public void resetEnabledForEmotionWheel() {
    this.enabled = true;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public void getWindow(DrawContext drawContext, boolean flag) {
    if (drawContext != null) {
      if (this.emotions != null) {
        if (!this.emotions.isEmpty()) {
          MinecraftClient instance = MinecraftClient.getInstance();
          if (instance.getWindow() == null) {
            return;
          }
          int scaledWidth = instance.getWindow().getScaledWidth();
          int scaledHeight = instance.getWindow().getScaledHeight();
          float floatValue = scaledWidth * 0.5F;
          float floatValue2 = scaledHeight * 0.5F;
          long longValue = System.currentTimeMillis();
          long longValue2 = longValue - this.updatedAtMillis;
          this.amount = MathHelper.clamp((float) longValue2 / 150.0F, 0.0F, 1.0F);
          double doubleValue =
              instance.mouse.getX() * scaledWidth / instance.getWindow().getWidth();
          double doubleValue2 =
              instance.mouse.getY() * scaledHeight / instance.getWindow().getHeight();
          float floatValue3 = (float) (doubleValue - floatValue);
          float floatValue4 = (float) (doubleValue2 - floatValue2);
          float floatValue5 =
              (float) Math.sqrt(floatValue3 * floatValue3 + floatValue4 * floatValue4);
          int size = this.emotions.size();
          float floatValue6 = (float) (6.283185307179586 / size);
          this.commandSuggestionScroll = -1;
          if (flag && floatValue5 > 25.0F && floatValue5 < 120.0F) {
            float floatValue7 = (float) Math.atan2(floatValue4, floatValue3);
            if (floatValue7 < 0.0F) {
              floatValue7 += 6.2831855F;
            }
            this.commandSuggestionScroll = ((int) (floatValue7 / floatValue6) % size);
          }
          int count = GlStateSnapshot.computeCount(20, 20, 25, (int) (200.0F * this.amount));
          int count2 = GlStateSnapshot.computeCount(255, 255, 255, (int) (40.0F * this.amount));
          Render2D.applyRender2DWithAmountAmountAmount(
              floatValue - 24.0F, floatValue2 - 24.0F, 48.0F, 48.0F, 24.0F, count);
          Render2D.applyRender2D(
              floatValue - 24.0F, floatValue2 - 24.0F, 48.0F, 48.0F, 24.0F, 1.0F, count2);
          String elementCodec2 = elementCodec;
          float floatValue8 = FontFamily.MONTSERRAT_SEMIBOLD.width(elementCodec2, 6.0F);
          FontFamily.MONTSERRAT_SEMIBOLD.draw(
              elementCodec2,
              (floatValue - floatValue8 * 0.5F),
              (floatValue2 - 3.0F),
              6.0F,
              GlStateSnapshot.computeCount(220, 220, 220, (int) (255.0F * this.amount)));
          for (int index = 0; index < size; index++) {
            Emotion emotion = this.emotions.get(index);
            float floatValue9 = index * floatValue6 + floatValue6 * 0.5F;
            float floatValue10 = floatValue + (float) Math.cos(floatValue9) * 75.0F;
            float floatValue11 = floatValue2 + (float) Math.sin(floatValue9) * 75.0F;
            boolean flag2 = index == this.commandSuggestionScroll;
            int intValue;
            if (flag2) {
              intValue = GlStateSnapshot.computeCount(127, 242, 255, (int) (180.0F * this.amount));
            } else {
              intValue = GlStateSnapshot.computeCount(30, 30, 38, (int) (180.0F * this.amount));
            }
            int intValue2 = intValue;
            int intValue3;
            if (flag2) {
              intValue3 = GlStateSnapshot.computeCount(255, 255, 255, (int) (230.0F * this.amount));
            } else {
              intValue3 = GlStateSnapshot.computeCount(255, 255, 255, (int) (30.0F * this.amount));
            }
            int intValue4 = intValue3;
            int intValue5;
            if (flag2) {
              intValue5 = GlStateSnapshot.computeCount(10, 15, 25, (int) (255.0F * this.amount));
            } else {
              intValue5 = GlStateSnapshot.computeCount(230, 230, 230, (int) (255.0F * this.amount));
            }
            Render2D.applyRender2DWithAmountAmountAmount(
                floatValue10 - 32.0F, floatValue11 - 11.0F, 64.0F, 22.0F, 6.0F, intValue2);
            Render2D.applyRender2D(
                floatValue10 - 32.0F, floatValue11 - 11.0F, 64.0F, 22.0F, 6.0F, 1.0F, intValue4);
            String elementCodec3 = emotion.displayName();
            float floatValue12 = FontFamily.MONTSERRAT_MEDIUM.width(elementCodec3, 5.5F);
            FontFamily.MONTSERRAT_MEDIUM.draw(
                elementCodec3,
                floatValue10 - floatValue12 * 0.5F,
                floatValue11 - 3.0F,
                5.5F,
                intValue5);
          }
          return;
        }
      }
    }
  }

  public void getINSTANCE() {
    if (this.commandSuggestionScroll >= 0) {
      if (this.commandSuggestionScroll < this.emotions.size()) {
        EmotionsModule instanceForINSTANCE = EmotionsModule.getINSTANCEForINSTANCE();
        if (instanceForINSTANCE != null) {
          instanceForINSTANCE.getFloat(this.emotions.get(this.commandSuggestionScroll));
        }
      }
    }
  }

  public List<Emotion> getEmotions() {
    return this.emotions;
  }
}
