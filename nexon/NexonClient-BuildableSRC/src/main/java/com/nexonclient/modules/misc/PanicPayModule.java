package com.nexonclient.modules.misc;

import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Notifications;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.StringSetting;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class PanicPayModule extends Module {
   private static final Pattern MONEY = Pattern.compile("\\$\\s*([0-9][0-9,]*(?:\\.[0-9]+)?)\\s*([kmbtKMBT])?(?![a-zA-Z])");
   private static final Pattern NUMBER = Pattern.compile("([0-9][0-9,]*(?:\\.[0-9]+)?)\\s*([kmbtKMBT])?(?![a-zA-Z])");
   public final StringSetting ign = this.addSetting(new StringSetting("IGN", "The player who gets your money.", ""));
   public final BooleanSetting confirm = this.addSetting(new BooleanSetting("Click confirm menus", "Clicks Confirm if /pay opens a menu.", true));
   private PanicPayModule.Step step = PanicPayModule.Step.IDLE;
   private int wait;
   private int rounds;
   private boolean clicked;
   private String target;
   private BigDecimal paid = BigDecimal.ZERO;
   private volatile String balanceLine;
   private boolean exact;

   public PanicPayModule() {
      super("Panic Pay", "DONUT", "Pays all the money you have to one player, the moment it's turned on or its key is pressed.");
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
      ClientReceiveMessageEvents.GAME.register((message, overlay) -> {
         if (!overlay && this.step == PanicPayModule.Step.ASK && this.balanceLine == null) {
            String s = Formatting.strip(message.getString());
            if (s != null && (s.contains("$") || s.toLowerCase(Locale.ROOT).contains("balance"))) {
               this.balanceLine = s;
            }
         }
      });
   }

   @Override
   protected void onEnable() {
      MinecraftClient mc = MinecraftClient.getInstance();
      String name = this.ign.get() == null ? "" : this.ign.get().trim();
      if (mc.player == null || mc.getNetworkHandler() == null) {
         this.setEnabled(false);
      } else if (!name.matches("[A-Za-z0-9_]{2,16}")) {
         say("Set the IGN first (Panic Pay settings).");
         this.setEnabled(false);
      } else {
         this.target = name;
         this.rounds = 0;
         this.paid = BigDecimal.ZERO;
         this.ask(mc);
      }
   }

   @Override
   protected void onDisable() {
      this.step = PanicPayModule.Step.IDLE;
   }

   private void ask(MinecraftClient mc) {
      this.balanceLine = null;
      this.step = PanicPayModule.Step.ASK;
      this.wait = 0;
      mc.getNetworkHandler().sendChatCommand("bal");
   }

   private void tick(MinecraftClient mc) {
      if (this.step != PanicPayModule.Step.IDLE) {
         if (this.isEnabled() && mc.player != null && mc.getNetworkHandler() != null) {
            this.wait++;
            if (this.step == PanicPayModule.Step.ASK) {
               String line = this.balanceLine;
               if (line == null) {
                  if (this.wait > 80) {
                     this.finish(this.rounds == 0 ? "No reply to /bal, nothing paid." : null);
                  }
               } else {
                  PanicPayModule.Amount a = parse(line);
                  if (a != null && a.pay.compareTo(BigDecimal.ONE) >= 0) {
                     String amount = a.pay.stripTrailingZeros().toPlainString();
                     mc.getNetworkHandler().sendChatCommand("pay " + this.target + " " + amount);
                     this.paid = this.paid.add(a.pay);
                     this.rounds++;
                     this.step = PanicPayModule.Step.PAY;
                     this.wait = 0;
                     this.clicked = false;
                     this.exact = a.exact;
                  } else {
                     this.finish(this.rounds == 0 ? (a == null ? "Couldn't read your balance: " + line : "You have no money to send.") : null);
                  }
               }
            } else {
               if (this.confirm.get() && !this.clicked) {
                  this.clicked = clickConfirm(mc);
               }

               if (this.wait >= 30) {
                  if (!this.exact && this.rounds < 3) {
                     this.ask(mc);
                  } else {
                     this.finish(null);
                  }
               }
            }
         } else {
            this.step = PanicPayModule.Step.IDLE;
         }
      }
   }

   private void finish(String problem) {
      if (problem != null) {
         say(problem);
      } else {
         Notifications.push("Panic Pay", "Sent $" + this.paid.stripTrailingZeros().toPlainString() + " to " + this.target, Icons.Type.USER, -12131429, 5000L);
      }

      this.step = PanicPayModule.Step.IDLE;
      this.setEnabled(false);
   }

   static PanicPayModule.Amount parse(String line) {
      Matcher m = MONEY.matcher(line);
      if (!m.find()) {
         m = NUMBER.matcher(line);
         if (!m.find()) {
            return null;
         }
      }

      String digits = m.group(1).replace(",", "");

      BigDecimal value;
      try {
         value = new BigDecimal(digits);
      } catch (NumberFormatException var10) {
         return null;
      }

      String suffix = m.group(2);
      if (suffix == null) {
         return new PanicPayModule.Amount(value.setScale(2, RoundingMode.DOWN), true);
      } else {
         long mult = switch (Character.toLowerCase(suffix.charAt(0))) {
            case 'b' -> 1000000000L;
            case 'k' -> 1000L;
            case 'm' -> 1000000L;
            default -> 1000000000000L;
         };
         int decimals = value.scale();
         BigDecimal half = BigDecimal.ONE.movePointLeft(decimals).divide(BigDecimal.valueOf(2L));
         BigDecimal low = value.subtract(half).max(BigDecimal.ZERO).multiply(BigDecimal.valueOf(mult));
         return new PanicPayModule.Amount(low.setScale(0, RoundingMode.DOWN), false);
      }
   }

   private static boolean clickConfirm(MinecraftClient mc) {
      ClientPlayerEntity p = mc.player;
      ScreenHandler h = p.currentScreenHandler;
      if (h != null && h != p.playerScreenHandler && mc.interactionManager != null) {
         PlayerInventory inv = p.getInventory();
         int pick = -1;

         for (int pass = 0; pass < 2 && pick < 0; pass++) {
            for (int i = 0; i < h.slots.size(); i++) {
               Slot slot = h.getSlot(i);
               if (slot.inventory != inv) {
                  ItemStack st = slot.getStack();
                  if (!st.isEmpty()) {
                     String name = st.getName().getString().toLowerCase(Locale.ROOT);
                     String id = st.getItem().toString().toLowerCase(Locale.ROOT);
                     if (pass == 0 ? name.contains("confirm") || name.contains("accept") : id.contains("lime") || id.contains("green")) {
                        pick = i;
                        break;
                     }
                  }
               }
            }
         }

         if (pick < 0) {
            return false;
         } else {
            mc.interactionManager.clickSlot(h.syncId, pick, 0, SlotActionType.PICKUP, p);
            return true;
         }
      } else {
         return false;
      }
   }

   private static void say(String text) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null) {
         mc.player.sendMessage(Text.literal("§8[§fNexon§8] §7Panic Pay: " + text), false);
      }
   }

   private record Amount(BigDecimal pay, boolean exact) {
   }

   private static enum Step {
      IDLE,
      ASK,
      PAY;
   }
}
