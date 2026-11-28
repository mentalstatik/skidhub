package water.client.internal;

import net.minecraft.client.texture.TextureSetup;

final class GlowVertexLayout {
  public float intensity = 0.0F;
  public float intensityAmount = 0.0F;
  public float primaryIntensity = 1.0F;
  public float secondaryIntensity = 1.0F;
  public int count = 0;
  public TextureSetup textureSetup = TextureSetup.empty();

  public void resetIntensity() {
    this.intensity = 0.0F;
    this.intensityAmount = 0.0F;
    this.primaryIntensity = 1.0F;
    this.secondaryIntensity = 1.0F;
    this.textureSetup = TextureSetup.empty();
  }
}
