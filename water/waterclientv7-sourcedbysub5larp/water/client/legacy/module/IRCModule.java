package water.client.legacy.module;

import dev.wateroffline.OfflineSupport;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import water.client.internal.IrcManager;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public final class IRCModule extends LegacyModule {
  public IRCModule() {
    super(
        "IRC",
        "Общий чат клиента через локальный мост. Используйте .irc для общения.",
        LegacyCategory.UTILS);
  }

  public static IRCModule isInstance() {
    return LegacyModuleManager.getINSTANCE().isInstance(IRCModule.class);
  }

  private void applyPredefinedGradient(String string) {
    OptimizationModule.ensureInitialized();
    if (this.instance.player != null) {
      this.instance.player.sendMessage(
          IrcManager.applyPredefinedGradient()
              .append(Text.literal(string).formatted(Formatting.GRAY)),
          false);
    }
  }

  @Override
  protected void onDisable() {
    IrcManager.INSTANCE.resetScheduledExecutorService();
    this.applyPredefinedGradient("отключено");
  }

  @Override
  protected void onEnable() {
    OfflineSupport.notifyUnavailable(this.getString());
  }

  @Override
  public boolean defaultEnabled() {
    return false;
  }
}
