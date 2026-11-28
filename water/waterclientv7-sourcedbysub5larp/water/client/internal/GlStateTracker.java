package water.client.internal;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.system.MemoryStack;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class GlStateTracker {
  private GlStateTracker() {}

  public static GlStateTracker.Snapshot getInteger() {
    GlStateTracker.Snapshot snapshot = new GlStateTracker.Snapshot();
    GlRenderBackend.ensureInitialized();
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      IntBuffer params = memoryStack.mallocInt(4);
      IntBuffer params2 = memoryStack.mallocInt(1);
      snapshot.count = GL11.glGetInteger(36006);
      snapshot.framebuffer = GL11.glGetInteger(36006);
      snapshot.framebufferCount = GL11.glGetInteger(36010);
      GL11.glGetIntegerv(2978, params);
      snapshot.countArray[0] = params.get(0);
      snapshot.countArray[1] = params.get(1);
      snapshot.countArray[2] = params.get(2);
      snapshot.countArray[3] = params.get(3);
      snapshot.enabled = GL11.glIsEnabled(3089);
      GL11.glGetIntegerv(3088, params);
      snapshot.primaryCountArray[0] = params.get(0);
      snapshot.primaryCountArray[1] = params.get(1);
      snapshot.primaryCountArray[2] = params.get(2);
      snapshot.primaryCountArray[3] = params.get(3);
      snapshot.primaryEnabled = GL11.glIsEnabled(2929);
      snapshot.func = GL11.glGetInteger(2932);
      snapshot.secondaryEnabled = GL11.glIsEnabled(2884);
      snapshot.tertiaryEnabled = GL11.glIsEnabled(3042);
      snapshot.quaternaryEnabled = GL11.glIsEnabled(36281);
      GL11.glGetIntegerv(32969, params2);
      snapshot.get = params2.get(0);
      GL11.glGetIntegerv(32968, params2);
      snapshot.getCount = params2.get(0);
      GL11.glGetIntegerv(32971, params2);
      snapshot.primaryGet = params2.get(0);
      GL11.glGetIntegerv(32970, params2);
      snapshot.secondaryGet = params2.get(0);
      snapshot.program = GL11.glGetInteger(35725);
      snapshot.array = GL11.glGetInteger(34229);
      snapshot.buffer = GL11.glGetInteger(34964);
      snapshot.bufferCount = GL11.glGetInteger(34965);
      snapshot.texture = GL11.glGetInteger(34016);
      snapshot.textureCount = GL11.glGetInteger(32873);
      try {
        for (int index = 0; index < snapshot.secondaryCountArray.length; index++) {
          GL13.glActiveTexture(33984 + index);
          snapshot.secondaryCountArray[index] = GL11.glGetInteger(32873);
        }
      } finally {
        GL13.glActiveTexture(snapshot.texture);
      }
      snapshot.param = GL11.glGetInteger(3317);
      snapshot.src = GL11.glGetInteger(3074);
      snapshot.buf = GL11.glGetInteger(3073);
      ByteBuffer params3 = memoryStack.malloc(4);
      GL11.glGetBooleanv(3107, params3);
      snapshot.red = params3.get(0) != 0;
      snapshot.green = params3.get(1) != 0;
      snapshot.blue = params3.get(2) != 0;
      snapshot.alpha = params3.get(3) != 0;
      ByteBuffer params4 = memoryStack.malloc(1);
      GL11.glGetBooleanv(2930, params4);
      snapshot.flag = params4.get(0) != 0;
    }
    FeatureModule.ensureInitialized();
    return snapshot;
  }

  public static void bindBuffer(GlStateTracker.Snapshot snapshot) {
    GlRenderBackend.ensureInitialized();
    if (snapshot != null) {
      GL20.glUseProgram(snapshot.program);
      GL30.glBindVertexArray(snapshot.array);
      GL15.glBindBuffer(34962, snapshot.buffer);
      GL15.glBindBuffer(34963, snapshot.bufferCount);
      for (int index = 0; index < snapshot.secondaryCountArray.length; index++) {
        GL13.glActiveTexture(33984 + index);
        GL11.glBindTexture(3553, snapshot.secondaryCountArray[index]);
      }
      GL13.glActiveTexture(snapshot.texture);
      GL11.glBindTexture(3553, snapshot.textureCount);
      GL11.glPixelStorei(3317, snapshot.param);
      boolean enabled2 = snapshot.enabled;
      enable(3089, enabled2);
      boolean primaryEnabled2 = snapshot.primaryEnabled;
      enable(2929, primaryEnabled2);
      GL11.glDepthFunc(snapshot.func);
      boolean secondaryEnabled2 = snapshot.secondaryEnabled;
      enable(2884, secondaryEnabled2);
      boolean tertiaryEnabled2 = snapshot.tertiaryEnabled;
      enable(3042, tertiaryEnabled2);
      boolean quaternaryEnabled2 = snapshot.quaternaryEnabled;
      enable(36281, quaternaryEnabled2);
      GL14.glBlendFuncSeparate(
          snapshot.get, snapshot.getCount, snapshot.primaryGet, snapshot.secondaryGet);
      GL11.glColorMask(snapshot.red, snapshot.green, snapshot.blue, snapshot.alpha);
      GL11.glDepthMask(snapshot.flag);
      GL11.glViewport(
          snapshot.countArray[0],
          snapshot.countArray[1],
          snapshot.countArray[2],
          snapshot.countArray[3]);
      GL11.glScissor(
          snapshot.primaryCountArray[0],
          snapshot.primaryCountArray[1],
          snapshot.primaryCountArray[2],
          snapshot.primaryCountArray[3]);
      GL30.glBindFramebuffer(36009, snapshot.framebuffer);
      GL30.glBindFramebuffer(36008, snapshot.framebufferCount);
      GL11.glReadBuffer(snapshot.src);
      GL11.glDrawBuffer(snapshot.buf);
    }
  }

  private static void enable(int target, boolean flag2) {
    GlRenderBackend.ensureInitialized();
    if (flag2) {
      GL11.glEnable(target);
    } else {
      GL11.glDisable(target);
    }
  }

  @Environment(EnvType.CLIENT)
  public static final class Snapshot {
    public int count;
    public int framebuffer;
    public int framebufferCount;
    public final int[] countArray = new int[4];
    public boolean enabled;
    public final int[] primaryCountArray = new int[4];
    public boolean primaryEnabled;
    public int func;
    public boolean secondaryEnabled;
    public boolean tertiaryEnabled;
    public boolean quaternaryEnabled;
    public int get;
    public int getCount;
    public int primaryGet;
    public int secondaryGet;
    public boolean red;
    public boolean green;
    public boolean blue;
    public boolean alpha;
    public boolean flag;
    public int program;
    public int array;
    public int buffer;
    public int bufferCount;
    public int texture;
    public int textureCount;
    public final int[] secondaryCountArray;
    public int param;
    public int src;
    public int buf;

    public Snapshot() {
      this.secondaryCountArray = new int[16];
    }
  }
}
