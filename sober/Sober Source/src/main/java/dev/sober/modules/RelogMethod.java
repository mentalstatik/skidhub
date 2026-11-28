package dev.sober.modules;

import dev.sober.SoberClient;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.KeySetting;
import dev.sober.setting.Setting;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.text.Text;

public class RelogMethod extends Module {
   private final Setting<RelogMethod.Mode> mode = this.add(
      new EnumSetting<>("Mode", "Height relogs when you pass a Y level. Keybind relogs when you press your relog key.", RelogMethod.Mode.Height)
   );
   private final KeySetting relogKey = (KeySetting)this.add(
         new KeySetting("Relog Key", "Relogs when you press it. Click and press a key. Right click removes it.", () -> null)
      )
      .visible(() -> this.mode.get() == RelogMethod.Mode.Keybind);
   private final Setting<Integer> height = this.add(new IntSetting("Height", "Y level that triggers the relog.", 0, -64, 320))
      .visible(() -> this.mode.get() == RelogMethod.Mode.Height);
   private final Setting<RelogMethod.Trigger> trigger = this.add(
         new EnumSetting<>("Trigger", "Relog when you go below or above the height.", RelogMethod.Trigger.Below)
      )
      .visible(() -> this.mode.get() == RelogMethod.Mode.Height);
   private final Setting<Boolean> rejoin = this.add(new BoolSetting("Rejoin", "Joins the server again right after the logout.", true));
   private final Setting<Integer> delay = this.add(new IntSetting("Rejoin Delay", "Milliseconds to wait before joining again.", 1000, 0, 10000))
      .visible(this.rejoin::get);
   private final Setting<Boolean> autoOff = this.add(
      new BoolSetting("Auto Off", "Turns Relog Method off after one relog. Off keeps it running for the next relog.", false)
   );
   private boolean armed;
   private boolean joinChecked;
   private boolean keyDown;
   private ServerInfo server;
   private long rejoinAt = -1L;
   private int triggeredY;
   private boolean byKey;

   public RelogMethod() {
      super("Relog Method", "Logs out when you reach a set height or press your relog key, and joins again right away.", Category.DONUT);
      ClientTickEvents.END_CLIENT_TICK.register(this::tickAlways);
   }

   @Override
   public void onEnable() {
      this.armed = mc.player == null || !this.past(mc.player.getY());
      this.keyDown = this.relogKey.isPressed();
      this.rejoinAt = -1L;
   }

   @Override
   public void onDisable() {
      this.rejoinAt = -1L;
   }

   @Override
   public void onGameLeft() {
      this.joinChecked = false;
   }

   private boolean past(double y) {
      return this.trigger.get() == RelogMethod.Trigger.Below ? y <= this.height.get().intValue() : y >= this.height.get().intValue();
   }

   @Override
   public void onTick() {
      if (this.mode.get() != RelogMethod.Mode.Keybind) {
         if (mc.player != null && !mc.isInSingleplayer() && mc.player.age >= 40) {
            double y = mc.player.getY();
            if (!this.joinChecked) {
               this.joinChecked = true;
               if (this.past(y)) {
                  this.armed = false;
               }
            }

            if (!this.armed) {
               if (!this.past(y)) {
                  this.armed = true;
               }
            } else if (this.past(y)) {
               this.relog(y, false);
            }
         }
      } else {
         boolean down = this.relogKey.isPressed();
         boolean pressed = down && !this.keyDown;
         this.keyDown = down;
         if (pressed && mc.player != null && !mc.isInSingleplayer() && mc.player.age >= 40) {
            this.relog(mc.player.getY(), true);
         }
      }
   }

   private void relog(double y, boolean key) {
      ServerInfo info = mc.getCurrentServerEntry();
      if (info != null) {
         this.armed = false;
         this.server = info;
         this.byKey = key;
         this.triggeredY = (int)Math.floor(y);
         this.rejoinAt = this.rejoin.get() ? System.currentTimeMillis() + this.delay.get().intValue() : -1L;
         if (this.autoOff.get()) {
            this.setEnabledSilently(false);
            SoberClient.CONFIG.save();
         }

         mc.execute(() -> mc.disconnect(Text.literal("SoberClient Relog Method")));
      }
   }

   private void tickAlways(MinecraftClient client) {
      if (this.rejoinAt >= 0L && this.server != null && System.currentTimeMillis() >= this.rejoinAt) {
         if (client.world == null && client.getNetworkHandler() == null) {
            this.rejoinAt = -1L;
            ServerInfo info = this.server;
            ConnectScreen.connect(new MultiplayerScreen(new TitleScreen()), client, ServerAddress.parse(info.address), info, false, null);
            if (this.autoOff.get()) {
               this.info("Relogged at Y %d. Relog Method is now off.", this.triggeredY);
            } else if (this.byKey) {
               this.info("Relogged at Y %d. Press %s to relog again.", this.triggeredY, this.relogKey.display());
            } else {
               this.info("Relogged at Y %d. Relog Method stays on and triggers again after you went back past Y %d.", this.triggeredY, this.height.get());
            }
         }
      }
   }

   @Override
   public String getInfoString() {
      return this.mode.get() == RelogMethod.Mode.Keybind
         ? this.relogKey.display()
         : (this.trigger.get() == RelogMethod.Trigger.Below ? "< " : "> ") + this.height.get();
   }

   public enum Mode {
      Height,
      Keybind;
   }

   public enum Trigger {
      Below,
      Above;
   }
}
