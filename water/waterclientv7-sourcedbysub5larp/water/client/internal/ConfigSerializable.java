package water.client.internal;

import com.google.gson.JsonObject;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public interface ConfigSerializable {
  JsonObject save();

  void load(JsonObject jsonObject);
}
