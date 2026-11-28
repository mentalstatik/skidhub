package water.client.internal;

import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;

public record EffectIconTexture(Identifier id, TextureSetup textureSetup) {
  public Identifier id() {
    return this.id;
  }

  public TextureSetup textureSetup() {
    return this.textureSetup;
  }
}
