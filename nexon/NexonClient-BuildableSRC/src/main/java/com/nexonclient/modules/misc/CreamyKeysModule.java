package com.nexonclient.modules.misc;

import com.nexonclient.NexonClient;
import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Notifications;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ButtonSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.sound.KeyAudio;
import com.nexonclient.sound.KeySynth;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import net.minecraft.client.MinecraftClient;

public class CreamyKeysModule extends Module {
   private static CreamyKeysModule instance;
   public final ModeSetting profile = this.addSetting(new ModeSetting("Profile", new String[]{"Creamy", "Thock", "Clicky"}, "Creamy"));
   public final SliderSetting volume = this.addSetting(new SliderSetting("Volume", 0.0F, 100.0F, 70.0F, 1.0F));
   public final BooleanSetting stereo = this.addSetting(new BooleanSetting("Stereo spread", true));
   public final BooleanSetting onlyTyping = this.addSetting(new BooleanSetting("Only in chat & menus", false));
   public final ButtonSetting preview = this.addSetting(new ButtonSetting("Preview", "Types a few keys with this profile.", this::playPreview));
   private final Random rng = new Random();
   private final Set<Integer> down = new HashSet<>();
   private volatile float[][][][] bank;
   private volatile String bankFor = "";
   private int lastTake = -1;
   private static final String[] ROWS = new String[]{"1234567890", "QWERTYUIOP", "ASDFGHJKL", "ZXCVBNM"};

   public CreamyKeysModule() {
      super("Creamy Keys", "MISC", "Mechanical keyboard sounds on every key press, with Creamy, Thock and Clicky profiles.");
      instance = this;
   }

   @Override
   protected void onEnable() {
      super.onEnable();
      KeyAudio.start();
      this.ensureBank();
   }

   @Override
   protected void onDisable() {
      super.onDisable();
      KeyAudio.stop();
      this.down.clear();
   }

   @Override
   public void onTick() {
      super.onTick();
      this.preview.poll();
      String err = KeyAudio.error();
      if (err != null && this.isEnabled() && !KeyAudio.isRunning()) {
         Notifications.push("Creamy Keys", err, Icons.Type.VOLUME, -38037);
         NexonClient.moduleManager.setEnabled(this, false);
      }
   }

   public static void onKey(int key, int action) {
      CreamyKeysModule m = instance;
      if (m != null && m.isEnabled() && key != -1 && action != 2) {
         if (!m.onlyTyping.get() || MinecraftClient.getInstance().currentScreen != null) {
            if (action == 1 && m.down.add(key)) {
               m.play(key, 0);
            } else if (action == 0) {
               m.down.remove(key);
            }
         }
      }
   }

   private void play(int key, int phase) {
      if (!KeyAudio.isRunning()) {
         KeyAudio.start();
      }

      float[][][][] b = this.ensureBank();
      float[][] takes = b[kindOf(key).ordinal()][phase];
      int take = this.rng.nextInt(takes.length);
      if (take == this.lastTake) {
         take = (take + 1) % takes.length;
      }

      this.lastTake = take;
      float v = this.volume.getFloat() / 100.0F;
      float gain = v * v * (0.92F + this.rng.nextFloat() * 0.16F);
      float pitch = 1.0F + (this.rng.nextFloat() - 0.5F) * 0.05F;
      float pan = this.stereo.get() ? panOf(key) : 0.0F;
      KeyAudio.play(takes[take], gain, pan, pitch);
   }

   private float[][][][] ensureBank() {
      String want = this.profile.get();
      if (this.bank == null || !want.equals(this.bankFor)) {
         KeySynth.Profile p = switch (want) {
            case "Thock" -> KeySynth.Profile.THOCK;
            case "Clicky" -> KeySynth.Profile.CLICKY;
            default -> KeySynth.Profile.CREAMY;
         };
         this.bank = KeySynth.bank(p, want.hashCode() * 31L + 7L);
         this.bankFor = want;
      }

      return this.bank;
   }

   private void playPreview() {
      if (!this.isEnabled() && NexonClient.moduleManager != null) {
         NexonClient.moduleManager.setEnabled(this, true);
      }

      int[] keys = new int[]{78, 69, 88, 79, 78, 32, 75, 69, 89, 83, 257, 340, 341};
      Thread t = new Thread(() -> {
         try {
            Thread.sleep(150L);

            for (int k : keys) {
               this.play(k, 0);
               Thread.sleep(125L + this.rng.nextInt(130));
            }
         } catch (InterruptedException var6) {
         }
      }, "nexon-key-preview");
      t.setDaemon(true);
      t.start();
   }

   private static KeySynth.Kind kindOf(int key) {
      return switch (key) {
         case 32 -> KeySynth.Kind.SPACE;
         case 257, 259, 335 -> KeySynth.Kind.ENTER;
         case 258, 280, 340, 344 -> KeySynth.Kind.SHIFT;
         case 341, 342, 343, 345, 346, 347 -> KeySynth.Kind.CTRL;
         default -> KeySynth.Kind.ALPHA;
      };
   }

   private static float panOf(int key) {
      float x;
      if (key >= 48 && key <= 90) {
         char c = (char)key;
         x = 0.5F;

         for (int row = 0; row < ROWS.length; row++) {
            int col = ROWS[row].indexOf(c);
            if (col >= 0) {
               x = (col + row * 0.35F + 0.5F) / 11.0F;
               break;
            }
         }
      } else {
         x = switch (key) {
            case 92, 257, 259, 344, 345, 346 -> 0.92F;
            case 96, 256, 258, 280, 340, 341, 342, 343 -> 0.04F;
            case 262, 263, 264, 265 -> 1.0F;
            default -> 0.5F;
         };
      }

      return (x - 0.5F) * 0.7F;
   }
}
