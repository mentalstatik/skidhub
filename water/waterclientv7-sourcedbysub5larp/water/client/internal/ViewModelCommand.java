package water.client.internal;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.util.Formatting;
import water.client.legacy.module.ViewModelModule;

public final class ViewModelCommand extends Command {
  public ViewModelCommand() {
    super("vm", "ViewModel: управление расположением рук.", "viewmodel");
  }

  @Override
  public void execute(String text, String[] textArray) {
    if (textArray.length == 0) {
      this.append();
    } else if ("reset".equalsIgnoreCase(textArray[0])) {
      ViewModelModule instanceForINSTANCE = ViewModelModule.getINSTANCEForINSTANCE();
      if (instanceForINSTANCE == null) {
        this.applyChatUtils("Модуль ViewModel недоступен.", Formatting.RED);
      } else {
        instanceForINSTANCE.computeTimerForTimer();
        this.applyChatUtils("Расположение рук сброшено.", Formatting.GREEN);
      }
    } else {
      this.append();
    }
  }

  @Override
  public List<String> getLongDesc() {
    return Arrays.asList("Управление ViewModel.", "> vm reset — сбросить положение и размер рук");
  }

  @Override
  public Stream<String> tabComplete(String text, String[] textArray) {
    return textArray.length == 1
        ? Stream.of("reset").filter(text2 -> text2.startsWith(textArray[0].toLowerCase()))
        : Stream.empty();
  }
}
