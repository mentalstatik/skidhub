package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.AlternateCommandManager;
import water.client.internal.CommandSuggestions;
import water.client.internal.CompletionEntries;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(ChatScreen.class)
public class ChatScreenOnChatOpenMixin {
  @Unique private static final int COMMAND_SUGGESTION_MAX_VISIBLE = 6;
  @Shadow private TextFieldWidget chatField;
  @Unique private CompletionEntries.Suggestions commandSuggestions;
  @Unique private int commandSuggestionSelection;
  @Unique private int commandSuggestionScroll;
  @Unique private long lastScrollTime;

  @Inject(method = "init", at = @At("TAIL"))
  private void onChatOpen(CallbackInfo callbackInfo) {}

  @Inject(method = "removed", at = @At("HEAD"))
  private void onChatClose(CallbackInfo callbackInfo) {
    this.clearSuggestionState();
  }

  @Inject(method = "sendMessage", at = @At("HEAD"), cancellable = true)
  private void handleConfigCommands(String text, boolean flag, CallbackInfo callbackInfo) {
    if (AlternateCommandManager.getINSTANCE().canMessage(text)) {
      callbackInfo.cancel();
    }
  }

  @Inject(method = "onChatFieldUpdate", at = @At("HEAD"))
  private void onChatUpdateHead(String msdfFont, CallbackInfo callbackInfo) {
    if (this.chatField == null || !CommandSuggestions.matchesAliasPrefix(msdfFont)) {
      this.clearSuggestionState();
    }
  }

  @Inject(method = "onChatFieldUpdate", at = @At("TAIL"))
  private void onChatUpdateTail(String msdfFont, CallbackInfo callbackInfo) {
    if (this.chatField != null && CommandSuggestions.matchesAliasPrefix(msdfFont)) {
      CompletionEntries.Suggestions startsWith = CommandSuggestions.getStartsWith(msdfFont);
      if (startsWith != null && !startsWith.isEmpty()) {
        this.commandSuggestions = startsWith;
        this.commandSuggestionSelection = 0;
        this.commandSuggestionScroll = 0;
        this.updateSuggestionHint();
      } else {
        this.clearSuggestionState();
      }
    }
  }

  @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
  private void handleSuggestionKeys(
      KeyInput keyInput, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
    int intValue = keyInput.key();
    if (this.hasCommandSuggestions() && this.chatField != null) {
      if (intValue != 258) {
        if (intValue == 265) {
          if (this.moveSelection(-1)) {
            callbackInfoReturnable.setReturnValue(true);
          }
        } else if (intValue == 264 && this.moveSelection(1)) {
          callbackInfoReturnable.setReturnValue(true);
        }
      } else if (keyInput.hasShift()) {
        if (this.moveSelection(-1)) {
          callbackInfoReturnable.setReturnValue(true);
        } else {
          callbackInfoReturnable.setReturnValue(true);
        }
      } else if (this.applySelectedSuggestion()) {
        callbackInfoReturnable.setReturnValue(true);
      } else if (this.getSuggestionCount() > 1 && this.moveSelection(1)) {
        callbackInfoReturnable.setReturnValue(true);
      } else {
        callbackInfoReturnable.setReturnValue(true);
      }
    }
  }

  @Inject(method = "mouseScrolled(DDDD)Z", at = @At("HEAD"), cancellable = true)
  private void handleSuggestionScroll(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
    if (this.hasCommandSuggestions() && this.chatField != null) {
      int suggestionCount = this.getSuggestionCount();
      int intValue = Math.min(suggestionCount, 6);
      int intValue2 = this.chatField.getX() + 2;
      int intValue3 = this.chatField.getY() - intValue * 12 - 8;
      if (doubleValue >= intValue2
          && doubleValue < intValue2 + 200
          && doubleValue2 >= intValue3
          && doubleValue2 < intValue3 + intValue * 12) {
        if (doubleValue4 > 0.0) {
          if (this.scrollSuggestions(-1)) {
            this.lastScrollTime = System.currentTimeMillis();
            callbackInfoReturnable.setReturnValue(true);
          }
        } else if (doubleValue4 < 0.0 && this.scrollSuggestions(1)) {
          this.lastScrollTime = System.currentTimeMillis();
          callbackInfoReturnable.setReturnValue(true);
        }
      }
    }
  }

  @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
  private void handleSuggestionClick(
      Click click, boolean flag, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
    double doubleValue = click.x();
    double doubleValue2 = click.y();
    int intValue = click.button();
    if (intValue == 0 && this.hasCommandSuggestions() && this.chatField != null) {
      int suggestionCount = this.getSuggestionCount();
      int intValue2 = Math.min(suggestionCount, 6);
      int intValue3 = this.chatField.getX() + 2;
      int intValue4 = this.chatField.getY() - intValue2 * 12 - 8;
      int commandSuggestionScroll2 = this.commandSuggestionScroll;
      int intValue5 = Math.min(commandSuggestionScroll2 + intValue2, suggestionCount);
      for (int index = commandSuggestionScroll2; index < intValue5; index++) {
        int intValue6 = intValue4 + (index - commandSuggestionScroll2) * 12;
        if (doubleValue >= intValue3
            && doubleValue < intValue3 + 200
            && doubleValue2 >= intValue6
            && doubleValue2 < intValue6 + 12) {
          this.setSelection(index, false);
          this.applySelectedSuggestion();
          callbackInfoReturnable.setReturnValue(true);
          return;
        }
      }
    }
  }

  @Inject(method = "render", at = @At("TAIL"))
  private void renderSuggestions(
      DrawContext drawContext,
      int intValue,
      int intValue2,
      float floatValue,
      CallbackInfo callbackInfo) {
    if (this.hasCommandSuggestions() && this.chatField != null) {
      var list = this.commandSuggestions.entries();
      if (!list.isEmpty()) {
        MinecraftClient instance = MinecraftClient.getInstance();
        if (instance != null) {
          TextRenderer textRenderer = instance.textRenderer;
          int size = list.size();
          int intValue3 = Math.min(size, 6);
          int x = this.chatField.getX() + 2;
          int intValue4 = this.chatField.getY() - intValue3 * 12 - 8;
          int commandSuggestionScroll2 = this.commandSuggestionScroll;
          int intValue5 = Math.min(commandSuggestionScroll2 + intValue3, size);
          for (int index = commandSuggestionScroll2; index < intValue5; index++) {
            CompletionEntries.Entry entry = list.get(index);
            int y = intValue4 + (index - commandSuggestionScroll2) * 12;
            boolean flag = index == this.commandSuggestionSelection;
            String text = entry.primaryText();
            if (entry.description() != null && !entry.description().isEmpty()) {
              text = text + " - " + entry.description();
            }
            drawContext.drawText(textRenderer, text, x, y, flag ? -256 : -5592406, true);
          }
        }
      }
    }
  }

  @Unique
  private void clearSuggestionState() {
    this.commandSuggestions = null;
    this.commandSuggestionSelection = 0;
    this.commandSuggestionScroll = 0;
    if (this.chatField != null) {
      this.chatField.setSuggestion(null);
    }
  }

  @Unique
  private boolean hasCommandSuggestions() {
    return this.commandSuggestions != null && !this.commandSuggestions.entries().isEmpty();
  }

  @Unique
  private void updateSuggestionHint() {
    if (this.chatField != null) {
      String selectedSuffix = this.getSelectedSuffix();
      this.chatField.setSuggestion(selectedSuffix);
    }
  }

  @Unique
  private String getSelectedSuffix() {
    if (!this.hasCommandSuggestions()) {
      return null;
    }
    var list = this.commandSuggestions.entries();
    if (list.isEmpty()) {
      return null;
    }
    int intValue = MathHelper.clamp(this.commandSuggestionSelection, 0, list.size() - 1);
    CompletionEntries.Entry entry = list.get(intValue);
    return entry.completionSuffix();
  }

  @Unique
  private boolean moveSelection(int intValue) {
    if (!this.hasCommandSuggestions()) {
      return false;
    }
    var list = this.commandSuggestions.entries();
    if (list.isEmpty()) {
      return false;
    }
    int size = list.size();
    int commandSuggestionScroll2 = Math.floorMod(this.commandSuggestionSelection + intValue, size);
    this.setSelection(commandSuggestionScroll2, true);
    return true;
  }

  @Unique
  private void setSelection(int commandSuggestionScroll2, boolean flag) {
    if (this.hasCommandSuggestions()) {
      var list = this.commandSuggestions.entries();
      if (!list.isEmpty()) {
        this.commandSuggestionSelection =
            MathHelper.clamp(commandSuggestionScroll2, 0, list.size() - 1);
        if (flag) {
          this.ensureSelectionVisible(list.size());
        }
        this.updateSuggestionHint();
      }
    }
  }

  @Unique
  private boolean scrollSuggestions(int intValue) {
    if (!this.hasCommandSuggestions()) {
      return false;
    }
    int suggestionCount = this.getSuggestionCount();
    if (suggestionCount <= 0) {
      return false;
    }
    int intValue2 = Math.max(1, 6);
    int max = Math.max(0, suggestionCount - intValue2);
    if (max == 0) {
      return false;
    }
    int commandSuggestionScroll2 =
        MathHelper.clamp(this.commandSuggestionScroll + intValue, 0, max);
    if (commandSuggestionScroll2 == this.commandSuggestionScroll) {
      return false;
    }
    this.commandSuggestionScroll = commandSuggestionScroll2;
    return true;
  }

  @Unique
  private void ensureSelectionVisible(int intValue) {
    int intValue2 = Math.max(1, 6);
    int intValue3 = Math.min(intValue, intValue2);
    if (intValue3 <= 0) {
      this.commandSuggestionScroll = 0;
    } else {
      if (this.commandSuggestionSelection < this.commandSuggestionScroll) {
        this.commandSuggestionScroll = this.commandSuggestionSelection;
      } else if (this.commandSuggestionSelection >= this.commandSuggestionScroll + intValue3) {
        this.commandSuggestionScroll = this.commandSuggestionSelection - intValue3 + 1;
      }
      int commandSuggestionScroll2 = Math.max(0, intValue - intValue3);
      if (this.commandSuggestionScroll > commandSuggestionScroll2) {
        this.commandSuggestionScroll = commandSuggestionScroll2;
      }
      if (this.commandSuggestionScroll < 0) {
        this.commandSuggestionScroll = 0;
      }
    }
  }

  @Unique
  private boolean applySelectedSuggestion() {
    String selectedSuffix = this.getSelectedSuffix();
    if (selectedSuffix != null && !selectedSuffix.isEmpty()) {
      this.chatField.write(selectedSuffix);
      return true;
    } else {
      return false;
    }
  }

  @Unique
  private int getSuggestionCount() {
    return this.hasCommandSuggestions() ? this.commandSuggestions.entries().size() : 0;
  }
}
