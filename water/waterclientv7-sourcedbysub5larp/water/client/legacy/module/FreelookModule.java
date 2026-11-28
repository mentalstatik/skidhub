package water.client.legacy.module;

import net.minecraft.client.option.Perspective;
import water.client.internal.BindSetting;
import water.client.internal.FreelookState;
import water.client.internal.LegacySetting;
import water.client.internal.PlayerUpdateEvent;
import water.client.internal.SeparatorSetting;
import water.client.internal.Subscribe;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;

public class FreelookModule extends LegacyModule {
  private final SeparatorSetting freelookSetting = new SeparatorSetting("Свободный обзор");
  private final BindSetting lookKeySetting =
      new BindSetting("Клавиша обзора", "Зажмите, чтобы свободно осматриваться от третьего лица")
          .computeBindSetting(BindSetting.BindMode.HOLD);
  private boolean enabled;
  private Perspective perspective;

  public FreelookModule() {
    super(
        "Freelook",
        "Свободный обзор камерой от третьего лица при зажатии клавиши",
        LegacyCategory.UTILS);
    LegacySetting[] legacySettingArray = new LegacySetting[2];
    legacySettingArray[0] = this.freelookSetting;
    legacySettingArray[1] = this.lookKeySetting;
    this.setRunnable(legacySettingArray);
  }

  private void getPerspective() {
    this.perspective = this.instance.options.getPerspective();
    this.instance.options.setPerspective(Perspective.THIRD_PERSON_BACK);
    FreelookState.enabled = true;
    this.enabled = true;
  }

  private void setPerspective() {
    OptimizationModule.ensureInitialized();
    if (this.enabled) {
      this.enabled = false;
      FreelookState.enabled = false;
      if (this.perspective != null) {
        this.instance.options.setPerspective(this.perspective);
        Object value = null;
        this.perspective = (Perspective) value;
      }
    }
  }

  @Override
  protected void onDisable() {
    this.setPerspective();
  }

  @Subscribe
  public void onTick(PlayerUpdateEvent playerUpdateEvent) {
    OptimizationModule.ensureInitialized();
    if (playerUpdateEvent.matchesStateForPlayerUpdateEvent()) {
      if (this.instance.player != null
          && this.instance.world != null
          && this.instance.currentScreen == null) {
        FreelookState.amount = 360.0F;
        boolean flag =
            this.lookKeySetting.isBound()
                && this.lookKeySetting
                    .getValue()
                    .canBindDevice(this.instance.getWindow().getHandle());
        if (flag && !this.enabled) {
          this.getPerspective();
        } else if (!flag && this.enabled) {
          this.setPerspective();
        }
      } else {
        this.setPerspective();
      }
    }
  }
}
