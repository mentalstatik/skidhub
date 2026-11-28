package water.client.mixin;

import dev.wateroffline.OfflineReflection;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;
import water.client.module.features.FakeRolesModule;
import water.client.module.features.NameProtectModule;

@org.spongepowered.asm.mixin.Mixin(ChatHud.class)
public class ChatHudAfterAddMessageMixin {
  @Shadow private List<?> messages;

  @Inject(
      method = {"addMessage*", "addMessage*", "addMessage*"},
      at = @At("RETURN"))
  private void afterAddMessage(CallbackInfo callbackInfo) {
    FeatureModule string = ModuleManager.INSTANCE.computeString("RTP Home Reset");
    if (string != null && string.isEnabled()) {
      if (this.messages != null && !this.messages.isEmpty()) {
        this.messages.removeIf(
            value2 -> {
              if (value2 == null) {
                return false;
              }
              try {
                for (Method method2 : value2.getClass().getDeclaredMethods()) {
                  if (method2.getParameterCount() == 0) {
                    method2.setAccessible(true);
                    if (OfflineReflection.invoke(method2, value2, new Object[0])
                        instanceof Text text) {
                      String text2 = text.getString().toLowerCase();
                      return text2.contains("home deleted")
                          || text2.contains("home set")
                          || text2.contains("teleported to a random location")
                          || text2.contains("teleported to your home");
                    }
                  }
                }
              } catch (Throwable failure) {
              }
              return false;
            });
      }
    }
  }

  @ModifyVariable(method = "addMessage", at = @At("HEAD"), ordinal = 0, argsOnly = true)
  private Text modifyChatMessage(Text text) {
    if (text != null
        && NameProtectModule.instance != null
        && NameProtectModule.instance.isEnabled()
        && MinecraftClient.getInstance().getSession() != null) {
      String username = MinecraftClient.getInstance().getSession().getUsername();
      if (username != null) {
        String string = text.getString();
        if (string.contains(username)) {
          text = Text.literal(string.replace(username, NameProtectModule.instance.getFakeName()));
        }
      }
    }
    return FakeRolesModule.getAppend(text);
  }

  @Unique
  private static Throwable computeThrowable(Throwable throwable) {
    return throwable;
  }

  @Unique
  private static Throwable computeThrowableWithThrowable(Throwable throwable) {
    return throwable;
  }
}
