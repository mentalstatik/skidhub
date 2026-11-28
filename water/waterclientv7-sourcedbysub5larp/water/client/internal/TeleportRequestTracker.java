package water.client.internal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.dialog.DialogScreen;
import net.minecraft.dialog.DialogActionButtonData;
import net.minecraft.dialog.action.DialogAction.ValueGetter;
import net.minecraft.dialog.body.DialogBody;
import net.minecraft.dialog.body.ItemDialogBody;
import net.minecraft.dialog.body.PlainMessageDialogBody;
import net.minecraft.dialog.input.BooleanInputControl;
import net.minecraft.dialog.input.TextInputControl;
import net.minecraft.dialog.type.ColumnsDialog;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.dialog.type.DialogInput;
import net.minecraft.dialog.type.MultiActionDialog;
import net.minecraft.dialog.type.SimpleDialog;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtByte;
import net.minecraft.nbt.NbtElement;
import net.minecraft.text.ObjectTextContent;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import water.client.mixin.DialogScreenMixin;

@Environment(EnvType.CLIENT)
final class TeleportRequestTracker {
  private TeleportRequestTracker() {}

  static TeleportRequestTracker.DialogSnapshot current(MinecraftClient minecraftClient) {
    TpaHereBotModule.ensureInitialized();
    if (!(minecraftClient.currentScreen instanceof DialogScreen dialogScreen)) {
      return null;
    } else {
      Dialog dialog2 = ((DialogScreenMixin) dialogScreen).anubis$dialog();
      if (dialog2 == null) {
        return null;
      }
      ArrayList arrayList = new ArrayList();
      if (dialog2 instanceof MultiActionDialog multiActionDialog) {
        arrayList.addAll(multiActionDialog.actions());
      }
      if (dialog2 instanceof SimpleDialog simpleDialog) {
        arrayList.addAll(simpleDialog.getButtons());
      }
      if (dialog2 instanceof ColumnsDialog columnsDialog) {
        columnsDialog.exitAction().ifPresent(arrayList::add);
      }
      ArrayList buttons2 = new ArrayList(arrayList.size());
      for (DialogActionButtonData raw2 :
          (java.lang.Iterable<DialogActionButtonData>) (java.lang.Iterable<?>) arrayList) {
        Text component2 = raw2.data().label();
        String text = getAppendVisible(component2);
        buttons2.add(
            new TeleportRequestTracker.DialogButton(
                raw2,
                ItemPriceParser.getAppend(text),
                ItemPriceParser.getAppendWithString(text),
                component2));
      }
      ArrayList body2 = new ArrayList();
      ArrayList items2 = new ArrayList();
      for (DialogBody dialogBody : dialog2.common().body()) {
        if (dialogBody instanceof PlainMessageDialogBody plainMessageDialogBody) {
          body2.add(ItemPriceParser.getAppend(getAppendVisible(plainMessageDialogBody.contents())));
        }
        if (dialogBody instanceof ItemDialogBody itemDialogBody) {
          items2.add(itemDialogBody.item());
          itemDialogBody
              .description()
              .ifPresent(
                  plainMessageDialogBody2 ->
                      body2.add(
                          ItemPriceParser.getAppend(
                              getAppendVisible(plainMessageDialogBody2.contents()))));
        }
      }
      ArrayList textInputs2 = new ArrayList();
      for (DialogInput dialogInput : dialog2.common().inputs()) {
        if (dialogInput.control() instanceof TextInputControl) {
          textInputs2.add(dialogInput.key());
        }
      }
      return new TeleportRequestTracker.DialogSnapshot(
          dialog2,
          ItemPriceParser.getAppend(getAppendVisible(dialog2.common().title())),
          buttons2,
          body2,
          textInputs2,
          items2);
    }
  }

  static String getAppendVisible(Text text) {
    StringBuilder builder = new StringBuilder();
    appendVisible(text, builder);
    return builder.toString();
  }

  private static void appendVisible(Text text, StringBuilder builder) {
    TpaHereBotModule.ensureInitialized();
    if (!(text.getContent() instanceof ObjectTextContent)) {
      text.getContent()
          .visit(
              text2 -> {
                builder.append(text2);
                return Optional.empty();
              });
    }
    for (Text text3 : text.getSiblings()) {
      appendVisible(text3, builder);
    }
  }

  static boolean press(
      MinecraftClient minecraftClient,
      TeleportRequestTracker.DialogSnapshot dialogSnapshot,
      TeleportRequestTracker.DialogButton dialogButton,
      Map<String, String> map) {
    TpaHereBotModule.ensureInitialized();
    if (minecraftClient.currentScreen instanceof DialogScreen dialogScreen) {
      if (((DialogScreenMixin) dialogScreen).anubis$dialog() != dialogSnapshot.dialog()) {
        return false;
      }
      HashMap valueGetters = new HashMap();
      for (DialogInput dialogInput : dialogSnapshot.dialog().common().inputs()) {
        if (dialogInput.control() instanceof TextInputControl textInputControl) {
          valueGetters.put(
              dialogInput.key(),
              ValueGetter.of(map.getOrDefault(dialogInput.key(), textInputControl.initial())));
        } else if (dialogInput.control() instanceof BooleanInputControl val$input) {
          String text = dialogInput.key();
          valueGetters.put(text, computeValueGetter(val$input));
        }
      }
      Optional clickEvent =
          dialogButton
              .raw()
              .action()
              .flatMap(dialogAction -> dialogAction.createClickEvent(valueGetters));
      dialogScreen.runAction(clickEvent);
      return true;
    } else {
      return false;
    }
  }

  static void applyTeleportRequestTracker(MinecraftClient minecraftClient) {
    TpaHereBotModule.ensureInitialized();
    if (minecraftClient.currentScreen instanceof DialogScreen dialogScreen) {
      dialogScreen.close();
    }
  }

  private static ValueGetter computeValueGetter(final BooleanInputControl val$input) {
    final boolean value2 = val$input.initial();
    return new ValueGetter() {
      @Override
      public String get() {
        TpaHereBotModule.ensureInitialized();
        return value2 ? val$input.onTrue() : val$input.onFalse();
      }

      @Override
      public NbtElement getAsNbt() {
        return NbtByte.of(value2);
      }
    };
  }

  private static boolean matchesCount(int intValue) {
    TpaHereBotModule.ensureInitialized();
    return (intValue >> 8 & 0xFF) >= 192
        && (intValue >> 16 & 0xFF) < 144
        && (intValue & 0xFF) < 144;
  }

  @Environment(EnvType.CLIENT)
  record DialogButton(DialogActionButtonData raw, String label, String key, Text component) {
    boolean green() {
      boolean[] flags = new boolean[] {false};
      this.component.visit(
          (style, text) -> {
            TpaHereBotModule.ensureInitialized();
            TextColor color = style.getColor();
            if (!text.isBlank() && color != null) {
              int rgb = color.getRgb();
              if (TeleportRequestTracker.matchesCount(rgb)) {
                flags[0] = true;
              }
            }
            return Optional.empty();
          },
          Style.EMPTY);
      return flags[0];
    }

    public DialogActionButtonData raw() {
      return this.raw;
    }

    public String label() {
      return this.label;
    }

    public String key() {
      return this.key;
    }

    public Text component() {
      return this.component;
    }
  }

  @Environment(EnvType.CLIENT)
  record DialogSnapshot(
      Dialog dialog,
      String title,
      List<TeleportRequestTracker.DialogButton> buttons,
      List<String> body,
      List<String> textInputs,
      List<ItemStack> items) {
    TeleportRequestTracker.DialogButton find(
        Predicate<TeleportRequestTracker.DialogButton> predicate) {
      TpaHereBotModule.ensureInitialized();
      for (TeleportRequestTracker.DialogButton dialogButton : this.buttons) {
        if (predicate.test(dialogButton)) {
          return dialogButton;
        }
      }
      return null;
    }

    TeleportRequestTracker.DialogButton labelled(String... textArray) {
      TpaHereBotModule.ensureInitialized();
      for (String text : textArray) {
        String appendWithString = ItemPriceParser.getAppendWithString(text);
        TeleportRequestTracker.DialogButton dialogButton =
            this.find(dialogButton2 -> dialogButton2.key().equals(appendWithString));
        if (dialogButton != null) {
          return dialogButton;
        }
      }
      for (String text2 : textArray) {
        String appendWithString2 = ItemPriceParser.getAppendWithString(text2);
        TeleportRequestTracker.DialogButton dialogButton3 =
            this.find(dialogButton4 -> dialogButton4.key().contains(appendWithString2));
        if (dialogButton3 != null) {
          return dialogButton3;
        }
      }
      return null;
    }

    boolean titled(String text) {
      return this.title.contains(text);
    }

    String describe() {
      ArrayList arrayList = new ArrayList();
      TpaHereBotModule.ensureInitialized();
      for (TeleportRequestTracker.DialogButton dialogButton : this.buttons) {
        if (!dialogButton.label().isBlank()) {
          arrayList.add(dialogButton.label());
        }
        if (arrayList.size() >= 12) {
          break;
        }
      }
      return "'"
          + this.title
          + "' buttons: "
          + (arrayList.isEmpty() ? "(none)" : String.join(", ", arrayList));
    }

    public Dialog dialog() {
      return this.dialog;
    }

    public String title() {
      return this.title;
    }

    public List<TeleportRequestTracker.DialogButton> buttons() {
      return this.buttons;
    }

    public List<String> body() {
      return this.body;
    }

    public List<String> textInputs() {
      return this.textInputs;
    }

    public List<ItemStack> items() {
      return this.items;
    }
  }
}
