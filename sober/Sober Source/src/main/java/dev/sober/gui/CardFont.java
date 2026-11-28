package dev.sober.gui;

import net.minecraft.text.Style;
import net.minecraft.text.StyleSpriteSource.Font;
import net.minecraft.util.Identifier;

public record CardFont(Style style, float ascent, float capTop) {
   public static final CardFont TEXT = new CardFont(Style.EMPTY.withFont(new Font(Identifier.of("sober", "geist_text"))), 0.8F, 0.2F);
   public static final CardFont LABEL = new CardFont(Style.EMPTY.withFont(new Font(Identifier.of("sober", "geist_label"))), 0.8F, 0.2F);
}
