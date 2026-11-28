package water.client.internal;

import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;

record ImageTexture(
    Identifier id, TextureSetup linearSetup, TextureSetup nearestSetup, int width, int height) {
  TextureSetup setup(boolean setup2) {
    TextureSetup textureSetup;
    if (setup2) {
      textureSetup = this.nearestSetup;
    } else {
      textureSetup = this.linearSetup;
    }
    return textureSetup;
  }

  float drawHeight(float floatValue) {
    ImageRenderer.ensureInitialized();
    if (this.width > 0) {
      if (this.height > 0) {
        if (this.height < this.width) {
          float height2 = this.height;
          return floatValue * (height2 / this.width);
        }
      }
    }
    return floatValue;
  }

  float drawWidth(float floatValue) {
    ImageRenderer.ensureInitialized();
    if (this.width > 0) {
      if (this.height > 0) {
        if (this.width < this.height) {
          float width2 = this.width;
          return floatValue * (width2 / this.height);
        }
      }
    }
    return floatValue;
  }

  public Identifier id() {
    return this.id;
  }

  public TextureSetup linearSetup() {
    return this.linearSetup;
  }

  public TextureSetup nearestSetup() {
    return this.nearestSetup;
  }

  public int width() {
    return this.width;
  }

  public int height() {
    return this.height;
  }
}
