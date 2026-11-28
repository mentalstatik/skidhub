package water.client.internal;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.fabricmc.loader.api.FabricLoader;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

public final class MixinCompatibilityPlugin implements IMixinConfigPlugin {
  private static final Map<String, String> STRINGS_BY_STRING =
      Map.of(
          "water.client.mixin.WorldRendererMixin",
          "sodium",
          "water.client.mixin.ClientPlayerInteractionManagerTotemServerPredictionMixin",
          "krypton");
  private static final Map<String, String> STRINGS_BY_STRINGMap =
      Map.of(
          "water.client.mixin.ShaderHandRendererMixin",
          "iris",
          "water.client.mixin.IrisRenderingPipelineMixin",
          "iris");
  private static final Set<String> STRINGS = new HashSet<>();

  @Override
  public void onLoad(String text) {}

  @Override
  public String getRefMapperConfig() {
    return null;
  }

  @Override
  public boolean shouldApplyMixin(String text, String text2) {
    String elementCodec = STRINGS_BY_STRING.get(text2);
    if (elementCodec != null) {
      if (isModLoaded(elementCodec)) {
        if (STRINGS.add(text2)) {
          System.out.println(
              "[Water Client] Skipping mixin "
                  + text2
                  + " because '"
                  + elementCodec
                  + "' is installed");
        }
        return false;
      }
    }
    String elementCodec2 = STRINGS_BY_STRINGMap.get(text2);
    if (elementCodec2 != null) {
      if (!isModLoaded(elementCodec2)) {
        return false;
      }
    }
    return !text.startsWith("net.irisshaders.iris.")
        || MixinCompatibilityPlugin.class
                .getClassLoader()
                .getResource(text.replace('.', '/') + ".class")
            != null;
  }

  private static boolean isModLoaded(String elementCodec) {
    try {
      return FabricLoader.getInstance().isModLoaded(elementCodec);
    } catch (Throwable failure) {
      return false;
    }
  }

  @Override
  public void acceptTargets(Set<String> set, Set<String> set2) {}

  @Override
  public List<String> getMixins() {
    return null;
  }

  @Override
  public void preApply(String text, ClassNode classNode, String text2, IMixinInfo iMixinInfo) {}

  @Override
  public void postApply(String text, ClassNode classNode, String text2, IMixinInfo iMixinInfo) {}
}
