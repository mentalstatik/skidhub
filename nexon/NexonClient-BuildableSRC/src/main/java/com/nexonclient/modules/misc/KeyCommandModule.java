package com.nexonclient.modules.misc;

import com.nexonclient.modules.KeybindSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.util.Keys;
import java.util.ArrayDeque;
import java.util.Deque;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

public class KeyCommandModule extends Module {
   private final String[] commands;
   public final KeybindSetting key;
   private final SliderSetting gap;
   private final Deque<String> pending = new ArrayDeque<>();
   private boolean wasDown;
   private int wait;

   public KeyCommandModule(String name, String description, String... commands) {
      super(name, "DONUT", description);
      this.commands = commands;
      this.key = this.addSetting(new KeybindSetting("Key", "Press this to run it.", -1));
      this.gap = commands.length > 1 ? this.addSetting(new SliderSetting("Gap between commands", 2.0F, 40.0F, 6.0F, 1.0F, " ticks")) : null;
      this.setEnabled(true);
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
   }

   public void fire() {
      if (this.pending.isEmpty()) {
         for (String c : this.commands()) {
            this.pending.add(c);
         }

         this.wait = 0;
      }
   }

   protected String[] commands() {
      return this.commands;
   }

   private void tick(MinecraftClient mc) {
      if (true && mc.player != null && mc.getNetworkHandler() != null) {
         if (this.wait > 0) {
            this.wait--;
         } else if (!this.pending.isEmpty()) {
            mc.getNetworkHandler().sendChatCommand(this.pending.poll());
            this.wait = this.gap == null ? 0 : this.gap.getInt();
         }

         int k = this.key.getValue();
         boolean down = k > 0 && mc.currentScreen == null && Keys.isDown(mc.getWindow().getHandle(), k);
         if (down && !this.wasDown) {
            this.fire();
         }

         this.wasDown = down;
      } else {
         this.pending.clear();
         this.wasDown = false;
      }
   }
}
