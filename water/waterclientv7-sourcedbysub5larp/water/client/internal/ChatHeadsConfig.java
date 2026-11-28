package water.client.internal;

import net.minecraft.client.font.GlyphMetrics;

public class ChatHeadsConfig implements GlyphMetrics {
  public GlyphMetrics glyphMetrics;

  public ChatHeadsConfig(GlyphMetrics glyphMetrics2) {
    this.glyphMetrics = glyphMetrics2;
  }

  @Override
  public float getAdvance() {
    return this.glyphMetrics.getAdvance()
        + (ChatHeads.tertiaryEnabled
            ? 1.0F + 2.0F * ChatHeads.chatHeadsOptions.threeDeeNess()
            : 0.0F);
  }
}
