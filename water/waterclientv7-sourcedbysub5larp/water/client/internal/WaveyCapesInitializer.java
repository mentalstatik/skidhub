package water.client.internal;

import net.fabricmc.api.ClientModInitializer;

public class WaveyCapesInitializer extends WaveyCapesClient implements ClientModInitializer {
  public static final WaveyCapesInitializer INSTANCE = new WaveyCapesInitializer();

  @Override
  public void init() {
    super.init();
  }

  @Override
  public void initSupportHooks() {
    super.initSupportHooks();
  }

  @Override
  public void onInitializeClient() {
    this.init();
  }
}
