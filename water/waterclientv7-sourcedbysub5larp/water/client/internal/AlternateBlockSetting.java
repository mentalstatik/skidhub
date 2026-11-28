package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class AlternateBlockSetting extends AlternateSetting {
  private final FeatureModule featureModule;
  private final BlockSelectionSetting blockSelectionSetting;

  public AlternateBlockSetting(
      FeatureModule featureModule2, BlockSelectionSetting blockSelectionSetting2) {
    this.featureModule = featureModule2;
    this.blockSelectionSetting = blockSelectionSetting2;
    this.name = blockSelectionSetting2.getName();
  }

  public String getBlockSelection() {
    return this.blockSelectionSetting.getString();
  }

  public int getBlockSelectionForBlockSelectionSetting() {
    return this.blockSelectionSetting.getCount();
  }

  public void setScreen() {
    MinecraftClient instance = MinecraftClient.getInstance();
    Screen currentScreen = instance.currentScreen;
    instance.setScreen(
        new BlockSelectionScreen(currentScreen, this.featureModule, this.blockSelectionSetting));
  }
}
