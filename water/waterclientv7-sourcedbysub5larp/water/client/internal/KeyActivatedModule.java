package water.client.internal;

import org.lwjgl.glfw.GLFW;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;

public abstract class KeyActivatedModule extends FeatureModule {
  private int count;
  public boolean enabled;

  public KeyActivatedModule(String elementCodec, FeatureCategory COMBAT) {
    super(elementCodec, COMBAT);
    this.count = 0;
    this.enabled = false;
  }

  public void onActivationKeyPressed() {
    this.toggle();
  }

  public int getCount() {
    return this.count;
  }

  public int computeCount() {
    FeatureCategory.ensureInitialized();
    int intValue;
    if (this.count == 0) {
      intValue = -1;
    } else {
      if (this.count <= -100) {
        intValue = KeyBind.computeCount(-100 - this.count).getKey();
      } else {
        intValue = this.count;
      }
    }
    return intValue;
  }

  public void updateCount(int intValue) {
    FeatureCategory.ensureInitialized();
    this.write(
        intValue == -1
            ? 0
            : (intValue == 1002
                ? -102
                : (intValue >= 0 && intValue <= 7 ? -100 - intValue : intValue)));
  }

  public boolean canCount(long window) {
    FeatureCategory.ensureInitialized();
    int count2 = this.getCount();
    if (count2 == 0) {
      return false;
    } else {
      return count2 <= -100 && count2 >= -107
          ? GLFW.glfwGetMouseButton(window, -100 - count2) == 1
          : count2 > 7 && count2 <= 348 && GLFW.glfwGetKey(window, count2) == 1;
    }
  }

  public void write(int count2) {
    this.count = count2;
    ModuleManager.INSTANCE.writeForFeatureModules();
  }

  public void setCount(int count2) {
    this.count = count2;
  }
}
