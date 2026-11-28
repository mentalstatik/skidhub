package water.client.internal;

import java.util.Arrays;
import java.util.List;
import net.minecraft.util.Formatting;
import water.client.legacy.LegacyModuleManager;
import water.client.legacy.module.PartyModule;

public final class PartyChatCommand extends Command {
  public PartyChatCommand() {
    super("pc", "Party-чат: написать сообщение участникам Party.", "pchat");
  }

  @Override
  public void execute(String text, String[] textArray) {
    if (textArray.length == 0) {
      this.applyChatUtils("Использование: pc <сообщение>", Formatting.RED);
    } else {
      String text2 = String.join(" ", Arrays.copyOfRange(textArray, 0, textArray.length)).trim();
      if (text2.isEmpty()) {
        this.applyChatUtils("Введите сообщение.", Formatting.RED);
      } else {
        if (this.isEnabled()) {
          PartyManager.INSTANCE.sendChat(text2);
        }
      }
    }
  }

  @Override
  public List<String> getLongDesc() {
    return Arrays.asList(
        "Party-чат — сообщение видят только участники вашей Party.",
        "> pc <сообщение>",
        "Аналог: party chat <сообщение>");
  }

  private boolean isEnabled() {
    if (PartyManager.INSTANCE.isEnabled()) {
      return true;
    }
    PartyModule instance = LegacyModuleManager.getINSTANCE().isInstance(PartyModule.class);
    if (instance != null && !instance.isEnabled()) {
      instance.getINSTANCEAndAllowEnable();
      this.applyChatUtils(
          "Модуль Party включён — подключаюсь к серверу. Повторите команду через пару секунд.",
          Formatting.YELLOW);
    } else {
      this.applyChatUtils("Нет связи с Party-сервером. Попробуйте позже.", Formatting.RED);
    }
    return false;
  }
}
