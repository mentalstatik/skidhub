package com.nexonclient.modules.misc;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.modules.StringSetting;
import com.nexonclient.util.Amounts;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

public class FakeStatsModule extends Module {
   public final StringSetting money = this.addSetting(new StringSetting("Money", ""));
   public final SliderSetting moneyLine = this.addSetting(new SliderSetting("Money Line", 0.0F, 15.0F, 1.0F, 1.0F));
   public final StringSetting shards = this.addSetting(new StringSetting("Shards", ""));
   public final SliderSetting shardsLine = this.addSetting(new SliderSetting("Shards Line", 0.0F, 15.0F, 2.0F, 1.0F));
   public final StringSetting kills = this.addSetting(new StringSetting("Kills", ""));
   public final SliderSetting killsLine = this.addSetting(new SliderSetting("Kills Line", 0.0F, 15.0F, 3.0F, 1.0F));
   public final StringSetting deaths = this.addSetting(new StringSetting("Deaths", ""));
   public final SliderSetting deathsLine = this.addSetting(new SliderSetting("Deaths Line", 0.0F, 15.0F, 4.0F, 1.0F));
   public final StringSetting playtime = this.addSetting(new StringSetting("Playtime", ""));
   public final SliderSetting playtimeLine = this.addSetting(new SliderSetting("Playtime Line", 0.0F, 15.0F, 5.0F, 1.0F));
   public final BooleanSetting sidebar = this.addSetting(new BooleanSetting("Sidebar", true));
   public final BooleanSetting balanceCommand = this.addSetting(new BooleanSetting("Balance Command", true));
   public final BooleanSetting deductOnPay = this.addSetting(new BooleanSetting("Deduct On Pay", true));

   public FakeStatsModule() {
      super("Fake Stats", "MISC", "Fakes scoreboard stats.");
   }

   public double getLiveBalance() {
      return Amounts.parse(this.money.get());
   }

   public void deduct(double amount) {
      if (this.deductOnPay.get()) {
         double current = this.getLiveBalance();
         double next = Math.max(0.0, current - amount);
         this.money.setValue(Amounts.shortForm(next));
      }
   }

   public String rewriteLine(int lineIndex, String text) {
      if (!this.isEnabled() || !this.sidebar.get()) {
         return text;
      } else if (lineIndex == this.moneyLine.getInt() && !this.money.get().isBlank()) {
         return Amounts.replaceValue(text, this.money.get());
      } else if (lineIndex == this.shardsLine.getInt() && !this.shards.get().isBlank()) {
         return Amounts.replaceValue(text, this.shards.get());
      } else if (lineIndex == this.killsLine.getInt() && !this.kills.get().isBlank()) {
         return Amounts.replaceValue(text, this.kills.get());
      } else if (lineIndex == this.deathsLine.getInt() && !this.deaths.get().isBlank()) {
         return Amounts.replaceValue(text, this.deaths.get());
      } else {
         return lineIndex == this.playtimeLine.getInt() && !this.playtime.get().isBlank() ? Amounts.replaceValue(text, this.playtime.get()) : text;
      }
   }

   public boolean tryInterceptBalance(String message) {
      if (this.isEnabled() && this.balanceCommand.get()) {
         String trimmed = message.trim().toLowerCase();
         if (!trimmed.startsWith("/bal") && !trimmed.startsWith("/balance")) {
            return false;
         } else {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player != null) {
               mc.player.sendMessage(Text.literal("§aBalance: §f" + this.money.get()), false);
            }

            return true;
         }
      } else {
         return false;
      }
   }
}
