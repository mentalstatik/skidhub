package water.client.internal;

import java.util.Collections;
import java.util.List;
import net.minecraft.client.texture.TextureSetup;

public record TextLayout(List<TextLayout.Page> pages, float width, float height) {
  public static final TextLayout INSTANCE = new TextLayout(Collections.emptyList(), 0.0F, 0.0F);

  public boolean empty() {
    FontRenderer.ensureInitialized();
    if (this.pages != null) {
      if (!this.pages.isEmpty()) {
        return false;
      }
    }
    return true;
  }

  public List<TextLayout.Page> pages() {
    return this.pages;
  }

  public float width() {
    return this.width;
  }

  public float height() {
    return this.height;
  }

  public record Glyph(
      float x0, float y0, float x1, float y1, float u0, float v0, float u1, float v1) {
    public float x0() {
      return this.x0;
    }

    public float y0() {
      return this.y0;
    }

    public float x1() {
      return this.x1;
    }

    public float y1() {
      return this.y1;
    }

    public float u0() {
      return this.u0;
    }

    public float v0() {
      return this.v0;
    }

    public float u1() {
      return this.u1;
    }

    public float v1() {
      return this.v1;
    }
  }

  public record Page(TextureSetup textureSetup, List<TextLayout.Glyph> glyphs) {
    public TextureSetup textureSetup() {
      return this.textureSetup;
    }

    public List<TextLayout.Glyph> glyphs() {
      return this.glyphs;
    }
  }
}
