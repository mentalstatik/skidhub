package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.drdonut.module.Category;
import com.drdonut.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;

public class WeatherNotifier extends Module {

    public final BoolSetting rain = this.addSetting(new BoolSetting("Rain", "Announce when rain starts/stops", true));

    public final BoolSetting thunder = this.addSetting(new BoolSetting("Thunder", "Announce when a thunderstorm starts/stops", true));

    public final BoolSetting sound = this.addSetting(new BoolSetting("Sound", "Play a ping on each change", true));

    public final ModeSetting output = this.addSetting(new ModeSetting("Output", "How the change is shown", "Notification", "Notification", "Chat", "Action Bar"));

    private Boolean lastRaining;

    private Boolean lastThundering;

    public WeatherNotifier() {
        super("WeatherNotifier", "Themed toast when the weather changes", Category.MISC);
    }

    @Override
    protected void onEnable() {
        this.lastRaining = null;
        this.lastThundering = null;
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientWorld world = client.world;
        if (world != null && client.player != null) {
            boolean raining = world.isRaining();
            boolean thundering = world.isThundering();
            if (this.lastRaining != null && this.lastThundering != null) {
                if (thundering != this.lastThundering) {
                    this.lastThundering = thundering;
                    if (this.thunder.get()) {
                        if (thundering) {
                            this.notify(client, "Thunderstorm", "A storm rolls in", WeatherCondition.THUNDER, true);
                        } else {
                            this.notify(client, "Storm cleared", "The thunder has passed", WeatherCondition.CLEAR, false);
                        }
                    }
                }
                if (raining != this.lastRaining) {
                    this.lastRaining = raining;
                    if (this.rain.get() && !thundering) {
                        if (raining) {
                            this.notify(client, "Rain", "Rain starts to fall", WeatherCondition.RAIN, true);
                        } else {
                            this.notify(client, "Skies cleared", "The rain has stopped", WeatherCondition.CLEAR, false);
                        }
                    }
                }
            } else {
                this.lastRaining = raining;
                this.lastThundering = thundering;
            }
        }
    }

    private void notify(MinecraftClient client, String title, String subtitle, WeatherCondition condition, boolean rising) {
        if (client.player != null) {
            if (this.output.is("Notification")) {
                if (SixSevenClient.notifications() != null) {
                    SixSevenClient.notifications().pushWeather(title, subtitle, condition, rising);
                }
            } else {
                boolean actionBar = this.output.is("Action Bar");
                client.player.sendMessage(Text.literal("§d[67] §f" + title + " — " + subtitle), actionBar);
            }
            if (this.sound.get()) {
                float pitch = rising ? 1.2F : 0.8F;
                client.getSoundManager().play(PositionedSoundInstance.ui((SoundEvent) SoundEvents.field_14793.comp_349(), pitch, 0.6F));
            }
        }
    }
}
