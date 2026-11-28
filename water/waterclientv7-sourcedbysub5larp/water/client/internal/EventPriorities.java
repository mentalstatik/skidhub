package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class EventPriorities {
  public static final byte[] BYTES = new byte[] {0, 1, 2, 3, 4};
}
