package water.client.internal;

import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public interface AlternateCommand {
  String name();

  List<String> aliases();

  String usage();

  String description();

  void execute(AlternateCommandOutput alternateCommandOutput, String text) throws CommandException;
}
