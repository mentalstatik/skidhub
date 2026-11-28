package water.client.internal;

public abstract class WaveyCapesClient extends WaveyCapes {
  public static WaveyCapesClient INSTANCE;
  private final CapeRenderQueue capeRenderQueue = new CapeRenderQueue();
  private final SmoothCapeRenderer smoothCapeRenderer = new SmoothCapeRenderer();

  @Override
  public void init() {
    INSTANCE = this;
    super.init();
    this.initSupportHooks();
  }

  public CapeRenderQueue getCapeRenderQueue() {
    return this.capeRenderQueue;
  }

  @Override
  public void initSupportHooks() {}

  public SmoothCapeRenderer getSmoothCapeRenderer() {
    return this.smoothCapeRenderer;
  }

  public static WaveyCapesClient getINSTANCE() {
    return INSTANCE;
  }

  @Override
  public CapeVector applyModAnimations(CapePlayerState capePlayerState, CapeVector capeVector) {
    for (CapeRenderExtension capeRenderExtension : CapeExtensionRegistry.capeRenderExtensions) {
      ((CapePlayerDelegate) capePlayerState).getPlayerLikeEntity();
      capeVector = capeRenderExtension.getCapeVector();
    }
    return capeVector;
  }

  public static void ensureInitialized() {}
}
