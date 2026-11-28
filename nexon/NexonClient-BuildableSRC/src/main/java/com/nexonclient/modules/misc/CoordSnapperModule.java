package com.nexonclient.modules.misc;

import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Notifications;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.KeybindSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.glfw.GLFW;

public class CoordSnapperModule extends Module {
   public final ModeSetting format;
   public final BooleanSetting includeDimension;
   public final KeybindSetting copyKey;
   private boolean wasDead;
   private boolean keyWasDown;
   private BlockPos lastDeath;
   private String lastDimension = "";

   public CoordSnapperModule() {
      super("Coord Snapper", "MISC", "Copies your death coordinates to the clipboard when you die.");
      this.format = this.addSetting(new ModeSetting("Format", new String[]{"X Y Z", "X, Y, Z", "/goto"}, "X Y Z"));
      this.includeDimension = this.addSetting(new BooleanSetting("Include dimension", false));
      this.copyKey = this.addSetting(new KeybindSetting("Copy again key", -1));
      ClientTickEvents.END_CLIENT_TICK.register(mc -> {
         if (this.isEnabled()) {
            this.update();
         }
      });
   }

   @Override
   protected void onEnable() {
      this.wasDead = false;
   }

   private void update() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && mc.world != null) {
         boolean dead = mc.player.isDead() || mc.player.getHealth() <= 0.0F;
         if (dead && !this.wasDead) {
            this.lastDeath = mc.player.getBlockPos();
            this.lastDimension = mc.world.getRegistryKey().getValue().getPath();
            this.copy(true);
         }

         this.wasDead = dead;
         int key = this.copyKey.getValue();
         boolean down = key > 0 && mc.currentScreen == null && GLFW.glfwGetKey(mc.getWindow().getHandle(), key) == 1;
         if (down && !this.keyWasDown) {
            if (this.lastDeath == null) {
               mc.player.getLastDeathPos().ifPresent(p -> {
                  this.lastDeath = p.pos();
                  this.lastDimension = p.dimension().getValue().getPath();
               });
            }

            if (this.lastDeath != null) {
               this.copy(false);
            } else {
               Notifications.push("No death position yet", "Die once and it's saved", Icons.Type.SKULL, -1743762);
            }
         }

         this.keyWasDown = down;
      } else {
         this.wasDead = false;
      }
   }

   private void copy(boolean justDied) {
      String shown = this.format.get();

      String text = switch (shown) {
         case "X, Y, Z" -> this.lastDeath.getX() + ", " + this.lastDeath.getY() + ", " + this.lastDeath.getZ();
         case "/goto" -> "/goto " + this.lastDeath.getX() + " " + this.lastDeath.getY() + " " + this.lastDeath.getZ();
         default -> this.lastDeath.getX() + " " + this.lastDeath.getY() + " " + this.lastDeath.getZ();
      };
      if (this.includeDimension.get()) {
         text = text + " (" + this.lastDimension.replace('_', ' ') + ")";
      }

      MinecraftClient.getInstance().keyboard.setClipboard(text);
      shown = "X "
         + this.lastDeath.getX()
         + "   Y "
         + this.lastDeath.getY()
         + "   Z "
         + this.lastDeath.getZ()
         + (this.lastDimension != null && !this.lastDimension.isEmpty() ? "   ·   " + niceDimension(this.lastDimension) : "");
      Notifications.push(justDied ? "You died — coords copied" : "Death coords copied", shown, Icons.Type.SKULL, -1743762, 6000L);
   }

   private static String niceDimension(String path) {
      return switch (path) {
         case "overworld" -> "Overworld";
         case "the_nether" -> "Nether";
         case "the_end" -> "End";
         default -> path.replace('_', ' ');
      };
   }
}
