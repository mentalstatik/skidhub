package water.client.internal.alternate;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import water.client.internal.AlternateBooleanSetting;
import water.client.internal.AlternateModule;
import water.client.internal.AlternateModuleCategory;
import water.client.internal.ModuleInfo;

@ModuleInfo(
    name = "No Push",
    description = "Removes push from players, mobs and blocks",
    category = AlternateModuleCategory.Client,
    bind = -1)
@Environment(EnvType.CLIENT)
public class NoPushModule extends AlternateModule {
  public AlternateBooleanSetting playersSetting = new AlternateBooleanSetting("Players", true);
  public AlternateBooleanSetting mobsSetting = new AlternateBooleanSetting("Mobs", true);
  public AlternateBooleanSetting blocksSetting = new AlternateBooleanSetting("Blocks", true);

  public NoPushModule() {
    this.addAll(this.playersSetting, this.mobsSetting, this.blocksSetting);
  }
}
