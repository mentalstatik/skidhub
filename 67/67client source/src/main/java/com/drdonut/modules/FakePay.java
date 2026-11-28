package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.drdonut.module.Category;
import com.drdonut.module.Module;
import com.drdonut.module.ModuleManager;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public class FakePay extends Module {

    private static final int WHITE;

    private static final int RED;

    public final TextSetting command = this.addSetting(new TextSetting("Command", "Command name to hijack, without the slash.", "pay", 32, "pay"));

    public final ModeSetting feedback = this.addSetting(new ModeSetting("Feedback", "Where the confirmation shows.", "Both", "Both", "Action Bar", "Chat"));

    public final TextSetting currency = this.addSetting(new TextSetting("Currency", "Symbol before the amount (colored).", "$", 4, "$"));

    public final ColorSetting currencyColor = this.addSetting(new ColorSetting("Currency Color", "Color of the currency symbol (DonutSMP blue by default).", -16740609));

    public final BoolSetting sounds = this.addSetting(new BoolSetting("Sounds", "Level-up on success, villager 'no' when it fails.", true));

    public final BoolSetting checkBalance = this.addSetting(new BoolSetting("Check Balance", "With FakeStats on, refuse pays you can't afford.", true));

    public final BoolSetting selfGuard = this.addSetting(new BoolSetting("Self-Pay Guard", "Block paying your own name, like the real command.", true));

    public FakePay() {
        super("FakePay", "Fakes a /pay for clips — blocks the real command", Category.MISC);
    }

    public boolean tryIntercept(String message) {
        if (this.isEnabled() && message != null) {
            String[] parts = message.trim().split("\\s+");
            if (parts.length == 0) {
                return false;
            }
            String commandName = parts[0];
            if (commandName.startsWith("/")) {
                commandName = commandName.substring(1);
            }
            String hijackedCommand = this.command.get().trim();
            if (!hijackedCommand.isEmpty() && commandName.equalsIgnoreCase(hijackedCommand)) {
                this.handle(parts);
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    private void handle(String[] args) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null) {
            if (args.length < 3) {
                this.show(client, Text.literal("Usage: /" + args[0] + " <player> <amount>").withColor(16733525));
                this.fail(client);
            } else {
                String target = args[1];
                double amount = NumberTextFormatter.parseNumber(args[2]);
                if (Double.isNaN(amount) || amount <= 0.0) {
                    this.show(client, Text.literal("Invalid amount: " + args[2]).withColor(16733525));
                    this.fail(client);
                } else if (this.selfGuard.get() && target.equalsIgnoreCase(client.player.getGameProfile().name())) {
                    this.show(client, Text.literal("You can't pay yourself!").withColor(16733525));
                    this.fail(client);
                } else {
                    FakeStats fakeStats = this.stats();
                    boolean shouldDeduct = fakeStats != null && fakeStats.isEnabled() && fakeStats.deductOnPay.get();
                    if (shouldDeduct && this.checkBalance.get() && fakeStats.getLiveBalance() < amount) {
                        this.show(client, Text.literal("You don't have enough money!").withColor(16733525));
                        this.fail(client);
                    } else {
                        if (shouldDeduct) {
                            fakeStats.deduct(amount);
                        }
                        MutableText mutableText = Text.empty().append(Text.literal("You paid " + target).withColor(16777215));
                        String symbol = this.currency.get();
                        if (!symbol.isEmpty()) {
                            mutableText.append(Text.literal(" " + symbol).withColor(this.currencyColor.get() & 16777215)).append(Text.literal(NumberTextFormatter.formatShort(amount)).withColor(16777215));
                        } else {
                            mutableText.append(Text.literal(" " + NumberTextFormatter.formatShort(amount)).withColor(16777215));
                        }
                        this.show(client, mutableText);
                        this.succeed(client);
                    }
                }
            }
        }
    }

    private void show(MinecraftClient client, Text message) {
        if (client.player != null) {
            String mode = this.feedback.get();
            if (mode.equals("Action Bar") || mode.equals("Both")) {
                client.player.sendMessage(message, true);
            }
            if (mode.equals("Chat") || mode.equals("Both")) {
                client.player.sendMessage(message, false);
            }
        }
    }

    private void succeed(MinecraftClient client) {
        if (this.sounds.get()) {
            this.play(client, SoundEvents.field_14709, 1.0F);
        }
    }

    private void fail(MinecraftClient client) {
        if (this.sounds.get()) {
            this.play(client, SoundEvents.field_15008, 1.0F);
        }
    }

    private void play(MinecraftClient client, SoundEvent soundEvent, float volume) {
        client.getSoundManager().play(PositionedSoundInstance.ui(soundEvent, volume, 1.0F));
    }

    private FakeStats stats() {
        ModuleManager moduleManager = SixSevenClient.modules();
        return moduleManager == null ? null : moduleManager.fakeStats;
    }

    static {
        RED = 16733525;
        WHITE = 16777215;
    }
}
