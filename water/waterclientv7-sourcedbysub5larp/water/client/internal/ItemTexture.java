package water.client.internal;

import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;

public record ItemTexture(Identifier identifier, TextureSetup textureSetup) {
  public Identifier id() {
    return this.identifier;
  }

  public Identifier identifier() {
    return this.identifier;
  }

  public TextureSetup textureSetup() {
    return this.textureSetup;
  }
}
