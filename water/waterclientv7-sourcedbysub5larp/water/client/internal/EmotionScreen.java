package water.client.internal;

import java.util.List;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import water.client.legacy.module.EmotionsModule;

public final class EmotionScreen extends ClientPopupScreen {
  private final EmotionsModule emotionsModule;
  private final EmotionWheel emotionWheel;
  private static final String c = "Emotions";

  public EmotionScreen(EmotionsModule emotionsModule2, List<Emotion> list) {
    super(Text.literal(c));
    this.emotionsModule = emotionsModule2;
    this.emotionWheel = new EmotionWheel(list);
  }

  @Override
  protected void renderScreen(
      DrawContext drawContext, int intValue, int intValue2, float floatValue) {
    if (this.emotionWheel != null) {
      this.emotionWheel.getWindow(drawContext, true);
    }
    if (this.emotionsModule != null) {
      if (!this.emotionsModule.isBound()) {
        if (this.emotionWheel != null) {
          this.emotionWheel.getINSTANCE();
        }
        this.close();
      }
    }
  }

  @Override
  public boolean mouseClicked(Click click, boolean doubled) {
    if (click != null && click.button() == 0) {
      if (this.emotionWheel != null) {
        this.emotionWheel.getINSTANCE();
        this.close();
        return true;
      }
    }
    return super.mouseClicked(click, doubled);
  }

  @Override
  public boolean shouldPause() {
    return false;
  }
}
