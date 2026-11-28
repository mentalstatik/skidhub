package water.client.internal;

import net.minecraft.client.texture.TextureSetup;

public final class BlurVertexLayout {
  public float intensity;
  public float intensityAmount;
  public float primaryIntensity = 1.0F;
  public float secondaryIntensity = 1.0F;
  public TextureSetup textureSetup = TextureSetup.empty();

  public void resetIntensity() {
    this.intensity = 0.0F;
    this.intensityAmount = 0.0F;
    this.primaryIntensity = 1.0F;
    this.secondaryIntensity = 1.0F;
    this.textureSetup = TextureSetup.empty();
  }
}
