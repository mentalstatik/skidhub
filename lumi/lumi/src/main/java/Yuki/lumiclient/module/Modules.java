package Yuki.lumiclient.module;

import Yuki.lumiclient.render.SusChunkRenderer;
import Yuki.lumiclient.settings.BooleanSetting;
import Yuki.lumiclient.settings.Setting;
import Yuki.lumiclient.settings.SliderSetting;
import Yuki.lumiclient.suschunk.SusChunkScanner;

public final class Modules {
   private Modules() {
   }

   public static class Placeholder extends Module {
      public Placeholder(String name, String description, Category category, Setting<?>... settings) {
         super(name, description, category);

         for(Setting<?> setting : settings) {
            this.addSetting(setting);
         }

      }
   }

   public static class ClickGuiModule extends Module {
      public final BooleanSetting blur = (BooleanSetting)this.addSetting(new BooleanSetting("Blur", "Gaussian-blur the world behind the GUI", true));
      public final SliderSetting blurStrength = (SliderSetting)this.addSetting(new SliderSetting("Blur Strength", "How strong the background blur is", (double)4.0F, (double)1.0F, (double)10.0F, (double)1.0F));

      public ClickGuiModule() {
         super("ClickGUI", "The LumiClient menu. In menus, Shift opens it too.", Category.CLIENT);
         this.getKeybind().set(344);
      }
   }

   public static class SusChunkFinderModule extends Module {
      public final SliderSetting sensitivity = (SliderSetting)this.addSetting((new SliderSetting("Sensitivity", "Higher = stricter: more weighted evidence before a chunk flags", (double)3.0F, (double)1.0F, (double)10.0F, (double)1.0F)).withLabel((v) -> Integer.toString((int)v)));
      public final SusChunkScanner scanner;

      public SusChunkFinderModule() {
         super("SusChunkFinder", "Finds suspicious chunks using amethyst light signatures", Category.RENDER);
         this.scanner = new SusChunkScanner(this.sensitivity);
      }

      public void onTick() {
         this.scanner.tick();
      }

      protected void onDisable() {
         this.scanner.clear();
         SusChunkRenderer.reset();
      }
   }

   public static class ClusterEspModule extends Module {
      public final BooleanSetting tracers = (BooleanSetting)this.addSetting(new BooleanSetting("Tracers", "Draw lines from the camera to detected cluster cells", false));
      public final SusChunkScanner scanner = new SusChunkScanner(15);

      public ClusterEspModule() {
         super("ClusterESP", "Highlights light-0 amethyst cluster cells", Category.RENDER);
      }

      public void onTick() {
         this.scanner.tick();
      }

      protected void onDisable() {
         this.scanner.clear();
      }
   }

   public static class HudModule extends Module {
      public final BooleanSetting watermark = (BooleanSetting)this.addSetting(new BooleanSetting("Watermark", "Show the LumiClient badge", true));
      public final BooleanSetting arrayList = (BooleanSetting)this.addSetting(new BooleanSetting("ArrayList", "Enabled modules list", true));
      public final BooleanSetting fps = (BooleanSetting)this.addSetting(new BooleanSetting("FPS", "Framerate readout", true));
      public final BooleanSetting ping = (BooleanSetting)this.addSetting(new BooleanSetting("Ping", "Latency readout", false));
      public final BooleanSetting coordinates = (BooleanSetting)this.addSetting(new BooleanSetting("Coordinates", "Block position readout", true));
      public final BooleanSetting direction = (BooleanSetting)this.addSetting(new BooleanSetting("Direction", "Facing readout", true));
      public final BooleanSetting cps = (BooleanSetting)this.addSetting(new BooleanSetting("CPS", "Clicks per second", false));
      public final BooleanSetting armor = (BooleanSetting)this.addSetting(new BooleanSetting("Armor", "Equipped armor + durability", false));
      public final BooleanSetting potions = (BooleanSetting)this.addSetting(new BooleanSetting("Potions", "Active effects with timers", false));
      public final BooleanSetting keystrokes = (BooleanSetting)this.addSetting(new BooleanSetting("Keystrokes", "WASD + mouse + space display", false));
      public final BooleanSetting radar = (BooleanSetting)this.addSetting(new BooleanSetting("Radar", "Circular player radar", true));

      public HudModule() {
         super("HUD", "All HUD elements — move & resize via chat (T)", Category.CLIENT);
         this.setEnabled(true);
      }
   }

   public static class SpotifyModule extends Module {
      public SpotifyModule() {
         super("SpotifyHUD", "Now playing — skip and seek from the HUD", Category.CLIENT);
         this.setEnabled(true);
      }
   }
}
