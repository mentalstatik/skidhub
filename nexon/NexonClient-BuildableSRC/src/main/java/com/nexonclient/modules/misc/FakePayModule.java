package com.nexonclient.modules.misc;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.StringSetting;
import com.nexonclient.util.FakeNumbers;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class FakePayModule extends Module {
   private static FakePayModule instance;
   public final StringSetting command = this.addSetting(new StringSetting("Command", "The command it catches, without the slash.", "pay"));
   public final StringSetting currency = this.addSetting(new StringSetting("Currency", "Shown before the amount.", "$"));
   public final BooleanSetting chat = this.addSetting(new BooleanSetting("In chat", "A line in your own chat, visible only to you.", true));
   public final BooleanSetting actionBar = this.addSetting(new BooleanSetting("Above the hotbar", true));
   public final BooleanSetting sound = this.addSetting(new BooleanSetting("Play a ding", true));

   public FakePayModule() {
      super("Fake Pay", "MISC", "Blocks /pay and shows a fake receipt. Only you see it.");
      instance = this;
   }

   public static FakePayModule active() {
      return instance != null && instance.isEnabled() ? instance : null;
   }

   public boolean matches(String raw) {
      return this.parse(raw) != null;
   }

   public boolean handleWithNotify(String raw) {
      String[] parts = this.parse(raw);
      if (parts == null) {
         return false;
      } else {
         this.showReceipt(parts[1], parts[2]);
         return true;
      }
   }

   public void showReceipt(String player, String amountToken) {
      Double parsed = FakeNumbers.parseAmount(amountToken);
      String amountStr = parsed != null ? FakeNumbers.formatAmount(parsed) : amountToken;
      Text message = Text.literal("You paid ")
         .formatted(Formatting.WHITE)
         .append(Text.literal(player).styled(s -> s.withColor(16777215)))
         .append(Text.literal(" " + this.currency.get()).styled(s -> s.withColor(65280)))
         .append(Text.literal(" " + amountStr).styled(s -> s.withColor(16777215)));
      MinecraftClient mc = MinecraftClient.getInstance();
      mc.execute(() -> {
         if (mc.player != null) {
            if (this.actionBar.get()) {
               mc.player.sendMessage(message, true);
            }

            if (this.chat.get()) {
               mc.player.sendMessage(message, false);
            }

            if (this.sound.get()) {
               mc.getSoundManager().play(PositionedSoundInstance.ui(SoundEvents.ENTITY_ARROW_HIT_PLAYER, 1.0F));
            }

            FakeScoreboardModule sb = FakeScoreboardModule.active();
            if (parsed != null && sb != null) {
               sb.subtractMoney(parsed);
            }
         }
      });
   }

   private String[] parse(String raw) {
      if (raw == null) {
         return null;
      } else {
         String trimmed = raw.trim();
         if (trimmed.startsWith("/")) {
            trimmed = trimmed.substring(1).trim();
         }

         String[] parts = trimmed.split("\\s+");
         if (parts.length < 3) {
            return null;
         } else {
            String cmd = this.command.get() != null && !this.command.get().isBlank() ? this.command.get().trim().replaceFirst("^/", "") : "pay";
            return parts[0].equalsIgnoreCase(cmd) ? parts : null;
         }
      }
   }
}
