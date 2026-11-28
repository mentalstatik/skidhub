package water.client.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class AlternateClientServices {
  private static final AtomicBoolean ATOMIC_BOOLEAN = new AtomicBoolean(false);

  private AlternateClientServices() {}

  public static void getINSTANCE() {
    if (ATOMIC_BOOLEAN.compareAndSet(false, true)) {
      AlternateCommandManager instance = AlternateCommandManager.getINSTANCE();
      instance.containsKey(AlternateConfigCommand.getINSTANCE());
    }
  }
}
